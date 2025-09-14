package com.quantum.steps.api.chs.profileSetup;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.chs.ChannelServices_Base;
import com.quantum.steps.api.chs.osfi.profileV1.BankingProfileV1;
import cucumber.api.java.en.Given;
import io.restassured.http.Method;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;


public class CustomerUpdateV2_API extends ChannelServices_Base {

    protected static final String NOACTION = "NOACTION";
    // users prepared to accommodate both processes data load and test execution
    private static final JSONObject usersData = ChannelServices_Base.usersData;
    private static ConcurrentHashMap<String, String> callLog = new ConcurrentHashMap<>();
    private static final HashMap<String, Map<String, String>> parties = new HashMap<>();

    // parties to be updated - same name in retrieve party json response and datasheet
    public static final List<String> partiesToUpdate = new ArrayList<>(Arrays.asList("phoneInfo", "emailInfo", "addressInfo", "nameInfo", "personInfo", "occupationInfo"));


    /**
     * Class to hold keys needed for request or parse json's
     */
    public static class Key_CustomerUpdate {

        // Generic Keys to get json paths from parties Setup Map
        public static final String sourceObjectRef = "sourceObjectRef";
        public static final String sourcePartyPath = "sourcePartyPath";
        public static final String ecifId = "ecifId";
        public static final String partyType = "partyType";
        public static final String partyInfoPath = "partyInfoPath";
        public static final String sheetPartyInfoPath = "sheetPartyInfoPath";
        public static final String idPathType = "getInteractionRes.identification.type";

        // action and action values
        public static String action = "action";
        public static String actionUpdate = "update";
        public static String actionDelete = "delete";
        public static String actionCreate = "create";

    }


    /**
     * Static Block to act as setup to initialize data
     */
    static {
        try {
            Logger.logComment("Customer Update - Static block");
            setupPartiesInfo();
        } catch (Exception e) {
            Logger.logWarning("Error - Customer Update Static block to initialize and setup failed");
            e.printStackTrace();
        }
    }

    // ------------------------------  New logic for spreadsheet update -------------

    /**
     * Generic method to update parties from excel spreadsheet
     *
     * @return
     * @throws Exception
     */
    public static void updatePartyV2Request(boolean isDataLoad, String userId, List<String> partiesFromTestExecution) throws Exception {
        Logger.logAction("updatePartyV2 API POST call started....");
        Response response;
        List<String> partiesToUpdateInProcess;
        Set<Object> usersToBeUpdated;
        RequestSpecification request = getCustomerConnectAPIRequestHeader();
        //additional headers for updatePartyV2.
        // URL to add updatePartyV2
        String callMessage = "";
        String url = String.format("%s%s", URL_Base_Channels, CustomerUpdateV2_API.updatePartyV2Base);
        String action = "";
        Logger.logComment(url);
        // setup parties to be updated based on dataLoad (all) or parties sent from test execution as partiesFromTestExecution
        // setup users to be updated based on dataLoad (all) or user sent from test execution as userId
        if (isDataLoad) {
            if (partiesFromTestExecution == null) {
                partiesToUpdateInProcess = partiesToUpdate;
            } else {
                partiesToUpdateInProcess = partiesFromTestExecution;
            }
            usersToBeUpdated = usersData.entrySet();
        } else {
            if (partiesFromTestExecution == null) {
                partiesToUpdateInProcess = partiesToUpdate;
            } else {
                partiesToUpdateInProcess = partiesFromTestExecution;
            }
            if (userId == null) {
                usersToBeUpdated = usersData.entrySet();
            } else {
                usersToBeUpdated = (Set) usersData.entrySet()
                        .stream()
                        .filter(c -> {
                            Map.Entry<String, JSONObject> myUserId = (Map.Entry<String, JSONObject>) c;
                            return myUserId.getKey().equals(userId);
                        })
                        .collect(Collectors.toSet());
            }
        }

        for (String source : partiesToUpdateInProcess) {
            // parse json data file and update customer info for above parties
            for (var user : usersToBeUpdated) {
                Map.Entry<String, JSONObject> myUser = (Map.Entry<String, JSONObject>) user;
                // check if user has provided parties to be updated - if not ignore
                if (myUser.getValue().containsKey(source)) {
                    Boolean isOCIF = false;
                    // parsing users data and get card Number to use it in logs
                    String dataSheetCardJsonPath = ChannelServices_Base.Key.login + "." + ChannelServices_Base.Key.cardNumber;
                    String cardNumber = JsonPath.given(myUser.getValue().toString()).getString(dataSheetCardJsonPath);

                    // setup the response from get ECIF/OCIF Id
                    BankingProfileV1.setEcifOcifFromBankingProfileV1(cardNumber);

                    // get response form banking profile call
                    Response partyResponse = getBankingProfileV1();

                    if (partyResponse.getStatusCode() == 200) {

                        // from data spreadsheet get partyData to be used in update/create process
                        HashMap<String, String> dataSheetPartyInfo = JsonPath.given(myUser.getValue().toString())
                                .getJsonObject(source);

                        HashMap<String, JSONObject> partyObject = new HashMap<>();

                        // retrieve party for banking profile and set the response in ecifIdsForCards ThreadLocal
                        // for each party involved in update
                        RetrievePartyWithProcedures_API.retrieveParty(myUser.getKey(), cardNumber);

                        ArrayList<Object> sourceRef = getSourceRefObject(myUser.getKey());

                        Response partyResponseRetrieved = getResponseRetrievePartyForUser(myUser.getKey());

                        if (partyResponseRetrieved.getStatusCode() == 200 &&
                                partyResponseRetrieved.jsonPath().getString(Key_CustomerUpdate.idPathType) != null) {
                            String idType = partyResponseRetrieved.jsonPath().getString(Key_CustomerUpdate.idPathType);
                            isOCIF = idType.equals("OCIF") ? true : false;

                            String partyId = getIDForUser(partyResponseRetrieved, isOCIF);

                            // add latest sourceObjectRef to partyInfoInstance that needs to be updated
                            // start building partyInfoInstance
                            JSONObject partyInfoInstance = new JSONObject();
                            partyInfoInstance.put(Key_CustomerUpdate.ecifId, partyId);
                            partyInfoInstance.put(Key_CustomerUpdate.partyType, "P");
                            partyInfoInstance.put(Key_CustomerUpdate.sourceObjectRef, sourceRef);

                            // considering 3 buckets for update
                            for (int i = 0; i < 3; i++) {
                                ArrayList<HashMap> partyInfo = new ArrayList<>();
                                // from retrieve party with procedures response - get source Info
                                if (!source.equalsIgnoreCase("personInfo")) {
                                    partyInfo = partyResponseRetrieved
                                            .jsonPath()
                                            .getJsonObject(parties.get(source).get(Key_CustomerUpdate.partyInfoPath));
                                } else {
                                    // for person info is a hashMap and we need to add it to ArrayList
                                    partyInfo.add(partyResponseRetrieved
                                            .jsonPath()
                                            .getJsonObject(parties.get(source).get(Key_CustomerUpdate.partyInfoPath)));
                                }


                                // this means party to be created is not present so it will be always create and
                                // we will instantiate with new ArrayList and party bodyHandler will generate the proper body
                                if (partyInfo == null)
                                    partyInfo = new ArrayList<HashMap>();

                                partyObject = switch (source.toUpperCase()) {
                                    case "EMAILINFO" -> CustomerUpdateV2_API_Email.emailBodyFactory(partyInfo, dataSheetPartyInfo, partyInfoInstance, i);
                                    case "PHONEINFO" -> CustomerUpdateV2_API_Phone.phoneBodyFactory(partyInfo, dataSheetPartyInfo, partyInfoInstance, i);
                                    case "ADDRESSINFO" -> CustomerUpdateV2_API_Address.addressBodyFactory(partyInfo, dataSheetPartyInfo, partyInfoInstance, i);
                                    case "NAMEINFO" -> CustomerUpdateV2_API_Name.nameBodyFactory(partyInfo, dataSheetPartyInfo, partyInfoInstance, i);
                                    case "PERSONINFO" -> CustomerUpdateV2_API_Person.personBodyFactory(partyInfo, dataSheetPartyInfo, partyInfoInstance, i);
                                    case "OCCUPATIONINFO" -> CustomerUpdateV2_API_Occupation.occupationBodyFactory(partyInfo, dataSheetPartyInfo, partyInfoInstance, i);
                                    default -> throw new IllegalStateException("Unexpected value: " + source);
                                };
                                String partyObjectKey = (List.copyOf(partyObject.keySet()).get(0));
                                String[] keyInfo = partyObjectKey.split("\\|");
                                action = keyInfo[0];

                                JSONObject partyToBeProcessed = partyObject.get(partyObjectKey);

                                // make call and collect logs only if - create, delete Update
                                if (action.equals("CREATE") || action.equals("UPDATE") || action.equals("DELETE")) {
                                    Logger.logAction(partyToBeProcessed.toString());
                                    Logger.logAction("Ended getting JSON body.. ");
                                    request.body(partyToBeProcessed.toString());

                                    // PartyV2 API call Initiated.
                                    response = sendRequest(request, Method.POST, url);

                                    int statusCode = response.getStatusCode();
                                    Logger.logComment("Status Code: " + statusCode);
                                    if (statusCode == 200) {
                                        Logger.logComment(String.format("%s, %s user %s - API Success ", action, keyInfo[1], myUser.getKey()));
                                        callMessage = callMessage + CRLF + String.format("(SUCCESS) -  %s %s type : %s " + CRLF +
                                                "Transaction Reference: " + response.getBody().jsonPath().getString(ChannelServices_Base.Key.transactionReference) +
                                                CRLF + CRLF, action, keyInfo[1], keyInfo[2]);
                                    } else {
                                        Logger.logWarning(String.format("Unable to execute PartyV2 API - %s", statusCode));
                                        callMessage = callMessage + CRLF + String.format("(ERROR) - %s %s type : %s " + CRLF
                                                + "status: " + statusCode + CRLF +
                                                response.getBody().jsonPath().getString(ChannelServices_Base.Key.errorDetails), action, keyInfo[1], keyInfo[2]);
                                    }
                                }
                            }
                            callLog.put(myUser.getKey() + "-" + cardNumber, callMessage);
                            callMessage = "";
                        } else {
                            Logger.logComment(String.format("%s Retrieve Party API for user %s was not Successful. Please see logs !!!! ", source, myUser.getKey()));
                            callLog.put(myUser.getKey() + "-" + cardNumber, "partyResponseRetrieved - ERROR " + partyResponseRetrieved.jsonPath().getString("errorDetails.detailMessage"));
                        }
                    } else {
                        Logger.logComment(String.format("%s API for user %s was not Successful. Please see logs !!!! ", source, myUser.getKey()));
                        callLog.put(myUser.getKey() + "-" + cardNumber, getResponseRetrievePartyForUser(myUser.getKey()).jsonPath().getString("errorDetails.detailMessage"));
                    }
                }
            }
            collectLogs(source, callLog);
            callLog = new ConcurrentHashMap<>();
        }
    }


    public static void setupPartiesInfo() {
        Map<String, String> map = Map.ofEntries(
                new AbstractMap.SimpleEntry<String, String>("sourcePartyPath", "retrievePartyResponse.phoneInfo.phoneSourceObj"),
                new AbstractMap.SimpleEntry<String, String>("partyInfoPath", "retrievePartyResponse.phoneInfo")
        );
        parties.put("phoneInfo", map);
        map = Map.ofEntries(
                new AbstractMap.SimpleEntry<String, String>("sourcePartyPath", "retrievePartyResponse.emailInfo.phoneSourceObj"),
                new AbstractMap.SimpleEntry<String, String>("partyInfoPath", "retrievePartyResponse.emailInfo")
        );
        parties.put("emailInfo", map);
        map = Map.ofEntries(
                new AbstractMap.SimpleEntry<String, String>("sourcePartyPath", "retrievePartyResponse.addressInfo.phoneSourceObj"),
                new AbstractMap.SimpleEntry<String, String>("partyInfoPath", "retrievePartyResponse.addressInfo")
        );
        parties.put("addressInfo", map);
        map = Map.ofEntries(
                new AbstractMap.SimpleEntry<String, String>("partyInfoPath", "retrievePartyResponse.nameInfo")
        );
        parties.put("nameInfo", map);
        map = Map.ofEntries(
                new AbstractMap.SimpleEntry<String, String>("partyInfoPath", "retrievePartyResponse.personInfo"));
        parties.put("personInfo", map);
        map = Map.ofEntries(
                new AbstractMap.SimpleEntry<String, String>("partyInfoPath", "retrievePartyResponse.occupationInfo"));
        parties.put("occupationInfo", map);
    }

    public static String getCurrentLocalDateTimeStamp() {
        return LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss'Z'"));
    }

    public static String getCurrentLocalDateTimeStampWitDaysOffset(long days) {
        return LocalDateTime.now().plusDays(days)
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss'Z'"));
    }

    /**
     * Update parties provided in User
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^CHS - Update Parties$")
    public static void updateCustomerConnectParties() throws Exception {
        boolean dataLoad = AutomationData.isDataLoad();
        Logger.logAction("Customer Connect Update");
        if (dataLoad) {
            updatePartyV2Request(dataLoad, null, null);
        } else {
            updatePartyV2Request(dataLoad, AutomationData.getLoginUserId(), null);
        }
        Logger.logAction("Generate excel logs for Party Customer Update");
        generateXCellCallLogs("All_Parties");
    }

    @QAFTestStep
    @Given("^CHS - Update Parties - PhoneInfo$")
    public static void updateCustomerConnectPartiesPhone() throws Exception {
        boolean dataLoad = AutomationData.isDataLoad();
        Logger.logAction("Customer Connect Update PhoneInfo");
        if (dataLoad) {
            updatePartyV2Request(dataLoad, null, new ArrayList<>(Arrays.asList("phoneInfo")));
        } else {
            updatePartyV2Request(dataLoad, AutomationData.getLoginUserId(), new ArrayList<>(Arrays.asList("phoneInfo")));
        }
        Logger.logAction("Generate excel logs for Party Customer Update");
        generateXCellCallLogs("PhoneInfo");
    }

    @QAFTestStep
    @Given("^CHS - Update Parties - EmailInfo$")
    public static void updateCustomerConnectPartiesEmail() throws Exception {
        boolean dataLoad = AutomationData.isDataLoad();
        Logger.logAction("Customer Connect Update EmailInfo");
        if (dataLoad) {
            updatePartyV2Request(dataLoad, null, new ArrayList<>(Arrays.asList("emailInfo")));
        } else {
            updatePartyV2Request(dataLoad, AutomationData.getLoginUserId(), new ArrayList<>(Arrays.asList("emailInfo")));
        }
        Logger.logAction("Generate excel logs for Party Customer Update");
        generateXCellCallLogs("EmailInfo");
    }

    @QAFTestStep
    @Given("^CHS - Update Parties - AddressInfo$")
    public static void updateCustomerConnectPartiesAddress() throws Exception {
        boolean dataLoad = AutomationData.isDataLoad();
        Logger.logAction("Customer Connect Update AddressInfo");
        if (dataLoad) {
            updatePartyV2Request(dataLoad, null, new ArrayList<>(Arrays.asList("addressInfo")));
        } else {
            updatePartyV2Request(dataLoad, AutomationData.getLoginUserId(), new ArrayList<>(Arrays.asList("addressInfo")));
        }
        Logger.logAction("Generate excel logs for Party Customer Update");
        generateXCellCallLogs("AddressInfo");
    }

    @QAFTestStep
    @Given("^CHS - Update Parties - NameInfo$")
    public static void updateCustomerConnectPartiesName() throws Exception {
        boolean dataLoad = AutomationData.isDataLoad();
        Logger.logAction("Customer Connect Update NameInfo");
        if (dataLoad) {
            updatePartyV2Request(dataLoad, null, new ArrayList<>(Arrays.asList("nameInfo")));
        } else {
            updatePartyV2Request(dataLoad, AutomationData.getLoginUserId(), new ArrayList<>(Arrays.asList("nameInfo")));
        }
        Logger.logAction("Generate excel logs for Party Customer Update");
        generateXCellCallLogs("NameInfo");
    }

    @QAFTestStep
    @Given("^CHS - Update Parties - PersonInfo$")
    public static void updateCustomerConnectPartiesPerson() throws Exception {
        boolean dataLoad = AutomationData.isDataLoad();
        Logger.logAction("Customer Connect Update PersonInfo");
        if (dataLoad) {
            updatePartyV2Request(dataLoad, null, new ArrayList<>(Arrays.asList("personInfo")));
        } else {
            updatePartyV2Request(dataLoad, AutomationData.getLoginUserId(), new ArrayList<>(Arrays.asList("personInfo")));
        }
        Logger.logAction("Generate excel logs for Party Customer Update");
        generateXCellCallLogs("PersonInfo");
    }

    @QAFTestStep
    @Given("^CHS - Update Parties - OccupationInfo$")
    public static void updateCustomerConnectPartiesOccupation() throws Exception {
        boolean dataLoad = AutomationData.isDataLoad();
        Logger.logAction("Customer Connect Update OccupationInfo");
        if (dataLoad) {
            updatePartyV2Request(dataLoad, null, new ArrayList<>(Arrays.asList("occupationInfo")));
        } else {
            updatePartyV2Request(dataLoad, AutomationData.getLoginUserId(), new ArrayList<>(Arrays.asList("occupationInfo")));
        }
        Logger.logAction("Generate excel logs for Party Customer Update");
        generateXCellCallLogs("OccupationInfo");
    }
}
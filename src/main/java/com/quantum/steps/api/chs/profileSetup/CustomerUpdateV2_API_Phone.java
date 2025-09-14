/**
 * Handles Channel Service API's for updatePartyV2 API
 * Created by Michael Bujokas on 2021-11-12
 */
package com.quantum.steps.api.chs.profileSetup;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import cucumber.api.java.en.Given;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.JSONArray;
import org.json.simple.JSONObject;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Created by Michael Bujokas on Nov 4
 */

public class CustomerUpdateV2_API_Phone extends CustomerUpdateV2_API {

    private static final String PHONE = "PHONE";

    /**
     * Class to hold standard request or response Key's
     */
    public static class Key {
        protected static String ecifId = "ecifId";
        protected static String partyType = "partyType";
        protected static String areaCode = "areaCode";
        protected static String countryCode = "countryCode";
        protected static String startDate = "startDate";
        protected static String endDate = "endDate";
        protected static String lastVerifiedDate = "lastVerifiedDate";
        protected static String lastVerifiedUser = "lastVerifiedUser";
        protected static String lastVerifiedTransit = "lastVerifiedTransit";
        protected static String phoneNumber = "phoneNumber";
        protected static String phoneInfo = "phoneInfo";
        protected static String sourceObjectRefContact = "sourceObjectRefContact";
        protected static String sourceObjectRefPhone = "sourceObjectRefPhone";
        protected static String phoneType = "phoneType";
        protected static String validIndicatorDate = "validIndicatorDate";
        protected static String validIndicator = "validIndicator";
        protected static String sourceObjectRef = "sourceObjectRef";


        protected static String refKeyName = "refKeyName";
        protected static String refKeyTimestamp = "refKeyTimestamp";
        protected static String refKeyTxnId = "refKeyTxnId";
        protected static String refKeyUser = "refKeyUser";
        protected static String refKeyValue = "refKeyValue";

        protected static String refSourceSystem = "refSourceSystem";
        protected static String sourceObjectRefPartyContactMethod = "sourceObjectRefPartyContactMethod";
        protected static String phoneSourceObj = "phoneSourceObj";


        // phone jsonPaths from banking profile response
        protected static final String phoneSourceObjPath = "retrievePartyResponse.phoneInfo.phoneSourceObj";
        protected static final String phoneInfoPath = "retrievePartyResponse.phoneInfo";
        protected static final String partyId = "partyId";

        // phone jsonPaths from user data setup
        public static final String userPhoneInfoPath = "phoneInfo";

    }


    /**
     * @param phoneType   : Business "B", Home: "H", Mobile, "M"
     * @param countryCode e.g. 1
     * @param areaCode    e.g. 416
     * @param phoneNumber e.g. 4442222 ( no hyphens)
     * @return
     * @throws Exception
     */
    private static Response updatePartyV2RequestPhone(String phoneType, String countryCode, String areaCode, String phoneNumber) throws Exception {
        Logger.logAction("updatePartyV2 API POST call started....");
        Response response;

        RequestSpecification request = getCustomerConnectAPIRequestHeader();
        //additional headers for updatePartyV2.
        // URL to add updatePartyV2
        String url = String.format("%s%s", URL_Base_Channels, CustomerUpdateV2_API.updatePartyV2Base);
        Logger.logComment(url);

        Response partyResponse = RetrievePartyWithProcedures_API.retrievePartyRequest();
        List<String> phoneList = partyResponse.jsonPath().getList("retrievePartyResponse.phoneInfo");

        String newPhoneType = getPhoneType(phoneType);
        int index = 99;
        boolean newPhoneEntry = false;
        if (phoneList == null || phoneList.size() == 0) {
            Logger.logComment("no phone number exists on profile for type " + phoneType + ". Creating new one phone instance.");
            index = getPhoneIndex(newPhoneType);
            newPhoneEntry = true;
            Logger.logComment("INDEX is " + index);
        }

        if (index == 99) {
            for (int i = 0; i < phoneList.size(); i++) {
                if (partyResponse.jsonPath().getString("retrievePartyResponse.phoneInfo[" + i + "].phoneType").equals(newPhoneType)) {
                    index = i;
                    Logger.logComment("INDEX is " + i);
                    continue;
                }
            }
        }
        String startDate= "";
        String lastVerifiedDate = "";
        String lastVerifiedUser = "";
        String validIndicator = "";
        String validIndicatorDate = "";
        try {
            startDate = partyResponse.jsonPath().getString("retrievePartyResponse.phoneInfo[" + index + "].startDate");
            lastVerifiedDate = partyResponse.jsonPath().getString("retrievePartyResponse.phoneInfo[" + index + "].lastVerifiedDate");
            lastVerifiedUser = partyResponse.jsonPath().getString("retrievePartyResponse.phoneInfo[" + index + "].lastVerifiedUser");
            validIndicator = partyResponse.jsonPath().getString("retrievePartyResponse.phoneInfo[" + index + "].validIndicator");
            validIndicatorDate = partyResponse.jsonPath().getString("retrievePartyResponse.phoneInfo[" + index + "].validIndicatorDate");
        } catch (Exception e){
            startDate= "";
            lastVerifiedDate = "";
            lastVerifiedUser = "";
            validIndicator = "Y";
            validIndicatorDate = "";
        }


        List<String> refList = new ArrayList<>();
        refList.add(Key.refKeyName);
        refList.add(Key.refKeyTimestamp);
        refList.add(Key.refKeyTxnId);
        refList.add(Key.refKeyUser);
        refList.add(Key.refKeyValue);

        JSONObject body = new JSONObject();
        Logger.logAction("Started getting JSON body");

        /** START: Update PhoneInfo node **/
        JSONArray phoneInfo = new JSONArray();
        JSONObject phoneInfoInstance = new JSONObject();
        phoneInfoInstance.put(Key.areaCode, areaCode);
        phoneInfoInstance.put(Key.countryCode, countryCode);
        phoneInfoInstance.put(Key.startDate, startDate);
        phoneInfoInstance.put(Key.lastVerifiedDate, lastVerifiedDate);
        phoneInfoInstance.put(Key.lastVerifiedUser, lastVerifiedUser);
        phoneInfoInstance.put(Key.phoneNumber, phoneNumber);
        phoneInfoInstance.put(Key.phoneType, newPhoneType);
        phoneInfoInstance.put(Key.validIndicator, validIndicator);
        phoneInfoInstance.put(Key.validIndicatorDate, validIndicatorDate);

        JSONObject phoneSourceObj = new JSONObject();
        JSONArray sourceObjectRefContact = new JSONArray();
        JSONObject sourceObjectRefContactJSON = new JSONObject();

        JSONArray objectRef = new JSONArray();
        JSONObject objectRefJSON = new JSONObject();
        if (newPhoneEntry) {
            //do nothing
        } else {
            for (int j = 0; j < refList.size(); j++) {
                String s = partyResponse.jsonPath().getString("retrievePartyResponse.phoneInfo[" + index + "].phoneSourceObj.sourceObjectRefContact[0].objectRef[0]." + refList.get(j));
                objectRefJSON.put(refList.get(j), s);
            }
        }

        objectRef.put(objectRefJSON);

        if (!newPhoneEntry) {
            sourceObjectRefContactJSON.put(Key.refSourceSystem, partyResponse.jsonPath().getString("retrievePartyResponse.phoneInfo[" + index + "].phoneSourceObj.sourceObjectRefPartyContactMethod[0].refSourceSystem"));
            Logger.logComment(partyResponse.jsonPath().getString("retrievePartyResponse.phoneInfo[" + index + "].phoneSourceObj.sourceObjectRefContact[0].objectRef[0].refKeyName"));
        }


        JSONArray sourceObjectRefPartyContactMethod = new JSONArray();

        sourceObjectRefContactJSON.put("objectRef", objectRef);
        if (newPhoneEntry) {
            sourceObjectRefContactJSON = new JSONObject();
        }
        sourceObjectRefContact.put(sourceObjectRefContactJSON);

        objectRef = new JSONArray(); //re-initialize array
        JSONObject objectRefJSONPartyContactMethod1 = new JSONObject();
        if (!newPhoneEntry) {
            String s = partyResponse.jsonPath().getString("retrievePartyResponse.phoneInfo[" + index + "].phoneSourceObj.sourceObjectRefPartyContactMethod[0].objectRef[0].refKeyName");
            objectRefJSONPartyContactMethod1.put(Key.refKeyName, s);
            s = partyResponse.jsonPath().getString("retrievePartyResponse.phoneInfo[" + index + "].phoneSourceObj.sourceObjectRefPartyContactMethod[0].objectRef[0].refKeyValue");
            objectRefJSONPartyContactMethod1.put(Key.refKeyValue, s);
        }
        JSONObject objectRefJSONPartyContactMethod2 = new JSONObject();
        //loop through and assign value:  refKeyName,refKeyTimestamp,refKeyTxnId,refKeyUser
        for (int j = 0; j < refList.size() - 1; j++) {
            if (!newPhoneEntry) {
                String s = partyResponse.jsonPath().getString("retrievePartyResponse.phoneInfo[" + index + "].phoneSourceObj.sourceObjectRefPartyContactMethod[0].objectRef[1]." + refList.get(j));
                objectRefJSONPartyContactMethod2.put(refList.get(j), s);
            }
        }

        JSONObject objectRefJSONPartyContactMethod3 = new JSONObject();
        //loop through and assign value:  refKeyName,refKeyTimestamp,refKeyTxnId,refKeyUser
        for (int j = 0; j < refList.size() - 1; j++) {
            if (!newPhoneEntry) {
                String s = partyResponse.jsonPath().getString("retrievePartyResponse.phoneInfo[" + index + "].phoneSourceObj.sourceObjectRefPartyContactMethod[0].objectRef[2]." + refList.get(j));
                objectRefJSONPartyContactMethod3.put(refList.get(j), s);
            }
        }

        objectRef.put(objectRefJSONPartyContactMethod1);
        objectRef.put(objectRefJSONPartyContactMethod2);
        objectRef.put(objectRefJSONPartyContactMethod3);

        JSONObject sourceObjectRefPartyContactMethodJSON = new JSONObject();
        if (!newPhoneEntry) {
            sourceObjectRefPartyContactMethodJSON.put(Key.refSourceSystem, partyResponse.jsonPath().getString("retrievePartyResponse.phoneInfo[" + index + "].phoneSourceObj.sourceObjectRefPartyContactMethod[0].refSourceSystem"));
            sourceObjectRefPartyContactMethodJSON.put("objectRef", objectRef);
        }
        if (newPhoneEntry) {
            sourceObjectRefPartyContactMethodJSON = new JSONObject();
        }

        sourceObjectRefPartyContactMethod.put(sourceObjectRefPartyContactMethodJSON);

        JSONArray sourceObjectRefPhone = new JSONArray();
        JSONObject sourceObjectRefPhoneJSON = new JSONObject();

        JSONArray objectRefPhone = new JSONArray();
        JSONObject objectRefPhoneJSON = new JSONObject();
        //loop through and assign value:  refKeyName,refKeyTimestamp,refKeyTxnId,refKeyUser,refKeyValue
        if (newPhoneEntry) {
            objectRefPhoneJSON.put(new ArrayList<String>(0),"");
        } else {
            for (int j = 0; j < refList.size(); j++) {
                String s = partyResponse.jsonPath().getString("retrievePartyResponse.phoneInfo[" + index + "].phoneSourceObj.sourceObjectRefPhone[0].objectRef[0]." + refList.get(j));
                objectRefPhoneJSON.put(refList.get(j), s);
            }
        }

        objectRefPhone.put(objectRefPhoneJSON);
        if (newPhoneEntry) {
            sourceObjectRefPhoneJSON = new JSONObject();
        } else {
            sourceObjectRefPhoneJSON.put(Key.refSourceSystem, partyResponse.jsonPath().getString("retrievePartyResponse.phoneInfo[" + index + "].phoneSourceObj.sourceObjectRefPhone[0].refSourceSystem"));
        }
        sourceObjectRefPhoneJSON.put("objectRef", objectRefPhone);

        sourceObjectRefPhone.put(sourceObjectRefPhoneJSON);

        phoneSourceObj.put(Key.sourceObjectRefContact, sourceObjectRefContact);
        phoneSourceObj.put(Key.sourceObjectRefPartyContactMethod, sourceObjectRefPartyContactMethod);
        phoneSourceObj.put(Key.sourceObjectRefPhone, sourceObjectRefPhone);
        phoneInfoInstance.put(Key.phoneSourceObj, phoneSourceObj);
        phoneInfo.put(phoneInfoInstance);
        /** END: Update PhoneInfo node **/

        /** START: sourceObjectRef node **/
        JSONArray sourceObjectRef = new JSONArray();
        JSONObject sourceObjectRefInstance = new JSONObject();
        JSONArray objectRefList = new JSONArray();
        JSONObject objectRefJSON1 = new JSONObject();
        JSONObject objectRefJSON2 = new JSONObject();


        for (int j = 0; j < refList.size(); j++) {
            String s = partyResponse.jsonPath().getString("retrievePartyResponse.sourceObjectRef[0].objectRef[0]." + refList.get(j));
            objectRefJSON1.put(refList.get(j), s);
            s = partyResponse.jsonPath().getString("retrievePartyResponse.sourceObjectRef[0].objectRef[1]." + refList.get(j));
            objectRefJSON2.put(refList.get(j), s);
        }

        objectRefList.put(objectRefJSON1);
        objectRefList.put(objectRefJSON2);
        sourceObjectRefInstance.put(Key.refSourceSystem, "ECIF");
        sourceObjectRefInstance.put("objectRef", objectRefList);
        sourceObjectRef.put(sourceObjectRefInstance);
        /** END: sourceObjectRef node **/

        /** START: update Body **/
        body.put(Key.ecifId, getECIF());
        body.put(Key.partyType, "P");
        body.put(Key.phoneInfo, phoneInfo);
        body.put(Key.sourceObjectRef, sourceObjectRef);
        /** END: update Body **/

        Logger.logAction(body.toString());
        Logger.logAction("Ended getting JSON body.. ");
        request.body(body.toString());

        // updatePartyV2 API PUT call Initiated.
        response = sendRequest(request, Method.POST, url);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("Update Phone number API Success");
        } else {
            Logger.logWarning(String.format("Unable to execute updatePartyV2 API - %s", statusCode));
        }
        return response;
    }

    /**
     * Return 100000 if 0 business, 100001 if 1 Home or 100004 if 2 Mobile.
     * <p>
     * Throws error if none of these are found
     */
    public static int getPhoneIndex(String phoneID) throws Exception {
        switch (phoneID) {
            case "100000":
                return 0;
            case "100001":
                return 1;
            case "100004":
                return 2;
            default:
                throw new Exception(String.format("Phone type %s not recognized", phoneID));
        }
    }

    /**
     * Return 100001 if "B" business, 100000 if "H" Home or 100004 if "M" Mobile.
     * <p>
     * Throws error if none of these are found
     */
    public static String getPhoneType(String phoneType) throws Exception {
        switch (phoneType) {
            case "B":
                return "100001";
            case "H":
                return "100000";
            case "M":
                return "100004";
            default:
                throw new Exception(String.format("Phone type %s not recognized", phoneType));
        }
    }

    /**
     * @return String  ChannelServiceHeader header.
     * @throws Exception
     */
    private static String getChannelServiceHeader() throws Exception {
        return "{\"correlation\":{\"callPath\":\"CC\",\"myId\":\"60f3e41a-88dd-479f-be82-1fb4b6425ebd\",\"myTimeStamp\":\"2021-08-09T20:34:12.4289112-04:00\",\"requestId\":\"25a13e0e-5a2c-4768-8046-6e066f3a71ef\"},\"headerVersion\":\"1.1\",\"timeoutTime\":34000,\"what\":{\"keyValues\":\"{\\\"transactionReference\\\":[\\\"ea4574bb-b061-484b-999a-c6086a5edbce\\\"],\\\"retryCount\\\":[0]}\"},\"where\":{\"keyValues\":\"{\\\"internetProtocolAddressNumber\\\":\\\"10.12.103.208\\\",\\\"workstationNumber\\\":\\\"D0220A01QD005\\\"}\",\"originatorApplicationCatalogueId\":\"112\",\"originatorChannel\":\"BRN\",\"originatorLocationId\":\"D0220A01QD005\",\"originatorLocationType\":\"PWC\",\"originatorSessionId\":\"8c7466f3-2405-433e-94c5-f11f2c1c6834\"},\"who\":{\"employeeUserId\":\"SPTE59A\",\"employeeUserIdType\":\"AD\",\"keyValues\":\"{\\\"partyRoleType\\\":\\\"CUSTOMER\\\",\\\"currentTransit\\\":\\\"0220\\\",\\\"domicileTransit\\\":\\\"0220\\\",\\\"employeeBusinessUnitCode\\\":\\\"BB\\\",\\\"employeeLanguage\\\":\\\"en-CA\\\",\\\"EmployeeName\\\":\\\"SUPPORTENG.TR0159A@bmo.com\\\",\\\"EmployeePhoneNumber\\\":\\\"9056771205\\\",\\\"JobRole\\\":\\\"FSM\\\",\\\"JobRoleModifier\\\":\\\"FinancialServicesManager\\\"}\",\"partyAccessId\":\" \",\"partyAccessIdType\":\" \",\"partyMultiFactorAuthenticationIndicator\":\"0\"}}";
    }


    /** build json payload and action required for phone update/delete/create
     *
     * @param phoneInfo
     * @param userPhoneInfo
     * @param phoneInfoInstance
     * @param actIndex
     * @return
     * @throws Exception
     */
    public static HashMap<String, JSONObject> phoneBodyFactory(List<HashMap> phoneInfo, HashMap<String, String> userPhoneInfo, JSONObject phoneInfoInstance, int actIndex) throws Exception {

        HashMap<String, JSONObject> phoneObject = new HashMap();

        // get response phoneInfo based on phoneType - if present
        String phoneTypeFromData = CustomerUpdateV2_API_Phone.Key.phoneType + actIndex;
        if (userPhoneInfo.containsKey(phoneTypeFromData) && !(userPhoneInfo.get(phoneTypeFromData) == null)) {

            List<HashMap> phoneToBeUpdated = phoneInfo.stream()
                    .filter(phone -> phone.get(CustomerUpdateV2_API_Phone.Key.phoneType).equals(userPhoneInfo.get(phoneTypeFromData).replace(".0","")))
                    .collect(Collectors.toList());

            String action = Key_CustomerUpdate.action + actIndex;
            if (userPhoneInfo.containsKey(action)) {
                String actionValue = userPhoneInfo.get(action);
                switch (actionValue.toUpperCase()) {
                    case "UPDATE" -> {
                        if (phoneToBeUpdated.size() > 0) {
                            //update
                            phoneToBeUpdated.get(0).put(Key.areaCode, userPhoneInfo.get(Key.areaCode + actIndex).replace(".0",""));
                            phoneToBeUpdated.get(0).put(Key.countryCode, userPhoneInfo.get(Key.countryCode + actIndex).replace(".0",""));
                            phoneToBeUpdated.get(0).put(Key.phoneNumber, userPhoneInfo.get(Key.phoneNumber + actIndex).replace(".0",""));
                            phoneToBeUpdated.get(0).put(Key.phoneType, userPhoneInfo.get(Key.phoneType + actIndex).replace(".0",""));
                            phoneInfoInstance.put(Key.phoneInfo, phoneToBeUpdated);
                            phoneObject.put(Key_CustomerUpdate.actionUpdate.toUpperCase() +
                                    "|" + PHONE +
                                    "|" + userPhoneInfo.get(Key.phoneType + actIndex), phoneInfoInstance);
                        } else {
                            //create
                            phoneToBeUpdated = new ArrayList<>();
                            HashMap<String, List> phoneSourceObj = new HashMap();
                            HashMap phoneToBeCreated = new HashMap();
                            // data spreadsheet
                            phoneToBeCreated.put(Key.areaCode, userPhoneInfo.get(Key.areaCode + actIndex).replace(".0",""));
                            phoneToBeCreated.put(Key.countryCode, userPhoneInfo.get(Key.countryCode + actIndex).replace(".0",""));
                            phoneToBeCreated.put(Key.phoneNumber, userPhoneInfo.get(Key.phoneNumber + actIndex).replace(".0",""));
                            phoneToBeCreated.put(Key.phoneType, userPhoneInfo.get(Key.phoneType + actIndex).replace(".0",""));

                            // phoneSourceObj for create - empty
                            phoneSourceObj.put(Key.sourceObjectRefContact, new ArrayList());
                            phoneSourceObj.put(Key.sourceObjectRefPartyContactMethod, new ArrayList());
                            phoneSourceObj.put(Key.sourceObjectRefPhone, new ArrayList());
                            phoneToBeCreated.put(Key.phoneSourceObj, phoneSourceObj);

                            phoneToBeUpdated.add(phoneToBeCreated);

                            // assemble final phone object
                            phoneInfoInstance.put(Key.phoneInfo, phoneToBeUpdated);
                            phoneObject.put(Key_CustomerUpdate.actionCreate.toUpperCase() +
                                    "|" + PHONE +
                                    "|" + userPhoneInfo.get(Key.phoneType + actIndex), phoneInfoInstance);
                        }
                    }
                    case "DELETE" -> {
                        if (phoneToBeUpdated.size() > 0) {
                            phoneToBeUpdated.get(0).put(Key.endDate, getCurrentLocalDateTimeStamp());
                            phoneToBeUpdated.get(0).remove(Key.lastVerifiedDate);
                            phoneToBeUpdated.get(0).remove(Key.lastVerifiedUser);
                            phoneToBeUpdated.get(0).remove(Key.lastVerifiedTransit);
                            phoneToBeUpdated.get(0).remove(Key.areaCode);
                            phoneToBeUpdated.get(0).remove(Key.phoneNumber);
                            phoneToBeUpdated.get(0).remove(Key.countryCode);
                            phoneToBeUpdated.get(0).remove(Key.validIndicator);
                            phoneToBeUpdated.get(0).remove(Key.validIndicatorDate);
                            phoneToBeUpdated.get(0).remove(Key.startDate);

                            phoneInfoInstance.put(Key.phoneInfo, phoneToBeUpdated);
                            phoneInfoInstance.put(Key.partyId, phoneInfoInstance.get(Key.ecifId));
                            phoneInfoInstance.remove(Key.ecifId);
                            phoneObject.put(Key_CustomerUpdate.actionDelete.toUpperCase() +
                                    "|" + PHONE +
                                    "|" + userPhoneInfo.get(Key.phoneType + actIndex), phoneInfoInstance);
                        } else {
                            phoneObject.put(NOACTION, new JSONObject());
                        }
                    }
                    default -> phoneObject.put(NOACTION, new JSONObject());
                }
            } else {
                phoneObject.put(NOACTION, new JSONObject());
            }
        } else {
            phoneObject.put(NOACTION, new JSONObject());
        }
        return phoneObject;
    }


    @Given("CHS - Update Party Business Phone")
    public static void verifyUpdatePartyV2RequestBusinessPhoneResponse() throws Exception {
        Logger.logAction("verifying UpdatePartyV2RequestPhone Response About to Hit Retrieve Party for Business Phone");
        Response response = updatePartyV2RequestPhone("B", "1", "111", "9991111");
        String success = response.jsonPath().getString("success");
        Assert.assertEquals(success, "true");
    }

    /**
     * Verify verifyUpdatePartyV2RequestPhone Response is successful for Home phone
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("CHS - Update Party Home Phone")
    public static void verifyUpdatePartyV2RequestHomePhoneResponse() throws Exception {
        Logger.logAction("verifying UpdatePartyV2RequestPhone Response About to Hit Retrieve Party for Home Phone");
        Response response = updatePartyV2RequestPhone("H", "1", "111", "9991111");
        String success = response.jsonPath().getString("success");
        Assert.assertEquals(success, "true");
    }

}

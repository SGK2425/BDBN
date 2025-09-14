package com.quantum.steps.api.bos.westernUnion;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

import java.util.*;

public class BOS_InitSendMoneyTransfer extends BOS_Base {

    static ThreadLocal<Response> initIntSendMoneyTransferResponse = new ThreadLocal<>();
    static ThreadLocal<List<Map>> accountsList = ThreadLocal.withInitial(ArrayList::new);
    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API init Send Money Transfer
     *
     * @return response
     * @throws Exception
     */
    private static Response initSendMoneyTransfer (JSONObject BodyRq) throws Exception {
        Logger.logAction("BOS - WU Init Send Money Transfer");
        // URL init Send Money Transfer
        String url = String.format("%s%s", URL_Base, API.initSendMoneyTransfer);
        Logger.logComment(url);

        // Request Header
        JSONObject HdrRq = getHdrRq();

        // Request Body
        RequestSpecification request = requestBuilder(Node.initSendMoneyTransfer, HdrRq, BodyRq);

        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - initSendMoneyTransfer
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(ResponseType whatBodyType) {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                return BodyRq;
            default:
                break;
        }
        return null;
    }

    /*
     **************************************** Step Methods ****************************************
     * public methods that call the individual API's above and perform validation / logic based on step requirement
     */

    /**
     * Step: Western Union Money Transfer : Init SendMoneyTransfer
     * ********* NOTE: This needs to be called the first time prior to initiating any western union money transfer transaction *********
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Western Union Money Transfer : Init Send Money Transfer")
    public static Response bosInitSendMoneyTransfer() throws Exception {
        Logger.logStep("BOS - Western Union Money Transfer : Init Send Money Transfer");
        Response response = initSendMoneyTransfer(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.initSendMoneyTransfer), response);
        setInitIntSendMoneyTransferResponse(response);
        return response;
    }


    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Init IntRemit Landing Response globally so it can be used later
     *
     * @param response original init response whenever the init intRemitLanding API call is being made
     * @throws Exception
     */
    public static void setInitIntSendMoneyTransferResponse(Response response) throws Exception {
        initIntSendMoneyTransferResponse.set(response);
    }

    /**
     * Get Init IntRemit Landing Response globally so it can be used later
     *
     * @return original init response whenever the init intRemitLanding API call is being made
     * @throws Exception
     */
    public static Response getInitIntSendMoneyTransferResponse() throws Exception {
        return initIntSendMoneyTransferResponse.get();
    }

    /**
     * Set the list of eligible accounts
     * @param acctListMap
     * @throws Exception
     */
    public static void setAccountList(List<Map> acctListMap) throws Exception {
        accountsList.set(acctListMap);
    }

    /**
     * Get the list of eligible accounts
     *
     * @return
     * @throws Exception
     */
    public static List<Map> getAccountList() throws Exception {
        return accountsList.get();
    }
    /**
     * Get User Address to be validated from the InitSendMoney Transfer API
     *
     * @throws Exception
     */
    public static HashMap getAddressViaAPI() throws Exception {
        HashMap address = new HashMap();
        JSONObject body = new JSONObject();
        try {
                    address = (HashMap) initSendMoneyTransfer(body).jsonPath()
                            .getMap(String.format("%s.%s.%s", getResponseNode(Node.initSendMoneyTransfer), BodyRs, Key.contactInfo));

        } catch (Exception e) {
            e.printStackTrace();
        }
        return address;
    }

    /**
     * Extract Phone info from Profile in a hashmap to be used in execution data
     *
     * @return HashMap
     * @throws Exception
     */
    public static HashMap getPhonesFromAPI() throws Exception {
        HashMap phones = new HashMap();
        JSONObject body = new JSONObject();
        try {
            phones.put(Key.mobileTelephoneNumber, (HashMap) initSendMoneyTransfer(body).jsonPath()
                    .getMap(String.format("%s.%s.%s.%s", getResponseNode(Node.initSendMoneyTransfer), BodyRs, Key.contactInfo, Key.mobileTelephoneNumber)));
            phones.put(Key.businessTelephoneNumber, (HashMap) initSendMoneyTransfer(body).jsonPath()
                    .getMap(String.format("%s.%s.%s.%s", getResponseNode(Node.initSendMoneyTransfer), BodyRs, Key.contactInfo, Key.businessTelephoneNumber)));
            phones.put(Key.homeTelephoneNumber, (HashMap) initSendMoneyTransfer(body).jsonPath()
                    .getMap(String.format("%s.%s.%s.%s", getResponseNode(Node.initSendMoneyTransfer), BodyRs, Key.contactInfo, Key.homeTelephoneNumber)));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return phones;
    }

    /**
     * Get the name from init Send Money Transfer API
     * @return
     * @throws Exception
     */
    public static String getNameInfo() throws Exception {
        StringBuilder fullName = new StringBuilder();
        try{
            String firstName = getInitIntSendMoneyTransferResponse().jsonPath().get(String.format("%s.%s.%s.%s", getResponseNode(Node.initSendMoneyTransfer), BodyRs, Key.nameInfo,Key.firstName));
            String lastName = getInitIntSendMoneyTransferResponse().jsonPath().get(String.format("%s.%s.%s.%s", getResponseNode(Node.initSendMoneyTransfer), BodyRs, Key.nameInfo,Key.lastName));
            fullName.append(firstName).append(" ").append(lastName);
        }
        catch (Exception e) {
        e.printStackTrace();
        }
        return fullName.toString();
    }

    /**
     * Get List of Account Name to be displayed in Send Western Union Money Transfer form dropdown
     * @return List of account Name eligible to be displayed in the dropdown
     * @throws Exception
     */
    public static List<String> getAccountNamesFromAPI() throws Exception {
        // Get list of accounts from the initSendMoneyTransfer
        List<Map> accountsList = getInitIntSendMoneyTransferResponse().jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.initSendMoneyTransfer), BodyRs, Key.accountsToIR));
        setAccountList(accountsList);
        List<String> accountsToBeDisplayed = new ArrayList<>();
        for (Map account : accountsList) {
            String accountName = ((String)account.get(Key.name));
            accountsToBeDisplayed.add(accountName);
        }
        // Check if no accounts available.
        if (accountsToBeDisplayed.size() == 0) {
            String warningMsg = String.format("No Accounts found in Response '%s'", getResponseNode(Node.initSendMoneyTransfer));
            Logger.logWarning(warningMsg);
        }
        return accountsToBeDisplayed;
    }

    /**
     * Get the Address details from the API
     * @return
     * @throws Exception
     */
    public static String getAddress() throws Exception {
        HashMap response;
        StringBuilder address = new StringBuilder();
        response = getAddressViaAPI();

        if (!response.get("unitDesignator").equals("")) {
            address.append(response.get("unitDesignator"))
                    .append(" ");
        }
        if (!response.get("unitNumber").equals("")) {
            address.append(response.get("unitNumber"))
                    .append(", ");
        }
        if (!response.get(AutomationData.ProfileCustomerAddress.streetNumber).equals("")) {
            address.append(response.get(AutomationData.ProfileCustomerAddress.streetNumber))
                    .append(" ");
        }
        if (!response.get(AutomationData.ProfileCustomerAddress.streetName).equals("")) {
            address.append(response.get(AutomationData.ProfileCustomerAddress.streetName))
                    .append("\n");
        }

        if (!response.get(AutomationData.ProfileCustomerAddress.deliveryModeType).equals("")) {
            address.append(response.get(AutomationData.ProfileCustomerAddress.deliveryModeType))
                    .append(" ");
        }
        if (!response.get(AutomationData.ProfileCustomerAddress.deliveryModeIndicator).equals("")) {
            address.append(response.get(AutomationData.ProfileCustomerAddress.deliveryModeIndicator))
                    .append("\n");
        }
        if (!response.get(AutomationData.ProfileCustomerAddress.deliveryInstallationType).equals("")) {
            address.append(response.get(AutomationData.ProfileCustomerAddress.deliveryInstallationType))
                    .append(" ");
        }
        if (!response.get(AutomationData.ProfileCustomerAddress.deliveryInstallationQualifier).equals("")) {
            address.append(response.get(AutomationData.ProfileCustomerAddress.deliveryInstallationQualifier))
                    .append("\n");
        }
        if (!response.get(AutomationData.ProfileCustomerAddress.additionalDeliveryInfo).equals("")) {
            address.append(response.get(AutomationData.ProfileCustomerAddress.additionalDeliveryInfo))
                    .append(", ");
        }
        if (!response.get(AutomationData.ProfileCustomerAddress.building).equals("")) {
            address.append(response.get(AutomationData.ProfileCustomerAddress.building))
                    .append(", ");
        }
        if (!response.get(AutomationData.ProfileCustomerAddress.floor).equals("")) {
            address.append(response.get(AutomationData.ProfileCustomerAddress.floor))
                    .append("\n");
        }
        // add common address info
        if (!response.get(AutomationData.ProfileCustomerAddress.city).equals("")) {
            address.append(response.get(AutomationData.ProfileCustomerAddress.city))
                    .append(", ");
        }
        if (!response.get(AutomationData.ProfileCustomerAddress.province).equals("")) {
            address.append(response.get(AutomationData.ProfileCustomerAddress.province))
                    .append("\n");
        }
        if (!response.get("postalCode").equals("")) {
            String postalCode = response.get("postalCode").toString();
            address.append(postalCode,0,3).append(" ").append(postalCode,3,6);
        }
        return address.toString();
    }

    /**
     * Get the Phone details from the API
     * @return
     * @throws Exception
     */
    public static String getPhoneDetails() throws Exception {
        HashMap response;
        HashMap phoneInfo;
        String phoneNumber;
        StringBuilder westernUnionPhone = new StringBuilder();
        response = getPhonesFromAPI();
        if (!response.isEmpty()) {
            phoneInfo = (HashMap) response.get("homeTelephoneNumber");
            phoneNumber = phoneInfo.get("fullPhoneNumber").toString();
            if (!phoneNumber.equals("")) {
                westernUnionPhone
                        .append("(")
                        .append(phoneInfo.get(AutomationData.ProfileCustomerPhones.areaCode))
                        .append(")")
                        .append(phoneNumber, 3, 6)
                        .append("-")
                        .append(phoneNumber, 6, 10);
            } else {
                phoneInfo = (HashMap) response.get("businessTelephoneNumber");
                phoneNumber = phoneInfo.get("fullPhoneNumber").toString();
                if (!phoneNumber.equals("")) {
                    westernUnionPhone
                            .append("(")
                            .append(phoneInfo.get(AutomationData.ProfileCustomerPhones.areaCode))
                            .append(")")
                            .append(phoneNumber, 3, 6)
                            .append("-")
                            .append(phoneNumber, 6, 10);
                } else {
                    phoneInfo = (HashMap) response.get("mobileTelephoneNumber");
                    phoneNumber = phoneInfo.get("fullPhoneNumber").toString();
                    if (!phoneNumber.equals("")) {
                        westernUnionPhone
                                .append("(")
                                .append(phoneInfo.get(AutomationData.ProfileCustomerPhones.areaCode))
                                .append(")")
                                .append(phoneNumber, 3, 6)
                                .append("-")
                                .append(phoneNumber, 6, 10);
                    }
                }

            }
        }
        return westernUnionPhone.toString();
    }

    /**
     * Getting the index of the country based on Country name
     * @param countryToBeSearched
     * @return
     * @throws Exception
     */
    public static int getCountryIndexBasedOnName(String countryToBeSearched) throws Exception {
        List<Map> countryList = getInitIntSendMoneyTransferResponse().jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.initSendMoneyTransfer), BodyRs, Key.countryList));
        int indexForCountry = 0;
        for (Map country : countryList) {
            String countryName = ((String)country.get(Key.name));
            if(countryName.equalsIgnoreCase(countryToBeSearched)) {
                indexForCountry = (int) country.get(Key.index);
                break;
            }
        }
        return indexForCountry;
    }

    /**
     * Getting the French name of the Country passed
     * @param countryToBeSearched
     * @return
     */
    public static String getCountryNameInFrench(String countryToBeSearched) {
        String countryInFre = null;
            Locale frLocale = Locale.forLanguageTag("fr-CA");
            Locale searchLocale = new Locale(countryToBeSearched);
            Locale enLocale = Locale.forLanguageTag(searchLocale.getCountry());
            // Getting the French name of the country passed as parameter
            for (Locale locale : Locale.getAvailableLocales()) {
                if (locale.getDisplayCountry(enLocale).equals(countryToBeSearched)) {
                    countryInFre = locale.getDisplayCountry(frLocale);
                    Logger.logComment(String.format("Country in French is %s",countryInFre));
                    break;
                }
            }
        return countryInFre;
    }

    /**
     * Getting the index of the Account selected
     * @param accountSelected
     * @return
     * @throws Exception
     */
    public static int getAccountIndex(String accountSelected) throws Exception {
        List<Map> accountList = getInitIntSendMoneyTransferResponse().jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.initSendMoneyTransfer), BodyRs, Key.accountsToIR));
        int acctIndex = 0;
        for (Map acct : accountList) {
            String acctName = ((String)acct.get(Key.name));
            if(acctName.equalsIgnoreCase(accountSelected)) {
                acctIndex = (int) acct.get(Key.index);
                break;
            }
        }
        return acctIndex;
    }
}
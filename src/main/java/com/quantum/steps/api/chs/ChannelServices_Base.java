/**
 * Holds Base Methods for Channel Service API's
 * Created by roland.castelino on 2018-04-01
 */
package com.quantum.steps.api.chs;

import com.google.common.base.Joiner;
import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.BaseTest;
import com.quantum.steps.Logger;
import com.quantum.steps.api.API_Base;
import com.quantum.steps.api.chs.osfi.profileV1.BankingProfileV1;
import cucumber.api.java.en.Given;
import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import net.jodah.failsafe.RetryPolicy;
import org.apache.commons.lang.RandomStringUtils;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.json.simple.JSONObject;

import java.io.File;
import java.io.FileOutputStream;
import java.net.ConnectException;
import java.net.SocketException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

import static io.restassured.RestAssured.given;

public class ChannelServices_Base extends API_Base {

    public static final String CRLF = "\r\n";
    public static JSONObject usersData = new JSONObject();
    public static Map<String, ConcurrentHashMap<String, String>> generalCallLog = new ConcurrentHashMap<>();
    private static final String MODULE_PATH = System.getProperty("user.dir");
    private static final String FOLDER_NAME = "data";
    private static final String ERROR_CODE = "status";

    public static final RetryPolicy<Response> COMMON_RETRY_POLICY =
            new RetryPolicy<Response>()
                    .onFailure((a) -> Logger.logWarning("Api call failed but will retry 5 times at every 1 second(s)"))
                    .onRetry(e -> Logger.logAction(String.format("Failure %s. retrying again in 1 second(s) : ", e.getAttemptCount())))
                    .handle(ConnectException.class, SocketException.class)
                    .handleResultIf(response -> response.getStatusCode() != 200 &&
                            !response.jsonPath().getString(ERROR_CODE).equals(500))
                    .withDelay(Duration.ofSeconds(1))
                    .withMaxRetries(5);

    /**
     * Static Block to act as setup to initialize data
     */
    static {
        try {
            Logger.logComment("Channel Service Base - Static block");
            APISetupTestDataForExecution();
            setUpData();
            setBaseURLEndpoint();
        } catch (Exception e) {
            Logger.logWarning("Error - Channel Service Base Static block to initialize and setup failed");
            e.printStackTrace();
        }
    }

    // Base End Point of Channel Service
    public static String URL_Base;
    public static String URL_Base_OSFI;
    public static String URL_Base_Banking;
    public static String URL_Base_Channels;
    public static String URL_Base_Banking_Osft;

    public static final String XAPIKEY = "7399d9ce8ac96a6a26ed8dae1f4ad2be";

    /**
     * Class to hold standard request or response Key's
     */
    public static class Key {
        // to retrieve data from response
        public static String IdPathForECIF = "getInteractionRes.identification.id";
        public static String IdPathForOCIF = "retrievePartyResponse.ecifId";
        public static String sourceObjRef = "retrievePartyResponse.sourceObjectRef";

        // to setup data in request
        public static String ecifId = "ecifId";
        public static String partyType = "partyType";
        public static String sourceObjectRef = "sourceObjectRef";
        public static String paymentReferenceNumber = "paymentReferenceNumber";

        // used to access json response from execution
        public static final String login = "login";
        public static final String cardNumber = "cardNumber";

        // transaction reference when update call is successful
        public static String transactionReference = "transactionReference";
        public static String errorDetails = "errorDetails";
        public static final String errorCode = "getInteractionRes.result.code";

        public static final String recipientName = "recipientName";
        public static final String recipientEmailAddress = "recipientEmailAddress";
        public static final String transactionAmount = "transactionAmount";
        public static final String customerTransactionNumber = "customerTransactionNumber";
        public static final String transactionDate = "transactionDate";
    }

    // Setting ECIF,OCIF as a thread local since they are all shared among parallel tests and we need to retain value on thread.
    private static ThreadLocal<String> ECIF = ThreadLocal.withInitial(() -> "");
    private static ThreadLocal<String> OCIF = ThreadLocal.withInitial(() -> "");
    private static ThreadLocal<Response> BankingProfileResponse = new ThreadLocal<>();
    public static ThreadLocal<ConcurrentHashMap<String, Response>> ecifIdsForCards = ThreadLocal.withInitial(() -> new ConcurrentHashMap<>());

    public static ConcurrentHashMap<String, Response> getEcifIdsForCards() {
        return ecifIdsForCards.get();
    }

    public static void setEcifIdsForCards(ConcurrentHashMap<String, Response> ecifs) {
        ecifIdsForCards.set(ecifs);
    }

    /**
     * Setting ECIF value from ProfileV1 API to ECIF
     *
     * @throws Exception
     */
    protected static void setECIF(String Value) throws Exception {
        Logger.logComment(String.format("ECIF set to: %s", Value));
        ECIF.set(Value);
    }

    /**
     * Setting OCIF value from ProfileV1 API to OCIF
     *
     * @throws Exception
     */
    protected static void setOCIF(String Value) throws Exception {
        Logger.logComment(String.format("OCIF set to: %s", Value));
        OCIF.set(Value);
    }

    /**
     * Getting ECIF Value at the time of execution
     *
     * @throws Exception
     */
    public static String getECIF() throws Exception {
        return ECIF.get();
    }

    /**
     * Getting OCIF Value at the time of execution
     *
     * @throws Exception
     */
    public static String getOCIF() throws Exception {
        return OCIF.get();
    }

    /**
     * Re-setting ECIF to to Empty string.
     *
     * @throws Exception
     */
    protected static void resetECIF() throws Exception {
        Logger.logComment(String.format("Re-setting ECIF set empty string"));
        ECIF.set("");
    }

    /**
     * Re-setting OCIF to Empty string.
     *
     * @throws Exception
     */
    protected static void resetOCIF() throws Exception {
        Logger.logComment(String.format("Re-setting OCIF empty string"));
        OCIF.set("");
    }

    /**
     * Setting BankingProfileV1 from response for further usage
     *
     * @throws Exception
     */
    protected static void setBankingProfileV1(Response Value) throws Exception {
        Logger.logComment(String.format("Setting response of BankingProfileV1"));
        BankingProfileResponse.set(Value);
    }

    /**
     * Getting BankingProfileV1 Value at the time of execution
     *
     * @throws Exception
     */
    protected static Response getBankingProfileV1() throws Exception {
        return BankingProfileResponse.get();
    }

    /**
     * Re-setting BankingProfileV1 to Empty.
     *
     * @throws Exception
     */
    protected static void resetBankingProfileV1() throws Exception {
        Logger.logComment(String.format("Re-setting BankingProfileV1"));
        BankingProfileResponse.set(null);
    }

    /**
     * Gett ecif/ocif for user.
     *
     * @throws Exception
     */
    protected static String getIDForUser(Response response, Boolean isOCIF) throws Exception {
        Logger.logComment(String.format("Retrieve ecif for user"));
        if (response.getStatusCode() == 200) {
            if (isOCIF) {
                return response.jsonPath().getString(Key.IdPathForOCIF);
            } else {
                return response.jsonPath().getString(Key.IdPathForECIF);
            }
        }
        return null;
    }

    /**
     * Get Response for user.
     *
     * @throws Exception
     */
    public static Response getResponseRetrievePartyForUser(String user) throws Exception {
        Logger.logComment(String.format("Retrieve ecif for user " + user));
        return ecifIdsForCards.get().get(user);
    }

    /**
     * Get sourceObjRef
     *
     * @throws Exception
     */
    protected static ArrayList<Object> getSourceRefObject(String user) throws Exception {
        Logger.logComment(String.format("Retrieve sourceRefObject for user " + user));
        ArrayList source = null;
        Response userResp = ecifIdsForCards.get().get(user);
        if (userResp.getStatusCode() == 200) {
            source = userResp.jsonPath().getJsonObject(Key.sourceObjRef);
        }
        return source;
    }

    /**
     * Get sourceObjRef
     *
     * @throws Exception
     */
    protected static ArrayList<Object> getSourceRefObject(Response response) throws Exception {
        Logger.logComment(String.format("Retrieve sourceRefObject"));
        ArrayList source = null;
        if (response.getStatusCode() == 200) {
            source = response.jsonPath().getJsonObject(Key.sourceObjRef);
        }
        return source;
    }


    /**
     * API - Setup Test Data for Execution
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^API - Setup Test Data for Execution$")
    public static void APISetupTestDataForExecution() throws Exception {
        if (isUseAPI() && BaseTest.dataIsNotProvidedInProperty()) {
            Logger.logAction("Executing Setup for Channel Services Base");
            setBaseURLEndpoint();
        }
    }

    /**
     * Class to hold Auto Deposit related details
     */
    public static class AutoDeposit {
        public static String autoDepositBase = "/banking/etransfer/v4/autodeposit-registrations/";
        public static String addAutoDeposit = autoDepositBase + "?profileid=";
    }

    /**
     * Class to hold Profile related details
     */
    public static class Profile {
        public static String profileBase = "/banking/etransfer/v2/profiles";
        public static String profileRetail = profileBase + "?profileId=";
    }

    /**
     * Class to hold Recipient related details
     */
    public static class Recipient {
        public static String recipientBase = "/banking/etransfer/v3/recipients/";
        public static String recipientList = recipientBase + "?profileId=";
    }

    /**
     * Class to hold Money Request related details
     */
    public static class MoneyRequest {
        public static String moneyRequestBase = "/banking/etransfer/v4/requests/";
        public static String moneyRequestList = moneyRequestBase + "?profileId=";
    }

    /**
     * Class to hold Money Transfer related details
     */
    public static class MoneyTransfer {
        public static String moneyTransferBase = "/banking/etransfer/v4/transfers/";
        public static String moneyTransferList = moneyTransferBase + "?profileId=";
    }

    /**
     * Class to hold Customer Procedure API related details
     */
    public static class CustomerProcedure {
        public static String CustomerProcedureBase = "/api/olb/contact-handler/customerprocedure/CustomerProcedureOLB";
    }

    /**
     * Class to hold Customer Event API related details
     */
    public static class CustomerEvent {
        public static String CustomerEventBase = "/api/olb/party-reference-data-directory/partycontactpoint/update/olb/partycontactpoint";
    }

    /**
     * Class to hold Party API related details
     */
    public static class Party {
        public static String retrieveBase = "/customer/olb/party/v2/retrieve/olb";
        public static String confirmBase = "/api/olb/party-reference-data-directory/partyv2/confirm";
    }


    /**
     * Class to hold Banking profile v1 API related details
     */
    public static class BankingProfile {
        public static String bankingprofilevOneBase = "/api/mob/customer-products-and-services/custprofile/profile/snapshot";
    }

    /**
     * Class to hold Retrieve Party API related details
     */
    public static class RetrieveParty {
        public static String RetrievePartyBase = "/banking/secure/customer/cc/party/v2/retrievePartyWithProcedures";
    }

    /**
     * Class to hold CustomerUpdate Party API related details
     */
    public static class CustomerUpdateV2_API {
        public static String updatePartyV2Base = "/banking/secure/customer/cc/party/v2/update";
        public static String validateAddress = "/banking/secure/customer/cc/party-contact-point/validateAddressCC";
    }

    /**
     * Set the Base URL for Endpoint based on SIT environment
     *
     * @throws Exception
     */
    public static void setBaseURLEndpoint() throws Exception {
        Logger.logAction("Setting Base URL end point for execution");
        String envSIT = getSITEnvironmentFromSystemProperties();
        try {
            if (envSIT.equalsIgnoreCase(SIT_Environment.SIT1.toString())) {
                URL_Base = "https://api.olb-mob-ext-15255-qa1.external.venus.ocp4-qa.bmogc.net";
                URL_Base_OSFI = "https://apigw-priv-qa.bmogc.net:443/banking/secure1";
                URL_Base_Banking = "https://api.banking.secure.channels.qa1.bmogc.net";
                URL_Base_Banking_Osft = "http://api2-sit1.bmogc.net";
                URL_Base_Channels = "https://www.qa1.bmogc.net";
            } else if (envSIT.equalsIgnoreCase(SIT_Environment.SIT2.toString())) {
                URL_Base = "https://api.olb-mob-ext-15255-qa2.external.venus.ocp4-qa.bmogc.net";
                URL_Base_OSFI = "https://apigw-priv-qa.bmogc.net:443/banking/secure2";
                URL_Base_Banking = "https://api.banking.secure.channels.qa2.bmogc.net";
                URL_Base_Banking_Osft = "http://api2-sit2.bmogc.net";
                URL_Base_Channels = "https://www.qa2.bmogc.net";
            } else if (envSIT.equalsIgnoreCase(SIT_Environment.SIT3.toString())) {
                URL_Base = "https://api.olb-mob-ext-15255-qa3.external.venus.ocp4-qa.bmogc.net";
                URL_Base_OSFI = "https://apigw-priv-qa.bmogc.net:443/banking/secure3";
                URL_Base_Banking = "https://api.banking.secure.channels.qa3.bmogc.net";
                URL_Base_Banking_Osft = "http://api2-sit3.bmogc.net";
                URL_Base_Channels = "https://www.qa3.bmogc.net";
            } else if (envSIT.equalsIgnoreCase(SIT_Environment.SIT8.toString())) {
                URL_Base = "https://api.olb-mob-ext-15255-qa8.external.venus.ocp4-qa.bmogc.net";
                URL_Base_OSFI = "https://apigw-priv-qa.bmogc.net:443/banking/secure8";
                URL_Base_Banking = "https://api.banking.secure.channels.qa8.bmogc.net";
                URL_Base_Banking_Osft = "http://api2-sit8.bmogc.net";
                URL_Base_Channels = "https://www.qa8.bmogc.net";
            } else {
                Logger.logWarning(String.format("SIT Environment is NOT supported: %s", envSIT));
                throw new RuntimeException(String.format("SIT Environment is NOT supported: %s", envSIT));
            }
            setSITEnvironment(envSIT);
            Logger.logComment(String.format("Execution is in '%s' Environment.\nEndpoint to use for Channel Service is: %s.\nEndpoint for OSFI Channel is: %s \nEndpoint for BankingProfileV1 is: %s", envSIT, URL_Base, URL_Base_OSFI, URL_Base_Banking));

        } catch (Exception ex) {
            Logger.logWarning(String.format("SIT env NOT found: %s", envSIT));
            throw new RuntimeException(String.format("SIT env NOT found: %s", envSIT));
        }
    }

    /**
     * setup data to the same structure in order to be reused by both processes ( Data load and test)
     * in different party updates
     *
     * @throws Exception
     */
    private static void setUpData() throws Exception {
        if (!System.getProperty("dataLoad").equals("true")) {
            usersData.put(AutomationData.getLoginUserId(), AutomationData.jsonTestData.get());
        } else {
            usersData = AutomationData.jsonTestData.get();
        }
    }

    /**
     * Get Corr Id (Request Id)
     *
     * @return corr id
     */
    private static String getCorrId() {
        String coddId = "CHREQ" + RandomStringUtils.randomAlphanumeric(21).toUpperCase();
        Logger.logComment(String.format("Corr Id: %s", coddId));
        return "\"" + coddId + "\"";
    }

    /**
     * This method handles returns channelserviceheader with ecif and ocif
     *
     * @param isOcifEcifNeeded - Using to get Ocif and Ecif values from BankingProfileV1.
     * @return ChannelServiceHeader
     */
    private static String getChannelServiceHeader(boolean isOcifEcifNeeded) throws Exception {
        //Get the card number from API Base :
        String currentCard = AutomationData.getCardNumber();
        //Based on isOcifEcifNeeded expression,we call BankingProfileV1 to get ECIF and OCIF.If currentCard is same for all runs, calling will be made for first time.
        if (isOcifEcifNeeded) {
            //verifying if getcurrentcard is null.
            if (AutomationData.getCurrentCard() == null) {
                AutomationData.setCurrentCard(currentCard);
                //call to retrieve ECIF and OCIF values.
                BankingProfileV1.setEcifOcifFromBankingProfileV1();
            } else if (AutomationData.getCurrentCard().equalsIgnoreCase(currentCard)) {
                Logger.logComment("Found test execution is running for same card. No Call made to bankingprofilev1 \n Re-using ECIF: " + getECIF() + " OCIF: " + getOCIF());
            } else {
                Logger.logComment("Found test execution is changed to different card.Calling bankingprofilev1 api as we need to get ECIF and OCIF");
                AutomationData.setCurrentCard(currentCard);
                resetECIF();
                resetOCIF();
                //call to retrieve ECIF and OCIF values.
                BankingProfileV1.setEcifOcifFromBankingProfileV1();
            }
        } else if (!currentCard.equalsIgnoreCase(AutomationData.getCurrentCard())) {
            //when card moves to next iteration and 'isOcifEcifNeeded' is false,
            //Then script is using old ecif and ecif, when card changes and 'isOcifEcifNeeded' is false
            // We must reset OCIF and ECIF values from previous card.
            resetECIF();
            resetOCIF();
        }

        if (AutomationData.isDebitCard()) {
            if (AutomationData.isDebitCardRetail()) {
                Logger.logComment("Get Channel Service Header for customerType RETAIL");
                return "{\"requestId\": " + getCorrId() + ",\"customerType\": \"RETAIL\",\"ecifId\": \"" + getECIF() + "\",\"ocifId\": \"" + getOCIF() + "\",\"cardNo\": \"" + currentCard + "\",\"sourceIP\": \"206.47.6.162\",\"cardType\": \"BANK_DEBITCARD\",\"sourceChannelSessionID\":\"eK2KwrwtF7D-SK7UjdIphz6\",\"sourceChannel\":\"OLB\"}";
            } else {
                Logger.logComment("Get Channel Service Header for customerType COMMERCIAL");
                return "{\"requestId\": " + getCorrId() + ",\"customerType\": \"COMMERCIAL\",\"ecifId\": \"" + getECIF() + "\",\"ocifId\": \"" + getOCIF() + "\",\"cardNo\": \"" + currentCard + "\",\"sourceIP\": \"206.47.6.162\",\"cardType\": \"BANK_DEBITCARD\",\"sourceChannelSessionID\":\"eK2KwrwtF7D-SK7UjdIphz6\",\"sourceChannel\":\"OLB\"}";
            }
        } else if (AutomationData.isCreditCard()) {
            Logger.logComment("Get Channel Service Header for customerType Credit Card-Master or Visa");
            return "{\"requestId\": " + getCorrId() + ",\"customerType\": \"RETAIL\",\"ecifId\": \"" + getECIF() + "\",\"ocifId\": \"" + getOCIF() + "\",\"cardNo\": \"" + currentCard + "\",\"sourceIP\": \"206.47.6.162\",\"cardType\": \"MASTERCARD\",\"sourceChannelSessionID\":\"eK2KwrwtF7D-SK7UjdIphz6\",\"sourceChannel\":\"OLB\"}";
        } else {
            Logger.logWarning(String.format("Unable to Select Credit Card Type from ChannelService Header"));
            throw new Exception(String.format("Unable to Select Credit Card Type from ChannelService Header,For Card:", currentCard));
        }
    }

    /**
     * Overloaded method
     * This method handles returns channelserviceheader with ecif and ocif
     *
     * @param isOcifEcifNeeded - Using to get Ocif and Ecif values from BankingProfileV1.
     * @param cardNumber       - cardNumber used to retrieve ECIF ID
     * @return ChannelServiceHeader
     */
    private static String getChannelServiceHeader(boolean isOcifEcifNeeded, String cardNumber) throws Exception {
        //Based on isOcifEcifNeeded expression,we call BankingProfileV1 to get ECIF and OCIF.If currentCard is same for all runs, calling will be made for first time.
        if (isOcifEcifNeeded) {
            //verifying if getcurrentcard is null.
            if (AutomationData.getCurrentCard() == null) {
                AutomationData.setCurrentCard(cardNumber);
                //call to retrieve ECIF and OCIF values.
                BankingProfileV1.setEcifOcifFromBankingProfileV1(cardNumber);
            } else if (AutomationData.getCurrentCard().equalsIgnoreCase(cardNumber)) {
                Logger.logComment("Found test execution is running for same card. No Call made to bankingprofilev1 \n Re-using ECIF: " + getECIF() + " OCIF: " + getOCIF());
            } else {
                Logger.logComment("Found test execution is changed to different card.Calling bankingprofilev1 api as we need to get ECIF and OCIF");
                AutomationData.setCurrentCard(cardNumber);
                resetECIF();
                resetOCIF();
                //call to retrieve ECIF and OCIF values.
                BankingProfileV1.setEcifOcifFromBankingProfileV1();
            }
        } else if (!cardNumber.equalsIgnoreCase(AutomationData.getCurrentCard())) {
            //when card moves to next iteration and 'isOcifEcifNeeded' is false,
            //Then script is using old ecif and ecif, when card changes and 'isOcifEcifNeeded' is false
            // We must reset OCIF and ECIF values from previous card.
            resetECIF();
            resetOCIF();
        }

        if (AutomationData.isDebitCard(cardNumber)) {
            if (AutomationData.isDebitCardRetail(cardNumber)) {
                Logger.logComment("Get Channel Service Header for customerType RETAIL");
                return "{\"requestId\": " + getCorrId() + ",\"customerType\": \"RETAIL\",\"ecifId\": \"" + getECIF() + "\",\"ocifId\": \"" + getOCIF() + "\",\"cardNo\": \"" + cardNumber + "\",\"sourceIP\": \"206.47.6.162\",\"cardType\": \"BANK_DEBITCARD\",\"sourceChannelSessionID\":\"eK2KwrwtF7D-SK7UjdIphz6\",\"sourceChannel\":\"OLB\"}";
            } else {
                Logger.logComment("Get Channel Service Header for customerType COMMERCIAL");
                return "{\"requestId\": " + getCorrId() + ",\"customerType\": \"COMMERCIAL\",\"ecifId\": \"" + getECIF() + "\",\"ocifId\": \"" + getOCIF() + "\",\"cardNo\": \"" + cardNumber + "\",\"sourceIP\": \"206.47.6.162\",\"cardType\": \"BANK_DEBITCARD\",\"sourceChannelSessionID\":\"eK2KwrwtF7D-SK7UjdIphz6\",\"sourceChannel\":\"OLB\"}";
            }
        } else if (AutomationData.isCreditCard(cardNumber)) {
            Logger.logComment("Get Channel Service Header for customerType Credit Card-Master or Visa");
            return "{\"requestId\": " + getCorrId() + ",\"customerType\": \"RETAIL\",\"ecifId\": \"" + getECIF() + "\",\"ocifId\": \"" + getOCIF() + "\",\"cardNo\": \"" + cardNumber + "\",\"sourceIP\": \"206.47.6.162\",\"cardType\": \"MASTERCARD\",\"sourceChannelSessionID\":\"eK2KwrwtF7D-SK7UjdIphz6\",\"sourceChannel\":\"OLB\"}";
        } else {
            Logger.logWarning(String.format("Unable to Select Credit Card Type from ChannelService Header"));
            throw new Exception(String.format("Unable to Select Credit Card Type from ChannelService Header,For Card:", cardNumber));
        }
    }


    /**
     * This method handles returns channelserviceheader with out ecif and ocif
     *
     * @return ChannelServiceHeader
     */
    private static String getChannelServiceHeader() throws Exception {
        Logger.logAction("Getting CHS Header");
        return getChannelServiceHeader(false);
    }

    /**
     * Get Request Headers
     *
     * @return RequestSpecification headers
     */
    public static RequestSpecification getRequestHeader() throws Exception {
        Logger.logAction("Started Getting RequestHeaders Default....");
        RestAssured.useRelaxedHTTPSValidation();
        RequestSpecification request = given();
        request = getRequestHeader(false);
        return request;
    }

    /**
     * overloaded method to be used with new approach: reading all cards from excel(json) file and parse all cards
     * in the file to generate ecifIDs
     * Get Request Headers
     *
     * @return RequestSpecification headers
     */
    protected static RequestSpecification getRequestHeader(String cardNumber) throws Exception {
        Logger.logAction("Started Getting RequestHeaders Default....");
        RestAssured.useRelaxedHTTPSValidation();
        RequestSpecification request = given();
        request = getRequestHeader(true, cardNumber);
        return request;
    }

    /**
     * Send CHS request with Proxy disabled. Will enable proxy after request is sent.
     *
     * @param request     RequestSpecification
     * @param requestType Method Type POST / GET etc
     * @param url         endpoint
     * @return response
     * @throws Exception
     */
    protected static Response sendRequest(RequestSpecification request, Method requestType, String url) throws Exception {
        // CHS API need the system proxy to be removed

        Response response;
        response = API_Base.sendRequest(request, requestType, url, false);

        // Set the Proxy so that Perfecto execution can continue.
        return response;
    }

    /**
     * overloaded method to be used with new approach: reading all cards from excel(json) file and parse all cards
     * in the file to generate ecifIDs
     * Get Request Headers for API's
     *
     * @param isOcifEcifNeeded boolean condition to get ocifecif
     * @return RequestSpecification headers
     */
    protected static RequestSpecification getRequestHeader(boolean isOcifEcifNeeded, String cardNumber) throws Exception {
        Logger.logAction("Processing getRequestHeader.....");
        RestAssured.useRelaxedHTTPSValidation();
        RequestSpecification request = given();
        String channelServiceHeader = getChannelServiceHeader(isOcifEcifNeeded, cardNumber);
        Logger.logComment("ChannelServiceHeader: " + channelServiceHeader);
        request.header("Accept", "application/json");
        request.header("Content-Type", "application/json");
        request.header("ChannelServiceHeader", channelServiceHeader);
        return request;
    }

    /**
     * Get Request Headers for API's
     *
     * @param isOcifEcifNeeded boolean condition to get ocifecif
     * @return RequestSpecification headers
     */
    protected static RequestSpecification getRequestHeader(boolean isOcifEcifNeeded) throws Exception {
        Logger.logAction("Processing getRequestHeader.....");
        RestAssured.useRelaxedHTTPSValidation();
        RequestSpecification request = given();
        String channelServiceHeader = getChannelServiceHeader(isOcifEcifNeeded);
        Logger.logComment("ChannelServiceHeader: " + channelServiceHeader);
        request.header("Accept", "application/json");
        request.header("Content-Type", "application/json");
        request.header("ChannelServiceHeader", channelServiceHeader);
        return request;
    }


    /**
     * Provides additional headers for OSFI API's
     *
     * @param request RequestSpecification
     * @return RequestSpecification request
     */
    protected static RequestSpecification additionalHeadersOSFI(RequestSpecification request) {
        Logger.logAction("Adding reusable Additional headers to default headers.");
        request.header("country", "CAN");
        request.header("x-api-key", "be3c6d7d790b7588c1483b19e6fb3743");
        request.header("ChannelServiceHeaderType", "channelserviceheaderfmt2ver1");
        return request;
    }

    /**
     * getAccountNumberFromBankingProfileV1 is used to get first account number from BankingProfileV1. It only return One MECH account
     *
     * @throws Exception
     */
    protected static String getAccountNumberFromBankingProfileV1() throws Exception {
        String accountNumber = "";
        try {
            if (getBankingProfileV1().statusCode() == 200) {
                List<Map> categoriesCount = getBankingProfileV1().jsonPath().getList("categories");
                for (int i = 0; i < categoriesCount.size(); i++) {
                    if (getBankingProfileV1().jsonPath().getString(String.format("categories[%d].categoryName", i)).equalsIgnoreCase("Bank Accounts")) {
                        accountNumber = getBankingProfileV1().jsonPath().getString(String.format("categories[%d].products[0].accountNumber", i));
                        Logger.logComment("Account number found " + accountNumber);
                    }
                }
            }
        } catch (Exception ex) {
            Logger.logWarning("We were not able to get latest account number from BankingprofileV1 api");
        }
        return accountNumber;
    }

    /**
     * Get Request Headers for API's
     *
     * @return RequestSpecification headers
     */
    protected static RequestSpecification getCustomerConnectAPIRequestHeader() throws Exception {
        Logger.logAction("Processing getRequestHeader.....");
        RestAssured.useRelaxedHTTPSValidation();
        RequestSpecification request = given();
        String channelServiceHeader = getCustomerConnectChannelServiceHeader();
        Logger.logComment("ChannelServiceHeader: " + channelServiceHeader);
        request.header("Accept", "application/json");
        request.header("Content-Type", "application/json");
        request.header("ChannelServiceHeader", channelServiceHeader);
        request.header("country", "CAN");
        request.header("x-API-Key", "b69760c5-918b-40c3-a51b-51e2115e7b9a");
        request.header("ChannelServiceHeaderType", "channelServiceHeaderFmt1Ver1");
        request.header("Accept-Encoding", "gzip,deflate");
        request.header("Origin", "*.bmogc.net");
        request.header("Authorization", "Basic cmxham9pZUBwZXJjb21xYS5hZHJvb3RxYS5ibW9nYy5uZXQ6Ym1vUEBzczIwMjQ=");
        request.header("Connection", "Keep-Alive");
        request.header("User-Agent", "Apache-HttpClient/4.5.2 (Java/1.8.0_162)");
        return request;
    }

    /**
     * @return String  ChannelServiceHeader header.
     * @throws Exception
     */
    private static String getCustomerConnectChannelServiceHeader() throws Exception {
        return "{\"correlation\":{\"callPath\":\"CC\",\"myId\":\"60f3e41a-88dd-479f-be82-1fb4b6425ebd\",\"myTimeStamp\":\"2021-08-09T20:34:12.4289112-04:00\",\"requestId\":\"25a13e0e-5a2c-4768-8046-6e066f3a71ef\"},\"headerVersion\":\"1.1\",\"timeoutTime\":34000,\"what\":{\"keyValues\":\"{\\\"transactionReference\\\":[\\\"ea4574bb-b061-484b-999a-c6086a5edbce\\\"],\\\"retryCount\\\":[0]}\"},\"where\":{\"keyValues\":\"{\\\"internetProtocolAddressNumber\\\":\\\"10.12.103.208\\\",\\\"workstationNumber\\\":\\\"D0220A01QD005\\\"}\",\"originatorApplicationCatalogueId\":\"112\",\"originatorChannel\":\"BRN\",\"originatorLocationId\":\"D0220A01QD005\",\"originatorLocationType\":\"PWC\",\"originatorSessionId\":\"8c7466f3-2405-433e-94c5-f11f2c1c6834\"},\"who\":{\"employeeUserId\":\"SPTE59A\",\"employeeUserIdType\":\"AD\",\"keyValues\":\"{\\\"partyRoleType\\\":\\\"CUSTOMER\\\",\\\"currentTransit\\\":\\\"0220\\\",\\\"domicileTransit\\\":\\\"0220\\\",\\\"employeeBusinessUnitCode\\\":\\\"BB\\\",\\\"employeeLanguage\\\":\\\"en-CA\\\",\\\"EmployeeName\\\":\\\"SUPPORTENG.TR0159A@bmo.com\\\",\\\"EmployeePhoneNumber\\\":\\\"9056771205\\\",\\\"JobRole\\\":\\\"FSM\\\",\\\"JobRoleModifier\\\":\\\"FinancialServicesManager\\\"}\",\"partyAccessId\":\" \",\"partyAccessIdType\":\" \",\"partyMultiFactorAuthenticationIndicator\":\"0\"}}";
    }

    /**
     * collect logs in a general log collector for all parties updated
     * in order to be parsed when process is done to have excel file generated
     *
     * @param partyInvolved
     * @param callLogsResults
     * @throws Exception
     */
    public static void collectLogs(String partyInvolved, ConcurrentHashMap<String, String> callLogsResults) throws Exception {
        generalCallLog.put(partyInvolved, callLogsResults);
    }


    /**
     * parse collected logs and generate excel file for each user-party updated
     *
     * @param whichParty
     * @throws Exception
     */
    public static void generateXCellCallLogs(String whichParty) throws Exception {
        HashMap<String, Integer> headerMapping = new HashMap<>();
        Workbook workbook = new XSSFWorkbook();
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime());
        Sheet sheet = workbook.createSheet("CallLogs");

        // create header row
        Row header = sheet.createRow(0);

        //setup styling
        CellStyle headerStyle = workbook.createCellStyle();

        XSSFFont font = ((XSSFWorkbook) workbook).createFont();
        font.setFontName("Arial");
        font.setBold(true);
        headerStyle.setFont(font);

        CellStyle style = workbook.createCellStyle();
        style.setWrapText(true);

        // create first column
        int colHeader = 0;
        Cell headerCell = header.createCell(colHeader);
        headerCell.setCellValue("Users");
        headerCell.setCellStyle(headerStyle);
        headerMapping.put("Users", colHeader);

        // parse call log and generate excel file for execution
        try {
            // create excel header/columns from execution and save each column for each party in header
            for (String key : generalCallLog.keySet()) {
                colHeader++;
                headerCell = header.createCell(colHeader);
                headerCell.setCellValue(key);
                headerCell.setCellStyle(headerStyle);
                headerMapping.put(key, colHeader);
            }
            String jsonPath = Key.login + "." + Key.cardNumber;
            int userRow = 1;
            // parse users in logs and get logs from each execution and setup column for each party
            for (var user : usersData.entrySet()) {
                Map.Entry<String, JSONObject> myUser = (Map.Entry<String, JSONObject>) user;
                // parsing users data and create first cell with user+card info
                String cardNumber = JsonPath.given(myUser.getValue().toString()).getString(jsonPath);
                String excelUser = myUser.getKey() + "-" + cardNumber;
                Row row = sheet.createRow(userRow);
                Cell cell = row.createCell(0);
                cell.setCellValue(excelUser);
                cell.setCellStyle(style);

                // parse logs and extract logs for each action per user+card info
                for (String action : generalCallLog.keySet()) {
                    ConcurrentHashMap<String, String> executionForAction = generalCallLog.get(action);
                    cell = row.createCell(headerMapping.get(action));
                    cell.setCellValue(executionForAction.get(excelUser));
                    cell.setCellStyle(style);

                }
                userRow++;
            }
        } catch (Exception e) {
            Logger.logComment("Exception during call logs parsing : => " + e);
        }
        // write excel to disk and close workbook
        String fileLocation = Joiner.on(File.separator).join(MODULE_PATH, FOLDER_NAME, "CustomerUpdateLogs_" + whichParty + "_" + timeStamp + ".xlsx");
        FileOutputStream outputStream = new FileOutputStream(fileLocation);
        workbook.write(outputStream);
        workbook.close();
    }

}

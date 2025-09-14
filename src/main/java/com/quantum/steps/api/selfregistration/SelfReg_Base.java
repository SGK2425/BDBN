package com.quantum.steps.api.selfregistration;

import com.jayway.jsonpath.JsonPath;
import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.API_Base;
import com.quantum.steps.api.chs.ChannelServices_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.ContentType;
import io.restassured.http.Cookie;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;
import org.testng.Assert;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static com.quantum.steps.db.DataBaseOLB.removeCardScript;

public class SelfReg_Base extends API_Base {
    // Base End Point of SELF REG API
    protected static String SELFREG_URL_CheckIn;
    protected static String SELFREG_URL_PrepareReg;
    protected static String SELFREG_URL_CreatePassword;

    protected static String SELFREG_URL_CheckCreditCard;
    protected static String SELFREG_URL_CheckCreditCustomer;
    protected static String SELFREG_URL_CreateCreditCardPassword;
//    protected static String SELFREG_URL_Base4;

    protected static String SELFREG_HDR = "integrationResHeader";
    protected static String RESPONSE_CODE = "responsecode";
    protected static String XAPIKEY = "48eb30959d2f2216c0f316acf27d67eb";
    protected static String XAPICREDITKEY = "7a9a4f45b4e3af18a33f60b9a302091c";
    protected static String ACCEPTLANGUAGE = "EN";
    protected static String X_CHANNELTYPE = "WEB";
    protected static String X_BMO_APP = "selfreg";
    protected static String TXID = "19f0f5c428801206548cabec00fe16e5";
    protected static String DEVICE_VERSION = "version=3.6_1";
    protected static Map<String, String> cookies = new HashMap<String, String>();

    protected static ThreadLocal<String> rqUID = ThreadLocal.withInitial(() -> UUID.randomUUID().toString());

    public static class Key {
        public static final String rqUID = "rqUID";
        public static final String fbc = "fbc";
        public static final String fbcPassword = "fbcPassword";
        public static final String passwordInfo = "passwordInfo";

        public static final String fbcInfo = "fbcInfo";
        public static final String phoneNumber = "phoneNumber";
        public static final String prepareRegistration = "prepareRegistration";
    }

    public SelfReg_Base() throws Exception {
        Logger.logAction("Setting Base URL end point for execution");
        String selfBaseRegURL = AutomationData.Environments.getSelfRegEnvironment();
        SELFREG_URL_CheckIn = selfBaseRegURL + "/api/slfreg/issued-device-administration/self-registration/api/checkInformation/v5";
        SELFREG_URL_PrepareReg = selfBaseRegURL + "/api/slfreg/issued-device-administration/self-registration/api/prepareRegistration/v5";
        SELFREG_URL_CreatePassword = selfBaseRegURL + "/api/slfreg/issued-device-administration/self-registration/api/createPassword/v5";
        SELFREG_URL_CheckCreditCard = selfBaseRegURL + "/api/ccslfreg/issued-device-administration/creditcardregistration/ccreg/card";
        SELFREG_URL_CheckCreditCustomer = selfBaseRegURL + "/api/ccslfreg/issued-device-administration/creditcardregistration/ccreg/customer";
        SELFREG_URL_CreateCreditCardPassword = selfBaseRegURL + "/api/ccslfreg/issued-device-administration/passwordcreation/ccreg/password";
    }


    private static Response selfRegCheckInformation() throws Exception {
        Logger.logAction("SelfReg API1 POST to Check Information call started....");
        Response response;
        //Calling generic getRequestHeader method to get channels service header.
        RequestSpecification request = getRequestHeader();
        String areaCode = JsonPath.read(ChannelServices_Base.usersData.toString(), String.format("$.%s.phoneInfo.areaCode0", AutomationData.getLoginUserId()));
        String phoneNumber = JsonPath.read(ChannelServices_Base.usersData.toString(), String.format("$.%s.phoneInfo.phoneNumber0", AutomationData.getLoginUserId()));
        String url = String.format("%s", SELFREG_URL_CheckIn);
        Logger.logComment(url);
        request.body(getBody(areaCode.replace(".0", "") + phoneNumber.replace(".0", "")));
        //selfRegCheckInformation API Get call Initiated.
        // Request Header
        request.header("x-api-key", XAPIKEY);
        request.header("x_bmo_csg", "true");
        request.header("accept-language", ACCEPTLANGUAGE);
        request.header("x_channeltype", X_CHANNELTYPE);
        request.header("x_bmo_app", X_BMO_APP);
        request.header("x-bmo-request-uid", rqUID.get());
        request.header("x-bmo-correlation-id", rqUID.get());
        Cookie requestCookie = new Cookie.Builder("TXID", TXID).setSecured(true).build();
        request.given().cookie(requestCookie);
        response = sendRequest(request, Method.POST, url, true);
        List<String> callStatus = response.jsonPath().getList("body.errorList.code");
        Logger.logComment("the call status is " + callStatus);
        assertSelfRegCall(SELFREG_HDR, response, "Success");
        cookies.putAll(response.cookies());
        return response;
    }

    private static Response selfRegPrepareRegistration(Response prevResponse) throws Exception {
        Logger.logAction("SelfReg API2 POST to Prepare Registration call started....");
        Response response;
        //Calling generic getRequestHeader method to get channels service header.
        RequestSpecification request = getRequestHeader();

        String url = String.format("%s", SELFREG_URL_PrepareReg);
        Logger.logComment(url);
        //selfRegPrepareRegistration API Get call Initiated.
        // Request Header
        request.contentType(ContentType.URLENC);
        request.header("x-api-key", XAPIKEY);
        request.header("x_bmo_csg", "true");
        request.header("accept-language", ACCEPTLANGUAGE);
        request.header("x_channeltype", X_CHANNELTYPE);
        request.header("x_bmo_app", X_BMO_APP);
        request.header("x-bmo-request-uid", rqUID.get());
        request.header("x-bmo-correlation-id", rqUID.get());
        request.header("origin", AutomationData.Environments.getSelfRegEnvironment());
        request.cookies(cookies);
        request.formParam("procedure", Key.prepareRegistration);
        request.formParam("devicePrint", DEVICE_VERSION);
        response = sendRequest(request, Method.POST, url, true);
        Logger.logComment("Status Code: " + response.getStatusCode());
        Assert.assertEquals(response.getStatusCode(), 200, String.format(" API failed - status code %s", response.getStatusCode()));
        cookies.putAll(response.cookies());
        return response;
    }


    private static Response selfRegGenerateOTP(Response prevResponse) throws Exception {
        Logger.logAction("SelfReg API3 POST to Generate OTP call started....");
        Response response;
        //Calling generic getRequestHeader method to get channels service header.
        RequestSpecification request = getRequestHeader();

        String url = String.format("%s", AutomationData.Environments.getSelfRegEnvironment());

        url = url + prevResponse.jsonPath().getString("location");
        List<Map> otp_methods = prevResponse.jsonPath().getList("otpMethods");
        String otp_method_1 = (String) otp_methods.get(0).get("otp.user.otp-method.id");
        Logger.logComment(url);

        // Request Header
        request.contentType(ContentType.URLENC);
        request.header("x_bmo_csg", "true");
        request.header("accept-language", ACCEPTLANGUAGE);
        request.header("x_channeltype", X_CHANNELTYPE);
        request.formParam("otp.user.otp-method.id", otp_method_1);
        request.formParam("Submit", "Submit");

        request.cookies(cookies);
        response = sendRequest(request, Method.POST, url, true);
        Logger.logComment("Status Code: " + response.getStatusCode());
        String callStatus = response.jsonPath().getString(RESPONSE_CODE);
        Assert.assertEquals(response.getStatusCode(), 200, String.format(" API failed - status code %s", response.getStatusCode()));
        Assert.assertEquals(callStatus, "", String.format(" API failed - response code %s", callStatus));
        cookies.putAll(response.cookies());
        return response;
    }

    private static Response selfRegVerifyOTP(Response prevResponse) throws Exception {
        Logger.logAction("SelfReg API4 POST to verify OTP call started....");
        Response response;
        //Calling generic getRequestHeader method to get channels service header.
        RequestSpecification request = getRequestHeader();

        String url = String.format("%s", AutomationData.Environments.getSelfRegEnvironment());

        url = url + prevResponse.jsonPath().getString("location");
        Logger.logComment(url);

        //selfRegVerifyOTP API Get call Initiated.
        // Request Header

        request.contentType(ContentType.URLENC);
        request.header("x_bmo_csg", "true");
        request.header("x_channeltype", X_CHANNELTYPE);

        request.header("accept-language", ACCEPTLANGUAGE);
        request.formParam("otp.user.otp", AutomationData.STATIC_OTP);
        request.formParam("operation", "verify");
        request.formParam("Submit", "Submit");

        request.cookies(cookies);
        response = sendRequest(request, Method.POST, url, true);
        Logger.logComment("Status Code: " + response.getStatusCode());
        assertSelfRegCall(SELFREG_HDR, response, "Success");
        cookies.putAll(response.cookies());
        return response;
    }

    private static Response selfRegCreatePassword(Response prevResponse) throws Exception {
        Logger.logAction("SelfReg API5 POST to create Password call started....");
        Response response;
        //Calling generic getRequestHeader method to get channels service header.
        RequestSpecification request = getRequestHeader();

        String url = String.format("%s", SELFREG_URL_CreatePassword);
        Logger.logComment(url);
        request.body(getBodyCreatePassword(true));
        //selfRegPrepareRegistration API Get call Initiated.
        // Request Header
        request.header("x-api-key", XAPIKEY);
        request.header("accept-language", ACCEPTLANGUAGE);
        request.header("x_channeltype", X_CHANNELTYPE);
        request.header("x_bmo_app", X_BMO_APP);
        request.header("x-bmo-request-uid", rqUID.get());
        request.header("x-bmo-correlation-id", rqUID.get());
        request.header("origin", AutomationData.Environments.getSelfRegEnvironment());
        request.cookies(cookies);
        response = sendRequest(request, Method.POST, url, true);
        Logger.logComment("Status Code: " + response.getStatusCode());
        assertSelfRegCall(SELFREG_HDR, response, "Success");
        cookies.putAll(response.cookies());
        return response;
    }


    private static JSONObject getBody(String phoneNumber) throws Exception {
        // Request Body
        Logger.logAction("Self Reg - get request Body");
        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Body
        JSONObject BodyRq = new JSONObject();
        JSONObject fbcInfo = new JSONObject();


        fbcInfo.put(Key.fbc, AutomationData.getCardNumber());
        fbcInfo.put(Key.phoneNumber, phoneNumber);

        BodyRq.put(Key.fbcInfo, fbcInfo);
        request.body(BodyRq);

        return BodyRq;
    }

    private static JSONObject getBodyCreatePassword(boolean doValidBody) throws Exception {
        // Request Body
        Logger.logAction("Self Reg - Create Password Body V5");
        Response response;
        RequestSpecification request = getRequestHeader();
        // Request Body
        JSONObject passwordInfo = new JSONObject();
        JSONObject fbcPassword = new JSONObject();

        if (doValidBody) {
            fbcPassword.put(Key.fbcPassword, AutomationData.getCardPassword());

            passwordInfo.put(Key.passwordInfo, fbcPassword);
            request.body(passwordInfo);
        }
        return passwordInfo;
    }

    /**
     * @param response Complete Response
     * @throws Exception
     */
    protected static void assertSelfRegCall(String nodeName, Response response, String expectedValue) throws
            Exception {
        // Assert Status code
        Assert.assertEquals(response.getStatusCode(), 200, String.format("%s failed - status code %s", nodeName, response.getStatusCode()));
        String callStatus = response.jsonPath().getString(String.format("%s.callStatus", nodeName));

        Assert.assertEquals(callStatus, expectedValue, String.format("%s failed - actual call status '%s' expected call status '%s'. Response: %s", nodeName, callStatus, expectedValue, response.asString()));
        Logger.logComment(String.format("Assertion complete for - %s", nodeName));
    }

    /**
     * check credit card expiration date and cvc
     *
     * @param cardNumber
     * @param cvc
     * @param expireDate
     * @throws Exception
     */

    private static void checkCreditCardExpiryDate(String cardNumber, String cvc, String expireDate) throws Exception {
        Logger.logAction("Credit Card SelfReg check credit card Eligibility call started....");
        Response response;
        //Calling generic getRequestHeader method to get channels service header.
        RequestSpecification request = getRequestHeader();

        String url = String.format("%s", SELFREG_URL_CheckCreditCard);
        Logger.logComment(url);
        //selfRegPrepareRegistration API Get call Initiated.
        // Request Header
        request.contentType(ContentType.JSON);
        request.header("x-api-key", XAPICREDITKEY);
        JSONObject creditCardInfo = new JSONObject();
        creditCardInfo.put("cardNumber", cardNumber);
        creditCardInfo.put("cvc", cvc);
        creditCardInfo.put("expireDate", expireDate);
        request.body(creditCardInfo);

        response = sendRequest(request, Method.POST, url, true);
        Logger.logComment("Status Code: " + response.getStatusCode());
        Assert.assertEquals(response.getStatusCode(), 200, String.format(" API failed - status code %s", response.getStatusCode()));
        cookies.putAll(response.cookies());
    }

    /**
     * check credit card phone number and postal code and dob and business phone
     * @param businessPhone
     * @param dob
     * @param homePhone
     * @param postalCode
     * @throws Exception
     */
    private static void checkCreditCardCustomerInfo(String businessPhone, String dob, String homePhone, String postalCode) throws Exception {
        Logger.logAction("Credit Card SelfReg check credit card Customer Info call started....");
        Response response;
        //Calling generic getRequestHeader method to get channels service header.
        RequestSpecification request = getRequestHeader();

        String url = String.format("%s", SELFREG_URL_CheckCreditCustomer);
        Logger.logComment(url);
        //selfRegPrepareRegistration API Get call Initiated.
        // Request Header
        request.contentType(ContentType.JSON);
        request.header("x-api-key", XAPICREDITKEY);
        JSONObject creditCardInfo = new JSONObject();
        creditCardInfo.put("businessPhone", businessPhone);
        creditCardInfo.put("dob", dob);
        creditCardInfo.put("homePhone", homePhone);
        creditCardInfo.put("postalCode", postalCode);
        request.body(creditCardInfo);
        request.cookies(cookies);

        response = sendRequest(request, Method.POST, url, true);
        Logger.logComment("Status Code: " + response.getStatusCode());
        Assert.assertEquals(response.getStatusCode(), 204, String.format(" API failed - status code %s", response.getStatusCode()));
        cookies.putAll(response.cookies());
    }

    /**
     * create credit card password
     * @throws Exception
     */
    private static void createCreditCardPassword() throws Exception {
        Logger.logAction("Change Credit Card Password call started....");
        Response response;
        //Calling generic getRequestHeader method to get channels service header.
        RequestSpecification request = getRequestHeader();

        String url = String.format("%s", SELFREG_URL_CreateCreditCardPassword);
        Logger.logComment(url);
        //selfRegPrepareRegistration API Get call Initiated.
        // Request Header
        request.contentType(ContentType.JSON);
        request.header("x-api-key", XAPICREDITKEY);
        JSONObject creditCardInfo = new JSONObject();
        creditCardInfo.put("password", AutomationData.getCardPassword());

        request.body(creditCardInfo);
        request.cookies(cookies);
        response = sendRequest(request, Method.POST, url, true);
        Logger.logComment("Status Code: " + response.getStatusCode());
        Assert.assertEquals(response.getStatusCode(), 204, String.format(" API failed - status code %s", response.getStatusCode()));
        cookies.putAll(response.cookies());
    }

    @QAFTestStep
    @Then("SelfServe - Register Debit Card from Data Sheet")
    public void registerDebitCardFromDataSheet() throws Throwable {
        Logger.logStep("Register Debit Card from Datasheet");

        int flag = 0;
        boolean retry = true;
        Throwable error = null;
        while (retry && flag < 3) {
            try {
                selfRegCreatePassword(selfRegVerifyOTP(selfRegGenerateOTP(selfRegPrepareRegistration(selfRegCheckInformation()))));
                retry = false;
            } catch (Throwable e) {
                error = e;
                flag++;
            }
        }
        if (retry) {
            Logger.logWarning(String.format("Register card failed for this card number: %s", AutomationData.getCardNumber()));
            throw error;
        }

    }

    @QAFTestStep(description = "SelfServe - Register Credit Card from Data Table{0}")
    @Then("^SelfServe - Register Credit Card from Data Table$")
    public void registerCreditCardFromDataTable(List<Map<String, String>> rows) throws Throwable {
        Logger.logStep("Register Credit Card from Datasheet");
        // read from feature file data table and loop each row to register credit card
        for (Map<String, String> row : rows) {
            removeCardScript(row.get("cardNumber"));
            checkCreditCardExpiryDate(row.get("cardNumber"), row.get("cvc"), row.get("expiryDate"));
            checkCreditCardCustomerInfo(row.get("businessPhone"), row.get("dob"), row.get("homePhone"), row.get("postalCode"));
            createCreditCardPassword();
        }

    }
}

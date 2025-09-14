package com.quantum.steps.api.bos.signIn.otpModule;
/**
 * Purpose of Class :
 *  * 1) To handle OTP Api flow
 *  * 2) Initialize ISAM Session, Choose Available OTP Medium, Generate OTP and Verify the valid OTP Code
 *  * Created By - Ravi Kondaveeti - 23rd June 2022
 */

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.signIn.BOS_Authentication;
import cucumber.api.java.en.When;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;
import org.testng.Assert;

import java.util.List;
import java.util.Map;

/**
 * This class handles all ISAM requests to bypass OTP flow on signin
 */
public class ISAM_HandleOTP extends BOS_Base {
    private static String isamSessionResource = "/banking/services/csgcb/session/initPreSigninISAMSession";
    private static String signOnOTPResource = "/banking/services/otp/signin/signOnOTP";

    private static ThreadLocal<String> stateId = new ThreadLocal<>();
    protected static ThreadLocal<String> otpMethod = new ThreadLocal<>();

    /**
     * Initialize ISAM Session
     *
     * @throws Exception
     */
    public static void initPreSignInISAMSession() throws Exception {
        Response response;
        RequestSpecification request = getRequestHeader();
        String url = String.format("%s%s", URL_Base, isamSessionResource);
        Logger.logComment(url);
        // Set Cookies
        request.cookies(getCookies());

        // Request Header
        JSONObject HdrRq = getHdrRq();
        HdrRq.put(Key.mfaDeviceToken, getKeyValue(Key.mfaDeviceToken));
        JSONObject BodyRq = new JSONObject();
        JSONObject initISAMSessionRq = new JSONObject();
        initISAMSessionRq.put(BOS_Base.HdrRq, HdrRq);
        initISAMSessionRq.put(BOS_Base.BodyRq, BodyRq);
        JSONObject body = new JSONObject();
        body.put("InitISAMSessionRq", initISAMSessionRq);
        request.body(body);

        // Post Request
        response = sendRequest(request, Method.POST, url);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Assert.assertTrue(true);
            Logger.logComment("InitISAMSession - Responded");
        } else {
            Logger.logWarning(String.format("Unable to Init ISAM Session - %s", statusCode));
            Assert.assertTrue(false);
        }
        assertBOSCallSuccess("InitPreSigninISAMSessionRs", response);
        setCookies(response.getDetailedCookies());
    }

    /**
     * Get OTP Methods
     *
     * @throws Exception
     */
    public static void signOnOTP() throws Exception {
        Response response;
        RequestSpecification request = getRequestHeader();
        String url = String.format("%s%s", URL_Base, signOnOTPResource);
        Logger.logComment(url);
        // Set Cookies
        request.cookies(getCookies());

        // Request Header
        JSONObject HdrRq = getHdrRq();
        JSONObject BodyRq = new JSONObject();
        JSONObject SignOnOTPRq = new JSONObject();
        SignOnOTPRq.put(BOS_Base.HdrRq, HdrRq);
        SignOnOTPRq.put(BOS_Base.BodyRq, BodyRq);
        JSONObject body = new JSONObject();
        body.put("SignOnOTPRq", SignOnOTPRq);
        request.body(body);

        // Post Request
        response = sendRequest(request, Method.POST, url);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Assert.assertTrue(true);
            Logger.logComment("SignOnOTP - Responded");
        } else {
            Assert.assertTrue(false, String.format("Unable to Get OTP Methods - %s", statusCode));
        }
        setCookies(response.getDetailedCookies());
        //Location from response gives StateId and operation Type which will be used in subsequent calls to generate OTP
        Logger.logComment("STATE_ID : " + response.jsonPath().getString("location"));
        stateId.set(response.jsonPath().getString("location"));
        //Loops through response and look for available OTP Mediums - Email, SMS or Phone
        List<Map<String, String>> otpMethods = response.jsonPath().getList("AdditionalotpMethodsInfo");
        otpMethods.forEach(otp -> {
            Logger.logComment("OTP Methods Available: " + otp.get("otp.user.otp-method.id"));
            if (!otp.get("otp.user.otp-method.id").contains("null") && !otp.get("otp.user.otp-method.id").contains("NOT_APPLICABLE")) {
                otpMethod.set(otp.get("otp.user.otp-method.id"));
            }
        });
        Logger.logComment("OTP Medium to select: " + otpMethod.get());
    }

    /**
     * Generates OTP Code
     *
     * @throws Exception
     */
    public static void generateOTP() throws Exception {
        Response response;
        RequestSpecification request = getRequestHeader();
        String url = String.format("%s%s", URL_Base, stateId.get());
        Logger.logComment(url);
        // Set Cookies
        request.cookies(getCookies());
        getRequestHeadersOTP(request);

        //Add Params
        request.formParam("otp.user.otp-method.id", otpMethod.get());
        request.formParam("Submit", "Submit");

        // Post Request
        response = sendRequest(request, Method.POST, url);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Assert.assertTrue(true);
            Logger.logComment("Generate OTP - Responded");
        } else {
            Logger.logWarning(String.format("Unable to Generate OTP - %s", statusCode));
            Assert.assertTrue(false);
        }
        setCookies(response.getDetailedCookies());
        Logger.logComment("STATE_ID : " + response.jsonPath().getString("location"));
        stateId.set(response.jsonPath().getString("location"));
    }

    /**
     * Verify OTP Code generated is valid
     *
     * @throws Exception
     */
    public static void verifyOTP() throws Exception {
        Response response;
        RequestSpecification request = getRequestHeader();
        String url = String.format("%s%s", URL_Base, stateId.get());
        Logger.logComment(url);
        // Set Cookies
        request.cookies(getCookies());

        request.header("Host", URL_Base.split("//")[1]);
        request.header("Origin", URL_Base);
        request.header("Referer", URL_Base + API.otpSignIn);
        getRequestHeadersOTP(request);

        //Add Params
        request.formParam("otp.user.otp", AutomationData.STATIC_OTP);
        request.formParam("operation", "verify");
        request.formParam("Submit", "Submit");

        // Post Request
        response = sendRequest(request, Method.POST, url);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("Verify OTP - Responded");
            Assert.assertTrue(true);
        } else {
            Logger.logWarning(String.format("Unable to Verify OTP - %s", statusCode));
            Assert.fail(String.format("Unable to Verify OTP - %s", statusCode));
        }
        setCookies(response.getDetailedCookies());
    }

    private static void getRequestHeadersOTP(RequestSpecification request) throws Exception {
        request.header("Content-Type", "application/x-www-form-urlencoded");
    }


    @QAFTestStep
    @When("Handle OTP")
    public void handleOTP() throws Exception {
        Response response = BOS_Authentication.verifyCredential(AutomationData.getCardNumber(), AutomationData.getCardPassword());
        setCookies(response.getDetailedCookies());
        saveKeyValue(Key.mfaDeviceToken, response.jsonPath().getString(String.format("%s.%s.%s", getResponseNode(Node.verifyCredential), BodyRs, Key.mfaDeviceToken)));
        saveKeyValue(Key.credential, response.jsonPath().getString(String.format("%s.%s.%s", getResponseNode(Node.verifyCredential), BodyRs, Key.credential)));
        BOS_Authentication.isOTPSignIn.set(response.jsonPath().getString(String.format("%s.%s.%s",getResponseNode(Node.verifyCredential), BodyRs, "isOTPSignIn")));

        //Handle OTP
        if(BOS_Authentication.isOTPSignIn.get().equalsIgnoreCase("y")) {
            Logger.logComment(String.format("OTP is enabled for the card %s", AutomationData.getCardNumber()));
            ISAM_HandleOTP.initPreSignInISAMSession();
            ISAM_HandleOTP.signOnOTP();
            ISAM_HandleOTP.generateOTP();
            ISAM_HandleOTP.verifyOTP();
        } else
            Logger.logComment(String.format("OTP is not enabled for the card %s", AutomationData.getCardNumber()));

        BOS_Authentication.authenticate(AutomationData.getCardNumber());
    }
}

package com.quantum.steps.api.bos.signIn;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.locale.LocaleBase;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.profileReview.BOS_ConfirmProfileInfo;
import com.quantum.steps.api.bos.signIn.otpModule.ISAM_HandleOTP;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.JSONArray;
import org.json.simple.JSONObject;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.quantum.steps.api.DataCleanUp.resetCardFromCardNumber;

public class BOS_Authentication extends BOS_Base {

    static ThreadLocal<Boolean> bosVerifyCredentialCalled = ThreadLocal.withInitial(() -> false);

    public static ThreadLocal<Response> getVerifyCredentialsResponse = new ThreadLocal<>();

    /**
     * Get the value of the flag if BOS VerifyCredentials was called or not
     * @return
     */
    public static Boolean getBosVerifyCredentialCalled() {
        return bosVerifyCredentialCalled.get();
    }

    /**
     * Set the value of the flag when BOS VerifyCredentials is called
     * @return
     */
    public static void setBosVerifyCredentialCalled(Boolean booleanValue) {
        bosVerifyCredentialCalled.set(booleanValue);
    }

    /**
     * Set Get Verify Credentials Response globally so it can be used later
     *
     * @param response original getVerifyCredentials response
     * @throws Exception
     */

    public static void setVerifyCredentialsResponse(Response response) {
        getVerifyCredentialsResponse.set(response);
    }

    /**
     * Get get Verify Credentials globally so it can be used later
     *
     * @return original getVerifyCredentials response
     * @throws Exception
     */
    public static Response getVerifyCredentialsResponse() {
        return getVerifyCredentialsResponse.get();
    }

    public static ThreadLocal<String> isOTPSignIn = new ThreadLocal<>();

    /** Add profileReviewRequired field for Confirm Profile Check
     * if true, the confirm Profile will show up and we have to confirm it so that the following bos
     * call will be able to run. As per Pandi Param, confirm profile will not update the address
     *
     * if false, skip confirm profile bos call
     */
    public static ThreadLocal<Boolean> profileReviewRequired = new ThreadLocal<>();


    /** Add mfaAction field for MFA challenge question Check
     * if A, will skip authenticate
     * if C, will need authenticate
     */
    public static ThreadLocal<String> mfaAction = new ThreadLocal<>();
    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * Initial 'Login' call to get cookies prior to Get Pilot Status and Verify Credential BOS calls
     * @return response
     * @throws Exception
     */
    private static Response initialLogin() throws Exception {
        Logger.logAction("BOS - Initial Login Prior to Get Pilot and Verify Credential");
        Response response;
        RequestSpecification request = getRequestHeader();
        String url = AutomationData.Environments.getWebEnvironment();

        response = sendRequest(request, Method.GET, url);

        // Check status code correct to ensure got a response back
        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        Assert.assertEquals(statusCode, 200, String.format("Unable to Initial Login Prior to Get Pilot and Verify Credential - %s", statusCode));

        // Set the cookies from initial Login call so that the site id's are set properly
        setCookies(response.getDetailedCookies());
        return response;
    }

    /**
     * BOS Api to verify credentials with card number and password from data sheet
     *
     * @return
     * @throws Exception
     */
    public static Response verifyCredential() throws Exception {
        Logger.logAction("BOS - Verify Credential");
        return verifyCredential(AutomationData.getCardNumber(), AutomationData.getCardPassword());
    }

    /**
     * BOS API to verify credentials with card number and password (overloaded method)
     * @param cardNumber card number
     * @param password password
     * @return Response
     * @throws Exception
     */
    public static Response verifyCredential(String cardNumber, String password) throws Exception {
        Response response;
        RequestSpecification request = getRequestHeader();

        // URL to verify credential
        String url = String.format("%s%s", URL_Base, API.verifyCredential);
        Logger.logComment(url);

        // Request Header
        BOS_Base.clientSessionID.set(AutomationData.getFakeData().random().hex(16));
        JSONObject HdrRq = getHdrRq();

        // Request Body
        JSONObject BodyRq = new JSONObject();
        BodyRq.put("rememberCard", "N");
        BodyRq.put("password", password);
        BodyRq.put("needsProfileData", "Y");
        BodyRq.put("credential", cardNumber);
        BodyRq.put("lang", LocaleBase.getLanguage());

        JSONObject VerifyCredentialRq = new JSONObject();
        VerifyCredentialRq.put(BOS_Base.HdrRq, HdrRq);
        VerifyCredentialRq.put(BOS_Base.BodyRq, BodyRq);

        // Complete Request Body
        JSONObject body = new JSONObject();
        body.put(getRequestNode(Node.verifyCredential), VerifyCredentialRq);
        request.body(body);

        // We make the 'login' call prior to verifyCredential to get any cookies that are required by verifyCredential
        request.cookies(initialLogin().getDetailedCookies());

        // IMPORTANT!!! - Only required while hitting the jvm from BOS in Production as well. Not needed otherwise
        if (AutomationData.Environments.isProd()) {
            try {
                String jvm = AutomationData.getJsessionId();
                Logger.logComment("Setting up BOS to hit a specific JVM");
                request.cookies(BOS_Cookie.JSESSIONID.getString(), String.format("0000pRfwis5Y8R7DNGKaQWLCXuY:%s; Path=/; Secure; HttpOnly;", jvm));
            } catch (Exception ex) {
                Logger.logComment("Ignoring JSESSIONID for verifyCredential request - not required");
            }
        }

        // Verify Credential Request
        response = sendRequest(request, Method.POST, url);

        // Check status code correct to ensure got a response back
        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("Verify Credential - Responded");
            setBosVerifyCredentialCalled(true);
        } else {
            Logger.logWarning(String.format("Unable to Verify Credential - %s", statusCode));
        }
        return response;
    }

    /**
     * BOS API to Authenticate to with card number from data sheet
     *
     * @return response
     * @throws Exception
     */
    public static Response authenticate() throws Exception {
        Logger.logAction("BOS - Authenticate");
        return authenticate(AutomationData.getCardNumber());
    }

    /**
     * BOS API to Authenticate with card number (overloaded method)
     *
     * @param cardNumber card number
     * @return response
     * @throws Exception
     */
    public static Response authenticate(String cardNumber) throws Exception {
        Response response;
        RequestSpecification request = getRequestHeader();

        // URL to authenticate
        String url = String.format("%s%s", URL_Base, API.authenticate);
        Logger.logComment(url);

        // Set Cookies
        request.cookies(getCookies());

        // Request Header
        JSONObject HdrRq = getHdrRq();
        // Client Date for session to be set when we Authenticate
        clientDate.set(HdrRq.get("clientDate").toString());

        // Request Body
        JSONObject BodyRq = new JSONObject();
        BodyRq.put("mfaChallengeAnswer", AutomationData.SECURITY_ANSWER);
        BodyRq.put("mfaHttpAccept", "text/javascript, text/html, application/xml, text/xml, */*");
        BodyRq.put("mfaHttpAcceptLauguage", "EN");
        BodyRq.put("needsProfileData", "Y");
        BodyRq.put("deviceUniqueID", AutomationData.getFakeData().random().hex(24));
        BodyRq.put("credential", cardNumber);
        BodyRq.put("mfaBindingFlag", "Y");
        BodyRq.put("mfaDevicePrint", "version%3D3%2E5%2E0%5F1%26pm%5Ffpua%3Dmozilla%2F5%2E0%20%28windows%20nt%2010%2E0%3B%20win64%3B%20x64%29%20applewebkit%2F537%2E36%20%28khtml%2C%20like%20gecko%29%20chrome%2F92%2E0%2E4515%2E159%20safari%2F537%2E36%7C5%2E0%20%28Windows%20NT%2010%2E0%3B%20Win64%3B%20x64%29%20AppleWebKit%2F537%2E36%20%28KHTML%2C%20like%20Gecko%29%20Chrome%2F92%2E0%2E4515%2E159%20Safari%2F537%2E36%7CWin32%26pm%5Ffpsc%3D24%7C1536%7C864%7C824%26pm%5Ffpsw%3D%26pm%5Ffptz%3D%2D5%26pm%5Ffpln%3Dlang%3Den%2DUS%7Csyslang%3D%7Cuserlang%3D%26pm%5Ffpjv%3D0%26pm%5Ffpco%3D1%26pm%5Ffpasw%3Dinternal%2Dpdf%2Dviewer%7Cmhjfbmdgcfjbbpaeojofohoefgiehjai%7Cinternal%2Dnacl%2Dplugin%26pm%5Ffpan%3DNetscape%26pm%5Ffpacn%3DMozilla%26pm%5Ffpol%3Dtrue%26pm%5Ffposp%3D%26pm%5Ffpup%3D%26pm%5Ffpsaw%3D1536%26pm%5Ffpspd%3D24%26pm%5Ffpsbd%3D%26pm%5Ffpsdx%3D%26pm%5Ffpsdy%3D%26pm%5Ffpslx%3D%26pm%5Ffpsly%3D%26pm%5Ffpsfse%3D%26pm%5Ffpsui%3D%26pm%5Fos%3DWindows%26pm%5Fbrmjv%3D92%26pm%5Fbr%3DChrome%26pm%5Finpt%3D%26pm%5Fexpt%3D");
        BodyRq.put(Key.mfaDeviceToken, getKeyValue(Key.mfaDeviceToken));

        JSONObject AuthenticateRq = new JSONObject();
        AuthenticateRq.put(BOS_Base.HdrRq, HdrRq);
        AuthenticateRq.put(BOS_Base.BodyRq, BodyRq);

        // Complete Request Body
        JSONObject body = new JSONObject();
        body.put(getRequestNode(Node.authenticate), AuthenticateRq);
        request.body(body);

        // Verify Credential Request
        response = sendRequest(request, Method.POST, url);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("Authenticate - Responded");
        } else {
            Logger.logWarning(String.format("Unable to Authenticate - %s", statusCode));
        }
        return response;
    }

    /**
     * Api to get Security Questions
     *
     * @return
     * @throws Exception
     */
    public static Response getSecurityQuestions() throws Exception {
        Logger.logAction("BOS - Get Security Questions");
        Response response;
        RequestSpecification request = getRequestHeader();

        // URL to authenticate
        String url = String.format("%s%s", URL_Base, API.getSecurityQuestions);
        Logger.logComment(url);

        // Set Cookies
        request.cookies(getCookies());

        // Request Header
        JSONObject HdrRq = getHdrRq();
        HdrRq.put(Key.mfaDeviceToken, getKeyValue(Key.mfaDeviceToken));

        // Request Body
        JSONObject BodyRq = new JSONObject();

        JSONObject GetSecurityQuesRq = new JSONObject();
        GetSecurityQuesRq.put(BOS_Base.HdrRq, HdrRq);
        GetSecurityQuesRq.put(BOS_Base.BodyRq, BodyRq);

        // Complete Request Body
        JSONObject body = new JSONObject();
        body.put(getRequestNode(Node.getSecurityQuestions), GetSecurityQuesRq);
        request.body(body);

        // Verify Credential Request
        response = sendRequest(request, Method.POST, url);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        Assert.assertTrue(statusCode == 200, String.format("Unable to get Security Questions - %s", statusCode));
        return response;
    }

    /**
     * Api to save Security Questions
     *
     * @return
     * @throws Exception
     */
    public static Response saveSecurityQuestions() throws Exception {
        Logger.logAction("BOS - Save Security Questions");
        Response response;
        RequestSpecification request = getRequestHeader();

        // URL to authenticate
        String url = String.format("%s%s", URL_Base, API.saveSecurityQuestions);
        Logger.logComment(url);
        String card = AutomationData.getCardNumber();

        // Set Cookies
        request.cookies(getCookies());

        // Request Header
        JSONObject HdrRq = getHdrRq();
        HdrRq.put(Key.mfaDeviceToken, getKeyValue(Key.mfaDeviceToken));

        // Request Body
        JSONObject BodyRq = new JSONObject();
        BodyRq.put("mfaHttpAccept", mfaHttpAccept);
        BodyRq.put("mfaHttpAcceptLanguage", getMfaHttpAcceptLanguage());
        BodyRq.put("needsProfileData", "Y");
        BodyRq.put("deviceUniqueID", AutomationData.getFakeData().random().hex(24));
        BodyRq.put("credential", card);
        BodyRq.put("mfaBindingFlag", "Y");
        BodyRq.put(Key.mfaDeviceToken, getKeyValue(Key.mfaDeviceToken));
        JSONArray questionsWithAnswers = getQuestions();
        BodyRq.put("questionsWithAnswers", questionsWithAnswers);


        JSONObject EnrollRq = new JSONObject();
        EnrollRq.put(BOS_Base.HdrRq, HdrRq);
        EnrollRq.put(BOS_Base.BodyRq, BodyRq);

        // Complete Request Body
        JSONObject body = new JSONObject();
        body.put(getRequestNode(Node.enroll), EnrollRq);
        request.body(body.toString());

        // Verify Credential Request
        response = sendRequest(request, Method.POST, url);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        Assert.assertTrue(statusCode == 200, String.format("Unable to set Security Questions - %s", statusCode));
        return response;
    }

    private static JSONArray getQuestions() throws Exception {
        JSONArray questionsWithAnswers = new JSONArray();

        JSONObject question1 = new JSONObject();
        question1.put("name", "Q1.44");
        question1.put("id", "Q1.44");
        question1.put("answer", "123456");

        JSONObject question2 = new JSONObject();
        question2.put("name", "Q1.24");
        question2.put("id", "Q1.24");
        question2.put("answer", "123456");

        JSONObject question3 = new JSONObject();
        question3.put("name", "Q1.41");
        question3.put("id", "Q1.41");
        question3.put("answer", "123456");

        questionsWithAnswers.put(question1);
        questionsWithAnswers.put(question2);
        questionsWithAnswers.put(question3);

        return questionsWithAnswers;
    }

    public static void loginAndSaveSecurityQuestions() throws Exception {
        // Verify Credential and Assert
        Response response = verifyCredential();
        assertBOSCallSuccess(getResponseNode(Node.verifyCredential), response);
        // Save cookies
        setCookies(response.getDetailedCookies());
        // Save mfaDeviceToken and credential
        saveKeyValue(Key.mfaDeviceToken, response.jsonPath().getString(String.format("%s.%s.%s", getResponseNode(Node.verifyCredential), BodyRs, Key.mfaDeviceToken)));
        saveKeyValue(Key.credential, response.jsonPath().getString(String.format("%s.%s.%s", getResponseNode(Node.verifyCredential), BodyRs, Key.credential)));

        try {
            // Authenticate and Assert
            response = authenticate();
            assertBOSCallSuccess(getResponseNode(Node.authenticate), response);
            // Save cookies
            setCookies(response.getDetailedCookies());
        } catch (Exception e) {
            Logger.logWarning("No MFA Challenge question is required");
        }

        //get Security Questions
        response = getSecurityQuestions();
        assertBOSCallSuccess(getResponseNode(Node.getSecurityQuestions), response);
        saveKeyValue(Key.mfaDeviceToken, response.jsonPath().getString(String.format("%s.%s.%s", getResponseNode(Node.getSecurityQuestions), HdrRs, Key.mfaDeviceToken)));
        Logger.logComment("MFA Token saved " + getKeyValue(Key.mfaDeviceToken));

        // Save cookies
        setCookies(response.getDetailedCookies());

        //save Security Questions
        response = saveSecurityQuestions();
        assertBOSCallSuccess(getResponseNode(Node.enroll), response);
    }

    public static Response bosVerifyCredential(String cardNumber, String password) throws Exception {
        Logger.logStep(String.format("BOS - Sign In : Verify Credential and Authenticate for Card Number: %s", cardNumber));
        // Verify Credential and Assert
        Response response = verifyCredential(cardNumber, password);
        setVerifyCredentialsResponse(response);
        setCookies(response.getDetailedCookies());
        saveKeyValue(Key.mfaDeviceToken, response.jsonPath().getString(String.format("%s.%s.%s", getResponseNode(Node.verifyCredential), BodyRs, Key.mfaDeviceToken)));
        saveKeyValue(Key.credential, response.jsonPath().getString(String.format("%s.%s.%s", getResponseNode(Node.verifyCredential), BodyRs, Key.credential)));
        isOTPSignIn.set(response.jsonPath().getString(String.format("%s.%s.%s",getResponseNode(Node.verifyCredential), BodyRs, "isOTPSignIn")));
        try {
            profileReviewRequired.set(response.jsonPath().getBoolean(String.format("%s.%s.%s", getResponseNode(Node.verifyCredential), BodyRs, "profileReviewRequired")));
            mfaAction.set(response.jsonPath().getString(String.format("%s.%s.%s", getResponseNode(Node.verifyCredential), BodyRs, "mfaAction")));
        }catch(Exception e){
            Logger.logWarning("Invalid response and set profileReviewRequired to false");
            e.printStackTrace();
            profileReviewRequired.set(false);
            mfaAction.set("C");
        }
        return response;
    }

    public static Response bosAuthenticate(String cardNumber) throws Exception {
        Response response = null;

        //Handle OTP
        if (isOTPSignIn.get().equalsIgnoreCase("y")) {
            Logger.logComment(String.format("OTP is enabled for the card %s", cardNumber));
            ISAM_HandleOTP.initPreSignInISAMSession();
            ISAM_HandleOTP.signOnOTP();
            ISAM_HandleOTP.generateOTP();
            ISAM_HandleOTP.verifyOTP();
        }
        else if (AutomationData.isDebitCardSB() || AutomationData.isCreditCardSB()) {
            Logger.logComment("Authenticate call for Small Business");
        }
        else {
            Logger.logComment(String.format("OTP is not enabled for the card %s", cardNumber));
        }

        // Handle OSFI Profile prompt
        if(profileReviewRequired.get() && mfaAction.get().equalsIgnoreCase("A")) {
            Logger.logComment(String.format("Profile Review Required is enabled for the card %s", cardNumber));
            response = BOS_ConfirmProfileInfo.bosGetConfirmProfileInfo();

        } else {
            Logger.logComment(String.format("Profile Review Required is not enabled for the card %s", cardNumber));
        }
        // Authenticate and Assert
        response = authenticate(cardNumber);
        assertBOSCallSuccess(getResponseNode(Node.authenticate), response);
        // Save response
        setAuthenticateResponse(response);
        // Save cookies
        setCookies(response.getDetailedCookies());
        return response;
    }

    /**
     * Step: Sign In : Verify Credential and Authenticate
     *
     * @throws Exception
     */
    public static void bosVerifyCredentialsAndAuthenticateForCardNumber(String cardNumber, String password) throws Exception {
        Logger.logStep(String.format("BOS - Sign In : Verify Credential and Authenticate for Card Number: %s", cardNumber));
        resetCardFromCardNumber(cardNumber,password);
        bosVerifyCredential(cardNumber, password);
        bosAuthenticate(cardNumber);
    }

    /**
     * Verify credentials -> get status code by accountNumber
     * @param cardPartText
     * @return Status code as String
     * @throws Exception
     */

    public static String getStatusCode(String cardPartText) throws Exception {
        String sStatusCode = "";
        List<Map<String, Object>> productList = getVerifyCredentialsResponse().jsonPath().get(String.format("%s.%s.%s.%s.findAll{it.categoryName=='IN'}.%s.%s", getResponseNode(Node.verifyCredential), BodyRs, BOS_Base.Key.mySummary, "categories.flatten()", "categories.flatten()", "products.flatten()"));
        for (Map product : productList) {
            if (product != null) {
                Logger.logComment("Matching records product: " + product);
                String accountNumber = ((String) product.get(Key.accountNumber));
                String lastFourDigits = accountNumber.substring(accountNumber.length() - 4);
                if (cardPartText.equals(lastFourDigits)) {
                    sStatusCode = (String) product.get(Key.statusCode);
                }
            }
        }
        Logger.logComment("Matching records: " + sStatusCode);
        return sStatusCode;
    }

    /**
     * Verify credentials -> get customer Name
     * @return customer Name as String
     * @throws Exception
     */
    public static String getCustomerName() throws Exception {
        return getVerifyCredentialsResponse().jsonPath().getString(String.format("%s.%s.%s.%s", getResponseNode(Node.verifyCredential), BodyRs, BOS_Base.Key.mySummary, BOS_Base.Key.customerName));
    }

    /**
     * Verify credentials -> get customer First Name
     * @return customer Name as String
     * @throws Exception
     */
    public static String getCustomerFirstName() throws Exception {
        return getVerifyCredentialsResponse().jsonPath().getString(String.format("%s.%s.%s.%s", getResponseNode(Node.verifyCredential), BodyRs, BOS_Base.Key.mySummary, BOS_Base.Key.firstName));
    }

    /**
     * Verify credentials -> get Investment account's status code
     * @return Status code as String
     * @throws Exception
     */
    public static List<Map> getAllStatusCode() throws Exception {
        List<Map> statusCode = new ArrayList<>();
        List<Map> productList = getVerifyCredentialsResponse().jsonPath().get(String.format("%s.%s.%s.%s.findAll{it.categoryName=='IN'}.%s.%s", getResponseNode(Node.verifyCredential),
                BodyRs, BOS_Base.Key.mySummary, "categories.flatten()", "categories.flatten()", "products.flatten()"));
        for (Map product : productList) {
            Map<String, String> mStatusCode = new HashMap<>();
            if (product != null) {
                Logger.logComment("Matching records product: " + product);
                String accountNumber = ((String) product.get(Key.accountNumber));
                mStatusCode.put("accountNumber", accountNumber);
                mStatusCode.put("lastFourDigits", accountNumber.substring(accountNumber.length() - 4));
                mStatusCode.put("statusCode", (String) product.get(Key.statusCode));
                mStatusCode.put("code", (String) product.get(Key.code));
            } else {
                Logger.logComment("Product is null");
            }
            statusCode.add(mStatusCode);
        }
        Logger.logComment("Matching records: " + statusCode);
        return statusCode;
    }

    /*
     **************************************** Step Methods ****************************************
     * public methods that call the individual API's above and perform validation / logic based on step requirement
     */

    /**
     * Step: Sign In : Verify Credential and Authenticate
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Sign In : Verify Credential and Authenticate")
    public static void bosVerifyCredentialsAndAuthenticate() throws Exception {
        Logger.logStep("BOS - Sign In : Verify Credential and Authenticate");
        bosVerifyCredentialsAndAuthenticateForCardNumber(AutomationData.getCardNumber(), AutomationData.getCardPassword());
    }

    /**
     * Step: Sign In : Verify Credential and Authenticate OVERLOADED
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Sign In : Verify Credential and Authenticate with given password \"(.+)\"")
    public static void bosVerifyCredentialsAndAuthenticateGivenPassword(String password) throws Exception {
        Logger.logStep("BOS - Sign In : Verify Credential and Authenticate");
        bosVerifyCredentialsAndAuthenticateForCardNumber(AutomationData.getCardNumber(), password);
    }

    /**
     * Step: Switch to EMT User
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Sign In : Switch to Another EMT User")
    public static void bosSwitchToEMTUser() throws Exception {
        Logger.logStep("BOS - Sign In : Switch to Another EMT User");
        AutomationData.switchCustomer(AutomationData.getAnotherCardNumberForETransfer(), AutomationData.getAnotherCardPasswordForETransfer(), AutomationData.FEATURE.ETRANSFER);
    }

    /**
     * Step: Switch to Login User
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Sign In : Switch to Original User")
    public static void bosSwitchToLoginUser() throws Exception {
        Logger.logStep("BOS - Switch Login User");
        AutomationData.switchCustomer(AutomationData.getLoginCardNumber(), AutomationData.getLoginPassword(), AutomationData.FEATURE.ETRANSFER);
    }

    /**
     * Setup Security questions
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("BOS - Enroll : Setup Security Questions")
    public static void bosSaveSecurityQuestions() throws Exception {
        Logger.logStep("BOS - Enroll : Setup Security Questions");
        loginAndSaveSecurityQuestions();
    }
}

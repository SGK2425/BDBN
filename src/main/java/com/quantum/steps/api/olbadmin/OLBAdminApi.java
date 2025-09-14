package com.quantum.steps.api.olbadmin;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.API_Base;
import cucumber.api.java.en.Given;
import io.restassured.RestAssured;
import io.restassured.http.Cookies;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.junit.Assert;

import java.util.Arrays;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static io.restassured.RestAssured.given;

public class OLBAdminApi extends API_Base {
    public static String baseURL;
    private final static String OLBUsername = "master";
    private final static String OLBPassword = "password1";
    public static ThreadLocal<String> temporaryPassword = new ThreadLocal<String>();
    private static ThreadLocal<Cookies> cookies = new ThreadLocal<Cookies>();
    private static ThreadLocal<String> suspensionId = new ThreadLocal<>();
    public static ThreadLocal<String> statusFlag = new ThreadLocal<>();

    /**
     * Enum for biometrics status
     */
    enum BIOMETRICS_STATUS{
        ENABLE,
        DISABLE
    }


    /**
     * Sign in to OLB Admin
     * @throws Exception
     */
    public static void adminSignIn() throws Exception {
        getBaseURL();
        Logger.logComment(baseURL + " for sign in");
        RequestSpecification request = getHeader();
        HashMap<String, String> params = new HashMap<>();
        params.put("ACTION", "LOGIN");
        params.put("FUNC", "ADMIN");
        params.put("UserID", OLBUsername);
        params.put("Password", OLBPassword);
        request = request.formParams(params);
        Response response = sendRequest(request, Method.POST, baseURL, true);
        cookies.set(response.detailedCookies());
        Assert.assertEquals("Unexpected Response code :" + response.getStatusCode(), 200, response.getStatusCode());
    }

    /**
     * OLB Admin Sign in for Biometrics
     * @throws Exception
     */
    public static void adminSignInBiometrics() throws Exception {
        getBaseURL();
        Logger.logComment(baseURL + " for biometrics sign in");
        RequestSpecification request = getHeader();
        HashMap<String, String> params = new HashMap<>();
        params.put("ACTION", "LOGIN");
        params.put("FUNC", "TOUCHIDSEARCH");
        params.put("UserID", OLBUsername);
        params.put("Password", OLBPassword);
        request = request.formParams(params);
        Response response = sendRequest(request, Method.POST, baseURL, true);
        cookies.set(response.detailedCookies());
        Assert.assertEquals("Unexpected Response code :" + response.getStatusCode(), 200, response.getStatusCode());
    }

    /**
     * OLB Admin check if Biometrics enabled for card number
     * @param cardNumber card number
     * @return true if biometrics enabled, else false
     * @throws Exception
     */
    public static boolean isBiometricsStatusEnabled(String cardNumber) throws Exception {
        Logger.logComment(baseURL + " for Biometrics Search card");
        RequestSpecification request = getHeader();
        request.cookies(cookies.get());
        HashMap<String, String> params = new HashMap<>();
        params.put("ACTION", "SEARCHTOUCHID");
        params.put("cardNumber", cardNumber);
        params.put("hiddenCardNumFbc", cardNumber);
        params.put("blockUnBlock", "");
        request.formParams(params);
        Response response = sendRequest(request, Method.POST, baseURL, true);
        Assert.assertEquals("Unexpected Response code :" + response.getStatusCode(), 200, response.getStatusCode());
        if (response.asString().contains("Disable Touch ID")) {
            Logger.logComment(String.format("Card '%s' is Enabled for Biometrics in OLBAdmin", cardNumber));
            return true;
        } else if (response.asString().contains("Enable Touch ID")) {
            Logger.logComment(String.format("Card '%s' is Disabled for Biometrics in OLBAdmin", cardNumber));
            return false;
        } else {
            throw new Exception(String.format("Unable to determine Biometrics Status in OLB Admin for card: '%s'", cardNumber));
        }
    }

    /**
     * OLB Admin: Enable or Disable biometrics for card number. (Kill Switch)
     * @param cardNumber card number
     * @param status enum status to ENABLE / DISABLE
     * @throws Exception
     */
    public static void biometricsEnableOrDisable(String cardNumber, BIOMETRICS_STATUS status) throws Exception {
        Logger.logComment(baseURL + " for Biometrics Search card");
        RequestSpecification request = getHeader();
        request.cookies(cookies.get());
        HashMap<String, String> params = new HashMap<>();
        params.put("ACTION", "SEARCHTOUCHID");
        params.put("cardNumber", cardNumber);
        params.put("hiddenCardNumFbc", "");

        if (status.equals(BIOMETRICS_STATUS.DISABLE)) {
            params.put("blockUnBlock", "BLOCK");
        } else if (status.equals(BIOMETRICS_STATUS.ENABLE)) {
            params.put("blockUnBlock", "UNBLOCK");
        } else {
            throw new Exception(String.format("BIOMETRICS_STATUS unrecognized: '%s'", status));
        }

        request.formParams(params);
        Response response = sendRequest(request, Method.POST, baseURL, true);
        Assert.assertEquals("Unexpected Response code :" + response.getStatusCode(), 200, response.getStatusCode());

        // Check if biometrics status was updated correctly. Since we already check above for BIOMETRICS_STATUS, no need for error handling in this block.
        if (status.equals(BIOMETRICS_STATUS.DISABLE)) {
            Assert.assertFalse(String.format(String.format("Could NOT Disable Biometrics for '%s'", cardNumber)), isBiometricsStatusEnabled(cardNumber));
            Logger.logComment(String.format("Disabled Biometrics for '%s'", cardNumber));
        } else {
            Assert.assertTrue(String.format(String.format("Could NOT Enable Biometrics for '%s'", cardNumber)), isBiometricsStatusEnabled(cardNumber));
            Logger.logComment(String.format("Enabled Biometrics for '%s'", cardNumber));
        }
    }

    /**
     * Search for a card
     * @throws Exception
     */
    public static void searchCard() throws Exception {
        Logger.logComment(baseURL + " for Search card");
        String card = AutomationData.getCardNumber();
        RequestSpecification request = getHeader();
        request.cookies(cookies.get());
        HashMap<String, String> params = new HashMap<>();
        params.put("ACTION", "SEARCHSPDFBC");
        params.put("FBCNum", card);
        request.formParams(params);
        Response response = sendRequest(request, Method.POST, baseURL, true);
        Assert.assertEquals("Unexpected Response code :" + response.getStatusCode(), 200, response.getStatusCode());
        try {
            String suspId = response.asString().split("NAME=\"SuspensionId\" VALUE=\"")[1];
            suspId = suspId.split(">")[0].replaceAll("\\D+", "");
            suspensionId.set(suspId);
            statusFlag.set(response.asString().split("NAME=\"StatusFlag\" VALUE=\"")[1].substring(0,1));
        } catch (Exception e) {
            if(response.asString().contains("Invalid or unregistered card number"))
                throw new Exception(String.format("Unable to search for card %s in OLBAdmin ", card));
            else
                throw new Exception(String.format("OLB Admin service is not available with error message %s", e.getMessage()));
        }
        Logger.logComment(String.format("Suspension id for card %s is %s and statusFlag is %s", card, suspensionId.get(), statusFlag.get()));
        if(statusFlag.get().equals("1"))
            Logger.logComment(String.format("Card %s is suspended", card));
        else if(statusFlag.get().equals("2"))
            Logger.logComment(String.format("Card %s is Unsuspended", card));
    }

    /**
     * UnSuspend card status
     * @throws Exception
     */
    public static void unSuspendCard() throws Exception {
        Logger.logComment(baseURL + " to unsuspend card");
        String card = AutomationData.getCardNumber();
        RequestSpecification request = getHeader();
        request.cookies(cookies.get());
        HashMap<String, String> params = new HashMap<>();
        params.put("ACTION", "UPDATESPDFBC");
        params.put("StatusFlag", "1");
        params.put("SuspensionId", suspensionId.get());
        params.put("FBCNum", card);
        params.put("NewStatusFlag", "2");
        params.put("button", "Submit");
        request = request.queryParams(params);
        Response response = sendRequest(request, Method.POST, baseURL, true);
        Assert.assertEquals("Unexpected Response code :" + response.getStatusCode(), 200, response.getStatusCode());
        Logger.logComment(String.format("Card %s unsuspended", card));
    }

    /**
     * Generate temp password for a card
     * @throws Exception
     */
    public static void generateTemporaryPasswordForDebitCard() throws Exception {
        Logger.logComment(baseURL + " for Temp Password");
        String card = AutomationData.getCardNumber();
        RequestSpecification request = getHeader();
        request.cookies(cookies.get());
        HashMap<String, String> params = new HashMap<>();
        params.put("ACTION", "UPDATESPDFBC");
        params.put("StatusFlag", statusFlag.get());
        params.put("SuspensionId", suspensionId.get());
        params.put("FBCNum", card);
        params.put("NewStatusFlag", "3");
        params.put("button", "Submit");
        request = request.queryParams(params);
        Response response = sendRequest(request, Method.POST, baseURL, true);
        Assert.assertEquals("Unexpected Response code :" + response.getStatusCode(), 200, response.getStatusCode());
        String tempPassword = response.body().htmlPath().getString("h3");
        try {
            tempPassword = tempPassword.split("temporary password is ")[1];
        } catch (ArrayIndexOutOfBoundsException arrIndexEx) {
            throw new Exception("OLBAdmin couldn't find card "+card);
        }
        temporaryPassword.set(tempPassword.substring(0, 8));
        Logger.logComment(String.format("Temporary Password generated for %s is %s", card, temporaryPassword.get()));
        AutomationData.userDetails.get().replace(AutomationData.Key.password, temporaryPassword.get());
    }

    private static RequestSpecification getHeader() {
        RequestSpecification request = given();
        RestAssured.useRelaxedHTTPSValidation();
        request.header("Content-Type", "application/x-www-form-urlencoded");
        request.header("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/webp,image/apng,*/*;q=0.8,application/signed-exchange;v=b3;q=0.9");
        request.header("Accept-Encoding", "gzip, deflate, br");
        request.header("Connection", "keep-alive");
        request.header("Cache-Control", "max-age-0");
        return request;
    }

    private static String getBaseURL() throws Exception {
        String env = AutomationData.Environments.getWebEnv();
        Pattern p = Pattern.compile("(qa)([0-9]{1})");
        Matcher m = p.matcher(env);
        if (m.find()) {
            env = m.group(1) + m.group(2);
        } else {
            Assert.fail("Pattern cannot be found: OLB admin URL update failed.");
        }
        // OLB Admin url only has QA environments.
        if (AutomationData.Environments.isWebValid() && !AutomationData.Environments.isProd()) {
            baseURL = String.format("https://olbadmin%s.dev.bmo.com/OLBAdmin/olbadmin", env);
            Logger.logComment(String.format("OLB Admin URL '%s'", env));
            return baseURL;
        } else {
            Logger.logWarning(String.format("OLB Admin Environment provided is NOT supported: %s. Supported Environments: %s", env, Arrays.toString(AutomationData.Environments.getValidWebEnvironments())));
            throw new Exception(String.format("OLB Admin Environment provided is NOT supported: %s. Supported Environments: %s", env, Arrays.toString(AutomationData.Environments.getValidWebEnvironments())));
        }
    }

    @QAFTestStep
    @Given("OLB Admin Api - Get Temporary Password")
    public void generateTempPasswordStepOLB() throws Exception {
        Logger.logStep("OLB Admin Api to get temporary password");
        adminSignIn();
        searchCard();
        generateTemporaryPasswordForDebitCard();
    }

    @QAFTestStep
    @Given("OLB Admin Api - UnSuspend card")
    public void unSuspendCardStep() throws Exception {
        Logger.logStep("OLB Admin Api to unsuspend card");
        adminSignIn();
        searchCard();
        unSuspendCard();
    }

    @QAFTestStep
    @Given("OLB Admin Api - Enable Biometrics")
    public void enableBiometrics() throws Exception {
        Logger.logStep("OLB Admin Api to enable biometrics");
        adminSignInBiometrics();
        String cardNumber = AutomationData.getCardNumber();
        biometricsEnableOrDisable(cardNumber, BIOMETRICS_STATUS.ENABLE);
    }

    @QAFTestStep
    @Given("OLB Admin Api - Disable Biometrics")
    public void disableBiometrics() throws Exception {
        Logger.logStep("OLB Admin Api to disable biometrics");
        adminSignInBiometrics();
        String cardNumber = AutomationData.getCardNumber();
        biometricsEnableOrDisable(cardNumber, BIOMETRICS_STATUS.DISABLE);
    }
}

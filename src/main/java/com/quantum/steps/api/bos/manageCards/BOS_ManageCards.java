/**
 * Holds Base Methods for BOS API's - Manage Cards
 * Created by roland.castelino on 2021-03-12
 */
package com.quantum.steps.api.bos.manageCards;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

public class BOS_ManageCards extends BOS_Base {

    static ThreadLocal<Response> validateEligibilityResponse = new ThreadLocal<>();

    public static Response getValidateEligibilityResponse() {
        return validateEligibilityResponse.get();
    }

    public static void setValidateEligibilityResponse(Response validateEligibilityResponse) {
        BOS_ManageCards.validateEligibilityResponse.set(validateEligibilityResponse);
    }

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API eligibility check
     *
     * @return response
     * @throws Exception
     */
    private static Response eligibilityCheck() throws Exception {
        Logger.logAction("BOS - Eligibility Check");
        Response response;
        RequestSpecification request = getRequestHeader();

        // URL to eligibility check
        String url = String.format("%s%s", URL_Base, API.eligibilityCheck);
        Logger.logComment(url);

        // Set Cookies
        request.cookies(getCookies());

        // Request Header
        JSONObject HdrRq = getHdrRq();

        // Request Body
        JSONObject BodyRq = new JSONObject();
        BodyRq.put(Key.creditCardNumber, getKeyValue(Key.credential));

        JSONObject EligibilityRq = new JSONObject();
        EligibilityRq.put(BOS_Base.HdrRq, HdrRq);
        EligibilityRq.put(BOS_Base.BodyRq, BodyRq);

        // Complete Request Body
        JSONObject body = new JSONObject();
        body.put(getRequestNode(Node.eligibilityCheck), EligibilityRq);
        request.body(body);

        // Eligibility Check Request
        response = sendRequest(request, Method.POST, url);

        // Check status code correct to ensure got a response back
        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("Eligibility Check - Responded");
        } else {
            Logger.logWarning(String.format("Unable to Eligibility Check - %s", statusCode));
        }
        return response;
    }

    /**
     * BOS API Lock Unlock Credit Card Status
     *
     * @return response
     * @throws Exception
     */
    private static Response lockUnlockCreditCardStatus() throws Exception {
        Logger.logAction("BOS - Credit Card Lock Status");
        Response response;
        RequestSpecification request = getRequestHeader();

        // URL to Credit Card Lock Status
        String url = String.format("%s%s", URL_Base, API.creditCardLockStatus);
        Logger.logComment(url);

        // Set Cookies
        request.cookies(getCookies());

        // Request Header
        JSONObject HdrRq = getHdrRq();

        // Request Body
        JSONObject BodyRq = new JSONObject();
        BodyRq.put(Key.creditCardNumber.toLowerCase(), getKeyValue(Key.credential));

        JSONObject LockUnlockCreditCardStatusRq = new JSONObject();
        LockUnlockCreditCardStatusRq.put(BOS_Base.HdrRq, HdrRq);
        LockUnlockCreditCardStatusRq.put(BOS_Base.BodyRq, BodyRq);

        // Complete Request Body
        JSONObject body = new JSONObject();
        body.put(getRequestNode(Node.lockUnlockCreditCardStatus), LockUnlockCreditCardStatusRq);
        request.body(body);

        // Credit Card Lock Status Request
        response = sendRequest(request, Method.POST, url);

        // Check status code correct to ensure got a response back
        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("Credit Card Lock Status - Responded");
        } else {
            Logger.logWarning(String.format("Unable to Credit Card Lock Status - %s", statusCode));
        }
        return response;
    }

    /**
     * BOS API Lock Credit Card
     *
     * @return response
     * @throws Exception
     */
    private static Response lockCreditCard() throws Exception {
        Logger.logAction("BOS - Lock Credit Card");
        Response response;
        RequestSpecification request = getRequestHeader();

        // URL to Lock Credit Card
        String url = String.format("%s%s", URL_Base, API.lockCreditCard);
        Logger.logComment(url);

        // Set Cookies
        request.cookies(getCookies());

        // Request Header
        JSONObject HdrRq = getHdrRq();

        // Request Body
        JSONObject BodyRq = new JSONObject();
        BodyRq.put(Key.creditCardNumber.toLowerCase(), getKeyValue(Key.credential));

        JSONObject LockCreditCardRq = new JSONObject();
        LockCreditCardRq.put(BOS_Base.HdrRq, HdrRq);
        LockCreditCardRq.put(BOS_Base.BodyRq, BodyRq);

        // Complete Request Body
        JSONObject body = new JSONObject();
        body.put(getRequestNode(Node.lockCreditCard), LockCreditCardRq);
        request.body(body);

        // Lock Credit Card Request
        response = sendRequest(request, Method.POST, url);

        // Check status code correct to ensure got a response back
        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("Lock Credit Card - Responded");
        } else {
            Logger.logWarning(String.format("Unable to Lock Credit Card - %s", statusCode));
        }
        return response;
    }

    /**
     * BOS API Unlock Credit Card
     *
     * @return response
     * @throws Exception
     */
    private static Response unlockCreditCard() throws Exception {
        Logger.logAction("BOS - Unlock Credit Card");
        Response response;
        RequestSpecification request = getRequestHeader();

        // URL to Unlock Credit Card
        String url = String.format("%s%s", URL_Base, API.unlockCreditCard);
        Logger.logComment(url);

        // Set Cookies
        request.cookies(getCookies());

        // Request Header
        JSONObject HdrRq = getHdrRq();

        // Request Body
        JSONObject BodyRq = new JSONObject();
        BodyRq.put(Key.creditCardNumber.toLowerCase(), getKeyValue(Key.credential));
        BodyRq.put(Key.cvcCode, AutomationData.getCVC());

        JSONObject UnlockCreditCardRq = new JSONObject();
        UnlockCreditCardRq.put(BOS_Base.HdrRq, HdrRq);
        UnlockCreditCardRq.put(BOS_Base.BodyRq, BodyRq);

        // Complete Request Body
        JSONObject body = new JSONObject();
        body.put(getRequestNode(Node.unlockCreditCard), UnlockCreditCardRq);
        request.body(body);

        // Unlock Credit Card Request
        response = sendRequest(request, Method.POST, url);

        // Check status code correct to ensure got a response back
        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("Unlock Credit Card - Responded");
        } else {
            Logger.logWarning(String.format("Unable to Unlock Credit Card - %s", statusCode));
        }
        return response;
    }

    /**
     * BOS API Validate Eligibility
     *
     * @return response
     * @throws Exception
     * @param creditCardNumber
     */
    public static Response validateEligibility(String creditCardNumber) throws Exception {
        Logger.logAction("BOS - Validate Eligibility");
        Response response;
        RequestSpecification request = getRequestHeader();

        // URL to Validate Eligibility
        String url = String.format("%s%s", URL_Base, API.validateEligibility);
        Logger.logComment(url);

        // Set Cookies
        request.cookies(getCookies());

        // Request Header
        JSONObject HdrRq = getHdrRq();

        // Request Body
        JSONObject BodyRq = new JSONObject();
        BodyRq.put(Key.creditCardNumber.toLowerCase(),creditCardNumber);

        JSONObject ValidateEligibilityRq = new JSONObject();
        ValidateEligibilityRq.put(BOS_Base.HdrRq, HdrRq);
        ValidateEligibilityRq.put(BOS_Base.BodyRq, BodyRq);

        // Complete Request Body
        JSONObject body = new JSONObject();
        body.put(getRequestNode(Node.validateEligibility), ValidateEligibilityRq);
        request.body(body);

        // Validate Eligibility Request
        response = sendRequest(request, Method.POST, url);

        // Check status code correct to ensure got a response back
        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("Validate Eligibility Status - Responded");
        } else {
            Logger.logWarning(String.format("Unable to Validate Eligibility - %s", statusCode));
        }
        return response;
    }

    /**
     * BOS API Validate Report Account Info
     *
     * @return response
     * @throws Exception
     */
    private static Response validateReportAccountInfo() throws Exception {
        Logger.logAction("BOS - Validate Report Account Info");
        Response response;
        RequestSpecification request = getRequestHeader();

        // URL to Validate Report Account Info
        String url = String.format("%s%s", URL_Base, API.validateReportAccountInfo);
        Logger.logComment(url);

        // Set Cookies
        request.cookies(getCookies());

        // Request Header
        JSONObject HdrRq = getHdrRq();

        // Request Body
        JSONObject BodyRq = new JSONObject();
        BodyRq.put(Key.creditCardNumber, getKeyValue(Key.credential));

        JSONObject ValidateReportAccountInfoRq = new JSONObject();
        ValidateReportAccountInfoRq.put(BOS_Base.HdrRq, HdrRq);
        ValidateReportAccountInfoRq.put(BOS_Base.BodyRq, BodyRq);

        // Complete Request Body
        JSONObject body = new JSONObject();
        body.put(getRequestNode(Node.validateReportAccountInfo), ValidateReportAccountInfoRq);
        request.body(body);

        // Validate Report Account Info Request
        response = sendRequest(request, Method.POST, url);

        // Check status code correct to ensure got a response back
        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("Validate Report Account Info - Responded");
        } else {
            Logger.logWarning(String.format("Unable to Validate Report Account Info - %s", statusCode));
        }
        return response;
    }

    /*
     **************************************** Step Methods ****************************************
     * public methods that call the individual API's above and perform validation / logic based on step requirement
     */

    /**
     * Step: Manage Card : Eligibility Check
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Manage Card : Eligibility Check")
    public static Response bosEligibilityCheck() throws Exception {
        Logger.logStep("BOS - Manage Card : Eligibility Check");
        Response response = eligibilityCheck();
        assertBOSCallSuccess(getResponseNode(Node.eligibilityCheck), response);
        return response;
    }

    /**
     * Step: Manage Card : Credit Card Lock Status
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Manage Card : Credit Card Lock Status")
    public static Response bosCreditCardLockStatus() throws Exception {
        Logger.logStep("BOS - Manage Card : Credit Card Lock Status");
        Response response = lockUnlockCreditCardStatus();
        assertBOSCallSuccess(getResponseNode(Node.lockUnlockCreditCardStatus), response);
        return response;
    }

    /**
     * Step: PreCondition - Manage Card : Unlock Credit Card if Status is Locked
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - PreCondition - Manage Card : Unlock Credit Card if Status is Locked")
    public static Response bosUnlockCreditCardIfStatusIsLocked() throws Exception {
        Logger.logStep("BOS - PreCondition - Manage Card : Unlock Credit Card if Status is Locked");
        Response response = bosCreditCardLockStatus();
        String authStatus = response.jsonPath().getString(String.format("%s.%s.%s", getResponseNode(Node.lockUnlockCreditCardStatus), BodyRs, Key.authStatus));
        if (!authStatus.equals("UNLOCKED")) {
            Logger.logComment(String.format("Credit Card is '%s', trying to unlock it", authStatus));
            bosUnlockCreditCard();
            Logger.logComment("Credit Card is unlocked");
        } else if (authStatus.equals("UNLOCKED")) {
            Logger.logComment(String.format("Credit Card lock status is '%s'", authStatus));
        } else {
            Logger.logWarning(String.format("Credit Card lock status is '%s'", authStatus));
            throw new Exception(String.format("Credit Card lock status is '%s'", authStatus));
        }
        return response;
    }

    /**
     * Step: Manage Card : Lock Credit Card
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Manage Card : Lock Credit Card")
    public static Response bosLockCreditCard() throws Exception {
        Logger.logStep("BOS - Manage Card : Lock Credit Card");
        Response response = lockCreditCard();
        assertBOSCallSuccess(getResponseNode(Node.lockCreditCard), response);
        return response;
    }

    /**
     * Step: Manage Card : Unlock Credit Card
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Manage Card : Unlock Credit Card")
    public static Response bosUnlockCreditCard() throws Exception {
        Logger.logStep("BOS - Manage Card : Unlock Credit Card");
        Response response = unlockCreditCard();
        assertBOSCallSuccess(getResponseNode(Node.unlockCreditCard), response);
        return response;
    }

    /**
     * Step: Manage Card : Validate Eligibility
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Manage Card : Validate Eligibility")
    public static Response bosValidateEligibility() throws Exception {
        Logger.logStep("BOS - Manage Card : Validate Eligibility");
        Response response = validateEligibility((String) getKeyValue(Key.credential));
        assertBOSCallSuccess(getResponseNode(Node.validateEligibility), response);
        setValidateEligibilityResponse(response);
        return response;
    }

    /**
     * Step: Manage Card : Validate Report Account Info
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Manage Card : Validate Report Account Info")
    public static Response bosValidateReportAccountInfo() throws Exception {
        Logger.logStep("BOS - Manage Card : Validate Report Account Info");
        Response response = validateReportAccountInfo();
        assertBOSCallSuccess(getResponseNode(Node.validateReportAccountInfo), response);
        return response;
    }

    /**
     * Step: Manage Card : Validate Eligibility for Linked Credit Card
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Manage Card : Validate Eligibility for Linked Credit Card")
    public static Response bosValidateEligibilityLinkedCreditCard() throws Exception {
        Logger.logStep("BOS - Manage Card : Validate Eligibility for Linked Credit Card");
        Response response = validateEligibility(AutomationData.getLinkedCardNumberToClick());
        assertBOSCallSuccess(getResponseNode(Node.validateEligibility), response);
        setValidateEligibilityResponse(response);
        return response;
    }

    /**
     * Method to return the value of a Key from Validate Eligibility response
     *
     * @throws Exception
     * @return
     */
    public static Object getValidateEligibilityKeyValue(String key) throws Exception {
        return getValidateEligibilityResponse().jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.validateEligibility), BodyRs, key));
    }


}

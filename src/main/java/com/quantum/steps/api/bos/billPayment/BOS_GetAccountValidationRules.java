/**
 * Holds Methods for BOS API's - Bill Payments- Get Account Validation Rules
 * Created by Vivek Gupta on 2021-04-28
 */
package com.quantum.steps.api.bos.billPayment;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

public class BOS_GetAccountValidationRules extends BOS_Base {

    static ThreadLocal<Response> getAccountValidationRulesResponse = new ThreadLocal<>();
    static ThreadLocal<String> allowedMaxLength = new ThreadLocal<>();
    static ThreadLocal<String> allowedMinLength = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API Get Account Validation Rules
     *
     * @return response
     * @throws Exception
     */
    private static Response getAccountValidationRules(JSONObject body) throws Exception {
        Logger.logAction("BOS - Get Account Validation Rules");
        // URL Get Account Validation Rules
        String url = String.format("%s%s", URL_Base, API.getAccountValidationRules);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.getAccountValidationRules, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - Get Account Validation Rules
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                BodyRq.put(Key.billerId, AutomationData.getBillerID());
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
     * Step: Bill Payment : Get Account Validation Rules
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Bill Payment : Get Account Validation Rules")
    public static Response bosGetAccountValidationRules() throws Exception {
        Logger.logStep("BOS - Bill Payment : Get Account Validation Rules");
        Response response = getAccountValidationRules(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.getAccountValidationRules), response);
        setGetAccountValidationRulesResponse(response);
        setMaxAccountLength();
        setMinAccountLength();
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Account Validation Response globally so it can be used later
     *
     * @param response Account Validation response whenever the Account Validation API call is being made
     * @throws Exception
     */
    public static void setGetAccountValidationRulesResponse(Response response) {
        getAccountValidationRulesResponse.set(response);
    }

    /**
     * Get Account Validation Response globally so it can be used later
     *
     * @return Account Validation response whenever the Account Validation API call is being made
     * @throws Exception
     */
    public static Response getGetAccountValidationRulesResponse() {
        return getAccountValidationRulesResponse.get();
    }

    /**
     * Get Max Allowed Account Length globally so it can be used later
     *
     * @return String Max Allowed Account Length
     * @throws Exception
     */
    public static String getAllowedMaxLength() {
        return allowedMaxLength.get();
    }

    /**
     * Set Max Allowed Account Length for the biller ID
     *
     * @param Allowed Account Length to be set
     * @throws Exception
     */
    public static void setAllowedMaxLength(String allowedMaxLength) {
        BOS_GetAccountValidationRules.allowedMaxLength.set(allowedMaxLength);
    }

    /**
     * Get Min Allowed Account Length globally so it can be used later
     *
     * @return String Min Allowed Account Length
     * @throws Exception
     */
    public static String getAllowedMinLength() {
        return allowedMinLength.get();
    }

    /**
     * Set Min Allowed Account Length for the biller ID
     *
     * @param Min Allowed Account Length to be set
     * @throws Exception
     */
    public static void setAllowedMinLength(String allowedMaxLength) {
        BOS_GetAccountValidationRules.allowedMinLength.set(allowedMaxLength);
    }

    /**
     * Get Max Account Length
     *
     * @return Max Allowed Account Length String
     * @throws Exception
     */
    public static String setMaxAccountLength() throws Exception {
        String allowedMaxLength = getGetAccountValidationRulesResponse().jsonPath().get(String.format("%s.%s.%s.%s", getResponseNode(Node.getAccountValidationRules), BodyRs, Key.accountCharacteristics, Key.maximum));
        setAllowedMaxLength(allowedMaxLength);
        return allowedMaxLength;
    }

    /**
     * Get Min Account Length
     *
     * @return Min Allowed Account Length String
     * @throws Exception
     */
    public static String setMinAccountLength() throws Exception {
        String allowedMinLength = getGetAccountValidationRulesResponse().jsonPath().get(String.format("%s.%s.%s.%s", getResponseNode(Node.getAccountValidationRules), BodyRs, Key.accountCharacteristics, Key.minimum));
        setAllowedMinLength(allowedMinLength);
        return allowedMinLength;
    }
}

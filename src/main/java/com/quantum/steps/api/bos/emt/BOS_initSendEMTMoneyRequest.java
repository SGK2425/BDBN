/**
 * Holds Methods for BOS API's - EMT- initSendEMTMoneyRequest
 * Created by Vivek Gupta on 2021-09-16
 */
package com.quantum.steps.api.bos.emt;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

public class BOS_initSendEMTMoneyRequest extends BOS_Base {

    static ThreadLocal<Response> initSendEMTMoneyRequestResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API - initSendEMTMoneyRequest
     *
     * @return response
     * @throws Exception
     */
    private static Response initSendEMTMoneyRequest(JSONObject body) throws Exception {
        Logger.logAction("BOS - init Send EMT Money Request");
        // URL initSendEMTMoneyRequest
        String url = String.format("%s%s", URL_Base, API.initSendEMTMoneyRequest);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.initSendEMTMoneyRequest, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - initSendEMTMoneyRequest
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
     * Step: EMT : init Send EMT Money Request
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : init Send EMT Money Request")
    public static Response bosInitSendEMTMoneyRequest() throws Exception {
        Logger.logStep("BOS - EMT : Init Send EMT Money Request");
        Response response = initSendEMTMoneyRequest(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.initSendEMTMoneyRequest), response);
        setInitSendEMTMoneyRequestResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set initSendEMTMoneyRequest Response globally so it can be used later
     *
     * @param response - response whenever the initSendEMTMoneyRequest API call is being made
     * @throws Exception
     */
    public static void setInitSendEMTMoneyRequestResponse(Response response) {
        initSendEMTMoneyRequestResponse.set(response);
    }

    /**
     * Get initSendEMTMoneyRequest Response globally so it can be used later
     *
     * @return response whenever the initSendEMTMoneyRequest API call is being made
     * @throws Exception
     */
    public static Response getInitSendEMTMoneyRequestResponse() {
        return initSendEMTMoneyRequestResponse.get();
    }


    /**
     * Get transactionToken
     *
     * @return transactionToken - transactionToken for initMoneyRequest
     * @throws Exception
     */
    public static String bosGetTransactionToken() throws Exception {
        Response initSendEMTResponse = getInitSendEMTMoneyRequestResponse();
        String tranSessionId = initSendEMTResponse.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.initSendEMTMoneyRequest), BodyRs, Key.transactionToken));
        return tranSessionId;
    }

    /**
     * Get maxOutgoingMoneyRequestAmount
     *
     * @return maxOutgoingMoneyRequestAmount - maxOutgoingMoneyRequestAmount for initMoneyRequest
     * @throws Exception
     */
    public static String bosGetMaxOutgoingMoneyRequestAmount() throws Exception {
        Response initSendEMTResponse = getInitSendEMTMoneyRequestResponse();
        String tranSessionId = initSendEMTResponse.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.initSendEMTMoneyRequest), BodyRs, Key.maxOutgoingMoneyRequestAmount));
        return tranSessionId;
    }


}

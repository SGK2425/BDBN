/**
 * Holds Methods for BOS API's - EMT- cancelEMTMoneyRequest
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

public class BOS_cancelEMTMoneyRequest extends BOS_Base {

    static ThreadLocal<Response> cancelEMTMoneyRequestResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API - cancelEMTMoneyRequest
     *
     * @return response
     * @throws Exception
     */
    private static Response cancelEMTMoneyRequest(JSONObject body) throws Exception {
        Logger.logAction("BOS - cancel EMT Money Request");
        // URL cancelEMTMoneyRequest
        String url = String.format("%s%s", URL_Base, API.cancelEMTMoneyRequest);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.cancelEMTMoneyRequest, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - cancelEMTMoneyRequest
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                String confirmationNumber = BOS_sendEMTMoneyRequest.getConfirmationNumber();
                String transferReferenceId = BOS_getEMTMoneyRequestHistory.getTransferReferenceId(confirmationNumber);
                BodyRq.put(Key.transferReferenceId,transferReferenceId);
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
     * Step: EMT : Cancel EMT Money Request
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : Cancel EMT Money Request")
    public static Response bosCancelEMTMoneyRequest() throws Exception {
        Logger.logStep("BOS - EMT : Cancel EMT Money Request");
        Response response = cancelEMTMoneyRequest(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.cancelEMTMoneyRequest), response);
        setCancelEMTMoneyRequestResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set cancelEMTMoneyRequest Response globally so it can be used later
     *
     * @param response - response whenever the cancelEMTMoneyRequest API call is being made
     * @throws Exception
     */
    public static void setCancelEMTMoneyRequestResponse(Response response) {
        cancelEMTMoneyRequestResponse.set(response);
    }

    /**
     * Get cancelEMTMoneyRequest Response globally so it can be used later
     *
     * @return response whenever the cancelEMTMoneyRequest API call is being made
     * @throws Exception
     */
    public static Response getCancelEMTMoneyRequestResponse() {
        return cancelEMTMoneyRequestResponse.get();
    }


    /**
     * Cancel MoneyRequest based on Confirmation Number
     *
     * @throws Exception
     */
    public static void bosCancelEMTMoneyRequest(String confirmationNumber) throws Exception {
        JSONObject BodyRq = new JSONObject();
        Logger.logComment("BOS - EMT : Cancel EMT Money Request based on the confirmation Number");
        String transferReferenceId = BOS_getEMTMoneyRequestHistory.getTransferReferenceId(confirmationNumber);
        BodyRq.put(Key.transferReferenceId,transferReferenceId);
        Response response = cancelEMTMoneyRequest(BodyRq);
        assertBOSCallSuccess(getResponseNode(Node.cancelEMTMoneyRequest), response);
    }

}

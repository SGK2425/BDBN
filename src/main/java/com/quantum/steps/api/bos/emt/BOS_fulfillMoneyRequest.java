/**
 * Holds Methods for BOS API's - EMT- fulfillMoneyRequest
 * Created by Vivek Gupta on 2021-09-23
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
import org.testng.Assert;

public class BOS_fulfillMoneyRequest extends BOS_Base {

    static ThreadLocal<Response> fulfillMoneyRequestResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API - fulfillMoneyRequest
     *
     * @return response
     * @throws Exception
     */
    private static Response fulfillMoneyRequest(JSONObject body) throws Exception {
        Logger.logAction("BOS - Fulfill Money Request");
        // URL fulfillMoneyRequest
        String url = String.format("%s%s", URL_Base, API.fulfillMoneyRequest);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.fulfillMoneyRequest, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - fulfillMoneyRequest
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                Response initFulfillResponse = BOS_initFulfillMoneyRequest.getInitFulfillMoneyRequestResponse();
                Assert.assertNotNull(initFulfillResponse,"Init Fullfill Response is not expected to be null");
                String paymentRequestReferenceNumber = initFulfillResponse.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.InitFulfillMoneyRequest), BodyRs, Key.paymentRequestReferenceNumber));
                Float amount = initFulfillResponse.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.InitFulfillMoneyRequest), BodyRs, Key.amount));
                String recipientName = initFulfillResponse.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.InitFulfillMoneyRequest), BodyRs, Key.requesterLegalName));
                String transactionToken = initFulfillResponse.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.InitFulfillMoneyRequest), BodyRs, Key.transactionToken));
                String recipientEmail = initFulfillResponse.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.InitFulfillMoneyRequest), BodyRs, Key.requesterEmail));
                String currency = initFulfillResponse.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.InitFulfillMoneyRequest), BodyRs, Key.currency));
                String accountIndex = BOS_initFulfillMoneyRequest.bosGetAccountToDebitIndex(amount.toString());
                BodyRq.put(Key.paymentRequestId,paymentRequestReferenceNumber);
                BodyRq.put(Key.recipientName,recipientName);
                BodyRq.put(Key.recipientEmail,recipientEmail);
                BodyRq.put(Key.currency,currency);
                BodyRq.put(Key.amount,amount);
                BodyRq.put(Key.transactionToken,transactionToken);
                BodyRq.put(Key.accountIndex,accountIndex);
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
     * Step: EMT : fulfillMoneyRequest
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : Fulfill Money Request")
    public static Response bosFulfillMoneyRequest() throws Exception {
        Logger.logStep("BOS - EMT : Fulfill Money Request");
        Response response = fulfillMoneyRequest(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.fulfillMoneyRequest), response);
        setFulfillMoneyRequestResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set fulfillMoneyRequest Response globally so it can be used later
     *
     * @param response - response whenever the fulfillMoneyRequest API call is being made
     * @throws Exception
     */
    public static void setFulfillMoneyRequestResponse(Response response) {
        fulfillMoneyRequestResponse.set(response);
    }

    /**
     * Get fulfillMoneyRequest Response globally so it can be used later
     *
     * @return response whenever the fulfillMoneyRequest API call is being made
     * @throws Exception
     */
    public static Response getFulfillMoneyRequestResponse() {
        return fulfillMoneyRequestResponse.get();
    }




}

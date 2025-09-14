/**
 * Holds Methods for BOS API's - EMT- initFulfillMoneyRequest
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

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static java.lang.Double.compare;

public class BOS_initFulfillMoneyRequest extends BOS_Base {

    static ThreadLocal<Response> initFulfillMoneyRequestResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API - initFulfillMoneyRequest
     *
     * @return response
     * @throws Exception
     */
    private static Response initFulfillMoneyRequest(JSONObject body) throws Exception {
        Logger.logAction("BOS - init Fulfill Money Request");
        // URL initReceiveEMTV02
        String url = String.format("%s%s", URL_Base, API.initFulfillMoneyRequest);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.initFulfillMoneyRequest, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - initFulfillMoneyRequest
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                String paymentRequestId = BOS_sendEMTMoneyRequest.getPaymentRequestId();
                Assert.assertNotNull(paymentRequestId, "Payment Request Id is not expected to be null");
                BodyRq.put(Key.paymentRequestId, paymentRequestId);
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
     * Step: EMT : initFulfillMoneyRequest
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : init Fulfill Money Request")
    public static Response bosInitFulfillMoneyRequest() throws Exception {
        Logger.logStep("BOS - EMT : Init Fulfill Money Request");
        Response response = initFulfillMoneyRequest(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.InitFulfillMoneyRequest), response);
        setInitFulfillMoneyRequestResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set initFulfillMoneyRequest Response globally so it can be used later
     *
     * @param response - response whenever the initFulfillMoneyRequest API call is being made
     * @throws Exception
     */
    public static void setInitFulfillMoneyRequestResponse(Response response) {
        initFulfillMoneyRequestResponse.set(response);
    }

    /**
     * Get initFulfillMoneyRequest Response globally so it can be used later
     *
     * @return response whenever the initFulfillMoneyRequest API call is being made
     * @throws Exception
     */
    public static Response getInitFulfillMoneyRequestResponse() {
        return initFulfillMoneyRequestResponse.get();
    }

    /**
     * Get account to Debit Index
     *
     * @param amount
     * @return accountIndex
     * @throws Exception
     */
    public static String bosGetAccountToDebitIndex(String amount) throws Exception {
        Response initFulfillEMTResponse = getInitFulfillMoneyRequestResponse();
        List<Map> accountToDebitList = initFulfillEMTResponse.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.InitFulfillMoneyRequest), BodyRs, Key.accountToDebit));
        for (Map accountToDebit : accountToDebitList) {
            String balance = (String) accountToDebit.get(Key.balance);
            Double existingBalance = Double.parseDouble(balance);
            Double expectedAmount = Double.parseDouble(amount);
            if (compare(existingBalance, expectedAmount) == 1) {
                return (String) accountToDebit.get(Key.index);
            }
        }
        return null;
    }

    /**
     * Get InitFulfillResponse for a specific Payment ID
     *
     * @param paymentId - Payment ID for the initFulfil call
     * @return HashMap - Details of the InitFulfill Response
     * @throws Exception
     */
    public static HashMap getInitFulfillEMTResponse(String paymentId) throws Exception {
        JSONObject BodyRq = new JSONObject();
        HashMap<String, String> initFulfillMap = new HashMap<>();
        Assert.assertNotNull(paymentId, "Payment Request Id is not expected to be null");
        BodyRq.put(BOS_Base.Key.paymentRequestId, paymentId);
        Response response = initFulfillMoneyRequest(BodyRq);
        assertBOSCallSuccess(getResponseNode(Node.InitFulfillMoneyRequest), response);
        setInitFulfillMoneyRequestResponse(response);
        String amount = response.jsonPath().getString(String.format("%s.%s.%s", getResponseNode(BOS_Base.Node.InitFulfillMoneyRequest), BodyRs, Key.amount));
        String message = response.jsonPath().getString(String.format("%s.%s.%s", getResponseNode(BOS_Base.Node.InitFulfillMoneyRequest), BodyRs, Key.message));
        String senderFirstName = response.jsonPath().getString(String.format("%s.%s.%s.%s", getResponseNode(BOS_Base.Node.InitFulfillMoneyRequest), BodyRs, Key.senderProfile, Key.senderFirstName));
        String senderLastName = response.jsonPath().getString(String.format("%s.%s.%s.%s", getResponseNode(BOS_Base.Node.InitFulfillMoneyRequest), BodyRs, Key.senderProfile, Key.senderLastName));
        String senderEmail = response.jsonPath().getString(String.format("%s.%s.%s.%s", getResponseNode(BOS_Base.Node.InitFulfillMoneyRequest), BodyRs, Key.senderProfile, Key.emailAddress));
        String senderName = String.format("%s %s", senderFirstName, senderLastName);
        String requesterLegalName = response.jsonPath().getString(String.format("%s.%s.%s", getResponseNode(BOS_Base.Node.InitFulfillMoneyRequest), BodyRs, Key.requesterLegalName));
        String requesterEmail = response.jsonPath().getString(String.format("%s.%s.%s", getResponseNode(BOS_Base.Node.InitFulfillMoneyRequest), BodyRs, Key.requesterEmail));
        String expiryDate = response.jsonPath().getString(String.format("%s.%s.%s", getResponseNode(BOS_Base.Node.InitFulfillMoneyRequest), BodyRs, Key.expiryDate));

        initFulfillMap.put(Key.amount, amount);
        initFulfillMap.put(Key.message, message);
        initFulfillMap.put(Key.senderName, senderName);
        initFulfillMap.put(Key.senderEmail, senderEmail);
        initFulfillMap.put(Key.requesterLegalName, requesterLegalName);
        initFulfillMap.put(Key.requesterEmail, requesterEmail);
        initFulfillMap.put(Key.expiryDate, expiryDate);
        return initFulfillMap;
    }

    /**
     * Get Min/Max Limits map from init Fulfil call
     *
     * @return HashMap - Map of Limits for the card number
     * @throws Exception
     */
    public static HashMap bosGetMinMaxResponses() throws Exception {
        HashMap<String, String> initFulfillLimitsMap = new HashMap<>();
        Response response = getInitFulfillMoneyRequestResponse();
        String maxPerDay = response.jsonPath().getString(String.format("%s.%s.%s.%s", getResponseNode(BOS_Base.Node.InitFulfillMoneyRequest), BodyRs, Key.limits, Key.maxPerDay));
        String maxPerMonth = response.jsonPath().getString(String.format("%s.%s.%s.%s", getResponseNode(BOS_Base.Node.InitFulfillMoneyRequest), BodyRs, Key.limits, Key.maxPerMonth));
        String maxPerWeek = response.jsonPath().getString(String.format("%s.%s.%s.%s", getResponseNode(BOS_Base.Node.InitFulfillMoneyRequest), BodyRs, Key.limits, Key.maxPerWeek));
        String minPerTrans = response.jsonPath().getString(String.format("%s.%s.%s.%s", getResponseNode(BOS_Base.Node.InitFulfillMoneyRequest), BodyRs, Key.limits, Key.minPerTrans));
        String maxPerTrans = response.jsonPath().getString(String.format("%s.%s.%s.%s", getResponseNode(BOS_Base.Node.InitFulfillMoneyRequest), BodyRs, Key.limits, Key.maxPerTrans));
        initFulfillLimitsMap.put(Key.maxPerDay, maxPerDay);
        initFulfillLimitsMap.put(Key.maxPerMonth, maxPerMonth);
        initFulfillLimitsMap.put(Key.maxPerWeek, maxPerWeek);
        initFulfillLimitsMap.put(Key.minPerTrans, minPerTrans);
        initFulfillLimitsMap.put(Key.maxPerTrans, maxPerTrans);
        return initFulfillLimitsMap;
    }


}

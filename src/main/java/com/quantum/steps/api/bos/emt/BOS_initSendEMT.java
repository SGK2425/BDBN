/**
 * Holds Methods for BOS API's - EMT- initSendEMT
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

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static java.lang.Double.compare;

public class BOS_initSendEMT extends BOS_Base {

    static ThreadLocal<Response> initSendEMTResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API - initSendEMT
     *
     * @return response
     * @throws Exception
     */
    private static Response initSendEMT(JSONObject body) throws Exception {
        Logger.logAction("BOS - init Send EMT");
        // URL initSendEMT
        String url = String.format("%s%s", URL_Base, API.initSendEMT);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.initSendEMT, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - initSendEMT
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
     * Step: EMT : init Send EMT
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : init Send EMT")
    public static Response bosInitSendEMT() throws Exception {
        Logger.logStep("BOS - EMT : init Send EMT");
        Response response = initSendEMT(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.InitSendEMT), response);
        setInitSendEMTResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set initSendEMT Response globally so it can be used later
     *
     * @param response - response whenever the initSendEMT API call is being made
     * @throws Exception
     */
    public static void setInitSendEMTResponse(Response response) {
        initSendEMTResponse.set(response);
    }

    /**
     * Get initSendEMT Response globally so it can be used later
     *
     * @return response whenever the initSendEMT API call is being made
     * @throws Exception
     */
    public static Response getInitSendEMTResponse() {
        return initSendEMTResponse.get();
    }

    /**
     * Get transactionToken
     *
     * @return transactionToken - transactionToken for sendEMT
     * @throws Exception
     */
    public static String bosGetTransactionToken() throws Exception {
        Response initSendEMTResponse = getInitSendEMTResponse();
        String tranSessionId = initSendEMTResponse.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.InitSendEMT), BodyRs, Key.transactionToken));
        return tranSessionId;
    }

    /**
     * Get Recipient Id
     *
     * @param index - payee Index to be used
     * @return recipientId
     * @throws Exception
     */
    public static String bosGetRecipientId(int index) throws Exception {
        Response initSendEMTResponse = getInitSendEMTResponse();
        List<Map> payeeList = initSendEMTResponse.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.InitSendEMT), BodyRs, Key.payeeList));
        return (String) payeeList.get(index).get(Key.recipientId);
    }

    /**
     * Get accountIndex
     *
     * @param amount - amount the account should have
     * @return accountIndex
     * @throws Exception
     */
    public static String bosGetAccountIndex(String amount) throws Exception {
        Response initSendEMTResponse = getInitSendEMTResponse();
        List<Map> accountsToDebitList = initSendEMTResponse.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.InitSendEMT), BodyRs, Key.accountToDebit));
        for (Map accountToDebit : accountsToDebitList) {
            String balance = (String) accountToDebit.get(Key.balance);
            Double existingBalance = Double.parseDouble(balance);
            Double expectedAmount = Double.parseDouble(amount);
            if (compare(existingBalance,expectedAmount) == 1) {
                return (String) accountToDebit.get(Key.index);
            }
        }
        return null;
    }

    /**
     * Get Min/Max Limits map from init Send call
     *
     * @return HashMap - Map of Limits for the card number
     * @throws Exception
     */
    public static HashMap bosGetMinMaxResponses() throws Exception {
        HashMap<String, String> initSendLimitsMap = new HashMap<>();
        Response response = getInitSendEMTResponse();
        String maxPerDay = response.jsonPath().getString(String.format("%s.%s.%s.%s", getResponseNode(BOS_Base.Node.InitSendEMT), BodyRs, Key.limits, Key.maxPerDay));
        String maxPerMonth = response.jsonPath().getString(String.format("%s.%s.%s.%s", getResponseNode(BOS_Base.Node.InitSendEMT), BodyRs, Key.limits, Key.maxPerMonth));
        String maxPerWeek = response.jsonPath().getString(String.format("%s.%s.%s.%s", getResponseNode(BOS_Base.Node.InitSendEMT), BodyRs, Key.limits, Key.maxPerWeek));
        String minPerTrans = response.jsonPath().getString(String.format("%s.%s.%s.%s", getResponseNode(BOS_Base.Node.InitSendEMT), BodyRs, Key.limits, Key.minPerTrans));
        String maxPerTrans = response.jsonPath().getString(String.format("%s.%s.%s.%s", getResponseNode(BOS_Base.Node.InitSendEMT), BodyRs, Key.limits, Key.maxPerTrans));
        initSendLimitsMap.put(Key.maxPerDay, maxPerDay);
        initSendLimitsMap.put(Key.maxPerMonth, maxPerMonth);
        initSendLimitsMap.put(Key.maxPerWeek, maxPerWeek);
        initSendLimitsMap.put(Key.minPerTrans, minPerTrans);
        initSendLimitsMap.put(Key.maxPerTrans, maxPerTrans);
        return initSendLimitsMap;
    }

}

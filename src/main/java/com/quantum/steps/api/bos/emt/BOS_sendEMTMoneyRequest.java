/**
 * Holds Methods for BOS API's - EMT- sendEMTMoneyRequest
 * Created by Vivek Gupta on 2021-09-16
 */
package com.quantum.steps.api.bos.emt;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.chs.emt.moneyRequest.CHS_MoneyRequest;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;
import org.testng.Assert;

import java.util.List;
import java.util.Map;

public class BOS_sendEMTMoneyRequest extends BOS_Base {

    static ThreadLocal<Response> sendEMTMoneyRequestResponse = new ThreadLocal<>();
    static ThreadLocal<String> paymentRequestId = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API - sendEMTMoneyRequest
     *
     * @return response
     * @throws Exception
     */
    private static Response sendEMTMoneyRequest(JSONObject body) throws Exception {
        Logger.logAction("BOS - Send EMT Request");
        // URL sendEMTMoneyRequest
        String url = String.format("%s%s", URL_Base, API.sendEMTMoneyRequest);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.sendEMTMoneyRequest, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - sendEMTMoneyRequest
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                String transactionToken = BOS_initSendEMTMoneyRequest.bosGetTransactionToken();
                Assert.assertNotNull(transactionToken, "Transaction Token cannot be null");
                BodyRq.put(Key.moneyRequestAmount, defaultAmount);
                BodyRq.put(Key.transactionToken, transactionToken);
                BodyRq.put(Key.memoText, defaultMessage);
                //Using the Newly added Recipient
                Response addEMTRecipientResponse = BOS_addEMTRecipientNonOTP.getAddEMTRecipientNonOTPResponse();
                String recipientId = addEMTRecipientResponse.jsonPath().get(String.format(String.format("%s.%s.%s", getResponseNode(Node.addEMTRecipientNonOTP), BodyRs, Key.recipientId)));
                BodyRq.put(Key.recipientId, recipientId);
                List<Map> accountToCreditLst = BOS_getEMTProfile.getAccounts(Key.accountsToCredit);
                Assert.assertNotNull(accountToCreditLst, String.format("'%s' List has no accounts to credit", accountToCreditLst));
                String accountIndex = (String) accountToCreditLst.get(0).get(Key.index);
                BodyRq.put(Key.accountIndex, accountIndex);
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
     * Step: EMT : send EMT Money Request
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : Send EMT Money Request")
    public static Response bosSendEMTMoneyRequest() throws Exception {
        Logger.logStep("BOS - EMT : send EMT Money Request");
        Response response = sendEMTMoneyRequest(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.sendEMTMoneyRequest), response);
        setSendEMTMoneyRequestResponse(response);
        return response;
    }

    /**
     * Step: BOS - EMT : Send EMT Money Request and set Payment ID
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : Send EMT Money Request and set Payment ID")
    public static Response bosSendEMTMoneyRequestAndSetPaymentID() throws Exception {
        Logger.logStep("BOS - EMT : send EMT Money Request");
        Response response = sendEMTMoneyRequest(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.sendEMTMoneyRequest), response);
        setSendEMTMoneyRequestResponse(response);
        setPaymentRequestId();
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set sendEMTMoneyRequest Response globally so it can be used later
     *
     * @param response - response whenever the sendEMTMoneyRequest API call is being made
     * @throws Exception
     */
    public static void setSendEMTMoneyRequestResponse(Response response) {
        sendEMTMoneyRequestResponse.set(response);
    }

    /**
     * Get sendEMTMoneyRequest Response globally so it can be used later
     *
     * @return response whenever the sendEMTMoneyRequest API call is being made
     * @throws Exception
     */
    public static Response getSendEMTMoneyRequestResponse() {
        return sendEMTMoneyRequestResponse.get();
    }

    /**
     * Get Confirmation Number
     *
     * @return confirmation Number for sent EMT
     * @throws Exception
     */
    public static String getConfirmationNumber() throws Exception {
        return getSendEMTMoneyRequestResponse().jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.sendEMTMoneyRequest), BodyRs, Key.confirmationNumber));
    }

    /**
     * Get Payment Request Id
     *
     * @return Payment Request Id returned from CHS API
     * @throws Exception
     */
    public static String getPaymentRequestId() {
        return paymentRequestId.get();
    }

    /**
     * Set Payment Request Id - Using the CHS API (Money Request)
     *
     * @return confirmation Number for sent EMT
     * @throws Exception
     */
    public static void setPaymentRequestId() throws Exception {
        String confirmationNumber = getConfirmationNumber();
        Assert.assertFalse(confirmationNumber.isBlank(),String.format("'%s' Confirmation Number cannot be Blank",confirmationNumber));
        String generatedPaymentRequestId = CHS_MoneyRequest.getPaymentRequestIdForConfirmationNumber(confirmationNumber);
        Assert.assertFalse(generatedPaymentRequestId.isBlank(),String.format("'%s' Generated Payment Request ID cannot be Blank",generatedPaymentRequestId));
        BOS_sendEMTMoneyRequest.paymentRequestId.set(generatedPaymentRequestId);
    }
}

/**
 * Holds Methods for BOS API's - EMT- sendEMT
 * Created by Vivek Gupta on 2021-09-15
 */
package com.quantum.steps.api.bos.emt;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.locale.LocaleBase;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.chs.emt.moneyTransfer.CHS_MoneyTransfer;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.apache.commons.lang.StringUtils;
import org.json.simple.JSONObject;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertNotNull;

public class BOS_sendEMT extends BOS_Base {

    static ThreadLocal<Response> sendEMTResponse = new ThreadLocal<>();
    static ThreadLocal<String> paymentId = new ThreadLocal<>();





    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API - sendEMT
     *
     * @return response
     * @throws Exception
     */
    private static Response sendEMT(JSONObject body) throws Exception {
        Logger.logAction("BOS - Send EMT");
        // URL sendEMT
        String url = String.format("%s%s", URL_Base, API.sendEMT);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.sendEMT, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - sendEMT
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                String tranSessionId = BOS_initTranSession.bosGetTranSessionId();
                assertNotNull(tranSessionId, "Transaction Session ID cannot be null");
                String transactionToken = BOS_initSendEMT.bosGetTransactionToken();
                assertNotNull(transactionToken, "Transaction Token cannot be null");
                BodyRq.put(Key.securityQuestion0, defaultSecurityQuestion0);
                BodyRq.put(Key.securityResponse0, defaultSecurityResponse0);
                BodyRq.put(Key.amount, defaultAmount);
                BodyRq.put(Key.transactionToken, transactionToken);
                BodyRq.put(Key.tranSessionId, tranSessionId);
                BodyRq.put(Key.memo, defaultMessage);
                Response initSendEMTResponse = BOS_initSendEMT.getInitSendEMTResponse();
                String userEmail = initSendEMTResponse.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.InitSendEMT), BodyRs, Key.userEmail));
                BodyRq.put(Key.senderEmail, userEmail);
                Object senderProfile = initSendEMTResponse.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.InitSendEMT), BodyRs, Key.senderProfile));
                BodyRq.put(Key.senderProfile, senderProfile);
                Response addEMTRecipientResponse = BOS_addEMTRecipientNonOTP.getAddEMTRecipientNonOTPResponse();
                String recipientId = addEMTRecipientResponse.jsonPath().get(String.format(String.format("%s.%s.%s", getResponseNode(Node.addEMTRecipientNonOTP), BodyRs, Key.recipientId)));
                BodyRq.put(Key.recipientId, recipientId);
                String accountIndex = BOS_initSendEMT.bosGetAccountIndex(defaultAmount);
                assertNotNull(accountIndex, "Account Index cannot be null");
                BodyRq.put(Key.accountIndex, accountIndex);
                return BodyRq;
            default:
                break;
        }
        return null;
    }

    /**
     * Body for BOS API - sendEMTAutoDeposit
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBodyAutoDeposit(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                String tranSessionId = BOS_initTranSession.bosGetTranSessionId();
                assertNotNull(tranSessionId, "Transaction Session ID cannot be null");
                String transactionToken = BOS_initSendEMT.bosGetTransactionToken();
                assertNotNull(transactionToken, "Transaction Token cannot be null");
                BodyRq.put(Key.amount, defaultAmount);
                BodyRq.put(Key.transactionToken, transactionToken);
                BodyRq.put(Key.tranSessionId, tranSessionId);
                BodyRq.put(Key.memo, defaultMessage);
                Response initSendEMTResponse = BOS_initSendEMT.getInitSendEMTResponse();
                String userEmail = initSendEMTResponse.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.InitSendEMT), BodyRs, Key.userEmail));
                BodyRq.put(Key.senderEmail, userEmail);
                Object senderProfile = initSendEMTResponse.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.InitSendEMT), BodyRs, Key.senderProfile));
                BodyRq.put(Key.senderProfile, senderProfile);
                String accountIndex = BOS_initSendEMT.bosGetAccountIndex(defaultAmount);
                assertNotNull(accountIndex, "Account Index cannot be null");
                BodyRq.put(Key.accountIndex, accountIndex);
                Map autoDepositMap = BOS_getEMTRecipient.getAutoDepositRecipient();
                Assert.assertFalse(autoDepositMap.isEmpty());
                BodyRq.put(Key.recipientId, autoDepositMap.get(Key.recipientId));
                BodyRq.put(Key.recipientAutoDepositId, autoDepositMap.get(Key.recipientAutoDepositId));
                return BodyRq;
            default:
                break;
        }
        return null;
    }

    /**
     * Get Custom Body for some field with some Memo Text
     *
     * @param memoText -  Custom Memo Text
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBodyCustomBody(String field, String memoText) throws Exception {
        JSONObject defaultBody = getBody(ResponseType.SUCCESS);
        defaultBody.put(field,memoText);
        return defaultBody;
    }

    /**
     * Send EMT Malicious Error Messages - English/French Locale
     *
     * @param finalFieldName
     * @return JSONObject body
     * @throws Exception
     */
    private static String sendEMTMaliciousTextErrorMessage(String finalFieldName) {
        if (LocaleBase.isEnglish()) {
            return String.format("%s is invalid. Please verify and re-enter.",finalFieldName);
        } else {
            return String.format("%s est erronï¿½. Veuillez le vï¿½rifier et recommencer.",finalFieldName);
        }
    }


    /*
     **************************************** Step Methods ****************************************
     * public methods that call the individual API's above and perform validation / logic based on step requirement
     */

    /**
     * Step: EMT : send EMT
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : Send EMT")
    public static Response bosSendEMT() throws Exception {
        Logger.logStep("BOS - EMT : Send EMT");
        Response response = sendEMT(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.sendEMT), response);
        setSendEMTResponse(response);
        return response;
    }

    /**
     * Step: BOS - EMT : Check EMT Error with Malicious Text
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : Check Send EMT Error with \"(.+)\" Malicious Text")
    public static void bosCheckSendEMTWithMaliciousText(String maliciousTestField) throws Exception {
        Logger.logStep(String.format("BOS - EMT : Check Sent EMT Error with Malicious Text",maliciousTestField));
        List<String> maliciousFieldsNotWorking = new ArrayList<>();
        String fieldName = "";
        switch(maliciousTestField) {
            case "memo":
                fieldName = StringUtils.capitalize(maliciousTestField);
                break;
            case "senderEmail":
                fieldName = "Sender Email";
                break;
        }
        String finalFieldName = fieldName;
        BOS_Base.maliciousMemoTextList.forEach(maliciousText -> {
            try {
                BOS_initSendEMT.bosInitSendEMT();
                BOS_initTranSession.bosInitTranSession();
                Logger.logComment(String.format("Validating Malicious Text '%s' on '%s' field on send EMT",maliciousText,maliciousTestField));
                Response response = sendEMT(getBodyCustomBody(maliciousTestField,maliciousText));
                setSendEMTResponse(response);
                assertBOSCall(getResponseNode(Node.sendEMT), response, Error);
                assertErrorMsgInErrorList(getResponseNode(Node.sendEMT), response, finalFieldName,String.format("EMT/SD/BOS/%s/invalid",maliciousTestField),
                        sendEMTMaliciousTextErrorMessage(finalFieldName));
            } catch (Throwable e) {
                Logger.logWarning(String.format("'%s' malicious text is not generating an exception in Send EMT, actual response '%s'",maliciousText,getSendEMTResponse().body()));
                maliciousFieldsNotWorking.add(maliciousText);
                e.printStackTrace();
            }
        });
        Assert.assertTrue(maliciousFieldsNotWorking.isEmpty(),String.format("%s texts did not generate an exception for field '%s' on Sent EMT Flow",maliciousFieldsNotWorking,maliciousTestField));
    }

    /**
     * Step: EMT : send EMT and Set Payment ID
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : Send EMT and Set Payment ID")
    public static Response bosSendEMTAndSetPaymentID() throws Exception {
        Logger.logStep("BOS - EMT : Send EMT and Set Payment ID");
        Response response = sendEMT(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.sendEMT), response);
        setSendEMTResponse(response);
        setPaymentId();
        return response;
    }

    /**
     * Step: EMT : send EMT
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : Send EMT Auto Deposit")
    public static Response bosSendEMTAutoDeposit() throws Exception {
        Logger.logStep("BOS - EMT : Send Auto Deposit EMT");
        Response response = sendEMT(getBodyAutoDeposit(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.sendEMT), response);
        setSendEMTResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set sendEMT Response globally so it can be used later
     *
     * @param response - response whenever the sendEMT API call is being made
     * @throws Exception
     */
    public static void setSendEMTResponse(Response response) {
        sendEMTResponse.set(response);
    }

    /**
     * Get sendEMT Response globally so it can be used later
     *
     * @return response whenever the sendEMT API call is being made
     * @throws Exception
     */
    public static Response getSendEMTResponse() {
        return sendEMTResponse.get();
    }

    /**
     * Get Confirmation Number
     *
     * @return confirmation Number for sent EMT
     * @throws Exception
     */
    public static String getConfirmationNumber() throws Exception {
        return getSendEMTResponse().jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.sendEMT), BodyRs, Key.confirmationNumber));
    }

    /**
     * Get Payment Id
     *
     * @return Payment Id returned from CHS API
     * @throws Exception
     */
    public static String getPaymentId() {
        return paymentId.get();
    }

    /**
     * Set Payment Id - Using CHS API (Money Transfer)
     *
     * @return confirmation Number for sent EMT
     * @throws Exception
     */
    public static void setPaymentId() throws Exception {
        String confirmationNumber = getConfirmationNumber();
        Assert.assertFalse(confirmationNumber.isBlank(),String.format("'%s' Confirmation Number cannot be Blank",confirmationNumber));
        String generatedPaymentId = CHS_MoneyTransfer.getPaymentIdForConfirmationNumber(confirmationNumber);
        Assert.assertFalse(generatedPaymentId.isBlank(),String.format("'%s' Generated Payment ID cannot be Blank",generatedPaymentId));
        BOS_sendEMT.paymentId.set(generatedPaymentId);
    }
}

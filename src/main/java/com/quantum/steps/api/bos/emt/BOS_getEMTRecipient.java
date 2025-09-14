/**
 * Holds Methods for BOS API's - EMT- sendEMTReminder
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

public class BOS_getEMTRecipient extends BOS_Base {

    static ThreadLocal<Response> getEMTRecipientResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API getEMTRecipient
     *
     * @return response
     * @throws Exception
     */
    private static Response getEMTRecipient(JSONObject body) throws Exception {
        Logger.logAction("BOS - Get EMT Recipient");
        // URL getEMTRecipient
        String url = String.format("%s%s", URL_Base, API.getEMTRecipient);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.getEMTRecipient, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - getEMTRecipient
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                String recipientId = BOS_initSendEMT.bosGetRecipientId(0);
                BodyRq.put(Key.recipientId, recipientId);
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
     * Step: EMT : Get EMT Recipient
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : Get EMT Recipient")
    public static Response bosGetEMTRecipient() throws Exception {
        Logger.logStep("BOS - EMT : Get EMT Recipient");
        Response response = getEMTRecipient(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.GetEMTRecipient), response);
        setGetEMTRecipientResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set getEMTRecipient Response globally so it can be used later
     *
     * @param response getEMTRecipient response
     * @throws Exception
     */
    public static void setGetEMTRecipientResponse(Response response) {
        getEMTRecipientResponse.set(response);
    }

    /**
     * Get EMTRecipient Response globally so it can be used later
     *
     * @return original getEMTRecipient response
     * @throws Exception
     */
    public static Response getEMTRecipientResponse() {
        return getEMTRecipientResponse.get();
    }

    /**
     * Get Map of Recipient and Auto Deposit ID
     *
     * @return Map of Recipient and Auto Deposit ID
     * @throws Exception
     */
    public static Map getAutoDepositRecipient() throws Exception {
        Map<String, String> recipientAutoDepositMap = new HashMap<>();
        Response initSendEMTResponse = BOS_initSendEMT.getInitSendEMTResponse();
        List<Map> payeeList = initSendEMTResponse.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.InitSendEMT), BodyRs, Key.payeeList));
        for (Map payee : payeeList) {
            JSONObject BodyRq = new JSONObject();
            String recipientId = (String) payee.get(Key.recipientId);
            BodyRq.put(Key.recipientId, recipientId);
            Response response = getEMTRecipient(BodyRq);
            assertBOSCallSuccess(getResponseNode(Node.GetEMTRecipient), response);
            boolean autoDepositRecipient = response.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.GetEMTRecipient), BodyRs, Key.autoDepositRecipient));
            if (autoDepositRecipient) {
                String recipientAutoDepositId = response.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.GetEMTRecipient), BodyRs, Key.recipientAutoDepositId));
                String recipientEmail = response.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.GetEMTRecipient), BodyRs, Key.recipientEmail));
                String recipientName = response.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.GetEMTRecipient), BodyRs, Key.recipientName));
                String recipientAutoDepositRegisterLegalName = response.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.GetEMTRecipient), BodyRs, Key.recipientAutoDepositRegisterLegalName));
                recipientAutoDepositMap.put(Key.recipientAutoDepositId, recipientAutoDepositId);
                recipientAutoDepositMap.put(Key.recipientId, recipientId);
                recipientAutoDepositMap.put(Key.recipientEmail, recipientEmail);
                recipientAutoDepositMap.put(Key.recipientName, recipientName);
                recipientAutoDepositMap.put(Key.recipientAutoDepositRegisterLegalName, recipientAutoDepositRegisterLegalName);
                break;
            } else {
                Logger.logComment(String.format("'%s' recipient not enabled for auto Deposit will try another", recipientId));
            }
        }
        return recipientAutoDepositMap;
    }


    /**
     * Get Map of Recipient and Auto Deposit ID
     *
     * @return Map of Recipient and Auto Deposit ID
     * @throws Exception
     */
    public static Map getAutoDepositRecipient(String recipientName, String recipientEmail) throws Exception {
        Map<String, String> recipientAutoDepositMap = new HashMap<>();
        Response initSendEMTResponse = BOS_initSendEMT.getInitSendEMTResponse();
        List<Map> payeeList = initSendEMTResponse.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.InitSendEMT), BodyRs, Key.payeeList));
        for (Map payee : payeeList) {
            if (payee.get(Key.recipientEmail).equals(recipientEmail) && payee.get(Key.recipientName).equals(recipientName)) {
                JSONObject BodyRq = new JSONObject();
                String recipientId = (String) payee.get(Key.recipientId);
                BodyRq.put(Key.recipientId, recipientId);
                Response response = getEMTRecipient(BodyRq);
                assertBOSCallSuccess(getResponseNode(Node.GetEMTRecipient), response);
                String recipientAutoDepositId = response.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.GetEMTRecipient), BodyRs, Key.recipientAutoDepositId));
                String recipientAutoDepositRegisterLegalName = response.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.GetEMTRecipient), BodyRs, Key.recipientAutoDepositRegisterLegalName));
                recipientAutoDepositMap.put(Key.recipientAutoDepositId, recipientAutoDepositId);
                recipientAutoDepositMap.put(Key.recipientId, recipientId);
                recipientAutoDepositMap.put(Key.recipientEmail, recipientEmail);
                recipientAutoDepositMap.put(Key.recipientName, recipientName);
                recipientAutoDepositMap.put(Key.recipientAutoDepositRegisterLegalName, recipientAutoDepositRegisterLegalName);
                break;
            }
        }
        return recipientAutoDepositMap;
    }

}

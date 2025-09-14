/**
 * Holds Methods for BOS API's - EMT- getEMTMoneyRequestHistory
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
import org.testng.Assert;

import java.util.List;
import java.util.Map;

public class BOS_getEMTMoneyRequestHistory extends BOS_Base {

    static ThreadLocal<Response> getEMTMoneyRequestHistoryResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API getEMTMoneyRequestHistory
     *
     * @return response
     * @throws Exception
     */
    private static Response getEMTMoneyRequestHistory(JSONObject body) throws Exception {
        Logger.logAction("BOS - Get EMT Money Request History");
        // URL getEMTMoneyRequestHistory
        String url = String.format("%s%s", URL_Base, API.getEMTMoneyRequestHistory);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.getEMTMoneyRequestHistory, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - getEMTMoneyRequestHistory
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
            case UNKNOWN:
                break;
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
     * Step: EMT : Get EMT Money Request History
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : Get EMT Money Request History")
    public static Response bosGetEMTMoneyRequestHistory() throws Exception {
        Logger.logStep("BOS - EMT : Get EMT Money Request History");
        Response response = getEMTMoneyRequestHistory(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.getEMTMoneyRequestHistory), response);
        setEMTMoneyRequestHistoryResponse(response);
        return response;
    }

    /**
     * Step: EMT : Verify status on Money Request History
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : Verify status on Money Request History")
    public static void bosVerifyStatusOnMoneyRequestHistory() throws Exception {
        Logger.logStep("BOS - EMT : Get Money Request History - and Verify Type and Status");
        String confirmationNumber = BOS_sendEMTMoneyRequest.getConfirmationNumber();
        Logger.logComment("Confirmation Number: " + confirmationNumber);
        Map moneyTransferMap = getEMTMoneyRequestMapForConfirmationNumber(confirmationNumber);
        Logger.logComment(moneyTransferMap.toString());
        String status = (String) moneyTransferMap.get(Key.status);
        boolean expectedStatus = false;
        if (status.equalsIgnoreCase("COMPLETED") ||
                status.equalsIgnoreCase("PENDING DEPOSIT") ||
                status.equalsIgnoreCase("DEPOSITED"))
            expectedStatus = true;
        Assert.assertTrue(expectedStatus, String.format("'%s' status is not as expected 'COMPLETED'/'PENDING DEPOSIT'", status));
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set EMTMoneyRequestHistory Response globally so it can be used later
     *
     * @param response original response whenever the getEMTMoneyRequestHistory API call is being made
     * @throws Exception
     */
    public static void setEMTMoneyRequestHistoryResponse(Response response) {
        getEMTMoneyRequestHistoryResponse.set(response);
    }

    /**
     * Get getEMTMoneyRequestHistory Response globally so it can be used later
     *
     * @return original response whenever the getEMTMoneyRequestHistory API call is being made
     * @throws Exception
     */
    public static Response getEMTMoneyRequestHistoryResponse() {
        return getEMTMoneyRequestHistoryResponse.get();
    }

    /**
     * Get Transfer Reference ID for a confirmation Number
     *
     * @param confirmationNumber - Confirmation number from sendEMT
     * @return transferReferenceId
     * @throws Exception
     */
    public static String getTransferReferenceId(String confirmationNumber) throws Exception {
        Response transferHistory = getEMTMoneyRequestHistoryResponse();
        List<Map> emtMoneyRequestList = transferHistory.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.getEMTMoneyRequestHistory), BodyRs, Key.emtMoneyRequestList));
        for (Map emtMoneyRequest : emtMoneyRequestList) {
            if (emtMoneyRequest.get(Key.confirmationNumber).equals(confirmationNumber))
                return (String) emtMoneyRequest.get(Key.transferReferenceId);
        }
        return null;
    }

    /**
     * Get MoneyRequest for a confirmation Number
     *
     * @param confirmationNumber - NodeName
     * @return transferReferenceId
     * @throws Exception
     */
    public static Map getEMTMoneyRequestMapForConfirmationNumber(String confirmationNumber) throws Exception {
        Response response = getEMTMoneyRequestHistory(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.getEMTMoneyRequestHistory), response);
        List<Map> emtMoneyRequestLst = response.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.getEMTMoneyRequestHistory), BodyRs, Key.emtMoneyRequestList));
        for (Map emtPayment : emtMoneyRequestLst) {
            if (emtPayment.get(Key.confirmationNumber).equals(confirmationNumber))
                return emtPayment;
        }
        return null;
    }

}

/**
 * Holds Methods for BOS API's - EMT- getEMTTransactionHistoryV03
 * Created by Vivek Gupta on 2021-09-09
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

import java.io.File;
import java.util.List;
import java.util.Map;

public class BOS_getEMTTransactionHistoryV03 extends BOS_Base {

    static ThreadLocal<Response> getEMTTransactionHistoryV03Response = new ThreadLocal<>();
    private static final String getEMTTransactionHistory = getSchemaPathWithFileName("emtTransferHistoryV03.json");

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API get getEMTTransactionHistoryV03
     *
     * @return response
     * @throws Exception
     */
    private static Response emtTransactionHistoryV03(JSONObject body) throws Exception {
        Logger.logAction("BOS - Get EMT Transaction History V03");
        // URL getEMTTransactionHistoryV03
        String url = String.format("%s%s", URL_Base, API.getEMTTransactionHistoryV03);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.getEMTTransactionHistory, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - getEMTTransactionHistoryV03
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
     * Step: EMT : Get EMT Transaction History V03
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : Get EMT Transaction History V03")
    public static Response bosGetEMTTransactionHistoryV03() throws Exception {
        Logger.logStep("BOS - EMT : Get EMT Transaction History V03");
        Response response = emtTransactionHistoryV03(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.getEMTTransactionHistory), response);
        setGetEMTTransactionHistoryV03Response(response);
        // validate schema
        File responseSchema = new File(getEMTTransactionHistory);
        assertStrictJSONSchema(response, responseSchema, getEMTTransactionHistory);
        return response;
    }

    /**
     * Step: EMT : Get EMT Transaction History V03 - Unknown Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : Get EMT Transaction History V03 - Unknown Error")
    public static Response bosGetEMTTransactionHistoryV03UnknownError() throws Exception {
        Logger.logStep("BOS - EMT : Get EMT Transaction History V03 - - Unknown Error");
        // Initiate getEMTTransactionHistoryV03 Request with No Body
        Response response = emtTransactionHistoryV03(getBody(ResponseType.UNKNOWN));
        assertBOSCall(getResponseNode(Node.unKnown), response, Error);
        // validate schema
        File responseSchema = new File(bosErrorUnknown);
        assertStrictJSONSchema(response, responseSchema, bosErrorUnknown);
        return response;
    }

    /**
     * Step: EMT : Verify Deposited Transfer Status on Transfer History
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : Verify Deposited Status on Transaction History")
    public static void bosVerifyEMTDepositedStatusOnTransferHistory() throws Exception {
        Logger.logStep("BOS - EMT : Get EMT Transaction History V03 - and Verify Type and Status");
        String confirmationNumber = BOS_sendEMT.getConfirmationNumber();
        Logger.logComment("Confirmation Number : " + confirmationNumber);
        Map emtPaymentMap = getEMTPaymentMapForConfirmationNumber(confirmationNumber);
        String status = (String) emtPaymentMap.get(Key.status);
        String transactionStatus = (String) emtPaymentMap.get(Key.transactionStatus);
        String type = (String) emtPaymentMap.get(Key.type);
        Assert.assertTrue(status.equalsIgnoreCase("DEPOSITED"), String.format("'%s' status is not as expected 'DEPOSITED'", status));
        Assert.assertTrue(transactionStatus.equalsIgnoreCase("DEPOSITED"), String.format("'%s' Transaction status is not as expected 'DEPOSITED'", transactionStatus));
        Assert.assertTrue(type.equalsIgnoreCase("Regular"), String.format("'%s' type not as expected 'REGULAR'", type));
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set EMT Transaction History V03 Response globally so it can be used later
     *
     * @param response original response whenever the getEMTTransactionHistoryV03 API call is being made
     * @throws Exception
     */
    public static void setGetEMTTransactionHistoryV03Response(Response response) {
        getEMTTransactionHistoryV03Response.set(response);
    }

    /**
     * Get EMT Transaction History V03 Response globally so it can be used later
     *
     * @return original response whenever the getEMTTransactionHistoryV03 API call is being made
     * @throws Exception
     */
    public static Response getEMTTransactionHistoryV03Response() {
        return getEMTTransactionHistoryV03Response.get();
    }

    /**
     * Get Transfer Reference ID for a confirmation Number
     *
     * @param confirmationNumber - Confirmation number from sendEMT
     * @return transferReferenceId
     * @throws Exception
     */
    public static String getTransferReferenceId(String confirmationNumber) throws Exception {
        Response transferHistory = getEMTTransactionHistoryV03Response();
        List<Map> emtPaymentLst = transferHistory.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.getEMTTransactionHistory), BodyRs, Key.emtPayment));
        for (Map emtPayment : emtPaymentLst) {
            if (emtPayment.get(Key.confirmationNumber).equals(confirmationNumber))
                return (String) emtPayment.get(Key.transferReferenceId);
        }
        return null;
    }

    /**
     * Get Sent Transfer Reference ID for a confirmation Number
     *
     * @param confirmationNumber - Confirmation number from sendEMT
     * @return transferReferenceId
     * @throws Exception
     */
    public static String getSentTransferReferenceId(String confirmationNumber) throws Exception {
        Response transferHistory = getEMTTransactionHistoryV03Response();
        List<Map> emtPaymentLst = transferHistory.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.getEMTTransactionHistory), BodyRs, Key.emtPayment));
        for (Map emtPayment : emtPaymentLst) {
            if (emtPayment.get(Key.confirmationNumber).equals(confirmationNumber) && emtPayment.get(Key.status).equals("SENT"))
                return (String) emtPayment.get(Key.transferReferenceId);
        }
        return null;
    }

    /**
     * Get EMT Payment Map for a confirmation Number
     *
     * @param confirmationNumber - NodeName
     * @return transferReferenceId
     * @throws Exception
     */
    public static Map getEMTPaymentMapForConfirmationNumber(String confirmationNumber) throws Exception {
        Response response = emtTransactionHistoryV03(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.getEMTTransactionHistory), response);
        List<Map> emtPaymentLst = response.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.getEMTTransactionHistory), BodyRs, Key.emtPayment));
        for (Map emtPayment : emtPaymentLst) {
            if (emtPayment.get(Key.confirmationNumber).equals(confirmationNumber))
                return emtPayment;
        }
        return null;
    }

    /**
     * Get list of EMT Transaction History (each payment is a Map)
     *
     * @return list of EMT Transaction (each EMT Transaction is a Map)
     * @throws Exception
     */
    public static List<Map> getListOfEMTTransaction() throws Exception {
        List<Map> listOfEMTTransactionHistory = getEMTTransactionHistoryV03Response().jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.getEMTTransactionHistory), BodyRs, Key.emtPayment));
        return listOfEMTTransactionHistory;
    }

}

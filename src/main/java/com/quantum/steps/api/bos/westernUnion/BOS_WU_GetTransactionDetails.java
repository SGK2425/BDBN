package com.quantum.steps.api.bos.westernUnion;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.ui.westernUnion.transferHistory.WUTransferHistoryBase;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

import java.util.Map;

public class BOS_WU_GetTransactionDetails extends BOS_Base {

    static ThreadLocal<Response> getTransactionDetailsResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API get transaction details
     *
     * @return response
     * @throws Exception
     */
    private static Response getTransactionDetails(JSONObject BodyRq) throws Exception {
        Logger.logAction("BOS - WU Get Transaction Details");
        // URL getTransactionHistory
        String url = String.format("%s%s", URL_Base, API.getTransactionDetails);
        Logger.logComment(url);

        // Request Header
        JSONObject HdrRq = getHdrRq();

        // Request Body
        RequestSpecification request = requestBuilder(Node.getTransactionDetails, HdrRq, BodyRq);

        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - GetTransactionDetails
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                BodyRq.put(Key.hubRefId, BOS_GetTransactionHistory.getHubReferenceID(WUTransferHistoryBase.tempConfirmationNum));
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
     * Step: Western Union Money Transfer : Get Transaction Details
     * ********* NOTE: This needs to be called the first time prior to initiating any western union money transfer history details*********
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Western Union Money Transfer : Get Transaction Details")
    public static Response bosWUGetTransactionDetails() throws Exception {
        Logger.logStep("BOS - Western Union Money Transfer :  Get Transaction Details");
        Response response = getTransactionDetails(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.getTransactionDetails), response);
        setGetTransactionDetailsResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Get Transaction Details Response globally so it can be used later
     *
     * @param response original init response whenever the getTransactionDetails API call is being made
     * @throws Exception
     */
    public static void setGetTransactionDetailsResponse(Response response) throws Exception {
        getTransactionDetailsResponse.set(response);
    }

    /**
     * Get Transaction Details Response globally so it can be used later
     *
     * @return original init response whenever the getTransactionDetails API call is being made
     * @throws Exception
     */
    public static Response getGetTransactionDetailsResponse() throws Exception {
        return getTransactionDetailsResponse.get();
    }

    /**
     * Get Transaction Details
     * @return transaction details as a Map
     * @throws Exception
     */
    public static Map<String,String> getTransactionDetails() throws Exception {
        Map<String,String> transactionDetails  = getGetTransactionDetailsResponse().jsonPath().get(String.format("%s.%s", getResponseNode(Node.getTransactionDetails), BodyRs));
        return transactionDetails;
    }

    /**
     * Get the Status Code for the transaction
     *
     * @return statusCode
     * @throws Exception
     */
    public static String getStatusCode() throws Exception {
        String statusCode  = getGetTransactionDetailsResponse().jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.getTransactionDetails), BodyRs, Key.statusCode));
        return statusCode;
    }
}
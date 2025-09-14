package com.quantum.steps.api.bos.westernUnion;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

import java.util.List;
import java.util.Map;

public class BOS_GetTransactionHistory extends BOS_Base {

    static ThreadLocal<Response> getTransactionHistoryResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API get transaction history
     *
     * @return response
     * @throws Exception
     */
    private static Response getTransactionHistory(JSONObject BodyRq) throws Exception {
        Logger.logAction("BOS - WU Get Transaction History");
        // URL getTransactionHistory
        String url = String.format("%s%s", URL_Base, API.getTransactionHistory);
        Logger.logComment(url);

        // Request Header
        JSONObject HdrRq = getHdrRq();

        // Request Body
        RequestSpecification request = requestBuilder(Node.getWUTransactionHistory, HdrRq, BodyRq);

        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - GetTransactionHistory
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
     * Step: Western Union Money Transfer : Get Transaction History
     * ********* NOTE: This needs to be called the first time prior to initiating any western union money transfer history *********
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Western Union Money Transfer : Get Transaction History")
    public static Response bosWUGetTransactionHistory() throws Exception {
        Logger.logStep("BOS - Western Union Money Transfer :  Get Transaction History");
        Response response = getTransactionHistory(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.getWUTransactionHistory), response);
        setGetTransactionHistoryResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Get Transaction History Response globally so it can be used later
     *
     * @param response original init response whenever the getTransactionHistory API call is being made
     * @throws Exception
     */
    public static void setGetTransactionHistoryResponse(Response response) throws Exception {
        getTransactionHistoryResponse.set(response);
    }

    /**
     * Get Transaction History  Response globally so it can be used later
     *
     * @return original init response whenever the getTransactionHistory API call is being made
     * @throws Exception
     */
    public static Response getGetTransactionHistoryResponse() throws Exception {
        return getTransactionHistoryResponse.get();
    }

    /**
     * Get list of WU Transaction History (each payment is a Map)
     *
     * @return list of WU Transaction (each WU Transaction is a Map)
     * @throws Exception
     */
    public static List<Map> getListOfWUTransaction() throws Exception {
        List<Map> listOfWUTransactionHistory = getGetTransactionHistoryResponse().jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.getWUTransactionHistory), BodyRs, Key.wuTransactions));
        return listOfWUTransactionHistory;
    }

    /**
     * Get the Reference Id to be used later
     * @param wuConfirmationNumber
     * @return hub reference id for each transaction to access the Transaction details
     * @throws Exception
     */
    public static String getHubReferenceID(String wuConfirmationNumber) throws Exception {
        String hubReferenceId = null;
        List<Map> listOfWUTransactionHistory = getGetTransactionHistoryResponse().jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.getWUTransactionHistory), BodyRs, Key.wuTransactions));
        for (Map transaction : listOfWUTransactionHistory) {
            String confirmationNum = (String) transaction.get(Key.confirmationNumber);
            if(confirmationNum.equals(wuConfirmationNumber)){
                hubReferenceId = (String) transaction.get(Key.hubReferenceId);
            }
        }
        return hubReferenceId;
    }
}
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

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class BOS_WU_InitCancelMoneyTransfer extends BOS_Base {

    static ThreadLocal<Response> getInitCancelMoneyTransferResponse = new ThreadLocal<>();
    static ThreadLocal<List<Map>> accountsList = ThreadLocal.withInitial(ArrayList::new);

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API init Cancel Money Transfer
     *
     * @return response
     * @throws Exception
     */
    private static Response getInitCancelMoneyTransfer(JSONObject BodyRq) throws Exception {
        Logger.logAction("BOS - WU Init Cancel Money Transfer");
        // URL getTransactionHistory
        String url = String.format("%s%s", URL_Base, API.initCancelMoneyTransfer);
        Logger.logComment(url);

        // Request Header
        JSONObject HdrRq = getHdrRq();

        // Request Body
        RequestSpecification request = requestBuilder(Node.initCancelMoneyTransfer, HdrRq, BodyRq);

        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - initCancelMoneyTransfer
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                BodyRq.put(Key.hubRefId, BOS_GetTransactionHistory.getHubReferenceID(WUTransferHistoryBase.wuConfirmationNumber));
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
     * Step: Western Union Money Transfer : initCancelMoneyTransfer
     * ********* NOTE: This needs to be called the first time prior to cancelling any western union money transfer *********
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Western Union Money Transfer : Init Cancel Money Transfer")
    public static Response bosWUInitCancelMoneyTransfer() throws Exception {
        Logger.logStep("BOS - Western Union Money Transfer :  Get Transaction History");
        Response response = getInitCancelMoneyTransfer(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.initCancelMoneyTransfer), response);
        setInitCancelMoneyTransferResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Init CancelMoney Transfer Response globally so it can be used later
     *
     * @param response original init response whenever the initCancelMoneyTransferResponse API call is being made
     * @throws Exception
     */
    public static void setInitCancelMoneyTransferResponse(Response response) throws Exception {
        getInitCancelMoneyTransferResponse.set(response);
    }

    /**
     *  Init CancelMoney Transfer   Response globally so it can be used later
     *
     * @return original init response whenever the initCancelMoneyTransferResponse API call is being made
     * @throws Exception
     */
    public static Response getInitCancelMoneyTransferResponse() throws Exception {
        return getInitCancelMoneyTransferResponse.get();
    }

    /**
     * Set the list of eligible accounts
     * @param acctListMap
     * @throws Exception
     */
    public static void setAccountList(List<Map> acctListMap) throws Exception {
        accountsList.set(acctListMap);
    }

    /**
     * Get the list of eligible accounts
     *
     * @return
     * @throws Exception
     */
    public static List<Map> getAccountList() throws Exception {
        return accountsList.get();
    }

    /**
     * Get transaction details to be cancelled from the API
     *
     * @return
     * @throws Exception
     */
    public static  Map<String,String> getCancelTransactionDetails() throws Exception {
        Map<String,String> transactionDetails  = getInitCancelMoneyTransferResponse().jsonPath().get(String.format("%s.%s", getResponseNode(Node.initCancelMoneyTransfer), BodyRs));
        return transactionDetails;
    }

    /**
     * Get List of Account Name to be displayed in Cancel Money Transfer form dropdown
     * @return List of account Name eligible to be displayed in the dropdown
     * @throws Exception
     */
    public static List<String> getAccountNamesFromCancelAPI() throws Exception {
        // Get list of accounts from the initCancelMoneyTransfer
        List<Map> accountsList = getInitCancelMoneyTransferResponse().jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.initCancelMoneyTransfer), BodyRs, Key.accountsToIR));
        setAccountList(accountsList);
        List<String> accountsToBeDisplayed = new ArrayList<>();
        for (Map account : accountsList) {
            String accountName = ((String)account.get(Key.name));
            accountsToBeDisplayed.add(accountName);
        }
        // Check if no accounts available.
        if (accountsToBeDisplayed.size() == 0) {
            String warningMsg = String.format("No Accounts found in Response '%s'", getResponseNode(Node.initCancelMoneyTransfer));
            Logger.logWarning(warningMsg);
        }
        return accountsToBeDisplayed;
    }
}
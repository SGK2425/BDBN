package com.quantum.steps.api.bos.manageCards.cancelEmployeeCard;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class BOS_InitCancelEmployeeCreditCard extends BOS_Base {

    static ThreadLocal<Response> initCancelEmployeeCreditCardResponse = new ThreadLocal<>();
    static ThreadLocal<List<Map>> accountsList = ThreadLocal.withInitial(ArrayList::new);

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API init Cancel Employee Credit Card
     *
     * @return response
     * @throws Exception
     */
    private static Response initCancelEmployeeCreditCard (JSONObject BodyRq) throws Exception {
        Logger.logAction("BOS - Init Cancel Employee Credit Card");
        // URL init Cancel Employee Credit Card
        String url = String.format("%s%s", URL_Base, BOS_Base.API.initCancelEmployeeCreditCard);
        Logger.logComment(url);

        // Request Header
        JSONObject HdrRq = getHdrRq();

        // Request Body
        RequestSpecification request = requestBuilder(Node.initCancelEmployeeCreditCard, HdrRq, BodyRq);

        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - initCancelEmployeeCreditCard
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
     * Step: Cancel Employee Credit card : InitCancelEmployeeCreditCard
     * ********* NOTE: This needs to be called the first time prior to making any Cancel Employee CreditCard call *********
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Cancel Employee card : Init Cancel Employee Credit Card")
    public static Response bosInitCancelEmployeeCreditCard() throws Exception {
        Logger.logStep("BOS - Cancel Employee card : Init Cancel Employee Credit Card");
        Response response = initCancelEmployeeCreditCard(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.initCancelEmployeeCreditCard), response);
        setInitCancelEmployeeCardResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Init Cancel Employee Credit card Response globally so it can be used later
     *
     * @param response original init response whenever the initCancelEmployeeCreditCard API call is being made
     * @throws Exception
     */
    public static void setInitCancelEmployeeCardResponse(Response response) throws Exception {
        initCancelEmployeeCreditCardResponse.set(response);
    }

    /**
     * Get Init Cancel Employee Credit card Response globally so it can be used later
     *
     * @return original init response whenever the init initCancelEmployeeCreditCard API call is being made
     * @throws Exception
     */
    public static Response getInitCancelEmployeeCardResponse() throws Exception {
        return initCancelEmployeeCreditCardResponse.get();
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
     * Get List of Account Name to be displayed in Cancel Employee Card dropdown
     * @return List of account Name eligible to be displayed in the dropdown
     * @throws Exception
     */
    public static List<String> getAccountNamesFromAPI() throws Exception {
        // Get list of accounts from the initCancelEmployeeCreditCard
        List<Map> accountsList = getInitCancelEmployeeCardResponse().jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.initCancelEmployeeCreditCard), BodyRs, "accounts"));
        setAccountList(accountsList);
        List<String> accountsToBeDisplayed = new ArrayList<>();
        for (Map account : accountsList) {
            String accountName = ((String)account.get(Key.accountName));
            accountsToBeDisplayed.add(accountName);
        }
        // Check if no accounts available.
        if (accountsToBeDisplayed.size() == 0) {
            String warningMsg = String.format("No Accounts found in Response '%s'", getResponseNode(Node.initCancelEmployeeCreditCard));
            Logger.logWarning(warningMsg);
        }
        return accountsToBeDisplayed;
    }
}

package com.quantum.steps.api.bos.manageCards.manageCashAdvance;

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

public class BOS_InitCashAdvanceCreditCard extends BOS_Base {


    static ThreadLocal<Response> initCashAdvanceCreditCardResponse = new ThreadLocal<>();
    static ThreadLocal<List<Map>> accountsList = ThreadLocal.withInitial(ArrayList::new);

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API init Cash Advance Creditcard
     *
     * @return response
     * @throws Exception
     */
    private static Response initCashAdvanceCreditCard (JSONObject BodyRq) throws Exception {
        Logger.logAction("BOS - Init Cash Advance Credit Card");
        // URL init Cash Advance Credit Card
        String url = String.format("%s%s", URL_Base, API.initCashAdvanceCreditCard);
        Logger.logComment(url);

        // Request Header
        JSONObject HdrRq = getHdrRq();

        // Request Body
        RequestSpecification request = requestBuilder(Node.initCashAdvanceCreditCard, HdrRq, BodyRq);

        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - initCashAdvanceCreditCard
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
     * Step: Manage Cash Advance Preferences : InitCashAdvanceCreditCard
     * ********* NOTE: This needs to be called the first time prior to making any Cash Advance creditcard call *********
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Manage Cash Advance Preference : Init Cash Advance Credit Card")
    public static Response bosInitCashAdvanceCreditCard() throws Exception {
        Logger.logStep("BOS - Manage Cash Advance Preference : Init Cash Advance Credit Card");
        Response response = initCashAdvanceCreditCard(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.initCashAdvanceCreditCard), response);
        setInitCashAdvanceCreditCardResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Init Cash Advance Credit card Response globally so it can be used later
     *
     * @param response original init response whenever the initCashAdvanceCreditCard API call is being made
     * @throws Exception
     */
    public static void setInitCashAdvanceCreditCardResponse(Response response) throws Exception {
        initCashAdvanceCreditCardResponse.set(response);
    }

    /**
     * Get Init Cash Advance Credit card Response globally so it can be used later
     *
     * @return original init response whenever the init initCashAdvanceCreditCard API call is being made
     * @throws Exception
     */
    public static Response getInitCashAdvanceCreditCardResponse() throws Exception {
        return initCashAdvanceCreditCardResponse.get();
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
     * Get List of Account Name to be displayed in Cash Advance Credit Card dropdown
     * @return List of account Name eligible to be displayed in the dropdown
     * @throws Exception
     */
    public static List<String> getAccountNamesFromAPI() throws Exception {
        // Get list of accounts from the initCashAdvanceCreditCard
        List<Map> accountsList = getInitCashAdvanceCreditCardResponse().jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.initCashAdvanceCreditCard), BodyRs, "accounts"));
        setAccountList(accountsList);
        List<String> accountsToBeDisplayed = new ArrayList<>();
        for (Map account : accountsList) {
            String accountName = ((String)account.get("label"));
            accountsToBeDisplayed.add(accountName);
        }
        // Check if no accounts available.
        if (accountsToBeDisplayed.size() == 0) {
            String warningMsg = String.format("No Accounts found in Response '%s'", getResponseNode(Node.initCashAdvanceCreditCard));
            Logger.logWarning(warningMsg);
        }
        return accountsToBeDisplayed;
    }
}
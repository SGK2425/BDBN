/**
 * Holds Methods for BOS API's - Bill Payments- Init Pay Bill
 * Created by Vivek Gupta on 2021-04-28
 */
package com.quantum.steps.api.bos.billPayment;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.signIn.BOS_Authentication;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class BOS_InitPayBill extends BOS_Base {

    static ThreadLocal<Response> initPayBillResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API init bill Payment
     *
     * @return response
     * @throws Exception
     */
    private static Response initPayBill(JSONObject body) throws Exception {
        Logger.logAction("BOS - Init Bill Payment");
        // URL init Bill Payment
        String url = String.format("%s%s", URL_Base, API.initPayBill);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.initBillPay, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - Init Bill Pay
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
     * Step: Bill Payment : Init Bill Payment
     * ********* NOTE: This needs to be called the first time prior to making any Bill Payments call *********
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Bill Payment : Init Pay Bill")
    public static Response bosInitPayBill() throws Exception {
        Logger.logStep("BOS - Bill Payment : Init Pay Bill");
        Response response = initPayBill(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.initBillPay), response);
        setInitPayBillResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Init Pay Bill Response globally so it can be used later
     *
     * @param response original init response whenever the Init Pay Bill API call is being made
     * @throws Exception
     */
    public static void setInitPayBillResponse(Response response) {
        initPayBillResponse.set(response);
    }

    /**
     * Get Init Pay Bill Response globally so it can be used later
     *
     * @return original init response whenever the Init Pay Bill API call is being made
     * @throws Exception
     */
    public static Response getInitPayBillResponse() {
        return initPayBillResponse.get();
    }

    /**
     * Get List of Accounts (Map) based on From or To, CADS or USD, BANK_ACCOUNT
     *
     * @param fromAccount fromList or toList
     * @param currency    CAD or USD
     * @param accountType BANK_ACCOUNT
     * @return List of Accounts (Map) based on From or To, CAD or USD, BANK_ACCOUNT
     * @throws Exception
     */
    public static List<Map> getAccountsWithCondition(String fromAccount, String currency, String accountType) throws Exception {
        // Asserting values of conditions are valid
        Assert.assertTrue((currency.equals(CAD) || currency.equals(USD)), String.format("Currency NOT correct: %s", currency));
        Assert.assertTrue((fromAccount.equals(Key.fromAccountList)), String.format("Key From Account List NOT correct: %s", fromAccount));
        List<Map> desiredAccounts = new ArrayList<>();
        boolean accountFound = false;
        String warningMsg = String.format("No Accounts found for condition '%s', '%s', '%s' in Response '%s'", fromAccount, accountType, currency, BOS_InitPayBill.getInitPayBillResponse().body().prettyPrint());
        for (int j = 0; j< AutomationData.RE_TRY_3; j++) {
            // Get list of accounts based on 'from' the initPayBillResponse
            List<Map> accountsList = getInitPayBillResponse().jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.initBillPay), BodyRs, fromAccount));
            // Get desired accounts based on condition
            for (Map account : accountsList) {
                if ((account.get(Key.currency).equals(currency)) && (account.get(Key.accountType).equals(accountType))) {
                    desiredAccounts.add(account);
                }
            }
            // Check if any accounts available for conditions and log warning & Retry if no accounts found
            if (desiredAccounts.size() == 0) {
                warningMsg = String.format("No Accounts found for condition '%s', '%s', '%s' in Response '%s'", fromAccount, accountType, currency, BOS_InitPayBill.getInitPayBillResponse().body().prettyPrint());
                Logger.logWarning(warningMsg);
                Logger.logWarning(String.format("Will Retry for '%s' time",j));
                BOS_Authentication.bosVerifyCredentialsAndAuthenticate();
                bosInitPayBill();
            }  else {
                accountFound = true;
                break;
            }
        }
        Assert.assertTrue(accountFound,warningMsg);
        return desiredAccounts;
    }

    /**
     * Get Map based on From or To And Index
     *
     * @param fromAccount fromList or toList
     * @param accountFromIndex
     * @return Map based on From or To
     * @throws Exception
     */
    public static Map getAccountsWithIndex(String fromAccount, int accountFromIndex) throws Exception {
        // Get list of accounts based on 'from' the initPayBillResponse
        List<Map> accountsList = getInitPayBillResponse().jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.initBillPay), BodyRs, fromAccount));
        return accountsList.get(accountFromIndex);
    }

    /**
     * Get Transaction Token
     *
     * @return Transaction Token
     * @throws Exception
     */
    public static String getTransactionToken() throws Exception {
        String transactionToken = getInitPayBillResponse().jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.initBillPay), BodyRs, Key.transactionToken));
        // Check if transactionToken is not Null
        Assert.assertTrue(transactionToken.length() > 0, String.format("Transaction Token not available : '%s'", transactionToken));
        return transactionToken;
    }
}

/**
 * Holds Methods for BOS API's - Account Transfers within BMO - Init Transfer
 * Created by roland.castelino on 2021-03-018
 */
package com.quantum.steps.api.bos.accountTransfers;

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

public class BOS_InitTransfer extends BOS_Base {

    static ThreadLocal<Response> initTransferResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API init transfer
     *
     * @return response
     * @throws Exception
     */
    private static Response initTransfer(JSONObject BodyRq) throws Exception {
        Logger.logAction("BOS - Init Transfer");
        // URL init transfer
        String url = String.format("%s%s", URL_Base, BOS_Base.API.initTransfer);
        Logger.logComment(url);

        // Request Header
        JSONObject HdrRq = getHdrRq();

        // Request Body
        RequestSpecification request = requestBuilder(Node.initTransfer, HdrRq, BodyRq);

        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                return BodyRq;
            case ERROR400:
                break;
            case ERROR401:
                break;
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
     * Step: Account Transfers : Init Transfer
     * ********* NOTE: This needs to be called the first time prior to making any account transfers call *********
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Account Transfers : Init Transfer")
    public static Response bosInitTransfer() throws Exception {
        Logger.logStep("BOS - Account Transfers : Init Transfer");
        Response response = initTransfer(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.initTransfer), response);
        setInitTransferResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Init Transfer Response globally so it can be used later
     *
     * @param response original init response whenever the init transfer API call is being made
     * @throws Exception
     */
    public static void setInitTransferResponse(Response response) throws Exception {
        initTransferResponse.set(response);
    }

    /**
     * Get Init Transfer Response globally so it can be used later
     *
     * @return original init response whenever the init transfer API call is being made
     * @throws Exception
     */
    public static Response getInitTransferResponse() throws Exception {
        return initTransferResponse.get();
    }

    /**
     * Get List of Accounts (Map) based on From or To, CADS or USD, CCX - Y & N
     *
     * @param fromOrTo fromList or toList
     * @param currency CAD or USD
     * @return List of Accounts (Map) based on From or To, CADS or USD, Combined --> CCX - Y & N
     * @throws Exception
     */
    public static List<Map> getAccountsWithCondition(String fromOrTo, String currency) throws Exception {
        List<Map> desiredAccounts = new ArrayList<>();
        // At the moment, we know these 3 account types can be acquired via account list --> BANK_ACCOUNT, CREDIT_CARD, BMO_HARRIS_ACCOUNT
        desiredAccounts.addAll(getAccountsWithCondition(fromOrTo, currency, "BANK_ACCOUNT", "Y"));
        desiredAccounts.addAll(getAccountsWithCondition(fromOrTo, currency, "CREDIT_CARD", "Y"));
        desiredAccounts.addAll(getAccountsWithCondition(fromOrTo, currency, "BMO_HARRIS_ACCOUNT", "Y"));
        desiredAccounts.addAll(getAccountsWithCondition(fromOrTo, currency, "BANK_ACCOUNT", "N"));
        desiredAccounts.addAll(getAccountsWithCondition(fromOrTo, currency, "CREDIT_CARD", "N"));
        desiredAccounts.addAll(getAccountsWithCondition(fromOrTo, currency, "BMO_HARRIS_ACCOUNT", "N"));
        return desiredAccounts;
    }

    /**
     * Get List of Accounts (Map) based on From or To, CADS or USD, BANK_ACCOUNT or CREDIT_CARD..., CCX - Y or N
     *
     * @param fromOrTo    fromList or toList
     * @param currency    CAD or USD
     * @param accountType BANK_ACCOUNT or CREDIT_CARD or ....
     * @param ccx         Y or N
     * @return List of Accounts (Map) based on From or To, CADS or USD, BANK_ACCOUNT or CREDIT_CARD..., CCX - Y or N
     * @throws Exception
     */
    public static List<Map> getAccountsWithCondition(String fromOrTo, String currency, String accountType, String ccx) throws Exception {

        // Asserting values of conditions are valid
        Assert.assertTrue((currency.equals(CAD) || currency.equals(USD)), String.format("Currency NOT correct: %s", currency));
        Assert.assertTrue((ccx.equals("Y") || ccx.equals("N")), String.format("CCX value NOT correct: %s", ccx));
        Assert.assertTrue((fromOrTo.equals(Key.fromList) || fromOrTo.equals(Key.toList)), String.format("Key From List or To List NOT correct: %s", ccx));

        // Get list of accounts based on 'fromOrTo' i.e fromList or toList from the initTransferResponse
        List<Map> accountsList = BOS_InitTransfer.getInitTransferResponse().jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.initTransfer), BodyRs, fromOrTo));

        // Get desired accounts based on condition
        List<Map> desiredAccounts = new ArrayList<>();
        for (Map account : accountsList) {
            if ((account.get(Key.currency).equals(currency)) && (account.get(Key.accountType).equals(accountType)) && account.get(Key.ccx).equals(ccx)) {
                desiredAccounts.add(account);
            }
        }
        // Check if any accounts available for conditions and log warning if no accounts found
        if (desiredAccounts.size() == 0) {
            String warningMsg = String.format("No Accounts found for condition '%s', '%s', '%s', '%s' in Response '%s'", fromOrTo, accountType, currency, ccx, getResponseNode(Node.initTransfer));
            Logger.logWarning(warningMsg);
        }
        return desiredAccounts;
    }


    /**
     * Get List of Accounts (Map) based on From or To, CADS or USD, BANK_ACCOUNT or CREDIT_CARD
     *
     * @param fromOrTo    fromList or toList
     * @param currency    CAD or USD
     * @param accountType BANK_ACCOUNT or CREDIT_CARD or ....
     * @return List of Accounts (Map) based on From or To, CADS or USD, BANK_ACCOUNT or CREDIT_CARD
     * @throws Exception
     */
    public static List<Map> getAccountsWithCondition(String fromOrTo, String currency, String accountType) throws Exception {
        // Asserting values of conditions are valid
        Assert.assertTrue((currency.equals(CAD) || currency.equals(USD)), String.format("Currency NOT correct: %s", currency));
        Assert.assertTrue((fromOrTo.equals(Key.fromList) || fromOrTo.equals(Key.toList)), String.format("Key From List or To List NOT correct: %s", fromOrTo));
        // Get list of accounts based on 'fromOrTo' i.e fromList or toList from the initTransferResponse
        List<Map> desiredAccounts = new ArrayList<>();
        boolean accountFound = false;
        String warningMsg = "";
        for (int j = 0; j < AutomationData.RE_TRY_3 ;j++) {
            List<Map> accountsList = BOS_InitTransfer.getInitTransferResponse().jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.initTransfer), BodyRs, fromOrTo));
            // Get desired accounts based on condition
            for (Map account : accountsList) {
                if ((account.get(Key.currency).equals(currency)) && (account.get(Key.accountType).equals(accountType))) {
                    desiredAccounts.add(account);
                }
            }

            // Check if any accounts available for conditions and log warning & Retry if no accounts found
            if (desiredAccounts.size() == 0) {
                warningMsg = String.format("No Accounts found for condition '%s', '%s', '%s' in Response '%s'", fromOrTo, accountType, currency, getResponseNode(Node.initTransfer));
                Logger.logWarning(warningMsg);
                Logger.logWarning(String.format("Will Retry for '%s' time", j));
                BOS_Authentication.bosVerifyCredentialsAndAuthenticate();
                bosInitTransfer();
            } else {
                accountFound = true;
                break;
            }
        }
        Assert.assertTrue(accountFound, warningMsg);
        return desiredAccounts;
    }



}

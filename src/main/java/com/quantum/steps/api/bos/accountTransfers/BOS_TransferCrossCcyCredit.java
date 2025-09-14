package com.quantum.steps.api.bos.accountTransfers;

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

public class BOS_TransferCrossCcyCredit extends BOS_Base {


    private static final String transferCrossCurrencyCreditAcct = getSchemaPath("accountTransfers", "transferCrossCcyCredit.json");
    private static final String transferCrossCurrencyCreditAcct400Error = getSchemaPath("accountTransfers", "error400TransferCrossCcyCredit.json");
    private static final String transferCrossCurrencyCreditAcct401Error = getSchemaPath("accountTransfers", "error401TransferCrossCcyCredit.json");
    private static final String transferCrossCurrencyCreditAcctUnknownError = getSchemaPath("accountTransfers", "errorUnknownTransferCrossCcyCredit.json");

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */
    /**
     * BOS API transfer CrossCurrency Credit Acct
     *
     * @return response
     * @throws Exception
     */
    private static Response transferCrossCurrencyCreditAcct(JSONObject BodyRq) throws Exception {
        Logger.logAction("BOS - Transfer Cross Currency Credit Account");

        // URL to transfer CrossCurrency Credit Acct
        String url = String.format("%s%s", URL_Base, API.transferCrossCurrencyCreditAcct);
        Logger.logComment(url);

        // Request Header
        JSONObject HdrRq = getHdrRq();

        // Request Body
        RequestSpecification request = requestBuilder(Node.transferCrossCurrencyCreditAcct, HdrRq, BodyRq);

        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        List<Map> accountsFrom;
        List<Map> accountsTo;
        switch (whatBodyType) {
            case SUCCESS:
                // Get Accounts for Cross Currency transfers
                accountsFrom = BOS_InitTransfer.getAccountsWithCondition(Key.fromList, USD, "BANK_ACCOUNT");
                accountsTo = BOS_InitTransfer.getAccountsWithCondition(Key.toList, CAD, "CREDIT_CARD");
                // Assert that accounts are available
                Assert.assertTrue(accountsFrom.size() > 0, "No Accounts available to Transfer From: USD BANK_ACCOUNT");
                Assert.assertTrue(accountsTo.size() > 0, "No Accounts available to Transfer To: CAD BANK_ACCOUNT");

                BodyRq.put(Key.accountFrom, accountsFrom.get(0).get(Key.index));
                BodyRq.put(Key.accountTo, accountsTo.get(0).get(Key.index));
                BodyRq.put(Key.amount, defaultAmount);
                BodyRq.put(Key.currency, CAD);
                return BodyRq;
            case ERROR400:
                return BodyRq;
            case ERROR401:
                // Get Accounts for Cross Currency transfers
                accountsFrom = BOS_InitTransfer.getAccountsWithCondition(Key.fromList, CAD, "BANK_ACCOUNT");
                accountsTo = BOS_InitTransfer.getAccountsWithCondition(Key.toList, USD, "BANK_ACCOUNT");

                // Assert that accounts are available
                Assert.assertTrue(accountsFrom.size() > 0, "No Accounts available to Transfer From: CAD BANK_ACCOUNT");
                Assert.assertTrue(accountsTo.size() > 0, "No Accounts available to Transfer To: USD BANK_ACCOUNT");

                BodyRq.put(Key.accountFrom, accountsFrom.get(0).get(Key.index));
                BodyRq.put(Key.accountTo, accountsTo.get(0).get(Key.index));
                BodyRq.put(Key.amount, defaultAmount);
                BodyRq.put(Key.currency, CAD);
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
     * Step: Account Transfers : Transfer Cross Currency Credit Acct - Success
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Account Transfers : Transfer Cross Currency Credit Acct")
    public static Response bosTransferCrossCurrencyCreditAcct() throws Exception {
        Logger.logStep("BOS - Account Transfers : Transfer Cross Currency Credit Acct");
        // Initiate transferCrossCurrencyCreditAcct Request
        Response response = transferCrossCurrencyCreditAcct(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.transferCrossCurrencyCreditAcct), response);
        // validate schema
        File responseSchema = new File(transferCrossCurrencyCreditAcct);
        assertStrictJSONSchema(response, responseSchema, transferCrossCurrencyCreditAcct);
        return response;
    }

    /**
     * Step: Account Transfers : Transfer Cross Currency Credit Acct - 400 Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Account Transfers : Transfer Cross Currency Credit Acct - 400 Error")
    public static Response bosTransferCrossCurrencyCreditAcct400Error() throws Exception {
        Logger.logStep("BOS - Account Transfers : Transfer Cross Currency Credit Acct - 400 Error");
        // Initiate transferCrossCurrencyCreditAcct Request
        Response response = transferCrossCurrencyCreditAcct(getBody(ResponseType.ERROR400));
        assertBOSCall(getResponseNode(Node.transferCrossCurrencyCreditAcct), response, Error);
        // validate schema
        File responseSchema = new File(transferCrossCurrencyCreditAcct400Error);
        assertStrictJSONSchema(response, responseSchema, transferCrossCurrencyCreditAcct400Error);
        return response;
    }

    /**
     * Step: Account Transfers : Transfer Cross Currency Credit Acct - 401 Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Account Transfers : Transfer Cross Currency Credit Acct - 401 Error")
    public static Response bosTransferCrossCurrencyCreditAcct401Error() throws Exception {
        Logger.logStep("BOS - Account Transfers : Transfer Cross Currency Credit Acct - 401 Error");
        // Initiate transferCrossCurrencyCreditAcct Request
        Response response = transferCrossCurrencyCreditAcct(getBody(ResponseType.ERROR401));
        assertBOSCall(getResponseNode(Node.transferCrossCurrencyCreditAcct), response, Error);
        // validate schema
        File responseSchema = new File(transferCrossCurrencyCreditAcct401Error);
        assertStrictJSONSchema(response, responseSchema, transferCrossCurrencyCreditAcct401Error);
        return response;
    }

    /**
     * Step: Account Transfers : Transfer Cross Currency Credit Acct - Unknown Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Account Transfers : Transfer Cross Currency Credit Acct - Unknown Error")
    public static Response bosTransferCrossCurrencyCreditAcctUnknownError() throws Exception {
        Logger.logStep("BOS - Account Transfers : Transfer Cross Currency Credit Acct - Unknown Error");
        // Initiate transferCrossCurrencyCreditAcct Request
        Response response = transferCrossCurrencyCreditAcct(getBody(ResponseType.UNKNOWN));
        assertBOSCall(getResponseNode(Node.unKnown), response, Error);
        // validate schema
        File responseSchema = new File(transferCrossCurrencyCreditAcctUnknownError);
        assertStrictJSONSchema(response, responseSchema, transferCrossCurrencyCreditAcctUnknownError);
        return response;
    }
}

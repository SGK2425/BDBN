/**
 * Holds Base Methods for BOS API's - Secure Forms
 * Created by michael.bujokas on 2021-03-31
 */
package com.quantum.steps.api.bos.accountDetailsForms;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

import java.io.File;

public class BOS_DownloadCCTransactions extends BOS_Base{


    private static final String downloadCreditCardTransactionsCopy =
            getSchemaPath("accountDetailsForms", "downloadCreditCardTransactionsCopy.json");
    private static final String unknownErrorDownloadCreditCardTransactionsCopy =
            getSchemaPath("accountDetailsForms", "errorUnknownDownloadCreditCardTransactionCopy.json");


    /**
     * BOS API - Download Credit Card Transactions
     *
     * @return response
     * @throws Exception
     */
    private Response downloadCreditCardTransactions(boolean doValidBody) throws Exception {
        // URL to increase limit
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.downloadCCDetails);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();
        reqBody = this.getBody(doValidBody);

        if (doValidBody) {
            request = requestBuilder(Node.downloadCCTransactions, reqHdr, reqBody);
        } else {
            request = requestBuilder(Node.downloadCCTransactions, reqHdr, null);
        }

        // Verify request
        response = sendRequest(request, Method.POST, url);
        return response;
    }

    private JSONObject getBody(boolean doValidBody) throws Exception {
        // Request Body
        Logger.logAction("BOS - Download Credit Card Transactions Check");
        Response response;
        RequestSpecification request = getRequestHeader();

        // URL to Verify Request Statement Copy check
        String url = String.format("%s%s", URL_Base, API.downloadCCDetails);
        Logger.logComment(url);

        // Set Cookies
        request.cookies(getCookies());

        // Request Header
        JSONObject HdrRq = getHdrRq();

        // Request Body
        JSONObject BodyRq = new JSONObject();

        if (doValidBody) {

            BodyRq.put(BOS_Base.Key.accountIndex, "0");
            BodyRq.put(BOS_Base.Key.statementDate, "all");
            BodyRq.put(BOS_Base.Key.appType, "101");
            JSONObject downloadCCDetailsRq = new JSONObject();
            downloadCCDetailsRq.put(BOS_Base.HdrRq, HdrRq);
            downloadCCDetailsRq.put(BOS_Base.BodyRq, BodyRq);

            // Complete Request Body
            JSONObject body = new JSONObject();
            body.put(getRequestNode(Node.downloadCCTransactions), downloadCCDetailsRq);
            request.body(body);

        } else {
            // just add invalid card number
            BodyRq.put(Key.cardNumber, "abcde");
        }

        return BodyRq;
    }

    /**
     * Step: Credit Card Details and History : Download Credit Card Transactions
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Credit Card Details and History: Download Credit Card Transactions")
    public Response bosDownloadCreditCardTransactions() throws Exception {
        Logger.logStep("BOS - Credit Card Details and History: Download Credit Card Transactions Check");
        Response response = downloadCreditCardTransactions(true);
        assertBOSCallSuccess(getResponseNode(Node.downloadCCTransactions), response);
        // validate schema
        File downloadCreditCardTransactionsSchema = new File(downloadCreditCardTransactionsCopy);
        assertStrictJSONSchema(response, downloadCreditCardTransactionsSchema, API.downloadCCDetails);
        return response;
    }

    /**
     * Step: Credit Card Details and History : Download Credit Card Transactions Unknown error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Credit Card Details and History: Download Credit Card Transactions Invalid Card")
    public Response bosDownloadCreditCardTransactionsUnknownError() throws Exception {
        Logger.logStep("BOS - Credit Card Details and History: Download Credit Card Transactions Unknown Error Check");
        Response response = downloadCreditCardTransactions(false);
        assertBOSCall(getResponseNode(Node.unKnown), response,"Error");
        // validate schema
        File verifyRequestStatementCopyErrorUnknownSchema = new File(unknownErrorDownloadCreditCardTransactionsCopy);
        assertStrictJSONSchema(response, verifyRequestStatementCopyErrorUnknownSchema, API.downloadCCDetails);
        return response;
    }
}
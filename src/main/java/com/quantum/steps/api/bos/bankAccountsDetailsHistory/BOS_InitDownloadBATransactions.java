package com.quantum.steps.api.bos.bankAccountsDetailsHistory;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

import java.io.File;
import java.util.ArrayList;

public class BOS_InitDownloadBATransactions extends BOS_Base {

    private static final String initDownloadTransactions = getSchemaPath("bankAccountsDetailsHistory", "initDownloadTransactions.json");
    private static final String error401initDownloadBATransactions = getSchemaPath("bankAccountsDetailsHistory", "error401initDownloadTransactions.json");
    private static final String error400initDownloadBATransactions = getSchemaPath("bankAccountsDetailsHistory", "error400initDownloadTransactions.json");
    private static final String errorUnknownInitDownloadBATransactions = getSchemaPath("bankAccountsDetailsHistory", "errorUnknownInitDownloadTransactions.json");


    /**
     * initDownloadTransactions call
     *
     * @param body - bodyType
     * @return
     * @throws Exception
     */
    private Response initDownloadBATransactions(JSONObject body) throws Exception {
        // URL to init download transactions
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.initDownloadBATransactions);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();
        reqBody = body;

        request = requestBuilder(Node.initDownloadBATransactions, reqHdr, reqBody);

        // Verify request
        response = sendRequest(request, Method.POST, url);
        response.getBody().prettyPeek();
        return response;
    }

    private JSONObject getBody(ResponseType whatBodyType) throws Exception {
        // Request Body
        JSONObject BodyRq = new JSONObject();

        String chequingAcct = getDataFromJson("actSummary", "Chequing");

        switch (whatBodyType) {
            case SUCCESS:
                // build main acct
                break;
            case ERROR400:
                // TODO - to have a scenario to generate 400 error
                BodyRq.put("account", chequingAcct);
                break;
            case ERROR401:
                break;
            case UNKNOWN:
                BodyRq = null;
                break;
            default:
                break;
        }
        return BodyRq;
    }

    /**
     * Step: Bank Account Secure Forms -  Init Download transaction
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Bank Accounts Details - Bank Accounts Details Init Download transactions$")
    public void bosBankAccountsBAInitDownloadTransactions() throws Exception {
        Logger.logStep("BOS - Bank Accounts Details - Bank Accounts Details Init Download transactions");
        JSONObject body = this.getBody(ResponseType.SUCCESS);
        Response response = initDownloadBATransactions(body);
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.initDownloadBATransactions), response);
        // validate schema
        File successSchema = new File(initDownloadTransactions);
        assertStrictJSONSchema(response, successSchema, API.initDownloadBATransactions);
    }

    /**
     * Step: Bank Accounts Details - Bank Accounts Details Init Download transaction Unknown Messag
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Bank Accounts Details - Bank Accounts Details Init Download transactions Unknown Message$")
    public void bosBankAccountsBAInitDownloadTransactionsUnknownMessage() throws Exception {
        Logger.logStep("BOS - Bank Accounts Details - Bank Accounts Details Init Download transactions Unknown Message");
        JSONObject body = this.getBody(ResponseType.UNKNOWN);
        Response response = initDownloadBATransactions(body);
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(errorUnknownInitDownloadBATransactions);
        assertStrictJSONSchema(response, errorUnknownSchema, API.initDownloadBATransactions);
    }

    /**
     * Step: Bank Accounts Details - Bank Accounts Details Init Download transaction "400" message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Bank Accounts Details - Bank Accounts Details Init Download transactions \"400\" message$")
    public void bosBankAccountsBAInitDownloadTransactions400Message() throws Exception {
        Logger.logStep("BOS - Bank Accounts Details - Bank Accounts Details Init Download transactions \"400\" message");
        JSONObject body = this.getBody(ResponseType.ERROR400);
        Response response = initDownloadBATransactions(body);
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.initDownloadBATransactions), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(error400initDownloadBATransactions);
        assertStrictJSONSchema(response, errorUnknownSchema, API.initDownloadBATransactions);
    }
}

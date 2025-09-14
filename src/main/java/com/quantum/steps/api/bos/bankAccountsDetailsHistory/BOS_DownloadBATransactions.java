package com.quantum.steps.api.bos.bankAccountsDetailsHistory;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class BOS_DownloadBATransactions extends BOS_Base{
    private static final String downloadTransactions = getSchemaPath("bankAccountsDetailsHistory", "downloadTransactions.json");
    private static final String error401downloadBATransactions = getSchemaPath("bankAccountsDetailsHistory", "error401downloadTransactions.json");
    private static final String error400downloadBATransactions = getSchemaPath("bankAccountsDetailsHistory", "error400downloadTransactions.json");
    private static final String errorUnknowndownloadBATransactions = getSchemaPath("bankAccountsDetailsHistory", "errorUnknowndownloadTransactions.json");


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
        String url = String.format("%s%s", URL_Base, BOS_Base.API.downloadBATransactions);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();
        reqBody = body;

        request = requestBuilder(BOS_Base.Node.downloadBATransactions, reqHdr, reqBody);

        // Verify request
        response = sendRequest(request, Method.POST, url);
        response.getBody().prettyPeek();
        return response;
    }

    private JSONObject getBody(BOS_Base.ResponseType whatBodyType) throws Exception {
        // Request Body
        JSONObject BodyRq = new JSONObject();

        String chequingAcct = getDataFromJson("actSummary", "Chequing");
        int actIndexes [] = new int []{0};
        String baToDate = AutomationData.getToDate();
        String endDate = baToDate.replaceAll("-","");
        LocalDate baToDateLocalDate = LocalDate.parse(baToDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        LocalDate baFrom14DaysLocalDate = baToDateLocalDate.minusDays(14);
        String startDate = baFrom14DaysLocalDate.toString();
        switch (whatBodyType) {
            case SUCCESS:
                BodyRq.put("accountIndex", actIndexes);
                BodyRq.put("startDate", startDate);
                BodyRq.put("endDate", endDate);
                BodyRq.put("appType", "csv");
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
     * Step: Bank Account  -  Download transaction
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Bank Accounts Details - Bank Accounts Details Download transactions$")
    public void bosBankAccountsBADownloadTransactions() throws Exception {
        Logger.logStep("BOS - Bank Accounts Details - Bank Accounts Details Download transactions");
        JSONObject body = this.getBody(BOS_Base.ResponseType.SUCCESS);
        Response response = initDownloadBATransactions(body);
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(BOS_Base.Node.downloadBATransactions), response);
        // validate schema
        File successSchema = new File(downloadTransactions);
        assertStrictJSONSchema(response, successSchema, BOS_Base.API.downloadBATransactions);
    }

    /**
     * Step: Bank Accounts Details - Bank Accounts Details  Download transaction Unknown Messag
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Bank Accounts Details - Bank Accounts Details Download transactions Unknown Message$")
    public void bosBankAccountsBADownloadTransactionsUnknownMessage() throws Exception {
        Logger.logStep("BOS - Bank Accounts Details - Bank Accounts Details Download transactions Unknown Message");
        JSONObject body = this.getBody(BOS_Base.ResponseType.UNKNOWN);
        Response response = initDownloadBATransactions(body);
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(BOS_Base.Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(errorUnknowndownloadBATransactions);
        assertStrictJSONSchema(response, errorUnknownSchema, BOS_Base.API.downloadBATransactions);
    }

    /**
     * Step: Bank Accounts Details - Bank Accounts Details  Download transaction "400" message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Bank Accounts Details - Bank Accounts Details Download transactions \"400\" message$")
    public void bosBankAccountsBADownloadTransactions400Message() throws Exception {
        Logger.logStep("BOS - Bank Accounts Details - Bank Accounts Details Init Download transactions \"400\" message");
        JSONObject body = this.getBody(BOS_Base.ResponseType.ERROR400);
        Response response = initDownloadBATransactions(body);
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(BOS_Base.Node.downloadBATransactions), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(error400downloadBATransactions);
        assertStrictJSONSchema(response, errorUnknownSchema, API.downloadBATransactions);
    }
}

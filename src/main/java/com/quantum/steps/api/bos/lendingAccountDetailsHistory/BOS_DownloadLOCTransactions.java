package com.quantum.steps.api.bos.lendingAccountDetailsHistory;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.accountSummary.BOS_GetMyAccountSummary;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

import java.io.File;

public class BOS_DownloadLOCTransactions extends BOS_Base {
    private static final String downloadLOCTransactions = getSchemaPathWithFileName("downloadLOCTransactions.json");
    private static final String downloadLOCTransactions401Error = getSchemaPathWithFileName("error401.json");
    private static final String downloadLOCTransactions400Error = getSchemaPathWithFileName("error400downloadLOCTransactions.json");


    /**
     * downloadLOCTransactions call
     *
     * @param body - JSONObject body
     * @return
     * @throws Exception
     */
    private Response downloadLOCTransactions(JSONObject body) throws Exception {
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.downloadLOCTransactions);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();
        reqBody = body;

        request = requestBuilder(Node.downloadLOCTransactions, reqHdr, reqBody);

        // Verify request
        response = sendRequest(request, Method.POST, url);
        response.getBody().prettyPeek();
        return response;
    }

    private JSONObject getBody(ResponseType whatBodyType) throws Exception {
        // Request Body
        JSONObject BodyRq = new JSONObject();
        String lendingCard = AutomationData.getPersonalLineOfCreditAccount();
        int index = BOS_GetMyAccountSummary.getAcctIndexForAccount(AutomationData.ACCT_CATEGORY.LOANANDMORTGAGES, formatAccount(AutomationData.ACCT_CATEGORY.LOANANDMORTGAGES, lendingCard));

        switch (whatBodyType) {
            case SUCCESS:
                BodyRq.put(Key.accountIndex, String.valueOf(index));
                BodyRq.put(Key.statementDate, "all");
                BodyRq.put(Key.appType, "csv");
                break;
            case ERROR400:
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
     * Lending Details And History - DownloadLOCTransactions
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Lending Details And History - DownloadLOCTransactions$")
    public void bosDownloadLOCTransactions() throws Exception {
        Logger.logStep("BOS - Lending Details And History - DownloadLOCTransactions");
        JSONObject body = this.getBody(ResponseType.SUCCESS);
        Response response = downloadLOCTransactions(body);
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.downloadLOCTransactions), response);
        // validate schema
        File responseSchema = new File(downloadLOCTransactions);
        assertStrictJSONSchema(response, responseSchema, API.downloadLOCTransactions);
    }

    /**
     * Lending Details And History - DownloadLOCTransactions Unknown Error Message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Lending Details And History - DownloadLOCTransactions Unknown message$")
    public void bosDownloadLOCTransactionsUnknownMessage() throws Exception {
        Logger.logStep("BOS - Lending Details And History - DownloadLOCTransactions Unknown Error");
        JSONObject body = this.getBody(ResponseType.UNKNOWN);
        Response response = downloadLOCTransactions(body);
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(bosErrorUnknown);
        assertStrictJSONSchema(response, errorUnknownSchema, API.downloadLOCTransactions);
    }
}


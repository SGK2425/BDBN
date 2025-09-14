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

public class BOS_GetBankAccountHolds extends BOS_Base  {
    private static final String BAHolds = getSchemaPath("bankAccountsDetailsHistory", "BAHolds.json");
    private static final String error401BAHolds = getSchemaPath("bankAccountsDetailsHistory", "error401BAHolds.json");
    private static final String error400BAHolds = getSchemaPath("bankAccountsDetailsHistory", "error400BAHolds.json");
    private static final String errorUnknownBAHolds = getSchemaPath("bankAccountsDetailsHistory", "errorUnknownBAHolds.json");


    /**
     * GetBankAccountHolds call
     *
     * @param body - bodyType
     * @return
     * @throws Exception
     */
    private Response getBankAccountHolds(JSONObject body) throws Exception {
        // URL to Get Account Holds
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.baHolds);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();
        reqBody = body;

        request = requestBuilder(Node.baHolds, reqHdr, reqBody);

        // Verify request
        response = sendRequest(request, Method.POST, url);
        response.getBody().prettyPeek();
        return response;
    }

    private JSONObject getBody(BOS_Base.ResponseType whatBodyType) throws Exception {
        // Request Body
        JSONObject BodyRq = new JSONObject();

        String actIndex = "4";
        switch (whatBodyType) {
            case SUCCESS:
                BodyRq.put("accountIndex", actIndex);
                break;
            case ERROR400:
                // TODO - to have a scenario to generate 400 error
                BodyRq.put("account", "badData");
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
     * Step: Bank Account  -  Bank Accounts Details Get Account Holds
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Bank Accounts Details - Bank Accounts Details Get Account Holds$")
    public void bosBankAccountsBAGetHolds() throws Exception {
        Logger.logStep("BOS - Bank Accounts Details - Bank Accounts Details Get Account Holds");
        JSONObject body = this.getBody(BOS_Base.ResponseType.SUCCESS);
        Response response = getBankAccountHolds(body);
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.baHolds), response);
        // validate schema
        File successSchema = new File(BAHolds);
        assertStrictJSONSchema(response, successSchema, API.baHolds);
    }

    /**
     * Step: Bank Accounts Details - Bank Accounts Details Get Account Holds Unknown Message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Bank Accounts Details - Bank Accounts Details Get Account Holds Unknown Message$")
    public void bosBankAccountsBAGetHoldsUnknownMessage() throws Exception {
        Logger.logStep("BOS - Bank Accounts Details - Bank Accounts Details Get Account Holds Unknown Message");
        JSONObject body = this.getBody(BOS_Base.ResponseType.UNKNOWN);
        Response response = getBankAccountHolds(body);
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(BOS_Base.Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(errorUnknownBAHolds);
        assertStrictJSONSchema(response, errorUnknownSchema, API.baHolds);
    }

    /**
     * Step: Bank Accounts Details - Bank Accounts Details Get Account Holds "400" message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Bank Accounts Details - Bank Accounts Details Get Account Holds \"400\" message$")
    public void bosBankAccountsBAGetHolds400Message() throws Exception {
        Logger.logStep("BOS - Bank Accounts Details - Bank Accounts Details Get Account Holds \"400\" message");
        JSONObject body = this.getBody(BOS_Base.ResponseType.ERROR400);
        Response response = getBankAccountHolds(body);
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.baHolds), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(error400BAHolds);
        assertStrictJSONSchema(response, errorUnknownSchema, API.baHolds);
    }
}

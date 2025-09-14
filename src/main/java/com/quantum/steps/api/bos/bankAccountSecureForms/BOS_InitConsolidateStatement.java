package com.quantum.steps.api.bos.bankAccountSecureForms;

import com.google.common.base.Joiner;
import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

import java.io.File;

public class BOS_InitConsolidateStatement extends BOS_Base {

    private static final String initConsolidatedStatement = getSchemaPath("bankAccountSecureForms", "initConsolidatedStatement.json");
    private static final String initConsolidatedStatement401Error = getSchemaPath("bankAccountSecureForms", "error401initConsolidatedStatement.json");
    private static final String initConsolidatedStatement400Error = getSchemaPath("bankAccountSecureForms", "error400initConsolidatedStatement.json");
    private static final String initConsolidatedStatementUnknownError = getSchemaPath("bankAccountSecureForms", "errorUnknownInitConsolidatedStatement.json");


    /**
     * initConsolidatedStatement call
     *
     * @param reqBody - request body json
     * @return
     * @throws Exception
     */
    private Response initConsolidatedStatement(JSONObject reqBody) throws Exception {
        // URL to increase limit
        String url = String.format("%s%s", URL_Base, API.initConsolidatedStatement);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();

        request = requestBuilder(Node.initConsolidateStatement, reqHdr, reqBody);

        // Verify request
        response = sendRequest(request, Method.POST, url);
        response.getBody().prettyPeek();
        return response;
    }

    private JSONObject getBody(ResponseType whatBodyType) throws Exception {
        // Request Body
        JSONObject BodyRq = new JSONObject();

        switch (whatBodyType) {
            case SUCCESS:
                break;
            case ERROR400:
                break;
            case ERROR401:
                break;
            case UNKNOWN:
                BodyRq.put("error", "expected");
                break;
            default:
                break;
        }
        return BodyRq;
    }

    /**
     * Step: Bank Account Secure Forms - Init Consolidate Statement
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Bank Secure Forms Init Consolidate Statement$")
    public void bosSecureFormsBankSecureFormsInitConsolidateStatement() throws Exception {
        Logger.logStep("BOS - Credit Card Secure Forms - Consolidate Statement");
        Response response = initConsolidatedStatement(getBody(ResponseType.SUCCESS));
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.initConsolidateStatement), response);
        // validate schema
        File successSchema = new File(initConsolidatedStatement);
        assertStrictJSONSchema(response, successSchema, API.initConsolidatedStatement);
    }

    /**
     * Step: Bank Account Secure Forms - Init Consolidate Statement Unknown Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Init Consolidate Statement Unknown message$")
    public void bosSecureFormsInitConsolidateStatementUnknownMessage() throws Exception {
        Logger.logStep("BOS - Credit Card Secure Forms - Init Consolidate Statement Unknown Error");
        Response response = initConsolidatedStatement(getBody(ResponseType.UNKNOWN));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(initConsolidatedStatementUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.initConsolidatedStatement);
    }
}

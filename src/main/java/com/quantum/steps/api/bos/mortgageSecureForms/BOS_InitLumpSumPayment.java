package com.quantum.steps.api.bos.mortgageSecureForms;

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

public class BOS_InitLumpSumPayment extends BOS_Base {
    private static final String initLumpSumPayment = getSchemaPathWithFileName("initLumpSumPayment.json");
    private static final String initLumpSumPayment401Error = getSchemaPathWithFileName("error401.json");
    private static final String initLumpSumPayment400Error = getSchemaPathWithFileName("error400initLumpSumPayment.json");
    private static final String initLumpSumPaymentUnknownError = getSchemaPathWithFileName("errorUnknown.json");


    /**
     * initLumpSumPayment call
     *
     * @param body - JSONObject body
     * @return
     * @throws Exception
     */
    private Response initLumpSumPayment(JSONObject body) throws Exception {
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.initLumpSumPayment);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();
        reqBody = body;

        request = requestBuilder(Node.initLumpSumPayment, reqHdr, reqBody);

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
                BodyRq = null;
                break;
            default:
                break;
        }
        return BodyRq;
    }

    /**
     * Secure Forms - Mortgage Secure Form  Init LumpSumPayment
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Secure Forms - Mortgage Secure Form Init LumpSumPayment$")
    public void bosMortgageSecureFormsInitLumpSumPayment() throws Exception {
        Logger.logStep("BOS - Secure Forms - Mortgage Secure Form  Init LumpSumPayment");
        JSONObject body = this.getBody(ResponseType.SUCCESS);
        Response response = initLumpSumPayment(body);
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.initLumpSumPayment), response);
        // validate schema
        File responseSchema = new File(initLumpSumPayment);
        assertStrictJSONSchema(response, responseSchema, API.initLumpSumPayment);
    }

    /**
     * Secure Forms - Mortgage Secure Form  Init LumpSumPayment Unknown Error Message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Mortgage Secure Form Init LumpSumPayment Unknown message$")
    public void bosMortgageSecureFormsInitLumpSumPaymentUnknownMessage() throws Exception {
        Logger.logStep("BOS - Secure Forms - Mortgage Secure Form Init LumpSumPayment Unknown Error");
        JSONObject body = this.getBody(ResponseType.UNKNOWN);
        Response response = initLumpSumPayment(body);
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(initLumpSumPaymentUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.initLumpSumPayment);
    }
}

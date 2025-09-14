package com.quantum.steps.api.bos.mortgageSecureForms;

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
import java.util.ArrayList;

public class BOS_LumpSumPayment extends BOS_Base {
    private static final String lumpSumPayment = getSchemaPathWithFileName("lumpSumPayment.json");
    private static final String lumpSumPayment401Error = getSchemaPathWithFileName("error401.json");
    private static final String lumpSumPayment400Error = getSchemaPathWithFileName("error400lumpSumPayment.json");
    private static final String lumpSumPaymentUnknownError = getSchemaPathWithFileName("errorUnknown.json");


    /**
     * lumpSumPayment call
     *
     * @param body - JSONObject body
     * @return
     * @throws Exception
     */
    private Response lumpSumPayment(JSONObject body) throws Exception {
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.lumpSumPayment);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();
        reqBody = body;

        request = requestBuilder(Node.lumpSumPayment, reqHdr, reqBody);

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
                BodyRq.put(Key.amount, "1000");
                BodyRq.put(Key.fromAccountIndex, 0);
                BodyRq.put(Key.mortgageAccountIndex, 15);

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


    private void mortgageSecureFormLumpSumPaymenttMalicious() throws Exception {
        JSONObject reqBody;
        String url = String.format("%s%s", URL_Base, API.lumpSumPayment);
        Logger.logComment("Malicious test for: " + url);
        reqBody = getBody(ResponseType.SUCCESS);
        // setup initial objects for recursive call
        setJsonToBeParsedForMalicious(reqBody);
        setMaliciousJsons(new ArrayList<>());
        maliciousCallRecursive("", "", reqBody, 0, Method.POST, Node.lumpSumPayment, url);
    }

    /**
     * Secure Forms - Mortgage Secure Form LumpSumPayment
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Secure Forms - Mortgage Secure Form LumpSumPayment$")
    public void bosMortgageSecureFormsLumpSumPayment() throws Exception {
        Logger.logStep("BOS - Secure Forms - Mortgage Secure Form LumpSumPayment");
        JSONObject body = this.getBody(ResponseType.SUCCESS);
        Response response = lumpSumPayment(body);
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.lumpSumPayment), response);
        // validate schema
        File responseSchema = new File(lumpSumPayment);
        assertStrictJSONSchema(response, responseSchema, API.lumpSumPayment);
    }

    /**
     * Secure Forms - Mortgage Secure Form LumpSumPayment Unknown Error Message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Mortgage Secure Form LumpSumPayment Unknown message$")
    public void bosMortgageSecureFormsLumpSumPaymentUnknownMessage() throws Exception {
        Logger.logStep("BOS - Secure Forms - Mortgage Secure Form LumpSumPayment Unknown Error");
        JSONObject body = this.getBody(ResponseType.UNKNOWN);
        Response response = lumpSumPayment(body);
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(lumpSumPaymentUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.lumpSumPayment);
    }

    /* * Step: Secure Forms : Mortgage Secure Form LumpSumPayment Malicious
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Secure Forms : Mortgage Secure Form LumpSumPayment Malicious")
    public void bosSecureFormsMortgageLumpSumPaymentMalicious() throws Exception {
        Logger.logStep("BOS - Secure Forms : Mortgage Secure Form LumpSumPayment Malicious");
        mortgageSecureFormLumpSumPaymenttMalicious();
    }
}

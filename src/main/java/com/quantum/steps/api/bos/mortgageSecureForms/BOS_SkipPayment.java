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
import java.util.ArrayList;

public class BOS_SkipPayment extends BOS_Base {
    private static final String skipPayment = getSchemaPathWithFileName("skipPayment.json");
    private static final String skipPayment401Error = getSchemaPathWithFileName("error401.json");
    private static final String skipPayment400Error = getSchemaPathWithFileName("error400skipPayment.json");
    private static final String skipPaymentUnknownError = getSchemaPathWithFileName("errorUnknown.json");


    /**
     * skipPayment call
     *
     * @param body - JSONObject body
     * @return
     * @throws Exception
     */
    private Response skipPayment(JSONObject body) throws Exception {
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.skipPayment);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();
        reqBody = body;

        request = requestBuilder(Node.skipPayment, reqHdr, reqBody);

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
                BodyRq.put(Key.skipPaymentDate, "06/07/2021");
                BodyRq.put(Key.mortgageIndex, 0);
                BodyRq.put(Key.noOfSkipPayments, "1 monthly payment");
                BodyRq.put(Key.reasonForRequest, "loss of job");
                BodyRq.put(Key.guarantorPassword, "Password1!");
                BodyRq.put(Key.coBorrowerPassword, "Password1!");
                BodyRq.put(Key.guarantorCardNumber, "5524890000070383");
                BodyRq.put(Key.coBorrowerCardNumber, "5524890000070383");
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

    private void mortgageSecureFormSkipPaymentMalicious() throws Exception {
        JSONObject reqBody;
        String url = String.format("%s%s", URL_Base, API.skipPayment);
        Logger.logComment("Malicious test for: " + url);
        reqBody = getBody(ResponseType.SUCCESS);
        // setup initial objects for recursive call
        setJsonToBeParsedForMalicious(reqBody);
        setMaliciousJsons(new ArrayList<>());
        maliciousCallRecursive("", "", reqBody, 0, Method.POST, Node.skipPayment, url);
    }

    /**
     * Secure Forms - Mortgage Secure Form Skip Payment
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Secure Forms - Mortgage Secure Form Skip Payment$")
    public void bosMortgageSecureFormsSkipPayment() throws Exception {
        Logger.logStep("BOS - Secure Forms - Mortgage Secure Form Skip Payment");
        JSONObject body = this.getBody(ResponseType.SUCCESS);
        Response response = skipPayment(body);
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.skipPayment), response);
        // validate schema
        File responseSchema = new File(skipPayment);
        assertStrictJSONSchema(response, responseSchema, API.skipPayment);
    }

    /**
     * Secure Forms - Mortgage Secure Form  Skip Payment Unknown Error Message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Mortgage Secure Form Skip Payment Unknown message$")
    public void bosMortgageSecureFormsSkipPaymentUnknownMessage() throws Exception {
        Logger.logStep("BOS - Secure Forms - Mortgage Secure Form Skip Payment Unknown Error");
        JSONObject body = this.getBody(ResponseType.UNKNOWN);
        Response response = skipPayment(body);
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(skipPaymentUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.skipPayment);
    }

    /* * Step: Secure Forms : Mortgage Secure Form Skip Payment Malicious
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Secure Forms : Mortgage Secure Form Skip Payment Malicious")
    public void bosMortgageSecureFormLumpSumPaymenttMalicious() throws Exception {
        Logger.logStep("BOS - Secure Forms : Mortgage Secure Form Skip Payment Malicious");
        mortgageSecureFormSkipPaymentMalicious();
    }
}

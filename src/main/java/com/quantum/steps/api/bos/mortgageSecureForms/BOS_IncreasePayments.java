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

public class BOS_IncreasePayments extends BOS_Base {
    private static final String increasePayments = getSchemaPathWithFileName("increasePayments.json");
    private static final String increasePayments401Error = getSchemaPathWithFileName("error401.json");
    private static final String increasePayments400Error = getSchemaPathWithFileName("error400increasePayments.json");
    private static final String increasePaymentsUnknownError = getSchemaPathWithFileName("errorUnknown.json");


    /**
     * increasePayments call
     *
     * @param body - JSONObject body
     * @return
     * @throws Exception
     */
    private Response increasePayments(JSONObject body) throws Exception {
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.increasePayments);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();
        reqBody = body;

        request = requestBuilder(Node.increasePayments, reqHdr, reqBody);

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
                BodyRq.put(Key.newAmount, "5000");
                BodyRq.put(Key.mortgageIndex, 0);
                BodyRq.put(Key.percentageIncrease, "20");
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

    private void mortgageSecureFormIncreasePaymentsMalicious() throws Exception {
        JSONObject reqBody;
        String url = String.format("%s%s", URL_Base, API.increasePayments);
        Logger.logComment("Malicious test for: " + url);
        reqBody = getBody(ResponseType.SUCCESS);
        // setup initial objects for recursive call
        setJsonToBeParsedForMalicious(reqBody);
        setMaliciousJsons(new ArrayList<>());
        maliciousCallRecursive("", "", reqBody, 0, Method.POST, Node.increasePayments, url);
    }

    /**
     * Secure Forms - Mortgage Secure Form Increase Payments
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Secure Forms - Mortgage Secure Form Increase Payments$")
    public void bosMortgageSecureFormsIncreasePayment() throws Exception {
        Logger.logStep("BOS - Secure Forms - Mortgage Secure Form Increase Payments");
        JSONObject body = this.getBody(ResponseType.SUCCESS);
        Response response = increasePayments(body);
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.increasePayments), response);
        // validate schema
        File responseSchema = new File(increasePayments);
        assertStrictJSONSchema(response, responseSchema, API.increasePayments);
    }

    /**
     * Secure Forms - Mortgage Secure Form Increase Payments Unknown Error Message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Mortgage Secure Form Increase Payments Unknown message$")
    public void bosMortgageSecureFormsIncreasePaymentsUnknownMessage() throws Exception {
        Logger.logStep("BOS - Secure Forms - Mortgage Secure Form Increase Payments Unknown Error");
        JSONObject body = this.getBody(ResponseType.UNKNOWN);
        Response response = increasePayments(body);
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(increasePaymentsUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.increasePayments);
    }

    /* * Step: Secure Forms : Mortgage Secure Form Increase Payments Malicious
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Secure Forms : Mortgage Secure Form Increase Payments Malicious")
    public void bosMortgageSecureFormIncreasePaymentsMalicious() throws Exception {
        Logger.logStep("BOS - Secure Forms : Mortgage Secure Form Increase Payments Malicious");
        mortgageSecureFormIncreasePaymentsMalicious();
    }
}

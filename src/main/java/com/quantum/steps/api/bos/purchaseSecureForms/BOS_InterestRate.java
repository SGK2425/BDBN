package com.quantum.steps.api.bos.purchaseSecureForms;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

import java.io.File;

public class BOS_InterestRate extends BOS_Base {
    private static final String interestRate = getSchemaPath("purchaseSecureForms", "interestRate.json");
    private static final String interestRate401Error = getSchemaPath("purchaseSecureForms", "error401interestRate.json");
    private static final String interestRate400Error = getSchemaPath("purchaseSecureForms", "error400interestRate.json");
    private static final String interestRateUnknownError = getSchemaPath("purchaseSecureForms", "errorUnknownInterestRate.json");


    /**
     * interest rate call
     *
     * @param reqBody - response type tobe generated
     * @return
     * @throws Exception
     */
    private Response interestRate(JSONObject reqBody) throws Exception {
        // URL to increase limit
        String url = String.format("%s%s", URL_Base, API.interestRate);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();

        request = requestBuilder(Node.interestRate, reqHdr, reqBody);

        // Verify Credential Request
        response = sendRequest(request, Method.POST, url);
        response.getBody().prettyPeek();
        return response;
    }

    private JSONObject getBody(ResponseType whatBodyType) throws Exception {
        // Request Body
        JSONObject BodyRq = new JSONObject();
        int[] ratesArray = new int[1];
        String[] product = new String[1];
        ratesArray[0] = 0;
        product[0] = "BMO Cashable RateRiser® GIC";

        String chqAcct = getDataFromJson("actSummary", "Chequing");

        switch (whatBodyType) {
            case SUCCESS:
                BodyRq.put(Key.product, "ricRRSP");
                BodyRq.put(Key.term, "18 months");
                BodyRq.put(Key.frequency, "Annual Payment to RRSP");
                BodyRq.put(Key.contribution, "1500.00");
                break;
            case ERROR400: // no product
                BodyRq.put(Key.term, "1 Year");
                BodyRq.put(Key.frequency, "Annual Compound");
                BodyRq.put(Key.contribution, "1500.00");
                BodyRq.put(Key.rates, ratesArray);
                BodyRq.put(Key.bonus, "0");
                break;
            case ERROR401:
                break;
            case UNKNOWN:
                BodyRq.put(Key.product, product);
                BodyRq.put(Key.term, "1 Year");
                BodyRq.put(Key.frequency, "Annual Compound");
                BodyRq.put(Key.contribution, "1500.00");
                break;
            default:
                break;
        }
        return BodyRq;
    }

    /**
     * Step: Credit Card Secure Forms - Purchase Secure Forms Interest Rate
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Purchase Secure Forms Interest Rate$")
    public void bosSecureFormsPurchaseSecureFormsInterestRate() throws Exception {
        Logger.logStep("BOS - Secure Forms - Purchase Secure Forms Interest Rate");
        Response response = interestRate(getBody(ResponseType.SUCCESS));
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.interestRate), response);
        // validate schema
        File responseSchema = new File(interestRate);
        assertStrictJSONSchema(response, responseSchema, interestRate);
    }

    /**
     * Step: Credit Card Secure Forms - Purchase Secure Forms Interest Rate Unknown Error Message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Purchase Secure Forms Interest Rate Unknown message$")
    public void bosSecureFormsPurchaseSecureFormsInterestRateUnknownMessage() throws Exception {
        Logger.logStep("BOS - Secure Forms - Purchase Secure Forms Interest Rate Unknown Error");
        Response response = interestRate(getBody(ResponseType.UNKNOWN));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(interestRateUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.interestRate);
    }

    /**
     * Step: Credit Card Secure Forms - Purchase Secure Forms Interest Rate 400 Error Message
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^BOS - Secure Forms - Purchase Secure Forms Interest Rate \"400\" message$")
    public void bosSecureFormsPurchaseSecureFormsInterestRateMessage() throws Throwable {
        Logger.logStep("BOS - Secure Forms - Purchase Secure Forms Interest Rate 400 Error");
        Response response = interestRate(getBody(ResponseType.ERROR400));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.interestRate), response, "Error");
        // validate schema
        File error400Schema = new File(interestRate400Error);
        assertStrictJSONSchema(response, error400Schema, API.interestRate);
    }
}

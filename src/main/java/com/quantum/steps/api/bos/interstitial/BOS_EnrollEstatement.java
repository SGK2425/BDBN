package com.quantum.steps.api.bos.interstitial;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.PendingException;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

import java.io.File;

public class BOS_EnrollEstatement extends BOS_Base {

    private static final String enrollEstatement = getSchemaPath("interstitial", "enrollEstatement.json");
    private static final String enrollEstatement401Error = getSchemaPath("interstitial", "error401enrollEstatement.json");
    private static final String enrollEstatement400Error = getSchemaPath("interstitial", "error400enrollEstatement.json");
    private static final String enrollEstatementUnknownError = getSchemaPath("interstitial", "errorUnknownEnrollEstatement.json");

    /**
     * @param reqBody - request json body
     * @return
     * @throws Exception
     */
    private Response enrollEstatementApi(JSONObject reqBody) throws Exception {
        // URL to increase limit
        String url = String.format("%s%s", URL_Base, API.enrollEstatement);
        Logger.logComment(url);
        Response response;

        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();

        request = requestBuilder(Node.enrollEstatement, reqHdr, reqBody);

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
                BodyRq.put(Key.magicId, getMagicId());
                BodyRq.put(Key.referenceNumber, AutomationData.randomDataGenerator("referenceNumber"));
                break;
            case ERROR400:
                // empty Bdy will force error message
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
     * Step: Credit Card Secure Forms - Interstitial Enroll Estatement
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Secure Forms - Interstitial Enroll Estatement$")
    public void bosSecureFormsInterstitialEnrollEstatement() throws Exception {
        Logger.logStep("BOS - Credit Card Secure Forms - Interstitial Enroll Estatement");
        Response response = enrollEstatementApi(getBody(ResponseType.SUCCESS));
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.enrollEstatement), response);
        // validate schema
        File successSchema = new File(enrollEstatement);
        assertStrictJSONSchema(response, successSchema, API.getOffer);
    }

    /**
     * Step: Credit Card Secure Forms - Interstitial Enroll Estatement Unknown
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Interstitial Enroll Estatement Unknown message$")
    public void bosSecureFormsInterstitialEnrollEstatementUnknownMessage() throws Exception {
        Logger.logStep("BOS - Credit Card Secure Forms - PreAuth BillPayment Unknown Error");
        Response response = enrollEstatementApi(getBody(ResponseType.UNKNOWN));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(enrollEstatementUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.enrollEstatement);
    }

    /**
     * Step: Credit Card Secure Forms - Interstitial Enroll Estatement 400 message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Interstitial Enroll Estatement \"400\" message$")
    public void bosSecureFormsInterstitialEnrollEstatementMessage() throws Throwable {
        Logger.logStep("BOS - Credit Card Secure Forms - PreAuth BillPayment 400 Error Message");
        Response response = enrollEstatementApi(getBody(ResponseType.ERROR400));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.enrollEstatement), response, "Error");
        // validate schema
        File error400Schema = new File(enrollEstatement400Error);
        assertStrictJSONSchema(response, error400Schema, API.enrollEstatement);
    }
}

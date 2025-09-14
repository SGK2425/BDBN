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

public class BOS_SubscribeEstatementAlert extends BOS_Base {
    private static final String subscribeEstatementAlert = getSchemaPath("interstitial", "subscribeEstatementAlert.json");
    private static final String subscribeEstatementAlert401Error = getSchemaPath("interstitial", "error401subscribeEstatementAlert.json");
    private static final String subscribeEstatementAlert400Error = getSchemaPath("interstitial", "error400subscribeEstatementAlert.json");
    private static final String subscribeEstatementAlertUnknownError = getSchemaPath("interstitial", "errorUnknownSubscribeEstatementAlert.json");

    /**
     * @param reqBody - request json body
     * @return
     * @throws Exception
     */
    private Response enrollEstatementApi(JSONObject reqBody) throws Exception {
        // URL to increase limit
        String url = String.format("%s%s", URL_Base, API.subscribeEstatementAlert);
        Logger.logComment(url);
        Response response;

        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();

        request = requestBuilder(Node.subscribeEstatementAlert, reqHdr, reqBody);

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
                BodyRq.put(Key.email, "john.doe@emailtest.io");
                break;
            case ERROR400:
                // empty Body will force error message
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
     * Step: Credit Card Secure Forms - Interstitial Subscribe Estatement Alert
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Secure Forms - Interstitial Subscribe Estatement Alert$")
    public void bosSecureFormsInterstitialSubscribeEstatementAlert() throws Exception {
        Logger.logStep("BOS - Interstitial Subscribe Estatement Alert");
        Response response = enrollEstatementApi(getBody(ResponseType.SUCCESS));
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.subscribeEstatementAlert), response);
        // validate schema
        File successSchema = new File(subscribeEstatementAlert);
        assertStrictJSONSchema(response, successSchema, API.subscribeEstatementAlert);
    }

    /**
     * Step: Credit Card Secure Forms - Interstitial Subscribe Estatement Alert Unknown Message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Interstitial Subscribe Estatement Alert Unknown message$")
    public void bosSecureFormsInterstitialSubscribeEstatementAlertUnknownMessage() throws Exception {
        Logger.logStep("BOS - Interstitial Subscribe Estatement Alert Unknown message Error");
        Response response = enrollEstatementApi(getBody(ResponseType.UNKNOWN));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(subscribeEstatementAlertUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.subscribeEstatementAlert);
    }

    /**
     * Step: Credit Card Secure Forms - Interstitial Subscribe Estatement Alert 400 Error Message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Interstitial Subscribe Estatement Alert \"400\" message$")
    public void bosSecureFormsInterstitialSubscribeEstatementAlertMessage() throws Exception {
        Logger.logStep("BOS - Interstitial Subscribe Estatement Alert 400 message Error");
        Response response = enrollEstatementApi(getBody(ResponseType.ERROR400));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.subscribeEstatementAlert), response, "Error");
        // validate schema
        File error400Schema = new File(subscribeEstatementAlert400Error);
        assertStrictJSONSchema(response, error400Schema, API.subscribeEstatementAlert);
    }
}

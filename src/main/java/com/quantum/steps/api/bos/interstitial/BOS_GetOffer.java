package com.quantum.steps.api.bos.interstitial;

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

public class BOS_GetOffer extends BOS_Base {


    private static final String getOffer = getSchemaPath("interstitial", "getOffer.json");
    private static final String getOffer401Error = getSchemaPath("interstitial", "error401getOffer.json");
    private static final String getOffer400Error = getSchemaPath("interstitial", "error400getOffer.json");
    private static final String getOfferUnknownError = getSchemaPath("interstitial", "errorUnknownGetOffer.json");

    /**
     * call to get offer
     *
     * @param reqBody - request json body
     * @return
     * @throws Exception
     */
    private Response getOfferApi(JSONObject reqBody ) throws Exception {
        // URL to increase limit

        String url = String.format("%s%s", URL_Base, API.getOffer);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();

        request = requestBuilder(Node.getOffer, reqHdr, reqBody);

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
     * Step: Credit Card Secure Forms - Interstitial GET Offer
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Secure Forms - Interstitial GET Offer$")
    public void bosSecureFormsInterstitialGETOffers() throws Exception {
        Logger.logStep("BOS - Credit Card Secure Forms - Interstitial GET Offer");
        Response response = getOfferApi(getBody(ResponseType.SUCCESS));

        // set magic Id
        String urlMagicId = response.jsonPath().getString(String.format("%s.%s.sourceUrl", getResponseNode(Node.getOffer), BodyRs));
        setMagicId(urlMagicId);

        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.getOffer), response);
        // validate schema
        File successSchema = new File(getOffer);
        assertStrictJSONSchema(response, successSchema, API.getOffer);
    }

    /**
     * Step: Credit Card Secure Forms - Interstitial GET Offer unknown message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Interstitial GET Offer Unknown message$")
    public void bosSecureFormsInterstitialGETOfferUnknownMessage() throws Exception {
        Logger.logStep("BOS - Credit Card Secure Forms - PreAuth BillPayment Unknown Error");
        Response response = getOfferApi(getBody(ResponseType.UNKNOWN));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(getOfferUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.getOffer);
    }
}

package com.quantum.steps.api.bos.zoneOffer;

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
import java.util.HashMap;

public class BOS_ZoneGetOffer extends BOS_Base {

    private static final String zoneGetOffer = getSchemaPath("zoneOffer", "zoneGetOffer.json");
    private static final String zoneGetOffer401Error = getSchemaPath("zoneOffer", "error401zoneGetOffer.json");
    private static final String zoneGetOffer400Error = getSchemaPath("zoneOffer", "error400zoneGetOffer.json");
    private static final String zoneGetOfferUnknownError = getSchemaPath("zoneOffer", "errorUnknownZoneGetOffer.json");


    /**
     * call to get offer
     *
     * @param whatBodyType - response type tobe generated
     * @return
     * @throws Exception
     */
    private Response zoneGetOfferApi(ResponseType whatBodyType) throws Exception {
        // URL to increase limit
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.zoneGetOffer);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();
        reqBody = this.getBody(whatBodyType);

        request = requestBuilder(Node.zoneGetOffer, reqHdr, reqBody);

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
     * Step: Zone offer -  GET Offer
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Zone LME Offer - GET Offer$")
    public void bosZoneOfferGETOffer() throws Exception {
        Logger.logStep("BOS - Credit Card Secure Forms - Interstitial GET Offer");
        Response response = zoneGetOfferApi(ResponseType.SUCCESS);

        // set magic Id
        setZone(response, "edbOfferInfo");

        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.zoneGetOffer), response);
        // validate schema
        File successSchema = new File(zoneGetOffer);
        assertStrictJSONSchema(response, successSchema, API.zoneGetOffer);
    }

    /**
     * Step: Zone offer -  GET Offer unknown error
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^BOS - Zone LME Offer - GET Offer Unknown message$")
    public void bosZoneOfferGETOfferUnknownMessage() throws Exception {
        Logger.logStep("BOS - Credit Card Secure Forms - PreAuth BillPayment Unknown Error");
        Response response = zoneGetOfferApi(ResponseType.UNKNOWN);
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(zoneGetOfferUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.zoneGetOffer);
    }

}

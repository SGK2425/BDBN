package com.quantum.steps.api.bos.zoneOffer;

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

public class BOS_ZoneOfferOutcome extends BOS_Base {
    private static final String zoneOfferOutcome = getSchemaPath("zoneOffer", "zoneOfferOutcome.json");
    private static final String zoneOfferOutcome401Error = getSchemaPath("zoneOffer", "error401zoneOfferOutcome.json");
    private static final String zoneOfferOutcome400Error = getSchemaPath("zoneOffer", "error400zoneOfferOutcome.json");
    private static final String zoneOfferOutcomeUnknownError = getSchemaPath("zoneOffer", "errorUnknownZoneOfferOutcome.json");


    /**
     * call to get offer
     * <p>
     * LogReject --> Decline
     * LogFollowUp --> Defer
     * LogFulfilledSales -- Accept
     * <p>
     * In getBody we will call just LogFollowUp to not loose offers in the card
     *
     * @param whatBodyType - response type tobe generated
     * @return
     * @throws Exception
     */
    private Response zoneOfferOutcomeApi(ResponseType whatBodyType) throws Exception {
        // URL to increase limit
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.zoneOfferOutcome);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();
        reqBody = this.getBody(whatBodyType);

        request = requestBuilder(Node.zoneOfferOutcome, reqHdr, reqBody);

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
                BodyRq.put("zone", getZone());
                BodyRq.put("status", "LogFollowUp");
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
     * Step: Zone Offer Outcome
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Zone LME Offer - Zone GET Offer Outcome$")
    public void bosZoneGETOfferOutcome() throws Exception {
        Logger.logStep("BOS - Zone LME Offer - Zone GET Offer Outcome");
        Response response = zoneOfferOutcomeApi(ResponseType.SUCCESS);
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.zoneOfferOutcome), response);
        // validate schema
        File successSchema = new File(zoneOfferOutcome);
//        assertStrictJSONSchema(response, successSchema, API.zoneOfferOutcome);
    }

    /**
     * Step: Zone Offer Outcome Unknown message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Zone LME Offer - Zone GET Offer Outcome Unknown message$")
    public void bosZoneLMEOfferZoneGETOfferOutcomeUnknownMessage() throws Exception {
        Logger.logStep("BOS - Zone LME Offer - Zone Log Contact Unknown Error message");
        Response response = zoneOfferOutcomeApi(ResponseType.UNKNOWN);
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(zoneOfferOutcomeUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.zoneOfferOutcome);
    }
}

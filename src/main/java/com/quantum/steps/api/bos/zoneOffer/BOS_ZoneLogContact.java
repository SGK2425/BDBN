package com.quantum.steps.api.bos.zoneOffer;

import com.qmetry.qaf.automation.step.QAFTestStep;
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

public class BOS_ZoneLogContact extends BOS_Base {

    private static final String zoneLogContact = getSchemaPath("zoneOffer", "zoneLogContact.json");
    private static final String zoneLogContact401Error = getSchemaPath("zoneOffer", "error401zoneLogContact.json");
    private static final String zoneLogContact400Error = getSchemaPath("zoneOffer", "error400zoneLogContact.json");
    private static final String zoneLogContactUnknownError = getSchemaPath("zoneOffer", "errorUnknownZoneLogContact.json");


    /**
     * call to get offer
     *
     * @param whatBodyType - response type tobe generated
     * @return
     * @throws Exception
     */
    private Response zoneLogContactApi(ResponseType whatBodyType) throws Exception {
        // URL to increase limit
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.zoneLogContact);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();
        reqBody = this.getBody(whatBodyType);

        request = requestBuilder(Node.zoneLogContact, reqHdr, reqBody);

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
                BodyRq.put("error", "400");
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
     * Step: Zone offer -  Zone Log Contact
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Zone LME Offer - Zone Log Contact$")
    public void bosZoneLMEOfferZoneLogContact() throws Exception {
        Logger.logStep("BOS - Zone LME Offer - Zone Log Contact");
        Response response = zoneLogContactApi(ResponseType.SUCCESS);

        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.zoneLogContact), response);
        // validate schema
        File successSchema = new File(zoneLogContact);
        //assertStrictJSONSchema(response, successSchema, API.zoneGetOffer);
    }

    /**
     * Step: Zone offer -  Zone Log Contact unknown error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Zone LME Offer - Zone Log Contact Unknown Error message$")
    public void bosZoneLMEOfferZoneLogContactUnknownErrorMessage() throws Exception {
        Logger.logStep("BOS - Zone LME Offer - Zone Log Contact Unknown Error message");
        Response response = zoneLogContactApi(ResponseType.UNKNOWN);
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(zoneLogContactUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.zoneLogContact);
    }

}

package com.quantum.steps.api.bos.profileReview;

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


public class BOS_SendCustomerEvent extends BOS_Base {

    private static String sendCustomerEvent = getSchemaPathWithFileName("sendCustomerEvent.json");
    private static final String profileRefreshDeferral = "profileRefreshDeferral";

    /**
     * call to Send Customer Event (remind me later related) - Both cards
     *
     * @param body - generated body
     * @return
     * @throws Exception
     */
    private Response getSendCustomerEvent(JSONObject body) throws Exception {
        // URL to profile
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.sendCustomerEvent);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();

        request = requestBuilder(Node.sendCustomerEvent, reqHdr, body);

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
                BodyRq.put(Key.eventID,profileRefreshDeferral);
                break;
            case ERROR400:
                break;
            case ERROR401:
                break;
            case UNKNOWN:
                // force error
                BodyRq = null;
                break;
            default:
                break;

        }
        return BodyRq;
    }

    /**
     * Step: Send Customer Event (remind me later related) - Both cards Success message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Send Customer Event - Success message$")
    public void bosSendCustomerEvent() throws Exception {
        Logger.logStep("BOS - Send Customer Event - Success message");
        Response response = getSendCustomerEvent(getBody(ResponseType.SUCCESS));
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.sendCustomerEvent), response);
        // validate schema
        File responseSchema = new File(sendCustomerEvent);
        assertStrictJSONSchema(response, responseSchema, API.sendCustomerEvent);
    }


    /**
     * Step: Send Customer Event (remind me later related) - Both cards Unknown Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Send Customer Event - Unknown message$")
    public void bosSendCustomerEventUnknownMessage() throws Exception {
        Logger.logStep("BOS - Send Customer Event - Unknown message");
        Response response = getSendCustomerEvent(getBody(ResponseType.UNKNOWN));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(bosErrorUnknown);
        assertStrictJSONSchema(response, errorUnknownSchema, API.sendCustomerEvent);
    }

}

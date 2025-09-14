package com.quantum.steps.api.bos.profileReview;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

import java.io.File;


public class BOS_InitOSFICreditCardProfileInfo extends BOS_Base {

    private static String initOSFICreditCardProfileInfo = getSchemaPathWithFileName("initOSFICreditCardProfileInfo.json");

    /**
     * Initialize OSFI Credit Card Profile Info
     *
     * @param body - generated body
     * @return
     * @throws Exception
     */
    private Response getInitOSFICreditCardProfileInfo(JSONObject body) throws Exception {
        // URL to profile
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.initOSFICreditCardProfileInfo);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();

        request = requestBuilder(Node.initOSFICreditCardProfileInfo, reqHdr, body);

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
                // force error
                BodyRq = null;
                break;
            default:
                break;

        }
        return BodyRq;
    }

    /**
     * Step: Initialize OSFI Credit Card Profile Info
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Initialize OSFI Credit Card Profile Info - Success message$")
    public void bosInitializeOSFICreditCardProfileInfo() throws Exception {
        Logger.logStep("BOS - Initialize OSFI Credit Card Profile Info");
        Response response = getInitOSFICreditCardProfileInfo(getBody(ResponseType.SUCCESS));
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.initOSFICreditCardProfileInfo), response);
        // validate schema
        File responseSchema = new File(initOSFICreditCardProfileInfo);
        assertStrictJSONSchema(response, responseSchema, API.initOSFICreditCardProfileInfo);
    }

    /**
     * Step: Initialize OSFI Credit Card Profile Info Unknown Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Initialize OSFI Credit Card Profile Info - Unknown message$")
    public void bosInitializeOSFICreditCardProfileInfoUnknownMessage() throws Exception {
        Logger.logStep("BOS - Initialize OSFI Credit Card Profile InfoUnknown message");
        Response response = getInitOSFICreditCardProfileInfo(getBody(ResponseType.UNKNOWN));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(bosErrorUnknown);
        assertStrictJSONSchema(response, errorUnknownSchema, API.initOSFICreditCardProfileInfo);
    }
}

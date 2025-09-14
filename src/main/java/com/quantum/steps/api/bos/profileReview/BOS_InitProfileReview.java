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


public class BOS_InitProfileReview extends BOS_Base {

    private static String initProfileReview = getSchemaPathWithFileName("initOSFIProfileInfo.json");

    /**
     * call to profile
     *
     * @param body - generated body
     * @return
     * @throws Exception
     */
    private Response initProfileReview(JSONObject body) throws Exception {
        // URL to profile
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.initProfileReview);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();

        request = requestBuilder(Node.initProfileReview, reqHdr, body);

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
     * Step: Profile Review
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Profile Review - Bank Init Profile View$")
    public void bosProfileReviewBankInitProfileView() throws Exception {
        Logger.logStep("BOS - Profile Review - Bank Init Profile View");
        Response response = initProfileReview(getBody(ResponseType.SUCCESS));
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.initProfileReview), response);
        // validate schema
        File responseSchema = new File(initProfileReview);
        assertStrictJSONSchema(response, responseSchema, API.initProfileReview);
    }

    /**
     * Step: Profile Review Unknown Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Profile Review - Bank Init Profile View Unknown message$")
    public void bosProfileReviewBankInitProfileViewUnknownMessage() throws Exception {
        Logger.logStep("BOS - Profile Review - Bank Init Profile View Unknown message");
        Response response = initProfileReview(getBody(ResponseType.UNKNOWN));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(bosErrorUnknown);
        assertStrictJSONSchema(response, errorUnknownSchema, API.initProfileReview);
    }
}

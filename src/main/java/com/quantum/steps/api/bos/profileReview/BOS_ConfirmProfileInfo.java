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


public class BOS_ConfirmProfileInfo extends BOS_Base {

    private static String confirmProfileInfo = getSchemaPathWithFileName("confirmProfileInfo.json");

    /**
     * call to confirmProfileInfo
     *
     * @param body - generated body
     * @return
     * @throws Exception
     */
    private static Response getConfirmProfileInfo(JSONObject body) throws Exception {
        // URL to profile
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.confirmProfileInfo);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();

        request = requestBuilder(Node.confirmProfileInfo, reqHdr, body);

        // Verify request
        response = sendRequest(request, Method.POST, url);
        response.getBody().prettyPeek();
        return response;
    }


    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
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
     * Step: Confirm Profile Info (both debit and credit card) Success message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Get Confirm Profile Info - Success message$")
    public static Response bosGetConfirmProfileInfo() throws Exception {
        Logger.logStep("BOS - Confirm Profile Info - Credit and debit");
        Response response = getConfirmProfileInfo(getBody(ResponseType.SUCCESS));
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.confirmProfileInfo), response);
        // validate schema
        File responseSchema = new File(confirmProfileInfo);
        assertStrictJSONSchema(response, responseSchema, API.confirmProfileInfo);
        return response;
    }


    /**
     * Step: Confirm Profile Info (both debit and credit card) Unknown Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Get Confirm Profile Info - Unknown message$")
    public void bosGetConfirmProfileInfoUnknownMessage() throws Exception {
        Logger.logStep("BOS - Confirm Profile Info - Unknown message");
        Response response = getConfirmProfileInfo(getBody(ResponseType.UNKNOWN));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(bosErrorUnknown);
        assertStrictJSONSchema(response, errorUnknownSchema, API.confirmProfileInfo);
    }

}

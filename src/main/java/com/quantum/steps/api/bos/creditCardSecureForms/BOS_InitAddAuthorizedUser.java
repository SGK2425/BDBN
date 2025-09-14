package com.quantum.steps.api.bos.creditCardSecureForms;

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

public class BOS_InitAddAuthorizedUser extends BOS_Base {
    private static final String initAddAuthorizedUser = getSchemaPathWithFileName("initAddAuthorizedUser.json");
    private static final String initAddAuthorizedUser401Error = getSchemaPathWithFileName("error401.json");
    private static final String initAddAuthorizedUser400Error = getSchemaPathWithFileName("error400initAddAuthorizedUser.json");
    private static final String initAddAuthorizedUserUnknownError = getSchemaPathWithFileName("errorUnknown.json");


    /**
     * initAddAuthorizedUser call
     *
     * @param body - JSONObject body
     * @return
     * @throws Exception
     */
    private Response initAddAuthorizedUser(JSONObject body) throws Exception {
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.initAddAuthorizedUser);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();
        reqBody = body;

        request = requestBuilder(Node.initAddAuthorizedUser, reqHdr, reqBody);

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
                BodyRq.put(Key.accountIndex, "1");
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
     * Credit Card Secure Forms - Secure Forms Init AddAuthorizedUser
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Secure Forms - Credit Card Secure Forms Init AddAuthorizedUser$")
    public void bosSecureFormsInitAddAuthorized() throws Exception {
        Logger.logStep("BOS - Secure Forms - Credit Card Secure Forms Init AddAuthorizedUser");
        JSONObject body = this.getBody(ResponseType.SUCCESS);
        Response response = initAddAuthorizedUser(body);
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.initAddAuthorizedUser), response);
        // validate schema
        File responseSchema = new File(initAddAuthorizedUser);
        assertStrictJSONSchema(response, responseSchema, API.initAddAuthorizedUser);
    }

    /**
     * Credit Card Secure Forms - Secure Forms Init AddAuthorizedUser Unknown Error Message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Credit Card Secure Forms Init AddAuthorizedUser Unknown message$")
    public void bosSecureFormsInitAddAuthorizedUserUnknownMessage() throws Exception {
        Logger.logStep("BOS - Secure Forms - Credit Card Secure Forms Init AddAuthorizedUser Unknown Error");
        JSONObject body = this.getBody(ResponseType.UNKNOWN);
        Response response = initAddAuthorizedUser(body);
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(initAddAuthorizedUserUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.initAddAuthorizedUser);
    }
}

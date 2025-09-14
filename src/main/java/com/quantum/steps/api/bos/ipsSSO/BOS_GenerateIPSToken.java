package com.quantum.steps.api.bos.ipsSSO;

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

public class BOS_GenerateIPSToken extends BOS_Base {
    private static final String generateIPSToken = getSchemaPathWithFileName("generateIPSToken.json");
    private static final String generateIPSToken401Error = getSchemaPathWithFileName("error401.json");
    private static final String generateIPSToken400Error = getSchemaPathWithFileName("error400generateIPSToken.json");
    private static final String generateIPSTokenUnknownError = getSchemaPathWithFileName("errorUnknown.json");


    /**
     * generateIPSToken call
     *
     * @param body - JSONObject body
     * @return
     * @throws Exception
     */
    private Response generateIPSToken(JSONObject body) throws Exception {
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.generateIPSToken);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();
        reqBody = body;

        request = requestBuilder(Node.generateIPSToken, reqHdr, reqBody);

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
     * BOS - SSO - GenerateIPSToken
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - SSO - GenerateIPSToken$")
    public void bosSSOGenerateIPSToken() throws Exception {
        Logger.logStep("BOS - SSO - GenerateIPSToken");
        JSONObject body = this.getBody(ResponseType.SUCCESS);
        Response response = generateIPSToken(body);
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.generateIPSToken), response);
        // validate schema
        File responseSchema = new File(generateIPSToken);
        assertStrictJSONSchema(response, responseSchema, API.generateIPSToken);
    }

    /**
     * BOS - SSO - GenerateIPSToken Unknown Error Message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - SSO - GenerateIPSToken Unknown message$")
    public void bosSSOGenerateIPSTokenUnknownMessage() throws Exception {
        Logger.logStep("BOS - SSO - GenerateIPSToken Unknown Error");
        JSONObject body = this.getBody(ResponseType.UNKNOWN);
        Response response = generateIPSToken(body);
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(generateIPSTokenUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.generateIPSToken);
    }
}

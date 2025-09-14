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


public class BOS_GenerateSSOJumpDetails extends BOS_Base {
    private static final String generateSSOJumpDetails = getSchemaPathWithFileName("generateSSOJumpDetails.json");
    private static final String generateSSOJumpDetails401Error = getSchemaPathWithFileName("error401.json");
    private static final String generateSSOJumpDetails400Error = getSchemaPathWithFileName("error400generateSSOJumpDetails.json");
    private static final String generateSSOJumpDetailsUnknownError = getSchemaPathWithFileName("errorUnknown.json");


    /**
     * generateSSOJumpDetails call
     *
     * @param body - JSONObject body
     * @return
     * @throws Exception
     */
    private Response generateSSOJumpDetails(JSONObject body) throws Exception {
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.generateSSOJumpDetails);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();
        reqBody = body;

        request = requestBuilder(Node.generateSSOJumpDetails, reqHdr, reqBody);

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
                BodyRq.put(Key.accountIndex, "0");
                BodyRq.put(Key.jumpType, "INVESTOR_LINE");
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
     * BOS - SSO - Generate SSO JumpDetails
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - SSO - Generate SSO JumpDetails$")
    public void bosSSOGenerateSSOJumpDetails() throws Exception {
        Logger.logStep("BOS - SSO - Generate SSO JumpDetails");
        JSONObject body = this.getBody(ResponseType.SUCCESS);
        Response response = generateSSOJumpDetails(body);
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.generateSSOJumpDetails), response);
        // validate schema
        File responseSchema = new File(generateSSOJumpDetails);
        assertStrictJSONSchema(response, responseSchema, API.generateSSOJumpDetails);
    }

    /**
     * BOS - SSO - Generate SSO JumpDetails Unknown Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - SSO - Generate SSO JumpDetails Unknown message$")
    public void bosSSOGenerateSSOJumpDetailsUnknownMessage() throws Exception {
        Logger.logStep("BOS - SSO - Generate SSO JumpDetails Unknown Error");
        JSONObject body = this.getBody(ResponseType.UNKNOWN);
        Response response = generateSSOJumpDetails(body);
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(generateSSOJumpDetailsUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.generateSSOJumpDetails);
    }
}

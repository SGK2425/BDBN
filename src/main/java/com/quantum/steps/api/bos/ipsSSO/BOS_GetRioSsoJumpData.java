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

public class BOS_GetRioSsoJumpData extends BOS_Base {
    private static final String getRioSsoJumpData = getSchemaPathWithFileName("getRioSsoJumpData.json");
    private static final String getRioSsoJumpData401Error = getSchemaPathWithFileName("error401.json");
    private static final String getRioSsoJumpData400Error = getSchemaPathWithFileName("error400getRioSsoJumpData.json");
    private static final String getRioSsoJumpDataUnknownError = getSchemaPathWithFileName("errorUnknown.json");


    /**
     * getRioSsoJumpData call
     *
     * @param body - JSONObject body
     * @return
     * @throws Exception
     */
    private Response getRioSsoJumpData(JSONObject body) throws Exception {
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.getRioSsoJumpData);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();
        reqBody = body;

        request = requestBuilder(Node.getRioSsoJumpData, reqHdr, reqBody);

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
                BodyRq.put(Key.accountType, "RRSP");
                BodyRq.put(Key.accountAction, "INQUIRY");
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
     * BOS - SSO - Get Rio SSO JumpData
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - SSO - Get Rio SSO JumpData$")
    public void bosSSOGetRioSSOJumpData() throws Exception {
        Logger.logStep("BOS - SSO - Get Rio SSO JumpData");
        JSONObject body = this.getBody(ResponseType.SUCCESS);
        Response response = getRioSsoJumpData(body);
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.getRioSsoJumpData), response);
        // validate schema
        File responseSchema = new File(getRioSsoJumpData);
        assertStrictJSONSchema(response, responseSchema, API.getRioSsoJumpData);
    }

    /**
     * BOS - SSO - Generate SSO JumpDetails Unknown Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - SSO - Get Rio SSO JumpData Unknown message$")
    public void bosSSOSSOGetRioSSOJumpDataUnknownMessage() throws Exception {
        Logger.logStep("BOS - SSO - Get Rio SSO JumpData Unknown Error");
        JSONObject body = this.getBody(ResponseType.UNKNOWN);
        Response response = getRioSsoJumpData(body);
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(getRioSsoJumpDataUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.getRioSsoJumpData);
    }
}

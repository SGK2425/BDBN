package com.quantum.steps.api.bos.purchaseSecureForms;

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

public class BOS_ValidateSin extends BOS_Base {
    private static final String validateSin = getSchemaPathWithFileName("validateSin.json");
    private static final String validateSin401Error = getSchemaPathWithFileName("error401.json");
    private static final String validateSin400Error = getSchemaPathWithFileName("error400validateSin.json");
    private static final String validateSinUnknownError = getSchemaPathWithFileName("errorUnknown.json");


    /**
     * validateSin call
     *
     * @param body - json body
     * @return
     * @throws Exception
     */
    private Response validateSin(JSONObject body) throws Exception {
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.validateSin);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();
        reqBody = body;

        request = requestBuilder(Node.validateSin, reqHdr, reqBody);

        // Verify request
        response = sendRequest(request, Method.POST, url);
        response.getBody().prettyPeek();
        return response;
    }

    private JSONObject getBody(ResponseType whatBodyType) throws Exception {
        // Request Body
        JSONObject BodyRq = new JSONObject();
        String chqAcct = getDataFromJson("actSummary", "Chequing");

        switch (whatBodyType) {
            case SUCCESS:
                BodyRq.put(Key.sin, "999999998");
                BodyRq.put(Key.valid, true);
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
     * Step: Secure Forms - Purchase Secure Forms Validate Sin
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Secure Forms - Purchase Secure Forms Validate Sin$")
    public void bosPurchaseSecureFormsValidateSin() throws Exception {
        Logger.logStep("BOS - Secure Forms - Purchase Secure Forms Validate Sin");
        JSONObject body = this.getBody(ResponseType.SUCCESS);
        Response response = validateSin(body);
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.validateSin), response);
        // validate schema
        File responseSchema = new File(validateSin);
        assertStrictJSONSchema(response, responseSchema, API.validateSin);
    }

    /**
     * Step: Secure Forms - Purchase Secure Forms Validate Sin Unknown Error Message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Purchase Secure Forms Validate Sin Unknown message$")
    public void bosPurchaseSecureFormsValidateSinUnknownMessage() throws Exception {
        Logger.logStep("BOS - Secure Forms - Purchase Secure Forms Validate Sin Unknown Error");
        JSONObject body = this.getBody(ResponseType.UNKNOWN);
        Response response = validateSin(body);
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(validateSinUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.validateSin);
    }
}

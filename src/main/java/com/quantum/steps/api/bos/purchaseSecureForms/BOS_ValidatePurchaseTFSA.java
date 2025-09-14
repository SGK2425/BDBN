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

public class BOS_ValidatePurchaseTFSA extends BOS_Base {
    private static final String validatePurchaseTFSA = getSchemaPathWithFileName("validatePurchaseTFSA.json");
    private static final String validatePurchaseTFSA401Error = getSchemaPathWithFileName("error401.json");
    private static final String validatePurchaseTFSA400Error = getSchemaPathWithFileName("error400validatePurchaseTFSA.json");
    private static final String validatePurchaseTFSAUnknownError = getSchemaPathWithFileName("errorUnknown.json");


    /**
     * validatePurchaseTFSA call
     *
     * @param body - json body
     * @return
     * @throws Exception
     */
    private Response validatePurchaseTFSA(JSONObject body) throws Exception {
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.validatePurchaseTFSA);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();
        reqBody = body;

        request = requestBuilder(Node.validatePurchaseTFSA, reqHdr, reqBody);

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
                BodyRq.put(Key.personalUseFlag, "yes");
                BodyRq.put(Key.occupation, "Professional - Teacher/Education/Instructor/Professor");
                BodyRq.put(Key.occupationDescription, "");
                BodyRq.put(Key.employmentStatus, "Full Time (30 hours or more per week)");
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
     * Step: Secure Forms - Purchase Secure Forms Validate Purchase TFSA
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Secure Forms - Purchase Secure Forms Validate Purchase TFSA$")
    public void bosPurchaseSecureFormsValidatePurchaseTFSA() throws Exception {
        Logger.logStep("BOS - Secure Forms - Purchase Secure Forms Validate Purchase TFSA");
        JSONObject body = this.getBody(ResponseType.SUCCESS);
        Response response = validatePurchaseTFSA(body);
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.validatePurchaseTFSA), response);
        // validate schema
        File responseSchema = new File(validatePurchaseTFSA);
        assertStrictJSONSchema(response, responseSchema, API.validatePurchaseTFSA);
    }

    /**
     * Step: Credit Card Secure Forms - Purchase Secure Forms Validate Purchase TFSA Unknown Error Message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Purchase Secure Forms Validate Purchase TFSA Unknown message$")
    public void bosPurchaseSecureFormsValidatePurchaseTFSAUnknownMessage() throws Exception {
        Logger.logStep("BOS - Secure Forms - Purchase Secure Forms Validate Purchase TFSA Unknown Error");
        JSONObject body = this.getBody(ResponseType.UNKNOWN);
        Response response = validatePurchaseTFSA(body);
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(validatePurchaseTFSAUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.validatePurchaseTFSA);
    }
}

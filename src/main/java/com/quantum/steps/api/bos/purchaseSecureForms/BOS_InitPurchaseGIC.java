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
import java.util.HashMap;

public class BOS_InitPurchaseGIC extends BOS_Base {
    private static ThreadLocal<Response> initPurchaseGICResponse = new ThreadLocal<>();
    private static final String initPurchaseGIC = getSchemaPathWithFileName("initPurchaseGIC.json");
    private static final String initPurchaseGIC401Error = getSchemaPathWithFileName("error401.json");
    private static final String initPurchaseGIC400Error = getSchemaPathWithFileName("error400initPurchaseGIC.json");
    private static final String initPurchaseGICUnknownError = getSchemaPathWithFileName("errorUnknown.json");

    public static Response getInitPurchaseGICResponse() {
        return BOS_InitPurchaseGIC.initPurchaseGICResponse.get();
    }

    public static void setInitPurchaseGICResponse(Response initPurchaseGICResponse) {
        BOS_InitPurchaseGIC.initPurchaseGICResponse.set(initPurchaseGICResponse);
    }

    /**
     * initPurchaseGIC call
     *
     * @param body - JSONObject body
     * @return
     * @throws Exception
     */
    private Response initPurchaseGIC(JSONObject body) throws Exception {
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.initPurchaseGIC);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();
        reqBody = body;

        request = requestBuilder(Node.initPurchaseGIC, reqHdr, reqBody);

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
     * Get Response Body
     * ********* NOTE: Call initPurchaseGIC before calling this method
     * @return
     * @throws Exception
     */
    public static HashMap getResponseBody() throws Exception {
        return (HashMap) getInitPurchaseGICResponse()
                .jsonPath()
                .getMap(String.format("%s.%s", getResponseNode(Node.initPurchaseGIC), BodyRs));
    }

    /**
     * Step: Secure Forms - Purchase GIC Init
     * ********* NOTE: This needs to be called the first time prior to making any Purchase GIC call *********
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Secure Forms - Purchase GIC Init")
    public Response bosInitPurchaseGIC() throws Exception {
        Logger.logStep("BOS - Secure Forms - Purchase an GIC Init");
        Response response = initPurchaseGIC(this.getBody(ResponseType.SUCCESS));
        setInitPurchaseGICResponse(response);

        return response;
    }

    /**
     * Secure Forms - Purchase Secure Forms Init PurchaseGIC
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Secure Forms - Purchase Secure Forms Init PurchaseGIC$")
    public void bosSecureFormsInitPurchaseGIC() throws Exception {
        Logger.logStep("BOS - Secure Forms - Purchase Secure Forms Init PurchaseGIC");
        JSONObject body = this.getBody(ResponseType.SUCCESS);
        Response response = initPurchaseGIC(body);
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.initPurchaseGIC), response);
        // validate schema
        File responseSchema = new File(initPurchaseGIC);
        assertStrictJSONSchema(response, responseSchema, API.initPurchaseGIC);
    }

    /**
     * Secure Forms - Purchase Secure Forms Init PurchaseGIC Unknown Error Message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Purchase Secure Forms Init PurchaseGIC Unknown message$")
    public void bosSecureFormsInitPurchaseGICUnknownMessage() throws Exception {
        Logger.logStep("BOS - Secure Forms - Purchase Secure Forms Init PurchaseGIC Unknown Error");
        JSONObject body = this.getBody(ResponseType.UNKNOWN);
        Response response = initPurchaseGIC(body);
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(initPurchaseGICUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.initPurchaseGIC);
    }
}

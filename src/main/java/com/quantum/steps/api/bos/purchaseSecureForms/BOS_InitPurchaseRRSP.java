package com.quantum.steps.api.bos.purchaseSecureForms;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.profileReview.BOS_GetProfileInfo;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BOS_InitPurchaseRRSP extends BOS_Base {
    private static ThreadLocal<Response> initPurchaseRRSPResponse = new ThreadLocal<>();

    private static final String initPurchaseRRSP = getSchemaPathWithFileName("initPurchaseRRSP.json");
    private static final String initPurchaseRRSP401Error = getSchemaPathWithFileName("error401initPurchaseRRSP.json");
    private static final String initPurchaseRRSP400Error = getSchemaPathWithFileName("error400initPurchaseRRSP.json");
    private static final String initPurchaseRRSPUnknownError = getSchemaPathWithFileName("errorUnknown.json");

    public static Response getInitPurchaseRRSPResponse() {
        return BOS_InitPurchaseRRSP.initPurchaseRRSPResponse.get();
    }

    public static void setInitPurchaseRRSPResponse(Response initPurchaseRRSPResponse) {
        BOS_InitPurchaseRRSP.initPurchaseRRSPResponse.set(initPurchaseRRSPResponse);
    }

    /**
     * initPurchase RRSP
     *
     * @param body - JSONObject body
     * @return
     * @throws Exception
     */
    private Response initPurchaseRRSP(JSONObject body) throws Exception {
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.initPurchaseRRSP);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();
        reqBody = body;

        request = requestBuilder(Node.initPurchaseRRSP, reqHdr, reqBody);

        // Verify request
        response = sendRequest(request, Method.POST, url);
        response.getBody().prettyPeek();
        return response;
    }

    private JSONObject getBody(ResponseType whatBodyType) throws Exception {
        // Request Body
        JSONObject BodyRq = new JSONObject();

        switch (whatBodyType) {
            case UNKNOWN:
                BodyRq = null;
                break;
            case SUCCESS:
            case ERROR400:
            case ERROR401:
            default:
                break;
        }

        return BodyRq;
    }

    /**
     * Get Response Body
     * ********* NOTE: Call bosInitPurchaseRRSP before calling this method
     * @return
     * @throws Exception
     */
    public static HashMap getResponseBody() throws Exception {
        return (HashMap) getInitPurchaseRRSPResponse()
                .jsonPath()
                .getMap(String.format("%s.%s", getResponseNode(Node.initPurchaseRRSP), BodyRs));
    }

    /**
     * Step: Secure Forms - Purchase an RRSP Init
     * ********* NOTE: This needs to be called the first time prior to making any Purchase an RRSP call *********
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Secure Forms - Purchase an RRSP Init")
    public Response bosInitPurchaseRRSP() throws Exception {
        Logger.logStep("BOS - Secure Forms - Purchase an RRSP Init");
        Response response = initPurchaseRRSP(this.getBody(ResponseType.SUCCESS));
        setInitPurchaseRRSPResponse(response);

        return response;
    }

    /**
     * Secure Forms - Purchase Secure Forms Init PurchaseRRSP
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Secure Forms - Purchase Secure Forms Init PurchaseRRSP$")
    public void bosSecureFormsInitPurchaseRRSP() throws Exception {
        Logger.logStep("BOS - Secure Forms - Purchase Secure Forms Init PurchaseRRSP");
        JSONObject body = this.getBody(ResponseType.SUCCESS);
        Response response = initPurchaseRRSP(body);
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.initPurchaseRRSP), response);
        // validate schema
        File responseSchema = new File(initPurchaseRRSP);
        assertStrictJSONSchema(response, responseSchema, API.initPurchaseRRSP);
    }

    /**
     * Secure Forms - Purchase Secure Forms Init PurchaseRRSP Unknown Error Message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Purchase Secure Forms Init PurchaseRRSP Unknown message$")
    public void bosSecureFormsInitPurchaseRRSPUnknownMessage() throws Exception {
        Logger.logStep("BOS - Secure Forms - Purchase Secure Forms Init PurchaseRRSP Unknown Error");
        JSONObject body = this.getBody(ResponseType.UNKNOWN);
        Response response = initPurchaseRRSP(body);
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(initPurchaseRRSPUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.initPurchaseRRSP);
    }
}

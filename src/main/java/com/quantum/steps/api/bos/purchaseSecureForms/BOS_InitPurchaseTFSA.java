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

public class BOS_InitPurchaseTFSA extends BOS_Base {
    private static final String initPurchaseTFSA = getSchemaPathWithFileName("initPurchaseTFSA.json");
    private static final String initPurchaseTFSA401Error = getSchemaPathWithFileName("error401initPurchaseTFSA.json");
    private static final String initPurchaseTFSA400Error = getSchemaPathWithFileName("error400initPurchaseTFSA.json");
    private static final String initPurchaseTFSAUnknownError = getSchemaPathWithFileName("errorUnknown.json");


    /**
     * initPurchase TFSA
     *
     * @param body - JSONObject body
     * @return
     * @throws Exception
     */
    private Response initPurchaseTFSA(JSONObject body) throws Exception {
        // URL to init download transactions
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.initPurchaseTFSA);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();
        reqBody = body;

        request = requestBuilder(Node.initPurchaseTFSA, reqHdr, reqBody);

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
     * Secure Forms - Purchase Secure Forms Init PurchaseTFSA
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Secure Forms - Purchase Secure Forms Init PurchaseTFSA$")
    public void bosSecureFormsInitPurchaseTFSA() throws Exception {
        Logger.logStep("BOS - Secure Forms - Purchase Secure Forms Init PurchaseTFSA");
        JSONObject body = this.getBody(ResponseType.SUCCESS);
        Response response = initPurchaseTFSA(body);
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.initPurchaseTFSA), response);
        // validate schema
        File responseSchema = new File(initPurchaseTFSA);
        assertStrictJSONSchema(response, responseSchema, API.initPurchaseTFSA);
    }

    /**
     * Secure Forms - Purchase Secure Forms Init PurchaseTFSA Unknown Error Message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Purchase Secure Forms Init PurchaseTFSA Unknown message$")
    public void bosSecureFormsInitPurchaseTFSAUnknownMessage() throws Exception {
        Logger.logStep("BOS - Secure Forms - Purchase Secure Forms Init PurchaseTFSA Unknown Error");
        JSONObject body = this.getBody(ResponseType.UNKNOWN);
        Response response = initPurchaseTFSA(body);
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(initPurchaseTFSAUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.initPurchaseTFSA);
    }
}

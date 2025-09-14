package com.quantum.steps.api.bos.creditCardSecureForms;

import com.google.common.base.Joiner;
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

public class BOS_InitBalanceTransfer extends BOS_Base {

    private static final String initPreBalanceTransfer = getSchemaPath("creditCardSecureForms", "initBalanceTransfer.json");
    private static final String initBalanceTransfer401Error = getSchemaPath("creditCardSecureForms", "error401initBalanceTransfer.json");
    private static final String initBalanceTransfer400Error = getSchemaPath("creditCardSecureForms", "error400initBalanceTransfer.json");
    private static final String initBalanceTransferUnknownError = getSchemaPath("creditCardSecureForms", "errorUnknownInitBalanceTransfer.json");

    /**
     * initBalanceTransfer call
     *
     * @param reqBody - request json body
     * @return
     * @throws Exception
     */
    private Response initBalanceTransfer(JSONObject reqBody) throws Exception {
        // URL to increase limit
        String url = String.format("%s%s", URL_Base, API.initBalanceTransfer);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();

        request = requestBuilder(Node.initBalanceTransfer, reqHdr, reqBody);

        // Verify Request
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
                BodyRq.put("error", "expected");
                break;
            default:
                break;

        }

        return BodyRq;
    }

    /**
     * Step: Credit Card Secure Forms - Init Balance Transfer
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Secure Forms - Init Balance transfer$")
    public void bosSecureFormsInitBalanceTransfer() throws Exception {
        Logger.logStep("BOS - Credit Card Secure Forms - Init Balance Transfer");
        Response response = initBalanceTransfer(getBody(ResponseType.SUCCESS));
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.initBalanceTransfer), response);
        // validate schema
        File successSchema = new File(initPreBalanceTransfer);
        assertStrictJSONSchema(response, successSchema, API.initBalanceTransfer);
    }

    /**
     * Step: Credit Card Secure Forms - Init Balance Transfer Unknown Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Init Balance transfer Unknown error message$")
    public void bosSecureFormsInitBalanceTransferUnknownErrorMessage() throws Exception {
        Logger.logStep("BOS - Credit Card Secure Forms - Init Balance Transfer Unknown Error");
        Response response = initBalanceTransfer(getBody(ResponseType.UNKNOWN));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(initBalanceTransferUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.initPreAuthBP);
    }

}


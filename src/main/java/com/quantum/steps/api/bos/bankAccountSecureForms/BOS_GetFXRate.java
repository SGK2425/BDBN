package com.quantum.steps.api.bos.bankAccountSecureForms;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

import java.io.File;
import java.util.ArrayList;

public class BOS_GetFXRate extends BOS_Base {
    private static final String getFxRate = getSchemaPathWithFileName("getFxRate.json");
    private static final String getFxRate401Error = getSchemaPathWithFileName("error401getFxRate.json");
    private static final String getFxRate400Error = getSchemaPathWithFileName("error400getFxRate.json");
    private static final String getFxRateUnknownError = getSchemaPathWithFileName("errorUnknown.json");


    /**
     * getFxRate call
     *
     * @param body - body json file
     * @return
     * @throws Exception
     */
    private Response getFxRate(JSONObject body) throws Exception {
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.getFxRate);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();
        reqBody = body;

        request = requestBuilder(Node.getFxRate, reqHdr, reqBody);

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

    private void bankSecureFormsGetFxRateMalicious() throws Exception {
        JSONObject reqBody;
        String url = String.format("%s%s", URL_Base, API.getFxRate);
        Logger.logComment("Malicious test for: " + url);
        reqBody = getBody(ResponseType.SUCCESS);
        // setup initial objects for recursive call
        setJsonToBeParsedForMalicious(reqBody);
        setMaliciousJsons(new ArrayList<>());
        maliciousCallRecursive("", "", reqBody, 0, Method.POST, Node.getFxRate, url);
    }

    /**
     * Step: Bank Account Secure Forms - Bank Secure Forms Get FxRate
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Secure Forms - Bank Secure Forms Get FxRate$")
    public void bosBankSecureFormsGetFxRate() throws Exception {
        Logger.logStep("BOS - Secure Forms - Bank Secure Forms Get FxRate");
        JSONObject body = this.getBody(ResponseType.SUCCESS);
        Response response = getFxRate(body);
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.getFxRate), response);
        // validate schema
        File successSchema = new File(getFxRate);
        assertStrictJSONSchema(response, successSchema, API.getFxRate);
    }

    /**
     * Step: Bank Account Secure Forms - Get FxRate Unknown Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Bank Secure Forms Get FxRate Unknown message$")
    public void bosBankSecureFormsGetFxRateUnknownMessage() throws Exception {
        Logger.logStep("BOS - Secure Forms - Bank Secure Forms Get FxRate Unknown Error");
        JSONObject body = this.getBody(ResponseType.UNKNOWN);
        Response response = getFxRate(body);
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(getFxRateUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.getFxRate);
    }

    /* * Step: Secure Forms : Consolidate Statement Malicious
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Secure Forms : Bank Secure Forms Get FxRate Malicious")
    public void bosBankSecureFormsGetFxRateMalicious() throws Exception {
        Logger.logStep("BOS - Secure Forms : Bank Secure Forms Get FxRate Malicious");
        bankSecureFormsGetFxRateMalicious();
    }
}

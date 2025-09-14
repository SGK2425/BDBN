package com.quantum.steps.api.bos.creditCardSecureForms;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

import java.io.File;
import java.util.ArrayList;

public class BOS_LimitDecrease extends BOS_Base {

    private static final String decreaseLimitSuccessful = getSchemaPath("creditCardSecureForms", "decreaseLimit.json");
    private static final String decreaseLimit401Error = getSchemaPath("creditCardSecureForms", "error401LimitDecrease.json");
    private static final String decreaseLimit400Error = getSchemaPath("creditCardSecureForms", "error400LimitDecrease.json");
    private static final String decreaseLimitUnknownError = getSchemaPath("creditCardSecureForms", "errorUnknownLimitDecrease.json");

    /** creditLimitDecrease  call
     * @param reqBody - request json body
     * @return
     * @throws Exception
     */
    private Response creditLimitDecrease(JSONObject reqBody) throws Exception {
        // URL to increase limit
        String url = String.format("%s%s", URL_Base, API.decreaseLimit);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();

        request = requestBuilder(Node.creditCardDecreaseLimit, reqHdr, reqBody);

        // Verify request
        response = sendRequest(request, Method.POST, url);
        response.getBody().prettyPeek();
        return response;
    }

    private JSONObject getBody(ResponseType whatBodyType) throws Exception {
        // Request Body
        JSONObject BodyRq = new JSONObject();

        String creditCard = AutomationData.getFirstVisaCard();

        switch (whatBodyType) {
            case SUCCESS:
                BodyRq.put(Key.accountIndex, getAcctIndexForAccount(AutomationData.ACCT_CATEGORY.CREDITCARD,
                        formatAccount(AutomationData.ACCT_CATEGORY.CREDITCARD, creditCard)));
                BodyRq.put(Key.newLimit, "9000");
                break;
            case ERROR400:
                BodyRq.put(Key.accountIndex, ""); // force 400 error
                BodyRq.put(Key.newLimit, "9000");
                break;
            case ERROR401:
                break;
            case UNKNOWN:
                // force unknown
                break;
            default:
                break;

        }

        return BodyRq;
    }

    /**
     * Step: Credit Card Secure Forms - Credit Limit Decrease
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Credit Limit Decrease$")
    public void bosSecureFormsCreditLimitDecrease() throws Exception {
        Logger.logStep("BOS - Credit Card Secure Forms - Credit Limit Decrease");
        Response response = creditLimitDecrease(getBody(ResponseType.SUCCESS));
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.creditCardDecreaseLimit), response);
        // validate schema
        File successSchema = new File(decreaseLimitSuccessful);
        assertStrictJSONSchema(response, successSchema, API.decreaseLimit);
    }

    private void creditLimitDecreaseMalicious() throws Exception {
        JSONObject reqBody;
        String url = String.format("%s%s", URL_Base, API.decreaseLimit);
        Logger.logComment("Malicious test for: " + url);
        reqBody = getBody(ResponseType.SUCCESS);
        // setup initial objects for recursive call
        setJsonToBeParsedForMalicious(reqBody);
        setMaliciousJsons(new ArrayList<>());
        maliciousCallRecursive("", "", reqBody, 0, Method.POST, Node.creditCardDecreaseLimit, url);
    }

    /**
     * Step: Credit Card Secure Forms - Credit Limit Decrease to check error 400 message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Credit Limit Decrease \"400\" message$")
    public void bosSecureFormsCreditLimitDecreaseErrorMessage() throws Exception {
        Logger.logStep("BOS - Credit Card Secure Forms - Credit Limit Decrease 400 Error message");
        Response response = creditLimitDecrease(getBody(ResponseType.ERROR400));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.creditCardDecreaseLimit), response, "Error");
        // validate schema
        File error400Schema = new File(decreaseLimit400Error);
        assertStrictJSONSchema(response, error400Schema, API.decreaseLimit);
    }

    /**
     * Step: Credit Card Secure Forms - Credit Limit Decrease to check error Unknown message
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^BOS - Secure Forms - Credit Limit Decrease Unknown message$")
    public void bosSecureFormsCreditLimitDecreaseUnknownMessage() throws Exception {
        Logger.logStep("BOS - Credit Card Secure Forms - Credit Limit Decrease 400 Error message");
        Response response = creditLimitDecrease(getBody(ResponseType.UNKNOWN));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(decreaseLimitUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.decreaseLimit);
    }

    /* * Step: Secure Forms : Credit Limit Decrease Malicious
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Secure Forms : Credit Limit Decrease Malicious")
    public void bosCreditLimitDecreaseMalicious() throws Exception {
        Logger.logStep("BOS - Secure Forms : Credit Limit Decrease Malicious");
        creditLimitDecreaseMalicious();
    }
}

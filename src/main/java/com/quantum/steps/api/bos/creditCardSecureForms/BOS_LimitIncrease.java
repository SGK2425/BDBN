package com.quantum.steps.api.bos.creditCardSecureForms;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

import com.google.common.base.Joiner;

import java.io.File;
import java.util.ArrayList;

public class BOS_LimitIncrease extends BOS_Base {

    private static final String increaseLimitSuccessful = getSchemaPath("creditCardSecureForms", "increaseLimit.json");
    private static final String increaseLimit401Error = getSchemaPath("creditCardSecureForms", "error401LimitIncrease.json");
    private static final String increaseLimit400Error = getSchemaPath("creditCardSecureForms", "error400LimitIncrease.json");
    private static final String increaseLimitUnknownError = getSchemaPath("creditCardSecureForms", "errorUnknownLimitIncrease.json");

    /**
     * call to increase Limit
     *
     * @param reqBody - request json body
     * @return
     * @throws Exception
     */
    private Response creditLimitIncrease(JSONObject reqBody) throws Exception {
        // URL to increase limit

        String url = String.format("%s%s", URL_Base, API.increaseLimit);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();

        request = requestBuilder(Node.creditCardIncreaseLimit, reqHdr, reqBody);

        // Verify request
        response = sendRequest(request, Method.POST, url);
        response.getBody().prettyPeek();
        return response;
    }

    private JSONObject getBody(ResponseType whatBodyType) throws Exception {
        // Request Body
        JSONObject BodyRq = new JSONObject();

        String cardNumber = AutomationData.getFirstVisaCard();

        switch (whatBodyType) {
            case SUCCESS:
                BodyRq.put(Key.accountIndex, getAcctIndexForAccount(AutomationData.ACCT_CATEGORY.CREDITCARD,
                        formatAccount(AutomationData.ACCT_CATEGORY.CREDITCARD, cardNumber)));
                BodyRq.put(Key.employerName, "Facebook");
                BodyRq.put(Key.employmentIncome, "65000");
                BodyRq.put(Key.housingStatus, "Own");
                BodyRq.put(Key.months, "1");
                BodyRq.put(Key.newLimit, "30000");
                BodyRq.put(Key.occupation, "IT Consultant");
                BodyRq.put(Key.otherIncome, "24000");
                BodyRq.put(Key.otherIncomeSource, "Rent from investment property");
                BodyRq.put(Key.referenceNumber, AutomationData.randomDataGenerator("referenceNumber"));
                BodyRq.put(Key.rentOrMortgagePayment, "1000");
                BodyRq.put(Key.years, "2");

                break;
            case ERROR400:
                BodyRq.put(Key.accountIndex, ""); // force error
                BodyRq.put(Key.employerName, "Facebook");
                BodyRq.put(Key.employmentIncome, "65000");
                BodyRq.put(Key.housingStatus, "Own");
                BodyRq.put(Key.months, "1");
                BodyRq.put(Key.newLimit, "12000");
                BodyRq.put(Key.occupation, "IT Consultant");
                BodyRq.put(Key.otherIncome, "24000");
                BodyRq.put(Key.otherIncomeSource, "Rent from investment property");
                BodyRq.put(Key.referenceNumber, AutomationData.randomDataGenerator("referenceNumber"));
                BodyRq.put(Key.rentOrMortgagePayment, "1000");
                BodyRq.put(Key.years, "2");
                break;
            case ERROR401:
                break;
            case UNKNOWN:
                // return empty json to force unknown error
                break;
            default:
                break;

        }

        return BodyRq;
    }

    private void creditLimitIncreaseMalicious() throws Exception {
        JSONObject reqBody;
        String url = String.format("%s%s", URL_Base, API.increaseLimit);
        Logger.logComment("Malicious test for: " + url);
        reqBody = getBody(ResponseType.SUCCESS);
        // setup initial objects for recursive call
        setJsonToBeParsedForMalicious(reqBody);
        setMaliciousJsons(new ArrayList<>());
        maliciousCallRecursive("", "", reqBody, 0, Method.POST, Node.creditCardIncreaseLimit, url);
    }

    /**
     * Step: Credit Card Secure Forms - Credit Limit Increase
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Credit Limit Increase$")
    public void bosSecureFormsCreditLimitIncrease() throws Exception {
        Logger.logStep("BOS - Credit Card Secure Forms - Credit Limit Increase");
        Response response = creditLimitIncrease(getBody(ResponseType.SUCCESS));
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.creditCardIncreaseLimit), response);
        // validate schema
        File successSchema = new File(increaseLimitSuccessful);
        assertStrictJSONSchema(response, successSchema, API.increaseLimit);
    }

    /**
     * Step: Credit Card Secure Forms - Credit Limit Increase 400 message verification
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Credit Limit Increase \"400\" message$")
    public void bosSecureFormsCreditLimitIncreaseErrorMessage() throws Exception {
        Logger.logStep("BOS - Credit Card Secure Forms - Credit Limit Increase 400 Error message ");
        Response response = creditLimitIncrease(getBody(ResponseType.ERROR400));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.creditCardIncreaseLimit), response, "Error");
        // validate schema
        File error400Schema = new File(increaseLimit400Error);
        assertStrictJSONSchema(response, error400Schema, API.increaseLimit);
    }

    /**
     * Step: Credit Card Secure Forms - Credit Limit Increase Unknown message verification
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Credit Limit Increase Unknown message$")
    public void bosSecureFormsCreditLimitIncreaseUnknownMessage() throws Exception {
        Logger.logStep("BOS - Credit Card Secure Forms - Credit Limit Increase Unknown Error message ");
        Response response = creditLimitIncrease(getBody(ResponseType.UNKNOWN));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(increaseLimitUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.increaseLimit);
    }

    /* * Step: Secure Forms : Credit Limit Increase Malicious
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Secure Forms : Credit Limit Increase Malicious")
    public void bosCreditLimitIncreaseMalicious() throws Exception {
        Logger.logStep("BOS - Secure Forms : Credit Limit Increase Malicious");
        creditLimitIncreaseMalicious();
    }
}


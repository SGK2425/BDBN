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

public class BOS_PreAuthBillPayment extends BOS_Base {

    private static final String preAuthBillPayment = getSchemaPath("creditCardSecureForms", "preAuthBillPayment.json");
    private static final String preAuthBillPayment401Error = getSchemaPath("creditCardSecureForms", "error401PreAuthBillPayment.json");
    private static final String preAuthBillPayment400Error = getSchemaPath("creditCardSecureForms", "error400PreAuthBillPayment.json");
    private static final String preAuthBillPaymentUnknownError = getSchemaPath("creditCardSecureForms", "errorUnknownPreAuthBillPayment.json");


    /**
     * preAuth Bill payment call
     *
     * @param reqBody - requst json body
     * @return
     * @throws Exception
     */
    private Response preAuthBillPayment(JSONObject reqBody) throws Exception {

        // URL to increase limit
        String url = String.format("%s%s", URL_Base, API.preAuthBP);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();

        request = requestBuilder(Node.preAuthBillPayment, reqHdr, reqBody);

        // Verify request
        response = sendRequest(request, Method.POST, url);
        response.getBody().prettyPeek();
        return response;
    }


    private JSONObject getBody(ResponseType whatBodyType) throws Exception {

        // Request Body
        JSONObject BodyRq = new JSONObject();

        String debitCard = AutomationData.getChequingAccount();
        String creditCard = AutomationData.getFirstVisaCard();

        switch (whatBodyType) {

            case SUCCESS:
                BodyRq.put(Key.accountToIndex, getAcctIndexForAccount(AutomationData.ACCT_CATEGORY.CREDITCARD,
                        formatAccount(AutomationData.ACCT_CATEGORY.CREDITCARD, creditCard)));
                BodyRq.put(Key.accountFrom, debitCard);
                BodyRq.put(Key.paymentOption, "Monthly Statement Balance");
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

    private void requestPreAuthBillPaymentMalicious() throws Exception {
        JSONObject reqBody;
        String url = String.format("%s%s", URL_Base, API.preAuthBP);
        Logger.logComment("Malicious test for: " + url);
        reqBody = getBody(ResponseType.SUCCESS);
        // setup initial objects for recursive call
        setJsonToBeParsedForMalicious(reqBody);
        setMaliciousJsons(new ArrayList<>());
        maliciousCallRecursive("", "", reqBody, 0, Method.POST, Node.preAuthBillPayment, url);
    }

    /**
     * Step: Credit Card Secure Forms - PreAuth Bill Payment
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - PreAuth BillPayment$")
    public void bosSecureFormsPreAuthBillPayment() throws Exception {
        Logger.logStep("BOS - Credit Card Secure Forms - PreAuth BillPayment");
        Response response = preAuthBillPayment(getBody(ResponseType.SUCCESS));

        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.preAuthBillPayment), response);
        // validate schema
        File successSchema = new File(preAuthBillPayment);
        assertStrictJSONSchema(response, successSchema, API.preAuthBP);
    }

    /**
     * Step: Credit Card Secure Forms - PreAuth Bill Payment Unknown Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^BOS - Secure Forms - PreAuth BillPayment error message$")
    public void bosSecureFormsPreAuthBillPaymentErrorMessage() throws Exception {
        Logger.logStep("BOS - Credit Card Secure Forms - PreAuth BillPayment Unknown Error");
        Response response = preAuthBillPayment(getBody(ResponseType.UNKNOWN));

        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(preAuthBillPaymentUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.preAuthBP);
    }

    /* * Step: Secure Forms : PreAuth BillPayment Malicious
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Secure Forms : PreAuth BillPayment Malicious")
    public void bosPreAuthBillPaymentMalicious() throws Exception {
        Logger.logStep("BOS - Secure Forms : PreAuth BillPayment Malicious");
        requestPreAuthBillPaymentMalicious();
    }
}

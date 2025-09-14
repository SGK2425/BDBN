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

public class BOS_StopPADPayment extends BOS_Base {
    private static final String stopPADPayment = getSchemaPath("bankAccountSecureForms", "stopPADPayment.json");
    private static final String stopPADPayment401Error = getSchemaPath("bankAccountSecureForms", "error401stopPADPayment.json");
    private static final String stopPADPayment400Error = getSchemaPath("bankAccountSecureForms", "error400stopPADPayment.json");
    private static final String stopPADPaymentUnknownError = getSchemaPath("bankAccountSecureForms", "errorUnknownStopPADPayment.json");


    /**
     * stopPADPayment call
     *
     * @param reqBody - request body json
     * @return
     * @throws Exception
     */
    private Response stopPADPayment(JSONObject reqBody) throws Exception {
        // URL to increase limit
        String url = String.format("%s%s", URL_Base, API.stopPADPayment);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();

        request = requestBuilder(Node.stopPADPayment, reqHdr, reqBody);

        // Verify Credential Request
        response = sendRequest(request, Method.POST, url);
        response.getBody().prettyPeek();
        return response;
    }

    private JSONObject getBody(ResponseType whatBodyType) throws Exception {
        // Request Body
        JSONObject BodyRq = new JSONObject();
        JSONObject account = new JSONObject();

        String chqAcct = getDataFromJson("actSummary", "Chequing");

        switch (whatBodyType) {
            case SUCCESS:
                account.put(Key.accountName, "Chequing");
                account.put(Key.accountNumber, chqAcct);

                BodyRq.put(Key.date, AutomationData.randomDataGenerator("strDate"));
                BodyRq.put(Key.amount, "500.00");
                BodyRq.put(Key.referenceNumber, "");
                BodyRq.put(Key.payeeName, "Bank of Montreal");
                BodyRq.put(Key.frequency, "monthly");
                BodyRq.put(Key.numberOfPayments, "3");
                BodyRq.put(Key.account, account);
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

    private void stopPreAuthorizedDebitPaymentMalicious() throws Exception {
        JSONObject reqBody;
        String url = String.format("%s%s", URL_Base, API.stopPADPayment);
        Logger.logComment("Malicious test for: " + url);
        reqBody = getBody(ResponseType.SUCCESS);
        // setup initial objects for recursive call
        setJsonToBeParsedForMalicious(reqBody);
        setMaliciousJsons(new ArrayList<>());
        maliciousCallRecursive("", "", reqBody, 0, Method.POST, Node.stopPADPayment, url);
    }


    /**
     * Step: Bank Account Secure Forms - Stop PreAuthorized Debit Payment
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Secure Forms - Bank Secure Forms Stop PreAuthorized Debit Payment$")
    public void bosSecureFormsBankSecureFormsStopPreAuthorizedDebitPayment() throws Exception {
        Logger.logStep("BOS - Secure Forms - Bank Secure Forms Stop PreAuthorized Debit Payment");
        Response response = stopPADPayment(getBody(ResponseType.SUCCESS));
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.stopPADPayment), response);
        // validate schema
        File successSchema = new File(stopPADPayment);
        assertStrictJSONSchema(response, successSchema, stopPADPayment);
    }

    /**
     * Step: Bank Account Secure Forms - Stop PreAuthorized Debit Payment Unknown Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Stop PreAuthorized Debit Payment Unknown message$")
    public void bosSecureFormsStopPreAuthorizedDebitPaymentUnknownMessage() throws Exception {
        Logger.logStep("BOS - Secure Forms - Stop PreAuthorized Debit Payment Unknown error message");
        Response response = stopPADPayment(getBody(ResponseType.UNKNOWN));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(stopPADPaymentUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.stopPADPayment);
    }

    /* * Step: Secure Forms : Stop PreAuthorized Debit Payment Malicious
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Secure Forms : Stop PreAuthorized Debit Payment Malicious")
    public void bosStopPreAuthorizedDebitPaymentMalicious() throws Exception {
        Logger.logStep("BOS - Secure Forms : Stop PreAuthorized Debit Payment Malicious");
        stopPreAuthorizedDebitPaymentMalicious();
    }
}

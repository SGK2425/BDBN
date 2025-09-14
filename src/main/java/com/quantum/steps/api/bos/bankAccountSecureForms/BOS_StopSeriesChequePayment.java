package com.quantum.steps.api.bos.bankAccountSecureForms;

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
import java.util.ArrayList;

public class BOS_StopSeriesChequePayment extends BOS_Base {
    private static final String stopSeriesChequePayment = getSchemaPath("bankAccountSecureForms", "stopSeriesChequePayment.json");
    private static final String stopSeriesChequePayment401Error = getSchemaPath("bankAccountSecureForms", "error401stopSeriesChequePayment.json");
    private static final String stopSeriesChequePayment400Error = getSchemaPath("bankAccountSecureForms", "error400stopSeriesChequePayment.json");
    private static final String stopSeriesChequePaymentUnknownError = getSchemaPath("bankAccountSecureForms", "errorUnknownStopSeriesChequePayment.json");


    /**
     * seriesCheckStopPayment call
     *
     * @param reqBody - response type tobe generated
     * @return
     * @throws Exception
     */
    private Response seriesCheckStopPayment(JSONObject reqBody) throws Exception {
        // URL to increase limit
        String url = String.format("%s%s", URL_Base, API.stopSeriesChequePayment);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();

        request = requestBuilder(Node.stopSeriesChequePayment, reqHdr, reqBody);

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

                BodyRq.put(Key.chequeFromNumber, "0001");
                BodyRq.put(Key.chequeToNumber, "0010");
                BodyRq.put(Key.seriesAmount, "300.00");
                BodyRq.put(Key.seriesPayeeName, "Bank of Montreal");
                BodyRq.put(Key.account, account);
                BodyRq.put(Key.referenceNumber, "");
                break;
            case ERROR400:
                break;
            case ERROR401:
                break;
            case UNKNOWN:
                break;
            default:
                break;
        }
        return BodyRq;
    }

    private void stopSeriesChequePaymentMalicious() throws Exception {
        JSONObject reqBody;
        String url = String.format("%s%s", URL_Base, API.stopSeriesChequePayment);
        Logger.logComment("Malicious test for: " + url);
        reqBody = getBody(ResponseType.SUCCESS);
        // setup initial objects for recursive call
        setJsonToBeParsedForMalicious(reqBody);
        setMaliciousJsons(new ArrayList<>());
        maliciousCallRecursive("", "", reqBody, 0, Method.POST, Node.stopSeriesChequePayment, url);
    }

    /**
     * Step: Bank Account Secure Forms - Stop Series Cheque Payment
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Secure Forms - Bank Secure Forms Stop Series Cheque Payment$")
    public void bosSecureFormsBankSecureFormsStopSeriesChequePayment() throws Exception {
        Logger.logStep("BOS - Secure Forms - Bank Secure Forms Stop Series Cheque Payment");
        Response response = seriesCheckStopPayment(getBody(ResponseType.SUCCESS));
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.stopSeriesChequePayment), response);
        // validate schema
        File successSchema = new File(stopSeriesChequePayment);
        assertStrictJSONSchema(response, successSchema, stopSeriesChequePayment);
    }

    /**
     * Step: Bank Account Secure Forms - Stop Series Cheque Payment unknown Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Stop Series Cheque Payment Unknown message$")
    public void bosSecureFormsStopSeriesChequePaymentUnknownMessage() throws Exception {
        Logger.logStep("BOS - Secure Forms - Bank Secure Forms Stop Series Cheque Payment Unknown Error");
        Response response = seriesCheckStopPayment(getBody(ResponseType.UNKNOWN));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(stopSeriesChequePaymentUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.stopSeriesChequePayment);
    }

    /* * Step: Secure Forms : Stop Series Cheque Payment Malicious
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Secure Forms : Stop Series Cheque Payment Malicious")
    public void bosStopSeriesChequePaymentMalicious() throws Exception {
        Logger.logStep("BOS - Secure Forms : Stop Series Cheque Payment Malicious");
        stopSeriesChequePaymentMalicious();
    }
}

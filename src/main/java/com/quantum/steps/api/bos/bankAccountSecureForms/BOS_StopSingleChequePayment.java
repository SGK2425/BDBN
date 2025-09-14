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

public class BOS_StopSingleChequePayment extends BOS_Base {
    private static final String stopSingleChequePayment = getSchemaPath("bankAccountSecureForms", "stopSingleChequePayment.json");
    private static final String stopSingleChequePayment401Error = getSchemaPath("bankAccountSecureForms", "error401stopSingleChequePayment.json");
    private static final String stopSingleChequePayment400Error = getSchemaPath("bankAccountSecureForms", "error400stopSingleChequePayment.json");
    private static final String stopSingleChequePaymentUnknownError = getSchemaPath("bankAccountSecureForms", "errorUnknownStopSingleChequePayment.json");


    /**
     * singleCheckStopPayment call
     *
     * @param reqBody - request body json
     * @return
     * @throws Exception
     */
    private Response singleCheckStopPayment(JSONObject reqBody) throws Exception {
        // URL to increase limit
        String url = String.format("%s%s", URL_Base, API.stopSingleChequePayment);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();

        request = requestBuilder(Node.stopSingleChequePayment, reqHdr, reqBody);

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

                BodyRq.put(Key.chequeDate, AutomationData.randomDataGenerator("strDate"));
                BodyRq.put(Key.account, account);
                BodyRq.put(Key.chequeNumber, "0003");
                BodyRq.put(Key.amount, "300.00");
                BodyRq.put(Key.unknownFlag, "off");
                BodyRq.put(Key.payeeName, "Bank of Montreal");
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

    private void stopSingleChequePaymentMalicious() throws Exception {
        JSONObject reqBody;
        String url = String.format("%s%s", URL_Base, API.stopSingleChequePayment);
        Logger.logComment("Malicious test for: " + url);
        reqBody = getBody(ResponseType.SUCCESS);
        // setup initial objects for recursive call
        setJsonToBeParsedForMalicious(reqBody);
        setMaliciousJsons(new ArrayList<>());
        maliciousCallRecursive("", "", reqBody, 0, Method.POST, Node.stopSingleChequePayment, url);
    }

    /**
     * Step: Bank Account Secure Forms - Stop Single Cheque Payment
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Secure Forms - Bank Secure Forms Stop Single Cheque Payment$")
    public void bosSecureFormsBankSecureFormsStopSingleChequePayment() throws Exception {
        Logger.logStep("BOS - Credit Card Secure Forms - Forms Investigate Bill Payment Unknown Error");
        Response response = singleCheckStopPayment(getBody(ResponseType.SUCCESS));
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.stopSingleChequePayment), response);
        // validate schema
        File successSchema = new File(stopSingleChequePayment);
        assertStrictJSONSchema(response, successSchema, API.stopSingleChequePayment);
    }

    /**
     * Step: Bank Account Secure Forms - Stop Single Cheque Payment Unknown Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Stop Single Cheque Payment Unknown message$")
    public void bosSecureFormsStopSingleChequePaymentUnknownMessage() throws Exception {
        Logger.logStep("BOS - Credit Card Secure Forms - Forms Investigate Bill Payment Unknown Error");
        Response response = singleCheckStopPayment(getBody(ResponseType.UNKNOWN));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(stopSingleChequePaymentUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.stopSingleChequePayment);
    }

    /* * Step: Secure Forms : Stop Single Cheque Payment Malicious
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Secure Forms : Stop Single Cheque Payment Malicious")
    public void bosSecureFormsStopSingleChequePaymentMalicious() throws Exception {
        Logger.logStep("BOS - Secure Forms : Stop Single Cheque Payment Malicious");
        stopSingleChequePaymentMalicious();
    }
}

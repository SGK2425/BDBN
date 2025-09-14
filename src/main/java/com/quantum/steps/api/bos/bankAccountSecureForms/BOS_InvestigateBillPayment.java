package com.quantum.steps.api.bos.bankAccountSecureForms;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.billPayment.BOS_InitPayBill;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

import java.io.File;
import java.util.ArrayList;

public class BOS_InvestigateBillPayment extends BOS_Base {

    private static final String investigateBillPayment = getSchemaPath("bankAccountSecureForms", "investigateBillPayment.json");
    private static final String investigateBillPayment401Error = getSchemaPath("bankAccountSecureForms", "error401InvestigateBillPayment.json");
    private static final String investigateBillPayment400Error = getSchemaPath("bankAccountSecureForms", "error400InvestigateBillPayment.json");
    private static final String investigateBillPaymentUnknownError = getSchemaPath("bankAccountSecureForms", "errorUnknownInvestigateBillPayment.json");


    /**
     * investigateBillPayment call
     *
     * @param reqBody - request Body json
     * @return
     * @throws Exception
     */
    private Response investigateBillPayment(JSONObject reqBody) throws Exception {
        // URL to increase limit
        String url = String.format("%s%s", URL_Base, API.investigateBillPayment);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();

        request = requestBuilder(Node.investigateBillPayment, reqHdr, reqBody);

        // Verify Credential Request
        response = sendRequest(request, Method.POST, url);
        response.getBody().prettyPeek();
        return response;
    }

    private JSONObject getBody(ResponseType whatBodyType) throws Exception {
        // Request Body
        JSONObject BodyRq = new JSONObject();
        JSONObject paidFrom = new JSONObject();
        JSONObject payee = new JSONObject();

        String chqAcct = getDataFromJson("actSummary", "Chequing");

        switch (whatBodyType) {
            case SUCCESS:
                paidFrom.put(Key.accountName, "Chequing");
                paidFrom.put(Key.accountNumber, chqAcct);

                payee.put(Key.accountName, "BMO IL DEPOSIT");
                payee.put(Key.accountNumber, "322323423");

                BodyRq.put(Key.paymentDate, AutomationData.randomDataGenerator("strDate"));
                BodyRq.put(Key.paidFrom, paidFrom);
                BodyRq.put(Key.paymentAmount, "250");
                BodyRq.put(Key.payee, payee);
                BodyRq.put(Key.purpose, "Overpayment made to Payee");
                BodyRq.put(Key.additionalDetails, "Some additional details");
                BodyRq.put(Key.reference, "");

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


    private void investigateBillPaymentMalicious() throws Exception {
        JSONObject reqBody;
        String url = String.format("%s%s", URL_Base, API.investigateBillPayment);
        Logger.logComment("Malicious test for: " + url);
        reqBody = getBody(ResponseType.SUCCESS);
        // setup initial objects for recursive call
        setJsonToBeParsedForMalicious(reqBody);
        setMaliciousJsons(new ArrayList<>());
        maliciousCallRecursive("", "", reqBody, 0, Method.POST, Node.investigateBillPayment, url);
    }

    /**
     * Step: Bank Account Secure Forms - Investigate Bill Payment
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Secure Forms - Bank Secure Forms Investigate Bill Payment$")
    public void bosSecureFormsBankSecureFormsInvestigateBillPayment() throws Exception {
        Logger.logStep("BOS - Credit Card Secure Forms - Forms Investigate Bill Payment");
        Response response = investigateBillPayment(getBody(ResponseType.SUCCESS));
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.investigateBillPayment), response);
        // validate schema
        File successSchema = new File(investigateBillPayment);
        assertStrictJSONSchema(response, successSchema, API.investigateBillPayment);
    }

    /**
     * Step: Bank Account Secure Forms - Investigate Bill Payment Unknown Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Investigate Bill Payment Unknown message$")
    public void bosSecureFormsInvestigateBillPaymentUnknownMessage() throws Exception {
        Logger.logStep("BOS - Credit Card Secure Forms - Forms Investigate Bill Payment Unknown Error");
        Response response = investigateBillPayment(getBody(ResponseType.UNKNOWN));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(investigateBillPaymentUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.initConsolidatedStatement);
    }

    /* * Step: Secure Forms : Investigate Bill Payment Malicious
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Secure Forms : Investigate Bill Payment Malicious")
    public void bosStopSingleChequePaymentMalicious() throws Exception {
        Logger.logStep("BOS - Secure Forms : Investigate Bill Payment Malicious");
        investigateBillPaymentMalicious();
    }
}

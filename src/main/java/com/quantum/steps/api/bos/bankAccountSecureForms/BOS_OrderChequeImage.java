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

public class BOS_OrderChequeImage extends BOS_Base {
    private static final String orderChequeImage = getSchemaPathWithFileName("orderChequeImage.json");
    private static final String orderChequeImage401Error = getSchemaPathWithFileName("error401.json");
    private static final String orderChequeImage400Error = getSchemaPathWithFileName("error400orderChequeImage.json");
    private static final String orderChequeImageUnknownError = getSchemaPathWithFileName("errorUnknown.json");


    /**
     * OrderChequeImage call
     *
     * @param body - body json file
     * @return
     * @throws Exception
     */
    private Response orderChequeImage(JSONObject body) throws Exception {
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.orderChequeImage);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();
        reqBody = body;

        request = requestBuilder(Node.orderChequeImage, reqHdr, reqBody);

        // Verify request
        response = sendRequest(request, Method.POST, url);
        response.getBody().prettyPeek();
        return response;
    }

    private JSONObject getBody(ResponseType whatBodyType) throws Exception {
        // Request Body
        JSONObject BodyRq = new JSONObject();
        String chequingAccount = AutomationData.getChequingAccount();

        JSONObject bankAcctTransaction = new JSONObject();
        JSONObject chequeImage = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                BodyRq.put(Key.accountIndex, chequingAccount);

                chequeImage.put(Key.keepThis, "undefined");
                chequeImage.put(Key.status, "undefined");

                bankAcctTransaction.put(Key.balance, "1000.00");
                bankAcctTransaction.put(Key.chequeImage, chequeImage);
                bankAcctTransaction.put(Key.cimgRef, "0000000000");
                bankAcctTransaction.put(Key.code, "CC");
                bankAcctTransaction.put(Key.descr, "TX NO");
                bankAcctTransaction.put(Key.txnAmount, "10.07");
                bankAcctTransaction.put(Key.txnDate, "1976-09-26");

                BodyRq.put(Key.bankAccountTransaction, bankAcctTransaction);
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

    private void bankSecureFormsOrderChequeImageMalicious() throws Exception {
        JSONObject reqBody;
        String url = String.format("%s%s", URL_Base, API.orderChequeImage);
        Logger.logComment("Malicious test for: " + url);
        reqBody = getBody(ResponseType.SUCCESS);
        // setup initial objects for recursive call
        setJsonToBeParsedForMalicious(reqBody);
        setMaliciousJsons(new ArrayList<>());
        maliciousCallRecursive("", "", reqBody, 0, Method.POST, Node.orderChequeImage, url);
    }

    /**
     * Step: Bank Account Secure Forms - Bank Secure Forms Order Cheque Image
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Secure Forms - Bank Secure Forms Order Cheque Image$")
    public void bosBankSecureFormsOrderChequeImage() throws Exception {
        Logger.logStep("BOS - Secure Forms - Bank Secure Forms Order Cheque Image");
        JSONObject body = this.getBody(ResponseType.SUCCESS);
        Response response = orderChequeImage(body);
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.orderChequeImage), response);
        // validate schema
        File successSchema = new File(orderChequeImage);
        assertStrictJSONSchema(response, successSchema, API.orderChequeImage);
    }

    /**
     * Step: Bank Account Secure Forms - Order Cheque Image Unknown Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Bank Secure Forms Order Cheque Image Unknown message$")
    public void bosBankSecureFormsOrderChequeImageUnknownMessage() throws Exception {
        Logger.logStep("BOS - Secure Forms - Bank Secure Forms Order Cheque Image Unknown Error");
        JSONObject body = this.getBody(ResponseType.UNKNOWN);
        Response response = orderChequeImage(body);
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(orderChequeImageUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.orderChequeImage);
    }

    /* * Step: Secure Forms : Bank Secure Forms Order Cheque Image  Malicious
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Secure Forms : Bank Secure Forms Order Cheque Image Malicious")
    public void bosBankSecureFormsOrderChequeImageMalicious() throws Exception {
        Logger.logStep("BOS - Secure Forms : Bank Secure Forms Order Cheque Image Malicious");
        bankSecureFormsOrderChequeImageMalicious();
    }
}

package com.quantum.steps.api.bos.creditCardSecureForms;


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

public class BOS_BalanceTransfer extends BOS_Base {

    private static final String balanceTransfer = getSchemaPath("creditCardSecureForms", "balanceTransfer.json");
    private static final String error401balanceTransfer = getSchemaPath("creditCardSecureForms", "error401balanceTransfer.json");
    private static final String error400balanceTransfer = getSchemaPath("creditCardSecureForms", "error400balanceTransfer.json");
    private static final String errorUnknownBalanceTransfer = getSchemaPath("creditCardSecureForms", "errorUnknownBalanceTransfer.json");

    /**
     * call to balance Transfer
     *
     * @param reqBody - requat body json
     * @return
     * @throws Exception
     */
    private Response balanceTransfer(JSONObject reqBody) throws Exception {
        // URL to increase limit
        String url = String.format("%s%s", URL_Base, API.balanceTrf);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();

        request = requestBuilder(Node.balanceTransfer, reqHdr, reqBody);

        // Verify request
        response = sendRequest(request, Method.POST, url);
        response.getBody().prettyPeek();
        return response;
    }

    private JSONObject getBody(ResponseType whatBodyType) throws Exception {
        // Request Body
        JSONObject BodyRq = new JSONObject();
        ArrayList<JSONObject> accountTransferDetails = new ArrayList<>();
        JSONObject jsonAccountTransferDetails = new JSONObject();

        switch (whatBodyType) {
            case SUCCESS:
                BodyRq.put(Key.cardNumber, AutomationData.getCardNumber());
                jsonAccountTransferDetails.put(Key.accountNumber, AutomationData.getCardNumber());
                jsonAccountTransferDetails.put(Key.accountName, "MasterCard");
                jsonAccountTransferDetails.put(Key.amount, "500");
                accountTransferDetails.add(jsonAccountTransferDetails);
                BodyRq.put(Key.accountTransferDetails, accountTransferDetails);
                break;
            case ERROR400:
                break;
            case ERROR401:
                break;
            case UNKNOWN:
                // force error
                BodyRq = null;
                break;
            default:
                break;

        }
        return BodyRq;
    }

    /**
     * Step: Credit Card Secure Forms -  Balance Transfer
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Secure Forms - Balance transfer$")
    public void bosSecureFormsBalanceTransfer() throws Exception {
        Logger.logStep("BOS - Credit Card Secure Forms - Balance Transfer");
        Response response = balanceTransfer(getBody(ResponseType.SUCCESS));
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.balanceTransfer), response);
        // validate schema
        File successSchema = new File(balanceTransfer);
        assertStrictJSONSchema(response, successSchema, API.balanceTrf);
    }

    /**
     * Step: Credit Card Secure Forms -  Balance Transfer Unknown Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Balance transfer Unknown error message$")
    public void bosSecureFormsBalanceTransferUnknownErrorMessage() throws Exception {
        Logger.logStep("BOS - Credit Card Secure Forms -  Balance Transfer Unknown Error");
        Response response = balanceTransfer(getBody(ResponseType.UNKNOWN));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(errorUnknownBalanceTransfer);
        assertStrictJSONSchema(response, errorUnknownSchema, API.balanceTrf);
    }
}

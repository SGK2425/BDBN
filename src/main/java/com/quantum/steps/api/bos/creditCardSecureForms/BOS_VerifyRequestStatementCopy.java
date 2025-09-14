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

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class BOS_VerifyRequestStatementCopy extends BOS_Base {

    private static final String verifyRequestStatementCopy =
            getSchemaPath("creditCardSecureForms", "verifyRequestStatementCopy.json");
    private static final String error400verifyRequestStatementCopy =
            getSchemaPath("creditCardSecureForms", "error400verifyRequestStatementCopy.json");
    private static final String unknownErrorVerifyRequestStatementCopy =
            getSchemaPath("creditCardSecureForms", "errorUnknownRequestStatementCopy.json");

    /**
     * BOS API - Verify Request Statement Copy
     *
     * @return response
     * @throws Exception
     */
    private Response verifyRequestStatementCopy(JSONObject reqBody) throws Exception {
        // URL to increase limit
        String url = String.format("%s%s", URL_Base, API.verifyRequestStatementCopy);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();
        request = requestBuilder(Node.verifyRequestStatementCopy, reqHdr, reqBody);

        // Verify request
        response = sendRequest(request, Method.POST, url);
        response.getBody().prettyPeek();
        return response;
    }

    private JSONObject getBody(ResponseType whatBodyType) throws Exception {
        // Request Body
        Logger.logAction("BOS - Verify Request Statement Copy Check");
        Response response;
        RequestSpecification request = getRequestHeader();

        // URL to Verify Request Statement Copy check
        String url = String.format("%s%s", URL_Base, API.verifyRequestStatementCopy);
        Logger.logComment(url);

        // Set Cookies
        request.cookies(getCookies());

        // Request Header
        JSONObject HdrRq = getHdrRq();

        // Request Body
        JSONObject BodyRq = new JSONObject();

        switch (whatBodyType) {
            case SUCCESS:
                JSONObject statementDatesJSON = new JSONObject();
                statementDatesJSON.put(Key.statementYear,"2020");
                String month = String.valueOf(AutomationData.getFakeData().number().numberBetween(1,12));
                if (month.length()==1){
                    month = "0" + month;
                } else {
                    month = "" +month;
                }
                statementDatesJSON.put(Key.statementMonth,month);
                List<JSONObject> statementDatesList = new ArrayList<>();
                statementDatesList.add(statementDatesJSON);

                BodyRq.put(Key.accountIndex, getAcctIndexForAccount(AutomationData.ACCT_CATEGORY.CREDITCARD, formatAccount(AutomationData.ACCT_CATEGORY.CREDITCARD,AutomationData.getFirstVisaCard())));
                BodyRq.put(Key.feeAmount, String.valueOf(AutomationData.getFakeData().number().randomDouble(2,1,30)));
                BodyRq.put(Key.rscType, "INDIVIDUAL");
                BodyRq.put(Key.statementDates, statementDatesList);
                BodyRq.put(Key.statementAddressType,"HOME");
                BodyRq.put(Key.statementAddress,AutomationData.getFakeData().address().streetAddress());

                JSONObject requestStatementCopyRq = new JSONObject();
                requestStatementCopyRq.put(BOS_Base.HdrRq, HdrRq);
                requestStatementCopyRq.put(BOS_Base.BodyRq, BodyRq);
                break;
            case ERROR400:
                break;
            case ERROR401:
                break;
            case UNKNOWN:
                BodyRq.put(Key.cardNumber, "abcde");
                break;
            default:
                break;
        }

        return BodyRq;
    }

    private void verifyRequestStatementCopyMalicious() throws Exception {
        JSONObject reqBody;
        String url = String.format("%s%s", URL_Base, API.verifyRequestStatementCopy);
        Logger.logComment("Malicious test for: " + url);
        reqBody = getBody(ResponseType.SUCCESS);
        maliciousCall(url, reqBody, Method.POST, Node.verifyRequestStatementCopy);
    }

    /**
     * Step: Secure Forms : Verify Request Statement Copy Check
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Secure Forms : Verify Request Statement Copy")
    public Response bosVerifyRequestStatementCopy() throws Exception {
        Logger.logStep("BOS - Secure Forms : Verify Request Statement Copy Check");
        Response response = verifyRequestStatementCopy(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.verifyRequestStatementCopy), response);
        // validate schema
        File verifyRequestStatementCopySchema = new File(verifyRequestStatementCopy);
        assertStrictJSONSchema(response, verifyRequestStatementCopySchema, API.verifyRequestStatementCopy);
        return response;
    }

    /* * Step: Secure Forms : Verify Request Statement Copy Check
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Secure Forms : Verify Request Statement Copy Invalid Card")
    public Response bosVerifyRequestStatementCopyUnknownError() throws Exception {
        Logger.logStep("OS - Secure Forms : Verify Request Statement Copy Invalid Card Check");
        Response response = verifyRequestStatementCopy(getBody(ResponseType.UNKNOWN));
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File verifyRequestStatementCopyErrorUnknownSchema = new File(unknownErrorVerifyRequestStatementCopy);
        assertStrictJSONSchema(response, verifyRequestStatementCopyErrorUnknownSchema, API.verifyRequestStatementCopy);
        return response;
    }

    /* * Step: Secure Forms : Verify Request Statement Copy Malicious
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Secure Forms : Verify Request Statement Copy Malicious")
    public void bosVerifyRequestStatementCopyMalicious() throws Exception {
        Logger.logStep("BOS - Secure Forms : Verify Request Statement Copy Malicious");
        verifyRequestStatementCopyMalicious();
    }
}

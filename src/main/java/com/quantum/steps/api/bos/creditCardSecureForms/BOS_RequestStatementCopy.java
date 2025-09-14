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
import java.util.List;

public class BOS_RequestStatementCopy extends BOS_Base {

    private static final String requestStatementCopy =
            getSchemaPath("creditCardSecureForms", "requestStatementCopy.json");
    private static final String error400requestStatementCopy =
            getSchemaPath("creditCardSecureForms", "error400requestStatementCopy.json");
    private static final String unknownErrorRequestStatementCopy =
            getSchemaPath("creditCardSecureForms", "errorUnknownRequestStatementCopy.json");

    /**
     * BOS API - Request Statement Copy
     *
     * @return response
     * @throws Exception
     */
    private Response requestStatementCopy(JSONObject reqBody) throws Exception {
        // URL to increase limit
        String url = String.format("%s%s", URL_Base, API.requestStatementCopy);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();
        request = requestBuilder(Node.requestStatementCopy, reqHdr, reqBody);

        // Verify request
        response = sendRequest(request, Method.POST, url);
        response.getBody().prettyPeek();
        return response;
    }

    private JSONObject getBody(ResponseType whatBodyType) throws Exception {
        // Request Body
        Logger.logAction("BOS - Request Statement Copy Check");
        Response response;
        RequestSpecification request = getRequestHeader();

        // URL to request Statement Copy check
        String url = String.format("%s%s", URL_Base, API.requestStatementCopy);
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

    private void requestStatementCopyMalicious() throws Exception {
        JSONObject reqBody;
        String url = String.format("%s%s", URL_Base, API.requestStatementCopy);
        Logger.logComment("Malicious test for: " + url);
        reqBody = getBody(ResponseType.SUCCESS);
        // setup initial objects for recursive call
        setJsonToBeParsedForMalicious(reqBody);
        setMaliciousJsons(new ArrayList<>());
        maliciousCallRecursive("", "", reqBody, 0, Method.POST, Node.requestStatementCopy, url);
    }

    /**
     * Step: Secure Forms : Request Statement Copy Check
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Secure Forms : Request Statement Copy")
    public Response bosRequestStatementCopy() throws Exception {
        Logger.logStep("BOS - Secure Forms : Request Statement Copy Check");
        Response response = requestStatementCopy(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.requestStatementCopy), response);

        // validate schema
        File requestStatementCopySchema = new File(requestStatementCopy);
        assertStrictJSONSchema(response, requestStatementCopySchema, API.requestStatementCopy);
        return response;
    }

     /* * Step: Secure Forms : Request Statement Copy Check
     *
             * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Secure Forms : Request Statement Copy Invalid Card")
    public Response bosRequestStatementCopyUnknownError() throws Exception {
        Logger.logStep("OS - Secure Forms : Request Statement Copy Invalid Card Check");
        Response response = requestStatementCopy(getBody(ResponseType.UNKNOWN));
        assertBOSCall(getResponseNode(Node.unKnown), response,"Error");
        // validate schema
        File requestStatementCopyErrorUnknownSchema = new File(unknownErrorRequestStatementCopy);
        assertStrictJSONSchema(response, requestStatementCopyErrorUnknownSchema, API.requestStatementCopy);
        return response;
    }

    /* * Step: Secure Forms : Request Statement Copy Malicious
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Secure Forms : Request Statement Copy Malicious")
    public void bosRequestStatementCopyMalicious() throws Exception {
        Logger.logStep("BOS - Secure Forms : Request Statement Copy Malicious");
        requestStatementCopyMalicious();
    }
}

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

public class BOS_ConsolidateStatement extends BOS_Base {

    private static final String consolidateStatement = getSchemaPath("bankAccountSecureForms", "consolidateStatement.json");
    private static final String error401consolidateStatement = getSchemaPath("bankAccountSecureForms", "error401consolidateStatement.json");
    private static final String error400consolidateStatement = getSchemaPath("bankAccountSecureForms", "error400consolidateStatement.json");
    private static final String errorUnknownConsolidateStatement = getSchemaPath("bankAccountSecureForms", "errorUnknownConsolidatedStatement.json");


    /**
     * consolidateStatement call
     *
     * @param reqBody - req body json
     * @return
     * @throws Exception
     */
    private Response consolidateStatement(JSONObject reqBody) throws Exception {
        // URL to increase limit
        String url = String.format("%s%s", URL_Base, API.consolidateStatement);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();
        request = requestBuilder(Node.consolidatedStatement, reqHdr, reqBody);

        // Verify request
        response = sendRequest(request, Method.POST, url);
        response.getBody().prettyPeek();
        return response;
    }

    private JSONObject getBody(ResponseType whatBodyType) throws Exception {
        // Request Body
        JSONObject BodyRq = new JSONObject();
        ArrayList<JSONObject> selectedAccount = new ArrayList<>();
        JSONObject mainAccount = new JSONObject();
        JSONObject tempSelectedAccount = new JSONObject();

        String chequingAcct = getDataFromJson("actSummary", "Chequing");
        String dinnersAcct = getDataFromJson("actSummary", "dinersClub");
        String savingsAcct = getDataFromJson("actSummary", "premiumRateSavings");


        switch (whatBodyType) {
            case SUCCESS:
                // build main acct
                mainAccount.put(Key.accountNumber, chequingAcct);
                mainAccount.put(Key.accountName, "Chequing");
                BodyRq.put(Key.mainAccount, mainAccount);
                // build array of other selected accounts
                tempSelectedAccount.put(Key.accountName, "Savings");
                tempSelectedAccount.put(Key.accountNumber, savingsAcct);
                selectedAccount.add(tempSelectedAccount);
                //reset to add again
                tempSelectedAccount = new JSONObject();
                tempSelectedAccount.put(Key.accountName, "Mastercard");
                tempSelectedAccount.put(Key.accountNumber, dinnersAcct);
                selectedAccount.add(tempSelectedAccount);
                BodyRq.put(Key.selectedAccount, selectedAccount);
                BodyRq.put(Key.referenceNumber, "");
                break;
            case ERROR400:
                BodyRq.put(Key.mainAccount, mainAccount);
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

    private void stopConsolidateStatementMalicious() throws Exception {
        JSONObject reqBody;
        String url = String.format("%s%s", URL_Base, API.consolidateStatement);
        Logger.logComment("Malicious test for: " + url);
        reqBody = getBody(ResponseType.SUCCESS);
        // setup initial objects for recursive call
        setJsonToBeParsedForMalicious(reqBody);
        setMaliciousJsons(new ArrayList<>());
        maliciousCallRecursive("", "", reqBody, 0, Method.POST, Node.consolidatedStatement, url);
    }

    /**
     * Step: Bank Account Secure Forms -  Consolidate Statement
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Secure Forms - Bank Secure Forms Consolidate Statement$")
    public void bosSecureFormsBankSecureFormsConsolidateStatement() throws Exception {
        Logger.logStep("BOS - Credit Card Secure Forms - Consolidate Statement");
        Response response = consolidateStatement(getBody(ResponseType.SUCCESS));
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.consolidatedStatement), response);
        // validate schema
        File successSchema = new File(consolidateStatement);
        assertStrictJSONSchema(response, successSchema, API.consolidateStatement);
    }

    /**
     * Step: Bank Account Secure Forms -  Consolidate Statement unknown Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Consolidate Statement Unknown message$")
    public void bosSecureFormsConsolidateStatementUnknownMessage() throws Exception {
        Logger.logStep("BOS - Credit Card Secure Forms - Init Consolidate Statement Unknown Error");
        Response response = consolidateStatement(getBody(ResponseType.UNKNOWN));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(errorUnknownConsolidateStatement);
        assertStrictJSONSchema(response, errorUnknownSchema, API.consolidateStatement);
    }

    /**
     * Step: Bank Account Secure Forms -  Consolidate Statement 400 Error Message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Consolidate Statement \"400\" message$")
    public void bosSecureFormsConsolidateStatementMessage() throws Exception {
        Logger.logStep("BOS - Credit Card Secure Forms - Init Consolidate Statement 400 Error Message");
        Response response = consolidateStatement(getBody(ResponseType.ERROR400));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.consolidatedStatement), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(error400consolidateStatement);
        assertStrictJSONSchema(response, errorUnknownSchema, API.consolidateStatement);
    }

    /* * Step: Secure Forms : Consolidate Statement Malicious
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Secure Forms : Consolidate Statement Malicious")
    public void bosConsolidateStatementMalicious() throws Exception {
        Logger.logStep("BOS - Secure Forms : Consolidate Statement Malicious");
        stopConsolidateStatementMalicious();
    }
}

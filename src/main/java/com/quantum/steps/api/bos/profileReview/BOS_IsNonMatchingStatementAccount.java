package com.quantum.steps.api.bos.profileReview;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.chs.osfi.customerEvent.CustomerEvent_API;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

import java.io.File;


public class BOS_IsNonMatchingStatementAccount extends BOS_Base {

    private static String isNonMatchingStatementAccount = getSchemaPathWithFileName("isNonMatchingStatementAccount.json");


    /**
     * Is Non matching statement Account check
     *
     * @param body - generated body
     * @return
     * @throws Exception
     */
    private Response getIsNonMatchingStatementAccount(JSONObject body) throws Exception {
        // URL to profile
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.isNonMatchingStatementAccount);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();

        request = requestBuilder(Node.isNonMatchingStatementAccount, reqHdr, body);

        // Verify request
        response = sendRequest(request, Method.POST, url);
        response.getBody().prettyPeek();
        return response;
    }


    private JSONObject getBody(ResponseType whatBodyType) throws Exception {
        // Request Body
        //selectedAccountsArray Holds the parent objects
        JSONObject selectedAccountsArray = new JSONObject();
        // BodyRq returns the final JSON object.
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                // As of now number is taking any values there is no validation to check given number is valid or not.
                //TODO:Going forward, Need to get accountNumber from profileV2 api
                selectedAccountsArray.put(Key.number, "1");
                selectedAccountsArray.put(Key.subCategory, "string");
                selectedAccountsArray.put(Key.accountSelection, true);
                selectedAccountsArray.put(Key.description, "string");
                selectedAccountsArray.put(Key.index, 1);
                selectedAccountsArray.put(Key.category, "string");
                //Adding selectedAccountsArray object into JSONArray.
                JSONArray accountListArray = new JSONArray();
                accountListArray.add(selectedAccountsArray);
                // Adding accountListArray into BodyRq and return it.
                BodyRq.put(Node.selectedAccounts, accountListArray);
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
     * Step: Is Non matching statement Account check Success message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Is Non Matching Statement Account - Success message$")
    public void bosIsNonMatchingStatementAccount() throws Exception {
        Logger.logStep("BOS - Is Eligible Address Dialog - Success message");
        Response response = getIsNonMatchingStatementAccount(getBody(ResponseType.SUCCESS));
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.isNonMatchingStatementAccount), response);
        // validate schema
        File responseSchema = new File(isNonMatchingStatementAccount);
        assertStrictJSONSchema(response, responseSchema, API.isNonMatchingStatementAccount);
    }


    /**
     * Step: Is Non matching statement Account check Unknown Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Is Non Matching Statement Account - Unknown message$")
    public void bosIsNonMatchingStatementAccountUnknownMessage() throws Exception {
        Logger.logStep("BOS - Is Eligible Address Dialog - Unknown message");
        Response response = getIsNonMatchingStatementAccount(getBody(ResponseType.UNKNOWN));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(bosErrorUnknown);
        assertStrictJSONSchema(response, errorUnknownSchema, API.isNonMatchingStatementAccount);
    }

}

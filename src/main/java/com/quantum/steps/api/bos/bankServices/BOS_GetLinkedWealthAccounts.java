package com.quantum.steps.api.bos.bankServices;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;
import org.testng.Assert;

import java.io.File;
import java.util.List;
import java.util.Map;


public class BOS_GetLinkedWealthAccounts extends BOS_Base {

    private static ThreadLocal<Response> linkedWealthAccountsResponse = new ThreadLocal<>();

    /**
     * Set Linked Wealth Accounts Response globally so it can be used later
     *
     * @param response Verify getLinkedWealthAccounts response
     * @throws Exception
     */
    public static void setLinkedWealthAccountsResponse(Response response) {
        linkedWealthAccountsResponse.set(response);
    }

    /**
     * Get Linked Wealth Accounts Response globally so it can be used later
     *
     * @return  getLinkedWealthAccounts response
     * @throws Exception
     */
    public static Response getLinkedWealthAccountsResponse() {
        return linkedWealthAccountsResponse.get();
    }

    /**
     * Get Linked Wealth Accounts -> Accounts
     *
     * @return MAP of linkedWealthAccounts Information List
     * @throws Exception
     */
    public static List<Map> getLinkedWealthAccounts() throws Exception {
        Assert.assertNotNull(getLinkedWealthAccountsResponse(), String.format("Get Linked Wealth Accounts Response is null"));
        List<Map> linkedWealthAccounts = getLinkedWealthAccountsResponse().jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.getLinkedWealthAccounts), BodyRs, Key.accounts));
        Logger.logComment(String.format("Account list %s", linkedWealthAccounts));
        return linkedWealthAccounts;
    }

    /**
     * call to getLinkedWealthAccounts
     *
     * @param body - generated body
     * @return
     * @throws Exception
     */
    public static Response getLinkedWealthAccountsInfo(JSONObject body) throws Exception {
        // URL to Linked Accounts
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.getLinkedWealthAccounts);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();

        request = requestBuilder(Node.getLinkedWealthAccounts, reqHdr, body);

        // Verify request
        response = sendRequest(request, Method.POST, url);
        response.getBody().prettyPeek();
        return response;
    }


    private JSONObject getBody(ResponseType whatBodyType) throws Exception {
        // Request Body
        JSONObject BodyRq = new JSONObject();

        switch (whatBodyType) {
            case SUCCESS:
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
     * Step: Get Linked Wealth Accounts Success message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Get Linked Wealth Accounts - Success message$")
    public void bosGetLinkedAccounts() throws Exception {
        Logger.logStep("BOS - Get Linked Accounts");
        Response response = getLinkedWealthAccountsInfo(getBody(ResponseType.SUCCESS));
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.getLinkedWealthAccounts), response);
        //Setting response to setLinkedAccountResponse
        setLinkedWealthAccountsResponse(response);
    }

    /**
     * Step: Get Linked Accounts Unknown Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Get Linked Wealth Accounts - Unknown message$")
    public void bosGetLinkedAccountsUnknownMessage() throws Exception {
        Logger.logStep("BOS - Get Linked Accounts - Unknown message");
        Response response = getLinkedWealthAccountsInfo(getBody(ResponseType.UNKNOWN));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(bosErrorUnknown);
        assertStrictJSONSchema(response, errorUnknownSchema, API.getLinkedWealthAccounts);
    }
}

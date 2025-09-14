package com.quantum.steps.api.bos.bankServices;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.locale.LocaleWeb;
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
import java.util.*;


public class BOS_GetLinkedAccounts extends BOS_Base {

    private static ThreadLocal<Response> linkedAccountsResponse = new ThreadLocal<>();

    /**
     * Set Linked Accounts Response globally so it can be used later
     *
     * @param response Verify getLinkedAccounts response
     * @throws Exception
     */
    public static void setLinkedAccountsResponse(Response response) {
        linkedAccountsResponse.set(response);
    }

    /**
     * Get Linked Accounts Response globally so it can be used later
     *
     * @return getLinkedAccounts response
     * @throws Exception
     */
    public static Response getLinkedAccountsResponse() {
        return linkedAccountsResponse.get();
    }

    /**
     * Get Linked Accounts -> Accounts
     *
     * @return MAP of linkedAccounts Information List
     * @throws Exception
     */
    public static List<Map> getLinkedAccounts() throws Exception {
        Assert.assertNotNull(getLinkedAccountsResponse(), String.format("Get Linked Accounts Response is null"));
        List<Map> linkedAccounts = getLinkedAccountsResponse().jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.getLinkedAccounts), BodyRs, Key.accounts));
        Logger.logComment(String.format("Account list %s", linkedAccounts));
        return linkedAccounts;
    }

    /**
     * call to profile
     *
     * @param body - generated body
     * @return
     * @throws Exception
     */
    public static Response getLinkedAccountsInfo(JSONObject body) throws Exception {
        // URL to Linked Accounts
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.getLinkedAccounts);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();

        request = requestBuilder(Node.getLinkedAccounts, reqHdr, body);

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
     * return a list of potential accounts to be linked
     *
     * @return
     * @throws Exception
     */
    public static List<String> stringQualifiedLinkAccountsList() throws Exception {
        List<String> linkAccountsList = new ArrayList<>();
        Response response = getLinkedAccountsResponse();
        List<String> actTypesToNotBeLinked = Arrays.asList(LocaleWeb.LinkBankAccountsToDebitCard.linkBAToDebitCardToNotBeLinked);
        List<HashMap> linkAccounts = response.jsonPath()
                .getList(String.format("%s.%s.%s", getResponseNode(Node.getLinkedAccounts),
                        BodyRs, Key.qualifiedLinkedAccounts));
        linkAccounts.stream().forEach(accountInfo -> {
            String acctNumber = accountInfo.get("accountNumber").toString()
                    .replaceAll("-", "").replaceAll("\\s", "");
            String acctType = accountInfo.get("accountType").toString().replaceAll("&nbsp;", " ");
            if (!actTypesToNotBeLinked.contains(acctType))
                linkAccountsList.add(accountInfo.get("accountType").toString().replaceAll("&nbsp;", " ") + " " +
                        acctNumber.substring(acctNumber.length() - 4, acctNumber.length()));
        });
        return linkAccountsList;
    }

    /**
     * return a list of accounts already linked
     *
     * @return
     * @throws Exception
     */
    public static List<String> stringLinkedAccountsList() throws Exception {
        List<String> linkAccountsList = new ArrayList<>();
        Response response = getLinkedAccountsResponse();
        List<HashMap> linkAccounts = response.jsonPath()
                .getList(String.format("%s.%s.%s", getResponseNode(Node.getLinkedAccounts),
                        BodyRs, Key.linkedAccounts));
        linkAccounts.stream().forEach(accountInfo -> {
            String acctNumber = accountInfo.get("accountNumber").toString()
                    .replaceAll("", "").replaceAll("\\s", "");
            linkAccountsList.add(accountInfo.get("accountPosition").toString() + "|" + acctNumber);
        });
        return linkAccountsList;
    }

    /**
     * Step: Get Linked Accounts Success message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Get Linked Accounts - Success message$")
    public void bosGetLinkedWealthAccounts() throws Exception {
        Logger.logStep("BOS - Get Linked Accounts");
        Response response = getLinkedAccountsInfo(getBody(ResponseType.SUCCESS));
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.getLinkedAccounts), response);
        //Setting response to setLinkedAccountResponse
        setLinkedAccountsResponse(response);
    }

    /**
     * Step: Get Linked Accounts Unknown Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Get Linked Accounts - Unknown message$")
    public void bosGetLinkedWealthAccountsUnknownMessage() throws Exception {
        Logger.logStep("BOS - Get Linked Accounts - Unknown message");
        Response response = getLinkedAccountsInfo(getBody(ResponseType.UNKNOWN));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(bosErrorUnknown);
        assertStrictJSONSchema(response, errorUnknownSchema, API.getLinkedAccounts);
    }
}

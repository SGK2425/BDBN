package com.quantum.steps.api.bos.bankAccountsDetailsHistory;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.accountSummary.BOS_GetMyAccountSummary;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;
import org.testng.Assert;

import java.util.Map;

import static com.quantum.steps.AutomationData.RE_TRY_3;


public class BOS_GetBAAccountDetails extends BOS_Base {
    static ThreadLocal<Response> baAccountDetailsResponse = new ThreadLocal<>();
    private static String filterFromDate = "1975-10-29";
    private static String filterToDate = "1975-11-28";
    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API Get BA Account Details
     *
     * @return response
     * @throws Exception
     */
    public static Response getBAAccountDetails(JSONObject body) throws Exception {
        Logger.logAction("BOS - Get BA Account Details");
        // URL Get BA Account Details
        String url = String.format("%s%s", URL_Base, BOS_Base.API.getBAAccountDetails);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(BOS_Base.Node.baAccountDetails, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        setBAAccountDetailsResponse(response);
        return response;
    }

    private static JSONObject getBody(BOS_Base.ResponseType whatBodyType) throws Exception {
        //Get Bank Accounts Index for the Customer
        String acctNumber = AutomationData.getChequingAccount();
        String acctFormatted = BOS_Base.formatAccount(AutomationData.ACCT_CATEGORY.BANKACCOUNTS, acctNumber);
        int index = BOS_GetMyAccountSummary.getAcctIndexForAccount(AutomationData.ACCT_CATEGORY.BANKACCOUNTS, acctNumber);
        Assert.assertTrue(index >= 0, "Linked card not found in the account Summary");
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                BodyRq.put(BOS_Base.Key.accountIndex, String.valueOf(index));
                BodyRq.put(Key.filterFromDate, filterFromDate);
                BodyRq.put(Key.filterToDate, filterToDate);
                BodyRq.put(BOS_Base.Key.limitNoTxns, "1500");
                return BodyRq;
            default:
                break;
        }
        return null;
    }

    /*
     **************************************** Step Methods ****************************************
     * public methods that call the individual API's above and perform validation / logic based on step requirement
     */

    /**
     * Step: Bank Accounts Details History : Get BA Account Details
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Bank Accouts Details History : Get BA Account Details")
    public static Response bosGetBankAccountsDetails() throws Exception {
        Logger.logStep("BOS - Bank Accounts Details History : Get BA Account Details");
        Response response = null;
        for (int i = 0; i < RE_TRY_3; i++) {
            response = getBAAccountDetails(getBody(BOS_Base.ResponseType.SUCCESS));
            String callStatus = response.jsonPath().getString(String.format("%s.%s.callStatus", getResponseNode(BOS_Base.Node.getBAAccountDetails), HdrRs));
            if (callStatus.trim().equalsIgnoreCase(Success)) {
                break;
            }
            Logger.logWarning(String.format("BOS - Credit Card Details History : Get CC Account Details Retrying '%s' time", i));
        }
        assertBOSCallSuccess(getResponseNode(BOS_Base.Node.getBAAccountDetails), response);
        setBAAccountDetailsResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set BA Account Details Response globally so it can be used later
     *
     * @param response original BA Account Details response whenever the Get BA Account Details API call is being made
     * @throws Exception
     */
    public static void setBAAccountDetailsResponse(Response response) {
        baAccountDetailsResponse.set(response);
    }

    /**
     * Get BA Account Details Response globally so it can be used later
     *
     * @return original BA Account Details Response
     * @throws Exception
     */
    public static Response getBAAccountDetailsResponse() {
        return baAccountDetailsResponse.get();
    }

    /**
     * Get Bank Accounts Details Map
     *
     * @return Map Object of BankAccountsDetails
     * @throws Exception
     */

    public static Map getBADetailsMap() throws Exception {
        bosGetBankAccountsDetails();
        Map baDetailsMap = getBAAccountDetailsResponse().jsonPath().getMap(String.format("%s.%s.%s", getResponseNode(BOS_Base.Node.getBAAccountDetails), BodyRs, Key.baDetails));
        return baDetailsMap;
    }

}

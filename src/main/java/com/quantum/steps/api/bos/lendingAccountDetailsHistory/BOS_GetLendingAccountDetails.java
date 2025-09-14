package com.quantum.steps.api.bos.lendingAccountDetailsHistory;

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

public class BOS_GetLendingAccountDetails extends BOS_Base {

    static ThreadLocal<Response> lendingAccountDetailsResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */
    /**
     * BOS API Get Lending Account Details
     *
     * @return response
     * @throws Exception
     */
    public static Response getLendingAccountDetails(JSONObject body) throws Exception {
        Logger.logAction("BOS - Get Lending Account Details");
        // URL Get Lending  Account Details
        String url = String.format("%s%s", URL_Base, API.getLendingAccountDetails);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.lendingAccountDetails, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        setLendingAccountDetailsResponse(response);
        return response;
    }

    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        //Get Lending  Index for the Customer
        String creditCardNumber = AutomationData.getLinkedCardNumberToClick();
        int index = BOS_GetMyAccountSummary.getCreditCardAccountIndex(creditCardNumber);
        Assert.assertTrue(index>=0,"Account not found in the account Summary");
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                BodyRq.put(Key.accountIndex,String.valueOf(index));
                BodyRq.put(Key.filter,"Unbilled");
                BodyRq.put(Key.limitNoTxns,"1500");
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
     * Step: LOC Account Details History : Get LOC Account Details
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Lending Account Details History : Get Lending Account Details")
    public static Response bosGetLendingAcountDetails() throws Exception {
        Logger.logStep("BOS - Lending Account Details History : Get Lending Account Details");
        Response response = null;
        for (int i =0 ; i<RE_TRY_3;i++) {
            response = getLendingAccountDetails(getBody(ResponseType.SUCCESS));
            String callStatus = response.jsonPath().getString(String.format("%s.%s.callStatus", getResponseNode(Node.getLendingAccountDetails), HdrRs));
            if (callStatus.trim().equalsIgnoreCase(Success)) {
                break;
            }
            Logger.logWarning(String.format("BOS - Credit Card Details History : Get CC Account Details Retrying '%s' time",i));
        }
        assertBOSCallSuccess(getResponseNode(Node.getLendingAccountDetails), response);
        setLendingAccountDetailsResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Lending Account Details Response globally so it can be used later
     *
     * @param response original Lending Account Details response
     * @throws Exception
     */
    public static void setLendingAccountDetailsResponse(Response response) {
        lendingAccountDetailsResponse.set(response);
    }

    /**
     * Get Lending Account Details Response globally so it can be used later
     *
     * @return original Lending Account Details Response
     * @throws Exception
     */
    public static Response getLendingAccountDetailsResponse() {
        return lendingAccountDetailsResponse.get();
    }

    /**
     * Get Lending Account Details Map
     * @return Map Object of creditCardDetails
     * @throws Exception
     */

    public static Map getLendingDetailsMap() throws Exception {
        bosGetLendingAcountDetails();
        Map lendingDetailsMap = getLendingAccountDetailsResponse().jsonPath().getMap(String.format("%s.%s.%s", getResponseNode(Node.getLendingAccountDetails), BodyRs, Key.lendingAcctDetails));
        return lendingDetailsMap;
    }

}

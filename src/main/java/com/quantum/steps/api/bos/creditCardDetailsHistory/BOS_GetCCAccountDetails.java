/**
 * Holds Methods for BOS API's - Credit Card Details History- Get CC Account Details
 * Created by Vivek Gupta on 2021-06-04
 */
package com.quantum.steps.api.bos.creditCardDetailsHistory;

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

public class BOS_GetCCAccountDetails extends BOS_Base {

    static ThreadLocal<Response> ccAccountDetailsResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */
    /**
     * BOS API Get CC Account Details
     *
     * @return response
     * @throws Exception
     */
    public static Response getCCAccountDetails(JSONObject body) throws Exception {
        Logger.logAction("BOS - Get CC Account Details");
         // URL Get CC Account Details
        String url = String.format("%s%s", URL_Base, API.getCCAccountDetails);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.ccAccountDetails, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        setCcAccountDetailsResponse(response);
        return response;
    }

    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        //Get Credit Card Index for the Customer
        String creditCardNumber = AutomationData.getLinkedCardNumberToClick();
        int index = BOS_GetMyAccountSummary.getCreditCardAccountIndex(creditCardNumber);
        Assert.assertTrue(index>=0,"Linked card not found in the account Summary");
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
     * Step: Credit Card Details History : Get CC Account Details
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Credit Card Details History : Get CC Account Details")
    public static Response bosGetCCAcountDetails() throws Exception {
        Logger.logStep("BOS - Credit Card Details History : Get CC Account Details");
        Response response = null;
        for (int i =0 ; i<RE_TRY_3;i++) {
            response = getCCAccountDetails(getBody(ResponseType.SUCCESS));
            String callStatus = response.jsonPath().getString(String.format("%s.%s.callStatus", getResponseNode(Node.getCCAccountDetails), HdrRs));
            if (callStatus.trim().equalsIgnoreCase(Success)) {
                break;
            }
            Logger.logWarning(String.format("BOS - Credit Card Details History : Get CC Account Details Retrying '%s' time",i));
        }
        assertBOSCallSuccess(getResponseNode(Node.getCCAccountDetails), response);
        setCcAccountDetailsResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set CC Account Details Response globally so it can be used later
     *
     * @param response original CC Account Details response whenever the Get CC Account Details API call is being made
     * @throws Exception
     */
    public static void setCcAccountDetailsResponse(Response response) {
        ccAccountDetailsResponse.set(response);
    }

    /**
     * Get CC Account Details Response globally so it can be used later
     *
     * @return original CC Account Details Response
     * @throws Exception
     */
    public static Response getCcAccountDetailsResponse() {
        return ccAccountDetailsResponse.get();
    }

    /**
     * Get Credit Card Details Map
     * @return Map Object of creditCardDetails
     * @throws Exception
     */

    public static Map getCreditCardDetailsMap() throws Exception {
        bosGetCCAcountDetails();
        Map creditCardDetailsMap = getCcAccountDetailsResponse().jsonPath().getMap(String.format("%s.%s.%s", getResponseNode(Node.getCCAccountDetails), BodyRs, Key.creditCardDetails));
        return creditCardDetailsMap;
    }

}

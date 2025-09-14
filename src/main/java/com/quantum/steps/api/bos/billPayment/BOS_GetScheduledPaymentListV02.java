/**
 * Holds Methods for BOS API's - Bill Payments- GetScheduledPaymentListV02
 * Created by Vivek Gupta on 2021-04-28
 */
package com.quantum.steps.api.bos.billPayment;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.signIn.BOS_Authentication;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;
import org.testng.Assert;

import java.util.List;
import java.util.Map;

import static com.quantum.steps.AutomationData.RE_TRY_3;

public class BOS_GetScheduledPaymentListV02 extends BOS_Base {

    static ThreadLocal<Response> getSchedulePaymentListResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API Get Scheduled Payment List
     *
     * @return response
     * @throws Exception
     */
    private static Response getSchedulePaymentList(JSONObject body) throws Exception {
        Logger.logAction("BOS - Get Schedule Payment List");
        // URL Get Schedule Payment List
        String url = String.format("%s%s", URL_Base, API.getScheduledPaymentListV02);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.getScheduledPaymentList, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - Get Scheduled Payment List
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(ResponseType whatBodyType) {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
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
     * Step: Bill Payment : Get Schedule Payment List
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Bill Payment : Get schedule payment List")
    public static Response bosGetSchedulePaymentLst() throws Exception {
        Logger.logStep("BOS - Bill Payment : Get Schedule Payment List");
        Response response = null;
        for (int i = 0; i < RE_TRY_3; i++) {
            response = getSchedulePaymentList(getBody(ResponseType.SUCCESS));
            String callStatus = response.jsonPath().getString(String.format("%s.%s.callStatus", getResponseNode(Node.getScheduledPaymentList), HdrRs));
            if (callStatus.trim().equalsIgnoreCase(Success)) {
                break;
            }
            Logger.logWarning(String.format("BOS - Bill Payment : Get Scheduled Payment List Retrying '%s' time", i));
        }
        assertBOSCallSuccess(getResponseNode(Node.getScheduledPaymentList), response);
        setGetSchedulePaymentListResponse(response);
        return response;
    }

    @QAFTestStep
    @Then("Verify recurring reference number present in schedule payment list")
    public static void verifyRecurringRefNumInSchPaymLst() throws Exception {
        Logger.logStep("Bill Payment : Check Schedule Payment List");
        verifyRecurringReferenceIDPresent();
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Get Schedule Payment List Response globally so it can be used later
     *
     * @param response Get Schedule Payment List whenever the bosGetSchedulePaymentLst API call is being made
     * @throws Exception
     */
    public static void setGetSchedulePaymentListResponse(Response response) {
        getSchedulePaymentListResponse.set(response);
    }

    /**
     * Get Get Schedule Payment List globally so it can be used later
     *
     * @return Get Schedule Payment List response
     * @throws Exception
     */
    public static Response getGetSchedulePaymentListResponse() {
        return getSchedulePaymentListResponse.get();
    }

    public static void verifyRecurringReferenceIDPresent() throws Exception {
        List<String> refIDList = BOS_PayBill.getSchRecurringReferIdsCreatedInSession();
        Assert.assertTrue(refIDList.size() > 0, String.format("No reference number generated in the session"));
        List<String> actualRefIDList = getGetSchedulePaymentListResponse().jsonPath().getList(String.format("%s.%s.%s.%s", getResponseNode(Node.getScheduledPaymentList), BodyRs, Key.scheduledPaymentList, Key.instructionId));
        for (String referenceNum : refIDList) {
            Assert.assertTrue(actualRefIDList.contains(referenceNum), String.format("'%s' Reference ID not present in the List '%s'", referenceNum, actualRefIDList));
        }
    }

    public static List<Map> getScheduledPaymentList() throws Exception {
        List<Map> scheduledPaymentList = getGetSchedulePaymentListResponse().jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.getScheduledPaymentList), BodyRs, Key.scheduledPaymentList));
        return scheduledPaymentList;
    }

    /**
     * NOTE: Use this method with Caution, since it will add Upcoming Payment History to your test card
     * Pre-Condition: BOS - Make Scheduled Bill Payments if It is Empty
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("BOS - Pre-Condition: Make few Scheduled Bill Payment if Upcoming Payments is Empty")
    public void bosMakeFewScheduledBillPaymentIfUpcomingPaymentEmpty() throws Exception {
        Logger.logAction("BOS - Make few Scheduled bill payment if Upcoming payments is empty");
        BOS_Authentication.bosVerifyCredentialsAndAuthenticate();
        if (isPaymentHistoryEmpty()) {
            Logger.logComment(String.format("No transactions in Upcoming Payment, so creating '%d' new scheduled payments", add3Transactions));
            for (int i = 0; i < add3Transactions; i++) {
                BOS_InitPayBill.bosInitPayBill();
                BOS_PayBill.bosScheduledRecurringBillPayment();
            }
        }
    }

    /**
     * To Check if Upcoming Bill Payment Table is empty
     *
     * @return true if empty, else false
     * @throws Exception
     */
    public static boolean isPaymentHistoryEmpty() throws Exception {
        Response scheduledPaymentResp = bosGetSchedulePaymentLst();
        List<Map> billPaymentHistoryList = scheduledPaymentResp.jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.getScheduledPaymentList), BodyRs, "scheduledPaymentList"));
        Logger.logComment(String.format("Upcoming Payment has '%d' number of transactions", billPaymentHistoryList.size()));
        return (billPaymentHistoryList.size() == 0);
    }

}

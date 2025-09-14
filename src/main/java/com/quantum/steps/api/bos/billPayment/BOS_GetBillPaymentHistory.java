/**
 * Holds Methods for BOS API's - Bill Payments- Get Bill Payment History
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

public class BOS_GetBillPaymentHistory extends BOS_Base {

    static ThreadLocal<Response> billPaymentHistoryResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API Get Bill Payment History
     *
     * @return response
     * @throws Exception
     */
    private static Response getBillPaymentHistory(JSONObject body) throws Exception {
        Logger.logAction("BOS - Get Bill Payment History");
        // URL Get Payment History
        String url = String.format("%s%s", URL_Base, API.getBillPaymentHistory);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.getBillPaymentHistory, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - Get Bill Payment History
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
     * Step: Bill Payment : Get Bill Payment History
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Bill Payment : Get Bill Payment History")
    public static Response bosGetBillPaymentHistory() throws Exception {
        Logger.logStep("BOS - Bill Payment : Get Bill Payment History");
        Response response = null;
        for (int i = 0; i < RE_TRY_3; i++) {
            response = getBillPaymentHistory(getBody(ResponseType.SUCCESS));
            String callStatus = response.jsonPath().getString(String.format("%s.%s.callStatus", getResponseNode(Node.getBillPaymentHistory), HdrRs));
            if (callStatus.trim().equalsIgnoreCase(Success)) {
                break;
            }
            Logger.logWarning(String.format("BOS - Account Transfers : Get Bill Payment History Retrying '%s' time", i));
        }
        assertBOSCallSuccess(getResponseNode(Node.getBillPaymentHistory), response);
        setBillPaymentHistoryResponse(response);
        return response;
    }

    @QAFTestStep
    @Then("Get Payment History : Reference number present")
    public static void referenceNumberInPaymentHistory() throws Exception {
        Logger.logStep("Bill Payment : Check Payment History");
        verifyPaymentHistoryRefIDPresent();
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Bill Payment History Response globally so it can be used later
     *
     * @param response Bill Payment History Response whenever the getBillPaymentHistory API call is being made
     * @throws Exception
     */
    public static void setBillPaymentHistoryResponse(Response response) {
        billPaymentHistoryResponse.set(response);
    }

    /**
     * Get Payment History globally so it can be used later
     *
     * @return Bill Payment History Response
     * @throws Exception
     */
    public static Response getBillPaymentHistoryResponse() {
        return billPaymentHistoryResponse.get();
    }

    public static void verifyPaymentHistoryRefIDPresent() throws Exception {
        List<String> refIDList = BOS_PayBill.getPayBillRefNumbersCreatedInSession();
        List<String> actualRefIDList = getBillPaymentHistoryResponse().jsonPath().getList(String.format("%s.%s.%s.%s", getResponseNode(Node.getBillPaymentHistory), BodyRs, Key.paymentHistoryList, Key.referenceNumber));
        for (String referenceNum : refIDList) {
            Assert.assertTrue(actualRefIDList.contains(referenceNum), String.format("'%s' Reference ID not present in the List '%s'", referenceNum, actualRefIDList));
        }
    }

    /**
     * Get list of Payments (each payment is a Map)
     *
     * @return list of Payments (each payment is a Map)
     * @throws Exception
     */
    public static List<Map> getListOfPaymentHistory() throws Exception {
        List<Map> listOfPaymentHistory = getBillPaymentHistoryResponse().jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.getBillPaymentHistory), BodyRs, "paymentHistoryList"));
        return listOfPaymentHistory;
    }

    /**
     * NOTE: Use this method with Caution, since it will add Bill Payment History to your test card
     * Pre-Condition: BOS - Make Bill Payments if It is Empty
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("BOS - Pre-Condition: Make few Bill Payment if Payment History is Empty")
    public void bosMakeFewBillPaymentIfPaymentHistoryEmpty() throws Exception {
        Logger.logAction("BOS - Make few bill payment if history is empty");
        BOS_Authentication.bosVerifyCredentialsAndAuthenticate();
        if (isPaymentHistoryEmpty()) {
            Logger.logComment(String.format("No transactions in Payment History, so creating '%d' new transfers", add3Transactions));
            for (int i = 0; i < add3Transactions; i++) {
                BOS_InitPayBill.bosInitPayBill();
                BOS_PayBill.bosPayBill();
            }
        }
    }

    /**
     * To Check if Bill Payment History Table is empty
     *
     * @return true if empty, else false
     * @throws Exception
     */
    public static boolean isPaymentHistoryEmpty() throws Exception {
        Response billPaymentHistory = bosGetBillPaymentHistory();
        List<Map> billPaymentHistoryList = billPaymentHistory.jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.getBillPaymentHistory), BodyRs, "paymentHistoryList"));
        Logger.logComment(String.format("Account Transfer History has '%d' number of transactions", billPaymentHistoryList.size()));
        return (billPaymentHistoryList.size() == 0);
    }

}

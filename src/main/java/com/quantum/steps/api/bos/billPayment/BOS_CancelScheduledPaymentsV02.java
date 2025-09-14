/**
 * Holds Methods for BOS API's - Bill Payments- CancelScheduledPaymentsV02
 * Created by Vivek Gupta on 2021-04-28
 */
package com.quantum.steps.api.bos.billPayment;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class BOS_CancelScheduledPaymentsV02 extends BOS_Base {

    static ThreadLocal<Response> cancelScheduledBillPaymentResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API Cancel Scheduled Bill Payment
     *
     * @return response
     * @throws Exception
     */
    private static Response cancelScheduledBillPayment(JSONObject body) throws Exception {
        Logger.logAction("BOS - Cancelled Scheduled Bill Payment");
        // URL Cancel Scheduled Bill Payments
        String url = String.format("%s%s", URL_Base, API.cancelScheduledPaymentsV02);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.cancelScheduledPayments, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - Cancel Recurring Bill Payment
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBodyRecurring(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        Assert.assertTrue(BOS_PayBill.getSchRecurringReferIdsCreatedInSession().size() > 0, String.format("No reference number generated in the session"));
        switch (whatBodyType) {
            case SUCCESS:
                BodyRq.put(Key.instructionList, BOS_PayBill.getSchRecurringReferIdsCreatedInSession());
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
     * Step: Bill Payment : Cancel Scheduled Bill Payment
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Bill Payment : Cancel Scheduled Recurring Bill Payment")
    public static Response bosCancelScheduleRecurringBillPayment() throws Exception {
        Logger.logStep("BOS - Bill Payment : Cancel Schedule Bill Payment");
        Response response = cancelScheduledBillPayment(getBodyRecurring(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.cancelScheduledPayments), response);
        setCancelScheduledBillPaymentResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Cancelled Scheduled Bill Payment Response globally so it can be used later
     *
     * @param response Cancelled Scheduled Bill Payment response whenever the BOS_CancelScheduledPaymentsV02 API call is being made
     * @throws Exception
     */
    public static void setCancelScheduledBillPaymentResponse(Response response) {
        cancelScheduledBillPaymentResponse.set(response);
    }

    /**
     * Get Cancelled Scheduled Bill Payment Response globally so it can be used later
     *
     * @return Cancelled Scheduled Bill Payment Response set whenever the BOS_CancelScheduledPaymentsV02 API call was made
     * @throws Exception
     */
    public static Response getCancelScheduledBillPaymentResponse() {
        return cancelScheduledBillPaymentResponse.get();
    }

    /**
     * Bill Payments : Cancel Scheduled Transfers - Cleanup For UI Automation
     *
     * @param amount - Amount for which it needs to Cancel
     *               Frequency Value to be used from the LocaleWeb.Frequency (Applicable from the UI) - Like Once
     * @throws Exception
     */

    public static void cancelScheduledDefaultBillPayments(String amount, String frequency) throws Exception {
        Logger.logStep("BOS - Bill Payments : Cancel All Default Bill Payments - Cleanup For UI Automation");
        List<Map> listOfBillPayments = BOS_GetScheduledPaymentListV02.getScheduledPaymentList();
        String apiFreq = "";
        //Get API corresponding value from UI to be used in the BOS Response
        //"SemiYearly" --> LocaleWeb.Frequency.freqEvery6Months
        //Language independent API response
        for (Map.Entry<String, String> entry : AutomationData.mapOfApiValueAndTableFrequencies.entrySet()) {
            if (frequency.equals(entry.getValue())) {
                apiFreq = entry.getKey();
            }
        }
        List<String> refNumberToCancel = new ArrayList<>();
        for (Map billPayment : listOfBillPayments) {
            Map recurringInstruction = (Map) billPayment.get(Key.recurringInstruction);
            String bosFreq = "";
            //If not recurring then type is set to Once
            //This block is need if we need to cancel scheduled one time transfer
            if (frequency.equals(LocaleWeb.Frequency.freqOnce)) {
                bosFreq = (String) billPayment.get(Key.type);
            } else {
                bosFreq = (String) recurringInstruction.get(Key.frequency);
            }
            //The below conversion is needed if the passed String is Integer like 1
            String apiRespAmount = BOS_Base.formatAmount((String)billPayment.get(Key.paymentAmount));
            String expAmount = BOS_Base.formatAmount(amount);
            if ((apiRespAmount.equals(expAmount)) && (bosFreq.equals(apiFreq))) {
                Logger.logComment(String.format("Found matching transaction instructionId '%s' with default details '%s' '%s'", billPayment.get(Key.referenceNumber), amount, apiFreq));
                refNumberToCancel.add((String) billPayment.get(Key.instructionId));
            }
        }
        if (refNumberToCancel.size() > 0) {
            JSONObject body = new JSONObject();
            body.put(Key.instructionList, refNumberToCancel);
            Response response = cancelScheduledBillPayment(body);
            assertBOSCallSuccess(getResponseNode(Node.cancelScheduledPayments), response);
        } else {
            Logger.logComment("No Default Bill Payment found to cancel - Skipping the API Cancel");
        }
    }

    /**
     * Bill Payments : Cancel Scheduled Transfers - Cleanup For UI Automation
     *
     * @param instructionID - Instruction ID which needs to be cancelled
     * @throws Exception
     */

    public static void cancelScheduledBillPayments(String instructionID) throws Exception {
        Logger.logStep("BOS - Bill Payments : Cancel Scheduled Bill Payments - Cleanup For UI Automation");
        JSONObject body = new JSONObject();
        List<String> refNumberToCancel = new ArrayList<>();
        refNumberToCancel.add(instructionID);
        body.put(Key.instructionList, refNumberToCancel);
        Response response = cancelScheduledBillPayment(body);
        assertBOSCallSuccess(getResponseNode(Node.cancelScheduledPayments), response);
    }
}

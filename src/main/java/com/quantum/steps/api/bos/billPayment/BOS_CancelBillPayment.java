/**
 * Holds Methods for BOS API's - Bill Payments- Cancel Bill Payments
 * Created by Vivek Gupta on 2021-04-28
 */
package com.quantum.steps.api.bos.billPayment;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

import java.text.SimpleDateFormat;
import java.util.*;

public class BOS_CancelBillPayment extends BOS_Base {

    static ThreadLocal<Response> cancelBillPaymentResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API Cancel Bill Payment
     *
     * @return response
     * @throws Exception
     */
    private static Response cancelBillPayment(JSONObject body) throws Exception {
        Logger.logAction("BOS - Cancel Bill Payment");
        // URL cancel Scheduled Payments
        String url = String.format("%s%s", URL_Base, API.cancelBillPayments);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.cancelBillPayments, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - Cancel Bill Payment
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                BodyRq.put(Key.paymentRefNumberList, BOS_PayBill.getPayBillRefNumbersCreatedInSession());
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
     * Step: Bill Payment : Cancel Bill Payment
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Bill Payment : Cancel Bill Payment")
    public static Response bosCancelBillPayment() throws Exception {
        Logger.logStep("BOS - Bill Payment : Cancel Bill Payment");
        Response response = cancelBillPayment(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.cancelBillPayments), response);
        setCancelBillPaymentResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Cancel Bill Payment Response globally so it can be used later
     *
     * @param response Cancel Bill Payment response whenever the Cancel Bill Payment API call is being made
     * @throws Exception
     */
    public static void setCancelBillPaymentResponse(Response response) {
        cancelBillPaymentResponse.set(response);
    }

    /**
     * Get Cancel Bill Payment Response globally so it can be used later
     *
     * @return original Cancel Bill Payment response whenever the init transfer API call is being made
     * @throws Exception
     */
    public static Response getCancelBillPaymentResponse() {
        return cancelBillPaymentResponse.get();
    }

    /**
     * Bill Payments : Cancel Bill Payments in Payment History - Cleanup For UI Automation
     *
     * @param amount - Amount for which it needs to Cancel
     *               Frequency Value to be used from the LocaleWeb.Frequency (Applicable from the UI) - Like Once
     * @throws Exception
     */
    public static void cancelAllDefaultBillPayments(String amount) throws Exception {
        Logger.logStep("BOS - Bill Payments : Cancel All Default Bill Payments - Cleanup For UI Automation");
        List<Map> listOfBillPayments = BOS_GetBillPaymentHistory.getListOfPaymentHistory();
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        String paymentDate = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        List<String> refNumberToCancel = new ArrayList<>();
        for (Map billPayment : listOfBillPayments) {
            //The below conversion is needed if the passed String is Integer like 1
            String apiRespAmount = BOS_Base.formatAmount((String)billPayment.get(Key.paymentAmount));
            String expAmount = BOS_Base.formatAmount(amount);
            if ((apiRespAmount.equals(expAmount)) &&
                    (billPayment.get(Key.paymentDate).equals(paymentDate)) &&
                    (billPayment.get(Key.recurringType).equals("Once")) &&
                    !(billPayment.get(Key.referenceNumber).equals("CANCELLED"))) {
                Logger.logComment(String.format("Found matching transaction instructionId '%s' with default details '%s' '%s' '%s''", billPayment.get(Key.referenceNumber), amount, paymentDate, "Once"));
                refNumberToCancel.add((String) billPayment.get(Key.referenceNumber));
            }
        }
        if (refNumberToCancel.size() > 0) {
            JSONObject body = new JSONObject();
            body.put(Key.paymentRefNumberList, refNumberToCancel);
            Response response = cancelBillPayment(body);
            assertBOSCallSuccess(getResponseNode(Node.cancelBillPayments), response);
        } else {
            Logger.logComment("No Default transactions found to cancel - Skipping the API Cancel");
        }
    }

    /**
     * Bill Payments : Cancel Bill Payments in Payment History - Cleanup For UI Automation
     *
     * @param instructionID - Instruction ID that needs to Cancel
     * @throws Exception
     */
    public static void cancelBillPaymentBasedOnInstructionID(String instructionID) throws Exception {
        Logger.logStep("BOS - Bill Payments : Cancel Bill Payments - Cleanup For UI Automation for Instruction ID " + instructionID);
        JSONObject body = new JSONObject();
        List<String> refNumberToCancel = new ArrayList<>();
        refNumberToCancel.add(instructionID);
        body.put(Key.paymentRefNumberList, refNumberToCancel);
        Response response = cancelBillPayment(body);
        assertBOSCallSuccess(getResponseNode(Node.cancelBillPayments), response);
    }

}

/**
 * Holds Methods for BOS API's - Bill Payments- Update Scheduled Payment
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
import org.testng.Assert;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.TimeZone;

public class BOS_UpdateScheduledPayment extends BOS_Base {

    static ThreadLocal<Response> updateScheduledPaymentResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API Update Scheduled Payment Bill Payment
     *
     * @return response
     * @throws Exception
     */
    private static Response updateScheduledPayment(JSONObject body) throws Exception {
        Logger.logAction("BOS - Update Scheduled Bill Payment");
        // URL Update Scheduled Bill Payment
        String url = String.format("%s%s", URL_Base, API.updateScheduledPayment);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.updateScheduledPayment, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - Update Recurring Scheduled Payment
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBodyRecurring(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                //Setting Random values to Update
                Assert.assertTrue(BOS_PayBill.getSchRecurringReferIdsCreatedInSession().size()>0,String.format("No reference number generated in the session"));
                BodyRq.put(Key.instructionId, BOS_PayBill.getSchRecurringReferIdsCreatedInSession().get(0));
                BodyRq.put(Key.amount, "0.23");
                BodyRq.put(Key.type, "Recurring");
                TimeZone.setDefault(AutomationData.DefaultTimeZone);
                Calendar cal = Calendar.getInstance();
                cal.add(Calendar.DATE, 2);
                Logger.logComment(String.format("Scheduling payment for the '%s' Date", cal.getTime()));
                BodyRq.put(Key.paymentDate, new SimpleDateFormat("yyyy-MM-dd").format(cal.getTime()));
                JSONObject recurringInstruction = new JSONObject();
                recurringInstruction.put(Key.frequency, AutomationData.defaultUpcomingTransferDetails.get(Key.frequency));
                recurringInstruction.put(Key.endingType, AutomationData.defaultUpcomingTransferDetails.get(Key.endingType));
                recurringInstruction.put(Key.numberOfOccurances, AutomationData.defaultUpcomingTransferDetails.get(Key.numberOfOccurances));
                recurringInstruction.put(Key.startDate, new SimpleDateFormat("yyyy-MM-dd").format(cal.getTime()));
                BodyRq.put(Key.recurringInstruction, recurringInstruction);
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
     * Step: Bill Payment : Update Scheduled Payment
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Bill Payment : Update Recurring Scheduled Payment")
    public static Response bosUpdateRecurringSchedulePayment() throws Exception {
        Logger.logStep("BOS - Bill Payment : Update Schedule Payment");
        Response response = updateScheduledPayment(getBodyRecurring(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.updateScheduledPayment), response);
        setUpdateScheduledPaymentResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Update Scheduled Payment Response globally so it can be used later
     *
     * @param response Cancelled Scheduled Bill Payment response whenever the bosUpdateSchedulePayment API call is being made
     * @throws Exception
     */
    public static void setUpdateScheduledPaymentResponse(Response response) {
        updateScheduledPaymentResponse.set(response);
    }

    /**
     * Get Update Scheduled Payment Response globally so it can be used later
     *
     * @return Cancelled Scheduled Bill Payment Response
     * @throws Exception
     */
    public static Response getUpdateScheduledPaymentResponse() {
        return updateScheduledPaymentResponse.get();
    }


}

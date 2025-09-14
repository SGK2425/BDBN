/**
 * Holds Methods for BOS API's - EMT- sendEMTMoneyRequestReminder
 * Created by Vivek Gupta on 2021-09-16
 */
package com.quantum.steps.api.bos.emt;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

public class BOS_sendEMTMoneyRequestReminder extends BOS_Base {

    static ThreadLocal<Response> sendEMTMoneyRequestReminderResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API sendEMTMoneyRequestReminder
     *
     * @return response
     * @throws Exception
     */
    private static Response sendEMTMoneyRequestReminder(JSONObject body) throws Exception {
        Logger.logAction("BOS - Send EMT Money Request Reminder");
        // URL sendEMTMoneyRequestReminder
        String url = String.format("%s%s", URL_Base, API.sendEMTMoneyRequestReminder);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.sendEMTMoneyRequestReminder, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - sendEMTMoneyRequestReminder
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                String confirmationNumber = BOS_sendEMTMoneyRequest.getConfirmationNumber();
                String transferReferenceId = BOS_getEMTMoneyRequestHistory.getTransferReferenceId(confirmationNumber);
                BodyRq.put(Key.transferReferenceId,transferReferenceId);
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
     * Step: EMT : Send EMT Money Request Reminder
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : Send EMT Money Request Reminder")
    public static Response bosSendEMTMoneyRequestReminder() throws Exception {
        Logger.logStep("BOS - EMT : Send EMT Money Request Reminder");
        Response response = sendEMTMoneyRequestReminder(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.sendEMTMoneyRequestReminder), response);
        setSendEMTMoneyRequestReminderResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set sendEMTReminder Response globally so it can be used later
     *
     * @param response sendEMTReminder response
     * @throws Exception
     */
    public static void setSendEMTMoneyRequestReminderResponse(Response response) {
        sendEMTMoneyRequestReminderResponse.set(response);
    }

    /**
     * Get sendEMTReminder Response globally so it can be used later
     *
     * @return original sendEMTReminder response
     * @throws Exception
     */
    public static Response getSendEMTMoneyRequestReminderResponse() {
        return sendEMTMoneyRequestReminderResponse.get();
    }



}

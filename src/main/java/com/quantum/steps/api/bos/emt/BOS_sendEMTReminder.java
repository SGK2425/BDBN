/**
 * Holds Methods for BOS API's - EMT- sendEMTReminder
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

public class BOS_sendEMTReminder extends BOS_Base {

    static ThreadLocal<Response> sendEMTReminderResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API sendEMTReminder
     *
     * @return response
     * @throws Exception
     */
    private static Response sendEMTReminder(JSONObject body) throws Exception {
        Logger.logAction("BOS - Send EMT Reminder");
        // URL sendEMTReminder
        String url = String.format("%s%s", URL_Base, API.sendEMTReminder);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.sendEMTReminder, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - sendEMTReminder
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                String confirmationNumber = BOS_sendEMT.getConfirmationNumber();
                String transferReferenceID = BOS_getEMTTransactionHistoryV03.getTransferReferenceId(confirmationNumber);
                BodyRq.put(Key.transferReferenceId,transferReferenceID);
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
     * Step: EMT : Send EMT Reminder
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : Send EMT Reminder")
    public static Response bosSendEMTReminder() throws Exception {
        Logger.logStep("BOS - EMT : Send EMT Reminder");
        Response response = sendEMTReminder(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.sendEMTReminder), response);
        setSendEMTReminderResponse(response);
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
    public static void setSendEMTReminderResponse(Response response) {
        sendEMTReminderResponse.set(response);
    }

    /**
     * Get sendEMTReminder Response globally so it can be used later
     *
     * @return original sendEMTReminder response
     * @throws Exception
     */
    public static Response getSendEMTReminderResponse() {
        return sendEMTReminderResponse.get();
    }



}

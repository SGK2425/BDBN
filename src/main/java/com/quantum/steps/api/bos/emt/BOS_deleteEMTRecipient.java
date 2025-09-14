/**
 * Holds Methods for BOS API's - EMT- deleteEMTRecipient
 * Created by Vivek Gupta on 2021-09-14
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
import org.testng.Assert;

public class BOS_deleteEMTRecipient extends BOS_Base {

    static ThreadLocal<Response> deleteEMTRecipientResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API get deleteEMTRecipient
     *
     * @return response
     * @throws Exception
     */
    public static Response deleteEMTRecipient(JSONObject body) throws Exception {
        Logger.logAction("BOS - Delete EMT Recipient");
        // URL deleteEMTRecipient
        String url = String.format("%s%s", URL_Base, API.deleteEMTRecipient);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.deleteEMTRecipient, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - deleteEMTRecipient
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                Response addEMTNonOTPResponse = BOS_addEMTRecipientNonOTP.getAddEMTRecipientNonOTPResponse();
                Assert.assertNotNull(addEMTNonOTPResponse,String.format("'%s' Add EMT Recipient Non OTP Response",addEMTNonOTPResponse));
                //Get the recipient ID for the Add EMT Recipient
                String recipientID = addEMTNonOTPResponse.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.addEMTRecipientNonOTP), BodyRs, Key.recipientId));
                BodyRq.put(Key.recipientId,recipientID);
                return BodyRq;
            case UNKNOWN:
                break;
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
     * Step: EMT : Update EMT Recipient Non OTP
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : Delete EMT Recipient")
    public static Response bosDeleteEMTRecipient() throws Exception {
        Logger.logStep("BOS - EMT : Delete EMT Recipient");
        Response response = deleteEMTRecipient(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.deleteEMTRecipient), response);
        setDeleteEMTRecipientResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Delete EMT Recipient Response globally so it can be used later
     *
     * @param response original response whenever the deleteEMTRecipient API call is being made
     * @throws Exception
     */
    public static void setDeleteEMTRecipientResponse(Response response) {
        deleteEMTRecipientResponse.set(response);
    }

    /**
     * Get Delete EMT Recipient Response globally so it can be used later
     *
     * @return original response whenever the deleteEMTRecipient API call is being made
     * @throws Exception
     */
    public static Response getDeleteEMTRecipientResponse() {
        return deleteEMTRecipientResponse.get();
    }

    /**
     * Delete EMT Recipient for the given Body
     * @param BodyRq - Specific Body for Delete EMT Recipient
     * @throws Exception
     */
    public static void bosDeleteEMTRecipient(JSONObject BodyRq) throws Exception {
        Logger.logAction("BOS - EMT : Delete EMT Recipient");
        Response response = deleteEMTRecipient(BodyRq);
        assertBOSCallSuccess(getResponseNode(Node.deleteEMTRecipient), response);
    }

}

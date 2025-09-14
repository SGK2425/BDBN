/**
 * Holds Methods for BOS API's - EMT- deleteEMTAutoDepositRegistration
 * Created by Vivek Gupta on 2021-09-13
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

public class BOS_deleteEMTAutoDepositRegistration extends BOS_Base {

    static ThreadLocal<Response> deleteEMTAutoDepositRegistrationResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API get deleteEMTAutoDepositRegistration
     *
     * @return response
     * @throws Exception
     */
    private static Response deleteEMTAutoDepositRegistration(JSONObject body) throws Exception {
        Logger.logAction("BOS - Delete EMT Auto Deposit Registration");
        // URL deleteEMTAutoDepositRegistration
        String url = String.format("%s%s", URL_Base, API.deleteEMTAutoDepositRegistration);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.deleteEMTAutoDepositRegistration, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - deleteEMTAutoDepositRegistration
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                Response addEMTResponse = BOS_addEMTAutoDepositRegistration.getAddEMTAutoDepositRegistrationResponse();
                Assert.assertNotNull(addEMTResponse,String.format("'%s' Add EMT Auto Deposit Response",addEMTResponse));
                //Get the Deposit ID for the added EMT Auto Deposit
                String autoDepositId = addEMTResponse.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.addEMTAutoDepositRegistration), BodyRs, Key.autoDepositId));
                BodyRq.put(Key.autoDepositId,autoDepositId);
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
     * Step: EMT : Delete EMT Auto Deposit Registration
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : Delete EMT Auto Deposit Registration")
    public static Response bosDeleteEMTAutoDepositRegistration() throws Exception {
        Logger.logStep("BOS - EMT : Delete EMT Auto Deposit Registration");
        Response response = deleteEMTAutoDepositRegistration(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.deleteEMTAutoDepositRegistration), response);
        setDeleteEMTAutoDepositRegistrationResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Delete EMT Auto Deposit Registration Response globally so it can be used later
     *
     * @param response original response whenever the deleteEMTAutoDepositRegistration API call is being made
     * @throws Exception
     */
    public static void setDeleteEMTAutoDepositRegistrationResponse(Response response) {
        deleteEMTAutoDepositRegistrationResponse.set(response);
    }

    /**
     * Get Delete EMT Auto Deposit Registration Response globally so it can be used later
     *
     * @return original response whenever the deleteEMTAutoDepositRegistration API call is being made
     * @throws Exception
     */
    public static Response getDeleteEMTAutoDepositRegistrationResponse() {
        return deleteEMTAutoDepositRegistrationResponse.get();
    }


    /**
     * Delete EMT Auto Deposit Registration based on auto Deposit Registration ID
     * @param autoDepositId - AutoDeposit ID that needs to be deleted
     * @throws Exception
     */
    public static void bosDeleteEMTAutoDepositRegistrationForAutoDepositId(String autoDepositId) throws Exception {
        Logger.logAction("BOS - EMT : Delete EMT Auto Deposit Registration");
        JSONObject BodyRq = new JSONObject();
        BodyRq.put(Key.autoDepositId,autoDepositId);
        Response response = deleteEMTAutoDepositRegistration(BodyRq);
        assertBOSCallSuccess(getResponseNode(Node.deleteEMTAutoDepositRegistration), response);
    }

}

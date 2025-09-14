package com.quantum.steps.api.bos.westernUnion;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

public class BOS_GetPrepareSendRemittance extends BOS_Base {

    static ThreadLocal<Response> wuPrepareSendRemittanceResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API getPrepareSendRemittance
     *
     * @return response
     * @throws Exception
     */
    private static Response getPrepareSendRemittance (JSONObject BodyRq) throws Exception {
        Logger.logAction("WU BOS - Get Prepare Send Remittance");
        // URL getPrepareSendRemittance
        String url = String.format("%s%s", URL_Base, API.getPrepareSendRemittance);
        Logger.logComment(url);

        // Request Header
        JSONObject HdrRq = getHdrRq();

        // Request Body
        RequestSpecification request = requestBuilder(Node.getPrepareSendRemittance, HdrRq, BodyRq);

        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /*
     **************************************** Step Methods ****************************************
     * public methods that call the individual API's above and perform validation / logic based on step requirement
     */

    /**
     * Step: Western Union Money Transfer : Get Prepare Send Remittance
     * ********* NOTE: This needs to be called on clicking the Continue button on Step 1 of Send WU *********
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Western Union Money Transfer : Get Prepare Send Remittance")
    public static Response bosGetPrepareSendRemittance(JSONObject bodyRq) throws Exception {
        Logger.logStep("BOS - Western Union Money Transfer : Get Prepare Send Remittance");
        Response response = getPrepareSendRemittance(bodyRq);
        assertBOSCallSuccess(getResponseNode(Node.getPrepareSendRemittance), response);
        setPrepareSendRemittanceResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Prepare Send Remittance Response globally so it can be used later
     *
     * @param response original response whenever the getPrepareSendRemittanceResponse API call is being made
     * @throws Exception
     */
    public static void setPrepareSendRemittanceResponse(Response response) throws Exception {
        wuPrepareSendRemittanceResponse.set(response);
    }

    /**
     * Get Prepare Send Remittance Response globally so it can be used later
     *
     * @return original  response whenever the getPrepareSendRemittanceResponse API call is being made
     * @throws Exception
     */
    public static Response getPrepareSendRemittanceResponse() throws Exception {
        return wuPrepareSendRemittanceResponse.get();
    }

    /**
     * Get the account number displayed from the API
     * @return
     * @throws Exception
     */
    public static  String getAccountNumberDisplayed() throws Exception {
        String acctNumberDisplay = getPrepareSendRemittanceResponse().jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.getPrepareSendRemittance), BodyRs,Key.accountNumberDisplay));
        return acctNumberDisplay;
    }
}
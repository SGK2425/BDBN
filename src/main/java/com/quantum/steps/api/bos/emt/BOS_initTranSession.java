/**
 * Holds Methods for BOS API's - EMT- initTranSession
 * Created by Vivek Gupta on 2021-09-15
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

public class BOS_initTranSession extends BOS_Base {

    static ThreadLocal<Response> initTranSessionResponse = new ThreadLocal<>();
    protected static String pageId = "1000";

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API - initTranSession
     *
     * @return response
     * @throws Exception
     */
    private static Response initTranSession(JSONObject body) throws Exception {
        Logger.logAction("BOS - init Tran Session");
        // URL initTranSession
        String url = String.format("%s%s", URL_Base, API.initTranSession);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.initTranSession, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - initTranSession
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(ResponseType whatBodyType) {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                //Confirmed with Jack this is a static value
                BodyRq.put(Key.pageId,pageId);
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
     * Step: EMT : init Tran Session
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : init Tran Session")
    public static Response bosInitTranSession() throws Exception {
        Logger.logStep("BOS - EMT : init Tran Session");
        Response response = initTranSession(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.initTranSession), response);
        setInitTranSessionResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set initTranSession Response globally so it can be used later
     *
     * @param response - response whenever the initTranSession API call is being made
     * @throws Exception
     */
    public static void setInitTranSessionResponse(Response response) {
        initTranSessionResponse.set(response);
    }

    /**
     * Get initTranSession Response globally so it can be used later
     *
     * @return response whenever the initTranSession API call is being made
     * @throws Exception
     */
    public static Response getInitTranSessionResponse() {
        return initTranSessionResponse.get();
    }

    /**
     * Get getTranSessionId
     *
     * @return tranSessionId - Session ID for sendEMT
     * @throws Exception
     */
    public static String bosGetTranSessionId() throws Exception {
        Response initTransSessionResponse = getInitTranSessionResponse();
        String tranSessionId = initTransSessionResponse.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.initTranSession), BodyRs, Key.tranSessionId));
        return tranSessionId;
    }

}

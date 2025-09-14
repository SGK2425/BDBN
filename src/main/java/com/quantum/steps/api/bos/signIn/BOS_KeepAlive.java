/**
 * Holds Methods for BOS API's - Keep Alive
 * Created by Vivek Gupta on 2022-03-14
 */
package com.quantum.steps.api.bos.signIn;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

public class BOS_KeepAlive extends BOS_Base {

    static ThreadLocal<Response> keepAliveResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API Keep Alive
     *
     * @return response
     * @throws Exception
     */
    private static Response keepAlive(JSONObject body) throws Exception {
        Logger.logAction("BOS - Keep Alive");
        // URL init Bill Payment
        String url = String.format("%s%s", URL_Base, API.keepAlive);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.keepAliveSession, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - Keep Alive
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
     * BOS: Sign-In : Keep Alive
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Sign-In : Keep Alive")
    public static Response bosKeepAlive() throws Exception {
        Logger.logStep("BOS - Sign-In : Keep Alive");
        Response response = keepAlive(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.keepAlive), response);
        setKeepAliveResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Keep Alive Response globally so it can be used later
     *
     * @param response original init response whenever the Init Pay Bill API call is being made
     * @throws Exception
     */
    public static void setKeepAliveResponse(Response response) {
        keepAliveResponse.set(response);
    }

    /**
     * Get Keep Alive Response globally so it can be used later
     *
     * @return original init response whenever the Init Pay Bill API call is being made
     * @throws Exception
     */
    public static Response getKeepAliveResponse() {
        return keepAliveResponse.get();
    }

    /**
     * Method to keep an existing BOS session Alive
     * @throws Exception
     */
    public static void bosKeepActiveSessionAlive() throws Exception {
        Logger.logStep("BOS - Sign-In : Keep Active Session Alive");
        Response response = keepAlive(getBody(ResponseType.SUCCESS));
    }

}

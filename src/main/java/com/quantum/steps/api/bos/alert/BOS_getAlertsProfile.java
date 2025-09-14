/**
 * Holds Methods for BOS API's - Alerts- getAlertsProfile
 * Created by Vivek Gupta on 2022-01-13
 */
package com.quantum.steps.api.bos.alert;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

import java.util.List;
import java.util.Map;

public class BOS_getAlertsProfile extends BOS_Base {

    static ThreadLocal<Response> getAlertProfileResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions.
     * All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API getAlertsProfile
     *
     * @return response
     * @throws Exception
     */
    private static Response getAlertsProfile(JSONObject body) throws Exception {
        Logger.logAction("BOS - Get Alerts Profile");
        // URL getAlertsProfile
        String url = String.format("%s%s", URL_Base, API.getAlertsProfile);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.getAlertsProfile, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - getAlertsProfile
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
     * Step: Alerts : Get Alerts Profile
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Alerts : Get Alerts Profile")
    public static Response bosGetAlertsProfile() throws Exception {
        Logger.logStep("BOS - Alerts : Get Alerts Profile");
        Response response = getAlertsProfile(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.getAlertsProfile), response);
        setGetAlertProfileResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Alerts Profile Response globally so it can be used later
     *
     * @param response original getAlertsProfile response whenever the getAlertsProfile API call is being made
     * @throws Exception
     */
    public static void setGetAlertProfileResponse(Response response) {
        getAlertProfileResponse.set(response);
    }

    /**
     * Get EAlerts Profile Response globally so it can be used later
     *
     * @return original Profile response whenever the getAlertsProfile API call is being made
     * @throws Exception
     */
    public static Response getGetAlertProfileResponse() {
        return getAlertProfileResponse.get();
    }

    /**
     * Get List of Delivery Method List
     *
     * @return Map of Delivery Method List
     * @throws Exception
     */
    public static List<Map> getDeliveryMethodList() throws Exception {
       return getGetAlertProfileResponse().jsonPath().get(String.format("%s.%s.%s.%s.%s", getResponseNode(Node.getAlertsProfile), BodyRs,"jsonCustomerAlertsResponse","alertPreference", Key.deliveryMethodList));
    }


}

/**
 * Holds Methods for BOS API's - EMT- getEMTAutoDepositRegistrationList
 * Created by Vivek Gupta on 2021-09-09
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

import java.util.List;
import java.util.Map;

public class BOS_getEMTAutoDepositRegistrationList extends BOS_Base {

    static ThreadLocal<Response> getEMTAutoDepositRegistrationListResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API get getEMTAutoDepositRegistrationList
     *
     * @return response
     * @throws Exception
     */
    private static Response getEMTAutoDepositRegistrationList(JSONObject body) throws Exception {
        Logger.logAction("BOS - Get EMT Auto Deposit Registration List");
        // URL getEMTAutoDepositRegistrationList
        String url = String.format("%s%s", URL_Base, API.getEMTAutoDepositRegistrationList);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.getEMTAutoDepositRegistrationList, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - getEMTAutoDepositRegistrationList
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
     * Step: EMT : Get EMT Auto Deposit Registration List
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : Get EMT Auto Deposit Registration List")
    public static Response bosGetEMTAutoDepositRegistrationList() throws Exception {
        Logger.logStep("BOS - EMT : Get EMT Auto Deposit Registration List");
        Response response = getEMTAutoDepositRegistrationList(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.getEMTAutoDepositRegistrationList), response);
        setGetEMTAutoDepositRegistrationListResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set EMT Auto Deposit Registration List Response globally so it can be used later
     *
     * @param response original EMTProfile response whenever the getEMTAutoDepositRegistrationList API call is being made
     * @throws Exception
     */
    public static void setGetEMTAutoDepositRegistrationListResponse(Response response) {
        getEMTAutoDepositRegistrationListResponse.set(response);
    }

    /**
     * Get EMT Auto Deposit Registration List Response globally so it can be used later
     *
     * @return original response whenever the Get EMT Auto Deposit Registration List API call is being made
     * @throws Exception
     */
    public static Response getGetEMTAutoDepositRegistrationListResponse() {
        return getEMTAutoDepositRegistrationListResponse.get();
    }

    /**
     * Get EMT Auto Deposit Registration List
     *
     * @return List of Maps of  Auto Deposit Registration
     * @throws Exception
     */
    public static List<Map> getAutoDepositRegistrationList() throws Exception {
        List<Map> autoDepositRegistrationList = getGetEMTAutoDepositRegistrationListResponse().jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.getEMTAutoDepositRegistrationList), BodyRs, Key.autoDepositRegistrationList));
        return autoDepositRegistrationList;
    }

    /**
     * Get Max Auto Deposit Registrations
     *
     * @return List of Maps of  Auto Deposit Registration
     * @throws Exception
     */
    public static int getMaxAutoDepositRegistration() throws Exception {
        int maxAutoDepositRegistrations = getGetEMTAutoDepositRegistrationListResponse().jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.getEMTAutoDepositRegistrationList), BodyRs, Key.maxAutoDepositRegistrations));
        return maxAutoDepositRegistrations;
    }

    /**
     * Get existing Email for Auto Deposit Registrations
     *
     * @return existing Email
     * @throws Exception
     */
    public static String getExistingEmailFromAutoRegistration() throws Exception {
        List<Map> autoDepositRegistrationList = getAutoDepositRegistrationList();
        for (Map autoDepositRegistration: autoDepositRegistrationList) {
            if (autoDepositRegistration.get(Key.autoDepositType).equals("Email")) {
                return (String) autoDepositRegistration.get(Key.autoDepositTypeValue);
            }
        }
        return null;
    }

    /**
     * Get Map for Auto Deposit ID
     *
     * @return existing Email
     * @throws Exception
     */
    public static Map getAutoDepositMapFromAutoDepositId(String autoDepositId) throws Exception {
        List<Map> autoDepositRegistrationList = getAutoDepositRegistrationList();
        for (Map autoDepositRegistration: autoDepositRegistrationList) {
            if (autoDepositRegistration.get(Key.autoDepositType).equals("Email") &&
                    autoDepositRegistration.get(Key.autoDepositId).equals(autoDepositId)) {
                return autoDepositRegistration;
            }
        }
        return null;
    }

}

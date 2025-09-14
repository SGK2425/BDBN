/**
 * Holds Methods for BOS API's - Bill Payments- Get Biller List
 * Created by Vivek Gupta on 2021-04-20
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

import java.util.List;
import java.util.Map;

public class BOS_GetBillerList extends BOS_Base {

    static ThreadLocal<Response> getBillerListResponse = new ThreadLocal<>();
    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API get Biller List
     *
     * @return response
     * @throws Exception
     */
    private static Response getBillerList(JSONObject body) throws Exception {
        Logger.logAction("BOS - Get Biller List");
        // URL Get Biller List
        String url = String.format("%s%s", URL_Base, API.getBillerList);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.getBillerList, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - Get Biller List
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                BodyRq.put(Key.searchString, AutomationData.getBillerAccountName());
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
     * Step: Bill Payment : Get Biller List
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Bill Payment : Get Biller List")
    public static Response bosGetBillerList() throws Exception {
        Logger.logStep("BOS - Bill Payment : Get Biller List");
        Response response = getBillerList(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.getBillerList), response);
        setGetBillerListResponse(response);
        return response;
    }


    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Biller Response globally so it can be used later
     *
     * @param response Get Biller response whenever the get Biller API call is being made
     * @throws Exception
     */
    public static void setGetBillerListResponse(Response response) {
        getBillerListResponse.set(response);
    }

    /**
     * Get Biller Response Response globally so it can be used later
     *
     * @return Get Biller response
     * @throws Exception
     */
    public static Response getGetBillerListResponse() {
        return getBillerListResponse.get();
    }

    /**
     * Match the Biller Name and return Information Map
     *
     * @return Map of ID and Name
     * @throws Exception
     */

    public static Map getBillerMatchingAccountName() throws Exception {
        List<Map> billerMap = getGetBillerListResponse().jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.getBillerList), BodyRs, Key.billerList));
        for (Map biller : billerMap) {
            if (biller.get(Key.name).equals(AutomationData.getBillerAccountName())) {
                return biller;
            }
        }
        Logger.logWarning(String.format("'%s' Searched biller Not found", AutomationData.getBillerAccountName()));
        return null;
    }

    /**
     * Bill Payment : Get Biller List for specific Search String
     *
     * @throws Exception
     */
    public static List bosGetBillerList(String searchString) throws Exception {
        JSONObject BodyRq = new JSONObject();
        BodyRq.put(Key.searchString, searchString);
        Logger.logComment(String.format("BOS - Bill Payment : Get Biller List based on Search string '%s'",searchString));
        Response response = getBillerList(BodyRq);
        assertBOSCallSuccess(getResponseNode(Node.getBillerList), response);
        setGetBillerListResponse(response);
        return getGetBillerListResponse().jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.getBillerList), BodyRs, Key.billerList));
    }

}

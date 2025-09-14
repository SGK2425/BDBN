/**
 * Holds Methods for BOS API's - EMT- getEMTRecipientListV02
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

import java.util.List;
import java.util.Map;

public class BOS_getEMTRecipientListV02 extends BOS_Base {

    static ThreadLocal<Response> emtRecipientListV02Response = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API get getEMTRecipientListV02
     *
     * @return response
     * @throws Exception
     */
    private static Response getEMTRecipientListV02(JSONObject body) throws Exception {
        Logger.logAction("BOS - Get EMT Recipient List V02");
        // URL getEMTRecipientListV02
        String url = String.format("%s%s", URL_Base, API.getEMTRecipientListV02);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.getEMTRecipientList, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - getEMTRecipientListV02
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
     * Step: EMT : Get EMT Recipient List V02
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : Get EMT Recipient List V02")
    public static Response bosGetEMTRecipientListV02() throws Exception {
        Logger.logStep("BOS - EMT : Get EMT Recipient List V02");
        Response response = getEMTRecipientListV02(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.getEMTRecipientList), response);
        setEmtRecipientListV02Response(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Get EMT Recipient List V02 Response globally so it can be used later
     *
     * @param response original getEMTRecipientListV02 response
     * @throws Exception
     */
    public static void setEmtRecipientListV02Response(Response response) {
        emtRecipientListV02Response.set(response);
    }

    /**
     * Get EMT Recipient List V02 Response globally so it can be used later
     *
     * @return original getEMTRecipientListV02 response
     * @throws Exception
     */
    public static Response getEmtRecipientListV02Response() {
        return emtRecipientListV02Response.get();
    }

    /**
     * Get Recipient List
     *
     * @return List<Map> of Recipient Info
     * @throws Exception
     */
    public static List<Map> getRecipientList() throws Exception {
        Assert.assertNotNull(getEmtRecipientListV02Response(), String.format("Get EMT Recipient Response is null"));
        List<Map> recipientList = getEmtRecipientListV02Response().jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.getEMTRecipientList), BodyRs, Key.recipients));
        return recipientList;
    }

    /**
     * Get Recipient ID
     *
     * @param recipientEmail
     * @param recipientName
     * @return String of Recipient ID
     * @throws Exception
     */
    public static String getRecipientID(String recipientName, String recipientEmail) throws Exception {
        Assert.assertNotNull(getEmtRecipientListV02Response(), "Get EMT Recipient Response is null");
        List<Map> recipientList = getEmtRecipientListV02Response().jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.getEMTRecipientList), BodyRs, Key.recipients));
       for (Map recipientMap : recipientList) {
           if (recipientMap.get(Key.recipientEmail).equals(recipientEmail) && recipientMap.get(Key.recipientName).equals(recipientName))
               return (String) recipientMap.get(Key.recipientId);
       }
       return null;
    }

    /**
     * Get Recipient ID
     *
     * @param recipientEmail
     * @return String of Recipient ID
     * @throws Exception
     */
    public static String getRecipientID( String recipientEmail) throws Exception {
        Assert.assertNotNull(getEmtRecipientListV02Response(), "Get EMT Recipient Response is null");
        List<Map> recipientList = getEmtRecipientListV02Response().jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.getEMTRecipientList), BodyRs, Key.recipients));
        for (Map recipientMap : recipientList) {
            if (recipientMap.get(Key.recipientEmail).equals(recipientEmail))
                return (String) recipientMap.get(Key.recipientId);
        }
        return null;
    }

}

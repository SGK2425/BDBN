/**
 * Holds Methods for BOS API's - EMT- initReceiveEMTV02
 * Created by Vivek Gupta on 2021-09-23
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

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BOS_initReceiveEMTV02 extends BOS_Base {

    static ThreadLocal<Response> initReceiveEMTV02Response = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API - initReceiveEMTV02
     *
     * @return response
     * @throws Exception
     */
    private static Response initReceiveEMTV02(JSONObject body) throws Exception {
        Logger.logAction("BOS - init Receive EMT V02");
        // URL initReceiveEMTV02
        String url = String.format("%s%s", URL_Base, API.initReceiveEMTV02);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.ReceiveEmtInfo, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - initReceiveEMTV02
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                String paymentId = BOS_sendEMT.getPaymentId();
                Assert.assertNotNull(paymentId, "Payment Id is not expected to be null");
                BodyRq.put(Key.paymentId, paymentId);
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
     * Step: EMT : initReceiveEMTV02
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : init Receive EMT V02")
    public static Response bosInitReceiveEMTV02() throws Exception {
        Logger.logStep("BOS - EMT : Init Receive EMT V02");
        Response response = initReceiveEMTV02(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.initReceiveEMT), response);
        setInitReceiveEMTV02Response(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set initReceiveEMTV02 Response globally so it can be used later
     *
     * @param response - response whenever the initReceiveEMTV02 API call is being made
     * @throws Exception
     */
    public static void setInitReceiveEMTV02Response(Response response) {
        initReceiveEMTV02Response.set(response);
    }

    /**
     * Get initReceiveEMTV02 Response globally so it can be used later
     *
     * @return response whenever the initReceiveEMTV02 API call is being made
     * @throws Exception
     */
    public static Response getInitReceiveEMTV02Response() {
        return initReceiveEMTV02Response.get();
    }

    /**
     * Get Account to Credit accountIndex
     *
     * @return accountIndex
     * @throws Exception
     */
    public static String bosGetAccountToCreditIndex() throws Exception {
        Response initReceiveEMTResponse = getInitReceiveEMTV02Response();
        List<Map> accountsToCreditList = initReceiveEMTResponse.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.initReceiveEMT), BodyRs, Key.accountToCredit));
        for (Map accountToCredit : accountsToCreditList) {
            return (String) accountToCredit.get(Key.index);
        }
        return null;
    }

    /**
     * Get Account Name to Credit accountIndex
     *
     * @return accountIndex
     * @throws Exception
     */
    public static String getAccountNameToCredit() throws Exception {
        Response initReceiveEMTResponse = getInitReceiveEMTV02Response();
        List<Map> accountsToCreditList = initReceiveEMTResponse.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.initReceiveEMT), BodyRs, Key.accountToCredit));
        for (Map accountToCredit : accountsToCreditList) {
            String accountNumber = (String) accountToCredit.get(Key.accountNumber);
            accountNumber = accountNumber.replaceAll("[^0-9]", "");
            accountNumber = accountNumber.substring(accountNumber.length() - 4);
            return String.format("%s %s",accountToCredit.get(Key.name),accountNumber);
        }
        return null;
    }

    public static HashMap getInitReceiveEMTResponse(String paymentId) throws Exception {
        JSONObject BodyRq = new JSONObject();
        HashMap<String,String> initReceiveMap = new HashMap<>();
        Assert.assertNotNull(paymentId, "Payment Id is not expected to be null");
        BodyRq.put(BOS_Base.Key.paymentId, paymentId);
        Response response = initReceiveEMTV02(BodyRq);
        assertBOSCallSuccess(getResponseNode(Node.initReceiveEMT), response);
        setInitReceiveEMTV02Response(response);
        String amount = response.jsonPath().getString(String.format("%s.%s.%s", getResponseNode(BOS_Base.Node.initReceiveEMT), BodyRs, Key.amount));
        String message = response.jsonPath().getString(String.format("%s.%s.%s", getResponseNode(BOS_Base.Node.initReceiveEMT), BodyRs, Key.message));
        String senderName = response.jsonPath().getString(String.format("%s.%s.%s", getResponseNode(BOS_Base.Node.initReceiveEMT), BodyRs, Key.senderName));
        String securityQuestion0 = response.jsonPath().getString(String.format("%s.%s.%s", getResponseNode(BOS_Base.Node.initReceiveEMT), BodyRs, Key.securityQuestion0));
        initReceiveMap.put(Key.amount,amount);
        initReceiveMap.put(Key.message,message);
        initReceiveMap.put(Key.senderName,senderName);
        initReceiveMap.put(Key.securityQuestion0,securityQuestion0);
        return initReceiveMap;
    }


}

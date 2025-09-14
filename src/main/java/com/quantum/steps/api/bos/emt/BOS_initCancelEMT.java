/**
 * Holds Methods for BOS API's - EMT- initCancelEMT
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

import java.util.List;
import java.util.Map;

public class BOS_initCancelEMT extends BOS_Base {

    static ThreadLocal<Response> initCancelEMTResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API - initCancelEMT
     *
     * @return response
     * @throws Exception
     */
    private static Response initCancelEMT(JSONObject body) throws Exception {
        Logger.logAction("BOS - init Cancel EMT");
        // URL initCancelEMT
        String url = String.format("%s%s", URL_Base, API.initCancelEMT);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.InitCancelEMT, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - initCancelEMT
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                String confirmationNumber = BOS_sendEMT.getConfirmationNumber();
                String transferReferenceID = BOS_getEMTTransactionHistoryV03.getSentTransferReferenceId(confirmationNumber);
                if (transferReferenceID != null) {
                    BodyRq.put(Key.transferReferenceId, transferReferenceID);
                }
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
     * Step: EMT : init Cancel EMT
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : init Cancel EMT")
    public static Response bosInitCancelEMT() throws Exception {
        Logger.logStep("BOS - EMT : init Cancel EMT");
        Response response = initCancelEMT(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.InitCancelEMT), response);
        setInitCancelEMTResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set initCancelEMT Response globally so it can be used later
     *
     * @param response - response whenever the initCancelEMT API call is being made
     * @throws Exception
     */
    public static void setInitCancelEMTResponse(Response response) {
        initCancelEMTResponse.set(response);
    }

    /**
     * Get initCancelEMT Response globally so it can be used later
     *
     * @return response whenever the initCancelEMT API call is being made
     * @throws Exception
     */
    public static Response getInitCancelEMTResponse() {
        return initCancelEMTResponse.get();
    }

    /**
     * Get - initCancelEMT
     *
     * @param confirmationNumber - Confirmation Number that need to cancelled
     * @return JSONObject body
     * @throws Exception
     */
    public static Response bosInitCancelEMT(String confirmationNumber) throws Exception {
        JSONObject BodyRq = new JSONObject();
        String transferReferenceID = BOS_getEMTTransactionHistoryV03.getSentTransferReferenceId(confirmationNumber);
        if (transferReferenceID != null) {
            BodyRq.put(Key.transferReferenceId, transferReferenceID);
            Logger.logStep("BOS - EMT : init Cancel EMT");
            Response response = initCancelEMT(BodyRq);
            assertBOSCallSuccess(getResponseNode(Node.InitCancelEMT), response);
            setInitCancelEMTResponse(response);
            return response;
        } else {
            Logger.logComment(String.format("'%s' confirmation number not in sent state in Transaction History", confirmationNumber));
        }
        return null;
    }

    /**
     * Get Account to Credit accountIndex
     *
     * @return accountIndex
     * @throws Exception
     */
    public static String bosGetAccountToCreditIndex() throws Exception {
        Response initCancelEMTResponse = getInitCancelEMTResponse();
        List<Map> accountsToCreditList = initCancelEMTResponse.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.InitCancelEMT), BodyRs, Key.accountToCredit));
        for (Map accountToCredit : accountsToCreditList) {
            return (String) accountToCredit.get(Key.index);
        }
        return null;
    }

}

/**
 * Holds Methods for BOS API's - EMT- receiveEMT
 * Created by Vivek Gupta on 2021-09-23
 */
package com.quantum.steps.api.bos.emt;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.locale.LocaleBase;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;

public class BOS_receiveEMT extends BOS_Base {

    static ThreadLocal<Response> receiveEMTResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API - receiveEMT
     *
     * @return response
     * @throws Exception
     */
    private static Response receiveEMT(JSONObject body) throws Exception {
        Logger.logAction("BOS - Receive EMT");
        // URL receiveEMT
        String url = String.format("%s%s", URL_Base, API.receiveEMT);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.receiveEMT, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - receiveEMT
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                Response initReceiveResponse = BOS_initReceiveEMTV02.getInitReceiveEMTV02Response();
                Assert.assertNotNull(initReceiveResponse,"Init Receive Response is not expected to be null");
                String accountIndex = BOS_initReceiveEMTV02.bosGetAccountToCreditIndex();
                String receivePaymentId = initReceiveResponse.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.initReceiveEMT), BodyRs, Key.receivePaymentId));
                String receiverCurrCode = initReceiveResponse.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.initReceiveEMT), BodyRs, Key.receiverCurrCode));
                String transactionToken = initReceiveResponse.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.initReceiveEMT), BodyRs, Key.transactionToken));
                BodyRq.put(Key.securityQuestionRs0,defaultSecurityResponse0);
                BodyRq.put(Key.accountIndex,accountIndex);
                BodyRq.put(Key.minQuestion,"1");
                BodyRq.put(Key.receivePaymentId,receivePaymentId);
                BodyRq.put(Key.receiverCurrCode,receiverCurrCode);
                BodyRq.put(Key.transactionToken,transactionToken);
                return BodyRq;
            default:
                break;
        }
        return null;
    }

    /**
     * Get Custom Body with some Memo Text
     *
     * @param memoText -  Custom Memo Text
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBodyCustomMemo(String memoText) throws Exception {
        JSONObject defaultBody = getBody(ResponseType.SUCCESS);
        defaultBody.put(Key.memo,memoText);
        return defaultBody;
    }

    /**
     * Receive EMT Malicious Error Messages - English/French Locale
     *
     * @return JSONObject body
     * @throws Exception
     */
    private static String receiveEMTMaliciousTextErrorMessage() {
        if (LocaleBase.isEnglish()) {
            return "Memo is invalid. Please verify and re-enter.";
        } else {
            return "Memo est erronï¿½. Veuillez le vï¿½rifier et recommencer.";
        }
    }

    /*
     **************************************** Step Methods ****************************************
     * public methods that call the individual API's above and perform validation / logic based on step requirement
     */

    /**
     * Step: EMT : receiveEMT
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : Receive EMT")
    public static Response bosReceiveEMT() throws Exception {
        Logger.logStep("BOS - EMT : Receive EMT");
        Response response = receiveEMT(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.receiveEMT), response);
        setReceiveEMTResponse(response);
        return response;
    }

    /**
     * Step: BOS - EMT : Check EMT Error with Malicious Text
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : Check Receive EMT Error with Malicious Text")
    public static void bosCheckReceiveEMTWithMaliciousText() throws Exception {
        Logger.logStep("BOS - EMT : Check Receive EMT Error with Malicious Text");
        List<String> maliciousFieldsNotWorking = new ArrayList<>();
        maliciousMemoTextList.forEach(text -> {
            try {
                BOS_initReceiveEMTV02.bosInitReceiveEMTV02();
                Logger.logComment(String.format("Validating Malicious Text '%s' on Receive EMT",text));
                Response response = receiveEMT(getBodyCustomMemo(text));
                setReceiveEMTResponse(response);
                assertBOSCall(getResponseNode(Node.receiveEMT), response, Error);
                assertErrorMsgInErrorList(getResponseNode(Node.receiveEMT), response,"Memo","EMT/RE/BOS/memo/invalid",receiveEMTMaliciousTextErrorMessage());
            } catch (Throwable e) {
                Logger.logWarning(String.format("'%s' malicious text is not generating an exception in Receive EMT, actual response '%s'",text,getReceiveEMTResponse().body()));
                maliciousFieldsNotWorking.add(text);
                e.printStackTrace();
            }
        });
        Assert.assertTrue(maliciousFieldsNotWorking.isEmpty(),String.format("'%s' texts did not generate an exception on Receive EMT Flow",maliciousFieldsNotWorking));
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set receiveEMT Response globally so it can be used later
     *
     * @param response - response whenever the receiveEMT API call is being made
     * @throws Exception
     */
    public static void setReceiveEMTResponse(Response response) {
        receiveEMTResponse.set(response);
    }

    /**
     * Get receiveEMT Response globally so it can be used later
     *
     * @return response whenever the receiveEMT API call is being made
     * @throws Exception
     */
    public static Response getReceiveEMTResponse() {
        return receiveEMTResponse.get();
    }




}

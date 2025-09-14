/**
 * Holds Methods for BOS API's - EMT- cancelEMT
 * Created by Vivek Gupta on 2021-09-15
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

public class BOS_cancelEMT extends BOS_Base {

    static ThreadLocal<Response> cancelEMTResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API - cancelEMT
     *
     * @return response
     * @throws Exception
     */
    private static Response cancelEMT(JSONObject body) throws Exception {
        Logger.logAction("BOS - Cancel EMT");
        // URL cancelEMT
        String url = String.format("%s%s", URL_Base, API.cancelEMT);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.cancelEMT, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - cancelEMT
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                String transactionToken = BOS_initCancelEMT.getInitCancelEMTResponse().jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.InitCancelEMT), BodyRs, Key.transactionToken));
                String transferReferenceId = BOS_initCancelEMT.getInitCancelEMTResponse().jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.InitCancelEMT), BodyRs, Key.transferReferenceId));
                BodyRq.put(Key.transactionToken, transactionToken);
                BodyRq.put(Key.transferReferenceId, transferReferenceId);
                BodyRq.put(Key.message, defaultMessage);
                String accountIndex = BOS_initCancelEMT.bosGetAccountToCreditIndex();
                BodyRq.put(Key.accountIndex, accountIndex);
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
        defaultBody.put(Key.message,memoText);
        return defaultBody;
    }

    /**
     * Cancel EMT Malicious Error Messages - English/French Locale
     *
     * @return JSONObject body
     * @throws Exception
     */
    private static String cancelEMTMaliciousTextErrorMessage() {
        if (LocaleBase.isEnglish()) {
            return "Message is invalid. Please verify and re-enter.";
        } else {
            return "Message est erronï¿½. Veuillez le vï¿½rifier et recommencer.";
        }
    }

    /*
     **************************************** Step Methods ****************************************
     * public methods that call the individual API's above and perform validation / logic based on step requirement
     */

    /**
     * Step: EMT : Cancel EMT
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : Cancel EMT")
    public static Response bosCancelEMT() throws Exception {
        Logger.logStep("BOS - EMT : Cancel EMT");
        Response response = cancelEMT(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.cancelEMT), response);
        setCancelEMTResponse(response);
        return response;
    }

    /**
     * Step: BOS - EMT : Check Cancel EMT Error with Malicious Text
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : Check Cancel EMT Error with Malicious Text")
    public static void bosCheckCancelEMTWithMaliciousText() throws Exception {
        Logger.logStep("BOS - EMT : Check Cancel EMT Error with Malicious Text");
        List<String> maliciousFieldsNotWorking = new ArrayList<>();
        BOS_Base.maliciousMemoTextList.forEach(text -> {
            try {
                BOS_initCancelEMT.bosInitCancelEMT();
                Logger.logComment(String.format("Validating Malicious Text '%s' on Cancel EMT",text));
                Response response = cancelEMT(getBodyCustomMemo(text));
                setCancelEMTResponse(response);
                assertBOSCall(getResponseNode(Node.cancelEMT), response, Error);
                assertErrorMsgInErrorList(getResponseNode(Node.cancelEMT), response,"Message","EMT/CA/BOS/message/invalid",cancelEMTMaliciousTextErrorMessage());
            } catch (Throwable e) {
                Logger.logWarning(String.format("'%s' malicious text is not generating an exception in Cancel EMT, actual response '%s'",text,getCancelEMTResponse().body()));
                maliciousFieldsNotWorking.add(text);
                //Sending another EMT as failed one could have gone through
                try {
                    BOS_initSendEMT.bosInitSendEMT();
                    BOS_initTranSession.bosInitTranSession();
                    BOS_sendEMT.bosSendEMTAndSetPaymentID();
                    BOS_getEMTTransactionHistoryV03.bosGetEMTTransactionHistoryV03();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }

            }
        });
        Assert.assertTrue(maliciousFieldsNotWorking.isEmpty(),String.format("%s texts did not generate an exception on Cancel EMT Flow",maliciousFieldsNotWorking));
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set cancelEMT Response globally so it can be used later
     *
     * @param response - response whenever the cancelEMT API call is being made
     * @throws Exception
     */
    public static void setCancelEMTResponse(Response response) {
        cancelEMTResponse.set(response);
    }

    /**
     * Get cancelEMT Response globally so it can be used later
     *
     * @return response whenever the cancelEMT API call is being made
     * @throws Exception
     */
    public static Response getCancelEMTResponse() {
        return cancelEMTResponse.get();
    }

}

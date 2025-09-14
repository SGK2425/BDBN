package com.quantum.steps.api.bos.westernUnion;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.ui.westernUnion.transferHistory.WUTransferHistoryBase;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;
import java.util.Map;

public class BOS_WU_InitEditRecipientName extends BOS_Base {

    static ThreadLocal<Response> getInitEditRecipientNameResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API getInitEditRecipientName
     *
     * @return response
     * @throws Exception
     */
    private static Response initEditRecipientName(JSONObject BodyRq) throws Exception {
        Logger.logAction("BOS - WU  Init Edit Recipient Name");
        // URL getTransactionHistory
        String url = String.format("%s%s", URL_Base, API.initEditRecipientName);
        Logger.logComment(url);

        // Request Header
        JSONObject HdrRq = getHdrRq();

        // Request Body
        RequestSpecification request = requestBuilder(Node.initEditRecipientName, HdrRq, BodyRq);

        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - initEditRecipientName
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                BodyRq.put(Key.hubRefId, BOS_GetTransactionHistory.getHubReferenceID(WUTransferHistoryBase.wuConfirmationNumber));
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
     * Step: Western Union Money Transfer : Init Edit Recipient Name
     * ********* NOTE: This needs to be called the first time prior to editing the Recipient Name *********
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Western Union Money Transfer : Init Edit Recipient Name")
    public static Response bosWUInitEditRecipientName() throws Exception {
        Logger.logStep("BOS - Western Union Money Transfer :  Init Edit Recipient Name");
        Response response = initEditRecipientName(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.initEditRecipientName), response);
        setInitEditRecipientNameResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Init Edit Recipient Name Response globally so it can be used later
     *
     * @param response original init response whenever the initEditRecipientName API call is being made
     * @throws Exception
     */
    public static void setInitEditRecipientNameResponse(Response response) throws Exception {
        getInitEditRecipientNameResponse.set(response);
    }

    /**
     * Get Init Edit Recipient Name  Response globally so it can be used later
     *
     * @return original init response whenever the initEditRecipientName API call is being made
     * @throws Exception
     */
    public static Response getInitEditRecipientNameResponse() throws Exception {
        return getInitEditRecipientNameResponse.get();
    }

    /**
     * Get Recipient Original Name from API
     * @return
     * @throws Exception
     */
    public static Map<String,String> getRecipientOriginalName() throws Exception {
        Map<String,String> recipientOriginalName = getInitEditRecipientNameResponse().jsonPath().get(String.format("%s.%s", getResponseNode(Node.initEditRecipientName), BodyRs));
        return recipientOriginalName;
    }
}
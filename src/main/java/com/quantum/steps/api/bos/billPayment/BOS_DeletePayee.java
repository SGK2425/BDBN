/**
 * Holds Methods for BOS API's - Bill Payments- Delete Payee
 * Created by Vivek Gupta on 2021-04-28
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

import java.util.ArrayList;
import java.util.List;

public class BOS_DeletePayee extends BOS_Base {

    static ThreadLocal<Response> deletePayeeResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API delete Payee
     *
     * @return response
     * @throws Exception
     */
    private static Response deletePayee(JSONObject body) throws Exception {
        Logger.logAction("BOS - Delete Payee");
        // URL Delete Payee
        String url = String.format("%s%s", URL_Base, API.deletePayee);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.deletePayee, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - Delete Payee
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        List<JSONObject> payeeToDeleteList = new ArrayList<>();
        JSONObject payeeIdObj = new JSONObject();
        payeeIdObj.put(Key.id, AutomationData.getBillerID());
        payeeIdObj.put(Key.number, AutomationData.getBillerAccountNumber());
        payeeToDeleteList.add(payeeIdObj);
        switch (whatBodyType) {
            case SUCCESS:
                BodyRq.put(Key.payeeIdList, payeeToDeleteList);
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
     * Step: Bill Payment : Delete Payee
     * ********* NOTE: This call will Delete the payee added to the card*********
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Bill Payment : Delete Payee")
    public static Response bosDeletePayee() throws Exception {
        Response response = null;
        Logger.logStep("BOS - Bill Payment : Delete Payee");
        if (BOS_GetCustomerPayeeList.isPayeePresentInList()) {
            Logger.logComment("Payee Found for the customer will try and Delete the same.");
            response = deletePayee(getBody(ResponseType.SUCCESS));
            assertBOSCallSuccess(getResponseNode(Node.deletePayee), response);
            setDeletePayeeResponse(response);
        }
        return response;
    }

    /**
     * Step: Bill Payment : Payee Exist - Delete
     * ********* NOTE: This needs to be called the first time prior to making adding Payee as it will clean up account *********
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Bill Payment : Payee Exist - Delete")
    public static Response bosPayeeExistDelete() throws Exception {
        Response response = null;
        Logger.logStep("BOS - Bill Payment : if Payee Exist Delete Payee");
        if (BOS_GetCustomerPayeeList.isPayeePresentInList()) {
            Logger.logComment("Payee Found for the customer will try and Delete the same.");
            response = deletePayee(getBody(ResponseType.SUCCESS));
            assertBOSCallSuccess(getResponseNode(Node.deletePayee), response);
            setDeletePayeeResponse(response);
        }
        return response;
    }


    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Delete Payee Response globally so it can be used later
     *
     * @param response deletePayee Response
     * @throws Exception
     */
    public static void setDeletePayeeResponse(Response response) {
        deletePayeeResponse.set(response);
    }

    /**
     * Get Delete Payee Response globally so it can be used later
     *
     * @return Delete Payee response whenever the deletePayee API call is being made
     * @throws Exception
     */
    public static Response getDeletePayeeResponse() {
        return deletePayeeResponse.get();
    }

    /**
     * Payee - Delete with Biller ID and Account Number
     *
     * @param billerID - Biller ID of the Payee
     * @param accountNumber - Account Number of Payee
     * @throws Exception
     */
    public static void bosPayeeExistDelete(String billerID, String accountNumber) throws Exception {
        Response response;
        JSONObject BodyRq = new JSONObject();
        List<JSONObject> payeeToDeleteList = new ArrayList<>();
        JSONObject payeeIdObj = new JSONObject();
        payeeIdObj.put(Key.id, billerID);
        payeeIdObj.put(Key.number, accountNumber);
        payeeToDeleteList.add(payeeIdObj);
        BodyRq.put(Key.payeeIdList, payeeToDeleteList);
        response = deletePayee(BodyRq);
        assertBOSCallSuccess(getResponseNode(Node.deletePayee), response);
    }

}

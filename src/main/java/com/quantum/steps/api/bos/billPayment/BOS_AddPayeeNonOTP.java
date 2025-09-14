/**
 * Holds Methods for BOS API's - Bill Payments- Add Payee Non OTP
 * Created by Vivek Gupta on 2021-07-02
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

import java.util.Random;

public class BOS_AddPayeeNonOTP extends BOS_Base {

    static ThreadLocal<Response> addPayeeResponse = new ThreadLocal<>();
    static String payeeBillerID = "06840011";


    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API Add Payee Non OTP
     *
     * @return response
     * @throws Exception
     */
    private static Response addPayeeNonOTP(JSONObject body) throws Exception {
        Logger.logAction("BOS - Add Payee Non OTP");
        // URL Add Payee
        String url = String.format("%s%s", URL_Base, API.addPayeeNonOTP);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.addPayee, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }
    /**
     * Body for BOS API - Add Payee
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                BodyRq.put(Key.billerId, AutomationData.getBillerID());
                BodyRq.put(Key.accountNumber, AutomationData.getBillerAccountNumber());
                BodyRq.put(Key.nickname, AutomationData.getNickName());
                BodyRq.put(Key.province, AutomationData.randomDataGenerator("state"));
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
     * Step: Bill Payment : Add Payee Non OTP
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Bill Payment : Add Payee Non OTP")
    public static Response bosAddPayee() throws Exception {
        Logger.logStep("BOS - Bill Payment : Add Payee Non OTP");
        Response response = addPayeeNonOTP(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.addPayeeNonOTP), response);
        setAddPayeeResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Add Payee Responses globally so it can be used later
     *
     * @param response response whenever the add Payee API call is being made
     * @throws Exception
     */
    public static void setAddPayeeResponse(Response response) {
        addPayeeResponse.set(response);
    }

    /**
     * Get Add Payee Responses globally so it can be used later
     *
     * @return response whenever the Add Payee API call has set
     * @throws Exception
     */
    public static Response getAddPayeeResponse() {
        return addPayeeResponse.get();
    }

    /**
     * Method to add Number of Payee to logged in customer
     * Payee will have nickname randomly selected
     * @param countToBeAdded
     * @throws Exception
     */
    public static void addNumberOfPayee(int countToBeAdded) throws Exception {
        for (int i=0; i< countToBeAdded;i++) {
            JSONObject BodyRq = new JSONObject();
            BodyRq.put(Key.billerId, payeeBillerID);
            BodyRq.put(Key.accountNumber, AutomationData.randomDataGenerator("account"));
            BodyRq.put(Key.province, AutomationData.randomDataGenerator("state"));
            BodyRq.put(Key.nickname,AutomationData.getFakeData().name().firstName());
            Logger.logAction(String.format("BOS - Add Payee Non OTP for index '%s' using details '%s'",i,BodyRq));
            // URL Add Payee
            String url = String.format("%s%s", URL_Base, API.addPayeeNonOTP);
            Logger.logComment(url);
            // Request Header
            JSONObject HdrRq = getHdrRq();
            RequestSpecification request = requestBuilder(Node.addPayee, HdrRq, BodyRq);
            // Send request
            Response response = sendRequest(request, Method.POST, url);
            assertBOSCallSuccess(getResponseNode(Node.addPayeeNonOTP), response);
        }
    }

}

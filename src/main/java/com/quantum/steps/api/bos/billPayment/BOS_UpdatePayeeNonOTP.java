/**
 * Holds Methods for BOS API's - Bill Payments- Update Payee Non OTP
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

public class BOS_UpdatePayeeNonOTP extends BOS_Base {

    static ThreadLocal<Response> updatePayeeResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API Update Payee non OTP
     *
     * @return response
     * @throws Exception
     */
    private static Response updatePayeeNonOTP(JSONObject body) throws Exception {
        Logger.logAction("BOS - Update Payee");
        // URL Add Payee
        String url = String.format("%s%s", URL_Base, API.updatePayeeNonOTP);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.updatePayee, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - Update Payee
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
                BodyRq.put(Key.newNickname, "TESTING");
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
     * Step: Bill Payment : Update Payee Non OTP
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Bill Payment : Update Payee Non OTP")
    public static Response bosUpdatePayee() throws Exception {
        Logger.logStep("BOS - Bill Payment : Update Payee");
        Response response = updatePayeeNonOTP(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.updatePayeeNonOTP), response);
        setUpdatePayeeResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Update Payee Responses globally so it can be used later
     *
     * @param response response whenever the update Payee API call is being made
     * @throws Exception
     */
    public static void setUpdatePayeeResponse(Response response) {
        updatePayeeResponse.set(response);
    }

    /**
     * Get Update Payee Responses globally so it can be used later
     *
     * @return response whenever the update Payee API has set
     * @throws Exception
     */
    public static Response getUpdatePayeeResponse() {
        return updatePayeeResponse.get();
    }


}

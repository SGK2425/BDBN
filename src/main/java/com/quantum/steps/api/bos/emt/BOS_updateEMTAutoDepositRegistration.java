/**
 * Holds Methods for BOS API's - EMT- updateEMTAutoDepositRegistration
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

public class BOS_updateEMTAutoDepositRegistration extends BOS_Base {

    static ThreadLocal<Response> updateEMTAutoDepositRegistrationResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API get updateEMTAutoDepositRegistration
     *
     * @return response
     * @throws Exception
     */
    private static Response updateEMTAutoDepositRegistration(JSONObject body) throws Exception {
        Logger.logAction("BOS - Update EMT Auto Deposit Registration");
        // URL updateEMTAutoDepositRegistration
        String url = String.format("%s%s", URL_Base, API.updateEMTAutoDepositRegistration);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.updateEMTAutoDepositRegistration, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - updateEMTAutoDepositRegistration
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                Response addEMTResponse = BOS_addEMTAutoDepositRegistration.getAddEMTAutoDepositRegistrationResponse();
                Assert.assertNotNull(addEMTResponse,String.format("'%s' Add EMT Auto Deposit Response",addEMTResponse));
                //Get the Deposit ID for the added EMT Auto Deposit
                String autoDepositId = addEMTResponse.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.addEMTAutoDepositRegistration), BodyRs, Key.autoDepositId));
                List<Map> accountToCreditLst = BOS_getEMTProfile.getAccounts(Key.accountsToCredit);
                Assert.assertNotNull(accountToCreditLst,String.format("'%s' List has no accounts to credit",accountToCreditLst));
                Assert.assertTrue(accountToCreditLst.size() >= 1,String.format("'%s' List size should be greater than equal to 1",accountToCreditLst));
                //Get New Account Index
                String accountIndex = (String) accountToCreditLst.get(0).get(Key.index);
                BodyRq.put(Key.autoDepositId,autoDepositId);
                BodyRq.put(Key.accountIndex,accountIndex);
                return BodyRq;
            case UNKNOWN:
                break;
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
     * Step: EMT : Update EMT Auto Deposit Registration
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : Update EMT Auto Deposit Registration")
    public static Response bosUpdateEMTAutoDepositRegistration() throws Exception {
        Logger.logStep("BOS - EMT : Update EMT Auto Deposit Registration");
        Response response = updateEMTAutoDepositRegistration(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.updateEMTAutoDepositRegistration), response);
        setUpdateEMTAutoDepositRegistrationResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Update EMT Auto Deposit Registration Response globally so it can be used later
     *
     * @param response original response whenever the updateEMTAutoDepositRegistration API call is being made
     * @throws Exception
     */
    public static void setUpdateEMTAutoDepositRegistrationResponse(Response response) {
        updateEMTAutoDepositRegistrationResponse.set(response);
    }

    /**
     * Get Update EMT Auto Deposit Registration Response globally so it can be used later
     *
     * @return original response whenever the updateEMTAutoDepositRegistration API call is being made
     * @throws Exception
     */
    public static Response getUpdateEMTAutoDepositRegistrationResponse() {
        return updateEMTAutoDepositRegistrationResponse.get();
    }

}

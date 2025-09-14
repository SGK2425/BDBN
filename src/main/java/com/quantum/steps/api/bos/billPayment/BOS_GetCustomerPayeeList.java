/**
 * Holds Methods for BOS API's - Bill Payments- Get Customer Payee List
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
import org.testng.Assert;

import java.util.List;
import java.util.Map;

public class BOS_GetCustomerPayeeList extends BOS_Base {

    static ThreadLocal<Response> customerPayeeResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API Get Customer Payee List
     *
     * @return response
     * @throws Exception
     */
    private static Response getCustomerPayeeList(JSONObject body) throws Exception {
        Logger.logAction("BOS - Get Customer Payee");
        // URL Get Customer Payee List
        String url = String.format("%s%s", URL_Base, API.getCustomerPayeeList);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.getCustomerPayeeList, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - Get Customer Payee List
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
     * Step: Bill Payment : Get Customer Payee List
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Bill Payment : Get Customer Payee List")
    public static Response bosGetCustomerPayeeList() throws Exception {
        Logger.logStep("BOS - Bill Payment : Get Customer Payee List");
        Response response = getCustomerPayeeList(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.getCustomerPayeeList), response);
        setCustomerPayeeResponse(response);
        return response;
    }

    /**
     * Step: Bill Payment : Verify Payee Added
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Bill Payment : Verify Payee Added")
    public static void bosVerifyPayeeAdded() throws Exception {
        Logger.logStep("BOS - Bill Payment : Verify Payee Added");
        Assert.assertTrue(isPayeePresentInList(), String.format("Payee expected 'TRUE' to in the list but actual '%s'", isPayeePresentInList()));

    }


    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Customer Payee Response globally so it can be used later
     *
     * @param response Customer Payee API response when customerPayee Called
     * @throws Exception
     */
    public static void setCustomerPayeeResponse(Response response) {
        customerPayeeResponse.set(response);
    }

    /**
     * Get Customer Payee Response globally so it can be used later
     *
     * @return Customer Payee API response
     * @throws Exception
     */
    public static Response getCustomerPayeeResponse() {
        return customerPayeeResponse.get();
    }

    /**
     * Get Payee List
     *
     * @return List<Map> of Payee Information List
     * @throws Exception
     */
    public static List<Map> getPayeeList() throws Exception {
        Assert.assertNotNull(getCustomerPayeeResponse(), String.format("Get Customer Payee Response is null"));
        List<Map> payeeList = getCustomerPayeeResponse().jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.getCustomerPayeeList), BodyRs, Key.payeeList));
        return payeeList;
    }

    /**
     * Check if Biller in Payee List or Not
     * Both Account Number and Biller ID matches
     *
     * @return boolean True - if present
     * False - if not present
     * @throws Exception
     */
    public static boolean isPayeePresentInList() throws Exception {
        List<Map> payeeList = getPayeeList();
        for (Map payee : payeeList) {
            String expectedBillerID = AutomationData.getBillerID();
            String actualBillerID = (String) payee.get(Key.id);
            String expectedAccountNumber = AutomationData.getBillerAccountNumber();
            String actualAccountNumber = (String) payee.get(Key.accountNumber);
            if (actualBillerID.equalsIgnoreCase(expectedBillerID) && actualAccountNumber.equalsIgnoreCase(expectedAccountNumber)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Check if Biller in Payee List or Not
     * Both Account Number and Biller ID matches
     *
     * @return boolean True - if present
     * False - if not present
     * @throws Exception
     */
    public static boolean isPayeePresentInList(String billerID, String accountNumber) throws Exception {
        List<Map> payeeList = getPayeeList();
        for (Map payee : payeeList) {
            String actualBillerID = (String) payee.get(Key.id);
            String actualAccountNumber = (String) payee.get(Key.accountNumber);
            if (actualBillerID.equalsIgnoreCase(billerID) && actualAccountNumber.equalsIgnoreCase(accountNumber)) {
                return true;
            }
        }
        return false;
    }


}

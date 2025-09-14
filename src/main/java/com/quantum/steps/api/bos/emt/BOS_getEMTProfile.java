/**
 * Holds Methods for BOS API's - EMT- getEMTProfile
 * Created by Vivek Gupta on 2021-09-09
 */
package com.quantum.steps.api.bos.emt;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.signIn.BOS_Authentication;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;
import org.testng.Assert;

import java.util.List;
import java.util.Map;

public class BOS_getEMTProfile extends BOS_Base {

    static ThreadLocal<Response> getEMTProfileResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API get EMTProfile
     *
     * @return response
     * @throws Exception
     */
    private static Response getEMTProfile(JSONObject body) throws Exception {
        boolean retry = true;
        int flag = 0;
        String errorMessage = null;
        Response response = null;
        while (retry && flag < 3) {
            try {
                Logger.logAction(String.format("BOS - Get EMT Profile for the %s time",flag));
                // URL getEMTProfile
                String url = String.format("%s%s", URL_Base, API.getEMTProfile);
                Logger.logComment(url);
                // Request Header
                JSONObject HdrRq = getHdrRq();
                RequestSpecification request = requestBuilder(Node.getEMTProfile, HdrRq, body);
                // Send request
                response = sendRequest(request, Method.POST, url);
                assertBOSCallSuccess(getResponseNode(Node.getEMTProfile), response);
                retry = false;
                return response;
            }catch (Throwable e){
                errorMessage = e.getMessage();
                e.printStackTrace();
                flag ++;
            }
        }
        if(retry)
            throw new Exception(errorMessage);
        return response;
    }

    /**
     * Body for BOS API - getEMTProfile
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
     * Step: EMT : Get EMT Profile
     * ********* NOTE: This needs to be called the first time prior to making any EMT Call in a flow *********
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : Get EMT Profile")
    public static Response bosGetEMTProfile() throws Exception {
        Logger.logStep("BOS - EMT : Get EMT Profile");
        Response response = getEMTProfile(getBody(ResponseType.SUCCESS));
        setGetEMTProfileResponse(response);
        return response;
    }

    /**
     * Step: EMT : Sign In and Get EMT Profile
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : Sign In and Get EMT Profile")
    public static Response bosSignInAndGetEMTProfile() throws Exception {
        Logger.logStep("BOS - EMT : Sign In and Get EMT Profile");
        BOS_Authentication.bosVerifyCredentialsAndAuthenticateForCardNumber(AutomationData.getCardNumber(), AutomationData.getCardPassword());
        return bosGetEMTProfile();
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set EMT Profile Response globally so it can be used later
     *
     * @param response original EMTProfile response whenever the getEMTProfile API call is being made
     * @throws Exception
     */
    public static void setGetEMTProfileResponse(Response response) {
        getEMTProfileResponse.set(response);
    }

    /**
     * Get EMT Profile Response globally so it can be used later
     *
     * @return original Profile response whenever the Get EMT Profile API call is being made
     * @throws Exception
     */
    public static Response getGetEMTProfileResponse() {
        return getEMTProfileResponse.get();
    }

    /**
     * Get Map based on accountsToCredit or accountsToDebit
     *
     * @param fromAccount accountsToCredit or accountsToDebit
     * @return Map based on From or To
     * @throws Exception
     */
    public static List<Map> getAccounts(String fromAccount) throws Exception {
        List<Map> accountsList;
        accountsList = getGetEMTProfileResponse().jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.getEMTProfile), BodyRs, fromAccount));
        return accountsList;
    }

    /**
     * Get an account to debit money - can be used to send / fulfill etransfer
     *
     * @return an eligible account to send / fulfill
     * @throws Exception
     */
    public static String getAnAccountToDebit() throws Exception {
        return getAnAccountToCreditOrDebit(Key.accountsToDebit);
    }

    /**
     * Get an account to credit money - can be used to receive / request / cancel / auto-deposit
     *
     * @return an eligible account to receive / request / cancel / auto-deposit
     * @throws Exception
     */
    public static String getAnAccountToCredit() throws Exception {
        return getAnAccountToCreditOrDebit(Key.accountsToCredit);
    }

    /**
     * To get an account to credit or debit
     *
     * @param accountToCreditOrDebit - accountsToCredit or accountsToDebit
     * @return an eligible account from accountsToCredit or accountsToDebit
     * @throws Exception
     */
    private static String getAnAccountToCreditOrDebit(String accountToCreditOrDebit) throws Exception {
        List<Map> accountList = getAccounts(accountToCreditOrDebit);
        Assert.assertNotNull(accountList, String.format("'%s' List has no accounts: '%s'", accountToCreditOrDebit, accountList));

        // Account number is in format '0124 3032-263'
        String accountNumber = (String) accountList.get(0).get(Key.accountNumber);
        Logger.logComment(String.format("Account to '%s' is: %s", accountToCreditOrDebit, accountNumber));

        // return account in format '01243032263'
        return (accountNumber.replaceAll("\\s+", "")).replaceAll("-", "");
    }

    /**
     * To get an registered email address on the profile
     *
     * @return an registered Email Address
     * @throws Exception
     */
    public static String getRegisteredEmailAddress() throws Exception {
        Response response = getGetEMTProfileResponse();
        return response.jsonPath().get(String.format("%s.%s.%s", getResponseNode(BOS_Base.Node.getEMTProfile), BodyRs, Key.registeredEmail));
    }

    /**
     * To get Legal Name on the Profile
     *
     * @return Legal Name on the Profile
     * @throws Exception
     */
    public static String getLegalName() throws Exception {
        Response response = getGetEMTProfileResponse();
        return response.jsonPath().get(String.format("%s.%s.%s", getResponseNode(BOS_Base.Node.getEMTProfile), BodyRs, "legalName"));
    }

    /**
     * To get the Business Legal Name on the Profile for SB Debit card login
     * @return the Business Legal Name on the Profile
     * @throws Exception
     */
    public static String getBusinessLegalName() throws Exception {
        String businessLegalName = getGetEMTProfileResponse().jsonPath().get(String.format("%s.%s.%s.%s",getResponseNode(Node.getEMTProfile),BodyRs,Key.senderProfile,Key.businessLegalName));
        return businessLegalName;
    }

    /**
     * To get the Business Trade Name on the Profile for SB Debit card login
     * @return the Business Trade Name on the Profile
     * @throws Exception
     */
    public static String getBusinessTradeName() throws Exception {
        String businessTradeName = getGetEMTProfileResponse().jsonPath().get(String.format("%s.%s.%s.%s",getResponseNode(Node.getEMTProfile),BodyRs,Key.senderProfile,Key.businessTradeName));
        return businessTradeName;
    }

    /**
     * To get the Sender Business Name on the Profile for SB Debit card login
     * @return the Sender Business Name on the Profile
     * @throws Exception
     */
    public static String getSenderBusinessName() throws Exception {
        String senderBusinessName = getGetEMTProfileResponse().jsonPath().get(String.format("%s.%s.%s.%s",getResponseNode(Node.getEMTProfile),BodyRs,Key.senderProfile,Key.senderBusinessName));
        return senderBusinessName;
    }
}

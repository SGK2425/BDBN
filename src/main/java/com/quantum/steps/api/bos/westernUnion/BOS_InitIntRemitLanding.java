package com.quantum.steps.api.bos.westernUnion;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;
import org.testng.Assert;

public class BOS_InitIntRemitLanding extends BOS_Base {

    static ThreadLocal<Response> initIntRemitResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API init IntRemittance Landing
     *
     * @return response
     * @throws Exception
     */
    private static Response initIntRemitLanding (JSONObject BodyRq) throws Exception {
        Logger.logAction("BOS - Init International Remittance");
        // URL init IntRemit Landing
        String url = String.format("%s%s", URL_Base, BOS_Base.API.initIntRemitLanding);
        Logger.logComment(url);

        // Request Header
        JSONObject HdrRq = getHdrRq();

        // Request Body
        RequestSpecification request = requestBuilder(Node.initIntRemitLanding, HdrRq, BodyRq);

        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - initIntRemintLanding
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
     * Step: Western Union Money Transfer : Init International Remittance
     * ********* NOTE: This needs to be called the first time prior to making any western union money transfer call *********
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Western Union Money Transfer : Init IntRemit Landing")
    public static Response bosInitIntRemitLanding() throws Exception {
        Logger.logStep("BOS - Western Union Money Transfer : Init IntRemit Landing");
        Response response = initIntRemitLanding(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.initIntRemitLanding), response);
        setInitIntRemitResponse(response);
        return response;
    }

    @QAFTestStep
    @Then("BOS - Western Union Money Transfer : Registered")
    public static void bosWesternUnionRegistered() throws Exception {
       Logger.logStep("BOS - Verifying user is registered to Western Union");
        Assert.assertTrue(getWesternUnionRegisteredStatus(),"Card not registered to Western Union Money Transfer");
    }

    @QAFTestStep
    @Then("BOS - Western Union Money Transfer : Non-Registered")
    public static void bosWesternUnionNonRegistered() throws Exception {
        Logger.logStep("BOS - Verifying user is non-registered to Western Union");
        Assert.assertFalse(getWesternUnionRegisteredStatus(),"Card already registered to Western Union Money Transfer");
    }
    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Init IntRemit Landing Response globally so it can be used later
     *
     * @param response original init response whenever the init intRemitLanding API call is being made
     * @throws Exception
     */
    public static void setInitIntRemitResponse(Response response) throws Exception {
        initIntRemitResponse.set(response);
    }

    /**
     * Get Init IntRemit Landing Response globally so it can be used later
     *
     * @return original init response whenever the init intRemitLanding API call is being made
     * @throws Exception
     */
    public static Response getInitIntRemitResponse() throws Exception {
        return initIntRemitResponse.get();
    }

    /**
     * Get Registered value to determine if the card is registered to WU or not.
     *
     * @throws Exception
     */
    public static boolean getWesternUnionRegisteredStatus() throws Exception {
        boolean isWURegistered = getInitIntRemitResponse().jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.initIntRemitLanding), BodyRs, BOS_Base.Key.westernUnionRegistered));
        return isWURegistered;
    }
}
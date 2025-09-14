/**
 * Holds Methods for BOS API's - EMT- addEMTProfile
 * Created by Vivek Gupta on 2021-10-22
 */
package com.quantum.steps.api.bos.emt;

import com.github.javafaker.Faker;
import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

public class BOS_addEMTProfile extends BOS_Base {

    static ThreadLocal<Response> addEMTProfileResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API add EMTProfile
     *
     * @return response
     * @throws Exception - Exception
     */
    private static Response addEMTProfile(JSONObject body) throws Exception {
        Logger.logAction("BOS - ADD EMT Profile");
        // URL addEMTProfile
        String url = String.format("%s%s", URL_Base, API.addEMTProfile);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.addEmtProfile, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - addEMTProfile
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     */
    private static JSONObject getBody(ResponseType whatBodyType) {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                Faker faker = AutomationData.getFakeData();
                BodyRq.put(Key.registeredEmail, faker.internet().emailAddress());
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
     * Step: EMT : ADD EMT Profile
     * ********* NOTE: This needs to be called the first time prior to making any EMT Call in a flow *********
     *
     * @throws Exception - Exception
     */
    @QAFTestStep
    @Then("BOS - EMT : Add EMT Profile")
    public static Response bosAddEMTProfile() throws Exception {
        Logger.logStep("BOS - EMT : ADD EMT Profile");
        Response response = addEMTProfile(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.addEMTProfile), response);
        setAddEMTProfileResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set EMT Profile Response globally so it can be used later
     *
     * @param response original ADD EMT Profile response whenever the getEMTProfile API call is being made
     */
    public static void setAddEMTProfileResponse(Response response) {
        addEMTProfileResponse.set(response);
    }

    /**
     * Get EMT Profile Response globally so it can be used later
     *
     * @return original Profile response whenever the ADD EMT Profile API call is being made
     */
    public static Response getAddEMTProfileResponse() {
        return addEMTProfileResponse.get();
    }


}

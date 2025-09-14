/**
 * Holds Methods for Rest API's - Alerts- fetchAlertSPA
 * Created by Vivek Gupta on 2022-01-14
 */
package com.quantum.steps.api.bos.alert;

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

public class API_fetchAlertsSPA extends BOS_Base {

    static ThreadLocal<Response> fetchAlertSPAResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions.
     * All assertions or verification to be done via Step methods below
     */

    /**
     * Rest API tokenServiceFetch
     *
     * @return response
     * @throws Exception
     */
    private static Response fetchAlertSPA(JSONObject bodyRq) throws Exception {
        Logger.logAction("REST - Get Token Service Response");
        //TODO: URL hardcoded as alerts SPA (qa2 is sit 2) - Will need to check and see if this changes with SIT
        String env = "qa2";
        // URL Get Token Service
        String url = String.format("https://www.bmo.%s.bmo.com/api/mob/issued-device-administration/token-service/v1//fetch", env);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = fetchAlertSPAHdrRq();
        RequestSpecification request = fetchAlertSPARequestBuilder(HdrRq, bodyRq);
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for Rest API - tokenServiceFetch
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                String token = BOS_getCustomerAlertsToken.getToken();
                Logger.logComment("Token: " + token);
                BodyRq.put("token", token);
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
     * Step: Alerts : Fetch Token Service
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("API - Alerts : Fetch Alerts SPA")
    public static Response apFetchAlertsSPA() throws Exception {
        Logger.logStep("API - Alerts : Fetch Alerts SPA");
        Response response = fetchAlertSPA(getBody(ResponseType.SUCCESS));
        Assert.assertEquals(response.getStatusCode(), 200, String.format("%s failed - status code %s", "FetchTokenResponse", response.getStatusCode()));
        // Check for call status
        String callStatus = response.jsonPath().getString(String.format("%s.%s.callStatus", "FetchTokenResponse", "header"));
        Assert.assertEquals(callStatus, "SUCCESS", String.format("%s failed - actual call status '%s' expected call status '%s'. Response generated: '%s'", "FetchTokenResponse", callStatus, "SUCCESS", response.body().prettyPrint()));
        Logger.logComment(String.format("Assertion complete for - %s", "FetchTokenResponse"));
        setFetchAlertSPAResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Alerts Profile Response globally so it can be used later
     *
     * @param response original getAlertsProfile response whenever the getAlertsProfile API call is being made
     * @throws Exception
     */
    public static void setFetchAlertSPAResponse(Response response) {
        fetchAlertSPAResponse.set(response);
    }

    /**
     * Get EAlerts Profile Response globally so it can be used later
     *
     * @return original Profile response whenever the getAlertsProfile API call is being made
     * @throws Exception
     */
    public static Response getFetchAlertSPAResponse() {
        return fetchAlertSPAResponse.get();
    }

    /**
     * Get the Request Header.
     *
     * @return JSONObject request header
     */
    private static JSONObject fetchAlertSPAHdrRq() {
        // Build Request Header for verify credentials
        JSONObject HdrRq = new JSONObject();
        HdrRq.put("version", ver);
        HdrRq.put("channelType", channelType);
        HdrRq.put("entryPoint", "CDB");
        HdrRq.put("appName", appName);
        HdrRq.put("clientDate", "2022-01-14");
        HdrRq.put("requestId", AutomationData.getFakeData().random().hex(12));
        HdrRq.put("userAgent", userAgent.get());
        HdrRq.put("clientIp", clientIP.get());
        return HdrRq;
    }

    /**
     * Build request with header, body
     *
     * @param reqHdr  header
     * @param bodyReq body
     * @return RequestSpecification request
     * @throws Exception
     */
    private static RequestSpecification fetchAlertSPARequestBuilder(JSONObject reqHdr, JSONObject bodyReq) throws Exception {
        RequestSpecification request = getRequestHeader();
        JSONObject requestRq = new JSONObject();
        requestRq.put("header", reqHdr);
        requestRq.put("fetchTokenRequestBody", bodyReq);
        // Complete Request Body
        JSONObject body = new JSONObject();
        body.put("FetchTokenRequest", requestRq);
        request.body(body);
        // Set Cookies
        request.cookies(getCookies());
        request.urlEncodingEnabled(false);
        return request;
    }


}

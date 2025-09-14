package com.quantum.steps.api.bos.manageProfile;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Given;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.File;

public class BOS_DailyLimits extends BOS_Base {

    private static ThreadLocal<JSONObject> dailyLimitsResponse = new ThreadLocal<>();

    private static final String dailyLimitsSchema = getSchemaPath("manageProfile", "dailyLimits.json");

    public static JSONObject getDailyLimitsResponse() {
         return dailyLimitsResponse.get();
    }

    public static void setDailyLimitsResponse(JSONObject dailyLimitsResult) {
        dailyLimitsResponse.set(dailyLimitsResult);
    }

    /**
     * call to profile - dailyLimits
     *
     * @return
     * @throws Exception
     */
    public static Response getDailyLimits(JSONObject body) throws Exception {
        // URL to dailyLimits
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.dailyLimits);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();

        //Request
        request = requestBuilder(Node.dailyLimits, reqHdr, body);

        // Verify request
        response = sendRequest(request, Method.POST, url);
        response.getBody().prettyPeek();
        return response;
    }

    public static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        // Request Body
        JSONObject BodyRq = new JSONObject();

        switch (whatBodyType) {
            case SUCCESS:
                BodyRq.put(Key.cardNo, AutomationData.getLoginCardNumber());
                BodyRq.put(Key.mfaDeviceToken, BOS_Base.mfaDevicePrint);
                break;
            case ERROR400:
                // empty Bdy will force error message
                break;
            case ERROR401:
                break;
            case UNKNOWN:
                BodyRq = null;
                break;
            default:
                break;
        }

        return BodyRq;
    }

    @QAFTestStep
    @Given("^BOS - Get Daily Limits$")
    public void bosGetDailyLimitsGetCustomerDailyLimits() throws Exception{
        Logger.logStep("BOS - Daily Limits - Get Daily Limits");
        JSONObject body = this.getBody(ResponseType.SUCCESS);
        Response response = getDailyLimits(body);
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.dailyLimitsRS), response);
        // validate schema
        File responseSchema = new File(dailyLimitsSchema);
        assertStrictJSONSchema(response, responseSchema, API.dailyLimits);
        JSONParser parser = new JSONParser();
        JSONObject dailyJsonResponse = (JSONObject) parser.parse(response.getBody().asString());
        setDailyLimitsResponse(dailyJsonResponse) ;
    }
}

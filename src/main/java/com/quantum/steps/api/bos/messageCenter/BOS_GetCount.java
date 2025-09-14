package com.quantum.steps.api.bos.messageCenter;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Given;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

import java.io.File;

public class BOS_GetCount extends BOS_Base {

    private static final String getCountSchema = getSchemaPathWithFileName("getCount.json");
    private static ThreadLocal<Response> getMessageCountResponse = new ThreadLocal<>();

    /**
     * BOS API - Get Message Count
     *
     * @return
     * @throws Exception
     */
    private static Response getCount(JSONObject body) throws Exception {
        // URL to getCount
        String url = String.format("%s%s", URL_Base, API.getCount);
        Logger.logComment(url);

        // Request Header
        JSONObject reqHdr = getHdrRq();

        //Request
        RequestSpecification request = requestBuilder(Node.getCount, reqHdr, body);

        // Verify request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        // Request Body
        JSONObject BodyRq = new JSONObject();

        switch (whatBodyType) {
            case SUCCESS:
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
    @Given("^BOS - Message Center : Get Count$")
    public static Response bosMessageCenterGetCount() throws Exception{
        Logger.logStep("BOS - Message Center : Get Count");
        JSONObject body = getBody(ResponseType.SUCCESS);
        Response response = getCount(body);
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.getCount), response);
        // validate schema
        File responseSchema = new File(getCountSchema);
        assertStrictJSONSchema(response, responseSchema, API.getCount);
        setGetMessageCountResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Get Open Message Response for Message Type and Index
     * @return Response of open message
     * @throws Exception
     */
    public static Response getCountResponse() throws Exception {
        //JSONObject body = getBody(ResponseType.SUCCESS);
        Response response = getGetMessageCountResponse();//getCount(body);
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.getCount), response);
        return response;
    }

    /**
     * Get number of unread total messages
     * @return number of unread total messages
     * @throws Exception
     */
    public static int getUnreadTotalMessageCount() throws Exception {
        Response response = getCountResponse();
        int unreadTotalCount = response.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.getCount), BodyRs, Key.totalCount));
        Logger.logComment(String.format("Number of unread total messages: %d", unreadTotalCount));
        return unreadTotalCount;
    }

    /**
     * Get number of unread inbox messages
     * @return number of unread inbox messages
     * @throws Exception
     */
    public static int getUnreadInboxMessageCount() throws Exception {
        Response response = getCountResponse();
        int unreadInboxCount = response.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.getCount), BodyRs, Key.requestMessageCount));
        Logger.logComment(String.format("Number of unread inbox messages: %d", unreadInboxCount));
        return unreadInboxCount;
    }

    /**
     * Get number of unread notice messages
     * @return number of unread notice messages
     * @throws Exception
     */
    public static int getUnreadNoticeMessageCount() throws Exception {
        Response response = getCountResponse();
        int unreadNoticeCount = response.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.getCount), BodyRs, Key.importantNoticesCount));
        Logger.logComment(String.format("Number of unread notice messages: %d", unreadNoticeCount));
        return unreadNoticeCount;
    }

    /**
     * Get the response from Get All Messages count globally so it can be used later
     * @return
     */
    public static Response getGetMessageCountResponse() {
        return getMessageCountResponse.get();
    }

    /**
     * Set the Get All Messages count response globally so it can be used later
     * @param response
     */
    public static void setGetMessageCountResponse(Response response) {
        getMessageCountResponse.set(response);
    }
}
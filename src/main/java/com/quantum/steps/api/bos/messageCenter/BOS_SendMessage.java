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

public class BOS_SendMessage extends BOS_Base {

    private static final String sendMessageSchema = getSchemaPathWithFileName("sendMessage.json");

    /**
     * BOS API - Send Message
     *
     * @return
     * @throws Exception
     */
    private static Response sendMessage(JSONObject body) throws Exception {
        // URL to sendMessage
        String url = String.format("%s%s", URL_Base, API.sendMessage);
        Logger.logComment(url);

        // Request Header
        JSONObject reqHdr = getHdrRq();

        //Request
        RequestSpecification request = requestBuilder(Node.sendMessage, reqHdr, body);

        // Verify request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        // Request Body
        JSONObject BodyRq = new JSONObject();

        switch (whatBodyType) {
            case SUCCESS:
                BodyRq.put(Key.message, defaultMessage);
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
    @Given("^BOS - Message Center : Send Message$")
    public static Response bosMessageCenterSendMessage() throws Exception {
        Logger.logStep("BOS - Message Center : Send Message");
        JSONObject body = getBody(ResponseType.SUCCESS);
        Response response = sendMessage(body);
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.sendMessage), response);
        // validate schema
        File responseSchema = new File(sendMessageSchema);
        assertStrictJSONSchema(response, responseSchema, API.sendMessage);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Get Send Message Response
     * @return Response of send message
     * @throws Exception
     */
    public static Response getSendMessageResponse(String message) throws Exception {
        Logger.logAction(String.format("Sending Message - '%s'", message));
        JSONObject body = new JSONObject();
        body.put(Key.message, message);

        Response response = sendMessage(body);
        assertBOSCallSuccess(getResponseNode(Node.sendMessage), response);
        return response;
    }
}

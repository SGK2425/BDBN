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
import java.util.List;
import java.util.Map;

public class BOS_OpenMessage extends BOS_Base {

    private static final String openMessageSchema = getSchemaPathWithFileName("openMessage.json");

    /**
     * BOS API - Open Message
     *
     * @return
     * @throws Exception
     */
    private static Response openMessage(JSONObject body) throws Exception {
        // URL to openMessage
        String url = String.format("%s%s", URL_Base, API.openMessage);
        Logger.logComment(url);

        // Request Header
        JSONObject reqHdr = getHdrRq();

        //Request
        RequestSpecification request = requestBuilder(Node.openMessage, reqHdr, body);

        // Verify request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        // Request Body
        JSONObject BodyRq = new JSONObject();
        Map inboxMessage = BOS_GetAllMessages.getListOfMyInboxMessages().get(0);

        switch (whatBodyType) {
            case SUCCESS:
                BodyRq.put(Key.messageId, inboxMessage.get(Key.messageId));
                BodyRq.put(Key.messageStatus, inboxMessage.get(Key.messageStatus));
                BodyRq.put(Key.messageType, inboxMessage.get(Key.messageTypeCode));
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
    @Given("^BOS - Message Center : Open Message$")
    public static Response bosMessageCenterOpenMessage() throws Exception{
        Logger.logStep("BOS - Message Center : Open Message");
        JSONObject body = getBody(ResponseType.SUCCESS);
        Response response = openMessage(body);
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.openMessage), response);
        // validate schema
        File responseSchema = new File(openMessageSchema);
        assertStrictJSONSchema(response, responseSchema, API.openMessage);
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
    public static Response getOpenMessageResponse(BOS_GetAllMessages.MESSAGE_CENTER_TYPE type, int index) throws Exception {
        List<Map> allMessagesWithType = BOS_GetAllMessages.getListOfMessagesByType(type);
        Map message = allMessagesWithType.get(index);

        JSONObject body = new JSONObject();
        body.put(Key.messageId, message.get(Key.messageId));
        body.put(Key.messageStatus, message.get(Key.messageStatus));
        body.put(Key.messageType, message.get(Key.messageTypeCode));

        Response response = openMessage(body);
        assertBOSCallSuccess(getResponseNode(Node.openMessage), response);
        return response;
    }
}

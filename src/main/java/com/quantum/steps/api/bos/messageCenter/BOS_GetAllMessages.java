package com.quantum.steps.api.bos.messageCenter;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Given;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;
import org.testng.Assert;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class BOS_GetAllMessages extends BOS_Base {

    private static final String getAllMessagesSchema = getSchemaPathWithFileName("getAllMessages.json");
    private static ThreadLocal<Response> getAllMessagesResponse = new ThreadLocal<>();

    /**
     * BOS API - Get All Messages
     *
     * @return
     * @throws Exception
     */
    private static Response getAllMessages(JSONObject body) throws Exception {
        // URL to getAllMessages
        String url = String.format("%s%s", URL_Base, API.getAllMessages);
        Logger.logComment(url);

        // Request Header
        JSONObject reqHdr = getHdrRq();

        //Request
        RequestSpecification request = requestBuilder(Node.getAllMessages, reqHdr, body);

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
    @Given("^BOS - Message Center : Get All Messages$")
    public static Response bosMessageCenterGetAllMessages() throws Exception{
        Logger.logStep("BOS - Message Center : Get All Messages");
        JSONObject body = getBody(ResponseType.SUCCESS);
        Response response = getAllMessages(body);
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.getAllMessages), response);
        // validate schema
        File responseSchema = new File(getAllMessagesSchema);
        assertStrictJSONSchema(response, responseSchema, API.getAllMessages);
        setGetAllMessagesResponse(response);
        return response;
    }


    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Enum to define Message Center Tabs (unique message groups)
     */
    public enum MESSAGE_CENTER_TYPE {
        INBOX,
        NOTICE,
        SENT
    }

    /**
     * Set the Get All Messages Response globally so it can be used later
     *
     * @param response original get all messages response whenever the get all messages API call is being made
     * @throws Exception
     */
    public static void setGetAllMessagesResponse(Response response) throws Exception {
        getAllMessagesResponse.set(response);
    }

    /**
     * Get the response from Get All Messages globally so it can be used later
     *
     * @return get all messages response
     * @throws Exception
     */
    public static Response getGetAllMessagesResponse() throws Exception {
        return getAllMessagesResponse.get();
    }

    /**
     * Get List of all messages as Map
     * @return List of all messages as Map
     * @throws Exception
     */
    public static List<Map> getListOfAllMessages() throws Exception {
        Response response = getGetAllMessagesResponse();
        List<Map> allMessages = response.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.getAllMessages), BodyRs, Key.messages));
        return allMessages;
    }

    /**
     * Get List of message Id's based on type and number of messages expected
     * @param type - Enum for message type - INBOX / NOTICE / SENT
     * @param count - count of messages
     * @return List of message Id's based on type and number of messages expected
     * @throws Exception
     */
    public static List<String> getListOfMessageIDsToDeleteByType(MESSAGE_CENTER_TYPE type, int count) throws Exception {
        bosMessageCenterGetAllMessages();
        List<Map> allMessagesByType = getListOfMessagesByType(type);
        List<String> messageIds = new ArrayList<>();

        for (Map message : allMessagesByType) {
            try {
                if (messageIds.size() >= count) {
                    break;
                }
                messageIds.add((String) message.get(Key.messageId));
            } catch (Exception ex) {
                Logger.logComment("Checking for messages with messageId");
            }
        }

        Assert.assertEquals(count, messageIds.size(), String.format("Expected '%d' messages with message id, but we found only '%d'." +
                "\nEither data does not have messages OR the message Type '%s' may NOT have messages with messageId", count, messageIds.size(), type));
        return messageIds;
    }

    /**
     * Get List of all Inbox messages as Map
     * @return List of all Inbox messages as Map
     * @throws Exception
     */
    public static List<Map> getListOfMyInboxMessages() throws Exception {
        return getListOfMessagesByType(MESSAGE_CENTER_TYPE.INBOX);
    }

    /**
     * Get List of all Notice messages as Map
     * @return List of all Notice messages as Map
     * @throws Exception
     */
    public static List<Map> getListOfNoticeMessages() throws Exception {
        return getListOfMessagesByType(MESSAGE_CENTER_TYPE.NOTICE);
    }

    /**
     * Get List of all Sent messages as Map
     * @return List of all Sent messages as Map
     * @throws Exception
     */
    public static List<Map> getListOfSentMessages() throws Exception {
        return getListOfMessagesByType(MESSAGE_CENTER_TYPE.SENT);
    }

    /**
     * Get List of all messages based on type as Map
     * @param type - enum - INBOX / NOTICE / SENT
     * @return List of all messages based on type as Map
     * @throws Exception
     */
    public static List<Map> getListOfMessagesByType(MESSAGE_CENTER_TYPE type) throws Exception {
        List<Map> allMessages = getListOfAllMessages();
        List<Map> messagesByType = new ArrayList<>();

        switch (type) {
            case INBOX:
                for (Map message : allMessages) {
                    if (message.get(Key.messageType).toString().equals("My Requests") && !message.get(Key.messageStatus).toString().equals("Sent")) {
                        messagesByType.add(message);
                    }
                }
                break;
            case NOTICE:
                for (Map message : allMessages) {
                    if (message.get(Key.messageType).toString().equals("Important Notices")) {
                        messagesByType.add(message);
                    }
                }
                break;
            case SENT:
                for (Map message : allMessages) {
                    if (message.get(Key.messageStatus).toString().equals("Sent")) {
                        messagesByType.add(message);
                    }
                }
                break;
            default:
                throw new Exception(String.format("Unrecognized message Type %s", type));

        }
        return messagesByType;
    }
}

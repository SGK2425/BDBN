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
import java.util.List;
import java.util.stream.Collectors;

public class BOS_DeleteMessages extends BOS_Base {

    private static final String deleteMessagesSchema = getSchemaPathWithFileName("deleteMessages.json");
    private static final String prefixDeleteMsgId = "id";

    /**
     * BOS API - Delete Messages
     *
     * @return
     * @throws Exception
     */
    private static Response deleteMessages(JSONObject body) throws Exception {
        // URL to deleteMessages
        String url = String.format("%s%s", URL_Base, API.deleteMessages);
        Logger.logComment(url);

        // Request Header
        JSONObject reqHdr = getHdrRq();

        //Request
        RequestSpecification request = requestBuilder(Node.deleteMessages, reqHdr, body);

        // Verify request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        // Request Body
        JSONObject BodyRq = new JSONObject();
        List<String> ids = BOS_GetAllMessages.getListOfMessageIDsToDeleteByType(BOS_GetAllMessages.MESSAGE_CENTER_TYPE.INBOX, 1);

        switch (whatBodyType) {
            case SUCCESS:
                BodyRq.put(Key.messageIds, getDeleteMessageIdsArray(ids));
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
    @Given("^BOS - Message Center : Delete Messages$")
    public static Response bosMessageCenterDeleteMessages() throws Exception {
        Logger.logStep("BOS - Message Center : Delete Messages");
        JSONObject body = getBody(ResponseType.SUCCESS);
        Response response = deleteMessages(body);
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.deleteMessages), response);
        // validate schema
        File responseSchema = new File(deleteMessagesSchema);
        assertStrictJSONSchema(response, responseSchema, API.deleteMessages);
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
    public static Response getDeleteMessagesResponse(List<String> messageIds) throws Exception {
        Logger.logAction(String.format("Deleting Messages with ids - '%s'", messageIds));
        JSONObject body = new JSONObject();
        body.put(Key.messageIds, getDeleteMessageIdsArray(messageIds));

        Response response = deleteMessages(body);
        assertBOSCallSuccess(getResponseNode(Node.deleteMessages), response);
        return response;
    }

    /**
     * Delete messages and verify if they are deleted from message center
     * @param messageIds - list of message ids
     * @throws Exception
     */
    public static void doDeleteMessagesAndVerify(List<String> messageIds) throws Exception {
        // Get the total messages count before we delete
        int beforeDeleteCount = BOS_GetAllMessages.getListOfAllMessages().size();

        // Delete messages and verify response parameter
        Response response = getDeleteMessagesResponse(messageIds);
        boolean isDeleted = response.jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.deleteMessages), BodyRs, Key.isDeletedSuccessfully));
        Assert.assertTrue(isDeleted, String.format("Unable to delete partially or completely messages with ids: %s", messageIds));

        // Get the total messages count after we delete
        BOS_GetAllMessages.bosMessageCenterGetAllMessages();
        int afterDeleteCount = BOS_GetAllMessages.getListOfAllMessages().size();

        // Verify that message count has reduced by size of messages deleted.
        Assert.assertEquals(afterDeleteCount, (beforeDeleteCount - messageIds.size()),
                String.format("Before delete message count '%d' and After delete message count '%d' has not reduced by number of messages we wanted to delete '%d'.",
                        beforeDeleteCount, afterDeleteCount, messageIds.size()));
    }

    /**
     * Get the array of message ids to be deleted by adding a prefix to the message id
     * @param messageIds List of message id's to be deleted
     * @return String array of message ids to be deleted by adding a prefix to the message id
     * @throws Exception
     */
    private static String[] getDeleteMessageIdsArray(List<String> messageIds) throws Exception {
        List<String> updatesMessageIds = messageIds.stream().map(id -> (prefixDeleteMsgId + id)).collect(Collectors.toList());
        return updatesMessageIds.toArray(String[]::new);
    }
}

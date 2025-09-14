package com.quantum.steps.api.bos.profileReview;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

import java.io.File;


public class BOS_IsEligibleAddressDialog extends BOS_Base {

    private static String isEligibleAddressDialogSchema = getSchemaPathWithFileName("isEligibleAddressDialog.json");

    /**
     * Eligible address dialog check
     *
     * @param body - generated body
     * @return
     * @throws Exception
     */
    private Response getIsEligibleAddressDialog(JSONObject body) throws Exception {
        // URL to profile
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.isEligibleAddressDialog);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();

        request = requestBuilder(Node.isEligibleAddressDialog, reqHdr, body);

        // Verify request
        response = sendRequest(request, Method.POST, url);
        response.getBody().prettyPeek();
        return response;
    }


    private JSONObject getBody(ResponseType whatBodyType) throws Exception {
        // Request Body
        JSONObject BodyRq = new JSONObject();

        switch (whatBodyType) {
            case SUCCESS:
                break;
            case ERROR400:
                break;
            case ERROR401:
                break;
            case UNKNOWN:
                // force error
                BodyRq = null;
                break;
            default:
                break;

        }
        return BodyRq;
    }

    /**
     * Step: Eligible address dialog check Success message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Is Eligible Address Dialog - Success message$")
    public void bosIsEligibleAddressDialog() throws Exception {
        Logger.logStep("BOS - Is Eligible Address Dialog - Success message");
        Response response = getIsEligibleAddressDialog(getBody(ResponseType.SUCCESS));
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.isEligibleAddressDialog), response);
        // validate schema
        File responseSchema = new File(isEligibleAddressDialogSchema);
        assertStrictJSONSchema(response, responseSchema, API.isEligibleAddressDialog);
    }


    /**
     * Step: Eligible address dialog check Unknown Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Is Eligible Address Dialog - Unknown message$")
    public void bosIsEligibleAddressDialogUnknownMessage() throws Exception {
        Logger.logStep("BOS - Is Eligible Address Dialog - Unknown message");
    Response response = getIsEligibleAddressDialog(getBody(ResponseType.UNKNOWN));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(bosErrorUnknown);
        assertStrictJSONSchema(response, errorUnknownSchema, API.isEligibleAddressDialog);
    }

}

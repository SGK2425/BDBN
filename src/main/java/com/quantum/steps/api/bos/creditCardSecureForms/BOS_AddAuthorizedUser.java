package com.quantum.steps.api.bos.creditCardSecureForms;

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
import java.util.ArrayList;

public class BOS_AddAuthorizedUser extends BOS_Base {
    private static final String addAuthorizedUser = getSchemaPathWithFileName("addAuthorizedUser.json");
    private static final String addAuthorizedUser401Error = getSchemaPathWithFileName("error401.json");
    private static final String addAuthorizedUser400Error = getSchemaPathWithFileName("error400addAuthorizedUser.json");
    private static final String addAuthorizedUserUnknownError = getSchemaPathWithFileName("errorUnknown.json");


    /**
     * addAuthorizedUser call
     *
     * @param body - JSONObject body
     * @return
     * @throws Exception
     */
    private Response addAuthorizedUser(JSONObject body) throws Exception {
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.addAuthorizedUser);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();
        reqBody = body;

        request = requestBuilder(Node.addAuthorizedUser, reqHdr, reqBody);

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
                BodyRq.put(Key.mcAccountIndex, "1");
                BodyRq.put(Key.personTitle, "0");
                BodyRq.put(Key.firstName, "First");
                BodyRq.put(Key.lastName, "Last");
                BodyRq.put(Key.initial, "FL");
                BodyRq.put(Key.addressTypeIndex, "1");
                BodyRq.put(Key.newStreetName, "Bloor St East");
                BodyRq.put(Key.newUnitNumber, "100");
                BodyRq.put(Key.newCity, "Toronto");
                BodyRq.put(Key.newProvince, "ON");
                BodyRq.put(Key.newHomePhoneAreaCode, "647");
                BodyRq.put(Key.newHomePhoneNumber, "1234567");
                BodyRq.put(Key.newBirthMonth, "01");
                BodyRq.put(Key.newBirthDay, "23");
                BodyRq.put(Key.newBirthYear, "1999");
                BodyRq.put(Key.occupation, "Teacher");
                BodyRq.put(Key.occupationDescription, "");
                BodyRq.put(Key.employmentStatus, "full-time");
                break;
            case ERROR400:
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

    private void requestAddAuthorizedUserMalicious() throws Exception {
        JSONObject reqBody;
        String url = String.format("%s%s", URL_Base, API.addAuthorizedUser);
        Logger.logComment("Malicious test for: " + url);
        reqBody = getBody(ResponseType.SUCCESS);
        // setup initial objects for recursive call
        setJsonToBeParsedForMalicious(reqBody);
        setMaliciousJsons(new ArrayList<>());
        maliciousCallRecursive("", "", reqBody, 0, Method.POST, Node.addAuthorizedUser, url);
    }
    /**
     * Credit Card Secure Forms - Secure Forms AddAuthorizedUser
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Secure Forms - Credit Card Secure Forms AddAuthorizedUser$")
    public void bosSecureFormsAddAuthorized() throws Exception {
        Logger.logStep("BOS - Secure Forms - Credit Card Secure Forms AddAuthorizedUser");
        JSONObject body = this.getBody(ResponseType.SUCCESS);
        Response response = addAuthorizedUser(body);
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.addAuthorizedUser), response);
        // validate schema
        File responseSchema = new File(addAuthorizedUser);
        assertStrictJSONSchema(response, responseSchema, API.addAuthorizedUser);
    }

    /**
     * Credit Card Secure Forms - Secure Forms AddAuthorizedUser Unknown Error Message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Credit Card Secure Forms AddAuthorizedUser Unknown message$")
    public void bosSecureFormsAddAuthorizedUserUnknownMessage() throws Exception {
        Logger.logStep("BOS - Secure Forms - Credit Card Secure Forms AddAuthorizedUser Unknown Error");
        JSONObject body = this.getBody(ResponseType.UNKNOWN);
        Response response = addAuthorizedUser(body);
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(addAuthorizedUserUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.addAuthorizedUser);
    }

    /* * Step: Secure Forms : Add Authorized User Malicious
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Secure Forms : Add Authorized User Malicious")
    public void bosInitPreAuthBillPaymentMalicious() throws Exception {
        Logger.logStep("BOS - Secure Forms : Add Authorized User Malicious");
        requestAddAuthorizedUserMalicious();
    }
}

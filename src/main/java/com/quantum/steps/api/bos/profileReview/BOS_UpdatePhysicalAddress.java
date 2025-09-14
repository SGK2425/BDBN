package com.quantum.steps.api.bos.profileReview;

import com.github.javafaker.Faker;
import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

import java.io.File;
import java.util.Locale;


public class BOS_UpdatePhysicalAddress extends BOS_Base {

    private static String updatePhysicalAddress = getSchemaPathWithFileName("updatePhysicalAddress.json");
    private static String updatePhysicalAddress401ErrorCode = getSchemaPathWithFileName("updatePhysicalAddress401ErrorCode.json");

    /**
     * UpdatePhysicalAddress Check
     *
     * @param body - generated body
     * @return
     * @throws Exception
     */
    private Response getUpdatePhysicalAddress(JSONObject body) throws Exception {
        // URL to profile
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.updatePhysicalAddress);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();

        request = requestBuilder(Node.UpdatePhysicalAddress, reqHdr, body);

        // Verify request
        response = sendRequest(request, Method.POST, url);
        response.getBody().prettyPeek();
        return response;
    }


    private JSONObject getBody(ResponseType whatBodyType) throws Exception {
        Faker AddressInfo = new Faker(new Locale("en-CA"));
        //Creating JSONObject for newAddress and Other Child Objects
        JSONObject address = new JSONObject();
        // BodyRq returns the final JSON object.
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                address.put(Key.province, AddressInfo.address().state());
                address.put(Key.postal, AddressInfo.address().zipCode());
                address.put(Key.city, AddressInfo.address().city());
                address.put(Key.streetName, AddressInfo.address().streetName());
                address.put(Key.streetNumber, AddressInfo.address().streetAddressNumber());
                BodyRq.put(Node.address, address);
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
     * Step: updatePhysicalAddress check Success message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - updatePhysicalAddress - Success message$")
    public void bosUpdatePhysicalAddress() throws Exception {
        Logger.logStep("BOS - updatePhysicalAddress - Success message");
        Response response = getUpdatePhysicalAddress(getBody(ResponseType.SUCCESS));
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.UpdatePhysicalAddress), response);
        // validate schema
        File responseSchema = new File(updatePhysicalAddress);
        assertStrictJSONSchema(response, responseSchema, API.updatePhysicalAddress);
    }

    /**
     * Step:updatePhysicalAddress check ERROR401 Schema
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - updatePhysicalAddress - ERROR401 Schema$")
    public void bosUpdatePhysicalAddressError401Schema() throws Exception {
        Logger.logStep("BOS - updatePhysicalAddress - ERROR401 Schema");
        Response response = getUpdatePhysicalAddress(getBody(ResponseType.ERROR401));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.UpdatePhysicalAddress), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(updatePhysicalAddress401ErrorCode);
        assertStrictJSONSchema(response, errorUnknownSchema, API.updatePhysicalAddress);
    }

    /**
     * Step:updatePhysicalAddress check Unknown Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - updatePhysicalAddress - Unknown message$")
    public void bosUpdatePhysicalAddressUnknownMessage() throws Exception {
        Logger.logStep("BOS - updatePhysicalAddress - Unknown message");
        Response response = getUpdatePhysicalAddress(getBody(ResponseType.UNKNOWN));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(bosErrorUnknown);
        assertStrictJSONSchema(response, errorUnknownSchema, API.updatePhysicalAddress);
    }

}

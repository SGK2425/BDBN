package com.quantum.steps.api.bos.purchaseSecureForms;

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

public class BOS_PurchaseTFSA extends BOS_Base {
    private static final String purchaseTFSA = getSchemaPathWithFileName("purchaseTFSA.json");
    private static final String purchaseTFSA401Error = getSchemaPathWithFileName("error401purchaseTFSA.json");
    private static final String purchaseTFSA400Error = getSchemaPathWithFileName("error400purchaseTFSA.json");
    private static final String purchaseTFSAUnknownError = getSchemaPathWithFileName("errorUnknown.json");


    /**
     * purchaseTFSA TFSA
     *
     * @param body - JSONObject body
     * @return
     * @throws Exception
     */
    private Response purchaseTFSA(JSONObject body) throws Exception {
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.purchaseTFSA);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();
        reqBody = body;

        request = requestBuilder(Node.purchaseTFSA, reqHdr, reqBody);

        // Verify request
        response = sendRequest(request, Method.POST, url);
        response.getBody().prettyPeek();
        return response;
    }

    private JSONObject getBody(ResponseType whatBodyType) throws Exception {
        // Request Body
        JSONObject BodyRq = new JSONObject();
        JSONObject contactInfo = new JSONObject();
        String chqAcct = getDataFromJson("actSummary", "Chequing");

        switch (whatBodyType) {
            case SUCCESS:
                BodyRq.put(Key.firstName, "cus");
                BodyRq.put(Key.lastName, "bmo");
                BodyRq.put(Key.accountIndex, "0");
                BodyRq.put(Key.amountInvest, "100");
                BodyRq.put(Key.contributingExisting, "no");
                BodyRq.put(Key.existingAccountIndex, "");
                BodyRq.put(Key.dobMonth, "01");
                BodyRq.put(Key.dobDay, "11");
                BodyRq.put(Key.dobYear, "1999");
                BodyRq.put(Key.occupation, "teacher");
                BodyRq.put(Key.occupationDescription, "");
                BodyRq.put(Key.employmentStatus, "full-time");
                BodyRq.put(Key.sin, "999999998");
                BodyRq.put(Key.referenceNumber, "");

                contactInfo.put(Key.streetNumber, "120");
                contactInfo.put(Key.streetName, "Bloor");
                contactInfo.put(Key.unitNumber, "22");
                contactInfo.put(Key.city, "Toronto");
                contactInfo.put(Key.province, "ON");
                contactInfo.put(Key.country, "Canada");
                contactInfo.put(Key.postalCode, "M4Y");

                BodyRq.put(Key.contactInfo, contactInfo);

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

    /**
     * Secure Forms - Purchase Secure Forms PurchaseTFSA
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Secure Forms - Purchase Secure Forms PurchaseTFSA$")
    public void bosSecureFormsPurchaseTFSA() throws Exception {
        Logger.logStep("BOS - Secure Forms - Purchase Secure Forms PurchaseTFSA");
        JSONObject body = this.getBody(ResponseType.SUCCESS);
        Response response = purchaseTFSA(body);
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.purchaseTFSA), response);
        // validate schema
        File responseSchema = new File(purchaseTFSA);
        assertStrictJSONSchema(response, responseSchema, API.purchaseTFSA);
    }

    /**
     * Secure Forms - Purchase Secure Forms PurchaseTFSA Unknown Error Message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Purchase Secure Forms PurchaseTFSA Unknown message$")
    public void bosSecureFormsPurchaseTFSAUnknownMessage() throws Exception {
        Logger.logStep("BOS - Secure Forms - Purchase Secure Forms PurchaseTFSA Unknown Error");
        JSONObject body = this.getBody(ResponseType.UNKNOWN);
        Response response = purchaseTFSA(body);
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(purchaseTFSAUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.purchaseTFSA);
    }
}

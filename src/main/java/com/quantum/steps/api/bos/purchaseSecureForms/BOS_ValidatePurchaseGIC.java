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

public class BOS_ValidatePurchaseGIC extends BOS_Base {
    private static final String validatePurchaseGIC = getSchemaPathWithFileName("validatePurchaseGIC.json");
    private static final String validatePurchaseGIC401Error = getSchemaPathWithFileName("error401.json");
    private static final String validatePurchaseGIC400Error = getSchemaPathWithFileName("error400validatePurchaseGIC.json");
    private static final String validatePurchaseGICUnknownError = getSchemaPathWithFileName("errorUnknown.json");


    /**
     * validatePurchaseGIC call
     *
     * @param body - JSON
     * @return
     * @throws Exception
     */
    private Response validatePurchaseGIC(JSONObject body) throws Exception {
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.validatePurchaseGIC);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();
        reqBody = body;

        request = requestBuilder(Node.validatePurchaseGIC, reqHdr, reqBody);

        // Verify request
        response = sendRequest(request, Method.POST, url);
        response.getBody().prettyPeek();
        return response;
    }

    private JSONObject getBody(ResponseType whatBodyType) throws Exception {
        // Request Body
        JSONObject BodyRq = new JSONObject();
        int [] rates = new int[]{0};
        String chqAcct = getDataFromJson("actSummary", "Chequing");
        switch (whatBodyType) {
            case SUCCESS:
                BodyRq.put(Key.name, "Joe Doe");
                BodyRq.put(Key.address, "4881 YONGE ST");
                BodyRq.put(Key.city, "NORTH YORK");
                BodyRq.put(Key.province, "ON");
                BodyRq.put(Key.postalCode, "M2N5X3");
                BodyRq.put(Key.homePhone, "222-989-8989");
                BodyRq.put(Key.businessPhone, "900-549-0935");
                BodyRq.put(Key.sin, "784 113 284");
                BodyRq.put(Key.dob, "11-11-1958");
                BodyRq.put(Key.occupation, "Clergy");
                BodyRq.put(Key.occupationDescription, "Office Job");
                BodyRq.put(Key.employmentStatus, "Full Time");
                BodyRq.put(Key.accountToDebit, chqAcct);
                BodyRq.put(Key.contributeInExistingAccount, "new");
                BodyRq.put(Key.existingAccountNumber, chqAcct);
                BodyRq.put(Key.coOwner, "yes");
                BodyRq.put(Key.coOwnerFirstName, "Mary");
                BodyRq.put(Key.coOwnerLastName, "Doe");
                BodyRq.put(Key.coOwnerDob, "10-4-1961");
                BodyRq.put(Key.coOwnerSin, "999 999 998");
                BodyRq.put(Key.product, "cashable");
                BodyRq.put(Key.term, "1 Year");
                BodyRq.put(Key.frequency, "Annual Compound");
                BodyRq.put(Key.contribution, "1000.00");
                BodyRq.put(Key.contributionOption, "new");
                BodyRq.put(Key.renewal, "Pay to my account");
                BodyRq.put(Key.airMilesNumber, "555555555555");
                BodyRq.put(Key.rates, rates);
                BodyRq.put(Key.validated, true);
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
     * Step:  Secure Forms - Purchase Secure Forms Validate Purchase GIC
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Secure Forms - Purchase Secure Forms Validate Purchase GIC$")
    public void bosPurchaseSecureFormsValidatePurchaseGIC() throws Exception {
        Logger.logStep("BOS - Secure Forms - Purchase Secure Forms Validate Purchase GIC");
        JSONObject body = this.getBody(ResponseType.SUCCESS);
        Response response = validatePurchaseGIC(body);
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.validatePurchaseGIC), response);
        // validate schema
        File responseSchema = new File(validatePurchaseGIC);
        assertStrictJSONSchema(response, responseSchema, validatePurchaseGIC);
    }

    /**
     * Step: Secure Forms - Purchase Secure Forms Validate Purchase GIC Unknown Error Message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Purchase Secure Forms Validate Purchase GIC Unknown message$")
    public void bosPurchaseSecureFormsValidatePurchaseGICUnknownMessage() throws Exception {
        Logger.logStep("BOS - Secure Forms - Purchase Secure Forms Validate Purchase GIC Unknown Error");
        JSONObject body = this.getBody(ResponseType.UNKNOWN);
        Response response = validatePurchaseGIC(body);
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(validatePurchaseGICUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.validatePurchaseGIC);
    }
}

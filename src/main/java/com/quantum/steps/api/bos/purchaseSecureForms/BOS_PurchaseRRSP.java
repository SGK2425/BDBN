package com.quantum.steps.api.bos.purchaseSecureForms;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.PendingException;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

import java.io.File;

public class BOS_PurchaseRRSP extends BOS_Base {
    private static final String purchaseRRSP = getSchemaPathWithFileName("purchaseRRSP.json");
    private static final String purchaseRRSP401Error = getSchemaPathWithFileName("error401purchaseRRSP.json");
    private static final String purchaseRRSP400Error = getSchemaPathWithFileName("error400purchaseRRSP.json");
    private static final String purchaseRRSPUnknownError = getSchemaPathWithFileName("errorUnknown.json");


    /**
     * purchase RRSP
     *
     * @param body - json body
     * @return
     * @throws Exception
     */
    private Response purchaseRRSP(JSONObject body) throws Exception {
        JSONObject reqBody = null;
        String url = String.format("%s%s", URL_Base, API.purchaseRRSP);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();
        reqBody = body;

        request = requestBuilder(Node.purchaseRRSP, reqHdr, reqBody);

        // Verify request
        response = sendRequest(request, Method.POST, url);
        response.getBody().prettyPeek();
        return response;
    }

    private JSONObject getBody(ResponseType whatBodyType) throws Exception {
        // Request Body
        JSONObject BodyRq = new JSONObject();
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
                BodyRq.put(Key.product, "ricRRSP");
                BodyRq.put(Key.term, "1 Year");
                BodyRq.put(Key.frequency, "Annual Payment to RRSP");
                BodyRq.put(Key.contribution, "1500.00");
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
     * Step: Credit Card Secure Forms - Purchase Secure Forms Purchase RRSP
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Secure Forms - Purchase Secure Forms Purchase RRSP$")
    public void bosSecureFormsPurchaseSecureFormsPurchaseRRSP() throws Exception {
        Logger.logStep("BOS - Secure Forms - Purchase Secure Forms Purchase RRSP");
        JSONObject body = this.getBody(ResponseType.SUCCESS);
        Response response = purchaseRRSP(body);
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.purchaseRRSP), response);
        // validate schema
        File responseSchema = new File(purchaseRRSP);
        assertStrictJSONSchema(response, responseSchema, API.purchaseRRSP);
    }

    /**
     * Step: Credit Card Secure Forms - Purchase Secure Forms Purchase RRSP Unknown Error Message
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Purchase Secure Forms Purchase RRSP Unknown message$")
    public void bosSecureFormsPurchaseSecureFormsPurchaseRRSPUnknownMessage() throws Exception {
        Logger.logStep("BOS - Secure Forms - Purchase Secure Forms Purchase RRSP Unknown Error");
        JSONObject body = this.getBody(ResponseType.UNKNOWN);
        Response response = purchaseRRSP(body);
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(purchaseRRSPUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.purchaseRRSP);
    }
}


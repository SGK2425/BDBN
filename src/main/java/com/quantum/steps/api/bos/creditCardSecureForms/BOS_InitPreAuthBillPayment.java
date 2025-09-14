package com.quantum.steps.api.bos.creditCardSecureForms;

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
import java.util.*;

public class BOS_InitPreAuthBillPayment extends BOS_Base {

    private static final String initPreAuthBillPayment = getSchemaPath("creditCardSecureForms", "initPreAuthBillPayment.json");
    private static final String initPreAuthBillPayment401Error = getSchemaPath("creditCardSecureForms", "error401initPreAuthBillPayment.json");
    private static final String initPreAuthBillPayment400Error = getSchemaPath("creditCardSecureForms", "error400initPreAuthBillPayment.json");
    private static final String initPreAuthBillPaymentUnknownError = getSchemaPath("creditCardSecureForms", "errorUnknownInitPreAuthBillPayment.json");
    HashMap<String, Integer> actIndexes = new HashMap<>();

    /**
     * init Preauth Bill Payment call
     *
     * @param reqBody - request json body
     * @return
     * @throws Exception
     */
    private Response initPreAuthBillPayment(JSONObject reqBody) throws Exception {
        // URL to increase limit
        String url = String.format("%s%s", URL_Base, API.initPreAuthBP);
        Logger.logComment(url);

        Response response;
        RequestSpecification request = getRequestHeader();

        // Request Header
        JSONObject reqHdr = getHdrRq();

        request = requestBuilder(Node.initPreAuthBillPayment, reqHdr, reqBody);

        // Verify request
        response = sendRequest(request, Method.POST, url);
        response.getBody().prettyPeek();

        return response;
    }

    private JSONObject getBody(ResponseType whatBodyType) throws Exception {
        // Request Body
        JSONObject BodyRq = new JSONObject();
        List<String> cardList = new ArrayList<>();

        switch (whatBodyType) {
            case SUCCESS:
                actIndexes = getAcctIndexes();
                cardList.add(AutomationData.getCardNumber());
                String creditCard = AutomationData.getFirstVisaCard();
                BodyRq.put(Key.ccAccountIndex, getAcctIndexForAccount(AutomationData.ACCT_CATEGORY.CREDITCARD,
                        formatAccount(AutomationData.ACCT_CATEGORY.CREDITCARD, creditCard)));
                BodyRq.put(Key.cardList, cardList);
                break;
            case ERROR400:
                break;
            case ERROR401:
                break;
            case UNKNOWN:
                BodyRq.put("error", "expected");
                break;
            default:
                break;

        }

        return BodyRq;
    }

    /**
     * get list of accounts and indexes from verifyCredentials call
     *
     * @return
     * @throws Exception
     */
    private HashMap<String, Integer> getAcctIndexes() throws Exception {
        HashMap<String, Integer> actIndexes = new HashMap<>();
        List<Map<String, Object>> productList = getAuthenticateResponse().jsonPath()
                .getList(String.format("%s.%s.%s.%s.%s", getResponseNode(Node.authenticate), BodyRs, "mySummary", "categories", "products.flatten()"));

        productList.forEach(product -> {
            if (product != null) {
                actIndexes.put(((String) product.get("accountNumber")).replaceAll("[\\s-]+", ""), (Integer) product.get("accountIndex"));
            }
        });
        return actIndexes;
    }

    /**
     * get Random index from accts to pass it to API call - Success one
     *
     * @param acctsIndex
     * @return
     */
    private static Integer getRandomIndex(HashMap<String, Integer> acctsIndex) {
        Random random = new Random();
        List<String> keys = new ArrayList<String>(acctsIndex.keySet());
        String randomKey = keys.get(random.nextInt(keys.size()));
        Integer acctIndex = acctsIndex.get(randomKey);

        return acctIndex;
    }

    private void requestInitPreAuthBillPaymentMalicious() throws Exception {
        JSONObject reqBody;
        String url = String.format("%s%s", URL_Base, API.initPreAuthBP);
        Logger.logComment("Malicious test for: " + url);
        reqBody = getBody(ResponseType.SUCCESS);
        // setup initial objects for recursive call
        setJsonToBeParsedForMalicious(reqBody);
        setMaliciousJsons(new ArrayList<>());
        maliciousCallRecursive("", "", reqBody, 0, Method.POST, Node.initPreAuthBillPayment, url);
    }

    /**
     * Step: Credit Card Secure Forms - Init Bill Payment
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Secure Forms - Init BillPayment$")
    public void bosSecureFormsInitBillPayment() throws Exception {
        Logger.logStep("BOS - Credit Card Secure Forms - Init BillPayment");
        Response response = initPreAuthBillPayment(getBody(ResponseType.SUCCESS));
        // Check status code correct to ensure got a response back
        assertBOSCallSuccess(getResponseNode(Node.initPreAuthBillPayment), response);
        // validate schema
        File successSchema = new File(initPreAuthBillPayment);
        assertStrictJSONSchema(response, successSchema, API.initPreAuthBP);
    }

    /**
     * Step: Credit Card Secure Forms - Init Bill Payment Unknown Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - Secure Forms - Init BillPayment Unknown error message$")
    public void bosSecureFormsInitBillPaymentunknownMessage() throws Exception {
        Logger.logStep("BOS - Credit Card Secure Forms - Init BillPayment Unknown Error");
        Response response = initPreAuthBillPayment(getBody(ResponseType.UNKNOWN));
        // Check status code correct to ensure got a response back
        assertBOSCall(getResponseNode(Node.unKnown), response, "Error");
        // validate schema
        File errorUnknownSchema = new File(initPreAuthBillPaymentUnknownError);
        assertStrictJSONSchema(response, errorUnknownSchema, API.initPreAuthBP);
    }

    /* * Step: Secure Forms : Init PreAuth BillPayment Malicious
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Secure Forms : Init PreAuth BillPayment Malicious")
    public void bosSecureFormsInitPreAuthBillPaymentMalicious() throws Exception {
        Logger.logStep("BOS - Secure Forms : Init PreAuth BillPayment Malicious");
        requestInitPreAuthBillPaymentMalicious();
    }
}

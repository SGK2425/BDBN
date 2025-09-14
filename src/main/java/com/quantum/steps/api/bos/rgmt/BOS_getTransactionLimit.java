package com.quantum.steps.api.bos.rgmt;
import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;
import org.testng.Assert;
import java.util.HashMap;
import java.util.Map;

import static com.quantum.steps.PageObject_Base.rgmtContacts;

public class BOS_getTransactionLimit extends BOS_Base {

    static ThreadLocal<Response> rgmtTransactionLimitResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API get getTransactionLimit
     *
     * @return response
     * @throws Exception
     */
    private static Response getTransactionLimit(JSONObject body) throws Exception {
        Logger.logAction("BOS - RGMT : Get RGMT Transaction Limit for country");
        // URL getFXQuote
        String url = String.format("%s%s", URL_Base, BOS_Base.API.getTransactionLimit);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(BOS_Base.Node.getTransactionLimit, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * BOS API - get request body for getTransactionLimit
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody() throws Exception {
        String countryName = rgmtContacts.getCountryName();
        if (countryName.contains(LocaleWeb.RGMT.rgmtBMOHarris)){ countryName = countryName.replace(LocaleWeb.RGMT.rgmtBMOHarris,""); }
        String countryCode = BOS_retrieveRDMDataset.getCountryCodeFromName(countryName);
        String recipientCountryCode = BOS_retrieveRDMDataset.getRDMDatasetCountryCodeBase().get(countryCode).get(BOS_Base.Key.rgmtDestinationCountryCode);
        String receiverCurrencyCode = BOS_retrieveRDMDataset.getRDMDatasetCountryCodeBase().get(countryCode).get(BOS_Base.Key.rgmtDestinationCurrency);
        String senderCountryCode = BOS_retrieveRDMDataset.getRDMDatasetCountryCodeBase().get(countryCode).get(BOS_Base.Key.rgmtSourceCountryCode);
        String senderCurrencyCode = BOS_retrieveRDMDataset.getRDMDatasetCountryCodeBase().get(countryCode).get(BOS_Base.Key.rgmtSourceCurrency);
        String debitCardNumber = AutomationData.getLoginCardNumber();
        JSONObject BodyRq = new JSONObject();
        BodyRq.put(Key.rgmtDebitCardNumber, debitCardNumber);
        BodyRq.put(Key.rgmtTransactionDestinationCountryCode, recipientCountryCode);
        BodyRq.put(Key.rgmtDestinationCurrencyCode, receiverCurrencyCode);
        BodyRq.put(Key.rgmtTransactionSourceCountryCode, senderCountryCode);
        BodyRq.put(Key.rgmtSourceCurrencyCode, senderCurrencyCode);
        return BodyRq;
    }

    /*
     **************************************** Step Methods ****************************************
     * public methods that call the individual API's above and perform validation / logic based on step requirement
     */

    /**
     * Step: Get RGMT Transaction Limit
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - RGMT : Get RGMT Transaction Limit for country$")
    public static Response bosGetRGMTgetTransactionLimitResponse() throws Exception {
        Logger.logStep("BOS - RGMT : Get RGMT Transaction Limit for country");
        Response response = getTransactionLimit(getBody());
        assertBOSCallSuccess(getResponseNode(Node.getTransactionLimit), response);
        setTransactionLimit(response);
        getRGMTTransactionLimit();
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Get RGMT Transaction Limit List Response
     *
     * @param response original rgmtTransactionLimitResponse response
     * @throws Exception
     */
    public static void setTransactionLimit(Response response) {
        rgmtTransactionLimitResponse.set(response);
    }

    /**
     * Get RGMT rgmtTransactionLimitResponse List Response
     *
     * @throws Exception
     */
    public static Response getTransactionLimit() {
        return rgmtTransactionLimitResponse.get();
    }

    /**
     * Get Transaction Limit
     *
     * @return Map<String,String> of Transaction Limit Info
     * @throws Exception
     */
    public static Map<String, String> getRGMTTransactionLimit() throws Exception {
        Assert.assertNotNull(getTransactionLimit(), String.format("Get RGMT FX Quote Response is null"));
        Map transactionLimit = getTransactionLimit().jsonPath().getMap(String.format("%s.%s", getResponseNode(Node.getTransactionLimit), BodyRs));
        Float availableFundTransferBalance = (Float) transactionLimit.get(Key.rgmtAvailableFundTransferBalance);
        Map<String,String> fxQuoteMap = new HashMap();
        fxQuoteMap.put(Key.rgmtAvailableFundTransferBalance, Float.toString(availableFundTransferBalance));
        return fxQuoteMap;
    }
}


package com.quantum.steps.api.bos.accountTransfers;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;
import org.testng.Assert;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BOS_ExchangeRate extends BOS_Base {

    static ThreadLocal<Response> exchangeRateResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API Exchange Rate
     *
     * @return response
     * @throws Exception
     */
    private static Response exchangeRate(JSONObject bodyRq) throws Exception {
        Logger.logAction("BOS - Exchange Rate");
        // URL to Exchange Rate
        String url = String.format("%s%s", URL_Base, API.exchangeRate);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.exchangeRate, HdrRq, bodyRq);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - Exchange Rate
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                // Get Accounts for Cross Currency transfers
                List<Map> accountsFrom = BOS_InitTransfer.getAccountsWithCondition(Key.fromList, CAD);
                List<Map> accountsTo = BOS_InitTransfer.getAccountsWithCondition(Key.toList, USD);
                // Assert that accounts are available
                Assert.assertTrue(accountsFrom.size() > 0, "No Accounts available to Transfer From");
                Assert.assertTrue(accountsTo.size() > 0, "No Accounts available to Transfer To");
                BodyRq.put(Key.accountFrom, accountsFrom.get(0).get(Key.index));
                BodyRq.put(Key.accountTo, accountsTo.get(0).get(Key.index));
                BodyRq.put(Key.amount, defaultAmount);
                BodyRq.put(Key.currency, CAD);
                return BodyRq;
            case ERROR400:
                break;
            case ERROR401:
                break;
            case UNKNOWN:
                break;
            default:
                break;
        }
        return null;
    }

    /*
     **************************************** Step Methods ****************************************
     * public methods that call the individual API's above and perform validation / logic based on step requirement
     */

    /**
     * Step: Account Transfers : Exchange Rate
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Account Transfers : Exchange Rate")
    public static Response bosExchangeRate() throws Exception {
        Logger.logStep("BOS - Account Transfers : Exchange Rate");
        // Initiate Exchange Rate Request
        Response response = exchangeRate(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.exchangeRate), response);
        setExchangeRateResponse(response);
        return response;
    }

    /**
     * Get Exchange Rate Response globally
     *
     * @throws Exception
     */
    public static Response getExchangeRateResponse() {
        return exchangeRateResponse.get();
    }

    /**
     * Set Exchange Rate Response globally so it can be used later
     *
     * @param value original exchange rate response whenever the exchange rate API call is being made
     * @throws Exception
     */
    public static void setExchangeRateResponse(Response value) {
        exchangeRateResponse.set(value);
    }

    /**
     * Exchange Rate - Get Exchange Rate from API
     *
     * @param fromIndex - Index of From Account
     * @param toIndex   - Index of To Account
     * @param amount    - Amount getting transformed
     * @param currency  - Base currency of Amount (CAD/USD)
     * @throws Exception
     */
    public static void bosExchangeRate(String fromIndex, String toIndex, String amount, String currency) throws Exception {
        Logger.logStep("BOS - Account Transfers : Exchange Rate");
        //Exchange Rate Request API call
        JSONObject BodyRq = new JSONObject();
        BodyRq.put(Key.accountFrom, fromIndex);
        BodyRq.put(Key.accountTo, toIndex);
        BodyRq.put(Key.amount, amount);
        BodyRq.put(Key.currency, currency);
        Response response = exchangeRate(BodyRq);
        assertBOSCallSuccess(getResponseNode(Node.exchangeRate), response);
        setExchangeRateResponse(response);
    }

    /**
     * Exchange Rate - Get Exchange Rate Values from API
     *
     * @return Map - Map with Values of Amount,Key,Currency
     * @throws Exception
     */
    public static HashMap<String, Object> bosExchangeRateValuesMap() throws Exception {
        String respAmount = getExchangeRateResponse().jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.exchangeRate), BodyRs, Key.amount));
        String rate = getExchangeRateResponse().jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.exchangeRate), BodyRs, Key.rate));
        String respCurrency = getExchangeRateResponse().jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.exchangeRate), BodyRs, Key.currency));
        String convertedAmount = getExchangeRateResponse().jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.exchangeRate), BodyRs, Key.convertedAmount));
        Object warnings = getExchangeRateResponse().jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.exchangeRate), BodyRs, Key.warnings));
        HashMap<String, Object> exchangeRes = new HashMap<>();
        exchangeRes.put(Key.amount, respAmount);
        exchangeRes.put(Key.rate, rate);
        exchangeRes.put(Key.currency, respCurrency);
        exchangeRes.put(Key.convertedAmount,convertedAmount);
        exchangeRes.put(Key.warnings,warnings);
        return exchangeRes;

    }


}

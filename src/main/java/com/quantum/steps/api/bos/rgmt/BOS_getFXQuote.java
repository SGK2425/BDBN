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

public class BOS_getFXQuote extends BOS_Base{

    static ThreadLocal<Response> FXQuoteResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API get getFXQuote
     *
     * @param body - getFXQuote request body
     * @return response
     * @throws Exception
     */
    private static Response getFXQuote(JSONObject body) throws Exception {
        Logger.logAction("BOS - RGMT : Get RGMT FX Quote");
        // URL getFXQuote
        String url = String.format("%s%s", URL_Base, BOS_Base.API.getFXQuote);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(BOS_Base.Node.getFXQuote, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * BOS API - get request body for getFXQuote
     * @param amount - Amount to get exchange
     * @param currency - Currency code
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(String amount, String currency) throws Exception {
        String countryName = rgmtContacts.getCountryName();
        Boolean bmoHarrisData = false;
        if (countryName.contains(LocaleWeb.RGMT.rgmtBMOHarris)){
            countryName = countryName.replace(LocaleWeb.RGMT.rgmtBMOHarris,"");
            bmoHarrisData = true;
            rgmtContacts.setCountryName(countryName);
        }
        String countryCode = BOS_retrieveRDMDataset.getCountryCodeFromName(countryName);
        String recipientCountryCode = BOS_retrieveRDMDataset.getRDMDatasetCountryCodeBase().get(countryCode).get(BOS_Base.Key.rgmtDestinationCountryCode);
        String receiverCurrencyCode = BOS_retrieveRDMDataset.getRDMDatasetCountryCodeBase().get(countryCode).get(BOS_Base.Key.rgmtDestinationCurrency);
        String recipientBankIdType = BOS_retrieveRDMDataset.getRDMDatasetCountryCodeBase().get(countryCode).get(BOS_Base.Key.rgmtBankIdType);
        String paymentType = BOS_retrieveRDMDataset.getRDMDatasetCountryCodeBase().get(countryCode).get(BOS_Base.Key.rgmtPaymentType);
        String senderCurrencyCode = BOS_retrieveRDMDataset.getRDMDatasetCountryCodeBase().get(countryCode).get(BOS_Base.Key.rgmtSourceCurrency);
        if (currency.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCurrencyUSD)){senderCurrencyCode = LocaleWeb.RGMT.rgmtCurrencyUSD;}
        String recipientAccountNumber = null;
        String recipientBankId = null;
        String recipientBankCode = null;
        String countryName1 = rgmtContacts.getCountryName();
        if ((countryName1.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryBangladesh)) || (countryName1.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountrySriLanka))) {
            if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryBangladesh)){
                recipientAccountNumber = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectBangladesh).split("/")[1];
                recipientBankId = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectBangladesh).split("/")[5];
                recipientBankCode = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectBangladesh).split("/")[6];
            }
            if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountrySriLanka)){
                recipientAccountNumber = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtCountrySriLanka).split("/")[1];
                recipientBankId = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtCountrySriLanka).split("/")[5];
                recipientBankCode = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtCountrySriLanka).split("/")[6];
            }
        }
        else {
            if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryIndia)){
                recipientBankId = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectIndia).split("/")[2];
                recipientAccountNumber = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectIndia).split("/")[1];
            }
            if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryEgypt)){
                recipientBankId = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectEgypt).split("/")[2];
                recipientAccountNumber = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectEgypt).split("/")[1];
            }
            if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUganda)){
                recipientBankId = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectUganda).split("/")[2];
                recipientAccountNumber = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectUganda).split("/")[1];
            }
            if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryPhilippines)){
                recipientBankId = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectPhilippines).split("/")[2];
                recipientAccountNumber = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectPhilippines).split("/")[1];
            }
            if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryVietnam)){
                recipientBankId = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectVietnam).split("/")[2];
                recipientAccountNumber = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectVietnam).split("/")[1];
            }
            if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUS)){
                if (bmoHarrisData){
                    String selectCountryName = LocaleWeb.RGMT.rgmtSelectUnitedStates.replace(" ","")+"-"+LocaleWeb.RGMT.rgmtBMOHarris.trim();
                    recipientBankId = AutomationData.getCountryBankInfo(selectCountryName).split("/")[2];
                    recipientAccountNumber = AutomationData.getCountryBankInfo(selectCountryName).split("/")[1];
                }else{
                    recipientBankId = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectUnitedStates).split("/")[2];
                    recipientAccountNumber = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectUnitedStates).split("/")[1];
                }
            }
            if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryHongkong)){
                recipientBankId = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectHongKong).split("/")[2];
                recipientAccountNumber = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectHongKong).split("/")[1];
            }
            if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryKorea)){
                recipientBankId = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectKorea).split("/")[2];
                recipientAccountNumber = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectKorea).split("/")[1];
            }
            if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryJamaica)){
                recipientBankId = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectJamaica).split("/")[2];
                recipientAccountNumber = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectJamaica).split("/")[1];
            }
            if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUK)){ recipientBankId = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectUnitedKingdom).split("/")[2]; }
            if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryPoland)){ recipientBankId = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectPoland).split("/")[2]; }
            if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryGermany)){ recipientBankId = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectGermany).split("/")[2]; }
            if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryAustria)){ recipientBankId = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectAustria).split("/")[2]; }
            if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryNetherland)){ recipientBankId = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectNetherland).split("/")[2]; }
        }
        String senderAccountNumber = AutomationData.getChequingAccount();
        JSONObject BodyRq = new JSONObject();
        BodyRq.put(Key.rgmtFeeIncluded, false);
        BodyRq.put(Key.rgmtPaymentTypePayload, paymentType);
        BodyRq.put(Key.rgmtReceiverCurrencyCode, receiverCurrencyCode);
        if (recipientBankIdType.equalsIgnoreCase(LocaleWeb.RGMT.rgmtIBAN)) {
            recipientAccountNumber = recipientBankId;
        }
        BodyRq.put(Key.rgmtRecipientAccountNumber, recipientAccountNumber);
        if (countryName1.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountrySriLanka)) {
            BodyRq.put(Key.rgmtRecipientBankCode, recipientBankCode);
        }
        BodyRq.put(Key.rgmtRecipientBankId, recipientBankId);
        BodyRq.put(Key.rgmtRecipientBankIdType, recipientBankIdType);
        BodyRq.put(Key.rgmtRecipientCountryCode, recipientCountryCode);
        BodyRq.put(Key.rgmtSenderAccountNumber, senderAccountNumber);
        BodyRq.put(Key.rgmtSenderCurrencyCode, senderCurrencyCode);
        BodyRq.put(Key.rgmtTransactionReferenceId, Long.toString(System.currentTimeMillis()));
        BodyRq.put(Key.rgmtTransferAmount, amount);
        BodyRq.put(Key.rgmtTransferCurrencyCode, currency);
        return BodyRq;
    }

    /**
     * Body for BOS API - get Reverse FXQuote
     * @param amount - Amount to get exchange
     * @param currency - Currency code
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getReverseFXBody(String amount, String currency) throws Exception {
        Boolean bmoHarrisData = false;
        String countryName = rgmtContacts.getCountryName();
        if (countryName.contains(LocaleWeb.RGMT.rgmtBMOHarris)){
            countryName = countryName.replace(LocaleWeb.RGMT.rgmtBMOHarris,"");
            bmoHarrisData = true;
            rgmtContacts.setCountryName(countryName);
        }
        String countryCode = BOS_retrieveRDMDataset.getCountryCodeFromName(countryName);
        String recipientCountryCode = BOS_retrieveRDMDataset.getRDMDatasetCountryCodeBase().get(countryCode).get(BOS_Base.Key.rgmtDestinationCountryCode);
        String receiverCurrencyCode = BOS_retrieveRDMDataset.getRDMDatasetCountryCodeBase().get(countryCode).get(BOS_Base.Key.rgmtDestinationCurrency);
        String recipientBankIdType = BOS_retrieveRDMDataset.getRDMDatasetCountryCodeBase().get(countryCode).get(BOS_Base.Key.rgmtBankIdType);
        String paymentType = BOS_retrieveRDMDataset.getRDMDatasetCountryCodeBase().get(countryCode).get(BOS_Base.Key.rgmtPaymentType);
        String senderCurrencyCode = BOS_retrieveRDMDataset.getRDMDatasetCountryCodeBase().get(countryCode).get(BOS_Base.Key.rgmtSourceCurrency);
        String recipientAccountNumber = null;
        String recipientBankId = null;
        String recipientBankCode = null;
        String countryName1 = rgmtContacts.getCountryName();
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUS)){
            if (bmoHarrisData){
                String selectCountryName = LocaleWeb.RGMT.rgmtSelectUnitedStates.replace(" ","")+"-"+LocaleWeb.RGMT.rgmtBMOHarris.trim();
                recipientBankId = AutomationData.getCountryBankInfo(selectCountryName).split("/")[2];
                recipientAccountNumber = AutomationData.getCountryBankInfo(selectCountryName).split("/")[1];
            }else{
                recipientBankId = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectUnitedStates).split("/")[2];
                recipientAccountNumber = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectUnitedStates).split("/")[1];
            }
        }
        String senderAccountNumber = AutomationData.getChequingAccount();
        JSONObject BodyRq = new JSONObject();
        BodyRq.put(Key.rgmtFeeIncluded, false);
        BodyRq.put(Key.rgmtPaymentTypePayload, paymentType);
        BodyRq.put(Key.rgmtReceiverCurrencyCode, receiverCurrencyCode);
        BodyRq.put(Key.rgmtRecipientAccountNumber, recipientAccountNumber);
        BodyRq.put(Key.rgmtRecipientBankId, recipientBankId);
        BodyRq.put(Key.rgmtRecipientBankIdType, recipientBankIdType);
        BodyRq.put(Key.rgmtRecipientCountryCode, recipientCountryCode);
        BodyRq.put(Key.rgmtSenderAccountNumber, senderAccountNumber);
        BodyRq.put(Key.rgmtSenderCurrencyCode, senderCurrencyCode);
        BodyRq.put(Key.rgmtTransactionReferenceId, Long.toString(System.currentTimeMillis()));
        BodyRq.put(Key.rgmtTransferAmount, amount);
        BodyRq.put(Key.rgmtTransferCurrencyCode, currency);
        return BodyRq;
    }

    /*
     **************************************** Step Methods ****************************************
     * public methods that call the individual API's above and perform validation / logic based on step requirement
     */

    /**
     * Step: Get RGMT FX Quote
     * @param amount - Amount to get FX Quote
     * @param currency - Currency code
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - RGMT : Get RGMT FX Quote amount \"(.+)\" in \"(.+)\"$")
    public static Response bosGetRGMTFXQuoteForCountry(String amount, String currency) throws Exception {
        Logger.logStep("BOS - RGMT : Get RGMT FX Quote");
        Response response = getFXQuote(getBody(amount, currency));
        assertBOSCallSuccess(getResponseNode(Node.getFXQuote), response);
        setFXQuoteResponse(response);
        getRGMTFXQuote();
        return response;
    }

    /**
     * Step: Get RGMT Reverse FX Quote
     * @param amount - Amount to get FX Quote
     * @param currency - Currency code
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - RGMT : Get RGMT FX Reverse Quote amount \"(.+)\" in \"(.+)\"$")
    public static Response bosGetRGMTRevereseFXQuoteForCountry(String amount, String currency) throws Exception {
        Logger.logStep("BOS - RGMT : Get RGMT FX Quote");
        Response response = getFXQuote(getReverseFXBody(amount, currency));
        assertBOSCallSuccess(getResponseNode(Node.getFXQuote), response);
        setFXQuoteResponse(response);
        getRGMTFXQuote();
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Get RGMT FXQuote List Response
     * @param response original FXQuote response
     * @throws Exception
     */
    public static void setFXQuoteResponse(Response response) {
        FXQuoteResponse.set(response);
    }

    /**
     * Get RGMT FXQuote List Response
     *
     * @throws Exception
     */
    public static Response getFXQuoteResponse() {
        return FXQuoteResponse.get();
    }

    /**
     * Get RGMT FX Quote
     *
     * @return Map<String,String> of FX Quote Info
     * @throws Exception
     */
    public static Map<String, String> getRGMTFXQuote() throws Exception {
        Assert.assertNotNull(getFXQuoteResponse(), String.format("Get RGMT FX Quote Response is null"));
        Map fxQuote = getFXQuoteResponse().jsonPath().getMap(String.format("%s.%s", getResponseNode(Node.getFXQuote), BodyRs));
        String transactionReferenceId = (String) fxQuote.get(Key.rgmtTransactionReferenceId);
        Map principalAmount = (Map) fxQuote.get(Key.rgmtPrincipalAmount);
        Float prinAmount = (Float) principalAmount.get(Key.rgmtPrinAmount);
        String prinCurrency = (String) principalAmount.get(Key.rgmtPrinCurrency);
        Map creditedAmount = (Map) fxQuote.get(Key.rgmtCreditedAmount);
        Float credAmount = (Float) creditedAmount.get(Key.rgmtCredAmount);
        String credCurrency = (String) creditedAmount.get(Key.rgmtCredCurrency);
        String quoteFxRate = (String) fxQuote.get(Key.rgmtQuoteFxRate);
        Map<String,String> fxQuoteMap = new HashMap();
        fxQuoteMap.put(Key.rgmtCreditedAmount, Float.toString(credAmount));
        fxQuoteMap.put(Key.rgmtPrincipalAmount, Float.toString(prinAmount));
        fxQuoteMap.put(Key.rgmtCredCurrencyKey, credCurrency);
        fxQuoteMap.put(Key.rgmtPrincipleCurrencyKey, prinCurrency);
        fxQuoteMap.put(Key.rgmtQuoteFxRate, quoteFxRate);
        fxQuoteMap.put(Key.rgmtTransactionReferenceId, transactionReferenceId);
        return fxQuoteMap;
    }
}
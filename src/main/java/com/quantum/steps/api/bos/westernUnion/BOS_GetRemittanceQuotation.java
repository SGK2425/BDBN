package com.quantum.steps.api.bos.westernUnion;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;


import java.util.Map;


public class BOS_GetRemittanceQuotation extends BOS_Base {

    static ThreadLocal<Response> wuRemittanceQuotationResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API getRemittanceQuotation
     *
     * @return response
     * @throws Exception
     */
    private static Response getGetRemittanceQuotation (JSONObject BodyRq) throws Exception {
        Logger.logAction("WU BOS - Get Remittance Quotation");
        // URL getRemittanceQuotation
        String url = String.format("%s%s", URL_Base, API.getRemittanceQuotation);
        Logger.logComment(url);

        // Request Header
        JSONObject HdrRq = getHdrRq();

        // Request Body
        RequestSpecification request = requestBuilder(Node.getRemittanceQuotation, HdrRq, BodyRq);

        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - getRemittanceQuotation
     * @param countryIndex
     * @param canadianAmount
     * @param destinationAmount
     * @param destinationCity
     * @param destinationCurrencyCode
     * @param destProvince
     * @param promoCode
     * @return
     * @throws Exception
     */
    private static JSONObject getBody(String countryIndex, String canadianAmount, String destinationAmount, String destinationCity,String destinationCurrencyCode, String destProvince, String promoCode) throws Exception {
        String provinceIndex = String.valueOf(BOS_GetCountryInfo.getProvinceIndex(destProvince));
        String cityIndex = String.valueOf(BOS_GetDestinationCities.getCityIndex(destinationCity));
        if(cityIndex.equals("-1")){
            cityIndex=null;
        }
        JSONObject BodyRq = new JSONObject();
        BodyRq.put(Key.canadianAmount, canadianAmount);
        BodyRq.put(Key.country, countryIndex);
        BodyRq.put(Key.destinationAmount, destinationAmount);
        BodyRq.put(Key.destinationCity, cityIndex);
        BodyRq.put(Key.destinationCurrencyCode, destinationCurrencyCode);
        BodyRq.put(Key.destinationProvince, provinceIndex);
        BodyRq.put(Key.promoCode,promoCode);
        return BodyRq;
    }

    /*
     **************************************** Step Methods ****************************************
     * public methods that call the individual API's above and perform validation / logic based on step requirement
     */

    /**
     * Step: Western Union Money Transfer : Get Remittance Quotation
     * ********* NOTE: This needs to be called after clicking the Exchange button or Promo code is entered *********
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Western Union Money Transfer : Get Remittance Quotation")
    public static Response bosGetRemittanceQuotation(String country, String canadianAmount, String destinationAmount, String destCity,String destCurrCode, String destProvince, String promo) throws Exception {
        Logger.logStep("BOS - Western Union Money Transfer : Get Remittance Quotation");
        Response response = getGetRemittanceQuotation(getBody(country,canadianAmount,destinationAmount,destCity,destCurrCode,destProvince,promo));
        assertBOSCallSuccess(getResponseNode(Node.getRemittanceQuotation), response);
        setRemittanceQuotationResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Remittance Quotation Response globally so it can be used later
     *
     * @param response original init response whenever the getRemittanceQuotation API call is being made
     * @throws Exception
     */
    public static void setRemittanceQuotationResponse(Response response) throws Exception {
        wuRemittanceQuotationResponse.set(response);
    }

    /**
     * Get Remittance Quotation Response globally so it can be used later
     *
     * @return original init response whenever the getRemittanceQuotation API call is being made
     * @throws Exception
     */
    public static Response getRemittanceQuotationResponse() throws Exception {
        return wuRemittanceQuotationResponse.get();
    }

    /**
     * Get the Remittance quotation for the selected country details and amount.
     * @return
     * @throws Exception
     */
    public static  Map<String,String> getQuotationDetails() throws Exception {
       Map<String,String> quotation =  getRemittanceQuotationResponse().jsonPath().get(String.format("%s.%s", getResponseNode(Node.getRemittanceQuotation), BodyRs));
        return quotation;
    }
}
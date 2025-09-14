package com.quantum.steps.api.bos.westernUnion;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

import java.util.*;


public class BOS_GetCountryInfo extends BOS_Base {

    static ThreadLocal<Response> wuCountryInfoResponse = new ThreadLocal<>();
    static ThreadLocal<List<Map>> provinceList = ThreadLocal.withInitial(ArrayList::new);
    static ThreadLocal<List<Map>> currencyList = ThreadLocal.withInitial(ArrayList::new);

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API getCountryInfo
     *
     * @return response
     * @throws Exception
     */
    private static Response getCountryInfo (JSONObject BodyRq) throws Exception {
        Logger.logAction("WU BOS - Get Country Info");
        // URL getCountryInfo
        String url = String.format("%s%s", URL_Base, API.getCountryInfo);
        Logger.logComment(url);

        // Request Header
        JSONObject HdrRq = getHdrRq();

        // Request Body
        RequestSpecification request = requestBuilder(Node.getCountryInfo, HdrRq, BodyRq);

        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - getCountryInfo
     *
     * @param countryName String
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(String countryName) throws Exception {
        if(LocaleWeb.isFrench()){
            countryName = BOS_InitSendMoneyTransfer.getCountryNameInFrench(countryName);
        }
        String indexValue = String.valueOf(BOS_InitSendMoneyTransfer.getCountryIndexBasedOnName(countryName));
        JSONObject BodyRq = new JSONObject();
        BodyRq.put(Key.countryIndex, indexValue);
        return BodyRq;
    }

    /*
     **************************************** Step Methods ****************************************
     * public methods that call the individual API's above and perform validation / logic based on step requirement
     */

    /**
     * Step: Western Union Money Transfer : Get Country Info
     * ********* NOTE: This needs to be called after selecting the Destination Country *********
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Western Union Money Transfer : Get Country Info for \"(.+)\"")
    public static Response bosGetCountryInfo(String country) throws Exception {
        Logger.logStep("BOS - Western Union Money Transfer : Get Country Info");
        Response response = getCountryInfo(getBody(country));
        assertBOSCallSuccess(getResponseNode(Node.getCountryInfo), response);
        setCountryInfoResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set CountryInfo Response globally so it can be used later
     *
     * @param response original init response whenever the getCountryInfo API call is being made
     * @throws Exception
     */
    public static void setCountryInfoResponse(Response response) throws Exception {
        wuCountryInfoResponse.set(response);
    }

    /**
     * Get CountryInfo Response globally so it can be used later
     *
     * @return original init response whenever the getCountryInfo API call is being made
     * @throws Exception
     */
    public static Response getCountryInfoResponse() throws Exception {
        return wuCountryInfoResponse.get();
    }
    /**
     * Set the list of  provinces
     * @param provinceListMap
     * @throws Exception
     */
    public static void setProvinceList(List<Map> provinceListMap) throws Exception {
        provinceList.set(provinceListMap);
    }

    /**
     * Get the list of  Provinces
     *
     * @return
     * @throws Exception
     */
    public static List<Map> getProvinceList() throws Exception {
        return provinceList.get();
    }

    /**
     * Set the list of Currencies
     * @param currencyListMap
     * @throws Exception
     */
    public static void setCurrencyList(List<Map> currencyListMap) throws Exception {
        currencyList.set(currencyListMap);
    }

    /**
     * Get the list of  Provinces
     *
     * @return
     * @throws Exception
     */
    public static List<Map> getCurrencyList() throws Exception {
        return currencyList.get();
    }

    /**
     * Get the Currency details for the selected Country
     * @return
     * @throws Exception
     */
    public static List<String> getCurrencyDetails() throws Exception {
        // Get list of currency from the getCountryInfo
        List<Map> currencyList = getCountryInfoResponse().jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.getCountryInfo), BodyRs,Key.currency));
        setCurrencyList(currencyList);
        List<String> currenciesToBeDisplayed = new ArrayList<>();
        for (Map currency : currencyList) {
            String currencyName = ((String)currency.get(Key.currencyName));
            currenciesToBeDisplayed.add(currencyName);
        }
        // Check if no Currencies available.
        if (currenciesToBeDisplayed.size() == 0) {
            String warningMsg = String.format("No Currency found in Response '%s'", getResponseNode(Node.getCountryInfo));
            Logger.logWarning(warningMsg);
        }
        return currenciesToBeDisplayed;
    }

    /**
     * Get the restriction instruction for the country selected
     * @return
     * @throws Exception
     */
    public static String getRestrictionInfo() throws Exception {
        String instruction = getCountryInfoResponse().jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.getCountryInfo), BodyRs,Key.pickupInstruction));
        return instruction;
    }

    /**
     * Get the list of Province to be displayed based on the Country
     * @return
     * @throws Exception
     */
    public static List<String> getProvinceNamesFromAPI() throws Exception {
        // Get list of provinces from the getCountryInfo
        List<Map> provinceLists = getCountryInfoResponse().jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.getCountryInfo), BodyRs, Key.provincesList));
        setProvinceList(provinceLists);
        List<String> provinceToBeDisplayed = new ArrayList<>();
        for (Map province : provinceLists) {
            String provinceName = ((String)province.get(Key.name));
            provinceToBeDisplayed.add(provinceName);
        }
        // Check if no province available.
        if (provinceToBeDisplayed.size() == 0) {
            String warningMsg = String.format("No Province found in Response '%s'", getResponseNode(Node.getCountryInfo));
            Logger.logWarning(warningMsg);
        }
        return provinceToBeDisplayed;
    }

    /**
     * Get the Security Question Type based on which the Security Questions are displayed on UI
     * @return
     * @throws Exception
     */
    public static String getSecurityQuestionType() throws Exception {
        String securityType =  getCountryInfoResponse().jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.getCountryInfo), BodyRs,Key.corridorSecurityQuestionRequirementType));;
        return securityType;
    }

    /**
     * Get the province Index based on the Province Name from the API
     * @param provinceName
     * @return
     * @throws Exception
     */
    public static String getProvinceIndex(String provinceName) throws Exception {
        List<Map> provinceList = getProvinceList();
        String index = null;
        for(Map province : provinceList)
        {
            if(province.containsValue(provinceName))
            {
                index = (String) province.get(Key.index);
                break;
            }
        }
        return index;
    }

    /**
     * Get the floating exchange rate indicator from the API
     * @return
     * @throws Exception
     */
    public static boolean getFloatingExchangeRateIndicator() throws Exception {
        boolean rateIndicator = getCountryInfoResponse().jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.getCountryInfo), BodyRs,Key.floatingExchangeRateIndicator));
        return rateIndicator;
    }
}
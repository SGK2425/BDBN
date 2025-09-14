package com.quantum.steps.api.bos.rgmt;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.quantum.locale.LocaleWeb;
import org.json.simple.JSONObject;
import org.testng.Assert;
import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import static com.quantum.steps.PageObject_Base.rgmtContacts;

public class BOS_getBankDetails extends BOS_Base {

    static ThreadLocal<Response> rgmtBankDetailsResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API - get getBankDetails
     *
     * @param body - 'getBankDetails' request body
     * @return response
     * @throws Exception
     */
    private static Response getBankDetails(JSONObject body) throws Exception {
        Logger.logAction("BOS API - RGMT - Get RGMT Bank Details");
        // URL getRGMTRecipient
        String url = String.format("%s%s", URL_Base, API.getBankDetails);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.getBankDetails, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * BOS API - get request body for getBankDetails
     *
     * @return JSONObject body bankCodeType, String bankCodeValue
     * @throws Exception
     */
    private static JSONObject getBody() throws Exception {
        Boolean bmoHarrisData = false;
        String countryName = rgmtContacts.getCountryName();
        if (countryName.contains(LocaleWeb.RGMT.rgmtBMOHarris)){
            countryName = countryName.replace(LocaleWeb.RGMT.rgmtBMOHarris,"");
            bmoHarrisData = true;
            rgmtContacts.setCountryName(countryName);
        }
        String countryCode = BOS_retrieveRDMDataset.getCountryCodeFromName(countryName);
        String bankCodeType = BOS_retrieveRDMDataset.getRDMDatasetCountryCodeBase().get(countryCode).get(BOS_Base.Key.rgmtBankCodeType);
        String bankCodeValue = null;
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryIndia)){ bankCodeValue = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectIndia).split("/")[2]; }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUganda)){ bankCodeValue = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectUganda).split("/")[2]; }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryPhilippines)){ bankCodeValue = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectPhilippines).split("/")[2]; }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryVietnam)){ bankCodeValue = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectVietnam).split("/")[2]; }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryEgypt)){ bankCodeValue = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectEgypt).split("/")[2]; }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUS)){
            if (bmoHarrisData){
                String selectCountryName = LocaleWeb.RGMT.rgmtSelectUnitedStates.replace(" ","")+"-"+LocaleWeb.RGMT.rgmtBMOHarris.trim();
                bankCodeValue = AutomationData.getCountryBankInfo(selectCountryName).split("/")[2];
            }else{bankCodeValue = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectUnitedStates).split("/")[2];}
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryHongkong)){ bankCodeValue = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectHongKong).split("/")[2]; }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryKorea)){ bankCodeValue = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectKorea).split("/")[2]; }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryBangladesh)){ bankCodeValue = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectBangladesh).split("/")[2]; }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountrySriLanka)){ bankCodeValue = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectSriLanka).split("/")[2]; }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryJamaica)){
            bankCodeValue = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectJamaica).split("/")[2];
            bankCodeType = LocaleWeb.RGMT.rgmtSWIFT;
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUK)){ bankCodeValue = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectUnitedKingdom).split("/")[2]; }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryPoland)){ bankCodeValue = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectPoland).split("/")[2]; }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryGermany)){ bankCodeValue = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectGermany).split("/")[2]; }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryAustria)){ bankCodeValue = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectAustria).split("/")[2]; }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryNetherland)){ bankCodeValue = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectNetherland).split("/")[2]; }
        JSONObject BodyRq = new JSONObject();
        BodyRq.put(Key.rgmtBankCodeTypeRequest, bankCodeType);
        BodyRq.put(Key.rgmtBankCodeValue, bankCodeValue);
        return BodyRq;
    }

    /*
     **************************************** Step Methods ****************************************
     * public methods that call the individual API's above and perform validation / logic based on step requirement
     */

    /**
     * Step: BOS - RGMT : Get RGMT Bank Details for country
     * @throws Exception
     */
    @QAFTestStep
    @Then("^BOS - RGMT : Get RGMT Bank Details for country$")
    public static Response bosGetBankDetailsListForCountry() throws Exception {
        String countryName = rgmtContacts.getCountryName();
        Response response = null;
        if ((!(countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryBangladesh))) && (!(countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountrySriLanka)))) {
            Logger.logStep("BOS API - RGMT - Get RGMT Bank Details");
            response = getBankDetails(getBody());
            assertBOSCallSuccess(getResponseNode(Node.getBankDetails), response);
            setBankDetailsResponse(response);
            getRGMTBankDetails();
        }
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set RGMT Bank Details Response globally so it can be used later
     *
     * @param response original getBankDetails response
     * @throws Exception
     */
    public static void setBankDetailsResponse(Response response) {
        rgmtBankDetailsResponse.set(response);
    }

    /**
     * Get RGMT Bank Details  getBankDetails globally so it can be used later
     *
     * @return original getBankDetails response
     * @throws Exception
     */
    public static Response getBankDetailsResponse() {
        return rgmtBankDetailsResponse.get();
    }

    /**
     * Get RGMT Bank Details
     *
     * @return Map<String,String> of Bank Details Info
     * @throws Exception
     */
    public static Map<String,String> getRGMTBankDetails() throws Exception {
        Assert.assertNotNull(getBankDetailsResponse(), String.format("Get RGMT Bank Details Response is null"));
        Response strResponse = getBankDetailsResponse();
        List<Map> bankDetails = getBankDetailsResponse().jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.getBankDetails), BodyRs, Key.rgmtBanks));
        Map accountCore = (Map) bankDetails.get(0).get(Key.rgmtAccountCore);
        String strAccountCore = accountCore.toString();
        String branchName = null;
        if ((strAccountCore.contains(Key.rgmtBranch)) && (!(strAccountCore.contains(Key.rgmtBranchCode)))){branchName = accountCore.get(Key.rgmtBranch).toString();}
        String bankName = accountCore.get(Key.rgmtInstitutionTitle).toString();
        Map address = (Map) accountCore.get(Key.rgmtAddress);
        String strAddress = address.toString();
        String addressOne = null;
        if (strAddress.contains(Key.rgmtAddressOne)){addressOne = address.get(Key.rgmtAddressOne).toString();}
        String city = null;
        if (strAddress.contains(Key.rgmtCity)){city = address.get(Key.rgmtCity).toString();}
        String province = null;
        if (strAddress.contains(Key.rgmtStateProvinceRegion)){province = address.get(Key.rgmtStateProvinceRegion).toString();}
        String postalCode = null;
        if (strAddress.contains(Key.rgmtPostalCode)){postalCode = address.get(Key.rgmtPostalCode).toString();}
        String country = null;
        String countryName = rgmtContacts.getCountryName();
        String countryCode = BOS_retrieveRDMDataset.getCountryCodeFromName(countryName);
        String bankCodeType = BOS_retrieveRDMDataset.getRDMDatasetCountryCodeBase().get(countryCode).get(BOS_Base.Key.rgmtBankCodeType);
        if (!(bankCodeType.equalsIgnoreCase(LocaleWeb.RGMT.rgmtIBAN))) {
            if (strAddress.contains(Key.rgmtCountry)) { country = address.get(Key.rgmtCountry).toString(); }
        }
        Map<String,String> bankMap = new HashMap();
        bankMap.put(Key.rgmtInstitutionTitle, bankName);
        bankMap.put(Key.rgmtBranch, branchName);
        bankMap.put(Key.rgmtAddressOne, addressOne);
        bankMap.put(Key.rgmtCity, city);
        bankMap.put(Key.rgmtStateProvinceRegion, province);
        bankMap.put(Key.rgmtPostalCode, postalCode);
        bankMap.put(Key.rgmtCountry, country);
        return bankMap;
    }
}
package com.quantum.steps.api.bos.rgmt;
import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.locale.LocaleBase;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;
import org.testng.Assert;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
public class BOS_retrieveRDMDataset extends BOS_Base {

	static ThreadLocal<Response> retrieveRDMDatasetResponse = new ThreadLocal<>();

	/*
	 **************************************** Individual API calls ****************************************
	 * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
	 */

	/**
	 * BOS API get retrieveRDMDataset
<<<<<<< HEAD
<<<<<<< HEAD
	 * @param body - 'retrieveRDMData' request body
=======
	 *
	 * @param body request body for retrieveRDMDataset
>>>>>>> c36c794ed (French updates (+2 squashed commits))
=======
	 * @param body - 'retrieveRDMData' request body
>>>>>>> 66bc081d5 (Updated Scripts)
	 * @return response
	 * @throws Exception
	 */
	private static Response retrieveRDMDataset(JSONObject body) throws Exception {
		Logger.logAction("BOS - RMGT : Get RetrieveRDMDataset");
		// URL updateEMTRecipientNonOTP
		String url = String.format("%s%s", URL_Base, API.retrieveRDMDataset);
		Logger.logComment(url);
		// Request Header
		JSONObject HdrRq = getHdrRq();
		RequestSpecification request = requestBuilder(Node.retrieveRDMDataset, HdrRq, body);
		// Send request
		Response response = sendRequest(request, Method.POST, url);
		response.getBody().prettyPrint();
		return response;
	}

	/**
	 * Body for BOS API - retrieveRDMDataset
	 * @param whatBodyType - request body type
	 * @param whatBodyType ResponseType enum
	 * @return JSONObject body
	 * @throws Exception
	 */
	private static JSONObject getBody(ResponseType whatBodyType) {
		JSONObject BodyRq = new JSONObject();
		switch (whatBodyType) {
			case SUCCESS:
				BodyRq.put(Key.rgmtDataSetCode, "DigitalExp.CountryValues");
				return BodyRq;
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
	 * Step: RGMT : Get RetrieveRDMDataset
	 * @throws Exception
	 */
	@QAFTestStep
	@Then("BOS - RMGT : Get RetrieveRDMDataset")
	public static Response bosRetrieveRDMDataset() throws Exception {
		Logger.logStep("BOS - RMGT : Get RetrieveRDMDataset");
		Response response = retrieveRDMDataset(getBody(ResponseType.SUCCESS));
		assertBOSCallSuccess(getResponseNode(Node.retrieveRDMDataset), response);
		setRetrieveRDMDatasetResponse(response);
		getRDMDatasetCurrencyAndCountryMap();
		return response;
	}

	/*
	 **************************************** Other Methods ****************************************
	 * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
	 */

	/**
	 * Set Get RGMT RetrieveRDMDataset List Response
	 *
	 * @param response original retrieveRDMDataset response
	 * @throws Exception
	 */
	public static void setRetrieveRDMDatasetResponse(Response response) {
		retrieveRDMDatasetResponse.set(response);
	}

	/**
	 * Get RGMT RetrieveRDMDataset List Response
	 *
	 * @throws Exception
	 */
	public static Response getRetrieveRDMDatasetResponse() {
		return retrieveRDMDatasetResponse.get();
	}

	/**
	 * Get getRDMDatasetCurrencyAndCountryMap List
	 *
	 * @return List<String,String> of Recipient Info
	 * @throws Exception
	 */
	public static Map <String,String> getRDMDatasetCurrencyAndCountryMap() throws Exception {
		Map <String,String> map = new HashMap<String, String>();
		Map <String,Map <String,String>> countryMap = getRDMDatasetCountryCodeBase();
		for (String countryCode: countryMap.keySet()) {
			String displayName = countryMap.get(countryCode).get("European Union") == "1"?"European Union":countryMap.get(countryCode).get("displayName");
			map.put(countryMap.get(countryCode).get(Key.rgmtDestinationCurrency), displayName);
		}
		Logger.logComment("currencyMap " +  map);
		return map;
	}

	/**
	 * Get getRDMDatasetCountryCode List
	 *
	 * @return List<String,String> of Recipient Info
	 * @throws Exception
	 */
	public static Map <String,String> getRDMDatasetCountryCode() throws Exception {
		Map <String,String> map = new HashMap<String, String>();
		Map <String,Map <String,String>> countryMap = getRDMDatasetCountryCodeBase();
		for (String countryCode: countryMap.keySet()) {
			map.put(countryCode, countryMap.get(countryCode).get("displayName"));
		}
		Logger.logComment("countryCurrencyMap " +  map);
		return map;
	}

	/**
	 * Get getRDMDatasetCountryCodeBase List
	 *
	 * @return Map <String,Map <String,String>> of Recipient Info
	 * @throws Exception
	 */
	public static Map <String,Map <String,String>> getRDMDatasetCountryCodeBase() throws Exception {
		Assert.assertNotNull(getRetrieveRDMDatasetResponse(), String.format("Get RetrieveRDMDataset Response is null"));
		List<Map> rdmList = getRetrieveRDMDatasetResponse().jsonPath().getList(String.format("%s.%s", getResponseNode(Node.retrieveRDMDataset), BodyRs));
		Map <String,Map <String,String>> countryMap = new HashMap<>();
		for (int i = 0; i < rdmList.size(); i++) {
			Map<String,String> countryData = new HashMap<>();
			Map details = (Map) rdmList.get(i).get(BOS_Base.Key.rgmtDetails);
			Map properties = (Map) details.get(BOS_Base.Key.rgmtProperties);
			String displayName_EN = (String) properties.get(BOS_Base.Key.rgmtDisplayName_EN);
			String displayName_FR = (String) properties.get(BOS_Base.Key.rgmtDisplayName_FR);
			String destinationCountryCode = (String) properties.get(BOS_Base.Key.rgmtDestinationCountryCode);
			countryData.put(Key.rgmtDestinationCountryCode, destinationCountryCode);
			if(LocaleBase.isEnglish())
				countryData.put("displayName", displayName_EN);
			else
				countryData.put("displayName", displayName_FR);
			String sourceCountryCurrency = (String) properties.get(Key.rgmtSourceCountryCode);
			countryData.put(Key.rgmtSourceCountryCode, sourceCountryCurrency);
			String sourceCurrency = (String) properties.get(Key.rgmtSourceCurrency);
			countryData.put(Key.rgmtSourceCurrency, sourceCurrency);
			String paymentType = (String) properties.get(Key.rgmtPaymentType);
			countryData.put(Key.rgmtPaymentType, paymentType);
			String bankCodeType = (String) properties.get(Key.rgmtBankCodeType);
			countryData.put(Key.rgmtBankCodeType, bankCodeType);
			String bankIdType = (String) properties.get(Key.rgmtBankIdType);
			countryData.put(Key.rgmtBankIdType, bankIdType);
			String destinationCurrency = (String) properties.get(BOS_Base.Key.rgmtDestinationCurrency);
			countryData.put(Key.rgmtDestinationCurrency, destinationCurrency);
			if (destinationCurrency.equalsIgnoreCase("EUR")) {
				countryData.put("European Union", "1");
			} else { countryData.put("European Union", "0"); }
			countryMap.put(destinationCountryCode, countryData);
		}
		Logger.logComment("countryMap: " + countryMap);
		return countryMap;
	}

	/**
	 * Get getCountryCodeFromName
	 * @param countryName - Country name
	 * @return String of Recipient Info
	 * @throws Exception
	 */
	public static String getCountryCodeFromName(String countryName) throws Exception {
		for(String countryCode:getRDMDatasetCountryCodeBase().keySet()) {
			if(getRDMDatasetCountryCodeBase().get(countryCode).get("displayName").equalsIgnoreCase(countryName))
				return countryCode;
		}
		return null;
	}

	/**
	 * Get getAllCurrencyCode
	 *
	 * @return String of Recipient Info
	 * @throws Exception
	 */
	public static List<String> getAllCurrencyCode() throws Exception {
		Set<String> currencySet = new HashSet();
		for(String countryCode:getRDMDatasetCountryCodeBase().keySet()) { currencySet.add(getRDMDatasetCountryCodeBase().get(countryCode).get(Key.rgmtDestinationCurrency)); }
		List<String> currencyList = new ArrayList();
		currencyList.addAll(currencySet);
		Logger.logComment("currencyList " + currencyList);
		return currencyList;
	}
}
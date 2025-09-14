package com.quantum.steps.api.bos.rgmt;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.simple.JSONObject;
import org.testng.Assert;
import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
public class BOS_getRGMTFavoriteCurrency extends BOS_Base {
	
	static ThreadLocal<Response> rgmtFavoriteCurrencyResponse = new ThreadLocal<>();
	
	 /*
   **************************************** Individual API calls ****************************************
   * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
   */

  /**
   * BOS API get getFavoriteCurrency
   *
   * @param body - getFavoriteCurrency request body
   * @return response
   * @throws Exception
   */
  private static Response getFavoriteCurrency(JSONObject body) throws Exception {
      Logger.logAction("BOS - RGMT : Get RGMT Favorite Currency");
      // URL getRGMTRecipient
      String url = String.format("%s%s", URL_Base, API.getRGMTFavoriteCurrency);
      Logger.logComment(url);
      // Request Header
      JSONObject HdrRq = getHdrRq();
      RequestSpecification request = requestBuilder(Node.getRGMTFavoriteCurrency, HdrRq, body);
      // Send request
      Response response = sendRequest(request, Method.POST, url);
      return response;
  }

  /**
   * Body for BOS API - getFavoriteCurrency
   *
   * @param whatBodyType ResponseType
   * @return JSONObject body
   * @throws Exception
   */
  private static JSONObject getBody(ResponseType whatBodyType) {
      JSONObject BodyRq = new JSONObject();
      switch (whatBodyType) {
          case SUCCESS:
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
   * Step: Get RGMT Favorite Currency
   * @throws Exception
   */
  @QAFTestStep
  @Then("BOS - RGMT : Get RGMT Favorite Currency")
  public static Response bosGetRGMTFavoriteCurrency() throws Exception {
      Logger.logStep("BOS - RGMT : Get RGMT Favorite Currency");
      Response response = getFavoriteCurrency(getBody(ResponseType.SUCCESS));
      assertBOSCallSuccess(getResponseNode(Node.getRGMTFavoriteCurrency), response);
      setFavoriteCurrencyResponse(response);
      getRGMTFavoriteCurrencyList();
      return response;
  }

  /*
   **************************************** Other Methods ****************************************
   * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
   */

  /**
   * Set Get RGMT Favorite Currency Response globally so it can be used later
   *
   * @param response original getRecipient response
   * @throws Exception
   */
  public static void setFavoriteCurrencyResponse(Response response) {
	  rgmtFavoriteCurrencyResponse.set(response);
  }

  /**
   * Get RGMT Favorite Currency  Response globally so it can be used later
   *
   * @return original getFavoriteCurrency response
   * @throws Exception
   */
  public static Response getFavoriteCurrencyResponse() {
      return rgmtFavoriteCurrencyResponse.get();
  }

  /**
   * Get Favorite Currency 
   *
   * @return List<String> of Favorite Currency Info
   * @throws Exception
   */
  public static List<String> getRGMTFavoriteCurrencyList() throws Exception {
      Assert.assertNotNull(getFavoriteCurrencyResponse(), String.format("Get RGMT Favorite Currensy Response is null"));
      List<Map> resultList = getFavoriteCurrencyResponse().jsonPath().getList(String.format("%s.%s.%s.%s.%s", getResponseNode(Node.getRGMTFavoriteCurrency), BodyRs, Key.rgmtResult, Key.rgmtPartyPreferencesResponse, Key.rgmtPartyPreferences));
      List<Map> data = (List)resultList.get(0).get(BOS_Base.Key.rgmtPreferenceInstance);
      List <String> currencyList = new ArrayList<String>();
      Logger.logComment("Result List: " + data);
      for (int i = 0; i<data.size(); i++ ) {
    	  String instanceKey = data.get(i).get(BOS_Base.Key.rgmtInstanceKey).toString();
    	  currencyList.add(instanceKey);
      }
      Logger.logComment("Favorite Currency List: " + currencyList);
      return currencyList;
   }
}
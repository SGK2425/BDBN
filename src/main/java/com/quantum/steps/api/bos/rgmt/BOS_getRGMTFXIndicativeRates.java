package com.quantum.steps.api.bos.rgmt;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.simple.JSONObject;
import org.testng.Assert;
import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.locale.LocaleBase;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
public class BOS_getRGMTFXIndicativeRates extends BOS_Base {
	
	static ThreadLocal<Response> rgmtFXIndicativeRatesResponse = new ThreadLocal<>();
	
	 /*
    **************************************** Individual API calls ****************************************
    * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
    */

   /**
    * BOS API get getFXIndicativeRates
    *
    * @param body - getFXIndicativeRates request body
    * @return response
    * @throws Exception
    */
   private static Response getFXIndicativeRates(JSONObject body) throws Exception {
       Logger.logAction("BOS - RGMT : Get RGMT FX Indicative Rate");
       // URL getRGMTRecipient
       String url = String.format("%s%s", URL_Base, API.getFXIndicativeRates);
       Logger.logComment(url);
       // Request Header
       JSONObject HdrRq = getHdrRq();
       RequestSpecification request = requestBuilder(Node.getRGMTFXIndicativeRates, HdrRq, body);
       // Send request
       Response response = sendRequest(request, Method.POST, url);
       return response;
   }

   /**
    * Body for BOS API - getFXIndicativeRates
    *
    * @param whatBodyType ResponseType
    * @return JSONObject body
    * @throws Exception
    */
   private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
       JSONObject BodyRq = new JSONObject();
       switch (whatBodyType) {
           case SUCCESS:
        	   List<String> currencys = BOS_retrieveRDMDataset.getAllCurrencyCode();
        	   JSONArray currency = new JSONArray();
        	   for (String currencySymbol: currencys) {
        		   currency.put(currencySymbol);
        	   }
        	   BodyRq.put(Key.rgmtRecipientCurrencyCodes, currency );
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
    * Step: Get RGMT Recipient
    * @throws Exception
    */
   @QAFTestStep
   @Then("BOS - RGMT : Get RGMT FX Indicative Rate")
   public static Response bosGetRGMTFXIndicativeRate() throws Exception {
       Logger.logStep("BOS - RGMT : Get RGMT FX Indicative Rate");
       Response response = getFXIndicativeRates(getBody(ResponseType.SUCCESS));
       assertBOSCallSuccess(getResponseNode(Node.getRGMTFXIndicativeRates), response);
       setFXIndicativeRatesResponse(response);
       getRGMTFXIndicativeRatesList();
       return response;
   }

   /*
    **************************************** Other Methods ****************************************
    * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
    */

   /**
    * Set Get RGMT FX Indicative Rate Response globally so it can be used later
    *
    * @param response original getRecipient response
    * @throws Exception
    */
   public static void setFXIndicativeRatesResponse(Response response) {
	   rgmtFXIndicativeRatesResponse.set(response);
   }

   /**
    * Get RGMT FX Indicative Rate Response globally so it can be used later
    *
    * @return original getRecipient response
    * @throws Exception
    */
   public static Response getFXIndicativeRatesResponse() {
       return rgmtFXIndicativeRatesResponse.get();
   }

   /**
    * Get FX Indicative Rates 
    *
    * @return Map<String,String> of FX Indicative Rates Info
    * @throws Exception
    */
   public static Map<String,String> getRGMTFXIndicativeRatesList() throws Exception {
       Assert.assertNotNull(getFXIndicativeRatesResponse(), String.format("Get RGMT FX Indicative Rates Response is null"));
       List<Map> fxRatesList = getFXIndicativeRatesResponse().jsonPath().getList(String.format("%s.%s.%s", getResponseNode(Node.getRGMTFXIndicativeRates), BodyRs, Key.rgmtFXIndicativeRates));
       Map<String,String> rateMap = new HashMap<String, String>();
       for (int i = 0; i<fxRatesList.size(); i++) {
    	   String indicativeFxRate = fxRatesList.get(i).get(BOS_Base.Key.rgmtIndicativeRate).toString();
    	   String receiverCurrencyCode = fxRatesList.get(i).get(BOS_Base.Key.rgmtReceiverCurrencyCode).toString();
    	   String indicateFxRateRounded = getRoundedUp(indicativeFxRate);
    	   rateMap.put(receiverCurrencyCode, indicateFxRateRounded);
       }
       Logger.logComment("Rates List: " + rateMap);
       return rateMap;
   }
   
   /**
    * Get Rate Rounded 
    * @param value - Value to roundup
    * @return String of FX Indicative Rates Info
    * @throws Exception
    */
   public static String getRoundedUp(String value) throws Exception {
	   String toReturn = "";
       double valDouble = Double.parseDouble(value);
       DecimalFormat df = new DecimalFormat("0.00");
       toReturn = df.format(valDouble);
       if(LocaleBase.isFrench())
    	   toReturn = toReturn.replace(".", "");
       return toReturn;
   }
}
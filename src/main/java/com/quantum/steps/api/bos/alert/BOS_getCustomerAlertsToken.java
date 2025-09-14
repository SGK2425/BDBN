/**
 * Holds Methods for BOS API's - Alerts- getCustomerAlertsToken
 * Created by Vivek Gupta on 2022-01-13
 */
package com.quantum.steps.api.bos.alert;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class BOS_getCustomerAlertsToken extends BOS_Base {

    static ThreadLocal<Response> getCustomerAlertsTokenResponse = new ThreadLocal<>();

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions.
     * All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API getCustomerAlertsToken
     *
     * @return response
     * @throws Exception
     */
    private static Response getCustomerAlertsToken(JSONObject body) throws Exception {
        Logger.logAction("BOS - Get Customer Alerts Token");
        // URL getAlertsProfile
        String url = String.format("%s%s", URL_Base, API.getCustomerAlertsToken);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.getCustomerAlertsToken, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

    /**
     * Body for BOS API - getCustomerAlertsToken
     *
     * @param whatBodyType ResponseType enum
     * @return JSONObject body
     * @throws Exception
     */
    private static JSONObject getBody(ResponseType whatBodyType) throws Exception {
        JSONObject BodyRq = new JSONObject();
        switch (whatBodyType) {
            case SUCCESS:
                ArrayList<JSONObject> accountList = new ArrayList<>();
                //TODO: These category products sent to getCustomerAlertsToken Call - if any new Category needed add to the list
                List<String> categoryNameList = Arrays.asList("BA", "CC","LM");
                for (String categoryName : categoryNameList) {
                    List<Map<String, Object>> productList =
                            getAuthenticateResponse().jsonPath()
                                    .getList(String.format("%s.%s.%s.%s.findAll{it.%s=='%s'}.%s", getResponseNode(Node.authenticate), BodyRs, "mySummary", "categories", "categoryName", categoryName, "products.flatten()"));
                    productList.forEach(product -> {
                        JSONObject productObj = new JSONObject();
                        if (product != null) {
                            String accountNumber = ((String) product.get("accountNumber")).replaceAll("[\\s-]+", "");
                            productObj.put("productName", "");
                            if (product.containsKey("ocifAccountName")) {
                                productObj.put("productName", product.get("ocifAccountName"));
                            }
                            productObj.put("productDescription", "");
                            productObj.put("accountNumber", accountNumber);
                            productObj.put("lastFourDigits", accountNumber.substring(accountNumber.length() - 4));
                        }
                        accountList.add(productObj);
                    });
                }
                BodyRq.put("accounts", accountList);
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
     * Step: Alerts : Get Customer Alerts Token
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Alerts : Get Customer Alerts Token")
    public static Response bosGetCustomerAlertToken() throws Exception {
        Logger.logStep("BOS - Alerts : Get Customer Alerts Token");
        getBody(ResponseType.SUCCESS);
        Response response = getCustomerAlertsToken(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.getCustomerAlertsToken), response);
        setGetCustomerAlertsTokenResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Customer Alerts Token Response globally, so it can be used later
     *
     * @param response original getCustomerAlertsToken response whenever the getCustomerAlertsToken API call is being made
     * @throws Exception
     */
    public static void setGetCustomerAlertsTokenResponse(Response response) {
        getCustomerAlertsTokenResponse.set(response);
    }

    /**
     * Get Customer Alerts Token Response globally, so it can be used later
     *
     * @return original getCustomerAlertsToken response whenever the getCustomerAlertsToken API call is being made
     * @throws Exception
     */
    public static Response getGetCustomerAlertsTokenResponse() {
        return getCustomerAlertsTokenResponse.get();
    }

    public static String getToken() throws Exception {
        return getGetCustomerAlertsTokenResponse().jsonPath().get(String.format("%s.%s.%s", getResponseNode(Node.getCustomerAlertsToken), BodyRs, Key.bmoToken));
    }


}

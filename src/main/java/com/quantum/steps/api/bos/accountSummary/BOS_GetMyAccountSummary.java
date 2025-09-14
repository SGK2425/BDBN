/**
 * Holds Methods for BOS API's - Account Summary- Get My Account Summary
 * Created by Vivek Gupta on 2021-06-04
 */
package com.quantum.steps.api.bos.accountSummary;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

import java.util.*;

public class BOS_GetMyAccountSummary extends BOS_Base {

    public static ThreadLocal<Response> getMyAccountSummaryResponse = new ThreadLocal<>();

    // status codes for linked accounts in verifyCredential call
    static final String sc305 = "305";
    static final String sc15504 = "15504";
    static final String sc2006 = "2006";
    static final String sc00001 = "00001";
    static final String sc15500 = "15500";
    static final String sc15502 = "15502";
    static final String sc400 = "-400";
    static final String sc2005 = "2005";

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    /**
     * BOS API Get My Summary
     *
     * @return response
     * @throws Exception
     */
    private static Response getMySummary(JSONObject body) throws Exception {
        Logger.logAction("BOS - Get My Summary");
        // URL Get My Summary
        String url = String.format("%s%s", URL_Base, API.getMySummary);
        Logger.logComment(url);
        // Request Header
        JSONObject HdrRq = getHdrRq();
        RequestSpecification request = requestBuilder(Node.mySummary, HdrRq, body);
        // Send request
        Response response = sendRequest(request, Method.POST, url);
        return response;
    }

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
     * Step: Account Summary : Get My Summary
     * ********* NOTE: This needs to be called the first time prior to making any Credit CC Account Details*********
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Account Summary : Get My Summary")
    public static Response bosGetMySummary() throws Exception {
        Logger.logStep("BOS - Account Summary : Get My Summary");
        Response response = getMySummary(getBody(ResponseType.SUCCESS));
        assertBOSCallSuccess(getResponseNode(Node.getMySummary), response);
        setGetMyAccountSummaryResponse(response);
        return response;
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set Get My Account Summary Response globally so it can be used later
     *
     * @param response original getMySummary response whenever the Get My Summary API call is being made
     * @throws Exception
     */
    public static void setGetMyAccountSummaryResponse(Response response) {
        getMyAccountSummaryResponse.set(response);
    }

    /**
     * Get Get My Account Summary globally so it can be used later
     *
     * @return original getMySummary response
     * @throws Exception
     */
    public static Response getGetMyAccountSummaryResponse() {
        return getMyAccountSummaryResponse.get();
    }

    /**
     * Get The account Index for the Credit Card Account Number
     *
     * @param creditCardAccountNumber - CC Account Number for which Index is needed
     * @return Credit Card Account Index
     * @throws Exception
     */
    public static int getCreditCardAccountIndex(String creditCardAccountNumber) throws Exception {
        // Get CC Account Numbers & Indexes from the getMyAccountSummaryResponse
        //Calling the bosGetMySummary BOS API
        bosGetMySummary();
        List<ArrayList> getCCAccountNumberList = getGetMyAccountSummaryResponse().jsonPath().getList(String.format("%s.%s.%s.findAll{it.%s=='%s'}.%s.%s", getResponseNode(Node.getMySummary), BodyRs, Key.categories, Key.categoryName, "CC", Key.products, Key.accountNumber));
        List<ArrayList> getCCAccountIndexList = getGetMyAccountSummaryResponse().jsonPath().getList(String.format("%s.%s.%s.findAll{it.%s=='%s'}.%s.%s", getResponseNode(Node.getMySummary), BodyRs, Key.categories, Key.categoryName, "CC", Key.products, Key.accountIndex));
        //Categories & Products are type Array
        List<String> accNumbers = getCCAccountNumberList.get(0);
        List<Integer> accIndex = getCCAccountIndexList.get(0);
        int i = 0;
        for (String accNumber : accNumbers) {
            if (accNumber.replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", "").equalsIgnoreCase(creditCardAccountNumber)) {
                return accIndex.get(i);
            }
            i++;
        }
        return -1;
    }

    /**
     * Get The account Index for the Credit Card Account Number
     *
     * @param acctCategory - Account Category for which details is needed
     * @param accountIndex - Account Number Index
     * @return Map Product Details
     * @throws Exception
     */
    public static Map getAccountBalance(AutomationData.ACCT_CATEGORY acctCategory, int accountIndex) throws Exception {
        // Get BA Account Numbers & Indexes from the getMyAccountSummaryResponse
        //Calling the bosGetMySummary BOS API
        bosGetMySummary();
        String categoryName = "";
        switch (acctCategory) {
            case BANKACCOUNTS -> {
                categoryName = "BA";
            }
            case CREDITCARD -> {
                categoryName = "CC";
            }
            case LOANANDMORTGAGES -> {
                categoryName = "LM";
            }
            case INVESTMENTS -> {
                categoryName = "IN";
            }
        }
        List<ArrayList> getProductsList = getGetMyAccountSummaryResponse().jsonPath().getList(String.format("%s.%s.%s.findAll{it.%s=='%s'}.%s", getResponseNode(Node.getMySummary), BodyRs, Key.categories, Key.categoryName, categoryName, Key.products));
        //1 Item of Product based on the filter (Account Type)
        ArrayList products = getProductsList.get(0);
        //Corresponding  Item of Product based parameter
        Map productDetails = (Map) products.get(accountIndex);
        return productDetails;
    }

    /**
     * builder method for Primary Address flow. Extracts all products <-> accounts for a client
     *
     * @return
     * @throws Exception
     */
    public static Map getAllProductAccountsForClient(boolean fullAccount) throws Exception {
        Map<String, List<String>> productsForClient = new TreeMap<>();
        // Get CC Account Numbers & Indexes from the getMyAccountSummaryResponse
        //Calling the bosGetMySummary BOS API
        bosGetMySummary();
        List<ArrayList<HashMap<Integer, Object>>> productsFromApi = getGetMyAccountSummaryResponse().jsonPath().getList(String.format("%s.%s.%s.%s", getResponseNode(Node.getMySummary), BodyRs, Key.categories, Key.products));
        productsFromApi.forEach(products -> {
            if (products != null) {
                products.forEach(product -> {
                    String productKey;
                    if (product.containsKey(Key.ocifAccountName)) {
                        productKey = Key.ocifAccountName;
                    } else
                        productKey = Key.productName;
                    String acct = ((String) product.get(Key.accountNumber)).trim();
                    if (!fullAccount) {
                        acct = acct.replaceAll("[^\\d.]", "");
                        acct = "(" + acct.substring(acct.length() - 4, acct.length()) + ")";
                    }
                    productsForClient.computeIfAbsent(((String) product.get(productKey)).trim(), k -> new ArrayList<>()).add(acct);
                });
            }
        });
        return productsForClient;
    }

    /**
     * Check if Product Status code is Unavailable for Investment category
     * @param statusCode string status code of product to check
     * @return true if status unavailable
     * @throws Exception
     */
    public static boolean isProductStatusCodeUnavailable(String statusCode) throws Exception {
        return Arrays.asList(sc00001, sc15500, "", sc15502, sc2005, sc400).contains(statusCode);
    }

    /**
     * Check if Product Status code is Password Locked for Investment category
     * @param statusCode string status code of product to check
     * @return true if status Password Locked
     * @throws Exception
     */
    public static boolean isProductStatusCodePasswordLocked(String statusCode) throws Exception {
        return Arrays.asList(sc305, sc15504).contains(statusCode);
    }

    /**
     * Check if Product Status code is Update Password for Investment category
     * @param statusCode string status code of product to check
     * @return true if status Update Password
     * @throws Exception
     */
    public static boolean isProductStatusUpdatePassword(String statusCode) throws Exception {
        return Arrays.asList(sc2006).contains(statusCode);
    }

    /**
     * Get list of all Investment SubCategories
     * @return list of all Investment SubCategories
     * @throws Exception
     */
    public static List<String> getAllInvestmentSubCateogories() throws Exception {

        // Get list of all sub categories map
        List<Map<Object, Object>> allSubCategories = getAllInvestmentSubCategoriesInfo();

        // Loop to get all sub category names under Investment
        List<String> categoriesList = new ArrayList<>();
        for (Map<Object, Object> eachCategory : allSubCategories) {
            categoriesList.add(eachCategory.get("categoryName").toString());
        }
        return categoriesList;
    }

    /**
     * Get list of all Investment Sub Categories with Warnings + Unavailable / Password Locked / Update Password
     * @return list of all Investment Sub Categories with Warnings + Unavailable / Password Locked / Update Password
     * @throws Exception
     */
    public static List<String> getAllInvestmentSubCategoriesWithWarnings() throws Exception {
        // Get list of all sub categories map
        List<Map<Object, Object>> allSubCategories = getAllInvestmentSubCategoriesInfo();

        // Loop to get all sub category names under Investment
        List<String> categoriesList = new ArrayList<>();
        for (Map<Object, Object> eachCategory : allSubCategories) {

            // If 'warnings' present, then get the sub category name
            if (eachCategory.get("warnings") != null) {
                categoriesList.add(eachCategory.get("categoryName").toString());
            } else {
                List<Map<Object, Object>> allProducts = (List<Map<Object, Object>>) eachCategory.get("products");

                // If no 'warnings' and no 'products' available, then ignore and continue
                if (allProducts == null) {
                    continue;
                }

                // If 'products' available, then loop through each product to check status code to determine if needs to add to 'category' name
                for (Map<Object, Object> product : allProducts) {
                    String statusCode = (String) product.get("statusCode");
                    if (isProductStatusCodeUnavailable(statusCode) || isProductStatusCodePasswordLocked(statusCode) || isProductStatusUpdatePassword(statusCode)) {
                        categoriesList.add(eachCategory.get("categoryName").toString());
                        break;
                    }
                }
            }
        }
        return categoriesList;
    }

    /**
     * Get investment sub category information of all its products and groups
     * @param subCategoryName Investment Sub Cateogy e.g NB, SF, IL etc
     * @return investment sub category information of all its products and groups
     * @throws Exception
     */
    public static Map<Object, Object> getInvestmentSubCategoryInfo(String subCategoryName) throws Exception {
        List<Map<Object, Object>> allSubCategories = getAllInvestmentSubCategoriesInfo();

        // Loop through each sub category
        for (Map<Object, Object> subCategory : allSubCategories) {

            // Return the Sub Category information when Category name matches
            if (subCategory.get("categoryName").equals(subCategoryName)) {
                return subCategory;
            }
        }

        // If we did not return any Sub Category means the Investment Sub Category was not found in data, hence failing it here.
        throw new Exception(String.format("Investment Sub Category '%s' not found in data", subCategoryName));
    }

    /**
     * Get Account Total Summary Balance based on product category
     * @param acctCategory Enum - ACCT_CATEGORY
     * @return
     */
    public static List<Map<String, String>> getCategoryGroupTotals(AutomationData.ACCT_CATEGORY acctCategory) throws Exception {
        List<Map<String, String>> allGroupTotal = getGetMyAccountSummaryResponse().jsonPath()
                .getList(String.format("%s.%s.%s.findAll{it.categoryName=='%s'}.%s", getResponseNode(Node.getMySummary), BodyRs,
                        "categories", acctCategory.toString(),"groupTotal.flatten()"));

        return allGroupTotal;
    }

    /**
     * Get list of all investment subcategories detail information
     * @return list of all investment subcategories detail information
     * @throws Exception
     */
    public static List<Map<Object, Object>> getAllInvestmentSubCategoriesInfo() throws Exception {
        // Before calling this method, ensure that BOS Call to VerifyCredential has been made
        List<Map<Object, Object>> allSubCategories = getGetMyAccountSummaryResponse().jsonPath()
                .getList(String.format("%s.%s.%s.findAll{it.categoryName=='IN'}.%s", getResponseNode(Node.getMySummary), BodyRs,
                        "categories","categories.flatten()"));
        return allSubCategories;
    }
}
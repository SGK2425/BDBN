/**
 * Holds Methods for API - CDB APP Properties - Get call
 * Created by Vivek Gupta on 2022-05-17
 */
package com.quantum.steps.api.bos.appProperties.cdbWebConfig;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jayway.jsonpath.JsonPath;
import com.qmetry.qaf.automation.core.ConfigurationManager;
import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.listeners.ProxyListener;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.utils.ReadBitBucketRawFile;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.skyscreamer.jsonassert.*;
import org.skyscreamer.jsonassert.comparator.CustomComparator;
import org.testng.asserts.SoftAssert;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class API_GetCDBProperties extends BOS_Base {

    private static ThreadLocal<Response> cdbAppPropertiesResponse = new ThreadLocal<>();
    private static final String cdbAppPropertiesEndPoint = "/banking/digital/configs/cdb-app-properties.json";
    private static final String bitBucketURL = ConfigurationManager.getBundle().getString("bitBucket.server");
    private static final String repoName = ConfigurationManager.getBundle().getString("cdb.property.repoName");
    private static final String propertyFileName = ConfigurationManager.getBundle().getString("cdb.property.FileName");


    /**
     * API Get CDB Properties
     *
     * @return response
     * @throws Exception
     */
    private static Response getCDBProperties() throws Exception {
        Logger.logAction("API - CDB Properties");
        // URL CDB Properties
        String url = String.format("%s%s", URL_Base, cdbAppPropertiesEndPoint);
        Logger.logComment(url);
        RequestSpecification request = getRequestHeader();
        //Send GET request
        Response response = sendRequest(request, Method.GET, url);
        return response;
    }

    /*
     **************************************** Step Methods ****************************************
     * public methods that call the individual API's above and perform validation / logic based on step requirement
     */

    /**
     * Step: API - CDB APP : Get CDB App properties
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("API - CDB APP : Get CDB App properties")
    public static Response apiGetCDBAppProperties() throws Exception {
        Logger.logStep("API - CDB APP : Get CDB App properties");
        Response response = getCDBProperties();
        setCdbAppPropertiesResponse(response);
        return response;
    }

    /**
     * Step: API - CDB APP : Compare CDB App Response properties with BitBucket Properties
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("API - CDB APP : Compare CDB App Response properties with BitBucket Repo Properties")
    public static void compareCDBAppPropertiesWithExpected() throws Exception {
        String bitBucketDownloadUrl = getBitBucketURL(bitBucketURL, repoName, propertyFileName);
        String sourceJsonString = ReadBitBucketRawFile.getFileContentFromRepository(bitBucketDownloadUrl, ProxyListener.proxyUserProd, ProxyListener.proxyPasswordProd);
        Logger.logStep("CDB APP : Compare CDB App properties");
        String appResponseJsonString = getCdbAppPropertiesResponse().getBody().asString();
        List<String> jsonIgnoreNodeList = new ArrayList<>();
        if (!AutomationData.Environments.isProd()) {
            jsonIgnoreNodeList = Arrays.asList("settings.CURRENT_DATE_MECH");
        }
        comparePropertiesJson(sourceJsonString, appResponseJsonString, jsonIgnoreNodeList);
    }

    @QAFTestStep
    @Then("API - CDB APP : Get CDB App properties and Compare them with BitBucket Repo Properties")
    public static void apiGetAndCompareCDBAppProperties() throws Exception {
        Logger.logStep("API - CDB APP : Get CDB App properties and Compare them with BitBucket Repo Properties");
        Response response = getCDBProperties();
        String bitBucketDownloadUrl = getBitBucketURL(bitBucketURL, repoName, propertyFileName);
        String sourceJsonString = ReadBitBucketRawFile.getFileContentFromRepository(bitBucketDownloadUrl, ProxyListener.proxyUserProd, ProxyListener.proxyPasswordProd);
        Logger.logStep("CDB APP : Compare CDB App properties");
        String appResponseJsonString = response.getBody().asString();
        List<String> jsonIgnoreNodeList = new ArrayList<>();
        //The below property can be compared in PROD but in lower environments the value is generally not matching so adding it to ignore.
        //The value of the node will be ignored but the node presence will be checked in the property file
        if (!AutomationData.Environments.isProd()) {
            jsonIgnoreNodeList = Arrays.asList("settings.CURRENT_DATE_MECH");
        }
        comparePropertiesJson(sourceJsonString, appResponseJsonString, jsonIgnoreNodeList);
    }

    /*
     **************************************** Other Methods ****************************************
     * methods such as 'setters / getters or any logic that needs to be wrapped can reside here
     */

    /**
     * Set CDB App Response properties Response globally, so it can be used later
     *
     * @param response original response whenever the CDB App Response properties API call is being made
     * @throws Exception
     */
    public static void setCdbAppPropertiesResponse(Response response) {
        cdbAppPropertiesResponse.set(response);
    }

    /**
     * Get CDB App Response properties Response globally, so it can be used later
     *
     * @return original response whenever the CDB App Response properties API call is being made
     * @throws Exception
     */
    public static Response getCdbAppPropertiesResponse() {
        return cdbAppPropertiesResponse.get();
    }

    /**
     * Compare CDB App Response properties with the BitBucket JSON
     *
     * @param bitBucketJson   - BitBucket JSON file (Checked in Automation code)
     * @param appResponseJson - API response (from the application end point)
     * @throws Exception
     */
    public static void comparePropertiesJson(String bitBucketJson, String appResponseJson, List<String> xpathToIgnore) throws Exception {
        SoftAssert softAssertion = new SoftAssert();
        //Adding custom comparator for non prod Environment
        List<Customization> customizationArrayList = new ArrayList<>();
        xpathToIgnore.forEach(c -> customizationArrayList.add(new Customization(c, (o1, o2) -> true)));
        Customization[] customizationArray = customizationArrayList.toArray(Customization[]::new);
        JSONCompareResult result = JSONCompare.compareJSON(bitBucketJson, appResponseJson, new CustomComparator(JSONCompareMode.STRICT, customizationArray));
        List<String> errorMessages = new ArrayList<>();
        List<FieldComparisonFailure> missingFields = result.getFieldMissing();
        List<FieldComparisonFailure> unexpectedFields = result.getFieldUnexpected();
        List<FieldComparisonFailure> fieldFailures = result.getFieldFailures();
        List<String> missingFieldList = new ArrayList<>();
        List<String> unexpectedFieldList = new ArrayList<>();
        int keysInBitBucketJson = countKeyInProperties(bitBucketJson);
        Logger.logComment(String.format("Keys count '%s' for the source json", keysInBitBucketJson));
        int keysInResponseJson = countKeyInProperties(appResponseJson);
        Logger.logComment(String.format("Keys count '%s' for the App Response json", keysInResponseJson));
        softAssertion.assertEquals(keysInResponseJson, keysInBitBucketJson, String.format("Key count mismatch in BitBucket '%s' and Response '%s'", keysInBitBucketJson, keysInResponseJson));
        for (FieldComparisonFailure missingField : missingFields) {
            missingFieldList.add(missingField.getExpected().toString());
        }
        for (FieldComparisonFailure unexpectedField : unexpectedFields) {
            unexpectedFieldList.add(unexpectedField.getActual().toString());
        }
        if (missingFieldList.size() > 0) {
            Logger.logWarning(String.format("Fields missing '%s' in App Response but present in the BitBucket", missingFieldList));
            errorMessages.add(String.format("Fields missing '%s' in App Response but present in the BitBucket\n", missingFieldList));
        }
        if (unexpectedFieldList.size() > 0) {
            Logger.logWarning(String.format("Fields extra '%s' in App Response but missing in the BitBucket", unexpectedFieldList));
            errorMessages.add(String.format("Fields extra '%s' in App Response but missing in the BitBucket\n", unexpectedFieldList));
        }
        for (FieldComparisonFailure fieldFailure : fieldFailures) {
            Logger.logWarning(String.format("Field '%s' value mismatch. BitBucket value '%s' and App Response Value '%s'", fieldFailure.getField(), fieldFailure.getExpected().toString(), fieldFailure.getActual().toString()));
            errorMessages.add(String.format("Field '%s' value mismatch. BitBucket value '%s' and App Response Value '%s'\n", fieldFailure.getField(), fieldFailure.getExpected().toString(), fieldFailure.getActual().toString()));
        }
        if (result.getMessage() != null && result.getMessage() != "") {
            String[] failures = result.getMessage().split(";");
            for (int i = 0; i < failures.length; i++) {
                Pattern pattern = Pattern.compile("Expected \\d values but got \\d");
                Matcher matcher = pattern.matcher(failures[i].trim());
                if (matcher.find()) {
                    String failureField = failures[i].trim().split("\\[\\]")[0];
                    String jsonPath = "$." + failureField;
                    Logger.logWarning(String.format("Field '%s' value mismatch. BitBucket value '%s' and App Response Value '%s'", failureField, JsonPath.read(bitBucketJson, jsonPath).toString(), JsonPath.read(appResponseJson, jsonPath).toString()));
                    errorMessages.add(String.format("Field '%s' value mismatch. BitBucket value '%s' and App Response Value '%s'\n", failureField, JsonPath.read(bitBucketJson, jsonPath).toString(), JsonPath.read(appResponseJson, jsonPath).toString()));
                }
            }
        }
        softAssertion.assertTrue(errorMessages.size() == 0, errorMessages.toString());
        softAssertion.assertTrue(result.getMessage().equals(""), result.getMessage());
        softAssertion.assertAll();
    }

    /**
     * Count Number of Keys in JSON String
     *
     * @return count - Key count
     * @throws Exception
     */
    public static int countKeyInProperties(String fileContentString) throws Exception {
        HashMap<String, Object> result =
                new ObjectMapper().readValue(fileContentString, HashMap.class);
        int count = result.size();
        for (String key : result.keySet()) {
            if (result.get(key) instanceof HashMap) {
                HashMap hashMapObj = (HashMap) result.get(key);
                count = count + hashMapObj.size();
            } else if (result.get(key) instanceof String) {
                count = count + 1;
            } else if (result.get(key) instanceof ArrayList) {
                ArrayList arrayListObj = (ArrayList) result.get(key);
                count = count + arrayListObj.size();
            }
        }
        return count;
    }

    /**
     * Generate the BitBucket URL based on the parameters
     *
     * @param bitBucketUrl
     * @param repoName
     * @param fileName
     * @return count - Key count
     * @throws Exception
     */
    private static String getBitBucketURL(String bitBucketUrl, String repoName, String fileName) {
        return String.format("%s/%s/raw/%s/%s", bitBucketUrl, repoName, getEnvironment(), fileName);
    }

    /**
     * Get the environment for the Execution environment
     *
     * @return
     */
    private static String getEnvironment() {
        String env = AutomationData.Environments.getWebEnv();
        env = env.replace("green", "").replace("blue", "");
        return AutomationData.Environments.environmentToAppPropertiesMap.getOrDefault(env, env);
    }


}

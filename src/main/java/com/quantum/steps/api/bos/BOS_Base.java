/**
 * Holds Base Methods for BOS API's
 * Created by roland.castelino on 2021-03-01
 */
package com.quantum.steps.api.bos;

import com.google.common.base.Joiner;
import com.jayway.jsonpath.Configuration;
import com.jayway.jsonpath.DocumentContext;
import com.jayway.jsonpath.JsonPath;
import com.qmetry.qaf.automation.core.ConfigurationManager;
import com.quantum.locale.LocaleBase;
import com.quantum.steps.AutomationData;
import com.quantum.steps.BaseTest;
import com.quantum.steps.Logger;
import com.quantum.steps.api.API_Base;
import com.quantum.steps.api.bos.accountSummary.BOS_GetMyAccountSummary;
import com.quantum.steps.api.bos.accountTransfers.BOS_InitTransfer;
import com.quantum.steps.api.bos.bankAccountsDetailsHistory.BOS_GetBAAccountDetails;
import com.quantum.steps.api.bos.billPayment.BOS_InitPayBill;
import com.quantum.steps.api.bos.creditCardDetailsHistory.BOS_GetCCAccountDetails;
import com.quantum.steps.api.bos.entitlements.BOS_Entitlements;
import com.quantum.steps.api.bos.lendingAccountDetailsHistory.BOS_GetLendingAccountDetails;
import io.restassured.RestAssured;
import io.restassured.http.Cookie;
import io.restassured.http.Cookies;
import io.restassured.http.Method;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.apache.commons.io.FileUtils;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import java.io.File;
import java.io.FileReader;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.*;
import java.util.stream.Collectors;

import static com.quantum.locale.LocaleBase.isFrench;
import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidatorSettings.settings;


public class BOS_Base extends API_Base {

    public static final List<String> maliciousMemoTextList = Arrays.asList("ftp","http","https","JavaScript","function","return","www.","select abc from pqr","select   column     from   table","select * from table","insert into table","update table set","delete from table where condition","drop database","drop table","drop index","drop database","drop database","drop package","drop view","drop procedure","drop function","drop trigger","drop constraint","drop sequence","drop role","drop alias","test exec temp","exec test","exec     test","<object","<applet","<embed","<form","<script","<style","<iframe");

    static {
        try {
            // TODO: BOS setup to be done only for Web at the moment. Need to re-do this logic when BOS for mobile is enabled with CDB.
            if (BaseTest.isWeb() || BaseTest.isMobileApp()) {
                Logger.logComment("BOS_Base static block setup");
                setUp();
            }
        } catch (Exception ex) {
            Logger.logWarning(String.format("Unable to setup BOS_Base  - %s", ex.getMessage()));
            ex.printStackTrace();
        }
    }

    public enum ResponseType {
        SUCCESS,
        ERROR400,
        ERROR401,
        UNKNOWN
    }

    // Base End Point of BOS API
    protected static String URL_Base;
    protected static final String ver = "1.0";
    protected static final String channelType = "OLB";
    protected static final String appName = BaseTest.isWeb() ? "OLB" : "MBA";
    protected static final String hostName = "mobile1.qa.bmo.com";
    protected static final String mfaHttpAccept = "text/javascript, text/html, application/xml, text/xml, */*";
    protected static final String mfaDevicePrint = "version%3D3%2E6%5F1%26pm%5Ffpua%3Dmozilla%2F5%2E0%20%28windows%20nt%2010%2E0%3B%20win64%3B%20x64%29%20applewebkit%2F537%2E36%20%28khtml%2C%20like%20gecko%29%20chrome%2F78%2E0%2E3904%2E87%20safari%2F537%2E36%7C5%2E0%20%28Windows%20NT%2010%2E0%3B%20Win64%3B%20x64%29%20AppleWebKit%2F537%2E36%20%28KHTML%2C%20like%20Gecko%29%20Chrome%2F78%2E0%2E3904%2E87%20Safari%2F537%2E36%7CWin32%26pm%5Ffpsc%3D24%7C2560%7C1440%7C1400%26pm%5Ffpsw%3Dpdf%7Cpdf%7Cnacl%26pm%5Ffptz%3D%2D5%26pm%5Ffpln%3Dlang%3Den%2DGB%7Csyslang%3D%7Cuserlang%3D%26pm%5Ffpjv%3D0%26pm%5Ffpco%3D1%26pm%5Ffpasw%3Dinternal%2Dpdf%2Dviewer%7Cmhjfbmdgcfjbbpaeojofohoefgiehjai%7Cinternal%2Dnacl%2Dplugin%26pm%5Ffpan%3DNetscape%26pm%5Ffpacn%3DMozilla%26pm%5Ffpol%3Dtrue%26pm%5Ffposp%3D%26pm%5Ffpup%3D%26pm%5Ffpsaw%3D2560%26pm%5Ffpspd%3D24%26pm%5Ffpsbd%3D%26pm%5Ffpsdx%3D%26pm%5Ffpsdy%3D%26pm%5Ffpslx%3D%26pm%5Ffpsly%3D%26pm%5Ffpsfse%3D%26pm%5Ffpsui%3D%26pm%5Fos%3DWindows%26pm%5Fbrmjv%3D78%26pm%5Fbr%3DChrome%26pm%5Finpt%3D%26pm%5Fexpt%3D";
    protected static final String HdrRq = "HdrRq";
    protected static final String BodyRq = "BodyRq";
    public static final String HdrRs = "HdrRs";
    public static final String BodyRs = "BodyRs";
    protected static final String Success = "Success";
    protected static final String Error = "Error";
    protected static final String NODE_Rq = "Rq";
    protected static final String NODE_Rs = "Rs";
    protected static final String CAD = "CAD";
    protected static final String USD = "USD";
    protected static final String defaultAmount = "0.01";
    protected static final String defaultMessage = "TEST";
    protected static final String defaultSecurityQuestion0 = "OKOK";
    protected static final String defaultSecurityResponse0 = "1177";
    protected static final ThreadLocal<String> userAgent = ThreadLocal.withInitial(() -> AutomationData.getFakeData().internet().userAgentAny());
    protected static final ThreadLocal<String> clientIP = ThreadLocal.withInitial(() -> AutomationData.getFakeData().internet().ipV4Address());
    protected static ThreadLocal<String> clientDate = ThreadLocal.withInitial(() -> "");
    protected static ThreadLocal<String> clientSessionID = ThreadLocal.withInitial(() -> AutomationData.getFakeData().random().hex(16));
    protected static ThreadLocal<String> rqUID = ThreadLocal.withInitial(() -> AutomationData.getFakeData().random().hex(16));
    protected static ThreadLocal<String> csrfCookie = new ThreadLocal<>();
    protected static ThreadLocal<String> sessionID = new ThreadLocal<>();
    private static ThreadLocal<Response> authenticateResponse = new ThreadLocal<>();
    private static ThreadLocal<HashMap<String, Object>> responseKeyValue = ThreadLocal.withInitial(() -> {
        HashMap<String, Object> map = new HashMap<>();
        return map;
    });
    private static ThreadLocal<Cookies> globalCookies = new ThreadLocal<>();
    private static ThreadLocal<String> magicId = new ThreadLocal<>();
    private static ThreadLocal<String> zone = new ThreadLocal<>();
    protected static final String bosErrorUnknown = getSchemaPath("", "errorUnknown.json");

    // used in malicious calls
    public static List<String> bosMaliciousBypassProperties =
            Arrays.asList("clientIP", "ver", "hostName", "rqUID", "userAgent", "clientDate", "channelType", "clientSessionID",
                    "appName", "rememberCard", "mfaHttpAccept", "mfaDeviceToken", "mfaBindingFlag", "credential",
                    "lang", "deviceUniqueID", "needsProfileData", "mfaHttpAcceptLauguage", "mfaDevicePrint", "password",
                    "nickName", "mfaChallengeAnswer", "chequeFrontImage", "chequeBackImage");
    protected static final String bosMaliciousExpectedResponse = getSchemaPath("other", "malicious.json");
    // used in caller context to setup initial body which will be recursively parsed by malicious method.
    protected static ThreadLocal<JSONObject> jsonToBeParsedForMalicious = new ThreadLocal<>();
    private SoftAssert softAssertion = new SoftAssert();
    public static ThreadLocal<List<JSONObject>> maliciousJsons = new ThreadLocal<>();

    /**
     * Enum to store all necessary cookies for BOS calls
     */
    public enum BOS_Cookie {
        JSESSIONID("JSESSIONID"),
        XSRF_TOKEN("XSRF-TOKEN"),
        cdbbossiteId("cdbbossiteId"),
        cdbbosdc("cdbbosdc");

        private String cookieEnum;

        BOS_Cookie(String optionValue) {
            this.cookieEnum = optionValue;
        }

        public String getString() {
            return this.cookieEnum;
        }
    }

    public static JSONObject getJsonToBeParsedForMalicious() {
        return jsonToBeParsedForMalicious.get();
    }

    public static void setJsonToBeParsedForMalicious(JSONObject jsonToBeParsedForMalicious) {
        BOS_Base.jsonToBeParsedForMalicious.set(jsonToBeParsedForMalicious);
    }

    /**
     * get Malicious Jsons generated by jsonMaliciousFactory method
     *
     * @return
     */
    public static List<JSONObject> getMaliciousJsons() {
        return maliciousJsons.get();
    }

    /**
     * save malicious Json files to be used later on
     *
     * @param maliciousJsons
     */
    public static void setMaliciousJsons(List<JSONObject> maliciousJsons) {
        BOS_Base.maliciousJsons.set(maliciousJsons);
    }


    /**
     * Set Response Key Value
     *
     * @param responseMap
     * @throws Exception
     */
    public static void setResponseKeyValue(HashMap responseMap) {
        responseKeyValue.set(responseMap);
    }

    /**
     * Get responseKey Value Map
     *
     * @return responseKeyValue Hash Map
     * @throws Exception
     */
    public static HashMap<String, Object> getResponseKeyValue() {
        return responseKeyValue.get();
    }

    /**
     * Set Authenticate Response globally so it can be used later
     *
     * @param response Verify Credential response
     * @throws Exception
     */
    public static void setAuthenticateResponse(Response response) {
        authenticateResponse.set(response);
    }

    /**
     * Get Authenticate Response globally so it can be used later
     *
     * @return original init response whenever the init transfer API call is being made
     * @throws Exception
     */
    public static Response getAuthenticateResponse() {
        return authenticateResponse.get();
    }

    /**
     * BOS Base Setup
     *
     * @throws Exception
     */
    private static void setUp() throws Exception {
        setBaseURLEndpoint();
        //resetKeyValue();
    }

    /**
     * Save Key Value pair from a BOS response, to use for other calls
     *
     * @param key   key
     * @param value value
     */
    protected static void saveKeyValue(String key, Object value) {
        HashMap<String, Object> respKeyValue = getResponseKeyValue();
        respKeyValue.put(key, value);
        setResponseKeyValue(respKeyValue);
        Logger.logComment(String.format("Saved Key '%s'", key));
    }

    /**
     * Replace an already stored Key Value pair from BOS response
     *
     * @param key   key
     * @param value value
     */
    protected static void replaceKeyValue(String key, Object value) {
        HashMap<String, Object> respKeyValue = getResponseKeyValue();
        respKeyValue.replace(key, value);
        setResponseKeyValue(respKeyValue);
        Logger.logComment(String.format("Replaced Key '%s'", key));
    }

    /**
     * Get Key Value pair stored from BOS response
     *
     * @param key key
     * @return value stored
     * @throws Exception
     */
    protected static Object getKeyValue(String key) throws Exception {
        if (!getResponseKeyValue().containsKey(key)) {
            Logger.logWarning(String.format("Key '%s' NOT found", key));
            throw new Exception(String.format("Key '%s' NOT found", key));
        }
        return getResponseKeyValue().get(key);
    }

    /**
     * Reset BOS response Key Value pair
     */
    protected static void resetKeyValue() {
        setResponseKeyValue(new HashMap<>());
        Logger.logComment("Reset BOS Response Key Value store");
    }

    /**
     * Set setMagicId
     *
     * @param url
     */
    protected static void setMagicId(String url) {
        String[] urlParts = url.split("magicId=");
        magicId.set(urlParts[1]);
    }

    /**
     * Get setMagicId
     *
     * @return
     */
    protected static String getMagicId() {
        return magicId.get();
    }

    /**
     * used for zone getOffers to save zone from response for next API calls
     * Set zone
     *
     * @param response
     */
    protected static void setZone(Response response, String offerTypeInfo) throws Exception {
        zone.set(response.jsonPath().getString(String.format("%s.%s.%s.zone",
                getResponseNode(Node.zoneGetOffer), BodyRs, offerTypeInfo)));
    }

    /**
     * Get zone
     *
     * @return
     */
    protected static String getZone() {
        return zone.get();
    }

    /**
     * IMPORTANT FOR PRODUCTION - Set Cookies logic
     * Cookies for Production are different from QA env.
     * @param cookies cookies
     */
    public static void setCookies(Cookies cookies) throws Exception {
        if (AutomationData.Environments.isProd()) {
            Cookies existingCookies = getCookies();
            Cookie jsessionCookie;
            Cookie xsrfCookie;
            Cookie cdbbossiteIdCookie;
            Cookie cdbbosdcCookie;
            Cookies prodCookies;

            // JSESSIONID cookie should NOT be null
            jsessionCookie = cookies.get(BOS_Cookie.JSESSIONID.getString());
            if (jsessionCookie == null) {
                try {
                    jsessionCookie = existingCookies.get(BOS_Cookie.JSESSIONID.getString());
                } catch (Throwable ex) {
                    Logger.logComment("No jsessionCookie");
                }
            }

            // XSRF_TOKEN cookie should NOT be null
            xsrfCookie = cookies.get(BOS_Cookie.XSRF_TOKEN.getString());
            if (xsrfCookie == null) {
                try {
                    xsrfCookie = existingCookies.get(BOS_Cookie.XSRF_TOKEN.getString());
                } catch (Throwable ex) {
                    Logger.logComment("No xsrfCookie");
                }
            }

            // cdbbossiteId Cookie only for www1 main url
            cdbbossiteIdCookie = cookies.get(BOS_Cookie.cdbbossiteId.getString());
            if (cdbbossiteIdCookie == null) {
                try {
                    cdbbossiteIdCookie = existingCookies.get(BOS_Cookie.cdbbossiteId.getString());
                } catch (Throwable ex) {
                    Logger.logComment("No cdbbossiteIdCookie");
                }
            }

            // cdbbosdcCookie Cookie only for www1 blue green url
            cdbbosdcCookie = cookies.get(BOS_Cookie.cdbbosdc.getString());
            if (cdbbosdcCookie == null) {
                try {
                    cdbbosdcCookie = existingCookies.get(BOS_Cookie.cdbbosdc.getString());
                    Logger.logComment(String.format("cdbbosdcCookie: %s", cdbbosdcCookie));
                } catch (Throwable ex) {
                    Logger.logComment("No cdbbosdcCookie");
                }
            }

            // Set PROD cookies
            if (cdbbosdcCookie == null && cdbbossiteIdCookie != null) {
                Logger.logComment("Prod main www1 Cookies");
                prodCookies = new Cookies(jsessionCookie, xsrfCookie, cdbbossiteIdCookie);
            }
            else if (cdbbosdcCookie != null && cdbbossiteIdCookie == null) {
                Logger.logComment("Prod www1 (Blue / Green) Cookies");
                prodCookies = new Cookies(jsessionCookie, xsrfCookie, cdbbosdcCookie);
            }
            else {
                Logger.logComment("Prod (Blue / Green) www12 or (Blue / Green) www13 Cookies");
                prodCookies = new Cookies(jsessionCookie, xsrfCookie);
            }

            // Build MUST HAVE cookies for Production
            globalCookies.set(prodCookies);
        } else {
            /*
             * Global Cookie Management: Cookies are stored based on API responses. Latest cookies would replace older cookies after checking if duplicates exist.
             */
            // If no global cookies are available, we set them to the passed value.
            if (globalCookies.get() == null) {
                globalCookies.set(cookies);
            }
            // If cookies are already stored, we manage them in the else block.
            else {
                // Get list of stored cookies
                List<Cookie> storedCookies = new ArrayList<>(globalCookies.get().asList());
                // Get list of stored cookie names
                List<String> storedCookieNames = new ArrayList<>();
                for (Cookie storedCookie : storedCookies) {
                    storedCookieNames.add(storedCookie.getName());
                }

                // For each new cookie to be added, check if the cookie still exists in the stored list. If it exists in the stored list, we remove it and add the latest cookie instance.
                for (Cookie cookie : cookies) {
                    if (storedCookieNames.contains(cookie.getName())) {
                        Logger.logComment(String.format("Replacing cookie: %s", cookie.getName()));
                        storedCookies.removeIf(storedCookie -> storedCookie.getName().equals(cookie.getName()));
                    }
                    storedCookies.add(cookie);
                }

                // Update to the latest cookies
                Cookies updatedCookies = new Cookies(storedCookies);
                globalCookies.set(updatedCookies);
            }
        }
    }

    /**
     * Get Cookies
     *
     * @return cookies
     */
    protected static Cookies getCookies() {
        return globalCookies.get();
    }


    /**
     * Get mfaHttpAcceptLanguage header value
     *
     * @return mfaHttpAcceptLanguage
     */
    protected static String getMfaHttpAcceptLanguage() {
        return String.format("%s-CA", LocaleBase.getLanguage().toLowerCase());
    }

    /**
     * Get the Request Header.
     *
     * @return JSONObject request header
     */
    protected static JSONObject getHdrRq() throws Exception {
        // Build Request Header for verify credentials
        org.json.simple.JSONObject HdrRq = new JSONObject();
        HdrRq.put("ver", ver);
        HdrRq.put("channelType", channelType);
        HdrRq.put("appName", appName);
        HdrRq.put("hostName", hostName);
        if (clientDate.get().equals("")) {
            HdrRq.put("clientDate", DateTime.now(DateTimeZone.UTC).toString().replace("Z", ""));
        } else {
            HdrRq.put("clientDate", clientDate.get());
        }
        HdrRq.put("rqUID", rqUID.get());
        HdrRq.put("clientSessionID", clientSessionID.get());
        HdrRq.put("clientIP", clientIP.get());
        HdrRq.put("userAgent", userAgent.get());
        try {
            HdrRq.put(Key.mfaDeviceToken, getKeyValue(Key.mfaDeviceToken));
        } catch (Exception ex) {
            Logger.logComment("No mfaDeviceToken");
        }

        return HdrRq;
    }

    /**
     * Set the Base URL for Endpoint based on SIT environment
     *
     * @throws Exception
     */
    private static void setBaseURLEndpoint() throws Exception {
        Logger.logAction("Setting Base URL end point for execution");
        String webURL = AutomationData.Environments.getWebEnvironment();
        URL_Base = webURL.split("/banking")[0];
    }

    /**
     * Get Request Headers
     *
     * @return RequestSpecification headers
     */
    public static RequestSpecification getRequestHeader() throws Exception {
        RestAssured.useRelaxedHTTPSValidation();
        RequestSpecification request = given();
        request.header("Accept", "*/*");
        request.header("Content-Type", "application/json");
        request.header("Accept-Encoding", "gzip, deflate, br");
        request.header("Connection", "keep-alive");

        // Only required to by pass OTP for Prod via Perfecto for BOS API calls
        if (AutomationData.Environments.isProd()) {
            String perfectoStaticIp = ConfigurationManager.getBundle().getString("perfecto.static.ip");
            request.header("true-client-ip", perfectoStaticIp);
        }

        // To handle the CSRF protection that is enabled.
        try {
            request.header("X-XSRF-TOKEN", getCookies().getValue("XSRF-TOKEN"));
        } catch (Exception ex) {
            Logger.logWarning("CSRF is not available. VerifyCredential and Authenticate do NOT use this, but is needed for all other BOS API calls.");
        }
        return request;
    }

    /**
     * Send BOS request with Proxy enabled.
     *
     * @param request     RequestSpecification
     * @param requestType Method Type POST / GET etc
     * @param url         endpoint
     * @return response
     * @throws Exception
     */
    public static Response sendRequest(RequestSpecification request, Method requestType, String url) throws Exception {
        // BOS API need system proxy to be set.

        Response response;
        response = API_Base.sendRequest(request, requestType, url, true);
        return response;
    }

    /**
     * Assert if the BOS call was success. Can also be used to determine if the BOS call generated an error
     *
     * @param nodeName Expected Response Node name
     * @param response Complete Response
     * @throws Exception
     */
    public static void assertBOSCallSuccess(String nodeName, Response response) throws Exception {
        assertBOSCall(nodeName, response, Success);
    }

    /**
     * Assert if the BOS call was success. Can also be used to determine if the BOS call generated an error
     *
     * @param nodeName Expected Response Node name
     * @param response Complete Response
     * @throws Exception
     */
    protected static void assertBOSCall(String nodeName, Response response, String expectedValue) throws Exception {
        // Assert Status code
        Assert.assertEquals(response.getStatusCode(), 200, String.format("%s failed - status code %s", nodeName, response.getStatusCode()));

        // Check for call status
        String callStatus = response.jsonPath().getString(String.format("%s.%s.callStatus", nodeName, HdrRs));

        // Quick check to determine if an Unknown Response node is part of BOS call response
        if ((response.jsonPath().getString(getResponseNode(Node.unKnown)) != null) && !(nodeName.equals(getResponseNode(Node.unKnown)))) {
            Logger.logWarning(String.format("Response '%s' NOT available, instead '%s' available. Probably the call generated an error", nodeName, getResponseNode(Node.unKnown)));
            callStatus = response.jsonPath().getString(String.format("%s.%s.callStatus", getResponseNode(Node.unKnown), HdrRs));
        }

        Assert.assertEquals(callStatus, expectedValue, String.format("%s failed - actual call status '%s' expected call status '%s'. Response: %s", nodeName, callStatus, expectedValue, response.asString()));
        Logger.logComment(String.format("Assertion complete for - %s", nodeName));
    }


    /**
     * Assert if the Error List is seen and it values are seen in the Response Node
     *
     * @param nodeName Expected Response Node name
     * @param response Complete Response
     * @param errorField Field in which Error is expected
     * @param errorCode Error code that is expected
     * @param errorMessage Error Message that is expected
     * @throws Exception
     */
    protected static void assertErrorMsgInErrorList(String nodeName, Response response, String errorField, String errorCode, String errorMessage) throws Exception {
        // Check for Error List
        List <HashMap> errorList = response.jsonPath().getList(String.format("%s.%s.errorList", nodeName, BodyRs));
        Assert.assertTrue(errorList.size() == 1 , "Error List not seen for the Response Node\n");
        errorList.forEach( errorNode -> {
            Assert.assertEquals(errorNode.get("field"),errorField,
                    String.format("Field validation failed - actual field '%s' expected field '%s'. Response: %s\n",errorNode.get("field"),errorField,response.asString()));
            Assert.assertEquals(errorNode.get("code"),errorCode,
                    String.format("Code validation failed - actual code '%s' expected code '%s'. Response: %s\n",errorNode.get("code"),errorCode,response.asString()));
            Assert.assertEquals(errorNode.get("errorMessage"),errorMessage,
                    String.format("Error Message validation failed - actual error message '%s' expected error message '%s'. Response: %s\n",errorNode.get("errorMessage"),errorMessage,response.asString()));
        });
        Logger.logComment(String.format("Error Assertion complete for - %s", nodeName));
    }


    /**
     * assert if json response body is in sync with json schema
     *
     * @param response   - api call response
     * @param schemaFile - json file where schema is located
     * @param urlInvoked - api url called
     * @throws Exception
     */
    protected static void assertStrictJSONSchema(Response response, File schemaFile, String urlInvoked) throws Exception {
        Logger.logAction(String.format("Assert JSON response match JSON schema for - %s", urlInvoked));
        response
                .then()
                .assertThat()
                .body(JsonSchemaValidator.matchesJsonSchema(schemaFile));
        Logger.logComment(String.format("Assertion completed for - %s", urlInvoked));
    }

    /**
     * assert if json response body is in sync with json schema - relaxed version
     *
     * @param response   - api call response
     * @param schemaFile - json file where schema is located
     * @param urlInvoked - api url called
     * @throws Exception
     */
    protected static void assertRelaxedJSONSchema(Response response, File schemaFile, String urlInvoked) throws Exception {
        Logger.logAction(String.format("Assert JSON response match JSON schema for - %s", urlInvoked));
        response
                .then()
                .assertThat()
                .body(JsonSchemaValidator.matchesJsonSchema(schemaFile).using(settings().with().checkedValidation(false)));
        Logger.logComment(String.format("Assertion completed for - %s", urlInvoked));
    }


    /**
     * Get Request Node. E.g VerifyCredentialRq
     *
     * @param bosAPI API name e.g VerifyCredential
     * @return Request Node. E.g VerifyCredentialRq
     * @throws Exception
     */
    protected static String getRequestNode(String bosAPI) throws Exception {
        return String.format("%s%s", bosAPI, NODE_Rq);
    }

    /**
     * Get Response Node. E.g VerifyCredentialRs
     *
     * @param bosAPI API name e.g VerifyCredential
     * @return Response Node. E.g VerifyCredentialRs
     * @throws Exception
     */
    public static String getResponseNode(String bosAPI) throws Exception {
        return String.format("%s%s", bosAPI, NODE_Rs);
    }

    public static String getDataFromJson(String workSheet, String column) throws Exception {
        return AutomationData.getDataFromExcel(workSheet, column);
    }

    /**
     * Build request with endpoint, header, body
     *
     * @param endpointRequest endpoint
     * @param reqHdr          header
     * @param bodyReq         body
     * @return RequestSpecification request
     * @throws Exception
     */
    public static RequestSpecification requestBuilder(String endpointRequest, JSONObject reqHdr, JSONObject bodyReq) throws Exception {
        RequestSpecification request = getRequestHeader();

        // Prepare Request
        JSONObject requestRq = new JSONObject();
        requestRq.put(BOS_Base.HdrRq, reqHdr);
        requestRq.put(BOS_Base.BodyRq, bodyReq);

        // Complete Request Body
        JSONObject body = new JSONObject();
        body.put(getRequestNode(endpointRequest), requestRq);
        request.body(body);

        // Set Cookies
        request.cookies(getCookies());

        return request;
    }

    public static String getSchemaPath(String BOSMicroServiceFolder, String schemaFileName) {
        final String modulePath = System.getProperty("user.dir");
        final String schemaPath = Joiner.on(File.separator)
                .join(modulePath, "src", "main", "java", "com", "quantum", "steps", "api", "bos", BOSMicroServiceFolder, "schema");
        //schemaFileName first character must be lowercase.
        schemaFileName = schemaFileName.replaceFirst(schemaFileName.substring(0, 1), schemaFileName.substring(0, 1).toLowerCase());
        Logger.logStep("File path " + Joiner.on(File.separator).join(schemaPath, schemaFileName));
        return Joiner.on(File.separator).join(schemaPath, schemaFileName);
    }

    /**
     * method to find AbsolutePath of given filename
     * *****Search happen from SRC folder ******
     *
     * @throws Exception
     * @Parameter schemaFileName is the filename with extension.
     */
    public static String getSchemaPathWithFileName(String schemaFileName) {
        File parentFolder = new File("src/main/java/com/quantum/steps");
        String finalPath = "";
        try {
            //From parent folder list we get all files with json as extension and loop through all sub folders
            Collection files = FileUtils.listFiles(parentFolder, new String[]{"json"}, true);
            //From "files" we loop through each file as fileObject and get the filename compare with our schemaFileName.
            // if file.getName matches with our schemaFilename, then we getAbsolutePath and break the for loop,

            //if useAPI parameter is false we can skip BOS file initiation as file check impacting performance on Windows machines.
            if (!API_Base.isUseAPI()) return "";

            for (Object fileObject : files) {
                File file = (File) fileObject;
                if (file.getName().equals(schemaFileName)) {
                    Logger.logStep("File path " + file.getAbsolutePath());
                    finalPath = file.getAbsolutePath();
                    break;
                }
            }
        } catch (Exception e) {
            Logger.logWarning(String.format("Unable to search schema filepath  - %s", e.getMessage()));
            e.printStackTrace();

        }
        return finalPath;
    }


    //************************************************************************************************************

    /**
     * Classes to hold URL's, request data, endpoint related information for BOS calls
     */
    public static class API {
        public static final String verifyCredential = "/banking/services/signin/verifyCredential";
        public static final String authenticate = "/banking/services/signin/authenticate";
        public static final String eligibilityCheck = "/banking/services/creditcardeligibility/eligibilityCheck";
        public static final String validateEligibility = "/banking/services/creditcardreplacement/validateEligibility";
        public static final String creditCardLockStatus = "/banking/services/creditcardlockunlock/lockUnlockCreditCardStatus";
        public static final String lockCreditCard = "/banking/services/creditcardlockunlock/lockCreditCard";
        public static final String unlockCreditCard = "/banking/services/creditcardlockunlock/unlockCreditCard";
        public static final String validateReportAccountInfo = "/banking/services/creditcardreport/validateReportAccountInfo";
        public static final String initTransfer = "/banking/services/transfers/initTransfer";
        public static final String getTransferHistory = "/banking/services/transfers/getTransferHistory";
        public static final String getScheduledTransferList = "/banking/services/transfers/getScheduledTransferList";
        public static final String transferCrossCurrencyCreditAcct = "/banking/services/transfers/transferCrossCurrencyCreditAcct";
        public static final String exchangeRate = "/banking/services/transfers/exchangeRate";
        public static final String transferV02 = "/banking/services/transfers/transferV02";
        public static final String cancelScheduledTransfer = "/banking/services/transfers/cancelScheduledTransfer";
        public static final String requestStatementCopy = "/banking/services/creditcardsecureforms/requestStatementCopy";
        public static final String verifyRequestStatementCopy = "/banking/services/creditcardsecureforms/verifyRequestStatementCopy";
        public static final String downloadCCDetails = "/banking/services/accountdetails/downloadCCTransactions";
        public static final String initPayBill = "/banking/services/billpayment/initPayBill";
        public static final String getCCAccountDetails = "/banking/services/accountdetails/getCCAccountDetails";
        public static final String getBAAccountDetails = "/banking/services/accountdetails/getBankAccountDetails";
        public static final String getLendingAccountDetails = "/banking/services/accountdetails/getLOCAccountDetails";
        public static final String getBillerList = "/banking/services/managebillers/getBillerList";
        public static final String addPayeeNonOTP = "/banking/services/managebillers/addPayeeNonOTP";
        public static final String updatePayeeNonOTP = "/banking/services/managebillers/updatePayeeNonOTP";
        public static final String getAccountValidationRules = "/banking/services/managebillers/getAccountValidationRules";
        public static final String getCustomerPayeeList = "/banking/services/managebillers/getCustomerPayeeList";
        public static final String deletePayee = "/banking/services/managebillers/deletePayee";
        public static final String getScheduledPaymentListV02 = "/banking/services/billpayment/getScheduledPaymentListV02";
        public static final String getBillPaymentHistory = "/banking/services/billpayment/getBillPaymentHistory";
        public static final String payBill = "/banking/services/billpayment/payBill";
        public static final String cancelScheduledPaymentsV02 = "/banking/services/billpayment/cancelScheduledPaymentsV02";
        public static final String cancelBillPayments = "/banking/services/billpayment/cancelBillPayments";
        public static final String updateScheduledPayment = "/banking/services/billpayment/updateScheduledPayment";
        public static final String keepAlive = "/banking/services/session/keepAlive";
        public static final String otpSignIn = "/banking/resources/login/otp/signin";


        //Account Summary
        public static final String getMySummary = "/banking/services/mysummary/getMySummary";

        //Linked Accounts
        public static final String getLinkedAccounts = "/banking/services/linkAccount/getLinkedAccounts";
        public static final String getLinkedWealthAccounts = "/banking/services/linkAccount/getLinkedWealthAccounts";

        //Secure Forms
        //Credit Card Service Forms
        public static final String increaseLimit = "/banking/services/creditcardsecureforms/increaseLimit";
        public static final String decreaseLimit = "/banking/services/creditcardsecureforms/decreaseLimit";
        public static final String initPreAuthBP = "/banking/services/creditcardsecureforms/initPreAuthorizedBillPayment";
        public static final String preAuthBP = "/banking/services/creditcardsecureforms/preAuthorizedBillPayment";
        public static final String initBalanceTransfer = "/banking/services/creditcardsecureforms/initBalanceTransfer";
        public static final String balanceTrf = "/banking/services/creditcardsecureforms/balanceTransfer";
        public static final String initConsolidatedStatement = "/banking/services/bankaccountsecureforms/initConsolidateStatement";
        public static final String consolidateStatement = "/banking/services/bankaccountsecureforms/consolidateStatement";
        public static final String investigateBillPayment = "/banking/services/bankaccountsecureforms/investigateBillPayment";
        public static final String stopSingleChequePayment = "/banking/services/bankaccountsecureforms/stopSingleChequePayment";
        public static final String stopSeriesChequePayment = "/banking/services/bankaccountsecureforms/stopSeriesChequePayment";
        public static final String stopPADPayment = "/banking/services/bankaccountsecureforms/stopPADPayment";
        public static final String getFxRate = "/banking/services/bankaccountsecureforms/getFxRates";
        public static final String interestRate = "/banking/services/purchasesecureforms/interestRate";
        public static final String purchaseRRSP = "/banking/services/purchasesecureforms/purchaseRRSP";
        public static final String orderChequeImage = "/banking/services/bankaccountsecureforms/orderChequeImage";
        public static final String getOffer = "/banking/services/interstitial/getOffer";
        public static final String enrollEstatement = "/banking/services/interstitial/enrollEstatement";
        public static final String subscribeEstatementAlert = "/banking/services/interstitial/subscribeEstatementAlert";
        public static final String zoneGetOffer = "/banking/services/zone/getOffer";
        public static final String zoneLogContact = "/banking/services/zone/logContact";
        public static final String zoneOfferOutcome = "/banking/services/zone/offerOutcome";
        public static final String changePassword = "/banking/services/passwordManager/changePassword";
        public static final String initProfileReview = "/banking/services/custProfile/initOSFIProfileInfo";
        public static final String entitlements = "/banking/services/accounts/entitlements";
        public static final String getSecurityQuestions = "/banking/services/signin/getSecurityQuestions";
        public static final String saveSecurityQuestions = "/banking/services/signin/saveSecurityQuestions";
        public static final String getProfileInfo = "/banking/services/custProfile/getProfileInfo";
        public static final String updateProfileInfo = "/banking/services/custProfile/updateProfileInfo";
        public static final String initOSFICreditCardProfileInfo = "/banking/services/custProfile/initOSFICreditCardProfileInfo";
        public static final String updateCreditCardProfileInfo = "/banking/services/custProfile/updateCreditCardProfileInfo";
        public static final String confirmProfileInfo = "/banking/services/custProfile/confirmProfileInfo";
        public static final String sendCustomerEvent = "/banking/services/custProfile/sendCustomerEvent";
        public static final String isEligibleAddressDialog = "/banking/services/custProfile/isEligibleAddressDialog";
        public static final String getAddressDialogInfo = "/banking/services/custProfile/getAddressDialogInfo";
        public static final String validatePostalAddress = "/banking/services/custProfile/validatePostalAddress";
        public static final String isNonMatchingStatementAccount = "/banking/services/custProfile/isNonMatchingStatementAccount";
        public static final String updatePhysicalAddress = "/banking/services/custProfile/updatePhysicalAddress";
        public static final String initDownloadBATransactions = "/banking/services/accountdetails/initDownloadBankTransactions";
        public static final String downloadBATransactions = "/banking/services/accountdetails/downloadBankTransactions";
        public static final String baHolds = "/banking/services/accountdetails/getBankAccountHolds";
        public static final String initPurchaseTFSA = "/banking/services/purchasesecureforms/initPurchaseTFSA";
        public static final String purchaseTFSA = "/banking/services/purchasesecureforms/purchaseTFSA";
        public static final String initPurchaseRRSP = "/banking/services/purchasesecureforms/initPurchaseRRSP";
        public static final String initAddAuthorizedUser = "/banking/services/creditcardsecureforms/initAddAuthorizedUser";
        public static final String addAuthorizedUser = "/banking/services/creditcardsecureforms/addAuthorizedUser";
        public static final String initPurchaseGIC = "/banking/services/purchasesecureforms/initPurchaseGIC";
        public static final String purchaseGIC = "/banking/services/purchasesecureforms/purchaseGIC";
        public static final String validatePurchaseGIC = "/banking/services/purchasesecureforms/validatePurchaseGIC";
        public static final String validatePurchaseRRSP = "/banking/services/purchasesecureforms/validatePurchaseRRSP";
        public static final String validatePurchaseTFSA = "/banking/services/purchasesecureforms/validatePurchaseTFSA";
        public static final String validateSin = "/banking/services/purchasesecureforms/validateSin";
        public static final String initLumpSumPayment = "/banking/services/mortgagesecureforms/initLumpSumPayment";
        public static final String lumpSumPayment = "/banking/services/mortgagesecureforms/lumpSumPayment";
        public static final String skipPayment = "/banking/services/mortgagesecureforms/skipPayment";
        public static final String increasePayments = "/banking/services/mortgagesecureforms/increasePayments";
        public static final String generateIPSToken = "/banking/services/sso/generateIPSToken";
        public static final String generateSSOJumpDetails = "/banking/services/sso/generateSSOJumpDetails";
        public static final String getRioSsoJumpData = "/banking/services/sso/getRioSsoJumpData";
        //EMT
        public static final String getEMTProfile = "/banking/services/etransfer/getEMTProfile";
        public static final String getAlertsProfile = "/banking/services/alerts/getAlertsProfile";
        public static final String getCustomerAlertsToken = "/banking/services/alerts/getCustomerAlertsToken";
        public static final String addEMTProfile = "/banking/services/etransfer/addEMTProfile";
        public static final String sendEMTReminder = "/banking/services/etransfer/sendEMTReminder";
        public static final String getEMTRecipient = "/banking/services/etransfer/getEMTRecipient";
        public static final String sendEMTMoneyRequestReminder = "/banking/services/etransfer/sendEMTMoneyRequestReminder";
        public static final String initSendEMT = "/banking/services/etransfer/initSendEMT";
        public static final String initCancelEMT = "/banking/services/etransfer/initCancelEMT";
        public static final String initReceiveEMTV02 = "/banking/services/etransfer/initReceiveEMTV02";
        public static final String initFulfillMoneyRequest = "/banking/services/etransfer/initFulfillMoneyRequest";
        public static final String receiveEMT = "/banking/services/etransfer/receiveEMT";
        public static final String fulfillMoneyRequest = "/banking/services/etransfer/fulfillMoneyRequest";
        public static final String cancelEMT = "/banking/services/etransfer/cancelEMT";
        public static final String cancelEMTMoneyRequest = "/banking/services/etransfer/cancelEMTMoneyRequest";
        public static final String initSendEMTMoneyRequest = "/banking/services/etransfer/initSendEMTMoneyRequest";
        public static final String initTranSession = "/banking/services/threatmetrix/initTranSession";
        public static final String sendEMT = "/banking/services/etransfer/sendEMT";
        public static final String sendEMTMoneyRequest = "/banking/services/etransfer/sendEMTMoneyRequest";
        public static final String getEMTRecipientListV02 = "/banking/services/etransfer/getEMTRecipientListV02";
        public static final String getEMTAutoDepositRegistrationList = "/banking/services/etransfer/getEMTAutoDepositRegistrationList";
        public static final String getEMTTransactionHistoryV03 = "/banking/services/etransfer/getEMTTransactionHistoryV03";
        public static final String getEMTMoneyRequestHistory = "/banking/services/etransfer/getEMTMoneyRequestHistory";
        public static final String addEMTAutoDepositRegistration = "/banking/services/etransfer/addEMTAutoDepositRegistration";
        public static final String addEMTRecipientNonOTP = "/banking/services/etransfer/addEMTRecipientNonOTP";
        public static final String updateEMTRecipientNonOTP = "/banking/services/etransfer/updateEMTRecipientNonOTP";
        public static final String deleteEMTRecipient = "/banking/services/etransfer/deleteEMTRecipient";
        public static final String updateEMTAutoDepositRegistration = "/banking/services/etransfer/updateEMTAutoDepositRegistration";
        public static final String deleteEMTAutoDepositRegistration = "/banking/services/etransfer/deleteEMTAutoDepositRegistration";
        public static final String downloadLOCTransactions = "/banking/services/accountdetails/downloadLOCTransactions";
        public static final String dailyLimits = "/banking/services/debitcard/getDebitCardClassLimits";

        // Message Center
        public static final String getCount = "/banking/services/message/getCount";
        public static final String getAllMessages = "/banking/services/message/getAllMessages";
        public static final String openMessage = "/banking/services/message/openMessage";
        public static final String sendMessage = "/banking/services/message/sendMessage";
        public static final String deleteMessages = "/banking/services/message/deleteMessages";
        
        //RGMT
        public static final String retrieveRDMDataset = "/banking/services/globaltransfers/retrieveRDMDataset";
        public static final String getRecipient = "/banking/services/globaltransfers/getRecepient";
        public static final String getRGMTPaymentHistory = "/banking/services/globaltransfers/getPaymentHistory";
        public static final String getRGMTFavoriteCurrency = "/banking/services/globaltransfers/getFavoriteCurrency";
        public static final String getFXIndicativeRates = "/banking/services/globaltransfers/getFXIndicativeRates";
        public static final String getBankDetails = "/banking/services/globaltransfers/getBankDetails";
        public static final String getFXQuote = "/banking/services/globaltransfers/getFXQuote";
        public static final String getTransactionLimit = "/banking/services/globaltransfers/getTransactionLimit";
        public static final String getPaymentHistoryById = "/banking/services/globaltransfers/getPaymentHistoryById";
        //Western Union Money Transfer
        public static final String initIntRemitLanding  = "/banking/services/internationalremitance/initIntlRemitLanding";
        public static final String getCountryInfo  = "/banking/services/internationalremitance/getCountryInfo";
        public static final String getDestinationCities = "/banking/services/internationalremitance/getDestinationCities";
        public static final String initSendMoneyTransfer = "/banking/services/internationalremitance/initSendMoneyTransfer";
        public static final String getRemittanceQuotation = "/banking/services/internationalremitance/getRemittanceQuotation";
        public static final String getTransactionHistory = "/banking/services/internationalremitance/getTransactionHistory";
        public static final String getPrepareSendRemittance = "/banking/services/internationalremitance/getPrepareSendRemittance";
        public static final String initCancelMoneyTransfer = "/banking/services/internationalremitance/initCancelMoneyTransfer";
        public static final String getTransactionDetails = "/banking/services/internationalremitance/getTransactionDetails";
        public static final String initEditRecipientName = "/banking/services/internationalremitance/initEditRecipientName";
        //Cancel Employee Credit Card
        public static final String initCancelEmployeeCreditCard = "/banking/services/accountdetails/initCancelEmployeeCreditCard";
        //Cash Advance Credit Card
        public static final String initCashAdvanceCreditCard = "/banking/services/accountdetails/initCashAdvanceCreditCard";
    }

    /**
     * Class to hold Node names per API call e.g VerifyCredential, Authenticate, EligibilityCheck etc
     */
    public static class Node {
        public static final String unKnown = "Unknown";
        public static final String verifyCredential = "VerifyCredential";
        public static final String authenticate = "Authenticate";
        public static final String eligibilityCheck = "EligibilityCheck";
        public static final String validateEligibility = "ValidateEligibility";
        public static final String lockUnlockCreditCardStatus = "LockUnlockCreditCardStatus";
        public static final String lockCreditCard = "LockCreditCard";
        public static final String unlockCreditCard = "UnlockCreditCard";
        public static final String validateReportAccountInfo = "ValidateReportAccountInfo";
        public static final String initTransfer = "InitTransfer";
        public static final String getTransferHistory = "GetTransferHistory";
        public static final String getScheduledTransferList = "GetScheduledTransferList";
        public static final String transferCrossCurrencyCreditAcct = "TransferCrossCurrencyCreditAcct";
        public static final String exchangeRate = "ExchangeRate";
        public static final String transferV02 = "Transfer";
        public static final String cancelScheduledTransfer = "CancelScheduledTransfer";
        public static final String initBillPay = "InitPayBill";
        public static final String getCCAccountDetails = "GetCCAccountDetails";
        public static final String getBAAccountDetails = "GetBankAccountDetails";
        public static final String getLendingAccountDetails = "GetLOCAccountDetails";
        public static final String ccAccountDetails = "CCAccountDetails";
        public static final String baAccountDetails = "BAAccountDetails";
        public static final String lendingAccountDetails = "locDetails";
        public static final String getBillerList = "GetBillerList";
        public static final String addPayee = "AddPayee";
        public static final String updatePayee = "UpdatePayee";
        public static final String addPayeeNonOTP = "AddPayeeNonOTP";
        public static final String updatePayeeNonOTP = "UpdatePayeeNonOTP";
        public static final String getAccountValidationRules = "GetAccountValidationRules";
        public static final String getCustomerPayeeList = "GetCustomerPayeeList";
        public static final String deletePayee = "DeletePayee";
        public static final String getScheduledPaymentList = "GetScheduledPaymentList";
        public static final String getBillPaymentHistory = "GetBillPaymentHistory";
        public static final String payBill = "PayBill";
        public static final String cancelScheduledPayments = "CancelScheduledPayments";
        public static final String cancelBillPayments = "CancelBillPayments";
        public static final String updateScheduledPayment = "UpdateScheduledPayment";
        public static final String mySummary = "MySummary";
        public static final String getMySummary = "GetMySummary";
        public static final String requestStatementCopy = "RequestStatementCopy";
        public static final String verifyRequestStatementCopy = "VerifyRequestStatementCopy";
        public static final String downloadCCTransactions = "DownloadCCTransactions";
        public static final String creditCardIncreaseLimit = "IncreaseLimit";
        public static final String creditCardDecreaseLimit = "DecreaseLimit";
        public static final String initPreAuthBillPayment = "InitPreAuthorizedBillPayment";
        public static final String preAuthBillPayment = "PreAuthorizedBillPayment";
        public static final String initBalanceTransfer = "InitBalanceTransfer";
        public static final String balanceTransfer = "BalanceTransfer";
        public static final String initConsolidateStatement = "InitConsolidateStatement";
        public static final String consolidatedStatement = "ConsolidateStatement";
        public static final String investigateBillPayment = "InvestigateBillPayment";
        public static final String stopSingleChequePayment = "StopSingleChequePayment";
        public static final String stopSeriesChequePayment = "StopSeriesChequePayment";
        public static final String stopPADPayment = "StopPADPayment";
        public static final String interestRate = "InterestRate";
        public static final String purchaseRRSP = "PurchaseRRSP";
        public static final String getOffer = "GetOffer";
        public static final String enrollEstatement = "EnrollEstatement";
        public static final String subscribeEstatementAlert = "SubscribeEstatementAlert";
        public static final String zoneGetOffer = "GetOffer";
        public static final String zoneLogContact = "LogContact";
        public static final String zoneOfferOutcome = "OfferOutcome";
        public static final String changePassword = "ChangePassword";
        public static final String initProfileReview = "InitOSFIProfileInfo";
        public static final String entitlements = "Entitlements";
        public static final String getSecurityQuestions = "GetSecurityQuestions";
        public static final String enroll = "Enroll";
        public static final String getProfileInfo = "GetProfileInfo";
        public static final String getLinkedAccounts = "GetLinkedAccounts";
        public static final String getLinkedWealthAccounts = "GetLinkedWealthAccounts";
        public static final String updateProfileInfo = "UpdateProfileInfo";
        public static final String initOSFICreditCardProfileInfo = "InitOSFICreditCardProfileInfo";
        public static final String updateCreditCardProfileInfo = "UpdateCreditCardProfileInfo";
        public static final String confirmProfileInfo = "ConfirmProfileInfo";
        public static final String sendCustomerEvent = "SendCustomerEvent";
        public static final String isEligibleAddressDialog = "IsEligibleAddressDialog";
        public static final String isNonMatchingStatementAccount = "IsNonMatchingStatementAccount";
        public static final String validatePostalAddress = "ValidatePostalAddress";
        public static final String UpdatePhysicalAddress = "UpdatePhysicalAddress";
        public static final String selectedAccounts = "selectedAccounts";
        public static final String homeTelephoneNumber = "homeTelephoneNumber";
        public static final String businessTelephoneNumber = "businessTelephoneNumber";
        public static final String mobileTelephoneNumber = "mobileTelephoneNumber";
        public static final String faxTelephoneNumber = "faxTelephoneNumber";
        public static final String newAddress = "newAddress";
        public static final String initDownloadBATransactions = "InitDownloadBankTransactions";
        public static final String downloadBATransactions = "DownloadBankTransactions";
        public static final String baHolds = "GetBankAccountHolds";
        public static final String initPurchaseTFSA = "InitPurchaseTFSA";
        public static final String purchaseTFSA = "PurchaseTFSA";
        public static final String initPurchaseRRSP = "InitPurchaseRRSP";
        public static final String getFxRate = "GetFxRates";
        public static final String orderChequeImage = "OrderChequeImage";
        public static final String initPurchaseGIC = "InitPurchaseGIC";
        public static final String purchaseGIC = "PurchaseGIC";
        public static final String validatePurchaseGIC = "ValidatePurchaseGIC";
        public static final String validatePurchaseRRSP = "ValidatePurchaseRRSP";
        public static final String validatePurchaseTFSA = "ValidatePurchaseTFSA";
        public static final String validateSin = "ValidateSin";
        public static final String initLumpSumPayment = "InitLumpSumPayment";
        public static final String lumpSumPayment = "LumpSumPayment";
        public static final String skipPayment = "SkipPayment";
        public static final String increasePayments = "IncreasePayments";
        public static final String initAddAuthorizedUser = "InitAddAuthorizedUser";
        public static final String addAuthorizedUser = "AddAuthorizedUser";
        public static final String generateIPSToken = "GenerateIPSToken";
        public static final String generateSSOJumpDetails = "GenerateSSOJumpDetails";
        public static final String getRioSsoJumpData = "GetRioSsoJumpData";
        public static final String address = "address";
        //emt
        public static final String getEMTProfile = "GetEMTProfile";
        public static final String getAlertsProfile = "GetAlertsProfile";
        public static final String getCustomerAlertsToken = "GetCustomerAlertsToken";
        public static final String addEmtProfile = "AddEmtProfile";
        public static final String addEMTProfile = "AddEMTProfile";
        public static final String sendEMTReminder = "SendEMTReminder";
        public static final String getEMTRecipient = "getEMTRecipient";
        public static final String GetEMTRecipient = "GetEMTRecipient";
        public static final String sendEMTMoneyRequestReminder = "SendEMTMoneyRequestReminder";
        public static final String initSendEMT = "initSendEMT";
        public static final String InitSendEMT = "InitSendEMT";
        public static final String InitCancelEMT = "InitCancelEMT";
        public static final String ReceiveEmtInfo = "ReceiveEmtInfo";
        public static final String initFulfillMoneyRequest = "initFulfillMoneyRequest";
        public static final String InitFulfillMoneyRequest = "InitFulfillMoneyRequest";
        public static final String receiveEMT = "ReceiveEMT";
        public static final String fulfillMoneyRequest = "FulfillMoneyRequest";
        public static final String initReceiveEMT = "InitReceiveEMT";
        public static final String cancelEMT = "CancelEMT";
        public static final String cancelEMTMoneyRequest = "CancelEMTMoneyRequest";
        public static final String initSendEMTMoneyRequest = "InitSendEMTMoneyRequest";
        public static final String initTranSession = "InitTranSession";
        public static final String sendEMT = "SendEMT";
        public static final String sendEMTMoneyRequest = "SendEMTMoneyRequest";
        public static final String getEMTRecipientList = "GetEMTRecipientList";
        public static final String getEMTAutoDepositRegistrationList = "GetEMTAutoDepositRegistrationList";
        public static final String getEMTTransactionHistory = "GetEMTTransactionHistory";
        public static final String getEMTMoneyRequestHistory = "GetEMTMoneyRequestHistory";
        public static final String addEMTAutoDepositRegistration = "AddEMTAutoDepositRegistration";
        public static final String updateEMTAutoDepositRegistration = "UpdateEMTAutoDepositRegistration";
        public static final String deleteEMTAutoDepositRegistration = "DeleteEMTAutoDepositRegistration";
        public static final String addEMTRecipientNonOTP = "AddEMTRecipientNonOTP";
        public static final String deleteEMTRecipient = "DeleteEMTRecipient";
        public static final String addEMTRecipient = "AddEMTRecipient";
        public static final String updateEMTRecipient = "UpdateEMTRecipient";
        public static final String updateEMTRecipientNonOTP = "UpdateEMTRecipientNonOTP";
        public static final String downloadLOCTransactions = "DownloadLOCTransactions";
        public static final String dailyLimits = "ClassLimits";
        public static final String dailyLimitsRS = "GetDebitCardClassLimits";
        public static final String getCount = "GetCount";
        public static final String getAllMessages = "GetAllMessages";
        public static final String openMessage = "OpenMessage";
        public static final String sendMessage = "SendMessage";
        public static final String deleteMessages = "DeleteMessages";
        public static final String keepAliveSession = "KeepAliveSession";
        public static final String keepAlive = "KeepAlive";
        
        //RGMT
        public static final String retrieveRDMDataset = "RetrieveRDMDataset";
        public static final String getRGMTRecipient = "GetRecepient";
        public static final String getRGMTPaymentHistory = "GetPaymentHistory";
        public static final String getRGMTFavoriteCurrency = "GetFavoriteCurrency";
        public static final String getRGMTFXIndicativeRates = "GetFXIndicativeRates";
        public static final String getBankDetails = "GetBankDetails";
        public static final String getFXQuote = "GetFXQuote";
        public static final String getTransactionLimit = "GetTransactionLimit";
        public static final String getPaymentHistoryById = "GetPaymentHistoryById";

        //Western Union Money Transfer
        public static final String initIntRemitLanding = "InitIntlRemitLanding";
        public static final String initSendMoneyTransfer = "InitSendMoneyTransfer";
        public static final String getCountryInfo = "GetCountryInfo";
        public static final String getDestinationCities = "GetDestinationCities";
        public static final String getRemittanceQuotation = "GetRemittanceQuotation";
        public static final String getWUTransactionHistory = "GetTransactionHistory";
        public static final String initCancelMoneyTransfer = "InitCancelMoneyTransfer";
        public static final String getTransactionDetails = "GetTransactionDetails";
        public static final String getPrepareSendRemittance = "GetPrepareSendRemittance";
        public static final String initEditRecipientName = "InitEditRecipientName";

        //Cancel Employee Credit Card
        public static final String initCancelEmployeeCreditCard = "InitCancelEmployeeCreditCard";
        //Cash Advance Credit Card
        public static final String initCashAdvanceCreditCard = "InitCashAdvanceCreditCard";
    }

    /**
     * Class to hold standard request or response Key's
     */
    public static class Key {
        public static final String mfaDeviceToken = "mfaDeviceToken";
        public static final String rqUID = "rqUID";
        public static final String credential = "credential";
        public static final String creditCardNumber = "creditCardNumber";
        public static final String availableBalance = "availableBalance";
        public static final String cvcCode = "cvcCode";
        public static final String authStatus = "authStatus";
        public static final String fromList = "fromList";
        public static final String toList = "toList";
        public static final String accountFrom = "accountFrom";
        public static final String accountFromIndex = "accountFromIndex";
        public static final String accountTo = "accountTo";
        public static final String accountToIndex = "accountToIndex";
        public static final String amount = "amount";
        public static final String currency = "currency";
        public static final String accountType = "accountType";
        public static final String accountPosition = "accountPosition";
        public static final String accounts = "accounts";
        public static final String accountAction = "accountAction";
        public static final String availableAmount = "availableAmount";
        public static final String accountBalance = "accountBalance";
        public static final String ccx = "ccx";
        public static final String index = "index";
        public static final String cardNumber = "cardNumber";
        public static final String feeAmount = "feeAmount";
        public static final String rscType = "type";
        public static final String statementDates = "statementDates";
        public static final String statementBalance = "statementBalance";
        public static final String currentBalance = "currentBalance";
        public static final String minimumPaymentDue = "minimumPaymentDue";
        public static final String statementYear = "year";
        public static final String statementMonth = "month";
        public static final String statementAddressType = "addressType";
        public static final String statementAddress = "address";
        public static final String accountIndex = "accountIndex";
        public static final String mcAccountIndex = "mcAccountIndex";
        public static final String statementDate = "statementDate";
        public static final String convertedAmount = "convertedAmount";
        public static final String appType = "appType";
        public static final String funds = "funds";
        public static final String transferDate = "transferDate";
        public static final String transferAmount = "transferAmount";
        public static final String startDate = "startDate";
        public static final String recurringInstruction = "recurringInstruction";
        public static final String numberOfOccurances = "numberOfOccurances";
        public static final String endingType = "endingType";
        public static final String instructionId = "instructionId";
        public static final String fromAccountList = "fromAccountList";
        public static final String toAccountName = "toAccountName";
        public static final String fromAccountNumber = "fromAccountNumber";
        public static final String fromAccountName = "fromAccountName";
        public static final String toAccountNumber = "toAccountNumber";
        public static final String nextTransferDate = "nextTransferDate";
        public static final String transactionToken = "transactionToken";
        public static final String searchString = "searchString";
        public static final String billerList = "billerList";
        public static final String billerId = "billerId";
        public static final String nickname = "nickname";
        public static final String newNickname = "newNickname";
        public static final String nickName = "nickName";
        public static final String id = "id";
        public static final String payeeList = "payeeList";
        public static final String number = "number";
        public static final String accountCharacteristics = "accountCharacteristics";
        public static final String maximum = "maximum";
        public static final String minimum = "minimum";
        public static final String payeeIdList = "payeeIdList";
        public static final String type = "type";
        public static final String billPaymentEntries = "billPaymentEntries";
        public static final String paymentResponseList = "paymentResponseList";
        public static final String scheduledPaymentList = "scheduledPaymentList";
        public static final String instructionList = "instructionList";
        public static final String paymentHistoryList = "paymentHistoryList";
        public static final String paymentRefNumberList = "paymentRefNumberList";
        public static final String balance = "balance";
        public static final String maskedAccountFlag = "maskedAccountFlag";
        public static final String lastPaymentDate = "lastPaymentDate";
        public static final String lastPaymentAmount = "lastPaymentAmount";
        public static final String nextPaymentDate = "nextPaymentDate";
        public static final String nextPaymentAmount = "nextPaymentAmount";
        public static final String billerNickName = "billerNickName";
        public static final String filter = "filter";
        public static final String limitNoTxns = "limitNoTxns";
        public static final String recurringType = "recurringType";
        public static final String transactions = "lendingTransactions";
        public static final String bankAccountTransactions = "bankAccountTransactions";
        public static final String filterFromDate = "filterFromDate";
        public static final String filterToDate = "filterToDate";
        public static final String autoDepositType = "autoDepositType";
        public static final String autoDepositTypeValue = "autoDepositTypeValue";
        public static final String autoDepositId = "autoDepositId";
        public static final String fromAccountIndex = "fromAccountIndex";
        public static final String mortgageAccountIndex = "mortgageAccountIndex";
        public static final String skipPaymentDate = "skipPaymentDate";
        public static final String mortgageIndex = "mortgageIndex";
        public static final String noOfSkipPayments = "noOfSkipPayments";
        public static final String reasonForRequest = "reasonForRequest";
        public static final String guarantorPassword = "guarantorPassword";
        public static final String coBorrowerPassword = "coBorrowerPassword";
        public static final String guarantorCardNumber = "guarantorCardNumber";
        public static final String coBorrowerCardNumber = "coBorrowerCardNumber";
        public static final String newAmount = "newAmount";
        public static final String percentageIncrease = "percentageIncrease";
        public static final String warning = "warning";
        public static final String warnings = "warnings";
        public static final String senderName = "senderName";
        //creditLimitIncrease
        public static final String newLimit = "newLimit";
        public static final String housingStatus = "housingStatus";
        public static final String rentOrMortgagePayment = "rentOrMortgagePayment";
        public static final String employerName = "employerName";
        public static final String years = "years";
        public static final String months = "months";
        public static final String occupation = "occupation";
        public static final String employmentIncome = "employmentIncome";
        public static final String otherIncome = "otherIncome";
        public static final String otherIncomeSource = "otherIncomeSource";
        public static final String referenceNumber = "referenceNumber";
        public static final String accountLength = "accountLength";
        public static final String billerName = "billerName";
        public static final String billerAccountNo = "billerAccountNo";
        public static final String billerAccountNumber = "billerAccountNumber";
        public static final String billPaymentAccountList = "billPaymentAccountList";
        public static final String categories = "categories";
        public static final String categoryName = "categoryName";
        public static final String creditCardDetails = "creditCardDetails";
        public static final String baDetails = "bankAccountDetails";
        public static final String ccAcctDetails = "creditCardDetails";
        public static final String lendingAcctDetails = "locDetails";
        public static final String recipientName = "recipientName";
        public static final String recipientEmail = "recipientEmail";
        public static final String recipientLang = "recipientLang";
        public static final String recipientId = "recipientId";
        public static final String code = "code";
        public static final String qualifiedLinkedAccounts = "qualifiedForLinkingAccounts";
        public static final String linkedAccounts = "accounts";
        //preAuthBP and balance transfer
        public static final String paymentOption = "paymentOption";
        public static final String accountTransferDetails = "accountTransferDetails";
        public static final String accountName = "accountName";
        public static final String accountNumber = "accountNumber";
        public static final String mainAccount = "mainAccount";
        public static final String selectedAccount = "selectedAccount";
        public static final String senderFirstName = "senderFirstName";
        public static final String senderLastName = "senderLastName";
        //investigate BP
        public static final String paidFrom = "paidFrom";
        public static final String payee = "payee";
        public static final String payeeId = "payeeId";
        public static final String payeeAccountNumber = "payeeAccountNumber";
        public static final String purpose = "purpose";
        public static final String additionalDetails = "additionalDetails";
        public static final String reference = "reference";
        public static final String paymentDate = "paymentDate";
        public static final String paymentAmount = "paymentAmount";
        public static final String ccAccountIndex = "ccAccountIndex";
        public static final String cardList = "cardList";
        //stop payment single check
        public static final String account = "account";
        public static final String chequeDate = "chequeDate";
        public static final String chequeNumber = "chequeNumber";
        public static final String unknownFlag = "unknownFlag";
        public static final String payeeName = "payeeName";
        public static final String startChequeNumber = "startChequeNumber";
        //stop payment series check
        public static final String chequeFromNumber = "chequeFromNumber";
        public static final String chequeToNumber = "chequeToNumber";
        public static final String seriesAmount = "seriesAmount";
        public static final String seriesPayeeName = "seriesPayeeName";
        //stop PAD
        public static final String date = "date";
        public static final String frequency = "frequency";
        public static final String numberOfPayments = "numberOfPayments";
        //Interest rate
        public static final String product = "product";
        public static final String products = "products";
        public static final String term = "term";
        public static final String contribution = "contribution";
        public static final String contributionOption = "contributionOption";
        public static final String renewal = "renewal";
        public static final String airMilesNumber = "airMilesNumber";
        public static final String validated = "validated";
        public static final String rates = "rates";
        public static final String rate = "rate";
        public static final String bonus = "bonus";
        //purchase RRSP
        public static final String name = "name";
        public static final String address = "address";
        public static final String city = "city";
        public static final String province = "province";
        public static final String postalCode = "postalCode";
        public static final String homePhone = "homePhone";
        public static final String mobilePhone = "mobilePhone";
        public static final String businessPhone = "businessPhone";
        public static final String sin = "sin";
        public static final String dob = "dob";
        public static final String occupationDescription = "occupationDescription";
        public static final String accountToDebit = "accountToDebit";
        public static final String contributeInExistingAccount = "contributeInExistingAccount";
        public static final String coOwner = "coOwner";
        public static final String employmentStatus = "employmentStatus";
        public static final String existingAccountNumber = "existingAccountNumber";
        public static final String coOwnerFirstName = "coOwnerFirstName";
        public static final String coOwnerLastName = "coOwnerLastName";
        public static final String coOwnerDob = "coOwnerDob";
        public static final String coOwnerSin = "coOwnerSin";
        public static final String personalUseFlag = "personalUseFlag";
        public static final String firstName = "firstName";
        public static final String lastName = "lastName";
        public static final String personTitle = "personTitle";
        public static final String initial = "initial";
        public static final String addressTypeIndex = "addressTypeIndex";
        public static final String newStreetName = "newStreetName";
        public static final String newStreetName2 = "newStreetName2";
        public static final String newUnitNumber = "newUnitNumber";
        public static final String newCity = "newCity";
        public static final String newProvince = "newProvince";
        public static final String newPostalCode = "newPostalCode";
        public static final String newHomePhoneAreaCode = "newHomePhoneAreaCode";
        public static final String newHomePhoneNumber = "newHomePhoneNumber";
        public static final String newBirthMonth = "newBirthMonth";
        public static final String newBirthDay = "newBirthDay";
        public static final String newBirthYear = "newBirthYear";
        public static final String amountInvest = "amountInvest";
        public static final String contributingExisting = "contributingExisting";
        public static final String existingAccountIndex = "existingAccountIndex";
        public static final String dobMonth = "dobMonth";
        public static final String dobDay = "dobDay";
        public static final String dobYear = "dobYear";
        public static final String unitNumber = "unitNumber";
        public static final String unitDesignator = "unitDesignator";
        public static final String contactInfo = "contactInfo";
        public static final String jumpType = "jumpType";
        public static final String magicId = "magicId";
        public static final String email = "email";
        public static final String currentPassword = "currentPassword";
        public static final String newPassword = "newPassword";
        public static final String repeatedNewPassword = "repeatedNewPassword";
        public static final String eventID = "eventID";
        public static final String description = "description";
        public static final String accountSelection = "accountSelection";
        public static final String category = "category";
        public static final String subCategory = "subCategory";
        public static final String businessTelephoneNumber = "businessTelephoneNumber";
        public static final String faxTelephoneNumber = "faxTelephoneNumber";
        public static final String homeTelephoneNumber = "homeTelephoneNumber";
        public static final String mobileTelephoneNumber = "mobileTelephoneNumber";
        //BOS Validation address
        public static final String building = "building";
        public static final String home = "home";
        public static final String inCareOf = "inCareOf";
        public static final String postal = "postal";
        public static final String statement = "statement";
        public static final String streetName = "streetName";
        public static final String streetNumber = "streetNumber";
        public static final String geographicArea = "geographicArea";
        public static final String apartmentSuiteType = "apartmentSuiteType";
        public static final String apartmentSuiteNumber = "apartmentSuiteNumber";
        public static final String deliveryModeType = "deliveryModeType";
        public static final String deliveryModeName = "deliveryModeName";
        public static final String deliveryInstallationType = "deliveryInstallationType";
        public static final String deliveryInstallationQualifier = "deliveryInstallationQualifier";
        public static final String deliveryInstallationName = "deliveryInstallationName";
        public static final String deliveryModeIndicator = "deliveryModeIndicator";
        public static final String deliveryInstallationIndicator = "deliveryInstallationIndicator";
        public static final String extraDeliveryInfo = "extraDeliveryInfo";
        public static final String functionTitleInfo = "functionTitleInfo";
        public static final String floor = "floor";
        public static final String country = "country";
        public static final String postalManagementVerificationCodeOcif = "postalManagementVerificationCodeOcif";
        public static final String emailAddress = "emailAddress";
        public static final String physicalAddress = "physicalAddress";
        public static final String ruralAddress = "ruralAddress";
        public static final String foreign = "foreign";
        public static final String valid = "valid";
        public static final String fullPhoneNumber = "fullPhoneNumber";
        public static final String areaCode = "areaCode";
        public static final String extension = "extension";
        public static final String localNumber = "localNumber";
        public static final String countryCode = "countryCode";
        public static final String allowResetPinAsEligibleAccount = "allowResetPinAsEligibleAccount";

        //emt
        public static final String pageId = "pageId";
        public static final String tranSessionId = "tranSessionId";
        public static final String userEmail = "userEmail";
        public static final String senderEmail = "senderEmail";
        public static final String securityQuestion0 = "securityQuestion0";
        public static final String securityResponse0 = "securityResponse0";
        public static final String memo = "memo";
        public static final String senderProfile = "senderProfile";
        public static final String businessLegalName = "businessLegalName";
        public static final String businessTradeName = "businessTradeName";
        public static final String senderBusinessName = "senderBusinessName";
        public static final String emtPayment = "emtPayment";
        public static final String confirmationNumber = "confirmationNumber";
        public static final String transferReferenceId = "transferReferenceId";
        public static final String message = "message";
        public static final String moneyRequestAmount = "moneyRequestAmount";
        public static final String memoText = "memoText";
        public static final String recipients = "recipients";
        public static final String accountsToCredit = "accountsToCredit";
        public static final String accountsToDebit = "accountsToDebit";
        public static final String emtMoneyRequestList = "emtMoneyRequestList";
        public static final String autoDepositRecipient = "autoDepositRecipient";
        public static final String recipientAutoDepositId = "recipientAutoDepositId";
        public static final String paymentId = "paymentId";
        public static final String securityQuestionRs0 = "securityQuestionRs0";
        public static final String accountToCredit = "accountToCredit";
        public static final String minQuestion = "minQuestion";
        public static final String receivePaymentId = "receivePaymentId";
        public static final String receiverCurrCode = "receiverCurrCode";
        public static final String status = "status";
        public static final String primary = "primary";
        public static final String transactionStatus = "transactionStatus";
        public static final String paymentRequestId = "paymentRequestId";
        public static final String paymentRequestReferenceNumber = "paymentRequestReferenceNumber";
        public static final String requesterLegalName = "requesterLegalName";
        public static final String requesterEmail = "requesterEmail";
        public static final String sendDate = "sendDate";
        public static final String registeredEmail = "registeredEmail";
        public static final String autoDepositRegistrationList = "autoDepositRegistrationList";
        public static final String autoDepositStatus = "autoDepositStatus";
        public static final String maxAutoDepositRegistrations = "maxAutoDepositRegistrations";
        public static final String custProfileInfo = "custProfileInfo";
        public static final String primaryAddress = "primaryAddress";
        public static final String ocifAccountName = "ocifAccountName";
        public static final String productName = "productName";
        public static final String preferred = "preferred";
        public static final String nameInfo = "nameInfo";
        public static final String servicePreferences = "servicePreferences";
        public static final String servicePreference = "servicePreference";
        public static final String availability = "availability";
        public static final String morning = "morning";
        public static final String evening = "evening";
        public static final String afternoon = "afternoon";
        public static final String emailInfo = "emailInfo";
        public static final String emailPreferred = "emailPreferred";
        public static final String occupationDetails = "occupationDetails";
        public static final String occupations = "occupations";
        public static final String employmentStatusList = "employmentStatusList";
        public static final String ocifCode = "ocifCode";
        public static final String position = "position";
        public static final String requireDescription = "requireDescription";
        public static final String positionMandatory = "positionMandatory";
        public static final String expiryDate = "expiryDate";
        public static final String maxPerDay = "remainingForDay";
        public static final String maxPerMonth = "remainingForMonth";
        public static final String maxPerWeek = "remainingForWeek";
        public static final String minPerTrans = "minPerTrans";
        public static final String maxPerTrans = "maxPerTrans";
        public static final String limits = "limits";
        public static final String bmoToken = "bmoToken";
        public static final String recipientAutoDepositRegisterLegalName = "recipientAutoDepositRegisterLegalName";
        public static final String deliveryMethodList = "deliveryMethodList";
        public static final String phoneNumber = "phoneNumber";
        public static final String cardNo = "cardNo";
        public static final String nonMatchingStatementAddress = "nonMatchingStatementAddress";
        public static final String formattedName = "formattedName";
        public static final String cellPhone = "cellPhone";
        public static final String bankAccounts = "bankAccounts";
        public static final String creditCardAccounts = "creditCardAccounts";
        public static final String investmentAccounts = "investmentAccounts";
        public static final String loanAccounts = "loanAccounts";
        public static final String transferHistoryList = "transferHistoryList";

        // order cheque image
        public static final String bankAccountTransaction = "bankAccountTransaction";
        public static final String keepThis = "keepThis";
        public static final String chequeImage = "chequeImage";
        public static final String cimgRef = "cimgRef";
        public static final String descr = "descr";
        public static final String txnAmount = "descr";
        public static final String txnDate = "txnDate";
        public static final String allowBillPaymentsMakePaymentAsFromAccount = "allowBillPaymentsMakePaymentAsFromAccount";
        public static final String doForceReissue = "doForceReissue";
        public static final String allowInteracETransfersSendMoneyAsFromAccount = "allowInteracETransfersSendMoneyAsFromAccount";
        public static final String cancellable = "cancellable";

        // Message Center
        public static final String messages = "messages";
        public static final String totalCount = "totalCount";
        public static final String requestMessageCount = "requestMessageCount";
        public static final String importantNoticesCount = "importantNoticesCount";
        public static final String messageType = "messageType";
        public static final String messageTypeCode = "messageTypeCode";
        public static final String messageStatus = "messageStatus";
        public static final String messageId = "messageId";
        public static final String messageIds = "messageIds";
        public static final String isDeletedSuccessfully = "isDeletedSuccessfully";
        public static final String statusCode = "statusCode";
        public static final String mySummary = "mySummary";
        public static final String maxOutgoingMoneyRequestAmount = "maxOutgoingMoneyRequestAmount";
        
        //RGMT
        public static final String rgmtBankCodeType = "BankCodeType";
        public static final String rgmtPaymentType = "PaymentType";
        public static final String rgmtSourceCurrency = "SourceCurrency";
        public static final String rgmtSourceCountryCode = "SourceCountryCode";
        public static final String rgmtBankIdType = "BankIdType";
        public static final String rgmtBankCodeTypeRequest = "bankCodeType";
        public static final String rgmtBankCodeValue = "bankCodeValue";
        public static final String rgmtDataSetCode = "dataSetCode";
        public static final String rgmtEndDate = "endDate";
        public static final String rgmtOrderBy = "orderBy";
        public static final String rgmtRecipientId = "recipientId";
        public static final String rgmtResultCount = "resultCount";
        public static final String rgmtStartDate = "startDate";
        public static final String rgmtRecipientCurrencyCodes = "recipientCurrencyCodes";
        public static final String rgmtFirstName = "firstName";
        public static final String rgmtLastName = "lastName";
        public static final String rgmtRecipients = "recipients";
        public static final String rgmtRecipient = "recipient";
        public static final String rgmtTransactionDetails = "transactionDetails";
        public static final String rgmtResult = "result";
        public static final String rgmtFXIndicativeRates = "indicativeFXRates";
        public static final String rgmtDetails = "details";
        public static final String rgmtProperties = "Properties";
        public static final String rgmtDisplayName_EN = "DisplayName_EN";
        public static final String rgmtDisplayName_FR = "DisplayName_FR";
        public static final String rgmtDestinationCurrency = "DestinationCurrency";
        public static final String rgmtReceiverCurrencyCode = "receiverCurrencyCode";
        public static final String rgmtPartyPreferencesResponse = "partyPreferencesResponse";
        public static final String rgmtPartyPreferences = "partyPreferences";
        public static final String rgmtPreferenceInstance = "preferenceInstance";
        public static final String rgmtInstanceKey = "instanceKey";
        public static final String rgmtHistoryFirstName = "firstName";
        public static final String rgmtHistoryLastName = "lastName";
        public static final String rgmtIndicativeRate = "indicativeFxRate";
        public static final String rgmtMiddleName = "middleName";
        public static final String rgmtDestinationCountryCode = "DestinationCountryCode";
        public static final String rgmtRecipientInformation = "recipientInformation";
        public static final String rgmtStatus = "status";
        public static final String rgmtTransactionDate = "transactionDate";
        public static final String rgmtWirePayment = "wirePayment";
        public static final String rgmtRemittanceAmount = "remittanceAmount";
        public static final String rgmtRemittanceAmountCurrencyCode = "remittanceAmountCurrencyCode";
        public static final String rgmtTransactionAmount = "transactionAmount";
        public static final String rgmtTansactionAmountCurrencyCode = "transactionAmountCurrencyCode";
        public static final String rgmtRecipientAddressInfo = "recipientAddressInfo";
        public static final String rgmtCountryCode = "countryCode";
        public static final String rgmtRecipientBankInfo = "recipientBankInfo";
        public static final String rgmtBankName = "bankName";
        public static final String rgmtAccountCore = "accountCore";
        public static final String rgmtAddress = "address";
        public static final String rgmtBanks = "banks";
        public static final String rgmtInstitutionTitle = "institutionTitle";
        public static final String rgmtBranch = "branch";
        public static final String rgmtBranchCode = "branchCode";
        public static final String rgmtAddressOne = "addressOne";
        public static final String rgmtCity = "city";
        public static final String rgmtStateProvinceRegion = "stateProvinceRegion";
        public static final String rgmtPostalCode = "postalCode";
        public static final String rgmtCountry = "country";
        public static final String balanceDue = "balanceDue";
        public static final String rgmtCountryISO = "countryISO";
        public static final String rgmtPrincipalAmount = "principalAmount";
        public static final String rgmtPrinAmount = "amount";
        public static final String rgmtPrinCurrency = "currency";
        public static final String rgmtCreditedAmount = "creditedAmount";
        public static final String rgmtCredAmount = "amount";
        public static final String rgmtCredCurrency = "currency";
        public static final String rgmtCredCurrencyKey = "credit_currency";
        public static final String rgmtPrincipleCurrencyKey = "principle_currency";
        public static final String rgmtQuoteFxRate = "quoteFxRate";
        public static final String rgmtFeeIncluded = "feeIncluded";
        public static final String rgmtPaymentTypePayload = "paymentType";
        public static final String rgmtRecipientCountryCode = "recipientCountryCode";
        public static final String rgmtRecipientAccountNumber = "recipientAccountNumber";
        public static final String rgmtRecipientBankId = "recipientBankId";
        public static final String rgmtRecipientBankIdType = "recipientBankIdType";
        public static final String rgmtSenderAccountNumber = "senderAccountNumber";
        public static final String rgmtSenderCurrencyCode = "senderCurrencyCode";
        public static final String rgmtTransactionReferenceId = "transactionReferenceId";
        public static final String rgmtTransferAmount = "transferAmount";
        public static final String rgmtTransferCurrencyCode = "transferCurrencyCode";
        public static final String rgmtTransactionDestinationCountryCode = "destinationCountryCode";
        public static final String rgmtDestinationCurrencyCode = "destinationCurrencyCode";
        public static final String rgmtTransactionSourceCountryCode = "sourceCountryCode";
        public static final String rgmtSourceCurrencyCode = "sourceCurrencyCode";
        public static final String rgmtDebitCardNumber = "debitCardNumber";
        public static final String rgmtAvailableFundTransferBalance = "availableFundTransferBalance";
        public static final String rgmtRecipientBankCode="recipientBankCode";
        public static final String summaryBalance = "summaryBalance";
        public static final String categoryType = "categoryType";

        // Western Union Money Transfer
        public static final String westernUnionRegistered = "registered";
        public static final String countryIndex = "countryIndex";
        public static final String provinceIndex = "provinceIndex";
        public static final String pickupInstruction = "pickupInstruction";
        public static final String provincesList = "provincesList";
        public static final String corridorSecurityQuestionRequirementType = "corridorSecurityQuestionRequirementType";
        public static final String canadianAmount = "canadianAmount";
        public static final String destinationAmount = "destinationAmount";
        public static final String destinationCity = "destinationCity";
        public static final String destinationCurrencyCode = "destinationCurrencyCode";
        public static final String destinationProvince = "destinationProvince";
        public static final String destinationCurrency = "destinationCurrency";
        public static final String promoCode = "promoCode";
        public static final String exchangeRate = "exchangeRate";
        public static final String couponDiscountAmount = "couponDiscountAmount";
        public static final String originalFeeAmount = "originalFeeAmount";
        public static final String totalAmount = "totalAmount";
        public static final String promoCodeMsg = "promoCodeMsg";
        public static final String wuTransactions = "transactions";
        public static final String floatingExchangeRateIndicator = "floatingExchangeRateIndicator";
        public static final String hubReferenceId = "hubReferenceId";
        public static final String hubRefId = "hubRefId";
        public static final String emailaddress = "emailaddress";
        public static final String securityQuestion = "securityQuestion";
        public static final String securityResponse1 = "securityResponse1";
        public static final String accountNumberDisplay = "accountNumberDisplay";
        public static final String currencyName = "currencyName";
        public static final String accountsToIR = "accountsToIR";
        public static final String countryList = "countryList";
        public static final String wuMoneyControlId = "wuMoneyControlId";
        public static final String destinationCountry = "destinationCountry";
        public static final String dateTimeSent = "dateTimeSent";
        public static final String sentAmount = "sentAmount";
        public static final String destAmount = "destAmount";
        public static final String fee = "fee";
        public static final String confirmationId = "confirmationId";
        public static final String originalFirstName = "originalFirstName";
        public static final String originalLastName = "originalLastName";
        public static final String customerName = "customerName";
    }

    /**
     * Class to hold standard BOS error Codes
     */
    public static class ErrorCodes {
        public static final String CCXHUB00531 = "CCX/HUB/00531";
        public static final String CCXHUB00532 = "CCX/HUB/00532";
        public static final String CCXHUB00533 = "CCX/HUB/00533";
        public static final String CCXHUB00534 = "CCX/HUB/00534";
        public static final String CCXHUB00535 = "CCX/HUB/00535";
        public static final String TBHUBH002 = "TB/HUB/H-002";

        public static final String TBHUBH001 = "TB/HUB/H-001";
        public static final String MT056 = "MT/056";
        public static final String PC022033 = "PC/O/2-2033";
        public static final String TBHUBP57 = "TB/HUB/P-57";
        public static final String BPHUBP57 = "BP/HUB/P-57";
        public static final String BAMT10015 ="BA/MT/10015";
        public static final String CCXHUB00540 = "CCX/HUB/00540";

    }


    /**
     * auth and call initTYPE (TYPE = BP, Transfer EMT, GLOBALTransfers) and pass the response to build acctList per type
     *
     * @param actListType
     * @return
     */
    public static List<String> getAcctList(AutomationData.ACCT_DROPDOWN_LIST actListType) {
        List<String> acctList = null;
        List<HashMap> entitlements = null;
        List<HashMap> entitlementsResponse = null;
        switch (actListType) {
            case PAYBILL:
                try {
                    acctList = getAcctListForDropDown(BOS_InitPayBill.bosInitPayBill(),
                            String.format("%s.%s.%s", getResponseNode(Node.initBillPay), BodyRs, "fromAccountList"));
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            case TRANSFERFROM:
                try {
                    acctList = getAcctListForDropDown(BOS_InitTransfer.bosInitTransfer(),
                            String.format("%s.%s.%s", getResponseNode(Node.initTransfer), BodyRs, "fromList"));
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            case TRANSFERTO:
                try {
                    acctList = getAcctListForDropDown(BOS_InitTransfer.bosInitTransfer(),
                            String.format("%s.%s.%s", getResponseNode(Node.initTransfer), BodyRs, "toList"));
                    ;
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            case ORDERCHEQUES:
                entitlements = new ArrayList<>();
                entitlementsResponse = new ArrayList();
                //preparing data for getAcctListForDropDownOrderCheque()
                try {
                    BOS_Entitlements.bosEntitlementsSuccessMessage();
                    Response responseFromEntitlements = BOS_Entitlements.getEntitlementResponse();
                    entitlementsResponse = responseFromEntitlements.jsonPath()
                            .getList(String.format("%s.%s.%s", getResponseNode(Node.entitlements), BodyRs, Key.bankAccounts));
                    if (entitlementsResponse.size() > 0)
                        entitlements.addAll(entitlementsResponse);
                    entitlementsResponse = new ArrayList();

                    entitlementsResponse = responseFromEntitlements.jsonPath()
                            .getList(String.format("%s.%s.%s", getResponseNode(Node.entitlements), BodyRs, Key.creditCardAccounts));
                    if (entitlementsResponse.size() > 0)
                        entitlements.addAll(entitlementsResponse);
                    entitlementsResponse = new ArrayList();

                    entitlementsResponse = responseFromEntitlements.jsonPath()
                            .getList(String.format("%s.%s.%s", getResponseNode(Node.entitlements), BodyRs, Key.investmentAccounts));
                    if (entitlementsResponse.size() > 0)
                        entitlements.addAll(entitlementsResponse);
                    entitlementsResponse = new ArrayList();

                    entitlementsResponse = responseFromEntitlements.jsonPath()
                            .getList(String.format("%s.%s.%s", getResponseNode(Node.entitlements), BodyRs, Key.loanAccounts));
                    if (entitlementsResponse.size() > 0)
                        entitlements.addAll(entitlementsResponse);
                    entitlementsResponse = new ArrayList();

                    BOS_GetMyAccountSummary.bosGetMySummary();
                    acctList = getAcctListForDropDownBasedOnEntitlement(BOS_GetMyAccountSummary.getGetMyAccountSummaryResponse(),
                            String.format("%s.%s.%s", getResponseNode(Node.getMySummary), BodyRs, "categories.products"), entitlements,"allowOrderCheques");
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            case REORDERCHEQUES:
                entitlements = new ArrayList<>();
                entitlementsResponse = new ArrayList();
                try {
                    BOS_Entitlements.bosEntitlementsSuccessMessage();
                    Response responseFromEntitlements = BOS_Entitlements.getEntitlementResponse();
                    entitlementsResponse = responseFromEntitlements.jsonPath()
                            .getList(String.format("%s.%s.%s", getResponseNode(Node.entitlements), BodyRs, Key.bankAccounts));
                    if (entitlementsResponse.size() > 0)
                        entitlements.addAll(entitlementsResponse);
                    entitlementsResponse = new ArrayList();

                    entitlementsResponse = responseFromEntitlements.jsonPath()
                            .getList(String.format("%s.%s.%s", getResponseNode(Node.entitlements), BodyRs, Key.creditCardAccounts));
                    if (entitlementsResponse.size() > 0)
                        entitlements.addAll(entitlementsResponse);
                    entitlementsResponse = new ArrayList();

                    entitlementsResponse = responseFromEntitlements.jsonPath()
                            .getList(String.format("%s.%s.%s", getResponseNode(Node.entitlements), BodyRs, Key.investmentAccounts));
                    if (entitlementsResponse.size() > 0)
                        entitlements.addAll(entitlementsResponse);
                    entitlementsResponse = new ArrayList();

                    entitlementsResponse = responseFromEntitlements.jsonPath()
                            .getList(String.format("%s.%s.%s", getResponseNode(Node.entitlements), BodyRs, Key.loanAccounts));
                    if (entitlementsResponse.size() > 0)
                        entitlements.addAll(entitlementsResponse);
                    entitlementsResponse = new ArrayList();

                    BOS_GetMyAccountSummary.bosGetMySummary();
                    acctList = getAcctListForDropDownBasedOnEntitlement(BOS_GetMyAccountSummary.getGetMyAccountSummaryResponse(),
                            String.format("%s.%s.%s", getResponseNode(Node.getMySummary), BodyRs, "categories.products"), entitlements,"allowReorderCheques");
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;

            case EMT:
                //TODO when initEMT is ready from API perspective
                break;
            case SERVICECHARGEINQUIRY:
                entitlements = new ArrayList<>();
                entitlementsResponse = new ArrayList();
                try {
                    BOS_Entitlements.bosEntitlementsSuccessMessage();
                    Response responseFromEntitlements = BOS_Entitlements.getEntitlementResponse();
                    entitlementsResponse = responseFromEntitlements.jsonPath()
                            .getList(String.format("%s.%s.%s", getResponseNode(Node.entitlements), BodyRs, Key.bankAccounts));
                    if (entitlementsResponse.size() > 0)
                        entitlements.addAll(entitlementsResponse);
                    entitlementsResponse = new ArrayList();

                    entitlementsResponse = responseFromEntitlements.jsonPath()
                            .getList(String.format("%s.%s.%s", getResponseNode(Node.entitlements), BodyRs, Key.creditCardAccounts));
                    if (entitlementsResponse.size() > 0)
                        entitlements.addAll(entitlementsResponse);
                    entitlementsResponse = new ArrayList();

                    entitlementsResponse = responseFromEntitlements.jsonPath()
                            .getList(String.format("%s.%s.%s", getResponseNode(Node.entitlements), BodyRs, Key.investmentAccounts));
                    if (entitlementsResponse.size() > 0)
                        entitlements.addAll(entitlementsResponse);
                    entitlementsResponse = new ArrayList();

                    entitlementsResponse = responseFromEntitlements.jsonPath()
                            .getList(String.format("%s.%s.%s", getResponseNode(Node.entitlements), BodyRs, Key.loanAccounts));
                    if (entitlementsResponse.size() > 0)
                        entitlements.addAll(entitlementsResponse);
                    entitlementsResponse = new ArrayList();

                    BOS_GetMyAccountSummary.bosGetMySummary();
                    acctList = getAcctListForDropDownBasedOnEntitlement(BOS_GetMyAccountSummary.getGetMyAccountSummaryResponse(),
                            String.format("%s.%s.%s", getResponseNode(Node.getMySummary), BodyRs, "categories.products"), entitlements,"allowServiceChargeInquiry");
                } catch (Exception e) {
                    Logger.logWarning(String.format("Could not retrieve the Account list  - %s", e.getMessage()));
                   throw new RuntimeException(e);
                }
                break;
            case TRACEACHEQUE:
                entitlements = new ArrayList<>();
                entitlementsResponse = new ArrayList();
                try {
                    BOS_Entitlements.bosEntitlementsSuccessMessage();
                    Response responseFromEntitlements = BOS_Entitlements.getEntitlementResponse();
                    entitlementsResponse = responseFromEntitlements.jsonPath()
                            .getList(String.format("%s.%s.%s", getResponseNode(Node.entitlements), BodyRs, Key.bankAccounts));
                    if (entitlementsResponse.size() > 0)
                        entitlements.addAll(entitlementsResponse);
                    entitlementsResponse = new ArrayList();

                    entitlementsResponse = responseFromEntitlements.jsonPath()
                            .getList(String.format("%s.%s.%s", getResponseNode(Node.entitlements), BodyRs, Key.creditCardAccounts));
                    if (entitlementsResponse.size() > 0)
                        entitlements.addAll(entitlementsResponse);
                    entitlementsResponse = new ArrayList();

                    entitlementsResponse = responseFromEntitlements.jsonPath()
                            .getList(String.format("%s.%s.%s", getResponseNode(Node.entitlements), BodyRs, Key.investmentAccounts));
                    if (entitlementsResponse.size() > 0)
                        entitlements.addAll(entitlementsResponse);
                    entitlementsResponse = new ArrayList();

                    entitlementsResponse = responseFromEntitlements.jsonPath()
                            .getList(String.format("%s.%s.%s", getResponseNode(Node.entitlements), BodyRs, Key.loanAccounts));
                    if (entitlementsResponse.size() > 0)
                        entitlements.addAll(entitlementsResponse);
                    entitlementsResponse = new ArrayList();

                    BOS_GetMyAccountSummary.bosGetMySummary();
                    acctList = getAcctListForDropDownBasedOnEntitlement(BOS_GetMyAccountSummary.getGetMyAccountSummaryResponse(),
                            String.format("%s.%s.%s", getResponseNode(Node.getMySummary), BodyRs, "categories.products"), entitlements,"allowTraceCheques");
                } catch (Exception e) {
                    Logger.logWarning(String.format("Could not retrieve the Account list  - %s", e.getMessage()));
                    throw new RuntimeException(e);
                }
                break;
            case GLOBALMONEYTRANSFER:
                //TODO when initGlobalTRSF is ready from API perspective
                break;
            default:
                break;

        }
        return acctList;
    }

    /**
     * get AcctIndex for a specific Acct Type
     *
     * @param acctCategory
     * @param acctNumber
     * @return
     */
    public static Integer getAcctIndexForAccount(AutomationData.ACCT_CATEGORY acctCategory, String acctNumber) {
        String categoryName = "";
        Integer acctIndex = -1;
        List<List<Map<Integer, Object>>> products = null;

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
        try {
            BOS_GetMyAccountSummary.bosGetMySummary();
            products = BOS_GetMyAccountSummary.getGetMyAccountSummaryResponse().jsonPath()
                    .getList(String.format("%s.%s.%s.findAll{it.%s=='%s'}.%s",
                            getResponseNode(Node.getMySummary), BodyRs, Key.categories, Key.categoryName, categoryName, Key.products));
            acctIndex = getAcctIndex(products, acctNumber);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return acctIndex;
    }

    /**
     * get Product Information for a specific Acct Type and Acct Number
     *
     * @param acctCategory - AutomationData.ACCT_CATEGORY
     * @param acctNumber
     * @return - HashMap of Product Info
     */
    public static HashMap getAcctInfoMapForAccount(AutomationData.ACCT_CATEGORY acctCategory, String acctNumber) {
        String categoryName = "";
        HashMap productObj = new HashMap();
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
        try {
            List<Map<String, Object>> productList =
                    getAuthenticateResponse().jsonPath()
                            .getList(String.format("%s.%s.%s.%s.findAll{it.%s=='%s'}.%s", getResponseNode(Node.authenticate), BodyRs, "mySummary", "categories", "categoryName", categoryName, "products.flatten()"));
            productList.forEach(product -> {
                if (product != null && ((String) product.get("accountNumber")).replaceAll("[\\s-]+", "").equalsIgnoreCase(acctNumber)) {
                    productObj.put(Key.productName, product.get("productName"));
                    productObj.put(Key.ocifAccountName, product.get("ocifAccountName"));
                    productObj.put(Key.accountIndex, product.get("accountIndex"));
                    productObj.put(Key.accountBalance, product.get("accountBalance"));
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        return productObj;
    }

    /**
     * get statements Dates for an account
     *
     * @param acctIndex
     * @param filter
     * @param limit
     * @return
     */
    public static List<String> getStatementDatesForAccount(AutomationData.ACCT_CATEGORY acctCategory, Integer acctIndex, String filter, String limit) {
        List<String> statementDates = null;
        JSONObject bodyRq = new JSONObject();

        bodyRq.put(Key.accountIndex, acctIndex);
        bodyRq.put(Key.filter, filter);
        bodyRq.put(Key.limitNoTxns, limit);

        try {
            switch (acctCategory) {
                case CREDITCARD -> {
                    BOS_GetCCAccountDetails.getCCAccountDetails(bodyRq);
                    statementDates = BOS_GetCCAccountDetails.getCcAccountDetailsResponse().jsonPath()
                            .getList(String.format("%s.%s.%s.%s", getResponseNode(Node.getCCAccountDetails),
                                    BodyRs, Key.ccAcctDetails, Key.statementDates));
                }
                case LOANANDMORTGAGES -> {
                    BOS_GetLendingAccountDetails.getLendingAccountDetails(bodyRq);
                    statementDates = BOS_GetLendingAccountDetails.getLendingAccountDetailsResponse().jsonPath()
                            .getList(String.format("%s.%s.%s.%s", getResponseNode(Node.getLendingAccountDetails),
                                    BodyRs, Key.lendingAcctDetails, Key.statementDates));
                }
                default -> {
                    statementDates = null;
                    break;
                }

            }


        } catch (Exception e) {
            e.printStackTrace();
        }
        return statementDates;
    }

    /**
     * retrieve transactions for a specific account type
     *
     * @param acctCategory
     * @param acctIndex
     * @param filter
     * @param fromDate
     * @param toDate
     * @param limit
     * @return
     */
    public static List<Map<String, Object>> getAccountTransactions(AutomationData.ACCT_CATEGORY acctCategory, Integer acctIndex,
                                                                   String filter, String fromDate, String toDate, String limit) {
        List<Map<String, Object>> transactions = null;
        JSONObject bodyRq = new JSONObject();
        Response acctDetailsResponse = null;
        try {
            switch (acctCategory) {
                case BANKACCOUNTS -> {
                    bodyRq.put(Key.accountIndex, acctIndex);
                    bodyRq.put(Key.filterFromDate, fromDate);
                    bodyRq.put(Key.filterToDate, toDate);
                    bodyRq.put(Key.limitNoTxns, limit);
                    BOS_GetBAAccountDetails.getBAAccountDetails(bodyRq);
                    acctDetailsResponse = BOS_GetBAAccountDetails.getBAAccountDetailsResponse();
                    transactions = acctDetailsResponse.jsonPath()
                            .getList(String.format("%s.%s.%s", getResponseNode(Node.getBAAccountDetails), BodyRs, Key.bankAccountTransactions));
                }
                case CREDITCARD -> {
                    bodyRq.put(Key.accountIndex, acctIndex);
                    bodyRq.put(Key.filter, filter);
                    bodyRq.put(Key.limitNoTxns, limit);
                    BOS_GetCCAccountDetails.getCCAccountDetails(bodyRq);
                    acctDetailsResponse = BOS_GetCCAccountDetails.getCcAccountDetailsResponse();
                    transactions = acctDetailsResponse.jsonPath()
                            .getList(String.format("%s.%s.%s", getResponseNode(Node.getCCAccountDetails), BodyRs, Key.transactions));
                }
                case LOANANDMORTGAGES -> {
                    bodyRq.put(Key.accountIndex, acctIndex);
                    bodyRq.put(Key.filter, filter);
                    bodyRq.put(Key.limitNoTxns, limit);
                    BOS_GetLendingAccountDetails.getLendingAccountDetails(bodyRq);
                    acctDetailsResponse = BOS_GetLendingAccountDetails.getLendingAccountDetailsResponse();
                    transactions = acctDetailsResponse.jsonPath()
                            .getList(String.format("%s.%s.%s", getResponseNode(Node.getLendingAccountDetails), BodyRs, Key.transactions));
                }
                case INVESTMENTS -> {
                    //TODO INVESTMENTS  Accounts
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return transactions;
    }

    /**
     * build acct DropDown List based on response from BOS API calls
     *
     * @param response
     * @param pathToBeExtracted
     * @return
     */
    private static List<String> getAcctListForDropDown(Response response, String pathToBeExtracted) {
        ArrayList<String> acctList = new ArrayList<>();
        List<Map<String, String>> bpList = response.jsonPath().getList(pathToBeExtracted);
        bpList.forEach(acct -> {
            String nickName = "";
            String currency = (isFrench()) ? " US" : " USD";
            String acctToBeDisplayed = ((String) acct.get("number")).replaceAll(" ", "").replaceAll("-", "");
            String balance = (acct.get("currency").equalsIgnoreCase("USD")) ? " $" + acct.get("balance") + currency : " $" + acct.get("balance");
            if (acct.containsKey("nickName")) {
                nickName = (acct.get("nickName").equalsIgnoreCase("")) ? "" : " (" + acct.get("nickName") + ") ";
            }
            acctList.add(acct.get("name") + nickName + " " + acctToBeDisplayed.substring(acctToBeDisplayed.length() - 4) + balance);
        });
        return acctList;
    }

    /**
     * build acct DropDown List based on response from BOS API calls - special case different than BDBN-805
     *
     * @param response
     * @param pathToBeExtracted
     * @return
     */
    private static List<String> getAcctListForDropDownBasedOnEntitlement(Response response, String pathToBeExtracted, List<HashMap> entitlements,String attribute) {
        ArrayList<String> acctList = new ArrayList<>();
        List<List<Map<String, String>>> actList = response.jsonPath().getList(pathToBeExtracted);
        actList.forEach(acctType -> {
            if (acctType != null) {
                acctType.forEach(acct -> {
                    String nickName = "";
                    String acctToBeDisplayed = ((String) acct.get(Key.accountNumber));
                    if (getRightsFromEntitlements(attribute, acctToBeDisplayed, entitlements)) {
                        acctToBeDisplayed = acctToBeDisplayed.replaceAll(" ", "").replaceAll("-", "");
                        if (acct.containsKey("nickName")) {
                            nickName = (acct.get("nickName").equalsIgnoreCase("")) ? "" : " (" + acct.get("nickName") + ") ";
                        }
                        try {
                            acctList.add(acct.get("productName") + nickName + " " + BaseTest.getLast4Characters(acctToBeDisplayed));
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    }
                });
            }
        });
        return acctList;
    }

    /**
     * extract attribute entitlements value
     *
     * @param attribute
     * @param acct
     * @param entitlements
     * @return
     */
    private static boolean getRightsFromEntitlements(String attribute, String acct, List<HashMap> entitlements) {
        List<Boolean> actAttribute = entitlements.stream()
                .filter(account -> acct.equals(account.get(Key.accountNumber)))
                .map(account -> account.get(attribute))
                .map(Boolean.class::cast)
                .collect(Collectors.toList());
        if (actAttribute.size() > 0 && actAttribute.get(0) != null) return actAttribute.get(0);
        return false;
    }

    /**
     * helper method to filter accounts and return proper index for an account
     *
     * @param products
     * @param accountNumber
     * @return
     */
    private static Integer getAcctIndex(List<List<Map<Integer, Object>>> products, String accountNumber) {
        List<Map<Integer, Object>> accts = products.get(0);
        List<Map<Integer, Object>> myIndex = accts.stream()
                .filter(product -> product.get("accountNumber").equals(accountNumber))
                .collect(Collectors.toList());

        return (Integer) myIndex.get(0).get("accountIndex");
    }

    /**
     * format account to be able to pull it from api and get Acct Index
     *
     * @param acctCategory
     * @param account
     * @return
     */
    public static String formatAccount(AutomationData.ACCT_CATEGORY acctCategory, String account) {
        StringBuilder formattedAccount = new StringBuilder();
        switch (acctCategory) {
            case BANKACCOUNTS -> {
                formattedAccount.append(account.substring(0, 4))
                        .append(" ")
                        .append(account.substring(5, 9))
                        .append("-")
                        .append(account.substring(9, 12));
            }
            case LOANANDMORTGAGES -> {
                formattedAccount.append(account.substring(0, 4))
                        .append(" ")
                        .append(account.substring(4, 8))
                        .append("-")
                        .append(account.substring(8, 11));
            }
            case CREDITCARD -> {
                formattedAccount.append(account.substring(0, 4))
                        .append("-")
                        .append(account.substring(4, 8))
                        .append("-")
                        .append(account.substring(8, 12))
                        .append("-")
                        .append(account.substring(12, 16));
            }
            case INVESTMENTS -> {
                //TODO
            }
            default -> {
                formattedAccount = formattedAccount.append("");
            }
        }
        return formattedAccount.toString();
    }

    public static String formatAmount(String amount) {
        BigDecimal convertAmount = new BigDecimal(amount);
        DecimalFormat expFormat = new DecimalFormat("##0.00");
        return expFormat.format(convertAmount);
    }

    /**
     * build malicious json and make appropriate calls to endpoints provided
     * <p>
     * generic method to parse all keys from reqBody provided to this method,
     * excluding the ones that are bypassed by malicious framework.
     * For each key add every word from malicious List provided in Automation data to exercise maximum combination possible.
     * It will be done only for properties that are not nested
     * softAssertion is used in order to make all calls for a specific endpoint and in the end to flush out all errors (if any)
     *
     * @param url
     * @param reqBodyToBeSendToEndpoint
     * @param method
     * @param node
     * @throws Exception
     */
    public static void maliciousCall(String url, JSONObject reqBodyToBeSendToEndpoint, Method method, String node) throws Exception {
        Response response;
        JSONObject reqHdr = getHdrRq();
        RequestSpecification request = getRequestHeader();
        JSONObject jsonExpectedMaliciousResponse = new JSONObject();
        SoftAssert softAssertion = new SoftAssert();
        JSONObject newJsonBody = new JSONObject();

        JSONParser jsonParser = new JSONParser();
        List<String> maliciousText = AutomationData.getMaliciousText();

        try {
            FileReader reader = new FileReader(bosMaliciousExpectedResponse);
            //Read JSON file
            Object obj = jsonParser.parse(reader);
            jsonExpectedMaliciousResponse = (JSONObject) obj;
            List errorList = (List) ((JSONObject) jsonExpectedMaliciousResponse.get(BodyRs)).get("errorList");

            for (Object keyStr : reqBodyToBeSendToEndpoint.keySet()) {
                if (keyStr instanceof String) {
                    if (!bosMaliciousBypassProperties.contains((String) keyStr)) {
                        for (String maliciousWord : maliciousText) {
                            newJsonBody = (JSONObject) jsonParser.parse(reqBodyToBeSendToEndpoint.toJSONString());
                            if (newJsonBody.get(keyStr) instanceof String ||
                                    newJsonBody.get(keyStr) instanceof Long ||
                                    newJsonBody.get(keyStr) instanceof Double ||
                                    newJsonBody.get(keyStr) instanceof Boolean
                            ) {
                                newJsonBody.put(keyStr, maliciousWord);
                                request = requestBuilder(node, reqHdr, newJsonBody);
                                Logger.logComment(request.toString());
                                response = sendRequest(request, method, url);
                                response.getBody().prettyPeek();
                                List actualMaliciousResponse = response.getBody().jsonPath()
                                        .getList(String.format("%s.%s.%s", getResponseNode(node), BodyRs, "errorList"));

                                softAssertion.assertEquals(actualMaliciousResponse, errorList,
                                        "Error occurred for json property: " + "\"" + keyStr + "\"" + " = " + "\"" +
                                                newJsonBody.get(keyStr) + "\"" + " response is |-----> " +
                                                response.getBody().jsonPath().getString(String.format("%s.%s", getResponseNode(node), BodyRs)));
                            }

                        }
                    }
                }
            }
        } catch (
                Exception e) {
            e.printStackTrace();
            softAssertion.assertAll();
        }
        softAssertion.assertAll();
    }


    /**
     * Parse list of malicious jsons generated by jsonMaliciousFactory and place all calls and soft assert them to capture all errors
     *
     * @param grandParentKey
     * @param parentKey
     * @param json
     * @param count
     * @param method
     * @param node
     * @param url
     * @throws Exception
     */
    public void maliciousCallRecursive(String grandParentKey, String parentKey, JSONObject json, int count, Method method, String node, String url) throws Exception {
        @SuppressWarnings("unchecked")
        Response response;
        JSONObject reqHdr = getHdrRq();
        RequestSpecification request = getRequestHeader();
        List<String> maliciousText = AutomationData.getMaliciousText();
        Iterator<String> keys = json.keySet().iterator();
        String jayPath = "";
        softAssertion = new SoftAssert();
        JSONParser jsonParser = new JSONParser();
        JSONObject jsonExpectedMaliciousResponse = new JSONObject();

        try {
            FileReader reader = new FileReader(bosMaliciousExpectedResponse);
            Object obj = jsonParser.parse(reader);
            jsonExpectedMaliciousResponse = (JSONObject) obj;
            List errorList = (List) ((JSONObject) jsonExpectedMaliciousResponse.get(BodyRs)).get("errorList");
            // build all malicious jsons
            jsonMaliciousFactory(grandParentKey, parentKey, json, count);
            // parse malicious jsons created by recursive above methid and call the endpoint
            for (JSONObject maliciousReq : maliciousJsons.get()) {
                request = requestBuilder(node, reqHdr, maliciousReq);
                Logger.logComment(request.toString());
                response = sendRequest(request, method, url);
                response.getBody().prettyPeek();
                List actualMaliciousResponse = response.getBody().jsonPath()
                        .getList(String.format("%s.%s.%s", getResponseNode(node), BodyRs, "errorList"));

                softAssertion.assertEquals(actualMaliciousResponse, errorList,
                        "-----------------------" + "\n" +
                                "Error occurred for json body:" + maliciousReq + "\n " +
                                "response is |-----> " + response.getBody().jsonPath().getString(String.format("%s.%s", getResponseNode(node), BodyRs)) + "\n" +
                                "-----------------------");
            }

        } catch (Exception e) {
            e.printStackTrace();
            softAssertion.assertAll();
        }
        softAssertion.assertAll();
    }

    /**
     * build malicious jsons for each property in order to check malicious calls
     * Recursive parse of JSON body to have nested JSON's and list parsed in order to exercise all properties and update them with malicious words
     *
     * @param grandParentKey
     * @param parentKey
     * @param json
     * @param count
     * @throws Exception
     */
    private void jsonMaliciousFactory(String grandParentKey, String parentKey, JSONObject json, int count) throws Exception {
        @SuppressWarnings("unchecked") Response response;
        List<String> maliciousText = AutomationData.getMaliciousText();
        List<JSONObject> maliciousJsonObjects = new ArrayList<>();
        Iterator<String> keys = json.keySet().iterator();
        JSONParser jsonParser = new JSONParser();
        String jayPath = "";
        while (keys.hasNext()) {
            String key = keys.next();
            if (!bosMaliciousBypassProperties.contains(key)) {
                Object val = null;
                val = json.get(key);

                if (val.getClass().getTypeName().contains("JSONArray") || val.getClass().getTypeName().contains("ArrayList")) {
                    List<JSONObject> jArr = (List<JSONObject>) val;
                    for (int i = 0; i < jArr.size(); i++) {
                        count++;
                        JSONObject childJSONObject = (JSONObject) jArr.get(i);
                        jsonMaliciousFactory(parentKey, key, childJSONObject, count);
                    }

                } else if (val.getClass().getTypeName().equals("org.json.simple.JSONObject")) {
                    jsonMaliciousFactory(parentKey, key, (JSONObject) val, count);

                } else {
                    if (val.getClass().getTypeName().toString().equals("org.json.simple.JSONObject$Null")) {
                        val = "null";
                    }
                    if (val != null) {

                        if (count > 0) {
                            int listItem = count - 1;
                            if (!grandParentKey.isEmpty()) {
                                jayPath = "$" + "." + grandParentKey + "[" + listItem + "]" + "." + parentKey + "." + key;
                            } else if (!parentKey.isEmpty()) {
                                jayPath = "$" + "." + parentKey + "[" + listItem + "]" + "." + key;
                            } else {
                                jayPath = "$" + "." + key;
                            }
                        } else {
                            if (!grandParentKey.isEmpty()) {
                                jayPath = "$" + "." + grandParentKey + "." + parentKey + "." + key;
                            } else if (!parentKey.isEmpty()) {
                                jayPath = "$" + "." + parentKey + "." + key;
                            } else {
                                jayPath = "$" + "." + key;
                            }
                        }
                    }
                    for (String maliciousWord : maliciousText) {
                        JSONObject initialObject = (JSONObject) jsonParser.parse(getJsonToBeParsedForMalicious().toJSONString());
                        DocumentContext jsonUpdated = JsonPath.using(Configuration.defaultConfiguration()).parse(initialObject);
                        jsonUpdated.set(jayPath, maliciousWord).jsonString();
                        JSONObject maliciousReq = jsonUpdated.json();
                        maliciousJsonObjects.add(maliciousReq);

                    }
                }
            }
        }
        // saved malicious objects in localThread variable to be used in calls
        getMaliciousJsons().addAll(maliciousJsonObjects);
        setMaliciousJsons(getMaliciousJsons());
    }
}
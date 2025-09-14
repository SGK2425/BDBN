/**
 * Holds Base Methods for BOS and Channel Service API's
 * Created by roland.castelino on 2021-02-28
 */
package com.quantum.steps.api;

import com.github.javafaker.Faker;
import com.quantum.listeners.ProxyListener;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import io.restassured.RestAssured;
import io.restassured.config.ConnectionConfig;
import io.restassured.filter.log.ErrorLoggingFilter;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Calendar;

import static io.restassured.RestAssured.given;

public class API_Base {

    // Need to be initialized when their values are being set
    private static String sitEnvironment;

    protected static final String defaultCurrency = "CAD";
    protected static final int defaultExpireDays = 6;
    protected static final int add3Transactions = 3;
    protected static final int add5Transactions = 5;

    protected static AutomationData testData = new AutomationData();

    /**
     * Static Block to act as setup to initialize data
     */
    static {
        try {
            Logger.logComment("API Base - Static block");
            testData.setUp();
        } catch (Exception e) {
            Logger.logWarning("Error - Static block to initialize and setup API Base failed");
            e.printStackTrace();
        }
    }

    // Enum for SIT environments
    public enum SIT_Environment {
        SIT1 ("SIT1"),
        SIT2 ("SIT2"),
        SIT3 ("SIT3"),
        SIT8 ("SIT8");

        private final String environment;

        SIT_Environment (final String environment) {
            this.environment = environment;
        }

        public String toString() {
            return environment;
        }
    }

    /**
     * Get SIT environment from System Properties
     * @return user defined SIT env
     * @throws Exception
     */
    protected static String getSITEnvironmentFromSystemProperties() throws Exception {
        Logger.logAction("Getting SIT environment from System Properties");
        String envSIT = AutomationData.Environments.getSITEnv();

        if (envSIT == null || envSIT.equals("")) {
            Logger.logWarning("SIT Environment NOT specified. Please add the 'testSIT_Env' property to provide SIT environment");
            throw new Exception("SIT Environment NOT specified. Please add the 'testSIT_Env' property to provide SIT environment");
        }

        return envSIT.toUpperCase();
    }

    /**
     * Set SIT environment for execution
     * @param environment SIT env
     * @throws Exception
     */
    protected static void setSITEnvironment(String environment) throws Exception {
        sitEnvironment = environment;
    }

    /**
     * Get SIT environment for execution
     * @return SIT env
     * @throws Exception
     */
    protected static String getSITEnvironment() throws Exception {
        return sitEnvironment;
    }

    /**
     * Check if execution shall use API
     * @return true if use API else false
     * @throws Exception
     */
    public static boolean isUseAPI() throws Exception {
        String useAPI = System.getProperty("useAPI");
        try {
            if (useAPI.equalsIgnoreCase("true")) {
                Logger.logStep("    This execution shall use API");
                return true;
            } else {
                Logger.logStep("    This execution shall NOT use API");
                return false;
            }
        } catch (Exception ex) {
            Logger.logStep("    This execution shall NOT use API");
            return false;
        }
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
        return request;
    }

    /**
     * Base method to send Requests to Channel Service
     * @param request Request Specification with headers
     * @param requestType type of Request GET / PUT / POST / DELETE
     * @param url api url
     * @param useProxy true if using the qa proxy; false otherwise.
     * @return entire response object
     * @throws Exception
     */
    protected static Response sendRequest(RequestSpecification request, Method requestType, String url, boolean useProxy) throws Exception {
        Logger.logAction(String.format("Sending request type '%s' \nto service '%s'", requestType.toString(), url));
        // CHS API can be accessed only without Proxy, but Perfecto needs Proxy. Hence removing Proxy before the CHS API call, and setting Proxy once the call is made.
        Response response = null;
        RestAssured.useRelaxedHTTPSValidation();
        RestAssured.config().connectionConfig(ConnectionConfig.connectionConfig().closeIdleConnectionsAfterEachResponse());
        //if URL can only be reached via Proxy, i.e. useProxy=true, we set the ntlm authentication to the qa proxy
        if (useProxy) request = ProxyListener.setRequestAuth(request);

        // For Production, we log only if an error
        if (AutomationData.Environments.isProd()) {
            request.given().filter(new ErrorLoggingFilter());
        } else {
            request.given().filter(new RequestLoggingFilter()).filter(new ResponseLoggingFilter());
        }
        // Make the API call
        switch (requestType) {
            case GET:
                Logger.logComment("GET");
                response = request.get(url);
                break;
            case POST:
                Logger.logComment("POST");
                response = request.post(url);
                break;
            case DELETE:
                Logger.logComment("DELETE");
                response = request.delete(url);
                break;
            case PUT:
                Logger.logComment("PUT");
                response = request.put(url);
                break;
            default:
                Logger.logWarning(String.format("Error - Unable to recognize Method request type '%s'", requestType.toString()));
                break;
        }

        // Throw Exception if Response is null
        if (response == null) {
            throw new Exception(String.format("Error - Unable to recognize Method request type '%s'", requestType.toString()));
        }

        // Throw Exception if Response status code is 503 i.e unable to connect to server (maybe network is down or server is down)
        if (response.statusCode() == 503) {
            Logger.logWarning(String.format("Error - Unable to connect to server. Response status code 503 - '%s'", response.prettyPrint()));
            throw new Exception(String.format("Error - Unable to connect to server. Response status code 503 - '%s'", response.prettyPrint()));
        }
        return response;
    }

    /**
     * Check if timestamp is before specified number of hours
     * @param timestamp timestamp to compare E.g Instant format: 2020-02-25T14:10:13.313Z
     * @param hour number of hours
     * @return
     */
    protected static boolean isTimeStampBeforeHour(String timestamp, int hour) {
        ZonedDateTime hoursAgo = ZonedDateTime.now(ZoneId.of("Z")).plusHours(2).minus(Duration.ofHours(hour));
        return ZonedDateTime.parse(timestamp).isBefore(hoursAgo);
    }

    /**
     * Calculate expiry date in milliseconds
     * @param expireAfterDays expire after number of days
     * @return expiry date in milliseconds
     * @throws Exception
     */
    protected static long getExpiryDateAfterDays(int expireAfterDays) throws Exception {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_YEAR, expireAfterDays);
        return calendar.getTimeInMillis();
    }

    /**
     * Get epoch time in millisecond for the date time parsed
     * @param timeStamp time stamp to convert to epoch millisecond
     * @return epoch millisecond
     * @throws Exception
     */
    protected static long getEpochInMilliseconds(String timeStamp) throws Exception {
        ZonedDateTime time = ZonedDateTime.parse(timeStamp);
        Instant instant = time.toInstant();
        Logger.logComment("EPOCH: " + timeStamp);
        Logger.logComment("EPOCH: " + instant.toEpochMilli());
        return instant.toEpochMilli();
    }

    /**
     * Get the Fake Data object
     * @return faker object
     * @throws Exception
     */
    protected static Faker getFakeData() throws Exception {
        return new Faker();
    }
}

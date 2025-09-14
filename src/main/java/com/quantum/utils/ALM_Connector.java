//Created By on Date: Michael Bujokas on March 24, 2021 //Updated Aug 30 2022
package com.quantum.utils;

import com.qmetry.qaf.automation.core.ConfigurationManager;
import com.quantum.listeners.CustomITestListener;
import com.quantum.steps.AutomationData;
import com.quantum.steps.BaseTest;
import com.quantum.steps.Logger;
import io.restassured.RestAssured;
import io.restassured.http.Cookie;
import io.restassured.http.Cookies;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.ProxySpecification;
import io.restassured.specification.RequestSpecification;
import org.json.JSONArray;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.*;

import static io.restassured.RestAssured.given;

public class ALM_Connector extends TestManagementToolConnector {

    private static String username;
    private static String password;
    private static String project;
    private static String domain;
    private static String[] tags;
    private static String almBaseUrl = "https://almbmo.saas.microfocus.com/qcbin/";
    private static String authURL = almBaseUrl + "rest/oauth2/login";
    private static String qcSessionEndPoint = almBaseUrl + "rest/site-session";
    private static String qcLogoutEndPoint = almBaseUrl + "authentication-point/logout";
    private String midPoint;
    private static Cookie myQCSessionCookie, myLWSSOCookie, myXSRFTOKENCookie;
    private String almAutomationIDFieldName;
    private static String testSetId;

    private static ProxySpecification proxySpecification;

    /**
     * Contstructor for ALM_Connector class.
     *
     * @param username - ALM username
     * @param password - ALM password
     * @param domain   - ALM domain
     * @param project  - ALM project
     * @param testSetId - ALM id of test set
     * @param tags     - list of all scenario tags to be used in matching with test cases in ALM
     */
    public ALM_Connector(String username, String password, String domain, String project, String[] tags, String testSetId) {
        this.username = username;
        byte[] decodedBytes = Base64.getDecoder().decode(password);
        this.password = new String(decodedBytes);
        this.project = project;
        this.domain = domain;
        this.tags = tags;
        this.testSetId = testSetId;
        this.proxySpecification = new ProxySpecification(ConfigurationManager.getBundle().getString("almProxyHost"),
                Integer.parseInt(ConfigurationManager.getBundle().getString("almProxyPort")),"http")
                .withAuth(ConfigurationManager.getBundle().getString("almProxyDomain")+"\\"+this.username,
                        this.password);

        midPoint = "rest/domains/" + this.domain + "/projects/" + this.project;
        almAutomationIDFieldName = "test.user-01";
    }

    /**
     * if alm session active, return cookie; if not, login to alm with almConnected and then return cookie
     *
     * @param almConnected      - Request Specification object having alm connection string
     */
    public Cookie getLoggedInSessionCookie(RequestSpecification almConnected) throws Exception {
        if (myQCSessionCookie != null){
            return myQCSessionCookie;
        } else {
            almLogin(almConnected);
            return myQCSessionCookie;
        }
    }

    /**
     * Get Request Headers
     *
     * @return RequestSpecification headers
     */
    public RequestSpecification getHeaders() {
        RestAssured.useRelaxedHTTPSValidation();
        RequestSpecification requestHeader = given();
        requestHeader.header("cache-control", "no-cache");
        return requestHeader;
    }

    /**
     * Authenitcate to ALM QC and return response
     *
     * @param url of ALM authenticate main.
     * @return Response object
     */
    public Response sendAuthorization(String url) {

        String clientId = ConfigurationManager.getBundle().getString("alm.clientid");
        String secret = ConfigurationManager.getBundle().getString("alm.secret");

        String bodyLogin = "{\"clientId\": \"" + clientId + "\",\"secret\": \"" + secret + "\"}";
        Response response = given()
                .header("cache-control", "no-cache")
                .proxy(this.proxySpecification)
                .body(bodyLogin)
                .post(url);
        return response;
    }

    /**
     * Login to to ALM based on request header.
     *
     * @param reqHeader
     * @throws Exception
     */
    public void almLogin(RequestSpecification reqHeader) throws Exception {
        Response response = sendAuthorization(authURL);

        int statusCode = response.getStatusCode();
        Logger.logComment("Login Status Code: "+statusCode);

        Logger.logComment("Login Response Body: "+response.getBody().prettyPrint());

        if (statusCode == 200) {
            String cookieName = response.getCookie("LWSSO_COOKIE_KEY");
            String LWSSO_COOKIE_KEY = cookieName.substring(cookieName.indexOf("=") + 1);
            myLWSSOCookie = new Cookie.Builder("LWSSO_COOKIE_KEY", LWSSO_COOKIE_KEY)
                    .setSecured(true)
                    .setComment("session id cookie")
                    .build();
            Logger.logComment("LWSSO_COOKIE_KEY: "+LWSSO_COOKIE_KEY);

            response = given()
                    .header("cache-control", "no-cache")
                    .proxy(this.proxySpecification)
                    .cookie(myLWSSOCookie)
                    .post(qcSessionEndPoint);
            statusCode = response.getStatusCode();

            cookieName = response.getCookie("QCSession");

            String qcSessionCookie = cookieName.substring(cookieName.indexOf("=") + 1);
            myQCSessionCookie = new Cookie.Builder("QCSession", qcSessionCookie)
                    .setSecured(true)
                    .setComment("qcSessionCookie cookie")
                    .build();
            Logger.logComment("qcSessionCookie: "+qcSessionCookie);
            cookieName = response.getCookie("XSRF-TOKEN");

            String XSRFTOKENCookie = cookieName.substring(cookieName.indexOf("=") + 1);
            myXSRFTOKENCookie = new Cookie.Builder("XSRF-TOKEN", XSRFTOKENCookie)
                    .setSecured(true)
                    .setComment("XSRF-TOKEN cookie")
                    .build();
            Logger.logComment("XSRFTOKENCookie: "+XSRFTOKENCookie);
            Logger.logAction("Login to ALM was successful");
        } else {
            Logger.logWarning("Login to ALM failed");
            Logger.logComment(response.getBody().prettyPrint());
        }
    }

    /**
     * return Response object based on alm test set id and automation id field.
     *
     * @param testSetId
     * @param automationId
     * @return
     */
    public Response getTestSetID(String testSetId, String automationId) {
        String testCaseAPI = "test-instances?";

        HashMap<String, String> payload = new HashMap<String, String>();
        payload.put("query", "{cycle-id['" + testSetId + "'];" + almAutomationIDFieldName + "['" + automationId + "']}");
        payload.put("fields", "id,test-id,test-config-id,cycle-id");
        payload.put("page-size", "2000");

        String path = almBaseUrl + midPoint + "/" + testCaseAPI;

        Response response = given().proxy(this.proxySpecification).urlEncodingEnabled(false).headers(getHeaderList()).cookie(myQCSessionCookie).cookie(myLWSSOCookie).cookie(myXSRFTOKENCookie)
                .pathParam("alm_params", "query=%7Bcycle-id['" + testSetId + "'];test.user-01['" + automationId + "']%7D")
                .pathParam("fields", "fields=id,test-id,test-config-id,cycle-id")
                .pathParam("pages", "page-size=2000").get(path + "{alm_params}&{fields}&{pages}");

        return response;
    }

    /**
     * return test set ID in ALM (e.g. 12345)
     *
     * @return value of Test set id in ALM
     */
    public String getTestSetID() {
        return this.testSetId;
    }

    /**
     * Create a test run in ALM based on login response and status
     *
     * @param testSetIDResp - response from testSetID
     * @param status        - of test result
     * @return test instance id
     */
    public String createTestRun(Response testSetIDResp, String status, String perfectoReportURL, String tag) {

        if (testSetIDResp.getBody().asString().contains("\"TotalResults\": 0")) {
            Logger.logComment("Cannot create test run since automation ID was not found in test set.");
            return "0";
        }
        JSONObject jObj = null;
        try {
            jObj = new JSONObject(testSetIDResp.getBody().asString());
            HashMap<String, String> map = UpdateRuns(jObj, status, perfectoReportURL);
            return map.get("id");
        } catch (Exception e) {
            Logger.logWarning("ALM: update runs failed!! RETRYING...");
            Logger.logWarning(testSetIDResp.getBody().asString());
            CustomITestListener.almConnector = null;
            try {
                //try alm login again
                CustomITestListener.loginWithAlmCredentials();
            } catch (Exception ex){
                Logger.logWarning("ALM: login failed");
                return "0";
            }
            Response resp = CustomITestListener.almConnector.getTestSetID(CustomITestListener.almConnector.getTestSetID(), tag);
            jObj = new JSONObject(resp.getBody().asString());
            HashMap<String, String> map = UpdateRuns(jObj, status, perfectoReportURL);
            return map.get("id");
        }
    }

    /**
     * Create a status on test set instance page based no Hashmap results in test run id.
     *
     * @param mapTestRunID - hashmap of results in test run id response
     * @param status       - ALM status of test
     */
    public void createTestInstance(HashMap<String, String> mapTestRunID, String status) {

        SimpleDateFormat simpleDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String sDate = simpleDate.format(new Date()).toString();
        String currDate = sDate.substring(0, 10);
        String currtime = sDate.substring(11);

        String testInstanceParam = "<Entity Type=" + ((char) 34) + "test-instance" + ((char) 34) + "><Fields><Field Name="
                + ((char) 34) + "test-instance" + ((char) 34) + "><Value>1</Value></Field><Field Name=" + ((char) 34) + "id" + ((char) 34)
                + "><Value>" + mapTestRunID.get("id") + "</Value></Field><Field Name=" + ((char) 34) + "subtype-id" + ((char) 34)
                + "><Value>hp.qc.test-instance.MANUAL</Value></Field><Field Name=" + ((char) 34)
                + "test-config-id" + ((char) 34) + "><Value>" + mapTestRunID.get("test-config-id") + "</Value></Field><Field Name=" + ((char) 34)
                + "status" + ((char) 34) + "><Value>" + status + "</Value></Field><Field Name=" + ((char) 34) + "test-id" + ((char) 34)
                + "><Value>" + mapTestRunID.get("test-id") + "</Value></Field><Field Name=" + ((char) 34) + "cycle-id" + ((char) 34) + "><Value>" +
                mapTestRunID.get("cycle-id") + "</Value></Field><Field Name=" + ((char) 34) + "actual-tester" + ((char) 34) + "><Value>"
                + this.username + "</Value></Field>"
                + "<Field Name=" + ((char) 34) + "exec-date" + ((char) 34) + "><Value>" + currDate + "</Value></Field>"
                + "<Field Name=" + ((char) 34) + "exec-time" + ((char) 34) + "><Value>" + currtime + "</Value></Field>"
                + "</Fields></Entity>";

        String path = almBaseUrl + midPoint + "/test-instances/" + mapTestRunID.get("id");
        Response response = given().urlEncodingEnabled(false).proxy(this.proxySpecification).headers(getHeaderList()).cookie(myQCSessionCookie).cookie(myLWSSOCookie).cookie(myXSRFTOKENCookie).body(testInstanceParam).put(path);
        int statusCode = response.getStatusCode();

        if (statusCode == 200) {
            Logger.logComment("New test instance was created successfully in ALM");
        } else {
            Logger.logComment("ALM test instance was not created");
            Logger.logComment(String.valueOf(statusCode));
            Logger.logComment(response.getBody().prettyPrint());
        }
    }

    /**
     * return headers list for ALM required headers
     *
     * @return new list of Headers.
     */
    public Headers getHeaderList() {
        Header h1 = new Header("Accept", "application/json");
        Header h2 = new Header("Content-Type", "application/xml");
        Header h3 = new Header("cache-control", "no-cache");
        Header h4 = new Header("X-XSRF-TOKEN", myXSRFTOKENCookie.getValue());
        List<Header> hlist = new ArrayList<Header>();
        hlist.add(h1);
        hlist.add(h2);
        hlist.add(h3);
        hlist.add(h4);
        return new Headers(hlist);
    }

    /**
     * set Paramaters of test run and apply to a new tes run. return a Hashmap based on test run id response.
     *
     * @param input  - JSON object containing response parameters of test set id
     * @param status - status of test
     * @return -hashmap of parameters returned in ALm Test run response
     */
    public HashMap<String, String> UpdateRuns(JSONObject input, String status, String perfectoReportURL) {
        String run_name = "automation run"; //TODO:add date time stamp
        JSONArray entities = input.getJSONArray("entities");
        JSONObject jsonTestInstance;
        JSONArray vals;
//        String[] resArray = new String[4];
        String run_post, nameobj, valuesobj;
        HashMap<String, String> map = new HashMap<>();
        HashMap<String, String> testInstanceMap = new HashMap<>();
        String path = almBaseUrl + midPoint + "/" + "runs";

        for (int j = 0; j < entities.length(); j++) {
            jsonTestInstance = ((JSONObject) entities.get(j));
            vals = (JSONArray) jsonTestInstance.get("Fields");

            JSONObject fields, valsArr, jsonTestInstance2, idarr;
            JSONArray entities2;
            Logger.logComment(String.format("There are %s instances of this tag",vals.length()));
            for (int i = 0; i < vals.length(); i++) {
                fields = (JSONObject) vals.get(i); //get fields array first instance
                nameobj = fields.get("Name").toString();
                valuesobj = ((JSONObject)((JSONArray) fields.get("values")).get(0)).get("value").toString();
                testInstanceMap.put(nameobj,valuesobj);
            }

            map.put("id", testInstanceMap.get("id"));
            map.put("test-config-id", testInstanceMap.get("test-config-id"));
            map.put("test-id", testInstanceMap.get("test-id"));
            map.put("cycle-id", testInstanceMap.get("cycle-id"));
            //added system param reportium-job-name which will be used in ALM Run field: OSBuild: reportium-job-name+"-"+reportium-job-number. E.g. cdb.web.alm-12
            //if not supplied in params will default to reportium job number only
            int buildId = System.getProperty("reportium-job-number") == null ? 0 : Integer.parseInt(System.getProperty("reportium-job-number"));
            String buildInfo = System.getProperty("reportium-job-name") == null ? "" : System.getProperty("reportium-job-name");
            buildInfo = buildInfo == "" ?   AutomationData.reportCustomFieldValue :  buildInfo + "-" + buildId;
            run_post = "<Entity Type=" + ((char) 34) + "run" + ((char) 34) + "><Fields>"
                    + "<Field Name=" + ((char) 34) + "name" + ((char) 34) + "><Value>" + run_name + "</Value></Field>"
                    + "<Field Name=" + ((char) 34) + "owner" + ((char) 34) + "><Value>" + this.username + "</Value></Field>"
                    + "<Field Name=" + ((char) 34) + "test-instance" + ((char) 34) + "><Value>1</Value></Field>"
                    + "<Field Name=" + ((char) 34) + "testcycl-id" + ((char) 34) + "><Value>" + map.get("id") + "</Value></Field>"
                    + "<Field Name=" + ((char) 34) + "cycle-id" + ((char) 34) + "><Value>" + map.get("cycle-id") + "</Value></Field>"
                    + "<Field Name=" + ((char) 34) + "status" + ((char) 34) + "><Value>" + status + "</Value></Field>"
                    + "<Field Name=" + ((char) 34) + "test-id" + ((char) 34) + "><Value>" + map.get("test-id") + "</Value></Field>"
                    + "<Field Name=" + ((char) 34) + "subtype-id" + ((char) 34) + "><Value>hp.qc.run.MANUAL</Value></Field>"
                    + "<Field Name=" + ((char) 34) + "os-build" + ((char) 34) + ">" + "<Value>" + buildInfo + "</Value></Field>"
                    + "<Field Name=" + ((char) 34) + "comments" + ((char) 34) + ">" + "<Value>" + perfectoReportURL + "</Value></Field>"
                    + "</Fields></Entity>";
            Cookies cookies1 = new Cookies(myXSRFTOKENCookie,myQCSessionCookie,myLWSSOCookie);
            Response response = given().urlEncodingEnabled(false).proxy(this.proxySpecification).headers(getHeaderList()).cookies(cookies1).body(run_post).post(path);
            Logger.logComment("UPDATE RUNS- response cookies and body: "+response.cookies()+" : "+response.getBody().prettyPrint());
            int statusCode = response.getStatusCode();
            if (statusCode == 201) Logger.logComment("New test run was created successfully in ALM");
            else Logger.logWarning("ALM test run was not created");
            //****There is a known issue with qc ALM API such that an additional test
            // run is created when a test instance is created. We will delete it.****
            createTestInstance(map, status);
            //GET RUN ID
            JSONObject jObj = new JSONObject(response.getBody().asString());
            if (jObj.getJSONArray("Fields") == null) {
                continue;
            } else {
                Logger.logComment("New test run was created successfully in ALM");

                //GET RUN ID of test instance created.
                JSONArray fieldsRuns = jObj.getJSONArray("Fields");
                JSONObject runsObject = null;
                String runId = null;
                String runName = null;
                for (int p = 0; p< fieldsRuns.length(); p++) {
                    runsObject = ((JSONObject) fieldsRuns.get(p));
                    String runsParamName = runsObject.get("Name").toString();
                    if (runsParamName.equals("id")){
                        JSONArray runsArray = (JSONArray) runsObject.get("values");
                        JSONObject runsValues = (JSONObject) runsArray.get(0);
                        runId = runsValues.get("value").toString();
                        break;
                    }
                }



                //get hypothetical extra run created (i.e. +1, should only happen if test instance has never had a run)
                int dupRunId = Integer.parseInt(runId) + 1;
                //Query the runs in ALM with this run ID.
                Response responseExtraRunId = given().urlEncodingEnabled(false).proxy(this.proxySpecification).headers(getHeaderList()).cookie(myQCSessionCookie).cookie(myLWSSOCookie).cookie(myXSRFTOKENCookie).get(almBaseUrl + midPoint + "/" + "runs/" + dupRunId);
                statusCode = responseExtraRunId.getStatusCode();
                Logger.logComment(String.format("statusCode for get duplicate run ID is : %s", statusCode));
                if (statusCode != 200) continue;

                jObj = new JSONObject(responseExtraRunId.getBody().asString());
                fieldsRuns = jObj.getJSONArray("Fields");
                for (int k = 0; k< fieldsRuns.length(); k++) {
                    runsObject = ((JSONObject) fieldsRuns.get(k));
                    String runsParamName = runsObject.get("Name").toString();
                    if (runsParamName.equals("name")){
                        JSONArray runsArray = (JSONArray) runsObject.get("values");
                        JSONObject runsValues = (JSONObject) runsArray.get(0);
                        runName = runsValues.get("value").toString();
                        break;
                    }
                }

                //if run name contains "Fast" we delete the duplicate.
                if (runName.contains("Fast")) {
                    Logger.logComment(String.format("Deleting test run id duplicate: %s", dupRunId));
                    deleteTestRun(dupRunId);
                }
            }
        }
        return map;
    }

    /**
     * Deletes Test run.
     *
     * @param id test run id
     */
    public void deleteTestRun(int id) {
        try {
            //TODO: change logic to add a 'finder' on test run id coming from actual test execution instead of largest one.
            String path = almBaseUrl + midPoint + "/" + "runs/" + id;
            Response response = given().urlEncodingEnabled(false).proxy(this.proxySpecification).headers(getHeaderList()).cookie(myQCSessionCookie).cookie(myLWSSOCookie).cookie(myXSRFTOKENCookie).delete(path);
            int statusCode = response.getStatusCode();
            if (statusCode != 200) {
                Logger.logComment(String.format("ALM Test Run id %s not found on deletion", id));
            }
        } catch (Exception e) {
            Logger.logWarning(String.format("Run ID %s was not found and therefore duplicate was not deleted", id));
        }
    }

    /**
     * Logout from ALM session.
     */
    public void logout() {
        Response resp = given().urlEncodingEnabled(false).proxy(this.proxySpecification).headers(getHeaderList()).cookie(myQCSessionCookie).cookie(myLWSSOCookie).cookie(myXSRFTOKENCookie).get(qcLogoutEndPoint);
        Logger.logComment("ALM Logout code: " + resp.getStatusCode());
    }

    /**
     * Main method how to use ALM Connector and updater.
     *
     * @param args
     * @throws Exception
     */
    public static void main(String[] args) throws Exception {
        String[] tags = {"MAO0003", "abc123"};
        ALM_Connector alm_connector = new ALM_Connector("", "", "OLB", "BDB_North", tags, null);
        RequestSpecification requestHeader = alm_connector.getHeaders();
        alm_connector.almLogin(requestHeader);
        for (int i = 0; i < tags.length; i++) {
            Response resp = alm_connector.getTestSetID("0", tags[i]);
            String testRunId = alm_connector.createTestRun(resp, "Not Completed", "None", tags[i]);
        }
        alm_connector.logout();

    }

    /**
     * Returns a list of initialized ALM values.
     *
     * @return list of alm variables: userid,password,domain,project,testSetId
     */
    public static String[] intializeAlmValues() throws Exception {
        String[] almValues = BaseTest.getALMSystemProperties();

        String userid = almValues[0];
        String password = almValues[1];
        String domain = almValues[2];
        String project = almValues[3];
        String testSetId = almValues[4];

        if (userid == null || userid == "" || password == null || password == ""
                || domain == null || domain == "" || project == null || project == "" || testSetId == null || testSetId == "") {
            Logger.logWarning("Please make sure ALM fields is of format: almuserid/almpass/Domain/Project/testsetid");
            return null;
        }
        return almValues;
    }

    /**
     * Update results in alm per test case tag
     * @param tag: tag of test scenario/alm param "automationID"
     * @param status test case status (E.g. Passed, Not Completed, Failed)
     * @param: perfecto test case URL
     * @throws Exception
     */
    public static void updateResultsInTestCase(String tag, String status, String perfectoURL) throws Exception {
        if (BaseTest.isALMIntegrated()) {
            try {
                String[] tags = new String[1]; //create a String array
                tags[0]= tag; //set first tag to given tag parameter ; other tags will be iterated from CustomiTestListner.onTestSuccess or onTestFailure
                CustomITestListener.updateALMWithResults(CustomITestListener.almConnector, tags, status, perfectoURL);
            } catch (Exception e){
                e.printStackTrace();
                Logger.logWarning(String.format("Update test case with tag %s , perfecto url: %s failed", tag, perfectoURL));
            }
        }
    }
}
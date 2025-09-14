package com.quantum.steps.api.bos.appProperties.mobileConfig;

import com.qmetry.qaf.automation.core.ConfigurationManager;
import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.listeners.ProxyListener;
import com.quantum.steps.AutomationData;
import com.quantum.steps.BaseTest;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.utils.ReadBitBucketRawFile;
import cucumber.api.java.en.When;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.apache.commons.io.IOUtils;
import org.testng.Assert;

import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class BOS_GetAppConfig extends BOS_Base {

    /*
     **************************************** Individual API calls ****************************************
     * private methods that are responsible to Send the Request and Get Response. No Assertions. All assertions or verification to be done via Step methods below
     */

    private static final String bitBucketURL = ConfigurationManager.getBundle().getString("bitBucket.server");
    private static final String repoName = ConfigurationManager.getBundle().getString("mobile.property.repoName");
    private static final String propertyFileName = ConfigurationManager.getBundle().getString("mobile.property.FileName");

    /**
     * BOS API to get app config
     *
     * @return response
     * @throws Exception
     */
    private static Response getAppConfig(String jSessionId) throws Exception {
        String cookieValue = "testcookie; JSESSIONID=" + jSessionId + "; rxVisitor=1615322154029KNGK5K1UHHLE4JBJORMO6NVM87J4AG6L; " +
                "AMCVS_121534B8527830F30A490D44@AdobeOrg=1; s_ecid=MCMID|07431934994896977623269261120527008977; " +
                "rG7jw9Ckf4=AAsyhZR8AQAAv_6c7NZz58FTWvzuD_PhH20VOun_jmMIw9mv51aYAJEwIPsh|1|0|c1d97a82d5d610b952bea2b844bf65343c3f51b9; " +
                "s_cc=true; AAMC_bmofinancial_0=REGION|7; cookieCheck=yes; check=true; fsr.s={\"v2\":-2,\"v1\":1}; " +
                "s_fid=1DBFB6C56F742587-386FA3828D33969F; RT=\"z=1&dm=bmo.com&si=d9c7e0a6-a047-4ae8-ac6a-49b868eb0d4e&ss=kuwybr9s&sl=0&tt=0\"; " +
                "WASReqURL=/jsp/Welcome.jsp; OlbServletPath=/OLB; CardInPilot=true; s_vi=[CS]v1|30B833C37BF8AEE3-400017201C95D207[CE]; " +
                "InPrint=; LSESSIONID=eyJpIjoicnR6OFB5dGt1WG1TTDFhVnIwK0FJQT09IiwiZSI6IlZGWEc2K2xwczdJSGhXUFRJMEQyMFBoZ3BTV3JBMTB0ZDJqUTd6SVFtM1NIXC84Mm" +
                "o0SWNxZGlFandWVlpBN0NXd01wVm1tZUZKem10ZlN0V0tSMlI0bU9ldjFsZmM1MUdMV2JabUUwcmVYditoc1wvVDBNT2NLRVJcLzlET0pkVk5jVTNUN3JIUDhSSTdnNWVoSGJFS" +
                "ER1UT09In0=.849b4c9cdd6cb994.NDg2ZjcxNjM3YzU5YjI0MzA4OGVmNTE0NTY1YjIwNjYzZDQ4YTYxM2NkZDRlZDlkNjgxM2E0YzUwZTI1OGQ2Zg==; " +
                "___so60911=eyJsc2giOjMyNTUzMjA2NTksInJlZmVycmVyIjoiaHR0cHM6Ly93d3cub2xiLXFhMS5kZXYuYm1vLmNvbS9vbmxpbmViYW5raW5nL09MQj9pZD0tMTkxMDc3NzE5" +
                "OTA5MDU1ODYwNiIsInNkIjpudWxsLCJzZGMiOm51bGwsImUiOnsibiI6NSwiYSI6W3siciI6IntcInRpbWVzdGFtcFwiOlwiMjAyMS0xMC0yMSAxNTo1MzoyNVwiLFwidjdcIjp" +
                "7XCJzXCI6XCJcIn0sXCJ2NGFcIjp7XCJyXCI6XCIwXCJ9LFwidjRcIjp7XCJqXCI6XCJcIn0sXCJ2NGJcIjp7XCJmXCI6XCIwXCJ9LFwia2lcIjpcIjFcIixcInY2XCI6e1wia1" +
                "wiOlwiXCIsXCJ1XCI6XCJcIn19IiwicyI6Ijk2NmRiNmRhYzdlNmViYWE1ZjM3MWU2MTdlZDM1YzY0ZTljOWU2YzkxMjNlZDJiYjAzZWQwZWQyYTgzNWY4YmQifV0sInJpZCI6M" +
                "C4wNDkyOTY3Njc1NDM2MDM3OX0sImNpc2lnIjoyNzk3MzM3MTUwfQ==; uP2PrpId=CAwCeBqV; browserSessionId=1634915656658_8772a55bb098; " +
                "mbox=PC#94fc987595b1419fbf45f71cfb05094b.34_0#1698160457|session#70fc9f571d564570a51067ee65342721#1634917516; lme_session=1634915657180; " +
                "SignedIn=yes; SetDomainToBMO=www.olb-qa4.dev.bmo.com:443/onlinebanking; fsr.a=1634915831441; dar=37f4e22d526f6c07fe725b65cf5e082b7bdd1237; " +
                "aam_seg=seg=4864627; aam_lme=seg=4864627; _abck=6501981859E898BED63F3AC18AECAB7A~0~YAAQDA/QF8bXJ6Z8AQAAI8KZqAahA99qHfwT88pFuPuMJD3PjZOp" +
                "vKL2ZkW0Bv9kslB8L+bTZiuzpdVoNsYkoTH2xM1WzOyzZ4bOj6oXlHEzY4XfKNXGZ1GmxqbhEeaViIOIFS5CalYIRT+cLpopV8BT0iRIyJsiIpkLtzJEh++STx0uxLnagk8qCYT" +
                "0CWk+p8LrkDezZWa1qlWrA7gp2ILWPV/3mZfzXvkRaqODScaMaMpyddSYmt438/pRmIRH4PpGnPmElJjJhxAZwhQm9VF9MlRgxIKmHy2NYMMMvkAADaqZGgWqEvuZJpl4P4rU8j" +
                "3NY3lMD7WmQy4SThN70zfqgOqWHOJu+E3R5tHPJwn8vDjc3PN9onxY3A==~-1~-1~-1; aam_q=seg=4864627; s_vmonthnum=1666116177514&vn=18; " +
                "aam_sc=aamsc=9013178|8978581|8468643|15923649|10341646|5622638|22776972|22798212|22909906; dtSa=-; " +
                "PMData=PMV6H2/zF1GzE/rqcheKddrjiEuU7IKh+36uTKrDppNyzl3BaPgUXa/wMLPh4RGElSC3X8" +
                "xbJfOZPnbmeLPlW/c0lNZA==; s_nr=1634923582096-Repeat; AMCV_121534B8527830F30A490D44@AdobeOrg=1506436237|MCIDTS|18923|MCMID|07431" +
                "934994896977623269261120527008977|MCAAMLH-1635530293|7|MCAAMB-1635530293|RKhpRz8krg2tLO6pguXWp5olkAcUniQYPHaMWWgdJ3xzPWQmdj0y|M" +
                "COPTOUT-1634932693s|NONE|MCAID|NONE|MCSYNCSOP|411-18926|vVersion|4.5.2; mSiteID_AK=bcc; AKA_A2=A; " +
                "dtCookie==3=srv=2=sn=FE2B51FDBFDFFEA213AC1E3D381A03F1=app:207a242d750463b9=1=app:cb18da5b66353d3a=1=app:963f7678a1da7b14=1=ol=0" +
                "=perc=100000=mul=1; medbsiteId=bcc; s_nr=1634925677516-Repeat; s_vmonthnum=1666116177514&vn=19; s_cc=true; " +
                "s_ppvl=BMO%3AOLB%3APERS%3AP%26T%3AeTransfers%3ASendeTransfer%3AStep3Confirm,100,106,969,1184,969,1920,1080,1,P; " +
                "s_ppv=app%3Apers%3Asign-in%3Asign%20in,100,100,969,1184,969,1920,1080,1,P; " +
                "s_ppvl=BMO%3AOLB%3APERS%3AP%26T%3AeTransfers%3ASendeTransfer%3AStep3Confirm,100,106,969,1184,969,1920,1080,1,P; " +
                "s_ppv=bmo%3Acdb%3Aetransfer%3Asession%20keep%20alive%20modal,100,100,969,1184,969,1920,1080,1,P; dtLatC=9; " +
                "s_dfa=bmofinancialgroupcanadabankingprod; rxvt=1634930771653|1634927475056; dtPC=2$528966986_215h-vNHLMLMEMWRFQHLUKRHEKNTCWMLKFBNRF-0";

        Response response;
        RequestSpecification request = getRequestHeader();
        request.header("cookie", cookieValue);

        //String tokenUrl = System.getProperty("url") + "/BMOMobile/api/az/v1/token";
        //Logger.logComment(tokenUrl);
        //response = sendRequest(request, Method.POST, tokenUrl);

        //String authorizatonValue = "Bearer " + response.jsonPath().getString("access_token");

        //TODO: Until we figure out a way to get the access token for getAppConfig, pass it every 60 mins from the CI plan. Only provide the string after 'Bearer'
        String bearerToken = System.getProperty("bearerToken");
        request.header("Authorization", String.format("Bearer %s", bearerToken));

        // URL to authenticate
        String getAppConfigUrl = AutomationData.Environments.getMobileWebEnvironment() + "BMOMobile/api/adapters/bmoConfigAdapter/getAppConfig";
        Logger.logComment(getAppConfigUrl);

        // Verify Credential Request
        response = sendRequest(request, Method.POST, getAppConfigUrl);

        int statusCode = response.getStatusCode();
        Logger.logComment("Status Code: " + statusCode);
        if (statusCode == 200) {
            Logger.logComment("getAppConfig - Responded");
        } else {
            Logger.logWarning(String.format("Unable to getAppConfig - %s", statusCode));
            Assert.fail(String.format("getAppConfig failed and responded with status code %d", statusCode));
        }

        Set<Map.Entry<Object, Object>> appConfigMap = getExpectedGetAppConfigSet();
        // For object size from response, add all properties + urls and subtract 2 for [properties] and [urls] empty tags
        Logger.logComment("Size From Response: " + (response.jsonPath().getInt("size()") + response.jsonPath().getInt("urls.size()") - 2));
        Logger.logComment("Size From app.properties: " + appConfigMap.size());

        int appConfigPropertiesCount = appConfigMap.size();
        int responseAppConfigPropertiesCount = (response.jsonPath().getInt("size()") + response.jsonPath().getInt("urls.size()") - 2);

        LinkedHashMap<Object, Object> notMatchingConfig = new LinkedHashMap<>();
        int countMismatch = 1;
        for (Map.Entry<Object, Object> property : appConfigMap) {
            try {
                String propertyValueExpected;
                String propertyValueActual;
                //TODO: This hack to skip 2 key's is ONLY for R39 Nov 2021 release. Kula to clean up app.properties in next release
                if (property.getKey().equals("URL_MOB_HELP_SEND_MONEY_EN") || property.getKey().equals("URL_MOB_HELP_SEND_MONEY_FR")) {
                    continue;
                }
                if (property.getKey().toString().startsWith("URL")) {
                    propertyValueExpected = property.getValue().toString();
                    propertyValueActual = response.jsonPath().getString("urls." + property.getKey().toString());
                } else {
                    propertyValueExpected = property.getValue().toString();
                    propertyValueActual = response.jsonPath().getString(property.getKey().toString());

                }
                if (!(propertyValueExpected.equals(propertyValueActual))) {
                    Logger.logComment(String.format("%d. From Property: %s | From Response: %s", countMismatch, property, propertyValueActual));
                    notMatchingConfig.put(String.format("%d. Expected: %s", countMismatch, property), String.format(" | Actual: %s=%s", property.getKey(), propertyValueActual));
                    countMismatch++;
                }
            } catch (Exception ex) {
                Logger.logComment("Ignoring [PROPERTIES] and [URLS] tag");
            }
        }

        if (!notMatchingConfig.isEmpty()) {
            BaseTest.sendPerfectoCommandToPublishOnReport(String.format("App Configs do NOT match: %s", notMatchingConfig));
        }
        boolean isConfigOk = (notMatchingConfig.isEmpty() && (appConfigPropertiesCount == responseAppConfigPropertiesCount));
        Assert.assertTrue(isConfigOk, String.format("app.properties count %d & getAppConfig count %d\nConfigs do NOT match: %s", appConfigPropertiesCount, responseAppConfigPropertiesCount, notMatchingConfig));

        return response;
    }

    /**
     * Load the app.properties file and get the Set of all properties key / value to compare later with response of getAppConfig
     *
     * @return Set of all properties key / value to compare later with response of getAppConfig
     */
    private static Set<Map.Entry<Object, Object>> getExpectedGetAppConfigSet() throws Exception {
        String bitBucketDownloadUrl = getBitBucketURL(bitBucketURL, repoName, propertyFileName);
        //String path = String.format("%s/src/main/java/com/quantum/steps/api/bos/appProperties/mobileConfig/app.properties", Path.of("").toAbsolutePath());
        String fileContent = ReadBitBucketRawFile.getFileContentFromRepository(bitBucketDownloadUrl, ProxyListener.proxyUserProd, ProxyListener.proxyPasswordProd);
        Properties prop = new Properties();
        //new FileInputStream(path)
        try (InputStream input = IOUtils.toInputStream(fileContent, Charset.defaultCharset())) {
            // load a properties file
            prop.load(input);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return prop.entrySet();
    }

    /**
     * Step: Get App Config
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("BOS - App Config : Get App Config - Example")
    public static void bosGetAppConfig() throws Exception {
        Logger.logStep("BOS - App Config : Get App Config - Example");
        getAppConfig(BaseTest.globalJSessionID.get());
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
        String envPath = "Environments/";
        String env = AutomationData.Environments.getMWebEnv();
        env = env.replace("green", "").replace("blue", "");
        if (AutomationData.Environments.isProd()) {
            return envPath + "production";
        }
        return envPath + AutomationData.Environments.environmentToAppPropertiesMap.getOrDefault(env, env);
    }
}

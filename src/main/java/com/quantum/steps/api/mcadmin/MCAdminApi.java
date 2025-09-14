package com.quantum.steps.api.mcadmin;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.API_Base;
import cucumber.api.java.en.When;
import io.restassured.RestAssured;
import io.restassured.http.Cookies;
import io.restassured.http.Method;
import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static io.restassured.RestAssured.given;

public class MCAdminApi extends API_Base {
    public static String baseURL;
    private static final String MCUsername = "ICqaadm";
    private static final String MCPassword = "123456";
    public static ThreadLocal<String> temporaryPassword = new ThreadLocal<String>();
    private static ThreadLocal<Cookies> cookies = new ThreadLocal<Cookies>();
    private static ThreadLocal<String> secToken = new ThreadLocal<String>();
    private static ThreadLocal<String> strutsToken = new ThreadLocal<String>();
    private static final String signInResource = "MCmain/signIn";
    private static final String lockoutInitResource = "OLB/LockoutInit";
    private static final String searchCardResource = "OLB/Lockout";

    /**
     * Sign in to MCAdmin
     *
     * @throws Exception
     */
    public static void signIn() throws Exception {
        getBaseURL();
        RestAssured.useRelaxedHTTPSValidation();
        String url = baseURL + signInResource;
        Map formData = new HashMap();
        formData.put("user_id", MCUsername);
        formData.put("pwd", MCPassword);
        formData.put("page", "1");
        formData.put("x", "41");
        formData.put("y", "7");
        formData.put("jssupport", true);
        RequestSpecification request = getHeader();
        request.formParams(formData);
        Logger.logComment("Sign In Request MCAdmin " + url);
        Response response = sendRequest(request, Method.POST, url, true);
        String redirectURL = response.then().extract().header("Location");
        cookies.set(response.detailedCookies());
        request.cookies(cookies.get());
        response = sendRequest(request, Method.GET, redirectURL, true);
        Assert.assertTrue(response.getStatusCode() == 200, "Response : " + response.statusCode());
        Assert.assertEquals(response.htmlPath().getString("html.body.span"), "Welcome to MasterCard Adminstration Application");
    }

    /**
     * Select Lockout and capture apache and secToken
     *
     * @throws Exception
     */
    public static void lockOutInit() throws Exception {
        RestAssured.useRelaxedHTTPSValidation();
        String url = baseURL + lockoutInitResource;
        Logger.logComment("Search User MCAdmin " + url);
        RequestSpecification request = getHeader();
        request.queryParam("mode", "searchForm");
        request.cookies(cookies.get());
        Response response = sendRequest(request, Method.GET, url, true);
        Assert.assertTrue(response.getStatusCode() == 200, "Response : " + response.statusCode());
        Assert.assertEquals(response.htmlPath().getString("html.body.p"), "Search Lockout List / Reset MC Password");
        XmlPath html = response.body().htmlPath();
        try {
            secToken.set(html.get("**.find {it.@name=='secToken'}.@value"));
            strutsToken.set(html.get("**.find {it.@name=='org.apache.struts.taglib.html.TOKEN'}.@value"));
            Logger.logComment("Sec Token captured " + secToken.get());
            Logger.logComment("Apache Token captured " + strutsToken.get());
        } catch (Exception e) {
            throw new Exception("MC Admin service is not working");
        }
    }

    /**
     * Search for cardNumber
     *
     * @throws Exception
     */
    public static void searchCard() throws Exception {
        String cardNumber = AutomationData.getCardNumber();
        Logger.logComment("Search for the card " + cardNumber);
        RestAssured.useRelaxedHTTPSValidation();
        String url = baseURL + searchCardResource;
        RequestSpecification request = getHeader();
        request.queryParam("mode", "search");
        request.cookies(cookies.get());
        Map formData = new HashMap();
        formData.put("org.apache.struts.taglib.html.TOKEN", strutsToken.get());
        formData.put("mode", "search");
        formData.put("page", "1");
        formData.put("x", "41");
        formData.put("y", "7");
        formData.put("secToken", secToken.get());
        formData.put("cardNumber", cardNumber);
        request.formParams(formData);
        Response response = sendRequest(request, Method.POST, url, true);
        Assert.assertTrue(response.getStatusCode() == 200, "Response : " + response.statusCode());
        XmlPath html = response.body().htmlPath();
        Assert.assertTrue(html.get("**.find {it.@class=='formHeader'}").toString().contains(cardNumber), "Unexpected response");
    }

    /**
     * Lock the card
     *
     * @throws Exception
     */
    public static void lockCard() throws Exception {
        String cardNumber = AutomationData.getCardNumber();
        Logger.logComment("Locking the card " + cardNumber);
        String url = baseURL + searchCardResource;
        RestAssured.useRelaxedHTTPSValidation();
        RequestSpecification request = getHeader();
        request.queryParam("mode", "confirm");
        request.cookies(cookies.get());
        Map formData = new HashMap();
        formData.put("org.apache.struts.taglib.html.TOKEN", strutsToken.get());
        formData.put("mode", "search");
        formData.put("page", "1");
        formData.put("action", "lock");
        formData.put("lockSys", "MC_OLB");
        formData.put("secToken", secToken.get());
        formData.put("cardNumber", cardNumber);
        request.formParams(formData);
        sendRequest(request, Method.POST, url, true);
    }

    /**
     * Confirm card lock
     *
     * @throws Exception
     */
    public static void lockCardConfirm() throws Exception {
        String cardNumber = AutomationData.getCardNumber();
        Logger.logComment("Confirm card lock " + cardNumber);
        String url = baseURL + searchCardResource;
        RestAssured.useRelaxedHTTPSValidation();
        RequestSpecification request = getHeader();
        request.queryParam("mode", "lock");
        request.cookies(cookies.get());
        Map formData = new HashMap();
        formData.put("org.apache.struts.taglib.html.TOKEN", strutsToken.get());
        formData.put("page", "2");
        formData.put("action", "lock");
        formData.put("lockSys", "MC_OLB");
        formData.put("secToken", secToken.get());
        formData.put("cardNumber", cardNumber);
        formData.put("x", 58);
        formData.put("y", 4);
        request.formParams(formData);
        sendRequest(request, Method.POST, url, true);
    }

    /**
     * UnLock the card
     *
     * @throws Exception
     */
    public static void unlockCard() throws Exception {
        String cardNumber = AutomationData.getCardNumber();
        Logger.logComment("Unlocking the card " + cardNumber);
        String url = baseURL + searchCardResource;
        RestAssured.useRelaxedHTTPSValidation();
        RequestSpecification request = getHeader();
        request.queryParam("mode", "confirm");
        request.cookies(cookies.get());
        Map formData = new HashMap();
        formData.put("org.apache.struts.taglib.html.TOKEN", strutsToken.get());
        formData.put("page", "1");
        formData.put("action", "unlock");
        formData.put("secToken", secToken.get());
        formData.put("cardNumber", cardNumber);
        request.formParams(formData);
        sendRequest(request, Method.POST, url, true);
    }

    /**
     * Confirm card unlock
     *
     * @throws Exception
     */
    public static void unlockCardConfirm() throws Exception {
        String cardNumber = AutomationData.getCardNumber();
        Logger.logComment("Confirm Unlocking the card " + cardNumber);
        String url = baseURL + searchCardResource;
        RestAssured.useRelaxedHTTPSValidation();
        RequestSpecification request = getHeader();
        request.queryParam("mode", "unlock");
        request.cookies(cookies.get());
        Map formData = new HashMap();
        formData.put("org.apache.struts.taglib.html.TOKEN", strutsToken.get());
        formData.put("page", "2");
        formData.put("action", "unlock");
        formData.put("secToken", secToken.get());
        formData.put("cardNumber", cardNumber);
        formData.put("x", 58);
        formData.put("y", 4);
        request.formParams(formData);
        Response response = sendRequest(request, Method.POST, url, true);
        String resBody = response.asString();
        temporaryPassword.set(resBody.split("temporary password is ")[1].substring(0, 8));
        Logger.logComment(String.format("Temporary Password generated for %s is %s", cardNumber, temporaryPassword.get()));
        Assert.assertTrue(temporaryPassword.get().matches("[0-9]+"), "Invalid Temporary password");
        AutomationData.userDetails.get().replace(AutomationData.Key.password, temporaryPassword.get());
    }

    /**
     * Method to generate temp pass for MC
     *
     * @throws Exception
     */
    public static void generateTemporaryPasswordMasterCard() throws Exception {
        signIn();
        lockOutInit();
        searchCard();
        lockCard();
        lockCardConfirm();
        unlockCard();
        unlockCardConfirm();
    }

    private static RequestSpecification getHeader() {
        RequestSpecification request = given();
        request.header("Content-Type", "application/x-www-form-urlencoded");
        request.header("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/webp,image/apng,*/*;q=0.8,application/signed-exchange;v=b3;q=0.9");
        request.header("Accept-Encoding", "gzip, deflate, br");
        request.header("Connection", "keep-alive");
        request.header("Cache-Control", "max-age-0");
        request.header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/90.0.4430.93 Safari/537.36");
        request.header("Cookie", "NotSignedIn=yes; CookieScout=1619638661667; s_vi=[CS]v1|30442465E2D4E277-600018C4427DA2F6[CE]; s_ecid=MCMID%7C68756669724445006767023260342088501452; " +
                "s_fid=07B9A63D3D06E912-301AC3F1DC7C98F3; isExistingCustomer=yes; referrer=undefined; PMData=PMV6GcWmxW0rYM4X34HfWE6GpSRSlZQwGb%2FbOLA%2Bp8kpMY0OaskKR3C8zaW2SvvxN7CMZPDY3TvoYiJBYzyNWtPCGUJg%3D%3D; dar=776c978abf022d0e502c77971a1165690449d98f; " +
                "cookieCheck=yes; AMCVS_121534B8527830F30A490D44%40AdobeOrg=1; s_cc=true; bdbbossiteId=SCC; rG7jw9Ckf4=AEonuBh5AQAABwUKQqAC4bIZGpORM1t-1QrerAoZHmi5WFfk1qE98nyef46X|1|0|1a6b5882e9c613857502aedbc7bfddb08db79ff7; s_sq=%5B%5BB%5D%5D; " +
                "_abck=8589534C8234D93F2833647F32DF3FFF~0~YAAQ3Sv2SIcY8v54AQAAVCAgGQXPfdVwS0buElQwnAU8nPCitogAC1s3aMihRJyPNiqSOpTGBDfhx0yQ0DjegSJFrk+BNY25mP7FYgayj1dWq578MtBnPacPABD9tP+6NTKfqT0ZkWIkY1NsBhV0d5vfD/4N8ZGe/HvL8HnPdRJ9DcogsWLh7uaGVg5Ug6gpBf6lza5jh2R" +
                "p2IkUw0JaxPmwYnveKI/kyCvd68GV2ALh0sTrjriWSsoCKFVfebE9fKlIWru5uWOIPeobTpwLjTOzR2Eq9QQnPSvFnvUH5pzD3LHXyUbbrBklZ/blr1QvFF0FlVvNGhaa9VRytm96wVWUwkH0fToESf/Q3t5twE53oVHvB/STqEdBdC/J16l+gjgns71ybXLVSIplflV1IcrSHPgJ~-1~-1~-1; " +
                "WASReqURL=/jsp/Welcome.jsp; CardInPilot=true; JSESSIONID=0000N-yWHYomW1c5bimK7OVMnGp:1ep4is258; LtpaToken2=4hyu1W6ySX9b9G+amUL510YiIRrOSo11spnQG5MTuTMmHn7B+pLB5D+ptqzPkOqls5lQ+7yABuWQXIgv1c4cgcymzaq2O6tLDiwJsJiggYSWm2JRniXi/fywLIzCIxRwNkdK4skco5FgPtCc/7" +
                "PUlmy8D9IWTpAPYJcRETnJkJApYTK3QroX0iwEiOdyIfi6VvHJQFCjh2Jqrsh58rR5SxZhPrNgwmN8yF3dSeqBAa7QYonEdoS8yl9xoSQaEDEWUj8sMrjHj34ytAp2izXS/nnEqxbk50wxBHSXcujep9j7FDcMN+DFz55NQYivjeUOol0OmaNXAqQ+wOpcITEW89bZXqoWkQ9IfAbjGtJDpA72GqMzNvKPq2YtxR9yK6h5iRtyZ2OOwAQUbNtBpW" +
                "YxCx5mb5wejlpZN/E+6YUKIsDrDKmU2YcCLHJK7/NvDz9ST8+122qYxeTd7RMXBp4IHuI5npSZ6QtCfCfRqonV6gDWJJDl/Ds6bJeg8Qyh9Xs5equHi2EsBgmZ+hIfooA8QGaSuyk4huTvHxz2r1j9C1cvegohXRyTVIWr/x/MMXtrLfLe4LqTh7TqTTrDEGz+cgb57P1pXxZjss2vS7/G7YG6T8TneBBoniRa3KpSzLGsa8edewMb4V2bDy00q9pszCV46PPj37hIP0CiJZqvTdMdDeZF1KTOOoBQXVxhBLn4; " +
                "AMCV_121534B8527830F30A490D44%40AdobeOrg=-432600572%7CMCIDTS%7C18746%7CMCMID%7C68756669724445006767023260342088501452%7CMCOPTOUT-1619641877s%7CNONE%7CvVersion%7C4.5.2%7CMCAID%7C30442465E2D4E277-600018C4427DA2F6; s_vmonthnum=1650990773263%26vn%3D10; browserSessionId=1619634678303_26b929a6f7c6; " +
                "s_nr=1619634682716-Repeat; lme_session=1619634683077; s_ppvl=BMO%253AOLB%253ASignin%2C73%2C73%2C937%2C1920%2C937%2C1920%2C1080%2C1%2CP; s_ppv=BMO%253AInterstitials%2C100%2C100%2C216%2C380%2C216%2C1920%2C1080%2C1%2CP; JSESSIONID=0000FSfMRCukjDsSIqDt96rWh3j:19bl1p3ad");
        return request;
    }

    private static String getBaseURL() throws Exception {
        String env = AutomationData.Environments.getWebEnv();
        Pattern p = Pattern.compile("(qa)([0-9]{1})");
        Matcher m = p.matcher(env);
        if (m.find()) {
            env = m.group(1) + m.group(2);
        } else {
            Assert.fail("Pattern cannot be found: MC admin URL update failed.");
        }
        // MC Admin url only has QA environments.
        if (AutomationData.Environments.isWebValid() && !AutomationData.Environments.isProd()) {
            baseURL = String.format("https://olbadmin%s.dev.bmo.com/MCAdmin/", env);
            Logger.logComment(String.format("MC Admin URL '%s'", env));
            return baseURL;
        } else {
            Logger.logWarning(String.format("MC Admin Environment provided is NOT supported: %s. Supported Environments: %s", env, Arrays.toString(AutomationData.Environments.getValidWebEnvironments())));
            throw new Exception(String.format("MC Admin Environment provided is NOT supported: %s. Supported Environments: %s", env, Arrays.toString(AutomationData.Environments.getValidWebEnvironments())));
        }
    }

    @QAFTestStep
    @When("MCAdmin - Generate Temporary Password")
    public void generateTempPasswordStep() throws Exception {
        Logger.logStep("MCAdmin - Generate Temporary Password");
        generateTemporaryPasswordMasterCard();
    }
}
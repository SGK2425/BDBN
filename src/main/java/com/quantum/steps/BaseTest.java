package com.quantum.steps;

import com.google.common.base.Function;
import com.qmetry.qaf.automation.step.QAFTestStep;
import com.qmetry.qaf.automation.ui.WebDriverBaseTestPage;
import com.qmetry.qaf.automation.ui.WebDriverTestBase;
import com.qmetry.qaf.automation.ui.api.PageLocator;
import com.qmetry.qaf.automation.ui.api.WebDriverTestPage;
import com.qmetry.qaf.automation.ui.webdriver.QAFExtendedWebElement;
import com.quantum.listeners.MyPerfectoDriverListener;
import com.quantum.listeners.ProxyListener;
import com.quantum.locale.LocaleBase;
import com.quantum.locale.LocaleMobile;
import com.quantum.steps.ui.common.CommonFunctionsMobile;
import com.quantum.steps.ui.common.CommonFunctionsWeb;
import com.quantum.utils.DeviceUtils;
import com.quantum.utils.DriverUtils;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import org.openqa.selenium.*;
import org.openqa.selenium.html5.LocalStorage;
import org.openqa.selenium.html5.WebStorage;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteExecuteMethod;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.remote.html5.RemoteWebStorage;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.asserts.SoftAssert;

import javax.net.ssl.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.net.*;
import java.security.cert.X509Certificate;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.NoSuchElementException;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import static com.quantum.locale.LocaleBase.isEnglish;
import static com.quantum.locale.LocaleBase.isFrench;
import static com.quantum.steps.PageObject_Base.common;
import static com.quantum.utils.DeviceUtils.getCurrentContext;
import static com.quantum.utils.DeviceUtils.switchToContext;
import static org.apache.commons.io.FileUtils.copyInputStreamToFile;
import static org.testng.Assert.assertTrue;

/**
 * @Author - Created by Roland Castelino on 18th Feb 2018
 */

public class BaseTest extends WebDriverBaseTestPage<WebDriverTestPage> {

    public static ThreadLocal<String> globalJSessionID = new ThreadLocal<>();
    public static ThreadLocal<String> globalCdbbossiteID = new ThreadLocal<>();
    public static ThreadLocal<String> globalCdbBosDc = new ThreadLocal<>();
    public static ThreadLocal<String> globalBLTCookie = new ThreadLocal<>();
    public static ThreadLocal<Integer> countOfAppInstallAndLaunch = ThreadLocal.withInitial(() -> 0);
    public static By notificationPopUp = By.xpath("//*[@resource-id='com.android.permissioncontroller:id/permission_allow_button']");
    private static WebDriverWait driverWait;
    private static WebDriverTestBase webDriverTestBase = new WebDriverTestBase();
    private static LocalDriver localDriverInstance = new LocalDriver();

    public static final String CONTEXT_NATIVE = "NATIVE_APP";
    private static final String CONTEXT_WEB = "WEBVIEW_1";

    public static final String APP_NAME = "BMO";
    public static final String CHROME_BROWSER_PACKAGE = "com.android.chrome";
    public static final String SAFARI_BROWSER_PACKAGE = "com.apple.mobilesafari";
    public static final String BMO_ANDROID_PACKAGE_NAME = "com.bmo.mobile";
    public static final String BMO_IOS_BUNDLE_ID = "com.bmo.enterprise.umobile";

    public static final String localStorageLanguage = "preferredLanguage";

    public static boolean demoMode = true;
    public static boolean local = false;

    public static String incognitoTabXpath = "//*[@text='New Incognito tab']";
    public static String urlBar = "com.android.chrome:id/url_bar";
    public static final String ON = "ON";
    public static final String OFF = "OFF";
    public static ThreadLocal<Boolean> isDevicePasscodeOn = ThreadLocal.withInitial(()-> false);
    public static ThreadLocal<Boolean> isMoveMoney = ThreadLocal.withInitial(()-> false);
    public static ThreadLocal<Boolean> isAppLanguageMatchesExecutionLanguage = ThreadLocal.withInitial(() -> true);
    public static ThreadLocal<Boolean> isChatBotAvailable = ThreadLocal.withInitial(() -> true);
    public static ThreadLocal<String> mobileDeviceID = ThreadLocal.withInitial(() -> "");

    /**
     * ThreadLocal variable to capture Soft Assertions
     */
    protected static ThreadLocal<SoftAssert> softAssertObject = ThreadLocal.withInitial(() -> new SoftAssert());

    /**
     * Getter & Setter for Soft Assertion Object in the session
     *
     * @throws Exception
     */
    public static SoftAssert getSoftAssertObject() {
        return softAssertObject.get();
    }

    public static void setSoftAssertObject(SoftAssert softAssertInst) {
        BaseTest.softAssertObject.set(softAssertInst);
    }

    @BeforeClass
    public static void setUp() throws Exception {
        Logger.logAction("Executing Setup - BaseTest");

        // Set run to Local
        local = isLocal();

        // For DIT execution, check if Perfecto Tunnel is established, else retry
        if (isWebDIT()) {
            int tunnelRetry = 0;
            while (!isPerfectoTunnelEstablished()) {
                tunnelRetry++;
                Logger.logComment(String.format("Retry tunnel %d", tunnelRetry));

                // Invoke MyPerfectoDriverListener to reintialize capabilities if tunnel not established
                MyPerfectoDriverListener perfectoListener = new MyPerfectoDriverListener();
                perfectoListener.beforeInitialize(getDriver().getCapabilities());

                // Break retry after 3 tries
                if (tunnelRetry >= AutomationData.RE_TRY_3) {
                    Logger.logWarning("Unable to establish valid Perfecto Tunnel after 3 tries");
                    break;
                }
            }
        }
    }

    @AfterClass
    public static void tearDown() throws Exception {
        Logger.logAction("Executing TearDown - BaseTest");
    }

    /**
     * Returns driver instance
     * TODO - in future we may need to avoid calling getDriver() and instead use a 'driver' variable that stores the initialized object one time.
     *
     * @return
     */
    public static RemoteWebDriver getDriver() {
        if (local) {
            Logger.logComment("localDriverInstance");
            return localDriverInstance.getDriver();
        } else {
            return webDriverTestBase.getDriver();
        }
    }

    /**
     * Check if Perfecto tunnel is established
     *
     * @return true if tunnel is established
     * @throws Exception
     */
    private static boolean isPerfectoTunnelEstablished() throws Exception {
        Logger.logComment("Checking if Perfecto tunnel is established");
        getDriver().get(getWebURL());

        // TODO: the current logic determines that tunnel is established if the tunnel failed site error not thrown. May need to rethink this in future for other platforms.
        boolean isPerfectoTunnelEstablished = !isElementExistsOnScreenByXpath("//*[contains(text(), 'ERR_TUNNEL_CONNECTION_FAILED')]");

        if (!isPerfectoTunnelEstablished) {
            Logger.logWarning("Checks reveal that Perfecto Tunnel not properly established");
        } else {
            Logger.logComment("Perfecto Tunnel is established and application should load. If it does not load, could be a bug or deployment issue");
        }
        return isPerfectoTunnelEstablished;
    }

    /**
     * Opens a native application with the application name.
     * TODO: have added a temp setup such that we clean the app before install. This way we can ensure execution of independent scripts
     *
     * @param name the application name as it is displayed on the device screen
     */
    @Given("^I launch application by name \"(.*?)\"$")
    public void launchAppByName(String name) throws Exception {

//        Logger.logComment("isIOS: " + isIOS());
//        Logger.logComment("isAndroid: " + isAndroid());
//        Logger.logComment("isAndroidApp: " + isAndroidApp());
//        Logger.logComment("isIOSApp: " + isIOSApp());
//        Logger.logComment("isMobileApp: " + isMobileApp());
//        Logger.logComment("isMobileWeb: " + isMobileWeb());
//        Logger.logComment("isMobile: " + isMobile());
//        Logger.logComment("isOLB: " + isOLB());
//        Logger.logComment("isMWebOnComputer: " + isMWebOnComputer());
//        Logger.logComment("isSafari: " + isSafari());
//        Logger.logComment("isChrome: " + isChrome());
//        Logger.logComment("isIOSBrowser: " + isIOSBrowser());
//        Logger.logComment("isAndroidBrowser: " + isAndroidBrowser());
//        Logger.logComment("isOlbURL: " + isOlbURL());
//        Logger.logComment("isMobileURL: " + isMobileURL());

        // Mobile app
        if (isMobileApp()) {
            AutomationData.setApplicationType(AutomationData.ApplicationType.mobile);
            // IMPORTANT - Install app only if it's the first time launch during the execution. Other times, we close / clean the app so it gets to login screen.
            if (countOfAppInstallAndLaunch.get() == 0) {
                Logger.logComment("First time install - Start");
                installAppByName(name);
                Logger.logComment("First time install - Complete");
            } else {
                Logger.logComment("Already installed previously, so only close the app, no need to fresh install");
                closeAppByName(name);
            }
            Logger.logComment(String.format("Launch app '%s'", name));
            DesiredCapabilities caps = new DesiredCapabilities();
            caps.setCapability("enableAppiumBehavior", true);
            launchMobileAppByName(name);
            cleanMobileBrowsers();
            // Change to web context after open app
            switchToWebViewContext();
            handlePopUpsOnMobile();
        }
        // Mobile Web
        else if (isMobileWeb()) {
            AutomationData.setApplicationType(AutomationData.ApplicationType.mobile);
            closeAllExistingBrowserInstances();
            getDriver().executeScript("mobile:application:open", getAppParams("name", getDriver().getCapabilities().getCapability("browserName").toString()));
            String urlValue = getMobileURL();
            navigatingInIncognitoMode();
            navigateToURLInBrowser(urlValue);
        }
        // Mobile Web on Laptop or Desktop
        else if (isMWebOnComputer()) {
            AutomationData.setApplicationType(AutomationData.ApplicationType.mobile);
            Logger.logAction("Launch Browser and Navigate to Mobile Web on Computer");
            launchBrowserURL(getMobileURL());
        }
        // Online Banking (OLB)
        else if (isOLB()) {
            AutomationData.setApplicationType(AutomationData.ApplicationType.olb);
            Logger.logAction("Launch Browser and Navigate to OLB");
            launchBrowserURL(getOlbURL());
        }
        // CDB Web - OLB Refresh
        else if (isWeb()) {
            Logger.logAction("Launch Browser and Navigate to Web");
            AutomationData.setApplicationType(AutomationData.ApplicationType.web);
            // Checking if DIT and Run on Windows Machine. Need to be a local run, 'browserPath' parameter mandatory.
            if (isWebDIT() && AutomationData.isRunMachineWindows()) {
                Logger.logComment("Execution is for DIT run on Windows machine. Would need 'browserPath' set for local execution on Chrome Driver.");
                if (isCloud()) {
                    Logger.logWarning("DIT run on Windows machine cannot be executed on Perfecto Cloud due to perfecto connect tunnel limitation. Can only do local run and need 'browserPath' parameter. This is NOT set hence failing.");
                    throw new Exception("DIT run on Windows machine cannot be executed on Perfecto Cloud due to perfecto connect tunnel limitation. Can only do local run and need 'browserPath' parameter. This is NOT set hence failing.");
                }
            }

            // Checking if Execution on Perfect Cloud.
            if (isCloud()) {
                Logger.logComment("Execution on Perfecto Cloud");
                launchBrowserURL(getWebURL());
                //For Chrome browser a pop-up is seen when we try and navigate away from open takeover
                acceptBrowserAlert();
            } else {
                // OLB Refresh Web local
                Logger.logAction("Execution on Local machine with Chrome Driver");
                localDriverInstance = new LocalDriver();
                localDriverInstance.launch(getWebURL());
            }
            getDriver().manage().window().maximize();
        } else {
            throw new Exception("ERROR ==> Application and Platform NOT recognized");
        }

        /*// Setting the Application type
        if (isMobileDevice() || isMWebOnComputer()) {
            AutomationData.setApplicationType(AutomationData.ApplicationType.mobile);
        } else if (isOLB()) {
            AutomationData.setApplicationType(AutomationData.ApplicationType.olb);
        } else if (isWeb()) {
            AutomationData.setApplicationType(AutomationData.ApplicationType.web);
        }*/
    }

    /**
     * Standard method to launch BMO app based on Mobile App / Mobile Web / Mobile Web on Computer / Online Banking
     *
     * @throws Exception
     */
    public void launchBMOApplication() throws Exception {
        launchAppByName(APP_NAME);
    }

    /**
     * Mobile - Launch application
     * @param name
     * @throws Exception
     */
    @Given("^I launch application that is already installed on device by name \"(.*?)\"$")
    public void launchMobileAppByName(String name) throws Exception {
        getDriver().executeScript("mobile:application:open", getAppParams("name", name));
    }

    @QAFTestStep
    @And("^Mobile - Uninstall current BMO App$")
    public void uninstallCurrentBMOAppToRefresh() throws Exception {
        Logger.logStep("Uninstall BMO app");
        uninstallApp();
    }

    /**
     * Mobile - Close and Re-Launch application
     * @throws Exception
     */
    @Given("^I close BMO application and relaunch$")
    public void closeAndLaunchBMOApp() throws Exception {
        closeAppByName(APP_NAME);
        getDriver().executeScript("mobile:application:open", getAppParams("name", APP_NAME));
    }

    /**
     * Mobile - Cleans all Browsers and closes all tabs.
     *  Android - Chrome
     *  iOS - Safari
     * @throws Exception
     */
    public void cleanMobileBrowsers() throws Exception {
        if (isAndroid()) {
            //declare the Map for script parameters
            DeviceUtils.cleanApp(CHROME_BROWSER_PACKAGE, "identifier");
        } else if (isIOS()) {
            DeviceUtils.cleanApp(SAFARI_BROWSER_PACKAGE, "identifier");
        }
    }

    /**
     * Handle OS pop up's on Mobile.
     * Note - In future we may want to use this method to handle all pop-ups and alerts
     * @throws Exception
     */
    public static void handlePopUpsOnMobile() throws Exception {
        if (isMobileDevice()) {
            // To handle the 'Allow' notifications from BMO app pop up. Currently, shows only on Android.
            try {
                if (isAndroid()) {
                    checkAndClickTextOnMobile(LocaleMobile.Login.popUpAllow, 2);
                }
            } catch (Exception ex) {
                Logger.logWarning(String.format("OS pop up to Allow notification with text '%s' not displayed'", LocaleMobile.Login.popUpAllow));
            }
        } else {
            Logger.logWarning("handlePopUpsOnMobile() - method not required for Desktop");
        }
    }

    /**
     * Mobile Only - Get the exeuction device ID of a Perfecto Mobile device
     * @return exeuction device ID of a Perfecto Mobile device
     * @throws Exception
     */
    public static String getMobileDeviceID() throws Exception {
        if (isMobileDevice()) {
            Map<String, Object> params = new HashMap<>();
            params.put("property", "deviceId");
            mobileDeviceID.set((String) getDriver().executeScript("mobile:device:info", params));
        }
        return mobileDeviceID.get();
    }

    /**
     * Biometrics (FaceID / FingerPrint) injection in perfecto for successful log in
     * @throws Exception
     */
    public void injectSuccessFaceID() throws Exception {
        DeviceUtils.setSensorAuthentication("name", APP_NAME, "success", "");
    }

    /**
     * To launch a url on browser
     *
     * @param url - url to launch on browser
     */
    public void launchBrowserURL(String url) {
        Logger.logComment(String.format("Launching url: %s", url));
        getDriver().get(url);
    }

    /**
     * Gets the Mobile URL to be used for testing. Can be passed via maven or testNG gile parameter
     *
     * @return mobile URL to be tested
     * @throws Exception
     */
    protected static String getMobileURL() throws Exception {
        return AutomationData.Environments.getMobileWebEnvironment();
    }

    /**
     * Get the OLB url for used for testing.
     *
     * @return OLB url
     * @throws Exception
     */
    private static String getOlbURL() throws Exception {
        return AutomationData.Environments.getOLBEnvironment();
    }

    /**
     * Get the Web url used for testing
     *
     * @return Web url
     * @throws Exception
     */
    protected static String getWebURL() throws Exception {
        return AutomationData.Environments.getWebEnvironment();
    }

    /**
     * Get the Web redirect url used for deeplink testing
     *
     * @return Web url
     * @throws Exception
     */
    protected static String getWebRedirectURL() throws Exception {
        if (AutomationData.Environments.isWebPROD()) {
            return AutomationData.Environments.getMainProdURL();
        } else {
            return AutomationData.Environments.getWebEnvironment();
        }
    }

    /**
     * Get Mobile Test Environment.
     *
     * @return (mob1 or mobile1) for MWeb; qa1 for Mobile App; prod for Production
     * @throws Exception
     */
    protected static String getMobileEnv() throws Exception {
        // check execution platform and product
        if (isMobileWeb() || isMWebOnComputer()) {
            String mWebUrl = getMobileURL();
            // check if production url
            for (String env : AutomationData.Environments.mWebProdPartialEnv) {
                if (mWebUrl.contains(env)) {
                    return AutomationData.Environments.production;
                }
            }
            // return mob1 or mobile1
            return mWebUrl.split("https://")[1].split("\\.")[0];
        } else if (isMobileApp()) {
            String appEnv = System.getProperty("py_environment");
            try {
                if (appEnv.contains(AutomationData.Environments.production)) {
                    return AutomationData.Environments.production;
                } else {
                    return appEnv;
                }
            } catch (Exception ex) {
                Logger.logWarning("Unable to determine Mobile Execution environment");
                throw new Exception("Unable to determine Mobile Execution environment");
            }
        } else {
            Logger.logWarning("Not a Mobile Environment");
            throw new Exception("Not a Mobile Environment");
        }
    }

    /**
     * To send a wake up command to remote driver so it doesn't time out
     * Command is different for Desktop and Mobile Device
     *
     * @throws Exception
     */
    public static void sendWakeUpCommandToRemoteDriver() throws Exception {
        if (!isLocal()) {
            HashMap<String, Object> params = new HashMap<>();

            // If Desktop, then run a browser based command to activate UI driver
            if (isDesktop()) {
                Logger.logComment("Waking up Remote Desktop");
                params.put("timeout", "1");
                getDriver().executeScript("mobile:browser:execute", params);
            }
            // If Mobile device, then run a device based command to activate UI driver
            else if (isMobileDevice()) {
                Logger.logComment("Waking up Remote Mobile");
                Logger.logComment(String.format("Device ID used by driver is: %s", getMobileDeviceID()));
            }
        }
    }

    /**
     * Use this method to post any message in Perfecto Execution Report Dashboard. Message would show up under the 'executeScript' command.
     *
     * @param message Any message that we would want to view in the Perfecto Execution Report Dashboard
     * @throws Exception
     */
    public static void sendPerfectoCommandToPublishOnReport(String message) throws Exception {
        if (!isLocal()) {
            HashMap<String, Object> params = new HashMap<>();

            params.put("message", message);
            // If Desktop, then run a browser based command to activate UI driver
            try {
                if (isDesktop()) {
                    params.put("timeout", "1");
                    getDriver().executeScript("mobile:browser:execute", params);
                }
                // If Mobile device, then run a device based command to activate UI driver
                else if (isMobileDevice()) {
                    params.put("property", "deviceId");
                    getDriver().executeScript("mobile:device:info", params);
                }
            } catch (Exception ex) {
                Logger.logComment("Publishing message info to Perfecto by forcing a failure");
            }
        }
    }


    /**
     * Cleans and installs application by name, makes it look like a fresh install, clears all state.
     *
     * @param name - application name to clean up and install
     * @throws Exception
     */
    private static void installAppByName(String name) throws Exception {
        if (isMobileApp()) {
            int retryInstall = 0;
            uninstallApp();
            while (true) {
                AutomationData.waitForThirtySeconds();
                try {
                    Logger.logComment(String.format("Trying to fresh install app '%s' - attempt '%d'", name, ++retryInstall));
                    // For running in iOS we need to close the app , On Android it closes by default
                    installApp(getAppPath());
                    countOfAppInstallAndLaunch.set(countOfAppInstallAndLaunch.get() + 1);
                    break;
                } catch (Exception installFail) {
                    installFail.printStackTrace();
                    Logger.logComment(String.format("Error while installing '%s' app", name));
                    if (retryInstall > AutomationData.RE_TRY_3) {
                        Logger.logWarning(String.format("Retried Installation '%d' times and still unable to install", retryInstall));
                        Assert.fail(String.format("Retried Installation '%d' times and still unable to install", retryInstall));
                    }
                }
            }

        } else {
            Logger.logWarning(String.format("installAppByName() not required for Non Mobile App execution on platform: %s", getPlatform()));
        }
    }

    /**
     * Uninstall BMO app based on identifier. If app is NOT available on device, we do not throw any exception.
     * @throws Exception
     */
    public static void uninstallApp() throws Exception {
        if (isMobileApp()) {
            HashMap<String, Object> params = new HashMap<>();
            try {
                if (isIOS()) {
                    params.put("identifier", BMO_IOS_BUNDLE_ID);
                    Logger.logComment("Uninstall app for iOS");
                } else {
                    params.put("identifier", BMO_ANDROID_PACKAGE_NAME);
                    Logger.logComment("Uninstall app for Android");
                }
                getDriver().executeScript("mobile:application:uninstall", params);
                countOfAppInstallAndLaunch.set(0);
            } catch (Exception ex) {
                Logger.logComment(String.format("Could not uninstall app device: %s. \nMost likely it was never installed", params));
            }
        } else {
            Logger.logWarning(String.format("uninstallApp() not required for Non Mobile App execution on platform: %s", getPlatform()));
        }
    }

    /**
     * Install app instrumented
     *
     * @param filePath E.g PUBLIC:/PaySomebody/Apps/QABuild/AndroidMOBQA.apk
     * @throws Exception
     */
    private static void installApp(String filePath) throws Exception {
        if (isMobileApp()) {
            // Install app with Instrument = true
            HashMap<String, Object> params = new HashMap<>();
            params.put("file", filePath);
            params.put("instrument", "instrument");
            params.put("sensorInstrument", "sensor");
            getDriver().executeScript("mobile:application:install", params);
            Logger.logStep("app installed with instrument");
        } else {
            Logger.logWarning(String.format("installApp() not required for Non Mobile App execution on platform: %s", getPlatform()));
        }
    }

    /**
     * Perfecto method - Close app by name. Brings app to original state.
     * @param name - app name
     * @throws Exception
     */
    private static void closeAppByName(String name) throws Exception {
        if (isMobileApp()) {
            String result = (String) getDriver().executeScript("mobile:application:close", getAppParams("name", name));
            Logger.logComment(String.format("Clean app status: %s", result));
            Assert.assertEquals(result, "OK", "Unable to Clean app");
        } else {
            Logger.logWarning(String.format("cleanAppByName() not required for Non Mobile App execution on platform: %s", getPlatform()));
        }
    }

    /**
     * Close all instances and tabs of browser.
     * //TODO: currently only supports Chrome. Re-work on this method in future if any other browser support needed.
     */
    private static void closeAllExistingBrowserInstances() throws Exception {
        Logger.logAction("Closing all tabs and instances of browser");
        if (isChrome()) {
            getDriver().executeScript("mobile:application:clean", getAppParams("identifier", CHROME_BROWSER_PACKAGE));
        } else {
            throw new Exception(String.format("We do not support browser '%s' at the moment !!!", getBrowserName()));
        }
    }

    /**
     * Get parameters in a HashMap. To be consumed by executeScript for Perfecto commands.
     *
     * @param key   - type of parameter e.g name, identifier etc
     * @param value - value of parameter
     * @return HashMap with key value pair
     */
    private static Map<String, String> getAppParams(String key, String value) {
        Map<String, String> params = new HashMap<>();
        params.put(key, value);
        return params;
    }


    /**
     * Switch app context to Native. Checks if context changed successfully.
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^Switch to Native Context$")
    public static void switchToNativeContext() {
        switchToContext(CONTEXT_NATIVE);

        if (getCurrentContext().equalsIgnoreCase(CONTEXT_NATIVE)) {
            Logger.logComment(String.format("Context changed to: %s", CONTEXT_NATIVE));
        }
    }

    /**
     * Switch app context to Web View. Checks if context changed successfully
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^Switch to Web Context$")
    public static void switchToWebViewContext() throws Exception {
        switchToContext(CONTEXT_WEB);

        if (getCurrentContext().equalsIgnoreCase(CONTEXT_WEB)) {
            Logger.logComment(String.format("Context changed to: %s", CONTEXT_WEB));
        } else {
            throw new Exception(String.format("Unable to change context to: %s", CONTEXT_WEB));
        }
    }

    /**
     * Check if execution Context is Native or not
     * @return true if Native, else false. Also Web then false
     * @throws Exception
     */
    public static boolean isContextNative() throws Exception {
        try {
            return getCurrentContext().equalsIgnoreCase(CONTEXT_NATIVE);
        } catch (Exception noContextSet) {
            return false;
        }
    }


    /**
     * Waits for an element to load on screen by ID
     *
     * @param elementID element ID
     * @throws Exception
     */
    public void waitForElementToLoadByID(String elementID) throws Exception {
        waitForElementToLoadByID(elementID, AutomationData.WAIT_TIME_60S);
    }

    /**
     * Waits for an element to load on screen by ID
     *
     * @param elementID  id of element that needs to load
     * @param secsToWait wait time in seconds
     * @throws Exception
     */
    protected void waitForElementToLoadByID(String elementID, int secsToWait) throws Exception {
        Logger.logAction(String.format("Waiting for Element with ID '%s' to load", elementID));
        //Sets FluentWait Setup
        FluentWait<RemoteWebDriver> fwait = new FluentWait<RemoteWebDriver>(getDriver())
                .withTimeout(Duration.ofSeconds(3))
                .pollingEvery(Duration.ofSeconds(1))
                .ignoring(NoSuchElementException.class)
                .ignoring(TimeoutException.class);

        // Calculate max time to wait for element to load in milliseconds
        Date timeToWaitUntil = new Date(Calendar.getInstance().getTimeInMillis() + secsToWait * 1000);

        //First checking to see if the loading indicator is found we catch and throw no exception here in case they aren't ignored
        WebElement waitElement = null;

        //checking if element is NOT found, then we wait for its visibility
        while (waitElement == null) {
            try {
                WebDriverWait wait = new WebDriverWait(getDriver(), AutomationData.WAIT_TIME_3S);
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(elementID)));
                waitElement = fwait.until((Function<RemoteWebDriver, WebElement>) driver -> getDriver().findElement(By.id(elementID)));
            } catch (Exception e) {
                Logger.logWarning(String.format("Not Found Element by id '%s', waiting for it to be visible", elementID));
            }

            if (new Date().after(timeToWaitUntil)) {
                Logger.logWarning(String.format("Element by ID (`%s`) didn't load in '%d' seconds. Throwing an exception now", elementID, secsToWait));
                throw new Exception(String.format("Element by ID (`%s`) didn't load in '%d' seconds. Throwing an exception now", elementID, secsToWait));
            }
        }
    }

    /**
     * Wait for Element to load By Locator
     *
     * @param elementLocator By Locator
     * @param secsToWait     seconds to wait for element
     * @throws Exception
     */
    protected void waitForElementToLoadBy(By elementLocator, int secsToWait) throws Exception {
        waitForElementToLoadBy(elementLocator, true, secsToWait);
    }

    /**
     * Wait for Element to load By Locator and
     *
     * @param elementLocator By Locator
     * @param waitToDisplay  Wait to Display (True/False)
     * @param secsToWait     Seconds to wait for element
     * @throws Exception
     */
    protected void waitForElementToLoadBy(By elementLocator, boolean waitToDisplay, int secsToWait) throws Exception {
        Logger.logAction(String.format("Waiting for Element with By '%s' to load", elementLocator));

        // Convert secs to ms
        int msToWait = secsToWait * 1000;
        Date timeToWaitUntil = new Date(Calendar.getInstance().getTimeInMillis() + (msToWait));

        // loop to wait for element to appear
        while (true) {
            try {
                WebElement waitElement = findElementBy(elementLocator);
                long loadTime = msToWait - (timeToWaitUntil.getTime() - new Date().getTime());
                // check if element is displayed on screen
                if (waitToDisplay) {
                    if (waitElement.isDisplayed()) {
                        Logger.logComment(String.format("Found Element by locator '%s', in '%s' ms time", elementLocator, loadTime));
                        break;
                    } else {
                        Logger.logWarning(String.format("Element '%s' NOT displayed on screen, will retry", elementLocator));
                    }
                } else {
                    Logger.logComment(String.format("Found Element by locator '%s', in '%s' ms time and do not check for element to be displayed on screen", elementLocator, loadTime));
                    break;
                }
            } catch (Exception ex) {
                Logger.logWarning(String.format("Element '%s' NOT displayed on screen, will retry", elementLocator));
            }

            // Break if element still on screen after wait time.
            if (new Date().after(timeToWaitUntil)) {
                //printDOMtoLog();
                Logger.logWarning(String.format("Element(`%s`) NOT displayed on screen after %d milliseconds. Throwing an exception now", elementLocator, msToWait));
                throw new Exception(String.format("Element(`%s`) NOT displayed on screen after %d milliseconds. Throwing an exception now", elementLocator, msToWait));
            }
        }
    }

    /**
     * Wait for Element in Frame to load By Locator and
     *
     * @param framePointingDriver - Driver switched to frame.
     * @param elementLocator      By Locator
     * @param waitToDisplay       Wait to Display (True/False)
     * @param secsToWait          Seconds to wait for element
     * @throws Exception
     */
    protected void waitForElementInFrameToLoadBy(WebDriver framePointingDriver, By elementLocator, boolean waitToDisplay, int secsToWait) throws Exception {
        Logger.logAction(String.format("Waiting for Element with By '%s' to load", elementLocator));

        // Convert secs to ms
        int msToWait = secsToWait * 1000;
        Date timeToWaitUntil = new Date(Calendar.getInstance().getTimeInMillis() + (msToWait));

        // loop to wait for element to appear
        while (true) {
            try {
                driverWait = new WebDriverWait(framePointingDriver, AutomationData.WAIT_TIME_5S);
                QAFExtendedWebElement element = new QAFExtendedWebElement(elementLocator);
                driverWait.until(ExpectedConditions.visibilityOf(element));
                Logger.logComment("VISIBLE WAIT: " + element.isEnabled());
                Logger.logComment(String.format("Found element with locator: %s", elementLocator));
                long msLoadTime = msToWait - (timeToWaitUntil.getTime() - new Date().getTime());
                Logger.logAction(String.format("Element(`%s`) loaded in %d ms. Moving on.", elementLocator, msLoadTime));
                break;
            } catch (Exception elementDidNotLoad) {
                refreshDOM();
                if (new Date().after(timeToWaitUntil)) {
                    Logger.logWarning(String.format("Element(`%s`) didn't load in %d milliseconds. Throwing an exception now", elementLocator, msToWait));
                    throw new Exception(
                            String.format("Element(`%s`) did not load. This could have happened for a number of reasons. Usually, an error or " +
                                    "pop-up blocked the access to the screen. It's also possible the environment is down / encountering outages", elementLocator));
                }
            }
        }
    }

    /**
     * Return Active Web Element active on the screen when multiple elements with same locator are present (used especially for header and footer)
     *
     * @param elementLocator
     * @param secsToTimeout
     * @return
     */
    protected WebElement findDisplayedElementFromElementsByAndTime(By elementLocator, int secsToTimeout) {
        Logger.logAction(String.format("Waiting for Elements with By '%s' to load", elementLocator));
        WebDriverWait wait = null;
        try {
            wait = new WebDriverWait(getDriver(), secsToTimeout);
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(elementLocator));
            List<WebElement> elements = getDriver().findElements(elementLocator);
            List<WebElement> activeElement = elements
                    .stream()
                    .filter(element -> element.isDisplayed())
                    .collect(Collectors.toList());
            if (activeElement.size() > 1) {
                Logger.logWarning(String.format("More Elements with locator '%s' are active on screen. Returning first one ", elementLocator));
            }
            if (activeElement.size() == 0) {
                Logger.logWarning(String.format("No Elements with locator '%s' are active on screen. Returning empty List ", elementLocator));
            }
            return activeElement.get(0);
        } catch (Exception e) {
            Logger.logWarning(String.format("Element(s) '%s' NOT displayed on screen ", elementLocator));
            throw new RuntimeException("findDisplayedElementFromElementsByAndTime exception : " + e);
        }
    }

    /**
     * Return Active Web Element active on the screen when multiple elements with same locator are present (used especially for header and footer)
     *
     * @param elementLocator
     * @param secsToTimeout
     * @return
     */
    protected List<WebElement> findDisplayedElementsFromElementsByAndTime(By elementLocator, int secsToTimeout) {
        Logger.logAction(String.format("Waiting for Elements with By '%s' to load", elementLocator));
        WebDriverWait wait = null;
        try {
            wait = new WebDriverWait(getDriver(), secsToTimeout);
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(elementLocator));
            List<WebElement> elements = getDriver().findElements(elementLocator);
            List<WebElement> activeElements = elements
                    .stream()
                    .filter(element -> element.isDisplayed())
                    .collect(Collectors.toList());
            return activeElements;
        } catch (Exception e) {
            Logger.logWarning(String.format("Element(s) '%s' NOT displayed on screen ", elementLocator));
            throw new RuntimeException("findDisplayedElementsFromElementsByAndTime exception : " + e);
        }
    }

    /**
     * A different way to get elements from an existing WebElement (different than chained methods. This require a WebElement)
     * Can be used for both single or multiple elements depends on context (used especially for header and footer)
     *
     * @param webElem
     * @param elementLocator
     * @return
     */
    protected List<WebElement> findElementsFromWebElement(WebElement webElem, By elementLocator) throws Exception {
        List<WebElement> elements = null;
        try {
            elements = webElem.findElements(elementLocator);
            if (elements.size() == 0) {
                Logger.logWarning(String.format("findElementsFromWebElement NO element found for : %s . Returning empty list" + elementLocator));
            }
            return elements;
        } catch (Exception e) {
            Logger.logWarning(String.format("Element(s) '%s' was NOT available ", elementLocator));
            throw new RuntimeException("findElementsFromWebElement exception : " + e);
        }
    }

    /**
     * Find all elements provided in a list of locators and return a WebElements list ( used especially for header and footer)
     * a different way of ByAll. can be extended to ByAll from driver not from element
     *
     * @param webElem
     * @param elementLocators
     * @return
     */
    protected List<WebElement> findByAllFromWebElement(WebElement webElem, List<By> elementLocators) {
        List<WebElement> elements = new ArrayList<>();
        Map<String, RuntimeException> exceptionsList = new HashMap<>();
        elementLocators.forEach(locator -> {
            try {
                WebElement wEl = webElem.findElement(locator);
                elements.add(wEl);
            } catch (RuntimeException e) {
                exceptionsList.put(locator.toString(), e);
            }
        });
        if (exceptionsList.size() > 0) {
            Logger.logWarning(String.format("Element(s) '%s' NOT found on screen ", exceptionsList.keySet()));
            throw new RuntimeException("findByAllFromWebElement exception : " + exceptionsList);
        }
        return elements;
    }

    /**
     * Waits for an element to load on screen
     *
     * @param elementID id of element that needs to load
     * @throws Exception
     */
    public void waitForElementToLoadByClassNameAndText(String className, String elementID, int msToWait) throws Exception {
        Logger.logAction(String.format("Waiting for Element with ID '%s' to load", elementID));
        Date timeToWaitUntil = new Date(Calendar.getInstance().getTimeInMillis() + msToWait);


        //waiting for an element, retrying few times before we declare element not found.
        while (true) {
            try {
                driverWait = new WebDriverWait(getDriver(), AutomationData.WAIT_TIME_30S);
                WebElement desiredElement = findElementByClassAndText(className, elementID);
                driverWait.until(ExpectedConditions.visibilityOf(desiredElement));
                Logger.logComment(String.format("Found element with ID: %s", elementID));
                long msLoadTime = msToWait - (timeToWaitUntil.getTime() - new Date().getTime());
                Logger.logAction(String.format("Element(`%s`) loaded in %d ms. Moving on.", className, msLoadTime));
                break;
            } catch (Exception elementDidNotLoad) {
                if (new Date().after(timeToWaitUntil)) {
                    Logger.logWarning(String.format("Element(`%s`) didn't load in %d milliseconds. Throwing an exception now", elementID, msToWait));
                    throw new Exception(
                            String.format("Element(`%s`) did not load. This could have happened for a number of reasons. Usually, an error or " +
                                    "pop-up blocked the access to the screen. It's also possible the environment is down / encountering outages", elementID));
                }
            }
        }
    }


    /**
     * Wait for Element to load based on its .loc locator
     *
     * @param locator Locator of element from .loc
     * @throws Exception
     */
    public void waitForElementToLoadByLocator(String locator) throws Exception {
        waitForElementToLoadByLocator(locator, AutomationData.WAIT_TIME_60_MS);
    }

    /**
     * Wait for Element to load based on its .loc locator
     *
     * @param locator Locator of element from .loc
     * @throws Exception
     */
    public void waitForElementToLoadByLocatorAndClick(String locator) throws Exception {
        waitForElementToLoadByLocator(locator, AutomationData.WAIT_TIME_60_MS);
        findElementAndClickByXpath(locator);
    }

    /**
     * Waits for an element to load on screen
     *
     * @param locator Locator of element from .loc
     * @throws Exception
     */
    public void waitForElementToLoadByLocator(String locator, int msToWait) throws Exception {
        Logger.logAction(String.format("Waiting for Element with locator '%s' to load", locator));
        Date timeToWaitUntil = new Date(Calendar.getInstance().getTimeInMillis() + msToWait);

        //waiting for an element, retrying few times before we declare element not found.
        while (true) {
            try {
                driverWait = new WebDriverWait(getDriver(), AutomationData.WAIT_TIME_5S);
                QAFExtendedWebElement element = new QAFExtendedWebElement(locator);
                driverWait.until(ExpectedConditions.visibilityOf(element));
                Logger.logComment("VISIBLE WAIT: " + element.isEnabled());
                Logger.logComment(String.format("Found element with locator: %s", locator));
                long msLoadTime = msToWait - (timeToWaitUntil.getTime() - new Date().getTime());
                Logger.logAction(String.format("Element(`%s`) loaded in %d ms. Moving on.", locator, msLoadTime));
                break;
            } catch (Exception elementDidNotLoad) {
                refreshDOM();
                if (new Date().after(timeToWaitUntil)) {
                    Logger.logWarning(String.format("Element(`%s`) didn't load in %d milliseconds. Throwing an exception now", locator, msToWait));
                    throw new Exception(
                            String.format("Element(`%s`) did not load. This could have happened for a number of reasons. Usually, an error or " +
                                    "pop-up blocked the access to the screen. It's also possible the environment is down / encountering outages", locator));
                }
            }
        }
    }

    /**
     * Waits for an element to disappear from screen
     *
     * @param locator Locator of element provided
     * @throws Exception
     */
    public void waitForElementToDisappearByLocator(String locator, int secsToWait) throws Exception {
        Logger.logAction(String.format("Checking for the Element with locator '%s' disappear", locator));

        // Convert secs to ms
        int msToWait = secsToWait * 1000;

        // loop to wait for element to disappear
        Date timeToWaitUntil = new Date(Calendar.getInstance().getTimeInMillis() + (msToWait));
        while (true) {
            try {
                waitForPageToLoad();
                WebElement waitElement = findElementBy(By.xpath(locator));
                if (waitElement.isEnabled()) {
                    Logger.logWarning(String.format("Found Element by locator '%s', waiting for it to disappear", locator));
                } else {
                    throw new Exception(String.format("Element '%s' NOT displayed on screen", locator));
                }
            } catch (Exception ex) {
                long disappearTime = msToWait - (timeToWaitUntil.getTime() - new Date().getTime());
                Logger.logComment(String.format("Element '%s' no longer available on screen after '%s' ms", locator, disappearTime));
                break;
            }

            // Break if element still on screen after wait time.
            if (new Date().after(timeToWaitUntil)) {
                //printDOMtoLog();
                Logger.logWarning(String.format("Element(`%s`) still on screen after %d milliseconds and did NOT disappear. Throwing an exception now", locator, msToWait));
                break;
            }
        }
    }

    /**
     * Waits for an element to disappear from screen
     *
     * @param locator By Locator of element provided
     * @throws Exception
     */
    public void waitForElementToDisappearBy(By locator, int secsToWait) throws Exception {
        Logger.logAction(String.format("Checking for the Element with locator '%s' disappear", locator));

        // Convert secs to ms
        int msToWait = secsToWait * 1000;
        Date timeToWaitUntil = new Date(Calendar.getInstance().getTimeInMillis() + (msToWait));

        // loop to wait for element to disappear
        while (true) {
            try {
                WebElement waitElement = findElementBy(locator);

                // Check if element displayed on screen
                if (waitElement.isDisplayed()) {
                    Logger.logWarning(String.format("Found Element by locator '%s', waiting for it to disappear", locator));

                    // Break if element still on screen after wait time.
                    if (new Date().after(timeToWaitUntil)) {
                        //printDOMtoLog();
                        Logger.logWarning(String.format("Element(`%s`) still on screen after %d milliseconds and did NOT disappear. Throwing an exception now", locator, msToWait));
                        break;
                    }
                } else {
                    throw new Exception(String.format("Element '%s' NOT displayed on screen", locator));
                }
            } catch (Exception ex) {
                long disappearTime = msToWait - (timeToWaitUntil.getTime() - new Date().getTime());
                Logger.logComment(String.format("Element '%s' no longer available on screen after '%s' ms", locator, disappearTime));
                break;
            }
        }
    }

    /**
     * Select button by name
     *
     * @param buttonName - name of button to be selected
     * @throws Exception
     */
    public void selectButtonByName(String buttonName) throws Exception {
        Logger.logAction(String.format("Select Button by name: %s", buttonName));
        try {
            List<WebElement> buttons = getDriver().findElementsByClassName(CommonFunctionsMobile.buttonClassLocator);

            for (WebElement button : buttons) {
                if (button.getText().contains(buttonName)) {
                    // This DOM refresh is needed because we noticed sometimes the buttons were not being clicked even though they were found and visible.
                    refreshDOM();
                    button.click();
                    return;
                }
            }

        } catch (Exception e) {
            throw new Exception(String.format("Unable to find and select the given button (`%s`) and an error is thrown: (`%s`) ", buttonName, e.getMessage()));
        }
        throw new Exception(String.format("Unable to find or select button by name `%s`", buttonName));
    }

    /**
     * Scroll to button that matches expected button name and then select it.
     *
     * @param buttonName - name of button on screen
     * @throws Exception
     */
    protected void scrollAndSelectButtonByName(String buttonName) throws Exception {
        scrollToFindElementByLabel(buttonName);
        selectButtonByName(buttonName);
    }

    /**
     * Scroll to on screen text and select it
     *
     * @param onScreenText - on screen text to scroll to and select
     * @throws Exception
     */
    protected void scrollAndSelectTextByName(String onScreenText) throws Exception {
        scrollToFindElementByLabel(onScreenText);
        clickButtonByLabel(onScreenText);
    }

    /**
     * compare all the elements text displayed on screen matches with expected text
     *
     * @param elementList - List of elements to compare
     * @param actualList  - actual list of texts
     */
    public void compareElementTextsWithList(List<WebElement> elementList, List<Enum> actualList) {
        Logger.logAction("Compare list of elements text on the screen with expected list");

        for (int i = 0; i < elementList.size(); i++) {
            if (elementList.get(i).getText().equalsIgnoreCase(actualList.get(i).toString())) {
                Logger.logComment(String.format("Text from application: %s is matching with expected: %s", elementList.get(i).getText(), actualList.get(i).toString()));
            } else {
                Logger.logWarning(String.format("Text from application: %s is NOT matching with expected: %s", elementList.get(i).getText(), actualList.get(i).toString()));
            }
        }
    }

    /**
     * Split a string value based on given delimiter
     *
     * @param wholeString - given string value for split
     * @param delimiter   - delimiter to split
     * @return - substring of the whole string upon delimited
     */
    public String getPartialStringByDelimiterByIndex(String wholeString, String delimiter, int index) {
        String[] testString;
        testString = wholeString.split(delimiter);
        Logger.logComment(String.format("Complete String '%s' is split with character '%s' to return index '%d'. Value to return is '%s'", wholeString, delimiter, index, testString[index]));
        return testString[index];
    }

    /**
     * Get the WebElement for Button by Name
     *
     * @param buttonName name of button, can be partial i.e. contains
     * @return WebElement of button
     * @throws Exception
     */
    public WebElement getButtonElementByName(String buttonName) throws Exception {
        Logger.logAction(String.format("Select Button by name: %s", buttonName));
        try {
            List<WebElement> buttons = getDriver().findElementsByClassName(CommonFunctionsMobile.buttonClassLocator);

            for (WebElement button : buttons) {
                if (button.getText().contains(buttonName)) {
                    // This DOM refresh is needed because we noticed sometimes the buttons were not being clicked even though they were found and visible.
                    refreshDOM();
                    return button;
                }
            }

        } catch (Exception e) {
            throw new Exception(String.format("Unable to find and select the given button (`%s`) and an error is thrown: (`%s`) ", buttonName, e.getMessage()));
        }
        throw new Exception(String.format("Unable to find or select button by name `%s`", buttonName));
    }


    /**
     * Waits for an element to load on screen
     *
     * @param partialText partial text of element that needs to load
     * @throws Exception
     */
    public void waitForElementToLoadByClassNameAndPartialText(String className, String partialText, int msToWait) throws Exception {
        Logger.logAction(String.format("Waiting for Element with partial text '%s' to load", partialText));
        Date timeToWaitUntil = new Date(Calendar.getInstance().getTimeInMillis() + msToWait);

        //waiting for an element, retrying few times before we declare element not found.
        while (true) {
            try {
                driverWait = new WebDriverWait(getDriver(), AutomationData.WAIT_TIME_5S);
                WebElement desiredElement = findElementByClassNameAndPartialText(className, partialText);
                driverWait.until(ExpectedConditions.visibilityOf(desiredElement));
                Logger.logComment(String.format("Found element with partial text: %s", partialText));
                long msLoadTime = msToWait - (timeToWaitUntil.getTime() - new Date().getTime());
                Logger.logAction(String.format("Element(`%s`) loaded in %d ms. Moving on.", className, msLoadTime));
                break;
            } catch (Exception elementDidNotLoad) {
                if (new Date().after(timeToWaitUntil)) {
                    Logger.logWarning(String.format("Element(`%s`) didn't load in %d milliseconds. Throwing an exception now", partialText, msToWait));
                    throw new Exception(
                            String.format("Element(`%s`) did not load. This could have happened for a number of reasons. Usually, an error or " +
                                    "pop-up blocked the access to the screen. It's also possible the environment is down / encountering outages", partialText));
                }
            }
        }
    }

    /**
     * wait for presenceOfElementLocated By locator
     *
     * @param locator - By locator
     * @throws Exception
     * @waitingTime - waitingTime seconds
     **/
    public void waitForAnElementPresenceToBeLocatedBy(By locator, int waitingTime) throws Exception {
        Logger.logAction(String.format("Waiting for Element with locator '%s' to load", locator));
        long waitingTimeInMS = waitingTime * 1000;
        Date timeToWaitUntil = new Date(Calendar.getInstance().getTimeInMillis() + waitingTimeInMS);

        try {
            WebDriverWait wait = new WebDriverWait(getDriver(), waitingTime);
            wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            long loadTime = waitingTimeInMS - (timeToWaitUntil.getTime() - new Date().getTime());
            Logger.logStep(String.format("Element found by locator (`%s`) '%d' milliseconds", locator, loadTime));
        } catch (Exception e) {
            Logger.logWarning(String.format("Not Found Element by locator '%s', waiting for it to be located", locator));
        }

        if (new Date().after(timeToWaitUntil)) {
            Logger.logWarning(String.format("Element by locator (`%s`) didn't load in '%d' seconds. Throwing an exception now", locator, waitingTime));
            throw new Exception(String.format("Element by locator (`%s`) didn't load in '%d' seconds. Throwing an exception now", locator, waitingTime));
        }
    }

    /**
     * Wait for an element to be invisible. Can specify time to wait in seconds
     * @param locator By locator be invisible
     * @param waitingTimeInSecs time in seconds
     * @throws Exception
     */
    public void waitForAnElementInvisibilityLocatedBy(By locator, int waitingTimeInSecs) throws Exception {
        Logger.logAction(String.format("Waiting for Element with locator '%s' to be Invisible", locator));
        long waitingTimeInMS = waitingTimeInSecs * 1000;
        Date timeToWaitUntil = new Date(Calendar.getInstance().getTimeInMillis() + waitingTimeInMS);

        try {
            WebDriverWait wait = new WebDriverWait(getDriver(), waitingTimeInSecs);
            wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
            long loadTime = waitingTimeInMS - (timeToWaitUntil.getTime() - new Date().getTime());
            Logger.logStep(String.format("Element Invisible / Not Found by locator (`%s`) '%d' milliseconds", locator, loadTime));
        } catch (Exception e) {
            Logger.logWarning(String.format("Element by locator '%s', waiting for it to be located, expected to be Invisible", locator));
        }

        if (new Date().after(timeToWaitUntil)) {
            Logger.logWarning(String.format("Element by locator (`%s`) still Visible after '%d' seconds. Throwing an exception now", locator, waitingTimeInSecs));
            throw new Exception(String.format("Element by locator (`%s`) still Visible after '%d' seconds. Throwing an exception now", locator, waitingTimeInSecs));
        }
    }

    /**
     * To get the .loc element id / name / xpath / content-desc etc. Identifier of element
     *
     * @param loc - Locator from .loc file
     * @return Identifier of element in String format
     * @throws Exception
     */
    public String getLocatorLocName(String loc) throws Exception {
        return new QAFExtendedWebElement(loc).getId();
    }

    /**
     * To get the .loc element description.
     *
     * @param loc - Locator from .loc file
     * @return Description of element in String format
     * @throws Exception
     */
    public String getLocatorLocDescription(String loc) throws Exception {
        return new QAFExtendedWebElement(loc).getDescription();
    }

    /**
     * Gets the page Source of DOM of screen on device. Acts as a means to refresh DOM
     *
     * @return page Source of DOM of screen on device
     * @throws Exception
     */
    public String refreshDOM() throws Exception {
        return getDriver().getPageSource();
    }

    /**
     * Refresh browser page
     *
     * @throws Exception
     */
    public static void refreshPage() throws Exception {
        getDriver().navigate().refresh();
    }

    /**
     * Prints the page Source of DOM of screen on device
     *
     * @throws Exception
     */
    public void printDOMtoLog() throws Exception {
        Logger.logComment(String.format("DOM of current screen: %s", refreshDOM()));
    }

    /**
     * To enter text as in put
     *
     * @param elementLoc Locator as found in .loc file
     * @param text       input text
     * @return input WebElement
     * @throws Exception
     */
    public WebElement enterText(String elementLoc, String text) throws Exception {
        Logger.logAction(String.format("Enter text: %s", text));
        WebElement inputElement = findElementByXpath(elementLoc);
        inputElement.clear();
        inputElement.click();
        inputElement.clear();
        inputElement.sendKeys(text);
        return inputElement;
    }

    /**
     * To enter text as input on a WebElement
     *
     * @param inputElement WebElement of input element
     * @param text         input text
     * @throws Exception
     */
    public void enterText(WebElement inputElement, String text) throws Exception {
        Logger.logAction(String.format("Enter text: %s", text));
        inputElement.clear();
        inputElement.click();
        inputElement.clear();
        inputElement.sendKeys(text);
        if (inputElement.getText().length() >= text.length()) {
            Logger.logComment(String.format("Entered Text '%s'", inputElement.getText()));
        } else {
            Logger.logWarning(String.format("We were not able to find the entered text '%s' in element. Instead found '%s'", text, inputElement.getText()));
            throw new Exception(String.format("We were not able to find the entered text '%s' in element. Instead found '%s'", text, inputElement.getText()));
        }
    }

    /**
     * To enter text as input and verify. Retry few times if entered text does not match.
     *
     * @param element       locator xpath
     * @param text          text to enter
     * @param doVerifyInput flag to use. true if verify, false if do not verify
     * @return input WebElement
     * @throws Exception
     */
    public WebElement enterText(String element, String text, boolean doVerifyInput) throws Exception {
        WebElement inputElement = enterText(element, text);
        int retry = 0;
        if (doVerifyInput) {
            while (true) {
                if (inputElement.getText().equals(text)) {
                    Logger.logComment(String.format("Text entered matches: %s", text));
                    break;
                } else {
                    retry++;
                    inputElement = enterText(element, text);
                    Logger.logComment(String.format("Entered text does NOT match, entered '%s' but field value is '%s'", text, inputElement.getText()));
                }

                if (retry > AutomationData.RE_TRY_3) {
                    Logger.logWarning(String.format("Retried several times to enter text '%s' but field has value '%s'", text, inputElement.getText()));
                    throw new Exception(String.format("Retried several times to enter text '%s' but field has value '%s'", text, inputElement.getText()));
                }
            }
        }
        return inputElement;
    }

    /**
     * @param id   Locator ID
     * @param text input text
     * @throws Exception
     */
    public void enterTextByID(String id, String text) throws Exception {
        Logger.logAction(String.format("Finding Element with ID and Enter Text'%s'", id));
        WebElement element = findElementByID(id);
        element.clear();
        element.sendKeys(text);
    }

    /**
     * @param id   Locator ID
     * @param text input text
     * @throws Exception
     */
    public void enterTextByID(String id, String text, boolean slowInput) throws Exception {
        Logger.logAction(String.format("Finding Element with ID and Enter Text'%s'", id));
        if (slowInput) {
            WebElement element = findElementByID(id);
            element.clear();
            for (int i = 0; i < text.length(); i++) {
                element.sendKeys(String.valueOf(text.charAt(i)));
            }
        } else {
            enterTextByID(id, text);
        }
    }


    /**
     * To replace text as in put
     *
     * @param elementLoc Locator as found in .loc file
     * @param text       input text
     * @throws Exception
     */
    public void replaceText(String elementLoc, String text) throws Exception {
        Logger.logAction(String.format("Replace text: %s", text));
        WebElement inputElement = findElementByXpath(elementLoc);
        inputElement.click();
        inputElement.clear();
        inputElement.sendKeys(text);
    }

    /**
     * To clear text
     *
     * @param elementLoc Locator as found in .loc file
     * @throws Exception
     */
    public void clearText(String elementLoc) throws Exception {
        QAFExtendedWebElement element = findElementByLoc(elementLoc);
        element.clear();
    }

    /**
     * To clear text using ID
     *
     * @param elementID string value of ID
     * @throws Exception
     */
    public void clearTextByID(String elementID) throws Exception {
        WebElement element = findElementByID(elementID);
        element.clear();
    }

    /**
     * Finds element on screen with id.
     *
     * @param elementID - string value of id
     * @return - WebElement
     * @throws Exception if id not located on screen
     */
    public WebElement findElementByID(String elementID) throws Exception {
        Logger.logAction(String.format("Finding Element with ID '%s'", elementID));
        WebElement element;
        try {
            element = getDriver().findElement(By.id(elementID));
        } catch (Exception elementNotFound) {
            throw new Exception(String.format("Element with ID '%s' not found", elementID));
        }
        return element;
    }

    /**
     * Finds element on screen with ClassName.
     *
     * @param elementClass - string value of class
     * @return - WebElement
     * @throws Exception if id not located on screen
     */
    public WebElement findElementByClassName(String elementClass) throws Exception {
        Logger.logAction(String.format("Finding Element with className '%s'", elementClass));
        WebElement element;
        try {
            element = getDriver().findElement(By.className(elementClass));
        } catch (Exception elementNotFound) {
            throw new Exception(String.format("Element with className '%s' not found", elementClass));
        }
        return element;
    }

    /**
     * Finds element on screen with id and clicks it
     *
     * @param elementID element to be clicked.
     * @throws Exception if id not found
     */
    protected void findElementAndClickByID(String elementID) throws Exception {
        WebElement element = findElementByID(elementID);
        element.click();
    }

    /**
     * Find element by partial 'text' and click
     *
     * @param text text to match for element
     * @throws Exception
     */
    protected void findElementAndClickByText(String text) throws Exception {
        WebElement element = findElementByText(text);
        element.click();
    }

    /**
     * Find element by partial 'text' and return webelement
     *
     * @param text text to match for element
     * @return WebElement that matches with partial text
     * @throws Exception
     */
    protected WebElement findElementByText(String text) throws Exception {
        return findElementByText(text, AutomationData.WAIT_TIME_5_MS);
    }

    /**
     * Find element by partial 'text' and return webelement
     *
     * @param text     text to match for element
     * @param msToWait - wait time in milli second
     * @return WebElement that matches with partial text
     * @throws Exception
     */
    protected WebElement findElementByText(String text, int msToWait) throws Exception {
        String locator;
        if (isMobileDevice()) {
            locator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, text);
        } else if (isOLB() || isMWebOnComputer() || isWeb()) {
            locator = String.format("//*[contains(text(),'%s')]", text);
        } else {
            throw new Exception(String.format("Platform '%s' NOT recognized to find element and click by text '%s'", getPlatform(), text));
        }

        WebElement element = findElementByXpath(locator, msToWait);
        return element;
    }

    /**
     * Find element by partial 'innerText' and return webelement
     *
     * @param text text to match for element
     * @return WebElement that matches with partial text
     * @throws Exception
     */
    protected WebElement findElementByInnerText(String text) throws Exception {
        String locator;
        if (isMobileDevice()) {
            locator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, text);
        } else if (isOLB() || isMWebOnComputer() || isWeb()) {
            locator = String.format("//*[text()[contains(., \"%s\")]]", text);
        } else {
            throw new Exception(String.format("Platform '%s' NOT recognized to find element and click by text '%s'", getPlatform(), text));
        }

        WebElement element = findElementByXpath(locator, AutomationData.WAIT_TIME_5_MS);
        return element;
    }

    /**
     * Finds element on screen with xpath.
     *
     * @param elementXpath - string value of xpath
     * @return - WebElement
     * @throws Exception if xpath not located on screen
     */
    public WebElement findElementByXpath(String elementXpath) throws Exception {
        Logger.logAction(String.format("Finding Element with xpath '%s'", elementXpath));
        WebElement element;
        waitForElementToLoadByLocator(elementXpath);
        try {
            element = getDriver().findElement(By.xpath(elementXpath));
        } catch (Exception elementNotFound) {
            throw new Exception(String.format("Element with xpath '%s' not found", elementXpath));
        }
        return element;
    }


    /**
     * Finds element on screen with xpath and specify wait time for element to load
     *
     * @param elementXpath - - string value of xpath
     * @param msToWait     - wait time in milli second
     * @return - WebElement
     * @throws Exception
     */
    public WebElement findElementByXpath(String elementXpath, int msToWait) throws Exception {
        Logger.logAction(String.format("Finding Element with xpath '%s'", elementXpath));
        WebElement element;
        waitForElementToLoadByLocator(elementXpath, msToWait);
        try {
            element = getDriver().findElement(By.xpath(elementXpath));
        } catch (Exception elementNotFound) {
            throw new Exception(String.format("Element with xpath '%s' not found", elementXpath));
        }
        return element;
    }

    /**
     * Finds element on screen with ID and specify wait time for element to load
     *
     * @param elementID - - string value of ID
     * @param msToWait  - wait time in milli second
     * @return - WebElement
     * @throws Exception
     */
    public WebElement findElementByID(String elementID, int msToWait) throws Exception {
        Logger.logAction(String.format("Finding Element with ID '%s'", elementID));
        WebElement element;
        waitForElementToLoadByID(elementID, msToWait);
        try {
            element = getDriver().findElement(By.id(elementID));
        } catch (Exception elementNotFound) {
            throw new Exception(String.format("Element with xpath '%s' not found", elementID));
        }
        return element;
    }

    /**
     * Finds element on screen with Locator from Loc file.
     *
     * @param elementLoc - locator from loc file
     * @return - WebElement
     * @throws Exception if id not located on screen
     */
    public QAFExtendedWebElement findElementByLoc(String elementLoc) throws Exception {
        Logger.logAction(String.format("Finding Element with Loc '%s'", elementLoc));
        QAFExtendedWebElement element;
        try {
            element = new QAFExtendedWebElement(elementLoc);
            if (element.isEnabled()) {
                Logger.logComment(String.format("Element by Loc file found: %s", elementLoc));
            }
        } catch (Exception elementNotFound) {
            printDOMtoLog();
            throw new Exception(String.format("Element with Loc '%s' not found", elementLoc));
        }
        return element;
    }

    /**
     * Check if Element declared in Loc file isPresent() or not.
     *
     * @param elementLoc - locator from Loc file.
     * @return true if isPresent() else false
     * @throws Exception
     */
    public boolean isElementByLocatorPresent(String elementLoc) throws Exception {
        Logger.logAction(String.format("Checking Element with Loc is present '%s'", elementLoc));

        try {
            return findElementByLoc(elementLoc).isPresent() && findElementByLoc(elementLoc).isDisplayed();
        } catch (Exception elementNotFound) {
            Logger.logComment(String.format("Loc file element '%s' not found", elementLoc));
            return false;
        }
    }

    /**
     * Finds element on screen with Locator from Loc file and clicks it
     *
     * @param elementLoc locator from loc file
     * @throws Exception if id not found
     */
    protected void findElementAndClickByLoc(String elementLoc) throws Exception {
        QAFExtendedWebElement element = findElementByLoc(elementLoc);
        waitForElementToLoadByLocator(elementLoc);
        if (element.isEnabled()) {
            Logger.logComment(String.format("Element '%s' is enabled", elementLoc));
            element.isEnabled();
            element.click();
        } else {
            throw new Exception(String.format("Element with Loc '%s' not enabled", elementLoc));
        }
    }

    /**
     * Find an element using its classname and text
     *
     * @param className   - class name of element
     * @param elementText - text of element
     * @return - WebElement
     * @throws Exception if no elements found
     */
    protected WebElement findElementByClassAndText(String className, String elementText) throws Exception {
        List<WebElement> elementList = getDriver().findElementsByClassName(className);

        for (WebElement element : elementList) {
            if (element.getText().contains(elementText)) {
                return element;
            }
        }
        throw new Exception(String.format("Element with classname '%s' and text '%s' not found", className, elementText));
    }

    /**
     * Check if element exists by
     *
     * @return - true if element exists else false
     * @throws Exception
     */
    public boolean isElementExists(By by) throws Exception {
        try {
            findElementBy(by);
            return true;
        } catch (Exception exp) {
            Logger.logWarning(String.format("Element with by not found: %s", by.toString()));
            return false;
        }
    }

    /**
     * Check if element exists by xpath
     *
     * @param elementXpath - xpath of element
     * @return - true if element exists else false
     * @throws Exception
     */
    public boolean isElementExistsByXpath(String elementXpath) throws Exception {
        try {
            findElementByXpath(elementXpath);
            return true;
        } catch (Exception exp) {
            Logger.logWarning(String.format("Element with xPath not found: %s", elementXpath));
            return false;
        }
    }

    /**
     * Check if an element exists on screen
     *
     * @param elementXpath - xpath expression of the element
     * @return - return true if element exists otherwise false
     * @throws Exception
     */
    public static boolean isElementExistsOnScreenByXpath(String elementXpath) throws Exception {
        Logger.logAction(String.format("Check if Element with xpath '%s' is present on screen", elementXpath));
        try {
            WebDriverWait wait = new WebDriverWait(getDriver(), AutomationData.WAIT_TIME_5S);
            wait.until(ExpectedConditions.visibilityOf(getDriver().findElement(By.xpath(elementXpath))));
            return true;
        } catch (Exception exp) {
            Logger.logWarning(String.format("Element with xPath not found: %s", elementXpath));
            return false;
        }
    }

    /**
     * Check if an element exists on screen
     *
     * @param elementID - ID of the element
     * @return - return true if element exists otherwise false
     * @throws Exception
     */
    public boolean isElementExistsOnScreenByID(String elementID) throws Exception {
        Logger.logAction(String.format("Check if Element with ID '%s' is present on screen", elementID));
        try {
            WebDriverWait wait = new WebDriverWait(getDriver(), AutomationData.WAIT_TIME_30S);
            wait.until(ExpectedConditions.visibilityOf(getDriver().findElement(By.id(elementID))));
            return true;
        } catch (Exception exp) {
            Logger.logWarning(String.format("Element with ID not found: %s", elementID));
            return false;
        }
    }

    /**
     * Check if an element exists on screen
     *
     * @param locator    - By locator of element
     * @param secsToWait - seconds to wait
     * @return - return true if element exists otherwise false
     */
    public boolean isElementExistsOnScreenBy(By locator, int secsToWait) {
        Logger.logAction(String.format("Check if Element with locator '%s' is present on screen", locator));
        try {
            waitForElementToPresentAndDisplayed(locator, secsToWait);
            return true;
        } catch (Exception exp) {
            Logger.logWarning(String.format("Element with locator %s not found: ", locator));
            return false;
        }
    }

    /**
     * Check if an element exists on screen
     *
     * @param locator - By locator of element
     * @return - return true if element exists otherwise false
     */
    public boolean isElementExistsOnScreenBy(By locator) {
        return isElementExistsOnScreenBy(locator, AutomationData.WAIT_TIME_5S);
    }

    /**
     * Check if an element exists in dom
     *
     * @param locator    - By locator of element
     * @param secsToWait - seconds to wait
     * @return - return true if element exists otherwise false
     */
    public boolean isElementExistsInDomBy(By locator, int secsToWait) {
        Logger.logAction(String.format("Check if Element with locator '%s' is present in dom.", locator));
        try {
            waitForAnElementPresenceToBeLocatedBy(locator, secsToWait);
            return true;
        } catch (Exception exp) {
            Logger.logWarning(String.format("Element with locator %s not found in dom.", locator));
            return false;
        }
    }

    /**
     * Check if an element exists in dom
     *
     * @param locator - By locator of element
     * @return - return true if element exists otherwise false
     */
    public boolean isElementExistsInDomBy(By locator) {
        return isElementExistsOnScreenBy(locator, AutomationData.WAIT_TIME_60S);
    }

    /**
     * Check if element exists by xpath
     *
     * @param elementXpath - xpath of element
     * @param timeToWait   - custom wait time to wait for element
     * @return - true if element exists else false
     */
    public boolean isElementExistsByXpath(String elementXpath, int timeToWait) {
        try {
            findElementByXpath(elementXpath, timeToWait);
            return true;
        } catch (Exception exp) {
            Logger.logWarning(String.format("Element with xPath not found: %s", elementXpath));
            return false;
        }
    }

    /**
     * Check if element exists by
     *
     * @param by         - By of element
     * @param timeToWait - custom wait time to wait for element
     * @return - true if element exists else false
     * @throws Exception
     */
    public boolean isElementExists(By by, boolean isActive, int timeToWait) throws Exception {
        try {
            findElementByAndTime(by, isActive, timeToWait);
            return true;
        } catch (Exception exp) {
            Logger.logWarning(String.format("Element with by not found: %s", by.toString()));
            return false;
        }
    }

    /**
     * Check if element exists by ID
     *
     * @param elementID  - ID of element
     * @param timeToWait - custom wait time to wait for element
     * @return - true if element exists else false
     */
    public boolean isElementExistsByID(String elementID, int timeToWait) {
        try {
            findElementByID(elementID, timeToWait);
            return true;
        } catch (Exception exp) {
            Logger.logWarning(String.format("Element with ID not found: %s", elementID));
            return false;
        }
    }

    /**
     * Verify if element with given class name and text exists on the screen
     *
     * @param className - class name of the element to verify
     * @param text      - element text displays on the screen
     * @return - True if element exists else false
     * @throws Exception
     */
    public boolean isElementExistsOnScreenByClassNameAndText(String className, String text) throws Exception {
        Logger.logAction(String.format("Verify if element with class name: %s and text: %s exists", className, text));
        boolean found = false;
        try {
            List<WebElement> elements = getDriver().findElementsByClassName(className);
            if (elements.size() > 0) {
                for (WebElement element : elements) {
                    if (element.getText().contains(text)) {
                        found = true;
                        break;
                    }
                }
            } else {
                throw new Exception(String.format("Requested element with class name '%s' And text: %s is not found on screen", className, text));
            }
        } catch (Exception e) {
            throw new Exception(String.format("Unable to get text for element with Classname:%s and text:%s = Check if element displayed on screen by given text", className, text));
        }
        return found;
    }

    /**
     * Verify Element ID has expected text
     *
     * @param id           element ID
     * @param expectedText expected text
     * @throws Exception
     */
    protected void verifyElementIDHasText(String id, String expectedText) throws Exception {
        Logger.logAction(String.format("Verify Page element ID '%s' has text '%s' ", id, expectedText));
        String onScreenText = findElementByID(id).getText();
        Assert.assertEquals(onScreenText, expectedText, String.format("On Screen text '%s' does NOT match with expected test '%s'", onScreenText, expectedText));
    }

    /**
     * Verify Element ID has expected text
     *
     * @param id          element ID
     * @param partialText partial expected text
     * @throws Exception
     */
    protected void verifyElementIDContainsPartialText(String id, String partialText) throws Exception {
        Logger.logAction(String.format("Verify Page element ID '%s' contains partial text '%s' ", id, partialText));
        String onScreenText = findElementByID(id).getText();
        Assert.assertTrue(onScreenText.contains(partialText), String.format("On Screen text '%s' does NOT match with expected partial text '%s'", onScreenText, partialText));
    }

    /**
     * Verify value of Element by ID is Empty
     *
     * @param id element ID
     * @throws Exception
     */
    protected void verifyValueOfElementIsEmptyByID(String id) throws Exception {
        Logger.logAction(String.format("Verify Page element ID '%s' is empty ", id));
        String fieldValue = getElementTextByID(id);
        Assert.assertTrue(fieldValue.isEmpty(), String.format("This field element ID '%s' is not empty. Value present in the filed is: '%s'", id, fieldValue));
    }

    /**
     * Verify Element Xpath has expected text
     *
     * @param xpath        element xpath
     * @param expectedText expected text
     * @throws Exception
     */
    protected void verifyElementXpathHasText(String xpath, String expectedText) throws Exception {
        Logger.logAction(String.format("Verify Page element xpath '%s' has text '%s' ", xpath, expectedText));
        String onScreenText = findElementByXpath(xpath).getText();
        Assert.assertEquals(onScreenText, expectedText, String.format("On Screen text '%s' does NOT match with expected text '%s'", onScreenText, expectedText));
    }

    /**
     * Verify Element Xpath has expected text
     *
     * @param xpath       element xpath
     * @param partialText partial expected text
     * @throws Exception
     */
    protected void verifyElementXpathContainsPartialText(String xpath, String partialText) throws Exception {
        Logger.logAction(String.format("Verify Page element xpath '%s' contains partial text '%s' ", xpath, partialText));
        String onScreenText = findElementByXpath(xpath).getText();
        Assert.assertTrue(onScreenText.contains(partialText), String.format("On Screen text '%s' does NOT match with expected partial text '%s'", onScreenText, partialText));
    }

    /**
     * Verify email format
     *
     * @param email email ID
     * @throws Exception
     */
    protected void verifyEmailFormat(String email) throws Exception {
        Logger.logAction(String.format("Verify email format for '%s'", email));
        String regex = "^[a-zA-Z0-9_!#$%&’*+/=?`{|}~^.-]+@[a-zA-Z0-9.-]+$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(email);
        Assert.assertTrue(matcher.matches(), String.format("Value of email format is Incorrect - %s", email));
    }

    /**
     * Find and click an element using classname and text
     *
     * @param className   - class name of element
     * @param elementText - text of element
     * @throws Exception if no elements found
     */
    protected void findAndClickElementByClassAndText(String className, String elementText) throws Exception {
        WebElement element = findElementByClassAndText(className, elementText);
        element.click();
    }

    /**
     * Find an element using its id and text
     *
     * @param id          - id of element
     * @param elementText - text of element
     * @return - WebElement
     * @throws Exception if no elements found
     */
    protected WebElement findElementByIDAndText(String id, String elementText) throws Exception {
        List<WebElement> elementList = getDriver().findElementsById(id);

        for (WebElement element : elementList) {
            if (element.getText().contains(elementText)) {
                return element;
            }
        }
        throw new Exception(String.format("Element with classname '%s' and text '%s' not found", id, elementText));
    }

    /**
     * Find and click an element using id and text
     *
     * @param id          - id of element
     * @param elementText - text of element
     * @throws Exception if no elements found
     */
    protected void findAndClickElementByIDAndText(String id, String elementText) throws Exception {
        WebElement element = findElementByClassAndText(id, elementText);
        element.click();
    }


    /**
     * Finds element on screen with link text.
     *
     * @param elementLinkText - string value of link text
     * @return - WebElement
     * @throws Exception if link text not located on screen
     */
    protected WebElement findElementByLinkText(String elementLinkText) throws Exception {
        Logger.logAction(String.format("Finding Element with Link Text '%s'", elementLinkText));
        WebElement element;
        try {
            element = getDriver().findElement(By.cssSelector(elementLinkText));
        } catch (Exception elementNotFound) {
            throw new Exception(String.format("Element with Link Text '%s' not found", elementLinkText));
        }
        return element;
    }

    /**
     * Find element by xpath for the specified text
     *
     * @param text text of element to be found
     * @throws Exception
     */
    public void findAndClickElementWithXpathUsingText(String text) throws Exception {
        Logger.logAction(String.format("Select element with the text: %s", text));
        String xpath = String.format("//*[contains(text(),'%s')]", text);
        clickElementByXPath(xpath);
    }

    /**
     * When provided element locator, return element text displayed on the screen
     *
     * @param elementLocator - element locator
     * @return - gets text of element
     * @throws Exception
     */
    public String getElementText(String elementLocator) throws Exception {
        return findElementByXpath(elementLocator).getText();
    }

    /**
     * Get Web element text by given xpath
     *
     * @param xpath - xpath of the element to read text
     * @return - returns element text
     * @throws Exception
     */
    protected String getElementTextByXPath(String xpath) throws Exception {
        Logger.logAction(String.format("Get Web element text by xpath '%s'", xpath));
        String elementText;
        try {
            elementText = getDriver().findElement(By.xpath(xpath)).getText();
        } catch (Exception elementNotFound) {
            throw new Exception(String.format("Element with xpath Text '%s' not found", xpath));
        }
        return elementText;
    }

    /**
     * Get Web element text by given ID
     *
     * @param id - id of the element to read text
     * @return - returns element text
     * @throws Exception
     */
    protected String getElementTextByID(String id) throws Exception {
        Logger.logAction(String.format("Get Web element text by ID '%s'", id));
        String elementText;
        try {
            elementText = getDriver().findElement(By.id(id)).getText();
        } catch (Exception elementNotFound) {
            throw new Exception(String.format("Element with id '%s' not found", id));
        }
        return elementText;
    }

    /**
     * Get Web element value by given ID
     *
     * @param id - id of the element to read value
     * @return - returns element attribute value
     * @throws Exception
     */
    protected String getElementValueByID(String id) throws Exception {
        Logger.logAction(String.format("Get Web element attribute value by ID '%s'", id));
        return getElementAttributeValueByID(id, "value");
    }

    /**
     * Get Web element attribute value by given ID
     *
     * @param id        element id
     * @param attribute attribute whose value is needed
     * @return attribute value for that element
     * @throws Exception
     */
    protected String getElementAttributeValueByID(String id, String attribute) throws Exception {
        Logger.logAction(String.format("Get Web element attribute '%s' by ID '%s'", attribute, id));
        String attributeValue;
        try {
            attributeValue = getDriver().findElement(By.id(id)).getAttribute(attribute);
        } catch (Exception elementNotFound) {
            throw new Exception(String.format("Element with id '%s' not found", id));
        }
        return attributeValue;
    }

    /**
     * Get Web element attribute value by given ID
     *
     * @param locator    - locator
     * @param attribute  attribute whose value is needed
     * @param secsToWait
     * @return attribute value for that element
     * @throws Exception
     */
    protected String getElementAttributeValueByAndTime(By locator, String attribute, int secsToWait) throws Exception {
        waitForElementToLoadBy(locator, secsToWait);
        Logger.logAction(String.format("Get Web element attribute '%s' by locator '%s'", attribute, locator));
        String attributeValue;
        try {
            attributeValue = getDriver().findElement(locator).getAttribute(attribute);
        } catch (Exception elementNotFound) {
            throw new Exception(String.format("Attribute '%s' for Element with locator '%s' was not found", attribute, locator));
        }
        return attributeValue;
    }

    /**
     * Click on mobile element by given xpath
     *
     * @param xpath - xpath expression of the element
     * @throws Exception
     */
    protected void clickElementByXPath(String xpath) throws Exception {
        Logger.logAction(String.format("click on Web element by xpath '%s'", xpath));
        clickElementByXPath(xpath, AutomationData.WAIT_TIME_10S);
    }

    /**
     * Wait for element to load and Click on Element by Xpath
     *
     * @param xpath     xpath
     * @param timeInSec time in seconds to wait for element to be visible
     * @throws Exception
     */
    protected void clickElementByXPath(String xpath, int timeInSec) throws Exception {
        clickElementBy(By.xpath(xpath), timeInSec);
    }

    /**
     * Wait for element to load and Click on Element by
     *
     * @param by        by
     * @param timeInSec time in seconds to wait for element to be visible
     * @throws Exception
     */
    protected void clickElementBy(By by, int timeInSec) throws Exception {
        Logger.logAction(String.format("Wait for Element for Max '%s' sec click on Web element by xpath '%s'", timeInSec, by.toString()));
        try {
            WebElement element = (new WebDriverWait(getDriver(), timeInSec))
                    .until(ExpectedConditions.elementToBeClickable(by));
            element.click();
            Logger.logComment(String.format("Element found and clicked - %s", by.toString()));
        } catch (Exception elementNotFound) {
            throw new Exception(String.format("Element with xpath '%s' not found", by.toString()));
        }
    }

    /**
     * Finds element on screen with link text and clicks it
     *
     * @param elementLinkText element with link text to be clicked.
     * @throws Exception if link text not found
     */
    protected void findElementAndClickByLinkText(String elementLinkText) throws Exception {
        WebElement element = findElementByLinkText(elementLinkText);
        element.click();
    }

    /**
     * Select element by it's Class name and Index
     *
     * @param className - Class name of the requested element
     * @param index     - Index of the requested element
     * @throws Exception
     */
    public void findElementAndClickByClassNameAndIndex(String className, int index) throws Exception {
        Logger.logAction(String.format("Selecting element by given Class Name: %s and index: %s", className, index));
        List<WebElement> elementList = getDriver().findElementsByClassName(className);
        if (elementList.size() < index) {
            throw new Exception(String.format("Requested element with class name '%s' And Index: %s is not found on screen", className, index));
        }
        elementList.get(index).click();
        Logger.logComment(String.format("Element with class name '%s' And Index: %s is selected successfully", className, index));
    }

    /**
     * Enter text in an input edit box, and can slow down speed in case the sendKeys() method sends jumbled characters
     *
     * @param element     - Webelement that needs to enter text
     * @param text        - sting input
     * @param isSlowInput - flag if true slows down text input character by character, if false then uses sendKeys
     */
    public static void enterText(WebElement element, String text, boolean isSlowInput) throws Exception {
        if (isSlowInput) {
            String ADB_SEND_TEXT_COMMAND = "adb shell input text %s";

            for (char singleCharacter : text.toCharArray()) {
                runCMD(String.format(ADB_SEND_TEXT_COMMAND, singleCharacter));
            }
        } else {
            element.sendKeys(text);
        }
    }

    /**
     * By Element by. Gets only the 1st displayed element
     *
     * @param by - element by
     * @return WebElement
     * @throws Exception
     */
    protected WebElement findElementBy(By by) throws Exception {
        Logger.logAction(String.format("Find Element By: %s", by.toString()));
        WebElement foundElement;

        // Find all elements By locator and return only the 1st element that isDisplayed() on screen
        List<WebElement> allElements = findElementsBy(by);
        for (WebElement element : allElements) {
            if (element.isDisplayed()) {
                foundElement = element;
                Logger.logComment(String.format("Found Element - %s : isDisplayed() - %s", by, foundElement.isDisplayed()));
                return foundElement;
            }
        }

        // Get the element even if NOT displayed
        foundElement = getDriver().findElement(by);
        Logger.logComment(String.format("Found Element - %s : isDisplayed() - %s", by, foundElement.isDisplayed()));
        return foundElement;
    }

    /**
     * Find Elements By
     *
     * @param by - element by
     * @return list of elements
     * @throws Exception
     */
    protected List<WebElement> findElementsBy(By by) throws Exception {
        Logger.logAction(String.format("Find Elements By: %s", by.toString()));
        return getDriver().findElements(by);
    }

    /**
     * Find Element By Index From Collection
     *
     * @param by
     * @param index
     * @return
     * @throws Exception
     */
    protected WebElement findElementByIndex(By by, int index) throws Exception {
        return findElementsBy(by).get(index);
    }

    /**
     * Selecting element by Class Name
     *
     * @param className - class type of element
     * @return
     * @throws Exception
     */
    public List<WebElement> findElementsByClassName(String className) throws Exception {
        return getDriver().findElementsByClassName(className);
    }

    /**
     * Wrapper - find and return WebElement based on locator waiting for waitingTime
     *
     * @param locator
     * @param secsWaitingTime
     * @return WebElement
     * @throws Exception
     */
    public WebElement findElementByAndTime(By locator, int secsWaitingTime) throws Exception {
        Logger.logAction(String.format("Select chained elements with locator '%s'", locator.toString()));
        WebElement element;
        List<WebElement> activeElements;
        WebDriverWait wait = null;
        try {
            wait = new WebDriverWait(getDriver(), secsWaitingTime);
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
            List<WebElement> elements = getDriver().findElements(locator);
            activeElements = elements
                    .stream()
                    .filter(activeElement -> activeElement.isDisplayed())
                    .collect(Collectors.toList());

            if (activeElements.size() > 1) {
                Logger.logWarning(String.format("More Elements with locator '%s' are active on screen. Returning first one ", locator));
            }
            if (activeElements.size() == 0) {
                Logger.logWarning(String.format("No Elements with locator '%s' are active on screen. Returning empty List ", locator));
            }
            return activeElements.get(0);
        } catch (Exception e) {
            Logger.logWarning(String.format("Element(s) '%s' NOT displayed on screen ", locator));
            throw new RuntimeException("findElementByAndTime exception : " + e);
        }
    }

    /**
     * Wrapper - find and return WebElement based on locator waiting for waitingTime
     *
     * @param locator
     * @param isActive
     * @param secsWaitingTime
     * @return WebElement
     * @throws Exception
     */
    public WebElement findElementByAndTime(By locator, boolean isActive, int secsWaitingTime) throws Exception {
        Logger.logAction(String.format("Select chained elements with locator '%s'", locator.toString()));
        List<WebElement> activeElements;
        WebDriverWait wait = null;
        if (isActive) {
            try {
                wait = new WebDriverWait(getDriver(), secsWaitingTime);
                wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
                List<WebElement> elements = getDriver().findElements(locator);
                activeElements = elements
                        .stream()
                        .filter(activeElement -> activeElement.isDisplayed())
                        .collect(Collectors.toList());

                if (activeElements.size() > 1) {
                    Logger.logWarning(String.format("More Elements with locator '%s' are active on screen. Returning first one ", locator));
                }
                if (activeElements.size() == 0) {
                    Logger.logWarning(String.format("No Elements with locator '%s' are active on screen. Returning empty List ", locator));
                }
                return activeElements.get(0);
            } catch (Exception e) {
                Logger.logWarning(String.format("Element(s) '%s' NOT displayed on screen ", locator));
                throw new RuntimeException("findElementByAndTime exception : " + e);
            }
        } else {
            try {
                wait = new WebDriverWait(getDriver(), secsWaitingTime);
                wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
                List<WebElement> elements = getDriver().findElements(locator);

                if (elements.size() > 1) {
                    Logger.logWarning(String.format("More Elements with locator '%s' are available. Returning first one ", locator));
                }
                if (elements.size() == 0) {
                    Logger.logWarning(String.format("No Elements with locator '%s' are available on screen. Returning empty List ", locator));
                }
                return elements.get(0);
            } catch (Exception e) {
                Logger.logWarning(String.format("Element(s) '%s' NOT displayed on screen ", locator));
                throw new RuntimeException("findElementByAndTime exception : " + e);
            }
        }
    }

    /**
     * find and return WebElement based on class name and text
     *
     * @param className
     * @param partialText
     * @return
     * @throws Exception
     */
    public WebElement findElementByClassNameAndPartialText(String className, String partialText) throws Exception {
        List<WebElement> possibleElements = findElementsByClassName(className);

        for (WebElement element : possibleElements) {
            if (element.getText().contains(partialText)) {
                return element;
            }
        }
        return null;
    }

    /**
     * Enter text to input box by it's label
     *
     * @param label
     * @param text
     * @throws Exception
     */
    public void enterTextboxByLabel(String label, String text) throws Exception {
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("label", label);
        parameters.put("timeout", 2);
        try {
            parameters.put("text", text);
            // Tries to enter the value in locator for 3 times , if not exception is thrown
            for (int i = 0; i < AutomationData.RE_TRY_3; i++) {
                DriverUtils.getDriver().executeScript("mobile:edit-text:set", parameters);
                if (isElementExistsOnScreenByText(text)) {
                    break;
                }
            }
        } catch (Exception elementNotFound) {
            throw new Exception(String.format("Element text not found for : %s", parameters));
        }
    }

    /**
     * get field value by it's class name and Index
     *
     * @param className - Class name of the field
     * @param index     - index of the field
     * @return - return field value
     * @throws Exception
     */
    public String getFieldValueByClassNameAndIndex(String className, int index) throws Exception {
        String textValue;
        List<WebElement> listOfEdits = findElementsByClassName(className);
        System.out.println(String.format("total type of %s  elements on screen are - %s: ", className, listOfEdits.size()));
        try {
            textValue = listOfEdits.get(index - 1).getText();
        } catch (Exception e) {
            throw new Exception(String.format("Unable to get text for element with Classname:%s and Index:%s = Check if element displayed on screen by given index", className, index));
        }
        return textValue;
    }

    /**
     * return element from component using By locator with specific text
     *
     * @param locator -  locator
     * @throws Exception
     **/
    public WebElement getElementByAndText(By locator, String strText, int secsToTimeOut) throws Exception {
        Logger.logAction(String.format("Select elements with locator '%s' and text '%s'", locator.toString(), strText));
        List<WebElement> elements;
        WebDriverWait wait = null;
        try {
            wait = new WebDriverWait(getDriver(), secsToTimeOut);
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
            elements = getDriver().findElements(locator);
            for (WebElement elem : elements) {
                if (elem.getAttribute("innerText").contains(strText)) {
                    scrollToElement(elem);
                    if (elem.isDisplayed() && elem.isEnabled())
                        return elem;
                }
            }
        } catch (Exception elementNotFound) {
            throw new Exception(String.format("Element with locator '%s' and text '%s' not found", locator.toString(), strText));
        }
        return null;
    }

    /**
     * list of elements from components ChainedBy
     *
     * @param parentLocator
     * @param childLocator
     * @param secsToTimeOut
     * @return
     * @throws Exception
     */
    public List<WebElement> getElementsChainedByAndTime(By parentLocator, By childLocator, int secsToTimeOut) throws Exception {
        Logger.logAction(String.format("Select chained elements with locator '%s' and sibling locator '%s'", parentLocator.toString(), childLocator.toString()));
        List<WebElement> elements;
        List<WebElement> activeElements;
        WebDriverWait wait = null;
        try {
            wait = new WebDriverWait(getDriver(), secsToTimeOut);
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(parentLocator));
            elements = getDriver().findElements(new ByChained(parentLocator, childLocator));
            activeElements = elements
                    .stream()
                    .filter(element -> element.isDisplayed())
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new Exception(String.format("Elements with locator '%s' and sibling locator '%s' not found", parentLocator.toString(), childLocator.toString()));
        }
        return activeElements;
    }

    /**
     * element from component ChainedBy
     *
     * @param parentLocator,childLocator - locator
     * @param secsToTimeout
     * @return WebElement
     * @throws Exception
     **/
    public WebElement getElementChainedByAndTime(By parentLocator, By childLocator, int secsToTimeout) throws Exception {
        return getElementChainedByAndTime(parentLocator, childLocator, secsToTimeout, true);
    }

    /**
     * element from component ChainedBy
     * @param parentLocator
     * @param childLocator
     * @param secsToTimeout
     * @param isDisplayed
     * @return WebElement
     * @throws Exception
     */
    public WebElement getElementChainedByAndTime(By parentLocator, By childLocator, int secsToTimeout, boolean isDisplayed) throws Exception {
        Logger.logAction(String.format("Select chained elements with locator '%s' and child locator '%s'", parentLocator.toString(), childLocator.toString()));
        try {
            new WebDriverWait(getDriver(), secsToTimeout)
                    .until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                            new ByChained(parentLocator, childLocator)));

            List<WebElement> activeElements = isDisplayed ?
                    getDriver().findElements(new ByChained(parentLocator, childLocator))
                            .stream()
                            .filter(WebElement::isDisplayed)
                            .collect(Collectors.toList()) :
                    getDriver().findElements(new ByChained(parentLocator, childLocator));

            if (activeElements.size() > 1) {
                Logger.logWarning(String.format("More Elements with locator '%s' are active on screen. Returning first one ", childLocator));
            }
            if (activeElements.size() == 0) {
                Logger.logWarning(String.format("No Elements with locator '%s' are active on screen. Returning empty List ", childLocator));
            }
            return activeElements.get(0);
        } catch (Exception e) {
            Logger.logWarning(String.format("Element(s) '%s' NOT displayed on screen ", childLocator));
            throw e;
        }
    }

    /**
     * getText from links and return an ArrayList of element text. (one or multiple)
     *
     * @param xpathSelector - xpath locator
     * @throws Exception
     **/
    public List<String> getTextFromWebElementsByXpath(String xpathSelector) throws Exception {
        Logger.logAction(String.format("Get List of Web elements text by xpathSelector '%s'", xpathSelector));
        waitForElementToLoadBy(By.xpath(xpathSelector), AutomationData.WAIT_TIME_30S);
        List<String> elementsName = new ArrayList<>();
        try {
            List<WebElement> elements = getDriver().findElements(By.xpath(xpathSelector));
            for (WebElement elem : elements) {
                elementsName.add(elem.getText());
            }
            ;
        } catch (Exception elementNotFound) {
            throw new Exception(String.format("Elements with xpathSelector '%s' not found", xpathSelector));
        }
        return elementsName;
    }

    /**
     * getAttribute from element and return a String
     *
     * @param xpathSelector - xpath locator
     * @throws Exception
     **/
    public String getAttrElementByXPath(String xpathSelector, String strAttr) throws Exception {
        Logger.logAction(String.format("Get Web element by xPath '%s'", xpathSelector));
        waitForElementToLoadBy(By.xpath(xpathSelector), AutomationData.WAIT_TIME_30S);
        String elemAttr;
        try {
            WebElement elem = findElementBy(By.xpath(xpathSelector));
            elemAttr = elem.getAttribute(strAttr);
        } catch (Exception elementNotFound) {
            throw new Exception(String.format("Element with xPath Text '%s' not found", xpathSelector));
        }
        return elemAttr;
    }

    /**
     * getAttribute from element and return a String
     *
     * @param locator - id locator
     * @throws Exception
     **/
    public String getAttrElementBy(By locator, String strAttr) throws Exception {
        Logger.logAction(String.format("Get Web element by id '%s'", locator));
        waitForAnElementPresenceToBeLocatedBy(locator, AutomationData.WAIT_TIME_30S);
        String elemAttr;
        try {
            WebElement elem = findElementBy(locator);
            elemAttr = elem.getAttribute(strAttr);
        } catch (Exception elementNotFound) {
            throw new Exception(String.format("Element with id  '%s' not found", locator));
        }
        return elemAttr;
    }

    /**
     * check element in viewport
     *
     * @param
     * @throws Exception
     **/
    public Boolean isVisibleInViewport(By locator) throws Exception {
        try {
            WebElement element = findElementBy(locator);
            return (Boolean) ((JavascriptExecutor) getDriver()).executeScript(
                    "var elem = arguments[0],                 " +
                            "  box = elem.getBoundingClientRect(),    " +
                            "  cx = box.left + box.width / 2,         " +
                            "  cy = box.top + box.height / 2,         " +
                            "  e = document.elementFromPoint(cx, cy); " +
                            "for (; e; e = e.parentElement) {         " +
                            "  if (e === elem)                        " +
                            "    return true;                         " +
                            "}                                        " +
                            "return false;                            "
                    , element);
        } catch (Exception e) {
            throw new Exception(String.format("Element with locator '%s' not found", locator.toString()));
        }
    }


    /**
     * returns requested capability value
     *
     * @param capName - requesting capability type
     * @return - Returns the capability property value for capName
     */
    public static String getCapabilityByName(String capName) {
        return getDriver().getCapabilities().getCapability(capName).toString();
    }

    /**
     * To execute a terminal command, and get the complete log response.
     *
     * @param command - command we intend to execute via terminal
     * @return - the execution log. We can scan this to check if the command executed was a success or failure.
     * @throws Exception
     */
    public static String runCommandAndWaitToComplete(String[] command) throws Exception {
        String completeCommand = String.join(" ", command);
        Logger.logAction("Executing command: " + completeCommand);
        String line;
        String returnValue = "";

        try {
            Process processCommand = Runtime.getRuntime().exec(command);
            BufferedReader response = new BufferedReader(new InputStreamReader(processCommand.getInputStream()));

            try {
                processCommand.waitFor();
            } catch (InterruptedException commandInterrupted) {
                throw new Exception("Were waiting for process to end but something interrupted it" + commandInterrupted.getMessage());
            }

            while ((line = response.readLine()) != null) {
                returnValue = returnValue + line + "\n";
            }

            response.close();

        } catch (Exception e) {
            throw new Exception("Unable to run command: " + completeCommand + ". Error: " + e.getMessage());
        }

        Logger.logComment("Response : runCMDAndWaitToComplete(" + completeCommand + ") : " + returnValue);
        return returnValue;
    }

    /**
     * get element text by locator
     *
     * @param locator - element locator
     * @return - returns element text
     */
    public String getWebElementText(String locator) {
        return getDriver().findElementByXPath(locator).getText();
    }

    /**
     * Helper method to run an arbitrary command-line 'command', waits for few seconds after command executes
     *
     * @param command string that will be sent to command-line
     * @return The first line response after executing command. (can be used to verify)
     */
    public static String runCMD(String command) throws Exception {
        Logger.logAction("Executing command: " + command);
        try {
            Process process = Runtime.getRuntime().exec((command));
            process.waitFor(AutomationData.WAIT_TIME_10S, TimeUnit.SECONDS);
            BufferedReader response = new BufferedReader(new InputStreamReader(process.getInputStream()));
            return response.readLine();
        } catch (Exception e) {
            Logger.logWarning("Unable to run command: " + command + ". Error: " + e.getMessage());
            throw new Exception(e.getMessage());
        }
    }


    /**
     * Check if iOS
     *
     * @return true if iOS else false
     * @throws Exception
     */
    public static boolean isIOS() {
        return getPlatform().equalsIgnoreCase(AutomationData.Platforms.iOS);
    }

    /**
     * Check if Android
     *
     * @return true if Android else false
     * @throws Exception
     */
    public static boolean isAndroid() {
        return getPlatform().equalsIgnoreCase(AutomationData.Platforms.android);
    }

    /**
     * Check if desktop
     *
     * @return true if windows/Mac
     */
    public static boolean isDesktop() {
        return (getPlatform().equalsIgnoreCase(AutomationData.Platforms.windows) || getPlatform().equalsIgnoreCase(AutomationData.Platforms.mac));
    }

    /**
     * Check if Desktop is windows
     *
     * @return true if windows
     */
    public static boolean isWindows() {
        return getPlatform().equalsIgnoreCase(AutomationData.Platforms.windows);
    }

    /**
     * Check if Desktop is Mac
     *
     * @return true if Mac
     */
    public static boolean isMac() {
        return getPlatform().equalsIgnoreCase(AutomationData.Platforms.mac);
    }

    /**
     * Check if Online Banking
     *
     * @return true if OLB
     */
    public static boolean isOLB() {
        return isDesktop() && isOlbURL();
    }

    /**
     * Check if Web (BDB-N / OLB Refresh).
     *
     * @return true if Web
     */
    public static boolean isWeb() {
        return isDesktop() && isWebURL();
    }

    /**
     * Check if Mobile Device
     *
     * @return true if Mobile Device else false
     */
    public static boolean isMobileDevice() {
        return (isAndroid() || isIOS());
    }

    /**
     * Check if execution is on Web DIT environment
     *
     * @return
     */
    public static boolean isWebDIT() {
        try {
            return (isWeb() && !(getWebURL().contains("qa"))
                    && !(getWebURL().contains("www12"))
                    && !(getWebURL().contains("www13"))
                    && !(getWebURL().contains("www1")));
        } catch (Exception ex) {
            return false;
        }
    }

    /**
     * Check if execution is on Web SIT environment
     *
     * @return
     */
    public static boolean isWebSIT() {
        return !isWebDIT();
    }

    /**
     * Check if execution is on Remote Perfecto Cloud
     *
     * @return
     */
    public static boolean isCloud() {
        return !isLocal();
    }

    /**
     * Check if safari
     *
     * @return true if safari else false
     * @throws Exception
     */
    public static boolean isSafari() {
        return getBrowserName().equalsIgnoreCase("safari");
    }

    /**
     * Check if chrome
     *
     * @return true if chrome else false
     * @throws Exception
     */
    public static boolean isChrome() {
        return getBrowserName().equalsIgnoreCase("chrome");
    }

    /**
     * Check if we are running on browser
     *
     * @return true if we are running on browser  else false
     * @throws Exception
     */
    public static boolean isMobileWeb() {
        return isIOSBrowser() || isAndroidBrowser();
    }

    /**
     * Check if we are running on mobile app
     *
     * @return true if we are running on mobile app  else false
     * @throws Exception
     */
    public static boolean isMobileApp() {
        return (isIOS() && !isIOSBrowser()) || (isAndroid() && !isAndroidBrowser());
    }


    /**
     * Check if Android Browser
     *
     * @return true if Chrome else false
     * @throws Exception
     */
    public static boolean isIOSBrowser() {
        return isSafari() && isIOS();
    }

    /**
     * Check if Android Browser
     *
     * @return true if Chrome else false
     * @throws Exception
     */
    public static boolean isAndroidBrowser() {
        return isAndroid() && isChrome();
    }

    /**
     * Check if Android app
     *
     * @return true if android app
     */
    public static boolean isAndroidApp() {
        return isAndroid() && isMobileApp();
    }

    /**
     * Check if iOS app
     *
     * @return true if iOS app
     */
    public static boolean isIOSApp() {
        return isIOS() && isMobileApp();
    }

    /**
     * Check if Mobile Web is accessible via Laptop
     *
     * @return true if on Laptop else false
     */
    public static boolean isMWebOnComputer() {
        return isDesktop() && isMobileURL();
    }

    /**
     * Check if Mobile Web URL to be used is available
     *
     * @return
     */
    public static boolean isMobileURL() {
        try {
            getMobileURL();
            return true;
        } catch (Exception ex) {
            return false;
        }
    }

    /**
     * Check if Olb URL to be used is available
     *
     * @return
     */
    public static boolean isOlbURL() {
        try {
            return ((getOlbURL() != null));
        } catch (Exception ex) {
            return false;
        }
    }

    /**
     * Check if BDBN Web URL to be used is available
     *
     * @return
     */
    public static boolean isWebURL() {
        try {
            return ((getWebURL() != null));
        } catch (Exception ex) {
            return false;
        }
    }

    /**
     * To check if MFP8 app or mweb
     *
     * @return true if mfp8, else false
     */
    public static boolean isMPF8() {
        try {
            return (getMobileURL().contains("mobile"));
        } catch (Exception ex) {
            return false;
        }
    }

    /**
     * Gets the platform via capabilities of driver instance
     *
     * @return
     */
    public static String getPlatform() {
        String platform = System.getProperty("os");
        if (platform == null || platform.equals("")) {
            Logger.logWarning("Platform NOT specified in System Properties. We shall try to get platform via capabilities");
            platform = getDriver().getCapabilities().getCapability("platformName").toString();
        }
        return platform;
    }

    /**
     * Gets the browserName via capabilities of driver instance
     *
     * @return
     */
    public static String getBrowserName() {
        String browserName = null;
        if (isLocal()) {
            browserName = "chrome";
            return browserName; //TODO: Implement getCapabilities
        } else {
            browserName = getDriver().getCapabilities().getCapability("browserName").toString();
        }
        return browserName;
    }

    /**
     * Get app path from capabilities.
     *
     * @return file path of app E.g PUBLIC:/PaySomebody/Apps/QABuild/AndroidMOBQA.apk
     * @throws Exception
     */
    private static String getAppPath() throws Exception {
        String appPath = System.getProperty("appPath");
        String appName = System.getProperty("appName");
        if (appPath == null || appName == null) {
            Logger.logWarning("Unable to find appPath / appName parameter");
            throw new Exception("appPath / appName is NOT available");
        }
        Logger.logComment(String.format("appPath and appName to be used: %s/%s", appPath, appName));
        return appPath + "/" + appName;
    }

    /**
     * Hide Keyboard.
     * @throws Exception
     */
    public void hideKeyboard() throws Exception {
        if (isMobileDevice()) {
            Logger.logComment(String.format("hideKeyboard %s", getPlatform()));
            By bmoHeaderOrHeading = By.xpath("//*[@class='bmo-header'] | //*[contains(@class, 'fdc-heading2 bold')]");
            clickElement(bmoHeaderOrHeading);
        }
    }

    /**
     * Scroll Down on screen based on number of times scroll requested
     *
     * @param scrollCount - number of time scroll down requested
     * @throws Exception
     */
    public void scrollDown(int scrollCount) throws Exception {
        Logger.logAction(String.format("Scrolling Down %d times", scrollCount));

        for (int i = 1; i <= scrollCount; i++) {
            Logger.logComment(String.format("Scroll down count %d", i));
            if (isAndroid()) {
                DeviceUtils.swipe("50%,45%", "50%,30%");
            } else if (isIOS()) {
                DeviceUtils.swipe("50%,70%", "50%,65%");
            }
        }
    }

    /**
     * Scroll Up on screen based on number of times scroll requested
     *
     * @param scrollCount - number of time scroll up requested
     * @throws Exception
     */
    public void scrollUp(int scrollCount) throws Exception {
        Logger.logAction(String.format("Scrolling Up %d times", scrollCount));

        for (int i = 1; i <= scrollCount; i++) {
            Logger.logComment(String.format("Scroll up count %d", i));
            if (isAndroidBrowser()) {
                DeviceUtils.swipe("50%,30%", "50%,60%");
            } else if (isIOSBrowser()) {
                // On iOS the swipe acts like a flick action, so reducing start - end co-ordinates distance
                DeviceUtils.swipe("50%,45%", "50%,60%");
            } else if (isAndroidApp()) {
                DeviceUtils.swipe("50%,30%", "50%,45%");
            } else if (isIOSApp()) {
                // On iOS the swipe acts like a flick action, so reducing start - end co-ordinates distance
                DeviceUtils.swipe("50%,65%", "50%,70%");
            }
        }
    }

    /**
     * To scroll and find an element.
     * NOTE - Will scroll DOWN with 5 retries to find element. If still not found, will scroll UP 5 times to find the element
     *
     * @param locator - locator from .loc file
     * @throws Exception
     */
    public void scrollToFindElement(String locator) throws Exception {
        Logger.logAction("Scrolling to find : " + locator);

        int retries = AutomationData.RE_TRY_10;
        boolean found = isElementExistsOnScreenByXpath(locator);
        String currentDOM = refreshDOM();

        if (found) {
            Logger.logComment(String.format("Element with locator '%s' already exists on screen hence no need to scroll", locator));
        } else {
            Logger.logComment(String.format("Element with locator '%s' not on screen hence we need to scroll", locator));
        }

        // Loop to scroll down
        while (!found) {
            try {
                retries--;

                // to swipe down
                Logger.logComment("Scrolling Down");
                if (isAndroid()) {
                    DeviceUtils.swipe("50%,45%", "50%,30%");
                } else if (isIOS()) {
                    DeviceUtils.swipe("50%,70%", "50%,65%");
                }
                //Check if element is present on screen
                if (isElementExistsOnScreenByXpath(locator)) {
                    Logger.logComment(String.format("Element found: %s", locator));
                    found = true;
                    return;
                }

                // Checking if DOM is refreshed or not after a scroll
                if (currentDOM.equals(refreshDOM())) {
                    Logger.logComment("DOM comparison is the same so most likely reached end of screen down. " +
                            "Cancelling down scroll");
                    break;
                }

                currentDOM = refreshDOM();

            } catch (Exception elementNotFoundViaScroll) {
                Logger.logComment("Element not found after down scroll, retrying");
            }

            // break loop if number of retries exceeded (5 retries)
            if (retries < 5) {
                break;
            }
        }

        // Loop to scroll up
        while (!found) {
            try {
                retries--;
                // to swipe up
                Logger.logComment("Scrolling Up");
                if (isAndroid()) {
                    DeviceUtils.swipe("50%,30%", "50%,45%");
                } else if (isIOS()) {
                    // On iOS the swipe acts like a flick action, so reducing start - end co-ordinates distance
                    DeviceUtils.swipe("50%,65%", "50%,70%");
                }

                //Check if element is present on screen
                if (isElementExistsOnScreenByXpath(locator)) {
                    Logger.logComment(String.format("Element found: %s", locator));
                    found = true;
                    return;
                }

                // Checking if DOM is refreshed or not after a scroll
                if (currentDOM.equals(refreshDOM())) {
                    Logger.logComment("DOM comparison is the same so most likely reached end of screen down. " +
                            "Cancelling up scroll");
                    break;
                }
            } catch (Exception elementNotFoundViaScroll) {
                Logger.logComment("Element not found after up scroll, retrying");
            }

            // break loop if number of retries exceeded (5 retries)
            if (retries < 1) {
                throw new Exception(String.format("Element '%s' not found after %d retries", locator, AutomationData.RE_TRY_10));
            }
        }
    }

    /**
     * Click to a WebElement on screen
     *
     * @param by
     * @throws Exception
     */
    public void clickElement(By by) throws Exception {
        WebElement element = findElementBy(by);
        element.click();
    }

    /**
     * Scroll to a WebElement on screen
     *
     * @param by
     * @throws Exception
     */
    public void scrollToElement(By by) throws Exception {
        WebElement element = findElementBy(by);
        scrollToElement(element);

        // Adding 1000 milliseconds sleep because of navigation issues after scroll
        Thread.sleep(1000);
    }

    /**
     * Scroll to a WebElement on screen and return the WebElement
     *
     * @param by By locator
     * @return WebElement
     * @throws Exception
     */
    public WebElement scrollAndFindElement(By by) throws Exception {
        WebElement element = findElementBy(by);
        scrollToElement(element);

        // Adding 1000 milliseconds sleep because of navigation issues after scroll
        Thread.sleep(1000);
        return element;
    }


    /**
     * Scroll to a WebElement on screen
     *
     * @param element WebElement
     * @throws Exception
     */
    public void scrollToElement(WebElement element) throws Exception {
        String elementAttr;
        if (element.getText().trim().equalsIgnoreCase("")) {
            elementAttr = element.getAttribute("class");
        } else {
            elementAttr = element.getText();
        }
        Logger.logAction(String.format("Scrolling to element '%s'", elementAttr));
        if (isContextNative()) {
            JavascriptExecutor js = getDriver();
            HashMap<String, String> scrollObject = new HashMap<>();
            scrollObject.put("direction", "down");
            scrollObject.put("element", ((RemoteWebElement) element).getId());
            scrollObject.put("toVisible", "true");
            Logger.logComment("scrollObject: " + scrollObject);
            js.executeScript("mobile: scroll", scrollObject);
        } else {
            try {
                // https://developer.mozilla.org/en-US/docs/Web/API/Element/scrollIntoView
                if ((isChrome() && isWindows()) || isMobileApp()) {
                    JavascriptExecutor js = (JavascriptExecutor) getDriver();
                    js.executeScript("arguments[0].scrollIntoView({behavior:'smooth',block:'center'});", element);
                } else if (isSafari()) {
                    // Safari do not support scrollIntoViewOptions which means {behavior:'smooth',block:'center'} would not work
                    // arguments[0].scrollIntoView() seems to work for safari - auto align option
                    // scrollIntoView(false) - is giving wrong alignment for Safari.
                    JavascriptExecutor js = (JavascriptExecutor) getDriver();
                    js.executeScript("arguments[0].scrollIntoView();", element);
                } else {
                    // IE do not support scrollIntoViewOptions which means {behavior:'smooth',block:'center'} would not work
                    // arguments[0].scrollIntoView(false) will work for all kind of browsers
                    // If false, the bottom of the element will be aligned to the bottom of the visible area of the scrollable ancestor.
                    JavascriptExecutor js = (JavascriptExecutor) getDriver();
                    js.executeScript("arguments[0].scrollIntoView(false);", element);
                }
            } catch (Exception e) {
                throw new Exception(String.format("Cannot Scroll error : '%s'", e.getMessage()));
            }
            Logger.logAction(String.format("Finished scrolling to '%s'", elementAttr));
            // Adding 1000 milliseconds sleep because of navigation issues after scroll
            Thread.sleep(1000);
        }
    }

    /**
     * Scroll to given label on the screen
     * NOTE - Will scroll DOWN with 5 retries to find element. If still not found, will scroll UP 5 times to find the element
     *
     * @param Label - Label of the link to be scrolled to
     * @throws Exception
     */
    public void scrollToFindElementByLabel(String Label) throws Exception {
        Logger.logAction("Scrolling up to find by label: " + Label);

        String currentDOM = refreshDOM();
        int retries = 1;

        boolean found = isElementExistsOnScreenByText(Label);

        if (found) {
            Logger.logComment(String.format("Element with label '%s' already exists on screen hence no need to scroll", Label));
        } else {
            Logger.logComment(String.format("Element with label '%s' does not exist on screen hence we need to scroll", Label));
        }

        // loop to search for element by scrolling up
        while (!found) {
            try {
                retries++;

                // to swipe down
                Logger.logComment("Scrolling Down");
                if (isAndroid()) {
                    DeviceUtils.swipe("50%,45%", "50%,30%");
                } else if (isIOS()) {
                    DeviceUtils.swipe("50%,70%", "50%,65%");
                }
                //Check if element is present on screen
                if (isElementExistsOnScreenByText(Label)) {
                    Logger.logComment(String.format("Element found: %s", Label));
                    found = true;
                    return;
                }

                // Checking if DOM is refreshed or not after a scroll
                if (currentDOM.equals(refreshDOM())) {
                    Logger.logComment("DOM comparison is the same so most likely reached end of screen down. " +
                            "Cancelling down scroll");
                    break;
                }

                currentDOM = refreshDOM();

            } catch (Exception elementNotFoundViaScroll) {
                Logger.logComment("Element not found after down scroll, retrying");
            }

            // break loop if number of retries exceeded (3 retries)
            if (retries >= AutomationData.RE_TRY_3) {
                retries = 1;
                break;
            }
        }

        // loop to search for element by scrolling down
        while (!found) {
            try {
                retries++;
                // to swipe up
                Logger.logComment("Scrolling Up");
                if (isAndroid()) {
                    DeviceUtils.swipe("50%,30%", "50%,45%");
                } else if (isIOS()) {
                    // On iOS the swipe acts like a flick action, so reducing start - end co-ordinates distance
                    DeviceUtils.swipe("50%,65%", "50%,70%");
                }

                if (isElementExistsOnScreenByText(Label, CommonFunctionsMobile.swipeDirections.SWIPE_DOWN.toString())) {
                    Logger.logComment(String.format("Element found: %s", Label));
                    found = true;
                    return;
                }

                // Checking if DOM is refreshed or not after a scroll
                if (currentDOM.equals(refreshDOM())) {
                    Logger.logComment("DOM comparison is the same so most likely reached end of screen down. " +
                            "Cancelling up scroll");
                    break;
                }
            } catch (Exception elementNotFoundViaScroll) {
                Logger.logComment("Element not found after up scroll, retrying");
            }

            // break loop if number of retries exceeded (5 retries)
            if (retries >= AutomationData.RE_TRY_3) {
                throw new Exception(String.format("Element '%s' not found after %d retries", Label, AutomationData.RE_TRY_3));
            }
        }
    }

    /**
     * Scroll and Select element with locator .loc
     *
     * @param elementLoc - locator from .loc file
     * @throws Exception
     */
    public void scrollToElementByLocAndClick(String elementLoc) throws Exception {
        Logger.logAction(String.format("Scroll and select element with locator - %s", elementLoc));
        scrollToFindElement(elementLoc);
        // TODO: since scrolling screen is inconsistent sometimes, adding a wait for locator. Need to improve scroll logic so we don't end up waiting 120 sec after each scroll
        waitForElementToLoadByLocator(elementLoc);
        findElementAndClickByLoc(elementLoc);
    }

    /**
     * Checks Close button on screen and Closes it
     *
     * @throws Exception
     */
    protected void checkAndCloseRandomPopUp() throws Exception {
        Logger.logAction("Checks close element is present and closes the pop up");
        try {
            WebElement closeButtonElement = findElementByXpath(CommonFunctionsMobile.closeButtonLocator, AutomationData.WAIT_TIME_10_MS);
            Logger.logComment("Close Button Found");
            closeButtonElement.click();
        } catch (Exception closeButtonNotAvailable) {
            Logger.logComment("Close Button Did not Load, we are good to go");
        }
    }

    /**
     * Find element by xpath and click the element with Xpath
     *
     * @param elementLoc - xpath locator
     * @throws Exception
     */
    public void findElementAndClickByXpath(String elementLoc) throws Exception {
        findElementByXpath(elementLoc).click();
    }

    /**
     * Find element using xpath that contains partial text
     *
     * @param text- partial text for finding element using xpath
     */
    public WebElement findElementByPartialText(String text) {
        WebElement element = null;
        try {
            if (isAndroid()) {
                element = getDriver().findElementByXPath("//*[contains(@content-desc,'" + text + "')]");
            } else {
                element = getDriver().findElementByXPath("//*[contains(@label,'" + text + "')]");
            }
        } catch (Exception elementNotFound) {
            Logger.logWarning(String.format("Element not found: %s", text));
        }
        return element;
    }

    /**
     * Use this method to use click element using content name
     *
     * @param textToVerify - locator value in one parameter
     * @throws Exception
     */
    public static boolean isElementOnScreenByTextWithoutScrolling(String textToVerify) throws Exception {
        Logger.logAction(String.format("Checking if text exists on screen - %s", textToVerify));
        Map<String, Object> params = new HashMap<>();
        params.put("content", textToVerify);
        // Get the Object with search parameter (text content in this case)
        String elementText = (String) getDriver().executeScript("mobile:checkpoint:text", params);

        // Check if text found on screen
        if (elementText.equalsIgnoreCase("true")) {
            Logger.logComment(String.format("Element text '%s' on screen found value: '%s'", textToVerify, elementText));
            return true;
        } else {
            Logger.logComment(String.format("Element text '%s' on screen found value: '%s'", textToVerify, elementText));
            return false;
        }
    }

    /**
     * Check if text is displayed on screen or not
     *
     * @param textToVerify - text content to be found on screen, by default scroll down i.e swipe up
     * @return true if text found on screen, else false
     * @throws Exception
     */
    public static boolean isElementExistsOnScreenByText(String textToVerify) {
        return isElementExistsOnScreenByText(textToVerify, CommonFunctionsMobile.swipeDirections.SWIPE_UP.toString());
    }

    /**
     * Check if text is displayed on screen or not
     *
     * @param textToVerify    - text content to be found on screen
     * @param scrollDirection - Swipe direction to find text. SWIPE_UP, SWiPE_DOWN, SWIPE_LEFT, SWIPE_RIGHT.
     * @return true if text found on screen, else false
     * @throws Exception
     */
    public static boolean isElementExistsOnScreenByText(String textToVerify, String scrollDirection) {
        Logger.logAction(String.format("Check if Element by text '%s' is on screen", textToVerify));

        boolean isElementTextMatches = false;
        Map<String, Object> params = new HashMap<>();
        params.put("content", textToVerify);
        params.put("threshold", "80");
        params.put("scrolling", "scroll");
        params.put("next", scrollDirection);

        // Get the Object with search parameter (text content in this case)
        String elementText = (String) getDriver().executeScript("mobile:checkpoint:text", params);

        // Check if text found on screen
        if (elementText.equalsIgnoreCase("true")) {
            isElementTextMatches = true;
        }
        Logger.logComment(String.format("Element text '%s' on screen found value: '%s'", textToVerify, elementText));
        return isElementTextMatches;
    }

    /**
     * Use this method to use click element using label name
     *
     * @param buttonLabel - locator value in one parameter
     * @throws Exception
     */
    public static void clickButtonByLabel(String buttonLabel) throws Exception {
        Logger.logAction(String.format("Clicking on button: %s", buttonLabel));
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("label", buttonLabel);
        parameters.put("threshold", 80);
        parameters.put("ignorecase", "nocase");
        try {
            DriverUtils.getDriver().executeScript("mobile:button-text:click", parameters);
        } catch (Exception elementNotFound) {
            throw new Exception(String.format("Element text not found for: %s", parameters));
        }
    }

    /**
     * Perfecto method: Use this method to use click element using text
     *
     * @param text - locator value in one parameter
     * @param index - index of occurance
     * @throws Exception
     */
    public static void checkAndClickTextOnMobile(String text, int index) throws Exception {
        if (isMobileDevice()) {
            if (!isElementOnScreenByTextWithoutScrolling(text)) {
                throw new Exception(String.format("Text not found, hence unable to click on it - '%s'", text));
            }
            Logger.logAction(String.format("Clicking on mobile text: %s", text));
            Map<String, Object> parameters = new HashMap<>();
            parameters.put("content", text);
            parameters.put("operation", "single");
            parameters.put("threshold", 80);
            parameters.put("index", index);
            try {
                DriverUtils.getDriver().executeScript("mobile:text:select", parameters);
                Logger.logComment(String.format("Executed text select on '%s'", text));
            } catch (Exception elementNotFound) {
                throw new Exception(String.format("Element text not found for: %s", parameters));
            }
        } else {
            Logger.logComment("checkAndClickTextOnMobile() method not required for Desktop");
        }
    }

    /**
     * Use this method to use enter value element using label name
     *
     * @param label - locator value in one parameter
     * @param text  - text to enter in the locator
     * @param index - number of occurrence of the label text locator in the screen
     * @throws Exception
     */
    public void enterTextByLabel(String label, String text, Integer index) throws Exception {
        Logger.logComment(String.format("Attempting to enter '%s' in '%s'", text, label));
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("label", label);
        parameters.put("index", index);
        parameters.put("timeout", 2);
        try {
            //This line is commented out due to system is entering amount in wrong format upon clearing out
            //clearTextByLocator(parameters);
            parameters.put("text", text);
            scrollToFindElementByLabel(label);
            // Tries to enter the value in locator for 3 times , if not exception is thrown
            for (int i = 0; i < AutomationData.RE_TRY_3; i++) {
                DriverUtils.getDriver().executeScript("mobile:edit-text:set", parameters);
                if (isElementExistsOnScreenByText(text)) {
                    break;
                }
            }
        } catch (Exception elementNotFound) {
            Logger.logComment(String.format("Element text not found for : %s", parameters));
            throw new Exception(String.format("Element text not found for : %s", parameters));
        }
    }

    /**
     * This is a Hack Method to force clear text fields. Use the Map Parameters
     * TODO: May need to update in future.
     *
     * @param params
     */

    private static void clearTextByLocator(Map params) {
        try {
            Map locatorParamters = params;
            // This is a hack method to force clear text fields
            locatorParamters.put("text", " ");

            for (int i = 0; i <= 2; i++) {
                DriverUtils.getDriver().executeScript("mobile:edit-text:set", locatorParamters);
            }
        } catch (Exception e) {
            System.out.println("Error from clear text -clearTextByLocator method: " + e.getMessage());
            e.printStackTrace();

        }

    }

    /**
     * Generates Text for the number of characters passed and returns the text
     *
     * @throws Exception
     */
    public String generateText(int targetStringLength) {
        Logger.logAction("generate Random Text");
        int leftLimit = 97; // letter 'a'
        int rightLimit = 122; // letter 'z'
        Random randomText = new Random();
        // generating a random text to write on message field
        String messageText;
        StringBuilder buffer = new StringBuilder(targetStringLength);
        for (int i = 0; i < targetStringLength; i++) {
            int randomLimitedInt = leftLimit + (int)
                    (randomText.nextFloat() * (rightLimit - leftLimit + 1));
            buffer.append((char) randomLimitedInt);
        }
        messageText = buffer.toString();
        return messageText;
    }

    /**
     * Get last 4 characters. Can be used to get account or card numbers ending with last 4 characters
     *
     * @param text string
     * @return last 4 characters of string
     * @throws Exception
     */
    public static String getLast4Characters(String text) throws Exception {
        Logger.logAction("Getting last 4 characters.");
        if (text.length() > 4) {
            return text.replaceAll("-", "").replaceAll(" ", "").trim().substring(text.length() - 4);
        } else {
            return text;
        }
    }

    /**
     * Opens Web Browser in Incognito Mode
     */
    public void navigatingInIncognitoMode() throws Exception {
        Logger.logAction("Navigate in Incognito Mode");
        selectChromeMenu();
        // Handle two types of locators for incognito mode on Android devices.
        clickElementByXPath(incognitoTabXpath);
    }

    /**
     * Opens Web Browser in with URL Given
     */
    private void navigateToURLInBrowser(String urlValue) throws Exception {
        Logger.logAction(String.format("Navigate to the URL : %s", urlValue));
        String urlLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.valueType, urlBar);
        waitForElementToLoadByLocator(urlLocator);
        findElementAndClickByLoc(urlLocator);
        enterText(urlLocator, urlValue);
        String urlClick = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, urlValue);
        waitForElementToLoadByLocator(urlClick);
        findElementAndClickByLoc(urlClick);
    }

    /**
     * To ensure that in Chrome Browser, we always have the Menu Options available.
     *
     * @throws Exception
     */
    protected void selectChromeMenu() throws Exception {
        Logger.logAction("Selecting Menu Option in Chrome Browser");
        waitForPageToLoad();
        clickElementByXPath(CommonFunctionsMobile.chromeMenuLocator, AutomationData.WAIT_TIME_10S);
    }

    // ****************************************** Time Utility Methods - START ***********************************************

    /**
     * Get the Date New Date format from an existing or known date
     *
     * @param completeDate       known date value
     * @param completeDateFormat known date format
     * @param expectedFormat     expected new format for same date value
     * @return date value in new format
     */
    protected String getDateInFormat(String completeDate, String completeDateFormat, String expectedFormat) {
        Logger.logAction(String.format("Converting Date '%s' whose format is '%s' to new format '%s'", completeDate, completeDateFormat, expectedFormat));
        return LocalDate.parse(completeDate, DateTimeFormatter.ofPattern(completeDateFormat)).format(DateTimeFormatter.ofPattern(expectedFormat));
    }

    /**
     * Get the Date after subtracting number of months
     *
     * @param monthToSubtract number of months to subtract from current month
     * @param format          format of date
     * @return new date value after subtracting number of months in requested date format
     */
    protected String getDateMinusMonthInFormat(long monthToSubtract, String format) {
        Logger.logAction(String.format("Getting Date that is minus current month by '%d', in format '%s'", monthToSubtract, format));
        return LocalDate.now().minusMonths(monthToSubtract).format(DateTimeFormatter.ofPattern(format));
    }
    
    /**
     * Get the Current Date
     *
     * @return date value in current date
     */
    public static String getCurrentDate() {
        Date date = new Date();
        SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
        String dataToReturn = df.format(date);
        return dataToReturn;
    }
    
    /**
     * Get the Date after subtracting number of years
     *
     * @param yearsBehind       known year value
     * @return date value in years behind date
     */
    public static String getDateMinusByYears(int yearsBehind) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.YEAR, -yearsBehind);
        Date date = calendar.getTime();
        SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
        String dataToReturn = df.format(date);
        return dataToReturn;
    }
    
    // ****************************************** Time Utility Methods - END ***********************************************


    // ****************************************** OLB Methods ***********************************************

    /**
     * Launch the browser and naviagte to OLB Environment
     *
     * @throws Exception
     */
    protected static void launchOnlineBanking() throws Exception {

        getDriver().get(AutomationData.Environments.getOLBEnvironment());
    }

    /**
     * Convert the amount from given format in English to French or vice versa
     *
     * @param amount - Amount value from moneyTransfer object
     * @return - Return amount in requested format
     */
    public String getAmountInLanguageAgnosticFormat(String amount) throws Exception {
        Logger.logAction(String.format("Convert the given amount - %s into language agnostic form", amount));
        //Convert $1.57 to 1,57
        if (amount.contains(".")) {
            if (isFrench()) {
                //convert amount from $1.57 to 1,57 $ format
                amount = amount.replace(".", ",");
                amount = amount.split("\\$")[1] + " $";
            }
        }
        //Convert amount from 1,57 $ to $1.57
        else if (amount.contains(",")) {
            amount = amount.replace(",", ".");
            amount = "$" + (amount.split("\\$")[0]).trim();
        } else throw new Exception(String.format("Amount value - %s is not in correct format for conversion", amount));
        return amount;
    }

    /**
     * To check if email format is valid
     *
     * @param email email to check
     * @return true if valid format, else false
     * @throws Exception
     */
    protected boolean isEmailValid(String email) throws Exception {
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\." +
                "[a-zA-Z0-9_+&*-]+)*@" +
                "(?:[a-zA-Z0-9-]+\\.)+[a-z" +
                "A-Z]{2,7}$";

        Pattern pattern = Pattern.compile(emailRegex);
        if (email == null) {
            return false;
        }
        return pattern.matcher(email).matches();
    }

    /**
     * Finds Checkbox on screen with Locator from Loc file and clicks it
     *
     * @param elementLoc locator from loc file
     * @throws Exception if id not found or if element not of type checkbox
     */
    protected void findElementAndClickCheckboxByLoc(String elementLoc) throws Exception {
        waitForElementToLoadByLocator(elementLoc);
        QAFExtendedWebElement element = findElementByLoc(elementLoc);
        String typeValue = element.getAttribute("type");
        if (!typeValue.equals(CommonFunctionsWeb.typeCheckboxFld)) {
            throw new Exception("Incorrect type: element is not of type Checkbox but is of type" + typeValue);
        }
        try {
            waitForElementToLoadByLocatorAndClick(elementLoc);
        } catch (Exception ex) {

            throw new Exception(String.format("Checkbox with Loc '%s' not clickable", elementLoc));
        }
    }

    /**
     * Finds Radio button on screen with Locator from Loc file and clicks it
     *
     * @param elementLoc locator from loc file
     * @throws Exception if id not found or if element not of type radio
     */
    protected void findElementAndClickRadioButtonByLoc(String elementLoc) throws Exception {
        waitForElementToLoadByLocator(elementLoc);
        QAFExtendedWebElement element = findElementByLoc(elementLoc);
        String typeValue = element.getAttribute("type");
        if (!typeValue.equals(CommonFunctionsWeb.typeRadioFld)) {
            throw new Exception("Incorrect type: element is not of type Radio but is of type" + typeValue);
        }
        waitForElementToLoadByLocatorAndClick(elementLoc);
        boolean isChecked = element.isSelected();
        if (isChecked) {
            Logger.logComment(String.format("Radio '%s' is selected", elementLoc));
        } else {
            throw new Exception(String.format("Radio with Loc '%s' not selected", elementLoc));
        }
    }

    /**
     * Check if execution mode is local (not remote).
     *
     * @return true if local
     */
    public static boolean isLocal() {
        return !getBrowserPath().isEmpty();
    }

    /**
     * Gets the exec mode for data.If this param is not provided then we should use json from DataProvider
     *
     * @return Boolean
     */
    public static Boolean dataIsNotProvidedInProperty() {
        Boolean isDataNotProvided;
        String dataFromProperty = System.getProperty("testData");
        isDataNotProvided = (dataFromProperty == null || dataFromProperty.equals(""));
        if (isDataNotProvided) {
            Logger.logWarning("Data is not provided in property . We shall set to jsonFactory from DataProvider");
        }
        return isDataNotProvided;
    }


    /**
     * returns browser name.
     *
     * @return browser name if local
     */
    public static String getLocalBrowser() {
        return System.getProperty("browserName");
    }


    /**
     * Gets the exec mode of the execution; returns local or remote.
     *
     * @return
     */
    public static String getBrowserPath() {
        String browserPath = System.getProperty("browserPath");
        if (browserPath == null || browserPath.equals("")) {
            Logger.logWarning("Execution mode not provided. We shall set remote");
            browserPath = "";
        }
        return browserPath;
    }

    /**
     * Method will verify the URL on new Opened tab in browser
     * also switch back to original browser tab
     *
     * @throws Exception
     */
    public void verifyLinkOnNewWindow(String newWindowURL) throws Exception {
        Logger.logAction(String.format("Verify the Clicked page open : '%s' ", newWindowURL));
        String currentWindow = getDriver().getWindowHandle();
        waitForNewBrowserWindow(AutomationData.WAIT_TIME_10S);
        Set<String> tabSet = getDriver().getWindowHandles();
        boolean flag = false;
        for (String tab : tabSet) {
            getDriver().switchTo().window(tab);
            String currentURL = getDriver().getCurrentUrl();
            if (currentURL.contains((newWindowURL))) {
                Assert.assertTrue(currentURL.contains(newWindowURL));
                flag = true;
                break;
            }
        }
        if (!flag) {
            Assert.assertTrue(false, "Browser failed to switch to new URL or Check the localeWeb or Navigation URL is wrong");
        }
        if (isMobileApp()) {
            launchMobileAppByName(APP_NAME);
        } else {
            getDriver().switchTo().window(currentWindow);
        }
    }

    /**
     * Method will verify the URL on new Opened tab in browser
     * also stays there for further validations
     *
     * @throws Exception
     */
    public static void navigateToTab(String newWindowURL) throws Exception {
        Logger.logAction(String.format("Navigate to Tab"));
        Set<String> tabSet = getDriver().getWindowHandles();
        boolean flag = false;
        for (String tab : tabSet) {
            getDriver().switchTo().window(tab);
            String currentURL = getDriver().getCurrentUrl();

            if (currentURL.contains((newWindowURL))) {
                Assert.assertTrue(currentURL.contains(newWindowURL));
                flag = true;
                break;
            }
        }
        if (!flag) {
            Assert.assertTrue(false, "Browser failed to switch to new URL or Check the localeWeb or Navigation URL is wrong");
        }
    }

    /**
     * Method will verify the navigation URL on same tab of browser
     * also switch back to original URL in same tab
     *
     * @throws Exception
     */
    public void verifyLinkNavigation(String navigationURL) throws Exception {
        Logger.logAction(String.format("Verify the Clicked page open with in same browser window - %s", navigationURL));
        WebDriverWait wait = new WebDriverWait(getDriver(), AutomationData.WAIT_TIME_10S);
        wait.until(ExpectedConditions.urlContains(navigationURL));
        String currentURL = getDriver().getCurrentUrl();
        if (isMobileApp()) {
            launchMobileAppByName(APP_NAME);
        } else {
            getDriver().navigate().back();
        }

        Assert.assertTrue(currentURL.contains(navigationURL));
    }

    /**
     * Method will select Browser Back Button
     * also switch back to original URL in same tab
     *
     * @throws Exception
     */
    public void selectBrowserBackButton() throws Exception {
        Logger.logAction(String.format("Go back to previous page"));
        getDriver().navigate().back();
    }

    /**
     * Method will verify the navigation URL on same tab of browser.
     *
     * @return true if the URL matches and false if not.
     * @throws Exception
     */
    public static boolean isBrowserLinkContainsUrl(String navigationURL) throws Exception {
        Logger.logAction(String.format("Verify the Clicked page open with in same browser window no Go Back"));
        WebDriverWait wait = new WebDriverWait(getDriver(), AutomationData.WAIT_TIME_30S);
        wait.until(ExpectedConditions.urlContains(navigationURL));
        String currentURL = getDriver().getCurrentUrl();
        return currentURL.contains(navigationURL);
    }

    /**
     * Gets if ALM should be integrated with the test execution.
     * Expects system property like Dlinkalm=myalmuserid/myalmpass/OLBDomain/BDB_NorthProject/100, where 100 is test set id
     *
     * @return true if alm should be integrated and false if not.
     */
    public static boolean isALMIntegrated() {
        String almOK = System.getProperty("linkalm");
        if (almOK == null || almOK.equals("") || getALMSystemProperties().length == 0) {
            Logger.logComment("alm parameters were not provided, program will skip updating test sets in ALM");
            return false;
        }
        return true;
    }

    /**
     * Gets linkalm system property  and return array of 5 Strings: [<userid>,<password>,<project>,<Domain>,<testsetid>]
     *
     * @return ALM properties in an array
     */
    public static String[] getALMSystemProperties() {
        String linkALM = System.getProperty("linkalm");
        String[] almArgs = linkALM.split("/");
        if (almArgs.length != 5) {
            Logger.logWarning("linkalm variable should have 5 Strings and does not. Please correct to <userid>,<password>,<project>,<Domain>,<testsetid> and try again");
            return new String[0];
        }
        return almArgs;
    }

    /**
     * return TRUE/FALSE after matching the Pattern
     * regex pattern matching
     *
     * @param expectedString
     * @param expectedRegex
     * @throws Exception
     */

    public Boolean isPatternMatches(String expectedString, String expectedRegex) throws Exception {
        return isPatternMatches(expectedString, Pattern.compile(expectedRegex), false);
    }

    /**
     * return TRUE/FALSE after matching the Pattern
     * regex pattern matching
     *
     * @param expectedString
     * @param expectedRegex
     * @param treatEmptyStringAsMatch
     * @return
     * @throws Exception
     */
    public Boolean isPatternMatches(String expectedString, String expectedRegex, boolean treatEmptyStringAsMatch) throws Exception {
        return isPatternMatches(expectedString, Pattern.compile(expectedRegex), treatEmptyStringAsMatch);
    }

    /**
     * return TRUE/FALSE after matching the Pattern
     * regex pattern matching
     *
     * @param expectedText
     * @param pattern
     * @return
     * @throws Exception
     */
    public Boolean isPatternMatches(String expectedText, Pattern pattern) throws Exception {
        Logger.logComment(String.format("This is complied version of Regex '%s' and the matching with %s", pattern.toString(), expectedText));
        return isPatternMatches(expectedText, pattern, false);
    }

    /**
     * return TRUE/FALSE after matching the Pattern
     * regex pattern matching
     *
     * @param expectedText
     * @param pattern
     * @return
     * @throws Exception
     */
    public Boolean isPatternMatches(String expectedText, Pattern pattern, boolean treatEmptyStringAsMatch) throws Exception {
        Logger.logComment(String.format("This is complied version of Regex '%s' and the matching with %s", pattern.toString(), expectedText));

        if (treatEmptyStringAsMatch)
            return expectedText == "" || pattern.matcher(expectedText).matches();

        return pattern.matcher(expectedText).matches();
    }

    /**
     * Replace NBSP
     *
     * @param text
     * @return
     * @throws Exception
     */
    public String replaceNBSP(String text) throws Exception {
        return text.replaceAll(" ", " ").replaceAll(" ", " ").trim();
    }

    /**
     * Send Special Keys
     *
     * @param by
     * @param keys
     * @throws Exception
     */
    public void sendSpecialKeys(By by, Keys keys) throws Exception {
        sendSpecialKeys(by, keys, false);
    }

    /**
     * Send Special Keys
     *
     * @param by
     * @param keys
     * @param scrollToElement
     * @throws Exception
     */
    public void sendSpecialKeys(By by, Keys keys, boolean scrollToElement) throws Exception {
        WebElement element = findElementBy(by);

        if (scrollToElement)
            scrollToElement(element);

        element.sendKeys(keys);
    }

    /**
     * Is provided date is valid or not
     *
     * @param strDate
     * @return
     * @throws Exception
     */

    public Boolean isPatternMatchesForDate(String strDate) throws Exception {
        boolean retunValue = false;
        if (isEnglish()) {
            Pattern p = Pattern.compile("^[a-zA-Z]{3} [0-9]{2}, [0-9]{4}$"); // Compile the ReGex
            Logger.logComment(String.format("This is complied version of Regex '%s'", p));
            Matcher m = p.matcher(strDate);
            return m.matches();
        } else if (isFrench()) {
            Pattern p = Pattern.compile("^[0-9]{2} [a-zA-ZÀ-ÿ]{3} [0-9]{4}$"); // Compile the ReGex
            Logger.logComment(String.format("This is complied version of Regex '%s'", p));
            Matcher m = p.matcher(strDate);
            return m.matches();
        }
        return retunValue;
    }

    /**
     * To clear browser local storage
     */
    public void clearBrowserLocalStorage() {
        JavascriptExecutor js = getDriver();
        js.executeScript("window.localStorage.clear();");
        Logger.logAction("Clearing local storage on browser");
    }

    /**
     * Get Random Number Within a Range
     *
     * @param min
     * @param max
     * @return
     * @throws Exception
     */
    public int getRandomNumber(int min, int max) throws Exception {
        Logger.logAction(String.format("Get random number from range min %s and max %s", min, max));

        return min + (int) (Math.random() * ((max - min) + 1));
    }

    /**
     * Returns Set of Random Integers within min and max range
     *
     * @param min
     * @param max
     * @param count
     * @return
     * @throws Exception
     */
    public Set<Integer> getRandomSet(int min, int max, int count) throws Exception {
        Set<Integer> randomList = new HashSet<>();
        while (randomList.size() != count)
            randomList.add((int)(Math.random()*(max-min+1)+min));
        return randomList;
    }

    /**
     * Get Random True or False
     *
     * @return True or False
     * @throws Exception
     */
    public boolean getRandomTrueOrFalse() throws Exception {
        Logger.logAction("Get Random True or False");

        if (getRandomNumber(0, 1) == 0)
            return false;

        return true;
    }

    /**
     * Verify Element Attribute Text
     *
     * @param by
     * @param attribute
     * @param expectedText
     * @throws Exception
     */
    public void verifyElementAttributeText(By by, String attribute, String expectedText) throws Exception {
        verifyElementAttributeText(by, attribute, expectedText, true);
    }

    /**
     * Verify Element Attribute Text
     *
     * @param by
     * @param attribute
     * @param expectedText
     * @param matchCase
     * @throws Exception
     */
    public void verifyElementAttributeText(By by, String attribute, String expectedText, boolean matchCase) throws Exception {
        waitForElementToLoadBy(by, false, AutomationData.WAIT_TIME_5S);
        verifyElementAttributeText(findElementBy(by), attribute, expectedText, matchCase);
    }

    /**
     * Verify Element Attribute Text
     *
     * @param element
     * @param attribute
     * @param expectedText
     * @throws Exception
     */
    public void verifyElementAttributeText(WebElement element, String attribute, String expectedText) throws Exception {
        verifyElementAttributeText(element, attribute, expectedText, true);
    }

    /**
     * Verify Element Attribute Text
     *
     * @param element
     * @param attribute
     * @param expectedText
     * @param matchCase
     * @throws Exception
     */
    public void verifyElementAttributeText(WebElement element, String attribute, String expectedText, boolean matchCase) throws Exception {
        String actualText = replaceNBSP(element.getAttribute(attribute));

        if (!matchCase)
            assertTrue(actualText.toLowerCase().contains(expectedText.trim().toLowerCase()),
                    String.format("Actual text '%s' for attribute %s does not contain expected text '%s'", actualText, attribute, expectedText));
        else
            assertTrue(actualText.contains(expectedText.trim()),
                    String.format("Actual text '%s' for attribute %s does not contain expected text '%s'", actualText, attribute, expectedText));
    }

    /**
     * Verify Element Attribute Text only alphanumeric
     *
     * @param element
     * @param attribute
     * @param expectedText
     * @param matchCase
     * @throws Exception
     */
    public void verifyElementAttributeTextAlphanumeric(WebElement element, String attribute, String expectedText, boolean matchCase) throws Exception {
        String actualText = replaceNBSP(element.getAttribute(attribute).replaceAll("[^\\p{IsAlphabetic}\\p{IsDigit}]", ""));
        expectedText = replaceNBSP(expectedText.replaceAll("[^\\p{IsAlphabetic}\\p{IsDigit}]", ""));

        if (!matchCase)
            assertTrue(actualText.toLowerCase().contains(expectedText.trim().toLowerCase()),
                    String.format("Actual text '%s' for attribute %s does not contain expected text '%s'", actualText, attribute, expectedText));
        else
            assertTrue(actualText.contains(expectedText.trim()),
                    String.format("Actual text '%s' for attribute %s does not contain expected text '%s'", actualText, attribute, expectedText));
    }

    /**
     * Verify Inner Text
     *
     * @param by
     * @param expectedText
     * @throws Exception
     */
    public void verifyInnerText(By by, String expectedText) throws Exception {
        verifyInnerText(by, expectedText, true);
    }

    /**
     * Verify Inner Text
     *
     * @param by
     * @param expectedText
     * @param matchCase
     * @throws Exception
     */
    public void verifyInnerText(By by, String expectedText, boolean matchCase) throws Exception {
        verifyElementAttributeText(by, "innerText", expectedText, matchCase);
    }

    /**
     * Verify Inner Text
     *
     * @param element
     * @param expectedText
     * @throws Exception
     */
    public void verifyInnerText(WebElement element, String expectedText) throws Exception {
        verifyInnerText(element, expectedText, true);
    }

    /**
     * Verify Inner Text
     *
     * @param element
     * @param expectedText
     * @param matchCase
     * @throws Exception
     */
    public void verifyInnerText(WebElement element, String expectedText, boolean matchCase) throws Exception {
        verifyElementAttributeText(element, "innerText", expectedText, matchCase);
    }

    /**
     * Verify Aria Label
     *
     * @param by
     * @param expectedText
     * @throws Exception
     */
    public void verifyAriaLabel(By by, String expectedText) throws Exception {
        verifyAriaLabel(by, expectedText, true);
    }

    /**
     * Verify Aria Label
     *
     * @param by
     * @param expectedText
     * @param matchCase
     * @throws Exception
     */
    public void verifyAriaLabel(By by, String expectedText, boolean matchCase) throws Exception {
        verifyElementAttributeText(by, "aria-label", expectedText, matchCase);
    }

    /**
     * Verify Aria Label
     *
     * @param element
     * @param expectedText
     * @throws Exception
     */
    public void verifyAriaLabel(WebElement element, String expectedText) throws Exception {
        verifyAriaLabel(element, expectedText, true);
    }

    /**
     * Verify Aria Label
     *
     * @param element
     * @param expectedText
     * @param matchCase
     * @throws Exception
     */
    public void verifyAriaLabel(WebElement element, String expectedText, boolean matchCase) throws Exception {
        verifyElementAttributeText(element, "aria-label", expectedText, matchCase);
    }

    /**
     * Verify Aria Label
     *
     * @param by
     * @param expectedText
     * @throws Exception
     */
    public void verifyAltText(By by, String expectedText) throws Exception {
        verifyAltText(by, expectedText, true);
    }

    /**
     * Verify Aria Label
     *
     * @param by
     * @param expectedText
     * @param matchCase
     * @throws Exception
     */
    public void verifyAltText(By by, String expectedText, boolean matchCase) throws Exception {
        verifyElementAttributeText(by, "alt", expectedText, matchCase);
    }

    /**
     * Verify Aria Label
     *
     * @param element
     * @param expectedText
     * @throws Exception
     */
    public void verifyAltText(WebElement element, String expectedText) throws Exception {
        verifyAltText(element, expectedText, true);
    }

    /**
     * Verify Aria Label
     *
     * @param element
     * @param expectedText
     * @param matchCase
     * @throws Exception
     */
    public void verifyAltText(WebElement element, String expectedText, boolean matchCase) throws Exception {
        verifyElementAttributeText(element, "alt", expectedText, matchCase);
    }

    /**
     * Verify Element Text
     *
     * @param by
     * @param expectedText
     * @throws Exception
     */
    public void verifyElementText(By by, String expectedText) throws Exception {
        verifyElementText(by, expectedText, true);
    }

    /**
     * Verify Element Text
     *
     * @param by
     * @param expectedText
     * @param matchCase
     * @throws Exception
     */
    public void verifyElementText(By by, String expectedText, boolean matchCase) throws Exception {
        verifyElementText(findElementBy(by), expectedText, matchCase, false);
    }

    /**
     * Verify Element Text
     * @param by
     * @param expectedText
     * @param matchCase
     * @param scrollToElement
     * @throws Exception
     */
    public void verifyElementText(By by, String expectedText, boolean matchCase, boolean scrollToElement) throws Exception {
        waitForElementToLoadBy(by, false, AutomationData.WAIT_TIME_5S);
        verifyElementText(findElementBy(by), expectedText, matchCase, scrollToElement);
    }

    /**
     * Verify Element Text
     *
     * @param element
     * @param expectedText
     * @throws Exception
     */
    public void verifyElementText(WebElement element, String expectedText) throws Exception {
        verifyElementText(element, expectedText, true);
    }

    /**
     * Verify Element Text
     *
     * @param element
     * @param expectedText
     * @param matchCase
     * @throws Exception
     */
    public void verifyElementText(WebElement element, String expectedText, boolean matchCase) throws Exception {
        verifyElementText(element, expectedText, matchCase, false);
    }

    /**
     * Verify Element Text
     * @param element
     * @param expectedText
     * @param matchCase
     * @param scrollToElement
     * @throws Exception
     */
    public void verifyElementText(WebElement element, String expectedText, boolean matchCase, boolean scrollToElement) throws Exception {
        if (scrollToElement)
            scrollToElement(element);

        String actualText = replaceNBSP(element.getText());
        expectedText = replaceNBSP(expectedText);

        if (!matchCase)
            assertTrue(actualText.toLowerCase().contains(expectedText.trim().toLowerCase()),
                    String.format("Actual Text '%s' does not contain expected Text '%s'", actualText, expectedText));
        else
            assertTrue(actualText.contains(expectedText.trim()),
                    String.format("Actual Text '%s' does not contain expected Text '%s'", actualText, expectedText));
    }

    /**
     * Verify Element Exist
     *
     * @param by
     * @throws Exception
     */
    public void verifyElementExist(By by) throws Exception {
        assertTrue(isElementExists(by),
                String.format("Element with by %s do not exist.", by.toString()));
    }

    /**
     * Get Element Text
     *
     * @param by
     * @return element.getText()
     * @throws Exception
     */
    public String getElementText(By by) throws Exception {
        WebElement element = findElementBy(by);
        return getElementText(element);
    }

    /**
     * Get Element Text
     *
     * @param element
     * @return element.getText()
     * @throws Exception
     */
    public String getElementText(WebElement element) throws Exception {
        return replaceNBSP(element.getText());
    }

    /**
     * Get Dynamic Locator By ID
     *
     * @param locator
     * @param index
     * @return
     */
    public By getDynamicLocatorByID(String locator, int index) {
        return getDynamicLocatorByID(locator, index, null);
    }

    /**
     * Get Dynamic Locator By ID
     *
     * @param locator
     * @param index
     * @param parentLocatorBy
     * @return
     */
    public By getDynamicLocatorByID(String locator, int index, By parentLocatorBy) {
        if (parentLocatorBy != null) {
            locator = String.format(".//*[contains(@id,'%s')]", locator);
            return new ByChained(parentLocatorBy, By.xpath(String.format(locator, index)));
        }

        locator = String.format("//*[contains(@id,'%s')]", locator);
        return By.xpath(String.format(locator, index));
    }

    /**
     * Get Xpath Dynamically By Index
     *
     * @param locator
     * @param index
     * @return
     */
    public By getXpathDynamicallyByIndex(String locator, int index) {
        return By.xpath(String.format(locator, index));
    }

    /**
     * Check Checkbox Checked Status
     *
     * @param by
     * @return True/False
     * @throws Exception
     */
    public boolean checkCheckboxCheckedStatus(By by) throws Exception {
        return checkCheckboxCheckedStatus(findElementBy(by));
    }

    /**
     * Check Checkbox Checked Status
     *
     * @return True/False
     * @throws Exception
     */
    public boolean checkCheckboxCheckedStatus(WebElement checkbox) throws Exception {
        try {
            return checkbox.isSelected();
        } catch (Exception ex) {
            Logger.logComment("Either the checkbox %s is not available or it does not have checked attribute.");
        }

        return false;
    }

    /**
     * Clear and Send Keys to TextBox
     *
     * @param by
     * @param keys
     * @param maxLength
     * @throws Exception
     */
    public void clearAndSendKeysToTextBox(By by, String keys, int maxLength) throws Exception {
        clearAndSendKeysToTextBox(by, keys, maxLength, false);
    }

    /**
     * Clear and Send Keys to TextBox
     *
     * @param by
     * @param keys
     * @param maxLength
     * @param scrollToElement
     * @throws Exception
     */
    public void clearAndSendKeysToTextBox(By by, String keys, int maxLength, boolean scrollToElement) throws Exception {
        WebElement element = findElementBy(by);
        clearAndSendKeysToTextBox(element, keys, maxLength, scrollToElement);
    }

    /**
     * Clear and Send Keys to TextBox
     *
     * @param element
     * @param keys
     * @param maxLength
     * @throws Exception
     */
    public void clearAndSendKeysToTextBox(WebElement element, String keys, int maxLength) throws Exception {
        clearAndSendKeysToTextBox(element, keys, maxLength, false);
    }

    /**
     * Clear and Send Keys to TextBox
     *
     * @param element
     * @param keys
     * @param maxLength
     * @param scrollToElement
     * @throws Exception
     */
    public void clearAndSendKeysToTextBox(WebElement element, String keys, int maxLength, boolean scrollToElement) throws Exception {
        Logger.logComment(String.format("Clear TextBox and Send Keys (%s)", keys));
        if (scrollToElement)
            scrollToElement(element);

        maxLength = maxLength + 2;
        element.click();
        element.sendKeys(Keys.END);
        for (int i = 0; i <= maxLength; i++)
            element.sendKeys(Keys.BACK_SPACE);
        element.sendKeys(keys);
        element.sendKeys(Keys.TAB);
    }

    /**
     * Clear and Send Keys to Currency Input
     *
     * @param by
     * @param keys
     * @throws Exception
     */
    public void clearAndSendKeysToCurrencyInput(By by, String keys) throws Exception {
        clearAndSendKeysToCurrencyInput(by, keys, false);
    }

    /**
     * Clear and Send Keys to Currency Input
     *
     * @param by
     * @param keys
     * @param scrollToElement
     * @throws Exception
     */
    public void clearAndSendKeysToCurrencyInput(By by, String keys, boolean scrollToElement) throws Exception {
        Logger.logComment(String.format("Clear (%s) and Send Keys (%s)", by.toString(), keys));

        // Actual input type='number'
        WebElement element = findElementBy(by);
        element.click();
        element.sendKeys(Keys.END);
        for (int i = 0; i <= 20; i++)
            element.sendKeys(Keys.BACK_SPACE);

        for (char c : keys.toCharArray())
            element.sendKeys(String.valueOf(c));

        element.sendKeys(Keys.TAB);
    }

    /**
     * Clear and Send Keys to Currency Input
     *
     * @param by
     * @param amount
     * @throws Exception
     */
    public void clearAndSendKeysToCurrencyInput(By by, BigDecimal amount) throws Exception {
        clearAndSendKeysToCurrencyInput(by, amount, false);
    }

    /**
     * Clear and Send Keys to Currency Input
     *
     * @param by
     * @param amount
     * @param scrollToElement
     * @throws Exception
     */
    public void clearAndSendKeysToCurrencyInput(By by, BigDecimal amount, boolean scrollToElement) throws Exception {

        String strAmount = amount.toString();

        // TODO: May need to add in R2
        if (isFrench())
            strAmount = amount.toString().replace('.', ',');

        Logger.logComment(String.format("clearAndSendKeysToCurrencyInput received amount='%s' and passed %s to clearAndSendKeysToCurrencyInput as string.",
                amount, strAmount));

        clearAndSendKeysToCurrencyInput(by, strAmount, scrollToElement);
    }

    /**
     * Clear TextBox
     *
     * @param by
     * @param maxLength
     * @throws Exception
     */
    public void clearTextBox(By by, int maxLength) throws Exception {
        clearTextBox(by, maxLength, false);
    }

    /**
     * Clear TextBox
     *
     * @param by
     * @param maxLength
     * @param scrollToElement
     * @throws Exception
     */
    public void clearTextBox(By by, int maxLength, boolean scrollToElement) throws Exception {
        WebElement element = findElementBy(by);
        clearTextBox(element, maxLength, scrollToElement);
    }

    /**
     * Clear TextBox
     *
     * @param element
     * @param maxLength
     * @throws Exception
     */
    public void clearTextBox(WebElement element, int maxLength) throws Exception {
        clearTextBox(element, maxLength, false);
    }

    /**
     * Clear TextBox
     *
     * @param element
     * @param maxLength
     * @param scrollToElement
     * @throws Exception
     */
    public void clearTextBox(WebElement element, int maxLength, boolean scrollToElement) throws Exception {
        Logger.logComment(String.format("Clear TextBox"));
        if (scrollToElement)
            scrollToElement(element);

        maxLength = maxLength + 2;
        element.click();
        element.sendKeys(Keys.END);
        for (int i = 0; i <= maxLength; i++)
            element.sendKeys(Keys.BACK_SPACE);
        element.sendKeys(Keys.TAB);
    }

    /**
     * Clear Currency Input
     *
     * @param by
     * @throws Exception
     */
    public void clearCurrencyInput(By by) throws Exception {
        clearCurrencyInput(by, false);
    }

    /**
     * Clear Currency Input
     *
     * @param by
     * @param scrollToElement
     * @throws Exception
     */
    public void clearCurrencyInput(By by, boolean scrollToElement) throws Exception {
        Logger.logComment(String.format("Clear Currency Input (%s)", by.toString()));

        // Currency format holder type='text'
        WebElement currencyFormatHolder = findElementBy(by);
        if (scrollToElement)
            scrollToElement(currencyFormatHolder);

        // After the click on format holder input the user input filed type='number' will be displayed
        currencyFormatHolder.click();

        // Actual input type='number'
        WebElement element = findElementBy(by);
        element.click();
        element.sendKeys(Keys.END);
        for (int i = 0; i <= 20; i++)
            element.sendKeys(Keys.BACK_SPACE);
        element.sendKeys(Keys.TAB);
    }

    /**
     * Select Dropdown By Index
     *
     * @param by
     * @param index
     * @throws Exception
     */
    public void selectDropdownByIndex(By by, int index) throws Exception {
        selectDropdownByIndex(by, index, false);
    }

    /**
     * Select Dropdown By Index
     *
     * @param by
     * @param index
     * @param scrollToDropdown
     * @throws Exception
     */
    public void selectDropdownByIndex(By by, int index, boolean scrollToDropdown) throws Exception {
        WebElement dropdown = findElementBy(by);
        selectDropdownByIndex(dropdown, index, scrollToDropdown);
    }

    /**
     * Select Dropdown By Index
     *
     * @param dropdown
     * @param index
     * @throws Exception
     */
    public void selectDropdownByIndex(WebElement dropdown, int index) throws Exception {
        selectDropdownByIndex(dropdown, index, false);
    }

    /**
     * Select Dropdown By Index
     *
     * @param dropdown
     * @param index
     * @param scrollToDropdown
     * @throws Exception
     */
    public void selectDropdownByIndex(WebElement dropdown, int index, boolean scrollToDropdown) throws Exception {
        if (scrollToDropdown)
            scrollToElement(dropdown);

        Select select = new Select(dropdown);
        select.selectByIndex(index);
    }

    /**
     * Select Dropdown By Value
     *
     * @param by
     * @param value
     * @throws Exception
     */
    public void selectDropdownByValue(By by, String value) throws Exception {
        selectDropdownByValue(by, value, false);
    }

    /**
     * Select Dropdown By Value
     *
     * @param by
     * @param value
     * @param scrollToDropdown
     * @throws Exception
     */
    public void selectDropdownByValue(By by, String value, boolean scrollToDropdown) throws Exception {
        WebElement dropdown = findElementBy(by);
        selectDropdownByValue(dropdown, value, scrollToDropdown);
    }

    /**
     * Select Dropdown By Value
     *
     * @param dropdown
     * @param value
     * @throws Exception
     */
    public void selectDropdownByValue(WebElement dropdown, String value) throws Exception {
        selectDropdownByValue(dropdown, value, false);
    }

    /**
     * Select Dropdown By Value
     *
     * @param dropdown
     * @param value
     * @param scrollToDropdown
     * @throws Exception
     */
    public void selectDropdownByValue(WebElement dropdown, String value, boolean scrollToDropdown) throws Exception {
        if (scrollToDropdown)
            scrollToElement(dropdown);

        Select select = new Select(dropdown);
        select.selectByValue(value);
    }

    /**
     * Select Dropdown By Visible Text
     *
     * @param by
     * @param text
     * @throws Exception
     */
    public void selectDropdownByVisibleText(By by, String text) throws Exception {
        selectDropdownByVisibleText(by, text, false);
    }

    /**
     * Select Dropdown By Visible Text
     *
     * @param by
     * @param text
     * @param scrollToDropdown
     * @throws Exception
     */
    public void selectDropdownByVisibleText(By by, String text, boolean scrollToDropdown) throws Exception {
        WebElement dropdown = findElementBy(by);
        selectDropdownByVisibleText(dropdown, text, scrollToDropdown);
    }

    /**
     * Select Dropdown By Visible Text
     *
     * @param dropdown
     * @param text
     * @throws Exception
     */
    public void selectDropdownByVisibleText(WebElement dropdown, String text) throws Exception {
        selectDropdownByVisibleText(dropdown, text, false);
    }

    /**
     * Select Dropdown By Visible Text
     *
     * @param dropdown
     * @param text
     * @param scrollToDropdown
     * @throws Exception
     */
    public void selectDropdownByVisibleText(WebElement dropdown, String text, boolean scrollToDropdown) throws Exception {
        if (scrollToDropdown)
            scrollToElement(dropdown);

        Select select = new Select(dropdown);
        //select.selectByVisibleText(text);

        for (int i = 0; i < select.getOptions().size(); i++) {
            try {
                WebElement option = select.getOptions().get(i);

                if (replaceNBSP(option.getText())
                        .toLowerCase()
                        .equals(replaceNBSP(text).toLowerCase())) {
                    select.selectByIndex(i);
                    break;
                }
            }
            catch (java.lang.IndexOutOfBoundsException ex)
            {
                Logger.logComment(ex.getMessage());
                Logger.logComment(String.format("Dropdown selectByIndex:%s failed for text:%s", i, text));

                dropdown.click();
                Thread.sleep(AutomationData.WAIT_TIME_5_MS);
                select.selectByVisibleText(text);
            }
        }
    }

    /**
     * Select Dropdown By Partial Visible Text
     *
     * @param elementAttr
     * @param partialText
     */
    public void selectOptionByPartialText(By elementAttr, String partialText) throws Exception {
        WebElement dropdown = findElementBy(elementAttr);
        Select select = new Select(dropdown);
        select.getOptions().parallelStream().filter(option -> option.getAttribute("textContent").toLowerCase().contains(partialText.toLowerCase()))
                .findFirst().ifPresent(option -> select.selectByVisibleText(option.getAttribute("textContent")));
    }

    /**
     * Get Dropdown Selected Option Text
     *
     * @param by
     * @throws Exception
     */
    public String getDropdownSelectedOptionText(By by) throws Exception {
        return getDropdownSelectedOptionText(by, false);
    }

    /**
     * Get Dropdown Selected Option Text
     *
     * @param by
     * @param scrollToDropdown
     * @throws Exception
     */
    public String getDropdownSelectedOptionText(By by, boolean scrollToDropdown) throws Exception {
        return getDropdownSelectedOptionText(findElementBy(by), scrollToDropdown);
    }

    /**
     * Get Dropdown Selected Option Text
     *
     * @param dropdown
     * @throws Exception
     */
    public String getDropdownSelectedOptionText(WebElement dropdown) throws Exception {
        return getDropdownSelectedOptionText(dropdown, false);
    }

    /**
     * Get Dropdown Selected Option Text
     *
     * @param dropdown
     * @param scrollToDropdown
     * @throws Exception
     */
    public String getDropdownSelectedOptionText(WebElement dropdown, boolean scrollToDropdown) throws Exception {
        if (scrollToDropdown)
            scrollToElement(dropdown);

        Select select = new Select(dropdown);
        return select.getFirstSelectedOption().getText();
    }

    /**
     * Get Data From Text Box
     *
     * @param by
     * @return
     * @throws Exception
     */
    public String getDataFromTextBox(By by) throws Exception {
        waitForElementToLoadBy(by, false, AutomationData.WAIT_TIME_5S);
        WebElement textBox = findElementBy(by);
        return getDataFromTextBox(textBox);
    }

    /**
     * Get Data From Text Box
     *
     * @param textBox
     * @return
     * @throws Exception
     */
    public String getDataFromTextBox(WebElement textBox) throws Exception {
        return replaceNBSP(textBox.getAttribute("value"));
    }

    /**
     * Get Formatted/Unformatted Amount From Currency Input
     *
     * @param by
     * @param formatted
     * @return
     * @throws Exception
     */
    public String getAmountFromCurrencyInput(By by, boolean formatted) throws Exception {
        return getAmountFromCurrencyInput(by, formatted, false);
    }

    /**
     * Get Formatted/Unformatted Amount From Currency Input
     *
     * @param by
     * @param formatted
     * @param scrollToElement
     * @return
     * @throws Exception
     */
    public String getAmountFromCurrencyInput(By by, boolean formatted, boolean scrollToElement) throws Exception {
        waitForElementToLoadBy(by, false, AutomationData.WAIT_TIME_5S);

        Logger.logComment(String.format("Get Unformatted Amount From Currency Input (%s)", by.toString()));

        // Currency format holder type='text'
        WebElement currencyFormatHolder = findElementBy(by);
        if (scrollToElement)
            scrollToElement(currencyFormatHolder);

        // After the click on format holder input the user input filed type='number' will be displayed
        currencyFormatHolder.click();

        // Actual input type='number'
        WebElement element = findElementBy(by);
        element.click();

        if (!formatted)
            return replaceNBSP(element.getAttribute("value"));

        // Tab out to get formatted currency
        element.sendKeys(Keys.TAB);
        return replaceNBSP(findElementBy(by).getAttribute("value"));
    }

    /**
     * Verify Text Box Data
     *
     * @param by
     * @param expectedText
     * @param ignoreCase
     * @throws Exception
     */
    public void verifyTextBoxData(By by, String expectedText, boolean ignoreCase) throws Exception {
        String actualText = getDataFromTextBox(by);
        if (ignoreCase)
            assertTrue(actualText.toLowerCase().contains(expectedText.trim().toLowerCase()),
                    String.format("Actual Text '%s' does not contain expected Text '%s'", actualText, expectedText));
        else
            assertTrue(actualText.contains(expectedText.trim()),
                    String.format("Actual Text '%s' does not contain expected Text '%s'", actualText, expectedText));
    }

    /**
     * Verify Currency Input Format
     *
     * @param by
     * @param expectedText
     * @throws Exception
     */
    public void verifyCurrencyInputFormat(By by, String expectedText) throws Exception {
        String actualText = getAmountFromCurrencyInput(by, true);
        assertTrue(actualText.contains(expectedText.trim()),
                String.format("Actual Text '%s' does not contain expected Text '%s'", actualText, expectedText));
    }

    /**
     * Wipe out and Send Keys to TextBox
     *
     * @param by
     * @param keys
     * @throws Exception
     */
    public void wipeOutAndSendKeysToTextBox(By by, String keys) throws Exception {
        wipeOutAndSendKeysToTextBox(by, keys, false);
    }

    /**
     * Wipe out and Send Keys to TextBox
     *
     * @param by
     * @param keys
     * @param scrollToElement
     * @throws Exception
     */
    public void wipeOutAndSendKeysToTextBox(By by, String keys, boolean scrollToElement) throws Exception {
        WebElement element = findElementBy(by);
        wipeOutAndSendKeysToTextBox(element, keys, scrollToElement);
    }

    /**
     * Wipe out and Send Keys to TextBox
     *
     * @param element
     * @param keys
     * @throws Exception
     */
    public void wipeOutAndSendKeysToTextBox(WebElement element, String keys) throws Exception {
        wipeOutAndSendKeysToTextBox(element, keys, false);
    }

    /**
     * Wipe out and Send Keys to TextBox
     *
     * @param element
     * @param keys
     * @param scrollToElement
     * @throws Exception
     */
    public void wipeOutAndSendKeysToTextBox(WebElement element, String keys, boolean scrollToElement) throws Exception {
        if (scrollToElement)
            scrollToElement(element);

        element.click();
        element.clear();
        element.sendKeys(Keys.TAB);
        element.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
        element.sendKeys(Keys.TAB);
        element.sendKeys(keys);
        element.sendKeys(Keys.TAB);
    }

    /**
     * Wipe out TextBox
     *
     * @param by
     * @throws Exception
     */
    public void wipeOutTextBox(By by) throws Exception {
        wipeOutTextBox(by, false);
    }

    /**
     * Wipe out TextBox
     *
     * @param by
     * @param scrollToElement
     * @throws Exception
     */
    public void wipeOutTextBox(By by, boolean scrollToElement) throws Exception {
        WebElement element = findElementBy(by);
        wipeOutTextBox(element, scrollToElement);
    }

    /**
     * Wipe out TextBox
     *
     * @param element
     * @throws Exception
     */
    public void wipeOutTextBox(WebElement element) throws Exception {
        wipeOutTextBox(element, false);
    }

    /**
     * Wipe out TextBox
     *
     * @param element
     * @param scrollToElement
     * @throws Exception
     */
    public void wipeOutTextBox(WebElement element, boolean scrollToElement) throws Exception {
        if (scrollToElement)
            scrollToElement(element);

        element.click();
        element.clear();
        element.sendKeys(Keys.TAB);
        element.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
        element.sendKeys(Keys.TAB);
    }

    /**
     * Verify value
     *
     * @param expectedLocator
     * @param expectedRegex
     * @throws Exception
     */
    public void verifyValueByExpectedLocatorAndRegex(By expectedLocator, String expectedRegex) throws Exception {
        WebElement elm = findElementBy(expectedLocator);
        scrollToElement(elm);
        String sActualString = replaceNBSP(elm.getText());
        Boolean isPatternMatches = isPatternMatches(sActualString, expectedRegex);
        if (isPatternMatches) {
            Logger.logComment(String.format("Value '%s' matched with Regex pattern", sActualString));
        } else {
            Logger.logComment(String.format("Value '%s' is not as per specifications", sActualString));
            Assert.fail(String.format("Value '%s' is not as per specifications", sActualString));
        }
    }

    /**
     * Get Dorpdown Options
     *
     * @param by
     * @return
     * @throws Exception
     */
    public List<WebElement> getDorpdownOptions(By by) throws Exception {
        return getDorpdownOptions(findElementBy(by));
    }

    /**
     * Get Dorpdown Options
     *
     * @param element
     * @return
     * @throws Exception
     */
    public List<WebElement> getDorpdownOptions(WebElement element) throws Exception {
        return (new Select(element)).getOptions();
    }

    /**
     * Get Contains Text By
     *
     * @param text
     * @return By
     * @throws Exception
     */
    public By getContainsTextBy(String text) throws Exception {
        return By.xpath(String.format("//*[text()[contains(., \"%s\")]]", text));
    }

    /**
     * Wait for Presence of an Element, scroll to it and then wait for it to load By Locator
     * the Method will check if Element is present in DOM, Scroll to the Element and check if it is displayed
     * This method help scrolling to elements that are not in the view PORT
     * waitForElementToLoadBy - Fails is the element is not in view PORT
     *
     * @param elementLocator By Locator
     * @param secsToWait     seconds to wait for element
     * @throws Exception
     */
    protected void waitForElementToPresentAndDisplayed(By elementLocator, int secsToWait) throws Exception {
        waitForAnElementPresenceToBeLocatedBy(elementLocator, secsToWait);
        scrollToElement(elementLocator);
        waitForElementToLoadBy(elementLocator, true, secsToWait);
    }

    /**
     * Wait for Element to load - In cases we don't have the By Object
     *
     * @param element       Element to wait For
     * @param waitToDisplay Wait to Display (True/False)
     * @param secsToWait    Seconds to wait for element
     * @throws Exception
     */
    protected void waitForElementToLoad(WebElement element, boolean waitToDisplay, int secsToWait) throws Exception {
        Logger.logAction(String.format("Waiting for Element with By '%s' to load", element));

        // Convert secs to ms
        int msToWait = secsToWait * 1000;
        Date timeToWaitUntil = new Date(Calendar.getInstance().getTimeInMillis() + (msToWait));

        // loop to wait for element to appear
        while (true) {
            try {
                WebElement waitElement = element;
                long loadTime = msToWait - (timeToWaitUntil.getTime() - new Date().getTime());
                // check if element is displayed on screen
                if (waitToDisplay) {
                    if (waitElement.isDisplayed()) {
                        Logger.logComment(String.format("Found Element by locator '%s', in '%s' ms time", element, loadTime));
                        break;
                    } else {
                        Logger.logWarning(String.format("Element '%s' NOT displayed on screen, will retry", element));
                    }
                } else {
                    Logger.logComment(String.format("Found Element by locator '%s', in '%s' ms time and do not check for element to be displayed on screen", element, loadTime));
                    break;
                }
            } catch (Exception ex) {
                Logger.logWarning(String.format("Element '%s' NOT displayed on screen, will retry", element));
            }

            // Break if element still on screen after wait time.
            if (new Date().after(timeToWaitUntil)) {
                //printDOMtoLog();
                Logger.logWarning(String.format("Element(`%s`) NOT displayed on screen after %d milliseconds. Throwing an exception now", element, msToWait));
                throw new Exception(String.format("Element(`%s`) NOT displayed on screen after %d milliseconds. Throwing an exception now", element, msToWait));
            }
        }
    }

    /**
     * Accept the alert message if seen on Browser
     */
    public static void acceptBrowserAlert() {
        try {
            Alert alert = getDriver().switchTo().alert();
            Logger.logWarning("Alert seen will Accept and move on");
            alert.accept();
        } catch (Exception e) {
            Logger.logComment("Alert was not present");
        }
    }

    /**
     * Returns cookie object in string format
     *
     * @throws Exception
     */
    public String getBrowserCookie(String cookieName) throws Exception {
        Cookie cookie = null;
        try {
            int retry = 0;
            while (getDriver().manage().getCookieNamed(cookieName) == null && retry < 3) {
                retry++;
                Thread.sleep(1000);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        cookie = getDriver().manage().getCookieNamed(cookieName);
        if (cookie == null) {
            Logger.logComment(String.format("%s cookie was not found", cookieName));
            return null;
        } else {
            Logger.logComment(String.format("%s value is %s", cookieName, cookie.toString()));
        }
        return getDriver().manage().getCookieNamed(cookieName).toString();
    }

    /**
     * set JESSIONID value in browser ** ONLY WORKS IN CHROME **
     *
     * @throws Exception
     */
    public String setJSessionIDCookie(String jSessionID) throws Exception {
        String jSessionWithExistingJVM = getJSessionWithExistingJVM();
        String jSessionWithNewJVM = jSessionWithExistingJVM.split(":")[0] + ":" + jSessionID;
        Cookie deleteCookie = getDriver().manage().getCookieNamed("JSESSIONID");
        getDriver().manage().deleteCookie(deleteCookie);
        Cookie addCookie = new Cookie("JSESSIONID", jSessionWithNewJVM);
        Logger.logComment(String.format("Adding cookie %s", addCookie.toString()));
        getDriver().manage().addCookie(addCookie);

        globalJSessionID.set(jSessionWithNewJVM);

        return jSessionWithNewJVM;
    }

    /**
     * set cdbbossiteidValue cookie in browser ** ONLY WORKS IN CHROME **
     *
     * @throws Exception
     */
    public String setCdbbossiteidCookie(String cdbbossiteidValue) throws Exception {
        Cookie deleteCookie = getDriver().manage().getCookieNamed("cdbbossiteId");
        try {
            getDriver().manage().deleteCookie(deleteCookie);
        } catch (Exception e){
            e.printStackTrace();
            Logger.logWarning("Cookie cdbbossiteId was not found");
        }
        Cookie addCookie = new Cookie("cdbbossiteId", cdbbossiteidValue);
        Logger.logComment(String.format("Adding cookie %s", addCookie.toString()));
        getDriver().manage().addCookie(addCookie);
        globalCdbbossiteID.set(cdbbossiteidValue);
        return cdbbossiteidValue;
    }

    /**
     * set cdbbosdc cookie in browser ** ONLY WORKS IN CHROME **
     *
     * @throws Exception
     */
    public String setCdbBosDcCookie(String cdbbosdc) throws Exception {
        Cookie deleteCookie = getDriver().manage().getCookieNamed("cdbbosdc");
        getDriver().manage().deleteCookie(deleteCookie);
        Cookie addCookie = new Cookie("cdbbosdc", cdbbosdc);
        Logger.logComment(String.format("Adding cookie %s", addCookie.toString()));
        getDriver().manage().addCookie(addCookie);
        globalCdbBosDc.set(cdbbosdc);
        return cdbbosdc;
    }

    /**
     * set BLT cookie value in browser ** ONLY WORKS IN CHROME **
     * BLT: BOS Lane Testing
     *
     * @throws Exception
     */
    public String setBLTCookie(String blt) throws Exception {
        Cookie deleteCookie = getDriver().manage().getCookieNamed("BLT");
        try {
            getDriver().manage().deleteCookie(deleteCookie);
        } catch (Exception ex) {
            Logger.logWarning("Cookie BLT was not found");
        }
        Cookie addCookie = new Cookie("BLT", blt);
        Logger.logComment(String.format("Adding BLT cookie '%s'", addCookie));
        getDriver().manage().addCookie(addCookie);
        globalBLTCookie.set(blt);
        return blt;
    }

    /**
     * set cdbbossiteid cookie value in browser ** ONLY WORKS IN CHROME **
     * @throws Exception
     */
    public void verifyCdbbossiteidCookie() throws Exception {
        String actualCdbbossiteID = getCdbbossiteIdWithExistingJVM();
        actualCdbbossiteID = actualCdbbossiteID.split("=")[1];
        actualCdbbossiteID = actualCdbbossiteID.split(";")[0];
        String expectedCdbbossiteID = globalCdbbossiteID.get();

        Logger.logComment("actualCdbbossiteID: " + actualCdbbossiteID);
        Logger.logComment("expectedCdbbossiteID: " + expectedCdbbossiteID);

        // This is required only to Publish the actual CdbbossiteId info on Perfecto Dashboard Report
        Assert.assertEquals(actualCdbbossiteID, expectedCdbbossiteID, String.format("Actual and Expected CdbbossiteId do NOT match: %s and %s", actualCdbbossiteID, expectedCdbbossiteID));
 }

    /**
     * Get the existing JSESSIONID with JVM only
     *
     * @return JSESSIONID with JVM only
     * @throws Exception
     */
    public String getJSessionWithExistingJVM() throws Exception {
        String jSessionID = getBrowserCookie("JSESSIONID");
        if (jSessionID == null) {
            throw new Exception("JESSIONID Cookie could not be set as the value is null");
        }
        String[] arr = jSessionID.split("JSESSIONID=");
        return arr[1].split(";")[0];
    }

    /**
     * Get the existing cdbbossiteId
     *
     * @return cdbbossiteId with JVM only
     * @throws Exception
     */
    public String getCdbbossiteIdWithExistingJVM() throws Exception {
        String cdbbossiteID = getBrowserCookie("cdbbossiteId");
        if (cdbbossiteID == null) {
            throw new Exception("cdbbossiteId Cookie could not be set as the value is null");
        }

        return cdbbossiteID;
    }

    /**
     * Get the BLT cookie from Browser
     * BLT: BOS Lane Testing
     * @return BLT cookie from Browser
     * @throws Exception
     */
    public String getBLTCookieFromBrowser() throws Exception {
        String blt = getBrowserCookie("BLT");
        if (blt == null) {
            Logger.logWarning("BLT Cookie is not found");
        }
        return blt;
    }

    /**
     * Get Local Storage value for application from Browser based on Key
     *
     * @param key local storage key
     * @return Local Storage value for application from Browser based on Key
     * @throws Exception
     */
    public static String getLocalStorageKeyValue(String key) throws Exception {
        LocalStorage localStorage = getLocalStorage();
        return localStorage.getItem(key);
    }

    /**
     * Get the browser Local Storage value for browser language.
     *
     * @return Language code for browser's current language.
     * @throws Exception
     */
    public static String getBrowserLanguageCode() throws Exception {
        return getLocalStorageKeyValue(localStorageLanguage);
    }

    /**
     * Set Local Storage Key / Value for application from Browser
     *
     * @param key   - local storage key
     * @param value - local storage value
     * @throws Exception
     */
    public static void setLocalStorageKeyValue(String key, String value) throws Exception {
        LocalStorage localStorage = getLocalStorage();
        localStorage.setItem(key, value);
    }

    /**
     * Get Local Storage instance
     *
     * @return local storage instance
     * @throws Exception
     */
    public static LocalStorage getLocalStorage() throws Exception {
        RemoteExecuteMethod executeMethod = new RemoteExecuteMethod(getDriver());
        WebStorage webStorage = new RemoteWebStorage(executeMethod);
        return webStorage.getLocalStorage();
    }

    /**
     * Verify Content Contains Expected Text
     *
     * @param content
     * @param expectedText
     * @throws Exception
     */
    public void verifyContentContainsExpectedText(String content, String expectedText) throws Exception {
        verifyContentContainsExpectedText(content, expectedText, false);
    }

    /**
     * Verify Content Contains Expected Text
     *
     * @param content
     * @param expectedText
     * @param ignoreCase
     * @throws Exception
     */
    public void verifyContentContainsExpectedText(String content, String expectedText, boolean ignoreCase) throws Exception {
        if (ignoreCase)
            assertTrue(content.toLowerCase().contains(expectedText.trim().toLowerCase()),
                    String.format("Actual Text '%s' does not contain expected Text '%s'", content, expectedText));
        else
            assertTrue(content.contains(expectedText.trim()),
                    String.format("Actual Text '%s' does not contain expected Text '%s'", content, expectedText));
    }

    /**
     * Verify Content Contains Expected Text With Spaces Removed
     *
     * @param content
     * @param expectedText
     * @throws Exception
     */
    public void verifyContentContainsExpectedTextWithSpacesRemoved(String content, String expectedText) throws Exception {
        verifyContentContainsExpectedTextWithSpacesRemoved(content, expectedText, false);
    }

    /**
     * Verify Content Contains Expected Text With Spaces Removed
     *
     * @param content
     * @param expectedText
     * @param ignoreCase
     * @throws Exception
     */
    public void verifyContentContainsExpectedTextWithSpacesRemoved(String content, String expectedText, boolean ignoreCase) throws Exception {
        content = replaceNBSP(content)
                .replace(LocaleBase.Commons.openInNewTab, "")
                .replace(LocaleBase.Commons.openInNewTab.toLowerCase(), "")
                .replace(LocaleBase.Commons.openInNewTab.toUpperCase(), "")
                .replace("\n", "")
                .replace("\r", "")
                .replace(" ", "");

        expectedText = replaceNBSP(expectedText)
                .replace("\n", "")
                .replace("\r", "")
                .replace(" ", "");

        verifyContentContainsExpectedText(content, expectedText, ignoreCase);
    }

    /**
     * Verify Link Navigation in New Tab
     *
     * @param elementToClick
     * @param navigationUrlToVerify
     * @throws Exception
     */
    public void verifyLinkNavigation(By elementToClick, String navigationUrlToVerify) throws Exception {
        verifyLinkNavigation(elementToClick, navigationUrlToVerify, AutomationData.WAIT_TIME_4_MS);
    }

    /**
     * Verify Link Navigation in New Tab
     *
     * @param elementToClick
     * @param navigationUrlToVerify
     * @param milliSecondsWaitForWindowToOpen
     * @throws Exception
     */
    public void verifyLinkNavigation(By elementToClick, String navigationUrlToVerify, int milliSecondsWaitForWindowToOpen) throws Exception {
        String winHandleBefore = getDriver().getWindowHandle();
        String currentURL = "";

        common.scrollAndClickElement(elementToClick);
        Thread.sleep(milliSecondsWaitForWindowToOpen);

        for (String winHandle : getDriver().getWindowHandles()) {
            if (!winHandle.equals(winHandleBefore)) {
                getDriver().switchTo().window(winHandle);
                currentURL = getDriver().getCurrentUrl().toLowerCase();

                getDriver().close();
                getDriver().switchTo().window(winHandleBefore);

                assertTrue(currentURL.contains(navigationUrlToVerify.trim().toLowerCase()),
                        String.format("Url %s does not contains %s",
                                currentURL, navigationUrlToVerify.toLowerCase()));

                break;
            }
        }
    }

    /**
     * Copies bytes from the URL with urlLink to a file
     * destination The directories up to destination
     * will be created if they don't already exist.
     *
     * @param urlLink           the <code>URL</code>
     * @param destination       the non-directory <code>File</code> to write bytes to
     *                          (possibly overwriting), must not be {@code null}
     * @param connectionTimeout the number of milliseconds until this method
     *                          will timeout if no connection could be established to the <code>source</code>
     * @param readTimeout       the number of milliseconds until this method will
     *                          timeout if no data could be read from the <code>source</code>
     * @throws Exception if destination is a directory
     * @throws Exception if destination cannot be written
     * @throws Exception if destination needs creating but can't be
     * @throws Exception if an IO error occurs during copying
     **/
    public static void saveDownloadedFile(String urlLink, final File destination,
                                          final int connectionTimeout, final int readTimeout) throws Exception {
        // to avoid suncertificate error
        TrustManager[] trustAllCerts = new TrustManager[] { new X509TrustManager() {
            public java.security.cert.X509Certificate[] getAcceptedIssuers() { return null; }
            public void checkClientTrusted(X509Certificate[] certs, String authType) { }
            public void checkServerTrusted(X509Certificate[] certs, String authType) { }

        } };

        SSLContext sc = SSLContext.getInstance("SSL");
        sc.init(null, trustAllCerts, new java.security.SecureRandom());
        HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());

        // Create all-trusting host name verifier
        HostnameVerifier allHostsValid = new HostnameVerifier() {
            public boolean verify(String hostname, SSLSession session) { return true; }
        };
        // Install the all-trusting host verifier
        HttpsURLConnection.setDefaultHostnameVerifier(allHostsValid);

        Authenticator.setDefault(new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new
                        PasswordAuthentication(ProxyListener.proxyDomain + "\\" + ProxyListener.proxyUser, ProxyListener.proxyPassword.toCharArray());
            }
        });

        java.net.Proxy proxy = new java.net.Proxy(java.net.Proxy.Type.HTTP, new InetSocketAddress(ProxyListener.proxyHost, ProxyListener.proxyPort));
        URL u = new URL(urlLink);
        URLConnection connection = u.openConnection(proxy);

        connection.setConnectTimeout(connectionTimeout);
        connection.setReadTimeout(readTimeout);
        copyInputStreamToFile(connection.getInputStream(), destination);
    }

    /**
     * Wait for the new Window/Tab to open in the browser
     *
     * @param timeoutInSeconds
     * @return window open or not - true/false
     * @throws Exception
     */
    public boolean waitForNewBrowserWindow(int timeoutInSeconds) throws Exception {
        Logger.logAction("Waiting for New Window to load");
        boolean flag = false;
        int counter = 0;
        while (!flag) {
            try {
                Set<String> winId = getDriver().getWindowHandles();
                if (winId.size() > 1) {
                    Logger.logComment(String.format("New Window seen after '%s' seconds", counter));
                    return true;
                }
                Logger.logComment(String.format("New Window not seen will try again for '%s' time", counter));
                Thread.sleep(1000);
                counter++;
                if (counter > timeoutInSeconds) {
                    return flag;
                }
            } catch (Exception e) {
                throw new Exception(String.format("New Window NOT open on screen after %d seconds. Throwing an exception now", timeoutInSeconds));
            }
        }
        return flag;
    }

    /**
     * Perform click by using JavaScript executor
     *
     * @param elm
     * @throws Exception
     */
    public void javaScriptClick(WebElement elm) throws Exception {
        JavascriptExecutor js = (JavascriptExecutor) getDriver();
        js.executeScript("arguments[0].click();", elm);
    }

    /**
     * Extract number from a string
     *
     * @param str
     *
     */

    public int getNumberFromString(String str) {
        return Integer.parseInt(str.replaceAll("[^0-9]", ""));
    }

    /**
     * Waits for next page to load and checks its URL against the one intended.
     *
     * @param intendedURL
     * @throws Exception
     */
    public void waitForNextPageToLoad(String intendedURL) throws Exception {
        WebDriverWait wait = new WebDriverWait(getDriver(), AutomationData.WAIT_TIME_30S);
        wait.until(ExpectedConditions.urlContains(intendedURL));
    }

    /**
     * This method waits for Webdriver to lanuch a new window (expected number of window can be changed to any from parameter)
     * and the then switch to the new window and confirm visibility of an element from the new window
     * @param provideAnElementToBeVisible
     * @throws Exception
     */
    public void waitForNewLinkAndNavigateToIt(By provideAnElementToBeVisible, int numberOfWindows) throws Exception {
        String firstWindowHandle = getDriver().getWindowHandle();
        WebDriverWait wait = new WebDriverWait(getDriver(), AutomationData.WAIT_TIME_30S);
        wait.until(ExpectedConditions.numberOfWindowsToBe(numberOfWindows));
        Set<String> handles = getDriver().getWindowHandles();
        for (String handle : handles) {
            if (!handle.equals(firstWindowHandle)) {
                getDriver().switchTo().window(handle);
                wait.until(ExpectedConditions.visibilityOfElementLocated(provideAnElementToBeVisible));
                break;
            }
        }
    }

    /**
     * This method finds the first Shadow DOM element matching the CSS selector and returns it.
     * Moreover,this method performs a click operation on the first matching Shadow DOM element of the specified CSS locator.
     * @param rootLocator,elementLocator
     * @throws Exception
     */
    public void shadowDomFindAndClickElementBy(By rootLocator, By elementLocator) throws Exception {
        WebElement root = findElementBy(rootLocator);
        getDriver().manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        JavascriptExecutor jsExecutor = (JavascriptExecutor) getDriver();
        Map<Object, Object> shadowMap = (Map<Object, Object>) jsExecutor.executeScript("return arguments[0].shadowRoot", root);
        String shadowRootKey = (String) shadowMap.keySet().toArray()[0];
        String id = (String) shadowMap.get(shadowRootKey);
        RemoteWebElement shadowWebElement = new RemoteWebElement();
        shadowWebElement.setParent(getDriver());
        shadowWebElement.setId(id);
        WebElement continueButton = shadowWebElement.findElement(elementLocator);
        continueButton.click();
    }

    @Override
    protected void openPage(PageLocator pageLocator, Object... objects) {
        Assert.fail("openPage() not implemented yet");
    }

    /**
     * clear text from inputElement(by locator)
     *
     * @param locator
     * @throws Exception
     */
    public void clearTextWithBackSpace(By locator) throws Exception {
        WebElement element = findElementBy(locator);
        String inputTxt = findElementBy(locator).getAttribute("value");
        inputTxt.codePoints().forEach(c -> element.sendKeys(Keys.BACK_SPACE));
    }

    /**
     * This method is to press the back button on Android device
     *
     * @throws Exception
     */
    public void pressBackKeyOnDevice() throws Exception{
        Map<String, Object> params = new HashMap<>();
        params.put("keySequence", "BACK");
        driver.executeScript("mobile:presskey", params);
    }

    /**
     * This method is to initialize the Soft Assert Thread
     *
     */
    public void initializeSoftAssert() {
        SoftAssert softAssert = new SoftAssert();
        setSoftAssertObject(softAssert);
    }

    /**
     * This method is to do Assertion on the Soft-Assert Object
     *
     */
    public void softAssertFinalAssertion() {
        getSoftAssertObject().assertAll();
    }
}
package com.quantum.steps.visualqa;

import com.applitools.eyes.*;
import com.applitools.eyes.selenium.Configuration;
import com.applitools.eyes.selenium.Eyes;
import com.applitools.eyes.selenium.StitchMode;
import com.applitools.eyes.selenium.fluent.SeleniumCheckSettings;
import com.applitools.eyes.selenium.fluent.Target;
import com.qmetry.qaf.automation.core.ConfigurationManager;
import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.locale.LocaleBase;
import com.quantum.steps.AutomationData;
import com.quantum.steps.BaseTest;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.Given;
import org.testng.Assert;

import java.io.IOException;


/**
 * Unit test for simple App.
 */
public class HomePageSteps extends PageObject_Base {
    //TODO: extend page object base

    private static BatchInfo batchInfo = new BatchInfo("Ultrafast Batch");
    ;
    private static Eyes eyes = new Eyes();
    private static MatchLevel matchLevel = MatchLevel.LAYOUT;
    private static Configuration config = eyes.getConfiguration();

    /**
     * Launch app and Verify Home screen
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("Visual QA Launch app and Verify Home Screen")
    public void VQAlaunchAppAndVerifyHomeScreen() throws Exception {

        try {
            ultraFastTest("Verify Home Screen", Target.window().fully().layout());
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    /**
     * Launch app and Verify Account Summary screen
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("Visual QA Verify Account Summary Page")
    public void VQAVeirifyAccountSummaryPage() throws Exception {

        try {
            ultraFastTest("Verify Account Summary Page Screen", Target.window().fully().layout());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Eyes Setup
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("Eyes Setup is created")
    public static void setUpEyes() throws Exception {

        // You can get your api key from the Applitools dashboard
        Logger.logComment("API Key is: " + System.getProperty("apiKey"));
        config.setApiKey(System.getProperty("apiKey") == null ? ConfigurationManager.getBundle().getString("applitoolsApiKey") : System.getProperty("apiKey"));
        try {
            String proxyUser = ConfigurationManager.getBundle().getString("proxyUserName");
            String proxyPassword = ConfigurationManager.getBundle().getString("proxyPassword");
            eyes.setProxy(new ProxySettings(ConfigurationManager.getBundle().getString("blueCoatProxyIP"),
                    Integer.parseInt(ConfigurationManager.getBundle().getString("blueCoatProxyPort")), proxyUser, proxyPassword));
        } catch (Exception e) {        // create a new batch info instance and set it to the configuration
            throw new Exception("Proxy connection failed");
        }
        batchInfo.setNotifyOnCompletion(true);
        config.setBatch(batchInfo);
        eyes.setLogHandler(new StdoutLogHandler(true));
        eyes.setMatchTimeout(0);
        eyes.setSaveDebugScreenshots(true);
        eyes.setStitchMode(StitchMode.CSS);
        eyes.setMatchLevel(matchLevel);

        // Set the configuration object to eyes
        eyes.setConfiguration(config);
    }

    /**
     * @param testName
     * @param scs      Selenium Check Settings object (E.g.
     * @throws Exception
     */
    public void ultraFastTest(String testName, SeleniumCheckSettings scs) throws Exception {

        try {
            // Call Open on eyes to initialize a test session
            eyes.open(BaseTest.getDriver(), "CDB Web", String.format("CDB - %s - %s - %s",
                    AutomationData.Environments.getWebEnv() == null ? "" : AutomationData.Environments.getWebEnv().toUpperCase(),
                    testName, LocaleBase.getLanguage().toUpperCase()));
            eyes.check(scs.withName(testName));
            tearDownEyes();
        } catch (Exception e) {
            Logger.logWarning("Eyes had an exception!");
        }
    }

    public void tearDownEyes() {
        // Call Close on eyes
        Logger.logAction("Tearing down eyes and getting results.");
        String batchName = eyes.getConfiguration().getBatch().getName();
        TestResults tr = eyes.close();
        TestResultsStatus testStatus = tr.getStatus();
        StepInfo[] si = tr.getStepsInfo();
        for (int i = 0; i < si.length; i++) {
            Logger.logComment(String.format("Step Info Name: %s\n", si[i].getName()));
        }
        Logger.logComment(String.format("Final Test Result: %s", testStatus.toString()));
        if (testStatus.toString() != "Passed") {
            Assert.fail(String.format("Batch %s Failed with status %s", batchName, testStatus.toString()));
        }
    }

    /**
     * Tear Down Batch
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("Tear Down Batch")
    public void tearDownBatch() {
        eyes.getConfiguration().getBatch().setCompleted(true);
        Logger.logComment(String.format("Eyes Batch %s is completed? %s", eyes.getConfiguration().getBatch().getName(), eyes.getBatch().isCompleted()));
    }
}

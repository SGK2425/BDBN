package com.quantum.listeners;

import com.perfecto.reportium.client.ReportiumClient;
import com.perfecto.reportium.client.ReportiumClientFactory;
import com.perfecto.reportium.model.CustomField;
import com.perfecto.reportium.model.Job;
import com.perfecto.reportium.model.PerfectoExecutionContext;
import com.perfecto.reportium.model.Project;
import com.perfecto.reportium.test.TestContext;
import com.perfecto.reportium.test.result.TestResultFactory;
import com.quantum.locale.LocaleBase;
import com.quantum.steps.AutomationData;
import com.quantum.steps.BaseTest;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.signIn.BOS_Authentication;
import com.quantum.steps.api.bos.signIn.BOS_KeepAlive;
import com.quantum.utils.ALM_Connector;
import com.quantum.utils.TestManagementToolConnector;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.joda.time.DateTime;
import org.testng.*;
import org.testng.annotations.ITestAnnotation;
import org.testng.internal.TestResult;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.*;
import java.util.stream.Collectors;

import static com.qmetry.qaf.automation.core.ConfigurationManager.getBundle;
import static com.quantum.listeners.MyPerfectoDriverListener.retrieveTestExecutionByExternalId;

public class CustomITestListener extends QuantumReportiumListener implements IInvokedMethodListener, IRetryAnalyzer, IAnnotationTransformer {

    private static String testTag = "";
    private static final String tagSkipMobile = "@SkipMobile";
    private static final String tagSkipWeb = "@SkipWeb";
    private static final String tagSkipDescoped = "@Descoped";
    private static int reTryTestCount = 0;
    private Boolean tagWithNoData = false;
    private ThreadLocal<String> previousTag = ThreadLocal.withInitial(() -> "");

    // To hold list of execution id's on Perfecto cloud
    private List<String> executionIDs = new ArrayList<>();
    public static boolean otpLockStatus = false;
    public static boolean billPaymentCancellationLockStatus = false;
    public static boolean sentMoneyCancellationLockStatus = false;
    public static boolean requestedMoneyCancellationLockStatus = false;

    private final String reportURL = "https://bmo-qaed.app.perfectomobile.com/reporting/library?";
    private final String customFieldName = "reference";

    // To capture executionID and Timestamp of driver when it was created, or woken up.
    private final TreeMap<String, Object> wakeUpDriver = new TreeMap<>();

    public static ALM_Connector almConnector = null;

    //To capture the current Scenario Tag that is executing
    private static ThreadLocal<String> currentScenarioTag = ThreadLocal.withInitial(() -> "");
    //To capture the current Execution Tag
    private static ThreadLocal<String> currentExecutionTag = ThreadLocal.withInitial(() -> "");

    //To get the current Scenario Tag that is executing
    public static String getCurrentScenarioTag() {
        return currentScenarioTag.get();
    }

    @Override
    public void onTestStart(ITestResult iTestResult) {


        /* ******************** Attempt to wake up the remote driver every few mins so that it does not die out due to inactivity. ********************
        Notes:
        - Remote webDriver dies out after 10 mins.
        - This code would handle the driver inactivity only between tests. If an individual test is making the driver inactive for more than 10 mins, then the test needs to be re-designed.
         */
        try {
            wakeUpRemoteDriver(AutomationData.WAIT_TIME_5MIN);
        } catch (Exception exception) {
            exception.printStackTrace();
        }

        /* ******************** Set Reporting **************************
         Set the reportium client. To be used inorder to use customFields.
         Refer: https://github.com/qmetry/qaf-perfecto-support/blob/77282e846ba7c1c252aff0ab631240a26e0c5fd3/src/com/qmetry/qaf/automation/support/perfecto/PerfectoReportiumConnector.java
         */
        ReportiumClient reportiumClient = null;
        String scenario = iTestResult.getMethod().getMethodName();
        String currentTag = getCurrentExecutingTagName(iTestResult.getMethod().getGroups(), iTestResult.getTestContext().getCurrentXmlTest().getIncludedGroups());
        this.setCurrentScenarioTag(iTestResult.getMethod().getGroups(), iTestResult.getTestContext().getCurrentXmlTest().getIncludedGroups());
        Logger.logComment(String.format("Executing tagName '%s' from Group '%s'", currentTag, iTestResult.getTestContext().getCurrentXmlTest().getIncludedGroups()));
        Logger.logStartScenario(scenario);
        try {
            reportiumClient = getReportiumClient(iTestResult);

            // Handling of start test in case operation is busy.
            try {
                Logger.logComment("To start new test reportiumClient");

                // For Mobile Device with Language of execution set properly, we wait for few seconds for reportium client before starting.
                if (BaseTest.isMobileDevice() && BaseTest.isAppLanguageMatchesExecutionLanguage.get()) {
                    Logger.logComment(String.format("Execution on Mobile with deviceID: '%s'", BaseTest.getMobileDeviceID()));
                    AutomationData.waitForFewSeconds();
                }
                reportiumClient.testStart(scenario, new TestContext(iTestResult.getMethod().getGroups()));
            } catch (Exception ex) {
                Logger.logComment(String.format("reportiumClient start new test exception message: %s", ex.getMessage()));
            }

        } catch (Exception ex1) {
            Logger.logExceptionStackTrace(ex1.getStackTrace());
            Logger.logWarning(String.format("Unable to set Reportium Client. Shall Re-try 1 more time\n%s", ex1.getMessage()));

            // Re-try starting test with Reportium Client with wait few seconds before test start
            try {
                if (reportiumClient == null) {
                    reportiumClient = getReportiumClient(iTestResult);
                }
                reportiumClient.testStart(scenario, new TestContext(iTestResult.getMethod().getGroups()));
            } catch (Exception ex2) {
                Logger.logExceptionStackTrace(ex2.getStackTrace());
                Logger.logWarning(String.format("Unable to set Reportium Client. If this gets printed, none of the scripts would work !!! Reportium Client is the culprit.\n%s", ex2.getMessage()));
            }
        }

        try {
            // Save all Execution ID's for each thread from test execution
            storeExecutionIDs();

            // Setting the thread name based on feature tag run
            setExecutionThreadNames(currentTag);
        } catch (Exception e) {
            Logger.logWarning(String.format("Unable to set thread name for execution of: '%s'", currentTag));
            e.printStackTrace();
        }

        /* ******************** Data setup for test ******************** */
        /* added data load parameter from execution to check if it is a data load type or not.
         * TAG swap logic will be excluded for data load process */
        if (AutomationData.providedData.containsKey(currentTag)) {
            AutomationData.jsonTestData.set(AutomationData.providedData.get(currentTag));
            testTag = currentTag;
            // Setting card details for API execution.
            try {
                if (previousTag.get().equals(currentTag)) {
                    Logger.logComment(String.format("No need to set login details again since previous tag was same as current tag '%s' for this scenario", currentTag));
                } else {
                    Logger.logComment(String.format("Set login details from datasheet since previous tag '%s' was different from current tag '%s'", previousTag.get(), currentTag));
                    AutomationData.setLoginCardDetails();
                }
                previousTag.set(currentTag);
            } catch (Exception e) {
                e.printStackTrace();
            }
            Logger.logComment("DATA for currentTag : " + currentTag + " ---> " + AutomationData.providedData.get(currentTag));
        } else {
            Logger.logWarning("DATA for currentTag : " + currentTag + " - IS NOT DEFINED !!!! test will be skipped");
            //iTestResult.setStatus(TestResult.SKIP);
            tagWithNoData = true;
            //throw new SkipException("Skipping Test: " + iTestResult.getName());
        }
    }

    /**
     * Gets Credentials from Service args and logs into to to ALM
     *
     * @throws Exception
     */
    public static void loginWithAlmCredentials() throws Exception {
        String[] almValues = ALM_Connector.intializeAlmValues();
        String userid, password, domain, project, testSetId;
        Assert.assertNotNull(almValues, "ALM values are null or empty");
        userid = almValues[0];
        password = almValues[1];
        domain = almValues[2];
        project = almValues[3];
        testSetId = almValues[4];
        almConnector = new ALM_Connector(userid, password, domain, project, null, testSetId);
        RequestSpecification requestHeader = almConnector.getHeaders();
        almConnector.almLogin(requestHeader);
    }

    @Override
    public void onStart(ITestContext iTestContext) {
        Logger.logComment("Started Hello");

        if (BaseTest.isALMIntegrated()) {
            try {
                loginWithAlmCredentials();
            } catch (Exception e) {
                e.printStackTrace();
                Logger.logWarning("Alm intialization failed");
            }
        }
    }

    @Override
    public void onTestSuccess(ITestResult iTestResult) {
        super.onTestSuccess(iTestResult);
        if (BaseTest.isALMIntegrated()) {
            String[] tags = iTestResult.getMethod().getGroups();
            String[] tagsNew = new String[tags.length];
            int k = 0;
            String perfectoURL = "";
            try {
                perfectoURL = retrieveTestExecutionByExternalId(executionIDs, iTestResult.getMethod().getMethodName());
                //strip out @ from tag
                for (k = 0; k < tags.length; k++) {
                    if (tags[k].matches("\\s+") || tags[k].isBlank()) continue;
                    tagsNew[k] = tags[k].substring(1);
                    Logger.logComment(String.format("Tag being updated with Passed status: %s", tagsNew[k]));
                    updateAlmMappingTable(tagsNew[k], "Passed", perfectoURL);
                    ALM_Connector.updateResultsInTestCase(tagsNew[k], "Passed", perfectoURL);
                }
            } catch (Exception e) {
                e.printStackTrace();
                Logger.logComment(String.format("ALM updater failed for tag: %s", tagsNew[k]));
            }
        }
    }

    @Override
    public void onTestFailure(ITestResult iTestResult) {
        super.onTestFailure(iTestResult);
        if (BaseTest.isALMIntegrated()) {
            String[] tags = iTestResult.getMethod().getGroups();
            String[] tagsNew = new String[tags.length];
            int k = 0;
            String perfectoURL = "";
            try {
                perfectoURL = retrieveTestExecutionByExternalId(executionIDs, iTestResult.getMethod().getMethodName());

                //strip out @ from tag
                for (k = 0; k < tags.length; k++) {
                    if (tags[k].matches("\\s+") || tags[k].isBlank()) continue;
                    tagsNew[k] = tags[k].substring(1);
                    Logger.logComment(String.format("Tag being updated with Not Completed/Failed status: %s", tagsNew[k]));
                    updateAlmMappingTable(tagsNew[k], "Not Completed", perfectoURL);
                    ALM_Connector.updateResultsInTestCase(tagsNew[k], "Not Completed", perfectoURL);
                }
            } catch (Exception e) {
                e.printStackTrace();
                Logger.logComment(String.format("ALM updater failed for tag: %s", tagsNew[k]));
            }
        }

        // This Context switching is required when Mobile uses a Native Context. We'd want to ensure execution is switched to Web at end of any failures.
        try {
            if (BaseTest.isContextNative()) {
                BaseTest.switchToWebViewContext();
            }
        } catch (Exception e) {
            e.printStackTrace();
            Logger.logWarning("Unable to switch context to Web, it may be possible that scripts might start to fail now");
        }
    }

    @Override
    public void onTestSkipped(ITestResult iTestResult) {
        super.onTestSkipped(iTestResult);
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult iTestResult) {

    }

    @Override
    public void onFinish(ITestContext iTestContext) {

        // *************************** Custom Field Reporting ***************************
        String customField = "customField." + customFieldName + "%5B0%5D";
        String externalId = "externalId%5B0%5D";

        // Get Execution Reference that is generated only 1 time for entire execution
        String reference = AutomationData.reportCustomFieldValue;
        String threadReportLinks = "";

        // If multiple threads (parallel runs), then print thread-wise report links
        if (executionIDs.size() > 1) {
            for (String id : executionIDs) {
                threadReportLinks = threadReportLinks.concat(String.format("\n(T%d) %s%s=%s", (executionIDs.indexOf(id) + 1), reportURL, externalId, id));
            }
            Logger.logAction(String.format("Thread-wise reports: %s", threadReportLinks));
        }
        // Print the Execution Reference based report link. This is 1 link for entire execution. It combines all parallel runs into a single perfecto report link
        Logger.logAction(String.format("Total reports (Execution Reference - %s): \n%s%s=%s", reference, reportURL, customField, reference));
    }

    @Override
    public void beforeInvocation(IInvokedMethod iInvokedMethod, ITestResult iTestResult) {
        if (tagWithNoData) {
            tagWithNoData = false;
            iTestResult.setStatus(TestResult.SKIP);
            throw new SkipException("Skipping this test as no tag with Data ---> " + iTestResult.getName());
        }

        List<String> scenarioTags = Arrays.asList(iTestResult.getMethod().getGroups());
        // Skip Tag for Mobile
        if (scenarioTags.contains(tagSkipMobile) && BaseTest.isMobileDevice()) {
            iTestResult.setStatus(TestResult.SKIP);
            throw new SkipException(String.format("Tag '%s', hence Skipping Scenario on Mobile: '%s'", tagSkipMobile, iTestResult.getMethod().getMethodName()));
        }
        // Skip Tag for Desktop / Web
        else if (scenarioTags.contains(tagSkipWeb) && BaseTest.isDesktop()) {
            iTestResult.setStatus(TestResult.SKIP);
            throw new SkipException(String.format("Tag '%s', hence Skipping Scenario on Desktop / Web: '%s'", tagSkipWeb, iTestResult.getMethod().getMethodName()));
        }
        // Skip Tag if Descoped
        else if (scenarioTags.contains(tagSkipDescoped)) {
            iTestResult.setStatus(TestResult.SKIP);
            throw new SkipException(String.format("Tag '%s', hence Skipping Scenario: '%s'", tagSkipDescoped, iTestResult.getMethod().getMethodName()));
        }

        // Skip Test if App Language does NOT match Execution Language
        if (!BaseTest.isAppLanguageMatchesExecutionLanguage.get()) {
            iTestResult.setStatus(TestResult.SKIP);
            throw new SkipException(String.format("Application Language on device '%s' does NOT match with Execution Language '%s', hence Skipping Scenario: '%s'", BaseTest.mobileDeviceID.get(), LocaleBase.getLanguage(), iTestResult.getMethod().getMethodName()));
        }
        //The Flag will get set to False if chatBot is not available.
        //As chatBot is using softAssertions it is better to skip the scenarios rather that running every scenario if chatBot is not available
        if (!BaseTest.isChatBotAvailable.get()) {
            iTestResult.setStatus(TestResult.SKIP);
            throw new SkipException(String.format("Chat Bot on device '%s' did not open, hence Skipping Scenario: '%s'", BaseTest.mobileDeviceID.get(), iTestResult.getMethod().getMethodName()));
        }
    }

    @Override
    public void afterInvocation(IInvokedMethod iInvokedMethod, ITestResult iTestResult) {

    }

    @Override
    public boolean retry(ITestResult iTestResult) {
        String scenario = iTestResult.getMethod().getMethodName();

        // No Retry. Check if Max retries for a test scenario complete.
        if (reTryTestCount >= 1) {
            Logger.logWarning(String.format("Last retry# %d for test scenario: %s", reTryTestCount, scenario));
            reTryTestCount = 0;
            return false;
        }

        // Retry. Check reason for Retry for scenario. In future, can add more 'if' conditions to determine retries for a scenario
        // org.openqa.selenium.remote.UnreachableBrowserException
        if (doRetry(iTestResult, "Error communicating with the remote browser. It may have died.")) {
            return true;
        }

        // No Retry
        Logger.logComment(String.format("Retry count for scenario '%s' is '%d'\nFail Message: '%s'", scenario, reTryTestCount, iTestResult.getThrowable().getMessage()));
        return false;
    }

    /**
     * Check if a test scenario needs to be retried. Also, Stop reportium client for the failed run and return true to retry
     *
     * @param iTestResult        ITestResult
     * @param retryConditionText - String that matches from Stacktrace in order to determine if retry is required.
     * @return
     */
    private boolean doRetry(ITestResult iTestResult, String retryConditionText) {
        String scenario = iTestResult.getMethod().getMethodName();
        // If the failure occurred due to an Assertion, then the Cause is null, so we do not need to retry
        if (iTestResult.getThrowable().getCause() != null && iTestResult.getThrowable().getMessage().contains(retryConditionText)) {
            // Checking the exception cause or message
            Logger.logWarning(String.format("Retry# %d for test scenario: %s", reTryTestCount, scenario));
            try {
                // Stop reportium client for the failed run and return true to retry
                getReportiumClient(iTestResult).testStop(TestResultFactory.createFailure(String.format("Retry# %d for '%s'", reTryTestCount, retryConditionText), iTestResult.getThrowable()));
            } catch (Exception exception) {
                Logger.logWarning(String.format("Unable to close reportium client for scenario: %s \nMay get UNKNOWN results in report", scenario));
                exception.printStackTrace();
            }
            reTryTestCount++;
            return true;
        }
        return false;
    }

    @Override
    public void transform(ITestAnnotation annotation, Class testClass, Constructor testConstructor, Method testMethod) {
        IRetryAnalyzer retry = annotation.getRetryAnalyzer();
        if (retry == null) {
            annotation.setRetryAnalyzer(CustomITestListener.class);
        }
    }

    /* ************************************************************************************************************
     ****************************************** All Helper Methods ************************************************
     * ************************************************************************************************************/

    /**
     * Get the current test annotation tag that is executing.
     *
     * @param testTags     String array of test tags available on a test i.e all tags applicable to a feature file or scenario
     * @param includedTags List of tags included in the current execution group
     * @return The 1st unique string considered as current test execution tag.
     */
    private String getCurrentExecutingTagName(String[] testTags, List<String> includedTags) {
        List<String> allCurrentTestTags = Arrays.asList(testTags);
        List<String> uniqueCurrentTag = allCurrentTestTags.stream().filter(includedTags::contains).collect(Collectors.toList());

        if (uniqueCurrentTag.size() > 1) {
            Logger.logWarning(String.format("Multiple (%s) tags of the current test (%s) are included in this group (%s). Your execution may encounter Test Data issues",
                    uniqueCurrentTag, allCurrentTestTags, includedTags));
            Assert.fail(String.format("Multiple (%s) tags of the current test (%s) are included in this group (%s). Your execution may encounter Test Data issues",
                    uniqueCurrentTag, allCurrentTestTags, includedTags));
        }
        Logger.logComment("Current Test Execution tag: " + uniqueCurrentTag);
        return uniqueCurrentTag.get(0).substring(1);
    }

    /**
     * Get the current scenario tag that is executing.
     *
     * @param testTags     String array of test tags available on a test i.e all tags applicable to a feature file or scenario
     * @param includedTags List of tags included in the current execution group
     * @return The 1st unique string considered as current test execution tag.
     */
    private void setCurrentScenarioTag(String[] testTags, List<String> includedTags) {
        ArrayList<String> allCurrentTestTags = new ArrayList<>(Arrays.asList(testTags));
        allCurrentTestTags.removeAll(includedTags);
        Iterator<String> itr = allCurrentTestTags.iterator();
        while (itr.hasNext()) {
            String currentKey = itr.next();
            if (currentKey.contains("BDBN") || currentKey.contains("CDB"))
                itr.remove();
        }
        if (allCurrentTestTags.size() > 0) {
            currentScenarioTag.set(allCurrentTestTags.get(0).substring(1));
        } else {
            currentScenarioTag.set("");
        }
    }


    private Boolean testUsingSameData(String oldTag, String currentTestTag) {
        int oldTagGroup = -1, currentTagGroup = -1;
        for (int i = 0; i < AutomationData.userGroupsForSameUser.size() - 1; i++) {
            if (AutomationData.userGroupsForSameUser.get(i).contains(oldTag)) oldTagGroup = i;
            if (AutomationData.userGroupsForSameUser.get(i).contains(currentTestTag)) currentTagGroup = i;
        }
        return (oldTagGroup == currentTagGroup);
    }

    /**
     * Updated: Michael Bujokas 07/29, 2021
     * Update ALM test run and instance based on tags in scenarios and status of test
     *
     * @param almConnector      instance of ALM_Connector
     * @param tags              - tags in scenarios, and in ALM automation ID
     * @param status            - status of test scenario
     * @param perfectoReportURL Perfecto URL string
     * @throws Exception
     */
    public static void updateALMWithResults(ALM_Connector almConnector, String[] tags, String status, String perfectoReportURL) throws Exception {
        if (BaseTest.isALMIntegrated()) {
            for (int i = 0; i < tags.length; i++) {
                Response resp = almConnector.getTestSetID(almConnector.getTestSetID(), tags[i]);
                almConnector.createTestRun(resp, status, perfectoReportURL, tags[i]);
            }
        }
    }

    /**
     * Gets Perfecto Execution ID a.k.a Driver execution ID . E.g cddea276-d780-41aa-84ec-37d7d8deabb8 .
     * This value changes based on current thread of execution. If we execute parallel on 3 devices, we'd have 3 unique execution id's
     *
     * @return perfecto execution id
     * @throws Exception
     */
    public String getPerfectoExecutionID() {
        return getBundle().getPropertyValue("executionId");
    }

    /**
     * Store Execution ID's after removing duplicates
     *
     * @throws Exception
     */
    private void storeExecutionIDs() {
        executionIDs.add(getPerfectoExecutionID());
        // remove duplicates
        executionIDs = executionIDs.stream().distinct().collect(Collectors.toList());
        Logger.logComment(String.format("Current execution ids: %s", executionIDs));
    }

    /**
     * Send commands to remote driver every 10 mins so that it doesn't die out due to inactivity until test execution is complete
     *
     * @param wakeUpInMinutes - time in minutes to send a dummy command to UI driver and wake it.
     * @throws Exception
     */
    private void wakeUpRemoteDriver(int wakeUpInMinutes) throws Exception {
        String executionID = getPerfectoExecutionID();

        // Check if current execution ID is already in known list of execution ID's. Capture the driver execution ID and timestamp.
        if (wakeUpDriver.get(executionID) == null) {
            Logger.logComment("New Perfecto Execution Thread: " + executionID);
            wakeUpDriver.put(executionID, DateTime.now());
        }
        try {
            // Get the timestamp of execution thread driver when it was created, or when it was woken up.
            DateTime threadDateTime = (DateTime) wakeUpDriver.get(executionID);
            // Check if current time on execution thread driver has past more than wakeUpInMinutes
            if (DateTime.now().isAfter(threadDateTime.plusMinutes(wakeUpInMinutes))) {
                Logger.logComment(String.format("Driver on thread '%s' has been up for more than '%d' mins, so waking it up now", executionID, wakeUpInMinutes));
                // Since we sent dummy command to UI driver to wake up, updating the time stamp for that instance of execution thread.
                wakeUpDriver.put(executionID, DateTime.now());
                BaseTest.sendWakeUpCommandToRemoteDriver();
                if (BOS_Authentication.getBosVerifyCredentialCalled()) {
                    BOS_KeepAlive.bosKeepActiveSessionAlive();
                }
            }
        } catch (Exception ex) {
            Logger.logExceptionStackTrace(ex.getStackTrace());
            Logger.logWarning(String.format("Unable to wake up execution ID: %s", executionID));
        }
    }

    /**
     * Set current execution Thread Name. Can be used to identify execution in logs.
     *
     * @param currentTag - current tag or any identifier we'd want to see in logs for a set of test execution steps.
     * @throws Exception
     */
    private void setExecutionThreadNames(String currentTag) throws Exception {
        // Set thread names
        String executionID = getPerfectoExecutionID();
        Thread.currentThread().setName(String.format("%s(T%d)", currentTag, (executionIDs.indexOf(executionID) + 1)));
    }

    /**
     * To get the  ReportiumClient based on PerfectoExecutionContext to enable CustomFields in reporting.
     * CustomFields in reporting are required to generate a single unified perfecto execution report.
     * //@param iTestResult ITestResult - not used now, but can be used in future.
     *
     * @return
     */
    public ReportiumClient getReportiumClient(ITestResult iTestResult) throws Exception {
        String projectName = getBundle().getString("project.name");
        int reportiumClientRetry = 0;

        // Add a retry loop to get the Reportium Client for test scenario
        while (true) {
            try {
                PerfectoExecutionContext perfectoExecutionContext = new PerfectoExecutionContext.PerfectoExecutionContextBuilder()
                        .withProject(new Project(projectName, "1.0"))
                        .withCustomFields(new CustomField(customFieldName, AutomationData.reportCustomFieldValue))
                        .withJob((new Job(getBundle().getString("JOB_NAME", System.getProperty("reportium-job-name")), getBundle().getInt("BUILD_NUMBER", System.getProperty("reportium-job-number") == null ? 0 : Integer.parseInt(System.getProperty("reportium-job-number")))))
                                .withBranch(System.getProperty("reportium-job-branch")))
                        .withWebDriver(BaseTest.getDriver()).build();
                ReportiumClient reportiumClient = new ReportiumClientFactory().createPerfectoReportiumClient(perfectoExecutionContext);
                getBundle().setProperty(PERFECTO_REPORT_CLIENT, reportiumClient);
                return reportiumClient;
            } catch (Exception exception) {
                // If Reportium Client instance fails, we try few times, after which we throw an exception
                reportiumClientRetry++;
                Logger.logWarning(String.format("Failed to create Reportium Client Instance '%d' times with exception: %s", reportiumClientRetry, exception.getMessage()));
                Logger.logExceptionStackTrace(exception.getStackTrace());

                if (reportiumClientRetry > 3) {
                    String scenario = iTestResult.getMethod().getMethodName();
                    Logger.logWarning(String.format("Tried '%d' times but failed to create Reportium Client Instance for Scenario: %s", reportiumClientRetry, scenario));
                    throw new Exception(String.format("Tried '%d' times but failed to create Reportium Client Instance for Scenario: %s", reportiumClientRetry, scenario));
                }
            }
        }
    }

    /**
     * @param status - status of test case (Passed/Not completed/Failed)
     * @param tag    - tag of test scenario
     */
    public static void updateAlmMappingTable(String tag, String status, String reportURL) {
        TestManagementToolConnector.addXMLTestObject(tag, status, reportURL, "TestCase");
    }
}
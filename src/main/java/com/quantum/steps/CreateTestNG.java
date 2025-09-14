/**
 * Purpose of Class :
 * 1) To get test parameters from system properties / docker file / bamboo plan
 * 2) Mobile - Get Perfecto device details and set test parameters. We shall execute tests on Assigned Devices first, and acquire more from Perfecto public pool if needed.
 * 3) OLB - Set OLB capabilities based on parameters passed via System properties
 * 4) Create testNG file dynamically based on parameters set via Bamboo Plan
 * Created By - Roland Castelino - 10th Sep 2019
 */
package com.quantum.steps;

import com.quantum.utils.PerfectoExtUtils;
import org.testng.TestNG;
import org.testng.annotations.Test;
import org.testng.xml.XmlClass;
import org.testng.xml.XmlSuite;
import org.testng.xml.XmlTest;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.util.*;

public class CreateTestNG {

    // Standard listener and class names to set in testNG file
    private final String TEST_LISTENER = "com.quantum.listeners.CustomITestListener";
    private final String QAF_STEP_GHERKIN_FACTORY_CLASS = "com.qmetry.qaf.automation.step.client.gherkin.GherkinScenarioFactory";
    private Map<String, String> mapOfDeviceIdAndOSVersions = new LinkedHashMap<>();

    public static DocumentBuilderFactory testManagementToolResults = DocumentBuilderFactory.newInstance();
    public static DocumentBuilder documentBuilder;
    public static Document testManagementToolResultsDoc;
    public static Element testCases, root;
    public static String testManagementToolResultsDocFilePath = "./TEST_CASE_AND_STATUS.xml";

    // Device Property variables
    private final String android = "android";
    private final String ios = "ios";
    private final String windows = "windows";
    private final String mac = "mac";

    /**
     * Base method that will create and kick off the testNG file run
     * Calculates number of devices available and distributes tags based on number of devices we want the tests to run across.
     *
     * @param executeOnNumberOfDevices number of devices to be used for test execution
     * @throws Exception
     */
    private void createAndExecuteTestNGFile(int executeOnNumberOfDevices) throws Exception {
        Logger.logAction(String.format("Will create testNG file and execute across '%s' devices", executeOnNumberOfDevices));

        // Get test Names and test Tags
        List<String> testNames = getTestNames();
        List<String> testTags = getTestTags();


        int limitExecutionToNumberOfDevices = executeOnNumberOfDevices;
        // counter to calculate number of devices being used while creating testNG file
        int requestedNumberOfDevices = 0;
        ArrayList<String> availableDeviceList = new ArrayList<>();

        // Only required if Execution on Mobile device, not required for OLB execution
        // If execution is for Mobile, then we check available devices, else we consider execution is for OLB hence no need to check for devices.
        if (isMobile()) {
            // If number of tags is less than devices requested, our total number of devices required should be total number of tags to execute.
            if (executeOnNumberOfDevices > testTags.size()) {
                limitExecutionToNumberOfDevices = testTags.size();
            }

            availableDeviceList = getTotalListOfAvailableDevices();

            // Check if Number of Devices Requested are Available
            if (executeOnNumberOfDevices > availableDeviceList.size()) {
                Logger.logWarning(String.format("Devices Requested '%s' is more than available '%s'. " +
                        "Hence we will use only available devices to distribute test tags", executeOnNumberOfDevices, availableDeviceList.size()));
                limitExecutionToNumberOfDevices = availableDeviceList.size();
            }
        } else {
            // If number of tags is less than devices requested, our total number of devices required should be total number of tags to execute.
            if (executeOnNumberOfDevices > testTags.size()) {
                Logger.logComment(String.format("You being greedy asking for more devices that testTags. We will only need %d devices so updating device count", testTags.size()));
                limitExecutionToNumberOfDevices = testTags.size();
            }
        }

        // Get sub groups to execute per device
        List<List<String>> testTagSets = getGroupTags(testTags, limitExecutionToNumberOfDevices);

        // ******************************************** Start creating TestNG file *******************************************************************
        // Create TestNG file instance
        TestNG testNGFile = new TestNG();

        // Create XML suite instance and set name of test suite
        XmlSuite testSuite = new XmlSuite();
        testSuite.setName("Execution of tests '" + testNames + "' with tags '" + testTags + "'");
        testSuite.setParallel(XmlSuite.ParallelMode.TESTS);
        testSuite.setThreadCount(limitExecutionToNumberOfDevices);

        // Create list of listeners to set in test suite
        List<String> listeners = new ArrayList<>();
        listeners.add(TEST_LISTENER);
        testSuite.setListeners(listeners);

        // Create list of all tests
        List<XmlTest> allTests = new ArrayList<>();

        // Create tests based on tag groups to be inculded
        for (List<String> tagGroup : testTagSets) {
            Logger.logComment("======================== Test Group Set ================================");
            for (String testName : testNames) {
                testName = testName + " - " + tagGroup;
                Logger.logComment("--------------------------- Test Names ---------------------------");

                // Create instance of individual test execution instance and set parameters
                XmlTest singleTest = new XmlTest(testSuite);
                Logger.logComment(String.format("Creating test name - %s", testName));
                singleTest.setName(testName);
                singleTest.setParameters(getTestNGParameters());

                // Create test Group instance and include Run tags
                for (String tag : tagGroup) {
                    Logger.logComment(String.format("Included tag - %s", tag));
                    singleTest.addIncludedGroup("@" + tag.trim());
                }

                // Create class instance
                List<XmlClass> classes = new ArrayList<XmlClass>();
                classes.add(new XmlClass(QAF_STEP_GHERKIN_FACTORY_CLASS));
                singleTest.setClasses(classes);

                // Add individual tests to all tests
                allTests.add(singleTest);

                requestedNumberOfDevices++;
            }
        }
        // Add list of tests into test suite
        testSuite.setTests(allTests);

        // Add all test suite to list of test suites
        List<XmlSuite> allSuites = new ArrayList<XmlSuite>();
        allSuites.add(testSuite);

        // Add all test suites to TestNG File
        testNGFile.setXmlSuites(allSuites);
        // ************************************************ End TestNG file **************************************************************

        // Only required if Execution on Mobile device, not required for OLB execution
        if (isMobile()) {
            // Check if devices required are less then available devices
            if (requestedNumberOfDevices > availableDeviceList.size()) {
                Logger.logWarning(String.format("Number of device requested '%s' for this test configuration is more than available '%s' devices", requestedNumberOfDevices, availableDeviceList.size()));
                Logger.logWarning("PLEASE CHANGE THE RUN CONFIGURATION.... HAVE A HEART !!! YOU ARE KILLING US");
                throw new Exception(String.format("Number of device requested '%s' for this test configuration is more than available '%s' devices", requestedNumberOfDevices, availableDeviceList.size()));
            } else {
                Logger.logAction(String.format("Number of device requested '%s' for this test configuration is less than available '%s' devices. We are good to go !!!", requestedNumberOfDevices, availableDeviceList.size()));
            }
        }

        // Execute testNG File
        Logger.logStep("DRACARYS ===> Firing off our Magical Dynamically created testNG File");
        testNGFile.run();
    }

    /**
     * Check if execution is on Mobile
     *
     * @return true if mobile, else false
     * @throws Exception
     */
    private boolean isMobile() throws Exception {
        String osName = getDeviceOSName();
        return osName.equalsIgnoreCase(android) || osName.equalsIgnoreCase(ios);
    }

    /**
     * Check if execution is on Android
     *
     * @return true if Android, else false
     * @throws Exception
     */
    private boolean isAndroid() throws Exception {
        String osName = getDeviceOSName();
        return osName.equalsIgnoreCase(android);
    }

    /**
     * Check if execution is on iOS
     *
     * @return true if iOS, else false
     * @throws Exception
     */
    private boolean isIOS() throws Exception {
        String osName = getDeviceOSName();
        return osName.equalsIgnoreCase(ios);
    }

    /**
     * Check if execution is on Desktop
     *
     * @return true if Desktop, else false
     * @throws Exception
     */
    private boolean isDesktop() throws Exception {
        String osName = getDeviceOSName();
        return osName.equalsIgnoreCase(windows) || osName.equalsIgnoreCase(mac);
    }

    /**
     * Check if platform is Windows
     *
     * @return true if Windows else false
     * @throws Exception
     */
    private boolean isWindows() throws Exception {
        String osName = getDeviceOSName();
        return osName.equalsIgnoreCase(windows);
    }

    /**
     * Check if platform is Mac
     *
     * @return true if Mac else false
     * @throws Exception
     */
    private boolean isMac() throws Exception {
        String osName = getDeviceOSName();
        return osName.equalsIgnoreCase(mac);
    }

    /**
     * Get list of all devices available. Also sets the Map of Device ID -> Platform version
     *
     * @return get list of devices available for execution
     * @throws Exception
     */
    private ArrayList<String> getTotalListOfAvailableDevices() throws Exception {
        Logger.logAction("Getting list of available devices");
        PerfectoExtUtils perfectoAPI = new PerfectoExtUtils();
        ArrayList<String> totalDeviceList;

        // Get list of Assigned devices and list of devices to Ignore
        List<String> assignedDevices = getAssignedPerfectoDevices();
        List<String> deviceIgnoreList = getDevicesToIgnore();

        // Query Perfecto cloud and add 'Assigned and Available' devices to our map. Since we use a 'LinkedHashMap', the order is maintained.
        Map<String, String> mapOfAssignedDevicesAndOSVersion = perfectoAPI.getMapOfAssignedDevicesAndOSVersion(assignedDevices, getDeviceOSName());
        mapOfDeviceIdAndOSVersions.putAll(mapOfAssignedDevicesAndOSVersion);

        // Ignore Device in case we want to ignore the assigned device for execution
        removeIgnoredDevicesFromDeviceMap();
        Logger.logComment("Map of Assigned and Available Devices : " + mapOfDeviceIdAndOSVersions);
        Logger.logComment("Count of Assigned and Available Devices : " + mapOfDeviceIdAndOSVersions.size());

        // Check if Requested Number of Devices are Available. If we need more devices, then will acquire from public pool them using the platform / OSVersion configuration
        totalDeviceList = new ArrayList<>(mapOfDeviceIdAndOSVersions.keySet());

        int requestedNumberOfDevices = getNumberOfDevicesToBeUsed();
        if (requestedNumberOfDevices <= totalDeviceList.size()) {
            Logger.logStep(String.format("Number of Devices Requested '%s' is within our limit of Number of Devices Assigned by Perfecto '%s'", requestedNumberOfDevices, totalDeviceList.size()));

            // If number of devices for execution are sufficient, we return that list
            Logger.logComment(String.format("List of devices to be used for execution: %s", totalDeviceList));
            return totalDeviceList;
        } else {
            Logger.logStep(String.format("Number of Devices Requested '%s' is MORE than limit of Number of Devices Assigned by Perfecto '%s'", requestedNumberOfDevices, totalDeviceList.size()));
            Logger.logStep("We shall proceed to acquire more devices from Perfecto public pool, that match our platform / OS Version configuration");
        }

        // Get list of devices based on OS versions and add to the global map.
        List<String> osList = getDeviceOSVersion();
        try {
            Logger.logComment(String.format("Getting list of devices for OS version '%s'", osList));
            Map<String, String> actions = new HashMap<>();
            actions.put("os", getDeviceOSNameForPerfectoAPI());
            Map<String, String> mapOfDevicesNotAssignedButAvailableForUse = perfectoAPI.getMapOfDevicesNotAssignedButAvailableForUse(actions, osList, deviceIgnoreList);
            mapOfDeviceIdAndOSVersions.putAll(mapOfDevicesNotAssignedButAvailableForUse);
            Logger.logComment("Count of Not Assigned but Available for use Devices : " + mapOfDevicesNotAssignedButAvailableForUse.size());
            totalDeviceList.addAll(mapOfDevicesNotAssignedButAvailableForUse.keySet());

        } catch (Exception ex) {
            Logger.logWarning("Unable to get device list and information for OS version: " + osList);
            throw new Exception("Unable to get device list and information" + ex.getMessage());
        }

        Logger.logComment("Total Number of Available Devices: " + totalDeviceList.size());
        Logger.logComment("Map of Available Devices: " + mapOfDeviceIdAndOSVersions);

        return totalDeviceList;
    }

    /**
     * Remove devices that need to be ignored from the Device Map
     *
     * @throws Exception
     */
    private void removeIgnoredDevicesFromDeviceMap() throws Exception {
        Logger.logAction("Removing Devices to Ignore from the Global Map of Devices and OS");
        List<String> deviceIgnoreList = getDevicesToIgnore();

        // Loop to log debug statements on ignored device details
        for (Map.Entry<String, String> entry : mapOfDeviceIdAndOSVersions.entrySet()) {
            if (deviceIgnoreList.contains(entry.getKey())) {
                Logger.logComment(String.format("Ignoring Device '%s' with OS '%s'", entry.getKey(), entry.getValue()));
            }
        }
        // Single line of code to remove ignore list from device map
        mapOfDeviceIdAndOSVersions.keySet().removeIf(deviceIgnoreList::contains);
    }

    /**
     * Get List of Device ID's of assigned perfecto devices to a team
     *
     * @return list of assigned devices from Perfecto
     * @throws Exception
     */
    private List<String> getAssignedPerfectoDevices() throws Exception {
        String perfectoDeviceID = System.getProperty("perfectoDeviceID");
        // Check if perfectoDeviceID parameter is specified, as this is mandatory
        if (perfectoDeviceID == null) {
            Logger.logWarning("perfectoDeviceID mandatory parameter Not found. \nYou need to specify the perfecto devices assigned to your team. If you are unsure of devices assigned, contact Perfecto contact - jack.deng@bmo.com");
            throw new Exception("'perfectoDeviceID' is NOT available");
        }

        // Get Devices that are assigned to an individual team to use in Perfecto
        String[] rawDevices = perfectoDeviceID.split(",");
        if (rawDevices.length == 0) {
            Logger.logWarning("No devices specified. \nYou need to specify the perfecto devices assigned to your team. If you are unsure of devices assigned, contact Perfecto contact - jack.deng@bmo.com");
            throw new Exception("'perfectoDeviceID' is NOT available");
        }
        Logger.logComment(String.format("perfectoDeviceID to be used: %s", perfectoDeviceID));

        List<String> teamDevices = new ArrayList<>();
        for (String device : rawDevices) {
            teamDevices.add(device.trim());
        }
        return teamDevices;
    }

    /**
     * To divide the tags into sub groups that we spread out the runs across devices
     *
     * @param testTags        - list of all tags for execution
     * @param numberOfDevices - number of devices across to spread all tags
     * @return - List of Lists of tags (sub groups)
     */
    private List<List<String>> getGroupTags(List<String> testTags, int numberOfDevices) {
        List<List<String>> groupTags = new ArrayList<>();

        List<String> tagSets;

        // Loop to get the tags per device
        for (int i = 0; i < numberOfDevices; i++) {
            int index = i;
            boolean isTagGroupComplete = false;
            tagSets = new ArrayList<>();

            // Create sub group
            while (!isTagGroupComplete) {
                tagSets.add(testTags.get(index).trim());
                index += numberOfDevices;

                // Check of group complete
                if (index > (testTags.size() - 1)) {
                    isTagGroupComplete = true;
                    Logger.logComment("Group Complete");
                }
            }
            Logger.logComment(String.format("Our Test Groups '%s' are for Features - %s", i + 1, tagSets));
            groupTags.add(tagSets);
        }

        Logger.logComment("All tags are divided into subgroups as: " + groupTags);
        return groupTags;

    }

    /**
     * Get list of test tag names to set for execution. Set via system property / docker file
     *
     * @return list of test tag names
     * @throws Exception
     */
    private List<String> getTestTags() throws Exception {
        String[] rawTags = System.getProperty("tags").split(",");
        if (rawTags.length == 0) {
            Logger.logWarning("No Tags for execution");
            throw new Exception("No Tags for execution");
        }

        List<String> testTags = new ArrayList<>();
        for (String tag : rawTags) {
            testTags.add(tag.trim());
        }

        Logger.logComment(String.format("testTags to be used: %s", testTags));
        return testTags;
    }

    /**
     * Get list of test names to set for execution. Set via system property / docker file
     *
     * @return list of test names
     * @throws Exception
     */
    private List<String> getTestNames() throws Exception {
        String[] rawTestNames = System.getProperty("testNames").split(",");
        if (rawTestNames.length == 0) {
            Logger.logWarning("No testNames for execution");
            throw new Exception("No testNames for execution");
        }

        List<String> testNames = new ArrayList<>();
        for (String testName : rawTestNames) {
            testNames.add(testName.trim());
        }

        Logger.logComment(String.format("testNames to be used: %s", testNames));
        return testNames;
    }

    /**
     * Get list of device OS versions to execute tests on. Set in System property / docker file
     *
     * @return list of device OS versions
     * @throws Exception
     */
    private List<String> getDeviceOSVersion() throws Exception {
        String osVersion = System.getProperty("osVersion");
        if (osVersion == null) {
            Logger.logWarning("Unable to find OS Version parameter");
            throw new Exception("osVersion is NOT available");
        }
        Logger.logComment(String.format("OS Version to be used: %s", osVersion));
        return Arrays.asList(osVersion.split(","));
    }

    /**
     * Get list of devices to ignore during execution. To be passed as system property / docker file
     * Can ignore deviceID or deviceType - tablet or phone.
     * Usage E.g "-DignoreDevices=HT79C1A03670,tablet" OR "-DignoreDevices=tablet" OR "-DignoreDevices=phone" OR
     * @return list of devices to ignore
     * @throws Exception
     */
    private List<String> getDevicesToIgnore() throws Exception {
        List<String> deviceIgnoreList = new ArrayList<>();
        String ignoreDevices = System.getProperty("ignoreDevices");
        if (ignoreDevices == null || ignoreDevices.equals("")) {
            Logger.logWarning("Devices To Ignore NOT specified, which is fine and not a problem. We shall continue to use all available devices." +
                    "\nIn future if you need to ignore any devices, use the '-DignoreDevices' option with comma separated device list");
            return deviceIgnoreList;
        }
        Logger.logComment(String.format("Devices to Ignore during this execution: %s", ignoreDevices));
        return Arrays.asList(ignoreDevices.split(","));
    }

    /**
     * Get Device OS / Platform name from system property / docker file
     *
     * @return device platform
     * @throws Exception
     */
    private String getDeviceOSName() throws Exception {
        String osName = System.getProperty("os");
        if (osName == null) {
            Logger.logWarning("Unable to find OS Name parameter");
            throw new Exception("OS Name is NOT available");
        }
        Logger.logComment(String.format("OS name to be used: %s", osName));
        return osName.toLowerCase();
    }

    /**
     * Get Resource File if specified in system properties / docker
     *
     * @return resource file name
     * @throws Exception
     */
    private String getEnvResourceFile() throws Exception {
        Logger.logAction("Getting the resource file to use env.properties");
        String resourceFile = System.getProperty("resourceFile");
        if (resourceFile == null || resourceFile.equals("")) {
            resourceFile = "resources/" + getDeviceOSName().toLowerCase();
            Logger.logWarning(String.format("Resource File NOT specified, so we shall use the default value based on platform: %s", resourceFile));
        }
        Logger.logComment(String.format("Resource File name to be used: %s", resourceFile));
        return resourceFile;
    }

    /**
     * Get the Browser Name to set in properties file
     *
     * @return browser name based on OS / Platform type i.e Chrome if Android; Safari if iOS
     * @throws Exception
     */
    private String getBrowserName() throws Exception {
        Logger.logAction("Getting the Browser Name to use in properties");
        String browserName;
        if (getDeviceOSName().equalsIgnoreCase(android)) {
            browserName = "chrome";
        } else if (getDeviceOSName().equalsIgnoreCase(ios)) {
            browserName = "safari";
        } else if (isDesktop()) {
            browserName = System.getProperty("browserName");
            if (browserName == null || browserName.equalsIgnoreCase("")) {
                Logger.logWarning(String.format("Error - Browser Name '%s' is NOT provided and is Mandatory for OLB execution", browserName));
                throw new Exception(String.format("Error - Browser Name '%s' is NOT provided and is Mandatory for OLB execution", browserName));
            } else {
                browserName = browserName.toLowerCase();
                Logger.logComment(String.format("Browser Name provided is '%s', ensure that this is compatible with the OS platform for OLB.", browserName));
            }
        } else {
            throw new Exception(String.format("Platform OS type is not identified: %s", getDeviceOSName()));
        }
        Logger.logComment(String.format("Browser name used in properties for OS / Platform '%s' is '%s'", getDeviceOSName(), browserName));
        return browserName;
    }

    /**
     * Get browser version for OLB execution
     *
     * @return browser version
     * @throws Exception
     */
    private String getBrowserVersion() throws Exception {
        Logger.logAction("Getting the Browser Version to use in properties");
        String browserVersion = System.getProperty("browserVersion");
        return browserVersion.toLowerCase();
    }

    /**
     * Get Desktop Resolution for OLB execution
     *
     * @return resolution e.g 1028x1024
     * @throws Exception
     */
    private String getDesktopResolution() throws Exception {
        Logger.logAction("Getting the Desktop Resolution to use in properties");
        String defaultResolution = "1280x1024";
        String resolution = "";
        try {
            resolution = System.getProperty("resolution").toLowerCase();
            if (!resolution.contains("x")) {
                Logger.logWarning(String.format("Resolution is NOT provided in proper format e.g 1028x1024 : '%s'", resolution));
                throw new Exception(String.format("Resolution is NOT provided in proper format e.g 1028x1024 : '%s'", resolution));
            }
        } catch (Exception ex) {
            resolution = defaultResolution;
            Logger.logComment(String.format("Desktop Resolution is NOT provided, this execution will run on the default resolution '%s'", defaultResolution));
        }
        return resolution;
    }

    /**
     * Get Desktop Location for OLB execution
     *
     * @return location e.g US East, AP Sydney, EU Frankfurt etc
     * @throws Exception
     */
    private String getDesktopLocation() throws Exception {
        Logger.logAction("Getting the Desktop Location to use in properties");
        String defaultLocation;
        if (isWindows()) {
            defaultLocation = "US East";
        } else if (isMac()) {
            defaultLocation = "NA-CA-YYZ";
        } else {
            throw new Exception(String.format("Platform '%s' is NOT recognized or NOT yet supported", getDeviceOSName()));
        }
        String location = System.getProperty("location");
        if (location == null || location.equals("")) {
            Logger.logComment(String.format("Desktop Location is NOT provided, this execution will run on the default location '%s'", defaultLocation));
            location = defaultLocation;
        }
        return location;
    }

    /**
     * Get device platform name for Perfecto API
     *
     * @return Android or iOS
     * @throws Exception
     */
    private String getDeviceOSNameForPerfectoAPI() throws Exception {
        Logger.logAction("Formatting the OS / Platform name for Perfecto REST API");
        if (getDeviceOSName().equalsIgnoreCase(android)) {
            return "Android";
        } else if (getDeviceOSName().equalsIgnoreCase(ios)) {
            return "iOS";
        } else {
            throw new Exception(String.format("Platform OS type is not identified: %s", getDeviceOSName()));
        }
    }

    /**
     * Get number of devices to use from system property / docker file
     *
     * @return
     * @throws Exception
     */
    private int getNumberOfDevicesToBeUsed() throws Exception {
        String deviceCount = System.getProperty("deviceCount");
        if (deviceCount == null) {
            Logger.logWarning("'deviceCount' property not set so we will execute only on 1 device");
            deviceCount = "1";
        }
        Logger.logComment(String.format("deviceCount to be used: %s", deviceCount));
        return Integer.parseInt(deviceCount);
    }

    /**
     * Get Perfecto App path from system property / docker file
     *
     * @return app file path on perfecto repository
     * @throws Exception
     */
    private String getPerfectoAppPath() throws Exception {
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
     * Check if execution via Mobile Web or App
     *
     * @return true if MWeb else false
     * @throws Exception
     */
    private boolean isMobileWebExecution() throws Exception {
        String url = System.getProperty("url");
        if (url == null) {
            Logger.logComment("Mobile App execution");
            return false;
        } else {
            Logger.logComment("Mobile Web execution: " + url);
            return true;
        }
    }

    /**
     * Get Security Token from system property / docker file
     *
     * @return - perfecto token
     * @throws Exception
     */
    private String getPerfectoSecurityToken() throws Exception {
        String securityToken = System.getProperty("token");
        if (securityToken == null) {
            Logger.logWarning("Unable to find securityToken parameter");
            throw new Exception("securityToken is NOT available");
        }
        return securityToken;
    }

    /**
     * Get parameters for TestNG configuration
     *
     * @return Map of testNG parameters
     * @throws Exception
     */
    private Map<String, String> getTestNGParameters() throws Exception {
        Map<String, String> testNGParameters = new HashMap<>();

        // Set capabilities for Mobile
        if (isMobile()) {
            // Get device ID and Platform Version from our Map. Then remove the device ID we use
            Map.Entry<String, String> entry = mapOfDeviceIdAndOSVersions.entrySet().iterator().next();
            String deviceID = entry.getKey();
            String platformVersion = entry.getValue();
            mapOfDeviceIdAndOSVersions.remove(deviceID);

            Logger.logComment(String.format("This test will execute on device ID '%s' with platform Version '%s'", deviceID, platformVersion));

            // Set execution platform capabilities
            testNGParameters.put("driver.capabilities.deviceName", deviceID);

            // Check if Execution on Mobile Web or App and set capability accordingly
            if (isMobileWebExecution()) {
                testNGParameters.put("perfecto.capabilities.browserName", getBrowserName());
            } else {
                if(isIOS()) {
                    /* This line of code is required for iOS since BMO mobile apps have BMO certificate. To have a getDriver() object, we need
                    an app that does not have any 3rd part certificates. Settings app is an inbuilt default iOS app, hence we can launch Settings app to
                    initialize the driver. Later on, we use the BMO app with instrumentation enabled to replace BMO cert with Perfecto cert in the launch and login steps.
                     */
                    testNGParameters.put("perfecto.capabilities.bundleId", "com.apple.Preferences");
                } else {
                    testNGParameters.put("perfecto.capabilities.app", getPerfectoAppPath());
                }
            }
        }
        // Set capabilities for OLB
        else if (isDesktop()) {
            // via Bamboo, the spacing of 'macOS Mojave' or others causes the plan to fail. 'Big Sur' cannot have space via CI, so adding logic to convert.
            if (isMac()) {
                String macOS = getDeviceOSVersion().get(0);
                if (macOS.toLowerCase().contains("big")) {
                    macOS = "Big Sur";
                }
                testNGParameters.put("perfecto.capabilities.platformVersion", "macOS " + macOS);
            } else {
                testNGParameters.put("perfecto.capabilities.platformVersion", getDeviceOSVersion().get(0));
            }
            testNGParameters.put("perfecto.capabilities.browserName", getBrowserName());
            testNGParameters.put("perfecto.capabilities.browserVersion", getBrowserVersion());
            testNGParameters.put("perfecto.capabilities.resolution", getDesktopResolution());
            testNGParameters.put("perfecto.capabilities.location", getDesktopLocation());
        } else {
            Logger.logWarning(String.format("Execution Platform NOT recognized or NOT supported: %s", getDeviceOSName()));
            throw new Exception(String.format("Execution Platform NOT recognized or NOT supported: %s", getDeviceOSName()));
        }

        // Set capabilities common for Mobile and OLB
        testNGParameters.put("env.resources", getEnvResourceFile());
        testNGParameters.put("perfecto.capabilities.securityToken", getPerfectoSecurityToken());

        Logger.logComment("Test Execution Parameters - testNGParameters:  " + testNGParameters);
        return testNGParameters;
    }

    /**
     * Initialize XML document with Root element and first child "TestCases"
     *
     * @throws Exception
     */
    private void initializeTestCaseManagementToolXml() throws Exception {
        if (BaseTest.isALMIntegrated()) {
            documentBuilder = testManagementToolResults.newDocumentBuilder();
            testManagementToolResultsDoc = documentBuilder.newDocument();
            // root element
            root = testManagementToolResultsDoc.createElement("TestManagementSummary");
            testManagementToolResultsDoc.appendChild(root);
            testCases = testManagementToolResultsDoc.createElement("TestCases");
        }
    }


    /**
     * Single Test Method to be used in the test NG file that triggers creation of dynamic testNG file based on Bamboo plan parameters.
     *
     * @throws Exception
     */
    @Test
    public void createAndExecuteDynamicTestNG() throws Exception {
        Logger.logStep("Start of creation of TestNG file dynamically.");
        initializeTestCaseManagementToolXml();
        CreateTestNG testNG = new CreateTestNG();
        testNG.createAndExecuteTestNGFile(getNumberOfDevicesToBeUsed());
    }
}

package com.quantum.listeners;


import com.qmetry.qaf.automation.core.ConfigurationManager;
import com.quantum.steps.AutomationData;
import com.quantum.steps.BaseTest;
import com.quantum.steps.Logger;
import com.quantum.steps.interceptor.NetworkInterceptor;
import com.quantum.utils.DataProvider;
import com.quantum.utils.PerfectoExtUtils;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.Assert;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.xml.sax.InputSource;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathFactory;
import java.io.StringReader;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MyPerfectoDriverListener extends PerfectoDriverListener {
    @Override
    public void beforeInitialize(Capabilities desiredCapabilities) {

        // TODO: Perfecto Tunnel only supports Web execution for now. Rework required if Mobile also needs to use Tunnel
        // For DIT execution
        if (BaseTest.isWebDIT() || System.getProperty("interceptor") != null) {
            Logger.logComment("Web DIT execution hence creating a Perfecto Tunnel");
            String tunnelID = "";
            try {
                // For Windows machine, DIT runs would have to be executed on local machine instead of Perfecto Cloud.
                if (AutomationData.isRunMachineWindows()) {
                    Logger.logWarning("DIT Execution on Windows machine will be redirected to use Chrome Driver on Local Machine. Limitation for Windows users to run perfecto connect locally.");
                    Logger.logWarning("Ensure that 'browserPath' parameter is set with path to Chrome Driver on local windows machine.");
                    return;
                }
                // For Mac and Linux, get tunnelId since Perfecto Connect executable works fine.
                else {
                    String perfectoToken;
                    try {
                        perfectoToken = desiredCapabilities.getCapability("securityToken").toString();
                    } catch (Exception ex) {
                        // Unable to get token from desired capabilities hence trying via system properties
                        perfectoToken = AutomationData.getPerfectoToken();
                    }
                    tunnelID = establishPerfectoTunnel(perfectoToken);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            // Add capabilities for tunnel ID and accept cert prompts via chrome options.
            // Note: DIT execution is supposed to be only on 1 browser type 'Windows / Chrome'. Hence we not need to handle the certs for other browsers.
            DesiredCapabilities cap = new DesiredCapabilities();
            ChromeOptions handlingSSL = new ChromeOptions();
            handlingSSL.setAcceptInsecureCerts(true);

            cap.setCapability("tunnelId", tunnelID);
            cap.setCapability(ChromeOptions.CAPABILITY, handlingSSL);

            desiredCapabilities.merge(cap);
        }

        // For Mobile Web On Desktop - Setup Chrome options to simulate mobile device on Chrome Browser for Mobile Web on Computer
        // TODO: Commenting this for now until we find a better option to avoid flashing of screen with the Mobile view.
//        if (BaseTest.isMWebOnComputer()) {
//            String chromeDevice = "Pixel 2";
//            Logger.logComment(String.format("Setting Chrome Options to use device - '%s'", chromeDevice));
//
//            DesiredCapabilities cap = new DesiredCapabilities();
//            ChromeOptions options = new ChromeOptions();
//            Map<String, Object> mobileEmulation = new HashMap<>();
//            mobileEmulation.put("deviceName",  chromeDevice);;
//            options.setExperimentalOption("mobileEmulation", mobileEmulation);
//            cap.setCapability(ChromeOptions.CAPABILITY, options);
//            desiredCapabilities.merge(cap);
//        }

        //The below code is setting all the Windows VM timezone to ET timezone
        //This is assuming the fact all the Mac will be in ET timezone and we are making Window all in the same timezone to maintain consistency in the code
        if (BaseTest.isWindows()) {
            Map<String, Object> resourceArgs = new HashMap<>();
            String[] timezone = new String[]{"Eastern Standard Time"};
            resourceArgs.put("newtimezone", timezone);
            ((DesiredCapabilities) desiredCapabilities).setCapability("customizationScript", "pm-change-tz.yml");
            ((DesiredCapabilities) desiredCapabilities).setCapability("customizationScriptArgs", resourceArgs);
        }

        super.beforeInitialize(desiredCapabilities);

        if (null != ConfigurationManager.getBundle().getString("driver_availability_check") &&
                ConfigurationManager.getBundle().getString("driver_availability_check").toLowerCase().equals("yes") &&
                null != ((DesiredCapabilities) desiredCapabilities).getCapability("deviceName") &&
                null == ((DesiredCapabilities) desiredCapabilities).getCapability("deviceSessionId")
        ) {
            try {
                PerfectoExtUtils.loadMyCert();
                String deviceid = ((DesiredCapabilities) desiredCapabilities).getCapability("deviceName").toString();
                PerfectoExtUtils myPerfecto = new PerfectoExtUtils();
                String res = PerfectoExtUtils.retrieveDeviceInfo(deviceid);
                DocumentBuilderFactory domFactory = DocumentBuilderFactory.newInstance();

                DocumentBuilder builder = domFactory.newDocumentBuilder();
                Document dDoc = builder.parse(new InputSource((new StringReader(res))));

                XPath xPath = XPathFactory.newInstance().newXPath();
                Node ndInuse = (Node) xPath.evaluate("handset/inUse", dDoc, XPathConstants.NODE);
                Node ndavailable = (Node) xPath.evaluate("handset/available", dDoc, XPathConstants.NODE);
                Node ndStatus = (Node) xPath.evaluate("handset/status", dDoc, XPathConstants.NODE);
                if (Boolean.valueOf(ndInuse.getTextContent()))
                    if (null != ConfigurationManager.getBundle().getString("force_release_device") &&
                            ConfigurationManager.getBundle().getString("force_release_device").toLowerCase().equals("yes"))
                        PerfectoExtUtils.releaseDevice(deviceid);
                    else
                        Assert.fail("Device is in use...");
                else if (!Boolean.valueOf(ndavailable.getTextContent())
                        || !ndStatus.getTextContent().toLowerCase().trim().equals("connected"))
//                    throw new AutomationError("Device is unavailable or having error...");
                    Assert.fail("Device is unavailable or having error...");

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Establish Perfecto Connect Tunnel and get Tunnel ID to set in Capabilities
     *
     * @param securityToken - perfecto token
     * @return tunnel ID
     * @throws Exception
     */
    String establishPerfectoTunnel(String securityToken) throws Exception {
        String tunnelID = "";
        String perfectoConnect;
        String command = "";

        // Get Absolute path of tunnel client
        Path path = Paths.get("resources/tunnel/");

        // Identify tunnel client based on Machine OS that kicks off execution & Generate command to get Tunnel ID
        if (AutomationData.isRunMachineMac()) {
            perfectoConnect = "perfectoconnect-mac";
        } else if (AutomationData.isRunMachineWindows()) {
            //  TODO: Windows users need to  whitelist this exe on their machine
            perfectoConnect = "perfectoconnect-windows.exe";
        } else {
            perfectoConnect = "perfectoconnect-linux";
        }

        int proxyPort = Integer.parseInt(ConfigurationManager.getBundle().getString("ntlmProxyPort"));
        String proxyUser = ConfigurationManager.getBundle().getString("ntlmProxyUser");
        String proxyPassword = ConfigurationManager.getBundle().getString("ntlmProxyPassword");
        String proxyDomain = ConfigurationManager.getBundle().getString("ntlmProxyDomain");
        // Generate command to get Tunnel ID
        if (AutomationData.isRunMachineLinux()) {
            if (System.getProperty("interceptor") == null) {
                command = String.format("%s/%s start -c bmo-qaed.perfectomobile.com -s %s --proxylog --outgoingproxyuser=%s --outgoingproxypass=%s --outgoingproxyip=10.199.252.62 --outgoingproxyport=%s", path.toAbsolutePath(), perfectoConnect, securityToken, proxyUser, proxyPassword, proxyPort);
            }else {
                command = String.format("%s/%s start --cloudurl=bmo-qaed.perfectomobile.com --securitytoken=%s --bridgeproxyip=%s --bridgeproxyport=%s", path.toAbsolutePath(), perfectoConnect, securityToken, NetworkInterceptor.hostIp, NetworkInterceptor.proxyPort);
            }
        } else {
            if (System.getProperty("interceptor") == null) {
                command = String.format("%s/%s start --cloudurl=bmo-qaed.perfectomobile.com --securitytoken=%s", path.toAbsolutePath(), perfectoConnect, securityToken);
            } else {
                command = String.format("%s/%s start --cloudurl=bmo-qaed.perfectomobile.com --securitytoken=%s --bridgeproxyip=%s --bridgeproxyport=%s", path.toAbsolutePath(), perfectoConnect, securityToken, NetworkInterceptor.hostIp, NetworkInterceptor.proxyPort);
            }
        }

        // Execute Command to get Tunnel ID
        Logger.logComment(String.format("Command to get Tunnel ID: %s", command));
        try {
            tunnelID = BaseTest.runCMD(command);
            Logger.logComment("tunnelID: " + tunnelID);
        } catch (Exception ex) {
            Logger.logWarning("Unable to get tunnelID: " + ex.getMessage());
            ex.printStackTrace();
        }
        return tunnelID;
    }

    /**
     * return perfecto test url
     *
     * @return String
     */
    public static String retrieveTestExecutionByExternalId(List<String> executionIds, String scenarioName) throws Exception {
        //execution Ids list size max is number of threads currently running. e.g. 10
        for (String execId: executionIds){
            String url = String.format("https://bmo-qaed.app.perfectomobile.com/export/api/v1/test-executions?externalId[0]=%s", execId);
            String response;
            try {
                response = DataProvider.connectToPerfectoWithQAProxy(url).body().string();
            } catch (Exception e){
                Logger.logWarning(String.format("Perfecto connection to external report with id %s failed.",execId));
                continue;
            }
            Pattern pattern = Pattern.compile("\"id\":\"([^,]+)\",\"externalId\":\"([^,]+)\",\"name\":\""+scenarioName+"\"", Pattern.CASE_INSENSITIVE);
            Matcher matcher = pattern.matcher(response);
            Logger.logComment(String.format("DEBUG: Perfecto Report Response: %s",response));
            if (matcher.find()) {  //is there a match with external ID?
                Logger.logComment(String.format("ALM perfecto report found for execution ID and scenario name %s: %s",execId, scenarioName));
                return "Environment: " + ((AutomationData.Environments.getWebEnvironment() == null) ? "N/A" : AutomationData.Environments.getWebEnvironment()) +
                        "\nScenario Name: " + ((scenarioName == null) ? "N/A" : scenarioName) +
                        "\nCard Number: " + ((AutomationData.getCardNumber() == null) ? "N/A" : AutomationData.getCardNumber()) +
                        String.format("\nPerfecto Group URL: https://bmo-qaed.app.perfectomobile.com/reporting/library?externalId[0]=%s", matcher.group(2)) +
                        String.format("\nPerfecto Test URL: https://bmo-qaed.app.perfectomobile.com/reporting/test/%s", matcher.group(1));
            } else {
                Logger.logComment(String.format("Nothing found for this execution Id %s and scenario %s",execId,scenarioName));
            }
        }
        Logger.logWarning("Nothing found for ALL current execution Ids");
        return "N/A";
    }
}
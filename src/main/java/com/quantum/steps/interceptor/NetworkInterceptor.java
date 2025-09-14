package com.quantum.steps.interceptor;

import com.qmetry.qaf.automation.core.ConfigurationManager;
import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.BaseTest;
import com.quantum.steps.Logger;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import net.lightbody.bmp.BrowserMobProxy;
import net.lightbody.bmp.BrowserMobProxyServer;
import net.lightbody.bmp.client.ClientUtil;
import net.lightbody.bmp.mitm.manager.ImpersonatingMitmManager;
import net.lightbody.bmp.proxy.CaptureType;
import net.lightbody.bmp.proxy.auth.AuthType;
import org.openqa.selenium.Proxy;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.Inet4Address;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.UnknownHostException;
import java.util.HashSet;

import static net.lightbody.bmp.proxy.CaptureType.*;

public class NetworkInterceptor extends BaseTest {

    public static int proxyPort = 0;
    public static String hostIp = "";
    public static BrowserMobProxy browserMobProxyServer = null;
    private static HashSet<CaptureType> proxyCaptureTypes = new HashSet<CaptureType>();


    static {
        try {
            Logger.logComment("Network Interceptor static block");
            hostIp = Inet4Address.getLocalHost().getHostAddress();
            ServerSocket s = new ServerSocket(0);
            proxyPort = s.getLocalPort();
            s.close();
            proxyCaptureTypes.add(REQUEST_HEADERS);
            proxyCaptureTypes.add(REQUEST_COOKIES);
            proxyCaptureTypes.add(REQUEST_CONTENT);
            proxyCaptureTypes.add(RESPONSE_HEADERS);
            proxyCaptureTypes.add(RESPONSE_COOKIES);
            proxyCaptureTypes.add(RESPONSE_BINARY_CONTENT);
            proxyCaptureTypes.add(REQUEST_BINARY_CONTENT);
        } catch (Exception ex) {
            Logger.logWarning("Exception in Network Interceptor static block setup");
            ex.printStackTrace();
        }
    }

    public static DesiredCapabilities startProxy(String chainedProxyHost, Integer chainedProxyPort, String proxyUser, String proxyPassword) throws UnknownHostException {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        // start proxy
        try {
            browserMobProxyServer = new BrowserMobProxyServer();
            browserMobProxyServer.setTrustAllServers(true);
            browserMobProxyServer.setMitmManager(ImpersonatingMitmManager.builder().trustAllServers(true).build());
            InetSocketAddress perfectoProxy = new InetSocketAddress(
                    chainedProxyHost,
                    chainedProxyPort);
            browserMobProxyServer.chainedProxyAuthorization(
                    proxyUser,
                    proxyPassword,
                    AuthType.BASIC);
            browserMobProxyServer.setChainedProxy(perfectoProxy);

            // get the Selenium proxy object
            final Proxy seleniumProxy = ClientUtil.createSeleniumProxy(browserMobProxyServer);
            seleniumProxy.setHttpProxy(hostIp + ":" + browserMobProxyServer.getPort());
            seleniumProxy.setSslProxy(hostIp + ":" + browserMobProxyServer.getPort());

            // configure it as a desired capability and grab them from current driver instance
            capabilities.setCapability(CapabilityType.PROXY, seleniumProxy);

            // enable more detailed HAR capture, if desired (see CaptureType for the complete list)
            browserMobProxyServer.start(proxyPort, Inet4Address.getByName(hostIp), Inet4Address.getByName(chainedProxyHost));

        } catch (Exception e) {
            Logger.logComment(String.format("Can't start proxy", e));
        }
        return capabilities;
    }

    public static void enableCapture() {
        browserMobProxyServer.newHar();
        browserMobProxyServer.enableHarCaptureTypes(proxyCaptureTypes);
    }

    public static void disableCapture() {
        browserMobProxyServer.disableHarCaptureTypes(proxyCaptureTypes);
        browserMobProxyServer.endHar();
    }

    public static void stopProxy() {
        if (browserMobProxyServer.isStarted()) {
            try {
                browserMobProxyServer.stop();
            } catch (IllegalStateException ignore) {
            }
        }
    }

    @QAFTestStep
    @Given("^Start Proxy Interceptor$")
    public void startProxyInterceptor() throws Exception {
        if (browserMobProxyServer == null) {
            startProxy(
                    ConfigurationManager.getBundle().getString("ntlmProxyHost"),
                    Integer.parseInt(ConfigurationManager.getBundle().getString("ntlmProxyPort")),
                    ConfigurationManager.getBundle().getString("ntlmProxyUser"),
                    ConfigurationManager.getBundle().getString("ntlmProxyPassword"));
        }
    }

    @QAFTestStep
    @And("^Stop Proxy Interceptor$")
    public void stopProxyInterceptor() throws Exception {
        stopProxy();
    }
}

package com.quantum.listeners;

import com.qmetry.qaf.automation.core.ConfigurationManager;
import com.qmetry.qaf.automation.ui.webdriver.QAFWebDriverCommandAdapter;
import com.quantum.steps.AutomationData;
import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import org.openqa.selenium.Capabilities;

public class ProxyListener extends QAFWebDriverCommandAdapter {

    // Proxy details that need to be consumed by any services if need to set proxy
    public static final String proxyHost = ConfigurationManager.getBundle().getString("ntlmProxyHost");
    public static final int proxyPort = Integer.parseInt(ConfigurationManager.getBundle().getString("ntlmProxyPort"));
    public static final String proxyUser = ConfigurationManager.getBundle().getString("ntlmProxyUser");
    public static final String proxyPassword = ConfigurationManager.getBundle().getString("ntlmProxyPassword");
    public static final String proxyDomain = ConfigurationManager.getBundle().getString("ntlmProxyDomain");

    // Prod proxy details
    public static final String proxyUserProd = ConfigurationManager.getBundle().getString("proxyUserName");
    public static final String proxyPasswordProd = ConfigurationManager.getBundle().getString("proxyPassword");
    public static final String proxyHostProd = ConfigurationManager.getBundle().getString("proxyHost");
    public static final int proxyPortProd = Integer.parseInt(ConfigurationManager.getBundle().getString("proxyPort"));

    @Override
    public void beforeInitialize(Capabilities desiredCapabilities) {

        super.beforeInitialize(desiredCapabilities);
    }

    /**
     * Set NTLM Auth
     *
     * @return RequestSpecification request
     */
    public static RequestSpecification setRequestAuth(RequestSpecification request) throws Exception {
        RestAssured.useRelaxedHTTPSValidation();

        // Prod execution needs a different proxy
        if (AutomationData.Environments.isProd()) {
            return request.auth().ntlm(proxyUserProd, proxyPasswordProd, "", "").proxy(proxyHostProd, proxyPortProd);
        }
        return request.auth().ntlm(proxyDomain+"\\"+proxyUser, proxyPassword, "", "").proxy(proxyHost, proxyPort);
    }
}
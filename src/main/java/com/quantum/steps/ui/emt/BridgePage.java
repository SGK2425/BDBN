package com.quantum.steps.ui.emt;

import com.quantum.interfaces.BridgePageInterface;
import com.quantum.locale.LocaleMobile;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;

public class BridgePage extends PageObject_Base implements BridgePageInterface {


    private String receive = "emt/depositMoneyBridge.html?receiveEmtToken=";
    private String fulFill = "fulfill/fulfillRequestBridge.html?receiveFulfillToken=";
    private String bridgeButtonLocator = "//*[contains(@class, 'button primary')]";
    private String depositButtonLocator = String.format("//*[contains(text(), '%s')]", LocaleMobile.EMTLanding.bridgeReceiveBtn);
    private String acceptRequestButtonLocator = String.format("//*[contains(text(), '%s')]", LocaleMobile.EMTLanding.bridgeFulFillBtn);

    private static ThreadLocal<String> bridgeEnvironment = new ThreadLocal<>();

    /**
     * Set Bridge Page Url
     * @throws Exception
     */
    private static void setBridgePageUrl() throws Exception {
        String env = getBridgeEnvironment();
        bridgeEnvironment.set(env);
    }

    /**
     * Get Bridge Page Url
     * @return bridge page url
     * @throws Exception
     */
    private String getBridgePageUrl() throws Exception {
        setBridgePageUrl();
        return bridgeEnvironment.get();
    }

    @Override
    public void launchReceiveBridgePage(String token) throws Exception {
        Logger.logAction(String.format("Launch Receive Bridge Page for token '%s'", token));
        getDriver().get(getReceiveBridgePageUrl(token));
        waitForBridgePageToLoad();
    }

    @Override
    public void launchFulFillBridgePage(String token) throws Exception {
        Logger.logAction(String.format("Launch FulFill Bridge Page for token '%s'", token));
        getDriver().get(getFulFillBridgePageUrl(token));
        waitForBridgePageToLoad();
    }

    @Override
    public void selectDepositMoneyOnBridgePage() throws Exception {
        clickElementByXPath(depositButtonLocator, AutomationData.WAIT_TIME_1S);
        waitForPageToLoad();
        verifyBridgeLink();
    }

    @Override
    public void selectFulFillMoneyOnBridgePage() throws Exception {
        clickElementByXPath(acceptRequestButtonLocator, AutomationData.WAIT_TIME_1S);
        waitForPageToLoad();
        verifyBridgeLink();
    }

    /**
     * Get Bridge Environment
     * @return Bridge Environment link
     * @throws Exception
     */
    private static String getBridgeEnvironment() throws Exception {
        Logger.logAction("Getting Bridge Page Environment");
        String env;
        if (isOLB()) {
            Logger.logWarning("Bridge Page not required for 'OLB'");
            throw new Exception("Bridge Page not required for 'OLB'");
        } else {
            env = getMobileEnv();
            if (env.contains(AutomationData.Environments.production)) {
                Logger.logWarning("Bridge Page NOT supported for Production environments");
                throw new Exception("Bridge Page NOT supported for Production environments");
            } else {
                env = env.substring(env.length() - 1);
                String bridgePageUrl = String.format("https://online%s.qa.bmo.com", env);
                Logger.logComment(String.format("Bridge Environment to be used is '%s'", bridgePageUrl));
                return bridgePageUrl;
            }
        }
    }

    /**
     * Get receive bridge page with token
     * @param token receive token
     * @return receive bridge page with token
     * @throws Exception
     */
    private String getReceiveBridgePageUrl(String token) throws Exception {
        String baseUrl = getBridgePageUrl();
        return String.format("%s/%s%s", baseUrl, receive, token);
    }

    /**
     * Get fulfill bridge page with token
     * @param token fulfill token
     * @return fulfill bridge page with token
     * @throws Exception
     */
    private String getFulFillBridgePageUrl(String token) throws Exception {
        String baseUrl = getBridgePageUrl();
        return String.format("%s/%s%s", baseUrl, fulFill, token);
    }

    /**
     * Wait for Bridge Page to load
     * @throws Exception
     */
    private void waitForBridgePageToLoad() throws Exception {
        Logger.logAction("Wait for Bridge Page to Load");
        waitForPageToLoad();
        waitForElementToLoadByLocator(bridgeButtonLocator);
    }


    /**
     * Verify that link to MWeb and App (deeplink) worked properly.
     * @throws Exception
     */
    private void verifyBridgeLink() throws Exception {
        if (isMobileApp()) {
            throw new Exception("Bridge Links NOT yet supported for Mobile app");
        } else {
            String currentUrl = getDriver().getCurrentUrl();
            String bridgeUrl = getBridgePageUrl();
            Logger.logComment(String.format("Current URL: %s", currentUrl));
            Logger.logComment(String.format("Bridge URL: %s", bridgeUrl));

            // Check if environment index matches if 'online1.qa.bmo.com' and 'mob1.qa.bmo.com'
            String[] split1 = currentUrl.split("\\.");
            String[] split2 = bridgeUrl.split("\\.");
            if ((split1[0].substring(split1[0].length() - 1)).equals(split2[0].substring(split2[0].length() - 1))) {
                Logger.logComment("Bridge Page to Mobile Web link matches");
            } else {
                Logger.logWarning(String.format("Bridge Page to Mobile Web link does NOT match. Bridge '%s' \nMobile Web '%s'", bridgeUrl, currentUrl));
                throw new Exception(String.format("Bridge Page to Mobile Web link does NOT match. Bridge '%s' \nMobile Web '%s'", bridgeUrl, currentUrl));
            }
        }
    }
}
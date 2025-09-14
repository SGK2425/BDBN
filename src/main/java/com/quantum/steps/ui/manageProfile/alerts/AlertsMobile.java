package com.quantum.steps.ui.manageProfile.alerts;

import com.quantum.locale.LocaleMobile;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.alert.BOS_getAlertsProfile;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class AlertsMobile extends AlertsBase {
    private static final By alertsPreferenceCardXpath = By.xpath(String.format("//*[contains(text(),'%s')]//ancestor::fdc-card", LocaleMobile.Alerts.alertPreferenceTxt));
    private static final By alertsPreferenceAdditionalCardXpath = By.xpath(String.format("//*[contains(text(),'%s')]//ancestor::fdc-card", LocaleWeb.Alerts.alertPreferenceAdditionalTxt));
     private static final By bmoAppAlertCardXpath = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleMobile.Alerts.getAlertsOnAppHdr));
    private static final By profileLinkXpath = By.xpath(String.format(".//Strong[contains(text(),'%s')]", LocaleMobile.Alerts.profileBreadCrumbLink));
    private static final By learnAboutAppNotificationsToggleXpath = By.xpath(String.format("//*[@class='mt-4p']//*[@class='badge light-grey small']"));
    private static final By alertsStencilXpath = By.xpath("//app-alert//fdc-stencil");
    private static final By iFrameXpath = By.xpath("(.//h1[@id='header'])[1]");  ////h1[@class='bmo-app-header-title']
    private final Takeover takeover = new Takeover(By.xpath("//app-inline-takeover"), 3);
    private static final By takeOverTitleXpath = By.xpath("(//h1[@id='header'])[1]");
    private static final By exitButtonXpath = By.xpath("//*[@id='select-rewards-card-takeover-bottom-link']//button");
    private static final By leaveButtonXpath = By.xpath("//fdc-overlay-banner//*[@id='edit-payee-takeover-banner-primary-button']//button");
    private static final By closeButtonXpath = By.xpath(String.format(".//*[@id='close']"));
    private static final By backButtonXpath = By.xpath(String.format(".//*[@id='back']"));
    static ThreadLocal<Boolean> isQuickSetup = ThreadLocal.withInitial(() -> false);

    public void verifyAlertsPage() throws Exception {
        waitForElementToPresentAndDisplayed(alertsPageTitleXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(alertsPreferenceCardXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(bmoAppAlertCardXpath, AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(quickSetupCardXpath, AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(advanceSettingsCardXpath, AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(new ByChained(alertsPreferenceCardXpath, profileLinkXpath), AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(bmoAppAlertCardXpath, AutomationData.WAIT_TIME_5S);
//        waitForElementToPresentAndDisplayed(new ByChained(bmoAppAlertCardXpath, learnAboutAppNotificationsToggleXpath), AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(new ByChained(quickSetupCardXpath, setupLinkXpath), AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(new ByChained(advanceSettingsCardXpath, customizeLinkXpath), AutomationData.WAIT_TIME_5S);
    }
    @Override
    public void verifyGetYourAlertOnBMOAppTile() throws Exception {
        waitForElementToPresentAndDisplayed(bmoAppAlertCardXpath, AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(new ByChained(bmoAppAlertCardXpath, learnAboutAppNotificationsToggleXpath), AutomationData.WAIT_TIME_60S);
        WebElement learnAboutAppNotification = findElementBy(learnAboutAppNotificationsToggleXpath);
        Logger.logComment("Verifying Toggle off");
        learnAboutAppNotification.click();
        Logger.logComment("Verifying Toggle on");
        learnAboutAppNotification.click();
    }
    @Override
    public void verifyAlertsPreferencesTile() throws Exception {
        waitForElementToPresentAndDisplayed(alertsPreferenceCardXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(alertsPreferenceCardXpath, profileLinkXpath), AutomationData.WAIT_TIME_60S);
        String alertPreferenceTxt = findElementBy(alertsPreferenceCardXpath).getAttribute("innerText");
        String alertAdditionalPreferenceTxt;
        Logger.logComment(String.format("Verifying '%s' on Alerts page", LocaleWeb.Alerts.alertPreferenceTxt1));
        Assert.assertTrue(alertPreferenceTxt.contains(LocaleWeb.Alerts.alertPreferenceTxt1), String.format("'%s' Actual card doesn't contain expected Txt '%s'", alertPreferenceTxt, LocaleWeb.Alerts.alertPreferenceTxt1));
        List<Map> deliveryMethodList = BOS_getAlertsProfile.getDeliveryMethodList();
        ArrayList<String> primaryTextToVerify = new ArrayList<>();
        ArrayList<String> additionalTextToVerify = new ArrayList<>();

        for (Map deliveryMethod : deliveryMethodList) {
            Boolean isPrimary = (Boolean) deliveryMethod.get(BOS_Base.Key.primary);
            if (deliveryMethod.get(BOS_Base.Key.type).equals("EmailDeliveryMethod")) {
                String emailAlertTxt = String.format(LocaleWeb.Alerts.emailAlertsToTxt, deliveryMethod.get(BOS_Base.Key.email));
                if (isPrimary) {
                    primaryTextToVerify.add(LocaleWeb.Alerts.emailLabel);
                    primaryTextToVerify.add(emailAlertTxt);
                } else {
                    additionalTextToVerify.add(LocaleWeb.Alerts.emailLabel);
                    additionalTextToVerify.add(emailAlertTxt);
                }
            }
            if (deliveryMethod.get(BOS_Base.Key.type).equals("PhoneDeliveryMethod")) {
                String phoneAlertTxt = String.format(LocaleWeb.Alerts.sendAlertToTxt, common.getMobileNumberFormat((String) deliveryMethod.get(BOS_Base.Key.phoneNumber)));
                if (isPrimary) {
                    primaryTextToVerify.add(LocaleWeb.Alerts.textMessageLabel);
                    primaryTextToVerify.add(phoneAlertTxt);
                } else {
                    additionalTextToVerify.add(LocaleWeb.Alerts.textMessageLabel);
                    additionalTextToVerify.add(phoneAlertTxt);
                }
            }

        }
        primaryTextToVerify.forEach(label -> {
            Logger.logComment(String.format("Verifying the Alert Preference text '%s' in content", label));
            Assert.assertTrue(alertPreferenceTxt.contains(label),
                    String.format("'%s' Expected Alert Preference text not seen in actual content '%s'", label, alertPreferenceTxt));
        });
        if (additionalTextToVerify.size() >= 1) {
            alertAdditionalPreferenceTxt = findElementBy(alertsPreferenceAdditionalCardXpath).getAttribute("innerText");
            additionalTextToVerify.forEach(label -> {
                Logger.logComment(String.format("Verifying the Alert Preference text '%s' in content", label));
                Assert.assertTrue(alertAdditionalPreferenceTxt.contains(label),
                        String.format("'%s' Expected Alert Preference text not seen in actual content '%s'", label, alertAdditionalPreferenceTxt));
            });

        }
    }
    @Override
    public void enableEmailAlerts() throws Exception {
        waitForElementToPresentAndDisplayed(alertsPreferenceCardXpath, AutomationData.WAIT_TIME_60S);
        List<Map> deliveryMethodList = BOS_getAlertsProfile.getDeliveryMethodList();
        for (Map deliveryMethod : deliveryMethodList) {
            if (deliveryMethod.get(BOS_Base.Key.type).equals("EmailDeliveryMethod")) {
                String apiStatus = (String) deliveryMethod.get(BOS_Base.Key.status);
                String emailAlertTxt = String.format(LocaleWeb.Alerts.emailAlertsToTxt, deliveryMethod.get(BOS_Base.Key.email));
                if (apiStatus.equalsIgnoreCase("DISABLED")) {
                    verifyAndClickOnEmailStatusButton(emailAlertTxt, apiStatus);
                    Logger.logComment("Verifying Enable/Disable Alerts Banner");
                    verifyEnableDisableBanner(apiStatus);
                    Logger.logComment("Clicking Enable/Disable Button on Banner");
                    clickEnabledDisabledButtonOnBanner(apiStatus);
                    managePayees.verifySnackBarAlert();
                    break;
                }
            }
        }
    }
    @Override
    public void verifyQuickSetupTileAndTakeOver() throws Exception {
        waitForElementToPresentAndDisplayed(quickSetupCardXpath, AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(new ByChained(quickSetupCardXpath, setupLinkXpath), AutomationData.WAIT_TIME_5S);
        String quickSetupTxt = findElementBy(quickSetupCardXpath).getAttribute("innerText");
        Logger.logComment(String.format("Verifying '%s' on Quick Setup Alert Tile", LocaleWeb.Alerts.quickSetupTxt));
        Assert.assertTrue(quickSetupTxt.contains(LocaleWeb.Alerts.quickSetupTxt), String.format("'%s' Actual card doesn't contain expected Txt '%s'", quickSetupTxt, LocaleWeb.Alerts.quickSetupTxt));
        findElementBy(new ByChained( setupLinkXpath)).click();
        waitForAnElementPresenceToBeLocatedBy(takeOverTitleXpath, AutomationData.WAIT_TIME_90S);
        isQuickSetup.set(true);
        String actualTitle = findElementBy(takeOverTitleXpath).getAttribute("innerText");
        Assert.assertEquals(actualTitle, LocaleWeb.Alerts.quickSetup, String.format("'%s' Takeover expected title is not as actual '%s'", LocaleWeb.Alerts.quickSetup, actualTitle));
        waitForAnElementPresenceToBeLocatedBy(iFrameXpath, AutomationData.WAIT_TIME_120S);
          common.verifyPageTitle(LocaleWeb.Alerts.quickSetupPageTitle);
        try {
            waitForAnElementPresenceToBeLocatedBy(frameHeaderXpath, AutomationData.WAIT_TIME_60S);
            Logger.logComment("Verifying Error screen not seen on takeover in the frame");
            waitForAnElementPresenceToBeLocatedBy(frameErrorXpath, AutomationData.WAIT_TIME_5S);
            Assert.assertTrue(false, "Error Message not expected but seen on iFrame");
        } catch (Exception e) {
            Logger.logComment("Error not seen in Frame so proceeding ahead to next step validations");
            waitForAnElementPresenceToBeLocatedBy(quickSetupNextButtonXpath, AutomationData.WAIT_TIME_10S);
            WebElement nextButton = findElementBy(quickSetupNextButtonXpath);
            Logger.logComment(String.format("Verifying Next Button '%s' is Displayed", quickSetupNextButtonXpath));
            Assert.assertTrue(nextButton.isDisplayed(), "Next Button is expected to be displayed");
            Logger.logComment(String.format("Verifying Next Button '%s' is Enabled", quickSetupNextButtonXpath));
            Assert.assertTrue(nextButton.isEnabled(), "Next Button is expected to be enabled");
        } finally {
            getDriver().switchTo().defaultContent();
        }
    }
    @Override
    public void clickOnExitOnTakeOver() throws Exception {

        if (isQuickSetup.get()) {
            Logger.logComment("Verifying close action for Quick quick setup");
            waitForAnElementPresenceToBeLocatedBy(closeButtonXpath, AutomationData.WAIT_TIME_60S);
            findElementBy(closeButtonXpath).click();
            isQuickSetup.set(false);
            } else {
            Logger.logComment("Verifying close action for Advance settings");
            waitForAnElementPresenceToBeLocatedBy(backButtonXpath, AutomationData.WAIT_TIME_60S);
            findElementBy(backButtonXpath).click();
                   }
    }

    @Override
    public void clickOnLeaveButton() throws Exception {
        Logger.logComment("This step execution is not needed in mobile app");
    }

    @Override
    public void verifyAdvanceSettingTileAndTakeOver() throws Exception {
        waitForElementToPresentAndDisplayed(advanceSettingsCardXpath, AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(new ByChained(advanceSettingsCardXpath, customizeLinkXpath), AutomationData.WAIT_TIME_5S);
        Logger.logComment(String.format("Verifying '%s' on Quick Advance Setting Tile", LocaleWeb.Alerts.advanceSettingsTxt));
        String advanceSettingsTxt = findElementBy(advanceSettingsCardXpath).getAttribute("innerText");
        Assert.assertTrue(advanceSettingsTxt.contains(LocaleWeb.Alerts.advanceSettingsTxt), String.format("'%s' Actual card doesn't contain expected Txt '%s'", advanceSettingsTxt, LocaleWeb.Alerts.advanceSettingsTxt));
        findElementBy(new ByChained(customizeLinkXpath)).click();
        waitForAnElementPresenceToBeLocatedBy(takeOverTitleXpath, AutomationData.WAIT_TIME_60S);
        String actualTitle = findElementBy(takeOverTitleXpath).getAttribute("innerText");
        Assert.assertEquals(actualTitle, LocaleWeb.Alerts.advanceSettings, String.format("'%s' Takeover expected title is not as actual '%s'", LocaleWeb.Alerts.advanceSettings, actualTitle));
        waitForAnElementPresenceToBeLocatedBy(iFrameXpath, AutomationData.WAIT_TIME_90S);
        common.verifyPageTitle(LocaleWeb.Alerts.advancedSettingPageTitle);
        try {
            waitForAnElementPresenceToBeLocatedBy(frameHeaderXpath, AutomationData.WAIT_TIME_10S);
            Logger.logComment("Verifying Error screen not seen on takeover in the frame");
            waitForAnElementPresenceToBeLocatedBy(frameErrorXpath, AutomationData.WAIT_TIME_5S);
            Assert.assertTrue(false, "Error Message not expected but seen on iFrame");
        } catch (Exception e) {
            Logger.logComment("Error not seen in Frame so proceeding ahead to next step validations");
            waitForAnElementPresenceToBeLocatedBy(alertsAccountPageFormXpath, AutomationData.WAIT_TIME_10S);
            WebElement form = findElementBy(alertsAccountPageFormXpath);
            Logger.logComment(String.format("Verifying advanced setting form '%s' is displayed", alertsAccountPageFormXpath));
            Assert.assertTrue(form.isDisplayed(), String.format("Advanced setting form '%s' is displayed", alertsAccountPageFormXpath));
        } finally {
            getDriver().switchTo().defaultContent();
        }
    }


}
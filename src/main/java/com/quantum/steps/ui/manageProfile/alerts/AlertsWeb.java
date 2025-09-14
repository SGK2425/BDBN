package com.quantum.steps.ui.manageProfile.alerts;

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

public class AlertsWeb extends AlertsBase {

    private static final By myAlertsButtonXpath = By.xpath(String.format("//*[contains(text(),'%s')]//ancestor::button", LocaleWeb.Alerts.myAlertsButtonLabel));
    private static final By alertsPageXpath = By.xpath("//app-alert-preference");
    private static final By alertsPageTitleXpath = By.xpath(".//h1[contains(@class,'page-title')]");
    private static final By alertsPreferenceCardXpath = By.xpath(String.format("//*[contains(text(),'%s')]//ancestor::fdc-card", LocaleWeb.Alerts.alertPreferenceTxt));
    private static final By alertsPreferenceAdditionalCardXpath = By.xpath(String.format("//*[contains(text(),'%s')]//ancestor::fdc-card", LocaleWeb.Alerts.alertPreferenceAdditionalTxt));
    private static final By profileLinkXpath = By.xpath(String.format(".//fdc-link//a//span[contains(text(),'%s')]", LocaleWeb.Alerts.profileBreadCrumbLink));
    private static final By learnAboutAppNotificationsLinkXpath = By.xpath(String.format(".//fdc-link//a//span[contains(text(),'%s')]", LocaleWeb.Alerts.learnAboutAppNotifications));
    private static final By iFrameXpath = By.xpath("//iframe[@id='AlertSPA1']");
    private final Takeover takeover = new Takeover(By.xpath("//app-inline-takeover"), 3);
    private static final By takeOverTitleXpath = By.xpath("//*[@id='select-rewards-card-takeover-title']");
    private static final By exitButtonXpath = By.xpath("//*[@id='select-rewards-card-takeover-bottom-link']//button");
    private static final By leaveButtonXpath = By.xpath("//fdc-overlay-banner//*[@id='edit-payee-takeover-banner-primary-button']//button");
    private static final String fdcBadgeXpath = "//*[contains(text(),'%s')]//parent::div//fdc-badge//*[contains(text(),'%s')]";
    private static final String buttonLabelXpath = "//*[contains(text(),'%s')]//ancestor::div[@class='ng-star-inserted']//following-sibling::div//*[contains(text(),'%s')]";

    private static final By verifyMobileModalXpath = By.xpath("//app-verify-phone//fdc-modal");
    private static final By verifyMobileModalTitleXpath = By.xpath(".//*[@id='global-modal-title']");
    private static final By verifyMobileModalCloseButtonXpath = By.xpath(".//*[@id='global-modal-close-button']");
    private static final By verifyMobileModalContentXpath = By.xpath(".//*[@modalcontent]");
    private static final By sendVerificationButtonXpath = By.xpath(String.format(".//button//*[contains(text(),'%s')]", LocaleWeb.Alerts.sendVerificationLabel));
    private static final By cancelButtonXpath = By.xpath(String.format(".//button//*[contains(text(),'%s')]", LocaleWeb.Alerts.cancelLabel));
    private static final By oneMoreStepModalTitleXpath = By.xpath(String.format(".//*[@id='global-modal-title']//*[contains(text(),\"%s\")]", LocaleWeb.Alerts.oneMoreStepTitle));

    private static final By iHaveVerifiedButtonXpath = By.xpath(String.format(".//*[contains(text(),\"%s\")]//ancestor::button", LocaleWeb.Alerts.iHaveVerifiedTxt));
    private static final By sendNewMessageButtonXpath = By.xpath(String.format(".//button//*[contains(text(),'%s')]", LocaleWeb.Alerts.sendNewMessage));
    private static final By alertsStencilXpath = By.xpath("//app-alert//fdc-stencil");

    private static final By enableDisableBannerXpath = By.xpath("//*[@id='enable-disable-email-phone-takeover-banner']/fdc-overlay/div[1]");
    private static final By enableDisableButtonXpath = By.xpath("//fdc-button[@id='enable-disable-email-phone-takeover-banner-primary-button']//button");
    private static final By enableDisableCancelButtonXpath = By.xpath("//fdc-button[@id='enable-disable-email-phone-takeover-banner-secondary-button']//button");



    @Override
    public void verifyAlertsPage() throws Exception {
        waitForElementToPresentAndDisplayed(alertsPageTitleXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(alertsPreferenceCardXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(bmoAppAlertCardXpath, AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(quickSetupCardXpath, AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(advanceSettingsCardXpath, AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(new ByChained(alertsPreferenceCardXpath, profileLinkXpath), AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(new ByChained(bmoAppAlertCardXpath, learnAboutAppNotificationsLinkXpath), AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(new ByChained(quickSetupCardXpath, setupLinkXpath), AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(new ByChained(advanceSettingsCardXpath, customizeLinkXpath), AutomationData.WAIT_TIME_5S);
    }

    @Override
    public void verifyGetYourAlertOnBMOAppTile() throws Exception {
        waitForElementToPresentAndDisplayed(bmoAppAlertCardXpath, AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(new ByChained(bmoAppAlertCardXpath, learnAboutAppNotificationsLinkXpath), AutomationData.WAIT_TIME_60S);
        String bmoAppAlertTxt = findElementBy(bmoAppAlertCardXpath).getAttribute("innerText");
        Logger.logComment(String.format("Verifying '%s' on Alerts page", LocaleWeb.Alerts.getAlertsOnAppTxt));
        Assert.assertTrue(bmoAppAlertTxt.contains(LocaleWeb.Alerts.getAlertsOnAppTxt), String.format("'%s' Actual card doesn't contain expected Txt '%s'", bmoAppAlertTxt, LocaleWeb.Alerts.getAlertsOnAppTxt));
        WebElement learnAboutAppNotification = findElementBy(new ByChained(bmoAppAlertCardXpath, learnAboutAppNotificationsLinkXpath));
        Assert.assertTrue(learnAboutAppNotification.isDisplayed(), String.format("'%s' Link not seen", LocaleWeb.Alerts.learnAboutAppNotifications));
        learnAboutAppNotification.click();
        waitForNewBrowserWindow(5);
        verifyLinkOnNewWindow(LocaleWeb.Alerts.alertsURL);
    }

    @Override
    public void verifyQuickSetupTileAndTakeOver() throws Exception {
        waitForElementToPresentAndDisplayed(quickSetupCardXpath, AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(new ByChained(quickSetupCardXpath, setupLinkXpath), AutomationData.WAIT_TIME_5S);
        String quickSetupTxt = findElementBy(quickSetupCardXpath).getAttribute("innerText");
        Logger.logComment(String.format("Verifying '%s' on Quick Setup Alert Tile", LocaleWeb.Alerts.quickSetupTxt));
        Assert.assertTrue(quickSetupTxt.contains(LocaleWeb.Alerts.quickSetupTxt), String.format("'%s' Actual card doesn't contain expected Txt '%s'", quickSetupTxt, LocaleWeb.Alerts.quickSetupTxt));
        findElementBy(new ByChained(quickSetupCardXpath, setupLinkXpath)).click();
        waitForElementToPresentAndDisplayed(takeOverTitleXpath, AutomationData.WAIT_TIME_60S);
        String actualTitle = findElementBy(takeOverTitleXpath).getAttribute("innerText");
        Assert.assertEquals(actualTitle, LocaleWeb.Alerts.quickSetup, String.format("'%s' Takeover expected title is not as actual '%s'", LocaleWeb.Alerts.quickSetup, actualTitle));
        waitForElementToPresentAndDisplayed(iFrameXpath, AutomationData.WAIT_TIME_60S);
        common.verifyPageTitle(LocaleWeb.Alerts.quickSetupPageTitle);
        WebDriver iFrame = getDriver().switchTo().frame("AlertSPA1");
        try {
            waitForElementInFrameToLoadBy(iFrame, frameHeaderXpath, true, AutomationData.WAIT_TIME_60S);
            Logger.logComment("Verifying Error screen not seen on takeover in the frame");
            waitForElementInFrameToLoadBy(iFrame, frameErrorXpath, true, AutomationData.WAIT_TIME_5S);
            Assert.assertTrue(false, "Error Message not expected but seen on iFrame");
        } catch (Exception e) {
            Logger.logComment("Error not seen in Frame so proceeding ahead to next step validations");
            waitForElementInFrameToLoadBy(iFrame, quickSetupNextButtonXpath, true, AutomationData.WAIT_TIME_10S);
            WebElement nextButton = iFrame.findElement(quickSetupNextButtonXpath);
            Logger.logComment(String.format("Verifying Next Button '%s' is Displayed", quickSetupNextButtonXpath));
            Assert.assertTrue(nextButton.isDisplayed(), "Next Button is expected to be displayed");
            Logger.logComment(String.format("Verifying Next Button '%s' is Enabled", quickSetupNextButtonXpath));
            Assert.assertTrue(nextButton.isEnabled(), "Next Button is expected to be enabled");
        } finally {
            getDriver().switchTo().defaultContent();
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
    public void clickOnExitOnTakeOver() throws Exception {
        waitForElementToPresentAndDisplayed(exitButtonXpath, AutomationData.WAIT_TIME_60S);
        findElementBy(exitButtonXpath).click();
    }

    @Override
    public void clickOnLeaveButton() throws Exception {
        findElementBy(leaveButtonXpath).click();
    }
    @Override
    public void verifyAdvanceSettingTileAndTakeOver() throws Exception {
        waitForElementToPresentAndDisplayed(advanceSettingsCardXpath, AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(new ByChained(advanceSettingsCardXpath, customizeLinkXpath), AutomationData.WAIT_TIME_5S);
        Logger.logComment(String.format("Verifying '%s' on Quick Advance Setting Tile", LocaleWeb.Alerts.advanceSettingsTxt));
        String advanceSettingsTxt = findElementBy(advanceSettingsCardXpath).getAttribute("innerText");
        Assert.assertTrue(advanceSettingsTxt.contains(LocaleWeb.Alerts.advanceSettingsTxt), String.format("'%s' Actual card doesn't contain expected Txt '%s'", advanceSettingsTxt, LocaleWeb.Alerts.advanceSettingsTxt));
        findElementBy(new ByChained(advanceSettingsCardXpath, customizeLinkXpath)).click();
        waitForElementToPresentAndDisplayed(takeOverTitleXpath, AutomationData.WAIT_TIME_60S);
        String actualTitle = findElementBy(takeOverTitleXpath).getAttribute("innerText");
        Assert.assertEquals(actualTitle, LocaleWeb.Alerts.advanceSettings, String.format("'%s' Takeover expected title is not as actual '%s'", LocaleWeb.Alerts.advanceSettings, actualTitle));
        waitForElementToPresentAndDisplayed(iFrameXpath, AutomationData.WAIT_TIME_60S);
        common.verifyPageTitle(LocaleWeb.Alerts.advancedSettingPageTitle);
        WebDriver iFrame = getDriver().switchTo().frame("AlertSPA1");
        try {
            waitForElementInFrameToLoadBy(iFrame, frameHeaderXpath, true, AutomationData.WAIT_TIME_10S);
            Logger.logComment("Verifying Error screen not seen on takeover in the frame");
            waitForElementInFrameToLoadBy(iFrame, frameErrorXpath, true, AutomationData.WAIT_TIME_5S);
            Assert.assertTrue(false, "Error Message not expected but seen on iFrame");
        } catch (Exception e) {
            Logger.logComment("Error not seen in Frame so proceeding ahead to next step validations");
            waitForElementInFrameToLoadBy(iFrame, alertsAccountPageFormXpath, true, AutomationData.WAIT_TIME_10S);
            WebElement form = iFrame.findElement(alertsAccountPageFormXpath);
            Logger.logComment(String.format("Verifying advanced setting form '%s' is displayed", alertsAccountPageFormXpath));
            Assert.assertTrue(form.isDisplayed(), String.format("Advanced setting form '%s' is displayed", alertsAccountPageFormXpath));
        } finally {
            getDriver().switchTo().defaultContent();
        }
    }
}
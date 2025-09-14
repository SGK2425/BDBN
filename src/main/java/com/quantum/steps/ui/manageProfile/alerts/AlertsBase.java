package com.quantum.steps.ui.manageProfile.alerts;

import com.quantum.interfaces.AlertsInterface;
import com.quantum.locale.LocaleMobile;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.alert.BOS_getAlertsProfile;
import com.quantum.steps.ui.globals.freddy.Modal;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public abstract class AlertsBase extends PageObject_Base implements AlertsInterface {

    private static final By myAlertsButtonXpath = By.xpath(String.format("//*[contains(text(),'%s')]//ancestor::button", LocaleWeb.Alerts.myAlertsButtonLabel));
    private static final By alertsPageXpath = By.xpath("//app-alert-preference");
    static final By alertsPageTitleXpath = By.xpath(String.format(".//h1[contains(text(),'%s')]", LocaleWeb.Alerts.alertPreferenceTitle));
    static final By alertsPreferencesNotifyInfo = By.xpath("(//p[@id='alert-not-active-banner'])[1]");
    static final By alertsPreferencesNoPhoneEmailInfo = By.xpath("(//p[@id='alert-not-active-banner'])[2]");
    static final By alertsPreferenceCardXpath = By.xpath(String.format("//*[contains(text(),'%s')]//ancestor::fdc-card", LocaleMobile.Alerts.alertPreferenceTxt));
    private static final By alertsPreferenceAdditionalCardXpath = By.xpath(String.format("//*[contains(text(),'%s')]//ancestor::fdc-card", LocaleWeb.Alerts.alertPreferenceAdditionalTxt));
    static final By bmoAppAlertCardXpath = By.xpath(String.format("//*[contains(text(),'%s')]//ancestor::fdc-card", LocaleWeb.Alerts.getAlertsOnAppHdr));
    static final By quickSetupCardXpath = By.xpath(String.format("//*[contains(text(),'%s')]//ancestor::fdc-card", LocaleWeb.Alerts.quickSetup));
    static final By advanceSettingsCardXpath = By.xpath(String.format("//*[contains(text(),'%s')]//ancestor::fdc-card", LocaleWeb.Alerts.advanceSettings));
    private static final By profileLinkXpath = By.xpath(String.format(".//fdc-link//a//span[contains(text(),'%s')]", LocaleWeb.Alerts.profileBreadCrumbLink));
    private static final By learnAboutAppNotificationsLinkXpath = By.xpath(String.format(".//fdc-link//a//span[contains(text(),'%s')]", LocaleWeb.Alerts.learnAboutAppNotifications));
    static final By setupLinkXpath = By.xpath(String.format(".//fdc-button//button//span[contains(text(),'%s')]", LocaleWeb.Alerts.setupButtonLabel));
    static final By customizeLinkXpath = By.xpath(String.format(".//fdc-button//button//span[contains(text(),'%s')]", LocaleWeb.Alerts.customizeButtonLabel));
    private static final By iFrameXpath = By.xpath("//iframe[@id='AlertSPA1']");
    private final Takeover takeover = new Takeover(By.xpath("//app-inline-takeover"), 3);
    static final By quickSetupNextButtonXpath = By.xpath(".//*[@id='next-btn-element']");
    private static final By takeOverTitleXpath = By.xpath("//*[@id='select-rewards-card-takeover-title']");
    private static final By exitButtonXpath = By.xpath("//*[@id='select-rewards-card-takeover-bottom-link']//button");
    static final By alertsAccountPageFormXpath = By.xpath("//*[@id='page-alerts-account-page-form']");
    private static final By leaveButtonXpath = By.xpath("//fdc-overlay-banner//*[@id='edit-payee-takeover-banner-primary-button']//button");
    static final By frameHeaderXpath = By.xpath("//*[@id='header']");
    static final By frameErrorXpath = By.xpath("//*[contains(@class,'error-message')]");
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
    static final By alertsStencilXpath = By.xpath("//app-alert//fdc-stencil");
    private static final By enableDisableBannerXpath = By.xpath("//*[@id='enable-disable-email-phone-takeover-banner']/fdc-overlay/div[1]");
    private static final By enableDisableButtonXpath = By.xpath("//fdc-button[@id='enable-disable-email-phone-takeover-banner-primary-button']//button");
    private static final By enableDisableCancelButtonXpath = By.xpath("//fdc-button[@id='enable-disable-email-phone-takeover-banner-secondary-button']//button");
    private static final By alertsDeleteButton = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.Alerts.deleteContactButton));
    private static final By deleteContactModalXpath = By.xpath(String.format(".//app-delete-contact//fdc-modal"));
    private static final By deleteContactModalContent = By.xpath(String.format(".//*[@modalcontent]"));
    private static final By deleteContactOverlay = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.Alerts.deleteContactHeader));
    private static final By deleteButton = By.xpath(String.format("//Button[@class='mercury no-print primary medium']", LocaleWeb.Alerts.deleteButton));
    private static final By cancelButton = By.xpath(String.format("//Button[@class='mercury no-print tertiary medium']", LocaleWeb.Alerts.cancelLabel));
    private static final By verifyErrorMsg = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.Alerts.verifyErrorMsgDeleteContact));

    @Override
    public void clickOnMyAlertsButton() throws Exception {
        waitForElementToPresentAndDisplayed(myAlertsButtonXpath, AutomationData.WAIT_TIME_10S);
        common.scrollAndClickElement(myAlertsButtonXpath);
    }

    @Override
    public void waitForAlertsPageToLoad() throws Exception {
        waitForElementToPresentAndDisplayed(alertsPageXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(alertsPageTitleXpath, AutomationData.WAIT_TIME_60S);
        String alertTitle = findElementBy(alertsPageTitleXpath).getAttribute("innerText");
        Assert.assertEquals(alertTitle, LocaleWeb.Alerts.alertPreferenceTitle,
                String.format("'%s' Expected tile is not same as actual title '%s'", LocaleWeb.Alerts.alertPreferenceTitle, alertTitle));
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

                verifyBadgesAndStatusButton(LocaleWeb.Alerts.emailLabel, emailAlertTxt, (String) deliveryMethod.get(BOS_Base.Key.status), isPrimary);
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

                verifyBadgesAndStatusButton(LocaleWeb.Alerts.textMessageLabel, phoneAlertTxt, (String) deliveryMethod.get(BOS_Base.Key.status), (Boolean) deliveryMethod.get(BOS_Base.Key.primary));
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
    public void clickMobileNumberVerifyButton() throws Exception {
        List<Map> deliveryMethodList = BOS_getAlertsProfile.getDeliveryMethodList();
        for (Map deliveryMethod : deliveryMethodList) {
            if (deliveryMethod.get(BOS_Base.Key.type).equals("PhoneDeliveryMethod")) {
                Assert.assertFalse(deliveryMethod.get(BOS_Base.Key.status).equals("ENABLED"), String.format("'%s' of the Phone Delivery Method not as expected", deliveryMethod.get(BOS_Base.Key.status)));
                String phoneAlertTxt = String.format(LocaleWeb.Alerts.sendAlertToTxt, common.getMobileNumberFormat((String) deliveryMethod.get(BOS_Base.Key.phoneNumber)));
                By buttonStatus = By.xpath(String.format(buttonLabelXpath, phoneAlertTxt, LocaleWeb.Alerts.verifyLabel));
                findElementBy(buttonStatus).click();
                break;
            }
        }
    }

    @Override
    public void verifyMobileNumberVerificationModal() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(verifyMobileModalXpath, verifyMobileModalTitleXpath), AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(verifyMobileModalXpath, verifyMobileModalCloseButtonXpath), AutomationData.WAIT_TIME_10S);
        waitForElementToPresentAndDisplayed(new ByChained(verifyMobileModalXpath, sendVerificationButtonXpath), AutomationData.WAIT_TIME_10S);
        waitForElementToPresentAndDisplayed(new ByChained(verifyMobileModalXpath, cancelButtonXpath), AutomationData.WAIT_TIME_10S);
        Modal mobileVerifyModal = new Modal(verifyMobileModalXpath);
        String actualModalTitle = mobileVerifyModal.getModalTileOrBodyText(verifyMobileModalTitleXpath, AutomationData.WAIT_TIME_3S).trim();
        Assert.assertEquals(actualModalTitle, LocaleWeb.Alerts.verifyMobileNumberTitle,
                String.format("'%s' Expected Title not matching actual title '%s'", LocaleWeb.Alerts.verifyMobileNumberTitle, actualModalTitle));
        String actualModalContent = mobileVerifyModal.getModalTileOrBodyText(verifyMobileModalContentXpath, AutomationData.WAIT_TIME_3S).trim();
        ArrayList<String> modalTxt = new ArrayList<>();
        modalTxt.add(LocaleWeb.Alerts.verificationTxt);
        modalTxt.add(LocaleWeb.Alerts.textCostHdr);
        modalTxt.add(LocaleWeb.Alerts.textCostDetail);
        modalTxt.add(LocaleWeb.Alerts.optOutTxt);
        modalTxt.forEach(label -> {
            Logger.logComment(String.format("Verifying the text '%s' on Mobile Number Verify Modal", label));
            Assert.assertTrue(actualModalContent.contains(label),
                    String.format("'%s' expected text not seen on Mobile Number Verify Modal content '%s'", label, actualModalContent));
        });
    }

    @Override
    public void verifyMobileNumberVerificationOneMoreStepModal() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(verifyMobileModalXpath, oneMoreStepModalTitleXpath), AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(verifyMobileModalXpath, iHaveVerifiedButtonXpath), AutomationData.WAIT_TIME_10S);
        waitForElementToPresentAndDisplayed(new ByChained(verifyMobileModalXpath, sendNewMessageButtonXpath), AutomationData.WAIT_TIME_10S);
        Modal mobileVerifyModal = new Modal(verifyMobileModalXpath);
        String actualModalTitle = mobileVerifyModal.getModalTileOrBodyText(verifyMobileModalTitleXpath, AutomationData.WAIT_TIME_3S).trim();
        Assert.assertEquals(actualModalTitle, LocaleWeb.Alerts.oneMoreStepTitle,
                String.format("'%s' Expected Title not matching actual title '%s'", LocaleWeb.Alerts.oneMoreStepTitle, actualModalTitle));
        String actualModalContent = mobileVerifyModal.getModalTileOrBodyText(verifyMobileModalContentXpath, AutomationData.WAIT_TIME_3S).trim();
        ArrayList<String> modalTxt = new ArrayList<>();
        modalTxt.add(LocaleWeb.Alerts.confirmMobileNumberTxt);
        modalTxt.add(LocaleWeb.Alerts.requestNewTxt);
        modalTxt.forEach(label -> {
            Logger.logComment(String.format("Verifying the text '%s' on Mobile Number Verify Modal", label));
            Assert.assertTrue(actualModalContent.contains(label),
                    String.format("'%s' expected text not seen on Mobile Number Verify Modal content '%s'", label, actualModalContent));
        });
    }

    @Override
    public void clickSendVerificationButton() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(verifyMobileModalXpath, sendVerificationButtonXpath), AutomationData.WAIT_TIME_5S);
        common.scrollAndClickElement(new ByChained(verifyMobileModalXpath, sendVerificationButtonXpath));
    }

    @Override
    public void clickIHaveVerifiedButton() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(verifyMobileModalXpath, iHaveVerifiedButtonXpath), AutomationData.WAIT_TIME_5S);
        common.scrollAndClickElement(new ByChained(verifyMobileModalXpath, iHaveVerifiedButtonXpath));
    }

    @Override
    public void enableDisableEmailAlerts() throws Exception {
        waitForElementToPresentAndDisplayed(alertsPreferenceCardXpath, AutomationData.WAIT_TIME_60S);
        List<Map> deliveryMethodList = BOS_getAlertsProfile.getDeliveryMethodList();
        for (Map deliveryMethod : deliveryMethodList) {
            if (deliveryMethod.get(BOS_Base.Key.type).equals("EmailDeliveryMethod")) {
                String apiStatus = (String) deliveryMethod.get(BOS_Base.Key.status);
                String emailAlertTxt = String.format(LocaleWeb.Alerts.emailAlertsToTxt, deliveryMethod.get(BOS_Base.Key.email));
                verifyBadgesAndStatusButton(LocaleWeb.Alerts.emailLabel, emailAlertTxt, apiStatus, (Boolean) deliveryMethod.get(BOS_Base.Key.primary));
                Logger.logComment("Verifying and Clicking on Email Alerts Button");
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

    @Override
    public void verifyAndClickOnEmailStatusButton(String alertTxt, String apiAlertStatus) throws Exception {
        Logger.logComment(String.format("Verifying checked status for '%s'", alertTxt));
        By buttonStatus;
        switch (apiAlertStatus) {
            case "ENABLED":
                Logger.logComment(String.format("Verifying '%s' Button Label for '%s'", LocaleWeb.Alerts.disableLabel, alertTxt));
                buttonStatus = By.xpath(String.format(buttonLabelXpath, alertTxt, LocaleWeb.Alerts.disableLabel));
                break;
            case "DISABLED":
                Logger.logComment(String.format("Verifying '%s' Button Label for '%s'", LocaleWeb.Alerts.enableLabel, alertTxt));
                buttonStatus = By.xpath(String.format(buttonLabelXpath, alertTxt, LocaleWeb.Alerts.enableLabel));
                break;
            default:
                Logger.logComment(String.format("Verifying '%s' Button Label for '%s'", LocaleWeb.Alerts.verifyLabel, alertTxt));
                buttonStatus = By.xpath(String.format(buttonLabelXpath, alertTxt, LocaleWeb.Alerts.verifyLabel));
        }
        findElementBy(buttonStatus).click();
    }

    @Override
    public void verifyEnableDisableBanner(String apiAlertStatus) throws Exception {
        waitForElementToPresentAndDisplayed(enableDisableBannerXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(enableDisableButtonXpath, AutomationData.WAIT_TIME_10S);
        waitForElementToPresentAndDisplayed(enableDisableCancelButtonXpath, AutomationData.WAIT_TIME_10S);
        String actualBannerText = findElementBy(enableDisableBannerXpath).getAttribute("innerText");
        Assert.assertTrue(actualBannerText.contains(LocaleWeb.Alerts.enableDisableAlertsTitle));
        if (apiAlertStatus.equalsIgnoreCase("ENABLED")) {
            Assert.assertTrue(actualBannerText.contains(LocaleWeb.Alerts.disableAlertsTxt));
        } else {
            Assert.assertTrue(actualBannerText.contains(LocaleWeb.Alerts.enableAlertsTxt));
        }
    }

    @Override
    public void clickEnabledDisabledButtonOnBanner(String apiAlertStatus) throws Exception {
        Logger.logComment(String.format("Verifying '%s' button on Banner", apiAlertStatus));
        WebElement enableDisableButton = findElementBy(enableDisableButtonXpath);
        String buttonStatus = enableDisableButton.getAttribute("innerText");
        if (apiAlertStatus.equalsIgnoreCase("ENABLED")) {
            Assert.assertEquals(buttonStatus.trim().toLowerCase(), LocaleWeb.Alerts.disableLabel.toLowerCase());
        } else {
            Assert.assertEquals(buttonStatus.trim().toLowerCase(), LocaleWeb.Alerts.enableLabel.toLowerCase());
        }
        enableDisableButton.click();
    }

    @Override
    public void verifyAdditionalContactDelete() throws Exception {
        waitForElementToPresentAndDisplayed(alertsDeleteButton, AutomationData.WAIT_TIME_10S);
        findElementBy(alertsDeleteButton).click();
        waitForElementToLoadBy(deleteContactOverlay, AutomationData.WAIT_TIME_30S);
        Modal deleteContactModal = new Modal(deleteContactModalXpath);
        String actualDeleteModalContent = deleteContactModal.getModalTileOrBodyText(deleteContactModalContent, AutomationData.WAIT_TIME_3S);
        ArrayList<String> modalText = new ArrayList<>();
        modalText.add(LocaleWeb.Alerts.boldText);
        modalText.add(LocaleWeb.Alerts.deleteContactAdditionalText);
        modalText.add(LocaleWeb.Alerts.legendRadioSelectionText);
        modalText.forEach(txt -> {
            Logger.logComment(String.format("Verifying the text '%s' on Delete Contact Modal", txt));
            Assert.assertTrue(actualDeleteModalContent.contains(txt),
                    String.format("'%s' expected text not seen on Delete Contact Modal content '%s'", txt, actualDeleteModalContent));
        });
        waitForElementToLoadBy(deleteButton, AutomationData.WAIT_TIME_10S);
        findElementBy(deleteButton).click();
        waitForElementToPresentAndDisplayed(verifyErrorMsg, AutomationData.WAIT_TIME_10S);
        String alertTitle = findElementBy(verifyErrorMsg).getAttribute("innerText");
        Assert.assertEquals(alertTitle, LocaleWeb.Alerts.verifyErrorMsgDeleteContact,
                String.format("'%s' Expected inline Error Msg not matching actual msg '%s'", LocaleWeb.Alerts.verifyErrorMsgDeleteContact, alertTitle));
        findElementBy(cancelButton).click();
        waitForElementToPresentAndDisplayed(alertsDeleteButton, AutomationData.WAIT_TIME_10S);
    }

  @Override
  public void  verifyPhoneEmailNotInAlertProfile() throws Exception {
      waitForElementToPresentAndDisplayed(alertsPageXpath, AutomationData.WAIT_TIME_60S);
      waitForElementToPresentAndDisplayed(alertsPageTitleXpath, AutomationData.WAIT_TIME_60S);
      String notifySubscribeMsg = findElementBy(alertsPreferencesNotifyInfo).getAttribute("innerText");
      Assert.assertEquals(notifySubscribeMsg, LocaleWeb.Alerts.verifyEnableNotificationMsg,
              String.format("'%s' Expected tile is not same as actual title '%s'", LocaleWeb.Alerts.verifyEnableNotificationMsg, notifySubscribeMsg));
      String noContactInfoMsg = findElementBy(alertsPreferencesNoPhoneEmailInfo).getAttribute("innerText");
      Logger.logStep( "alertTitle" +noContactInfoMsg);
      Assert.assertEquals(noContactInfoMsg, LocaleWeb.Alerts.verifyNoPrimaryContactMsg,
              String.format("'%s' Expected tile is not same as actual title '%s'", LocaleWeb.Alerts.verifyNoPrimaryContactMsg, noContactInfoMsg));
  }

    /**
     * Private method to check the Button and FDC Badge Labels based on apiAlertStatus  *
     *
     * @param alertTitle     - Title of the Preference
     * @param alertTxt       - Switch Alert Label
     * @param apiAlertStatus - API Status of the Alert
     */
    private void verifyBadgesAndStatusButton(String alertTitle, String alertTxt, String apiAlertStatus, Boolean isPrimary) throws Exception {
        Logger.logComment(String.format("Verifying '%s' status for '%s'", apiAlertStatus, alertTxt));
        By buttonStatus = null, badgeBy = null;
        switch (apiAlertStatus) {
            case "ENABLED":
                Logger.logComment(String.format("Verifying '%s' Button Label for '%s'", LocaleWeb.Alerts.disableLabel, alertTxt));
                buttonStatus = By.xpath(String.format(buttonLabelXpath, alertTxt, LocaleWeb.Alerts.disableLabel));
                Logger.logComment(String.format("Verifying '%s' FDC Badge Label for '%s'", LocaleWeb.Alerts.enabledLabel, alertTxt));
                badgeBy = By.xpath(String.format(fdcBadgeXpath, alertTitle, LocaleWeb.Alerts.enabledLabel));
                break;
            case "VERIFYING", "UNVERIFIED":
                Logger.logComment(String.format("Verifying '%s' Button Label for '%s'", LocaleWeb.Alerts.verifyLabel, alertTxt));
                buttonStatus = By.xpath(String.format(buttonLabelXpath, alertTxt, LocaleWeb.Alerts.verifyLabel));
                Logger.logComment(String.format("Verifying '%s' FDC Badge Label for '%s'", LocaleWeb.Alerts.unverifiedLabel, alertTxt));
                badgeBy = By.xpath(String.format(fdcBadgeXpath, alertTitle, LocaleWeb.Alerts.unverifiedLabel));
                break;
            case "DISABLED":
                Logger.logComment(String.format("Verifying '%s' Button Label for '%s'", LocaleWeb.Alerts.enableLabel, alertTxt));
                buttonStatus = By.xpath(String.format(buttonLabelXpath, alertTxt, LocaleWeb.Alerts.enableLabel));
                Logger.logComment(String.format("Verifying '%s' FDC Badge Label for '%s'", LocaleWeb.Alerts.disabledLabel, alertTxt));
                badgeBy = By.xpath(String.format(fdcBadgeXpath, alertTitle, LocaleWeb.Alerts.disabledLabel));
                break;
            default:
                Logger.logComment(String.format("Status not defined '%s'", apiAlertStatus));
        }
        waitForElementToPresentAndDisplayed(badgeBy, AutomationData.WAIT_TIME_60S);

        if (isPrimary)
            waitForElementToPresentAndDisplayed(buttonStatus, AutomationData.WAIT_TIME_60S);
    }

}
package com.quantum.steps.ui.login.tempPassword;

import com.quantum.interfaces.TempPasswordInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import org.junit.Assert;
import org.openqa.selenium.By;

public abstract class TempPasswordBase extends PageObject_Base implements TempPasswordInterface {
    private static String passwordField = String.format("//input[starts-with(@id,'change-password-input')]");
    private static String updateButton = String.format("//span[contains(text(),\"%s\")]/ancestor::button", LocaleWeb.TemporaryPassword.updatePasswordBtn);
    private static String maskButton = "span.icon.medium";
    private static String pageHeader = String.format("//h1[contains(text(),'%s')]", LocaleWeb.TemporaryPassword.pageHeaderTitle);
    private static String blankPassError = String.format("//span[contains(text(),\"%s\")]", LocaleWeb.TemporaryPassword.blankPasswordErrorMsg);
    private static String specialCharError = String.format("//span[contains(text(),\"%s\")]", LocaleWeb.TemporaryPassword.invalidCharErrorMsg);
    private static String alertMsg = "fdc-notification-banner#lp-banner-err div.fdc-subtitle2";

    private static String errorMsg = "fdc-notification-banner#lp-banner-err p.fdc-subtitle2";
    private static String confirmationPageTxt = String.format("//p[contains(text(),\"%s\")]", LocaleWeb.TemporaryPassword.confirmationPage);
    private static String continueToOnlineBankingBtn = String.format("//*[contains(text(),\"%s\")]/ancestor::button", LocaleWeb.TemporaryPassword.continueButton);
    private static By maxAttemptsAlertMsg = By.xpath("//fdc-notification-banner[contains(@id,'lp-banner-danger')]//div[contains(@class,'bmo-container')]");
    public static ThreadLocal<String> currentPassword = new ThreadLocal<>();

    @Override
    public void enterNewPassword(String newPassword) throws Exception {
        currentPassword.remove();
        findElementBy(By.xpath(passwordField)).clear();
        findElementBy(By.xpath(passwordField)).sendKeys(newPassword);
        currentPassword.set(findElementBy(By.xpath(passwordField)).getAttribute("value"));
        Logger.logComment("Current Password : " + currentPassword.get());
    }

    @Override
    public void verifyPageHeader() throws Exception {
        waitForElementToLoadBy(By.xpath(pageHeader), AutomationData.WAIT_TIME_90S);
//        common.verifyPageTitle(LocaleWeb.TemporaryPassword.pageTitle);
        Assert.assertEquals(findElementBy(By.xpath(pageHeader)).getText(), LocaleWeb.TemporaryPassword.pageHeaderTitle);
    }

    @Override
    public void unMaskPassword() throws Exception {
        if (findElementBy(By.xpath(passwordField)).getAttribute("type").equals("password"))
            findElementBy(By.cssSelector(maskButton)).click();
        else
            Logger.logComment("Password is unmasked already");
    }

    @Override
    public void verifyPasswordIsUnMasked() throws Exception {
        Assert.assertTrue("Password is masked", findElementBy(By.xpath(passwordField)).getAttribute("type").equals("text"));
    }

    @Override
    public void maskPassword() throws Exception {
        if (findElementBy(By.xpath(passwordField)).getAttribute("type").equals("text"))
            findElementBy(By.cssSelector(maskButton)).click();
        else
            Logger.logComment("Password is masked already");
    }

    @Override
    public void verifyPasswordIsMasked() throws Exception {
        Assert.assertTrue("Password is masked", findElementBy(By.xpath(passwordField)).getAttribute("type").equals("password"));
    }

    @Override
    public void clickUpdatePassword() throws Exception {
        findElementAndClickByXpath(updateButton);
    }

    @Override
    public void verifyErrorMessageBlankPassword() throws Exception {
        waitForElementToLoadBy(By.xpath(blankPassError), AutomationData.WAIT_TIME_5S);
        Assert.assertTrue("Inline error for blank password is not displayed",
                findElementBy(By.xpath(blankPassError)).isDisplayed());
    }

    @Override
    public void verifyErrorMessageBackEndValidationCheck() throws Exception {
        waitForElementToLoadBy(By.cssSelector(alertMsg), AutomationData.WAIT_TIME_20S);
        Assert.assertEquals(findElementBy(By.cssSelector(alertMsg)).getText(), LocaleWeb.TemporaryPassword.backendErrorMsg);
        Assert.assertEquals(findElementBy(By.cssSelector(errorMsg)).getText(), LocaleWeb.TemporaryPassword.backendErrorMsgContent);
    }

    @Override
    public void verifyErrorMessageInvalidChar() throws Exception {
        waitForElementToLoadBy(By.xpath(specialCharError), AutomationData.WAIT_TIME_5S);
        Assert.assertEquals(findElementBy(By.xpath(specialCharError)).getText(), LocaleWeb.TemporaryPassword.invalidCharErrorMsg);
    }

    @Override
    public void verifyErrorMessageBlacklisted() throws Exception {
        waitForElementToLoadBy(By.cssSelector(alertMsg), AutomationData.WAIT_TIME_20S);
        Assert.assertEquals(findElementBy(By.cssSelector(alertMsg)).getText(), LocaleWeb.TemporaryPassword.blackListErrorMsg);
    }

    @Override
    public void verifyConfirmationPage() throws Exception {
        waitForElementToLoadBy(By.xpath(confirmationPageTxt), AutomationData.WAIT_TIME_20S);
        Assert.assertEquals(findElementBy(By.xpath(confirmationPageTxt)).getText(), LocaleWeb.TemporaryPassword.confirmationPage);
    }

    @Override
    public void verifyErrorMessageReUsePassword() throws Exception {
        waitForElementToLoadBy(By.cssSelector(alertMsg), AutomationData.WAIT_TIME_20S);
        Assert.assertEquals(findElementBy(By.cssSelector(alertMsg)).getText(), LocaleWeb.TemporaryPassword.reusePasswordErrorMsg);
    }

    @Override
    public void clickContinueToOnlineBanking() throws Exception {
        findElementAndClickByXpath(continueToOnlineBankingBtn);
        biometrics.clickMaybeLater();
    }

    @Override
    public String getCurrentPassword() {
        return currentPassword.get();
    }

    @Override
    public void verifyPasswordLength(int length) throws Exception {
        Assert.assertEquals(findElementBy(By.xpath(passwordField)).getAttribute("value").length(), length);
    }

    @Override
    public void verifyErrorMessageMaxAttempts() throws Exception {
        waitForElementToLoadBy(maxAttemptsAlertMsg, AutomationData.WAIT_TIME_20S);
        Logger.logComment("Alert Message received " + findElementBy(maxAttemptsAlertMsg).getText());
        Assert.assertTrue("Max Attempts error Header doesn't match", findElementBy(maxAttemptsAlertMsg).getText().contains(LocaleWeb.TemporaryPassword.maxAttemptsErrorMsg));
        Assert.assertTrue("Max Attempts error Content doesn't match", findElementBy(maxAttemptsAlertMsg).getText().contains(LocaleWeb.TemporaryPassword.maxAttemptErrorContent));
    }
}

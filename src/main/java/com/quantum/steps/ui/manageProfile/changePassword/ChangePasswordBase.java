package com.quantum.steps.ui.manageProfile.changePassword;

import com.quantum.interfaces.ChangePasswordInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.utils.TwilioClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public abstract class ChangePasswordBase extends PageObject_Base implements ChangePasswordInterface {
    public static ThreadLocal<String> currentPassword = new ThreadLocal();
    private static By changePassModalTitle = By.xpath("//h1[contains(@id,'takeover-title')]");
    private static By changePasswordPage = By.id("change-password-takeover");
    private static By inputCurrentPassword = By.xpath(".//input[contains(@id,'currentPassword-input')]");
    private static By inputNewPassword = By.xpath(".//input[contains(@id,'newPassword-input')]");
    private static By changePasswordBtn = By.xpath(String.format("//span[contains(text(),'%s')]/ancestor::button", LocaleWeb.ChangePassword.changePassword));
    private static By inlineErrorCurrentPass = By.xpath("//span[contains(@id,'inline-error-currentPassword-input')]");
    private static By inlineErrorNewPass = By.xpath("//span[contains(@id,'inline-error-newPassword-input')]");

    private static By password8To32By = By.xpath(String.format("//div[@id='change-password-criteria']//p[contains(text(),'%s')]", LocaleWeb.ChangePassword.password8To32Txt));
    private static By password1UpperCaseBy = By.xpath(String.format("//div[@id='change-password-criteria']//p[contains(text(),'%s')]", LocaleWeb.ChangePassword.password1UpperCaseTxt));
    private static By password1LowerCaseBy = By.xpath(String.format("//div[@id='change-password-criteria']//p[contains(text(),'%s')]", LocaleWeb.ChangePassword.password1LowerCaseTxt));
    private static By password1NumberBy = By.xpath(String.format("//div[@id='change-password-criteria']//p[contains(text(),'%s')]", LocaleWeb.ChangePassword.password1NumberTxt));
    private static By password1SpecialBy = By.xpath(String.format("//div[@id='change-password-criteria']//p[contains(text(),'%s')]", LocaleWeb.ChangePassword.password1SpecialTxt));

    private static By password8To32ByParent = By.xpath(String.format("//div[@id='change-password-criteria']//p[contains(text(),'%s')]/parent::node()", LocaleWeb.ChangePassword.password8To32Txt));
    private static By password1UpperCaseByParent = By.xpath(String.format("//div[@id='change-password-criteria']//p[contains(text(),'%s')]/parent::node()", LocaleWeb.ChangePassword.password1UpperCaseTxt));
    private static By password1LowerCaseByParent = By.xpath(String.format("//div[@id='change-password-criteria']//p[contains(text(),'%s')]/parent::node()", LocaleWeb.ChangePassword.password1LowerCaseTxt));
    private static By password1NumberByParent = By.xpath(String.format("//div[@id='change-password-criteria']//p[contains(text(),'%s')]/parent::node()", LocaleWeb.ChangePassword.password1NumberTxt));
    private static By password1SpecialByParent = By.xpath(String.format("//div[@id='change-password-criteria']//p[contains(text(),'%s')]/parent::div/parent::div", LocaleWeb.ChangePassword.password1SpecialTxt));
    private static By maskedPassword = By.xpath("//*[@id='newPassword']/div[1]/div/input");
    private static By unMaskedPassword = By.xpath("//*[@id='newPassword']/div[1]/div/span/span");
    private static By bannerWindowError = By.xpath("//fdc-notification-banner[@id='change-password-error-notification']");
    private static By bannerTenTimesWindowError = By.xpath("//*[@id='lp-banner-danger']");
    private static By bannerWindowContent = By.id("change-password-error-notification");
    private static By buttonCloseBanner = By.xpath(String.format(".//button[contains(text(),%s)]", LocaleWeb.ChangePassword.bannerCloseBtn));
    private static By bannerWindowIconError = By.xpath(".//div//span[contains(@class,'error-red')]");
    private static By windowErrorPage3TimesWrongPassword = By.xpath("//fdc-in-page-error//div[contains(@class,'content-container')]");
    private static By cancelBtn = By.xpath("//div[@class='takeover-buttons-end']//button[contains(@class,'tertiary')]");

    private static By changePasswordLastStepBodyMessage = By.xpath(String.format("//p[contains(text(),'%s')]", LocaleWeb.ChangePassword.passwordChangeBodyText));
    private static By gotItBtn = By.xpath("//span[contains(@id,'takeover-primary-button-text')]/ancestor::button");

    @Override
    public void verifyChangePasswordHeaderTitle() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(changePassModalTitle, AutomationData.WAIT_TIME_30S);
//        common.verifyPageTitle(LocaleWeb.ChangePassword.changePasswordPageTitle);
        Assert.assertTrue(findElementBy(changePassModalTitle).getText().contains(LocaleWeb.ChangePassword.changePasswordPageHeaderTitle),
                "Change password Title page is not displayed");
    }

    @Override
    public void changeNewPassword(String currentPassword, String newPassword, Boolean storePassword) throws Exception {
        findElementBy(inputCurrentPassword).clear();
        findElementBy(inputCurrentPassword).sendKeys(currentPassword);
        findElementBy(inputNewPassword).clear();
        findElementBy(inputNewPassword).sendKeys(newPassword);

        if(storePassword) {
            ChangePasswordWeb.currentPassword.set(findElementBy(inputNewPassword).getAttribute("value"));
            Logger.logComment("New Password : "+ChangePasswordWeb.currentPassword.get());
        }
    }

    @Override
    public void clickChangePasswordButton(boolean hasOTP) throws Exception {
        findElementBy(changePasswordBtn).click();
        try {
            if(otpModal.isOTPTransaction() && hasOTP == true) {
                Logger.logComment("OTP Transaction for change password");
                otpModal.verifyOTPVerificationPage();
                otpModal.clickSubmitButton();
                otpModal.verifyRequestCodePage();
                otpModal.selectAvailableOTPMedium();
                otpModal.clickSubmitButton();
                otpModal.verifyEnterCodePage();
                String otpCode = TwilioClient.getOTPSMS();
                Logger.logAction("OTP Retrieved: " + otpCode);
                otpModal.enterVerificationCode(otpCode);
                otpModal.clickSubmitButton();
            }
        } catch (Exception e) {
            Logger.logComment("No OTP Modal is present");
        }
    }

    @Override
    public void clickChangePasswordButton() throws Exception {
        findElementBy(changePasswordBtn).click();
        try {
            if(otpModal.isOTPTransaction()) {
                Logger.logComment("OTP Transaction for change password");
                otpModal.verifyOTPVerificationPage();
                otpModal.clickSubmitButton();
                otpModal.verifyRequestCodePage();
                otpModal.selectAvailableOTPMedium();
                otpModal.clickSubmitButton();
                otpModal.verifyEnterCodePage();
                String otpCode = TwilioClient.getOTPSMS();
                Logger.logAction("OTP Retrieved: " + otpCode);
                otpModal.enterVerificationCode(otpCode);
                otpModal.clickSubmitButton();
            }
        } catch (Exception e) {
            Logger.logComment("No OTP Modal is present");
        }
    }

    @Override
    public void verifyChangePasswordConfirmationPage() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(changePasswordLastStepBodyMessage, AutomationData.WAIT_TIME_30S);
//        common.verifyPageTitle(LocaleWeb.ChangePassword.passwordChangeSuccessPageTitle);
        Assert.assertTrue(findElementBy(changePasswordLastStepBodyMessage).isDisplayed(),
                "Change password Confirmation page is not displayed");
    }

    @Override
    public void clickGotItButton() throws Exception {
        findElementBy(gotItBtn).click();
    }

    @Override
    public void verifyInlineErrorsEmptyFields() throws Exception {
        Assert.assertTrue(findElementBy(inlineErrorCurrentPass).getText().contains(LocaleWeb.ChangePassword.inLineErrorEmptyCurrent));
        Assert.assertTrue(findElementBy(inlineErrorNewPass).getText().contains(LocaleWeb.ChangePassword.inLineErrorEmptyNew));
    }

    @Override
    public void verifyInlineErrorNewPasswordInvalidChar() throws Exception {
        Assert.assertTrue(findElementBy(inlineErrorNewPass).getText().contains(LocaleWeb.ChangePassword.inLineErrorInvalidNew));
    }

    @Override
    public void verifyChangePasswordCriteria() throws Exception {
        findElementBy(inputCurrentPassword).clear();
        findElementBy(inputNewPassword).clear();

        assertTrue(findElementBy(password8To32By).getAttribute("innerText").equals(LocaleWeb.ChangePassword.password8To32Txt),
                "verify 8 to 32 text is present");
        assertFalse(findElementBy(password8To32ByParent).getAttribute("class").contains("valid"),
                "verify 8 to 32 x icon is present");

        assertTrue(findElementBy(password1UpperCaseBy).getAttribute("innerText").equals(LocaleWeb.ChangePassword.password1UpperCaseTxt),
                "verify 1 Uppercase is present");
        assertFalse(findElementBy(password1UpperCaseByParent).getAttribute("class").contains("valid"),
                "verify 1 Uppercase icon is present");

        assertTrue(findElementBy(password1LowerCaseBy).getAttribute("innerText").equals(LocaleWeb.ChangePassword.password1LowerCaseTxt),
                "verify 1 lowercase text is present");
        assertFalse(findElementBy(password1LowerCaseByParent).getAttribute("class").contains("valid"),
                "verify 1 LowerCase text is present");

        assertTrue(findElementBy(password1NumberBy).getAttribute("innerText").equals(LocaleWeb.ChangePassword.password1NumberTxt),
                "verify 1 Number text is present");
        WebElement icon1Number = findElementsBy(password1NumberByParent).get(0);
        assertFalse(icon1Number.getAttribute("class").contains("valid"),
                "verify 1 Number icon is present");

        assertTrue(findElementBy(password1SpecialBy).getAttribute("innerText").equals(LocaleWeb.ChangePassword.password1SpecialTxt),
                "verify 1 Special text is present");
        assertFalse(findElementBy(password1NumberByParent).getAttribute("class").contains("valid"),
                "verify 1 Special character icon  present");

        enterNewPasswordAndVerifyCriteriaMet();
    }

    @Override
    public void unMaskPasswordFiveSeconds() throws Exception {
        findElementBy(inputNewPassword).sendKeys(AutomationData.PASSWORD);
        waitForElementToPresentAndDisplayed(maskedPassword, AutomationData.WAIT_TIME_5S);
        findElementBy(maskedPassword).click();
        Assert.assertTrue(findElementBy(unMaskedPassword).isDisplayed(), "Password is still masked");
        findElementBy(inputNewPassword).clear();
    }

    @Override
    public void verifyErrorMessagePreviouslyUsedPassword() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(bannerWindowContent, AutomationData.WAIT_TIME_20S);
        String bannerContent = findElementBy(bannerWindowContent).getText();
        assertTrue(bannerContent.contains(LocaleWeb.ChangePassword.bannerReusedPasswordTitleError), "Check if content banner contains title");
        assertTrue(bannerContent.contains(LocaleWeb.ChangePassword.bannerReusePasswordMessageError), "Check if content banner contains body");
    }

    @Override
    public void verifyErrorMessageWrongCurrentPassword() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(bannerWindowContent, AutomationData.WAIT_TIME_20S);
        String bannerContent = findElementBy(bannerWindowContent).getText();
        assertTrue(bannerContent.contains(LocaleWeb.ChangePassword.bannerWrongCurrentPasswordTitleError), "Check if content banner contains title");
        assertTrue(bannerContent.contains(LocaleWeb.ChangePassword.bannerWrongCurrentPasswordMessageError), "Check if content banner contains body");
    }

    @Override
    public void verifyErrorMessageBlacklistedPassword() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(bannerWindowContent, AutomationData.WAIT_TIME_20S);
        String bannerContent = findElementBy(bannerWindowContent).getText();
        assertTrue(bannerContent.contains(LocaleWeb.ManageProfile.bannerBlackListPasswordTitleError), "Check if content banner contains title");
        assertTrue(bannerContent.contains(LocaleWeb.ManageProfile.bannerBlackListPasswordMessageError), "Check if content banner contains body");
    }

    @Override
    public void clickCancelButton() throws Exception {
        scrollToElement(findElementBy(cancelBtn));
        findElementBy(cancelBtn).click();
    }

    @Override
    public void verifyFullPageErrorLockedOutCurrentPassword() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(windowErrorPage3TimesWrongPassword, AutomationData.WAIT_TIME_10S);
        String errorPageText = findElementBy(windowErrorPage3TimesWrongPassword).getAttribute("innerText").replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", "");
        String expected = LocaleWeb.ChangePassword.errorPageTimesWrongCurrentPassword.replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", "");
        assertTrue(errorPageText.contains(expected), " check if Lock password Error page is displayed");
    }

    @Override
    public void verifyErrorBannerMaxIncorrectPasswordAttempts() throws Exception {
        String bannerWindowTenErrorContent = findElementByID("lp-banner-danger").getText().trim();
        assertTrue(bannerWindowTenErrorContent.contains(LocaleWeb.ChangePassword.bannerTenTimesErrorTitle), "Check if content banner contains title");
        assertTrue(bannerWindowTenErrorContent.contains(LocaleWeb.ChangePassword.bannerTenTimesErrorBody), "Check if content banner contains body");
        Boolean isError = findElementByXpath("//*[@id='lp-banner-danger']//span[contains(@class,'icon')]").getAttribute("class").contains("error-red");
        assertTrue(isError, "Check if banner is an error banner");
    }

    private void enterNewPasswordAndVerifyCriteriaMet() throws Exception {
        WebElement newPassword = findElementBy(inputNewPassword);
        newPassword.sendKeys("P");
        assertTrue(findElementBy(password1UpperCaseByParent).getAttribute("innerText").contains(LocaleWeb.ChangePassword.password1UpperCaseTxt),
                "verify 1 Uppercase checked is present");
        newPassword.clear();

        newPassword.sendKeys("Pa");
        assertTrue(findElementBy(password1LowerCaseByParent).getAttribute("innerText").contains(LocaleWeb.ChangePassword.password1LowerCaseTxt),
                "verify 1 LowerCase checked is present");
        assertTrue(findElementBy(password1UpperCaseByParent).getAttribute("innerText").contains(LocaleWeb.ChangePassword.password1UpperCaseTxt),
                "verify 1 Uppercase checked is present");
        newPassword.clear();

        newPassword.sendKeys("Pa1");
        assertTrue(findElementBy(password1NumberByParent).getAttribute("innerText").contains(LocaleWeb.ChangePassword.password1NumberTxt),
                "verify 1 Number checked is present");
        assertTrue(findElementBy(password1LowerCaseByParent).getAttribute("innerText").contains(LocaleWeb.ChangePassword.password1LowerCaseTxt),
                "verify 1 LowerCase checked is present");
        assertTrue(findElementBy(password1UpperCaseByParent).getAttribute("innerText").contains(LocaleWeb.ChangePassword.password1UpperCaseTxt),
                "verify 1 Uppercase checked is present");
        newPassword.clear();

        newPassword.sendKeys("Password1!");
        assertTrue(findElementBy(password8To32ByParent).getAttribute("innerText").contains(LocaleWeb.ChangePassword.password8To32Txt),
                "verify 8 to 32 checked icon is present");
        assertTrue(findElementBy(password1SpecialByParent).getAttribute("innerText").contains(LocaleWeb.ChangePassword.password1SpecialTxt),
                "verify 1 Special character checked is present");
        assertTrue(findElementBy(password1NumberByParent).getAttribute("innerText").contains(LocaleWeb.ChangePassword.password1NumberTxt),
                "verify 1 Number checked is present");
        assertTrue(findElementBy(password1LowerCaseByParent).getAttribute("innerText").contains(LocaleWeb.ChangePassword.password1LowerCaseTxt),
                "verify 1 LowerCase checked is present");
        assertTrue(findElementBy(password1UpperCaseByParent).getAttribute("innerText").contains(LocaleWeb.ChangePassword.password1UpperCaseTxt),
                "verify 1 Uppercase checked is present");
        newPassword.clear();
    }
}
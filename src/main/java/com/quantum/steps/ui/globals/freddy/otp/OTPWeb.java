package com.quantum.steps.ui.globals.freddy.otp;

import com.quantum.interfaces.OTPInterface;
import com.quantum.listeners.CustomITestListener;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.utils.TwilioClient;
import org.openqa.selenium.By;
import org.testng.Assert;

import static java.lang.Thread.sleep;

public class OTPWeb extends PageObject_Base implements OTPInterface {
    private static By otpModalLogin = By.cssSelector("app-otp-modal");
    private static By otpModalInline = By.cssSelector("app-otp-inline");
    private static By otpHeader = By.cssSelector("otp-content div.content h1");
    private static By otpLockoutContent = By.xpath("//otp-error-lock/descendant::div[@class='content']");
    private static By otpVerifyCodeHeader = By.xpath(String.format("//h1[contains(text(),'%s')]", LocaleWeb.OTPPage.otpEnterCodeHeader));
    private static By otpRequestCodeHeader = By.xpath(String.format("//h1[contains(text(),'%s')]", LocaleWeb.OTPPage.otpRequestCodeHeader));
    private static By otpContentDescription = By.cssSelector("div.content");
    private static By otpSubmitButton = By.xpath("//otp-button//button");
    private static By otpVerificationCodeInput = By.id("otp-input");
    private static By otpMasked = By.xpath("//span[contains(text(),'•  •  •') and @class='no-wrap']");
    private static By otpSendNewCode = By.xpath(String.format("//a[contains(text(),'%s')]", LocaleWeb.OTPPage.otpSendCodeLink));
    private static By otpInvalidCodeErrorMsg = By.cssSelector("div.baseline-error");
    private static By otpMessageNewCode = By.xpath("//p[@role='alert']");
    private static By otpSMSLabel = By.xpath(String.format("//label[text()='%s']/preceding::input[1]",LocaleWeb.OTPPage.otpMethodSMSLabel));
    private static By otpEmailLabel = By.xpath(String.format("//label[text()='%s']/preceding::input[1]",LocaleWeb.OTPPage.otpMethodEmailLabel));
    private static By otpPhoneLabel = By.xpath(String.format("//label[text()='%s']/preceding::input[1]",LocaleWeb.OTPPage.otpMethodPhoneLabel));
    private static By otpBackButton = By.xpath(String.format("//a[contains(text(), '%s')]",LocaleWeb.OTPPage.otpChooseDifferentWayText));
    private static By otpButtonLabelTxt = By.xpath("//button[@class='otp-button']//span[@class='text']");
    private static By otpConfirmBtnDisable = By.xpath("//otp-button[@ng-reflect-is-disabled='true']");
    private static By otpExitBtn = By.xpath("//img[@alt='Exit']/parent::button");
    public static ThreadLocal<Boolean> otpDisplay = new ThreadLocal<Boolean>();

    @Override
    public void verifyOTPVerificationPage() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(otpHeader, AutomationData.WAIT_TIME_10S);
        Assert.assertTrue(findElementBy(otpHeader).getText().contains(LocaleWeb.OTPPage.otpVerifyHeader),
                "OTP Header is not displayed");
    }

    @Override
    public void verifyOTPVerificationPageContent() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(otpContentDescription, AutomationData.WAIT_TIME_10S);
        Assert.assertTrue(findElementBy(otpContentDescription).getText().contains(LocaleWeb.OTPPage.otpVerificationContent),
                "OTP Verification page content is not displayed");
    }

    @Override
    public void clickSubmitButton() throws Exception {
        waitForElementToPresentAndDisplayed(otpSubmitButton, AutomationData.WAIT_TIME_60S);
        findElementBy(otpSubmitButton).click();
    }

    @Override
    public void verifyRequestCodePage() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(otpRequestCodeHeader, AutomationData.WAIT_TIME_10S);
        Assert.assertTrue(findElementBy(otpRequestCodeHeader).getText().contains(LocaleWeb.OTPPage.otpRequestCodeHeader),
                "OTP Request page is not displayed");
    }

    @Override
    public void selectSMSTextRadio() throws Exception {
        Logger.logComment("Select SMS Text Radio button");
        findElementBy(otpSMSLabel).click();
    }

    @Override
    public void selectEmailRadio() throws Exception {
        Logger.logComment("Select Email Radio button");
        findElementBy(otpEmailLabel).click();
    }

    @Override
    public void selectPhoneRadio() throws Exception {
        Logger.logComment("Select Email Radio button");
        findElementBy(otpPhoneLabel).click();
    }

    @Override
    public void verifyEnterCodePage() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(otpVerifyCodeHeader, AutomationData.WAIT_TIME_60S);
        Assert.assertTrue(findElementBy(otpVerifyCodeHeader).getText().contains(LocaleWeb.OTPPage.otpEnterCodeHeader),
                "OTP Enter code page is not displayed");
    }

    @Override
    public void enterVerificationCode(String code) throws Exception {
        waitForAnElementPresenceToBeLocatedBy(otpVerificationCodeInput, AutomationData.WAIT_TIME_10S);
        findElementBy(otpVerificationCodeInput).sendKeys(code);
    }

    @Override
    public void verifyMaxLengthVerificationCodeInput() throws Exception {
        int length = findElementBy(otpVerificationCodeInput).getAttribute("value").length();
        Assert.assertEquals(length, 10);
    }

    @Override
    public void clickBackButton() throws Exception {
        findElementBy(otpBackButton).click();
    }

    @Override
    public void verifyOTPMethodsAreMasked() throws Exception {
        int noOfMasked = findElementsBy(otpMasked).size();
        Logger.logComment("Masked fields found -> "+noOfMasked);
        Assert.assertTrue(noOfMasked >= 1, "Fields are not masked");
    }

    @Override
    public void verifyButtonTextRequestCode() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(otpButtonLabelTxt, AutomationData.WAIT_TIME_10S);
        Assert.assertTrue(findElementBy(otpButtonLabelTxt).getText().contains(LocaleWeb.OTPPage.otpRequestButtonTxt),
                "OTP Request Button Text Request Code is not displayed");
    }

    @Override
    public void verifyButtonTextOTPVerification() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(otpButtonLabelTxt, AutomationData.WAIT_TIME_10S);
        Assert.assertTrue(findElementBy(otpButtonLabelTxt).getText().contains(LocaleWeb.OTPPage.otpVerificationButtonTxt),
                "OTP Request Button Text OTP Verification is not displayed");
    }

    @Override
    public void verifySMSTextIsSelectedAndMasked() throws Exception {
        int noOfMasked = findElementsBy(By.xpath(String.format("//p[contains(text(),'%s•  •  •')]", LocaleWeb.OTPPage.otpMethodSMSLabel))).size();
        Assert.assertTrue(noOfMasked == 1, "SMS Text is not masked");
    }

    @Override
    public void verifyEmailIsSelectedAndMasked() throws Exception {
        int noOfMasked = findElementsBy(By.xpath(String.format("//p[contains(text(),'%s•  •  •')]", LocaleWeb.OTPPage.otpMethodEmailLabel))).size();
        Assert.assertTrue(noOfMasked == 1, "Email is not masked");
    }

    @Override
    public void verifyPhoneIsSelectedAndMasked() throws Exception {
        int noOfMasked = findElementsBy(By.xpath(String.format("//p[contains(text(),'%s•  •  •')]", LocaleWeb.OTPPage.otpMethodPhoneLabel))).size();
        Assert.assertTrue(noOfMasked == 1, "Phone is not masked");
    }

    @Override
    public void verifyConfirmButtonIsDisabled() throws Exception {
        Assert.assertTrue(findElementBy(otpConfirmBtnDisable).isDisplayed(), "Confirm button is not disabled");
    }

    @Override
    public void clickSendANewCode() throws Exception {
        findElementBy(otpSendNewCode).click();
    }

    @Override
    public void closeOTPModal() throws Exception {
        findElementBy(otpExitBtn).click();
    }

    @Override
    public void verifyInvalidOTPCodeMessage() throws Exception {
        waitForElementToLoadBy(otpInvalidCodeErrorMsg, 10);
        String errorMsg = findElementBy(otpInvalidCodeErrorMsg).getText();
        Logger.logComment("Error Message received -> "+errorMsg);
        Assert.assertEquals(errorMsg, LocaleWeb.OTPPage.invalidOTPError);
    }

    @Override
    public void verifyOTPFieldIsBlank() throws Exception {
        String otpInput = findElementBy(otpVerificationCodeInput).getAttribute("value");
        Assert.assertEquals(otpInput, "");
    }

    @Override
    public void verifyMessageSendNewCode() throws Exception {
        String text = findElementBy(otpMessageNewCode).getText().trim();
        Assert.assertEquals(text, LocaleWeb.OTPPage.otpSendCodeMessage);
    }

    // if clickBindDeviceContinue parameter is not provided, will call clickBindDeviceContinue
    // if clickBindDeviceContinue parameter is provided, and it will skip the call and save some waiting time
    // so the method can be used in other places like add payee and wait for snack bar to show up
    @Override
    public void authenticateWithOTP(boolean... clickBindDeviceContinue) throws Exception {
        Logger.logComment("Checking for OTP Modal");
        Boolean isOTPModalAvailable = false;
        try {
            waitForOTPModalToDisplay(true);
            isOTPModalAvailable = true;
        } catch (Exception e) {
            Logger.logComment("No OTP Require on sign in");
            isOTPModalAvailable = false;
        }
        if(isOTPModalAvailable) {
            // Thread Lock mechanism in case OTP is required.
            // Before getting OTP code, check and wait until other threads have finished getting OTP. This is to ensure the correct thread gets the correct OTP code
            int retryCount = 0;
            int retryMax = 20;
            String otpCode;

            Logger.logComment("OTP Lock status : "+CustomITestListener.otpLockStatus);
            // Before getting OTP code, check and wait until other threads have finished getting OTP. This is to ensure the correct thread gets the correct OTP code
            while (CustomITestListener.otpLockStatus && retryCount < retryMax) {
                Logger.logComment("Waiting got other threads to finish getting OTP Code");
                sleep(AutomationData.WAIT_TIME_5_MS);
                retryCount++;
            }

            if (CustomITestListener.otpLockStatus) {
                Assert.fail("OTP is locked by another thread and maximum retries reached");
            } else {
                CustomITestListener.otpLockStatus = true;
                try {
//                    common.verifyPageTitle(LocaleWeb.OTPPage.otpVerifyPageTitle);
                    verifyOTPVerificationPage();
                    clickSubmitButton();
                    clickSubmitButton();
                    verifyEnterCodePage();
                    otpCode = TwilioClient.getOTPSMS();
                    Logger.logAction("OTP Retrieved: " + otpCode);
                    enterVerificationCode(otpCode);
                    clickSubmitButton();
                    if (clickBindDeviceContinue.length < 1)
                        loginScreen.clickBindDeviceContinue();
                    CustomITestListener.otpLockStatus = false;
                } catch (Exception | AssertionError e) {
                    Assert.fail("Unexpected error occurred while authenticating with OTP");
                    CustomITestListener.otpLockStatus = false;
                }
            }
            otpDisplay.set(true);
        } else {
            Logger.logComment("OTP on sign in not available for this card");
            otpDisplay.set(false);
        }
    }

    @Override
    public void enterIncorrectOTPSixAttempts() throws Exception {
        waitForElementToLoadBy(otpVerificationCodeInput,true, AutomationData.WAIT_TIME_10S);
        for(int i = 1; i <= 6; i++) {
            Logger.logComment(String.format("OTP Locked out Attempt "+i));
            findElementBy(otpVerificationCodeInput).sendKeys("123456");
            clickSubmitButton();
            if(i == 6) {
                Logger.logComment("Max attempts has been reached.");
                continue;
            }
            verifyInvalidOTPCodeMessage();
        }
    }

    @Override
    public void verifyOTPLockedOut() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(otpLockoutContent, AutomationData.WAIT_TIME_60S);
        Assert.assertTrue(findElementBy(otpLockoutContent).getText().contains(LocaleWeb.OTPPage.otpLockedOut),
                "No Locked out message for OTP Lock out "+ LocaleWeb.OTPPage.otpLockedOut);
    }

    @Override
    public void selectAvailableOTPMedium() throws Exception {
        Logger.logStep("Select Available OTP Medium");
        if(isOTPMethodAvailable(LocaleWeb.OTPPage.otpMethodEmailLabel)) {
            selectEmailRadio();
        } else if(isOTPMethodAvailable(LocaleWeb.OTPPage.otpMethodPhoneLabel)) {
            selectPhoneRadio();
        } else if(isOTPMethodAvailable(LocaleWeb.OTPPage.otpMethodSMSLabel)) {
            selectSMSTextRadio();
        } else {
            Assert.assertTrue(false, "No OTP Method is available");
        }
    }

    @Override
    public Boolean isOTPTransaction() throws Exception {
        waitForElementToLoadBy(otpModalInline, AutomationData.WAIT_TIME_20S);
        if(isElementExists(otpModalInline))
            return true;
        else
            return false;
    }

    @Override
    public Boolean isOTPLogin() throws Exception {
        waitForElementToLoadBy(otpModalLogin, AutomationData.WAIT_TIME_20S);
        if(isElementExists(otpModalLogin))
            return true;
        else
            return false;
    }

    @Override
    public void waitForOTPModalToDisplay(Boolean isOTPLogin) throws Exception {
        if(isOTPLogin) {
            waitForElementToLoadBy(otpModalInline, AutomationData.WAIT_TIME_20S);
            Assert.assertTrue(findElementBy(otpModalInline).isDisplayed(),
                    "OTP Modal is not available on Login");
        } else {
            waitForElementToLoadBy(otpModalInline, AutomationData.WAIT_TIME_20S);
            Assert.assertTrue(findElementBy(otpModalInline).isDisplayed(),
                    "OTP Modal is not available on Transaction");
        }
    }

    private Boolean isOTPMethodAvailable(String method) throws Exception {
        By methodLocator = By.xpath(String.format("//label[text()='%s']/preceding::input[1]",method));
        if(isElementExists(methodLocator))
            return true;
        else
            return false;
    }

    @Override
    public void validateTransactionWithOTP() throws Exception {
        try {
            otpModal.verifyOTPVerificationPage();
            otpModal.clickSubmitButton();
            otpModal.verifyRequestCodePage();
            otpModal.selectSMSTextRadio();
            otpModal.clickSubmitButton();
            otpModal.verifyEnterCodePage();
            otpModal.enterVerificationCode(TwilioClient.getOTPSMS());
            otpModal.clickSubmitButton();
        } catch (Exception e) {
            Logger.logComment("OTP transaction is not required for this card");
        }
    }
}

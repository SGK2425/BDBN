package com.quantum.steps.ui.login;

import com.quantum.listeners.CustomITestListener;
import com.quantum.locale.LocaleBase.languageOptions;
import com.quantum.locale.LocaleMobile;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.ui.common.CommonFunctionsMWeb;
import com.quantum.utils.TwilioClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import static com.quantum.locale.LocaleBase.isFrench;
import static java.lang.Thread.sleep;

public class LoginMWeb extends LoginBase {

    private static String cardNumberID = "mat-input-0";
    private static String passwordID = "mat-input-1";
    private static String yourAnswer = "mat-input-2";

    private static By closeAlertLocator = By.xpath("//button[@ng-reflect-analytics='KEY.ANA.BUTTON.CLOSE']");
    private static String languageToggleLocator = "//button[@class='ng-star-inserted']";

    private static String signInButtonLocator = String.format("//button[*[text()='%s']]", LocaleMobile.Login.signInButtonText);
    private static String securelyLoadingLocator = String.format("//*[contains(text(),'%s')]", LocaleMobile.Login.securelyLoading);

    private static String trustThisDeviceLocator = String.format("//*[contains(text(),'%s')]", LocaleMobile.Login.trustThisDevice);
    private static String continueButtonLocator = String.format("//button[*[contains(text(),'%s')]]", LocaleMobile.Login.continueButtonText);

    private static String gotItButtonLocator = String.format("//button[*[contains(text(), '%s')]]", LocaleMobile.Login.gotItButtonText);

    private static String otpElement = "//otp-intro";
    private static By otpRadioButtonSMS = By.xpath(String.format("//otp-radio-button[@ng-reflect-label=\"%s\"]", LocaleMobile.Login.otpRadioButtonSMS));
    private static By otpRadioButtonSMSNumber = By.xpath(String.format("//otp-radio-button[@ng-reflect-label=\"%s\"]//input//following-sibling::div/span", LocaleMobile.Login.otpRadioButtonSMS));
    private static String otpInput = "//otp-input[@formcontrolname='code']//input";
    private static String otpErrorMessage = "//*[@id='otp-input_error']";

    private static By otpButton(String label) {
        return By.xpath(String.format("//otp-button[@ng-reflect-label=\"%s\"]", label));
    }

    @Override
    public void launchAndLoginWithCardType(String cardType) throws Exception {
        // Here we check if the execution session is already logged in with the expected card type.
        if (cardType.equalsIgnoreCase(getLoginCardType())) {
            Logger.logComment(String.format("Already Logged in as a '%s'. Hence no need to login again. Will try to continue in the same session", cardType));

            // Check if we can reuse the previous login. If yes then force app to Home / Account Summary screen and return
            if (canReuseLogin()) {
                forceScreenToAccountSummary();
                return;
            }
        }

        // If we cannot reuse the login, then we can treat it like a new login session.
        Logger.logComment(String.format("Not Logged in as a '%s' or unable to reuse previous Login. Hence we will login into a new session", cardType));

        // Adding a retry for launch and login to ensure we bypass intermittent env issues for site launch
        try {
            launchBMOApplication();
            waitForLoginScreenToLoad();
        } catch (Exception ex) {
            launchBMOApplication();
            waitForLoginScreenToLoad();
        }

        loginCardHolderType(cardType);
    }

    @Override
    public void launchApplicationWithLangURL(String langValue) throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
    }

    @Override
    public void loginCardHolder(String cardNumber, String password) throws Exception {
        Logger.logAction(String.format("Logging in user with card '%s' and password '%s'", cardNumber, password));
        enterLoginCredentials(cardNumber, password);
        scrollToElementByLocAndClick(signInButtonLocator);
        waitForSecurelyLoadingToDisappear();
        if (isElementExistsByXpath(otpElement, AutomationData.WAIT_TIME_20_MS)) {
            Logger.logComment("OTP was required for Login");
            completeOTP();
        } else if (isElementExistsByXpath(trustThisDeviceLocator, AutomationData.WAIT_TIME_10_MS)) {
            enterSecurityAnswer(AutomationData.SECURITY_ANSWER);
            waitForSecurelyLoadingToDisappear();
        }

        // After login, flow is different for Receive and FulFill
        if (eTransfer.isReceiveMoney() || eTransfer.isFulFillRequest()) {
            Logger.logComment("Login complete");
        } else if (isElementExistsByXpath(gotItButtonLocator, AutomationData.WAIT_TIME_10_MS)) {
            checkAndDismissWhatsNewScreen();
            accountSummary.waitForAccountsSummaryScreenToLoad();
        }
    }

    @Override
    public void enterSecurityAnswer(String securityAns) throws Exception {
        try {
            waitForSecurelyLoadingToDisappear();
            waitForElementToLoadByLocator(trustThisDeviceLocator, AutomationData.WAIT_TIME_10_MS);
            enterTextByID(yourAnswer, securityAns);
            scrollToElementByLocAndClick(continueButtonLocator);
        } catch (Exception ex) {
            Logger.logComment("Security Answer screen did not appear, so we assume it is NOT required, we are good to go");
        }
    }

    @Override
    public void waitForLoginScreenToLoad() throws Exception {
        waitForElementToLoadByLocator(signInButtonLocator);
    }

    /**
     * Wait for Securely Loading Indicator Shield to disappear
     * @throws Exception
     */
    private void waitForSecurelyLoadingToDisappear() throws Exception {
        Logger.logAction("Waiting for Securely Loading Shield Indicator to disappear");
        waitForElementToDisappearByLocator(securelyLoadingLocator, AutomationData.WAIT_TIME_60S);
        common.waitForLoadingIndicatorToDisappear();
    }

    private void checkAndDismissWhatsNewScreen() throws Exception {
        try {
            WebElement element = findElementByXpath(gotItButtonLocator, AutomationData.WAIT_TIME_30_MS);
            Logger.logComment("Whats New Page displayed, dismissing it.");
            element.click();
        } catch (Exception ex) {
            Logger.logComment("Whats New Page not available, moving on.");
        }
    }

    /**
     * Check if we can reuse previous login. Navigate back or close screens to get to tabBar
     * @return true if login can be reused, else false.
     * @throws Exception
     */
    private boolean canReuseLogin() throws Exception {
        int retry = 0;
        while (!isTabBarAvailable()) {

            // check for close button
            if (isElementExistsOnScreenByXpath(CommonFunctionsMWeb.closeButtonLocator)) {
                common.selectClose();

                // from action sheet select 'yes' option to leave.
                if (isElementExistsOnScreenByXpath(CommonFunctionsMWeb.yesExitLocator) || isElementExistsOnScreenByText(CommonFunctionsMWeb.yesLeaveLocator)) {
                    common.selectYes();
                }
            }
            // check for back button
            else if (isElementExistsOnScreenByXpath(CommonFunctionsMWeb.backButtonLocator)) {
                common.selectBack();
            } else {
                printDOMtoLog();
                Logger.logWarning("Unable to find Tab Bar, but we couldn't find Back or Close buttons either to navigate back.");
                throw new Exception("Unable to find Tab Bar, but we couldn't find Back or Close buttons either to navigate back.");
            }
            retry++;

            // have the break so that we do not get in an infinite loop
            if (retry > AutomationData.RE_TRY_3) {
                Logger.logWarning("Tried to get back to Home Screen few times, but it looks like we are caught in an infinite loop or flow. Breaking the loop here.");
                return false;
            }
        }
        return true;
    }

    /**
     * Check if Tab Bar is available in current screen view.
     * @return true if tab bar is available, else false
     * @throws Exception
     */
    private boolean isTabBarAvailable() throws Exception {
        Logger.logAction("Checking if Tab Bar Menu is available on screen");
        return isElementExistsOnScreenByXpath(CommonFunctionsMWeb.tabBarLocator);
    }

    /**
     * Navigate to Account Summary once Tab Bar is available. Click More twice and Home twice to navigate to root of the tab bar menu.
     * @throws Exception
     */
    private void forceScreenToAccountSummary() throws Exception {
        Logger.logAction("Forcing app to get to home screen");
        common.selectTabBarMoreMenu();
        common.selectTabBarMoreMenu();
        common.selectTabBarHome();
        common.selectTabBarHome();
    }

    @Override
    public void validateLoginScreenElements() throws Exception {
        toggleLanguage();
        waitForLoginScreenToLoad();
        // TODO: add more code to validate Login screen
    }

    @Override
    public void toggleLanguage() throws Exception {
        if (isFrench()) {
            Logger.logAction("Toggle to French mode");
            if (isElementExists(closeAlertLocator)) clickElement(closeAlertLocator);
            waitForElementToLoadByLocator(languageToggleLocator);
            if (findElementByXpath(languageToggleLocator).getText().contains("Français"))
                clickElementByXPath(languageToggleLocator, AutomationData.WAIT_TIME_30_MS);
            else
                Logger.logComment("Language is already set to French");
        }
    }

    @Override
    public boolean isLoginScreenEnglish() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyCardNumberFieldCharCount(int count) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyPasswordFieldCharCount(int count) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyOnlineBankingForBusinessTile() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clickOnContinueForOnlineBankingForBusiness() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyOnlineBankingForBusinessLoginPage(String tokenPrefix, String token) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    private void completeOTP() throws Exception {
        int retryCount = 0;
        int retryMax = 20;
        String otpCode;

        // Thread Lock mechanism in case OTP is required.
        // Before getting OTP code, check and wait until other threads have finished getting OTP. This is to ensure the correct thread gets the correct OTP code
        while (CustomITestListener.otpLockStatus && retryCount < retryMax) {
            sleep(AutomationData.WAIT_TIME_20_MS);
            retryCount++;
        }
        if (CustomITestListener.otpLockStatus) {
            Assert.fail("OTP is locked by another thread and maximum retries reached");
        } else {
            CustomITestListener.otpLockStatus = true;
            try {
                clickElement(otpButton(LocaleMobile.Login.otpNextButton));
                waitForElementToLoadBy(otpRadioButtonSMS, AutomationData.WAIT_TIME_5_MS);
                Logger.logComment("Element Text: " + getElementText(otpRadioButtonSMSNumber) + "; Twilio Substring: " + AutomationData.getOtpPhoneNumber().substring(10,12));
                //Assert.assertEquals(getElementText(otpRadioButtonSMSNumber).endsWith(AutomationData.getOtpPhoneNumber().substring(10,12)), true,
                //        "Card OTP Phone Number should match Twilio Number");
                clickElement(otpRadioButtonSMS);
                clickElement(otpButton(LocaleMobile.Login.otpSendCodeButton));
                waitForElementToLoadBy(By.xpath(otpInput), AutomationData.WAIT_TIME_5_MS);
                do {
                    sleep(AutomationData.WAIT_TIME_5_MS);
                    otpCode = TwilioClient.getOTPSMS();
                    Logger.logAction("OTP Retrieved: " + otpCode);
                    clickElement(By.xpath(otpInput));
                    clearText(otpInput);
                    enterText(otpInput, otpCode);
                    clickElement(otpButton(LocaleMobile.Login.otpConfirmButton));
                } while (isElementExistsByXpath(otpErrorMessage, AutomationData.WAIT_TIME_5S) && retryCount < retryMax);
                if (isElementExistsByXpath(otpErrorMessage, AutomationData.WAIT_TIME_5S)) {
                    Assert.fail("OTP code retrieved by API did not work");
                } else {
                    clickElement(By.xpath(trustThisDeviceLocator));
                    clickElement(By.xpath(continueButtonLocator));
                }

                CustomITestListener.otpLockStatus = false;
            }
            catch (Exception | AssertionError e) {
                Assert.fail("Unexpected error occurred while authenticating with OTP");
                CustomITestListener.otpLockStatus = false;
            }
        }
    }

    @Override
    public void enterLoginCredentials(String cardNumber, String password) throws Exception {
        enterTextByID(cardNumberID, cardNumber, true);
        enterTextByID(passwordID, password);
    }

    @Override
    public void clickLoginSubmitButton() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clickForgotPasswordLink() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyForgotPasswordPage() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clickDebitCardRegistrationLink() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyDebitCardRegistrationPage() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clickCreditCardRegistrationLink() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyCreditCardRegistrationPage() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyErrorTextOnBlankCardNumber() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyErrorTextOnBlankPassword() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyErrorMessageInvalidLogin() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyErrorMessageAccountLocked() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyErrorMessageRSALocked() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clickSignInAgain() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void trustTheDevice(Boolean trust) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void signOut() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void loginWithTempPassword(String card, String password, Boolean clearStorage) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void loginCardHolder(String cardNumber, String password, String newPassword) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clickRememberMyCard() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void enterNewPassword(String newPassword) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyPopOverRememberCard() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void enterNickName(String name) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyNickNameLength() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyErrorMsgInvalidNickname() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void selectCardFromDropdownByCardNum(String cardNum) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void selectCardFromDropdownByNickname(String nickname) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyCardFromDropdownByCardNum(String cardNum) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyCardFromDropdownByNickname(String nickname) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void selectSignInWithDifferentCardFromDropdown() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void forgetTheCard(String cardNum) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void forgetAllCards() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clickNoAndVerifyCardIsNotRemoved(String cardNum) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void loginWithRememberedCard(String cardNum, String password) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyDuplicateCardIsNotRemembered(String cardNum) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void UnCheckRememberMyCard() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clickBindDeviceContinue() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyAppLanguageIsSetToEnglish() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyAppLanguageIsSetToFrench() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void setAppLanguage(languageOptions language) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void dismissSuccessBanner() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyYourSecurityMessage() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public boolean isAppLanguageMatchesExecutionLanguage() throws Exception {
        Logger.logComment("isAppLanguageMatchesExecutionLanguage() - Not yet implemented for mobile web !!!");
        return true;
    }
}

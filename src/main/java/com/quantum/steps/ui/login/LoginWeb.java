/**
 * Login related common methods to be defined in here. Created by Michael Bujokas on 26th Nov 2020
 */
package com.quantum.steps.ui.login;

import com.quantum.locale.LocaleBase;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import io.restassured.response.Response;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.testng.Assert;

import java.util.Map;

import static com.quantum.locale.LocaleBase.isFrench;
import static com.quantum.steps.api.DataCleanUp.resetCardFromCardNumber;
import static com.quantum.steps.api.bos.signIn.BOS_Authentication.bosAuthenticate;
import static com.quantum.steps.ui.OSFIPrompt.OSFIPromptWeb.getOSFIPromptVisible;

/**
 * @Author - Created by Michael Bujokas on 26th Nov 2020
 */
public class LoginWeb extends LoginBase {
    private final String debitCardRegistrationUrl = "debitcards/registration";
    private final String creditCardRegistrationUrl = "creditcards/registration";
    private By loginTitle = By.xpath(String.format("//h1[contains(text(),'%s')]", LocaleWeb.HomePage.headerTitle));
    private static By successBannerSignOut = By.xpath("//div[contains(@class,'alert-success')]");
    private static By dismissBtnBanner = By.xpath("//div[contains(@class,'alert-success')]//button");
    private final String cardDropDownContainer = "//div[@class='input-container']";
    private final String cardDropDownId = "//fdc-dropdown[@id='login-saved-cards-dropdown']//label";
    public static int osfiDismissalAttempt = 0;
    private static String forgotPasswordPageUrl = "pwdreset";

    // ****************************************************************************************

    @Override
    public void launchAndLoginWithCardType(String cardType) throws Exception {
        launchBMOApplication();
        loginCardHolderType(cardType);
    }

    @Override
    public void launchApplicationWithLangURL(String langValue) throws Exception {
        Logger.logAction(String.format("Launching application with lang parameter: %s", langValue));
        String langUrl = String.format("%s?lang=%s", getWebURL(), langValue);
        launchBrowserURL(langUrl);
        waitForPageToLoad();
    }

    @Override
    public void toggleLanguage() throws Exception {
        Logger.logComment("Language Toggle button should be shown for Desktop and Mobile Browser");
        if (isFrench()) {
            setAppLanguage(LocaleBase.languageOptions.FRENCH);
        } else {
            setAppLanguage(LocaleBase.languageOptions.ENGLISH);
        }
    }

    @Override
    public void loginCardHolder(String cardNumber, String password) throws Exception {
        Logger.logAction(String.format("Logging in user with card '%s' and password '%s'", cardNumber, password));
        try {
            enterLoginCredentials(cardNumber, password);
        } catch (Exception ex) {
            Logger.logWarning("Unable to enter credentials. Most likely the Card was Remembered in the previous execution. Will try with forgetting the card");
            forgetAllCards();
            enterLoginCredentials(cardNumber, password);
        }
        clickLoginSubmitButton();
        otpModal.authenticateWithOTP();
        enterSecurityAnswer(AutomationData.SECURITY_ANSWER);
        if (eTransfer.isReceiveMoney() || eTransfer.isFulFillRequest() || eTransfer.isCancelETransfer()||loginScreen.isIgnorePromptConfirm()) {
            Logger.logComment("Login complete");
        } else {
            try{
                accountSummary.waitForAccountsSummaryScreenToLoad();
            }catch (Exception ex){
                // Dismiss OSFI prompt for non OSFI tests.
                if(getOSFIPromptVisible()){
                    Logger.logComment("Initiating to clear OSFI prompts");
                    osfiDismissalAttempt++;
                    Logger.logComment(String.format("Dismissal Attempt number %s", osfiDismissalAttempt));
                    osfiPrompt.dismissOSFIPromptData();
                    accountSummary.waitForAccountsSummaryScreenToLoad();
                }else {
                    throw ex;
                }
            }
            //TODO: Remove/fix the below hack once LME pop-up implementation is final
            if (common.checkElementPresentOrNotAfter(lmeModalCloseButtonXpath)) {
                Logger.logComment("LME Modal seem will try to close the pop-up");
                findElementBy(lmeModalCloseButtonXpath).click();
            }
        }
    }
 /**  Login without UI and use the token and sessionID to replace the login process and it can save the time and go to page directly
  * @author Suzie Liu
 * */
    public void loginCardHolderWithOutUI(String cardNumber, String password) throws Exception {
        Logger.logAction(String.format("Logging in user with card '%s' and password '%s'", cardNumber, password));
        resetCardFromCardNumber(cardNumber,password);

        Response response = bosAuthenticate(cardNumber);

        Map<String, String> allCookies = response.getCookies();
        String homeUrl = getWebURL().replaceAll("login","accounts");
        launchBrowserURL(homeUrl);
        Cookie token = new Cookie (BOS_Base.BOS_Cookie.XSRF_TOKEN.getString(),allCookies.get(BOS_Base.BOS_Cookie.XSRF_TOKEN.getString()));
        Cookie sessionID = new Cookie (BOS_Base.BOS_Cookie.JSESSIONID.getString(),allCookies.get(BOS_Base.BOS_Cookie.JSESSIONID.getString()));
        getDriver().manage().addCookie(sessionID);
        getDriver().manage().addCookie(token);
        launchBrowserURL(homeUrl);
        waitForPageToLoad();

        if (eTransfer.isReceiveMoney() || eTransfer.isFulFillRequest() || eTransfer.isCancelETransfer()) {
            Logger.logComment("Login complete");
        } else {
            accountSummary.waitForAccountsSummaryScreenToLoad();
            //TODO: Remove/fix the below hack once LME pop-up implementation is final
            if (common.checkElementPresentOrNotAfter(lmeModalCloseButtonXpath)) {
                Logger.logComment("LME Modal seem will try to close the pop-up");
                findElementBy(lmeModalCloseButtonXpath).click();
            }
        }
    }

    @Override
    public void clickDebitCardRegistrationLink() throws Exception {
        Logger.logAction("Verifying login title");
        Assert.assertTrue(findElementBy(loginTitle).isDisplayed(), "Login page title is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(registerANewCard), "Register a New Card title is not displayed");
        common.verifyTextByContainText(LocaleWeb.HomePage.debitCardRegistrationText);
        findElementAndClickByXpath(debitCardRegistrationLink);
    }

    @Override
    public void verifyYourSecurityMessage() throws Exception {
        Assert.assertTrue(isElementExistsOnScreenBy(securityTitle));
        Assert.assertTrue(isElementExistsOnScreenBy(securityMessage));
        common.scrollAndClickElement(securityLink);
        verifyLinkOnNewWindow(LocaleWeb.HomePage.securityLink);
    }
    @Override
    public void signOut() throws Exception {
        Logger.logAction("Click Sign out Button");
        waitForAnElementPresenceToBeLocatedBy(signOutButtonBy, AutomationData.WAIT_TIME_30S);
        findElementBy(signOutButtonBy).click();
        Logger.logComment("Wait for Login screen to Load");
        waitForElementToLoadBy(submitBtnBy, AutomationData.WAIT_TIME_30S);
        Assert.assertTrue(findElementBy(submitBtnBy).isDisplayed(),
                "Login page is not loaded");
        toggleLanguage();
    }

    @Override
    public void dismissSuccessBanner() throws Exception {
        findElementBy(dismissBtnBanner).click();
    }

    @Override
    public void verifyDebitCardRegistrationPage() throws Exception {
        verifyLinkNavigation(debitCardRegistrationUrl);
    }
    @Override
    public void verifyCreditCardRegistrationPage() throws Exception {
        verifyLinkOnNewWindow(creditCardRegistrationUrl);
    }
    @Override
    public void verifyForgotPasswordPage() throws Exception {
        verifyLinkNavigation(forgotPasswordPageUrl);
    }
}

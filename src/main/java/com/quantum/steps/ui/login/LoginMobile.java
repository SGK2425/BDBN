/**
 * Login mobile methods to be defined in here. Created by Roland Castelino - 9th March 2020
 */
package com.quantum.steps.ui.login;

import com.quantum.locale.LocaleBase;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import org.openqa.selenium.By;
import org.testng.Assert;
import java.util.HashMap;
import java.util.Map;
import static com.quantum.locale.LocaleBase.isFrench;
import static org.testng.Assert.assertTrue;

public class LoginMobile extends LoginBase {

    private By signOutButtonByMobile = By.xpath(String.format("//a[normalize-space(text())='%s']", LocaleWeb.HomePage.signOutName));
    private By appHeaderProfileIcon = By.id("hps-profile-sm");
    private static String creditCardContentIosLoc = String.format("//*[@label=\"%s\"]",LocaleWeb.DebitCardRegistration.creditCardContent);
    private By creditCardContentAndroidLoc = By.xpath("//*[@id='info_text_content']");
    private By loginTitle = By.xpath(String.format("//h1[contains(text(),'%s')]", LocaleWeb.HomePage.headerTitle));
    protected By registerANewCardForOlb = By.xpath(String.format("//h2[text()='%s']", LocaleWeb.HomePage.registerANewCardForOlbText));
    private final static By debitCardTitleLoc = By.xpath(String.format("//*[text()='%s']", LocaleWeb.DebitCardRegistration.debitCardTitle));
    private static String forgotPasswordPageUrl = "pwdreset";
    @Override
    public void clickDebitCardRegistrationLink() throws Exception {
        Logger.logAction("Verifying register new card title");
        Assert.assertTrue(isElementExistsOnScreenBy(registerANewCardForOlb), "Register a New Card title is not displayed");
        common.verifyTextByContainText(LocaleWeb.HomePage.debitCardRegistrationText);
        findElementAndClickByXpath(debitCardRegistrationLink);
    }

    @Override
    public void verifyYourSecurityMessage() throws Exception {
        // Your Security Message is not shown on Mobile. Only on Web.
        Assert.assertFalse(isElementExistsOnScreenBy(securityTitle));
        Assert.assertFalse(isElementExistsOnScreenBy(securityMessage));
    }

    @Override
    public void signOut() throws Exception {
        Logger.logAction("Click Sign out Button");
        globalsNavigation.clickOnProfileIcon();
        waitForAnElementPresenceToBeLocatedBy(signOutButtonByMobile, AutomationData.WAIT_TIME_5S);
        findElementBy(signOutButtonByMobile).click();
        toggleLanguage();
    }


    @Override
    public void dismissSuccessBanner() throws Exception {
        Logger.logAction("dismissSuccessBanner() is only for Web, does no action for Mobile");
    }

    @Override
    public void toggleLanguage() throws Exception {
        if (isMobileApp()) {
            Logger.logComment("Language Toggle button should NOT be shown for Mobile App");
            Assert.assertFalse(isElementExists(By.xpath(GlobalsWeb.languageTextXpath)), "Language Toggle button should NOT be shown for Mobile App");
        } else {
            Logger.logComment("Language Toggle button should be shown for Desktop and Mobile Browser");
            if (isFrench()) {
                setAppLanguage(LocaleBase.languageOptions.FRENCH);
            } else {
                setAppLanguage(LocaleBase.languageOptions.ENGLISH);
            }
        }
    }
    @Override
    public void verifyDebitCardRegistrationPage() throws Exception {
        Assert.assertEquals(getElementText(debitCardTitleLoc), LocaleWeb.DebitCardRegistration.debitCardTitle,"Debit card registration");
        pressBackKeyOnDevice();
    }
    @Override
    public void verifyCreditCardRegistrationPage() throws Exception {
        if(isAndroid()) {
            Assert.assertEquals(getElementText(creditCardContentAndroidLoc), LocaleWeb.DebitCardRegistration.creditCardContent,"Heads-up: Already registered your BMO debit card? No need to register your credit card. You're all set to sign in!");
            pressBackKeyOnDevice();
            clickButtonByLabel(LocaleBase.Commons.yesLeaveCaps);
        }else{
            switchToNativeContext();
            String pdfContent=refreshDOM();
            assertTrue(pdfContent.contains(LocaleWeb.DebitCardRegistration.creditCardContent1), "Validation of credit card register page.");
            switchToNativeContext();
            clickElementBy(stopLoc,AutomationData.WAIT_TIME_3S);
            clickButtonByLabel(LocaleBase.Commons.yesLeaveOnPopUp);
            launchBMOApplication();
        }
    }
    @Override
    public void verifyForgotPasswordPage() throws Exception {
        if(isIOS()) {
            waitForPageToLoad();
            verifyLinkNavigation(forgotPasswordPageUrl);
            switchToNativeContext();
            clickElementBy(stopLoc,AutomationData.WAIT_TIME_3S);
            clickButtonByLabel(LocaleBase.Commons.yesLeaveOnPopUp);
            launchBMOApplication();
        }else{
            waitForPageToLoad();
            verifyLinkNavigation(forgotPasswordPageUrl);
        }
    }
}

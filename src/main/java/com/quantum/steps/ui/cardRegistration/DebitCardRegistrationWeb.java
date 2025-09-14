package com.quantum.steps.ui.cardRegistration;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import org.openqa.selenium.By;

import static org.testng.Assert.assertTrue;

public class DebitCardRegistrationWeb extends DebitCardRegistrationBase {

    protected static final By readyToRegisterForDigitalBanking = By.xpath("//div[@id='content-container']//h1[@id='content-title']");

    @Override
    public void navigateToRegistrationExperiencePage() throws Exception {
        waitForElementToLoadBy(readyToRegisterForDigitalBanking, AutomationData.WAIT_TIME_60S);
        assertTrue(findElementBy(readyToRegisterForDigitalBanking).isDisplayed(), "Ready to register for digital banking header not displayed");
        common.verifyTextByContainText(LocaleWeb.DebitCardRegistration.readyToRegisterForDigitalBanking);
        common.verifyTextByContainText(LocaleWeb.DebitCardRegistration.haveYourDebitCardNumberHandy);
    }
}

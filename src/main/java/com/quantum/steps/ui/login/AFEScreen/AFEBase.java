package com.quantum.steps.ui.login.AFEScreen;

import com.quantum.interfaces.AFEInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;

import static org.testng.Assert.assertTrue;

/**
 * @Author - Created by Meradel on April/1
 */
public abstract class AFEBase extends PageObject_Base implements AFEInterface {

    private static final By AFEScreenHeader = By.xpath(String.format("//app-inline-takeover//*[text()='%s']", LocaleWeb.AFEScreen.getTheMostOutOfOnlineBankingHeader));
    private static final By quickSetupTermsLink = By.xpath(String.format("//fdc-link//span[contains(text(),'%s')]", LocaleWeb.AFEScreen.quickSetupTermsLinkText));
    private static final By maybeLaterButton = By.xpath(String.format("//div[@class='show-small-screen-button-layout']//fdc-button//span[text()='%s']", LocaleWeb.AFEScreen.maybeLaterButton));

    @Override
    public void navigateToAFEScreen() throws Exception {
        waitForElementToPresentAndDisplayed(AFEScreenHeader, AutomationData.WAIT_TIME_60S);
        assertTrue(findElementBy(AFEScreenHeader).isDisplayed(), "Quick setup terms page is not displayed");

    }

    @Override
    public void verifyAFEScreenStaticContext() throws Exception {
        common.verifyTextByContainText(LocaleWeb.AFEScreen.weCanAutomaticallySetUpText);
        common.verifyTextByContainText(LocaleWeb.AFEScreen.AFEOption1);
        common.verifyTextByContainText(LocaleWeb.AFEScreen.AFEOption2);
        common.verifyTextByContainText(LocaleWeb.AFEScreen.AFEOption3Interac);
        common.verifyTextByContainText(LocaleWeb.AFEScreen.AFEOption3eTransfer);
        common.verifyTextByContainText(LocaleWeb.AFEScreen.AFEOption4);
        common.verifyTextByContainText(LocaleWeb.AFEScreen.headsUP);
        common.verifyTextByContainText(LocaleWeb.AFEScreen.headsUpContentBody);
        common.verifyTextByContainText(LocaleWeb.AFEScreen.byContinuingYouAgreeText);
        common.verifyTextByContainText(LocaleWeb.AFEScreen.eBankingServiceAgreementLinkText);
        common.verifyTextByContainText(LocaleWeb.AFEScreen.quickSetupTermsLinkText);
    }

    @Override
    public void clickQuickSetupTermsLink() throws Exception {
        waitForElementToPresentAndDisplayed(quickSetupTermsLink, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(quickSetupTermsLink);
    }

    @Override
    public void clickMaybeLaterButton() throws Exception {
        clickElement(maybeLaterButton);
    }
}
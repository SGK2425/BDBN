package com.quantum.steps.ui.mortgageAccount.payments;

import com.quantum.interfaces.MortgagePaymentsHubPageInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.openqa.selenium.By;

public abstract class MortgagePaymentsHubPageBase extends PageObject_Base implements MortgagePaymentsHubPageInterface {
    private Takeover takeover = new Takeover(GlobalsWeb.takeoverDivBy, 3);

    private static String mortgagePaymentsContainerPath = "//app-mortgage-payments-hub";
    private static By mortgagePaymentsTitleBy = By.xpath("//li[starts-with(@id,'mt-payments-tab')]/span");

    private static By lumpSumPaymentTitleBy = By.xpath(String.format("%s//*[contains(@id,'mortgage-payments-lump-sum-card-header')]", mortgagePaymentsContainerPath));
    private static By lumpSumPaymentDescriptionBy = By.xpath(String.format("%s//*[contains(@id,'mortgage-payments-lump-sum-card-content')]", mortgagePaymentsContainerPath));
    private static By lumpSumPaymentLinkXpath = By.xpath(String.format("(%s//*[contains(@id,'mortgage-payments-lump-sum-card-container')]//div)[1]", mortgagePaymentsContainerPath));

    private static By increasePaymentsTitleBy = By.xpath(String.format("%s//*[contains(@id,'mortgage-payments-increase-card-header')]", mortgagePaymentsContainerPath));
    private static By increasePaymentsDescriptionBy = By.xpath(String.format("%s//*[contains(@id,'mortgage-payments-increase-card-content')]", mortgagePaymentsContainerPath));
    private static By increasePaymentsLinkXpath = By.xpath(String.format("(%s//*[contains(@id,'mortgage-payments-increase-card-container')]//div)[1]", mortgagePaymentsContainerPath));

    private static By skipPaymentTitleBy = By.xpath(String.format("%s//*[contains(@id,'mortgage-payments-skip-card-header')]", mortgagePaymentsContainerPath));
    private static By skipPaymentDescriptionBy = By.xpath(String.format("%s//*[contains(@id,'mortgage-payments-skip-card-content')]", mortgagePaymentsContainerPath));
    private static By skipPaymentLinkXpath = By.xpath(String.format("(%s//*[contains(@id,'mortgage-payments-skip-card-container')]//div)[1]", mortgagePaymentsContainerPath));

    @Override
    public void verifyUserOnHubPage() throws Exception {
        waitForElementToLoadBy(mortgagePaymentsTitleBy, false, AutomationData.WAIT_TIME_20S);
        verifyElementText(mortgagePaymentsTitleBy, LocaleWeb.paymentsTab.paymentTabHubHeader);
    }

    @Override
    public void verifyLumpSumPaymentCardTitle() throws Exception {
        waitForElementToLoadBy(lumpSumPaymentTitleBy, false, AutomationData.WAIT_TIME_5S);
        verifyElementText(lumpSumPaymentTitleBy, LocaleWeb.paymentsTab.lastLumpSumPaymentTitle);
    }

    @Override
    public void verifyLumpSumPaymentCardDescription() throws Exception {
        waitForElementToLoadBy(lumpSumPaymentDescriptionBy, false, AutomationData.WAIT_TIME_5S);
        verifyElementText(lumpSumPaymentDescriptionBy, LocaleWeb.paymentsTab.lastLumpSumPaymentDescription);
    }

    @Override
    public void clickOnLumpSumPaymentCard() throws Exception {
        Logger.logStep("Click on Lump Sum Payment Card");

        waitForElementToLoadBy(lumpSumPaymentLinkXpath, false, AutomationData.WAIT_TIME_20S);
        scrollToElement(lumpSumPaymentLinkXpath);
        common.scrollAndClickElement(lumpSumPaymentTitleBy);
    }

    @Override
    public void verifyIncreaseMortgagePaymentCardTitle() throws Exception {
        waitForElementToLoadBy(increasePaymentsTitleBy, false, AutomationData.WAIT_TIME_5S);
        verifyElementText(increasePaymentsTitleBy, LocaleWeb.paymentsTab.increaseMortgagePaymentTitle);
    }

    @Override
    public void verifyIncreaseMortgagePaymentCardDescription() throws Exception {
        waitForElementToLoadBy(increasePaymentsDescriptionBy, false, AutomationData.WAIT_TIME_5S);
        verifyElementText(increasePaymentsDescriptionBy, LocaleWeb.paymentsTab.increaseMortgagePaymentDescription);
    }

    @Override
    public void clickOnIncreaseMortgagePaymentCard() throws Exception {
        Logger.logStep("Click on Increase Mortgage Payment Card");

        waitForElementToLoadBy(increasePaymentsLinkXpath, false, AutomationData.WAIT_TIME_20S);
        scrollToElement(increasePaymentsLinkXpath);
        common.scrollAndClickElement(increasePaymentsTitleBy);
    }

    @Override
    public void verifySkipMortgagePaymentCardTitle() throws Exception {
        waitForElementToLoadBy(skipPaymentTitleBy, false, AutomationData.WAIT_TIME_5S);
        verifyElementText(skipPaymentTitleBy, LocaleWeb.paymentsTab.skipMortgagePaymentTitle);
    }

    @Override
    public void verifySkipMortgagePaymentCardDescription() throws Exception {
        waitForElementToLoadBy(skipPaymentDescriptionBy, false, AutomationData.WAIT_TIME_5S);
        verifyElementText(skipPaymentDescriptionBy, LocaleWeb.paymentsTab.skipMortgagePaymentDescription);
    }

    @Override
    public void clickOnSkipMortgagePaymentCard() throws Exception {
        Logger.logStep("Click on Skip Mortgage Payment Card");

        waitForElementToLoadBy(skipPaymentLinkXpath, false, AutomationData.WAIT_TIME_20S);
        scrollToElement(skipPaymentLinkXpath);
        common.scrollAndClickElement(skipPaymentTitleBy);
    }

    @Override
    public void exitTakeover() throws Exception {
        takeover.clickOnExitButton();
    }
}
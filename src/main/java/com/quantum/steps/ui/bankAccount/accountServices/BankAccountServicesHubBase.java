package com.quantum.steps.ui.bankAccount.accountServices;

import com.quantum.interfaces.BankAccountServicesInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public abstract class BankAccountServicesHubBase extends PageObject_Base implements BankAccountServicesInterface {

    private static final String accountServicesContainer = "//app-bank-account-manage-card";
    private static final String mortgagePaymentsContainerPath = "//app-bank-account-details";
    private static final By accountServicesTitleBy = By.xpath(String.format("%s//*[contains(@id,'manage-account-H1-title')]", mortgagePaymentsContainerPath));
    private static final By stopPaymentTitleBy = By.xpath(String.format("%s//*[contains(text(), '%s') and contains(@class, 'fdc-title')]", accountServicesContainer, LocaleWeb.BankAccountServicesHubPage.stopPaymentTitle));
    private static final By stopPaymentDescriptionBy = By.xpath(String.format("%s//*[contains(text(), '%s') and contains(@class, 'fdc-body')]", accountServicesContainer, LocaleWeb.BankAccountServicesHubPage.stopPaymentDescription));
    private static final By stopPaymentLinkXpath = By.xpath(String.format("(%s//*[contains(@id,'manage-account-stop-payment-card')]//div)[1]", mortgagePaymentsContainerPath));

    @Override
    public void userIsOnBankAccountServicesHubPage() throws Exception {
        //Wait for tab content
        waitForElementToLoadBy(accountServicesTitleBy, false, AutomationData.WAIT_TIME_20S);
        verifyElementText(accountServicesTitleBy, LocaleWeb.BankAccountServicesHubPage.header);
    }

    @Override
    public void verifyStopPaymentCardTitle() throws Exception {
        waitForElementToLoadBy(stopPaymentTitleBy, false, AutomationData.WAIT_TIME_5S);
        verifyElementText(stopPaymentTitleBy, LocaleWeb.BankAccountServicesHubPage.stopPaymentTitle);
    }

    @Override
    public void verifyStopPaymentCardDescription() throws Exception {
        waitForElementToLoadBy(stopPaymentDescriptionBy, false, AutomationData.WAIT_TIME_5S);
        verifyElementText(stopPaymentDescriptionBy, LocaleWeb.BankAccountServicesHubPage.stopPaymentDescription);
    }

    @Override
    public void clickOnStopPaymentCard() throws Exception {
        Logger.logStep("Click on Stop Payment Card");
        common.scrollAndClickElement(stopPaymentTitleBy);
    }
}
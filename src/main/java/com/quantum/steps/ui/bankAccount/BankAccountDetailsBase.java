package com.quantum.steps.ui.bankAccount;

import com.quantum.interfaces.BankAccountDetailsInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;

public abstract class BankAccountDetailsBase extends PageObject_Base implements BankAccountDetailsInterface {
    private static By overviewTabBy = By.xpath("//li[contains(@id,'overview-tab')]");
    private static By statementsTabBy = By.xpath("//li[contains(@id,'ba-statements-tab')]");
    private static By accountServicesTabBy = By.xpath("//*[contains(@id,'ba-account-services-tab')]");
    private static By accountServicesTabHeaderBy = By.xpath("//app-bank-account-manage-card");

    private static final By manageBtnXpath = By.xpath(String.format("//span/div[contains(text(),'%s')]", LocaleWeb.AccountDetails.manageBtn));
    private static final By accountOptionsTextXpath = By.xpath(String.format("//h2[contains(text(),'%s')]", LocaleWeb.ManageCard.accountOptions));
    private static final By manageCardTextXpath = By.xpath(String.format("//h2[contains(text(),'%s')]", LocaleWeb.ManageCard.manageCard));
    private static final By manageBtnXpathChequingAccount = By.xpath(String.format("//*[contains(text(),'%s')]//ancestor::a", LocaleWeb.AccountDetails.manageBtnBankAccount));
    private static final By manageYourDebitCardXPath = By.xpath(String.format("//*[contains(text(),'%s') and contains(@class,'fdc-heading1')]",LocaleWeb.AccountDetails.manageYourDebitCard));
    private static final By manageYourMasterCardXPath = By.xpath(String.format("//*[contains(text(),'%s') and contains(@class,'fdc-heading1')]", LocaleWeb.AccountDetails.manageYourMasterCard));

    @Override
    public void clickOnAccountServicesTab() throws Exception {
        Logger.logStep("User Click on Account Services Tab From Bank Account Details Screen");
        bankAccountDetails.clickOnManage();
        waitForElementToLoadBy(accountServicesTabHeaderBy, false, AutomationData.WAIT_TIME_10S);
    }
    @Override
    public void waitForManageDetailsScreenToLoad() throws Exception {
        waitForElementToPresentAndDisplayed(manageCardTextXpath,AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(accountOptionsTextXpath,AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void clickOnManageForBankAccount() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(manageBtnXpathChequingAccount, AutomationData.WAIT_TIME_90S);
        clickElement(manageBtnXpathChequingAccount);
    }

    @Override
    public void waitForManageYourDebitCardPageToLoad() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(manageYourDebitCardXPath, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void waitForManageYourCreditCardPageToLoad() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(manageYourMasterCardXPath, AutomationData.WAIT_TIME_20S);
    }

}
package com.quantum.steps.ui.bankAccount;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import org.openqa.selenium.By;

public class BankAccountDetailsWeb extends BankAccountDetailsBase {
    private static By overviewTabBy = By.xpath("//li[contains(@id,'ba-overview-tab')]");
    private static By statementsTabBy = By.xpath("//li[contains(@id,'ba-statements-tab')]");
    private static By statementOptionsContainerBy = By.xpath(String.format("//app-view-account-statements//h2[contains(text(), '%s')]", LocaleWeb.BankAccountStatementsHub.statementOptionsHeader));
    private static final By manageBtnXpath = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.AccountDetails.manageBtnBankAccount));

    @Override
    public void waitForBankAccountDetailsScreenToLoad() throws Exception {
        waitForElementToLoadBy(overviewTabBy, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void clickOnStatementsTab() throws Exception {
        Logger.logStep("User Click on Statements Tab From Bank Account Details Screen");
        waitForElementToLoadBy(statementsTabBy, AutomationData.WAIT_TIME_20S);
        common.scrollAndClickElement(statementsTabBy);
        waitForElementToLoadBy(statementOptionsContainerBy, false, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void clickOnManage() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(manageBtnXpath, AutomationData.WAIT_TIME_90S);
        clickElement(manageBtnXpath);
    }

}
package com.quantum.steps.ui.bankAccount.statements;

import com.quantum.interfaces.BankAccountStatementsHubInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;

public abstract class BankAccountStatementsHubBase extends PageObject_Base implements BankAccountStatementsHubInterface {
    private static By consolidateStatementsLinkBy = By.xpath(
            String.format("//app-view-account-statements//fdc-link//*[contains(text(), '%s')]",
                    LocaleWeb.BankAccountStatementsHub.consolidateStatementsTitle));
    private static final By statementOptionsContainerBy = By.xpath("//app-view-account-statements");
    private static final By statementOptionsContainerTitleBy = new ByChained(statementOptionsContainerBy,
            By.xpath(String.format(".//h2[contains(text(), '%s')]",
                    LocaleWeb.BankAccountStatementsHub.statementOptionsHeader)));
    public static final By consolidateStatementsBy = new ByChained(statementOptionsContainerBy,
            By.xpath(String.format(".//span[contains(text(), '%s')]",
                    LocaleWeb.BankAccountStatementsHub.consolidateStatementsTitle)));
    private static final By changeStatementOptionBy = By.xpath(
            String.format(".//span[contains(text(), '%s')]",
                    LocaleWeb.BankAccountStatementsHub.changeStatementsOptionLink));
    private static final By changeStatementHeaderBy = By.xpath("//app-change-statement-options//*[contains(@id,'takeover-title')]");

    @Override
    public void userIsOnBankAccountStatementsHubPage() throws Exception {
        //Wait for tab content
        waitForElementToLoadBy(statementOptionsContainerTitleBy, false, AutomationData.WAIT_TIME_20S);
        verifyElementText(statementOptionsContainerTitleBy, LocaleWeb.BankAccountStatementsHub.statementOptionsHeader);
    }



    @Override
    public void clickChangeStatementsOptions() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(changeStatementOptionBy, AutomationData.WAIT_TIME_20S);
        common.scrollAndClickElement(changeStatementOptionBy);

        waitForAnElementPresenceToBeLocatedBy(changeStatementHeaderBy, AutomationData.WAIT_TIME_10S);
    }

    @Override
    public void verifyChangeStatementsOptions() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(changeStatementOptionBy, AutomationData.WAIT_TIME_20S);
        Assert.assertTrue(findElementBy(changeStatementOptionBy).isDisplayed());
    }
}
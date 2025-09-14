package com.quantum.steps.ui.bankServices.viewStatements;

import com.quantum.interfaces.ViewStatementsInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public abstract class ViewStatementsBase extends PageObject_Base implements ViewStatementsInterface {
    private By header = By.xpath(String.format("//h1[contains(text(),'%s')]", LocaleWeb.ViewStatements.statementHeader));
    private By backToServicesLink = By.xpath(String.format("//span[contains(text(),'%s')]/parent::a", LocaleWeb.ViewStatements.backToBankServices));
    private By statementTab = By.id("ln-overview-tab");
    private By tradeTab = By.id("ln-statements-tab");
    private By accountDropdown = By.xpath(String.format("//label[contains(text(),'%s')]/following::select[1]", LocaleWeb.ViewStatements.accountLabel));
    private By eStatementTable = By.cssSelector("fdc-table.statements-table");
    private By filterBtn = By.cssSelector("fdc-button[icon='filter'] button");
    public By showingYear = By.xpath("//span[contains(@class,'filter-title')]/following::span[1]");
    private By filterHeader = By.id("sidesheet-header");
    private By applyFilterBtn = By.xpath(String.format("//*[contains(@class, 'side-sheet-modal-contents')]//fdc-button//button//*[contains(text(), '%s')]",LocaleWeb.ViewStatements.filterButton));
    private By resetFilterBtn = By.xpath("//h2[@id='sidesheet-header']/following::button[contains(@class,'tertiary')]");
    private By closeFilterBtn = By.id("side-sheet-modal-close-icon");
    public static ThreadLocal<String> statementYear = new ThreadLocal<>();
    public static ThreadLocal<String> statementName = new ThreadLocal<>();

    @Override
    public void verifyStatementsPageTitle() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(header, AutomationData.WAIT_TIME_20S);
        String headerTxt = findElementBy(header).getText().trim();
        Assert.assertTrue(headerTxt.equals(LocaleWeb.ViewStatements.statementHeader), "Statements Title is not matched");
    }

    @Override
    public void verifyBackToServicesLink() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(backToServicesLink, AutomationData.WAIT_TIME_20S);
        Assert.assertTrue(findElementBy(backToServicesLink).isDisplayed(), "Back to services link is not displayed");
    }

    @Override
    public void clickBackToServices() throws Exception {
        findElementBy(backToServicesLink).click();
    }

    @Override
    public void clickStatementsTab() throws Exception {
        findElementBy(statementTab).click();
    }

    @Override
    public void clickTradeConfirmationTab() throws Exception {
        findElementBy(tradeTab).click();
    }

    @Override
    public void selectAccountFromDropdown() throws Exception {
        Select select = new Select(findElementBy(accountDropdown));
        select.selectByIndex(1);
    }

    @Override
    public void clickFilterButton() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(filterBtn, AutomationData.WAIT_TIME_30S);
        common.scrollAndClickElement(filterBtn);
    }

    @Override
    public void verifyStatementYearOnTable() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(showingYear, AutomationData.WAIT_TIME_20S);
        String yearOnTbl = findElementBy(showingYear).getText().trim();
        Assert.assertEquals(statementYear.get(), yearOnTbl);
    }

    @Override
    public void verifyFilterHeader() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(filterHeader, AutomationData.WAIT_TIME_20S);
        String filterHeaderTxt = findElementBy(filterHeader).getText().trim();
        Assert.assertEquals(filterHeaderTxt, LocaleWeb.ViewStatements.filterHeader);
    }

    @Override
    public void selectYearFromFilter(int year) throws Exception {
        findElementBy(By.xpath("//input[@value='"+String.valueOf(year)+"']/following::label")).click();
        statementYear.set(String.valueOf(year));
        Logger.logComment("Statement year selected : "+statementYear.get());
    }

    @Override
    public void selectYearFromFilter() throws Exception {
        String year = findElementBy(By.xpath("(//label[contains(@class,'fdc-body1 radio')])[1]")).getText().trim();
        statementYear.set(year);
        common.scrollAndClickElement(By.xpath("(//label[contains(@class,'fdc-body1 radio')])[1]"));
        Logger.logComment("Statement year selected : "+statementYear.get());
    }

    @Override
    public void applyFilter() throws Exception {
        common.scrollAndClickElement(applyFilterBtn);
    }

    @Override
    public void resetFilter() throws Exception {
        common.scrollAndClickElement(resetFilterBtn);
    }

    @Override
    public void closeFilter() throws Exception {
        common.scrollAndClickElement(closeFilterBtn);
    }

    @Override
    public void verifyEStatementTable() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(eStatementTable, AutomationData.WAIT_TIME_20S);
        Assert.assertTrue(findElementBy(eStatementTable).isDisplayed(), "eStatement Table is not displayed");
    }

}

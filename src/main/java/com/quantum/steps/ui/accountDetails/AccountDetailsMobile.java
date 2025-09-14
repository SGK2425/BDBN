package com.quantum.steps.ui.accountDetails;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.List;

public class AccountDetailsMobile extends AccountDetailsBase {
    private static final By overviewTabXpath = By.xpath("//li[contains(@id,'overview-tab')]");
    public static final By dropDownTabsXpath = By.xpath(String.format("//*[contains(text() ,'%s')]", LocaleWeb.AccountDetails.overviewLabel));
    private static final By accountDetailsTab = By.xpath("//li[contains(@id,'tab-1')]");
    public static final By statementsTabLocator = By.xpath(String.format("//span[contains(text(),'%s')]//ancestor::a", LocaleWeb.AccountDetails.statementsLabel));
    private static final By rewardsTabLocator = By.xpath(String.format("//a[@aria-label='%s']//div[@class='link-inner-container']", LocaleWeb.AccountDetails.rewardsLable));
    private static final By manageCardXpath = By.xpath(String.format("//app-credit-card-quick-links//fdc-button//span[contains(text(),'%s')]", LocaleWeb.AccountDetails.managecardLabel));
    private static final By rewardsTabXpath = By.xpath(String.format("//app-credit-card-quick-links//fdc-button//span[contains(text(),'%s')]", LocaleWeb.AccountDetails.rewardsLable));
    private static final By applyFilterBtn = By.xpath(String.format("//*[contains(@class, 'side-sheet-modal-contents')]//fdc-button//button//*[contains(text(), '%s')]",LocaleWeb.ViewStatements.filterButton));
    private By resetFilterBtn = By.xpath("//h2[@id='sidesheet-header']/following::button[contains(@class,'tertiary')]");
    private static final By filterBtn = By.cssSelector("fdc-button[icon='filter'] button");
    private static final By closeFilterBtn = By.id("side-sheet-modal-close-icon");
    private static final By last14DaysTxtLoc = By.xpath("//input[@value='LAST_14_DAYS']/parent::div/label");
    private static final By filterByStatementXpath = By.xpath(String.format("//*[contains(text(),'%s')]",LocaleWeb.Filter.filterByStatementTxt));
    private static final By last30DaysTxtLoc = By.xpath("//input[@value='LAST_30_DAYS']/parent::div/label");
    private static final By filterByStatement2Xpath = By.xpath(String.format("//*[contains(text(),'%s')]",LocaleWeb.Filter.filterByStatement2Txt));
    private static final By last60DaysTxtLoc = By.xpath("//input[@value='LAST_60_DAYS']/parent::div/label");
    private static final By curentStatementCheckboxXpath = By.xpath(String.format("//*[contains(text(),'%s')]",LocaleWeb.Filter.currentStatementCheckboxTxt));
    private static final By missingDateErrorMsg1TxtLoc = By.xpath("//fdc-side-sheet-modal//*[@id='ba-txn-display-from']//*[starts-with(@id,'datepickerError')]/span");
    private static final By missingDateErrorMsg2TxtLoc = By.xpath("//fdc-side-sheet-modal//*[@id='ba-txn-display-to']//*[starts-with(@id,'datepickerError')]/span");
    private static final By inputDialogBoxXpath = By.xpath(String.format("//label[text()='%s']/parent::div//input",LocaleWeb.Filter.filterModalBASearchLabel));
    private static final By filterInputDialogBoxXpath = By.xpath("//*[@id='cc-txn-filter']//input");
    private static final By clearButtonLoc = By.xpath("//span[contains(@class,'enclosed-close')]");
    private static final By lastCustomDatesTxtLoc = By.xpath("//input[@value='CUSTOM']/parent::div/label");
    private static final By last14DaysCheckboxLoc = By.xpath("//input[@value='LAST_14_DAYS']");
    private static final By last30DaysCheckboxLoc = By.xpath("//input[@value='LAST_30_DAYS']");
    private static final By last60DaysCheckboxLoc = By.xpath("//input[@value='LAST_60_DAYS']");
    private static final By currentStatementCheckboxLoc = By.xpath("(//fdc-radio-button-group//label)[1]");

    private static final By lastCustomDatesCheckboxLoc = By.xpath("//input[@value='CUSTOM']");
    @Override
    public void selectManageCardTab() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(manageCardXpath, AutomationData.WAIT_TIME_20S);
        common.scrollAndClickElement(manageCardXpath);
    }
    private static final By accountDetailsTabXpath = By.xpath(String.format("//fdc-table-tab//*[contains(text(), '%s')]", LocaleWeb.AccountDetails.accountDetailsLabel));

    @Override
    public void waitForAccountsDetailsScreenToLoad() throws Exception {
        experienceDialog.closeExperienceDialog();
        waitForElementToPresentAndDisplayed(overviewTabXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(accountDetailsTab, AutomationData.WAIT_TIME_60S);
        clickElement(accountDetailsTabXpath);
        clickElement(transactionTab);
    }


    @Override
    public void selectStatementsTab() throws Exception {
        waitForElementToPresentAndDisplayed(dropDownTabsXpath, AutomationData.WAIT_TIME_60S);
        WebElement ele=getDriver().findElement(statementsTabLocator);
        javaScriptClick(ele); //ele.click is not working, so we have to use javaScriptClick

    }

    @Override
    public void selectOverviewTab() throws Exception {
        waitForElementToPresentAndDisplayed(dropDownTabsXpath, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(dropDownTabsXpath);
        clickElement(overviewTabXpath);
    }

    @Override
    public void selectRewardsTab() throws Exception {
        waitForElementToPresentAndDisplayed(dropDownTabsXpath, AutomationData.WAIT_TIME_60S);
        clickElement(dropDownTabsXpath);
        WebElement ele=getDriver().findElement(rewardsTabLocator);
        javaScriptClick(ele); //ele.click is not working, so we have to use javaScriptClick
    }

    @Override
    public void validateCCTableInitialFiltering() throws Exception {
        common.scrollAndClickElement(filterBtn);
        AutomationData.waitForFewSeconds();
        scrollToElement(filterInputDialogBoxXpath);
        findElementBy(filterInputDialogBoxXpath).sendKeys("Search");
        Assert.assertTrue(isElementExists(clearButtonLoc), "Clear button doesn't exist.");
    }

    @Override
    public void validateCCTableStatementDateFilters() throws Exception {
        List<WebElement> fileter=findElementsBy(By.xpath("//legend[text()='Which statement do you want to review?']/ancestor::div[@class='radio-group']//input[@type='radio']"));
        for (int i = 0; i < fileter.size(); i++) {
            fileter.get(i).click();
            AutomationData.waitForFewSeconds();
        }
    }
    @Override
    public void resetTableFilters() throws Exception {
        common.scrollAndClickElement(resetFilterBtn);
    }

    @Override
    public void validateCCTableInitialFilterWithString() throws Exception {
        common.scrollAndClickElement(filterBtn);
        AutomationData.waitForFewSeconds();
        scrollToElement(filterInputDialogBoxXpath);


    }

    @Override
    public void validateCCTableStatementDateFiltersWithFilterString() throws Exception {
        common.scrollAndClickElement(filterBtn);
        AutomationData.waitForFewSeconds();
        scrollToElement(filterInputDialogBoxXpath);
        findElementBy(filterInputDialogBoxXpath).sendKeys("Search");
        clickElement(applyFilterBtn);
    }


    @Override
    public void validateBATransactionInitialFiltering() throws Exception {
        throw new Exception("validateBATransactionInitialFiltering() Method NOT implemented by Mobile");
    }

    @Override
    public void validateBATableTransactionPeriodFilters() throws Exception {
        throw new Exception("validateBATableTransactionPeriodFilters() Method NOT implemented by Mobile");
    }

    @Override
    public void validateBATableTransactionPeriodAndTextFilters() throws Exception {
        throw new Exception("validateBATableTransactionPeriodAndTextFilters() Method NOT implemented by Mobile");
    }

    @Override
    public void checkLendingUIFilterLayout() throws Exception {
        throw new Exception("checkLendingUIFilter() Method NOT implemented by Mobile");
    }
    public static By transactionTab = By.xpath(String.format("//*[text() ='%s']",LocaleWeb.OverviewPage.transactionTabTxt));

    @Override
    public void checkBAUIFilterLayout() throws Exception {
        clickElement(transactionTab);
        common.scrollAndClickElement(filterBtn);

        //Verify the set transaction period filter in the filter transaction page

        String last14DaysTxtActual=getElementText(last14DaysTxtLoc);
        Assert.assertEquals(last14DaysTxtActual.trim(),LocaleWeb.Filter.bankAccounts14DaysTxt,"Actual Transaction period text doesn't match expected text.");
        javaScriptClick(findElementBy(last14DaysCheckboxLoc));

        String last30DaysTxtActual=getElementText(last30DaysTxtLoc);
        Assert.assertEquals(last30DaysTxtActual.trim(),LocaleWeb.Filter.bankAccounts30DaysTxt,"Actual Transaction period text doesn't match expected text.");
        javaScriptClick(findElementBy(last30DaysCheckboxLoc));

        String last60DaysTxtActual=getElementText(last60DaysTxtLoc);
        Assert.assertEquals(last60DaysTxtActual.trim(),LocaleWeb.Filter.bankAccounts60DaysTxt,"Actual Transaction period text doesn't match expected text.");
        javaScriptClick(findElementBy(last60DaysCheckboxLoc));

        String customDatesTxtActual=getElementText(lastCustomDatesTxtLoc);
        Assert.assertEquals(customDatesTxtActual.trim(),LocaleWeb.Filter.bankAccountsCustomDaysTxt,"Actual Transaction period text doesn't match expected text.");
        javaScriptClick(findElementBy(lastCustomDatesCheckboxLoc));

        //Verify the Apply filters CTA in the filter transaction page

        common.scrollAndClickElement(applyFilterBtn);

        //Verify the date picker error handling scenarios -Missing Date Entry
        String fromErrorMsgTxtActual=getElementText(missingDateErrorMsg1TxtLoc);
        Assert.assertEquals(fromErrorMsgTxtActual.trim(),LocaleWeb.Filter.bankAccountsFromErrorEmpty,"Actual Error text doesn't match expected text.");
        String toErrorMsgTxtActual=getElementText(missingDateErrorMsg2TxtLoc);
        Assert.assertEquals(toErrorMsgTxtActual.trim(),LocaleWeb.Filter.bankAccountsToErrorEmpty,"Actual Error text doesn't match expected text.");

        //Verify Clear filter by keyword
        scrollToElement(inputDialogBoxXpath);
        findElementBy(inputDialogBoxXpath).sendKeys("Search");
        Assert.assertTrue(isElementExists(clearButtonLoc), "Clear button doesn't exist.");
        //verify close button
        common.scrollAndClickElement(closeFilterBtn);
    }
    @Override
    public void checkCreditCardUIFilterLayout() throws Exception {
        clickElement(transactionTab);
        common.scrollAndClickElement(filterBtn);

        //Verify the set transaction filter in the filter transaction page

        String filterByStatement=getElementText(filterByStatementXpath);
        Assert.assertEquals(filterByStatement.trim(),LocaleWeb.Filter.filterByStatementTxt,"Text doesn't match expected text.");

        String filterByStatement2=getElementText(filterByStatement2Xpath);
        Assert.assertEquals(filterByStatement2.trim(),LocaleWeb.Filter.filterByStatement2Txt,"Text doesn't match expected text.");

        String curentStatementCheckbox=getElementText(curentStatementCheckboxXpath);
        Assert.assertEquals(curentStatementCheckbox.trim(),LocaleWeb.Filter.currentStatementCheckboxTxt,"Actual Transaction period text doesn't match expected text.");
        javaScriptClick(findElementBy(currentStatementCheckboxLoc));

        common.scrollAndClickElement(applyFilterBtn);

    }

    @Override
    public void validateLendingTableInitialFiltering() throws Exception {
        throw new Exception("validateLendingTableInitialFiltering() Method NOT implemented by Mobile");
    }

    @Override
    public void validateLendingTableStatementDateFilters() throws Exception {
        throw new Exception("validateLendingTableStatementDateFilters() Method NOT implemented by Mobile");
    }

    @Override
    public void clickAddCreditorInsuranceLinkOnAccountDetailsPage() throws Exception {
        scrollDown(5);
        waitForAnElementPresenceToBeLocatedBy(addCreditorInsuranceLink, AutomationData.WAIT_TIME_10S);
        common.scrollAndClickElement(addCreditorInsuranceLink);
    }

    @Override
    public void clickMortgageAddCreditorInsuranceLinkOnAccountDetailsPage() throws Exception {
        scrollAndFindElement(mortgageAddCreditorInsuranceLink);
        waitForAnElementPresenceToBeLocatedBy(mortgageAddCreditorInsuranceLink, AutomationData.WAIT_TIME_10S);
        clickElement(mortgageAddCreditorInsuranceLink);
    }

}

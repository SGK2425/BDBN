/**
 * Account Details WEB methods to be defined in here. Created by Vivek Gupta - 2nd March 2021
 */
package com.quantum.steps.ui.accountDetails;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.ui.globals.freddy.Filter;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Modal;
import com.quantum.steps.ui.globals.freddy.Table;
import com.quantum.steps.ui.overviewPage.OverviewPageBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;

import java.util.ArrayList;
import java.util.List;

public class AccountDetailsWeb extends AccountDetailsBase {

    private static final By overviewXpath = By.xpath("//*[contains(@id,'overview-tab') and @role='tab']");
    private static final By statementsXpath = By.xpath(String.format("//li[contains(@id,'manage-statements')]//span[contains(text(),'%s')]", LocaleWeb.AccountDetails.statementsLabel));
    private static final By rewardsTabXpath = By.xpath("//app-rewards");
    private static final By overviewTabXpath = By.xpath("//*[starts-with(@id,'overview-tab') and @role='tab']");
    private static final By statementsTabID = By.xpath("//app-view-account-statements");
    private static final By rewardsTabLocator = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.AccountDetails.rewardsLable));
    private static final By filterModal = By.xpath("//fdc-side-sheet-modal");
    private static final By filter = By.xpath("//fdc-filter");
    private static final By manageCardXpath = By.xpath(String.format("//fdc-button//span[contains(text(),'%s')]", LocaleWeb.AccountDetails.managecardLabel));

    @Override
    public void selectManageCardTab() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(manageCardXpath, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(manageCardXpath);
    }

    public static final By transactionTable = By.xpath("//app-transaction-table");

    @Override
    public void waitForAccountsDetailsScreenToLoad() throws Exception {
        boolean isDisplayed = false;
        String exceptionMessage = null;
        for (int i = 0; i < AutomationData.RE_TRY_3 && !isDisplayed; i++) {
            try {
                waitForElementToPresentAndDisplayed(overviewXpath, AutomationData.WAIT_TIME_90S);
                isDisplayed = true;
            } catch (Exception e) {
                Logger.logComment("Loading Account detail page for the " +(i+1)+ " time");
                exceptionMessage = e.getMessage();
                e.printStackTrace();
                refreshPage();
            }
        }
        if(!isDisplayed) {
            Logger.logWarning("Account Detail Page still could not load after 3 times try");
            throw new Exception(exceptionMessage);
        }
    }

    @Override
    public void selectStatementsTab() throws Exception {
        findElementByAndTime(statementsXpath,AutomationData.WAIT_TIME_30S).click();
        waitForElementToLoadBy(statementsTabID, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void selectOverviewTab() throws Exception {
        scrollToElement(overviewTabXpath);
        waitForElementToLoadBy(overviewTabXpath, AutomationData.WAIT_TIME_60S);
        findElementBy(overviewTabXpath).click();
        waitForElementToPresentAndDisplayed(OverviewPageBase.creditOverviewScreenXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void selectRewardsTab() throws Exception {
        WebElement elm = findElementByAndTime(rewardsTabLocator, AutomationData.WAIT_TIME_10S);
        elm.click();
        waitForElementToLoadBy(rewardsTabXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void validateCCTableInitialFiltering() throws Exception {
        Table t = new Table.Builder(GlobalsWeb.table)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        Modal m = new Modal(filterModal);
        String accountWithTrx = AutomationData.getDataFromExcel("actSummary", "masterCard1");
        Filter f = new Filter(accountWithTrx, filter, m, AutomationData.WAIT_TIME_20S);
        List<String> trxFromScreenField = t.getTableColumnValues(LocaleWeb.Table.dateHeaderLabel, Table.WhatTypeSort.DEFAULT, 50, AutomationData.WAIT_TIME_30S);
        if (trxFromScreenField.size() > 0) {
            f.verifyInitialCCTransactionFilter(trxFromScreenField);
        } else {
            Logger.logWarning("Table seems to be empty please check the Data");
        }
    }

    @Override
    public void validateCCTableStatementDateFilters() throws Exception {
        Table t = new Table.Builder(GlobalsWeb.table)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        Modal m = new Modal(filterModal);
        String accountWithTrx = AutomationData.getDataFromExcel("actSummary", "masterCard1");
        Filter f = new Filter(accountWithTrx, filter, m, AutomationData.WAIT_TIME_20S);
        for (int i = 0; i < f.getStatementDates().size(); i++) {
            f.applyCCTransactionTableStatementDateFilter(i);
            List<String> trxFromScreenField = t.getTableColumnValues(LocaleWeb.Table.dateHeaderLabel, Table.WhatTypeSort.DEFAULT, 50, AutomationData.WAIT_TIME_60S);
            f.verifyStatementDateFilterOnCCTransactionTable(i, trxFromScreenField);
        }
    }

    @Override
    public void resetTableFilters() throws Exception {
        Modal m = new Modal(filterModal);
        Filter f = new Filter(null, filter, m, AutomationData.WAIT_TIME_20S);
        f.resetStatementDateTransactionFilter();
    }

    @Override
    public void validateCCTableInitialFilterWithString() throws Exception {
        Table t = new Table.Builder(GlobalsWeb.table)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        Modal m = new Modal(filterModal);
        String accountWithTrx = AutomationData.getDataFromExcel("actSummary", "masterCard1");
        Filter f = new Filter(accountWithTrx, filter, m, AutomationData.WAIT_TIME_20S);
        //Apply the initial Filter String
        f.applyCCTransactionTableInitialFilterWithFilterString();
        List<String> trxFromScreenField = t.getTableColumnValues(LocaleWeb.Table.dateHeaderLabel, Table.WhatTypeSort.DEFAULT, 50, AutomationData.WAIT_TIME_30S);
        f.verifyCCTransactionTableInitialAndStringFilter(trxFromScreenField);
    }

    @Override
    public void validateCCTableStatementDateFiltersWithFilterString() throws Exception {
        Table t = new Table.Builder(GlobalsWeb.table)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        Modal m = new Modal(filterModal);
        String accountWithTrx = AutomationData.getDataFromExcel("actSummary", "masterCard1");
        Filter f = new Filter(accountWithTrx, filter, m, AutomationData.WAIT_TIME_20S);
        for (int i = 0; i < Filter.getStatementDates().size(); i++) {
            f.applyStatementDateAndStringFilterOnCCTable(i);
            List<String> trxFromScreenField = t.getTableColumnValues(LocaleWeb.Table.dateHeaderLabel, Table.WhatTypeSort.DEFAULT, 50, AutomationData.WAIT_TIME_30S);
            f.verifyStatementAndStringFilterOnCCTransactionTable(i, trxFromScreenField);
        }
    }

    @Override
    public void validateBATransactionInitialFiltering() throws Exception {
        Table t = new Table.Builder(transactionTable)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        Modal m = new Modal(filterModal);
        String accountWithTrx = AutomationData.getChequingAccount();
        List<String> trxFromScreenField = t.getTableColumnValues(LocaleWeb.Table.dateHeaderLabel, Table.WhatTypeSort.DEFAULT, 100, AutomationData.WAIT_TIME_30S);
        Filter f = new Filter(accountWithTrx, filter, m, AutomationData.WAIT_TIME_10S);
        f.verifyInitialBAFilter(trxFromScreenField);
    }

    @Override
    public void validateBATableTransactionPeriodFilters() throws Exception {
        Table t = new Table.Builder(transactionTable)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        Modal m = new Modal(filterModal);
        String accountWithTrx = AutomationData.getChequingAccount();
        Filter f = new Filter(accountWithTrx,filter, m, AutomationData.WAIT_TIME_20S);
        for (int i = 0; i < 4; i++) {
            f.applyBATransactionPeriodFilter(i);
            List<String> trxFromScreenField = new ArrayList<>();
            if (isElementExistsOnScreenBy(new ByChained(transactionTable,GlobalsWeb.tableHeader),AutomationData.WAIT_TIME_30S))
            {
                trxFromScreenField = t.getTableColumnValues(LocaleWeb.Table.dateHeaderLabel, Table.WhatTypeSort.DEFAULT, 100, AutomationData.WAIT_TIME_30S);
            }
            f.verifyBATransactionPeriodFilter(i, trxFromScreenField);
        }
    }

    @Override
    public void validateBATableTransactionPeriodAndTextFilters() throws Exception {
        Table t = new Table.Builder(transactionTable)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        Modal m = new Modal(filterModal);
        String accountWithTrx = AutomationData.getChequingAccount();
        Filter f = new Filter(accountWithTrx, filter, m, AutomationData.WAIT_TIME_30S);
        for (int i = 0; i < 4; i++) {
            f.applyBATransactionPeriodWithTextSearch(i);
            List<String> trxFromScreenField = new ArrayList<>();
            if (isElementExistsOnScreenBy(new ByChained(transactionTable,GlobalsWeb.tableHeader),AutomationData.WAIT_TIME_30S))
            {
                trxFromScreenField = t.getTableColumnValues(LocaleWeb.Table.dateHeaderLabel, Table.WhatTypeSort.DEFAULT, 100, AutomationData.WAIT_TIME_30S);
            }
            f.verifyBATransactionPeriodsWithTxt(i, trxFromScreenField);
        }
    }

    @Override
    public void checkLendingUIFilterLayout() throws Exception {
        Modal m = new Modal(filterModal);
        String accountWithTrx = AutomationData.getPersonalLineOfCreditAccount();
        Filter f = new Filter(accountWithTrx,filter,m, AutomationData.WAIT_TIME_10S);
        f.validateLendingFilterUI();
    }

    @Override
    public void checkBAUIFilterLayout() throws Exception {
        Modal m = new Modal(filterModal);
        String accountWithTrx = AutomationData.getChequingAccount();
        Filter f = new Filter(accountWithTrx,filter, m, AutomationData.WAIT_TIME_10S);
        f.validateBankAccountsFilterUI();
    }

    @Override
    public void checkCreditCardUIFilterLayout() throws Exception {
        Modal m = new Modal(filterModal);
        String accountWithTrx = AutomationData.getFirstMasterCard();
        Filter f = new Filter(accountWithTrx,filter,m, AutomationData.WAIT_TIME_20S);
        f.validateCCFilterModal();
    }

    @Override
    public void validateLendingTableInitialFiltering() throws Exception {
        Table t = new Table.Builder(GlobalsWeb.table)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        Modal m = new Modal(filterModal);
        String accountWithTrx = AutomationData.getPersonalLineOfCreditAccount();
        Filter f = new Filter(accountWithTrx, filter, m, AutomationData.WAIT_TIME_10S);
        List<String> trxFromScreenField = t.getTableColumnValues(LocaleWeb.Table.dateHeaderLabel, Table.WhatTypeSort.DEFAULT, 100, AutomationData.WAIT_TIME_30S);
        f.validateInitialLendingFilter(trxFromScreenField);
    }

    @Override
    public void validateLendingTableStatementDateFilters() throws Exception {
        Table t = new Table.Builder(GlobalsWeb.table)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        Modal m = new Modal(filterModal);
        String accountWithTrx = AutomationData.getPersonalLineOfCreditAccount();
        Filter f = new Filter(accountWithTrx, filter, m, AutomationData.WAIT_TIME_20S);
        for (int i = 0; i < Filter.getStatementDates().size(); i++) {
            f.applyLendingTableStatementDateFilter(i);
            List<String> trxFromScreenField = t.getTableColumnValues(LocaleWeb.Table.dateHeaderLabel, Table.WhatTypeSort.DEFAULT, 50, AutomationData.WAIT_TIME_30S);
            f.verifyLendingTableStatementDateFilter(i, trxFromScreenField);
        }
    }

}

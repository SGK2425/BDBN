package com.quantum.steps.ui.accountTransfers.transferActivity.transferHistory;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.ui.globals.freddy.Filter;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Modal;
import com.quantum.steps.ui.globals.freddy.Table;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

import com.quantum.steps.api.bos.accountTransfers.BOS_GetTransferHistory;
import java.math.BigDecimal;

import static com.quantum.steps.AutomationData.RE_TRY_3;
import static com.quantum.steps.AutomationData.WAIT_TIME_60S;

public class TransferHistoryWeb extends TransferHistoryBase {

    public static final By transferHistoryTableXpath = By.xpath("//app-transfer-history-tab//table[contains(@id,'fdc-table')]");
    private static final By transferHistoryTableRowXpath = By.xpath("//app-transfer-history-tab//table[contains(@id,'fdc-table')]/tbody/tr");
    private static final By filterTitleXpath = By.xpath(".//*[starts-with(@class,'filter-title')]");
    private static final By filterListXpath = By.xpath(".//*[starts-with(@class,'filter-list')]");
    private static final String filterDefaultValue = "6";

    @Override
    public void waitForTransferHistoryTableToLoad() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(transferHistoryTabXpath, AutomationData.WAIT_TIME_60S);
        scrollToElement(findElementBy(transferHistoryTabXpath));
        waitForElementToLoadBy(transferHistoryTabXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(transferHistoryTableXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(transferHistoryTableRowXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void verifyDefaultSortingForTransferHistory() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(transferHistoryTableXpath, AutomationData.WAIT_TIME_60S);
        Table t = new Table.Builder(transferHistoryTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator)
                .build();
        t.setPaginationSection(transferHistoryPaginationSectionXpath);
        t.assertDefaultSorting(LocaleWeb.AccountTransfers.dateColHdr, Table.WhatDataType.DATE, "class",
                Table.tableSortIndAttributeDsc, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void verifyTransferHistoryFilter() throws Exception {
        try {
            waitForAnElementPresenceToBeLocatedBy(transferHistoryTableRowXpath, AutomationData.WAIT_TIME_20S);
        } catch (Exception e) {
            Logger.logComment("!!!! Transfers History table empty for the selected Filter");
            return;
        }
        Table t = new Table.Builder(transferHistoryTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator)
                .build();
        t.setPaginationSection(transferHistoryPaginationSectionXpath);
        List<String> displayedDateLst = t.getTableColumnValues(LocaleWeb.AccountTransfers.dateColHdr, Table.WhatTypeSort.DEFAULT, 100, AutomationData.WAIT_TIME_60S);
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar c = Calendar.getInstance();
        Date sTodayDate = c.getTime();
        String filerMonths = "-" + getTransactionHistoryMap().get(filterValueKey);
        c.add(Calendar.MONTH, Integer.parseInt(filerMonths));
        Date earliestFilterDate = c.getTime();
        for (String sDate : displayedDateLst) {
            Logger.logComment(String.format("Checking '%s' Date in Range '%s' to '%s' ", sDate, common.getShortDateFormat(earliestFilterDate), common.getShortDateFormat(sTodayDate)));
            Date displayedDate = Date.from(common.getDateFromShortDateString(sDate).atStartOfDay(AutomationData.DefaultTimeZoneId).toInstant());
            // displayDate has zero  Time and it needs to be consistent
            Assert.assertTrue(displayedDate.compareTo(common.getZeroTime(earliestFilterDate)) >= 0, String.format(
                    "Actual Date '%s' is before than expected Range start date '%s'", sDate, common.getShortDateFormat(earliestFilterDate)));
            Assert.assertTrue(displayedDate.compareTo(sTodayDate) <= 0, String.format(
                    "Actual Date '%s' is greater than expected Range end date '%s'", sDate, common.getShortDateFormat(sTodayDate)));
        }
    }

    @Override
    public void verifyDefaultTransferHistoryFilter() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(transferHistoryTableRowXpath, AutomationData.WAIT_TIME_60S);
        Table t = new Table.Builder(transferHistoryTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator)
                .build();
        String filterSelected = findElementBy(GlobalsWeb.filter).findElement(filterListXpath).getAttribute("innerText");
        String filterTitle = findElementBy(GlobalsWeb.filter).findElement(filterTitleXpath).getAttribute("innerText");
        Assert.assertEquals(filterTitle, LocaleWeb.AccountTransfers.filterTitle, String.format(
                "Selected Value '%s' is not same as Expected Value '%s'", filterTitle, LocaleWeb.AccountTransfers.filterTitle));
        String expectedFilterTxt = String.format(LocaleWeb.AccountTransfers.filterText, filterDefaultValue);
        Assert.assertEquals(filterSelected, expectedFilterTxt, String.format(
                "Selected Value '%s' is not same as Expected Value '%s'", filterSelected, expectedFilterTxt));
        List<String> displayedDateLst = t.getTableColumnValues(LocaleWeb.AccountTransfers.dateColHdr, Table.WhatTypeSort.DEFAULT, 100, AutomationData.WAIT_TIME_60S);
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar c = Calendar.getInstance();
        Date sTodayDate = c.getTime();
        String filerMonths = String.format("-%s", filterDefaultValue);
        c.add(Calendar.MONTH, Integer.parseInt(filerMonths));
        Date earliestFilterDate = c.getTime();
        for (String sDate : displayedDateLst) {
            Logger.logComment(String.format("Checking '%s' Date in Range '%s' to '%s' ", sDate, common.getShortDateFormat(earliestFilterDate), common.getShortDateFormat(sTodayDate)));
            Date displayedDate = Date.from(common.getDateFromShortDateString(sDate).atStartOfDay(AutomationData.DefaultTimeZoneId).toInstant());
            Assert.assertTrue(displayedDate.compareTo(common.getZeroTime(earliestFilterDate)) >= 0, String.format(
                    "Actual Date '%s' is before than expected Range start date '%s'", sDate, common.getShortDateFormat(earliestFilterDate)));
            Assert.assertTrue(displayedDate.compareTo(sTodayDate) <= 0, String.format(
                    "Actual Date '%s' is greater than expected Range end date '%s'", sDate, common.getShortDateFormat(sTodayDate)));
        }

    }

    @Override
    public void verifyColumnsTransferHistoryTable() throws Exception {
        Table t = new Table.Builder(transferHistoryTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator)
                .build();
        t.setPaginationSection(transferHistoryPaginationSectionXpath);
        ArrayList<String> columnsList = new ArrayList<>(Collections.emptyList());
        columnsList.add(LocaleWeb.AccountTransfers.toColHdr);
        columnsList.add(LocaleWeb.AccountTransfers.fromColHdr);
        columnsList.add(LocaleWeb.AccountTransfers.amtColHdr);
        columnsList.add(LocaleWeb.AccountTransfers.dateColHdr);
        columnsList.add(LocaleWeb.AccountTransfers.typeColHdr);
        columnsList.add(LocaleWeb.AccountTransfers.refNumColHdr);
        for (String column : columnsList) {
            int colIndex = t.getColumnIndexFromHeader(column);
            Logger.logComment(String.format("Verifying '%s' column presence", column));
            Assert.assertTrue(colIndex >= 0, String.format("'%s' column expected in the Transfer History Table not found", column));
        }
    }

    @Override
    public void navigateToTransferHistAndRetryToLoad() throws Exception {
        boolean tableRowFound = false;
        for (int i = 0; i < RE_TRY_3; i++) {
            try {
                subHeader.clickOnAccountTransfersLink();
                makeATransfer.waitForAccountTransfersToLoad();
                makeATransfer.clickOnTransferActivityTab();
                transferHistory.waitForTransferHistoryToLoad();
                scrollToElement(findElementBy(transferHistoryTabXpath));
                waitForElementToLoadBy(transferHistoryTabXpath, AutomationData.WAIT_TIME_60S);
                waitForAnElementPresenceToBeLocatedBy(transferHistoryTableXpath, AutomationData.WAIT_TIME_60S);
                waitForAnElementPresenceToBeLocatedBy(transferHistoryTableRowXpath, AutomationData.WAIT_TIME_10S);
                List<WebElement> tableElements = findElementsBy(transferHistoryTableRowXpath);
                if (tableElements.size() > 0) {
                    Logger.logComment(String.format("Found Element by locator '%s'", transferHistoryTableRowXpath));
                    tableRowFound = true;
                    break;
                } else {
                    Logger.logWarning(String.format("Element '%s' NOT displayed on screen, will retry", transferHistoryTableRowXpath));
                    accountSummary.goToAccountSummaryScreen();
                }
            } catch (Exception e) {
                Logger.logWarning(String.format("Element '%s' NOT displayed on screen, will retry", transferHistoryTableRowXpath));
                accountSummary.goToAccountSummaryScreen();
            }
        }
        if (!tableRowFound) {
            throw new Exception(String.format("Element '%s' did not loaded after retrying '%s' attempts, throwing an exception", transferHistoryTableRowXpath, RE_TRY_3));
        }
    }

    @Override
    public void searchAndVerifyDetailsOnTransferHistory() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(transferHistoryTableXpath, AutomationData.WAIT_TIME_60S);
        Table t = new Table.Builder(transferHistoryTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator)
                .build();
        t.setPaginationSection(transferHistoryPaginationSectionXpath);
        return;
        //TODO: Add implementation for random search and validation of Details page for Desktop
    }

    @Override
    public boolean isDetailsPageVerified(String fromAccount, String toAccount, String transferDate, String amount, String type, String refNumber) throws Exception {
        //TODO: Once Desktop implementation is done, revisit the below method and add code for Desktop
        Logger.logComment("Transfer Details page yet to be implemented for Desktop");
        return false;
    }

    @Override
    public void selectMonthsFilterDropDown(String sValueToSelect) throws Exception {
        waitForAnElementPresenceToBeLocatedBy(transferHistoryTableRowXpath, AutomationData.WAIT_TIME_60S);
        Modal m = new Modal(GlobalsWeb.filterModal);
        Filter f = new Filter("", GlobalsWeb.filter, m, AutomationData.WAIT_TIME_20S);
        WebElement filterButton = findElementBy(GlobalsWeb.filter).findElement(GlobalsWeb.button);
        scrollToElement(filterButton);
        filterButton.click();
        waitForElementToPresentAndDisplayed(GlobalsWeb.filterModal, WAIT_TIME_60S);
        f.selectRadioButtonFromFilterModal(sValueToSelect);
        f.applyFilterModal();
        String filterSelected = findElementBy(GlobalsWeb.filter).findElement(filterListXpath).getAttribute("innerText");
        String filterTitle = findElementBy(GlobalsWeb.filter).findElement(filterTitleXpath).getAttribute("innerText");
        Assert.assertEquals(filterTitle, LocaleWeb.AccountTransfers.filterTitle, String.format(
                "Selected Value '%s' is not same as Expected Value '%s'", filterTitle, LocaleWeb.AccountTransfers.filterTitle));
        String expectedFilterTxt = String.format(LocaleWeb.AccountTransfers.filterText, sValueToSelect);
        if (sValueToSelect.equals("1")) {
            expectedFilterTxt = LocaleWeb.AccountTransfers.lastMonthFilterText;
        }
        Assert.assertEquals(filterSelected, expectedFilterTxt, String.format(
                "Selected Value '%s' is not same as Expected Value '%s'", filterSelected, expectedFilterTxt));
        ConcurrentHashMap<String, String> transactionHistoryMap = getTransactionHistoryMap();
        transactionHistoryMap.put(filterValueKey, sValueToSelect);
        setTransactionHistoryMap(transactionHistoryMap);
    }

    @Override
    public void resetTransferHistoryFilter() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(transferHistoryTableRowXpath, AutomationData.WAIT_TIME_60S);
        Modal m = new Modal(GlobalsWeb.filterModal);
        Filter f = new Filter("", GlobalsWeb.filter,m, AutomationData.WAIT_TIME_20S);
        WebElement filterButton = findElementBy(GlobalsWeb.filter).findElement(GlobalsWeb.button);
        scrollToElement(filterButton);
        filterButton.click();
        waitForElementToPresentAndDisplayed(GlobalsWeb.filterModal, WAIT_TIME_60S);
        f.resetFilterModal();
        f.applyFilterModal();
        String filterSelected = findElementBy(GlobalsWeb.filter).findElement(filterListXpath).getAttribute("innerText");
        String filterTitle = findElementBy(GlobalsWeb.filter).findElement(filterTitleXpath).getAttribute("innerText");
        Assert.assertEquals(filterTitle, LocaleWeb.AccountTransfers.filterTitle, String.format(
                "Selected Value '%s' is not same as Expected Value '%s'", filterTitle, LocaleWeb.AccountTransfers.filterTitle));
        String expectedFilterTxt = String.format(LocaleWeb.AccountTransfers.filterText, filterDefaultValue);
        Assert.assertEquals(filterSelected, expectedFilterTxt, String.format(
                "Selected Value '%s' is not same as Expected Value '%s'", filterSelected, expectedFilterTxt));
        ConcurrentHashMap<String, String> transactionHistoryMap = getTransactionHistoryMap();
        transactionHistoryMap.put(filterValueKey, filterDefaultValue);
        setTransactionHistoryMap(transactionHistoryMap);
    }

    @Override
    public void searchAndVerifyDetailsInvalidReferenceNumberOnTransferHistory() throws Exception {
        Map<Object, Object> invalidTransaction = BOS_GetTransferHistory.getSysTransferHistoryTransaction();
        Table t = new Table.Builder(transferHistoryTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator)
                .build();
        List<String> listOfValuesToSearch = new LinkedList<>();
        String transferDate = common.getShortDateFormat(common.getDate(common.getDateFromAPIString((String) invalidTransaction.get("transferDate"))));
        String amount = common.getCurrencyFormat(new BigDecimal((String) invalidTransaction.get("transferAmount")));
        String accountNumberTo = (String) invalidTransaction.get("toAccountName");
        String toAccountNumber = (String) invalidTransaction.get("toAccountNumber");
        //Taking the last 4 Characters
        toAccountNumber = getLast4Characters(toAccountNumber);
        accountNumberTo = String.format("%s (%s)", accountNumberTo.replaceAll(toAccountNumber, "").trim(), toAccountNumber);
        listOfValuesToSearch.add(accountNumberTo.trim());
        String accountNumberFrom = (String) invalidTransaction.get("fromAccountName");
        String fromAccountNumber = (String) invalidTransaction.get("fromAccountNumber");
        //Taking the last 4 Characters
        fromAccountNumber = getLast4Characters(fromAccountNumber);
        accountNumberFrom = String.format("%s (%s)", accountNumberFrom.replaceAll(fromAccountNumber, "").trim(), fromAccountNumber);
        listOfValuesToSearch.add(String.format("%s %s", LocaleWeb.AccountTransfers.fromColHdr, accountNumberFrom));
        listOfValuesToSearch.add(amount);
        Logger.logComment("Searching for values: " + listOfValuesToSearch);
        Assert.assertTrue(makeATransfer.isDetailsPageVerified(),"Details page not matching the expected values");
    }
}
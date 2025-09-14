package com.quantum.steps.ui.billPayment.paymentActivities.upcomingPayments;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.transactions.BillPaymentTransactions;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Table;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

import static com.quantum.steps.AutomationData.RE_TRY_3;
import static com.quantum.steps.AutomationData.RE_TRY_5;

public class UpcomingPaymentWeb extends UpcomingPaymentBase {

    public static final By upcomingPaymentTabXpath = By.xpath("//*[starts-with(@id,'1-content')]");
    public static final By upcomingPaymentsTableXpath = By.xpath("//app-scheduled-history//table[contains(@id,'fdc-table')]");
    private static final By upcomingPaymentsTableRowXpath = By.xpath("//app-scheduled-history//table[contains(@id,'fdc-table')]/tbody/tr");


    @Override
    public void navigateToUpcomingPaymentsTableAndRetryToLoad() throws Exception {
        boolean tableRowFound = false;
        for (int i = 0; i < RE_TRY_5; i++) {
            try {
                subHeader.clickOnBillPaymentsLink();
                makeAPayment.clickOnPaymentActivityTab();
                makeAPayment.verifyPaymentActivityTab();
                waitForElementToPresentAndDisplayed(upcomingPaymentTabXpath, AutomationData.WAIT_TIME_60S);
                upcomingPayment.clickOnUpcomingPaymentsTab();
                waitForAnElementPresenceToBeLocatedBy(upcomingPaymentsTableXpath, AutomationData.WAIT_TIME_60S);
                waitForAnElementPresenceToBeLocatedBy(upcomingPaymentsTableRowXpath, AutomationData.WAIT_TIME_10S);
                List<WebElement> tableElements = findElementsBy(upcomingPaymentsTableRowXpath);
                if (tableElements.size() > 0) {
                    Logger.logComment(String.format("Found Element by locator '%s'", upcomingPaymentsTableRowXpath));
                    tableRowFound = true;
                    break;
                } else {
                    Logger.logWarning(String.format("Element '%s' NOT displayed on screen, will retry", upcomingPaymentsTableRowXpath));
                    accountSummary.goToAccountSummaryScreen();
                }
            } catch (Exception e) {
                Logger.logWarning(String.format("Element '%s' NOT displayed on screen, will retry", upcomingPaymentsTableRowXpath));
                accountSummary.goToAccountSummaryScreen();
            }
        }
        if (!tableRowFound) {
            throw new Exception(String.format("Element '%s' did not loaded after retrying '%s' attempts, throwing an exception", upcomingPaymentsTableRowXpath, RE_TRY_3));
        }
    }

    @Override
    public void clickOnUpcomingPaymentsTab() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(upcomingPaymentTabXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(upcomingPaymentTabXpath, AutomationData.WAIT_TIME_60S);
        findElementBy(upcomingPaymentTabXpath).click();
    }

    @Override
    public void verifyColumnsUpcomingPaymentsTable() throws Exception {
        waitForElementToPresentAndDisplayed(upcomingPaymentsTableXpath, AutomationData.WAIT_TIME_60S);
        Thread.sleep(5000);
        waitForAnElementPresenceToBeLocatedBy(upcomingPaymentsTableRowXpath, AutomationData.WAIT_TIME_60S);
        Table t = new Table.Builder(upcomingPaymentsTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(upcomingPaymentsPaginationSectionXpath);
        ArrayList<String> columnsList = new ArrayList<>(Collections.emptyList());
        columnsList.add(LocaleWeb.BillPayments.nextPaymentColHdr);
        columnsList.add(LocaleWeb.BillPayments.payeeColHdr);
        columnsList.add(LocaleWeb.BillPayments.fromColHdr);
        columnsList.add(LocaleWeb.BillPayments.amountColHdr);
        columnsList.add(LocaleWeb.BillPayments.frequencyColHdr);
        columnsList.add(LocaleWeb.BillPayments.manageColHdr);
        for (String column : columnsList) {
            int colIndex = t.getColumnIndexFromHeader(column);
            Logger.logComment(String.format("Verifying '%s' column presence", column));
            Assert.assertTrue(colIndex >= 0, String.format("'%s' column expected in the Upcoming Payments Table not found", column));
        }
    }

    @Override
    public void verifyDefaultSortingForUpcomingPaymentsTable() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(upcomingPaymentsTableXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(upcomingPaymentsTableRowXpath, AutomationData.WAIT_TIME_60S);
        Table t = new Table.Builder(upcomingPaymentsTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(upcomingPaymentsPaginationSectionXpath);
        Logger.logComment("Verifying Default Sorting on col: " + LocaleWeb.BillPayments.nextPaymentColHdr);
        t.assertDefaultSorting(LocaleWeb.BillPayments.nextPaymentColHdr, Table.WhatDataType.DATE, Table.WhatTypeSort.ASCENDING, "class",
                Table.tableSortIndAttributeAsc, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void verifyScheduledPaymentList() throws Exception {
        Table t = new Table.Builder(UpcomingPaymentWeb.upcomingPaymentsTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(upcomingPaymentsPaginationSectionXpath);
        //Expected Data Map
        Logger.logComment("Calling the BOS API to get Upcoming Payment List");
        List<Map<String, String>> expRowValueMapLst = bosGetUpcomingPayments();
        if (expRowValueMapLst.size() == 0) {
            return;
        } else {
            waitForAnElementPresenceToBeLocatedBy(UpcomingPaymentWeb.upcomingPaymentsTableRowXpath, AutomationData.WAIT_TIME_60S);
        }
        Map<Integer, Map<String, String>> actualTableData = t.getTableData(50);
        Assert.assertEquals(expRowValueMapLst.size(), actualTableData.size(), String.format("'%s' API Count not matching in the Actual Table Count '%s'", expRowValueMapLst.size(), actualTableData.size()));
        for (Map expRowValueMap : expRowValueMapLst) {
            boolean valueFound = false;
            //Matching the Value in the Table
            Logger.logComment(String.format("Verifying '%s'", expRowValueMap.toString()));
            for (Map.Entry<Integer, Map<String, String>> entry : actualTableData.entrySet()) {
                //Details Column in Table need not be compared as it is Txt that is always same
                entry.getValue().remove(LocaleWeb.BillPayments.manageColHdr);
                if (entry.getValue().equals(expRowValueMap)) {
                    valueFound = true;
                    //Once a occurrence if found remove that value from Table Map.
                    actualTableData.remove(entry.getKey());
                    break;
                }
            }
            //Making sure value is found
            Assert.assertTrue(valueFound, String.format("'%s' Value not found in the Actual Table", expRowValueMap));
        }
    }
    @Override
    public void searchAndClickOnDetailsForUpcomingBillPayments(String referenceNumber) throws Exception {
        waitForAnElementPresenceToBeLocatedBy(UpcomingPaymentWeb.upcomingPaymentsTableXpath, AutomationData.WAIT_TIME_90S);
        waitForAnElementPresenceToBeLocatedBy(UpcomingPaymentWeb.upcomingPaymentsTableRowXpath, AutomationData.WAIT_TIME_90S);
        Table t = new Table.Builder(UpcomingPaymentWeb.upcomingPaymentsTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(upcomingPaymentsPaginationSectionXpath);
        JSONObject transaction = billPay.getTransactionForConfirmationNumber(referenceNumber);
        ConcurrentHashMap<String, String> valueToSearch = new ConcurrentHashMap<>();
        valueToSearch.put(LocaleWeb.BillPayments.nextPaymentColHdr, common.getShortDateFormat(common.getDate(billPay.getPaymentDateFromTransaction(transaction))));
        valueToSearch.put(LocaleWeb.BillPayments.amountColHdr, common.currencyFormatter(common.parseAmount(billPay.getBillPaymentAmountFromTransaction(transaction), Locale.CANADA)));
        valueToSearch.put(LocaleWeb.BillPayments.payeeColHdr, billPay.getToPayeeNameFromTransaction(transaction));
        valueToSearch.put(LocaleWeb.BillPayments.frequencyColHdr, billPay.getPaymentFrequencyFromTransaction(transaction));
        //Taking the last 4 Characters
        String accountNumberFrom = billPay.getFromAccountFromTransaction(transaction);
        accountNumberFrom = accountNumberFrom.replaceAll("[^0-9]", "");
        accountNumberFrom = getLast4Characters(accountNumberFrom);
        valueToSearch.put(LocaleWeb.BillPayments.fromColHdr, accountNumberFrom);
        int rowNumberToClick = t.searchTableFirstPageAndGetRowNumber(valueToSearch);
        Assert.assertTrue(rowNumberToClick > 0, String.format("'%s' Search record not found in the table", valueToSearch));
        Map<String, WebElement> expectedHdrWebElemMap = t.getTableRowElements(rowNumberToClick);
        //Getting the From Account Full Name
        //Column Data is split in Multiple P tags
        scrollToElement(expectedHdrWebElemMap.get(LocaleWeb.BillPayments.fromColHdr.toLowerCase()));
        List<WebElement> colChildren = expectedHdrWebElemMap.get(LocaleWeb.BillPayments.fromColHdr.toLowerCase()).findElements(By.xpath(".//p"));
        StringBuilder colValues = new StringBuilder();
        for (WebElement child : colChildren) {
            colValues.append(" ").append(child.getAttribute("innerText"));
        }
        Logger.logComment(String.format("Data going in the object for Full Name '%s' ", colValues.toString().trim()));
        billPay.updateFromAccountFullNameOfTransaction(referenceNumber, colValues.toString());
        //Details Link
        expectedHdrWebElemMap.get(LocaleWeb.BillPayments.manageColHdr.toLowerCase()).findElement(By.xpath(".//a")).click();
    }

    @Override
    public void verifyCancelledUpcomingPaymentIsNotSeen(String referenceNumber) throws Exception {
        try {
            waitForAnElementPresenceToBeLocatedBy(UpcomingPaymentWeb.upcomingPaymentsTableRowXpath, AutomationData.WAIT_TIME_10S);
        } catch (Exception e) {
            billPay.updateStatusOfTransaction(referenceNumber, BillPaymentTransactions.TransactionStatus.CANCELLED.toString());
            Logger.logComment("!!!!Upcoming payments table may be empty after deleting last record");
            return;
        }
        waitForAnElementPresenceToBeLocatedBy(UpcomingPaymentWeb.upcomingPaymentsTableXpath, AutomationData.WAIT_TIME_60S);
        Table t = new Table.Builder(UpcomingPaymentWeb.upcomingPaymentsTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(upcomingPaymentsPaginationSectionXpath);
        JSONObject transaction = billPay.getTransactionForConfirmationNumber(referenceNumber);
        ConcurrentHashMap<String, String> valueToSearch = new ConcurrentHashMap<>();
        valueToSearch.put(LocaleWeb.BillPayments.nextPaymentColHdr, common.getShortDateFormat(common.getDate(billPay.getPaymentDateFromTransaction(transaction))));
        valueToSearch.put(LocaleWeb.BillPayments.amountColHdr, common.currencyFormatter(common.parseAmount(billPay.getBillPaymentAmountFromTransaction(transaction), Locale.CANADA)));
        valueToSearch.put(LocaleWeb.BillPayments.payeeColHdr, billPay.getToPayeeNameFromTransaction(transaction));
        valueToSearch.put(LocaleWeb.BillPayments.frequencyColHdr, billPay.getPaymentFrequencyFromTransaction(transaction));
        String accountNumberFrom = billPay.getFromAccountFromTransaction(transaction);
        accountNumberFrom = accountNumberFrom.replaceAll("[^0-9]", "");
        accountNumberFrom = getLast4Characters(accountNumberFrom);
        valueToSearch.put(LocaleWeb.BillPayments.fromColHdr, accountNumberFrom);
        int rowNumberToClick = t.searchTableFirstPageAndGetRowNumber(valueToSearch);
        Assert.assertEquals(rowNumberToClick, 0, "Search record is found in the table, when not expected");
        billPay.updateStatusOfTransaction(referenceNumber, BillPaymentTransactions.TransactionStatus.CANCELLED.toString());
    }
}
package com.quantum.steps.ui.emt.history.moneyYouSent;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Table;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class MoneyYouSentWeb extends MoneyYouSentBase {

    public static final By moneyYouSentTableXpath = By.xpath("//app-emt-history-send//table[contains(@id,'fdc-table')]");
    public static final By moneyYouSentTableRowXpath = By.xpath("//app-emt-history-send//table[contains(@id,'fdc-table')]/tbody/tr");
    static final By uiTransactionStatus = By.xpath("//tbody//td[4]//span[contains(@class, 'primary-text')]");

    @Override
    public void searchMoneyYouSentDetailsAndOpenDetails() throws Exception {
        int rowNumberToClick = searchAndVerifyDetailsOnMoneyYouSent(false);
        Assert.assertTrue(rowNumberToClick > 0, "Searched record not found on the table");
        Logger.logComment(String.format("Row Num to click: '%s'", rowNumberToClick));
        Table t = new Table.Builder(moneyYouSentTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(moneyYouSentPaginationSectionXpath);
        Map<String, WebElement> expectedHdrWebElemMap = t.getTableRowElements(rowNumberToClick);
        expectedHdrWebElemMap.get(LocaleWeb.ETransfer.contactLabel.toLowerCase()).findElement(By.xpath(".//a")).click();
        waitForAnElementPresenceToBeLocatedBy(new ByChained(moneySentDetailsPageXpath, detailsPageContentXpath), AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(moneySentDetailsPageXpath, cancelRequestButtonXpath), AutomationData.WAIT_TIME_60S);
    }

    @Override
    public int searchAndVerifyDetailsOnMoneyYouSent(boolean autoDepositTransaction) throws Exception {
        waitForAnElementPresenceToBeLocatedBy(moneyYouSentTableXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(moneyYouSentTableRowXpath, AutomationData.WAIT_TIME_60S);

        // Build table component
        Table t = new Table.Builder(moneyYouSentTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(moneyYouSentPaginationSectionXpath);

        // Get pending money Transfers from transaction object
        int count = moneyTransfer.getCountOfPendingMoneyTransfers();

        // Loop through Pending transactions from transaction object
        for (int i = 0; i < count; i++) {
            JSONObject transaction = moneyTransfer.getPendingTransaction(i);
            String expectedDate = transaction.get(moneyTransfer.getMoneyTransferDateKey()).toString();
            String expectedAmount = transaction.get(moneyTransfer.getAmountKey()).toString().replace("$", "");
            String confirmationNumber = transaction.get(moneyTransfer.getConfirmationKey()).toString();
            expectedAmount = common.getCurrencyFormat(new BigDecimal(expectedAmount));

            ConcurrentHashMap<String, String> valueToSearch = new ConcurrentHashMap<>();
            valueToSearch.put(LocaleWeb.ETransfer.dateLabel, expectedDate);
            valueToSearch.put(LocaleWeb.ETransfer.contactLabel, transaction.get(moneyTransfer.getContactNameKey()).toString());
            valueToSearch.put(LocaleWeb.ETransfer.amountLabel, expectedAmount);
            Logger.logComment(String.format("Searching for Money sent Table with following parameters: '%s'", valueToSearch));

            // Get Rows that match values of transactions we are interested in
            List<Integer> rowNumbersToClick = t.searchTableGetAllRowNumbers(valueToSearch);
            Assert.assertTrue(rowNumbersToClick.size() > 0, String.format("No rows matching the record found '%s'", valueToSearch));

            // Loop through each matched row to identify exact transaction. Confirmation Number is unique for each transaction, so we can match based on confirmation number.
            for (Integer rowNumber : rowNumbersToClick) {
                Map<String, WebElement> expectedHdrWebElemMap = t.getTableRowElements(rowNumber);
                WebElement rowContactToClick = expectedHdrWebElemMap.get(LocaleWeb.ETransfer.contactLabel.toLowerCase());
                WebElement rowTransactionStatus = expectedHdrWebElemMap.get(LocaleWeb.ETransfer.statusLabel.toLowerCase());
                String transactionStatus = rowTransactionStatus.findElement(uiTransactionStatus).getAttribute("innerText").trim();

                // Select each matched transaction and get its confirmation number from details screen.
                boolean matchingConfirmationNumber = emtHistory.clickOnContactAndCheckConfirmationNumberOnDetails(rowContactToClick, confirmationNumber, moneySentDetailsPageXpath);
                if (matchingConfirmationNumber) {
                    // Verify Details Page if confirmation number matches.
                    verifyMoneySentDetails(confirmationNumber, transactionStatus, autoDepositTransaction);
                    Logger.logComment(String.format("'%s' confirmation number found on Money Sent", confirmationNumber));
                    moneyYouRequested.clickOnETransferHistoryBreadCrumbLink();
                    return rowNumber;
                } else {
                    // Back from details page in case transaction is not matching confirmation number
                    moneyYouRequested.clickOnETransferHistoryBreadCrumbLink();
                }
            }
        }
        return -1;
    }

    @Override
    public void moneyYouSentSearchListAndClickCancel() throws Exception {
        int rowNumberToClick = searchAndVerifyDetailsOnMoneyYouSent(false);
        Assert.assertTrue(rowNumberToClick >= 0, "Searched record not found on the table");
        Logger.logComment(String.format("Row Num to click: '%s'", rowNumberToClick));
        Table t = new Table.Builder(moneyYouSentTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(moneyYouSentPaginationSectionXpath);
        Map<String, WebElement> expectedHdrWebElemMap = t.getTableRowElements(rowNumberToClick);
        String transactionStatus = expectedHdrWebElemMap.get(LocaleWeb.ETransfer.statusLabel.toLowerCase()).findElement(uiTransactionStatus).getAttribute("innerText").trim();
        if (!transactionStatus.equalsIgnoreCase(LocaleWeb.ETransfer.cancelled)) {
            expectedHdrWebElemMap.get(LocaleWeb.ETransfer.statusLabel.toLowerCase()).findElement(By.xpath(String.format(".//*[contains(@aria-label,'%s')]", LocaleWeb.EMTHistory.cancelButtonLabel))).click();
        }
    }

    @Override
    public void moneyYouSentSearchListAndClickSendReminder() throws Exception {
        int rowNumberToClick = searchAndVerifyDetailsOnMoneyYouSent(false);
        Assert.assertTrue(rowNumberToClick >= 0, "Searched record not found on the table");
        Logger.logComment(String.format("Row Num to click: '%s'", rowNumberToClick));
        Table t = new Table.Builder(moneyYouSentTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(moneyYouSentPaginationSectionXpath);
        Map<String, WebElement> expectedHdrWebElemMap = t.getTableRowElements(rowNumberToClick);
        String transactionStatus = expectedHdrWebElemMap.get(LocaleWeb.ETransfer.statusLabel.toLowerCase()).findElement(uiTransactionStatus).getAttribute("innerText").trim();
        if (!transactionStatus.equalsIgnoreCase(LocaleWeb.ETransfer.cancelled)) {
            expectedHdrWebElemMap.get(LocaleWeb.ETransfer.statusLabel.toLowerCase()).findElement(By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.SendMoney.sendReminderLabel))).click();
        }
    }

    @Override
    public void verifyColumnsMoneyYouSentTable() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(dateHeadingColumnXpath, AutomationData.WAIT_TIME_60S);
        Table t = new Table.Builder(moneyYouSentTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        ArrayList<String> columnsList = new ArrayList<>(Collections.emptyList());
        columnsList.add(LocaleWeb.ETransfer.dateLabel);
        columnsList.add(LocaleWeb.ETransfer.contactLabel);
        columnsList.add(LocaleWeb.ETransfer.amountLabel);
        columnsList.add(LocaleWeb.ETransfer.statusLabel);
        for (String column : columnsList) {
            int colIndex = t.getColumnIndexFromHeader(column);
            Logger.logComment(String.format("Verifying '%s' column presence", column));
            Assert.assertTrue(colIndex >= 0, String.format("'%s' column expected in the Money You Sent Table not found", column));
        }
    }

    @Override
    public void verifyDefaultSortingForMoneyYouSentTable() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(moneyYouSentTableXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(moneyYouSentTableRowXpath, AutomationData.WAIT_TIME_60S);
        Table t = new Table.Builder(moneyYouSentTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(moneyYouSentPaginationSectionXpath);
        t.assertDefaultSorting(LocaleWeb.ETransfer.dateLabel, Table.WhatDataType.DATE, "class",
                Table.tableSortIndAttributeDsc, AutomationData.WAIT_TIME_20S);
    }
}
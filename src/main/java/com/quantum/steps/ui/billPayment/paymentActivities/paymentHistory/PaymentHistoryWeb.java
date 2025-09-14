package com.quantum.steps.ui.billPayment.paymentActivities.paymentHistory;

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

public class PaymentHistoryWeb extends PaymentHistoryBase {

    public static final By paymentHistoryTableXpath = By.xpath("//app-bill-pay-history//table[contains(@id,'fdc-table')]");
    public static final By paymentHistoryTableRowXpath = By.xpath("//app-bill-pay-history//table[contains(@id,'fdc-table')]/tbody/tr");

    public static final  By paymentHistoryTableRows = By.xpath("//tr[starts-with(@class,'table-row')]");

    @Override
    public void verifyColumnsPaymentHistoryTable() throws Exception {
        Table t = new Table.Builder(paymentHistoryTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        ArrayList<String> columnsList = new ArrayList<>(Collections.emptyList());
        columnsList.add(LocaleWeb.BillPayments.payeeColHdr);
        columnsList.add(LocaleWeb.BillPayments.amountColHdr);
        columnsList.add(LocaleWeb.BillPayments.dateColHdr);
        columnsList.add(LocaleWeb.BillPayments.typeColHdr);
        columnsList.add(LocaleWeb.BillPayments.statusColHdr);
        for (String column : columnsList) {
            int colIndex = t.getColumnIndexFromHeader(column);
            Logger.logComment(String.format("Verifying '%s' column presence", column));
            Assert.assertTrue(colIndex >= 0, String.format("'%s' column expected in the Payment History Table not found", column));
        }
    }

    @Override
    public void verifyDefaultSortingForPaymentHistory() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(paymentHistoryTableXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(paymentHistoryTableRowXpath, AutomationData.WAIT_TIME_60S);
        Table t = new Table.Builder(paymentHistoryTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(paymentHistoryPaginationSectionXpath);
        t.assertDefaultSorting(LocaleWeb.BillPayments.dateColHdr, Table.WhatDataType.DATE, "class",
                Table.tableSortIndAttributeDsc, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void navigateToPaymentHistoryTableAndRetryToLoad() throws Exception {
        boolean tableRowFound = false;
        for (int i = 0; i < RE_TRY_3; i++) {
            try {
                subHeader.clickOnBillPaymentsLink();
                makeAPayment.clickOnPaymentActivityTab();
                makeAPayment.verifyPaymentActivityTab();
                waitForAnElementPresenceToBeLocatedBy(paymentHistoryTableXpath, AutomationData.WAIT_TIME_60S);
                waitForAnElementPresenceToBeLocatedBy(paymentHistoryTableRowXpath, AutomationData.WAIT_TIME_10S);
                List<WebElement> tableElements = findElementsBy(paymentHistoryTableRowXpath);
                if (tableElements.size() > 0) {
                    Logger.logComment(String.format("Found Element by locator '%s'", paymentHistoryTableRowXpath));
                    tableRowFound = true;
                    break;
                } else {
                    Logger.logWarning(String.format("Element '%s' NOT displayed on screen, will retry", paymentHistoryTableRowXpath));
                    accountSummary.goToAccountSummaryScreen();
                }
            } catch (Exception e) {
                Logger.logWarning(String.format("Element '%s' NOT displayed on screen, will retry", paymentHistoryTableRowXpath));
                accountSummary.goToAccountSummaryScreen();
            }
        }
        if (!tableRowFound) {
            throw new Exception(String.format("Element '%s' did not loaded after retrying '%s' attempts, throwing an exception", paymentHistoryTableRowXpath, RE_TRY_3));
        }
    }

    @Override
    public void searchAndClickOnCancelForBillPaymentTrans(String referenceNumber) throws Exception {
        waitForAnElementPresenceToBeLocatedBy(paymentHistoryTableRowXpath, AutomationData.WAIT_TIME_60S);
        Table t = new Table.Builder(paymentHistoryTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(paymentHistoryPaginationSectionXpath);
        JSONObject transaction = billPay.getTransactionForConfirmationNumber(referenceNumber);
        String accountNumberTo = billPay.getToPayeeAccountNumberFromTransaction(transaction);
        String toAccountNumber = billPay.getToPayeeAccountNumberFromTransaction(transaction).replaceAll("[^0-9]", "");
        //Taking the last 4 Characters
        toAccountNumber = getLast4Characters(toAccountNumber);
        accountNumberTo = String.format("%s (%s)",accountNumberTo.replaceAll(toAccountNumber,"").trim(),toAccountNumber);
        String accountNumberFrom = billPay.getFromAccountFromTransaction(transaction);
        String fromAccountNumber = billPay.getFromAccountFromTransaction(transaction).replaceAll("[^0-9]", "");
        //Taking the last 4 Characters
        fromAccountNumber = getLast4Characters(fromAccountNumber);
        accountNumberFrom = String.format("%s (%s)",accountNumberFrom.replaceAll(fromAccountNumber,"").trim(),fromAccountNumber);
        String date = common.getShortDateFormat(common.getDate(billPay.getPaymentDateFromTransaction(transaction)));
        String amount =common.currencyFormatter(common.parseAmount(billPay.getBillPaymentAmountFromTransaction(transaction), Locale.CANADA));
        ConcurrentHashMap<String, String> valueToSearch = new ConcurrentHashMap<>();
        valueToSearch.put(LocaleWeb.BillPayments.payeeColHdr, billPay.getToPayeeNameFromTransaction(transaction));
        valueToSearch.put(LocaleWeb.BillPayments.statusColHdr, billPay.getBillPaymentStatus());
        valueToSearch.put(LocaleWeb.BillPayments.amountColHdr, common.currencyFormatter(common.parseAmount(billPay.getBillPaymentAmountFromTransaction(transaction), Locale.CANADA)));
        int rowNumberToClick = t.searchTableFirstPageAndGetRowNumber(valueToSearch);
        Assert.assertTrue(rowNumberToClick > 0, String.format("'%s' Search record not found in the table", valueToSearch));
        Map<String, WebElement> expectedHdrWebElemMap = t.getTableRowElements(rowNumberToClick);
        boolean recordFound = false;
        /* Verify the Details Page Static Txt like "FROM/DATE/Type/REF Number"*/
        recordFound = isDetailsPageVerified(accountNumberTo , accountNumberFrom, amount, date);
        if (recordFound) {
            //Cancel Payment Link
            waitForAnElementPresenceToBeLocatedBy(cancelPaymentXpath, AutomationData.WAIT_TIME_60S);
            clickElement(cancelPaymentXpath);
        }
    }

    @Override
    public void verifyCancelledExistingPaymentIsNotSeen(String referenceNumber) throws Exception {
        waitForAnElementPresenceToBeLocatedBy(paymentHistoryTableRowXpath, AutomationData.WAIT_TIME_60S);
        if(referenceNumber != null)
            billPay.updateStatusOfTransaction(referenceNumber, BillPaymentTransactions.TransactionStatus.CANCELLED.toString());
        /* Verify the Status is Cancelled and Cancel link is not present*/
        List<WebElement> billPaymentHistoryTableRows = findElementsBy(paymentHistoryTableRows);
        JSONObject transaction = billPay.getTransactionForConfirmationNumber(referenceNumber);
        String transactionDate = common.getShortDateFormat(common.getDate(billPay.getPaymentDateFromTransaction(transaction)));
        String transactionAmount = common.currencyFormatter(common.parseAmount(billPay.getBillPaymentAmountFromTransaction(transaction), Locale.CANADA));
        String payee = billPay.getToPayeeNameFromTransaction(transaction);

        Optional<String> transactionRowText = billPaymentHistoryTableRows.stream().map(webElement ->webElement.getAttribute("innerText"))
                .filter( webElementText -> webElementText.contains(payee) && webElementText.contains(transactionAmount) && webElementText.contains(transactionDate))
                .findFirst();

        Logger.logComment(String.format("Verifying on %s txt on Details Page", LocaleWeb.BillPayments.cancelPaymentsHistoryLink));
        Assert.assertTrue( transactionRowText.isPresent(), "Transaction record can not be located");
        Logger.logComment(String.format("Verifying status is cancelled"));
        Assert.assertTrue(transactionRowText.get().contains(LocaleWeb.BillPayments.cancelledTxt));
    }
}
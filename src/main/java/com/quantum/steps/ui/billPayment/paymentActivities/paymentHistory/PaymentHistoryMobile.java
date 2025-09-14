package com.quantum.steps.ui.billPayment.paymentActivities.paymentHistory;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.transactions.BillPaymentTransactions;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.TableList;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.LinkedList;
import java.util.List;
import java.util.Locale;

import static com.quantum.steps.AutomationData.RE_TRY_3;
import static com.quantum.steps.AutomationData.WAIT_TIME_60S;


public class PaymentHistoryMobile extends PaymentHistoryBase {

    public static final By paymentHistoryTableXpath = By.xpath("//table[contains(@id,'fdc-table')]");
    public static final By paymentHistoryTableListXpath = By.xpath("//fdc-table");
    private static final By paymentHistoryTableListBodyXpath = By.xpath("//fdc-table-list");
    private static final By paymentHistoryTableRowXpath = By.xpath("//fdc-table-list//fdc-list//li");


    @Override
    public void verifyColumnsPaymentHistoryTable() throws Exception {
        Logger.logComment("Sorting is not applicable to mobile!");
    }

    @Override
    public void verifyDefaultSortingForPaymentHistory() throws Exception {
        Logger.logComment("Sorting is not applicable to mobile!");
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
        TableList t = new TableList.Builder(paymentHistoryTableListXpath)
                .withBody(paymentHistoryTableListBodyXpath)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator)
                .build();
        t.setPaginationSection(paymentHistoryPaginationSectionXpath);
        //Expected Data List
        List<String> listOfValuesToSearch = new LinkedList<>();
        JSONObject transaction = billPay.getTransactionForConfirmationNumber(referenceNumber);
        String date = common.getShortDateFormat(common.getDate(billPay.getPaymentDateFromTransaction(transaction)));
        String amount =common.currencyFormatter(common.parseAmount(billPay.getBillPaymentAmountFromTransaction(transaction), Locale.CANADA));
        String payee =billPay.getToPayeeNameFromTransaction(transaction);
        listOfValuesToSearch.add(payee);
        String status =billPay.getBillPaymentStatus();
        listOfValuesToSearch.add(status);
        listOfValuesToSearch.add(amount);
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
        int rowNumberToClick = t.searchTableFirstPageAndGetRowNumber(listOfValuesToSearch,50);
        Assert.assertTrue(rowNumberToClick > 0, String.format("'%s' Search payee not found in the Payment history table", listOfValuesToSearch));
        boolean recordFound = false;
        WebElement rowToClick = t.getTableRow(rowNumberToClick);
        rowToClick.click();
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
        billPay.updateStatusOfTransaction(referenceNumber, BillPaymentTransactions.TransactionStatus.CANCELLED.toString());
        /* Verify the Status is Cancelled and Cancel link is not present*/
        WebElement statusElem = findElementBy(statusPaymentXpath);
        WebElement cancelTransElem = findElementBy(cancelPaymentXpath);
        Logger.logComment(String.format("Verifying on %s txt on Details Page", LocaleWeb.BillPayments.cancelPaymentsHistoryLink));
        Assert.assertFalse( cancelTransElem.isDisplayed(), "Cancel Transfer Link is displayed");
        Logger.logComment(String.format("Verifying status is cancelled"));
        Assert.assertEquals(statusElem.getText(),  LocaleWeb.BillPayments.cancelledTxt);
        waitForAnElementPresenceToBeLocatedBy(backToPaymentActivityLinkXpath, WAIT_TIME_60S);
        clickElement(backToPaymentActivityLinkXpath);
    }
}

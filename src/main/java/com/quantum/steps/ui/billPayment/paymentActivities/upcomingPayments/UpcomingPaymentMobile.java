package com.quantum.steps.ui.billPayment.paymentActivities.upcomingPayments;

import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.transactions.BillPaymentTransactions;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.TableList;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.*;

import static com.quantum.steps.AutomationData.RE_TRY_5;

public class UpcomingPaymentMobile extends UpcomingPaymentBase {

    public static final By upcomingPaymentTabXpath = By.xpath("//*[starts-with(@id,'1-content')]/div/span");
    private static final By upcomingPaymentsTableListXpath = By.xpath("//fdc-table");
    private static final By upcomingPaymentsTableListRowXpath = By.xpath("//fdc-table-list//fdc-list//li");
    private static final By upcomingPaymentsTableListBodyXpath = By.xpath(".//fdc-table-list");

    @Override
    public void verifyColumnsUpcomingPaymentsTable() throws Exception {
        Logger.logComment("Columns not applicable for Mobile");
        return;
    }

    @Override
    public void verifyDefaultSortingForUpcomingPaymentsTable() throws Exception {
        Logger.logComment("Sorting feature is not applicable for Mobile");
    }

    @Override
    public void clickOnUpcomingPaymentsTab() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(upcomingPaymentTabXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(upcomingPaymentTabXpath, AutomationData.WAIT_TIME_60S);
        findElementBy(upcomingPaymentTabXpath).click();
    }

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
                waitForAnElementPresenceToBeLocatedBy(upcomingPaymentsTableListXpath, AutomationData.WAIT_TIME_60S);
                waitForAnElementPresenceToBeLocatedBy(upcomingPaymentsTableListRowXpath, AutomationData.WAIT_TIME_60S);
                List<WebElement> tableElements = findElementsBy(upcomingPaymentsTableListRowXpath);
                if (tableElements.size() > 0) {
                    Logger.logComment(String.format("Found Element by locator '%s'", upcomingPaymentsTableListRowXpath));
                    tableRowFound = true;
                    break;
                } else {
                    Logger.logWarning(String.format("Element '%s' NOT displayed on screen, will retry", upcomingPaymentsTableListRowXpath));
                    accountSummary.goToAccountSummaryScreen();
                }
            } catch (Exception e) {
                Logger.logWarning(String.format("Element '%s' NOT displayed on screen, will retry", upcomingPaymentsTableListRowXpath));
                accountSummary.goToAccountSummaryScreen();
            }
        }
        if (!tableRowFound) {
            throw new Exception(String.format("Element '%s' did not loaded after retrying '%s' attempts, throwing an exception", upcomingPaymentsTableListRowXpath, RE_TRY_5));
        }
    }

    @Override
    public void verifyScheduledPaymentList() throws Exception {
        TableList t = new TableList.Builder(upcomingPaymentsTableListXpath)
                .withBody(upcomingPaymentsTableListBodyXpath)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator)
                .build();
        t.setPaginationSection(upcomingPaymentsPaginationSectionXpath);
        //Expected Data Map
        Logger.logComment("Calling the BOS API to get Upcoming Payment List");
        //Expected Data List
        List<Map<String, String>> expRowValueMapLst = bosGetUpcomingPayments();
        if (expRowValueMapLst.size() == 0) {
            return;
        } else {
            waitForAnElementPresenceToBeLocatedBy(UpcomingPaymentMobile.upcomingPaymentsTableListRowXpath, AutomationData.WAIT_TIME_60S);
        }
        List<String> actualTableData = t.getTableDateGroups(50, 30);
        Assert.assertEquals(expRowValueMapLst.size(), actualTableData.size(), String.format("'%s' API Count not matching in the Actual Table Count '%s'", expRowValueMapLst.size(), actualTableData.size()));
        for (Map expRowValueMap : expRowValueMapLst) {
            //Details Column in Table need not be compared as it is Txt that is always same
            boolean valueFound = false;
            //Matching the Value in the Table
            Logger.logComment(String.format("Verifying '%s'", expRowValueMap.toString()));
            for (String actualValue : actualTableData) {
                if (actualValue.equals(expRowValueMap)) {
                    valueFound = true;
                    //Once an occurrence if found remove that value from Table Map.
                    actualTableData.remove(actualValue);
                    break;
                }
                //Making sure value is found
                Assert.assertTrue(valueFound, String.format("'%s' Value not found in the Actual Table", expRowValueMap));
            }
        }
    }
    @Override
    public void searchAndClickOnDetailsForUpcomingBillPayments(String referenceNumber) throws Exception {
        waitForAnElementPresenceToBeLocatedBy(UpcomingPaymentMobile.upcomingPaymentsTableListXpath, AutomationData.WAIT_TIME_120S);
        waitForAnElementPresenceToBeLocatedBy(UpcomingPaymentMobile.upcomingPaymentsTableListRowXpath, AutomationData.WAIT_TIME_120S);
        TableList t = new TableList.Builder(upcomingPaymentsTableListXpath)
                .withBody(upcomingPaymentsTableListBodyXpath)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator)
                .build();
        t.setPaginationSection(upcomingPaymentsPaginationSectionXpath);
        JSONObject transaction = billPay.getTransactionForConfirmationNumber(referenceNumber);
        List<String> listOfValuesToSearch = new LinkedList<>();
        //Taking the last 4 Characters
        String accountNumberFrom = billPay.getFromAccountFromTransaction(transaction);
        accountNumberFrom = accountNumberFrom.replaceAll("[^0-9]", "");
        accountNumberFrom = getLast4Characters(accountNumberFrom);
        listOfValuesToSearch.add(accountNumberFrom);
        int rowNumberToClick = t.searchTableFirstPageAndGetRowNumber(listOfValuesToSearch,50);
        Assert.assertTrue(rowNumberToClick > 0, String.format("'%s' Search record not found in the table", listOfValuesToSearch));
        //Details Link
        WebElement rowToClick = t.getTableRow(rowNumberToClick);
        rowToClick.click();
    }

    @Override
    public void verifyCancelledUpcomingPaymentIsNotSeen(String referenceNumber) throws Exception {
        try {
            waitForAnElementPresenceToBeLocatedBy(UpcomingPaymentMobile.upcomingPaymentsTableListRowXpath, AutomationData.WAIT_TIME_10S);
        } catch (Exception e) {
            billPay.updateStatusOfTransaction(referenceNumber, BillPaymentTransactions.TransactionStatus.CANCELLED.toString());
            Logger.logComment("!!!!Upcoming payments table may be empty after deleting last record");
            return;
        }
        waitForAnElementPresenceToBeLocatedBy(UpcomingPaymentMobile.upcomingPaymentsTableListXpath, AutomationData.WAIT_TIME_60S);
        TableList t = new TableList.Builder(upcomingPaymentsTableListXpath)
                .withBody(upcomingPaymentsTableListBodyXpath)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator)
                .build();
        t.setPaginationSection(upcomingPaymentsPaginationSectionXpath);
        JSONObject transaction = billPay.getTransactionForConfirmationNumber(referenceNumber);
        List<String> listOfValuesToSearch = new LinkedList<>();
        String accountNumberFrom = billPay.getFromAccountFromTransaction(transaction);
        accountNumberFrom = accountNumberFrom.replaceAll("[^0-9]", "");
        accountNumberFrom = getLast4Characters(accountNumberFrom);
        listOfValuesToSearch.add(accountNumberFrom);
        int rowNumberToClick = t.searchTableFirstPageAndGetRowNumber(listOfValuesToSearch,50);
        Assert.assertEquals(rowNumberToClick, 0, "Search record is found in the table, when not expected");
        billPay.updateStatusOfTransaction(referenceNumber, BillPaymentTransactions.TransactionStatus.CANCELLED.toString());
    }
}

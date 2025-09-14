package com.quantum.steps.ui.bankAccount.overview;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.ui.globals.freddy.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import static org.testng.Assert.*;

public class BankAccountOverviewWeb extends BankAccountOverviewBase {
    private static final By popoverMoneyAvailableToolTipLoc = By.xpath("//fdc-popover[contains(@id,'bank-account-account-balance-popover')]");
    private static final By accountInfoPlanLeadAccountValue = By.xpath(String.format("//*[contains(text(), '%s')]/parent::div/parent::div/child::div[4]",LocaleWeb.OverviewPage.accountInfoAccPlanLeadAccountLabel));
    private static final By transactionTypeXpath = By.xpath(String.format("//*[text()='%s']/parent::div/div[2]",LocaleWeb.Table.transactionTypeTxt));
    private static By accountInfoAccountNumberValue = By.xpath(String.format("//*[contains(text(), '%s')]/parent::div/parent::div/child::div[2]",LocaleWeb.OverviewPage.accountInfoAccAccountNumberLabel));
    private static String regexToVerifyAccountNumberValue = "^(\\d{4}-\\d{3})$";
    @Override
    public void verifyPlanLeadAccountValue() throws Exception {
        verifyValueByExpectedLocatorAndRegex(accountInfoPlanLeadAccountValue, regexToVerifyPlanLeadAccountValue);
    }
    @Override
    public void verifyMoneyAvailablePopOverToolTip() throws Exception {
        Logger.logAction("Validating Money Available Popover tooltip with all tooltip scenarios");
        Tooltip myTooltip = new Tooltip(popoverMoneyAvailableToolTipLoc);
        myTooltip.clickOnToolTip(AutomationData.WAIT_TIME_20S);
        String bodyText = myTooltip.getTextElementByInTooTip(popoverMoneyAvailableBodyContentToolTipLoc, AutomationData.WAIT_TIME_20S);
        assertTrue(bodyText.equalsIgnoreCase(LocaleWeb.OverviewPage.popoverBodyMoneyAvailable), "Check body on popover no link");
        assertTrue(myTooltip.isTooltipOpen(popoverMoneyAvailableBodyContentToolTipLoc, AutomationData.WAIT_TIME_20S), "Check if popover no link is open");
        myTooltip.clickOnTooltipCloseBtn(popoverMoneyAvailableCloseBtnId, AutomationData.WAIT_TIME_20S);
        assertFalse(myTooltip.isTooltipOpen(popoverMoneyAvailableBodyContentToolTipLoc, AutomationData.WAIT_TIME_20S), "Check if popover no link is closed");
    }

    @Override
    public void verifyAccountNameAndNumberFormat() throws Exception {
        Logger.logAction("Validating the Account Number format based on provided pattern");
        WebElement elm = findDisplayedElementFromElementsByAndTime(accountNameAndNumberHeaderLoc, AutomationData.WAIT_TIME_10S);
        String accountNameAndNumber = replaceNBSP(elm.getText());
        Boolean isAccountNameAndNumber = isPatternMatches(accountNameAndNumber, regexToVerifyAccountNameAndNumber);
        if (isAccountNameAndNumber) {
            Logger.logComment(String.format("Account Name and Number '%s' is as per Data Dictionary on Overview page", accountNameAndNumber));
        } else {
            Logger.logWarning(String.format("Account Name and Number '%s' is not as per Data Dictionary on Overview page", accountNameAndNumber));
            Assert.fail("Account Name and Number is not as per Data Dictionary on Overview page");
        }
    }

    @Override
    public void validateBankAccountWithAllTransactionsInUSIsDisplayed() throws Exception {
        WebElement allTrx = findElementByAndTime(allTransactionsInUS, AutomationData.WAIT_TIME_20S);
        scrollToElement(allTransactionsInUS);
        assertTrue(allTrx.getAttribute("innerText").contains(LocaleWeb.AccountSummary.bankAccountCurrency),
                "check if " + LocaleWeb.AccountSummary.bankAccountCurrency + " is present ");
    }
    @Override
    public void validateBankAccountsTransactionTable() throws Exception {
        Table table = new Table.Builder(bankAccountTransactionTable)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();

// check table header
        List<String> expectedHeader = Arrays.asList(LocaleWeb.Table.dateHeaderLabel,
                LocaleWeb.Table.descriptionHeaderLabel, LocaleWeb.Table.amountHeaderLabel, LocaleWeb.Table.accountBalanceHeaderLabel);
        System.out.println(expectedHeader);
        assertEquals(expectedHeader, table.getTableHeader(AutomationData.WAIT_TIME_3S));

// default sorting
        table.assertDefaultSorting(LocaleWeb.Table.dateHeaderLabel, Table.WhatDataType.DATE, "class",
                Table.tableSortIndAttributeDsc, AutomationData.WAIT_TIME_20S);

// initial sorting
        table.assertInitialSorting(LocaleWeb.Table.descriptionHeaderLabel, Table.WhatDataType.STRING, "class",
                Table.tableSortIndAttributeAsc, AutomationData.WAIT_TIME_30S);
        table.assertInitialSorting(LocaleWeb.Table.amountHeaderLabel, Table.WhatDataType.INTEGER, "class",
                Table.tableSortIndAttributeAsc, AutomationData.WAIT_TIME_30S);
        table.assertInitialSorting(LocaleWeb.Table.dateHeaderLabel, Table.WhatDataType.DATE, "class",
                Table.tableSortIndAttributeDsc, AutomationData.WAIT_TIME_30S);

// column sorting
        table.assertColumnSorting(LocaleWeb.Table.dateHeaderLabel, Table.WhatDataType.DATE, Table.WhatTypeSort.ASCENDING,
                "class", Table.tableSortIndAttributeAsc, 100, AutomationData.WAIT_TIME_30S);
        table.assertColumnSorting(LocaleWeb.Table.descriptionHeaderLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING,
                "class", Table.tableSortIndAttributeAsc, 100, AutomationData.WAIT_TIME_20S);
        table.assertColumnSorting(LocaleWeb.Table.amountHeaderLabel, Table.WhatDataType.INTEGER, Table.WhatTypeSort.ASCENDING,
                "class", Table.tableSortIndAttributeAsc, 100, AutomationData.WAIT_TIME_20S);

        table.assertColumnSorting(LocaleWeb.Table.descriptionHeaderLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING, "class",
                Table.tableSortIndAttributeDsc, 100, AutomationData.WAIT_TIME_30S);
        table.assertColumnSorting(LocaleWeb.Table.amountHeaderLabel, Table.WhatDataType.INTEGER, Table.WhatTypeSort.DESCENDING, "class",
                Table.tableSortIndAttributeDsc, 100, AutomationData.WAIT_TIME_30S);
        table.assertColumnSorting(LocaleWeb.Table.dateHeaderLabel, Table.WhatDataType.DATE, Table.WhatTypeSort.DESCENDING, "class",
                Table.tableSortIndAttributeDsc, 100, AutomationData.WAIT_TIME_20S);

// Account Balance check
        table.assertBAAccountBalance(AutomationData.WAIT_TIME_20S,false);
    }
    @Override
    public void clickOnBankAccountTransactionHyperlink() throws Exception {
        List<String> labels = new ArrayList<>();
        WebElement transactionRow = null;
        String trxPostedDate = null;
        List<WebElement> data = new ArrayList<>();
        Table table = new Table.Builder(bankAccountTransactionTable)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();

        try {
            transactionRow = table.getTableRowType("");
            if (transactionRow != null) {
                String trxDescription = transactionRow.findElement(transactionLinkDescription).getAttribute("innerText");
                data = transactionRow.findElements(transactionData);
                String trxDate = data.get(0).getAttribute("innerText");
                String trxAmt = data.get(2).getAttribute("innerText");

                WebElement txtLink = transactionRow.findElement(transactionLinkDescription);
                txtLink.click();

                // Verifying the title of Transaction Details page
                WebElement elmTitle = getElementChainedByAndTime(transactionDetailsParentLoc, transactionDetailsTitleLoc, AutomationData.WAIT_TIME_10S);
                String actualTitle = replaceNBSP(elmTitle.getText());
                assertEquals(actualTitle, LocaleWeb.Table.transactionDetailsModal, "Transaction details title doesn't match");

                List<WebElement> transactionDetailsValues = getElementsChainedByAndTime(transactionDetailsParentLoc, transactionDetailsContentLoc, AutomationData.WAIT_TIME_10S);
                transactionDetailsValues.forEach(transactionDetailsValue -> {
                    try {
                        labels.add(replaceNBSP(transactionDetailsValue.getAttribute("innerText")));
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                });

                // Transaction Description value
                assertTrue(trxDescription.contains(labels.get(0)),"Transaction Details Sub title - trx description - doesn't match");
                // Transaction Amount value
                assertEquals(trxAmt.replace("-\n",""), labels.get(1), "Transaction Details Amount doesn't match");
                // Transaction Date label and value
                assertEquals(trxDate, labels.get(2), "Transaction Details Transaction Date doesn't match " + trxDate);

                // Transaction type label and description
                // assertEquals(LocaleWeb.Table.usTransactionTypeDescriptionTxt, labels.get(3).replaceAll("\n", " "), "Transaction type label doesn't match");

                // Verifying the breadcrumb on Transaction Details page
                WebElement elmBreadCrumb = getElementChainedByAndTime(transactionDetailsParentLoc, transactionDetailsBreadCrumbLoc, AutomationData.WAIT_TIME_10S);
                String actualBreadCrumbText = replaceNBSP(elmBreadCrumb.getText());
                assertEquals(actualBreadCrumbText, LocaleWeb.Table.transactionDetailsBreadCrumbTxt, "Transaction details breadcrumb text doesn't match");
                String transactionTypeMsg = getElementText(transactionTypeXpath);
                if(!transactionTypeMsg.isEmpty()){
                    Logger.logComment("Transaction Type " + transactionTypeMsg);
                }
                //Go back to Overview screen
                javaScriptClick(elmBreadCrumb);

            } else {
                Logger.logWarning("Transaction is not clickable");
            }
        } catch (Exception e) {
            Logger.logComment("Transactions table is empty");
            validateEmptyBankAccountTransactionTable();
        }
    }
    @Override
    public void verifyAccountNumberValue() throws Exception {
        verifyValueByExpectedLocatorAndRegex(accountInfoAccountNumberValue, regexToVerifyAccountNumberValue);
    }
}
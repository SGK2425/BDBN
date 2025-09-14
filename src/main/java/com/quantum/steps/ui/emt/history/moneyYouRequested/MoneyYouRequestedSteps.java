/**
 * Money You Requested steps to be used by feature files / scripts to be defined in here. Created by Vivek Gupta - 9th Nov 2021
 */
package com.quantum.steps.ui.emt.history.moneyYouRequested;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.Table;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class MoneyYouRequestedSteps extends PageObject_Base {

    /**
     * Verify Columns in Money You Requested Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Columns in Money You Requested Table")
    public void verifyColumnOnMoneyYouRequestedTable() throws Exception {
        moneyYouRequested.verifyColumnsMoneyYouRequestedTable();
    }

    /**
     * Click on Money you Requested TAB
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Money You Requested Tab")
    public void clickOnMoneyYouRequestedTab() throws Exception {
        moneyYouRequested.clickOnMoneyYouRequestedTab();
    }

    /**
     * Check Default Sorting for Money You Requested Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Default sorting for Money You Requested table")
    public void verifyDefaultSortingMoneyYouRequestedTable() throws Exception {
        moneyYouRequested.verifyDefaultSortingForMoneyYouRequestedTable();
    }

    /**
     * Check Ascending Sorting for Date Column on Money You Requested
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Date on Money You Requested table")
    public void verifyAscSortDateOnMoneyYouRequestedTable() throws Exception {
        common.columnSorting(MoneyYouRequestedWeb.moneyYouRequestedTableXpath, MoneyYouRequestedWeb.moneyYouRequestedPaginationSectionXpath, LocaleWeb.ETransfer.dateLabel, Table.WhatDataType.DATE, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for Date Column on Money You Requested
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Date on Money You Requested table")
    public void verifyDscSortDateOnMoneyYouRequestedTable() throws Exception {
        common.columnSorting(MoneyYouRequestedWeb.moneyYouRequestedTableXpath, MoneyYouRequestedWeb.moneyYouRequestedPaginationSectionXpath, LocaleWeb.ETransfer.dateLabel, Table.WhatDataType.DATE, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Check Ascending Sorting for Contact
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Contact on Money You Requested table")
    public void verifyAscSortOnContactOnMoneyYouRequestedTable() throws Exception {
        common.columnSorting(MoneyYouRequestedWeb.moneyYouRequestedTableXpath, MoneyYouRequestedWeb.moneyYouRequestedPaginationSectionXpath, LocaleWeb.ETransfer.contactLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for Contact on Money You Requested table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Contact on Money You Requested table")
    public void verifyDscSortOnContactMoneyYouRequestedTable() throws Exception {
        common.columnSorting(MoneyYouRequestedWeb.moneyYouRequestedTableXpath, MoneyYouRequestedWeb.moneyYouRequestedPaginationSectionXpath, LocaleWeb.ETransfer.contactLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Check Ascending Sorting for Amount Column
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Amount on Money You Requested table")
    public void verifyAscSortAmountOnMoneyYouRequestedTable() throws Exception {
        common.transactionAmountColumnSorting(MoneyYouRequestedWeb.moneyYouRequestedTableXpath, MoneyYouRequestedWeb.moneyYouRequestedPaginationSectionXpath, LocaleWeb.ETransfer.amountLabel, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for Amount Column
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Amount on Money You Requested table")
    public void verifyDscSortAmountOnMoneyYouRequestedTable() throws Exception {
        common.transactionAmountColumnSorting(MoneyYouRequestedWeb.moneyYouRequestedTableXpath, MoneyYouRequestedWeb.moneyYouRequestedPaginationSectionXpath, LocaleWeb.ETransfer.amountLabel, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Check Ascending Sorting for Status Column
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Status on Money You Requested table")
    public void verifyAscSortStatusOnMoneyYouRequestedTable() throws Exception {
        common.firstValueColumnSorting(MoneyYouRequestedWeb.moneyYouRequestedTableXpath, MoneyYouRequestedWeb.moneyYouRequestedPaginationSectionXpath, LocaleWeb.ETransfer.statusLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for Status Column
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Status on Money You Requested table")
    public void verifyDscSortStatusOnMoneyYouRequestedTable() throws Exception {
        common.firstValueColumnSorting(MoneyYouRequestedWeb.moneyYouRequestedTableXpath, MoneyYouRequestedWeb.moneyYouRequestedPaginationSectionXpath, LocaleWeb.ETransfer.statusLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Verify Money Request created in session on Money Requests Table Details Page
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Money Request created in session on Money Requests Table Details Page")
    public void searchAndVerifyMoneyRequestInSessionOnMoneyRequestedHistory() throws Exception {
        Logger.logAction("Verify Money Request created in session on Money Requests Table Details Page");
        moneyYouRequested.searchAndVerifyDetailsOnMoneyRequested();
    }

    /**
     * Click on e-Transfer history Breadcrumb Link on Details page
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Click on e-Transfer History breadcrumb link")
    public void clickOnETransferHistoryBreadCrumb() throws Exception {
        Logger.logAction("Click on E-Transfer History Bread Crumb link");
        moneyYouRequested.clickOnETransferHistoryBreadCrumbLink();
    }

    /**
     *  Click on Send Reminder on money Requested table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Send Reminder on money Requested table")
    public void clickOnSendReminderOnMoneyRequestedTable() throws Exception {
        moneyYouRequested.clickOnSendReminderOnMoneyRequestedTable();
    }

    /**
     *  Click on Cancel on money Requested table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Cancel on money Requested table")
    public void clickOnCancelOnMoneyRequestedTable() throws Exception {
        moneyYouRequested.clickOnCancelOnMoneyRequestedTable();
    }

    /**
     *  Click on Send Reminder on Details Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Send Reminder on Details Page")
    public void clickOnSendReminderOnDetailsPage() throws Exception {
        moneyYouRequested.clickOnSendReminderDetailsPage();
    }

    /**
     *  Click on Send Reminder on Details Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Confirm Send Reminder on banner")
    public void confirmSendReminderOnBanner() throws Exception {
        moneyYouRequested.clickSendReminderOnBanner();
    }

    /**
     *  Verify Request Money Send Reminder Max Attempt Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Request money Send Reminder Error")
    public void VerifyRequestMoneySendReminderError() throws Exception {
        moneyYouRequested.verifyRequestMoneySendReminderError();
    }

    /**
     *  Verify Request Money Send Reminder success Banner
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Request money send reminder success snackbar")
    public void VerifyRequestMoneySendReminderSnackbarAlert() throws Exception {
        moneyYouRequested.verifyRequestMoneySendReminderSnackbar();
    }

    /**
     *  Click on Cancel on Details Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Cancel on Details Page")
    public void clickOnCancelOnDetailsPage() throws Exception {
        moneyYouRequested.clickOnCancelDetailsPage();
    }

    /**
     * Verify Cancel Money Request takeOver values
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Cancel Money Request takeOver values")
    public void verifyCancelMoneyRequestTakeOverValues() throws Exception {
        Logger.logAction("Verify Cancel Money Request takeOver values");
        moneyYouRequested.verifyCancelMoneyRequestTakeOver();
    }

    /**
     * Click Exit on Cancel Money Request takeOver
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Click Exit on Cancel Money Request takeOver")
    public void clickExitOnCancelMoneyRequestTakeOver() throws Exception {
        Logger.logAction("Click Exit on Cancel Money Request takeOver");
        moneyYouRequested.clickExitOnCancelMoneyRequestTakeOver();
    }

    /**
     * Click Cancel Request on Cancel Money Request takeOver
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Click Cancel Request on Cancel Money Request takeOver")
    public void clickCancelRequestOnCancelMoneyRequestTakeOver() throws Exception {
        Logger.logAction("Click Cancel Request on Cancel Money Request takeOver");
        moneyYouRequested.clickOnCancelRequestOnTakeOver();
    }

}

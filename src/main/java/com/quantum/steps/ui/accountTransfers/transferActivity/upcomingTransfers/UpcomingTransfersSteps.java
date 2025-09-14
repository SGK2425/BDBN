/**
 * Account Transfers steps to be used by feature files / scripts to be defined in here. Created by Vivek Gupta - 7th April 2021
 */
package com.quantum.steps.ui.accountTransfers.transferActivity.upcomingTransfers;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.Table;
import cucumber.api.java.en.When;

public class UpcomingTransfersSteps extends PageObject_Base {

    /**
     * Check Default Sorting for Upcoming Transfers Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Default sorting for Upcoming Transfers table")
    public void verifyDefaultSortingUpcomingTransfersTable() throws Exception {
        upcomingTransfers.verifyDefaultSortingForUpcomingTransfers();
    }

    /**
     * Wait for Upcoming Transfers Page to Load
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Wait for Upcoming Transfers page to load")
    public void waitForUpcomingTransferPageToLoad() throws Exception {
        upcomingTransfers.waitForUpcomingTransfersToLoad();
    }

    /**
     * Navigate to Upcoming Transfers History Page and Retry 3 times till it Loads
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Navigate to Upcoming Transfer table and wait/retry for it to load")
    public void navigateToUpcomingTransferTableWaitRetryItToLoad() throws Exception {
        upcomingTransfers.navigateToUpcomingTransfersAndRetryToLoad();
    }

    /**
     * Wait for Upcoming Transfers Table to Load
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Wait for Upcoming Transfers Table to load")
    public void waitForUpcomingTransfersTableToLoad() throws Exception {
        upcomingTransfers.waitForUpcomingTransfersTableToLoad();
    }

    /**
     * Click on Upcoming Transfers Tab on Account Transfers
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Upcoming Transfers tab")
    public void clickOnUpcomingTransfersTab() throws Exception {
        upcomingTransfers.clickOnUpcomingTransfersTab();
    }

    /**
     * Read Details and Click on Details Link for the row
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Row Details on Upcoming Transfers table")
    public void verifyAndClickOnXRowDetailsLinkUpcomingTransfersTable() throws Exception {
        upcomingTransfers.readRowDataAndClickOnDetails(true);
    }

    /**
     * Verify the Cancelled Transaction is not seen in the Upcoming Transfers Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Cancelled Transaction is not seen in Upcoming Transfers table")
    public void verifyCancelledTransactionIsNotInTable() throws Exception {
        upcomingTransfers.verifyCancelledTransactionIsNotSeen();
    }

    /**
     * Verify Columns in Upcoming Transfers Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Columns on Upcoming Transfer table")
    public void verifyColumnOnUpcomingTransferTable() throws Exception {
        upcomingTransfers.verifyColumnsUpcomingTransferTable();
    }

    /**
     * Check Ascending Sorting for To Column on Upcoming Transfers Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for To on Upcoming Transfers table")
    public void verifyAscSortingForToOnUpcomingTransferTable() throws Exception {
        common.columnSorting(UpcomingTransfersWeb.upcomingTransfersTableXpath, UpcomingTransfersWeb.upcomingTransferPaginationSectionXpath, LocaleWeb.AccountTransfers.toColHdr, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for To Column Upcoming Transfers Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for To on Upcoming Transfers table")
    public void verifyDscSortingForToOnUpcomingTransferTable() throws Exception {
        common.columnSorting(UpcomingTransfersWeb.upcomingTransfersTableXpath, UpcomingTransfersWeb.upcomingTransferPaginationSectionXpath, LocaleWeb.AccountTransfers.toColHdr, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Check Ascending Sorting for To Column on Upcoming Transfers Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for FROM on Upcoming Transfers table")
    public void verifyAscSortingForFromOnUpcomingTransferTable() throws Exception {
        common.columnSorting(UpcomingTransfersWeb.upcomingTransfersTableXpath, UpcomingTransfersWeb.upcomingTransferPaginationSectionXpath, LocaleWeb.AccountTransfers.fromColHdr, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for To Column Upcoming Transfers Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for FROM on Upcoming Transfers table")
    public void verifyDscSortingForFromOnUpcomingTransferTable() throws Exception {
        common.columnSorting(UpcomingTransfersWeb.upcomingTransfersTableXpath, UpcomingTransfersWeb.upcomingTransferPaginationSectionXpath, LocaleWeb.AccountTransfers.fromColHdr, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Check Ascending Sorting for Frequency Column on Upcoming Transfers Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Frequency on Upcoming Transfers table")
    public void verifyAscSortingForFreqOnUpcomingTransferTable() throws Exception {
        common.columnSorting(UpcomingTransfersWeb.upcomingTransfersTableXpath, UpcomingTransfersWeb.upcomingTransferPaginationSectionXpath, LocaleWeb.AccountTransfers.freqHdr, Table.WhatDataType.FREQUENCY, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for To Column Upcoming Transfers Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Frequency on Upcoming Transfers table")
    public void verifyDscSortingForFreqOnUpcomingTransferTable() throws Exception {
        common.columnSorting(UpcomingTransfersWeb.upcomingTransfersTableXpath, UpcomingTransfersWeb.upcomingTransferPaginationSectionXpath, LocaleWeb.AccountTransfers.freqHdr, Table.WhatDataType.FREQUENCY, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Check Ascending Sorting for Next Transfer Column Transfers History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Next Transfer on Upcoming Transfers table")
    public void verifyAscSortingForNextTransOnTransferHistoryTable() throws Exception {
        common.columnSorting(UpcomingTransfersWeb.upcomingTransfersTableXpath, UpcomingTransfersWeb.upcomingTransferPaginationSectionXpath, LocaleWeb.AccountTransfers.nextTransferHdr, Table.WhatDataType.DATE, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for DATE Column Transfers History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Next Transfer on Upcoming Transfers table")
    public void verifyDscSortingForNextTransOnTransferHistoryTable() throws Exception {
        common.columnSorting(UpcomingTransfersWeb.upcomingTransfersTableXpath, UpcomingTransfersWeb.upcomingTransferPaginationSectionXpath, LocaleWeb.AccountTransfers.nextTransferHdr, Table.WhatDataType.DATE, Table.WhatTypeSort.DESCENDING);
    }



    /**
     * Check Ascending Sorting for Amount Column Transfers History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Amount on Upcoming Transfers table")
    public void verifyAscSortingForAmountOnUpcomingTransfersTable() throws Exception {
        common.transactionAmountColumnSorting(UpcomingTransfersWeb.upcomingTransfersTableXpath, UpcomingTransfersWeb.upcomingTransferPaginationSectionXpath, LocaleWeb.AccountTransfers.amtColHdr, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for Amount Column Transfers History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Amount on Upcoming Transfers table")
    public void verifyDscSortingForAmountOnUpcomingTransfersTable() throws Exception {
        common.transactionAmountColumnSorting(UpcomingTransfersWeb.upcomingTransfersTableXpath, UpcomingTransfersWeb.upcomingTransferPaginationSectionXpath, LocaleWeb.AccountTransfers.amtColHdr, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Verify Cancel upcoming transfers confirmation Banner
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Cancel upcoming transfers confirmation Banner")
    public void verifyCancelUpcomingTransfersConfirmationBanner() throws Exception {
        upcomingTransfers.verifyCancelUpcomingTransferBanner();
    }

    /**
     * Click Cancel Transfers on confirmation Banner
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click Cancel Transfers on confirmation Banner")
    public void clickCancelTransferOnConfirmationBanner() throws Exception {
        upcomingTransfers.clickOnCancelTransferButtonOnBanner();
    }


}

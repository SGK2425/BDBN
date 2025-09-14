/**
 * Account Transfers steps to be used by feature files / scripts to be defined in here. Created by Vivek Gupta - 7th April 2021
 */
package com.quantum.steps.ui.accountTransfers.transferActivity.transferHistory;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.locale.LocaleBase;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.Table;
import cucumber.api.java.en.When;

public class TransferHistorySteps extends PageObject_Base {

    /**
     * Wait for Transfers History Page to Load
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Wait for Transfer History page to load")
    public void waitForTransferHistoryPageToLoad() throws Exception {
        transferHistory.waitForTransferHistoryToLoad();
    }

    /**
     * Wait for Transfers History Table to Load
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Wait for Transfer History Table to load")
    public void waitForTransferHistoryTableToLoad() throws Exception {
        transferHistory.waitForTransferHistoryTableToLoad();
    }

    /**
     * Verify Filter in Transfers History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Filter on Transfer History table")
    public void verifyFilterOnTransferHistoryTable() throws Exception {
        transferHistory.verifyTransferHistoryFilter();
    }

    /**
     * Check Default Sorting for Transfers History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Default sorting for Transfer History table")
    public void verifyDefaultSortingTransferHistoryTable() throws Exception {
        transferHistory.verifyDefaultSortingForTransferHistory();
    }

    /**
     * Select Month Filter in Transfers History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select \"(.+)\" Filter on Transfer History table")
    public void selectFilterOnTransferHistoryTable(String filterVal) throws Exception {
        transferHistory.selectMonthsFilterDropDown(filterVal);
    }

    /**
     * Reset Filter in Transfers History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Reset Filter on Transfer History table")
    public void resetFilterOnTransferHistoryTable() throws Exception {
        transferHistory.resetTransferHistoryFilter();
    }

    /**
     * Click on Transfer History Tab on Account Transfers
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Transfer History tab")
    public void clickOnTransferHistoryTab() throws Exception {
        transferHistory.clickOnTransferHistoryTab();
    }

    /**
     * Verify Filter in Transfers History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Default Filter on Transfer History table")
    public void verifyDefaultFilterOnTransferHistoryTable() throws Exception {
        transferHistory.verifyDefaultTransferHistoryFilter();
    }

    /**
     * Verify Columns in Transfers History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Columns on Transfer History table")
    public void verifyColumnOnTransferHistoryTable() throws Exception {
        transferHistory.verifyColumnsTransferHistoryTable();
    }

    /**
     * Navigate to Transfers History Page and Retry 3 times till it Loads
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Navigate to Transfer History table and wait/retry for it to load")
    public void navigateToTransferHistoryTableWaitRetryItToLoad() throws Exception {
        transferHistory.navigateToTransferHistAndRetryToLoad();
    }

    /**
     * Verify Random Account Transfer on scheduled Transfer History Table and Details Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify Random Account Transfer on scheduled Transfer History Table and Details Page$")
    public void verifyAccountTransferOnTransferHistory() throws Exception {
        transferHistory.searchAndVerifyDetailsOnTransferHistory();
    }

    /**
     * Verify Invalid Account Transfer on scheduled Transfer History Table and Details Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify Invalid Account Transfer on scheduled Transfer History Table and Details Page$")
    public void verifyInvalidAccountTransferOnTransferHistory() throws Exception {
        transferHistory.searchAndVerifyDetailsInvalidReferenceNumberOnTransferHistory();
    }

    /**
     * Check Ascending Sorting for To Column Transfers History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for To on Transfer History table")
    public void verifyAscSortingForToOnTransferHistoryTable() throws Exception {
        common.columnSorting(TransferHistoryWeb.transferHistoryTableXpath, TransferHistoryWeb.transferHistoryPaginationSectionXpath, LocaleWeb.AccountTransfers.toColHdr, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for To Column Transfers History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for To on Transfer History table")
    public void verifyDscSortingForToOnTransferHistoryTable() throws Exception {
        common.columnSorting(TransferHistoryWeb.transferHistoryTableXpath, TransferHistoryWeb.transferHistoryPaginationSectionXpath, LocaleWeb.AccountTransfers.toColHdr, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Check Ascending Sorting for FROM Column Transfers History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for FROM on Transfer History table")
    public void verifyAscSortingForFromOnTransferHistoryTable() throws Exception {
        common.columnSorting(TransferHistoryWeb.transferHistoryTableXpath, TransferHistoryWeb.transferHistoryPaginationSectionXpath, LocaleWeb.AccountTransfers.fromColHdr, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for From Column Transfers History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for FROM on Transfer History table")
    public void verifyDscSortingForFromOnTransferHistoryTable() throws Exception {
        common.columnSorting(TransferHistoryWeb.transferHistoryTableXpath, TransferHistoryWeb.transferHistoryPaginationSectionXpath, LocaleWeb.AccountTransfers.fromColHdr, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Check Ascending Sorting for Amount Column Transfers History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Amount on Transfer History table")
    public void verifyAscSortingForAmountOnTransferHistoryTable() throws Exception {
        common.transactionAmountColumnSorting(TransferHistoryWeb.transferHistoryTableXpath, TransferHistoryWeb.transferHistoryPaginationSectionXpath, LocaleWeb.AccountTransfers.amtColHdr, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for Amount Column Transfers History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Amount on Transfer History table")
    public void verifyDscSortingForAmountOnTransferHistoryTable() throws Exception {
        common.transactionAmountColumnSorting(TransferHistoryWeb.transferHistoryTableXpath, TransferHistoryWeb.transferHistoryPaginationSectionXpath, LocaleWeb.AccountTransfers.amtColHdr, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Check Ascending Sorting for DATE Column Transfers History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Date on Transfer History table")
    public void verifyAscSortingForDateOnTransferHistoryTable() throws Exception {
        common.columnSorting(TransferHistoryWeb.transferHistoryTableXpath, TransferHistoryWeb.transferHistoryPaginationSectionXpath, LocaleWeb.AccountTransfers.dateColHdr, Table.WhatDataType.DATE, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for DATE Column Transfers History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Date on Transfer History table")
    public void verifyDscSortingForDateOnTransferHistoryTable() throws Exception {
        common.columnSorting(TransferHistoryWeb.transferHistoryTableXpath, TransferHistoryWeb.transferHistoryPaginationSectionXpath, LocaleWeb.AccountTransfers.dateColHdr, Table.WhatDataType.DATE, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Check Ascending Sorting for Type Column Transfers History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Type on Transfer History table")
    public void verifyAscSortingForTypeOnTransferHistoryTable() throws Exception {
        //TODO: The below check for English need to reverted once confirmed by Manual QA
        if (LocaleBase.isEnglish()) {
            common.columnSorting(TransferHistoryWeb.transferHistoryTableXpath, TransferHistoryWeb.transferHistoryPaginationSectionXpath, LocaleWeb.AccountTransfers.typeColHdr, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING);
        }
    }

    /**
     * Check Descending Sorting for Type Column Transfers History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Type on Transfer History table")
    public void verifyDscSortingForTypeOnTransferHistoryTable() throws Exception {
        //TODO: The below check for English need to reverted once confirmed by Manual QA
        if (LocaleBase.isEnglish()) {
            common.columnSorting(TransferHistoryWeb.transferHistoryTableXpath, TransferHistoryWeb.transferHistoryPaginationSectionXpath, LocaleWeb.AccountTransfers.typeColHdr, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING);
        }
    }

    /**
     * Check Ascending Sorting for Ref Column Transfers History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Ref on Transfer History table")
    public void verifyAscSortingForRefOnTransferHistoryTable() throws Exception {
        common.columnSorting(TransferHistoryWeb.transferHistoryTableXpath, TransferHistoryWeb.transferHistoryPaginationSectionXpath, LocaleWeb.AccountTransfers.refNumColHdr, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for Ref Column Transfers History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Ref on Transfer History table")
    public void verifyDscSortingForRefOnTransferHistoryTable() throws Exception {
        common.columnSorting(TransferHistoryWeb.transferHistoryTableXpath, TransferHistoryWeb.transferHistoryPaginationSectionXpath, LocaleWeb.AccountTransfers.refNumColHdr, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING);
    }
}

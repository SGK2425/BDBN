/**
 * Money You Received steps to be used by feature files / scripts to be defined in here. Created by Vivek Gupta - 10th Nov 2021
 */
package com.quantum.steps.ui.emt.history.moneyYouReceived;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.Table;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class MoneyYouReceivedSteps extends PageObject_Base {

    /**
     * Verify Columns in Money You Received Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Columns in Money You Received Table")
    public void verifyColumnOnMoneyYouReceivedTable() throws Exception {
        moneyYouReceived.verifyColumnsMoneyYouReceivedTable();
    }

    /**
     * Click on Money you Received TAB
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Money You Received Tab")
    public void clickOnMoneyYouReceivedTab() throws Exception {
        moneyYouReceived.clickOnMoneyYouReceivedTab();
    }

    /**
     * Check Default Sorting for Money You Received Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Default sorting for Money You Received table")
    public void verifyDefaultSortingMoneyYouReceivedTable() throws Exception {
        moneyYouReceived.verifyDefaultSortingForMoneyYouReceivedTable();
    }

    /**
     * Check Ascending Sorting for Date Column on Money You Received
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Date on Money You Received table")
    public void verifyAscSortDateOnMoneyYouReceivedTable() throws Exception {
        common.columnSorting(MoneyYouReceivedWeb.moneyYouReceivedTableXpath, MoneyYouReceivedWeb.moneyYouReceivedPaginationSectionXpath, LocaleWeb.ETransfer.dateLabel, Table.WhatDataType.DATE, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for Date Column on Money You Received
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Date on Money You Received table")
    public void verifyDscSortDateOnMoneyYouReceivedTable() throws Exception {
        common.columnSorting(MoneyYouReceivedWeb.moneyYouReceivedTableXpath, MoneyYouReceivedWeb.moneyYouReceivedPaginationSectionXpath, LocaleWeb.ETransfer.dateLabel, Table.WhatDataType.DATE, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Check Ascending Sorting for Contact
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Contact on Money You Received table")
    public void verifyAscSortOnContactOnMoneyYouReceivedTable() throws Exception {
        common.columnSorting(MoneyYouReceivedWeb.moneyYouReceivedTableXpath, MoneyYouReceivedWeb.moneyYouReceivedPaginationSectionXpath, LocaleWeb.ETransfer.contactLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for Contact on Money You Received table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Contact on Money You Received table")
    public void verifyDscSortOnContactMoneyYouReceivedTable() throws Exception {
        common.columnSorting(MoneyYouReceivedWeb.moneyYouReceivedTableXpath, MoneyYouReceivedWeb.moneyYouReceivedPaginationSectionXpath, LocaleWeb.ETransfer.contactLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Check Ascending Sorting for Amount Column
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Amount on Money You Received table")
    public void verifyAscSortAmountOnMoneyYouReceivedTable() throws Exception {
        common.transactionAmountColumnSorting(MoneyYouReceivedWeb.moneyYouReceivedTableXpath, MoneyYouReceivedWeb.moneyYouReceivedPaginationSectionXpath, LocaleWeb.ETransfer.amountLabel, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for Amount Column
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Amount on Money You Received table")
    public void verifyDscSortAmountOnMoneyYouReceivedTable() throws Exception {
        common.transactionAmountColumnSorting(MoneyYouReceivedWeb.moneyYouReceivedTableXpath, MoneyYouReceivedWeb.moneyYouReceivedPaginationSectionXpath, LocaleWeb.ETransfer.amountLabel, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Verify money received EMT Details sent in a session
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify money you received details in Money received history")
    public void verifyMoneyReceivedDetails() throws Exception {
        Logger.logAction("Verify money you received details in Money received history");
        moneyYouReceived.searchAndVerifyDetailsOnMoneyReceived();
    }

}

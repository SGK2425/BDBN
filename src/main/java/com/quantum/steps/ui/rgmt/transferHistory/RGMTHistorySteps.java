/**
 * RGMT steps to use in feature files. Created by Aydin Mustafayev - 26th August 2022
 */
package com.quantum.steps.ui.rgmt.transferHistory;
import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
public class RGMTHistorySteps extends PageObject_Base {

    /**
     * Verify Columns in Global transfer history Table on RGMT
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @Given("Verify Columns in Global transfer history Table on RGMT")
    public void verifyColumnsRGMTHistoryTableOnRGMT() throws Exception {
        rgmtHistory.verifyColumnsRGMTHistoryTableOnRGMT();
    }

    /**
     * Check Default Sorting for Global transfer history Table on RGMT
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @Then("Verify Default sorting for Global transfer history Table on RGMT")
    public void verifyDefaultSortingRGMTHistoryTableOnRGMT() throws Exception {
        rgmtHistory.verifyDefaultSortingRGMTHistoryTableOnRGMT();
    }

    /**
     * Check Ascending Sorting for Date Column on Global transfer history
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("Verify ascending sorting for Date on Global transfer history Table")
    public void verifyAscSortDateOnRGMTHistoryTable() throws Exception {
        rgmtHistory.verifyAscSortDateOnRGMTHistoryTable();
    }

    /**
     * Check Descending Sorting for Date Column on Global transfer history
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("Verify descending sorting for Date on Global transfer history Table")
    public void verifyDscSortDateOnRGMTHistoryTable() throws Exception {
        rgmtHistory.verifyDscSortDateOnRGMTHistoryTable();
    }

    /**
     * Check Ascending Sorting for Contact Column on Global transfer history
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("Verify ascending sorting for Contact on Global transfer history Table")
    public void verifyAscSortContactOnRGMTHistoryTable() throws Exception {
        rgmtHistory.verifyAscSortContactOnRGMTHistoryTable();
    }

    /**
     * Check Descending Sorting for Contact Column on Global transfer history
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("Verify descending sorting for Contact on Global transfer history Table")
    public void verifyDscSortContactOnRGMTHistoryTable() throws Exception {
        rgmtHistory.verifyDscSortContactOnRGMTHistoryTable();
    }

    /**
     * Check Ascending Sorting for Amount Column on Global transfer history
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("Verify ascending sorting for Amount on Global transfer history Table")
    public void verifyAscSortAmountOnRGMTHistoryTable() throws Exception {
        rgmtHistory.verifyAscSortAmountOnRGMTHistoryTable();
    }

    /**
     * Check Descending Sorting for Amount Column on Global transfer history
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("Verify descending sorting for Amount on Global transfer history Table")
    public void verifyDscSortAmountOnRGMTHistoryTable() throws Exception {
        rgmtHistory.verifyDscSortAmountOnRGMTHistoryTable();
    }

    /**
     * Check Ascending Sorting for Status Column on Global transfer history
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("Verify ascending sorting for Status on Global transfer history Table")
    public void verifyAscSortStatusOnRGMTHistoryTable() throws Exception {
        rgmtHistory.verifyAscSortStatusOnRGMTHistoryTable();
    }

    /**
     * Check Descending Sorting for Status Column on Global transfer history
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("Verify descending sorting for Status on Global transfer history Table")
    public void verifyDscSortStatusOnRGMTHistoryTable() throws Exception {
        rgmtHistory.verifyDscSortStatusOnRGMTHistoryTable();
    }
}
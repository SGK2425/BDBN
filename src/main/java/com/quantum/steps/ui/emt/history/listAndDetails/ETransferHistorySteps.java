/**
 * Use this class to perform actions / validations on the EMT History and Pending (List / Detail) screens for all types of EMT's (Money Transfers / Money Requests)
 */
package com.quantum.steps.ui.emt.history.listAndDetails;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.Then;

public class ETransferHistorySteps extends PageObject_Base {

    /**
     * Cancel all money requests sent in a session
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify all Sent EMT details in History and Cancel all Money Requests pending in History")
    public void verifyHistoryAndCancelMoneyRequestsSent() throws Exception {
        Logger.logAction("Cancel all Money Requests sent in this session");
        emtHistory.verifyHistoryCategoriesAndSelectMoneyRequested();
        emtHistory.cancelMoneyRequestsSent();
    }


    /**
     * Verify all money requests EMT Details and Cancel all money transfers sent in a session
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify all Sent EMT details in History and Cancel all Sent EMTs pending in History")
    public void verifyHistoryAndCancelMoneyTransfersSent() throws Exception {
        Logger.logAction("Cancel all Money Transfers sent in this session");
        emtHistory.verifyHistoryCategoriesAndSelectMoneySent();
        emtHistory.cancelMoneyTransfersSent();
    }


    /**
     * Verify history categories page for all three options
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify EMT History categories for money sent, money request, and money received")
    public void verifyHistoryCategories() throws Exception {
        Logger.logAction("Verify EMT History categories for money sent, money request, and money received");
        emtHistory.verifyHistoryCategories();
    }

    /**
     * Verify history list and detail page for money sent
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify EMT History list and detail page for money sent")
    public void verifyHistoryListAndDetailForMoneySent() throws Exception {
        Logger.logAction("Verify EMT History list and detail page for money sent");
        emtHistory.verifyHistoryListAndDetailForMoneySent();
    }

    /**
     * Verify history list and detail page for money requested
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify EMT History list and detail page for money requested")
    public void verifyHistoryListAndDetailForMoneyRequested() throws Exception {
        Logger.logAction("Verify EMT History list and detail page for money requested");
        emtHistory.verifyHistoryListAndDetailForMoneyRequested();
    }

    /**
     * Verify history list and detail page for money sent
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify EMT History list and detail page for money received")
    public void verifyHistoryListAndDetailForMoneyReceived() throws Exception {
        Logger.logAction("Verify EMT History list and detail page for money received");
        emtHistory.verifyHistoryListAndDetailForMoneyReceived();
    }

}
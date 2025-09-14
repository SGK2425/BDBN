/**
 * Use this class to cancel all Money Transfers. Can be later extended to use for Money Requests
 * Created by - Roland Castelino - 30th Aug 2019
 */
package com.quantum.steps.ui.emt.history.cancel;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.Then;

public class CancelMoneyTransfersSteps extends PageObject_Base {

    /**
     * Cancel all money transfers sent currently pending
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Cancel all pending Send Money transfers")
    public void cancelMoneyTransferSent() throws Exception {
        Logger.logAction("Cancel all Money Transfers sent that are pending");
        cancelTransfer.cancelAllPendingTransfersSent();
    }

    /**
     * Cancel all money transfers requested currently pending
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Cancel all pending Request Money transfers")
    public void cancelMoneyRequestSent() throws Exception {
        Logger.logAction("Cancel all Money Transfers requested that are pending");
        cancelTransfer.cancelAllPendingTransfersRequested();
    }

}

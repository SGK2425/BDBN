package com.quantum.steps.ui.emt.receive.confirmation;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.Then;

public class ReceiveMoneyConfirmationSteps extends PageObject_Base {

    @QAFTestStep
    @Then("Wait and Verify Receive Money Confirmation screen")
    public void verifyReceiveMoneyConfirmationScreen() throws Exception {
        Logger.logStep("Verify Receive Money Confirmation Screen");
        receiveConfirm.waitForConfirmationScreenToLoad();
        receiveConfirm.verifyConfirmationScreen();
    }

    @QAFTestStep
    @Then("Dismiss Receive Money Confirmation and Wait for Account Summary")
    public void dismissConfirmationScreen() throws Exception {
        Logger.logStep("Verify Receive Money Confirmation Screen");
        receiveConfirm.dismissConfirmationScreen();
        accountSummary.waitForAccountsSummaryScreenToLoad();
    }

    @QAFTestStep
    @Then("Select 'Setup Now' to get to Auto Deposit Registration form.")
    public void navigateToAutoDepositForm() throws Exception {
        Logger.logStep("Select 'Setup Now' to get to Auto Deposit Registration form.");
        receiveConfirm.navigateToAutoDepositForm();
    }
}

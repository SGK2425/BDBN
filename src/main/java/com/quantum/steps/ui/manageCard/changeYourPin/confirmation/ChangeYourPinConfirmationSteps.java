package com.quantum.steps.ui.manageCard.changeYourPin.confirmation;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.When;

public class ChangeYourPinConfirmationSteps extends PageObject_Base {
    /**
     * Verify PIN Confirmation TakeOver
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Change Your Pin - Verify Change your PIN Confirmation TakeOver")
    public void verifyChangeYourPINConfirmationTakeOver() throws Exception {
        changeYourPinConfirmationInterface.verifyChangeYourPINConfirmationTakeOver();
    }
}

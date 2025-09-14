package com.quantum.steps.ui.openAccount;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.When;

public class OpenAccountSteps extends PageObject_Base {

    /**
     * Complete Step 1 of Open Account process
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Select Account Type index \"(.+)\" and complete step 1")
    public void completeStep1(String index) throws Exception {
        openAccount.completeStep1(Integer.parseInt(index));
    }

    /**
     * Complete Step 2 of Open Account process
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Confirm sole use of account and complete step 2")
    public void completeStep2() throws Exception {
        openAccount.completeStep2();
    }

    /**
     * Verify Personal Information on Step 3 of Open Account process
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify personal information on step 3")
    public void verifyPersonalInformation() throws Exception {
        openAccount.verifyPersonalInformation();
    }
}

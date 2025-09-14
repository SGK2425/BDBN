package com.quantum.steps.ui.onGuard;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class OnGuardSteps extends PageObject_Base {


    @QAFTestStep
    @When("^User Click on OnGuard card$")
    public void clickOnOnGuardCard() throws Exception {
        Logger.logStep("User Click on OnGuard card");
        onGuard.clickOnOnGuardCard();
    }

    @QAFTestStep
    @Then("^Verify OnGuard Modal$")
    public void verifyOnGuardModal() throws Exception{
        Logger.logStep("OnGuard modal validation");
        onGuard.verifyOnGuardModal();
    }

    @QAFTestStep
    @Then("^Verify OnGuard card is greyed out$")
    public void verifyOnGuardCardIsGreyedOut() throws Exception{
        Logger.logStep("OnGuard modal is not available");
        onGuard.verifyOnGuardCardIsGreyedOut();
    }
}

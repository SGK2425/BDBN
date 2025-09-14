package com.quantum.steps.ui.rioJump;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;

public class RioJumpSteps extends PageObject_Base {

    @QAFTestStep
    @Then("^Click on Rio Account$")
    public void clickOnRioAccount() throws Exception {
        Logger.logStep("Click on Rio Account");
        rioJump.clickOnRioAccount();
    }

    @QAFTestStep
    @Then("^Verify User is in Rio Page$")
    public void verifyUserIsInRioPage() throws Exception {
        rioJump.verifyUserIsInRioPageUI();
    }

    @QAFTestStep
    @And("^Click to go back to CDB Page$")
    public void clickToGoBackToCDBPage() throws Exception {
        rioJump.clickToGoBackToCDBPageFromRIOPage();
    }

    @QAFTestStep
    @And("^Click on SignOut in RIO App$")
    public void clickOnSignOutButtonInRIOApp() throws Exception {
        rioJump.signOutFromRioApp();
        experienceDialog.closeExperienceDialog();
    }
}

package com.quantum.steps.ui.reorderCheques;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;
import groovy.util.logging.Log;

public class ReorderChequesSteps extends PageObject_Base {

    @QAFTestStep
    @Then("^Setup Data for ReorderCheque Execution$")
    public void setupDataForReOrderChequeExecution() throws Exception {
        Logger.logStep("Initiating Data Setup");
        reorderCheques.setupExecutionData();
    }

    @QAFTestStep
    @And("Verify Reorder Cheque Step 1 Content")
    public void verifyReorderChequeStep1Content() throws Exception {
        Logger.logStep("Checking the Content of Reorder cheques Step 1");
        reorderCheques.verifyReorderChequesStep1Content();
    }

    @QAFTestStep
    @Then("^Verify User is on Reorder Cheques Step \"(.+)\"$")
    public void userIsOnReorderChequeTakeoverStepX(int currentStep) throws Exception{
        Logger.logStep(String.format("Verifying user is on Step %s of Reorder Cheques",currentStep));
        reorderCheques.verifyUserIsOnTakeoverStepX(currentStep);
    }

    @QAFTestStep
    @Then("^User Clicks Primary Button on Reorder Cheques Step \"(.+)\"$")
    public void clickPrimaryButtonOnReorderChequesStepX(int currentStep) throws Exception{
        Logger.logStep(String.format("Clicking on the Done button on Step %s of Reorder Cheques",currentStep));
        reorderCheques.clickPrimaryButtonOnStepX(currentStep);
    }

    @QAFTestStep
    @And ("Select Account from dropdown on ReorderCheques")
    public void selectAccountFromReorderCheques() throws Exception{
        Logger.logStep("Selecting first account from the Account dropdown on Reorder Cheques Step 1 of 3");
        reorderCheques.userSelectsFirstAccountFromDropdown();
    }

    @QAFTestStep
    @And ("Verify Inline error for Account on Reorder Cheques form")
    public void verifyMandatoryInlineErrOnReorderCheques() throws Exception{
        Logger.logStep("Validating Inline Error message for Accounts dropdown");
        reorderCheques.verifyAccountMandatoryInlineError();
    }

    @QAFTestStep
    @And("^User Clicks Cancel Button on Reorder Cheques Step \"(.+)\"$")
    public void clickCancelButtonReorderChequesStepX(int currentStep) throws Exception{
        Logger.logStep(String.format("Clicking Cancel button Step '%s'",currentStep));
        reorderCheques.clickOnCancelButtonReorderChequesStepX(currentStep);
    }

    @QAFTestStep
    @And("^User Clicks Leave Button on Reorder Cheques Step \"(.+)\"$")
    public void clickLeaveButtonReorderChequesStepX(int currentStep) throws Exception{
        Logger.logStep(String.format("Clicking Leave button Step '%s'",currentStep));
        reorderCheques.clickOnLeaveButtonReorderChequesStepX(currentStep);
    }

    @QAFTestStep
    @And("^User Clicks Stay Button on Reorder Cheques Step \"(.+)\"$")
    public void clickStayButtonReorderChequesStepX(int currentStep) throws Exception{
        Logger.logStep(String.format("Clicking Stay button Step '%s'",currentStep));
        reorderCheques.clickOnStayButtonReorderChequesStepX(currentStep);
    }

    @QAFTestStep
    @Then("^Verify Cancel banner content on Reorder Cheques Step \"(.+)\"$")
    public void verifyCancelBannerContentOnReorderCheques(int currentStep) throws Exception{
        Logger.logStep("Verifying the content of Cancel Banner");
        reorderCheques.verifyCancelBannerReorderChequesStepX(currentStep);
    }

    @QAFTestStep
    @And("^Verify content on Reorder Cheques- Step 2$")
    public void verifyReorderChequeStep2Content() throws Exception{
        Logger.logStep("Verifying the content on Reorder Cheques Step 2");
        reorderCheques.verifyReorderChequesStep2Content();
    }

    @QAFTestStep
    @And("^Validate Edit button functionality on Reorder Cheques - Step 2$")
    public void validateEditBtnFunctionality() throws Exception{
        Logger.logStep("Verifying Edit button functionality");
        reorderCheques.validateEditButtonFunctionalityReorderCheques();
    }

    @QAFTestStep
    @And("^Verify content on Reorder Cheques - Step 3$")
    public void verifyReorderChequesContentStep3() throws Exception{
        Logger.logStep("Verifying content on Reorder cheques Step 3");
        reorderCheques.verifyReorderChequesStep3Content();
    }
}
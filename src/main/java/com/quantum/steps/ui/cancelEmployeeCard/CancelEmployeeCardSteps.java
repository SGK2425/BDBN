package com.quantum.steps.ui.cancelEmployeeCard;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;

public class CancelEmployeeCardSteps extends PageObject_Base {

    @QAFTestStep
    @Then("^Get Eligible Accounts to be displayed$")
    public void setEligibleAccounts() throws Exception {
        Logger.logStep("Initiating Data Setup");
        cancelEmployeeCard.getAccountsEligibleInDropdown();
    }

    @QAFTestStep
    @Then("^Verify user is on Cancel Employee Card Step \"(.+)\"$")
    public void verifyUserIsOnCancelEmployeeCardStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Verifying user is on Step '%s' of Cancel Employee Card",currentStep));
        cancelEmployeeCard.verifyUserIsOnStepXOfCancelEmployeeCard(currentStep);
    }

    @QAFTestStep
    @Then("^Verify content on Cancel Employee Card Step 1$")
    public void verifyCancelEmployeeCardStep1() throws Exception {
        Logger.logStep("Verifying the content on Step 1 of Cancel Employee Card");
        cancelEmployeeCard.verifyContentOnCancelEmployeeCCStep1();
    }

    @QAFTestStep
    @Then("^User Clicks Primary Button on Cancel Employee Card Step \"(.+)\"$")
    public void clickPrimaryButtonOnCancelEmployeeCardStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Clicking on the primary button on Step %s of Cancel Employee Card",currentStep));
        cancelEmployeeCard.clickPrimaryButtonOnStepXOfCancelEmployeeCC(currentStep);
    }

    @QAFTestStep
    @And("^User Clicks Cancel Button on Cancel Employee Card - Step \"(.+)\"$")
    public void clickCancelButtonCancelEmployeeCardStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Clicking Cancel button Step '%s'",currentStep));
        cancelEmployeeCard.clickOnCancelButtonCancelEmployeeCardStepX(currentStep);
    }

    @QAFTestStep
    @And("^User Clicks Leave Button on Cancel Employee Card - Step \"(.+)\"$")
    public void clickLeaveButtonCancelEmployeeCardStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Clicking Leave button Step '%s'",currentStep));
        cancelEmployeeCard.clickOnLeaveButtonCancelEmployeeCardStepX(currentStep);
    }

    @QAFTestStep
    @And("^User Clicks Stay Button on Cancel Employee Card - Step \"(.+)\"$")
    public void clickStayButtonCancelEmployeeCardStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Clicking Stay button Step '%s'",currentStep));
        cancelEmployeeCard.clickOnStayButtonCancelEmployeeCardStepX(currentStep);
    }

    @QAFTestStep
    @Then("^Verify Cancel banner content on Cancel Employee Card - Step \"(.+)\"$")
    public void verifyCancelBannerContentCancelEmployeeCard(int currentStep) throws Exception {
        Logger.logStep("Verifying the content of Cancel Banner");
        cancelEmployeeCard.verifyCancelBannerCancelEmployeeCardStepX(currentStep);
    }

    @QAFTestStep
    @And("^Verify user selects CreditCard from the dropdown$")
    public void verifyUserSelectsCCFromDropdown() throws Exception {
        Logger.logStep("User selects a valid creditcard from the dropdown");
        cancelEmployeeCard.selectCreditcardInCancelEmployeeCardForm();
    }

    @QAFTestStep
    @Then("^Verify the inline error message when Account not selected$")
    public void verifyInlineErrCancelEmployeeCC() throws Exception {
        Logger.logStep("Verifying the inline error message when Credit card is not selected");
        cancelEmployeeCard.verifyCreditcardMandatoryInlineError();
    }

    @QAFTestStep
    @Then("^Verify content on Cancel Employee Card Step 2$")
    public void verifyContentOnCancelEmployeeCardStep2() throws Exception {
        Logger.logStep("Verifying content on Cancel Employee Card Step 2");
        cancelEmployeeCard.verifyContentOnStep2OfCancelEmployeeCard();
    }

    @QAFTestStep
    @Then("^Verify content on Cancel Employee Card Step 3$")
    public void verifyContentOnCancelEmployeeCardStep3() throws Exception {
        Logger.logStep("Verifying content on Cancel Employee Card Step 3");
        cancelEmployeeCard.verifyContentOnStep3OfCancelEmployeeCard();
    }

    @QAFTestStep
    @Then("^Verify the Edit button functionality on Step 2 of Cancel Employee Card$")
    public void verifyEditBtnCancelEmployeeCardStep2() throws Exception {
        Logger.logStep("Verifying the Edit CTA functionality on Cancel Employee Card -Step 2 ");
        cancelEmployeeCard.validateEditButtonFunctionalityCancelEmployeeCard();
    }
}

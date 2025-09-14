package com.quantum.steps.ui.manageCard.setupEmployeeCard;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;

public class SetupEmployeeCreditcardSteps extends PageObject_Base {

    @QAFTestStep
    @And("^Verify the content on Setup Employee Cards Step 1$")
    public void verifyContentOnSetupEmployeeCardStep1() throws Exception {
        Logger.logStep("Verify content and components on Setup Employee Cards Step 1");
        setupEmployeeCC.verifyContentOnSetupEmployeeCardStep1();
    }

    @QAFTestStep
    @Then("^Verify User is on Setup Employee Cards Step \"(.+)\"$")
    public void userIsOnSetupEmployeeCardStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Verifying user is on Step %s of Setup Employee Cards",currentStep));
        setupEmployeeCC.verifyUserIsOnStepXOfSetupEmployeeCard(currentStep);
    }

    @QAFTestStep
    @Then("^User Clicks Primary Button on Setup Employee Cards Step \"(.+)\"$")
    public void clickPrimaryButtonOnSetupEmployeeCardStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Clicking on the primary button on Step %s of Setup Employee Cards",currentStep));
        setupEmployeeCC.clickPrimaryButtonOnStepX(currentStep);
    }

    @QAFTestStep
    @And("^User Clicks Cancel Button on Setup Employee Cards - Step \"(.+)\"$")
    public void clickCancelButtonSetupEmployeeCardStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Clicking Cancel button Step '%s'",currentStep));
        setupEmployeeCC.clickOnCancelButtonSetupEmployeeCardStepX(currentStep);
    }

    @QAFTestStep
    @And("^User Clicks Leave Button on Setup Employee Cards - Step \"(.+)\"$")
    public void clickLeaveButtonSetupEmployeeCardStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Clicking Leave button Step '%s'",currentStep));
        setupEmployeeCC.clickOnLeaveButtonSetupEmployeeCardStepX(currentStep);
    }

    @QAFTestStep
    @And("^User Clicks Stay Button on Setup Employee Cards - Step \"(.+)\"$")
    public void clickStayButtonSetupEmployeeCardStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Clicking Stay button Step '%s'",currentStep));
        setupEmployeeCC.clickOnStayButtonSetupEmployeeCardStepX(currentStep);
    }

    @QAFTestStep
    @Then("^Verify Cancel banner content on Setup Employee Cards - Step \"(.+)\"$")
    public void verifyCancelBannerContentSetupEmployeeCard(int currentStep) throws Exception {
        Logger.logStep("Verifying the content of Cancel Banner");
        setupEmployeeCC.verifyCancelBannerSetupEmployeeCardStepX(currentStep);
    }

    @QAFTestStep
    @Then("^User enters valid data on Setup Employee cards form$")
    public void userEntersValidDataOnSetupEmployeeCardsStep1() throws Exception {
        Logger.logStep("Entering valid data on Setup employee cards Step 1");
        setupEmployeeCC.userEntersValidDataOnSetupEmployeeCardsStep1();
    }

    @QAFTestStep
    @And("^Verify the Errors on Setup Employee Card Step 1$")
    public void verifyErrorsOnSetupEmployeeCardsStep1() throws Exception {
        Logger.logStep("Checking errors on Setup Employee Card Step 1");
        setupEmployeeCC.verifyErrorsOnSetupEmployeeCardsStep1();
    }

    @QAFTestStep
    @And("^Verify Content on Setup Employee Card Step 2$")
    public void checkContentOnSetupEmployeeCardStep2() throws Exception {
        setupEmployeeCC.verifyContentOnSetupEmployeeCardStep2();
    }

    @QAFTestStep
    @And("^User Clicks on Edit on Setup Employee Card Step 2$")
    public void clickOnEditInSetupEmployeeCardStep2() throws Exception {
        setupEmployeeCC.clickOnEditInSetupEmployeeCardStep2();
    }

    @QAFTestStep
    @And("^Verify Content on Setup Employee Card Step 3$")
    public void verifyContentOnSetupEmployeeCardStep3() throws Exception {
        setupEmployeeCC.verifyContentOnSetupEmployeeCardStep3();
    }
}
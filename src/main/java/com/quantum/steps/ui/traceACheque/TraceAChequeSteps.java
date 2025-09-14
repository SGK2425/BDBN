package com.quantum.steps.ui.traceACheque;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;

public class TraceAChequeSteps extends PageObject_Base {

    @QAFTestStep
    @Then("^Setup Data for Trace a Cheque Execution$")
    public void setupDataForTraceACheque() throws Exception {
        Logger.logStep("Initiating Data Setup");
        traceACheque.setupExecutionDataForTraceACheque();
    }

    @QAFTestStep
    @And("^Verify the content on Trace a Cheque Step 1$")
    public void verifyContentOnTraceAChequeStep1() throws Exception {
        Logger.logStep("Verify content and components on Trace a cheque Step 1");
        traceACheque.verifyContentOnTraceAChequeStep1();
    }

    @QAFTestStep
    @Then("^Verify User is on Trace a Cheque Step \"(.+)\"$")
    public void userIsOnTraceAChequeStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Verifying user is on Step %s of Trace a Cheque",currentStep));
       traceACheque.verifyUserIsOnTakeoverStepX(currentStep);
    }

    @QAFTestStep
    @Then("^User Clicks Primary Button on Trace a Cheque Step \"(.+)\"$")
    public void clickPrimaryButtonOnTraceAChequeStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Clicking on the primary button on Step %s of Trace a cheque",currentStep));
        traceACheque.clickPrimaryButtonOnStepX(currentStep);
    }

    @QAFTestStep
    @And("^User Clicks Cancel Button on Trace a Cheque - Step \"(.+)\"$")
    public void clickCancelButtonTraceAChequeStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Clicking Cancel button Step '%s'",currentStep));
        traceACheque.clickOnCancelButtonTraceAChequeStepX(currentStep);
    }

    @QAFTestStep
    @And("^User Clicks Leave Button on Trace a Cheque - Step \"(.+)\"$")
    public void clickLeaveButtonTraceAChequeStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Clicking Leave button Step '%s'",currentStep));
        traceACheque.clickOnLeaveButtonTraceAChequeStepX(currentStep);
    }

    @QAFTestStep
    @And("^User Clicks Stay Button on Trace a Cheque - Step \"(.+)\"$")
    public void clickStayButtonTraceAChequeStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Clicking Stay button Step '%s'",currentStep));
        traceACheque.clickOnStayButtonTraceAChequeStepX(currentStep);
    }

    @QAFTestStep
    @Then("^Verify Cancel banner content on Trace a Cheque - Step \"(.+)\"$")
    public void verifyCancelBannerContentTraceACheque(int currentStep) throws Exception {
        Logger.logStep("Verifying the content of Cancel Banner");
        traceACheque.verifyCancelBannerTraceAChequeStepX(currentStep);
    }

    @QAFTestStep
    @And("^User enters valid data on Trace a Cheque$")
    public void userEntersValidDateTraceACheque() throws Exception {
        Logger.logStep("Entering valid data on Trace a Cheque- Step 1 fields");
        traceACheque.selectAccountInTraceAChequeForm();
        traceACheque.enterChequeNumberInTraceAChequeStep1(Integer.toString(getRandomNumber(1,9999)));
        traceACheque.enterAmountInTraceAChequeStep1(AutomationData.generateRandomAmount());
        traceACheque.selectDateInTraceAChequeForm();
    }

    @QAFTestStep
    @Then("^Verify the errors on Trace a Cheque Step 1$")
    public void verifyErrorsOnTraceACheque() throws Exception {
        Logger.logStep("Verifying the errors on Trace a cheque Step 1");
        traceACheque.verifyErrorsOnTraceAChequeStep1();
    }

    @QAFTestStep
    @And("^Verify the Content on Trace a Cheque Step 2$")
    public void verifyContentOnTraceAChequeStep2() throws Exception {
        Logger.logStep("Checking the Content on Trace a Cheque Step 2");
        traceACheque.verifyContentOnTraceAChequeStep2();
    }

    @QAFTestStep
    @And("^Click on Edit Button on Trace a Cheque Step 2$")
    public void clickOnEditBtnOnTraceAChequeStep2() throws Exception {
        Logger.logStep("Clicking on Edit Button on Step 2");
        traceACheque.clickOnEditBtnOnTraceAChequeStep2();
    }

    @QAFTestStep
    @And("^Verify the Content on Trace a Cheque Step 3$")
    public void verifyContentOnTraceAChequeStep3() throws Exception {
        Logger.logStep("Checking the Content on Trace a Cheque Step 3");
        traceACheque.verifyContentOnTraceAChequeStep3();
    }
}
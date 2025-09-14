package com.quantum.steps.ui.emt.requestMoney.confirmation;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.qmetry.qaf.automation.step.QAFTestStepProvider;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.Then;

@QAFTestStepProvider

public class RequestMoneyConfirmationSteps extends PageObject_Base {

    /**
     * Verify the contents are as per the confirmation screen copy And Selects the All DOne Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Confirmation Screen Content and Select All done Button")
    public void verifyContentAndSelectAllDoneButton() throws Exception {
        Logger.logComment("Verify Confirmation Screen Content And Select All Done Button");
        requestMoneyConfirmation.verifyContentAndSelectAllDoneButton();
    }

    /**
     * Verify the contents are as per the confirmation screen copy And Selects the Send Another Request Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Confirmation Screen Content and Select Send Another Request Button")
    public void verifyContentAndSelectSendAnotherRequestButton() throws Exception {
        Logger.logComment("Verify Confirmation Screen Content And Select Send Another Button");
        requestMoneyConfirmation.verifyContentAndSelectSendAnotherRequestButton();
    }

    /**
     * Verify the contents are as per the confirmation screen copy
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Confirmation Screen Content")
    public void verifyConfirmationContent() throws Exception {
        Logger.logComment("Verify Confirmation Screen Content");
        requestMoneyConfirmation.verifyConfirmationContent();
    }

    /**
     * Selects the Send Another Request Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select Send Another Request Button")
    public void selectSendAnotherRequestButton() throws Exception {
        Logger.logComment("Select Send Another Request Button");
        requestMoneyConfirmation.selectSendAnotherRequestButton();
    }

    /**
     * Verify the contents are as per the confirmation screen copy And Selects the May Be Later Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Confirmation Screen Content and Select May Be Later Button")
    public void verifyContentAndSelectMayBeLaterButton() throws Exception {
        Logger.logComment("Verify Confirmation Screen Content And Select May Be Later Button");
        requestMoneyConfirmation.verifyContentAndSelectMayBeLaterButton();
    }

    /**
     * Verify the contents are as per the confirmation screen copy And Selects the View Requests Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Confirmation Screen Content and Select view Request Button")
    public void verifyContentAndSelectViewRequestsButton() throws Exception {
        Logger.logComment("Verify Confirmation Screen Content And Select View Requests Button");
        requestMoneyConfirmation.verifyContentAndSelectViewRequestsButton();
    }

    /**
     * Verify the contents are as per the confirmation screen copy And Selects the May Be Later Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Confirmation Screen Content and Select Not Now Request Button")
    public void verifyContentAndSelectNotNowButton() throws Exception {
        Logger.logComment("Verify Confirmation Screen Content And Select Not Now Button");
        requestMoneyConfirmation.verifyContentAndSelectNotNowButton();
    }

    /**
     * Verify the contents are as per the confirmation screen copy And  Selects the Send New Requests Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Confirmation Screen Content and Select Send New Request Button")
    public void verifyContentAndSelectSendNewRequestsButton() throws Exception {
        Logger.logComment("Verify Confirmation Screen Content And Selects Send New Requests  Button");
        requestMoneyConfirmation.verifyContentAndSelectSendNewRequestsButton();
    }

    /**
     * Selects All Done Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select All Done Button")
    public void selectAllDoneButton() throws Exception {
        Logger.logComment("Select All Done Button in Confirmation Screen");
        requestMoneyConfirmation.selectAllDoneButton();
    }

    @QAFTestStep
    @Then("BOS - EMT : Cancel newly created EMT Money Request")
    public void cancelNewEMTMoneyRequest() throws Exception {
        Logger.logComment("Cancel Money Request");
        requestMoneyConfirmation.bosCancelMoneyRequest();
    }
}
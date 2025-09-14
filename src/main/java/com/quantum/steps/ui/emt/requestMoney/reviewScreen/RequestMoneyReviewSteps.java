package com.quantum.steps.ui.emt.requestMoney.reviewScreen;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.qmetry.qaf.automation.step.QAFTestStepProvider;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.Then;

@QAFTestStepProvider

public class RequestMoneyReviewSteps extends PageObject_Base {

    /**
     * Selects the send request button in Request Money verification screen and verify the data are same as in Request Money Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select Send Request Button")
    public void selectSendRequestButton() throws Exception {
        requestMoneyReview.selectSendRequestButton();
    }

    /**
     * Verify the contents are as per the verification screen copy And Selects the Send Request Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Request Money Success Screen Content and Select Send Request Button")
    public void verifyContentAndSelectSendRequestButton() throws Exception {
        Logger.logComment("Verify Confirmation Screen Content And Select Send Request Button");
        requestMoneyReview.verifyContentAndSelectSendRequestButton();
    }

    /**
     * Verify the contents are as per the verification screen copy And Selects the Send Request Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Verification Screen Content")
    public void verifyContent() throws Exception {
        Logger.logComment("Verify Review and Confirm Screen Content");
        requestMoneyReview.verifyContent();
        verifyRequestMoneyDetails();
    }

    /**
     * Selects the send request button in Request Money verification screen and verify the data are same as in Request Money Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Request Money Details in Verification Page")
    public void verifyRequestMoneyDetails() throws Exception {
        Logger.logComment("Verify Request Money Verification Page Details");
        requestMoneyReview.verifyRequestMoneyDetails();
    }
}
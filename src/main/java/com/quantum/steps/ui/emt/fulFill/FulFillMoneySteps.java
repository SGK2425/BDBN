package com.quantum.steps.ui.emt.fulFill;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.Then;

public class FulFillMoneySteps extends PageObject_Base {

    @QAFTestStep
    @Then("Send a Money Request via API and use token to Navigate to FulFill Money Form")
    public void apiRequestMoneyAndNavigateToFulFillMoneyForm() throws Exception {
        Logger.logStep("Send Money Request via API and Navigate to FulFill Money Form");
        String token = fulFillMoney.getFulFillToken();
        fulFillMoney.navigateToFulFillForm(token);
    }

    @QAFTestStep
    @Then("Verify FulFill Money form and Inline Errors")
    public void verifyFulFillMoneyForm() throws Exception {
        Logger.logStep("Verify FulFill Money form with Inline errors");
        fulFillMoney.verifyFulFillMoneyForm();
    }

    @QAFTestStep
    @Then("Select Account in FulFill Money form and Proceed to Review")
    public void fillFulFillMoneyFormAndProceed() throws Exception {
        Logger.logStep("Select Account, Enter Message in FulFill Money form and Proceed to Review");
        fulFillMoney.fillFulFillMoneyFormAndProceed();
    }

    @QAFTestStep
    @Then("Verify FulFill Money Review screen and Select Accept Request")
    public void verifyFulFillMoneyReviewScreenAndProceed() throws Exception {
        Logger.logStep("Verify FulFill Money Review Screen. Select Proceed Button on Review Screen");
        fulFillMoney.verifyReviewScreen();
        fulFillMoney.acceptRequest();
    }

    @QAFTestStep
    @Then("Wait and Verify FulFill Money Confirmation screen")
    public void verifyFulFillMoneyConfirmationScreen() throws Exception {
        Logger.logStep("Verify FulFill Money Confirmation Screen");
        fulFillMoney.waitForConfirmationScreenToLoad();
        fulFillMoney.verifyConfirmationScreen();
    }

    @QAFTestStep
    @Then("Dismiss FulFill Money Confirmation and Wait for Account Summary")
    public void dismissFulFillConfirmationScreen() throws Exception {
        Logger.logStep("Click on Done FullFill Money confirmation screen");
        fulFillMoney.doneConfirmationScreen();
    }

    @QAFTestStep
    @Then("BOS: Get Details for the money fulfill request for the token")
    public void bosInitFulfillAPIGetDetailsForToken() throws Exception {
        Logger.logStep("Get Money Fulfilled Details for the token");
        fulFillMoney.bosInitFulfillMoneyRequestDetailsForToken();
    }

    @QAFTestStep
    @Then("Use an Invalid token to Navigate to FulFill Money Form")
    public void invalidTokenNavigateToFulFillMoneyForm() throws Exception {
        Logger.logStep("Use an Invalid token to Navigate to FulFill Money Form");
        fulFillMoney.navigateToFulFillForm(AutomationData.invalidETransferToken);
    }

    /**
     * Verify 'Request is being responded to by the same bank card that sent it' Error Landing page
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify 'Request is being responded to by the same bank card that sent it' Error Landing page")
    public void verifyRequestRespondedBySameCardLandingPage() throws Exception {
        Logger.logAction("Verify 'Request is being responded to by the same bank card that sent it' Error Landing page");
        fulFillMoney.verifyFulfillRespondedSameCardError();
    }

    /**
     * Verify 'Invalid Fulfill Token' Error Landing page
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify 'Invalid Fulfill Token' Error Landing page")
    public void verifyInvalidFulfillTokenLandingPage() throws Exception {
        Logger.logAction("Verify 'Invalid Fulfill Token' Error Landing page");
        fulFillMoney.verifyInvalidFulfillTokenError();
    }
}

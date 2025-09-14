package com.quantum.steps.ui.emt.receive.review;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.Then;

public class ReceiveMoneyReviewSteps extends PageObject_Base {

    @QAFTestStep
    @Then("Verify Receive Money Review screen and Select Deposit Money")
    public void verifyReceiveMoneyReviewScreenAndProceed() throws Exception {
        Logger.logStep("Verify Receive Money Review Screen. Select Deposit Money");
        receiveReview.verifyReviewScreen();
        receiveReview.depositMoney();
    }
}

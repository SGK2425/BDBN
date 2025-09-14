/**
 * @Author - Created by Rama Reddy on 4th Sep, 2019
 * * This class is used to verify Send Money Review screen, all details displayed on form match with user input on previous screen and submit the details
 */
package com.quantum.steps.ui.emt.sendMoney.reviewScreen;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.Then;

public class SendMoneyReviewSteps extends PageObject_Base {

    /**
     * Wait for review and confirm screen to load
     * @throws Exception
     */
    @QAFTestStep
    @Then("Wait for Review and Confirm screen to load")
    public void waitForReviewAndConfirmScreen() throws Exception {
        Logger.logAction("Wait for review and confirm screen to load");
        sendMoneyReview.waitForReviewScreenToLoad();
    }

    /**
     * Verify the Send Money Review & Confirm screen
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Send Money review screen displayed as expected")
    public void verifyReviewScreen() throws Exception {
        Logger.logAction("Verify Send money Review and confirm screen");
        sendMoneyReview.verifyReviewScreen();
    }

    /**
     * Verify details displayed on Send Money Review & Confirm screen matches with Send money input screen
     * @throws Exception
     */
    @QAFTestStep
    @Then("Send Money details displayed on review screen matches with user input on Send Money form")
    public void verifySendMoneyReviewScreenValues() throws Exception {
        Logger.logAction("Verify all the details displayed on Send Money form match with user input screen");
        sendMoneyReview.verifySendMoneyReviewScreenValues();
    }

    /**
     * Submit Review and confirm screen details of EMT transaction
     * @throws Exception
     */
    @QAFTestStep
    @Then("Submit the Review and confirm details")
    public void submitReviewAndConfirmScreen() throws Exception {
        Logger.logAction("Submit review and confirm screen");
        sendMoneyReview.submitReviewAndConfirmScreen();
    }
}

/**
 * Account Summary steps to be used by feature files / scripts to be defined in here. Created by Vivek Gupta - 2nd March 2021
 */
package com.quantum.steps.ui.transactionDetails;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.Then;

public class CreditCardTransactionDetailsSteps extends PageObject_Base {
    /**
     * User is on Credit Card Transaction Details Page
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("User is on Credit Card Transaction Details Page")
    public void userOnCreditCardTransactionDetailsPage() throws Exception {
        Logger.logStep("User is on Credit Card Transaction Details Page");
        creditCardTransactionDetails.userOnDetailsPage();
    }

    /**
     * Verify Dispute Credit Card Transaction Modal Opened
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Dispute Credit Card Transaction Modal Opened")
    public void verifyDisputeCreditCardTransactionModalOpened() throws Exception {
        Logger.logStep("Verify Dispute Credit Card Transaction Modal Opened");
        creditCardTransactionDetails.verifyDisputeTransactionModalOpened();
    }

    /**
     * Verify Dispute Credit Card Transaction Modal Components
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Dispute Credit Card Transaction Modal Components")
    public void verifyDisputeCreditCardTransactionModalComponents() throws Exception {
        Logger.logStep("Verify Dispute Credit Card Transaction Modal Components");
        creditCardTransactionDetails.verifyDisputeTransactionModalComponents();
    }

    /**
     * User Click on Primary Button on Dispute Credit Card Transaction Modal
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("User Click on Primary Button on Dispute Credit Card Transaction Modal")
    public void userClickPrimaryButtonOnDisputeCreditCardTransactionModal() throws Exception {
        Logger.logStep("User Click on Primary Button on Dispute Credit Card Transaction Modal");
        creditCardTransactionDetails.userClickPrimaryButtonOnTransactionModal();
    }

    /**
     * Verify Non Disputable Transaction Message Displayed on Credit Card Transaction Details Page
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Non Disputable Transaction Message Displayed on Credit Card Transaction Details Page")
    public void verifyNonDisputableTransactionMessageDisplayedOnCreditCardTransactionDetails() throws Exception {
        Logger.logStep("Verify Non Disputable Transaction Message Displayed on Credit Card Transaction Details Page");
        creditCardTransactionDetails.verifyNonDisputableTransactionMessage();
    }
}

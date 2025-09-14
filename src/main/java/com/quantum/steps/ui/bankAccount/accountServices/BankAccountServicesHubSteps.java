package com.quantum.steps.ui.bankAccount.accountServices;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;

public class BankAccountServicesHubSteps extends PageObject_Base {
    /**
     * User is on Bank Account Services Hub Page
     * @throws Exception
     */
    @QAFTestStep
    @Then("^User is on Bank Account Services Hub Page$")
    public void userIsOnBankAccountServicesHubPage() throws Exception {
        Logger.logStep("User is on Bank Account Services Hub Page");
        bankAccountServices.userIsOnBankAccountServicesHubPage();
    }

    /**
     * Verify Stop Payment Card Title
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Stop Payment Card Title$")
    public void verifyStopPaymentCardTitle() throws Exception {
        Logger.logStep("Verify Stop Payment Card Title");
        bankAccountServices.verifyStopPaymentCardTitle();
    }

    /**
     * Verify Stop Payment Card Description
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Stop Payment Card Description$")
    public void verifyStopPaymentCardDescription() throws Exception {
        Logger.logStep("Verify Auto Pay Credit Card Bill Description");
        bankAccountServices.verifyStopPaymentCardDescription();
    }

    /**
     * User Click on Stop Payment Card From Account Services Hub Page
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Stop Payment Card From Manage Page$")
    public void clickOnStopPaymentCard() throws Exception {
        Logger.logStep("Verify Stop Payment Card Link");
        bankAccountServices.clickOnStopPaymentCard();
    }
}

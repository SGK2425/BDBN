package com.quantum.steps.ui.mortgageAccount.payments;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.When;

public class MortgagePaymentsHubPageSteps extends PageObject_Base {
    /**
     * User is on Mortgage Account Payments Hub Page
     * @throws Exception
     */
    @QAFTestStep
    @When("^User is on Mortgage Account Payments Hub Page$")
    public void verifyUserOnMortgageAccountPaymentsHubPage() throws Exception {
        Logger.logStep("User is on Mortgage Account Payments Hub Page");
        mortgagePaymentsHubPage.verifyUserOnHubPage();
    }

    /**
     * Verify Lump Sum Payment Card Title
     * @throws Exception
     */
    @QAFTestStep
    @When("^Verify Lump Sum Payment Card Title$")
    public void verifyLumpSumPaymentCardTitleOnAccountPaymentsHubPage() throws Exception {
        Logger.logStep("Verify Lump Sum Payment Card Title");
        mortgagePaymentsHubPage.verifyLumpSumPaymentCardTitle();
    }

    /**
     * Verify Lump Sum Payment Card Description
     * @throws Exception
     */
    @QAFTestStep
    @When("^Verify Lump Sum Payment Card Description$")
    public void verifyLumpSumPaymentCardDescriptionOnAccountPaymentsHubPage() throws Exception {
        Logger.logStep("Verify Lump Sum Payment Card Description");
        mortgagePaymentsHubPage.verifyLumpSumPaymentCardDescription();
    }

    /**
     * User Click on Lump Sum Payment Card Link
     * @throws Exception
     */
    @QAFTestStep
    @When("^User Click on Lump Sum Payment Card Link$")
    public void clickOnLumpSumPaymentCardLinkOnAccountPaymentsHubPage() throws Exception {
        Logger.logStep("User Click on Lump Sum Payment Card Link");
        mortgagePaymentsHubPage.clickOnLumpSumPaymentCard();
    }

    /**
     * Verify Increase Mortgage Payment Card Title
     * @throws Exception
     */
    @QAFTestStep
    @When("^Verify Increase Mortgage Payment Card Title$")
    public void verifyIncreaseMortgagePaymentCardTitleOnAccountPaymentsHubPage() throws Exception {
        Logger.logStep("Verify Increase Mortgage Payment Card Title");
        mortgagePaymentsHubPage.verifyIncreaseMortgagePaymentCardTitle();
    }

    /**
     * Verify Lump Sum Payment Card Description
     * @throws Exception
     */
    @QAFTestStep
    @When("^Verify Increase Mortgage Payment Card Description$")
    public void verifyIncreaseMortgagePaymentCardDescriptionOnAccountPaymentsHubPage() throws Exception {
        Logger.logStep("Verify Increase Mortgage Payment Card Description");
        mortgagePaymentsHubPage.verifyIncreaseMortgagePaymentCardDescription();
    }

    /**
     * User Click on Increase Mortgage Payment Card Link
     * @throws Exception
     */
    @QAFTestStep
    @When("^User Click on Increase Mortgage Payment Card Link$")
    public void clickOnIncreaseMortgagePaymentCardLinkOnAccountPaymentsHubPage() throws Exception {
        Logger.logStep("User Click on Increase Mortgage Payment Card Link");
        mortgagePaymentsHubPage.clickOnIncreaseMortgagePaymentCard();
    }

    /**
     * Verify Skip Mortgage Payment Card Title
     * @throws Exception
     */
    @QAFTestStep
    @When("^Verify Skip Mortgage Payment Card Title$")
    public void verifySkipMortgagePaymentCardTitleOnAccountPaymentsHubPage() throws Exception {
        Logger.logStep("Verify Skip Mortgage Payment Card Title");
        mortgagePaymentsHubPage.verifySkipMortgagePaymentCardTitle();
    }

    /**
     * Verify Skip Mortgage Payment Card Description
     * @throws Exception
     */
    @QAFTestStep
    @When("^Verify Skip Mortgage Payment Card Description$")
    public void verifySkipMortgagePaymentCardDescriptionOnAccountPaymentsHubPage() throws Exception {
        Logger.logStep("Verify Skip Mortgage Payment Card Description");
        mortgagePaymentsHubPage.verifySkipMortgagePaymentCardDescription();
    }

    /**
     * User Click on Skip Mortgage Payment Card Link
     * @throws Exception
     */
    @QAFTestStep
    @When("^User Click on Skip Mortgage Payment Card Link$")
    public void clickOnSkipMortgagePaymentCardLinkOnAccountPaymentsHubPage() throws Exception {
        Logger.logStep("User Click on Skip Mortgage Payment Card Link");
        mortgagePaymentsHubPage.clickOnSkipMortgagePaymentCard();
    }

    /**
     * Exit Takeover on Mortgage Account Payments Hub Page
     * @throws Exception
     */
    @QAFTestStep
    @And("^Exit Takeover on Mortgage Account Payments Hub Page$")
    public void exitTakeoverOnMortgageAccountPaymentsPage() throws Exception {
        Logger.logStep("Exit Takeover on Mortgage Account Payments Hub Page");
        mortgagePaymentsHubPage.exitTakeover();
    }
}

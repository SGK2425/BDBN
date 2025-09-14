package com.quantum.steps.ui.creditCardStatements;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.qmetry.qaf.automation.step.QAFTestStepProvider;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

@QAFTestStepProvider
public class CreditCardStatementsHubSteps extends PageObject_Base {

    /**
     * User Click on Credit Card Statements Tab on Account Details
     * @throws Exception
     */
    @QAFTestStep
    @When("^User Click on Credit Card Statements Tab on Account Details$")
    public void clickCreditCardStatementsTab() throws Exception {
        Logger.logStep("User Click on Credit Card Statements Tab on Account Details");
        creditCardStatements.clickCreditCardStatementsTab();
    }

    /**
     * Verify Credit Card Statements Tab Title on Account Details
     * @throws Exception
     */
    @QAFTestStep
    @When("^Verify Credit Card Statements Tab Title on Account Details$")
    public void verifyCreditCardStatementsTabTitle() throws Exception {
        Logger.logStep("Verify Credit Card Statements Tab Title on Account Details");
        creditCardStatements.verifyCreditCardStatementsTabTitle();
    }

    /**
     * User is on Credit Card Statements Hub Page
     * @throws Exception
     */
    @QAFTestStep
    @When("^User is on Credit Card Statements Hub Page$")
    public void userOnCreditCardStatementsHubPage() throws Exception {
        Logger.logStep("User is on Credit Card Statements Hub Page");
        creditCardStatements.verifyCreditCardStatementsTabTitle();
    }

    /**
     * Verify Request Paper Statement Card on Credit Card Statements Hub Page
     * @throws Exception
     */
    @QAFTestStep
    @When("^Verify Request Paper Statement Card on Credit Card Statements Hub Page$")
    public void verifyRequestPaperStatementCard() throws Exception {
        Logger.logStep("Verify Request Paper Statement Card on Credit Card Statements Hub Page");
        creditCardStatements.verifyRequestPaperStatementCard();
    }

    /**
     * User Click on Request Paper Statement Card on Credit Card Statements Hub Page
     * @throws Exception
     */
    @QAFTestStep
    @When("^User Click on Request Paper Statement Card on Credit Card Statements Hub Page$")
    public void clickOnRequestPaperStatementCard() throws Exception {
        Logger.logStep("User Click on Request Paper Statement Card on Credit Card Statements Hub Page");
        creditCardStatements.clickOnRequestPaperStatementCard();
    }

    /**
     * Click X to Close Popup and Verify Popup Closed on on Credit Card Statements Hub Page
     * @throws Exception
     */
    @QAFTestStep
    @When("^Click X to Close Popup and Verify Popup Closed on on Credit Card Statements Hub Page$")
    public void closePopupAndVerifyPopupClosed() throws Exception {
        Logger.logStep("Click X to Close Popup and Verify Popup Closed on on Credit Card Statements Hub Page");
        creditCardStatements.closePopupAndVerifyPopupClosed();
    }


    /**
     * Verify Error Message for RSA Locked
     */
    @QAFTestStep
    @Then("^Verify Error Messages on Statement Hub Page$")
    public void verifyErrorMessages() throws Exception {
        Logger.logStep("Verify Error Messages on Statement Hub Page");
        creditCardStatements.verifyErrorMessages();
    }
}

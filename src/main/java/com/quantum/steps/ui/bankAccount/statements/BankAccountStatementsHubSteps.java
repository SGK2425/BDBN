package com.quantum.steps.ui.bankAccount.statements;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class BankAccountStatementsHubSteps extends PageObject_Base {
    /**
     * User is on Bank Account Statements Hub Page
     * @throws Exception
     */
    @QAFTestStep
    @Then("^User is on Bank Account Statements Hub Page$")
    public void userIsOnBankAccountStatementsHubPage() throws Exception {
        Logger.logStep("User is on Bank Account Statements Hub Page");
        bankAccountStatementsHub.userIsOnBankAccountStatementsHubPage();
    }

    /**
     * Verify Consolidate Statements Card Title
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Consolidate Statements Card Title$")
    public void verifyConsolidateStatementsCardTitle() throws Exception {
        Logger.logStep("Verify Consolidate Statements Card Title");
        bankAccountStatementsHub.verifyConsolidateStatementsCardTitle();
    }

    /**
     * User Click on Consolidate Statements Card From Bank Account Statements Hub Page
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Consolidate Statements Card From Bank Account Statements Hub Page$")
    public void clickOnConsolidateStatementsCard() throws Exception {
        Logger.logStep("User Click on Consolidate Statements Card From Bank Account Statements Hub Page");
        bankAccountStatementsHub.clickOnConsolidateStatementsCard();
    }

    @QAFTestStep
    @When("User click on Change Statements Option")
    public void clickChangeStatementOption() throws Exception {
        Logger.logStep("User click on Change Statements Option");
        bankAccountStatementsHub.clickChangeStatementsOptions();
    }

    @QAFTestStep
    @Then("Verify Change Statements option")
    public void verifyChangeStatementsOption() throws Exception {
        Logger.logStep("Verify Change Statements option");
        bankAccountStatementsHub.verifyChangeStatementsOptions();
    }
}
package com.quantum.steps.ui.bankAccount.statements.consolidateStatements;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class ConsolidateStatementsSteps extends PageObject_Base {
    /**
     * Verify Consolidate Statements Takeover Opened
     * @throws Exception
     */
    @QAFTestStep
    @When("^Verify Consolidate Statements Takeover Opened$")
    public void verifyConsolidateStatementsTakeoverOpened() throws Exception {
        Logger.logStep("Verify Consolidate Statements Takeover Opened");
        consolidateStatements.verifyTakeoverOpenedOrClosed(true);
    }

    /**
     * Consolidate Statements Takeover Is Not Opened
     * @throws Exception
     */
    @QAFTestStep
    @Given("^Consolidate Statements Takeover Is Not Opened$")
    public void verifyConsolidateStatementsTakeoverNotOpened() throws Exception {
        Logger.logStep("Consolidate Statements Takeover Is Not Opened");
        consolidateStatements.verifyTakeoverOpenedOrClosed(false);
    }

    /**
     * User Close Consolidate Statements Takeover
     * @throws Exception
     */
    @QAFTestStep
    @Given("^User Close Consolidate Statements Takeover$")
    public void userCloseConsolidateStatementsTakeover() throws Exception {
        Logger.logStep("User Close Consolidate Statements Takeover");
        consolidateStatements.verifyTakeoverOpenedOrClosed(false);
    }

    /**
     * User is on Consolidate Statements Takeover on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Given("^User is on Consolidate Statements Takeover on Step \"(.+)\"$")
    public void userIsOnConsolidateStatementsTakeoverStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("User is on Consolidate Statements Takeover on Step %s", currentStep));
        consolidateStatements.verifyUserIsOnTakeoverStepX(currentStep);
    }

    /**
     * Verify Consolidate Statements Takeover on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Consolidate Statements Takeover on Step \"(.+)\"$")
    public void verifyConsolidateStatementsTakeoverOnStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Verify Consolidate Statements Takeover on Step %s", currentStep));
        consolidateStatements.verifyTakeoverOnStepX(currentStep);
    }

    /**
     * User Click on Consolidate Statements Primary Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Consolidate Statements Takeover Primary Button$")
    public void clickOnConsolidateStatementsTakeoverPrimaryButton() throws Exception {
        Logger.logStep(String.format("User Click on Consolidate Statements Primary Button"));
        consolidateStatements.clickOnTakeoverPrimaryButton();
    }

    /**
     * User Click on Consolidate Statements Takeover Exit Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Consolidate Statements Takeover Exit Button$")
    public void clickOnConsolidateStatementsTakeoverExitButton() throws Exception {
        Logger.logStep(String.format("User Click on Consolidate Statements Exit Button"));
        consolidateStatements.clickOnTakeoverExitButton();
    }

    /**
     * User Click on Consolidate Statements Takeover Edit Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Consolidate Statements Takeover Edit Button$")
    public void clickOnConsolidateStatementsTakeoverEditButton() throws Exception {
        Logger.logStep(String.format("User Click on Consolidate Statements Takeover Edit Button"));
        consolidateStatements.clickOnTakeoverEditButton();
    }

    /**
     * Verify Consolidate Statements Confirm Cancellation Components
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Consolidate Statements Confirm Cancellation Components$")
    public void verifyConsolidateStatementsConfirmCancellationComponents() throws Exception {
        Logger.logStep(String.format("Verify Consolidate Statements Confirm Cancellation Components"));
        consolidateStatements.verifyConfirmCancellationComponents();
    }

    /**
     * User Click on Consolidate Statements Confirm Cancellation Stay Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Consolidate Statements Confirm Cancellation Stay Button$")
    public void clickOnConsolidateStatementsTakeoverStayButton() throws Exception {
        Logger.logStep(String.format("User Click on Consolidate Statements Confirm Cancellation Stay Button"));
        consolidateStatements.clickOnTakeoverStayButton();
    }

    /**
     * User Click on Consolidate Statements Confirm Cancellation Leave Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Consolidate Statements Confirm Cancellation Leave Button$")
    public void clickOnConsolidateStatementsTakeoverLeaveButton() throws Exception {
        Logger.logStep(String.format("User Click on Consolidate Statements Confirm Cancellation Leave Button"));
        consolidateStatements.clickOnTakeoverLeaveButton();
    }

    /**
     * Verify Consolidate Statements Form Initial View
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Consolidate Statements Form Initial View$")
    public void verifyConsolidateStatementsFormInitialView() throws Exception {
        Logger.logStep(String.format("Verify Consolidate Statements Form Initial View"));
        consolidateStatements.verifyInitialView();
    }

    /**
     * User Initiate Consolidate Statements With "All/Individual" Option Selected
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Initiate Consolidate Statements With \"(.+)\" Option Selected$")
    public void initiateConsolidateStatements(String optionSelected) throws Exception {
        Logger.logStep(String.format("User Initiate Consolidate Statements With \"%s\" Option Selected", optionSelected));
        consolidateStatements.initiateConsolidateStatements(optionSelected);
    }

    /**
     * Verify Consolidate Statements Form Components
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Consolidate Statements Form Components$")
    public void verifyConsolidateStatementsFormComponents() throws Exception {
        Logger.logStep(String.format("Verify Consolidate Statements Form Components"));
        consolidateStatements.verifyFormComponents();
    }

    /**
     * User Enters Valid Data to Consolidate Statements Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Enters Valid Data to Consolidate Statements Form$")
    public void userEntersValidDataToConsolidateStatementsForm() throws Exception {
        Logger.logStep(String.format("User Enters Valid Data to Consolidate Statements Form"));
        consolidateStatements.userEntersValidDataToForm();
    }

    /**
     * Verify Consolidate Statements Details Based on Data Provided by User
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Consolidate Statements Details Based on Data Provided by User$")
    public void verifyConsolidateStatementsDetailsBasedOnDataProvidedByUser() throws Exception {
        Logger.logStep(String.format("Verify Consolidate Statements Details Based on Data Provided by User"));
        consolidateStatements.verifyDetailsBasedOnDataProvidedByUser();
    }

    /**
     * Verify Consolidate Statements Confirmation Details
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Consolidate Statements Confirmation Details$")
    public void verifyConsolidateStatementsConfirmationDetails() throws Exception {
        Logger.logStep(String.format("Verify Consolidate Statements Confirmation Details"));
        consolidateStatements.verifyConfirmationDetails();
    }

    /**
     * Verify Consolidate Statements Confirmation Reference Number
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Consolidate Statements Confirmation Reference Number$")
    public void verifyConsolidateStatementsConfirmationReferenceNumber() throws Exception {
        Logger.logStep(String.format("Verify Consolidate Statements Confirmation Reference Number"));
        consolidateStatements.verifyConfirmationReferenceNumber();
    }

    /**
     * Verify Consolidate Statements Required Field Validation
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Consolidate Statements Required Field Validation$")
    public void verifyConsolidateStatementsRequiredFieldValidation() throws Exception {
        Logger.logStep(String.format("Verify Consolidate Statements Required Field Validation"));
        consolidateStatements.verifyRequiredFieldValidation();
    }

    /**
     * Verify Consolidate Statements Form Data Still Persists
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Consolidate Statements Form Data Still Persists$")
    public void verifyConsolidateStatementsFormDataStillPersists() throws Exception {
        Logger.logStep(String.format("Verify Consolidate Statements Form Data Still Persists"));
        consolidateStatements.verifyFormDataStillPersists();
    }

    /**
     * User Reset Consolidate Statements Form Components
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Reset Consolidate Statements Form Components$")
    public void userResetConsolidateStatementsFormComponents() throws Exception {
        Logger.logStep(String.format("User Reset Consolidate Statements Form Components"));
        consolidateStatements.resetFormComponents();
    }
}
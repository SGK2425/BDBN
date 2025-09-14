package com.quantum.steps.ui.bankAccount.statements.changeStatementsOptions;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class ChangeStatementsOptionsSteps extends PageObject_Base {

    @QAFTestStep
    @Then("Verify User is on Make changes page")
    public void verifyChangeStatementOptionsStep1() throws Exception {
        Logger.logStep("Verify User is on Make changes page");
        changeStatementOptions.verifyTakeoverOnStepX(1);
    }

    @QAFTestStep
    @Then("Verify Primary Button is disabled")
    public void verifyPrimaryButtonDisabled() throws Exception {
        Logger.logStep("Verify Primary Button is disabled");
        changeStatementOptions.verifyPrimaryButtonIsDisabled();
    }

    @QAFTestStep
    @When("User click Change all to eStatements")
    public void changeAllToEStatements() throws Exception {
        Logger.logStep("User click Change all to eStatements");
        changeStatementOptions.clickChangeAllToEStatementsButton();
    }

    @QAFTestStep
    @When("Change Account Statement type to Paper")
    public void changeAccountStatementToPaper() throws Exception {
        Logger.logStep("Change Account Statement type to Paper");
        changeStatementOptions.changeAccountStatementTypeToPaper();
    }

    @QAFTestStep
    @When("Change Account Statement type to eStatement")
    public void changeAccountStatementToEStatement() throws Exception {
        Logger.logStep("Change Account Statement type to eStatement");
        changeStatementOptions.changeAccountStatementTypeToEStatement();
    }

    @QAFTestStep
    @Then("Verify User is on Verify changes page")
    public void verifyVerifyChangesPage() throws Exception {
        Logger.logStep("Verify User is on Verify changes page");
        changeStatementOptions.verifyUserIsOnTakeoverStepX(2);
    }

    @QAFTestStep
    @When("User click Cancel on Takeover")
    public void clickCancelOnTakeover() throws Exception {
        Logger.logStep("User click Cancel on Takeover");
        changeStatementOptions.clickExitButton();
    }

    @QAFTestStep
    @When("User Leave the Change statements flow")
    public void leaveChangeStatementsFlow() throws Exception {
        Logger.logStep("User Leave the Change statements flow");
        changeStatementOptions.clickOnTakeoverLeaveButton();
    }

    @QAFTestStep
    @When("User Stay on the Change statements flow")
    public void stayOnChangeStatementsFlow() throws Exception {
        Logger.logStep("User Stay on the Change statements flow");
        changeStatementOptions.clickOnTakeoverStayButton();
    }

    @QAFTestStep
    @When("User click Edit on Takeover")
    public void clickEditOnTakeover() throws Exception {
        Logger.logStep("User click Edit on Takeover");
        changeStatementOptions.clickEditButton();
    }

    @QAFTestStep
    @When("User click on Primary button")
    public void clickPrimaryButton() throws Exception {
        Logger.logStep("User click on Primary button");
        changeStatementOptions.clickPrimaryButton();
    }

    @QAFTestStep
    @Then("Verify Changes Header")
    public void verifyChangesHeader() throws Exception {
        Logger.logStep("Verify Changes Header");
        changeStatementOptions.verifyChangesHeader();
    }

    @QAFTestStep
    @Then("Verify Warning Banner for change eStatement to Paper")
    public void verifyWarningBanner() throws Exception {
        Logger.logStep("Verify Warning Banner for change eStatement to Paper");
        changeStatementOptions.verifyWarningBannerChangeEStatementToPaper();
        changeStatementOptions.verifyTermsAndConditionLinkManageStatements();
    }

    @QAFTestStep
    @Then("Verify Statement Type \"(.*?)\" changes for Account")
    public void verifyStatementTypeForAccount(String statementType) throws Exception {
        Logger.logStep("Verify Statement Type changes for Account");
        changeStatementOptions.verifyChangesForAccountNameAndStatementType(statementType);
    }

    @QAFTestStep
    @Then("Verify Terms And Condition Link Manage Statements")
    public void verifyTermsAndConditionLink() throws Exception {
        Logger.logStep("Verify Terms And Condition Link Manage Statements");
        changeStatementOptions.verifyTermsAndConditionLinkManageStatements();
    }

    @QAFTestStep
    @Then("Verify Confirmation Page Header and Content")
    public void verifyConfirmationPage() throws Exception {
        Logger.logStep("Verify Confirmation Page Header and Content");
        changeStatementOptions.verifyConfirmationHeaderAndContent();
    }

    @QAFTestStep
    @Then("Verify Reference Number")
    public void verifyReferenceNumber() throws Exception {
        Logger.logStep("Verify Reference Number");
        changeStatementOptions.verifyReferenceNumber();
    }

    @QAFTestStep
    @Then("Verify Print button is displayed")
    public void verifyPrintButton() throws Exception {
        Logger.logStep("Verify Print button is displayed");
        changeStatementOptions.verifyPrintButtonIsDisplayed();
    }

    @QAFTestStep
    @When("User click on Confirm changes")
    public void clickConfirmChanges() throws Exception {
        Logger.logStep("User click on Confirm changes");
        changeStatementOptions.clickConfirmChanges();
    }

    @QAFTestStep
    @Then("^User click on Terms and Conditions link and validate eterms and condition page$")
    public void userClickOnTermsAndConditionsLinkAndValidateETermsAndConditionPage() throws Exception {
        changeStatementOptions.userClickOnTermsAndConditionsLink();
    }

    @QAFTestStep
    @When("Click Terms and Conditions on Change Statement Options")
    public void clickTermsAndConditonsChangeStatement() throws Exception {
        Logger.logStep("Click Terms and Conditions on Change Statement Options");
        changeStatementOptions.clickTermsConditions();
    }

    @QAFTestStep
    @Then("Verify Terms and Conditions page on New tab")
    public void verifyTermsAndConditonsChangeStatementOnNewTab() throws Exception {
        Logger.logStep("Verify Terms and Conditions page on New tab");
        changeStatementOptions.verifyTermsConditionsNavigation();
    }

    @QAFTestStep
    @Then("Verify Print on Terms and Conditions modal")
    public void verifyTermsAndConditionModal() throws Exception {
        Logger.logStep("Verify Terms and Conditions modal");
        changeStatementOptions.verifyTermsModal();
    }

}

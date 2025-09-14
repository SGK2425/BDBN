package com.quantum.steps.ui.bankServices.viewStatements;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class ViewStatementsSteps extends PageObject_Base {

    @QAFTestStep
    @Then("Verify View Statements Header")
    public void verifyRIOStatementsHeader() throws Exception {
        Logger.logStep("Verify View Statements Header");
        viewStatements.verifyStatementsPageTitle();
    }

    @QAFTestStep
    @Then("Verify Back to Bank Services link")
    public void verifyBackToBankServicesLink() throws Exception {
        Logger.logStep("Verify Back to Bank Services link");
        viewStatements.verifyBackToServicesLink();
    }

    @QAFTestStep
    @When("Click Back to Bank Services Link")
    public void clickBackToBankServicesLink() throws Exception {
        Logger.logStep("Click Back to Bank Services Link");
        viewStatements.clickBackToServices();
    }

    @QAFTestStep
    @When("Select Account From Dropdown")
    public void selectAccountFromDropdown() throws Exception {
        Logger.logStep("Select Account From Dropdown");
        viewStatements.selectAccountFromDropdown();
    }

    @QAFTestStep
    @Then("Verify Year is displayed in eStatement Table")
    public void verifyCurrentYearIsDisplayed() throws Exception {
        Logger.logStep("Verify Current year is displayed in eStatement Table");
        viewStatements.verifyYearIsShownByDefault();
    }

    @QAFTestStep
    @Then("Verify Year on eStatement Table")
    public void verifyYearOnEStatementTable() throws Exception {
        Logger.logStep("Verify Year on eStatement Table");
        viewStatements.verifyStatementYearOnTable();
    }

    @QAFTestStep
    @When("Click on Filter button")
    public void clickFilterButton() throws Exception {
        Logger.logStep("Click on Filter button");
        viewStatements.clickFilterButton();
    }

    @QAFTestStep
    @When("Click Close Filter")
    public void clickCloseFilter() throws Exception {
        Logger.logStep("Click Close Filter");
        viewStatements.closeFilter();
    }

    @QAFTestStep
    @Then("Verify Filter Header")
    public void verifyFilterHeader() throws Exception {
        Logger.logStep("Verify Filter Header");
        viewStatements.verifyFilterHeader();
    }

    @QAFTestStep
    @When("Select Year from Filter")
    public void selectYearFromFilter() throws Exception {
        Logger.logStep("Select Year from Filter");
        viewStatements.selectYearFromFilter();
    }

    @QAFTestStep
    @Then("Verify eStatements are available")
    public void verifyEStatementAvailable() throws Exception {
        Logger.logStep("Verify eStatements are available");
        viewStatements.verifyEStatementTable();
    }

    @QAFTestStep
    @When("Click Apply Filter")
    public void clickApplyFilter() throws Exception {
        Logger.logStep("Click Apply Filter");
        viewStatements.applyFilter();
    }

    @QAFTestStep
    @When("Click Reset Filter")
    public void clickResetFilter() throws Exception {
        Logger.logStep("Click Reset Filter");
        viewStatements.resetFilter();
    }

    @QAFTestStep
    @Then("Download eStatement And Verify")
    public void downloadStatementAndVerify() throws Exception {
        Logger.logStep("Download eStatement And Verify");
        viewStatements.downloadStatement();
        viewStatements.verifyStatementDownload();
    }
}

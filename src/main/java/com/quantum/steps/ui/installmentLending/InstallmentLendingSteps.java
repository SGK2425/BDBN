/**
 * Installment Lending Tab & Active + Past plans tab steps to be used by feature files / scripts to be defined in here. Created by Samson Thiagarajan - 25 March 2022
 */
package com.quantum.steps.ui.installmentLending;


import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class InstallmentLendingSteps extends PageObject_Base {
    /**
     *  Wait for Installment Lending Tab to Load
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Wait For Installment Lending Tab to Load$")
    public void waitForInstallmentLendingTab() throws Exception {
        Logger.logStep("Wait For Installment Lending Tab to Load");
        installmentLending.waitForInstallmentLendingTab();
    }

    /**
     *  Click on Installment Lending Tab
     * @throws Exception
     */
    @QAFTestStep
    @When("^User Clicks on Installment Lending Tab$")
    public void clickInstallmentLendingTab() throws Exception {
        Logger.logStep("User Clicks on Installment Lending Tab");
        installmentLending.clickInstallmentLendingTab();
    }

    /**
     * Verify Installment Lending Tab Title
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Installment Lending Tab Title$")
    public void verifyInstallmentLendingTabTitle() throws Exception {
        Logger.logStep("Verify Installment Lending Tab Title");
        installmentLending.verifyInstallmentLendingTabTitle();
    }

    /**
     *  Wait for Active Plans Tab to Load
     * @throws Exception
     */
    @QAFTestStep
    @Given("^Wait For Active Plans Tab to Load$")
    public void waitForActivePlansTab() throws Exception {
        Logger.logStep("Wait For Active Plans Tab to Load");
        installmentLending.waitForActivePlansTab();
    }

    /**
     * Click Active Plans Tab
     * @throws Exception
     */
    @QAFTestStep
    @When("^User Clicks on Active Plans Tab$")
    public void clickActivePlansTab() throws Exception {
        Logger.logStep("User Clicks on Active Plans Tab");
        installmentLending.clickActivePlansTab();
    }

    /**
     * Verify Active Plans Tab Title
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Active Plans Tab Title$")
    public void verifyActivePlansTabTitle() throws Exception {
        Logger.logStep("Verify Active Plans Tab Title");
        installmentLending.verifyActivePlansTabTitle();
    }

    /**
     * verify Active Plans Tab Purchase Amount Column Text
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Active Plans Tab Purchase Amount Column Text$")
    public void verifyActivePlansTabPurchaseAmountColumnText() throws Exception {
        Logger.logStep("Verify Active Plans Tab Purchase Amount Column Text");
        installmentLending.verifyActivePlansTabPurchaseAmountColumnText();
    }

    /**
     * Verify Active Plans Tab Monthly Payment Column Text
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Active Plans Tab Monthly Payment Column Text$")
    public void verifyActivePlansTabMonthlyPaymentColumnText() throws Exception {
        Logger.logStep("Verify Active Plans Tab Monthly Payment Column Text");
        installmentLending.verifyActivePlansTabMonthlyPaymentColumnText();
    }

    /**
     * Verify Active Plans Tab Payments Left Column Text
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Active Plans Tab Payments Left Column Text$")
    public void verifyActivePlansTabPaymentsLeftColumnText() throws Exception {
        Logger.logStep("Verify Active Plans Tab Payments Left Column Text");
        installmentLending.verifyActivePlansTabPaymentsLeftColumnText();
    }

    /**
     *  Wait for Past Plans Tab to Load
     * @throws Exception
     */
    @QAFTestStep
    @When("^Wait For Past Plans Tab to Load$")
    public void waitForPastPlansTabToLoad() throws Exception {
        Logger.logStep("Wait For Past Plans Tab to Load");
        installmentLending.waitForPastPlansTabToLoad();
    }

    /**
     * User Clicks Past Plans Tab
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Clicks Past Plans Tab$")
    public void clickPastPlansTab() throws Exception {
        Logger.logStep("User Clicks Past Plans Tab");
        installmentLending.clickPastPlansTab();
    }

    /**
     * verify Past Plans Tab Title
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Past Plans Tab Title$")
    public void verifyPastPlansTabTitle() throws Exception {
        Logger.logStep("verify Past Plans Tab Title");
        installmentLending.verifyPastPlansTabTitle();
    }

    /**
     * Verify Past Plans Tab Name Column Text
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Past Plans Tab Name Column Text$")
    public void verifyPastPlansTabNameColumnText() throws Exception {
        Logger.logStep("Verify Past Plans Tab Name Column Text");
        installmentLending.verifyPastPlansTabNameColumnText();
    }

    /**
     * Verify Past Plans Tab Date Ended Column Text
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Past Plans Tab Date Ended Column Text$")
    public void verifyPastPlansTabDateEndedColumnText() throws Exception {
        Logger.logStep("Verify Past Plans Tab Date Ended Column Text");
        installmentLending.verifyPastPlansTabDateEndedColumnText();
    }

    /**
     * Verify Past Plans Tab Total Paid Column Text
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Past Plans Tab Total Paid Column Text$")
    public void verifyPastPlansTabTotalPaidColumnText() throws Exception {
        Logger.logStep("Verify Past Plans Tab Total Paid Column Text");
        installmentLending.verifyPastPlansTabTotalPaidColumnText();
    }

    /**
     * verify Create A Plan CTA Text
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Create A Plan CTA Text$")
    public void verifyCreateAPlanCTAText() throws Exception {
        Logger.logStep("verify Create A Plan CTA Text");
        installmentLending.verifyCreateAPlanCTAText();
    }
}

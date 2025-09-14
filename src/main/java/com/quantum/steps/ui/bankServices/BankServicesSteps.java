/**
 * Account Summary steps to be used by feature files / scripts to be defined in here. Created by Vivek Gupta - 2nd March 2021
 */
package com.quantum.steps.ui.bankServices;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class BankServicesSteps extends PageObject_Base {

    @QAFTestStep
    @Then("^Navigate to Link Your Account page$")
    public void navigateToLinkedAccountPage( ) throws Exception {
        Logger.logStep("Click on Link Account on Banking Services page");
        bankServices.navigateToLinkYourAccountPage();
    }

    @QAFTestStep
    @Then("^Verify suppress of Link Your Accounts tile on Banking Services page$")
    public void verifyNoLinkYourAccountsTileWithCreditCard( ) throws Exception {
        Logger.logStep("Verify suppress of Link Your Accounts tile on Banking Services page when login with Credit card");
        bankServices.verifyNoLinkYourAccountsTileWithCreditCard();
    }

    @QAFTestStep
    @Then("^Verify Link Account Card Tile on Bank Services page$")
    public void verifyLinkYourAccountsTile( ) throws Exception {
        Logger.logStep("Verify Link Account Card Tile on Bank Services page");
        bankServices.verifyLinkYourAccountsTile();
    }

    @QAFTestStep
    @Then("Verify Banking Services Page")
    public void verifyBankingServicesHeader( ) throws Exception {
        Logger.logStep("Verify Banking Services Page");
        bankServices.verifyBankingServicesPage();
    }

    @QAFTestStep
    @When("User click on Change Statements Option from Banking Services")
    public void clickChangeStatementsBankServices() throws Exception {
        Logger.logStep("User click on Change Statements Option from Banking Services");
        bankServices.clickChangeStatementsOption();
    }

    @QAFTestStep
    @When("User click on CRA Direct Deposit from Banking Services")
    public void clickCRADirectDepositBankServices() throws Exception {
        Logger.logStep("User click on CRA Direct Deposit from Banking Services");
        bankServices.clickCRADirectDeposit();
    }

    @QAFTestStep
    @When("User click on Download Void cheque from Banking Services")
    public void clickDownloadVoidChequeBankServices() throws Exception {
        Logger.logStep("User click on Download Void cheque from Banking Services");
        bankServices.clickDownloadVoidCheque();
    }

    @QAFTestStep
    @When("User click on Bank Services Sub-header")
    public void clickBankServicesSubHeader() throws Exception {
        Logger.logStep("User click on Bank Services Sub-header");
        bankServices.clickBankServicesSubHeader();
    }
 /*   @QAFTestStep
    @And("^ Verify User navigate to General section in Banking services$")
    public void userNavigateToGeneralSectionInBankingServices() throws Exception {
        Logger.logStep("User click on CRA Direct Deposit from Banking Services");
        bankServices.clickCRADirectDeposit();
    } */

    @QAFTestStep
    @And("^Verify User navigate to All sections in Banking services$")
    public void verifyUserNavigateToAllSectionsInBankingServices() throws Exception {
        Logger.logStep("User click on Set up CRA deposits from Banking Services");
        bankServices.clickCRADirectDeposit();
        selectBrowserBackButton();
        bankServices.clickLinkYourAccountsTile();
        selectBrowserBackButton();
        bankServices.clickPowerSwitch();
        selectBrowserBackButton();
        bankServices.clickDownloadVoidCheque();
        selectBrowserBackButton();
        bankServices.clickOrderCheques();
        selectBrowserBackButton();
        bankServices.clickViewStatements();
        selectBrowserBackButton();
        bankServices.clickChangeStatementsOption();
        selectBrowserBackButton();
        bankServices.clickConsolidateStatementsTile();
        selectBrowserBackButton();

    }

    @QAFTestStep
    @When("User click on View Statements and confirmations from Banking services")
    public void clickViewStatementsBankServices() throws Exception {
        Logger.logStep("User click on View Statements and confirmations from Banking services");
        bankServices.clickViewStatements();
    }

    @QAFTestStep
    @When("User click on Powerswitch from Banking services")
    public void clickPowerSwitchBankServices() throws Exception {
        Logger.logStep("User click on PowerSwitch from Banking services");
        bankServices.clickPowerSwitch();
    }

    @QAFTestStep
    @Then("Verify Service charge inquiry Displayed")
    public void verifyServiceChargeInquiryTile() throws Exception{
        Logger.logStep("Verifying the display of Service Charge Inquiry");
        bankServices.verifyServiceChargeInquiryTile();
    }

    @QAFTestStep
    @And("Navigate to Service charge inquiry form")
    public void navigateToServiceChargeInquiry() throws Exception{
        Logger.logStep("Navigating to Service charge inquiry - Step 1 of 3");
        bankServices.navigateToServiceChargeInquiry();
    }
    @QAFTestStep
    @Then("Verify Reorder Cheque Displayed")
    public void verifyReorderChequesTile() throws Exception{
        Logger.logStep("Verifying the display of Reorder Cheque");
        bankServices.verifyReorderChequesTile();
    }

    @QAFTestStep
    @And("Navigate to Reorder Cheques Form")
    public void navigateToReorderCheques() throws Exception{
        Logger.logStep("Navigating to Reorder Cheques - Step 1 of 3");
        bankServices.navigateToReorderCheques();
    }

    @QAFTestStep
    @Then("Verify Reorder Cheque Not Displayed")
    public void verifyReorderChequesTileNotDisplayed() throws Exception{
        Logger.logStep("Verifying the display of Reorder Cheque for Ineligible users");
        bankServices.verifyReorderChequesTileForIneligibeProfile();
    }

    @QAFTestStep
    @Then("Verify Service charge inquiry Not Displayed")
    public void verifyServiceChargeInquiryTileForIneligibleProfile() throws Exception{
        Logger.logStep("Verifying the display of Service Charge Inquiry for Ineligible Users");
        bankServices.verifyServiceChargeInquiryForIneligibleProfile();
    }

    @QAFTestStep
    @And("^Verify Trace a Cheque tile display$")
    public void verifyTraceAChequeTileDisplay() throws Exception{
        Logger.logStep("Verifying the display of Trace a cheque display in Banking Services Page");
        bankServices.verifyTraceAChequeTile();
    }

    @QAFTestStep
    @Then("^Verify Trace a Cheque Not Displayed$")
    public void verifyTraceAChequeTileForIneligibleProfile() throws Exception{
        Logger.logStep("Verifying the display of Trace a cheque for Ineligible Users");
        bankServices.verifyTraceAChequeTileForIneligibleProfile();
    }

    @QAFTestStep
    @And("^Navigate to Trace a Cheque Form$")
    public void navigateToTraceACheque() throws Exception{
        Logger.logStep("Navigating to Trace a Cheque - Step 1 of 3");
        bankServices.navigateToTraceACheque();
    }
}

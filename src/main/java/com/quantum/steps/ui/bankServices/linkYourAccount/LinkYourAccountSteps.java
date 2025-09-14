/**
 * Account Summary steps to be used by feature files / scripts to be defined in here. Created by Vivek Gupta - 2nd March 2021
 */
package com.quantum.steps.ui.bankServices.linkYourAccount;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;

public class LinkYourAccountSteps extends PageObject_Base {

    @QAFTestStep
    @Then("^Verify Content, Table and Card tiles on Link Your Account page$")
    public void verifyLinkYourAccountRetail( ) throws Exception {
        Logger.logStep("Verify BOS Response");
        linkYourAccount.verifyLinkedAccountsRetail();
    }

    @QAFTestStep
    @Then("^Navigate to Investment accounts tab on Link Your Account page$")
    public void navigateToInvestmentAccountsTab( ) throws Exception {
        Logger.logStep("Clicking on Investment accounts tab");
        linkYourAccount.navigateToInvestmentAccountsTab();
    }

    @QAFTestStep
    @Then("^Verify Content, Table and Card tiles on Link Investment Account page$")
    public void verifyLinkedAccountsWealth( ) throws Exception {
        Logger.logStep("Verify BOS Response");
        linkYourAccount.verifyLinkedAccountsWealth();
    }

    @QAFTestStep
    @Then("^Navigate to Bank Services page$")
    public void navigateToBankServicesPageFromLinkYourAccount( ) throws Exception {
        Logger.logStep("Clicking on Breadcrumb to navigate to Banking Services page");
        linkYourAccount.navigateToBankServicesPageFromLinkYourAccount();
    }

    @QAFTestStep
    @Then("^Verify Link Your Accounts tile when All accounts are linked$")
    public void verifyNoAccountsToLinkRetail( ) throws Exception {
        Logger.logStep("Verifying Link Your Accounts tile when all accounts are linked already");
        linkYourAccount.verifyNoAccountsToLinkRetail();
    }

    @QAFTestStep
    @Then("^User Click on Link Investment Account tile$")
    public void clickLinkInvestmentAccountTile( ) throws Exception {
        Logger.logStep("Click on Link Investment Account tile");
        linkYourAccount.clickLinkInvestmentAccountTile();
    }

    @QAFTestStep
    @Then("^Verify Link Investment Account Modal page$")
    public void verifyLinkInvestmentAccountModalForm( ) throws Exception {
        Logger.logStep("Verify Investment Account Modal form");
        linkYourAccount.verifyLinkInvestmentAccountModalForm();
    }

    @QAFTestStep
    @Then("^User clicked Close button on Link Investment account modal page$")
    public void userClickCloseIconLinkInvestmentAccountModal() throws Exception {
        Logger.logStep("User clicking close button on Link Investment account modal page");
        linkYourAccount.userClickCloseIcon();
    }

    @QAFTestStep
    @Then("^Verify Link Investment account modal is opened$")
    public void verifyLinkInvestmentAccountModalOpened() throws Exception {
        Logger.logStep("Verify Link Investment account modal is Opened");
        linkYourAccount.verifyLinkInvestmentAccountModalOpened();
    }

    @QAFTestStep
    @And("^User Click on Link Your Account Card$")
    public void userClickOnLinkYourAccountCard() throws Exception {
        Logger.logStep("Click on Link Your Account Card");
        linkYourAccount.userClickOnLinkYourAccountCard();
    }

    @QAFTestStep
    @Then("^Verify User is in Link account main page$")
    public void verifyUserIsInLinkAccountMainPage() throws Exception {
        linkYourAccount.verifyUserIsInLinkAccountMainPage();
    }
}

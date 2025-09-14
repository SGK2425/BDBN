/**
 * Account Summary steps to be used by feature files / scripts to be defined in here. Created by Vivek Gupta - 2nd March 2021
 */
package com.quantum.steps.ui.investmentAccount;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.Then;

public class InvestmentAccountPageSteps extends PageObject_Base {

    @QAFTestStep
    @Then("^Verify Investment account modal is opened$")
    public void verifyInvestmentAccountModalOpened() throws Exception {
        Logger.logStep("Verify investment account modal is Opened");
        investmentAccountPage.verifyInvestmentAccountModalOpened();
    }

    @QAFTestStep
    @Then("^Verify Update password Investment account modal is opened$")
    public void verifyUpdatePwdInvestmentAccountModalOpened() throws Exception {
        Logger.logStep("Verify Update password investment account modal is Opened");
        investmentAccountPage.verifyUpdatePwdInvestmentAccountModalOpened();
    }

    @QAFTestStep
    @Then("^Verify text and labels on Modal page for BMO Smartfolio account$")
    public void verifyTextOnModalForBMOSmartFolioAccount() throws Exception {
        Logger.logStep("Verify text and labels on Modal page for BMO Smartfolio account");
        investmentAccountPage.verifyTextOnModalForBMOSmartFolioAccount();
    }

    @QAFTestStep
    @Then("^User clicked Close button on Investment account modal page$")
    public void userClickCloseIconInvestmentAccountModal() throws Exception {
        Logger.logStep("User clicking close button on Investment account modal page");
        investmentAccountPage.userClickCloseIcon();
    }

    @QAFTestStep
    @Then("^User clicked Close button on Update Password Investment account modal page$")
    public void userClickCloseIconOnUpdatePwdModal() throws Exception {
        Logger.logStep("User clicking close button on Investment account modal page");
        investmentAccountPage.userClickCloseIconOnUpdatePwdModal();
    }

    @QAFTestStep
    @Then("^Verify text and labels on Modal page for BMO Smartfolio account with update password$")
    public void verifyTextOnModalForBMOSmartFolioAccountWithUpdatePwd() throws Exception {
        Logger.logStep("User clicking close button on Investment account modal page");
        investmentAccountPage.verifyTextOnModalForBMOSmartFolioAccountWithUpdatePwd();
    }

    @QAFTestStep
    @Then("^Verify text and labels on Modal page for BMO Nesbitt Burns account$")
    public void verifyTextOnModalForBMONesbittBurnsAccount() throws Exception {
        Logger.logStep("User clicking close button on Investment account modal page");
        investmentAccountPage.verifyTextOnModalForBMONesbittBurnsAccount();
    }

    @QAFTestStep
    @Then("^Verify text and labels on Modal page for BMO Nesbitt Burns account with update password$")
    public void verifyTextOnModalForBMONesbittBurnsAccountWithUpdatePwd() throws Exception {
        Logger.logStep("User clicking close button on Investment account modal page");
        investmentAccountPage.verifyTextOnModalForBMONesbittBurnsAccountWithUpdatePwd();
    }

    @QAFTestStep
    @Then("^Verify text and labels on Modal page for BMO Investorline account$")
    public void verifyTextOnModalForBMOInvestorLineAccount() throws Exception {
        Logger.logStep("User clicking close button on Investment account modal page");
        investmentAccountPage.verifyTextOnModalForBMOInvestorLineAccount();
    }

    @QAFTestStep
    @Then("^Verify text and labels on Modal page for BMO Investorline account with update password$")
    public void verifyTextOnModalForBMOInvestorLineAccountWithUpdatePwd() throws Exception {
        Logger.logStep("User clicking close button on Investment account modal page");
        investmentAccountPage.verifyTextOnModalForBMOInvestorLineAccountWithUpdatePwd();
    }

    @QAFTestStep
    @Then("^Check if Investment account Modal is opened$")
    public void closeModalInAnyCaseOnInvestmentAccount() throws Exception {
        Logger.logStep("User clicking close button on Investment account modal page");
        investmentAccountPage.closeModalInAnyCase();
    }

    @QAFTestStep
    @Then("^Check if Update Password Investment account Modal is opened$")
    public void closeUpdatePwdModalInAnyCaseOnInvestmentAccount() throws Exception {
        Logger.logStep("User clicking close button on Investment account modal page");
        investmentAccountPage.closeUpdatePwdModalInAnyCase();
    }
}

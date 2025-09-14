package com.quantum.steps.ui.manageProfile.dailyLimits;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import org.apache.tools.ant.ExitStatusException;

public class DailyLimitsSteps extends PageObject_Base {

    @QAFTestStep
    @And("^Navigate to Daily Limits Page$")
    public void userClickOnDailyLimitsCard() throws Exception {
        dailyLimits.userClickOnDailyLimitsCard();
    }

    @QAFTestStep
    @And("^Verify Daily Limits Page$")
    public void verifyDailyLimitsPage() throws Exception {
        dailyLimits.verifyDailyLimitsPage();
    }

    @QAFTestStep
    @And("^User click on Bank Account with daily limits$")
    public void userClickOnBankAccountWithDailyLimits() throws Exception {
        dailyLimits.userClickOnBankAccountWithDailyLimits();
    }

    @QAFTestStep
    @And("^User click On Daily Limits Card under Account Services$")
    public void userClickOnDailyLimitsCardUnderAccountServices() throws Exception {
        dailyLimits.userClickOnDailyLimitsCardUnderAccountServices();
    }

    @QAFTestStep
    @Then("^Navigate back from Daily Limits to previous page$")
    public void navigateBackFromDailyLimitsToPreviousPage() throws Exception{
        dailyLimits.navigateBackFromDailyLimitsToPreviousPage();

    }

    @QAFTestStep
    @And("^User Select Credit Card Account for Daily Limits$")
    public void userSelectCreditCardAccountForDailyLimits() throws Exception {
        dailyLimits.userSelectCreditCardAccountForDailyLimits();
    }

    @QAFTestStep
    @Then("^Verify Daily Limits Card is not present$")
    public void verifyDailyLimitsCardIsNotPresent() throws Exception {
        dailyLimits.verifyDailyLimitsCardIsNotPresent();
    }

    @QAFTestStep
    @Then("^Verify Daily Limits Card is not present in account options$")
    public void verifyDailyLimitsCardIsNotPresentInAccountOptions() throws Exception {
        dailyLimits.verifyDailyLimitsCardIsNotPresentInAccountOptions();
    }

    @QAFTestStep
    @When("^Navigate to Daily Limits Page under Account Services$")
    public void navigateToDailyLimitsPageUnderAccountServices() throws Exception{
        dailyLimits.userClickOnDailyLimitsCardAccountServices();
    }
}

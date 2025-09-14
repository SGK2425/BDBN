package com.quantum.steps.ui.manageCard.manageCashAdvance;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;

public class ManageCashAdvanceSteps extends PageObject_Base {

    @QAFTestStep
    @Then("^Get Eligible Accounts to be displayed on Manage Cash Advance Form$")
    public void setEligibleAccountManageCashAdvance() throws Exception {
        Logger.logStep("Initiating Data Setup");
        manageCashAdvance.getAccountsEligibleInCreditCardDropdown();
    }

    @QAFTestStep
    @Then("^Verify content on Manage Cash Advance Preferences Step 1$")
    public void verifyContentOnManageCashAdvPreference() throws Exception {
        Logger.logStep("Verifying content on Step 1 of Manage Cash Advance Preferences");
        manageCashAdvance.verifyManageCashAdvanceStep1Content();
    }

    @QAFTestStep
    @Then("^Verify User is on Manage Cash Advance Preferences Step \"(.+)\"$")
    public void verifyUserIsOnManageCashAdvStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Verifying user is on Step '%s' of Manage Cash Advance Preferences",currentStep));
        manageCashAdvance.verifyUserIsOnStepXOfManageCashAdvance(currentStep);
    }

    @QAFTestStep
    @And("^User Clicks Cancel Button on Manage Cash Advance Preferences - Step \"(.+)\"$")
    public void clickCancelButtonManageCashAdvPrefStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Clicking Cancel button Step '%s'",currentStep));
        manageCashAdvance.clickOnCancelButtonManageCashAdvanceStepX(currentStep);
    }

    @QAFTestStep
    @And("^User Clicks Leave Button on Manage Cash Advance Preferences - Step \"(.+)\"$")
    public void clickLeaveButtonManageCashAdvPrefStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Clicking Leave button Step '%s'",currentStep));
        manageCashAdvance.clickOnLeaveButtonManageCashAdvanceStepX(currentStep);
    }

    @QAFTestStep
    @And("^User Clicks Stay Button on Manage Cash Advance Preferences - Step \"(.+)\"$")
    public void clickStayButtonManageCashAdvPrefStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Clicking Stay button Step '%s'",currentStep));
        manageCashAdvance.clickOnStayButtonManageCashAdvanceStepX(currentStep);
    }

    @QAFTestStep
    @Then("^Verify Cancel banner content on Manage Cash Advance Preferences - Step \"(.+)\"$")
    public void verifyCancelBannerContentManageCashAdvPref(int currentStep) throws Exception {
        Logger.logStep("Verifying the content of Cancel Banner");
        manageCashAdvance.verifyCancelBannerManageCashAdvanceStepX(currentStep);
    }

    @QAFTestStep
    @And("^Verify user selects Master Card from the dropdown of Manage Cash Advance form$")
    public void verifyUserSelectsMCFromDropdown() throws Exception {
        Logger.logStep("User selects a valid master card from the dropdown");
        manageCashAdvance.selectCreditcardInManageCashAdvanceForm();
    }

    /**
     * Options to select "No", "Restrict All","Specific"
     * @param option
     * @throws Exception
     */
    @QAFTestStep
    @And("^Select \"(.+)\" option for Would you like to restrict cash advances on this credit card$")
    public void selectRestrictCashAdvanceOptions(String option) throws Exception {
        Logger.logStep(String.format("Selecting %s for Would you like to restrict cash advances on this credit card?",option));
        manageCashAdvance.selectRestrictCashAdvanceQuestion(option);
    }

    /**
     * Options to select "Daily limits", "Monthly statement period limits","Both"
     * @param option
     * @throws Exception
     */
    @QAFTestStep
    @And("^Select \"(.+)\" option for Choose your cash advance preferences for this card.$")
    public void selectCashAdvancePreferenceOptions(String option) throws Exception {
        Logger.logStep(String.format("Selecting %s for Choose your cash advance preferences for this card.",option));
        manageCashAdvance.selectCashAdvancePreferenceQuestion(option);
    }

    /**
     * Options to select "No Change", "No Limit","Restrict"
     * @param dollarAmt,noOfCashAdv
     * @throws Exception
     */
    @QAFTestStep
    @And("^Select \"(.+)\" and \"(.+)\"  option for Daily Limits Cash Advance Prefernce Option$")
    public void selectDailyLimitsOptionsCashAdvance(String dollarAmt,String noOfCashAdv) throws Exception {
        Logger.logStep(String.format("Selecting %s & %s for Daily Limits cash advance preference",dollarAmt,noOfCashAdv));
        manageCashAdvance.selectDailyLimitsCashAdvance(dollarAmt,noOfCashAdv);
    }

    /**
     * Options to select "No Change", "No Limit","Restrict"
     * @param dollarAmt,noOfCashAdv
     * @throws Exception
     */
    @QAFTestStep
    @And("^Select \"(.+)\" and \"(.+)\"  option for Monthly Statement Period Limits Option$")
    public void selectMonthlyLimitsOptionsCashAdvance(String dollarAmt,String noOfCashAdv) throws Exception {
        Logger.logStep(String.format("Selecting %s & %s for Monthly Statement Period Limits cash advance preference",dollarAmt,noOfCashAdv));
        manageCashAdvance.selectMonthlyStatementPeriodLimits(dollarAmt,noOfCashAdv);
    }

    @QAFTestStep
    @Then("^User Clicks Primary Button on Manage Cash Advance Preferences \"(.+)\"$")
    public void clickPrimaryButtonOnCashAdvPrefStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Clicking on the primary button on Step %s of     @Then(\"^User Clicks Primary Button on Manage Cash Advance Preferences \\\"(.+)\\\"$\")\n",currentStep));
        manageCashAdvance.clickPrimaryButtonOnStepXOfManageCashAdv(currentStep);
    }

    /**
     * Options to select "Allow All", "Restrict All","Specific Restrictions"
     * @param requestType
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Manage Cash Advance Preference on Step 2 for Request type - \"(.+)\"$")
    public void verifyContentOnManageCashAdvStep2(String requestType) throws Exception {
        Logger.logStep(String.format("Verifying content on Step 2 for Request type '%s'",requestType));
        manageCashAdvance.verifyStep2ManageCashAdvance(requestType);
    }

    /**
     * Options to select "No Change", "No Limit","Restrict"
     * @param dollarAmt,noOfCashAdv
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Manage Cash Advance Preference on Step 2 for Daily Limits - \"(.+)\" and \"(.+)\"$")
    public void verifyDailyLimitsOptionsCashAdvanceStep2(String dollarAmt,String noOfCashAdv) throws Exception {
        Logger.logStep(String.format("Verifying %s & %s for Daily Limits cash advance preference on Step 2",dollarAmt,noOfCashAdv));
        manageCashAdvance.verifyDailyLimitsOnStep2(dollarAmt,noOfCashAdv);
    }

    /**
     * Options to select "No Change", "No Limit","Restrict"
     * @param dollarAmt,noOfCashAdv
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Manage Cash Advance Preference on Step 2 for Monthly Limits - \"(.+)\" and \"(.+)\"$")
    public void verifyMonthlyLimitsOptionsCashAdvanceStep2(String dollarAmt,String noOfCashAdv) throws Exception {
        Logger.logStep(String.format("Verifying %s & %s for Monthly Limits cash advance preference on Step 2",dollarAmt,noOfCashAdv));
        manageCashAdvance.verifyMonthlyLimitsOnStep2(dollarAmt,noOfCashAdv);
    }

    @QAFTestStep
    @Then("^Enter Daily Dollar Amount \"(.+)\" for Specific Restriction$")
    public void enterDailyDollarAmountCashAdvance(String amount) throws Exception {
        Logger.logStep(String.format("Entering amount '%s' to the daily limits Amount field",amount));
        manageCashAdvance.enterAmountInDailyLimits(amount);
    }

    @QAFTestStep
    @Then("^Enter Daily Number of Cash Advance \"(.+)\" for Specific Restriction$")
    public void enterDailyNumberOfCashAdvance(String noOfCashAdv) throws Exception {
        Logger.logStep(String.format("Entering number of cash advances '%s' to the daily limits Amount field",noOfCashAdv));
        manageCashAdvance.enterNumOfCashAdvanceInDailyLimits(noOfCashAdv);
    }

    @QAFTestStep
    @Then("^Enter Monthly Dollar Amount \"(.+)\" for Specific Restriction$")
    public void enterMonthlyDollarAmountCashAdvance(String amount) throws Exception {
        Logger.logStep(String.format("Entering amount '%s' to the monthly limits Amount field",amount));
        manageCashAdvance.enterAmountInMonthlyStatementLimits(amount);
    }

    @QAFTestStep
    @Then("^Enter Monthly Number of Cash Advance \"(.+)\" for Specific Restriction$")
    public void enterMonthlyNumberOfCashAdvance(String noOfCashAdv) throws Exception {
        Logger.logStep(String.format("Entering number of cash advances '%s' to the monthly limits Amount field",noOfCashAdv));
        manageCashAdvance.enterNumOfCashAdvanceInMonthlyStatementLimits(noOfCashAdv);
    }

    @QAFTestStep
    @Then("^User clicks on Edit button on Manage Cash Advance Preferences Step 2$")
    public void clickEditBtnManageCashAdvStep2() throws Exception {
        Logger.logStep("Clicking on Edit button on Manage Cash Advance Step 2");
        manageCashAdvance.clickEditBtnOnStep2ManageCashAdvancePref();
    }

    /**
     * Options to select "Allow All", "Restrict All","Specific Restrictions"
     * @param requestType
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Manage Cash Advance Preference on Step 3 for Request type - \"(.+)\"$")
    public void verifyContentOnManageCashAdvStep3(String requestType) throws Exception {
        Logger.logStep(String.format("Verifying content on Step 3 for Request type '%s'",requestType));
        manageCashAdvance.verifyManageCashAdvanceStep3(requestType);
    }

    /**
     * Options to select "No Change", "No Limit","Restrict"
     * @param dollarAmt,noOfCashAdv
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Manage Cash Advance Preference on Step 3 for Daily Limits - \"(.+)\" and \"(.+)\"$")
    public void verifyDailyLimitsOptionsStep3CashAdvance(String dollarAmt,String noOfCashAdv) throws Exception {
        Logger.logStep(String.format("Verifying %s & %s for Daily Limits cash advance preference on Step 3",dollarAmt,noOfCashAdv));
        manageCashAdvance.verifyDailyLimitsOnStep3(dollarAmt,noOfCashAdv);
    }

    /**
     * Options to select "No Change", "No Limit","Restrict"
     * @param dollarAmt,noOfCashAdv
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Manage Cash Advance Preference on Step 3 for Monthly Limits - \"(.+)\" and \"(.+)\"$")
    public void verifyMonthlyLimitsOptionsStep3CashAdvance(String dollarAmt,String noOfCashAdv) throws Exception {
        Logger.logStep(String.format("Verifying %s & %s for Monthly Limits cash advance preference on Step 3", dollarAmt, noOfCashAdv));
        manageCashAdvance.verifyMonthlyLimitsOnStep3(dollarAmt, noOfCashAdv);
    }

    @QAFTestStep
    @Then("^Verify Errors on Manage Cash Advance Preference$")
    public void verifyErrorsOnManageCashAdvStep1() throws Exception {
        Logger.logStep("Verifying all the errors on Manage Cash Advance Preference");
        manageCashAdvance.verifyManageCashAdvPrefErrors();
    }
}
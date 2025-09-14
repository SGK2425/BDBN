/**
 * Accounts list related test step methods to be defined in here. Created by Roland Castelino - 18th March 2020
 */
package com.quantum.steps.ui.accountListForm;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.qmetry.qaf.automation.step.QAFTestStepProvider;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.Then;

@QAFTestStepProvider

    public class AccountListSteps extends PageObject_Base {

    /**
     * To select a Account from the list by name. Should be used in all EMT forms
     * @param accountName - String Account full name / partial name / email id
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select a Account by Name \"(.+)\" from Request Money Account list")
    public void selectAccountByName(String accountName) throws Exception {
        Logger.logAction(String.format("Select a Account by name: %s", accountName));
        accountList.selectAccountByName(accountName);
    }

    /**
     * Navigate to the Account list and go back to Request Money Form
     * @throws Exception
     */
    @QAFTestStep
    @Then("Navigate to 'Account List' screen, and go back to Request Money Form")
    public void navigateBackToRequestMoneyFromAccountSelection() throws Exception {
        Logger.logAction("Navigate to select an Account screen and go back to Request Money Form");
        navigateToAccountSelection();
        common.selectBack();
        requestMoneyForm.waitForRequestMoneyForm();
    }

    /**
     * Navigate to the Account list and verify accounts list is loaded successfully
     * @throws Exception
     */
    @QAFTestStep
    @Then("Navigate to select an Account screen")
    public void navigateToAccountSelection() throws Exception {
        Logger.logStep("Navigate to select an Account screen");
        accountList.navigateToAccountSelection();
    }

    /**
     * Navigate to the Account list and select an Account by Index
     * @param index - index of account to be selected
     * @throws Exception
     */
    @QAFTestStep
    @Then("Navigate to select an Account screen by Index \"(\\d+)\"")
    public void navigateToAccountListAndSelectAccountByIndex(int index) throws Exception {
        Logger.logStep("Navigate to Account List and Select Account");
        accountList.navigateToAccountListAndSelectAccountByIndex(index);
    }

    /**
     * Select a Random Account from Request Money Account List
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select a Account Randomly from Request Money Screen Account List")
    public void  selectAccountByRandomIndex() throws Exception {
        Logger.logStep("Select a Random Account from List");
        accountList.selectAccountByRandomIndex();
    }

    /**
     * Select a Account by Index
     * @param index is >=1 . Should be less than total available Account, else will throw exception
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select a Account by Index \"(\\d+)\" from Request Money Account list")
    public void selectAccountByIndex(int index) throws Exception {
        Logger.logStep(String.format("Select a Account by index: %d", index));
        accountList.selectAccountByIndex(index);
    }
}

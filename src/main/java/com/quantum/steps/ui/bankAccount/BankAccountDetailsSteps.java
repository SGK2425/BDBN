package com.quantum.steps.ui.bankAccount;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class BankAccountDetailsSteps extends PageObject_Base {
    /**
     * Wait For Bank Account Details Screen to Load
     * @throws Exception
     */
    @QAFTestStep
    @Then("Wait For Bank Account Details Screen to Load")
    public void waitForBankAccountDetailsScreenToLoad() throws Exception {
        Logger.logStep("Wait For Bank Account Details Screen to Load");
        bankAccountDetails.waitForBankAccountDetailsScreenToLoad();
    }

    /**
     * User Click on Account Services Tab From Bank Account Details Screen
     * @throws Exception
     */
    @QAFTestStep
    @When("^User Click on Account Services Tab From Bank Account Details Screen$")
    public void clickOnAccountServicesTabFromBankAccountDetailsScreen() throws Exception {
        Logger.logStep("User Click on Account Services Tab From Bank Account Details Screen");
        bankAccountDetails.clickOnAccountServicesTab();
    }

    /**
     * User Click on Statements Tab From Bank Account Details Screen
     * @throws Exception
     */
    @QAFTestStep
    @When("^User Click on Statements Tab From Bank Account Details Screen$")
    public void clickOnStatementsTabFromBankAccountDetailsScreen() throws Exception {
        Logger.logStep("User Click on Statements Tab From Bank Account Details Screen");
        bankAccountDetails.clickOnStatementsTab();
    }
    /**
     * User Click on Manage Sprocket Wheel From Bank Account Details Screen
     * @throws Exception
     */
    @QAFTestStep
    @And("^Account Details - User Click on Manage button for Credit Card$")
    public void userClickOnManageFromBankAccountDetailsScreen() throws Exception{
        bankAccountDetails.clickOnManage();
    }

    /**
     * Wait For Manage Details Screen to Load
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Wait For Manage Details Screen to Load$")
    public void waitForManageDetailsScreenToLoad() throws Exception {
        Logger.logStep("Wait For Manage Details Screen to Load");
        bankAccountDetails.waitForManageDetailsScreenToLoad();
    }

    /**
     * User Click on Manage Sprocket Wheel From  Bank Account Details Screen
     * for a Chequing account
     * @throws Exception
     */
    @QAFTestStep
    @And("^Account Details - User Click on Manage button for Chequing Account$")
    public void userClickOnManageButtonForBankAccount() throws Exception {
        bankAccountDetails.clickOnManageForBankAccount();
    }

    /**
     * Wait For Manage your Debit card page to load
     * @throws Exception
     */
    @QAFTestStep
    @And("^Account Details - Wait For Manage your Debit card page to load$")
    public void waitForManageYourDebitCardPageToLoad() throws Exception {
        Logger.logStep("Wait for Manage your Debit card page to load");
        bankAccountDetails.waitForManageYourDebitCardPageToLoad();
    }

    /**
     * Wait For Manage your Credit card page to load
     * @throws Exception
     */
    @QAFTestStep
    @And("^Account Details - Wait For Manage your Credit card page to load$")
    public void accountDetailsWaitForManageYourCreditCardPageToLoad() throws Exception {
        Logger.logStep("Wait for Manage your Master card page to load");
        bankAccountDetails.waitForManageYourCreditCardPageToLoad();
    }

}

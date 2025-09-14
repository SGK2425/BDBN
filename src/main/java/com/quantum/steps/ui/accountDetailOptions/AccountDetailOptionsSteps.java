package com.quantum.steps.ui.accountDetailOptions;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.qmetry.qaf.automation.step.QAFTestStepProvider;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

@QAFTestStepProvider
public class AccountDetailOptionsSteps extends PageObject_Base {

    /**
     *  Click on Account Type Credit Card
     * @throws Exception
     */
    @QAFTestStep
    @When("^User Click on Account Options Tab$")
    public void clickAccountOptionsTab() throws Exception {
        Logger.logStep("User Click on Account Options Tab");
        accountDetailOptions.clickAccountOptionsTab();
    }

    /**
     * Verify Account Options Tab Title
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Account Options Tab Title$")
    public void verifyAccountOptionsTitle() throws Exception {
        Logger.logStep("Verify Account Options Tab Title");
        accountDetailOptions.verifyAccountOptionsTabTitle();
    }

    /**
     * Verify Change Credit Limit Title
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Change Credit Limit Title$")
    public void verifyChangeCreditLimitTitle() throws Exception {
        Logger.logStep("Verify Change Credit Limit Title");
        accountDetailOptions.verifyChangeCreditLimitTitle();
    }

    /**
     * Verify Change Credit Limit Description
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Change Credit Limit Description$")
    public void verifyChangeCreditLimitDescription() throws Exception {
        Logger.logStep("Verify Change Credit Limit Description");
        accountDetailOptions.verifyChangeCreditLimitDescription();
    }

    /**
     * Verify Raise Credit Limit Link Text
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Raise Credit Limit Link Text$")
    public void verifyRaiseCreditLimitLink() throws Exception {
        Logger.logStep("Verify Raise Credit Limit Link Text");
        accountDetailOptions.verifyRaiseCreditLimitLinkText();
    }

    /**
     * Verify Lower Credit Limit Link Text
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Lower Credit Limit Link Text$")
    public void verifyLowerCreditLimitLinkText() throws Exception {
        Logger.logStep("Verify Lower Credit Limit Link Text");
        accountDetailOptions.verifyLowerCreditLimitLinkText();
    }

    /**
     * Verify Click Raise Credit Limit Link
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Raise Credit Limit Link$")
    public void clickRaiseCreditLimitLink() throws Exception {
        Logger.logStep("Verify Click Raise Credit Limit Link");
        accountDetailOptions.clickRaiseCreditLimitLink();
    }

    /**
     * User Click Decrease Credit Limit Link
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click Decrease Credit Limit Link$")
    public void clickDecreaseCreditLimitLink() throws Exception {
        Logger.logStep("User Click Decrease Credit Limit Link");
        accountDetailOptions.clickDecreaseCreditLimitLink();
    }

    /**
     * Exit Takeover on Account Hub Page
     * @throws Exception
     */
    @And("^Exit Takeover on Account Hub Page$")
    public void exitTakeoverOnAccountHubPage() throws Exception {
        Logger.logStep("Exit Takeover on Account Hub Page");
        accountDetailOptions.exitTakeover();
    }

    /**
     * Exit Add Authorized User Takeover on Account Hub Page
     * @throws Exception
     */
    @And("^Exit Add Authorized User Takeover on Account Hub Page$")
    public void exitAddAuthorizedUserTakeoverOnAccountHubPage() throws Exception {
        Logger.logStep("Exit Takeover on Account Hub Page");
        accountDetailOptions.exitAddAuthorizedUserTakeover();
    }

    /**
     * Exit Modal on Account Hub Page
     * @throws Exception
     */
    @And("^Exit Modal on Account Hub Page$")
    public void exitModalOnAccountHubPage() throws Exception {
        Logger.logStep("Exit Modal on Account Hub Page");
        accountDetailOptions.exitModal();
    }

    /**
     * Verify Auto Pay Credit Card Bill Title
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Auto Pay Credit Card Bill Title$")
    public void verifyAutoPayCreditCardBillTitle() throws Exception {
        Logger.logStep("Verify Auto Pay Credit Card Bill Title");
        accountDetailOptions.verifyChangeCreditLimitTitle();
    }

    /**
     * Verify Auto Pay Credit Card Bill Description
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Auto Pay Credit Card Bill Description$")
    public void verifyAutoPayCreditCardBillDescription() throws Exception {
        Logger.logStep("Verify Auto Pay Credit Card Bill Description");
        accountDetailOptions.verifyChangeCreditLimitDescription();
    }

    /**
     * Verify Auto Pay Credit Card Bill Link
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Auto Pay Credit Card Bill Link$")
    public void clickAutoPayCreditCardBillLink() throws Exception {
        Logger.logStep("Verify Auto Pay Credit Card Bill Link");
        accountDetailOptions.clickRaiseCreditLimitLink();
    }

    /**
     * Verify Add Authorized User Title
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Add Authorized User Title$")
    public void verifyAddAuthorizedUserTitle() throws Exception {
        Logger.logStep("Verify Add Authorized User Title");
        accountDetailOptions.verifyAddAuthorizedUserTitle();
    }

    /**
     * Verify Add Authorized User Description
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Add Authorized User Description$")
    public void verifyAddAuthorizedUserDescription() throws Exception {
        Logger.logStep("Verify Add Authorized User Description");
        accountDetailOptions.verifyAddAuthorizedUserDescription();
    }

    /**
     * Verify Add Authorized User Link
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Add Authorized User Link$")
    public void clickAddAuthorizedUserLink() throws Exception {
        Logger.logStep("Verify Add Authorized User Link");
        accountDetailOptions.clickAddAuthorizedUserLink();
    }

    /**
     * Verify Balance Transfer from Other FI or CC Title
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Balance Transfer from Other FI or CC Title$")
    public void verifyBalanceTransferFromOtherFIOrCCTitle() throws Exception {
        Logger.logStep("Verify Balance Transfer from Other FI or CC Title");
        accountDetailOptions.verifyBalanceTransferFromOtherFIOrCCTitle();
    }

    /**
     * Verify Balance Transfer from Other FI or CC Description
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Balance Transfer from Other FI or CC Description$")
    public void verifyBalanceTransferFromOtherFIOrCCDescription() throws Exception {
        Logger.logStep("Verify Balance Transfer from Other FI or CC Description");
        accountDetailOptions.verifyBalanceTransferFromOtherFIOrCCDescription();
    }

    /**
     * Verify Balance Transfer from Other FI or CC Link
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Balance Transfer from Other FI or CC Link$")
    public void clickBalanceTransferFromOtherFIOrCCLink() throws Exception {
        Logger.logStep("Verify Balance Transfer from Other FI or CC Link");
        accountDetailOptions.clickBalanceTransferFromOtherFIOrCCLink();
    }

    /**
     * Verify Account Options Tab Title
     * @throws Exception
     */
    @QAFTestStep
    @Then("^User is on Manage Account Hub Account Options Page$")
    public void verifyAccountOptionsTabOpen() throws Exception {
        Logger.logStep("Verify Account Options Tab Title");
        accountDetailOptions.verifyAccountOptionsTabOpen();
    }

    /**
     * User Click on Dispute a Charge Card From Account Services Hub Page
     * @throws Exception
     */
    @QAFTestStep
    @When("^User Click on Dispute a Charge Card From Account Services Hub Page$")
    public void clickOnDisputeChargeCard() throws Exception {
        Logger.logStep("User Click on Dispute a Charge Card From Account Services Hub Page");
        accountDetailOptions.clickOnDisputeChargeCard();
    }
}

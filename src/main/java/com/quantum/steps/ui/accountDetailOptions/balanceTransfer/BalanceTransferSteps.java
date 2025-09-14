package com.quantum.steps.ui.accountDetailOptions.balanceTransfer;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class BalanceTransferSteps extends PageObject_Base {
    /**
     * Verify Balance Transfer Quick Link on Overview Tab
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Balance Transfer Quick Link on Overview Tab$")
    public void verifyQuickLink() throws Exception {
        Logger.logStep("Verify Balance Transfer Quick Link on Overview Tab");
        balanceTransfer.verifyQuickLink();
    }

    /**
     * User Click on Balance Transfer Card on Manage Account Hub Page
     * @throws Exception
     */
    @QAFTestStep
    @When("^User Click on Balance Transfer Card on Manage Page$")
    public void clickOnBalanceTransferCard() throws Exception {
        Logger.logStep("User Click on Balance Transfer Card on Manage Account Hub Page");
        balanceTransfer.clickOnBalanceTransferCard();
    }

    /**
     * Verify Balance Transfer Takeover Opened
     * @throws Exception
     */
    @QAFTestStep
    @When("^Verify Balance Transfer Takeover Opened$")
    public void verifyTakeoverOpened() throws Exception {
        Logger.logStep("Verify Balance Transfer Takeover Opened");
        balanceTransfer.verifyTakeoverOpened();
    }

    /**
     * Balance Transfer Takeover Is Not Opened
     * @throws Exception
     */
    @QAFTestStep
    @When("^Balance Transfer Takeover Is Not Opened$")
    public void verifyTakeoverNotOpened() throws Exception {
        Logger.logStep("Balance Transfer Takeover Is Not Opened");
        balanceTransfer.verifyTakeoverNotOpened();
    }

    /**
     * User is on Balance Transfer Takeover on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Given("^User is on Balance Transfer Takeover on Step \"(.+)\"$")
    public void userIsOnTakeoverStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("User is on Balance Transfer Takeover on Step %s", currentStep));
        balanceTransfer.userIsOnTakeoverStepX(currentStep);
    }

    /**
     * Verify Balance Transfer Takeover on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Balance Transfer Takeover on Step \"(.+)\"$")
    public void verifyTakeoverOnStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Verify Balance Transfer Takeover on Step %s", currentStep));
        balanceTransfer.verifyTakeoverOnStepX(currentStep);
    }

    /**
     * User Click on Balance Transfer Primary Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Balance Transfer Takeover Primary Button$")
    public void clickOnTakeoverPrimaryButton() throws Exception {
        Logger.logStep(String.format("User Click on Balance Transfer Primary Button"));
        balanceTransfer.clickOnTakeoverPrimaryButton();
    }

    /**
     * User Click on Balance Transfer Takeover Exit Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Balance Transfer Takeover Exit Button$")
    public void clickOnTakeoverExitButton() throws Exception {
        Logger.logStep(String.format("User Click on Balance Transfer Exit Button"));
        balanceTransfer.clickOnTakeoverExitButton();
    }

    /**
     * User Click on Balance Transfer Takeover Edit Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Balance Transfer Takeover Edit Button$")
    public void clickOnTakeoverEditButton() throws Exception {
        Logger.logStep(String.format("User Click on Balance Transfer Takeover Edit Button"));
        balanceTransfer.clickOnTakeoverEditButton();
    }

    /**
     * Verify Balance Transfer Confirm Cancellation Components
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Balance Transfer Confirm Cancellation Components$")
    public void verifyConfirmCancellationComponents() throws Exception {
        Logger.logStep(String.format("Verify Balance Transfer Confirm Cancellation Components"));
        balanceTransfer.verifyConfirmCancellationComponents();
    }

    /**
     * User Click on Balance Transfer Confirm Cancellation Stay Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Balance Transfer Confirm Cancellation Stay Button$")
    public void clickOnTakeoverStayButton() throws Exception {
        Logger.logStep(String.format("User Click on Balance Transfer Confirm Cancellation Stay Button"));
        balanceTransfer.clickOnTakeoverStayButton();
    }

    /**
     * User Click on Balance Transfer Confirm Cancellation Leave Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Balance Transfer Confirm Cancellation Leave Button$")
    public void clickOnTakeoverLeaveButton() throws Exception {
        Logger.logStep(String.format("User Click on Balance Transfer Confirm Cancellation Leave Button"));
        balanceTransfer.clickOnTakeoverLeaveButton();
    }

    /**
     * Verify Balance Transfer Form Components
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Balance Transfer Form Components$")
    public void verifyBalanceTransferFormComponents() throws Exception {
        Logger.logStep(String.format("Verify Balance Transfer Form Components"));
        balanceTransfer.verifyBalanceTransferFormComponents();
    }

    /**
     * User Enters Valid Data to Balance Transfer Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Enters Valid Data to Balance Transfer Form$")
    public void enterValidDataToBalanceTransferForm() throws Exception {
        Logger.logStep(String.format("User Enters Valid Data to Balance Transfer Form"));
        balanceTransfer.enterValidDataToBalanceTransferForm();
    }

    /**
     * User Initiate X number of Balance Transfer(s)
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Initiate \"(.+)\" Balance Transfer\\(s\\)$")
    public void initiateXNumberOfBalanceTransfer(int balanceTransferCount) throws Exception {
        Logger.logStep(String.format("User Enters Valid Data to Initiate %s Balance Transfer(s)", balanceTransferCount));
        balanceTransfer.initiateXNumberOfBalanceTransfer(balanceTransferCount);
    }

    /**
     * Verify Balance Transfer Details Based on Data Provided by User
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Balance Transfer Details Based on Data Provided by User$")
    public void verifyBalanceTransferDetails() throws Exception {
        Logger.logStep(String.format("Verify Balance Transfer Details Based on Data Provided by User"));
        balanceTransfer.verifyBalanceTransferDetails();
    }

    /**
     * Verify Balance Transfer Confirmation Details
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Balance Transfer Confirmation Details$")
    public void verifyConfirmationDetails() throws Exception {
        Logger.logStep(String.format("Verify Balance Transfer Confirmation Details"));
        balanceTransfer.verifyConfirmationDetails();
    }

    /**
     * Verify Balance Transfer Form Data Still Persists
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Balance Transfer Form Data Still Persists$")
    public void verifyFormDataStillPersists() throws Exception {
        Logger.logStep(String.format("Verify Balance Transfer Form Data Still Persists"));
        balanceTransfer.verifyFormDataStillPersists();
    }

    /**
     * User Delete X number of Balance Transfer(s)
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Delete \"(.+)\" Balance Transfer\\(s\\)$")
    public void userDeleteXNumberOfBalanceTransfer(int balanceTransferCount) throws Exception {
        Logger.logStep(String.format("User Delete %s Balance Transfer(s)", balanceTransferCount));
        balanceTransfer.userDeleteXNumberOfBalanceTransfer(balanceTransferCount);
    }

    /**
     * User Add X number of Balance Transfer(s)
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Add \"(.+)\" Balance Transfer\\(s\\)$")
    public void userAddXNumberOfBalanceTransfer(int balanceTransferCount) throws Exception {
        Logger.logStep(String.format("User Add %s Balance Transfer(s)", balanceTransferCount));
        balanceTransfer.userAddXNumberOfBalanceTransfer(balanceTransferCount);
    }

    /**
     * User Edit Number X Balance Transfer
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Edit Number \"(.+)\" Balance Transfer$")
    public void userEditNumberXBalanceTransfer(int index) throws Exception {
        Logger.logStep(String.format("User Edit Number %s Balance Transfer", index));
        balanceTransfer.userEditNumberXBalanceTransfer(index);
    }

    /**
     * User Changed the Transfer Amount Greater Then Available Limit on Balance Transfer Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Changed the Transfer Amount Greater Then Available Limit on Balance Transfer \"(.+)\" Form$")
    public void changedTransferAmountGreaterThenAvailableLimit(int index) throws Exception {
        Logger.logStep(String.format("User Changed the Transfer Amount Greater Then Available Limit on Balance Transfer Form"));
        balanceTransfer.changedTransferAmountGreaterThenAvailableLimit(index);
    }

    /**
     * Verify Available Balance Transfer Error Banner Appear on Balance Transfer Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Available Balance Transfer Error Banner Appear on Balance Transfer Form$")
    public void verifyBannerErrorAppear() throws Exception {
        Logger.logStep(String.format("Verify Available Balance Transfer Error Banner Appear on Balance Transfer Form"));
        balanceTransfer.verifyBannerErrorAppear();
    }

    /**
     * Verify Balance Transfer Required Field Validation
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Balance Transfer Required Field Validation$")
    public void verifyBalanceTransferRequiredFieldValidation() throws Exception {
        Logger.logStep(String.format("Verify Balance Transfer Required Field Validation"));
        balanceTransfer.verifyRequiredFieldValidation();
    }

    /**
     * Verify Balance Transfer Account Number Required Field Validation
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Balance Transfer Account Number Required Field Validation$")
    public void verifyBalanceTransferAccountNumberRequiredFieldValidation() throws Exception {
        Logger.logStep(String.format("Verify Balance Transfer Account Number Required Field Validation"));
        balanceTransfer.verifyAccountNumberRequiredFieldValidation();
    }

    /**
     * Verify Balance Transfer Format Field Validation
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Balance Transfer Format Field Validation$")
    public void verifyBalanceTransferFormatFieldValidation() throws Exception {
        Logger.logStep("Verify Balance Transfer Field Validation");

        balanceTransfer.verifyFormatFieldValidation();
    }
}

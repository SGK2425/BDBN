package com.quantum.steps.ui.accountDetailOptions.disputeCharge;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class DisputeChargeSteps extends PageObject_Base {
    /**
     * Verify Dispute a Charge Takeover Opened
     * @throws Exception
     */
    @QAFTestStep
    @When("^Verify Dispute a Charge Takeover Opened$")
    public void verifyDisputeChargeTakeoverOpened() throws Exception {
        Logger.logStep("Verify Dispute a Charge Takeover Opened");
        disputeCharge.verifyTakeoverOpenedOrClosed(true);
    }

    /**
     * Dispute a Charge Takeover Is Not Opened
     * @throws Exception
     */
    @QAFTestStep
    @Given("^Dispute a Charge Takeover Is Not Opened$")
    public void verifyDisputeChargeTakeoverNotOpened() throws Exception {
        Logger.logStep("Dispute a Charge Takeover Is Not Opened");
        disputeCharge.verifyTakeoverOpenedOrClosed(false);
    }

    /**
     * User Close Dispute a Charge Takeover
     * @throws Exception
     */
    @QAFTestStep
    @Given("^User Close Dispute a Charge Takeover$")
    public void userCloseDisputeChargeTakeover() throws Exception {
        Logger.logStep("User Close Dispute a Charge Takeover");
        disputeCharge.verifyTakeoverOpenedOrClosed(false);
    }

    /**
     * User is on Dispute a Charge Takeover on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Given("^User is on Dispute a Charge Takeover on Step \"(.+)\"$")
    public void userIsOnDisputeChargeTakeoverStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("User is on Dispute a Charge Takeover on Step %s", currentStep));
        disputeCharge.verifyUserIsOnTakeoverStepX(currentStep);
    }

    /**
     * Verify Dispute a Charge Takeover on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Dispute a Charge Takeover on Step \"(.+)\"$")
    public void verifyDisputeChargeTakeoverOnStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Verify Dispute a Charge Takeover on Step %s", currentStep));
        disputeCharge.verifyTakeoverOnStepX(currentStep);
    }

    /**
     * User Click on Dispute a Charge Primary Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Dispute a Charge Takeover Primary Button$")
    public void clickOnDisputeChargeTakeoverPrimaryButton() throws Exception {
        Logger.logStep(String.format("User Click on Dispute a Charge Primary Button"));
        disputeCharge.clickOnTakeoverPrimaryButton();
    }

    /**
     * User Click on Dispute a Charge Takeover Exit Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Dispute a Charge Takeover Exit Button$")
    public void clickOnDisputeChargeTakeoverExitButton() throws Exception {
        Logger.logStep(String.format("User Click on Dispute a Charge Exit Button"));
        disputeCharge.clickOnTakeoverExitButton();
    }

    /**
     * User Click on Dispute a Charge Takeover Edit Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Dispute a Charge Takeover Edit Button$")
    public void clickOnDisputeChargeTakeoverEditButton() throws Exception {
        Logger.logStep(String.format("User Click on Dispute a Charge Takeover Edit Button"));
        disputeCharge.clickOnTakeoverEditButton();
    }

    /**
     * Verify Dispute a Charge Confirm Cancellation Components
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Dispute a Charge Confirm Cancellation Components$")
    public void verifyDisputeChargeConfirmCancellationComponents() throws Exception {
        Logger.logStep(String.format("Verify Dispute a Charge Confirm Cancellation Components"));
        disputeCharge.verifyConfirmCancellationComponents();
    }

    /**
     * User Click on Dispute a Charge Confirm Cancellation Stay Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Dispute a Charge Confirm Cancellation Stay Button$")
    public void clickOnDisputeChargeTakeoverStayButton() throws Exception {
        Logger.logStep(String.format("User Click on Dispute a Charge Confirm Cancellation Stay Button"));
        disputeCharge.clickOnTakeoverStayButton();
    }

    /**
     * User Click on Dispute a Charge Confirm Cancellation Leave Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Dispute a Charge Confirm Cancellation Leave Button$")
    public void clickOnDisputeChargeTakeoverLeaveButton() throws Exception {
        Logger.logStep(String.format("User Click on Dispute a Charge Confirm Cancellation Leave Button"));
        disputeCharge.clickOnTakeoverLeaveButton();
    }

    /**
     * Verify Dispute a Charge Form Initial View
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Dispute a Charge Form Initial View$")
    public void verifyDisputeChargeFormInitialView() throws Exception {
        Logger.logStep(String.format("Verify Dispute a Charge Form Initial View"));
        disputeCharge.verifyInitialView();
    }

    /**
     * User Initiate Dispute a Charge With "Reason for a Dispute" Selected
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Initiate Dispute a Charge With \"(.+)\" Option Selected$")
    public void initiateDisputeCharge(String reasonForDispute) throws Exception {
        Logger.logStep(String.format("User Initiate Dispute a Charge With \"%s\" Option Selected", reasonForDispute));
        disputeCharge.initiateDisputeCharge(reasonForDispute);
    }

    /**
     * User Initiate Dispute a Charge With "Reason for a Dispute" Selected With Proof "true/false"
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Initiate Dispute a Charge With \"(.+)\" Option Selected With Proof \"(.+)\"$")
    public void initiateDisputeChargeWithProof(String reasonForDispute, boolean withProof) throws Exception {
        Logger.logStep(String.format("User Initiate Dispute a Charge With \"%s\" Option Selected With Proof \"%s\"", reasonForDispute, withProof));
        disputeCharge.initiateDisputeCharge(reasonForDispute, withProof);
    }

    /**
     * Verify Dispute a Charge Form Components
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Dispute a Charge Form Components$")
    public void verifyDisputeChargeFormComponents() throws Exception {
        Logger.logStep(String.format("Verify Dispute a Charge Form Components"));
        disputeCharge.verifyFormComponents();
    }

    /**
     * User Enters Valid Data to Dispute a Charge Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Enters Valid Data to Dispute a Charge Form$")
    public void userEntersValidDataToDisputeChargeForm() throws Exception {
        Logger.logStep(String.format("User Enters Valid Data to Dispute a Charge Form"));
        disputeCharge.userEntersValidDataToForm();
    }

    /**
     * Verify Dispute a Charge Details Based on Data Provided by User
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Dispute a Charge Details Based on Data Provided by User$")
    public void verifyDisputeChargeDetailsBasedOnDataProvidedByUser() throws Exception {
        Logger.logStep(String.format("Verify Dispute a Charge Details Based on Data Provided by User"));
        disputeCharge.verifyDetailsBasedOnDataProvidedByUser();
    }

    /**
     * Verify Dispute a Charge Confirmation Details
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Dispute a Charge Confirmation Details$")
    public void verifyDisputeChargeConfirmationDetails() throws Exception {
        Logger.logStep(String.format("Verify Dispute a Charge Confirmation Details"));
        disputeCharge.verifyConfirmationDetails();
    }

    /**
     * Verify Dispute a Charge Common Required Field Validation
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Dispute a Charge Common Required Field Validation$")
    public void verifyDisputeChargeCommonRequiredFieldValidation() throws Exception {
        Logger.logStep(String.format("Verify Dispute a Charge Common Required Field Validation"));
        disputeCharge.verifyCommonRequiredFieldValidation();
    }

    /**
     * Verify Dispute a Charge Required Field Validation
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Dispute a Charge Required Field Validation$")
    public void verifyDisputeChargeRequiredFieldValidation() throws Exception {
        Logger.logStep(String.format("Verify Dispute a Charge Required Field Validation"));
        disputeCharge.verifyRequiredFieldValidation();
    }

    /**
     * Verify Dispute a Charge Common Format Field Validation
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Dispute a Charge Common Format Field Validation$")
    public void verifyDisputeChargeCommonFormatFieldValidation() throws Exception {
        Logger.logStep(String.format("Verify Dispute a Charge Common Required Field Validation"));
        disputeCharge.verifyCommonFormatFieldValidation();
    }

    /**
     * Verify Dispute a Charge Format Field Validation
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Dispute a Charge Format Field Validation$")
    public void verifyDisputeChargeFormatFieldValidation() throws Exception {
        Logger.logStep("Verify Dispute a Charge Field Validation");
        disputeCharge.verifyFormatFieldValidation();
    }

    /**
     * Verify Dispute a Charge Form Data Still Persists
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Dispute a Charge Form Data Still Persists$")
    public void verifyDisputeChargeFormDataStillPersists() throws Exception {
        Logger.logStep(String.format("Verify Dispute a Charge Form Data Still Persists"));
        disputeCharge.verifyFormDataStillPersists();
    }

    /**
     * User Enters Transaction Date to Dispute a Charge Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Enters Transaction Date to Dispute a Charge Form$")
    public void userEntersTransactionDateToDisputeChargeForm() throws Exception {
        Logger.logStep(String.format("Verify Dispute a Charge Form Data Still Persists"));
        disputeCharge.userEntersTransactionDate();
    }

    /**
     * User Clear Dispute a Charge Form Data
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Clear Dispute a Charge Form Data$")
    public void clearDisputeChargeFormData() throws Exception {
        Logger.logStep(String.format("User Clear Dispute a Charge Form Data"));
        disputeCharge.clearFormData();
    }

    /**
     * Verify User is Not Able to Proceed to Next Step on Dispute a Charge Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify User is Not Able to Proceed to Next Step on Dispute a Charge Form$")
    public void VerifyUserDoNotProceedOnDisputeChargeForm() throws Exception {
        Logger.logStep(String.format("Verify User is Not Able to Proceed to Next Step on Dispute a Charge Form"));
        disputeCharge.verifyUserDoNotProceed();
    }

    /**
     * User Click on Dispute This Transaction Button on Credit Card Transaction Details Page
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("User Click on Dispute Transaction Button on Credit Card Transaction Details Page")
    public void clickDisputeTransactionButtonOnCreditCardTransactionDetailsPage() throws Exception {
        Logger.logStep("User Click on Dispute Transaction Button on Credit Card Transaction Details Page");
        disputeCharge.clickDisputeTransactionButton();
    }
}
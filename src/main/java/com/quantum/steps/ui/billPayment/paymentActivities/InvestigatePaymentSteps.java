package com.quantum.steps.ui.billPayment.paymentActivities;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class InvestigatePaymentSteps extends PageObject_Base {
    /**
     * Verify Investigate Payment Takeover Opened
     * @throws Exception
     */
    @QAFTestStep
    @When("^Verify Investigate Payment Takeover Opened$")
    public void verifyInvestigatePaymentTakeoverOpened() throws Exception {
        Logger.logStep("Verify Investigate Payment Takeover Opened");
        investigatePayment.verifyTakeoverOpenedOrClosed(true);
    }

    /**
     * Investigate Payment Takeover Is Not Opened
     * @throws Exception
     */
    @QAFTestStep
    @Given("^Investigate Payment Takeover Is Not Opened$")
    public void verifyInvestigatePaymentTakeoverNotOpened() throws Exception {
        Logger.logStep("Investigate Payment Takeover Is Not Opened");
        investigatePayment.verifyTakeoverOpenedOrClosed(false);
    }

    /**
     * User Close Investigate Payment Takeover
     * @throws Exception
     */
    @QAFTestStep
    @Given("^User Close Investigate Payment Takeover$")
    public void userCloseInvestigatePaymentTakeover() throws Exception {
        Logger.logStep("User Close Investigate Payment Takeover");
        investigatePayment.verifyTakeoverOpenedOrClosed(false);
    }

    /**
     * User is on Investigate Payment Takeover on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Given("^User is on Investigate Payment Takeover on Step \"(.+)\"$")
    public void userIsOnInvestigatePaymentTakeoverStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("User is on Investigate Payment Takeover on Step %s", currentStep));
        investigatePayment.verifyUserIsOnTakeoverStepX(currentStep);
    }

    /**
     * Verify Investigate Payment Takeover on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Investigate Payment Takeover on Step \"(.+)\"$")
    public void verifyInvestigatePaymentTakeoverOnStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Verify Investigate Payment Takeover on Step %s", currentStep));
        investigatePayment.verifyTakeoverOnStepX(currentStep);
    }

    /**
     * User Click on Investigate Payment Primary Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Investigate Payment Takeover Primary Button$")
    public void clickOnInvestigatePaymentTakeoverPrimaryButton() throws Exception {
        Logger.logStep(String.format("User Click on Investigate Payment Primary Button"));
        investigatePayment.clickOnTakeoverPrimaryButton();
    }

    /**
     * User Click on Investigate Payment Takeover Exit Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Investigate Payment Takeover Exit Button$")
    public void clickOnInvestigatePaymentTakeoverExitButton() throws Exception {
        Logger.logStep(String.format("User Click on Investigate Payment Exit Button"));
        investigatePayment.clickOnTakeoverExitButton();
    }

    /**
     * User Click on Investigate Payment Takeover Edit Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Investigate Payment Takeover Edit Button$")
    public void clickOnInvestigatePaymentTakeoverEditButton() throws Exception {
        Logger.logStep(String.format("User Click on Investigate Payment Takeover Edit Button"));
        investigatePayment.clickOnTakeoverEditButton();
    }

    /**
     * Verify Investigate Payment Confirm Cancellation Components
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Investigate Payment Confirm Cancellation Components$")
    public void verifyInvestigatePaymentConfirmCancellationComponents() throws Exception {
        Logger.logStep(String.format("Verify Investigate Payment Confirm Cancellation Components"));
        investigatePayment.verifyConfirmCancellationComponents();
    }

    /**
     * User Click on Investigate Payment Confirm Cancellation Stay Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Investigate Payment Confirm Cancellation Stay Button$")
    public void clickOnInvestigatePaymentTakeoverStayButton() throws Exception {
        Logger.logStep(String.format("User Click on Investigate Payment Confirm Cancellation Stay Button"));
        investigatePayment.clickOnTakeoverStayButton();
    }

    /**
     * User Click on Investigate Payment Confirm Cancellation Leave Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Investigate Payment Confirm Cancellation Leave Button$")
    public void clickOnInvestigatePaymentTakeoverLeaveButton() throws Exception {
        Logger.logStep(String.format("User Click on Investigate Payment Confirm Cancellation Leave Button"));
        investigatePayment.clickOnTakeoverLeaveButton();
    }

    /**
     * Verify Investigate Payment Form Initial View
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Investigate Payment Form Initial View$")
    public void verifyInvestigatePaymentFormInitialView() throws Exception {
        Logger.logStep(String.format("Verify Investigate Payment Form Initial View"));
        investigatePayment.verifyInitialView();
    }

    /**
     * User Initiate Investigate Payment
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Initiate Investigate Payment$")
    public void initiateInvestigatePayment() throws Exception {
        Logger.logStep(String.format("User Initiate Investigate Payment"));
        investigatePayment.initiateInvestigatePayment();
    }

    /**
     * User Initiate Investigate Payment Edit
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Initiate Investigate Payment Edit$")
    public void initiateInvestigatePaymentEdit() throws Exception {
        Logger.logStep(String.format("User Initiate Investigate Payment Edit"));
        investigatePayment.initiateInvestigatePaymentEdit();
    }

    /**
     * Verify Investigate Payment Form Components
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Investigate Payment Form Components$")
    public void verifyInvestigatePaymentFormComponents() throws Exception {
        Logger.logStep(String.format("Verify Investigate Payment Form Components"));
        investigatePayment.verifyFormComponents();
    }

    /**
     * User Enters Valid Data to Investigate Payment Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Enters Valid Data to Investigate Payment Form$")
    public void userEntersValidDataToInvestigatePaymentForm() throws Exception {
        Logger.logStep(String.format("User Enters Valid Data to Investigate Payment Form"));
        investigatePayment.userEntersValidDataToForm();
    }

    /**
     * Verify Investigate Payment Details Based on Data Provided by User
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Investigate Payment Details Based on Data Provided by User$")
    public void verifyInvestigatePaymentDetailsBasedOnDataProvidedByUser() throws Exception {
        Logger.logStep(String.format("Verify Investigate Payment Details Based on Data Provided by User"));
        investigatePayment.verifyDetailsBasedOnDataProvidedByUser();
    }

    /**
     * Verify Investigate Payment Confirmation Details
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Investigate Payment Confirmation Details$")
    public void verifyInvestigatePaymentConfirmationDetails() throws Exception {
        Logger.logStep(String.format("Verify Investigate Payment Confirmation Details"));
        investigatePayment.verifyConfirmationDetails();
    }

    /**
     * Verify Investigate Payment Required Field Validation
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Investigate Payment Required Field Validation$")
    public void verifyInvestigatePaymentRequiredFieldValidation() throws Exception {
        Logger.logStep(String.format("Verify Investigate Payment Required Field Validation"));
        investigatePayment.verifyRequiredFieldValidation();
    }

    /**
     * Verify Investigate Payment Format Field Validation
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Investigate Payment Format Field Validation$")
    public void verifyInvestigatePaymentFormatFieldValidation() throws Exception {
        Logger.logStep("Verify Investigate Payment Field Validation");
        investigatePayment.verifyFormatFieldValidation();
    }

    /**
     * Verify Investigate Payment Form Data Still Persists
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Investigate Payment Form Data Still Persists$")
    public void verifyInvestigatePaymentFormDataStillPersists() throws Exception {
        Logger.logStep(String.format("Verify Investigate Payment Form Data Still Persists"));
        investigatePayment.verifyFormDataStillPersists();
    }
}

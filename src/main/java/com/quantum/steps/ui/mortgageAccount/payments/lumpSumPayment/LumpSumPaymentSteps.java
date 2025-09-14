package com.quantum.steps.ui.mortgageAccount.payments.lumpSumPayment;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class LumpSumPaymentSteps extends PageObject_Base {
    /**
     * Verify Lump Sum Payment Takeover Opened
     * @throws Exception
     */
    @QAFTestStep
    @When("^Verify Lump Sum Payment Takeover Opened$")
    public void verifyLumpSumPaymentTakeoverOpened() throws Exception {
        Logger.logStep("Verify Lump Sum Payment Takeover Opened");
        lumpSumPayment.verifyTakeoverOpenedOrClosed(true);
    }

    /**
     * Lump Sum Payment Takeover Is Not Opened
     * @throws Exception
     */
    @QAFTestStep
    @Given("^Lump Sum Payment Takeover Is Not Opened$")
    public void verifyLumpSumPaymentTakeoverNotOpened() throws Exception {
        Logger.logStep("Lump Sum Payment Takeover Is Not Opened");
        lumpSumPayment.verifyTakeoverOpenedOrClosed(false);
    }

    /**
     * User Close Lump Sum Payment Takeover
     * @throws Exception
     */
    @QAFTestStep
    @Given("^User Close Lump Sum Payment Takeover$")
    public void userCloseLumpSumPaymentTakeover() throws Exception {
        Logger.logStep("User Close Lump Sum Payment Takeover");
        lumpSumPayment.verifyTakeoverOpenedOrClosed(false);
    }

    /**
     * User is on Lump Sum Payment Takeover on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Given("^User is on Lump Sum Payment Takeover on Step \"(.+)\"$")
    public void userIsOnLumpSumPaymentTakeoverStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("User is on Lump Sum Payment Takeover on Step %s", currentStep));
        lumpSumPayment.verifyUserIsOnTakeoverStepX(currentStep);
    }

    /**
     * Verify Lump Sum Payment Takeover on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Lump Sum Payment Takeover on Step \"(.+)\"$")
    public void verifyLumpSumPaymentTakeoverOnStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Verify Lump Sum Payment Takeover on Step %s", currentStep));
        lumpSumPayment.verifyTakeoverOnStepX(currentStep);
    }

    /**
     * User Click on Lump Sum Payment Primary Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Lump Sum Payment Takeover Primary Button$")
    public void clickOnLumpSumPaymentTakeoverPrimaryButton() throws Exception {
        Logger.logStep(String.format("User Click on Lump Sum Payment Primary Button"));
        lumpSumPayment.clickOnTakeoverPrimaryButton();
    }

    /**
     * User Click on Lump Sum Payment Takeover Exit Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Lump Sum Payment Takeover Exit Button$")
    public void clickOnLumpSumPaymentTakeoverExitButton() throws Exception {
        Logger.logStep(String.format("User Click on Lump Sum Payment Exit Button"));
        lumpSumPayment.clickOnTakeoverExitButton();
    }

    /**
     * User Click on Lump Sum Payment Takeover Edit Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Lump Sum Payment Takeover Edit Button$")
    public void clickOnLumpSumPaymentTakeoverEditButton() throws Exception {
        Logger.logStep(String.format("User Click on Lump Sum Payment Takeover Edit Button"));
        lumpSumPayment.clickOnTakeoverEditButton();
    }

    /**
     * Verify Lump Sum Payment Confirm Cancellation Components
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Lump Sum Payment Confirm Cancellation Components$")
    public void verifyLumpSumPaymentConfirmCancellationComponents() throws Exception {
        Logger.logStep(String.format("Verify Lump Sum Payment Confirm Cancellation Components"));
        lumpSumPayment.verifyConfirmCancellationComponents();
    }

    /**
     * User Click on Lump Sum Payment Confirm Cancellation Stay Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Lump Sum Payment Confirm Cancellation Stay Button$")
    public void clickOnLumpSumPaymentTakeoverStayButton() throws Exception {
        Logger.logStep(String.format("User Click on Lump Sum Payment Confirm Cancellation Stay Button"));
        lumpSumPayment.clickOnTakeoverStayButton();
    }

    /**
     * User Click on Lump Sum Payment Confirm Cancellation Leave Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Lump Sum Payment Confirm Cancellation Leave Button$")
    public void clickOnLumpSumPaymentTakeoverLeaveButton() throws Exception {
        Logger.logStep(String.format("User Click on Lump Sum Payment Confirm Cancellation Leave Button"));
        lumpSumPayment.clickOnTakeoverLeaveButton();
    }

    /**
     * Verify Lump Sum Payment Form Initial View
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Lump Sum Payment Form Initial View$")
    public void verifyLumpSumPaymentFormInitialView() throws Exception {
        Logger.logStep(String.format("Verify Lump Sum Payment Form Initial View"));
        lumpSumPayment.verifyInitialView();
    }

    /**
     * User Initiate Lump Sum Payment
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Initiate Lump Sum Payment$")
    public void initiateLumpSumPayment() throws Exception {
        Logger.logStep("User Initiate Lump Sum Payment");
        lumpSumPayment.initiateLumpSumPayment();
    }

    /**
     * Verify Lump Sum Payment Form Components
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Lump Sum Payment Form Components$")
    public void verifyLumpSumPaymentFormComponents() throws Exception {
        Logger.logStep(String.format("Verify Lump Sum Payment Form Components"));
        lumpSumPayment.verifyFormComponents();
    }

    /**
     * User Enters Valid Data to Lump Sum Payment Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Enters Valid Data to Lump Sum Payment Form$")
    public void userEntersValidDataToLumpSumPaymentForm() throws Exception {
        Logger.logStep(String.format("User Enters Valid Data to Lump Sum Payment Form"));
        lumpSumPayment.userEntersValidDataToForm();
    }

    /**
     * Verify Lump Sum Payment Details Based on Data Provided by User
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Lump Sum Payment Details Based on Data Provided by User$")
    public void verifyLumpSumPaymentDetailsBasedOnDataProvidedByUser() throws Exception {
        Logger.logStep(String.format("Verify Lump Sum Payment Details Based on Data Provided by User"));
        lumpSumPayment.verifyDetailsBasedOnDataProvidedByUser();
    }

    /**
     * Verify Lump Sum Payment Confirmation Details
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Lump Sum Payment Confirmation Details$")
    public void verifyLumpSumPaymentConfirmationDetails() throws Exception {
        Logger.logStep(String.format("Verify Lump Sum Payment Confirmation Details"));
        lumpSumPayment.verifyConfirmationDetails();
    }

    /**
     * Verify Lump Sum Payment Required Field Validation
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Lump Sum Payment Required Field Validation$")
    public void verifyLumpSumPaymentRequiredFieldValidation() throws Exception {
        Logger.logStep(String.format("Verify Lump Sum Payment Required Field Validation"));
        lumpSumPayment.verifyRequiredFieldValidation();
    }

    /**
     * Verify Lump Sum Payment Format Field Validation
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Lump Sum Payment Format Field Validation$")
    public void verifyLumpSumPaymentFormatFieldValidation() throws Exception {
        Logger.logStep("Verify Lump Sum Payment Field Validation");
        lumpSumPayment.verifyFormatFieldValidation();
    }

    /**
     * Verify Lump Sum Payment Form Data Still Persists
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Lump Sum Payment Form Data Still Persists$")
    public void verifyLumpSumPaymentFormDataStillPersists() throws Exception {
        Logger.logStep(String.format("Verify Lump Sum Payment Form Data Still Persists"));
        lumpSumPayment.verifyFormDataStillPersists();
    }

    /**
     * Verify Prepayment Options Link Navigation Works on Lump Sum Payment
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Prepayment Options Link Navigation Works on Lump Sum Payment$")
    public void verifyPrepaymentOptionsLinkNavigationWorksOnLumpSumPayment() throws Exception {
        Logger.logStep(String.format("Verify Prepayment Options Link Navigation Works on Lump Sum Payment"));
        lumpSumPayment.verifyPrepaymentOptionsLinkNavigation();
    }

    /**
     * Verify Payment Amount Tool Tip on Lump Sum Payment
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Payment Amount Tool Tip on Lump Sum Payment$")
    public void verifyPaymentAmountToolTipOnLumpSumPayment() throws Exception {
        Logger.logStep(String.format("Verify Payment Amount Tool Tip on Lump Sum Payment"));
        lumpSumPayment.verifyPaymentAmountToolTip();
    }
}
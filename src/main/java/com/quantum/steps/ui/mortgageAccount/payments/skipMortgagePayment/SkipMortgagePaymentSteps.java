package com.quantum.steps.ui.mortgageAccount.payments.skipMortgagePayment;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class SkipMortgagePaymentSteps extends PageObject_Base {
    /**
     * Verify Skip Mortgage Payment Takeover Opened
     * @throws Exception
     */
    @QAFTestStep
    @When("^Verify Skip Mortgage Payment Takeover Opened$")
    public void verifySkipMortgagePaymentTakeoverOpened() throws Exception {
        Logger.logStep("Verify Skip Mortgage Payment Takeover Opened");
        skipMortgagePayment.verifyTakeoverOpenedOrClosed(true);
    }

    /**
     * Skip Mortgage Payment Takeover Is Not Opened
     * @throws Exception
     */
    @QAFTestStep
    @Given("^Skip Mortgage Payment Takeover Is Not Opened$")
    public void verifySkipMortgagePaymentTakeoverNotOpened() throws Exception {
        Logger.logStep("Skip Mortgage Payment Takeover Is Not Opened");
        skipMortgagePayment.verifyTakeoverOpenedOrClosed(false);
    }

    /**
     * User Close Skip Mortgage Payment Takeover
     * @throws Exception
     */
    @QAFTestStep
    @Given("^User Close Skip Mortgage Payment Takeover$")
    public void userCloseSkipMortgagePaymentTakeover() throws Exception {
        Logger.logStep("User Close Skip Mortgage Payment Takeover");
        skipMortgagePayment.verifyTakeoverOpenedOrClosed(false);
    }

    /**
     * User is on Skip Mortgage Payment Takeover on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Given("^User is on Skip Mortgage Payment Takeover on Step \"(.+)\"$")
    public void userIsOnSkipMortgagePaymentTakeoverStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("User is on Skip Mortgage Payment Takeover on Step %s", currentStep));
        skipMortgagePayment.verifyUserIsOnTakeoverStepX(currentStep);
    }

    /**
     * Verify Skip Mortgage Payment Takeover on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Skip Mortgage Payment Takeover on Step \"(.+)\"$")
    public void verifySkipMortgagePaymentTakeoverOnStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Verify Skip Mortgage Payment Takeover on Step %s", currentStep));
        skipMortgagePayment.verifyTakeoverOnStepX(currentStep);
    }

    /**
     * User Click on Skip Mortgage Payment Primary Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Skip Mortgage Payment Takeover Primary Button$")
    public void clickOnSkipMortgagePaymentTakeoverPrimaryButton() throws Exception {
        Logger.logStep(String.format("User Click on Skip Mortgage Payment Primary Button"));
        skipMortgagePayment.clickOnTakeoverPrimaryButton();
    }

    /**
     * User Click on Skip Mortgage Payment Takeover Exit Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Skip Mortgage Payment Takeover Exit Button$")
    public void clickOnSkipMortgagePaymentTakeoverExitButton() throws Exception {
        Logger.logStep(String.format("User Click on Skip Mortgage Payment Exit Button"));
        skipMortgagePayment.clickOnTakeoverExitButton();
    }

    /**
     * User Click on Skip Mortgage Payment Takeover Edit Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Skip Mortgage Payment Takeover Edit Button$")
    public void clickOnSkipMortgagePaymentTakeoverEditButton() throws Exception {
        Logger.logStep(String.format("User Click on Skip Mortgage Payment Takeover Edit Button"));
        skipMortgagePayment.clickOnTakeoverEditButton();
    }

    /**
     * Verify Skip Mortgage Payment Confirm Cancellation Components
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Skip Mortgage Payment Confirm Cancellation Components$")
    public void verifySkipMortgagePaymentConfirmCancellationComponents() throws Exception {
        Logger.logStep(String.format("Verify Skip Mortgage Payment Confirm Cancellation Components"));
        skipMortgagePayment.verifyConfirmCancellationComponents();
    }

    /**
     * User Click on Skip Mortgage Payment Confirm Cancellation Stay Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Skip Mortgage Payment Confirm Cancellation Stay Button$")
    public void clickOnSkipMortgagePaymentTakeoverStayButton() throws Exception {
        Logger.logStep(String.format("User Click on Skip Mortgage Payment Confirm Cancellation Stay Button"));
        skipMortgagePayment.clickOnTakeoverStayButton();
    }

    /**
     * User Click on Skip Mortgage Payment Confirm Cancellation Leave Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Skip Mortgage Payment Confirm Cancellation Leave Button$")
    public void clickOnSkipMortgagePaymentTakeoverLeaveButton() throws Exception {
        Logger.logStep(String.format("User Click on Skip Mortgage Payment Confirm Cancellation Leave Button"));
        skipMortgagePayment.clickOnTakeoverLeaveButton();
    }

    /**
     * Verify Skip Mortgage Payment Form Initial View
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Skip Mortgage Payment Form Initial View$")
    public void verifySkipMortgagePaymentFormInitialView() throws Exception {
        Logger.logStep(String.format("Verify Skip Mortgage Payment Form Initial View"));
        skipMortgagePayment.verifyInitialView();
    }

    /**
     * User Initiate Skip Mortgage Payment With "Single Cheque/Series Of Cheques/Pre-Authorized Debit" Option Selected
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Initiate Skip Mortgage Payment With Co-Borrower Option as \"(.+)\" and Guarantor Option as \"(.+)\"$")
    public void initiateSkipMortgagePayment(boolean haveCoBorrower, boolean haveGuarantor) throws Exception {
        Logger.logStep(
                String.format("User Initiate Skip Mortgage Payment With Co-Borrower Option as %s and Guarantor Option as %s",
                        haveCoBorrower, haveGuarantor));
        skipMortgagePayment.initiateSkipMortgagePayment(haveCoBorrower, haveGuarantor);
    }

    /**
     * Verify Skip Mortgage Payment Form Components
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Skip Mortgage Payment Form Components$")
    public void verifySkipMortgagePaymentFormComponents() throws Exception {
        Logger.logStep(String.format("Verify Skip Mortgage Payment Form Components"));
        skipMortgagePayment.verifyFormComponents();
    }

    /**
     * User Enters Valid Data to Skip Mortgage Payment Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Enters Valid Data to Skip Mortgage Payment Form$")
    public void userEntersValidDataToSkipMortgagePaymentForm() throws Exception {
        Logger.logStep(String.format("User Enters Valid Data to Skip Mortgage Payment Form"));
        skipMortgagePayment.userEntersValidDataToForm();
    }

    /**
     * Verify Skip Mortgage Payment Details Based on Data Provided by User
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Skip Mortgage Payment Details Based on Data Provided by User$")
    public void verifySkipMortgagePaymentDetailsBasedOnDataProvidedByUser() throws Exception {
        Logger.logStep(String.format("Verify Skip Mortgage Payment Details Based on Data Provided by User"));
        skipMortgagePayment.verifyDetailsBasedOnDataProvidedByUser();
    }

    /**
     * Verify Skip Mortgage Payment Confirmation Details
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Skip Mortgage Payment Confirmation Details$")
    public void verifySkipMortgagePaymentConfirmationDetails() throws Exception {
        Logger.logStep(String.format("Verify Skip Mortgage Payment Confirmation Details"));
        skipMortgagePayment.verifyConfirmationDetails();
    }

    /**
     * Verify Skip Mortgage Payment Required Field Validation
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Skip Mortgage Payment Required Field Validation$")
    public void verifySkipMortgagePaymentRequiredFieldValidation() throws Exception {
        Logger.logStep(String.format("Verify Skip Mortgage Payment Required Field Validation"));
        skipMortgagePayment.verifyRequiredFieldValidation();
    }

    /**
     * Verify Skip Mortgage Payment Format Field Validation
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Skip Mortgage Payment Format Field Validation$")
    public void verifySkipMortgagePaymentFormatFieldValidation() throws Exception {
        Logger.logStep("Verify Skip Mortgage Payment Field Validation");
        skipMortgagePayment.verifyFormatFieldValidation();
    }

    /**
     * Verify Skip Mortgage Payment Form Data Still Persists
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Skip Mortgage Payment Form Data Still Persists$")
    public void verifySkipMortgagePaymentFormDataStillPersists() throws Exception {
        Logger.logStep(String.format("Verify Skip Mortgage Payment Form Data Still Persists"));
        skipMortgagePayment.verifyFormDataStillPersists();
    }

    /**
     * Verify Learn More About Skipping Payments Link Navigation Works on Skip Mortgage Payment
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Learn More About Skipping Payments Link Navigation Works on Skip Mortgage Payment$")
    public void verifyLearnMoreAboutSkippingPaymentsLinkNavigationWorksOnSkipMortgagePayment() throws Exception {
        Logger.logStep(String.format("Verify Learn More About Skipping Payments Link Navigation Works on Skip Mortgage Payment"));
        skipMortgagePayment.verifyLearnMoreAboutSkippingPaymentsLinkNavigation();
    }

    /**
     * Verify Terms and Conditions Link Navigation Works on Skip Mortgage Payment
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Terms and Conditions Link Navigation Works on Skip Mortgage Payment$")
    public void verifyTermsConditionsLinkNavigationWorksOnSkipMortgagePayment() throws Exception {
        Logger.logStep(String.format("Verify Terms and Conditions Link Navigation Works on Skip Mortgage Payment"));
        skipMortgagePayment.verifyTermsConditionsLinkNavigation();
    }

    /**
     * Verify Date of Next Payment Tool Tip on Skip Mortgage Payment
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Date of Next Payment Tool Tip on Skip Mortgage Payment$")
    public void verifyDateOfNextPaymentToolTipOnSkipMortgagePayment() throws Exception {
        Logger.logStep(String.format("Verify Date of Next Payment Tool Tip on Skip Mortgage Payment"));
        skipMortgagePayment.verifyDateOfNextPaymentToolTip();
    }
}
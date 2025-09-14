package com.quantum.steps.ui.mortgageAccount.payments.increaseMortgagePayments;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class IncreaseMortgagePaymentsSteps extends PageObject_Base {
    /**
     * Verify Increase Mortgage Payments Takeover Opened
     * @throws Exception
     */
    @QAFTestStep
    @When("^Verify Increase Mortgage Payments Takeover Opened$")
    public void verifyIncreaseMortgagePaymentsTakeoverOpened() throws Exception {
        Logger.logStep("Verify Increase Mortgage Payments Takeover Opened");
        increaseMortgagePayments.verifyTakeoverOpenedOrClosed(true);
    }

    /**
     * Increase Mortgage Payments Takeover Is Not Opened
     * @throws Exception
     */
    @QAFTestStep
    @Given("^Increase Mortgage Payments Takeover Is Not Opened$")
    public void verifyIncreaseMortgagePaymentsTakeoverNotOpened() throws Exception {
        Logger.logStep("Increase Mortgage Payments Takeover Is Not Opened");
        increaseMortgagePayments.verifyTakeoverOpenedOrClosed(false);
    }

    /**
     * User Close Increase Mortgage Payments Takeover
     * @throws Exception
     */
    @QAFTestStep
    @Given("^User Close Increase Mortgage Payments Takeover$")
    public void userCloseIncreaseMortgagePaymentsTakeover() throws Exception {
        Logger.logStep("User Close Increase Mortgage Payments Takeover");
        increaseMortgagePayments.verifyTakeoverOpenedOrClosed(false);
    }

    /**
     * User is on Increase Mortgage Payments Takeover on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Given("^User is on Increase Mortgage Payments Takeover on Step \"(.+)\"$")
    public void userIsOnIncreaseMortgagePaymentsTakeoverStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("User is on Increase Mortgage Payments Takeover on Step %s", currentStep));
        increaseMortgagePayments.verifyUserIsOnTakeoverStepX(currentStep);
    }

    /**
     * Verify Increase Mortgage Payments Takeover on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Increase Mortgage Payments Takeover on Step \"(.+)\"$")
    public void verifyIncreaseMortgagePaymentsTakeoverOnStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Verify Increase Mortgage Payments Takeover on Step %s", currentStep));
        increaseMortgagePayments.verifyTakeoverOnStepX(currentStep);
    }

    /**
     * User Click on Increase Mortgage Payments Primary Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Increase Mortgage Payments Takeover Primary Button$")
    public void clickOnIncreaseMortgagePaymentsTakeoverPrimaryButton() throws Exception {
        Logger.logStep(String.format("User Click on Increase Mortgage Payments Primary Button"));
        increaseMortgagePayments.clickOnTakeoverPrimaryButton();
    }

    /**
     * User Click on Increase Mortgage Payments Takeover Exit Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Increase Mortgage Payments Takeover Exit Button$")
    public void clickOnIncreaseMortgagePaymentsTakeoverExitButton() throws Exception {
        Logger.logStep(String.format("User Click on Increase Mortgage Payments Exit Button"));
        increaseMortgagePayments.clickOnTakeoverExitButton();
    }

    /**
     * User Click on Increase Mortgage Payments Takeover Edit Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Increase Mortgage Payments Takeover Edit Button$")
    public void clickOnIncreaseMortgagePaymentsTakeoverEditButton() throws Exception {
        Logger.logStep(String.format("User Click on Increase Mortgage Payments Takeover Edit Button"));
        increaseMortgagePayments.clickOnTakeoverEditButton();
    }

    /**
     * Verify Increase Mortgage Payments Confirm Cancellation Components
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Increase Mortgage Payments Confirm Cancellation Components$")
    public void verifyIncreaseMortgagePaymentsConfirmCancellationComponents() throws Exception {
        Logger.logStep(String.format("Verify Increase Mortgage Payments Confirm Cancellation Components"));
        increaseMortgagePayments.verifyConfirmCancellationComponents();
    }

    /**
     * User Click on Increase Mortgage Payments Confirm Cancellation Stay Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Increase Mortgage Payments Confirm Cancellation Stay Button$")
    public void clickOnIncreaseMortgagePaymentsTakeoverStayButton() throws Exception {
        Logger.logStep(String.format("User Click on Increase Mortgage Payments Confirm Cancellation Stay Button"));
        increaseMortgagePayments.clickOnTakeoverStayButton();
    }

    /**
     * User Click on Increase Mortgage Payments Confirm Cancellation Leave Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Increase Mortgage Payments Confirm Cancellation Leave Button$")
    public void clickOnIncreaseMortgagePaymentsTakeoverLeaveButton() throws Exception {
        Logger.logStep(String.format("User Click on Increase Mortgage Payments Confirm Cancellation Leave Button"));
        increaseMortgagePayments.clickOnTakeoverLeaveButton();
    }

    /**
     * Verify Increase Mortgage Payments Form Initial View
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Increase Mortgage Payments Form Initial View$")
    public void verifyIncreaseMortgagePaymentsFormInitialView() throws Exception {
        Logger.logStep(String.format("Verify Increase Mortgage Payments Form Initial View"));
        increaseMortgagePayments.verifyInitialView();
    }

    /**
     * User Initiate Increase Mortgage Payments Option as "New Amount/Percentage Increase" With Co-Borrower Option as "True/False" and Guarantor Option as "True/False"
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Initiate Increase Mortgage Payments Option as \"(.+)\" With Co-Borrower Option as \"(.+)\" and Guarantor Option as \"(.+)\"$")
    public void initiateIncreaseMortgagePayments(String increasePaymentsOption, boolean haveCoBorrower, boolean haveGuarantor) throws Exception {
        Logger.logStep(String.format("User Initiate Increase Mortgage Payments Option as %s With Co-Borrower Option as %s and Guarantor Option as %s",
                increasePaymentsOption, haveCoBorrower, haveGuarantor));
        increaseMortgagePayments.initiateIncreaseMortgagePayments(increasePaymentsOption, haveCoBorrower, haveGuarantor);
    }

    /**
     * Verify Increase Mortgage Payments Form Components
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Increase Mortgage Payments Form Components$")
    public void verifyIncreaseMortgagePaymentsFormComponents() throws Exception {
        Logger.logStep(String.format("Verify Increase Mortgage Payments Form Components"));
        increaseMortgagePayments.verifyFormComponents();
    }

    /**
     * User Enters Valid Data to Increase Mortgage Payments Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Enters Valid Data to Increase Mortgage Payments Form$")
    public void userEntersValidDataToIncreaseMortgagePaymentsForm() throws Exception {
        Logger.logStep(String.format("User Enters Valid Data to Increase Mortgage Payments Form"));
        increaseMortgagePayments.userEntersValidDataToForm();
    }

    /**
     * Verify Increase Mortgage Payments Details Based on Data Provided by User
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Increase Mortgage Payments Details Based on Data Provided by User$")
    public void verifyIncreaseMortgagePaymentsDetailsBasedOnDataProvidedByUser() throws Exception {
        Logger.logStep(String.format("Verify Increase Mortgage Payments Details Based on Data Provided by User"));
        increaseMortgagePayments.verifyDetailsBasedOnDataProvidedByUser();
    }

    /**
     * Verify Increase Mortgage Payments Confirmation Details
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Increase Mortgage Payments Confirmation Details$")
    public void verifyIncreaseMortgagePaymentsConfirmationDetails() throws Exception {
        Logger.logStep(String.format("Verify Increase Mortgage Payments Confirmation Details"));
        increaseMortgagePayments.verifyConfirmationDetails();
    }

    /**
     * Verify Increase Mortgage Payments Required Field Validation
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Increase Mortgage Payments Required Field Validation$")
    public void verifyIncreaseMortgagePaymentsRequiredFieldValidation() throws Exception {
        Logger.logStep(String.format("Verify Increase Mortgage Payments Required Field Validation"));
        increaseMortgagePayments.verifyRequiredFieldValidation();
    }

    /**
     * Verify Increase Mortgage Payments Format Field Validation
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Increase Mortgage Payments Format Field Validation$")
    public void verifyIncreaseMortgagePaymentsFormatFieldValidation() throws Exception {
        Logger.logStep("Verify Increase Mortgage Payments Field Validation");
        increaseMortgagePayments.verifyFormatFieldValidation();
    }

    /**
     * Verify Increase Mortgage Payments Form Data Still Persists
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Increase Mortgage Payments Form Data Still Persists$")
    public void verifyIncreaseMortgagePaymentsFormDataStillPersists() throws Exception {
        Logger.logStep(String.format("Verify Increase Mortgage Payments Form Data Still Persists"));
        increaseMortgagePayments.verifyFormDataStillPersists();
    }

    /**
     * Verify Prepayment Options Link Navigation Works on Increase Mortgage Payments
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Prepayment Options Link Navigation Works on Increase Mortgage Payments$")
    public void verifyPrepaymentOptionsLinkNavigationWorksOnIncreaseMortgagePayments() throws Exception {
        Logger.logStep(String.format("Verify Prepayment Options Link Navigation Works on Increase Mortgage Payments"));
        increaseMortgagePayments.verifyPrepaymentOptionsLinkNavigation();
    }

    /**
     * Verify New Payment Amount Tool Tip on Increase Mortgage Payments
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify New Payment Amount Tool Tip on Increase Mortgage Payments$")
    public void verifyNewPaymentAmountToolTipOnIncreaseMortgagePayments() throws Exception {
        Logger.logStep(String.format("Verify Payment Amount Tool Tip on Lump Sum Payment"));
        increaseMortgagePayments.verifyNewPaymentAmountToolTip();
    }
}
package com.quantum.steps.ui.bankAccount.accountServices.stopPayment;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class StopPaymentSteps extends PageObject_Base {
    /**
     * Verify Stop Payment Takeover Opened
     * @throws Exception
     */
    @QAFTestStep
    @When("^Verify Stop Payment Takeover Opened$")
    public void verifyStopPaymentTakeoverOpened() throws Exception {
        Logger.logStep("Verify Stop Payment Takeover Opened");
        stopPayment.verifyTakeoverOpenedOrClosed(true);
    }

    /**
     * Stop Payment Takeover Is Not Opened
     * @throws Exception
     */
    @QAFTestStep
    @Given("^Stop Payment Takeover Is Not Opened$")
    public void verifyStopPaymentTakeoverNotOpened() throws Exception {
        Logger.logStep("Stop Payment Takeover Is Not Opened");
        stopPayment.verifyTakeoverOpenedOrClosed(false);
    }

    /**
     * User Close Stop Payment Takeover
     * @throws Exception
     */
    @QAFTestStep
    @Given("^User Close Stop Payment Takeover$")
    public void userCloseStopPaymentTakeover() throws Exception {
        Logger.logStep("User Close Stop Payment Takeover");
        stopPayment.verifyTakeoverOpenedOrClosed(false);
    }

    /**
     * User is on Stop Payment Takeover on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Given("^User is on Stop Payment Takeover on Step \"(.+)\"$")
    public void userIsOnStopPaymentTakeoverStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("User is on Stop Payment Takeover on Step %s", currentStep));
        stopPayment.verifyUserIsOnTakeoverStepX(currentStep);
    }

    /**
     * Verify Stop Payment Takeover on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Stop Payment Takeover on Step \"(.+)\"$")
    public void verifyStopPaymentTakeoverOnStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Verify Stop Payment Takeover on Step %s", currentStep));
        stopPayment.verifyTakeoverOnStepX(currentStep);
    }

    /**
     * User Click on Stop Payment Primary Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Stop Payment Takeover Primary Button$")
    public void clickOnStopPaymentTakeoverPrimaryButton() throws Exception {
        Logger.logStep(String.format("User Click on Stop Payment Primary Button"));
        stopPayment.clickOnTakeoverPrimaryButton();
    }

    /**
     * User Click on Stop Payment Takeover Exit Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Stop Payment Takeover Exit Button$")
    public void clickOnStopPaymentTakeoverExitButton() throws Exception {
        Logger.logStep(String.format("User Click on Stop Payment Exit Button"));
        stopPayment.clickOnTakeoverExitButton();
    }

    /**
     * User Click on Stop Payment Takeover Edit Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Stop Payment Takeover Edit Button$")
    public void clickOnStopPaymentTakeoverEditButton() throws Exception {
        Logger.logStep(String.format("User Click on Stop Payment Takeover Edit Button"));
        stopPayment.clickOnTakeoverEditButton();
    }

    /**
     * Verify Stop Payment Confirm Cancellation Components
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Stop Payment Confirm Cancellation Components$")
    public void verifyStopPaymentConfirmCancellationComponents() throws Exception {
        Logger.logStep(String.format("Verify Stop Payment Confirm Cancellation Components"));
        stopPayment.verifyConfirmCancellationComponents();
    }

    /**
     * User Click on Stop Payment Confirm Cancellation Stay Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Stop Payment Confirm Cancellation Stay Button$")
    public void clickOnStopPaymentTakeoverStayButton() throws Exception {
        Logger.logStep(String.format("User Click on Stop Payment Confirm Cancellation Stay Button"));
        stopPayment.clickOnTakeoverStayButton();
    }

    /**
     * User Click on Stop Payment Confirm Cancellation Leave Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Stop Payment Confirm Cancellation Leave Button$")
    public void clickOnStopPaymentTakeoverLeaveButton() throws Exception {
        Logger.logStep(String.format("User Click on Stop Payment Confirm Cancellation Leave Button"));
        stopPayment.clickOnTakeoverLeaveButton();
    }

    /**
     * Verify Stop Payment Form Initial View
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Stop Payment Form Initial View$")
    public void verifyStopPaymentFormInitialView() throws Exception {
        Logger.logStep(String.format("Verify Stop Payment Form Initial View"));
        stopPayment.verifyInitialView();
    }

    /**
     * User Initiate Stop Payment With "Single Cheque/Series Of Cheques/Pre-Authorized Debit" Option Selected
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Initiate Stop Payment With \"(.+)\" Option Selected$")
    public void initiateStopPayment(String paymentType) throws Exception {
        Logger.logStep(String.format("User Initiate Stop Payment With \"%s\" Option Selected", paymentType));
        stopPayment.initiateStopPayment(paymentType);
    }

    /**
     * Verify Stop Payment Form Components
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Stop Payment Form Components$")
    public void verifyStopPaymentFormComponents() throws Exception {
        Logger.logStep(String.format("Verify Stop Payment Form Components"));
        stopPayment.verifyFormComponents();
    }

    /**
     * User Enters Valid Data to Stop Payment Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Enters Valid Data to Stop Payment Form$")
    public void userEntersValidDataToStopPaymentForm() throws Exception {
        Logger.logStep(String.format("User Enters Valid Data to Stop Payment Form"));
        stopPayment.userEntersValidDataToForm();
    }

    /**
     * Verify Stop Payment Details Based on Data Provided by User
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Stop Payment Details Based on Data Provided by User$")
    public void verifyStopPaymentDetailsBasedOnDataProvidedByUser() throws Exception {
        Logger.logStep(String.format("Verify Stop Payment Details Based on Data Provided by User"));
        stopPayment.verifyDetailsBasedOnDataProvidedByUser();
    }

    /**
     * Verify Stop Payment Confirmation Details
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Stop Payment Confirmation Details$")
    public void verifyStopPaymentConfirmationDetails() throws Exception {
        Logger.logStep(String.format("Verify Stop Payment Confirmation Details"));
        stopPayment.verifyConfirmationDetails();
    }

    /**
     * Verify Stop Payment Required Field Validation
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Stop Payment Required Field Validation$")
    public void verifyStopPaymentRequiredFieldValidation() throws Exception {
        Logger.logStep(String.format("Verify Stop Payment Required Field Validation"));
        stopPayment.verifyRequiredFieldValidation();
    }

    /**
     * Verify Stop Payment Check Number From And To Range For Series Of Cheques
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Stop Payment Check Number From And To Range For Series Of Cheques$")
    public void verifyStopPaymentCheckNumberFromAndToRangeForSeriesOfCheques() throws Exception {
        Logger.logStep(String.format("Verify Stop Payment Check Number From And To Range For Series Of Cheques"));
        stopPayment.verifyCheckNumberFromAndToRange();
    }

    /**
     * Verify Stop Payment Format Field Validation
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Stop Payment Format Field Validation$")
    public void verifyStopPaymentFormatFieldValidation() throws Exception {
        Logger.logStep("Verify Stop Payment Field Validation");

        String[] chequeNumberVerificationData = {
                "001", "025", "999999", "00.12",
                "1", "9",
                "-1101010", "A1#ÆæÄäËëÎîŒœÖöÙùŸÿB2!@#$%^&*()<>?/{}[]`~<>?|C3", "!@#$%^&*()<>?/{}[]`~<>?|",
                "ÆæÄäËëÎîŒœÖöÙùŸÿ"};

        String[] payeeNameVerificationData = {
                "ÆæÄäËëÎîÖöÙù-ABC, xy'z Payee name. /hi",
                "A1#ÆæÄäËëÎîŒœÖöÙùŸÿB2!@#$%^&*()<>?/{}[]`~<>?|C3",
                "This is payee name 123456789",
                "!@#$%^&*()<>?/{}[]`~<>?|C3",
                "ÆæÄäËëÎîŒœÖöÙùŸÿ", "!@#$% 999 ÆæÄä 500 Street Number ËëÎîŒœÖöÙùŸÿ"};

        int[] frequencyVerificationData = {
                0, 1};

        String[] noOfPaymentsVerificationData = {
                "001", "025", "999999",
                "0", "00.12",
                "-1101010", "A1#ÆæÄäËëÎîŒœÖöÙùŸÿB2!@#$%^&*()<>?/{}[]`~<>?|C3", "!@#$%^&*()<>?/{}[]`~<>?|",
                "ÆæÄäËëÎîŒœÖöÙùŸÿ"};

        stopPayment.verifyFormatFieldValidation(
                chequeNumberVerificationData,
                payeeNameVerificationData,
                frequencyVerificationData,
                noOfPaymentsVerificationData
        );
    }

    /**
     * Verify Stop Payment Form Data Still Persists
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Stop Payment Form Data Still Persists$")
    public void verifyStopPaymentFormDataStillPersists() throws Exception {
        Logger.logStep(String.format("Verify Stop Payment Form Data Still Persists"));
        stopPayment.verifyFormDataStillPersists();
    }
}
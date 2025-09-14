package com.quantum.interfaces;

public interface StopPaymentInterface {
    /**
     * Verify Stop Payment Takeover Opened
     * @param currentStep
     * @throws Exception
     */
    void verifyTakeoverOnStepX(int currentStep) throws Exception;

    /**
     * User Is On Stop Payment Takeover StepX
     *
     * @param currentStep
     * @throws Exception
     */
    void verifyUserIsOnTakeoverStepX(int currentStep) throws Exception;

    /**
     * User Click On Stop Payment Primary Button
     *
     * @throws Exception
     */
    void clickOnTakeoverPrimaryButton() throws Exception;

    /**
     * User Click On Stop Payment Exit Button
     *
     * @throws Exception
     */
    void clickOnTakeoverExitButton() throws Exception;

    /**
     * User Click On Stop Payment Takeover Edit Button
     *
     * @throws Exception
     */
    void clickOnTakeoverEditButton() throws Exception;

    /**
     * Verify Stop Payment Confirm Cancellation Components
     *
     * @throws Exception
     */
    void verifyConfirmCancellationComponents() throws Exception;

    /**
     * User Click on Stop Payment Confirm Cancellation Stay Button
     *
     * @throws Exception
     */
    void clickOnTakeoverStayButton() throws Exception;

    /**
     * User Click On Stop Payment Confirm Cancellation Leave Button
     *
     * @throws Exception
     */
    void clickOnTakeoverLeaveButton() throws Exception;

    /**
     * Verify Stop Payment Takeover Opened or Closed
     *
     * @throws Exception
     * @param checkForOpen
     */
    void verifyTakeoverOpenedOrClosed(boolean checkForOpen) throws Exception;

    /**
     * Verify Stop Payment Form Initial View
     *
     * @throws Exception
     */
    void verifyInitialView() throws Exception;

    /**
     * Initiate Stop Payment Type "Single Cheque/Series Of Cheques/Pre-Authorized Debit" From Stop Payment Form
     * @param paymentType
     * @throws Exception
     */
    void initiateStopPayment(String paymentType) throws Exception;

    /**
     * Verify Stop Payment Form Components
     *
     * @throws Exception
     */
    void verifyFormComponents() throws Exception;

    /**
     * User Enters Valid Data to Stop Payment Form
     *
     * @throws Exception
     */
    void userEntersValidDataToForm() throws Exception;

    /**
     * Verify Stop Payment Details Based on Data Provided by User
     *
     * @throws Exception
     */
    void verifyDetailsBasedOnDataProvidedByUser() throws Exception;

    /**
     * Verify Stop Payment Confirmation Details
     *
     * @throws Exception
     */
    void verifyConfirmationDetails() throws Exception;

    /**
     * Verify Stop Payment Required Field Validation
     *
     * @throws Exception
     */
    void verifyRequiredFieldValidation() throws Exception;

    /**
     * Verify Stop Payment Check Number From And To Range For Series Of Cheques
     *
     * @throws Exception
     */
    void verifyCheckNumberFromAndToRange() throws Exception;

    /**
     * Verify Stop Payment Format Field Validation
     *
     * @throws Exception
     */
    void verifyFormatFieldValidation(
            String[] chequeNumberVerificationData,
            String[] payeeNameVerificationData,
            int[] frequencyVerificationData,
            String[] noOfPaymentsVerificationData
    ) throws Exception;

    /**
     *  Verify Stop Payment Form Data Still Persists
     *
     * @throws Exception
     */
    void verifyFormDataStillPersists() throws Exception;
}
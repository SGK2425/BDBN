package com.quantum.interfaces;

public interface DisputeChargeInterface {
    /**
     * Verify Dispute a Charge Takeover Opened
     * @param currentStep
     * @throws Exception
     */
    void verifyTakeoverOnStepX(int currentStep) throws Exception;

    /**
     * User Is On Dispute a Charge Takeover StepX
     *
     * @param currentStep
     * @throws Exception
     */
    void verifyUserIsOnTakeoverStepX(int currentStep) throws Exception;

    /**
     * User Click On Dispute a Charge Primary Button
     *
     * @throws Exception
     */
    void clickOnTakeoverPrimaryButton() throws Exception;

    /**
     * User Click On Dispute a Charge Exit Button
     *
     * @throws Exception
     */
    void clickOnTakeoverExitButton() throws Exception;

    /**
     * User Click On Dispute a Charge Takeover Edit Button
     *
     * @throws Exception
     */
    void clickOnTakeoverEditButton() throws Exception;

    /**
     * Verify Dispute a Charge Confirm Cancellation Components
     *
     * @throws Exception
     */
    void verifyConfirmCancellationComponents() throws Exception;

    /**
     * User Click on Dispute a Charge Confirm Cancellation Stay Button
     *
     * @throws Exception
     */
    void clickOnTakeoverStayButton() throws Exception;

    /**
     * User Click On Dispute a Charge Confirm Cancellation Leave Button
     *
     * @throws Exception
     */
    void clickOnTakeoverLeaveButton() throws Exception;

    /**
     * Verify Dispute a Charge Takeover Opened or Closed
     *
     * @throws Exception
     * @param checkForOpen
     */
    void verifyTakeoverOpenedOrClosed(boolean checkForOpen) throws Exception;

    /**
     * Verify Dispute a Charge Form Initial View
     *
     * @throws Exception
     */
    void verifyInitialView() throws Exception;

    /**
     * User Initiate Dispute a Charge With "Reason for a Dispute" Selected
     * @param reasonForDispute
     * @throws Exception
     */
    void initiateDisputeCharge(String reasonForDispute) throws Exception;

    /**
     * User Initiate Dispute a Charge With "Reason for a Dispute" Selected With Proof "true/false"
     * @param reasonForDispute
     * @param withProof
     * @throws Exception
     */
    void initiateDisputeCharge(String reasonForDispute, boolean withProof) throws Exception;

    /**
     * Verify Dispute a Charge Form Components
     *
     * @throws Exception
     */
    void verifyFormComponents() throws Exception;

    /**
     * User Enters Valid Data to Dispute a Charge Form
     *
     * @throws Exception
     */
    void userEntersValidDataToForm() throws Exception;

    /**
     * Verify Dispute a Charge Details Based on Data Provided by User
     *
     * @throws Exception
     */
    void verifyDetailsBasedOnDataProvidedByUser() throws Exception;

    /**
     * Verify Dispute a Charge Confirmation Details
     *
     * @throws Exception
     */
    void verifyConfirmationDetails() throws Exception;

    /**
     * Verify Dispute a Charge Common Required Field Validation
     *
     * @throws Exception
     */
    void verifyCommonRequiredFieldValidation() throws Exception;

    /**
     * Verify Dispute a Charge Required Field Validation
     *
     * @throws Exception
     */
    void verifyRequiredFieldValidation() throws Exception;

    /**
     * Verify Dispute a Charge Format Field Validation
     *
     * @throws Exception
     */
    void verifyCommonFormatFieldValidation() throws Exception;

    /**
     * Verify Format Field Validations
     * @throws Exception
     */
    void verifyFormatFieldValidation() throws Exception;

    /**
     * Verify Dispute a Charge Form Data Still Persists
     *
     * @throws Exception
     */
    void verifyFormDataStillPersists() throws Exception;

    /**
     * User Enters Transaction Date
     *
     * @throws Exception
     */
    void userEntersTransactionDate() throws Exception;

    /**
     * User Clear Dispute a Charge Form Data
     *
     * @throws Exception
     */
    void clearFormData() throws Exception;

    /**
     * Verify User is Not Able to Proceed to Next Step on Dispute a Charge Form
     *
     * @throws Exception
     */
    void verifyUserDoNotProceed() throws Exception;

    /**
     * User Click on Dispute Transaction Button on Credit Card Transaction Details Page
     *
     * @throws Exception
     */
    void clickDisputeTransactionButton() throws Exception;
}
package com.quantum.interfaces;

public interface LumpSumPaymentInterface {
    /**
     * Verify Lump Sum Payment Takeover Opened
     * @param currentStep
     * @throws Exception
     */
    void verifyTakeoverOnStepX(int currentStep) throws Exception;

    /**
     * User Is On Lump Sum Payment Takeover StepX
     *
     * @param currentStep
     * @throws Exception
     */
    void verifyUserIsOnTakeoverStepX(int currentStep) throws Exception;

    /**
     * User Click On Lump Sum Payment Primary Button
     *
     * @throws Exception
     */
    void clickOnTakeoverPrimaryButton() throws Exception;

    /**
     * User Click On Lump Sum Payment Exit Button
     *
     * @throws Exception
     */
    void clickOnTakeoverExitButton() throws Exception;

    /**
     * User Click On Lump Sum Payment Takeover Edit Button
     *
     * @throws Exception
     */
    void clickOnTakeoverEditButton() throws Exception;

    /**
     * Verify Lump Sum Payment Confirm Cancellation Components
     *
     * @throws Exception
     */
    void verifyConfirmCancellationComponents() throws Exception;

    /**
     * User Click on Lump Sum Payment Confirm Cancellation Stay Button
     *
     * @throws Exception
     */
    void clickOnTakeoverStayButton() throws Exception;

    /**
     * User Click On Lump Sum Payment Confirm Cancellation Leave Button
     *
     * @throws Exception
     */
    void clickOnTakeoverLeaveButton() throws Exception;

    /**
     * Verify Lump Sum Payment Takeover Opened or Closed
     *
     * @throws Exception
     * @param checkForOpen
     */
    void verifyTakeoverOpenedOrClosed(boolean checkForOpen) throws Exception;

    /**
     * Verify Lump Sum Payment Form Initial View
     *
     * @throws Exception
     */
    void verifyInitialView() throws Exception;

    /**
     * Initiate Lump Sum Payment
     * @throws Exception
     */
    void initiateLumpSumPayment() throws Exception;

    /**
     * Verify Lump Sum Payment Form Components
     *
     * @throws Exception
     */
    void verifyFormComponents() throws Exception;

    /**
     * User Enters Valid Data to Lump Sum Payment Form
     *
     * @throws Exception
     */
    void userEntersValidDataToForm() throws Exception;

    /**
     * Verify Lump Sum Payment Details Based on Data Provided by User
     *
     * @throws Exception
     */
    void verifyDetailsBasedOnDataProvidedByUser() throws Exception;

    /**
     * Verify Lump Sum Payment Confirmation Details
     *
     * @throws Exception
     */
    void verifyConfirmationDetails() throws Exception;

    /**
     * Verify Lump Sum Payment Required Field Validation
     *
     * @throws Exception
     */
    void verifyRequiredFieldValidation() throws Exception;

    /**
     * Verify Lump Sum Payment Format Field Validation
     *
     * @throws Exception
     */
    void verifyFormatFieldValidation() throws Exception;

    /**
     *  Verify Lump Sum Payment Form Data Still Persists
     *
     * @throws Exception
     */
    void verifyFormDataStillPersists() throws Exception;

    /**
     * Verify Prepayment Options Link Navigation Works on Lump Sum Payment
     *
     * @throws Exception
     */
    void verifyPrepaymentOptionsLinkNavigation() throws Exception;

    /**
     * Verify Payment Amount Tool Tip
     *
     * @throws Exception
     */
    void verifyPaymentAmountToolTip() throws Exception;
}
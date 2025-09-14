package com.quantum.interfaces;

public interface SkipMortgagePaymentInterface {
    /**
     * Verify Skip Mortgage Payment Takeover Opened
     * @param currentStep
     * @throws Exception
     */
    void verifyTakeoverOnStepX(int currentStep) throws Exception;

    /**
     * User Is On Skip Mortgage Payment Takeover StepX
     *
     * @param currentStep
     * @throws Exception
     */
    void verifyUserIsOnTakeoverStepX(int currentStep) throws Exception;

    /**
     * User Click On Skip Mortgage Payment Primary Button
     *
     * @throws Exception
     */
    void clickOnTakeoverPrimaryButton() throws Exception;

    /**
     * User Click On Skip Mortgage Payment Exit Button
     *
     * @throws Exception
     */
    void clickOnTakeoverExitButton() throws Exception;

    /**
     * User Click On Skip Mortgage Payment Takeover Edit Button
     *
     * @throws Exception
     */
    void clickOnTakeoverEditButton() throws Exception;

    /**
     * Verify Skip Mortgage Payment Confirm Cancellation Components
     *
     * @throws Exception
     */
    void verifyConfirmCancellationComponents() throws Exception;

    /**
     * User Click on Skip Mortgage Payment Confirm Cancellation Stay Button
     *
     * @throws Exception
     */
    void clickOnTakeoverStayButton() throws Exception;

    /**
     * User Click On Skip Mortgage Payment Confirm Cancellation Leave Button
     *
     * @throws Exception
     */
    void clickOnTakeoverLeaveButton() throws Exception;

    /**
     * Verify Skip Mortgage Payment Takeover Opened or Closed
     *
     * @throws Exception
     * @param checkForOpen
     */
    void verifyTakeoverOpenedOrClosed(boolean checkForOpen) throws Exception;

    /**
     * Verify Skip Mortgage Payment Form Initial View
     *
     * @throws Exception
     */
    void verifyInitialView() throws Exception;

    /**
     * Initiate Skip Mortgage Payment
     * @param haveCoBorrower
     * @param haveGuarantor
     * @throws Exception
     */
    void initiateSkipMortgagePayment(boolean haveCoBorrower, boolean haveGuarantor) throws Exception;

    /**
     * Verify Skip Mortgage Payment Form Components
     *
     * @throws Exception
     */
    void verifyFormComponents() throws Exception;

    /**
     * User Enters Valid Data to Skip Mortgage Payment Form
     *
     * @throws Exception
     */
    void userEntersValidDataToForm() throws Exception;

    /**
     * Verify Skip Mortgage Payment Details Based on Data Provided by User
     *
     * @throws Exception
     */
    void verifyDetailsBasedOnDataProvidedByUser() throws Exception;

    /**
     * Verify Skip Mortgage Payment Confirmation Details
     *
     * @throws Exception
     */
    void verifyConfirmationDetails() throws Exception;

    /**
     * Verify Skip Mortgage Payment Required Field Validation
     *
     * @throws Exception
     */
    void verifyRequiredFieldValidation() throws Exception;

    /**
     * Verify Skip Mortgage Payment Format Field Validation
     *
     * @throws Exception
     */
    void verifyFormatFieldValidation() throws Exception;

    /**
     * Verify Skip Mortgage Payment Form Data Still Persists
     *
     * @throws Exception
     */
    void verifyFormDataStillPersists() throws Exception;

    /**
     * Verify Learn More About Skipping Payments Link Navigation Works on Skip Mortgage Payment
     *
     * @throws Exception
     */
    void verifyLearnMoreAboutSkippingPaymentsLinkNavigation() throws Exception;

    /**
     * Verify Terms and Conditions Link Navigation Works on Skip Mortgage Payment
     *
     * @throws Exception
     */
    void verifyTermsConditionsLinkNavigation() throws Exception;

    /**
     * Verify Date of Next Payment Tool Tip on Increase Mortgage Payments
     *
     * @throws Exception
     */
    void verifyDateOfNextPaymentToolTip() throws Exception;
}
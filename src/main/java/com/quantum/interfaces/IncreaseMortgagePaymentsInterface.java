package com.quantum.interfaces;

public interface IncreaseMortgagePaymentsInterface {
    /**
     * Verify Increase Mortgage Payments Takeover Opened
     * @param currentStep
     * @throws Exception
     */
    void verifyTakeoverOnStepX(int currentStep) throws Exception;

    /**
     * User Is On Increase Mortgage Payments Takeover StepX
     *
     * @param currentStep
     * @throws Exception
     */
    void verifyUserIsOnTakeoverStepX(int currentStep) throws Exception;

    /**
     * User Click On Increase Mortgage Payments Primary Button
     *
     * @throws Exception
     */
    void clickOnTakeoverPrimaryButton() throws Exception;

    /**
     * User Click On Increase Mortgage Payments Exit Button
     *
     * @throws Exception
     */
    void clickOnTakeoverExitButton() throws Exception;

    /**
     * User Click On Increase Mortgage Payments Takeover Edit Button
     *
     * @throws Exception
     */
    void clickOnTakeoverEditButton() throws Exception;

    /**
     * Verify Increase Mortgage Payments Confirm Cancellation Components
     *
     * @throws Exception
     */
    void verifyConfirmCancellationComponents() throws Exception;

    /**
     * User Click on Increase Mortgage Payments Confirm Cancellation Stay Button
     *
     * @throws Exception
     */
    void clickOnTakeoverStayButton() throws Exception;

    /**
     * User Click On Increase Mortgage Payments Confirm Cancellation Leave Button
     *
     * @throws Exception
     */
    void clickOnTakeoverLeaveButton() throws Exception;

    /**
     * Verify Increase Mortgage Payments Takeover Opened or Closed
     *
     * @throws Exception
     * @param checkForOpen
     */
    void verifyTakeoverOpenedOrClosed(boolean checkForOpen) throws Exception;

    /**
     * Verify Increase Mortgage Payments Form Initial View
     *
     * @throws Exception
     */
    void verifyInitialView() throws Exception;

    /**
     * User Initiate Increase Mortgage Payments Option as "New Amount/Percentage Increase" With Co-Borrower Option as "True/False" and Guarantor Option as "True/False"
     * @param increasePaymentsOption
     * @param haveCoBorrower
     * @param haveGuarantor
     * @throws Exception
     */
    void initiateIncreaseMortgagePayments(String increasePaymentsOption, boolean haveCoBorrower, boolean haveGuarantor) throws Exception;

    /**
     * Verify Increase Mortgage Payments Form Components
     *
     * @throws Exception
     */
    void verifyFormComponents() throws Exception;

    /**
     * User Enters Valid Data to Increase Mortgage Payments Form
     *
     * @throws Exception
     */
    void userEntersValidDataToForm() throws Exception;

    /**
     * Verify Increase Mortgage Payments Details Based on Data Provided by User
     *
     * @throws Exception
     */
    void verifyDetailsBasedOnDataProvidedByUser() throws Exception;

    /**
     * Verify Increase Mortgage Payments Confirmation Details
     *
     * @throws Exception
     */
    void verifyConfirmationDetails() throws Exception;

    /**
     * Verify Increase Mortgage Payments Required Field Validation
     *
     * @throws Exception
     */
    void verifyRequiredFieldValidation() throws Exception;

    /**
     * Verify Increase Mortgage Payments Format Field Validation
     *
     * @throws Exception
     */
    void verifyFormatFieldValidation() throws Exception;

    /**
     * Verify Increase Mortgage Payments Form Data Still Persists
     *
     * @throws Exception
     */
    void verifyFormDataStillPersists() throws Exception;

    /**
     * Verify Prepayment Options Link Navigation Works on Increase Mortgage Payments
     *
     * @throws Exception
     */
    void verifyPrepaymentOptionsLinkNavigation() throws Exception;

    /**
     * Verify New Payment Amount Tool Tip on Increase Mortgage Payments
     *
     * @throws Exception
     */
    void verifyNewPaymentAmountToolTip() throws Exception;
}
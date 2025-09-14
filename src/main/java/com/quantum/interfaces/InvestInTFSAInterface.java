package com.quantum.interfaces;

public interface InvestInTFSAInterface {
    /**
     * Verify Invest in TFSA Takeover Opened
     * @param currentStep
     * @throws Exception
     */
    void verifyTakeoverOnStepX(int currentStep) throws Exception;

    /**
     * User Is On Invest in TFSA Takeover StepX
     *
     * @param currentStep
     * @throws Exception
     */
    void verifyUserIsOnTakeoverStepX(int currentStep) throws Exception;

    /**
     * User Click On Invest in TFSA Primary Button
     *
     * @throws Exception
     */
    void clickOnTakeoverPrimaryButton(int currentStep) throws Exception;

    /**
     * User Click On Invest in TFSA Exit Button
     *
     * @throws Exception
     */
    void clickOnTakeoverExitButton(int currentStep) throws Exception;

    /**
     * User Click On Invest in TFSA Takeover Edit Button
     *
     * @throws Exception
     */
    void clickOnTakeoverEditButton() throws Exception;

    /**
     * Verify Invest in TFSA Confirm Cancellation Components
     *
     * @throws Exception
     */
    void verifyConfirmCancellationComponents(int currentStep) throws Exception;

    /**
     * User Click on Invest in TFSA Confirm Cancellation Stay Button
     *
     * @throws Exception
     */
    void clickOnTakeoverStayButton(int currentStep) throws Exception;

    /**
     * User Click On Invest in TFSA Confirm Cancellation Leave Button
     *
     * @throws Exception
     */
    void clickOnTakeoverLeaveButton(int currentStep) throws Exception;

    /**
     * Verify Invest in TFSA Takeover Opened or Closed
     *
     * @throws Exception
     * @param checkForOpen
     */
    void verifyTakeoverOpenedOrClosed(boolean checkForOpen) throws Exception;

    /**
     * Verify Invest in TFSA Form Initial View
     *
     * @throws Exception
     */
    void verifyInitialView() throws Exception;

    /**
     * Initiate Invest in TFSA
     * @param hasAnExistingTFSA
     * @throws Exception
     */
    void initiateInvestInTFSA(boolean hasAnExistingTFSA) throws Exception;

    /**
     * Verify Invest in TFSA Form Components
     *
     * @throws Exception
     */
    void verifyFormComponents() throws Exception;

    /**
     * User Enters Valid Data to Invest in TFSA Form
     *
     * @throws Exception
     */
    void userEntersValidDataToForm() throws Exception;

    /**
     * Verify Invest in TFSA Details Based on Data Provided by User
     *
     * @throws Exception
     */
    void verifyDetailsBasedOnDataProvidedByUser() throws Exception;

    /**
     * Verify Invest in TFSA Confirmation Details
     *
     * @throws Exception
     */
    void verifyConfirmationDetails() throws Exception;

    /**
     * Verify Invest in TFSA Required Field Validation on Initial View
     *
     * @throws Exception
     */
    void verifyRequiredFieldValidationOnInitialView() throws Exception;

    /**
     * Verify Invest in TFSA Required Field Validation
     *
     * @throws Exception
     */
    void verifyRequiredFieldValidation() throws Exception;

    /**
     * Verify Invest in TFSA Format Field Validation
     *
     * @throws Exception
     */
    void verifyFormatFieldValidation() throws Exception;

    /**
     *  Verify Invest in TFSA Form Data Still Persists
     *
     * @throws Exception
     */
    void verifyFormDataStillPersists() throws Exception;

    /**
     * Verify Prepayment Options Link Navigation Works on Invest in TFSA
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

    /**
     * User Confirms that He/She Will be the Only One Using this Account as "true/false"
     *
     * @throws Exception
     */
    void userConfirmsWhoWillUseTheAccount(boolean onlyOneUsingAccount) throws Exception;

    /**
     * User Enters Invalid SIN to Invest in TFSA Form
     *
     * @throws Exception
     */
    void userEntersInvalidSin() throws Exception;

    /**
     * Verify Invest in TFSA Invalid SIN Format Field Validation
     *
     * @throws Exception
     */
    void verifyInvestInTFSAInvalidSin() throws Exception;

    /**
     * Verify the Content on Invest in TFSA Takeover Initial Step
     *
     * @throws Exception
     */
    void verifyContentOnInitialStep() throws Exception;

    /**
     * Verify the Navigation Links on Invest in TFSA Takeover Initial Step
     *
     * @throws Exception
     */
    void verifyNavigationLinks() throws Exception;

    /**
     * Verify Update Contact Details Navigation from Invest in TFSA Takeover
     *
     * @throws Exception
     */
    void verifyUpdateContactDetailsNavigation() throws Exception;

    /**
     * Verify Problem With Your Address Screen
     *
     * @throws Exception
     */
    void verifyProblemWithYourAddressScreen() throws Exception;
}
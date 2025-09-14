package com.quantum.interfaces;

public interface PurchaseAnRRSPInterface {
    /**
     * Verify Purchase An RRSP Takeover Opened
     * @param currentStep
     * @throws Exception
     */
    void verifyTakeoverOnStepX(int currentStep) throws Exception;

    /**
     * User Is On Purchase An RRSP Takeover StepX
     *
     * @param currentStep
     * @throws Exception
     */
    void verifyUserIsOnTakeoverStepX(int currentStep) throws Exception;

    /**
     * User Click On Purchase An RRSP Primary Button
     *
     * @throws Exception
     */
    void clickOnTakeoverPrimaryButton(int currentStep) throws Exception;

    /**
     * User Click On Purchase An RRSP Exit Button
     *
     * @throws Exception
     */
    void clickOnTakeoverExitButton(int currentStep) throws Exception;

    /**
     * User Click On Purchase An RRSP Takeover Edit Button
     *
     * @throws Exception
     */
    void clickOnTakeoverEditButton() throws Exception;

    /**
     * Verify Purchase An RRSP Confirm Cancellation Components
     *
     * @throws Exception
     */
    void verifyConfirmCancellationComponents(int currentStep) throws Exception;

    /**
     * User Click on Purchase An RRSP Confirm Cancellation Stay Button
     *
     * @throws Exception
     */
    void clickOnTakeoverStayButton(int currentStep) throws Exception;

    /**
     * User Click On Purchase An RRSP Confirm Cancellation Leave Button
     *
     * @throws Exception
     */
    void clickOnTakeoverLeaveButton(int currentStep) throws Exception;

    /**
     * Verify Purchase An RRSP Takeover Opened or Closed
     *
     * @throws Exception
     * @param checkForOpen
     */
    void verifyTakeoverOpenedOrClosed(boolean checkForOpen) throws Exception;

    /**
     * Verify Purchase an RRSP Contact Details on Step X
     * @param currentStep
     * @throws Exception
     */
    void verifyContactDetailsOnStep(int currentStep) throws Exception;

    /**
     * Verify Purchase an RRSP Percentage Details on Step X
     * @param currentStep
     * @throws Exception
     */
    void verifyPercentageDetailsOnStep(int currentStep) throws Exception;

    /**
     * Verify Purchase An RRSP Form Initial View
     *
     * @throws Exception
     */
    void verifyInitialView() throws Exception;

    /**
     * Initiate Purchase An RRSP
     * @param investmentOption
     * @param hasAnExistingRRSP
     * @throws Exception
     */
    void initiate(String investmentOption, boolean hasAnExistingRRSP) throws Exception;

    /**
     * Verify Purchase An RRSP Form Components
     *
     * @throws Exception
     */
    void verifyFormComponents() throws Exception;

    /**
     * User Enters Valid Data to Purchase An RRSP Form
     *
     * @throws Exception
     */
    void userEntersValidDataToForm() throws Exception;

    /**
     * Verify Purchase An RRSP Details Based on Data Provided by User
     *
     * @throws Exception
     */
    void verifyDetailsBasedOnDataProvidedByUser() throws Exception;

    /**
     * Verify Purchase An RRSP Confirmation Details
     *
     * @throws Exception
     */
    void verifyConfirmationDetails() throws Exception;

    /**
     * Verify Purchase An RRSP Required Field Validation on Initial View
     *
     * @throws Exception
     */
    void verifyRequiredFieldValidationOnInitialView() throws Exception;

    /**
     * Verify Purchase An RRSP Required Field Validation
     *
     * @throws Exception
     */
    void verifyRequiredFieldValidation() throws Exception;

    /**
     * Verify Purchase an RRSP Job Related Field Validation
     *
     * @throws Exception
     */
    void verifyJobRelatedFieldValidation() throws Exception;

    /**
     * Verify Purchase An RRSP Format Field Validation
     *
     * @throws Exception
     */
    void verifyFormatFieldValidation() throws Exception;

    /**
     * Verify Purchase an RRSP Amount Format Field Validation
     *
     * @throws Exception
     */
    void verifyAmountFormatFieldValidation() throws Exception;

    /**
     * Verify Important Information For Purchase an RRSP
     *
     * @throws Exception
     */
    void verifyImportantInformation() throws Exception;

    /**
     * Verify Important Information Links For Purchase an RRSP
     *
     * @throws Exception
     */
    void verifyImportantInformationLinks() throws Exception;

    /**
     *  Verify Purchase An RRSP Form Data Still Persists
     *
     * @throws Exception
     */
    void verifyFormDataStillPersists() throws Exception;

    /**
     * User Confirms that He/She Will be the Only One Using this Account as "true/false"
     *
     * @throws Exception
     */
    void userConfirmsWhoWillUseTheAccount(boolean onlyOneUsingAccount) throws Exception;

    /**
     * User Enters Invalid SIN to Purchase An RRSP Form
     *
     * @throws Exception
     */
    void userEntersInvalidSin() throws Exception;

    /**
     * Verify Purchase An RRSP Invalid SIN Format Field Validation
     *
     * @throws Exception
     */
    void verifyInvalidSin() throws Exception;

    /**
     * Verify the Content on Purchase An RRSP Takeover Initial Step
     *
     * @throws Exception
     */
    void verifyContentOnInitialStep() throws Exception;

    /**
     * Verify the Navigation Links on Purchase An RRSP Takeover Initial Step
     *
     * @throws Exception
     */
    void verifyNavigationLinks() throws Exception;

    /**
     * Verify Update Contact Details Navigation from Purchase An RRSP Takeover
     *
     * @throws Exception
     */
    void verifyUpdateContactDetailsNavigation() throws Exception;

    /**
     * Verify Purchase an RRSP Form Tooltips
     *
     * @throws Exception
     */
    void verifyFormTooltips() throws Exception;

    /**
     * Verify Problem With Your Address Screen
     *
     * @throws Exception
     */
    void verifyProblemWithYourAddressScreen() throws Exception;
}
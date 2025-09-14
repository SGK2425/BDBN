package com.quantum.interfaces;

public interface PurchaseGICInterface {
    /**
     * Verify Purchase GIC Takeover Opened
     * @param currentStep
     * @throws Exception
     */
    void verifyTakeoverOnStepX(int currentStep) throws Exception;

    /**
     * User Is On Purchase GIC Takeover StepX
     *
     * @param currentStep
     * @throws Exception
     */
    void verifyUserIsOnTakeoverStepX(int currentStep) throws Exception;

    /**
     * User Click On Purchase GIC Primary Button
     *
     * @throws Exception
     */
    void clickOnTakeoverPrimaryButton(int currentStep) throws Exception;

    /**
     * User Click On Purchase GIC Exit Button
     *
     * @throws Exception
     */
    void clickOnTakeoverExitButton(int currentStep) throws Exception;

    /**
     * User Click On Purchase GIC Takeover Edit Button
     *
     * @throws Exception
     */
    void clickOnTakeoverEditButton() throws Exception;

    /**
     * Verify Purchase GIC Confirm Cancellation Components
     *
     * @throws Exception
     */
    void verifyConfirmCancellationComponents(int currentStep) throws Exception;

    /**
     * User Click on Purchase GIC Confirm Cancellation Stay Button
     *
     * @throws Exception
     */
    void clickOnTakeoverStayButton(int currentStep) throws Exception;

    /**
     * User Click On Purchase GIC Confirm Cancellation Leave Button
     *
     * @throws Exception
     */
    void clickOnTakeoverLeaveButton(int currentStep) throws Exception;

    /**
     * Verify Purchase GIC Takeover Opened or Closed
     *
     * @throws Exception
     * @param checkForOpen
     */
    void verifyTakeoverOpenedOrClosed(boolean checkForOpen) throws Exception;

    /**
     * Verify Purchase GIC Contact Details on Step X
     * @param currentStep
     * @throws Exception
     */
    void verifyContactDetailsOnStep(int currentStep) throws Exception;

    /**
     * Verify Purchase GIC Percentage Details on Step X
     * @param currentStep
     * @throws Exception
     */
    void verifyPercentageDetailsOnStep(int currentStep) throws Exception;

    /**
     * Verify Purchase GIC Form Initial View
     *
     * @throws Exception
     */
    void verifyInitialView() throws Exception;

    /**
     * Initiate Purchase GIC
     * @param investmentOption
     * @param hasAnExistingGIC
     * @throws Exception
     */
    void initiate(String investmentOption, boolean hasAnExistingGIC) throws Exception;

    /**
     * Verify Purchase GIC Form Components
     *
     * @throws Exception
     */
    void verifyFormComponents() throws Exception;

    /**
     * User Enters Valid Data to Purchase GIC Form
     *
     * @throws Exception
     */
    void userEntersValidDataToForm() throws Exception;

    /**
     * Verify Purchase GIC Details Based on Data Provided by User
     *
     * @throws Exception
     */
    void verifyDetailsBasedOnDataProvidedByUser() throws Exception;

    /**
     * Verify Purchase GIC Confirmation Details
     *
     * @throws Exception
     */
    void verifyConfirmationDetails() throws Exception;

    /**
     * Verify Purchase GIC Required Field Validation on Initial View
     *
     * @throws Exception
     */
    void verifyRequiredFieldValidationOnInitialView() throws Exception;

    /**
     * Verify Purchase GIC Required Field Validation
     *
     * @throws Exception
     */
    void verifyRequiredFieldValidation() throws Exception;

    /**
     * Verify Purchase GIC Job Related Field Validation
     *
     * @throws Exception
     */
    void verifyJobRelatedFieldValidation() throws Exception;

    /**
     * Verify Purchase GIC Format Field Validation
     *
     * @throws Exception
     */
    void verifyFormatFieldValidation() throws Exception;

    /**
     * Verify Purchase GIC Amount Format Field Validation
     *
     * @throws Exception
     */
    void verifyAmountFormatFieldValidation() throws Exception;

    /**
     * Verify Important Information For Purchase GIC
     *
     * @throws Exception
     */
    void verifyImportantInformation() throws Exception;

    /**
     * Verify Important Information Links For Purchase GIC
     *
     * @throws Exception
     */
    void verifyImportantInformationLinks() throws Exception;

    /**
     *  Verify Purchase GIC Form Data Still Persists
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
     * User Enters Invalid SIN to Purchase GIC Form
     *
     * @throws Exception
     */
    void userEntersInvalidSin() throws Exception;

    /**
     * Verify Purchase GIC Invalid SIN Format Field Validation
     *
     * @throws Exception
     */
    void verifyInvalidSin() throws Exception;

    /**
     * Verify the Content on Purchase GIC Takeover Initial Step
     *
     * @throws Exception
     */
    void verifyContentOnInitialStep() throws Exception;

    /**
     * Verify the Navigation Links on Purchase GIC Takeover Initial Step
     *
     * @throws Exception
     */
    void verifyNavigationLinks() throws Exception;

    /**
     * Verify Update Contact Details Navigation from Purchase GIC Takeover
     *
     * @throws Exception
     */
    void verifyUpdateContactDetailsNavigation() throws Exception;

    /**
     * Verify Purchase GIC Form Tooltips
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
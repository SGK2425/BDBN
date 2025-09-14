package com.quantum.interfaces;

public interface OccupationInterface {

    void userClickOnOccupationEditLink() throws Exception;

    /**
     * verify User Is On Profile Page
     *
     * @throws Exception
     */
    void verifyUserIsOnProfilePage() throws Exception;

    /**
     * wait for edit your information screen step 1 to load
     *
     * @throws Exception
     */
    void waitForEditYourInformationScreenToLoad() throws Exception;


    /**
     * Verify Edit Your Information Occupation Takeover Opened or Closed
     *
     * @param checkForOpen
     * @throws Exception
     */
    void verifyTakeoverOpenedOrClosed(boolean checkForOpen) throws Exception;


    /**
     * Verify Edit Your Information Occupation Takeover Opened
     *
     * @param currentStep
     * @throws Exception
     */
    void verifyTakeoverOnStepX(int currentStep) throws Exception;

    /**
     * User Is On Edit Your Information Occupation Takeover StepX
     *
     * @param currentStep
     * @throws Exception
     */
    void verifyUserIsOnTakeoverStepX(int currentStep) throws Exception;

    /**
     * User Click On Edit Your Information Occupation Exit Button
     *
     * @throws Exception
     */
    void clickOnTakeoverExitButton() throws Exception;

    /**
     * User Click On Edit Your Information Occupation Takeover Edit Button
     *
     * @throws Exception
     */
    void clickOnTakeoverEditButton() throws Exception;

    /**
     * User Click on Edit Your Information Occupation Confirm Cancellation Stay Button
     *
     * @throws Exception
     */
    void clickOnTakeoverStayButton() throws Exception;

    /**
     * User Click On Edit Your Information Occupation Confirm Cancellation Leave Button
     *
     * @throws Exception
     */
    void clickOnTakeoverLeaveButton() throws Exception;

    /**
     * Verify Edit Your Information Occupation Form Components
     *
     * @throws Exception
     * @param currentStep
     */
    void verifyFormComponents(int currentStep) throws Exception;

    /**
     * Verify Edit Your Information Occupation Form Components
     *
     * @throws Exception
     */
    void verifyInitialView() throws Exception;

    /**
     * User Enters Valid Data to Edit Your Information Occupation Form
     *
     * @throws Exception
     */
    void userEntersValidDataToForm() throws Exception;

    /**
     * Verify Edit Your Information Occupation Details Based on Data Provided by User
     *
     * @throws Exception
     */
    void verifyDetailsBasedOnDataProvidedByUser() throws Exception;

    /**
     * Verify Edit Your Information Occupation Confirmation Details
     *
     * @throws Exception
     */
    void verifyConfirmationDetails() throws Exception;

    /**
     * Verify Edit Your Information Occupation Required Field Validation
     *
     * @throws Exception
     */
    void verifyRequiredFieldValidation() throws Exception;

    /**
     * User Click On Edit Your Information Occupation Primary Button
     *
     * @throws Exception
     */
    void clickOnTakeoverPrimaryButton() throws Exception;

    /**
     * Verify Edit Your Information Occupation Confirm Cancellation Components
     *
     * @throws Exception
     */
    void verifyConfirmCancellationComponents() throws Exception;

    /**
     * Verify Edit Your Information EmploymentStatus InLineError validation
     *
     * @throws Exception
     */
    void verifyEmploymentStatusInLineError()throws Exception;


    /**
     * Verify Edit Your Information OccupationDetail InLineError validation
     *
     * @throws Exception
     */
    void verifyOccupationDetailMandatoryErrorLineError()throws Exception;

    /**
     *Verify OccupationDetail InLine Error not repeat the value selected from occupation drpdown
     *
     * @throws Exception
     */
    void verifyOccupationDetailRepeatValueSelectedInLineError()throws Exception;


    /**
     * Verify OccupationDetail InLine Error not repeat single Character
     *
     * @throws Exception
     */
    void verifyOccupationDetailNotRepeatASingleCharacterInLineError()throws Exception;


    /**
     * Verify OccupationDetail InLine Error Only Include Letters
     *
     * @throws Exception
     */
    void verifyOccupationDetailOnlyIncludeLettersInLineError()throws Exception;

    /**
     * Verify OccupationDetail InLine Error MinimumLength
     *
     * @throws Exception
     */
    void verifyOccupationDetailMinimumLengthInLineError()throws Exception;


    /**
     * Verify Edit Your Information selectEmploymentStatus
     *
     * @throws Exception
     */
    void selectEmploymentStatus(String employmentStatus) throws Exception;

    /**
     * Verify Edit Your Information selectOccupation
     *
     * @throws Exception
     */
    void selectOccupation(String occupation) throws Exception;

    /**
     * Verify Edit Your Information selectPosition
     *
     * @throws Exception
     */
    void selectPosition(String position) throws Exception;

    /**
     * Enter Occupation Details input value
     *
     * @throws Exception
     */
    void enterOccupationDetailsInput(String position) throws Exception;

    /**
     * Call GetProfileInfo API and Store Response in thread local.
     *
     * @throws Exception
     */
    void getProfileInfoResponseAndStoreData() throws Exception;

    /**
     * Verify Occupation DropDowns and postion list in detailed.
     *
     * @throws Exception
     */
    void verifyEachDropDownExistence() throws Exception;

}

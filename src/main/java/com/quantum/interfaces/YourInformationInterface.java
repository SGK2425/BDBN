package com.quantum.interfaces;

public interface YourInformationInterface {

    /**
     * Verify Your Info Takeover Opened
     * @param currentStep
     * @throws Exception
     */
    void verifyTakeoverOnStepX(int currentStep) throws Exception;

    /**
     * User Is On Your Info Takeover StepX
     *
     * @param currentStep
     * @throws Exception
     */
    void verifyUserIsOnTakeoverStepX(int currentStep) throws Exception;

    /**
     * User Click On Your Info Primary Button
     *
     * @throws Exception
     */
    void clickOnTakeoverPrimaryButton(int currentStep) throws Exception;

    /**
     * User Click On Your Info Exit Button
     *
     * @throws Exception
     */
    void clickOnTakeoverExitButton(int currentStep) throws Exception;


    /**
     * Verify Your Info Confirm Cancellation Components
     *
     * @throws Exception
     */
    void verifyConfirmCancellationComponents(int currentStep) throws Exception;

    /**
     * User Click on Your Info Confirm Cancellation Stay Button
     *
     * @throws Exception
     */
    void clickOnTakeoverStayButton(int currentStep) throws Exception;

    /**
     * User Click On Your Info Confirm Cancellation Leave Button
     *
     * @throws Exception
     */
    void clickOnTakeoverLeaveButton(int currentStep) throws Exception;

    /**
     * Verify Your Info Takeover Opened or Closed
     *
     * @throws Exception
     * @param checkForOpen
     */
    void verifyTakeoverOpenedOrClosed(boolean checkForOpen) throws Exception;

    /**
     * Verify Your Info Confirmation Details
     *
     * @throws Exception
     */
    void verifyConfirmationDetails() throws Exception;

    /**
     * Verify Link Navigation Works on Your Info
     *
     * @throws Exception
     */
    void verifyNavigationLinks() throws Exception;

    /**
     * Verify All the Labels and Copy text
     *
     * @throws Exception
     */
    void verifyAllLabelsAndContent(int currentStep) throws Exception;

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
     * Verify Occupation DropDowns and position list in detailed.
     *
     * @throws Exception
     */
    void verifyEachDropDownExistence() throws Exception;

    /**
     * Verify Email subscription description and link navigation.
     *
     * @throws Exception
     */
    void verifyEmailSubscriptionAndLinkNavigation() throws Exception;

    /**
     * user enters valid data to my profile take over form.
     *
     * @throws Exception
     */
    void userEntersValidDataToMyProfileTakeOverForm(int currentStep) throws Exception;

    /**
     * Verify Occupation DropDowns and position list in detailed.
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
     *Verify OccupationDetail InLine Error not repeat the value selected from occupation dropdown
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
     * Call GetProfileInfo API and Store Response in thread local.
     *
     * @throws Exception
     */
    void getProfileInfoResponseAndStoreData() throws Exception;

    /**
     * Verify missing info banners on profile landing page.
     *
     * @throws Exception
     */
    void verifyProfileBanners() throws Exception;

    /**
     * Verify Auth User Banner on Your Info TakeOver StepX.
     *
     * @throws Exception
     */
    void verifyAuthUserYourInfoTakeoverOnStepX(int currentStep) throws Exception;

    /**
     * Verify Suggestive Address Banner on Your Info TakeOver StepX when City is wrong.
     *
     * @throws Exception
     */
    void verifySuggestiveCityToMyProfileTakeOverForm (int currentStep) throws Exception;

    /**
     * Verify Suggestive Address Banner on Your Info TakeOver StepX when Postal Code is wrong.
     *
     * @throws Exception
     */
    void verifySuggestivePostalCodeToMyProfileTakeOverForm (int currentStep) throws Exception;

    /**
     * Verify when Canada post failed validate on Your Info TakeOver StepX.
     *
     * @throws Exception
     */
    void verifyCanadaPostFailedToVerifyAddress  (int currentStep) throws Exception;

    /**
     * Verify international phone number handling on Your Info TakeOver StepX.
     *
     * @throws Exception
     */
    void verifyInternationalPhoneNumberHandling  (int currentStep) throws Exception;

    /**
     * Verify Non Matching Statement Verification page Your Info TakeOver.
     *
     * @throws Exception
     */
    void verifyNonMatchingStatementPage () throws Exception;

    /**
     * Verify Edit Your Information Position InLineError validation
     *
     * @throws Exception
     */
    void verifyPositionInLineError()throws Exception;

    /**
     * Verify Edit Your Information Occupation InLineError validation
     * @throws Exception
     */
    void verifyOccupationInLineError()throws Exception;

    /**
     * Clear Input field on Edit Your Information page
     * @throws Exception
     */
    void clearInputFieldOnYourInformation(String fieldName) throws Exception;

    /**
     * Clear Drop down field on Edit Your Information page
     * @throws Exception
     */
    void clearDropDownFieldOnYourInformation(String fieldName) throws Exception;

    /**
     * Enter Valid value in Input field on Edit Your Information page
     * @throws Exception
     */
    void enterValidInputFieldOnYourInformation(String fieldName) throws Exception;

    /**
     * Select valid value in drop down field on Edit Your Information page
     * @throws Exception
     */
    void selectValidValueDropDownFieldOnYourInformation(String fieldName) throws Exception;

    /**
     * Enter Invalid value in Input field on Edit Your Information page
     * @throws Exception
     */
    void enterInValidInputFieldOnYourInformation(String fieldName) throws Exception;

    /**
     * Verify Edit Your Information InLineError validation -  Mandatory
     * @throws Exception
     */
    void verifyMandatoryAddressFieldsInLineError() throws Exception;

    /**
     * Verify Edit Your Information InLineError validation - Invalid Input
     * @throws Exception
     */
    void verifyInvalidAddressFieldsInLineError() throws Exception;

    /**
     * Verify Edit Your Information Street Name InLineError validation
     * @throws Exception
     */
    void verifyMandatoryStreetNameFieldsInLineError() throws Exception;

    /**
     * Verify RSA Challenge prompt while editing your info
     * @throws Exception
     */
    void verifyEditYourInformationRSAChallenge() throws Exception;

    /**
     * Verify RSA Challenge prompt at stepX
     * @throws Exception
     */
    void verifyRSAChallengeFlowOnEditYourInfoTakeOverForm(int currentStep) throws Exception;

    /**
     * Verify RSA Challenge Deny
     * @throws Exception
     */
    void verifyRSADenyOnEditYourInfoTakeOverForm() throws Exception;

    /**
     * click on Hyper link
     * @throws Exception
     */
    void clickOnWriteToUsLink() throws Exception;

    /**
     * Verify the OSFI Content on Edit your Info Step 1
     * @throws Exception
     */
    void verifyOSFIContentOnStep1() throws Exception;

    /**
     * Verify OSFI Content on Edit your Info Step 2 and 3
     * @throws Exception
     */
    void verifyOSFIContentOnStep2And3(int currentStep) throws Exception;
    /**
     * Clear Input fields on Physical Address Accordion
     * @throws Exception
     */
     void clearInputFieldsOnPhysicalAddressAccordion(String fieldName) throws Exception;

    /**
     * Clear DropDown fields on Physical Address Accordion
     * @throws Exception
     */
    void clearDropDownFieldsOnPhysicalAddressAccordion(String fieldName) throws Exception;

    /**
     * Verify Mandatory Inline Errors in Physical Address Accordion
     * @throws Exception
     */
    void verifyInLineErrorsInPhysicalAddressAccordion() throws Exception;

    /**
     * Enter valid input into Physical Address Accordion
     * @throws Exception
     */
    void enterValidInputToPhysicalAddressAccordion(String fieldName) throws Exception;

    /**
     * Enter valid Primary Address details in Edit Page Step 1
     * @throws Exception
     */
    void enterValidPrimaryAddressDetails() throws Exception;

    /**
     * Enter the invalid input on Physical Address Accordion
     * @throws Exception
     */
    void enterInvalidInputToPhysicalAddressAccordion(String fieldName) throws Exception;

    /**
     * Verify Invalid Inline errors on Physical Address Accordion
     * @throws Exception
     */
    void verifyInvalidInLineErrorPhysicalAddressAccordion() throws Exception;

    /**
     * Select a valid value in Dropdown fields of Physical Address accordion
     * @throws Exception
     */
    void selectValidValueDropDownFieldOnPhysicalAddressAccordion(String fieldName)throws Exception;

    /**
     * Clear input and dropdown fields in Rural Address accordion
     * @throws Exception
     */
    void clearInputAndDropdownFieldsOnRuralAddressAccordion() throws Exception;

    /**
     * Clear input and dropdown fields in Extra Info accordion
     * @throws Exception
     */
    void clearInputAndDropdownFieldsOnExtraInfoAccordion() throws Exception;
    /**
     * Verify the Top Notification Banner on Edit Your Info Page
     * @throws Exception
     */
    void verifyGenericTopNotificationError() throws Exception;
    /**
     * Verify the Top Notification Banner error when Repeated occupation on Edit Your Info Page
     * @throws Exception
     */
    void verifyTopNotificationErrorRepeatedOccupation()throws Exception;
    /**
     * Verify the Top Notification Banner error when Prohibited occupation is entered on Occupation Details field
     * on Edit Your Info page
     */
    void verifyTopNotificationErrorProhibitedOccupation()throws Exception;
    /**
     *Verify the inline error when Prohibited occupation is entered on Occupation Details field
     * on Edit Your Info page
     */
    void verifyOccupationDetailProhibitedValueEnteredInLineError() throws Exception;
    /**
     * Verify the Top Notification Banner error when single repeated value Eg:OccupationTTTTT is entered on Occupation Details field
     * on Edit Your Info page
     */
    void verifyTopNotificationErrorSingleRepeatedOccupation()throws Exception;
    /**
     *Verify the inline error when single repeated value Eg:OccupationTTTTT is entered on Occupation Details field
     * on Edit Your Info page
     */
    void verifyOccupationDetailSingleRepeatedValueEnteredInLineError() throws Exception;
    /**
     * Click on No,Leave It button on Non-matching statements screen
     */
    void clickOnNoLeaveItButtonNonMatchingStatements() throws Exception;
}

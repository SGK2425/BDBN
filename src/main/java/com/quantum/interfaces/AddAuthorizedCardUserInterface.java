package com.quantum.interfaces;

public interface AddAuthorizedCardUserInterface {

    /**
     * click on desired account
     *
     * @throws Exception
     */
    void clickOnCreditCardAccount() throws Exception;

    /**
     * click on Authorized Card User and verify clicked card
     *
     * @throws Exception
     */
    void clickAndVerifyAddAuthorizedUser() throws Exception;

    /**
     * Verify initial View on Add Authorized Card user
     *
     * @throws Exception
     */
    void verifyAddAuthorizedUser() throws Exception;

    /**
     * verify user is in AddAuthorized User page
     *
     * @throws Exception
     */
    void verifyUserIsInAddAuthorizedUserPage() throws Exception;

    /**
     * click on Continue Button on Authorized user page
     *
     * @throws Exception
     */
    void clickContinueButtonAddAuthorizedUserPage() throws Exception;

    /**
     * validate UI errors for AddAuthorized Users
     *
     * @throws Exception
     */
    void validateInlineErrorsForUIFieldsAddAuthorizedUser() throws Exception;

    /**
     * Enter Personal Data and validate UI fields Error
     *
     * @throws Exception
     */
    void enterAndValidateUserPersonalDataUIFields() throws Exception;

    /**
     * Enter Address info and validate UI fields Error
     *
     * @throws Exception
     */
    void enterAndValidateUserAddressInfoUIFields() throws Exception;

    /**
     * Enter User Occupation Details and validate UI fields Error
     *
     * @throws Exception
     */
    void enterAndValidateUserOccupationDetailsUIFields() throws Exception;

    /**
     * Click And Validate Terms And Conditions Page
     *
     * @throws Exception
     */
    void clickAndValidateTermsAndConditionsPage() throws Exception;

    /**
     * validate diff address is wiped out after same address is clicked
     *
     * @throws Exception
     */
    void clickAndValidateWipedOutDifferentAddressUIFields() throws Exception;

    /**
     * click on Continue button
     *
     * @throws Exception
     */
    void clickAddAuthorizeUserContinueButtonUI() throws Exception;

    /**
     * click on Cancel button
     *
     * @throws Exception
     */
    void clickAddAuthorizeUserCancelButtonUI() throws Exception;

    /**
     * validate AddAuthorizeUser RequestPage
     *
     * @throws Exception
     * @params sameUserAddress - boolean - if added user has same user address
     */
    void validateAddAuthorizeUserRequestPageUI(boolean sameUserAddress) throws Exception;

    /**
     * validate AddAuthorizeUser Initial Page values entered
     *
     * @throws Exception
     */
    void validateInitialPageValuesUI() throws Exception;

    /**
     * click on Edit button AddAuthorizeUser Request Page
     *
     * @throws Exception
     */
    void clickOnEditButtonAddAuthorizedUserRequestPage() throws Exception;

    /**
     * validate JobTitle For Eligible Categories in  InitialPageUI
     *
     * @throws Exception
     */
    void validateJobTitleForEligibleCategoriesInitialPageUI() throws Exception;

    /**
     * click on Confirm button AddAuthorizeUser Request Page
     *
     * @throws Exception
     */
    void clickOnConfirmButtonRequestPageUI() throws Exception;

    /**
     * validate AddAuthorizeUser Confirmation Page
     *
     * @throws Exception
     * @params - sameAddress - boolean
     */
    void validateAddAuthorizedUserConfirmationPageUI(boolean sameAddress) throws Exception;

    /**
     * click on GotIt button AddAuthorizeUser Confirmation Page
     *
     * @throws Exception
     */
    void clickOnAuthorizedUserGotItBtnConfirmationPageUI() throws Exception;

    /**
     * user Verify And Click On Add Authorized User Link
     *
     * @throws Exception
     */
    void userVerifyAndClickOnAddAuthorizedUserLinkUI() throws Exception;

    /**
     * click On AuthorizedUser Cancel Btn InitialPage UI
     *
     * @throws Exception
     */
    void clickOnAuthorizedUserCancelBtnInitialPageUI() throws Exception;

    /**
     * validate Banner And Click Stay Button Initial Page AddAuthorized user
     *
     * @throws Exception
     */
    void validateBannerAndClickStayButtonInitialPageUI() throws Exception;

    /**
     * click On AuthorizedUser Leave  Btn InitialPage UI banner
     *
     * @throws Exception
     */
    void userClickOnLeaveButtonInitialPageUI() throws Exception;

    /**
     * click On AuthorizedUser Different Address radio button
     *
     * @throws Exception
     */
    void clickOnRadioButtonDifferentAddressUI() throws Exception;

    /**
     * load data for Auth User from API
     *
     * @throws Exception
     */
    void loadDataAuthorizedUser() throws Exception;
}

package com.quantum.interfaces;

public interface PrimaryAddressInterface {

    /**
     * user click on Primary Address Link
     *
     * @throws Exception
     */
    void clickOnPrimaryAddressLink() throws Exception;

    /**
     * validate header on Edit Primary Address initial page
     *
     * @throws Exception
     */
    void validateInitialPageEditPrimaryAddressHeaderUI() throws Exception;

    /**
     * validate footer on Edit Primary Address initial page
     *
     * @throws Exception
     */
    void validateInitialPageEditPrimaryAddressFooterUI() throws Exception;

    /**
     * validate body on Edit Primary Address initial page
     *
     * @throws Exception
     */
    void validateInitialPageEditPrimaryAddressBodyUI() throws Exception;

    /**
     * user click on Cancel Button Edit Primary Address Page
     *
     * @throws Exception
     */
    void clickOnCancelButtonEditPrimaryAddressPageUI() throws Exception;

    /**
     * validate Banner and click stay button
     *
     * @throws Exception
     */
    void validateBannerEditPrimaryAddressAndStayInPageUI() throws Exception;

    /**
     * click leave button on Edit Primary Address page
     *
     * @throws Exception
     */
    void clickLeaveButtonBannerEditPrimaryAddressPageUI() throws Exception;

    /**
     * wipe out mandatory fields and generate errors
     *
     * @throws Exception
     */
    void generateErrorsOnEditPrimaryAddressPageUI() throws Exception;

    /**
     * VAlidate Inline Errors on Edit Primary Address
     *
     * @throws Exception
     */
    void validateInlineErrorsOnEditPrimaryAddressPageUI() throws Exception;

    /**
     * validste user is in Profile Preferences page
     *
     * @throws Exception
     */
    void verifyUserIsInProfileAndPreferencesPageUI() throws Exception;

    /**
     * get Primary Address from Profile - Api
     *
     * @throws Exception
     */
    void getPrimaryAddressFromProfileAPI() throws Exception;

    /**
     * edit Primary Address Page
     *
     * @throws Exception
     */
    void editPrimaryAddressPageUI() throws Exception;

    /**
     * click On Continue Button in Primary Address Page
     *
     * @throws Exception
     */
    void clickOnContinueButtonPrimaryAddressPageUI() throws Exception;

    /**
     * validate Edit Primary Address Page Header
     *
     * @throws Exception
     */
    void validateEditPrimaryAddressSecondPageHeaderUI() throws Exception;

    /**
     * validate Edit Primary Address Page Footer
     *
     * @throws Exception
     */
    void validateEditPrimaryAddressSecondPageFooterUI() throws Exception;

    /**
     * validate Edit Primary Address Page Body
     *
     * @throws Exception
     */
    void validateEditPrimaryAddressSecondPageBodyCanadaPostValidationUI() throws Exception;

    /**
     * validate Edit Primary Address Products in Page Body
     *
     * @throws Exception
     */
    void validateEditPrimaryAddressSecondPageBodyProductsUI() throws Exception;

    /**
     * Click on Edit Button Primary Address second page
     *
     * @throws Exception
     */
    void userClickOnEditButtonEditPrimaryAddressSecondPageUI() throws Exception;

    /**
     * validate previous entered data in Primary Address page
     *
     * @throws Exception
     */
    void userValidatePreviousEnteredDataEditPrimaryAddressPageUI() throws Exception;

    /**
     * enter data for Normal Address Primary Address page
     *
     * @throws Exception
     */
    void userEnterDataNormalAddressEditPrimaryAddressPageUI() throws Exception;

    /**
     * validate Primary Address second page normal address
     *
     * @throws Exception
     */
    void userValidateEditPrimaryAddressSecondPageNormalAddressUI() throws Exception;

    /**
     * enter data for Address Primary Error page
     *
     * @throws Exception
     */
    void userEnterDataEditPrimaryAddressErrorPageUI() throws Exception;

    /**
     * validate data for Address Primary Error page
     *
     * @throws Exception
     */
    void userValidatePrimaryAddressSecondErrorPageUI() throws Exception;

    /**
     * Click on Back Button Primary Address second page - Error
     *
     * @throws Exception
     */
    void userClickPrimaryAddressErrorPageBackButtonUI() throws Exception;

    /**
     * enter data to remove Address Primary Error page
     *
     * @throws Exception
     */
    void userEnterDataToRemoveAddressErrorPageUI() throws Exception;

    /**
     * click On Continue Button in Second Address Page
     *
     * @throws Exception
     */
    void userClickUpdateButtonOnSecondPageUI() throws Exception;

    /**
     * validate Confirmation Page Header
     *
     * @throws Exception
     */
    void userValidatePrimaryAddressHeaderOnConfirmationPageUI() throws Exception;

    /**
     * validate Confirmation Page Footer
     *
     * @throws Exception
     */
    void userValidatePrimaryAddressFooterOnConfirmationPageUI() throws Exception;

    /**
     * click On Okay Button on Confirmation  Page
     *
     * @throws Exception
     */
    void userClickOkayButtonOnConfirmationPageUI() throws Exception;
}

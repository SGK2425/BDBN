package com.quantum.interfaces;

public interface LinkAccountsToProfileInterface {

    /**
     * click and validate Link Accounts to your profile card
     *
     * @throws Exception
     */
    void userValidateAndClickOnLinkAccountsToYourProfile() throws Exception;

    /**
     * validate Page Header for Link Profile to your Accounts
     *
     * @throws Exception
     */
    void verifyLinkAccountsToYourProfilePageHeader() throws Exception;

    /**
     * validate Page Body for Link Profile to your Accounts
     *
     * @throws Exception
     */
    void verifyLinkAccountsToYourProfilePageBody() throws Exception;

    /**
     * Reveal all accounts and check all elements from extended page
     *
     * @throws Exception
     */
    void verifyLinkAccountsToYourProfilePageBodyExtended() throws Exception;

    /**
     * click cancel Button i=on initial page Link Profile to your Accounts
     *
     * @throws Exception
     */
    void userClickOnCancelButtonInitialPageLinkYourAccountsToProfile() throws Exception;

    /**
     * click continue Button on initial page Link Profile to your Accounts
     *
     * @throws Exception
     */
    void userClickOnContinueButtonInitialPageLinkYourAccountsToProfile() throws Exception;


    /**
     * verify Banner Is Present And Validate Functionality
     *
     * @throws Exception
     */
    void verifyOverlayBannerIsPresentAndValidateFunctionality() throws Exception;

    /**
     * Validate Inline Errors Link Accounts To Your Profile Initial Page
     *
     * @throws Exception
     */
    void userValidateInlineErrorsLinkAccountsToYourProfileInitialPage() throws Exception;

    /**
     * Enter valid Data in Link Accounts To Your Profile Initial Page
     *
     * @throws Exception
     */
    void userEnterValidDataLinkYourAccountsToProfile() throws Exception;

    /**
     * validate Page Header for Link Profile to your Accounts Second Page
     *
     * @throws Exception
     */
    void verifyLinkAccountsToYourProfileSecondPageHeader() throws Exception;

    /**
     * click Cancel Button on second page Link Profile to your Accounts
     *
     * @throws Exception
     */
    void userClickOnEditButtonOnLinkYourAccountsToProfileSecondPage() throws Exception;

    /**
     * validate initial Page data is still present
     *
     * @throws Exception
     */
    void validateDataEnteredBeforeIsStillPresent() throws Exception;

    /**
     * validate Page Body for Link Profile to your Accounts Second Page
     *
     * @throws Exception
     */
    void verifyLinkAccountsToYourProfileSecondPageBody() throws Exception;

    /**
     * click Update Button on second page Link Profile to your Accounts
     *
     * @throws Exception
     */
    void userClickOnUpdateButtonOnLinkYourAccountsToProfileSecondPage() throws Exception;

    /**
     * validate Page Body for Link Profile to your Accounts Confirmation Page
     *
     * @throws Exception
     */
    void verifyLinkAccountsToYourProfileConfirmationPageBody() throws Exception;

    /**
     * validate Page Header for Link Profile to your Accounts Confirmation Page
     *
     * @throws Exception
     */
    void verifyLinkAccountsToYourProfileConfirmationPageHeader() throws Exception;

    /**
     * click Okay Button on Confirmation page Link Profile to your Accounts
     *
     * @throws Exception
     */
    void userClickOnOkayButtonOnLinkYourAccountsToProfileConfirmationPage() throws Exception;

    /**
     * click Cancel Button on Second page Link Profile to your Accounts
     *
     * @throws Exception
     */
    void userClickOnCancelButtonOnLinkYourAccountsToProfileSecondPage() throws Exception;

    /** validate banner and stay on page
     * @throws Exception
     */
    void userValidateOverlayBannerAndStayOnLinkYourAccountsToProfileSecondPage() throws Exception;
}

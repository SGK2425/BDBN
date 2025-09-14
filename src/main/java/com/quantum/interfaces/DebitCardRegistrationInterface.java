package com.quantum.interfaces;

public interface DebitCardRegistrationInterface {
    /**
     * Navigate to debit card registration step one page
     *
     * @throws Exception
     */
    void navigateToDebitCardRegistrationStepOne() throws Exception;

    /**
     * Verify context of debit card registration step one page
     *
     * @throws Exception
     */
    void verifyDebitCardRegistrationStepOnePageContext() throws Exception;

    /**
     * Navigate to debit card registration step two page
     *
     * @throws Exception
     */
    void navigateToDebitCardRegistrationStepTwo() throws Exception;

    /**
     * Verify context of debit card registration step two page
     *
     * @throws Exception
     */
    void verifyDebitCardRegistrationStepTwoPageContext() throws Exception;

    /**
     * Enter card number on
     * debit card registration step two page
     *
     * @throws Exception
     */
    void enterCardNumber(String cardNumber) throws Exception;

    /**
     * Enter phone number on
     * debit card registration step two page
     *
     * @throws Exception
     */
    void enterPhoneNumber(String phone) throws Exception;

    /**
     * Enter card number and phone number on
     * debit card registration step two page
     *
     * @throws Exception
     */
    void enterCardAndPhoneNumber(String cardNumber, String phone) throws Exception;

    /**
     * Verify bottom dismissal banner displays
     *
     * @throws Exception
     */
    void verifyDismissalBanner() throws Exception;

    /**
     * Click on Leave Button after Cancel
     *
     * @throws Exception
     */
    void clickLeaveButton() throws Exception;

    /**
     * CLick on Stay after Cancel
     *
     * @throws Exception
     */
    void clickStayButton() throws Exception;

    /**
     * Verify navigate to registration experience on Browser
     *
     * @throws Exception
     */
    void navigateToRegistrationExperiencePage() throws Exception;

    /**
     * Click on register without added features button
     *
     * @throws Exception
     */
    void clickRegisterWithoutAddedFeaturesButton() throws Exception;

    /**
     * Click on quick set up terms link
     *
     * @throws Exception
     */
    void clickQuickSetupTermsLink() throws Exception;

    /**
     * Navigate to quick setup terms page
     *
     * @throws Exception
     */
    void navigateToQuickSetupTermsPage() throws Exception;

    /**
     * Click on quick set up terms page close icon
     *
     * @throws Exception
     */
    void clickQuickSetupTermsPageCloseIcon() throws Exception;

    /**
     * Click on electronic banking service agreement link
     *
     * @throws Exception
     */
    void clickElectronicBankingServiceAgreementLink() throws Exception;

    /**
     * Navigate to electronic banking service agreement page
     *
     * @throws Exception
     */
    void navigateToElectronicBankingServiceAgreementPage() throws Exception;

    /**
     * Click close button on electronic banking service agreement page
     *
     * @throws Exception
     */
    void clickElectronicBankingServiceAgreementPageCloseIcon() throws Exception;

    /**
     * Verify leave or stay confirmation popup
     *
     * @throws Exception
     */
    void verifyLeaveOrStayConfirmationPopup() throws Exception;

    /**
     * Click on No, stay button on leaving notification popup
     *
     * @throws Exception
     */
    void clickNoStayButtonOnLeavingNotification() throws Exception;

    /**
     * Click on Yes, leave button on leaving notification popup
     *
     * @throws Exception
     */
    void clickYesLeaveButtonOnLeavingNotification() throws Exception;

    /**
     * Click continue button
     *
     * @throws Exception
     */
    void clickContinueButton() throws Exception;

    /**
     * Click on Cancel Button
     *
     * @throws Exception
     */
    void clickCancelButton() throws Exception;


    /**
     * Complete OTP authentication if debit card not registered before
     *
     * @throws Exception
     */
    void completeOtpAuthentication() throws Exception;

    /**
     * Navigate to debit card registration step three -create password page
     *
     * @throws Exception
     */
    void navigateToDebitCardRegistrationStepThree() throws Exception;

    /**
     * Verify context of debit card registration step three page
     *
     * @throws Exception
     */
    void verifyDebitCardRegistrationStepThreePageContext() throws Exception;

    /**
     * Click special character info icon
     *
     * @throws Exception
     */
    void clickSpecialCharacterInfoIcon() throws Exception;

    /**
     * Verify special characters info popover content
     *
     * @throws Exception
     */
    void verifySpecialCharactersInfoPopoverContent() throws Exception;

    /**
     * Enter data in create password field
     *
     * @throws Exception
     */
    void enterDataInCreatePasswordField(String password) throws Exception;

    /**
     * Click save password button - debit card registration step 3
     *
     * @throws Exception
     */
    void clickSavePasswordButton() throws Exception;

    /**
     * Verify user will be taken to the Registration success screen
     *
     * @throws Exception
     */
    void verifyDebitCardRegistrationSuccessScreen() throws Exception;

    /**
     * Delete card from database
     *
     * @throws Exception
     */
    void deleteCardFromDataBase() throws Exception;

    /**
     * Verify input field border color
     * and criteria unmet text color with X icon
     *
     * @throws Exception
     */
    void verifyPasswordInputFieldHighlights() throws Exception;

    /**
     * Verify debit card number field inline error
     *
     * @throws Exception
     */
    void verifyDebitCardFieldInlineError() throws Exception;

    /**
     * Verify phone number field inline error
     *
     * @throws Exception
     */
    void verifyPhoneNumberFieldInlineError() throws Exception;

    /**
     * Verify banner error for invalid card number and phone number fields
     *
     * @throws Exception
     */
    void verifyBannerErrorForInvalidCardAndPhoneNumberFields() throws Exception;

    /**
     * Verify banner error debit card number link
     *
     * @throws Exception
     */
    void verifyBannerErrorDebitCardNumberLink() throws Exception;

    /**
     * Verify banner error phone number link
     *
     * @throws Exception
     */
    void verifyBannerErrorPhoneNumberLink() throws Exception;

    /**
     * Verify banner error for information does not match records
     *
     * @throws Exception
     */
    void verifyBannerErrorForInformationDoesNotMatchRecords() throws Exception;

    /**
     * Verify banner error for debit card already registered
     *
     * @throws Exception
     */
    void verifyBannerErrorForDebitCardAlreadyRegistered() throws Exception;

    /**
     * Verify banner error for attempting to register with a credit card
     *
     * @throws Exception
     */
    void verifyBannerErrorForAttemptingWithCreditCard() throws Exception;

    /**
     * Verify banner error for attempting with a small business card
     *
     * @throws Exception
     */
    void verifyBannerErrorForAttemptingWithSmallBusinessCard() throws Exception;

    /**
     * Click banner error back to sign in link
     *
     * @throws Exception
     */
    void clickBannerErrorBackToSignInLink() throws Exception;
}

package com.quantum.interfaces;

public interface MobileChequeDepositInterface {
    /**
     * verify deposit a cheque option exists
     * @throws Exception
     */
    void verifyDepositCheque() throws Exception;
    /**
     * click on deposit a cheque link
     * @throws Exception
     */
    void clickOnDepositChequeLink() throws Exception;
    /**
     * verify static text on mobile cheque deposit screen
     * @throws Exception
     */
    void verifyStaticTextMobileChequeDepositScreen() throws Exception;
    /**
     * click on continue button on mobile check deposit screen
     * @throws Exception
     */
    void clickContinueButtonMobileChequeDepositScreen() throws Exception;
    /**
     * click on cancel button on mobile check deposit screen
     * @throws Exception
     */
    void clickCancelButtonMobileChequeDepositScreen() throws Exception;

    /**
     * enter Amount on Deposit Cheque Screen
     * @throws Exception
     */
    void enterAmountOnDepositCheque() throws Exception;

    /**
     * enter zero Amount on Deposit Cheque Screen
     * @throws Exception
     */
    void  enterZeroAmountOnDepositCheque() throws Exception;

    /**
     * select choose an account on deposit a cheque screen
     * @throws Exception
     */
    void selectChooseAnAccount() throws Exception;

    /**
     * select front photo label
     * @throws Exception
     */
    void selectFrontPhotoButton() throws Exception;
    /**
     * verify static text on steps screen
     * @throws Exception
     */
    void verifyStaticTextStepsScreen() throws Exception;
    /**
     * select back photo button on deposit cheque screen
     * @throws Exception
     */
    void selectBackPhotoButton() throws Exception;

    /**
     * upload back image of the cheque
     * @throws Exception
     */
    void uploadBackPhotoCheque() throws Exception;

    /**
     * upload front image of the cheque
     * @throws Exception
     */
    void uploadFrontPhotoCheque() throws Exception;
    /**
     * verify the static text on cheque submit screen
     * @throws Exception
     */
    void verifyStaticTextSubmitCheque() throws Exception;
    /**
     * click deposit a cheque button on submit screen
     * @throws Exception
     */
    void clickDepositChequeButton() throws Exception;
    /**
     * verify error after depositing cheque
     * @throws Exception
     */
    void verifyErrorConfirmationScreen() throws Exception;
    /**
     * verify Fullpage banner and inline error on deposit cheque screen
     * @throws Exception
     */
    void verifyFullPageBannerInlineErrorDepositCheque() throws Exception;
    /**
     * verify banner errors on deposit cheque screen
     * @throws Exception
     */
    void verifyBannerErrorDepositChequeAmountEntered() throws Exception;
    /**
     * verify full page error for the ineligible cards
     * @throws Exception
     */
    void verifyFullPageErrorIneligibleCard() throws Exception;
    /**
     * click on edit button on deposit cheque screen
     * @throws Exception
     */
    void clickEditDepositCheque() throws Exception;

    /**
     * verify banner and inline errors when account is selected
     * @throws Exception
     */
    void verifyBannerErrorDepositChequeAccountSelected() throws Exception;

    /**
     * verify banner and inline errors when image is uploaded
     * @throws Exception
     */
    void verifyBannerErrorDepositChequeImageUploaded() throws Exception;

    /**
     * verify full page error when camera access is not permitted
     * @throws Exception
     */
    void verifyFullPageErrorCameraAccess() throws Exception;

    /**
     * click on Dont show screen button on photo instructions page
     * @throws Exception
     */
    void clickDontShowScreen() throws Exception;

    /**
     * click on cancel capture button on photo instructions screen
     * @throws Exception
     */
    void clickCancelCapture() throws Exception;
    /**
     * click on retake photo button for front photo upload on MCD screen
     * @throws Exception
     */
    void clickRetakeFrontButton() throws Exception;
    /**
     * click on retake photo button for back photo upload on MCD screen
     * @throws Exception
     */
    void clickRetakeBackButton() throws Exception;
    /**
     * verify inline and banner error when front image is uploaded in the back and vice versa
     * @throws Exception
     */
    void verifyInlineBannerErrorChequeDeposit() throws Exception;
}

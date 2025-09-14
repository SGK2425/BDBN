package com.quantum.interfaces;

public interface WULandingInterface {

    /**
     * Verify user is on Western Union Money Transfer Landing page
     * @throws Exception
     */
    void verifyUserIsOnWesternUnionLandingPage() throws Exception;

    /**
     * Verify the Email tile on Western Union Money Transfer Landing page
     * @throws Exception
     */
    void verifyEmailTileOnLandingPage() throws Exception;

    /**
     * Verify the content on Western Union Money Transfer Non-Registered page
     * @throws Exception
     */
    void verifyContentNonRegisteredLandingPage() throws Exception;

    /**
     * Verify the Send Money Tile content on WU Money Transfer Landing Page
     * @throws Exception
     */
    void verifySendMoneyTileOnWULandingPage() throws Exception;

    /**
     * Click on Western Union Register CTA
     * @throws Exception
     */
    void clickOnWURegisterCTA() throws Exception;

    /**
     * Verify Content on Western Union Registration Page
     * @throws Exception
     */
    void verifyContentOnWURegisterPage() throws Exception;

    /**
     * Click Cancel on Western Union Registration Page
     * @throws Exception
     */
    void clickCancelOnWURegisterPage() throws Exception;

    /**
     * Click Continue on Western Union Registration Page
     * @throws Exception
     */
    void clickContinueOnWURegisterPage() throws Exception;

    /**
     * Enter valid email address for Western Union Registration Page
     * @throws Exception
     */
    void enterValidEmailOnWURegisterPage() throws Exception;

    /**
     * Click on Stay CTA on Western Union Registration Page
     * @throws Exception
     */
    void clickOnStayCTA() throws Exception;

    /**
     * Click on Leave CTA on Western Union Registration Page
     * @throws Exception
     */
    void clickOnLeaveCTA() throws Exception;


    /**
     * Click on Money Transfer history tab on WU Money Transfer Landing Page
     * @throws Exception
     */
    void clickOnTransferHistoryTab() throws Exception;

    /**
     * Click on Send Money Button on WU Money Transfer Landing Page
     * @throws Exception
     */
    void clickOnSendMoneyBtn() throws Exception;

    /**
     * Click on Send Money tab on WU Money Transfer Landing Page
     * @throws Exception
     */
    void clickOnSendMoneyTab() throws Exception;

    /**
     * Check if the Fraud Modal takeover is displayed for WU Money Transfer
     * @throws Exception
     */
    void checkForFraudModal() throws Exception;

    /**
     * Click on the Fraud Modal takeover checkbox
     * @throws Exception
     */
    void clickOnFraudModalCheckbox() throws Exception;

    /**
     * Click on Cancel CTA for Fraud modal takeover
     * @throws Exception
     */
    void clickCancelOnFraudModal() throws Exception;

    /**
     * Click on Continue CTA for Fraud modal takeover
     * @throws Exception
     */
    void clickContinueOnFraudModal() throws Exception;

    /**
     * Click on Stay CTA on Fraud Modal dismiss banner
     * @throws Exception
     */
    void wuFraudModalClickOnStayCTA() throws Exception;

    /**
     * Click on Leave CTA on Fraud Modal dismiss banner
     * @throws Exception
     */
    void wuFraudModalClickOnLeaveCTA() throws Exception;

    /**
     * Verify all errors on the Email Address field.
     * @throws Exception
     */
    void verifyEmailAddressErrors() throws Exception;

    /**
     * Verify content on Edit Email Address modal
     * @throws Exception
     */
    void verifyEditWUEmailAddressModal() throws Exception;

    /**
     * Verify user is able to enter Email Address om Edit WU Email Address modal
     * @param email
     * @throws Exception
     */
    void inputEmailAddressEditWUEmailAddress(String email) throws Exception;

    /**
     * Click on Continue button on Edit WU Email Address modal
     * @throws Exception
     */
    void clickContinueOnEditWUEmailModal() throws Exception;

    /**
     * Verify Loading state on Continue button of Edit WU Modal
     * @throws Exception
     */
    void verifyLoadingStateOnContinueBtnEditWUModal() throws Exception;

    /**
     * Click on Cancel button on Edit WU Email Address modal
     * @throws Exception
     */
    void clickCancelOnEditWUEmailModal() throws Exception;

    /**
     * Click on Close button on Edit WU Email Address modal
     * @throws Exception
     */
    void clickCloseBtnOnEditWUEmailModal() throws Exception;

    /**
     * Verify inline errors on Edit WU Email Address modal
     * @throws Exception
     */
    void verifyInlineErrorsOnEditWUModal() throws Exception;

    /**
     * Click the display of Success snackbar
     * @throws Exception
     */
    void verifyEditEmailSuccessAlert() throws Exception;

    /**
     * Click on Edit link on WU Landing page
     * @throws Exception
     */
    void clickEmailEditCTA() throws Exception;

    /**
     * Verify the Edit email modal is displayed.
     * @throws Exception
     */
    void verifyEditEmailModalDisplayed() throws Exception;
}
package com.quantum.interfaces;

public interface ApplePayInterface {

    /**
     * Click Apple Pay link
     *
     * @throws Exception
     */
    void clickApplePay() throws Exception;

    /**
     * Navigate to Set up Apple Pay page
     *
     * @throws Exception
     */
    void navigateToSetupApplePayStepOne() throws Exception;

    /**
     * Verify Set up Apple Page step one page content
     *
     * @throws Exception
     */
    void verifySetupApplePayStepOnePageContent() throws Exception;

    /**
     * Click cancel button
     *
     * @throws Exception
     */
    void clickCancelButton() throws Exception;

    /**
     * Click Add to Apple Wallet button
     *
     * @throws Exception
     */
    void clickAddToAppleWalletButton() throws Exception;

    /**
     * Verify dismissal banner
     *
     * @throws Exception
     */
    void verifyDismissalBanner() throws Exception;

    /**
     * Click dismissal banner stay button
     *
     * @throws Exception
     */
    void clickDismissalBannerStayButton() throws Exception;

    /**
     * Click dismissal banner leave button
     *
     * @throws Exception
     */
    void clickDismissalBannerLeaveButton() throws Exception;

    /**
     * Navigate to profile and settings page
     *
     * @throws Exception
     */
    void navigateToProfileAndSettingsPage() throws Exception;

    /**
     * Click choose a card dropdown
     *
     * @throws Exception
     */
    void clickChooseACardDropdown() throws Exception;

    /**
     * Choose a card form dropdown
     *
     * @throws Exception
     */
    void selectACardFromDropdown() throws Exception;

    /**
     * Click security code input box
     *
     * @throws Exception
     */
    void clickSecurityCodeInputBox() throws Exception;

    /**
     * Enter security code
     *
     * @throws Exception
     */
    void enterSecurityCode(String securityCode) throws Exception;

    /**
     * Verify notification banner error
     *
     * @throws Exception
     */
    void verifyNotificationBannerError() throws Exception;

    /**
     * Verify banner error please choose a card link
     *
     * @throws Exception
     */
    void verifyBannerErrorChooseCardLink() throws Exception;

    /**
     * Verify banner error please enter a security code link
     *
     * @throws Exception
     */
    void verifyBannerErrorEmptySecurityCodeLink() throws Exception;

    /**
     * Verify banner error please enter the correct security code link
     *
     * @throws Exception
     */
    void verifyBannerErrorInvalidSecurityCodeLink() throws Exception;

    /**
     * Verify choose a card field inline error
     *
     * @throws Exception
     */
    void verifyChooseCardFieldInlineError() throws Exception;

    /**
     * Verify security code field inline error
     * when the field empty
     *
     * @throws Exception
     */
    void verifyEmptySecurityCodeFieldInlineError() throws Exception;

    /**
     * Verify security code field inline error
     * when enter invalid code
     *
     * @throws Exception
     */
    void verifyInvalidSecurityCodeFieldInlineError() throws Exception;

    /**
     * Verify full page error for password changes
     * within fourteen days
     *
     * @throws Exception
     */
    void verifyFullPageErrorForPasswordChange() throws Exception;

    /**
     * Click back to accounts link
     * @throws Exception
     */
    void clickBackToAccountsLink() throws Exception;


}

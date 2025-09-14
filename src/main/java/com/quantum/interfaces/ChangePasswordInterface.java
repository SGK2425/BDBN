package com.quantum.interfaces;

public interface ChangePasswordInterface {
    /**
     * Verify Change password header
     * @throws Exception
     */
    void verifyChangePasswordHeaderTitle() throws Exception;

    /**
     * Enter current and new password
     * @param currentPassword
     * @param newPassword
     * @param storePassword
     * @throws Exception
     */
    void changeNewPassword(String currentPassword, String newPassword, Boolean storePassword) throws Exception;

    /**
     * Click Update password button
     * @throws Exception
     */
    void clickChangePasswordButton() throws Exception;

    /**
     * Click Update password button and if hasOTP is true and OTP popup appears, confirm OTP Flow
     * @throws Exception
     */
    void clickChangePasswordButton(boolean hasOTP) throws Exception;

    /**
     * Verify Change Password Confirmation page
     * @throws Exception
     */
    void verifyChangePasswordConfirmationPage() throws Exception;

    /**
     * Click Got It Button
     * @throws Exception
     */
    void clickGotItButton() throws Exception;

    /**
     * Verify Inline errors empty fields
     * @throws Exception
     */
    void verifyInlineErrorsEmptyFields() throws Exception;

    /**
     * Verify Inline Errors New Password Invalid characters
     * @throws Exception
     */
    void verifyInlineErrorNewPasswordInvalidChar() throws Exception;

    /**
     * Verify Change password criteria
     * @throws Exception
     */
    void verifyChangePasswordCriteria() throws Exception;

    /**
     * UnMask Password Five seconds
     * @throws Exception
     */
    void unMaskPasswordFiveSeconds() throws Exception;

    /**
     * Verify Error for Previously used password
     * @throws Exception
     */
    void verifyErrorMessagePreviouslyUsedPassword() throws Exception;

    /**
     * Verify Error message Wrong current password
     * @throws Exception
     */
    void verifyErrorMessageWrongCurrentPassword() throws Exception;

    /**
     * Verify Error Message Blacklisted Password
     * @throws Exception
     */
    void verifyErrorMessageBlacklistedPassword() throws Exception;

    /**
     * Click Cancel Button
     * @throws Exception
     */
    void clickCancelButton() throws Exception;

    /**
     * Verify Full page error locked out current password
     * @throws Exception
     */
    void verifyFullPageErrorLockedOutCurrentPassword() throws Exception;

    /**
     * Verify Error banner max attempts incorrect password
     * @throws Exception
     */
    void verifyErrorBannerMaxIncorrectPasswordAttempts() throws Exception;

}

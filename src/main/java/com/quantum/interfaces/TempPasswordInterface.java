package com.quantum.interfaces;

public interface TempPasswordInterface {
    /**
     *  Enter value in Password field
     * @Params String new pass -> new password value
     * @throws Exception
     */
    void enterNewPassword(String newPassword) throws Exception;

    /**
     *  Get Current password
     * @throws Exception
     */
    String getCurrentPassword() throws Exception;

    /**
     *  Verify Password field length
     *  @Params int length -> expected length
     * @throws Exception
     */
    void verifyPasswordLength(int length) throws Exception;

    /**
     *  Verify Page Header
     * @throws Exception
     */
    void verifyPageHeader() throws Exception;

    /**
     *  Click Unmask icon
     * @throws Exception
     */
    void unMaskPassword() throws Exception;

    /**
     *  Verify Password field is unmasked
     * @throws Exception
     */
    void verifyPasswordIsUnMasked() throws Exception;

    /**
     *  Click mask icon
     * @throws Exception
     */
    void maskPassword() throws Exception;

    /**
     *  Verify Password field is masked
     * @throws Exception
     */
    void verifyPasswordIsMasked() throws Exception;

    /**
     *  Click Update password
     * @throws Exception
     */
    void clickUpdatePassword() throws Exception;

    /**
     *  Verify Error message for blank password
     * @throws Exception
     */
    void verifyErrorMessageBlankPassword() throws Exception;

    /**
     *  Verify Error message for back end validation check
     * @throws Exception
     */
    void verifyErrorMessageBackEndValidationCheck() throws Exception;

    /**
     *  Verify Error message for Invalid char
     * @throws Exception
     */
    void verifyErrorMessageInvalidChar() throws Exception;

    /**
     *  Verify Error message for black listed
     * @throws Exception
     */
    void verifyErrorMessageBlacklisted() throws Exception;

    /**
     *  Verify Confirmation Page
     * @throws Exception
     */
    void verifyConfirmationPage() throws Exception;

    /**
     *  Verify Error message for Reused password
     * @throws Exception
     */
    void verifyErrorMessageReUsePassword() throws Exception;

    /**
     *  Click Continue to Online banking
     * @throws Exception
     */
    void clickContinueToOnlineBanking() throws Exception;

    /**
     *  Verify Error message for Max Attempts
     * @throws Exception
     */
    void verifyErrorMessageMaxAttempts() throws Exception;
}

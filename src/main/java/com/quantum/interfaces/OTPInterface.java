package com.quantum.interfaces;

public interface OTPInterface {
    /**
     * Verify OTP Verification Page
     * @throws Exception
     */
    void verifyOTPVerificationPage() throws Exception;

    /**
     * Click Submit button
     * @throws Exception
     */
    void clickSubmitButton() throws Exception;

    /**
     * Verify Request Code Page
     * @throws Exception
     */
    void verifyRequestCodePage() throws Exception;

    /**
     * Select SMS Text to receive OTP Code
     * @throws Exception
     */
    void selectSMSTextRadio() throws Exception;

    /**
     * Select Email to receive OTP Code
     * @throws Exception
     */
    void selectEmailRadio() throws Exception;

    /**
     * Select Phone to receive OTP Code
     * @throws Exception
     */
    void selectPhoneRadio() throws Exception;

    /**
     * Verify Enter your code page
     * @throws Exception
     */
    void verifyEnterCodePage() throws Exception;

    /**
     * Enter verification code
     * @param code
     * @throws Exception
     */
    void enterVerificationCode(String code) throws Exception;

    /**
     * Verify Max chars allowed in Input Field
     * @throws Exception
     */
    void verifyMaxLengthVerificationCodeInput() throws Exception;

    /**
     * Click Back button
     * @throws Exception
     */
    void clickBackButton() throws Exception;

    /**
     * Verify SMS, Email are masked
     * @throws Exception
     */
    void verifyOTPMethodsAreMasked() throws Exception;

    /**
     * Verify Button text on Request code page
     * @throws Exception
     */
    void verifyButtonTextRequestCode() throws Exception;

    /**
     * Verify Button text on OTP Verification page
     * @throws Exception
     */
    void verifyButtonTextOTPVerification() throws Exception;

    /**
     * Verify SMS Text is selected and masked
     * @throws Exception
     */
    void verifySMSTextIsSelectedAndMasked() throws Exception;

    /**
     * Verify Email is selected and masked
     * @throws Exception
     */
    void verifyEmailIsSelectedAndMasked() throws Exception;

    /**
     * Verify Phone is selected and masked
     * @throws Exception
     */
    void verifyPhoneIsSelectedAndMasked() throws Exception;

    /**
     * Verify Confirm button is disabled
     * @throws Exception
     */
    void verifyConfirmButtonIsDisabled() throws Exception;

    /**
     * Click Send a new code
     * @throws Exception
     */
    void clickSendANewCode() throws Exception;

    /**
     * Close OTP modal
     * @throws Exception
     */
    void closeOTPModal() throws Exception;

    /**
     * Verify Error message for Invalid OTP
     * @throws Exception
     */
    void verifyInvalidOTPCodeMessage() throws Exception;

    /**
     * Verify OTP Field is blank
     * @throws Exception
     */
    void verifyOTPFieldIsBlank() throws Exception;

    /**
     * Verify OTP Verification page content
     * @throws Exception
     */
    void verifyOTPVerificationPageContent() throws Exception;

    /**
     * Verify Message for send new code
     * @throws Exception
     */
    void verifyMessageSendNewCode() throws Exception;

    /**
     * Authenticate with OTP on sign in
     * adding optional parameter for clickDeviceContinue button
     * Default no parameter is needed for this function
     * if wants to skip clickDeviceContinue button, just put a false as a parameter
     * @throws Exception
     */
    void authenticateWithOTP(boolean... clickBindDeviceContinue) throws Exception;

    /**
     *  Enter Incorrect OTP for 6 attempts
     * @throws Exception
     */
    void enterIncorrectOTPSixAttempts() throws Exception;

    /**
     * Verify OTP is locked out
     * @throws Exception
     */
    void verifyOTPLockedOut() throws Exception;

    /**
     * select Available OTP Medium
     * @throws Exception
     */
    void selectAvailableOTPMedium() throws Exception;

    /**
     * Check if the Transaction is OTP
     * @return
     * @throws Exception
     */
    Boolean isOTPTransaction() throws Exception;

    /**
     * Check if OTP Modal present on Login
     * @return
     * @throws Exception
     */
    Boolean isOTPLogin() throws Exception;

    /**
     * Wait for OTP Modal to be available
     * @param isOTPLogin is OTP Modal on Login
     * @throws Exception
     */
    void waitForOTPModalToDisplay(Boolean isOTPLogin) throws Exception;

    /**
     * Handle OTP screen when transaction is performed
     * @throws Exception
     */
    void validateTransactionWithOTP() throws Exception;
}

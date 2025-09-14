package com.quantum.interfaces;

public interface AutoDepositConfirmationInterface {

    /**
     * Wait for Auto Deposit Confirmation screen to load
     *
     * @throws Exception
     */
    void waitForAutoDepositConfirmationScreen() throws Exception;

    /**
     * Verify the AD Registration Confirmation screen components
     *
     * @throws Exception
     */
    void verifyConfirmationScreen() throws Exception;

    /**
     * Select the 'Got It!' button to dismiss AutoDeposit confirmation screen
     *
     * @throws Exception
     */
    void selectGotItButton() throws Exception;

    /**
     * Select Register on Form and Verify Confirmation screen with Email and Account values
     *
     * @throws Exception
     */
    void registerAndVerifyEmailAndAccountOnConfirmation() throws Exception;

    /**
     * Add To Auto Deposit Custom Object
     *
     * @throws Exception
     */
    void addToAutoDepositsObject() throws Exception;

    /**
     * Verify Auto Deposit Confirmation Banner
     *
     * @throws Exception
     */
    void verifyAutoDepositConfirmationBanner() throws Exception;

}

package com.quantum.interfaces;

public interface ReceiveMoneyConfirmationInterface {

    /**
     * Wait for Confirmation screen to load
     * @throws Exception
     */
    void waitForConfirmationScreenToLoad() throws Exception;

    /**
     * Verify Confirmation screen and dismiss it
     * @throws Exception
     */
    void verifyConfirmationScreen() throws Exception;

    /**
     * Dismiss confirmation screen and wait for next screen to load
     * @throws Exception
     */
    void dismissConfirmationScreen() throws Exception;

    /**
     * Navigate to AutoDeposit form
     * @throws Exception
     */
    void navigateToAutoDepositForm() throws Exception;
}

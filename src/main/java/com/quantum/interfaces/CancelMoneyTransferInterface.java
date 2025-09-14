package com.quantum.interfaces;

public interface CancelMoneyTransferInterface {

    /**
     * Select an account to cancel the Money Transfer
     *
     * @throws Exception
     */
    void cancelAllPendingTransfersSent() throws Exception;

    /**
     * Select an account to cancel the Money Transfer
     *
     * @throws Exception
     */
    void cancelAllPendingTransfersRequested() throws Exception;

    /**
     * Wait for Cancel transaction screen to load
     *
     * @throws Exception
     */
    void waitForCancelTransfersScreenToLoad() throws Exception;

    /**
     * Select Deposit back to your button and wait for accounts list
     *
     * @throws Exception
     */
    void selectDepositBackToAccount() throws Exception;

    /**
     * Select an account to cancel the Money Transfer
     *
     * @param index index of account from list
     * @throws Exception
     */
    void selectAccountByIndex(int index) throws Exception;

    /**
     * Complete cancel transaction flow
     *
     * @throws Exception
     */
    void completeCancelEMT() throws Exception;

}

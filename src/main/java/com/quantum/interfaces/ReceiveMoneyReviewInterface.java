package com.quantum.interfaces;

public interface ReceiveMoneyReviewInterface {

    /**
     * Wait for Review screen to load
     *
     * @throws Exception
     */
    void waitForReviewScreenToLoad() throws Exception;

    /**
     * Verify Review Screen
     *
     * @throws Exception
     */
    void verifyReviewScreen() throws Exception;

    /**
     * Select Deposit Money button to proceed
     *
     * @throws Exception
     */
    void depositMoney() throws Exception;


}

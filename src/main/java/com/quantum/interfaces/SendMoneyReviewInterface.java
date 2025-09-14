//Created by Roland Castelino - 16th March 2020
package com.quantum.interfaces;

public interface SendMoneyReviewInterface {

    /**
     * wait for Send Money Review & Confirm screen to load
     *
     * @throws Exception
     */
    void waitForReviewScreenToLoad() throws Exception;

    /**
     * Submit Review and confirm screen details of EMT transaction
     *
     * @throws Exception
     */
    void submitReviewAndConfirmScreen() throws Exception;

    /**
     * Verify the Send Money Review & Confirm screen
     *
     * @throws Exception
     */
    void verifyReviewScreen() throws Exception;

    /**
     * Verify details displayed on Send Money Review & Confirm screen matches with Send money input screen
     *
     * @throws Exception
     */
    void verifySendMoneyReviewScreenValues() throws Exception;
}

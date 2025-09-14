package com.quantum.interfaces;

public interface CreditCardTransactionDetailsInterface {
    /**
     * User is on Credit Card Transaction Details Page
     *
     * @throws Exception
     */
    void userOnDetailsPage() throws Exception;

    /**
     * Verify Dispute Credit Card Transaction Modal Opened
     *
     * @throws Exception
     */
    void verifyDisputeTransactionModalOpened() throws Exception;

    /**
     * Verify Dispute Credit Card Transaction Modal Components
     *
     * @throws Exception
     */
    void verifyDisputeTransactionModalComponents() throws Exception;

    /**
     * User Click on Primary Button on Dispute Credit Card Transaction Modal
     *
     * @throws Exception
     */
    void userClickPrimaryButtonOnTransactionModal() throws Exception;

    /**
     * Verify Non Disputable Transaction Message Displayed on Credit Card Transaction Details Page
     *
     * @throws Exception
     */
    void verifyNonDisputableTransactionMessage() throws Exception;
}
package com.quantum.interfaces;

public interface BankAccountServicesInterface {
    /**
     * User is on Bank Account Services Hub Page
     * @throws Exception
     */
    void userIsOnBankAccountServicesHubPage() throws Exception;

    /**
     * Verify Stop Payment Card Title
     * @throws Exception
     */
    void verifyStopPaymentCardTitle() throws Exception;

    /**
     * Verify Stop Payment Card Description
     * @throws Exception
     */
    void verifyStopPaymentCardDescription() throws Exception;

    /**
     * Click On Stop Payment Card
     * @throws Exception
     */
    void clickOnStopPaymentCard() throws Exception;
}
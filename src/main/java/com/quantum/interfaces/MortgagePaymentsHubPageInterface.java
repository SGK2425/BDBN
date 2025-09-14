package com.quantum.interfaces;

public interface MortgagePaymentsHubPageInterface {

    /**
     * Verify User is on Mortgage Account Payments Hub Page
     *
     * @throws Exception
     */
    void verifyUserOnHubPage() throws Exception;

    /**
     * Verify Lump Sum Payment Card Title
     * @throws Exception
     */
    void verifyLumpSumPaymentCardTitle() throws Exception;

    /**
     * Verify Lump Sum Payment Card Description
     * @throws Exception
     */
    void verifyLumpSumPaymentCardDescription() throws Exception;

    /**
     * Click On Lump Sum Payment Card
     * @throws Exception
     */
    void clickOnLumpSumPaymentCard() throws Exception;

    /**
     * Verify Increase Mortgage Payment Card Title
     * @throws Exception
     */
    void verifyIncreaseMortgagePaymentCardTitle() throws Exception;

    /**
     * Verify Increase Mortgage Payment Card Description
     * @throws Exception
     */
    void verifyIncreaseMortgagePaymentCardDescription() throws Exception;

    /**
     * Click on Increase Mortgage Payment Card
     * @throws Exception
     */
    void clickOnIncreaseMortgagePaymentCard() throws Exception;

    /**
     * Verify Skip Mortgage Payment Card Title
     * @throws Exception
     */
    void verifySkipMortgagePaymentCardTitle() throws Exception;

    /**
     * Verify Skip Mortgage Payment Card Description
     * @throws Exception
     */
    void verifySkipMortgagePaymentCardDescription() throws Exception;

    /**
     * Click on Skip Mortgage Payment Card
     * @throws Exception
     */
    void clickOnSkipMortgagePaymentCard() throws Exception;

    /**
     * Exit Takeover
     * @throws Exception
     */
    void exitTakeover() throws Exception;
}
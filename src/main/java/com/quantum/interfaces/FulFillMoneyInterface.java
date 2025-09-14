package com.quantum.interfaces;

public interface FulFillMoneyInterface {

    /**
     * Method will trigger a Money Request and get its token i.e money request reference number
     *
     * @return token
     * @throws Exception
     */
    String getFulFillToken() throws Exception;

    /**
     * Navigate to FulFill Money form with a token. Use bridge page for Mobile. Use direct link for OLB
     *
     * @param token - money request reference number
     * @throws Exception
     */
    void navigateToFulFillForm(String token) throws Exception;

    /**
     * Wait for FulFill Money form to load
     *
     * @throws Exception
     */
    void waitForFulFillMoneyFormToLoad() throws Exception;

    /**
     * Verify FulFill Money Form
     *
     * @throws Exception
     */
    void verifyFulFillMoneyForm() throws Exception;

    /**
     * Select Account, Enter message and proceed to Review
     *
     * @throws Exception
     */
    void fillFulFillMoneyFormAndProceed() throws Exception;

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
     * Select Accept Request button to proceed
     *
     * @throws Exception
     */
    void acceptRequest() throws Exception;

    /**
     * Wait for Confirmation screen to load
     *
     * @throws Exception
     */
    void waitForConfirmationScreenToLoad() throws Exception;

    /**
     * Verify Confirmation screen and dismiss it
     *
     * @throws Exception
     */
    void verifyConfirmationScreen() throws Exception;

    /**
     * Dismiss confirmation screen and wait for next screen to load
     *
     * @throws Exception
     */
    void doneConfirmationScreen() throws Exception;

    /**
     * Get Fulfill Money Request Details from BOS - initFulfillMoneyRequest
     *
     * @throws Exception
     */
    void bosInitFulfillMoneyRequestDetailsForToken() throws Exception;

    /**
     * Verify request is being responded to by the same bank card  As Error Screen E Transfers Landing
     *
     * @throws Exception
     */
    void verifyFulfillRespondedSameCardError() throws Exception;

    /**
     * Verify Invalid Fulfill Token Error Screen E Transfers Landing
     *
     * @throws Exception
     */
    void verifyInvalidFulfillTokenError() throws Exception;
}

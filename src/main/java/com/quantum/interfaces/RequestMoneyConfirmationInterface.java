package com.quantum.interfaces;

public interface RequestMoneyConfirmationInterface {

    /**
     * Wait for confirmation screen to loaod
     *
     * @throws Exception
     */
    void waitForConfirmationScreenToLoad() throws Exception;

    /**
     * Verify the contents are as per the confirmation screen copy And Selects the All DOne Button
     *
     * @throws Exception
     */
    void verifyContentAndSelectAllDoneButton() throws Exception;

    /**
     * Verify the contents are as per the confirmation screen copy And Selects the Send Another Request Button
     *
     * @throws Exception
     */
    void verifyContentAndSelectSendAnotherRequestButton() throws Exception;

    /**
     * Verify the contents are as per the confirmation screen copy
     *
     * @throws Exception
     */
    void verifyConfirmationContent() throws Exception;

    /**
     * Selects the Send Another Request Button
     *
     * @throws Exception
     */
    void selectSendAnotherRequestButton() throws Exception;

    /**
     * Verify the contents are as per the confirmation screen copy And Selects the May Be Later Button
     *
     * @throws Exception
     */
    void verifyContentAndSelectMayBeLaterButton() throws Exception;

    /**
     * Verify the contents are as per the confirmation screen copy And Selects the View Requests Button
     *
     * @throws Exception
     */
    void verifyContentAndSelectViewRequestsButton() throws Exception;

    /**
     * Verify the contents are as per the confirmation screen copy And Selects the May Be Later Button
     *
     * @throws Exception
     */
    void verifyContentAndSelectNotNowButton() throws Exception;

    /**
     * Verify the contents are as per the confirmation screen copy And  Selects the Send New Requests Button
     *
     * @throws Exception
     */
    void verifyContentAndSelectSendNewRequestsButton() throws Exception;

    /**
     * Selects the All DOne Button
     *
     * @throws Exception
     */
    void selectAllDoneButton() throws Exception;

    /**
     * Add the Mobile UI Money Request transaction to a JSONObject so that it can be compared later with Verification / Confirmation / History screens
     *
     * @throws Exception
     */
    void addToTransactionObject() throws Exception;

    /**
     * Cancel the Money Request Based on the confirmation number
     *
     * @throws Exception
     */
    void bosCancelMoneyRequest() throws Exception;
}

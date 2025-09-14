//Created by Vivek Gupta - 8th Nov 2021
package com.quantum.interfaces;

public interface MoneyYouSentInterface {

    /**
     * Click on Money You Sent Tab
     */
    void clickOnMoneyYouSentTab() throws Exception;

    /**
     * Verify Columns on Money You Sent Table
     */
    void verifyColumnsMoneyYouSentTable() throws Exception;

    /**
     * Verify Default sorting on Money You Sent Table
     */
    void verifyDefaultSortingForMoneyYouSentTable() throws Exception;

    /**
     * Click on Cancel on Details Page
     */
    void clickCancelOnMoneyYouSentDetails() throws Exception;

    /**
     * Search Money You Sent Table, Go the row and click on Cancel
     */
    void moneyYouSentSearchListAndClickCancel() throws Exception;

    /**
     * Navigate to Cancel Money Transfer form with a token. Use Token URL for CDB
     *
     * @param token - payment reference number
     * @throws Exception
     */
    void navigateToCancelMoneyTransfersForm(String token) throws Exception;

    /**
     * Wait for the Cancel Money Transfer form to load
     *
     * @throws Exception
     */
    void waitForCancelMoneyTransferFormToLoad() throws Exception;

    /**
     * Verify Cancel Money Transfer form to load
     *
     * @throws Exception
     */
    void verifyCancelMoneyTransferForm() throws Exception;

    /**
     * Fill Cancel Money Transfer Form and Proceed
     *
     * @param message - Message for Cancel Transfer Flow
     * @throws Exception
     */
    void fillCancelMoneyTransferFormAndProceed(String message) throws Exception;

    /**
     * Wait For the Cancel Money Transfer Review Screen to Load
     *
     * @throws Exception
     */
    void waitForCancelMoneyTransferReviewScreenToLoad() throws Exception;

    /**
     * Verify the Cancel Money Transfer Review Screen
     *
     * @throws Exception
     */
    void verifyCancelMoneyTransferReviewScreen() throws Exception;

    /**
     * Verify the Cancel Money Transfer Confirmation Screen
     *
     * @throws Exception
     */
    void verifyCancelMoneyTransferConfirmationScreen() throws Exception;

    /**
     * Wait For the Cancel Money Transfer Confirmation Screen to Load
     *
     * @throws Exception
     */
    void waitForCancelMoneyTransferConfirmationScreenToLoad() throws Exception;

    /**
     * Click on Cancel Transfer Button on Review Screen
     *
     * @throws Exception
     */
    void clickCancelTransferButtonOnReviewScreen() throws Exception;

    /**
     * Click on EXIT Button on Review Screen
     *
     * @throws Exception
     */
    void clickOnExitButtonReviewScreen() throws Exception;

    /**
     * Click on Leave Button on EXIT Banner
     *
     * @throws Exception
     */
    void clickOnBannerLeaveButton() throws Exception;

    /**
     * Cancel EMT Transfer using BOS
     *
     * @throws Exception
     */
    void bosCancelEMTTransaction() throws Exception;

    /**
     * Verify AutoDeposit Sent Money Details Table
     *
     * @throws Exception
     */
    void verifyAutoDepositTransactionOnMoneyYouSent() throws Exception;

    /**
     * Search the transaction on Money Details Table and Click on Contact Name to open Details
     *
     * @throws Exception
     */
    void searchMoneyYouSentDetailsAndOpenDetails() throws Exception;

    /**
     * Click on Send Reminder Button on the Details Page
     *
     * @throws Exception
     */
    void clickSendReminderOnMoneyYouSentDetails() throws Exception;

    /**
     * Click on Send Reminder Button on the Confirmation Banner
     *
     * @throws Exception
     */
    void clickSendReminderOnBanner() throws Exception;

    /**
     * Search the transaction on Money Details Table and Click on Send Reminder Button
     *
     * @throws Exception
     */
    void moneyYouSentSearchListAndClickSendReminder() throws Exception;

    /**
     * Verify Invalid Cancel Money Transfer Token Error Screen E Transfers Landing
     *
     * @throws Exception
     */
    void verifyInvalidCancelTokenError() throws Exception;

    /**
     * Internal method used to find the matching transaction created in the session
     * Searches the records and open Details page iteratively to verify the Money You sent Confirmation on Table
     * It will match confirmation number on Details and the confirmation Number expected in session
     * Also validates the Details Page if confirmation Number matches
     *
     * @throws Exception - Exception
     */
    int searchAndVerifyDetailsOnMoneyYouSent(boolean autoDepositTransaction) throws Exception;
}

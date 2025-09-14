//Created by Vivek Gupta - 12th Oct 2021
package com.quantum.interfaces;

public interface PaymentHistoryInterface {

    /**
     * Verify Column header are present in Payment History Table
     * <p>
     * throws Exception
     */
    void verifyColumnsPaymentHistoryTable() throws Exception;

    /**
     * Verify Default Sorting on Payment History Table
     * <p>
     * throws Exception
     */
    void verifyDefaultSortingForPaymentHistory() throws Exception;

    /**
     * Navigate to Payment History and Retry a couple of time till the Payment History Table is loaded
     */
    void navigateToPaymentHistoryTableAndRetryToLoad() throws Exception;

    /**
     * Search the Bill Payment created in the UI and Click on Cancel Button in that ROW
     * <p>
     * throws Exception
     * @param referenceNumber
     */
    void searchAndClickOnCancelForBillPaymentTrans(String referenceNumber) throws Exception;

    /**
     * Verify the Cancelled Payment is not seen in the Table as not cancelled
     * <p>
     * throws Exception
     * @param referenceNumber
     */
    void verifyCancelledExistingPaymentIsNotSeen(String referenceNumber) throws Exception;

    /**
     * Verify the Cancel Payment Banner seen on the Payment History Page
     * <p>
     * throws Exception
     */
    void verifyCancelPaymentsBanner() throws Exception;

    /**
     * Click Cancel on Payment Banner seen on the Payment History Page
     * <p>
     * throws Exception
     */
    void clickOnCancelButtonOnBanner() throws Exception;
    /**
     * Wait for Payment History Table to load
     * <p>
     * throws Exception
     */
    void waitForPaymentHistoryToLoad() throws Exception;
    /**
     * Verify Payment History details page
     * <p>
     * throws Exception
     */
    boolean isDetailsPageVerified(String toAccount, String fromAccount, String amount, String date) throws Exception;
}

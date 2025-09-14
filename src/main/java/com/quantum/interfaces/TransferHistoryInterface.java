//Created by Vivek Gupta - 12th Oct 2021
package com.quantum.interfaces;

public interface TransferHistoryInterface {

    /**
     * Wait For Account Transfers History Page to Load
     */
    void waitForTransferHistoryToLoad() throws Exception;

    /**
     * Verify Default Sorting of Transfers History Table
     */
    void verifyDefaultSortingForTransferHistory() throws Exception;

    /**
     * Select Transaction Months Filter of Transfers History Table
     *
     * @param sValueToSelect - The option value that needs to be selected
     */
    void selectMonthsFilterDropDown(String sValueToSelect) throws Exception;

    /**
     * Verify Transaction Months Filter of Transfers History Table
     */
    void verifyTransferHistoryFilter() throws Exception;

    /**
     * Wait For the Transfer History Table to Load
     */
    void waitForTransferHistoryTableToLoad() throws Exception;

    /**
     * Reset Transfer History Filter
     */
    void resetTransferHistoryFilter() throws Exception;

    /**
     * Click on Transfer History Tab on Account Transfers Page
     */
    void clickOnTransferHistoryTab() throws Exception;

    /**
     * Verify Default Transaction Months Filter of Transfers History Table
     */
    void verifyDefaultTransferHistoryFilter() throws Exception;

    /**
     * Verify Header Columns & Default selected Filter For the Transfer History Table
     */
    void verifyColumnsTransferHistoryTable() throws Exception;

    /**
     * Navigate to Transfer History and Retry a couple of time till the Transfer History Table is loaded
     */
    void navigateToTransferHistAndRetryToLoad() throws Exception;

    /**
     * Search & Verify Records on Transaction History Table
     */
    void searchAndVerifyDetailsOnTransferHistory() throws Exception;

    /**
     * Verify Details on Transaction History Details
     * @param fromAccount
     * @param toAccount
     * @param transferDate
     * @param amount
     * @param type
     * @param refNumber
     */
    boolean isDetailsPageVerified(String fromAccount, String toAccount, String transferDate, String amount, String type, String refNumber) throws Exception;

    /**
     * Verify Details Page Error Banner
     */
    void detailsPageErrorBanner() throws Exception;

    /**
     * Search & Verify Invalid Transaction on Scheduled History Table
     */
    void searchAndVerifyDetailsInvalidReferenceNumberOnTransferHistory() throws Exception;

}

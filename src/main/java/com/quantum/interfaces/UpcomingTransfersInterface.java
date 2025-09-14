//Created by Vivek Gupta - 12th Oct 2021
package com.quantum.interfaces;

public interface UpcomingTransfersInterface {

    /**
     * Verify Default Sorting of Upcoming Transfers Tab
     */
    void verifyDefaultSortingForUpcomingTransfers() throws Exception;

    /**
     * Wait for Upcoming Transfers Tab to Load
     */
    void waitForUpcomingTransfersToLoad() throws Exception;

    /**
     * Navigate to Upcoming Transfers and Retry a couple of time till the Upcoming Transfers Table is loaded
     */
    void navigateToUpcomingTransfersAndRetryToLoad() throws Exception;

    /**
     * Wait For the Upcoming Transfers Table to Load
     */
    void waitForUpcomingTransfersTableToLoad() throws Exception;

    /**
     * Click on Upcoming Transfers Tab on Account Transfers Page
     */
    void clickOnUpcomingTransfersTab() throws Exception;

    /**
     * Read the specific condition Row data and Click on Details Button for that Row
     */
    void readRowDataAndClickOnDetails(boolean oneTime) throws Exception;

    /**
     * Verify Cancelled Transfer is not seen in the Upcoming Transfers Table
     */
    void verifyCancelledTransactionIsNotSeen() throws Exception;

    /**
     * Verify Header Columns For the Upcoming Transfer Table
     */
    void verifyColumnsUpcomingTransferTable() throws Exception;

    /**
     * Verify Cancel Upcoming Transfer Banner
     */
    void verifyCancelUpcomingTransferBanner() throws Exception;

    /**
     * Click on Cancel Transfer Button on Banner
     */
    void clickOnCancelTransferButtonOnBanner() throws Exception;

}

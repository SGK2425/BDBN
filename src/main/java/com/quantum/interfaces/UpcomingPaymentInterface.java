//Created by Vivek Gupta - 12th Oct 2021
package com.quantum.interfaces;

import java.util.List;
import java.util.Map;

public interface UpcomingPaymentInterface {

    /**
     * Navigate to Upcoming Payments and Retry a couple of time till the Upcoming Payments Table is loaded
     */
    void navigateToUpcomingPaymentsTableAndRetryToLoad() throws Exception;

    /**
     * Click on Upcoming Payments Tab
     * <p>
     * throws Exception
     */
    void clickOnUpcomingPaymentsTab() throws Exception;

    /**
     * Verify Columns seen on Upcoming Payments Table
     * <p>
     * throws Exception
     */
    void verifyColumnsUpcomingPaymentsTable() throws Exception;

    /**
     * Verify Default Sorting on Upcoming Payments Table
     * <p>
     * throws Exception
     */
    void verifyDefaultSortingForUpcomingPaymentsTable() throws Exception;

    /**
     * Get Object of Upcoming Payments from BOS API
     *
     * @return List<Map < String, String>> - Object of all Transaction returned from API
     * throws Exception
     */
    List<Map<String, String>> bosGetUpcomingPayments() throws Exception;

    /**
     * Verify Scheduled Payments seen in Upcoming Payments Table - Compared to  BOS API
     * <p>
     * throws Exception
     */
    void verifyScheduledPaymentList() throws Exception;

    /**
     * Search the Scheduled Bill Payment and Click on DETAILS Button in that ROW
     * <p>
     * throws Exception
     *
     * @param referenceNumber
     */
    void searchAndClickOnDetailsForUpcomingBillPayments(String referenceNumber) throws Exception;

    /**
     * Verify Cancelled Upcoming Payments is not Seen in Upcoming Payments
     *
     * @param referenceNumber
     */
    void verifyCancelledUpcomingPaymentIsNotSeen(String referenceNumber) throws Exception;

    /**
     * Verify Upcoming Bill Payment Details
     *
     * @param referenceNumber
     */
    void verifyUpcomingBillPaymentDetails(String referenceNumber) throws Exception;

    /**
     * Click on Cancel Upcoming Bill Payments on DETAILS Screen
     */
    void clickOnCancelUpcomingBillPaymentsOnDetails() throws Exception;

    /**
     * Verify Payment Ending on Payment Details
     *
     * @param referenceNumber
     */
    void verifyPaymentEndingOnPaymentDetails(String referenceNumber) throws Exception;

    /**
     * Click on EDIT Payment Link on Payment Details Page
     */
    void clickOnEditPaymentsLinkDetailsPage() throws Exception;

    /**
     * Verify the Cancel Payment Banner seen on the Upcoming Payment Page
     * <p>
     * throws Exception
     */
    void verifyCancelUpcomingPaymentsBanner() throws Exception;

    /**
     * Click Cancel on Payment Banner seen on the Upcoming Payment Page
     * <p>
     * throws Exception
     */
    void verifyCancelOnetimesBanner() throws Exception;

    /**
     * Click Cancel on Payment Banner seen on the Upcoming Payment Page
     * <p>
     * throws Exception
     */
    void clickOnCancelButtonOnBanner() throws Exception;


}

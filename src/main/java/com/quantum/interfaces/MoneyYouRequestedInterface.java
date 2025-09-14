//Created by Vivek Gupta - 9th Nov 2021
package com.quantum.interfaces;

import org.openqa.selenium.By;

public interface MoneyYouRequestedInterface {

    /**
     * Click on Money You Requested Tab
     */
    void clickOnMoneyYouRequestedTab() throws Exception;

    /**
     * Verify Columns on Money You Requested Table
     */
    void verifyColumnsMoneyYouRequestedTable() throws Exception;

    /**
     * Verify Default Sorting For Money you Requested Table
     */
    void verifyDefaultSortingForMoneyYouRequestedTable() throws Exception;

    /**
     * Search and Verify the Money Requested created in session on Money Requested Table/Details
     *
     * @throws Exception
     */
    int searchAndVerifyDetailsOnMoneyRequested() throws Exception;

    /**
     * Click on Back to E-Transfer History breadcrumb link
     *
     * @throws Exception
     */
    void clickOnETransferHistoryBreadCrumbLink() throws Exception;

    /**
     * To verify contact card on details page
     *
     * @param contactCard
     * @param contactName  - contact name
     * @param contactEmail - contact email
     * @throws Exception
     */
    void verifyContactCard(By contactCard, String contactName, String contactEmail) throws Exception;

    /**
     * Click on Send Reminder on money Requested table
     *
     * @throws Exception
     */
    void clickOnSendReminderOnMoneyRequestedTable() throws Exception;

    /**
     * Click on Send Reminder banner error
     *
     * @throws Exception
     */
    void verifyRequestMoneySendReminderError() throws Exception;

    /**
     * Click on Send Reminder banner error
     *
     * @throws Exception
     */
    void verifyRequestMoneySendReminderSnackbar() throws Exception;

    /**
     * Click on Send Reminder Button on the banner
     *
     * @throws Exception
     */
    void clickSendReminderOnBanner() throws Exception;

    /**
     * Click on Send Reminder Button on the Details Page
     *
     * @throws Exception
     */
    void clickOnSendReminderDetailsPage() throws Exception;

    /**
     * Click on Cancel Button on the Details Page
     *
     * @throws Exception
     */
    void clickOnCancelDetailsPage() throws Exception;

    /**
     * Verify Cancel Money Request TakeOver
     *
     * @throws Exception
     */
    void verifyCancelMoneyRequestTakeOver() throws Exception;

    /**
     * Click Exit on Cancel Money Request TakeOver
     *
     * @throws Exception
     */
    void clickExitOnCancelMoneyRequestTakeOver() throws Exception;

    /**
     * Click Cancel Request on Cancel Money Request TakeOver
     *
     * @throws Exception
     */
    void clickOnCancelRequestOnTakeOver() throws Exception;

    /**
     * Click Cancel on Money Request Table
     *
     * @throws Exception
     */
    void clickOnCancelOnMoneyRequestedTable() throws Exception;

}

//Created by Vivek Gupta - 10th Nov 2021
package com.quantum.interfaces;

import com.quantum.steps.ui.globals.freddy.Table;
import org.openqa.selenium.By;

public interface MoneyYouReceivedInterface {

    /**
     * Click on Money You Received Tab
     */
    void clickOnMoneyYouReceivedTab() throws Exception;

    /**
     * Verify Columns on Money You Received Table
     */
    void verifyColumnsMoneyYouReceivedTable() throws Exception;

    /**
     * Verify Default Sorting on Money You Received Table
     */
    void verifyDefaultSortingForMoneyYouReceivedTable() throws Exception;

    /**
     * Search the Money You Received in session Details on the Table
     */
    void searchAndVerifyDetailsOnMoneyReceived() throws Exception;

    /**
     * Click on Contact Link and verify the confirmation number
     *
     * @param t                     - Table Object
     * @param rowNumberToClick      - Row Number to open
     * @param emtConfirmationNumber - Confirmation Number
     * @param detailsPage           - Details Page Xpath
     */
    boolean clickOnContactAndCheckConfirmationNumberOnDetails(Table t, int rowNumberToClick, String emtConfirmationNumber, By detailsPage) throws Exception;

    /**
     * Click on E-Transfer History Bread Crumb link
     */
    void clickOnETransferHistoryBreadCrumbLink() throws Exception;

}

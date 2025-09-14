//Created by Vivek Gupta - 16th Nov 2021
package com.quantum.interfaces;

public interface ManageContactsInterface {

    /**
     * Click on Manage Contacts TAB
     *
     * @throws Exception
     */
    void clickOnManageContactsTab() throws Exception;

    /**
     * Verify columns on Manage Contacts Table
     *
     * @throws Exception
     */
    void verifyColumnsManageContactsTable() throws Exception;

    /**
     * Verify Default sorting on Manage Contacts Table
     *
     * @throws Exception
     */
    void verifyDefaultSortingForManageContactsTable() throws Exception;

    /**
     * Search and Click on DETAILS on Manage Contacts Table
     *
     * @throws Exception
     */
    void searchAndClickOnDetailsForAContact() throws Exception;

    /**
     * Verify Contacts DETAILS Page
     *
     * @throws Exception
     */
    void verifyContactDetailsPage() throws Exception;


    /**
     * Verify Contacts List on Manage Contacts Table
     *
     * @throws Exception
     */
    void verifyContactsOnManageContactsTable() throws Exception;

    /**
     * Click on Add Contact Button
     *
     * @throws Exception
     */
    void clickOnAddContactButton() throws Exception;

    /**
     * Click on Delete Contact Button on Details Page
     *
     * @throws Exception
     */
    void clickOnDeleteContactButtonOnDetailsPage() throws Exception;

    /**
     * Click on Delete Button on Confirmation Banner
     *
     * @param contactEmail
     * @throws Exception
     */
    void clickOnDeleteButtonOnBanner(String contactEmail) throws Exception;

    /**
     * Check that a contact is not present on the table
     *
     * @throws Exception
     */
    void checkTableForDeletedContact() throws Exception;

    /**
     * Click on Manage Contacts Bread Crumb Link
     *
     * @throws Exception
     */
    void clickOnManageContactsBreadCrumbLink() throws Exception;

    /**
     * Click on Keep Button on Confirmation Banner
     *
     * @throws Exception
     */
    void clickOnKeepButtonOnBanner() throws Exception;

    /**
     * Click on Edit Contact Button on Details Page
     *
     * @throws Exception
     */
    void clickOnEditContactButtonOnDetailsPage() throws Exception;

}

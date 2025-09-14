//Created by Vivek Gupta - 12th Oct 2021
package com.quantum.interfaces;

public interface ManagePayeesInterface {

    /**
     * Click on Manage Payees Tab and Check Header
     */
    void clickOnManagePayeesTab() throws Exception;

    /**
     * Verify the Column Name for Manage Payee Table
     */
    void verifyColumnsManagePayeeTable() throws Exception;

    /**
     * Verify Default Sorting for Manage Payee Table
     */
    void verifyDefaultSortingForManagePayeeTable() throws Exception;

    /**
     * Click on ADD Payee Button on Manage Payee Table
     */
    void clickOnAddPayeeButtonOnManagePayee() throws Exception;

    /**
     * Search for a Payee on Manage Payee Table
     *
     * @param payeeNickName
     * @param payeeAccountNumber
     */
    void searchPayeeOnManagePayeeTable(String payeeNickName, String payeeAccountNumber) throws Exception;

    /**
     * Verify All Payee from API are shown on Manage Payee Table
     */
    void verifyPayeesOnManagePayee() throws Exception;

    /**
     * Search and Click on Details for Payee
     *
     * @param payeeNickName
     * @param payeeAccountNumber
     */
    void searchAndClickOnDetailsForPayee(String payeeNickName, String payeeAccountNumber) throws Exception;

    /**
     * Verify EDIT Payee Screen
     *
     * @param payeeName
     * @param payeeNickName
     * @param payeeAccountNumber
     */
    void verifyEditPayeeScreen(String payeeName, String payeeNickName, String payeeAccountNumber) throws Exception;

    /**
     * Clear Account Number Input
     */
    void clearAccountNumberInput() throws Exception;

    /**
     * Clear Account Number Input
     */
    void clearNickNameInput() throws Exception;

    /**
     * Enter Payee Nick Name - EDIT Screen
     */
    void enterEditPayeeNickName(String payeeAccountNumber, String payeeNickName) throws Exception;

    /**
     * Click on Update Payee Screen
     */
    void clickOnUpdatePayee() throws Exception;

    /**
     * Verify Mandatory Account Number Inline Error
     */
    void verifyMandatoryAccountNumberInLineError() throws Exception;

    /**
     * Verify Invalid Account Number Error
     */
    void verifyInvalidAccountNumberInLineError() throws Exception;

    /**
     * Enter Payee Account Number on EDIT Screen
     */
    void enterPayeeAccountNumberOnEditPayee(String accountNumber, boolean maskedPayee) throws Exception;

    /**
     * Verify Snack Bar Alert
     */
    void verifySnackBarAlert() throws Exception;

    /**
     * Verify Nothing Changed Retry Banner Alert
     */
    void verifyNothingChangedErrorBannerAlert() throws Exception;

    /**
     * Click on Delete on Payee Details Page
     */
    void clickOnDeleteButtonForPayee() throws Exception;

    /**
     * Verify Delete Payee Banner
     */
    void verifyDeletePayeeBanner() throws Exception;

    /**
     * Click on KEEP on Delete Payee Banner
     */
    void clickOnKeepPayeeButton() throws Exception;

    /**
     * Click on DELETE on Delete Payee Banner
     *
     * @param payeeAccountNumber
     */
    void clickOnDeletePayeeButton(String payeeAccountNumber) throws Exception;

    /**
     * Verify DELETED payee is not seen on Manage Payee Table
     *
     * @param payeeNickName
     * @param payeeAccountNumber
     */
    void verifyDeletedPayeeNotOnManagePayeeTable(String payeeNickName, String payeeAccountNumber) throws Exception;

    /**
     * Verify Duplicate Payee NickName Error Banner
     */
    void verifyDuplicatePayeeNickNameErrorBannerAlert() throws Exception;

    /**
     * Enter Duplicate Payee NickName
     *
     * @param existingPayeeNickName
     */
    void enterDuplicatePayeeNickName(String existingPayeeNickName) throws Exception;

    /**
     * Verify Payee Details Screen
     *
     * @param payeeName
     * @param payeeNickName
     * @param payeeAccountNumber
     */
    void verifyPayeeDetailsScreen(String payeeName, String payeeNickName, String payeeAccountNumber) throws Exception;

    /**
     * Click on EDIT on Payee Details Page
     */
    void clickOnEditPayee() throws Exception;

    /**
     * Click on 'Payee Details' BreadCrumb on Payee Details Page
     */
    void clickOnPayeeDetailsBreadCrumb() throws Exception;

    /**
     * Add Payee Object
     */
    void addPayeeObject() throws Exception;

    /**
     * Update Edit Payee account Number
     *
     * @param oldAccountNumber
     * @param accountNumber
     * @param maskedPayee
     * @throws Exception
     */
    void updateEditPayeeAccountNumber(String oldAccountNumber, String accountNumber, boolean maskedPayee) throws Exception;

    /**
     * Verify Duplicate Payee Error Banner
     *
     * @throws Exception
     */
    void verifyDuplicatePayeeErrorBannerAlert() throws Exception;

    /**
     * Verify Manage Payee Tab
     *
     * @throws Exception
     */
    void verifyManagePayeeTab() throws Exception;
}

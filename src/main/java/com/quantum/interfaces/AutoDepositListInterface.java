package com.quantum.interfaces;

import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.Map;

public interface AutoDepositListInterface {

    /**
     * Wait for More Menu to load. We wait for customer profile link details to show up
     *
     * @throws Exception
     */
    void waitForManageAutoDepositListScreen() throws Exception;

    /**
     * Verify the Empty AD Registration screen for all text and content on screen. We do not verify Icon images.
     *
     * @throws Exception
     */
    void verifyEmptyAutoDepositList() throws Exception;

    /**
     * Verify the Empty AD Registration screen and Interact with screen by selecting +, Register Now button and navigating back from
     * AD Registration form
     *
     * @throws Exception
     */
    void verifyEmptyADRegistrationScreenAndInteraction() throws Exception;

    /**
     * Select 'Register Now' button
     *
     * @throws Exception
     */
    void selectRegisterADButton() throws Exception;

    /**
     * Select + button
     *
     * @throws Exception
     */
    void selectPlusButtonToRegister() throws Exception;

    /**
     * Select + button and trigger max registrations error
     *
     * @throws Exception
     */
    void selectPlusButtonAndTriggerMaxRegistrationsError() throws Exception;


    /**
     * Check if Empty AD Registration screen is shown
     *
     * @return true if Empty AD registration screen, else false
     * @throws Exception
     */
    boolean isAutoDepositRegistrationListEmpty() throws Exception;

    /**
     * Verify that Pending Auto Deposit Registrations are available in list
     *
     * @throws Exception
     */
    void verifyPendingAutoDepositRegistrationAvailableInList() throws Exception;

    /**
     * Delete all pending auto deposit registrations
     *
     * @throws Exception
     */
    void deleteAllAutoDepositRegistration() throws Exception;

    /**
     * To get Auto Deposit Registration elements
     *
     * @return List of auto deposit registrations
     * @throws Exception
     */
    List<WebElement> getAllAutoDepositRegistrations() throws Exception;

    /**
     * Verify columns on Manage AutoDeposit Table
     *
     * @throws Exception
     */
    void verifyColumnsManageAutoDepositTable() throws Exception;

    /**
     * Verify Default Sorting on Manage AutoDeposit Table
     *
     * @throws Exception
     */
    void verifyDefaultSortingForManageAutoDepositTable() throws Exception;

    /**
     * Search Record on Manage AutoDeposit Table
     *
     * @param email
     * @param accountNumber
     * @param accountName
     * @param status
     * @throws Exception
     */
    void searchAutoDepositRowDataAndClickOnDetails(String email, String accountName, String accountNumber, String status) throws Exception;

    /**
     * Verify Auto Deposit Details Page
     *
     * @param email
     * @param accountNumber
     * @param accountName
     * @param status
     * @throws Exception
     */
    void verifyAutoDepositDetails(String email, String accountName, String accountNumber, String status) throws Exception;

    /**
     * Search Record and Verify All existing AutoDeposit records on Manage AutoDeposit Table
     *
     * @throws Exception
     */
    void searchAndVerifyAllAutoDepositDetails() throws Exception;

    /**
     * Search Record and Verify AutoDeposit record on Manage AutoDeposit Table
     *
     * @throws Exception
     */
    void searchAndVerifyAutoDepositDetails(Map autoDepositRegistration) throws Exception;

    /**
     * Click on Add Email Button on Manage AD Tab
     *
     * @throws Exception
     */
    void clickOnAddEmailButton() throws Exception;

    /**
     * Verify the new Auto Deposit created in session is seen on Auto Deposit List
     *
     * @throws Exception
     */
    void verifyPendingADForSessionOnAutoDepositList() throws Exception;

    /**
     * Click on Delete Button on the Details Page
     *
     * @throws Exception
     */
    void clickOnDeleteButton() throws Exception;

    /**
     * Verify Auto Deposit Delete Banner Details
     *
     * @throws Exception
     */
    void verifyAutoDepositDeleteBanner() throws Exception;

    /**
     * Click on Delete Button on the Banner
     *
     * @throws Exception
     */
    void clickOnDeleteButtonOnBanner() throws Exception;

    /**
     * Verify Deleted AD in current session is not seen on AutoDeposit List
     *
     * @throws Exception
     */
    void verifyDeletedADNotSeenOnAutoDepositList() throws Exception;

    /**
     * Search for a registered AD on AutoDeposit List and click on Details
     *
     * @throws Exception
     */
    void searchRegisteredAutoDepositClickOnDetails() throws Exception;

    /**
     * Click on EDIT Button on the Details Page
     *
     * @throws Exception
     */
    void clickOnEDITButton() throws Exception;

    /**
     * Click on Manage Auto Deposit BreadCrumb on the Details Page
     *
     * @throws Exception
     */
    void clickOnManageADBreadCrumb() throws Exception;

    /**
     * Verify Edited AD in Session on Manage AutoDeposit Table
     *
     * @throws Exception
     */
    void verifyEditedADForSessionOnAutoDepositList() throws Exception;

    /**
     * Click on Keep Button on the Banner
     *
     * @throws Exception
     */
    void clickOnKeepButtonOnBanner() throws Exception;

    /**
     * Verify No Account To credit Auto Deposit Table Empty State
     *
     * @throws Exception
     */
    void verifyNoAccountEmptyStateAutoDepositTable() throws Exception;

    /**
     * Verify No Account To credit Auto Deposit Table Empty State
     *
     * @throws Exception
     */
    void verifyNoAccountToCreditErrorBannerOnManageAD() throws Exception;

    void verifyAutoDepositAlreadyRemovedErr() throws Exception;

}

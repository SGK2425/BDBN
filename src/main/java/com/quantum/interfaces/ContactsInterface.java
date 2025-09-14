//Created by Roland Castelino - 18th March 2020
package com.quantum.interfaces;

import java.util.List;

public interface ContactsInterface {

    /**
     * Add a new contact, select and navigate back to EMT screen
     * @throws Exception
     */
    void addRandomNewContactFromListScreen() throws Exception;

    /**
     * Verify Add New Contact screen and enter details
     * @throws Exception
     */
    void verifyAddNewContactScreenAndEnterDetails() throws Exception;

    /**
     * Enter contact details on Add a new contact screen
     * @param name  - Name to add
     * @param emailId - email ID to add
     * @param phone - phone number sms to add
     * @throws Exception
     */
    void enterContactDetails(String name, String emailId, String phone, boolean isEN) throws Exception;

    /**
     * Add contact on add a new contact screen and wait for EMT screen to load
     * @throws Exception
     */
    void addContact() throws Exception;

    /**
     * Save contact on add a new contact screen and wait for EMT screen to load
     * @throws Exception
     */
    void saveContact() throws Exception;

    /**
     * wait for new Contacts add screen to load
     * @throws Exception
     */
    void waitForAddNewContactScreenToLoad() throws Exception;

    /**
     * wait for contacts screen to load
     */
    void waitForContactScreenLoad() throws Exception;

    /**
     * wait for manage your contacts screen to load
     */
    void waitForManageYourContactScreenLoad() throws Exception;

    /**
     * Wait for Edit Contact form to load
     * @throws Exception
     */
    void waitForEditContactScreenToLoad() throws Exception;

    /**
     * To select a contact from the list by name
     * @param contact - String contact full name / partial name / email id
     * @throws Exception
     */
    void selectContactByName(String contact) throws Exception;

    /**
     * To select a Contact Randomly from Request Money Contact List
     * @throws Exception
     */
    void selectRandomContact() throws Exception;

    /**
     * Select a contact by Index
     * @param index is >=1 . Should be less than total available contacts, else will throw exception
     * @throws Exception
     */
    void selectContactByIndex(int index) throws Exception;

    /**
     * Get the contacts list
     * @return String List of contacts
     * @throws Exception
     */
    List<String> getContactsList() throws Exception;

    /**
     * verify Contacts are loaded successfully
     * @throws Exception
     */
    void verifyContactScreen() throws Exception;

    /**
     * Verify Manage your contacts list screen
     * @throws Exception
     */
    void verifyManageContactListScreen() throws Exception;

    /**
     * Verify Add New Contact Screen
     * @throws Exception
     */
    void verifyAddNewContactScreen() throws Exception;

    /**
     * Wait for Add Contacts Confirmation screen load load
     * @throws Exception
     */
    void waitForConfirmationScreenToLoad() throws Exception;

    /**
     * Verify Add Contacts Confirmation screen
     * @throws Exception
     */
    void verifyAddContactsConfirmationScreen() throws Exception;

    /**
     * Navigate to Send Money form from Add Contact Confirmation screen
     * @throws Exception
     */
    void navigateToSendMoneyForm() throws Exception;

    /**
     * Navigate to Request Money form from Add Contact Confirmation screen
     * @throws Exception
     */
    void navigateToRequestMoneyForm() throws Exception;

    /**
     * Dismiss add contact confirmation screen
     * @throws Exception
     */
    void dismissAddContactConfirmationScreen() throws Exception;

    /**
     * Edit Contact from Send Money or Request Money forms
     * @throws Exception
     */
    void editContactFromEMTForms() throws Exception;

    /**
     * Verify New Contact matches in Send Money Form
     * @throws Exception
     */
    void verifyNewContactMatchesInEMTForm() throws Exception;

    /**
     * Verify contact is available in Contact List
     * @throws Exception
     */
    void verifyContactExistsInContactList() throws Exception;

    /**
     * Wait for Contacts Details screen to load
     * @throws Exception
     */
    void waitForContactDetailsScreen() throws Exception;

    /**
     * Verify Contacts Details screen
     * @throws Exception
     */
    void verifyContactsDetailsScreen() throws Exception;

    /**
     * Edit Contact from Details Screen with Fake Data
     * @throws Exception
     */
    void editContactFromDetailScreen() throws Exception;

    /**
     * Delete Contact from Details Screen
     * @throws Exception
     */
    void deleteContactFromDetailsScreen() throws Exception;

    /**
     * Select Add Contact button
     * @throws Exception
     */
    void selectAddContactButton() throws Exception;
}

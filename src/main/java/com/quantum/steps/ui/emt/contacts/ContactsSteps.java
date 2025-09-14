/**
 * Contacts / Recipients related test step methods to be defined in here. Created by Roland Castelino - 18th March 2020
 */
package com.quantum.steps.ui.emt.contacts;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.chs.emt.recipient.CHS_Recipient;
import cucumber.api.java.en.Then;
import org.json.simple.JSONObject;

import java.util.List;

public class ContactsSteps extends PageObject_Base {

    /**
     * Add a new contact, select and navigate back to EMT screen
     * @throws Exception
     */
    @QAFTestStep
    @Then("Add a new random EMT Contact")
    public void addRandomNewContact() throws Exception {
        Logger.logStep("Add a new EMT Contact / Recipient");
        contacts.addRandomNewContactFromListScreen();
    }

    /**
     * Verify Add a New Contact screen and enter Contact details
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Add a New Contact screen and enter Contact details, check inline errors")
    public void verifyAddNewContactScreenAndEnterDetails() throws Exception {
        Logger.logStep("Verify Add a new Contact Screen and enter Contact Details and check Inline Errors");
        contacts.verifyAddNewContactScreenAndEnterDetails();
    }

    /**
     * Select Add New Contact with assumption that contact details are already entered.
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select Add Contact and wait for next screen")
    public void addContact() throws Exception {
        Logger.logStep("Select Add Contact and wait for next screen");
        contacts.addContact();
    }

    /**
     * Verify Add contact confirmation screen and navigate to Send Money Form
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Add Contacts Success confirmation screen and navigate to Send Money Form")
    public void verifyConfirmationScreenAndNavigateToSendMoneyForm() throws Exception {
        Logger.logStep("Verify adding a new EMT Contact / Recipient");
        contacts.verifyAddContactsConfirmationScreen();
        contacts.navigateToSendMoneyForm();
    }

    /**
     * Verify if Contact matches in send money / request money forms
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Contact matches in EMT forms")
    public void verifyContactMatchesInEMTForm() throws Exception {
        Logger.logStep("Verify if contact just added matches with Send Money / Request Money forms");
        contacts.verifyNewContactMatchesInEMTForm();
    }


    /**
     * To select a contact from the list by name
     * @param contact - String contact full name / partial name / email id
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select contact by Name \"(.+)\" from Request Money Contacts list")
    public void selectContactByName(String contact) throws Exception {
        Logger.logAction(String.format("Select a Contact by name '%s' from respective transaction type (RM/SM)", contact));
        contacts.selectContactByName(contact);
    }

    /**
     * To select a contact from the list by name
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select Contact by Name in Contacts List")
    public void selectContactInListByName() throws Exception {
        String contact = emtContacts.getContactName();
        Logger.logAction(String.format("Select a Contact by name '%s' from in list", contact));
        contacts.selectContactByName(contact);
    }

    /**
     * To select a Contact Randomly from Request Money Contact List
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select a Random Contact from Request Money Contacts list")
    public void selectRandomContact() throws Exception {
        Logger.logAction("Select a Random Contact");
        contacts.selectRandomContact();
    }

    /**
     * Select a contact by Index
     * @param index is >=1 . Should be less than total available contacts, else will throw exception
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select a Contact by Index \"(\\d+)\"")
    public void selectContactByIndex(int index) throws Exception {
        Logger.logAction(String.format("Select a Contact by index: %d and emt Type: %s", index, eTransfer.getEMTTransactionType()));
        contacts.selectContactByIndex(index);
    }

    /**
     * verify Contacts are loaded successfully
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Contact Screen Content")
    public void verifyContactScreen() throws Exception {
        Logger.logStep("Verify Contact Screen is loaded and Text is verified");
        contacts.verifyContactScreen();
    }

    /**
     * Verify Manage your contacts screen
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Manage your contacts list screen")
    public void verifyForManageContactScreen() throws Exception {
        Logger.logStep("Verify Manage your contacts list screen is loaded and screen verified.");
        contacts.verifyManageContactListScreen();
    }

    /**
     * Edit Contact from Send Money or Request Money forms
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Edit Contact from Send or Request Money form and enter Contact details")
    public void editContactFromEMTForms() throws Exception {
        Logger.logStep("Verify Manage your contacts list screen is loaded and screen verified.");
        contacts.editContactFromEMTForms();
    }

    /**
     * Edit Contact from Send Money or Request Money forms
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Edit Contact from Contact Details screen and enter Contact details")
    public void editContactFromDetailScreen() throws Exception {
        Logger.logStep("Edit and Save contact from Details screen");
        contacts.editContactFromDetailScreen();
    }

    /**
     * Edit Contact from Send Money or Request Money forms
     * @throws Exception
     */
    @QAFTestStep
    @Then("Save Contact and wait for next screen")
    public void saveContact() throws Exception {
        Logger.logStep("Save Contact and wait for next screen");
        contacts.saveContact();
    }

    /**
     * Navigate back from EMT Form or Contact Detail and verify contact exists in list
     * @throws Exception
     */
    @QAFTestStep
    @Then("Navigate Back and verify contact exists in Contacts List")
    public void navigateBackToVerifyContactInChooseContactList() throws Exception {
        Logger.logStep("Navigate Back and verify contact exists Contact Lorm");
        common.selectBack();
        contacts.verifyContactExistsInContactList();
    }

    /**
     * Verify Manage your contacts screen
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Contact Details Screen")
    public void verifyContactsDetailsScreen() throws Exception {
        Logger.logStep("Verify Contact Details Screen");
        contacts.verifyContactsDetailsScreen();
    }

    /**
     * Delete Contact from Details screen
     * @throws Exception
     */
    @QAFTestStep
    @Then("Delete Contact from Details Screen")
    public void deleteContactFromDetailsScreen() throws Exception {
        Logger.logStep("Delete Contact from Details screen");
        contacts.deleteContactFromDetailsScreen();
    }

    /**
     * Delete All Contacts from Contacts List. Also verifies list screen after contact deletion
     * @throws Exception
     */
    @QAFTestStep
    @Then("Delete all Newly added Contacts")
    public void deleteAllNewlyAddedContacts() throws Exception {
        Logger.logStep("Delete all newly added contacts");

        // get list of individual contacts added in data object
        List<JSONObject> contactsList = emtContacts.getAddedStatusTransactions();
        Logger.logComment(String.format("Contacts to delete: %s", contactsList));

        // iterate list of newly added contacts in data object
        for (JSONObject contact : contactsList) {

            // Set current contact in data object
            emtContacts.setContactName(contact.get(emtContacts.getNameKey()).toString());
            emtContacts.setContactEmail(contact.get(emtContacts.getEmailKey()).toString());
            emtContacts.setContactPhone(contact.get(emtContacts.getPhoneKey()).toString());
            emtContacts.setContactLanguage(contact.get(emtContacts.getLanguageKey()).toString());

            // select current contact from data object
            selectContactInListByName();

            // initiate delete contact
            deleteContactFromDetailsScreen();
        }
    }

    /**
     * Delete Contacts added in execution via API. Use only for fallback or teardown.
     * @throws Exception
     */
    @QAFTestStep
    @Then("CHS - EMT: TearDown: Delete all contacts added during execution")
    public void deleteAllNewlyAddedContactsViaAPI() throws Exception {
        Logger.logStep("API - Delete all newly added contacts");

        // get list of individual contacts added in data object
        List<JSONObject> contactsList = emtContacts.getAddedStatusTransactions();
        Logger.logComment(String.format("Contacts to delete via API: %s", contactsList));

        // iterate list of newly added contacts in data object
        for (JSONObject contact : contactsList) {

            // Set current contact in data object
            emtContacts.setContactName(contact.get(emtContacts.getNameKey()).toString());
            emtContacts.setContactEmail(contact.get(emtContacts.getEmailKey()).toString());
            emtContacts.setContactPhone(contact.get(emtContacts.getPhoneKey()).toString());
            emtContacts.setContactLanguage(contact.get(emtContacts.getLanguageKey()).toString());

            // Delete contact via API
            CHS_Recipient.deleteRecipientByName(emtContacts.getContactName());

            // remove contact from data object
            emtContacts.deleteContactByName(emtContacts.getContactName());
        }
    }
}

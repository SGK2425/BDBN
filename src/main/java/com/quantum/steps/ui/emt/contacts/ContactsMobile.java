/**
 * Contacts / Recipients related mobile methods to be defined in here. Created by Roland Castelino - 18th March 2020
 */
package com.quantum.steps.ui.emt.contacts;

import com.quantum.locale.LocaleBase;
import com.quantum.locale.LocaleMobile;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.ui.common.CommonFunctionsMobile;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ContactsMobile extends ContactsBase {

    private String contactLabelText;

    public static String chooseYourContact = LocaleMobile.Contacts.chooseYourContact;

    private String emailAddressLabel="Email address";
    private String nameLabel = "name";
    private String langLabelEN = "English";
    private String langLabelFR = "French";

    //Locators
    public static String chooseYourContactLocator  = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, chooseYourContact);
    public static String addNewContactLabelLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, LocaleMobile.Contacts.addContact);
    public static String addNewContactButtonLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, LocaleMobile.Contacts.addNewContactButton1);
    private static String manageYourContactTitleLocator = String.format("//*[contains(%s, '%s')]", CommonFunctionsMobile.idType, LocaleMobile.Contacts.manageYourContactsTitle);

    private static String contactInfoTitleLocator = String.format("//*[contains(%s, '%s')]", CommonFunctionsMobile.idType, LocaleMobile.Contacts.contactInfo);
    private static String notificationLangTitleLocator = String.format("//*[contains(%s, '%s')]", CommonFunctionsMobile.idType, LocaleMobile.Contacts.notificationLangTitle);
    private static String notificationLangInfoLocator = String.format("//*[contains(%s, '%s')]", CommonFunctionsMobile.idType, LocaleMobile.Contacts.langInfo);
    private static String addContactButtonLocator = String.format("//*[contains(%s, '%s')]", CommonFunctionsMobile.idType, LocaleMobile.Contacts.addContactBtn.toLowerCase());
    private static String confirmationMessageLocator = String.format("//*[contains(%s, '%s')]", CommonFunctionsMobile.idType, LocaleMobile.Contacts.confirmationMessage);
    private static String confirmationTextLocator = String.format("//*[contains(%s, '%s')]", CommonFunctionsMobile.idType, LocaleMobile.Contacts.confirmationText);

    private static String sendMoneyButtonLocator = String.format("//*[contains(%s, '%s')]", CommonFunctionsMobile.idType, LocaleMobile.Contacts.sendMoneyBtn.toLowerCase());
    private static String requestMoneyButtonLocator = String.format("//*[contains(%s, '%s')]", CommonFunctionsMobile.idType, LocaleMobile.Contacts.requestMoneyBtn.toLowerCase());

    private static String editFormButtonLocator = String.format("//*[contains(%s, '%s')]", CommonFunctionsMobile.idType, LocaleMobile.Contacts.editFormBtn.toLowerCase());
    private static String editTitleLocator = String.format("//*[contains(%s, '%s')]", CommonFunctionsMobile.idType, LocaleMobile.Contacts.editContactTitle);
    private static String saveContactButtonLocator = String.format("//*[contains(%s, '%s')]", CommonFunctionsMobile.idType, LocaleMobile.Contacts.saveContactBtn.toLowerCase());
    private static String contactDetailTitleLocator = String.format("//*[contains(%s, '%s')]", CommonFunctionsMobile.idType, LocaleMobile.Contacts.contactDetailTitle);

    private static String detailsNameValueLocator = String.format("(//*[contains(%s, '%s')]/following-sibling::*)[1]", CommonFunctionsMobile.idType, LocaleMobile.Contacts.nameLabel);
    private static String detailsEmailValueLocator = String.format("(//*[contains(%s, '%s')]/following-sibling::*)[1]", CommonFunctionsMobile.idType, LocaleMobile.Contacts.emailLabel);
    private static String detailsLangValueLocator = String.format("//*[contains(%s, '%s')]", CommonFunctionsMobile.idType, (LocaleMobile.isEnglish() ? LocaleMobile.Contacts.langEnglish : LocaleMobile.Contacts.langFrench));
    private static String editContactButtonLocator = String.format("//*[contains(%s, '%s')]", CommonFunctionsMobile.idType, LocaleMobile.Contacts.editContactBtn.toLowerCase());
    private static String deleteContactButtonLocator = String.format("//*[contains(%s, '%s')]", CommonFunctionsMobile.idType, LocaleMobile.Contacts.deleteContactBtn.toLowerCase());

    @Override
    public void addRandomNewContactFromListScreen() throws Exception {
        String emailId, name;
        verifyContactScreen();
        selectButtonToAddNewContact();
        name = generateRandomString(5);
        emailId = generateRandomString(5) + "@" + generateRandomString(4) + ".com";
        enterContactDetails(name, emailId, "NA", true);
        saveContact();

        // Mark status as Invalid email since the random email is going to generate the Invalid email status with INTERAC
        setEMTContactDetails(name, emailId, LocaleMobile.EMTHistory.statusInvalidEmail);
    }

    @Override
    public void verifyAddNewContactScreenAndEnterDetails() throws Exception {
        selectButtonByName(LocaleMobile.Contacts.addNewContactButton1);
        verifyAddNewContactScreen();

        enterFakeContactDetails();
    }

    @Override
    public void enterContactDetails(String name, String email, String phone, boolean isEN) throws Exception {
        Logger.logAction(String.format("Enter Contact Details name '%s', email '%s', phone, '%s', language Eng '%s'", name, email, phone, isEN));
        enterTextByLabel(LocaleMobile.Contacts.nameLabel, name, 1);
        enterTextByLabel(LocaleMobile.Contacts.emailLabel, email, 1);
        if(LocaleMobile.isEnglish()){
            clickButtonByLabel(langLabelEN);
        } else {
            clickButtonByLabel(langLabelFR);
        }

        // Set contacts data
        emtContacts.resetAll();
        emtContacts.setContactName(name);
        emtContacts.setContactEmail(email);
        emtContacts.setContactPhone(phone);
        if (isEN) {
            emtContacts.setContactLanguage(LocaleMobile.Contacts.langEnglish);
        } else {
            emtContacts.setContactLanguage(LocaleMobile.Contacts.langFrench);
        }
    }

    @Override
    public void addContact() throws Exception {
        clickElementByXPath(addContactButtonLocator);
        common.waitForLoadingIndicatorToDisappear();

        // Confirmation screen shown only when contact added via Manage Contacts
        if (eTransfer.isManageContacts()) {
            waitForConfirmationScreenToLoad();
        }
        // Add contact to contacts data object
        emtContacts.addContactToDataObject();
    }

    @Override
    public void saveContact() throws Exception {
        Logger.logAction("Save contact on add a new contact screen");
        clickElementByXPath(saveContactButtonLocator);
        common.waitForLoadingIndicatorToDisappear();

        // update the contact details in data object
        emtContacts.updateContactDetails(emtContacts.getLastContactIndex());

        // for EMT forms, verify if saved contact matches in form, else wait for Contact Details screen
        if (eTransfer.isMoneyTransfer() || eTransfer.isMoneyRequest()) {
            common.waitForLoadingIndicatorToDisappear();
            eTransfer.waitForEMTScreenToLoad();
            verifyNewContactMatchesInEMTForm();
        } else {
            waitForContactDetailsScreen();
        }
    }

    @Override
    public void waitForAddNewContactScreenToLoad() throws Exception {
        Logger.logAction("Wait for Add a new contact screen to load");
        waitForElementToLoadByLocator(addNewContactLabelLocator);
    }

    @Override
    public void waitForContactScreenLoad() throws Exception {
        waitForElementToLoadByLocator(CommonFunctionsMobile.chooseContactLocator);
    }

    @Override
    public void waitForManageYourContactScreenLoad() throws Exception {
        waitForElementToLoadByLocator(manageYourContactTitleLocator, AutomationData.WAIT_TIME_20_MS);
        waitForContactsToLoad();
    }

    @Override
    public void waitForEditContactScreenToLoad() throws Exception {
        waitForElementToLoadByLocator(editTitleLocator, AutomationData.WAIT_TIME_5_MS);
    }

    @Override
    public void selectContactByName(String contactName) throws Exception {
        // Get contact email
        String contactEmailLocator = String.format("//*[contains(%s, '%s')]", CommonFunctionsMobile.idType, contactName);
        String[] contactDetails = getElementTextByXPath(contactEmailLocator).split(" ");
        String contactEmail = contactDetails[contactDetails.length - 1];

        // Select contact by name
        selectButtonByName(contactName);

        // Wait for screen after selecting contact and set data objects
        if(eTransfer.isMoneyRequest()) {
            moneyRequest.setContactName(contactName);
            moneyRequest.setContactEmail(contactEmail);
            eTransfer.waitForEMTScreenToLoad();
        } else if(eTransfer.isMoneyTransfer()) {
            moneyTransfer.setContactName(contactName);
            moneyTransfer.setContactEmail(contactEmail);
            eTransfer.waitForEMTScreenToLoad();
        } else if (eTransfer.isManageContacts()) {
            waitForContactDetailsScreen();
        }
        //TODO: update the contact object setters for SMS / phone in future
        emtContacts.setContactName(contactName);
        emtContacts.setContactEmail(contactEmail);
        emtContacts.setContactLanguage(LocaleBase.isEnglish() ? LocaleMobile.Contacts.langEnglish : LocaleMobile.Contacts.langFrench);
    }

    @Override
    public void selectRandomContact() throws Exception {
        List<String> contactsList = getContactsList();
        // generating a random index to select contact
        Random randomContactIndex = new Random();
        String contact = contactsList.get(randomContactIndex.nextInt(contactsList.size()));
        selectContactByName(contact);
    }

    @Override
    public void selectContactByIndex(int index) throws Exception {
        waitForContactScreenLoad();
        waitForContactsToLoad();
        List<String> contactsList = getContactsList();
        String contact;
        // User input is 1,2,3... and real index is 0,1,2...
        if (index == 0) {
            index = index + 1;
        }
        // Checking if the index is greater than available contacts in list
        if (index > contactsList.size()) {
            throw new Exception(String.format("Index %d is greater than total available contacts %d", index, contactsList.size()));
        }
        // Index in parameter will be > 1. E.g index = 1,2,3.... However, real index = 0,1,2...
        index = index - 1;
        contact = contactsList.get(index);
        selectContactByName(contact);
    }

    /**
     * Wait for Contacts list to populate / load
     * @throws Exception
     */
    private void waitForContactsToLoad() throws Exception {
        Logger.logAction("Waiting for Contacts list to populate");
        int listSize = 0;
        int retries = 0;

        // loop until list has at least 1 item
        while (!(listSize >= 1)) {
            listSize = getContactsList().size();
            Logger.logComment(String.format("Found '%s' contacts", listSize));

            // break loop after 3 tries
            if (retries > AutomationData.RE_TRY_5) {
                throw new Exception("Waited for Contacts List to load but we did not get any contacts in list");
            }
            retries++;
        }
    }

    @Override
    public List<String> getContactsList() throws Exception {
        List<WebElement> allButtonElements = findElementsByClassName(CommonFunctionsMobile.buttonClassLocator);
        Logger.logComment(String.format("Total number of class elements: %s = %d", CommonFunctionsMobile.buttonClassLocator, allButtonElements.size()));
        List<String> contactsList = new ArrayList<>();
        // Only have Buttons that are actual contacts in the list. All contacts have email with '@' character
        for (WebElement element : allButtonElements) {
            if (element.getText().contains("@")) {
                contactsList.add(element.getText());
            }
        }
        return contactsList;
    }

    @Override
    public void verifyContactScreen() throws Exception {
        waitForChooseContactScreenToLoad();
        waitForElementToLoadByLocator(addNewContactButtonLocator);
    }

    @Override
    public void verifyManageContactListScreen() throws Exception {
        waitForManageYourContactScreenLoad();
        waitForElementToLoadByLocator(addNewContactButtonLocator);
        waitForElementToLoadByLocator(CommonFunctionsMobile.backButtonLocator);
    }

    @Override
    public void verifyAddNewContactScreen() throws Exception {
        // wait for add new contact form to load
        waitForAddNewContactScreenToLoad();

        // verify form
        verifyAddOrEditContactForm();

        // verify inline errors
        selectButtonByName(LocaleMobile.Contacts.addContactBtn.toLowerCase());
        selectButtonByName(LocaleMobile.Contacts.addContactBtn.toLowerCase());
        List<WebElement> inlineErrors = findElementsBy(By.xpath(CommonFunctionsMobile.inlineErrorLocator));
        Assert.assertTrue(LocaleMobile.Contacts.errorEmptyNameText.contains(inlineErrors.get(0).getText()), String.format("Inline Error for empty Name does NOT match. Found '%s'", inlineErrors.get(0).getText()));
        Assert.assertTrue(LocaleMobile.Contacts.errorEmptyEmailText.contains(inlineErrors.get(1).getText()), String.format("Inline Error for empty Email does NOT match. Found '%s'", inlineErrors.get(1).getText()));
    }

    @Override
    public void waitForConfirmationScreenToLoad() throws Exception {
        waitForElementToLoadByLocator(confirmationMessageLocator);
    }

    @Override
    public void verifyAddContactsConfirmationScreen() throws Exception {
        Assert.assertTrue(getElementTextByXPath(confirmationTextLocator).contains(emtContacts.getContactName()), String.format("Contact name does NOT match - '%s'", emtContacts.getContactName()));
        Assert.assertTrue(isElementExistsOnScreenByXpath(sendMoneyButtonLocator), "Send Money Button does NOT exist");
        Assert.assertTrue(isElementExistsOnScreenByXpath(requestMoneyButtonLocator), "Request Money Button does NOT exist");
        Assert.assertTrue(isElementExistsOnScreenByXpath(CommonFunctionsMobile.allDoneButtonLocator), "Add Done Button does NOT exist");
        Assert.assertTrue(isElementExistsOnScreenByXpath(CommonFunctionsMobile.closeButtonLocator), "Close Button does NOT exist");
    }

    @Override
    public void navigateToSendMoneyForm() throws Exception {
        clickElementByXPath(sendMoneyButtonLocator);

        // set the EMT transaction type since this takes us to the Send Money Form
        eTransfer.setEMTTransactionType(LocaleMobile.EMTLanding.sendMoney);

        eTransfer.waitForEMTScreenToLoad();
        common.waitForLoadingIndicatorToDisappear();
    }

    @Override
    public void navigateToRequestMoneyForm() throws Exception {
        throw new Exception("Not yet implemented for Mobile");
    }

    @Override
    public void dismissAddContactConfirmationScreen() throws Exception {
        throw new Exception("Not yet implemented for Mobile");
    }

    @Override
    public void editContactFromEMTForms() throws Exception {
        clickElementByXPath(editFormButtonLocator);
        waitForEditContactScreenToLoad();
        verifyAddOrEditContactForm();

        enterFakeContactDetails();
    }

    @Override
    public void verifyNewContactMatchesInEMTForm() throws Exception {
        eTransfer.waitForEMTScreenToLoad();
        String contactNameLocator = String.format("//*[contains(%s, '%s')]", CommonFunctionsMobile.idType, emtContacts.getContactName());
        String contactEmailLocator = String.format("//*[contains(%s, '%s')]", CommonFunctionsMobile.idType, emtContacts.getContactEmail());
        Assert.assertTrue(isElementExistsByXpath(contactNameLocator, AutomationData.WAIT_TIME_1_MS), String.format("Contact Name that was just added does NOT match - %s", emtContacts.getContactName()));
        Assert.assertTrue(isElementExistsByXpath(contactEmailLocator, AutomationData.WAIT_TIME_1_MS), String.format("Contact Email that was just added does NOT match - %s", emtContacts.getContactEmail()));
    }

    @Override
    public void verifyContactExistsInContactList() throws Exception {
        if (eTransfer.isManageContacts()) {
            waitForManageYourContactScreenLoad();
        } else {
            waitForChooseContactScreenToLoad();
        }
        List<String> contactList = getContactsList();
        for (String contact : contactList) {
            if (contact.contains(emtContacts.getContactName())) {
                Logger.logComment(String.format("Found contact name '%s' in Contact List screen", contact));
                if (contact.contains(emtContacts.getContactEmail())) {
                    Logger.logComment(String.format("Found contact email '%s' in Contact List screen", contact));
                } else {
                    Logger.logWarning(String.format("Contact Email does NOT match '%s'", emtContacts.getContactEmail()));
                    throw new Exception(String.format("Contact Email does NOT match '%s'", emtContacts.getContactEmail()));
                }
                return;
            }
        }
        Logger.logWarning(String.format("Contact '%s' NOT Found in Contact List screen", emtContacts.getContactName()));
        throw new Exception(String.format("Contact '%s' NOT Found in Contact List screen", emtContacts.getContactName()));
    }

    @Override
    public void waitForContactDetailsScreen() throws Exception {
        waitForElementToLoadByLocator(contactDetailTitleLocator, AutomationData.WAIT_TIME_10_MS);
    }

    @Override
    public void verifyContactsDetailsScreen() throws Exception {
        Assert.assertTrue(isElementExistsOnScreenByXpath(contactInfoTitleLocator), "Contact Info locator does NOT match");

        Assert.assertTrue(isElementExistsOnScreenByText(LocaleMobile.Contacts.nameLabel), "Name label locator does NOT match");
        Assert.assertEquals(getElementTextByXPath(detailsNameValueLocator), emtContacts.getContactName(), String.format("Contact Name in Details screen does NOT match '%s'", emtContacts.getContactName()));

        Assert.assertTrue(isElementExistsOnScreenByText(LocaleMobile.Contacts.emailLabel), "Email address label locator does NOT match");
        Assert.assertEquals(getElementTextByXPath(detailsEmailValueLocator), emtContacts.getContactEmail(), String.format("Contact Email in Details screen does NOT match '%s'", emtContacts.getContactEmail()));

        Assert.assertTrue(isElementExistsOnScreenByXpath(notificationLangTitleLocator), "Notification Language Title locator does NOT match");

        Assert.assertEquals(getElementTextByXPath(detailsLangValueLocator), emtContacts.getContactLanguage(), String.format("Contact Notification Language in Details screen does NOT match '%s'", emtContacts.getContactLanguage()));
        Assert.assertTrue(isElementExistsOnScreenByXpath(editContactButtonLocator), "Edit Contact button locator does NOT match");
        Assert.assertTrue(isElementExistsOnScreenByXpath(deleteContactButtonLocator), "Delete Contact button locator does NOT match");
    }

    @Override
    public void editContactFromDetailScreen() throws Exception {
        clickElementByXPath(editContactButtonLocator);
        waitForEditContactScreenToLoad();
        verifyAddOrEditContactForm();

        // enter fake contact values
        enterFakeContactDetails();
    }

    @Override
    public void deleteContactFromDetailsScreen() throws Exception {
        // Invoke delete from details
        clickElementByXPath(deleteContactButtonLocator);
        common.selectYes();

        // wait for contacts list to load
        common.waitForLoadingIndicatorToDisappear();
        verifyManageContactListScreen();

        // verify contact deleted in list
        verifyContactDeletedInList();
    }

    @Override
    public void selectAddContactButton() throws Exception {
        throw new Exception("Not yet implemented for Mobile");
    }

    /**
     * Select Plus button on Add a new contact screen and wait for add a new contact screen
     * @throws Exception
     */
    private void selectButtonToAddNewContact() throws Exception{
        Logger.logComment("Select button to Add new contact");
        waitForElementToLoadByLocator(addNewContactButtonLocator);
        findElementAndClickByLoc(addNewContactButtonLocator);
        waitForAddNewContactScreenToLoad();
    }

    /**
     * Set name and email id from add a new contact to EMT object for verification
     * @param name contact name
     * @param emailId contact email
     * @throws Exception
     */
    private void setEMTContactDetails(String name, String emailId, String status) throws Exception{
        Logger.logComment("Set name and email from add contact screen to EMT Object");
        if (eTransfer.isMoneyTransfer()){
            moneyTransfer.setContactName(name);
            moneyTransfer.setContactEmail(emailId);
            moneyTransfer.setStatus(status);
        } else if (eTransfer.isMoneyRequest()){
            moneyRequest.setContactName(name);
            moneyRequest.setContactEmail(emailId);
            moneyRequest.setStatus(status);
        } else {
            Logger.logWarning(String.format("This transaction type %s is not supported", eTransfer.getEMTTransactionType()));
            throw new Exception(String.format("This transaction type %s is not supported", eTransfer.getEMTTransactionType()));
        }
    }

    /**
     * wait for contacts screen to load
     * @throws Exception
     */
    private void waitForChooseContactScreenToLoad() throws Exception{
        Logger.logComment("Wait for Choose your contact screen to load");
        waitForElementToLoadByLocator(chooseYourContactLocator);
    }

    /**
     * Verify common components in Add or Edit Contact form
     * @throws Exception
     */
    private void verifyAddOrEditContactForm() throws Exception {
        Assert.assertTrue(isElementExistsOnScreenByXpath(contactInfoTitleLocator), "Contact Info locator does NOT match");
        Assert.assertTrue(isElementExistsOnScreenByText(LocaleMobile.Contacts.nameLabel), "Contact Name locator does NOT match");
        Assert.assertTrue(isElementExistsOnScreenByText(LocaleMobile.Contacts.emailLabel), "Contact Email locator does NOT match");
        Assert.assertTrue(isElementExistsOnScreenByXpath(notificationLangTitleLocator), "Notification Language Title locator does NOT match");
        Assert.assertEquals(getElementTextByXPath(notificationLangInfoLocator), LocaleMobile.Contacts.languageInformation, "Language Information text does NOT match");

        Assert.assertTrue(isElementExistsOnScreenByXpath(CommonFunctionsMobile.cancelLocator), "Cancel button text locator NOT found");
    }

    /**
     * Verify if Contact exists in List after deletion
     * @throws Exception
     */
    private void verifyContactDeletedInList() throws Exception {
        List<String> contactsList = getContactsList();

        // check if contact exists after deletion.
        for (String contact : contactsList) {
            if (contact.contains(emtContacts.getContactName())) {
                Logger.logWarning(String.format("Deleted Contact name '%s' still found in list after deletion", contact));
                throw new Exception(String.format("Deleted Contact name '%s' still found in list after deletion", contact));
            }
        }
        Logger.logComment(String.format("Deleted Contact '%s' not found in list after deletion. Thus contact deletion success.", emtContacts.getContactName()));

        // remove contact from data object
        emtContacts.deleteContactByName(emtContacts.getContactName());
    }
}

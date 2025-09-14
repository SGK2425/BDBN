package com.quantum.steps.ui.emt.contacts;

import com.quantum.locale.LocaleBase;
import com.quantum.locale.LocaleMobile;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.ui.common.CommonFunctionsMWeb;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ContactsMWeb extends ContactsBase {

    //Locators
    private static String chooseYourContactLocator  = String.format("//*[contains(text(),'%s')]", LocaleMobile.Contacts.chooseYourContact);
    private static String addNewContactLocator = String.format("//*[contains(text(),'%s')]", LocaleMobile.Contacts.addNewContactButton);
    private static String addNewContactTitleLocator = String.format("//*[contains(@class,'%s') and contains(text(), '%s')]", CommonFunctionsMWeb.classTitle, LocaleMobile.Contacts.addContact);
    private static String manageYourContactTitleLocator = String.format("//*[contains(@class, '%s') and contains(text(), '%s')]", CommonFunctionsMWeb.classTitle, LocaleMobile.Contacts.manageYourContactsTitle);
    private static String contactInfoTitleLocator = String.format("//*[contains(@class, '%s') and contains(text(), '%s')]", CommonFunctionsMWeb.classTitle, LocaleMobile.Contacts.contactInfo);
    private static String contactNameLocator = String.format("//*[contains(@id, '%s') and contains(@aria-label, '%s')]", CommonFunctionsMWeb.idInput, LocaleMobile.Contacts.nameLabel);
    private static String emailAddressLocator = String.format("//*[contains(@id, '%s') and contains(@aria-label, '%s')]", CommonFunctionsMWeb.idInput, LocaleMobile.Contacts.emailLabel);
    private static String notificationLangTitleLocator = String.format("//*[contains(@class, '%s') and contains(text(), '%s')]", CommonFunctionsMWeb.classTitle, LocaleMobile.Contacts.notificationLangTitle);
    private static String notificationLangInfoLocator = String.format("//*[contains(@class, '%s')]", CommonFunctionsMWeb.classInfo);
    private static String addContactButtonLocator = String.format("//*[contains(text(), '%s')]/..", LocaleMobile.Contacts.addContactBtn);
    private static String saveContactButtonLocator = String.format("//*[contains(text(), '%s')]/..", LocaleMobile.Contacts.saveContactBtn);
    private static String inlineErrorLocator = String.format("//*[contains(@class, '%s')]/following-sibling::*", CommonFunctionsMWeb.classIconError);

    private static String confirmationMessageLocator = String.format("//*[contains(text(), '%s')]", LocaleMobile.Contacts.confirmationMessage);
    private static String confirmationTextLocator = String.format("//*[contains(text(), '%s')]", LocaleMobile.Contacts.confirmationText);
    private static String sendMoneyButtonLocator = String.format("//*[contains(text(), '%s')]/..", LocaleMobile.Contacts.sendMoneyBtn);
    private static String requestMoneyButtonLocator = String.format("//*[contains(text(), '%s')]/..", LocaleMobile.Contacts.requestMoneyBtn);
    private static String editFormButtonLocator = String.format("//*[contains(text(), '%s')]/..", LocaleMobile.Contacts.editFormBtn);
    private static String editTitleLocator = String.format("//*[contains(@class, '%s') and contains(text(), '%s')]", CommonFunctionsMWeb.classTitle, LocaleMobile.Contacts.editContactTitle);

    public static String emtFormContactNameLocator = String.format("//*[contains(@class, '%s')]", CommonFunctionsMWeb.classHeaderTitle);
    public static String emtFormContactEmailLocator = String.format("//*[contains(@class, '%s')]", CommonFunctionsMWeb.classSecondaryTitle);

    private static String contactDetailTitleLocator = String.format("//*[contains(@class, '%s') and contains(text(), '%s')]", CommonFunctionsMWeb.classTitle, LocaleMobile.Contacts.contactDetailTitle);
    private static String nameLabelLocator = String.format("//*[contains(@class, '%s') and contains(text(), '%s')]", CommonFunctionsMWeb.classLabel, LocaleMobile.Contacts.nameLabel);
    private static String detailsNameValueLocator = String.format("%s/following-sibling::*", nameLabelLocator);
    private static String emailAddressLabelLocator = String.format("//*[contains(@class, '%s') and contains(text(), '%s')]", CommonFunctionsMWeb.classLabel, LocaleMobile.Contacts.emailLabel);
    private static String detailsEmailValueLocator = String.format("%s/following-sibling::*", emailAddressLabelLocator);

    private static String editContactButtonLocator = String.format("//*[contains(text(), '%s')]/..", LocaleMobile.Contacts.editContactBtn);
    private static String deleteContactButtonLocator = String.format("//*[contains(text(), '%s')]/..", LocaleMobile.Contacts.deleteContactBtn);

    private static By contactListXpath = By.xpath("//select-list-item");

    @Override
    public void addRandomNewContactFromListScreen() throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
    }

    @Override
    public void verifyAddNewContactScreenAndEnterDetails() throws Exception {
        clickElementByXPath(addNewContactLocator);
        verifyAddNewContactScreen();

        enterFakeContactDetails();
    }

    @Override
    public void enterContactDetails(String name, String email, String phone, boolean isEN) throws Exception {
        enterText(contactNameLocator, name);
        enterText(emailAddressLocator, email);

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
        waitForElementToLoadBy(By.xpath(addNewContactTitleLocator), AutomationData.WAIT_TIME_10S);
    }

    @Override
    public void waitForContactScreenLoad() throws Exception {
        waitForChooseContactScreenToLoad();
        waitForContactsToLoad();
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
        Logger.logAction(String.format("Selecting Contact by Name - %s", contactName));
        String contactEmailLocator = String.format("//*[contains(text(), '%s')]/following-sibling::*", contactName);

        WebElement contactEmailElement = findElementByXpath(contactEmailLocator);
        String contactEmail = contactEmailElement.getText();
        contactEmailElement.click();

        if (eTransfer.isMoneyRequest()) {
            moneyRequest.setContactName(contactName);
            moneyRequest.setContactEmail(contactEmail);
            eTransfer.waitForEMTScreenToLoad();
        } else if (eTransfer.isMoneyTransfer()) {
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
        String contactName = getContactsList().get(index);
        if (contactName.contains("\n")) {
            contactName = contactName.split("\n")[1];
        }
        selectContactByName(contactName);
    }

    @Override
    public List<String> getContactsList() throws Exception {
        List<WebElement> contactElementsList = findElementsBy(contactListXpath);

        List<String> contactsList = new ArrayList<>();
        // Only have Buttons that are actual contacts in the list. All contacts have email with '@' character
        for (WebElement element : contactElementsList) {
            contactsList.add(element.getText());
        }
        return contactsList;
    }


    @Override
    public void verifyContactScreen() throws Exception {
        waitForChooseContactScreenToLoad();
        waitForElementToLoadByLocator(addNewContactLocator);
    }

    @Override
    public void verifyManageContactListScreen() throws Exception {
        waitForManageYourContactScreenLoad();
        waitForElementToLoadByLocator(addNewContactLocator);
        waitForContactsToLoad();
        waitForElementToLoadByLocator(CommonFunctionsMWeb.backButtonLocator);
    }

    @Override
    public void verifyAddNewContactScreen() throws Exception {
        // wait for add new contact form to load
        waitForAddNewContactScreenToLoad();

        // verify form
        verifyAddOrEditContactForm();

        // verify inline errors
        clickElementByXPath(addContactButtonLocator);
        List<WebElement> inlineErrors = findElementsBy(By.xpath(inlineErrorLocator));
        Assert.assertEquals(inlineErrors.get(0).getText(), LocaleMobile.Contacts.errorEmptyNameText, "Inline Error for empty Name does NOT match");
        Assert.assertEquals(inlineErrors.get(1).getText(), LocaleMobile.Contacts.errorEmptyEmailText, "Inline Error for empty Email does NOT match");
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
        Assert.assertTrue(isElementExistsOnScreenByXpath(CommonFunctionsMWeb.allDoneButtonLocator), "Add Done Button does NOT exist");
        Assert.assertTrue(isElementExistsOnScreenByXpath(CommonFunctionsMWeb.closeButtonLocator), "Close Button does NOT exist");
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
        clickElementByXPath(requestMoneyButtonLocator);

        // set the EMT transaction type since this takes us to the Request Money Form
        eTransfer.setEMTTransactionType(LocaleMobile.EMTLanding.requestMoney);

        eTransfer.waitForEMTScreenToLoad();
        common.waitForLoadingIndicatorToDisappear();
    }

    @Override
    public void dismissAddContactConfirmationScreen() throws Exception {
        clickElementByXPath(CommonFunctionsMWeb.allDoneButtonLocator);
        verifyManageContactListScreen();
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
        Assert.assertEquals(getElementTextByXPath(emtFormContactNameLocator).trim(), emtContacts.getContactName(), "Contact Name that was just added does NOT match");
        Assert.assertEquals(getElementTextByXPath(emtFormContactEmailLocator).trim(), emtContacts.getContactEmail(), "Contact Email that was just added does NOT match");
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
            if (contact.equals(emtContacts.getContactName())) {
                Logger.logComment(String.format("Found contact name '%s' in Contact List screen", contact));
                if (getContactEmailFromList(contact).equals(emtContacts.getContactEmail())) {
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

        Assert.assertTrue(isElementExistsOnScreenByXpath(nameLabelLocator), "Name label locator does NOT match");
        Assert.assertEquals(getElementTextByXPath(detailsNameValueLocator), emtContacts.getContactName(), String.format("Contact Name in Details screen does NOT match '%s'", emtContacts.getContactName()));
        Assert.assertTrue(isElementExistsOnScreenByXpath(emailAddressLabelLocator), "Email address label locator does NOT match");
        Assert.assertEquals(getElementTextByXPath(detailsEmailValueLocator), emtContacts.getContactEmail(), String.format("Contact Email in Details screen does NOT match '%s'", emtContacts.getContactEmail()));
        Assert.assertTrue(isElementExistsOnScreenByXpath(notificationLangTitleLocator), "Notification Language Title locator does NOT match");

        Assert.assertEquals(getElementTextByXPath(notificationLangInfoLocator), emtContacts.getContactLanguage(), String.format("Contact Notification Language in Details screen does NOT match '%s'", emtContacts.getContactLanguage()));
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
        common.selectYesDelete();

        // wait for contacts list to load
        common.waitForLoadingIndicatorToDisappear();
        verifyManageContactListScreen();

        // verify contact deleted in list
        verifyContactDeletedInList();
    }

    @Override
    public void selectAddContactButton() throws Exception {
        clickElementByXPath(addContactButtonLocator);
    }

    /**
     * Verify default selection and toggle of Language Radio buttons
     * @throws Exception
     */
    private void verifyDefaultLanguageRadioButtons() throws Exception {
        Logger.logAction("Verify Default Language Options");
        WebElement tagRadioButton = findElementBy(By.tagName(CommonFunctionsMWeb.tagRadioButton));
        List<WebElement> listRadioButtons = findElementsBy(By.xpath(CommonFunctionsMWeb.radioButtonLocator));

        // Check Default Radio button selection
        String radioBtnDefaultValue = "ng-reflect-current-value";
        String radioBtnOption1Text = "ng-reflect-yes-button-text";
        String radioBtnOption2Text = "ng-reflect-no-button-text";
        Assert.assertEquals(tagRadioButton.getAttribute(radioBtnDefaultValue), "true", "Default Radio button is NOT selected");

        // Based on execution language, verify lang radio button text
        if (LocaleBase.isEnglish()) {
            Assert.assertEquals(tagRadioButton.getAttribute(radioBtnOption1Text), LocaleMobile.Contacts.langEnglish, "English is NOT Default");
            Assert.assertEquals(tagRadioButton.getAttribute(radioBtnOption2Text), LocaleMobile.Contacts.langFrench, "French is NOT Available");
            Assert.assertEquals(listRadioButtons.get(0).getText(), LocaleMobile.Contacts.langEnglish, "Default English option NOT Available");
            Assert.assertEquals(listRadioButtons.get(1).getText(), LocaleMobile.Contacts.langFrench, "French option NOT Available");

        } else {
            Assert.assertEquals(tagRadioButton.getAttribute(radioBtnOption1Text), LocaleMobile.Contacts.langFrench, "French is NOT Default");
            Assert.assertEquals(tagRadioButton.getAttribute(radioBtnOption2Text), LocaleMobile.Contacts.langEnglish, "English is NOT Available");
            Assert.assertEquals(listRadioButtons.get(0).getText(), LocaleMobile.Contacts.langFrench, "Default English option NOT Available");
            Assert.assertEquals(listRadioButtons.get(1).getText(), LocaleMobile.Contacts.langEnglish, "French option NOT Available");
        }

        // Change language selection and change back again and verify toggle radio buttons
        listRadioButtons.get(1).click();
        Assert.assertEquals(tagRadioButton.getAttribute(radioBtnDefaultValue), "false", String.format("Non Default '%s' Option is NOT selected",
                (LocaleBase.isEnglish() ? LocaleMobile.Contacts.langFrench : LocaleMobile.Contacts.langEnglish)));

        listRadioButtons.get(0).click();
        Assert.assertEquals(tagRadioButton.getAttribute(radioBtnDefaultValue), "true", String.format("Default '%s' Option is NOT selected back",
                (LocaleBase.isEnglish() ? LocaleMobile.Contacts.langEnglish : LocaleMobile.Contacts.langFrench)));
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
     * Wait for Contacts list to populate / load
     * @throws Exception
     */
    private void waitForContactsToLoad() throws Exception {
        Logger.logAction("Waiting for Contacts list to populate");
        int listSize = 0;
        int retries = 0;

        // loop until list has at least 1 item
        common.waitForLoadingIndicatorToDisappear();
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

    /**
     * Verify common components in Add or Edit Contact form
     * @throws Exception
     */
    private void verifyAddOrEditContactForm() throws Exception {
        Assert.assertTrue(isElementExistsOnScreenByXpath(contactInfoTitleLocator), "Contact Info locator does NOT match");
        Assert.assertTrue(isElementExistsOnScreenByXpath(contactNameLocator), "Contact Name locator does NOT match");
        Assert.assertTrue(isElementExistsOnScreenByXpath(emailAddressLocator), "Contact Email locator does NOT match");
        Assert.assertTrue(isElementExistsOnScreenByXpath(notificationLangTitleLocator), "Notification Language Title locator does NOT match");
        Assert.assertEquals(getElementTextByXPath(notificationLangInfoLocator), LocaleMobile.Contacts.languageInformation, "Language Information text does NOT match");

        // Verify Language Radio buttons
        verifyDefaultLanguageRadioButtons();
        Assert.assertTrue(isElementExistsOnScreenByXpath(CommonFunctionsMWeb.cancelButtonTextLocator), "Cancel button text locator NOT found");
    }

    /**
     * Get Contact Email from List screen
     * @param contactName
     * @return
     * @throws Exception
     */
    private String getContactEmailFromList(String contactName) throws Exception {
        return getElementTextByXPath(String.format("//*[contains(text(), '%s')]/following-sibling::*", contactName));
    }

    /**
     * Verify if Contact exists in List after deletion
     * @throws Exception
     */
    private void verifyContactDeletedInList() throws Exception {
        List<String> contactsList = getContactsList();

        // check if contact exists after deletion.
        for (String contact : contactsList) {
            if (contact.equals(emtContacts.getContactName())) {
                Logger.logWarning(String.format("Deleted Contact name '%s' still found in list after deletion", contact));
                throw new Exception(String.format("Deleted Contact name '%s' still found in list after deletion", contact));
            }
        }
        Logger.logComment(String.format("Deleted Contact '%s' not found in list after deletion. Thus contact deletion success.", emtContacts.getContactName()));

        // remove contact from data object
        emtContacts.deleteContactByName(emtContacts.getContactName());
    }
}

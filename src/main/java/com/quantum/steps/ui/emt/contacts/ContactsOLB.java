/**
 * Contacts / Recipients related olb methods to be defined in here. Created by Roland Castelino - 18th March 2020
 */
package com.quantum.steps.ui.emt.contacts;

import com.quantum.steps.Logger;
import com.quantum.steps.ui.emt.sendMoney.form.SendMoneyFormOLB;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class ContactsOLB extends ContactsBase {
    protected static String selectRecipientID = "etRecipient";
    protected static String recipientMenuItem = "etRecipient_menu";

    String[] contactItems = {"Select one", "New Recipient"};

    @Override
    public void addRandomNewContactFromListScreen() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyAddNewContactScreenAndEnterDetails() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void enterContactDetails(String name, String emailId, String phone, boolean isEN) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void addContact() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void saveContact() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void waitForAddNewContactScreenToLoad() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void waitForContactScreenLoad() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void waitForManageYourContactScreenLoad() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void waitForEditContactScreenToLoad() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void selectContactByName(String contact) throws Exception {
        Logger.logAction(String.format("Select the contact with name:'%s'", contact));
        findAndClickElementWithXpathUsingText(contact);
        if(eTransfer.isMoneyRequest()) {
            moneyRequest.setContactName(contact);
        } else if(eTransfer.isMoneyTransfer()) {
            moneyTransfer.setContactName(contact);
        }
    }

    @Override
    public void selectRandomContact() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void selectContactByIndex(int index) throws Exception {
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

    @Override
    public List<String> getContactsList() throws Exception {
        Logger.logAction("Get the list of EMT contacts");
        findElementAndClickByID(selectRecipientID);
        WebElement element = findElementByID(recipientMenuItem);
        List<WebElement> listOfContactElements = element.findElements(By.tagName("tr"));
        List<String> contactsList = new ArrayList<>();
        // To add all contact names to the contacts list
        for (WebElement ele : listOfContactElements) {
            contactsList.add(ele.getText());
            Logger.logComment(String.format("contact name:'%s'", ele.getAttribute("aria-label")));
        }
        // Removes dropdown options "Select one" & "New Recipient"
        for (String item : contactItems) {
            contactsList.remove(0);
        }
        Logger.logComment(String.format("Number of contacts found: '%s'", listOfContactElements.size()));
        return contactsList;
    }

    @Override
    public void verifyContactScreen() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyManageContactListScreen() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyAddNewContactScreen() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void waitForConfirmationScreenToLoad() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyAddContactsConfirmationScreen() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void navigateToSendMoneyForm() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void navigateToRequestMoneyForm() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void dismissAddContactConfirmationScreen() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void editContactFromEMTForms() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyNewContactMatchesInEMTForm() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyContactExistsInContactList() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void waitForContactDetailsScreen() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyContactsDetailsScreen() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void editContactFromDetailScreen() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void deleteContactFromDetailsScreen() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void selectAddContactButton() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    /**
     * Get contacts name and email address selected to send EMT
     * @throws Exception
     */
    private void getContactDetails() throws Exception {
        Logger.logAction("Get contacts name and email address selected to send EMT");
        String contactName = getElementTextByID(SendMoneyFormOLB.emtRecipientNameID);
        String contactEmail = getElementTextByID(SendMoneyFormOLB.emtRecipientEmailID);
        Logger.logComment(String.format("Selected Contact name is '%s' and email address is '%s'",contactName, contactEmail));
        moneyTransfer.setContactName(contactName);
        moneyTransfer.setContactEmail(contactEmail);
    }
}

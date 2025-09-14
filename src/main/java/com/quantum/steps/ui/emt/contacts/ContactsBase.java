/**
 * Contacts / Recipients related common methods to be defined in here. Created by Roland Castelino - 18th March 2020
 */
package com.quantum.steps.ui.emt.contacts;

import com.quantum.interfaces.ContactsInterface;
import com.quantum.locale.LocaleBase;
import com.quantum.steps.PageObject_Base;

public abstract class ContactsBase extends PageObject_Base implements ContactsInterface {

    private static String contactPrefix = "111";

    /**
     * Generate a string with prefix as auto
     *
     * @param size - length of the string required
     * @return - returns the generated string
     */
    String generateRandomString(int size) {
        return "xAuto" + generateText(size);
    }

    /**
     * Enter fake contact details and set data object
     *
     * @throws Exception
     */
    void enterFakeContactDetails() throws Exception {
        // Generate random fake contact and add
        String contactName = String.format("%s%d-%s", contactPrefix, emtContacts.getTotalContactsCount(), testData.getFakeData().name().name().replace("'", ""));
        String contactEmail = testData.getFakeData().internet().emailAddress();
        enterContactDetails(contactName, contactEmail, "NA", LocaleBase.isEnglish());
    }

}

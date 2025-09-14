package com.quantum.steps.transactions;

import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class EMTContacts {

    //Key of JSONObject for individual transactions
    private final String contacts = "contacts";
    private final String name = "name";
    private final String email = "email";
    private final String phone = "phone";
    private final String language = "language";
    private final String appType = "appType";
    private final String status = "status";

    // Values of individual transactions
    private static ThreadLocal<String> contactName = new ThreadLocal<>();
    private static ThreadLocal<String> contactEmail = new ThreadLocal<>();
    private static ThreadLocal<String> contactPhone = new ThreadLocal<>();
    private static ThreadLocal<String> contactLanguage = new ThreadLocal<>();
    private static ThreadLocal<String> transactionStatus = new ThreadLocal<>();


    // Total Transactions JSON and JSONArray
    private static ThreadLocal<JSONObject> totalEMTContacts = new ThreadLocal<>();
    private static ThreadLocal<JSONArray> contactsArray = new ThreadLocal<>();

    /**
     * Enum for EMT Contacts Notification Language
     */
    public enum contactLanguage {
        EN("EN"),
        FR("FR");

        private final String language;

        contactLanguage(final String language) {
            this.language = language;
        }

        @Override
        public String toString() {
            return language;
        }
    }

    /**
     * Enum for EMT Contacts Internal statuses
     */
    public enum contactStatus {
        ADDED("ADDED"),
        DELETED("DELETED");

        private final String status;

        contactStatus(final String status) {
            this.status = status;
        }

        @Override
        public String toString() {
            return status;
        }
    }

    /**
     * Setter methods for Contact Name / Email / Phone / Language / Status
     * @param value
     */
    public void setContactName(String value) {
        contactName.set(value);
    }

    public void setContactEmail(String value) {
        contactEmail.set(value);
    }

    public void setContactPhone(String value) {
        contactPhone.set(value);
    }

    public void setContactLanguage(String value) {
        contactLanguage.set(value);
    }

    public static void setTransactionStatus(String value) { transactionStatus.set(value); }

    /**
     * Getter Methods for Contact Name / Email / Phone / Language/ Status
     */
    public String getContactName() {
        return contactName.get();
    }

    public String getContactEmail() {
        return contactEmail.get();
    }

    public String getContactPhone() {
        return contactPhone.get();
    }

    public String getContactLanguage() { return contactLanguage.get(); }

    public static String getTransactionStatus() { return transactionStatus.get(); }

    /**
     * Reset Methods for Contact Name / Email / Phone / Language / Status
     */
    public void resetAll() {
        resetContactName();
        resetContactEmail();
        resetContactPhone();
        resetContactLanguage();
        resetContactStatus();
    }

    private void resetContactName() { contactName.set(""); }

    private void resetContactEmail() { contactEmail.set(""); }

    private void resetContactPhone() { contactPhone.set(""); }

    private void resetContactLanguage() { contactLanguage.set(""); }

    private void resetContactStatus() { transactionStatus.set(""); }



    /**
     * Get the Key's for JSON
     */
    public String getNameKey() {
        return name;
    }

    public String getEmailKey() {
        return email;
    }

    public String getPhoneKey() {
        return phone;
    }

    public String getLanguageKey() {
        return language;
    }

    public String getApplicationTypeKey() { return appType; }

    public String getStatusKey() {
        return status;
    }

    /**
     * To Create a Contacts Object during Add New Contact
     * @param singleContact - single Contact object (JSON Object)
     * @throws Exception
     */
    public void createContactObject(JSONObject singleContact) throws Exception {
        addTransactionToContactArray(singleContact);
        addArrayToContactsObject();
    }

    /**
     * To add a contact as a new entry in the existing JSONArray
     * @param contact
     * @throws Exception
     */
    private void addTransactionToContactArray(JSONObject contact) throws Exception {
        JSONArray tempArray = new JSONArray();

        // For 1st transaction, need to handle an empty JSONArray or null value
        if (getContactsArrayThreadLocal().get() == null) {
            Logger.logComment("Adding First Contact");
        } else {
            Logger.logComment("Previous Contacts exist");
            tempArray = getContactsArrayThreadLocal().get();
        }
        tempArray.add(contact);
        // Add contact to existing JSONArray of contacts
        getContactsArrayThreadLocal().set(tempArray);
    }

    /**
     * To add the JSONArray of contacts into the final contacts JSONObject
     * @throws Exception
     */
    private void addArrayToContactsObject() throws Exception {
        JSONObject tempObject = new JSONObject();
        tempObject.put(contacts, getContactsArrayThreadLocal().get());
        getTotalEMTContactsObjectThreadLocal().set(tempObject);
    }

    /**
     * ThreadLocal value of contacts JSONObject
     * @return
     * @throws Exception
     */
    private ThreadLocal<JSONArray> getContactsArrayThreadLocal() throws Exception {
        return contactsArray;
    }

    /**
     * ThreadLocal value of contacts JSONArray
     * @return
     * @throws Exception
     */
    private ThreadLocal<JSONObject> getTotalEMTContactsObjectThreadLocal() throws Exception {
        return totalEMTContacts;
    }

    /**
     * Get transactions object
     * @return all transactions JSONObject
     * @throws Exception
     */
    public JSONObject getTotalEMTContacts() throws Exception {
        return totalEMTContacts.get();
    }

    /**
     * Get count of total contacts
     * @return count of contacts
     * @throws Exception
     */
    public int getTotalContactsCount() throws Exception {
        // Get total count of contacts added. Catch exception if no prior contacts added since size will be 0
        try {
            return ((JSONArray) getTotalEMTContacts().get(contacts)).size();
        } catch (NullPointerException ex) {
            return 0;
        }
    }

    /**
     * Get index of last contact
     * @return index of last contact (integer)
     * @throws Exception
     */
    public int getLastContactIndex() throws Exception {
        // Get last contact index
        if (getTotalContactsCount() == 0) {
            Logger.logWarning("There are no new contacts in data object, hence cannot provide index");
            throw new Exception("There are no new contacts in data object, hence cannot provide index");
        } else {
            return (getTotalContactsCount() - 1);
        }
    }

    /**
     * Get individual transactions by index
     * @param index - individual transaction number
     * @return - JSONObject of individual transaction
     * @throws Exception
     */
    private JSONObject getContact(int index) throws Exception {
        return (JSONObject) ((JSONArray) getTotalEMTContacts().get(contacts)).get(index);
    }

    /**
     * Get Contact JSONObject for a specific Contact Name
     * @param contactName - contact Name
     * @return - JSONObject for an individual contact matching the contact name
     * @throws Exception
     */
    public JSONObject getContactByName(String contactName) throws Exception {
        Logger.logAction(String.format("Get contact with name: %s", contactName));
        for (int i = 0; i < getTotalContactsCount(); i++) {
            JSONObject contact = getContact(i);
            if (contact.get(name).toString().equalsIgnoreCase(contactName)) {
                Logger.logComment(String.format("Found Contact with Name: '%s' --> '%s'", contactName, contact.toJSONString()));
                return contact;
            }
        }
        Logger.logWarning(String.format("Could NOT find contact with name: %s", contactName));
        throw new Exception(String.format("Could NOT find contact with name: %s", contactName));
    }

    /**
     * Get Contact JSONObject for a specific Contact Email
     * @param contactEmail - contact Email
     * @return - JSONObject for an individual contact matching the contact email
     * @throws Exception
     */
    public JSONObject getContactByEmail(String contactEmail) throws Exception {
        Logger.logAction(String.format("Get contact with email: %s", contactEmail));
        for (int i = 0; i < getTotalContactsCount(); i++) {
            JSONObject contact = getContact(i);
            if (contact.get(email).toString().equalsIgnoreCase(contactEmail)) {
                Logger.logComment(String.format("Found Contact with Email: '%s' --> '%s'", contactEmail, contact.toJSONString()));
                return contact;
            }
        }
        Logger.logWarning(String.format("Could NOT find contact with email: %s", contactEmail));
        throw new Exception(String.format("Could NOT find contact with email: %s", contactEmail));
    }

    /**
     * Get List of Individual Contacts
     * @return JSONObject - individual contact
     * @throws Exception
     */
    public List<JSONObject> getContacts() throws Exception {
        List<JSONObject> contactsList = new ArrayList<>();
        for (int i = 0; i < getTotalContactsCount(); i++) {
            JSONObject contact = getContact(i);
            contactsList.add(contact);
        }
        return contactsList;
    }

    /**
     * Remove or Delete contacts from JSON Object by name
     * @param contactName - contact name
     * @throws Exception
     */
    public void deleteContactByName(String contactName) throws Exception {
        Logger.logAction(String.format("Delete contact with name: %s", contactName));
        JSONArray allContacts = (JSONArray) getTotalEMTContacts().get(contacts);
        allContacts.remove(getContactByName(contactName));
    }

    /**
     * Get Status of an individual transaction
     *
     * @param transaction - individual transaction object
     * @return - status
     */
    private String getStatus(JSONObject transaction) {
        return transaction.get(status).toString();
    }

    /**
     * Get Added Status Transactions in JSON object
     *
     * @return get the JSON object of Pending Transactions
     * @throws Exception
     */
    public List<JSONObject> getAddedStatusTransactions() throws Exception {
        // Get total transactions
        List<JSONObject> contactsList = new ArrayList<>();
        JSONArray totalTransactions = (JSONArray) getTotalEMTContacts().get(contacts);
        // Get only pending transactions into a temporary array
        for (int i = 0; i < totalTransactions.size(); i++) {
            if (getStatus(getContact(i)).equalsIgnoreCase(contactStatus.ADDED.toString())) {
                contactsList.add(getContact(i));
            }
        }
        return contactsList;
    }

    /**
     * Get Deleted Status Transactions in JSON object
     *
     * @return get the JSON object of Pending Transactions
     * @throws Exception
     */
    public List<JSONObject> getDeletedStatusTransactions() throws Exception {
        // Get total transactions
        List<JSONObject> contactsList = new ArrayList<>();
        JSONArray totalTransactions = (JSONArray) getTotalEMTContacts().get(contacts);
        // Get only pending transactions into a temporary array
        for (int i = 0; i < totalTransactions.size(); i++) {
            if (getStatus(getContact(i)).equalsIgnoreCase(contactStatus.DELETED.toString())) {
                contactsList.add(getContact(i));
            }
        }
        return contactsList;
    }


    /**
     * Update Contact details in data object
     * @param index
     * @throws Exception
     */
    public void updateContactDetails(int index) throws Exception {
        JSONObject contact = getContact(index);
        contact.put(getNameKey(), getContactName());
        contact.put(getEmailKey(), getContactEmail());
        contact.put(getPhoneKey(), getContactPhone());
        contact.put(getLanguageKey(), getContactLanguage());
        contact.put(getStatusKey(), getTransactionStatus());
    }

    /**
     * Update Contact Name of transaction based older name
     *
     * @param name        - email
     * @param updatedContactName - updated Contact Name
     * @throws Exception
     */
    public void updateContactNameOfTransaction(String name, String updatedContactName) throws Exception {
        JSONObject transaction = getContactByName(name);
        transaction.put(getNameKey(), updatedContactName);
        Logger.logComment(String.format("Contact Name of Transaction with name '%s' updated --> %s", name, transaction.toJSONString()));
    }

    /**
     * Update Contact Email of transaction based older email
     *
     * @param email        - email of contact
     * @param updatedEmail - updated Email
     * @throws Exception
     */
    public void updateEmailOfTransaction(String email, String updatedEmail) throws Exception {
        JSONObject transaction = getContactByEmail(email);
        transaction.put(getEmailKey(), updatedEmail);
        Logger.logComment(String.format("Contact Email of Transaction with email '%s' updated --> %s", email, transaction.toJSONString()));
    }

    /**
     * Update Contact Language of transaction based email
     *
     * @param email        - email of contact
     * @param updatedLanguage - updated Language
     * @throws Exception
     */
    public void updateLanguageOfTransaction(String email, String updatedLanguage) throws Exception {
        JSONObject transaction = getContactByEmail(email);
        transaction.put(getLanguageKey(), updatedLanguage);
        Logger.logComment(String.format("Contact Language of Transaction with email '%s' updated --> %s", email, transaction.toJSONString()));
    }

    /**
     * Update Contact Status of transaction based email
     *
     * @param email        - email of contact
     * @param updatedStatus - updated status
     * @throws Exception
     */
    public void updateStatusOfTransaction(String email, String updatedStatus) throws Exception {
        JSONObject transaction = getContactByEmail(email);
        transaction.put(getStatusKey(), updatedStatus);
        Logger.logComment(String.format("Contact Status of Transaction with email '%s' updated --> %s", email, transaction.toJSONString()));
    }

    /**
     * Add individual contact to JSON Object
     * @param applicationType - app type
     * @param contactName - name
     * @param contactEmail - email
     * @param contactPhone - phone for sms
     * @param contactLanguage - language
     * @param contactStatus - status
     * @return
     */
    public JSONObject addContactObject(String applicationType, String contactName, String contactEmail, String contactPhone, String contactLanguage, String contactStatus) {
        JSONObject contactObj = new JSONObject();

        contactObj.putIfAbsent(appType, applicationType);
        contactObj.put(name, contactName);
        contactObj.put(email, contactEmail);
        contactObj.put(phone, contactPhone);
        contactObj.put(language, contactLanguage);
        contactObj.put(status,contactStatus);

        return contactObj;
    }

    /**
     * Test Case 1: Add new contact
     */
    public void testAddContactFirst() throws Exception {
        AutomationData.setApplicationType(AutomationData.ApplicationType.mobile);
        setContactName("Roland Castelino");
        setContactEmail("roland.castelino@bmo.com");
        setContactPhone("4162767763");
        setContactLanguage("English");

        addContactToDataObject();
    }

    /**
     * Test Case 2: Add new contact
     */
    public void testAddContactSecond() throws Exception {
        AutomationData.setApplicationType(AutomationData.ApplicationType.mobile);
        setContactName("Vinay Kottawar");
        setContactEmail("vinay.kottawar@bmo.com");
        setContactPhone("6476783834");
        setContactLanguage("French");

        addContactToDataObject();
    }

    /**
     * To Add a new contact to data object
     */
    public void addContactToDataObject() throws Exception {
        Logger.logAction("Add New Contact to Contacts Data object");
        JSONObject contactObj;
        setTransactionStatus(contactStatus.ADDED.toString());
        contactObj = addContactObject(AutomationData.getApplicationType(), getContactName(), getContactEmail(), getContactPhone(), getContactLanguage(), getTransactionStatus());
        createContactObject(contactObj);
        Logger.logComment(String.format("Contacts in Data Object --> %s", getTotalEMTContacts()));
    }

    /*
     *************************** DEMO - END ***************************
     */

    public static void main(String[] args) throws Exception {
        EMTContacts contacts = new EMTContacts();

        JSONArray totalContacts;
        JSONObject singleContact;

        contacts.testAddContactFirst();
        contacts.testAddContactSecond();

        Logger.logComment("Total Contacts Transaction JSON object 1: " + contacts.getTotalEMTContacts().toJSONString());

        JSONObject test = contacts.getContactByName("Roland Castelino");
        contacts.getContactByEmail("vinay.kottawar@bmo.com");

        contacts.deleteContactByName("Vinay Kottawar");

        Logger.logComment("Total Contacts Transaction JSON object 2: " + contacts.getTotalEMTContacts().toJSONString());
        Logger.logComment("TEST: " + contacts.getContacts());

    }

}

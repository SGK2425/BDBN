package com.quantum.steps.transactions;
import java.util.ArrayList;
import java.util.List;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;

public class RGMTContacts {

    //Key of JSONObject for individual transactions
    private final String contacts = "contacts";
    private final String status = "status";
    private final String name = "name";
    private final String bankCode = "ifsc";
    private final String address = "address";
    private final String accountNumber = "accountNumber";
    private final String bank = "bank";
    private final String country = "country";
    private final String appType = "appType";

    // Values of individual transactions
    private static ThreadLocal<String> contactName = new ThreadLocal<>();
    private static ThreadLocal<String> contactAddress = new ThreadLocal<>();
    private static ThreadLocal<String> bankIFSCCode = new ThreadLocal<>();
    private static ThreadLocal<String> bankAccountNumber = new ThreadLocal<>();
    private static ThreadLocal<String> countryName = new ThreadLocal<>();
    private static ThreadLocal<String> bankName = new ThreadLocal<>();
    private static ThreadLocal<String> transactionStatus = new ThreadLocal<>();
    private static ThreadLocal<String> contactPhoneNumber = new ThreadLocal<>();
    private static ThreadLocal<String> contactIDType = new ThreadLocal<>();
    private static ThreadLocal<String> contactTaxRegistrationNumber = new ThreadLocal<>();
    private static ThreadLocal<String> branchCode = new ThreadLocal<>();
    private static ThreadLocal<String> contactPostalCode = new ThreadLocal<>();
    private static ThreadLocal<String> relationshipToContact = new ThreadLocal<>();
    private static ThreadLocal<String> emailAddress = new ThreadLocal<>();
    private static ThreadLocal<String> AccountType = new ThreadLocal<>();
    private static ThreadLocal<String> senderIDType = new ThreadLocal<>();
    private static ThreadLocal<String> senderIDNumber = new ThreadLocal<>();
    private static ThreadLocal<String> senderIDExpirationDate = new ThreadLocal<>();
    private static ThreadLocal<String> senderIDIssuingCountry = new ThreadLocal<>();

    // Total Transactions JSON and JSONArray
    private static ThreadLocal<JSONObject> totalRGMTContacts = new ThreadLocal<>();
    private static ThreadLocal<JSONArray> contactsArray = new ThreadLocal<>();
    private static ThreadLocal<String> receiverBankName = new ThreadLocal<>();
    private static ThreadLocal<String> receiverBankLocation = new ThreadLocal<>();
    private static ThreadLocal<String> receiverBranchName = new ThreadLocal<>();

    /**
     * Enum for RGMT Contacts Internal statuses
     */
    public enum rgmtContactStatus {
        ADDED("ADDED"),
        DELETED("DELETED");

        private final String status;

        rgmtContactStatus(final String status) {
            this.status = status;
        }
    }

    /**
     * Setter methods for Contact Name / Address
     * @param value
     */
    public void setContactName(String value) {
        contactName.set(value);
    }

    public void setContactAddress(String value) {
        contactAddress.set(value);
    }

    public void setBankCode(String value) {
        bankIFSCCode.set(value);
    }

    public void setBankAccountNumber(String value) {
        bankAccountNumber.set(value);
    }

    public void setBankName(String value) {
        bankName.set(value);
    }

    public void setCountryName(String value) {
        countryName.set(value);
    }

    public static void setTransactionStatus(String value) {
        transactionStatus.set(value);
    }

    public void setPhoneNumber(String value) {
        contactPhoneNumber.set(value);
    }
    public void setIDType(String value) {
        contactIDType.set(value);
    }
    public void setTaxRegistrationNumber(String value) {
        contactTaxRegistrationNumber.set(value);
    }
    public void setBranchCode(String value) {
        branchCode.set(value);
    }
    public void setAccountType(String value) {
        AccountType.set(value);
    }
    public void setContactPostalCode(String value) {
        contactPostalCode.set(value);
    }
    public void setRelationshipToContact(String value) {
        relationshipToContact.set(value);
    }
    public void setEmailAddress(String value) {
        emailAddress.set(value);
    }

    public void setSenderIDType(String value) {
        senderIDType.set(value);
    }
    public void setSenderIDNumber(String value) {
        senderIDNumber.set(value);
    }
    public void setSenderIDExpirationDate(String value) {
        senderIDExpirationDate.set(value);
    }
    public void setSenderIDIssuingCountry(String value) {
        senderIDIssuingCountry.set(value);
    }
    public void setReceiverBankName(String value) {
        receiverBankName.set(value);
    }
    public void setReceiverBankLocation(String value) {
        receiverBankLocation.set(value);
    }
    public void setReceiverBranchName(String value) {
        receiverBranchName.set(value);
    }


    /**
     * Getter Methods for Contact Name / Address
     */
    public String getContactName() {
        return contactName.get();
    }

    public String getContactAddress() {
        return contactAddress.get();
    }

    public String getBankCode() { return bankIFSCCode.get();
    }

    public String getBankAccountNumber() {
        return bankAccountNumber.get();
    }

    public static  String getBankName() {
        return bankName.get();
    }

    public String getCountryName() {
        return countryName.get();
    }

    public static String getTransactionStatus() {
        return transactionStatus.get();
    }

    public String getPhoneNumber() {
        return contactPhoneNumber.get();
    }
    public String getIDType() {
        return contactIDType.get();
    }
    public String getTaxRegistrationNumber() {
        return contactTaxRegistrationNumber.get();
    }
    public String getBranchCode() {
        return branchCode.get();
    }
    public String getAccountType() {
        return AccountType.get();
    }
    public String getContactPostalCode() {
        return contactPostalCode.get();
    }
    public String getRelationshipToContact() {
        return relationshipToContact.get();
    }
    public String getEmailAddress() {
        return emailAddress.get();
    }
    public String getSenderIDType() {
        return senderIDType.get();
    }
    public String getSenderIDNumber() {
        return senderIDNumber.get();
    }
    public String getSenderIDExpirationDate() {
        return senderIDExpirationDate.get();
    }
    public String getSenderIDIssuingCountry() {
        return senderIDIssuingCountry.get();
    }
    public String getReceiverBankName() {
        return receiverBankName.get();
    }
    public String getReceiverBankLocation() {
        return receiverBankLocation.get();
    }
    public String getReceiverBranchName() {
        return receiverBranchName.get();
    }

    /**
     * Reset Methods for Contact Name / Address
     */
    public void resetNameAndAddress() {
        resetContactName();
        resetContactAddress();
    }

    /**
     * Reset Methods for Bank IFSC Code / Account Number
     */
    public void resetIFSCAndAccountNumber() {
        resetBankIFSCCode();
        resetBankAccountNumber();
    }

    private void resetContactName() { contactName.set(""); }

    private void resetContactAddress() { contactAddress.set(""); }

    private void resetBankIFSCCode() { bankIFSCCode.set(""); }

    private void resetBankAccountNumber() { bankAccountNumber.set(""); }

    /**
     * Get the Key's for JSON
     */
    public String getNameKey() {
        return name;
    }

    public String getAddressKey() {
        return address;
    }

    public String getIFSCKey() {
        return bankCode;
    }

    public String getAccountNumberKey() {
        return accountNumber;
    }

    public String getStatusKey() {
        return status;
    }

    public String getBankKey() {
        return bank;
    }

    public String getCountryKey() {
        return country;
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
        getTotalRGMTContactsObjectThreadLocal().set(tempObject);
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
    private ThreadLocal<JSONObject> getTotalRGMTContactsObjectThreadLocal() throws Exception {
        return totalRGMTContacts;
    }

    /**
     * Get transactions object
     * @return all transactions JSONObject
     * @throws Exception
     */
    public JSONObject getTotalRGMTContacts() throws Exception {
        return totalRGMTContacts.get();
    }

    /**
     * Get count of total contacts
     * @return count of contacts
     * @throws Exception
     */
    public int getTotalContactsCount() throws Exception {
        // Get total count of contacts added. Catch exception if no prior contacts added since size will be 0
        try {
            return ((JSONArray) getTotalRGMTContacts().get(contacts)).size();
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
        return (JSONObject) ((JSONArray) getTotalRGMTContacts().get(contacts)).get(index);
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
    public JSONObject getContactByAddress(String contactAddress) throws Exception {
        Logger.logAction(String.format("Get contact with address: %s", contactAddress));
        for (int i = 0; i < getTotalContactsCount(); i++) {
            JSONObject contact = getContact(i);
            if (contact.get(address).toString().equalsIgnoreCase(contactAddress)) {
                Logger.logComment(String.format("Found Contact with Address: '%s' --> '%s'", contactAddress, contact.toJSONString()));
                return contact;
            }
        }
        Logger.logWarning(String.format("Could NOT find contact with address: %s", contactAddress));
        throw new Exception(String.format("Could NOT find contact with address: %s", contactAddress));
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
        JSONArray allContacts = (JSONArray) getTotalRGMTContacts().get(contacts);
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
        JSONArray totalTransactions = (JSONArray) getTotalRGMTContacts().get(contacts);
        // Get only pending transactions into a temporary array
        for (int i = 0; i < totalTransactions.size(); i++) {
            if (getStatus(getContact(i)).equalsIgnoreCase(rgmtContactStatus.ADDED.toString())) {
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
        JSONArray totalTransactions = (JSONArray) getTotalRGMTContacts().get(contacts);
        // Get only pending transactions into a temporary array
        for (int i = 0; i < totalTransactions.size(); i++) {
            if (getStatus(getContact(i)).equalsIgnoreCase(rgmtContactStatus.DELETED.toString())) {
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
        contact.put(getAddressKey(), getContactAddress());
        contact.put(getIFSCKey(), getBankCode());
        contact.put(getAccountNumberKey(), getBankAccountNumber());
        contact.put(getStatusKey(), getTransactionStatus());
    }

    /**
     * Update Contact Name of transaction based older name
     *
     * @param name        - address
     * @param updatedContactName - updated Contact Name
     * @throws Exception
     */
    public void updateContactNameOfTransaction(String name, String updatedContactName) throws Exception {
        JSONObject transaction = getContactByName(name);
        transaction.put(getNameKey(), updatedContactName);
        Logger.logComment(String.format("Contact Name of Transaction with name '%s' updated --> %s", name, transaction.toJSONString()));
    }

    /**
     * Update Contact Address of transaction based older email
     *
     * @param email        - address of contact
     * @param updatedEmail - updated Address
     * @throws Exception
     */
    public void updateAddressOfTransaction(String address, String updatedAddress) throws Exception {
        JSONObject transaction = getContactByAddress(address);
        transaction.put(getAddressKey(), updatedAddress);
        Logger.logComment(String.format("Contact Address of Transaction with address '%s' updated --> %s", address, transaction.toJSONString()));
    }

    /**
     * Update Contact Status of transaction based email
     *
     * @param email        - email of contact
     * @param updatedStatus - updated status
     * @throws Exception
     */
    public void updateStatusOfTransaction(String name, String updatedStatus) throws Exception {
        JSONObject transaction = getContactByName(name);
        transaction.put(getStatusKey(), updatedStatus);
        Logger.logComment(String.format("Contact Status of Transaction with name '%s' updated --> %s", name, transaction.toJSONString()));
    }

    /**
     * Add individual contact to JSON Object
     * @param applicationType - app type
     * @param contactName - name
     * @param contactAddress - address
     * @param bankIFSCCode - ifsc
     * @param bankAccountNumber - accountNumber
     * @param contactStatus - status
     * @param string2
     * @param string
     * @return
     */
    public JSONObject addContactObject(String applicationType, String contactName, String contactAddress, String bankIFSCCode, String bankAccountNumber, String contactStatus, String nameBank, String nameCountry) {
        JSONObject contactObj = new JSONObject();

        contactObj.putIfAbsent(appType, applicationType);
        contactObj.put(name, contactName);
        contactObj.put(address, contactAddress);
        contactObj.put(bankCode, bankIFSCCode);
        contactObj.put(accountNumber, bankAccountNumber);
        contactObj.put(status,contactStatus);
        contactObj.put(bank,nameBank);
        contactObj.put(country,nameCountry);

        return contactObj;
    }

    /**
     * To Add a new contact to data object
     */
    public void addContactToDataObject() throws Exception {
        Logger.logAction("Add New Contact to Contacts Data object");
        JSONObject contactObj;
        setTransactionStatus(rgmtContactStatus.ADDED.toString());
        contactObj = addContactObject(AutomationData.getApplicationType(), getContactName(), getContactAddress(), getBankCode(), getBankAccountNumber(), getTransactionStatus(), getBankName(), getCountryName());
        createContactObject(contactObj);
        Logger.logComment(String.format("Contacts in Data Object --> %s", getTotalRGMTContacts()));
    }
}

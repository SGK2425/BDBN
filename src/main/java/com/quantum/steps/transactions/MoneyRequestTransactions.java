/**
 * Class to hold the Money Request transactions object. Has methods that create a dynamic JSON of all transactions during an execution session for Request Money flow.
 * Can be used to compare on Amount / Account / Message / Status / Confirmation Number / Contact details of all Money Requests
 * Created by: Roland Castelino on 24th June 2020
 */
package com.quantum.steps.transactions;

import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.testng.Assert;

import java.util.ArrayList;

@SuppressWarnings("unchecked")
public class MoneyRequestTransactions {

    //Key of JSONObject for individual transactions
    private final String transactions = "transactions";
    private final String amount = "amount";
    private final String account = "account";
    private final String contactName = "contactName";
    private final String contactEmail = "contactEmail";
    private final String message = "message";
    private final String senderEmail = "senderEmail";
    private final String status = "status";
    private final String confirmationNumber = "confirmationNumber";
    private final String appType = "appType";
    private final String requestDate = "requestDate";
    private final String requestExpiryDate = "requestExpiryDate";


    // Values of individual transactions
    private static ThreadLocal<String> sendEMTAmount = new ThreadLocal<>();
    private static ThreadLocal<String> sendEMTAccount = new ThreadLocal<>();
    private static ThreadLocal<String> sendEMTContactName = new ThreadLocal<>();
    private static ThreadLocal<String> sendEMTContactEmail = new ThreadLocal<>();
    private static ThreadLocal<String> sendEMTMessage = new ThreadLocal<>();
    private static ThreadLocal<String> sendEMTSenderEmail = new ThreadLocal<>();
    private static ThreadLocal<String> sendEMTStatus = new ThreadLocal<>();
    private static ThreadLocal<String> sendEMTConfirmationNumber = new ThreadLocal<>();
    private static ThreadLocal<Boolean> isContactAutoDeposit = new ThreadLocal<>();
    private static ThreadLocal<String> requestEMTDate = new ThreadLocal<>();
    private static ThreadLocal<String> requestEMTExpiryDate = new ThreadLocal<>();


    // Total Transactions JSON and JSONArray
    private static ThreadLocal<JSONObject> totalMoneyRequests = new ThreadLocal<>();
    private static ThreadLocal<JSONArray> moneyRequestArray = new ThreadLocal<>();

    /**
     * Enum to define Money Request transaction statuses
     */
    public enum transactionStatus {
        DEPOSITED("DEPOSITED"),
        IN_PROGRESS("IN PROGRESS"),
        CANCELLED("CANCELLED"),
        EXPIRED("EXPIRED"),
        INVALID_EMAIL("INVALID EMAIL"),
        DECLINED("DECLINED");

        private final String status;

        transactionStatus(final String status) {
            this.status = status;
        }

        @Override
        public String toString() {
            return status;
        }
    }

    /**
     * Setter methods for Amount / Account / Contact / Message / Status / Confirmation Number
     *
     * @param value
     */
    public void setAmount(String value) {
        value = "$" + value;
        Logger.logComment(String.format("Amount set to: %s", value));
        sendEMTAmount.set(value);
    }

    public void setAccount(String value) {
        Logger.logComment(String.format("Account set to: %s", value));
        sendEMTAccount.set(value);
    }

    public void setContactName(String value) {
        // contact name value via locator on mobile is different than olb
        try {
            if (AutomationData.getApplicationType().equals(AutomationData.ApplicationType.mobile)) {
                // Parse the contact to get name
                String[] nameSplit = value.split(" ");
                String contactName = "";
                for (String name : nameSplit) {
                    if (!name.contains("@")) {
                        contactName = String.format("%s %s", contactName, name).trim();
                    }
                }
                Logger.logComment(String.format("Contact / Recipient Name set to: %s", contactName));
                sendEMTContactName.set(contactName);
                return;
            } else if (AutomationData.getApplicationType().equals(AutomationData.ApplicationType.olb)) {
                sendEMTContactName.set(value);
                return;
            } else if (AutomationData.getApplicationType().equals(AutomationData.ApplicationType.web)) {
                sendEMTContactName.set(value);
                return;
            }
        } catch (Exception ex) {
            Logger.logComment(String.format("Exception while setting contact name in MoneyTransfer Object: %s", ex.getMessage()));
        }

        Assert.fail("getApplicationType() not set before calling setContactName()");
    }

    public void setContactEmail(String value) {
        // Parse the contact to get email
        String email = value;
        if (AutomationData.getApplicationType().equals(AutomationData.ApplicationType.mobile)) {
            try {
                String[] contactNameSplit = value.split(" ");
                email = (contactNameSplit[1].contains("@") ? contactNameSplit[1] : contactNameSplit[2]).trim();
                email = email.replaceAll("\\s", "");
            } catch (Exception ex) {
                Logger.logComment("Contact Email does NOT need parsing");
                email = value;
            }
        }
        Logger.logComment(String.format("Contact / Recipient Email set to: %s", email));
        sendEMTContactEmail.set(email);
    }

    public void setMessage(String value) {
        Logger.logComment(String.format("Message set to: %s", value));
        sendEMTMessage.set(value);
    }

    public void setSenderEmail(String value) {
        Logger.logComment(String.format("Sender Email set to: %s", value));
        sendEMTSenderEmail.set(value);
    }

    public void setStatus(String value) {
        Logger.logComment(String.format("Transaction status set to: %s", value));
        sendEMTStatus.set(value);
    }

    public void setConfirmationNumber(String value) {
        Logger.logComment(String.format("Confirmation Number set to: %s", value));
        sendEMTConfirmationNumber.set(value);
    }

    public void setRequestEMTDate(String value) {
        Logger.logComment(String.format("EMT Date set to: %s", value));
        requestEMTDate.set(value);
    }

    public void setRequestEMTExpiryDate(String value) {
        Logger.logComment(String.format("EMT Expiry Date set to: %s", value));
        requestEMTExpiryDate.set(value);
    }

    /**
     * Getter Methods for Amount / Account / Contact / Message / Sender Email / Status / Confirmation Number
     */
    public String getAmount() {
        return sendEMTAmount.get();
    }

    public String getAccount() {
        return sendEMTAccount.get();
    }

    public String getContactName() {
        return sendEMTContactName.get();
    }

    public String getContactEmail() {
        return sendEMTContactEmail.get();
    }

    public String getMessage() {
        return sendEMTMessage.get();
    }

    public String getSenderEmail() {
        return sendEMTSenderEmail.get();
    }

    public String getStatus() {
        return sendEMTStatus.get();
    }

    public String getConfirmationNumber() {
        return sendEMTConfirmationNumber.get();
    }

    public String getRequestEMTDate() {
        return requestEMTDate.get();
    }

    public String getRequestEMTExpiryDate() {
        return requestEMTExpiryDate.get();
    }

    /**
     * Reset Methods for Amount / Account / Contact / Message / Sender Email / Status / Confirmation Number
     */
    public void resetAll() {
        resetContactName();
        resetContactEmail();
        resetAmount();
        resetAccount();
        resetMessage();
        resetSenderEmail();
        resetStatus();
        resetConfirmationNumber();
        resetTransferDate();
        resetTransferExpiryDate();
//        resetApplicationType();
    }

    private void resetAmount() {
        sendEMTAmount.set("");
    }

    private void resetAccount() {
        sendEMTAccount.set("");
    }

    private void resetContactName() {
        sendEMTContactName.set("");
    }

    private void resetContactEmail() {
        sendEMTContactEmail.set("");
    }

    private void resetMessage() {
        sendEMTMessage.set("");
    }

    private void resetSenderEmail() {
        sendEMTSenderEmail.set("");
    }

    private void resetStatus() {
        sendEMTStatus.set("");
    }

    private void resetConfirmationNumber() {
        sendEMTConfirmationNumber.set("");
    }

    private void resetApplicationType() {
        AutomationData.setApplicationType("");
    }

    private void resetTransferDate() {
        requestEMTDate.set("");
    }

    private void resetTransferExpiryDate() {
        requestEMTExpiryDate.set("");
    }

    /**
     * Get the Key's for JSON
     */
    public String getAmountKey() {
        return amount;
    }

    public String getAccountKey() {
        return account;
    }

    public String getContactNameKey() {
        return contactName;
    }

    public String getContactEmailKey() {
        return contactEmail;
    }

    public String getStatusKey() {
        return status;
    }

    public String getSenderEmailKey() {
        return senderEmail;
    }

    public String getConfirmationKey() {
        return confirmationNumber;
    }

    public String getApplicationTypeKey() {
        return appType;
    }

    public String getMoneyRequestDateKey() {
        return requestDate;
    }

    public String getMoneyRequestExpiryDateKey() {
        return requestExpiryDate;
    }

    /**
     * To Create a Transaction Object during Money Requests
     *
     * @param singleTransaction - single transaction object (JSON Object)
     * @throws Exception
     */
    public void createTransactionObject(JSONObject singleTransaction) throws Exception {
        addTransactionToMoneyRequestArray(singleTransaction);
        addArrayToMoneyRequestObject();
    }

    /**
     * To add a transaction as a new entry in the existing JSONArray
     *
     * @param transaction
     * @throws Exception
     */
    private void addTransactionToMoneyRequestArray(JSONObject transaction) throws Exception {
        JSONArray tempArray = new JSONArray();

        // For 1st transaction, need to handle an empty JSONArray or null value
        if (getMoneyRequestArrayThreadLocal().get() == null) {
            Logger.logComment("Adding First Transaction");
        } else {
            Logger.logComment("Previous Transactions exist");
            tempArray = getMoneyRequestArrayThreadLocal().get();
        }
        tempArray.add(transaction);
        // Add transaction to existing JSONArray of transactions
        getMoneyRequestArrayThreadLocal().set(tempArray);
    }

    /**
     * To add the JSONArray of transactions into the final transactions JSONObject
     *
     * @throws Exception
     */
    private void addArrayToMoneyRequestObject() throws Exception {
        JSONObject tempObject = new JSONObject();
        tempObject.put(transactions, getMoneyRequestArrayThreadLocal().get());
        getTotalMoneyRequestObjectThreadLocal().set(tempObject);
    }

    /**
     * Get transactions object
     *
     * @return all transactions JSONObject
     * @throws Exception
     */
    public JSONObject getTotalMoneyRequests() throws Exception {
        return totalMoneyRequests.get();
    }

    /**
     * Get JSONArray of all transactions
     *
     * @return all transactions JSONArray
     * @throws Exception
     */
    private JSONArray getMoneyRequestArray() throws Exception {
        return getMoneyRequestArrayThreadLocal().get();
    }

    /**
     * ThreadLocal value of transactions JSONObject
     *
     * @return
     * @throws Exception
     */
    private ThreadLocal<JSONArray> getMoneyRequestArrayThreadLocal() throws Exception {
        return moneyRequestArray;
    }

    /**
     * ThreadLocal value of transactions JSONArray
     *
     * @return
     * @throws Exception
     */
    private ThreadLocal<JSONObject> getTotalMoneyRequestObjectThreadLocal() throws Exception {
        return totalMoneyRequests;
    }

    /**
     * Add individual Money Transfer transactions to JSONObject
     *
     * @param moneyRequestAmount             - amount
     * @param moneyRequestAccount            - account
     * @param moneyRequestContactName        - contact name
     * @param moneyRequestContactEmail       - contact email
     * @param moneyRequestMessage            - message
     * @param moneyRequestSenderEmail        - sender email
     * @param moneyRequestStatus             - status
     * @param moneyRequestConfirmationNumber - confirmation number
     * @param moneyRequestDate               - request Date
     * @param moneyRequestExpiryDate         - request Expiry Date
     * @return JSONObject of individual transaction
     */
    public JSONObject addTransaction(String applicationType, String moneyRequestAmount, String moneyRequestAccount,
                                     String moneyRequestContactName, String moneyRequestContactEmail, String moneyRequestMessage, String moneyRequestSenderEmail,
                                     String moneyRequestStatus, String moneyRequestConfirmationNumber, String moneyRequestDate, String moneyRequestExpiryDate) {
        JSONObject transactionObj = new JSONObject();

        transactionObj.putIfAbsent(appType, applicationType);
        transactionObj.put(amount, moneyRequestAmount);
        transactionObj.put(account, moneyRequestAccount);
        transactionObj.put(contactName, moneyRequestContactName);
        transactionObj.put(contactEmail, moneyRequestContactEmail);
        transactionObj.put(message, moneyRequestMessage);
        transactionObj.put(senderEmail, moneyRequestSenderEmail);
        transactionObj.put(status, moneyRequestStatus);
        transactionObj.put(confirmationNumber, moneyRequestConfirmationNumber);
        transactionObj.put(requestDate, moneyRequestDate);
        transactionObj.put(requestExpiryDate, moneyRequestExpiryDate);

        return transactionObj;
    }

    /**
     * Get count of total money request transactions
     *
     * @return count of transactions
     * @throws Exception
     */
    public int getTotalMoneyRequestCount() throws Exception {
        return ((JSONArray) getTotalMoneyRequests().get(transactions)).size();
    }

    /**
     * Get Pending Transactions in JSON object
     *
     * @return get the JSON object of Pending Transactions
     * @throws Exception
     */
    public JSONObject getPendingTransactions() throws Exception {
        // Get total transactions
        JSONArray totalTransactions = (JSONArray) getTotalMoneyRequests().get(transactions);
        JSONArray tempArray = new JSONArray();
        // Get only pending transactions into a temporary array
        for (int i = 0; i < totalTransactions.size(); i++) {
            if (getStatus(getTransaction(i)).equalsIgnoreCase(transactionStatus.IN_PROGRESS.toString())) {
                tempArray.add(getTransaction(i));
            }
        }
        // Create a new pending transactions JSONObject
        JSONObject pendingTransactions = new JSONObject();
        pendingTransactions.put(transactions, tempArray);

        return pendingTransactions;
    }

    /**
     * Get all transactions that need to be cancelled. Status of these will be - Pending / Invalid Email / Rejected
     *
     * @return get the JSON object of Pending / Invalid Email / Rejected Transactions
     * @throws Exception
     */
    public JSONObject getTransactionsToBeCancelled() throws Exception {
        // Get total transactions
        JSONArray totalTransactions = (JSONArray) getTotalMoneyRequests().get(transactions);
        JSONArray tempArray = new JSONArray();
        // Get only Pending / Invalid Email / Rejected transactions into a temporary array
        for (int i = 0; i < totalTransactions.size(); i++) {
            if (getStatus(getTransaction(i)).equalsIgnoreCase(transactionStatus.IN_PROGRESS.toString()) ||
                    getStatus(getTransaction(i)).equalsIgnoreCase(transactionStatus.INVALID_EMAIL.toString()) ||
                    getStatus(getTransaction(i)).equalsIgnoreCase(transactionStatus.DECLINED.toString())) {
                tempArray.add(getTransaction(i));
            }
        }
        // Create a new Pending / Invalid Email / Rejected transactions JSONObject
        JSONObject toBeCancelledTransactions = new JSONObject();
        toBeCancelledTransactions.put(transactions, tempArray);

        return toBeCancelledTransactions;
    }

    /**
     * Get count of only Pending / Invalid Email / Rejected Transactions
     *
     * @return count of Pending / Invalid Email / Rejected transactions
     * @throws Exception
     */
    public int getCountOfMoneyRequestsToBeCancelled() throws Exception {
        int count = ((JSONArray) getTransactionsToBeCancelled().get(transactions)).size();
        Logger.logComment(String.format("Count of Pending / Invalid Email / Rejected EMT Money Requests: %s", count));
        return count;
    }

    /**
     * Get count of only Pending Transactions
     *
     * @return count of pending transactions
     * @throws Exception
     */
    public int getCountOfPendingMoneyRequests() throws Exception {
        int count = ((JSONArray) getPendingTransactions().get(transactions)).size();
        Logger.logComment(String.format("Count of Pending EMT Money Requests: %s", count));
        return count;
    }

    /**
     * Get individual transactions by index
     *
     * @param index - individual transaction number
     * @return - JSONObject of individual transaction
     * @throws Exception
     */
    private JSONObject getTransaction(int index) throws Exception {
        return (JSONObject) ((JSONArray) getTotalMoneyRequests().get(transactions)).get(index);
    }

    /**
     * Get an individual Pending Transaction
     *
     * @param index index of transaction
     * @return individual transaction
     * @throws Exception
     */
    private JSONObject getPendingTransaction(int index) throws Exception {
        return (JSONObject) ((JSONArray) getPendingTransactions().get(transactions)).get(index);
    }

    /**
     * Get an individual Pending / Invalid Email / Rejected Transaction
     *
     * @param index index of transaction
     * @return individual transaction
     * @throws Exception
     */
    private JSONObject getTransactionToCancel(int index) throws Exception {
        return (JSONObject) ((JSONArray) getTransactionsToBeCancelled().get(transactions)).get(index);
    }

    /**
     * Get Amount of an individual transaction
     *
     * @param transaction - individual transaction object
     * @return - amount
     * @throws Exception
     */
    private String getAmount(JSONObject transaction) throws Exception {
        return transaction.get(amount).toString();
    }

    /**
     * Get Account of an individual transaction
     *
     * @param transaction - individual transaction object
     * @return - account
     * @throws Exception
     */
    private String getAccount(JSONObject transaction) throws Exception {
        return transaction.get(account).toString();
    }

    /**
     * Get Status of an individual transaction
     *
     * @param transaction - individual transaction object
     * @return - status
     * @throws Exception
     */
    private String getStatus(JSONObject transaction) throws Exception {
        return transaction.get(status).toString();
    }

    /**
     * Get Confirmation Number of an individual transaction
     *
     * @param transaction - individual transaction object
     * @return - confirmation number
     * @throws Exception
     */
    private String getConfirmationNumber(JSONObject transaction) throws Exception {
        return transaction.get(confirmationNumber).toString();
    }

    /**
     * Get list of all pending confirmation numbers
     *
     * @return List of pending confirmation numbers
     * @throws Exception
     */
    public ArrayList<String> getAllPendingConfirmationNumbers() throws Exception {
        ArrayList<String> allPendingConfirmationNumbers = new ArrayList<>();

        for (int i = 0; i < getCountOfPendingMoneyRequests(); i++) {
            allPendingConfirmationNumbers.add(getConfirmationNumber(getPendingTransaction(i)));
        }
        return allPendingConfirmationNumbers;
    }

    /**
     * Get list of all Pending / Invalid Email / Rejected confirmation numbers
     *
     * @return List of Pending / Invalid Email / Rejected confirmation numbers
     * @throws Exception
     */
    public ArrayList<String> getAllConfirmationNumbersToBeCancelled() throws Exception {
        ArrayList<String> allConfirmationNumbersToBeCancelled = new ArrayList<>();

        for (int i = 0; i < getCountOfMoneyRequestsToBeCancelled(); i++) {
            allConfirmationNumbersToBeCancelled.add(getConfirmationNumber(getTransactionToCancel(i)));
        }
        return allConfirmationNumbersToBeCancelled;
    }

    /**
     * Get list of all statuses to be cancelled
     *
     * @return List of statuses to be cancelled
     * @throws Exception
     */
    public ArrayList<String> getAllStatusesToBeCancelled() throws Exception {
        ArrayList<String> allStatusesToCancel = new ArrayList<>();

        for (int i = 0; i < getCountOfMoneyRequestsToBeCancelled(); i++) {
            allStatusesToCancel.add(getStatus(getTransactionToCancel(i)));
        }
        return allStatusesToCancel;
    }

    /**
     * Update status of transaction based confirmation number
     *
     * @param emtConfirmationNumber - transaction confirmation number
     * @param updatedStatus         - new status
     * @throws Exception
     */
    public void updateStatusOfTransaction(String emtConfirmationNumber, String updatedStatus) throws Exception {
        JSONObject transaction = getTransactionForConfirmationNumber(emtConfirmationNumber);
        transaction.put(status, updatedStatus);
        Logger.logComment(String.format("Status of Transaction with Confirmation Number '%s' updated --> %s", emtConfirmationNumber, transaction.toJSONString()));
    }


    /**
     * Get amount for transaction with specific confirmation number
     *
     * @param historyConfirmationNumber - confirmation number
     * @return - amount for that confirmation number
     * @throws Exception
     */
    public String getAmount(String historyConfirmationNumber) throws Exception {
        Logger.logAction(String.format("Get amount of transaction with confirmation number: %s", historyConfirmationNumber));
        return getTransactionForConfirmationNumber(historyConfirmationNumber).get(amount).toString();
    }

    /**
     * Get Transaction JSONObject for a specific Confirmation Number
     *
     * @param historyConfirmationNumber - confirmation number
     * @return - JSONObject for an individual transaction matching the confirmation number
     * @throws Exception
     */
    public JSONObject getTransactionForConfirmationNumber(String historyConfirmationNumber) throws Exception {
        Logger.logAction(String.format("Get transaction with confirmation number: %s", historyConfirmationNumber));
        for (int i = 0; i < getTotalMoneyRequestCount(); i++) {
            JSONObject transaction = getTransaction(i);
            if (transaction.get(confirmationNumber).toString().equalsIgnoreCase(historyConfirmationNumber)) {
                Logger.logComment(String.format("Found transaction with confirmation: '%s' --> '%s'", historyConfirmationNumber, transaction.toJSONString()));
                return transaction;
            }
        }
        Logger.logWarning(String.format("Could NOT find transaction with confirmation number: %s", historyConfirmationNumber));
        throw new Exception(String.format("Could NOT find transaction with confirmation number: %s", historyConfirmationNumber));
    }


    /*
    TODO: Example methods to demonstrate the use of Money Transfer Transactions Class - can be removed in future once the transactions object is implemented completely.
    *************************** DEMO - START ***************************
   */
    public void enterAmount(String value) {
        Logger.logAction(String.format("Entering Amount: '%s'", value));
        setAmount(value);
    }

    public void selectAccount(String value) {
        Logger.logAction(String.format("Selecting Account: '%s'", value));
        setAccount(value);
    }

    public void selectContact(String value) {
        Logger.logAction(String.format("Selecting Contact: '%s'", value));
        setContactName(value);
        setContactEmail(value);
    }

    public void enterMessage(String value) {
        Logger.logAction(String.format("Entering Message: '%s'", value));
        setMessage(value);
    }


    /**
     * Test Case 1: Send Money Request happy path
     */
    public void testMoneyRequestFirst() throws Exception {
        AutomationData.setApplicationType(AutomationData.ApplicationType.mobile);
        selectContact("Roland roland@bmo.com");
        enterAmount("43.23");
        selectAccount("Checking-3352");
        enterMessage("This is the first transaction");
        setStatus(transactionStatus.IN_PROGRESS.toString());
        setConfirmationNumber("CXHJG7");
        setRequestEMTDate("Jan 01,1997");
        setRequestEMTExpiryDate("Jan 15,1997");
        sendEMT();
    }

    /**
     * Test Case 2: Send Money Request with Edit values
     */
    public void testMoneyRequestSecond() throws Exception {
        AutomationData.setApplicationType(AutomationData.ApplicationType.olb);
        selectContact("Rama rama@bmo.com");
        enterAmount("32.98");
        selectAccount("Savings-3403");
        enterMessage("This is the second transaction");
        setStatus(transactionStatus.IN_PROGRESS.toString());

        selectContact("Rama Gmail rama@gmail.com");
        enterAmount("1000.00");
        selectAccount("Savings-5403");
        setStatus(transactionStatus.IN_PROGRESS.toString());
        setConfirmationNumber("HDGSJ3");
        setRequestEMTDate("Jan 01,1998");
        setRequestEMTExpiryDate("Jan 15,1997");
        sendEMT();

        JSONObject lastTransaction = (JSONObject) getMoneyRequestArray().get(getMoneyRequestArray().size() - 1);
//        cancelEMT(lastTransaction);
    }

    /**
     * To Send an EMT via Mobile using Send EMT Submission
     */
    public void sendEMT() throws Exception {
        Logger.logAction("Select Send INTERAC e-Transfer Button to submit the money transfer");
        JSONObject sendEMTObj = new JSONObject();
        sendEMTObj = addTransaction(AutomationData.getApplicationType(), getAmount(), getAccount(), getContactName(), getContactEmail(), getMessage(), getSenderEmail(), getStatus(), getConfirmationNumber(), getRequestEMTDate(), getRequestEMTExpiryDate());
        createTransactionObject(sendEMTObj);
        resetAll();
    }

    /**
     * To Cancel an EMT via History
     *
     * @param transaction
     */
    public void cancelEMT(JSONObject transaction) {
        Logger.logComment("Transaction Status is: " + transaction.get(status));
        Logger.logAction("Cancelled EMT transaction");
        transaction.put(status, transactionStatus.CANCELLED.toString());
    }

    /*
     *************************** DEMO - END ***************************
     */

    public static void main(String[] args) throws Exception {

        MoneyRequestTransactions moneyRequest = new MoneyRequestTransactions();

        JSONArray totalTransactions;
        JSONObject singleTransaction;

        // Execute Test Scenarios
        moneyRequest.testMoneyRequestFirst();
        moneyRequest.testMoneyRequestSecond();


        Logger.logComment("Total Money Request Transaction JSON object : " + moneyRequest.getTotalMoneyRequests().toJSONString());

        totalTransactions = (JSONArray) moneyRequest.getTotalMoneyRequests().get(moneyRequest.transactions);
        Logger.logComment("Number of Money Request Transactions : " + totalTransactions.size());

        singleTransaction = (JSONObject) totalTransactions.get(0);
        Logger.logComment("Account of 1st Transaction: " + singleTransaction.get(moneyRequest.account));

        singleTransaction = (JSONObject) totalTransactions.get(1);
        Logger.logComment("Contact of 2nd Transaction: " + singleTransaction.get(moneyRequest.contactName));
        Logger.logComment("Transaction Status of 2nd Transaction: " + singleTransaction.get(moneyRequest.status));
        Logger.logComment("COUNT: " + moneyRequest.getAllPendingConfirmationNumbers());
        moneyRequest.updateStatusOfTransaction("HDGSJ3", transactionStatus.CANCELLED.toString());
        Logger.logComment(moneyRequest.getTotalMoneyRequests().toJSONString());
    }
}


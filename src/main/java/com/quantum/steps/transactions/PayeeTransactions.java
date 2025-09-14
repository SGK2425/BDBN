/**
 * Class to hold the Money Request transactions object. Has methods that create a dynamic JSON of all transactions during an execution session for Request Money flow.
 * Can be used to compare on Amount / Account / Message / Status / Confirmation Number / Contact details of all Money Requests
 * Created by: Roland Castelino on 24th June 2020
 */
package com.quantum.steps.transactions;

import com.quantum.steps.Logger;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.testng.Assert;

@SuppressWarnings("unchecked")
public class PayeeTransactions {

    //Key of JSONObject for individual transactions
    private final String transactions = "transactions";
    private final String searchPayeeInput = "searchPayeeInput";
    private final String payeeBillerID = "payeeBillerID";
    private final String payeeName = "payeeName";
    private final String payeeNickName = "payeeNickName";
    private final String payeeAccountNumber = "payeeAccountNumber";
    private final String isPayeeMasked = "isPayeeMasked";
    private final String status = "status";


    // Values of individual transactions
    private static ThreadLocal<String> transactionPayeeSearchApiInput = new ThreadLocal<>();
    private static ThreadLocal<String> transactionPayeeSearchInput = new ThreadLocal<>();
    private static ThreadLocal<String> transactionPayeeBillerID = new ThreadLocal<>();
    private static ThreadLocal<String> transactionPayeeNickName = new ThreadLocal<>();
    private static ThreadLocal<String> transactionPayeeName = new ThreadLocal<>();
    private static ThreadLocal<String> transactionPayeeAccountNumber = new ThreadLocal<>();
    private static ThreadLocal<Boolean> transactionPayeeMasked = new ThreadLocal<>();
    private static ThreadLocal<String> transactionPayeeStatus = new ThreadLocal<>();

    /**
     * Getter Methods for individual transactions elements
     */
    public String getPayeeSearchApiInput() {
        return transactionPayeeSearchApiInput.get();
    }

    public String getPayeeSearchInput() {
        return transactionPayeeSearchInput.get();
    }

    public String getPayeeBillerID() {
        return transactionPayeeBillerID.get();
    }

    public String getPayeeNickName() {
        return transactionPayeeNickName.get();
    }

    public String getPayeeName() {
        return transactionPayeeName.get();
    }

    public String getPayeeAccountNumber() {
        return transactionPayeeAccountNumber.get();
    }

    public boolean getPayeeMasked() {
        return transactionPayeeMasked.get();
    }

    public String getPayeeCurrentStatus() {
        return transactionPayeeStatus.get();
    }


    /**
     * Setter methods for individual transactions Keys
     *
     * @param value
     */
    public void setPayeeSearchApiInput(String value) {
        Logger.logComment(String.format("Payee Search API input criteria set to: %s", value));
        PayeeTransactions.transactionPayeeSearchApiInput.set(value);
    }

    public void setPayeeSearchInput(String value) {
        Logger.logComment(String.format("Payee Search Input set to: %s", value));
        PayeeTransactions.transactionPayeeSearchInput.set(value);
    }

    public void setPayeeBillerID(String value) {
        Logger.logComment(String.format("Payee Biller ID set to: %s", value));
        PayeeTransactions.transactionPayeeBillerID.set(value);
    }

    public void setPayeeNickName(String value) {
        Logger.logComment(String.format("Payee Nick Name set to: %s", value));
        PayeeTransactions.transactionPayeeNickName.set(value);
    }

    public void setPayeeName(String value) {
        Logger.logComment(String.format("Payee Name set to: %s", value));
        PayeeTransactions.transactionPayeeName.set(value);
    }

    public void setPayeeAccountNumber(String value) {
        Logger.logComment(String.format("Payee Account Number set to: %s", value));
        PayeeTransactions.transactionPayeeAccountNumber.set(value);
    }

    public void setPayeeMasked(Boolean value) {
        Logger.logComment(String.format("Payee Masked status set to: %s", value));
        PayeeTransactions.transactionPayeeMasked.set(value);
    }

    public void setPayeeCurrentStatus(String value) {
        Logger.logComment(String.format("Payee current status set to: %s", value));
        PayeeTransactions.transactionPayeeStatus.set(value);
    }

    // Total Transactions JSON and JSONArray
    private static ThreadLocal<JSONObject> totalPayees = new ThreadLocal<>();
    private static ThreadLocal<JSONArray> payeesArray = new ThreadLocal<>();

    /**
     * Enum to define Bill Payment transaction statuses
     */
    public enum payeeStatus {
        ADDED("ADDED"),
        DELETED("DELETED");

        private final String status;

        payeeStatus(final String status) {
            this.status = status;
        }

        @Override
        public String toString() {
            return status;
        }
    }

    /**
     * Reset Methods for Bill Payment Individual transaction elements
     */
    public void resetAll() {
        resetPayeeSearchAPIInput();
        resetPayeeSearchInput();
        resetPayeeBillerID();
        resetPayeeNickName();
        resetPayeeName();
        resetPayeeAccountNumber();
        resetPayeeMasked();
        resetPayeeStatus();
    }

    public static void resetPayeeSearchAPIInput() {
        PayeeTransactions.transactionPayeeSearchApiInput.set("");
    }

    public static void resetPayeeSearchInput() {
        PayeeTransactions.transactionPayeeSearchInput.set("");
    }

    public static void resetPayeeBillerID() {
        PayeeTransactions.transactionPayeeBillerID.set("");
    }

    public static void resetPayeeNickName() {
        PayeeTransactions.transactionPayeeNickName.set("");
    }

    public static void resetPayeeName() {
        PayeeTransactions.transactionPayeeName.set("");
    }

    public static void resetPayeeAccountNumber() {
        PayeeTransactions.transactionPayeeAccountNumber.set("");
    }

    public static void resetPayeeMasked() {
        PayeeTransactions.transactionPayeeMasked.set(false);
    }

    public static void resetPayeeStatus() {
        PayeeTransactions.transactionPayeeStatus.set("");
    }


    public String getPayeeNameFromTransaction(JSONObject transaction) {
        return (String) transaction.get(payeeName);
    }

    public String getSearchPayeeBillerIDFromTransaction(JSONObject transaction) {
        return (String) transaction.get(payeeBillerID);
    }

    public String getPayeeNickNameFromTransaction(JSONObject transaction) {
        return (String) transaction.get(payeeNickName);
    }

    public String getPayeeAccountNumberFromTransaction(JSONObject transaction) {
        return (String) transaction.get(payeeAccountNumber);
    }

    public boolean getIsPayeeMaskedFromTransaction(JSONObject transaction) {
        return (Boolean) transaction.get(isPayeeMasked);
    }

    public String getStatusFromTransaction(JSONObject transaction) {
        return (String) transaction.get(status);
    }

    /**
     * To Create a Transaction Object during Bill Payment
     *
     * @param singleTransaction - single transaction object (JSON Object)
     * @throws Exception
     */
    public void createTransactionObject(JSONObject singleTransaction) throws Exception {
        addTransactionToPayeeArray(singleTransaction);
        addArrayToPayeeObject();
    }

    /**
     * To add a transaction as a new entry in the existing JSONArray
     *
     * @param transaction
     * @throws Exception
     */
    private void addTransactionToPayeeArray(JSONObject transaction) throws Exception {
        JSONArray tempArray = new JSONArray();

        // For 1st transaction, need to handle an empty JSONArray or null value
        if (getPayeeArrayThreadLocal().get() == null) {
            Logger.logComment("Adding First Transaction");
        } else {
            Logger.logComment("Previous Transactions exist");
            tempArray = getPayeeArrayThreadLocal().get();
        }
        tempArray.add(transaction);
        // Add transaction to existing JSONArray of transactions
        getPayeeArrayThreadLocal().set(tempArray);
    }

    /**
     * To add the JSONArray of transactions into the final transactions JSONObject
     *
     * @throws Exception
     */
    private void addArrayToPayeeObject() throws Exception {
        JSONObject tempObject = new JSONObject();
        tempObject.put(transactions, getPayeeArrayThreadLocal().get());
        getTotalPayeeObjectThreadLocal().set(tempObject);
    }

    /**
     * Get transactions object
     *
     * @return all transactions JSONObject
     * @throws Exception
     */
    public JSONObject getTotalPayees() throws Exception {
        return totalPayees.get();
    }

    /**
     * ThreadLocal value of transactions JSONObject
     *
     * @return
     */
    private ThreadLocal<JSONArray> getPayeeArrayThreadLocal() {
        return payeesArray;
    }

    /**
     * ThreadLocal value of transactions JSONArray
     *
     * @return
     */
    private ThreadLocal<JSONObject> getTotalPayeeObjectThreadLocal() {
        return totalPayees;
    }

    /**
     * Add Payee Transaction Object
     *
     * @param transactionPayeeName
     * @param transactionPayeeBillerID
     * @param transactionPayeeNickName
     * @param transactionPayeeAccountNumber
     * @param transactionPayeeIsMasked
     * @param transactionPayeeStatus
     * @return
     */
    public JSONObject addTransaction(String transactionPayeeName, String transactionPayeeBillerID, String transactionPayeeNickName, String transactionPayeeAccountNumber,
                                     boolean transactionPayeeIsMasked, String transactionPayeeStatus) {
        JSONObject transactionObj = new JSONObject();
        transactionObj.put(payeeName, transactionPayeeName);
        transactionObj.put(payeeBillerID, transactionPayeeBillerID);
        transactionObj.put(payeeNickName, transactionPayeeNickName);
        transactionObj.put(payeeAccountNumber, transactionPayeeAccountNumber);
        transactionObj.put(isPayeeMasked, transactionPayeeIsMasked);
        transactionObj.put(status, transactionPayeeStatus);

        return transactionObj;
    }

    /**
     * Get count of total Payees
     *
     * @return count of transactions
     * @throws Exception
     */
    public int getTotalPayeesCount() throws Exception {
        if (getTotalPayees() != null) {
            return ((JSONArray) getTotalPayees().get(transactions)).size();
        }
        return 0;
    }

    /**
     * Get Added Status Transactions in JSON object
     *
     * @return get the JSON object of Pending Transactions
     * @throws Exception
     */
    public JSONObject getAddedStatusTransactions() throws Exception {
        // Get total transactions
        JSONArray totalTransactions = (JSONArray) getTotalPayees().get(transactions);
        JSONArray tempArray = new JSONArray();
        // Get only pending transactions into a temporary array
        for (int i = 0; i < totalTransactions.size(); i++) {
            if (getStatus(getTransaction(i)).equalsIgnoreCase(payeeStatus.ADDED.toString())) {
                tempArray.add(getTransaction(i));
            }
        }
        // Create a new pending transactions JSONObject
        JSONObject pendingTransactions = new JSONObject();
        pendingTransactions.put(transactions, tempArray);
        return pendingTransactions;
    }

    /**
     * Get Deleted Status Transactions in JSON object
     *
     * @return get the JSON object of Pending Transactions
     * @throws Exception
     */
    public JSONObject getDeletedStatusTransactions() throws Exception {
        // Get total transactions
        JSONArray totalTransactions = (JSONArray) getTotalPayees().get(transactions);
        JSONArray tempArray = new JSONArray();
        // Get only pending transactions into a temporary array
        for (int i = 0; i < totalTransactions.size(); i++) {
            if (getStatus(getTransaction(i)).equalsIgnoreCase(payeeStatus.DELETED.toString())) {
                tempArray.add(getTransaction(i));
            }
        }
        // Create a new pending transactions JSONObject
        JSONObject pendingTransactions = new JSONObject();
        pendingTransactions.put(transactions, tempArray);
        return pendingTransactions;
    }

    /**
     * Get count of only Added Transactions
     *
     * @return count of pending transactions
     * @throws Exception
     */
    public int getCountOfAddedStatusPayees() throws Exception {
        int count = ((JSONArray) getAddedStatusTransactions().get(transactions)).size();
        Logger.logComment(String.format("Count of Added Payees: %s", count));
        return count;
    }

    /**
     * Get count of only Deleted Transactions
     *
     * @return count of pending transactions
     * @throws Exception
     */
    public int getCountOfDeletedStatusPayees() throws Exception {
        int count = ((JSONArray) getDeletedStatusTransactions().get(transactions)).size();
        Logger.logComment(String.format("Count of Deleted Payees: %s", count));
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
        return (JSONObject) ((JSONArray) getTotalPayees().get(transactions)).get(index);
    }

    /**
     * Get an individual Added Transaction
     *
     * @param index index of transaction
     * @return individual transaction
     * @throws Exception
     */
    private JSONObject getAddedTransaction(int index) throws Exception {
        return (JSONObject) ((JSONArray) getAddedStatusTransactions().get(transactions)).get(index);
    }

    /**
     * Get an individual Deleted Transaction
     *
     * @param index index of transaction
     * @return individual transaction
     * @throws Exception
     */
    private JSONObject getTransactionToDelete(int index) throws Exception {
        return (JSONObject) ((JSONArray) getDeletedStatusTransactions().get(transactions)).get(index);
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
     * Return a single transaction object in Added Status
     * @return
     * @throws Exception
     */
    public JSONObject getAddedPayee() throws Exception {
        int addedPayee = getCountOfAddedStatusPayees();
        Assert.assertTrue(addedPayee == 1, "The method is designed to fetch 1 record as of now if more than 1 transaction needs to modified this method should not be used");
        return getAddedTransaction(0);
    }


    /**
     * Return a single transaction object in Deleted Status
     * @return
     * @throws Exception
     */
    public JSONObject getDeletedPayee() throws Exception {
        int addedPayee = getCountOfDeletedStatusPayees();
        Assert.assertTrue(addedPayee == 1, "The method is designed to fetch 1 record as of now if more than 1 transaction needs to modified this method should not be used");
        return getTransactionToDelete(0);
    }

    /**
     * Get Transaction JSONObject for a specific nickName
     *
     * @param accountNumber - Account Number
     * @return - JSONObject for an individual transaction matching the nick name
     * @throws Exception
     */
    public JSONObject getTransactionForPayeeAccountNumber(String accountNumber) throws Exception {
        Logger.logAction(String.format("Get transaction with nick name: %s", accountNumber));
        for (int i = 0; i < getTotalPayeesCount(); i++) {
            JSONObject transaction = getTransaction(i);
            if (transaction.get(payeeAccountNumber).toString().equals(accountNumber)) {
                Logger.logComment(String.format("Found transaction with account number: '%s' --> '%s'", accountNumber, transaction.toJSONString()));
                return transaction;
            }
        }
        Logger.logWarning(String.format("Could NOT find transaction with account number: %s", accountNumber));
        return null;
    }

    /**
     * Update status of transaction based accountNumber
     *
     * @param accountNumber - transaction accountNumber
     * @param updatedStatus - new status
     * @throws Exception
     */
    public void updateStatusOfTransaction(String accountNumber, String updatedStatus) throws Exception {
        JSONObject transaction = getTransactionForPayeeAccountNumber(accountNumber);
        if (transaction != null) {
            transaction.put(status, updatedStatus);
            Logger.logComment(String.format("Status of Transaction with accountNumber '%s' updated --> %s", accountNumber, transaction.toJSONString()));
        }
    }

    /**
     * Update Payee Name of transaction based accountNumber
     *
     * @param accountNumber        - transaction accountNumber
     * @param transactionPayeeName - payee Name
     * @throws Exception
     */
    public void updatePayeeNameOfTransaction(String accountNumber, String transactionPayeeName) throws Exception {
        JSONObject transaction = getTransactionForPayeeAccountNumber(accountNumber);
        transaction.put(payeeName, transactionPayeeName);
        Logger.logComment(String.format("Payee Name of Transaction with accountNumber '%s' updated --> %s", accountNumber, transaction.toJSONString()));
    }

    /**
     * Update Account Number of transaction based older accountNumber
     *
     * @param accountNumber        - transaction accountNumber
     * @param updatedAccountNumber - payee Name
     * @throws Exception
     */
    public void updateAccountNumberOfTransaction(String accountNumber, String updatedAccountNumber) throws Exception {
        JSONObject transaction = getTransactionForPayeeAccountNumber(accountNumber);
        transaction.put(payeeAccountNumber, updatedAccountNumber);
        Logger.logComment(String.format("Account Number of Transaction with accountNumber '%s' updated --> %s", accountNumber, transaction.toJSONString()));
    }

    /**
     * Update Masked status of transaction based accountNumber
     *
     * @param accountNumber - transaction accountNumber
     * @param maskedStatus  - payee Name
     * @throws Exception
     */
    public void updateMaskedStatusOfTransaction(String accountNumber, boolean maskedStatus) throws Exception {
        JSONObject transaction = getTransactionForPayeeAccountNumber(accountNumber);
        transaction.put(isPayeeMasked, maskedStatus);
        Logger.logComment(String.format("Masked status of Transaction with accountNumber '%s' updated --> %s", accountNumber, transaction.toJSONString()));
    }

    /**
     * Update Payee NickName of transaction based accountNumber
     *
     * @param accountNumber            - transaction accountNumber
     * @param transactionPayeeNickName - payee Nick Name
     * @throws Exception
     */
    public void updateNickNameOfTransaction(String accountNumber, String transactionPayeeNickName) throws Exception {
        JSONObject transaction = getTransactionForPayeeAccountNumber(accountNumber);
        transaction.put(payeeNickName, transactionPayeeNickName);
        Logger.logComment(String.format("Nick Name of Transaction with accountNumber '%s' updated --> %s", accountNumber, transaction.toJSONString()));
    }

    /*
    TODO: Example methods to demonstrate the use of Payee Transactions Class - can be removed in future once the transactions object is implemented completely.
    *************************** DEMO - START ***************************
   */

    /**
     * Test Case 1: Add 1 Payee to the object
     */
    public void testMoneyRequestFirst() throws Exception {
        setPayeeName("TESTING");
        setPayeeBillerID("123344");
        setPayeeAccountNumber("33334442333");
        setPayeeNickName("TEST Payee1");
        setPayeeMasked(false);
        setPayeeCurrentStatus(payeeStatus.ADDED.toString());
        addPayee();
    }

    /**
     * Test Case 2: Add another Payee to the object
     */
    public void testMoneyRequestSecond() throws Exception {
        setPayeeName("TESTING");
        setPayeeBillerID("1233456774");
        setPayeeAccountNumber("3333422342333");
        setPayeeNickName("TEST Payee2");
        setPayeeMasked(true);
        setPayeeCurrentStatus(payeeStatus.ADDED.toString());
        addPayee();
    }

    /**
     * To Add Payee to the Transaction Object
     */
    public void addPayee() throws Exception {
        Logger.logAction("Sending Bill Payment Transaction Mock Object");
        JSONObject sendBillPaymentObj;
        sendBillPaymentObj = addTransaction(getPayeeName(), getPayeeBillerID(), getPayeeNickName(), getPayeeAccountNumber(),
                getPayeeMasked(), getPayeeCurrentStatus());
        createTransactionObject(sendBillPaymentObj);
        resetAll();
    }



    /*
     *************************** DEMO - END ***************************
     */

    public static void main(String[] args) throws Exception {

        PayeeTransactions payeeTransactions = new PayeeTransactions();

        JSONArray totalTransactions;
        JSONObject singleTransaction;

        // Execute Test Scenarios
        payeeTransactions.testMoneyRequestFirst();
        payeeTransactions.testMoneyRequestSecond();


        Logger.logComment("Total Payee JSON object : " + payeeTransactions.getTotalPayees().toJSONString());

        totalTransactions = (JSONArray) payeeTransactions.getTotalPayees().get(payeeTransactions.transactions);
        Logger.logComment("Number of Payee Transactions : " + totalTransactions.size());

        singleTransaction = (JSONObject) totalTransactions.get(0);
        Logger.logComment("Payee Name of 1st Transaction: " + singleTransaction.get(payeeTransactions.searchPayeeInput));

        singleTransaction = (JSONObject) totalTransactions.get(1);
        Logger.logComment("Payee Name of 2nd Transaction: " + singleTransaction.get(payeeTransactions.searchPayeeInput));
        Logger.logComment("Transaction Status of 2nd Transaction: " + singleTransaction.get(payeeTransactions.status));
    }
}


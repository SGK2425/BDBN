/**
 * Class to hold the Bill Payment transactions object. Has methods that create a dynamic JSON of all transactions during an execution session for Bill Payment flow.
 * Can be used to edit/cancel/verify details of bill Payments
 * Created by: Vivek Gupta on 9th March 2022
 */
package com.quantum.steps.transactions;

import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.testng.Assert;

import java.time.LocalDate;
import java.util.ArrayList;

@SuppressWarnings("unchecked")
public class BillPaymentTransactions {

    //Key of JSONObject for individual transactions
    private final String transactions = "transactions";
    private final String fromAccount = "fromAccount";
    private final String toPayeeName = "toPayeeName";
    private final String nextPayeePaymentDate = "nextPayeePaymentDate";
    private final String lastPayeePaymentDate = "lastPayeePaymentDate";
    private final String nextPayeePaymentAmount = "nextPayeePaymentAmount";
    private final String lastPayeePaymentAmount = "lastPayeePaymentAmount";
    private final String toPayeeAccountNumber = "toPayeeAccountNumber";
    private final String fromAccountBalance = "fromAccountBalance";
    private final String billPaymentAmount = "billPaymentAmount";
    private final String paymentDate = "paymentDate";
    private final String paymentEndDate = "paymentEndDate";
    private final String paymentFrequency = "paymentFrequency";
    private final String paymentEndingValue = "paymentEndingValue";
    private final String paymentEndingLabel = "paymentEndingLabel";
    private final String referenceNum = "referenceNum";
    private final String creditCardAccount = "creditCardAccount";
    private final String fromAccountIndex = "fromAccountIndex";
    private final String fromAccountFullName = "fromAccountFullName";
    private final String status = "status";


    // Values of individual transactions
    private static ThreadLocal<String> billPaymentFromAccount = new ThreadLocal<>();
    private static ThreadLocal<String> billPaymentCreditCardAccount = new ThreadLocal<>();
    private static ThreadLocal<String> billPaymentFromAccountIndex = new ThreadLocal<>();
    private static ThreadLocal<String> billPaymentFromAccountFullName = new ThreadLocal<>();
    private static ThreadLocal<String> billPaymentToPayee = new ThreadLocal<>();
    private static ThreadLocal<String> payeeNextPaymentDate = new ThreadLocal<>();
    private static ThreadLocal<String> payeeLastPaymentDate = new ThreadLocal<>();
    private static ThreadLocal<String> payeeNextPaymentAmount = new ThreadLocal<>();
    private static ThreadLocal<String> payeeLastPaymentAmount = new ThreadLocal<>();
    private static ThreadLocal<String> payeeAccountNumber = new ThreadLocal<>();
    private static ThreadLocal<String> billPaymentFromAccountBalance = new ThreadLocal<>();
    private static ThreadLocal<String> billPaymentTransactionAmount = new ThreadLocal<>();
    private static ThreadLocal<LocalDate> billPaymentDate = new ThreadLocal<>();
    private static ThreadLocal<LocalDate> billPaymentEndDate = new ThreadLocal<>();
    private static ThreadLocal<String> billPaymentFrequency = new ThreadLocal<>();
    private static ThreadLocal<String> billPaymentEndingLabel = new ThreadLocal<>();
    private static ThreadLocal<String> billPaymentEndingValue = new ThreadLocal<>();
    private static ThreadLocal<String> billPaymentReferenceNumber = new ThreadLocal<>();
    private static ThreadLocal<String> billPaymentStatus = new ThreadLocal<>();

    /**
     * Getter Methods for values of individual ThreadLocals
     */
    public String getBillPaymentFromAccount() {
        return billPaymentFromAccount.get();
    }

    public String getBillPaymentCreditCardAccount() {
        return billPaymentCreditCardAccount.get();
    }

    public String getBillPaymentFromAccountIndex() {
        return billPaymentFromAccountIndex.get();
    }

    public String getBillPaymentFromAccountFullName() {
        return billPaymentFromAccountFullName.get();
    }

    public String getBillPaymentToPayee() {
        return billPaymentToPayee.get();
    }

    public String getPayeeNextPaymentDate() {
        return payeeNextPaymentDate.get();
    }

    public String getPayeeLastPaymentDate() {
        return payeeLastPaymentDate.get();
    }

    public String getPayeeNextPaymentAmount() {
        return payeeNextPaymentAmount.get();
    }

    public String getPayeeLastPaymentAmount() {
        return payeeLastPaymentAmount.get();
    }

    public String getPayeeAccountNumber() {
        return payeeAccountNumber.get();
    }

    public String getBillPaymentFromAccountBalance() {
        return billPaymentFromAccountBalance.get();
    }

    public String getBillPaymentTransactionAmount() {
        return billPaymentTransactionAmount.get();
    }

    public LocalDate getBillPaymentDate() {
        return billPaymentDate.get();
    }

    public LocalDate getBillPaymentEndDate() {
        return billPaymentEndDate.get();
    }

    public String getBillPaymentFrequency() {
        return billPaymentFrequency.get();
    }

    public String getBillPaymentEndingLabel() {
        return billPaymentEndingLabel.get();
    }

    public String getBillPaymentEndingValue() {
        return billPaymentEndingValue.get();
    }

    public String getBillPaymentReferenceNumber() {
        return billPaymentReferenceNumber.get();
    }

    public String getBillPaymentStatus() {
        return billPaymentStatus.get();
    }


    /**
     * Setter methods for individual transactions Keys
     *
     * @param value
     */
    public void setBillPaymentFromAccount(String value) {
        Logger.logComment(String.format("Bill Payment from account set to: %s", value));
        BillPaymentTransactions.billPaymentFromAccount.set(value);
    }

    public void setBillPaymentCreditCardAccount(String value) {
        Logger.logComment(String.format("Bill Payment credit card account set to: %s", value));
        BillPaymentTransactions.billPaymentCreditCardAccount.set(value);
    }

    public void setBillPaymentFromAccountIndex(String value) {
        Logger.logComment(String.format("Bill Payment from account index set to: %s", value));
        BillPaymentTransactions.billPaymentFromAccountIndex.set(value);
    }

    public void setBillPaymentFromAccountFullName(String value) {
        Logger.logComment(String.format("Bill Payment from account full name set to: %s", value));
        BillPaymentTransactions.billPaymentFromAccountFullName.set(value);
    }

    public void setBillPaymentToPayee(String value) {
        Logger.logComment(String.format("Bill Payment from account full name set to: %s", value));
        BillPaymentTransactions.billPaymentToPayee.set(value);
    }

    public void setPayeeNextPaymentDate(String value) {
        Logger.logComment(String.format("Payee Next Payment Date set to: %s", value));
        BillPaymentTransactions.payeeNextPaymentDate.set(value);
    }

    public void setPayeeLastPaymentDate(String value) {
        Logger.logComment(String.format("Payee Last Payment Date set to: %s", value));
        BillPaymentTransactions.payeeLastPaymentDate.set(value);
    }

    public void setPayeeNextPaymentAmount(String value) {
        Logger.logComment(String.format("Payee Next Payment Amount set to: %s", value));
        BillPaymentTransactions.payeeNextPaymentAmount.set(value);
    }

    public void setPayeeLastPaymentAmount(String value) {
        Logger.logComment(String.format("Payee Last Payment Amount set to: %s", value));
        BillPaymentTransactions.payeeLastPaymentAmount.set(value);
    }

    public void setPayeeAccountNumber(String value) {
        Logger.logComment(String.format("Payee Account Number set to: %s", value));
        BillPaymentTransactions.payeeAccountNumber.set(value);
    }

    public void setBillPaymentFromAccountBalance(String value) {
        Logger.logComment(String.format("Bill Payment from Account Balance set to: %s", value));
        BillPaymentTransactions.billPaymentFromAccountBalance.set(value);
    }

    public void setBillPaymentTransactionAmount(String value) {
        Logger.logComment(String.format("Bill Payment Transaction Amount set to: %s", value));
        BillPaymentTransactions.billPaymentTransactionAmount.set(value);
    }

    public void setBillPaymentDate(LocalDate value) {
        Logger.logComment(String.format("Bill Payment Payment Date set to: %s", value));
        BillPaymentTransactions.billPaymentDate.set(value);
    }

    public void setBillPaymentEndDate(LocalDate value) {
        Logger.logComment(String.format("Bill Payment Payment End Date set to: %s", value));
        BillPaymentTransactions.billPaymentEndDate.set(value);
    }

    public void setBillPaymentFrequency(String value) {
        Logger.logComment(String.format("Bill Payment Payment Frequency set to: %s", value));
        BillPaymentTransactions.billPaymentFrequency.set(value);
    }

    public void setBillPaymentEndingLabel(String value) {
        Logger.logComment(String.format("Bill Payment Payment Ending Label set to: %s", value));
        BillPaymentTransactions.billPaymentEndingLabel.set(value);
    }

    public void setBillPaymentEndingValue(String value) {
        Logger.logComment(String.format("Bill Payment Payment Ending Value set to: %s", value));
        BillPaymentTransactions.billPaymentEndingValue.set(value);
    }

    public void setBillPaymentReferenceNumber(String value) {
        Logger.logComment(String.format("Bill Payment Reference Number set to: %s", value));
        BillPaymentTransactions.billPaymentReferenceNumber.set(value);
    }

    public void setBillPaymentStatus(String value) {
        Logger.logComment(String.format("Bill Payment Status to: %s", value));
        BillPaymentTransactions.billPaymentStatus.set(value);
    }

    // Total Transactions JSON and JSONArray
    private static ThreadLocal<JSONObject> totalBillPayments = new ThreadLocal<>();
    private static ThreadLocal<JSONArray> billPaymentArray = new ThreadLocal<>();

    /**
     * Enum to define Bill Payment transaction statuses
     */
    public enum TransactionStatus {
        IN_PROGRESS("IN PROGRESS"),
        CANCELLED("CANCELLED");

        private final String status;

        TransactionStatus(final String status) {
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
        resetBillPaymentFromAccount();
        resetBillPaymentCreditCardAccount();
        resetBillPaymentFromAccountIndex();
        resetBillPaymentFromAccountFullName();
        resetBillPaymentToPayee();
        resetPayeeNextPaymentDate();
        resetPayeeLastPaymentDate();
        resetPayeeNextPaymentAmount();
        resetPayeeLastPaymentAmount();
        resetPayeeAccountNumber();
        resetBillPaymentFromAccountBalance();
        resetBillPaymentTransactionAmount();
        resetBillPaymentDate();
        resetBillPaymentEndDate();
        resetBillPaymentFrequency();
        resetBillPaymentEndingLabel();
        resetBillPaymentEndingValue();
        resetBillPaymentReferenceNumber();
        resetBillPaymentStatus();
    }

    public static void resetBillPaymentFromAccount() {
        BillPaymentTransactions.billPaymentFromAccount.set("");
    }

    public static void resetBillPaymentCreditCardAccount() {
        BillPaymentTransactions.billPaymentCreditCardAccount.set("");
    }

    public static void resetBillPaymentFromAccountIndex() {
        BillPaymentTransactions.billPaymentFromAccountIndex.set("");
    }

    public static void resetBillPaymentFromAccountFullName() {
        BillPaymentTransactions.billPaymentFromAccountFullName.set("");
    }

    public static void resetBillPaymentToPayee() {
        BillPaymentTransactions.billPaymentToPayee.set("");
    }

    public static void resetPayeeNextPaymentDate() {
        BillPaymentTransactions.payeeNextPaymentDate.set("");
    }

    public static void resetPayeeLastPaymentDate() {
        BillPaymentTransactions.payeeLastPaymentDate.set("");
    }

    public static void resetPayeeNextPaymentAmount() {
        BillPaymentTransactions.payeeNextPaymentAmount.set("");
    }

    public static void resetPayeeLastPaymentAmount() {
        BillPaymentTransactions.payeeLastPaymentAmount.set("");
    }

    public static void resetPayeeAccountNumber() {
        BillPaymentTransactions.payeeAccountNumber.set("");
    }

    public static void resetBillPaymentFromAccountBalance() {
        BillPaymentTransactions.billPaymentFromAccountBalance.set("");
    }

    public static void resetBillPaymentTransactionAmount() {
        BillPaymentTransactions.billPaymentTransactionAmount.set("");
    }

    public static void resetBillPaymentDate() {
        BillPaymentTransactions.billPaymentDate.set(null);
    }

    public static void resetBillPaymentEndDate() {
        BillPaymentTransactions.billPaymentEndDate.set(null);
    }

    public static void resetBillPaymentFrequency() {
        BillPaymentTransactions.billPaymentFrequency.set("");
    }

    public static void resetBillPaymentEndingLabel() {
        BillPaymentTransactions.billPaymentEndingLabel.set("");
    }

    public static void resetBillPaymentEndingValue() {
        BillPaymentTransactions.billPaymentEndingValue.set("");
    }

    public static void resetBillPaymentReferenceNumber() {
        BillPaymentTransactions.billPaymentReferenceNumber.set("");
    }

    public static void resetBillPaymentStatus() {
        BillPaymentTransactions.billPaymentStatus.set("");
    }

    /**
     * Get the values of individual Key from Transaction Object
     */
    public String getFromAccountFromTransaction(JSONObject transactionObject) {
        return (String) transactionObject.get(fromAccount);
    }

    public String getFromAccountIndexFromTransaction(JSONObject transactionObject) {
        return (String) transactionObject.get(fromAccountIndex);
    }

    public String getToPayeeNameFromTransaction(JSONObject transactionObject) {
        return (String) transactionObject.get(toPayeeName);
    }

    public String getToPayeeAccountNumberFromTransaction(JSONObject transactionObject) {
        return (String) transactionObject.get(toPayeeAccountNumber);
    }

    public String getBillPaymentAmountFromTransaction(JSONObject transactionObject) {
        return (String) transactionObject.get(billPaymentAmount);
    }

    public LocalDate getPaymentDateFromTransaction(JSONObject transactionObject) {
        return (LocalDate) transactionObject.get(paymentDate);
    }

    public LocalDate getPaymentEndDateFromTransaction(JSONObject transactionObject) {
        return (LocalDate) transactionObject.get(paymentEndDate);
    }

    public String getPaymentFrequencyFromTransaction(JSONObject transactionObject) {
        return (String) transactionObject.get(paymentFrequency);
    }

    public String getPaymentEndingValueFromTransaction(JSONObject transactionObject) {
        return (String) transactionObject.get(paymentEndingValue);
    }

    public String getPaymentEndingLabelFromTransaction(JSONObject transactionObject) {
        return (String) transactionObject.get(paymentEndingLabel);
    }

    public String getFromAccountFullNameFromTransaction(JSONObject transactionObject) {
        return (String) transactionObject.get(fromAccountFullName);
    }

    public String getReferenceNumberFromTransaction(JSONObject transactionObject) {
        return (String) transactionObject.get(referenceNum);
    }

    /**
     * To Create a Transaction Object during Bill Payment
     *
     * @param singleTransaction - single transaction object (JSON Object)
     * @throws Exception
     */
    public void createTransactionObject(JSONObject singleTransaction) throws Exception {
        addTransactionToBillPaymentArray(singleTransaction);
        addArrayToBillPaymentObject();
    }

    /**
     * To add a transaction as a new entry in the existing JSONArray
     *
     * @param transaction
     * @throws Exception
     */
    private void addTransactionToBillPaymentArray(JSONObject transaction) throws Exception {
        JSONArray tempArray = new JSONArray();

        // For 1st transaction, need to handle an empty JSONArray or null value
        if (getBillPaymentArrayThreadLocal().get() == null) {
            Logger.logComment("Adding First Transaction");
        } else {
            Logger.logComment("Previous Transactions exist");
            tempArray = getBillPaymentArrayThreadLocal().get();
        }
        tempArray.add(transaction);
        // Add transaction to existing JSONArray of transactions
        getBillPaymentArrayThreadLocal().set(tempArray);
    }

    /**
     * To add the JSONArray of transactions into the final transactions JSONObject
     *
     * @throws Exception
     */
    private void addArrayToBillPaymentObject() throws Exception {
        JSONObject tempObject = new JSONObject();
        tempObject.put(transactions, getBillPaymentArrayThreadLocal().get());
        getTotalBillPaymentObjectThreadLocal().set(tempObject);
    }

    /**
     * Get transactions object
     *
     * @return all transactions JSONObject
     * @throws Exception
     */
    public JSONObject getTotalBillPayments() throws Exception {
        return totalBillPayments.get();
    }

    /**
     * Get JSONArray of all transactions
     *
     * @return all transactions JSONArray
     * @throws Exception
     */
    private JSONArray getBillPaymentsArray() throws Exception {
        return getBillPaymentArrayThreadLocal().get();
    }

    /**
     * ThreadLocal value of transactions JSONObject
     *
     * @return
     * @throws Exception
     */
    private ThreadLocal<JSONArray> getBillPaymentArrayThreadLocal() throws Exception {
        return billPaymentArray;
    }

    /**
     * ThreadLocal value of transactions JSONArray
     *
     * @return
     * @throws Exception
     */
    private ThreadLocal<JSONObject> getTotalBillPaymentObjectThreadLocal() throws Exception {
        return totalBillPayments;
    }

    /**
     * Add individual Money Transfer transactions to JSONObject
     *
     * @param billPaymentFromAccount          - From Account
     * @param billPaymentToPayee              - Payment To Payee
     * @param payeeNextPaymentDate            - Payee Next Payment Date from API
     * @param payeeLastPaymentDate            - Payee Last Payment Date from API
     * @param payeeNextPaymentAmt             - Payee Next Payment Amount from API
     * @param payeeLastPaymentAmt             - Payee Last Payment Amount
     * @param billPaymentToPayeeAccountNumber - billPaymentToPayeeAccountNumber
     * @param billPaymentFromAccountBalance   - confirmation number
     * @param billPaymentTransactionAmount    - Transaction Amount
     * @param billPaymentDate                 - Bill Payment Date
     * @param billPaymentEndDate
     * @param billPaymentFrequency
     * @param billPaymentEndingValue
     * @param billPaymentEndingLabel
     * @param billPaymentRefNumber
     * @param billPaymentCreditCardAccount
     * @return JSONObject of individual transaction
     */
    public JSONObject addTransaction(String billPaymentFromAccount, String billPaymentToPayee, String payeeNextPaymentDate, String payeeLastPaymentDate, String payeeNextPaymentAmt,
                                     String payeeLastPaymentAmt, String billPaymentToPayeeAccountNumber, String billPaymentFromAccountBalance, String billPaymentTransactionAmount,
                                     LocalDate billPaymentDate,LocalDate billPaymentEndDate,String billPaymentFrequency,String billPaymentEndingValue,String billPaymentEndingLabel,
                                     String billPaymentRefNumber,String billPaymentCreditCardAccount,String billPaymentFromAccountIndex,String billPaymentFromAccountFullName,
                                     String billPaymentStatus) {
        JSONObject transactionObj = new JSONObject();
        transactionObj.put(fromAccount, billPaymentFromAccount);
        transactionObj.put(toPayeeName, billPaymentToPayee);
        transactionObj.put(nextPayeePaymentDate, payeeNextPaymentDate);
        transactionObj.put(lastPayeePaymentDate, payeeLastPaymentDate);
        transactionObj.put(nextPayeePaymentAmount, payeeNextPaymentAmt);
        transactionObj.put(lastPayeePaymentAmount, payeeLastPaymentAmt);
        transactionObj.put(toPayeeAccountNumber, billPaymentToPayeeAccountNumber);
        transactionObj.put(fromAccountBalance, billPaymentFromAccountBalance);
        transactionObj.put(billPaymentAmount, billPaymentTransactionAmount);
        transactionObj.put(paymentDate, billPaymentDate);
        transactionObj.put(paymentEndDate,billPaymentEndDate);
        transactionObj.put(paymentFrequency,billPaymentFrequency);
        transactionObj.put(paymentEndingValue,billPaymentEndingValue);
        transactionObj.put(paymentEndingLabel,billPaymentEndingLabel);
        transactionObj.put(referenceNum,billPaymentRefNumber);
        transactionObj.put(creditCardAccount,billPaymentCreditCardAccount);
        transactionObj.put(fromAccountIndex,billPaymentFromAccountIndex);
        transactionObj.put(fromAccountFullName,billPaymentFromAccountFullName);
        transactionObj.put(status,billPaymentStatus);

        return transactionObj;
    }

    /**
     * Get count of total Bill Payments transactions
     *
     * @return count of transactions
     * @throws Exception
     */
    public int getTotalBillPaymentsCount() throws Exception {
        return ((JSONArray) getTotalBillPayments().get(transactions)).size();
    }

    /**
     * Get Pending Transactions in JSON object
     *
     * @return get the JSON object of Pending Transactions
     * @throws Exception
     */
    public JSONObject getTransactionsByStatus(TransactionStatus transactionStatus) throws Exception {
        // Get total transactions
        JSONArray totalTransactions = (JSONArray) getTotalBillPayments().get(transactions);
        JSONArray tempArray = new JSONArray();
        // Get only pending transactions into a temporary array
        for (int i = 0; i < totalTransactions.size(); i++) {
            if (getStatus(getTransaction(i)).equalsIgnoreCase(TransactionStatus.IN_PROGRESS.toString())) {
                tempArray.add(getTransaction(i));
            }
        }
        // Create a new pending transactions JSONObject
        JSONObject filteredTransactions = new JSONObject();
        filteredTransactions.put(transactions, tempArray);

        return filteredTransactions;
    }


    /**
     * Get all transactions that need to be cancelled. Status of these will be - In Progress
     *
     * @return get the JSON object of In Progress
     * @throws Exception
     */
    public JSONObject getTransactionsToBeCancelled() throws Exception {
        // Get total transactions
        JSONArray totalTransactions = (JSONArray) getTotalBillPayments().get(transactions);
        JSONArray tempArray = new JSONArray();
        // Get only In Progress transactions into a temporary array
        for (int i = 0; i < totalTransactions.size(); i++) {
            if (getStatus(getTransaction(i)).equalsIgnoreCase(TransactionStatus.IN_PROGRESS.toString())) {
                tempArray.add(getTransaction(i));
            }
        }
        // Create a new In Progress transactions JSONObject
        JSONObject toBeCancelledTransactions = new JSONObject();
        toBeCancelledTransactions.put(transactions, tempArray);

        return toBeCancelledTransactions;
    }

    /**
     * Get count of only Pending Transactions
     *
     * @return count of pending transactions
     * @throws Exception
     */
    public int getCountOfPendingBillPayments() throws Exception {
        int count = ((JSONArray) getTransactionsByStatus(TransactionStatus.IN_PROGRESS).get(transactions)).size();
        Logger.logComment(String.format("Count of Pending Bill Payment Requests: %s", count));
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
        return (JSONObject) ((JSONArray) getTotalBillPayments().get(transactions)).get(index);
    }

    /**
     * Get an individual Pending Transaction
     *
     * @param index index of transaction
     * @return individual transaction
     * @throws Exception
     */
    public JSONObject getPendingTransaction(int index) throws Exception {
        return (JSONObject) ((JSONArray) getTransactionsByStatus(TransactionStatus.IN_PROGRESS).get(transactions)).get(index);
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
     * Get Reference Number of an individual transaction
     *
     * @param transaction - individual transaction object
     * @return - confirmation number
     * @throws Exception
     */
    private String getReferenceNumber(JSONObject transaction) throws Exception {
        return transaction.get(referenceNum).toString();
    }

    /**
     * Get list of all pending confirmation numbers
     *
     * @return List of pending confirmation numbers
     * @throws Exception
     */
    public ArrayList<String> getAllPendingConfirmationNumbers() throws Exception {
        ArrayList<String> allPendingConfirmationNumbers = new ArrayList<>();
        for (int i = 0; i < getCountOfPendingBillPayments(); i++) {
            allPendingConfirmationNumbers.add(getReferenceNumber(getPendingTransaction(i)));
        }
        return allPendingConfirmationNumbers;
    }

    /**
     * Update status of transaction based confirmation number
     *
     * @param referenceNum - transaction confirmation number
     * @param updatedStatus         - new status
     * @throws Exception
     */
    public void updateStatusOfTransaction(String referenceNum, String updatedStatus) throws Exception {
        JSONObject transaction = getTransactionForConfirmationNumber(referenceNum);
        transaction.put(status, updatedStatus);
        Logger.logComment(String.format("Status of Transaction with Confirmation Number '%s' updated --> %s", referenceNum, transaction.toJSONString()));
    }

    /**
     * Update full Name of transaction based confirmation number
     *
     * @param referenceNum - transaction confirmation number
     * @param updateFullName         - new status
     * @throws Exception
     */
    public void updateFromAccountFullNameOfTransaction(String referenceNum, String updateFullName) throws Exception {
        JSONObject transaction = getTransactionForConfirmationNumber(referenceNum);
        transaction.put(fromAccountFullName, updateFullName);
        Logger.logComment(String.format("Full Name of Transaction with Confirmation Number '%s' updated --> %s", referenceNum, transaction.toJSONString()));
    }

    /**
     * Update Amount of transaction based confirmation number
     *
     * @param referenceNum - transaction confirmation number
     * @param updatedAmount         - new status
     * @throws Exception
     */
    public void updateAmountOfTransaction(String referenceNum, String updatedAmount) throws Exception {
        JSONObject transaction = getTransactionForConfirmationNumber(referenceNum);
        transaction.put(billPaymentAmount, updatedAmount);
        Logger.logComment(String.format("Amount updated of Transaction with Confirmation Number '%s' updated --> %s", referenceNum, transaction.toJSONString()));
    }

    /**
     * Update Frequency of transaction based confirmation number
     *
     * @param referenceNum - transaction confirmation number
     * @param updatedFrequency         - new status
     * @throws Exception
     */
    public void updateFrequencyOfTransaction(String referenceNum, String updatedFrequency) throws Exception {
        JSONObject transaction = getTransactionForConfirmationNumber(referenceNum);
        transaction.put(paymentFrequency, updatedFrequency);
        Logger.logComment(String.format("Frequency updated of Transaction with Confirmation Number '%s' updated --> %s", referenceNum, transaction.toJSONString()));
    }

    /**
     * Update Frequency of transaction based confirmation number
     *
     * @param referenceNum - transaction confirmation number
     * @param updatedDate         - new status
     * @throws Exception
     */
    public void updatePaymentDateOfTransaction(String referenceNum, LocalDate updatedDate) throws Exception {
        JSONObject transaction = getTransactionForConfirmationNumber(referenceNum);
        transaction.put(paymentDate, updatedDate);
        Logger.logComment(String.format("Payment Date updated of Transaction with Confirmation Number '%s' updated --> %s", referenceNum, transaction.toJSONString()));
    }

    /**
     * Update paymentEndingValue of transaction based confirmation number
     *
     * @param referenceNum - transaction confirmation number
     * @param paymentEndValue         - new end Value
     * @throws Exception
     */
    public void updatePaymentEndingValueOfTransaction(String referenceNum, String paymentEndValue) throws Exception {
        JSONObject transaction = getTransactionForConfirmationNumber(referenceNum);
        transaction.put(paymentEndingValue, paymentEndValue);
        Logger.logComment(String.format("Payment End Value updated of Transaction with Confirmation Number '%s' updated --> %s", referenceNum, transaction.toJSONString()));
    }

    /**
     * Update paymentEndingLabel of transaction based confirmation number
     *
     * @param referenceNum - transaction confirmation number
     * @param paymentEndLabel         - new end Value
     * @throws Exception
     */
    public void updatePaymentEndingLabelOfTransaction(String referenceNum, String paymentEndLabel) throws Exception {
        JSONObject transaction = getTransactionForConfirmationNumber(referenceNum);
        transaction.put(paymentEndingLabel, paymentEndLabel);
        Logger.logComment(String.format("Payment End Label updated of Transaction with Confirmation Number '%s' updated --> %s", referenceNum, transaction.toJSONString()));
    }

    /**
     * Update reference number of transaction based confirmation number
     *
     * @param oldReferenceNum - transaction confirmation number
     * @param newRefNumber         - new end Value
     * @throws Exception
     */
    public void updateReferenceNumberOfTransaction(String oldReferenceNum, String newRefNumber) throws Exception {
        JSONObject transaction = getTransactionForConfirmationNumber(oldReferenceNum);
        transaction.put(referenceNum, newRefNumber);
        Logger.logComment(String.format("Reference Number updated of Transaction with older Number '%s' updated --> %s", oldReferenceNum, transaction.toJSONString()));
    }

    /**
     * Update reference number of transaction based confirmation number
     *
     * @param referenceNum - transaction confirmation number
     * @param sDate         - new end Value
     * @throws Exception
     */
    public void updatePaymentEndDateOfTransaction(String referenceNum, LocalDate sDate) throws Exception {
        JSONObject transaction = getTransactionForConfirmationNumber(referenceNum);
        transaction.put(paymentEndDate, sDate);
        Logger.logComment(String.format("Payment End Date updated of Transaction with Reference Number '%s' updated --> %s", referenceNum, transaction.toJSONString()));
    }

    /**
     * Get a Single Pending confirmation number
     * @return
     * @throws Exception
     */
    public String getSinglePendingConfirmationNumber() throws Exception {
        ArrayList<String> listAllConfirmationNumbers = getAllPendingConfirmationNumbers();
        Assert.assertTrue(listAllConfirmationNumbers.size() == 1,
                String.format("The method is designed to fetch 1 record as of now,if more than 1 transaction needs to modified this method should not be used. Transactions seen '%s'",listAllConfirmationNumbers));
        for (String confirmationNumber : listAllConfirmationNumbers) {
            return confirmationNumber;
        }
        return  null;
    }

    /**
     * Get Transaction JSONObject for a specific reference Number
     *
     * @param referenceNumber - reference number
     * @return - JSONObject for an individual transaction matching the confirmation number
     * @throws Exception
     */
    public JSONObject getTransactionForConfirmationNumber(String referenceNumber) throws Exception {
        Logger.logAction(String.format("Get transaction with reference number: %s", referenceNumber));
        for (int i = 0; i < getTotalBillPaymentsCount(); i++) {
            JSONObject transaction = getTransaction(i);
            if (transaction.get(referenceNum).toString().equalsIgnoreCase(referenceNumber)) {
                Logger.logComment(String.format("Found transaction with reference Number: '%s' --> '%s'", referenceNumber, transaction.toJSONString()));
                return transaction;
            }
        }
        Logger.logWarning(String.format("Could NOT find transaction with reference number: %s", referenceNumber));
        throw new Exception(String.format("Could NOT find transaction with reference number: %s", referenceNumber));
    }


    /*
    TODO: Example methods to demonstrate the use of Money Transfer Transactions Class - can be removed in future once the transactions object is implemented completely.
    *************************** DEMO - START ***************************
   */

    /**
     * Test Case 1: Bill Payment happy path
     */
    public void testMoneyRequestFirst() throws Exception {
        setBillPaymentFromAccount("Checking-3352");
        setBillPaymentCreditCardAccount("VISA-54442");
        setBillPaymentFromAccountIndex("1");
        setBillPaymentFromAccountFullName("TEST BILL PAYMENT");
        setPayeeNextPaymentDate("2022-06-05");
        setPayeeLastPaymentDate("2020-04-05");
        setPayeeNextPaymentAmount("10");
        setPayeeLastPaymentAmount("10");
        setPayeeAccountNumber("1233244");
        setBillPaymentFromAccountBalance("65565252");
        setBillPaymentTransactionAmount("0.01");
        setBillPaymentDate(null);
        setBillPaymentEndDate(null);
        setBillPaymentFrequency("Monthly");
        setBillPaymentEndingLabel("TEST");
        setBillPaymentEndingValue("DATE");
        setBillPaymentReferenceNumber("MOCK122");
        setBillPaymentStatus(TransactionStatus.IN_PROGRESS.toString());
        sendBillPayment();
    }

    /**
     * Test Case 2: Send Money Request with Edit values
     */
    public void testMoneyRequestSecond() throws Exception {
        AutomationData.setApplicationType(AutomationData.ApplicationType.olb);
        setBillPaymentFromAccount("Checking-3352");
        setBillPaymentCreditCardAccount("VISA-54442");
        setBillPaymentFromAccountIndex("1");
        setBillPaymentFromAccountFullName("TEST BILL PAYMENT");
        setPayeeNextPaymentDate("2024-06-05");
        setPayeeLastPaymentDate("2021-04-05");
        setPayeeNextPaymentAmount("10");
        setPayeeLastPaymentAmount("10");
        setPayeeAccountNumber("1233244");
        setBillPaymentFromAccountBalance("65565252");
        setBillPaymentTransactionAmount("0.01");
        setBillPaymentDate(null);
        setBillPaymentEndDate(null);
        setBillPaymentFrequency("Weekly");
        setBillPaymentEndingLabel("TEST");
        setBillPaymentEndingValue("DATE");
        setBillPaymentReferenceNumber("MOCK122");
        setBillPaymentStatus(TransactionStatus.IN_PROGRESS.toString());
        sendBillPayment();
        JSONObject lastTransaction = (JSONObject) getBillPaymentsArray().get(getBillPaymentsArray().size() - 1);
        cancelBillPayment(lastTransaction);
    }

    /**
     * To Send an EMT via Mobile using Send EMT Submission
     */
    public void sendBillPayment() throws Exception {
        Logger.logAction("Sending Bill Payment Transaction Mock Object");
        JSONObject sendBillPaymentObj = new JSONObject();
        sendBillPaymentObj = addTransaction(getBillPaymentFromAccount(), getBillPaymentToPayee(), getPayeeNextPaymentDate(), getPayeeLastPaymentDate(),getPayeeNextPaymentAmount(),
                getPayeeLastPaymentAmount(), getPayeeAccountNumber(), getBillPaymentFromAccountBalance(), getBillPaymentTransactionAmount(),
                getBillPaymentDate(),getBillPaymentEndDate(),getBillPaymentFrequency(),getBillPaymentEndingValue(),getBillPaymentEndingLabel(),
                getBillPaymentReferenceNumber(),getBillPaymentCreditCardAccount(),getBillPaymentFromAccountIndex(),getBillPaymentFromAccountFullName(),
                getBillPaymentStatus());
        createTransactionObject(sendBillPaymentObj);
        resetAll();
    }

    /**
     * To Cancel an EMT via History
     *
     * @param transaction
     */
    public void cancelBillPayment(JSONObject transaction) {
        Logger.logComment("Transaction Status is: " + transaction.get(status));
        Logger.logAction("Cancelled EMT transaction");
        transaction.put(status, TransactionStatus.CANCELLED.toString());
    }

    /*
     *************************** DEMO - END ***************************
     */

    public static void main(String[] args) throws Exception {

        BillPaymentTransactions billPaymentTransactions = new BillPaymentTransactions();

        JSONArray totalTransactions;
        JSONObject singleTransaction;

        // Execute Test Scenarios
        billPaymentTransactions.testMoneyRequestFirst();
        billPaymentTransactions.testMoneyRequestSecond();


        Logger.logComment("Total Bill Payment Transaction JSON object : " + billPaymentTransactions.getTotalBillPayments().toJSONString());

        totalTransactions = (JSONArray) billPaymentTransactions.getTotalBillPayments().get(billPaymentTransactions.transactions);
        Logger.logComment("Number of Bill Payment Transactions : " + totalTransactions.size());

        singleTransaction = (JSONObject) totalTransactions.get(0);
        Logger.logComment("Account of 1st Transaction: " + singleTransaction.get(billPaymentTransactions.fromAccount));

        singleTransaction = (JSONObject) totalTransactions.get(1);
        Logger.logComment("Contact of 2nd Transaction: " + singleTransaction.get(billPaymentTransactions.toPayeeName));
        Logger.logComment("Transaction Status of 2nd Transaction: " + singleTransaction.get(billPaymentTransactions.status));
        Logger.logComment("COUNT: " + billPaymentTransactions.getAllPendingConfirmationNumbers());
        billPaymentTransactions.updateStatusOfTransaction("HDGSJ3", TransactionStatus.CANCELLED.toString());
        Logger.logComment(billPaymentTransactions.getTotalBillPayments().toJSONString());
    }
}


/**
 * Class to hold the Money Fulfill transactions object. Has methods that create a dynamic JSON of all transactions during an execution session for Fulfill Money flow.
 * Created by: Vivek Gupta on 15th December 2021
 */
package com.quantum.steps.transactions;

import com.quantum.steps.Logger;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

@SuppressWarnings("unchecked")
public class MoneyFulfillTransactions {

    //Key of JSONObject for individual transactions
    private final String token = "token";
    private final String amount = "amount";
    private final String requesterName = "requesterName";
    private final String requesterEmail = "requesterEmail";
    private final String senderName = "senderName";
    private final String senderEmail = "senderEmail";
    private final String message = "message";
    private final String emtDate = "emtDate";
    private final String emtExpiryDate = "emtExpiryDate";
    private final String transactions = "transactions";

    // Values of individual transactions
    private static ThreadLocal<String> fulfillEMTAmount = new ThreadLocal<>();
    private static ThreadLocal<String> fulfillEMTToken = new ThreadLocal<>();
    private static ThreadLocal<String> fulfillEMTRequesterName = new ThreadLocal<>();
    private static ThreadLocal<String> fulfillEMTRequesterEmail = new ThreadLocal<>();
    private static ThreadLocal<String> fulfillEMTSenderName = new ThreadLocal<>();
    private static ThreadLocal<String> fulfillEMTMessage = new ThreadLocal<>();
    private static ThreadLocal<String> fulfillEMTSenderEmail = new ThreadLocal<>();
    private static ThreadLocal<String> fulfillEMTDate = new ThreadLocal<>();
    private static ThreadLocal<String> fulfillEMTExpiryDate = new ThreadLocal<>();
    private static ThreadLocal<String> fulfillAccount = new ThreadLocal<>();

    // Total Transactions JSON and JSONArray
    private static ThreadLocal<JSONObject> totalMoneyFulfilled = new ThreadLocal<>();
    private static ThreadLocal<JSONArray> moneyFulfillArray = new ThreadLocal<>();


    /**
     * Setter methods for Amount / Sender Name / Sender Email / Requester Name / Requester Email / Token / Message / Transaction Date / Expiry Date / Account
     *
     * @param value
     */
    public void setAmount(String value) {
        Logger.logComment(String.format("Amount set to: %s", value));
        fulfillEMTAmount.set(value);
    }

    public void setToken(String value) {
        Logger.logComment(String.format("Token set to: %s", value));
        fulfillEMTToken.set(value);
    }

    public void setRequesterName(String value) {
        Logger.logComment(String.format("Requester Name set to: %s", value));
        fulfillEMTRequesterName.set(value);
    }

    public void setRequesterEmail(String value) {
        Logger.logComment(String.format("Requester Email set to: %s", value));
        fulfillEMTRequesterEmail.set(value);
    }

    public void setSenderName(String value) {
        Logger.logComment(String.format("Sender Name set to: %s", value));
        fulfillEMTSenderName.set(value);
    }

    public void setSenderEmail(String value) {
        Logger.logComment(String.format("Sender Email set to: %s", value));
        fulfillEMTSenderEmail.set(value);
    }

    public void setMessage(String value) {
        Logger.logComment(String.format("Message set to: %s", value));
        fulfillEMTMessage.set(value);
    }

    public void setEMTDate(String value) {
        Logger.logComment(String.format("Date set to: %s", value));
        fulfillEMTDate.set(value);
    }

    public void setEmtExpiryDate(String value) {
        Logger.logComment(String.format("Expiry Date set to: %s", value));
        fulfillEMTExpiryDate.set(value);
    }

    public void setAccount(String value) {
        Logger.logComment(String.format("Account set to: %s", value));
        fulfillAccount.set(value);
    }

    /**
     * Getter Methods for Amount / Sender Name / Sender Email / Requester Name / Requester Email / Token / Message / Transaction Date / Expiry Date / Account
     */
    public String getAmount() {
        return fulfillEMTAmount.get();
    }

    public String getRequesterName() {
        return fulfillEMTRequesterName.get();
    }

    public String getRequesterEmail() {
        return fulfillEMTRequesterEmail.get();
    }

    public String getSenderName() { return fulfillEMTSenderName.get(); }

    public String getSenderEmail() {
        return fulfillEMTSenderEmail.get();
    }

    public String getMessage() {
        return fulfillEMTMessage.get();
    }

    public String getToken() {
        return fulfillEMTToken.get();
    }

    public String getEmtDate() { return fulfillEMTDate.get(); }

    public String getEmtExpiryDate() { return fulfillEMTExpiryDate.get(); }

    public String getAccount() { return fulfillAccount.get(); }

    /**
     * Reset Methods for Amount / Sender Name / Sender Email / Requester Name / Requester Email / Token / Message / Transaction Date / Expiry Date / Account
     */
    public void resetAll() {
        resetAmount();
        resetSenderName();
        resetRequesterName();
        resetRequesterEmail();
        resetSenderEmail();
        resetToken();
        resetMessage();
        resetEMTDate();
        resetEMTExpiryDate();
        resetAccount();
    }

    private void resetRequesterName() {
        fulfillEMTRequesterName.set("");
    }

    private void resetRequesterEmail() {
        fulfillEMTRequesterEmail.set("");
    }

    private void resetAmount() {
        fulfillEMTAmount.set("");
    }

    private void resetSenderName() {
        fulfillEMTSenderName.set("");
    }

    private void resetSenderEmail() {
        fulfillEMTSenderEmail.set("");
    }

    private void resetToken() {
        fulfillEMTToken.set("");
    }

    private void resetMessage() {
        fulfillEMTMessage.set("");
    }

    private void resetEMTExpiryDate() {
        fulfillEMTExpiryDate.set("");
    }

    private void resetEMTDate() {
        fulfillEMTDate.set("");
    }

    private void resetAccount() { fulfillAccount.set(""); }

    /**
     * Get the Key's for JSON
     */
    public String getAmountKey() {
        return amount;
    }

    public String getRequesterNameKey() {
        return requesterName;
    }

    public String getRequesterEmailKey() {
        return requesterEmail;
    }

    public String getSenderNameKey() {
        return senderName;
    }

    public String getSenderEmailKey() {
        return senderEmail;
    }

    public String getMessageKey() {
        return message;
    }

    public String getTokenKey() {
        return token;
    }

    public String getTransactionsKey() {
        return transactions;
    }

    public String getEMTDateKey() {
        return emtDate;
    }

    public String getEMTExpiryDateKey() {
        return emtExpiryDate;
    }

    /**
     * To Create a Transaction Object during Money Fulfill
     *
     * @param singleTransaction - single transaction object (JSON Object)
     * @throws Exception
     */
    public void createTransactionObject(JSONObject singleTransaction) throws Exception {
        addTransactionToMoneyFulfillArray(singleTransaction);
        addArrayToMoneyFulfillObject();
    }

    /**
     * To add a transaction as a new entry in the existing JSONArray
     *
     * @param transaction
     */
    private void addTransactionToMoneyFulfillArray(JSONObject transaction) {
        JSONArray tempArray = new JSONArray();

        // For 1st transaction, need to handle an empty JSONArray or null value
        if (getMoneyFulfilledArrayThreadLocal().get() == null) {
            Logger.logComment("Adding First Transaction");
        } else {
            Logger.logComment("Previous Transactions exist");
            tempArray = getMoneyFulfilledArrayThreadLocal().get();
        }
        tempArray.add(transaction);
        // Add transaction to existing JSONArray of transactions
        getMoneyFulfilledArrayThreadLocal().set(tempArray);
    }

    /**
     * To add the JSONArray of transactions into the final transactions JSONObject
     *
     */
    private void addArrayToMoneyFulfillObject() {
        JSONObject tempObject = new JSONObject();
        tempObject.put(transactions, getMoneyFulfilledArrayThreadLocal().get());
        getTotalMoneyFulfilledObjectThreadLocal().set(tempObject);
    }

    /**
     * Get transactions object
     *
     * @return all transactions JSONObject
     * @throws Exception
     */
    public JSONObject getTotalMoneyFulfilledRequests() throws Exception {
        return totalMoneyFulfilled.get();
    }

    /**
     * ThreadLocal value of transactions JSONObject
     *
     * @return
     */
    private ThreadLocal<JSONArray> getMoneyFulfilledArrayThreadLocal() {
        return moneyFulfillArray;
    }

    /**
     * ThreadLocal value of transactions JSONArray
     *
     * @return
     */
    private ThreadLocal<JSONObject> getTotalMoneyFulfilledObjectThreadLocal() {
        return totalMoneyFulfilled;
    }

    /**
     * Add individual Money fulfilled transactions to JSONObject
     *
     * @param moneyFulfilledAmount         - Amount
     * @param moneyFulfilledToken          - Token (Payment Reference ID)
     * @param moneyFulfilledRequesterName  - Requester name
     * @param moneyFulfilledRequesterEmail - Requester Email
     * @param moneyFulfilledSenderName     - Sender Name
     * @param moneyFulfilledSenderEmail    - Sender email
     * @param moneyFulfilledMessage        - Message
     * @param moneyFulfilledEMTDate        - Transaction Date
     * @param moneyFulfilledExpiryDate     - Expiry Date
     * @param moneyFulfilledFromAccount    - account used to fulfill
     * @return JSONObject of individual transaction
     */
    public JSONObject addMoneyFulfillTransaction(String moneyFulfilledAmount, String moneyFulfilledToken, String moneyFulfilledRequesterName, String moneyFulfilledRequesterEmail, String moneyFulfilledSenderName, String moneyFulfilledSenderEmail, String moneyFulfilledMessage,
                                                 String moneyFulfilledEMTDate, String moneyFulfilledExpiryDate, String moneyFulfilledFromAccount) {
        JSONObject transactionObj = new JSONObject();
        transactionObj.put(amount, moneyFulfilledAmount);
        transactionObj.put(requesterName, moneyFulfilledRequesterName);
        transactionObj.put(requesterEmail, moneyFulfilledRequesterEmail);
        transactionObj.put(senderName, moneyFulfilledSenderName);
        transactionObj.put(senderEmail, moneyFulfilledSenderEmail);
        transactionObj.put(message, moneyFulfilledMessage);
        transactionObj.put(token, moneyFulfilledToken);
        transactionObj.put(emtDate, moneyFulfilledEMTDate);
        transactionObj.put(emtExpiryDate, moneyFulfilledExpiryDate);
        transactionObj.put(fulfillAccount, moneyFulfilledFromAccount);
        return transactionObj;
    }

    /**
     * Get count of Total money fulfilled transactions
     *
     * @return count of transactions
     * @throws Exception
     */
    public int getTotalMoneyFulfilledCount() throws Exception {
        return ((JSONArray) getTotalMoneyFulfilledRequests().get(transactions)).size();
    }

    /**
     * Get individual transactions by index
     *
     * @param index - individual transaction number
     * @return - JSONObject of individual transaction
     * @throws Exception
     */
    public JSONObject getTransaction(int index) throws Exception {
        return (JSONObject) ((JSONArray) getTotalMoneyFulfilledRequests().get(transactions)).get(index);
    }

}


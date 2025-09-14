/**
 * Class to hold the Money Receive transactions object. Has methods that create a dynamic JSON of all transactions during an execution session for Request Money flow.
 * Created by: Vivek Gupta on 1st December 2021
 */
package com.quantum.steps.transactions;

import com.quantum.steps.Logger;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

@SuppressWarnings("unchecked")
public class MoneyReceiveTransactions {

    //Key of JSONObject for individual transactions
    private final String token = "token";
    private final String amount = "amount";
    private final String senderName = "senderName";
    private final String securityQuestion = "securityQuestion";
    private final String securityAnswer = "securityAnswer";
    private final String message = "message";
    private final String transactions = "transactions";
    private final String confirmationNumber = "confirmationNumber";
    private final String receiveDate = "moneyTransferDate";


    // Values of individual transactions
    private static ThreadLocal<String> receiveEMTAmount = new ThreadLocal<>();
    private static ThreadLocal<String> receiveEMTToken = new ThreadLocal<>();
    private static ThreadLocal<String> receiveEMTSenderName = new ThreadLocal<>();
    private static ThreadLocal<String> receiveEMTSecurityQuestion = new ThreadLocal<>();
    private static ThreadLocal<String> receiveEMTMessage = new ThreadLocal<>();
    private static ThreadLocal<String> receiveEMTSecurityAnswer = new ThreadLocal<>();
    private static ThreadLocal<String> receiveEMTConfirmationNumber = new ThreadLocal<>();
    private static ThreadLocal<String> receiveEMTDate = new ThreadLocal<>();

    // Total Transactions JSON and JSONArray
    private static ThreadLocal<JSONObject> totalMoneyReceived = new ThreadLocal<>();
    private static ThreadLocal<JSONArray> moneyReceiveArray = new ThreadLocal<>();


    /**
     * Setter methods for Amount / Sender Name / Security Question / Message / Token / Security Answer
     * @param value
     */
    public void setAmount(String value) {
        Logger.logComment(String.format("Amount set to: %s", value));
        receiveEMTAmount.set(value);
    }

    public void setToken(String value) {
        Logger.logComment(String.format("Token set to: %s", value));
        receiveEMTToken.set(value);
    }

    public void setSenderName(String value) {
        Logger.logComment(String.format("Account set to: %s", value));
        receiveEMTSenderName.set(value);
    }

    public void setSecurityQuestion(String value) {
        Logger.logComment(String.format("Question set to: %s", value));
        receiveEMTSecurityQuestion.set(value);
    }

    public void setSecurityAnswer(String value) {
        Logger.logComment(String.format("Answer set to: %s", value));
        receiveEMTSecurityAnswer.set(value);
    }

    public void setMessage(String value) {
        Logger.logComment(String.format("Message set to: %s", value));
        receiveEMTMessage.set(value);
    }

    public void setReceiveEMTConfirmationNumber(String value) {
        receiveEMTConfirmationNumber.set(value);
    }

    public void setReceiveEMTDate(String value) {
        MoneyReceiveTransactions.receiveEMTDate.set(value);
    }

    /**
     * Getter Methods for Amount / Sender Name / Security Question / Message / Token / Security Answer
     */
    public String getAmount() {
        return receiveEMTAmount.get();
    }

    public String getSenderName() {
        return receiveEMTSenderName.get();
    }

    public String getSecurityQuestion() { return receiveEMTSecurityQuestion.get(); }

    public String getSecurityAnswer() {
        return receiveEMTSecurityAnswer.get();
    }

    public String getMessage() {
        return receiveEMTMessage.get();
    }

    public String getToken() {
        return receiveEMTToken.get();
    }

    public String getReceiveEMTConfirmationNumber() {
        return receiveEMTConfirmationNumber.get();
    }

    public String getReceiveEMTDate() {
        return receiveEMTDate.get();
    }

    /**
     * Reset Methods for Amount / Sender Name / Security Question / Message / Token / Security Answer
     */
    public void resetAll() {
        resetAmount();
        resetSenderName();
        resetSecurityQuestion();
        resetSecurityAnswer();
        resetToken();
        resetMessage();
        resetReceiveEMTConfirmationNumber();
        resetReceiveEMTDate();
    }

    private void resetSenderName() {
        receiveEMTSenderName.set("");
    }

    private void resetAmount() {
        receiveEMTAmount.set("");
    }

    private void resetSecurityQuestion() {
        receiveEMTSecurityQuestion.set("");
    }

    private void resetSecurityAnswer() {
        receiveEMTSecurityAnswer.set("");
    }

    private void resetToken() {
        receiveEMTToken.set("");
    }

    private void resetMessage() {
        receiveEMTMessage.set("");
    }

    private void resetReceiveEMTConfirmationNumber() {
        receiveEMTConfirmationNumber.set("");
    }

    private void resetReceiveEMTDate() {
        receiveEMTDate.set("");
    }

    /**
     * Get the Key's for JSON
     */
    public String getAmountKey() {
        return amount;
    }

    public String getSenderNameKey() {
        return senderName;
    }

    public String getSecurityQuestionKey() {
        return securityQuestion;
    }

    public String getSecurityAnswerKey() {
        return securityAnswer;
    }

    public String getMessageKey() {
        return message;
    }

    public String getTokenKey() {
        return token;
    }

    public String getConfirmationNumberKey() {
        return confirmationNumber;
    }

    public String getReceiveDateKey() {
        return receiveDate;
    }

    /**
     * To Create a Transaction Object during Money Receive
     * @param singleTransaction - single transaction object (JSON Object)
     * @throws Exception
     */
    public void createTransactionObject(JSONObject singleTransaction) throws Exception {
        addTransactionToMoneyReceiveArray(singleTransaction);
        addArrayToMoneyReceiveObject();
    }

    /**
     * To add a transaction as a new entry in the existing JSONArray
     * @param transaction
     * @throws Exception
     */
    private void addTransactionToMoneyReceiveArray(JSONObject transaction) throws Exception {
        JSONArray tempArray = new JSONArray();

        // For 1st transaction, need to handle an empty JSONArray or null value
        if (getMoneyReceiveArrayThreadLocal().get() == null) {
            Logger.logComment("Adding First Transaction");
        } else {
            Logger.logComment("Previous Transactions exist");
            tempArray = getMoneyReceiveArrayThreadLocal().get();
        }
        tempArray.add(transaction);
        // Add transaction to existing JSONArray of transactions
        getMoneyReceiveArrayThreadLocal().set(tempArray);
    }

    /**
     * To add the JSONArray of transactions into the final transactions JSONObject
     * @throws Exception
     */
    private void addArrayToMoneyReceiveObject() throws Exception {
        JSONObject tempObject = new JSONObject();
        tempObject.put(transactions, getMoneyReceiveArrayThreadLocal().get());
        getTotalMoneyRequestObjectThreadLocal().set(tempObject);
    }

    /**
     * Get transactions object
     * @return all transactions JSONObject
     * @throws Exception
     */
    public JSONObject getTotalMoneyReceivedRequests() throws Exception {
        return totalMoneyReceived.get();
    }

    /**
     * ThreadLocal value of transactions JSONObject
     * @return
     * @throws Exception
     */
    private ThreadLocal<JSONArray> getMoneyReceiveArrayThreadLocal() throws Exception {
        return moneyReceiveArray;
    }

    /**
     * ThreadLocal value of transactions JSONArray
     * @return
     * @throws Exception
     */
    private ThreadLocal<JSONObject> getTotalMoneyRequestObjectThreadLocal() throws Exception {
        return totalMoneyReceived;
    }

    /**
     * Add individual Money Receive transactions to JSONObject
     * @param moneyReceiveAmount - amount
     * @param moneyReceiveToken - token
     * @param moneyReceiveSenderName - sender name
     * @param moneyReceiveSecurityQuestion - Security question
     * @param moneyReceiveSecurityAnswer - Security Answer
     * @param moneyReceiveMessage - message
     *
     * @return JSONObject of individual transaction
     */
    public JSONObject addMoneyReceiveTransaction(String moneyReceiveAmount, String moneyReceiveToken, String moneyReceiveSenderName,
                                                 String moneyReceiveSecurityQuestion, String moneyReceiveSecurityAnswer,
                                                 String moneyReceiveMessage, String moneyReceiveConfirmationNumber, String moneyReceiveDate) {
        JSONObject transactionObj = new JSONObject();
        transactionObj.put(amount, moneyReceiveAmount);
        transactionObj.put(senderName, moneyReceiveSenderName);
        transactionObj.put(securityQuestion, moneyReceiveSecurityQuestion);
        transactionObj.put(securityAnswer,moneyReceiveSecurityAnswer);
        transactionObj.put(message, moneyReceiveMessage);
        transactionObj.put(token, moneyReceiveToken);
        transactionObj.put(confirmationNumber,moneyReceiveConfirmationNumber);
        transactionObj.put(receiveDate,moneyReceiveDate);
        return transactionObj;
    }

    /**
     * Get count of total money request transactions
     * @return count of transactions
     * @throws Exception
     */
    public int getTotalMoneyReceiveCount() throws Exception {
        return ((JSONArray) getTotalMoneyReceivedRequests().get(transactions)).size();
    }

    /**
     * Get individual transactions by index
     * @param index - individual transaction number
     * @return - JSONObject of individual transaction
     * @throws Exception
     */
    public JSONObject getTransaction(int index) throws Exception {
        return (JSONObject) ((JSONArray) getTotalMoneyReceivedRequests().get(transactions)).get(index);
    }

    /**
     * Update status of transaction based confirmation number
     *
     * @param index - transaction index
     * @param receiveConfirmationNumber - confirmation Number
     * @throws Exception
     */
    public void updateConfirmationNumberOfTransaction(int index, String receiveConfirmationNumber) throws Exception {
        JSONObject transaction = getTransaction(index);
        transaction.put(confirmationNumber, receiveConfirmationNumber);
        Logger.logComment(String.format("Status of Transaction with index '%s' updated --> %s", index, transaction.toJSONString()));
    }

    /**
     * Update status of transaction based confirmation number
     *
     * @param index - transaction index
     * @param moneyReceiveDate - moneyReceiveDate
     * @throws Exception
     */
    public void updateReceiveDateOfTransaction(int index, String moneyReceiveDate) throws Exception {
        JSONObject transaction = getTransaction(index);
        transaction.put(receiveDate, moneyReceiveDate);
        Logger.logComment(String.format("Status of Transaction with index '%s' updated --> %s", index, transaction.toJSONString()));
    }

    /**
     * Get Transaction JSONObject for a specific Confirmation Number
     *
     * @param receiveConfirmationNumber - confirmation number
     * @return - JSONObject for an individual transaction matching the confirmation number
     * @throws Exception
     */
    public JSONObject getTransactionForConfirmationNumber(String receiveConfirmationNumber) throws Exception {
        Logger.logAction(String.format("Get transaction with confirmation number: %s", receiveConfirmationNumber));
        for (int i = 0; i < getTotalMoneyReceiveCount(); i++) {
            JSONObject transaction = getTransaction(i);
            if (transaction.get(confirmationNumber).toString().equalsIgnoreCase(receiveConfirmationNumber)) {
                Logger.logComment(String.format("Found transaction with confirmation: '%s' --> '%s'", receiveConfirmationNumber, transaction.toJSONString()));
                return transaction;
            }
        }
        Logger.logWarning(String.format("Could NOT find transaction with confirmation number: %s", receiveConfirmationNumber));
        throw new Exception(String.format("Could NOT find transaction with confirmation number: %s", receiveConfirmationNumber));
    }

}


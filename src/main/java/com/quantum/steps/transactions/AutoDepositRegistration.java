/**
 * Class to hold the AutoDeposit Details object. Has methods that create a dynamic JSON of all transactions during an execution session for Request Money flow.
 * Created by: Vivek Gupta on 25th January 2022
 */
package com.quantum.steps.transactions;

import com.quantum.steps.Logger;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

@SuppressWarnings("unchecked")
public class AutoDepositRegistration {

    //Key of JSONObject for individual transactions
    private final String email = "email";
    private final String account = "account";
    private final String status = "status";
    private final String legalName = "legalName";
    private final String autoDepositItems = "autoDepositItems";


    // Values of individual transactions
    private static ThreadLocal<String> autoDepositEmail = new ThreadLocal<>();
    private static ThreadLocal<String> autoDepositAccount = new ThreadLocal<>();
    private static ThreadLocal<String> autoDepositStatus = new ThreadLocal<>();
    private static ThreadLocal<String> autoDepositLegalName = new ThreadLocal<>();

    // Total Transactions JSON and JSONArray
    private static ThreadLocal<JSONObject> totalAutoDeposits = new ThreadLocal<>();
    private static ThreadLocal<JSONArray> autoDepositArray = new ThreadLocal<>();

    /**
     * Enum to define AutoDeposit statuses
     */
    public enum autoDepositStatusEnum {
        PENDING("Pending"),
        REGISTERED("Registered");

        private final String status;

        autoDepositStatusEnum(final String status) {
            this.status = status;
        }

        @Override
        public String toString() {
            return status;
        }
    }


    /**
     * Setter methods for Email / Account / Status / Legal Name
     *
     * @param value
     */
    public void setAccount(String value) {
        Logger.logComment(String.format("Account set to: %s", value));
        autoDepositEmail.set(value);
    }

    public void setEmail(String value) {
        Logger.logComment(String.format("Email set to: %s", value));
        autoDepositAccount.set(value);
    }

    public void setStatus(String value) {
        Logger.logComment(String.format("Status set to: %s", value));
        autoDepositStatus.set(value);
    }

    public void setLegalName(String value) {
        Logger.logComment(String.format("Legal Name set to: %s", value));
        autoDepositLegalName.set(value);
    }

    /**
     * Getter Methods for Account / Email / Status / Legal Name
     */
    public String getAccount() {
        return autoDepositEmail.get();
    }

    public String getStatus() {
        return autoDepositStatus.get();
    }

    public String getLegalName() {
        return autoDepositLegalName.get();
    }

    public String getEmail() {
        return autoDepositAccount.get();
    }

    /**
     * Reset Methods for Amount / Sender Name / Security Question / Message / Token / Security Answer
     */
    public void resetAll() {
        resetEmail();
        resetAutoDepositStatus();
        resetLegalName();
        resetAccount();
    }

    private void resetAutoDepositStatus() {
        autoDepositStatus.set("");
    }

    private void resetEmail() {
        autoDepositEmail.set("");
    }

    private void resetLegalName() {
        autoDepositLegalName.set("");
    }

    private void resetAccount() {
        autoDepositAccount.set("");
    }

    /**
     * Get the Key's for JSON
     */
    public String getAccountKey() {
        return account;
    }

    public String getEmailKey() {
        return email;
    }

    /**
     * To Create an AutoDepositRegistration Object during Money Receive
     *
     * @param singleAutoDepositItem - single transaction object (JSON Object)
     * @throws Exception
     */
    public void createAutoDepositsRegistrationObject(JSONObject singleAutoDepositItem) throws Exception {
        addItemToAutoDepositItemsArray(singleAutoDepositItem);
        addArrayToAutoDepositsObject();
    }

    /**
     * To add a transaction as a new entry in the existing JSONArray
     *
     * @param autoDepositItem
     * @throws Exception
     */
    private void addItemToAutoDepositItemsArray(JSONObject autoDepositItem) throws Exception {
        JSONArray tempArray = new JSONArray();

        // For 1st transaction, need to handle an empty JSONArray or null value
        if (getAutoDepositArrayThreadLocal().get() == null) {
            Logger.logComment("Adding First Transaction");
        } else {
            Logger.logComment("Previous Transactions exist");
            tempArray = getAutoDepositArrayThreadLocal().get();
        }
        tempArray.add(autoDepositItem);
        // Add transaction to existing JSONArray of transactions
        getAutoDepositArrayThreadLocal().set(tempArray);
    }


    /**
     * To add the JSONArray of AutoDepositItem into the final AutoDepositRegistration JSONObject
     *
     * @throws Exception
     */
    private void addArrayToAutoDepositsObject() throws Exception {
        JSONObject tempObject = new JSONObject();
        tempObject.put(autoDepositItems, getAutoDepositArrayThreadLocal().get());
        getTotalAutoDepositsThreadLocal().set(tempObject);
    }

    /**
     * Get transactions object
     *
     * @return all transactions JSONObject
     * @throws Exception
     */
    public JSONObject getTotalAutoDeposits() throws Exception {
        return totalAutoDeposits.get();
    }

    /**
     * ThreadLocal value of transactions JSONObject
     *
     * @return
     * @throws Exception
     */
    private ThreadLocal<JSONArray> getAutoDepositArrayThreadLocal() throws Exception {
        return autoDepositArray;
    }

    /**
     * ThreadLocal value of transactions JSONArray
     *
     * @return
     * @throws Exception
     */
    private ThreadLocal<JSONObject> getTotalAutoDepositsThreadLocal() throws Exception {
        return totalAutoDeposits;
    }

    /**
     * Add individual Money Receive transactions to JSONObject
     *
     * @param autoDepositEmail       - autoDeposit email
     * @param autoDepositIntoAccount - autoDeposit into account
     * @param autoDepositStatus      - autoDeposit Status
     * @param adLegalName            - LegalName
     * @return JSONObject of individual transaction
     */
    public JSONObject addAutoDepositItem(String autoDepositEmail, String autoDepositIntoAccount, String autoDepositStatus, String adLegalName) {
        JSONObject transactionObj = new JSONObject();
        transactionObj.put(email, autoDepositEmail);
        transactionObj.put(account, autoDepositIntoAccount);
        transactionObj.put(status, autoDepositStatus);
        transactionObj.put(legalName, adLegalName);
        return transactionObj;
    }

    /**
     * Get count of total AutoDeposit
     *
     * @return count of transactions
     * @throws Exception
     */
    public int getTotalAutoDepositsCount() throws Exception {
        return ((JSONArray) getTotalAutoDeposits().get(autoDepositItems)).size();
    }

    /**
     * Get Pending AutoDeposit Items in JSON object
     *
     * @return get the JSON object of Pending Transactions
     * @throws Exception
     */
    public JSONObject getPendingAutoDepositItems() throws Exception {
        // Get total transactions
        JSONArray totalTransactions = (JSONArray) getTotalAutoDeposits().get(autoDepositItems);
        JSONArray tempArray = new JSONArray();
        // Get only pending transactions into a temporary array
        for (int i = 0; i < totalTransactions.size(); i++) {
            if (getStatus(getAutoDepositItem(i)).equalsIgnoreCase(autoDepositStatusEnum.PENDING.toString())) {
                tempArray.add(getAutoDepositItem(i));
            }
        }
        // Create a new pending transactions JSONObject
        JSONObject pendingAutoDepositItems = new JSONObject();
        pendingAutoDepositItems.put(autoDepositItems, tempArray);

        return pendingAutoDepositItems;
    }

    /**
     * Get Registered AutoDeposit Items in JSON object
     *
     * @return get the JSON object of Pending Transactions
     * @throws Exception
     */
    public JSONObject getRegisteredAutoDepositItems() throws Exception {
        // Get total transactions
        JSONArray totalTransactions = (JSONArray) getTotalAutoDeposits().get(autoDepositItems);
        JSONArray tempArray = new JSONArray();
        // Get only pending transactions into a temporary array
        for (int i = 0; i < totalTransactions.size(); i++) {
            if (getStatus(getAutoDepositItem(i)).equalsIgnoreCase(autoDepositStatusEnum.REGISTERED.toString())) {
                tempArray.add(getAutoDepositItem(i));
            }
        }
        // Create a new pending transactions JSONObject
        JSONObject registeredAutoDepositItems = new JSONObject();
        registeredAutoDepositItems.put(autoDepositItems, tempArray);

        return registeredAutoDepositItems;
    }

    /**
     * Get individual Pending AutoDeposit by index
     *
     * @param index - index of individual AutoDeposit Item
     * @return - JSONObject of individual transaction
     * @throws Exception
     */
    public JSONObject getPendingAutoDepositItem(int index) throws Exception {
        return (JSONObject) ((JSONArray) getPendingAutoDepositItems().get(autoDepositItems)).get(index);
    }

    /**
     * Get individual Registered AutoDeposit by index
     *
     * @param index - index individual AutoDeposit Item
     * @return - JSONObject of individual transaction
     * @throws Exception
     */
    public JSONObject getRegisteredAutoDepositItem(int index) throws Exception {
        return (JSONObject) ((JSONArray) getRegisteredAutoDepositItems().get(autoDepositItems)).get(index);
    }

    /**
     * Get Status of an individual transaction
     *
     * @param autoDepositItem - individual transaction object
     * @return - status
     * @throws Exception
     */
    private String getStatus(JSONObject autoDepositItem) throws Exception {
        return autoDepositItem.get(status).toString();
    }

    /**
     * Get count of only Pending Auto Deposit items
     *
     * @return count of pending transactions
     * @throws Exception
     */
    public int getCountOfPendingAutoDepositItems() throws Exception {
        int count = ((JSONArray) getPendingAutoDepositItems().get(autoDepositItems)).size();
        Logger.logComment(String.format("Count of Pending Auto Deposit Items: %s", count));
        return count;
    }

    /**
     * Get count of only Registered Auto Deposit items
     *
     * @return count of registered transactions
     * @throws Exception
     */
    public int getCountOfRegisteredAutoDepositItems() throws Exception {
        int count = ((JSONArray) getRegisteredAutoDepositItems().get(autoDepositItems)).size();
        Logger.logComment(String.format("Count of Registered Auto Deposit Items: %s", count));
        return count;
    }

    /**
     * Get individual transactions by index
     *
     * @param index - individual transaction number
     * @return - JSONObject of individual transaction
     * @throws Exception
     */
    public JSONObject getAutoDepositItem(int index) throws Exception {
        return (JSONObject) ((JSONArray) getTotalAutoDeposits().get(autoDepositItems)).get(index);
    }

}


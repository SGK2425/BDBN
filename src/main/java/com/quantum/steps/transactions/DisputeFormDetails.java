package com.quantum.steps.transactions;

import com.quantum.steps.Logger;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

public class DisputeFormDetails {

    //Key of JSONObject for individual transactions
    private final String merchant = "merchant";
    private final String amount = "amount";
    private final String transactionDate = "transactionDate";
    private final String postedDate = "postedDate";
    private final String creditCardCharged = "creditCardNumber";
    private final String confirmationNumber = "confirmationNumber";
    private final String isDisputable = "isDisputable";
    private final String disputeDetails = "disputeDetails";

    public final String disputes = "disputes";
    public final String reason = "reason";

    // Values of individual transactions
    private static ThreadLocal<String> disputeMerchant = new ThreadLocal<>();
    private static ThreadLocal<String> disputeAmount = new ThreadLocal<>();
    private static ThreadLocal<String> disputeTransactionDate = new ThreadLocal<>();
    private static ThreadLocal<String> disputePostedDate = new ThreadLocal<>();
    private static ThreadLocal<String> disputeCreditCardCharged = new ThreadLocal<>();
    private static ThreadLocal<String> disputeConfirmationNumber = new ThreadLocal<>();
    private static ThreadLocal<Boolean> isTxnDisputable = new ThreadLocal<>();

    /*
     To store the Reason and Details Data while filling out the dispute form. Ensure that this object is reset by using one of the rest methods
     'resetDisputeReasonsAndDetails()' while the reason is being selected.
     */
    private static ThreadLocal<JSONObject> reasonAndDetailsDataObj = new ThreadLocal<>();

    // Total Transactions JSON and JSONArray
    private static ThreadLocal<JSONObject> totalDisputes = new ThreadLocal<>();
    private static ThreadLocal<JSONArray> disputedTxnArray = new ThreadLocal<>();

    /**
     * Setter methods for Merchant Name / Amount / Posted Date / Transaction Date / Credit Card / Confirmation Number / isDisputable Transaction
     * @param value
     */

    public void setMerchantName(String value) {
        Logger.logComment(String.format("Merchant Name set to: %s", value));
        disputeMerchant.set(value);
    }

    public void setDisputeAmount(String value) {
        Logger.logComment(String.format("Amount set to: %s", value));
        disputeAmount.set(value);
    }

    public void setTransactionDate(String value) {
        Logger.logComment(String.format("Transaction Date set to: %s", value));
        disputeTransactionDate.set(value);
    }

    public void setPostedDate(String value) {
        Logger.logComment(String.format("Posted Date set to: %s", value));
        disputePostedDate.set(value);
    }

    public void setCreditCardNumber(String value) {
        Logger.logComment(String.format("Credit Card Number set to: %s", value));
        disputeCreditCardCharged.set(value);
    }

    public void setDisputeConfirmationNumber(String value) {
        Logger.logComment(String.format("Dispute Confirmation Number set to: %s", value));
        disputeConfirmationNumber.set(value);
    }

    public void setIsDisputable(Boolean isDisputable) {
        Logger.logComment(String.format("Auto deposit status set to: %s", isDisputable));
        isTxnDisputable.set(isDisputable);
    }

    /**
     * Getter Methods for Merchant Name / Amount / Posted Date / Transaction Date / Credit Card / Confirmation Number / isDisputable Transaction / Reasons and Details Data object
     */
    public String getAmount() {
        return disputeAmount.get();
    }

    public String getMerchantName() {
        return disputeMerchant.get();
    }

    public String getTransactionDate() {
        return disputeTransactionDate.get();
    }

    public String getPostedDate() {
        return disputePostedDate.get();
    }

    public String getCreditCardCharged() {
        return disputeCreditCardCharged.get();
    }

    public String getConfirmationNumber() {
        return disputeConfirmationNumber.get();
    }

    public Boolean isTxnDisputable() {
        return isTxnDisputable.get();
    }

    public JSONObject getDisputeReasonsAndDetailsDataObject() {
        return reasonAndDetailsDataObj.get();
    }


    /**
     * Reset Methods for Merchant Name / Amount / Posted Date / Transaction Date / Credit Card / Confirmation Number / isDisputable Transaction
     */
    public void resetAll() {
        resetAmount();
        resetMerchantName();
        resetTransactionDate();
        resetPostedDate();
        resetCreditCardCharged();
        resetIsTxnDisputableFlag();
        resetDisputeReasonsAndDetails();
    }

    private void resetAmount() {
        disputeAmount.set("");
    }

    private void resetMerchantName() {
        disputeMerchant.set("");
    }

    private void resetPostedDate() {
        disputePostedDate.set("");
    }

    private void resetTransactionDate() {
        disputeTransactionDate.set("");
    }

    private void resetCreditCardCharged() {
        disputeCreditCardCharged.set("");
    }

    private void resetIsTxnDisputableFlag() {
        isTxnDisputable.set(false);
    }

    public void resetDisputeReasonsAndDetails() {
        reasonAndDetailsDataObj.set(new JSONObject());
    }

    /**
     * Get the Key's for JSON
     */
    public String getAmountKey() {
        return amount;
    }

    public String getMerchantNameKey() {
        return merchant;
    }

    public String getPostedDateKey() {
        return postedDate;
    }

    public String getTransactionDateKey() {
        return transactionDate;
    }

    public String getCreditCardChargedKey() {
        return creditCardCharged;
    }

    public String getConfirmationNumberKey() {
        return confirmationNumber;
    }

    public String getIsDisputableKey() {
        return isDisputable;
    }

    public String getDisputeReasonAndDetailsKey() {
        return disputeDetails;
    }

    /**
     * Keep adding the Dispute reason / form details to the disputeReasonAndDetailsObj object.
     * @param keyLabel - Key of the object. Can be reason or the UI labels
     * @param value - Value of the reason or UI labels
     */
    public void addDisputeFormDetails(String keyLabel, String value) {
        String.format("Setting Dispute Reason / Detail in object with key '%s' and value '%s'", keyLabel, value);
        reasonAndDetailsDataObj.get().put(keyLabel, value);
    }

    /**
     * remove Dispute reason / form details from the disputeReasonAndDetailsObj object.
     * @param keyLabel - Key of the object. Can be reason or the UI labels
     */
    public void removeDisputeFormDetails(String keyLabel) {
        String.format("Remove Dispute Reason / Detail in object with key '%s'", keyLabel);
        reasonAndDetailsDataObj.get().remove(keyLabel);
    }

    /**
     * To Create a Dispute Object during Dispute CC transaction
     * @param singleDispute - single Dispute object (JSON Object)
     * @throws Exception
     */
    public void createDisputeObject(JSONObject singleDispute) throws Exception {
        addDisputeToDisputesArray(singleDispute);
        addArrayToDisputeObject();
    }

    /**
     * Add details of dispute into a JSON object. Parameters to be passed to dispute
     * @param txnAmount  amount
     * @param txnMerchant merchant
     * @param txnDate transaction date
     * @param txnPostedDate posted date
     * @param txnCreditCard credit card charged
     * @param isTxnDisputable flag to check if transaction is disputable
     * @param txnReasonAndDetails dispute reason and form details JSONObject
     * @return JSONObject for dispute with transaction and reason details
     */
    public JSONObject addDisputeDetails(String txnAmount, String txnMerchant, String txnDate, String txnPostedDate, String txnCreditCard, boolean isTxnDisputable, JSONObject txnReasonAndDetails) {
        Logger.logAction("Adding Dispute details to Dispute Object");

        // Use Thread Local for parallel execution
        ThreadLocal<JSONObject> disputeObjectThread = new ThreadLocal<>();
        
        disputeObjectThread.set(new JSONObject());
        disputeObjectThread.get().put(amount, txnAmount);
        disputeObjectThread.get().put(merchant, txnMerchant);
        disputeObjectThread.get().put(transactionDate, txnDate);
        disputeObjectThread.get().put(postedDate, txnPostedDate);
        disputeObjectThread.get().put(creditCardCharged, txnCreditCard);
        disputeObjectThread.get().put(isDisputable, isTxnDisputable);
        disputeObjectThread.get().put(disputeDetails, txnReasonAndDetails);

        return disputeObjectThread.get();
    }

    /**
     * Get all disputed transactions in JSONObject
     * @return all disputes JSONObject
     * @throws Exception
     */
    public JSONObject getAllDisputes() throws Exception {
        return totalDisputes.get();
    }

    /**
     * Get JSONArray of all disputes
     * @return all disputes JSONArray
     * @throws Exception
     */
    private JSONArray getAllDisputesArray() throws Exception {
        return getDisputeArrayThreadLocal().get();
    }

    /**
     * ThreadLocal value of all disputes JSONArray
     * @return JSONArray
     * @throws Exception
     */
    private ThreadLocal<JSONArray> getDisputeArrayThreadLocal() throws Exception {
        return disputedTxnArray;
    }

    /**
     * ThreadLocal value of transactions JSONObject
     * @return JSONObject
     * @throws Exception
     */
    private ThreadLocal<JSONObject> getAllDisputesObjectThreadLocal() throws Exception {
        return totalDisputes;
    }


    /**
     * To add a transaction as a new entry in the existing JSONArray
     * @param disputeSubmission
     * @throws Exception
     */
    private void addDisputeToDisputesArray(JSONObject disputeSubmission) throws Exception {
        JSONArray tempArray = new JSONArray();

        // For 1st transaction, need to handle an empty JSONArray or null value
        if (getDisputeArrayThreadLocal().get() == null) {
            Logger.logComment("Adding First Transaction");
        } else {
            Logger.logComment("Previous Transactions exist");
            tempArray = getDisputeArrayThreadLocal().get();
        }
        tempArray.add(disputeSubmission);
        // Add transaction to existing JSONArray of transactions
        getDisputeArrayThreadLocal().set(tempArray);
    }

    /**
     * To add the JSONArray of transactions into the final transactions JSONObject
     * @throws Exception
     */
    private void addArrayToDisputeObject() throws Exception {
        JSONObject tempObject = new JSONObject();
        tempObject.put(disputes, getDisputeArrayThreadLocal().get());
        getAllDisputesObjectThreadLocal().set(tempObject);
    }

    private int getTotalNumberOfDisputes() throws Exception {
        return getAllDisputesArray().size();
    }

    public JSONObject getDisputeDetailsByIndex(int index) throws Exception {
        Logger.logComment(String.format("Getting Disputed transaction details by index '%d'", index));
        if (index >= getTotalNumberOfDisputes()) {
            Logger.logWarning(String.format("We only have %d recorded disputes and hence cannot get dispute for %d index", getTotalNumberOfDisputes(), index ));
            throw new Exception(String.format("We only have %d recorded disputes and hence cannot get dispute for %d index", getTotalNumberOfDisputes(), index ));
        }

        return  (JSONObject) (getAllDisputesArray()).get(index);
    }

    /*
     *************************** DEMO - START ***************************
     */

    public void submitDispute() throws Exception {
        Logger.logAction("Submit a Dispute for CC Transaction");
        JSONObject disputeObj;
        disputeObj = addDisputeDetails(getAmount(), getMerchantName(), getTransactionDate(), getPostedDate(), getCreditCardCharged(),
                isTxnDisputable(), getDisputeReasonsAndDetailsDataObject());
        createDisputeObject(disputeObj);
        resetAll();
    }

    /**
     * Test Case : Submit a dispute
     */
    public void testCase1() throws Exception {
        setDisputeAmount("12.31");
        setCreditCardNumber("5510-2900-1300-0012");
        setMerchantName("Coca Cola");
        setIsDisputable(true);
        setTransactionDate("4 Oct 2019");
        setPostedDate("6 Oct 2019");
        setDisputeConfirmationNumber("CXHJG7");
        resetDisputeReasonsAndDetails();
        selectReason("I did not authorize this transaction");
        addInfo();
        contactedMerchant();
        submitDispute();
    }

    /**
     * Test Case : Submit a dispute
     */
    public void testCase2() throws Exception {
        setDisputeAmount("42.31");
        setCreditCardNumber("4139-2900-1300-0012");
        setMerchantName("Pepsi Cola");
        setIsDisputable(true);
        setTransactionDate("4 Nov 2019");
        setPostedDate("6 Nov 2019");
        setDisputeConfirmationNumber("CXHJG7");
        resetDisputeReasonsAndDetails();
        selectReason("Cancelled Subscription");
        addInfo();
        contactedMerchant();
        submitDispute();
    }

    private void selectReason(String reasonToSelect) throws Exception {
        addDisputeFormDetails(reason, reasonToSelect);
    }
    private void addInfo() throws Exception {
        addDisputeFormDetails("Additional Info", "I did not make this transaction, not sure who did");
    }

    private void contactedMerchant() throws Exception {
        addDisputeFormDetails("Have you contacted merchant", "Yes");
    }


    /**
     * main class to demonstrate use of dispute object
     * @param args
     * @throws Exception
     */
    public static void main(String[] args) throws Exception {

        DisputeFormDetails dispute = new DisputeFormDetails();

        JSONArray allDisputes;
        JSONObject singleDispute;
        JSONObject singleDisputeDetails;

        // Execute Test Scenarios
        dispute.testCase1();
        dispute.testCase2();

        Logger.logComment("Total Dispute JSON object : " + dispute.getAllDisputes().toJSONString());

        allDisputes = (JSONArray) dispute.getAllDisputes().get(dispute.disputes);
        Logger.logComment("Number of Disputes Submitted in this session: " + allDisputes.size());

        singleDispute = (JSONObject) allDisputes.get(0);
        Logger.logComment("Amount to dispute: " + singleDispute.get(dispute.amount));
        Logger.logComment("Merchant of dispute: " + singleDispute.get(dispute.merchant));
        Logger.logComment("Transaction Date of dispute: " + singleDispute.get(dispute.transactionDate));

        singleDisputeDetails = (JSONObject) singleDispute.get(dispute.disputeDetails);
        Logger.logComment("Dispute Reason and Details JSONObject: " + singleDisputeDetails);
        Logger.logComment("Dispute Reason: " + singleDisputeDetails.get(dispute.reason));

        Logger.logComment("Get 1st Dispute Details: " + dispute.getDisputeDetailsByIndex(0));
        Logger.logComment("Get 1st Dispute Details: " + dispute.getDisputeDetailsByIndex(0).get(dispute.getAmountKey()));

        singleDispute = (JSONObject) dispute.getDisputeDetailsByIndex(0).get(dispute.getDisputeReasonAndDetailsKey());
        Logger.logComment("Get 1st Dispute Details: " + singleDispute);

        Logger.logComment("Get 1st Dispute Details: " + singleDispute.keySet());
    }

    /*
     *************************** DEMO - END ***************************
     */


}

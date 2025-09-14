package com.quantum.steps.transactions;

import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.westernUnion.BOS_GetCountryInfo;
import com.quantum.steps.api.bos.westernUnion.BOS_InitSendMoneyTransfer;
import com.quantum.steps.ui.westernUnion.transferHistory.WUTransferHistoryBase;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

import java.util.List;

public class WUMoneyTransferTransaction {

    //Key of JSONObject for individual transactions
    private final String transactions = "transactions";
    private final String account = "account";
    private final String recipientName  = "recipientName";
    private final String recipientEmail = "recipientEmail";
    private final String confirmationNumber = "confirmationNumber";
    private final String appType = "appType";
    private final String controlNumber = "controlNumber";
    private final String canadianAmount = "canadianAmount";
    private final String destinationCountry = "destinationCountry";
    private final String destinationCurrencyCode = "destinationCurrencyCode";
    private final String exchangeRate = "exchangeRate";
    private final String discountAmount = "discountAmount";
    private final String destinationAmount = "destinationAmount";
    private final String status = "status";
    private final String totalAmount = "totalAmount";
    private final String fee = "fee";
    private final String date = "date";

    // Values of individual transactions
    protected ThreadLocal<List<String>> acctList = new ThreadLocal<>();
    protected ThreadLocal<String> wuAccount = new ThreadLocal<>();
    protected ThreadLocal<String> wuAddress = new ThreadLocal<>();
    protected ThreadLocal<String> wuPhone = new ThreadLocal<>();
    protected ThreadLocal<String> wuSenderName = new ThreadLocal<>();
    protected ThreadLocal<String> wuCurrency = new ThreadLocal<>();
    protected ThreadLocal<List<String>> currencyList = new ThreadLocal<>();
    protected ThreadLocal<String> wuDestinationCurrencyCode = new ThreadLocal<>();
    protected ThreadLocal<List<String>> provinceList = new ThreadLocal<>();
    protected ThreadLocal<List<String>> cityList = new ThreadLocal<>();
    protected ThreadLocal<String> wuProvince = new ThreadLocal<>();
    protected ThreadLocal<String> wuCity = new ThreadLocal<>();
    protected ThreadLocal<String> wuCountry = new ThreadLocal<>();
    protected ThreadLocal<String> wuCanadianAmount = new ThreadLocal<>();
    protected ThreadLocal<String> wuDestinationAmount = new ThreadLocal<>();
    protected ThreadLocal<String> wuDiscountAmount = new ThreadLocal<>();
    protected ThreadLocal<String> wuExchangeRate = new ThreadLocal<>();
    protected ThreadLocal<String> wuPromoCode = new ThreadLocal<>();
    protected ThreadLocal<String> wuOriginalFeeAmount = new ThreadLocal<>();
    protected ThreadLocal<String> wuTotalFeeAmount = new ThreadLocal<>();
    protected ThreadLocal<String> wuPromoCodeMsg = new ThreadLocal<>();
    protected ThreadLocal<String> wuRecipientFirstName = new ThreadLocal<>();
    protected ThreadLocal<String> wuRecipientLastName = new ThreadLocal<>();
    protected ThreadLocal<String> wuRecipientEmail = new ThreadLocal<>();
    protected ThreadLocal<String> wuConfirmationNumber = new ThreadLocal<>();
    protected ThreadLocal<String> wuControlNumber = new ThreadLocal<>();
    protected ThreadLocal<String> wuTransactionDate = new ThreadLocal<>();
    protected ThreadLocal<String> wuRecipientName = new ThreadLocal<>();
    protected ThreadLocal<String> wuSecurityQuestion = new ThreadLocal<>();
    protected ThreadLocal<String> wuSecurityAnswer = new ThreadLocal<>();
    private static ThreadLocal<String> sendWUStatus = new ThreadLocal<>();


    // Total Transactions JSON and JSONArray
    private static ThreadLocal<JSONObject> totalWUMoneyTransfers = new ThreadLocal<>();
    private static ThreadLocal<JSONArray> wuMoneyTransferArray = new ThreadLocal<>();


    // Getter methods :
    public List<String> getAcctList() {
        Logger.logAction("Getting the list of accounts eligible to be displayed on Accounts dropdown");
        return acctList.get();
    }

     public String getAccountSelected() {
         Logger.logAction("Get Account selected");
         return wuAccount.get();
    }

    public String getAddress() {
        Logger.logAction("Get Sender Address");
        return wuAddress.get();
    }

    public String getPhone() {
        Logger.logAction("Get Sender Phone Number");
        return wuPhone.get();
    }

    public String getName() {
        Logger.logAction("Get Sender Name");
        return wuSenderName.get();
    }

    public List<String> getProvinceList() {
        Logger.logAction("Getting the list of Province");
        return provinceList.get();
    }

    public String getProvinceSelected() {
        Logger.logAction("Get Province selected");
        return wuProvince.get();
    }

    public List<String> getCityList() {
        Logger.logAction("Getting the list of City");
        return cityList.get();
    }

    public String getCitySelected() {
        Logger.logAction("Get City selected");
        return wuCity.get();
    }
    public String getCountrySelected() {
        Logger.logAction("Get Country selected");
        return wuCountry.get();
    }

    public List<String> getCurrencyList() {
        Logger.logAction("Getting the list of Currencies");
        return currencyList.get();
    }

    public String getCurrencySelected() {
        Logger.logAction("Get Currency selected");
        return wuCurrency.get();
    }

    public String getDestinationCurrencyCode() {
        Logger.logAction("Get Destination currency code");
        return wuDestinationCurrencyCode.get();
    }

    public String getCanadianAmt() {
        Logger.logAction("Get Canadian Amount");
       return wuCanadianAmount.get();
    }

    public String getDestinationAmt() {
        Logger.logAction("Get Destination Amount");
        return wuDestinationAmount.get();
    }

    public String getDiscountAmt() {
        Logger.logAction("Get Discount Amount");
        return wuDiscountAmount.get();
    }

    public String getExchangeRate() {
        Logger.logAction("Get Exchange rate");
        return wuExchangeRate.get();
    }

    public String getOriginalFeeAmount() {
        Logger.logAction("Get Original Fee Amount");
        return wuOriginalFeeAmount.get();
    }

    public String getPromoCode() {
        Logger.logAction("Get Promo Code");
        return wuPromoCode.get();
    }

    public String getTotalAmount() {
        Logger.logAction("Get Total Amount");
        return wuTotalFeeAmount.get();
    }
    public String getPromoCodeMsg() {
        Logger.logAction("Get Promo Code Message");
        return wuPromoCodeMsg.get();
    }

    public String getRecipientFirstName() {
        Logger.logAction("Get Recipient First Name");
        return wuRecipientFirstName.get();
    }

    public String getRecipientLastName() {
        Logger.logAction("Get Recipient Last Name");
        return wuRecipientLastName.get();
    }

    public String getRecipientEmail() {
        Logger.logAction("Get Recipient Email Address");
        return wuRecipientEmail.get();
    }

    public String getConfirmationNumber() {
        Logger.logAction("Get Confirmation Number");
        return wuConfirmationNumber.get();
    }

    public String getTransactionControlNumber() {
        Logger.logAction("Get Transaction Control Number");
        return wuControlNumber.get();
    }

    public String getTransactionDate() {
        Logger.logAction("Get Transaction Date and Time");
        return wuTransactionDate.get();
    }

    public String getRecipientName() {
        Logger.logAction("Get Recipient Name");
        return wuRecipientName.get();
    }

    public String getSendWUStatus() {
        Logger.logAction("Get WU Transaction Status");
        return sendWUStatus.get();
    }

    public String getSecurityQuestion() {
        Logger.logAction("Get Security Question");
        return wuSecurityQuestion.get();
    }

    public String getSecurityAnswer() {
        Logger.logAction("Get Security Answer");
        return wuSecurityAnswer.get();
    }
    // Setter methods:

    public void setAcctList(List<String> values) {
        Logger.logAction("Setting the list of accounts eligible to be displayed on Accounts dropdown");
        acctList.set(values);
    }

    public void setAccountSelected(String value) {
        Logger.logAction(String.format("Set Account selected to '%s'",value));
        wuAccount.set(value);
    }

    public void setAddress(String value) {
        Logger.logAction(String.format("Sender Address set to '%s'",value));
        wuAddress.set(value);
    }

    public void setPhone(String value) {
        Logger.logAction(String.format("Sender Phone Number set to '%s'",value));
        wuPhone.set(value);
    }

    public void setName(String value) {
        Logger.logAction(String.format("Sender Name set to '%s'",value));
        wuSenderName.set(value);
    }

    public void setProvinceList(List<String> values) {
        Logger.logAction("Setting the list of Provinces");
        provinceList.set(values);
    }

    public void setProvinceSelected(String value) {
        Logger.logAction(String.format("Set Province selected to '%s'",value));
        wuProvince.set(value);
    }

    public void setCityList(List<String> values) {
        Logger.logAction("Setting the list of Cities");
        cityList.set(values);
    }

    public void setCitySelected(String value) {
        Logger.logAction(String.format("Set City selected to '%s'",value));
        wuCity.set(value);
    }

    public void setCountrySelected(String value) {
        Logger.logAction(String.format("Set Country selected to '%s'",value));
        wuCountry.set(value);
    }
    public void setCurrencyList(List<String> values) {
        Logger.logAction("Setting the list of Currencies");
        currencyList.set(values);
    }

    public void setCurrencySelected(String value) {
        Logger.logAction(String.format("Set Currency selected to '%s'",value));
        wuCurrency.set(value);
    }

    public void setDestinationCurrency(String value) {
        Logger.logAction(String.format("Set Destination currency to '%s'",value));
        wuDestinationCurrencyCode.set(value);
    }
    public void setCanadianAmt(String value) {
        Logger.logAction(String.format("Set Canadian Amount to '%s'",value));
        wuCanadianAmount.set(value);
    }

    public void setDestinationAmt(String value) {
        Logger.logAction(String.format("Set Destination Amount to '%s'",value));
        wuDestinationAmount.set(value);
    }

    public void setDiscountAmt(String value) {
        Logger.logAction(String.format("Set Discount Amount to '%s'",value));
        wuDiscountAmount.set(value);
    }

    public void setExchangeRate(String value) {
        Logger.logAction(String.format("Set Exchange Rate to '%s'",value));
        wuExchangeRate.set(value);
    }

    public void setOriginalFeeAmount(String value) {
        Logger.logAction(String.format("Set Original Fee amount to '%s'",value));
        wuOriginalFeeAmount.set(value);
    }

    public void setPromoCode(String value) {
        Logger.logAction(String.format("Set Promo code to '%s'",value));
        wuPromoCode.set(value);
    }
    public void setTotalAmount(String value) {
        Logger.logAction(String.format("Set Total amount to '%s'",value));
        wuTotalFeeAmount.set(value);
    }
    public void setPromoCodeMsg(String value) {
        Logger.logAction(String.format("Set Promo code message to '%s'",value));
        wuPromoCodeMsg.set(value);
    }

    public void setRecipientFirstName(String value) {
        Logger.logAction(String.format("Set Recipient First Name to '%s'",value));
        wuRecipientFirstName.set(value);
    }

    public void setRecipientLastName(String value) {
        Logger.logAction(String.format("Set Recipient Last Name to '%s'",value));
        wuRecipientLastName.set(value);
    }

    public void setRecipientEmail(String value) {
        Logger.logAction(String.format("Set Recipient Email to '%s'",value));
        wuRecipientEmail.set(value);
    }

    public void setConfirmationNumber(String value) {
        Logger.logAction(String.format("Set Confirmation Number to '%s'",value));
        wuConfirmationNumber.set(value);
    }

    public void setTransactionControlNumber(String value) {
        Logger.logAction(String.format("Set Control Number to '%s'",value));
        wuControlNumber.set(value);
    }

    public void setTransactionDate(String value) {
        Logger.logAction(String.format("Set Date time stamp to '%s'",value));
        wuTransactionDate.set(value);
    }

    public void setRecipientName(String value) {
        Logger.logAction(String.format("Set Recipient Full Name to '%s'",value));
        wuRecipientName.set(value);
    }

    public void setStatus(String value) {
        Logger.logComment(String.format("Transaction status set to: %s", value));
        sendWUStatus.set(value);
    }

    public void setSecurityQuestion(String value) {
        Logger.logComment(String.format("Security question set to: %s", value));
        wuSecurityQuestion.set(value);
    }

    public void setSecurityAnswer(String value) {
        Logger.logComment(String.format("Security answer set to: %s", value));
        wuSecurityAnswer.set(value);
    }

    public void resetWUForm() {
        resetCountrySelected();
        resetProvinceSelected();
        resetCitySelected();
        resetDiscountAmount();
        resetTotalAmount();
        resetAccountSelected();
        resetCanadianAmount();
        resetDestinationAmount();
        resetDestinationCurrencyCode();
        resetConfirmationNumber();
        resetControlNumber();
        resetRecipientEmail();
        resetRecipientName();
        resetFeeAmount();
        resetExchangeRate();
        resetTransactionDate();
        resetSecurityQuestion();
        resetSecurityAnswer();
    }
    private void resetCountrySelected() {
        wuCountry.set("");
    }

    private void resetProvinceSelected() {
        wuProvince.set("");
    }

    private void resetCitySelected() {
        wuCity.set("");
    }

    private void resetRecipientName() {
        wuRecipientName.set("");
    }

    private void resetRecipientEmail() {
        wuRecipientEmail.set("");
    }

    private void resetConfirmationNumber() {
        wuConfirmationNumber.set("");
    }

    private void resetControlNumber() {
        wuControlNumber.set("");
    }

    private void resetCanadianAmount() {
        wuCanadianAmount.set("");
    }

    private void resetDestinationAmount() {
        wuDestinationAmount.set("");
    }
    private void resetDestinationCurrencyCode() {
        wuDestinationCurrencyCode.set("");
    }

    private void resetTotalAmount() {
        wuTotalFeeAmount.set("");
    }

    private void resetFeeAmount() {
        wuOriginalFeeAmount.set("");
    }

    private void resetDiscountAmount() {
        wuDiscountAmount.set("");
    }

    private void resetExchangeRate() {
        wuExchangeRate.set("");
    }

    private void resetAccountSelected() {
        wuAccount.set("");
    }
    private void resetTransactionDate() {
        wuTransactionDate.set("");
    }

    private void resetSecurityQuestion() {
        wuSecurityQuestion.set("");
    }
    private void resetSecurityAnswer() {
        wuSecurityAnswer.set("");
    }

    /**
     * Get the Key's for JSON
     */
    public String getCanadianAmountKey() {
        return canadianAmount;
    }

    public String getAccountKey() {
        return account;
    }

    public String getRecipientNameKey() {
        return recipientName;
    }

    public String getRecipientEmailKey() {
        return recipientEmail;
    }

    public String getStatusKey() {
        return status;
    }

    public String getDestinationAmountKey() {
        return destinationAmount;
    }

    public String getDestinationCountryKey() {
        return destinationCountry;
    }

    public String getDestinationCurrencyCodeKey() {
        return destinationCurrencyCode;
    }

    public String getApplicationTypeKey() {
        return appType;
    }
    public String getTotalAmountKey() {
        return totalAmount;
    }
    public String getConfirmationNumberKey() {
        return confirmationNumber;
    }
    public String getSendWUDateKey() {
        return date;
    }
    public String getControlNumberKey() {
        return controlNumber;
    }

    public String getExchangeRateKey() {
        return exchangeRate;
    }
    public String getFeeKey() {
        return fee;
    }

    /**
     * To Create a Transaction Object during Money Transfers
     *
     * @param singleTransaction - single transaction object (JSON Object)
     * @throws Exception
     */
    public void createTransactionObject(JSONObject singleTransaction) throws Exception {
        addTransactionToWUMoneyTransferArray(singleTransaction);
        addArrayToWUMoneyTransferObject();
    }

    /**
     * To add a transaction as a new entry in the existing JSONArray
     *
     * @param transaction
     * @throws Exception
     */
    private void addTransactionToWUMoneyTransferArray(JSONObject transaction) throws Exception {
        JSONArray tempArray = new JSONArray();

        // For 1st transaction, need to handle an empty JSONArray or null value
        if (getWUMoneyTransferArrayThreadLocal().get() == null) {
            Logger.logComment("Adding First Transaction");
        } else {
            Logger.logComment("Previous Transactions exist");
            tempArray = getWUMoneyTransferArrayThreadLocal().get();
        }
        tempArray.add(transaction);
        // Add transaction to existing JSONArray of transactions
        getWUMoneyTransferArrayThreadLocal().set(tempArray);
    }

    /**
     * To add the JSONArray of transactions into the final transactions JSONObject
     *
     * @throws Exception
     */
    private void addArrayToWUMoneyTransferObject() throws Exception {
        JSONObject tempObject = new JSONObject();
        tempObject.put(transactions, getWUMoneyTransferArrayThreadLocal().get());
        getTotalWUMoneyTransferObjectThreadLocal().set(tempObject);
    }

    /**
     * ThreadLocal value of transactions JSONObject
     *
     * @return
     * @throws Exception
     */
    private ThreadLocal<JSONArray> getWUMoneyTransferArrayThreadLocal() throws Exception {
        return wuMoneyTransferArray;
    }

    /**
     * ThreadLocal value of transactions JSONArray
     *
     * @return
     * @throws Exception
     */
    private ThreadLocal<JSONObject> getTotalWUMoneyTransferObjectThreadLocal() throws Exception {
        return totalWUMoneyTransfers;
    }

    /**
     *
     * @param applicationType
     * @param wuAmount
     * @param wuRecipientName
     * @param wuRecipientEmail
     * @param wuConfirmationNumber
     * @param wuControlNum
     * @param wuDestinationCountry
     * @param wuDestinationCurrCode
     * @param wuDestinationAmt
     * @param wuExchangeRate
     * @param wuDiscountAmt
     * @param acct
     * @param wuStatus
     * @param wuTotalAmount
     * @param wuFee
     * @param wuDate
     * @return
     */
    public JSONObject addTransaction(String applicationType, String wuAmount, String wuRecipientName,
                                     String wuRecipientEmail, String wuConfirmationNumber, String wuControlNum, String wuDestinationCountry,
                                     String wuDestinationCurrCode, String wuDestinationAmt, String wuExchangeRate, String wuDiscountAmt, String acct, String wuStatus,
                                     String wuTotalAmount, String wuFee, String wuDate) {
        JSONObject transactionObj = new JSONObject();

        transactionObj.putIfAbsent(appType, applicationType);
        transactionObj.put(canadianAmount, wuAmount);
        transactionObj.put(recipientName, wuRecipientName);
        transactionObj.put(recipientEmail, wuRecipientEmail);
        transactionObj.put(confirmationNumber, wuConfirmationNumber);
        transactionObj.put(controlNumber, wuControlNum);
        transactionObj.put(destinationCountry, wuDestinationCountry);
        transactionObj.put(destinationCurrencyCode, wuDestinationCurrCode);
        transactionObj.put(destinationAmount, wuDestinationAmt);
        transactionObj.put(exchangeRate, wuExchangeRate);
        transactionObj.put(discountAmount, wuDiscountAmt);
        transactionObj.put(account, acct);
        transactionObj.put(status, wuStatus);
        transactionObj.put(totalAmount, wuTotalAmount);
        transactionObj.put(fee, wuFee);
        transactionObj.put(date, wuDate);
        return transactionObj;
    }

    /**
     * Creating a JSONObject for getPrepareRemittance API before submission with the values gathered on Step 1 of Send WU based on the Inputs
     * @return
     * @throws Exception
     */
    public JSONObject getWUReviewObject() throws Exception {
        JSONObject transactionObj = new JSONObject();
        String provinceIndex = BOS_GetCountryInfo.getProvinceIndex(getProvinceSelected());
        transactionObj.put(BOS_Base.Key.account, BOS_InitSendMoneyTransfer.getAccountIndex(getAccountSelected()));
        transactionObj.put(BOS_Base.Key.canadianAmount, getCanadianAmt());
        transactionObj.put(BOS_Base.Key.destinationAmount, getDestinationAmt());
        transactionObj.put(BOS_Base.Key.country, BOS_InitSendMoneyTransfer.getCountryIndexBasedOnName(getCountrySelected()));
        transactionObj.put(BOS_Base.Key.destinationProvince, provinceIndex);
        transactionObj.put(BOS_Base.Key.destinationCurrency, getDestinationCurrencyCode());
        transactionObj.put(BOS_Base.Key.emailaddress, getRecipientEmail());
        transactionObj.put(BOS_Base.Key.firstName, getRecipientFirstName());
        transactionObj.put(BOS_Base.Key.lastName, getRecipientLastName());
        transactionObj.put(BOS_Base.Key.promoCode, getPromoCode());
        transactionObj.put(BOS_Base.Key.securityQuestion, getSecurityQuestion());
        transactionObj.put(BOS_Base.Key.securityResponse1, getSecurityAnswer());
        transactionObj.put(BOS_Base.Key.totalAmount, getTotalAmount());
        transactionObj.put(BOS_Base.Key.floatingExchangeRateIndicator, BOS_GetCountryInfo.getFloatingExchangeRateIndicator());
        return transactionObj;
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
     * Get transactions object
     *
     * @return all transactions JSONObject
     * @throws Exception
     */
    public JSONObject getTotalWUMoneyTransfers() throws Exception {
        return totalWUMoneyTransfers.get();
    }

    /**
     * Get an individual Pending Transaction
     *
     * @param index index of transaction
     * @return individual transaction
     * @throws Exception
     */
    public JSONObject getPendingTransaction(int index) throws Exception {
        return (JSONObject) ((JSONArray) getPendingTransactions().get(transactions)).get(index);
    }


    /**
     * Get count of only Pending Transactions
     *
     * @return count of pending transactions
     * @throws Exception
     */
    public int getCountOfPendingMoneyTransfers() throws Exception {
        int count = ((JSONArray) getPendingTransactions().get(transactions)).size();
        Logger.logComment(String.format("Count of Pending WU Money Transfers: %s", count));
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
        return (JSONObject) ((JSONArray) getTotalWUMoneyTransfers().get(transactions)).get(index);
    }

    /**
     * Get Pending Transactions in JSON object
     *
     * @return get the JSON object of Pending Transactions
     * @throws Exception
     */
    public JSONObject getPendingTransactions() throws Exception {
        // Get total transactions
        JSONArray totalTransactions = (JSONArray) getTotalWUMoneyTransfers().get(transactions);
        JSONArray tempArray = new JSONArray();
        // Get only pending transactions into a temporary array
        for (int i = 0; i < totalTransactions.size(); i++) {
            if (getStatus(getTransaction(i)).equalsIgnoreCase(WUTransferHistoryBase.WU_FILTER_STATUS.PENDING.toString())) {
                tempArray.add(getTransaction(i));
            }
        }
        // Create a new pending transactions JSONObject
        JSONObject pendingTransactions = new JSONObject();
        pendingTransactions.put(transactions, tempArray);

        return pendingTransactions;
    }
}
package com.quantum.steps.transactions;

import com.quantum.steps.Logger;

public class RGMTSendMoney {

    //Key of JSONObject for individual transactions
    private final String transactions = "transactions";
    private final String transferAmount = "transferAmount";
    private final String contactReceives = "contactReceives";
    private final String account = "account";
    private final String status = "status";
    private final String confirmationNumber = "confirmationNumber";
    private final String appType = "appType";
    private final String exchangeRate = "exchangeRate";
    private final String alert = "alert";
    private final String reason = "reason";

    // Values of individual transactions
    private static ThreadLocal<String> sendRGMTTransferAmount = new ThreadLocal<>();
    private static ThreadLocal<String> sendRGMTAccount = new ThreadLocal<>();
    private static ThreadLocal<String> sendRGMTContactReceives = new ThreadLocal<>();
    private static ThreadLocal<String> sendRGMTExchangeRate = new ThreadLocal<>();
    private static ThreadLocal<String> sendRGMTAlert = new ThreadLocal<>();
    private static ThreadLocal<String> sendRGMTReason = new ThreadLocal<>();
    private static ThreadLocal<String> sendRGMTStatus = new ThreadLocal<>();
    private static ThreadLocal<String> sendRGMTConfirmationNumber = new ThreadLocal<>();
    private static ThreadLocal<String> sendRGMTSendCurrency = new ThreadLocal<>();
    private static ThreadLocal<String> sendRGMTReceiveCurrency = new ThreadLocal<>();
    private static ThreadLocal<String> sendRGMTSendDate = new ThreadLocal<>();
    private static ThreadLocal<String> senderPhoneNumber = new ThreadLocal<>();
    private static ThreadLocal<String> senderSourceOfIncome = new ThreadLocal<>();
    private static ThreadLocal<String> senderNationality = new ThreadLocal<>();
    private static ThreadLocal<String> senderOccupation= new ThreadLocal<>();

    /**
     * Setter methods for Amount / Account / Contact / Message / Status / Confirmation Number /Auto deposit status flag
     *
     * @param value
     */
    public void setTransferAmount(String value) {
        value = "$" + value + " CAD";
        sendRGMTTransferAmount.set(value);
    }

    /**
     * Setter methods for Amount / Account / Contact / Message / Status / Confirmation Number /Auto deposit status flag
     *
     * @param value
     */
    public void setContactReceives(String value) {sendRGMTContactReceives.set(value); }
    public void setAccount(String value) {
        sendRGMTAccount.set(value);
    }
    public void setExchangeRate(String value) {sendRGMTExchangeRate.set(value); }
    public void setAlert(String value) {
        sendRGMTAlert.set(value);
    }
    public void setReason(String value) {
        sendRGMTReason.set(value);
    }
    public void setStatus(String value) {
        sendRGMTStatus.set(value);
    }
    public void setSendCurrency(String value) {
        sendRGMTSendCurrency.set(value);
    }
    public void setRecieveCurrency(String value) {
        sendRGMTReceiveCurrency.set(value);
    }
    public void setSendDate(String value) {
        sendRGMTSendDate.set(value);
    }
    public void setSenderPhoneNumber(String value) {  senderPhoneNumber.set(value);   }
    public void setSenderSourceOfIncome(String value) {
        senderSourceOfIncome.set(value);
    }
    public void setSenderNationality(String value) {
        senderNationality.set(value);
    }
    public void setSenderOccupation(String value) {
        senderOccupation.set(value);
    }

    /**
     * Getter Methods for Amount / Account / Contact / Message / Sender Email / Status / Confirmation Number /Auto deposit status
     */
    public String getRecieveCurrency() {return sendRGMTReceiveCurrency.get();}
    public String getSendCurrency() {return sendRGMTSendCurrency.get();}
    public String getTransferAmount() {return sendRGMTTransferAmount.get();}
    public String getContactReceives() {
        return sendRGMTContactReceives.get();
    }
    public String getAccount() {
        return sendRGMTAccount.get();
    }
    public String getExchangeRate() {
        return sendRGMTExchangeRate.get();
    }
    public String getAlert() {
        return sendRGMTAlert.get();
    }
    public String getReason() {
        return sendRGMTReason.get();
    }
    public String getStatus() {
        return sendRGMTStatus.get();
    }
    public String getSendDate() {
        return sendRGMTSendDate.get();
    }
    public String getSenderPhoneNumber() {
        return senderPhoneNumber.get();
    }
    public String getSenderSourceOfIncome() {
        return senderSourceOfIncome.get();
    }
    public String getSenderNationality() {
        return senderNationality.get();
    }
    public String getSenderOccupation() {
        return senderOccupation.get();
    }

    /**
     * Get the Key's for JSON
     */
    public String getTransferAmountKey() {
        return transferAmount;
    }

    public String getAccountKey() {
        return account;
    }

    public String getcontactReceivesKey() {
        return contactReceives;
    }

    public String getexchangeRateKey() {
        return exchangeRate;
    }

    public String getStatusKey() {
        return status;
    }

    public String getAlertKey() {
        return alert;
    }

    public String getConfirmationKey() {
        return confirmationNumber;
    }

    public String getReasonKey() {
        return reason;
    }

    public String getApplicationTypeKey() {
        return appType;
    }
}

package com.quantum.steps.transactions;

import java.time.LocalDate;

/**
 * Account Transfer Object Class
 */
public class AccountTransferTransaction {

    private static ThreadLocal<AccountTransferData> accountTransferData = new ThreadLocal<>();

    /**
     * Get the Account Transfer Data Object
     */
    public AccountTransferData getAccountTransferData() {
        if (accountTransferData.get() == null) {
            resetAccountTransferDataObj();
        }
        return accountTransferData.get();
    }

    /**
     * Set the Account Transfer Data Object
     */
    public void setAccountTransferData(AccountTransferData  accountTransferDataObj) {
        accountTransferData.set(accountTransferDataObj);
    }

    /**
     * Reset the Account Transfer Data Object
     */
    public void resetAccountTransferDataObj() {
        setAccountTransferData(new AccountTransferData());
    }

    public static class AccountTransferData {
        private String fromAccount = null;
        private String toAccount = null;
        private String fromAccountBalance = null;
        private String toAccountBalance = null;
        private String transferAmount = null;
        private LocalDate transferDate = null;
        private LocalDate transferEndDate = null;
        private String transferFrequency = null;
        private String transferEndingValue = null;
        private String transferEndingLabel = null;
        private String referenceNum = null;
        private boolean transactionCancelled = false;
        private String creditCardAccount = null;
        private String fromAccountIndex = null;
        private String toAccountIndex = null;
        private String transferCurrency = "CAD";

        public String getTransferFrequency() {
            return transferFrequency;
        }

        public void setTransferFrequency(String transferFrequency) {
            this.transferFrequency = transferFrequency;
        }

        public String getFromAccount() {
            return fromAccount;
        }

        public void setFromAccount(String fromAccount) {
            this.fromAccount = fromAccount;
        }

        public String getToAccount() {
            return toAccount;
        }

        public void setToAccount(String toAccount) {
            this.toAccount = toAccount;
        }

        public String getTransferAmount() {
            return transferAmount;
        }

        public void setTransferAmount(String transferAmount) {
            this.transferAmount = transferAmount;
        }

        public LocalDate getTransferDate() {
            return transferDate;
        }

        public void setTransferDate(LocalDate transferDate) {
            this.transferDate = transferDate;
        }

        public String getTransferEndingValue() {
            return transferEndingValue;
        }

        public void setTransferEndingValue(String transferEndingValue) {
            this.transferEndingValue = transferEndingValue;
        }

        public String getTransferEndingLabel() {
            return transferEndingLabel;
        }

        public void setTransferEndingLabel(String transferEndingLabel) {
            this.transferEndingLabel = transferEndingLabel;
        }

        public String getFromAccountBalance() {
            return fromAccountBalance;
        }

        public void setFromAccountBalance(String fromAccountBalance) {
            this.fromAccountBalance = fromAccountBalance;
        }

        public String getToAccountBalance() {
            return toAccountBalance;
        }

        public void setToAccountBalance(String toAccountBalance) {
            this.toAccountBalance = toAccountBalance;
        }

        public String getReferenceNum() {
            return referenceNum;
        }

        public void setReferenceNum(String referenceNum) {
            this.referenceNum = referenceNum;
        }

        public boolean isTransactionCancelled() {
            return transactionCancelled;
        }

        public void setTransactionCancelled(boolean transactionCancelled) {
            this.transactionCancelled = transactionCancelled;
        }

        public String getCreditCardAccount() {
            return creditCardAccount;
        }

        public void setCreditCardAccount(String creditCardAccount) {
            this.creditCardAccount = creditCardAccount;
        }

        public String getFromAccountIndex() {
            return fromAccountIndex;
        }

        public void setFromAccountIndex(String fromAccountIndex) {
            this.fromAccountIndex = fromAccountIndex;
        }

        public String getToAccountIndex() {
            return toAccountIndex;
        }

        public void setToAccountIndex(String toAccountIndex) {
            this.toAccountIndex = toAccountIndex;
        }

        public String getTransferCurrency() {
            return transferCurrency;
        }

        public void setTransferCurrency(String transferCurrency) {
            this.transferCurrency = transferCurrency;
        }

        public LocalDate getTransferEndDate() {
            return transferEndDate;
        }

        public void setTransferEndDate(LocalDate transferEndDate) {
            this.transferEndDate = transferEndDate;
        }
    }


}

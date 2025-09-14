package com.quantum.steps.transactions;

import java.math.BigDecimal;

/**
 * Lump Sum Payment Object Class
 */
public class LumpSumPaymentTransaction {

    protected ThreadLocal<LumpSumPaymentData> lumpSumPaymentData = new ThreadLocal<>();

    /**
     * Get the Lump Sum Payment Data Object
     */
    public LumpSumPaymentData getLumpSumPaymentData() {
        return lumpSumPaymentData.get();
    }

    /**
     * Set the Lump Sum Payment Data Object
     */
    public void setLumpSumPaymentData(LumpSumPaymentData lumpSumPaymentData) {
        this.lumpSumPaymentData.set(lumpSumPaymentData);
    }

    /**
     * Lump Sum Payment Data Transfer Object
     */
    public static class LumpSumPaymentData {
        private String mortgageAccount;
        private String accountToDebit;
        private BigDecimal paymentAmount;

        public String getAccountToDebit() {
            return accountToDebit;
        }

        public void setAccountToDebit(String accountToDebit) {
            this.accountToDebit = accountToDebit;
        }

        public BigDecimal getPaymentAmount() {
            return paymentAmount;
        }

        public void setPaymentAmount(BigDecimal paymentAmount) {
            this.paymentAmount = paymentAmount;
        }

        public String getMortgageAccount() {
            return mortgageAccount;
        }

        public void setMortgageAccount(String mortgageAccount) {
            this.mortgageAccount = mortgageAccount;
        }
    }

    // Data end
}

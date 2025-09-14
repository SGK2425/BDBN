package com.quantum.steps.transactions;

import java.time.LocalDate;

/**
 * Skip Mortgage Payment Object Class
 */
public class SkipMortgagePaymentTransaction {

    protected ThreadLocal<SkipMortgagePaymentData> skipMortgagePaymentData = new ThreadLocal<>();

    /**
     * Get the Skip Mortgage Payment Data Object
     */
    public SkipMortgagePaymentData getSkipMortgagePaymentData() {
        return skipMortgagePaymentData.get();
    }

    /**
     * Set the Skip Mortgage Payment Data Object
     */
    public void setSkipMortgagePaymentData(SkipMortgagePaymentData skipMortgagePaymentData) {
        this.skipMortgagePaymentData.set(skipMortgagePaymentData);
    }

    /**
     * Skip Mortgage Payment Data Transfer Object
     */
    public static class SkipMortgagePaymentData {
        private String mortgageAccount;
        private String numberOfPaymentsToSkip;
        private LocalDate dateOfNextPayment;
        private boolean haveCoBorrower;
        private boolean haveGuarantor;
        private String additionalDetails;

        public String getNumberOfPaymentsToSkip() {
            return numberOfPaymentsToSkip;
        }

        public void setNumberOfPaymentsToSkip(String numberOfPaymentsToSkip) {
            this.numberOfPaymentsToSkip = numberOfPaymentsToSkip;
        }

        public String getMortgageAccount() {
            return mortgageAccount;
        }

        public void setMortgageAccount(String mortgageAccount) {
            this.mortgageAccount = mortgageAccount;
        }

        public LocalDate getDateOfNextPayment() {
            return dateOfNextPayment;
        }

        public void setDateOfNextPayment(LocalDate dateOfNextPayment) {
            this.dateOfNextPayment = dateOfNextPayment;
        }

        public boolean getHaveCoBorrower() {
            return haveCoBorrower;
        }

        public void setHaveCoBorrower(boolean haveCoBorrower) {
            this.haveCoBorrower = haveCoBorrower;
        }

        public boolean getHaveGuarantor() {
            return haveGuarantor;
        }

        public void setHaveGuarantor(boolean haveGuarantor) {
            this.haveGuarantor = haveGuarantor;
        }

        public String getAdditionalDetails() {
            return additionalDetails;
        }

        public void setAdditionalDetails(String additionalDetails) {
            this.additionalDetails = additionalDetails;
        }
    }

    // Data end
}

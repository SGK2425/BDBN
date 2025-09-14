package com.quantum.steps.transactions;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Investigate Payment Object Class
 */
public class InvestigatePaymentTransaction {

    protected ThreadLocal<InvestigatePaymentData> investigatePaymentData = new ThreadLocal<>();

    /**
     * Get the Investigate Payment Data Object
     */
    public InvestigatePaymentData getInvestigatePaymentData() {
        return investigatePaymentData.get();
    }

    /**
     * Set the Investigate Payment Data Object
     */
    public void setInvestigatePaymentData(InvestigatePaymentData investigatePaymentData) {
        this.investigatePaymentData.set(investigatePaymentData);
    }

    // Data start

    /**
     * Investigate Payment Data
     */
    public static class InvestigatePaymentData {
        private int payeeIndex;
        private String payee;
        private BigDecimal paymentAmount;
        private int paidFromIndex;
        private String paidFrom;
        private LocalDate paymentDate;
        private String referenceNumber = "";
        private int purposeOfInvestigationIndex;
        private String purposeOfInvestigation;
        private String additionalInformation = "";
        private int additionalInformationCharLength;

        public int getPayeeIndex() {
            return payeeIndex;
        }

        public void setPayeeIndex(int payeeIndex) {
            this.payeeIndex = payeeIndex;
        }

        public BigDecimal getPaymentAmount() {
            return paymentAmount;
        }

        public void setPaymentAmount(BigDecimal paymentAmount) {
            this.paymentAmount = paymentAmount;
        }

        public int getPaidFromIndex() {
            return paidFromIndex;
        }

        public void setPaidFromIndex(int paidFromIndex) {
            this.paidFromIndex = paidFromIndex;
        }

        public LocalDate getPaymentDate() {
            return paymentDate;
        }

        public void setPaymentDate(LocalDate paymentDate) {
            this.paymentDate = paymentDate;
        }

        public String getReferenceNumber() {
            return referenceNumber;
        }

        public void setReferenceNumber(String referenceNumber) {
            this.referenceNumber = referenceNumber;
        }

        public int getPurposeOfInvestigationIndex() {
            return purposeOfInvestigationIndex;
        }

        public void setPurposeOfInvestigationIndex(int purposeOfInvestigationIndex) {
            this.purposeOfInvestigationIndex = purposeOfInvestigationIndex;
        }

        public String getAdditionalInformation() {
            return additionalInformation;
        }

        public void setAdditionalInformation(String additionalInformation) {
            this.additionalInformation = additionalInformation;
        }

        public int getAdditionalInformationCharLength() {
            return additionalInformationCharLength;
        }

        public void setAdditionalInformationCharLength(int additionalInformationCharLength) {
            this.additionalInformationCharLength = additionalInformationCharLength;
        }

        public String getPayee() {
            return payee;
        }

        public void setPayee(String payee) {
            this.payee = payee;
        }

        public String getPaidFrom() {
            return paidFrom;
        }

        public void setPaidFrom(String paidFrom) {
            this.paidFrom = paidFrom;
        }

        public String getPurposeOfInvestigation() {
            return purposeOfInvestigation;
        }

        public void setPurposeOfInvestigation(String purposeOfInvestigation) {
            this.purposeOfInvestigation = purposeOfInvestigation;
        }
    }

    // Data end
}
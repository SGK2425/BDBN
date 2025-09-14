package com.quantum.steps.transactions;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Dispute Charge Object Class
 */
public class DisputeChargeTransaction {
    private ThreadLocal<DisputeChargeTransactionData> transactionDetails = new ThreadLocal<>();
    private ThreadLocal<DisputeChargeData> disputeChargeData = new ThreadLocal<>();
    private ThreadLocal<Boolean> isTransactionPreSelected = new ThreadLocal<>();

    /**
     * Get the Transaction Details Data Object
     */
    public DisputeChargeTransactionData getTransactionDetails() {
        return transactionDetails.get();
    }

    /**
     * Set the Transaction Details Data Object
     */
    public void setTransactionDetails(DisputeChargeTransactionData transactionDetails) {
        this.transactionDetails.set(transactionDetails);
    }

    /**
     * Get the Dispute Charge Data Object
     */
    public DisputeChargeData getDisputeChargeData() {
        return disputeChargeData.get();
    }

    /**
     * Set the Dispute Charge Data Object
     */
    public void setDisputeChargeData(DisputeChargeData disputeChargeData) {
        this.disputeChargeData.set(disputeChargeData);
    }

    public Boolean getIsTransactionPreSelected() {
        return isTransactionPreSelected.get();
    }

    public void setIsTransactionPreSelected(Boolean isTransactionPreSelected) {
        this.isTransactionPreSelected.set(isTransactionPreSelected);
    }

    /**
     * Reason For Dispute Enum
     */
    public enum ReasonForDispute {
        None("None"),
        CancelledCharge("CancelledCharge"),
        ServiceNeverReceived("ServiceNeverReceived"),
        DoubleCharged("DoubleCharged"),
        ChargedWrongAmount("ChargedWrongAmount"),
        NeverReceivedRefund("NeverReceivedRefund"),
        DidNotAuthorizeTransaction("DidNotAuthorizeTransaction"),
        OtherReason("OtherReason");

        private final String name;

        ReasonForDispute(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return name;
        }
    }

    /**
     * Payment Method Enum
     */
    public enum PaymentMethod {
        None("None"),
        BMOCreditCard("BMOCreditCard"),
        AnotherCreditCard("CreditCard"),
        DebitCard("DebitCard"),
        Cash("Cash");

        private final String name;

        PaymentMethod(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return name;
        }
    }

    /**
     * Cancellation Method Enum
     */
    public enum CancellationMethod {
        None("None"),
        Email("Email"),
        Online("Online"),
        Phone("Phone"),
        Other("Other");

        private final String name;

        CancellationMethod(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return name;
        }
    }

    /**
     * Transaction Details Data
     */
    public static class DisputeChargeTransactionData {
        private String merchantName;
        private String creditCardCharged;
        private BigDecimal amount;
        private LocalDate date;
        private LocalDate postedDate;

        public String getMerchantName() {
            return merchantName;
        }

        public void setMerchantName(String merchantName) {
            this.merchantName = merchantName;
        }

        public String getCreditCardCharged() {
            return creditCardCharged;
        }

        public void setCreditCardCharged(String creditCardCharged) {
            this.creditCardCharged = creditCardCharged;
        }

        public BigDecimal getAmount() {
            return amount;
        }

        public void setAmount(BigDecimal amount) {
            this.amount = amount;
        }

        public LocalDate getDate() {
            return date;
        }

        public void setDate(LocalDate date) {
            this.date = date;
        }

        public LocalDate getPostedDate() {
            return postedDate;
        }

        public void setPostedDate(LocalDate postedDate) {
            this.postedDate = postedDate;
        }
    }

    /**
     * Dispute a Charge Data Transfer Object Class
     */
    public static class DisputeChargeData {
        private int creditCardUsedIndex;
        private String creditCardUsed;
        private boolean otherCreditCardUsed;

        private LocalDate transactionDate;
        private LocalDate postedDate;
        private BigDecimal transactionAmount;
        private String merchantName;
        private boolean contactedToMerchant;

        private ReasonForDispute reasonForDispute;
        private String reasonForDisputeDetails;

        private boolean showFurtherOptions;

        private CancelledCharge cancelledCharge;
        private ServiceNeverReceived serviceNeverReceived;
        private DoubleCharged doubleCharged;
        private ChargedWrongAmount chargedWrongAmount;
        private NeverReceivedRefund neverReceivedRefund;
        private DidNotAuthorizeTransaction didNotAuthorizeTransaction;
        private OtherReason otherReason;

        public DisputeChargeData(String reasonForDispute) {
            switch (reasonForDispute) {
                case "Cancelled Charge":
                    setReasonForDispute(ReasonForDispute.CancelledCharge);
                    break;
                case "Service Never Received":
                    setReasonForDispute(ReasonForDispute.ServiceNeverReceived);
                    break;
                case "Double Charged":
                    setReasonForDispute(ReasonForDispute.DoubleCharged);
                    break;
                case "Charged Wrong Amount":
                    setReasonForDispute(ReasonForDispute.ChargedWrongAmount);
                    break;
                case "Never Received Refund":
                    setReasonForDispute(ReasonForDispute.NeverReceivedRefund);
                    break;
                case "Did Not Authorize Transaction":
                    setReasonForDispute(ReasonForDispute.DidNotAuthorizeTransaction);
                    break;
                case "Other Reason":
                    setReasonForDispute(ReasonForDispute.OtherReason);
                    break;
                default:
                    setReasonForDispute(ReasonForDispute.None);
            }

            switch (getReasonForDispute()) {
                case None:
                    setShowFurtherOptions(false);
                    break;
                default:
                    setShowFurtherOptions(true);
                    break;
            }

            switch (getReasonForDispute()) {
                case CancelledCharge:
                    setCancelledCharge(new CancelledCharge());
                    break;
                case ServiceNeverReceived:
                    setServiceNeverReceived(new ServiceNeverReceived());
                    break;
                case DoubleCharged:
                    setDoubleCharged(new DoubleCharged(PaymentMethod.None));
                    break;
                case ChargedWrongAmount:
                    setChargedWrongAmount(new ChargedWrongAmount());
                    break;
                case NeverReceivedRefund:
                    setNeverReceivedRefund(new NeverReceivedRefund());
                    break;
                case DidNotAuthorizeTransaction:
                    setDidNotAuthorizeTransaction(new DidNotAuthorizeTransaction());
                    break;
                case OtherReason:
                    setOtherReason(new OtherReason());
                    break;
            }
        }

        public ReasonForDispute getReasonForDispute() {
            return reasonForDispute;
        }

        public void setReasonForDispute(ReasonForDispute reasonForDispute) {
            this.reasonForDispute = reasonForDispute;
        }

        public boolean isShowFurtherOptions() {
            return showFurtherOptions;
        }

        public void setShowFurtherOptions(boolean showFurtherOptions) {
            this.showFurtherOptions = showFurtherOptions;
        }

        public int getCreditCardUsedIndex() {
            return creditCardUsedIndex;
        }

        public void setCreditCardUsedIndex(int creditCardUsedIndex) {
            this.creditCardUsedIndex = creditCardUsedIndex;
        }

        public String getCreditCardUsed() {
            return creditCardUsed;
        }

        public void setCreditCardUsed(String creditCardUsed) {
            this.creditCardUsed = creditCardUsed;
        }

        public boolean isOtherCreditCardUsed() {
            return otherCreditCardUsed;
        }

        public void setOtherCreditCardUsed(boolean isOtherCreditCardUsed) {
            this.otherCreditCardUsed = isOtherCreditCardUsed;
        }

        public LocalDate getTransactionDate() {
            return transactionDate;
        }

        public void setTransactionDate(LocalDate transactionDate) {
            this.transactionDate = transactionDate;
        }

        public LocalDate getPostedDate() {
            return postedDate;
        }

        public void setPostedDate(LocalDate postedDate) {
            this.postedDate = postedDate;
        }

        public BigDecimal getTransactionAmount() {
            return transactionAmount;
        }

        public void setTransactionAmount(BigDecimal transactionAmount) {
            this.transactionAmount = transactionAmount;
        }

        public String getMerchantName() {
            return merchantName;
        }

        public void setMerchantName(String merchantName) {
            this.merchantName = merchantName;
        }

        public boolean isContactedToMerchant() {
            return contactedToMerchant;
        }

        public void setContactedToMerchant(boolean contactedToMerchant) {
            this.contactedToMerchant = contactedToMerchant;
        }

        public String getReasonForDisputeDetails() {
            return reasonForDisputeDetails;
        }

        public void setReasonForDisputeDetails(String reasonForDisputeDetails) {
            this.reasonForDisputeDetails = reasonForDisputeDetails;
        }

        public CancelledCharge getCancelledCharge() {
            return cancelledCharge;
        }

        public void setCancelledCharge(CancelledCharge cancelledCharge) {
            this.cancelledCharge = cancelledCharge;
        }

        public ServiceNeverReceived getServiceNeverReceived() {
            return serviceNeverReceived;
        }

        public void setServiceNeverReceived(ServiceNeverReceived serviceNeverReceived) {
            this.serviceNeverReceived = serviceNeverReceived;
        }

        public DoubleCharged getDoubleCharged() {
            return doubleCharged;
        }

        public void setDoubleCharged(DoubleCharged doubleCharged) {
            this.doubleCharged = doubleCharged;
        }

        public ChargedWrongAmount getChargedWrongAmount() {
            return chargedWrongAmount;
        }

        public void setChargedWrongAmount(ChargedWrongAmount chargedWrongAmount) {
            this.chargedWrongAmount = chargedWrongAmount;
        }

        public NeverReceivedRefund getNeverReceivedRefund() {
            return neverReceivedRefund;
        }

        public void setNeverReceivedRefund(NeverReceivedRefund neverReceivedRefund) {
            this.neverReceivedRefund = neverReceivedRefund;
        }

        public DidNotAuthorizeTransaction getDidNotAuthorizeTransaction() {
            return didNotAuthorizeTransaction;
        }

        public void setDidNotAuthorizeTransaction(DidNotAuthorizeTransaction didNotAuthorizeTransaction) {
            this.didNotAuthorizeTransaction = didNotAuthorizeTransaction;
        }

        public OtherReason getOtherReason() {
            return otherReason;
        }

        public void setOtherReason(OtherReason otherReason) {
            this.otherReason = otherReason;
        }
    }

    /**
     * Cancelled Charge
     */
    public static class CancelledCharge {
        private LocalDate cancellationDate;
        private int cancellationMethodIndex;
        private CancellationMethod cancellationMethod;
        private boolean otherCancellationMethodUsed;
        private String otherCancellationMethod;
        private boolean proofOfCancellation;
        private String additionalInformation;

        public LocalDate getCancellationDate() {
            return cancellationDate;
        }

        public void setCancellationDate(LocalDate cancellationDate) {
            this.cancellationDate = cancellationDate;
        }

        public int getCancellationMethodIndex() {
            return cancellationMethodIndex;
        }

        public void setCancellationMethodIndex(int cancellationMethodIndex) {
            this.cancellationMethodIndex = cancellationMethodIndex;
        }

        public CancellationMethod getCancellationMethod() {
            return cancellationMethod;
        }

        public void setCancellationMethod(CancellationMethod cancellationMethod) {
            this.cancellationMethod = cancellationMethod;
        }

        public boolean isProofOfCancellation() {
            return proofOfCancellation;
        }

        public void setProofOfCancellation(boolean proofOfCancellation) {
            this.proofOfCancellation = proofOfCancellation;
        }

        public String getAdditionalInformation() {
            return additionalInformation;
        }

        public void setAdditionalInformation(String additionalInformation) {
            this.additionalInformation = additionalInformation;
        }

        public boolean isOtherCancellationMethodUsed() {
            return otherCancellationMethodUsed;
        }

        public void setOtherCancellationMethodUsed(boolean otherCancellationMethodUsed) {
            this.otherCancellationMethodUsed = otherCancellationMethodUsed;
        }

        public String getOtherCancellationMethod() {
            return otherCancellationMethod;
        }

        public void setOtherCancellationMethod(String otherCancellationMethod) {
            this.otherCancellationMethod = otherCancellationMethod;
        }
    }

    /**
     * Service Never Received
     */
    public static class ServiceNeverReceived {
        private String additionalInformation;
        private LocalDate expectedDeliveryDate;
        private String triedToResolve;

        public String getAdditionalInformation() {
            return additionalInformation;
        }

        public void setAdditionalInformation(String additionalInformation) {
            this.additionalInformation = additionalInformation;
        }

        public LocalDate getExpectedDeliveryDate() {
            return expectedDeliveryDate;
        }

        public void setExpectedDeliveryDate(LocalDate expectedDeliveryDate) {
            this.expectedDeliveryDate = expectedDeliveryDate;
        }

        public String getTriedToResolve() {
            return triedToResolve;
        }

        public void setTriedToResolve(String triedToResolve) {
            this.triedToResolve = triedToResolve;
        }
    }

    /**
     * Double Charged
     */
    public static class DoubleCharged {
        private int paymentMethodIndex;
        private PaymentMethod paymentMethod;

        private boolean haveProof;
        private String additionalInformation;
        private boolean canProceedWithoutProof;
        private boolean showFurtherOptions;

        public DoubleCharged(PaymentMethod paymentMethod) {
            setPaymentMethod(paymentMethod);
            switch (paymentMethod) {
                case BMOCreditCard:
                    setCanProceedWithoutProof(true);
                    break;
                default:
                    setCanProceedWithoutProof(false);
                    break;
            }

            switch (paymentMethod) {
                case None:
                    setShowFurtherOptions(false);
                    break;
                default:
                    setShowFurtherOptions(true);
                    break;
            }
        }

        public int getPaymentMethodIndex() {
            return paymentMethodIndex;
        }

        public void setPaymentMethodIndex(int paymentMethodIndex) {
            this.paymentMethodIndex = paymentMethodIndex;
        }

        public PaymentMethod getPaymentMethod() {
            return paymentMethod;
        }

        public void setPaymentMethod(PaymentMethod paymentMethod) {
            this.paymentMethod = paymentMethod;
        }

        public String getAdditionalInformation() {
            return additionalInformation;
        }

        public void setAdditionalInformation(String additionalInformation) {
            this.additionalInformation = additionalInformation;
        }

        public boolean getCanProceedWithoutProof() {
            return canProceedWithoutProof;
        }

        private void setCanProceedWithoutProof(boolean canProceedWithoutProof) {
            this.canProceedWithoutProof = canProceedWithoutProof;
        }

        public boolean getHaveProof() {
            return haveProof;
        }

        public void setHaveProof(boolean haveProof) {
            this.haveProof = haveProof;
        }

        public boolean getShowFurtherOptions() {
            return showFurtherOptions;
        }

        private void setShowFurtherOptions(boolean showFurtherOptions) {
            this.showFurtherOptions = showFurtherOptions;
        }
    }

    /**
     * Charged Wrong Amount
     */
    public static class ChargedWrongAmount {
        private boolean haveReceipt;
        private String additionalInformation;
        private BigDecimal transactionAmount;
        private boolean showFurtherOptions;

        public boolean getHaveReceipt() {
            return haveReceipt;
        }

        public void setHaveReceipt(boolean haveReceipt) {
            this.haveReceipt = haveReceipt;
        }

        public String getAdditionalInformation() {
            return additionalInformation;
        }

        public void setAdditionalInformation(String additionalInformation) {
            this.additionalInformation = additionalInformation;
        }

        public BigDecimal getTransactionAmount() {
            return transactionAmount;
        }

        public void setTransactionAmount(BigDecimal transactionAmount) {
            this.transactionAmount = transactionAmount;
        }

        public boolean canProceedWithoutReceipt() {
            return false;
        }

        public boolean isShowFurtherOptions() {
            return showFurtherOptions;
        }

        public void setShowFurtherOptions(boolean showFurtherOptions) {
            this.showFurtherOptions = showFurtherOptions;
        }
    }

    /**
     * Never Received Refund
     */
    public static class NeverReceivedRefund {
        private boolean haveProof;
        private String additionalInformation;
        private boolean showFurtherOptions;

        public boolean getHaveProof() {
            return haveProof;
        }

        public void setHaveProof(boolean haveProof) {
            this.haveProof = haveProof;
        }

        public String getAdditionalInformation() {
            return additionalInformation;
        }

        public void setAdditionalInformation(String additionalInformation) {
            this.additionalInformation = additionalInformation;
        }

        public boolean canProceedWithoutReceipt() {
            return false;
        }

        public boolean isShowFurtherOptions() {
            return showFurtherOptions;
        }

        public void setShowFurtherOptions(boolean showFurtherOptions) {
            this.showFurtherOptions = showFurtherOptions;
        }
    }

    /**
     * Did Not Authorize Transaction
     */
    public static class DidNotAuthorizeTransaction {
        private String additionalInformation;
        private boolean alreadyCancelledCreditCard;

        public String getAdditionalInformation() {
            return additionalInformation;
        }

        public void setAdditionalInformation(String additionalInformation) {
            this.additionalInformation = additionalInformation;
        }

        public boolean isAlreadyCancelledCreditCard() {
            return alreadyCancelledCreditCard;
        }

        public void setAlreadyCancelledCreditCard(boolean alreadyCancelledCreditCard) {
            this.alreadyCancelledCreditCard = alreadyCancelledCreditCard;
        }
    }

    /**
     * Other Reason
     */
    public static class OtherReason {
        private String actionsTaken;
        private LocalDate resolutionDate;
        private String additionalInformation;

        public String getActionsTaken() {
            return actionsTaken;
        }

        public void setActionsTaken(String actionsTaken) {
            this.actionsTaken = actionsTaken;
        }

        public LocalDate getResolutionDate() {
            return resolutionDate;
        }

        public void setResolutionDate(LocalDate resolutionDate) {
            this.resolutionDate = resolutionDate;
        }

        public String getAdditionalInformation() {
            return additionalInformation;
        }

        public void setAdditionalInformation(String additionalInformation) {
            this.additionalInformation = additionalInformation;
        }
    }
}

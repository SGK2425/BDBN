package com.quantum.steps.transactions;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.ui.bankAccount.accountServices.stopPayment.StopPaymentWeb;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Stop Payment Object Class
 */
public class StopPaymentTransaction {

    protected ThreadLocal<StopPaymentData> stopPaymentData = new ThreadLocal<>();

    /**
     * Get the Stop Payment Data Object
     */
    public StopPaymentData getStopPaymentData() {
        return stopPaymentData.get();
    }

    /**
     * Set the Stop Payment Data Object
     */
    public void setStopPaymentData(StopPaymentData stopPaymentData) {
        this.stopPaymentData.set(stopPaymentData);
    }

    // Data start

    /**
     * Stop payment type enum which has single cheque, series of cheques or pre-authorized debit
     */
    public enum StopPaymentType {
        SingleCheque("SingleCheque"),
        SeriesOfCheques("SeriesOfCheques"),
        PreAuthorizedDebit("PreAuthorizedDebit");

        private final String name;

        private StopPaymentType(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return name;
        }
    }

    /**
     * Stop Payment Data
     */
    public static class StopPaymentData {
        private StopPaymentType paymentType;
        private SingleCheque singleCheque;
        private SeriesOfCheques seriesOfCheques;
        private PreAuthorizedDebit preAuthorizedDebit;

        public StopPaymentData(String type) {
            switch (type) {
                case "Series Of Cheques":
                    setPaymentType(StopPaymentType.SeriesOfCheques);
                    break;
                case "Pre-Authorized Debit":
                    setPaymentType(StopPaymentType.PreAuthorizedDebit);
                    break;
                default:
                    setPaymentType(StopPaymentType.SingleCheque);
            }

            switch (getPaymentType()) {
                case PreAuthorizedDebit:
                    setPreAuthorizedDebit(new PreAuthorizedDebit());
                    break;
                case SeriesOfCheques:
                    setSeriesOfCheques(new SeriesOfCheques());
                    break;
                default:
                    setSingleCheque(new SingleCheque());
                    break;
            }
        }

        public StopPaymentType getPaymentType() {
            return paymentType;
        }

        public void setPaymentType(StopPaymentType paymentType) {
            this.paymentType = paymentType;
        }

        public SingleCheque getSingleCheque() {
            return singleCheque;
        }

        public void setSingleCheque(SingleCheque singleCheque) {
            this.singleCheque = singleCheque;
        }

        public SeriesOfCheques getSeriesOfCheques() {
            return seriesOfCheques;
        }

        public void setSeriesOfCheques(SeriesOfCheques seriesOfCheques) {
            this.seriesOfCheques = seriesOfCheques;
        }

        public PreAuthorizedDebit getPreAuthorizedDebit() {
            return preAuthorizedDebit;
        }

        public void setPreAuthorizedDebit(PreAuthorizedDebit preAuthorizedDebit) {
            this.preAuthorizedDebit = preAuthorizedDebit;
        }
    }

    /**
     * Single Cheque Data Transfer Object Class
     */
    public static class SingleCheque {
        private String number = "";
        private LocalDate date = null;
        private String payeeName = "";
        private BigDecimal amount;

        public String getNumber() {
            return number;
        }

        public void setNumber(String number) {
            this.number = number;
        }

        public LocalDate getDate() {
            return date;
        }

        public void setDate(LocalDate date) {
            this.date = date;
        }

        public String getPayeeName() {
            return payeeName;
        }

        public void setPayeeName(String payeeName) {
            this.payeeName = payeeName;
        }

        public BigDecimal getAmount() {
            return amount;
        }

        public void setAmount(BigDecimal amount) {
            this.amount = amount;
        }
    }

    /**
     * Series Of Cheques Data Transfer Object Class
     */
    public static class SeriesOfCheques {
        private String firstChequeNumber = "";
        private String lastChequeNumber = "";
        private String payeeName = "";
        private BigDecimal amount;

        public String getFirstChequeNumber() {
            return firstChequeNumber;
        }

        public void setFirstChequeNumber(String firstChequeNumber) {
            this.firstChequeNumber = firstChequeNumber;
        }

        public String getLastChequeNumber() {
            return lastChequeNumber;
        }

        public void setLastChequeNumber(String lastChequeNumber) {
            this.lastChequeNumber = lastChequeNumber;
        }

        public String getPayeeName() {
            return payeeName;
        }

        public void setPayeeName(String payeeName) {
            this.payeeName = payeeName;
        }

        public BigDecimal getAmount() {
            return amount;
        }

        public void setAmount(BigDecimal amount) {
            this.amount = amount;
        }
    }

    /**
     * Pre Authorized Debit Data Transfer Object Class
     */
    public static class PreAuthorizedDebit {
        private LocalDate paymentDate = null;
        private String payeeName = "";
        private BigDecimal amount = new BigDecimal(0.01);
        private String frequency = LocaleWeb.StopPayment.PreAuthorizedDebit.paymentFrequencyWeekly;
        private String numberOfPayments = "";

        public LocalDate getPaymentDate() {
            return paymentDate;
        }

        public void setPaymentDate(LocalDate paymentDate) {
            this.paymentDate = paymentDate;
        }

        public String getPayeeName() {
            return payeeName;
        }

        public void setPayeeName(String payeeName) {
            this.payeeName = payeeName;
        }

        public BigDecimal getAmount() {
            return amount;
        }

        public void setAmount(BigDecimal amount) {
            this.amount = amount;
        }

        public String getFrequency() {
            return frequency;
        }

        public void setFrequency(int frequency) {
            switch (frequency) {
                case 2:
                    this.frequency = LocaleWeb.StopPayment.PreAuthorizedDebit.paymentFrequencyBiWeekly;
                    break;
                case 3:
                    this.frequency = LocaleWeb.StopPayment.PreAuthorizedDebit.paymentFrequencyMonthly;
                    break;
                case 4:
                    this.frequency = LocaleWeb.StopPayment.PreAuthorizedDebit.paymentFrequencySemiMonthly;
                    break;
                default:
                    this.frequency = LocaleWeb.StopPayment.PreAuthorizedDebit.paymentFrequencyWeekly;
                    break;
            }
        }

        public String getNumberOfPayments() {
            return numberOfPayments;
        }

        public void setNumberOfPayments(String numberOfPayments) {
            this.numberOfPayments = numberOfPayments;
        }
    }

    // Data end
}
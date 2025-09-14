package com.quantum.steps.transactions;

import com.quantum.steps.ui.mortgageAccount.payments.increaseMortgagePayments.IncreaseMortgagePaymentsWeb;

import java.math.BigDecimal;

/**
 * Increase Mortgage Payments Object Class
 */
public class IncreaseMortgagePaymentsTransaction {

    protected ThreadLocal<IncreaseMortgagePaymentsData> increaseMortgagePaymentsData = new ThreadLocal<>();

    /**
     * Get the Increase Mortgage Payments Data Object
     */
    public IncreaseMortgagePaymentsData getIncreaseMortgagePaymentsData() {
        return increaseMortgagePaymentsData.get();
    }

    /**
     * Set the Increase Mortgage Payments Data Object
     */
    public void setIncreaseMortgagePaymentsData(IncreaseMortgagePaymentsData increaseMortgagePaymentsData) {
        this.increaseMortgagePaymentsData.set(increaseMortgagePaymentsData);
    }

    // Data start

    /**
     * Increase Mortgage Payments Option Enum
     */
    public enum IncreaseMortgagePaymentsOption {
        NewAmount("NewAmount"),
        PercentageIncrease("PercentageIncrease");

        private final String name;

        private IncreaseMortgagePaymentsOption(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return name;
        }
    }

    /**
     * Increase Mortgage Payments Data Transfer Object Class
     */
    public static class IncreaseMortgagePaymentsData {
        private String mortgageAccount;
        private IncreaseMortgagePaymentsOption paymentsIncreaseOption;
        private BigDecimal newAmount;
        private int percentageIncrease;
        private boolean haveCoBorrower;
        private boolean haveGuarantor;

        public IncreaseMortgagePaymentsData(String optionSelected) {
            switch (optionSelected) {
                case "PercentageIncrease":
                    setPaymentsIncreaseOption(IncreaseMortgagePaymentsOption.PercentageIncrease);
                    break;
                case "NewAmount":
                default:
                    setPaymentsIncreaseOption(IncreaseMortgagePaymentsOption.NewAmount);
                    break;
            }
        }

        public String getMortgageAccount() {
            return mortgageAccount;
        }

        public void setMortgageAccount(String mortgageAccount) {
            this.mortgageAccount = mortgageAccount;
        }

        public IncreaseMortgagePaymentsOption getPaymentsIncreaseOption() {
            return paymentsIncreaseOption;
        }

        public void setPaymentsIncreaseOption(IncreaseMortgagePaymentsOption paymentsIncreaseOption) {
            this.paymentsIncreaseOption = paymentsIncreaseOption;
        }

        public BigDecimal getNewAmount() {
            return newAmount;
        }

        public void setNewAmount(BigDecimal newAmount) {
            this.newAmount = newAmount;
        }

        public int getPercentageIncrease() {
            return percentageIncrease;
        }

        public void setPercentageIncrease(int percentageIncrease) {
            this.percentageIncrease = percentageIncrease;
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
    }

    // Data end
}

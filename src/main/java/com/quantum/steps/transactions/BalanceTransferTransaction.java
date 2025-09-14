package com.quantum.steps.transactions;

import com.quantum.steps.ui.accountDetailOptions.balanceTransfer.BalanceTransferWeb;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Balance Transfer Data Object Class
 */
public class BalanceTransferTransaction {

    protected ThreadLocal<BalanceTransferData> balanceTransferData = new ThreadLocal<>();

    /**
     * Get the Balance Transfer Data Object
     */
    public BalanceTransferData getBalanceTransferData() {
        return balanceTransferData.get();
    }

    /**
     * Set the Balance Transfer Data Object
     */
    public void setBalanceTransferData(BalanceTransferData balanceTransferData) {
        this.balanceTransferData.set(balanceTransferData);
    }

    // Data start
    public static class BalanceTransfer {
        private String fiName;
        private String accountNumber;
        private BigDecimal amount;

        public String getFiName() {
            return fiName;
        }

        public void setFiName(String fiName) {
            this.fiName = fiName;
        }

        public String getAccountNumber() {
            return accountNumber;
        }

        public void setAccountNumber(String accountNumber) {
            this.accountNumber = accountNumber;
        }

        public BigDecimal getAmount() {
            return amount;
        }

        public void setAmount(BigDecimal amount) {
            this.amount = amount;
        }
    }

    /**
     * Invest In Balance Transfer Data
     */
    public static class BalanceTransferData {
        private int availableAmountToTransfer;
        private BigDecimal totalAmountTransferRequested;
        private Integer balanceTransferCardCount;
        private List<BalanceTransfer> listOfBalanceTransfer = new ArrayList<>();

        public BigDecimal getTotalAmountTransferRequested() {
            return totalAmountTransferRequested;
        }

        public void setTotalAmountTransferRequested(BigDecimal totalAmountTransferRequested) {
            this.totalAmountTransferRequested = totalAmountTransferRequested;
        }

        public Integer getBalanceTransferCardCount() {
            return balanceTransferCardCount;
        }

        public void setBalanceTransferCardCount(Integer balanceTransferCardCount) {
            this.balanceTransferCardCount = balanceTransferCardCount;
        }

        public List<BalanceTransfer> getListOfBalanceTransfer() {
            return listOfBalanceTransfer;
        }

        public void setListOfBalanceTransfer(List<BalanceTransfer> listOfBalanceTransfer) {
            this.listOfBalanceTransfer = listOfBalanceTransfer;
        }

        public int getAvailableAmountToTransfer() {
            return availableAmountToTransfer;
        }

        public void setAvailableAmountToTransfer(int availableAmountToTransfer) {
            this.availableAmountToTransfer = availableAmountToTransfer;
        }
    }

    // Data end
}
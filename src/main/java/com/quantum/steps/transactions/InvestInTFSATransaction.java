package com.quantum.steps.transactions;

import com.quantum.locale.LocaleWeb;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Purchase An RRSP Object Class
 */
public class InvestInTFSATransaction {

    protected ThreadLocal<InvestInTFSAData> investInTFSAData = new ThreadLocal<>();
    private ThreadLocal<Boolean> onlyOneUsingAccount = new ThreadLocal<>();

    /**
     * Get the Purchase An RRSP Data Object
     */
    public InvestInTFSAData getInvestInTFSAData() {
        return investInTFSAData.get();
    }

    /**
     * Set the Purchase An RRSP Data Object
     */
    public void setInvestInTFSAData(InvestInTFSAData investInTFSAData) {
        this.investInTFSAData.set(investInTFSAData);
    }

    public Boolean getOnlyOneUsingAccount() {
        return onlyOneUsingAccount.get();
    }

    public void setOnlyOneUsingAccount(Boolean onlyOneUsingAccount) {
        this.onlyOneUsingAccount.set(onlyOneUsingAccount);
    }

    // Data start

    /**
     * Invest In TFSA Data
     */
    public static class InvestInTFSAData {
        private boolean hasAnExistingTFSA;
        private String sin;
        private LocalDate dateOfBirth;
        private String employmentStatus;
        private String jobCategory;
        private String jobTitle;
        private boolean jobTitleRequired;
        private String jobRole;
        private boolean jobRoleRequired;
        private boolean openNewAccount;
        private String contributeToTFSA;
        private String accountToDebit;
        private BigDecimal amountToInvest;

        public InvestInTFSAData(boolean hasAnExistingTFSA) {
            this.hasAnExistingTFSA = hasAnExistingTFSA;
        }

        public boolean getHasAnExistingTFSA() {
            return hasAnExistingTFSA;
        }

        public String getSin() {
            return sin;
        }

        public void setSin(String sin) {
            this.sin = sin;
        }

        public LocalDate getDateOfBirth() {
            return dateOfBirth;
        }

        public void setDateOfBirth(LocalDate dateOfBirth) {
            this.dateOfBirth = dateOfBirth;
        }

        public String getEmploymentStatus() {
            return employmentStatus;
        }

        public void setEmploymentStatus(String employmentStatus) {
            this.employmentStatus = employmentStatus;
        }

        public String getJobCategory() {
            return jobCategory;
        }

        public void setJobCategory(String jobCategory) {
            this.jobCategory = jobCategory;
        }

        public String getJobTitle() {
            return jobTitle;
        }

        public void setJobTitle(String jobTitle) {
            this.jobTitle = jobTitle;
        }

        public String getJobRole() {
            return jobRole;
        }

        public void setJobRole(String jobRole) {
            this.jobRole = jobRole;
        }

        public boolean getOpenNewAccount() {
            return openNewAccount;
        }

        public void setOpenNewAccount(boolean openNewAccount) {
            this.openNewAccount = openNewAccount;
        }

        public String getContributeToTFSA() {
            return contributeToTFSA;
        }

        public void setContributeToTFSA(String contributeToTFSA) {
            this.contributeToTFSA = contributeToTFSA;
        }

        public String getAccountToDebit() {
            return accountToDebit;
        }

        public void setAccountToDebit(String accountToDebit) {
            this.accountToDebit = accountToDebit;
        }

        public BigDecimal getAmountToInvest() {
            return amountToInvest;
        }

        public void setAmountToInvest(BigDecimal amountToInvest) {
            this.amountToInvest = amountToInvest;
        }

        public boolean getJobTitleRequired() {
            return jobTitleRequired;
        }

        public void setJobTitleRequired(boolean jobTitleRequired) {
            this.jobTitleRequired = jobTitleRequired;
        }

        public boolean getJobRoleRequired() {
            return jobRoleRequired;
        }

        public void setJobRoleRequired(boolean jobRoleRequired) {
            this.jobRoleRequired = jobRoleRequired;
        }
    }

    // Data end
}

package com.quantum.steps.transactions;

import com.quantum.locale.LocaleWeb;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Purchase GIC Object Class
 */
public class PurchaseGICTransaction {

    protected ThreadLocal<PurchaseGICData> purchaseGICData = new ThreadLocal<>();
    private ThreadLocal<Boolean> onlyOneUsingAccount = new ThreadLocal<>();

    /**
     * Get the Purchase GIC Data Object
     */
    public PurchaseGICData getPurchaseGICData() {
        return purchaseGICData.get();
    }

    /**
     * Set the Purchase GIC Data Object
     */
    public void setPurchaseGICData(PurchaseGICData purchaseGICData) {
        this.purchaseGICData.set(purchaseGICData);
    }

    public Boolean getOnlyOneUsingAccount() {
        return onlyOneUsingAccount.get();
    }

    public void setOnlyOneUsingAccount(Boolean onlyOneUsingAccount) {
        this.onlyOneUsingAccount.set(onlyOneUsingAccount);
    }

    // Data start

    /**
     * Investment Option Enum
     */
    public enum InvestmentOption {
        None("None"),
        BMOAirMilesGIC("BMOAirMilesGIC"),
        BMOCashableRateRiserGIC("BMOCashableRateRiserGIC"),
        BMOGuaranteedInvestmentCertificateGIC("BMOGuaranteedInvestmentCertificateGIC"),
        BMORateOptimizerMaxGIC("BMORateOptimizerMaxGIC"),
        BMORateOptimizerPlusGIC("BMORateOptimizerPlusGIC"),
        BMORateRiserMAXGIC("BMORateRiserMAXGIC"),
        BMORateRiserPLUSGIC("BMORateRiserPLUSGIC"),
        BMORedeemableShortTermInvestmentCertificate("BMORedeemableShortTermInvestmentCertificate"),
        BMOShortTermInvestmentCertificate("BMOShortTermInvestmentCertificate"),
        BMOTermDepositReceipt("BMOTermDepositReceipt"),
        BMOUSDollarRedeemableShortTermInvestment("BMOUSDollarRedeemableShortTermInvestment"),
        BMOUSDollarTermDepositReceipt("BMOUSDollarTermDepositReceipt");

        private final String name;

        InvestmentOption(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return name;
        }
    }

    /**
     * Purchase GIC Data Transfer Object
     */
    public static class PurchaseGICData {
        private boolean hasAnExistingRRSP;
        private String sin;
        private LocalDate dateOfBirth;
        private String employmentStatus;
        private String jobCategory;
        private String jobTitle;
        private boolean jobTitleRequired;
        private String jobRole;
        private boolean jobRoleRequired;

        private boolean hasCoOwner;
        private String coOwnerTitle;
        private String coOwnerFirstName;
        private String coOwnerLastName;
        private String coOwnerSIN;

        private boolean openNewAccount;
        private InvestmentOption investmentOption;
        private boolean canContributeToExistingGIC;
        private String airMilesCollectorNumber;
        private String investmentOptionName;
        private BigDecimal amountToInvest;
        private String term;
        private int termYear;
        private int termIndex;
        private int termCount;
        private LocalDate maturityDate;
        private String interestFrequency;
        private int interestFrequencyIndex;
        private int interestFrequencyCount;
        private boolean hasRenewalInstructions;
        private String renewalInstructions;

        private boolean interestRateDisappears;
        private String interestRate;
        private String existingGIC;
        private String accountToDebit;

        public PurchaseGICData(String investmentOption, Boolean hasAnExistingRRSP) {
            setHasAnExistingRRSP(hasAnExistingRRSP);

            if(investmentOption.equals("Dynamic")) {
                int min = 1, max = 12;
                int dynamic = min + (int) (Math.random() * ((max - min) + 1));

                switch (dynamic) {
                    case 1:
                        investmentOption = "BMO Air Miles GIC";
                        break;
                    case 2:
                        investmentOption = "BMO Cashable Rate Riser GIC";
                        break;
                    case 3:
                        investmentOption = "BMO Guaranteed Investment Certificate GIC";
                        break;
                    case 4:
                        investmentOption = "BMO Rate Optimizer Max GIC";
                        break;
                    case 5:
                        investmentOption = "BMO Rate Optimizer Max GIC";
                        break;
                    case 6:
                        investmentOption = "BMO Rate Riser MAX GIC";
                        break;
                    case 7:
                        investmentOption = "BMO Rate Riser PLUS GIC";
                        break;
                    case 8:
                        investmentOption = "BMO Redeemable Short Term Investment Certificate";
                        break;
                    case 9:
                        investmentOption = "BMO Short Term Investment Certificate";
                        break;
                    case 10:
                        investmentOption = "BMO Term Deposit Receipt";
                        break;
                    case 11:
                        investmentOption = "BMO US Dollar Redeemable Short Term Investment";
                        break;
                    case 12:
                        investmentOption = "BMO US Dollar Term Deposit Receipt";
                        break;
                    default:
                        investmentOption = "None";
                        break;
                }
            }

            switch (investmentOption) {
                case "BMO Air Miles GIC":
                    setInvestmentOption(InvestmentOption.BMOAirMilesGIC);
                    setInvestmentOptionName(LocaleWeb.InvestmentOptions.BMOAirMilesGIC);
                    setTermCount(1);
                    setInterestFrequencyCount(1);
                    setCanContributeToExistingGIC(false);
                    setHasRenewalInstructions(true);
                    setInterestRateDisappears(true);
                    break;
                case "BMO Cashable Rate Riser GIC":
                    setInvestmentOption(InvestmentOption.BMOCashableRateRiserGIC);
                    setInvestmentOptionName(LocaleWeb.InvestmentOptions.BMOCashableRateRiserGIC);
                    setTermCount(1);
                    setInterestFrequencyCount(2);
                    setCanContributeToExistingGIC(true);
                    setHasRenewalInstructions(true);
                    setInterestRateDisappears(true);
                    break;
                case "BMO Guaranteed Investment Certificate GIC":
                    setInvestmentOption(InvestmentOption.BMOGuaranteedInvestmentCertificateGIC);
                    setInvestmentOptionName(LocaleWeb.InvestmentOptions.BMOGuaranteedInvestmentCertificateGIC);
                    setTermCount(6);
                    setInterestFrequencyCount(4);
                    setCanContributeToExistingGIC(true);
                    setHasRenewalInstructions(true);
                    setInterestRateDisappears(true);
                    break;
                case "BMO Rate Optimizer Max GIC":
                    setInvestmentOption(InvestmentOption.BMORateOptimizerMaxGIC);
                    setInvestmentOptionName(LocaleWeb.InvestmentOptions.BMORateOptimizerMaxGIC);
                    setTermCount(1);
                    setInterestFrequencyCount(3);
                    setCanContributeToExistingGIC(true);
                    setHasRenewalInstructions(false);
                    setInterestRateDisappears(false);
                    break;
                case "BMO Rate Optimizer Plus GIC":
                    setInvestmentOption(InvestmentOption.BMORateOptimizerPlusGIC);
                    setInvestmentOptionName(LocaleWeb.InvestmentOptions.BMORateOptimizerPlusGIC);
                    setTermCount(1);
                    setInterestFrequencyCount(3);
                    setCanContributeToExistingGIC(true);
                    setHasRenewalInstructions(false);
                    setInterestRateDisappears(false);
                    break;
                case "BMO Rate Riser MAX GIC":
                    setInvestmentOption(InvestmentOption.BMORateRiserMAXGIC);
                    setInvestmentOptionName(LocaleWeb.InvestmentOptions.BMORateRiserMAXGIC);
                    setTermCount(2);
                    setInterestFrequencyCount(2);
                    setCanContributeToExistingGIC(true);
                    setHasRenewalInstructions(true);
                    setInterestRateDisappears(true);
                    break;
                case "BMO Rate Riser PLUS GIC":
                    setInvestmentOption(InvestmentOption.BMORateRiserPLUSGIC);
                    setInvestmentOptionName(LocaleWeb.InvestmentOptions.BMORateRiserPLUSGIC);
                    setTermCount(3);
                    setInterestFrequencyCount(2);
                    setCanContributeToExistingGIC(true);
                    setHasRenewalInstructions(true);
                    setInterestRateDisappears(true);
                    break;
                case "BMO Redeemable Short Term Investment Certificate":
                    setInvestmentOption(InvestmentOption.BMORedeemableShortTermInvestmentCertificate);
                    setInvestmentOptionName(LocaleWeb.InvestmentOptions.BMORedeemableShortTermInvestmentCertificate);
                    setTermCount(1);
                    setInterestFrequencyCount(1);
                    setCanContributeToExistingGIC(false);
                    setHasRenewalInstructions(true);
                    setInterestRateDisappears(true);
                    break;
                case "BMO Short Term Investment Certificate":
                    setInvestmentOption(InvestmentOption.BMOShortTermInvestmentCertificate);
                    setInvestmentOptionName(LocaleWeb.InvestmentOptions.BMOShortTermInvestmentCertificate);
                    setTermCount(8);
                    setInterestFrequencyCount(1);
                    setCanContributeToExistingGIC(true);
                    setHasRenewalInstructions(true);
                    setInterestRateDisappears(true);
                    break;
                case "BMO Term Deposit Receipt":
                    setInvestmentOption(InvestmentOption.BMOTermDepositReceipt);
                    setInvestmentOptionName(LocaleWeb.InvestmentOptions.BMOTermDepositReceipt);
                    setTermCount(16);
                    setInterestFrequencyCount(1);
                    setCanContributeToExistingGIC(false);
                    setHasRenewalInstructions(true);
                    setInterestRateDisappears(true);
                    break;
                case "BMO US Dollar Redeemable Short Term Investment":
                    setInvestmentOption(InvestmentOption.BMOUSDollarRedeemableShortTermInvestment);
                    setInvestmentOptionName(LocaleWeb.InvestmentOptions.BMOUSDollarRedeemableShortTermInvestment);
                    setTermCount(1);
                    setInterestFrequencyCount(1);
                    setCanContributeToExistingGIC(false);
                    setHasRenewalInstructions(true);
                    setInterestRateDisappears(true);
                    break;
                case "BMO US Dollar Term Deposit Receipt":
                    setInvestmentOption(InvestmentOption.BMOUSDollarTermDepositReceipt);
                    setInvestmentOptionName(LocaleWeb.InvestmentOptions.BMOUSDollarTermDepositReceipt);
                    setTermCount(14);
                    setInterestFrequencyCount(2);
                    setCanContributeToExistingGIC(false);
                    setHasRenewalInstructions(true);
                    setInterestRateDisappears(true);
                    break;
                default:
                    setInvestmentOption(InvestmentOption.None);
                    setTermCount(0);
                    setInterestFrequencyCount(0);
                    setCanContributeToExistingGIC(false);
                    setHasRenewalInstructions(true);
                    setInterestRateDisappears(true);
            }
        }

        public boolean getHasAnExistingGIC() {
            return hasAnExistingRRSP;
        }

        public void setHasAnExistingRRSP(boolean hasAnExistingRRSP) {
            this.hasAnExistingRRSP = hasAnExistingRRSP;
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

        public boolean getJobTitleRequired() {
            return jobTitleRequired;
        }

        public void setJobTitleRequired(boolean jobTitleRequired) {
            this.jobTitleRequired = jobTitleRequired;
        }

        public String getJobRole() {
            return jobRole;
        }

        public void setJobRole(String jobRole) {
            this.jobRole = jobRole;
        }

        public boolean getJobRoleRequired() {
            return jobRoleRequired;
        }

        public void setJobRoleRequired(boolean jobRoleRequired) {
            this.jobRoleRequired = jobRoleRequired;
        }

        public boolean getOpenNewAccount() {
            return openNewAccount;
        }

        public void setOpenNewAccount(boolean openNewAccount) {
            this.openNewAccount = openNewAccount;
        }

        public InvestmentOption getInvestmentOption() {
            return investmentOption;
        }

        public void setInvestmentOption(InvestmentOption investmentOption) {
            this.investmentOption = investmentOption;
        }

        public BigDecimal getAmountToInvest() {
            return amountToInvest;
        }

        public void setAmountToInvest(BigDecimal amountToInvest) {
            this.amountToInvest = amountToInvest;
        }

        public String getTerm() {
            return term;
        }

        public void setTerm(String term) {
            this.term = term;
        }

        public LocalDate getMaturityDate() {
            return maturityDate;
        }

        public void setMaturityDate(LocalDate maturityDate) {
            this.maturityDate = maturityDate;
        }

        public String getInterestFrequency() {
            return interestFrequency;
        }

        public void setInterestFrequency(String interestFrequency) {
            this.interestFrequency = interestFrequency;
        }

        public String getInterestRate() {
            return interestRate;
        }

        public void setInterestRate(String interestRate) {
            this.interestRate = interestRate;
        }

        public String getExistingGIC() {
            return existingGIC;
        }

        public void setExistingGIC(String existingGIC) {
            this.existingGIC = existingGIC;
        }

        public String getAccountToDebit() {
            return accountToDebit;
        }

        public void setAccountToDebit(String accountToDebit) {
            this.accountToDebit = accountToDebit;
        }

        public int getTermCount() {
            return termCount;
        }

        public void setTermCount(int termCount) {
            this.termCount = termCount;
        }

        public int getInterestFrequencyCount() {
            return interestFrequencyCount;
        }

        public void setInterestFrequencyCount(int interestFrequencyCount) {
            this.interestFrequencyCount = interestFrequencyCount;
        }

        public int getTermIndex() {
            return termIndex;
        }

        public void setTermIndex(int termIndex) {
            this.termIndex = termIndex;
        }

        public int getInterestFrequencyIndex() {
            return interestFrequencyIndex;
        }

        public void setInterestFrequencyIndex(int interestFrequencyIndex) {
            this.interestFrequencyIndex = interestFrequencyIndex;
        }

        public String getInvestmentOptionName() {
            return investmentOptionName;
        }

        public void setInvestmentOptionName(String investmentOptionName) {
            this.investmentOptionName = investmentOptionName;
        }

        public int getTermYear() {
            return termYear;
        }

        public void setTermYear(int termYear) {
            this.termYear = termYear;
        }

        public boolean getHasCoOwner() {
            return hasCoOwner;
        }

        public void setHasCoOwner(boolean hasCoOwner) {
            this.hasCoOwner = hasCoOwner;
        }

        public String getCoOwnerTitle() {
            return coOwnerTitle;
        }

        public void setCoOwnerTitle(String coOwnerTitle) {
            this.coOwnerTitle = coOwnerTitle;
        }

        public String getCoOwnerFirstName() {
            return coOwnerFirstName;
        }

        public void setCoOwnerFirstName(String coOwnerFirstName) {
            this.coOwnerFirstName = coOwnerFirstName;
        }

        public String getCoOwnerLastName() {
            return coOwnerLastName;
        }

        public void setCoOwnerLastName(String coOwnerLastName) {
            this.coOwnerLastName = coOwnerLastName;
        }

        public String getCoOwnerSIN() {
            return coOwnerSIN;
        }

        public void setCoOwnerSIN(String coOwnerSIN) {
            this.coOwnerSIN = coOwnerSIN;
        }

        public String getRenewalInstructions() {
            return renewalInstructions;
        }

        public void setRenewalInstructions(String renewalInstructions) {
            this.renewalInstructions = renewalInstructions;
        }

        public String getAirMilesCollectorNumber() {
            return airMilesCollectorNumber;
        }

        public void setAirMilesCollectorNumber(String airMilesCollectorNumber) {
            this.airMilesCollectorNumber = airMilesCollectorNumber;
        }

        public boolean getCanContributeToExistingGIC() {
            return canContributeToExistingGIC;
        }

        public void setCanContributeToExistingGIC(boolean canContributeToExistingGIC) {
            this.canContributeToExistingGIC = canContributeToExistingGIC;
        }

        public boolean getHasRenewalInstructions() {
            return hasRenewalInstructions;
        }

        public void setHasRenewalInstructions(boolean hasRenewalInstructions) {
            this.hasRenewalInstructions = hasRenewalInstructions;
        }

        public boolean getInterestRateDisappears() {
            return interestRateDisappears;
        }

        public void setInterestRateDisappears(boolean interestRateDisappears) {
            this.interestRateDisappears = interestRateDisappears;
        }
    }

    // Data end
}

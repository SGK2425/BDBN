package com.quantum.steps.transactions;

import java.util.ArrayList;
import java.util.List;

/**
 * Purchase An Consolidate Statements Object Class
 */
public class ConsolidateStatementsTransaction {

    protected ThreadLocal<ConsolidateStatementsData> consolidateStatementsData = new ThreadLocal<>();
    private ThreadLocal<Boolean> onlyOneUsingAccount = new ThreadLocal<>();

    /**
     * Get the Consolidate Statements Data Object
     */
    public ConsolidateStatementsData getConsolidateStatementsData() {
        return consolidateStatementsData.get();
    }

    /**
     * Set the Consolidate Statements Data Object
     */
    public void setConsolidateStatementsData(ConsolidateStatementsData consolidateStatementsData) {
        this.consolidateStatementsData.set(consolidateStatementsData);
    }

    // Data start

    /**
     * Consolidate Statements Options Enum
     */
    public enum ConsolidateStatementsOptions {
        All("All"),
        Individual("Individual");

        private final String name;

        ConsolidateStatementsOptions(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return name;
        }
    }

    /**
     * Invest In Consolidate Statements Data
     */
    public static class ConsolidateStatementsData {
        private ConsolidateStatementsOptions accountsSelectedOption = ConsolidateStatementsOptions.All;
        private List<String> selectedAccountsName = new ArrayList<>();
        private String mainAccountName;
        private String deSelectedAccountName;
        private String referenceNumber;

        public ConsolidateStatementsData(String optionSelected) {
            switch (optionSelected) {
                case "Individual":
                    setAccountsSelectedOption(ConsolidateStatementsOptions.Individual);
                    break;
                case "All":
                default:
                    setAccountsSelectedOption(ConsolidateStatementsOptions.All);
                    break;
            }
        }

        public ConsolidateStatementsOptions getAccountsSelectedOption() {
            return accountsSelectedOption;
        }

        public void setAccountsSelectedOption(ConsolidateStatementsOptions accountsSelectedOption) {
            this.accountsSelectedOption = accountsSelectedOption;
        }

        public List<String> getSelectedAccountsName() {
            return selectedAccountsName;
        }

        public void setSelectedAccountsName(List<String> selectedAccountsName) {
            this.selectedAccountsName = selectedAccountsName;
        }

        public String getMainAccountName() {
            return mainAccountName;
        }

        public void setMainAccountName(String mainAccountName) {
            this.mainAccountName = mainAccountName;
        }

        public String getDeSelectedAccountName() {
            return deSelectedAccountName;
        }

        public void setDeSelectedAccountName(String deSelectedAccountName) {
            this.deSelectedAccountName = deSelectedAccountName;
        }

        public String getReferenceNumber() {
            return referenceNumber;
        }

        public void setReferenceNumber(String referenceNumber) {
            this.referenceNumber = referenceNumber;
        }
    }

    // Data end
}
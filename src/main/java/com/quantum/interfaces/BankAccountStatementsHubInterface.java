package com.quantum.interfaces;

public interface BankAccountStatementsHubInterface {
    /**
     * User is on Bank Account Statements Hub Page
     * @throws Exception
     */
    void userIsOnBankAccountStatementsHubPage() throws Exception;

    /**
     * Verify Consolidate Statements Card Title
     * @throws Exception
     */
    void verifyConsolidateStatementsCardTitle() throws Exception;

    /**
     * Click On Consolidate Statements Card
     * @throws Exception
     */
    void clickOnConsolidateStatementsCard() throws Exception;

    /**
     * Click on Change Statements Options link
     * @throws Exception
     */
    void clickChangeStatementsOptions() throws Exception;

    /**
     * Verify Change statements option link
     * @throws Exception
     */
    void verifyChangeStatementsOptions() throws Exception;
}
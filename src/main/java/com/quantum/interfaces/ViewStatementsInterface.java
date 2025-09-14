package com.quantum.interfaces;

public interface ViewStatementsInterface {
    /**
     * Verify Page title
     * @throws Exception
     */
    void verifyStatementsPageTitle() throws Exception;

    /**
     * Verify Back to services link
     * @throws Exception
     */
    void verifyBackToServicesLink() throws Exception;

    /**
     * Click Back to services link
     * @throws Exception
     */
    void clickBackToServices() throws Exception;

    /**
     * Click Statement tab
     * @throws Exception
     */
    void clickStatementsTab() throws Exception;

    /**
     * Click Trade confirmation tab
     * @throws Exception
     */
    void clickTradeConfirmationTab() throws Exception;

    /**
     * select an account from dropdown
     * @throws Exception
     */
    void selectAccountFromDropdown() throws Exception;

    /**
     * click Filter button
     * @throws Exception
     */
    void clickFilterButton() throws Exception;

    /**
     * Verify Statement year
     * @throws Exception
     */
    void verifyStatementYearOnTable() throws Exception;

    /**
     * Verify Current year is shown on table by default
     * @throws Exception
     */
    void verifyYearIsShownByDefault() throws Exception;

    /**
     * Click on statement to download
     * @throws Exception
     */
    void downloadStatement() throws Exception;

    /**
     * Verify Filter header
     * @throws Exception
     */
    void verifyFilterHeader() throws Exception;

    /**
     * Select year from filter
     * @param year
     * @throws Exception
     */
    void selectYearFromFilter(int year) throws Exception;

    /**
     * Select year from filter
     * @throws Exception
     */
    void selectYearFromFilter() throws Exception;

    /**
     * Apply filter
     * @throws Exception
     */
    void applyFilter() throws Exception;

    /**
     * Reset filter
     * @throws Exception
     */
    void resetFilter() throws Exception;

    /**
     * Close filter
     * @throws Exception
     */
    void closeFilter() throws Exception;

    /**
     * Verify eStatement table is displayed
     * @throws Exception
     */
    void verifyEStatementTable() throws Exception;

    /**
     * Verify statement is downloaded
     * @throws Exception
     */
    void verifyStatementDownload() throws Exception;
}

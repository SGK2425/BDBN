//Created by Vivek Gupta - 2nd March 2021
package com.quantum.interfaces;

import org.openqa.selenium.By;

public interface AccountDetailsInterface {
    /**
     * Wait for More Overview Tab to load
     *
     * @throws Exception
     */
    void waitForAccountsDetailsScreenToLoad() throws Exception;

    /**
     * Select ManageCard Tab in Account Details screen to navigate to ManageCard Tab
     *
     * @throws Exception
     */
    void selectManageCardTab() throws Exception;

    /**
     * Select AccountOptions Tab in Account Details screen to navigate to AccountOptions Tab
     *
     * @throws Exception
     */
    void selectAccountOptionsTab() throws Exception;

    /**
     * Select Statements Tab in Account Details screen to navigate to Statements Tab
     *
     * @throws Exception
     */
    void selectStatementsTab() throws Exception;

    /**
     * Select Overview Tab in Account Details screen to navigate to Overview Tab
     *
     * @throws Exception
     */
    void selectOverviewTab() throws Exception;

    /**
     * Get CardName from Card Image on Account Detail Page
     * And Match with Expected Text
     *
     * @param expectedLocator
     * @param expectedCardName
     * @throws Exception
     */
    void getAndVerifyCardNameByExpectedLocatorAndExpectedText(By expectedLocator, String expectedCardName) throws Exception;

    /**
     * Get Card Account Number from Card Image on Account Detail Page
     * And Match the Account Number format
     *
     * @param expectedLocator
     * @throws Exception
     */
    void getAndVerifyAccountNumberByExpectedLocatorAndRegex(By expectedLocator, String expectedRegex) throws Exception;

    /**
     * Get and Verify CardName for VISA Card
     *
     * @throws Exception
     */
    void getAndVerifyCardNameForVisaCard() throws Exception;

    /**
     * Get and Verify CardName for Master Card
     *
     * @throws Exception
     */
    void getAndVerifyCardNameForMasterCard() throws Exception;

    /**
     * Get and Verify CardName for Dinners Club Card
     *
     * @throws Exception
     */
    void getAndVerifyCardNameForDinnersClubCard() throws Exception;

    /**
     * Get and Verify CardNumber format for Visa Card
     *
     * @throws Exception
     */
    void getAndVerifyCardAccountNumberForVisaCard() throws Exception;

    /**
     * Get and Verify CardNumber format for Master Card
     *
     * @throws Exception
     */
    void getAndVerifyCardAccountNumberForMasterCard() throws Exception;

    /**
     * Get and Verify CardNumber format for Dinners Club Card
     *
     * @throws Exception
     */
    void getAndVerifyCardAccountNumberForDinnersClubCard() throws Exception;

    /**
     * Select Rewards Tab in Account Details screen to navigate to Rewards Tab
     *
     * @throws Exception
     */
    void selectRewardsTab() throws Exception;

    /**
     * Validate Account Details Error page
     *
     * @throws Exception param whichPage string
     */
    void validateAccountDetailsErrorPage(String whichPage) throws Exception;

    /**
     * click on contactUs link and validate page
     *
     * @throws Exception
     */
    void clickOnContactUsAndValidatePage() throws Exception;

    /**
     * click on back to Accounts link and validate page
     *
     * @throws Exception
     */
    void clickOnBackToAccountsLinkOnErrorPageStatements() throws Exception;

    /** Scroll Down To Filter Icon
     * @throws Exception
     */
    void scrollDownToFilterIcon() throws Exception;

    /** click On First Transaction
     * @throws Exception
     */
    void clickOnFirstTransaction() throws Exception;

    /**
     * Validate CC Table Initial Filtering
     *
     * @throws Exception
     */
    void validateCCTableInitialFiltering() throws Exception;

    /**
     * Validate CC Table Statement Filtering
     *
     * @throws Exception
     */
    void validateCCTableStatementDateFilters() throws Exception;

    /**
     * Reset CC Table Filtering
     *
     * @throws Exception
     */
    void resetTableFilters() throws Exception;

    /**
     * Validate CC Table Initial Filter with String
     *
     * @throws Exception
     */
    void validateCCTableInitialFilterWithString() throws Exception;

    /**
     * Validate CC Table Statement Filters with String
     *
     * @throws Exception
     */
    void validateCCTableStatementDateFiltersWithFilterString() throws Exception;

    /**
     * Validate BA Transaction Table Initial Filtering
     *
     * @throws Exception
     */
    void validateBATransactionInitialFiltering() throws Exception;

    /**
     * Validate BA Transaction Table Period Filters
     *
     * @throws Exception
     */
    void validateBATableTransactionPeriodFilters() throws Exception;

    /**
     * Validate BA Transaction Table Period and Text Filters
     *
     * @throws Exception
     */
    void validateBATableTransactionPeriodAndTextFilters() throws Exception;

    /**
     * Verify Lending Account Filter Layout
     *
     * @throws Exception
     */
    void checkLendingUIFilterLayout() throws Exception;

    /**
     * Verify BA Account Filter Layout
     *
     * @throws Exception
     */
    void checkBAUIFilterLayout() throws Exception;

    /**
     * Verify CC Account Filter Layout
     *
     * @throws Exception
     */
    void checkCreditCardUIFilterLayout() throws Exception;

    /**
     * Verify Lending Account Initial Filter Filtering
     *
     * @throws Exception
     */
    void validateLendingTableInitialFiltering() throws Exception;

    /**
     * Verify Lending Account Statement Date Filtering
     *
     * @throws Exception
     */
    void validateLendingTableStatementDateFilters() throws Exception;

    /**
     * Verify user is navigate to Manage Your Mastercard page
     * @throws Exception
     */
    void navigateToManageYourMasterCard() throws Exception;

    /**
     * navigate to AddCreditorInsuranceLinkOnAccountDetailsPage
     * @throws Exception
     */
    void clickAddCreditorInsuranceLinkOnAccountDetailsPage() throws Exception;

    /**
     * navigate to MortgageAddCreditorInsuranceLinkOnAccountDetailsPage
     * @throws Exception
     */
    void clickMortgageAddCreditorInsuranceLinkOnAccountDetailsPage() throws Exception;

    /**
     * navigate to AddOptionalBalanceProtectionLinkOnAccountDetailsPage
     * @throws Exception
     */
    void clickAddOptionalBalanceProtectionLinkOnAccountDetailsPage() throws Exception;

    /**
     * Validate Credit Card Balance Protection (CCBP) Popup header
     * @throws Exception
     */
    void validateCcbpPopup() throws Exception;
}

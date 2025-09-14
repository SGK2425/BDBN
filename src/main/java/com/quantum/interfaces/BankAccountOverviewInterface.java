package com.quantum.interfaces;

import java.util.Date;

public interface BankAccountOverviewInterface {

    /** Check if Account Info Accordion Expanded
     * @throws Exception
     */
    void checkAccountInfoAccordionExpanded() throws Exception;

    /** Click on Account Info Accordion
     * @throws Exception
     */
    void clickOnAccountInfoAccordion() throws Exception;

    /** Check if Account Info Accordion Collapsed
     * @throws Exception
     */
    void checkAccountInfoAccordionCollapsed() throws Exception;

    /** Verify all the labels and their values
     * @throws Exception
     */
    void verifyAllLabelsAndValuesOfAccountInfoAccordionPanel() throws Exception;

    /** Verify account and number format
     * @throws Exception
     */
    void verifyAccountNameAndNumberFormat() throws Exception;

    /** Verify card number format on card image
     * @throws Exception
     */
    void verifyCardNumberFormatOnCardImage() throws Exception;

    /** Verify all the labels of balance block section
     * @throws Exception
     */
    void verifyAllLabelsOfBalanceBlockSection() throws Exception;

    /** Verify tooltip functionality for Plan lead account
     * @throws Exception
     */
    void verifyPlanLeadAccountPopOverToolTip() throws Exception;

    /** Verify tooltip functionality for Money available
     * @throws Exception
     */
    void verifyMoneyAvailablePopOverToolTip() throws Exception;

    /** Verify accountNumber label
     * @throws Exception
     */
    void verifyAccountNumberLabel() throws Exception;

    /** Verify Plan name label
     * @throws Exception
     */
    void verifyPlanNameLabel() throws Exception;

    /** Verify financial institution number label
     * @throws Exception
     */
    void verifyFinancialInstitutionNumberLabel() throws Exception;

    /** Verify plan lead account label
     * @throws Exception
     */
    void verifyPlanLeadAccountLabel() throws Exception;

    /** Verify bank transit number label
     * @throws Exception
     */
    void verifyBankTransitNumberLabel() throws Exception;


    /** Verify accountNumber format
     * @throws Exception
     */
    void verifyAccountNumberValue() throws Exception;

    /** Verify financial institution number format
     * @throws Exception
     */
    void verifyFinancialInstitutionNumberValue() throws Exception;

    /** Verify plan lead account value
     * @throws Exception
     */
    void verifyPlanLeadAccountValue() throws Exception;

    /** Verify bank transit number format
     * @throws Exception
     */
    void verifyBankTransitNumberValue() throws Exception;

    /** Verify amount format on balance block section
     * @throws Exception
     */
    void verifyAmountFormatOnBalanceBlock() throws Exception;

    /** Verify the Alternative Header when Bank account is not liked with Debit Card
     * @throws Exception
     */
    void verifyAlternativeHeader() throws Exception;

    /** Verify the Alternative Text on Card Image when Bank account is not liked with Debit Card
     * @throws Exception
     */
    void checkCardImageAlternativeTextNotPresent() throws Exception;

    /** Verify the Alternative Account Number on Card Image when Bank account is not liked with Debit Card
     * @throws Exception
     */
    void checkCardImageAccountNumberNotPresent() throws Exception;

    /** Verify USD Bank Account to contain USD text within Balance block
     * @throws Exception
     */
    void verifyAmountContainsUSD() throws Exception;

    /** Verify Transactions table of Bank Account
     * @throws Exception
     */
    void validateBankAccountsTransactionTable() throws Exception;

    /** Verify Columns of Transactions table of Bank Account
     * @throws Exception
     */
    void verifyColumnsOfBankAccountsTransactionTable() throws Exception;

    /** Click Bank Account having no Transactions
     * @throws Exception
     */
    void clickOnBankAccountWithNoTransactions() throws Exception;

    /** Verify Transactions table of Bank Account when table is empty
     * @throws Exception
     */
    void validateEmptyBankAccountTransactionTable() throws Exception;

    /** Select US Bank Account
     * @throws Exception
     */
    void userSelectUSBankAccount() throws Exception;

    /** Verify Transactions table of Bank Account for US Account
     * @throws Exception
     */
    void validateBankAccountWithAllTransactionsInUSIsDisplayed() throws Exception;

    /** Verify Transactions Details Modal
     * @throws Exception
     */
    void clickOnBankAccountTransactionHyperlink() throws Exception;

    /** Verify Download Transactions Modal is Closed
     * @throws Exception
     */
    void verifyDownloadTransactionModalPageIsClosed() throws Exception;

    /** Click to close Download Transactions Modal
     * @throws Exception
     */
    void clickAndCloseDownloadTransactionModalPage() throws Exception;

    /** Verify all the labels and content of Download Transactions Modal
     * @throws Exception
     */
    void verifyLabelsOnDownloadTransactionModal() throws Exception;

    /** Click on 'Download Transaction button' on Download Transactions Modal
     * @throws Exception
     */
    void clickDownloadTransactionButton() throws Exception;

    /** Verify required field validation on Download Transactions Modal
     * @throws Exception
     */
    void verifyRequiredFieldValidationOnDownloadStatementModal() throws Exception;

    /** To select chequing account on summary page
     * @throws Exception
     */
    void selectChequingAccount() throws Exception;

    /** Verify Download Transactions Modal is open
     * @throws Exception
     */
    void verifyUserIsInDownloadStatementScreenFromBankAccounts() throws Exception;

    /** Go to Download Transactions Modal
     * @throws Exception
     */
    void goToDownloadStatementScreenFromBankAccounts() throws Exception;

    /** Compare list of accounts on Download Transaction Modal screen.
     * @throws Exception
     */
    void verifyListOfAccountsOnDownloadTransactionModalMatchesWithAccountSummary() throws Exception;

    /** Verify FROM field validation with Invalid Date on Download Transactions Modal
     * @throws Exception
     */
    void enterAndVerifyInvalidDatesFromOnDownloadTransactionModal() throws Exception;

    /** Verify TO field validation with Invalid Date on Download Transactions Modal
     * @throws Exception
     */
    void enterAndVerifyInvalidDatesToOnDownloadTransactionModal() throws Exception;

    /** Verify FROM field validation with Future Date on Download Transactions Modal
     * @throws Exception
     */
    void enterFutureDateFromAndErrorOnDownloadTransactionModal() throws Exception;

    /** Verify TO field validation with Future Date on Download Transactions Modal
     * @throws Exception
     */
    void enterFutureDateToAndErrorOnDownloadTransactionModal() throws Exception;

    /** Select CSV Format on Download Transactions Modal
     * @throws Exception
     */
    void selectDownloadTransactionsInCSVFormatOfBankAccounts() throws Exception;

    /** Click on FROM Calendar Icon on Download Transactions Modal
     * @throws Exception
     */
    void clickOnFromCalendarButton() throws Exception;

    /** Click on TO Calendar Icon on Download Transactions Modal
     * @throws Exception
     */
    void clickOnToCalendarButton() throws Exception;

    /** Verify last selectable date for Calendar on Download Transactions Modal
     * @throws Exception
     */
    void verifyLastSelectableDateInRangeByDays() throws Exception;

    /** Select Today's date on Download Transactions Modal
     * @throws Exception
     */
    void selectTodayDate() throws Exception;

    /** Select Passed Date for Calendar on Download Transactions Modal
     * @throws Exception
     */
    void selectAnyPassedDate(Date sDate) throws Exception;

    /**
     * download file from Perfecto and validate transaction file header
     *
     * @throws Exception
     */
    void verifyBankAccountsDownloadedTrxFile() throws Exception;

    /** Select Other 1 bank account
     * @throws Exception
     */
    void userSelectPrimaryChequingBankAccount() throws Exception;

    /** Select Other 2 bank account
     * @throws Exception
     */
    void userSelectUSDPrimaryChequingBankAccount() throws Exception;

    /** Select Other 3 bank account
     * @throws Exception
     */
    void userSelectOther3BankAccount() throws Exception;

    /** Verify Balance Block section when full funds are on Hold
     * @throws Exception
     */
    void verifyFullFundsOnHold() throws Exception;

    /** Verify Money on hold accordion
     * @throws Exception
     */
    void verifyMoneyOnHoldAccordion() throws Exception;

    /** Verify table and sorting of Money on Hold transaction table
     * @throws Exception
     */
    void validateMoneyOnHoldTransactionTable() throws Exception;

    /** Verify All types of sorting for Money on Hold transaction table
     * @throws Exception
     */
    void verifyAllTypesOfSortingMoneyOnHoldTable() throws Exception;

    /** Verify table headers and tool tip for Investment holds
     * @throws Exception
     */
    void verifyTableHeadersAndInvestmentHoldToolTip() throws Exception;

    /** Verify Return to transaction table from transaction details
     * @throws Exception
     */
    void validateBATransactionTableWithFilter() throws Exception;

    /**
     //     * Verify if Quick Links exists on Overview Page
     //     *
     //     * throws Exception
     //     */
    void isQuickLinksExists() throws Exception;
}
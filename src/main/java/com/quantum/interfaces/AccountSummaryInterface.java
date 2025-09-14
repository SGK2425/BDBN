//Created by Roland Castelino - 10th March 2020
package com.quantum.interfaces;

import org.openqa.selenium.By;

public interface AccountSummaryInterface {

    /**
     * Wait for More button to load
     *
     * @throws Exception
     */
    void waitForAccountsSummaryScreenToLoad() throws Exception;

    /**
     * Select an account in Account summary screen to navigate to Transaction List
     *
     * @param accountNumber - Account number to select in Account Summary
     * @throws Exception
     */
    void selectAccountInAccountSummary(String accountNumber) throws Exception;

    /**
     * Get the profile name from Account summery
     *
     * @throws Exception
     */
    String getProfileName() throws Exception;

    /**
     * Get the Greeting Message and verify the actual vs expected results
     * @throws Exception
     */

    /**
     * verify the greeting message
     *
     * @throws Exception
     */
    void verifyGreetingMessage() throws Exception;

    /**
     * Get the expected Greeting Message
     *
     * @throws Exception
     */
    String getGreetingMessage() throws Exception;

    /**
     * Get the Disclaimer heading on account summary page
     *
     * @throws Exception
     */
    void getHeadingOfDisclaimerForInvestmentCashAccount() throws Exception;

    /**
     * Get the Disclaimer message on account summary page
     *
     * @throws Exception
     */
    void getDisclaimerForInvestmentCashAccount() throws Exception;

    /**
     * Scrolling to the element Text by Contain Text
     *
     * @throws Exception
     */
    void scrollToElementByContainText(String expectedText) throws Exception;

    /**
     * Click account type credit card
     *
     * @throws Exception
     */
    void clickAccountTypeCreditCard() throws Exception;

    /**
     * Verify to the element with Overpaid Indicator
     *
     * @throws Exception
     */
    void verifyOverPaidIndicator() throws Exception;

    /**
     * Verify overPaid indicator for Credit card
     *
     * @throws Exception
     */
    void verifyOverPaidIndicatorForCreditCardByContainText() throws Exception;

    /**
     * Verify overPaid indicator for Loan and Mortgage account
     *
     * @throws Exception
     */
    void verifyOverPaidIndicatorForLoanAndMortgageByContainText() throws Exception;

    /**
     * Verify overPaid indicator for Loans and Credit Cards category
     *
     * @throws Exception
     */
    void verifyOverPaidIndicatorForLoansAndCreditCardsContainText() throws Exception;

    /**
     * Verify overdrawn format for Bank account
     *
     * @throws Exception
     */
    void verifyOverDrawnForBankAccount() throws Exception;

    /**
     * Verify actual vs expected by passing locator and expected text
     *
     * @throws Exception
     */
    void verifyTextByLocatorAndExpectedText(By expectedLoc, String expectedText) throws Exception;

    /**
     * Verify Bank accounts category at container level
     *
     * @throws Exception
     */
    void verifyBankAccountsCategory() throws Exception;

    /**
     * Verify Credit cards category at container level
     *
     * @throws Exception
     */
    void verifyCreditCardsCategory() throws Exception;

    /**
     * Verify Loans & Mortgages category at container level
     *
     * @throws Exception
     */
    void verifyLoansAndMortgagesCategory() throws Exception;

    /**
     * Verify Loans & Credit card category at container level
     *
     * @throws Exception
     */
    void verifyLoansAndCreditCardsCategory() throws Exception;

    /**
     * Verify Investments category at container level
     *
     * @throws Exception
     */
    void verifyInvestmentsCategory() throws Exception;

    /**
     * Verify "Total" header of Bank account category at container level
     *
     * @throws Exception
     */
    void verifyBankAccountsHeaderLabelForTotalBalance() throws Exception;

    /**
     * Verify "Total" header of Loans & Credit cards category at container level
     *
     * @throws Exception
     */
    void verifyLoansCCHeaderLabelForTotalBalance() throws Exception;

    /**
     * Verify "Total" header of Credit cards category at container level
     *
     * @throws Exception
     */
    void verifyCreditCardsHeaderLabelForTotalBalance() throws Exception;

    /**
     * Verify "Total" header of Loans & Mortgages category at container level
     *
     * @throws Exception
     */
    void verifyLoansAndMortgagesHeaderLabelForTotalBalance() throws Exception;

    /**
     * Verify "Total" header of Investments category at container level
     *
     * @throws Exception
     */
    void verifyInvestmentsHeaderLabelForTotalBalance() throws Exception;

    /**
     * Verify Sub-Category under Investments category
     *
     * @throws Exception
     */
    void verifyNonRegisteredInvestmentsSubCategory() throws Exception;

    /**
     * Verify Sub-Category under Investments category
     *
     * @throws Exception
     */
    void verifyBmoSmartFolioSubCategory() throws Exception;

    /**
     * Verify Sub-Category under Investments category
     *
     * @throws Exception
     */
    void verifyBmoNesbittBurnsSubCategory() throws Exception;

    /**
     * Verify Sub-Category under Investments category
     *
     * @throws Exception
     */
    void verifyBmoInvestorLineSubCategory() throws Exception;

    /**
     * Verify Sub-Category under Investments category
     *
     * @throws Exception
     */
    void verifyBmoPrivateBankingSubCategory() throws Exception;

    /**
     * Get list of accounts by Category and verify 'Balance as of Date' availability
     *
     * @throws Exception
     */
    void getListAndVerifyBalanceAsOfDate(By expectedLoc, String expectedText) throws Exception;

    /**
     * Verify 'Balance as of Date' for Loans & Mortgages section
     *
     * @throws Exception
     */
    void verifyAsOfDateForLoansAndMortgages() throws Exception;

    /**
     * Verify 'Balance as of Date' for Investments section
     *
     * @throws Exception
     */
    void verifyAsOfDateForInvestments() throws Exception;

    /**
     * Get list of accounts along with Account's Nick Name by Category
     * and verify 'Currency- USD' availability and Compare with Header to contain 'USD' as currency
     *
     * @throws Exception
     */
    void getListAndVerifyUSDAccounts(By expectedLoc, By expectedAccountCategory, By expectedHeaderLevel, String expectedText) throws Exception;

    /**
     * Verify 'Currency - USD' for Bank Accounts
     *
     * @throws Exception
     */
    void verifyUSDAccountsForBankAccounts() throws Exception;

    /**
     * Verify 'Apply For A Line Of Credit' link under Loans & Mortgages Container
     *
     * @throws Exception
     */
    void verifyApplyForALineOfCreditLink() throws Exception;

    /**
     * Verify 'Get Pre-approved For Mortgage' link under Loans & Mortgages Container
     *
     * @throws Exception
     */
    void verifyGetPreApprovedForAMortgageLink() throws Exception;

    /**
     * Click and Verify link navigation for BMO Private Banking under Investments Container
     *
     * @throws Exception
     */
    void clickAndVerifyBMOPrivateBankingAccountNavigation() throws Exception;

    /**
     * Get list of all the accounts on Account Summary page
     * Verify CAD currency for each Account
     *
     * @throws Exception
     */
    void getListOfAccountsAndVerifyCADCurrency() throws Exception;

    /**
     * Get list of all the accounts on Account Summary page
     * Verify account number is 4 digit only
     *
     * @throws Exception
     */
    void getAccountNumberAndVerifyFourDigit() throws Exception;

    /**
     * Verify Overpaid text for CreditCard in Total Balance
     *
     * @throws Exception
     */
    void verifyOverpaidTextForCreditCardsInTotalBalance() throws Exception;

    /**
     * Verify Overpaid text for CreditCard in Total Balance
     * * @throws Exception
     */
    void verifyOverpaidTextForLoansAndMortgagesInTotalBalance() throws Exception;

    /**
     * Clicks on creditCard Tile on Account Summary Page Card based on LinkedCardToSelectcolumn of Account Summary Data Sheet
     * * @throws Exception
     */
    void clickOnLinkedCardToSelect() throws Exception;

    /**
     * Get and Verify Amount format for CreditCard
     * * @throws Exception
     */
    void getAndVerifyAmountFormatForCreditCards() throws Exception;

    /**
     * Get and Verify Amount format for Bank Accounts
     * * @throws Exception
     */
    void getAndVerifyAmountFormatForBankAccounts() throws Exception;

    /**
     * Get and Verify Amount format for Lending Accounts
     * * @throws Exception
     */
    void getAndVerifyAmountFormatForLendingAccounts() throws Exception;

    /**
     * Get and Verify Amount format for Investment Accounts
     * * @throws Exception
     */
    void getAndVerifyAmountFormatForInvestmentAccounts() throws Exception;

    /**
     * Click on "Master Card" link under CreditCard section
     * * @throws Exception
     */
    void clickAccountTypeMasterCard() throws Exception;

    /**
     * Click on "Visa" link under CreditCard section
     * * @throws Exception
     */
    void clickAccountTypeVisa() throws Exception;

    /**
     * Click on "Dinners Club" link under CreditCard section
     * * @throws Exception
     */
    void clickAccountTypeDinersClub() throws Exception;

    /**
     * Go back to Account Summary screen from any page
     * * @throws Exception
     */
    void goToAccountSummaryScreen() throws Exception;

    /**
     * Perform click by AccountType
     * Verify Account Detail page is opened
     * Send user back to account Summary screen
     * * @throws Exception
     */
    void clickAndVerifyAccountDetailPageByAccountType() throws Exception;

    /**
     * Click on Account Type Bank Account
     *
     * @throws Exception
     */
    void clickAccountTypeBankAccount() throws Exception;

    /**
     * Click on Bank Account by Last 4 digit
     * * @throws Exception
     */
    void clickPremiumRateSavingAccountByLast4Digit() throws Exception;

    /**
     * Click on Bank Account by Last 4 digit
     * * @throws Exception
     */
    void clickChequingAccountByLast4Digit() throws Exception;

    /**
     * Click on Bank Account by Last 4 digit
     * * @throws Exception
     */
    void clickPrimaryChequingAccountByLast4Digit() throws Exception;

    /**
     * Click on USD Bank Account by Last 4 digit
     * * @throws Exception
     */
    void clickUSDChequingAccountByLast4Digit() throws Exception;

    /**
     * Clicks on Linked Mortgage Account on Account Summary Page Card
     * Based on linkedMortgageAccountToSelect column of Account Summary Data Sheet
     * * @throws Exception
     */
    void clickLinkedMortgageAccount() throws Exception;

    /**
     * Click on BMO Investor Line Account by Last 4 digit
     * * @throws Exception
     */
    void clickLinkedBMOInvestorLineAccount() throws Exception;

    /**
     * Click on BMO Investor Line Account with update password by Last 4 digit
     * * @throws Exception
     */
    void clickBMOInvestorLineWithUpdatePwdAccount() throws Exception;

    /**
     * Click on BMO SmartFolio Account by Last 4 digit
     * * @throws Exception
     */
    void clickBMOSmartFolioAccount() throws Exception;

    /**
     * Click on BMO SmartFolio Account with Update password by Last 4 digit
     * * @throws Exception
     */
    void clickBMOSmartFolioWithUpdatePwdAccount() throws Exception;

    /**
     * Click on BMO NesbittBurns Account by Last 4 digit
     * * @throws Exception
     */
    void clickBMONesbittBurnsAccount() throws Exception;

    /**
     * Click on BMO NesbittBurns Account with Update password by Last 4 digit
     * * @throws Exception
     */
    void clickBMONesbittBurnsWithUpdatePwdAccount() throws Exception;

    /**
     * Click on Invest in TFSA Link on Account Summary Page
     * * @throws Exception
     */
    void clickInvestInTFSALink() throws Exception;

    /**
     * Click on Purchase an RRSP Link on Account Summary Page
     * * @throws Exception
     */
    void clickPurchaseAnRRSPLink() throws Exception;

    /**
     * Click on Purchase GIC Link on Account Summary Page
     * * @throws Exception
     */
    void clickPurchaseGICLink() throws Exception;

    /**
     * Click on a linked Investor Account based on partial account number or text passed
     *
     * @param accountPartialText - partial account number or text passed to select from Account Summary
     * @throws Exception
     */
    void clickOnLinkedInvestorAccount(String accountPartialText) throws Exception;

    /**
     * Verify ShowMore Account link when 4 or less accounts
     * * @throws Exception
     */
    void verifyShowMoreAccount() throws Exception;

    /**
     * Verify investment locked accounts on account summary page
     * * @throws Exception
     */
    void verifyInvestmentLockedAccount(By expectedLoc, String expectedText) throws Exception;

    /**
     * Verify investment --> smartfolio locked accounts on account summary page
     * * @throws Exception
     */
    void verifySmartFolioLockedAcc() throws Exception;

    /**
     * Verify investment --> BMO InvestorLine locked accounts on account summary page
     * * @throws Exception
     */
    void verifyBMOInvestorLineLockedAcc() throws Exception;

    /**
     * Verify Open New Bank Account Link
     * * @throws Exception
     */
    void verifyOpenNewBankAccountLink() throws Exception;

    /**
     * Verify Apply New Credit Card Link
     * * @throws Exception
     */
    void verifyApplyNewCreditCardLink() throws Exception;

    /**
     * Close LME Modal close button
     *
     * @throws Exception
     */
    void closeLMEModalCloseButton() throws Exception;

    /**
     * Click on "Bank Account" for which Bill Payment link will be seen under Bank Account section
     * * @throws Exception
     */
    void clickOnAllowedBillPaymentBankAccountByLast4Digit() throws Exception;

    /**
     * Click on "Bank Account" for which E-Transfer link will be seen under Bank Account section
     * * @throws Exception
     */
    void clickOnAllowedETransferBankAccountByLast4Digit() throws Exception;

    /**
     * Click on "Bank Account" for which Account Transfers link will be seen under Bank Account section
     * * @throws Exception
     */
    void clickOnAllowedAccountTransferBankAccountByLast4Digit() throws Exception;

    /**
     * Click on Banking services
     *
     * @throws Exception
     */
    void clickBankingServices() throws Exception;

    /**
     * Verify Investment accounts with status - Locked
     * * @throws Exception
     */
    void verifyLockedInvestmentAccountStatus() throws Exception;

    /**
     * Verify Investment accounts with status - Unavailable
     * * @throws Exception
     */
    void verifyUnavailableInvestmentAccountStatus() throws Exception;

    /**
     * click on account with noINQ
     *
     * @throws Exception
     */
    void userSelectAccountNoInQ() throws Exception;

    /**
     * click on account with noSTMNT
     *
     * @throws Exception
     */
    void userSelectAccountNoStmnt() throws Exception;

    /**
     * verify the Insight Notification Banner along with fields
     *
     * @throws Exception
     */
    void verifyInsightNotificationBanner() throws Exception;

    /**
     * verify the Savings Goals Box along with fields
     *
     * @throws Exception
     */
    void verifySavingGoalsBox() throws Exception;

    /**
     * verify the Insight Box along with fields
     *
     * @throws Exception
     */
    void verifyInsightBox() throws Exception;

    /**
     * Verify if Quick Links heading exists on Overview Page
     * <p>
     * throws Exception
     */
    void isQuickLinksOnAccountSummary() throws Exception;

    /**
     * Click on Credit Card Tile on Account Summary page based on Partial Text
     *
     * @throws Exception
     */
    void clickOnCreditCardToSelectBasedOnPartialText(String cardPartialTxt) throws Exception;

    /**
     * Click on Bank Account Tile on Account Summary page based on Partial Text
     *
     * @throws Exception
     */
    void clickOnBankAccountByLast4Characters(String last4Chars) throws Exception;

    /**
     * Click Credit Card with Transactions
     *
     * @throws Exception
     */
    void clickOnCCAccountWithTransactions() throws Exception;

    /**
     * Click on Bank Account with Transaction
     *
     * @throws Exception
     */
    void clickOnBankAccountWithTransactions() throws Exception;

    /**
     * Select Credit Card with No Transactions present
     *
     * @throws Exception
     */
    void clickOnCCAccountWithNoTransactions() throws Exception;

    /**
     * Select Personal LOC Account with Transactions present
     *
     * @throws Exception
     */
    void clickOnPersonalLOCAccountWithTransactions() throws Exception;

    /**
     * Click on Linked Mortgage Account based on Partial Text
     *
     * @throws Exception
     */
    void clickLinkedMortgageAccountBasedOnPartialText(String mortgageAccountPartialTxt) throws Exception;

    /**
     * Click on Bank Account with No Transactions based on Partial Text
     *
     * @throws Exception
     */
    void clickOnBAAccountWithNoTransactions() throws Exception;
    /**
     * Verify if INVESTMENT ACCOUNT exists on Account Summary Page
     * <p>
     * throws Exception
     */
    void verifyInvestmentAccountOnAccountSummary() throws Exception;

    /**
     * Click on Mortgage Account with based on last 4 characters of account #
     *
     * @throws Exception
     */
    void clickOnMortgageAccountByLast4Characters(String last4Characters) throws Exception;

    /**
     * Verify Investment accounts with status - UpdatePassword
     * <p>
     * throws Exception
     */
    void verifyUpdatePasswordInvestmentAccountStatus() throws Exception;

    /**
     * Verify Investment accounts for Disclaimer
     * <p>
     * throws Exception
     */
    void verifyInvestmentSubCategoryDisclaimerAndBalance() throws Exception;

    /**
     * Click on Account Transfer link on Quick links section of Account Summary
     * @throws Exception
     */
    void clickAccountTransferOnQuickLinks() throws Exception;

    /**
     * Click on Mastercard for Small Business users on Account Summary
     * @throws Exception
     */
    void clickAccountTypeMasterCardSB() throws Exception;
    /**
     * Verify BMO SmartFolio or NesbittBurns Sub-Category Account
     * <p>
     * throws Exception
     */
    void verifyTheBmoSmartfolioOrNesbittBurnsorInvestorLineSubCategoryAccount() throws Exception;

    /**
     * Click and verify Open An Account link on Small business Account summary
     * @throws Exception
     */
    void verifySmallBusinessOpenAnAccountLink() throws Exception;

    /**
     * Click and verify Apply for a Credit card link on Small business Account summary
     * @throws Exception
     */
    void verifySmallBusinessApplyForCreditcardLink() throws Exception;

    /**
     * Click and verify Apply for a Line of credit link on Small business Account summary
     * @throws Exception
     */
    void verifySmallBusinessApplyForLineOfCreditLink() throws Exception;

    /**
     * Verify No accounts are displayed on Loans & Creditcards category
     *
     * @throws Exception
     */
    void verifyNoAccountsOnLoansAndCreditCardsCategory() throws Exception;

    /**
     * Click and Verify all Investment Accounts subcategories on Account Summary Page
     * @throws Exception
     */
    void verifyAllInvestmentAccounts() throws Exception;

    /**
     * Click on Bill Payments Quick Link on Account Summary
     * @throws Exception
     */
    void clickOnBillPaymentsQuickLink() throws Exception;

    /**
     * Click on Interac e-Transfer Quick Link on Account Summary
     * @throws Exception
     */
    void clickOnETransferQuickLink() throws Exception;

    /**
     * Check if the Total balance header is displayed or not on Bank Accounts category
     * @throws Exception
     */
    void checkTheTotalBalanceHdrForBankAccounts() throws Exception;

    /**
     * Check if the Total balance header is displayed or not on Loans & Credit card category
     * @throws Exception
     */
    void checkTheTotalBalanceHeaderForLoansAndCC() throws Exception;

    /**
     * Verify the Credit Accounts on Account Summary Page
     * @throws Exception
     */
    void verifyCreditCardsAccounts() throws Exception;

    /**
     * Verify Print button is displayed on Account Summary Page
     * @throws Exception
     */
    void verifyPrintButtonAccSumm() throws Exception;

     /* Single signon or credit card has only one account in it
     * Hence login card can be used to select account
     * * @throws Exception
     */
    void clickSingleSignOnAccount() throws Exception;

}

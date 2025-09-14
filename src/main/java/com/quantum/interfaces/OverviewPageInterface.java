//Created by Vivek Gupta - 2nd March 2021
package com.quantum.interfaces;

import org.openqa.selenium.WebElement;

import java.util.List;

public interface OverviewPageInterface {

    /**
     * Verifying to the Lock your card Text
     *
     * throws Exception
     */
    void verifyLockYourCardTxtOnOverviewTab() throws Exception;

    /**
     * Verifying to the UnLock your card Text
     *
     * throws Exception
     */
    void verifyUnLockYourCardTxtOnOverviewTab() throws Exception;

    /**
     * Wait for Overview Tab to load
     *
     * throws Exception
     */
    void waitForCreditCardOverviewTabToLoad() throws Exception;

    /**
     * Verify that the Credit Card Image to load
     *
     * throws Exception
     */
    void verifyCreditCardImageToLoad() throws Exception;

    /**
     * Verify Credit Card Image text
     *
     * throws Exception
     */
    void verifyCreditCardImageText() throws Exception;

    /**
     * Verify locked Card Image On Overview Tab
     *
     * throws Exception
     */
    void verifyLockedCardImage() throws Exception;

    /**
     * Unlock the Card On Overview Tab if the card is in Locked Status
     *
     * throws Exception
     */
    void unLockYourCardIfInLockedStatusFromOverviewTab() throws Exception;

    /**
     * Click on Lock your Card on Overview Tab
     *
     * throws Exception
     */
    void clickOnLockYourCard() throws Exception;

    /**
     * Click on UnLock your Card on Overview Tab
     *
     * throws Exception
     */
    void clickOnUnLockYourCard() throws Exception;

    /**
     * Check UnLocked Toggle on ManageCard Tab
     *
     * throws Exception
     */
    void verifyOverviewUnLockedToggle() throws Exception;

    /**
     * Check Locked Toggle on ManageCard Tab
     *
     * throws Exception
     */
    void verifyOverviewLockedToggle() throws Exception;

    /**
     * Returns the status of Card from the Overview Tab
     * True - if card is locked
     * False - if card is unlocked
     *
     * throws Exception
     */
    boolean lockedCardStatusFromOverviewTab() throws Exception;

    /**
     * Verify and Click on the Replace Card Link on Overview Page
     *
     * throws Exception
     */
    void verifyAndClickOnReplaceCardQuickLinkFromOverviewTab() throws Exception;

    /**
     * Get CardName from Page Header for VISA card and Verify on Overview Page
     *
     * throws Exception
     */
    void getAndVerifyCardNameFromPageHeaderForVisaCard() throws Exception;

    /**
     * Get CardName from Page Header for Master card and Verify on Overview Page
     *
     * throws Exception
     */
    void getAndVerifyCardNameFromPageHeaderForMasterCard() throws Exception;

    /**
     * Get CardName from Page Header for Dinners Club card and Verify on Overview Page
     *
     * throws Exception
     */
    void getAndVerifyCardNameFromPageHeaderForDinnersClubCard() throws Exception;

    /**
     * Get CardNumber from Page Header for VISA card and Verify on Overview Page
     *
     * throws Exception
     */
    void getAndVerifyCardAccountNumberFromPageHeaderForVisaCard() throws Exception;

    /**
     * Get CardNumber from Page Header for Master card and Verify on Overview Page
     *
     * throws Exception
     */
    void getAndVerifyCardAccountNumberFromPageHeaderForMasterCard() throws Exception;

    /**
     * Get CardNumber from Page Header for Dinners Club card and Verify on Overview Page
     *
     * throws Exception
     */
    void getAndVerifyCardAccountNumberFromPageHeaderForDinnersClubCard() throws Exception;

    /**
     * Verify if Overview tab is selected
     *
     * throws Exception
     */
    void isOverviewTabSelected() throws Exception;


    /**
     * Verify Rewards Point on Account Detail screen
     *
     * throws Exception
     */
    void isRewardPoint() throws Exception;


    /**
     * Verify the amount format on Overview tab
     *
     * @param ls
     * throws Exception
     */
    void verifyAmountFormat(List<WebElement> ls) throws Exception;

    /**
     * Verify Amount format on Balance block
     *
     * throws Exception
     */
    void verifyAmountFormatOnBalanceBlock() throws Exception;

    /**
     * Verify Amount format on Last statement accordion
     *
     * throws Exception
     */
    void verifyAmountFormatOnLastStatementAccordion() throws Exception;

    /**
     * Verify Amount format for Minimum Payment
     *
     * throws Exception
     */
    void verifyAmountFormatOfMinPayAmt() throws Exception;

    /**
     * Verify if Quick Links heading exists on Overview Page
     *
     * throws Exception
     */
    void isQuickLinksHeadingExists() throws Exception;

    /**
     * Verify all of the elements in Balance block on Overview Page
     *
     * throws Exception
     */
    void verifyBalanceBlockOnOverviewTab() throws Exception;

    /**
     * Get and Verify date format on Overview Page
     *
     * throws Exception
     */
    void verifyFullDateFormat() throws Exception;

    /**
     * Verify all of the heading labels under Balance block on Overview Page
     *
     * throws Exception
     */
    void verifyAllHeadingsOfBalanceBlock() throws Exception;

    /**
     * Verify all of the function of Current Balance tool tip on Overview Page
     *
     * throws Exception
     */
    void verifyCurrentBalancePopOverToolTip() throws Exception;

    /**
     * Verify all of the function of Available Balance tool tip on Overview Page
     *
     * throws Exception
     */
    void verifyAvailableCreditPopOverToolTip() throws Exception;

    /**
     * Verify if Last Statement panel is Expanded by default on Overview Page
     *
     * throws Exception
     */
    void isLastStatementAccordionExpanded() throws Exception;

    /**
     * Verify Last Statement panel's title on Overview Page
     *
     * throws Exception
     */
    void verifyLastStatementAccordionTitle() throws Exception;

    /**
     * Verify all of the heading labels of Last Statement Panel on Overview Page
     *
     * throws Exception
     */
    void verifyAllLabelsOfLastStatementAccordionPanel() throws Exception;

    /**
     * Verify if Interest Rate panel is Expanded on Overview Page
     *
     * throws Exception
     */
    void isInterestRateAccordionExpanded() throws Exception;

    /**
     * Verify if Interest Rate panel is Collapsed on Overview Page
     *
     * throws Exception
     */
    void isInterestRateAccordionCollapsed() throws Exception;

    /**
     * Verify all of the heading labels of Interest Rate Panel on Overview Page
     *
     * throws Exception
     */
    void verifyAllLabelsOfInterestRateAccordionPanel() throws Exception;

    /**
     * Verify Date format of Last Statement Panel on Overview Page
     *
     * throws Exception
     */
    void verifyDateFormatUnderLastStatementPanel() throws Exception;

    /**
     * Perform click on Interest Rate panel on Overview Page
     *
     * throws Exception
     */
    void clickOnInterestRateAccordion() throws Exception;

    /**
     * Verify Interest Rate panel for Pre-Paid Master credit card on Overview Page
     *
     * throws Exception
     */
    void isInterestRateAccordionAvailable() throws Exception;

    /**
     * Verify interest rate format for Interest Rate panel on Overview Page
     *
     * throws Exception
     */
    void verifyInterestRateFormat() throws Exception;

    /**
     * Click to open Download Statement Screen
     *
     * throws Exception
     */
    void goToDownloadStatementScreen() throws Exception;

    /**
     * Verify if user is on Download Statement Screen
     *
     * throws Exception
     */
    void verifyUserIsInDownloadStatementScreen() throws Exception;

    /**
     * Click to Close Download Statement Screen
     *
     * throws Exception
     */
    void clickAndCloseModalPage() throws Exception;

    /**
     * Verify if Download Statement Screen is closed
     *
     * throws Exception
     */
    void verifyModalPageIsClosed() throws Exception;

    /**
     * Verify default required field validation for SelectTransaction field on Download Statement Screen
     *
     * throws Exception
     */
    void verifyFormValidationForSelectTransaction() throws Exception;

    /**
     * Verify default required field validation for DownloadFormat field on Download Statement Screen
     *
     * throws Exception
     */
    void verifyFormValidationForDownloadFormat() throws Exception;

    /**
     * Click on Download Transaction button on Download Statement Screen
     *
     * throws Exception
     */
    void clickDownloadTrxBtn() throws Exception;


    /**
     * Select card with transactions
     */
    void selectCardWithTransactions() throws Exception;

    /**
     * Validate credit Card transaction table header/sorting
     */
    void validateCreditCardTransactionTable() throws Exception;

    /**
     * Click on Card with No Transactions
     */
    void clickOnCardWithNoTransactions() throws Exception;

    /**
     * Validate empty credit Card transaction table header/sorting
     */
    void validateEmptyCreditCardTransactionTable(boolean isEmpty) throws Exception;

    /**
     * Click on US Card
     */
    void userSelectUSCreditCard() throws Exception;

    /**
     * Validate card Content
     */
    void validateCreditCardContent() throws Exception;

    /**
     * Validate al transactions in US is displayed
     */
    void validateAllTransactionsInUSIsDisplayed() throws Exception;

    /**
     * Click on transaction hyperlink
     */
    void clickOnTransactionHyperlink() throws Exception;

    /**
     * Click on "Download Transactions" link in Transactions Section
     */
    void goToDownloadStatementScreenFromTransactions() throws Exception;

    /**
     * Verify all the labels on "Download Statement Modal"
     */
    void verifyLabelsOnDownloadStatementModal() throws Exception;

    /**
     * Verify all the Description on "Download Statement Modal"
     */
    void verifyModalDescriptionOnDownloadStatementModal() throws Exception;

    /**
     * Verify Card Description on "Download Statement Modal"
     */
    void verifyCardDescriptionOnDownloadStatementModal() throws Exception;

    /**
     * Download Transaction in CSV format on "Download Statement Modal"
     */
    void verifyDownloadTransactionsInCSVFormat() throws Exception;

    /**
     * Verify "Last Download Date" on "Download Statement Modal"
     */
    void verifyLastDownloadDate() throws Exception;

    /**
     * Verify if "Last Download Date" is present on "Download Statement Modal"
     */
    void verifyLastDownloadDatePresence() throws Exception;

    /**
     * Verify Pay Now Button & Click It
     */
    void validateAndClickOnPayCreditCardButton() throws Exception;

    /**
     * Select Lending account
     */
    void selectLendingAccount() throws Exception;

    /**
     * Validate Lending Transaction Table
     */
    void validateLendingTransactionTable() throws Exception;

    /**
     * Validate Lending Card on Screen
     */
    void lendingCardOnScreen() throws Exception;

    /**
     * Select Lending Account no transactions
     */
    void clickLendingAccountNoTransactions() throws Exception;

    /**
     * Validate Lending Account table no transactions
     */
    void validateLendingEmptyTable() throws Exception;

    /**
     * Verify required field validation
     */
    void verifyRequiredFieldValidationOnDownloadStatementModalForCreditCard() throws Exception;

    /**
     * Verify Date format of Last Statement
     */
    void verifyDateFormatUnderLastStatementPanelOfLendingAccount() throws Exception;

    /**
     * Verify All Labels of Last Statement
     */
    void verifyAllLabelsOfLastStatementAccordionPanelOfLendingAccount() throws Exception;

    /**
     * Verify All Labels of Balance Block
     */
    void verifyAllLabelsOfBalanceBlockSectionOfLendingAccount() throws Exception;

    /**
     * Get List and Verify format
     */
    void getListAndVerifyDateFormat(List<WebElement> ls) throws Exception;

    /**
     * Verify Amount format of Balance Block
     */
    void verifyAmountFormatUnderBalanceBlockOfLendingAccount() throws Exception;

    /**
     * Verify Amount format of Last Statement
     */
    void verifyAmountFormatUnderLastStatementPanelOfLendingAccount() throws Exception;

    /**
     * Verify Date format of Minimum Payment field
     */
    void verifyMinimumPaymentDateFormatUnderBalanceBlockOfLendingAccount() throws Exception;

    /**
     * Verify Amount format of Minimum Payment field
     */
    void verifyMinimumPaymentAmountFormatUnderBalanceBlockOfLendingAccount() throws Exception;

    /**
     * click on Personal Loan Plan Lending Account
     */
    void clickPersonalLoanPlanLendingAccount() throws Exception;

    /**
     * Verify Balance block of Lending Account when no details
     */
    void verifyBalanceBlockWithoutDetails() throws Exception;

    /**
     * Verify Overpaid Indicator under Balance Block of Lending Account
     */
    void verifyOverPaidIndicatorInBalanceBlock() throws Exception;

    /**
     * Click and Close Download Statement Modal of Lending Account
     */
    void clickAndCloseModalPageOfLendingAccounts() throws Exception;

    /**
     * Click on Download Statement button on Download Statement Modal of Lending Account
     */
    void clickDownloadTrxBtnOfLendingAccounts() throws Exception;

    /**
     * Verify required field validation on Download Statement Modal of Lending Account
     */
    void verifyRequiredFieldValidationOnDownloadStatementModalForLendingAccounts() throws Exception;

    /**
     * Download Transactions in CSV format on Download Statement Modal of Lending Account
     */
    void verifyDownloadTransactionsInCSVFormatOfLendingAccounts() throws Exception;

    /**
     * Navigate to Download Statement Modal of Lending Account
     */
    void goToDownloadStatementScreenOfLendingAccount() throws Exception;

    /**
     * Navigate to Download Statement Modal from Transactions section of Lending Account
     */
    void goToDownloadStatementScreenFromTransactionsOfLendingAccount() throws Exception;

    /**
     * Verify Card Name and Number format on Download Statement Modal of Lending Account
     */
    void verifyCardInfoFormatOfLendingAccounts() throws Exception;

    /**
     * download file from Perfecto and validate transaction file header
     *
     * throws Exception
     */
    void verifyCCAccountsDownloadedTrxFile() throws Exception;

    /**
     * click on Mortgage Account without Details
     */
    void selectMortgageAccountWithoutDetails() throws Exception;

    /**
     * click on Mortgage Account
     */
    void selectMortgageAccount() throws Exception;

    /**
     * Verify Mortgage Account without Details - Banner
     */
    void verifyMortgageAccountOverviewPageWithoutDetails() throws Exception;

    /**
     * Verify Mortgage Account Name and Number
     */
    void verifyMortgageAccountNameAndNumber() throws Exception;

    /**
     * Verify Address format on Mortgage Account Detail page
     */
    void verifyAddressFormat() throws Exception;

    /**
     * Verify All the Labels and content in Balance block of Mortgage Account
     */
    void verifyAllLabelsOfBalanceBlockSectionOfMortgageAccount() throws Exception;

    /**
     * Verify Amount format in Balance block of Mortgage Account
     */
    void verifyAmountFormatUnderBalanceBlockOfMortgageAccount() throws Exception;

    /**
     * Verify Next Payment Amount format in Balance block of Mortgage Account
     */
    void verifyNextPaymentAmountFormatUnderBalanceBlockOfMortgageAccount() throws Exception;

    /**
     * Verify Next Payment Date format in Balance block of Mortgage Account
     */
    void verifyNextPaymentDateFormatUnderBalanceBlockOfMortgageAccount() throws Exception;

    /**
     * Verify Due on Text in Balance block of Mortgage Account
     */
    void verifyDueOnTextForNextPayment() throws Exception;

    /**
     * Verify Tool tip in Balance block of Mortgage Account
     */
    void verifyCurrentBalancePopOverToolTipOfMortgageAccount() throws Exception;

    /**
     * Verify Interest Rate format in Balance block of Mortgage Account
     */
    void verifyInterestRateFormatOfMortgageAccount() throws Exception;

    /**
     * Verify Your total mortgage payment accordion on Mortgage Account Detail page
     */
    void verifyYourTotalMortgagePaymentAccordion() throws Exception;

    /**
     * Verify Interest rate accordion on Mortgage Account Detail page
     */
    void verifyYourInterestRateAccordion() throws Exception;

    /**
     * Verify Mortgage insurance accordion on Mortgage Account Detail page
     */
    void verifyMortgageInsuranceAccordion() throws Exception;

    /**
     * Verify Additional info accordion on Mortgage Account Detail page
     */
    void verifyAdditionalInfoAccordion() throws Exception;

    /**
     * Verify footer text on Mortgage Account Detail page
     */
    void verifyFooterTextOnMortgageAccountDetailsPage() throws Exception;

    /**
     * Select Mortgage Account with Life Insurance Claim Outstanding
     */
    void selectMortgageAccountWithLifeInsClaimOutstanding() throws Exception;

    /**
     * Select Mortgage Account with Fore Clouser state
     */
    void selectMortgageAccountWithForeClouserState() throws Exception;

    /**
     * Select Mortgage Account with Updated Amortization Field is Not available
     */
    void selectMortgageAccountWhenUpdatedAmortizationFieldIsNotAvailable() throws Exception;

    /**
     * Select Mortgage Account with Property Tax and Insurance Premium
     */
    void selectMortgageAccountWithPropertyTaxAndInsurancePremium() throws Exception;

    /**
     * Select Mortgage Account with BMO Prime Rate Interest
     */
    void selectMortgageAccountWithBMOPrimeRateInterest() throws Exception;

    /**
     * Select Mortgage Account with Joint Life Insurance
     */
    void selectMortgageAccountWithJointLifeInsurance() throws Exception;

    /**
     * Verify Additional Info Accordion on Overview page of Mortgage Account
     */
    void verifyAdditionalInfoAccordionWhenUpdatedAmortizationFieldIsNotAvailable() throws Exception;

    /**
     * Verify Your total mortgage payment Accordion on Overview page of Mortgage Account
     */
    void verifyYourTotalMortgagePaymentAccordionWithPropertyTaxAndInsurance() throws Exception;

    /**
     * Verify Interest rate Accordion on Overview page of Mortgage Account
     */
    void verifyYourInterestRateAccordionWithBMOPrimeRate() throws Exception;

    /**
     * Verify Your mortgage insurance Accordion on Overview page of Mortgage Account
     */
    void verifyYourMortgageInsuranceAccordionWithJointLifeInsurance() throws Exception;

    /**
     * Verify Interest rate Accordion on Overview page of Mortgage Account - Rate buy down
     */
    void verifyYourInterestRateAccordionWithRateBuyDown() throws Exception;

    /**
     * Verify Additional info Accordion on Overview page of Mortgage Account - Mortgage cash account balance
     */
    void verifyAdditionalInfoAccordionWithMortgageCashAccountBalance() throws Exception;

    /**
     * Filter Disputable Transactions
     * throws Exception
     */
    void filterDisputableTransactions(boolean filterDisputable) throws Exception;

    /**
     * Click On Transaction Link To Dispute Charge
     * throws Exception
     */
    void clickOnTransactionLinkToDisputeCharge() throws Exception;

    /**
     * Click On Payments tab
     * throws Exception
     */
    void clickPaymentsTabOfMortgageAccount() throws Exception;

    /**
     * Verify all the labels and value of Skipped payment section
     * throws Exception
     */
    void verifyLabelAndValueOfSkippedPayments() throws Exception;

    /**
     * Verify all the labels and value of Mortgage payments section
     * throws Exception
     */
    void verifyLabelAndValueOfMortgagePayments() throws Exception;

    /**
     * Click On Annual summary tab
     * throws Exception
     */
    void clickAnnualSummaryTabOfMortgageAccount() throws Exception;

    /**
     * Click On Property Tax Account tab
     * throws Exception
     */
    void clickPropertyTaxAccountTab() throws Exception;

    /**
     * Verify Empty Credit Limit field on Overview page
     * throws Exception
     */
    void verifyEmptyCreditLimitInBalanceBlock() throws Exception;

    /**
     * Verify Presence of Bill Payment link and click on it
     * throws Exception
     */
    void verifyAndClickOnBillPaymentLink() throws Exception;

    /**
     * Verify Presence of E-Transfer link and click on it
     * throws Exception
     */
    void verifyAndClickOnETransferLink() throws Exception;

    /**
     * Verify Presence of Transfers link and click on it
     * throws Exception
     */
    void verifyAndClickOnAccountTransfersLink() throws Exception;

    /**
     * Select mortgage account from spreadsheet in position "mortgage2"
     * throws Exception
     */
    void selectSecondMortgageAccount() throws Exception;

    /**
     * Select mortgage account from spreadsheet in position "mortgage1"
     * throws Exception
     */
    void selectFirstMortgageAccount() throws Exception;

    /**
     * Select mortgage account from spreadsheet in position "mortgage7"
     * throws Exception
     */
    void selectSeventhMortgageAccount() throws Exception;

    /**
     * Select mortgage account from spreadsheet in position "mortgage3"
     * throws Exception
     */
    void selectThirdMortgageAccount() throws Exception;

    /**
     * Select mortgage account from spreadsheet in position "mortgage3"
     * throws Exception
     */
    void selectFourthMortgageAccount() throws Exception;

    /**
     * Select mortgage account from spreadsheet in position "mortgage8"
     * throws Exception
     */
    void selectEighthMortgageAccount() throws Exception;

    /**
     * Click on personal loan plan account
     * throws Exception
     */
    void clickOnPersonalLoanPlanAccount() throws Exception;

    /**
     * Click on Statements Tab on Account Details
     * throws Exception
     */
    void clickOnStatementsTabLendingAccount() throws Exception;

    /**
     * Select Statements Tab in Account Details screen to navigate to Statements Tab
     *
     * @throws Exception
     */
    void selectLendingAccountStatementsTab() throws Exception;

    /**
     * Verify transaction table is present on Lending Account Overview Screen
     *
     * @throws Exception
     */
    void verifyTransactionTableLendingAccount() throws Exception;

    /**
     * Verify transaction table is present on Lending Account Overview Screen
     *
     * @throws Exception
     */
    void verifyFilterButtonOverviewPage() throws Exception;
}
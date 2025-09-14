/**
 * Account Summary steps to be used by feature files / scripts to be defined in here. Created by Vivek Gupta - 2nd March 2021
 */
package com.quantum.steps.ui.overviewPage;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class OverviewPageSteps extends PageObject_Base {
    /**
     * Verify Lock your Card Text is seen on Overview screen
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Lock your card feature is present on Overview Page")
    public void verifyLockyourCardText() throws Exception {
        Logger.logStep("Verify Lock your card text present on the Overview Page");
        overviewPage.verifyLockYourCardTxtOnOverviewTab();
    }

    /**
     * Verify UnLock your Card Text is seen on Overview screen
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify UnLock your card feature is present on Overview Page")
    public void verifyUnLockyourCardText() throws Exception {
        Logger.logStep("Verify UnLock your card text present on the Overview Page");
        overviewPage.verifyUnLockYourCardTxtOnOverviewTab();
    }

    /**
     * Wait for Credit Card Overview screen to load
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Wait for Credit Card Overview screen to load")
    public void waitForCreditCardOverviewScreenToLoad() throws Exception {
        Logger.logStep("Wait for Credit Card Overview screen to load");
        overviewPage.waitForCreditCardOverviewTabToLoad();
    }

    /**
     * Verify Card Image on Overview screen loads
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Verify Credit Card Image is present on the Page")
    public void verifyCreditCardImage() throws Exception {
        Logger.logStep("Verify Credit Card Image is present on the Page");
        overviewPage.verifyCreditCardImageToLoad();
    }

    /**
     * Verify Card Image Text on Overview screen is correct
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Verify Credit Card Image text is as expected")
    public void verifyCreditCardImageText() throws Exception {
        Logger.logStep("Verify Credit Card Image text is as expected");
        overviewPage.verifyCreditCardImageText();
    }

    /**
     * Check Locked Image on Overview Tab
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Verify Locked Card Image on Overview Tab")
    public void verifylockedCardImageOnOverview() throws Exception {
        overviewPage.verifyLockedCardImage();
    }

    /**
     * Check Card Status - if Locked, UnLock Your Card from Overview Tab
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Check Card Card Status if locked unLock your card")
    public void verifyStatusAndUnlockYourCard() throws Exception {
        overviewPage.unLockYourCardIfInLockedStatusFromOverviewTab();
    }

    /**
     * Click on Lock your Card From Overview Tab
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Click on Lock your Card on Overview Tab")
    public void clickOnLockYourCardFromOverviewTab() throws Exception {
        overviewPage.clickOnLockYourCard();
    }

    /**
     * Click on UnLock your Card From Overview Tab
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Click on Unlock your Card on Overview Tab")
    public void clickOnUnlockYourCardFromOverviewTab() throws Exception {
        overviewPage.clickOnUnLockYourCard();
    }

    /**
     * Check Locked Toggle on ManageCard Tab
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Verify Locked Card Toggle on Overview")
    public void verifylockedCardToggleOnOverview() throws Exception {
        overviewPage.verifyOverviewLockedToggle();
    }

    /**
     * Check UnLocked Toggle on any Tab
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Verify UnLocked Card Toggle on Overview")
    public void verifyUnlockedCardToggleOnOverview() throws Exception {
        overviewPage.verifyOverviewUnLockedToggle();
    }

    /**
     * Verify and Click on Replace Your Lost/Stolen/Damaged Card Quick Link
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Verify and Click on Replace Lost/Stolen/Damaged Card quick link on Overview")
    public void verifyAndClickOnReplaceLostStolenDamagedQuickLink() throws Exception {
        overviewPage.verifyAndClickOnReplaceCardQuickLinkFromOverviewTab();
    }

    @QAFTestStep
    @Then("^Verify CardName on page header for VISA Card on Account Details page$")
    public void getAndVerifyCardNameFromPageHeaderForVisaCard() throws Exception {
        overviewPage.getAndVerifyCardNameFromPageHeaderForVisaCard();
    }

    @QAFTestStep
    @Then("^Verify CardName on page header for Master Card on Account Details page$")
    public void getAndVerifyCardNameFromPageHeaderForMasterCard() throws Exception {
        overviewPage.getAndVerifyCardNameFromPageHeaderForMasterCard();
    }

    @QAFTestStep
    @Then("^Verify CardName on page header for Dinners Club Card on Account Details page$")
    public void getAndVerifyCardNameFromPageHeaderForDinnersClubCard() throws Exception {
        overviewPage.getAndVerifyCardNameFromPageHeaderForDinnersClubCard();
    }

    @QAFTestStep
    @Then("^Verify Card Number format on page header for VISA Card on Account Details page$")
    public void getAndVerifyCardAccountNumberFromPageHeaderForVisaCard() throws Exception {
        overviewPage.getAndVerifyCardAccountNumberFromPageHeaderForVisaCard();
    }

    @QAFTestStep
    @Then("^Verify Card Number format on page header for Master Card on Account Details page$")
    public void getAndVerifyCardAccountNumberFromPageHeaderForMasterCard() throws Exception {
        overviewPage.getAndVerifyCardAccountNumberFromPageHeaderForMasterCard();
    }

    @QAFTestStep
    @Then("^Verify Card Number format on page header for Dinners Club Card on Account Details page$")
    public void getAndVerifyCardAccountNumberFromPageHeaderForDinnersClubCard() throws Exception {
        overviewPage.getAndVerifyCardAccountNumberFromPageHeaderForDinnersClubCard();
    }

    @QAFTestStep
    @Then("^Verify Overview tab is Selected on Account Details page$")
    public void isOverviewTabSelected() throws Exception {
        overviewPage.isOverviewTabSelected();
    }

    @QAFTestStep
    @Then("^Verify Quick Links Heading exists on Account Details page$")
    public void isQuickLinksHeadingExists() throws Exception {
        overviewPage.isQuickLinksHeadingExists();
    }

    @QAFTestStep
    @Then("^Verify Balance Block on Account Details page$")
    public void verifyBalanceBlockOnOverviewTab() throws Exception {
        overviewPage.verifyBalanceBlockOnOverviewTab();
    }

    @QAFTestStep
    @Then("^Verify Amount format on Balance Block on Overview page$")
    public void verifyAmountFormatOnBalanceBlock() throws Exception {
        overviewPage.verifyAmountFormatOnBalanceBlock();
    }

    @QAFTestStep
    @Then("^Verify Amount format under Last Statement Accordion on Overview page$")
    public void verifyAmountFormatOnLastStatementAccordion() throws Exception {
        overviewPage.verifyAmountFormatOnLastStatementAccordion();
    }

    @QAFTestStep
    @Then("^Verify Amount format for Minimum Payment on Overview page$")
    public void verifyAmountFormatOfMinPayAmt() throws Exception {
        overviewPage.verifyAmountFormatOfMinPayAmt();
    }

    @QAFTestStep
    @Then("^Verify if Last Statement Accordion is Expanded by Default$")
    public void isLastStatementAccordionExpanded() throws Exception {
        overviewPage.isLastStatementAccordionExpanded();
    }

    @QAFTestStep
    @Then("^Verify the Heading Title of Last Statement Accordion$")
    public void verifyLastStatementAccordionTitle() throws Exception {
        overviewPage.verifyLastStatementAccordionTitle();
    }

    @QAFTestStep
    @Then("^Verify all of the Labels under Last Statement Accordion$")
    public void verifyAllLabelsOfLastStatementAccordionPanel() throws Exception {
        overviewPage.verifyAllLabelsOfLastStatementAccordionPanel();
    }

    @QAFTestStep
    @Then("^Verify Date format under Last Statement Accordion$")
    public void verifyDateFormatUnderLastStatementPanel() throws Exception {
        overviewPage.verifyDateFormatUnderLastStatementPanel();
    }

    @QAFTestStep
    @Then("^Verify if Interest Rate Accordion is Collapsed by Default$")
    public void isInterestRateAccordionCollapsed() throws Exception {
        overviewPage.isInterestRateAccordionCollapsed();
    }

    @QAFTestStep
    @Then("^Verify if Interest Rate Accordion is Expanded$")
    public void isInterestRateAccordionExpanded() throws Exception {
        overviewPage.isInterestRateAccordionExpanded();
    }

    @QAFTestStep
    @Then("^Verify all of the Labels under Interest Rate Accordion$")
    public void verifyAllLabelsOfInterestRateAccordionPanel() throws Exception {
        overviewPage.verifyAllLabelsOfInterestRateAccordionPanel();
    }

    @QAFTestStep
    @Then("^Verify if Interest Rate Accordion available for Pre-Paid Master Credit Card$")
    public void isInterestRateAccordionAvailable() throws Exception {
        overviewPage.isInterestRateAccordionAvailable();
    }

    @QAFTestStep
    @Then("^Verify the Interest Rate format under Interest Rate Accordion$")
    public void verifyInterestRateFormat() throws Exception {
        overviewPage.verifyInterestRateFormat();
    }

    @QAFTestStep
    @Then("^Click and Verify user is on Download Statement Screen$")
    public void goToDownloadStatementScreen() throws Exception {
        overviewPage.goToDownloadStatementScreen();
        overviewPage.verifyUserIsInDownloadStatementScreen();
    }

    @QAFTestStep
    @Then("^Click and Verify user is on Download Statement Screen from Transactions$")
    public void goToDownloadStatementScreenFromTransactions() throws Exception {
        overviewPage.goToDownloadStatementScreenFromTransactions();
        overviewPage.verifyUserIsInDownloadStatementScreen();
    }

    @QAFTestStep
    @Then("^Verify the content on Download Statement Screen$")
    public void verifyContentOnDownloadStatementModal() throws Exception {
        overviewPage.verifyLabelsOnDownloadStatementModal();
        overviewPage.verifyModalDescriptionOnDownloadStatementModal();
        overviewPage.verifyCardDescriptionOnDownloadStatementModal();
    }

    @QAFTestStep
    @Then("^Verify the labels on Download Statement Screen$")
    public void verifyLabelsOnDownloadStatementModal() throws Exception {
        overviewPage.verifyLabelsOnDownloadStatementModal();
    }

    @QAFTestStep
    @Then("^Verify Modal Description on Download Statement Screen$")
    public void verifyModalDescriptionOnDownloadStatementModal() throws Exception {
        overviewPage.verifyModalDescriptionOnDownloadStatementModal();
    }

    @QAFTestStep
    @Then("^Download Transactions in CSV Format on Download Statement Screen$")
    public void verifyDownloadTransactionsInCSVFormat() throws Exception {
        overviewPage.verifyDownloadTransactionsInCSVFormat();
    }

    @QAFTestStep
    @Then("^Verify Last Statement Download Date Format$")
    public void verifyLastDownloadDate() throws Exception {
        overviewPage.verifyLastDownloadDate();
    }

    @QAFTestStep
    @Then("^Verify if Last Statement Download Date is present")
    public void verifyLastDownloadDatePresence() throws Exception {
        overviewPage.verifyLastDownloadDatePresence();
    }

    @QAFTestStep
    @Then("^Verify Card Description on Download Statement Screen$")
    public void verifyCardDescriptionOnDownloadStatementModal() throws Exception {
        overviewPage.verifyCardDescriptionOnDownloadStatementModal();
    }

    @QAFTestStep
    @Then("^Click and Verify Download Statement Model page is Closed$")
    public void clickAndCloseModalPage() throws Exception {
        overviewPage.clickAndCloseModalPage();
        overviewPage.verifyModalPageIsClosed();
    }

    @QAFTestStep
    @Then("^Verify Required field validation on Download Statement Screen of CreditCard$")
    public void verifyRequiredFieldValidationOnDownloadStatementModalForCreditCard() throws Exception {
        overviewPage.verifyRequiredFieldValidationOnDownloadStatementModalForCreditCard();
    }

    @QAFTestStep
    @Then("^Verify Required field validation for Select Transaction on Download Statement Screen$")
    public void verifyFormValidationForSelectTransaction() throws Exception {
        overviewPage.verifyFormValidationForSelectTransaction();
    }

    @QAFTestStep
    @Then("^Verify Required field validation for Download Format on Download Statement Screen$")
    public void verifyFormValidationForDownloadFormat() throws Exception {
        overviewPage.verifyFormValidationForDownloadFormat();
    }

    @QAFTestStep
    @Then("^Click on Download Transaction Button on Download Statement Screen$")
    public void clickDownloadTrxBtn() throws Exception {
        overviewPage.clickDownloadTrxBtn();
    }


    // ---------- credit card transactions

    @QAFTestStep
    @And("^User select Credit Card with transactions$")
    public void userSelectCreditCardWithTransactions() throws Exception {
        accountSummary.clickOnLinkedCardToSelect();
    }

    @QAFTestStep
    @Then("^User validate Transaction Table$")
    public void userValidateTransactionTable() throws Exception {
        overviewPage.validateCreditCardTransactionTable();
    }

    @QAFTestStep
    @Given("^User select Credit Card with no transactions$")
    public void userSelectCreditCardWithNoTransactions() throws Exception {
        accountSummary.clickOnLinkedCardToSelect();
    }

    @QAFTestStep
    @Then("^User validate Empty table is present$")
    public void userValidateEmptyTableIsPresent() throws Exception {
        overviewPage.validateEmptyCreditCardTransactionTable(true);
    }

    @QAFTestStep
    @Then("^Verify Empty Table is Not Present$")
    public void verifyEmptyTableIsNotPresent() throws Exception {
        overviewPage.validateEmptyCreditCardTransactionTable(false);
    }

    @QAFTestStep
    @And("^User select US Credit Card$")
    public void userSelectUSCreditCard() throws Exception {
        overviewPage.userSelectUSCreditCard();
    }

    @QAFTestStep
    @Then("^User validate card balance credit payment and balances$")
    public void userValidateCardBalanceCreditPaymentAndBalances() throws Exception {
        overviewPage.validateCreditCardContent();
    }

    @QAFTestStep
    @And("^All transactions shown in US is displayed$")
    public void allTransactionsShownInUSIsDisplayed() throws Exception {
        overviewPage.validateAllTransactionsInUSIsDisplayed();
    }

    @QAFTestStep
    @When("^User select transaction hyperlink validate transaction Details$")
    public void userSelectTransactionHyperlink() throws Exception {
        overviewPage.clickOnTransactionHyperlink();
    }

    /**
     * Wait for Pay Credit Card Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Verify and Click On 'Pay Credit Card' Button")
    public void verifyPayCreditCardButton() throws Exception {
        overviewPage.validateAndClickOnPayCreditCardButton();
    }

    @QAFTestStep
    @And("^User select Lending account with transactions$")
    public void userSelectLendingAccountWithTransactions() throws Exception{
        overviewPage.selectLendingAccount();
    }

    @QAFTestStep
    @Then("^User validate Lending Transaction Table$")
    public void userValidateLendingTransactionTable() throws Exception{
        overviewPage.validateLendingTransactionTable();
    }

    @QAFTestStep
    @And("^User validate lending card on screen$")
    public void userValidateLendingCardOnScreen() throws Exception {
        overviewPage.lendingCardOnScreen();
    }

    @QAFTestStep
    @And("^User select Lending Account with no transactions$")
    public void userSelectLendingAccountWithNoTransactions() throws Exception{
        overviewPage.clickLendingAccountNoTransactions();
    }

    @QAFTestStep
    @Then("^User validate Lending Empty table is present$")
    public void userValidateLendingEmptyTableIsPresent() throws Exception{
        overviewPage.validateLendingEmptyTable();
    }

    @QAFTestStep
    @Then("^Verify all of the Labels under Last Statement Accordion of Lending Account$")
    public void verifyAllLabelsOfLastStatementAccordionPanelOfLendingAccount() throws Exception{
        overviewPage.verifyAllLabelsOfLastStatementAccordionPanelOfLendingAccount();
    }

    @QAFTestStep
    @Then("^Verify all of the Labels under Balance Block Section of Lending Account$")
    public void verifyAllLabelsOfBalanceBlockSectionOfLendingAccount() throws Exception{
        overviewPage.verifyAllLabelsOfBalanceBlockSectionOfLendingAccount();
    }

    @QAFTestStep
    @Then("^Verify Date format under Last Statement Accordion of Lending Account$")
    public void verifyDateFormatUnderLastStatementPanelOfLendingAccount() throws Exception{
        overviewPage.verifyDateFormatUnderLastStatementPanelOfLendingAccount();
    }

    @QAFTestStep
    @Then("^Verify Amount format under Last Statement Accordion of Lending Account$")
    public void verifyAmountFormatUnderLastStatementPanelOfLendingAccount() throws Exception{
        overviewPage.verifyAmountFormatUnderLastStatementPanelOfLendingAccount();
    }

    @QAFTestStep
    @Then("^Verify Amount format under Balance Block Section of Lending Account$")
    public void verifyAmountFormatUnderBalanceBlockOfLendingAccount() throws Exception{
        overviewPage.verifyAmountFormatUnderBalanceBlockOfLendingAccount();
    }

    @QAFTestStep
    @Then("^Verify Minimum Payment value under Balance Block Section of Lending Account$")
    public void verifyMinimumPaymentUnderBalanceBlockOfLendingAccount() throws Exception{
        overviewPage.verifyMinimumPaymentAmountFormatUnderBalanceBlockOfLendingAccount();
        overviewPage.verifyMinimumPaymentDateFormatUnderBalanceBlockOfLendingAccount();
    }

    @QAFTestStep
    @Then("^Verify Overpaid Indicator under Balance Block Section of Lending Account$")
    public void verifyOverpaidIndicatorUnderBalanceBlockOfLendingAccount() throws Exception{
        overviewPage.verifyOverPaidIndicatorInBalanceBlock();
    }

    @QAFTestStep
    @Then("^Verify Balance Block Section of Lending Account when No Details$")
    public void verifyBalanceBlockOfLendingAccountWithNoDetails() throws Exception{
        overviewPage.verifyBalanceBlockWithoutDetails();
    }

    @QAFTestStep
    @Then("^User select Personal Loan Plan Lending account$")
    public void navigateToPersonalLoanPlan() throws Exception{
        overviewPage.clickPersonalLoanPlanLendingAccount();
    }

    @QAFTestStep
    @Then("^Verify the content on Download Statement Screen of Lending Account$")
    public void verifyContentOnDownloadStatementModalOfLendingAccount() throws Exception {
        overviewPage.verifyLabelsOnDownloadStatementModal();
        overviewPage.verifyUserIsInDownloadStatementScreen();
    }

    @QAFTestStep
    @Then("^Verify Required field validation on Download Statement Screen of Lending Account$")
    public void verifyRequiredFieldValidationOnDownloadStatementModalOfLendingAccount() throws Exception {
        overviewPage.verifyRequiredFieldValidationOnDownloadStatementModalForLendingAccounts();
    }

    @QAFTestStep
    @Then("^Click and Verify Download Statement Model page is Closed of Lending Account$")
    public void clickAndCloseModalPageOfLendingAccount() throws Exception {
        overviewPage.clickAndCloseModalPageOfLendingAccounts();
        overviewPage.verifyModalPageIsClosed();
    }

    @QAFTestStep
    @Then("^Download Transactions in CSV Format on Download Statement Screen of Lending Accounts$")
    public void verifyDownloadTransactionsInCSVFormatOfLendingAccount() throws Exception {
        overviewPage.verifyDownloadTransactionsInCSVFormatOfLendingAccounts();
    }

    @QAFTestStep
    @Then("^Click on Download Statement button on Overview page of Lending Account$")
    public void goToDownloadStatementScreenOfLendingAccount() throws Exception {
        overviewPage.goToDownloadStatementScreenOfLendingAccount();
    }

    @QAFTestStep
    @Then("^Click on Download Statement link on Overview page of Lending Account$")
    public void goToDownloadStatementScreenFromTransactionsSectionOfLendingAccount() throws Exception {
        overviewPage.goToDownloadStatementScreenFromTransactionsOfLendingAccount();
    }

    @QAFTestStep
    @Then("^Verify user is on Download Statement Screen$")
    public void verifyDownloadStatementModalOpen() throws Exception {
        overviewPage.verifyUserIsInDownloadStatementScreen();
    }

    @QAFTestStep
    @Then("^Verify AccountName and Number format on Download Statement Screen of Lending Account$")
    public void verifyCardInfoFormatOfLendingAccounts() throws Exception {
        overviewPage.verifyCardInfoFormatOfLendingAccounts();
    }

    @QAFTestStep
    @And("^Validate downloaded transactions file header$")
    public void validateDownloadedTransactionsFileHeader() throws Exception {
        overviewPage.verifyCCAccountsDownloadedTrxFile();
    }

    /**
     * User Filter Disputable Transactions on Credit Card Transaction Details Page
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("User Filter Disputable Transactions on Credit Card Transaction Details Page")
    public void userFilterDisputableTransactionsOnCreditCardTransactionDetailsPage() throws Exception {
        Logger.logStep("User Filter Disputable Transactions on Credit Card Transaction Details Page");
        overviewPage.filterDisputableTransactions(true);
    }

    /**
     * User Filter Non Disputable Transactions on Credit Card Transaction Details Page
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("User Filter Non Disputable Transactions on Credit Card Transaction Details Page")
    public void userFilterNonDisputableTransactionsOnCreditCardTransactionDetailsPage() throws Exception {
        Logger.logStep("User Filter Non Disputable Transactions on Credit Card Transaction Details Page");
        overviewPage.filterDisputableTransactions(false);
    }

    /**
     * User Click on Transaction Link to Initiate Dispute a Charge
     * @throws Exception
     */
    @QAFTestStep
    @And("^User select Mortgage account with Mortgage State - Non-Accrual$")
    public void selectMortgageAccountWithoutDetails() throws Exception{
        overviewPage.selectMortgageAccountWithoutDetails();
    }

    /**
     * User select second Mortgage account on DataSheet
     * @throws Exception
     */
    @QAFTestStep
    @And("^User select second Mortgage account on DataSheet$")
    public void selectSecondMortgageAccountOnDataSheet() throws Exception{
        overviewPage.selectMortgageAccountWithoutDetails();
    }

    @QAFTestStep
    @And("^User select Mortgage account with Mortgage State - Life Insurance Claim Outstanding$")
    public void selectMortgageAccountWithLifeInsClaimOutstanding() throws Exception{
        overviewPage.selectMortgageAccountWithLifeInsClaimOutstanding();
    }

    @QAFTestStep
    @And("^User select Mortgage account with Mortgage State - Foreclouser$")
    public void selectMortgageAccountWithForeClouserState() throws Exception{
        overviewPage.selectMortgageAccountWithForeClouserState();
    }

    @QAFTestStep
    @And("^User select Mortgage account when Updated Amortization Date is not available$")
    public void selectMortgageAccountWhenUpdatedAmortizationFieldIsNotAvailable() throws Exception{
        overviewPage.selectMortgageAccountWhenUpdatedAmortizationFieldIsNotAvailable();
    }

    @QAFTestStep
    @And("^User select Mortgage account with Property Tax and Insurance Premium$")
    public void selectMortgageAccountWithPropertyTaxAndInsurancePremium() throws Exception {
        overviewPage.selectMortgageAccountWithPropertyTaxAndInsurancePremium();
    }

    @QAFTestStep
    @And("^User select Mortgage account with BMO Prime Rate$")
    public void selectMortgageAccountWithBMOPrimeRateInterest() throws Exception {
        overviewPage.selectMortgageAccountWithBMOPrimeRateInterest();
    }

    @QAFTestStep
    @And("^User select Mortgage account with Joint Life Insurance$")
    public void selectMortgageAccountWithJointLifeInsurance() throws Exception {
        overviewPage.selectMortgageAccountWithJointLifeInsurance();
    }

    @QAFTestStep
    @And("^User select Mortgage account$")
    public void selectMortgageAccount() throws Exception{
        overviewPage.selectMortgageAccount();
    }

    @QAFTestStep
    @And("^Verify Detail page of Mortgage Account when No Details$")
    public void verifyMortgageAccountOverviewPageWithoutDetails() throws Exception{
        overviewPage.verifyMortgageAccountOverviewPageWithoutDetails();
    }

    @QAFTestStep
    @And("^Verify Mortgage Account Name and Number in Header Section on Overview$")
    public void verifyMortgageAccountNameAndNumber() throws Exception{
        overviewPage.verifyMortgageAccountNameAndNumber();
    }

    @QAFTestStep
    @And("^Verify Mortgage Account Address format in Header Section on Overview$")
    public void verifyAddressFormat() throws Exception{
        overviewPage.verifyAddressFormat();
    }

    @QAFTestStep
    @And("^Verify all of the Labels under Balance Block Section of Mortgage Account$")
    public void verifyAllLabelsOfBalanceBlockSectionOfMortgageAccount() throws Exception{
        overviewPage.verifyAllLabelsOfBalanceBlockSectionOfMortgageAccount();
    }

    @QAFTestStep
    @Then("^Verify Amount format under Balance Block Section of Mortgage Account$")
    public void verifyAmountFormatUnderBalanceBlockOfMortgageAccount() throws Exception{
        overviewPage.verifyAmountFormatUnderBalanceBlockOfMortgageAccount();
    }

    @QAFTestStep
    @Then("^Verify Next Payment value under Balance Block Section of Mortgage Account$")
    public void verifyNextPaymentUnderBalanceBlockOfLendingAccount() throws Exception{
        overviewPage.verifyNextPaymentAmountFormatUnderBalanceBlockOfMortgageAccount();
        overviewPage.verifyNextPaymentDateFormatUnderBalanceBlockOfMortgageAccount();
        overviewPage.verifyDueOnTextForNextPayment();
    }

    @QAFTestStep
    @Then("^Verify Current Balance tooltip under Balance Block Section of Mortgage Account$")
    public void verifyCurrentBalancePopOverToolTipOfMortgageAccount() throws Exception{
        overviewPage.verifyCurrentBalancePopOverToolTipOfMortgageAccount();
     }

    @QAFTestStep
    @Then("^Verify Interest Rate format under Balance Block Section of Mortgage Account$")
    public void verifyInterestRateFormatOfMortgageAccount() throws Exception{
        overviewPage.verifyInterestRateFormatOfMortgageAccount();
    }

    @QAFTestStep
    @Then("^Verify Your total mortgage payment accordion of Mortgage Account$")
    public void verifyYourTotalMortgagePaymentAccordion() throws Exception{
        overviewPage.verifyYourTotalMortgagePaymentAccordion();
    }

    @QAFTestStep
    @Then("^Verify Your interest rate accordion of Mortgage Account$")
    public void verifyYourInterestRateAccordion() throws Exception{
        overviewPage.verifyInterestRateFormatOfMortgageAccount();
        overviewPage.verifyYourInterestRateAccordion();
    }

    @QAFTestStep
    @Then("^Verify Mortgage insurance accordion of Mortgage Account$")
    public void verifyMortgageInsuranceAccordion() throws Exception{
        overviewPage.verifyMortgageInsuranceAccordion();
    }

    @QAFTestStep
    @Then("^Verify Additional info accordion of Mortgage Account$")
    public void verifyAdditionalInfoAccordion() throws Exception{
        overviewPage.verifyAdditionalInfoAccordion();
    }

    @QAFTestStep
    @Then("^Verify Additional info accordion of Mortgage Account when Updated Amortization Date is not available$")
    public void verifyAdditionalInfoAccordionWhenUpdatedAmortizationFieldIsNotAvailable() throws Exception{
        overviewPage.verifyAdditionalInfoAccordionWhenUpdatedAmortizationFieldIsNotAvailable();
    }

    @QAFTestStep
    @Then("^Verify Your total mortgage payment accordion of Mortgage Account with property tax and insurance data$")
    public void verifyYourTotalMortgagePaymentAccordionWithPropertyTaxAndInsurance() throws Exception{
        overviewPage.verifyYourTotalMortgagePaymentAccordionWithPropertyTaxAndInsurance();
    }

    @QAFTestStep
    @Then("^Verify Your interest rate accordion of Mortgage Account with BMO Prime Rate$")
    public void verifyYourInterestRateAccordionWithBMOPrimeRate() throws Exception{
        overviewPage.verifyYourInterestRateAccordionWithBMOPrimeRate();
    }

    @QAFTestStep
    @Then("^Verify Mortgage insurance accordion of Mortgage Account with Joint Life Insurance$")
    public void verifyYourMortgageInsuranceAccordionWithJointLifeInsurance() throws Exception{
        overviewPage.verifyYourMortgageInsuranceAccordionWithJointLifeInsurance();
    }

    @QAFTestStep
    @Then("^Verify Addition info accordion of Mortgage Account with Mortgage cash account balance field$")
    public void verifyAdditionalInfoAccordionWithMortgageCashAccountBalance() throws Exception{
        overviewPage.verifyAdditionalInfoAccordionWithMortgageCashAccountBalance();
    }

    @QAFTestStep
    @Then("^Verify Your interest rate accordion of Mortgage Account with Rate buy down field$")
    public void verifyYourInterestRateAccordionWithRateBuyDown() throws Exception{
        overviewPage.verifyYourInterestRateAccordionWithRateBuyDown();
    }

    @QAFTestStep
    @Then("^Verify Footer text on Overview page of Mortgage Account$")
    public void verifyFooterTextOnMortgageAccountDetailsPage() throws Exception{
        overviewPage.verifyFooterTextOnMortgageAccountDetailsPage();
    }

    @QAFTestStep
    @When("^User Click on Transaction Link to Initiate Dispute a Charge$")
    public void userClickOnTransactionLinkToDisputeCharge() throws Exception {
        overviewPage.clickOnTransactionLinkToDisputeCharge();
    }

    @QAFTestStep
    @When("^User Click on Payments Tab on Mortgage Details page$")
    public void clickPaymentsTabOfMortgageAccount() throws Exception {
        Logger.logStep("User Click on Payments Tab");
        overviewPage.clickPaymentsTabOfMortgageAccount();
    }

    @QAFTestStep
    @When("^Verify All Labels and Values of Skipped Payments section under Payments tab$")
    public void verifyLabelAndValueOfSkippedPayments() throws Exception {
        Logger.logStep("user verifying the Labels and Values of Skipped Payments");
        overviewPage.verifyLabelAndValueOfSkippedPayments();
    }

    @QAFTestStep
    @When("^Verify All Labels and Values of Mortgage Payments section under Payments tab$")
    public void verifyLabelAndValueOfMortgagePayments() throws Exception {
        Logger.logStep("user verifying the Labels and Values of Mortgage Payments");
        overviewPage.verifyLabelAndValueOfMortgagePayments();
    }

    @QAFTestStep
    @When("^User Click on Annual Summary Tab on Mortgage Details page$")
    public void clickAnnualSummaryTabOfMortgageAccount() throws Exception {
        Logger.logStep("User Click on Annual Summary Tab");
        overviewPage.clickAnnualSummaryTabOfMortgageAccount();
    }

    @QAFTestStep
    @When("^User Click on Property Tax Account Tab on Mortgage Details page$")
    public void clickPropertyTaxAccountTab() throws Exception {
        Logger.logStep("User Click on Property Tax Account Tab");
        overviewPage.clickPropertyTaxAccountTab();
    }

    @QAFTestStep
    @When("^Verify Credit limit field is not visible when limit is empty$")
    public void verifyEmptyCreditLimitInBalanceBlock() throws Exception {
        Logger.logStep("Check credit limit field when empty");
        overviewPage.verifyEmptyCreditLimitInBalanceBlock();
    }

    @QAFTestStep
    @When("^Verify and click on Bill Payment link on overview page$")
    public void verifyClickOnBillPaymentLinkOnOverview() throws Exception {
        Logger.logStep("Verify and click on Bill Payment link on overview page");
        overviewPage.verifyAndClickOnBillPaymentLink();
    }

    @QAFTestStep
    @When("^Verify and click on E-Transfer link on overview page$")
    public void verifyClickOnETransferLinkOnOverview() throws Exception {
        Logger.logStep("Verify and click on E-Transfer link on overview page");
        overviewPage.verifyAndClickOnETransferLink();
    }

    @QAFTestStep
    @When("^Verify and click on Transfers link on overview page$")
    public void verifyClickOnTransfersLinkOnOverview() throws Exception {
        Logger.logStep("Verify and click on Transfers link on overview page");
        overviewPage.verifyAndClickOnAccountTransfersLink();
    }

    @QAFTestStep
    @And("^Click on Personal Loan Plan Account$")
    public void clickOnPersonalLoanPlanAccount() throws Exception {
        Logger.logStep("Click on personal loan plan account");
        overviewPage.clickOnPersonalLoanPlanAccount();
    }

    @QAFTestStep
    @Then("^Verify Rewards Points on Account Details Page$")
    public void isRewardPoint() throws Exception {
        Logger.logStep("Verify Rewards Points on Account Details Page");
        overviewPage.isRewardPoint();
    }
    @QAFTestStep
    @Then("^User Click on Statements Tab on Account Details$")
    public void clickOnStatementsTabLendingAccount() throws Exception {
        overviewPage.clickOnStatementsTabLendingAccount();
    }

    @QAFTestStep
    @Then("^Verify Transaction Table on Lending Account Overview Screen$")
    public void verifyTransactionTableLendingAccount() throws Exception {
        overviewPage.verifyTransactionTableLendingAccount();
    }

    @QAFTestStep
    @When("Verify Filter button options Overview Page")
    public void verifyFilterButtonOverviewPage() throws Exception {
        overviewPage.verifyFilterButtonOverviewPage();
    }
}

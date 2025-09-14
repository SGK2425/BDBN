/**
 * Account Summary steps to be used by feature files / scripts to be defined in here. Created by Roland Castelino - 10th March 2020
 */
package com.quantum.steps.ui.accountSummary;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.LeftRail;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class AccountSummarySteps extends PageObject_Base {

    /**
     * Wait for Account Summary screen tto load
     *
     * @throws Exception - Exception
     */
    @QAFTestStep
    @When("Wait For Account Summary Screen to Load")
    public void waitForAccountsSummaryScreenToLoad() throws Exception {
        Logger.logStep("Wait for Account Summary screen to load");
        accountSummary.waitForAccountsSummaryScreenToLoad();
        accountSummary.getProfileName();
    }

    @QAFTestStep
    @Then("^Verify Greeting Message on Account Summary Page$")
    public void verifyGreetingMessage() throws Exception {
        Logger.logStep("Verifying the greeting message on Account Summary screen");
        accountSummary.verifyGreetingMessage();
    }

    @QAFTestStep
    @Then("^Verify Disclaimer For Investment Cash Account on Account Summary Page$")
    public void verifyDisclaimerForInvestmentCashAccount() throws Exception {
        Logger.logStep("Verifying the disclaimer message heading on Account Summary screen for Investment Cash Accounts");
        accountSummary.getHeadingOfDisclaimerForInvestmentCashAccount();
        Logger.logStep("Verifying the disclaimer message on Account Summary screen for Investment Cash Accounts");
        accountSummary.getDisclaimerForInvestmentCashAccount();
    }

    /**
     * Click on Account Type Credit Card
     *
     * @throws Exception - Exception
     */
    @QAFTestStep
    @Then("^User Click on Account Type Credit Card$")
    public void clickAccountTypeCreditCard() throws Exception {
        Logger.logStep(String.format("User will scroll and click on '%s' on Account Summary Page",
                getLast4Characters(AutomationData.getLinkedCardNumberToClick())));
        accountSummary.clickOnLinkedCardToSelect();
        experienceDialog.closeExperienceDialog();
    }

    /**
     * Click on Account Type Credit Card
     *
     * @throws Exception - Exception
     */
    @QAFTestStep
    @Then("^User Click on First Mastercard$")
    public void clickOnFirstMasterCard() throws Exception {
        String firstMasterCard = AutomationData.getFirstMasterCard();
        Logger.logStep(String.format("User will scroll and click on '%s' on Left Rail",
                getLast4Characters(firstMasterCard)));
        LeftRail lr = new LeftRail(GlobalsWeb.leftRail, GlobalsWeb.leftRailGroup, GlobalsWeb.leftRailItems,
                GlobalsWeb.showLessDropDown, GlobalsWeb.showMoreDropDown);
        lr.clickLeftItemByText(AutomationData.WAIT_TIME_20S, getLast4Characters(firstMasterCard));
    }

    @QAFTestStep
    @Then("^Verify Overpaid Indicator on Account Summary Page$")
    public void verifyOverPaidIndicator() throws Exception {
        Logger.logStep("Verifying the Overpaid Indicator on Account Summary screen");
        accountSummary.verifyOverPaidIndicator();
    }

    @QAFTestStep
    @Then("^Verify Overpaid Indicator on Account Summary Page for Credit Card$")
    public void verifyOverPaidIndicatorForCreditCardByContainText() throws Exception {
        Logger.logStep("Verifying the Overpaid Indicator on Account Summary screen for Credit Card Mastercard");
        accountSummary.verifyOverPaidIndicatorForCreditCardByContainText();
    }

    @QAFTestStep
    @Then("^Verify Overpaid Indicator on Account Summary Page for Loan and Mortgage$")
    public void verifyOverPaidIndicatorForLoanAndMortgageByContainText() throws Exception {
        Logger.logStep("Verifying the Overpaid Indicator on Account Summary screen for Loan and Mortgage account");
        accountSummary.verifyOverPaidIndicatorForLoanAndMortgageByContainText();
    }

    @QAFTestStep
    @Then("^Verify Overpaid Indicator on Account Summary Page for Loans and Credit cards category$")
    public void verifyOverPaidIndicatorForLoansAndCreditCardsContainText() throws Exception {
        Logger.logStep("Verifying the Overpaid Indicator on Account Summary screen for Loans and Credit cards category");
        accountSummary.verifyOverPaidIndicatorForLoansAndCreditCardsContainText();
    }

    @QAFTestStep
    @Then("^Verify Overdrawn Format on Account Summary Page for Bank Account$")
    public void verifyOverDrawnForBankAccount() throws Exception {
        Logger.logStep("Verifying the Overdrawn format on Account Summary screen for Bank Accounts");
        accountSummary.verifyOverDrawnForBankAccount();
    }

    @QAFTestStep
    @Then("^Verify Bank Accounts Overarcing Category on Account Summary Page$")
    public void verifyBankAccountsCategory() throws Exception {
        Logger.logStep("Verifying the Overarcing Category for Bank Accounts on Account Summary Page");
        accountSummary.verifyBankAccountsCategory();
    }

    @QAFTestStep
    @Then("^Verify Credit Cards Overarcing Category on Account Summary Page$")
    public void verifyCreditCardsCategory() throws Exception {
        Logger.logStep("Verifying the Overarcing Category for Credit Cards on Account Summary Page");
        accountSummary.verifyCreditCardsCategory();
    }

    @QAFTestStep
    @Then("^Verify Loans & Mortgages Overarcing Category on Account Summary Page$")
    public void verifyLoansAndMortgagesCategory() throws Exception {
        Logger.logStep("Verifying the Overarcing Category for Loans & Mortgages on Account Summary Page");
        accountSummary.verifyLoansAndMortgagesCategory();
    }

    @QAFTestStep
    @Then("^Verify Loans & Credit cards Overarcing Category on Account Summary Page$")
    public void verifyLoansAndCreditCardsCategory() throws Exception {
        Logger.logStep("Verifying the Overarcing Category for Loans & Mortgages on SB Account Summary Page");
        accountSummary.verifyLoansAndCreditCardsCategory();
    }

    @QAFTestStep
    @Then("^Verify Investments Overarcing Category on Account Summary Page$")
    public void verifyInvestmentsCategory() throws Exception {
        Logger.logStep("Verifying the Overarcing Category for Investments on Account Summary Page");
        accountSummary.verifyInvestmentsCategory();
    }

    @QAFTestStep
    @Then("^Verify Headerlabel of Total Balance on Account Summary Page for Bank Accounts$")
    public void verifyBankAccountsHeaderLabelForTotalBalance() throws Exception {
        Logger.logStep("Verifying header label for Total Balance on Account Summary Page for Bank Accounts");
        accountSummary.verifyBankAccountsHeaderLabelForTotalBalance();
    }

    @QAFTestStep
    @Then("^Verify Headerlabel of Total Balance on Account Summary Page for Loans & credit cards$")
    public void verifyLoansCCHeaderLabelForTotalBalance() throws Exception {
        Logger.logStep("Verifying header label for Total Balance on Account Summary Page for Bank Accounts");
        accountSummary.verifyLoansCCHeaderLabelForTotalBalance();
    }

    @QAFTestStep
    @Then("^Verify Headerlabel of Total Balance on Account Summary Page for Credit Cards$")
    public void verifyCreditCardsHeaderLabelForTotalBalance() throws Exception {
        Logger.logStep("Verifying header label for Total Balance on Account Summary Page for Credit Cards");
        accountSummary.verifyCreditCardsHeaderLabelForTotalBalance();
    }

    @QAFTestStep
    @Then("^Verify Headerlabel of Total Balance on Account Summary Page for Loans & Mortgages$")
    public void verifyLoansAndMortgagesHeaderLabelForTotalBalance() throws Exception {
        Logger.logStep("Verifying header label for Total Balance on Account Summary Page for Loans & Mortgages");
        accountSummary.verifyLoansAndMortgagesHeaderLabelForTotalBalance();
    }

    @QAFTestStep
    @Then("^Verify Headerlabel of Total Balance on Account Summary Page for Investments$")
    public void verifyInvestmentsHeaderLabelForTotalBalance() throws Exception {
        Logger.logStep("Verifying header label for Total Balance on Account Summary Page for Investments");
        accountSummary.verifyInvestmentsHeaderLabelForTotalBalance();
    }

    @QAFTestStep
    @Then("^Verify Non-Registered Investments Sub-Category on Account Summary Page for Investments$")
    public void verifyNonRegisteredInvestmentsSubCategory() throws Exception {
        Logger.logStep("Verify Non-Registered Investments Sub-Category on Account Summary Page for Investments");
        accountSummary.verifyNonRegisteredInvestmentsSubCategory();
    }

    @QAFTestStep
    @Then("^Verify BMO SmartFolio Sub-Category on Account Summary Page for Investments$")
    public void verifyBmoSmartFolioSubCategory() throws Exception {
        Logger.logStep("Verify BMO SmartFolio Sub-Category on Account Summary Page for Investments");
        accountSummary.verifyBmoSmartFolioSubCategory();
    }

    @QAFTestStep
    @Then("^Verify BMO NesbittBurns Sub-Category on Account Summary Page for Investments$")
    public void verifyBmoNesbittBurnsSubCategory() throws Exception {
        Logger.logStep("Verify BMO NesbittBurns Sub-Category on Account Summary Page for Investments");
        accountSummary.verifyBmoNesbittBurnsSubCategory();
    }

    @QAFTestStep
    @Then("^Verify BMO InvestorLine Sub-Category on Account Summary Page for Investments$")
    public void verifyBmoInvestorLineSubCategory() throws Exception {
        Logger.logStep("Verify BMO InvestorLine Sub-Category on Account Summary Page for Investments");
        accountSummary.verifyBmoInvestorLineSubCategory();
    }

    @QAFTestStep
    @Then("^Verify BMO PrivateBanking Sub-Category on Account Summary Page for Investments$")
    public void verifyBmoPrivateBankingSubCategory() throws Exception {
        Logger.logStep("Verify BMO PrivateBanking Sub-Category on Account Summary Page for Investments");
        accountSummary.verifyBmoPrivateBankingSubCategory();
    }

    @QAFTestStep
    @Then("^Verify Balance as of Date on Account Summary Page for Loans and Mortgages$")
    public void verifyAsOfDateForLoansAndMortgages() throws Exception {
        Logger.logStep("Verify Balance as of Date on Account Summary Page for Loans and Mortgages");
        accountSummary.verifyAsOfDateForLoansAndMortgages();
    }


    @QAFTestStep
    @Then("^Verify Balance as of Date on Account Summary Page for Investments$")
    public void verifyAsOfDateForInvestments() throws Exception {
        Logger.logStep("Verify Balance as of Date on Account Summary Page for Investments");
        accountSummary.verifyAsOfDateForInvestments();
    }

    @QAFTestStep
    @Then("^Verify USD Accounts on Account Summary Page for Bank Accounts and Compare with Header$")
    public void verifyUSDAccountsForBankAccounts() throws Exception {
        Logger.logStep("Verify Balance as of Date on Account Summary Page for Investments");
        accountSummary.verifyUSDAccountsForBankAccounts();
    }

    @QAFTestStep
    @Then("^Verify Apply For A Line Of Credit link on Account Summary$")
    public void verifyApplyForALineOfCreditLink() throws Exception {
        Logger.logStep("Verify link by link text 'Apply For A Line Of Credit' on Account Summary Page");
        accountSummary.verifyApplyForALineOfCreditLink();
    }

    @QAFTestStep
    @Then("^Verify Get Pre-Approved For A Mortgage link on Account Summary$")
    public void verifyGetPreApprovedForAMortgageLink() throws Exception {
        Logger.logStep("Verify link by link text 'Get Pre-Approved For A Mortgage' on Account Summary Page");
        accountSummary.verifyGetPreApprovedForAMortgageLink();
    }

    @QAFTestStep
    @Then("^Click and Verify BMO Private Banking link and Navigation on Account Summary$")
    public void clickAndVerifyBMOPrivateBankingAccountNavigation() throws Exception {
        Logger.logStep("Click and Verify navigated link for BMO Private Banking on Account Summary Page");
        accountSummary.clickAndVerifyBMOPrivateBankingAccountNavigation();
    }

    @QAFTestStep
    @Then("^Verify CAD Currency should not appear for Accounts on Account Summary$")
    public void getListOfAccountsAndVerifyCADCurrency() throws Exception {
        Logger.logStep("Get All Accounts and verify CAD Currency should not appear on Account Summary Page");
        accountSummary.getListOfAccountsAndVerifyCADCurrency();
    }

    @QAFTestStep
    @Then("^Verify Account Number contains 4 digit only on Account Summary$")
    public void getAccountNumberAndVerifyFourDigit() throws Exception {
        Logger.logStep("Get All the Accounts and verify account number to have 4 digit only on Account Summary Page");
        accountSummary.getAccountNumberAndVerifyFourDigit();
    }

    @QAFTestStep
    @Then("^Verify Overpaid text in Credit Cards category balance total on Account Summary$")
    public void verifyOverpaidTextForCreditCardsInTotalBalance() throws Exception {
        Logger.logStep("Verify the word 'Overpaid' in my category balance total for Credit Cards on Account Summary Page");
        accountSummary.verifyOverpaidTextForCreditCardsInTotalBalance();
    }

    @QAFTestStep
    @Then("^Verify Overpaid text in Loans and Mortgages category balance total on Account Summary$")
    public void verifyOverpaidTextForLoansAndMortgagesInTotalBalance() throws Exception {
        Logger.logStep("Verify the word 'Overpaid' in my category balance total for Loans & Mortgages on Account Summary Page");
        accountSummary.verifyOverpaidTextForLoansAndMortgagesInTotalBalance();
    }

    @QAFTestStep
    @Then("^User Click on linked card to select on Account Summary Page$")
    public void userClickOnMasterCard2OnAccountSummary() throws Exception {
        Logger.logStep(String.format("User will scroll and click on '%s' on Account Summary Page", getLast4Characters(AutomationData.getLinkedCardNumberToClick())));
        accountSummary.clickOnLinkedCardToSelect();
        accountDetails.waitForAccountsDetailsScreenToLoad();
    }

    @QAFTestStep
    @Then("^Verify Amount format for Credit Card on Account Summary$")
    public void getAndVerifyAmountFormatForCreditCards() throws Exception {
        Logger.logStep("Get and Verify Amount format for Credit Card on Account Summary Page");
        accountSummary.getAndVerifyAmountFormatForCreditCards();
    }

    @QAFTestStep
    @Then("^Verify Amount format for Bank Accounts on Account Summary$")
    public void getAndVerifyAmountFormatForBankAccounts() throws Exception {
        Logger.logStep("Get and Verify Amount format for Bank Accounts on Account Summary Page");
        accountSummary.getAndVerifyAmountFormatForBankAccounts();
    }

    @QAFTestStep
    @Then("^Verify Amount format for Lending Accounts on Account Summary$")
    public void getAndVerifyAmountFormatForLendingAccounts() throws Exception {
        Logger.logStep("Get and Verify Amount format for Lending Accounts on Account Summary Page");
        accountSummary.getAndVerifyAmountFormatForLendingAccounts();
    }

    @QAFTestStep
    @Then("^Verify Amount format for Investment Accounts on Account Summary$")
    public void getAndVerifyAmountFormatForInvestmentAccounts() throws Exception {
        Logger.logStep("Get and Verify Amount format for Investment Accounts on Account Summary Page");
        accountSummary.getAndVerifyAmountFormatForInvestmentAccounts();
    }

    @QAFTestStep
    @Then("^Verify each Credit Card is clickable on Account Summary$")
    public void clickAndVerifyAccountDetailPageByAccountType() throws Exception {
        Logger.logStep("Click and Verify each Credit card is a clickable on Account Summary and verify user landed on to Account Details page");
        accountSummary.clickAndVerifyAccountDetailPageByAccountType();
    }

    /**
     * User Click on Account Type Bank Account
     *
     * @throws Exception - Exception
     */
    @QAFTestStep
    @Then("^User Click on Account Type Bank Account$")
    public void clickAccountTypeBankAccount() throws Exception {
        Logger.logStep("User Click on Account Type Bank Account");
        accountSummary.clickAccountTypeBankAccount();
    }

    @QAFTestStep
    @When("^Click on Chequing Account by Last 4 Digit$")
    public void clickChequingAccountByLast4Digit() throws Exception {
        accountSummary.clickChequingAccountByLast4Digit();
    }

    @QAFTestStep
    @When("^Click on Primary Chequing Account by Last 4 Digit$")
    public void clickPrimaryChequingAccountByLast4Digit() throws Exception {
        accountSummary.clickPrimaryChequingAccountByLast4Digit();
    }

    @QAFTestStep
    @When("^Click on USD Chequing Account by Last 4 Digit$")
    public void clickUSDChequingAccountByLast4Digit() throws Exception {
        accountSummary.clickUSDChequingAccountByLast4Digit();
    }

    @QAFTestStep
    @When("^Click on Premium Rate Saving Account by Last 4 Digit$")
    public void clickPremiumRateSavingAccountByLast4Digit() throws Exception {
        accountSummary.clickPremiumRateSavingAccountByLast4Digit();
    }

    @QAFTestStep
    @Then("^User Click on Linked Mortgage Account to Select on Account Summary Page$")
    public void userClickLinkedMortgageAccountOnAccountSummaryPage() throws Exception {
        Logger.logStep(String.format("User will scroll and click on '%s' on Account Summary Page", getLast4Characters(AutomationData.getLinkedMortgageAccountToClick())));
        accountSummary.clickLinkedMortgageAccount();
    }

    @QAFTestStep
    @Then("^User Click on BMO InvestorLine Account to Select on Account Summary Page$")
    public void getBMOInvestorLineAccountToClick() throws Exception {
        Logger.logStep(String.format("User will scroll and click on '%s' on Account Summary Page", getLast4Characters(AutomationData.getBMOInvestorLineAccount())));
        accountSummary.clickLinkedBMOInvestorLineAccount();
    }

    @QAFTestStep
    @Then("^User Click on BMO InvestorLine Account with Update password to Select on Account Summary Page$")
    public void getBMOInvestorLineAccountWithUpdatePwdToClick() throws Exception {
        Logger.logStep(String.format("User will scroll and click on '%s' on Account Summary Page", getLast4Characters(AutomationData.getBMOInvestorLineAccountWithUpdatePWD())));
        accountSummary.clickBMOInvestorLineWithUpdatePwdAccount();
    }

    @QAFTestStep
    @Then("^User Click on BMO SmartFolio Account to Select on Account Summary Page$")
    public void getBMOSmartFolioAccountToClick() throws Exception {
        Logger.logStep(String.format("User will scroll and click on '%s' on Account Summary Page", getLast4Characters(AutomationData.getBMOSmartFolio())));
        accountSummary.clickBMOSmartFolioAccount();
    }

    @QAFTestStep
    @Then("^User Click on BMO SmartFolio Account with Update password on Account Summary Page$")
    public void getBMOSmartFolioAccountWithPasswordPwdToClick() throws Exception {
        Logger.logStep(String.format("User will scroll and click on '%s' on Account Summary Page", getLast4Characters(AutomationData.getBMOSmartFolioWithUpdatePwd())));
        accountSummary.clickBMOSmartFolioWithUpdatePwdAccount();
    }

    @QAFTestStep
    @Then("^User Click on BMO NesbittBurns Account to Select on Account Summary Page$")
    public void getBMONesbittBurnsAccountToClick() throws Exception {
        Logger.logStep(String.format("User will scroll and click on '%s' on Account Summary Page", getLast4Characters(AutomationData.getBMONesbittBurns())));
        accountSummary.clickBMONesbittBurnsAccount();
    }

    @QAFTestStep
    @Then("^User Click on BMO NesbittBurns Account with Update password to Select on Account Summary Page$")
    public void getBMONesbittBurnsAccountWithUpdatePwdToClick() throws Exception {
        Logger.logStep(String.format("User will scroll and click on '%s' on Account Summary Page", getLast4Characters(AutomationData.getBMONesbittBurnsWithUpdatePwd())));
        accountSummary.clickBMONesbittBurnsWithUpdatePwdAccount();
    }

    @QAFTestStep
    @When("^User Click on Invest in TFSA Link on Account Summary Page$")
    public void userClickOnInvestInTFSALinkOnAccountSummaryPage() throws Exception {
        Logger.logStep("User Click on Invest in TFSA Link on Account Summary Page");
        accountSummary.clickInvestInTFSALink();
    }

    @QAFTestStep
    @When("^User Click on Purchase an RRSP Link on Account Summary Page$")
    public void userClickOnPurchaseAnRRSPLinkOnAccountSummaryPage() throws Exception {
        Logger.logStep("User Click on Purchase an RRSP Link on Account Summary Page");
        accountSummary.clickPurchaseAnRRSPLink();
    }

    @QAFTestStep
    @When("^User Click on Purchase GIC Link on Account Summary Page$")
    public void userClickOnPurchaseGICLinkOnAccountSummaryPage() throws Exception {
        Logger.logStep("User Click on Purchase GIC Link on Account Summary Page");
        accountSummary.clickPurchaseGICLink();
    }

    @QAFTestStep
    @When("^Verify show more accounts link on Left Navigation on Account Summary Page$")
    public void verifyShowMoreAccount() throws Exception {
        Logger.logStep("Verify show more account link when 4 or less accounts");
        accountSummary.verifyShowMoreAccount();
    }

    @QAFTestStep
    @When("^Verify Smartfolio Locked accounts on Account Summary Page$")
    public void verifySmartFolioLockedAcc() throws Exception {
        Logger.logStep("Verify smartFolio locked account on account summary");
        accountSummary.verifySmartFolioLockedAcc();
    }

    @QAFTestStep
    @When("^Verify BMO Investorline Locked accounts on Account Summary Page$")
    public void verifyBMOInvestorLineLockedAcc() throws Exception {
        Logger.logStep("Verify BMO Investorline locked account on account summary");
        accountSummary.verifyBMOInvestorLineLockedAcc();
    }

    @QAFTestStep
    @When("^Verify Open New Bank Account Link on Account Summary$")
    public void verifyOpenNewBankAccountLink() throws Exception {
        Logger.logStep("Verify Open New Bank Account Link on Account Summary");
        accountSummary.verifyOpenNewBankAccountLink();
    }

    @QAFTestStep
    @When("^Verify Apply New Credit Card Link on Account Summary$")
    public void verifyApplyNewCreditCardLink() throws Exception {
        Logger.logStep("Verify Apply New Credit Card Link on Account Summary");
        accountSummary.verifyApplyNewCreditCardLink();
    }

    @QAFTestStep
    @Then("^User Click on Bank account with enabled Bill Payment link on Account Summary Page$")
    public void userClickOnBillPaymentEnableBankAccountOnAccountSummary() throws Exception {
        Logger.logStep("User Click on Bank account with enabled Bill Payment link on Account Summary Page");
        accountSummary.clickOnAllowedBillPaymentBankAccountByLast4Digit();
    }

    @QAFTestStep
    @Then("^User Click on Bank account with enabled E-Transfer link on Account Summary Page$")
    public void userClickOnETransferEnableBankAccountOnAccountSummary() throws Exception {
        Logger.logStep("User Click on Bank account with enabled E-Transfer link on Account Summary Page");
        accountSummary.clickOnAllowedETransferBankAccountByLast4Digit();
    }

    @QAFTestStep
    @Then("^User Click on Bank account with enabled Account Transfer link on Account Summary Page$")
    public void userClickOnAccountTransfersEnableBankAccountOnAccountSummary() throws Exception {
        Logger.logStep("User Click on Bank account with enabled Account Transfer link on Account Summary Page");
        accountSummary.clickOnAllowedAccountTransferBankAccountByLast4Digit();
    }

    @QAFTestStep
    @When("User click on Bank Services")
    public void clickBankServices() throws Exception {
        Logger.logStep("User click on Bank Services");
        accountSummary.clickBankingServices();
    }

    @QAFTestStep
    @When("Verify Investment Account Status - Locked")
    public void verifyLockedInvestmentAccountStatus() throws Exception {
        Logger.logStep("Verify Locked Account Status on Account summary page for Investment accounts");
        accountSummary.verifyLockedInvestmentAccountStatus();
    }

    @QAFTestStep
    @When("Verify Investment Account Status - Unavailable")
    public void verifyUnavailableInvestmentAccountStatus() throws Exception {
        Logger.logStep("Verify Unavailable Account Status on Account summary page for Investment accounts");
        accountSummary.verifyUnavailableInvestmentAccountStatus();
    }

    @QAFTestStep
    @Then("^User Select Account NoInQ$")
    public void userSelectAccountNoInQ() throws Exception {
        Logger.logStep("Click on account NOINQ");
        accountSummary.userSelectAccountNoInQ();
    }

    @QAFTestStep
    @When("^User Select Account NoStmnt$")
    public void userSelectAccountNoStmnt() throws Exception {
        Logger.logStep("Click on account NOSTMNT");
        accountSummary.userSelectAccountNoStmnt();
    }

    @QAFTestStep
    @Then("^Verify Insight Notification Banner$")
    public void verifyInsightNotificationBanner() throws Exception {
        Logger.logStep("Verify Insight Notification Banner");
        accountSummary.verifyInsightNotificationBanner();
    }

    @QAFTestStep
    @Then("^Verify Savings Goal Box$")
    public void verifySavingGoalsBox() throws Exception {
        Logger.logStep("Verify Savings Goal Box");
        accountSummary.verifySavingGoalsBox();
    }

    @QAFTestStep
    @Then("^Verify Insight Box$")
    public void verifyInsightBox() throws Exception {
        Logger.logStep("Verify Insight Box");
        accountSummary.verifyInsightBox();
    }

    @QAFTestStep
    @Then("^Verify Quick Links Heading exists on Account Summary$")
    public void isQuickLinksOnAccountSummary() throws Exception {
        accountSummary.isQuickLinksOnAccountSummary();
    }

    @QAFTestStep
    @Then("^Go to CC account with transaction for filter$")
    public void goToCCAccountWithFilter() throws Exception {
        accountSummary.clickOnCCAccountWithTransactions();
    }

    @QAFTestStep
    @Then("^Go to BA account with transactions$")
    public void goToBAAccountWithFilter() throws Exception {
        accountSummary.clickOnBankAccountWithTransactions();
    }

    @QAFTestStep
    @Then("^Go to CC empty account$")
    public void goToCCEmptyAccount() throws Exception {
        accountSummary.clickOnCCAccountWithNoTransactions();
    }

    @QAFTestStep
    @Then("^Go to Lending account with transactions$")
    public void navigateToLendingAccountWithTransactions() throws Exception {
        accountSummary.clickOnPersonalLOCAccountWithTransactions();
    }

    @QAFTestStep
    @Then("^Go to BA empty account$")
    public void goToBAEmptyAccount() throws Exception{
        accountSummary.clickOnBAAccountWithNoTransactions();
    }

    @QAFTestStep
    @Then("^Verify Investment Account links on Account Summary page$")
    public void verifyInvestmentAccountOnAccountSummary() throws Exception {
        accountSummary.verifyInvestmentAccountOnAccountSummary();
    }
    @QAFTestStep
    @And("^Verify Investment Account Status - UpdatePassword$")
    public void verifyInvestmentAccountStatusUpdatePassword() throws Exception {
        accountSummary.verifyUpdatePasswordInvestmentAccountStatus();
    }
    @QAFTestStep
    @Then("^Verify Investment SubCategory Disclaimer and Balance$")
    public void verifyInvestmentSubCategoryDisclaimerAndBalance() throws Exception {
        accountSummary.verifyInvestmentSubCategoryDisclaimerAndBalance();
    }

    @QAFTestStep
    @And("^Click on Quick Links - Account Transfer$")
    public void clickOnAccountTransferQuickLinks() throws Exception {
        accountSummary.clickAccountTransferOnQuickLinks();
    }
    @QAFTestStep
    @Then("^Verify the BMO SmartFolio, NesbittBurns and InvestorLine Sub-Category Account$")
    public void verifyTheBmoSmartfolioOrNesbittBurnsorInvestorLineSubCategoryAccount() throws Exception {
        accountSummary.verifyTheBmoSmartfolioOrNesbittBurnsorInvestorLineSubCategoryAccount();
    }

    @QAFTestStep
    @Then("^Verify Open An Account Link on Account Summary for Small Business$")
    public void verifySBOpenNewBankAccountLink() throws Exception {
        Logger.logStep("Verifying Open An Account Link on Account Summary");
        accountSummary.verifySmallBusinessOpenAnAccountLink();
    }

    @QAFTestStep
    @Then("^Verify Apply for a Credit card Link on Account Summary for Small Business$")
    public void verifySBApplyForCreditcardLink() throws Exception {
        Logger.logStep("Verifying Apply for a Credit card Link on Account Summary");
        accountSummary.verifySmallBusinessApplyForCreditcardLink();
    }

    @QAFTestStep
    @Then("^Verify Apply for a Line of Credit Link on Account Summary for Small Business$")
    public void verifySBApplyForLineOfCreditLink() throws Exception {
        Logger.logStep("Verifying Apply for a Line of Credit Link on Account Summary");
        accountSummary.verifySmallBusinessApplyForLineOfCreditLink();
    }

    @QAFTestStep
    @Then("^Verify No accounts displayed under Loans and Creditcards$")
    public void verifyLoansAndCreditCardsAccountNotDisplayed() throws Exception {
        Logger.logStep("Verifying Accounts not displayed under Loans and Credit cards on Account Summary");
        accountSummary.verifyNoAccountsOnLoansAndCreditCardsCategory();
    }

    @QAFTestStep
    @Then("^Verify all Investment Accounts subcategories on Account Summary Page$")
    public void verifyAllInvestmentAccountBanner() throws Exception {
        Logger.logStep("Verify all Investment Accounts subcategories on Account Summary Page");
        accountSummary.verifyAllInvestmentAccounts();
  }

    @QAFTestStep
    @And("^Click on Quick Links - Bill Payments$")
    public void clickOnBillPaymentsQuickLinks() throws Exception {
        accountSummary.clickOnBillPaymentsQuickLink();
    }

    @QAFTestStep
    @And("^Click on Quick Links - Interac e-Transfer$")
    public void clickOnETransferQuickLinks() throws Exception {
        accountSummary.clickOnETransferQuickLink();
    }

    @QAFTestStep
    @And("^Check for Total Balance Header label in Bank Accounts category$")
    public void checkTheTotalBalanceHeaderForBankAccounts() throws Exception {
        accountSummary.checkTheTotalBalanceHdrForBankAccounts();
    }

    @QAFTestStep
    @And("^Check for Total Balance Header label in Loans & Credit cards category$")
    public void checkTheTotalBalanceHeaderForLoansAndCC() throws Exception {
        accountSummary.checkTheTotalBalanceHeaderForLoansAndCC();
    }
    @QAFTestStep
    @Then("^Verify the Credit Accounts on Account Summary Page$")
    public void verifyCreditCardsAccounts() throws Exception {
        accountSummary.verifyCreditCardsAccounts();
    }

    @QAFTestStep
    @Then("Verify Print button is displayed on Account Summary Page")
    public void verifyPrintButtonAccSumm() throws Exception {
        Logger.logStep("Verify Print button is displayed on Account Summary Page");
        accountSummary.verifyPrintButtonAccSumm();
    }
    @QAFTestStep
    @When("^Account Summary - Click on Credit Card used to Login$")
    public void clickSingleSignOnAcctByLast4Digit() throws Exception {
        accountSummary.clickSingleSignOnAccount();
    }

    @QAFTestStep
    @When("^Account Summary - Click on First Mortgage account$")
    public void clickOnMortgageAccount() throws Exception {
        Logger.logStep("Account Summary - Click on First Mortgage account");
        accountSummary.clickLinkedMortgageAccountBasedOnPartialText(getLast4Characters(AutomationData.getFirstMortgageAccount()));
    }

}

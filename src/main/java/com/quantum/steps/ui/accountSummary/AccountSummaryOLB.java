/**
 * Account Summary olb methods to be defined in here. Created by Roland Castelino - 10th March 2020
 */
package com.quantum.steps.ui.accountSummary;

import com.quantum.steps.Logger;
import org.openqa.selenium.By;

public class AccountSummaryOLB extends AccountSummaryBase {

    private static String accountSummaryTitleID = "menuMyAccounts";
    private static String profileNameID = "userName";

    @Override
    public void waitForAccountsSummaryScreenToLoad() throws Exception {
        waitForElementToLoadByID(accountSummaryTitleID);
    }

    @Override
    public String getProfileName() throws Exception {
        Logger.logAction("Getting customer's profile name from Accounts summery page");
        String profileName = getElementTextByID(profileNameID).replace("Hello", "").trim();
        Logger.logComment(String.format("Profile Name of the customer is: %s", profileName));
        return profileName;
        // This method will update to used the AutoDeposit object in future.
    }

    @Override
    public void verifyGreetingMessage() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public String getGreetingMessage() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void getHeadingOfDisclaimerForInvestmentCashAccount() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void getDisclaimerForInvestmentCashAccount() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void scrollToElementByContainText(String expectedText) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickAccountTypeCreditCard() throws Exception {
        throw new Exception("clickAccountTypeCreditCard() Not yet implemented for OLB");
    }

    @Override
    public void verifyOverPaidIndicator() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyOverPaidIndicatorForCreditCardByContainText() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyOverPaidIndicatorForLoanAndMortgageByContainText() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyOverDrawnForBankAccount() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyTextByLocatorAndExpectedText(By expectedLoc, String expectedText) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyBankAccountsCategory() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyCreditCardsCategory() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyLoansAndMortgagesCategory() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyInvestmentsCategory() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyBankAccountsHeaderLabelForTotalBalance() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyCreditCardsHeaderLabelForTotalBalance() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyLoansAndMortgagesHeaderLabelForTotalBalance() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyInvestmentsHeaderLabelForTotalBalance() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyNonRegisteredInvestmentsSubCategory() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyBmoSmartFolioSubCategory() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyBmoNesbittBurnsSubCategory() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyBmoInvestorLineSubCategory() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyBmoPrivateBankingSubCategory() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void getListAndVerifyBalanceAsOfDate(By expectedLoc, String expectedText) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyAsOfDateForLoansAndMortgages() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyAsOfDateForInvestments() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void getListAndVerifyUSDAccounts(By expectedLoc, By expectedAccountCategory, By expectedHeaderLevel, String expectedText) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyUSDAccountsForBankAccounts() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyApplyForALineOfCreditLink() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyGetPreApprovedForAMortgageLink() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickAndVerifyBMOPrivateBankingAccountNavigation() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void getListOfAccountsAndVerifyCADCurrency() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void getAccountNumberAndVerifyFourDigit() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyOverpaidTextForCreditCardsInTotalBalance() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyOverpaidTextForLoansAndMortgagesInTotalBalance() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickOnLinkedCardToSelect() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void getAndVerifyAmountFormatForCreditCards() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void getAndVerifyAmountFormatForBankAccounts() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void getAndVerifyAmountFormatForLendingAccounts() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void getAndVerifyAmountFormatForInvestmentAccounts() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickAccountTypeMasterCard() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickAccountTypeVisa() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickAccountTypeDinersClub() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void goToAccountSummaryScreen() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickAndVerifyAccountDetailPageByAccountType() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickAccountTypeBankAccount() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickPremiumRateSavingAccountByLast4Digit() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickPrimaryChequingAccountByLast4Digit() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickChequingAccountByLast4Digit() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickUSDChequingAccountByLast4Digit() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickLinkedMortgageAccount() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickInvestInTFSALink() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickPurchaseAnRRSPLink() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickPurchaseGICLink() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickOnLinkedInvestorAccount(String accountPartialText) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyShowMoreAccount() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyInvestmentLockedAccount(By expectedLoc, String expectedText) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifySmartFolioLockedAcc() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyBMOInvestorLineLockedAcc() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyOpenNewBankAccountLink() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyApplyNewCreditCardLink() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void closeLMEModalCloseButton() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickOnAllowedBillPaymentBankAccountByLast4Digit() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickOnAllowedETransferBankAccountByLast4Digit() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickOnAllowedAccountTransferBankAccountByLast4Digit() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickBankingServices() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyLockedInvestmentAccountStatus() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyUnavailableInvestmentAccountStatus() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void userSelectAccountNoInQ() throws Exception {
        throw new Exception("Not yet implemented");
    }

    @Override
    public void userSelectAccountNoStmnt() throws Exception {
        throw new Exception("Not yet implemented");
    }

    @Override
    public void verifyInsightNotificationBanner() throws Exception {
        throw new Exception("Not yet implemented");
    }

    @Override
    public void verifySavingGoalsBox() throws Exception {
        throw new Exception("Not yet implemented");
    }

    @Override
    public void verifyInsightBox() throws Exception {
        throw new Exception("Not yet implemented");
    }

    @Override
    public void isQuickLinksOnAccountSummary() throws Exception {
        throw new Exception("Not yet implemented");
    }

    @Override
    public void verifyInvestmentAccountOnAccountSummary() throws Exception {
        throw new Exception("Not yet implemented");
    }

    @Override
    public void verifyInvestmentSubCategoryDisclaimerAndBalance() throws Exception {
        throw new Exception("Not yet implemented");
    }

    @Override
    public void clickAccountTransferOnQuickLinks() throws Exception {
        throw new Exception("Not yet implemented");
    }

    @Override
    public void verifyPrintButtonAccSumm() throws Exception {
        throw new Exception("Not yet implemented");
    }

}

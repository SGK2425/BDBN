/*
  Account Summary related common methods to be defined in here. Created by Roland Castelino - 9th March 2020
 */
package com.quantum.steps.ui.accountSummary;

import com.qmetry.qaf.automation.step.QAFTestStepProvider;
import com.quantum.interfaces.AccountSummaryInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.accountSummary.BOS_GetMyAccountSummary;
import com.quantum.steps.api.bos.entitlements.BOS_Entitlements;
import com.quantum.steps.api.bos.signIn.BOS_Authentication;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.LeftRail;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import java.math.BigDecimal;
import java.util.*;

import static com.quantum.locale.LocaleWeb.AccountSummary.*;

/**
 * @Author - Created by Roland Castelino on 18th Feb 2018
 */


@QAFTestStepProvider
public abstract class AccountSummaryBase extends PageObject_Base implements AccountSummaryInterface {

    private static final By accountSummaryContainer = By.xpath("//app-accounts");
    private static final By accountSummaryXpath = new ByChained(accountSummaryContainer, By.xpath("//app-accounts-list"));
    private static final By lmeModalCloseButton = By.id("lme-modal-close-button");
    private static final By bankAccountsContainerBy = new ByChained(accountSummaryContainer, By.xpath(".//*[starts-with(@id, 'accounts-container-BANK_ACCOUNTS')]"));
    private static final By creditCardsContainerBy = new ByChained(accountSummaryContainer, By.xpath(".//*[starts-with(@id, 'accounts-container-CREDIT_CARDS')]"));
    private static final By loanAndMortgagesContainerBy = new ByChained(accountSummaryContainer, By.xpath(".//*[starts-with(@id, 'accounts-container-LOANS_AND_MORTGAGES')]"));
    private static final By loanAndCreditCardsContainerBy = new ByChained(accountSummaryContainer, By.xpath(".//*[starts-with(@id, 'accounts-container-LOANS_AND_CREDITCARDS')]"));
    static final By investmentsContainerBy = new ByChained(accountSummaryContainer, By.xpath(".//*[starts-with(@id, 'accounts-container-INVESTMENTS')]"));
    private static final By bankServicesLink = By.xpath(String.format("//fdc-subheader-link//*[contains(text(),'%s')]", labelBankServices));//a[contains(@href,'banking-services')]");
    public static final By listOfCreditCardAccounts = new ByChained(creditCardsContainerBy, By.xpath(".//*[@class='account-row credit-cards-border linked']"));
    public static final By listOfBankAccounts = new ByChained(bankAccountsContainerBy, By.xpath(".//*[@class='fdc-card-holder']"));
    public static final By listOfAllAccounts = By.xpath("//app-accounts-list-group-item//span[contains(@class, 'account-number')]");
    public static final By getAccountCurrency = By.xpath("//app-accounts-list-group-item//div[contains(@class, 'account-row')]");
    public static final String regexAccountNumber = "[a-zA-Z0-9À-ÿ]{4}";
    public static final By accountNickNameLoc = By.xpath(".//*[starts-with(@class,'col-l ng-star-inserted')]");
    private static final By showMoreAccountLocBy = By.xpath(String.format("//app-side-nav-item//*[contains(text(),'%s')]", LocaleWeb.AccountSummary.chevronDownLabel));
    private static final By bmoInvestorLineLockedAccLoc = By.xpath("//*[@id = 'account-subcategory-container-IL']//*[contains(@class, 'alert-notification alert-warning ng-star-inserted')]");
    // Bank Account
    private static final By openNewBankAccountLinkBy = By.xpath("//app-accounts//*[starts-with(@id, 'bank-account-link-default')]//button");
    private static final By applyNewCreditCardLinkBy = By.xpath("//app-accounts//*[starts-with(@id, 'apply-new-credit-card-link-default')]//button");
    private static final By applyNewLineOfCreditLinkBy = By.xpath("//app-accounts//*[starts-with(@id, 'loan-link-default')]//button");
    // Invest in TFSA and Purchase RRSP Links
    private static final By investInTFSALinkBy = By.xpath("(//fdc-button[contains(@id, 'tfsa-link-default')]//span)[2]");
    private static final By purchaseAnRRSPLinkBy = By.xpath("(//fdc-button[contains(@id, 'rrsp-link-default')]//span)[2]");
    private static final By purchaseGICLinkBy = By.xpath("(//fdc-button[contains(@id, 'gic-link-default')]//span)[2]");
    //Locked Investment accounts
    private static final By smartFolioLockedAccLoc = By.xpath("//*[@id='account-subcategory-container-SF']//*[contains(@class, 'alert-notification alert-warning ng-star-inserted')]");
    private static final By profileName = By.xpath("//*[contains(@class, 'fdc-heading1 slate light')]//span[2]");
    private static final By accNumberBy = new ByChained(bankAccountsContainerBy, By.xpath("(.//span[contains(@class,'account-number')])[1]"));

    public static ThreadLocal<String> customerName = new ThreadLocal<>();

    /**
     * Getter & Setter for Customer Name set on Account Summary Screen
     *
     * @throws Exception
     */
    public static String getCustomerName() {
        return customerName.get();
    }

    public static void setCustomerName(String custName) {
        customerName.set(custName);
    }
    public static ThreadLocal<String> accountNumber = new ThreadLocal<>();

    private static final By accountSummaryXpathBMOLogo = By.xpath("//fdc-top-navigation//header//*[@id='hn-bmo-logo']");

    //TODO: Replace last4Digit of Account number from Data provider
    public static final By creditCardOverPaidIndicator = new ByChained(creditCardsContainerBy, By.xpath(String.format(".//*[contains(text(),'%s')]", overpaidIndicator)));
    public static final By loanAndMortgageOverPaidIndicator = new ByChained(loanAndMortgagesContainerBy, By.xpath(String.format(".//app-accounts-list-group-item//*[contains(text(),'%s')]", overpaidIndicator)));
    public static final By loansAndCreditCardsOverPaidIndicator = new ByChained(loanAndCreditCardsContainerBy, By.xpath(String.format(".//*[contains(text(),'%s')]", overpaidIndicator)));
    public static final By bankAccountsOverarchingCategory = new ByChained(bankAccountsContainerBy, By.xpath(String.format(".//*[contains(text(), '%s')]", bankAccountsoverarchingCategory)));
    public static final By creditCardsOverarchingCategory = new ByChained(creditCardsContainerBy, By.xpath(String.format(".//*[contains(text(), '%s')]", creditCardsoverarchingCategory)));
    public static final By loanAndMortgagesOverarchingCategory = new ByChained(loanAndMortgagesContainerBy, By.xpath(String.format(".//*[contains(text(), '%s')]", loanAndMortgagesoverarchingCategory)));
    public static final By investmentAccountsOverarchingCategory = new ByChained(investmentsContainerBy, By.xpath(String.format(".//*[contains(text(), '%s')]", investmentsoverarchingCategory)));
    public static final By loansAndCreditcardsOverarchingCategory = new ByChained(loanAndCreditCardsContainerBy, By.xpath(String.format(".//*[contains(text(), '%s')]", loanAndCreditCardsoverarchingCategory)));
    public static final By bankAccountsHeaderLabelForTotalBalance = new ByChained(bankAccountsContainerBy, By.xpath("(.//div)[1]"));
    public static final By loansAndCreditCardsHeaderLabelforTotalBalance = new ByChained(loanAndCreditCardsContainerBy, By.xpath("(.//div)[1]"));
    public static final By creditCardsHeaderLabelForTotalBalance = new ByChained(creditCardsContainerBy, By.xpath("(.//div)[1]"));
    public static final By loansAndMortgagesHeaderLabelForTotalBalance = new ByChained(loanAndMortgagesContainerBy, By.xpath("(.//div)[1]"));
    public static final By investmentsHeaderLabelForTotalBalance = new ByChained(investmentsContainerBy, By.xpath("(.//div)[1]"));
    public static final By nonRegisteredInvestmentsSubCategory = new ByChained(investmentsContainerBy, By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.AccountSummary.nonRegisteredInvestmentsSubCategory)));
    public static final By nonRegisteredInvestmentSubCategoryContainerLoc = By.id("accounts-subcategory-container-NON_REGISTERED_INVESTMENT");
    public static final By bmoSmartFolioSubCategory = new ByChained(investmentsContainerBy, By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.AccountSummary.bmoSmartFolioSubCategory)));
    public static final By bmoSmartFolioSubCategoryContainerLoc = By.id("account-subcategory-container-SF");
    public static final By bmoNesbittBurnsSubCategory = new ByChained(investmentsContainerBy, By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.AccountSummary.bmoNesbittBurnsSubCategory)));
    public static final By bmoNesbittBurnsSubCategoryContainerLoc = By.id("account-subcategory-container-NB");
    public static final By bmoInvestorLineSubCategory = new ByChained(investmentsContainerBy, By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.AccountSummary.bmoInvestorLineSubCategory)));
    public static final By bmoInvestorLineSubCategoryContainerLoc = By.id("account-subcategory-container-IL");
    public static final By bmoPrivateBankingSubCategory = new ByChained(investmentsContainerBy, By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.AccountSummary.bmoPrivateBankingSubCategory)));
    public static final By bmoPrivateBankingSubCategoryContainerLoc = By.id("account-subcategory-container-BHPB");
    public static final By balanceAsOfDateLoc = By.xpath(".//*[starts-with(@class,'card-account-as-of-date')]");
    public static final By balanceAsOfDateInvestmentAccountLoc = new ByChained(investmentsContainerBy, By.xpath(".//*[@class='fdc-card-holder']//*[starts-with(@class,'card-account-as-of-date')]"));
    public static final By balanceAsOfDateLoansAndMortgageAccountLoc = new ByChained(loanAndMortgagesContainerBy, By.xpath(".//*[@class='fdc-card-holder']//*[starts-with(@class,'card-account-as-of-date')]"));
    private static final By creditCardLinkBy = new ByChained(creditCardsContainerBy, By.xpath("(.//*[contains(@class,'card-account-number')])[1]"));
    public static final By linkGetPreApprovedForMortgageLoc = new ByChained(loanAndMortgagesContainerBy, By.xpath(".//*[starts-with(@id,'mortgage-link')]"));
    public static final By linkApplyForLineOfCreditLoc = new ByChained(loanAndMortgagesContainerBy, By.xpath(".//*[starts-with(@id,'loan-link-default')]"));
    public static final By privateBankingNavigation = By.xpath("//*[contains(@href,'bmoprivatebankinginvestments')]//*[contains(@class,'card-account-nickname')]");
    public static final By creditCardAmount = new ByChained(creditCardsContainerBy, By.xpath(".//span[contains(@class,'fdc-body1 slate ml')]"));
    public static final By bankAccountAmount = new ByChained(bankAccountsContainerBy, By.xpath(".//span[contains(@class,'fdc-body1 slate ml')]"));
    public static final By lendingAccountAmount = new ByChained(loanAndMortgagesContainerBy, By.xpath(".//span[contains(@class,'fdc-body1 slate ml')]"));
    public static final By investmentAccountAmount = new ByChained(investmentsContainerBy, By.xpath(".//span[contains(@class,'fdc-body1 slate ml')]"));
    public static final By loanAndCreditCardsAccountsGroup =  By.xpath("//div[@id='accounts-container-LOANS_AND_CREDITCARDS']//app-accounts-list-group-subgroup");

    //TODO: Change the creditCardLinkXpath
    private static final By creditCardMasterCard = new ByChained(creditCardsContainerBy, By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.AccountSummary.creditCardMasterCard)));
    private static final By creditCardVisaCard = new ByChained(creditCardsContainerBy, By.xpath(String.format(".//app-accounts-list-group-item//*[contains(text(),'%s')]", LocaleWeb.AccountSummary.creditCardVisaCard)));
    private static final By creditCardDinnersClubCard = new ByChained(creditCardsContainerBy, By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.AccountSummary.creditCardDinnersClubCard)));

    //Quick Links
    public static By quickLinkBoxHeader = By.xpath(String.format("//fdc-card//*[contains(text(),'%s')]", LocaleWeb.AccountSummary.quicklinksBox));
    public static By quickLinkAccountTransfersLoc = By.xpath(String.format("//fdc-card//*[contains(text(),'%s')]", LocaleWeb.AccountSummary.quickLinkAccountTransfersLoc));
    public static By quickLinkBillPaymentsLoc = By.xpath(String.format("//fdc-card//*[contains(text(),'%s')]", LocaleWeb.AccountSummary.quickLinkBillPaymentsLoc));
    public static By quickLinkInteracLoc = By.xpath(String.format("//fdc-card//*[contains(@aria-label,'%s')]", LocaleWeb.AccountSummary.quickLinkInteracLoc));
    public static By quickLinkGlobalLoc = By.xpath(String.format("//fdc-card//*[contains(@aria-label,'%s')]", LocaleWeb.AccountSummary.quickLinkGlobalLoc));
    public static By InvestInTFSALoc = By.xpath(String.format("//app-account-links//*[contains(text(),'%s')]", LocaleWeb.AccountSummary.InvestInTFSALoc));
    public static By InvestOnlineLoc = By.xpath(String.format("//app-account-links//*[contains(text(),'%s')]", LocaleWeb.AccountSummary.InvestOnlineLoc));
    public static By getRRSPLoc = By.xpath(String.format("//app-account-links//*[contains(text(),'%s')]", LocaleWeb.AccountSummary.getRRSPLoc));
    public static By getGICLoc = By.xpath(String.format("//app-account-links//*[contains(text(),'%s')]", LocaleWeb.AccountSummary.getGICLoc));

    // status codes for linked accounts in verifyCredential call
    final String sc305 = "305";
    final String sc15504 = "15504";
    final String sc2006 = "2006";
    final String sc00001 = "00001";
    final String sc15500 = "15500";
    final String sc15502 = "15502";
    final String sc400 = "-400";
    final String sc2005 = "2005";

    /**
     * Click On Bank Account By Last 4 Characters
     *
     * @param last4Chars Last 4 Chars
     * @throws Exception Exception
     */
    public void clickOnBankAccountByLast4Characters(String last4Chars) throws Exception {
        String cardPartialTxt = getLast4Characters(last4Chars);
        By accountLinkLoc = new ByChained(bankAccountsContainerBy, By.xpath(String.format(".//app-accounts-list-group-item//*[contains(text(),'%s')]", cardPartialTxt)));
        WebElement accountLink = findElementBy(accountLinkLoc);
        scrollToElement(accountLink);
        waitForAnElementPresenceToBeLocatedBy(accountLinkLoc, AutomationData.WAIT_TIME_20S);
        waitForElementToLoadBy(accountLinkLoc, AutomationData.WAIT_TIME_20S);
        if (accountLink.isEnabled()) {
            accountLink.click();
        } else {
            Logger.logWarning(String.format("Tile '%s' is not enabled and cannot be clicked", cardPartialTxt));
            Assert.fail(String.format("Tile '%s' is not enabled and cannot be clicked", cardPartialTxt));
        }
    }

    /**
     * Click On Bank Account By Last 4 Characters
     *
     * @param last4Chars Last 4 Chars
     * @throws Exception Exception
     */
    public void clickOnMortgageAccountByLast4Characters(String last4Chars) throws Exception {
        String cardPartialTxt = getLast4Characters(last4Chars);
        By accountLinkLoc = new ByChained(loanAndMortgagesContainerBy, By.xpath(String.format(".//app-accounts-list-group-item//*[contains(text(),'%s')]", cardPartialTxt)));
        WebElement accountLink = findElementBy(accountLinkLoc);
        scrollToElement(accountLink);
        waitForAnElementPresenceToBeLocatedBy(accountLinkLoc, AutomationData.WAIT_TIME_20S);
        waitForElementToLoadBy(accountLinkLoc, AutomationData.WAIT_TIME_20S);
        if (accountLink.isEnabled()) {
            accountLink.click();
        } else {
            Logger.logWarning(String.format("Tile '%s' is not enabled and cannot be clicked", cardPartialTxt));
            Assert.fail(String.format("Tile '%s' is not enabled and cannot be clicked", cardPartialTxt));
        }
    }

    /**
     * Select Account In Account Summary
     *
     * @param accountNumber - Account number to select in Account Summary
     * @throws Exception Exception
     */
    public void selectAccountInAccountSummary(String accountNumber) throws Exception {
        Logger.logAction(String.format("Selecting account ending with: '%s' from Account Summary screen", accountNumber));
        scrollAndSelectTextByName(accountNumber);
        transactionList.waitForTransactionListScreenToLoad();
        loginScreen.setAccountType(loginScreen.getLoginCardNumber());
    }

    @Override
    public void clickLinkedBMOInvestorLineAccount() throws Exception {
        String cardPartialTxt = getLast4Characters(AutomationData.getBMOInvestorLineAccount());
        String statusCode = BOS_Authentication.getStatusCode(cardPartialTxt);
        if (Arrays.asList(sc305, sc15504, sc2006).contains(statusCode)) {
            Logger.logWarning("Investment account - BMO InvestorLine - Test data has changed");
            Assert.fail(String.format("Wrong Status Code: '%s' Investment account(s) - BMO InvestorLine - Test data has changed", statusCode));
        } else {
            clickOnLinkedInvestorAccount(cardPartialTxt);
        }
    }

    @Override
    public void waitForAccountsSummaryScreenToLoad() throws Exception {
        //BDBN-3308 is fixed and code cleaned up.
        try {
            waitForElementToLoadBy(accountSummaryXpath, false, AutomationData.WAIT_TIME_60S);
            closeLMEModalCloseButton();
        } catch (Exception ex) {
            if (osfiPrompt.isOSFIPromptExist()) {
                throw new Exception("OSFI Prompt Exist");
            } else {
                // need to throw back the exception so can reset password
                Logger.logWarning("No OSFI prompt");
                ex.printStackTrace();
                throw ex;
            }
        }
    }

    @Override
    public void closeLMEModalCloseButton() throws Exception {
        if (isElementExistsOnScreenBy(lmeModalCloseButton,AutomationData.WAIT_TIME_5S)) findElementBy(lmeModalCloseButton).click();
        else Logger.logComment("LME Modal is not available");
    }

    @Override
    public void clickBMOInvestorLineWithUpdatePwdAccount() throws Exception {
        String cardPartialTxt = getLast4Characters(AutomationData.getBMOInvestorLineAccountWithUpdatePWD());
        String statusCode = BOS_Authentication.getStatusCode(cardPartialTxt);
        if (sc2006.contains(statusCode)) {
            clickOnLinkedInvestorAccount(cardPartialTxt);
        } else {
            Logger.logWarning("Investment account - BMO InvestorLine - Test data has changed");
            Assert.fail(String.format("Wrong Status Code: '%s' Update Password Investment account(s) - BMO InvestorLine - Test data has changed", statusCode));
        }
    }

    @Override
    public void clickBMOSmartFolioAccount() throws Exception {
        String cardPartialTxt = getLast4Characters(AutomationData.getBMOSmartFolio());
        String statusCode = BOS_Authentication.getStatusCode(cardPartialTxt);
        if (Arrays.asList(sc305, sc15504, sc2006).contains(statusCode)) {
            Logger.logWarning("Investment account - BMO SmartFolio - Test data has changed");
            Assert.fail(String.format("Wrong Status Code: '%s' Investment account(s) - BMO SmartFolio - Test data has changed", statusCode));
        } else {
            clickOnLinkedInvestorAccount(cardPartialTxt);
        }
    }

    @Override
    public void clickBMOSmartFolioWithUpdatePwdAccount() throws Exception {
        String cardPartialTxt = getLast4Characters(AutomationData.getBMOSmartFolioWithUpdatePwd());
        String statusCode = BOS_Authentication.getStatusCode(cardPartialTxt);
        if (sc2006.contains(statusCode)) {
            clickOnLinkedInvestorAccount(cardPartialTxt);
        } else {
            Logger.logWarning("Investment account - BMO SmartFolio - Test data has changed");
            Assert.fail(String.format("Wrong Status Code: '%s' Update Password Investment account(s) - BMO SmartFolio - Test data has changed", statusCode));
        }
    }

    @Override
    public void clickBMONesbittBurnsAccount() throws Exception {
        String cardPartialTxt = getLast4Characters(AutomationData.getBMONesbittBurns());
        String statusCode = BOS_Authentication.getStatusCode(cardPartialTxt);
        if (Arrays.asList(sc305, sc15504, sc2006).contains(statusCode)) {
            Logger.logWarning("Investment account - BMO Nesbitt Burns - Test data has changed");
            Assert.fail(String.format("Wrong Status Code: '%s' Investment account(s) - BMO Nesbitt Burns - Test data has changed", statusCode));
        } else {
            clickOnLinkedInvestorAccount(cardPartialTxt);
        }
    }

    @Override
    public void clickBMONesbittBurnsWithUpdatePwdAccount() throws Exception {
        String cardPartialTxt = getLast4Characters(AutomationData.getBMONesbittBurnsWithUpdatePwd());
        String statusCode = BOS_Authentication.getStatusCode(cardPartialTxt);
        if (sc2006.contains(statusCode)) {
            clickOnLinkedInvestorAccount(cardPartialTxt);
        } else {
            Logger.logWarning("Investment account - BMO Nesbitt Burns - Test data has changed");
            Assert.fail(String.format("Wrong Status Code: '%s' Update Password Investment account(s) - BMO Nesbitt Burns - Test data has changed", statusCode));
        }
    }

    @Override
    public void userSelectAccountNoStmnt() throws Exception {
        String cardPartialTxt = getLast4Characters(AutomationData.getOtherAccount3());
        WebElement noSTMNTAccount = findElementBy(By.xpath(String.format("//*[@id='accounts-container-BANK_ACCOUNTS']//*[contains(text(),'%s')]", cardPartialTxt)));
        noSTMNTAccount.click();
    }

    @Override
    public void userSelectAccountNoInQ() throws Exception {
        String cardPartialTxt = getLast4Characters(AutomationData.getOtherAccount());
        WebElement noINQAccount = findElementBy(By.xpath(String.format("//*[@id='accounts-container-BANK_ACCOUNTS']//*[contains(text(),'%s')]", cardPartialTxt)));
        noINQAccount.click();
    }

    @Override
    public void clickBankingServices() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(bankServicesLink, AutomationData.WAIT_TIME_10S);
        findElementBy(bankServicesLink).click();
    }

    @Override
    public void clickOnAllowedBillPaymentBankAccountByLast4Digit() throws Exception {
        String bankAccount = BOS_Entitlements.getAcctNumberBasedOnAccountTypeAndKey(BOS_Entitlements.AccountType.bankAccounts, BOS_Base.Key.allowBillPaymentsMakePaymentAsFromAccount, true);
        Assert.assertNotNull(bankAccount, "Bank account with Bill Payment enabled not seen, check the data again");
        clickOnBankAccountByLast4Characters(bankAccount);
    }

    @Override
    public void clickOnAllowedETransferBankAccountByLast4Digit() throws Exception {
        String bankAccount = BOS_Entitlements.getAcctNumberBasedOnAccountTypeAndKey(BOS_Entitlements.AccountType.bankAccounts, BOS_Base.Key.allowInteracETransfersSendMoneyAsFromAccount, true);
        Assert.assertNotNull(bankAccount, "Bank account with ETransfer enabled not seen, check the data again");
        clickOnBankAccountByLast4Characters(bankAccount);
    }

    @Override
    public void clickOnAllowedAccountTransferBankAccountByLast4Digit() throws Exception {
        String bankAccount = BOS_Entitlements.getAcctNumberBasedIndex(BOS_Entitlements.AccountType.bankAccounts, 0);
        Assert.assertNotNull(bankAccount, "Bank account with Account Transfers not seen, check the data again");
        clickOnBankAccountByLast4Characters(bankAccount);
    }

    @Override
    public void verifyBMOInvestorLineLockedAcc() throws Exception {
        verifyInvestmentLockedAccount(bmoInvestorLineLockedAccLoc, bmoInvestorLineLockedText.replaceAll("\\s+", "").trim());
    }

    @Override
    public void verifyOpenNewBankAccountLink() throws Exception {
        waitForElementToPresentAndDisplayed(openNewBankAccountLinkBy, AutomationData.WAIT_TIME_30S);
        verifyLinkNavigation(openNewBankAccountLinkBy, openNewBankAccountLink, AutomationData.WAIT_TIME_4_MS);
    }

    @Override
    public void verifyApplyNewCreditCardLink() throws Exception {
        waitForElementToPresentAndDisplayed(applyNewCreditCardLinkBy, AutomationData.WAIT_TIME_20S);
        verifyLinkNavigation(applyNewCreditCardLinkBy, applyNewCreditCardLink, AutomationData.WAIT_TIME_4_MS);
    }

    @Override
    public void clickPurchaseGICLink() throws Exception {
        waitForElementToLoadBy(purchaseGICLinkBy, false, AutomationData.WAIT_TIME_5S);
        common.scrollAndClickElement(purchaseGICLinkBy);
    }

    @Override
    public void verifyShowMoreAccount() throws Exception {
        if (isElementExistsOnScreenBy(showMoreAccountLocBy, AutomationData.WAIT_TIME_5S)) {
            Assert.fail("Show More link is visible when user has 4 or less accounts or Check the testdata");
        }
    }

    @Override
    public void verifyInvestmentLockedAccount(By expectedLoc, String expectedText) throws Exception {
        Logger.logAction("Verify Investment Locked Accounts on Account Summary page");
        List<WebElement> ls = findElementsBy(expectedLoc);
        if (ls.size() > 0) {
            Logger.logComment(String.format("One or more accounts exists on Account Summary page for specified locator '%s'", expectedLoc));
            //verifying total locked accounts in that page using the list of web elements
            for (WebElement l : ls) {
                try {
                    scrollToElement(l);
                    String actualText = l.getAttribute("innerText").replaceAll("\\s+", "").trim();
                    if (actualText.equalsIgnoreCase(expectedText)){
                        Assert.assertEquals(actualText, expectedText);
                        break;
                    }
                } catch(Exception e){
                }
            }
        } else {
            Logger.logWarning("No Investment account(s) is locked hence update the test data or locator");
            Assert.fail("No Investment account(s) is locked hence update the test data or locator");
        }
    }

    @Override
    public void verifySmartFolioLockedAcc() throws Exception {
            verifyInvestmentLockedAccount(smartFolioLockedAccLoc, smartFolioLockedText.replaceAll("\\s+", "").trim());
    }
    @Override
    public String getProfileName() throws Exception {
        String name = findElementBy(profileName).getText().trim();
        Logger.logComment(String.format("Customer name on Account Summary is: %s", name));
        setCustomerName(name);
        return getCustomerName();
    }

    @Override
    public void clickAccountTypeBankAccount() throws Exception {
        waitForElementToLoadBy(accNumberBy, false, AutomationData.WAIT_TIME_60S);
        accountNumber.set(findElementBy(accNumberBy).getText().trim());
        common.scrollAndClickElement(accNumberBy);
    }

    @Override
    public void clickInvestInTFSALink() throws Exception {
        waitForElementToLoadBy(investInTFSALinkBy, false, AutomationData.WAIT_TIME_5S);
        common.scrollAndClickElement(investInTFSALinkBy);
    }

    @Override
    public void clickPurchaseAnRRSPLink() throws Exception {
        waitForElementToLoadBy(purchaseAnRRSPLinkBy, false, AutomationData.WAIT_TIME_5S);
        common.scrollAndClickElement(purchaseAnRRSPLinkBy);
    }

    @Override
    public void verifyLockedInvestmentAccountStatus() throws Exception {
        Logger.logAction("Verifying Locked account status as per Status code");
        for (Map mStatusCode : BOS_Authentication.getAllStatusCode()) {
            if (mStatusCode != null) {
                if (BOS_GetMyAccountSummary.isProductStatusCodePasswordLocked((String) mStatusCode.get("statusCode"))) {
                    By locator = new ByChained(investmentsContainerBy, By.xpath(String.format(".//app-accounts-list-group-item//*[contains(text(),'%s')]/parent::div/parent::span/parent::div/following-sibling::div//*[contains(text(),'%s')]", mStatusCode.get("lastFourDigits"), investmentAccountLockedText)));
                    String actualText = scrollAndFindElement(locator).getText();
                    Assert.assertEquals(investmentAccountLockedText, actualText, String.format("Account text do NOT match expected '%s' and actual '%s'", investmentAccountLockedText, actualText));
                    return;
                } else {
                    Logger.logWarning("There is No Investment account with status Locked");
                }
            } else {
                Logger.logWarning("Test Data has changed: No Investment account is available");
                Assert.fail("Test Data has changed: No Investment account is available");
            }

        }
        Assert.fail("No investment account with status as Locked is present");
    }
    @Override
    public void verifyUpdatePasswordInvestmentAccountStatus() throws Exception {
        Logger.logAction("Verifying Update Password account status as per Status code");
        for (Map mStatusCode : BOS_Authentication.getAllStatusCode()) {
            if (mStatusCode != null) {
                if (BOS_GetMyAccountSummary.isProductStatusUpdatePassword((String) mStatusCode.get("statusCode"))) {
                    By locator = new ByChained(investmentsContainerBy, By.xpath(String.format(".//app-accounts-list-group-item//*[contains(text(),'%s')]/parent::div/parent::span/parent::div/following-sibling::div//*[contains(text(),'%s')]", mStatusCode.get("lastFourDigits"), investmentAccountUpdatePasswordTextXpath)));
                    String actualText = scrollAndFindElement(locator).getText();
                    Assert.assertEquals(investmentAccountUpdatePasswordText, actualText, String.format("Account text do NOT match expected '%s' and actual '%s'", investmentAccountUpdatePasswordText, actualText));
                    return;
                } else {
                   Logger.logWarning("There is No Investment account with status Update Password");
               }
                } else {
                    Logger.logWarning("Test Data has changed: No Investment account is available");
                    Assert.fail("Test Data has changed: No Investment account is available");
                }
            }
        Assert.fail("No investment account with status as UpdatePassword is present");
        }

    @Override
    public void verifyUnavailableInvestmentAccountStatus() throws Exception {
        Logger.logAction("Verifying Unavailable account status as per Status code");
        for (Map mStatusCode : BOS_Authentication.getAllStatusCode()) {
            if (mStatusCode != null) {
                if (BOS_GetMyAccountSummary.isProductStatusCodeUnavailable((String) mStatusCode.get("statusCode"))) {
                    By locator = new ByChained(investmentsContainerBy, By.xpath(String.format(".//app-accounts-list-group-item//*[contains(text(),'%s')]/parent::div/parent::span/parent::div/following-sibling::div//*[contains(text(),'%s')]", mStatusCode.get("lastFourDigits"), investmentAccountUnavailableText)));
                    String actualText = scrollAndFindElement(locator).getText();
//                    String actualText = getElementText(By.xpath(String.format(".//app-accounts-list-group-item//*[contains(text(),'%s')]/parent::span/parent::div/following-sibling::div//*[contains(text(),'%s')]", mStatusCode.get("lastFourDigits"), investmentAccountUnavailableText)));
                    Assert.assertEquals(investmentAccountUnavailableText, actualText, String.format("Account text do NOT match expected '%s' and actual '%s'", investmentAccountUnavailableText, actualText));
                    return;
                } else {
                    Logger.logWarning("There is no Investment account with status Unavailable ");
                }
            } else {
                Logger.logWarning("Test Data has changed: No Investment account is available");
                Assert.fail("Test Data has changed: No Investment account is available");
            }
        }
    }

    @Override
    public void clickLinkedMortgageAccount() throws Exception {
        String mortgageAccountPartialTxt = getLast4Characters(AutomationData.getLinkedMortgageAccountToClick());
        By mortgageAccountBy = new ByChained(loanAndMortgagesContainerBy, By.xpath(String.format(".//app-accounts-list-group-item//*[contains(text(),'%s')]", mortgageAccountPartialTxt)));
        waitForElementToPresentAndDisplayed(mortgageAccountBy, AutomationData.WAIT_TIME_20S);
        WebElement mortgageAccountLink = findElementBy(mortgageAccountBy);
        if (mortgageAccountLink.isEnabled()) {
            mortgageAccountLink.click();
        } else {
            Logger.logWarning(String.format("Tile '%s' is not enabled and cannot be clicked", mortgageAccountPartialTxt));
            Assert.fail(String.format("Tile '%s' is not enabled and cannot be clicked", mortgageAccountPartialTxt));
        }
    }

    @Override
    public void clickOnLinkedInvestorAccount(String accountPartialText) throws Exception {
        By investmentAccountLinkBy = new ByChained(investmentsContainerBy, By.xpath(String.format(".//app-accounts-list-group-item//*[contains(text(),'%s')]/ancestor::button", accountPartialText)));
        if (isElementExists(investmentAccountLinkBy, false, AutomationData.WAIT_TIME_20S)) {
            WebElement investorAccountLink = findElementBy(investmentAccountLinkBy);
            scrollToElement(investmentAccountLinkBy);
            investorAccountLink.click();
        } else {
            Logger.logWarning("No Investment account(s) found  - Test data or locator has changed");
            Assert.fail("No Investment account(s) found  - Test data or locator has changed");
        }
    }

    @Override
    public void clickPremiumRateSavingAccountByLast4Digit() throws Exception {
        clickOnBankAccountByLast4Characters(AutomationData.getPremiumRateSavingsAccount());
    }

    @Override
    public void clickPrimaryChequingAccountByLast4Digit() throws Exception {
        clickOnBankAccountByLast4Characters(AutomationData.getPrimaryChequingAccount());
    }

    @Override
    public void clickChequingAccountByLast4Digit() throws Exception {
        clickOnBankAccountByLast4Characters(AutomationData.getChequingAccount());
    }

    @Override
    public void clickUSDChequingAccountByLast4Digit() throws Exception {
        clickOnBankAccountByLast4Characters(AutomationData.getUSDChequingAccount());
    }

    @Override
    public void clickAndVerifyAccountDetailPageByAccountType() throws Exception {
        Logger.logAction("Get list of all credit cards accounts on Account Summary Page");
        List<WebElement> ls = findElementsBy(listOfCreditCardAccounts);
        if (ls.size() > 0) {
            Logger.logComment("One or more credit card accounts exists on Account Summary page");
            for (WebElement l : ls) {
                WebElement elmAccountName = l.findElement(accountNickNameLoc);
                scrollToElement(elmAccountName);
                String sAccountName = elmAccountName.getText();

                if (sAccountName.contains(LocaleWeb.AccountSummary.creditCardMasterCard)) {
                    Logger.logComment(String.format("Clicked on Credit Card name '%s' on Account Summary page", sAccountName));
                    clickAccountTypeMasterCard();
                } else if (sAccountName.contains(LocaleWeb.AccountSummary.creditCardVisaCard)) {
                    Logger.logComment(String.format("Clicked on Credit Card name '%s' on Account Summary page", sAccountName));
                    clickAccountTypeVisa();
                } else if (sAccountName.contains(LocaleWeb.AccountSummary.creditCardDinnersClubCard)) {
                    Logger.logComment(String.format("Clicked on Credit Card name '%s' on Account Summary page", sAccountName));
                    clickAccountTypeDinersClub();
                } else {
                    Logger.logComment(String.format("The '%s' is not MASTER CARD, VISA or DINNERS CLUB Card hence out of scope", sAccountName));
                    Assert.fail("Card is out of scope at this point of time");
                }
                Logger.logComment("Verifying AccountDetails screen for clicked account");
                accountDetails.waitForAccountsDetailsScreenToLoad();
                Logger.logComment("Going back to Account Summary screen");
                goToAccountSummaryScreen();
            }
        } else {
            Logger.logComment("No account(s) found on Account summary page under Credit Card section, please check Test Data or Locator");
            Assert.fail("There is no account on Account Summary page under Credit card section");
        }
    }

    @Override
    public String getGreetingMessage() throws Exception {
        Logger.logAction("Get the greeting message based on system date and time");
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar c = Calendar.getInstance();
        int timeOfDay = c.get(Calendar.HOUR_OF_DAY);
        int iDay = c.get(Calendar.DAY_OF_WEEK);
        String greeting;

        if (iDay == 6) {
            Logger.logAction("Happy Friday greeting message will be returned");
            greeting = fridayGreetingMessage;
        } else {
            if (timeOfDay >= 5 && timeOfDay < 12) {
                Logger.logAction("Morning greeting message will be returned");
                greeting = morningGreetingMessage;
            } else if (timeOfDay >= 12 && timeOfDay < 18) {
                Logger.logAction("Afternoon greeting message will be returned");
                greeting = afternoonGreetingMessage;
            } else if ((timeOfDay >= 1 && timeOfDay < 5) || (timeOfDay >= 18 && timeOfDay <= 23)) {
                Logger.logAction("Evening greeting message will be returned");
                greeting = eveningGreetingMessage;
            } else {
                Logger.logAction("Application failed to get Greeting Message");
                greeting = eveningGreetingMessage;
            }
        }

        return greeting;
    }

    @Override
    public void verifyGreetingMessage() throws Exception {
        Logger.logAction("Verifying the Greeting message on Account Summary Page");
        String message = accountSummary.getGreetingMessage();
        common.verifyTextByContainText(message);
    }

    @Override
    public void scrollToElementByContainText(String expectedText) throws Exception {
        Logger.logAction(String.format("Scrolling on Account Summary page to find Text by contain text '%s' link", expectedText));
        WebElement el = findElementBy(By.xpath("//*[contains(text(), '" + expectedText + "')]"));
        scrollToElement(el);
    }

    @Override
    public void getHeadingOfDisclaimerForInvestmentCashAccount() throws Exception {
        Logger.logAction("Get Disclaimer Heading from locale and verifying on Account Summary Page");
        accountSummary.scrollToElementByContainText(investmentCashAccountDisclaimerHeading);
        common.verifyTextByContainText(investmentCashAccountDisclaimerHeading);
    }

    @Override
    public void getDisclaimerForInvestmentCashAccount() throws Exception {
        Logger.logAction("Get Disclaimer message from locale and verifying on Account Summary Page");
        accountSummary.scrollToElementByContainText(investmentCashAccountDisclaimer);
        common.verifyTextByContainText(investmentCashAccountDisclaimer);
    }

    @Override
    public void clickAccountTypeCreditCard() throws Exception {
        WebElement creditCardCategoryContainer = findElementBy(creditCardsContainerBy);
        scrollToElement(creditCardCategoryContainer);

        WebElement creditCardLink = findElementBy(creditCardLinkBy);
        scrollToElement(creditCardLink);
        creditCardLink.click();
    }

    @Override
    public void verifyOverPaidIndicator() throws Exception {
        Logger.logAction("Verify overpaid indicator on Account Summary Page");
        accountSummary.scrollToElementByContainText(overpaidIndicator);
        common.verifyTextByContainText(overpaidIndicator);
    }

    @Override
    public void verifyOverPaidIndicatorForCreditCardByContainText() throws Exception {
        String expectedText = overpaidIndicator;
        Logger.logAction(String.format("Verify the Overpaid Indicator on Account Summary page for Credit Card/Master Card by contain text '%s' link", expectedText));
        WebElement el = findElementBy(creditCardOverPaidIndicator);
        scrollToElement(el);
        String actualText = el.getText();
        Assert.assertTrue(actualText.toLowerCase().contains(expectedText.toLowerCase()), String.format("Actual Text '%s' does not contain expected Text '%s'", actualText, expectedText));
    }

    @Override
    public void verifyOverPaidIndicatorForLoanAndMortgageByContainText() throws Exception {
        String expectedText = overpaidIndicator;
        Logger.logAction(String.format("Verify the Overpaid Indicator on Account Summary page for Loan and Mortgage Account by contain text '%s' link", expectedText));
        WebElement el = findElementBy(loanAndMortgageOverPaidIndicator);
        scrollToElement(el);
        String actualText = el.getText();
        Assert.assertTrue(actualText.toLowerCase().contains(expectedText.toLowerCase()), String.format("Actual Text '%s' does not contain expected Text '%s'", actualText, expectedText));
    }

    @Override
    public void verifyOverPaidIndicatorForLoansAndCreditCardsContainText() throws Exception {
        String expectedText = overpaidIndicator;
        if(isElementExistsOnScreenBy(loansAndCreditCardsOverPaidIndicator)){
            Logger.logAction(String.format("Verify the Overpaid Indicator on Account Summary page for Loan and Mortgage Account by contain text '%s' link", expectedText));
            scrollToElement(loansAndCreditCardsOverPaidIndicator);
            accountSummary.verifyTextByLocatorAndExpectedText(loansAndCreditCardsOverPaidIndicator, expectedText);
        } else {
            Logger.logAction("Overpaid Indicator not displayed");
        }
    }

    @Override
    public void verifyOverDrawnForBankAccount() throws Exception {
        Logger.logAction("Verify the OverDrawn format on Account Summary page for Bank Accounts link");
        List<WebElement> ls = findElementsBy(bankAccountAmount);
        if (ls.size() > 0) {
            Logger.logComment(String.format("One or more accounts exists on Account Summary page for specified locator '%s'", bankAccountAmount));
            for (WebElement l : ls) {
                scrollToElement(l);
                String sAmount = l.getText();
                if (sAmount.startsWith("-")) {
                    Logger.logComment(String.format("Amount is in negative number hence Overdrawn from Bank Account : '%s'", sAmount));
                } else {
                    Logger.logComment("Amount is not in negative number on Account Summary page");
                }
                common.validateAmountByCountry(sAmount);
            }
        } else {
            Logger.logWarning("No account(s) found on Account summary page for specified locator");
            Assert.fail();
        }
    }

    @Override
    public void getAndVerifyAmountFormatForCreditCards() throws Exception {
        Logger.logAction("Get and Verify amount format on Account Summary page for Credit Cards");
        WebElement el = findElementBy(creditCardAmount);
        scrollToElement(el);
        String sAmount = el.getText();
        common.validateAmountByCountry(sAmount);
    }

    @Override
    public void getAndVerifyAmountFormatForBankAccounts() throws Exception {
        Logger.logAction("Get and Verify amount format on Account Summary page for Bank Accounts");
        verifyAmountTotalsForGroupsOfAccounts(AutomationData.ACCT_CATEGORY.BANKACCOUNTS, bankAccountAmount, true);
    }

    @Override
    public void getAndVerifyAmountFormatForLendingAccounts() throws Exception {
        Logger.logAction("Get and Verify amount format on Account Summary page for Lending Accounts");
        verifyAmountTotalsForGroupsOfAccounts(AutomationData.ACCT_CATEGORY.LOANANDMORTGAGES, lendingAccountAmount, true);
    }

    @Override
    public void getAndVerifyAmountFormatForInvestmentAccounts() throws Exception {
        Logger.logAction("Get and Verify amount format on Account Summary page for Investment Accounts");
        verifyAmountTotalsForGroupsOfAccounts(AutomationData.ACCT_CATEGORY.INVESTMENTS, investmentAccountAmount, false);
    }

    private void verifyAmountTotalsForGroupsOfAccounts(AutomationData.ACCT_CATEGORY accountCategory, By accountTotalLocator, boolean doValueCheck) throws Exception {
        List<Map<String, String>> groupTotalList = BOS_GetMyAccountSummary.getCategoryGroupTotals(accountCategory);

        // Check for group totals not being more than 2
        int groupTotals = groupTotalList.size();
        Assert.assertTrue(groupTotals > 0 && groupTotals <= 2, String.format("Accounts '%s' should have either 1 or 2 group totals. This data has : %d", accountCategory, groupTotals));

        // Get group total elements for the account category to check if group totals have both CAD and USD
        List <WebElement> groupTotalElements = findElementsBy(accountTotalLocator);
        Assert.assertEquals(groupTotals, groupTotalElements.size(), String.format("Group totals for Accounts '%s' via API '%d', but via UI '%d'", accountCategory, groupTotals, groupTotalElements.size()));

        int index = 0;

        // Loop through each element on UI and compare summary balance and currency with UI for that group
        for (WebElement element : groupTotalElements) {
            scrollToElement(element);
            String amountUI = element.getText();
            String amountAPI = groupTotalList.get(index).get(BOS_Base.Key.summaryBalance);
            String currencyAPI = groupTotalList.get(index).get(BOS_Base.Key.currency);

            common.validateAmountByCountry(amountUI);
            Assert.assertTrue(amountUI.contains(currencyAPI), String.format("Currency via UI is '%s', but via API is '%s'", amountUI, currencyAPI));

            // If need to check value UI vs API. Sometimes value changes quick, so can be false.
            if (doValueCheck) {
                Assert.assertTrue(common.isAmountFormatMatchWithActualAmount(amountUI, new BigDecimal(amountAPI)), String.format("Amount via UI '%s' and API '%s' do NOT match", amountUI, amountAPI));
            }
            index++;
        }
    }

    @Override
    public void verifyTextByLocatorAndExpectedText(By expectedLoc, String expectedText) throws Exception {
        Logger.logAction(String.format("Verify Text by contain text '%s' link", expectedText));
        scrollToElement(expectedLoc);
        WebElement actualText = findDisplayedElementFromElementsByAndTime(expectedLoc, AutomationData.WAIT_TIME_10S);
        Assert.assertTrue(replaceNBSP(actualText.getText().toLowerCase().replaceAll("\n", "").replaceAll(" ", "")).contains(expectedText.toLowerCase().replaceAll(" ", "")), String.format("Actual Text '%s' does not contain expected Text '%s'", actualText.getText(), expectedText));
    }

    @Override
    public void verifyBankAccountsCategory() throws Exception {
        Logger.logAction("Verify the overarcing category for Bank accounts on Account Summary Page");
        verifyElementText(bankAccountsOverarchingCategory, bankAccountsoverarchingCategory, false, true);
    }

    @Override
    public void verifyCreditCardsCategory() throws Exception {
        Logger.logAction("Verify the overarcing category for Credit Cards on Account Summary Page");
        verifyElementText(creditCardsOverarchingCategory, creditCardsoverarchingCategory, false, true);
    }

    @Override
    public void verifyLoansAndMortgagesCategory() throws Exception {
        Logger.logAction("Verify the overarcing category for Loans and Mortgages on Account Summary Page");
        verifyElementText(loanAndMortgagesOverarchingCategory, loanAndMortgagesoverarchingCategory, false, true);
    }

    @Override
    public void verifyLoansAndCreditCardsCategory() throws Exception {
        Logger.logAction("Verify the overarcing category for Loans and Creditcards on SB Account Summary Page");
        verifyElementText(loansAndCreditcardsOverarchingCategory, loanAndCreditCardsoverarchingCategory, false, true);
    }

    @Override
    public void verifyInvestmentsCategory() throws Exception {
        Logger.logAction("Verify the overarcing category for Investments on Account Summary Page");
        verifyElementText(investmentAccountsOverarchingCategory, investmentsoverarchingCategory, false, true);
    }

    @Override
    public void verifyNonRegisteredInvestmentsSubCategory() throws Exception {
        Logger.logAction("Verify Non-Registered Investments Sub-Category under Investments section on Account Summary Page");
        verifyElementText(nonRegisteredInvestmentsSubCategory, LocaleWeb.AccountSummary.nonRegisteredInvestmentsSubCategory, false, true);
    }

    @Override
    public void verifyBmoSmartFolioSubCategory() throws Exception {
        Logger.logAction("Verify BMO SmartFolio Sub-Category under Investments section on Account Summary Page");
        verifyElementText(bmoSmartFolioSubCategory, LocaleWeb.AccountSummary.bmoSmartFolioSubCategory, false, true);
    }

    @Override
    public void verifyBmoNesbittBurnsSubCategory() throws Exception {
        Logger.logAction("Verify BMO Nesbitt Burns Sub-Category under Investments section on Account Summary Page");
        verifyElementText(bmoNesbittBurnsSubCategory, LocaleWeb.AccountSummary.bmoNesbittBurnsSubCategory, false, true);
    }

    @Override
    public void verifyBmoInvestorLineSubCategory() throws Exception {
        Logger.logAction("Verify BMO InvestorLine Sub-Category under Investments section on Account Summary Page");
        verifyElementText(bmoInvestorLineSubCategory, LocaleWeb.AccountSummary.bmoInvestorLineSubCategory, false, true);
    }

    @Override
    public void verifyBmoPrivateBankingSubCategory() throws Exception {
        Logger.logAction("Verify BMO Private Banking Sub-Category under Investments section on Account Summary Page");
        verifyElementText(bmoPrivateBankingSubCategory, LocaleWeb.AccountSummary.bmoPrivateBankingSubCategory, false, true);
    }

    @Override
    public void getListAndVerifyBalanceAsOfDate(By expectedLoc, String expectedText) throws Exception {
        Logger.logAction("Verify Balance As Of Date on Account Summary page");
        List<WebElement> ls = findElementsBy(expectedLoc);
        if (ls.size() > 0) {
            Logger.logAction(String.format("One or more accounts exists on Account Summary page for specified locator '%s'", expectedLoc));
            for (WebElement l : ls) {
                WebElement elmAsOfDate = l.findElement(expectedLoc);
                scrollToElement(elmAsOfDate);
                String sElm = elmAsOfDate.getText();
                System.out.println(sElm);
                if (sElm.contains(expectedText)) {
                    Logger.logAction("'As Of Date' is present on Account Summary page");
                    Assert.assertTrue(sElm.toLowerCase().contains(expectedText.toLowerCase()), String.format("Actual Text '%s' does not contain expected Text '%s'", elmAsOfDate, expectedText));
                } else {
                    Logger.logAction("One or more accounts are missing with 'As Of Date' on Account Summary page");
                    Assert.fail("One or more accounts are missing with 'As of Date' on Account summary page");
                }
            }
        } else {
            Logger.logAction("No account(s) found on Account summary page for specified locator");
        }
    }

    @Override
    public void verifyAsOfDateForLoansAndMortgages() throws Exception {
        Logger.logAction("Verify Balance As of Date under Loans and Mortgages section on Account Summary Page");
        accountSummary.getListAndVerifyBalanceAsOfDate(balanceAsOfDateLoansAndMortgageAccountLoc, balanceAsOfDate);
    }

    @Override
    public void verifyAsOfDateForInvestments() throws Exception {
        Logger.logAction("Verify Balance As of Date under Investments section on Account Summary Page");
        accountSummary.getListAndVerifyBalanceAsOfDate(balanceAsOfDateInvestmentAccountLoc, balanceAsOfDate);
    }

    @Override
    public void getListAndVerifyUSDAccounts(By expectedLoc, By expectedAccountCategory, By expectedHeaderLevel, String expectedText) throws Exception {
        Logger.logAction("Verify USD Account on Account Summary page and Check the header to contain USD Total");
        List<WebElement> ls = findElementsBy(expectedAccountCategory);
        if (ls.size() > 0) {
            Logger.logAction(String.format("One or more accounts exists on Account Summary page for specified locator '%s'", expectedAccountCategory));
            for (WebElement l : ls) {
                WebElement elmAccNickName = l.findElement(expectedLoc);
                scrollToElement(elmAccNickName);
                String sElm = elmAccNickName.getText();
                System.out.println(sElm);
                if (sElm.contains(expectedText)) {
                    Logger.logComment("'USD Account' is present on Account Summary page");
                    Assert.assertTrue(sElm.toLowerCase().contains(expectedText.toLowerCase()), String.format("Actual Text '%s' does not contain expected Text '%s'", elmAccNickName, expectedText));
                    scrollToElement(bankAccountsContainerBy);
                    verifyElementText(expectedHeaderLevel, bankAccountCurrency, false);

                } else {
                    Logger.logWarning("This is NOT a USD account");
                }
            }
        } else {
            Logger.logWarning("No account(s) found on Account summary page for specified locator");
        }
    }

    @Override
    public void verifyUSDAccountsForBankAccounts() throws Exception {
        Logger.logAction("Verify USD Account on Account Summary page and Check the header to contain USD Total");
        scrollToElement(bankAccountsContainerBy);
        accountSummary.getListAndVerifyUSDAccounts(accountNickNameLoc, listOfBankAccounts, bankAccountsHeaderLabelForTotalBalance, bankAccountCurrency);
    }

    @Override
    public void verifyApplyForALineOfCreditLink() throws Exception {
        Logger.logAction("Verify the 'Apply for A Line Of Credit Link' under Loans & Mortgages section on Account Summary Page");
        verifyElementText(linkApplyForLineOfCreditLoc, linkApplyForLineOfCredit, false, true);
    }

    @Override
    public void verifyGetPreApprovedForAMortgageLink() throws Exception {
        Logger.logAction("Verify the 'Get Pre-Approved For A Mortgage Link' under Loans & Mortgages section on Account Summary Page");
        verifyElementText(linkGetPreApprovedForMortgageLoc, linkGetPreApprovedForMortgage, false, true);
    }

    @Override
    public void clickAndVerifyBMOPrivateBankingAccountNavigation() throws Exception {
        Logger.logAction("verifying BMO Private Banking Account and Click to check navigation on Account Summary Page");
        List<WebElement> ls = findElementsBy(privateBankingNavigation);
        if (ls.size() > 0) {
            Logger.logAction("One or more accounts exists for BMO Private Banking on Account Summary page");
            for (WebElement l : ls) {
                scrollToElement(l);
                l.click();
                verifyLinkOnNewWindow(privateBankingNavigationLang);
            }
        } else {
            Logger.logWarning("No account(s) found on Account summary page for BMO Private Banking");
            Assert.fail("BMO private banking link does not exist on account summary page");
        }
    }

    @Override
    public void getListOfAccountsAndVerifyCADCurrency() throws Exception {
        Logger.logAction("Get list of all accounts and verifying CAD Currency should not display for each account on Account Summary Page");
        List<WebElement> ls = findElementsBy(getAccountCurrency);
        if (ls.size() > 0) {
            Logger.logAction("One or more accounts exists on Account Summary page");
            for (WebElement elmCurrency : ls) {
                scrollToElement(elmCurrency);
                String sCurrency = elmCurrency.getText();
                System.out.println(sCurrency);
                if (sCurrency.toLowerCase().contains("cad")) {
                    Logger.logAction("One or more account(s) contained CAD Currency on Account Summary page");
                    Assert.fail();
                } else {
                    Logger.logAction("Account(s) has not contained CAD Currency on Account Summary page");
                }
            }
        } else {
            Logger.logAction("No account(s) found on Account summary page, please check Test Data or Locator");
            Assert.fail();
        }
    }

    @Override
    public void getAccountNumberAndVerifyFourDigit() throws Exception {
        Logger.logAction("Get list of all accounts with Account Number and verifying Account number should appear with four digit without hyphen on Account Summary Page");
        List<WebElement> ls = findElementsBy(listOfAllAccounts);
        if (ls.size() > 0) {
            Logger.logAction("One or more accounts exists on Account Summary page");
            for (WebElement elmAccountNumber : ls) {
                scrollToElement(elmAccountNumber);
                String sAccountNumber = elmAccountNumber.getText();
                String sLinkedInvestmentAccount = getLast4Characters(sAccountNumber);
                boolean bAccountNumber = isPatternMatches(sAccountNumber, regexAccountNumber);
                if (bAccountNumber) {
                    Logger.logAction(String.format("Account number '%s' is four digit on Account Summary page", sAccountNumber));
                } else if (isPatternMatches(sLinkedInvestmentAccount, regexAccountNumber)) {
                    Logger.logAction(String.format("Linked Investment Account number '%s' is four digit on Account Summary page", sLinkedInvestmentAccount));
                } else {
                    Logger.logAction(String.format("Account number '%s' is not as per specifications on Account Summary page", sAccountNumber));
                    Assert.fail(String.format("Account number '%s' is not as per specifications on Account Summary page", sAccountNumber));
                }
            }
        } else {
            Logger.logAction("No account(s) found on Account summary page, please check Test Data or Locator");
            Assert.fail("No account(s) found on Account summary page, please check Test Data or Locator");
        }
    }

    @Override
    public void verifyOverpaidTextForCreditCardsInTotalBalance() throws Exception {
        Logger.logAction("Verify the word 'Overpaid' in my category balance total for Credit Cards on Account Summary Page");
        verifyElementText(creditCardsHeaderLabelForTotalBalance, overpaidIndicator, false, true);
    }

    @Override
    public void verifyOverpaidTextForLoansAndMortgagesInTotalBalance() throws Exception {
        Logger.logAction("Verify the word 'Overpaid' in my category balance total for Loans & Mortgages on Account Summary Page");
        verifyElementText(loansAndMortgagesHeaderLabelForTotalBalance, overpaidIndicator, false, true);
    }

    @Override
    public void clickOnLinkedCardToSelect() throws Exception {
        String cardPartialTxt = getLast4Characters(AutomationData.getLinkedCardNumberToClick());
        if (AutomationData.isDebitCardSB() || AutomationData.isCreditCardSB()) {
            By creditCardLinkBy = new ByChained(loanAndCreditCardsContainerBy, By.xpath(String.format(".//app-accounts-list-group-item//*[contains(text(),'%s')]", cardPartialTxt)));
            waitForElementToPresentAndDisplayed(creditCardLinkBy, AutomationData.WAIT_TIME_20S);
            WebElement creditCardLink = findElementBy(creditCardLinkBy);
            if (creditCardLink.isEnabled()) {
                creditCardLink.click();
            } else {
                Logger.logWarning(String.format("Tile '%s' is not enabled and cannot be clicked", cardPartialTxt));
                Assert.fail(String.format("Tile '%s' is not enabled and cannot be clicked", cardPartialTxt));
            }
        }
        else{
            By creditCardLinkBy = new ByChained(creditCardsContainerBy, By.xpath(String.format(".//app-accounts-list-group-item//*[contains(text(),'%s')]", cardPartialTxt)));
            waitForElementToPresentAndDisplayed(creditCardLinkBy, AutomationData.WAIT_TIME_20S);
            WebElement creditCardLink = findElementBy(creditCardLinkBy);
            if (creditCardLink.isEnabled()) {
                creditCardLink.click();
            } else {
                Logger.logWarning(String.format("Tile '%s' is not enabled and cannot be clicked", cardPartialTxt));
                Assert.fail(String.format("Tile '%s' is not enabled and cannot be clicked", cardPartialTxt));
            }
        }
    }

    @Override
    public void clickOnCreditCardToSelectBasedOnPartialText(String cardPartialTxt) throws Exception {
        By creditCardLinkBy = By.xpath(String.format("//*[starts-with(@id,'accounts-container-CREDIT_CARDS')]//app-accounts-list-group-item//*[contains(text(),'%s')]", cardPartialTxt));
        waitForElementToPresentAndDisplayed(creditCardLinkBy, AutomationData.WAIT_TIME_20S);
        WebElement creditCardLink = findElementBy(creditCardLinkBy);
        if (creditCardLink.isEnabled()) {
            creditCardLink.click();
        } else {
            Logger.logWarning(String.format("Tile '%s' is not enabled and cannot be clicked", cardPartialTxt));
            Assert.fail(String.format("Tile '%s' is not enabled and cannot be clicked", cardPartialTxt));
        }
        Logger.logComment("Experience Dialog will be verified and closed");
        experienceDialog.closeExperienceDialog();
    }


    @Override
    public void clickAccountTypeMasterCard() throws Exception {;
        String cardPartialTxt = getLast4Characters(AutomationData.getFirstMasterCard());
        WebElement masterCardLink = findElementBy(By.xpath(String.format("//*[@id='accounts-container-CREDIT_CARDS']//*[contains(text(),'%s')]", cardPartialTxt)));
        masterCardLink.click();
    }

    @Override
    public void clickAccountTypeVisa() throws Exception {
        String cardPartialTxt = getLast4Characters(AutomationData.getFirstVisaCard());
        WebElement visaCardLink = findElementBy(By.xpath(String.format("//*[@id='accounts-container-CREDIT_CARDS']//*[contains(text(),'%s')]", cardPartialTxt)));
        visaCardLink.click();
    }

    @Override
    public void clickAccountTypeDinersClub() throws Exception {
        String cardPartialTxt = getLast4Characters(AutomationData.getDinersClub());
        WebElement dinersClubLink = findElementBy(By.xpath(String.format("//*[@id='accounts-container-CREDIT_CARDS']//*[contains(text(),'%s')]", cardPartialTxt)));
        dinersClubLink.click();
    }

    @Override
    public void goToAccountSummaryScreen() throws Exception {
        subHeader.clickOnAccountsLink();
        waitForElementToLoadBy(accountSummaryXpathBMOLogo,false, AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(accountSummaryXpath, false, AutomationData.WAIT_TIME_60S);
        scrollToElement(accountSummaryXpath);
    }

    @Override
    public void clickLinkedMortgageAccountBasedOnPartialText(String mortgageAccountPartialTxt) throws Exception {
        scrollToElement(loanAndMortgagesContainerBy);
        By mortgageAccountBy = new ByChained(loanAndMortgagesContainerBy, By.xpath(String.format(".//app-accounts-list-group-item//*[contains(text(),'%s')]", mortgageAccountPartialTxt)));
        waitForElementToPresentAndDisplayed(mortgageAccountBy, AutomationData.WAIT_TIME_20S);
        WebElement mortgageAccountLink = findElementBy(mortgageAccountBy);
        if (mortgageAccountLink.isEnabled()) {
            mortgageAccountLink.click();
        } else {
            Logger.logWarning(String.format("Tile '%s' is not enabled and cannot be clicked", mortgageAccountPartialTxt));
            Assert.fail(String.format("Tile '%s' is not enabled and cannot be clicked", mortgageAccountPartialTxt));
        }
    }

    @Override
    public void clickOnCCAccountWithTransactions() throws Exception {
        accountSummary.clickOnCreditCardToSelectBasedOnPartialText(getLast4Characters(AutomationData.getFirstMasterCard()));
    }

    @Override
    public void clickOnBankAccountWithTransactions() throws Exception {
        accountSummary.clickOnBankAccountByLast4Characters(getLast4Characters(AutomationData.getChequingAccount()));
    }

    @Override
    public void clickOnCCAccountWithNoTransactions() throws Exception {
        accountSummary.clickOnCreditCardToSelectBasedOnPartialText(getLast4Characters(AutomationData.getThirdMasterCard()));
    }

    @Override
    public void clickOnPersonalLOCAccountWithTransactions() throws Exception {
        accountSummary.clickLinkedMortgageAccountBasedOnPartialText(getLast4Characters(AutomationData.getPersonalLineOfCreditAccount()));
    }

    @Override
    public void clickOnBAAccountWithNoTransactions() throws Exception {
        accountSummary.clickOnBankAccountByLast4Characters(getLast4Characters(AutomationData.getOtherAccount2()));
    }
    @Override
    public void verifyTheBmoSmartfolioOrNesbittBurnsorInvestorLineSubCategoryAccount() throws Exception {
        Logger.logAction("Verifying BMO Smartfolio and Nesbittburns Investment Accounts Banner");

        // Get BMO Smartfolio and Nesbittburns Investment Sub Categories
        List<String> subCategories = new ArrayList<>();
        subCategories.add("SF");
        subCategories.add("NB");
        subCategories.add("IL");

        SoftAssert softAssert = new SoftAssert();

        // Loop through each Sub Category
        for (String investmentAccountSubCategories : subCategories) {
            Logger.logComment(String.format("Verifying for Sub Category '%s'", investmentAccountSubCategories));

            // Get Map of all information for Sub Category.
            Map<Object, Object> subCategoryInfo = BOS_GetMyAccountSummary.getInvestmentSubCategoryInfo(investmentAccountSubCategories);

            // Get all Products from that Sub Category
            List<Map<Object, Object>> allProducts = (List<Map<Object, Object>>) subCategoryInfo.get("products");

            // Loop through each product in that sub category
            for (Map<Object, Object> product : allProducts) {
                String groupHeadTitle = (String) subCategoryInfo.get("groupHeadTitle");
                String leadAccountNumber = (String) product.get("leadAccountNumber");
                if (leadAccountNumber != null){
                    String uiAccountValue = groupHeadTitle + " - "+leadAccountNumber;
                    By headerText = new ByChained(By.xpath(String.format("//div[contains(@id,'account-subcategory-container-%s')]//app-accounts-list-group-item//*[contains(@class,'subcategory')]", investmentAccountSubCategories)));
                    String bannerText = scrollAndFindElement(headerText).getText();
                    Logger.logComment("Actual message  "+ bannerText+" And expected message "+uiAccountValue +" both is same " );
                    softAssert.assertTrue(bannerText.contains(uiAccountValue),String.format("Actual message '%s' And expected message '%s' both is same", bannerText, uiAccountValue));
                }

                String productName = (String) product.get("productName");
                String accountNumber = (String) product.get("accountNumber");
                String lastCardNum=getLast4Characters(accountNumber);
                String uiAccountValue = productName + " "+accountNumber;
                By headerText = new ByChained(By.xpath(String.format("//div[contains(@id,'account-subcategory-container-%s')]//span[contains(text(),'%s')]/ancestor::span[@class='fdc-body1 slate']", investmentAccountSubCategories,lastCardNum)));
                String bannerText = scrollAndFindElement(headerText).getText();
                softAssert.assertTrue(lastCardNum.contains(bannerText),String.format("Actual message '%s' And expected message '%s' both is same", bannerText, uiAccountValue));
            }
        }
    }

    /**
     * Verify "Open an Account" link navigation on Small Business Account Summary page
     * @throws Exception
     */
    @Override
    public void verifySmallBusinessOpenAnAccountLink() throws Exception {
        Logger.logAction("Verifying the user is navigated to Open an Account page");
        waitForElementToPresentAndDisplayed(openNewBankAccountLinkBy, AutomationData.WAIT_TIME_30S);
        verifyLinkNavigation(openNewBankAccountLinkBy, smallBusinessOpenAnAccountLink, AutomationData.WAIT_TIME_4_MS);
    }

    /**
     * Verify "Apply for a Credit card" link navigation on Small Business Account Summary page
     * @throws Exception
     */
    @Override
    public void verifySmallBusinessApplyForCreditcardLink() throws Exception {
        Logger.logAction("Verifying the user is navigated to Apply for a Credit card page");
        waitForElementToPresentAndDisplayed(applyNewCreditCardLinkBy, AutomationData.WAIT_TIME_30S);
        verifyLinkNavigation(applyNewCreditCardLinkBy, smallBusinessApplyForCreditcardLink, AutomationData.WAIT_TIME_4_MS);
    }

    /**
     * Verify "Apply for a Line of Credit" link navigation on Small Business Account Summary page
     * @throws Exception
     */
    @Override
    public void verifySmallBusinessApplyForLineOfCreditLink() throws Exception {
        Logger.logAction("Verifying the user is navigated to Apply for a Line of Credit page");
        waitForElementToPresentAndDisplayed(applyNewLineOfCreditLinkBy, AutomationData.WAIT_TIME_30S);
        verifyLinkNavigation(applyNewLineOfCreditLinkBy, smallBusinessApplyForLineOfCredit, AutomationData.WAIT_TIME_4_MS);
    }

    /**
     * Click on Master card under Loans & Credit cards section of the Account Summary for Small Business users
     * @throws Exception
     */
    @Override
    public void clickAccountTypeMasterCardSB() throws Exception {;
        Logger.logAction("Navigating to Mastercard Account Details page");
        String cardPartialTxt = getLast4Characters(AutomationData.getFirstMasterCard());
        WebElement masterCardLink = findElementBy(By.xpath(String.format("//*[@id='accounts-container-CREDIT_CARDS']//*[contains(text(),'%s')]", cardPartialTxt)));
        masterCardLink.click();
    }

    @Override
    public void verifyNoAccountsOnLoansAndCreditCardsCategory() throws Exception {
        Logger.logAction("Verifying no accounts are displayed under Loans and CreditCards of Account Summary");
        Assert.assertFalse(isElementExistsOnScreenBy(loanAndCreditCardsAccountsGroup), "No accounts displayed under Loans and Creditcards");
    }

    @Override
    public void verifyAllInvestmentAccounts() throws Exception {
        Logger.logAction("Verify all Investment Accounts on Account Summary Page");

        List<Map<Object, Object>> allSubCategories = BOS_GetMyAccountSummary.getAllInvestmentSubCategoriesInfo();

        SoftAssert softAssert = new SoftAssert();
        // Loop through each Sub Category
        for (Map<Object, Object> subCategory : allSubCategories) {
            String investmentAccountSubCategories = (String) subCategory.get("categoryName");
            Logger.logComment(String.format("Verifying for Sub Category '%s'", investmentAccountSubCategories));

            // Get Map of all information for Sub Category.
            Map<Object, Object> subCategoryInfo = BOS_GetMyAccountSummary.getInvestmentSubCategoryInfo(investmentAccountSubCategories);

            // Get all Products from that Sub Category
            List<Map<Object, Object>> allProducts = (List<Map<Object, Object>>) subCategoryInfo.get("products");

            if (allProducts != null) {
                // Loop through each product in that sub category
                float groupTotalAmount = 0;
                int productCount = 0;
                for (Map<Object, Object> product : allProducts) {

                    String groupHeadTitle = (String) subCategoryInfo.get("groupHeadTitle");
                    String leadAccountNumber = (String) product.get("leadAccountNumber");

                    if (leadAccountNumber != null) {
                        String uiAccountValue = groupHeadTitle + " - " + leadAccountNumber;
                        By headerText = new ByChained(By.xpath(String.format("//div[contains(@id,'account-subcategory-container-%s')]//app-accounts-list-group-item//*[contains(@class,'subcategory')]", investmentAccountSubCategories)));
                        String bannerText = scrollAndFindElement(headerText).getText();
                        Logger.logComment("Actual message  " + bannerText + " And expected message " + uiAccountValue + " both is same " );
                        softAssert.assertTrue(bannerText.contains(uiAccountValue),String.format("Actual message '%s' And expected message '%s' both is same", bannerText, uiAccountValue));
                    }
                    String productName = (String) product.get("productName");
                    String accountNumber = (String) product.get("accountNumber");
                    String accountBalance = (String) product.get("accountBalance");
                    Boolean flag = Character.isDigit(accountBalance.charAt(0));
                    if(flag) {
                        float productAmount = Float.parseFloat(accountBalance);
                        groupTotalAmount = groupTotalAmount + productAmount;
                        String lastCardNum = getLast4Characters(accountNumber);
                        groupTotalAmount = groupTotalAmount + productAmount;
                        String uiAccountValue = productName + " " + lastCardNum;
                        By headerText = new ByChained(By.xpath(String.format("//div[contains(@id,'account-subcategory-container-%s')]//span[contains(text(),'%s')]/ancestor::span[@class='fdc-body1 slate']", investmentAccountSubCategories, lastCardNum)));

                        if (investmentAccountSubCategories.equals("NR")) {
                            headerText = new ByChained(By.xpath(String.format("//div[contains(@id,'account-subcategory-container-NON_REGISTER')]//span[contains(text(),'%s')]/ancestor::span[@class='fdc-body1 slate']", lastCardNum)));
                        }
                        waitForElementToLoadBy(headerText,AutomationData.WAIT_TIME_30S);
                        String bannerText = scrollAndFindElement(headerText).getText();
                        softAssert.assertTrue(bannerText.contains(lastCardNum),String.format("Actual message '%s' And expected message '%s' both is same", bannerText, uiAccountValue));

                    } else {
                        Logger.logComment( investmentAccountSubCategories + " don't have balance instead of we have to " +accountBalance );
                    }
                }
                    productCount++;
                    if (allProducts.size() == productCount) {
                        Logger.logComment("Total Amount for " + investmentAccountSubCategories + " > " + groupTotalAmount);
                    }
            }
            softAssert.assertAll();
        }
    }

    @Override
    public void clickOnBillPaymentsQuickLink() throws Exception {
        Logger.logAction("Click on Bill Payments link to navigate to Bill Payment page from Account summary page");
        waitForAnElementPresenceToBeLocatedBy(quickLinkBillPaymentsLoc,AutomationData.WAIT_TIME_5S);
        clickElement(quickLinkBillPaymentsLoc);
    }

    @Override
    public void clickOnETransferQuickLink() throws Exception {
        Logger.logAction("Click on Interac e-Transfer link to navigate to Interac e-Transfer page from Account summary page");
        waitForAnElementPresenceToBeLocatedBy(quickLinkInteracLoc,AutomationData.WAIT_TIME_5S);
        clickElement(quickLinkInteracLoc);
    }

    @Override
    public void checkTheTotalBalanceHdrForBankAccounts() throws Exception {
        Logger.logAction("Getting the list of all accounts under Bank Accounts category");
        List<WebElement> ls = findElementsBy(listOfBankAccounts);
        if (ls.size() > 0) {
            if(isElementExistsOnScreenBy(bankAccountsHeaderLabelForTotalBalance)){
                Logger.logAction("Total balance header is displayed for Bank Accounts category");
            } else {
                Logger.logComment("Total balance is not displayed as there is only one Account under Bank Accounts category");
            }
        } else {
            Logger.logComment("No accounts are found under the Bank Accounts category. Please check the card");
        }
    }

    @Override
    public void checkTheTotalBalanceHeaderForLoansAndCC() throws Exception {
        Logger.logAction("Checking for the Total balance header label on Loans & Credit Cards category");
        List<WebElement> ls = findElementsBy(loanAndCreditCardsAccountsGroup);
        if(ls.size()>0){
            if(isElementExistsOnScreenBy(loansAndCreditCardsHeaderLabelforTotalBalance)){
                Logger.logComment("Total balance header label is displayed for Loans & Credit cards category.");
            } else {
                Logger.logComment("Total balance is not displayed as there is only one Account under Loans & credit cards category");
            }
        } else {
            Logger.logComment("No accounts are found under the Bank Accounts category. Please check the card");
        }
    }

    @Override
    public void verifyLoansCCHeaderLabelForTotalBalance() throws Exception {
        Logger.logAction("Verify header label of Total Balance for Loans & Credit cards on Account Summary Page");
        verifyElementText(loansAndCreditCardsHeaderLabelforTotalBalance, LocaleWeb.AccountSummary.headerLabelForTotalBalance, false, true);
    }


    @Override
    public void verifyCreditCardsAccounts() throws Exception {
        Logger.logAction("Verify the Credit Accounts on Account Summary Page");
    List<WebElement> ls = findElementsBy(By.xpath("//app-accounts//*[starts-with(@id, 'accounts-container-CREDIT_CARDS')]//app-accounts-list-group-item"));
        if (ls.size() > 0) {
        Logger.logAction("One or more accounts exists on Account Summary page");
        for (WebElement elmAccount : ls) {
            scrollToElement(elmAccount);
            String sAccount = elmAccount.getText();
            System.out.println(sAccount);
        }
    }
}
    @Override
    public void clickSingleSignOnAccount() throws Exception {
        clickOnCreditCardToSelectBasedOnPartialText(getLast4Characters(loginScreen.getLoginCardNumber()));
    }
}
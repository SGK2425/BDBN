/**
 * Make A Bill Payment steps to be used by feature files / scripts to be defined in here. Created by Vivek Gupta - 12th Oct 2021
 */
package com.quantum.steps.ui.billPayment.makeAPayment;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.billPayment.BOS_AddPayeeNonOTP;
import com.quantum.steps.api.bos.billPayment.BOS_GetBillPaymentHistory;
import com.quantum.steps.api.bos.billPayment.BOS_GetCustomerPayeeList;
import com.quantum.steps.api.bos.billPayment.BOS_InitPayBill;
import com.quantum.steps.api.bos.entitlements.BOS_Entitlements;
import com.quantum.steps.api.bos.signIn.BOS_Authentication;
import com.quantum.steps.transactions.BillPaymentTransactions;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import org.json.simple.JSONObject;

import java.time.LocalDate;
import java.util.*;

public class MakeAPaymentSteps extends PageObject_Base {

    protected static final String defaultAmount = "0.01";
    protected static final String defaultUpdatedAmount = "0.03";
    protected static final String fakeAccountNumber = "RFT135792468";
    private static final String invalidAccountNumber = "%$#*&^!";
    private static final String invalidPayeeNickName = "$TEST";
    private static final String craBillerID = "02853984";
    private static final String craFakeSIN = "187453881";
    private static final String bellOneBillerID = "21495882";
    private static final String bellOneID = "28208794ZZZ101";


    /**
     * Click on Make a Payment Tab on Bill Payments Screen
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Make a Payment Tab on Bill Payments screen")
    public void clickOnMakeAPaymentTab() throws Exception {
        makeAPayment.clickOnMakeAPaymentTab();
    }

    /**
     * Verify Additional Info Card on Make a Payment Tab
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Additional Info Card on Make a Payment Tab")
    public void verifyAdditionalInfoCardOnMakeAPayment() throws Exception {
        makeAPayment.verifyAdditionalInfoOnMakeAPaymentTab();
    }

    /**
     * Verify the List of Payees for the Customer on Make A Payment Tab
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Payees on Make a Payment Tab")
    public void verifyPayeeOnMakeAPaymentTab() throws Exception {
        makeAPayment.verifyPayeeCardOnMakeAPayment();
    }

    /**
     * Click Show More Payee
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("^Verify Payments - Show More Payees in Bill Payment$")
    public void clickShowMorePayees() throws Exception {
        makeAPayment.clickShowMorePayee();
    }

    /**
     * Verify the Add a Payee Card on Make A Payment Tab
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Add a Payee CARD on Make a Payment Tab")
    public void verifyAddAPayeeCardOnMakeAPaymentTab() throws Exception {
        makeAPayment.verifyAddAPayeeSectionOnMakeAPayment();
    }

    /**
     * Click on Add Payee Link
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Add Payee Link")
    public void clickOnAddPayeeLink() throws Exception {
        makeAPayment.clickOnAddPayeeLink();
    }

    /**
     * Verify the Recent Payments is seen in the Make A Payment Landing Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Recent Payments is seen on Bill Payments screen")
    public void verifyRecentPaymentsOnBillPaymentsScreen() throws Exception {
        makeAPayment.verifyRecentPaymentHistoryOnLandingPage();
    }

    /**
     * Verify the Payments History Loads when click on Full Payment History Link
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Payment History Table Loads when click on Full Payment History Link")
    public void verifyPaymentHistoryTableLoadsOnClickFull() throws Exception {
        makeAPayment.verifyPaymentHistPageLoadsOnClickLink();
    }

    /**
     * Select Payee on Bill Payment
     *
     * @param index - Index of the Payee to be selected
     *              throws Exception
     */
    @QAFTestStep
    @When("Select \"(.+)\" index Payee on Bill payment")
    public void selectPayeeOnBillPayment(String index) throws Exception {
        makeAPayment.selectPayeeOnBillPayment(Integer.parseInt(index));
    }

    /**
     * Check and Add "(.+)" Payees
     *
     * @param count - Count of Payees to be added
     *              throws Exception
     */
    @QAFTestStep
    @When("BOS - Check and Add \"(.+)\" Payees")
    public void bosCheckAndAddPayee(String count) throws Exception {
        List<Map> payeeList = BOS_GetCustomerPayeeList.getPayeeList();
        int expectedCount = Integer.parseInt(count);
        if (payeeList.size() < expectedCount) {
            int payeeCountToAdd = expectedCount + 1 - payeeList.size();
            Logger.logComment(String.format("'%s' Payees need to added to user", payeeCountToAdd));
            BOS_AddPayeeNonOTP.addNumberOfPayee(payeeCountToAdd);
        }
        BOS_GetCustomerPayeeList.bosGetCustomerPayeeList();
    }


    /**
     * Verify Add Payee Banner
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Newly Added Payee")
    public void verifyNewPayee() throws Exception {
        JSONObject addedPayee = payee.getAddedPayee();
        makeAPayment.verifyNewPayee(payee.getPayeeNickNameFromTransaction(addedPayee), payee.getPayeeAccountNumberFromTransaction(addedPayee), payee.getIsPayeeMaskedFromTransaction(addedPayee));
    }

    /**
     * Verify All Tabs on Bill Payments Screen are loaded
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Tabs on Bill Payments screen")
    public void verifyTabsOnBillPayment() throws Exception {
        makeAPayment.verifyForBillPaymentTabsToLoad();
    }

    /**
     * Click on Payment Activity Tab on Bill Payments Screen
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Payment Activity Tab on Bill Payments screen")
    public void clickOnPaymentActivityTab() throws Exception {
        makeAPayment.clickOnPaymentActivityTab();
    }

    /**
     * Get the List of Payees for the Customer
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Get the list of existing payees for the customer from BOS API")
    public void getListOfExistingPayee() throws Exception {
        makeAPayment.bosGetPayeeList();
    }

    /**
     * Verify Payment Activity Tab
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Payment Activity Tab")
    public void verifyPaymentActivityTab() throws Exception {
        makeAPayment.verifyPaymentActivityTab();
    }

    /**
     * User is on Payment Activity Tab Under Bill Payment Hub Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("User is on Payment Activity Tab Under Bill Payment Hub Page")
    public void userOnPaymentActivityTabBillPaymentHubPage() throws Exception {
        makeAPayment.userOnPaymentActivityTab();
    }

    /**
     * User Click on Investigate Payment Link From Payment Activity Tab Under Bill Payment Hub Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("User Click on Investigate Payment Link From Payment Activity Tab Under Bill Payment Hub Page")
    public void userClickOnInvestigatePaymentLinkFromPaymentActivityTab() throws Exception {
        makeAPayment.userClickOnInvestigatePaymentLink();
    }


    /**
     * Verify Bill Payment TakeOver is not Open and Reset Bill Payment Data Object
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Bill Payment TakeOver is not Open and reset the Data Object")
    public void verifyBillPaymentTakeNotOpenAndResetDataObj() throws Exception {
        makeAPayment.verifyBillPaymentTakeoverNotOpened();
        billPay.resetAll();
    }

    /**
     * Reset Payee Data Object
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Reset the payee Data Object")
    public void resetPayeeDataObj() throws Exception {
        payee.resetAll();
    }

    /**
     * Verify Bill Payment TakeOver is Open and from account is preselected
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Bill Payment TakeOver is Open and from account is preselected with Bill Pay from overview values")
    public void verifyBillPaymentTakeOpenAndFromAccountIsSelected() throws Exception {
        billPay.resetAll();
        String accountNumber = BOS_Entitlements.getAcctNumberBasedOnAccountTypeAndKey(BOS_Entitlements.AccountType.bankAccounts, BOS_Base.Key.allowBillPaymentsMakePaymentAsFromAccount, true);
        HashMap prodObj = BOS_Base.getAcctInfoMapForAccount(AutomationData.ACCT_CATEGORY.BANKACCOUNTS, accountNumber);
        String productName = String.format("%s %s", prodObj.get(BOS_Base.Key.productName), getLast4Characters(accountNumber));
        String accountIndex = String.valueOf(prodObj.get(BOS_Base.Key.accountIndex));
        makeAPayment.verifyBillPaymentTakeoverFromAccountPrefilled(productName, accountIndex);
    }

    /**
     * Verify Bill Payment TakeOver is Open and from account is preselected with first payment values
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Bill Payment TakeOver is Open and from account is preselected with first payment values")
    public void verifyBillPaymentTakeOpenAndFromAccountIsSameAsFirstPayment() throws Exception {
        billPay.resetAll();
        String referenceNumber = billPay.getSinglePendingConfirmationNumber();
        JSONObject transaction = billPay.getTransactionForConfirmationNumber(referenceNumber);
        String productName = billPay.getFromAccountFromTransaction(transaction);
        String accountIndex = billPay.getFromAccountIndexFromTransaction(transaction);
        makeAPayment.verifyBillPaymentTakeoverFromAccountPrefilled(productName, accountIndex);
    }


    /**
     * Select FROM Account List
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select \"(.+)\" index FROM Account on Bill Payment")
    public void selectFromAccountOnBillPayment(String index) throws Exception {
        makeAPayment.selectBankAccFromAccountOnBillPayment(Integer.parseInt(index));
    }

    /**
     * Select CREDIT CARD FROM Account List
     *
     * @param index throws Exception
     */
    @QAFTestStep
    @When("Select \"(.+)\" index Credit Card FROM Account on Bill Payment")
    public void selectCCFromAccountOnBillPayment(String index) throws Exception {
        makeAPayment.selectCCFromAccountOnBillPay(Integer.parseInt(index));
    }

    /**
     * Select LOC FROM Account List
     *
     * @param index throws Exception
     */
    @QAFTestStep
    @When("Select \"(.+)\" index LOC FROM Account on Bill Payment")
    public void selectLOCFromAccountOnBillPayment(String index) throws Exception {
        makeAPayment.selectLOCFromAccountOnBillPay(Integer.parseInt(index));
    }

    /**
     * Verify Selected Values on Bill Payment Step-2
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify values on Bill Payment Step 1 when EDIT click on STEP 2")
    public void verifySelectedValuesOnBillPayment() throws Exception {
        makeAPayment.verifyStep1OriginalValuesOnEDITClickOnStep2();
    }

    /**
     * Verify Bill Payment Date on Step 1
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Bill Payment Date on Step 1")
    public void verifyBillPaymentDateOnStep1() throws Exception {
        makeAPayment.verifyBillPaymentDateOnStep1();
    }

    /**
     * Verify Bill Payment Step-2 TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Bill Payment Step 1 TakeOver")
    public void verifyBillPaymentStep1TakeOver() throws Exception {
        makeAPayment.verifyBillPaymentStep1();
    }

    /**
     * Enter Default Bill Payment Amount on Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter Default Amount on Bill Payment")
    public void enterDefaultAmountOnBillPayment() throws Exception {
        makeAPayment.enterAmountOnBillPayment(defaultAmount);
    }

    /**
     * Select Frequency Once on Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select frequency Once on Bill Payment")
    public void selectFrequencyOnceOnBillPayment() throws Exception {
        makeAPayment.selectBillPaymentFreq(LocaleWeb.Frequency.freqOnce);
    }

    /**
     * Select Today's Transfer Date on Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select Today's Date on Bill Payment")
    public void selectTodayDateOnBillPayment() throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar calendar = Calendar.getInstance();
        LocalDate today = common.getLocalDate(calendar.getTime());
        makeAPayment.selectBillPaymentDate(today);
    }

    /**
     * Click on Primary Button on Bill Payment Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click On Bill Payment Primary Button")
    public void clickOnBillPaymentPrimaryButton() throws Exception {
        makeAPayment.clickOnTakeOverPrimaryButton();
    }

    /**
     * Click on 'All Done' Button on Bill Payment Step-3 Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on 'All Done' Button on Bill Payment Step-3 Page")
    public void clickOnAllDoneButtonOnBillPaymentStep3() throws Exception {
        makeAPayment.clickOnTakeOverPrimaryButton();
        experienceDialog.closeExperienceDialog();
        makeAPayment.addBillPaymentTransaction();
    }

    /**
     * Click on 'Make another Payment' Button on Bill Payment Step-3 Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on 'Make another Payment' Button on Bill Payment Step-3 Page")
    public void clickOnMakeAnotherPaymentButtonOnBillPaymentStep3() throws Exception {
        makeAPayment.clickOnMakeAnotherPaymentButton();
        makeAPayment.addBillPaymentTransaction();
    }

    /**
     * Verify Step 2 on Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Step 2 on Bill Payment")
    public void verifyStep2OnBillPayment() throws Exception {
        makeAPayment.verifyBillPaymentStep2();
    }

    /**
     * Verify SameDay Payment Step 3 on Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify SameDay Payment Step 3 on Bill Payment")
    public void verifySameDayPaymentStep3() throws Exception {
        experienceDialog.closeExperienceDialog();
        makeAPayment.verifySameDayBillPaymentStep3();
    }

    /**
     * Verify From Account Balance Cards Based on BOS API
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify From Account Balance Cards Based on BOS API")
    public void verifyFromAccountBalanceCardsBasedOnBOSAPI() throws Exception {
        makeAPayment.verifyAccountBalanceCardsFromAPI();
    }

    /**
     * Cancel Any Existing Bill Payment with default Amount,Once Frequency & Today's Date
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Cancel Existing Bill Payments from BOS with Once Frequency and Default Amount")
    public void cancelExistBillPaymentsOnceFreqDefaultAmountFromBOS() throws Exception {
        makeAPayment.bosCancelDefaultBillPaymentHistoryBasedOnAmt(defaultAmount);
    }

    /**
     * Cancel Existing Bill Payment created in Session in Case UI Unsuccessful
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Cancel Existing Bill Payments from BOS in case UI unsuccessful")
    public void cancelExistingBillPayUIFailedUsingBOS() throws Exception {
        makeAPayment.cancelHistoricalBillPayFromBOS();
    }

    /**
     * Select Future Transfer Date on Bill Payment Step1
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select \"(.+)\" Days Future Date on Bill payment")
    public void selectFutureDateOnBillPayment(int numberDays) throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DATE, numberDays);
        LocalDate futureDate = common.getLocalDate(calendar.getTime());
        makeAPayment.selectBillPaymentDate(futureDate);
    }


    /**
     * Enter Future Transfer Date on Bill Payment Step1
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter \"(.+)\" Days Future Date on Bill payment")
    public void enterFutureDateOnBillPayment(int numberDays) throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DATE, numberDays);
        LocalDate futureDate = common.getLocalDate(calendar.getTime());
        makeAPayment.enterValidBillPaymentDate(futureDate);
    }

    /**
     * Cancel Any Scheduled Bill Payments with default Amount for Once Frequency
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Cancel Scheduled Bill Payments from BOS with Once Frequency and Default Amount")
    public void cancelOnceDefaultBillPaymentFromBOS() throws Exception {
        makeAPayment.bosCancelScheduledDefaultBillPayment(defaultAmount, LocaleWeb.Frequency.freqOnce);
        makeAPayment.bosCancelScheduledDefaultBillPayment(defaultUpdatedAmount, LocaleWeb.Frequency.freqOnce);
    }

    /**
     * Cancel Scheduled Bill Payment created in Session in Case UI Unsuccessful
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Cancel Scheduled Bill Payments from BOS in case UI unsuccessful")
    public void cancelScheduledBillPayUIFailedUsingBOS() throws Exception {
        makeAPayment.cancelScheduledBillPayFromBOS();
    }

    /**
     * Click on Payments Activity Link
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Payment Activity Link on Details")
    public void clickOnPaymentActivityLinkOnDetails() throws Exception {
        makeAPayment.clickOnPayeeActivityLinkOnDetails();
    }


    /**
     * Cancel Any Scheduled Bill Payments with default Amount for EveryWeek Frequency
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Cancel Scheduled Bill Payments from BOS with EveryWeek Frequency and Default Amount")
    public void cancelEveryWeekDefaultBillPaymentFromBOS() throws Exception {
        makeAPayment.bosCancelScheduledDefaultBillPayment(defaultAmount, LocaleWeb.Frequency.freqEveryWeek);
        makeAPayment.bosCancelScheduledDefaultBillPayment(defaultUpdatedAmount, LocaleWeb.Frequency.freqEvery2Months);
    }

    /**
     * Select Frequency Every Week on Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select frequency Every Week on Bill Payment")
    public void selectFrequencyEveryWeekOnBillPayment() throws Exception {
        makeAPayment.selectBillPaymentFreq(LocaleWeb.Frequency.freqEveryWeek);
    }

    /**
     * Select End Date on Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select End Date Radio on Bill Payment")
    public void selectEndDateRadioOnBillPayment() throws Exception {
        makeAPayment.selectEndDateRadioButton();
    }

    /**
     * Select Future End Transfer Date on Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select \"(.+)\" Days future End Transfer Date on Bill Payment")
    public void selectFutureEndDateOnBillPayment(int numberDays) throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DATE, numberDays);
        LocalDate today = common.getLocalDate(calendar.getTime());
        makeAPayment.selectBillPaymentEndDate(today);
    }

    /**
     * Select Future End Transfer Date on Edit Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select \"(.+)\" Days future End Transfer Date on Edit Bill Payment")
    public void selectFutureEndDateOnEditBillPayment(int numberDays) throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DATE, numberDays);
        LocalDate today = common.getLocalDate(calendar.getTime());
        makeAPayment.selectBillPaymentEndDateOnEditPage(billPay.getSinglePendingConfirmationNumber(), today);
    }

    /**
     * Verify Step 3 on Bill Payment Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Recurring Bill Payment Step 3")
    public void verifyRecurringBillPaymentStep4() throws Exception {
        makeAPayment.verifyRecurringBillPaymentStep3();
    }

    /**
     * Select Frequency Every Six Months on Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select frequency Every Six Months on Bill Payment")
    public void selectFrequencyEverySixMonthsOnBillPayment() throws Exception {
        makeAPayment.selectBillPaymentFreq(LocaleWeb.Frequency.freqEvery6Months);
    }

    /**
     * Cancel Any Scheduled Bill Payments with default Amount for EverySix Months Frequency
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Cancel Scheduled Bill Payments from BOS with Every Six Months Frequency and Default Amount")
    public void cancelEverySixMonthsDefaultBillPaymentFromBOS() throws Exception {
        makeAPayment.bosCancelScheduledDefaultBillPayment(defaultAmount, LocaleWeb.Frequency.freqEvery6Months);
        makeAPayment.bosCancelScheduledDefaultBillPayment(defaultUpdatedAmount, LocaleWeb.Frequency.freqEvery3Months);
    }

    /**
     * Select Number of payments on Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select Number of Payments Radio button")
    public void selectNumberOfPayments() throws Exception {
        makeAPayment.selectNumberOfPaymentsRadioButton();
    }

    /**
     * Enter Number of Payments on Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter \"(.+)\" Number of Payments on Bill Payment")
    public void enterNumberOfPaymentsOnBillPayment(String numberOfTransfers) throws Exception {
        makeAPayment.enterNumberOfPayments(numberOfTransfers);
    }

    /**
     * Enter Number of Payments on Edit Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter \"(.+)\" Number of Payments on Edit Bill Payment")
    public void enterNumberOfPaymentsOnEditBillPayment(String numberOfTransfers) throws Exception {
        makeAPayment.enterNumberOfPaymentsOnEditPayment(billPay.getSinglePendingConfirmationNumber(), numberOfTransfers);
    }

    /**
     * Cancel Any Scheduled Bill Payments with default Amount for EveryDay Frequency
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Cancel Scheduled Bill Payments from BOS with Every Day Frequency and Default Amount")
    public void cancelEveryDayDefaultBillPaymentFromBOS() throws Exception {
        makeAPayment.bosCancelScheduledDefaultBillPayment(defaultAmount, LocaleWeb.Frequency.freqEveryDay);
        makeAPayment.bosCancelScheduledDefaultBillPayment(defaultUpdatedAmount, LocaleWeb.Frequency.freqOnceAYear);
    }

    /**
     * Select NO Ending on Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select No Ending on Bill Payments")
    public void selectNoEndingOnBillPayment() throws Exception {
        makeAPayment.selectNOEndingRadioButton();
    }

    /**
     * Select NO Ending on Edit Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select No Ending on Edit Bill Payment")
    public void selectNoEndingOnEditBillPayment() throws Exception {
        makeAPayment.selectNOEndingRadioButtonOnEditBillPayment(billPay.getSinglePendingConfirmationNumber());
    }

    /**
     * Select Frequency Every Day on Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select frequency Every Day on Bill Payment")
    public void selectFrequencyEveryDayOnBillPayment() throws Exception {
        makeAPayment.selectBillPaymentFreq(LocaleWeb.Frequency.freqEveryDay);
    }

    /**
     * Verify InLine Error for Amount
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Mandatory Bill Payment Amount Inline Error")
    public void verifyBillPaymentAmountErr() throws Exception {
        makeAPayment.verifyMandatoryAmountInLineError();
    }

    /**
     * Verify InLine Error for FROM Bill Payment Account
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Mandatory FROM Bill Payment Drop Down Inline Error")
    public void verifyFromBillPaymentDropDownErr() throws Exception {
        makeAPayment.verifyMandatoryFromAccountInLineError();
    }

    /**
     * Enter Max Amount on Bill Payment Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter Max Amount on Bill Payment")
    public void enterMaxAmountOnBillPayment() throws Exception {
        makeAPayment.enterAmountOnBillPayment("9999999999");
    }

    /**
     * Verify Max Amount InLine Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Max Amount InLine Error on Bill Payment")
    public void verifyMaxAmountErrOnBillPayment() throws Exception {
        makeAPayment.verifyMaxAmountInLineError();
    }

    /**
     * Enter More than Account Balance Amount on Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter more than account Balance Amount on Bill Payment")
    public void enterMoreThanBalanceAmountOnBillPayment() throws Exception {
        makeAPayment.enterAmountOnBillPayment("9999999");
    }

    /**
     * Verify More than Account Balance Amount InLine Error on Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify More than Account Balance Amount InLine Error on Bill Payment")
    public void verifyMoreThanAccountBalanceAmountErrOnBillPayment() throws Exception {
        makeAPayment.verifyInsufficientAccountBalanceInLineError();
    }

    /**
     * Enter 0 Amount on Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter Zero Amount on Bill Payment")
    public void enterZeroAmountOnBillPayment() throws Exception {
        makeAPayment.enterAmountOnBillPayment("0");
    }

    /**
     * Verify Zero Amount InLine Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Zero Amount InLine Error On Bill Payment")
    public void verifyZeroAmountErrOnBillPayment() throws Exception {
        makeAPayment.verifyZeroAmountInLineError();
    }

    /**
     * Verify Invalid Amount InLine Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Invalid Amount InLine Error On Bill Payment")
    public void verifyInvalidAmountErrOnBillPayment() throws Exception {
        makeAPayment.verifyInvalidAmountInLineError();
    }

    /**
     * Enter Alphanumeric Amount on Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter Alphanumeric Amount on Bill Payment")
    public void enterAlphanumericAmountOnBillPayment() throws Exception {
        makeAPayment.enterAmountOnBillPayment("ABC$");
    }

    /**
     * Verify Date Field Max/Min Values on Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Date Max and Min Field Values On Bill Payment")
    public void verifyDateMaxMinValueOnBillPayment() throws Exception {
        makeAPayment.verifyMaxMinSelectableDate();
    }

    /**
     * Clear Date Field
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Clear Date field on Bill Payment")
    public void clearDateFieldOnBillPayment() throws Exception {
        makeAPayment.clearDateField();
    }

    /**
     * Verify InLine Error for Date
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Mandatory Date Inline Error on Bill Payment")
    public void verifyDateErrOnBillPayment() throws Exception {
        makeAPayment.verifyMandatoryDateInLineError();
    }

    /**
     * Enter Alphanumeric Date on Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter Alphanumeric Payment Date on Bill Payment")
    public void enterAlphanumericDateOnBillPayment() throws Exception {
        makeAPayment.enterBillPaymentDate("ABCDEFGH");
    }

    /**
     * Enter Past Date on Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter past Payment Date on Bill Payment")
    public void enterPastDateOnBillPayment() throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DATE, -2);
        LocalDate today = common.getLocalDate(calendar.getTime());
        makeAPayment.enterBillPaymentDate(common.getDateString(today));
    }

    /**
     * Enter greater than 30 yr Payment Date on Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter greater than 30 yr Payment Date on Bill Payment")
    public void enterGreaterThan30YrPaymentDate() throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.YEAR, 30);
        calendar.add(Calendar.DATE, 1);
        LocalDate today = common.getLocalDate(calendar.getTime());
        makeAPayment.enterBillPaymentDate(common.getDateString(today));
    }

    /**
     * Enter greater than 30 yr Payment End Date on Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter greater than 30 yr Payment End Date on Bill Payment")
    public void enterGreaterThan30YrPaymentEndDate() throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.YEAR, 30);
        calendar.add(Calendar.DATE, 1);
        LocalDate today = common.getLocalDate(calendar.getTime());
        makeAPayment.enterBillPaymentEndDate(today);
    }

    /**
     * Enter Today's Date First Payment Date on Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter today on first Payment Date on Bill Payment")
    public void enterTodayFirstPaymentDateOnBillPayment() throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar calendar = Calendar.getInstance();
        LocalDate today = common.getLocalDate(calendar.getTime());
        makeAPayment.enterBillPaymentDate(common.getDateString(today));
    }

    /**
     * Verify Past Date InLine Error for payment Date
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Past Date InLine Error for payment Date")
    public void verifyPastDateErrOnBillPayment() throws Exception {
        makeAPayment.verifyPastDateInLineError();
    }

    /**
     * Verify Payment Date greater than 30 yr Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Payment Date greater than 30 yr Error")
    public void verifyPaymentDateGreaterThan30YrErr() throws Exception {
        makeAPayment.verifyPaymentDateGreaterThan30YrInLineError();
    }

    /**
     * Verify Payment End Date greater than 30 yr Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Payment End Date greater than 30 yr Error")
    public void verifyPaymentEndDateGreaterThan30YrErr() throws Exception {
        makeAPayment.verifyEndDateGreaterThan30YrInLineError();
    }

    /**
     * Verify First payment Date cannot be today or past Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify First payment Date cannot be today or past Error")
    public void verifyTodayOrPastFirstPaymentDateErr() throws Exception {
        makeAPayment.verifyRecurringPaymentDateCannotBeTodayOrPastInLineError(false);
    }

    /**
     * Verify next payment Date cannot be today or past Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify next payment Date cannot be today or past Error")
    public void verifyTodayOrPastNextPaymentDateErr() throws Exception {
        makeAPayment.verifyRecurringPaymentDateCannotBeTodayOrPastInLineError(true);
    }

    /**
     * Verify Invalid Date Format InLine Error for Date
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Invalid Date Format Inline Error on Bill Payment")
    public void verifyInvalidDateFormatErrOnBillPayment() throws Exception {
        makeAPayment.verifyInvalidFormatDateInLineError();
    }

    /**
     * Verify InLine Error for First Payment Date
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Mandatory First Payment Date Inline Error")
    public void verifyMandatoryFirstPaymentDateErr() throws Exception {
        makeAPayment.verifyMandatoryFirstPaymentDateInLineError();
    }

    /**
     * Verify Mandatory End Date InLine Error On Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Mandatory End Date Inline Error On Bill Payment")
    public void verifyMandatoryEndDateErrOnBillPayment() throws Exception {
        makeAPayment.verifyMandatoryEndDateInLineError();
    }

    /**
     * Enter End Transfer Date on Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter \"(.+)\" Days End Payment Date on Bill Payment")
    public void enterEndDateOnBillPayment(int numberDays) throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DATE, numberDays);
        LocalDate today = common.getLocalDate(calendar.getTime());
        makeAPayment.enterBillPaymentEndDate(today);
    }

    /**
     * Verify Invalid End Date InLine Error on Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Invalid End Date Inline Error on Bill Payment")
    public void verifyInvalidEndDateErrOnBillPayment() throws Exception {
        makeAPayment.verifyInvalidEndDateInLineError(false);
    }

    /**
     * Verify First Payment Date should be after End Date InLine Error on Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify First Payment Date should be after End Date InLine Error on Bill Payment")
    public void verifyFirstPaymentDateAfterEndDateErrOnBillPayment() throws Exception {
        makeAPayment.verifyPaymentDateAfterEndDateInLineError(false);
    }

    /**
     * Verify next Payment Date should be after End Date InLine Error on Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify next Payment Date should be after End Date InLine Error on Bill Payment")
    public void verifyNextPaymentDateAfterEndDateErrOnBillPayment() throws Exception {
        makeAPayment.verifyPaymentDateAfterEndDateInLineError(true);
    }

    /**
     * Verify Invalid End Date InLine Error on EDIT Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Invalid End Date Inline Error on EDIT Bill Payment")
    public void verifyInvalidEndDateErrOnEditBillPayment() throws Exception {
        makeAPayment.verifyInvalidEndDateInLineError(true);
    }

    /**
     * Enter Alphanumeric END Date on Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter Alphanumeric End Transfer Date on Bill Payment")
    public void enterAlphaNumericEndDateOnBillPayment() throws Exception {
        makeAPayment.enterAlphanumericBillPaymentEndDate();
    }

    /**
     * Verify Invalid Date Format InLine Error for End Date On Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Invalid Date Format End Date Inline Error on Bill Payment")
    public void verifyInvalidEndDateFormatErrOnBillPayment() throws Exception {
        makeAPayment.verifyInvalidFormatEndDateInLineError();
    }

    /**
     * Verify Mandatory Number Of Transfer InLine Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify To Mandatory Number of Payments Inline Error on Bill Payments")
    public void verifyMandatoryNoOfPayments() throws Exception {
        makeAPayment.verifyMandatoryNumberOfPaymentsInLineError();
    }

    /**
     * Verify Invalid Number Of Payments InLine Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify To Invalid Number of Payments Inline Error")
    public void verifyInvalidNoOfPaymentsErr() throws Exception {
        makeAPayment.verifyInvalidNumberOfPaymentsInLineError();
    }


    /**
     * Verify Add Payee Takeover
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Add Payee Takeover")
    public void verifyAddPayeeTakeover() throws Exception {
        makeAPayment.verifyAddPayeeTakeOver();
    }

    /**
     * Enter Search String on Search Payee
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter CRA Revenue Tax Instalment on Search Payee")
    public void enterCRAPayeeOnSearchPayee() throws Exception {
        makeAPayment.setPayeeBillerID(craBillerID);
        makeAPayment.enterSearchPayeeChar(LocaleWeb.BillPayments.craSearchString);
    }

    @QAFTestStep
    @When("Enter BellOne Payee on Search Payee")
    public void enterBellOnePayeeOnSearchPayee() throws Exception {
        makeAPayment.setPayeeBillerID(bellOneID);
        makeAPayment.enterSearchPayeeChar(LocaleWeb.BillPayments.bellOneString);
    }

    /**
     * Enter Search String on Search Payee
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter \"(.+)\" string on Search Payee")
    public void enterStringOnSearchPayee(String searchString) throws Exception {
        makeAPayment.enterSearchPayeeChar(searchString);
    }

    /**
     * Verify Predictive Search Results
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Predictive Search Results")
    public void verifyPredictiveSearchResults() throws Exception {
        makeAPayment.verifyPredictiveSearchResults(true);
    }

    /**
     * Verify Predictive Search Results
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Predictive Search Results with no match count")
    public void verifyPredictiveSearchResultsNoMatch() throws Exception {
        makeAPayment.verifyPredictiveSearchResults(false);
    }

    /**
     * Clear Predictive Search InputBox
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Clear Predictive Search InputBox")
    public void clearPredictiveInputBox() throws Exception {
        makeAPayment.clearSearchPayeeInput();
    }

    /**
     * Clear X characters from Last
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Clear \"(.+)\" character from End on Search Payee Input Box")
    public void clearXCharacterFromInputBox(String numberOfChar) throws Exception {
        makeAPayment.removeXCharFromPayeeInput(numberOfChar);
    }

    /**
     * Select Searched Payee
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select Searched Payee")
    public void selectSearchedPayee() throws Exception {
        makeAPayment.selectSearchedPayee();
    }

    /**
     * Enter Fake SIN number for the CRA Payee
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter Fake SIN Number for CRA Payee")
    public void enterFakeSINForCRA() throws Exception {
        makeAPayment.enterPayeeAccountNumber(craFakeSIN, true);
    }

    /**
     * Enter Fake Bell One Payee number for the Bell One Payee
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter Fake BelLOne Number for Payee")
    public void enterFakeBellOnePayee() throws Exception {
        makeAPayment.enterPayeeAccountNumber(bellOneID, false);
    }

    /**
     * Enter Payee Nick Name
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter Payee Nick Name")
    public void enterPayeeNickName() throws Exception {
        makeAPayment.enterPayeeNickName(AutomationData.getFakeData().name().firstName());
    }

    /**
     * Click on Add Payee Button on TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click On Add Payee Button On Takeover")
    public void clickOnAddPayeeOnTakeover() throws Exception {
        makeAPayment.clickAddPayeeOnTakeOver();
    }

    /**
     * Click on Add Payee Button and verify snack bar alert
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Add Payee Button and verify snack bar alert")
    public void clickOnAddPayeeAndVerifyAlertOnTakeover() throws Exception {
        makeAPayment.clickAddPayeeOnTakeOver();
        managePayees.addPayeeObject();
        managePayees.verifySnackBarAlert();

    }


    /**
     * Delete New CRA Payee
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("BOS - Delete CRA Payee added")
    public void deleteCRAPayee() throws Exception {
        makeAPayment.deletePayee(craBillerID, craFakeSIN, true);
    }

    /**
     * Delete CRA and BMO InvestorLine Payee if Already Exists
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Delete CRA Payee if Already Exists")
    public void deletePayeeIfPresent() throws Exception {
        makeAPayment.deletePayee(craBillerID, craFakeSIN, true);
    }

    /**
     * Delete BellOne Payee if Already Exists
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Delete BellOne Payee if Already Exists")
    public void deletePayeeBellOneIfPresent() throws Exception {
        makeAPayment.deletePayee(bellOneBillerID, bellOneID, false);
    }

    /**
     * Select Popular Payee
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter BMO Nesbitt Burns Deposits and Regular Contributions Payee")
    public void selectBMONesbittPayee() throws Exception {
        makeAPayment.enterSearchPayeeChar(LocaleWeb.BillPayments.bmoNesbittPayeeName);
    }

    /**
     * Enter Fake Account number for InvestorLine Payee
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter Fake Account Number")
    public void enterFakeAccountNumber() throws Exception {
        makeAPayment.enterPayeeAccountNumber(fakeAccountNumber, false);
    }

    /**
     * Verify All Payee's in Payee Drop Down List
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify All Payee in Payee Drop Down List")
    public void verifyPayeeDropDownList() throws Exception {
        makeAPayment.verifyPayeeDropDownList();
    }

    /**
     * Select Choose A Payee's in Payee Drop Down List
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select Choose A Payee in Payee Drop Down List")
    public void selectChooseAPayee() throws Exception {
        makeAPayment.selectChooseAPayee();
    }

    /**
     * Verify Payee Mandatory Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Payee Mandatory Error")
    public void verifyPayeeMandatoryErr() throws Exception {
        makeAPayment.verifyPayeeMandatoryError();
    }

    /**
     * Click EDIT on Bill Payment Step-2
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click EDIT on Bill Payment STEP-2")
    public void clickEditOnBillPaymentStep2() throws Exception {
        makeAPayment.clickOnEditPayment();
    }

    /**
     * Verify Edit Payments Step-1 Details
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify original values on Edit Payments Step-1")
    public void verifyTakeOverEditPaymentValuesOnStep1() throws Exception {
        makeAPayment.verifyEditTakeOverStep1Values(billPay.getSinglePendingConfirmationNumber());
    }

    /**
     * Set Default Updated Payment Amount on Bill Payment Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter default updated payment Amount on Edit Payments Page")
    public void enterDefaultUpdatedAmountOnPayments() throws Exception {
        makeAPayment.enterAmountOnEditBillPayment(billPay.getSinglePendingConfirmationNumber(), defaultUpdatedAmount);
    }

    /**
     * Verify Step 2 on EDIT Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Step 2 on EDIT Bill Payment")
    public void verifyStep2OnEDITBillPayment() throws Exception {
        makeAPayment.verifyEditBillPaymentStep2(billPay.getSinglePendingConfirmationNumber());
    }

    /**
     * Verify SameDay Payment Step 3 on Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify EDIT SameDay Payment Step 3 on Bill Payment")
    public void verifyEditSameDayPaymentStep3() throws Exception {
        makeAPayment.verifySameDayEditBillPaymentStep3(billPay.getSinglePendingConfirmationNumber());
    }

    /**
     * Verify Payment Ending On Step 1 EDIT
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Payment Ending on EDIT Step 1 Bill Payment")
    public void verifyPaymentEndingOnEDITPaymentStep1() throws Exception {
        makeAPayment.verifyPaymentEndingOnEDITTakeOver(billPay.getSinglePendingConfirmationNumber());
    }

    /**
     * Select Frequency Once a Year on Bill Payment Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select frequency Once a Year on Payments Page")
    public void selectFrequencyOnceAYearOnPayment() throws Exception {
        makeAPayment.selectBillPaymentFreq(LocaleWeb.Frequency.freqOnceAYear);
    }

    /**
     * Select Frequency Once a Year on Edit Bill Payment Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select frequency Once a Year on Edit Bill Payments Page")
    public void selectFrequencyOnceAYearOnEditPayment() throws Exception {
        makeAPayment.selectBillPaymentFreqOnEdit(billPay.getSinglePendingConfirmationNumber(), LocaleWeb.Frequency.freqOnceAYear);
    }

    /**
     * Select Future Transfer Date on Bill Payment Step1
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select \"(.+)\" Days Future Date on EDIT Bill payment")
    public void selectFutureDateOnEDITBillPayment(int numberDays) throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DATE, numberDays);
        LocalDate futureDate = common.getLocalDate(calendar.getTime());
        makeAPayment.selectBillPaymentDateOnEdit(billPay.getSinglePendingConfirmationNumber(), futureDate);
    }

    /**
     * Verify Step 3 on EDIT Bill Payment Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Recurring Bill Payment EDIT Step 3")
    public void verifyRecurringBillPaymentEDITStep4() throws Exception {
        makeAPayment.verifyRecurringEditBillPaymentStep3(billPay.getSinglePendingConfirmationNumber());
    }

    /**
     * Select Frequency Every 3 Months on Bill Payment Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select frequency Every 3 Months on Payment Page")
    public void selectFrequencyEvery3MonthsOnBillPayment() throws Exception {
        makeAPayment.selectBillPaymentFreq(LocaleWeb.Frequency.freqEvery3Months);
    }

    /**
     * Select Frequency Every 2 Months on Bill Payment Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select frequency Every 2 Months on Payment Page")
    public void selectFrequencyEvery2MonthsOnBillPayment() throws Exception {
        makeAPayment.selectBillPaymentFreq(LocaleWeb.Frequency.freqEvery2Months);
    }

    /**
     * Select Frequency Every 2 Months on Edit Bill Payment Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select frequency Every 2 Months on Edit Payment Page")
    public void selectFrequencyEvery2MonthsOnEditBillPayment() throws Exception {
        makeAPayment.selectBillPaymentFreqOnEdit(billPay.getSinglePendingConfirmationNumber(), LocaleWeb.Frequency.freqEvery2Months);
    }

    /**
     * Select frequency Every 3 Months on Edit Payment Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select frequency Every 3 Months on Edit Payment Page")
    public void selectFrequencyEvery3MonthsOnEditBillPayment() throws Exception {
        makeAPayment.selectBillPaymentFreqOnEdit(billPay.getSinglePendingConfirmationNumber(), LocaleWeb.Frequency.freqEvery3Months);
    }

    /**
     * Cancel Any Scheduled Bill Payments with default Amount for Every2Week Frequency
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Cancel Scheduled Bill Payments from BOS with Every2Week Frequency and Default Amount")
    public void cancelEvery2WeekDefaultBillPaymentFromBOS() throws Exception {
        makeAPayment.bosCancelScheduledDefaultBillPayment(defaultAmount, LocaleWeb.Frequency.freqEvery2Weeks);
    }

    /**
     * Select Frequency Every 2 Week on Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select frequency Every 2 Week on Bill Payment")
    public void selectFrequencyEvery2WeekOnBillPayment() throws Exception {
        makeAPayment.selectBillPaymentFreq(LocaleWeb.Frequency.freqEvery2Weeks);
    }

    /**
     * Clear Amount Field on Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Clear amount field on Bill Payment")
    public void clearAmountFieldOnBillPayment() throws Exception {
        makeAPayment.clearAmountField();
    }

    /**
     * Click on EXIT Button on Bill Payment Take Over
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click On EXIT Button on Bill Payment TakeOver")
    public void clickOnExitButtonOnBillPaymentTakeOver() throws Exception {
        makeAPayment.clickOnTakeOverExit();
    }

    /**
     * Click on LEAVE Button on Bill Payment Take Over
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click On LEAVE Button on Bill Payment TakeOver")
    public void clickOnLeaveButtonOnBillPaymentTakeOver() throws Exception {
        makeAPayment.clickOnTakeOverLeave();
    }

    /**
     * Clear End Date Field
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Clear END Date field on Bill Payment Page")
    public void clearENDDateFieldOnBillPayment() throws Exception {
        makeAPayment.clearENDDateField();
    }

    /**
     * Verify payment sent last day of the month txt
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify payment sent last day of the month txt")
    public void verifyPaymentSentLastDayOfMonthHeadsUPTxt() throws Exception {
        makeAPayment.verifyLastDayOfMonthHeadsUpTxt();
    }

    /**
     * Enter Single Digit Account number
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter Single Digit account Number on Add Payee Screen")
    public void enterInvalidSingleDigitAccountNumberOnAddPayee() throws Exception {
        makeAPayment.enterPayeeAccountNumber("2", false);
    }

    /**
     * Enter Invalid Account number
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter Invalid account Number on Add Payee")
    public void enterInvalidAccountNumberOnAddPayee() throws Exception {
        makeAPayment.enterPayeeAccountNumber(invalidAccountNumber, false);
    }

    /**
     * Enter duplicate Payee NickName
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter duplicate payee Nick Name on Add Payee Takeover")
    public void enterDuplicatePayeeNickNameOnAddPayeeTakeOver() throws Exception {
        makeAPayment.enterDuplicatePayeeNickNameOnAddPayee();
    }

    /**
     * Enter Invalid Payee NickName
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter invalid payee Nick Name on Add Payee Takeover")
    public void enterInvalidPayeeNickNameOnAddPayeeTakeover() throws Exception {
        makeAPayment.enterPayeeNickName(invalidPayeeNickName);
    }

    /**
     * Enter Invalid Payee NickName
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify invalid payee Nick Name Inline Error on Add Payee Takeover")
    public void enterInvalidPayeeNickNameErrorOnAddPayeeTakeover() throws Exception {
        makeAPayment.verifyInvalidNickNameInLineError();
    }


    /**
     * Click on Pre-Authorized payment link
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on PreAuthorized payment Link")
    public void clickOnPreAuthorizedPaymentLink() throws Exception {
        makeAPayment.clickOnPreAuthPaymentLink();
    }

    /**
     * Verify Pre-Authorized payment link navigation
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify PreAuthorized payment Link Navigation")
    public void verifyPreAuthorizedPaymentLinkNavigation() throws Exception {
        makeAPayment.verifyPreAuthPaymentLinkNavigation();
    }

    /**
     * Select Payee from dropdown on Bill Payment takeover
     *
     * @param index - Index of the Payee to be selected
     *              throws Exception
     */
    @QAFTestStep
    @When("Select \"(.+)\" index Payee from drop down on Bill payment takeover")
    public void selectPayeeFromDropDownOnBillPaymentTakeOver(String index) throws Exception {
        makeAPayment.selectPayeeFromDropDownOnTakeOver(Integer.parseInt(index));
    }

    /**
     * Select Linked Credit Card in From Account on Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select CAD Linked Credit Card in From Account on Bill Payment")
    public void selectLinkedCCFromAccountOnBillPayment() throws Exception {
        makeAPayment.selectLinkedCCFromAccountOnBillPayment("CAD");
    }

    /**
     * Verify Error Page and P57 Error Code on Bill Payment Step-3
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Error Page and P57 Error Code on Bill Payment Step-3")
    public void verifyP57ErrorPageOnBillPaymentStep3() throws Exception {
        makeAPayment.verifyErrorPageBillPaymentStep3(BOS_Base.ErrorCodes.BPHUBP57, LocaleWeb.AccountTransfers.pleaseFollowUpOrTryAgainErrorTxt, LocaleWeb.AccountTransfers.sorryCardProviderDeclinedTransaction);
    }

    /**
     * Click on 'Back to Bill Payments' Button
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on 'Back to Bill Payments' Button")
    public void clickOnBackToBillPaymentButton() throws Exception {
        makeAPayment.clickOnBackToBillPaymentsButton();
    }

    /**
     * Click on 'Cancel' Button on Add Payee takeover
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on 'Cancel' Button on Add Payee takeover")
    public void clickOnCancelOnAddPayeeTakeover() throws Exception {
        makeAPayment.clickOnCancelButtonOnAddPayee();
    }

    /**
     * Click on 'Leave' Button on Exit Add Payee banner
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on 'Leave' Button on Exit Add Payee banner")
    public void clickLeaveOnExitAddPayeeBanner() throws Exception {
        makeAPayment.clickOnLeaveButtonOnExitAddPayee();
    }

    /**
     * Verify 'Open an account' state Bill Payment Landing page
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify 'Open an account' state Bill Payment Landing page")
    public void verifyOpenAnAccountLandingPage() throws Exception {
        Logger.logAction("Verify 'Open an account' state Bill Payment Landing page");
        makeAPayment.verifyOpenAnAccountStateLandingPage();
    }

    /**
     * Verify One Time Same Day Bill Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Make One Time Same Day Bill Payment and Cancel it from History")
    public void verifyOneTimeSameDayBillPayment() throws Exception {
        Logger.logStep("BOS - Sign In : Verify Credential and Authenticate");
        BOS_Authentication.bosVerifyCredentialsAndAuthenticateForCardNumber(AutomationData.getCardNumber(), AutomationData.getCardPassword());
        Logger.logStep("BOS - Bill Payment : Init Pay Bill");
        BOS_InitPayBill.bosInitPayBill();
        Logger.logStep("BOS - Bill Payment : Get Bill Payment History");
        BOS_GetBillPaymentHistory.bosGetBillPaymentHistory();
        Logger.logStep("BOS - Bill Payment : Get Payee List");
        makeAPayment.bosGetPayeeList();
        Logger.logStep("UI - Navigate to Bill Payment");
        subHeader.clickOnBillPaymentsLink();
        Logger.logStep("UI - Wait for Bill Payment to load");
        makeAPayment.verifyForBillPaymentTabsToLoad();
        Logger.logStep("UI - Reset Bill Payment Object and make sure TakeOver is not open");
        makeAPayment.verifyBillPaymentTakeoverNotOpened();
        billPay.resetAll();
        Logger.logStep("UI - Select 1st Payee");
        selectPayeeOnBillPayment("0");
        Logger.logStep("UI - Verify Bill Payment Step-1");
        makeAPayment.verifyBillPaymentStep1();
        Logger.logStep("UI - Select From Account on Step-1");
        selectFromAccountOnBillPayment("0");
        Logger.logStep("UI - Enter Amount on Step-1");
        enterDefaultAmountOnBillPayment();
        Logger.logStep("UI - Select Frequency once on Step-1");
        selectFrequencyOnceOnBillPayment();
        Logger.logStep("UI - Select Today's Date on Step-1");
        selectTodayDateOnBillPayment();
        Logger.logStep("UI - Click Continue on Step-1");
        clickOnBillPaymentPrimaryButton();
        Logger.logStep("UI - Verify Step-2");
        verifyStep2OnBillPayment();
        Logger.logStep("UI - Click Continue on Step-2");
        clickOnBillPaymentPrimaryButton();
        Logger.logStep("UI - Verify Step-3");
        makeAPayment.verifySameDayBillPaymentStep3();
        Logger.logStep("UI - Click All Done");
        makeAPayment.clickOnTakeOverPrimaryButton();
        makeAPayment.addBillPaymentTransaction();
        Logger.logStep("UI - Navigate to Payment History Table");
        paymentHistory.navigateToPaymentHistoryTableAndRetryToLoad();
        List<String> pendingConfirmationNumbers = billPay.getAllPendingConfirmationNumbers();
        for (String confirmationNumber : pendingConfirmationNumbers) {
            JSONObject transaction = billPay.getTransactionForConfirmationNumber(confirmationNumber);
            Logger.logComment("Trying to cancel reference number: " + billPay.getReferenceNumberFromTransaction(transaction));
            paymentHistory.searchAndClickOnCancelForBillPaymentTrans(billPay.getReferenceNumberFromTransaction(transaction));
            paymentHistory.verifyCancelPaymentsBanner();
            paymentHistory.clickOnCancelButtonOnBanner();
            managePayees.verifySnackBarAlert();
            billPay.updateStatusOfTransaction(billPay.getReferenceNumberFromTransaction(transaction), BillPaymentTransactions.TransactionStatus.CANCELLED.toString());
        }
        Logger.logStep("BOS - Cancel from API in case UI failed");
        makeAPayment.cancelHistoricalBillPayFromBOS();
    }

    /**
     * Verify the Content for Bill Payment Landing Page for SB Credit Card Login
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify the Content of Bill Payment Landing Page for SB Credit Card Login$")
    public void verifyContentForLandingPageSBCreditCardLogin() throws Exception {
        Logger.logAction("Checking the Content for Bill Payment Landing Page.");
        makeAPayment.verifyContentForBillPymtLandingPageSBCreditCardLogin();
    }

    /**
     * Verify the Content for Bill Payment Landing Page for SB Debit Card Login
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("^Verify the Content of Bill Payment Landing Page$")
    public void verifyContentForBillPymtLandingPage() throws Exception {
        Logger.logAction("Checking the Content for Bill Payment Landing Page");
        makeAPayment.verifyContentForBillPymtLandingPage();
    }

//TODO: Temp hack until PCI team suppresses this overlay for Mobile in July 2023 release
    /**
     * Click on 'Close' Help link on Make a Payment Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on 'Close' Help link on Make a Payment Page")
    public void clickOnCloseHelpLink() throws Exception {
        makeAPayment.userClickOnCloseHelpLink();
    }
}

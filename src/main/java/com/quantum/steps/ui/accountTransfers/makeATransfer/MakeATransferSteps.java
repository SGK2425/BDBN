/**
 * Account Transfers steps to be used by feature files / scripts to be defined in here. Created by Vivek Gupta - 7th April 2021
 */
package com.quantum.steps.ui.accountTransfers.makeATransfer;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

import java.time.LocalDate;
import java.util.Calendar;
import java.util.TimeZone;

public class MakeATransferSteps extends PageObject_Base {
    protected static final String crossCurrencyDefaultAmount = "20";
    protected static final String overLimitDefaultAmount = "50001";

    /**
     * Validate Account Transfer Landing Page - For account that allow Account Transfer
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Account Transfers Landing Page for eligible accounts")
    public void verifyEligibleAccountTransfersPage() throws Exception {
        makeATransfer.verifyEligibleAccountTransfersPage();
    }

    /**
     * Validate Account Transfer Landing Page - For account that allow Account Transfer for Credit card
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify Account Transfers Landing Page for Ineligible Credit Card$")
    public void verifyInEligibleCreditAccountTransfers() throws Exception {
        makeATransfer.verifyInEligibleCreditAccountTransfersPage();
    }

    @QAFTestStep
    @When("Verify Account Transfers Landing Page for No eligible accounts")
    public void verifyNoEligibleAccountTransfer() throws Exception {
        if(AutomationData.isDebitCardRetail()) {
            makeATransfer.verifyNoEligibleAccountTransfersPage();
        }else{
            makeATransfer.verifySBNoEligibleAccountTransfersPage();
        }
    }

    /**
     * Validate Account Transfer Landing Page - For Credit Card Transfers
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Account Transfers Landing Page for Credit Card Transfers")
    public void verifyAccountTransferCreditCardTransfers() throws Exception {
        makeATransfer.validateAccountTransferCreditCardTransfers();
    }

    /**
     * Validate Minimum Payment and Statement Balance Buttons are hidden
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Minimum Payment and Statement Balance Buttons are hidden")
    public void verifyPaymentButtonsAreHidden() throws Exception {
        makeATransfer.validatePaymentButtonsHidden();
    }

    /**
     * Select USD Account in To Account List
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select USD Account in To Account on Account Transfers Page")
    public void selectUSDAccountInToAccountOnAccountTransfers() throws Exception {
        makeATransfer.selectUSDAccToAccountOnAccTrans(0);
    }

    /**
     * Select TO Account List
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select \"(.+)\" index TO Account on Account Transfers Page")
    public void selectToAccountOnAccountTransfers(String index) throws Exception {
        makeATransfer.selectBankAccToAccountOnAccTrans(Integer.parseInt(index));
    }

    /**
     * Select TO Account List
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select Same FROM IN TO Account on Account Transfers Page")
    public void selectSameAsFromInToAccountOnAccountTransfers() throws Exception {
        makeATransfer.selectBankAccToAccountOnAccTrans(0);
    }

    /**
     * Enter Random transfer Amount on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter Random transfer Amount on Account Transfers Page")
    public void enterDefaultOneTimeAmountOnAccountTransfers() throws Exception {
        makeATransfer.enterAmountOnAccTrans(AutomationData.generateRandomAmount(),true);
    }

    /**
     * Enter valid transfer Amount on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Transfers - Enter Random transfer Amount without saving on Account Transfers Page")
    public void enterDefaultOneTimeAmountWithoutSaveOnAccountTransfers() throws Exception {
        makeATransfer.enterAmountOnAccTrans(AutomationData.generateRandomAmount(),false);
    }

    /**
     * Select Frequency Once on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select frequency Once on Account Transfers Page")
    public void selectFrequencyOnceOnAccountTransfers() throws Exception {
        makeATransfer.selectAccountTransferFreq(LocaleWeb.Frequency.oneTime, false);
    }

    /**
     * Enter Max Amount on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter Max Amount on Account Transfers Page")
    public void enterMaxAmountOnAccountTransfers() throws Exception {
        makeATransfer.enterAmountOnAccTrans("9999999999",false);
    }

    /**
     * Enter More than Account Balance Amount on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter more than account Balance Amount on Account Transfers Page")
    public void enterMoreThanBalanceAmountOnAccountTransfers() throws Exception {
        makeATransfer.enterAmountOnAccTrans("999999",false);
    }

    /**
     * Enter 0 Amount on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter Zero Amount on Account Transfers Page")
    public void enterZeroAmountOnAccountTransfers() throws Exception {
        makeATransfer.enterAmountOnAccTrans("0",false);
    }

    /**
     * Select Frequency Every Day on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select frequency Every Day on Account Transfers Page")
    public void selectFrequencyEveryDayOnAccountTransfers() throws Exception {
        makeATransfer.selectAccountTransferFreq(LocaleWeb.Frequency.freqEveryDay, false);
    }


    /**
     * Select Frequency Every Six Months on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select frequency Every Six Months on Account Transfers Page")
    public void selectFrequencyEverySixMonthsOnAccountTransfers() throws Exception {
        makeATransfer.selectAccountTransferFreq(LocaleWeb.Frequency.freqEvery6Months, false);
    }

    /**
     * Select Frequency Every Week on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select frequency Every Week on Account Transfers Page")
    public void selectFrequencyEveryWeekOnAccountTransfers() throws Exception {
        makeATransfer.selectAccountTransferFreq(LocaleWeb.Frequency.freqEveryWeek, false);
    }

    /**
     * Enter Alphanumeric Amount on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter Alphanumeric Amount on Account Transfers Page")
    public void enterAlphanumericAmountOnAccountTransfers() throws Exception {
        makeATransfer.enterAmountOnAccTrans("ABC$",false);
    }

    /**
     * Select Frequency Every Month on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select frequency Every Month on Account Transfers Page")
    public void selectFrequencyEveryMonthOnAccountTransfers() throws Exception {
        makeATransfer.selectAccountTransferFreq(LocaleWeb.Frequency.freqEveryMonth, false);
    }

    /**
     * Set Default Cross Currency Payment Amount on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter Default Cross Currency transfer Amount on Account Transfers Page")
    public void enterDefaultCrossCurrencyAmountOnAccountTransfers() throws Exception {
        makeATransfer.enterAmountOnAccTrans(crossCurrencyDefaultAmount,true);
    }

    /**
     * Set OverLimit Payment Amount on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter OverLimit transfer Amount on Account Transfers Page")
    public void enterOverLimitAmountOnAccountTransfers() throws Exception {
        makeATransfer.enterAmountOnAccTrans(overLimitDefaultAmount,true);
    }

    /**
     * Select Frequency Once a Year on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select frequency Once a Year on Account Transfers Page")
    public void selectFrequencyOnceAYearOnAccountTransfers() throws Exception {
        makeATransfer.selectAccountTransferFreq(LocaleWeb.Frequency.freqOnceAYear, false);
    }

    /**
     * EDIT: Select frequency Once a Year on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("EDIT: Select frequency Once a Year on Account Transfers Page")
    public void selectFrequencyOnceAYearOnAccountTransfersEditMode() throws Exception {
        makeATransfer.selectAccountTransferFreq(LocaleWeb.Frequency.freqOnceAYear, true);
    }

    /**
     * Select Frequency Every 2 Months on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select frequency Every 2 Months on Account Transfers Page")
    public void selectFrequencyEvery2MonthsOnAccountTransfers() throws Exception {
        makeATransfer.selectAccountTransferFreq(LocaleWeb.Frequency.freqEvery2Months, false);
    }

    /**
     * EDIT: Select frequency Every 2 Months on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("EDIT: Select frequency Every 2 Months on Account Transfers Page")
    public void selectFrequencyEvery2MonthsOnAccountTransfersEditMode() throws Exception {
        makeATransfer.selectAccountTransferFreq(LocaleWeb.Frequency.freqEvery2Months, true);
    }

    /**
     * Select Frequency Every 3 Months on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select frequency Every 3 Months on Account Transfers Page")
    public void selectFrequencyEvery3MonthsOnAccountTransfers() throws Exception {
        makeATransfer.selectAccountTransferFreq(LocaleWeb.Frequency.freqEvery3Months, false);
    }

    /**
     * EDIT: Select frequency Every 3 Months on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("EDIT: Select frequency Every 3 Months on Account Transfers Page")
    public void selectFrequencyEvery3MonthsOnAccountTransfersEditMode() throws Exception {
        makeATransfer.selectAccountTransferFreq(LocaleWeb.Frequency.freqEvery3Months, true);
    }

    /**
     * Select Frequency Every 2 Months on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select frequency Every 2 Weeks on Account Transfers Page")
    public void selectFrequencyEvery2WeeksOnAccountTransfers() throws Exception {
        makeATransfer.selectAccountTransferFreq(LocaleWeb.Frequency.freqEvery2Weeks, false);
    }

    /**
     * Select USD Account in FROM Account List
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select USD Account in FROM Account on Account Transfers Page")
    public void selectUSDAccountInFromAccountOnAccountTransfers() throws Exception {
        makeATransfer.selectUSDAccFromAccountOnAccTrans(0);
    }

    /**
     * Select FROM Account List
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select \"(.+)\" index FROM Account on Account Transfers Page")
    public void selectFromAccountOnAccountTransfers(String index) throws Exception {
        makeATransfer.selectBankAccFromAccountOnAccTrans(Integer.parseInt(index));
    }

    /**
     * Verify More than Account Balance Amount InLine Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify More than Account Balance Amount InLine Error")
    public void verifyMoreThanAccountBalanceAmountErr() throws Exception {
        makeATransfer.verifyInsufficientAccountBalanceInLineError();
    }

    /**
     * Verify Max Amount InLine Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Max Amount InLine Error")
    public void verifyMaxAmountErr() throws Exception {
        makeATransfer.verifyMaxAmountInLineError();
    }

    /**
     * Verify Zero Amount InLine Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Zero Amount InLine Error")
    public void verifyZeroAmountErr() throws Exception {
        makeATransfer.verifyZeroAmountInLineError();
    }

    /**
     * Click Continue on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click Continue on Account Transfers Page")
    public void clickContinueOnAccountTransfers() throws Exception {
        makeATransfer.clickOnContinueButton();
    }

    /**
     * Verify InLine Error for From Account
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Mandatory From Drop Down Inline Error")
    public void verifyFromDropDownErr() throws Exception {
        makeATransfer.verifyMandatoryFromAccountInLineError();
    }

    /**
     * Verify InLine Error for To Account
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Mandatory To Drop Down Inline Error")
    public void verifyToDropDownErr() throws Exception {
        makeATransfer.verifyMandatoryToAccountInLineError();
    }

    /**
     * Verify InLine Error for Amount
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Mandatory Amount Inline Error")
    public void verifyAmountErr() throws Exception {
        makeATransfer.verifyMandatoryAmountInLineError();
    }

    /**
     * Verify Same To and FROM InLine Error for DropDown
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Same To and FROM DropDown Inline Error")
    public void verifySameToAndFromError() throws Exception {
        makeATransfer.verifySameToAndFromAccountInLineError();
    }

    /**
     * Select FROM Account List
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select \"(.+)\" index Credit Card FROM Account on Account Transfers Page")
    public void selectCCFromAccountOnAccountTransfers(String index) throws Exception {
        makeATransfer.selectCCFromAccountOnAccTrans(Integer.parseInt(index));
    }

    /**
     * Select FROM LOC Account
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select \"(.+)\" index Line of Credit FROM Account on Account Transfers Page")
    public void selectLOCFromAccountOnAccountTransfers(String index) throws Exception {
        makeATransfer.selectLOCFromFromAccountOnAccTrans(Integer.parseInt(index));
    }

    /**
     * Select Over the Limit CC FROM Account List
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select OverLimit Credit Card FROM Account on Account Transfers Page")
    public void selectOverLimitCCFromAccountOnAccountTransfers() throws Exception {
        makeATransfer.selectOverLimitCCFromAccountOnAccTrans();
    }

    /**
     * Select To Account List
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select \"(.+)\" index Credit Card TO Account on Account Transfers Page")
    public void selectCCToAccountOnAccountTransfers(String index) throws Exception {
        makeATransfer.selectCCToAccountOnAccTrans(Integer.parseInt(index));
    }

    /**
     * Select Linked Credit Card IN FROM Account List
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select CAD Linked Credit Card in FROM Account on Account Transfers Page")
    public void selectLinkedCCFromAccountOnAccountTransfers() throws Exception {
        makeATransfer.selectLinkedCCFromAccountOnAccTrans("CAD");
    }

    /**
     * Select Linked Credit Card IN To Account List
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select Linked Credit Card in To Account on Account Transfers Page")
    public void selectLinkedCCToAccountOnAccountTransfers() throws Exception {
        makeATransfer.selectLinkedCCToAccountOnAccTrans();
    }

    /**
     * Select any Credit Card IN To Account List that is not mentioned Linked Card
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select any Credit Card in To Account on Account Transfers Page that is not on Sheet")
    public void selectCCToAccountOnAccountTransfersNonLinkedSheet() throws Exception {
        makeATransfer.selectNonLinkedCCToAccountOnAccTrans();
    }

    /**
     * Verify Selected Values on Account Transfers Step-1
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Selected Values on Account Transfers Step 1")
    public void verifySelectedValuesOnAccountTransfers() throws Exception {
        makeATransfer.verifyStep1Values(LocaleWeb.Frequency.oneTime);
    }

    /**
     * Verify Edit Transfer Step-1 Details
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Edit Transfer values on Step-1 takeOver")
    public void verifyTakeOverEditValuesOnStep1() throws Exception {
        makeATransfer.verifyEditTakeOverStep1Values();
    }

    /**
     * Select Future Transfer Date on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select \"(.+)\" Days Future Date on EDIT Account Transfers Page")
    public void selectFutureDateOnEDITAccountTransfers(int numberDays) throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DATE, numberDays);
        LocalDate today = common.getLocalDate(calendar.getTime());
        makeATransfer.selectAccountTransferDate(today, true);
    }

    /**
     * Select Today's Transfer Date on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select Today's Date on Account Transfers Page")
    public void selectTodayDateOnAccountTransfers() throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar calendar = Calendar.getInstance();
        LocalDate today = common.getLocalDate(calendar.getTime());
        makeATransfer.selectAccountTransferDate(today, false);
    }

    /**
     * Select Future Transfer Date on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select \"(.+)\" Days Future Date on Account Transfers Page")
    public void selectFutureDateOnAccountTransfers(int numberDays) throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DATE, numberDays);
        LocalDate today = common.getLocalDate(calendar.getTime());
        makeATransfer.selectAccountTransferDate(today, false);
    }

    /**
     * Select Future Transfer Date on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select month end Future Date on Account Transfers Page")
    public void selectMonthEndDateOnAccountTransfers() throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.DATE, calendar.getActualMaximum(Calendar.DATE));
        LocalDate today = common.getLocalDate(calendar.getTime());
        makeATransfer.selectAccountTransferDate(today, false);
    }

    /**
     * Verify Date Field Max/Min Values
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Date Max and Min Field Values")
    public void verifyDateMaxMinValue() throws Exception {
        makeATransfer.verifyMaxMinSelectableDate();
    }

    /**
     * Click on Make a Transfer Tab on Account Transfers
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Make a Transfer tab")
    public void clickOnMakeATransferTab() throws Exception {
        makeATransfer.clickOnMakeATransferTab();
    }

    /**
     * Cancel Any Existing Account Transfer with default Amount for SixMonths Frequency
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Cancel Upcoming Transfer from BOS with 6 month Frequency")
    public void cancelSixMonthDefaultTransferFromBOS() throws Exception {
        makeATransfer.bosCancelActTransferBasedOnFrequency(LocaleWeb.Frequency.freqEvery6Months);
        makeATransfer.bosCancelActTransferBasedOnFrequency(LocaleWeb.Frequency.freqEvery3Months);
    }

    /**
     * Cancel Any Existing Account Transfer with default Amount for EveryDay Frequency
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Cancel Upcoming Transfer from BOS with Every Day Frequency")
    public void cancelEveryDayDefaultTransferFromBOS() throws Exception {
        makeATransfer.bosCancelActTransferBasedOnFrequency(LocaleWeb.Frequency.freqEveryDay);
        makeATransfer.bosCancelActTransferBasedOnFrequency(LocaleWeb.Frequency.freqOnceAYear);
    }

    /**
     * Cancel Any Existing Account Transfer with default Amount for EveryWeek Frequency
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Cancel Upcoming Transfer from BOS with Every Week Frequency")
    public void cancelEveryWeekDefaultTransferFromBOS() throws Exception {
        makeATransfer.bosCancelActTransferBasedOnFrequency(LocaleWeb.Frequency.freqEveryWeek);
        makeATransfer.bosCancelActTransferBasedOnFrequency(LocaleWeb.Frequency.freqEvery2Months);
    }

    /**
     * Cancel Any Existing Account Transfer with default Amount for Every Month Frequency
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Cancel Upcoming Transfer from BOS with Every Month Frequency")
    public void cancelEvery3MonthsDefaultTransferFromBOS() throws Exception {
        makeATransfer.bosCancelActTransferBasedOnFrequency(LocaleWeb.Frequency.freqEveryMonth);
    }

    /**
     * Cancel Any Existing Account Transfer with default CC Transfer Amount for Once Frequency
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Cancel Upcoming Transfer from BOS with Once Frequency")
    public void cancelOnceDefaultCCTransferFromBOS() throws Exception {
        makeATransfer.bosCancelActTransferBasedOnFrequency(LocaleWeb.Frequency.freqOnce);
    }

    /**
     * Cancel Any Existing Account Transfer with default Amount for EveryWeek Frequency
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Cancel Upcoming Transfer from BOS with Every 2 Weeks Frequency")
    public void cancelEvery2WeeksDefaultTransferFromBOS() throws Exception {
        makeATransfer.bosCancelActTransferBasedOnFrequency(LocaleWeb.Frequency.freqEvery2Weeks);
    }

    /**
     * Wait for Account Transfers Page to Load
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Wait for Account Transfers page to load")
    public void waitForAccountTransfersPageToLoad() throws Exception {
        makeATransfer.waitForAccountTransfersToLoad();
    }

    /**
     * Click on Transfer Activity Tab on Account Transfers
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Transfer Activity tab")
    public void clickOnTransferActivityTab() throws Exception {
        makeATransfer.clickOnTransferActivityTab();
    }


    /**
     * Verify Details page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Details page")
    public void verifyDetailsPage() throws Exception {
        makeATransfer.isDetailsPageVerified();
    }

    /**
     * Click on Cancel Transfer on Details page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Cancel Transfer on Details page")
    public void cancelTransferOnDetailsPage() throws Exception {
        makeATransfer.clickOnCancelTransferLink();
    }

    /**
     * Verify Transfer Ending On Details Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Transfer Ending on Details page")
    public void verifyTransfersEndingOnDetailsModal() throws Exception {
        makeATransfer.verifyTransferEndingOnDetailsPage();
    }

    /**
     * Call BOS API to get TO/FROM Account List
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Get To/FROM Account List from BOS API")
    public void getToFromAccountListFromBOSAPI() throws Exception {
        makeATransfer.bosGetToFromAccountTransferList();
    }

    /**
     * Verify Step 2 on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Step 2 on Account Transfers Page")
    public void verifyStep2OnAccountTransfers() throws Exception {
        makeATransfer.verifyAccountTransferStep2(false);
    }

    /**
     * Click on Confirm Transfer Button on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click On Confirm Transfer Button")
    public void clickOnConfirmTransferButton() throws Exception {
        makeATransfer.clickOnTakeOverPrimaryButton();
    }

    /**
     * Click on EXIT Button on Account Transfers Take Over
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click On EXIT Button on TakeOver")
    public void clickOnExitButtonOnTakeOver() throws Exception {
        makeATransfer.clickOnTakeOverExit();
    }

    /**
     * Click on LEAVE Button on Account Transfers Take Over
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click On LEAVE Button on TakeOver")
    public void clickOnLeaveButtonOnTakeOver() throws Exception {
        makeATransfer.clickOnOverlayLeave();
    }

    /**
     * Verify Dismiss Banner on Account Transfers
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Dismiss Banner on Account Transfers")
    public void verifyExitBannerOnAccountTransfers() throws Exception {
        makeATransfer.verifyTakeOverDismissBanner();
    }

    /**
     * Click on STAY Button on Account Transfers Take Over
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click On STAY Button on TakeOver")
    public void clickOnStayButtonOnTakeOver() throws Exception {
        makeATransfer.clickOnOverlayStay();
    }

    /**
     * Clear Date Field
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Clear Date field on Account Transfers Page")
    public void clearDateFieldOnAccountTransfer() throws Exception {
        makeATransfer.clearDateField();
    }

    /**
     * Verify InLine Error for Date
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Mandatory Date Inline Error")
    public void verifyDateErr() throws Exception {
        makeATransfer.verifyMandatoryDateInLineError();
    }

    /**
     * Select NO Ending on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select No Ending on when Transfer will end")
    public void selectNoEndingOnAccountTransfers() throws Exception {
        makeATransfer.selectNOEndingRadioButton();
    }

    /**
     * Select End Date on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select End Date Radio on when Transfer will end")
    public void selectEndDateOnAccountTransfers() throws Exception {
        makeATransfer.selectEndDateRadioButton();
    }

    /**
     * Select Future End Transfer Date on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select \"(.+)\" Days future End Transfer Date on Account Transfers Page")
    public void selectFutureEndDateOnAccountTransfers(int numberDays) throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DATE, numberDays);
        LocalDate today = common.getLocalDate(calendar.getTime());
        makeATransfer.selectAccountTransferEndDate(today);
    }

    /**
     * Select Number of Transfers Button on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select Number of Transfers Radio when Transfer will end")
    public void selectNumberOfTransfersOnAccountTransfers() throws Exception {
        makeATransfer.selectNumberOfTransferRadioButton();
    }

    /**
     * Verify TakeOver is not Open and Reset Account Transfer Data Object
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify TakeOver is not Open and reset the Data Object")
    public void verifyTakeNotOpenAndResetDataObj() throws Exception {
        makeATransfer.verifyTakeoverNotOpened();
        accountTransferTransaction.resetAccountTransferDataObj();
    }

    /**
     * Enter Number of Transfers on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter \"(.+)\" transfer on Account Transfers Page")
    public void enterNumberOfTransfersOnAccountTransfers(String numberOfTransfers) throws Exception {
        makeATransfer.enterNumberOfTransfers(numberOfTransfers);
    }

    /**
     * Verify Head's UP txt on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Heads UP txt on Account Transfer Page")
    public void verifyHeadsUPOnAccountTransfers() throws Exception {
        makeATransfer.verifyHeadsUpTxt();
    }

    /**
     * Verify Mandatory End Date InLine Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Mandatory End Date Inline Error")
    public void verifyMandatoryEndDateErr() throws Exception {
        makeATransfer.verifyMandatoryEndDateInLineError();
    }

    /**
     * Enter End Transfer Date on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter \"(.+)\" Days End Transfer Date on Account Transfers Page")
    public void enterEndDateOnAccountTransfers(int numberDays) throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DATE, numberDays);
        LocalDate today = common.getLocalDate(calendar.getTime());
        makeATransfer.enterAccountTransferEndDate(today);
    }

    /**
     * Verify Invalid End Date InLine Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Invalid End Date Inline Error")
    public void verifyInvalidEndDateErr() throws Exception {
        makeATransfer.verifyInvalidEndDateInLineError(false);
    }

    /**
     * Verify Invalid End Date InLine Error on Edit Screen
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Invalid End Date Inline Error on Edit Screen")
    public void verifyInvalidEndDateErrEditScreen() throws Exception {
        makeATransfer.verifyInvalidEndDateInLineError(true);
    }

    /**
     * Verify Mandatory Number Of Transfer InLine Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify To Mandatory Number of Transfer Inline Error")
    public void verifyMandatoryNoOfTransferErr() throws Exception {
        makeATransfer.verifyMandatoryNumberOfTransferInLineError();
    }

    /**
     * Verify Invalid Number Of Transfer InLine Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify To Invalid Number of Transfer Inline Error")
    public void verifyInvalidNoOfTransferErr() throws Exception {
        makeATransfer.verifyInvalidNumberOfTransferInLineError();
    }

    /**
     * Verify Invalid Amount InLine Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify To Invalid Amount Inline Error")
    public void verifyInvalidAmountErr() throws Exception {
        makeATransfer.verifyInvalidAmountInLineError();
    }

    /**
     * Enter Alphanumeric Transfer Date on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter Alphanumeric Transfer Date on Account Transfers Page")
    public void enterAlphanumericDateOnAccountTransfers() throws Exception {
        makeATransfer.enterAccountTransferDate("ABCDEFGH");
    }

    /**
     * Enter today Date on Transfer Date on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter today Date on Transfer Date on Account Transfers Page")
    public void enterTodayDateOnAccountTransfers() throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar calendar = Calendar.getInstance();
        LocalDate today = common.getLocalDate(calendar.getTime());
        makeATransfer.enterAccountTransferDate(common.getDateString(today));
    }

    /**
     * Enter past Date on Transfer Date on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter past Date on Transfer Date on Account Transfers Page")
    public void enterPastDateOnAccountTransfers() throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DATE, -2);
        LocalDate today = common.getLocalDate(calendar.getTime());
        makeATransfer.enterAccountTransferDate(common.getDateString(today));
    }

    /**
     * Verify Invalid Date Format InLine Error for Date
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Invalid Date Format Date Inline Error")
    public void verifyInvalidDateFormatErr() throws Exception {
        makeATransfer.verifyInvalidFormatDateInLineError();
    }

    /**
     * Verify Next Transfer Date cannot be today or past Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Next Transfer Date cannot be today or past Error")
    public void verifyNextTransferDatePastErr() throws Exception {
        makeATransfer.verifyRecurTransferDateCannotBeTodayOrPastError(true);
    }

    /**
     * Verify First Transfer Date cannot be today or past Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify First Transfer Date cannot be today or past Error")
    public void verifyFirstTransferDatePastErr() throws Exception {
        makeATransfer.verifyRecurTransferDateCannotBeTodayOrPastError(false);
    }

    /**
     * Verify Next Transfer Date cannot be after End Date Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Next Transfer Date cannot be after End Date Error")
    public void verifyNextTransferDateAfterEndDateError() throws Exception {
        makeATransfer.verifyTransferDateAfterEndDateError(true);
    }

    /**
     * Verify First Transfer Date cannot be after End Date Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify First Transfer Date cannot be after End Date Error")
    public void verifyFirstTransferDateAfterEndDateError() throws Exception {
        makeATransfer.verifyTransferDateAfterEndDateError(false);
    }

    /**
     * Verify Transfer Date cannot be past Date Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Transfer Date cannot be past Date Error")
    public void verifyTransferCannotBePastDateError() throws Exception {
        makeATransfer.verifyTransferDateCannotBePastError();
    }

    /**
     * Enter Alphanumeric End Transfer Date on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter Alphanumeric End Transfer Date on Account Transfers Page")
    public void enterAlphaNumericEndDateOnAccountTransfers() throws Exception {
        makeATransfer.enterAlphanumericAccountTransferEndDate();
    }

    /**
     * Enter Transfer Date on greater than 30 yrs on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter Transfer Date on greater than 30 yrs on Account Transfers Page")
    public void enterDateGreaterThan30yrsOnAccountTransfers() throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.YEAR, 30);
        calendar.add(Calendar.DATE, 2);
        makeATransfer.enterAccountTransferDate(common.getDateString(calendar.getTime()));
    }

    /**
     * Enter Transfer End Date on greater than 30 yrs on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter Transfer End Date on greater than 30 yrs on Account Transfers Page")
    public void enterEndDateGreaterThan30yrsOnAccountTransfers() throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.YEAR, 30);
        calendar.add(Calendar.DATE, 2);
        makeATransfer.enterAccountTransferEndDate(common.getLocalDate(calendar.getTime()));
    }

    /**
     * Verify Transfer Date cannot be greater than 30 yrs Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Transfer Date cannot be greater than 30 yrs Error")
    public void verifyTransferCannotGreaterThan30YrsError() throws Exception {
        makeATransfer.verifyTransferDateGreaterThan30YearsError();
    }

    /**
     * Verify Transfer END Date cannot be greater than 30 yrs Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Transfer End Date cannot be greater than 30 yrs Error")
    public void verifyTransferEndDateCannotGreaterThan30YrsError() throws Exception {
        makeATransfer.verifyTransferEndDateGreaterThan30YearsError();
    }

    /**
     * Verify Invalid Date Format InLine Error for End Date
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Invalid Date Format End Date Inline Error")
    public void verifyInvalidEndDateFormatErr() throws Exception {
        makeATransfer.verifyInvalidFormatEndDateInLineError();
    }

    /**
     * Verify InLine Error for Date
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Mandatory First Transfer Date Inline Error")
    public void verifyMandatoryFirstTransferDateErr() throws Exception {
        makeATransfer.verifyMandatoryFirstTransferDateInLineError();
    }

    /**
     * Verify Today's Step 3 on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify today's account transfer Step 3 on Account Transfers Page")
    public void verifyOnceTransferStep3OnAccountTransfers() throws Exception {
        makeATransfer.verifyTodayAccountTransferStep3();
    }

    /**
     * Verify Step 3 on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Recurring transfer Step 3 on Account Transfers Page")
    public void verifyRecurringTransferStep3OnAccountTransfers() throws Exception {
        makeATransfer.verifyRecurringAccountTransferStep3(false);
    }

    /**
     * Click on All Done on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click On All Done Button")
    public void clickOnAllDoneButtonInTransfer() throws Exception {
        makeATransfer.clickOnTakeOverPrimaryButton();
        experienceDialog.closeExperienceDialog();
    }

    /**
     * Cancel Upcoming Transfer in Case UI Unsuccessful
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Cancel Upcoming Transfer from BOS in case UI unsuccessful")
    public void cancelTransferUsingBOS() throws Exception {
        makeATransfer.cancelTransferFromBOS();
    }

    /**
     * Verify Once Future Account Transfer Step 3 on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify future Once account transfer Step 3 on Account Transfers Page")
    public void verifyFutureOnceTransferStep3OnAccountTransfers() throws Exception {
        makeATransfer.verifyOneTimeFutureAccountTransferStep3(false);
    }


    /**
     * Verify Seeing is Believing Once Message Box On Step-2 Account Transfers
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Seeing is Believing Once Message Box on Step-2 Account Transfers")
    public void verifySeeingBelievingOnceOnStep2AccountTransfer() throws Exception {
        makeATransfer.verifyStep2SeeingBelievingOnceMsgBox();
    }

    /**
     * Verify Seeing is Believing Scheduled Message Box On Step-2 Account Transfers
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Seeing is Believing Scheduled Message Box on Step-2 Account Transfers")
    public void verifySeeingBelievingScheduledOnStep2AccountTransfer() throws Exception {
        makeATransfer.verifyStep2SeeingBelievingScheduledMsgBox();
    }

    /**
     * Verify Credit Card Processing Box On Step-3 Account Transfers
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Credit Card Transfer Scheduled Msg Box on Step-3 Account Transfers")
    public void verifyCCTransferScheduledMsgOnStep3AccountTransfer() throws Exception {
        makeATransfer.verifyStep3CCTransferMsgBox();
    }

    /**
     * Verify Exchange Msg Box Step-1
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Exchange Msg Box on Step-1 Account Transfers")
    public void verifyExchangeBoxOnStep1AccountTransfer() throws Exception {
        makeATransfer.verifyStep1ExchangeBox();
    }

    /**
     * Verify Exchange Msg Box Step-2
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Exchange Msg Box on Step-2 Account Transfers")
    public void verifyExchangeBoxOnStep2AccountTransfer() throws Exception {
        makeATransfer.verifyStep2ExchangeBox();
    }

    /**
     * Verify Exchange Msg Box Step-3
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Exchange Msg Box on Step-3 Account Transfers")
    public void verifyExchangeBoxOnStep3AccountTransfer() throws Exception {
        makeATransfer.verifyStep3ExchangeBox();
    }

    /**
     * Verify Money is Ready Msg Box Step-3
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Money Ready Msg Box on Step-3 Account Transfers")
    public void verifyMoneyReadyBoxOnStep3AccountTransfer() throws Exception {
        makeATransfer.verifyStep3MoneyReadyBox();
    }

    /**
     * Verify To/From Account Balance Cards on Step-3
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify To/From Account Balance Cards on Step-3")
    public void verifyToFromAccountBalanceCardsOnStep3() throws Exception {
        makeATransfer.verifyAccountBalanceCardsOnStep3();
    }

    /**
     * Verify Default Cross Currency Drop Down Value on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Default Cross Currency drop down on Account Transfers Page")
    public void verifyDefaultCrossCurrencyDropDownOnAccountTransfers() throws Exception {
        makeATransfer.verifyCrossCurrencyDropDown();
    }

    /**
     * Verify Exchange Rate and Estimated Amount on Account Transfers Step - 1
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Exchange Rate and Estimated Amount on Account Transfers Step - 1")
    public void verifyExchangeRateAndEstimatedAmtOnAccountTransfers() throws Exception {
        makeATransfer.verifyEstAmountAndExchangeRateStep1();
    }

    /**
     * Verify Exchange Rate and Estimated Amount on Account Transfers TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Exchange Rate and Estimated Amount on Account Transfers TakeOver")
    public void verifyExchangeRateAndEstimatedAmtOnAccountTransfersTakeOver() throws Exception {
        makeATransfer.verifyEstAmountAndExchangeRateOnTakeOver();
    }

    /**
     * Verify Amount change warning on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Amount change warning on Account Transfers Page")
    public void verifyAmtChangeWarningOnAccountTransfers() throws Exception {
        makeATransfer.verifyNewAmountNewRateAlertOnStep1();
    }

    /**
     * Select USD in Currency Drop Down on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select USD Currency on Account Transfers Page")
    public void selectUSDCurrencyOnAccountTransfers() throws Exception {
        makeATransfer.selectUSDInCurrencyDropDown();
    }

    /**
     * Select CAD in Currency Drop Down on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Select CAD Currency on Account Transfers Page")
    public void selectCADCurrencyOnAccountTransfers() throws Exception {
        makeATransfer.selectCADInCurrencyDropDown();
    }


    /**
     * Verify Transfer Back Msg Box Step-2
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Transfer Back Msg Box on Step-2 Account Transfers")
    public void verifyTransferBackMsgOnStep2() throws Exception {
        makeATransfer.verifyStep2TransferBackMsg();
    }

    /**
     * Click EDIT on Account Transfers Step-2
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click EDIT on Account Transfers Page")
    public void clickEditOnAccountTransfers() throws Exception {
        makeATransfer.clickOnEditTransfer();
    }

    /**
     * Verify Step 3 for Cross Currency Account Transfers
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Cross Currency account transfer Step 3")
    public void verifyCrossCurrencyAccountTransferStep3() throws Exception {
        makeATransfer.verifyCrossCurrencyAccountTransferStep3();
    }

    /**
     * Verify To/From Account Balance Cards on Step-3 based on BOS API
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify To/From Account Balance Cards on Step-3 Based on BOS API")
    public void verifyToFromAccountBalanceCardsOnStep3BasedOnBOSAPI() throws Exception {
        makeATransfer.verifyAccountBalanceCardsFromAPIOnStep3();
    }

    /**
     * Verify Error Page and P57 Error Code on Account Transfers Step-3
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Error Page and P57 Error Code on Account Transfers Step-3")
    public void verifyP57ErrorPageOnAccountTransfersStep3() throws Exception {
        makeATransfer.verifyErrorPageAccountTransferStep3(BOS_Base.ErrorCodes.TBHUBP57, LocaleWeb.AccountTransfers.pleaseFollowUpOrTryAgainErrorTxt, LocaleWeb.AccountTransfers.sorryCardProviderDeclinedTransaction);
    }

    /**
     * Click on Primary Button on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click On Primary Button")
    public void clickOnPrimaryButton() throws Exception {
        makeATransfer.clickOnTakeOverPrimaryButton();
    }

    /**
     * Verify OverLimit Msg on Account Transfers Step-2
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify OverLimit Transfer MsgBox on Account Transfers Step 2")
    public void verifyOverLimitTransferMsgOnStep2() throws Exception {
        makeATransfer.verifyStep2OverLimitBox();
    }

    /**
     * Click on Edit Transfer Link on Details page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Edit Transfer Link on Details page")
    public void editTransferOnDetailsPage() throws Exception {
        makeATransfer.clickOnEditTransferLinkDetailsPage();
    }


    /**
     * Verify Step 2 on EDIT Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Step 2 on EDIT Account Transfers Page")
    public void verifyStep2OnEditAccountTransfers() throws Exception {
        makeATransfer.verifyAccountTransferStep2(true);
    }

    /**
     * Verify Once Future Account Transfer Step 3 on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify future Once account transfer Step 3 on EDIT Account Transfers Page")
    public void verifyFutureOnceTransferStep3EditOnAccountTransfers() throws Exception {
        makeATransfer.verifyOneTimeFutureAccountTransferStep3(true);
    }


    /**
     * Verify Step 3 on EDIT Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Recurring transfer Step 3 on EDIT Account Transfers Page")
    public void verifyRecurringTransferStep3OnEDITAccountTransfers() throws Exception {
        makeATransfer.verifyRecurringAccountTransferStep3(true);
    }


    /**
     * Verify Transfer Ending On Step 1 EDIT
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Transfer Ending on EDIT Step 1 Account Transfers")
    public void verifyTransfersEndingOnEDITAccountTransferStep1() throws Exception {
        makeATransfer.verifyTransferEndingOnEDITStep1();
    }

    /**
     * Click and Verify on Account Balance Card on Step-3
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click and Verify Account Balance Card on Step-3")
    public void clickAndVerifyAccountBalanceCardStep3() throws Exception {
        makeATransfer.clickOnAccountBalanceCardOnStep3();
    }

    /**
     * Clear Date Field
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Clear END Date field on Account Transfers Page")
    public void clearENDDateFieldOnAccountTransfer() throws Exception {
        makeATransfer.clearENDDateField();
    }

    /**
     * Click On Back To Transfer Activity Link
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Back To Transfer Activity Link")
    public void clickOnBackToTransferActivityLink() throws Exception {
        makeATransfer.clickOnBackToTransferActivity();
    }


    /**
     * Verify Over The Limit Transfer Same Day Step-3
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Same Day Over the Limit Transfer Step3")
    public void verifySameDayOverLimitTransferStep3() throws Exception {
        makeATransfer.verifySameDayOverLimitStep3();
    }

    /**
     * Verify Error Page and H001/H002 Error Code on Account Transfers Step-3
     * <p>
     * throws Exception
     */

    @QAFTestStep
    @When("Verify Error Banner and \"(.+)\" Error Code on Account Transfers Step-3")
    public void verifyErrorBannerStep2(String ErrorCode) throws Exception {
        makeATransfer.verifyErrorPageAndErrorCodeStep2(ErrorCode);
    }

    /**
     * Verify More than USD LIMIT Error Banner
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify More than USD Amount Limit Error Banner")
    public void verifyMoreThanUSDLimitErrBanner() throws Exception {
        makeATransfer.verifyMoreThanUSDAmountLimitErrorBanner();
    }

    /**
     * Verify More than USD Exchange LIMIT Error Banner
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify More than USD Exchange Limit Error Banner")
    public void verifyMoreThanUSDExchangeLimitErrBanner() throws Exception {
        makeATransfer.verifyMoreThanExchangeUSDLimitErrorBanner();
    }

    /**
     * Enter More than Account Balance Amount on Account Transfers Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter less than allowed limit Amount on Account Transfers Page")
    public void enterLessThanAllowedLimitAmountOnAccountTransfers() throws Exception {
        makeATransfer.enterAmountOnAccTrans("0.001",false);
    }

    /**
     * Click on 'Back to Account Transfers' Button
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on 'Back to Account Transfers' Button")
    public void clickOnBackToAccountTransfersButton() throws Exception {
        makeATransfer.clickOnBackToAccountTransfers();
    }

    /**
     * Verify Account Transfer Date value on Step-1
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Account Transfer Date value on Step-1")
    public void verifyAccountTransferDateOnStep1() throws Exception {
        makeATransfer.verifyAccountTransferDateOnStep1();
    }

    /**
     * Enter amount on Account Transfer page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter \"(.+)\" amount on Account Transfers Page")
    public void enterAmountOnAccountTransfers(String amount) throws Exception {
        makeATransfer.enterAmountOnAccTrans(amount,true);
    }

    /**
     * Verify Cross Currency InLine Error for amount
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Cross Currency InLine Error for amount")
    public void verifyCrossCurrencyInlineError() throws Exception {
        makeATransfer.verifyCrossCurrencyAmountInLineError();
    }

    @QAFTestStep
    @Then("^Verify and click Open an account button on Account Transfer Page$")
    public void verifyAndClickOpenAnAccountBtn() throws Exception {
        makeATransfer.verifyAndClickOpenNewBankAccountLinkAccountTransfersPage();
    }

    /**
     * Verify Content of Account Transfer Landing Page for SB Credit Card Login
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify the Content for Account Transfer Landing Page for SB Credit Card$")
    public void verifyContentOfLandingPageSBCreditCardLogin() throws Exception {
        makeATransfer.verifyContentOfAccTrfLandingPageSBCreditCardLogin();
    }

    /**
     * Verify Content of Account Transfer Landing Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("^Verify the Content for Account Transfer Landing Page$")
    public void verifyContentOfAcctTrfLandingPage() throws Exception {
        makeATransfer.verifyContentOfAccTrfLandingPage();
    }
}

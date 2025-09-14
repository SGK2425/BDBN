//Created by Vivek Gupta - 12th Oct 2021
package com.quantum.interfaces;

import java.time.LocalDate;

public interface MakeATransfersInterface {

    /**
     * Verify Account Transfer Landing Page for an Eligible Account
     */
    void verifyEligibleAccountTransfersPage() throws Exception;

    /**
     * Verify Account Transfers Landing Page for Ineligible Credit Card
     */
    void verifyInEligibleCreditAccountTransfersPage() throws Exception;

    /**
     * Verify Account Transfer Landing Page for an Non Eligible Account
     */
    void verifyNoEligibleAccountTransfersPage() throws Exception;

    /**
     * Verify Account Transfer Landing Page from Credit Card Transfers Link
     */
    void validateAccountTransferCreditCardTransfers() throws Exception;

    /**
     * Validate Minimum Payment and Statement Balance Buttons are hidden
     */
    void validatePaymentButtonsHidden() throws Exception;

    /**
     * Select USD Account In To on Account Transfer
     *
     * @param accountIndex - index of the USD Bank Account to select from API response
     */
    void selectUSDAccToAccountOnAccTrans(int accountIndex) throws Exception;

    /**
     * Select TO Account on Account Transfers
     *
     * @param accountIndex - index of the Bank Account to select from API response
     */
    void selectBankAccToAccountOnAccTrans(int accountIndex) throws Exception;

    /**
     * ENTER Amount on Account Transfers
     * @param amount - Amount of transfer
     * @param writeFlag - Amount Transferred to be be saved in accTrf object or not
     * TODO: accTrf object need to be modified as per Bill Pay
     */
    void enterAmountOnAccTrans(String amount,boolean writeFlag) throws Exception;

    /**
     * Select FREQUENCY on Account Transfers
     *
     * @param frequency - Frequency of Transfer to be selected (LocaleWeb.Frequency)
     */
    void selectAccountTransferFreq(String frequency, boolean editMode) throws Exception;

    /**
     * Select USD Account In From on Account Transfer
     *
     * @param accountIndex - index of the USD Bank Account to select from API response
     */
    void selectUSDAccFromAccountOnAccTrans(int accountIndex) throws Exception;

    /**
     * Select BANK_ACCOUNT FROM Account on Account Transfers
     *
     * @param accountIndex - index of the Bank Account to select from API response
     */
    void selectBankAccFromAccountOnAccTrans(int accountIndex) throws Exception;

    /**
     * Verify Insufficient Account Balance InLine Error
     */
    void verifyInsufficientAccountBalanceInLineError() throws Exception;

    /**
     * Verify Max Amount Error on Account Transfers Step-1
     */
    void verifyMaxAmountInLineError() throws Exception;

    /**
     * Verify Zero Amount InLine Error
     */
    void verifyZeroAmountInLineError() throws Exception;

    /**
     * Click On CONTINUE on Account Transfers
     */
    void clickOnContinueButton() throws Exception;

    /**
     * Verify From Account Mandatory InLine Error
     */
    void verifyMandatoryFromAccountInLineError() throws Exception;

    /**
     * Verify TO Account Mandatory InLine Error
     */
    void verifyMandatoryToAccountInLineError() throws Exception;

    /**
     * Verify Amount Mandatory InLine Error
     */
    void verifyMandatoryAmountInLineError() throws Exception;

    /**
     * Verify Inline Error when From and To Account are same
     */
    void verifySameToAndFromAccountInLineError() throws Exception;

    /**
     * Select CREDIT_CARD FROM Account on Account Transfers
     *
     * @param accountIndex - index of the CREDIT CARD to select from API response
     */
    void selectCCFromAccountOnAccTrans(int accountIndex) throws Exception;

    /**
     * Select Over the Limit CC on FROM Account Transfers
     */
    void selectOverLimitCCFromAccountOnAccTrans() throws Exception;

    /**
     * Select CREDIT_CARD To Account on Account Transfers
     *
     * @param accountIndex - index of the CREDIT CARD to select from API response
     */
    void selectCCToAccountOnAccTrans(int accountIndex) throws Exception;

    /**
     * Select Linked CREDIT_CARD FROM Account on Account Transfers
     * @param currency
     */
    void selectLinkedCCFromAccountOnAccTrans(String currency) throws Exception;

    /**
     * Select Linked CC in To Account Transfers
     */
    void selectLinkedCCToAccountOnAccTrans() throws Exception;

    /**
     * Select a CC that is not mentioned in Linked CC on Sheet
     */
    void selectNonLinkedCCToAccountOnAccTrans() throws Exception;

    /**
     * Verify Account Transfer Details on Step-1 Account Transfer after EDIT
     */
    void verifyStep1Values(String oneTime) throws Exception;

    /**
     * Verify EDIT Step-1 Existing Values
     */
    void verifyEditTakeOverStep1Values() throws Exception;

    /**
     * Select DATE on Account Transfers
     *
     * @param sDate            - Locale Date to be selected for Transfer
     * @param editTransferFlow - true if called from EDIT flow
     */
    void selectAccountTransferDate(LocalDate sDate, boolean editTransferFlow) throws Exception;

    /**
     * Verify MIN/MAX Selectable Date
     */
    void verifyMaxMinSelectableDate() throws Exception;

    /**
     * Click on Make a Transfer Tab on Account Transfers Page
     */
    void clickOnMakeATransferTab() throws Exception;

    /**
     * Cancel Any Transfer from BOS API before Starting - This in case script was terminated in prior run
     * Parameters amount and Frequency both should match for it to cancel the Scheduled transfer
     *
     * @param freq   - Frequency of the Transfer
     */
    void bosCancelActTransferBasedOnFrequency(String freq) throws Exception;

    /**
     * Wait For Account Transfers Page to Load
     */
    void waitForAccountTransfersToLoad() throws Exception;

    /**
     * Click on Transfer Activity Tab on Account Transfers Page
     */
    void clickOnTransferActivityTab() throws Exception;


    /**
     * Verify the Details Page for the row data
     */
    boolean isDetailsPageVerified() throws Exception;

    /**
     * Close the Details Modal
     */
    void closeDetailsModal() throws Exception;

    /**
     * Click on the Cancel Transfer Link on the Details Modal
     */
    void clickOnCancelTransferLink() throws Exception;

    /**
     * Get TO/FROM Account List from BOS API
     */
    void bosGetToFromAccountTransferList() throws Exception;

    /**
     * Verify Currency Amount updated Alert Banner on Step-1
     */
    void verifyNewAmountNewRateAlertOnStep1() throws Exception;

    /**
     * Verify Transfer Back Msg Box on Step-2
     */
    void verifyStep2TransferBackMsg() throws Exception;

    /**
     * Verify Account Transfer Step 2
     *
     * @param editTransferFlow - boolean - true when called from EDIT
     */
    void verifyAccountTransferStep2(boolean editTransferFlow) throws Exception;

    /**
     * Click On CONFIRM TRANSFER on Account Transfers
     */
    void clickOnTakeOverPrimaryButton() throws Exception;

    /**
     * Click On EXIT on Account Transfers
     */
    void clickOnTakeOverExit() throws Exception;

    /**
     * Click On LEAVE on Account Transfers
     */
    void clickOnOverlayLeave() throws Exception;

    /**
     * Click On STAY on Account Transfers
     */
    void clickOnOverlayStay() throws Exception;


    /**
     * Clear the Date Field INPUT field
     */
    void clearDateField() throws Exception;

    /**
     * Verify Date Mandatory InLine Error
     */
    void verifyMandatoryDateInLineError() throws Exception;


    /**
     * Select NO Ending Radio Button
     */
    void selectNOEndingRadioButton() throws Exception;

    /**
     * Select End Date Radio Button
     */
    void selectEndDateRadioButton() throws Exception;

    /**
     * Select End Date - From Calendar
     *
     * @param sDate - Local Date that needs to be selected
     */
    void selectAccountTransferEndDate(LocalDate sDate) throws Exception;

    /**
     * Select Number of Transfers Radio Button
     */
    void selectNumberOfTransferRadioButton() throws Exception;

    /**
     * Enter Number of Transfers
     *
     * @param numberOfTransfers - Number of Transfer value to be entered
     */
    void enterNumberOfTransfers(String numberOfTransfers) throws Exception;

    /**
     * Verify Heads-Up Title/Txt on Account Transfer Page
     */
    void verifyHeadsUpTxt() throws Exception;

    /**
     * Verify TakeOver is not Opened - Close it in case of Recovery
     */
    void verifyTakeoverNotOpened() throws Exception;

    /**
     * Enter End Date - In TXT Box
     *
     * @param sDate - Enter Date in TXT BOX
     */
    void enterAccountTransferEndDate(LocalDate sDate) throws Exception;

    /**
     * Verify Mandatory End Date Error
     */
    void verifyMandatoryEndDateInLineError() throws Exception;

    /**
     * Verify Invalid End Date Error
     *
     * @param isEditFlow
     */
    void verifyInvalidEndDateInLineError(boolean isEditFlow) throws Exception;

    /**
     * Verify Mandatory Number of Transfers Error
     */
    void verifyMandatoryNumberOfTransferInLineError() throws Exception;

    /**
     * Verify Invalid Number of Transfers Error
     */
    void verifyInvalidNumberOfTransferInLineError() throws Exception;

    /**
     * Verify Invalid Date Format Error of Transfers Error
     */
    void verifyInvalidFormatDateInLineError() throws Exception;

    /**
     * Enter Invalid Alphanumeric END Date - In TXT Box
     */
    void enterAlphanumericAccountTransferEndDate() throws Exception;

    /**
     * Verify Invalid END Date Format Error of Transfers Error
     */
    void verifyInvalidFormatEndDateInLineError() throws Exception;

    /**
     * Verify Mandatory First Transfer Date Error
     */
    void verifyMandatoryFirstTransferDateInLineError() throws Exception;

    /**
     * Verify Today's Once Type Account Transfer Step-3
     */
    void verifyTodayAccountTransferStep3() throws Exception;

    /**
     * Verify Recurring Type Account Transfer Step-3
     *
     * @param editTransferFlow - true if called from EDIT flow
     */
    void verifyRecurringAccountTransferStep3(boolean editTransferFlow) throws Exception;


    /**
     * Verify Transfer Ending Values and Label on Details Page
     */
    void verifyTransferEndingOnDetailsPage() throws Exception;

    /**
     * Cancel Any Transfer from BOS API if UI script Failed
     */
    void cancelTransferFromBOS() throws Exception;


    /**
     * Verify Future Dated Once Type Account Transfer Step-3
     *
     * @param editTransferFlow - true if called from EDIT flow
     */
    void verifyOneTimeFutureAccountTransferStep3(boolean editTransferFlow) throws Exception;


    /**
     * Verify Seeing is Believing MSG BOX Title and Txt on Step-2
     */
    void verifyStep2SeeingBelievingOnceMsgBox() throws Exception;

    /**
     * Verify Instant Transfer BOX Title and Txt on Step-3
     */
    void verifyStep3CCTransferMsgBox() throws Exception;

    /**
     * Verify Exchange MSG BOX Title and Txt on Step-1
     */
    void verifyStep1ExchangeBox() throws Exception;

    /**
     * Verify Exchange MSG BOX Title and Txt on Step-2
     */
    void verifyStep2ExchangeBox() throws Exception;

    /**
     * Verify Exchange MSG BOX Title and Txt on Step-3
     */
    void verifyStep3ExchangeBox() throws Exception;


    /**
     * Verify Account Balance To/From Card on Step-3
     */
    void verifyAccountBalanceCardsOnStep3() throws Exception;


    /**
     * Verify Default Currency Drop Down
     */
    void verifyCrossCurrencyDropDown() throws Exception;

    /**
     * Select USD/US in Currency Drop Down
     */
    void selectUSDInCurrencyDropDown() throws Exception;

    /**
     * Select CAD/CA in Currency Drop Down
     */
    void selectCADInCurrencyDropDown() throws Exception;

    /**
     * Verify Estimated Amount and Exchange Rate Messages
     */
    void verifyEstAmountAndExchangeRateStep1() throws Exception;

    /**
     * Verify Dismiss Banner on Step-2 Account Transfer
     */
    void verifyTakeOverDismissBanner() throws Exception;

    /**
     * Click on EDIT Button on Step-2 Account Transfer
     */
    void clickOnEditTransfer() throws Exception;


    /**
     * Verify Cross Currency Step-3
     */
    void verifyCrossCurrencyAccountTransferStep3() throws Exception;

    /**
     * Verify Account Balance To/From Card on Step-3 Getting Balance from BOS API
     */
    void verifyAccountBalanceCardsFromAPIOnStep3() throws Exception;

    /**
     * Verify Error Page and P05 Error Code on Account Transfers Step-3 Account Transfers
     *
     * @param errorCode
     * @param errorTxt
     * @param errorHdr
     */
    void verifyErrorPageAccountTransferStep3(String errorCode, String errorTxt, String errorHdr) throws Exception;

    /**
     * Verify Money Ready Msg Box on Step-3 Account Transfers
     */
    void verifyStep3MoneyReadyBox() throws Exception;

    /**
     * Verify Seeing is Believing Scheduled Txt Msg Box on Step-3 Account Transfers
     */
    void verifyStep2SeeingBelievingScheduledMsgBox() throws Exception;


    /**
     * Verify Over Limit Msg Box on Account Transfers Step-2
     */
    void verifyStep2OverLimitBox() throws Exception;


    /**
     * Click on Edit Transfer Link on Details page
     */
    void clickOnEditTransferLinkDetailsPage() throws Exception;


    /**
     * Verify EDIT Step-1 Existing Transfer Ending Values
     */
    void verifyTransferEndingOnEDITStep1() throws Exception;

    /**
     * Click on Account Balance Card
     */
    void clickOnAccountBalanceCardOnStep3() throws Exception;

    /**
     * Clear the END Date Field INPUT field
     */
    void clearENDDateField() throws Exception;

    /**
     * Click on Back to Transfer Activity Link
     */
    void clickOnBackToTransferActivity() throws Exception;

    /**
     * Verify Same Day Over the Limit Step-3
     */
    void verifySameDayOverLimitStep3() throws Exception;

    /**
     * Verify More than USD Amount Limit ERROR Step1
     */
    void verifyMoreThanUSDAmountLimitErrorBanner() throws Exception;

    /**
     * Verify More than USD Exchange Limit ERROR Step1
     */
    void verifyMoreThanExchangeUSDLimitErrorBanner() throws Exception;

    /**
     * Verify Invalid Amount Inline Step1
     */
    void verifyInvalidAmountInLineError() throws Exception;

    /**
     * Enter an account Transfer Date
     *
     * @param sDate - English/French Format Date
     */
    void enterAccountTransferDate(String sDate) throws Exception;

    /**
     * Verify Recurring Transfer Date cannot be Past/Today Inline Error
     *
     * @param isEditFlow - True/False - depending on context of the call
     */
    void verifyRecurTransferDateCannotBeTodayOrPastError(boolean isEditFlow) throws Exception;

    /**
     * Verify Transfer Date cannot be after End Date Error
     *
     * @param isEditFlow - True/False - depending on context of the call
     */
    void verifyTransferDateAfterEndDateError(boolean isEditFlow) throws Exception;

    /**
     * Verify Transfer Date cannot be Past Inline Error
     */
    void verifyTransferDateCannotBePastError() throws Exception;

    /**
     * Verify Transfer Date cannot be greater than 30 Yrs Error
     */
    void verifyTransferDateGreaterThan30YearsError() throws Exception;

    /**
     * Verify Transfer End Date cannot be greater than 30 Yrs Error
     */
    void verifyTransferEndDateGreaterThan30YearsError() throws Exception;

    /**
     * Verify Estimated Amount and Exchange rate on TakeOver
     */
    void verifyEstAmountAndExchangeRateOnTakeOver() throws Exception;

    /**
     * Click on Back To Account Transfers page on Error page
     */
    void clickOnBackToAccountTransfers() throws Exception;

    /**
     * Verify Account Transfer Date on Step-1
     */
    void verifyAccountTransferDateOnStep1() throws Exception;

    /**
     * Verify Cross Currency Inline Error when From and To CC/LOC Account when amount is less than 10 or greater than 45000
     */
    void verifyCrossCurrencyAmountInLineError() throws Exception;

    /**
     * Select LOC in FROM Account on Account Transfers
     *
     * @param accountIndex - index of the LOC to select from API response
     */
    void selectLOCFromFromAccountOnAccTrans(int accountIndex) throws Exception;

    /**
     * Verify Account Transfer CC to CC or LOC to LOC Error on Step-2 for H001 Banner
     */
    void verifyErrorPageAndErrorCodeStep2(String ErrorCode) throws Exception;

    /**
     * Verify Account Transfer Landing Page for a Small business Non Eligible Account
     */
    void verifySBNoEligibleAccountTransfersPage() throws Exception;

    /**
     * Verify and click on Open an Account link on Account Transfer Page
     * @throws Exception
     */
    void verifyAndClickOpenNewBankAccountLinkAccountTransfersPage()throws Exception;

    /**
     * Verify Content of Account Transfer Landing Page for SB Credit Card Login
     */
    void verifyContentOfAccTrfLandingPageSBCreditCardLogin() throws Exception;

    /**
     * Verify Content of Account Transfer Landing Page
     */
    void verifyContentOfAccTrfLandingPage() throws Exception;
}

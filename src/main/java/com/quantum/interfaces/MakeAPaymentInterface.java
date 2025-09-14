//Created by Vivek Gupta - 12th Oct 2021
package com.quantum.interfaces;

import org.openqa.selenium.WebElement;

import java.time.LocalDate;

public interface MakeAPaymentInterface {

    /**
     * Click on Make a Payment Tab and Check Header
     */
    void clickOnMakeAPaymentTab() throws Exception;

    /**
     * Verify the Additional Info card on the Make a Payment Tab
     */
    void verifyAdditionalInfoOnMakeAPaymentTab() throws Exception;

    /**
     * Verify Payee CARD information corresponding to the API response
     * throws Exception
     */
    void verifyPayeeCardOnMakeAPayment() throws Exception;

    /**
     * Verify Add a Payee Section on Make A Payment Tab
     * <p>
     * throws Exception
     */
    void verifyAddAPayeeSectionOnMakeAPayment() throws Exception;

    /**
     * Click on Add Payee Link
     */
    void clickOnAddPayeeLink() throws Exception;

    /**
     * Verify the Latest 3 Payment History are seen on the Landing Page
     * <p>
     * throws Exception
     */
    void verifyRecentPaymentHistoryOnLandingPage() throws Exception;

    /**
     * Verify the Payment History Table is seen when we click on Full Payment History Link
     * <p>
     * throws Exception
     */
    void verifyPaymentHistPageLoadsOnClickLink() throws Exception;

    /**
     * Select A Payee on the Bill Payment
     *
     * @param payeeIndex - Index of the Payee to be selected
     */
    void selectPayeeOnBillPayment(int payeeIndex) throws Exception;

    /**
     * Verify Newly added Payee
     *
     * @param payeeNickName
     * @param payeeAccountNumber
     * @param isPayeeMasked
     */
    void verifyNewPayee(String payeeNickName, String payeeAccountNumber, boolean isPayeeMasked) throws Exception;

    /**
     * Verify All Tabs expected on Bill Payment Tab are loaded
     */
    void verifyForBillPaymentTabsToLoad() throws Exception;

    /**
     * Click on Payment Activity Tab and Check Header
     */
    void clickOnPaymentActivityTab() throws Exception;

    /**
     * Via BOS API, Get the List of Payee For the given Customer
     * throws Exception
     */
    void bosGetPayeeList() throws Exception;

    /**
     * Verify Payment Activity Tab Content
     * <p>
     * throws Exception
     */
    void verifyPaymentActivityTab() throws Exception;

    /**
     * Verify the Payee Card Shown on Cancel Payment Modal
     * <p>
     * throws Exception
     *
     * @param referenceNumber
     */
    void verifyPayeeCardOnDetailsPage(String referenceNumber) throws Exception;

    /**
     * User is on Payment Activity Tab Under Bill Payment Hub Page
     * <p>
     * throws Exception
     */
    void userOnPaymentActivityTab() throws Exception;

    /**
     * User Click on Investigate Payment Link From Payment Activity Tab Under Bill Payment Hub Page
     * <p>
     * throws Exception
     */
    void userClickOnInvestigatePaymentLink() throws Exception;

    /**
     * Verify Bill Payment TakeOver is not Opened - Close it in case of Recovery
     */
    void verifyBillPaymentTakeoverNotOpened() throws Exception;

    /**
     * Verify Payee Card on the Various Steps
     *
     * @param payeeCard          - PayeeCard Element
     * @param payeeName          - Payee Name expected
     * @param payeeAccountNumber - Payee Account Number
     * @param lastPaymentDate    - Payee Last Payment Date
     * @param lastPaymentAmount  - Payee Last Payment Amount
     * @param nextPaymentDate    - Payee next Payment Date
     * @param nextPaymentAmount  - Payee next Payment Amount
     */
    String validatePayeeCard(WebElement payeeCard, String payeeName, String payeeAccountNumber) throws Exception;

    /**
     * Verify Payee Last Payment Note on the Various Steps
     *
     * @param payeeName          - Payee Name expected
     * @param lastPaymentDate    - Payee Last Payment Date
     * @param lastPaymentAmount  - Payee Last Payment Amount
     * @param nextPaymentDate    - Payee next Payment Date
     * @param nextPaymentAmount  - Payee next Payment Amount
     */
    void validatePayeeLastPaymentNote(String payeeCardTxt, String payeeName, String lastPaymentDate, String lastPaymentAmount, String nextPaymentDate, String nextPaymentAmount) throws Exception;

    /**
     * Select A BANK_ACCOUNT from which payment will made on the Bill Payment
     *
     * @param accountIndex - Index of the BANK_ACCOUNT to be selected
     */
    void selectBankAccFromAccountOnBillPayment(int accountIndex) throws Exception;

    /**
     * Select CC based on index in FROM Account on Bill Payment
     *
     * @param accountIndex - CC Index to be selected
     */
    void selectCCFromAccountOnBillPay(int accountIndex) throws Exception;

    /**
     * Select LOC based on index in FROM Account on Bill Payment
     *
     * @param accountIndex - Index to be selected
     */
    void selectLOCFromAccountOnBillPay(int accountIndex) throws Exception;

    /**
     * Verify Step-1 Values when click on EDIT on STEP-2
     */
    void verifyStep1OriginalValuesOnEDITClickOnStep2() throws Exception;

    /**
     * Verify Bill Payment Step 1
     */
    void verifyBillPaymentStep1() throws Exception;

    /**
     * Enter Payment Amount on Bill Payment
     *
     * @param amount - Bill Payment Amount
     */
    void enterAmountOnBillPayment(String amount) throws Exception;

    /**
     * Select Payment Frequency
     *
     * @param frequency - Bill Payment Frequency
     */
    void selectBillPaymentFreq(String frequency) throws Exception;

    /**
     * Select Payment Date
     *
     * @param sDate - Bill Payment Date
     */
    void selectBillPaymentDate(LocalDate sDate) throws Exception;

    /**
     * Click on TakeOver Primary Button
     */
    void clickOnTakeOverPrimaryButton() throws Exception;

    /**
     * Verify Bill Payment Step 2
     */
    void verifyBillPaymentStep2() throws Exception;

    /**
     * Verify SameDay Bill Payment Step 3
     */
    void verifySameDayBillPaymentStep3() throws Exception;

    /**
     * Verify Account Balance Card Bill Payment
     */
    void verifyAccountBalanceCardsFromAPI() throws Exception;

    /**
     * Cancel Any existing Bill Payment in Payment History with default Amount
     */
    void bosCancelDefaultBillPaymentHistoryBasedOnAmt(String amount) throws Exception;

    /**
     * Cancel Bill Payment created in Payment History if any UI validation failed
     */
    void cancelHistoricalBillPayFromBOS() throws Exception;

    /**
     * Cancel Scheduled Bill Payment created in Upcoming Bill Payments from BOS
     */
    void bosCancelScheduledDefaultBillPayment(String amount, String freq) throws Exception;

    /**
     * Cancel Bill Payment created in Scheduled Payments if any UI validation failed
     */
    void cancelScheduledBillPayFromBOS() throws Exception;

    /**
     * Click on PayeeActivity Link on DETAILS
     */
    void clickOnPayeeActivityLinkOnDetails() throws Exception;

    /**
     * Select End Date Radio Button
     */
    void selectEndDateRadioButton() throws Exception;

    /**
     * Select Bill Payment End Date
     *
     * @param sDate - Date that needs to be selected
     */
    void selectBillPaymentEndDate(LocalDate sDate) throws Exception;

    /**
     * Verify Recurring Bill Payment Step-3
     */
    void verifyRecurringBillPaymentStep3() throws Exception;

    /**
     * Select Number of Payments Radio Button
     */
    void selectNumberOfPaymentsRadioButton() throws Exception;

    /**
     * Enter Number of Payments on Number of Payments Input Box
     *
     * @param numberOfPayments - Number of Payments
     */
    void enterNumberOfPayments(String numberOfPayments) throws Exception;


    /**
     * Select NO ENDING Radio Button
     */
    void selectNOEndingRadioButton() throws Exception;

    /**
     * Verify From Account Mandatory InLine Error
     */
    void verifyMandatoryFromAccountInLineError() throws Exception;

    /**
     * Verify Amount Mandatory InLine Error
     */
    void verifyMandatoryAmountInLineError() throws Exception;

    /**
     * Verify Max Amount Error on Bill Payment Step
     */
    void verifyMaxAmountInLineError() throws Exception;

    /**
     * Verify Insufficient Account Balance InLine Error
     */
    void verifyInsufficientAccountBalanceInLineError() throws Exception;

    /**
     * Verify Zero Amount InLine Error
     */
    void verifyZeroAmountInLineError() throws Exception;

    /**
     * Verify Invalid Amount InLine Error
     */
    void verifyInvalidAmountInLineError() throws Exception;

    /**
     * Verify MIN/MAX Selectable Date
     */
    void verifyMaxMinSelectableDate() throws Exception;

    /**
     * Clear the Date Field INPUT field
     */
    void clearDateField() throws Exception;

    /**
     * Verify Date Mandatory InLine Error
     */
    void verifyMandatoryDateInLineError() throws Exception;

    /**
     * Enter Bill Payment Date - In TXT Box
     *
     * @param sDate
     */
    void enterBillPaymentDate(String sDate) throws Exception;

    /**
     * Verify Invalid Date Format Error
     */
    void verifyInvalidFormatDateInLineError() throws Exception;

    /**
     * Verify Mandatory First Payment Date Error
     */
    void verifyMandatoryFirstPaymentDateInLineError() throws Exception;

    /**
     * Verify Mandatory End Date Error
     */
    void verifyMandatoryEndDateInLineError() throws Exception;

    /**
     * Enter End Date - In TXT Box
     *
     * @param sDate - Enter Date in TXT BOX
     */
    void enterBillPaymentEndDate(LocalDate sDate) throws Exception;

    /**
     * Verify Invalid End Date Error
     *
     * @param isEditFlow
     */
    void verifyInvalidEndDateInLineError(boolean isEditFlow) throws Exception;

    /**
     * Enter Invalid Alphanumeric END Date - In TXT Box
     */
    void enterAlphanumericBillPaymentEndDate() throws Exception;

    /**
     * Verify Invalid END Date Format Error of Transfers Error
     */
    void verifyInvalidFormatEndDateInLineError() throws Exception;

    /**
     * Verify Mandatory Number of Payments Error
     */
    void verifyMandatoryNumberOfPaymentsInLineError() throws Exception;

    /**
     * Verify Invalid Number of Transfers Error
     */
    void verifyInvalidNumberOfPaymentsInLineError() throws Exception;

    /**
     * Verify Add Payee TakeOver
     */
    void verifyAddPayeeTakeOver() throws Exception;

    /**
     * Enter Search Payee Char
     */
    void enterSearchPayeeChar(String inputTxt) throws Exception;

    /**
     * Verify Predictive Search Result
     *
     * @param matchCount - If API count should be matched
     */
    void verifyPredictiveSearchResults(boolean matchCount) throws Exception;

    /**
     * Clear Search Payee Input box
     */
    void clearSearchPayeeInput() throws Exception;

    /**
     * Remove Specific Character from END
     *
     * @param numberOfChar - Number of Char from end to be deleted
     */
    void removeXCharFromPayeeInput(String numberOfChar) throws Exception;

    /**
     * Select exact match Searched Payee
     */
    void selectSearchedPayee() throws Exception;

    /**
     * Enter Payee Account Number
     */
    void enterPayeeAccountNumber(String accountNumber, boolean maskedPayee) throws Exception;

    /**
     * Enter Payee Nick Name
     */
    void enterPayeeNickName(String payeeNickName) throws Exception;

    /**
     * Click on Add Payee Button on TakeOver
     */
    void clickAddPayeeOnTakeOver() throws Exception;

    /**
     * Delete Newly added Payee
     */
    void deletePayee(String billerID, String accountNumber, boolean isMasked) throws Exception;

    /**
     * Set Biller ID for the Payee in Bill Payment Object
     */
    void setPayeeBillerID(String payeeBillerID) throws Exception;

    /**
     * Verify Payee Drop Down List
     */
    void verifyPayeeDropDownList() throws Exception;

    /**
     * Select Choose A Payee on Payee Drop Down List
     */
    void selectChooseAPayee() throws Exception;

    /**
     * Verify Payee Card disappears and Payee Mandatory Error
     */
    void verifyPayeeMandatoryError() throws Exception;

    /**
     * Click on EDIT Payment Button
     */
    void clickOnEditPayment() throws Exception;

    /**
     * Verify Original Details on EDIT TakeOver
     */
    void verifyEditTakeOverStep1Values(String referenceNumber) throws Exception;

    /**
     * Verify Payee Card with no last/next Payment details
     */
    void payeeCardValidationNoPaymentInfo(WebElement payeeCard, String payeeName, String payeeAccountNumber) throws Exception;

    /**
     * Verify Payment Ending Details on EDIT TakeOver
     *
     * @param referenceNumber
     */
    void verifyPaymentEndingOnEDITTakeOver(String referenceNumber) throws Exception;

    /**
     * Clear Amount field Input box
     */
    void clearAmountField() throws Exception;

    /**
     * Click on EXIT button on TakeOver
     */
    void clickOnTakeOverExit() throws Exception;

    /**
     * Click on LEAVE button on TakeOver
     */
    void clickOnTakeOverLeave() throws Exception;

    /**
     * Click on STAY button on TakeOver
     */
    void clickOnTakeOverStay() throws Exception;

    /**
     * Clear END Date field Input box
     */
    void clearENDDateField() throws Exception;

    /**
     * Verify Last Day of the Month Payment Txt
     */
    void verifyLastDayOfMonthHeadsUpTxt() throws Exception;

    /**
     * Enter Duplicate Payee NickName on Add Payee Modal
     */
    void enterDuplicatePayeeNickNameOnAddPayee() throws Exception;

    /**
     * Enter Invalid Payee NickName Error on Add Payee Modal
     */
    void verifyInvalidNickNameInLineError() throws Exception;

    /**
     * Click on Pre-Authorized payment 'LearnMore' link
     */
    void clickOnPreAuthPaymentLink() throws Exception;

    /**
     * Verify Pre-Authorized payment 'LearnMore' link Navigation
     */
    void verifyPreAuthPaymentLinkNavigation() throws Exception;

    /**
     * Verify Bill Payment TakeOver is open and From Account is prefilled
     *
     * @param productName
     * @param productIndex
     */
    void verifyBillPaymentTakeoverFromAccountPrefilled(String productName, String productIndex) throws Exception;

    /**
     * Select A Payee from dropdown on the Bill Payment takeover
     *
     * @param payeeIndex - Index of the Payee to be selected
     */
    void selectPayeeFromDropDownOnTakeOver(int payeeIndex) throws Exception;

    /**
     * Verify Payment Date cannot be Past Inline Error
     */
    void verifyPastDateInLineError() throws Exception;

    /**
     * Verify Recurring Payment Date cannot be Past/Today Inline Error
     *
     * @param isEditFlow - True/False - depending on context of the call
     */
    void verifyRecurringPaymentDateCannotBeTodayOrPastInLineError(boolean isEditFlow) throws Exception;

    /**
     * Verify Payment Date cannot be greater than 30 Yrs Error
     */
    void verifyPaymentDateGreaterThan30YrInLineError() throws Exception;

    /**
     * Verify Recurring Payment Date cannot after End Date Inline Error
     *
     * @param isEditFlow - True/False - depending on context of the call
     */
    void verifyPaymentDateAfterEndDateInLineError(boolean isEditFlow) throws Exception;

    /**
     * Verify Payment End Date cannot be greater than 30 Yrs Error
     */
    void verifyEndDateGreaterThan30YrInLineError() throws Exception;

    /**
     * Bill Payment Transaction Object submission
     */
    void addBillPaymentTransaction() throws Exception;

    /**
     * Enter Amount on the Edit Bill Payment Page & update the Bill Payment Transaction Object
     *
     * @param referenceNumber
     * @param amount
     * @throws Exception
     */
    void enterAmountOnEditBillPayment(String referenceNumber, String amount) throws Exception;

    /**
     * Select Frequency on the Edit Bill Payment Page & update the Bill Payment Transaction Object
     *
     * @param referenceNumber
     * @param frequency
     * @throws Exception
     */
    void selectBillPaymentFreqOnEdit(String referenceNumber, String frequency) throws Exception;

    /**
     * Select Payment Date on the Edit Bill Payment Page & update the Bill Payment Transaction Object
     *
     * @param referenceNumber
     * @param sDate
     * @throws Exception
     */
    void selectBillPaymentDateOnEdit(String referenceNumber, LocalDate sDate) throws Exception;

    /**
     * Select No Ending Radio Button on the Edit Bill Payment Page & update the Bill Payment Transaction Object
     *
     * @param referenceNumber
     * @throws Exception
     */
    void selectNOEndingRadioButtonOnEditBillPayment(String referenceNumber) throws Exception;

    /**
     * Verify Step-2 on Edit Bill Payment
     *
     * @param referenceNumber
     * @throws Exception
     */
    void verifyEditBillPaymentStep2(String referenceNumber) throws Exception;

    /**
     * Verify Step-3 of Recurring Payment on Edit Bill Payment
     *
     * @param referenceNumber
     * @throws Exception
     */
    void verifyRecurringEditBillPaymentStep3(String referenceNumber) throws Exception;

    /**
     * Select Payment End Date on Edit Bill Payment Page & update the Bill Payment Transaction Object
     *
     * @param referenceNumber
     * @param sDate
     * @throws Exception
     */
    void selectBillPaymentEndDateOnEditPage(String referenceNumber, LocalDate sDate) throws Exception;

    /**
     * Enter Number of Payments on Edit Bill Payment Page & update the Bill Payment Transaction Object
     *
     * @param referenceNumber
     * @param numberOfPayments
     * @throws Exception
     */
    void enterNumberOfPaymentsOnEditPayment(String referenceNumber, String numberOfPayments) throws Exception;

    /**
     * Verify SameDay Edit Bill Payment Step-3 screen
     *
     * @param referenceNumber
     * @throws Exception
     */
    void verifySameDayEditBillPaymentStep3(String referenceNumber) throws Exception;

    /**
     * Click on Make Another Payment Button
     *
     * @throws Exception
     */
    void clickOnMakeAnotherPaymentButton() throws Exception;

    /**
     * Select the linked credit card in From Account on Bill Payment Takeover
     *
     * @throws Exception
     * @param currency
     */
    void selectLinkedCCFromAccountOnBillPayment(String currency) throws Exception;

    /**
     * Verify Error Screen on the Bill Payment Step-3
     *
     * @param errorCode
     * @param errorTxt
     * @param errorHdr
     * @throws Exception
     */
    void verifyErrorPageBillPaymentStep3(String errorCode, String errorTxt, String errorHdr) throws Exception;

    /**
     * Click on Back to Bill Payments Button
     *
     * @throws Exception
     */
    void clickOnBackToBillPaymentsButton() throws Exception;

    /**
     * Click on Cancel on Add Payee
     *
     * @throws Exception
     */
    void clickOnCancelButtonOnAddPayee() throws Exception;

    /**
     * Click on Leave Button on Add Payee
     *
     * @throws Exception
     */
    void clickOnLeaveButtonOnExitAddPayee() throws Exception;

    /**
     * Verify Open An account Landing Page on Bill Payment
     *
     * @throws Exception
     */
    void verifyOpenAnAccountStateLandingPage() throws Exception;

    /**
     * Verify Bill Payment Date on Step-1
     *
     * @throws Exception
     */
    void verifyBillPaymentDateOnStep1() throws Exception;

    /**
     * Enter a Valid Bill Payment Date on Step-1
     *
     * @throws Exception
     */
    void enterValidBillPaymentDate(LocalDate sDate) throws Exception;

    /**
     * Click Show More Payee
     *
     * @throws Exception
     */
    void clickShowMorePayee() throws Exception;

    /**
     * Verify the Content for Bill Payment Landing Page for SB Credit Card Login
     *
     * @throws Exception
     */
    void verifyContentForBillPymtLandingPageSBCreditCardLogin() throws Exception;

    /**
     * Verify the Content for Bill Payment Landing Page
     *
     * @throws Exception
     */
    void verifyContentForBillPymtLandingPage() throws Exception;

    //TODO: Temp hack until PCI team suppresses this overlay for Mobile in July 2023 release
    /**
     * Click on Close Help Button on Make a Payment Page
     *
     * @throws Exception
     */
    void userClickOnCloseHelpLink() throws Exception;
}

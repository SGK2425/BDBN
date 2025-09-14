package com.quantum.interfaces;

public interface ManageCashAdvanceInterface {

    /**
     * Fetch all the eligible accounts that should be displayed in Credit card account dropdown from API
     * @throws Exception
     */
    void getAccountsEligibleInCreditCardDropdown() throws Exception;

    /**
     * Verify content on Manage Cash Advance Preference Step 1
     * @throws Exception
     */
    void verifyManageCashAdvanceStep1Content() throws Exception;

    /**
     * Select a mastercard from the list of cards returned from the API
     * @throws Exception
     */
    void selectCreditcardInManageCashAdvanceForm() throws Exception;

    /**
     * Verify user is on Step X of Manage Cash Advance Preference
     * @param currentStep
     * @throws Exception
     */
    void verifyUserIsOnStepXOfManageCashAdvance(int currentStep) throws Exception;

    /**
     * Verify Cancel banner is on Step X of Manage Cash Advance Preference
     * @param currentStep
     * @throws Exception
     */
    void verifyCancelBannerManageCashAdvanceStepX(int currentStep) throws Exception;

    /**
     * Verify user clicks "Leave" button on Step X of Manage Cash Advance Preference
     * @param currentStep
     * @throws Exception
     */
    void clickOnLeaveButtonManageCashAdvanceStepX(int currentStep) throws Exception;

    /**
     * Verify user clicks "Stay" button on Step X of Manage Cash Advance Preference
     * @param currentStep
     * @throws Exception
     */
    void clickOnStayButtonManageCashAdvanceStepX(int currentStep) throws Exception;

    /**
     * Verify user clicks "Cancel" button on Step X of Manage Cash Advance Preference
     * @param currentStep
     * @throws Exception
     */
    void clickOnCancelButtonManageCashAdvanceStepX(int currentStep) throws Exception;

    /**
     * Select radio button based on the input selection parameter passed for "Would you like to restrict cash advances on this credit card?" on Step 1
     * @param option
     * @throws Exception
     */
    void selectRestrictCashAdvanceQuestion(String option) throws Exception;

    /**
     * Select checkbox based on the input selection parameter passed for "Choose your cash advance preferences for this card." on Step 1
     * @param option
     * @throws Exception
     */
    void selectCashAdvancePreferenceQuestion(String option) throws Exception;

    /**
     * Select radio button on the input selection parameter passed for "Would you like to limit the total dollar amount for daily cash advances for this credit card?"
     * and Would you like to limit the number of daily cash advances? on Step 1
     * @param optionDollarAmt
     * @param optionNoOfCashAdv
     * @throws Exception
     */
    void selectDailyLimitsCashAdvance(String optionDollarAmt, String optionNoOfCashAdv) throws Exception;

    /**
     * Select radio button on the input selection parameter passed for "Would you like to limit the total dollar amount for cash advances over a statement period for the chosen card?"
     * and Would you like to limit the number of cash advances per statement period? on Step 1
     * @param optionDollarAmt
     * @param optionNoOfCashAdv
     * @throws Exception
     */
    void selectMonthlyStatementPeriodLimits(String optionDollarAmt, String optionNoOfCashAdv) throws Exception;

    /**
     * Enter amount in Daily limits section.
     * @param amount
     * @throws Exception
     */
    void enterAmountInDailyLimits(String amount) throws Exception;

    /**
     * Enter Number of Cash advances in Daily limits section.
     * @param number
     * @throws Exception
     */
    void enterNumOfCashAdvanceInDailyLimits(String number) throws Exception;

    /**
     * Enter amount in Monthly statement period limits section.
     * @param amount
     * @throws Exception
     */
    void enterAmountInMonthlyStatementLimits(String amount) throws Exception;

    /**
     * Enter Number of Cash Advances in Monthly statement period limits section.
     * @param number
     * @throws Exception
     */
    void enterNumOfCashAdvanceInMonthlyStatementLimits(String number) throws Exception;

    /**
     * Verify Content on Step 2 for the selected request type in Step 1.
     * @param requestType
     * @throws Exception
     */
    void verifyStep2ManageCashAdvance(String requestType) throws Exception;

    /**
     * Verify the Daily Limits section on Step 2 based on the input on Step 1
     * @param dollarAmtOption
     * @param noOfCashAdvOption
     * @throws Exception
     */
    void verifyDailyLimitsOnStep2(String dollarAmtOption, String noOfCashAdvOption) throws Exception;

    /**
     * Verify content on Step 3 of Manage Cash Advance Preferences based on Request type
     * @param requestType
     * @throws Exception
     */
    void verifyManageCashAdvanceStep3(String requestType) throws Exception;

    /**
     * Verify the Daily limits section on Step 3 based on the input on Step 1
     * @param dollarAmtOption
     * @param noOfCashAdvOption
     * @throws Exception
     */
    void verifyDailyLimitsOnStep3(String dollarAmtOption, String noOfCashAdvOption) throws Exception;

    /**
     * Verify the Monthly statement period limits section on Step 2 based on the input on Step 1
     * @param dollarAmtOption
     * @param noOfCashAdvOption
     * @throws Exception
     */
    void verifyMonthlyLimitsOnStep2(String dollarAmtOption, String noOfCashAdvOption) throws Exception;

    /**
     * User clicks Primary button on Manage Cash Advance Step X
     * @param currentStep
     * @throws Exception
     */
    void clickPrimaryButtonOnStepXOfManageCashAdv(int currentStep) throws Exception;

    /**
     * User clicks Edit button on Manage Cash Advance Step 2
     * @throws Exception
     */
    void clickEditBtnOnStep2ManageCashAdvancePref() throws Exception;

    /**
     * Verify the Monthly statement period limits section on Step 3 based on the input on Step 1
     * @param dollarAmtOption
     * @param noOfCashAdvOption
     * @throws Exception
     */
    void verifyMonthlyLimitsOnStep3(String dollarAmtOption, String noOfCashAdvOption) throws Exception;

    /**
     * Verify the Errors on Manage Cash Advance Preference Step 1
     * @throws Exception
     */
    void verifyManageCashAdvPrefErrors() throws Exception;
}
package com.quantum.interfaces;

public interface SendWUMoneyTransferInterface {
    /**
     * Fetch all the data from API that is required for execution
     * @throws Exception
     */
    void setupExecutionDataForWU() throws Exception;

    /**
     * Verify the content on Send Western Union Money Transfer Step 1
     * @throws Exception
     */
    void validateSendMoneyTransferStep1Content() throws Exception;

    /**
     * Verify User is on Send Western Union Money Transfer Step 1
     * @throws Exception
     */
    void verifyUserIsOnSendWUStep1() throws Exception;

    /**
     * Verify User select Account in the Send Western Union Form
     * @throws Exception
     */
    void selectAccountInSendWUForm() throws Exception;

    /**
     * Select currency from the Currency dropdown
     * @throws Exception
     */
    void selectCurrencyInSendWUForm() throws Exception;

    /**
     * Get the currency code from the API for the selected Currency
     * @throws Exception
     */
    void getCurrencyCodeForSelectedCurrency() throws Exception;

    /**
     * Verify the content after selecting Currency from the dropdown
     * @throws Exception
     */
    void verifyCurrencySelectionContent() throws Exception;

    /**
     * Verify User select Country in the Send Western Union Form
     * @param countryToBeSelected
     * @throws Exception
     */
    void selectCountryFromDropdownInSendWUForm(String countryToBeSelected) throws Exception;

    /**
     * Verify restriction message in the Send Western Union Form
     * @throws Exception
     */
    void verifyRestrictionMessage() throws Exception;

    /**
     * Verify User select Province and City in the Send Western Union Form
     * @throws Exception
     */
    void selectProvinceAndCityOnSendWU() throws Exception;

    /**
     * Enter Amount in You're sending field
     * @param amount
     * @throws Exception
     */
    void enterAmountInSenderCurrencyInput(String amount) throws Exception;

    /**
     * Enter amount in They're Receiving field
     * @param amount
     * @throws Exception
     */
    void enterAmountInDestinationCurrencyInput(String amount) throws Exception;

    /**
     * Verify the exchnage details displayed
     * @param amount
     * @param destination
     * @throws Exception
     */
    void verifyExchangeCTAFunctionality(String amount, String destination) throws Exception;

    /**
     * Enter promo code in the Promotion code field
     * @param promoCode
     * @throws Exception
     */
    void enterPromoCode(String promoCode) throws Exception;

    /**
     * Get the Exchange Rate details
     * @param amount
     * @param source
     * @throws Exception
     */
    void getExchangeDetails(String amount, String source) throws Exception;

    /**
     * Verify the Promo Discount displayed
     * @param amount
     * @param source
     * @throws Exception
     */
    void verifyPromoCode(String amount, String source) throws Exception;

    /**
     * Enter the first name in Recipient's First Name field
     * @param firstName
     * @throws Exception
     */
    void enterRecipientFirstNameWU(String firstName) throws Exception;

    /**
     * Enter the last name in Recipient's Last Name field
     * @param lastName
     * @throws Exception
     */
    void enterRecipientLastNameWU(String lastName) throws Exception;

    /**
     * Enter Recipient's Email address
     * @param email
     * @throws Exception
     */
    void enterRecipientEmailWU(String email) throws Exception;

    /**
     * Click on Notify checkbox
     * @throws Exception
     */
    void clickNotifyCheckbox() throws Exception;

    /**
     * Verify the Security Question section based on the SecurityType returned from the API
     * @throws Exception
     */
    void verifySecurityQuestionSection() throws Exception;

    /**
     * Enter Security Question
     * @param question
     * @throws Exception
     */
    void enterSecurityQuestionWU(String question) throws Exception;

    /**
     * Enter Security Answer
     * @param answer
     * @throws Exception
     */
    void enterSecurityAnswerWU(String answer) throws Exception;

    /**
     * Re-enter Security Answer
     * @param securityAnswer
     * @throws Exception
     */
    void enterSecurityAnswerReEnteredWU(String securityAnswer) throws Exception;

    /**
     * Verify Exchange Rate Information based on the flag on API
     * @throws Exception
     */
    void verifyExchangeRateInformation() throws Exception;

    /**
     * Click on Continue Button on Send WU form
     * @throws Exception
     */
    void clickOnSendWUContinueBtn() throws Exception;

    /**
     * Click on Cancel Button on Send WU form
     * @throws Exception
     */
    void clickOnSendWUCancelBtn() throws Exception;

    /**
     * Verify all the dropdown errors on Send WU form
     * @throws Exception
     */
    void verifyDropdownErrorsOnWUForm() throws Exception;

    /**
     * Verify Cancel banner text on Step X of Send WU form
     * @param currentStep
     * @throws Exception
     */
    void verifyCancelBannerWUStepX(int currentStep) throws Exception;

    /**
     * Click on Leave button on Step X of Send WU form
     * @param currentStep
     * @throws Exception
     */
    void clickOnLeaveButtonWUStepX(int currentStep) throws Exception;

    /**
     * Click on Stay button on Step X of Send WU form
     * @param currentStep
     * @throws Exception
     */
    void clickOnStayButtonWUStepX(int currentStep) throws Exception;

    /**
     * Verify User is on Step 2 of Send WU form
     * @throws Exception
     */
    void verifyUserIsOnSendWUStep2() throws Exception;

    /**
     * Verify the details on Step 2 of Send WU form
     * @throws Exception
     */
    void verifySendWUReviewPage() throws Exception;

    /**
     * Click on Edit button on Step 2 of Send WU form
     * @throws Exception
     */
    void userClicksEditBtnOnSendWUStep2() throws Exception;

    /**
     * Click on Continue button on Step 2 of Send WU form
     * @throws Exception
     */
    void userClicksContinueBtnOnSendWUStep2() throws Exception;

    /**
     * Click on Terms ans Conditions checkbox on Step 2 ofSend WU form
     * @throws Exception
     */
    void userClicksOnTermsAndConditionsCheckbox() throws Exception;

    /**
     * Verify the details on Step 3 of Send WU form
     * @throws Exception
     */
    void verifySendWUSuccessPage() throws Exception;

    /**
     * Verify and submit RSA Challenge OTP Modal
     * @throws Exception
     */
    void verifyWURSAChallenge() throws Exception;

    /**
     * Add WU Transaction Object to validate the details on History Page
     * @throws Exception
     */
    void addToTransactionObject() throws Exception;

    /**
     * Click on Done button on Success page
     * @throws Exception
     */
    void clickDoneButtonOnSendWU() throws Exception;

    /**
     * Verify errors on Recipient Info section
     * @throws Exception
     */
    void verifyRecipientInfoErrors() throws Exception;

    /**
     * Verify errors on Security Infor Section
     * @throws Exception
     */
    void verifySecurityInfoErrors() throws Exception;

    /**
     * Verify Exchange component errors
     * @throws Exception
     */
    void verifyExchangeComponentErrors() throws Exception;

    /**
     * Verify exchange warning banner when user does not click Exchange button and proceeds to next step
     * @throws Exception
     */
    void verifyExchangeWarningBanner() throws Exception;

    /**
     * Verify Invalid Promotion code error
     * @throws Exception
     */
    void verifyPromoCodeError() throws Exception;
}

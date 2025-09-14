package com.quantum.interfaces;

public interface CreditLimitIncreaseInterface {
    /**
     * Verify Credit Card Statement Takeover Opened or Closed
     * @param checkForOpen
     * @throws Exception
     */
    void verifyTakeoverOpenedOrClosed(boolean checkForOpen) throws Exception;

    /**
     * Verify Credit Limit Increase Heading on Step 1
     * @param currentStep
     * @throws Exception
     */
    void verifyCreditLimitIncreaseTakeoverOnStepX(int currentStep) throws Exception;

    /**
     * User is on Credit Limit Increase Takeover on Step
     * @param currentStep
     * @throws Exception
     */
    void userIsOnCreditLimitIncreaseTakeoverStepX(int currentStep) throws Exception;

    /**
     * User Click on Credit Limit Increase Primary Button on Step
     * @throws Exception
     */
    void userClickOnCreditLimitIncreasePrimaryButton() throws Exception;

    /**
     * User Click on Credit Limit Increase Exit Button
     * @throws Exception
     */
    void userClickOnCreditLimitIncreaseExitButton() throws Exception;

    /**
     * User Click on Credit Limit Increase Takeover Edit Button
     * @throws Exception
     */
    void userClickOnCreditLimitIncreaseTakeoverEditButton() throws Exception;

    /**
     * Verify Credit Limit Increase Confirm Cancellation Header
     * @throws Exception
     */
    void verifyCreditLimitIncreaseConfirmCancellationComponents() throws Exception;

    /**
     * User Click on Credit Limit Increase Confirm Cancellation Leave Button
     * @throws Exception
     */
    void userClickOnCreditLimitIncreaseConfirmCancellationLeaveButton() throws Exception;

    /**
     * Verify Raise Credit Limit Increase Required Field Validations
     * @throws Exception
     */
    void verifyRequiredFieldValidations() throws Exception;

    /**
     * Verify Raise Credit Limit Increase New Credit Limit Format Validation
     * @param employerNameVerificationData
     * @param employmentYearVerificationData
     * @param employmentMonthVerificationData
     * @param jobTitleVerificationData
     * @param otherHouseholdIncomeSourceVerificationData
     * @throws Exception
     */
    void verifyFormatFieldValidations(
            String[] employerNameVerificationData,
            String[] employmentYearVerificationData,
            String[] employmentMonthVerificationData,
            String[] jobTitleVerificationData,
            String[] otherHouseholdIncomeSourceVerificationData) throws Exception;

    /**
     * Verify Raise Credit Limit Increase Other Household Income Required Field Validation
     * @param source
     * @throws Exception
     */
    void verifyOtherHouseholdIncomeRequiredFieldValidation(String source) throws Exception;

    /**
     * Verify Raise Credit Limit Increase Other Household Income Source Required Field Validation
     * @param source
     * @throws Exception
     */
    void verifyOtherHouseholdIncomeSourceRequiredFieldValidation(String source) throws Exception;

    /**
     * User Changed the Credit Limit New Amount Less Then Current Limit on Credit Limit Increase Form
     * @throws Exception
     */
    void userChangedCreditLimitNewAmountLessThenCurrentLimit() throws Exception;

    /**
     * User Changed the Credit Limit New Amount Less Then Current Limit on Credit Limit Increase Form
     * @throws Exception
     */
    void verifyMinimumCreditLimitBannerAppear() throws Exception;

    /**
     * User Click on Credit Limit Error Banner Close Button on Credit Limit Increase Form
     * @throws Exception
     */
    void userClickOnCreditLimitErrorBannerCloseButton() throws Exception;

    /**
     * Verify Minimum Credit Limit Error Banner Disappear from Credit Limit Increase Form
     * @throws Exception
     */
    void verifyMinimumCreditLimitErrorBannerDisappear() throws Exception;

    /**
     * Verify Minimum Credit Limit Error Banner Disappear from Credit Limit Increase Form
     * @throws Exception
     */
    void verifyCreditLimitIncreaseFormComponents() throws Exception;

    /**
     * Verify Credit Limit Increase Verify Details Based on Data Provided by User
     * @throws Exception
     */
    void verifyCreditLimitIncreaseVerifyDetailsBasedOnDataProvidedByUser(
            int housingStatus,
            String monthlyRentMortgageAmount,
            String employerName,
            String employmentYear,
            String employmentMonth,
            String employmentJobTitle,
            String employmentMonthlyIncome,
            String otherIncome,
            String otherIncomeSource
    ) throws Exception;

    //TODO: Remove this method after actual implementation
    /**
     * Verify Credit Limit Increase Confirmation Details
     * @throws Exception
     */
    void verifyCreditLimitIncreaseConfirmationDetails() throws Exception;

    /**
     * User Enters Valid Data to Credit Limit Increase Form
     * @param housingStatus
     * @param monthlyRentMortgageAmount
     * @param employerName
     * @param employmentYear
     * @param employmentMonth
     * @param employmentJobTitle
     * @param employmentMonthlyIncome
     * @param otherIncome
     * @param otherIncomeSource
     * @throws Exception
     */
    void userEntersValidDataToCreditLimitIncreaseForm(
            int housingStatus,
            String monthlyRentMortgageAmount,
            String employerName,
            String employmentYear,
            String employmentMonth,
            String employmentJobTitle,
            String employmentMonthlyIncome,
            String otherIncome,
            String otherIncomeSource
    ) throws Exception;
}

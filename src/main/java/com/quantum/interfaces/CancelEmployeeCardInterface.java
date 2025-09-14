package com.quantum.interfaces;

public interface CancelEmployeeCardInterface {
    /**
     * Get The Account Name details that needs to be displayed in the dropdown after authnticating the BOS API
     * @throws Exception
     */
    void getAccountsEligibleInDropdown() throws Exception;

    /**
     * Verify user is on Step X of Cancel Employee Card
     * @param stepNumber
     * @throws Exception
     */
    void verifyUserIsOnStepXOfCancelEmployeeCard(int stepNumber) throws Exception;

    /**
     * Verify the content on Cancel Employee Card Step 1
     * @throws Exception
     */
    void verifyContentOnCancelEmployeeCCStep1() throws Exception;

    /**
     * Click on Primary button on Step X of Cancel Employee Card
     * @param currentStep
     * @throws Exception
     */
    void clickPrimaryButtonOnStepXOfCancelEmployeeCC(int currentStep) throws Exception;

    /**
     * Verify the content on the Cancel warning banner on Cancel Employee Card
     * @param currentStep
     * @throws Exception
     */
    void verifyCancelBannerCancelEmployeeCardStepX(int currentStep) throws Exception;

    /**
     * Click on Leave button on Cancel warning banner
     * @param currentStep
     * @throws Exception
     */
    void clickOnLeaveButtonCancelEmployeeCardStepX(int currentStep) throws Exception;

    /**
     * Click on Stay button on Cancel warning banner
     * @param currentStep
     * @throws Exception
     */
    void clickOnStayButtonCancelEmployeeCardStepX(int currentStep) throws Exception;

    /**
     * Click on Cancel button on Cancel Employee Card
     * @param currentStep
     * @throws Exception
     */
    void clickOnCancelButtonCancelEmployeeCardStepX(int currentStep) throws Exception;

    /**
     * Verify user selects the eligible credit card from the dropdown
     * @throws Exception
     */
    void selectCreditcardInCancelEmployeeCardForm() throws Exception;

    /**
     * Verify the inline error message when Creditcard is not selected on Step 1
     * @throws Exception
     */
    void verifyCreditcardMandatoryInlineError() throws Exception;

    /**
     * Verify the content on Step 2 of Cancel Employee Card
     * @throws Exception
     */
    void verifyContentOnStep2OfCancelEmployeeCard() throws Exception;

    /**
     * Verify the content on Step 3 of Cancel Employee Card
     * @throws Exception
     */
    void verifyContentOnStep3OfCancelEmployeeCard() throws Exception;

    /**
     * Verify the Edit button functionality on Step 2 of Cancel Employee Card
     * @throws Exception
     */
    void validateEditButtonFunctionalityCancelEmployeeCard() throws Exception;
}

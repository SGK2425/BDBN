package com.quantum.interfaces;

public interface ChangeStatementsOptionsInterface {

    /**
     * Verify Step on Take over
     * @param currentStep
     * @throws Exception
     */
    void verifyTakeoverOnStepX(int currentStep) throws Exception;

    /**
     * Click on Change All to eStatements button
     * @throws Exception
     */
    void clickChangeAllToEStatementsButton() throws Exception;

    /**
     * Verify User is on Takeover by step number
     * @param currentStep
     * @throws Exception
     */
    void verifyUserIsOnTakeoverStepX(int currentStep) throws Exception;

    /**
     * Change statement type to Paper from dropdown
     * @throws Exception
     */
    void changeAccountStatementTypeToPaper() throws Exception;

    /**
     * Change statement type to eStatement from dropdown
     * @throws Exception
     */
    void changeAccountStatementTypeToEStatement() throws Exception;

    /**
     * Verify Primary button is disabled when no changes are made
     * @throws Exception
     */
    void verifyPrimaryButtonIsDisabled() throws Exception;

    /**
     * Click on Primary button
     * @throws Exception
     */
    void clickPrimaryButton() throws Exception;

    /**
     * Click on Exit button takeover
     * @throws Exception
     */
    void clickExitButton() throws Exception;

    /**
     * Click on Edit button takeover
     * @throws Exception
     */
    void clickEditButton() throws Exception;

    /**
     * Click on Stay button
     * @throws Exception
     */
    void clickOnTakeoverStayButton() throws Exception;

    /**
     * Click on Leave button
     * @throws Exception
     */
    void clickOnTakeoverLeaveButton() throws Exception;

    /**
     * Verify Changes page header
     * @throws Exception
     */
    void verifyChangesHeader() throws Exception;

    /**
     * Verify Warning message when statement is changed to eStatement to Paper
     * @throws Exception
     */
    void verifyWarningBannerChangeEStatementToPaper() throws Exception;

    /**
     * Verify Statement type is changed for account
     * @param statementType
     * @throws Exception
     */
    void verifyChangesForAccountNameAndStatementType(String statementType) throws Exception;

    /**
     * Verify Terms & Condition link
     * @throws Exception
     */
    void verifyTermsAndConditionLinkManageStatements() throws Exception;

    /**
     * Verify Header and content from Confirmation page
     * @throws Exception
     */
    void verifyConfirmationHeaderAndContent() throws Exception;

    /**
     * Verify Reference number on Confirmation page
     * @throws Exception
     */
    void verifyReferenceNumber() throws Exception;

    /**
     * Verify Print button is displayed on Confirmation page
     * @throws Exception
     */
    void verifyPrintButtonIsDisplayed() throws Exception;

    /**
     * Click on Confirm changes
     * @throws Exception
     */
    void clickConfirmChanges() throws Exception;

    /** Click on terms and condition link and validate TC page
     * @throws Exception
     */
    void userClickOnTermsAndConditionsLink() throws Exception;

    /**
     * Click terms and conditions link
     * @throws Exception
     */
    void clickTermsConditions() throws Exception;

    /**
     * Verify Terms and conditions on new tab
     * @throws Exception
     */
    void verifyTermsConditionsNavigation() throws Exception;

    /**
     * Click Print on T & C and verify
     * @throws Exception
     */
    void verifyTermsModal() throws Exception;
}

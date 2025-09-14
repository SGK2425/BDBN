package com.quantum.interfaces;

public interface ReorderChequesInterface {
    /**
     * Verify the content of Reorder cheques Step 1 page
     * @throws Exception
     */
    void verifyReorderChequesStep1Content() throws Exception;

    /**
     * User Is On Reorder Cheques Step X
     *
     * @param currentStep
     * @throws Exception
     */
    void verifyUserIsOnTakeoverStepX(int currentStep) throws Exception;

    /**
     * User clicks on Primary Button on Step X
     */
    void clickPrimaryButtonOnStepX(int currentStep) throws Exception;

    /**
     * User selects the first account from the dropdown
     */
    void userSelectsFirstAccountFromDropdown() throws Exception;

    /**
     * Verify the Accounts field inline error message
     */
    void verifyAccountMandatoryInlineError() throws Exception;

    /**
     * Setup Execution Data
     */
    void setupExecutionData() throws Exception;

    /**
     * Verify cancel banner on Reorder Cheques page
     */
    void verifyCancelBannerReorderChequesStepX(int currentStep) throws Exception;

    /**
     * Click on Leave button
     */
    void clickOnLeaveButtonReorderChequesStepX(int currentStep) throws Exception;

    /**
     * Click on Stay button
     */
    void clickOnStayButtonReorderChequesStepX(int currentStep) throws Exception;

    /**
     * Click on Cancel CTA on Step X of Reorder cheques flow
     */
    void clickOnCancelButtonReorderChequesStepX(int currentStep) throws Exception;

    /**
     * Verify content of Reorder cheques - Step 2
     */
    void verifyReorderChequesStep2Content() throws Exception;

    /**
     * Click Edit button and validate edit button functionality on Reorder Cheques flow
     */
    void validateEditButtonFunctionalityReorderCheques() throws Exception;

    /**
     * Verify Reorder Cheques Step 3 content
     */
    void verifyReorderChequesStep3Content() throws Exception;
}
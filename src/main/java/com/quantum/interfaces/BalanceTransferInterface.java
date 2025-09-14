package com.quantum.interfaces;

public interface BalanceTransferInterface {

    /**
     * User Initiate X number of Balance Transfer(s)
     *
     * @throws Exception
     */
    void verifyQuickLink() throws Exception;

    /**
     * Verify Balance Transfer Takeover On StepX
     *
     * @param currentStep
     * @throws Exception
     */
    void verifyTakeoverOnStepX(int currentStep) throws Exception;

    /**
     * User Is On Balance Transfer Takeover StepX
     *
     * @param currentStep
     * @throws Exception
     */
    void userIsOnTakeoverStepX(int currentStep) throws Exception;

    /**
     * User Click On Balance Transfer Primary Button
     *
     * @throws Exception
     */
    void clickOnTakeoverPrimaryButton() throws Exception;

    /**
     * User Click On Balance Transfer Exit Button
     *
     * @throws Exception
     */
    void clickOnTakeoverExitButton() throws Exception;

    /**
     * User Click On Balance Transfer Takeover Edit Button
     *
     * @throws Exception
     */
    void clickOnTakeoverEditButton() throws Exception;

    /**
     * Verify Balance Transfer Confirm Cancellation Components
     *
     * @throws Exception
     */
    void verifyConfirmCancellationComponents() throws Exception;

    /**
     * User Click on Balance Transfer Confirm Cancellation Stay Button
     *
     * @throws Exception
     */
    void clickOnTakeoverStayButton() throws Exception;

    /**
     * User Click On Balance Transfer Confirm Cancellation Leave Button
     *
     * @throws Exception
     */
    void clickOnTakeoverLeaveButton() throws Exception;

    /**
     * Click on Transfer Balance Card
     *
     * @throws Exception
     */
    void clickOnBalanceTransferCard() throws Exception;

    /**
     * Verify Transfer Balance Takeover Opened
     *
     * @throws Exception
     */
    void verifyTakeoverOpened() throws Exception;

    /**
     * Verify Transfer Balance Takeover Is Not Opened
     *
     * @throws Exception
     */
    void verifyTakeoverNotOpened() throws Exception;

    /**
     * Verify Balance Transfer Form Components
     *
     * @throws Exception
     */
    void verifyBalanceTransferFormComponents() throws Exception;

    /**
     * Click Transfer Another Balance Link on Balance Transfer Takeover
     *
     * @throws Exception
     */
    void clickOnTransferAnotherBalanceLink(int balanceTransferCount) throws Exception;

    /**
     * User Enters Valid Data to Balance Transfer Form
     *
     * @throws Exception
     */
    void enterValidDataToBalanceTransferForm() throws Exception;

    /**
     * User Initiate X number of Balance Transfer(s)
     *
     * @throws Exception
     */
    void initiateXNumberOfBalanceTransfer(int balanceTransferCount) throws Exception;

    /**
     * Verify Balance Transfer Details Based on Data Provided by User
     *
     * @throws Exception
     */
    void verifyBalanceTransferDetails() throws Exception;

    /**
     * Verify Balance Transfer Confirmation Details
     *
     * @throws Exception
     */
    void verifyConfirmationDetails() throws Exception;

    /**
     * Verify Balance Transfer Form Data Still Persists
     *
     * @throws Exception
     */
    void verifyFormDataStillPersists() throws Exception;

    /**
     * User Delete X number of Balance Transfer(s)
     *
     * @throws Exception
     */
    void userDeleteXNumberOfBalanceTransfer(int balanceTransferCount) throws Exception;

    /**
     * User Add X number of Balance Transfer(s)
     *
     * @throws Exception
     */
    void userAddXNumberOfBalanceTransfer(int balanceTransferCount) throws Exception;

    /**
     * User Add X number of Balance Transfer(s)
     *
     * @throws Exception
     */
    void userEditNumberXBalanceTransfer(int balanceTransferCount) throws Exception;

    /**
     * Verify Balance Transfer Form Data Still Persists
     *
     * @throws Exception
     */
    void changedTransferAmountGreaterThenAvailableLimit(int index) throws Exception;

    /**
     * Verify Banner Error Appear
     *
     * @throws Exception
     */
    void verifyBannerErrorAppear() throws Exception;

    /**
     * Verify Balance Transfer Required Field Validation
     *
     * @throws Exception
     */
    void verifyRequiredFieldValidation() throws Exception;

    /**
     * Verify Balance Transfer Account Number Required Field Validation
     *
     * @throws Exception
     */
    void verifyAccountNumberRequiredFieldValidation() throws Exception;

    /**
     * Verify Balance Transfer Format Field Validation
     *
     * @throws Exception
     */
    void verifyFormatFieldValidation() throws Exception;
}
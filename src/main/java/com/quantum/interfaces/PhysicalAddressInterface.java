package com.quantum.interfaces;

public interface PhysicalAddressInterface {

    /**
     * Verify Physical Address Takeover Opened
     * @param currentStep
     * @throws Exception
     */
    void verifyTakeoverOnStepX(int currentStep) throws Exception;

    /**
     * User Is On Physical Address Takeover StepX
     *
     * @param currentStep
     * @throws Exception
     */
    void verifyUserIsOnTakeoverStepX(int currentStep) throws Exception;

    /**
     * User Click On Physical Address Primary Button
     *
     * @throws Exception
     */
    void clickOnTakeoverPrimaryButton(int currentStep) throws Exception;

    /**
     * User Click On Physical Address Exit Button
     *
     * @throws Exception
     */
    void clickOnTakeoverExitButton(int currentStep) throws Exception;

    /**
     * User Click on Physical Address Confirm Cancellation Stay Button
     *
     * @throws Exception
     */
    void clickOnTakeoverStayButton(int currentStep) throws Exception;

    /**
     * User Click On Physical Address Confirm Cancellation Leave Button
     *
     * @throws Exception
     */
    void clickOnTakeoverLeaveButton(int currentStep) throws Exception;

    /**
     * Verify Physical Address Takeover Opened or Closed
     *
     * @throws Exception
     * @param checkForOpen
     */
    void verifyTakeoverOpenedOrClosed(boolean checkForOpen) throws Exception;

    /**
     * Verify Physical Address Confirm Cancellation Components
     *
     * @throws Exception
     */
    void verifyConfirmCancellationComponents(int currentStep) throws Exception;

    /**
     * Verify All the Labels and Copy text for Physical Address take over
     *
     * @throws Exception
     */
    void verifyAllLabelsAndContent(int currentStep) throws Exception;

    /**
     * user enters valid data to Physical Address take over form.
     *
     * @throws Exception
     */
    void userEntersValidDataToPhysicalAddressTakeOverForm(int currentStep) throws Exception;

    /**
     * Call GetProfileInfo API and Store Response in thread local.
     *
     * @throws Exception
     */
    void getProfileInfoResponseAndStoreData() throws Exception;

    /**
     * Verify In line errors for Physical Address take over form
     * @throws Exception
     */
    void verifyPhysicalAddressInLineError() throws Exception;

    /**
     * Clear all the input fields on Physical Address take over form
     * @throws Exception
     */
    void clearAllFieldsOnPhysicalAddressTakeOver() throws Exception;

    /**
     * Verify In line errors for Physical Address take over form when Street name is provided
     * @throws Exception
     */
    void verifyInlineErrorWhenStreetNameProvided() throws Exception;

    /**
     * Verify In line errors for Physical Address take over form when Street number is provided
     * @throws Exception
     */
    void verifyInlineErrorWhenStreetNumberProvided() throws Exception;
    /**
     * User enters prohibited value on Physical Address takeover.
     * @throws Exception
     */
    void userEntersProhibitedValueOnPhysicalAddressTakeOver(String fieldName) throws Exception;

    /**
     * Verify top notification error on Physical Address takeover when prohibited value entered.
     * @throws Exception
     */
    void verifyTopNotificationErrorBannerOnPhysicalAddressTakeOver() throws Exception;
    /**
     * Clear a specific field on Physical Address takeover
     * @throws Exception
     */
    void clearInputFieldOnPhysicalAddressTakeover(String fieldName) throws Exception;
    /**
     * Verify the inline errors when user enter invalid values on Physical Address Takeover
     * @throws Exception
     */
    void verifyInvalidInLineErrorPhysicalAddressTakeover()throws Exception;
    /**
     * User enters invalid values on Physical Address Takeover
     */
    void userEntersInvalidValueOnPhysicalAddressTakeover()throws Exception;
}

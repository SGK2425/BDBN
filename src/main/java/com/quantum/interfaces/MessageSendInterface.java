package com.quantum.interfaces;

public interface MessageSendInterface {
    /**
     * Verify Send Message Form has Opened
     * @throws Exception
     */
    void verifySendMessageFormOpened() throws Exception;

    /**
     * Verify Components
     * @throws Exception
     */
    void verifyComponents() throws Exception;

    /**
     * User Enters Valid Data to Form
     * @throws Exception
     */
    void userEntersValidDataToForm() throws Exception;

    /**
     * User Enters Malicious Data to Form
     * @throws Exception
     */
    void userEntersMaliciousDataToForm() throws Exception;

    /**
     * Click on Send Message Form Primary Button
     * @throws Exception
     */
    void clickOnPrimaryButton() throws Exception;

    /**
     * Click on Send Message Form Exit Button
     * @throws Exception
     */
    void clickOnExitButton() throws Exception;

    /**
     * Click on Send Message Form Confirm Cancellation Leave Button
     * @throws Exception
     */
    void clickOnLeaveButton() throws Exception;

    /**
     * User Click on Send Message Form Confirm Cancellation Stay Button
     * @throws Exception
     */
    void clickOnStayButton() throws Exception;

    /**
     * Verify Send Message Form Confirm Cancellation Components
     * @throws Exception
     */
    void verifyConfirmCancellationComponents() throws Exception;

    /**
     * Verify Send Message Form Required Field Validation
     *
     * @throws Exception
     */
    void verifyRequiredFieldValidation() throws Exception;

    /**
     * Verify Send Message Form Format Field Validation
     *
     * @throws Exception
     */
    void verifyFormatFieldValidation() throws Exception;

    /**
     * Verify Send Message Error Screen on Send Message Form
     *
     * @throws Exception
     */
    void verifySendMessageErrorScreen() throws Exception;

    /**
     * Click on Back to Message Centre Link
     *
     * @throws Exception
     */
    void clickOnBackToMessageCentre() throws Exception;

}
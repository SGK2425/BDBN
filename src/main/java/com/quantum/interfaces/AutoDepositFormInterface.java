package com.quantum.interfaces;

public interface AutoDepositFormInterface {

    /**
     * Wait for Auto Deposit Registration form to load
     *
     * @throws Exception
     */
    void waitForAutoDepositRegistrationForm() throws Exception;

    /**
     * Select Yes to Exit AD Registration form and verify screen
     *
     * @throws Exception
     */
    void selectYesAndVerifyADRegistrationFlow() throws Exception;

    /**
     * Select No to Stay in AD Registration form and verify screen
     *
     * @throws Exception
     */
    void selectNoAndVerifyADRegistrationFlow() throws Exception;

    /**
     * Select X to close AD Registration form
     *
     * @throws Exception
     */
    void selectXToCloseADRegistrationForm() throws Exception;

    /**
     * Check Retail Customer name string exists
     *
     * @throws Exception
     */
    void verifyRetailCustomerNameExists() throws Exception;

    /**
     * Check Small Business Customer name string exists with '(' and ')' for the Trade Name
     *
     * @throws Exception
     */
    void verifySmallBusinessCustomerNameExists() throws Exception;

    /**
     * Verify contents of Auto Deposit Registration form
     *
     * @throws Exception
     */
    void verifyAutoDepositRegistrationForm() throws Exception;

    /**
     * Verify Email is Pre Populated in AD Registration form
     *
     * @throws Exception
     */
    void verifyEmailPrePopulated() throws Exception;

    /**
     * Gets Email value in AD Registration form
     *
     * @return String email value after formatting
     * @throws Exception
     */
    String getEmail() throws Exception;

    /**
     * Gets Account value in AD Registration form
     *
     * @return String account value after formatting
     * @throws Exception
     */
    String getADFormAccountValue() throws Exception;

    /**
     * Verify email on Autodeposit registration form
     *
     * @param email email address to be verified
     * @throws Exception
     */
    void verifyEmailOnAutoDepositRegistrationForm(String email) throws Exception;

    /**
     * Verify email not entered error
     *
     * @throws Exception
     */
    void verifyEmailNotEnteredError() throws Exception;

    /**
     * Verify account not selected error
     *
     * @throws Exception
     */
    void verifyAccountNotSelectedError() throws Exception;

    /**
     * Invoke errors on AD Registration form and verify
     *
     * @throws Exception
     */
    void verifyADRegistrationFormErrors() throws Exception;

    /**
     * Select email on Autodeposit registration form
     *
     * @throws Exception
     */
    void selectEmailOnADRegistrationForm() throws Exception;

    /**
     * Click Register button
     *
     * @throws Exception
     */
    void selectRegister() throws Exception;

    /**
     * Wait for email screen of Autodeposit registration form
     *
     * @throws Exception
     */
    void waitForEmailOfAutoDepositRegistrationForm() throws Exception;

    /**
     * Cancel email editing from Autodeposit registration form
     *
     * @throws Exception
     */
    void cancelEditEmail() throws Exception;

    /**
     * Done email editing on Autodeposit registration form
     *
     * @throws Exception
     */
    void selectDoneOnEditEmail() throws Exception;

    /**
     * Edit email to {new email address} on Autodeposit registration form
     *
     * @param email
     * @throws Exception
     */
    void enterEmailToEdit(String email) throws Exception;

    /**
     * Clear email on Autodeposit registration form
     *
     * @throws Exception
     */
    void clearEmailInEditForm() throws Exception;

    /**
     * Verify empty error on email editing screen of Autodeposit registration form
     *
     * @throws Exception
     */
    void verifyEmptyErrorOnEmailEditForm() throws Exception;

    /**
     * Verify error of incorrect email format on email editing screen of Autodeposit registration form
     *
     * @throws Exception
     */
    void verifyIncorrectErrorOnEmailEditForm() throws Exception;

    /**
     * Verify error on registered email on email editing screen on Autodeposit registration form
     *
     * @throws Exception
     */
    void verifyRegisteredErrorOnEmailEditForm() throws Exception;

    /**
     * Click Cancel to close AD Registration form
     *
     * @throws Exception
     */
    void clickCancelToCloseADRegistrationForm() throws Exception;

    /**
     * Click on LEAVE button on the AD Exit Banner
     *
     * @throws Exception
     */
    void clickOnLeaveBanner() throws Exception;

    /**
     * Enter {new email address} email on Autodeposit registration form
     *
     * @param email
     * @throws Exception
     */
    void enterEmail(String email) throws Exception;

    /**
     * Select from Account on Autodeposit registration form
     *
     * @param index
     * @throws Exception
     */
    void selectAccountOnADForm(int index) throws Exception;

    /**
     * Verify EDIT AD form
     *
     * @throws Exception
     */
    void verifyEditADForm() throws Exception;

    /**
     * Click on UPDATE button on the EDIT AD Form
     *
     * @throws Exception
     */
    void clickUpdate() throws Exception;

    /**
     * Select from Account on EDIT AD form
     *
     * @param index
     * @throws Exception
     */
    void selectAccountOnEditADForm(int index) throws Exception;

    /**
     * Enter Duplicate Email on AutoDeposit Form
     *
     * @throws Exception
     */
    void enterDuplicateEmailOnADForm() throws Exception;

    /**
     * Verify Email already registered for auto deposit Inline Error
     *
     * @throws Exception
     */
    void verifyDuplicateEmailEnteredError() throws Exception;


}

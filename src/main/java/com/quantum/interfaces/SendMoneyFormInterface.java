//Created by Roland Castelino - 9th March 2020
package com.quantum.interfaces;

public interface SendMoneyFormInterface {

    /**
     * Verify Static texts on an empty Send Money Form
     *
     * @throws Exception
     */
    void verifyEmptySendMoneyForm() throws Exception;

    /**
     * Enters $ Amount on Send Money form
     *
     * @param amount - $ amount value to set to amount field
     * @throws Exception
     */
    void enterAmount(String amount) throws Exception;

    /**
     * Wait for Send Money Form to load
     *
     * @throws Exception
     */
    void waitForSendMoneyForm() throws Exception;

    /**
     * Enter message on Send Money form and wait for EMT screen to load
     *
     * @param message
     * @throws Exception
     */
    void enterMessage(String message) throws Exception;

    /**
     * Select Continue button on Send Money form
     *
     * @throws Exception
     */
    void selectContinueButtonOnSendMoney() throws Exception;

    /**
     * Get first edit box field value displayed on Send money form
     *
     * @return email of sender or $ amount
     * @throws Exception
     */
    String getSenderEmailInForm() throws Exception;

    /**
     * Verify field values ($ amount, Account, Security question, answer and message) displayed on Send Money Form
     *
     * @throws Exception
     */
    void verifySendMoneyFormValues() throws Exception;

    /**
     * Selecting the security question and answers on Security question page
     *
     * @throws Exception
     */
    void enterSecurityQuestionAnswer() throws Exception;

    /**
     * Check if contact selected for EMT has auto deposit setup
     *
     * @return - true if auto deposit is setup else false
     * @throws Exception
     */
    boolean isContactRegisteredForAutoDeposit() throws Exception;

    /**
     * Wait for Security Q&A page to load
     *
     * @throws Exception
     */
    void waitForSecurityQAndAScreenToLoad() throws Exception;

    /**
     * Verify Mandatory Amount Inline Error
     *
     * @throws Exception
     */
    void verifyMandatoryAmountInLineError() throws Exception;

    /**
     * Verify Mandatory Account Inline Error
     *
     * @throws Exception
     */
    void verifyMandatoryAccountInLineError() throws Exception;

    /**
     * Verify Mandatory Security Question Inline Error
     *
     * @throws Exception
     */
    void verifyMandatorySecurityQuestionInLineError() throws Exception;

    /**
     * Verify Mandatory Answer Inline Error
     *
     * @throws Exception
     */
    void verifyMandatoryAnswerInLineError() throws Exception;

    /**
     * Verify Mandatory Re-Answer Inline Error
     *
     * @throws Exception
     */
    void verifyMandatoryReAnswerInLineError() throws Exception;

    /**
     * Verify Max Amount Inline Error
     *
     * @throws Exception
     */
    void verifyMaxAmountInLineError() throws Exception;

    /**
     * Verify Empty Security Question Answer On Send Money Form
     *
     * @throws Exception
     */
    void verifyEmptySecurityQuestionAnswerOnSendMoneyForm() throws Exception;

    /**
     * Select From Account On Send Money Form
     *
     * @throws Exception
     */
    void selectFromAccountOnSendMoneyForm() throws Exception;

    /**
     * Verify Invalid Security Question Answer Inline Error
     *
     * @throws Exception
     */
    void verifyInvalidQuestionAnswerInLineError() throws Exception;

    /**
     * Enter Security Question On Send Money Form
     *
     * @throws Exception
     */
    void enterSecurityQuestion(String securityQuestion) throws Exception;

    /**
     * Enter Security Answer On Send Money Form
     *
     * @throws Exception
     */
    void enterSecurityAnswer(String answer) throws Exception;

    /**
     * Enter Security Re-Answer On Send Money Form
     *
     * @throws Exception
     */
    void enterReAnswer(String reAnswer) throws Exception;

    /**
     * Verify Mismatched Re-Answer Inline Error
     *
     * @throws Exception
     */
    void verifyMismatchedReAnswerInLineError() throws Exception;

    /**
     * Verify Same Question Answer Inline Error
     *
     * @throws Exception
     */
    void verifySameQuestionAnswerInLineError() throws Exception;

    /**
     * Click on Cancel Button
     *
     * @throws Exception
     */
    void clickCancelButtonOnTakeOver() throws Exception;

    /**
     * Click on Edit Button on Contact card
     * @throws Exception
     */
    void clickEditOnContactCard() throws Exception;

    /**
     * Verify Send Money Form is open and From Account is prefilled
     *
     * @param productName
     */
    void verifySendMoneyTakeoverFromAccountPrefilled(String productName) throws Exception;

    /**
     * Click on TakeOver Leave Banner
     * @throws Exception
     */
    void clickOnTakeOverLeaveBanner() throws Exception;

    /**
     * Wait for Send Money Form to load when no Contact is selected
     *
     * @throws Exception
     */
    void waitForNoContactSelectedSendMoneyForm() throws Exception;


}

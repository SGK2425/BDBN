package com.quantum.interfaces;

public interface AutoPayCreditCardBillInterface {


    /**
     * click on account from leftRail
     */
    void clickOnAccount() throws Exception;

    /**
     * verify Credit Card Auto Payment Bill Header
     */
    void verifyCreditCardAutoPayBillHeader() throws Exception;

    /**
     * verify Credit Card Auto Payment Bill Body
     */
    void verifyCreditCardAutoPayBillBody() throws Exception;

    /**
     * verify Credit Card Auto Payment Bill tooltip
     */
    void verifyCreditCardAutoPayToolTip() throws Exception;

    /**
     * verify Credit Card Auto Payment Bill card
     */
    void clickAndVerifyAutoPayCard() throws Exception;

    /**
     * Click on Debit Drop Down and verify options
     */
    void clickOnAccountToDebitSelectAndVerify() throws Exception;

    /**
     * Click on Payments  Drop Down and verify options
     */
    void clickOnPaymentOptionSelectAndVerify() throws Exception;

    /**
     * Click on Tooltip  and verify text
     */
    void clickOnAutoPayDebitToolTipAndVerify() throws Exception;

    /**
     * Click on TC and verify url
     */
    void clickOnTCAndVerifyLink() throws Exception;

    /**
     * Select dropdown mandatory from
     */
    void selectMandatoryFields() throws Exception;

    /**
     * Check if user is in page verify details
     */
    void verifyPageVerifyRequestDetails() throws Exception;


    /**
     * Click on Continue Button
     */
    void clickContinueButton() throws Exception;

    /**
     * Check inline Errors for AutoPay
     */
    void checkInlineErrorsForAutoPay() throws Exception;

    /**
     * Enter and verify Fields for other bank
     */
    void enterAndVerifyFieldsForOtherBank() throws Exception;

    /**
     * Validate error fields no error for Other Bank Form
     */
    void validateOtherBankFieldsNoError() throws Exception;

    /**
     * Validate Review Page When BMO Account is used
     */
    void validateReviewPageBMOAccount() throws Exception;

    /**
     * Validate Confirmation Page When BMO Account is used
     */
    void validateConfirmationPageBMOAccount() throws Exception;

    /**
     * click on GotItButton
     */
    void clickOnGotItButton() throws Exception;

    /**
     * Validate Review Page When Other Bank Account is used
     */
    void validateReviewPageOtherBankAccount() throws Exception;

    /**
     * Validate Confirmation Page When Other Bank Account is used
     */
    void validateConfirmationPageOtherBankAccount() throws Exception;


    /**
     * Click on card with no Linkage
     */
    void clickOnCardNoLinkage() throws Exception;

    /**
     * Click On Which Account To Pay Drop Down
     */
    void clickOnWhichAcctToPayDropDown() throws Exception;

    /**
     * click on I Agree Button
     */
    void clickOnIAgreeButton() throws Exception;
}

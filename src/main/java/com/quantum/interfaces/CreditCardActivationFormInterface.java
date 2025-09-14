package com.quantum.interfaces;

public interface CreditCardActivationFormInterface {

    /**
     * Verify Activate Your New Card page header and content.
     */
    void verifyActivateYourNewCardTakeOver() throws Exception;

    /**
     * Click on Cancel button on the Activate Your New Card page.
     */
    void clickOnCancelActivateYourNewCardTakeOver() throws Exception;
    /**
     * Click on Submit button on the Activate Your New Card page.
     */
    void clickOnSubmitActivateYourNewCardTakeOver() throws Exception;
    /**
     * Enter Invalid Values on Date Field in Credit Card Activation TakeOver screen
     */
    void invalidValueCheckOnDateField() throws Exception;
    /**
     * Enter Invalid Values on Cvv Field in Credit Card Activation TakeOver screen
     */
    void invalidValueCheckOnCvvField() throws Exception;
}

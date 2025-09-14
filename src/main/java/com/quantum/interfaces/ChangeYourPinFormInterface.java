package com.quantum.interfaces;

public interface ChangeYourPinFormInterface {
    /**
     * Verify the Change Your PIN TakeOver screen
     */
    void verifyChangeYourPINTakeOver() throws Exception;
    /**
     * Enter Valid Number PIN on Change Your PIN New PIN TakeOver screen
     */
    void enterAValidValueOnEnterYourNewPIN() throws Exception;
    /**
     * Enter Valid Re-Enter PIN on Change Your PIN TakeOver screen
     */
    void enterAValidValueOnReEnterYourNewPIN() throws Exception;
    /**
     * Enter and Check Blank New PIN Error
     */
    void enterABlankValueOnEnterYourNewPIN() throws Exception;
    /**
     * Enter and Check Blank Re-Enter PIN Error
     */
    void enterABlankValueOnReEnterYourNewPIN() throws Exception;
    /**
     * Enter Invalid Values on Change Your PIN New PIN TakeOver screen
     */
    void invalidValueOnEnterYourNewPIN() throws Exception;
    /**
     * Enter Invalid Numbers on Change Your PIN New PIN TakeOver screen
     */
    void invalidNumbersOnEnterYourNewPIN() throws Exception;
    /**
     * Enter a INVALID Re-Enter PIN and check Error
     */
    void enterAInvalidValueOnReEnterYourNewPIN() throws Exception;
    /**
     * Verify the PIN Match container on Change Your PIN TakeOver screen
     */
    void verifyPINMatchContainer() throws Exception;
    /**
     * Click on Change PIN on Change Your PIN TakeOver screen
     */
    void clickOnChangePINPrimaryButton() throws Exception;
    /**
     * Click on Keep Button on Change PIN Exit Banner
     */
    void clickOnChangePINKeepButtonOnTakeOver() throws Exception;
    /**
     * Click on Close Change Your PIN TakeOver screen
     */
    void clickOnCloseChangeYourPINTakeOver() throws Exception;
    /**
     * Click on Leave Button on Change PIN Exit Banner
     */
    void clickOnChangePINLeaveButtonOnTakeOver() throws Exception;
}
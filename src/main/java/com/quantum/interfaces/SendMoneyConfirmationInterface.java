//Created by Roland Castelino - 16th March 2020
package com.quantum.interfaces;

public interface SendMoneyConfirmationInterface {

    /**
     * Wait for Confirmation screen to load
     *
     * @throws Exception
     */
    void waitForConfirmationScreenToLoad() throws Exception;

    /**
     * Select Send another button on Confirmation screen
     *
     * @throws Exception
     */
    void selectSendAnother() throws Exception;

    /**
     * Select All done button on Confirmation screen
     *
     * @throws Exception
     */
    void selectAllDone() throws Exception;

    /**
     * Verify all details displayed on Send Money Confirmation screen are as expected
     *
     * @throws Exception
     */
    void verifySendMoneySuccessScreenDetails() throws Exception;

    /**
     * Add the Mobile UI Money Transfer transaction to a JSONObject so that it can be compared later with Verification / Confirmation / History screens
     *
     * @throws Exception
     */
    void addToTransactionObject() throws Exception;

    /**
     * Method will trigger a Send Default Amount EMT and get its token and Confirmation Number
     *
     * @return token
     * @throws Exception
     */
    String chsSendMoney() throws Exception;

}

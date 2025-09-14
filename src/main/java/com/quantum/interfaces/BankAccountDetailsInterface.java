package com.quantum.interfaces;

public interface BankAccountDetailsInterface {
    /**
     * Wait For Bank Account Details Screen to Load
     * @throws Exception
     */
    void waitForBankAccountDetailsScreenToLoad() throws Exception;

    /**
     * User Click on Account Services Tab From Bank Account Details Screen
     * @throws Exception
     */
    void clickOnAccountServicesTab() throws Exception;

    /**
     * User Click on Statements Tab From Bank Account Details Screen
     * @throws Exception
     */
    void clickOnStatementsTab() throws Exception;

    /**
     * User Click on Manage Sprocket Wheel From  Bank Account Details Screen
     * @throws Exception
     */
    void clickOnManage() throws Exception;

    /**
     * Wait For Manage Details Screen to Load
     * @throws Exception
     */
    void waitForManageDetailsScreenToLoad() throws Exception;
    /**
     * User Click on Manage Sprocket Wheel From  Bank Account Details Screen
     * for a Chequing account
     * @throws Exception
     */
    void clickOnManageForBankAccount() throws Exception;
    /**
     * Wait For Manage your Debit card page to load
     * @throws Exception
     */
    void waitForManageYourDebitCardPageToLoad() throws Exception;
    /**
     * Wait For Manage your Credit card page to load
     * @throws Exception
     */
    void waitForManageYourCreditCardPageToLoad() throws Exception;

}
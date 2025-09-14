
package com.quantum.interfaces;

public interface InvestmentAccountPageInterface {

    /**
     * Verify investment account modal is opened
     * @throws Exception
     */
    void verifyInvestmentAccountModalOpened() throws Exception;

    /**
     * Verify update password investment account modal is opened
     * @throws Exception
     */
    void verifyUpdatePwdInvestmentAccountModalOpened() throws Exception;

    /**
     * user click on Close icon on Investment account modal page
     * @throws Exception
     */
    void userClickCloseIcon() throws Exception;

    /**
     * user click on Close icon on Update password Investment account modal page
     * @throws Exception
     */
    void userClickCloseIconOnUpdatePwdModal() throws Exception;
    /**
     * Close investment account modal page if opened
     * @throws Exception
     */
    void closeModalInAnyCase() throws Exception;

    /**
     * Close update password investment account modal page if opened
     * @throws Exception
     */
    void closeUpdatePwdModalInAnyCase() throws Exception;
    /**
     * Verify Text, Field validations, inline errors and password mask/unmask functionality for BMO Smartfolio accounts
     * @throws Exception
     */
    void verifyTextOnModalForBMOSmartFolioAccount() throws Exception;

    /**
     * Verify Text, Field validations, inline errors and password mask/unmask functionality for BMO Smartfolio accounts with Update password
     * @throws Exception
     */
    void verifyTextOnModalForBMOSmartFolioAccountWithUpdatePwd() throws Exception;

    /**
     * Verify Text, Field validations, inline errors and password mask/unmask functionality for BMO NesbittBurns accounts
     * @throws Exception
     */
    void verifyTextOnModalForBMONesbittBurnsAccount() throws Exception;

    /**
     * Verify Text, Field validations, inline errors and password mask/unmask functionality for BMO NesbittBurns accounts with update password
     * @throws Exception
     */
    void verifyTextOnModalForBMONesbittBurnsAccountWithUpdatePwd() throws Exception;

    /**
     * Verify Text, Field validations, inline errors and password mask/unmask functionality for BMO InvestorLine accounts
     * @throws Exception
     */
    void verifyTextOnModalForBMOInvestorLineAccount() throws Exception;

    /**
     * Verify Text, Field validations, inline errors and password mask/unmask functionality for BMO InvestorLine accounts with update password
     * @throws Exception
     */
    void verifyTextOnModalForBMOInvestorLineAccountWithUpdatePwd() throws Exception;
}

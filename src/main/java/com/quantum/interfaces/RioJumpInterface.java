package com.quantum.interfaces;

public interface RioJumpInterface {

    /**
     * click on Rio Account
     *
     * @throws Exception
     */
    void clickOnRioAccount() throws Exception;

    /**
     * verify Rio Page
     *
     * @throws Exception
     */
    void verifyUserIsInRioPageUI() throws Exception;

    /**
     * go back to CDB page from Rio page
     *
     * @throws Exception
     */
    void clickToGoBackToCDBPageFromRIOPage() throws Exception;

    /** sign out from RIO app
     * @throws Exception
     */
    void signOutFromRioApp() throws Exception;
}

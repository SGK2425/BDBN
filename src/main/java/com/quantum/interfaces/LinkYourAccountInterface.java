
package com.quantum.interfaces;

public interface LinkYourAccountInterface {

     /**
      * Verify link your account page for Retail tab
      *
      * @throws Exception
      */
     void verifyLinkedAccountsRetail() throws Exception;

    /**
     * Navigate to Investment Account tab
     *
     * @throws Exception
     */
    void navigateToInvestmentAccountsTab() throws Exception;

    /**
     * Navigate to Banking Services page
     *
     * @throws Exception
     */
    void navigateToBankServicesPageFromLinkYourAccount() throws Exception;

    /**
     * Verify link your account page for Wealth tab
     *
     * @throws Exception
     */
    void verifyLinkedAccountsWealth() throws Exception;

    /**
     * Verify when all accounts are linked
     * @throws Exception
     */
    void verifyNoAccountsToLinkRetail() throws Exception;

    /**
     * Click on Link Investment Account tile
     * @throws Exception
     */
    void clickLinkInvestmentAccountTile() throws Exception;

    /**
     * Verify Link Investment acocunt modal form
     * @throws Exception
     */
    void verifyLinkInvestmentAccountModalForm() throws Exception;

    /**
     * Verify Link Investment Account Modal is Opened
     * @throws Exception
     */
    void verifyLinkInvestmentAccountModalOpened() throws Exception;

    /**
     * User close the Link Investment Account Modal
     * @throws Exception
     */
    void userClickCloseIcon() throws Exception;

    /** User click on Link your accounts card
     * @throws Exception
     */
    void userClickOnLinkYourAccountCard() throws Exception;

    /**
     * verify Link Account Main Page
     *
     * @throws Exception
     */
    void verifyUserIsInLinkAccountMainPage() throws Exception;

}

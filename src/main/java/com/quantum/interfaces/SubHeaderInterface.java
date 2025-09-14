package com.quantum.interfaces;

public interface SubHeaderInterface {

    /**
     * Verify Navigation to all the SubHeader Links
     * @throws Exception
     */
    void verifyUserNavigationToSubHeaderSection() throws Exception;

    /**
     * Click on Interac E Transfer Links
     * * @throws Exception
     */
    void clickOnInteracETransfersLink() throws Exception;

    /**
     * Click on Bill Payments Link
     * * @throws Exception
     */
    void clickOnBillPaymentsLink() throws Exception;

    /**
     * Click on Account Transfers Link
     * * @throws Exception
     */
    void clickOnAccountTransfersLink() throws Exception;

    /**
     * Click on Bank Services Link
     * * @throws Exception
     */
    void clickOnBankServicesLink() throws Exception;

    /**
     * Click on Accounts Link
     * * @throws Exception
     */
    void clickOnAccountsLink() throws Exception;
    
    /**
     * Click on RGMT Link
     * * @throws Exception
     */
    void clickOnRGMTLink() throws Exception;
    /**
     * click on move money tab
     * @throws Exception
     */
    void clickMoveMoneyTab() throws Exception;

    /**
     * Click on Western Union Money Transfer Link
     * @throws Exception
     */
    void clickOnWesternUnionMoneyTransferLink()throws Exception;

    /**
     * Verify the Western Union Money Transfer is not displayed for Ineligible users
     * @throws Exception
     */
    void verifyWesternUnionMoneyTransferNotDisplayed() throws Exception;

    /**
     * Verify Navigation Bar on Account Summary
     * @throws Exception
     */
    void verifySubheaderNavigationBar() throws Exception;
}

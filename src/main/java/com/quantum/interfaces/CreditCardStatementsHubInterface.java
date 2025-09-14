package com.quantum.interfaces;

public interface CreditCardStatementsHubInterface {

    /**
     * User Click on Credit Card Statements Tab on Account Details
     * @throws Exception
     */
    void clickCreditCardStatementsTab() throws Exception;

    /**
     * Verify Credit Card Statements Tab Title on Account Details
     * @throws Exception
     */
    void verifyCreditCardStatementsTabTitle() throws Exception;

    /**
     * Verify Request Paper Statement Card on Credit Card Statements Hub Page
     */
    void verifyRequestPaperStatementCard() throws Exception;

    /**
     * User Click on Request Paper Statement Card on Credit Card Statements Hub Page
     */
    void clickOnRequestPaperStatementCard() throws Exception;

    /**
     * Click X to Close Popup and Verify Popup Closed on on Credit Card Statements Hub Page
     * @throws Exception
     */
    void closePopupAndVerifyPopupClosed() throws Exception;

    /**
     * Verify Error Message on Statement Hub Page
     */
    void verifyErrorMessages() throws Exception;
}
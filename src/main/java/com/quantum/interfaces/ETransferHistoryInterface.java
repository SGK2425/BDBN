package com.quantum.interfaces;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public interface ETransferHistoryInterface {


    /**
     * Gets Confirmation Number for EMT transaction type from Details screen
     *
     * @return confirmation number
     * @throws Exception
     */
    String getConfirmationNumber() throws Exception;

    /**
     * Cancel all money transfers sent in a session
     *
     * @throws Exception
     */
    void cancelMoneyTransfersSent() throws Exception;

    /**
     * Cancel all money requests sent in a session
     *
     * @throws Exception
     */
    void cancelMoneyRequestsSent() throws Exception;

    /**
     * Verify cancelled money transfer transactions are present under transaction history
     *
     * @throws
     */
    void verifyMoneyTransferCancelled(String emtConfirmationNumber) throws Exception;

    /**
     * Verify cancelled request money transactions are present under transaction history
     *
     * @throws
     */
    void verifyMoneyRequestCancelled(String emtConfirmationNumber) throws Exception;

    /**
     * Verify EMT History Category screen and select Money Sent category
     *
     * @throws Exception
     */
    void verifyHistoryCategoriesAndSelectMoneySent() throws Exception;

    /**
     * Verify EMT History Category screen and select Money Requested category
     *
     * @throws Exception
     */
    void verifyHistoryCategoriesAndSelectMoneyRequested() throws Exception;

    /**
     * Verify EMT History Category screen and select Money Received category
     *
     * @throws Exception
     */
    void verifyHistoryCategoriesAndSelectMoneyReceived() throws Exception;

    /**
     * Verify EMT History Categories page for send money, request money,receive money
     *
     * @throws Exception
     */
    void verifyHistoryCategories() throws Exception;

    /**
     * Verify Hisotry list and detail page for money sent option
     *
     * @throws Exception
     */
    void verifyHistoryListAndDetailForMoneySent() throws Exception;

    /**
     * Verify Hisotry list and detail page for money requested option
     *
     * @throws Exception
     */
    void verifyHistoryListAndDetailForMoneyRequested() throws Exception;

    /**
     * Verify Hisotry list and detail page for money received option
     *
     * @throws Exception
     */
    void verifyHistoryListAndDetailForMoneyReceived() throws Exception;

    /**
     * Wait for Money sent list to load
     *
     * @throws Exception
     */
    void waitForMoneySentCategoryListToLoad() throws Exception;

    /**
     * Wait for Money request list to load
     *
     * @throws Exception
     */
    void waitForMoneyRequestedCategoryListToLoad() throws Exception;

    /**
     * Wait for Money receive list to load
     *
     * @throws Exception
     */
    void waitForMoneyReceivedCategoryListToLoad() throws Exception;

    /**
     * To check confirmation Number on details page
     *
     * @param rowToClick      - WebElement Row for which contact needs to be clicked
     * @param emtConfirmationNumber - confirmation number to be matched
     * @param detailsPage           - By Object of Details page
     * @return true/false - based on the confirmation number
     * @throws Exception
     */
    boolean clickOnContactAndCheckConfirmationNumberOnDetails(WebElement rowToClick, String emtConfirmationNumber, By detailsPage) throws Exception;
}

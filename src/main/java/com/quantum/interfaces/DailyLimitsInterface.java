package com.quantum.interfaces;

import org.json.simple.JSONObject;

public interface DailyLimitsInterface {

    /**
     * User click on Daily Limits Card
     *
     * @throws Exception
     */
    void userClickOnDailyLimitsCard() throws Exception;

    /**
     * Validate daily Limit Page
     *
     * @throws Exception
     */
    void verifyDailyLimitsPage() throws Exception;


    /**
     * Get Daily limits from BOS
     *
     * @throws Exception
     */
    JSONObject bosGetDailyLimits() throws Exception;


    /**
     * Click on Daily Limits account
     *
     * @throws Exception
     */
    void userClickOnBankAccountWithDailyLimits() throws Exception;

    /**
     * User click on Daily limits under account services
     *
     * @throws Exception
     */
    void userClickOnDailyLimitsCardUnderAccountServices() throws Exception;

    /**
     * navigate back to Daily Limits page
     *
     * @throws Exception
     */
    void navigateBackFromDailyLimitsToPreviousPage() throws Exception;

    /**
     * user Select Credit card Account for Daily Limits
     *
     * @throws Exception
     */
    void userSelectCreditCardAccountForDailyLimits() throws Exception;

    /**
     * Verify Card for Daily Limits Card is not present
     *
     * @throws Exception
     */
    void verifyDailyLimitsCardIsNotPresent() throws Exception;

    /**
     * Verify Card for Daily Limits Card is not present in account options
     *
     * @throws Exception
     */
    void verifyDailyLimitsCardIsNotPresentInAccountOptions() throws Exception;

    /**
     * User click on Daily Limits Card Account details
     *
     * @throws Exception
     */
    void userClickOnDailyLimitsCardAccountServices() throws Exception;
}

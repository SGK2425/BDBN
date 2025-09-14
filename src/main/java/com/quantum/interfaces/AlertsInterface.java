package com.quantum.interfaces;

public interface AlertsInterface {

    /**
     * Click on My Alerts button
     *
     * @throws Exception
     */
    void clickOnMyAlertsButton() throws Exception;

    /**
     * Wait for My Alerts Page to load
     *
     * @throws Exception
     */
    void waitForAlertsPageToLoad() throws Exception;

    /**
     * Verify Alerts Page
     *
     * @throws Exception
     */
    void verifyAlertsPage() throws Exception;

    /**
     * Verify Get Your Alert on BMO App Tile
     *
     * @throws Exception
     */
    void verifyGetYourAlertOnBMOAppTile() throws Exception;

    /**
     * Verify Get Your Alert Preferences Tile
     *
     * @throws Exception
     */
    void verifyAlertsPreferencesTile() throws Exception;

    /**
     * Verify Quick Setup Tile
     * It opens the Quick Setup TakeOver and make sure the Error is not seen in the Frame
     *
     * @throws Exception
     */
    void verifyQuickSetupTileAndTakeOver() throws Exception;

    /**
     * Verify Advance Settings Tile
     * It opens the Advance Settings TakeOver and make sure the Error is not seen in the Frame
     *
     * @throws Exception
     */
    void verifyAdvanceSettingTileAndTakeOver() throws Exception;

    /**
     * Click on EXIT on takeover
     *
     * @throws Exception
     */
    void clickOnExitOnTakeOver() throws Exception;

    /**
     * Click on LEAVE on banner
     *
     * @throws Exception
     */
    void clickOnLeaveButton() throws Exception;

    /**
     * Click on Mobile Number Verify Button
     *
     * @throws Exception
     */
    void clickMobileNumberVerifyButton() throws Exception;

    /**
     * Verify on Mobile Number Verification Modal
     *
     * @throws Exception
     */
    void verifyMobileNumberVerificationModal() throws Exception;

    /**
     * Click Send Verification Button on Modal
     *
     * @throws Exception
     */
    void clickSendVerificationButton() throws Exception;

    /**
     * Verify Mobile Number Verification One More Step Modal
     *
     * @throws Exception
     */
    void verifyMobileNumberVerificationOneMoreStepModal() throws Exception;

    /**
     * Click I have verified Button on Modal
     *
     * @throws Exception
     */
    void clickIHaveVerifiedButton() throws Exception;

    /**
     * Verify and Click Enable/Disable Button based on API status
     *
     * @param alertTxt
     * @param apiAlertStatus
     * @throws Exception
     */
    void verifyAndClickOnEmailStatusButton(String alertTxt, String apiAlertStatus) throws Exception;

    /**
     * Verify Enable/Disable Banner based on API alert Status
     *
     * @param apiAlertStatus
     * @throws Exception
     */
    void verifyEnableDisableBanner(String apiAlertStatus) throws Exception;

    /**
     * Verify Enable/Disable Button on Banner based on API alert Status
     *
     * @param apiAlertStatus
     * @throws Exception
     */
    void clickEnabledDisabledButtonOnBanner(String apiAlertStatus) throws Exception;

    /**
     * Enable/Disable Alerts based on the API status
     *
     * @throws Exception
     */
    void enableDisableEmailAlerts() throws Exception;

    /**
     * Enable Alerts based on the API status
     *
     * @throws Exception
     */
    void enableEmailAlerts() throws Exception;

    /**
     * Verify Additional Contact is deleted
     *
     * @throws Exception
     */
    void verifyAdditionalContactDelete() throws Exception;

    /**
     * Verify Phone and Email not exist in Alert profile
     *
     * @throws Exception
     */
    void verifyPhoneEmailNotInAlertProfile()throws Exception;
}

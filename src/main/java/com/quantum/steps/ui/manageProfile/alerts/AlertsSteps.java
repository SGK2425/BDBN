package com.quantum.steps.ui.manageProfile.alerts;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.When;

public class AlertsSteps extends PageObject_Base {

    /**
     * Click on My Alerts Button on Your Information Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on My Alerts Button on Your Information Page")
    public void clickMyAlertsOnYourInformationPage() throws Exception {
        alerts.clickOnMyAlertsButton();
    }

    /**
     * Wait For Alerts Preference page to Load
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Wait For Alerts Preference page to Load")
    public void waitForAlertPreferencePageToLoad() throws Exception {
        alerts.waitForAlertsPageToLoad();
    }

    /**
     * Verify Alerts Preference page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Alerts Preference page")
    public void verifyAlertPreferencePage() throws Exception {
        alerts.verifyAlertsPage();
    }

    /**
     * Verify Get your alerts on the BMO app tile
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Get your alerts on the BMO app tile")
    public void verifyGetYourAlertsOnBMOAppTile() throws Exception {
        alerts.verifyGetYourAlertOnBMOAppTile();
    }

    /**
     * Verify Alert Preferences tile
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Alerts preferences tile")
    public void verifyAlertsPreferenceTile() throws Exception {
        alerts.verifyAlertsPreferencesTile();
    }

    /**
     * Verify Quick Setup tile and takeover
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify quick setup tile and takeover")
    public void verifyQuickSetupTileAndTakeOver() throws Exception {
        alerts.verifyQuickSetupTileAndTakeOver();
    }

    /**
     * Verify Advance Setting tile and takeover
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Advance Setting tile and takeover")
    public void verifyAdvanceSettingTileAndTakeOver() throws Exception {
        alerts.verifyAdvanceSettingTileAndTakeOver();
    }

    /**
     * Click on Exit Button
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Exit Button")
    public void clickOnExitButton() throws Exception {
        alerts.clickOnExitOnTakeOver();
    }

    /**
     * Click on Leave on Alert Exit Banner
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Leave on Alert Exit Banner")
    public void clickOnLeaveOnAlertExitBanner() throws Exception {
        alerts.clickOnLeaveButton();
    }

    /**
     * Click on 'Verify' button for Mobile Number
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on 'Verify' button for Mobile Number")
    public void clickVerifyForMobileNumber() throws Exception {
        alerts.clickMobileNumberVerifyButton();
    }

    /**
     * Verify Mobile Number Verification Modal
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Mobile Number Verification Modal")
    public void verifyMobileNumberVerificationModal() throws Exception {
        alerts.verifyMobileNumberVerificationModal();
    }

    /**
     * Click on 'Send Verification' button on Verification Modal
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on 'Send Verification' button on Verification Modal")
    public void clickSendVerificationButton() throws Exception {
        alerts.clickSendVerificationButton();
    }

    /**
     * Verify Mobile Number One More Step Modal
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Mobile Number One More Step Modal")
    public void verifyMobileNumberOneMoreStepModal() throws Exception {
        alerts.verifyMobileNumberVerificationOneMoreStepModal();
    }

    /**
     * Click on 'I've Verified' button on One More Step Modal
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on 'I've Verified' button on One More Step Modal")
    public void clickIveVerifiedButton() throws Exception {
        alerts.clickIHaveVerifiedButton();
    }

    /**
     * Enable/Disable Email Alerts
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enable/Disable Email Alerts")
    public void enableOrDisableEmailAlerts() throws Exception {
        alerts.enableDisableEmailAlerts();
    }

    /**
     * Enable Email Alerts
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enable Email Alerts")
    public void enableEmailAlerts() throws Exception {
        alerts.enableEmailAlerts();
    }


    /**
     * Delete Additional Contact
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify Additional Contact delete$")
    public void verifyAdditionalContactDelete() throws Exception {
        alerts.verifyAdditionalContactDelete();
    }

    /**
     * No phone and Email contact in Alert profile
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify No Phone Email in Profile$")
    public void verifyPhoneEmailNotInAlertProfile() throws Exception{
        alerts.verifyPhoneEmailNotInAlertProfile();
    }
}


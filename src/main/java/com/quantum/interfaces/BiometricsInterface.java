package com.quantum.interfaces;

import com.quantum.steps.AutomationData;

public interface BiometricsInterface {

    /**
     * Click on Biometrics Card
     * @throws Exception
     */
    void clickOnBiometricsCard() throws Exception;
    /**
     * Verify Static Text on Biometrics Settings Screen
     * @throws Exception
     */
    void verifyBiometricsSettingsText() throws Exception;

    /**
     * Click on Biometrics Switch
     * @throws Exception
     */
    void clickOnBiometricSwitch() throws Exception;

    /**
     * Verify Biometrics Terms & Conditions Screen
     * @throws Exception
     */
    void verifyBiometricsTermsConditions() throws Exception;
    /**
     * verify Biometrics Switch Button is Turned off
     * @throws Exception
     */
    void verifyBiometricsSwitchTurnedOff() throws Exception;
    /**
     * Verify Biometrics Switch is Turned On
     * @throws Exception
     */
    void verifyBiometricsSwitchTurnedOn() throws Exception;

    /**
     * Click on Biometrics Switch to turn it off
     * @throws Exception
     */
    void clickOnBiometricSwitchTurnOff() throws Exception;
    /**
     * Click on I Agree button
     * @throws Exception
     */
    void clickOnAgreeButton() throws Exception;

    /**
     * Verify Biometrics Card
     * @throws Exception
     */
    void verifyBiometricsCard() throws Exception;
    /**
     * Verify biometrics static text when logged in again with different card
     * @throws Exception
     */
    void verifyBiometricsSettingsTextDifCard() throws Exception;

    /**
     * click on Log Out Button on biometrics settings screen
     * @throws Exception
     */
    void clickLogOutButton() throws Exception;

    /**
     * verify static text on log out pop up screen
     * @throws Exception
     */
    void verifyStaticTextLogOutScreen() throws Exception;
    /**
     * click on No Stay here button on log out pop up screen
     * @throws Exception
     */
    void clickNoStayButton() throws Exception;
    /**
     * click on No Stay here button on log out pop up screen
     * @throws Exception
     */
    void clickYesStayButton() throws Exception;

    /**
     * Click on Biometrics button on Sign In Screen.
     * @throws Exception
     */
    void clickBiometricsButtonOnSignIn() throws Exception;

    /**
     * Sign in using biometrics on sign in page
     * @throws Exception
     */
    void signInUsingBiometrics() throws Exception;
    /**
     * verify native prompt on face id
     * @throws Exception
     */
    void verifyNativePromptBiometrics() throws Exception;
    /**
     * click on Ok button on Face ID native prompt
     * @throws Exception
     */
    void clickOkButtonFaceID() throws Exception;

    /**
     * click on dont allow native pop up face id
     * @throws Exception
     */

    void clickDontAllowButtonFaceId() throws Exception;

    /**
     * verify the error message on sign in page
     * @throws Exception
     */
    void verifyBannerErrorSignInPage() throws Exception;
    /**
     * verify native pop up on biometrics turn off flow
     * @throws Exception
     */
    void verifyNativePopUpBiometricsTurnOff() throws Exception;

    /**
     * Click on Keep it on button on native pop up while turning off workflow biometrics
     * @throws Exception
     */
    void clickOnKeepItOnButton() throws Exception;

    /**
     * Click on Yes Turn off button on Native pop up screen for biometrics turn off workflow
     * @throws Exception
     */
    void clickOnYesTurnOffButton() throws Exception;

    /**
     * Verify banner error message when kill switch turns biometrics id access off
     * @throws Exception
     */
    void verifyBannerErrorSignInPageKillSwitch() throws Exception;

    /**
     * Verify Full Page error after accepting terms when kill switch ON
     * @throws Exception
     */
    void verifyFullPageErrorAcceptTermsAfterKillSwitch() throws Exception;

    /**
     * Inject Biometrics - FaceID or Fingerprint using Perfecto inbuilt methods.
     * @throws Exception
     */
    void injectBiometrics(AutomationData.Biometrics.RESULT_AUTH resultAuth, AutomationData.Biometrics.ERROR_TYPE errorType) throws Exception;
    /**
     * click on Maybe Later button on first time login
     * @throws Exception
     */
    void clickMaybeLater() throws Exception;

    /**
     * click on Yes Please button on first time login
     * @throws Exception
     */
    void clickYesPleaseButton() throws Exception;
    /**
     * verify Static Text for first time Biometrics Setup Flow
     * @throws Exception
     */
    void verifyStaticTextBiometricsSetupFlow() throws Exception;

    /**
     * verify banner error message after face id permission is disabled for bmo app
     * @throws Exception
     */
    void verifyBannerErrorSignInDisabledFaceID() throws Exception;
    /**
     * verify biometrics settings screen after dont allow native pop up is clicked while sign in using biometrics
     * @throws Exception
     */
    void verifyBiometricsSettingsDontAllowScreen() throws Exception;
    /**
     * click on Electronic Banking Agreement on Biometrics Terms & Conditions page
     * @throws Exception
     */
    void clickElectronicBankAgreement() throws Exception;
    /**
     * verify Static Text on Electronic Banking Agreement Page
     * @throws Exception
     */
    void verifyStaticTextElectronicBankingAgreement() throws Exception;
    /**
     * click on close button on Electronic Agreement page
     * @throws Exception
     */
    void clickCloseElectronicAgreement() throws Exception;
    /**
     * verfiy native pop up for leave and stay for Electronic Agreement page
     * @throws Exception
     */
    void verifyNativePopUpLeaveStayElectronicAgreement() throws Exception;
    /**
     * click on no stay button on Electronic Services Agreement native pop up
     * @throws Exception
     */
    void clickNoStayButtonEBS() throws Exception;
    /**
     * click on Yes Leave stay button on Electronic Services Agreement native pop up
     * @throws Exception
     */
    void clickYesLeaveButtonEBS() throws Exception;

}
package com.quantum.steps.ui.login.biometrics;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;


public class BiometricsSteps extends PageObject_Base {

    @QAFTestStep
    @And("^Verify Biometrics card$")
    public void verifyBiometricsCard() throws Exception{
        Logger.logStep("Verify Biometrics Card");
        biometrics.verifyBiometricsCard();
    }

    @QAFTestStep
    @And("^Click on Biometrics Card$")
    public void clickOnBiometricsCard() throws Exception{
        Logger.logStep(("Click on Biometrics Card"));
        biometrics.clickOnBiometricsCard();
    }

    @QAFTestStep
    @And("^Verify static text on Biometrics Settings Screen$")
    public void verifyBiometricsText() throws Exception{
        Logger.logStep("Verify Static Text on Biometrics Settings Screen");
        biometrics.verifyBiometricsSettingsText();
    }
    @QAFTestStep
    @And("^Verify static text on Biometrics Settings Screen after Dont Allow button is clicked for sign in using biometrics$")
    public void verifyBiometricsDontAllowScreen() throws Exception{
        Logger.logStep("Verify static text on Biometrics Settings Screen after Dont Allow button is clicked for sign in using biometrics");
        biometrics.verifyBiometricsSettingsDontAllowScreen();
    }

    @QAFTestStep
    @And("^Verify static text on Biometrics Settings Screen for different card$")
    public void verifyBiometricsTextDifCard() throws Exception{
        Logger.logStep("Verify Static Text on Biometrics Settings Screen");
        biometrics.verifyBiometricsSettingsTextDifCard();
    }

    @QAFTestStep
    @And("^Click on Biometrics Switch Button to Turn-On$")
    public void clickOnBiometricsSwitchTurnOn() throws Exception{
        Logger.logStep("Click on Biometrics Switch button to Turn it on");
        biometrics.clickOnBiometricSwitch();
    }
    @QAFTestStep
    @And("^Click on No Keep it ON Button on native pop up screen$")
    public void clickOnKeepItOnButton() throws Exception {
        Logger.logStep("User CLick on Stay Button Verified Me");
        biometrics.clickOnKeepItOnButton();
    }
    @QAFTestStep
    @And("^Click on Yes Turn Off button on confirmation pop-up screen$")
    public void clickOnYesTurnOffButton() throws Exception {
        Logger.logStep("User CLick on Stay Button Verified Me");
        biometrics.clickOnYesTurnOffButton();
    }
    @QAFTestStep
    @And("^Click on Biometrics Switch Button to Turn-Off$")
    public void clickOnBiometricsSwitchTurnOff() throws Exception{
        Logger.logStep("Click on Biometrics Switch button to turn it off");
        biometrics.clickOnBiometricSwitchTurnOff();
    }

    @QAFTestStep
    @And("^Verify native pop up for Turn-Off Biometrics Flow$")
    public void verifyNativePopUpBiometricsTurnOff() throws Exception {
        Logger.logStep("User Verify native pop up for Turn-Off Biometrics Flow");
        biometrics.verifyNativePopUpBiometricsTurnOff();
    }

    @QAFTestStep
    @And("^Click on Electronic Banking Services Agreement on Biometrics Terms and Conditions page$")
    public void clickElectronicBankAgreement() throws Exception {
        Logger.logStep("Click on Electronic Banking Agreement on Biometrics Terms & Conditions Page");
        biometrics.clickElectronicBankAgreement();
    }

    @QAFTestStep
    @And("^Verify static text on Electronic Banking Services Agreement page$")
    public void verifyStaticTextElectronicBankingAgreement() throws Exception {
        Logger.logStep("Verify static text on Electronic Banking Agreement on Biometrics Terms & Conditions Page");
        biometrics.verifyStaticTextElectronicBankingAgreement();
    }
    @QAFTestStep
    @And("^Verify static content on Biometrics Terms & Conditions screen$")
    public void verifyBiometricsTermsConditions() throws Exception{
        Logger.logStep("Verify static content on Biometrics Terms & Conditions Screen");
        biometrics.verifyBiometricsTermsConditions();
    }

    @QAFTestStep
    @And("^Click on I Agree Button on Biometrics Screen$")
    public void clickOnAgreeButton() throws Exception{
        Logger.logStep("click on I Agree button on Biometrics Screen");
        biometrics.clickOnAgreeButton();
    }

    @QAFTestStep
    @And("^Verify Biometrics Switch is turned on$")
    public void verifyBiometricsSwitchTurnedOn() throws Exception{
        Logger.logStep("Verify biometrics switch is turned on");
        biometrics.verifyBiometricsSwitchTurnedOn();
    }
    @QAFTestStep
    @And("^Verify Biometrics Switch is turned off$")
    public void verifyBiometricsSwitchTurnedOff() throws Exception{
        Logger.logStep("Verify biometrics switch is turned off");
        biometrics.verifyBiometricsSwitchTurnedOff();
    }

    @QAFTestStep
    @And("^Click on Log Out Button$")
    public void clickLogOutButton() throws Exception{
        Logger.logStep("Click on Log Out Button on Biometrics Settings Screen");
        biometrics.clickLogOutButton();
    }
    @QAFTestStep
    @And("^Verify static text on log out pop up screen$")
    public void verifyStaticTextLogOutScreen() throws Exception{
        Logger.logStep("verify static text on log out pop up screen");
        biometrics.verifyStaticTextLogOutScreen();
    }
    @QAFTestStep
    @And("^Click on No Stay here button on log out pop up screen$")
    public void clickNoStayButton() throws Exception{
        Logger.logStep("Click on No Stay here button on log out pop up screen");
        biometrics.clickNoStayButton();
    }
    @QAFTestStep
    @And("^Click on Yes Sign Out button on log out pop up screen$")
    public void clickYesStayButton() throws Exception{
        Logger.logStep("Click on No Stay here button on log out pop up screen");
        biometrics.clickYesStayButton();
    }
    @QAFTestStep
    @And("^Sign in Using Biometrics from sign in page$")
    public void signInUsingBiometrics() throws Exception{
        Logger.logStep("Sign in using biometrics on sign in page");
        biometrics.signInUsingBiometrics();
    }

    @QAFTestStep
    @And("^Click on Biometrics button from sign in page$")
    public void clickBiometricsButtonOnSignIn() throws Exception{
        Logger.logStep("Click on Biometrics button from sign in page");
        biometrics.clickBiometricsButtonOnSignIn();
    }
    @QAFTestStep
    @And("^Verify native prompt for Biometrics$")
    public void verifyNativePromptBiometrics() throws Exception{
        Logger.logStep("verify static text on native prompt for Biometrics");
        biometrics.verifyNativePromptBiometrics();
    }
    @QAFTestStep
    @And("^Click on Ok Button on native prompt$")
    public void clickOkButtonFaceID() throws Exception{
        Logger.logStep("click on Ok button on face id native prompt");
        biometrics.clickOkButtonFaceID();
    }
    @QAFTestStep
    @And("^Click on Dont Allow Button for Biometrics native prompt$")
    public void clickDontAllowButton() throws Exception{
        Logger.logStep("click on Ok button on face id native prompt");
        biometrics.clickDontAllowButtonFaceId();
    }
    @QAFTestStep
    @And("^Inject Biometrics - Success$")
    public void injectBiometricsSuccess() throws Exception {
        Logger.logStep("Injecting Biometrics");
        biometrics.injectBiometrics(AutomationData.Biometrics.RESULT_AUTH.SUCCESS, AutomationData.Biometrics.ERROR_TYPE.noError);
    }

    @QAFTestStep
    @And("^Verify banner error message on sign in page after disabling face id$")
    public void verifyBannerErrorSignInDisabledFaceID() throws Exception {
        Logger.logStep("verify the error message banner on sign in page");
        biometrics.verifyBannerErrorSignInDisabledFaceID();
    }
    @QAFTestStep
    @And("^Click on Maybe Later")
    public void clickMaybeLater() throws Exception{
        Logger.logStep(("Click on Maybe Later button on confirmation pop-up screen"));
        biometrics.clickMaybeLater();
    }
    @QAFTestStep
    @And("^Click on Yes Please Button")
    public void clickYesPlease() throws Exception{
        Logger.logStep(("Click on Yes Please Button button on confirmation pop-up screen"));
        biometrics.clickYesPleaseButton();
    }

    @QAFTestStep
    @And("^Verify banner error message and Biometrics button is disabled on sign in page$")
    public void verifyBannerErrorSignInPage() throws Exception {
        Logger.logStep("verify the error message banner on sign in page");
        biometrics.verifyBannerErrorSignInPage();
    }
    @QAFTestStep
    @And("^Verify Face ID banner error message when card disabled via Kill Switch$")
    public void verifyBannerErrorSignInPageKillSwitch() throws Exception {
        Logger.logStep("Verify Face ID banner error message when card disabled via Kill Switch");
        biometrics.verifyBannerErrorSignInPage();
        biometrics.verifyBannerErrorSignInPageKillSwitch();
    }

    @QAFTestStep
    @And("^Verify Accept Terms and Conditions Full Page Error after Kill Switch$")
    public void verifyFullPageErrorAcceptTermsAfterKillSwitch() throws Exception {
        Logger.logStep("Verify Accept Terms and Conditions Full Page Error after Kill Switch");
        biometrics.verifyFullPageErrorAcceptTermsAfterKillSwitch();
    }

    @QAFTestStep
    @And("^Navigate to Biometrics Settings$")
    public void navigateToBiometricsSettings() throws Exception {
        Logger.logStep("Navigate to Biometrics Settings");
        globalsNavigation.clickOnProfileIcon();
        manageProfile.clickProfileandSettings();
        manageProfile.clickPrivacyAndSecurityButton();
        biometrics.verifyBiometricsCard();
        biometrics.clickOnBiometricsCard();
        biometrics.verifyBiometricsSettingsText();
    }

    @QAFTestStep
    @And("^Make Biometrics Switch \"(.+)\"$")
    public void turnBiometricsSwitchOn(String switchStatus) throws Exception {
        Logger.logStep(String.format("Turn on biometrics switch: %s", switchStatus));
        if (switchStatus.equalsIgnoreCase(ON)) {
            biometrics.clickOnBiometricSwitch();
            biometrics.clickOnAgreeButton();
            biometrics.verifyBiometricsSwitchTurnedOn();
        } else if (switchStatus.equalsIgnoreCase(OFF)) {
            biometrics.clickOnBiometricSwitchTurnOff();
            switchToNativeContext();
            biometrics.verifyNativePopUpBiometricsTurnOff();
            common.clickYesButtonOnPopup();
            switchToWebViewContext();
            biometrics.verifyBiometricsSwitchTurnedOff();
        } else {
            throw new Exception(String.format("Switch status '%s' NOT recognized, hence failing", switchStatus));
        }
    }

    @QAFTestStep
    @And("^Verify static text for first time biometrics setup flow$")
    public void verifyStaticTextFirstTimeBiometricsSetup() throws Exception {
        Logger.logComment("Verify Static Text for first time biometrics setup flow");
        biometrics.verifyStaticTextBiometricsSetupFlow();
    }

    @QAFTestStep
    @And("^Click on Close Button on Electronic Banking Services Agreement page$")
    public void clickCloseElectronicAgreement() throws Exception {
        Logger.logStep("Verify Static Text for first time biometrics setup flow");
        biometrics.clickCloseElectronicAgreement();
    }
    @QAFTestStep
    @And("^Verify native pop up for Leave and Stay Electronic Banking Services Agreement page$")
    public void verifyNativePopUpLeaveStayElectronicAgreement() throws Exception {
        Logger.logStep("Verify Static Text for first time biometrics setup flow");
        biometrics.verifyNativePopUpLeaveStayElectronicAgreement();
    }
    @QAFTestStep
    @And("^Click on No Stay button on notification popup for Electronic Banking Services Agreement page$")
    public void clickNoStayButtonEBS() throws Exception {
        Logger.logStep("Click on No Stay button on notification popup for Electronic Banking Services Agreement page");
        biometrics.clickNoStayButtonEBS();
    }
    @QAFTestStep
    @And("^Click on Yes Leave button on notification popup for Electronic Banking Services Agreement page$")
    public void clickYesLeaveButtonEBS() throws Exception {
        Logger.logStep("Click on No Stay button on notification popup for Electronic Banking Services Agreement page");
        biometrics.clickYesLeaveButtonEBS();
    }
}
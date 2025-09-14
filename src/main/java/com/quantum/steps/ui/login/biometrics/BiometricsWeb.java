package com.quantum.steps.ui.login.biometrics;

import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import org.testng.Assert;
import com.quantum.locale.LocaleWeb;
import org.openqa.selenium.By;

public class BiometricsWeb extends BiometricsBase {
    private static By biometricsCard = By.xpath(String.format("//p[text()='%s']", LocaleWeb.Biometrics.biometricsCardText));
    private static By biometricsCardText= By.xpath(String.format("//p[text()='%s']", LocaleWeb.Biometrics.biometricsCardText1));


    @Override
    public void verifyBiometricsCard() throws Exception {
        Assert.assertFalse(isElementExistsOnScreenBy(biometricsCard, AutomationData.WAIT_TIME_10S), "Biometrics Card exist");
        Assert.assertFalse(isElementExistsOnScreenBy(biometricsCardText, AutomationData.WAIT_TIME_10S), "Biometrics Card exist");
    }
    @Override
    public void clickOnBiometricsCard() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void verifyBiometricsSettingsText() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void clickOnBiometricSwitch() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }
    @Override
    public void verifyBiometricsTermsConditions() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }
    @Override
    public void verifyBiometricsSwitchTurnedOn() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }
    @Override
    public void clickOnBiometricSwitchTurnOff() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }
    @Override
    public void verifyBiometricsSwitchTurnedOff() throws Exception {
        throw new Exception("Not implemented for Web");
    }
    @Override
    public void clickOnAgreeButton() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }
    @Override
    public void verifyBiometricsSettingsTextDifCard() throws Exception{
        throw new Exception("Not yet implemented for Web!!!");
    }
    @Override
    public void clickLogOutButton() throws Exception{
        throw new Exception("Not yet implemented for Web!!!");
    }
    @Override
    public void verifyStaticTextLogOutScreen() throws Exception{
        throw new Exception("Not yet implemented for Web!!!");
    }
    @Override
    public void clickNoStayButton() throws Exception{
        throw new Exception("Not yet implemented for Web!!!");
    }
    @Override
    public void clickYesStayButton() throws Exception{
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void clickBiometricsButtonOnSignIn() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void signInUsingBiometrics() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }
    @Override
    public void verifyNativePromptBiometrics() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void clickOkButtonFaceID() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void clickDontAllowButtonFaceId() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void verifyBannerErrorSignInPage() throws Exception{
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void verifyNativePopUpBiometricsTurnOff() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }
    @Override
    public void clickOnKeepItOnButton() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }
    @Override
    public void clickOnYesTurnOffButton() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void verifyBannerErrorSignInPageKillSwitch() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void verifyFullPageErrorAcceptTermsAfterKillSwitch() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void injectBiometrics(AutomationData.Biometrics.RESULT_AUTH resultAuth, AutomationData.Biometrics.ERROR_TYPE errorType) throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }
    @Override
    public void clickMaybeLater() throws Exception {
        Logger.logComment("clickMaybeLater() - method not required for Web");
    }

    @Override
    public void clickYesPleaseButton() throws Exception {
        throw new Exception("Not yet implemented for Web");
    }

    @Override
    public void verifyStaticTextBiometricsSetupFlow() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void verifyBannerErrorSignInDisabledFaceID() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void verifyBiometricsSettingsDontAllowScreen() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void clickElectronicBankAgreement() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void verifyStaticTextElectronicBankingAgreement() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void clickCloseElectronicAgreement() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");

    }

    @Override
    public void verifyNativePopUpLeaveStayElectronicAgreement() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void clickNoStayButtonEBS() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void clickYesLeaveButtonEBS() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }
}
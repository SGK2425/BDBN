package com.quantum.steps.ui.login.biometrics;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.utils.DeviceUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;

public class BiometricsMobile extends BiometricsBase{
    private static final By accountSummaryContainer = By.xpath("//app-accounts");
    private static final By accountSummaryXpath = new ByChained(accountSummaryContainer, By.xpath("//app-accounts-list"));
    private static By cancelButton = By.xpath(String.format("//div[@class='show-small-screen-button-layout']//fdc-button//span[text()='%s']", LocaleWeb.Biometrics.cancelButton));
    private static By biometricsCard = By.xpath(String.format("//p[contains(text(),'%s')]", LocaleWeb.Biometrics.biometricsCardText));
    private static By biometricsCardText= By.xpath(String.format("//p[contains(text(),'%s')]", LocaleWeb.Biometrics.biometricsCardText1));
    private static By biometricsSettingsTitle= By.xpath(String.format("//h1[contains(text(),'%s')]", LocaleWeb.Biometrics.biometricsSettingsTitle));
    private static By biometricsSettingsSubTitle= By.xpath(String.format("//*[@class='fdc-body1 mt-16p']", LocaleWeb.Biometrics.biometricsSettingsSubTitle));
    private static By biometricsSettingsTitleTxt1= By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.Biometrics.biometricsSettingsTitleTxt1));

    private static By biometricsSettingsAndroidTitleTxt= By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.Biometrics.biometricsSettingsAndroidTitleTxt));
    private static By logOutButton= By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.Biometrics.logOutButtonTxt));
    private static By logOutButtonAndroid= By.xpath("//*[contains(@id,'biometrics-logout-btn')]//*[contains(@class,'mercury link primary medium ai-center ng-star-inserted')]");

    private static By biometricsSwitchTitle= By.xpath("//*[contains(@class,'switch-label fdc-body1 ng-star-inserted')]");
    private static By biometricsSwitchOff= By.xpath("//*[@class='bmo-switch']");
    private static By biometricsSwitchOn= By.xpath("//*[@class='bmo-switch-rail active']");
    private static By biometricsTermsConditionsTitle= By.xpath(String.format("//*[contains(text(),'%s')]",LocaleWeb.Biometrics.biometricsTermsConditionsTitle));
    private static By biometricsTermsConditionsSubTitle1= By.xpath("//*[@class='fdc-body1 ng-star-inserted']");
    private static By biometricsAndroidTermsConditionsSubTitle1= By.xpath("//*[contains(@class,'mt-32p fdc-title1 bold ng-star-inserted')]");
    private static By biometricsTermsConditionsSubTitle2= By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.Biometrics.biometricsTermsConditionsSubTitle2));

    private static By biometricsAndroidTermsConditionsSubTitle2= By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.Biometrics.biometricsAndroidTermsConditionsSubTitle2));
    private static By biometricsAndroidTermsConditionsSubTitle3 = By.xpath(String.format("//*[contains(@class,'list-wrapper mb-48p ng-star-inserted')]"));

    private static By biometricsTermsConditionsSubTitle3= By.xpath(String.format("//*[@class='list-wrapper mb-48p ng-star-inserted']//span[contains(text(),'%s')]", LocaleWeb.Biometrics.biometricsTermsConditionsSubTitle3));
    private static By biometricsTermsConditionsSubTitle4= By.xpath(String.format("//span[text()='%s']", LocaleWeb.Biometrics.biometricsTermsConditionsSubTitle4));

    private static By electronicBankingAgreementTitleAndroid = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.Biometrics.biometricsTermsConditionsSubTitle4));
    private static By electronicBankingAgreementTitleAndroid1 = By.xpath("//*[@resource-id='com.bmo.mobile:id/action_bar']");//, LocaleWeb.Biometrics.biometricsTermsConditionsSubTitle4));


    private static By biometricsTermsConditionsSubTitle5= By.xpath(String.format("//LI[text()='%s']", LocaleWeb.Biometrics.biometricsTermsConditionsSubTitle5));
    private static By biometricsAgreeButton= By.xpath(String.format("//div[@class='show-small-screen-button-layout']//fdc-button//span[contains(text(),'%s')]", LocaleWeb.Biometrics.biometricsAgreeButton));
    private static By biometricsSwitchTurnedOn= By.xpath("//*[contains(@class,'bmo-switch active')]");
    private static By biometricsSwitchTurnedOff= By.xpath("//*[@class='bmo-switch']");
    private static By nativePopUpBioTurnOffTitle = By.xpath(String.format("//*[contains(@label,'%s')]", LocaleWeb.ManageProfile.nativePopUpBioTurnOffTitle));
    private static By nativePopUpBioTurnOffSubTitle = By.xpath(String.format("//*[contains(@label,'%s')]", LocaleWeb.ManageProfile.nativePopUpBioTurnOffSubTitle));

    private static By nativePopUpBioTurnOffTitle1 = By.xpath("//*[contains(@resource-id,'android:id/alertTitle')]");

    private static By nativePopUpBioTurnOffSubTitle1 = By.xpath(String.format("//*[contains(@resource-id,'android:id/scrollView')]", LocaleWeb.ManageProfile.nativePopUpBioTurnOffSubTitle));

    private static By logOutButtonPopUpTitle= By.xpath("(//h2[@id='biometrics-logout-takeover-banner-banner-header'])[1]");

    private static By logOutYesButton= By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.Biometrics.logOutYesButton));

    private static By logOutNoButton= By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.Biometrics.logOutNoButton));
    private static By useFaceIDButton = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.Biometrics.useFaceIdButton));
    private static By useBiometricsIDButton = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.Biometrics.useBiometricsIDButton));
    private static By nativePromptFaceIdTitle = By.xpath(String.format("//*[contains(@value,'%s')]", LocaleWeb.Biometrics.nativePromptFaceIdTitle));
    private static By nativePromptFaceIdSubTitle = By.xpath(String.format("//*[contains(@label,'%s')]", LocaleWeb.Biometrics.nativePromptFaceIdSubTitle));
    private static By nativePromptFaceIdDontAllow = By.xpath(String.format("//*[contains(@label,'%s')]", LocaleWeb.Biometrics.nativePromptFaceIdDontAllow));
    private static By nativePromptFaceIdOk = By.xpath(String.format("//*[contains(@label,'%s')]", LocaleWeb.Biometrics.nativePromptFaceIdOk));

    private static By nativePromptAndroid = By.xpath("//*[contains(@resource-id,'android:id/content')]");
    private static By bannerErrorMessageTxtTitle = By.xpath("//fdc-notification-banner[contains(@id,'lp-banner-danger')]");
    private static By nativeKeepItOnButton = By.xpath(String.format("//*[contains(@label,'%s')]", LocaleWeb.ManageProfile.nativeKeepItOnButton));
    private static By nativeKeepItOffButton = By.xpath(String.format("//*[contains(@label,'%s')]", LocaleWeb.ManageProfile.nativeKeepItOffButton));

    private static By nativeKeepItOnButtonAndroid = By.xpath(String.format("//*[contains(@resource-id,'android:id/button2')]"));
    private static By nativeKeepItOffButtonAndroid = By.xpath(String.format("//*[contains(@resource-id,'android:id/button1')]"));

    private static By nativeCancelAndroid = By.xpath("//*[contains[@resource-id,'com.samsung.android.biometrics.app.setting:id/id_prompt_negative_button')]");
    private final By bannerErrorFaceIDTurnedOff = By.xpath(String.format("//fdc-notification-banner[@id='lp-banner-danger']//*[contains(text(),'%s')]", LocaleWeb.Biometrics.errorFaceIDTurnedOff));

    private final By bannerErrorBiometricsIDTurnedOff = By.xpath(String.format("//fdc-notification-banner[@id='lp-banner-danger']//*[contains(text(),'%s')]", LocaleWeb.Biometrics.errorBiometricsIDTurnedOff));
    private final By bannerErrorPleaseCallText = By.xpath(String.format("//fdc-notification-banner[@id='lp-banner-danger']//*[contains(text(),'%s')]", LocaleWeb.Biometrics.errorPleaseCallText));
    private final By bannerErrorPleaseCallNumber = By.xpath(String.format("//fdc-notification-banner[@id='lp-banner-danger']//*[contains(text(),'%s')]", LocaleWeb.Biometrics.errorPleaseCallNumber));

    private final By pageErrorBiometricsDisabled = By.xpath(String.format("//*[@class='error-message']//*[contains(text(),'%s')]", LocaleWeb.Biometrics.errorTextAcceptTerms));
    private final By pageErrorPleaseCallNumber = By.xpath(String.format("//*[@class='error-message']//*[contains(text(),'%s')]", LocaleWeb.Biometrics.errorPleaseCallNumber));

    public static By maybeLaterNotificationText = By.xpath(String.format("//fdc-button//span[text()='%s']", LocaleWeb.Biometrics.maybeLaterNotificationText));
    public static By yesPleaseText = By.xpath(String.format("//fdc-button//span[text()='%s']", LocaleWeb.Biometrics.yesPleaseText));
    public static By biometricsSetupFlowScreen = By.xpath("//*[contains(@id,'biometric-intro-locker-image')]"); //
    public static By biometricsSetupSubTitleText = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.Biometrics.biometricsSetupSubTitleText));
    public static By biometricsSetupSubTitleText1 = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.Biometrics.biometricsSetupSubTitleText1));
    public static By biometricsSetupSubTitleText2 = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.Biometrics.biometricsSetupSubTitleText2));
    public static By biometricsSetupSubTitleText3 = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.Biometrics.biometricsSetupSubTitleText3));
    private static By bannerErrorMessageDisableFaceIdTitle = By.xpath(String.format("//*[contains(@value,'%s')]", LocaleWeb.Biometrics.bannerErrorMessageDisableFaceIdTitle));
    private static By electronicBankingAgreementTitleIOS = By.xpath(String.format("//XCUIElementTypeNavigationBar//*[contains(@label,'%s')]",LocaleWeb.Biometrics.biometricsTermsConditionsSubTitle4));
    private static By electronicBankingAgreementTitleAndroidXpath = By.xpath(String.format("//*[contains(@resource-id,'com.bmo.mobile:id/action_bar')]//*[contains(@text,'%s')]",LocaleWeb.Biometrics.biometricsTermsConditionsSubTitle4));

    private static By electronicBankingAgreementSubTitleOneIOS = By.xpath(String.format("//*[contains(@value,'1')]//*[@label,'%s')]",LocaleWeb.Biometrics.biometricsTermsConditionsSubTitle4));
    private static By electronicBankingAgreementSubTitleAndroid = By.xpath("//*[contains(@class,'ac-size-h1')]");//,LocaleWeb.Biometrics.biometricsTermsConditionsSubTitle4));
    private static By electronicBankingAgreementSubTitleOneTextIOS = By.xpath(String.format("//*[contains(@label,'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleOneText));
    private static By electronicBankingAgreementSubTitleOneTextAndroid = By.xpath(String.format("//*[contains(text(),'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleOneTextAndroid));

    private static By electronicBankingAgreementSubTitleOneText2IOS = By.xpath(String.format("//*[contains(@value,'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleOneText2));
    private static By electronicBankingAgreementSubTitleOneText2Android = By.xpath(String.format("//i[contains(text(),'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleOneText2Android));
    private static By electronicBankingAgreementSubTitleOneText3IOS = By.xpath(String.format("//*[contains(@label,'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleOneText3));
    private static By electronicBankingAgreementSubTitleOneText3Android = By.xpath(String.format("//*[contains(text(),'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleOneText3));

    private static By electronicBankingAgreementSubTitleOneText4IOS = By.xpath(String.format("//*[contains(@label,'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleOneText4));
    private static By electronicBankingAgreementSubTitleOneText4Android = By.xpath(String.format("//*[contains(text(),'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleOneText4));

    private static By electronicBankingAgreementSubTitleOneText5IOS = By.xpath(String.format("//*[contains(@label,'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleOneText5));
    private static By electronicBankingAgreementSubTitleOneText5Android = By.xpath(String.format("//*[contains(text(),'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleOneText5));

    private static By electronicBankingAgreementSubTitleTwoIOS = By.xpath(String.format("//*[contains(@value,'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleTwo));
    private static By electronicBankingAgreementSubTitleTwoAndroid = By.xpath(String.format("//*[contains(text(),'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleTwoAndroid));
    private static By electronicBankingAgreementSubTitleTwoText1IOS = By.xpath(String.format("//*[contains(@label,'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleTwoText1));
    private static By electronicBankingAgreementSubTitleTwoText1Android = By.xpath(String.format("//*[contains(text(),'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleTwoText1));

    private static By electronicBankingAgreementSubTitleTwoText2IOS = By.xpath(String.format("//*[contains(@value,'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleTwoText2));
    private static By electronicBankingAgreementSubTitleTwoText2Android = By.xpath(String.format("//*[contains(text(),'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleTwoText2Android));
    private static By electronicBankingAgreementSubTitleTwoText3IOS = By.xpath(String.format("//*[contains(@label,'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleTwoText3));
    private static By electronicBankingAgreementSubTitleTwoText3Android = By.xpath(String.format("//*[contains(text(),'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleTwoText3));
    private static By electronicBankingAgreementSubTitleTwoText4IOS = By.xpath(String.format("//*[contains(@label,'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleTwoText4));
    private static By electronicBankingAgreementSubTitleTwoText4Android = By.xpath(String.format("//*[contains(text(),'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleTwoText4));
    private static By electronicBankingAgreementSubTitleTwoText5IOS = By.xpath(String.format("//*[contains(@label,'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleTwoText5));
    private static By electronicBankingAgreementSubTitleTwoText5Android = By.xpath(String.format("//*[contains(@text,'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleTwoText5));
    private static By electronicBankingAgreementSubTitleTwoText6IOS = By.xpath(String.format("//*[contains(@label,'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleTwoText6));
    private static By electronicBankingAgreementSubTitleTwoText7IOS = By.xpath(String.format("//*[contains(@label,'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleTwoText7));
    private static By electronicBankingAgreementSubTitleTwoText7Android = By.xpath(String.format("//*[contains(@label,'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleTwoText7));
    private static By electronicBankingAgreementSubTitleTwoText8IOS = By.xpath(String.format("//*[contains(@label,'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleTwoText8));
    private static By electronicBankingAgreementSubTitleTwoText8aIOS = By.xpath(String.format("//*[contains(@label,'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleTwoText8a));
    private static By electronicBankingAgreementSubTitleTwoText8bIOS = By.xpath(String.format("//*[contains(@label,'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleTwoText8b));
    private static By electronicBankingAgreementSubTitleTwoText8Android = By.xpath(String.format("//*[contains(text(),'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleTwoText8));
    private static By electronicBankingAgreementSubTitleTwoText9IOS = By.xpath(String.format("//*[contains(@label,'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleTwoText9));
    private static By electronicBankingAgreementSubTitleTwoText10IOS = By.xpath(String.format("//*[contains(@label,'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleTwoText10));
    private static By electronicBankingAgreementSubTitleTwoText11IOS = By.xpath(String.format("//*[contains(@label,'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleTwoText11));
    private static By electronicBankingAgreementSubTitleTwoText12IOS = By.xpath(String.format("//*[contains(@label,'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleTwoText12));
    private static By electronicBankingAgreementSubTitleTwoText12Android = By.xpath(String.format("//*[contains(text(),'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleTwoText12));
    private static By electronicBankingAgreementSubTitleTwoText13IOS = By.xpath(String.format("//*[contains(@label,'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleTwoText13));
    private static By electronicBankingAgreementSubTitleTwoText14IOS = By.xpath(String.format("//*[contains(@label,'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleTwoText14));
    private static By electronicBankingAgreementSubTitleTwoText14Android = By.xpath(String.format("//*[contains(text(),'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleTwoText14));
    private static By electronicBankingAgreementSubTitleTwoText15IOS = By.xpath(String.format("//*[contains(@label,'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleTwoText15));
    private static By electronicBankingAgreementSubTitleTwoText16IOS = By.xpath(String.format("//*[contains(@label,'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleTwoText16));
    private static By electronicBankingAgreementSubTitleTwoText17IOS = By.xpath(String.format("//*[contains(@label,'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleTwoText17));
    private static By electronicBankingAgreementSubTitleTwoText18IOS = By.xpath(String.format("//*[contains(@label,'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleTwoText18));
    private static By electronicBankingAgreementSubTitleTwoText19IOS = By.xpath(String.format("//*[contains(@label,'%s')]",LocaleWeb.Biometrics.electronicBankingAgreementSubTitleTwoText19));

    private static By electronicBankingAgreementBackToTopTextIOS = By.xpath(String.format("//XCUIElementTypeLink[contains(@label,'%s')]", LocaleWeb.Biometrics.electronicBankingAgreementBackToTopText));
    private static By electronicBankingAgreementCloseXpathIOS = By.xpath("//XCUIElementTypeNavigationBar//XCUIElementTypeButton");//[@label='%s')]", LocaleWeb.Biometrics.electronicBankingAgreementCloseText));
    private static By electronicBankingAgreementCloseXpathAndroid = By.xpath("//*[contains(@class,'android.widget.ImageButton')]");//, LocaleWeb.Biometrics.electronicBankingAgreementCloseTextAndroid));
    private static By electronicBankingAgreementLeaveTextIOS = By.xpath(String.format("//*[contains(@label,'%s')]", LocaleWeb.Biometrics.electronicBankingAgreementLeaveText));
    private static By electronicBankingAgreementLeaveTextAndroid = By.xpath("//*[contains(@resource-id,'android:id/alertTitle')]");
    private static By electronicBankingAgreementLeaveText1IOS = By.xpath(String.format("//*[contains(@label,'%s')]", LocaleWeb.Biometrics.electronicBankingAgreementLeaveText1));
    private static By electronicBankingAgreementLeaveText1Android = By.xpath("//*[contains(@resource-id,'android:id/scrollView')]");
    private static By electronicBankingAgreementNoStayButtonIOS = By.xpath(String.format("//*[contains(@label,'%s')]", LocaleWeb.Biometrics.electronicBankingAgreementNoStayButton));
    private static By electronicBankingAgreementNoStayButtonAndroid = By.xpath("//*[contains(@resource-id,'android:id/button2')]");
    private static By electronicBankingAgreementYesLeaveButtonIOS = By.xpath(String.format("//*[contains(@label,'%s')]", LocaleWeb.Biometrics.electronicBankingAgreementYesLeaveButton));
    private static By electronicBankingAgreementYesLeaveButtonAndroid = By.xpath("//*[contains(@resource-id,'android:id/button1')]");


    @Override
    public void verifyBiometricsCard() throws Exception {
        if (AutomationData.isDebitCardRetail()) {
            Assert.assertTrue(isElementExistsOnScreenBy(biometricsCard, AutomationData.WAIT_TIME_10S), "Biometrics Card does not exist");
            Assert.assertTrue(isElementExistsOnScreenBy(biometricsCardText, AutomationData.WAIT_TIME_5_MS));
        } else {
            Assert.assertFalse(isElementExistsOnScreenBy(biometricsCard, AutomationData.WAIT_TIME_10S), "Biometrics Card exist");
            Assert.assertFalse(isElementExistsOnScreenBy(biometricsCardText, AutomationData.WAIT_TIME_10S), "Biometrics Card exist");
        }
    }

    @Override
    public void clickOnBiometricsCard() throws Exception{
        clickElementBy(biometricsCard, AutomationData.WAIT_TIME_10S);
    }

    @Override
    public void verifyBiometricsSettingsText() throws Exception{
        Assert.assertTrue(isElementExistsOnScreenBy(biometricsSettingsTitle, AutomationData.WAIT_TIME_10S),"Unable to verify Title on Biometrics Settings Screen");
        Assert.assertTrue(isElementExistsOnScreenBy(biometricsSettingsSubTitle, AutomationData.WAIT_TIME_10S),"Unable to verify Sub-Title on Biometrics Settings Screen");
        Assert.assertTrue(isElementExistsOnScreenBy(biometricsSwitchTitle, AutomationData.WAIT_TIME_10S), "unable to verify biometric switch title");
    }

    @Override
    public void verifyBiometricsSettingsTextDifCard() throws Exception {
        if (isIOS()) {
            Assert.assertTrue(isElementExistsOnScreenBy(biometricsSettingsTitle, AutomationData.WAIT_TIME_20S), "Unable to verify Title on Biometrics Settings Screen");
            Assert.assertTrue(isElementExistsOnScreenBy(biometricsSettingsTitleTxt1, AutomationData.WAIT_TIME_20S), "Unable to verify Sub-Title1 on Biometrics Settings Screen");
            Assert.assertTrue(isElementExistsOnScreenBy(logOutButton, AutomationData.WAIT_TIME_20S), "Unable to verify Sub-Title2 on Biometrics Settings Screen");
        } else {
            Assert.assertTrue(isElementExistsOnScreenBy(biometricsSettingsTitle, AutomationData.WAIT_TIME_20S), "Unable to verify Title on Biometrics Settings Screen");
            Assert.assertTrue(isElementExistsOnScreenBy(biometricsSettingsAndroidTitleTxt, AutomationData.WAIT_TIME_20S), "Unable to verify Sub-Title1 on Biometrics Settings Screen");
            Assert.assertTrue(isElementExistsOnScreenBy(logOutButtonAndroid, AutomationData.WAIT_TIME_20S), "Unable to verify Log Out Button on Biometrics Settings Screen");
        }
    }

    @Override
    public void verifyBiometricsTermsConditions() throws Exception {
        if (isIOS()) {
            waitForAnElementPresenceToBeLocatedBy(biometricsTermsConditionsTitle, AutomationData.WAIT_TIME_60S);
            Assert.assertTrue(isElementExistsOnScreenBy(biometricsTermsConditionsTitle, AutomationData.WAIT_TIME_5S), "Unable to verify Title on Biometrics Terms Conditions Screen");
            Assert.assertTrue(isElementExistsOnScreenBy(biometricsTermsConditionsSubTitle1, AutomationData.WAIT_TIME_5S), "Unable to verify Sub-Title1 on Biometrics Terms Conditions Screen");
            Assert.assertTrue(isElementExistsOnScreenBy(biometricsTermsConditionsSubTitle2, AutomationData.WAIT_TIME_5S), "Unable to verify Sub-Title2 on Biometrics Terms Conditions Screen");
            //Assert.assertTrue(isElementExistsOnScreenBy(biometricsTermsConditionsSubTitle3, AutomationData.WAIT_TIME_5S),"Unable to verify Sub-Title3 on Biometrics Terms Conditions Screen");
            Assert.assertTrue(isElementExistsOnScreenBy(biometricsTermsConditionsSubTitle4, AutomationData.WAIT_TIME_5S), "Unable to verify Sub-Title4 on Biometrics Terms Conditions Screen");
            //Assert.assertTrue(isElementExistsOnScreenBy(biometricsTermsConditionsSubTitle5, AutomationData.WAIT_TIME_5S),"Unable to verify Sub-Title5 on Biometrics Terms Conditions Screen");
            Assert.assertTrue(isElementExistsOnScreenBy(biometricsAgreeButton, AutomationData.WAIT_TIME_5_MS), "Unable to verify Agree button on Biometrics Terms Conditions Screen");
            Assert.assertTrue(isElementExistsOnScreenBy(cancelButton, AutomationData.WAIT_TIME_5_MS), "Unable to verify Agree button on Biometrics Terms Conditions Screen");
        } else {
            Assert.assertTrue(isElementExistsOnScreenBy(biometricsTermsConditionsTitle, AutomationData.WAIT_TIME_5S), "Unable to verify Title on Biometrics Terms Conditions Screen");
            Assert.assertTrue(isElementExistsOnScreenBy(biometricsAndroidTermsConditionsSubTitle1, AutomationData.WAIT_TIME_5S), "Unable to verify Sub-Title1 on Biometrics Terms Conditions Screen");
            Assert.assertTrue(isElementExistsOnScreenBy(biometricsAndroidTermsConditionsSubTitle2, AutomationData.WAIT_TIME_5S), "Unable to verify Sub-Title2 on Biometrics Terms Conditions Screen");
            Assert.assertTrue(isElementExistsOnScreenBy(biometricsAndroidTermsConditionsSubTitle3, AutomationData.WAIT_TIME_20S), "Unable to verify SubTitle3 on Biometrics Terms Conditions Screen");
        }
    }

    @Override
    public void clickOnBiometricSwitch() throws Exception{
        clickElementBy(biometricsSwitchOff, AutomationData.WAIT_TIME_10S);
    }
    @Override
    public void clickOnBiometricSwitchTurnOff() throws Exception{
        clickElementBy(biometricsSwitchOn, AutomationData.WAIT_TIME_10S);
    }
    @Override
    public void clickLogOutButton() throws Exception{
        if(isIOS()){
            clickElementBy(logOutButton, AutomationData.WAIT_TIME_10S);
        }else{
            clickElementBy(logOutButtonAndroid, AutomationData.WAIT_TIME_10S);
        }
    }
    @Override
    public void verifyStaticTextLogOutScreen() throws Exception{
        Assert.assertTrue(isElementExistsOnScreenBy(logOutNoButton, AutomationData.WAIT_TIME_10S),"unable to verify title on Log Out Pop up screen");
        Assert.assertTrue(isElementExistsOnScreenBy(logOutYesButton, AutomationData.WAIT_TIME_10S),"unable to verify title on Log Out Pop up screen");
    }
    @Override
    public void clickNoStayButton() throws Exception{
        clickElementBy(logOutNoButton, AutomationData.WAIT_TIME_10S);
    }
    @Override
    public void clickYesStayButton() throws Exception{
        clickElementBy(logOutYesButton, AutomationData.WAIT_TIME_10S);
    }
    @Override
    public void clickOnAgreeButton() throws Exception{
        clickElementBy(biometricsAgreeButton, AutomationData.WAIT_TIME_10S);
    }

    @Override
    public void verifyBiometricsSwitchTurnedOn() throws Exception{
        waitForAnElementPresenceToBeLocatedBy(biometricsSwitchTurnedOn, AutomationData.WAIT_TIME_60S);
        Assert.assertTrue(isElementExistsOnScreenBy(biometricsSwitchTurnedOn, AutomationData.WAIT_TIME_30S), "biometrics switch is not turned on");
    }

    @Override
    public void verifyBiometricsSwitchTurnedOff() throws Exception{
        waitForElementToPresentAndDisplayed(biometricsSwitchTurnedOff, AutomationData.WAIT_TIME_30S);
        Assert.assertTrue(isElementExistsOnScreenBy(biometricsSwitchTurnedOff, AutomationData.WAIT_TIME_10S),"Biometrics switch is not turned off");
    }

    @Override
    public void signInUsingBiometrics() throws Exception{
        clickBiometricsButtonOnSignIn();
        switchToNativeContext();
        verifyNativePromptBiometrics();
        clickOkButtonFaceID();
        injectBiometrics(AutomationData.Biometrics.RESULT_AUTH.SUCCESS, AutomationData.Biometrics.ERROR_TYPE.noError);
        switchToWebViewContext();
    }

    @Override
    public void clickBiometricsButtonOnSignIn() throws Exception {
        if (isIOS()) {
            clickElementBy(useFaceIDButton, AutomationData.WAIT_TIME_10S);
            Thread.sleep(1000);
        } else {
            clickElementBy(useBiometricsIDButton, AutomationData.WAIT_TIME_10S);
        }
    }

    @Override
    public void verifyNativePromptBiometrics() throws Exception{
        if(isIOS()) {
            Assert.assertTrue(isElementExistsOnScreenBy(nativePromptFaceIdTitle, AutomationData.WAIT_TIME_10S), "Unable to verify title on native prompt for face id");
            Assert.assertTrue(isElementExistsOnScreenBy(nativePromptFaceIdSubTitle, AutomationData.WAIT_TIME_10S), "Unable to verify sub-title on native prompt for face id");
            Assert.assertTrue(isElementExistsOnScreenBy(nativePromptFaceIdDontAllow, AutomationData.WAIT_TIME_10S), "Unable to verify dont allow button on native prompt for face id");
            Assert.assertTrue(isElementExistsOnScreenBy(nativePromptFaceIdOk, AutomationData.WAIT_TIME_10S), "Unable to verify dont allow button on native prompt for face id");
        }else{
            Assert.assertTrue(isElementExistsOnScreenBy(nativePromptAndroid, AutomationData.WAIT_TIME_10S),"Unable to verify native prompt for sign in using Android biometrics");
        }
    }

    @Override
    public void clickOkButtonFaceID() throws Exception{
        if(isIOS()){
            clickElementBy(nativePromptFaceIdOk, AutomationData.WAIT_TIME_10S);
        }else{
            Logger.logComment("No need to click on ok for this platform");
        }
    }

    @Override
    public void clickDontAllowButtonFaceId() throws Exception{
        if(isIOS()){
            clickElementBy(nativePromptFaceIdDontAllow, AutomationData.WAIT_TIME_10S);
        } else {
            try {
                Logger.logComment("Don't Allow native pop up is not applicable for Android and hence logging in");
                injectSuccessFaceID();
                switchToWebViewContext();
                accountSummary.waitForAccountsSummaryScreenToLoad();
                loginScreen.signOut();
                switchToNativeContext();
            } catch (Exception e) {
                Logger.logWarning(String.format("Unable to inject desired biometrics"));
                throw e;
            }

        }
    }

    @Override
    public void verifyBannerErrorSignInPage() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(bannerErrorMessageTxtTitle, AutomationData.WAIT_TIME_20S);
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorMessageTxtTitle, AutomationData.WAIT_TIME_20S), "Unable to verify error message title on banner - sign in page");
        if (isIOS()) {
            Assert.assertFalse(isElementExistsOnScreenBy(useFaceIDButton, AutomationData.WAIT_TIME_20S), "Biometrics Button Exists");
        } else {
            Assert.assertFalse(isElementExistsOnScreenBy(useBiometricsIDButton, AutomationData.WAIT_TIME_20S), "Biometrics Button Exists");
        }
    }
    @Override
    public  void verifyNativePopUpBiometricsTurnOff() throws Exception{
        if(isIOS()) {
            Assert.assertTrue(isElementExistsOnScreenBy(nativePopUpBioTurnOffTitle, AutomationData.WAIT_TIME_5S), "Unable to verify Title on native pop up screen for Turn off Biometrics Flow");
            Assert.assertTrue(isElementExistsOnScreenBy(nativePopUpBioTurnOffSubTitle, AutomationData.WAIT_TIME_5S),"Unable to verify Sub-Title on native pop up screen for Turn off Biometrics Flow");
        } else{
            Assert.assertTrue(isElementExistsOnScreenBy(nativePopUpBioTurnOffTitle1, AutomationData.WAIT_TIME_5S), "Unable to verify Title on native pop up screen for Turn off Biometrics Flow");
            Assert.assertTrue(isElementExistsOnScreenBy(nativePopUpBioTurnOffSubTitle1, AutomationData.WAIT_TIME_5S),"Unable to verify Sub-Title on native pop up screen for Turn off Biometrics Flow");
        }
    }

    @Override
    public void clickOnKeepItOnButton() throws Exception {
        if(isIOS()) {
            clickElementBy(nativeKeepItOnButton, AutomationData.WAIT_TIME_20S);
        } else{
            clickElementBy(nativeKeepItOnButtonAndroid, AutomationData.WAIT_TIME_20S);
        }
    }

    @Override
    public void clickOnYesTurnOffButton() throws Exception {
        if(isIOS()) {
            clickElementBy(nativeKeepItOffButton, AutomationData.WAIT_TIME_20S);
        } else{
            clickElementBy(nativeKeepItOffButtonAndroid, AutomationData.WAIT_TIME_20S);
        }
    }

    @Override
    public void verifyBannerErrorSignInPageKillSwitch() throws Exception {
        if (isIOS()) {
            Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorFaceIDTurnedOff, AutomationData.WAIT_TIME_20S), "Kill Switch banner error text incorrect - sign in page");
            Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorPleaseCallText, AutomationData.WAIT_TIME_1S), "Kill Switch banner error sub text incorrect - sign in page");
            Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorPleaseCallNumber, AutomationData.WAIT_TIME_1S), "Kill Switch banner error phone details incorrect - sign in page");
        } else {
            Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorBiometricsIDTurnedOff, AutomationData.WAIT_TIME_20S), "Kill Switch banner error text incorrect - sign in page");
            Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorPleaseCallText, AutomationData.WAIT_TIME_1S), "Kill Switch banner error sub text incorrect - sign in page");
            Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorPleaseCallNumber, AutomationData.WAIT_TIME_1S), "Kill Switch banner error phone details incorrect - sign in page");
        }
    }

    @Override
    public void verifyFullPageErrorAcceptTermsAfterKillSwitch() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(pageErrorBiometricsDisabled, AutomationData.WAIT_TIME_30S);
        Assert.assertTrue(isElementExistsOnScreenBy(pageErrorBiometricsDisabled, AutomationData.WAIT_TIME_30S), "Full Page error text incorrect - Accept Terms Conditions");
        Assert.assertTrue(isElementExistsOnScreenBy(pageErrorPleaseCallNumber, AutomationData.WAIT_TIME_1S), "Full Page error phone details incorrect - Accept Terms Conditions");
    }
    @Override
    public void injectBiometrics(AutomationData.Biometrics.RESULT_AUTH resultAuth, AutomationData.Biometrics.ERROR_TYPE errorType) throws Exception {
        try {
            DeviceUtils.setSensorAuthentication("name", APP_NAME, resultAuth.getString(), errorType.getString());
        } catch (Exception e) {
            Logger.logWarning(String.format("Unable to inject desired face id biometrics - resultAuth: %s & errorType: %s", resultAuth.getString(), errorType.getString()));
            e.printStackTrace();
        }
    }
    @Override
    public void clickMaybeLater() throws Exception {
        if(AutomationData.isFirstTimeBiometrics.get()){
            Logger.logComment("First time biometrics setup flow initiated");
            clickElementBy(maybeLaterNotificationText,AutomationData.WAIT_TIME_10S);
        } else {
            Logger.logComment("Either its not a first time login or the first time setup for biometrics has failed, please review");
        }
    }
    @Override
    public void clickYesPleaseButton() throws Exception {
        if(AutomationData.isFirstTimeBiometrics.get()){
            Logger.logComment("First time biometrics setup flow initiated");
            clickElementBy(yesPleaseText, AutomationData.WAIT_TIME_60S);
        } else {
            Logger.logComment("Either its not a first time login or the first time setup for biometrics has failed, please review");
        }
    }
    @Override
    public void verifyStaticTextBiometricsSetupFlow() throws Exception  {
        if(isIOS()) {
            if(AutomationData.isFirstTimeBiometrics.get()){
                Logger.logComment("First time biometrics setup flow initiated");
                waitForAnElementPresenceToBeLocatedBy(biometricsSetupFlowScreen,AutomationData.WAIT_TIME_60S);
                Assert.assertTrue(isElementExistsOnScreenBy(biometricsSetupSubTitleText, AutomationData.WAIT_TIME_10S), "Unable to find title for biometrics setup flow");
                Assert.assertTrue(isElementExistsOnScreenBy(biometricsSetupSubTitleText1, AutomationData.WAIT_TIME_10S), "Unable to find sub title for biometrics setup flow");
                Assert.assertTrue(isElementExistsOnScreenBy(yesPleaseText, AutomationData.WAIT_TIME_10S),"Unable to find yes please button on first time biometrics setup flow");
                Assert.assertTrue(isElementExistsOnScreenBy(maybeLaterNotificationText, AutomationData.WAIT_TIME_10S),"Unable to find maybe later button on first time biometrics setup flow");
            } else {
                Logger.logComment("Not a first time login for this card");
                accountSummary.waitForAccountsSummaryScreenToLoad();
                Assert.assertFalse(isElementExistsOnScreenBy(biometricsSetupSubTitleText, AutomationData.WAIT_TIME_10S), "Unable to find title for biometrics setup flow");
                Assert.assertFalse(isElementExistsOnScreenBy(biometricsSetupSubTitleText1, AutomationData.WAIT_TIME_10S), "Unable to find title for biometrics setup flow");
                Assert.assertFalse(isElementExistsOnScreenBy(yesPleaseText, AutomationData.WAIT_TIME_10S), "Unable to find yes please button on first time biometrics setup flow");
                Assert.assertFalse(isElementExistsOnScreenBy(maybeLaterNotificationText, AutomationData.WAIT_TIME_10S),"Unable to find maybe later button on first time biometrics setup flow");

        }
        } else {
            if(AutomationData.isFirstTimeBiometrics.get()){
                Logger.logComment("First time biometrics setup flow initiated");
                waitForAnElementPresenceToBeLocatedBy(biometricsSetupFlowScreen, AutomationData.WAIT_TIME_60S);
                Assert.assertTrue(isElementExistsOnScreenBy(biometricsSetupSubTitleText2, AutomationData.WAIT_TIME_10S), "Unable to find title for biometrics setup flow");
                Assert.assertTrue(isElementExistsOnScreenBy(biometricsSetupSubTitleText3, AutomationData.WAIT_TIME_10S), "Unable to find title for biometrics setup flow");
                Assert.assertTrue(isElementExistsOnScreenBy(yesPleaseText, AutomationData.WAIT_TIME_10S), "Unable to find yes please button on first time biometrics setup flow");
                Assert.assertTrue(isElementExistsOnScreenBy(maybeLaterNotificationText, AutomationData.WAIT_TIME_10S),"Unable to find maybe later button on first time biometrics setup flow");
            } else {
                Logger.logComment("Not a first time login for this card");
                accountSummary.waitForAccountsSummaryScreenToLoad();
                Assert.assertFalse(isElementExistsOnScreenBy(biometricsSetupSubTitleText2, AutomationData.WAIT_TIME_10S), "Unable to find title for biometrics setup flow");
                Assert.assertFalse(isElementExistsOnScreenBy(biometricsSetupSubTitleText3, AutomationData.WAIT_TIME_10S), "Unable to find title for biometrics setup flow");
                Assert.assertFalse(isElementExistsOnScreenBy(yesPleaseText, AutomationData.WAIT_TIME_10S),"Unable to find yes please button on first time biometrics setup flow");
                Assert.assertFalse(isElementExistsOnScreenBy(maybeLaterNotificationText, AutomationData.WAIT_TIME_10S), "Unable to find maybe later button on first time biometrics setup flow");
            }
        }
    }

    @Override
    public void verifyBannerErrorSignInDisabledFaceID() throws Exception {
        if(isIOS()) {
            waitForAnElementPresenceToBeLocatedBy(bannerErrorMessageDisableFaceIdTitle, AutomationData.WAIT_TIME_20S);
            Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorMessageDisableFaceIdTitle, AutomationData.WAIT_TIME_20S), "Unable to verify error message on banner - sign in page");
            Assert.assertFalse(isElementExistsOnScreenBy(useFaceIDButton, AutomationData.WAIT_TIME_20S), "Biometrics Button Exists");
        }else{
            Logger.logComment(String.format("Not applicable for this platform", getPlatform()));
        }
    }
    @Override
    public void verifyBiometricsSettingsDontAllowScreen() throws Exception{
        if(isIOS()) {
            Assert.assertTrue(isElementExistsOnScreenBy(biometricsSettingsTitle, AutomationData.WAIT_TIME_10S),"Unable to verify Title on Biometrics Settings Screen");
            Assert.assertTrue(isElementExistsOnScreenBy(biometricsSettingsSubTitle, AutomationData.WAIT_TIME_10S),"Unable to verify Sub-Title on Biometrics Settings Screen");
        } else {
            Logger.logComment("Not applicable for Android platform");
        }
    }

    @Override
    public void clickElectronicBankAgreement() throws Exception {
        if (isIOS()) {
            clickElementBy(biometricsTermsConditionsSubTitle4, AutomationData.WAIT_TIME_20S);
        } else {
            clickElementBy(electronicBankingAgreementTitleAndroid, AutomationData.WAIT_TIME_20S);
        }
    }

    @Override
    public void verifyStaticTextElectronicBankingAgreement() throws Exception {
        if(isIOS()) {
            waitForAnElementPresenceToBeLocatedBy(electronicBankingAgreementTitleIOS, AutomationData.WAIT_TIME_20S);
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementTitleIOS, AutomationData.WAIT_TIME_10S), "unable to find the Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleOneTextIOS, AutomationData.WAIT_TIME_10S), "unable to find the Sub-title One Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleOneText2IOS, AutomationData.WAIT_TIME_10S), "unable to find the Sub-title two Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleOneText3IOS, AutomationData.WAIT_TIME_10S), "unable to find the Sub-title three Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleOneText4IOS, AutomationData.WAIT_TIME_10S), "unable to find the Sub-title four Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleOneText5IOS, AutomationData.WAIT_TIME_10S), "unable to find the Sub-title five Electronic Bank Agreement Title");

            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleTwoIOS, AutomationData.WAIT_TIME_10S), "unable to find the Sub-title-two Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleTwoText1IOS, AutomationData.WAIT_TIME_10S), "unable to find the Sub-title-two one Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleTwoText2IOS, AutomationData.WAIT_TIME_10S), "unable to find the Sub-title-two two Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleTwoText3IOS, AutomationData.WAIT_TIME_10S), "unable to find the Sub-title-two three Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleTwoText4IOS, AutomationData.WAIT_TIME_10S), "unable to find the Sub-title-two four Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleTwoText5IOS, AutomationData.WAIT_TIME_10S), "unable to find the Sub-title-two five Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleTwoText6IOS, AutomationData.WAIT_TIME_10S), "unable to find the Sub-title-two six Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleTwoText7IOS, AutomationData.WAIT_TIME_10S), "unable to find the Sub-title-two seven Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleTwoText8IOS, AutomationData.WAIT_TIME_10S), "unable to find the Sub-title-two eight Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleTwoText8aIOS, AutomationData.WAIT_TIME_10S), "unable to find the Sub-title-two eight Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleTwoText8bIOS, AutomationData.WAIT_TIME_10S), "unable to find the Sub-title-two eight Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleTwoText9IOS, AutomationData.WAIT_TIME_10S), "unable to find the Sub-title-two nine Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleTwoText10IOS, AutomationData.WAIT_TIME_10S), "unable to find the Sub-title-two ten Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleTwoText11IOS, AutomationData.WAIT_TIME_10S), "unable to find the Sub-title-two eleven Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleTwoText12IOS, AutomationData.WAIT_TIME_10S), "unable to find the Sub-title-two twelve Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleTwoText13IOS, AutomationData.WAIT_TIME_10S), "unable to find the Sub-title-two thirteen Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleTwoText14IOS, AutomationData.WAIT_TIME_10S), "unable to find the Sub-title-two fourteen Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleTwoText15IOS, AutomationData.WAIT_TIME_10S), "unable to find the Sub-title-two fifteen Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleTwoText16IOS, AutomationData.WAIT_TIME_10S), "unable to find the Sub-title-two sixteen Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleTwoText17IOS, AutomationData.WAIT_TIME_10S), "unable to find the Sub-title-two seventeen Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleTwoText18IOS, AutomationData.WAIT_TIME_10S), "unable to find the Sub-title-two eighteen Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleTwoText19IOS, AutomationData.WAIT_TIME_10S), "unable to find the Sub-title-two nineteen Electronic Bank Agreement Title");

        } else {
            waitForAnElementPresenceToBeLocatedBy(electronicBankingAgreementTitleAndroid1, AutomationData.WAIT_TIME_20S);
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementTitleAndroid1, AutomationData.WAIT_TIME_20S), "unable to find the Electronic Bank Agreement Title");
            switchToWebViewContext();
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleAndroid, AutomationData.WAIT_TIME_20S), "unable to find the Sub-title One Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleOneTextAndroid, AutomationData.WAIT_TIME_20S), "unable to find the Sub-title two Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleOneText2Android, AutomationData.WAIT_TIME_20S), "unable to find the Sub-title three Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleOneText4Android, AutomationData.WAIT_TIME_20S), "unable to find the Sub-title four Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleOneText5Android, AutomationData.WAIT_TIME_20S), "unable to find the Sub-title five Electronic Bank Agreement Title");

            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleTwoAndroid, AutomationData.WAIT_TIME_20S), "unable to find the Sub-title-two Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleTwoText1Android, AutomationData.WAIT_TIME_20S), "unable to find the Sub-title-two one Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleTwoText2Android, AutomationData.WAIT_TIME_20S), "unable to find the Sub-title-two two Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleTwoText8Android, AutomationData.WAIT_TIME_20S), "unable to find the Sub-title-two eight Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleTwoText12Android, AutomationData.WAIT_TIME_20S), "unable to find the Sub-title-two twelve Electronic Bank Agreement Title");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementSubTitleTwoText14Android, AutomationData.WAIT_TIME_20S), "unable to find the Sub-title-two fourteen Electronic Bank Agreement Title");
            switchToNativeContext();
        }
    }

    @Override
    public void clickCloseElectronicAgreement() throws Exception {
        if(isIOS()) {
            clickElementBy(electronicBankingAgreementCloseXpathIOS, AutomationData.WAIT_TIME_20S);
        } else {
            clickElementBy(electronicBankingAgreementCloseXpathAndroid, AutomationData.WAIT_TIME_20S);
        }
    }

    @Override
    public void verifyNativePopUpLeaveStayElectronicAgreement() throws Exception {
        if (isIOS()) {
            waitForAnElementPresenceToBeLocatedBy(electronicBankingAgreementLeaveTextIOS, AutomationData.WAIT_TIME_30S);
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementLeaveTextIOS, AutomationData.WAIT_TIME_20S),"unable to verify the leaving soon title on native pop up");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementLeaveText1IOS, AutomationData.WAIT_TIME_20S),"unable to verify the leaving soon title1 on native pop up");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementNoStayButtonIOS, AutomationData.WAIT_TIME_20S),"unable to verify the no stay button on native pop up");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementYesLeaveButtonIOS, AutomationData.WAIT_TIME_20S),"unable to verify the yes please button on native pop up");
        } else {
            waitForAnElementPresenceToBeLocatedBy(electronicBankingAgreementLeaveTextAndroid, AutomationData.WAIT_TIME_30S);
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementLeaveTextAndroid, AutomationData.WAIT_TIME_20S),"unable to verify the leaving soon title on native pop up");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementLeaveText1Android, AutomationData.WAIT_TIME_20S),"unable to verify the leaving soon title1 on native pop up");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementNoStayButtonAndroid, AutomationData.WAIT_TIME_20S),"unable to verify the no stay button on native pop up");
            Assert.assertTrue(isElementExistsOnScreenBy(electronicBankingAgreementYesLeaveButtonAndroid, AutomationData.WAIT_TIME_20S),"unable to verify the yes please button on native pop up");
        }
    }

    @Override
    public void clickNoStayButtonEBS() throws Exception {
        if (isIOS()) {
            clickElementBy(electronicBankingAgreementNoStayButtonIOS,AutomationData.WAIT_TIME_30S);
        } else {
            clickElementBy(electronicBankingAgreementNoStayButtonAndroid, AutomationData.WAIT_TIME_30S);
        }
    }

    @Override
    public void clickYesLeaveButtonEBS() throws Exception {
        if (isIOS()) {
            clickElementBy(electronicBankingAgreementYesLeaveButtonIOS,AutomationData.WAIT_TIME_30S);
        } else {
        clickElementBy(electronicBankingAgreementYesLeaveButtonAndroid, AutomationData.WAIT_TIME_30S);
        }
    }


}
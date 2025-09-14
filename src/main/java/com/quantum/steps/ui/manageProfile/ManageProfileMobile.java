package com.quantum.steps.ui.manageProfile;

import com.quantum.locale.LocaleMobile;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import org.openqa.selenium.By;
import org.testng.Assert;

public class ManageProfileMobile extends ManageProfileBase {
    private static By verifiedMeCard = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.ManageProfile.verifiedMeCardtext));
    public static By profileAndSettings = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.ManageProfile.profileAndSettingOption));
    private static By continueButton = By.xpath(String.format("//div[@class='show-small-screen-button-layout']//fdc-button//span[text()='%s']", LocaleWeb.ManageProfile.continueButton));
    private static By cancelButton = By.xpath(String.format("//div[@class='show-small-screen-button-layout']//fdc-button//span[text()='%s']", LocaleWeb.ManageProfile.cancelButton));
    private static By leaveButton = By.xpath(String.format("//fdc-button//span[contains(text(),'%s')]", LocaleWeb.ManageProfile.leaveButton));
    private static By stayButton = By.xpath(String.format("//fdc-button//span[text()='%s']", LocaleWeb.ManageProfile.stayButton));
    private static By verifiedMeCardTitle = By.xpath(String.format("//*[contains(@class,'takeover-header')]//span[text()='%s']", LocaleWeb.ManageProfile.vMeTitle));
    private static By verifiedMeCardSubTitle = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.ManageProfile.vMeSubTitle));
    private static By verifiedMeParaOneText = By.xpath(String.format("//*[contains(@class,'fdc-body1 mt-16p ng-star-inserted')]"));
    private static By verifiedMeParaTwoText = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.ManageProfile.vMeParaTwoText));
    private static By verifiedMeParaThreeText = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.ManageProfile.vMeParaThreeText));
    private static By privacyAndSecuritySettingsBtn = By.xpath(String.format("//p[contains(text(),'%s')]/ancestor::a", LocaleWeb.ManageProfile.privacySection));
    private static By bannerText = By.xpath(String.format("//h2[text()='%s']", LocaleWeb.ManageProfile.bannerText));
    private static By subBannerText = By.xpath(String.format("//p[text()=\"%s\"]", LocaleWeb.ManageProfile.subBannerText));
    private static By verifyPrivacySettingScreen = By.xpath(String.format("//h1[text()='%s']", LocaleWeb.ManageProfile.privacySettingScreen));
    private static By profileAndSettingsBtn = By.xpath(String.format("//p[contains(text(),'%s')]",LocaleWeb.ManageProfile.privacySection ));
    private static By myProfileTitleLoc = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.ManageProfile.myProfileBreadCrumbText));
    private static By profileSubTitleLoc = By.xpath(String.format("//app-link-card//p[contains(text(),'%s')]", LocaleWeb.ManageProfile.profileCardSubTitleText));
    private static By profileInfoTxtLoc = By.xpath(String.format("//app-link-card//p[contains(text(),\"%s\")]", LocaleMobile.ManageProfile.profileCardInfoText));

    @Override
    public void clickOnProfileLink() throws Exception {
        globalsNavigation.clickOnProfileIcon();
    }

    @Override
    public void clickVerifiedMeCard() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(verifiedMeCard, AutomationData.WAIT_TIME_10S);
        findElementBy(verifiedMeCard).click();
    }
    @Override
    public void verifyVMeCard() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(verifiedMeCard, AutomationData.WAIT_TIME_10S);
        Assert.assertTrue(isElementExistsOnScreenBy(verifiedMeCard),"unable to verify VMe Card");
    }

    @Override
    public void clickProfileandSettings() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(profileAndSettings, AutomationData.WAIT_TIME_20S);
        findElementBy(profileAndSettings).click();
    }

    @Override
    public void clickPrivacyAndSecurityButton() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(privacyAndSecuritySettingsBtn, AutomationData.WAIT_TIME_20S);
        findElementBy(privacyAndSecuritySettingsBtn).click();
        waitForAnElementPresenceToBeLocatedBy(profileAndSettingsBtn, AutomationData.WAIT_TIME_20S);
        findElementBy(profileAndSettingsBtn).click();
    }

    @Override
    public void verifyContinueButton() throws Exception{
        Assert.assertTrue(isElementExistsOnScreenBy(continueButton, AutomationData.WAIT_TIME_20S));
    }
    public void clickCancelButton() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(cancelButton, AutomationData.WAIT_TIME_20S);
        findElementBy(cancelButton).click();
    }
    @Override
    public void clickLeaveButton() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(leaveButton, AutomationData.WAIT_TIME_20S);
        findElementBy(leaveButton).click();
    }
    @Override
    public void clickStayButton() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(stayButton, AutomationData.WAIT_TIME_20S);
        findElementBy(stayButton).click();
    }
    @Override
    public void verifyVmeStaticScreenContent() throws Exception {
        Assert.assertTrue(isElementExistsOnScreenBy(verifiedMeCardTitle, AutomationData.WAIT_TIME_5S),"unable to verify title");
        Assert.assertTrue(isElementExistsOnScreenBy(verifiedMeCardSubTitle, AutomationData.WAIT_TIME_5S),"unable to verify subtitle");
        Assert.assertTrue(isElementExistsOnScreenBy(verifiedMeParaOneText, AutomationData.WAIT_TIME_5S), "unable to verify paraone");
        Assert.assertTrue(isElementExistsOnScreenBy(verifiedMeParaTwoText, AutomationData.WAIT_TIME_5S), "unable to verify paratwo");
        Assert.assertTrue(isElementExistsOnScreenBy(verifiedMeParaThreeText, AutomationData.WAIT_TIME_5S),"unable to verify parathree");
    }
    @Override
    public  void verifyBannerSubBannerText() throws  Exception {
        Assert.assertTrue(isElementExistsOnScreenBy(bannerText, AutomationData.WAIT_TIME_5S));
        Assert.assertTrue(isElementExistsOnScreenBy(subBannerText, AutomationData.WAIT_TIME_5S));
    }

    @Override
    public  void verifyPrivacySettingScreen() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(verifyPrivacySettingScreen, AutomationData.WAIT_TIME_5S);
        Assert.assertTrue(isElementExistsOnScreenBy(verifyPrivacySettingScreen, AutomationData.WAIT_TIME_5S));
    }

    @Override
    public void verifyMyProfileTitle() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(myProfileTitleLoc, AutomationData.WAIT_TIME_20S);
        String titleTxt = getElementText(myProfileTitleLoc);
        Logger.logComment("My profile page title -> " + titleTxt);
        Assert.assertEquals(titleTxt, LocaleWeb.ManageProfile.myProfileBreadCrumbText,"Profile & Settings Title not matching");
        clickElement(myProfileTitleLoc);
    }

    @Override
    public void verifyProfileSubSection() throws Exception {
        String subTitleTxt = findDisplayedElementFromElementsByAndTime(profileSubTitleLoc, AutomationData.WAIT_TIME_60S).getText().trim();
        String infoTxt = findDisplayedElementFromElementsByAndTime(profileInfoTxtLoc, AutomationData.WAIT_TIME_1S).getText().trim();
        Logger.logComment("Profile subsection card Sub title -> " + subTitleTxt);
        Logger.logComment("Profile subsection card Info Text -> " + infoTxt);
        Assert.assertEquals(subTitleTxt, LocaleWeb.ManageProfile.profileCardSubTitleText,"Your Info Title not matching");
        Assert.assertEquals(infoTxt, LocaleMobile.ManageProfile.profileCardInfoText,"Your Info additional text not matching");
    }
}
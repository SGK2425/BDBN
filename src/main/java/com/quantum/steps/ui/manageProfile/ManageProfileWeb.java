package com.quantum.steps.ui.manageProfile;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.HeaderFooter;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.openqa.selenium.By;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;

import static com.quantum.steps.AutomationData.getDataFromExcel;

public class ManageProfileWeb extends ManageProfileBase {

    private Takeover takeover = new Takeover(By.xpath("//*[@class='takeover']"), 3);

    //Change Password locators
    private List<String> passwords = new ArrayList<>();
    private static By appHeaderProfile = By.id("hps-profile-md");
    private static By changePasswordBtn = By.xpath(String.format("//span[contains(text(),'%s')]/ancestor::button", LocaleWeb.ManageProfile.changePassword));
    private static By reviewSecuritySettingsBtn = By.xpath(String.format("//span[contains(text(),\"%s\")]/ancestor::button", LocaleWeb.ManageProfile.reviewSecuritySettings));

    public static By maskedPassword = By.xpath("//*[@class='icon medium show']");
    public static String unMaskedPassword = "//*[@class='icon medium hide']";
    private static By privacyAndSecuritySettingsBtn = By.xpath(String.format("//p[contains(text(),'%s')]/ancestor::a", LocaleWeb.ManageProfile.privacySection));
    private static By challengeQuestionsSection = By.xpath(String.format("//p[contains(text(),'%s')]/ancestor::a", LocaleWeb.ManageProfile.challengeQuestionsSection));
    private static By securitySettingsPageTitle = By.xpath(String.format("//h1[text()=\"%s\"]", LocaleWeb.ChangeSecuritySettings.securitySettingsTxt));
    private static By ProfileAndSettings = By.xpath(String.format("//a[text()='%s']", LocaleWeb.ManageProfile.profileAndSettingOption));

    //Profile and preferences
    private static By myProfilePage = By.id("mainContent");
    private static By myProfileTitleLoc = By.xpath(String.format(".//h1[@class='mt-40p mb-8p mt-sm-24p fdc-heading1 bold']"));
    private static By profileSubTitleLoc = By.xpath(String.format("//app-link-card//p[contains(text(),'%s')]", LocaleWeb.ManageProfile.profileCardSubTitleText));
    private static By profileInfoTxtLoc = By.xpath(String.format("//app-link-card//p[contains(text(),'%s')]", LocaleWeb.ManageProfile.profileCardInfoText1));

    private static By alertsPreferenceCardTitleXpath = By.xpath(String.format("//app-link-card//p[contains(text(),'%s')]", LocaleWeb.ManageProfile.alertsPreferencesTitle));
    private static By alertsPreferenceCardTxtXpath = By.xpath(String.format("//app-link-card//p[contains(text(),'%s')]", LocaleWeb.ManageProfile.alertsPreferencesTxt));

    private static By navigateTOMyProfileLandingLoc = By.xpath("//app-your-information-page//fdc-breadcrumb//span[2]");
    private static By navigateToMyProfileLandingFromAlertsXpath = By.xpath(String.format("//app-alert-preference//fdc-breadcrumb//span[contains(text(),'%s')]", LocaleWeb.ManageProfile.profileAndSettingBreadCrumbTxt));
    private static By noEmailBannerLoc = By.xpath(String.format("//fdc-notification-banner//*[contains(text(),'%s')]", LocaleWeb.ManageProfile.noEmailNotificationBannerText));
    private static By preferredBadgeLocBy = By.xpath("//app-profile-your-information//fdc-card//fdc-badge");
    private static By contactInfoSectionLabelsAndValues = By.xpath("//app-profile-your-information//fdc-card//*[starts-with(@class,'fdc-body2 medium')]");
    private static By availabilityLabelLocBy = By.xpath("//app-profile-your-information//fdc-card//*[starts-with(@class,'disclaimer-1')]");
    private static By availabilityValueLocBy = By.xpath("//app-profile-your-information//fdc-card//*[starts-with(@class,'availability-pref body')]");
    private static By primaryInvalidAddress = By.xpath("//app-your-information-page//fdc-notification-banner");
    private static By bannerTextLocBy = By.xpath("//app-your-information-page");

    //Profile employment
    private static By userAvatarLocBy = By.xpath("//app-profile-your-information//*[@data-qa-id='user-avatar']");
    private static By userNameLocBy = By.xpath("//app-profile-your-information//*[@data-qa-id='user-name']");
    private static By userEmploymentLocBy = By.xpath("//app-profile-your-information//*[@data-qa-id='user-employment']");

    //My Profile - Primary International Address
    private static By primaryAddressLocBy = By.xpath(String.format("//span[text()='%s']/ancestor::div[2]", LocaleWeb.PrimaryAddress.step2ContactInfoCanadaPostTXT));

    private static By foreignAddressNotificationBanner = By.xpath(String.format("(//app-your-information-page//fdc-notification-banner//*[@class='fdc-subtitle2 bold'])[1]/following-sibling::p[1]"));
    private static By foreignAddressNotificationBannerInfo = By.xpath(String.format("(//app-your-information-page//fdc-notification-banner//*[@class='fdc-subtitle2 bold'])[1]/following-sibling::p[2]"));

    private static By primaryAddressEditLocBy = By.xpath("//*[@id='edit-profile']");

    //My Profile - Physical Address
    private static By physicalAddressLocBy = By.xpath(String.format("//app-profile-physical-address"));
    public static By popoverPhysicalAddressToolTipLoc = By.xpath("//app-profile-physical-address//fdc-popover");
    public static By popoverPhysicalAddressBodyContentToolTipLoc = By.id("NotPhysicalAddressToolTip-popover-content");
    public static By popoverPhysicalAddressCloseBtnId = By.id("NotPhysicalAddressToolTip-popover-close-btn");
    //My Profile -Email
    private static By emailLocBy = By.xpath(String.format("//span[text()='%s']/ancestor::div[2]", LocaleWeb.ManageProfile.contactInfoEmailLabel));
    private static By businessPhoneLocBy = By.xpath(String.format("//span[text()='%s']/ancestor::div[2]", LocaleWeb.ManageProfile.contactInfoBusinessPhoneLabel));
    private static By homePhoneLocBy = By.xpath(String.format("//span[text()='%s']/ancestor::div[2]", LocaleWeb.ManageProfile.contactInfoHomePhoneLabel));
    private static By mobilePhoneLocBy = By.xpath(String.format("//span[text()='%s']/ancestor::div[2]", LocaleWeb.ManageProfile.contactInfoMobileLabel));

    // Edit your  information
    private static By editYourInformationButtonLoc = By.xpath(String.format("//app-profile-your-information//fdc-button[@id='edit-profile']//button"));
    private static By editPhysicalAddressButtonLoc = By.xpath(String.format("//app-profile-physical-address//button"));
    private By viewStatementsBtn = By.xpath(String.format("//span[contains(text(),'%s')]/ancestor::button", LocaleWeb.ManageProfile.viewStatements));

    // account Documents
    private static By accountDocumentsTitle = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.ManageProfile.accountDocumentsTitleTXT));
    private static By accountDocumentsBody = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.ManageProfile.accountDocumentsBodyTXT));

    //VMe Card
    private static By verifiedMeCard = By.xpath(String.format("//p[text()='%s']", LocaleWeb.ManageProfile.verifiedMeCardtext));
    private static By verifyPrivacySettingScreen = By.xpath(String.format("//h1[text()='%s']]", LocaleWeb.ManageProfile.privacySettingScreen));

    @Override
    public void verifyPrivacySettingScreen() throws Exception {
        Assert.assertTrue(isElementExistsOnScreenBy(verifyPrivacySettingScreen, AutomationData.WAIT_TIME_5S), "unable to verify privacy and settings screen");
    }
    @Override
    public void clickPrivacyAndSecurityButton() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(privacyAndSecuritySettingsBtn, AutomationData.WAIT_TIME_20S);
        findElementBy(privacyAndSecuritySettingsBtn).click();
    }
    @Override
    public void clickOnProfileLink() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(appHeaderProfile, AutomationData.WAIT_TIME_30S);
        passwords.add(getDataFromExcel("login", "password"));
        passwords.add("Password2!");
        passwords.add("Password3!");

        HeaderFooter headerContainer = new HeaderFooter(GlobalsWeb.appHeader);
        headerContainer.clickOnElementFromHeaderFooter(appHeaderProfile, AutomationData.WAIT_TIME_20S);
        headerContainer.verifyLinksNavigationFromHeaderFooterSameWindowNoGoBack(LocaleWeb.Header.headerProfileURLText);
    }

    @Override
    public void clickVerifiedMeCard() throws Exception {
        throw new Exception("Not yet implemented for Web !!!");
    }

    @Override
    public void verifyContinueButton() throws Exception {
        throw new Exception("Not yet implemented for Web !!!");
    }

    @Override
    public void clickCancelButton() throws Exception {
        throw new Exception("Not yet implemented for Web !!!");
    }

    @Override
    public void clickLeaveButton() throws Exception {
        throw new Exception("Not yet implemented for Web !!!");
    }

    @Override
    public void clickStayButton() throws Exception {
        throw new Exception("Not yet implemented for Web !!!");
    }

    @Override
    public void verifyVmeStaticScreenContent() throws Exception {
        throw new Exception("Not yet implemented for Web !!!");
    }

    @Override
    public void verifyBannerSubBannerText() throws Exception {
        throw new Exception("Not yet implemented for Web !!!");
    }

    @Override
    public void clickProfileandSettings() throws Exception {
        Logger.logAction("Not yet implemented for Web");
        return;
    }

    @Override
    public void verifyVMeCard() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void verifyMyProfileTitle() throws Exception {
        String titleTxt = getElementChainedByAndTime(myProfilePage, myProfileTitleLoc, AutomationData.WAIT_TIME_60S).getText().trim();
        Logger.logComment("My profile page title -> " + titleTxt);
        Assert.assertEquals(titleTxt, LocaleWeb.ManageProfile.myProfileBreadCrumbText,"Profile & Settings Title not matching");
    }

    @Override
    public void verifyProfileSubSection() throws Exception {
        String subTitleTxt = findDisplayedElementFromElementsByAndTime(profileSubTitleLoc, AutomationData.WAIT_TIME_60S).getText().trim();
        String infoTxt = findDisplayedElementFromElementsByAndTime(profileInfoTxtLoc, AutomationData.WAIT_TIME_60S).getText().trim();
        Logger.logComment("Profile subsection card Sub title -> " + subTitleTxt);
        Logger.logComment("Profile subsection card Info Text -> " + infoTxt);
        Assert.assertEquals(subTitleTxt, LocaleWeb.ManageProfile.profileCardSubTitleText,"Your Info Title not matching");
        Assert.assertEquals(infoTxt, LocaleWeb.ManageProfile.profileCardInfoText1,"Your Info additional text not matching");
    }
}

package com.quantum.steps.ui.manageProfile;

import com.google.common.base.Joiner;
import com.quantum.interfaces.ManageProfileInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.profileReview.BOS_GetProfileInfo;
import com.quantum.steps.api.olbadmin.OLBAdminApi;
import com.quantum.steps.ui.globals.freddy.Modal;
import com.quantum.steps.ui.globals.freddy.Takeover;
import com.quantum.steps.ui.globals.freddy.Tooltip;
import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.*;

import static org.testng.Assert.*;

public abstract class ManageProfileBase extends PageObject_Base implements ManageProfileInterface {

    private Takeover takeover = new Takeover(By.xpath("//*[@class='takeover']"), 3);
    private int numberOfTimes;

    //Change Password locators
    private List<String> passwords = new ArrayList<>();
    private static By appHeaderProfile = By.id("hps-profile");
    private static By changePasswordBtn = By.xpath(String.format("//span[contains(text(),'%s')]/ancestor::button", LocaleWeb.ManageProfile.changePassword));
    private static By reviewSecuritySettingsBtn = By.xpath(String.format("//span[contains(text(),\"%s\")]/ancestor::button", LocaleWeb.ManageProfile.reviewSecuritySettings));

    public static By maskedPassword = By.xpath("//*[@class='icon medium show']");
    public static String unMaskedPassword = "//*[@class='icon medium hide']";
    private static By privacyAndSecuritySettingsBtn = By.xpath(String.format("//p[contains(text(),'%s')]/ancestor::a", LocaleWeb.ManageProfile.privacySection));
    private static By changePasswordSection = By.xpath(String.format("//p[contains(text(),'%s')]/parent::div", LocaleWeb.ManageProfile.changePasswordSection));
    private static By challengeQuestionsSection = By.xpath(String.format("//p[contains(text(),'%s')]/ancestor::a", LocaleWeb.ManageProfile.challengeQuestionsSection));
    private static By securitySettingsPageTitle = By.xpath(String.format("//h1[text()=\"%s\"]", LocaleWeb.ChangeSecuritySettings.securitySettingsTxt));

    //Profile and preferences
    private static By myProfilePage = By.id("mainContent");
    private static By myProfileTitleLoc = By.xpath(String.format(".//h1[@class='mt-40p mb-8p mt-sm-24p fdc-heading1 bold']"));
    private static By profileSubTitleLoc = By.xpath(String.format("//app-link-card//p[contains(text(),'%s')]", LocaleWeb.ManageProfile.profileCardSubTitleText));
    private static By profileInfoTxtLoc = By.xpath(String.format("//app-link-card//p[contains(text(),'%s')]", LocaleWeb.ManageProfile.profileCardInfoText));

    private static By alertsPreferenceCardTitleXpath = By.xpath(String.format("//app-link-card//p[contains(text(),'%s')]", LocaleWeb.ManageProfile.alertsPreferencesTitle));
    private static By alertsPreferenceCardTxtXpath = By.xpath(String.format("//app-link-card//p[contains(text(),'%s')]", LocaleWeb.ManageProfile.alertsPreferencesTxt));

    private static By navigateTOMyProfileLandingLoc = By.xpath("//app-your-information-page//fdc-breadcrumb//span[2]");
    private static By navigateToMyProfileLandingFromAlertsXpath = By.xpath(String.format("//app-alert-tabs//fdc-breadcrumb//span[contains(text(),'%s')]", LocaleWeb.ManageProfile.profileAndSettingBreadCrumbTxt));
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

    @Override
    public void goToChangePasswordScreen() throws Exception {
        WebElement changePassBtn = findElementByAndTime(changePasswordBtn, AutomationData.WAIT_TIME_20S);
        changePassBtn.click();
    }

    @Override
    public void clickReviewSecuritySettings() throws Exception {
        scrollToElement(reviewSecuritySettingsBtn);
        javaScriptClick(findElementBy(reviewSecuritySettingsBtn));
    }

    @Override
    public void verifySecuritySettingsPage() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(securitySettingsPageTitle, AutomationData.WAIT_TIME_20S);
        String pageTitle = findElementBy(securitySettingsPageTitle).getText();
        common.verifyPageTitle(LocaleWeb.ChangeSecuritySettings.securitySettingsPageTitle);
        Assert.assertEquals(pageTitle, LocaleWeb.ManageProfile.securitySettingsTxt);
    }

    @Override
    public void loginWithTempPassword() throws Exception {
        Logger.logStep("Login Customer with Card provided via Data Sheet and temporary password");
        String newPassword = "Password2!";
        OLBAdminApi.adminSignIn();
        OLBAdminApi.generateTemporaryPasswordForDebitCard();
        String tempPassword = OLBAdminApi.temporaryPassword.get();
        String cardNumber = testData.getLoginCardNumber();
        String cardType = testData.verifyCardNumberAndGetType(cardNumber);
        loginScreen.loginCardHolderType(cardType, tempPassword, newPassword);
    }

    @Override
    public void navigateToProfilePage() throws Exception {
       String subTitleTxt = findDisplayedElementFromElementsByAndTime(profileSubTitleLoc, AutomationData.WAIT_TIME_60S).getText().trim();
       Logger.logComment("Profile subsection card Sub title -> " + subTitleTxt);

        //Click on card tile to open profile page
        clickElement(profileSubTitleLoc);

        //Verify user successfully landed to profile page
        String navigationLinkTxt = findDisplayedElementFromElementsByAndTime(navigateTOMyProfileLandingLoc, AutomationData.WAIT_TIME_60S).getText().trim();
        Logger.logComment("My profile landing page navigation link Text -> " + navigationLinkTxt);
        Assert.assertEquals(navigationLinkTxt, LocaleWeb.ManageProfile.myProfileBreadCrumbText);
    }

    @Override
    public void navigateToAlertPreferences() throws Exception {
        waitForElementToPresentAndDisplayed(alertsPreferenceCardTitleXpath, AutomationData.WAIT_TIME_20S);
        waitForElementToPresentAndDisplayed(alertsPreferenceCardTxtXpath, AutomationData.WAIT_TIME_20S);
        //Click on card tile to open profile page
        clickElement(alertsPreferenceCardTitleXpath);
        //Verify user successfully landed to profile page
        waitForElementToPresentAndDisplayed(navigateToMyProfileLandingFromAlertsXpath, AutomationData.WAIT_TIME_20S);
        Logger.logComment("My profile landing page navigation link Text -> " + LocaleWeb.ManageProfile.myProfileBreadCrumbText);
    }

    @Override
    public void navigateToMyProfileLandingPage() throws Exception {
        String navigationLinkTxt = findDisplayedElementFromElementsByAndTime(navigateTOMyProfileLandingLoc, AutomationData.WAIT_TIME_60S).getText().trim();
        Logger.logComment("My profile lending page navigation link Text -> " + navigationLinkTxt);

        // verify navigation link text is correct
        Assert.assertEquals(navigationLinkTxt, LocaleWeb.ManageProfile.myProfileTitleText);

        // click on navigation link 'breadcrumb'
        clickElement(navigateTOMyProfileLandingLoc);

        // verify your navigated successfully to my profile landing page
        verifyMyProfileTitle();
    }

    @Override
    public void verifyNoEmailBannerError() throws Exception {
        String titleTxt = findDisplayedElementFromElementsByAndTime(noEmailBannerLoc, AutomationData.WAIT_TIME_60S).getText();
        Logger.logComment("No email banner error text verification -> " + titleTxt);
        Assert.assertEquals(titleTxt, LocaleWeb.ManageProfile.noEmailNotificationBannerText);
    }

    @Override
    public void verifyContactInfoSection() throws Exception {
        //We get all data from getProfileInfo and compare against with UI.
        //getPrimaryAddress:
        HashMap PrimaryAddress = (HashMap) BOS_GetProfileInfo.getPrimaryAddress();
        HashMap getInfo = new HashMap();
        //Adding below values for further use:
        getInfo.put(BOS_Base.Key.mobilePhone, false);
        getInfo.put(BOS_Base.Key.homePhone, false);
        getInfo.put(BOS_Base.Key.businessPhone, false);
        waitForElementToLoadBy(userNameLocBy, false, AutomationData.WAIT_TIME_60S);

        //Basically we have three kinds of Preferences: HomePhone,Mobile,Business,Email
        for (var element : BOS_GetProfileInfo.getServicePreferences()) {
            Logger.logStep("Logging servicePreferences" + element);
            JSONObject positionListObject = new JSONObject(element);
            getInfo.put(element.get("type") + "Morn", positionListObject.getJSONObject(BOS_Base.Key.availability).getBoolean(BOS_Base.Key.morning) ? LocaleWeb.ManageProfile.contactInfoAvailabilityMorning : null);
            getInfo.put(element.get("type") + "Eve", positionListObject.getJSONObject(BOS_Base.Key.availability).getBoolean(BOS_Base.Key.evening) ? LocaleWeb.ManageProfile.contactInfoAvailabilityEvening : null);
            getInfo.put(element.get("type") + "After", positionListObject.getJSONObject(BOS_Base.Key.availability).getBoolean(BOS_Base.Key.afternoon) ? LocaleWeb.ManageProfile.contactInfoAvailabilityAfternoon : null);
            String val = null;
            if (!element.get(BOS_Base.Key.type).equals(BOS_Base.Key.email)) {
                val = positionListObject.getJSONObject(BOS_Base.Key.number).getString(BOS_Base.Key.localNumber);
                getInfo.put(element.get("type") + "LocalNumber", val.substring(0, 3) + "-" + val.substring(3));
                getInfo.put(element.get("type") + "AreaCode", positionListObject.getJSONObject(BOS_Base.Key.number).getString(BOS_Base.Key.areaCode));
                getInfo.put(element.get("type") + "Preferred", positionListObject.getBoolean(BOS_Base.Key.preferred));
            }
            if (element.get(BOS_Base.Key.type).equals(BOS_Base.Key.mobilePhone)) {
                if (element.get("preferred").equals(true)) {
                    accountSummary.verifyTextByLocatorAndExpectedText(mobilePhoneLocBy, LocaleWeb.ManageProfile.contactInfoBadgeText);
                    accountSummary.verifyTextByLocatorAndExpectedText(mobilePhoneLocBy, String.format("%s:%s",
                            LocaleWeb.ManageProfile.contactInfoAvailabilityLabel, LocaleWeb.ManageProfile.servicePreferenceAvailability + Joiner.on(" | ").skipNulls().join(getInfo.get("mobilePhoneMorn"), getInfo.get("mobilePhoneAfter"), getInfo.get("mobilePhoneEve"))));
                }
                // Compare data against UI
                accountSummary.verifyTextByLocatorAndExpectedText(mobilePhoneLocBy, String.format("(%s)%s", getInfo.get("mobilePhoneAreaCode"), getInfo.get("mobilePhoneLocalNumber")));
                getInfo.put(BOS_Base.Key.mobilePhone, true);
            } else if (element.get(BOS_Base.Key.type).equals(BOS_Base.Key.homePhone)) {
                if (element.get("preferred").equals(true)) {
                    accountSummary.verifyTextByLocatorAndExpectedText(homePhoneLocBy, LocaleWeb.ManageProfile.contactInfoBadgeText);
                    accountSummary.verifyTextByLocatorAndExpectedText(homePhoneLocBy, String.format("%s:%s",
                            LocaleWeb.ManageProfile.contactInfoAvailabilityLabel, LocaleWeb.ManageProfile.servicePreferenceAvailability + Joiner.on(" | ").skipNulls().join(getInfo.get("homePhoneMorn"), getInfo.get("homePhoneAfter"), getInfo.get("homePhoneEve"))));
                }
                // Compare data against UI
                accountSummary.verifyTextByLocatorAndExpectedText(homePhoneLocBy, String.format("(%s)%s", getInfo.get("homePhoneAreaCode"), getInfo.get("homePhoneLocalNumber")));
                getInfo.put(BOS_Base.Key.homePhone, true);
            } else if (element.get(BOS_Base.Key.type).equals(BOS_Base.Key.businessPhone)) {
                if (element.get("preferred").equals(true)) {
                    accountSummary.verifyTextByLocatorAndExpectedText(businessPhoneLocBy, LocaleWeb.ManageProfile.contactInfoBadgeText);
                    accountSummary.verifyTextByLocatorAndExpectedText(businessPhoneLocBy, String.format("%s:%s",
                            LocaleWeb.ManageProfile.contactInfoAvailabilityLabel, LocaleWeb.ManageProfile.servicePreferenceAvailability + Joiner.on(" | ").skipNulls().join(getInfo.get("businessPhoneMorn"), getInfo.get("businessPhoneAfter"), getInfo.get("businessPhoneEve"))));
                }
                String extension = BOS_GetProfileInfo.getProfileInfoResponse().jsonPath().get(String.format("%s%s.%s.%s.%s.%s", BOS_Base.Node.getProfileInfo, "Rs", "BodyRs",
                        BOS_Base.Key.custProfileInfo, BOS_Base.Key.businessPhone, BOS_Base.Key.extension)).toString();
                if (extension != "") {
                    getInfo.put("businessPhoneLocalNumber", String.format("%s %s %s", getInfo.get("businessPhoneLocalNumber"), LocaleWeb.ManageProfile.contactInfoExt, extension));
                }
                // Compare data against UI
                accountSummary.verifyTextByLocatorAndExpectedText(businessPhoneLocBy, String.format("(%s)%s", getInfo.get("businessPhoneAreaCode"), getInfo.get("businessPhoneLocalNumber")));
                getInfo.put(BOS_Base.Key.businessPhone, true);
            } else if (element.get(BOS_Base.Key.type).equals(BOS_Base.Key.email)) {
                getInfo.put(element.get("type") + "Preferred", positionListObject.getBoolean(BOS_Base.Key.preferred));
            }
        }
        Logger.logStep("getInfo Details:" + Arrays.toString(getInfo.entrySet().toArray()));

        // If any mobile,home,business not able,we need to verify message
        if (getInfo.get(BOS_Base.Key.mobilePhone).equals("false")) {
            accountSummary.verifyTextByLocatorAndExpectedText(mobilePhoneLocBy, LocaleWeb.ManageProfile.contactInfoNoMobilePhone);
            accountSummary.verifyTextByLocatorAndExpectedText(mobilePhoneLocBy, LocaleWeb.ManageProfile.contactInfoMobileLabel);
        }
        if (getInfo.get(BOS_Base.Key.homePhone).equals("false")) {
            accountSummary.verifyTextByLocatorAndExpectedText(homePhoneLocBy, LocaleWeb.ManageProfile.contactInfoNoHomePhone);
            accountSummary.verifyTextByLocatorAndExpectedText(mobilePhoneLocBy, LocaleWeb.ManageProfile.contactInfoHomePhoneLabel);
        }
        if (getInfo.get(BOS_Base.Key.businessPhone).equals("false")) {
            accountSummary.verifyTextByLocatorAndExpectedText(businessPhoneLocBy, LocaleWeb.ManageProfile.contactInfoBusinessPhoneLabel);
            accountSummary.verifyTextByLocatorAndExpectedText(mobilePhoneLocBy, LocaleWeb.ManageProfile.contactInfoBusinessPhoneLabel);
        }

        boolean primaryAdd = (boolean) PrimaryAddress.get(BOS_Base.Key.physicalAddress);
        Logger.logStep("physicalAddress is " + primaryAdd);
        String primaryCombination = "";
        if (primaryAdd) {
            Logger.logStep("Address is Physical");
            if (PrimaryAddress.get(BOS_Base.Key.apartmentSuiteNumber) != "") {
                primaryCombination = String.format("%s %s%s %s %s", PrimaryAddress.get(BOS_Base.Key.apartmentSuiteType), PrimaryAddress.get(BOS_Base.Key.apartmentSuiteNumber), ",", PrimaryAddress.get(BOS_Base.Key.streetNumber), PrimaryAddress.get(BOS_Base.Key.streetName));
            } else {
                primaryCombination = String.format("%s %s", PrimaryAddress.get(BOS_Base.Key.streetNumber), PrimaryAddress.get(BOS_Base.Key.streetName));
            }
        } else {
            Logger.logStep("Address is PO BOX.");
            primaryCombination = String.format("%s %s", PrimaryAddress.get(BOS_Base.Key.deliveryModeType), PrimaryAddress.get(BOS_Base.Key.deliveryModeName));
        }

        //Verify LOGO Beside customer Name:
        waitForAnElementPresenceToBeLocatedBy(userAvatarLocBy, AutomationData.WAIT_TIME_10S);

        //Verify User First and LastName:
        Map nameInfo = BOS_GetProfileInfo.getNameInfo();
        String firstLastName = findElementBy(userNameLocBy).getAttribute("innerText");
        assertTrue(firstLastName.replaceAll(" ","").contains(String.format("%s %s", nameInfo.get("firstName"), nameInfo.get("lastName")).replaceAll(" ","")), "API first and last name not matching with UI");

        //Verify Email field:
        accountSummary.verifyTextByLocatorAndExpectedText(emailLocBy, LocaleWeb.ManageProfile.contactInfoEmailLabel);

        //Verify email:
        Map emailInfo = BOS_GetProfileInfo.getEmailInfo();
        String email = (String) emailInfo.get(BOS_Base.Key.emailAddress);
        if (!email.isEmpty() || !(email == null)) {
            accountSummary.verifyTextByLocatorAndExpectedText(emailLocBy, (String) emailInfo.get(BOS_Base.Key.emailAddress));
            //Verify Preference:
            if (getInfo.containsKey("emailPreferred") && getInfo.get("emailPreferred").equals("true")) {
                accountSummary.verifyTextByLocatorAndExpectedText(emailLocBy, LocaleWeb.ManageProfile.contactInfoBadgeText);
            }
        } else {
            // If email address is not present. Checking Warning message:
            accountSummary.verifyTextByLocatorAndExpectedText(emailLocBy, LocaleWeb.ManageProfile.contactInfoNoEmail);
        }

        //Primary address:
        //Verify the street Number and street Name
        accountSummary.verifyTextByLocatorAndExpectedText(primaryAddressLocBy, primaryCombination.trim());
        //Verify the city name:
        accountSummary.verifyTextByLocatorAndExpectedText(primaryAddressLocBy, (String) PrimaryAddress.get(BOS_Base.Key.city));
        //province
        accountSummary.verifyTextByLocatorAndExpectedText(primaryAddressLocBy, (String) PrimaryAddress.get(BOS_Base.Key.province));
        //Verify the postal:
        accountSummary.verifyTextByLocatorAndExpectedText(primaryAddressLocBy, ((String) PrimaryAddress.get(BOS_Base.Key.postal)).replaceAll("...(?!$)", "$0 "));
    }

    @Override
    public void verifyProfileEmploymentDetails() throws Exception {
        //Getting responseInfo data and comparing against UI:
        waitForElementToLoadBy(userNameLocBy, false, AutomationData.WAIT_TIME_60S);
        HashMap occupationDetails = new HashMap();
        occupationDetails = (HashMap) BOS_GetProfileInfo.getOccupationInfo();
        String apiOccupationCode = occupationDetails.get(BOS_Base.Key.occupation) != null ? (String) occupationDetails.get(BOS_Base.Key.occupation) : null;
        String apiEmploymentCode = occupationDetails.get(BOS_Base.Key.employmentStatus) != null ? (String) occupationDetails.get(BOS_Base.Key.employmentStatus) : null;
        String apiOccupationDescription = occupationDetails.get(BOS_Base.Key.description) != null ? (String) occupationDetails.get(BOS_Base.Key.description) : null;
        Map<String, String> employmentInfo = new HashMap<>();
        //GetInfoProfile Response is stored in "getProfileInfoResponse"
        List<Map<String, String>> occupationList = BOS_GetProfileInfo.getOccupationList();
        List<Map<String, String>> employmentList = BOS_GetProfileInfo.getEmploymentList();
        Logger.logStep(" apiOccupationCode:" + apiOccupationCode);
        Logger.logStep(" apiEmploymentCode:" + apiEmploymentCode);
        boolean exist = false;
        for (var elem : occupationList) {
            Logger.logStep("OccupationCode: " + elem.get(BOS_Base.Key.ocifCode));
            //First we need to check does this occupation has position or not.
            if (elem.get("positionMandatory").equals("true")) {
                // This occupation has position: we need to check the occupation code with position code:
                //From Position List, We are checking which Position has Occupation Details text field.
                JSONObject positionListObject = new JSONObject(elem);
                JSONArray positionArray = (JSONArray) positionListObject.get(BOS_Base.Key.position);
                //Loop through each position verify combinations
                Iterator eachPosition = positionArray.iterator();
                while (eachPosition.hasNext()) {
                    JSONObject positionInDetail = (JSONObject) eachPosition.next();
                    Logger.logStep("POSITION: " + positionInDetail.get(BOS_Base.Key.ocifCode));
                    //Getting Position Name from current position list.
                    if (((String) positionInDetail.get(BOS_Base.Key.ocifCode).toString().trim()).equals(apiOccupationCode.trim())) {
                        Logger.logStep(" apiEmploymentCode:   " + elem.get(LocaleWeb.ManageProfile.apiOccupationNaming));
                        employmentInfo.put("occupation", elem.get(LocaleWeb.ManageProfile.apiOccupationNaming));
                        employmentInfo.put("description", (String) positionInDetail.get(BOS_Base.Key.requireDescription));
                        employmentInfo.put("position", (String) positionInDetail.get(LocaleWeb.ManageProfile.apiOccupationNaming));
                        exist = true;
                        break;
                    }
                }
            } else if (elem.get("ocifCode").trim().equals(apiOccupationCode.trim())) {

                if (apiEmploymentCode.equals("03")) {
                    Logger.logStep(" apiEmploymentCode:   " + elem.get(LocaleWeb.ManageProfile.apiOccupationNaming));
                    employmentInfo.put("occupation", LocaleWeb.ManageProfile.unEmployedText);
                    employmentInfo.put("description", elem.get(BOS_Base.Key.requireDescription));
                    employmentInfo.put("position", elem.get(BOS_Base.Key.positionMandatory));
                    break;
                }
                Logger.logStep(" apiEmploymentCode:   " + elem.get(LocaleWeb.ManageProfile.apiOccupationNaming));
                employmentInfo.put("occupation", elem.get(LocaleWeb.ManageProfile.apiOccupationNaming));
                employmentInfo.put("description", elem.get(BOS_Base.Key.requireDescription));
                employmentInfo.put("position", elem.get(BOS_Base.Key.positionMandatory));
                break;
            }
            if (exist) {
                break;
            }
        }
        for (var employ : employmentList) {
            if (employ.get("value").equals(apiEmploymentCode)) {
                employmentInfo.put("employment", employ.get(LocaleWeb.ManageProfile.employmentApiLabel).
                        replaceAll("\\(.+?\\)", "").trim());
            }
        }
        String userNamePattern = "^(.+) (.+)$";
        Logger.logComment(String.format("Final Employment Status: " + Arrays.toString(employmentInfo.entrySet().toArray())));
        //Verify user avatar
        waitForAnElementPresenceToBeLocatedBy(userAvatarLocBy, AutomationData.WAIT_TIME_10S);
        if (employmentInfo.get("employment") != null) {
            accountSummary.verifyTextByLocatorAndExpectedText(userEmploymentLocBy, employmentInfo.get("employment"));
        }
        if (employmentInfo.get("occupation") != null) {
            accountSummary.verifyTextByLocatorAndExpectedText(userEmploymentLocBy, employmentInfo.get("occupation"));
        }
        if (apiOccupationDescription != null) {
            accountSummary.verifyTextByLocatorAndExpectedText(userEmploymentLocBy, employmentInfo.get("description"));
        }

        List<String> ls = new ArrayList<>();
        ls.add(replaceNBSP(findElementBy(userNameLocBy).getAttribute("innerText")));

        //Verify all the values for Employment Details section
        assertTrue(isPatternMatches(ls.get(0), userNamePattern), "Username value pattern doesn't match");
    }

    @Override
    public void verifyPrimaryInternationalAddress() throws Exception {
        Logger.logAction("Verify the Primary International Address");

        Map primaryAddress = BOS_GetProfileInfo.getPrimaryAddress();

        Boolean isForeignAddress = (Boolean) primaryAddress.get(BOS_Base.Key.foreign);

        if (isForeignAddress) {

            //Verify the Notification Warning Banner if profile has foreign address
            accountSummary.verifyTextByLocatorAndExpectedText(foreignAddressNotificationBanner, LocaleWeb.ManageProfile.foreignAddressNotificationBanner);

            //Verify the Notification Warning Banner if profile has foreign address
            accountSummary.verifyTextByLocatorAndExpectedText(foreignAddressNotificationBannerInfo, LocaleWeb.ManageProfile.foreignAddressNotificationBannerInfo);

            //TO DO Postal code verification only
            String postal = (String) primaryAddress.get(BOS_Base.Key.postal);

            //Getting the street number and name from API
            String streetNumberAndName = (String) primaryAddress.get(BOS_Base.Key.streetNumber) + " " + (String) primaryAddress.get(BOS_Base.Key.streetName);

            //Getting the city from API
            String city = (String) primaryAddress.get(BOS_Base.Key.city);

            //Getting the country from API
            String country = (String) primaryAddress.get(BOS_Base.Key.country);

            waitForElementToLoadBy(primaryAddressLocBy, AutomationData.WAIT_TIME_20S);
            scrollToElement(primaryAddressLocBy);


            //Verify the street Number and street Name
            accountSummary.verifyTextByLocatorAndExpectedText(primaryAddressLocBy, streetNumberAndName);
            //Verify the city name
            accountSummary.verifyTextByLocatorAndExpectedText(primaryAddressLocBy, city);
            //Verify the Country
            accountSummary.verifyTextByLocatorAndExpectedText(primaryAddressLocBy, country);
        } else {
            Assert.fail("Please add Foreign Address to user's profile");
        }
    }

    @Override
    public void verifyPhysicalAddress() throws Exception {
        Logger.logAction("Verify the Physical Address");

        Map physicalAddress = BOS_GetProfileInfo.getPhysicalAddress();

        //TO DO Postal code verification only
        String postal = (String) physicalAddress.get(BOS_Base.Key.postal);

        //Getting the street number and name from API
        String streetNumberAndName = (String) physicalAddress.get(BOS_Base.Key.streetNumber) + " " + (String) physicalAddress.get(BOS_Base.Key.streetName);

        //Getting the description from API
        String description = (String) physicalAddress.get(BOS_Base.Key.description);

        //Getting the city from API
        String city = (String) physicalAddress.get(BOS_Base.Key.city);

        //Getting the province from API
        String province = (String) physicalAddress.get(BOS_Base.Key.province);

        waitForElementToPresentAndDisplayed(physicalAddressLocBy,AutomationData.WAIT_TIME_60S);
        scrollToElement(physicalAddressLocBy);

        //Verify the street Number and street Name
        accountSummary.verifyTextByLocatorAndExpectedText(physicalAddressLocBy, streetNumberAndName);
        //Verify the description
        accountSummary.verifyTextByLocatorAndExpectedText(physicalAddressLocBy, description);
        //Verify the city
        accountSummary.verifyTextByLocatorAndExpectedText(physicalAddressLocBy, city);
        //Verify the province
        accountSummary.verifyTextByLocatorAndExpectedText(physicalAddressLocBy, province);
    }

    @Override
    public void verifyNonPhysicalAddressWarning() throws Exception {
        Logger.logAction("Verify warning banner and tooltip for Non-physical address on my profile page");

        scrollToElement(physicalAddressLocBy);

        // verify non-physical address tooltip
        Logger.logComment("verifying the tool tip for non-Physical Address Location");
        Tooltip myTooltip = new Tooltip(popoverPhysicalAddressToolTipLoc);
        myTooltip.clickOnToolTip(AutomationData.WAIT_TIME_20S);
        String bodyText = myTooltip.getTextElementByInTooTip(popoverPhysicalAddressBodyContentToolTipLoc, AutomationData.WAIT_TIME_20S);
        assertTrue(bodyText.equalsIgnoreCase(LocaleWeb.ManageProfile.nonPhysicalAddressToolTipText), "Check body on popover no link");
        assertTrue(myTooltip.isTooltipOpen(popoverPhysicalAddressBodyContentToolTipLoc, AutomationData.WAIT_TIME_20S), "Check if popover no link is open");
        myTooltip.clickOnTooltipCloseBtn(popoverPhysicalAddressCloseBtnId, AutomationData.WAIT_TIME_20S);
        assertFalse(myTooltip.isTooltipOpen(popoverPhysicalAddressBodyContentToolTipLoc, AutomationData.WAIT_TIME_20S), "Check if popover no link is closed");

        //Verify non-physical address banner text
        accountSummary.verifyTextByLocatorAndExpectedText(physicalAddressLocBy, LocaleWeb.ManageProfile.nonPhysicalAddressBannerText);
    }

    @Override
    public void verifyPrimaryPhysicalCanadianAddress() throws Exception {
        Logger.logAction("Verify the Primary Physical Canadian Address");

        Map primaryAddress = BOS_GetProfileInfo.getPrimaryAddress();

        Boolean isPhysicalAddress = (Boolean) primaryAddress.get(BOS_Base.Key.physicalAddress);

        if (isPhysicalAddress) {

            //Verify the Notification Warning Banner shouldn't be displayed.
            assertFalse(isElementExists(foreignAddressNotificationBanner), "foreign address banner shouldn't displayed");


            //TO DO Postal code verification only
            String postal = (String) primaryAddress.get(BOS_Base.Key.postal);
            //Adding space in between after first three characters
            postal = postal.replaceAll("...(?!$)", "$0 ");

            //Getting the street number and name from API
            String streetNumberAndName = (String) primaryAddress.get(BOS_Base.Key.streetNumber) + " " + (String) primaryAddress.get(BOS_Base.Key.streetName);

            //Getting the city from API
            String city = (String) primaryAddress.get(BOS_Base.Key.city);

            //Getting the city and province from API
            String cityAndProvince = (String) primaryAddress.get(BOS_Base.Key.city) + ", " + (String) primaryAddress.get(BOS_Base.Key.province);

            scrollToElement(primaryAddressLocBy);

            //Verify the street Number and street Name
            accountSummary.verifyTextByLocatorAndExpectedText(primaryAddressLocBy, streetNumberAndName);
            //Verify the city name and province
            accountSummary.verifyTextByLocatorAndExpectedText(primaryAddressLocBy, cityAndProvince);
            //Verify the PostalCode
            accountSummary.verifyTextByLocatorAndExpectedText(primaryAddressLocBy, postal);

            //Verify EDIT button is Enable and Clickable
            accountSummary.verifyTextByLocatorAndExpectedText(primaryAddressEditLocBy, LocaleWeb.ManageProfile.editButtonText);
            clickElementBy(primaryAddressEditLocBy, 30);
        } else {
            Assert.fail("Test data has changed please add Primary Physical Canadian Address to user's profile");
        }
    }

    @Override
    public void verifyPrimaryPoBoxCanadianAddress() throws Exception {
        Logger.logAction("Verify the Primary Po Box Canadian Address");

        Map primaryAddress = BOS_GetProfileInfo.getPrimaryAddress();

        Boolean isPhysicalAddress = (Boolean) primaryAddress.get(BOS_Base.Key.physicalAddress);

        if (!isPhysicalAddress) {

            //Verify the Notification Warning Banner shouldn't be displayed.
            assertFalse(isElementExists(foreignAddressNotificationBanner), "foreign address banner shouldn't displayed");

            //TO DO Postal code verification only
            String postal = (String) primaryAddress.get(BOS_Base.Key.postal);
            //Adding space in between after first three characters
            postal = postal.replaceAll("...(?!$)", "$0 ");

            //Getting the street number and name from API
            assertEquals((String) primaryAddress.get(BOS_Base.Key.streetNumber), "");
            assertEquals((String) primaryAddress.get(BOS_Base.Key.streetName), "");

            //Getting the deliveryModeType and deliveryModeName from API
            String deliveryModeTypeAndName = (String) primaryAddress.get(BOS_Base.Key.deliveryModeType) + " " + (String) primaryAddress.get(BOS_Base.Key.deliveryModeName);

            //Getting the city and province from API
            String cityAndProvince = (String) primaryAddress.get(BOS_Base.Key.city) + ", " + (String) primaryAddress.get(BOS_Base.Key.province);

            //Getting the country from API
            String country = (String) primaryAddress.get(BOS_Base.Key.country);

            scrollToElement(primaryAddressLocBy);

            //Verify the deliveryModeType and deliveryModeName
            accountSummary.verifyTextByLocatorAndExpectedText(primaryAddressLocBy, deliveryModeTypeAndName);
            //Verify the city and province
            accountSummary.verifyTextByLocatorAndExpectedText(primaryAddressLocBy, cityAndProvince);
            //Verify the PostalCode
            accountSummary.verifyTextByLocatorAndExpectedText(primaryAddressLocBy, postal);

            //Verify EDIT button is Enable and Clickable
            accountSummary.verifyTextByLocatorAndExpectedText(primaryAddressEditLocBy, LocaleWeb.ManageProfile.editButtonText);
            clickElementBy(primaryAddressEditLocBy, 30);
        } else {
            Assert.fail("Test data has changed please add Primary Po Box Canadian Address to user's profile");
        }
    }

    @Override
    public void verifyBannerErrorPrimaryInternationalAddressIsInvalid() throws Exception {
        findDisplayedElementsFromElementsByAndTime(primaryInvalidAddress, AutomationData.WAIT_TIME_60S);
        Modal bannerModal = new Modal(bannerTextLocBy);
        String bannerTxt = bannerModal.getContent();
        Logger.logComment("Invalid Primary International Address banner error text verification -> " + bannerTxt);
        verifyContentContainsExpectedTextWithSpacesRemoved(bannerTxt, LocaleWeb.ManageProfile.invalidPrimaryInternationalAddress);
    }

    @Override
    public void verifySuppressPhysicalAddress() throws Exception {
        Logger.logAction("Verify the Physical Address section is suppressed on my profile page");

        Map primaryAddress = BOS_GetProfileInfo.getPrimaryAddress();

        Boolean isPhysicalAddress = (Boolean) primaryAddress.get(BOS_Base.Key.physicalAddress);
        Boolean isForeignAddress = (Boolean) primaryAddress.get(BOS_Base.Key.foreign);

        if (!isPhysicalAddress && isForeignAddress) {
            //Verify the Notification Warning Banner shouldn't be displayed.
            assertFalse(isElementExists(physicalAddressLocBy), "Physical address should not display");
        } else {
            Assert.fail("Test data has changed please add Primary Address is Non Canadian and Not Physical Address");
        }
    }

    @Override
    public void goToEditYourInformationTakeOverPage() throws Exception {
        Logger.logAction("Click on Edit button on 'Your Information' page");
        scrollToElement(editYourInformationButtonLoc);
        findElementByAndTime(editYourInformationButtonLoc, AutomationData.WAIT_TIME_60S);
        clickElementBy(editYourInformationButtonLoc, AutomationData.WAIT_TIME_10S);

    }

    @Override
    public void goToEditPhysicalAddressTakeOverPage() throws Exception {
        Logger.logAction("Click on Edit button on 'Physical Address' page");
        findElementByAndTime(editPhysicalAddressButtonLoc, AutomationData.WAIT_TIME_60S);
        scrollToElement(editPhysicalAddressButtonLoc);

        clickElementBy(editPhysicalAddressButtonLoc, AutomationData.WAIT_TIME_10S);

    }

    @Override
    public void clickViewStatementsButton() throws Exception {
        scrollToElement(viewStatementsBtn);
        javaScriptClick(findElementBy(viewStatementsBtn));
    }

    @Override
    public void clickChangePasswordSection() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(changePasswordSection, AutomationData.WAIT_TIME_20S);
        findElementBy(changePasswordSection).click();
    }

    @Override
    public void clickChallengeQuestionsSection() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(challengeQuestionsSection, AutomationData.WAIT_TIME_20S);
        findElementBy(challengeQuestionsSection).click();
    }

    @Override
    public void navigateToAccountDocuments() throws Exception {
        WebElement accountDocumentsTitleElement = getElementChainedByAndTime(myProfilePage, accountDocumentsTitle, AutomationData.WAIT_TIME_10S);
        WebElement accountDocumentsBodyElement = getElementChainedByAndTime(myProfilePage, accountDocumentsBody, AutomationData.WAIT_TIME_10S);
        verifyInnerText(accountDocumentsTitleElement, LocaleWeb.ManageProfile.accountDocumentsTitleTXT);
        verifyInnerText(accountDocumentsBodyElement, LocaleWeb.ManageProfile.accountDocumentsBodyTXT);
        accountDocumentsTitleElement.click();
    }

}

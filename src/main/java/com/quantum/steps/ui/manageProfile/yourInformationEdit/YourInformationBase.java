package com.quantum.steps.ui.manageProfile.yourInformationEdit;

import com.quantum.interfaces.YourInformationInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.profileReview.BOS_GetProfileInfo;
import com.quantum.steps.ui.globals.freddy.ElementInLineErrors;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Modal;
import com.quantum.steps.ui.globals.freddy.Takeover;
import com.quantum.steps.ui.manageProfile.occupation.OccupationWeb;
import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.*;

import static org.testng.Assert.*;

public abstract class YourInformationBase extends PageObject_Base implements YourInformationInterface {

    private List<Takeover> takeovers =
            List.of(new Takeover(By.xpath("//app-profile-edit-details-page//div[contains(@class,'inline-takeover')]"), 3),
                    new Takeover(By.xpath("//app-profile-edit-details-page//div[contains(@class,'inline-takeover')]"), 3),
                    new Takeover(By.xpath("//app-profile-edit-confirmation//div[contains(@class,'inline-takeover')]"), 3),
                    new Takeover(By.xpath("//app-profile-edit-success//div[contains(@class,'inline-takeover')]"), 3));

    private static List<By> titleBys =
            List.of(By.xpath(".//*[@id='edit-profile-step-takeover-1-takeover-title']"),
                    By.xpath(".//*[@id='edit-profile-step-takeover-1-takeover-title']"),
                    By.xpath(".//*[@id='edit-profile-step-takeover-2-takeover-title']"),
                    By.xpath(".//*[@id='edit-profile-step-takeover-3-takeover-title']"));


    private static List<By> exitButtonBys =
            List.of(By.xpath(".//*[@id='edit-profile-step-takeover-1-takeover-bottom-link']//button"),
                    By.xpath(".//*[@id='edit-profile-step-takeover-1-takeover-bottom-link']//button"),
                    By.xpath(".//*[@id='edit-profile-step-takeover-2-takeover-bottom-link']//button"),
                    By.xpath(".//*[@id='edit-profile-step-takeover-3-takeover-bottom-link']//button"));

    private static List<By> primaryButtonBys =
            List.of(By.xpath(".//*[@id='edit-profile-step-takeover-1-takeover-primary-button']//button"),
                    By.xpath(".//*[@id='edit-profile-step-takeover-1-takeover-primary-button']//button"),
                    By.xpath(".//*[@id='edit-profile-step-takeover-2-takeover-primary-button']//button"),
                    By.xpath(".//*[@id='edit-profile-step-takeover-3-takeover-primary-button']//button"));

    private static List<By> confirmCancellationHeaderBys = List.of(
            By.xpath("//*[@id='overlay-container']//*[contains(@class, 'dismiss-message')]//h2"),
            By.xpath("//*[@id='overlay-container']//*[contains(@class, 'dismiss-message')]//h2"),
            By.xpath("//*[@id='overlay-banner-container']//*[contains(@class, 'dismiss-message')]//h2"),
            By.xpath("//*[@id='overlay-container']//*[contains(@class, 'dismiss-message')]//h2"));

    private static List<By> confirmCancellationInstructionsBys =
            List.of(By.xpath("//*[@id='overlay-container']//*[contains(@class, 'dismiss-body')]"),
                    By.xpath("//*[@id='overlay-container']//*[contains(@class, 'dismiss-body')]"),
                    By.xpath("//*[@id='overlay-banner-container']//*[contains(@class, 'dismiss-body')]"),
                    By.xpath("//*[@id='overlay-container']//*[contains(@class, 'dismiss-body')]"));

    private static List<By> confirmCancellationLeaveButtonBys =
            List.of(By.xpath("//*[@id='edit-profile-step-overlay-1-primary-button']//span[2]"),
                    By.xpath("//*[@id='edit-profile-step-overlay-1-primary-button']//span[2]"),
                    By.xpath("//*[@id='edit-profile-step-overlay-2-primary-button']//span[2]"),
                    By.xpath("//*[@id='edit-profile-step-overlay-3-primary-button']//span[2]"));

    private static List<By> confirmCancellationStayButtonBys =
            List.of(By.xpath("//*[@id='edit-profile-step-overlay-1-secondary-button']//span[2]"),
                    By.xpath("//*[@id='edit-profile-step-overlay-1-secondary-button']//span[2]"),
                    By.xpath("//*[@id='edit-profile-step-overlay-2-secondary-button']//span[2]"),
                    By.xpath("//*[@id='edit-profile-step-overlay-3-secondary-button']//span[2]"));

    private static ThreadLocal<String> validOccupation = ThreadLocal.withInitial(() -> "");
    private static ThreadLocal<String> validPosition = ThreadLocal.withInitial(() -> "");
    private static ThreadLocal<String> validDescription = ThreadLocal.withInitial(() -> "");
    private static ThreadLocal<String> validEmployment = ThreadLocal.withInitial(() -> "");

    //Additional locators
    private static String step2DetailsInfoLocXpath = ("//app-profile-edit-confirmation");
    private static String step3DetailsInfoLocXpath = ("//app-profile-edit-success");
    private static By step3PrintButtonBy = By.xpath("//div[@class='inline-takeover']//fdc-print-button//a");
    private static final By editYourInfoLabel = By.xpath("//app-profile-edit-details-page//h1[@id='edit-profile-step-takeover-1-takeover-title']");

    private static final By fullNameLabelBy = By.xpath(String.format("//label[text()='%s']/ancestor::div[@class='form-field mercury']", LocaleWeb.YourInfo.fullNameLabel));
    private static final By employmentStatusLabelBy = By.xpath(String.format("//label[text()='%s']/ancestor::fdc-dropdown[@formcontrolname='employmentStatus']",LocaleWeb.YourInfo.employmentStatusLabel));
    private static final By employmentStatusDrpDwnSelectXpath = By.xpath(String.format("//label[text()='%s']/ancestor::fdc-dropdown//select", LocaleWeb.YourInfo.employmentStatusLabel));
    private static final By employmentStatusDrpDwnXpath = By.xpath(String.format("//label[text()='%s']/ancestor::fdc-dropdown", LocaleWeb.YourInfo.employmentStatusLabel));
    private static final By occupationLabelBy = By.xpath("//*[@for='occupationDropdown']");
    private static final By occupationDrpDwnSelectXpath = By.xpath(String.format("//label[text()='%s']/ancestor::fdc-dropdown//select", LocaleWeb.YourInfo.occupationLabel));
    private static final By occupationDrpDwnXpath = By.xpath(String.format("//label[text()='%s']/ancestor::fdc-dropdown", LocaleWeb.YourInfo.occupationLabel));
    private static final By positionLabelBy = By.xpath("//*[@for='positionDropdown']");
    private static final By positionDrpDwnIDSelectXpath = By.xpath(String.format("//label[text()='%s']/ancestor::fdc-dropdown//select", LocaleWeb.YourInfo.positionLabel));
    private static final By positionDrpDwnIDXpath = By.xpath(String.format("//label[text()='%s']/ancestor::fdc-dropdown", LocaleWeb.YourInfo.positionLabel));
    private static final By occupationDetailsLabelBy = By.xpath(String.format("//label[text()='%s']/ancestor::div[@class='form-field mercury']", LocaleWeb.YourInfo.occupationDetailsLabel));
    private static final By occupationDetailsXpath = By.xpath("//fdc-input[starts-with(@formcontrolname,'occupationDescription')]");
    private static final By occupationDetailsInputXpath = By.xpath("//fdc-input[starts-with(@formcontrolname,'occupationDescription')]//input[starts-with(@id,'profile-employment-formoccupationDetail-input')]");

    //Contact Info Input field locators
    private static final By contactInfoEmailXpath = By.xpath(String.format("//fdc-input//input[starts-with(@id,'contact-form-email')]"));
    private static final By contactInfoMobileXpath = By.xpath(String.format("//fdc-input//input[starts-with(@id,'contact-form-mobile-num')]"));
    private static final By contactInfoHomePhoneXpath = By.xpath(String.format("//fdc-input//input[starts-with(@id,'contact-form-home-num')]"));
    private static final By contactInfoBusinessPhoneXpath = By.xpath(String.format("//fdc-input//input[starts-with(@id,'contact-form-business-num')]"));
    private static final By contactInfoBusinessExtPhoneXpath = By.xpath(String.format("//fdc-input//input[starts-with(@id,'contact-form-business-num-ext')]"));

    //Contact Info parent input field locators
    private static final By contactInfoEmailParentXpath = By.xpath(String.format("//fdc-input//input[starts-with(@id,'contact-form-email')]/ancestor::fdc-input"));
    private static final By contactInfoMobileParentXpath = By.xpath(String.format("//fdc-input//input[starts-with(@id,'contact-form-mobile-num')]/ancestor::fdc-input"));
    private static final By contactInfoHomePhoneParentXpath = By.xpath(String.format("//fdc-input//input[starts-with(@id,'contact-form-home-num')]/ancestor::fdc-input"));
    private static final By contactInfoBusinessPhoneParentXpath = By.xpath(String.format("//fdc-input//input[starts-with(@id,'contact-form-business-num')]/ancestor::fdc-input"));


    // Primary Address locators
    private static final By streetNumberXpath = By.xpath(String.format("//app-primary-address-form//*[starts-with(@id,'profile-primary-address-form-street-number')]"));
    private static final By streetNameXpath = By.xpath(String.format("//app-primary-address-form//*[starts-with(@id,'profile-primary-address-form-street-name')]"));
    private static final By cityXpath = By.xpath(String.format("//app-primary-address-form//*[starts-with(@id,'profile-primary-address-form-city')]"));
    private static final By postalCodeXpath = By.xpath(String.format("//app-primary-address-form//*[starts-with(@id,'profile-primary-address-form-postal-code')]"));
    private static final By provinceDrpDwnIDSelectXpath = By.xpath(String.format("//fdc-dropdown[@id='profile-primary-address-form-province']//select"));
    private static final By aptUnitDropDownXpath = By.xpath(String.format("//fdc-dropdown[@id='profile-primary-address-form-unit-type']//select"));
    private static final By aptNumberXpath = By.xpath(String.format("//app-primary-address-form//*[starts-with(@id,'profile-primary-address-form-unit-number-input')]"));

    // Primary Address parent input field locators
    private static final By streetNumberParentXpath = By.xpath(String.format("//app-primary-address-form//*[starts-with(@id,'profile-primary-address-form-street-number')]/ancestor::fdc-input"));
    private static final By streetNameParentXpath = By.xpath(String.format("//app-primary-address-form//*[starts-with(@id,'profile-primary-address-form-street-name')]/ancestor::fdc-input"));
    private static final By cityParentXpath = By.xpath(String.format("//app-primary-address-form//*[starts-with(@id,'profile-primary-address-form-city')]/ancestor::fdc-input"));
    private static final By postalCodeParentXpath = By.xpath(String.format("//app-primary-address-form//*[starts-with(@id,'profile-primary-address-form-postal-code')]/ancestor::fdc-input"));
    private static final By provinceDrpDwnIDSelectParentXpath = By.xpath(String.format("//fdc-dropdown[@id='profile-primary-address-form-province']"));
    private static final By aptNumberParentXpath = By.xpath(String.format("//app-primary-address-form//*[starts-with(@id,'profile-primary-address-form-unit-number-input')]/ancestor::fdc-input"));

    //My Profile data for Valid flow
    private static String email = "test1.test@bmo.com";
    private static String randomEmail = AutomationData.getFakeData().internet().emailAddress();
    private static String contactInfoMobile = AutomationData.getFakeData().phoneNumber().cellPhone();
    private static String contactInfoHomePhone = AutomationData.getFakeData().phoneNumber().cellPhone();
    private static String contactInfoBusinessPhone = AutomationData.getFakeData().phoneNumber().cellPhone();
    private static String contactInfoBusinessPhoneExt = AutomationData.getFakeData().phoneNumber().extension();
    private static String streetNumber = "17";
    private static String streetName = "LUCKY LANE";
    private static String city = "BRAMPTON";
    private static String postalCode = "L6R3M3";
    private static String suggestiveCity = "CALEDON";
    private static String suggestivePostalCode = "L6R2X6";
    private static String aptNumber = "13";
    private static String specialChar = "!@#$%";
    private static String randomAptNumber = AutomationData.getFakeData().numerify("1##2");
    private static int maxLength = 40;

    private static By errorPageTitle = By.xpath(String.format("//fdc-in-page-error//*[contains(@class,'fdc-heading1 bold')]"));
    private static By errorMessage = By.xpath(String.format("//fdc-in-page-error//*[@class='error-message']"));

    private static By ruralAddressAccordionCollapsedLoc = By.xpath(String.format("//fdc-accordion-panel[@id='profile-primary-address-form-rural-accordion']//button[contains(@class,'accordion-trigger') and @aria-expanded='false']"));
    private static By ruralAddressAccordionExpendedLoc = By.xpath(String.format("//fdc-accordion-panel[@id='profile-primary-address-form-rural-accordion']//button[@aria-expanded='true']"));
    private static final By deliveryModeDrpDwnIDSelectXpath = By.xpath("//fdc-dropdown[@id='profile-primary-address-formdelivery-mode-type']//select");
    private static final By deliveryDetailsXpath = By.xpath("//fdc-input//*[starts-with(@id,'profile-primary-address-form-delivery-details-input')]");
    private static final By installationTypeDrpDwnIDSelectXpath = By.xpath("//fdc-dropdown[@id='profile-primary-address-form-installation-type']//select");
    private static final By installationNameXpath = By.xpath("//input[starts-with(@id,'profile-primary-address-form-installation-name')]");
    private static final By extraInfoAccordionCollapsedLoc = By.xpath("//fdc-accordion-panel[@id='profile-primary-address-form-extra-info-accordion']//button[@aria-expanded='false']");
    private static final By extraInfoAccordionExpandedLoc = By.xpath("//fdc-accordion-panel[@id='profile-primary-address-form-extra-info-accordion']//button[@aria-expanded='true']");
    private static final By siteCompartmentInputField = By.xpath("//input[starts-with(@id,'profile-primary-address-form-site-compartment-input')]");
    private static final By buildingInputField = By.xpath("//input[starts-with(@id,'profile-primary-address-form-building-input')]");
    private static final By floorInputField = By.xpath("//input[starts-with(@id,'profile-primary-address-form-floor-input')]");

    private static By rsaDenyModalLoc = By.xpath("//fdc-in-page-error");
    private static By accountSummaryLinkLoc = By.xpath("//fdc-link//a[@href='/banking/digital/accounts']");

    // Takeover progress bar locators
    private static List<By> stepLabelBys =
            List.of(By.id("edit-profile-step-takeover-1-takeover-stepper-step-label"),
                    By.id("edit-profile-step-takeover-1-takeover-stepper-step-label"),
                    By.id("edit-profile-step-takeover-2-takeover-stepper-step-label"),
                    By.id("edit-profile-step-takeover-3-takeover-stepper-step-label"));

    private static List<By> stepNameBys =
            List.of(By.id("edit-profile-step-takeover-1-takeover-stepper-step-name"),
                    By.id("edit-profile-step-takeover-1-takeover-stepper-step-name"),
                    By.id("edit-profile-step-takeover-2-takeover-stepper-step-name"),
                    By.id("edit-profile-step-takeover-3-takeover-stepper-step-name"));

    private static By profileBannersLoc = By.xpath("//app-your-information-page//fdc-notification-banner//p");
    private static By emailAndPhoneDesLoc = By.xpath("//app-contact-form//h4");
    private static By privacyCodeLinkLoc = By.xpath(String.format("//app-profile-edit-shell//fdc-link//a[contains(@href,'%s')]", LocaleWeb.YourInfo.privacyCodeLinkURL));
    private static By subscriptionCentreLinkLoc = By.xpath(String.format("//fdc-link//a[contains(@href,'%s')]", LocaleWeb.YourInfo.subscriptionCentreLinkURL));
    private static By internationalHomePhoneNumberLoc = By.xpath(String.format("//fdc-input//*[contains(@id,'contact-form-home-num-input')]"));

    private static By writeToUsLinkLoc = By.xpath("//fdc-notification-banner//div//a");

    //Non matching statement page locators
    private static By nonMatchingStatementPageLeaveButtonLoc = By.id("edit-profile-step-takeover-5-takeover-bottom-link-text");
    private static By nonMatchingStatementPageLoc = By.xpath("//app-non-matching-statement-verification//div[contains(@class,'inline-takeover')]");
    //Data for Primary Address for OSFI Happy Path Scenario
    private static String osfiCity = "BOTWOOD";
    private static String osfiPostalCode = "A0H1E0";
    private static String osfiDeliveryType = "PO BOX - Post Office Box";
    private static String osfiProvince = "Newfoundland and Labrador";
    private static String osfiDeliveryDetails = "1";
    //Data for Physical Address Accordion input fields for OSFI Happy Scenario
    private static String osfiPhyCity = "MISSISAUGA";
    private static String osfiPhyStreetName = "SUNLIGHT ST";
    private static String osfiPhyStreetNumber = "3282";
    private static String osfiPhyPostalCode = "L5M0G7";
    private static String osfiAptNumber = "12";
    //OSFI valid Occupation details for Happy Path scenario
    private static String osfiOccupation = "Athlete";
    private static String osfiEmploymentStatus = "Full Time(30 hours or more per week)";
    //OSFI related new locators in Edit Page Step 1
    private static final By nameChangeRequestCheckBox = By.xpath("//fdc-checkbox-refresh//input[starts-with(@name,'nameChangeRequestCheckbox')]");
    private static final By nameChangeCheckBoxLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.YourInfo.nameChangeCheckboxLabel));
    private static final By nameChangeHeaderText = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.YourInfo.nameChangeHeaderText));
    private static final By nameChangeDesText = By.xpath("//div[@class='info-bar']//p[@class='fdc-body1']");
    private static final By waysOfBankingLabel = By.xpath("//form[@id='ways-Banking']//h2");
    private static final By waysOfBankingSubHeader = By.xpath("//form[@id='ways-Banking']//div[@class='fdc-body2']");
    private static final By waysOfBankingErrorBanner = By.xpath("//fdc-notification-banner[@id='ways-of-banking-error-notification']//p");
    private static final By creditCardsCheckbox = By.xpath("//app-ways-of-banking//div[@formarrayname='bankingProducts'][1]//input");
    private static final By creditCardCheckboxLabel = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.YourInfo.creditCardCheckboxText));
    private static final By depositsCheckboxLabel = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.YourInfo.depositsCheckboxText));
    private static final By investmentsCheckboxLabel = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.YourInfo.investmentsCheckboxText));
    private static final By lendingProductsCheckboxLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.YourInfo.lendingProductsCheckboxText));
    private static final By savingsCheckboxLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.YourInfo.savingsCheckboxText));
    private static final By trustFundsCheckboxLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.YourInfo.trustFundsCheckboxText));
    private static final By physicalAddressAccordionCollapsedLoc = By.xpath("//*[@id=\"phisical-address-form-accordion\"]//button[contains(@class,\"accordion-trigger\") and @aria-expanded=\"false\"]");
    private static final By physicalAddressAccordionExpandedLoc = By.xpath("//*[@id=\"phisical-address-form-accordion\"]//button[contains(@class,\"accordion-trigger\") and @aria-expanded=\"true\"]");
    private static final By physicalAddressInfoMsgLoc = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.YourInfo.physicalAddressInfoMsg));
    private static final By otherDescriptionLabel = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.YourInfo.otherDescriptionLabel));
    //OSFI Edit Page Step 1 Physical Address Accordion locators
    private static final By phyStreetNumberXpath = By.xpath(String.format("//app-physical-address-form//*[starts-with(@id,'phisical-address-form-street-number')]"));
    private static final By phyStreetNameXpath = By.xpath(String.format("//app-physical-address-form//*[starts-with(@id,'phisical-address-form-street-name')]"));
    private static final By otherDescriptionXpath = By.xpath(String.format("//app-physical-address-form//*[starts-with(@id,'phisical-address-form-other-description')]"));
    private static final By phyAptNumberXpath = By.xpath(String.format("//app-physical-address-form//*[starts-with(@id,'phisical-address-form-unit-number-input')]"));
    private static final By phyCityXpath = By.xpath(String.format("//app-physical-address-form//*[starts-with(@id,'phisical-address-form-city')]"));
    private static final By phyPostalCodeXpath = By.xpath(String.format("//app-physical-address-form//*[starts-with(@id,'phisical-address-form-postal-code')]"));
    private static final By phyProvinceDrpDwnIDSelectXpath = By.xpath(String.format("//fdc-dropdown[@id='phisical-address-form-province']//select"));
    private static final By phyAptUnitDropDownXpath = By.xpath(String.format("//fdc-dropdown[@id='phisical-address-form-unit-type']//select"));
    //OSFI Edit Page Step 1 Physical Address Accordion Parent Input locators
    private static final By phyStreetNumberParentXpath = By.xpath(String.format("//app-physical-address-form//*[starts-with(@id,'phisical-address-form-street-number')]/ancestor::fdc-input"));
    private static final By phyStreetNameParentXpath = By.xpath(String.format("//app-physical-address-form//*[starts-with(@id,'phisical-address-form-street-name')]/ancestor::fdc-input"));
    private static final By otherDescriptionParentXpath = By.xpath(String.format("//app-physical-address-form//*[starts-with(@id,'phisical-address-form-other-description')]/ancestor::fdc-input"));
    private static final By phyCityParentXpath = By.xpath(String.format("//app-physical-address-form//*[starts-with(@id,'phisical-address-form-city')]/ancestor::fdc-input"));
    private static final By phyPostalCodeParentXpath = By.xpath(String.format("//app-physical-address-form//*[starts-with(@id,'phisical-address-form-postal-code')]/ancestor::fdc-input"));
    private static final By phyProvinceDrpDwnIDSelectParentXpath = By.xpath(String.format("//fdc-dropdown[@id='phisical-address-form-province']"));
    private static final By phyAptNumberParentXpath = By.xpath(String.format("//app-physical-address-form//*[starts-with(@id,'phisical-address-form-unit-number-input')]/ancestor::fdc-input"));
    //OSFI Edit Page Step 3 locators
    private static final By step3SuccessText = By.xpath("//app-inline-takeover//h1[starts-with(@class,'fdc-heading1 light')]");
    private static final By step3SuccessDesText = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.YourInfo.stepThreeSuccessDesTxt));
    private static final By step3NameChangeHdrText = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.YourInfo.nameChangeHeaderText));
    private static final By step3NameChangeDesText= By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.YourInfo.nameChangeDesText));
    private static final By step3WaysOfBankingLabel = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.YourInfo.waysOfBankingLabel));
    private static final By step3PhysicalAddressLabel = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.OSFIPrompt.osfiPhysicalAddressLabel));

    //Top Notification Banner
    private static final By topNotificationErrHeader = By.xpath("//app-inline-error-summary//div[@heading]");
    private static final By topNotificationErrBody = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.YourInfo.topNotificationText));
    private static final By topNotificationErr = By.xpath("//app-inline-error-summary//fdc-link//span");
    @Override
    public void verifyTakeoverOnStepX(int currentStep) throws Exception {
        Takeover takeover = takeovers.get(currentStep);

        //Verify TakeOver Header
        takeover.verifyTakeoverHeader(titleBys.get(currentStep), LocaleWeb.YourInfo.editYourInfoTitle);

        //Verify Stepper Label
        takeover.verifyStepLabelOnStepX(currentStep,
                stepNameBys.get(currentStep),
                new String[]{
                        LocaleWeb.YourInfo.stepOneProgressBarTitle,
                        LocaleWeb.YourInfo.stepTwoProgressBarTitle,
                        LocaleWeb.YourInfo.stepThreeProgressBarTitle
                });

        //Verify Stepper's Label
        takeover.verifyStepTextOnStepX(currentStep,
                stepLabelBys.get(currentStep),
                LocaleWeb.TakeoverThreeSteps.stepProgressBarText);

        //Verify the Progress Bar
        takeover.verifyProgressBarOnStepX(currentStep,
                GlobalsWeb.stepperProgressBarIndicatorsBy);

        //Verify Exit Button is present
        takeover.verifyExitButtonOnStepX(currentStep,
                exitButtonBys.toArray(new By[exitButtonBys.size()]),
                new String[]{
                        LocaleWeb.YourInfo.exitButton,
                        LocaleWeb.YourInfo.exitButton,
                        LocaleWeb.YourInfo.exitButton,
                        LocaleWeb.YourInfo.exitButton
                },
                true);

        //Verify Primary Button is present
        takeover.verifyPrimaryButtonOnStepX(currentStep,
                primaryButtonBys.toArray(new By[primaryButtonBys.size()]),
                new String[]{
                        LocaleWeb.YourInfo.stepOneprimaryButton,
                        LocaleWeb.YourInfo.stepOneprimaryButton,
                        LocaleWeb.YourInfo.stepTwoprimaryButton,
                        LocaleWeb.YourInfo.stepThreeprimaryButton
                },
                true);

        //Verify Print Button is present
        takeover.verifyPrintOnStepX(currentStep, step3PrintButtonBy);
    }

    @Override
    public void verifyUserIsOnTakeoverStepX(int currentStep) throws Exception {
        takeovers.get(currentStep).verifyStepTextOnStepX(currentStep,
                stepLabelBys.get(currentStep),
                LocaleWeb.TakeoverThreeSteps.stepProgressBarText);
    }

    @Override
    public void clickOnTakeoverPrimaryButton(int currentStep) throws Exception {
        Thread.sleep(3000);
        Logger.logAction(String.format("Passing the current step '%s' to click on Primary button", currentStep));
        takeovers.get(currentStep).clickOnPrimaryButton(primaryButtonBys.get(currentStep));
    }

    @Override
    public void clickOnTakeoverExitButton(int currentStep) throws Exception {
        takeovers.get(currentStep).clickOnExitButton(exitButtonBys.get(currentStep));
    }

    @Override
    public void clickOnTakeoverStayButton(int currentStep) throws Exception {
        takeovers.get(currentStep).clickOnStayButton(confirmCancellationStayButtonBys.get(currentStep));
    }

    @Override
    public void clickOnTakeoverLeaveButton(int currentStep) throws Exception {
        takeovers.get(currentStep).clickOnLeaveButton(confirmCancellationLeaveButtonBys.get(currentStep));
    }

    @Override
    public void verifyTakeoverOpenedOrClosed(boolean checkForOpen) throws Exception {
        if (checkForOpen) {
            Thread.sleep(1000);
            assertTrue(takeovers.get(0).isModalOpen(AutomationData.WAIT_TIME_60S), "Takeover has not opened");
        } else {
            for (int i = 0; i < takeovers.size(); i++) {
                Logger.logComment(String.format("Try exiting takeover from step (%s)", i));
                takeovers.get(i)
                        .exitInAnyCase(confirmCancellationLeaveButtonBys.get(i),
                                exitButtonBys.get(i),
                                primaryButtonBys.get(i));
            }
        }
    }

    @Override
    public void verifyConfirmCancellationComponents(int currentStep) throws Exception {
        Takeover takeover = takeovers.get(currentStep);

        takeover.verifyConfirmCancellationHeader(
                confirmCancellationHeaderBys.get(currentStep),
                LocaleWeb.TakeoverThreeSteps.confirmCancellationHeader);
        takeover.verifyConfirmCancellationInstructions(
                confirmCancellationInstructionsBys.get(currentStep),
                LocaleWeb.TakeoverThreeSteps.confirmCancellationInstructions);
        takeover.verifyConfirmCancellationLeaveButton(
                confirmCancellationLeaveButtonBys.get(currentStep),
                LocaleWeb.TakeoverThreeSteps.confirmCancellationLeaveButtonText);
        takeover.verifyConfirmCancellationStayButton(
                confirmCancellationStayButtonBys.get(currentStep),
                LocaleWeb.TakeoverThreeSteps.confirmCancellationStayButtonText);
    }

    @Override
    public void verifyAllLabelsAndContent(int currentStep) throws Exception {
        Takeover takeover = takeovers.get(currentStep);

        //Personal Info Labels and Copy text
        takeover.getElementByInnerText(LocaleWeb.YourInfo.allFieldsRequiredTxt, true);
        takeover.getElementByInnerText(LocaleWeb.YourInfo.personalInfoTxt, true);
        takeover.getElementByInnerText(LocaleWeb.YourInfo.fullNameLabel, true);

        //Verifying Occupation,Position,OccupationDetails Labels.
        OccupationDynamicChanger();
        takeover.getElementByInnerText(LocaleWeb.YourInfo.employmentStatusLabel, true);
        takeover.getElementByInnerText(LocaleWeb.YourInfo.occupationLabel, true);
        takeover.getElementByInnerText(LocaleWeb.YourInfo.positionLabel, true);

        takeover.getElementByInnerText(LocaleWeb.YourInfo.enterContactInfoTxt, false);
        takeover.getElementByInnerText(LocaleWeb.YourInfo.emailLabelStep, false);
        takeover.getElementByInnerText(LocaleWeb.YourInfo.mobileNumberLabel, false);
        takeover.getElementByInnerText(LocaleWeb.YourInfo.homePhoneNumberLabel, false);
        takeover.getElementByInnerText(LocaleWeb.YourInfo.businessPhoneNumberLabel, false);
        takeover.getElementByInnerText(LocaleWeb.YourInfo.extensionLabel, false);

        //Current Address Labels and Copy text
        takeover.getElementByInnerText(LocaleWeb.YourInfo.currentAddressTxt, false);
        takeover.getElementByInnerText(LocaleWeb.YourInfo.streetNumberLabel, false);
        takeover.getElementByInnerText(LocaleWeb.YourInfo.streetNameLabel, false);
        takeover.getElementByInnerText(LocaleWeb.YourInfo.aptUnitLabel, false);
        takeover.getElementByInnerText(LocaleWeb.YourInfo.cityLabel, false);
        takeover.getElementByInnerText(LocaleWeb.YourInfo.provinceLabel, false);
        takeover.getElementByInnerText(LocaleWeb.YourInfo.postalCodeLabel, false);

        //Rural Address Labels and Copy text
        takeover.getElementByInnerText(LocaleWeb.YourInfo.ruralAddressTxt, false);
        takeover.getElementByInnerText(LocaleWeb.YourInfo.deliveryModeLabel, false);
        takeover.getElementByInnerText(LocaleWeb.YourInfo.installationNameLabel, false);
        takeover.getElementByInnerText(LocaleWeb.YourInfo.installationTypeLabel, false);

        //Extra Info Labels and Copy text
        takeover.getElementByInnerText(LocaleWeb.YourInfo.extraInfoTxt, false);
        takeover.getElementByInnerText(LocaleWeb.YourInfo.siteLabel, false);
        takeover.getElementByInnerText(LocaleWeb.YourInfo.buildingLabel, false);
        takeover.getElementByInnerText(LocaleWeb.YourInfo.floorLabel, false);

        //Footer Copy text
        takeover.getElementByInnerText(LocaleWeb.YourInfo.updateYourAddressTxt, false);
        takeover.getElementByInnerText(LocaleWeb.YourInfo.updateYourAddressDesTxt, false);
        takeover.getElementByInnerText(LocaleWeb.YourInfo.updateBMOAccountsTxt, false);
        takeover.getElementByInnerText(LocaleWeb.YourInfo.bmoInvestorLineCall, false);
        takeover.getElementByInnerText(LocaleWeb.YourInfo.bmoSmartFolioCall, false);
        takeover.getElementByInnerText(LocaleWeb.YourInfo.bmoNesbittBurnsCall, false);
    }

    @Override
    public void verifyConfirmationDetails() throws Exception {
    }

    @Override
    public void verifyNavigationLinks() throws Exception {
    }

    /**
     * For UI validation we are storing occupation value into validOccupation
     *
     * @param
     * @throws Exception
     */
    public static void setValidOccupation(String occupation) {
        Logger.logComment(String.format("Setting Occupation as  '%s'", occupation));
        validOccupation.set(occupation);
    }

    /**
     * Get getValidOccupation  globally so it can be used later
     *
     * @throws Exception
     */
    public static String getValidOccupation() {
        return validOccupation.get();
    }

    /**
     * For UI validation we are storing occupation value into ValidPosition
     *
     * @param
     * @throws Exception
     */
    public static void setValidPosition(String position) {
        Logger.logComment(String.format("Setting position as  '%s'", position));
        validPosition.set(position);
    }

    /**
     * Get getValidPosition  globally so it can be used later
     *
     * @throws Exception
     */
    public static String getValidPosition() {
        return validPosition.get();
    }

    /**
     * Get getValidDescription globally so it can be used later
     *
     * @throws Exception
     */
    public static String getValidDescription() {
        return validDescription.get();
    }

    /**
     * Get validEmployment globally so it can be used later
     *
     * @throws Exception
     */
    public static String getValidEmployment() {
        return validEmployment.get();
    }

    /**
     * For UI validation we are storing validDescription value into validDescription
     *
     * @param
     * @throws Exception
     */
    public static void setValidDescription(String description) {
        Logger.logComment(String.format("Setting description as  '%s'", description));
        validDescription.set(description);
    }

    /**
     * For UI validation we are storing EmploymentStatus value into validEmployment
     *
     * @param
     * @throws Exception
     */
    public static void setValidEmployment(String employment) {
        Logger.logComment(String.format("Setting employment as  '%s'", employment));
        validEmployment.set(employment);
    }

    /**
     * Select Employment Status Based on value provided
     *
     * @throws Exception
     */
    @Override
    public void selectEmploymentStatus(String employmentStatus) throws Exception {
        Logger.logComment(String.format("Selecting Employment Status '%s'", employmentStatus));
        scrollToElement(employmentStatusDrpDwnSelectXpath);
        waitForElementToLoadBy(employmentStatusDrpDwnSelectXpath, AutomationData.WAIT_TIME_1S);
        selectDropdownByVisibleText(employmentStatusDrpDwnSelectXpath, employmentStatus, false);
        findElementBy(By.xpath(String.format("//option[contains(text(),\"%s\")]", employmentStatus))).click();
        Logger.logComment(String.format("Employment Status Selected as \"%s\")]", employmentStatus));
    }

    /**
     * Select Occupation Status Based on value provided
     *
     * @throws Exception
     */
    @Override
    public void selectOccupation(String occupation) throws Exception {
        Logger.logComment(String.format("Setting occupation as  '%s'", occupation));
        waitForElementToLoadBy(occupationDrpDwnSelectXpath, AutomationData.WAIT_TIME_1S);
        selectDropdownByVisibleText(occupationDrpDwnSelectXpath, occupation, true);
        Logger.logComment(String.format("Occupation Selected as \"%s\")]", occupation));
    }

    /**
     * Select Position Based on value provided
     *
     * @throws Exception
     */
    @Override
    public void selectPosition(String position) throws Exception {
        Logger.logComment(String.format("Setting position as  '%s'", position));
        waitForElementToLoadBy(positionDrpDwnIDSelectXpath, AutomationData.WAIT_TIME_1S);
        selectDropdownByVisibleText(positionDrpDwnIDSelectXpath, position, true);
        Logger.logComment(String.format("Position Selected as \"%s\")]", position));
    }

    @Override
    public void enterOccupationDetailsInput(String occupationDetails) throws Exception {
        Logger.logComment(String.format("Entering OccupationDetails as  '%s'", occupationDetails));
        //If OccupationDetails Text Input field not exist, We have to change the dropdown values to make occupationDetails Visible
        if (!isElementExists(occupationDetailsXpath)) {
            OccupationDynamicChanger();
        }
        ElementInLineErrors amountTxtBox = new ElementInLineErrors(occupationDetailsXpath);
        waitForElementToPresentAndDisplayed(occupationDetailsInputXpath, AutomationData.WAIT_TIME_30S);
        amountTxtBox.wipeOutText(occupationDetailsInputXpath, AutomationData.WAIT_TIME_20S);
        amountTxtBox.sendTextToInput(occupationDetailsInputXpath, occupationDetails, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void verifyEmploymentStatusInLineError() throws Exception {
        Logger.logComment("Verify Edit your information EmploymentStatusInLineError Step 1");
        waitForElementToPresentAndDisplayed(employmentStatusDrpDwnXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors dropDown = new ElementInLineErrors(employmentStatusDrpDwnXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.employmentStatusInLineError));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.employmentStatusInLineError));
        dropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyOccupationDetailNotRepeatASingleCharacterInLineError() throws Exception {
        Logger.logComment("Verify Edit your information Occupation Detail In LineError Step 1");
        waitForElementToPresentAndDisplayed(occupationDetailsXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors dropDown = new ElementInLineErrors(occupationDetailsXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.occupationDetailsSingleCharacterError));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.occupationDetailsSingleCharacterError));
        dropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyOccupationDetailOnlyIncludeLettersInLineError() throws Exception {
        Logger.logComment("Verify Edit your information Occupation Detail In LineError Step 1");
        waitForElementToPresentAndDisplayed(occupationDetailsXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors dropDown = new ElementInLineErrors(occupationDetailsXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.OccupationInfo.occupationDetailsAlphaCharactersError));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.OccupationInfo.occupationDetailsAlphaCharactersError));
        dropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyOccupationDetailMandatoryErrorLineError() throws Exception {
        Logger.logComment("Verify Edit your information Occupation Detail In LineError Step 1");
        waitForElementToLoadBy(occupationDetailsXpath, AutomationData.WAIT_TIME_60S);
        scrollToElement(occupationDetailsXpath);
        ElementInLineErrors dropDown = new ElementInLineErrors(occupationDetailsXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.occupationDetailsInLineError));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.occupationDetailsInLineError));
        dropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyOccupationDetailRepeatValueSelectedInLineError() throws Exception {
        Logger.logComment("Verify Edit your information Occupation Detail In LineError Step 1");
        waitForElementToPresentAndDisplayed(occupationDetailsXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors dropDown = new ElementInLineErrors(occupationDetailsXpath);
        // currently if input Military - Officer, it will complain using invalid letter
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.occupationDetailsAlphaCharactersError));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.occupationDetailsAlphaCharactersError));
        dropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }
    /**
     * GetProfileInfoResponseAndStoreData
     *
     * @throws Exception
     */
    @Override
    public void getProfileInfoResponseAndStoreData() throws Exception {
        //Call GetProfileInfo API from bosGetProfileInfo;
        new BOS_GetProfileInfo().bosGetProfileInfo();
    }

    @Override
    public void verifyCanadaPostFailedToVerifyAddress(int currentStep) throws Exception {
        Takeover takeover = takeovers.get(currentStep);
        String takeoverContent = takeover.getContent();

        switch (currentStep) {

            case 1:
                // To Verify all Components we need to change Employment status,Occupation,Position
                //Checking getValidOccupation and getValidPosition, if API failed to give response, We are manually using it.
                if (OccupationWeb.getValidOccupation() == "") {
                    OccupationWeb.setValidOccupation(LocaleWeb.YourInfo.validoccupationText);
                }
                if (OccupationWeb.getValidPosition() == "") {
                    OccupationWeb.setValidPosition(LocaleWeb.YourInfo.otherText);
                }
                if (OccupationWeb.getValidEmployment() == "") {
                    //By default we select retired dropdown value:
                    OccupationWeb.setValidEmployment(LocaleWeb.YourInfo.retiredText);
                }
                selectEmploymentStatus(OccupationWeb.getValidEmployment());
                waitForElementToLoadBy(occupationDrpDwnXpath, AutomationData.WAIT_TIME_10S);
                selectOccupation(OccupationWeb.getValidOccupation());
                waitForElementToLoadBy(positionDrpDwnIDXpath, AutomationData.WAIT_TIME_10S);
                selectPosition(OccupationWeb.getValidPosition());
                waitForElementToLoadBy(occupationDetailsXpath, AutomationData.WAIT_TIME_10S);
                assertTrue(isElementExists(occupationDetailsXpath), "Occupation Details text box not displayed.");
                enterOccupationDetailsInput("TESTTEST");

                // Select Province from dropdown
                selectDropdownByVisibleText(provinceDrpDwnIDSelectXpath, LocaleWeb.YourInfo.province, true);
                Logger.logComment(String.format("Province Selected as \"%s\")]", LocaleWeb.YourInfo.province));

                // Enter Wrong Street Number
                Logger.logComment("Entering wrong street number to generate error page");
                clearAndSendKeysToTextBox(streetNumberXpath, "50000", 10);
             break;
        }
        switch (currentStep) {
            case 2:
                //Verifying Error page
                Logger.logComment("Verifying error page when Canada Post validation failed");
                String errorPageHeading = findElementByAndTime(errorPageTitle, AutomationData.WAIT_TIME_10S).getText();
                String errorPageBody = findElementByAndTime(errorMessage, AutomationData.WAIT_TIME_5S).getText();
                verifyContentContainsExpectedTextWithSpacesRemoved(errorPageHeading,LocaleWeb.YourInfo.errorPageTitle);
                verifyContentContainsExpectedTextWithSpacesRemoved(errorPageBody,LocaleWeb.YourInfo.errorPageMessage);

                break;
        }
    }

    @Override
    public void verifyEachDropDownExistence() throws Exception {
        //GetInfoProfile Response is stored in "getProfileInfoResponse"
        List<Map<String, String>> occupations = BOS_GetProfileInfo.getProfileInfoResponse().jsonPath().getList("GetProfileInfoRs.BodyRs.occupations");
        //Select Employment status:Other than UnEmployed We can select any DropDown value
        setValidEmployment(LocaleWeb.YourInfo.retiredText);
        selectEmploymentStatus(getValidEmployment());
        // Loop through Each Occupation and its child element {Position and Occupation Detail Flag}
        for (var element : occupations) {
            //Getting Current Occupation:
            String currentOccupation = element.get(LocaleWeb.YourInfo.apiOccupationNaming);
            //Getting requireDescription boolean:
            boolean requireDescription = Boolean.valueOf(element.get("requireDescription"));
            //Getting positionMandatory boolean:
            boolean positionMandatory = Boolean.valueOf(element.get("positionMandatory"));
            //Trimming Few Spaces of Occupation to Match UI Value
            currentOccupation = currentOccupation.replaceAll("\\s+-\\s*", " - ");
            // One Occupation has invalid components like Gouvernement &#45; Haut fonctionnaire d&#39;un parti politique &#45; Non élu*
            // Matching with UI needs below to replacements
            currentOccupation = currentOccupation.replaceAll("&#45;", "-");
            currentOccupation = currentOccupation.replaceAll("&#39;", "'");
            //Logging status of Occupation values:

            Logger.logComment(String.format("Occupation as  '%s' requireDescription '%s'  positionMandatory '%s' ", currentOccupation, requireDescription, positionMandatory));
            //Select current Occupation:
            selectOccupation(currentOccupation);
            // If Position is true then OccupationDetails text will be hidden or not visible
            if (!requireDescription && !positionMandatory) //both false:`
            {
                Logger.logComment(String.format("Both Position DropDown and Occupation are not required for '%s'", currentOccupation));

                //Position drop down and Occupation Detail  shouldn't displayed
                assertFalse(isElementExists(positionDrpDwnIDSelectXpath), "Position DropDown Shouldn't be displayed for Occupation:" + currentOccupation);
                //Only  Text box will be displayed.
                assertFalse(isElementExists(occupationDetailsXpath), "Occupation Details Shouldn't be displayed for Occupation:" + currentOccupation);
            } else if (requireDescription) {

                Logger.logComment(String.format("Occupation Detail required for '%s' But not Position", currentOccupation));

                //Verify Occupation Description is visible
                assertTrue(isElementExists(occupationDetailsXpath), "Occupation Details Should be displayed for Occupation:" + currentOccupation);
                //Position drop down and Occupation Detail  shouldn't displayed
                assertFalse(isElementExists(positionDrpDwnIDSelectXpath), "Position DropDown Shouldn't be displayed for Occupation:" + currentOccupation);
            } else if (positionMandatory) {
                //From Position List, We are checking which Position has Occupation Details text field.
                JSONObject positionListObject = new JSONObject(element);
                //From element map list, We Grab Position Object which contains Array of Position List.
                JSONArray positionArray = (JSONArray) positionListObject.get("position");
                //Loop through each position verify combinations
                Iterator eachPosition = positionArray.iterator();
                while (eachPosition.hasNext()) {
                    JSONObject positionInDetail = (JSONObject) eachPosition.next();
                    //Getting Position Name from current position list.
                    String positionName = (String) positionInDetail.get(LocaleWeb.YourInfo.apiOccupationNaming);
                    //Trimming space to match with UI element
                    positionName = positionName.replaceAll("\\s+", " ").trim();
                    selectPosition(positionName);
                    //For any position where requireDescription is true , getting and storing as boolean
                    requireDescription = Boolean.valueOf((String) positionInDetail.get("requireDescription"));

                    Logger.logComment(String.format("For '%s' OccupationDetail text box is '%s'", positionName, requireDescription));

                    if (requireDescription) {
                        waitForElementToLoadBy(occupationDetailsXpath, AutomationData.WAIT_TIME_10S);
                        assertTrue(isElementExists(occupationDetailsXpath), "Occupation Details Should be displayed for Occupation:" + currentOccupation);
                        //Setting Occupation and Position:Will be used in UI validation. ONE TIME ONLY
                        if (YourInformationBase.getValidPosition() == "") {
                            Logger.logComment(String.format("Setting '%s' Into setter setValidPosition", positionName));
                            YourInformationBase.setValidPosition(positionName);
                            Logger.logComment(String.format("Setting '%s' Into setter setValidOccupation ", currentOccupation));
                            YourInformationBase.setValidOccupation(currentOccupation);
                        }
                    } else {
                        assertFalse(isElementExists(occupationDetailsXpath), "Occupation Details Shouldn't be displayed for :" + positionName);
                    }
                }
            }
        }
    }

    @Override
    public void verifyEmailSubscriptionAndLinkNavigation() throws Exception{
        Logger.logAction("Verifying your email subscription description and link navigation");

        Takeover takeover = takeovers.get(2);
        String takeoverContent = takeover.getContent();

        //Verifying Your Email Address Text
        verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.YourInfo.yourEmailNoteText);
        //Verifying Your Email Address Description Text
        verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.YourInfo.yourEmailNoteDesText);

        //verify Subscription Centre hyper Link navigation on Step-2
        WebElement elmSubCentre = findElementBy(subscriptionCentreLinkLoc);
        elmSubCentre.click();
        verifyLinkOnNewWindow(LocaleWeb.YourInfo.subscriptionCentreLinkURL);
    }

    @Override
    public void userEntersValidDataToMyProfileTakeOverForm(int currentStep) throws Exception {

        Takeover takeover = takeovers.get(currentStep);
        String takeoverContent = takeover.getContent();

        switch (currentStep) {
            case 1:
                // To Verify all Components we need to change Employment status,Occupation,Position
                //Checking getValidOccupation and getValidPosition, if API failed to give response, We are manually using it.
                if (OccupationWeb.getValidOccupation() == "") {
                    OccupationWeb.setValidOccupation(LocaleWeb.YourInfo.validoccupationText);
                }
                if (OccupationWeb.getValidPosition() == "") {
                    OccupationWeb.setValidPosition(LocaleWeb.YourInfo.otherText);
                }
                if (OccupationWeb.getValidEmployment() == "") {
                    //By default we select retired dropdown value:
                    OccupationWeb.setValidEmployment(LocaleWeb.YourInfo.retiredText);
                }
                selectEmploymentStatus(OccupationWeb.getValidEmployment());
                waitForElementToLoadBy(occupationDrpDwnXpath, AutomationData.WAIT_TIME_10S);
                selectOccupation(OccupationWeb.getValidOccupation());
                waitForElementToLoadBy(positionDrpDwnIDXpath, AutomationData.WAIT_TIME_10S);
                selectPosition(OccupationWeb.getValidPosition());
                waitForElementToLoadBy(occupationDetailsXpath, AutomationData.WAIT_TIME_10S);
                assertTrue(isElementExists(occupationDetailsXpath), "Occupation Details text box not displayed.");
                enterOccupationDetailsInput("TESTTEST");

                //Enter email
                // has to make sure email is not the same as the previous one, adding timestamp to make it unique
                email = email.split("@")[0] + System.currentTimeMillis() + "@" +email.split("@")[1];
                clearAndSendKeysToTextBox(contactInfoEmailXpath, email, maxLength);
                // Enter Mobile
                clearAndSendKeysToTextBox(contactInfoMobileXpath, contactInfoMobile, maxLength);

                //Verify explanatory text for Email and Phone
                List<WebElement> ls = new ArrayList<>();
                waitForElementToLoadBy(emailAndPhoneDesLoc, AutomationData.WAIT_TIME_10S);
                ls.addAll(findElementsBy(emailAndPhoneDesLoc));
                Logger.logComment("Verify Subtitles for Email and Mobile Phone explanatory text");
                verifyElementText(ls.get(0), LocaleWeb.YourInfo.provideEmailText);
                verifyElementText(ls.get(1), LocaleWeb.YourInfo.providePhoneText);

                //verify Subscription Centre hyper Link
                WebElement elmSubCentre = findElementBy(subscriptionCentreLinkLoc);
                elmSubCentre.click();
                verifyLinkOnNewWindow(LocaleWeb.YourInfo.subscriptionCentreLinkURL);

                //verify Privacy Code hyper Link
                WebElement elmPrivacyCode = findElementBy(privacyCodeLinkLoc);
                elmPrivacyCode.click();
                verifyLinkOnNewWindow(LocaleWeb.YourInfo.privacyCodeLinkURL);

                // Enter Home phone
                clearAndSendKeysToTextBox(contactInfoHomePhoneXpath, contactInfoHomePhone, 25);
                // Enter Business Phone
                clearAndSendKeysToTextBox(contactInfoBusinessPhoneXpath, contactInfoBusinessPhone, 25);
                // Enter Business Phone Extension
                clearAndSendKeysToTextBox(contactInfoBusinessExtPhoneXpath, contactInfoBusinessPhoneExt, 25);
                // Enter Street Number
                clearAndSendKeysToTextBox(streetNumberXpath, streetNumber, 10);
                // Enter Street Name
                clearAndSendKeysToTextBox(streetNameXpath, streetName, 40);
                // Enter City
                clearAndSendKeysToTextBox(cityXpath, city, 30);
                // Select Province from dropdown
                selectDropdownByVisibleText(provinceDrpDwnIDSelectXpath, LocaleWeb.YourInfo.province, true);
                Logger.logComment(String.format("Province Selected as \"%s\")]", LocaleWeb.YourInfo.province));
                // Enter Postal Code
                clearAndSendKeysToTextBox(postalCodeXpath, postalCode, 10);

                break;
        }
        switch (currentStep) {
            case 2:
                //Verifying Personal Info,FullName, EmploymentStatus,Occupation,Position,OccupationDetails Labels and Values
                String occupationDetailedList[] = findElementByXpath(step2DetailsInfoLocXpath, AutomationData.WAIT_TIME_10S).getAttribute("innerText").split("\\n");
                Logger.logComment("Step2 Personal Info List :" + String.join("\n", occupationDetailedList));

                //Verifying Personal Info Label
                assertEquals(occupationDetailedList[3], LocaleWeb.YourInfo.personalInfoTxt);
                //Verifying Full name Label
                assertEquals(occupationDetailedList[4], LocaleWeb.YourInfo.fullNameLabel);
                //Verify User First and LastName:
                Map nameInfo = BOS_GetProfileInfo.getNameInfo();
                String firstLastName = occupationDetailedList[5];
                assertEquals(replaceNBSP(firstLastName), replaceNBSP(String.format("%s %s", nameInfo.get("firstName"), nameInfo.get("lastName"))), "API first and last name not matching with UI");
                //Verifying Employment Status Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.employmentStatusLabel);
                //Verifying Employment Value
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.retiredText);
                //Verifying Occupation Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.occupationLabel);
                //Verifying Occupation Value
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.validoccupationText);
                //Verifying Position Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.positionLabel);
                //Verifying Position value
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.otherText);
                //Verifying Occupation Detail Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.occupationDetailsLabel);
                //Verifying Contact Info Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.contactInfoLabel);
                //Verifying Email Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.emailLabel, true);
                //Verifying Mobile Number Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.mobileNumberLabelText);
                //Verifying Home Number Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.homeNumberLabelText);
                //Verifying Business Number Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.businessNumberLabelText);
                //Verifying Primary Address Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.primaryAddressLabel);
                //Verifying entered Address is same on Step-2
                String streetNumberAndName = streetNumber + " " + streetName;
                takeover.getElementByInnerText(streetNumberAndName, false);
                takeover.getElementByInnerText(city, false);
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,postalCode);

                //Verifying Change Your Address Text
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.YourInfo.changesToAddressInfoText);
                //Verifying Note about Mobile Text
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.YourInfo.noteAboutMobileNumberText);
                //Verifying Note about Mobile Description Text
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.YourInfo.noteAboutMobileNumberDesText);
                //Verifying Your Email Address Text
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.YourInfo.yourEmailNoteText);
                //Verifying Your Email Address Description Text
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.YourInfo.yourEmailNoteDesText);
                //Verifying Footer Text
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.YourInfo.footerText);
                //Verifying Footer Description Text
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.YourInfo.footerDesText);

                //verify Subscription Centre hyper Link navigation on Step-2
                WebElement elmSubCentre = findElementBy(subscriptionCentreLinkLoc);
                elmSubCentre.click();
                verifyLinkOnNewWindow(LocaleWeb.YourInfo.subscriptionCentreLinkURL);

                //verify Privacy Code hyper Link navigation on Step-2
                WebElement elmPrivacyCode = findElementBy(privacyCodeLinkLoc);
                elmPrivacyCode.click();
                verifyLinkOnNewWindow(LocaleWeb.YourInfo.privacyCodeLinkURL);

                break;
        }
        switch (currentStep) {
            case 3:
                //Verifying Personal Info,FullName, EmploymentStatus,Occupation,Position,OccupationDetails Labels and Values
                String occupationDetailedList[] = findElementByXpath(step3DetailsInfoLocXpath, AutomationData.WAIT_TIME_10S).getAttribute("innerText").split("\\n");
                Logger.logComment("Step3 Personal Info List :" + String.join("\n", occupationDetailedList));

                //Verifying Success message header
                assertEquals(occupationDetailedList[3], LocaleWeb.YourInfo.stepThreeSuccessTxt);
                //Verifying Success message Description
                assertEquals(occupationDetailedList[4], LocaleWeb.YourInfo.stepThreeSuccessDesTxt);
                //Verifying reference number label
                assertTrue(occupationDetailedList[5].contains(LocaleWeb.YourInfo.stepThreeRefNumberTxt));

                //Verifying Employment Status Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.stepThreePrintButtonTxt);

                //Verifying Personal Info Label
                assertEquals(occupationDetailedList[6], LocaleWeb.YourInfo.personalInfoTxt);
                //Verifying Full name Label
                assertEquals(occupationDetailedList[7], LocaleWeb.YourInfo.fullNameLabel);
                //Verify User First and LastName:
                Map nameInfo = BOS_GetProfileInfo.getNameInfo();
                String firstLastName = occupationDetailedList[8];
                assertEquals(firstLastName, String.format("%s %s", nameInfo.get("firstName"), nameInfo.get("lastName")), "API first and last name not matching with UI");

                //Verifying Employment Status Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.employmentStatusLabel);
                //Verifying Employment Value
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.retiredText);
                //Verifying Occupation Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.occupationLabel);
                //Verifying Occupation Value
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.validoccupationText);
                //Verifying Position Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.positionLabel);
                //Verifying Position value
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.otherText);
                //Verifying Occupation Detail Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.occupationDetailsLabel);
                //Verifying Contact Info Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.contactInfoLabel);
                //Verifying Email Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.emailLabel, true);
                //Verifying Mobile Number Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.mobileNumberLabelText);
                //Verifying Home Number Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.homeNumberLabelText);
                //Verifying Business Number Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.businessNumberLabelText);
                //Verifying Primary Address Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.primaryAddressLabel);
                //Verifying entered Address is same on Step-2
                String streetNumberAndName = streetNumber + " " + streetName;
                takeover.getElementByInnerText(streetNumberAndName, false);
                takeover.getElementByInnerText(city, false);
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,postalCode);

                //Verifying Update Address Text
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.YourInfo.stepThreeUpdateAddressMessageTxT);

                break;
        }
    }

    /**
     * OccupationDynamicChanger This method will dynamically change dropdown
     *
     * @throws Exception
     */
    private void OccupationDynamicChanger() throws Exception {
        // To Verify all Components we need to change Employment status,Occupation,Position
        //Checking getValidOccupation and getValidPosition, if API failed to give response, We are manually using it.
        if (YourInformationBase.getValidOccupation() == "") {
            YourInformationBase.setValidOccupation(LocaleWeb.YourInfo.validoccupationText);
        }
        if (YourInformationBase.getValidPosition() == "") {
            YourInformationBase.setValidPosition(LocaleWeb.YourInfo.otherText);
        }
        if (YourInformationBase.getValidEmployment() == "") {
            //By default we select retired dropdown value:
            YourInformationBase.setValidEmployment(LocaleWeb.YourInfo.retiredText);
        }
        selectEmploymentStatus(YourInformationBase.getValidEmployment());
        waitForElementToLoadBy(occupationDrpDwnXpath, AutomationData.WAIT_TIME_10S);
        selectOccupation(YourInformationBase.getValidOccupation());
        waitForElementToLoadBy(positionDrpDwnIDXpath, AutomationData.WAIT_TIME_10S);
        selectPosition(YourInformationBase.getValidPosition());
        waitForElementToLoadBy(occupationDetailsXpath, AutomationData.WAIT_TIME_10S);
        assertTrue(isElementExists(occupationDetailsXpath), "Occupation Details text box not displayed.");
    }

    @Override
    public void verifyProfileBanners() throws Exception {
        Logger.logAction(String.format("Verify Profile banners on Profile landing page"));

        List<WebElement> ls = new ArrayList<>();
        waitForElementToLoadBy(profileBannersLoc, AutomationData.WAIT_TIME_60S);
        ls.addAll(findElementsBy(profileBannersLoc));

        //verify International phone number banner
        Logger.logComment("Verify International phone number banner");
        verifyElementText(ls.get(0), LocaleWeb.YourInfo.internationalPhoneNumberBanner);
        verifyElementText(ls.get(1), LocaleWeb.YourInfo.internationalPhoneNumberBannerInfo);

        //verify Invalid primary address banner
        Logger.logComment("Verify Invalid primary address banner");
        verifyElementText(ls.get(2), LocaleWeb.YourInfo.invalidPrimaryAddressBanner);
        verifyElementText(ls.get(3), LocaleWeb.YourInfo.invalidPrimaryAddressBannerInfo);

        //verify Missing email banner
        Logger.logComment("Verify Missing email banner");
        verifyElementText(ls.get(4), LocaleWeb.YourInfo.missingEmailBanner);
        verifyElementText(ls.get(5), LocaleWeb.YourInfo.missingEmailBannerInfo);

        //verify Missing occupation banner
        Logger.logComment("Verify Missing occupation banner");
        verifyElementText(ls.get(6), LocaleWeb.YourInfo.missingOccupationBanner);
        verifyElementText(ls.get(7), LocaleWeb.YourInfo.missingOccupationBannerInfo);
    }

    @Override
    public void verifyInternationalPhoneNumberHandling(int currentStep) throws Exception{
        waitForElementToLoadBy(internationalHomePhoneNumberLoc, AutomationData.WAIT_TIME_5S);
        String value = findElementBy(internationalHomePhoneNumberLoc).getAttribute("value").trim();
        if( value.length() > 0){
            Logger.logComment(String.format("Home phone number input field has value%s", value));
            Assert.fail("Home phone number input field is not empty");
        }
    }

    @Override
    public void verifyAuthUserYourInfoTakeoverOnStepX(int currentStep) throws Exception{
        Logger.logAction(String.format("Verifying Auth User Banner on Your Information takeOver Step '%s'", currentStep));
        Takeover takeover = takeovers.get(currentStep);
        String takeoverContent = takeover.getContent();

        //Get last 4 digit of linked card
        String cardPartialTxt = getLast4Characters(AutomationData.getLinkedCardNumberToClick());

        //Verify Banner for Auth User while editing Your Info page
        verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.YourInfo.authUserBannerHeading);
        verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.YourInfo.authCreditCard + cardPartialTxt);
        verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.YourInfo.authUserBannerDes);
    }

    @Override
    public void verifySuggestiveCityToMyProfileTakeOverForm(int currentStep) throws Exception {

        Takeover takeover = takeovers.get(currentStep);
        String takeoverContent = takeover.getContent();

        switch (currentStep) {
            case 1:
                // To Verify all Components we need to change Employment status,Occupation,Position
                //Checking getValidOccupation and getValidPosition, if API failed to give response, We are manually using it.
                if (OccupationWeb.getValidOccupation() == "") {
                    OccupationWeb.setValidOccupation(LocaleWeb.YourInfo.validoccupationText);
                }
                if (OccupationWeb.getValidPosition() == "") {
                    OccupationWeb.setValidPosition(LocaleWeb.YourInfo.otherText);
                }
                if (OccupationWeb.getValidEmployment() == "") {
                    //By default we select retired dropdown value:
                    OccupationWeb.setValidEmployment(LocaleWeb.YourInfo.retiredText);
                }
                selectEmploymentStatus(OccupationWeb.getValidEmployment());
                waitForElementToLoadBy(occupationDrpDwnXpath, AutomationData.WAIT_TIME_10S);
                selectOccupation(OccupationWeb.getValidOccupation());
                waitForElementToLoadBy(positionDrpDwnIDXpath, AutomationData.WAIT_TIME_10S);
                selectPosition(OccupationWeb.getValidPosition());
                waitForElementToLoadBy(occupationDetailsXpath, AutomationData.WAIT_TIME_10S);
                assertTrue(isElementExists(occupationDetailsXpath), "Occupation Details text box not displayed.");
                enterOccupationDetailsInput("TESTTEST");

                //Enter email
                clearAndSendKeysToTextBox(contactInfoEmailXpath, email, maxLength);
                // Enter Mobile
                clearAndSendKeysToTextBox(contactInfoMobileXpath, contactInfoMobile, 25);

                // Enter Home phone
                clearAndSendKeysToTextBox(contactInfoHomePhoneXpath, contactInfoHomePhone, 25);
                // Enter Business Phone
                clearAndSendKeysToTextBox(contactInfoBusinessPhoneXpath, contactInfoBusinessPhone, 25);
                // Enter Business Phone Extension
                clearAndSendKeysToTextBox(contactInfoBusinessExtPhoneXpath, contactInfoBusinessPhoneExt, 25);
                // Enter Street Number
                clearAndSendKeysToTextBox(streetNumberXpath, streetNumber, 10);
                // Enter Street Name
                clearAndSendKeysToTextBox(streetNameXpath, streetName, 40);
                // Enter City
                clearAndSendKeysToTextBox(cityXpath, suggestiveCity, 30);
                // Select Province from dropdown
                selectDropdownByVisibleText(provinceDrpDwnIDSelectXpath, LocaleWeb.YourInfo.province, true);
                Logger.logComment(String.format("Province Selected as \"%s\")]", LocaleWeb.YourInfo.province));
                // Enter Postal Code
                clearAndSendKeysToTextBox(postalCodeXpath, postalCode, 10);

                break;
        }
        switch (currentStep) {
            case 2:
                //Verifying Primary Address Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.primaryAddressLabel);
                //Verifying entered Address is same on Step-2
                String streetNumberAndName = streetNumber + " " + streetName;
                takeover.getElementByInnerText(streetNumberAndName, false);

                //Verify CITY has changed by Canada Post
                takeover.getElementByInnerText(city, false);
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,postalCode);

                //Verify suggestive address banner
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.suggestiveBannerTitle);
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.suggestiveBannerDes);

                break;
        }
    }

    @Override
    public void verifySuggestivePostalCodeToMyProfileTakeOverForm(int currentStep) throws Exception {

        Takeover takeover = takeovers.get(currentStep);
        String takeoverContent = takeover.getContent();

        switch (currentStep) {
            case 1:
                // To Verify all Components we need to change Employment status,Occupation,Position
                //Checking getValidOccupation and getValidPosition, if API failed to give response, We are manually using it.
                if (OccupationWeb.getValidOccupation() == "") {
                    OccupationWeb.setValidOccupation(LocaleWeb.YourInfo.validoccupationText);
                }
                if (OccupationWeb.getValidPosition() == "") {
                    OccupationWeb.setValidPosition(LocaleWeb.YourInfo.otherText);
                }
                if (OccupationWeb.getValidEmployment() == "") {
                    //By default we select retired dropdown value:
                    OccupationWeb.setValidEmployment(LocaleWeb.YourInfo.retiredText);
                }
                selectEmploymentStatus(OccupationWeb.getValidEmployment());
                waitForElementToLoadBy(occupationDrpDwnXpath, AutomationData.WAIT_TIME_10S);
                selectOccupation(OccupationWeb.getValidOccupation());
                waitForElementToLoadBy(positionDrpDwnIDXpath, AutomationData.WAIT_TIME_10S);
                selectPosition(OccupationWeb.getValidPosition());
                waitForElementToLoadBy(occupationDetailsXpath, AutomationData.WAIT_TIME_10S);
                assertTrue(isElementExists(occupationDetailsXpath), "Occupation Details text box not displayed.");
                enterOccupationDetailsInput("TESTTEST");

                //Enter email
                clearAndSendKeysToTextBox(contactInfoEmailXpath, email, maxLength);
                // Enter Mobile
                clearAndSendKeysToTextBox(contactInfoMobileXpath, contactInfoMobile, 25);

                // Enter Home phone
                clearAndSendKeysToTextBox(contactInfoHomePhoneXpath, contactInfoHomePhone, 25);
                // Enter Business Phone
                clearAndSendKeysToTextBox(contactInfoBusinessPhoneXpath, contactInfoBusinessPhone, 25);
                // Enter Business Phone Extension
                clearAndSendKeysToTextBox(contactInfoBusinessExtPhoneXpath, contactInfoBusinessPhoneExt, 25);
                // Enter Street Number
                clearAndSendKeysToTextBox(streetNumberXpath, streetNumber, 10);
                // Enter Street Name
                clearAndSendKeysToTextBox(streetNameXpath, streetName, 40);
                // Enter City
                clearAndSendKeysToTextBox(cityXpath, city, 30);
                // Select Province from dropdown
                selectDropdownByVisibleText(provinceDrpDwnIDSelectXpath, LocaleWeb.YourInfo.province, true);
                Logger.logComment(String.format("Province Selected as \"%s\")]", LocaleWeb.YourInfo.province));
                // Enter Postal Code
                clearAndSendKeysToTextBox(postalCodeXpath, suggestivePostalCode, 10);

                //Verify Rural Address accordion is collapsed by default
                Logger.logComment("Verifying rural address accordion is collapsed by default");
                WebElement elm = findElementBy(ruralAddressAccordionCollapsedLoc);
                scrollToElement(elm);
                elm.click();

                //Verify accordion is expanded after click
                Logger.logComment("Verifying rural address accordion is expanded after click");
                findElementBy(ruralAddressAccordionExpendedLoc);

                //Verify GD delivery mode input details not mandatory
                Logger.logComment("Verifying GD delivery mode input details not mandatory");
                // Select GD delivery Mode from dropdown
                selectDropdownByVisibleText(deliveryModeDrpDwnIDSelectXpath, LocaleWeb.YourInfo.gdDeliveryMode, true);
                Logger.logComment(String.format("Delivery Mode Selected as \"%s\")]", LocaleWeb.YourInfo.gdDeliveryMode));

                //Verify dynamic input field "Delivery details" is visible
                takeover.getElementByInnerText(LocaleWeb.YourInfo.deliveryDetails, false);

                break;
        }
        switch (currentStep) {
            case 2:
                //Verifying Primary Address Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.primaryAddressLabel);
                //Verifying entered Address is same on Step-2
                String streetNumberAndName = streetNumber + " " + streetName;
                takeover.getElementByInnerText(streetNumberAndName, false);
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, city);

                //Verify Postal code has changed by Canada post
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,postalCode);

                //Verify suggestive address banner
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.suggestiveBannerTitle);
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.suggestiveBannerDes);

                break;
        }
    }

    @Override
    public void verifyNonMatchingStatementPage() throws Exception{

        Logger.logAction("Verifying the content of Non Matching Statement page and Click on No button");
        Modal modal = new Modal(nonMatchingStatementPageLoc);
        String modalContent = modal.getContent();

        //Verify content on Non Matching Statement page
        Logger.logComment(String.format("Verifying Non matching statement page Title '%s'", LocaleWeb.YourInfo.nonMatchingStatementPageTitle));
        modal.getElementByInnerText(LocaleWeb.YourInfo.nonMatchingStatementPageTitle,false);
        Logger.logComment(String.format("Verifying Non matching statement page Header '%s'", LocaleWeb.YourInfo.nonMatchingStatementPageHeader));
        modal.getElementByInnerText(LocaleWeb.YourInfo.nonMatchingStatementPageHeader, false);
        Logger.logComment(String.format("Verifying Non matching statement page body Description '%s'", LocaleWeb.YourInfo.nonMatchingStatementPageBody));
        verifyContentContainsExpectedTextWithSpacesRemoved(modalContent,LocaleWeb.YourInfo.nonMatchingStatementPageBody);
        Logger.logComment(String.format("Verifying Non matching statement page Banner Text '%s'", LocaleWeb.YourInfo.nonMatchingStatementPageBannerText));
        modal.getElementByInnerText(LocaleWeb.YourInfo.nonMatchingStatementPageBannerText, false);
        Logger.logComment(String.format("Verifying Non matching statement page Leave Button Text '%s'", LocaleWeb.YourInfo.nonMatchingStatementPageLeaveButton));
        verifyContentContainsExpectedTextWithSpacesRemoved(modalContent.toLowerCase(),LocaleWeb.YourInfo.nonMatchingStatementPageLeaveButton.toLowerCase());
        Logger.logComment(String.format("Verifying Non matching statement page Primary Button Text '%s'", LocaleWeb.YourInfo.nonMatchingStatementPagePrimaryButton));
        verifyContentContainsExpectedTextWithSpacesRemoved(modalContent.toLowerCase(),LocaleWeb.YourInfo.nonMatchingStatementPagePrimaryButton.toLowerCase());

        //Verify Account Name and Number on Non Matching Statement page
        List<Map> nonMatchingStatementAccounts = BOS_GetProfileInfo.getUpdatableAccountList();
        for(int i=0; i<nonMatchingStatementAccounts.size(); i++){
            Logger.logComment(String.format("Verifying Account Name '%s' on Page", (String) nonMatchingStatementAccounts.get(i).get(BOS_Base.Key.formattedName)));
            verifyContentContainsExpectedTextWithSpacesRemoved(modalContent, (String) nonMatchingStatementAccounts.get(i).get(BOS_Base.Key.formattedName));
            Logger.logComment(String.format("Verifying Account Number '%s' on Page", (String) nonMatchingStatementAccounts.get(i).get(BOS_Base.Key.number)));
            verifyContentContainsExpectedTextWithSpacesRemoved(modalContent, getLast4Characters((String) nonMatchingStatementAccounts.get(i).get(BOS_Base.Key.number)));
        }

        //Click on "NO" button so that test data stay same
        WebElement elm = findElementByAndTime(nonMatchingStatementPageLeaveButtonLoc,AutomationData.WAIT_TIME_5S);
        Logger.logComment(String.format("Clicking on '%s' button on Non Matching Statement Page", LocaleWeb.YourInfo.nonMatchingStatementPageLeaveButton));
        elm.click();
    }

    @Override
    public void verifyPositionInLineError() throws Exception {
        Logger.logStep("Verify Edit your information PositionInLineError Step 1");
        waitForElementToPresentAndDisplayed(positionDrpDwnIDXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors dropDown = new ElementInLineErrors(positionDrpDwnIDXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.occupationPositionInLineError));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.occupationPositionInLineError));
        dropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyOccupationInLineError() throws Exception {
        Logger.logStep("Verify Edit your information OccupationInLineError Step 1");
        waitForElementToPresentAndDisplayed(occupationDrpDwnXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors dropDown = new ElementInLineErrors(occupationDrpDwnXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.occupationInLineError));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.occupationInLineError));
        dropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void clearInputFieldOnYourInformation(String fieldName)throws Exception {
        switch (fieldName.toUpperCase()) {
            case "EMAIL":
                Logger.logComment(String.format("Clearing '%s' input field", fieldName));
                scrollToElement(contactInfoEmailXpath);
                clearTextBox(contactInfoEmailXpath, maxLength);
                break;

            case "HOMEPHONE":
                Logger.logComment(String.format("Clearing '%s' input field", fieldName));
                clearTextBox(contactInfoHomePhoneXpath, maxLength);
                break;

            case "MOBILEPHONE":
                Logger.logComment(String.format("Clearing '%s' input field", fieldName));
                clearTextBox(contactInfoMobileXpath, maxLength);
                break;

            case "BUSINESSPHONE":
                Logger.logComment(String.format("Clearing '%s' input field", fieldName));
                clearTextBox(contactInfoBusinessPhoneXpath, maxLength);
                clearTextBox(contactInfoBusinessExtPhoneXpath, maxLength);
                break;

            case "STREETNAME":
                Logger.logComment(String.format("Clearing '%s' input field", fieldName));
                clearTextBox(streetNameXpath, maxLength);
                break;

            case "STREETNUMBER":
                Logger.logComment(String.format("Clearing '%s' input field", fieldName));
                clearTextBox(streetNumberXpath, maxLength);
                break;

            case "APTNUMBER":
                Logger.logComment(String.format("Clearing '%s' input field", fieldName));
                clearTextBox(aptNumberXpath, maxLength);
                break;

            case "CITY":
                Logger.logComment(String.format("Clearing '%s' input field", fieldName));
                clearTextBox(cityXpath, maxLength);
                break;

            case "POSTALCODE":
                Logger.logComment(String.format("Clearing '%s' input field", fieldName));
                clearTextBox(postalCodeXpath, maxLength);
                break;

            case "ALL":
                Logger.logComment(String.format("Clearing '%s' input fields", fieldName));
                scrollToElement(contactInfoEmailXpath);
                clearTextBox(contactInfoEmailXpath, maxLength);
                clearTextBox(contactInfoHomePhoneXpath, maxLength);
                clearTextBox(contactInfoMobileXpath, maxLength);
                clearTextBox(contactInfoBusinessPhoneXpath, maxLength);
                clearTextBox(contactInfoBusinessExtPhoneXpath, maxLength);
                clearTextBox(streetNameXpath, maxLength);
                clearTextBox(streetNumberXpath, maxLength);
                clearTextBox(aptNumberXpath, maxLength);
                clearTextBox(cityXpath, maxLength);
                clearTextBox(postalCodeXpath, maxLength);
                break;

            default:
                throw new Exception("Please Enter the proper Input field name to execute the process");
        }
    }

    @Override
    public void clearDropDownFieldOnYourInformation(String fieldName)throws Exception {
        switch (fieldName.toUpperCase()) {

            case "APTTYPE":
                Logger.logComment(String.format("Clearing '%s' drop down field", fieldName));
                selectDropdownByVisibleText(aptUnitDropDownXpath, LocaleWeb.YourInfo.selectOneAptDropDown, true);
                Logger.logComment(String.format("Apt/Unit Selected as \"%s\")]", LocaleWeb.YourInfo.selectOneAptDropDown));
                break;

            case "PROVINCE":
                Logger.logComment(String.format("Clearing '%s' drop down field", fieldName));
                selectDropdownByVisibleText(provinceDrpDwnIDSelectXpath, LocaleWeb.YourInfo.selectOneProvinceDropDown, true);
                Logger.logComment(String.format("Province Selected as \"%s\")]", LocaleWeb.YourInfo.selectOneProvinceDropDown));
                break;

            case "ALL":
                Logger.logComment(String.format("Clearing '%s' drop down fields", fieldName));
                selectDropdownByVisibleText(aptUnitDropDownXpath, LocaleWeb.YourInfo.selectOneAptDropDown, true);
                Logger.logComment(String.format("Apt/Unit Selected as \"%s\")]", LocaleWeb.YourInfo.selectOneAptDropDown));
                selectDropdownByVisibleText(provinceDrpDwnIDSelectXpath, LocaleWeb.YourInfo.selectOneProvinceDropDown, true);
                Logger.logComment(String.format("Province Selected as \"%s\")]", LocaleWeb.YourInfo.selectOneProvinceDropDown));
                break;

            default:
                throw new Exception("Please Enter the proper DropDown field name to execute the process");
        }
    }

    @Override
    public void enterValidInputFieldOnYourInformation(String fieldName)throws Exception {
        switch (fieldName.toUpperCase()) {
            case "EMAIL":
                Logger.logComment(String.format("Entering valid value in '%s' input field", fieldName));
                scrollToElement(contactInfoEmailXpath);
                clearAndSendKeysToTextBox(contactInfoEmailXpath, randomEmail, maxLength);
                break;

            case "HOMEPHONE":
                Logger.logComment(String.format("Entering valid value in '%s' input field", fieldName));
                clearAndSendKeysToTextBox(contactInfoHomePhoneXpath, contactInfoHomePhone, maxLength);
                break;

            case "MOBILEPHONE":
                Logger.logComment(String.format("Entering valid value in '%s' input field", fieldName));
                clearAndSendKeysToTextBox(contactInfoMobileXpath, contactInfoMobile,maxLength);
                break;

            case "BUSINESSPHONE":
                Logger.logComment(String.format("Entering valid value in '%s' input field", fieldName));
                clearAndSendKeysToTextBox(contactInfoBusinessPhoneXpath, contactInfoBusinessPhone, maxLength);
                clearAndSendKeysToTextBox(contactInfoBusinessExtPhoneXpath, contactInfoBusinessPhoneExt, maxLength);
                break;

            case "STREETNAME":
                Logger.logComment(String.format("Entering valid value in '%s' input field", fieldName));
                clearAndSendKeysToTextBox(streetNameXpath, streetName, maxLength);
                break;

            case "STREETNUMBER":
                Logger.logComment(String.format("Entering valid value in '%s' input field", fieldName));
                clearAndSendKeysToTextBox(streetNumberXpath, streetNumber, maxLength);
                break;

            case "APTNUMBER":
                Logger.logComment(String.format("Entering valid value in '%s' input field", fieldName));
                clearAndSendKeysToTextBox(aptNumberXpath, aptNumber, maxLength);
                break;

            case "CITY":
                Logger.logComment(String.format("Entering valid value in '%s' input field", fieldName));
                clearAndSendKeysToTextBox(cityXpath, city, maxLength);
                break;

            case "POSTALCODE":
                Logger.logComment(String.format("Entering valid value in '%s' input field", fieldName));
                clearAndSendKeysToTextBox(postalCodeXpath, postalCode, maxLength);
                break;

            case "ALL":
                Logger.logComment(String.format("Entering valid value in '%s' input fields", fieldName));
                scrollToElement(contactInfoEmailXpath);
                clearAndSendKeysToTextBox(contactInfoEmailXpath, email, maxLength);
                clearAndSendKeysToTextBox(contactInfoHomePhoneXpath, contactInfoHomePhone, maxLength);
                clearAndSendKeysToTextBox(contactInfoMobileXpath, contactInfoMobile,maxLength);
                clearAndSendKeysToTextBox(contactInfoBusinessPhoneXpath, contactInfoBusinessPhone, maxLength);
                clearAndSendKeysToTextBox(contactInfoBusinessExtPhoneXpath, contactInfoBusinessPhoneExt, maxLength);
                clearAndSendKeysToTextBox(streetNameXpath, streetName, maxLength);
                clearAndSendKeysToTextBox(streetNumberXpath, streetNumber, maxLength);
                clearAndSendKeysToTextBox(aptNumberXpath, aptNumber, maxLength);
                clearAndSendKeysToTextBox(cityXpath, city, maxLength);
                clearAndSendKeysToTextBox(postalCodeXpath, postalCode, maxLength);
                break;

            default:
                throw new Exception("Please Enter the proper Input field name to execute the process");
        }
    }

    @Override
    public void selectValidValueDropDownFieldOnYourInformation(String fieldName)throws Exception {
        switch (fieldName.toUpperCase()) {

            case "APTTYPE":
                Logger.logComment(String.format("Select valid value in '%s' drop down field", fieldName));
                selectDropdownByVisibleText(aptUnitDropDownXpath, LocaleWeb.YourInfo.aptDropDown, true);
                Logger.logComment(String.format("Apt/Unit Selected as \"%s\")]", LocaleWeb.YourInfo.aptDropDown));
                break;

            case "PROVINCE":
                Logger.logComment(String.format("Select valid value in '%s' drop down field", fieldName));
                selectDropdownByVisibleText(provinceDrpDwnIDSelectXpath, LocaleWeb.YourInfo.province, true);
                Logger.logComment(String.format("Province Selected as \"%s\")]", LocaleWeb.YourInfo.province));
                break;

            case "ALL":
                Logger.logComment(String.format("Select valid value in '%s' drop down fields", fieldName));
                selectDropdownByVisibleText(aptUnitDropDownXpath, LocaleWeb.YourInfo.aptDropDown, true);
                Logger.logComment(String.format("Apt/Unit Selected as \"%s\")]", LocaleWeb.YourInfo.aptDropDown));
                selectDropdownByVisibleText(provinceDrpDwnIDSelectXpath, LocaleWeb.YourInfo.province, true);
                Logger.logComment(String.format("Province Selected as \"%s\")]", LocaleWeb.YourInfo.province));
                break;

            default:
                throw new Exception("Please Enter the proper DropDown field name to execute the process");
        }
    }

    @Override
    public void enterInValidInputFieldOnYourInformation(String fieldName)throws Exception {
        switch (fieldName.toUpperCase()) {
            case "EMAIL":
                Logger.logComment(String.format("Select invalid value in '%s' input field", fieldName));
                scrollToElement(contactInfoEmailXpath);
                clearAndSendKeysToTextBox(contactInfoEmailXpath, specialChar, maxLength);
                break;

            case "HOMEPHONE":
                Logger.logComment(String.format("Select invalid value in '%s' input field", fieldName));
                clearAndSendKeysToTextBox(contactInfoHomePhoneXpath, aptNumber, maxLength);
                break;

            case "MOBILEPHONE":
                Logger.logComment(String.format("Select invalid value in '%s' input field", fieldName));
                clearAndSendKeysToTextBox(contactInfoMobileXpath, aptNumber,maxLength);
                break;

            case "BUSINESSPHONE":
                Logger.logComment(String.format("Select invalid value in '%s' input field", fieldName));
                clearAndSendKeysToTextBox(contactInfoBusinessPhoneXpath, aptNumber, maxLength);
                clearAndSendKeysToTextBox(contactInfoBusinessExtPhoneXpath, contactInfoBusinessPhoneExt, maxLength);
                break;

            case "STREETNAME":
                Logger.logComment(String.format("Select invalid value in '%s' input field", fieldName));
                clearAndSendKeysToTextBox(streetNameXpath, specialChar, maxLength);
                break;

            case "STREETNUMBER":
                Logger.logComment(String.format("Select invalid value in '%s' input field", fieldName));
                clearAndSendKeysToTextBox(streetNumberXpath, specialChar, maxLength);
                break;

            case "APTNUMBER":
                Logger.logComment(String.format("Select invalid value in '%s' input field", fieldName));
                clearAndSendKeysToTextBox(aptNumberXpath, specialChar, maxLength);
                break;

            case "CITY":
                Logger.logComment(String.format("Select invalid value in '%s' input field", fieldName));
                clearAndSendKeysToTextBox(cityXpath, specialChar, maxLength);
                break;

            case "POSTALCODE":
                Logger.logComment(String.format("Select invalid value in '%s' input field", fieldName));
                clearAndSendKeysToTextBox(postalCodeXpath, specialChar, maxLength);
                break;

            case "ALL":
                Logger.logComment(String.format("Select invalid value in '%s' input fields", fieldName));
                scrollToElement(contactInfoEmailXpath);
                clearAndSendKeysToTextBox(contactInfoEmailXpath, specialChar, maxLength);
                clearAndSendKeysToTextBox(contactInfoHomePhoneXpath, aptNumber, maxLength);
                clearAndSendKeysToTextBox(contactInfoMobileXpath, aptNumber,maxLength);
                clearAndSendKeysToTextBox(contactInfoBusinessPhoneXpath, aptNumber, maxLength);
                clearAndSendKeysToTextBox(contactInfoBusinessExtPhoneXpath, contactInfoBusinessPhoneExt, maxLength);
                clearAndSendKeysToTextBox(streetNameXpath, specialChar, maxLength);
                clearAndSendKeysToTextBox(streetNumberXpath, specialChar, maxLength);
                clearAndSendKeysToTextBox(aptNumberXpath, specialChar, maxLength);
                clearAndSendKeysToTextBox(cityXpath, specialChar, maxLength);
                clearAndSendKeysToTextBox(postalCodeXpath, specialChar, maxLength);
                break;

            default:
                throw new Exception("Please Enter the proper Input field name to execute the process");
        }
    }


    @Override
    public void verifyMandatoryAddressFieldsInLineError() throws Exception {
        Logger.logAction("Verify Edit your information Mandatory InLineError for ALl Fields");

        Logger.logComment("Verify Edit your information Mandatory Email InLineError");
        waitForElementToPresentAndDisplayed(contactInfoEmailParentXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors inputField = new ElementInLineErrors(contactInfoEmailParentXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.requiredEmailInlineError));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.requiredEmailInlineError));
        inputField.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));

        Logger.logComment("Verify Edit your information Mandatory InLineError for Street Number");
        waitForElementToPresentAndDisplayed(streetNumberParentXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors inputFieldStreetNumber = new ElementInLineErrors(streetNumberParentXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.requiredStreetNumberInlineError));
        List<String> errorTabTextStreetNumber = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.requiredStreetNumberInlineError));
        inputFieldStreetNumber.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextStreetNumber, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextStreetNumber));

        Logger.logComment("Verify Edit your information Mandatory InLineError for Apt Number");
        waitForElementToPresentAndDisplayed(aptNumberParentXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors inputFieldAptNumber = new ElementInLineErrors(aptNumberParentXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.requiredAptUnitInlineError));
        List<String> errorTabTextAptNumber = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.requiredAptUnitInlineError));
        inputFieldAptNumber.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextAptNumber, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextAptNumber));

        Logger.logComment("Verify Edit your information Mandatory InLineError for City");
        waitForElementToPresentAndDisplayed(cityParentXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors inputFieldCity = new ElementInLineErrors(cityParentXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.requiredCityInlineError));
        List<String> errorTabTextCity = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.requiredCityInlineError));
        inputFieldCity.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextCity, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextCity));

        Logger.logComment("Verify Edit your information Mandatory InLineError for Province");
        waitForElementToPresentAndDisplayed(provinceDrpDwnIDSelectParentXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors inputFieldProvince = new ElementInLineErrors(provinceDrpDwnIDSelectParentXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.requiredProvinceInlineError));
        List<String> errorTabTextProvince = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.requiredProvinceInlineError));
        inputFieldProvince.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextProvince, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextProvince));

        Logger.logComment("Verify Edit your information Mandatory InLineError for PostalCode");
        waitForElementToPresentAndDisplayed(postalCodeParentXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors inputFieldPostalCode = new ElementInLineErrors(postalCodeParentXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.requiredPostalCodeInlineError));
        List<String> errorTabTextPostalCode = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.requiredPostalCodeInlineError));
        inputFieldPostalCode.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextPostalCode, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextPostalCode));
    }

    @Override
    public void verifyInvalidAddressFieldsInLineError() throws Exception {
        Logger.logAction("Verify Edit your information Invalid InLineError for All Fields");

        Logger.logComment("Verify Edit your information Invalid Email InLineError");
        waitForElementToPresentAndDisplayed(contactInfoEmailParentXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors inputFieldEmail = new ElementInLineErrors(contactInfoEmailParentXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.invalidEmailInlineError));
        List<String> errorTabTextEmail = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.invalidEmailInlineError));
        inputFieldEmail.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextEmail, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextEmail));

        Logger.logComment("Verify Edit your information Invalid Mobile Phone Number InLineError");
        waitForElementToPresentAndDisplayed(contactInfoMobileParentXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors inputFieldMobile = new ElementInLineErrors(contactInfoMobileParentXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.invalidPhoneNumberInlineError));
        List<String> errorTabTextMobile = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.invalidPhoneNumberInlineError));
        inputFieldMobile.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextMobile, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextMobile));

        Logger.logComment("Verify Edit your information Invalid Home Phone Number InLineError");
        waitForElementToPresentAndDisplayed(contactInfoHomePhoneParentXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors inputFieldHome = new ElementInLineErrors(contactInfoHomePhoneParentXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.invalidPhoneNumberInlineError));
        List<String> errorTabTextHome = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.invalidPhoneNumberInlineError));
        inputFieldHome.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextHome, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextHome));

        Logger.logComment("Verify Edit your information Invalid Business Phone Number InLineError");
        waitForElementToPresentAndDisplayed(contactInfoBusinessPhoneParentXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors inputFieldBusiness = new ElementInLineErrors(contactInfoBusinessPhoneParentXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.invalidPhoneNumberInlineError));
        List<String> errorTabTextBusiness = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.invalidPhoneNumberInlineError));
        inputFieldBusiness.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextBusiness, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextBusiness));

        Logger.logComment("Verify Edit your information Invalid values InLineError for Street Number");
        waitForElementToPresentAndDisplayed(streetNumberParentXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors inputFieldStreetNumber = new ElementInLineErrors(streetNumberParentXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.invalidStreetNumberInlineError));
        List<String> errorTabTextStreetNumber = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.invalidStreetNumberInlineError));
        inputFieldStreetNumber.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextStreetNumber, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextStreetNumber));

        Logger.logComment("Verify Edit your information Invalid values InLineError for Street Name");
        waitForElementToPresentAndDisplayed(streetNameParentXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors inputFieldStreetName = new ElementInLineErrors(streetNameParentXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.invalidStreetNameInlineError));
        List<String> errorTabTextStreetName = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.invalidStreetNameInlineError));
        inputFieldStreetName.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextStreetName, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextStreetName));

        Logger.logComment("Verify Edit your information Invalid values InLineError for Apt Unit");
        waitForElementToPresentAndDisplayed(aptNumberParentXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors inputFieldAptUnit = new ElementInLineErrors(aptNumberParentXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.invalidAptUnitInlineError));
        List<String> errorTabTextAptUnit = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.invalidAptUnitInlineError));
        inputFieldAptUnit.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextAptUnit, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextAptUnit));

        Logger.logComment("Verify Edit your information Invalid values InLineError for City");
        waitForElementToPresentAndDisplayed(cityParentXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors inputFieldCity = new ElementInLineErrors(cityParentXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.invalidCityInlineError));
        List<String> errorTabTextCity = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.invalidCityInlineError));
        inputFieldCity.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextCity, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextCity));

        Logger.logComment("Verify Edit your information Invalid values InLineError for Postal Code");
        waitForElementToPresentAndDisplayed(postalCodeParentXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors inputFieldPostalCode = new ElementInLineErrors(postalCodeParentXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.invalidPostalCodeInlineError));
        List<String> errorTabTextPostalCode = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.invalidPostalCodeInlineError));
        inputFieldPostalCode.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextPostalCode, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextPostalCode));
    }

    public void verifyMandatoryStreetNameFieldsInLineError() throws Exception {
        Logger.logAction("Verify Edit your information Mandatory InLineError for StreetName");

        Logger.logComment("Verify Edit your information Mandatory InLineError for Street Name");
        waitForElementToPresentAndDisplayed(streetNameParentXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors inputFieldStreetName = new ElementInLineErrors(streetNameParentXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.requiredStreetNameInlineError));
        List<String> errorTabTextStreetName = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.requiredStreetNameInlineError));
        inputFieldStreetName.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextStreetName, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextStreetName));
    }

    public void verifyEditYourInformationRSAChallenge() throws Exception{
        Logger.logAction("Starting RSA Challenge prompt verification and Submission");
        otpModal.validateTransactionWithOTP();
    }

    @Override
    public void verifyRSAChallengeFlowOnEditYourInfoTakeOverForm(int currentStep) throws Exception {
        Takeover takeover = takeovers.get(currentStep);
        String takeoverContent = takeover.getContent();

        switch (currentStep) {
            case 1:
                //Personal Info Labels and Copy text
                takeover.getElementByInnerText(LocaleWeb.YourInfo.allFieldsRequiredTxt, true);
                takeover.getElementByInnerText(LocaleWeb.YourInfo.personalInfoTxt, true);
                takeover.getElementByInnerText(LocaleWeb.YourInfo.fullNameLabel, true);

                //Select APT unit from Drop down
                selectDropdownByVisibleText(aptUnitDropDownXpath, LocaleWeb.YourInfo.aptDropDown, true);
                Logger.logComment(String.format("Apt/Unit Selected as \"%s\")]", LocaleWeb.YourInfo.aptDropDown));

                scrollToElement(contactInfoEmailXpath);
                clearAndSendKeysToTextBox(aptNumberXpath, randomAptNumber, maxLength);
                break;
        }
        switch (currentStep) {
            case 2:
                //Verifying Personal Info,FullName, EmploymentStatus,Occupation,Position,OccupationDetails Labels and Values
                String occupationDetailedList[] = findElementByXpath(step2DetailsInfoLocXpath, AutomationData.WAIT_TIME_10S).getAttribute("innerText").split("\\n");
                Logger.logComment("Step2 Personal Info List :" + String.join("\n", occupationDetailedList));

                //Verifying Personal Info Label
                assertEquals(occupationDetailedList[3], LocaleWeb.YourInfo.personalInfoTxt, "Personal info label is not matching");
                //Verifying Full name Label
                assertEquals(occupationDetailedList[4], LocaleWeb.YourInfo.fullNameLabel, "Full name label is not matching");
                //Verify User First and LastName:
                Map nameInfo = BOS_GetProfileInfo.getNameInfo();
                String firstLastName = occupationDetailedList[5];
                assertEquals(firstLastName.replaceAll(" ",""), String.format("%s %s", nameInfo.get("firstName"), nameInfo.get("lastName")).replace(" ",""), "API first and last name not matching with UI");
                //Verifying Employment Status Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.employmentStatusLabel);
                //Verifying Contact Info Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.contactInfoLabel);
                //Verifying Email Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.emailLabel, true);
                //Verifying Mobile Number Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.mobileNumberLabelText);
                //Verifying Home Number Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.homeNumberLabelText);
                //Verifying Business Number Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.businessNumberLabelText);
                //Verifying Primary Address Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.primaryAddressLabel);

                //Verifying Change Your Address Text
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.YourInfo.changesToAddressInfoText);
                break;
        }

        switch (currentStep) {
            case 3:
                //Verifying Personal Info,FullName, EmploymentStatus,Occupation,Position,OccupationDetails Labels and Values
                String occupationDetailedList[] = findElementByXpath(step3DetailsInfoLocXpath, AutomationData.WAIT_TIME_10S).getAttribute("innerText").split("\\n");
                Logger.logComment("Step3 Personal Info List :" + String.join("\n", occupationDetailedList));

                //Verifying Success message header
                assertEquals(occupationDetailedList[3], LocaleWeb.YourInfo.stepThreeSuccessTxt,"Success message on Step three is not matching");
                //Verifying Success message Description
                assertEquals(occupationDetailedList[4], LocaleWeb.YourInfo.stepThreeSuccessDesTxt, "Success message description is not matching");
                //Verifying reference number label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.stepThreeRefNumberTxt);

                //Verifying Employment Status Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.stepThreePrintButtonTxt);

                //Verifying Personal Info Label
                assertEquals(occupationDetailedList[6], LocaleWeb.YourInfo.personalInfoTxt,"Personal Info label is not matching");
                //Verifying Full name Label
                assertEquals(occupationDetailedList[7], LocaleWeb.YourInfo.fullNameLabel,"Full name label is not matching");
                //Verify User First and LastName:
                Map nameInfo = BOS_GetProfileInfo.getNameInfo();
                String firstLastName = occupationDetailedList[8];
                assertEquals(firstLastName, String.format("%s %s", nameInfo.get("firstName"), nameInfo.get("lastName")), "API first and last name not matching with UI");

                //Verifying Employment Status Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.employmentStatusLabel);
                //Verifying Employment Value
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.retiredText);
                //Verifying Occupation Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.occupationLabel);
                //Verifying Occupation Value
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.validoccupationText);
                //Verifying Position Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.positionLabel);
                //Verifying Position value
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.otherText);
                //Verifying Occupation Detail Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.occupationDetailsLabel);
                //Verifying Contact Info Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.contactInfoLabel);
                //Verifying Email Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.emailLabel, true);
                //Verifying Mobile Number Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.mobileNumberLabelText);
                //Verifying Home Number Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.homeNumberLabelText);
                //Verifying Business Number Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.businessNumberLabelText);
                //Verifying Primary Address Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.primaryAddressLabel);
                //Verifying entered Address is same on Step-2
                String streetNumberAndName = streetNumber + " " + streetName;
                takeover.getElementByInnerText(streetNumberAndName, false);
                takeover.getElementByInnerText(city, false);
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,postalCode);

                //Verifying Update Address Text
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.YourInfo.stepThreeUpdateAddressMessageTxT);

                break;
        }
    }

    @Override
    public void verifyRSADenyOnEditYourInfoTakeOverForm() throws Exception{

        waitForElementToLoadBy(rsaDenyModalLoc, AutomationData.WAIT_TIME_20S);

        Logger.logAction("Verifying the content on RSA Deny page");
        Modal modal = new Modal(rsaDenyModalLoc);
        String modalContent = modal.getContent();

        Logger.logComment(String.format("Verifying the RSA Deny page heading '%s'", LocaleWeb.YourInfo.rsaDenyPageHeadingText));
        verifyContentContainsExpectedTextWithSpacesRemoved(modalContent, LocaleWeb.YourInfo.rsaDenyPageHeadingText);
        Logger.logComment(String.format("Verifying the RSA Deny page heading '%s'", LocaleWeb.YourInfo.rsaDenyBodyText));
        verifyContentContainsExpectedTextWithSpacesRemoved(modalContent, LocaleWeb.YourInfo.rsaDenyBodyText);
        Logger.logComment(String.format("Verifying the RSA Deny page heading '%s'", LocaleWeb.YourInfo.rsaDenyInCanadaText));
        verifyContentContainsExpectedTextWithSpacesRemoved(modalContent, LocaleWeb.YourInfo.rsaDenyInCanadaText);
        Logger.logComment(String.format("Verifying the RSA Deny page heading '%s'", LocaleWeb.YourInfo.rsaDenyOutsideCanadaText));
        verifyContentContainsExpectedTextWithSpacesRemoved(modalContent, LocaleWeb.YourInfo.rsaDenyOutsideCanadaText);

        Logger.logComment("Click on Account Summary link on RSA Deny page");
        clickElement(accountSummaryLinkLoc);
    }

    @Override
    public void clickOnWriteToUsLink() throws Exception{
        Logger.logAction("Clicking on Write to us navigation link when customer has international phone number");

        WebElement elm = findElementByAndTime(writeToUsLinkLoc, AutomationData.WAIT_TIME_5S);
        elm.click();
    }
    @Override
    public void verifyOSFIContentOnStep1() throws Exception {
        //wait for the Edit your info label to be displayed
        waitForElementToLoadBy(editYourInfoLabel,AutomationData.WAIT_TIME_60S);
        //wait for name change request checkbox to be displayed
        waitForElementToLoadBy(nameChangeRequestCheckBox,AutomationData.WAIT_TIME_20S);
        //Verify the content of the Name change instruction
        Logger.logComment("Checking the content of Name change checkbox");
        if(isElementExistsOnScreenBy(nameChangeRequestCheckBox)){
            Logger.logComment("Name change request checkbox displayed");
            clickElement(nameChangeRequestCheckBox);
        }
        accountSummary.verifyTextByLocatorAndExpectedText(nameChangeHeaderText,LocaleWeb.YourInfo.nameChangeHeaderText);
        accountSummary.verifyTextByLocatorAndExpectedText(nameChangeDesText, LocaleWeb.YourInfo.nameChangeDesText);
        clickElement(nameChangeRequestCheckBox);
        //Verify the content under Ways of Banking Section
        Logger.logComment("Checking the content under Ways of Banking section");
        accountSummary.verifyTextByLocatorAndExpectedText(waysOfBankingLabel, LocaleWeb.YourInfo.waysOfBankingLabel);
        accountSummary.verifyTextByLocatorAndExpectedText(waysOfBankingSubHeader, LocaleWeb.YourInfo.waysOfBankingDesText);
        accountSummary.verifyTextByLocatorAndExpectedText(creditCardCheckboxLabel, LocaleWeb.YourInfo.creditCardCheckboxText);
        accountSummary.verifyTextByLocatorAndExpectedText(depositsCheckboxLabel, LocaleWeb.YourInfo.depositsCheckboxText);
        accountSummary.verifyTextByLocatorAndExpectedText(investmentsCheckboxLabel, LocaleWeb.YourInfo.investmentsCheckboxText);
        accountSummary.verifyTextByLocatorAndExpectedText(lendingProductsCheckboxLabel, LocaleWeb.YourInfo.lendingProductsCheckboxText);
        accountSummary.verifyTextByLocatorAndExpectedText(savingsCheckboxLabel, LocaleWeb.YourInfo.savingsCheckboxText);
        accountSummary.verifyTextByLocatorAndExpectedText(trustFundsCheckboxLabel, LocaleWeb.YourInfo.trustFundsCheckboxText);
        //Verify if the Physical Address accordion is collapsed or not
        Logger.logComment("Verifying if the Physical Address Accordion is collapsed");
        if(isElementExistsOnScreenBy(physicalAddressAccordionCollapsedLoc))
        {
            scrollToElement(physicalAddressAccordionCollapsedLoc);
            clickElement(physicalAddressAccordionCollapsedLoc);
        } else {
            findElementBy(physicalAddressAccordionExpandedLoc);
            scrollToElement(physicalAddressAccordionExpandedLoc);
            Logger.logComment("Physical Address accordion is not collapsed");
        }
        //Verify the Texts and Labels inside Physical Address accordion
        accountSummary.verifyTextByLocatorAndExpectedText(physicalAddressInfoMsgLoc, LocaleWeb.YourInfo.physicalAddressInfoMsg);
        accountSummary.verifyTextByLocatorAndExpectedText(otherDescriptionLabel, LocaleWeb.YourInfo.otherDescriptionLabel);
    }

    @Override
    public void verifyOSFIContentOnStep2And3(int currentStep) throws Exception {
    //This method will check the Content on Edit your Info Step 2 and 3 and can be used for the OSFI Happy Path scenario
        Takeover takeover = takeovers.get(currentStep);
        String takeoverContent = takeover.getContent();
        switch (currentStep) {
            case 2:
                Logger.logComment("Checking the Personal Info label and Full Name label.");
                //Verifying Personal Info Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.personalInfoTxt);
                //Verifying Full Name Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.YourInfo.fullNameLabel);
                Logger.logComment("Checking the Employment status label and Occupation Label with value");
                //Verifying Employment Status Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.YourInfo.employmentStatusLabel);
                //Verifying Occupation Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.YourInfo.occupationLabel);
                //Verifying Occupation Value
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, osfiOccupation);
                Logger.logComment("Checking for Ways of Banking, Email, Physical Address labels");
                //Verifying Ways of Banking Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.YourInfo.waysOfBankingLabel);
                //Verifying Email Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.YourInfo.emailLabel);
                //Verifying the Physical Address Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.OSFIPrompt.osfiPhysicalAddressLabel);
                //Verifying entered Physical Address is same on Step-2
                Logger.logComment("Checking the Physical Address entered is same on Step-2");
                String streetNumberAndName = osfiPhyStreetNumber + " " + osfiPhyStreetName;
                takeover.getElementByInnerText(streetNumberAndName, false);
                takeover.getElementByInnerText(osfiCity, false);
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,osfiPhyPostalCode);
                // Verifying the Change of Address Text
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.YourInfo.changesToAddressInfoText);
                //Verifying Footer Text
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.YourInfo.footerText);
                //Verifying Footer Description Text
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.YourInfo.footerDesText);
                break;
        }
        switch (currentStep){
            case 3:
                //Verifying the Labels and Texts for Edit your info Step 3
                Logger.logComment("Checking the Labels and Texts for Edit your Info Step 3");
                //Verifying Step 3 Success message
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.YourInfo.stepThreeSuccessTxt);
                //Verifying Step 3 Success message description
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.YourInfo.stepThreeSuccessDesTxt);
                //Verifying Reference number text
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.YourInfo.stepThreeRefNumberTxt);
                //Verifying Personal info Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.YourInfo.personalInfoTxt);
                //Verifying the Full Name Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.YourInfo.fullNameLabel);
                //Verifying Employment Status Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.employmentStatusLabel);
                //Verifying Occupation Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.occupationLabel);
                //Verifying Occupation Value
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,osfiOccupation);
                //Verifying Ways of Banking Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.YourInfo.waysOfBankingLabel);
                //Verifying Contact Info Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.contactInfoLabel);
                //Verifying Email Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.YourInfo.emailLabel, true);
                //Verifying Physical Address Label
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,LocaleWeb.OSFIPrompt.osfiPhysicalAddressLabel);
                //Verifying entered Address is same on Step-3
                String streetNumberAndName = osfiPhyStreetNumber + " " + osfiPhyStreetName;
                takeover.getElementByInnerText(streetNumberAndName, false);
                takeover.getElementByInnerText(osfiPhyCity, false);
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent,osfiPhyPostalCode);
                //Verifying Update Address Text
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.YourInfo.stepThreeUpdateAddressMessageTxT);
                break;
        }
    }

    @Override
    public void clearInputFieldsOnPhysicalAddressAccordion(String fieldName) throws Exception {
        //Checking if the physical Address accordion is collapsed or not
        if(isElementExistsOnScreenBy(physicalAddressAccordionCollapsedLoc)){
            scrollToElement(physicalAddressAccordionCollapsedLoc);
            clickElement(physicalAddressAccordionCollapsedLoc);
        } else {
            Logger.logComment("Physical Address accordion is not collapsed");
            scrollToElement(phyStreetNumberXpath);
        }
        switch (fieldName.toUpperCase()){
            case "STREETNAME":
                Logger.logComment(String.format("Clearing '%s' input field", fieldName));
                scrollToElement(phyStreetNameXpath);
                clearTextBox(phyStreetNameXpath, maxLength);
                clearTextBox(streetNameXpath, maxLength);
                break;

            case "STREETNUMBER":
                Logger.logComment(String.format("Clearing '%s' input field", fieldName));
                clearTextBox(phyStreetNumberXpath, maxLength);
                clearTextBox(streetNumberXpath, maxLength);
                break;

            case "OTHERDESCRIPTION":
                Logger.logComment(String.format("Clearing '%s' input field", fieldName));
                clearTextBox(otherDescriptionXpath, maxLength);
                break;

            case "CITY":
                Logger.logComment(String.format("Clearing '%s' input field", fieldName));
                clearTextBox(phyCityXpath, maxLength);
                clearTextBox(cityXpath, maxLength);
                break;

            case "POSTALCODE":
                Logger.logComment(String.format("Clearing '%s' input field", fieldName));
                clearTextBox(phyPostalCodeXpath, maxLength);
                break;

            case "ALL":
                Logger.logComment(String.format("Clearing '%s' input fields", fieldName));
                scrollToElement(streetNumberXpath);
                clearTextBox(streetNameXpath, maxLength);
                clearTextBox(streetNumberXpath, maxLength);
                clearTextBox(phyAptNumberXpath, maxLength);
                clearTextBox(cityXpath, maxLength);
                clearTextBox(postalCodeXpath, maxLength);
                clearTextBox(phyStreetNameXpath, maxLength);
                clearTextBox(phyStreetNumberXpath, maxLength);
                clearTextBox(otherDescriptionXpath, maxLength);
                clearTextBox(phyCityXpath, maxLength);
                clearTextBox(phyPostalCodeXpath, maxLength);
                break;

            default:
                throw new Exception("Please Enter the proper Input field name to execute the process");
        }
    }

    @Override
    public void clearDropDownFieldsOnPhysicalAddressAccordion(String fieldName) throws Exception {
        //Checking if the physical Address accordion is collapsed or not
        if(isElementExistsOnScreenBy(physicalAddressAccordionCollapsedLoc)){
            scrollToElement(physicalAddressAccordionCollapsedLoc);
            clickElement(physicalAddressAccordionCollapsedLoc);
        } else {
            Logger.logComment("Physical Address accordion is not collapsed");
            scrollToElement(phyStreetNumberXpath);
        }
        switch (fieldName.toUpperCase()) {
            case "APT NUMBER":
                Logger.logComment(String.format("Clearing '%s' drop down fields", fieldName));
                selectDropdownByVisibleText(phyAptUnitDropDownXpath, LocaleWeb.YourInfo.selectOneAptDropDown, true);
                Logger.logComment(String.format("Apt/Unit Selected as \"%s\")]", LocaleWeb.YourInfo.selectOneAptDropDown));

            case "PROVINCE":
                Logger.logComment(String.format("Clearing '%s' drop down field", fieldName));
                selectDropdownByVisibleText(phyProvinceDrpDwnIDSelectXpath, LocaleWeb.YourInfo.selectOneProvinceDropDown, true);
                Logger.logComment(String.format("Province Selected as \"%s\")]", LocaleWeb.YourInfo.selectOneProvinceDropDown));
                break;

            case "ALL":
                Logger.logComment(String.format("Clearing '%s' drop down fields", fieldName));
                selectDropdownByVisibleText(phyAptUnitDropDownXpath, LocaleWeb.YourInfo.selectOneAptDropDown, true);
                Logger.logComment(String.format("Apt/Unit Selected as \"%s\")]", LocaleWeb.YourInfo.selectOneAptDropDown));
                selectDropdownByVisibleText(phyProvinceDrpDwnIDSelectXpath, LocaleWeb.YourInfo.selectOneProvinceDropDown, true);
                Logger.logComment(String.format("Province Selected as \"%s\")]", LocaleWeb.YourInfo.selectOneProvinceDropDown));
                break;

            default:
                Logger.logComment("Please Enter a proper Input Field name to execute the action");
        }
    }

    @Override
    public void verifyInLineErrorsInPhysicalAddressAccordion() throws Exception {
        Logger.logAction("Verifying Inline Errors in empty fields of Physical Address Accordion");

        Logger.logComment("Verify Physical Address Accordion Mandatory InLineError for Street Number");
        scrollToElement(phyStreetNumberParentXpath);
        waitForElementToPresentAndDisplayed(phyStreetNumberParentXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors inputFieldStreetNumber = new ElementInLineErrors(phyStreetNumberParentXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.streetNameOrNumberOrDescriptionInLineError));
        List<String> errorTabTextStreetNumber = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.streetNameOrNumberOrDescriptionInLineError));
        inputFieldStreetNumber.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextStreetNumber, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextStreetNumber));

        Logger.logComment("Verify Physical Address Accordion Mandatory InLineError for Street Name");
        waitForElementToPresentAndDisplayed(phyStreetNameParentXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors inputFieldStreetName = new ElementInLineErrors(phyStreetNameParentXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.streetNameOrNumberOrDescriptionInLineError));
        List<String> errorTabTextStreetName = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.streetNameOrNumberOrDescriptionInLineError));
        inputFieldStreetNumber.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextStreetName, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextStreetName));

        Logger.logComment("Verify Physical Address Accordion Mandatory InLineError for Other Description");
        waitForElementToPresentAndDisplayed(otherDescriptionParentXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors inputFieldAptNumber = new ElementInLineErrors(otherDescriptionParentXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.streetNameOrNumberOrDescriptionInLineError));
        List<String> errorTabTextOtherDescription = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.streetNameOrNumberOrDescriptionInLineError));
        inputFieldAptNumber.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextOtherDescription, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextOtherDescription));

        Logger.logComment("Verify Physical Address Accordion Mandatory InLineError for City");
        waitForElementToPresentAndDisplayed(phyCityParentXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors inputFieldCity = new ElementInLineErrors(phyCityParentXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.requiredCityInlineError));
        List<String> errorTabTextCity = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.requiredCityInlineError));
        inputFieldCity.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextCity, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextCity));

        Logger.logComment("Verify Physical Address Accordion Mandatory InLineError for Province");
        waitForElementToPresentAndDisplayed(phyProvinceDrpDwnIDSelectParentXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors inputFieldProvince = new ElementInLineErrors(phyProvinceDrpDwnIDSelectParentXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.requiredProvinceInlineError));
        List<String> errorTabTextProvince = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.requiredProvinceInlineError));
        inputFieldProvince.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextProvince, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextProvince));

        Logger.logComment("Verify Physical Address Accordion Mandatory InLineError for PostalCode");
        waitForElementToPresentAndDisplayed(phyPostalCodeParentXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors inputFieldPostalCode = new ElementInLineErrors(phyPostalCodeParentXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.requiredPostalCodeInlineError));
        List<String> errorTabTextPostalCode = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.requiredPostalCodeInlineError));
        inputFieldPostalCode.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextPostalCode, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextPostalCode));
    }

    @Override
    public void enterValidInputToPhysicalAddressAccordion(String fieldName) throws Exception {
        //Checking if the physical Address accordion is collapsed or not
        if(isElementExistsOnScreenBy(physicalAddressAccordionCollapsedLoc)){
            scrollToElement(physicalAddressAccordionCollapsedLoc);
            clickElement(physicalAddressAccordionCollapsedLoc);
        } else {
            Logger.logComment("Physical Address accordion is not collapsed");
            scrollToElement(phyStreetNumberXpath);
        }
        switch (fieldName.toUpperCase()) {
            case "EMAIL":
                Logger.logComment(String.format("Entering valid value in '%s' input field", fieldName));
                scrollToElement(contactInfoEmailXpath);
                clearAndSendKeysToTextBox(contactInfoEmailXpath, randomEmail, maxLength);
                break;

            case "STREET NAME":
                Logger.logComment(String.format("Entering valid value in '%s' input field", fieldName));
                clearAndSendKeysToTextBox(phyStreetNameXpath, osfiPhyStreetName, maxLength);
                break;

            case "STREET NUMBER":
                Logger.logComment(String.format("Entering valid value in '%s' input field", fieldName));
                clearAndSendKeysToTextBox(phyStreetNumberXpath, osfiPhyStreetNumber, maxLength);
                break;

            case "CITY":
                Logger.logComment(String.format("Entering valid value in '%s' input field", fieldName));
                clearAndSendKeysToTextBox(phyCityXpath, osfiPhyCity, maxLength);
                break;

            case "POSTALCODE":
                Logger.logComment(String.format("Entering valid value in '%s' input field", fieldName));
                clearAndSendKeysToTextBox(phyPostalCodeXpath, osfiPhyPostalCode, maxLength);
                break;

            case "PROVINCE":
                Logger.logComment(String.format("Select valid value in '%s' drop down field", fieldName));
                selectDropdownByVisibleText(phyProvinceDrpDwnIDSelectXpath, LocaleWeb.YourInfo.province, true);
                Logger.logComment(String.format("Province Selected as \"%s\")]", LocaleWeb.YourInfo.province));
                break;

            case "ALL":
                Logger.logComment(String.format("Entering valid value in '%s' input fields", fieldName));
                scrollToElement(phyStreetNumberParentXpath);
                clearAndSendKeysToTextBox(phyStreetNameXpath, osfiPhyStreetName, maxLength);
                clearAndSendKeysToTextBox(phyStreetNumberXpath, osfiPhyStreetNumber, maxLength);
                selectDropdownByVisibleText(phyAptUnitDropDownXpath, LocaleWeb.YourInfo.aptDropDown, true);
                clearAndSendKeysToTextBox(phyAptNumberXpath, osfiAptNumber,maxLength);
                clearAndSendKeysToTextBox(phyCityXpath, osfiPhyCity, maxLength);
                clearAndSendKeysToTextBox(phyPostalCodeXpath, osfiPhyPostalCode, maxLength);
                selectDropdownByVisibleText(phyProvinceDrpDwnIDSelectXpath, LocaleWeb.YourInfo.province, true);
                clearAndSendKeysToTextBox(contactInfoEmailXpath, randomEmail, maxLength);
                selectDropdownByVisibleText(employmentStatusDrpDwnSelectXpath, osfiEmploymentStatus,true);
                selectDropdownByVisibleText(occupationDrpDwnSelectXpath, osfiOccupation,true);
                break;

            default:
                Logger.logComment("Please Enter a proper Input Field name to execute the action");
        }
        //Verifying if the ways of banking error banner is present or not
        if(isElementExistsOnScreenBy(waysOfBankingErrorBanner)){
            accountSummary.verifyTextByLocatorAndExpectedText(waysOfBankingErrorBanner, LocaleWeb.YourInfo.waysOfBankingErrorMsg);
            Logger.logComment("Ways of Banking Details are missing");
            clickElement(creditCardsCheckbox);
        } else {
            Logger.logComment("Ways of Banking Details are present");
        }
    }

    @Override
    public void enterValidPrimaryAddressDetails() throws Exception {
        Logger.logComment("Entering the Primary Address Details on Edit Page Step 1");
        waitForElementToPresentAndDisplayed(streetNumberXpath, AutomationData.WAIT_TIME_30S);
        clearTextBox(streetNumberXpath, maxLength);
        clearTextBox(streetNameXpath, maxLength);
        clearAndSendKeysToTextBox(cityXpath, osfiCity, maxLength);
        selectDropdownByVisibleText(provinceDrpDwnIDSelectXpath, osfiProvince, true);
        clearAndSendKeysToTextBox(postalCodeXpath, osfiPostalCode, maxLength);
        //Verifying if the rural address accordion is expanded or not
        if(isElementExistsOnScreenBy(ruralAddressAccordionCollapsedLoc)){
            scrollToElement(ruralAddressAccordionCollapsedLoc);
            clickElement(ruralAddressAccordionCollapsedLoc);
        } else {
            scrollToElement(ruralAddressAccordionExpendedLoc);
            Logger.logComment("Rural address accordion is not collapsed");
        }
        //Entering data into rural address accordion fields
        Logger.logComment("Entering details into Rural address accordion fields");
        selectDropdownByVisibleText(deliveryModeDrpDwnIDSelectXpath, osfiDeliveryType, true);
        clickElement(deliveryDetailsXpath);
        clearAndSendKeysToTextBox(deliveryDetailsXpath,osfiDeliveryDetails, maxLength);
        //Verifying if the extra info accordion is collapsed or not
        if(isElementExistsOnScreenBy(extraInfoAccordionCollapsedLoc)){
            scrollToElement(extraInfoAccordionCollapsedLoc);
            clickElement(extraInfoAccordionCollapsedLoc);
        } else {
            scrollToElement(extraInfoAccordionExpandedLoc);
            Logger.logComment("Extra info accordion is not collapsed");
        }
        //Clearing the Extra info input fields
        clearTextBox(siteCompartmentInputField, maxLength, true);
        clearTextBox(buildingInputField, maxLength, true);
        clearTextBox(floorInputField, maxLength, true);
    }

    @Override
    public void enterInvalidInputToPhysicalAddressAccordion(String fieldName) throws Exception {
        //Checking if the physical Address accordion is collapsed or not
        if(isElementExistsOnScreenBy(physicalAddressAccordionCollapsedLoc)){
            scrollToElement(physicalAddressAccordionCollapsedLoc);
            clickElement(physicalAddressAccordionCollapsedLoc);
        } else
        {
            Logger.logComment("Physical Address accordion is not collapsed");
            scrollToElement(phyStreetNumberXpath);
        }

        switch (fieldName.toUpperCase()) {
            case "STREETNAME":
                Logger.logComment(String.format("Select invalid value in '%s' input field", fieldName));
                clearAndSendKeysToTextBox(phyStreetNameXpath, specialChar, maxLength);
                break;

            case "STREETNUMBER":
                Logger.logComment(String.format("Select invalid value in '%s' input field", fieldName));
                clearAndSendKeysToTextBox(phyStreetNumberXpath, specialChar, maxLength);
                break;

            case "OTHERDESCRIPTION":
                Logger.logComment(String.format("Select invalid value in '%s' input field", fieldName));
                clearAndSendKeysToTextBox(otherDescriptionXpath, specialChar, maxLength);
                break;

            case "APTNUMBER":
                Logger.logComment(String.format("Select invalid value in '%s' input field", fieldName));
                clearAndSendKeysToTextBox(phyAptNumberXpath, specialChar, maxLength);
                break;

            case "CITY":
                Logger.logComment(String.format("Select invalid value in '%s' input field", fieldName));
                clearAndSendKeysToTextBox(phyCityXpath, specialChar, maxLength);
                break;

            case "POSTALCODE":
                Logger.logComment(String.format("Select invalid value in '%s' input field", fieldName));
                clearAndSendKeysToTextBox(phyPostalCodeXpath, specialChar, maxLength);
                break;

            case "ALL":
                Logger.logComment(String.format("Select invalid value in '%s' input fields", fieldName));
                scrollToElement(phyStreetNumberXpath);
                clearAndSendKeysToTextBox(phyStreetNumberXpath, specialChar, maxLength);
                clearAndSendKeysToTextBox(phyStreetNameXpath, specialChar, maxLength);
                clearAndSendKeysToTextBox(otherDescriptionXpath, specialChar, maxLength);
                clearAndSendKeysToTextBox(phyAptNumberXpath, specialChar, maxLength);
                clearAndSendKeysToTextBox(phyCityXpath, specialChar, maxLength);
                clearAndSendKeysToTextBox(phyPostalCodeXpath, specialChar, maxLength);
                break;

            default:
                Logger.logComment("Please Enter a proper Input Field name to execute the action");
        }
    }

    @Override
    public void verifyInvalidInLineErrorPhysicalAddressAccordion() throws Exception {
        Logger.logAction("Verify Invalid input Inline Error for Physical Address Accordion");

        Logger.logComment("Verify Physical Address Accordion Invalid values InLineError for Street Number");
        waitForElementToPresentAndDisplayed(phyStreetNumberParentXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors inputFieldStreetNumber = new ElementInLineErrors(phyStreetNumberParentXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.invalidStreetNumberInlineError));
        List<String> errorTabTextStreetNumber = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.invalidStreetNumberInlineError));
        inputFieldStreetNumber.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextStreetNumber, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextStreetNumber));

        Logger.logComment("Verify Physical Address Accordion Invalid values InLineError for Street Name");
        waitForElementToPresentAndDisplayed(phyStreetNameParentXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors inputFieldStreetName = new ElementInLineErrors(phyStreetNameParentXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.invalidStreetNameInlineError));
        List<String> errorTabTextStreetName = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.invalidStreetNameInlineError));
        inputFieldStreetName.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextStreetName, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextStreetName));

        Logger.logComment("Verify Physical Address Accordion Invalid values InLineError for Apt Unit");
        waitForElementToPresentAndDisplayed(phyAptNumberParentXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors inputFieldAptUnit = new ElementInLineErrors(phyAptNumberParentXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.invalidAptUnitInlineError));
        List<String> errorTabTextAptUnit = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.invalidAptUnitInlineError));
        inputFieldAptUnit.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextAptUnit, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextAptUnit));

        Logger.logComment("Verify Physical Address Accordion Invalid values InLineError for City");
        waitForElementToPresentAndDisplayed(phyCityParentXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors inputFieldCity = new ElementInLineErrors(phyCityParentXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.invalidCityInlineError));
        List<String> errorTabTextCity = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.invalidCityInlineError));
        inputFieldCity.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextCity, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextCity));

        Logger.logComment("Verify Physical Address Accordion Invalid values InLineError for Postal Code");
        waitForElementToPresentAndDisplayed(phyPostalCodeParentXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors inputFieldPostalCode = new ElementInLineErrors(phyPostalCodeParentXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.invalidPostalCodeInlineError));
        List<String> errorTabTextPostalCode = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.invalidPostalCodeInlineError));
        inputFieldPostalCode.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextPostalCode, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextPostalCode));

    }

    @Override
    public void selectValidValueDropDownFieldOnPhysicalAddressAccordion(String fieldName)throws Exception {
        //Checking if the physical Address accordion is collapsed or not
        if(isElementExistsOnScreenBy(physicalAddressAccordionCollapsedLoc)){
            scrollToElement(physicalAddressAccordionCollapsedLoc);
            clickElement(physicalAddressAccordionCollapsedLoc);
        } else {
            Logger.logComment("Physical Address accordion is not collapsed");
            scrollToElement(phyStreetNumberXpath);
        }
        switch (fieldName.toUpperCase()) {

            case "APTTYPE":
                Logger.logComment(String.format("Select valid value in '%s' drop down field", fieldName));
                selectDropdownByVisibleText(phyAptUnitDropDownXpath, LocaleWeb.YourInfo.aptDropDown, true);
                Logger.logComment(String.format("Apt/Unit Selected as \"%s\")]", LocaleWeb.YourInfo.aptDropDown));
                break;

            case "PROVINCE":
                Logger.logComment(String.format("Select valid value in '%s' drop down field", fieldName));
                selectDropdownByVisibleText(phyProvinceDrpDwnIDSelectXpath, LocaleWeb.YourInfo.province, true);
                Logger.logComment(String.format("Province Selected as \"%s\")]", LocaleWeb.YourInfo.province));
                break;

            case "ALL":
                Logger.logComment(String.format("Select valid value in '%s' drop down fields", fieldName));
                selectDropdownByVisibleText(phyAptUnitDropDownXpath, LocaleWeb.YourInfo.aptDropDown, true);
                Logger.logComment(String.format("Apt/Unit Selected as \"%s\")]", LocaleWeb.YourInfo.aptDropDown));
                selectDropdownByVisibleText(phyProvinceDrpDwnIDSelectXpath, LocaleWeb.YourInfo.province, true);
                Logger.logComment(String.format("Province Selected as \"%s\")]", LocaleWeb.YourInfo.province));
                break;

            default:
                Logger.logComment("Please Enter a proper Input Field name to execute the action");
        }
    }

    @Override
    public void clearInputAndDropdownFieldsOnRuralAddressAccordion() throws Exception {
        //Checking if the rural address accordion is collapsed or not
        Logger.logComment("Checking if the Rural address accordion is collapsed or not");
        if(isElementExistsOnScreenBy(ruralAddressAccordionCollapsedLoc))
        {
            scrollToElement(ruralAddressAccordionCollapsedLoc);
            clickElement(ruralAddressAccordionExpendedLoc);
        } else {
            Logger.logComment("Rural Address accordion is not collapsed");
            scrollToElement(installationTypeDrpDwnIDSelectXpath);
        }
        // Selecting the Delivery Mode dropdown as select one
        Logger.logComment("Selecting Delivery mode dropdown as Select one");
        selectDropdownByVisibleText(deliveryModeDrpDwnIDSelectXpath, LocaleWeb.YourInfo.selectOneProvinceDropDown);
        Logger.logComment(String.format("Delivery mode Selected as \"%s\")]", LocaleWeb.YourInfo.selectOneProvinceDropDown));
        //Selecting the Installation type Dropdown as Select one
        Logger.logComment("Selecting Installation Type dropdown as Select one");
        selectDropdownByVisibleText(installationTypeDrpDwnIDSelectXpath, LocaleWeb.YourInfo.selectOneProvinceDropDown);
        Logger.logComment(String.format("Installation Type Selected as \"%s\")]", LocaleWeb.YourInfo.selectOneProvinceDropDown));
        //Clearing the Installation name input field
        Logger.logComment("Clearing the Installation name input field");
        clearTextBox(installationNameXpath, maxLength);
    }

    @Override
    public void clearInputAndDropdownFieldsOnExtraInfoAccordion() throws Exception {
        //Checking if the Extra info accordion is collapsed or not
        Logger.logComment("Checking if the Extra info accordion is collapsed or not");
        if(isElementExistsOnScreenBy(extraInfoAccordionCollapsedLoc)){
            scrollToElement(extraInfoAccordionCollapsedLoc);
            clickElement(extraInfoAccordionCollapsedLoc);
        } else {
            Logger.logComment("Extra info accordion is not collapsed");
            scrollToElement(siteCompartmentInputField);
        }
        //Clearing the Site compartent input field
        Logger.logComment("Clearing the Site Compartment Input filed");
        clearTextBox(siteCompartmentInputField, maxLength);
        //Clearing Building input field
        Logger.logComment("Clearing Building Input field");
        clearTextBox(buildingInputField, maxLength);
        //Clearing Floor input field
        Logger.logComment("Clearing Floor Input field");
        clearTextBox(floorInputField, maxLength);
    }

   @Override
    public void verifyGenericTopNotificationError() throws Exception {
        Logger.logComment("Verify Top Notification banner on Edit your information Step 1");
        scrollToElement(editYourInfoLabel);
        waitForElementToPresentAndDisplayed(topNotificationErrHeader, AutomationData.WAIT_TIME_30S);
        //Verifying the common text on the top notification banner
       accountSummary.verifyTextByLocatorAndExpectedText(topNotificationErrHeader,LocaleWeb.YourInfo.topNotificationHeader);
       accountSummary.verifyTextByLocatorAndExpectedText(topNotificationErrBody,LocaleWeb.YourInfo.topNotificationText);
    }

    @Override
    public void verifyTopNotificationErrorRepeatedOccupation() throws Exception{
        Logger.logComment("Verify Top Notification banner on Edit your information Step 1 - User enters Repeated Occupation");
        waitForElementToPresentAndDisplayed(topNotificationErr, AutomationData.WAIT_TIME_30S);
        accountSummary.verifyTextByLocatorAndExpectedText(topNotificationErr,LocaleWeb.YourInfo.occupationRepeatedTopNotificationError);
    }

    @Override
    public void verifyTopNotificationErrorProhibitedOccupation() throws Exception{
        Logger.logComment("Verify Top Notification banner on Edit your information Step 1 - User enters Prohibited Occupation");
        waitForElementToPresentAndDisplayed(topNotificationErr, AutomationData.WAIT_TIME_30S);
        accountSummary.verifyTextByLocatorAndExpectedText(topNotificationErr,LocaleWeb.YourInfo.occupationProhibitedTopNotificationError);
    }

    @Override
    public void verifyOccupationDetailProhibitedValueEnteredInLineError() throws Exception {
        Logger.logComment("Verify Edit your information Occupation Detail In LineError Step 1");
        waitForElementToPresentAndDisplayed(occupationDetailsXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors dropDown = new ElementInLineErrors(occupationDetailsXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.occupationDetailsProhibitedError));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.occupationDetailsProhibitedError));
        dropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyTopNotificationErrorSingleRepeatedOccupation() throws Exception{
        Logger.logComment("Verify Top Notification banner on Edit your information Step 1 - User enters Single Repeated Value Eg; Testaaaa");
        waitForElementToPresentAndDisplayed(topNotificationErr, AutomationData.WAIT_TIME_30S);
        accountSummary.verifyTextByLocatorAndExpectedText(topNotificationErr,LocaleWeb.YourInfo.occupationSingleRepeatedTopNotificationError);
    }

    @Override
    public void verifyOccupationDetailSingleRepeatedValueEnteredInLineError() throws Exception {
        Logger.logComment("Verify Edit your information Occupation Detail In LineError Step 1");
        waitForElementToPresentAndDisplayed(occupationDetailsXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors dropDown = new ElementInLineErrors(occupationDetailsXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.occupationSingleRepeatedCharacterError));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.occupationSingleRepeatedCharacterError));
        dropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void clickOnNoLeaveItButtonNonMatchingStatements() throws Exception{
        clickElementBy(nonMatchingStatementPageLeaveButtonLoc,10);
    }
}

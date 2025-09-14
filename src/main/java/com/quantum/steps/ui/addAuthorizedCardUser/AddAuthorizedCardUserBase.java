package com.quantum.steps.ui.addAuthorizedCardUser;

import com.quantum.interfaces.AddAuthorizedCardUserInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.*;
import org.apache.commons.lang3.StringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public abstract class AddAuthorizedCardUserBase extends PageObject_Base implements AddAuthorizedCardUserInterface {
    private static By takeOver = By.xpath("//*[@class='inline-takeover']");
    private Modal modal = new Modal(takeOver);
    private static ThreadLocal<String> userAddress = new ThreadLocal<>();
    private static ThreadLocal<HashMap<String, String>> userDiffAddress = new ThreadLocal<>();
    private static ThreadLocal<String> userDOB = new ThreadLocal<>();
    private static ThreadLocal<String> employmentStatus = new ThreadLocal<>();
    private static ThreadLocal<String> jobCategory = new ThreadLocal<>();
    private static ThreadLocal<String> jobTitle = new ThreadLocal<>();
    private static ThreadLocal<String> jobDescription = new ThreadLocal<>();
    private static ThreadLocal<String> userTitle = new ThreadLocal<>();
    private static By authorizedCardUserTitle = By.xpath("//*[contains(@id,'add-authorized-card-tile')]//*[contains(@class,'fdc-title1')]");
    private static By authorizedCardUserBody = By.xpath("//*[contains(@id,'add-authorized-card-tile')]//*[contains(@class,'fdc-body2')]");

    // initial View (page1)
    private static By initialPageTitle = By.id("add-authorized-user-step1-takeover-title");
    private static By requestPageTitle = By.id("add-authorized-user-step2-takeover-title");
    private static By confirmationPageTitle = By.id("add-authorized-user-step3-takeover-title");
    private static By stepLabel = By.id("add-authorized-user-step1-takeover-stepper-step-label");
    private static By stepName = By.id("add-authorized-user-step1-takeover-stepper-step-name");
    private static By step2Label = By.id("add-authorized-user-step2-takeover-stepper-step-label");
    private static By step2Name = By.id("add-authorized-user-step2-takeover-stepper-step-name");
    private static By step3Label = By.id("add-authorized-user-step3-takeover-stepper-step-label");
    private static By step3Name = By.id("add-authorized-user-step3-takeover-stepper-step-name");
    private static By step1FdcLine = By.id("add-authorized-user-step1-takeover-stepper-1-stepper-item");
    private static By step2FdcLine = By.id("add-authorized-user-step2-takeover-stepper-2-stepper-item");
    private static By step3FdcLine = By.id("add-authorized-user-step3-takeover-stepper-3-stepper-item");

    private static By takeoverSeparator = By.xpath(".//*[@class='takeover-header']/following-sibling::div[@class='takeover-separator']");
    private static By takeoverSeparatorBottom = By.xpath(".//*[@class='no-print ng-star-inserted']//div[@class='takeover-separator ng-star-inserted']");

    private static By ccLast4Digits = By.id("cc-add-authorized-user-step1-credit-card-last-4-digits");
    private static By ccStepDescription = By.id("cc-add-authorized-user-step1-desc");
    private static By address = By.xpath(".//*[@class='add-authorized-user--address--font']");
    private static By allFields = By.xpath(".//*[@class='add-authorized-user--address--font']/following-sibling::p");
    private static By ccAuthUserStep1Details = By.id("cc-add-authorized-user-step1-user-details");


    private static By titleDropDown = By.xpath(".//*[@id='add-authorized-user-step1title']");
    private static By selectTitleDropDown = By.xpath(".//*[@id='add-authorized-user-step1title']//select");
    private static By selectTitleDropDownLabel = By.xpath(".//*[@id='add-authorized-user-step1title']//label");
    private static By titleDropDownError = By.xpath(".//*fdc-inline-error//span");

    private static By firstNameLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.firstNameLabelTXT));
    private static By firstNameInput = By.xpath(".//following-sibling::div//input");
    private static By firstNameFDCInput = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.firstNameLabelTXT) + "/ancestor::fdc-input");
    private static By firstNameError = By.xpath(".//following-sibling::fdc-inline-error//span");

    private static By initialLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.initialLabelTXT));
    private static By initialInput = By.xpath(".//following-sibling::div//input");
    private static By initialFDCInput = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.initialLabelTXT) + "/ancestor::fdc-input");
    private static By initialInputError = By.xpath(".//*fdc-inline-error//span");

    private static By lastNameLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.lastNameLabelTXT));
    private static By lastNameFDCInput = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.lastNameLabelTXT) + "/ancestor::fdc-input");
    private static By lastNameInput = By.xpath(".//following-sibling::div//input");
    private static By lastNameError = By.xpath(".//following-sibling::fdc-inline-error//span");

    private static By dobLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.dobTXT));
    private static By dobFDCInput = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.dobTXT) + "/ancestor::fdc-date-picker");
    private static By dobInput = By.xpath(".//following-sibling::div//input");
    private static By dobButton = By.xpath("//button[@class='icon-button medium widget-trigger']");
    private static By dobError = By.xpath(".//following-sibling::fdc-inline-error//span");
    private static By dobHelper = By.xpath(".//following-sibling::fdc-inline-error/following-sibling::span");

    private static By homePhoneLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.homePhoneLabelTXT));
    private static By homePhoneFDCInput = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.homePhoneLabelTXT) + "/ancestor::fdc-input");
    private static By homePhoneInput = By.xpath(".//following-sibling::div//input");
    private static By homePhoneError = By.xpath(".//following-sibling::fdc-inline-error//span");

    private static By addressLabel = By.xpath("//span[@class='fdc-title1 ng-star-inserted']");

    private static By addressLabelHeads = By.xpath(String.format(".//div[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.addressLabelHeadsTXT));
    private static By addressLabelMessage = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.addressLabelMessageTXT));

    private static By sameAddress = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.sameAddressTXT));
    private static By diffAddress = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.diffAddressTXT));

    private static By whereDoTheyLive = By.xpath(".//*[@class='add-authorized-user--h2 pt-8p']");

    private static By streetNumberLabel = By.xpath(".//fdc-input[@formcontrolname='streetNumber']//div/label");
    private static By streetNumberFDCInput = By.xpath(".//fdc-input[@formcontrolname='streetNumber']");
    private static By streetNumberInput = By.xpath(".//div/div/input");
    private static By streetNumberError = By.xpath(".//fdc-inline-error//span");

    private static By apartmentNumberLabel = By.xpath(".//fdc-input[@formcontrolname='unitNumber']//div/label");
    private static By apartmentNumberFDCInput = By.xpath(".//fdc-input[@formcontrolname='unitNumber']");
    private static By apartmentNumberInput = By.xpath(".//following-sibling::div//input");
    private static By apartmentNumberError = By.xpath(".//fdc-inline-error//span");

    private static By streetNameLabel = By.xpath(".//fdc-input[@formcontrolname='streetName']//div/label");
    private static By streetNameFDCInput = By.xpath(".//fdc-input[@formcontrolname='streetName']");
    private static By streetNameInput = By.xpath(".//div/div/input");
    private static By streetNameError = By.xpath(".//fdc-inline-error//span");

    private static By cityLabel = By.xpath(".//fdc-input[@formcontrolname='city']//div/label");
    private static By cityFDCInput = By.xpath(".//fdc-input[@formcontrolname='city']");
    private static By cityInput = By.xpath(".//div/div/input");
    private static By cityError = By.xpath(".//fdc-inline-error//span");

    private static By provinceLabel = By.xpath(".//fdc-dropdown[@name='province']//div/label");
    private static By provinceDropDown = By.xpath(".//fdc-dropdown[@name='province']");
    private static By selectProvinceDropDown = By.xpath(".//fdc-dropdown[@name='province']//div/div/select");
    private static By provinceDropDownError = By.xpath(".//fdc-inline-error//span");

    private static By postalLabel = By.xpath(".//fdc-input[@formcontrolname='postalCode']//div/label");
    private static By postalFDCInput = By.xpath(".//fdc-input[@formcontrolname='postalCode']");
    private static By postalInput = By.xpath(".//div/div/input");
    private static By postalError = By.xpath(".//fdc-inline-error//span");

    private static By employmentInfo = By.xpath(".//div[@formgroupname='employmentInfo']//div/div/h2");

    private static By employmentStatusLabel = By.xpath(".//fdc-dropdown[@name='employmentStatus']//div/label");
    private static By employmentStatusDropDown = By.xpath(".//fdc-dropdown[@name='employmentStatus']");
    private static By selectEmploymentStatusDropDown = By.xpath(".//fdc-dropdown[@name='employmentStatus']//div/div/select");
    private static By employmentStatusDropDownError = By.xpath(".//fdc-inline-error//span");

    private static By jobCategoryLabel = By.xpath(".//fdc-dropdown[@formcontrolname='jobCategory']//div/label");
    private static By jobCategoryDropDown = By.xpath(".//fdc-dropdown[@formcontrolname='jobCategory']");
    private static By selectJobCategoryDropDown = By.xpath(".//fdc-dropdown[@formcontrolname='jobCategory']//div/div/select");
    private static By jobCategoryDropDownError = By.xpath(".//fdc-inline-error//span");

    private static By jobTitleLabel = By.xpath(".//fdc-dropdown[@formcontrolname='jobTitle']//div/label");
    private static By jobTitleDropDown = By.xpath(".//fdc-dropdown[@formcontrolname='jobTitle']");
    private static By selectJobTitleDropDown = By.xpath(".//fdc-dropdown[@formcontrolname='jobTitle']//div/div/select");
    private static By jobTitleDropDownError = By.xpath(".//fdc-inline-error//span");

    private static By roleLabel = By.xpath(".//fdc-input[@formcontrolname='occupationDescription']//div/label");
    private static By roleFDCInput = By.xpath(".//fdc-input[@formcontrolname='occupationDescription']");
    private static By roleInput = By.xpath(".//div/div/input");
    private static By roleError = By.xpath(".//fdc-inline-error//span");

    private static By termsLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.continuingTermsAndConditionsTXT));
    private static By termsIconTXT = By.xpath(".//fdc-link[@id='add-authorized-user-step1-terms-and-conditions-link']//a//span[@class='fdc-title2']");
    private static By termsIcon = By.xpath(".//fdc-link[@id='add-authorized-user-step1-terms-and-conditions-link']//a//span[@class='icon medium external-link icon-link-end blue ng-star-inserted']");

    // request page
    private static By step2TitleDescription = By.xpath(".//*[@class='fdc-body1 bold']");
    private static By step2TitleLast4Digits = By.xpath(".//*[@class='mt-40p fdc-body1']");
    private static By step2AddressMessage = By.xpath(".//*[@class='mt-32p fdc-body1 bold']");
    private static By step2Address = By.xpath(".//*[@class='mt-8p fdc-body1']");
    private static By step2AuthUserDetailsMessage = By.xpath(".//*[@class='mt-24p fdc-body1 bold']");

    private static By step3TitleLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.reqConfPageTitleTXT));
    private static By step3TitleValue = By.xpath(String.format(".//div[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.reqConfPageTitleTXT) + "//following-sibling::div");

    private static By step3NameLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.reqConfPageNameTXT));
    private static By step3NameValue = By.xpath(String.format(".//div[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.reqConfPageNameTXT) + "//following-sibling::div");

    private static By step3DobLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.reqConfDOBTXT));
    private static By step3DobValue = By.xpath(String.format(".//div[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.reqConfDOBTXT) + "//following-sibling::div");

    private static By step3PhoneLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.confPhoneTXT));
    private static By step3PhoneValue = By.xpath(String.format(".//div[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.confPhoneTXT) + "//following-sibling::div");

    private static By step3AddressLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.confAddressTXT));
    private static By step3AddressValue = By.xpath(String.format(".//div[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.confAddressTXT) + "//following-sibling::div");

    private static By step3EmploymentLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.confEmploymentTXT));
    private static By step3EmploymentValue = By.xpath(String.format(".//div[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.confEmploymentTXT) + "//following-sibling::div");

    private static By step3JobCategoryLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.jobCategoryLabelTXT));
    private static By step3JobCategoryValue = By.xpath(String.format(".//div[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.jobCategoryLabelTXT) + "//following-sibling::div");

    private static By step3JobTitleLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.reqConfJobTitleTXT));
    private static By step3JobTitleValue = By.xpath(String.format(".//div[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.reqConfJobTitleTXT) + "//following-sibling::div");

    private static By step3JobDescriptionLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.reqConfJobDescriptionTXT));
    private static By step3JobDescriptionValue = By.xpath(String.format(".//div[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.reqConfJobDescriptionTXT) + "//following-sibling::div");

    // confirmation page
    private static By step3TitleDescription = By.xpath(".//*[@class='fdc-heading1 light']");
    private static By step3PrintIcon = By.xpath(".//*[@class='icon medium printer blue ng-star-inserted']//following-sibling::span");
    private static By step3AuthUserReceiveMessage = By.xpath(".//*[@class='fdc-title2 mt-32p']");
    private static By step3Reference = By.xpath(".//*[@class='fdc-body2 granite mt-8p']");
    private static By step3TitleLast4Digits = By.xpath(".//*[@class='mt-32p fdc-body1']");
    private static By step3AddressMessage = By.xpath(".//*[@class='mt-32p fdc-body1 bold']");
    private static By step3Address = By.xpath(".//*[@class='mt-8p fdc-body1']");
    private static By step3DetailsMessage = By.xpath(".//*[@class='mt-24p fdc-body1 bold']");


    private static By step2TitleLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.reqConfPageTitleTXT));
    private static By step2TitleValue = By.xpath(String.format(".//div[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.reqConfPageTitleTXT) + "//following-sibling::div");

    private static By step2NameLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.reqConfPageNameTXT));
    private static By step2NameValue = By.xpath(String.format(".//div[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.reqConfPageNameTXT) + "//following-sibling::div");

    private static By step2DobLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.reqConfDOBTXT));
    private static By step2DobValue = By.xpath(String.format(".//div[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.reqConfDOBTXT) + "//following-sibling::div");

    private static By step2PhoneLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.reqPhoneTXT));
    private static By step2PhoneValue = By.xpath(String.format(".//div[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.reqPhoneTXT) + "//following-sibling::div");

    private static By step2AddressLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.reqAddressTXT));
    private static By step2AddressValue = By.xpath(String.format(".//div[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.reqAddressTXT) + "//following-sibling::div");

    private static By step2EmploymentLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.reqEmploymentTXT));
    private static By step2EmploymentValue = By.xpath(String.format(".//div[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.reqEmploymentTXT) + "//following-sibling::div");

    private static By step2JobCategoryLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.jobCategoryLabelTXT));
    private static By step2JobCategoryValue = By.xpath(String.format(".//div[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.jobCategoryLabelTXT) + "//following-sibling::div");

    private static By step2JobTitleLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.reqConfJobTitleTXT));
    private static By step2JobTitleValue = By.xpath(String.format(".//div[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.reqConfJobTitleTXT) + "//following-sibling::div");

    private static By step2JobDescriptionLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.reqConfJobDescriptionTXT));
    private static By step2JobDescriptionValue = By.xpath(String.format(".//div[contains(text(),'%s')]",
            LocaleWeb.AddAuthorizedCardUser.reqConfJobDescriptionTXT) + "//following-sibling::div");

    private static By addAuthUserLink = By.id("account-details-add-authorized-user-text");

    private static By cancelBtn = By.id("add-authorized-user-step1-takeover-bottom-link-text");
    private static By continueBtn = By.id("add-authorized-user-step1-takeover-primary-button-text");
    private static By step2CancelBtn = By.id("add-authorized-user-step2-takeover-bottom-link-text");
    private static By step2ConfirmBtn = By.id("add-authorized-user-step2-takeover-primary-button-text");
    private static By editBtn = By.id("add-authorized-user-step2takeover-secondary-button-text");
    private static By gotItBtn = By.id("add-authorized-user-step3-takeover-primary-button-text");

    private static By bannerAddAuthUser = By.xpath("//fdc-overlay");
    private static By bannerAddAuthUserHeader = By.id("add-authorized-user-step1-takeover-banner-banner-header");
    private static By bannerAddAuthUserProgress = By.xpath(".//*[@id='add-authorized-user-step1-takeover-banner-banner-header']//following-sibling::p");
    private static By bannerAddAuthUserBtnLeave = By.xpath(".//*[@id='add-authorized-user-step1-takeover-banner-primary-button']//following-sibling::span");
    private static By bannerAddAuthUserBtnStay = By.xpath(".//*[@id='add-authorized-user-step1-takeover-banner-secondary-button']//following-sibling::span");


    public static String getUserAddress() {
        return userAddress.get();
    }

    public static void setUserAddress(String addressValue) {
        Logger.logComment(String.format("Address set to: %s", addressValue));
        userAddress.set(addressValue);
    }

    public static HashMap<String, String> getUserDiffAddress() {
        return userDiffAddress.get();
    }

    public static void setUserDiffAddress(HashMap<String, String> diffAddressValue) {
        Logger.logComment(String.format("Diff Address set %s:", diffAddressValue.toString()));
        userDiffAddress.set(diffAddressValue);
    }

    public static String getUserDOB() {
        return userDOB.get();
    }

    public static void setUserDOB(String userDOBString) {
        Logger.logComment(String.format("User DOB is set to: %s", userDOBString));
        userDOB.set(userDOBString);
    }

    public static String getEmploymentStatus() {
        return employmentStatus.get();
    }

    public static void setEmploymentStatus(String employmentInfoValue) {
        employmentStatus.set(employmentInfoValue);
    }

    public static String getJobCategory() {
        return jobCategory.get();
    }

    public static void setJobCategory(String jobCategoryValue) {
        jobCategory.set(jobCategoryValue);
    }

    public static String getJobTitle() {
        return jobTitle.get();
    }

    public static void setJobTitle(String jobTitleValue) {
        jobTitle.set(jobTitleValue);
    }

    public static String getJobDescription() {
        return jobDescription.get();
    }

    public static void setJobDescription(String jobDescriptionValue) {
        jobDescription.set(jobDescriptionValue);
    }

    public static String getUserTitle() {
        return userTitle.get();
    }

    public static void setUserTitle(String titleValue) {
        userTitle.set(titleValue);
    }

    private String getAddressFromCustomerInfo(HashMap<String, String> addressProvided) {
        StringBuilder address = new StringBuilder();
        address
                .append(addressProvided.get(AutomationData.ProfileCustomerAddress.streetNumber))
                .append(" ")
                .append(addressProvided.get(AutomationData.ProfileCustomerAddress.streetName))
                .append(", ")
                .append(addressProvided.get(AutomationData.ProfileCustomerAddress.apartmentSuiteNumber))
                .append("\n")
                .append(addressProvided.get(AutomationData.ProfileCustomerAddress.city))
                .append(", ")
                .append(addressProvided.get(AutomationData.ProfileCustomerAddress.province))
                .append(" ")
                .append(addressProvided.get(AutomationData.ProfileCustomerAddress.postal));
        return address.toString();
    }

    private String getNameFromCustomerInfo(HashMap<String, String> addressProvided) {
        StringBuilder name = new StringBuilder();
        name
                .append(addressProvided.get(AutomationData.ProfileCustomerAddress.firstName))
                .append(" ")
                .append(addressProvided.get(AutomationData.ProfileCustomerAddress.initial))
                .append(" ")
                .append(addressProvided.get(AutomationData.ProfileCustomerAddress.lastName));
        return name.toString();
    }

    private String getPhoneFromCustomerInfo(HashMap<String, String> addressProvided) {
        StringBuilder phone = new StringBuilder();
        phone
                .append(addressProvided.get(AutomationData.ProfileCustomerAddress.homePhone));
        String phoneFormatted = String.format("(%s)%s-%s", phone.substring(0, 3), phone.substring(3, 6), phone.substring(6, 10));
        return phoneFormatted;
    }

    private String getDateFromDOBInput(String dateProvided) {
        StringBuilder dob = new StringBuilder();
        String dateArray[] = dateProvided.split(" ");
        if (LocaleWeb.isEnglish()) {
            if (dateArray[1].length() < 3) {
                dateArray[1] = "0" + dateArray[1];
            }
        } else {
            if (dateArray[0].length() < 2) {
                dateArray[0] = "0" + dateArray[0];
            }
        }
        dob
                .append(dateArray[0])
                .append(" ")
                .append(dateArray[1])
                .append(" ")
                .append(dateArray[2]);

        return dob.toString();
    }

    @Override
    public void clickOnCreditCardAccount() throws Exception {
        LeftRail lr = new LeftRail(GlobalsWeb.leftRail, GlobalsWeb.leftRailGroup, GlobalsWeb.leftRailItems,
                GlobalsWeb.showLessDropDown, GlobalsWeb.showMoreDropDown);
        String addAuthorizedUserCard = AutomationData.getLinkedCardNumberToClick();
        lr.clickLeftItemByText(AutomationData.WAIT_TIME_20S, getLast4Characters(addAuthorizedUserCard));
    }

    @Override
    public void clickAndVerifyAddAuthorizedUser() throws Exception {
        WebElement authorizedCardTitle = findElementByAndTime(authorizedCardUserTitle, AutomationData.WAIT_TIME_90S);
        WebElement authorizedCardBody = findElementByAndTime(authorizedCardUserBody, AutomationData.WAIT_TIME_90S);
        verifyInnerText(authorizedCardTitle, LocaleWeb.AddAuthorizedCardUser.authorizedCardUserTitleTXT, true);
        verifyInnerText(authorizedCardBody, LocaleWeb.AddAuthorizedCardUser.authorizedCardUserBodyTXT, true);
        authorizedCardTitle.click();
    }

    @Override
    public void verifyAddAuthorizedUser() throws Exception {
        //verify header and step details
        String addAuthorizedUserCard = AutomationData.getLinkedCardNumberToClick();
        WebElement authUserInitialPageTitle = modal.getElementFromModal(initialPageTitle, AutomationData.WAIT_TIME_3S);
        WebElement authUserStepLabelInitialView = modal.getElementFromModal(stepLabel, AutomationData.WAIT_TIME_3S);
        WebElement authUserStepNameInitialView = modal.getElementFromModal(stepName, AutomationData.WAIT_TIME_3S);
        WebElement authUserStep1FdcLineInitialView = modal.getElementFromModal(step1FdcLine, AutomationData.WAIT_TIME_3S);
        WebElement authUserStep1TakeoverSeparatorInitialView = modal.getElementFromModal(takeoverSeparator, AutomationData.WAIT_TIME_3S);

        verifyInnerText(authUserInitialPageTitle, LocaleWeb.AddAuthorizedCardUser.initialPageTitleTXT, true);
        verifyInnerText(authUserStepLabelInitialView, LocaleWeb.AddAuthorizedCardUser.step1LabelTXT, true);
        verifyInnerText(authUserStepNameInitialView, LocaleWeb.AddAuthorizedCardUser.step1NameTXT, true);
        String classFdcLineStep1 = authUserStep1FdcLineInitialView.getAttribute("class");
        assertTrue(classFdcLineStep1.contains("progress complete"), " Assert if underLine for step 1 is highlighted " + classFdcLineStep1);
        assertTrue(authUserStep1TakeoverSeparatorInitialView instanceof WebElement);

        //verify info before authorized user details
        WebElement authUserCardPageView = modal.getElementFromModal(ccLast4Digits, AutomationData.WAIT_TIME_3S);
        WebElement authUserCardDetailsPageView = modal.getElementFromModal(ccStepDescription, AutomationData.WAIT_TIME_3S);
        WebElement authUserAddressInitialPageView = modal.getElementFromModal(address, AutomationData.WAIT_TIME_3S);
        WebElement authUserAllFieldsInitialPageView = modal.getElementFromModal(allFields, AutomationData.WAIT_TIME_3S);
        WebElement authUserDetailsInitialPageView = modal.getElementFromModal(ccAuthUserStep1Details, AutomationData.WAIT_TIME_3S);

        verifyInnerText(authUserCardPageView, LocaleWeb.AddAuthorizedCardUser.ccLast4DigitsTXT +
                getLast4Characters(addAuthorizedUserCard), true);
        verifyInnerText(authUserCardDetailsPageView, LocaleWeb.AddAuthorizedCardUser.ccStepDescriptionTXT, true);
        verifyElementAttributeTextAlphanumeric(authUserAddressInitialPageView, "innerText", getUserAddress(), true);
        verifyInnerText(authUserAllFieldsInitialPageView, LocaleWeb.AddAuthorizedCardUser.allFieldsTXT, true);
        verifyInnerText(authUserDetailsInitialPageView, LocaleWeb.AddAuthorizedCardUser.ccAuthUserStep1DetailsTXT, true);

        //verify fields info
        // user title
        WebElement authUserTitleLabel = modal.getElementFromModal(selectTitleDropDownLabel, AutomationData.WAIT_TIME_3S);
        List<String> dropDownValues = common.getDropDownValues(new ByChained(takeOver, selectTitleDropDown), AutomationData.WAIT_TIME_3S);
        String selectedValueTitle = common.getSelectedDropDownValue(new ByChained(takeOver, selectTitleDropDown), AutomationData.WAIT_TIME_3S);

        verifyInnerText(authUserTitleLabel, LocaleWeb.AddAuthorizedCardUser.selectTitleDropDownLabelTXT, true);
        assertThat(dropDownValues, is(equalTo(Arrays.asList(LocaleWeb.AddAuthorizedCardUser.selectTitleDropDownValues))));
        assertThat(selectedValueTitle, is(equalTo(LocaleWeb.AddAuthorizedCardUser.selectTitleDropDownDefault)));

        // first Name
        WebElement firstNameLabelElement = modal.getElementFromModal(firstNameLabel, AutomationData.WAIT_TIME_3S);
        verifyInnerText(firstNameLabelElement, LocaleWeb.AddAuthorizedCardUser.firstNameLabelTXT, true);

        // initial
        WebElement initialLabelElement = modal.getElementFromModal(initialLabel, AutomationData.WAIT_TIME_3S);
        verifyInnerText(initialLabelElement, LocaleWeb.AddAuthorizedCardUser.initialLabelTXT, true);

        // last Name
        WebElement lastNameLabelElement = modal.getElementFromModal(lastNameLabel, AutomationData.WAIT_TIME_3S);
        verifyInnerText(lastNameLabelElement, LocaleWeb.AddAuthorizedCardUser.lastNameLabelTXT, true);

        // dob
        WebElement dobElement = modal.getElementFromModal(dobLabel, AutomationData.WAIT_TIME_3S);
        verifyInnerText(dobElement, LocaleWeb.AddAuthorizedCardUser.dobTXT, true);

        // home phone
        WebElement homePhoneElement = modal.getElementFromModal(homePhoneLabel, AutomationData.WAIT_TIME_3S);
        verifyInnerText(homePhoneElement, LocaleWeb.AddAuthorizedCardUser.homePhoneLabelTXT, true);

        // address
        WebElement addressElement = modal.getElementFromModal(addressLabel, AutomationData.WAIT_TIME_3S);
        verifyInnerText(addressElement, LocaleWeb.AddAuthorizedCardUser.addressLabelTXT, true);

        // address HeadsUp
        WebElement addressHeadsUpElement = modal.getElementFromModal(addressLabelHeads, AutomationData.WAIT_TIME_3S);
        verifyInnerText(addressHeadsUpElement, LocaleWeb.AddAuthorizedCardUser.addressLabelHeadsTXT, true);

        // address HeadsUp Message
        WebElement addressHeadsUpMessageElement = modal.getElementFromModal(addressLabelMessage, AutomationData.WAIT_TIME_3S);
        verifyInnerText(addressHeadsUpMessageElement, LocaleWeb.AddAuthorizedCardUser.addressLabelMessageTXT, true);

        // sameAddress
        WebElement sameAddressElement = modal.getElementFromModal(sameAddress, AutomationData.WAIT_TIME_3S);
        verifyInnerText(sameAddressElement, LocaleWeb.AddAuthorizedCardUser.sameAddressTXT, true);

        // diffAddress
        WebElement diffAddressElement = modal.getElementFromModal(diffAddress, AutomationData.WAIT_TIME_3S);
        verifyInnerText(diffAddressElement, LocaleWeb.AddAuthorizedCardUser.diffAddressTXT, true);
        // select diff address to reveal all other fields
        diffAddressElement.click();

        // whereDoTheyLive
        WebElement whereDoTheyLiveElement = modal.getElementFromModal(whereDoTheyLive, AutomationData.WAIT_TIME_3S);
        verifyInnerText(whereDoTheyLiveElement, LocaleWeb.AddAuthorizedCardUser.whereDoTheyLiveTXT, true);

        // streetNumber
        WebElement streetNumberElement = modal.getElementFromModal(streetNumberLabel, AutomationData.WAIT_TIME_3S);
        verifyInnerText(streetNumberElement, LocaleWeb.AddAuthorizedCardUser.streetNumberLabelTXT, true);

        // apartmentNumber
        WebElement apartmentNumberElement = modal.getElementFromModal(apartmentNumberLabel, AutomationData.WAIT_TIME_3S);
        verifyInnerText(apartmentNumberElement, LocaleWeb.AddAuthorizedCardUser.apartmentNumberLabelTXT, true);

        // streetName
        WebElement streetNameElement = modal.getElementFromModal(streetNameLabel, AutomationData.WAIT_TIME_3S);
        verifyInnerText(streetNameElement, LocaleWeb.AddAuthorizedCardUser.streetNameLabelTXT, true);

        // city
        WebElement cityElement = modal.getElementFromModal(cityLabel, AutomationData.WAIT_TIME_3S);
        verifyInnerText(cityElement, LocaleWeb.AddAuthorizedCardUser.cityLabelTXT, true);

        // province
        WebElement provinceLabelElement = modal.getElementFromModal(provinceLabel, AutomationData.WAIT_TIME_3S);
        List<String> provinceDropDownValues = common.getDropDownValues(new ByChained(takeOver, selectProvinceDropDown), AutomationData.WAIT_TIME_3S);
        String provinceDropDownSelectedValue = common.getSelectedDropDownValue(new ByChained(takeOver, selectProvinceDropDown), AutomationData.WAIT_TIME_3S);

        verifyInnerText(provinceLabelElement, LocaleWeb.AddAuthorizedCardUser.provinceLabelTXT, true);
        assertThat(provinceDropDownValues, is(equalTo(Arrays.asList(LocaleWeb.AddAuthorizedCardUser.provinceDropDownValues))));
        assertThat(provinceDropDownSelectedValue, is(equalTo(LocaleWeb.AddAuthorizedCardUser.provinceDropDefault)));

        // postalCode
        WebElement postalCodeElement = modal.getElementFromModal(postalLabel, AutomationData.WAIT_TIME_3S);
        verifyInnerText(postalCodeElement, LocaleWeb.AddAuthorizedCardUser.postalLabelTXT, true);

        // employmentInfo
        WebElement employmentInfoElement = modal.getElementFromModal(employmentInfo, AutomationData.WAIT_TIME_3S);
        verifyInnerText(employmentInfoElement, LocaleWeb.AddAuthorizedCardUser.employmentInfoTXT, true);

        // employmentStatus
        WebElement employmentStatusElement = modal.getElementFromModal(employmentStatusLabel, AutomationData.WAIT_TIME_3S);
        List<String> employmentStatusDropDownValues = common.getDropDownValues(new ByChained(takeOver, selectEmploymentStatusDropDown), AutomationData.WAIT_TIME_3S);
        String employmentStatusDropDownSelectedValue = common.getSelectedDropDownValue(new ByChained(takeOver, selectEmploymentStatusDropDown), AutomationData.WAIT_TIME_3S);

        verifyInnerText(employmentStatusElement, LocaleWeb.AddAuthorizedCardUser.employmentStatusTXT, true);
        assertThat(employmentStatusDropDownValues, is(equalTo(Arrays.asList(LocaleWeb.AddAuthorizedCardUser.employmentStatusDropDownValues))));
        assertThat(employmentStatusDropDownSelectedValue, is(equalTo(LocaleWeb.AddAuthorizedCardUser.employmentStatusDropDownDefault)));

        // jobCategory
        WebElement jobCategoryElement = modal.getElementFromModal(jobCategoryLabel, AutomationData.WAIT_TIME_3S);
        List<String> jobCategoryDropDownValues = common.getDropDownValues(new ByChained(takeOver, selectJobCategoryDropDown), AutomationData.WAIT_TIME_3S);
        String jobCategoryDropDownSelectedValue = common.getSelectedDropDownValue(new ByChained(takeOver, selectJobCategoryDropDown), AutomationData.WAIT_TIME_3S);

        verifyInnerText(jobCategoryElement, LocaleWeb.AddAuthorizedCardUser.jobCategoryLabelTXT, true);
        assertTrue(jobCategoryDropDownValues.containsAll(Arrays.asList(LocaleWeb.AddAuthorizedCardUser.jobCategoryDropDownValues)));
        assertThat(jobCategoryDropDownValues.size(), is(equalTo(Arrays.asList(LocaleWeb.AddAuthorizedCardUser.jobCategoryDropDownValues).size())));
        assertThat(jobCategoryDropDownSelectedValue, is(equalTo(LocaleWeb.AddAuthorizedCardUser.jobCategoryDropDownDefault)));


        // terms and conditions
        WebElement termsElement = modal.getElementFromModal(termsLabel, AutomationData.WAIT_TIME_3S);
        verifyInnerText(termsElement, LocaleWeb.AddAuthorizedCardUser.continuingTermsAndConditionsTXT, true);

        WebElement conditionsElement = modal.getElementFromModal(termsIconTXT, AutomationData.WAIT_TIME_3S);
        verifyInnerText(conditionsElement, LocaleWeb.AddAuthorizedCardUser.iconTermsAndConditionsTXT, true);

//        WebElement conditionsElementIcon = modal.getElementFromModal(termsIcon, AutomationData.WAIT_TIME_3S);
//        assertTrue(conditionsElementIcon instanceof WebElement);

        // takeover bottom
        WebElement authUserStep1TakeoverSeparatorInitialViewBottom = modal.findElementByAndTime(takeoverSeparatorBottom, AutomationData.WAIT_TIME_3S);
        assertTrue(authUserStep1TakeoverSeparatorInitialViewBottom instanceof WebElement);

        // buttons
        WebElement cancelButton = modal.getElementFromModal(cancelBtn, AutomationData.WAIT_TIME_3S);
        verifyInnerText(cancelButton, LocaleWeb.AddAuthorizedCardUser.cancelBtnTXT, true);

        WebElement continueButton = modal.getElementFromModal(continueBtn, AutomationData.WAIT_TIME_3S);
        verifyInnerText(continueButton, LocaleWeb.AddAuthorizedCardUser.continueBtnTXT, true);

    }

    @Override
    public void verifyUserIsInAddAuthorizedUserPage() throws Exception {
        //verify header and step details
        WebElement authUserInitialPageTitle = modal.getElementFromModal(initialPageTitle, AutomationData.WAIT_TIME_3S);
        verifyInnerText(authUserInitialPageTitle, LocaleWeb.AddAuthorizedCardUser.initialPageTitleTXT, true);
    }

    @Override
    public void clickContinueButtonAddAuthorizedUserPage() throws Exception {
        WebElement continueButton = modal.getElementFromModal(continueBtn, AutomationData.WAIT_TIME_3S);
        continueButton.click();
    }

    @Override
    public void validateInlineErrorsForUIFieldsAddAuthorizedUser() throws Exception {
        List<String> frCharactersList = new ArrayList<>();
        Collections.addAll(frCharactersList, LocaleWeb.AddAuthorizedCardUser.notPermittedFRCharacters);

        // Title (optional)
        ElementInLineErrors errorElement = new ElementInLineErrors(titleDropDown);
        errorElement.assertInLineErrors(titleDropDownError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");

        // first name
        scrollToElement(firstNameFDCInput);
        errorElement = new ElementInLineErrors(firstNameFDCInput);
        errorElement.assertInLineErrors(firstNameError, 1,
                Arrays.asList(LocaleWeb.AddAuthorizedCardUser.firstNameError), AutomationData.WAIT_TIME_3S,
                LocaleWeb.AddAuthorizedCardUser.firstNameError);

        errorElement.assertInLineErrorsFRCharacters(firstNameError, 1,
                Arrays.asList(LocaleWeb.AddAuthorizedCardUser.firstNameErrorFRChars), AutomationData.WAIT_TIME_3S,
                LocaleWeb.AddAuthorizedCardUser.firstNameErrorFRChars, frCharactersList, firstNameInput);

        errorElement.sendTextToInput(firstNameInput, "/", AutomationData.WAIT_TIME_3S);
        errorElement.assertInLineErrors(firstNameError, 1,
                Arrays.asList(LocaleWeb.AddAuthorizedCardUser.firstNameErrorOnlyChars), AutomationData.WAIT_TIME_3S,
                LocaleWeb.AddAuthorizedCardUser.firstNameErrorOnlyChars);
        errorElement.wipeOutText(firstNameInput, AutomationData.WAIT_TIME_3S);

        //Initial (optional)
        errorElement = new ElementInLineErrors(initialFDCInput);
        errorElement.assertInLineErrors(initialInputError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");

        // last name
        errorElement = new ElementInLineErrors(lastNameFDCInput);
        errorElement.assertInLineErrors(lastNameError, 1,
                Arrays.asList(LocaleWeb.AddAuthorizedCardUser.lastNameError), AutomationData.WAIT_TIME_3S,
                LocaleWeb.AddAuthorizedCardUser.lastNameError);

        errorElement.assertInLineErrorsFRCharacters(lastNameError, 1,
                Arrays.asList(LocaleWeb.AddAuthorizedCardUser.lastNameErrorFRChars), AutomationData.WAIT_TIME_3S,
                LocaleWeb.AddAuthorizedCardUser.lastNameErrorFRChars, frCharactersList, lastNameInput);

        errorElement.sendTextToInput(lastNameInput, "\\", AutomationData.WAIT_TIME_3S);
        errorElement.assertInLineErrors(lastNameError, 1,
                Arrays.asList(LocaleWeb.AddAuthorizedCardUser.lastNameErrorOnlyChars), AutomationData.WAIT_TIME_3S,
                LocaleWeb.AddAuthorizedCardUser.lastNameErrorOnlyChars);
        errorElement.wipeOutText(lastNameInput, AutomationData.WAIT_TIME_3S);

        // dob
        errorElement = new ElementInLineErrors(dobFDCInput);
        errorElement.assertInLineErrors(dobError, 1,
                Arrays.asList(LocaleWeb.AddAuthorizedCardUser.dobError), AutomationData.WAIT_TIME_3S,
                LocaleWeb.AddAuthorizedCardUser.dobError);

        errorElement.assertInLineErrors(dobHelper, 1,
                Arrays.asList(LocaleWeb.AddAuthorizedCardUser.dobHelperTXT), AutomationData.WAIT_TIME_3S,
                LocaleWeb.AddAuthorizedCardUser.dobHelperTXT);

        LocalDate ldtNow = LocalDate.now();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("MM/dd/YYYY");
        if (LocaleWeb.isFrench()) {
            dtf = DateTimeFormatter.ofPattern("dd/MM/YYYY");
        }
        String dataToEnter = common.getFormattedDateFromLocalDate(ldtNow.minusYears(10), dtf);
        errorElement.wipeOutText(dobInput, AutomationData.WAIT_TIME_3S);
        errorElement.sendTextToInput(dobInput, dataToEnter, AutomationData.WAIT_TIME_3S);
        errorElement.sendTab(dobInput, AutomationData.WAIT_TIME_3S);
        errorElement.assertInLineErrors(dobError, 1,
                Arrays.asList(LocaleWeb.AddAuthorizedCardUser.dobError13Chars), AutomationData.WAIT_TIME_3S,
                LocaleWeb.AddAuthorizedCardUser.dobError13Chars);

        dataToEnter = common.getFormattedDateFromLocalDate(ldtNow.minusYears(101), dtf);
        errorElement.wipeOutText(dobInput, AutomationData.WAIT_TIME_3S);
        errorElement.sendTextToInput(dobInput, dataToEnter, AutomationData.WAIT_TIME_3S);
        errorElement.sendTab(dobInput, AutomationData.WAIT_TIME_3S);
        errorElement.assertInLineErrors(dobError, 1,
                Arrays.asList(LocaleWeb.AddAuthorizedCardUser.dobError100Chars), AutomationData.WAIT_TIME_3S,
                LocaleWeb.AddAuthorizedCardUser.dobError100Chars);

        // home phone
        errorElement = new ElementInLineErrors(homePhoneFDCInput);
        errorElement.assertInLineErrors(homePhoneError, 1,
                Arrays.asList(LocaleWeb.AddAuthorizedCardUser.homePhoneError), AutomationData.WAIT_TIME_3S,
                LocaleWeb.AddAuthorizedCardUser.homePhoneError);

        dataToEnter = "phone";
        errorElement.sendTextToInput(homePhoneInput, dataToEnter, AutomationData.WAIT_TIME_3S);
        errorElement.assertInLineErrors(homePhoneError, 1,
                Arrays.asList(LocaleWeb.AddAuthorizedCardUser.homePhoneErrorOnlyDigits), AutomationData.WAIT_TIME_3S,
                LocaleWeb.AddAuthorizedCardUser.homePhoneErrorOnlyDigits);

        dataToEnter = "1111";
        errorElement.wipeOutText(homePhoneInput, AutomationData.WAIT_TIME_3S);
        errorElement.sendTextToInput(homePhoneInput, dataToEnter, AutomationData.WAIT_TIME_3S);
        errorElement.assertInLineErrors(homePhoneError, 1,
                Arrays.asList(LocaleWeb.AddAuthorizedCardUser.homePhoneError10Digits), AutomationData.WAIT_TIME_3S,
                LocaleWeb.AddAuthorizedCardUser.homePhoneError10Digits);
        errorElement.wipeOutText(homePhoneInput, AutomationData.WAIT_TIME_3S);

        // street Number
        errorElement = new ElementInLineErrors(streetNumberFDCInput);
        scrollToElement(new ByChained(takeOver, streetNumberError));
        errorElement.assertInLineErrors(streetNumberError, 1,
                Arrays.asList(LocaleWeb.AddAuthorizedCardUser.streetNumberError), AutomationData.WAIT_TIME_3S,
                LocaleWeb.AddAuthorizedCardUser.streetNumberError);

        errorElement.assertInLineErrorsFRCharacters(streetNumberError, 1,
                Arrays.asList(LocaleWeb.AddAuthorizedCardUser.streetNumberErrorFRChars), AutomationData.WAIT_TIME_3S,
                LocaleWeb.AddAuthorizedCardUser.streetNumberErrorFRChars, frCharactersList, streetNumberInput);

        errorElement.sendTextToInput(streetNumberInput, "\\", AutomationData.WAIT_TIME_3S);
        errorElement.assertInLineErrors(streetNumberError, 1,
                Arrays.asList(LocaleWeb.AddAuthorizedCardUser.streetNumberErrorOnlyChars), AutomationData.WAIT_TIME_3S,
                LocaleWeb.AddAuthorizedCardUser.streetNumberErrorOnlyChars);
        errorElement.wipeOutText(streetNumberInput, AutomationData.WAIT_TIME_3S);

        // Apartment number
        errorElement = new ElementInLineErrors(apartmentNumberFDCInput);
        errorElement.assertInLineErrors(apartmentNumberError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");

        // street Name
        errorElement = new ElementInLineErrors(streetNameFDCInput);
        errorElement.assertInLineErrors(streetNameError, 1,
                Arrays.asList(LocaleWeb.AddAuthorizedCardUser.streetNameError), AutomationData.WAIT_TIME_3S,
                LocaleWeb.AddAuthorizedCardUser.streetNameError);

        errorElement.assertInLineErrorsFRCharacters(streetNameError, 1,
                Arrays.asList(LocaleWeb.AddAuthorizedCardUser.streetNameErrorFRChars), AutomationData.WAIT_TIME_3S,
                LocaleWeb.AddAuthorizedCardUser.streetNameErrorFRChars, frCharactersList, streetNumberInput);

        errorElement.sendTextToInput(streetNameInput, "\\", AutomationData.WAIT_TIME_3S);
        errorElement.assertInLineErrors(streetNameError, 1,
                Arrays.asList(LocaleWeb.AddAuthorizedCardUser.streetNameErrorOnlyChars), AutomationData.WAIT_TIME_3S,
                LocaleWeb.AddAuthorizedCardUser.streetNameErrorOnlyChars);
        errorElement.wipeOutText(streetNameInput, AutomationData.WAIT_TIME_3S);

        // city
        errorElement = new ElementInLineErrors(cityFDCInput);
        errorElement.assertInLineErrors(cityError, 1,
                Arrays.asList(LocaleWeb.AddAuthorizedCardUser.cityError), AutomationData.WAIT_TIME_3S,
                LocaleWeb.AddAuthorizedCardUser.cityError);

        errorElement.assertInLineErrorsFRCharacters(cityError, 1,
                Arrays.asList(LocaleWeb.AddAuthorizedCardUser.cityErrorFRChars), AutomationData.WAIT_TIME_3S,
                LocaleWeb.AddAuthorizedCardUser.cityErrorFRChars, frCharactersList, cityInput);

        errorElement.sendTextToInput(cityInput, "\\", AutomationData.WAIT_TIME_3S);
        errorElement.assertInLineErrors(cityError, 1,
                Arrays.asList(LocaleWeb.AddAuthorizedCardUser.cityErrorOnlyChars), AutomationData.WAIT_TIME_3S,
                LocaleWeb.AddAuthorizedCardUser.cityErrorOnlyChars);
        errorElement.wipeOutText(cityInput, AutomationData.WAIT_TIME_3S);

        // Province
        errorElement = new ElementInLineErrors(provinceDropDown);
        errorElement.assertInLineErrors(provinceDropDownError, 1,
                Arrays.asList(LocaleWeb.AddAuthorizedCardUser.provinceError), AutomationData.WAIT_TIME_3S,
                LocaleWeb.AddAuthorizedCardUser.provinceError);

        // postal code
        errorElement = new ElementInLineErrors(postalFDCInput);
        errorElement.assertInLineErrors(postalError, 1,
                Arrays.asList(LocaleWeb.AddAuthorizedCardUser.postalError), AutomationData.WAIT_TIME_3S,
                LocaleWeb.AddAuthorizedCardUser.postalError);

        errorElement.sendTextToInput(postalInput, "\\", AutomationData.WAIT_TIME_3S);
        errorElement.assertInLineErrors(postalError, 1,
                Arrays.asList(LocaleWeb.AddAuthorizedCardUser.postalErrorFormat), AutomationData.WAIT_TIME_3S,
                LocaleWeb.AddAuthorizedCardUser.postalErrorFormat);
        errorElement.wipeOutText(postalInput, AutomationData.WAIT_TIME_3S);

        // employment Status
        errorElement = new ElementInLineErrors(employmentStatusDropDown);
        errorElement.assertInLineErrors(employmentStatusDropDownError, 1,
                Arrays.asList(LocaleWeb.AddAuthorizedCardUser.employmentStatusError), AutomationData.WAIT_TIME_3S,
                LocaleWeb.AddAuthorizedCardUser.employmentStatusError);

        // job Category
        errorElement = new ElementInLineErrors(jobCategoryDropDown);
        errorElement.assertInLineErrors(jobCategoryDropDownError, 1,
                Arrays.asList(LocaleWeb.AddAuthorizedCardUser.jobCategoryError), AutomationData.WAIT_TIME_3S,
                LocaleWeb.AddAuthorizedCardUser.jobCategoryError);

        // select a job category to reveal role
        errorElement.selectDropdownByIndex(new ByChained(takeOver, selectJobCategoryDropDown), 16);

        // role
        WebElement roleElement = getElementChainedByAndTime(takeOver, roleLabel, AutomationData.WAIT_TIME_3S);
        verifyInnerText(roleElement, LocaleWeb.AddAuthorizedCardUser.roleLabelTXT, true);

        WebElement continueButton = modal.getElementFromModal(continueBtn, AutomationData.WAIT_TIME_3S);
        continueButton.click();

        errorElement = new ElementInLineErrors(roleFDCInput);
        errorElement.assertInLineErrors(roleError, 1,
            Arrays.asList(LocaleWeb.AddAuthorizedCardUser.occupationDetailsInLineError), AutomationData.WAIT_TIME_3S,
            LocaleWeb.AddAuthorizedCardUser.occupationDetailsInLineError);

        errorElement.sendTextToInput(roleInput, "\\", AutomationData.WAIT_TIME_3S);
        errorElement.assertInLineErrors(roleError, 1,
                Arrays.asList(LocaleWeb.AddAuthorizedCardUser.roleErrorLettersOnly), AutomationData.WAIT_TIME_3S,
                LocaleWeb.AddAuthorizedCardUser.roleErrorLettersOnly);
        errorElement.wipeOutText(roleInput, AutomationData.WAIT_TIME_3S);

    }

    @Override
    public void enterAndValidateUserPersonalDataUIFields() throws Exception {
        // Enter and Validate Title (optional)
        HashMap<String, String> addressData = getUserDiffAddress();
        scrollToElement(new ByChained(takeOver, selectTitleDropDown));
        ElementInLineErrors errorElement = new ElementInLineErrors(titleDropDown);
        errorElement.selectDropdownByIndex(new ByChained(takeOver, selectTitleDropDown), 2);
        //save selected value for later validation
        setUserTitle(common.getSelectedDropDownValue(new ByChained(takeOver, selectTitleDropDown), AutomationData.WAIT_TIME_3S));
        errorElement.assertInLineErrors(titleDropDownError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");

        // Enter and validate first name
        errorElement = new ElementInLineErrors(firstNameFDCInput);
        errorElement.sendTextToInput(firstNameInput, addressData.get(AutomationData.ProfileCustomerAddress.firstName),
                AutomationData.WAIT_TIME_3S);
        errorElement.assertInLineErrors(firstNameError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");

        // Enter Initial (optional)
        errorElement = new ElementInLineErrors(initialFDCInput);
        errorElement.sendTextToInput(initialInput, addressData.get(AutomationData.ProfileCustomerAddress.initial),
                AutomationData.WAIT_TIME_3S);
        errorElement.assertInLineErrors(initialInputError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");

        // Enter and validate last name
        errorElement = new ElementInLineErrors(lastNameFDCInput);
        errorElement.sendTextToInput(lastNameInput, addressData.get(AutomationData.ProfileCustomerAddress.lastName),
                AutomationData.WAIT_TIME_3S);
        errorElement.assertInLineErrors(lastNameError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");

        // Enter and validate dob
        errorElement = new ElementInLineErrors(dobFDCInput);
        findElementByAndTime(dobButton, AutomationData.WAIT_TIME_3S).click();
        LocalDate ldtNow = LocalDate.now();
        DateTimeFormatter dtf;
        dtf = DateTimeFormatter.ofPattern("MM/dd/YYYY");
        DatePicker dp = new DatePicker(GlobalsWeb.datePickerLongTerm, GlobalsWeb.leftArrowLongTerm, GlobalsWeb.rightArrowLongTerm,
                GlobalsWeb.selectableLongTermDate, GlobalsWeb.selectableLongTermAttribute, GlobalsWeb.datePickerCloseBtn, AutomationData.WAIT_TIME_3S);
        String dataToEnter = common.getFormattedDateFromLocalDate(ldtNow.minusYears(20), dtf);
        dp.longTermSelectDate(dataToEnter);
        errorElement.assertInLineErrors(dobError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");


        // Enter and validate home Phone
        errorElement = new ElementInLineErrors(homePhoneFDCInput);
        errorElement.wipeOutText(homePhoneInput, AutomationData.WAIT_TIME_3S);
        errorElement.sendTextToInput(homePhoneInput, addressData.get(AutomationData.ProfileCustomerAddress.homePhone),
                AutomationData.WAIT_TIME_3S);
        errorElement.assertInLineErrors(homePhoneError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");

        //save for validation DOB
        setUserDOB(modal.getElementFromModal(new ByChained(dobLabel, dobInput), AutomationData.WAIT_TIME_3S).getAttribute("value"));
    }

    @Override
    public void enterAndValidateUserAddressInfoUIFields() throws Exception {
        WebElement diffAddressElement = modal.getElementFromModal(diffAddress, AutomationData.WAIT_TIME_3S);
        diffAddressElement.click();
        HashMap<String, String> addressData = getUserDiffAddress();

        // Enter and validate Street Number
        ElementInLineErrors errorElement = new ElementInLineErrors(streetNumberFDCInput);
        errorElement.sendTextToInput(streetNumberInput, addressData.get(AutomationData.ProfileCustomerAddress.streetNumber),
                AutomationData.WAIT_TIME_3S);
        errorElement.assertInLineErrors(streetNumberError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");

        // Enter and validate Apartment number
        errorElement = new ElementInLineErrors(apartmentNumberFDCInput);
        errorElement.sendTextToInput(apartmentNumberInput, addressData.get(AutomationData.ProfileCustomerAddress.apartmentSuiteNumber),
                AutomationData.WAIT_TIME_3S);
        errorElement.assertInLineErrors(apartmentNumberError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");

        // Enter and validate street name
        errorElement = new ElementInLineErrors(streetNameFDCInput);
        errorElement.sendTextToInput(streetNameInput, addressData.get(AutomationData.ProfileCustomerAddress.streetName),
                AutomationData.WAIT_TIME_3S);
        errorElement.assertInLineErrors(streetNameError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");

        // Enter and validate city
        errorElement = new ElementInLineErrors(cityFDCInput);
        errorElement.sendTextToInput(cityInput, addressData.get(AutomationData.ProfileCustomerAddress.city),
                AutomationData.WAIT_TIME_3S);
        errorElement.assertInLineErrors(cityError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");

        // Enter and validate province
        scrollToElement(new ByChained(takeOver, selectProvinceDropDown));
        errorElement = new ElementInLineErrors(provinceDropDown);
        errorElement.selectDropdownByValue(new ByChained(takeOver, selectProvinceDropDown), addressData.get(AutomationData.ProfileCustomerAddress.province));
        errorElement.assertInLineErrors(provinceDropDownError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");

        // Enter and validate postal code
        errorElement = new ElementInLineErrors(postalFDCInput);
        errorElement.sendTextToInput(postalInput, addressData.get(AutomationData.ProfileCustomerAddress.postal),
                AutomationData.WAIT_TIME_3S);
        errorElement.assertInLineErrors(postalError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");
    }

    @Override
    public void enterAndValidateUserOccupationDetailsUIFields() throws Exception {
        // Enter and validate employment Status
        scrollToElement(new ByChained(takeOver, selectEmploymentStatusDropDown));
        ElementInLineErrors errorElement = new ElementInLineErrors(employmentStatusDropDown);
        errorElement.selectDropdownByIndex(new ByChained(takeOver, selectEmploymentStatusDropDown), 3);
        errorElement.assertInLineErrors(employmentStatusDropDownError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");
        //save for validation
        setEmploymentStatus(common.getSelectedDropDownValue(new ByChained(takeOver, selectEmploymentStatusDropDown), AutomationData.WAIT_TIME_3S));

        // Enter and validate job category
        scrollToElement(new ByChained(takeOver, selectJobCategoryDropDown));
        errorElement = new ElementInLineErrors(jobCategoryDropDown);
        errorElement.selectDropdownByIndex(new ByChained(takeOver, selectJobCategoryDropDown), 16);
        errorElement.assertInLineErrors(jobCategoryDropDownError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");
        //save for validation
        setJobCategory(common.getSelectedDropDownValue(new ByChained(takeOver, selectJobCategoryDropDown), AutomationData.WAIT_TIME_3S));

        // Enter and validate role
        errorElement = new ElementInLineErrors(roleFDCInput);
        errorElement.sendTextToInput(roleInput, "role", AutomationData.WAIT_TIME_3S);
        errorElement.assertInLineErrors(roleError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");
        //save for validation
        setJobDescription(modal.getElementFromModal(new ByChained(roleFDCInput, roleInput), AutomationData.WAIT_TIME_3S).getAttribute("value"));

    }

    @Override
    public void clickAndValidateTermsAndConditionsPage() throws Exception {
        // click on icon link
        String winHandleBefore = getDriver().getWindowHandle();
        WebElement checkBoxLink = modal.getElementFromModal(termsIconTXT, AutomationData.WAIT_TIME_3S);
        checkBoxLink.click();
        // create terms page object and assert Terms and Conditions Page
        TermsAndConditions tcPage = new TermsAndConditions(winHandleBefore, LocaleWeb.AddAuthorizedCardUser.tcPageTitleTxt);
        tcPage.validateTCPage();
    }

    @Override
    public void clickAndValidateWipedOutDifferentAddressUIFields() throws Exception {
        scrollToElement(sameAddress);
        WebElement sameAddressElement = modal.findElementByAndTime(sameAddress, AutomationData.WAIT_TIME_3S);
        sameAddressElement.click();
        WebElement diffAddressElement = modal.findElementByAndTime(diffAddress, AutomationData.WAIT_TIME_3S);
        diffAddressElement.click();

        // Validate Street Number is empty
        WebElement streetNumberElem = getElementChainedByAndTime(streetNumberFDCInput, streetNumberInput,
                AutomationData.WAIT_TIME_3S);
        assertEquals(streetNumberElem.getAttribute("innerText"), "");

        // Validate Apartment number is Empty
        WebElement apartNumberElem = getElementChainedByAndTime(apartmentNumberFDCInput, apartmentNumberInput,
                AutomationData.WAIT_TIME_3S);
        assertEquals(apartNumberElem.getAttribute("innerText"), "");

        // Validate street name is empty
        WebElement streetNameElem = getElementChainedByAndTime(streetNameFDCInput, streetNameInput,
                AutomationData.WAIT_TIME_3S);
        assertEquals(streetNameElem.getAttribute("innerText"), "");

        // Validate city is empty
        WebElement cityElem = getElementChainedByAndTime(cityFDCInput, cityInput,
                AutomationData.WAIT_TIME_3S);
        assertEquals(cityElem.getAttribute("innerText"), "");

        // Validate province dropdown default is selected
        String provinceDropDownSelectedValue = common.getSelectedDropDownValue(new ByChained(takeOver, selectProvinceDropDown), AutomationData.WAIT_TIME_3S);
        assertThat(provinceDropDownSelectedValue, is(equalTo(LocaleWeb.AddAuthorizedCardUser.provinceDropDefault)));

        // Validate postal code is empty
        WebElement postalElem = getElementChainedByAndTime(postalFDCInput, postalInput,
                AutomationData.WAIT_TIME_3S);
        assertEquals(postalElem.getAttribute("innerText"), "");
    }

    @Override
    public void clickAddAuthorizeUserContinueButtonUI() throws Exception {
        WebElement continueButton = modal.getElementFromModal(continueBtn, AutomationData.WAIT_TIME_3S);
        continueButton.click();
    }

    @Override
    public void clickAddAuthorizeUserCancelButtonUI() throws Exception {
        WebElement cancelButton = modal.getElementFromModal(cancelBtn, AutomationData.WAIT_TIME_3S);
        cancelButton.click();
    }

    @Override
    public void validateAddAuthorizeUserRequestPageUI(boolean sameUserAddress) throws Exception {
        //verify header and step details
        String addAuthorizedUserCard = AutomationData.getLinkedCardNumberToClick();
        String userAddress = getUserAddress();
        HashMap<String, String> diffUserAddress = getUserDiffAddress();

        WebElement authUserInitialPageTitle = modal.getElementFromModal(requestPageTitle, AutomationData.WAIT_TIME_3S);
        WebElement authUserStepLabelInitialView = modal.getElementFromModal(step2Label, AutomationData.WAIT_TIME_3S);
        WebElement authUserStepNameInitialView = modal.getElementFromModal(step2Name, AutomationData.WAIT_TIME_3S);
        WebElement authUserStep2FdcLineInitialView = modal.getElementFromModal(step2FdcLine, AutomationData.WAIT_TIME_3S);
        WebElement authUserStep2TakeoverSeparatorInitialView = modal.getElementFromModal(takeoverSeparator, AutomationData.WAIT_TIME_3S);

        verifyInnerText(authUserInitialPageTitle, LocaleWeb.AddAuthorizedCardUser.initialPageTitleTXT, true);
        verifyInnerText(authUserStepLabelInitialView, LocaleWeb.AddAuthorizedCardUser.step2LabelTXT, true);
        verifyInnerText(authUserStepNameInitialView, LocaleWeb.AddAuthorizedCardUser.step2NameTXT, true);
        String classFdcLineStep2 = authUserStep2FdcLineInitialView.getAttribute("class");
        assertTrue(classFdcLineStep2.contains("progress complete"), " Assert if underLine for step 2 is highlighted " + classFdcLineStep2);
        assertTrue(authUserStep2TakeoverSeparatorInitialView instanceof WebElement);

        //verify info before authorized user details
        WebElement authUserCardPageReqDesc = modal.getElementFromModal(step2TitleDescription, AutomationData.WAIT_TIME_3S);
        WebElement authUserCardPageReqCC4Digits = modal.getElementFromModal(step2TitleLast4Digits, AutomationData.WAIT_TIME_3S);
        WebElement authUserAddressMessagePageReq = modal.getElementFromModal(step2AddressMessage, AutomationData.WAIT_TIME_3S);
        WebElement authUserAddressPageReq = modal.getElementFromModal(step2Address, AutomationData.WAIT_TIME_3S);
        WebElement authUserDetailsPageReq = modal.getElementFromModal(step2AuthUserDetailsMessage, AutomationData.WAIT_TIME_3S);

        verifyInnerText(authUserCardPageReqDesc, LocaleWeb.AddAuthorizedCardUser.step2DescriptionTitleTXT, true);
        verifyInnerText(authUserCardPageReqCC4Digits, LocaleWeb.AddAuthorizedCardUser.ccLast4DigitsTXT +
                getLast4Characters(addAuthorizedUserCard), true);
        verifyInnerText(authUserAddressMessagePageReq, LocaleWeb.AddAuthorizedCardUser.ccStep2DescriptionTXT, true);
        if (sameUserAddress) {
            verifyElementAttributeTextAlphanumeric(authUserAddressPageReq, "innerText", userAddress, true);
        } else {
            verifyElementAttributeTextAlphanumeric(authUserAddressPageReq, "innerText", getAddressFromCustomerInfo(diffUserAddress), true);
        }

        verifyInnerText(authUserDetailsPageReq, LocaleWeb.AddAuthorizedCardUser.ccAuthUserStep1DetailsTXT, true);

        // verify selected data in previous page
        //title setUserTitle
        if (getUserTitle() != null) {
            WebElement titleRequestPage = modal.getElementFromModal(step2TitleLabel, AutomationData.WAIT_TIME_3S);
            WebElement titleRequestPageValue = modal.getElementFromModal(step2TitleValue, AutomationData.WAIT_TIME_3S);
            verifyInnerText(titleRequestPage, LocaleWeb.AddAuthorizedCardUser.reqConfPageTitleTXT, true);
            verifyInnerText(titleRequestPageValue, getUserTitle(), true);
        }

        // name
        WebElement nameRequestPage = modal.getElementFromModal(step2NameLabel, AutomationData.WAIT_TIME_3S);
        WebElement nameRequestPageValue = modal.getElementFromModal(step2NameValue, AutomationData.WAIT_TIME_3S);
        verifyInnerText(nameRequestPage, LocaleWeb.AddAuthorizedCardUser.reqConfPageNameTXT, true);
        verifyInnerText(nameRequestPageValue, getNameFromCustomerInfo(diffUserAddress), true);

        // dob
        WebElement dobRequestPage = modal.getElementFromModal(step2DobLabel, AutomationData.WAIT_TIME_3S);
        WebElement dobRequestPageValue = modal.getElementFromModal(step2DobValue, AutomationData.WAIT_TIME_3S);
        verifyInnerText(dobRequestPage, LocaleWeb.AddAuthorizedCardUser.reqConfDOBTXT, true);
        verifyInnerText(dobRequestPageValue, getDateFromDOBInput(getUserDOB()), true);

        // homePhone
        WebElement phoneRequestPage = modal.getElementFromModal(step2PhoneLabel, AutomationData.WAIT_TIME_3S);
        WebElement phoneRequestPageValue = modal.getElementFromModal(step2PhoneValue, AutomationData.WAIT_TIME_3S);
        verifyInnerText(phoneRequestPage, LocaleWeb.AddAuthorizedCardUser.reqPhoneTXT, true);
        verifyInnerText(phoneRequestPageValue, getPhoneFromCustomerInfo(diffUserAddress), true);

        // address
        WebElement addressRequestPage = modal.getElementFromModal(step2AddressLabel, AutomationData.WAIT_TIME_3S);
        WebElement addressRequestPageValue = modal.getElementFromModal(step2AddressValue, AutomationData.WAIT_TIME_3S);
        verifyInnerText(addressRequestPage, LocaleWeb.AddAuthorizedCardUser.reqAddressTXT, true);
        if (sameUserAddress)
            verifyElementAttributeTextAlphanumeric(addressRequestPageValue, "innerText", userAddress, true);
        else
            verifyElementAttributeTextAlphanumeric(addressRequestPageValue, "innerText", getAddressFromCustomerInfo(diffUserAddress), true);

        // employment
        WebElement employmentRequestPage = modal.getElementFromModal(step2EmploymentLabel, AutomationData.WAIT_TIME_3S);
        WebElement employmentRequestPageValue = modal.getElementFromModal(step2EmploymentValue, AutomationData.WAIT_TIME_3S);
        verifyInnerText(employmentRequestPage, LocaleWeb.AddAuthorizedCardUser.reqEmploymentTXT, true);
        assertEquals(employmentRequestPageValue.getAttribute("innerText").replaceAll("\\s+", ""),
                getEmploymentStatus().replaceAll("\\s+", ""));

        // job category
        WebElement jobCategoryRequestPage = modal.getElementFromModal(step2JobCategoryLabel, AutomationData.WAIT_TIME_3S);
        WebElement jobCategoryRequestPageValue = modal.getElementFromModal(step2JobCategoryValue, AutomationData.WAIT_TIME_3S);
        verifyInnerText(jobCategoryRequestPage, LocaleWeb.AddAuthorizedCardUser.jobCategoryLabelTXT, true);
        verifyInnerText(jobCategoryRequestPageValue, getJobCategory(), true);

        // job title
        if (getJobTitle() != null) {
            WebElement jobTitleRequestPage = modal.getElementFromModal(step2JobTitleLabel, AutomationData.WAIT_TIME_3S);
            WebElement jobTitleRequestPageValue = modal.getElementFromModal(step2JobTitleValue, AutomationData.WAIT_TIME_3S);
            verifyInnerText(jobTitleRequestPage, LocaleWeb.AddAuthorizedCardUser.reqConfJobTitleTXT, true);
            verifyInnerText(jobTitleRequestPageValue, getJobTitle(), true);
        }

        // job description
//        WebElement jobDescriptionRequestPage = modal.getElementFromModal(step2JobDescriptionLabel, AutomationData.WAIT_TIME_3S);
//        WebElement jobDescriptionPageValue = modal.getElementFromModal(step2JobDescriptionValue, AutomationData.WAIT_TIME_3S);
//        verifyInnerText(jobDescriptionRequestPage, LocaleWeb.AddAuthorizedCardUser.reqConfJobDescriptionTXT, true);
//        verifyInnerText(jobDescriptionPageValue, getJobDescription(), true);
//        scrollToElement(jobDescriptionPageValue);

        // buttons
        WebElement cancelButton = modal.getElementFromModal(step2CancelBtn, AutomationData.WAIT_TIME_3S);
        scrollToElement(cancelButton);
        verifyInnerText(cancelButton, LocaleWeb.AddAuthorizedCardUser.cancelBtnTXT, true);

        WebElement continueButton = modal.getElementFromModal(step2ConfirmBtn, AutomationData.WAIT_TIME_3S);
        verifyInnerText(continueButton, LocaleWeb.AddAuthorizedCardUser.confirmBtnTXT, true);

        WebElement editButton = modal.getElementFromModal(editBtn, AutomationData.WAIT_TIME_3S);
        verifyInnerText(editButton, LocaleWeb.AddAuthorizedCardUser.editBtnTXT, true);

    }

    @Override
    public void validateInitialPageValuesUI() throws Exception {
        // get and verify user Title
        HashMap<String, String> addressData = getUserDiffAddress();
        String userTitleOption = common.getSelectedDropDownValue(new ByChained(takeOver, selectTitleDropDown), AutomationData.WAIT_TIME_3S);
        assertEquals(userTitleOption, getUserTitle(),
                "Assert if user title is the one selected before: " + getUserTitle());

        // get and verify first name
        WebElement firstNameElement = modal.getElementFromModal(new ByChained(firstNameLabel, firstNameInput), AutomationData.WAIT_TIME_3S);
        assertEquals(firstNameElement.getAttribute("value"),
                addressData.get(AutomationData.ProfileCustomerAddress.firstName),
                "Assert if first name is the one selected before: " + getUserDiffAddress().get(AutomationData.ProfileCustomerAddress.firstName));

        // get and verify initial
        WebElement initialElement = modal.getElementFromModal(new ByChained(initialLabel, initialInput), AutomationData.WAIT_TIME_3S);
        assertEquals(initialElement.getAttribute("value"),
                addressData.get(AutomationData.ProfileCustomerAddress.initial),
                "Assert if initial is the one selected before: " + getUserDiffAddress().get(AutomationData.ProfileCustomerAddress.initial));

        // get and verify last name
        WebElement lastNameElement = modal.getElementFromModal(new ByChained(lastNameLabel, lastNameInput), AutomationData.WAIT_TIME_3S);
        assertEquals(lastNameElement.getAttribute("value"),
                addressData.get(AutomationData.ProfileCustomerAddress.lastName),
                "Assert if last name is the one selected before: " + getUserDiffAddress().get(AutomationData.ProfileCustomerAddress.lastName));

        // get and verify DOB
        WebElement dobElement = modal.getElementFromModal(new ByChained(dobLabel, dobInput), AutomationData.WAIT_TIME_3S);
        assertEquals(dobElement.getAttribute("value"),
                getUserDOB(), "Assert if DOB is the one selected before: " + getUserDOB());

        // get and verify phone
        WebElement phoneElement = modal.getElementFromModal(new ByChained(homePhoneLabel, homePhoneInput), AutomationData.WAIT_TIME_3S);
        assertEquals(phoneElement.getAttribute("value"),
                addressData.get(AutomationData.ProfileCustomerAddress.homePhone),
                "Assert if phone is the one selected before: " + getUserDiffAddress().get(AutomationData.ProfileCustomerAddress.homePhone));

        // get and verify streetNumber
        WebElement streetNumberElement = modal.getElementFromModal(new ByChained(streetNumberFDCInput, streetNumberInput), AutomationData.WAIT_TIME_3S);
        assertEquals(streetNumberElement.getAttribute("value"),
                addressData.get(AutomationData.ProfileCustomerAddress.streetNumber),
                "Assert if streetNumber is the one selected before: " + getUserDiffAddress().get(AutomationData.ProfileCustomerAddress.streetNumber));

        // get and verify apartment Number
        WebElement apartmentNumberElement = modal.getElementFromModal(new ByChained(apartmentNumberFDCInput, apartmentNumberInput), AutomationData.WAIT_TIME_3S);
        assertEquals(apartmentNumberElement.getAttribute("value"),
                addressData.get(AutomationData.ProfileCustomerAddress.apartmentSuiteNumber),
                "Assert if apartment Number is the one selected before: " + getUserDiffAddress().get(AutomationData.ProfileCustomerAddress.apartmentSuiteNumber));

        // get and verify street Name
        WebElement streetNameElement = modal.getElementFromModal(new ByChained(streetNameFDCInput, streetNameInput), AutomationData.WAIT_TIME_3S);
        assertEquals(streetNameElement.getAttribute("value"),
                addressData.get(AutomationData.ProfileCustomerAddress.streetName),
                "Assert if street Name is the one selected before: " + getUserDiffAddress().get(AutomationData.ProfileCustomerAddress.streetName));

        // get and verify city
        WebElement cityElement = modal.getElementFromModal(new ByChained(cityFDCInput, cityInput), AutomationData.WAIT_TIME_3S);
        assertEquals(cityElement.getAttribute("value"),
                addressData.get(AutomationData.ProfileCustomerAddress.city),
                "Assert if city is the one selected before: " + getUserDiffAddress().get(AutomationData.ProfileCustomerAddress.city));

        // get and verify province
        String provinceOption = common.getSelectedDropDownValue(new ByChained(takeOver, selectProvinceDropDown), AutomationData.WAIT_TIME_3S);
        assertEquals(provinceOption,
                LocaleWeb.AddAuthorizedCardUser.provinces.get(addressData.get(AutomationData.ProfileCustomerAddress.province)),
                "Assert if province is the one selected before: " +
                        LocaleWeb.AddAuthorizedCardUser.provinces
                                .get(addressData.get(AutomationData.ProfileCustomerAddress.province)));

        // get and verify postal
        WebElement postalElement = modal.getElementFromModal(new ByChained(postalFDCInput, postalInput), AutomationData.WAIT_TIME_3S);
        assertEquals(postalElement.getAttribute("value"),
                addressData.get(AutomationData.ProfileCustomerAddress.postal),
                "Assert if postal is the one selected before: " + getUserDiffAddress().get(AutomationData.ProfileCustomerAddress.postal));

        // get and verify employment Status
        String emplStatusOption = common.getSelectedDropDownValue(new ByChained(takeOver, selectEmploymentStatusDropDown), AutomationData.WAIT_TIME_3S);
        assertEquals(emplStatusOption, getEmploymentStatus(),
                "Assert if empl Status is the one selected before: " + getEmploymentStatus());

        // get and verify jobCategory
        String jobCategoryOption = common.getSelectedDropDownValue(new ByChained(takeOver, selectJobCategoryDropDown), AutomationData.WAIT_TIME_3S);
        assertEquals(jobCategoryOption, getJobCategory(),
                "Assert if jobCategory is the one selected before: " + getJobCategory());

        // get and verify role - job description
        WebElement roleElement = modal.getElementFromModal(new ByChained(roleFDCInput, roleInput), AutomationData.WAIT_TIME_3S);
        assertEquals(roleElement.getAttribute("value"),
                getJobDescription(), "Assert if role is the one selected before: " + getJobDescription());

    }

    @Override
    public void clickOnEditButtonAddAuthorizedUserRequestPage() throws Exception {
        WebElement editButton = modal.getElementFromModal(editBtn, AutomationData.WAIT_TIME_3S);
        editButton.click();
    }

    @Override
    public void validateJobTitleForEligibleCategoriesInitialPageUI() throws Exception {
        // this method is checking in isolation Job Title component which is a dynamic component
        ElementInLineErrors jobCategoryErrorElement = new ElementInLineErrors(jobCategoryDropDown);
        WebElement continueBtnElement = modal.getElementFromModal(continueBtn, AutomationData.WAIT_TIME_3S);

        Set<String> categories = LocaleWeb.AddAuthorizedCardUser.categoriesTriggerJobTitle.keySet();
        Iterator iter = categories.iterator();
        String firstCategory = (String) iter.next();
        jobCategoryErrorElement.selectDropdownByVisibleText(new ByChained(takeOver, selectJobCategoryDropDown), firstCategory);

        // validate errors and dropdown default
        ElementInLineErrors jobTitleErrorElement = new ElementInLineErrors(jobTitleDropDown);
        String jobTitleDefault = jobTitleErrorElement.getDropdownSelectedOptionText(new ByChained(takeOver, selectJobTitleDropDown));
        assertThat(jobTitleDefault, is(equalTo(LocaleWeb.AddAuthorizedCardUser.jobTitleDropDownDefault)));

        // click on button to trigger errors for job title
        continueBtnElement.click();
        // check job title error
        jobTitleErrorElement.assertInLineErrors(jobTitleDropDownError, 1,
                Arrays.asList(LocaleWeb.AddAuthorizedCardUser.jobTitleError), AutomationData.WAIT_TIME_3S,
                LocaleWeb.AddAuthorizedCardUser.jobTitleError);
        // enter job category and validate all dropdown values for job Title
        categories.forEach(category -> {
            try {
                scrollToElement(continueBtnElement);
                jobCategoryErrorElement.selectDropdownByVisibleText(new ByChained(takeOver, selectJobCategoryDropDown), category);
                List<String> allTitleValues = common.getDropDownValues(new ByChained(takeOver, selectJobTitleDropDown), AutomationData.WAIT_TIME_3S);
                assertThat(sortList(allTitleValues) ,is(equalTo(sortList(LocaleWeb.AddAuthorizedCardUser.categoriesTriggerJobTitle.get(category)))));
                assertThat(allTitleValues.size(), is(equalTo(LocaleWeb.AddAuthorizedCardUser.categoriesTriggerJobTitle.get(category).size())));
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        // set a proper value in category to be able to select a tile and go to next page
        jobCategoryErrorElement.selectDropdownByVisibleText(new ByChained(takeOver, selectJobCategoryDropDown), firstCategory);
        setJobCategory(common.getSelectedDropDownValue(new ByChained(takeOver, selectJobCategoryDropDown), AutomationData.WAIT_TIME_3S));
        jobTitleErrorElement.selectDropdownByIndex(new ByChained(takeOver, selectJobTitleDropDown), 1);
        setJobTitle(common.getSelectedDropDownValue(new ByChained(takeOver, selectJobTitleDropDown), AutomationData.WAIT_TIME_3S));
        // check job title error are not present
        jobTitleErrorElement.assertInLineErrors(jobTitleDropDownError, 0,
                new ArrayList<>(), AutomationData.WAIT_TIME_3S, "");

    }

    @Override
    public void clickOnConfirmButtonRequestPageUI() throws Exception {
        WebElement confirmButton = modal.getElementFromModal(step2ConfirmBtn, AutomationData.WAIT_TIME_3S);
        confirmButton.click();
    }

    @Override
    public void validateAddAuthorizedUserConfirmationPageUI(boolean sameUserAddress) throws Exception {
        //verify header and step details
        String addAuthorizedUserCard = AutomationData.getLinkedCardNumberToClick();
        String userAddress = getUserAddress();
        HashMap<String, String> diffUserAddress = getUserDiffAddress();

        WebElement authUserConfirmationPageTitle = modal.getElementFromModal(confirmationPageTitle, AutomationData.WAIT_TIME_3S);
        WebElement authUserStep3LabelConfirmation = modal.getElementFromModal(step3Label, AutomationData.WAIT_TIME_3S);
        WebElement authUserStep3NameConfirmation = modal.getElementFromModal(step3Name, AutomationData.WAIT_TIME_3S);
        WebElement authUserStep3FdcLineConfirmation = modal.getElementFromModal(step3FdcLine, AutomationData.WAIT_TIME_3S);
        WebElement authUserStep3TakeoverSeparatorInitialView = modal.getElementFromModal(takeoverSeparator, AutomationData.WAIT_TIME_3S);

        verifyInnerText(authUserConfirmationPageTitle, LocaleWeb.AddAuthorizedCardUser.initialPageTitleTXT, true);
        verifyInnerText(authUserStep3LabelConfirmation, LocaleWeb.AddAuthorizedCardUser.step3LabelTXT, true);
        verifyInnerText(authUserStep3NameConfirmation, LocaleWeb.AddAuthorizedCardUser.step3NameTXT, true);
        String classFdcLineStep2 = authUserStep3FdcLineConfirmation.getAttribute("class");
        assertTrue(classFdcLineStep2.contains("progress complete"), " Assert if underLine for step 2 is highlighted " + classFdcLineStep2);
        assertTrue(authUserStep3TakeoverSeparatorInitialView instanceof WebElement);

        //verify info before authorized user details
        WebElement authUserCardPageConfirmationDesc = modal.getElementFromModal(step3TitleDescription, AutomationData.WAIT_TIME_3S);
        WebElement authUserCardPageConfirmationPrintIcon = modal.getElementFromModal(step3PrintIcon, AutomationData.WAIT_TIME_3S);
        WebElement authUserCardPageConfirmationCC4Digits = modal.getElementFromModal(step3TitleLast4Digits, AutomationData.WAIT_TIME_3S);
        WebElement authUserAddressMessagePageConfirmation = modal.getElementFromModal(step3AddressMessage, AutomationData.WAIT_TIME_3S);
        WebElement authUserAddressPageConfirmation = modal.getElementFromModal(step3Address, AutomationData.WAIT_TIME_3S);
        WebElement authUserReceiveMessagePageConfirmation = modal.getElementFromModal(step3AuthUserReceiveMessage, AutomationData.WAIT_TIME_3S);
        WebElement authUserReferencePageConfirmation = modal.getElementFromModal(step3Reference, AutomationData.WAIT_TIME_3S);
        WebElement authUserStep3DetailsMessage = modal.getElementFromModal(step3DetailsMessage, AutomationData.WAIT_TIME_3S);

        verifyInnerText(authUserCardPageConfirmationDesc, LocaleWeb.AddAuthorizedCardUser.step3DescriptionTitleTXT +
                getUserDiffAddress().get(AutomationData.ProfileCustomerAddress.firstName) +
                LocaleWeb.AddAuthorizedCardUser.step3LastDescriptionTitleTXT, true);
        verifyInnerText(authUserCardPageConfirmationPrintIcon, LocaleWeb.AddAuthorizedCardUser.step3PrintIconTXT, true);
        verifyInnerText(authUserReceiveMessagePageConfirmation, LocaleWeb.AddAuthorizedCardUser.step3ReceiveMessageTXT, true);
        verifyInnerText(authUserCardPageConfirmationCC4Digits, LocaleWeb.AddAuthorizedCardUser.ccLast4DigitsTXT +
                getLast4Characters(addAuthorizedUserCard), true);
        verifyInnerText(authUserReferencePageConfirmation, LocaleWeb.AddAuthorizedCardUser.step3ReferenceTXT, true);
        verifyInnerText(authUserAddressMessagePageConfirmation, LocaleWeb.AddAuthorizedCardUser.ccStep2DescriptionTXT, true);
        if (sameUserAddress)
            verifyElementAttributeTextAlphanumeric(authUserAddressPageConfirmation, "innerText", userAddress, true);
        else
            verifyElementAttributeTextAlphanumeric(authUserAddressPageConfirmation, "innerText", getAddressFromCustomerInfo(diffUserAddress), true);
        verifyInnerText(authUserStep3DetailsMessage, LocaleWeb.AddAuthorizedCardUser.step3DetailsMessageTXT, true);

        // verify selected data in previous page
        //title
        if (getUserTitle() != null) {
            WebElement titleRequestPage = modal.getElementFromModal(step3TitleLabel, AutomationData.WAIT_TIME_3S);
            WebElement titleRequestPageValue = modal.getElementFromModal(step3TitleValue, AutomationData.WAIT_TIME_3S);
            verifyInnerText(titleRequestPage, LocaleWeb.AddAuthorizedCardUser.reqConfPageTitleTXT, true);
            verifyInnerText(titleRequestPageValue, getUserTitle(), true);
        }

        // name
        WebElement nameConfirmationPage = modal.getElementFromModal(step3NameLabel, AutomationData.WAIT_TIME_3S);
        WebElement nameConfirmationPageValue = modal.getElementFromModal(step3NameValue, AutomationData.WAIT_TIME_3S);
        verifyInnerText(nameConfirmationPage, LocaleWeb.AddAuthorizedCardUser.reqConfPageNameTXT, true);
        verifyInnerText(nameConfirmationPageValue, getNameFromCustomerInfo(diffUserAddress), true);

        // dob
        WebElement dobConfirmationPage = modal.getElementFromModal(step3DobLabel, AutomationData.WAIT_TIME_3S);
        WebElement dobConfirmationPageValue = modal.getElementFromModal(step3DobValue, AutomationData.WAIT_TIME_3S);
        verifyInnerText(dobConfirmationPage, LocaleWeb.AddAuthorizedCardUser.reqConfDOBTXT, true);
        verifyInnerText(dobConfirmationPageValue, getDateFromDOBInput(getUserDOB()), true);

        // homePhone
        WebElement phoneConfirmationPage = modal.getElementFromModal(step3PhoneLabel, AutomationData.WAIT_TIME_3S);
        WebElement phoneConfirmationPageValue = modal.getElementFromModal(step3PhoneValue, AutomationData.WAIT_TIME_3S);
        verifyInnerText(phoneConfirmationPage, LocaleWeb.AddAuthorizedCardUser.confPhoneTXT, true);
        verifyInnerText(phoneConfirmationPageValue, getPhoneFromCustomerInfo(diffUserAddress), true);

        // address
        WebElement addressConfirmationPage = modal.getElementFromModal(step3AddressLabel, AutomationData.WAIT_TIME_3S);
        WebElement addressConfirmationPageValue = modal.getElementFromModal(step3AddressValue, AutomationData.WAIT_TIME_3S);
        verifyInnerText(addressConfirmationPage, LocaleWeb.AddAuthorizedCardUser.confAddressTXT, true);
        if (sameUserAddress)
            verifyElementAttributeTextAlphanumeric(addressConfirmationPageValue, "innerText", userAddress, true);
        else
            verifyElementAttributeTextAlphanumeric(addressConfirmationPageValue, "innerText", getAddressFromCustomerInfo(diffUserAddress), true);

        // employment
        WebElement employmentConfirmationPage = modal.getElementFromModal(step3EmploymentLabel, AutomationData.WAIT_TIME_3S);
        WebElement employmentConfirmationPageValue = modal.getElementFromModal(step3EmploymentValue, AutomationData.WAIT_TIME_3S);
        verifyInnerText(employmentConfirmationPage, LocaleWeb.AddAuthorizedCardUser.confEmploymentTXT, true);
        assertEquals(employmentConfirmationPageValue.getAttribute("innerText").replaceAll(" ", ""),
                getEmploymentStatus().replaceAll(" ", ""));

        // job category
        WebElement jobCategoryConfirmationPage = modal.getElementFromModal(step3JobCategoryLabel, AutomationData.WAIT_TIME_3S);
        WebElement jobCategoryConfirmationPageValue = modal.getElementFromModal(step3JobCategoryValue, AutomationData.WAIT_TIME_3S);
        verifyInnerText(jobCategoryConfirmationPage, LocaleWeb.AddAuthorizedCardUser.jobCategoryLabelTXT, true);
        verifyInnerText(jobCategoryConfirmationPageValue, getJobCategory(), true);

        // job title
        if (getJobTitle() != null) {
            WebElement jobTitleConfirmationPage = modal.getElementFromModal(step3JobTitleLabel, AutomationData.WAIT_TIME_3S);
            WebElement jobTitleConfirmationPageValue = modal.getElementFromModal(step3JobTitleValue, AutomationData.WAIT_TIME_3S);
            verifyInnerText(jobTitleConfirmationPage, LocaleWeb.AddAuthorizedCardUser.reqConfJobTitleTXT, true);
            verifyInnerText(jobTitleConfirmationPageValue, getJobTitle(), true);
        }

        // job description
//        WebElement jobDescriptionConfirmationPage = modal.getElementFromModal(step3JobDescriptionLabel, AutomationData.WAIT_TIME_3S);
//        WebElement jobDescriptionConfirmationPageValue = modal.getElementFromModal(step3JobDescriptionValue, AutomationData.WAIT_TIME_3S);
//        verifyInnerText(jobDescriptionConfirmationPage, LocaleWeb.AddAuthorizedCardUser.reqConfJobDescriptionTXT, true);
//        verifyInnerText(jobDescriptionConfirmationPageValue, getJobDescription(), true);
//        scrollToElement(jobDescriptionConfirmationPageValue);

        // buttons
        WebElement gotItButton = modal.getElementFromModal(gotItBtn, AutomationData.WAIT_TIME_3S);
        verifyInnerText(gotItButton, LocaleWeb.AddAuthorizedCardUser.gotItBtnTXT, true);

        // set job title to nothing for next iteration
        setJobTitle(null);

    }

    @Override
    public void clickOnAuthorizedUserGotItBtnConfirmationPageUI() throws Exception {
        WebElement gotItButton = modal.getElementFromModal(gotItBtn, AutomationData.WAIT_TIME_3S);
        common.scrollAndClickElement(gotItButton);
    }

    @Override
    public void userVerifyAndClickOnAddAuthorizedUserLinkUI() throws Exception {
        WebElement addAuthUserLinkElement = findElementByAndTime(addAuthUserLink, AutomationData.WAIT_TIME_3S);
        verifyInnerText(addAuthUserLinkElement, LocaleWeb.AddAuthorizedCardUser.addAuthUserLinkTXT, true);
        common.scrollAndClickElement(addAuthUserLinkElement);
    }

    @Override
    public void clickOnAuthorizedUserCancelBtnInitialPageUI() throws Exception {
        WebElement cancelButton = modal.getElementFromModal(cancelBtn, AutomationData.WAIT_TIME_3S);
        common.scrollAndClickElement(cancelButton);
    }

    @Override
    public void validateBannerAndClickStayButtonInitialPageUI() throws Exception {
        Banner banner = new Banner(bannerAddAuthUser);

        // Check banner and click on stay
        WebElement bannerHeader = banner.getElementFromBanner(bannerAddAuthUserHeader, AutomationData.WAIT_TIME_1S);
        WebElement bannerHeaderProgress = banner.getElementFromBanner(bannerAddAuthUserProgress, AutomationData.WAIT_TIME_1S);
        WebElement bannerLeaveBtn = banner.getElementFromBanner(bannerAddAuthUserBtnLeave, AutomationData.WAIT_TIME_1S);
        WebElement bannerStayBtn = banner.getElementFromBanner(bannerAddAuthUserBtnStay, AutomationData.WAIT_TIME_1S);

        verifyInnerText(bannerHeader, LocaleWeb.AddAuthorizedCardUser.bannerHeaderTXT, true);
        verifyInnerText(bannerHeaderProgress, LocaleWeb.AddAuthorizedCardUser.bannerHeaderProgressTXT, true);
        verifyInnerText(bannerLeaveBtn, LocaleWeb.AddAuthorizedCardUser.bannerLeaveBtnTXT, true);
        verifyInnerText(bannerStayBtn, LocaleWeb.AddAuthorizedCardUser.bannerStayBtnTXT, true);

        bannerStayBtn.click();
    }

    @Override
    public void userClickOnLeaveButtonInitialPageUI() throws Exception {
        Banner banner = new Banner(bannerAddAuthUser);
        WebElement bannerLeaveBtn = banner.getElementFromBanner(bannerAddAuthUserBtnLeave, AutomationData.WAIT_TIME_1S);
        bannerLeaveBtn.click();
    }

    @Override
    public void clickOnRadioButtonDifferentAddressUI() throws Exception {
        WebElement diffAddressElement = modal.getElementFromModal(diffAddress, AutomationData.WAIT_TIME_3S);
        diffAddressElement.click();
    }

    @Override
    public void loadDataAuthorizedUser() throws Exception {

        try {
            Logger.logComment("Authorized user data setup");
            // set diff user Address
            setUserDiffAddress(AutomationData.randomCustomerAddress());
            // set user Address
            setUserAddress(common.getAddressFromProfile());
        } catch (Exception e) {
            Logger.logWarning("Exception in Authorized user setup");
            e.printStackTrace();
        }
    }


    private List<String> sortList(List<String> listToBeSorted) {

        Comparator<String> accentStringCaseIgnorantComparator = Comparator.comparing(o -> StringUtils.stripAccents(o), Comparator.naturalOrder());
        listToBeSorted = lowerCaseList(listToBeSorted);
        Collections.sort(listToBeSorted, accentStringCaseIgnorantComparator);

        return listToBeSorted;
    }

    private List<String> lowerCaseList(List<String> listData) {
        List<String> lowerCaseList = new ArrayList<>();
        listData.forEach((listItem) -> lowerCaseList.add(listItem.trim().toLowerCase()));
        return lowerCaseList;
    }
}
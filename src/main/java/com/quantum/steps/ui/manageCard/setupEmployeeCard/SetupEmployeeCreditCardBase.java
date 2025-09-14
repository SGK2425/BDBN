package com.quantum.steps.ui.manageCard.setupEmployeeCard;

import com.quantum.interfaces.SetupEmployeeCreditcardInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.DatePicker;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.openqa.selenium.By;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public abstract class SetupEmployeeCreditCardBase extends PageObject_Base implements SetupEmployeeCreditcardInterface {

    protected static String dateOfBirthSelected,firstNameEntered,middleInitialEntered,lastNameEntered,homeStreetAddressEntered,cityEntered,provinceSelected,postalCodeEntered,
            homePhoneNumEntered,businessPhoneNumEntered,extensionEntered ;

    private static final By setupEmployeeCardPageTitle = By.xpath("//h1[@id='setup-employee-step-1-inline-takeover-takeover-title']");
    // Setup Employee Card Step 1:
    private static final By step1Stepper = By.xpath("//fdc-stepper-group//span[contains(@class,'step label')]");
    private static final By step1StepperDetails = By.xpath(String.format("//span[contains(text(),'%s')]", LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCStep1StepperTxt));
    private static final By step1Header = By.xpath(String.format("//p[contains(text(),'%s')]", LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCStep1Header));
    private static final By step1RequiredTxt = By.xpath(String.format("//p[contains(text(),'%s')]", LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCRequiredTxt));
    private static final By step1FirstNameLabel = By.xpath("//fdc-input[@id='setup-employee-step-1-firstName']//label");
    private static final By step1FirstNameInputField = By.xpath("//fdc-input[@id='setup-employee-step-1-firstName']//input");
    private static final By step1MiddleInitialLabel = By.xpath("//fdc-input[@id='setup-employee-step-1-middleInitial']//label");
    private static final By step1MiddleInitialInputField = By.xpath("//fdc-input[@id='setup-employee-step-1-middleInitial']//input");
    private static final By step1LastNameLabel = By.xpath("//fdc-input[@id='setup-employee-step-1-lastName']//label");
    private static final By step1LastNameInputField = By.xpath("//fdc-input[@id='setup-employee-step-1-lastName']//input");
    private static final By step1HomeStNumLabel = By.xpath("//fdc-input[@id='setup-employee-step-1-address']//label");
    private static final By step1HomeStNumInputField = By.xpath("//fdc-input[@id='setup-employee-step-1-address']//input");
    private static final By step1CityLabel = By.xpath("//fdc-input[@id='setup-employee-step-1-city']//label");
    private static final By step1CityInputField = By.xpath("//fdc-input[@id='setup-employee-step-1-city']//input");
    private static final By step1ProvinceLabel = By.xpath("//fdc-dropdown[@id='setup-employee-step-1-province']//label");
    private static final By step1ProvinceDefaultValue = By.xpath(String.format("//fdc-dropdown[@id='setup-employee-step-1-province']//option[contains(text(),'%s')]",LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCProvinceDefaultTxt));
    private static final By step1ProvinceSelectXpath = By.xpath("//fdc-dropdown[@id='setup-employee-step-1-province']//select");
    private static final By step1PostalCodeLabel = By.xpath("//fdc-input[@id='setup-employee-step-1-postalcode']//label");
    private static final By step1PostalCodeInputField = By.xpath("//fdc-input[@id='setup-employee-step-1-postalcode']//input");
    private static final By step1HomePhoneLabel = By.xpath("//fdc-input[@id='setup-employee-step-1-homeTelephone']//label");
    private static final By step1HomePhoneInputField = By.xpath("//fdc-input[@id='setup-employee-step-1-homeTelephone']//input");
    private static final By step1BusinessPhoneLabel = By.xpath("//fdc-input[@id='setup-employee-step-1-businessTelephone']//label");
    private static final By step1BusinessPhoneInputField = By.xpath("//fdc-input[@id='setup-employee-step-1-businessTelephone']//input");
    private static final By step1ExtensionLabel = By.xpath("//fdc-input[@id='setup-employee-step-1-businessTelephoneExt']//label");
    private static final By step1ExtensionInputField = By.xpath("//fdc-input[@id='setup-employee-step-1-businessTelephoneExt']//input");
    private static final By step1DateOfBirthLabel = By.xpath("//fdc-date-picker[@id='setup-employee-step-1-dateOfBirth']//label");
    private static final By step1DateOfBirthInputField = By.xpath("//fdc-date-picker[@id='setup-employee-step-1-dateOfBirth']//input");
    private static final By step1CalloutHeader = By.xpath("//fdc-info-bar//div[contains(@class,'fdc-subtitle1')]");
    private static final By stepCalloutBodyTxt = By.xpath("//fdc-info-bar//p[contains(@class,'fdc-body1')]");
    private static final By step1DatePickerBtn = By.xpath("//button[@class='icon-button medium widget-trigger']");
    //Setup Employee Cards Step 1 Inline and Top Notification Error Locators
    private static final By topNotificationHeader = By.xpath("//app-inline-error-summary//div[@class='fdc-subtitle2 bold']");
    private static final By topNotificationBody = By.xpath("//app-inline-error-summary//p[@class='fdc-subtitle2 ng-star-inserted']");
    private static final By topNotificationMissingFirstNameError = By.xpath(String.format("//fdc-notification-banner//span[contains(text(),\"%s\")]",LocaleWeb.SetupEmployeeCreditCard.missingEmployeeFirstNameErr));
    private static final By topNotificationMissingLastNameError = By.xpath(String.format("//fdc-notification-banner//span[contains(text(),\"%s\")]",LocaleWeb.SetupEmployeeCreditCard.missingEmployeeLastNameErr));
    private static final By topNotificationMissingAddressError = By.xpath(String.format("//fdc-notification-banner//span[contains(text(),\"%s\")]",LocaleWeb.SetupEmployeeCreditCard.missingEmployeeAddressErr));
    private static final By topNotificationMissingCityError = By.xpath(String.format("//fdc-notification-banner//span[contains(text(),\"%s\")]",LocaleWeb.SetupEmployeeCreditCard.missingEmployeeCityErr));
    private static final By topNotificationMissingProvinceError = By.xpath(String.format("//fdc-notification-banner//span[contains(text(),\"%s\")]",LocaleWeb.SetupEmployeeCreditCard.missingEmployeeProvinceErr));
    private static final By topNotificationMissingPostalCodeError = By.xpath(String.format("//fdc-notification-banner//span[contains(text(),\"%s\")]",LocaleWeb.SetupEmployeeCreditCard.missingEmployeePostalCodeErr));
    private static final By topNotificationMissingHomeNumError = By.xpath(String.format("//fdc-notification-banner//span[contains(text(),\"%s\")]",LocaleWeb.SetupEmployeeCreditCard.missingEmployeeHomeNumErr));
    private static final By topNotificationMissingBusnNumError = By.xpath(String.format("//fdc-notification-banner//span[contains(text(),\"%s\")]",LocaleWeb.SetupEmployeeCreditCard.missingEmployeeBsnNumErr));
    private static final By topNotificationMissingDOBError = By.xpath(String.format("//fdc-notification-banner//span[contains(text(),\"%s\")]",LocaleWeb.SetupEmployeeCreditCard.missingEmployeeDOBErr));
    private static final By firstNameInlineErrorXpath = By.xpath("//fdc-input[@id='setup-employee-step-1-firstName']//span");
    private static final By lastNameInlineErrorXpath = By.xpath("//fdc-input[@id='setup-employee-step-1-lastName']//span");
    private static final By addressInlineErrorXpath = By.xpath("//fdc-input[@id='setup-employee-step-1-address']//span");
    private static final By cityInlineErrorXpath = By.xpath("//fdc-input[@id='setup-employee-step-1-city']//span");
    private static final By provinceInlineErrorXpath = By.xpath("//fdc-dropdown[@id='setup-employee-step-1-province']//span[contains(@id,'inline-error')]");
    private static final By postalCodeInlineErrorXpath = By.xpath("//fdc-input[@id='setup-employee-step-1-postalcode']//span");
    private static final By homePhoneNumInlineErrorXpath = By.xpath("//fdc-input[@id='setup-employee-step-1-homeTelephone']//span");
    private static final By businessNumInlineErrorXpath = By.xpath("//fdc-input[@id='setup-employee-step-1-businessTelephone']//span");
    private static final By dateOfBirthInlineErrorXpath = By.xpath("//fdc-date-picker[@id='setup-employee-step-1-dateOfBirth']//span[contains(@id,'datepickerError')]");
    private static String invalidDate = "13/99/2022";
    private static String wrongDate = "2022/12/31";
    private static String wrongPhoneNum = "as1234";
    private static String invalidPhoneNum = "12345";
    private static String invalidPostalCode = "1AS42";
    private static String specialCharInput = "!@#$%";
    //Setup Employee Card Step 2 Locators
    private static final By step2HeaderXpath = By.xpath("//h1[@id='setup-employee-step-2-title']");
    private static final By step2RequestBodyTxtXpath = By.xpath("(//p[@id='setup-employee-step-2-field-title'])[1]");
    private static final By step2EmployeeContactInfoTitle = By.xpath("(//p[@id='setup-employee-step-2-field-title'])[2]");
    private static final By step2FirstNameLabel = By.xpath("//div[@id='setup-employee-step-2-first-name-label']");
    private static final By step2MiddleInitialLabel = By.xpath("//div[@id='setup-employee-step-2setup-employee-middle-initial-label']");
    private static final By step2LastNameLabel = By.xpath("//div[@id='setup-employee-step-2setup-employee-last-name-label']");
    private static final By step2AddressLabel = By.xpath("//div[@id='setup-employee-step-2setup-employee-address-label']");
    private static final By step2CityLabel = By.xpath("//div[@id='setup-employee-step-2setup-employee-city-label']");
    private static final By step2ProvinceLabel = By.xpath("//div[@id='setup-employee-step-2setup-employee-province-label']");
    private static final By step2PostalCodeLabel = By.xpath("//div[@id='setup-employee-step-2setup-employee-postal-code-label']");
    private static final By step2HomePhoneLabel = By.xpath("//div[@id='setup-employee-step-2setup-employee-home-telephone-label']");
    private static final By step2BsnPhoneLabel = By.xpath("//div[@id='setup-employee-step-2setup-employee-business-telephone-label']");
    private static final By step2DOBLabel = By.xpath("//div[@id='setup-employee-step-2setup-employee-date-of-birth-label']");
    private static final By step2EditBtn = By.xpath("//fdc-button[@id='setup-employee-step-2-inline-takeover-takeover-secondary-button']//button");
    //Setup Employee Card Step 3 Locators
    private static final By step3BodyHeaderXpath = By.xpath("//div[@id='setup-employee-step-3-title']");
    private static final By step3SuccessMsgXpath = By.xpath("//div[contains(@class,'fdc-title2')]");
    private static final By step3EmployeeInfoTitleXpath = By.xpath("//p[contains(@class,'fdc-title1')]");
    private static final By step3FirstNameLabel = By.xpath("//div[@id='setup-employee-step-3-first-name-label']");
    private static final By step3MiddleInitialLabel = By.xpath("//div[@id='setup-employee-step-3-middle-initial-label']");
    private static final By step3LastNameLabel = By.xpath("//div[@id='setup-employee-step-3-last-name-label']");
    private static final By step3AddressLabel = By.xpath("//div[@id='setup-employee-step-3-address-label']");
    private static final By step3CityLabel = By.xpath("//div[@id='setup-employee-step-3-city-label']");
    private static final By step3ProvinceLabel = By.xpath("//div[@id='setup-employee-step-3-province-label']");
    private static final By step3PostalCodeLabel = By.xpath("//div[@id='setup-employee-step-3-postal-code-label']");
    private static final By step3HomePhoneLabel = By.xpath("//div[@id='setup-employee-step-3-home-telephone-label']");
    private static final By step3BsnPhoneLabel = By.xpath("//div[@id='setup-employee-step-3-business-telephone-label']");
    private static final By step3DOBLabel = By.xpath("//div[@id='setup-employee-step-3-date-of-birth-label']");
    private List<Takeover> takeovers =
            List.of(new Takeover(By.xpath("//app-setup-employee-step0//div[contains(@class,'inline-takeover')]"), 3),
                    new Takeover(By.xpath("//app-setup-employee-step1//div[contains(@class,'inline-takeover')]"), 3),
                    new Takeover(By.xpath("//app-setup-employee-step2//div[contains(@class,'inline-takeover')]"), 3),
                    new Takeover(By.xpath("//app-setup-employee-step3//div[contains(@class,'inline-takeover')]"), 3));

    private static List<By> stepLabelBys =
            List.of(By.id("setup-employee-step-1-inline-takeover-takeover-stepper-step-label"),
                    By.id("setup-employee-step-1-inline-takeover-takeover-stepper-step-label"),
                    By.id("setup-employee-step-2-inline-takeover-takeover-stepper-step-label"),
                    By.id("setup-employee-step-3-takeover-takeover-stepper-step-label"));

    private static List<By> primaryButtonBys =
            List.of(By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='setup-employee-step-1-inline-takeover-takeover-primary-button']//button"),
                    By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='setup-employee-step-1-inline-takeover-takeover-primary-button']//button"),
                    By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='setup-employee-step-2-inline-takeover-takeover-primary-button']//button"),
                    By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='setup-employee-step-3-takeover-takeover-primary-button']//button"));

    private static List<By> cancelButtonsBys =
            List.of(By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='setup-employee-step-1-inline-takeover-takeover-bottom-link']"),
                    By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='setup-employee-step-1-inline-takeover-takeover-bottom-link']"),
                    By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='setup-employee-step-2-inline-takeover-takeover-bottom-link']"));

    /**
     * Verify User is Step X of Setup Employee Card flow
     * @param currentStep
     * @throws Exception
     */
    @Override
    public void verifyUserIsOnStepXOfSetupEmployeeCard(int currentStep) throws Exception {
        Logger.logAction(String.format("Verifying the stepper on Step - %s of Cancel Employee Card",currentStep));
        waitForAnElementPresenceToBeLocatedBy(stepLabelBys.get(currentStep), AutomationData.WAIT_TIME_30S);
        takeovers.get(currentStep).verifyStepTextOnStepX(currentStep,
                stepLabelBys.get(currentStep),
                LocaleWeb.TakeoverThreeSteps.stepProgressBarText);
    }

    /**
     * Verify the content on Setup Employee Creditcard Step 1.
     * @throws Exception
     */
    @Override
    public void verifyContentOnSetupEmployeeCardStep1() throws Exception {
        Logger.logAction("Verifying the content on Set up employee cards Step 1 ");
        //Page Title and Stepper details
        accountSummary.verifyTextByLocatorAndExpectedText(setupEmployeeCardPageTitle,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCPageTitle);
        accountSummary.verifyTextByLocatorAndExpectedText(step1Stepper,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCStep1Stepper);
        accountSummary.verifyTextByLocatorAndExpectedText(step1StepperDetails,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCStep1StepperTxt);
        //Header and All the field labels
        accountSummary.verifyTextByLocatorAndExpectedText(step1Header,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCStep1Header);
        accountSummary.verifyTextByLocatorAndExpectedText(step1RequiredTxt,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCRequiredTxt);
        accountSummary.verifyTextByLocatorAndExpectedText(step1FirstNameLabel,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCFirstNameLabel);
        accountSummary.verifyTextByLocatorAndExpectedText(step1MiddleInitialLabel,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCMiddleInitialLabel);
        accountSummary.verifyTextByLocatorAndExpectedText(step1LastNameLabel,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCLastNameLabel);
        accountSummary.verifyTextByLocatorAndExpectedText(step1HomeStNumLabel,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCHomeAddressLabel);
        accountSummary.verifyTextByLocatorAndExpectedText(step1CityLabel,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCCityLabel);
        accountSummary.verifyTextByLocatorAndExpectedText(step1ProvinceLabel,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCProvinceLabel);
        accountSummary.verifyTextByLocatorAndExpectedText(step1ProvinceDefaultValue,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCProvinceDefaultTxt);
        accountSummary.verifyTextByLocatorAndExpectedText(step1PostalCodeLabel,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCPostalCodeLabel);
        accountSummary.verifyTextByLocatorAndExpectedText(step1HomePhoneLabel,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCHomePhoneLabel);
        accountSummary.verifyTextByLocatorAndExpectedText(step1BusinessPhoneLabel,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCBusinessPhoneLabel);
        accountSummary.verifyTextByLocatorAndExpectedText(step1ExtensionLabel,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCExtensionLabel);
        accountSummary.verifyTextByLocatorAndExpectedText(step1DateOfBirthLabel,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCDOBLabel);
        accountSummary.verifyTextByLocatorAndExpectedText(step1CalloutHeader,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCalloutHeader);
        accountSummary.verifyTextByLocatorAndExpectedText(stepCalloutBodyTxt,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCalloutBody);
        //CTA's
        accountSummary.verifyTextByLocatorAndExpectedText(primaryButtonBys.get(1),LocaleWeb.SetupEmployeeCreditCard.setupEmployeeContinueBtn);
        accountSummary.verifyTextByLocatorAndExpectedText(cancelButtonsBys.get(1),LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCancelBtn);
    }

    /**
     * Click "Leave" CTA of Cancel Banner on Step x of Setup Employee Card page
     * @throws Exception
     * @param currentStep
     */
    @Override
    public void clickOnLeaveButtonSetupEmployeeCardStepX(int currentStep) throws Exception{
        Logger.logAction(String.format("Clicking on Leave button on Step %s of Setup Employee Card",currentStep));
        takeovers.get(currentStep).clickOnLeaveButton();
    }

    /**
     * Click "Stay" CTA of Cancel Banner on Step x of Setup Employee Card page
     * @throws Exception
     * @param currentStep
     */
    @Override
    public void clickOnStayButtonSetupEmployeeCardStepX(int currentStep) throws Exception{
        Logger.logAction(String.format("Clicking on Stay button on Step %s of Setup Employee Card",currentStep));
        takeovers.get(currentStep).clickOnStayButton();
    }

    /**
     * Click "Cancel" CTA on Step x of Setup Employee Card page
     * @throws Exception
     * @param currentStep
     */
    @Override
    public void clickOnCancelButtonSetupEmployeeCardStepX(int currentStep) throws Exception{
        Logger.logAction(String.format("Clicking on Cancel button on Step %s of Setup Employee Card",currentStep));
        takeovers.get(currentStep).clickOnExitButton(cancelButtonsBys.get(currentStep));
    }

    /**
     * Verifying Cancel banner content on Step x of Setup employee cards page
     * @param currentStep
     * @throws Exception
     */
    @Override
    public void verifyCancelBannerSetupEmployeeCardStepX(int currentStep) throws Exception{
        Logger.logAction(String.format("Verifying the content of Cancel Banner Warning %s of Setup Employee Card",currentStep));
        takeovers.get(currentStep).verifyConfirmCancellationHeader(
                GlobalsWeb.takeoverConfirmCancellationHeaderBy,
                LocaleWeb.TakeoverThreeSteps.confirmCancellationHeader);
        takeovers.get(currentStep).verifyConfirmCancellationInstructions(
                GlobalsWeb.takeoverConfirmCancellationInstructionsBy,
                LocaleWeb.TakeoverThreeSteps.confirmCancellationInstructions);
        takeovers.get(currentStep).verifyConfirmCancellationLeaveButton(
                GlobalsWeb.takeoverConfirmCancellationLeaveButtonBy,
                LocaleWeb.TakeoverThreeSteps.confirmCancellationLeaveButtonText);
        takeovers.get(currentStep).verifyConfirmCancellationStayButton(
                GlobalsWeb.takeoverConfirmCancellationStayButtonBy,
                LocaleWeb.TakeoverThreeSteps.confirmCancellationStayButtonText);
    }

    /**
     * User clicks Primary button on Setup Employee Cards Step X
     * @param currentStep
     * @throws Exception
     */
    @Override
    public void clickPrimaryButtonOnStepX(int currentStep) throws Exception{
        Logger.logAction(String.format("Clicking on Primary button on Step - %s of Setup Employee Cards",currentStep));
        waitForAnElementPresenceToBeLocatedBy(primaryButtonBys.get(currentStep),AutomationData.WAIT_TIME_30S);
        takeovers.get(currentStep).clickOnPrimaryButton(primaryButtonBys.get(currentStep));
    }

    /**
     * User enters valid data in Setup Employee cards form on Step 1
     * @throws Exception
     */
    @Override
    public void userEntersValidDataOnSetupEmployeeCardsStep1() throws Exception {
        Logger.logAction("Entering valid data for Setup Employee cards fields on Step 1");
        Logger.logComment("Entering First Name in Setup Employee Card Step 1");
        firstNameEntered = AutomationData.getFakeData().name().firstName();
        clearAndSendKeysToTextBox(step1FirstNameInputField,firstNameEntered,18);

        Logger.logComment("Entering Middle Initial in Setup Employee Card Step 1");
        middleInitialEntered = AutomationData.getFakeData().name().nameWithMiddle();
        clearAndSendKeysToTextBox(step1MiddleInitialInputField,middleInitialEntered,2);

        Logger.logComment("Entering Last Name in Setup Employee Card Step 1");
        lastNameEntered = AutomationData.getFakeData().name().lastName();
        clearAndSendKeysToTextBox(step1LastNameInputField,lastNameEntered,16);

        Logger.logComment("Entering Home Street Address in Setup Employee Card Step 1");
        homeStreetAddressEntered= AutomationData.getFakeData().address().streetAddress();
        clearAndSendKeysToTextBox(step1HomeStNumInputField,homeStreetAddressEntered,23);

        Logger.logComment("Entering City in Setup Employee Card Step 1");
        cityEntered = AutomationData.getFakeData().address().city();
        clearAndSendKeysToTextBox(step1CityInputField,cityEntered,25);

        Logger.logComment("Selecting Province in Setup Employee Card Step 1");
        provinceSelected = LocaleWeb.Provinces.provinces.get(ON);
        selectDropdownByVisibleText(step1ProvinceSelectXpath,provinceSelected);

        Logger.logComment("Entering Postal Code in Setup Employee Card Step 1");
        postalCodeEntered = AutomationData.getFakeData().expression("S2S2S2");
        clearAndSendKeysToTextBox(step1PostalCodeInputField,postalCodeEntered,6);

        Logger.logComment("Entering Home Phone Number in Setup Employee Card Step 1");
        homePhoneNumEntered = AutomationData.getFakeData().phoneNumber().subscriberNumber(10);
        clearAndSendKeysToTextBox(step1HomePhoneInputField,homePhoneNumEntered,10);

        Logger.logComment("Entering Business Phone Number in Setup Employee Card Step 1");
        businessPhoneNumEntered = AutomationData.getFakeData().phoneNumber().subscriberNumber(10);
        clearAndSendKeysToTextBox(step1BusinessPhoneInputField,businessPhoneNumEntered,10);

        Logger.logComment("Entering Business Extension Number in Setup Employee Card Step 1");
        extensionEntered = AutomationData.getFakeData().phoneNumber().extension();
        clearAndSendKeysToTextBox(step1ExtensionInputField,extensionEntered,4);

        Logger.logComment("Selecting Date of Birth in Setup Employee Card Step 1");
        selectDateInSetupEmployeeCardsForm();
    }

    /**
     * User selects Date of Birth in Setup Employee Cards form
     * @throws Exception
     */
    @Override
    public void selectDateInSetupEmployeeCardsForm() throws Exception {
        //Select Valid Date from the Calendar:
        Logger.logComment("Selecting Date of Birth from the Calendar");
        findElementByAndTime(step1DatePickerBtn, AutomationData.WAIT_TIME_3S).click();
        LocalDate ldtNow = LocalDate.now();
        DateTimeFormatter dtf;
        dtf = DateTimeFormatter.ofPattern("MM/dd/YYYY");
        DatePicker dp = new DatePicker(GlobalsWeb.datePickerLongTerm, GlobalsWeb.leftArrowLongTerm, GlobalsWeb.rightArrowLongTerm,
                GlobalsWeb.selectableLongTermDate, GlobalsWeb.selectableLongTermAttribute, GlobalsWeb.datePickerCloseBtn, AutomationData.WAIT_TIME_3S);
        dateOfBirthSelected = common.getFormattedDateFromLocalDate(ldtNow.minusYears(20), dtf);
        dp.longTermSelectDate(dateOfBirthSelected);
    }

    /**
     * Verify Errors on Set up Employee Cards Step 1
     * @throws Exception
     */
    @Override
    public void verifyErrorsOnSetupEmployeeCardsStep1() throws Exception {
        //Verifying Mandatory fields Top Notification Errors
        Logger.logComment("Verifying Top-notification Errors on Setup Employee Card Step 1 page");
        common.verifyTextByLocatorAndExpectedText(topNotificationHeader,LocaleWeb.TraceACheque.traceAChequeErrBannerHeader);
        common.verifyTextByLocatorAndExpectedText(topNotificationBody,LocaleWeb.TraceACheque.traceAChequeErrBannerTxt);
        common.verifyTextByLocatorAndExpectedText(topNotificationMissingFirstNameError,LocaleWeb.SetupEmployeeCreditCard.missingEmployeeFirstNameErr);
        common.verifyTextByLocatorAndExpectedText(topNotificationMissingLastNameError,LocaleWeb.SetupEmployeeCreditCard.missingEmployeeLastNameErr);
        common.verifyTextByLocatorAndExpectedText(topNotificationMissingAddressError,LocaleWeb.SetupEmployeeCreditCard.missingEmployeeAddressErr);
        common.verifyTextByLocatorAndExpectedText(topNotificationMissingCityError,LocaleWeb.SetupEmployeeCreditCard.missingEmployeeCityErr);
        common.verifyTextByLocatorAndExpectedText(topNotificationMissingProvinceError,LocaleWeb.SetupEmployeeCreditCard.missingEmployeeProvinceErr);
        common.verifyTextByLocatorAndExpectedText(topNotificationMissingPostalCodeError,LocaleWeb.SetupEmployeeCreditCard.missingEmployeePostalCodeErr);
        common.verifyTextByLocatorAndExpectedText(topNotificationMissingHomeNumError,LocaleWeb.SetupEmployeeCreditCard.missingEmployeeHomeNumErr);
        common.verifyTextByLocatorAndExpectedText(topNotificationMissingBusnNumError,LocaleWeb.SetupEmployeeCreditCard.missingEmployeeBsnNumErr);
        common.verifyTextByLocatorAndExpectedText(topNotificationMissingDOBError,LocaleWeb.SetupEmployeeCreditCard.missingEmployeeDOBErr);

        //Verifying Mandatory fields Inline Errors
        Logger.logComment("Verifying Inline Errors on Setup Employee Card Step 1 page");
        common.verifyTextByLocatorAndExpectedText(firstNameInlineErrorXpath,LocaleWeb.SetupEmployeeCreditCard.missingEmployeeFirstNameErr);
        common.verifyTextByLocatorAndExpectedText(lastNameInlineErrorXpath,LocaleWeb.SetupEmployeeCreditCard.missingEmployeeLastNameErr);
        common.verifyTextByLocatorAndExpectedText(addressInlineErrorXpath,LocaleWeb.SetupEmployeeCreditCard.missingEmployeeAddressErr);
        common.verifyTextByLocatorAndExpectedText(cityInlineErrorXpath,LocaleWeb.SetupEmployeeCreditCard.missingEmployeeCityErr);
        common.verifyTextByLocatorAndExpectedText(provinceInlineErrorXpath,LocaleWeb.SetupEmployeeCreditCard.missingEmployeeProvinceErr);
        common.verifyTextByLocatorAndExpectedText(postalCodeInlineErrorXpath,LocaleWeb.SetupEmployeeCreditCard.missingEmployeePostalCodeErr);
        common.verifyTextByLocatorAndExpectedText(homePhoneNumInlineErrorXpath,LocaleWeb.SetupEmployeeCreditCard.missingEmployeeHomeNumErr);
        common.verifyTextByLocatorAndExpectedText(businessNumInlineErrorXpath,LocaleWeb.SetupEmployeeCreditCard.missingEmployeeBsnNumErr);
        common.verifyTextByLocatorAndExpectedText(dateOfBirthInlineErrorXpath,LocaleWeb.SetupEmployeeCreditCard.missingEmployeeDOBErr);

        //First Name Invalid Input Error Validation
        Logger.logComment("Verifying Special Character input Inline and Top-notification errors on First name input field");
        clearAndSendKeysToTextBox(step1FirstNameInputField,specialCharInput,18,true);
        clickPrimaryButtonOnStepX(1);
        common.verifyTextByLocatorAndExpectedText(firstNameInlineErrorXpath,LocaleWeb.AddAuthorizedCardUser.firstNameErrorOnlyChars);
        clearTextBox(step1FirstNameInputField,10,true);

        //Last Name Invalid Input Error Validation
        Logger.logComment("Verifying Special Character input Inline and Top-notification errors on Last name input field");
        clearAndSendKeysToTextBox(step1LastNameInputField,specialCharInput,18,true);
        clickPrimaryButtonOnStepX(1);
        common.verifyTextByLocatorAndExpectedText(lastNameInlineErrorXpath,LocaleWeb.AddAuthorizedCardUser.firstNameErrorOnlyChars);
        clearTextBox(step1LastNameInputField,10,true);

        //Home Address Invalid Input Error Validation
        Logger.logComment("Verifying Special Character input Inline and Top-notification errors on Home Address input field");
        clearAndSendKeysToTextBox(step1HomeStNumInputField,specialCharInput,30,true);
        clickPrimaryButtonOnStepX(1);
        common.verifyTextByLocatorAndExpectedText(addressInlineErrorXpath,LocaleWeb.AddAuthorizedCardUser.cityErrorOnlyChars);
        clearTextBox(step1HomeStNumInputField,30,true);

        //City Invalid Input Error Validation
        Logger.logComment("Verifying Special Character input Inline and Top-notification errors on City input field");
        clearAndSendKeysToTextBox(step1CityInputField,specialCharInput,25,true);
        clickPrimaryButtonOnStepX(1);
        common.verifyTextByLocatorAndExpectedText(cityInlineErrorXpath,LocaleWeb.AddAuthorizedCardUser.cityErrorOnlyChars);
        clearTextBox(step1CityInputField,25,true);

        //Invalid Date-Format Error Validation
        Logger.logComment("Verifying Invalid date-format Inline Error");
        clearAndSendKeysToTextBox(step1DateOfBirthInputField,invalidDate,10,true);
        clickPrimaryButtonOnStepX(1);
        common.verifyTextByLocatorAndExpectedText(dateOfBirthInlineErrorXpath,LocaleWeb.TraceACheque.traceAChequeInvalidDateErr);

        //Wrong Date-Format Error Validation
        Logger.logComment("Verifying Wrong Date-format Inline and Top-Notification Error");
        clearAndSendKeysToTextBox(step1DateOfBirthInputField,wrongDate,10,true);
        clickPrimaryButtonOnStepX(1);
        common.verifyTextByLocatorAndExpectedText(dateOfBirthInlineErrorXpath,LocaleWeb.TraceACheque.traceAChequeDateFormatErr);
        clearTextBox(step1DateOfBirthInputField,10,true);

        //Future Date Input Error Validation
        Logger.logComment("Verifying Future Date-format Inline and Top-Notification Error");
        String futureDate = null;
        Calendar calendar = Calendar.getInstance();
        LocalDate date = common.getLocalDate(calendar.getTime());
        futureDate= common.getFormattedDateFromLocalDate(date.plusYears(1), DateTimeFormatter.ofPattern("MM/dd/yyyy", Locale.CANADA));
        if (LocaleWeb.isFrench()) {
            futureDate = common.getFormattedDateFromLocalDate(date.plusYears(1),DateTimeFormatter.ofPattern("dd/MM/yyyy",Locale.CANADA_FRENCH));
        }
        clearAndSendKeysToTextBox(step1DateOfBirthInputField,futureDate,10,true);
        clickPrimaryButtonOnStepX(1);
        common.verifyTextByLocatorAndExpectedText(dateOfBirthInlineErrorXpath, LocaleWeb.SetupEmployeeCreditCard.futureDateErrorMsg);
        clearTextBox(step1DateOfBirthInputField,10,true);

        //Home Phone Number Invalid Input Error Validation
        Logger.logComment("Verifying Home Phone number Wrong-Format Inline and Top-Notification Errors");
        clearAndSendKeysToTextBox(step1HomePhoneInputField,wrongPhoneNum,10,true);
        clickPrimaryButtonOnStepX(1);
        common.verifyTextByLocatorAndExpectedText(homePhoneNumInlineErrorXpath,LocaleWeb.SetupEmployeeCreditCard.wrongFormatHomePhoneNumErrorMsg);

        Logger.logComment("Verifying Home Phone number Invalid-Format Inline and Top-Notification Errors");
        clearAndSendKeysToTextBox(step1HomePhoneInputField,invalidPhoneNum,10,true);
        clickPrimaryButtonOnStepX(1);
        common.verifyTextByLocatorAndExpectedText(homePhoneNumInlineErrorXpath,LocaleWeb.SetupEmployeeCreditCard.invalidFormatPhoneNumErrorMsg);
        clearTextBox(step1HomePhoneInputField,10,true);
        //Business Phone Number Invalid Input Error validation
        Logger.logComment("Verifying Business Phone number Wrong-Format Inline and Top-Notification Errors");
        clearAndSendKeysToTextBox(step1BusinessPhoneInputField,wrongPhoneNum,10,true);
        clickPrimaryButtonOnStepX(1);
        common.verifyTextByLocatorAndExpectedText(businessNumInlineErrorXpath,LocaleWeb.SetupEmployeeCreditCard.wrongFormatBusnPhoneNumErrorMsg);

        Logger.logComment("Verifying Home Phone number Invalid-Format Inline and Top-Notification Errors");
        clearAndSendKeysToTextBox(step1BusinessPhoneInputField,invalidPhoneNum,10,true);
        clickPrimaryButtonOnStepX(1);
        common.verifyTextByLocatorAndExpectedText(businessNumInlineErrorXpath,LocaleWeb.SetupEmployeeCreditCard.invalidFormatPhoneNumErrorMsg);

        //Postal Code error validation
        Logger.logComment("Verifying Invalid Postal Code Inline and Top-Notification Errors");
        clearAndSendKeysToTextBox(step1PostalCodeInputField,invalidPostalCode,6,true);
        common.verifyTextByLocatorAndExpectedText(postalCodeInlineErrorXpath,LocaleWeb.AddAuthorizedCardUser.postalErrorFormat);
    }

    /**
     * Verify the content on Set up employee cards Step 2
     * @throws Exception
     */
    @Override
    public void verifyContentOnSetupEmployeeCardStep2() throws Exception {
        //Verifying Content on Setup Employee Card Step 2 page
        Logger.logAction("Checking the Content on Setup Employee Card Step 2");
        common.verifyTextByLocatorAndExpectedText(step2HeaderXpath,LocaleWeb.SetupEmployeeCreditCard.step2HeaderText);
        common.verifyTextByLocatorAndExpectedText(step2RequestBodyTxtXpath,LocaleWeb.SetupEmployeeCreditCard.step2RequestBodyText);
        common.verifyTextByLocatorAndExpectedText(step2EmployeeContactInfoTitle,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCStep1Header);
        common.verifyTextByLocatorAndExpectedText(step2FirstNameLabel,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCFirstNameLabel);
        common.verifyTextByLocatorAndExpectedText(step2MiddleInitialLabel,LocaleWeb.SetupEmployeeCreditCard.step2MiddleInitialLabel);
        common.verifyTextByLocatorAndExpectedText(step2LastNameLabel,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCLastNameLabel);
        common.verifyTextByLocatorAndExpectedText(step2AddressLabel,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCHomeAddressLabel);
        common.verifyTextByLocatorAndExpectedText(step2CityLabel,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCCityLabel);
        common.verifyTextByLocatorAndExpectedText(step2ProvinceLabel,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCProvinceLabel);
        common.verifyTextByLocatorAndExpectedText(step2PostalCodeLabel,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCPostalCodeLabel);
        common.verifyTextByLocatorAndExpectedText(step2HomePhoneLabel,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCHomePhoneLabel);
        common.verifyTextByLocatorAndExpectedText(step2BsnPhoneLabel,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCBusinessPhoneLabel);
        common.verifyTextByLocatorAndExpectedText(step2DOBLabel,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCDOBLabel);
    }

    /**
     * Click on Edit Button on Setup Employee Cards Step 2
     * @throws Exception
     */
    @Override
    public void clickOnEditInSetupEmployeeCardStep2() throws Exception {
        Logger.logAction("Clicking on Edit CTA on Setup Employee Cards Step 2");
        clickElement(step2EditBtn);
    }

    /**
     * Verify the Content on Setup Employee Cards Step 3
     * @throws Exception
     */
    @Override
    public void verifyContentOnSetupEmployeeCardStep3() throws Exception {
        //Verifying Content on Setup Employee Cards Step 3
        Logger.logAction("Checking the Content on Setup Employee Cards Step 3");
        common.verifyTextByLocatorAndExpectedText(step3BodyHeaderXpath,LocaleWeb.SetupEmployeeCreditCard.step3BodyHeader);
        common.verifyTextByLocatorAndExpectedText(step3SuccessMsgXpath,LocaleWeb.SetupEmployeeCreditCard.step3SuccessMsg);
        common.verifyTextByLocatorAndExpectedText(step3EmployeeInfoTitleXpath,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCStep1Header);
        common.verifyTextByLocatorAndExpectedText(step3FirstNameLabel,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCFirstNameLabel);
        common.verifyTextByLocatorAndExpectedText(step3MiddleInitialLabel,LocaleWeb.SetupEmployeeCreditCard.step2MiddleInitialLabel);
        common.verifyTextByLocatorAndExpectedText(step3LastNameLabel,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCLastNameLabel);
        common.verifyTextByLocatorAndExpectedText(step3AddressLabel,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCHomeAddressLabel);
        common.verifyTextByLocatorAndExpectedText(step3CityLabel,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCCityLabel);
        common.verifyTextByLocatorAndExpectedText(step3ProvinceLabel,LocaleWeb.SetupEmployeeCreditCard.step3ProvinceLabel);
        common.verifyTextByLocatorAndExpectedText(step3PostalCodeLabel,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCPostalCodeLabel);
        common.verifyTextByLocatorAndExpectedText(step3HomePhoneLabel,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCHomePhoneLabel);
        common.verifyTextByLocatorAndExpectedText(step3BsnPhoneLabel,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCBusinessPhoneLabel);
        common.verifyTextByLocatorAndExpectedText(step3DOBLabel,LocaleWeb.SetupEmployeeCreditCard.setupEmployeeCCDOBLabel);
    }
}
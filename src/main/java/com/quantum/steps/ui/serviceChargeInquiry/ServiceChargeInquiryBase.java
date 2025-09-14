package com.quantum.steps.ui.serviceChargeInquiry;

import com.quantum.interfaces.ServiceChargeInquiryInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.ui.globals.freddy.DatePicker;
import com.quantum.steps.ui.globals.freddy.ElementInLineErrors;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.openqa.selenium.By;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public abstract class ServiceChargeInquiryBase extends PageObject_Base implements ServiceChargeInquiryInterface {

    protected ThreadLocal<String> accountSelected = new ThreadLocal<>();
    protected ThreadLocal<List<String>> acctList = new ThreadLocal<>();
    protected ThreadLocal<LocalDate> dateSelected = new ThreadLocal<>();
    protected ThreadLocal<String> amountEntered = new ThreadLocal<>();
    private static String invalidData = "SDsd!@#!@#";
    private static String invalidAmount = "0.0001";
    private static String invalidDate = "32/32/0001";
    private static String invalidDateFormat = "2022/12/00";
    private static String pastDate ="01/01/2000";

    private final By serviceChargeInquiryPageTitle = By.xpath(String.format("//app-inline-takeover//span[contains(text(),'%s')]", LocaleWeb.BankingServices.serviceChargeInquiryTile));

    // Service Charge Inquiry - Step 1
    private final By step1ServiceChargeInquiryBodyBy = By.xpath("//*[@class='takeover-body']");
    private final By step1ServiceChargeInquiryYourAccountFDCSelectBy = By.xpath(".//fdc-dropdown[@formcontrolname='account']");
    private final By step1ServiceChargeInquiryYourAccountFDCSelectDropDownBy = By.xpath(".//select[contains(@class,'select')]");
    private final By step1Stepper = By.xpath("//fdc-stepper-group//span[contains(@class,'step label')]");
    private final By step1StepperDetails = By.xpath(String.format("//span[contains(text(),'%s')]", LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryStepperDetails));
    private final By step1NotificationTxt = By.xpath("//p[contains(@class,'fdc-body1')]");
    private final By step1OptionalTxt = By.xpath("//app-service-charge-inqiry-step1//p[contains(@class,'fdc-body2')]");
    private final By step1AccountLabel = By.xpath("//fdc-dropdown[@id='service-charge-inquiry-step-1-account']//label");
    private final By step1AccountDrpdwnDefaultValue = By.xpath(String.format("//fdc-dropdown[@id='service-charge-inquiry-step-1-account']//option[contains(text(),'%s')]",LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryDrpDwnDefaultValue));
    private final By step1AmountInputField = By.xpath("//fdc-currency-input//input");
    private final By step1AmountLabel = By.xpath(String.format("//label[contains(text(),'%s')]",LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryAmountLabel));
    private final By step1AmountHintTxt = By.xpath(String.format("//span[contains(text(),'%s')]",LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryAmountHintTxt));
    private final By step1DateLabel = By.xpath(String.format("//label[contains(text(),'%s')]",LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryDateLabel));
    private final By step1DateHintTxt = By.xpath(String.format("//span[contains(text(),'%s')]",LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryDateHintTxt));
    private final By step1DatePickerBtn = By.xpath("//button[@class='icon-button medium widget-trigger']");
    private final By step1DateInput = By.xpath("//input[contains(@id,'datepickerInput')]");
    //Service Charge Inquiry - Step 1 Errors
    private final By step1AccountErr = By.xpath("//fdc-dropdown//fdc-inline-error");
    private final By step1AmountErr = By.xpath("//fdc-currency-input//fdc-inline-error");
    private final By step1DateErr = By.xpath("//fdc-date-picker//fdc-inline-error");
    private final By step1TopNotificationErrAccountLabel = By.xpath(String.format("//fdc-link//span[contains(text(),'%s')]",LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryAccountLabel));
    private final By step1TopNotificationAccountInlineErr = By.xpath(String.format("//fdc-link//span[contains(text(),'%s')]//parent::span",LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryAccountLabel));
    private final By step1TopNotificationErrAmountLabel = By.xpath(String.format("//fdc-link//span[contains(text(),'%s')]",LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryAmountLabel));
    private final By step1TopNotificationAmountInlineErr = By.xpath(String.format("//fdc-link//span[contains(text(),'%s')]//parent::span",LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryAmountLabel));
    private final By step1TopNotificationErrDateLabel = By.xpath(String.format("//fdc-link//span[contains(text(),'%s')]",LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryDateLabel));
    private final By step1TopNotificationDateInlineErr = By.xpath(String.format("//fdc-link//span[contains(text(),'%s')]//parent::span",LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryDateLabel));
    private static By step1AccountSelectedXpath = By.xpath(".//select[contains(@class,'select')]//option[@selected='true']");

    // Service Charge Inquiry - Step 2
    private final By step2StepperDetails = By.xpath(String.format("//span[contains(text(),'%s')]", LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryStepper2Details));
    private final By step2Header = By.xpath(String.format("//h2[contains(text(),'%s')]", LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryStep2Header));
    private final By step2Body = By.xpath("//div[@id='service-charge-inquiry-step-2']//div[@class='mb-32p']");
    private final By step2AccountLabel = By.id("service-charge-inquiry-step-2-accountname-label");
    private final By step2AmountLabel = By.id("service-charge-inquiry-step-2-amount-label");
    private final By step2DateOfServiceChargeLabel = By.id("service-charge-inquiry-step-2-date-label");
    private final By step2AccountValue = By.id("service-charge-inquiry-step-2-accountname-value");
    private final By step2AmountValue = By.id("service-charge-inquiry-step-2-amount-value");
    private final By step2DateOfServiceChargeValue = By.id("service-charge-inquiry-step-2-date-value");
    private final By step2EditBtn = By.xpath("//fdc-button[@id='service-charge-inquiry-step-2-takeover-takeover-secondary-button']");

    // Service Charge Inquiry - Step 3
    private final By step3StepperDetails = By.id("service-charge-inquiry-step-3-takeover-takeover-stepper-step-name");
    private final By step3SubHeader = By.id("service-charge-inquiry-step-3-title");
    private final By step3Body = By.id("service-charge-inquiry-step-3-description");
    private final By step3ReferenceNum = By.id("service-charge-inquiry-step-3-reference");
    private final By step3AccountLabel = By.id("service-charge-inquiry-step-3-accountname-label");
    private final By step3AccountValue = By.id("service-charge-inquiry-step-3-accountname-value");
    private final By step3AmountLabel = By.id("service-charge-inquiry-step-3-amount-label");
    private final By step3AmountValue = By.id("service-charge-inquiry-step-3-amount-value");
    private final By step3DateLabel = By.id("service-charge-inquiry-step-3-date-label");
    private final By step3DateValue = By.id("service-charge-inquiry-step-3-date-value");
    private final By step3PrintBtn = By.xpath("//fdc-print-button[@id='service-charge-inquiry-step-3-print-button']//a");


    private List<Takeover> takeovers =
            List.of(new Takeover(By.xpath("//app-service-charge-inqiry-step1//div[contains(@class,'inline-takeover')]"), 3),
                    new Takeover(By.xpath("//app-service-charge-inqiry-step1//div[contains(@class,'inline-takeover')]"), 3),
                    new Takeover(By.xpath("//app-service-charge-inqiry-step2//div[contains(@class,'inline-takeover')]"), 3),
                    new Takeover(By.xpath("//app-service-charge-inquiry-step3//div[contains(@class,'inline-takeover')]"), 3));

    private static List<By> stepLabelBys =
            List.of(By.id("service-charge-inquiry-step-1-inline-takeover-takeover-stepper-step-label"),
                    By.id("service-charge-inquiry-step-1-inline-takeover-takeover-stepper-step-label"),
                    By.id("service-charge-inquiry-step-2-takeover-takeover-stepper-step-label"),
                    By.id("service-charge-inquiry-step-3-takeover-takeover-stepper-step-label"));

    private static List<By> primaryButtonBys =
            List.of(By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='service-charge-inquiry-step-1-inline-takeover-takeover-primary-button']//button"),
                    By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='service-charge-inquiry-step-1-inline-takeover-takeover-primary-button']//button"),
                    By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='service-charge-inquiry-step-2-takeover-takeover-primary-button']//button"),
                    By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='service-charge-inquiry-step-3-takeover-takeover-primary-button']//button"));

    private static List<By> cancelButtonsBys =
            List.of(By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='service-charge-inquiry-step-1-inline-takeover-takeover-bottom-link']"),
                    By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='service-charge-inquiry-step-1-inline-takeover-takeover-bottom-link']"),
                    By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='service-charge-inquiry-step-2-takeover-takeover-bottom-link']"));

    /**
     * Get the list of eligible Accounts to be displayed in the Accounts dropdown
     * @return
     */
    public List<String> getAcctList() {
        return acctList.get();
    }

    /**
     *  Set the list of eligible Accounts to be displayed in the Accounts dropdown
     * @return
     */
    public void setAcctList(List<String> eligibleAccounts) {
        acctList.set(eligibleAccounts);
    }

    /**
     * Get the Account selected from the Accounts dropdown
     * @return
     */
    public String getAccountSelected() {
        return accountSelected.get();
    }

    /**
     * Set the Account to be selected from the Accounts dropdown
     * @return
     */
    public void setAccountSelected(String accountToBeSelected) {
        accountSelected.set(accountToBeSelected);
    }

    /**
     * Get the Date selected from the Date of service charge field
     * @return
     */
    public LocalDate getDateSelected() {
        return dateSelected.get();
    }

    /**
     * Set the Date selected from the Date of service charge field
     * @return
     */
    public void setDateSelected(LocalDate dateToBeSelected) {
        dateSelected.set(dateToBeSelected);
    }

    /**
     * Get the Amount entered on Amount field
     * @return
     */
    public String getAmountEntered() {
        return amountEntered.get();
    }

    /**
     * Set the Amount entered on Amount field
     * @return
     */
    public void setAmountEntered(String amountToBeEntered) {
        amountEntered.set(amountToBeEntered);
    }

    /**
     * Setting accounts eligible to be displayed in the Accounts dropdown from the API
     * @throws Exception
     */
    @Override
    public void setupExecutionData() throws Exception {
        Logger.logAction("Fetching Account list from BOS API based on entitlement");
        setAcctList(BOS_Base.getAcctList(AutomationData.ACCT_DROPDOWN_LIST.SERVICECHARGEINQUIRY));
    }

    /**
     * Verify content on Service charge inquiry Step 1 of 3.
     */
    @Override
    public void verifyContentOnServiceChargeInquiryStep1() throws Exception{
        Logger.logAction("Verifying the content of Service charge inquiry Step 1 of 3");
        //Verify Service Charge Inquiry -  Page title
        accountSummary.verifyTextByLocatorAndExpectedText(serviceChargeInquiryPageTitle,LocaleWeb.BankingServices.serviceChargeInquiryTile);
        //Verify Service Charge Inquiry - Stepper content
        accountSummary.verifyTextByLocatorAndExpectedText(step1Stepper,LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryStepper1Txt);
        accountSummary.verifyTextByLocatorAndExpectedText(step1StepperDetails,LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryStepperDetails);
        //Verify Service Charge Inquiry - Process Notification text
        accountSummary.verifyTextByLocatorAndExpectedText(step1NotificationTxt,LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryNotifyText);
        //Verify Service Charge Inquiry - Optional text
        accountSummary.verifyTextByLocatorAndExpectedText(step1OptionalTxt,LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryOptionalTxt);
        //Verify Service Charge Inquiry - Account field
        accountSummary.verifyTextByLocatorAndExpectedText(step1AccountLabel,LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryAccountLabel);
        accountSummary.verifyTextByLocatorAndExpectedText(step1AccountDrpdwnDefaultValue,LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryDrpDwnDefaultValue);
        //Verify Service Charge Inquiry - Amount field
        accountSummary.verifyTextByLocatorAndExpectedText(step1AmountLabel,LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryAmountLabel);
        accountSummary.verifyTextByLocatorAndExpectedText(step1AmountHintTxt,LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryAmountHintTxt);
        //Verify Service Charge Inquiry - Date of Service charge field
        accountSummary.verifyTextByLocatorAndExpectedText(step1DateLabel,LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryDateLabel);
        accountSummary.verifyTextByLocatorAndExpectedText(step1DateHintTxt,LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryDateHintTxt);
    }

    /**
     * Verify the user is on Service Charge Inquiry Step X
     * @param currentStep
     * @throws Exception
     */
    @Override
    public void verifyUserIsOnTakeoverStepX(int currentStep) throws Exception {
        Logger.logAction(String.format("Verifying the stepper on Step - %s of Service Charge Inquiry",currentStep));
        waitForAnElementPresenceToBeLocatedBy(stepLabelBys.get(currentStep),AutomationData.WAIT_TIME_30S);
        takeovers.get(currentStep).verifyStepTextOnStepX(currentStep,
                stepLabelBys.get(currentStep),
                LocaleWeb.TakeoverThreeSteps.stepProgressBarText);
    }

    /**
     * User clicks Primary button on Service Charge inquiry Step X
     * @param currentStep
     * @throws Exception
     */
    @Override
    public void clickPrimaryButtonOnStepX(int currentStep) throws Exception{
        Logger.logAction(String.format("Clicking on Primary button on Step - %s of Service Charge Inquiry",currentStep));
        waitForAnElementPresenceToBeLocatedBy(primaryButtonBys.get(currentStep),AutomationData.WAIT_TIME_30S);
        takeovers.get(currentStep).clickOnPrimaryButton(primaryButtonBys.get(currentStep));
    }

    /**
     * User enters "Amount" in Service Charge Inquiry form
     * @throws Exception
     */
    @Override
    public void enterAmountInServiceChargeInquiryForm(String amount) throws Exception{
        Logger.logAction("Entering Amount in Amount field");
        ElementInLineErrors amountTxtBox = new ElementInLineErrors(step1AmountInputField);
        waitForElementToPresentAndDisplayed(step1AmountInputField, AutomationData.WAIT_TIME_30S);
        amountTxtBox.wipeOutText(step1AmountInputField, AutomationData.WAIT_TIME_20S);
        if(LocaleWeb.isFrench()){
            amount = amount.replace(".", ",");
        }
        setAmountEntered(amount);
        amountTxtBox.sendTextToInput(step1AmountInputField, amount, AutomationData.WAIT_TIME_20S);
    }

    /**
     * User selects "Account" in Service Charge Inquiry form
     * @throws Exception
     */
    public void selectAccountInServiceChargeInquiryForm() throws Exception {
        Logger.logAction("Selecting Account from the account dropdown");
        List<String> acctListDrop =
                Stream.concat(Arrays.asList(LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryDrpDwnDefaultValue).stream(),
                                getAcctList().stream())
                        .collect(Collectors.toList());
        String acctList = acctListDrop.get(1);
        Logger.logComment(String.format("Account to be selected is '%s'",acctList));
        common.selectMenuAndClickOnOption(new ByChained(step1ServiceChargeInquiryBodyBy, step1ServiceChargeInquiryYourAccountFDCSelectBy, step1ServiceChargeInquiryYourAccountFDCSelectDropDownBy), 1,
                acctList, AutomationData.WAIT_TIME_3S);
        String accountSelected = common.getSelectedDropDownValue(new ByChained(step1ServiceChargeInquiryBodyBy, step1ServiceChargeInquiryYourAccountFDCSelectBy, step1ServiceChargeInquiryYourAccountFDCSelectDropDownBy),
                AutomationData.WAIT_TIME_3S);
        setAccountSelected(accountSelected);
    }

    /**
     * User selects "Date in service charge" in Service Charge Inquiry form
     * @throws Exception
     */
    public void selectDateInServiceChargeInquiryForm() throws Exception {
        //Select Valid Date from the Calendar:
        Logger.logComment("Selecting Date from the Calendar");
        findElementByAndTime(step1DatePickerBtn, AutomationData.WAIT_TIME_3S).click();
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/dd/yyyy", Locale.CANADA);
        waitForElementToPresentAndDisplayed(GlobalsWeb.datePickerShortMedTerm, AutomationData.WAIT_TIME_5S);
        DatePicker datePicker = new DatePicker(GlobalsWeb.datePickerShortMedTerm, GlobalsWeb.leftArrowShortMedTerm, GlobalsWeb.rightArrowShortMedTerm,
                GlobalsWeb.selectableShortMedDate, GlobalsWeb.selectableShortMedAttribute, GlobalsWeb.datePickerCloseBtn, AutomationData.WAIT_TIME_3S);
        if (LocaleWeb.isFrench()) {
            simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.CANADA_FRENCH);
        }
        LocalDate localDate = common.getLocalDate(calendar.getTime());
        Logger.logComment(String.format("Date selected is '%s'",localDate.toString()));
        setDateSelected(localDate);
        datePicker.shortMediumSelectDate(localDate);
    }

    /**
     * Verifying Cancel banner content on Step x of Service Charge inquiry page
     * @param currentStep
     * @throws Exception
     */
    @Override
    public void verifyCancelBannerServiceChargeInquiryStepX(int currentStep) throws Exception{
        Logger.logAction(String.format("Verifying the content of Cancel Banner Warning %s of Service charge inquiry",currentStep));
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
     * Click "Leave" CTA of Cancel Banner on Step x of Service charge inquiry page
     * @throws Exception
     * @param currentStep
     */
    @Override
    public void clickOnLeaveButtonServiceChargeInquiryStepX(int currentStep) throws Exception{
        Logger.logAction(String.format("Clicking on Leave button on Step %s of Service charge inquiry",currentStep));
        takeovers.get(currentStep).clickOnLeaveButton();
    }

    /**
     * Click "Stay" CTA of Cancel Banner on Step x of Service charge inquiry page
     * @throws Exception
     * @param currentStep
     */
    @Override
    public void clickOnStayButtonServiceChargeInquiryStepX(int currentStep) throws Exception{
        Logger.logAction(String.format("Clicking on Stay button on Step %s of Service charge inquiry",currentStep));
        takeovers.get(currentStep).clickOnStayButton();
    }

    /**
     * Click "Cancel" CTA on Step x of Service charge inquiry page
     * @throws Exception
     * @param currentStep
     */
    @Override
    public void clickOnCancelButtonServiceChargeInquiryStepX(int currentStep) throws Exception{
        Logger.logAction(String.format("Clicking on Cancel button on Step %s of Service charge inquiry",currentStep));
        takeovers.get(currentStep).clickOnExitButton(cancelButtonsBys.get(currentStep));
    }

    /**
     * Verify content on Service charge inquiry Step 2 of 3.
     */
    @Override
    public void verifyContentOnServiceChargeInquiryStep2() throws Exception{
        Logger.logAction("Verifying the content of Service charge inquiry Step 2 of 3");
        //Verify Service Charge Inquiry -  Page title
        accountSummary.verifyTextByLocatorAndExpectedText(serviceChargeInquiryPageTitle,LocaleWeb.BankingServices.serviceChargeInquiryTile);
        //Verify Service Charge Inquiry - Stepper content
        accountSummary.verifyTextByLocatorAndExpectedText(step1Stepper,LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryStepper2Txt);
        accountSummary.verifyTextByLocatorAndExpectedText(step2StepperDetails,LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryStepper2Details);
        //Verify Service Charge Inquiry - Header and Body
        accountSummary.verifyTextByLocatorAndExpectedText(step2Header,LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryStep2Header);
        accountSummary.verifyTextByLocatorAndExpectedText(step2Body,LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryStep2Body);
        //Verify Service Charge Inquiry - Account field label and value selected in Step 1
        accountSummary.verifyTextByLocatorAndExpectedText(step2AccountLabel,LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryAccountLabel);
        accountSummary.verifyTextByLocatorAndExpectedText(step2AccountValue,getAccountSelected());
        //Verify Service Charge Inquiry - Amount field label and value selected in Step 1
        accountSummary.verifyTextByLocatorAndExpectedText(step2AmountLabel,LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryAmountLabel);
        accountSummary.verifyTextByLocatorAndExpectedText(step2AmountValue,getAmountEntered());
        //Verify Service Charge Inquiry - Date of Service charge field label and value selected in Step 1
        accountSummary.verifyTextByLocatorAndExpectedText(step2DateOfServiceChargeLabel,LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryDateLabel);
        String dateSelected = common.getFullDateFormat(common.getDate(getDateSelected()));
        accountSummary.verifyTextByLocatorAndExpectedText(step2DateOfServiceChargeValue,dateSelected);
        //Verify Service Charge Inquiry - CTA's
        accountSummary.verifyTextByLocatorAndExpectedText(primaryButtonBys.get(2),LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryContinueBtn);
        accountSummary.verifyTextByLocatorAndExpectedText(cancelButtonsBys.get(2),LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryCancelBtn);
        accountSummary.verifyTextByLocatorAndExpectedText(step2EditBtn,LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryEditBtn);
    }

    /**
     * Verify all the inline errors and top notification errors on Service Charge inquiry Step 1.
     * @throws Exception
     */
    public void verifyErrorsOnServiceChargeInquiryStep1() throws Exception {
        String futureDate = null;
        Logger.logAction("Verifying Inline and top notification errors on Service Charge Inquiry Step 1 of 3");
        Logger.logComment("Validating error when field values not selected/entered");
        //Inline Errors - Missing values
        accountSummary.verifyTextByLocatorAndExpectedText(step1AccountErr, LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryMissingAccountErr);
        accountSummary.verifyTextByLocatorAndExpectedText(step1AmountErr, LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryMissingAmountErr);
        accountSummary.verifyTextByLocatorAndExpectedText(step1DateErr, LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryMissingDateErr);
        //Top Notification error
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationErrAccountLabel, String.format("%s -", LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryAccountLabel));
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationAccountInlineErr, LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryMissingAccountErr);
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationErrAmountLabel, String.format("%s -", LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryAmountLabel));
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationAmountInlineErr, LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryMissingAmountErr);
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationErrDateLabel, String.format("%s -", LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryDateLabel));
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationDateInlineErr, LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryMissingDateErr);

        // ---- Amount field validations
        Logger.logComment("Validating Amount field errors");
        clickElementBy(step1TopNotificationAccountInlineErr,AutomationData.WAIT_TIME_5S);
        selectAccountInServiceChargeInquiryForm();
        Logger.logComment("Verifying inline error and top notifcation error when special chars entered in Amount field");
        enterAmountInServiceChargeInquiryForm(invalidData);
        clickPrimaryButtonOnStepX(1);
        //Inline error -- Amount special Chars
        accountSummary.verifyTextByLocatorAndExpectedText(step1AmountErr, LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryAmountFormatErr);
        //Top Notification error
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationErrAmountLabel, String.format("%s -", LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryAmountLabel));
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationAmountInlineErr, LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryAmountFormatErr);

        Logger.logComment("Verifying inline error and top notification error when amount not within the expected range");
        clickElementBy(step1TopNotificationAmountInlineErr,AutomationData.WAIT_TIME_5S);
        enterAmountInServiceChargeInquiryForm(invalidAmount);
        clickPrimaryButtonOnStepX(1);
        //Inline error -- Amount out of range
        accountSummary.verifyTextByLocatorAndExpectedText(step1AmountErr, LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryAmountRangeErr);
        //Top Notification error
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationErrAmountLabel, String.format("%s -", LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryAmountLabel));
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationAmountInlineErr, LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryAmountRangeErr);

        //---Date field validations

        Logger.logComment("Verifying invalid Date format in Date of service charge field");
        clearAndSendKeysToTextBox(step1DateInput,invalidDateFormat,10,true);
        clickPrimaryButtonOnStepX(1);
        //Inline error -- Date Format
        accountSummary.verifyTextByLocatorAndExpectedText(step1DateErr, LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryDateFormatErr);
        //Top Notification error
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationErrDateLabel, String.format("%s -", LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryDateLabel));
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationDateInlineErr, LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryDateFormatErr);

        Logger.logComment("Verifying Invalid Date in Date of service charge field");
        clearAndSendKeysToTextBox(step1DateInput,invalidDate,10,true);
        clickPrimaryButtonOnStepX(1);
        //Inlineerror--Invalidvalues
        accountSummary.verifyTextByLocatorAndExpectedText(step1DateErr,LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryInvalidDateErr);
       //Top Notification error
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationErrDateLabel,String.format("%s-",LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryDateLabel));
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationDateInlineErr,LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryInvalidDateErr);

        Logger.logComment("Verifying Past date entered in Date of service charge field");
        clickElementBy(step1TopNotificationDateInlineErr,AutomationData.WAIT_TIME_5S);
        clearAndSendKeysToTextBox(step1DateInput,pastDate,10,true);
        clickPrimaryButtonOnStepX(1);
        //Inline error -- Past Date
        accountSummary.verifyTextByLocatorAndExpectedText(step1DateErr, LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryFutureOrPastDateErr);
        //Top Notification error
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationErrDateLabel, String.format("%s -", LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryDateLabel));
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationDateInlineErr, LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryFutureOrPastDateErr);

        Logger.logComment("Verifying Future date entered  in Date of service charge field");
        clickElementBy(step1TopNotificationAmountInlineErr,AutomationData.WAIT_TIME_5S);
        enterAmountInServiceChargeInquiryForm(AutomationData.generateRandomAmount());
        Calendar calendar = Calendar.getInstance();
        LocalDate date = common.getLocalDate(calendar.getTime());
        futureDate= common.getFormattedDateFromLocalDate(date.plusDays(7), DateTimeFormatter.ofPattern("MM/dd/yyyy",Locale.CANADA));
        if (LocaleWeb.isFrench()) {
            futureDate = common.getFormattedDateFromLocalDate(date.plusDays(7),DateTimeFormatter.ofPattern("dd/MM/yyyy",Locale.CANADA_FRENCH));
        }
        clearAndSendKeysToTextBox(step1DateInput,futureDate,10,true);
        clickPrimaryButtonOnStepX(1);
        //Inline error -- Future date
        accountSummary.verifyTextByLocatorAndExpectedText(step1DateErr, LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryFutureOrPastDateErr);
    }

    /**
     * Verify Edit button functionality - Service Charge Inquiry Step 2
     * @throws Exception
     */
    public void verifyEditButtonFunctionalityServiceChargeInquiry() throws Exception{
        Logger.logAction("Verifying Edit button functionality");
        Logger.logComment("Click on Edit Button - Service Charge Inquiry Step 2");
        clickElementBy(step2EditBtn,AutomationData.WAIT_TIME_5S);
        verifyUserIsOnTakeoverStepX(1);
        Logger.logComment("Verifying the previously selected values are not removed");
        accountSummary.verifyTextByLocatorAndExpectedText(step1AccountSelectedXpath,getAccountSelected());
        //Verifying the Amount field value
        String actualAmount = findElementBy(step1AmountInputField).getAttribute("value");
        Assert.assertTrue(actualAmount.contains(getAmountEntered()),String.format("Actual Text '%s' does not contain expected Text '%s'", actualAmount, getAmountEntered()));
        //Verifying the Date field is not empty
        String dateValuePresent = findElementBy(step1DateInput).getAttribute("aria-invalid");
        Assert.assertTrue(dateValuePresent.contains("false"),"Date of service charge value is reset to initial state");
    }

    /**
     * Verify the content on Service charge inquiry - Step 3
     * @throws Exception
     */
    public void verifyContentOnServiceChargeInquiryStep3() throws Exception{
        Logger.logAction("Verifying the content on Service Charge Inquiry - Step 3 of 3");
        //Verify Page Title
        accountSummary.verifyTextByLocatorAndExpectedText(serviceChargeInquiryPageTitle,LocaleWeb.BankingServices.serviceChargeInquiryTile);
        //Verify Service Charge Inquiry - Step 3 Stepper content
        accountSummary.verifyTextByLocatorAndExpectedText(step1Stepper,LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryStepper3Txt);
        accountSummary.verifyTextByLocatorAndExpectedText(step3StepperDetails,LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryStepper3Details);
        //Verify Service Charge Inquiry - Step 3 Subheader and body
        accountSummary.verifyTextByLocatorAndExpectedText(step3SubHeader,LocaleWeb.ServiceChargeInquiry.serviceChargeInquirySubHeader);
        accountSummary.verifyTextByLocatorAndExpectedText(step3Body,LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryStep3BodyTxt);
        //Verify Service Charge Inquiry - Step 3 Reference Num Label
        accountSummary.verifyTextByLocatorAndExpectedText(step3ReferenceNum,LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryReferenceNum);
        //Verfiy Service Charge Inquiry - Step 3 Account label and value selected
        accountSummary.verifyTextByLocatorAndExpectedText(step3AccountLabel,LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryAccountLabel);
        accountSummary.verifyTextByLocatorAndExpectedText(step3AccountValue,getAccountSelected());
        //Verify Service Charge Inquiry - Amount field label and value selected in Step 1
        accountSummary.verifyTextByLocatorAndExpectedText(step3AmountLabel,LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryAmountLabel);
        accountSummary.verifyTextByLocatorAndExpectedText(step3AmountValue,getAmountEntered());
        //Verify Service Charge Inquiry - Date of Service charge field label and value selected in Step 1
        accountSummary.verifyTextByLocatorAndExpectedText(step3DateLabel,LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryDateLabel);
        String dateSelected = common.getFullDateFormat(common.getDate(getDateSelected()));
        accountSummary.verifyTextByLocatorAndExpectedText(step3DateValue,dateSelected);
        //Verify Service Charge Inquiry - CTA's
        accountSummary.verifyTextByLocatorAndExpectedText(primaryButtonBys.get(3),LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryDoneCTA);
        accountSummary.verifyTextByLocatorAndExpectedText(step3PrintBtn,LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryPrintCTA);

    }
}

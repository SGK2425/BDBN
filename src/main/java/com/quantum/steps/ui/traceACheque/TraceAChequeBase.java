package com.quantum.steps.ui.traceACheque;

import com.quantum.interfaces.TraceAChequeInterface;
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

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public abstract class TraceAChequeBase extends PageObject_Base implements TraceAChequeInterface {

    protected ThreadLocal<List<String>> acctList = new ThreadLocal<>();
    protected ThreadLocal<String> accountSelected = new ThreadLocal<>();
    protected ThreadLocal<LocalDate> dateSelected = new ThreadLocal<>();
    protected ThreadLocal<String> amountEntered = new ThreadLocal<>();
    protected ThreadLocal<String> chequeNumberEntered = new ThreadLocal<>();
    private static String invalidData = "SDsd!@#!@#";
    private static String invalidAmount = "0.0001";
    private static String invalidDate = "32/32/0001";
    private static String invalidDateFormat = "2022/12/00";
    private static String pastDate ="01/01/2000";

    private final By traceAChequePageTitle = By.id("trace-cheque-step-1-inline-takeover-takeover-title");
    private final By step1TraceAChequeBodyBy = By.xpath("//*[@class='takeover-body']");
    private final By step1TraceAChequeYourAccountFDCSelectBy = By.xpath(".//fdc-dropdown[@formcontrolname='account']");
    private final By step1TraceAChequeYourAccountFDCSelectDropDownBy = By.xpath(".//select[contains(@class,'select')]");
    // Trace a Cheque Step 1 :
    private final By step1Stepper = By.id("trace-cheque-step-1-inline-takeover-takeover-stepper-step-label");
    private final By step1StepperDetails = By.id("trace-cheque-step-1-inline-takeover-takeover-stepper-step-name");
    private final By step1BodyTxt = By.xpath(String.format("//div[@class='takeover-body']//p[@class='fdc-body1 mb-16p']", LocaleWeb.TraceACheque.traceAChequeBodyText));
    private final By step1SubHeaderTxt = By.xpath(String.format("//fdc-info-bar[@id='trace-cheque-step-1-info-bar']//div[contains(@class,'fdc-subtitle')]",LocaleWeb.TraceACheque.traceAChequeSubHeader));
    private final By step1Notification = By.xpath(String.format("//fdc-info-bar[@id='trace-cheque-step-1-info-bar']//span",LocaleWeb.TraceACheque.traceAChequeNotification));
    private final By step1HelperTxt = By.xpath("//p[@class='fdc-body2 granite mb-16p']");
    private final By step1AccountLabel = By.xpath("//fdc-dropdown[@id='trace-cheque-step-1-account']//label");
    private final By step1AccountDefaultValue = By.xpath(String.format("//fdc-dropdown[@id='trace-cheque-step-1-account']//option[contains(text(),'%s')]",LocaleWeb.TraceACheque.traceAChequeDefaultAcctDropdownValue));
    private final By step1ChequeNumLabel = By.xpath("//fdc-input[@id='trace-cheque-step-1-cheque-number']//label");
    private final By step1AmountLabel = By.xpath("//fdc-currency-input[@id='trace-cheque-step-1-amount']//label");
    private final By step1AmountHintTxt = By.xpath("//fdc-currency-input[@id='trace-cheque-step-1-amount']//span");
    private final By step1DateLabel = By.xpath("//fdc-date-picker[@id='trace-cheque-step-1-date']//label");
    private final By step1DateHintTxt = By.xpath("//fdc-date-picker[@id='trace-cheque-step-1-date']//span[starts-with(@id,'datepickerHelperText')]");
    private final By step1ChequeNumberInput = By.xpath("//fdc-input[@id='trace-cheque-step-1-cheque-number']//input");
    private final By step1AmountInput = By.xpath("//fdc-currency-input[@id='trace-cheque-step-1-amount']//input");
    private final By step1DatePickerBtn = By.xpath("//button[@class='icon-button medium widget-trigger']");
    private final By step1DateInput = By.xpath("//input[contains(@id,'datepickerInput')]");
    private final By step1AccountErr = By.xpath("//fdc-dropdown//fdc-inline-error");
    private final By step1ChequeNumberErr = By.xpath("//fdc-input[@formcontrolname='chequeNumber']//fdc-inline-error");
    private final By step1AmountErr = By.xpath("//fdc-currency-input//fdc-inline-error");
    private final By step1DateErr = By.xpath("//fdc-date-picker//fdc-inline-error");
    private final By step1TopNotificationHeader = By.xpath("//app-inline-error-summary//div[@class='fdc-subtitle2 bold']");
    private final By step1TopNotificationBody = By.xpath("//app-inline-error-summary//p[@class='fdc-subtitle2 ng-star-inserted']");
    private final By step1TopNotificationErrAccountLabel = By.xpath(String.format("//fdc-notification-banner//span[contains(text(),'%s')]",LocaleWeb.TraceACheque.traceAChequeAccountLabel));
    private final By step1TopNotificationAccountInlineErr = By.xpath(String.format("//fdc-notification-banner//span[contains(text(),'%s')]//parent::span",LocaleWeb.TraceACheque.traceAChequeAccountLabel));
    private final By step1TopNotificationErrChequeNumberLabel = By.xpath(String.format("//fdc-notification-banner//span[contains(text(),'%s')]",LocaleWeb.TraceACheque.traceAChequeChequeNumLabel));
    private final By step1TopNotificationChequeNumberInlineErr = By.xpath(String.format("//fdc-notification-banner//span[contains(text(),'%s')]//parent::span",LocaleWeb.TraceACheque.traceAChequeChequeNumLabel));
    private final By step1TopNotificationErrAmountLabel = By.xpath(String.format("//fdc-notification-banner//span[contains(text(),'%s')]",LocaleWeb.TraceACheque.traceAChequeAmountLabel));
    private final By step1TopNotificationAmountInlineErr = By.xpath(String.format("//fdc-notification-banner//span[contains(text(),'%s')]//parent::span",LocaleWeb.TraceACheque.traceAChequeAmountLabel));
    private final By step1TopNotificationErrDateLabel = By.xpath(String.format("//fdc-notification-banner//span[contains(text(),'%s')]",LocaleWeb.TraceACheque.traceAChequeDateLabel));
    private final By step1TopNotificationDateInlineErr = By.xpath(String.format("//fdc-notification-banner//span[contains(text(),'%s')]//parent::span",LocaleWeb.TraceACheque.traceAChequeDateLabel));
    //Trace a Cheque Step 2:
    private final By step2PageHeader = By.xpath("//h1[@id='trace-cheque-step-2-inline-takeover-takeover-title']");
    private final By step2StepperTxt = By.id("trace-cheque-step-2-inline-takeover-takeover-stepper-step-label");
    private final By step2StepperDetails = By.id("trace-cheque-step-2-inline-takeover-takeover-stepper-step-name");
    private final By step2BodyTxt = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.TraceACheque.traceAChequeStep2BodyTxt));
    private final By step2AccountLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.TraceACheque.traceAChequeAccountLabel));
    private final By step2ChequeNumLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.TraceACheque.traceAChequeChequeNumLabel));
    private final By step2AmountLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.TraceACheque.traceAChequeAmountLabel));
    private final By step2DateLabel = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.TraceACheque.traceAChequeDateLabel));
    private final By step2EditBtn = By.xpath("//fdc-button[@id='trace-cheque-step-2-inline-takeover-takeover-secondary-button']//button");
    //Trace a Cheque Step 3:
    private final By step3StepperTxt = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.TraceACheque.traceAChequeStepper3Txt));
    private final By step3StepperDetails = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.TraceACheque.traceAChequeStepper3Details));
    private final By step3SubHeaderTxt = By.id("trace-cheque-step-3-title");
    private final By step3BodyTxt = By.xpath("//div[@id='trace-cheque-step-3-description']");
    private final By step3RefNumTxt = By.xpath("//span[@id='trace-cheque-step-3-reference']");
    private final By step3AccountLabel = By.xpath("//div[@id='trace-cheque-step-3-accountname-label']");
    private final By step3ChequeNumLabel = By.xpath("//div[@id='trace-cheque-step-3-chequenumber-label']");
    private final By step3AmountLabel = By.xpath("//div[@id='trace-cheque-step-3-amount-label']");
    private final By step3DateLabel = By.xpath("//div[@id='trace-cheque-step-3-date-label']");
    private List<Takeover> takeovers =
            List.of(new Takeover(By.xpath("//app-trace-cheque-step1//div[contains(@class,'inline-takeover')]"), 3),
                    new Takeover(By.xpath("//app-trace-cheque-step1//div[contains(@class,'inline-takeover')]"), 3),
                    new Takeover(By.xpath("//app-trace-cheque-step2//div[contains(@class,'inline-takeover')]"), 3),
                    new Takeover(By.xpath("//app-trace-cheque-step3//div[contains(@class,'inline-takeover')]"), 3));

    private static List<By> stepLabelBys =
            List.of(By.id("trace-cheque-step-1-inline-takeover-takeover-stepper-step-label"),
                    By.id("trace-cheque-step-1-inline-takeover-takeover-stepper-step-label"),
                    By.id("trace-cheque-step-2-inline-takeover-takeover-stepper-step-label"),
                    By.id("trace-cheque-step-3-takeover-takeover-stepper-step-label"));

    private static List<By> primaryButtonBys =
            List.of(By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='trace-cheque-step-1-inline-takeover-takeover-primary-button']//button"),
                    By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='trace-cheque-step-1-inline-takeover-takeover-primary-button']//button"),
                    By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='trace-cheque-step-2-inline-takeover-takeover-primary-button']//button"),
                    By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='trace-cheque-step-3-takeover-takeover-primary-button']//button"));

    private static List<By> cancelButtonsBys =
            List.of(By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='trace-cheque-step-1-inline-takeover-takeover-bottom-link']"),
                    By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='trace-cheque-step-1-inline-takeover-takeover-bottom-link']"),
                    By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='trace-cheque-step-2-inline-takeover-takeover-bottom-link']"));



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
     * Get the Date selected from the Date cheque number debited from Account field
     * @return
     */
    public LocalDate getDateSelected() {
        return dateSelected.get();
    }

    /**
     * Set the Date selected from the Date cheque number debited from Account field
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
     * Get the Cheque Number entered on Amount field
     * @return
     */
    public String getChequeNumberEntered() {
        return chequeNumberEntered.get();
    }

    /**
     * Set the Amount entered on Amount field
     * @return
     */
    public void setChequeNumberEntered(String chequeNumberToBeEntered) {
        chequeNumberEntered.set(chequeNumberToBeEntered);
    }

    /**
     * Get all the eligible accounts
     * @throws Exception
     */
    @Override
    public void setupExecutionDataForTraceACheque() throws Exception {
        Logger.logAction("Fetching Account list from BOS API based on entitlement");
        setAcctList(BOS_Base.getAcctList(AutomationData.ACCT_DROPDOWN_LIST.TRACEACHEQUE));
    }

    /**
     * Verify the content on Trace a Cheque Step 1
     * @throws Exception
     */
    @Override
    public void verifyContentOnTraceAChequeStep1() throws Exception{
        Logger.logAction("Verifying content on Trace a Cheque - Step 1 of 3");
        //Step 1 Page title
        accountSummary.verifyTextByLocatorAndExpectedText(traceAChequePageTitle,LocaleWeb.BankingServices.traceAChequeTile);
        //Step 1 Stepper
        accountSummary.verifyTextByLocatorAndExpectedText(step1Stepper,LocaleWeb.TraceACheque.traceAChequeStepper1Txt);
        accountSummary.verifyTextByLocatorAndExpectedText(step1StepperDetails,LocaleWeb.TraceACheque.traceAChequeStepper1Details);
        //Step 1 Body
        accountSummary.verifyTextByLocatorAndExpectedText(step1BodyTxt,LocaleWeb.TraceACheque.traceAChequeBodyText);
        //Step 1 Notification
        accountSummary.verifyTextByLocatorAndExpectedText(step1SubHeaderTxt,LocaleWeb.TraceACheque.traceAChequeSubHeader);
        accountSummary.verifyTextByLocatorAndExpectedText(step1Notification,LocaleWeb.TraceACheque.traceAChequeNotification);
        //Step 1 Helper txt
        accountSummary.verifyTextByLocatorAndExpectedText(step1HelperTxt,LocaleWeb.TraceACheque.traceAChequeHelperTxt);
        //Step 1 Account field
        accountSummary.verifyTextByLocatorAndExpectedText(step1AccountLabel,LocaleWeb.TraceACheque.traceAChequeAccountLabel);
        accountSummary.verifyTextByLocatorAndExpectedText(step1AccountDefaultValue,LocaleWeb.TraceACheque.traceAChequeDefaultAcctDropdownValue);
        //Step 1 Cheque Number field
        accountSummary.verifyTextByLocatorAndExpectedText(step1ChequeNumLabel,LocaleWeb.TraceACheque.traceAChequeChequeNumLabel);
        //Step 1 Amount field
        accountSummary.verifyTextByLocatorAndExpectedText(step1AmountLabel,LocaleWeb.TraceACheque.traceAChequeAmountLabel);
        accountSummary.verifyTextByLocatorAndExpectedText(step1AmountHintTxt,LocaleWeb.TraceACheque.traceAChequeAmountHint);
        //Step 1 Date field
        accountSummary.verifyTextByLocatorAndExpectedText(step1DateLabel,LocaleWeb.TraceACheque.traceAChequeDateLabel);
        accountSummary.verifyTextByLocatorAndExpectedText(step1DateHintTxt,LocaleWeb.TraceACheque.traceAChequeDateHint);
        //Step 1 CTA's
        accountSummary.verifyTextByLocatorAndExpectedText(primaryButtonBys.get(1),LocaleWeb.TraceACheque.traceAChequeContinueBtn);
        accountSummary.verifyTextByLocatorAndExpectedText(cancelButtonsBys.get(1),LocaleWeb.TraceACheque.traceAChequeCancelBtn);
    }

    /**
     * Verify the user is on Trace a Cheque Step X
     * @param currentStep
     * @throws Exception
     */
    @Override
    public void verifyUserIsOnTakeoverStepX(int currentStep) throws Exception {
        Logger.logAction(String.format("Verifying the stepper on Step - %s of Trace a Cheque",currentStep));
        waitForAnElementPresenceToBeLocatedBy(stepLabelBys.get(currentStep),AutomationData.WAIT_TIME_30S);
        takeovers.get(currentStep).verifyStepTextOnStepX(currentStep,
                stepLabelBys.get(currentStep),
                LocaleWeb.TakeoverThreeSteps.stepProgressBarText);
    }

    /**
     * User clicks Primary button on Trace a Cheque Step X
     * @param currentStep
     * @throws Exception
     */
    @Override
    public void clickPrimaryButtonOnStepX(int currentStep) throws Exception{
        Logger.logAction(String.format("Clicking on Primary button on Step - %s of Trace a Cheque",currentStep));
        waitForAnElementPresenceToBeLocatedBy(primaryButtonBys.get(currentStep),AutomationData.WAIT_TIME_30S);
        takeovers.get(currentStep).clickOnPrimaryButton(primaryButtonBys.get(currentStep));
    }

    /**
     * Verifying Cancel banner content on Step x of Trace a cheque page
     * @param currentStep
     * @throws Exception
     */
    @Override
    public void verifyCancelBannerTraceAChequeStepX(int currentStep) throws Exception{
        Logger.logAction(String.format("Verifying the content of Cancel Banner Warning %s of Trace a cheque",currentStep));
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
     * Click "Leave" CTA of Cancel Banner on Step x of Trace a cheque page
     * @throws Exception
     * @param currentStep
     */
    @Override
    public void clickOnLeaveButtonTraceAChequeStepX(int currentStep) throws Exception{
        Logger.logAction(String.format("Clicking on Leave button on Step %s of Trace a cheque",currentStep));
        takeovers.get(currentStep).clickOnLeaveButton();
    }

    /**
     * Click "Stay" CTA of Cancel Banner on Step x of Trace a cheque page
     * @throws Exception
     * @param currentStep
     */
    @Override
    public void clickOnStayButtonTraceAChequeStepX(int currentStep) throws Exception{
        Logger.logAction(String.format("Clicking on Stay button on Step %s of Trace a cheque",currentStep));
        takeovers.get(currentStep).clickOnStayButton();
    }

    /**
     * Click "Cancel" CTA on Step x of Trace a cheque page
     * @throws Exception
     * @param currentStep
     */
    @Override
    public void clickOnCancelButtonTraceAChequeStepX(int currentStep) throws Exception{
        Logger.logAction(String.format("Clicking on Cancel button on Step %s of Trace a cheque",currentStep));
        takeovers.get(currentStep).clickOnExitButton(cancelButtonsBys.get(currentStep));
    }

    /**
     * User selects "Account" in Trace a Cheque - Step 1
     * @throws Exception
     */
    @Override
    public void selectAccountInTraceAChequeForm() throws Exception {
        Logger.logAction("Selecting Account from the account dropdown");
        List<String> acctListDrop =
                Stream.concat(Arrays.asList(LocaleWeb.TraceACheque.traceAChequeDefaultAcctDropdownValue).stream(),
                                getAcctList().stream())
                        .collect(Collectors.toList());
        String acctList = acctListDrop.get(1);
        Logger.logComment(String.format("Account to be selected is '%s'",acctList));
        common.selectMenuAndClickOnOption(new ByChained(step1TraceAChequeBodyBy, step1TraceAChequeYourAccountFDCSelectBy, step1TraceAChequeYourAccountFDCSelectDropDownBy), 1,
                acctList, AutomationData.WAIT_TIME_3S);
        String accountSelected = common.getSelectedDropDownValue(new ByChained(step1TraceAChequeBodyBy, step1TraceAChequeYourAccountFDCSelectBy, step1TraceAChequeYourAccountFDCSelectDropDownBy),
                AutomationData.WAIT_TIME_3S);
        setAccountSelected(accountSelected);
    }

    /**
     * User enters "Amount" in Trace a Cheque form
     * @throws Exception
     */
    @Override
    public void enterAmountInTraceAChequeStep1(String amount) throws Exception{
        Logger.logAction("Entering Amount in Amount field");
        ElementInLineErrors amountTxtBox = new ElementInLineErrors(step1AmountInput);
        waitForElementToPresentAndDisplayed(step1AmountInput, AutomationData.WAIT_TIME_30S);
        amountTxtBox.wipeOutText(step1AmountInput, AutomationData.WAIT_TIME_20S);
        if(LocaleWeb.isFrench()){
            amount = amount.replace(".", ",");
        }
        setAmountEntered(amount);
        amountTxtBox.sendTextToInput(step1AmountInput, amount, AutomationData.WAIT_TIME_20S);
    }

    /**
     * User selects "Date Cheque debited from Account" in Trace a Cheque form
     * @throws Exception
     */
    @Override
    public void selectDateInTraceAChequeForm() throws Exception {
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
     * User enters "Cheque Number" in Trace a Cheque form
     * @throws Exception
     */
    @Override
    public void enterChequeNumberInTraceAChequeStep1(String chequeNum) throws Exception{
        Logger.logAction("Entering Cheque Number in Cheque field");
        ElementInLineErrors amountTxtBox = new ElementInLineErrors(step1ChequeNumberInput);
        waitForElementToPresentAndDisplayed(step1ChequeNumberInput, AutomationData.WAIT_TIME_30S);
        amountTxtBox.wipeOutText(step1ChequeNumberInput, AutomationData.WAIT_TIME_20S);
        setChequeNumberEntered(chequeNum);
        amountTxtBox.sendTextToInput(step1ChequeNumberInput, chequeNum, AutomationData.WAIT_TIME_20S);
    }

    /**
     * Verify all the inline errors and top notification errors on Trace a cheque Step 1.
     * @throws Exception
     */
    @Override
    public void verifyErrorsOnTraceAChequeStep1() throws Exception {
        String futureDate = null;
        Logger.logAction("Verifying Inline and Top notification errors on Trace a Cheque Step 1");
        Logger.logComment("Mandatory fields error verification");
        //Missing values in all four fields:
        // Inline error
        accountSummary.verifyTextByLocatorAndExpectedText(step1AccountErr,LocaleWeb.TraceACheque.traceAChequeAccountMissingErr);
        accountSummary.verifyTextByLocatorAndExpectedText(step1ChequeNumberErr,LocaleWeb.TraceACheque.traceAChequeChequeNumMissingErr);
        accountSummary.verifyTextByLocatorAndExpectedText(step1AmountErr,LocaleWeb.TraceACheque.traceAChequeAmountMissingErr);
        accountSummary.verifyTextByLocatorAndExpectedText(step1DateErr,LocaleWeb.TraceACheque.traceAChequeDateMissingErr);
        //Top Notification error
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationHeader,LocaleWeb.TraceACheque.traceAChequeErrBannerHeader);
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationBody,LocaleWeb.TraceACheque.traceAChequeErrBannerTxt);
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationErrAccountLabel, String.format("%s -", LocaleWeb.TraceACheque.traceAChequeAccountLabel));
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationAccountInlineErr, LocaleWeb.TraceACheque.traceAChequeAccountMissingErr);
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationErrChequeNumberLabel, String.format("%s -", LocaleWeb.TraceACheque.traceAChequeChequeNumLabel));
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationChequeNumberInlineErr, LocaleWeb.TraceACheque.traceAChequeChequeNumMissingErr);
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationErrAmountLabel, String.format("%s -", LocaleWeb.TraceACheque.traceAChequeAmountLabel));
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationAmountInlineErr, LocaleWeb.TraceACheque.traceAChequeAmountMissingErr);
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationErrDateLabel, String.format("%s -", LocaleWeb.TraceACheque.traceAChequeDateLabel));
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationDateInlineErr, LocaleWeb.TraceACheque.traceAChequeDateMissingErr);

        //---Amount field validations
        Logger.logComment("Verifying Amount field errors");
        clickElementBy(step1TopNotificationAccountInlineErr,AutomationData.WAIT_TIME_5S);
        selectAccountInTraceAChequeForm();
        Logger.logComment("Verifying inline error and top notification error when special chars entered in Amount field");
        enterAmountInTraceAChequeStep1(invalidData);
        clickPrimaryButtonOnStepX(1);
        //Inline error -- Amount special Chars
        accountSummary.verifyTextByLocatorAndExpectedText(step1AmountErr, LocaleWeb.TraceACheque.traceAChequeAmountFormatErr);
        //Top Notification error
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationErrAmountLabel, String.format("%s -", LocaleWeb.TraceACheque.traceAChequeAmountLabel));
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationAmountInlineErr, LocaleWeb.TraceACheque.traceAChequeAmountFormatErr);

        Logger.logComment("Verifying inline error and top notification error when amount not within the expected range");
        clickElementBy(step1TopNotificationAmountInlineErr,AutomationData.WAIT_TIME_5S);
        enterAmountInTraceAChequeStep1(invalidAmount);
        clickPrimaryButtonOnStepX(1);
        //Inline error -- Amount out of range
        accountSummary.verifyTextByLocatorAndExpectedText(step1AmountErr, LocaleWeb.TraceACheque.traceAChequeAmountRangeErr);
        //Top Notification error
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationErrAmountLabel, String.format("%s -", LocaleWeb.TraceACheque.traceAChequeAmountLabel));
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationAmountInlineErr, LocaleWeb.TraceACheque.traceAChequeAmountRangeErr);

        //---Date field validations
        Logger.logComment("Verifying invalid Date format in Date cheque debited from account field");
        clearAndSendKeysToTextBox(step1DateInput,invalidDateFormat,10,true);
        clickPrimaryButtonOnStepX(1);
        //Inline error -- Date Format
        accountSummary.verifyTextByLocatorAndExpectedText(step1DateErr, LocaleWeb.TraceACheque.traceAChequeDateFormatErr);
        //Top Notification error
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationErrDateLabel, String.format("%s -", LocaleWeb.TraceACheque.traceAChequeDateLabel));
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationDateInlineErr, LocaleWeb.TraceACheque.traceAChequeDateFormatErr);

        Logger.logComment("Verifying Invalid Date in Date cheque debited from account field");
        clearAndSendKeysToTextBox(step1DateInput,invalidDate,10,true);
        clickPrimaryButtonOnStepX(1);
        //Inlineerror--Invalidvalues
        accountSummary.verifyTextByLocatorAndExpectedText(step1DateErr,LocaleWeb.TraceACheque.traceAChequeInvalidDateErr);
        //Top Notification error
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationErrDateLabel,String.format("%s-",LocaleWeb.TraceACheque.traceAChequeDateLabel));
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationDateInlineErr,LocaleWeb.TraceACheque.traceAChequeInvalidDateErr);

        Logger.logComment("Verifying Past date entered in Date cheque debited from account field");
        clickElementBy(step1TopNotificationDateInlineErr,AutomationData.WAIT_TIME_5S);
        clearAndSendKeysToTextBox(step1DateInput,pastDate,10,true);
        clickPrimaryButtonOnStepX(1);
        //Inline error -- Past Date
        accountSummary.verifyTextByLocatorAndExpectedText(step1DateErr, LocaleWeb.TraceACheque.traceAChequePastFutureDateErr);
        //Top Notification error
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationErrDateLabel, String.format("%s -", LocaleWeb.TraceACheque.traceAChequeDateLabel));
        accountSummary.verifyTextByLocatorAndExpectedText(step1TopNotificationDateInlineErr, LocaleWeb.TraceACheque.traceAChequePastFutureDateErr);

        Logger.logComment("Verifying Future date entered  in Date cheque debited from account field");
        enterChequeNumberInTraceAChequeStep1(Integer.toString(getRandomNumber(1,9999)));
        clickElementBy(step1TopNotificationAmountInlineErr,AutomationData.WAIT_TIME_5S);
        enterAmountInTraceAChequeStep1(AutomationData.generateRandomAmount());
        Calendar calendar = Calendar.getInstance();
        LocalDate date = common.getLocalDate(calendar.getTime());
        futureDate= common.getFormattedDateFromLocalDate(date.plusYears(1), DateTimeFormatter.ofPattern("MM/dd/yyyy",Locale.CANADA));
        if (LocaleWeb.isFrench()) {
            futureDate = common.getFormattedDateFromLocalDate(date.plusYears(1),DateTimeFormatter.ofPattern("dd/MM/yyyy",Locale.CANADA_FRENCH));
        }
        clearAndSendKeysToTextBox(step1DateInput,futureDate,10,true);
        clickPrimaryButtonOnStepX(1);
        //Inline error -- Future date
        accountSummary.verifyTextByLocatorAndExpectedText(step1DateErr, LocaleWeb.TraceACheque.traceAChequePastFutureDateErr);
    }

    @Override
    public void verifyContentOnTraceAChequeStep2() throws Exception{
        Logger.logAction("Verifying the Content on Step 2 of 3");
        //Step 2-Page Header
        accountSummary.verifyTextByLocatorAndExpectedText(step2PageHeader,LocaleWeb.TraceACheque.traceAChequePageHeader);
        //Step 2-Stepper
        accountSummary.verifyTextByLocatorAndExpectedText(step2StepperTxt,LocaleWeb.TraceACheque.traceAChequeStepper2Txt);
        accountSummary.verifyTextByLocatorAndExpectedText(step2StepperDetails,LocaleWeb.TraceACheque.traceAChequeStepper2Details);
        //Step 2-Body Text
        accountSummary.verifyTextByLocatorAndExpectedText(step2BodyTxt,LocaleWeb.TraceACheque.traceAChequeStep2BodyTxt);
        //Step 2-Account Label
        accountSummary.verifyTextByLocatorAndExpectedText(step2AccountLabel,LocaleWeb.TraceACheque.traceAChequeAccountLabel);
        //Step 2-Cheque Number Label
        accountSummary.verifyTextByLocatorAndExpectedText(step2ChequeNumLabel, LocaleWeb.TraceACheque.traceAChequeChequeNumLabel);
        //Step 2-Amount Label
        accountSummary.verifyTextByLocatorAndExpectedText(step2AmountLabel,LocaleWeb.TraceACheque.traceAChequeAmountLabel);
        //Step 2-Date Label
        accountSummary.verifyTextByLocatorAndExpectedText(step2DateLabel,LocaleWeb.TraceACheque.traceAChequeDateLabel);
    }

    @Override
    public void clickOnEditBtnOnTraceAChequeStep2() throws Exception{
        Logger.logAction("Clicking on Edit Button on Step 2 of 3");
        clickElement(step2EditBtn);
    }

    @Override
    public void verifyContentOnTraceAChequeStep3() throws Exception{
        Logger.logAction("Verifying Content on Trace a Cheque Step 3");
        //Step 3-Stepper
        accountSummary.verifyTextByLocatorAndExpectedText(step3StepperTxt,LocaleWeb.TraceACheque.traceAChequeStepper3Txt);
        accountSummary.verifyTextByLocatorAndExpectedText(step3StepperDetails,LocaleWeb.TraceACheque.traceAChequeStepper3Details);
        //Step 3-Sub Header
        accountSummary.verifyTextByLocatorAndExpectedText(step3SubHeaderTxt,LocaleWeb.TraceACheque.traceAChequeStep3SubHeaderTxt);
        //Step 3-Body Text
        accountSummary.verifyTextByLocatorAndExpectedText(step3BodyTxt,LocaleWeb.TraceACheque.traceAChequeStep3BodyTxt);
        //Step 3-Reference Number Text
        accountSummary.verifyTextByLocatorAndExpectedText(step3RefNumTxt,LocaleWeb.TraceACheque.traceAChequeStep3RefNumTxt);
        //Step 3-Account Label
        accountSummary.verifyTextByLocatorAndExpectedText(step3AccountLabel,LocaleWeb.TraceACheque.traceAChequeAccountLabel);
        //Step 3-Cheque Number Label
        accountSummary.verifyTextByLocatorAndExpectedText(step3ChequeNumLabel, LocaleWeb.TraceACheque.traceAChequeChequeNumLabel);
        //Step 3-Amount Label
        accountSummary.verifyTextByLocatorAndExpectedText(step3AmountLabel,LocaleWeb.TraceACheque.traceAChequeAmountLabel);
        //Step 3-Date Label
        accountSummary.verifyTextByLocatorAndExpectedText(step3DateLabel,LocaleWeb.TraceACheque.traceAChequeDateLabel);
    }
}
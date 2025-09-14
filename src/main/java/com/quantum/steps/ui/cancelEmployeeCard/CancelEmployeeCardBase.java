package com.quantum.steps.ui.cancelEmployeeCard;

import com.quantum.interfaces.CancelEmployeeCardInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.manageCards.cancelEmployeeCard.BOS_InitCancelEmployeeCreditCard;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.openqa.selenium.By;
import org.openqa.selenium.support.pagefactory.ByChained;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.Map;

public abstract class CancelEmployeeCardBase extends PageObject_Base implements CancelEmployeeCardInterface {

    protected static String accountNumber,employeeName;

    protected ThreadLocal<List<String>> acctList = new ThreadLocal<>();
    protected ThreadLocal<String> accountSelected = new ThreadLocal<>();

    private static final By cancelEmployeeCardPageTitle = By.xpath("//h1[@id='cancel-employee-step-1-inline-takeover-takeover-title']");
    private final By step1CancelEmployeeCCBodyBy = By.xpath("//*[@class='takeover-body']");
    private final By step1TCancelEmployeeCCYourAccountFDCSelectBy = By.xpath(".//fdc-dropdown[@formcontrolname='account']");
    private final By step1CancelEmployeeCCYourAccountFDCSelectDropDownBy = By.xpath(".//select[contains(@class,'select')]");
    //TSYS - Step 1
    private static final By cancelEmployeeStep1StepperDetials = By.id("cancel-employee-step-1-inline-takeover-takeover-stepper-step-name");
    private static final By step1TitleInfoTxt = By.xpath("//p[contains(@class,'fdc-title1')]");
    private static final By step1RequiredTxt = By.xpath(String.format("//app-cancel-employee-step1//p[contains(text(),'%s')]",LocaleWeb.CancelEmployeeCard.cancelEmployeeCCRequiredTxt));
    private static final By step1CreditCardDrpdownLabel = By.xpath("//fdc-dropdown[@id='cancel-employee-step-1']//label");
    private static final By step1CCDrpdwnDefaultTxt = By.xpath(String.format("//fdc-dropdown[@id='cancel-employee-step-1']//option[contains(text(),'%s')]",LocaleWeb.CancelEmployeeCard.cancelEmployeeCCDefaultDrpdwnTxt));
    private static final By step1AccountInlineErr = By.xpath(String.format("//fdc-inline-error//span[contains(text(),'%s')]", LocaleWeb.CancelEmployeeCard.cancelEmployeeMandatoryErrTxt));
    private static final By step1AccountSelectedXpath = By.xpath(".//select[contains(@class,'select')]//option[@selected='true']");
    // Step 2:
    private static final By step2StepperDetails = By.id("cancel-employee-step-2-inline-takeover-takeover-stepper-step-name");
    private static final By step2BodyTxt = By.id("cancel-employee-step-2-description");
    private static final By step2CardInfoTxt = By.id("cancel-employee-step-2-field-title");
    private static final By step2CreditCardLabel = By.id("cancel-employee-step-2-accountname-label");
    private static final By step2CreditCardValue = By.id("cancel-employee-step-2-accountname-value");
    private static final By step2EmployeeNameOnCardLabel = By.id("cancel-employee-step-2-employeename");
    private static final By step2mployeeNameOnCardValue = By.id("cancel-employee-step-2-employeename-value");
    private static final By step2EditBtn = By.xpath("//fdc-button[@id='cancel-employee-step-2-inline-takeover-takeover-secondary-button']//button");

    //Step 3
    private static final By step3StepperDetail = By.id("cancel-employee-step-3-takeover-takeover-stepper-step-name");
    private static final By step3TitleHeader = By.id("cancel-employee-step-3-title");
    private static final By step3SuccessMsg = By.xpath("//div[@id='cancel-employee-step-3']//div[contains(@class,'fdc-title2')]");
    private static final By step3ReferenceNum = By.id("cancel-employee-step-3-reference");
    private static final By step3CancellingTxt = By.xpath("//div[@id='cancel-employee-step-3']//p[contains(@class,'fdc-title1')]");
    private static final By step3CreditCardLabel = By.xpath(String.format("//div[@id='cancel-employee-step-3-credit-card-label' and contains(text(),'%s')]",LocaleWeb.CancelEmployeeCard.cancelEmployeeCCLabel));
    private static final By step3CreditCardValue = By.xpath("//div[@id='cancel-employee-step-3']//div[@id='cancel-employee-step-3-accountname-value'][1]");
    private static final By step3EmployeeNameOnCardLabel = By.xpath(String.format("//div[@id='cancel-employee-step-3-credit-card-label' and contains(text(),'%s')]",LocaleWeb.CancelEmployeeCard.cancelEmployeeNameOnCardLabel));
    private static final By step3EmployeeNameOnCardValue = By.xpath("//div[@id='cancel-employee-step-3']//div[@id='cancel-employee-step-3-accountname-value'][2]");

    private List<Takeover> takeovers =
            List.of(new Takeover(By.xpath("//app-cancel-employee-step0//div[contains(@class,'inline-takeover')]"), 3),
                    new Takeover(By.xpath("//app-cancel-employee-step1//div[contains(@class,'inline-takeover')]"), 3),
                    new Takeover(By.xpath("//app-cancel-employee-step2//div[contains(@class,'inline-takeover')]"), 3),
                    new Takeover(By.xpath("//app-cancel-employee-step3//div[contains(@class,'inline-takeover')]"), 3));

    private static List<By> stepLabelBys =
            List.of(By.id("cancel-employee-step-1-inline-takeover-takeover-stepper-step-label"),
                    By.id("cancel-employee-step-1-inline-takeover-takeover-stepper-step-label"),
                    By.id("cancel-employee-step-2-inline-takeover-takeover-stepper-step-label"),
                    By.id("cancel-employee-step-3-takeover-takeover-stepper-step-label"));

    private static List<By> primaryButtonBys =
            List.of(By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='cancel-employee-step-1-inline-takeover-takeover-primary-button']//button"),
                    By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='cancel-employee-step-1-inline-takeover-takeover-primary-button']//button"),
                    By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='cancel-employee-step-2-inline-takeover-takeover-primary-button']//button"),
                    By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='cancel-employee-step-3-takeover-takeover-primary-button']//button"));

    private static List<By> cancelButtonsBys =
            List.of(By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='cancel-employee-step-0-inline-takeover-takeover-bottom-link']"),
                    By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='cancel-employee-step-1-inline-takeover-takeover-bottom-link']"),
                    By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='cancel-employee-step-2-inline-takeover-takeover-bottom-link']"));

    /**
     * Get the list of eligible Accounts to be displayed in the Accounts dropdown
     * @return
     */
    public List<String> getAcctList() {
        Logger.logAction("Getting the list of accounts eligible to be displayed on Accounts dropdown");
        return acctList.get();
    }

    /**
     * Set the list of eligible Accounts to be displayed in the Accounts dropdown
     * @param eligibleAcctList
     */
    public void setAcctList(List<String> eligibleAcctList) {
        Logger.logAction("Setting the list of accounts eligible to be displayed on Accounts dropdown");
        acctList.set(eligibleAcctList);
    }

    /**
     * Get the Account selected from the Creditcard dropdown
     * @return
     */
    public String getAccountSelected() {
        return accountSelected.get();
    }

    /**
     * Set the Account to be selected from the Creditcard dropdown
     * @return
     */
    public void setAccountSelected(String accountToBeSelected) {
        accountSelected.set(accountToBeSelected);
    }

    /**
     * Get all the eligible accounts that should be displayed in Credit card account dropdown
     * @throws Exception
     */
    @Override
    public void getAccountsEligibleInDropdown() throws Exception {
        setAcctList(BOS_InitCancelEmployeeCreditCard.getAccountNamesFromAPI());
    }

    /**
     * Verify User is Step X of Cancel Employee Card flow
     * @param currentStep
     * @throws Exception
     */
    @Override
    public void verifyUserIsOnStepXOfCancelEmployeeCard(int currentStep) throws Exception {
        Logger.logAction(String.format("Verifying the stepper on Step - %s of Cancel Employee Card",currentStep));
        waitForAnElementPresenceToBeLocatedBy(stepLabelBys.get(currentStep), AutomationData.WAIT_TIME_30S);
        takeovers.get(currentStep).verifyStepTextOnStepX(currentStep,
                stepLabelBys.get(currentStep),
                LocaleWeb.TakeoverThreeSteps.stepProgressBarText);
    }

    /**
     * Verify content on Cancel Employee Card Step 1
     * @throws Exception
     */
    @Override
    public void verifyContentOnCancelEmployeeCCStep1() throws Exception {
        Logger.logAction("Verifying content on Cancel Employee Card Step 1");
        common.verifyTextByLocatorAndExpectedText(cancelEmployeeCardPageTitle,LocaleWeb.CancelEmployeeCard.cancelEmployeeCCLandingPageTitle);
        common.verifyTextByLocatorAndExpectedText(stepLabelBys.get(1),LocaleWeb.CancelEmployeeCard.cancelEmployeeCCStepper1);
        common.verifyTextByLocatorAndExpectedText(cancelEmployeeStep1StepperDetials,LocaleWeb.CancelEmployeeCard.cancelEmployeeCCStepper1Details);
        common.verifyTextByLocatorAndExpectedText(step1TitleInfoTxt,LocaleWeb.CancelEmployeeCard.cancelEmployeeCCTitleInfo);
        common.verifyTextByLocatorAndExpectedText(step1RequiredTxt,LocaleWeb.CancelEmployeeCard.cancelEmployeeCCRequiredTxt);
        common.verifyTextByLocatorAndExpectedText(step1CreditCardDrpdownLabel,LocaleWeb.CancelEmployeeCard.cancelEmployeeCCDropdownLabel);
        common.verifyTextByLocatorAndExpectedText(step1CCDrpdwnDefaultTxt,LocaleWeb.CancelEmployeeCard.cancelEmployeeCCDefaultDrpdwnTxt);
    }

    /**
     * User clicks Primary button on Cancel Employee Card Step X
     * @param currentStep
     * @throws Exception
     */
    @Override
    public void clickPrimaryButtonOnStepXOfCancelEmployeeCC(int currentStep) throws Exception{
        Logger.logAction(String.format("Clicking on Primary button on Step - %s of Cancel Employee Card",currentStep));
        waitForAnElementPresenceToBeLocatedBy(primaryButtonBys.get(currentStep),AutomationData.WAIT_TIME_30S);
        takeovers.get(currentStep).clickOnPrimaryButton(primaryButtonBys.get(currentStep));
    }

    /**
     * Verifying Cancel banner content on Step x of Cancel Employee Card page
     * @param currentStep
     * @throws Exception
     */
    @Override
    public void verifyCancelBannerCancelEmployeeCardStepX(int currentStep) throws Exception{
        Logger.logAction(String.format("Verifying the content of Cancel Banner Warning %s of Cancel Employee Card",currentStep));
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
     * Click "Leave" CTA of Cancel Banner on Step x of Cancel Employee Card page
     * @throws Exception
     * @param currentStep
     */
    @Override
    public void clickOnLeaveButtonCancelEmployeeCardStepX(int currentStep) throws Exception{
        Logger.logAction(String.format("Clicking on Leave button on Step %s of Cancel Employee Card",currentStep));
        takeovers.get(currentStep).clickOnLeaveButton();
    }

    /**
     * Click "Stay" CTA of Cancel Banner on Step x of Cancel Employee Card page
     * @throws Exception
     * @param currentStep
     */
    @Override
    public void clickOnStayButtonCancelEmployeeCardStepX(int currentStep) throws Exception{
        Logger.logAction(String.format("Clicking on Stay button on Step %s of Cancel Employee Card",currentStep));
        takeovers.get(currentStep).clickOnStayButton();
    }

    /**
     * Click "Cancel" CTA on Step x of Cancel Employee Card page
     * @throws Exception
     * @param currentStep
     */
    @Override
    public void clickOnCancelButtonCancelEmployeeCardStepX(int currentStep) throws Exception{
        Logger.logAction(String.format("Clicking on Cancel button on Step %s of Cancel Employee Card",currentStep));
        takeovers.get(currentStep).clickOnExitButton(cancelButtonsBys.get(currentStep));
    }

    /**
     * User selects "Credit card" in Cancel Employee Card - Step 1
     * @throws Exception
     */
    @Override
    public void selectCreditcardInCancelEmployeeCardForm() throws Exception {
        Logger.logAction("Selecting Account from the account dropdown");
        List<String> acctListDrop =
                Stream.concat(Arrays.asList(LocaleWeb.CancelEmployeeCard.cancelEmployeeCCDefaultDrpdwnTxt).stream(),
                                getAcctList().stream())
                        .collect(Collectors.toList());
        String acctList = acctListDrop.get(1);
        Logger.logComment(String.format("Account to be selected is '%s'",acctList));
        common.selectMenuAndClickOnOption(new ByChained(step1CancelEmployeeCCBodyBy,step1TCancelEmployeeCCYourAccountFDCSelectBy, step1CancelEmployeeCCYourAccountFDCSelectDropDownBy), 1,
                acctList, AutomationData.WAIT_TIME_3S);
        String accountSelected = common.getSelectedDropDownValue(new ByChained(step1CancelEmployeeCCBodyBy, step1TCancelEmployeeCCYourAccountFDCSelectBy, step1CancelEmployeeCCYourAccountFDCSelectDropDownBy),
                AutomationData.WAIT_TIME_3S);
        setAccountSelected(accountSelected);
    }

    /**
     * Verify mandatory inline error for Credit cards dropdown field
     * @throws Exception
     */
    @Override
    public void verifyCreditcardMandatoryInlineError() throws Exception{
        Logger.logAction("Verifying the inline error message when Credit card account is not selected");
        common.verifyTextByLocatorAndExpectedText(step1AccountInlineErr,LocaleWeb.CancelEmployeeCard.cancelEmployeeMandatoryErrTxt);
    }

    /**
     * Verify Content on Step 2 of Cancel Employee Card
     * @throws Exception
     */
    @Override
    public void verifyContentOnStep2OfCancelEmployeeCard() throws Exception {
        Logger.logAction("Verifying content on Cancel Employee Card Step 2 ");
        List<Map> eligibleAccts = BOS_InitCancelEmployeeCreditCard.getAccountList();
        for (Map account : eligibleAccts) {
            String accountName = ((String)account.get(BOS_Base.Key.accountName));
            if(accountName.equals(getAccountSelected()))
            {
                accountNumber = ((String)account.get(BOS_Base.Key.cardNumber));
                Logger.logComment(String.format("Credit card number is %s",accountNumber));
                employeeName = ((String)account.get("holderName"));
                Logger.logComment(String.format("Employee Name on Card is %s",employeeName));
                break;
            }
        }
        common.verifyTextByLocatorAndExpectedText(step2StepperDetails,LocaleWeb.CancelEmployeeCard.cancelEmployeeStep2StepperDetail);
        common.verifyTextByLocatorAndExpectedText(step2BodyTxt,LocaleWeb.CancelEmployeeCard.cancelEmployeeStep2BodyTxt);
        common.verifyTextByLocatorAndExpectedText(step2CardInfoTxt,LocaleWeb.CancelEmployeeCard.cancelEmployeeCardInfoTxt);
        common.verifyTextByLocatorAndExpectedText(step2CreditCardLabel,LocaleWeb.CancelEmployeeCard.cancelEmployeeCCLabel);
        common.verifyTextByLocatorAndExpectedText(step2CreditCardValue,accountNumber);
        common.verifyTextByLocatorAndExpectedText(step2EmployeeNameOnCardLabel,LocaleWeb.CancelEmployeeCard.cancelEmployeeNameOnCardLabel);
        common.verifyTextByLocatorAndExpectedText(step2mployeeNameOnCardValue,employeeName);
    }

    /**
     * Verify Content on Step 3 of Cancel Employee Card
     * @throws Exception
     */
    @Override
    public void verifyContentOnStep3OfCancelEmployeeCard() throws Exception {
        Logger.logAction("Verifying content on Cancel Employee Card Step 3 ");
        common.verifyTextByLocatorAndExpectedText(step3StepperDetail,LocaleWeb.CancelEmployeeCard.cancelEmployeeStep3StepperDetail);
        common.verifyTextByLocatorAndExpectedText(step3TitleHeader,LocaleWeb.CancelEmployeeCard.cancelEmployeeStep3BodyHeader);
        common.verifyTextByLocatorAndExpectedText(step3SuccessMsg,LocaleWeb.CancelEmployeeCard.cancelEmployeeSuccessMsg);
        common.verifyTextByLocatorAndExpectedText(step3ReferenceNum,LocaleWeb.CancelEmployeeCard.cancelEmployeeRefNum);
        common.verifyTextByLocatorAndExpectedText(step3CancellingTxt,LocaleWeb.CancelEmployeeCard.cancelEmployeeCancellingTxt);
        common.verifyTextByLocatorAndExpectedText(step3CreditCardLabel,LocaleWeb.CancelEmployeeCard.cancelEmployeeCCLabel);
        common.verifyTextByLocatorAndExpectedText(step3CreditCardValue,accountNumber);
        common.verifyTextByLocatorAndExpectedText(step3EmployeeNameOnCardLabel,LocaleWeb.CancelEmployeeCard.cancelEmployeeNameOnCardLabel);
        common.verifyTextByLocatorAndExpectedText(step3EmployeeNameOnCardValue,employeeName);
    }

    /**
     * Validate Edit button functionality - Cancel Employee Card Step 2
     */
    @Override
    public void validateEditButtonFunctionalityCancelEmployeeCard() throws Exception{
        Logger.logAction("Verifying Edit button functionality");
        Logger.logComment("Click on Edit button - Cancel Employee Card Step 2");
        clickElementBy(step2EditBtn,AutomationData.WAIT_TIME_5S);
        verifyUserIsOnStepXOfCancelEmployeeCard(1);
        Logger.logComment("Verifying the values selected previously is still present.");
        common.verifyTextByLocatorAndExpectedText(step1AccountSelectedXpath,getAccountSelected());
    }
}

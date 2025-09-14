package com.quantum.steps.ui.manageCard.manageCashAdvance;

import com.quantum.interfaces.ManageCashAdvanceInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.manageCards.manageCashAdvance.BOS_InitCashAdvanceCreditCard;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public abstract class ManageCashAdvanceBase extends PageObject_Base implements ManageCashAdvanceInterface {

    protected ThreadLocal<List<String>> acctList = new ThreadLocal<>();
    protected static String accountSelected,cardholderName,cardNumber,acctFromList,creditLimits,dailyDollarAmt,dailyNoOfCasAdv,monthlyDollarAmt,monthlyNoOfCashAdv;

    // Step 1:
    private static final By pageTitle = By.id("cash-advance-preferences-step-1-inline-takeover-takeover-title");
    private final By step1ManageCashAdvBodyBy = By.xpath("//*[@class='takeover-body']");
    private final By step1ManageCashAdvAccountFDCSelectBy = By.xpath(".//fdc-dropdown[@formcontrolname='accountIndex']");
    private final By step1ManageCashAdvAccountFDCSelectDropDownBy = By.xpath(".//select[contains(@class,'select')]");
    private static final By step1StepperLabel = By.id("cash-advance-preferences-step-1-inline-takeover-takeover-stepper-step-label");
    private static final By step1StepperDetails = By.id("cash-advance-preferences-step-1-inline-takeover-takeover-stepper-step-name");
    private static final By step1BodyTxt = By.xpath(String.format("//form//p[contains(text(),\"%s\")]", LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvSelectPreferenceTxt));
    private static final By step1MasterCardLabel = By.xpath("//fdc-dropdown[@id='cash-advance-preferences-step-1-account-index']//label");
    private static final By step1MasterCardDefaultTxt = By.xpath(String.format("//fdc-dropdown[@id='cash-advance-preferences-step-1-account-index']//option[contains(text(),'%s')]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvMCDrpdwnDefaultTxt));
    private static final By step1MasterCardSubheader = By.xpath(String.format("//div[contains(@class,'fdc-title1') and contains(text(),'%s')]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvMCSubHeader));
    private static final By step1EmployeeNameLabel = By.xpath(String.format("//div[contains(text(),'%s')]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvEmployeeNameLabel));
    private static final By step1EmployeeNameValue = By.xpath(String.format("//div[contains(text(),'%s')]//following-sibling::div[1]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvEmployeeNameLabel));
    private static final By step1CreditLimitLabel = By.xpath(String.format("//form//div[contains(text(),'%s')]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvCreditLimitLabel));
    private static final By step1CreditLimitValue = By.xpath(String.format("//form//div[contains(text(),'%s')]//following-sibling::div[1]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvCreditLimitLabel));
    private static final By step1DailyLimitsSubheader = By.xpath(String.format("//div[contains(@class,'fdc-title1') and contains(text(),'%s')]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvDailyLimitSubHeader));
    private static final By step1DLTotalDollarAmountLabel = By.xpath(String.format("//div[contains(@class,'fdc-title1') and contains(text(),'%s')]//following-sibling::div[contains(text(),'%s')]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvDailyLimitSubHeader,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvTotalDollarAmtLabel));
    private static final By step1DLTotalDollarAmountValue = By.xpath(String.format("//div[contains(@class,'fdc-title1') and contains(text(),'%s')]//following-sibling::div[contains(text(),'%s')]//following-sibling::div[1]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvDailyLimitSubHeader,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvTotalDollarAmtLabel));
    private static final By step1DLTotalNoOfCashAdvLabel = By.xpath(String.format("//div[contains(@class,'fdc-title1') and contains(text(),'%s')]//following-sibling::div[contains(text(),'%s')]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvDailyLimitSubHeader,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvTotalNumOfCashAdvLabel));
    private static final By step1DLTotalNoOfCashAdvValue = By.xpath(String.format("//div[contains(@class,'fdc-title1') and contains(text(),'%s')]//following-sibling::div[contains(text(),'%s')]//following-sibling::div[1]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvDailyLimitSubHeader,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvTotalNumOfCashAdvLabel));
    private static final By step1MonthlyStmtSubheader = By.xpath(String.format("//div[contains(@class,'fdc-title1') and contains(text(),'%s')]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvMonthlyStmtSubHeader));
    private static final By step1MLTotalDollarAmountLabel = By.xpath(String.format("//div[contains(@class,'fdc-title1') and contains(text(),'%s')]//following-sibling::div[contains(text(),'%s')]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvMonthlyStmtSubHeader,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvTotalDollarAmtLabel));
    private static final By step1MLTotalDollarAmountValue = By.xpath(String.format("//div[contains(@class,'fdc-title1') and contains(text(),'%s')]//following-sibling::div[contains(text(),'%s')]//following-sibling::div[1]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvMonthlyStmtSubHeader,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvTotalDollarAmtLabel));
    private static final By step1MLTotalNoOfCashAdvLabel = By.xpath(String.format("//div[contains(@class,'fdc-title1') and contains(text(),'%s')]//following-sibling::div[contains(text(),'%s')]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvMonthlyStmtSubHeader,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvTotalNumOfCashAdvLabel));
    private static final By step1MLTotalNoOfCashAdvValue = By.xpath(String.format("//div[contains(@class,'fdc-title1') and contains(text(),'%s')]//following-sibling::div[contains(text(),'%s')]//following-sibling::div[1]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvMonthlyStmtSubHeader,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvTotalNumOfCashAdvLabel));
    private static final By step1RestrictQuestion = By.xpath("//fdc-radio-button-group[@id='cash-advance-preferences-step-1-cash-advance-option']//legend");
    private static final By step1RestrictQuestionOptionNo = By.xpath(String.format("//fdc-radio-button-group[@id='cash-advance-preferences-step-1-cash-advance-option']//label[contains(text(),'%s')]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion1Option1));
    private static final By step1RestrictQuestionOptionRestrictAll = By.xpath(String.format("//fdc-radio-button-group[@id='cash-advance-preferences-step-1-cash-advance-option']//label[contains(text(),'%s')]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion1Option2));
    private static final By step1RestrictQuestionOptionSpecific = By.xpath(String.format("//fdc-radio-button-group[@id='cash-advance-preferences-step-1-cash-advance-option']//label[contains(text(),'%s')]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion1Option3));
    private static final By step1ChooseQuestion = By.xpath(String.format("//form//div[contains(text(),\"%s\")]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion2));
    private static final By step1DailyLimitsChkbox = By.xpath(String.format("//fdc-checkbox-refresh[@name='dailyLimitsCheckbox']//span[contains(text(),'%s')]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvDailyLimitSubHeader));
    private static final By step1MonthlyLimitsChkbox = By.xpath(String.format("//fdc-checkbox-refresh[@name='monthlyLimitsCheckbox']//span[contains(text(),'%s')]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvMonthlyStmtSubHeader));
    private static final By step1DailyLimitsSubtitle = By.xpath(String.format("//div[contains(@class,'fdc-subtitle1') and contains(text(),'%s')]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvDailyLimitSubHeader));
    private static final By step1DailyAmtOptionQuestion = By.xpath("//fdc-radio-button-group[@formcontrolname='dailyAmountOption']//legend");
    private static final By step1DailyAmtOptionNoChange = By.xpath(String.format("//fdc-radio-button-group[@formcontrolname='dailyAmountOption']//label[contains(text(),\"%s\")]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion3Option1));
    private static final By step1DailyAmtOptionNoLimit = By.xpath(String.format("//fdc-radio-button-group[@formcontrolname='dailyAmountOption']//label[contains(text(),\"%s\")]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion3Option2));
    private static final By step1DailyAmtOptionRestrict = By.xpath(String.format("//fdc-radio-button-group[@formcontrolname='dailyAmountOption']//label[contains(text(),\"%s\")]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion3Option3));
    private static final By step1DailyAmtOptionAmountLabel = By.xpath("//fdc-currency-input[@formcontrolname='newDailyAmountLimit']//label");
    private static final By step1DailyAmtOptionAmountInput = By.xpath("//fdc-currency-input[@formcontrolname='newDailyAmountLimit']//input");
    private static final By step1DailyNumOptionQuestion = By.xpath("//fdc-radio-button-group[@formcontrolname='dailyNumberOption']//legend");
    private static final By step1DailyNumberOptionNoChange = By.xpath(String.format("//fdc-radio-button-group[@formcontrolname='dailyNumberOption']//label[contains(text(),\"%s\")]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion4Option1));
    private static final By step1DailyNumberOptionNoLimit = By.xpath(String.format("//fdc-radio-button-group[@formcontrolname='dailyNumberOption']//label[contains(text(),\"%s\")]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion4Option2));
    private static final By step1DailyNumberOptionRestrict = By.xpath(String.format("//fdc-radio-button-group[@formcontrolname='dailyNumberOption']//label[contains(text(),\"%s\")]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion4Option3));
    private static final By step1DailyNumberOptionNoOfCashAdvLabel = By.xpath("//fdc-input[@formcontrolname='newDailyNumberLimit']//label");
    private static final By step1DailyNumberOptionNoOfCashAdvInput = By.xpath("//fdc-input[@formcontrolname='newDailyNumberLimit']//input");
    private static final By step1MonthlyStmtSubtitle = By.xpath(String.format("//div[contains(@class,'fdc-subtitle1') and contains(text(),'%s')]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvMonthlyStmtSubHeader));
    private static final By step1MonthlyAmtOptionQuestion = By.xpath("//fdc-radio-button-group[@formcontrolname='monthlyAmountOption']//legend");
    private static final By step1MonthlyAmtOptionNoChange = By.xpath(String.format("//fdc-radio-button-group[@formcontrolname='monthlyAmountOption']//label[contains(text(),\"%s\")]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion5Option1));
    private static final By step1MonthlyAmtOptionNoLimit = By.xpath(String.format("//fdc-radio-button-group[@formcontrolname='monthlyAmountOption']//label[contains(text(),\"%s\")]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion5Option2));
    private static final By step1MonthlyAmtOptionRestrict = By.xpath(String.format("//fdc-radio-button-group[@formcontrolname='monthlyAmountOption']//label[contains(text(),\"%s\")]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion5Option3));
    private static final By step1MonthlyAmtOptionAmountLabel = By.xpath("//fdc-currency-input[@formcontrolname='newMonthlyAmountLimit']//label");
    private static final By step1MonthlyAmtOptionAmountInput = By.xpath("//fdc-currency-input[@formcontrolname='newMonthlyAmountLimit']//input");
    private static final By step1MonthlyNumOptionQuestion = By.xpath("//fdc-radio-button-group[@formcontrolname='monthlyNumberOption']//legend");
    private static final By step1MonthlyNumberOptionNoChange = By.xpath(String.format("//fdc-radio-button-group[@formcontrolname='monthlyNumberOption']//label[contains(text(),\"%s\")]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion6Option1));
    private static final By step1MonthlyNumberOptionNoLimit = By.xpath(String.format("//fdc-radio-button-group[@formcontrolname='monthlyNumberOption']//label[contains(text(),\"%s\")]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion6Option2));
    private static final By step1MonthlyNumberOptionRestrict = By.xpath(String.format("//fdc-radio-button-group[@formcontrolname='monthlyNumberOption']//label[contains(text(),\"%s\")]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion6Option3));
    private static final By step1MonthlyNumberOptionNoOfCashAdvLabel = By.xpath("//fdc-input[@formcontrolname='newMonthlyNumberLimit']//label");
    private static final By step1MonthlyNumberOptionNoOfCashAdvInput = By.xpath("//fdc-input[@formcontrolname='newMonthlyNumberLimit']//input");
    private static final By step1MastercardInlineErr = By.xpath("//fdc-dropdown[@id='cash-advance-preferences-step-1-account-index']//span[starts-with(@id,'inline-error')]");
    private static final By step1CashAdvanceOptionNotSelectedErr = By.xpath("//fdc-radio-button-group[@formcontrolname='cashAdvanceOption']//span[starts-with(@id,'inline-error')]");
    private static final By step1ChooseCashAdvanceChkbxNotSelectedErr = By.xpath("//span[contains(@id,'cash-advance-preferences-error')]");
    private static final By step1DailyLimitsAmountRadioBtnsNotSelectedErr = By.xpath("//fdc-radio-button-group[@formcontrolname='dailyAmountOption']//span[starts-with(@id,'inline-error')]");
    private static final By step1DailyLimitsNoOfCashAdvRadioBtnsNotSelectedErr = By.xpath("//fdc-radio-button-group[@formcontrolname='dailyNumberOption']//span[starts-with(@id,'inline-error')]");
    private static final By step1DailyLimitsAmountInputErr = By.xpath("//fdc-currency-input[@formcontrolname='newDailyAmountLimit']//span");
    private static final By step1DailyLimitsNumOfCashAdvInputErr = By.xpath("//fdc-input[@formcontrolname='newDailyNumberLimit']//span");
    private static final By step1MonthlyLimitsAmountRadioBtnsNotSelectedErr = By.xpath("//fdc-radio-button-group[@formcontrolname='monthlyAmountOption']//span[starts-with(@id,'inline-error')]");
    private static final By step1MonthlyLimitsNoOfCashAdvRadioBtnsNotSelectedErr = By.xpath("//fdc-radio-button-group[@formcontrolname='monthlyNumberOption']//span[starts-with(@id,'inline-error')]");
    private static final By step1MonthlyLimitsAmountInputErr = By.xpath("//fdc-currency-input[@formcontrolname='newMonthlyAmountLimit']//span");
    private static final By step1MonthlyLimitsNumOfCashAdvInputErr = By.xpath("//fdc-input[@formcontrolname='newMonthlyNumberLimit']//span");
    private static final By step1TopNotificationBanner = By.xpath("//fdc-notification-banner");
    private static final By step1TopNotificationHeader = By.xpath("//fdc-notification-banner//div[@heading]");
    private static final By step1TopNotificationBodyTxt = By.xpath("//fdc-notification-banner//p[contains(@class,'fdc-subtitle2')]");
    private static final By step1TopNotificationErrs = By.xpath("//fdc-notification-banner//fdc-link//span");
    private static final By step1TopNotificationAmountInputMissingErr = By.xpath(String.format("//fdc-notification-banner//fdc-link//span[contains(text(),\"%s\")]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvMissingAmountErr));
    private static final By step1TopNotificationAmtFormatErr = By.xpath(String.format("//fdc-notification-banner//fdc-link//span[contains(text(),\"%s\")]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvAmountFormatErr));
    private static final By step1TopNotificationAmtRangeErr = By.xpath(String.format("//fdc-notification-banner//fdc-link//span[contains(text(),\"%s\")]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvAmountRangeErr));
    private static final By step1TopNotificationNoOfCashAdvMissingErr = By.xpath(String.format("//fdc-notification-banner//fdc-link//span[contains(text(),\"%s\")]",LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvMissingNoOfCashAdvErr));

    //Step 2 :
    private static final By step2PageHeader = By.id("cash-advance-preferences-2-title");
    private static final By step2Stepper = By.id("cash-advance-preferences-2-inline-takeover-takeover-stepper-step-label");
    private static final By step2StepperDetails = By.id("cash-advance-preferences-2-inline-takeover-takeover-stepper-step-name");
    private static final By step2BodyTxt = By.id("cash-advance-preferences-2-description");
    private static final By step2MastercardLabel = By.id("cash-advance-preferences-2-mastercard-label");
    private static final By step2MastercardValue = By.id("cash-advance-preferences-2-mastercard-value");
    private static final By step2RequestTypeLabel = By.id("cash-advance-preferences-2-cashAdvanceOption-label");
    private static final By step2RequestTypeValue = By.id("cash-advance-preferences-2-cashAdvanceOption-value");
    private static final By step2EmployeeNameLabel = By.id("cash-advance-preferences-2-employeename-label");
    private static final By step2EmployeeNameValue = By.id("cash-advance-preferences-2-employeename-value");
    private static final By step2DailyLimitsHeader = By.id("cash-advance-preferences-2-dailylimit");
    private static final By step2DailyDollarAmtLabel = By.id("cash-advance-preferences-2-dailyamount-label");
    private static final By step2DailyDollarAmtValue =  By.id("cash-advance-preferences-2-dailyamount-value");
    private static final By step2DailyCashAdvLabel = By.id("cash-advance-preferences-2-dailynumber-label");
    private static final By step2DailyCashAdvValue =  By.id("cash-advance-preferences-2-dailynumber-value");
    private static final By step2MonthlyLimitsHeader = By.id("cash-advance-preferences-2-monthlylimit");
    private static final By step2MonthlyDollarAmtLabel = By.id("cash-advance-preferences-2-monthlyamount-label");
    private static final By step2MonthlyDollarAmtValue =  By.id("cash-advance-preferences-2-monthlyamount-value");
    private static final By step2MonthlyCashAdvLabel = By.id("cash-advance-preferences-2-monthlynumber-label");
    private static final By step2MonthlyCashAdvValue =  By.id("cash-advance-preferences-2-monthlynumber-value");
    private static final By step2EditBtn = By.id("cash-advance-preferences-2-inline-takeover-takeover-secondary-button");

    //Step 3:
    private static final By step3Stepper = By.id("cash-advance-preferences-3-takeover-takeover-stepper-step-label");
    private static final By step3StepperDetails = By.id("cash-advance-preferences-3-takeover-takeover-stepper-step-name");
    private static final By step3PageTitle = By.id("cash-advance-preferences-3-title");
    private static final By step3BodyTxt = By.xpath("//div[contains(@class,'fdc-title2')]");
    private static final By step3ReferenceNum = By.id("cash-advance-preferences-3-reference");
    private static final By step3MastercardLabel = By.id("cash-advance-preferences-3-mastercard-label");
    private static final By step3MastercardValue = By.id("cash-advance-preferences-3-mastercard-value");
    private static final By step3RequestTypeLabel = By.id("cash-advance-preferences-3-cashAdvanceOption-label");
    private static final By step3RequestTypeValue = By.id("cash-advance-preferences-3-cashAdvanceOption-value");
    private static final By step3EmployeeNameLabel = By.id("cash-advance-preferences-3-employeename-label");
    private static final By step3EmployeeNameValue = By.id("cash-advance-preferences-3-employeename-value");
    private static final By step3DailyLimitsHeader = By.id("cash-advance-preferences-3-dailylimit");
    private static final By step3DailyDollarAmtLabel = By.id("cash-advance-preferences-3-dailyamount-label");
    private static final By step3DailyDollarAmtValue =  By.id("cash-advance-preferences-3-dailyamount-value");
    private static final By step3DailyCashAdvLabel = By.id("cash-advance-preferences-3-dailynumber-label");
    private static final By step3DailyCashAdvValue =  By.id("cash-advance-preferences-3-dailynumber-value");
    private static final By step3MonthlyLimitsHeader = By.id("cash-advance-preferences-3-monthlylimit");
    private static final By step3MonthlyDollarAmtLabel = By.id("cash-advance-preferences-3-monthlyamount-label");
    private static final By step3MonthlyDollarAmtValue =  By.id("cash-advance-preferences-3-monthlyamount-value");
    private static final By step3MonthlyCashAdvLabel = By.id("cash-advance-preferences-3-monthlynumber-label");
    private static final By step3MonthlyCashAdvValue =  By.id("cash-advance-preferences-3-monthlynumber-value");

    private static List<By> primaryButtonBys =
            List.of(By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='cash-advance-preferences-step-1-inline-takeover-takeover-primary-button']//button"),
                    By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='cash-advance-preferences-step-1-inline-takeover-takeover-primary-button']//button"),
                    By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='cash-advance-preferences-2-inline-takeover-takeover-primary-button']//button"),
                    By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='cash-advance-preferences-3-takeover-takeover-primary-button']//button"));

    private List<Takeover> takeovers =
            List.of(new Takeover(By.xpath("//app-cash-advance-preferences-step0//div[contains(@class,'inline-takeover')]"), 3),
                    new Takeover(By.xpath("//app-cash-advance-preferences-step1//div[contains(@class,'inline-takeover')]"), 3),
                    new Takeover(By.xpath("//app-cash-advance-preferences-step2//div[contains(@class,'inline-takeover')]"), 3),
                    new Takeover(By.xpath("//app-cash-advance-preferences-step3//div[contains(@class,'inline-takeover')]"), 3));

    private static List<By> stepLabelBys =
            List.of(By.id("cash-advance-preferences-step-0-inline-takeover-takeover-stepper-step-label"),
                    By.id("cash-advance-preferences-step-1-inline-takeover-takeover-stepper-step-label"),
                    By.id("cash-advance-preferences-2-inline-takeover-takeover-stepper-step-label"),
                    By.id("cash-advance-preferences-3-takeover-takeover-stepper-step-label"));

    private static List<By> cancelButtonsBys =
            List.of(By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='cash-advance-preferences-step-0-inline-takeover-takeover-bottom-link']"),
                    By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='cash-advance-preferences-step-1-inline-takeover-takeover-bottom-link']"),
                    By.xpath("//div[@class='hide-browser-button-layout']//fdc-button[@id='cash-advance-preferences-2-inline-takeover-takeover-bottom-link']"));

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
     * Get all the eligible accounts that should be displayed in Credit card account dropdown
     * @throws Exception
     */
    @Override
    public void getAccountsEligibleInCreditCardDropdown() throws Exception {
        setAcctList(BOS_InitCashAdvanceCreditCard.getAccountNamesFromAPI());
    }

    @Override
    public void verifyManageCashAdvanceStep1Content() throws Exception {

        Logger.logAction("Verifying the content on Manage cash advance preferences Step 1 of 3");
        common.verifyTextByLocatorAndExpectedText(pageTitle, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvPageHeader);
        common.verifyTextByLocatorAndExpectedText(step1StepperLabel, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvStep1Stepper);
        common.verifyTextByLocatorAndExpectedText(step1StepperDetails, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvStep1StepperDetails);
        common.verifyTextByLocatorAndExpectedText(step1BodyTxt, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvSelectPreferenceTxt);

        Logger.logComment("Verifying the Dropdown");
        common.verifyTextByLocatorAndExpectedText(step1MasterCardLabel,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvCreditCardLabel);
        common.verifyTextByLocatorAndExpectedText(step1MasterCardDefaultTxt,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvMCDrpdwnDefaultTxt);
        selectCreditcardInManageCashAdvanceForm();

        Logger.logComment("Fetching the credit limit,card number and card holder name");
        List<Map> eligibleAccts = BOS_InitCashAdvanceCreditCard.getAccountList();
        for (Map account : eligibleAccts) {
            String accountName = ((String)account.get("label"));
            if(accountName.equals(accountSelected))
            {
                cardNumber = ((String)account.get("cardNumber"));
                Logger.logComment(String.format("Employee Name on Card is %s",cardNumber));
                float creditLimit = (float) account.get("creditLimit");
                creditLimits= formatDollarValue(creditLimit);
                Logger.logComment(String.format("Credit Limit is %s",creditLimits));
                cardholderName = ((String)account.get("holderName"));
                Logger.logComment(String.format("Employee Name on Card is %s",cardholderName));
                break;
            }
        }

        Logger.logComment("Verifying the Mastercard sub section");
        common.verifyTextByLocatorAndExpectedText(step1MasterCardSubheader,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvMCSubHeader.concat(" ").concat(cardNumber));
        common.verifyTextByLocatorAndExpectedText(step1DailyLimitsSubheader,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvDailyLimitSubHeader);
        common.verifyTextByLocatorAndExpectedText(step1EmployeeNameLabel,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvEmployeeNameLabel);
        common.verifyTextByLocatorAndExpectedText(step1EmployeeNameValue,cardholderName);
        common.verifyTextByLocatorAndExpectedText(step1CreditLimitLabel,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvCreditLimitLabel);
        common.verifyTextByLocatorAndExpectedText(step1CreditLimitValue, String.valueOf(creditLimits));

        Logger.logComment("Verifying Daily Limits section");
        common.verifyTextByLocatorAndExpectedText(step1DailyLimitsSubheader,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvDailyLimitSubHeader);
        common.verifyTextByLocatorAndExpectedText(step1DLTotalDollarAmountLabel,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvTotalDollarAmtLabel);
        common.verifyTextByLocatorAndExpectedText(step1DLTotalDollarAmountValue,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvNoRestrictions);
        common.verifyTextByLocatorAndExpectedText(step1DLTotalNoOfCashAdvLabel,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvTotalNumOfCashAdvLabel);
        common.verifyTextByLocatorAndExpectedText(step1DLTotalNoOfCashAdvValue,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvNoRestrictions);

        Logger.logComment("Verifying Monthly statement period limits section");
        common.verifyTextByLocatorAndExpectedText(step1MonthlyStmtSubheader,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvMonthlyStmtSubHeader);
        common.verifyTextByLocatorAndExpectedText(step1MLTotalDollarAmountLabel,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvTotalDollarAmtLabel);
        common.verifyTextByLocatorAndExpectedText(step1MLTotalDollarAmountValue,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvNoRestrictions);
        common.verifyTextByLocatorAndExpectedText(step1MLTotalNoOfCashAdvLabel,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvTotalNumOfCashAdvLabel);
        common.verifyTextByLocatorAndExpectedText(step1MLTotalNoOfCashAdvValue,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvNoRestrictions);

        Logger.logComment("Verifying - Would you like to restrict cash advances on this credit card? section");
        common.verifyTextByLocatorAndExpectedText(step1RestrictQuestion,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion1);
        common.verifyTextByLocatorAndExpectedText(step1RestrictQuestionOptionNo,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion1Option1);
        common.verifyTextByLocatorAndExpectedText(step1RestrictQuestionOptionRestrictAll,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion1Option2);
        common.verifyTextByLocatorAndExpectedText(step1RestrictQuestionOptionSpecific,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion1Option3);

        Logger.logComment("Selecting - Yes, but set up specific cash advance limitations on this credit card -radio button");
        clickElementBy(step1RestrictQuestionOptionSpecific,AutomationData.WAIT_TIME_3S);
        Assert.assertTrue(isElementExistsOnScreenBy(step1ChooseQuestion,AutomationData.WAIT_TIME_5S),"Choose your cash advance preferences for this card -section should be displayed.");

        Logger.logComment("Verifying - Choose your cash advance preferences for this card section");
        common.verifyTextByLocatorAndExpectedText(step1DailyLimitsChkbox,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvDailyLimitSubHeader);
        common.verifyTextByLocatorAndExpectedText(step1MonthlyLimitsChkbox,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvMonthlyStmtSubHeader);

        Logger.logComment("Selecting - Daily Limits Checkbox");
        clickElement(step1DailyLimitsChkbox);
        Logger.logComment("Verifying Daily Dollar Amount");
        Assert.assertTrue(isElementExistsOnScreenBy(step1DailyAmtOptionQuestion,AutomationData.WAIT_TIME_3S),"Daily Limits questions should be displayed");
        common.verifyTextByLocatorAndExpectedText(step1DailyLimitsSubtitle,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvDailyLimitSubHeader);
        common.verifyTextByLocatorAndExpectedText(step1DailyAmtOptionQuestion,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion3);
        common.verifyTextByLocatorAndExpectedText(step1DailyAmtOptionNoChange,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion3Option1);
        common.verifyTextByLocatorAndExpectedText(step1DailyAmtOptionNoLimit,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion3Option2);
        common.verifyTextByLocatorAndExpectedText(step1DailyAmtOptionRestrict,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion3Option3);

        Logger.logComment("Selecting Restrict daily dollar amount option");
        clickElement(step1DailyAmtOptionRestrict);
        Assert.assertTrue(isElementExistsOnScreenBy(step1DailyAmtOptionAmountLabel,AutomationData.WAIT_TIME_3S),"Amount field should be displayed.");

        Logger.logComment("Verifying Daily Number of Cash Advances");
        common.verifyTextByLocatorAndExpectedText(step1DailyNumOptionQuestion,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion4);
        common.verifyTextByLocatorAndExpectedText(step1DailyNumberOptionNoChange,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion4Option1);
        common.verifyTextByLocatorAndExpectedText(step1DailyNumberOptionNoLimit,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion4Option2);
        common.verifyTextByLocatorAndExpectedText(step1DailyNumberOptionRestrict,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion4Option3);

        Logger.logComment("Selecting Restrict daily number of cash advances option");
        clickElement(step1DailyNumberOptionRestrict);
        Assert.assertTrue(isElementExistsOnScreenBy(step1DailyNumberOptionNoOfCashAdvLabel,AutomationData.WAIT_TIME_3S),"Number of cash advances field should be displayed.");

        Logger.logComment("Selecting - Monthly statement period limits Checkbox");
        clickElement(step1MonthlyLimitsChkbox);
        scrollToElement(step1MonthlyAmtOptionQuestion);
        Logger.logComment("Verifying Monthly Dollar Amount");
        Assert.assertTrue(isElementExistsOnScreenBy(step1MonthlyAmtOptionQuestion,AutomationData.WAIT_TIME_3S),"Monthly Limits questions should be displayed");
        common.verifyTextByLocatorAndExpectedText(step1MonthlyStmtSubtitle,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvMonthlyStmtSubHeader);
        common.verifyTextByLocatorAndExpectedText(step1MonthlyAmtOptionQuestion,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion5);
        common.verifyTextByLocatorAndExpectedText(step1MonthlyAmtOptionNoChange,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion5Option1);
        common.verifyTextByLocatorAndExpectedText(step1MonthlyAmtOptionNoLimit,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion5Option2);
        common.verifyTextByLocatorAndExpectedText(step1MonthlyAmtOptionRestrict,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion5Option3);

        Logger.logComment("Selecting Restrict monthly dollar amount option");
        clickElement(step1MonthlyAmtOptionRestrict);
        Assert.assertTrue(isElementExistsOnScreenBy(step1MonthlyAmtOptionAmountLabel,AutomationData.WAIT_TIME_3S),"Amount field should be displayed.");

        Logger.logComment("Verifying Daily Number of Cash Advances");
        common.verifyTextByLocatorAndExpectedText(step1MonthlyNumOptionQuestion,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion6);
        common.verifyTextByLocatorAndExpectedText(step1MonthlyNumberOptionNoChange,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion6Option1);
        common.verifyTextByLocatorAndExpectedText(step1MonthlyNumberOptionNoLimit,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion6Option2);
        common.verifyTextByLocatorAndExpectedText(step1MonthlyNumberOptionRestrict,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion6Option3);
        Logger.logComment("Selecting Restrict monthly number of cash advances option");
        clickElement(step1MonthlyNumberOptionRestrict);
        Assert.assertTrue(isElementExistsOnScreenBy(step1MonthlyNumberOptionNoOfCashAdvLabel,AutomationData.WAIT_TIME_3S),"Number of cash advances field should be displayed.");

    }

    /**
     * User selects "Credit card" in Manage Cash Advance Preferences - Step 1
     * @throws Exception
     */
    @Override
    public void selectCreditcardInManageCashAdvanceForm() throws Exception {
        Logger.logAction("Selecting Account from the account dropdown");
        List<String> acctListDrop =
                Stream.concat(Arrays.asList(LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvMCDrpdwnDefaultTxt).stream(),
                                getAcctList().stream())
                        .collect(Collectors.toList());
        accountSelected = acctListDrop.get(1);
        acctFromList = acctListDrop.get(1).replace("-","");
        Logger.logComment(String.format("Account to be selected is '%s'",acctFromList));
        common.selectMenuAndClickOnOption(new ByChained(step1ManageCashAdvBodyBy,step1ManageCashAdvAccountFDCSelectBy, step1ManageCashAdvAccountFDCSelectDropDownBy), 1,
                acctFromList, AutomationData.WAIT_TIME_3S);
    }

    /**
     * Verify User is Step X of Manage Cash Advance Preferences flow
     * @param currentStep
     * @throws Exception
     */
    @Override
    public void verifyUserIsOnStepXOfManageCashAdvance(int currentStep) throws Exception {
        Logger.logAction(String.format("Verifying the stepper on Step - %s of Manage Cash Advance Preferences",currentStep));
        waitForAnElementPresenceToBeLocatedBy(stepLabelBys.get(currentStep), AutomationData.WAIT_TIME_30S);
        takeovers.get(currentStep).verifyStepTextOnStepX(currentStep,
                stepLabelBys.get(currentStep),
                LocaleWeb.TakeoverThreeSteps.stepProgressBarText);
    }

    /**
     * Verifying Cancel banner content on Step x of Manage Cash Advance Preferences flow
     * @param currentStep
     * @throws Exception
     */
    @Override
    public void verifyCancelBannerManageCashAdvanceStepX(int currentStep) throws Exception {
        Logger.logAction(String.format("Verifying the content of Cancel Banner Warning %s of Manage Cash Advance Preferences",currentStep));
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
     * Click "Leave" CTA of Cancel Banner on Step x of Manage Cash Advance Preferences flow
     * @throws Exception
     * @param currentStep
     */
    @Override
    public void clickOnLeaveButtonManageCashAdvanceStepX(int currentStep) throws Exception {
        Logger.logAction(String.format("Clicking on Leave button on Step %s of Manage Cash Advance Preferences flow",currentStep));
        takeovers.get(currentStep).clickOnLeaveButton();
    }

    /**
     * Click "Stay" CTA of Cancel Banner on Step x of Manage Cash Advance Preferences flow
     * @param currentStep
     */
    @Override
    public void clickOnStayButtonManageCashAdvanceStepX(int currentStep) throws Exception {
        Logger.logAction(String.format("Clicking on Stay button on Step %s of Manage Cash Advance Preferences flow",currentStep));
        takeovers.get(currentStep).clickOnStayButton();
    }

    /**
     * Click "Cancel" CTA on Step x of Manage Cash Advance Preferences flow
     * @throws Exception
     * @param currentStep
     */
    @Override
    public void clickOnCancelButtonManageCashAdvanceStepX(int currentStep) throws Exception {
        Logger.logAction(String.format("Clicking on Cancel button on Step %s of Manage Cash Advance Preferences flow",currentStep));
        takeovers.get(currentStep).clickOnExitButton(cancelButtonsBys.get(currentStep));
    }

    /**
     * Select radio button based on the input selection parameter passed for "Would you like to restrict cash advances on this credit card?" on Step 1
     * @param option
     * @throws Exception
     */
    @Override
    public void selectRestrictCashAdvanceQuestion(String option) throws Exception {
        switch (option){
            case "No": Logger.logComment(String.format("Selecting option %s", LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion1Option1));
                clickElementBy(step1RestrictQuestionOptionNo, AutomationData.WAIT_TIME_5S);
                break;
            case "Restrict All": Logger.logComment(String.format("Selecting option %s", LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion1Option2));
                clickElementBy(step1RestrictQuestionOptionRestrictAll, AutomationData.WAIT_TIME_5S);
                break;
            case "Specific" : Logger.logComment(String.format("Selecting option %s", LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion1Option3));
                clickElementBy(step1RestrictQuestionOptionSpecific, AutomationData.WAIT_TIME_5S);
                break;
            default: Assert.fail(String.format("Selection made '%s' - Would you like to restrict cash advances on this credit card - is NOT a supported option", option));
        }
    }

    /**
     * Select checkbox based on the input selection parameter passed for "Choose your cash advance preferences for this card." on Step 1
     * @param option
     * @throws Exception
     */
    @Override
    public void selectCashAdvancePreferenceQuestion(String option) throws Exception {
        switch (option){
            case "Daily limits" : Logger.logComment(String.format("Selecting option %s", LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvDailyLimitSubHeader));
                clickElementBy(step1DailyLimitsChkbox, AutomationData.WAIT_TIME_5S);
                break;
            case "Monthly statement period limits" : Logger.logComment(String.format("Selecting option %s", LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvMonthlyStmtSubHeader));
                clickElementBy(step1MonthlyLimitsChkbox, AutomationData.WAIT_TIME_5S);
                break;
            case "Both": Logger.logComment(String.format("Selecting option %s", LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvDailyLimitSubHeader));
                clickElementBy(step1DailyLimitsChkbox, AutomationData.WAIT_TIME_5S);
                Logger.logComment(String.format("Selecting option %s", LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvMonthlyStmtSubHeader));
                clickElementBy(step1MonthlyLimitsChkbox, AutomationData.WAIT_TIME_5S);
                break;
            default: Assert.fail(String.format("Selection made '%s' - Choose your cash advance preferences for this card - is NOT a supported option", option));
        }
    }

    /**
     * Select radio button on the input selection parameter passed for "Would you like to limit the total dollar amount for daily cash advances for this credit card?"
     * and Would you like to limit the number of daily cash advances? on Step 1
     * @param optionDollarAmt
     * @param optionNoOfCashAdv
     * @throws Exception
     */
    @Override
    public void selectDailyLimitsCashAdvance(String optionDollarAmt, String optionNoOfCashAdv) throws Exception {
        switch (optionDollarAmt){
            case "No Change" : Logger.logComment(String.format("Selecting option %s", LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion3Option1));
                clickElementBy(step1DailyAmtOptionNoChange, AutomationData.WAIT_TIME_5S);
                break;
            case "No Limit" : Logger.logComment(String.format("Selecting option %s", LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion3Option2));
                clickElementBy(step1DailyAmtOptionNoLimit, AutomationData.WAIT_TIME_5S);
                break;
            case "Restrict" : Logger.logComment(String.format("Selecting option %s", LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion3Option3));
                clickElementBy(step1DailyAmtOptionRestrict, AutomationData.WAIT_TIME_5S);
                break;
            default:
                Assert.fail(String.format("Selection made '%s' - Would you like to limit the total dollar amount for daily cash advances for this credit card? - is NOT a supported option", optionDollarAmt));
        }
        switch (optionNoOfCashAdv){
            case "No Change" : Logger.logComment(String.format("Selecting option %s", LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion4Option1));
                clickElementBy(step1DailyNumberOptionNoChange, AutomationData.WAIT_TIME_5S);
                break;
            case "No Limit" : Logger.logComment(String.format("Selecting option %s", LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion4Option2));
                clickElementBy(step1DailyNumberOptionNoLimit, AutomationData.WAIT_TIME_5S);
                break;
            case "Restrict" : Logger.logComment(String.format("Selecting option %s", LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion4Option3));
                clickElementBy(step1DailyNumberOptionRestrict, AutomationData.WAIT_TIME_5S);
                break;
            default: Assert.fail(String.format("Selection made '%s' - Would you like to limit the number of daily cash advances? - is NOT a supported option", optionNoOfCashAdv));
        }
    }

    /**
     * Select radio button on the input selection parameter passed for "Would you like to limit the total dollar amount for cash advances over a statement period for the chosen card?"
     * and Would you like to limit the number of cash advances per statement period? on Step 1
     * @param optionDollarAmt
     * @param optionNoOfCashAdv
     * @throws Exception
     */
    @Override
    public void selectMonthlyStatementPeriodLimits(String optionDollarAmt, String optionNoOfCashAdv) throws Exception {
        switch (optionDollarAmt){
            case "No Change" : Logger.logComment(String.format("Selecting option %s", LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion5Option1));
                clickElementBy(step1MonthlyAmtOptionNoChange, AutomationData.WAIT_TIME_5S);
                break;
            case "No Limit" : Logger.logComment(String.format("Selecting option %s", LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion5Option2));
                clickElementBy(step1MonthlyAmtOptionNoLimit, AutomationData.WAIT_TIME_5S);
                break;
            case "Restrict" : Logger.logComment(String.format("Selecting option %s", LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion5Option3));
                clickElementBy(step1MonthlyAmtOptionRestrict, AutomationData.WAIT_TIME_5S);
                break;
            default: Assert.fail(String.format("Selection made '%s' - Would you like to limit the total dollar amount for cash advances over a statement period for the chosen card? - is NOT a supported option", optionDollarAmt));
        }
        switch (optionNoOfCashAdv){
            case "No Change" : Logger.logComment(String.format("Selecting option %s", LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion6Option1));
                clickElementBy(step1MonthlyNumberOptionNoChange, AutomationData.WAIT_TIME_5S);
                break;
            case "No Limit" : Logger.logComment(String.format("Selecting option %s", LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion6Option2));
                clickElementBy(step1MonthlyNumberOptionNoLimit, AutomationData.WAIT_TIME_5S);
                break;
            case "Restrict" : Logger.logComment(String.format("Selecting option %s", LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion6Option3));
                clickElementBy(step1MonthlyNumberOptionRestrict, AutomationData.WAIT_TIME_5S);
                break;
            default: Assert.fail(String.format("Selection made '%s' - Would you like to limit the number of cash advances per statement period? - is NOT a supported option", optionNoOfCashAdv));
        }
    }

    /**
     * Enter amount in Daily limits section.
     * @param amount
     * @throws Exception
     */
    @Override
    public void enterAmountInDailyLimits(String amount) throws Exception {
        Logger.logAction("Entering amount in Amount field of Daily Limits sections");
        if(isElementExistsOnScreenBy(step1DailyAmtOptionAmountInput)) {
            clearAndSendKeysToTextBox(step1DailyAmtOptionAmountInput, amount, 20, true);
            dailyDollarAmt=amount;
        }
        else {
            Assert.fail(String.format("Amount input field under Daily limits not displayed to enter %s",amount));
        }
    }

    /**
     * Enter Number of Cash advances in Daily limits section.
     * @param number
     * @throws Exception
     */
    @Override
    public void enterNumOfCashAdvanceInDailyLimits(String number) throws Exception {
        Logger.logAction("Entering number of cash advances in Number of cash advances field of Daily Limits sections");
        if(isElementExistsOnScreenBy(step1DailyNumberOptionNoOfCashAdvInput)) {
            clearAndSendKeysToTextBox(step1DailyNumberOptionNoOfCashAdvInput, number, 3, true);
            dailyNoOfCasAdv=number;
        }
        else {
            Assert.fail(String.format("Number of cash advances input field under Daily limits not displayed to enter %s",number));
        }
    }

    /**
     * Enter amount in Monthly statement period limits section.
     * @param amount
     * @throws Exception
     */
    @Override
    public void enterAmountInMonthlyStatementLimits(String amount) throws Exception {
        Logger.logAction("Entering amount in Amount field of Monthly Statement Period Limits sections");
        if(isElementExistsOnScreenBy(step1MonthlyAmtOptionAmountInput)) {
            clearAndSendKeysToTextBox(step1MonthlyAmtOptionAmountInput, amount, 20, true);
            monthlyDollarAmt=amount;
        }
        else {
            Assert.fail(String.format("Amount input field under Monthly Statements period limits not displayed to enter %s",amount));
        }
    }

    /**
     * Enter Number of Cash Advances in Monthly statement period limits section.
     * @param number
     * @throws Exception
     */
    @Override
    public void enterNumOfCashAdvanceInMonthlyStatementLimits(String number) throws Exception {
        Logger.logAction("Entering number of cash advances in Number of cash advances field of Monthly Statement Period Limits sections");
        if(isElementExistsOnScreenBy(step1MonthlyNumberOptionNoOfCashAdvInput)) {
            clearAndSendKeysToTextBox(step1MonthlyNumberOptionNoOfCashAdvInput, number, 3, true);
            monthlyNoOfCashAdv=number;
        }
        else {
            Assert.fail(String.format("Number of cash advances input field under Monthly Statements period limits not displayed to enter %s",number));
        }
    }

    /**
     * Verify Content on Step 2 for the selected request type in Step 1.
     * @param requestType
     * @throws Exception
     */
    @Override
    public void verifyStep2ManageCashAdvance(String requestType) throws Exception {
        Logger.logAction("Verifying the content on Manage Cash Advance Preferences Step 2");
        common.verifyTextByLocatorAndExpectedText(step2PageHeader, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvStep2Header);
        common.verifyTextByLocatorAndExpectedText(step2Stepper, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvStep2Stepper);
        common.verifyTextByLocatorAndExpectedText(step2StepperDetails, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvStep2StepperDetails);
        common.verifyTextByLocatorAndExpectedText(step2BodyTxt, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvStep2Body);
        common.verifyTextByLocatorAndExpectedText(step2MastercardLabel, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvMCSubHeader);
        common.verifyTextByLocatorAndExpectedText(step2MastercardValue, cardNumber);
        common.verifyTextByLocatorAndExpectedText(step2RequestTypeLabel, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestionRequestTypeLabel);
        switch (requestType){
            case "Allow All:": common.verifyTextByLocatorAndExpectedText(step2RequestTypeValue, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvRequestTypeLabelOption1);
                break;
            case "Restrict All":common.verifyTextByLocatorAndExpectedText(step2RequestTypeValue, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvRequestTypeLabelOption2);
                break;
            case "Specific Restrictions":
                common.verifyTextByLocatorAndExpectedText(step2RequestTypeValue,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvRequestTypeLabelOption3);
                break;
            default: Assert.fail(String.format("Selected option '%s' on Step 1 is not displayed on Step 2",requestType));
        }
        common.verifyTextByLocatorAndExpectedText(step2EmployeeNameLabel, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvEmployeeNameLabel);
        common.verifyTextByLocatorAndExpectedText(step2EmployeeNameValue, cardholderName);
    }

    /**
     * Verify the Daily Limits section on Step 2 based on the input on Step 1
     * @param dollarAmtOption
     * @param noOfCashAdvOption
     * @throws Exception
     */
    @Override
    public void verifyDailyLimitsOnStep2(String dollarAmtOption, String noOfCashAdvOption) throws Exception {
        common.verifyTextByLocatorAndExpectedText(step2DailyLimitsHeader, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvDailyLimitSubHeader);
        common.verifyTextByLocatorAndExpectedText(step2DailyDollarAmtLabel, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvTotalDollarAmtLabel);
        common.verifyTextByLocatorAndExpectedText(step2DailyCashAdvLabel, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvTotalNumOfCashAdvLabel);
        switch (dollarAmtOption){
            case "No Change" : common.verifyTextByLocatorAndExpectedText(step2DailyDollarAmtValue, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvDailyTotalAmtNoChange);
                break;
            case "No Limit" : common.verifyTextByLocatorAndExpectedText(step2DailyDollarAmtValue, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvDailyTotalAmtNoLimit);
                break;
            case "Restrict" :
                dailyDollarAmt = formatDollarValue(Double.parseDouble(dailyDollarAmt)) + LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvDailyTotalAmtSpecificLimit;
                common.verifyTextByLocatorAndExpectedText(step2DailyDollarAmtValue, dailyDollarAmt);
                break;
            default: Assert.fail(String.format("Selected option '%s' on Step 1 is not displayed on Step 2",dollarAmtOption));
        }

        switch (noOfCashAdvOption){
            case "No Change" : common.verifyTextByLocatorAndExpectedText(step2DailyCashAdvValue, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvDailyTotalNumNoChange);
                break;
            case "No Limit" : common.verifyTextByLocatorAndExpectedText(step2DailyCashAdvValue, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvDailyTotalNumNoLimit);
                break;
            case "Restrict" : common.verifyTextByLocatorAndExpectedText(step2DailyCashAdvValue,  dailyNoOfCasAdv + LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvDailyTotalNumSpecificLimit);
                break;
            default: Assert.fail(String.format("Selected option '%s' on Step 1 is not displayed on Step 2",noOfCashAdvOption));
        }
    }

    /**
     * Verify the Monthly statement period limits section on Step 2 based on the input on Step 1
     * @param dollarAmtOption
     * @param noOfCashAdvOption
     * @throws Exception
     */
    @Override
    public void verifyMonthlyLimitsOnStep2(String dollarAmtOption, String noOfCashAdvOption) throws Exception {
        common.verifyTextByLocatorAndExpectedText(step2MonthlyLimitsHeader, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvMonthlyStmtSubHeader);
        common.verifyTextByLocatorAndExpectedText(step2MonthlyDollarAmtLabel, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvTotalDollarAmtLabel);
        common.verifyTextByLocatorAndExpectedText(step2MonthlyCashAdvLabel, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvTotalNumOfCashAdvLabel);
        switch (dollarAmtOption){
            case "No Change" : common.verifyTextByLocatorAndExpectedText(step2MonthlyDollarAmtValue, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvStmtTotalAmtNoChange);
                break;
            case "No Limit" : common.verifyTextByLocatorAndExpectedText(step2MonthlyDollarAmtValue, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvStmtTotalAmtNoLimit);
                break;
            case "Restrict" :
                monthlyDollarAmt = formatDollarValue(Double.parseDouble(monthlyDollarAmt))+LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvStmtTotalAmtSpecificLimit;
                common.verifyTextByLocatorAndExpectedText(step2MonthlyDollarAmtValue, monthlyDollarAmt);
                break;
            default: Assert.fail(String.format("Selected option '%s' on Step 1 is not displayed on Step 2",dollarAmtOption));
        }

        switch (noOfCashAdvOption){
            case "No Change" : common.verifyTextByLocatorAndExpectedText(step2MonthlyCashAdvValue, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvStmtTotalNumNoChange);
                break;
            case "No Limit" : common.verifyTextByLocatorAndExpectedText(step2MonthlyCashAdvValue, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvStmtTotalNumNoLimit);
                break;
            case "Restrict" :
                monthlyNoOfCashAdv = monthlyNoOfCashAdv +LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvStmtTotalNumSpecificLimit;
               common.verifyTextByLocatorAndExpectedText(step2MonthlyCashAdvValue, monthlyNoOfCashAdv);
                break;
            default: Assert.fail(String.format("Selected option '%s' on Step 1 is not displayed on Step 2",noOfCashAdvOption));
        }
    }

    /**
     * User clicks Primary button on Manage Cash Advance Step X
     * @param currentStep
     * @throws Exception
     */
    @Override
    public void clickPrimaryButtonOnStepXOfManageCashAdv(int currentStep) throws Exception{
        Logger.logAction(String.format("Clicking on Primary button on Step - %s of Manage Cash Advance",currentStep));
        waitForAnElementPresenceToBeLocatedBy(primaryButtonBys.get(currentStep), AutomationData.WAIT_TIME_30S);
        takeovers.get(currentStep).clickOnPrimaryButton(primaryButtonBys.get(currentStep));
    }

    /**
     * User clicks Edit button on Manage Cash Advance Step 2
     * @throws Exception
     */
    @Override
    public void clickEditBtnOnStep2ManageCashAdvancePref() throws Exception{
        Logger.logAction("Clicking on Edit button on Step - 2 of Manage Cash Advance");
        clickElementBy(step2EditBtn, AutomationData.WAIT_TIME_5S);
    }

    /**
     * Verify content on Step 3 of Manage Cash Advance Preferences based on Request type
     * @param requestType
     * @throws Exception
     */
    @Override
    public void verifyManageCashAdvanceStep3(String requestType) throws Exception {
        Logger.logAction("Verifying components and content on Manage Cash Advance Preferences Step 3");
        common.verifyTextByLocatorAndExpectedText(step3Stepper, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvStep3Stepper);
        common.verifyTextByLocatorAndExpectedText(step3StepperDetails, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvStep3StepperDetails);
        common.verifyTextByLocatorAndExpectedText(step3PageTitle, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvStep3Header);
        common.verifyTextByLocatorAndExpectedText(step3BodyTxt, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvStep3SuccessMsg);
        common.verifyTextByLocatorAndExpectedText(step3ReferenceNum, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvStep3RefNumLabel);
        String refNum = findElementBy(step3ReferenceNum).getText();
        refNum= refNum.split(":")[1].trim();
        int length = refNum.length();
        Logger.logComment("Reference number : "+refNum);
        Assert.assertTrue(refNum.matches("[0-9]{"+length+"}"));
        common.verifyTextByLocatorAndExpectedText(step3MastercardLabel, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvMCSubHeader);
        common.verifyTextByLocatorAndExpectedText(step3MastercardValue,cardNumber);
        common.verifyTextByLocatorAndExpectedText(step3RequestTypeLabel, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestionRequestTypeLabel);
        switch (requestType){
            case "Allow All:": common.verifyTextByLocatorAndExpectedText(step3RequestTypeValue, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvRequestTypeLabelOption1);
                break;
            case "Restrict All":common.verifyTextByLocatorAndExpectedText(step3RequestTypeValue, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvRequestTypeLabelOption2);
                break;
            case "Specific Restrictions":
                common.verifyTextByLocatorAndExpectedText(step3RequestTypeValue, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvRequestTypeLabelOption3);
                break;
            default: Assert.fail(String.format("Selected option '%s' on Step 1 is not displayed on Step 3",requestType));
        }
        common.verifyTextByLocatorAndExpectedText(step3EmployeeNameLabel, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvEmployeeNameLabel);
        common.verifyTextByLocatorAndExpectedText(step3EmployeeNameValue, cardholderName);
    }

    /**
     * Verify the Daily limits section on Step 3 based on the input on Step 1
     * @param dollarAmtOption
     * @param noOfCashAdvOption
     * @throws Exception
     */
    @Override
    public void verifyDailyLimitsOnStep3(String dollarAmtOption, String noOfCashAdvOption) throws Exception {
        common.verifyTextByLocatorAndExpectedText(step3DailyLimitsHeader, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvDailyLimitSubHeader);
        common.verifyTextByLocatorAndExpectedText(step3DailyDollarAmtLabel, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvTotalDollarAmtLabel);
        common.verifyTextByLocatorAndExpectedText(step3DailyCashAdvLabel, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvTotalNumOfCashAdvLabel);
        switch (dollarAmtOption){
            case "No Change" : common.verifyTextByLocatorAndExpectedText(step3DailyDollarAmtValue, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvDailyTotalAmtNoChange);
                break;
            case "No Limit" : common.verifyTextByLocatorAndExpectedText(step3DailyDollarAmtValue, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvDailyTotalAmtNoLimit);
                break;
            case "Restrict" :
                common.verifyTextByLocatorAndExpectedText(step3DailyDollarAmtValue, dailyDollarAmt);
                break;
            default: Assert.fail(String.format("Selected option '%s' on Step 1 is not displayed on Step 3",dollarAmtOption));
        }

        switch (noOfCashAdvOption){
            case "No Change" : common.verifyTextByLocatorAndExpectedText(step3DailyCashAdvValue, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvDailyTotalNumNoChange);
                break;
            case "No Limit" : common.verifyTextByLocatorAndExpectedText(step3DailyCashAdvValue, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvDailyTotalNumNoLimit);
                break;
            case "Restrict" :
                common.verifyTextByLocatorAndExpectedText(step3DailyCashAdvValue,dailyNoOfCasAdv + LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvDailyTotalNumSpecificLimit);
                break;
            default: Assert.fail(String.format("Selected option '%s' on Step 1 is not displayed on Step 3",noOfCashAdvOption));
        }
    }

    /**
     * Verify the Monthly statement period limits section on Step 3 based on the input on Step 1
     * @param dollarAmtOption
     * @param noOfCashAdvOption
     * @throws Exception
     */
    @Override
    public void verifyMonthlyLimitsOnStep3(String dollarAmtOption, String noOfCashAdvOption) throws Exception {
        common.verifyTextByLocatorAndExpectedText(step3MonthlyLimitsHeader, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvMonthlyStmtSubHeader);
        common.verifyTextByLocatorAndExpectedText(step3MonthlyDollarAmtLabel, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvTotalDollarAmtLabel);
        common.verifyTextByLocatorAndExpectedText(step3MonthlyCashAdvLabel, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvTotalNumOfCashAdvLabel);
        switch (dollarAmtOption){
            case "No Change" : common.verifyTextByLocatorAndExpectedText(step3MonthlyDollarAmtValue, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvStmtTotalAmtNoChange);
                break;
            case "No Limit" : common.verifyTextByLocatorAndExpectedText(step3MonthlyDollarAmtValue, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvStmtTotalAmtNoLimit);
                break;
            case "Restrict" :
                common.verifyTextByLocatorAndExpectedText(step3MonthlyDollarAmtValue,monthlyDollarAmt);
                break;
            default: Assert.fail(String.format("Selected option '%s' on Step 1 is not displayed on Step 3",dollarAmtOption));
        }

        switch (noOfCashAdvOption){
            case "No Change" : common.verifyTextByLocatorAndExpectedText(step3MonthlyCashAdvValue, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvStmtTotalNumNoChange);
                break;
            case "No Limit" : common.verifyTextByLocatorAndExpectedText(step3MonthlyCashAdvValue, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvStmtTotalNumNoLimit);
                break;
            case "Restrict" :
                common.verifyTextByLocatorAndExpectedText(step3MonthlyCashAdvValue,monthlyNoOfCashAdv + LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvStmtTotalAmtSpecificLimit);
                break;
            default: Assert.fail(String.format("Selected option '%s' on Step 1 is not displayed on Step 3",noOfCashAdvOption));
        }
    }

    /**
     * Format the value based on language and required format.
     * @param value
     * @return
     * @throws Exception
     */
    public String formatDollarValue(double value) throws Exception {
        String formattedString;
        DecimalFormat df;
        // Formatting the "value" based on language
        // Examples of format to be displayed in English is $5,000.00 and in French it is 5 000,00 $
        if(LocaleWeb.isFrench()) {
            DecimalFormatSymbols dfs = DecimalFormatSymbols.getInstance(Locale.FRENCH);
            df = new DecimalFormat("# ##0.00#",dfs);
            formattedString = df.format(value)+" $";
        } else {
            df = new DecimalFormat("###,##0.00#");
            formattedString = "$"+ df.format(value);
        }
        return formattedString;
    }

    /**
     * Verifying all the errors on Manage Cash Advance Preferences
     * @throws Exception
     */
    @Override
    public void verifyManageCashAdvPrefErrors() throws Exception {
        Logger.logAction("Verifying all the possible inline and top notifcation errors on Manage Cash Advance Step 1");
        Logger.logComment("Verifying inline error when no value is selected from Mastercard dropdown");
        common.verifyTextByLocatorAndExpectedText(step1MastercardInlineErr, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvAccountNotSelectedErrMsg);
        selectCreditcardInManageCashAdvanceForm();
        Logger.logComment(String.format("Verifying inline error when no radiobutton is selected for - '%s'", LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion1));
        clickPrimaryButtonOnStepXOfManageCashAdv(1);
        common.verifyTextByLocatorAndExpectedText(step1CashAdvanceOptionNotSelectedErr, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestionUnansweredErr);
        selectRestrictCashAdvanceQuestion("Specific");
        Logger.logComment(String.format("Verifying inline error when no radiobutton is selected for - '%s'", LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestion2));
        clickPrimaryButtonOnStepXOfManageCashAdv(1);
        common.verifyTextByLocatorAndExpectedText(step1ChooseCashAdvanceChkbxNotSelectedErr, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestionUnansweredErr);
        selectCashAdvancePreferenceQuestion("Both");
        clickPrimaryButtonOnStepXOfManageCashAdv(1);

        Logger.logComment("Verifying top notification and iniline errors when Daily Limits & Monthly limits radio button is not selected");
        scrollToElement(step1TopNotificationBanner);
        common.verifyTextByLocatorAndExpectedText(step1TopNotificationHeader, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvTopNotificationHeaderMsg);
        common.verifyTextByLocatorAndExpectedText(step1TopNotificationBodyTxt, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvTopNotificationSubHeaderMsg);
        List<WebElement> topNotificationErrs;
        topNotificationErrs = findElementsBy(step1TopNotificationErrs);
        for(WebElement errors : topNotificationErrs){
            verifyElementText(errors, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestionUnansweredErr,true,true);
        }
        scrollToElement(step1DailyLimitsAmountRadioBtnsNotSelectedErr);
        common.verifyTextByLocatorAndExpectedText(step1DailyLimitsAmountRadioBtnsNotSelectedErr, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestionUnansweredErr);
        common.verifyTextByLocatorAndExpectedText(step1DailyLimitsNoOfCashAdvRadioBtnsNotSelectedErr,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestionUnansweredErr);
        common.verifyTextByLocatorAndExpectedText(step1MonthlyLimitsAmountRadioBtnsNotSelectedErr, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestionUnansweredErr);
        common.verifyTextByLocatorAndExpectedText(step1MonthlyLimitsNoOfCashAdvRadioBtnsNotSelectedErr,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvQuestionUnansweredErr );
        scrollToElement(step1TopNotificationBanner);
        topNotificationErrs.get(0).click();
        Logger.logComment("Verifying top notification and inline errors when Amount field under Daily Limits is missing");
        selectDailyLimitsCashAdvance("Restrict","Restrict");
        clickPrimaryButtonOnStepXOfManageCashAdv(1);
        common.verifyTextByLocatorAndExpectedText(step1TopNotificationAmountInputMissingErr, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvMissingAmountErr);
        clickElement(step1TopNotificationAmountInputMissingErr);
        common.verifyElementFocused(step1DailyAmtOptionAmountInput);
        common.verifyTextByLocatorAndExpectedText(step1DailyLimitsAmountInputErr, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvMissingAmountErr);
        Logger.logComment("Verifying top notification and inline errors when wrong format is entered in Amount field under Daily Limits");
        enterAmountInDailyLimits("@#!@#!@#");
        clickPrimaryButtonOnStepXOfManageCashAdv(1);
        waitForAnElementPresenceToBeLocatedBy(step1TopNotificationAmtFormatErr, AutomationData.WAIT_TIME_10S);
        common.verifyTextByLocatorAndExpectedText(step1TopNotificationAmtFormatErr, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvAmountFormatErr);
        clickElement(step1TopNotificationAmtFormatErr);
        common.verifyElementFocused(step1DailyAmtOptionAmountInput);
        common.verifyTextByLocatorAndExpectedText(step1DailyLimitsAmountInputErr, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvAmountFormatErr);
        //TODO : Need to uncomment when the bug BDBN-16363(https://bmo.atlassian.net/browse/BDBN-16363)  is fixed.
//        Logger.logComment("Verifying top notification and inline errors when out of range value is entered in Amount field under Daily Limits");
//        enterAmountInDailyLimits("8781231321321321321");
//        clickPrimaryButtonOnStepXOfManageCashAdv(1);
//        waitForAnElementPresenceToBeLocatedBy(step1TopNotificationAmtRangeErr,AutomationData.WAIT_TIME_10S);
//        common.verifyTextByLocatorAndExpectedText(step1TopNotificationAmtRangeErr,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvAmountRangeErr);
//        clickElement(step1TopNotificationAmtRangeErr);
//        common.verifyElementFocused(step1DailyAmtOptionAmountInput);
//        common.verifyTextByLocatorAndExpectedText(step1DailyLimitsAmountInputErr,LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvAmountRangeErr);
        enterAmountInDailyLimits("2560");
        clickPrimaryButtonOnStepXOfManageCashAdv(1);
        Logger.logComment("Verifying top notification and inline errors when Number of Cash Advances field under Daily Limits is missing");
        waitForAnElementPresenceToBeLocatedBy(step1TopNotificationNoOfCashAdvMissingErr, AutomationData.WAIT_TIME_10S);
        common.verifyTextByLocatorAndExpectedText(step1TopNotificationNoOfCashAdvMissingErr, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvMissingNoOfCashAdvErr);
        clickElement(step1TopNotificationNoOfCashAdvMissingErr);
        common.verifyElementFocused(step1DailyNumberOptionNoOfCashAdvInput);
        common.verifyTextByLocatorAndExpectedText(step1DailyLimitsNumOfCashAdvInputErr, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvMissingNoOfCashAdvErr);
        enterNumOfCashAdvanceInDailyLimits("250");

        Logger.logComment("Verifying top notification and inline errors when Amount field under Monthly Limits is missing");
        selectMonthlyStatementPeriodLimits("Restrict","Restrict");
        clickPrimaryButtonOnStepXOfManageCashAdv(1);
        common.verifyTextByLocatorAndExpectedText(step1TopNotificationAmountInputMissingErr, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvMissingAmountErr);
        clickElement(step1TopNotificationAmountInputMissingErr);
        common.verifyElementFocused(step1MonthlyAmtOptionAmountInput);
        common.verifyTextByLocatorAndExpectedText(step1MonthlyLimitsAmountInputErr, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvMissingAmountErr);
        Logger.logComment("Verifying top notification and inline errors when wrong format is entered in Amount field under Monthly Limits");
        enterAmountInMonthlyStatementLimits("$^$%^$%^");
        clickPrimaryButtonOnStepXOfManageCashAdv(1);
        waitForAnElementPresenceToBeLocatedBy(step1TopNotificationAmtFormatErr,AutomationData.WAIT_TIME_10S);
        common.verifyTextByLocatorAndExpectedText(step1TopNotificationAmtFormatErr, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvAmountFormatErr);
        clickElement(step1TopNotificationAmtFormatErr);
        common.verifyElementFocused(step1MonthlyAmtOptionAmountInput);
        common.verifyTextByLocatorAndExpectedText(step1MonthlyLimitsAmountInputErr, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvAmountFormatErr);
        //TODO : Need to uncomment when the bug BDBN-16363 is fixed.
//        enterAmountInDailyLimits("85456999999232");
//        clickPrimaryButtonOnStepXOfManageCashAdv(1);
//        waitForAnElementPresenceToBeLocatedBy(step1TopNotificationAmtRangeErr, AutomationData.WAIT_TIME_10S);
//        common.verifyTextByLocatorAndExpectedText(step1TopNotificationAmtRangeErr, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvAmountRangeErr);
//        clickElement(step1TopNotificationAmtRangeErr);
//        common.verifyElementFocused(step1MonthlyAmtOptionAmountInput);
//        common.verifyTextByLocatorAndExpectedText(step1MonthlyLimitsAmountInputErr, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvAmountRangeErr);
        enterAmountInMonthlyStatementLimits("1500");
        clickPrimaryButtonOnStepXOfManageCashAdv(1);
        Logger.logComment("Verifying inline errors when wrong format is entered in Amount field under Monthly Limits");
        common.verifyElementFocused(step1MonthlyNumberOptionNoOfCashAdvInput);
        common.verifyTextByLocatorAndExpectedText(step1MonthlyLimitsNumOfCashAdvInputErr, LocaleWeb.ManageCashAdvancePrefrences.manageCashAdvMissingNoOfCashAdvErr);
        enterNumOfCashAdvanceInDailyLimits("50");
    }
}
package com.quantum.steps.ui.manageProfile.dailyLimits;

import com.quantum.interfaces.DailyLimitsInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.manageProfile.BOS_DailyLimits;
import com.quantum.steps.api.bos.signIn.BOS_Authentication;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.LeftRail;
import io.restassured.response.Response;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.math.BigDecimal;

import static org.testng.Assert.assertNull;

public abstract class DailyLimitsBase extends PageObject_Base implements DailyLimitsInterface {

    // daily limits JSON properties
    private static final String getDebitCardClassLimitsRs = "GetDebitCardClassLimitsRs";
    private static final String bodyRs = "BodyRs";
    private static final String staticDeposit = "staticDeposit";
    private static final String onLinkDeposit = "onLinkDeposit";
    private static final String staticDailyPrivilege = "staticDailyPrivilege";
    private static final String onLinkDailyPrivilege = "onLinkDailyPrivilege";
    private static final String staticWithdrawal = "staticWithdrawal";
    private static final String onLinkWithdrawal = "onLinkWithdrawal";
    private static final String staticReceiving = "staticReceiving";
    private static final String staticPurchase = "staticPurchase";
    private static final String onLinkPurchase = "onLinkPurchase";
    private static final String staticPayBill = "staticPayBill";
    private static final String onLinkPayBill = "onLinkPayBill";
    private static final String staticOnHoldDays = "staticOnHoldDays";
    private static final String balanceFor7Days = "for7Days";
    private static final String balanceFor30Days = "for30Days";
    private static final String balanceFor24Hours = "for24Hours";
    private static final String totalFor7Days = "for7Days";
    private static final String totalFor30Days = "for30Days";
    private static final String totalFor24Hours = "for24Hours";


    private static final By dailyLimitPage = By.xpath("//app-daily-limit//app-centered-layout-container");
    private static final By profilePage = By.xpath("//*[@class='content']");
    private static final By acctServicesPage = By.xpath("//app-bank-account-manage-card");
    private static final By acctOptionsPage = By.id("account-options-tab");
    private static final By dailyLimitsCardProfile = By.xpath(String.format("//*[text()='%s']//ancestor::fdc-card", LocaleWeb.DailyLimits.dailyLimitsHeaderCardTXT));
    private static final By dailyLimitsCard = By.xpath(String.format("//*[text()='%s']//ancestor::button", LocaleWeb.DailyLimits.dailyLimitsHeaderCardTXT));
    private static final By dailyLimitsPageHeader = By.xpath(".//*[contains(@class,'flex jc-between')]/h1");
    private static final By dailyLimitsPrintButton = By.xpath(".//fdc-print-button");
    private static final By dailyLimitsBody = By.xpath(".//*[@class='flex jc-between']/following-sibling::div[contains(@class,'mt')]");
    private static final By navigateBack = By.xpath(".//nav[@aria-label='breadcrumb']//a");

    // Money IN
    private static final By dailyLimitsMoneyIn = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.DailyLimits.moneyIntoYourAccountTXT));
    private static final By dailyLimitsMoneyInMakingDeposits = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.DailyLimits.moneyInMakingDepositsTXT));
    private static final By dailyLimitsMoneyInMakingDepositsDailyLimit = By.xpath(String.format(".//*[contains(text(),'%s')]/parent::div",
            LocaleWeb.DailyLimits.moneyInMakingDepositsTXT));
    private static final By dailyLimitsMoneyInAmountYouCanUse = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.DailyLimits.moneyInAmountYouCanUseTXT));
    private static final By dailyLimitsMoneyInAmountYouCanUseDailyLimit = By.xpath(String.format(".//*[contains(text(),'%s')]/parent::div",
            LocaleWeb.DailyLimits.moneyInAmountYouCanUseTXT));
    private static final By dailyLimitsMoneyInAmountYouCanUseHeadsUp = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.DailyLimits.moneyInAmountYouCanUseHeadsUpTXT));
    private static final By dailyLimitsMoneyInBusiness = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.DailyLimits.moneyInBusinessTXT));
    private static final By dailyLimitsMoneyInBusinessDays = By.xpath(String.format(".//*[contains(text(),'%s')]/parent::div",
            LocaleWeb.DailyLimits.moneyInBusinessTXT));
    private static final By dailyLimitsMoneyInBusinessHeadsUp = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.DailyLimits.moneyInBusinessHeadsUpTXT));

    private static final By dailyLimitsMoneyInInterac = By.xpath(String.format(".//*[contains(.,'%s')]",
            LocaleWeb.DailyLimits.moneyInInteracTXT));
    private static final By dailyLimitsMoneyInInteracNoLimit = By.xpath(String.format(".//*[contains(.,'%s')]/parent::div",
            LocaleWeb.DailyLimits.moneyInInteracTXT));

    // Money OUT
    private static final By moneyOut = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.DailyLimits.moneyOutTXT));
    private static final By moneyOutATM = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.DailyLimits.moneyOutATMTXT));
    private static final By moneyOutATMDailyLimit = By.xpath(String.format(".//*[contains(text(),'%s')]/parent::div",
            LocaleWeb.DailyLimits.moneyOutATMTXT));
    private static final By moneyOutPayingFor = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.DailyLimits.moneyOutPayingForTXT));
    private static final By moneyOutPayingForDailyLimit = By.xpath(String.format(".//*[contains(text(),'%s')]/parent::div",
            LocaleWeb.DailyLimits.moneyOutPayingForTXT, LocaleWeb.DailyLimits.moneyOutPayingForDailyLimitsTXT));
    private static final By moneyOutPayingBills = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.DailyLimits.moneyOutPayingBillsTXT));
    private static final By moneyOutPayingBillsDailyLimit = By.xpath(String.format(".//*[contains(text(),'%s')]/parent::div",
            LocaleWeb.DailyLimits.moneyOutPayingBillsTXT, LocaleWeb.DailyLimits.moneyOutPayingBillsDailyLimitsTXT));
    private static final By moneyOutPayingBillsHeadsUp = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.DailyLimits.moneyOutPayingBillsHeadsUpTXT));
    private static final By moneyOutPayingBillsETransferHeadsUP = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.DailyLimits.moneyOutPayingBillsETransferTXT));
    private static final By moneyOutPayingETransfer = By.xpath(String.format(".//*[contains(.,'%s')]",
            LocaleWeb.DailyLimits.moneyOutPayingBillsETransfer));
    private static final By moneyOutPayingBillsETRansferDailyLimit = By.xpath(String.format(".//*[contains(.,'%s')]/parent::div",
            LocaleWeb.DailyLimits.moneyOutPayingBillsTXT));

    public JSONObject bosGetDailyLimits() throws Exception {
        BOS_Authentication.bosVerifyCredentialsAndAuthenticate();
        Response response = BOS_DailyLimits.getDailyLimits(BOS_DailyLimits.getBody(BOS_Base.ResponseType.SUCCESS));
        JSONParser parser = new JSONParser();
        JSONObject jsonResponse = (JSONObject) parser.parse(response.getBody().asString());
        return jsonResponse ;
    }


    @Override
    public void userClickOnDailyLimitsCard() throws Exception {
        WebElement dailyLimitElement = getElementChainedByAndTime(profilePage, dailyLimitsCardProfile, AutomationData.WAIT_TIME_10S);
        verifyInnerText(dailyLimitElement, LocaleWeb.DailyLimits.dailyLimitsHeaderCardTXT);
        verifyInnerText(dailyLimitElement, LocaleWeb.DailyLimits.dailyLimitsBodyCardTXT);
        dailyLimitElement.click();
    }

    @Override
    public void verifyDailyLimitsPage() throws Exception {

        JSONObject limits = (JSONObject) ((JSONObject) BOS_DailyLimits.getDailyLimitsResponse()
                .get(getDebitCardClassLimitsRs))
                .get(bodyRs);
        JSONObject balanceLimit = (JSONObject) limits.get("balanceLimit");
        JSONObject totalLimit = (JSONObject) limits.get("totalLimit");
        // check page header
        WebElement dailyLimitHeaderElement = getElementChainedByAndTime(dailyLimitPage, dailyLimitsPageHeader, AutomationData.WAIT_TIME_3S);
        verifyInnerText(dailyLimitHeaderElement, LocaleWeb.DailyLimits.dailyLimitsHeaderCardTXT);

        //check print Button
        WebElement dailyLimitPrintElement = getElementChainedByAndTime(dailyLimitPage, dailyLimitsPrintButton, AutomationData.WAIT_TIME_3S);
        verifyInnerText(dailyLimitPrintElement, LocaleWeb.DailyLimits.printBtnTXT);

        // check dailyLimits Body
        WebElement dailyLimitBodyElement = getElementChainedByAndTime(dailyLimitPage, dailyLimitsBody, AutomationData.WAIT_TIME_3S);
        verifyInnerText(dailyLimitBodyElement, LocaleWeb.DailyLimits.dailyLimitsBodyLine1TXT);
        verifyInnerText(dailyLimitBodyElement, LocaleWeb.DailyLimits.dailyLimitsBodyLine2TXT);

        // check dailyLimits moneyIn
        WebElement dailyLimitMoneyInElement = getElementChainedByAndTime(dailyLimitPage, dailyLimitsMoneyIn, AutomationData.WAIT_TIME_3S);
        verifyInnerText(dailyLimitMoneyInElement, LocaleWeb.DailyLimits.moneyIntoYourAccountTXT);

        // check dailyLimits moneyInMakingDeposits
        WebElement dailyLimitMoneyInMakingDepositsElement =
                getElementChainedByAndTime(dailyLimitPage, dailyLimitsMoneyInMakingDeposits, AutomationData.WAIT_TIME_3S);
        verifyInnerText(dailyLimitMoneyInMakingDepositsElement, LocaleWeb.DailyLimits.moneyInMakingDepositsTXT);

        // check dailyLimits moneyInMakingDepositsDailyLimit
        WebElement dailyLimitMoneyInMakingDepositsDailyLimitElement =
                getElementChainedByAndTime(dailyLimitPage, dailyLimitsMoneyInMakingDepositsDailyLimit, AutomationData.WAIT_TIME_3S);
        verifyInnerText(dailyLimitMoneyInMakingDepositsDailyLimitElement, LocaleWeb.DailyLimits.moneyInMakingDepositsDailyLimitTXT);
        verifyElementAttributeTextAlphanumeric(dailyLimitMoneyInMakingDepositsDailyLimitElement, "innerText",
                common.currencyFormatter(new BigDecimal(limits.get(staticDeposit).toString())), true);

        // check dailyLimits moneyInMakingDepositsRemainingToday
        WebElement dailyLimitMoneyInMakingDepositsRemainingTodayElement =
                getElementChainedByAndTime(dailyLimitPage, dailyLimitsMoneyInMakingDepositsDailyLimit, AutomationData.WAIT_TIME_3S);
        verifyInnerText(dailyLimitMoneyInMakingDepositsRemainingTodayElement, LocaleWeb.DailyLimits.moneyInMakingDepositsRemainingTodayTXT);
        verifyElementAttributeTextAlphanumeric(dailyLimitMoneyInMakingDepositsRemainingTodayElement, "innerText",
                common.currencyFormatter(new BigDecimal(limits.get(onLinkDeposit).toString())), true);

        // check dailyLimits moneyInAmountYouCanUse
        WebElement dailyLimitMoneyInAmountYouCanUseElement =
                getElementChainedByAndTime(dailyLimitPage, dailyLimitsMoneyInAmountYouCanUse, AutomationData.WAIT_TIME_3S);
        verifyInnerText(dailyLimitMoneyInAmountYouCanUseElement, LocaleWeb.DailyLimits.moneyInAmountYouCanUseTXT);

        // check dailyLimits moneyInMoneyInAmountYouCanUseDailyLimit
        WebElement dailyLimitMoneyInAmountYouCanUseDailyLimitElement =
                getElementChainedByAndTime(dailyLimitPage, dailyLimitsMoneyInAmountYouCanUseDailyLimit, AutomationData.WAIT_TIME_3S);
        verifyInnerText(dailyLimitMoneyInAmountYouCanUseDailyLimitElement, LocaleWeb.DailyLimits.moneyInAmountYouCanUseDailyLimitTXT);
        verifyElementAttributeTextAlphanumeric(dailyLimitMoneyInAmountYouCanUseDailyLimitElement, "innerText",
                common.currencyFormatter(new BigDecimal(limits.get(staticDailyPrivilege).toString())), true);

        // check dailyLimits moneyInMoneyInAmountYouCanUseRemainingToday
        WebElement dailyLimitMoneyInAmountYouCanUseRemainingTodayElement =
                getElementChainedByAndTime(dailyLimitPage, dailyLimitsMoneyInAmountYouCanUseDailyLimit, AutomationData.WAIT_TIME_3S);
        verifyInnerText(dailyLimitMoneyInAmountYouCanUseRemainingTodayElement, LocaleWeb.DailyLimits.moneyInAmountYouCanUseRemainingTodayTXT);
        verifyElementAttributeTextAlphanumeric(dailyLimitMoneyInAmountYouCanUseRemainingTodayElement, "innerText",
                common.currencyFormatter(new BigDecimal(limits.get(onLinkDailyPrivilege).toString())), true);

        // check dailyLimits dailyLimitMoneyInAmountYouCanUseHeadsUpElement
        WebElement dailyLimitMoneyInAmountYouCanUseHeadsUpElement =
                getElementChainedByAndTime(dailyLimitPage, dailyLimitsMoneyInAmountYouCanUseHeadsUp, AutomationData.WAIT_TIME_3S);
        verifyInnerText(dailyLimitMoneyInAmountYouCanUseHeadsUpElement, LocaleWeb.DailyLimits.headsUpTXT + LocaleWeb.DailyLimits.moneyInAmountYouCanUseHeadsUpTXT);

        // check dailyLimits moneyInBusiness
        WebElement dailyLimitMoneyInBusinessElement =
                getElementChainedByAndTime(dailyLimitPage, dailyLimitsMoneyInBusiness, AutomationData.WAIT_TIME_3S);
        verifyInnerText(dailyLimitMoneyInBusinessElement, LocaleWeb.DailyLimits.moneyInBusinessTXT);

        // check dailyLimits moneyInBusinessDays
        WebElement dailyLimitMoneyInBusinessDaysElement =
                getElementChainedByAndTime(dailyLimitPage, dailyLimitsMoneyInBusinessDays, AutomationData.WAIT_TIME_3S);
        verifyInnerText(dailyLimitMoneyInBusinessDaysElement, LocaleWeb.DailyLimits.moneyInBusinessDaysTXT);
        verifyInnerText(dailyLimitMoneyInBusinessDaysElement, limits.get(staticOnHoldDays).toString());

        // check dailyLimits moneyInBusinessHeadsUp
        WebElement dailyLimitMoneyInBusinessHeadsUpElement =
                getElementChainedByAndTime(dailyLimitPage, dailyLimitsMoneyInBusinessHeadsUp, AutomationData.WAIT_TIME_3S);
        verifyInnerText(dailyLimitMoneyInBusinessHeadsUpElement, LocaleWeb.DailyLimits.headsUpTXT + LocaleWeb.DailyLimits.moneyInBusinessHeadsUpTXT);

        // check dailyLimits moneyInInterac
        WebElement dailyLimitMoneyInInteracElement =
                getElementChainedByAndTime(dailyLimitPage, dailyLimitsMoneyInInterac, AutomationData.WAIT_TIME_3S);
        verifyInnerText(dailyLimitMoneyInInteracElement, LocaleWeb.DailyLimits.moneyInInteracTXT);

        // check dailyLimits moneyInBusinessDays
        scrollToElement(dailyLimitMoneyInInteracElement);
        WebElement dailyLimitMoneyInInteracNoLimitsElement =
                getElementChainedByAndTime(dailyLimitPage, dailyLimitsMoneyInInteracNoLimit, AutomationData.WAIT_TIME_3S);
        verifyInnerText(dailyLimitMoneyInInteracNoLimitsElement, LocaleWeb.DailyLimits.moneyInInteracNoLimitTXT);
        // check dailyLimits moneyInInteracEachTransfer
        verifyInnerText(dailyLimitMoneyInInteracNoLimitsElement, LocaleWeb.DailyLimits.moneyInInteracEachTransferTXT);

        // MONEY OUT
        // check moneyOut
        WebElement moneyOutElement = getElementChainedByAndTime(dailyLimitPage, moneyOut, AutomationData.WAIT_TIME_3S);
        verifyInnerText(moneyOutElement, LocaleWeb.DailyLimits.moneyOutTXT);

        // check moneyOutATM
        WebElement moneyOutATMElement =
                getElementChainedByAndTime(dailyLimitPage, moneyOutATM, AutomationData.WAIT_TIME_3S);
        verifyInnerText(moneyOutATMElement, LocaleWeb.DailyLimits.moneyOutATMTXT);

        // check moneyOutATMDailyLimit
        WebElement moneyOutATMDailyLimitElement =
                getElementChainedByAndTime(dailyLimitPage, moneyOutATMDailyLimit, AutomationData.WAIT_TIME_3S);
        verifyInnerText(moneyOutATMDailyLimitElement, LocaleWeb.DailyLimits.moneyOutATMDailyLimitsTXT);
        verifyElementAttributeTextAlphanumeric(moneyOutATMDailyLimitElement, "innerText",
                common.currencyFormatter(new BigDecimal(limits.get(staticWithdrawal).toString())), true);

        // check moneyOutATMRemainingToday
        WebElement moneyOutATMRemainingTodayElement =
                getElementChainedByAndTime(dailyLimitPage, moneyOutATMDailyLimit, AutomationData.WAIT_TIME_3S);
        verifyInnerText(moneyOutATMRemainingTodayElement, LocaleWeb.DailyLimits.moneyOutATMRemainingTodayTXT);
        verifyElementAttributeTextAlphanumeric(moneyOutATMRemainingTodayElement, "innerText",
                common.currencyFormatter(new BigDecimal(limits.get(onLinkWithdrawal).toString())), true);

        // check moneyOutPayingFor
        WebElement moneyOutPayingForElement =
                getElementChainedByAndTime(dailyLimitPage, moneyOutPayingFor, AutomationData.WAIT_TIME_3S);
        verifyInnerText(moneyOutPayingForElement, LocaleWeb.DailyLimits.moneyOutPayingForTXT);

        // check moneyOutPayingForDailyLimit
        WebElement moneyOutPayingForDailyLimitElement =
                getElementChainedByAndTime(dailyLimitPage, moneyOutPayingForDailyLimit, AutomationData.WAIT_TIME_3S);
        verifyInnerText(moneyOutPayingForDailyLimitElement, LocaleWeb.DailyLimits.moneyOutPayingForDailyLimitsTXT);
        verifyElementAttributeTextAlphanumeric(moneyOutPayingForDailyLimitElement, "innerText",
                common.currencyFormatter(new BigDecimal(limits.get(staticPurchase).toString())), true);

        // check moneyOutPayingForRemainingToday
        WebElement moneyOutPayingForRemainingTodayElement =
                getElementChainedByAndTime(dailyLimitPage, moneyOutPayingForDailyLimit, AutomationData.WAIT_TIME_3S);
        verifyInnerText(moneyOutPayingForRemainingTodayElement, LocaleWeb.DailyLimits.moneyOutPayingForRemainingTodayTXT);
        verifyElementAttributeTextAlphanumeric(moneyOutPayingForRemainingTodayElement, "innerText",
                common.currencyFormatter(new BigDecimal(limits.get(onLinkPurchase).toString())), true);

        // check moneyOutPayingBills
        WebElement moneyOutPayingBillsElement =
                getElementChainedByAndTime(dailyLimitPage, moneyOutPayingBills, AutomationData.WAIT_TIME_3S);
        verifyInnerText(moneyOutPayingBillsElement, LocaleWeb.DailyLimits.moneyOutPayingBillsTXT);

        // check moneyOutPayingBillsDailyLimit
        WebElement moneyOutPayingBillsDailyLimitElement =
                getElementChainedByAndTime(dailyLimitPage, moneyOutPayingBillsDailyLimit, AutomationData.WAIT_TIME_3S);
        verifyInnerText(moneyOutPayingBillsDailyLimitElement, LocaleWeb.DailyLimits.moneyOutPayingBillsDailyLimitsTXT);
        verifyElementAttributeTextAlphanumeric(moneyOutPayingBillsDailyLimitElement, "innerText",
                common.currencyFormatter(new BigDecimal(limits.get(staticPayBill).toString())), true);

        // check moneyOutPayingBillsRemainingToday
        WebElement moneyOutPayingBillsRemainingTodayElement =
                getElementChainedByAndTime(dailyLimitPage, moneyOutPayingBillsDailyLimit, AutomationData.WAIT_TIME_3S);
        verifyInnerText(moneyOutPayingBillsRemainingTodayElement, LocaleWeb.DailyLimits.moneyOutPayingBillsRemainingTodayTXT);
        verifyElementAttributeTextAlphanumeric(moneyOutPayingBillsRemainingTodayElement, "innerText",
                common.currencyFormatter(new BigDecimal(limits.get(onLinkPayBill).toString())), true);

        // check moneyOutPayingETransfer
        WebElement moneyOutPayingBillsETransferElement =
                getElementChainedByAndTime(dailyLimitPage, moneyOutPayingETransfer, AutomationData.WAIT_TIME_3S);
        verifyInnerText(moneyOutPayingBillsETransferElement, LocaleWeb.DailyLimits.moneyOutPayingBillsETransfer);

        // check moneyOutPayingETransfer24Hours
        WebElement moneyOutPayingBills24HoursElement =
                getElementChainedByAndTime(dailyLimitPage, moneyOutPayingBillsETRansferDailyLimit, AutomationData.WAIT_TIME_3S);
        verifyInnerText(moneyOutPayingBills24HoursElement, LocaleWeb.DailyLimits.moneyOutPayingBillsMoney1TXT);
        verifyElementAttributeTextAlphanumeric(moneyOutPayingBills24HoursElement, "innerText",
                common.currencyFormatter(new BigDecimal(totalLimit.get(totalFor24Hours).toString())), true);
        verifyInnerText(moneyOutPayingBills24HoursElement, LocaleWeb.DailyLimits.yourReamaindDailyAmount);
        verifyElementAttributeTextAlphanumeric(moneyOutPayingBills24HoursElement, "innerText",
                common.currencyFormatter(new BigDecimal(balanceLimit.get(balanceFor24Hours).toString())), true);

        // check moneyOutPayingETransfer7Days
        WebElement moneyOutPayingBills7DaysElement =
                getElementChainedByAndTime(dailyLimitPage, moneyOutPayingBillsETRansferDailyLimit, AutomationData.WAIT_TIME_3S);
        verifyInnerText(moneyOutPayingBills7DaysElement, LocaleWeb.DailyLimits.moneyOutPayingBillsMoney2TXT);
        verifyElementAttributeTextAlphanumeric(moneyOutPayingBills7DaysElement, "innerText",
                common.currencyFormatter(new BigDecimal(totalLimit.get(totalFor7Days).toString())), true);
        verifyInnerText(moneyOutPayingBills7DaysElement, LocaleWeb.DailyLimits.yourRemaingAmount);
        verifyElementAttributeTextAlphanumeric(moneyOutPayingBills7DaysElement, "innerText",
                common.currencyFormatter(new BigDecimal(balanceLimit.get(balanceFor7Days).toString())), true);

        // check moneyOutPayingETransfer30Days
        WebElement moneyOutPayingBills30DaysElement =
                getElementChainedByAndTime(dailyLimitPage, moneyOutPayingBillsETRansferDailyLimit, AutomationData.WAIT_TIME_3S);
        verifyInnerText(moneyOutPayingBills30DaysElement, LocaleWeb.DailyLimits.moneyOutPayingBillsMoney3TXT);
        verifyElementAttributeTextAlphanumeric(moneyOutPayingBills30DaysElement, "innerText",
                common.currencyFormatter(new BigDecimal(totalLimit.get(totalFor30Days).toString())), true);
        verifyInnerText(moneyOutPayingBills30DaysElement, LocaleWeb.DailyLimits.yourRemaingAmount);
        verifyElementAttributeTextAlphanumeric(moneyOutPayingBills30DaysElement, "innerText",
                common.currencyFormatter(new BigDecimal(balanceLimit.get(balanceFor30Days).toString())), true);

        // check moneyOutPayingBillsHeadsUp
        WebElement moneyOutPayingBillsHeadsUpElement =
                getElementChainedByAndTime(dailyLimitPage, moneyOutPayingBillsHeadsUp, AutomationData.WAIT_TIME_3S);
        verifyInnerText(moneyOutPayingBillsHeadsUpElement, LocaleWeb.DailyLimits.headsUpTXT + LocaleWeb.DailyLimits.moneyOutPayingBillsHeadsUpTXT);

        // check moneyOutPayingInteracHeadsUpElement
        WebElement moneyOutPayingInteracHeadsUpElement =
                getElementChainedByAndTime(dailyLimitPage, moneyOutPayingBillsETransferHeadsUP, AutomationData.WAIT_TIME_3S);
        verifyInnerText(moneyOutPayingInteracHeadsUpElement, LocaleWeb.DailyLimits.headsUpTXT + LocaleWeb.DailyLimits.moneyOutPayingBillsHeadsUpTXT);
    }

    @Override
    public void userClickOnBankAccountWithDailyLimits() throws Exception {
        String cardPartialTxt = getLast4Characters(AutomationData.getChequingAccount());
        WebElement chequingAccount = findElementBy(By.xpath(String.format("//*[@id='accounts-container-BANK_ACCOUNTS']//*[contains(text(),'%s')]", cardPartialTxt)));
        chequingAccount.click();
    }

    @Override
    public void userClickOnDailyLimitsCardUnderAccountServices() throws Exception {
        WebElement dailyLimitElement = getElementChainedByAndTime(acctServicesPage, dailyLimitsCard, AutomationData.WAIT_TIME_5S);
        verifyInnerText(dailyLimitElement, LocaleWeb.DailyLimits.dailyLimitsHeaderCardTXT);
        verifyInnerText(dailyLimitElement, LocaleWeb.DailyLimits.dailyLimitsBodyCardTXT);
        dailyLimitElement.click();
    }

    @Override
    public void navigateBackFromDailyLimitsToPreviousPage() throws Exception {
        WebElement dailyLimitElement = getElementChainedByAndTime(dailyLimitPage, navigateBack, AutomationData.WAIT_TIME_5S);
        dailyLimitElement.click();
    }

    @Override
    public void userSelectCreditCardAccountForDailyLimits() throws Exception {
        LeftRail lr = new LeftRail(GlobalsWeb.leftRail, GlobalsWeb.leftRailGroup, GlobalsWeb.leftRailItems,
                GlobalsWeb.showLessDropDown, GlobalsWeb.showMoreDropDown);
        String creditCardDailyLimits = AutomationData.getFirstMasterCard();
        lr.clickLeftItemByText(AutomationData.WAIT_TIME_20S, getLast4Characters(creditCardDailyLimits));
    }

    @Override
    public void verifyDailyLimitsCardIsNotPresent() throws Exception {
        WebElement dailyLimitElement = null;
        try {
            dailyLimitElement = getElementChainedByAndTime(profilePage, dailyLimitsCardProfile, AutomationData.WAIT_TIME_5S);
        } catch (Exception e) {
            assertNull(dailyLimitElement, "Verify Daily Limits card is not present under profile");
        }
    }

    @Override
    public void verifyDailyLimitsCardIsNotPresentInAccountOptions() throws Exception {
        WebElement dailyLimitElement = null;
        try {
            dailyLimitElement = getElementChainedByAndTime(acctOptionsPage,dailyLimitsCard, AutomationData.WAIT_TIME_5S);
        } catch (Exception e) {
            assertNull(dailyLimitElement, "Verify Daily Limits card is not present in account options");
        }
    }

    @Override
    public void userClickOnDailyLimitsCardAccountServices() throws Exception {
        WebElement dailyLimitElement = getElementChainedByAndTime(acctServicesPage, dailyLimitsCard, AutomationData.WAIT_TIME_10S);
        verifyInnerText(dailyLimitElement, LocaleWeb.DailyLimits.dailyLimitsHeaderCardTXT);
        verifyInnerText(dailyLimitElement, LocaleWeb.DailyLimits.dailyLimitsBodyCardTXT);
        dailyLimitElement.click();
    }
}

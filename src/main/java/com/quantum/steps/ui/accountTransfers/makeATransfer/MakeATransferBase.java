package com.quantum.steps.ui.accountTransfers.makeATransfer;

import com.quantum.interfaces.MakeATransfersInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.accountSummary.BOS_GetMyAccountSummary;
import com.quantum.steps.api.bos.accountTransfers.BOS_CancelScheduledTransfer;
import com.quantum.steps.api.bos.accountTransfers.BOS_ExchangeRate;
import com.quantum.steps.api.bos.accountTransfers.BOS_InitTransfer;
import com.quantum.steps.api.bos.creditCardDetailsHistory.BOS_GetCCAccountDetails;
import com.quantum.steps.api.bos.signIn.BOS_Authentication;
import com.quantum.steps.transactions.AccountTransferTransaction;
import com.quantum.steps.ui.globals.freddy.*;
import org.joda.time.DateTimeComparator;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.*;
import java.util.regex.Pattern;

import static com.quantum.steps.AutomationData.*;

public abstract class MakeATransferBase extends PageObject_Base implements MakeATransfersInterface {
    private static final By accountTransferDetailsForm = By.xpath("//*[contains(@class,'transfer-details-form')]");
    private static final By fromAccountSelectXpath = By.xpath(String.format("//label[text()='%s']/ancestor::fdc-dropdown//select", LocaleWeb.AccountTransfers.fromColHdr));
    private static final By toAccountSelectXpath = By.xpath(String.format("//label[text()='%s']/ancestor::fdc-dropdown//select", LocaleWeb.AccountTransfers.toColHdr));

    private static final By toAccountEditXpath = By.xpath(String.format("//*[@id='make-transfer-inline-takeover']//form//div[contains(text(),'%s')]",LocaleWeb.AccountTransfers.toColHdr));
    private static final By fromAccountXpath = By.xpath(String.format("//label[text()='%s']/ancestor::fdc-dropdown", LocaleWeb.AccountTransfers.fromColHdr));
    private static final By toAccountXpath = By.xpath(String.format("//label[text()='%s']/ancestor::fdc-dropdown", LocaleWeb.AccountTransfers.toColHdr));
    private static final By fromAccountLabelXpath = By.xpath(String.format("//fdc-dropdown//label[contains(text(),'%s')]", LocaleWeb.AccountTransfers.fromColHdr));
    private static final By toAccountLabelXpath = By.xpath(String.format("//fdc-dropdown//label[contains(text(),'%s')]", LocaleWeb.AccountTransfers.toColHdr));
    private static final By amountLabelXpath = By.xpath(String.format("//fdc-currency-input//label[contains(text(),'%s')]", LocaleWeb.AccountTransfers.amtColHdr));
    private static final By amountXpath = By.xpath("//app-make-transfer-step1//fdc-currency-input[starts-with(@id,'make-transfer-step-1-amount')]");
    private static final By amountNodeVisibleXpath = By.xpath("//app-make-transfer-step1//fdc-currency-input[starts-with(@id,'make-transfer-step-1-amount')]//div[not(@hidden) and @class='input-container']//input");
    private static final By continueButtonXpath = By.xpath("//fdc-button[starts-with(@id,'make-transfer-step-1-continue-button')]//button[starts-with(@id,'continue-transfer')]");
    private static final By noAccountTransfersContentXpath = By.xpath("//app-transfers-no-accounts/div");


    private static final By accountTransferCCIneligibleErrorPageDescXpath= By.xpath(String.format("//*[contains(text(), '%s')]", LocaleWeb.AccountTransfers.useMakePaymentsForMoveMoney));
    private static final By accountTransferCCIneligibleErrorPageXpath= By.xpath(String.format("//*[contains(@class, 'fdc-heading2') and contains(text(), \"%s\")]", LocaleWeb.AccountTransfers.sorryInEligibleCreditCardError));
    private static final By transferTextXpath = By.xpath("//*[@id=\"mainContent\"]/app-transfers/app-side-nav-layout-container/div/div/div/div/div/fdc-tab-container/div[2]/app-transfers-no-accounts/div/div/div[1]/p");

    private static final By openNewAccountButtonXpath = By.xpath("//fdc-button[starts-with(@id,'bank-account-link-button-style')]//ancestor::button");
    private static final By payInFullButtonXpath = By.xpath(String.format("//div[contains(text(),'%s')]//ancestor::*[starts-with(@class,'payment-option')]//button", LocaleWeb.AccountTransfers.payInFullTxt));
    private static final By payMinimumButtonXpath = By.xpath(String.format("//div[contains(text(),'%s')]//ancestor::*[starts-with(@class,'payment-option')]//button", LocaleWeb.AccountTransfers.payMinimumTxt));
    private static final By payMinimumLabelXpath = By.xpath(String.format("//div[contains(text(),'%s')]", LocaleWeb.AccountTransfers.payMinimumTxt));
    private static final By amountInputXpath = By.xpath(".//input[contains(@id,'currency-input')]");
    private static final By accountTransferFrequencyXpath = By.xpath("//*[starts-with(@name,'frequency')]//select");
    private static final By accountTransferToggleGoToRecurring = By.xpath("//label[starts-with(@for,'Recurring')]");
    private static final By accountTransferToggleGoToOnce = By.xpath("//label[starts-with(@for,'Once')]");


    //CC Fee Card IDs
    private static final By transferDetailsHighlightCardXpath = By.xpath("//*[contains(@class,'transfer-details-form--highlight-card')]");
    private static final String balanceAvailableCardString = "//*[contains(@class,'balance-display')]//ancestor::div[contains(@class,'balance-display')]";
    private static final By availableBalanceInfoXpath = By.xpath(".//fdc-popover//button");
    private static final By availableBalanceInfoTxtXpath = By.xpath("//div[contains(@id,'acc-list-popver-popover-content')]/div");

    private static final By availableBalanceInfoCloseXpath = By.xpath("//*[contains(@class,'popover-icon-container')]//span[contains(@class, 'icon') and contains(@class, 'close')]");
    private static final By transferDatePickerLabelXpath = By.xpath("//*[@id='make-transfer-step-1-datepicker-transfer-date']//*[starts-with(@id,'datepickerLabel')]");
    private static final By transferDatePickerInputXpath = By.xpath("//*[starts-with(@id,'datepickerInput')]");
    //EDIT related Xpath
    private static final By editAccountTransferPageTitleXpath = By.xpath(String.format("//ancestor::app-inline-takeover[contains(@id,'make-transfer-inline-takeover')]//*[contains(text(),'%s')]", LocaleWeb.AccountTransfers.editTransferTitle));
    private static final By takeOverXpath = By.xpath("//app-make-transfer//app-inline-takeover[@id='make-transfer-inline-takeover']");
    private Takeover takeover = new Takeover(takeOverXpath, 3);
    private static final By takeOverTitleXpath = By.xpath("//*[starts-with(@id,'make-transfer-inline-takeover-takeover-title')]");
    private static final By errorTakeOverTitleXpath = By.xpath("//*[@id='takeover-error-takeover-title']");
    private static final By takeOverContentXpath = By.xpath("//*[contains(@class,'takeover-body')]");
    private static final By accountTransferDatePickerButtonXpath = By.xpath("//*[starts-with(@id,'make-transfer-step-1-datepicker-transfer-date')]//button[starts-with(@id,'datepickerCalendarButton')]");
    public static final By makeATransferTabXpath = By.xpath("//app-transfers//fdc-tab-container//*[contains(@id,'-tab-0')]");
    private static final By transferActivityTabXpath = By.xpath("//app-transfers//fdc-tab-container//*[contains(@id,'-tab-1')]");
    protected static final By accountTransferPageTitleXpath = By.xpath(String.format("//h1[contains(text(),'%s')]", LocaleWeb.AccountTransfers.accountTransferTitle));
    private static final By takeOverPrinterIconXpath = By.xpath("//app-make-transfer-step3//*[@icon='printer']");
    private static final By detailsModalXpath = By.xpath("//fdc-modal[@id='transfer-detail-modal']");
    private static final By editTransferLinkXpath = By.xpath("//*[starts-with(@id,'transfer-details-edit-link')]");
    private static final By cancelUpcomingTransferLnkXpath = By.xpath("//*[starts-with(@id,'transfer-details-cancel-link')]");
    private static final By editTransferButtonXpath = By.xpath("//*[starts-with(@id,'transfer-details-edit-link')]//button");
    private static final By cancelUpcomingTransferButtonXpath = By.xpath("//*[starts-with(@id,'transfer-details-cancel-link')]//button");
    private static final By closeDetailsModalXpath = By.xpath("//*[starts-with(@id,'transfer-detail-modal-modal-close-button')]");
    private static final By accountTransferDatePickerXpath = By.xpath("//*[starts-with(@id,'make-transfer-step-1-datepicker-transfer-date')]");
    private static final By accountTransferDatePickerInputXpath = By.xpath("//*[starts-with(@id,'make-transfer-step-1-datepicker-transfer-date')]//input");
    private static final By headsUpTitleXpath = By.xpath(String.format("//fdc-info-bar//*[contains(text(),'%s')]", LocaleWeb.AccountTransfers.headsUpTitle));
    private static final By headsUpTxtXpath = By.xpath(String.format("//fdc-info-bar//*[contains(text(),'%s')]", LocaleWeb.AccountTransfers.transferSentLastDayMonthTxt));
    private static final By accountTransferEndDatePickerXpath = By.xpath("//*[starts-with(@id,'make-transfer-step-1-datepicker-transfer-end-date')]");
    private static final By accountTransferEndDatePickerInputXpath = By.xpath("//*[starts-with(@id,'make-transfer-step-1-datepicker-transfer-end-date')]//input");
    private static final By accountTransferEndDatePickerButtonXpath = By.xpath("//*[starts-with(@id,'make-transfer-step-1-datepicker-transfer-end-date')]//*[starts-with(@id,'datepickerCalendarButton')]");
    private static final By noEndingRadioXpath = By.xpath(String.format("//label[contains(text(),'%s')]", LocaleWeb.AccountTransfers.noEndingLabel));
    private static final By endThisTransferByXpath = By.xpath(String.format("//legend[contains(text(),'%s')]",LocaleWeb.AccountTransfers.endThisTransferByLabel));
    private static final By endDateRadioXpath = By.xpath(String.format("//label[contains(text(),'%s')]", LocaleWeb.AccountTransfers.endDateLabel));
    private static final By numberOfTransferRadioXpath = By.xpath(String.format("//label[contains(text(),'%s')]", LocaleWeb.AccountTransfers.numberTrsfHdr));
    private static final By noEndingRadioInputXpath = By.xpath("//input[@value='ONGOING']");
    private static final By endDateRadioInputXpath = By.xpath("//input[@value='FIXED_END_DATE']");
    private static final By numberOfTransferRadioInputXpath = By.xpath("//input[@value='FIXED_NUMBER']");
    //TODO: Fix the below Xpath once Defect is fixed
    private static final By maxNumberOfTransfersXpath = By.xpath("//*[contains(@id,'no-of-transfers')]");
    private static final By maxNumberOfTransfersInputXpath = By.xpath(".//input");
    private static final By transferSuccessImgXpath = By.xpath("//*[starts-with(@id,'make-transfer-illustration-cheque-image-not-found')]");
    private static final By transferErrorImgXpath = By.xpath("//fdc-in-page-error");
    private static final By referenceNumberXpath = By.xpath("//*[contains(@class,'reference-number')]");
    private static final By seeingBelievingMsgBoxXpath = By.xpath(String.format("//app-make-transfer-step2//fdc-info-bar//*[contains(text(),\"%s\")]//ancestor::fdc-info-bar", LocaleWeb.AccountTransfers.seeingBelievingTitle));
    private static final By transferScheduledBoxXpath = By.xpath(String.format("//app-make-transfer-step3//fdc-info-bar//*[contains(text(),\"%s\")]//ancestor::fdc-info-bar", LocaleWeb.AccountTransfers.transferScheduledTitle));
    private static final By step2ExchangeMsgBoxXpath = By.xpath(String.format("//app-make-transfer-step2//fdc-info-bar//*[contains(text(),\"%s\")]//ancestor::fdc-info-bar", LocaleWeb.AccountTransfers.exchangeMsgTitle));
    private static final By step3ExchangeMsgBoxXpath = By.xpath(String.format("//app-make-transfer-step3//fdc-info-bar//*[contains(text(),\"%s\")]//ancestor::fdc-info-bar", LocaleWeb.AccountTransfers.exchangeMsgTitle));
    private static final By step1ExchangeMsgBoxXpath = By.xpath(String.format("//app-make-transfer-step1//fdc-info-bar//*[contains(text(),\"%s\")]//ancestor::fdc-info-bar", LocaleWeb.AccountTransfers.exchangeMsgTitle));
    private static final By takeOverDismissBannerXpath = By.xpath("//fdc-overlay-banner//div[contains(@class,'overlay-wrapper')]");
    private static final By takeOverBannerHeader = By.xpath(".//h2[@id='overlay-banner-header']");
    //Cross Currency related Xpath
    private static final By currencySelectXpath = By.xpath(String.format("//label[text()='%s']/ancestor::fdc-dropdown//select", LocaleWeb.AccountTransfers.currencyLabel));
    private static final By exchangeRateXpath = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.AccountTransfers.exchangeRateMsg));
    private static final By amountChangeNotificationBanner = By.xpath("//app-make-transfer-step1//fdc-notification-banner//div[contains(@class,'alert-notification alert-warning')]");
    private static final By employeeRateNotificationBanner = By.xpath(String.format("//app-make-transfer-step1//fdc-info-bar//*[contains(text(),'%s')]",LocaleWeb.AccountTransfers.employeeRateHdr));
    private static final By employeeRateNotificationBannerTxt = By.xpath(String.format("//app-make-transfer-step1//fdc-info-bar//*[contains(text(),'%s')]",LocaleWeb.AccountTransfers.employeeRateMsg));
    private static final By step2TransferBackMsgBoxXpath = By.xpath(String.format("//app-make-transfer-step2//fdc-info-bar//*[contains(text(),\"%s\")]//ancestor::fdc-info-bar", LocaleWeb.AccountTransfers.transferBackMsg));
    private static final By step3MoneyReadyToUseMsgBoxXpath = By.xpath(String.format("//fdc-info-bar//*[contains(text(),\"%s\")]//ancestor::fdc-info-bar", LocaleWeb.AccountTransfers.moneyReadyToUseTitle));
    private static final By step2OverLimitMsgBoxXpath = By.xpath(String.format("//app-make-transfer-step2//fdc-info-bar//*[contains(text(),\"%s\")]//ancestor::fdc-info-bar", LocaleWeb.AccountTransfers.overLimitTitle));
    private static final String bankAccountDetailsXpath = "//app-bank-account-overview//*[contains(text(),'%s')]";
    private static final By transferLinkButtonXpath = By.xpath("//fdc-button[@id='make-transfer-inline-takeover-takeover-bottom-link']//button");
    private static final By accountTransferDetailsTitleXpath = By.xpath("//fdc-details-page//h1");
    private static final By accountTransferDetailsPageContentXpath = By.xpath("//fdc-details-page/div");
    private static final By backToTransferActivityLinkXpath = By.xpath("//fdc-breadcrumb//fdc-link[@icon='arrow-left']//a");
    private static final By endDatePickerShortTermXpath = By.xpath("//*[contains(@class, 'calendar-widget-container')]//*[contains(@class, 'bmo-card hover calendar-widget short-term active')]");
    private static final By transferDatePickerShortTermXpath = By.xpath("//*[contains(@class, 'bmo-card hover calendar-widget short-term active')]");
    private static final By step1ErrorBannerXpath = By.xpath("//fdc-notification-banner[starts-with(@id,'make-transfer-step-1')]/div");
    private static final By helperTextXpath = By.xpath(".//*[contains(@class,'input-helper')]");

    private static final By takeOverExitButtonXpath = By.xpath("//*[contains(@id,'takeover-takeover-bottom-link')]//button");
    private static final By takeOverPrimaryButtonXpath = By.xpath("//*[contains(@id,'takeover-takeover-primary-button')]//button");
    private static final By takeOverEditButtonXpath = By.xpath("//*[contains(@id,'takeover-secondary-button')]//button");

    public static By takeoverConfirmCancellationLeaveButtonBy = By.xpath("//*[@id='overlay-banner-primary-button']//button");
    public static By takeoverConfirmCancellationStayButtonBy = By.xpath("//*[@id='overlay-banner-secondary-button']//button");
    public static By backToAccountTransfersLinkXpath = By.xpath(String.format("//*[@id='take-over-in-page-error-link']//*[contains(text(),'%s')]//ancestor::a",LocaleWeb.AccountTransfers.backToAccountTransferButtonLabel));
    private static By errorBannerXpath = By.xpath("//fdc-notification-banner[@id='make-transfer-error']/div");
    private static By inlineErrorFromActBannerXpath = By.xpath(String.format("//fdc-link/a/span[contains(text(), \"%s\")]",LocaleWeb.AccountTransfers.fromMandatoryDropDownErr));
    private static By inlineErrorInvalidAmtBannerXpath = By.xpath(String.format("//fdc-link/a/span[contains(text(), \"%s\")]",LocaleWeb.AccountTransfers.invalidAmountErr));

    private static By inlineErrortoActBannerXpath= By.xpath(String.format("//fdc-link/a/span[contains(text(), \"%s\")]",LocaleWeb.AccountTransfers.toMandatoryDropDownErr));
    private static By inlineErrorAmtBannerXpath= By.xpath(String.format("//fdc-link/a/span[contains(text(), \"%s\")]",LocaleWeb.AccountTransfers.amountMandatoryError));
    private static By inlineErrorPastDateBannerXpath= By.xpath(String.format("//fdc-link/a/span[contains(text(), \"%s\")]",LocaleWeb.AccountTransfers.transferDateCannotBePastErr));

    public static By inlineErrorBGreaterThan30YearsXpath = By.xpath(String.format("//*[contains(text(),\"%s\")]",LocaleWeb.AccountTransfers.transferDateGreaterThan30YrsErr));

    public static By inlineErrorFirstTransferDateXpath = By.xpath(String.format("//p[contains(text(),\"%s\")]",LocaleWeb.AccountTransfers.firstTransferPastTodayErr));

    private static final By locInterestHighlightXpath = By.xpath(String.format("//*[contains(text(),'%s')]//ancestor::div[contains(@class,'transfer-details-form--highlight-card')]", LocaleWeb.AccountTransfers.interestQuestionTxt));
    //SB Credit Card Login Account Transfers Landing Page Xpath
    private static final By accTrfTitleXpath = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.AccountTransfers.accountTransferTitle));
    private static final By debitSalesHeaderTxt = By.xpath("//app-transfers-no-accounts//div[contains(@class,'fdc-col-8')]//h2");
    private static final By debitSalesBodyTxt = By.xpath("//app-transfers-no-accounts//p");

    /**
     * Via BOS API, Cancel Scheduled Transfers for given frequency
     *
     * @throws Exception
     */
    public void bosCancelActTransferBasedOnFrequency(String freq) throws Exception {
        Logger.logAction("BOS - Cancel Scheduled Transfers for given frequency");
        BOS_InitTransfer.bosInitTransfer();
        BOS_CancelScheduledTransfer.cancelAllDefaultScheduledTransfers(freq);
    }

    /**
     * Via BOS API, Get To and From Account Transfers List
     *
     * @throws Exception
     */
    public void bosGetToFromAccountTransferList() throws Exception {
        Logger.logAction("BOS - Get To and From Account Transfer List");
        BOS_InitTransfer.bosInitTransfer();
    }

    @Override
    public void verifyEligibleAccountTransfersPage() throws Exception {
        makeATransfer.waitForAccountTransfersToLoad();
        waitForElementToPresentAndDisplayed(accountTransferDetailsForm, AutomationData.WAIT_TIME_30S);
        waitForElementToPresentAndDisplayed(fromAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToPresentAndDisplayed(fromAccountLabelXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToPresentAndDisplayed(toAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToPresentAndDisplayed(toAccountLabelXpath, AutomationData.WAIT_TIME_30S);
        Select fromSelectBox = new Select(findElementBy(fromAccountSelectXpath));
        String displayedTxt = fromSelectBox.getFirstSelectedOption().getText();
        Assert.assertEquals(displayedTxt, LocaleWeb.AccountTransfers.chooseAnAccountTxt, String.format(
                "'%s' Button Txt is not as expected '%s'", displayedTxt, LocaleWeb.AccountTransfers.chooseAnAccountTxt));
        Select toSelectBox = new Select(findElementBy(toAccountSelectXpath));
        displayedTxt = toSelectBox.getFirstSelectedOption().getText();
        Assert.assertEquals(displayedTxt, LocaleWeb.AccountTransfers.chooseAnAccountTxt, String.format(
                "'%s' Button Txt is not as expected '%s'", displayedTxt, LocaleWeb.AccountTransfers.chooseAnAccountTxt));
        waitForAnElementPresenceToBeLocatedBy(amountNodeVisibleXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToPresentAndDisplayed(amountLabelXpath, AutomationData.WAIT_TIME_30S);
        scrollToElement(amountNodeVisibleXpath);
        waitForAnElementPresenceToBeLocatedBy(amountNodeVisibleXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToPresentAndDisplayed(continueButtonXpath, AutomationData.WAIT_TIME_30S);
        scrollToElement(continueButtonXpath);
        waitForAnElementPresenceToBeLocatedBy(continueButtonXpath, AutomationData.WAIT_TIME_30S);
        String continueButtonTxt = findElementBy(continueButtonXpath).getText();
        Assert.assertEquals(continueButtonTxt.trim().toLowerCase(), LocaleWeb.AccountTransfers.continueButton.toLowerCase(), String.format(
                "'%s' Button Txt is not as expected '%s'", continueButtonTxt, LocaleWeb.AccountTransfers.continueButton));
    }

    @Override
    public void verifyInEligibleCreditAccountTransfersPage() throws Exception{
        Logger.logComment("Verifying InEligible Account Transfer Page");
        makeATransfer.waitForAccountTransfersToLoad();
        waitForAnElementPresenceToBeLocatedBy(accountTransferCCIneligibleErrorPageXpath, AutomationData.WAIT_TIME_20S);
        String errorPageTxt = findElementBy(accountTransferCCIneligibleErrorPageXpath).getAttribute("innerText");
        Assert.assertEquals(errorPageTxt.trim().toLowerCase(),LocaleWeb.AccountTransfers.sorryInEligibleCreditCardError.toLowerCase(), String.format(
                "'%s' Transfer Txt is not as expected '%s'",errorPageTxt, LocaleWeb.AccountTransfers.sorryInEligibleCreditCardError));
        String errorPageDesc = findElementBy(accountTransferCCIneligibleErrorPageDescXpath).getAttribute("innerText");
        Assert.assertEquals(errorPageDesc.trim().toLowerCase(),LocaleWeb.AccountTransfers.useMakePaymentsForMoveMoney.toLowerCase(), String.format(
                "'%s' Transfer Txt is not as expected '%s'",errorPageDesc, LocaleWeb.AccountTransfers.useMakePaymentsForMoveMoney));


    }

    @Override
    public void verifyNoEligibleAccountTransfersPage() throws Exception {
        makeATransfer.waitForAccountTransfersToLoad();
        waitForAnElementPresenceToBeLocatedBy(noAccountTransfersContentXpath, AutomationData.WAIT_TIME_60S);
        scrollToElement(noAccountTransfersContentXpath);
        String noAccountsTxt = findElementBy(noAccountTransfersContentXpath).getAttribute("innerText");
        Assert.assertTrue(noAccountsTxt.contains(LocaleWeb.AccountTransfers.takesTwoToTransferHdr), String.format(
                "'%s' Button Txt is not as expected '%s'", noAccountsTxt, LocaleWeb.AccountTransfers.takesTwoToTransferHdr));
        String transferText = findElementBy(transferTextXpath).getAttribute("innerText");
        Assert.assertEquals(transferText.trim().toLowerCase(),LocaleWeb.AccountTransfers.transText.toLowerCase(), String.format(
                "'%s' Transfer Txt is not as expected '%s'",transferText, LocaleWeb.AccountTransfers.transText));
        }

    @Override
    public void validateAccountTransferCreditCardTransfers() throws Exception {
        waitForElementToPresentAndDisplayed(accountTransferDetailsForm, AutomationData.WAIT_TIME_30S);
        waitForElementToPresentAndDisplayed(fromAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToPresentAndDisplayed(toAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToPresentAndDisplayed(amountNodeVisibleXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToPresentAndDisplayed(continueButtonXpath, AutomationData.WAIT_TIME_30S);
        Select toSelectBox = new Select(findElementBy(toAccountSelectXpath));
        String displayedTxt = replaceNBSP(toSelectBox.getFirstSelectedOption().getAttribute("innerText"));
        BOS_Authentication.bosVerifyCredentialsAndAuthenticate();
        Map creditCardDetailsMap = BOS_GetCCAccountDetails.getCreditCardDetailsMap();
        String accountNumber = (String) creditCardDetailsMap.get(BOS_Base.Key.accountNumber);
        accountNumber = accountNumber.replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", "");
        String statementBalance = (String) creditCardDetailsMap.get(BOS_Base.Key.balanceDue);
        String minimumPaymentDue = (String) creditCardDetailsMap.get(BOS_Base.Key.minimumPaymentDue);
        String currentBalance = (String) creditCardDetailsMap.get(BOS_Base.Key.currentBalance);
        String currencyFormatStatementBalance = common.getCurrencyFormat(new BigDecimal(statementBalance));
        String currencyFormatMinimumPaymentDue = common.getCurrencyFormat(new BigDecimal(minimumPaymentDue));
        currentBalance = common.getCurrencyFormat(new BigDecimal(currentBalance));
        String cardType;
        if (AutomationData.isCreditCardMC(accountNumber)) {
            cardType = LocaleWeb.ManageCard.cardTypeMasterCard;
        } else {
            cardType = LocaleWeb.ManageCard.cardTypeVisa;
        }
        String accountName = String.format("%s %s", cardType, getLast4Characters(accountNumber));
        Assert.assertTrue(displayedTxt.contains(accountName), String.format("'%s' selected To item doesn't contain '%s'", displayedTxt, accountName));
        Assert.assertTrue(displayedTxt.contains(replaceNBSP(currentBalance)), String.format("'%s' selected To item doesn't contain '%s'", displayedTxt, currentBalance));
        waitForAnElementPresenceToBeLocatedBy(payMinimumLabelXpath, AutomationData.WAIT_TIME_20S);
        waitForAnElementPresenceToBeLocatedBy(payInFullButtonXpath, AutomationData.WAIT_TIME_60S);
        scrollToElement(payInFullButtonXpath);
        common.verifyTextByContainText(LocaleWeb.AccountTransfers.payInFullTxt);
        String actualStatementBalance = replaceNBSP(findElementBy(payInFullButtonXpath).getAttribute("innerText"));
        Assert.assertEquals(actualStatementBalance, currencyFormatStatementBalance, String.format("'%s' actual statement balance doesn't match expected '%s'", actualStatementBalance, currencyFormatStatementBalance));
        waitForAnElementPresenceToBeLocatedBy(payMinimumButtonXpath, AutomationData.WAIT_TIME_60S);
        scrollToElement(payMinimumButtonXpath);
        String actualMinimumBalance = replaceNBSP(findElementBy(payMinimumButtonXpath).getAttribute("innerText"));
        Assert.assertEquals(actualMinimumBalance, currencyFormatMinimumPaymentDue, String.format("'%s' actual minimum balance doesn't match expected '%s'", actualMinimumBalance, currencyFormatMinimumPaymentDue));
        waitForElementToPresentAndDisplayed(fromAccountSelectXpath, WAIT_TIME_60S);
        Select fromAccount = new Select(findElementBy(fromAccountSelectXpath));
        fromAccount.selectByIndex(1);
        WebElement amountInput;
        String amountFieldValue;
        if (Double.parseDouble(statementBalance) > 0) {
            waitForElementToPresentAndDisplayed(payInFullButtonXpath, WAIT_TIME_60S);
            //CLick on Statement Balance Button
            findElementBy(payInFullButtonXpath).click();
            amountInput = findElementBy(amountNodeVisibleXpath);
            amountFieldValue = amountInput.getAttribute("value");
            common.verifyNonFormattedTxt(amountFieldValue, statementBalance);
            findElementBy(amountNodeVisibleXpath).click();
        } else {
            Assert.assertFalse(findElementBy(payInFullButtonXpath).isEnabled(), String.format("'%s' button is expected to be disabled", payInFullButtonXpath));
        }
        if (Double.parseDouble(minimumPaymentDue) > 0) {
            Thread.sleep(1000);
            waitForElementToPresentAndDisplayed(payMinimumButtonXpath, WAIT_TIME_60S);
            WebElement minimumBalanceButton = findElementBy(payMinimumButtonXpath);
            Logger.logComment(String.format("'Minimum Balance' Button is displayed", minimumBalanceButton.isDisplayed()));
            Logger.logComment(String.format("'Minimum Balance' Button is enabled", minimumBalanceButton.isEnabled()));
            minimumBalanceButton.click();
            amountInput = findElementBy(amountNodeVisibleXpath);
            amountFieldValue = amountInput.getAttribute("value");
            common.verifyNonFormattedTxt(amountFieldValue, minimumPaymentDue);
        } else {
            Assert.assertFalse(findElementBy(payMinimumButtonXpath).isEnabled(), String.format("'%s' button is expected to be disabled", payMinimumButtonXpath));
        }
    }

    @Override
    public void validatePaymentButtonsHidden() throws Exception {
        waitForElementToPresentAndDisplayed(accountTransferDetailsForm, AutomationData.WAIT_TIME_30S);
        waitForElementToPresentAndDisplayed(fromAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToPresentAndDisplayed(toAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToPresentAndDisplayed(amountNodeVisibleXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToPresentAndDisplayed(continueButtonXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToDisappearBy(payInFullButtonXpath, WAIT_TIME_5S);
        waitForElementToDisappearBy(payMinimumButtonXpath, WAIT_TIME_5S);
    }

    @Override
    public void selectUSDAccFromAccountOnAccTrans(int accountIndex) throws Exception {
        List<Map> accountsFrom = BOS_InitTransfer.getAccountsWithCondition(BOS_Base.Key.fromList, "USD", "BANK_ACCOUNT");
        Assert.assertTrue(accountsFrom.size() >= accountIndex, String.format("Need at least '%s' Account available to Transfer From: CAD BANK_ACCOUNT", accountIndex));
        waitForElementToPresentAndDisplayed(fromAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(fromAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        //SendKeys Blank to SelectBox to trigger the events
        findElementBy(fromAccountSelectXpath).sendKeys("");
        Select fromAccount = new Select(findElementBy(fromAccountSelectXpath));
        int index = Integer.parseInt((String) accountsFrom.get(accountIndex).get(BOS_Base.Key.index));
        fromAccount.selectByIndex(index + 1);
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        String[] displayedTxt = fromAccount.getFirstSelectedOption().getAttribute("innerText").split(" ");
        accTrf.setFromAccount(displayedTxt[0]);
        accTrf.setFromAccountIndex((String) accountsFrom.get(accountIndex).get(BOS_Base.Key.index));
        accTrf.setFromAccountBalance(displayedTxt[displayedTxt.length - 1].trim());
        accountTransferTransaction.setAccountTransferData(accTrf);
    }

    @Override
    public void selectUSDAccToAccountOnAccTrans(int accountIndex) throws Exception {
        List<Map> accountsTo = BOS_InitTransfer.getAccountsWithCondition(BOS_Base.Key.toList, "USD", "BANK_ACCOUNT");
        Assert.assertTrue(accountsTo.size() >= accountIndex, String.format("Need at least '%s' Account available to Transfer To: CAD BANK_ACCOUNT", accountIndex));
        waitForElementToPresentAndDisplayed(toAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(toAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        //SendKeys Blank to SelectBox to trigger the events
        findElementBy(toAccountSelectXpath).sendKeys("");
        Select toAccount = new Select(findElementBy(toAccountSelectXpath));
        int index = Integer.parseInt((String) accountsTo.get(accountIndex).get(BOS_Base.Key.index));
        toAccount.selectByIndex(index + 1);
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        String[] displayedTxt = toAccount.getFirstSelectedOption().getAttribute("innerText").split(" ");
        accTrf.setToAccount(displayedTxt[0]);
        accTrf.setToAccountIndex((String) accountsTo.get(accountIndex).get(BOS_Base.Key.index));
        accTrf.setToAccountBalance(displayedTxt[displayedTxt.length - 1].trim());
        accountTransferTransaction.setAccountTransferData(accTrf);
    }


    @Override
    public void selectBankAccToAccountOnAccTrans(int accountIndex) throws Exception {
        List<Map> accountsTo = BOS_InitTransfer.getAccountsWithCondition(BOS_Base.Key.toList, "CAD", "BANK_ACCOUNT");
        Assert.assertTrue(accountsTo.size() >= accountIndex, String.format("Need at least '%s' Account available to Transfer To: CAD BANK_ACCOUNT", accountIndex));
        waitForElementToPresentAndDisplayed(toAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(toAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        //SendKeys Blank to SelectBox to trigger the events
        findElementBy(toAccountSelectXpath).sendKeys("");
        Select toAccount = new Select(findElementBy(toAccountSelectXpath));
        int index = Integer.parseInt((String) accountsTo.get(accountIndex).get(BOS_Base.Key.index));
        toAccount.selectByIndex(index + 1);
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        String[] displayedTxt = toAccount.getFirstSelectedOption().getAttribute("innerText").split(" ");
        accTrf.setToAccount(displayedTxt[0]);
        accTrf.setToAccountIndex((String) accountsTo.get(accountIndex).get(BOS_Base.Key.index));
        accTrf.setToAccountBalance(displayedTxt[displayedTxt.length - 1].trim());
        accountTransferTransaction.setAccountTransferData(accTrf);
    }

    @Override
    public void enterAmountOnAccTrans(String amount, boolean writeFlag) throws Exception {
        ElementInLineErrors amountTxtBox = new ElementInLineErrors(amountXpath);
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        if(writeFlag) {
            accTrf.setTransferAmount(amount);
            accountTransferTransaction.setAccountTransferData(accTrf);
        }
        scrollToElement(amountNodeVisibleXpath);
        findElementBy(amountNodeVisibleXpath).click();
        amountTxtBox.wipeOutText(amountInputXpath, AutomationData.WAIT_TIME_20S);
        if (LocaleWeb.isFrench()) {
            amount = amount.replace(".", ",");
        }
        amountTxtBox.sendTextToInput(amountInputXpath, amount, AutomationData.WAIT_TIME_20S);
        amountTxtBox.sendTab(amountInputXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void selectAccountTransferFreq(String frequency, boolean editMode) throws Exception {
        if (editMode) {
            waitForAnElementPresenceToBeLocatedBy(editAccountTransferPageTitleXpath, AutomationData.WAIT_TIME_30S);
        }
        if (!frequency.equals(LocaleWeb.Frequency.oneTime)) {
            if (editMode) {
                Select freqElement = new Select(findElementBy(accountTransferFrequencyXpath));
                freqElement.selectByVisibleText(frequency);
            } else {
                scrollToElement(accountTransferToggleGoToRecurring);
                findElementBy(accountTransferToggleGoToRecurring).click();
                waitForAnElementPresenceToBeLocatedBy(accountTransferFrequencyXpath, AutomationData.WAIT_TIME_30S);
                common.verifyTextByContainText(LocaleWeb.AccountTransfers.howOftenTransferSendLbl);
                Select freqElement = new Select(findElementBy(accountTransferFrequencyXpath));
                freqElement.selectByVisibleText(frequency);
            }
        }
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        accTrf.setTransferFrequency(frequency);
        accountTransferTransaction.setAccountTransferData(accTrf);
    }

    @Override
    public void selectBankAccFromAccountOnAccTrans(int accountIndex) throws Exception {
        List<Map> accountsFrom = BOS_InitTransfer.getAccountsWithCondition(BOS_Base.Key.fromList, "CAD", "BANK_ACCOUNT");
        Assert.assertTrue(accountsFrom.size() >= accountIndex, String.format("Need at least '%s' Account available to Transfer From: CAD BANK_ACCOUNT", accountIndex));
        waitForElementToPresentAndDisplayed(fromAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(fromAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        //SendKeys Blank to SelectBox to trigger the events
        findElementBy(fromAccountSelectXpath).sendKeys("");
        Select fromAccount = new Select(findElementBy(fromAccountSelectXpath));
        int index = Integer.parseInt((String) accountsFrom.get(accountIndex).get(BOS_Base.Key.index));
        fromAccount.selectByIndex(index + 1);
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        String[] displayedTxt = fromAccount.getFirstSelectedOption().getAttribute("innerText").split(" ");
        accTrf.setFromAccount(displayedTxt[0]);
        accTrf.setFromAccountBalance(displayedTxt[displayedTxt.length - 1].trim());
        accTrf.setFromAccountIndex((String) accountsFrom.get(accountIndex).get(BOS_Base.Key.index));
        accountTransferTransaction.setAccountTransferData(accTrf);
    }

    @Override
    public void selectLOCFromFromAccountOnAccTrans(int accountIndex) throws Exception {
        List<Map> accountsFrom = BOS_InitTransfer.getAccountsWithCondition(BOS_Base.Key.fromList, "CAD", "LOAN_ACCOUNT");
        Assert.assertTrue(accountsFrom.size() >= accountIndex, String.format("Need at least '%s' Account available to Payment From: CAD LOAN_ACCOUNT", accountIndex));
        waitForElementToPresentAndDisplayed(fromAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(fromAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        //SendKeys Blank to SelectBox to trigger the events
        findElementBy(fromAccountSelectXpath).sendKeys("");
        Select fromAccount = new Select(findElementBy(fromAccountSelectXpath));
        int index = Integer.parseInt((String) accountsFrom.get(accountIndex).get(BOS_Base.Key.index));
        fromAccount.selectByIndex(index + 1);
        waitForElementToPresentAndDisplayed(locInterestHighlightXpath, AutomationData.WAIT_TIME_30S);
        String feeTxt = findElementBy(locInterestHighlightXpath).getText();
        ArrayList<String> textToVerifyLst = new ArrayList<>();
        textToVerifyLst.add(LocaleWeb.AccountTransfers.interestQuestionTxt);
        textToVerifyLst.add(LocaleWeb.AccountTransfers.interestCardTxt);
        for (String txtToVerify : textToVerifyLst) {
            Logger.logComment(String.format("Verifying '%s' Text on Step 1", txtToVerify));
            Assert.assertTrue(feeTxt.contains(txtToVerify), String.format("'%s' expected text not seen on Account Transfers Step-1 LOC content '%s'", txtToVerify, feeTxt));
        }
        waitForElementToPresentAndDisplayed(availableBalanceInfoXpath, AutomationData.WAIT_TIME_30S);
        By balanceAvailableCardXpath = By.xpath(balanceAvailableCardString);
        findElementBy(new ByChained(balanceAvailableCardXpath, availableBalanceInfoXpath)).click();
        waitForElementToPresentAndDisplayed(availableBalanceInfoTxtXpath, AutomationData.WAIT_TIME_30S);
        String balanceInfoTxt = findElementBy(availableBalanceInfoTxtXpath).getText();
        waitForElementToPresentAndDisplayed(availableBalanceInfoCloseXpath, AutomationData.WAIT_TIME_30S);
        findElementBy(new ByChained(balanceAvailableCardXpath,availableBalanceInfoCloseXpath)).click();
        Logger.logComment(String.format("Verifying '%s' txt on info screen", LocaleWeb.AccountTransfers.availableBalanceInfo));
        Assert.assertTrue(balanceInfoTxt.contains(LocaleWeb.AccountTransfers.availableBalanceInfo), String.format("'%s' expected text not seen in actual txt '%s'"
                , LocaleWeb.AccountTransfers.availableBalanceInfo, balanceInfoTxt));
        String[] displayedTxt = fromAccount.getFirstSelectedOption().getAttribute("innerText").split(" ");
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        accTrf.setFromAccount(displayedTxt[0]);
        accTrf.setFromAccountBalance(displayedTxt[displayedTxt.length - 1].trim());
        accTrf.setFromAccountIndex((String) accountsFrom.get(accountIndex).get(BOS_Base.Key.index));
        accountTransferTransaction.setAccountTransferData(accTrf);
    }

    @Override
    public void verifyInsufficientAccountBalanceInLineError() throws Exception {
        ElementInLineErrors amountInputBox = new ElementInLineErrors(amountXpath);
        scrollToElement(new ByChained(amountXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.AccountTransfers.insufficientAmountErr));
        amountInputBox.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyMaxAmountInLineError() throws Exception {
        ElementInLineErrors amountInputBox = new ElementInLineErrors(amountXpath);
        scrollToElement(new ByChained(amountXpath, helperTextXpath));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.AccountTransfers.maxAmountErr));
        amountInputBox.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyZeroAmountInLineError() throws Exception {
        ElementInLineErrors amountInputBox = new ElementInLineErrors(amountXpath);
        scrollToElement(new ByChained(amountXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.AccountTransfers.zeroAmountErr));
        amountInputBox.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyInvalidAmountInLineError() throws Exception {
        ElementInLineErrors amountInputBox = new ElementInLineErrors(amountXpath);
        scrollToElement(new ByChained(amountXpath, helperTextXpath));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.AccountTransfers.invalidAmountErr));
        amountInputBox.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        ArrayList<By> inlineErrorBanner= new ArrayList<>();
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerXpath);
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerHeadingXpath);
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerContentXpath);
        inlineErrorBanner.add(inlineErrorInvalidAmtBannerXpath);
        common.verifyErrorBannerWithScrollability(inlineErrorBanner);
        common.verifyElementFocused(amountInputXpath);
    }

    @Override
    public void clickOnContinueButton() throws Exception {
        waitForElementToPresentAndDisplayed(continueButtonXpath, WAIT_TIME_60S);
        scrollToElement(continueButtonXpath);
        WebElement continueButton = findElementBy(continueButtonXpath);
        JavascriptExecutor executor = getDriver();
        executor.executeScript("arguments[0].click();", continueButton);
    }

    @Override
    public void verifyMandatoryFromAccountInLineError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(fromAccountXpath);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.AccountTransfers.fromMandatoryDropDownErr));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        ArrayList<By> inlineErrorBanner= new ArrayList<>();
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerXpath);
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerHeadingXpath);
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerContentXpath);
        inlineErrorBanner.add(inlineErrorFromActBannerXpath);
        common.verifyErrorBannerWithScrollability(inlineErrorBanner);
        common.verifyElementFocused(fromAccountSelectXpath);
    }

    @Override
    public void verifyMandatoryToAccountInLineError() throws Exception {
        ElementInLineErrors toDropDown = new ElementInLineErrors(toAccountXpath);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.AccountTransfers.toMandatoryDropDownErr));
        toDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        ArrayList<By> inlineErrorBanner= new ArrayList<>();
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerXpath);
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerHeadingXpath);
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerContentXpath);
        inlineErrorBanner.add(inlineErrortoActBannerXpath);
        common.verifyErrorBannerWithScrollability(inlineErrorBanner);
        common.verifyElementFocused(toAccountSelectXpath);
    }

    @Override
    public void verifyMandatoryAmountInLineError() throws Exception {
        ElementInLineErrors amountInputBox = new ElementInLineErrors(amountXpath);
        scrollToElement(new ByChained(amountXpath, helperTextXpath));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.AccountTransfers.amountMandatoryError));
        amountInputBox.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        ArrayList<By> inlineErrorBanner= new ArrayList<>();
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerXpath);
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerHeadingXpath);
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerContentXpath);
        inlineErrorBanner.add(inlineErrorAmtBannerXpath);
        common.verifyErrorBannerWithScrollability(inlineErrorBanner);
        common.verifyElementFocused(amountInputXpath);
    }

    @Override
    public void verifySameToAndFromAccountInLineError() throws Exception {
        scrollToElement(fromAccountSelectXpath);
        ElementInLineErrors fromDropDown = new ElementInLineErrors(fromAccountXpath);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.AccountTransfers.sameToFromError));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void selectCCFromAccountOnAccTrans(int accountIndex) throws Exception {
        List<Map> accountsFrom = BOS_InitTransfer.getAccountsWithCondition(BOS_Base.Key.fromList, "CAD", "CREDIT_CARD");
        Assert.assertTrue(accountsFrom.size() >= accountIndex, String.format("Need at least '%s' Account available to Transfer From: CAD CREDIT_CARD", accountIndex));
        waitForElementToPresentAndDisplayed(fromAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        //SendKeys Blank to SelectBox to trigger the events
        findElementBy(fromAccountSelectXpath).sendKeys("");
        Select fromAccount = new Select(findElementBy(fromAccountSelectXpath));
        int index = Integer.parseInt((String) accountsFrom.get(accountIndex).get(BOS_Base.Key.index));
        fromAccount.selectByIndex(index + 1);
        waitForElementToPresentAndDisplayed(transferDetailsHighlightCardXpath, AutomationData.WAIT_TIME_30S);
        By balanceAvailableCardXpath = By.xpath(balanceAvailableCardString);
        waitForElementToPresentAndDisplayed(balanceAvailableCardXpath, AutomationData.WAIT_TIME_30S);
        String feeTxt = findElementBy(transferDetailsHighlightCardXpath).getText();
        ArrayList<String> textToVerifyLst = new ArrayList<>();
        textToVerifyLst.add(LocaleWeb.AccountTransfers.feeCardTitle);
        textToVerifyLst.add(LocaleWeb.AccountTransfers.feeCardTxt);
        textToVerifyLst.add(LocaleWeb.AccountTransfers.feeCardTxt2);
        textToVerifyLst.add(LocaleWeb.AccountTransfers.feeCardTxt3);
        for (String txtToVerify : textToVerifyLst) {
            Logger.logComment(String.format("Verifying '%s' Text on Step 1", txtToVerify));
            Assert.assertTrue(feeTxt.contains(txtToVerify), String.format("'%s' expected text not seen on Account Transfer Step-1 content '%s'", txtToVerify, feeTxt));
        }
        waitForElementToPresentAndDisplayed(new ByChained(balanceAvailableCardXpath, availableBalanceInfoXpath), AutomationData.WAIT_TIME_30S);
        findElementBy(new ByChained(balanceAvailableCardXpath, availableBalanceInfoXpath)).click();
        waitForElementToPresentAndDisplayed(new ByChained(balanceAvailableCardXpath, availableBalanceInfoTxtXpath), AutomationData.WAIT_TIME_30S);
        String balanceInfoTxt = findElementBy(new ByChained(balanceAvailableCardXpath, availableBalanceInfoTxtXpath)).getText();
        waitForElementToPresentAndDisplayed(availableBalanceInfoCloseXpath, AutomationData.WAIT_TIME_30S);
        findElementBy(availableBalanceInfoCloseXpath).click();
        Logger.logComment(String.format("Verifying '%s' txt on info screen", LocaleWeb.AccountTransfers.availableBalanceInfo));
        Assert.assertTrue(balanceInfoTxt.contains(LocaleWeb.AccountTransfers.availableBalanceInfo), String.format("'%s' expected text not seen in actual txt '%s'"
                , LocaleWeb.AccountTransfers.availableBalanceInfo, balanceInfoTxt));
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        String[] displayedTxt = fromAccount.getFirstSelectedOption().getAttribute("innerText").replace("  ", " ").split(" ");
        accTrf.setFromAccount(displayedTxt[0]);
        accTrf.setCreditCardAccount(displayedTxt[0]);
        accTrf.setFromAccountIndex((String) accountsFrom.get(accountIndex).get(BOS_Base.Key.index));
        accTrf.setFromAccountBalance(displayedTxt[displayedTxt.length - 1].trim());
        accountTransferTransaction.setAccountTransferData(accTrf);
    }

    @Override
    public void selectOverLimitCCFromAccountOnAccTrans() throws Exception {
        List<Map> accountsFrom = BOS_InitTransfer.getAccountsWithCondition(BOS_Base.Key.fromList, "CAD", "CREDIT_CARD");
        Assert.assertTrue(accountsFrom.size() >= 1, String.format("Need at least '%s' Account available to Transfer From: CAD CREDIT_CARD", 1));
        //Need an CC with funds greater than 50K
        int index = -1;
        String funds = "";
        for (Map accountFrom : accountsFrom) {
            if (Double.parseDouble((String) accountFrom.get(BOS_Base.Key.funds)) > 50000) {
                index = Integer.parseInt((String) accountFrom.get(BOS_Base.Key.index));
                break;
            }
        }
        Assert.assertTrue(index >= 0, "Need at least 1 Account available with OverLimit CAD CREDIT_CARD");
        waitForElementToPresentAndDisplayed(fromAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        //SendKeys Blank to SelectBox to trigger the events
        findElementBy(fromAccountSelectXpath).sendKeys("");
        Select fromAccount = new Select(findElementBy(fromAccountSelectXpath));
        fromAccount.selectByIndex(index + 1);
        By balanceAvailableCardXpath = By.xpath(balanceAvailableCardString);
        waitForElementToPresentAndDisplayed(balanceAvailableCardXpath, AutomationData.WAIT_TIME_30S);
        String feeTxt = findElementBy(transferDetailsHighlightCardXpath).getText();
        ArrayList<String> textToVerifyLst = new ArrayList<>();
        textToVerifyLst.add(LocaleWeb.AccountTransfers.feeCardTitle);
        textToVerifyLst.add(LocaleWeb.AccountTransfers.feeCardTxt);
        textToVerifyLst.add(LocaleWeb.AccountTransfers.feeCardTxt2);
        textToVerifyLst.add(LocaleWeb.AccountTransfers.feeCardTxt3);
        for (String txtToVerify : textToVerifyLst) {
            Logger.logComment(String.format("Verifying '%s' Text on Step 1", txtToVerify));
            Assert.assertTrue(feeTxt.contains(txtToVerify), String.format("'%s' expected text not seen on Account Transfer Step-1 content '%s'", txtToVerify, feeTxt));
        }
        waitForElementToPresentAndDisplayed(new ByChained(balanceAvailableCardXpath, availableBalanceInfoXpath), AutomationData.WAIT_TIME_30S);
        findElementBy(new ByChained(balanceAvailableCardXpath, availableBalanceInfoXpath)).click();
        waitForElementToPresentAndDisplayed(new ByChained(balanceAvailableCardXpath, availableBalanceInfoTxtXpath), AutomationData.WAIT_TIME_30S);
        String balanceInfoTxt = findElementBy(new ByChained(balanceAvailableCardXpath, availableBalanceInfoTxtXpath)).getText();
        waitForElementToPresentAndDisplayed(availableBalanceInfoCloseXpath, AutomationData.WAIT_TIME_30S);
        findElementBy(availableBalanceInfoCloseXpath).click();
        Logger.logComment(String.format("Verifying '%s' txt on info screen", LocaleWeb.AccountTransfers.availableBalanceInfo));
        Assert.assertTrue(balanceInfoTxt.contains(LocaleWeb.AccountTransfers.availableBalanceInfo), String.format("'%s' expected text not seen in actual txt '%s'"
                , LocaleWeb.AccountTransfers.availableBalanceInfo, balanceInfoTxt));
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        String[] displayedTxt = fromAccount.getFirstSelectedOption().getAttribute("innerText").replace("  ", " ").split(" ");
        accTrf.setFromAccount(displayedTxt[0]);
        accTrf.setCreditCardAccount(displayedTxt[0]);
        accTrf.setFromAccountIndex(String.valueOf(index));
        accTrf.setFromAccountBalance(displayedTxt[displayedTxt.length - 1].trim());
        accountTransferTransaction.setAccountTransferData(accTrf);
    }


    @Override
    public void selectCCToAccountOnAccTrans(int accountIndex) throws Exception {
        List<Map> accountsTo = BOS_InitTransfer.getAccountsWithCondition(BOS_Base.Key.toList, "CAD", "CREDIT_CARD");
        Assert.assertTrue(accountsTo.size() >= accountIndex, String.format("Need at least '%s' Account available to Transfer To: CAD CREDIT_CARD", accountIndex));
        waitForElementToLoadBy(toAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        //SendKeys Blank to SelectBox to trigger the events
        findElementBy(toAccountSelectXpath).sendKeys("");
        Select toAccount = new Select(findElementBy(toAccountSelectXpath));
        int index = Integer.parseInt((String) accountsTo.get(accountIndex).get(BOS_Base.Key.index));
        toAccount.selectByIndex(index + 1);
        By balanceAvailableCardXpath = By.xpath(balanceAvailableCardString);
        waitForElementToPresentAndDisplayed(balanceAvailableCardXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToPresentAndDisplayed(new ByChained(balanceAvailableCardXpath, availableBalanceInfoXpath), AutomationData.WAIT_TIME_30S);
        findElementBy(new ByChained(balanceAvailableCardXpath, availableBalanceInfoXpath)).click();
        waitForElementToPresentAndDisplayed(new ByChained(balanceAvailableCardXpath, availableBalanceInfoTxtXpath), AutomationData.WAIT_TIME_30S);
        String balanceInfoTxt = findElementBy(new ByChained(balanceAvailableCardXpath, availableBalanceInfoTxtXpath)).getText();
        waitForElementToPresentAndDisplayed(availableBalanceInfoCloseXpath, AutomationData.WAIT_TIME_30S);
        findElementBy(availableBalanceInfoCloseXpath).click();
        Logger.logComment(String.format("Verifying '%s' txt on info screen", LocaleWeb.AccountTransfers.availableBalanceInfo));
        Assert.assertTrue(balanceInfoTxt.contains(LocaleWeb.AccountTransfers.availableBalanceInfo), String.format("'%s' expected text not seen in actual txt '%s'"
                , LocaleWeb.AccountTransfers.availableBalanceInfo, balanceInfoTxt));
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        String[] displayedTxt = toAccount.getFirstSelectedOption().getAttribute("innerText").split(" ");
        accTrf.setToAccount(displayedTxt[0]);
        accTrf.setCreditCardAccount(displayedTxt[0]);
        accTrf.setToAccountIndex((String) accountsTo.get(accountIndex).get(BOS_Base.Key.index));
        accTrf.setToAccountBalance(displayedTxt[displayedTxt.length - 1].trim());
        accountTransferTransaction.setAccountTransferData(accTrf);
    }

    @Override
    public void selectLinkedCCFromAccountOnAccTrans(String currency) throws Exception {
        List<Map> accountsFrom = BOS_InitTransfer.getAccountsWithCondition(BOS_Base.Key.fromList, currency, "CREDIT_CARD");
        int index = -1;
        for (Map account : accountsFrom) {
            String actualCreditCardNumber = (String) account.get(BOS_Base.Key.number);
            actualCreditCardNumber = actualCreditCardNumber.replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", "");
            if (actualCreditCardNumber.equalsIgnoreCase(AutomationData.getLinkedCardNumberToClick())) {
                index = Integer.parseInt((String) account.get(BOS_Base.Key.index));
            }
        }
        Assert.assertTrue(index >= 0);
        waitForElementToLoadBy(fromAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        //SendKeys Blank to SelectBox to trigger the events
        findElementBy(fromAccountSelectXpath).sendKeys("");
        Select fromAccount = new Select(findElementBy(fromAccountSelectXpath));
        fromAccount.selectByIndex(index + 1);
        waitForElementToPresentAndDisplayed(transferDetailsHighlightCardXpath, AutomationData.WAIT_TIME_30S);
        String feeTxt = findElementBy(transferDetailsHighlightCardXpath).getText();
        ArrayList<String> textToVerifyLst = new ArrayList<>();
        textToVerifyLst.add(LocaleWeb.AccountTransfers.feeCardTitle);
        textToVerifyLst.add(LocaleWeb.AccountTransfers.feeCardTxt);
        textToVerifyLst.add(LocaleWeb.AccountTransfers.feeCardTxt2);
        textToVerifyLst.add(LocaleWeb.AccountTransfers.feeCardTxt3);
        for (String txtToVerify : textToVerifyLst) {
            Logger.logComment(String.format("Verifying '%s' Text on Step 1", txtToVerify));
            Assert.assertTrue(feeTxt.contains(txtToVerify), String.format("'%s' expected text not seen on Account Transfer Step-1 content '%s'", txtToVerify, feeTxt));
        }
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        String[] displayedTxt = fromAccount.getFirstSelectedOption().getAttribute("innerText").split(" ");
        accTrf.setFromAccount(displayedTxt[0]);
        accTrf.setCreditCardAccount(displayedTxt[0]);
        accTrf.setFromAccountIndex(String.valueOf(index));
        accTrf.setFromAccountBalance(displayedTxt[displayedTxt.length - 1].trim());
        accountTransferTransaction.setAccountTransferData(accTrf);
    }

    @Override
    public void selectLinkedCCToAccountOnAccTrans() throws Exception {
        List<Map> accountsTo = BOS_InitTransfer.getAccountsWithCondition(BOS_Base.Key.toList, "CAD", "CREDIT_CARD");
        int index = -1;
        String funds = "";
        for (Map account : accountsTo) {
            String actualCreditCardNumber = (String) account.get(BOS_Base.Key.number);
            actualCreditCardNumber = actualCreditCardNumber.replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", "");
            if (actualCreditCardNumber.equalsIgnoreCase(AutomationData.getLinkedCardNumberToClick())) {
                index = Integer.parseInt((String) account.get(BOS_Base.Key.index));
                funds = (String) account.get(BOS_Base.Key.funds);
            }
        }
        Assert.assertTrue(index >= 0);
        waitForElementToPresentAndDisplayed(toAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        //SendKeys Blank to SelectBox to trigger the events
        findElementBy(toAccountSelectXpath).sendKeys("");
        Select toAccount = new Select(findElementBy(toAccountSelectXpath));
        toAccount.selectByIndex(index + 1);
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        String[] displayedTxt = toAccount.getFirstSelectedOption().getAttribute("innerText").split(" ");
        accTrf.setToAccount(displayedTxt[0]);
        accTrf.setCreditCardAccount(displayedTxt[0]);
        accTrf.setToAccountIndex(String.valueOf(index));
        accTrf.setToAccountBalance(displayedTxt[displayedTxt.length - 1].trim());
        accountTransferTransaction.setAccountTransferData(accTrf);
    }

    @Override
    public void selectNonLinkedCCToAccountOnAccTrans() throws Exception {
        List<Map> accountsTo = BOS_InitTransfer.getAccountsWithCondition(BOS_Base.Key.toList, "CAD", "CREDIT_CARD");
        int index = -1;
        for (Map account : accountsTo) {
            String actualCreditCardNumber = (String) account.get(BOS_Base.Key.number);
            actualCreditCardNumber = actualCreditCardNumber.replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", "");
            if (!(actualCreditCardNumber.equalsIgnoreCase(AutomationData.getLinkedCardNumberToClick()))) {
                index = Integer.parseInt((String) account.get(BOS_Base.Key.index));
            }
        }
        Assert.assertTrue(index >= 0);
        waitForElementToPresentAndDisplayed(toAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        //SendKeys Blank to SelectBox to trigger the events
        findElementBy(toAccountSelectXpath).sendKeys("");
        Select toAccount = new Select(findElementBy(toAccountSelectXpath));
        toAccount.selectByIndex(index + 1);
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        String[] displayedTxt = toAccount.getFirstSelectedOption().getAttribute("innerText").split(" ");
        accTrf.setToAccount(displayedTxt[0]);
        accTrf.setCreditCardAccount(displayedTxt[0]);
        accTrf.setToAccountIndex(String.valueOf(index));
        accTrf.setToAccountBalance(displayedTxt[displayedTxt.length - 1].trim());
        accountTransferTransaction.setAccountTransferData(accTrf);
    }

    @Override
    public void verifyStep1Values(String oneTime) throws Exception {
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        waitForElementToPresentAndDisplayed(fromAccountSelectXpath, AutomationData.WAIT_TIME_60S);
        Select fromSelectBox = new Select(findElementBy(fromAccountSelectXpath));
        String displayedTxt = fromSelectBox.getFirstSelectedOption().getText();
        Logger.logComment(String.format("Verifying '%s' Text on Step-1", accTrf.getFromAccount()));
        Assert.assertTrue(displayedTxt.contains(accTrf.getFromAccount()), String.format(
                "'%s' Button Txt is not as expected '%s'", displayedTxt, accTrf.getFromAccount()));
        Logger.logComment(String.format("Verifying '%s' Text on Step-1", accTrf.getFromAccountBalance()));
        Assert.assertTrue(displayedTxt.contains(accTrf.getFromAccountBalance()), String.format(
                "'%s' Button Txt is not as expected '%s'", displayedTxt, accTrf.getFromAccountBalance()));
        waitForElementToPresentAndDisplayed(toAccountSelectXpath, AutomationData.WAIT_TIME_60S);
        Select toSelectBox = new Select(findElementBy(toAccountSelectXpath));
        displayedTxt = toSelectBox.getFirstSelectedOption().getText();
        Logger.logComment(String.format("Verifying '%s' Text on Step-1", accTrf.getToAccount()));
        Assert.assertTrue(displayedTxt.contains(accTrf.getToAccount()), String.format(
                "'%s' Button Txt is not as expected '%s'", displayedTxt, accTrf.getToAccount()));
        Logger.logComment(String.format("Verifying '%s' Text on Step-1", accTrf.getToAccountBalance()));
        Assert.assertTrue(displayedTxt.contains(accTrf.getToAccountBalance()), String.format(
                "'%s' Button Txt is not as expected '%s'", displayedTxt, accTrf.getToAccountBalance()));
        waitForElementToPresentAndDisplayed(amountLabelXpath, AutomationData.WAIT_TIME_60S);
        String amount = replaceNBSP(findElementBy(amountNodeVisibleXpath).getAttribute("value"));
        String expectedAmount = replaceNBSP(common.getCurrencyFormat(new BigDecimal(accTrf.getTransferAmount())));
        Logger.logComment(String.format("Verifying '%s' Text on Step-1", expectedAmount));
        //TODO: Uncomment once BDBN-12362 is fixed
        //Assert.assertEquals(amount, expectedAmount, String.format("'%s' Amount Txt is not as expected '%s'", amount, expectedAmount));
        waitForElementToPresentAndDisplayed(accountTransferToggleGoToOnce, AutomationData.WAIT_TIME_60S);
        if(!oneTime.equals(LocaleWeb.Frequency.oneTime)) {
            Select freqElement = new Select(findElementBy(accountTransferFrequencyXpath));
            displayedTxt = freqElement.getFirstSelectedOption().getText();
        } else {
            WebElement oneTimeElement = findElementBy(accountTransferToggleGoToOnce);
            displayedTxt = oneTimeElement.getText();
        }
        Logger.logComment(String.format("Verifying '%s' Text on Step-1", accTrf.getTransferFrequency()));
        Assert.assertTrue(displayedTxt.contains(accTrf.getTransferFrequency()), String.format(
                "'%s' Frequency Txt is not as expected '%s'", displayedTxt, accTrf.getTransferFrequency()));
        waitForElementToPresentAndDisplayed(transferDatePickerLabelXpath, AutomationData.WAIT_TIME_60S);
        verifyAccountTransferDateOnStep1();
    }

    @Override
    public void verifyEditTakeOverStep1Values() throws Exception {
        waitForElementToPresentAndDisplayed(editAccountTransferPageTitleXpath, AutomationData.WAIT_TIME_60S);
        common.verifyPageTitle(LocaleWeb.AccountTransfers.editATransferStep1PageTitle);
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        Logger.logComment(String.format("Verifying '%s' Text on Step-1", accTrf.getFromAccount()));
        String takeOverContent = takeover.getModalTileOrBodyText(takeOverContentXpath, AutomationData.WAIT_TIME_20S);
        List<String> labels = new ArrayList<>();
        /* Verify the Details Page Static Txt like "FROM/TO/AMOUNT"*/
        labels.add(LocaleWeb.AccountTransfers.fromColHdr);
        labels.add(LocaleWeb.AccountTransfers.toColHdr);
        labels.add(LocaleWeb.AccountTransfers.amtColHdr);
        labels.add(LocaleWeb.AccountTransfers.mandatoryFieldTxt);
        //Read the values passed set from Above step
        //Details Page will not show frequency and Next Transfer date for Once scheduled transfers
        if (accTrf.getTransferFrequency().equalsIgnoreCase(LocaleWeb.Frequency.oneTime)) {
            labels.add(LocaleWeb.AccountTransfers.dateColHdr);
        } else {
            //labels.add(LocaleWeb.AccountTransfers.nextTransferHdr);
            labels.add(LocaleWeb.AccountTransfers.nextTransferHdr);
            labels.add(LocaleWeb.AccountTransfers.howOftenTransferSendLbl);
            //FREQ Check
            Select freqElement = new Select(findElementBy(accountTransferFrequencyXpath));
            String displayedTxt = freqElement.getFirstSelectedOption().getText();
            Logger.logComment(String.format("Verifying '%s' Text on Step-1", accTrf.getTransferFrequency()));
            Assert.assertTrue(displayedTxt.contains(accTrf.getTransferFrequency()), String.format(
                    "'%s' Frequency Txt is not as expected '%s'", displayedTxt, accTrf.getTransferFrequency()));
        }
        for (String label : labels) {
            Assert.assertTrue(takeOverContent.contains(label),
                    String.format("TakeOver content '%s' doesn't contain expected Txt '%s'", takeOverContent, label));
        }
        /* Verify the Details Page Title*/
        String takeOverTitle = takeover.getModalTileOrBodyText(takeOverTitleXpath, AutomationData.WAIT_TIME_20S).trim();
        Assert.assertEquals(takeOverTitle, LocaleWeb.AccountTransfers.editTransferTitle, String.format(
                "Actual Title '%s' does not match the  expected Title '%s'", takeOverTitle, LocaleWeb.AccountTransfers.editTransferTitle));
        /* Verify the Edit Transfer values from the table
         * Next Transfer Date value
         * Amount Value
         * FROM and TO Accounts*/
        //TO Account Check
        common.verifyNonFormattedTxt(takeOverContent, accTrf.getToAccount());
        //FROM Account Check
        common.verifyNonFormattedTxt(takeOverContent, accTrf.getFromAccount());
        //AMOUNT Check
        WebElement amount = takeover.getElementFromModal(amountNodeVisibleXpath);
        String expectedAmount = common.getCurrencyFormat(new BigDecimal(accTrf.getTransferAmount()));
        common.verifyNonFormattedTxt(amount.getAttribute("value"), expectedAmount);
        //Next Transfer Date Check
        waitForElementToPresentAndDisplayed(transferDatePickerLabelXpath, AutomationData.WAIT_TIME_60S);
        verifyAccountTransferDateOnStep1();
        takeover.verifyExitButtonOnStepX(1, takeOverExitButtonXpath, LocaleWeb.TakeoverThreeSteps.cancelButtonText);
        takeover.verifyPrimaryButtonOnStepX(1, takeOverPrimaryButtonXpath, LocaleWeb.AccountTransfers.continueButton, LocaleWeb.AccountTransfers.confirmTransferButton, LocaleWeb.AccountTransfers.allDoneButtonLabel);
    }

    @Override
    public void selectAccountTransferDate(LocalDate sDate, boolean editTransferFlow) throws Exception {
        scrollToElement(transferDatePickerLabelXpath);
        waitForElementToPresentAndDisplayed(accountTransferDatePickerButtonXpath, WAIT_TIME_60S);
        findElementBy(accountTransferDatePickerButtonXpath).click();
        DatePicker dp = new DatePicker(transferDatePickerShortTermXpath, GlobalsWeb.leftArrowShortMedTerm, GlobalsWeb.rightArrowShortMedTerm,
                GlobalsWeb.selectableShortMedDate, GlobalsWeb.selectableShortMedAttribute, GlobalsWeb.datePickerCloseBtn, AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(transferDatePickerShortTermXpath, AutomationData.WAIT_TIME_20S);
        dp.shortMediumSelectDate(sDate);
        findElementBy(transferDatePickerInputXpath).sendKeys(Keys.TAB);
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        accTrf.setTransferDate(sDate);
        accountTransferTransaction.setAccountTransferData(accTrf);
        String datePickerLabel = findElementBy(transferDatePickerLabelXpath).getText();
        if (!accTrf.getTransferFrequency().equals(LocaleWeb.Frequency.oneTime)) {
            if (editTransferFlow) {
                Assert.assertEquals(datePickerLabel.trim(), LocaleWeb.AccountTransfers.nextTransferHdr, String.format("Date Picker label '%s' is not matching expected '%s'"
                        , datePickerLabel, LocaleWeb.AccountTransfers.nextTransferHdr));
            } else {
                Assert.assertEquals(datePickerLabel.trim(), LocaleWeb.AccountTransfers.firstTransferDateLabel, String.format("Date Picker label '%s' is not matching expected '%s'"
                        , datePickerLabel, LocaleWeb.AccountTransfers.firstTransferDateLabel));
            }
        } else {
            Assert.assertEquals(datePickerLabel.trim(), LocaleWeb.AccountTransfers.dateLabel, String.format("Date Picker label '%s' is not matching expected '%s'"
                    , datePickerLabel, LocaleWeb.AccountTransfers.dateLabel));
        }
    }

    @Override
    public void verifyMaxMinSelectableDate() throws Exception {
        waitForElementToPresentAndDisplayed(accountTransferDatePickerButtonXpath, AutomationData.WAIT_TIME_20S);
        scrollToElement(accountTransferDatePickerButtonXpath);
        findElementBy(accountTransferDatePickerButtonXpath).click();
        DatePicker dp = new DatePicker(transferDatePickerShortTermXpath, GlobalsWeb.leftArrowShortMedTerm, GlobalsWeb.rightArrowShortMedTerm,
                GlobalsWeb.selectableShortMedDate, GlobalsWeb.selectableShortMedAttribute, GlobalsWeb.datePickerCloseBtn, AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(transferDatePickerShortTermXpath, AutomationData.WAIT_TIME_20S);
        String earliestDate = dp.lastSelectableLongTermDate("left");
        waitForElementToPresentAndDisplayed(accountTransferDatePickerButtonXpath, AutomationData.WAIT_TIME_20S);
        findElementBy(accountTransferDatePickerButtonXpath).click();
        waitForElementToPresentAndDisplayed(transferDatePickerShortTermXpath, AutomationData.WAIT_TIME_20S);
        String lastDate = dp.lastSelectableLongTermDate("right");
        Calendar c = Calendar.getInstance();
        Date today = c.getTime();
        c.add(Calendar.YEAR, 30);
        Date future = c.getTime();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/dd/yyyy", Locale.CANADA);
        if (LocaleWeb.isFrench()) {
            simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.CANADA_FRENCH);
        }
        String todayDate = simpleDateFormat.format(today);
        String futureDate = simpleDateFormat.format(future);
        Assert.assertEquals(earliestDate, todayDate, String.format("'%s' actual earliest date not matching expected '%s'", earliestDate, todayDate));
        Assert.assertEquals(lastDate, futureDate, String.format("'%s' actual future allowed date not matching expected '%s'", lastDate, futureDate));
    }

    @Override
    public boolean isDetailsPageVerified() throws Exception {
        waitForElementToLoadBy(accountTransferDetailsTitleXpath, AutomationData.WAIT_TIME_20S);
        common.verifyPageTitle(LocaleWeb.AccountTransfers.upcomingTransfersDetailsPageTitle);
        String detailsPageContent = replaceNBSP(findElementBy(accountTransferDetailsPageContentXpath).getAttribute("innerText")).trim();
        List<String> modalLabels = new ArrayList<>();
        /* Verify the Details Page Static Txt like "FROM/TO/AMOUNT"*/
        modalLabels.add(LocaleWeb.AccountTransfers.fromColHdr);
        modalLabels.add(LocaleWeb.AccountTransfers.toColHdr);
        //Details Page will not show frequency and Next Transfer date for Once scheduled transfers
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        if (accTrf.getTransferFrequency().equalsIgnoreCase(LocaleWeb.Frequency.oneTime)) {
            modalLabels.add(LocaleWeb.AccountTransfers.dateColHdr);
        } else {
            modalLabels.add(LocaleWeb.AccountTransfers.nextTransferHdr);
            modalLabels.add(LocaleWeb.AccountTransfers.freqHdr);
            //FREQ Check
            if (!detailsPageContent.contains(accTrf.getTransferFrequency())) {
                Logger.logComment(String.format("Matching Frequency '%s' not found", accTrf.getTransferFrequency()));
                return false;
            } else {
                String expectedFreq = accTrf.getTransferFrequency();
                common.verifyNonFormattedTxt(detailsPageContent, expectedFreq);
                Logger.logComment(String.format("Matching frequency '%s' found, verifying other details", accTrf.getTransferFrequency()));
            }
        }
        for (String label : modalLabels) {
            Assert.assertTrue(detailsPageContent.contains(label), String.format(
                    "Actual Txt '%s' does not contain the expected Txt '%s'", detailsPageContent, label));
        }
        /* Verify the Details Page Title*/
        String modalTitle = findElementBy(accountTransferDetailsTitleXpath).getAttribute("innerText").trim();
        Assert.assertEquals(modalTitle, LocaleWeb.AccountTransfers.upcomingDetailsTitle, String.format(
                "Actual Title '%s' does not match the  expected Title '%s'", modalTitle, LocaleWeb.AccountTransfers.upcomingDetailsTitle));
        /* Verify the Details Page values from the table
         * Next Transfer Date value
         * Amount Value
         * FROM and TO Accounts*/
        //TO Account Check
        String expectedAccountTo = accTrf.getToAccount();
        common.verifyNonFormattedTxt(detailsPageContent, expectedAccountTo);
        //FROM Account Check
        String expectedAccountFrom = accTrf.getFromAccount();
        common.verifyNonFormattedTxt(detailsPageContent, expectedAccountFrom);
        //AMOUNT Check
        String expectedAmount = common.getCurrencyFormat(new BigDecimal(accTrf.getTransferAmount()));
        common.verifyNonFormattedTxt(detailsPageContent, expectedAmount);
        //Next Transfer Date Check
        String expectedNextTransfer = common.getShortDateFormat(common.getDate(accTrf.getTransferDate()));
        common.verifyNonFormattedTxt(detailsPageContent, expectedNextTransfer);
        /* Verify the Details Page Links are present and Enabled
         * Edit Transfer link should be enabled,text verification
         * Cancel Transfer link should be enabled,text verification*/
        WebElement editTransElem = findElementBy(editTransferLinkXpath);
        WebElement cancelTransElem = findElementBy(cancelUpcomingTransferLnkXpath);
        Logger.logComment(String.format("Verifying on %s txt on Details Page", LocaleWeb.AccountTransfers.editLabel));
        Assert.assertEquals(editTransElem.getText().trim(), LocaleWeb.AccountTransfers.editLabel, String.format(
                "Actual Txt '%s' does not match the  expected Txt '%s'", editTransElem.getText().trim(), LocaleWeb.AccountTransfers.editLabel));
        Logger.logComment(String.format("Verifying on %s txt on Details Page", LocaleWeb.AccountTransfers.cancelLabel));
        Assert.assertEquals(cancelTransElem.getText().trim(), LocaleWeb.AccountTransfers.cancelLabel, String.format(
                "Actual Txt '%s' does not match the  expected Txt '%s'", cancelTransElem.getText().trim(), LocaleWeb.AccountTransfers.cancelLabel));
        Assert.assertTrue(editTransElem.isEnabled() && editTransElem.isDisplayed(), "Edit Transfer Link is not displayed or not enabled");
        Assert.assertTrue(cancelTransElem.isEnabled() && cancelTransElem.isDisplayed(), "Cancel Transfer Link is not displayed or not enabled");
        /* Verify the Details Page Links icons
         * Edit Transfer link icon - edit
         * Cancel Transfer icon - trash */
        Logger.logComment(String.format("Verifying on %s icon on Details Page", "edit"));
        Assert.assertEquals(editTransElem.getAttribute("icon"), "edit", String.format(
                "Actual Icon '%s' does not match the  expected Icon '%s'", editTransElem.getAttribute("icon"), "edit"));
        Logger.logComment(String.format("Verifying on %s icon on Details Page", "trash"));
        Assert.assertEquals(cancelTransElem.getAttribute("icon"), "trash", String.format(
                "Actual Icon '%s' does not match the  expected Icon '%s'", cancelTransElem.getAttribute("icon"), "trash"));
        return true;
    }

    @Override
    public void verifyAccountTransferDateOnStep1() throws Exception {
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        String actualTransferDate = findElementBy(transferDatePickerInputXpath).getAttribute("value");
        String expectedDate = common.getFullDateFormat(common.getDate(accTrf.getTransferDate()));
        Logger.logComment(String.format("Verifying '%s' transfer date on Step-1", expectedDate));
        Assert.assertEquals(actualTransferDate, expectedDate, String.format(
                "'%s' Date Txt is not as expected '%s'", actualTransferDate, expectedDate));
    }

    @Override
    public void closeDetailsModal() throws Exception {
        waitForElementToLoadBy(detailsModalXpath, AutomationData.WAIT_TIME_60S);
        Modal detailsModal = new Modal(detailsModalXpath);
        detailsModal.clickOnModalCloseBtn(closeDetailsModalXpath, AutomationData.WAIT_TIME_20S);
    }


    @Override
    public void clickOnCancelTransferLink() throws Exception {
        waitForElementToLoadBy(cancelUpcomingTransferButtonXpath, AutomationData.WAIT_TIME_60S);
        findElementBy(cancelUpcomingTransferButtonXpath).click();
    }

    @Override
    public void verifyHeadsUpTxt() throws Exception {
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(DefaultTimeZone);
        calendar.set(Calendar.MONTH, accTrf.getTransferDate().getMonthValue() - 1);
        calendar.set(Calendar.DATE, calendar.getActualMaximum(Calendar.DATE));
        Date lastDate = calendar.getTime();
        Date transferDate = common.getDate(accTrf.getTransferDate());
        if (DateTimeComparator.getDateOnlyInstance().compare(lastDate, transferDate) == 0) {
            waitForElementToPresentAndDisplayed(headsUpTitleXpath, AutomationData.WAIT_TIME_20S);
            waitForElementToPresentAndDisplayed(headsUpTxtXpath, AutomationData.WAIT_TIME_30S);
            common.verifyTextByContainText(LocaleWeb.AccountTransfers.transferSentLastDayMonthTxt);
        }
    }


    @Override
    public void verifyAccountTransferStep2(boolean editTransferFlow) throws Exception {
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        takeover.isModalOpen(WAIT_TIME_60S);
        takeover.verifyExitButtonOnStepX(2, takeOverExitButtonXpath, LocaleWeb.TakeoverThreeSteps.cancelButtonText);
        takeover.verifyEditButtonOnStepX(2, takeOverEditButtonXpath, LocaleWeb.TakeoverThreeSteps.editButtonText);
        takeover.verifyPrimaryButtonOnStepX(2, takeOverPrimaryButtonXpath, LocaleWeb.AccountTransfers.continueButton, LocaleWeb.AccountTransfers.confirmTransferButton, LocaleWeb.AccountTransfers.allDoneButtonLabel);
        String takeOverTileTxt = takeover.getModalTileOrBodyText(takeOverTitleXpath, AutomationData.WAIT_TIME_20S);
        if (editTransferFlow) {
            common.verifyPageTitle(LocaleWeb.AccountTransfers.editATransferStep2PageTitle);
            Assert.assertEquals(takeOverTileTxt, LocaleWeb.AccountTransfers.editTransferTitle,
                    String.format("'%s' expected Title not matching actual title '%s'", LocaleWeb.AccountTransfers.editTransferTitle, takeOverTileTxt));
        } else {
            common.verifyPageTitle(LocaleWeb.AccountTransfers.makeATransferStep2PageTitle);
            Assert.assertEquals(takeOverTileTxt, LocaleWeb.AccountTransfers.makeATransferTitle,
                    String.format("'%s' expected Title not matching actual title '%s'", LocaleWeb.AccountTransfers.makeATransferTitle, takeOverTileTxt));
        }
        String takeOverContent = replaceNBSP(takeover.getModalTileOrBodyText(takeOverContentXpath, AutomationData.WAIT_TIME_20S));
        String amount = common.getCurrencyFormat(new BigDecimal(accTrf.getTransferAmount()));
        String transferDate = common.getShortDateFormat(common.getDate(accTrf.getTransferDate()));
        common.verifyNonFormattedTxt(takeOverContent, accTrf.getFromAccount());
        common.verifyNonFormattedTxt(takeOverContent, accTrf.getToAccount());
        ArrayList<String> textToVerifyLst = new ArrayList<>();
        textToVerifyLst.add(LocaleWeb.AccountTransfers.transferAmountLabel);
        textToVerifyLst.add(LocaleWeb.AccountTransfers.fromColHdr);
        textToVerifyLst.add(LocaleWeb.AccountTransfers.toColHdr);
        String usdCurrencyLabel;
        if (LocaleWeb.isEnglish()) {
            usdCurrencyLabel = "USD";
        } else {
            usdCurrencyLabel = "US";
        }
        if (accTrf.getTransferCurrency().equalsIgnoreCase("USD")) {
            amount = String.format("%s %s", amount, usdCurrencyLabel);
        }
        textToVerifyLst.add(amount);
        textToVerifyLst.add(transferDate);
        if (accTrf.getTransferEndingValue() == null) {
            textToVerifyLst.add(LocaleWeb.AccountTransfers.dateColHdr);
        } else {
            if (editTransferFlow) {
                textToVerifyLst.add(LocaleWeb.AccountTransfers.nextTransferHdr);
            } else {
                textToVerifyLst.add(LocaleWeb.AccountTransfers.firstTransferLabel);
            }
            textToVerifyLst.add(accTrf.getTransferFrequency());
            textToVerifyLst.add(accTrf.getTransferEndingValue());
            textToVerifyLst.add(accTrf.getTransferEndingLabel());
        }
        for (String txtToVerify : textToVerifyLst) {
            Logger.logComment(String.format("Verifying '%s' Text on Step 2", txtToVerify));
            Assert.assertTrue(takeOverContent.contains(txtToVerify), String.format("'%s' expected text not seen on takeOver content '%s'", txtToVerify, takeOverContent));
        }
    }

    @Override
    public void verifyTodayAccountTransferStep3() throws Exception {
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        waitForElementToPresentAndDisplayed(referenceNumberXpath, AutomationData.WAIT_TIME_20S);
        common.checkImageElementOnScreen(transferSuccessImgXpath);
        common.verifyPageTitle(LocaleWeb.AccountTransfers.makeATransferStep3PageTitle);
        common.checkPrintElementOnScreen(takeOverPrinterIconXpath);
        takeover.verifyPrimaryButtonOnStepX(3, takeOverPrimaryButtonXpath, LocaleWeb.AccountTransfers.continueButton, LocaleWeb.AccountTransfers.confirmTransferButton, LocaleWeb.AccountTransfers.allDoneButtonLabel);
        String takeOverTileTxt = takeover.getModalTileOrBodyText(takeOverTitleXpath, AutomationData.WAIT_TIME_20S);
        Assert.assertEquals(takeOverTileTxt, LocaleWeb.AccountTransfers.makeATransferTitle);
        String takeOverContent = replaceNBSP(takeover.getModalTileOrBodyText(takeOverContentXpath, AutomationData.WAIT_TIME_20S));
        String amount = common.getCurrencyFormat(new BigDecimal(accTrf.getTransferAmount()));
        ArrayList<String> textToVerifyLst = new ArrayList<>();
        textToVerifyLst.add(LocaleWeb.AccountTransfers.accountTransferStep3Txt);
        textToVerifyLst.add(LocaleWeb.AccountTransfers.referenceNumberMsg);
        String confirmationMsg = String.format(LocaleWeb.AccountTransfers.transferConfirmationMsg, amount, accTrf.getFromAccount(), accTrf.getToAccount());
        textToVerifyLst.add(confirmationMsg);
        for (String txtToVerify : textToVerifyLst) {
            Logger.logComment(String.format("Verifying '%s' Text on Step 3", txtToVerify));
            Assert.assertTrue(takeOverContent.contains(txtToVerify), String.format("'%s' expected text not seen on takeOver content '%s'", txtToVerify, takeOverContent));
        }

        String refNumber = findElementBy(referenceNumberXpath).getText().replaceAll("[^0-9]", "");
        Assert.assertTrue(refNumber.length() > 0, String.format("Reference Number cannot be blank: '%s'", findElementBy(referenceNumberXpath).getText()));
        //Reference Number Update
        accTrf.setReferenceNum(refNumber);
        accountTransferTransaction.setAccountTransferData(accTrf);
    }


    @Override
    public void verifyErrorPageAccountTransferStep3(String errorCode, String errorTxt, String errorHdr) throws Exception {
        waitForElementToPresentAndDisplayed(transferErrorImgXpath, AutomationData.WAIT_TIME_60S);
        common.verifyPageTitle(LocaleWeb.AccountTransfers.errorSomethingWentWrongPageTitle);
        String takeOverTileTxt = takeover.getModalTileOrBodyText(errorTakeOverTitleXpath, AutomationData.WAIT_TIME_20S);
        Assert.assertEquals(takeOverTileTxt, LocaleWeb.AccountTransfers.makeATransferTitle,
                String.format("Expected title '%s' is not match actual '%s'", LocaleWeb.AccountTransfers.makeATransferTitle, takeOverTileTxt));
        String takeOverContent = replaceNBSP(takeover.getModalTileOrBodyText(takeOverContentXpath, AutomationData.WAIT_TIME_20S));
        ArrayList<String> textToVerifyLst = new ArrayList<>();
        textToVerifyLst.add(errorHdr);
        textToVerifyLst.add(errorTxt);
        textToVerifyLst.add(errorCode);
        for (String txtToVerify : textToVerifyLst) {
            Logger.logComment(String.format("Verifying '%s' Text on Step 3", txtToVerify));
            Assert.assertTrue(takeOverContent.contains(txtToVerify), String.format("'%s' expected text not seen on takeOver content '%s'", txtToVerify, takeOverContent));
        }
    }

    @Override
    public void verifyErrorPageAndErrorCodeStep2(String errorCode) throws Exception {
        waitForElementToPresentAndDisplayed(errorBannerXpath, WAIT_TIME_60S);
        String errorBannerContent = replaceNBSP(findElementBy(errorBannerXpath).getAttribute("innerText"));
        Pattern pattern = Pattern.compile(LocaleWeb.AccountTransfers.errorTextWontWork);
        boolean stringContainsFnd = pattern.matcher(errorBannerContent).find();
        Logger.logComment(String.format("Verifying '%s' Text on Step 3", LocaleWeb.AccountTransfers.errorTextWontWork));
        Assert.assertTrue(stringContainsFnd, String.format("Expected txt '%s' not found in actual text '%s'", LocaleWeb.AccountTransfers.errorTextWontWork, errorBannerContent));
        pattern = Pattern.compile(LocaleWeb.AccountTransfers.errorTextTransLimit);
        stringContainsFnd = pattern.matcher(errorBannerContent).find();
        Logger.logComment(String.format("Verifying '%s' Text on Step 3", LocaleWeb.AccountTransfers.errorTextTransLimit));
        Assert.assertTrue(stringContainsFnd, String.format("Expected txt '%s' not found in actual text '%s'", LocaleWeb.AccountTransfers.errorTextTransLimit, errorBannerContent));
            if (errorCode.equals("H001")) {
                Logger.logComment(String.format("Verifying '%s' Text on Step 3", BOS_Base.ErrorCodes.TBHUBH001));
                Assert.assertTrue(errorBannerContent.contains(BOS_Base.ErrorCodes.TBHUBH001), String.format("'%s' expected text not seen on takeOver content '%s'", BOS_Base.ErrorCodes.TBHUBH001, errorBannerContent));
                Logger.logComment(String.format("Verifying '%s' Text on Step 3", LocaleWeb.AccountTransfers.amountTooHighErr));
            } else if (errorCode.equals("H002")) {
                Logger.logComment(String.format("Verifying '%s' Text on Step 3", BOS_Base.ErrorCodes.TBHUBH002));
                Assert.assertTrue(errorBannerContent.contains(BOS_Base.ErrorCodes.TBHUBH002), String.format("'%s' expected text not seen on takeOver content '%s'", BOS_Base.ErrorCodes.TBHUBH002, errorBannerContent));
                Logger.logComment(String.format("Verifying '%s' Text on Step 3", LocaleWeb.AccountTransfers.amountTooHighErr));
            }else {
                throw new Exception(String.format("Error Code not handled for Step 2: %s", errorCode));
            }

        }

    @Override
    public void verifyAccountBalanceCardsOnStep3() throws Exception {
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        String takeOverContent = replaceNBSP(takeover.getModalTileOrBodyText(takeOverContentXpath, AutomationData.WAIT_TIME_20S));
        Logger.logComment(String.format("Verifying '%s' Text on Step 3", LocaleWeb.AccountTransfers.newAccountBalanceHdr));
        Logger.logComment("Transferred Amount: " + accTrf.getTransferAmount());
        Assert.assertTrue(takeOverContent.contains(LocaleWeb.AccountTransfers.newAccountBalanceHdr), String.format("'%s' expected text not seen on takeOver content '%s'", LocaleWeb.AccountTransfers.newAccountBalanceHdr, takeOverContent));
        Logger.logComment("Existing FROM Balance: " + accTrf.getFromAccountBalance());
        Logger.logComment("Existing TO Balance: " + accTrf.getToAccountBalance());
        BigDecimal updatedFromBalance = common.parseAmount(accTrf.getFromAccountBalance()).subtract(new BigDecimal(accTrf.getTransferAmount()));
        BigDecimal updatedToBalance = common.parseAmount(accTrf.getToAccountBalance()).add(new BigDecimal(accTrf.getTransferAmount()));
        Logger.logComment("Updated FROM Balance: " + updatedFromBalance);
        Logger.logComment("Updated TO Balance: " + updatedToBalance);
        String fromAccountNumber = accTrf.getFromAccount().replaceAll("[^0-9]", "");
        //Taking the last 4 Characters
        fromAccountNumber = getLast4Characters(fromAccountNumber);
        String toAccountNumber = accTrf.getToAccount().replaceAll("[^0-9]", "");
        //Taking the last 4 Characters
        toAccountNumber = getLast4Characters(toAccountNumber);
        By fromAccountBalanceCard = By.xpath(String.format("//app-inline-takeover//app-account-card-item//span[contains(text(),'%s')]//ancestor::app-account-card-product/div", fromAccountNumber));
        By toAccountBalanceCard = By.xpath(String.format("//app-inline-takeover//app-account-card-item//span[contains(text(),'%s')]//ancestor::app-account-card-product/div", toAccountNumber));
        waitForElementToPresentAndDisplayed(fromAccountBalanceCard, AutomationData.WAIT_TIME_20S);
        waitForElementToPresentAndDisplayed(toAccountBalanceCard, AutomationData.WAIT_TIME_20S);
        String fromCardTxt = replaceNBSP(findElementBy(fromAccountBalanceCard).getAttribute("innerText"));
        String toCardTxt = replaceNBSP(findElementBy(toAccountBalanceCard).getAttribute("innerText"));
        if (!accTrf.getFromAccount().equals(accTrf.getCreditCardAccount())) {
            Logger.logComment(String.format("Verifying '%s' on Account Balance Card on Step 3", common.getCurrencyFormat(updatedFromBalance)));
            Assert.assertTrue(fromCardTxt.contains(common.getCurrencyFormat(updatedFromBalance)), String.format("'%s' expected text not seen on takeOver content '%s'", fromCardTxt, common.getCurrencyFormat(updatedFromBalance)));
        }
        if (!accTrf.getToAccount().equals(accTrf.getCreditCardAccount())) {
            Logger.logComment(String.format("Verifying '%s' on Account Balance Card on Step 3", common.getCurrencyFormat(updatedToBalance)));
            Assert.assertTrue(toCardTxt.contains(common.getCurrencyFormat(updatedToBalance)), String.format("'%s' expected text not seen on takeOver content '%s'", toCardTxt, common.getCurrencyFormat(updatedToBalance)));
        }
        common.verifyNonFormattedTxt(fromCardTxt, accTrf.getFromAccount());
        common.verifyNonFormattedTxt(toCardTxt, accTrf.getToAccount());
    }

    @Override
    public void verifyAccountBalanceCardsFromAPIOnStep3() throws Exception {
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        String takeOverContent = replaceNBSP(takeover.getModalTileOrBodyText(takeOverContentXpath, AutomationData.WAIT_TIME_20S));
        Logger.logComment(String.format("Verifying '%s' Text on Step 3", LocaleWeb.AccountTransfers.newAccountBalanceHdr));
        Assert.assertTrue(takeOverContent.contains(LocaleWeb.AccountTransfers.newAccountBalanceHdr), String.format("'%s' expected text not seen on takeOver content '%s'", LocaleWeb.AccountTransfers.newAccountBalanceHdr, takeOverContent));
        String fromAccountNumber = accTrf.getFromAccount().replaceAll("[^0-9]", "");
        //Taking the last 4 Characters
        fromAccountNumber = getLast4Characters(fromAccountNumber);
        String toAccountNumber = accTrf.getToAccount().replaceAll("[^0-9]", "");
        //Taking the last 4 Characters
        toAccountNumber = getLast4Characters(toAccountNumber);
        By fromAccountBalanceCard = By.xpath(String.format("//app-inline-takeover//app-account-card-item//span[contains(text(),'%s')]//ancestor::app-account-card-product/div", fromAccountNumber));
        By toAccountBalanceCard = By.xpath(String.format("//app-inline-takeover//app-account-card-item//span[contains(text(),'%s')]//ancestor::app-account-card-product/div", toAccountNumber));
        waitForElementToPresentAndDisplayed(fromAccountBalanceCard, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(toAccountBalanceCard, AutomationData.WAIT_TIME_60S);
        String fromCardTxt = replaceNBSP(findElementBy(fromAccountBalanceCard).getAttribute("innerText"));
        String toCardTxt = replaceNBSP(findElementBy(toAccountBalanceCard).getAttribute("innerText"));
        BOS_Authentication.bosVerifyCredentialsAndAuthenticate();
        if (!accTrf.getFromAccount().equals(accTrf.getCreditCardAccount())) {
            String fromAccountBalance = (String) BOS_GetMyAccountSummary.getAccountBalance(AutomationData.ACCT_CATEGORY.BANKACCOUNTS, Integer.parseInt(accTrf.getFromAccountIndex())).get(BOS_Base.Key.accountBalance);
            BigDecimal updatedFromBalance = new BigDecimal(fromAccountBalance);
            Logger.logComment(String.format("Verifying '%s' on FROM Account Balance Card on Step 3", common.getCurrencyFormat(updatedFromBalance)));
            Assert.assertTrue(fromCardTxt.contains(common.getCurrencyFormat(updatedFromBalance)), String.format("'%s' expected text not seen on takeOver content '%s'", fromCardTxt, common.getCurrencyFormat(updatedFromBalance)));
        }
        if (!accTrf.getToAccount().equals(accTrf.getCreditCardAccount())) {
            String toAccountBalance = (String) BOS_GetMyAccountSummary.getAccountBalance(AutomationData.ACCT_CATEGORY.BANKACCOUNTS, Integer.parseInt(accTrf.getToAccountIndex())).get(BOS_Base.Key.accountBalance);
            BigDecimal updatedToBalance = new BigDecimal(toAccountBalance);
            Logger.logComment(String.format("Verifying '%s' on TO Account Balance Card on Step 3", common.getCurrencyFormat(updatedToBalance)));
            Assert.assertTrue(toCardTxt.contains(common.getCurrencyFormat(updatedToBalance)), String.format("'%s' expected text not seen on takeOver content '%s'", toCardTxt, common.getCurrencyFormat(updatedToBalance)));
        }
        common.verifyNonFormattedTxt(fromCardTxt, accTrf.getFromAccount());
        common.verifyNonFormattedTxt(toCardTxt, accTrf.getToAccount());
    }


    @Override
    public void clickOnAccountBalanceCardOnStep3() throws Exception {
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        String fromAccountNumber = accTrf.getFromAccount().replaceAll("[^0-9]", "");
        By fromAccountBalanceCard = By.xpath(String.format("//app-inline-takeover//app-account-card-item//span[contains(text(),'%s')]//ancestor::div[contains(@class,'mercury bmo-card')]", fromAccountNumber));
        waitForElementToPresentAndDisplayed(fromAccountBalanceCard, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(fromAccountBalanceCard);
        bankAccountDetails.waitForBankAccountDetailsScreenToLoad();
        BOS_Authentication.bosVerifyCredentialsAndAuthenticate();
        String fromAccountBalance = (String) BOS_GetMyAccountSummary.getAccountBalance(AutomationData.ACCT_CATEGORY.BANKACCOUNTS, Integer.parseInt(accTrf.getFromAccountIndex())).get(BOS_Base.Key.accountBalance);
        BigDecimal updatedFromBalance = new BigDecimal(fromAccountBalance);
        String expectedAmount = common.getCurrencyFormat(updatedFromBalance);
        Logger.logComment(String.format("Verifying '%s' on FROM Account Balance Card on Step 3", expectedAmount));
        By accountBalanceXpath = By.xpath(String.format(bankAccountDetailsXpath, expectedAmount));
        waitForElementToPresentAndDisplayed(accountBalanceXpath, WAIT_TIME_60S);
    }


    @Override
    public void clickOnTakeOverPrimaryButton() throws Exception {
        takeover.clickOnPrimaryButton(takeOverPrimaryButtonXpath);
    }

    @Override
    public void clickOnTakeOverExit() throws Exception {
        takeover.clickOnExitButton(takeOverExitButtonXpath);
    }

    @Override
    public void clickOnOverlayLeave() throws Exception {
        waitForElementToPresentAndDisplayed(takeoverConfirmCancellationLeaveButtonBy, AutomationData.WAIT_TIME_60S);
        String leaveButtonTxt = findElementBy(takeoverConfirmCancellationLeaveButtonBy).getText().trim();
        Logger.logComment(String.format("Verifying '%s' on Banner", LocaleWeb.AccountTransfers.leaveButton));
        Assert.assertEquals(leaveButtonTxt.toLowerCase(), LocaleWeb.AccountTransfers.leaveButton.toLowerCase(), String.format("'%s' actual button label not matching expected '%s'", leaveButtonTxt, LocaleWeb.AccountTransfers.leaveButton));
        findElementBy(takeoverConfirmCancellationLeaveButtonBy).click();
    }

    @Override
    public void clickOnOverlayStay() throws Exception {
        waitForElementToPresentAndDisplayed(takeoverConfirmCancellationStayButtonBy, AutomationData.WAIT_TIME_60S);
        String stayButtonTxt = findElementBy(takeoverConfirmCancellationStayButtonBy).getText().trim();
        Logger.logComment(String.format("Verifying '%s' on Banner", LocaleWeb.AccountTransfers.stayButton));
        Assert.assertEquals(stayButtonTxt.toLowerCase(), LocaleWeb.AccountTransfers.stayButton.toLowerCase(), String.format("'%s' actual button label not matching expected '%s'", stayButtonTxt, LocaleWeb.AccountTransfers.stayButton));
        findElementBy(takeoverConfirmCancellationStayButtonBy).click();
    }


    @Override
    public void verifyTakeOverDismissBanner() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(takeOverDismissBannerXpath, AutomationData.WAIT_TIME_60S);
        WebElement bannerTitleElem = takeover.getElementChainedByAndTime(takeOverDismissBannerXpath, takeOverBannerHeader, AutomationData.WAIT_TIME_60S);
        String bannerTitle = bannerTitleElem.getText().trim();
        Logger.logComment(String.format("Verifying '%s' on Banner", LocaleWeb.AccountTransfers.exitBannerHdr));
        Assert.assertTrue(bannerTitle.contains(LocaleWeb.AccountTransfers.exitBannerHdr), String.format("'%s' actual title not matching expected '%s'", bannerTitle, LocaleWeb.AccountTransfers.exitBannerHdr));
        String bannerTxt = findElementBy(takeOverDismissBannerXpath).getText().trim();
        Logger.logComment(String.format("Verifying '%s' on Banner", LocaleWeb.AccountTransfers.exitBannerTxt));
        Assert.assertTrue(bannerTxt.contains(LocaleWeb.AccountTransfers.exitBannerTxt), String.format("'%s' actual txt not matching expected '%s'", bannerTxt, LocaleWeb.AccountTransfers.exitBannerTxt));
        waitForElementToPresentAndDisplayed(takeoverConfirmCancellationStayButtonBy, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(takeoverConfirmCancellationLeaveButtonBy, AutomationData.WAIT_TIME_60S);
    }


    @Override
    public void verifyMandatoryDateInLineError() throws Exception {
        ElementInLineErrors dateField = new ElementInLineErrors(accountTransferDatePickerXpath);
        scrollToElement(new ByChained(accountTransferDatePickerXpath, helperTextXpath));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.AccountTransfers.dateMandatoryErr));
        dateField.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyInvalidFormatDateInLineError() throws Exception {
        ElementInLineErrors dateField = new ElementInLineErrors(accountTransferDatePickerXpath);
        scrollToElement(new ByChained(accountTransferDatePickerXpath, helperTextXpath));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.AccountTransfers.invalidDateFormatErr));
        dateField.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyRecurTransferDateCannotBeTodayOrPastError(boolean isEditFlow) throws Exception {
        ElementInLineErrors dateField = new ElementInLineErrors(accountTransferDatePickerXpath);
        scrollToElement(new ByChained(accountTransferDatePickerXpath, helperTextXpath));
        List<String> errorTabText = new ArrayList<>();
        if (isEditFlow) {
            errorTabText.add(LocaleWeb.AccountTransfers.nextTransferDatePastTodayErr);
        } else {
            errorTabText.add(LocaleWeb.AccountTransfers.firstTransferPastTodayErr);
        }
        dateField.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyTransferDateCannotBePastError() throws Exception {
        ElementInLineErrors dateField = new ElementInLineErrors(accountTransferDatePickerXpath);
        scrollToElement(new ByChained(accountTransferDatePickerXpath, helperTextXpath));
        List<String> errorTabText = new ArrayList<>();
        errorTabText.add(LocaleWeb.AccountTransfers.transferDateCannotBePastErr);
        dateField.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        ArrayList<By> inlineErrorBanner= new ArrayList<>();
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerXpath);
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerHeadingXpath);
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerContentXpath);
        inlineErrorBanner.add(inlineErrorPastDateBannerXpath);
        common.verifyErrorBannerWithScrollability(inlineErrorBanner);
        common.verifyElementFocused(transferDatePickerInputXpath);
    }

    @Override
    public void verifyTransferDateAfterEndDateError(boolean isEditFlow) throws Exception {
        ElementInLineErrors dateField = new ElementInLineErrors(accountTransferDatePickerXpath);
        scrollToElement(new ByChained(accountTransferDatePickerXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>();
        errorTabText.add(LocaleWeb.AccountTransfers.firstTransferAfterEndDateErr);
        dateField.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyTransferDateGreaterThan30YearsError() throws Exception {
        ElementInLineErrors dateField = new ElementInLineErrors(accountTransferDatePickerXpath);
        scrollToElement(new ByChained(accountTransferDatePickerXpath, helperTextXpath));
        List<String> errorTabText = new ArrayList<>();
        errorTabText.add(LocaleWeb.AccountTransfers.transferDateGreaterThan30YrsErr);
        dateField.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        ArrayList<By> inlineErrorBanner= new ArrayList<>();
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerXpath);
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerHeadingXpath);
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerContentXpath);
        inlineErrorBanner.add(inlineErrorBGreaterThan30YearsXpath);
        common.verifyErrorBannerWithScrollability(inlineErrorBanner);
        common.verifyElementFocused(toAccountSelectXpath);
    }

    @Override
    public void verifyTransferEndDateGreaterThan30YearsError() throws Exception {
        ElementInLineErrors dateField = new ElementInLineErrors(accountTransferEndDatePickerXpath);
        scrollToElement(new ByChained(accountTransferEndDatePickerXpath, helperTextXpath));
        List<String> errorTabText = new ArrayList<>();
        errorTabText.add(LocaleWeb.AccountTransfers.transferDateGreaterThan30YrsErr);
        dateField.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyInvalidFormatEndDateInLineError() throws Exception {
        ElementInLineErrors dateField = new ElementInLineErrors(accountTransferEndDatePickerXpath);
        scrollToElement(new ByChained(accountTransferEndDatePickerXpath, helperTextXpath));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.AccountTransfers.invalidDateFormatErr));
        dateField.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void clearDateField() throws Exception {
        waitForElementToPresentAndDisplayed(accountTransferDatePickerXpath, AutomationData.WAIT_TIME_20S);
        ElementInLineErrors amountInputBox = new ElementInLineErrors(accountTransferDatePickerXpath);
        amountInputBox.wipeOutText(accountTransferDatePickerInputXpath, AutomationData.WAIT_TIME_20S);
        amountInputBox.sendTab(accountTransferDatePickerInputXpath, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void clearENDDateField() throws Exception {
        waitForElementToPresentAndDisplayed(accountTransferEndDatePickerInputXpath, AutomationData.WAIT_TIME_20S);
        ElementInLineErrors amountInputBox = new ElementInLineErrors(accountTransferEndDatePickerXpath);
        amountInputBox.wipeOutText(accountTransferEndDatePickerInputXpath, AutomationData.WAIT_TIME_20S);
        amountInputBox.sendTab(accountTransferEndDatePickerInputXpath, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void selectNOEndingRadioButton() throws Exception {
        waitForElementToPresentAndDisplayed(noEndingRadioXpath, AutomationData.WAIT_TIME_20S);
        String transferText = findElementBy(endThisTransferByXpath).getAttribute("innerText");
        Assert.assertEquals(transferText, LocaleWeb.AccountTransfers.endThisTransferByLabel);
        findElementBy(noEndingRadioXpath).click();
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        accTrf.setTransferEndingValue(LocaleWeb.AccountTransfers.noEndingLabel);
        accTrf.setTransferEndingLabel(LocaleWeb.AccountTransfers.transferWillEndLabel);
        accountTransferTransaction.setAccountTransferData(accTrf);
    }

    @Override
    public void selectEndDateRadioButton() throws Exception {
        waitForElementToPresentAndDisplayed(endDateRadioXpath, AutomationData.WAIT_TIME_20S);
        findElementBy(endDateRadioXpath).click();
    }

    @Override
    public void selectAccountTransferEndDate(LocalDate sDate) throws Exception {
        waitForElementToPresentAndDisplayed(accountTransferEndDatePickerButtonXpath, AutomationData.WAIT_TIME_20S);
        String transferText = findElementBy(endThisTransferByXpath).getAttribute("innerText");
        Assert.assertEquals(transferText, LocaleWeb.AccountTransfers.endThisTransferByLabel);
        findElementBy(accountTransferEndDatePickerButtonXpath).click();
        waitForElementToPresentAndDisplayed(endDatePickerShortTermXpath, AutomationData.WAIT_TIME_20S);
        DatePicker dp = new DatePicker(endDatePickerShortTermXpath, GlobalsWeb.leftArrowShortMedTerm, GlobalsWeb.rightArrowShortMedTerm,
                GlobalsWeb.selectableShortMedDate, GlobalsWeb.selectableShortMedAttribute, GlobalsWeb.datePickerCloseBtn, AutomationData.WAIT_TIME_5S);
        dp.shortMediumSelectDate(sDate);
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        accTrf.setTransferEndingValue(common.getShortDateFormat(common.getDate(sDate)));
        accTrf.setTransferEndingLabel(LocaleWeb.AccountTransfers.lastTransferLabel);
        accTrf.setTransferEndDate(sDate);
        accountTransferTransaction.setAccountTransferData(accTrf);
        common.verifyTextByContainText(LocaleWeb.AccountTransfers.chooseEndDateLabel);
    }

    @Override
    public void enterAccountTransferEndDate(LocalDate sDate) throws Exception {
        ElementInLineErrors dateField = new ElementInLineErrors(accountTransferEndDatePickerXpath);
        waitForElementToPresentAndDisplayed(accountTransferEndDatePickerInputXpath, AutomationData.WAIT_TIME_20S);
        dateField.sendTextToInput(accountTransferEndDatePickerInputXpath, common.getDateString(sDate), AutomationData.WAIT_TIME_20S);
        dateField.sendTab(accountTransferEndDatePickerInputXpath, WAIT_TIME_60S);
    }

    @Override
    public void selectNumberOfTransferRadioButton() throws Exception {
        waitForElementToPresentAndDisplayed(numberOfTransferRadioXpath, AutomationData.WAIT_TIME_20S);
        findElementBy(numberOfTransferRadioXpath).click();
        common.verifyTextByContainText(LocaleWeb.AccountTransfers.numberTrsfHdr);
    }

    @Override
    public void enterNumberOfTransfers(String numberOfTransfers) throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(maxNumberOfTransfersXpath, maxNumberOfTransfersInputXpath), AutomationData.WAIT_TIME_20S);
        String transferText = findElementBy(endThisTransferByXpath).getAttribute("innerText");
        Assert.assertEquals(transferText, LocaleWeb.AccountTransfers.endThisTransferByLabel);
        ElementInLineErrors fdcTransfers = new ElementInLineErrors(maxNumberOfTransfersXpath);
        Logger.logComment(String.format("Enter '%s' Number of Transfers", numberOfTransfers));
        findElementBy(new ByChained(maxNumberOfTransfersXpath, maxNumberOfTransfersInputXpath)).click();
        findElementBy(new ByChained(maxNumberOfTransfersXpath, maxNumberOfTransfersInputXpath)).clear();
        fdcTransfers.sendTab(maxNumberOfTransfersInputXpath, WAIT_TIME_20S);
        waitForElementToPresentAndDisplayed(new ByChained(maxNumberOfTransfersXpath, maxNumberOfTransfersInputXpath), AutomationData.WAIT_TIME_20S);
        fdcTransfers.wipeOutText(maxNumberOfTransfersInputXpath, WAIT_TIME_60S);
        common.enterValueInNumericTypeInputBox(new ByChained(maxNumberOfTransfersXpath, maxNumberOfTransfersInputXpath),numberOfTransfers);
        //fdcTransfers.sendTextToInput(maxNumberOfTransfersInputXpath, numberOfTransfers, WAIT_TIME_60S);
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        accTrf.setTransferEndingValue(numberOfTransfers);
        accTrf.setTransferEndingLabel(LocaleWeb.AccountTransfers.numberOfTransferLabel);
        accountTransferTransaction.setAccountTransferData(accTrf);
        common.verifyTextByContainText(LocaleWeb.AccountTransfers.maxNumberOfTransferLabel);
    }

    @Override
    public void verifyTakeoverNotOpened() throws Exception {
        takeover.exitInAnyCase(takeoverConfirmCancellationLeaveButtonBy, takeOverExitButtonXpath, takeOverPrimaryButtonXpath);
    }

    @Override
    public void verifyMandatoryEndDateInLineError() throws Exception {
        ElementInLineErrors toDropDown = new ElementInLineErrors(accountTransferEndDatePickerXpath);
        scrollToElement(new ByChained(accountTransferEndDatePickerXpath, helperTextXpath));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.AccountTransfers.endDateMandatoryErr));
        toDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyInvalidEndDateInLineError(boolean isEditFlow) throws Exception {
        ElementInLineErrors endDate = new ElementInLineErrors(accountTransferEndDatePickerXpath);
        scrollToElement(new ByChained(accountTransferEndDatePickerXpath, helperTextXpath));
        List<String> errorTabText = new ArrayList<>();
        errorTabText.add(LocaleWeb.AccountTransfers.endDateAfterFirstTransferErr);
        endDate.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyMandatoryNumberOfTransferInLineError() throws Exception {
        ElementInLineErrors numberOfTransfers = new ElementInLineErrors(maxNumberOfTransfersXpath);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.AccountTransfers.noOfTransferMandatoryErr));
        numberOfTransfers.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        String maxNumberTransferAmount = findElementBy(new ByChained(maxNumberOfTransfersXpath, maxNumberOfTransfersInputXpath)).getAttribute("textContent");
        Assert.assertEquals(maxNumberTransferAmount, "", String.format("'%s' Actual Txt is not matching the Expected '%s'", maxNumberTransferAmount, ""));
    }

    @Override
    public void verifyInvalidNumberOfTransferInLineError() throws Exception {
        ElementInLineErrors toDropDown = new ElementInLineErrors(maxNumberOfTransfersXpath);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.AccountTransfers.noOfTransfersInvalidErr));
        toDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void enterAccountTransferDate(String sDate) throws Exception {
        ElementInLineErrors dateField = new ElementInLineErrors(accountTransferDatePickerXpath);
        waitForElementToPresentAndDisplayed(accountTransferDatePickerInputXpath, AutomationData.WAIT_TIME_20S);
        dateField.wipeOutText(accountTransferDatePickerInputXpath, AutomationData.WAIT_TIME_20S);
        dateField.sendTextToInput(accountTransferDatePickerInputXpath, sDate, AutomationData.WAIT_TIME_20S);
        dateField.sendTab(accountTransferDatePickerInputXpath, WAIT_TIME_60S);
    }

    @Override
    public void enterAlphanumericAccountTransferEndDate() throws Exception {
        ElementInLineErrors endDateField = new ElementInLineErrors(accountTransferEndDatePickerXpath);
        waitForElementToPresentAndDisplayed(accountTransferEndDatePickerInputXpath, AutomationData.WAIT_TIME_20S);
        endDateField.wipeOutText(accountTransferEndDatePickerInputXpath, AutomationData.WAIT_TIME_20S);
        endDateField.sendTextToInput(accountTransferEndDatePickerInputXpath, "ABCDEFGH", AutomationData.WAIT_TIME_20S);
        endDateField.sendTab(accountTransferEndDatePickerInputXpath, WAIT_TIME_60S);
    }

    @Override
    public void verifyMandatoryFirstTransferDateInLineError() throws Exception {
        ElementInLineErrors dateField = new ElementInLineErrors(accountTransferDatePickerXpath);
        scrollToElement(new ByChained(accountTransferDatePickerXpath, helperTextXpath));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.AccountTransfers.dateFirstTransferMandatoryErr));
        dateField.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyRecurringAccountTransferStep3(boolean editTransferFlow) throws Exception {
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        waitForElementToPresentAndDisplayed(referenceNumberXpath, AutomationData.WAIT_TIME_20S);
        common.checkImageElementOnScreen(transferSuccessImgXpath);
        common.checkPrintElementOnScreen(takeOverPrinterIconXpath);
        takeover.verifyPrimaryButtonOnStepX(3, takeOverPrimaryButtonXpath, LocaleWeb.AccountTransfers.continueButton, LocaleWeb.AccountTransfers.confirmTransferButton, LocaleWeb.AccountTransfers.allDoneButtonLabel);
        String takeOverTileTxt = takeover.getModalTileOrBodyText(takeOverTitleXpath, AutomationData.WAIT_TIME_20S);
        ArrayList<String> textToVerifyLst = new ArrayList<>();

        textToVerifyLst.add(LocaleWeb.AccountTransfers.referenceNumberMsg);
        if (editTransferFlow) {
            Assert.assertEquals(takeOverTileTxt, LocaleWeb.AccountTransfers.editTransferTitle);
            textToVerifyLst.add(LocaleWeb.AccountTransfers.accountTransferEditStep3SuccessTxt);
            common.verifyPageTitle(LocaleWeb.AccountTransfers.editATransferStep3PageTitle);
        } else {
            Assert.assertEquals(takeOverTileTxt, LocaleWeb.AccountTransfers.makeATransferTitle);
            common.verifyPageTitle(LocaleWeb.AccountTransfers.makeATransferStep3PageTitle);
            textToVerifyLst.add(LocaleWeb.AccountTransfers.cancelScheduleCTA);
            waitForElementToPresentAndDisplayed(transferLinkButtonXpath, WAIT_TIME_60S);
            textToVerifyLst.add(LocaleWeb.AccountTransfers.accountTransferStep3Txt);
        }
        String takeOverContent = replaceNBSP(takeover.getModalTileOrBodyText(takeOverContentXpath, AutomationData.WAIT_TIME_20S));
        String amount = common.getCurrencyFormat(new BigDecimal(accTrf.getTransferAmount()));
        Date firstTransferDate = common.getDate(accTrf.getTransferDate());
        String confirmationMsg = String.format(LocaleWeb.AccountTransfers.recurringTransferConfirmation, amount,
                accTrf.getTransferFrequency().toLowerCase(), accTrf.getFromAccount(), accTrf.getToAccount(), common.getShortDateFormat(firstTransferDate));
        if (accTrf.getTransferEndingLabel().equals(LocaleWeb.AccountTransfers.lastTransferLabel)) {
            confirmationMsg = String.format(LocaleWeb.AccountTransfers.recurringTransferEditEndDate, amount,
                    accTrf.getTransferFrequency().toLowerCase(), accTrf.getFromAccount(), accTrf.getToAccount(), common.getShortDateFormat(firstTransferDate), accTrf.getTransferEndingValue());
        }
        textToVerifyLst.add(confirmationMsg);
        if (accTrf.getTransferEndingLabel() != null && accTrf.getTransferEndingLabel().equals(LocaleWeb.AccountTransfers.numberOfTransferLabel)) {
            String transferEnding = String.format(LocaleWeb.AccountTransfers.numberOfTransfersTxt, accTrf.getTransferEndingValue());
            textToVerifyLst.add(transferEnding);
        }
        for (String txtToVerify : textToVerifyLst) {
            Logger.logComment(String.format("Verifying '%s' Text on Step 3", txtToVerify));
            Assert.assertTrue(takeOverContent.contains(txtToVerify), String.format("'%s' expected text not seen on takeOver content '%s'", txtToVerify, takeOverContent));
        }

        String refNumber = findElementBy(referenceNumberXpath).getText().replaceAll("[^0-9]", "");
        Assert.assertTrue(refNumber.length() > 0, String.format("Reference Number cannot be blank: '%s'", findElementBy(referenceNumberXpath).getText()));
        //Reference Number Update
        accTrf.setReferenceNum(refNumber);
        accountTransferTransaction.setAccountTransferData(accTrf);
    }

    @Override
    public void verifyOneTimeFutureAccountTransferStep3(boolean editTransferFlow) throws Exception {
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        waitForElementToPresentAndDisplayed(referenceNumberXpath, AutomationData.WAIT_TIME_20S);
        common.checkImageElementOnScreen(transferSuccessImgXpath);
        common.checkPrintElementOnScreen(takeOverPrinterIconXpath);
        takeover.verifyPrimaryButtonOnStepX(3, takeOverPrimaryButtonXpath, LocaleWeb.AccountTransfers.continueButton, LocaleWeb.AccountTransfers.confirmTransferButton, LocaleWeb.AccountTransfers.allDoneButtonLabel);
        String takeOverTileTxt = takeover.getModalTileOrBodyText(takeOverTitleXpath, AutomationData.WAIT_TIME_20S);
        ArrayList<String> textToVerifyLst = new ArrayList<>();
        if (editTransferFlow) {
            Assert.assertEquals(takeOverTileTxt, LocaleWeb.AccountTransfers.editTransferTitle);
            common.verifyPageTitle(LocaleWeb.AccountTransfers.editATransferStep3PageTitle);
            textToVerifyLst.add(LocaleWeb.AccountTransfers.accountTransferEditStep3SuccessTxt);
        } else {
            common.verifyPageTitle(LocaleWeb.AccountTransfers.makeATransferStep3PageTitle);
            Assert.assertEquals(takeOverTileTxt, LocaleWeb.AccountTransfers.makeATransferTitle);
            textToVerifyLst.add(LocaleWeb.AccountTransfers.accountTransferStep3Txt);
        }
        String takeOverContent = replaceNBSP(takeover.getModalTileOrBodyText(takeOverContentXpath, AutomationData.WAIT_TIME_20S));
        String amount = common.getCurrencyFormat(new BigDecimal(accTrf.getTransferAmount()));
        textToVerifyLst.add(LocaleWeb.AccountTransfers.referenceNumberMsg);
        Date firstTransferDate = common.getDate(accTrf.getTransferDate());
        String confirmationMsg = String.format(LocaleWeb.AccountTransfers.oneTimeFutureTransferConfirmation, amount,
                common.getShortDateFormat(firstTransferDate), accTrf.getFromAccount(), accTrf.getToAccount());
        textToVerifyLst.add(confirmationMsg);
        for (String txtToVerify : textToVerifyLst) {
            Logger.logComment(String.format("Verifying '%s' Text on Step 3", txtToVerify));
            Assert.assertTrue(takeOverContent.contains(txtToVerify), String.format("'%s' expected text not seen on takeOver content '%s'", txtToVerify, takeOverContent));
        }
        String refNumber = findElementBy(referenceNumberXpath).getText().replaceAll("[^0-9]", "");
        Assert.assertTrue(refNumber.length() > 0, String.format("Reference Number cannot be blank: '%s'", findElementBy(referenceNumberXpath).getText()));
        //Reference Number Update
        accTrf.setReferenceNum(refNumber);
        accountTransferTransaction.setAccountTransferData(accTrf);
    }

    @Override
    public void verifyTransferEndingOnDetailsPage() throws Exception {
        waitForElementToLoadBy(accountTransferDetailsPageContentXpath, AutomationData.WAIT_TIME_60S);
        String detailsContent = replaceNBSP(findElementBy(accountTransferDetailsPageContentXpath).getAttribute("innerText")).trim();
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        String transferEndingLabel = accTrf.getTransferEndingLabel();
        if (accTrf.getTransferEndingLabel().equals(LocaleWeb.AccountTransfers.lastTransferLabel)) {
            transferEndingLabel = LocaleWeb.AccountTransfers.endDateLabel;
        } else if (accTrf.getTransferEndingLabel().equals(LocaleWeb.AccountTransfers.numberOfTransferLabel)) {
            transferEndingLabel = LocaleWeb.AccountTransfers.numberTrsfHdr;
        }
        Logger.logComment(String.format("Verifying '%s' Text on Details Page", transferEndingLabel));
        Assert.assertTrue(detailsContent.contains(transferEndingLabel), String.format("Actual Text '%s' doesn't contain '%s'", detailsContent, transferEndingLabel));
        Logger.logComment(String.format("Verifying '%s' Text on Details Page", accTrf.getTransferEndingValue()));
        Assert.assertTrue(detailsContent.contains(accTrf.getTransferEndingValue()), String.format("Actual Text '%s' doesn't contain '%s'", detailsContent, accTrf.getTransferEndingValue()));
    }

    @Override
    public void verifyTransferEndingOnEDITStep1() throws Exception {
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        String endingValue = "";
        if (accTrf.getTransferEndingLabel().equals(LocaleWeb.AccountTransfers.lastTransferLabel)) {
            Assert.assertTrue(checkCheckboxCheckedStatus(endDateRadioInputXpath));
            endingValue = findElementBy(accountTransferEndDatePickerInputXpath).getAttribute("value");
            String expectedEndDate = common.getFullDateFormat(common.getDate(accTrf.getTransferEndDate()));
            Assert.assertEquals(endingValue, expectedEndDate,
                    String.format("'%s' Expected Date not matching Actual Date '%s'", expectedEndDate, endingValue));
        } else if (accTrf.getTransferEndingLabel().equals(LocaleWeb.AccountTransfers.numberOfTransferLabel)) {
            Assert.assertTrue(checkCheckboxCheckedStatus(numberOfTransferRadioInputXpath));
            endingValue = findElementBy(new ByChained(maxNumberOfTransfersXpath, maxNumberOfTransfersInputXpath)).getAttribute("value");
            Assert.assertEquals(endingValue, accTrf.getTransferEndingValue(),
                    String.format("'%s' Expected Date not matching Actual Date '%s'", accTrf.getTransferEndingValue(), endingValue));
        } else {
            Assert.assertTrue(checkCheckboxCheckedStatus(noEndingRadioInputXpath));
        }
    }

    @Override
    public void cancelTransferFromBOS() throws Exception {
        AccountTransferTransaction.AccountTransferData act = accountTransferTransaction.getAccountTransferData();
        if (!act.isTransactionCancelled() && act.getReferenceNum() != null) {
            BOS_Authentication.bosVerifyCredentialsAndAuthenticate();
            Logger.logWarning(String.format("'%s' Transaction ID was not cancelled by UI, cancelling using API", act.getReferenceNum()));
            BOS_CancelScheduledTransfer.bosCancelAScheduledTransfers(act.getReferenceNum());
        } else {
            Assert.assertTrue(true, String.format("'%s' Transaction ID was cancelled by UI", act.getReferenceNum()));
            Logger.logComment(String.format("'%s' Transaction ID was cancelled by UI", act.getReferenceNum()));
        }
    }


    @Override
    public void verifyStep2SeeingBelievingOnceMsgBox() throws Exception {
        AccountTransferTransaction.AccountTransferData act = accountTransferTransaction.getAccountTransferData();
        waitForElementToPresentAndDisplayed(seeingBelievingMsgBoxXpath, WAIT_TIME_20S);
        String msgBoxTxt = findElementBy(seeingBelievingMsgBoxXpath).getAttribute("innerText");
        Logger.logComment(String.format("Verifying '%s' Text on Step-2", LocaleWeb.AccountTransfers.seeingBelievingTitle));
        Assert.assertTrue(msgBoxTxt.contains(LocaleWeb.AccountTransfers.seeingBelievingTitle),
                String.format("'%s' expected text not seen in Actual Msg box '%s'", LocaleWeb.AccountTransfers.seeingBelievingTitle, msgBoxTxt));
        String expectedText = LocaleWeb.AccountTransfers.seeingBelievingSameDayTxt;
        if (act.getCreditCardAccount() != null) {
            expectedText = LocaleWeb.AccountTransfers.seeingBelievingCCStep2SameDayTxt;
        }
        Logger.logComment(String.format("Verifying '%s' Text on Step-2", expectedText));
        Assert.assertTrue(msgBoxTxt.contains(expectedText),
                String.format("'%s' expected text not seen in Actual Msg box '%s'", expectedText, msgBoxTxt));
    }

    @Override
    public void verifyStep2SeeingBelievingScheduledMsgBox() throws Exception {
        AccountTransferTransaction.AccountTransferData act = accountTransferTransaction.getAccountTransferData();
        waitForElementToPresentAndDisplayed(seeingBelievingMsgBoxXpath, WAIT_TIME_20S);
        String msgBoxTxt = findElementBy(seeingBelievingMsgBoxXpath).getAttribute("innerText");
        Logger.logComment(String.format("Verifying '%s' Text on Step-2", LocaleWeb.AccountTransfers.seeingBelievingTitle));
        Assert.assertTrue(msgBoxTxt.contains(LocaleWeb.AccountTransfers.seeingBelievingTitle),
                String.format("'%s' expected text not seen in Actual Msg box '%s'", LocaleWeb.AccountTransfers.seeingBelievingTitle, msgBoxTxt));
        String expectedText = LocaleWeb.AccountTransfers.seeingBelievingScheduledTxt;
        if (act.getCreditCardAccount() != null) {
            expectedText = LocaleWeb.AccountTransfers.seeingBelievingCCStep2ScheduledTxt;
        }
        Logger.logComment(String.format("Verifying '%s' Text on Step-2", expectedText));
        Assert.assertTrue(msgBoxTxt.contains(expectedText),
                String.format("'%s' expected text not seen in Actual Msg box '%s'", expectedText,msgBoxTxt));
    }

    @Override
    public void verifyStep3CCTransferMsgBox() throws Exception {
        waitForElementToPresentAndDisplayed(transferScheduledBoxXpath, WAIT_TIME_20S);
        String msgBoxTxt = findElementBy(transferScheduledBoxXpath).getAttribute("innerText");
        Logger.logComment(String.format("Verifying '%s' Text on Step-3", LocaleWeb.AccountTransfers.transferScheduledTitle));
        Assert.assertTrue(msgBoxTxt.contains(LocaleWeb.AccountTransfers.transferScheduledTitle),
                String.format("'%s' expected text not seen in Actual Msg box '%s'", LocaleWeb.AccountTransfers.transferScheduledTitle, msgBoxTxt));
        Logger.logComment(String.format("Verifying '%s' Text on Step-3", LocaleWeb.AccountTransfers.transferTakesBusinessDaysTxt));
        Assert.assertTrue(msgBoxTxt.contains(LocaleWeb.AccountTransfers.transferTakesBusinessDaysTxt),
                String.format("'%s' expected text not seen in Actual Msg box '%s'", LocaleWeb.AccountTransfers.transferTakesBusinessDaysTxt, msgBoxTxt));
    }

    @Override
    public void verifyStep1ExchangeBox() throws Exception {
        waitForElementToPresentAndDisplayed(step1ExchangeMsgBoxXpath, WAIT_TIME_20S);
        String msgBoxTxt = findElementBy(step1ExchangeMsgBoxXpath).getAttribute("innerText");
        Logger.logComment(String.format("Verifying '%s' Text on Step-1", LocaleWeb.AccountTransfers.exchangeMsgTitle));
        Assert.assertTrue(msgBoxTxt.contains(LocaleWeb.AccountTransfers.exchangeMsgTitle),
                String.format("'%s' expected text not seen in Actual Msg box '%s'", LocaleWeb.AccountTransfers.exchangeMsgTitle, msgBoxTxt));
        Logger.logComment(String.format("Verifying '%s' Text on Step-1", LocaleWeb.AccountTransfers.exchangeMsgTxt));
        Assert.assertTrue(msgBoxTxt.contains(LocaleWeb.AccountTransfers.exchangeMsgTxt),
                String.format("'%s' expected text not seen in Actual Msg box '%s'", LocaleWeb.AccountTransfers.exchangeMsgTxt, msgBoxTxt));
    }

    @Override
    public void verifyStep2ExchangeBox() throws Exception {
        waitForElementToPresentAndDisplayed(step2ExchangeMsgBoxXpath, WAIT_TIME_20S);
        String msgBoxTxt = findElementBy(step2ExchangeMsgBoxXpath).getAttribute("innerText");
        Logger.logComment(String.format("Verifying '%s' Text on Step-1", LocaleWeb.AccountTransfers.exchangeMsgTitle));
        Assert.assertTrue(msgBoxTxt.contains(LocaleWeb.AccountTransfers.exchangeMsgTitle),
                String.format("'%s' expected text not seen in Actual Msg box '%s'", LocaleWeb.AccountTransfers.exchangeMsgTitle, msgBoxTxt));
        Logger.logComment(String.format("Verifying '%s' Text on Step-1", LocaleWeb.AccountTransfers.exchangeMsgTxt));
        Assert.assertTrue(msgBoxTxt.contains(LocaleWeb.AccountTransfers.exchangeMsgTxt),
                String.format("'%s' expected text not seen in Actual Msg box '%s'", LocaleWeb.AccountTransfers.exchangeMsgTxt, msgBoxTxt));
    }

    @Override
    public void verifyStep3ExchangeBox() throws Exception {
        waitForElementToPresentAndDisplayed(step3ExchangeMsgBoxXpath, WAIT_TIME_20S);
        String msgBoxTxt = findElementBy(step3ExchangeMsgBoxXpath).getAttribute("innerText");
        Logger.logComment(String.format("Verifying '%s' Text on Step-1", LocaleWeb.AccountTransfers.exchangeMsgTitle));
        Assert.assertTrue(msgBoxTxt.contains(LocaleWeb.AccountTransfers.exchangeMsgTitle),
                String.format("'%s' expected text not seen in Actual Msg box '%s'", LocaleWeb.AccountTransfers.exchangeMsgTitle, msgBoxTxt));
        Logger.logComment(String.format("Verifying '%s' Text on Step-1", LocaleWeb.AccountTransfers.exchangeMsgTxt));
        Assert.assertTrue(msgBoxTxt.contains(LocaleWeb.AccountTransfers.exchangeMsgTxt),
                String.format("'%s' expected text not seen in Actual Msg box '%s'", LocaleWeb.AccountTransfers.exchangeMsgTxt, msgBoxTxt));
    }

    @Override
    public void verifyStep3MoneyReadyBox() throws Exception {
        waitForElementToPresentAndDisplayed(step3MoneyReadyToUseMsgBoxXpath, WAIT_TIME_20S);
        String msgBoxTxt = findElementBy(step3MoneyReadyToUseMsgBoxXpath).getAttribute("innerText");
        Logger.logComment(String.format("Verifying '%s' Text on Step-1", LocaleWeb.AccountTransfers.moneyReadyToUseTitle));
        Assert.assertTrue(msgBoxTxt.contains(LocaleWeb.AccountTransfers.moneyReadyToUseTitle),
                String.format("'%s' expected text not seen in Actual Msg box '%s'", LocaleWeb.AccountTransfers.moneyReadyToUseTitle, msgBoxTxt));
        Logger.logComment(String.format("Verifying '%s' Text on Step-1", LocaleWeb.AccountTransfers.moneyReadyToUseTxt));
        Assert.assertTrue(msgBoxTxt.contains(LocaleWeb.AccountTransfers.moneyReadyToUseTxt),
                String.format("'%s' expected text not seen in Actual Msg box '%s'", LocaleWeb.AccountTransfers.moneyReadyToUseTxt, msgBoxTxt));
    }

    @Override
    public void verifyStep2OverLimitBox() throws Exception {
        waitForElementToPresentAndDisplayed(step2OverLimitMsgBoxXpath, WAIT_TIME_20S);
        String msgBoxTxt = findElementBy(step2OverLimitMsgBoxXpath).getAttribute("innerText");
        Logger.logComment(String.format("Verifying '%s' Text on Step-1", LocaleWeb.AccountTransfers.overLimitTitle));
        Assert.assertTrue(msgBoxTxt.contains(LocaleWeb.AccountTransfers.overLimitTitle),
                String.format("'%s' expected text not seen in Actual Msg box '%s'", LocaleWeb.AccountTransfers.overLimitTitle, msgBoxTxt));
        Logger.logComment(String.format("Verifying '%s' Text on Step-1", LocaleWeb.AccountTransfers.overLimitTxt));
        Assert.assertTrue(msgBoxTxt.contains(LocaleWeb.AccountTransfers.overLimitTxt),
                String.format("'%s' expected text not seen in Actual Msg box '%s'", LocaleWeb.AccountTransfers.overLimitTxt, msgBoxTxt));
    }

    @Override
    public void verifyCrossCurrencyDropDown() throws Exception {
        waitForElementToPresentAndDisplayed(currencySelectXpath, WAIT_TIME_20S);
        Select currencySelectBox = new Select(findElementBy(currencySelectXpath));
        String displayedTxt = currencySelectBox.getFirstSelectedOption().getText().trim();
        Assert.assertEquals(displayedTxt, LocaleWeb.AccountTransfers.selectCurrency, String.format(
                "'%s' Currency Selected Txt is not as expected '%s'", displayedTxt, LocaleWeb.AccountTransfers.selectCurrency));
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar calendar = Calendar.getInstance();
        LocalDate today = common.getLocalDate(calendar.getTime());
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        accTrf.setTransferDate(today);
        accountTransferTransaction.setAccountTransferData(accTrf);
    }

    @Override
    public void selectUSDInCurrencyDropDown() throws Exception {
        waitForElementToPresentAndDisplayed(currencySelectXpath, WAIT_TIME_20S);
        Select currencySelectBox = new Select(findElementBy(currencySelectXpath));
        currencySelectBox.selectByValue("USD");
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        accTrf.setTransferCurrency("USD");
        accountTransferTransaction.setAccountTransferData(accTrf);
    }

    @Override
    public void selectCADInCurrencyDropDown() throws Exception {
        waitForElementToPresentAndDisplayed(currencySelectXpath, WAIT_TIME_20S);
        Select currencySelectBox = new Select(findElementBy(currencySelectXpath));
        currencySelectBox.selectByValue("CAD");
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        accTrf.setTransferCurrency("CAD");
        accountTransferTransaction.setAccountTransferData(accTrf);
    }

    @Override
    public void verifyNewAmountNewRateAlertOnStep1() throws Exception {
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        HashMap<String, Object> exchangeResp = BOS_ExchangeRate.bosExchangeRateValuesMap();
        ArrayList<Object> warnings = (ArrayList<Object>) exchangeResp.get(BOS_Base.Key.warnings);
        boolean convertedAmountWarning = false;
        boolean employeeRate = false;
        if (warnings != null) {
            for (int i = 0; i < warnings.size(); i++) {
                HashMap warningObject = (HashMap) warnings.get(i);
                String warningCode = (String) warningObject.get(BOS_Base.Key.code);
                if (warningCode.contains(BOS_Base.ErrorCodes.CCXHUB00535) ||
                        warningCode.contains(BOS_Base.ErrorCodes.CCXHUB00534) ||
                        warningCode.contains(BOS_Base.ErrorCodes.CCXHUB00533)) {
                    convertedAmountWarning = true;
                    break;
                }
                if (warningCode.contains(BOS_Base.ErrorCodes.CCXHUB00540)) {
                    employeeRate = true;
                    break;
                }
            }
        }
        if (convertedAmountWarning) {
            waitForElementToPresentAndDisplayed(amountChangeNotificationBanner, AutomationData.WAIT_TIME_60S);
            String bannerTxt = findElementBy(amountChangeNotificationBanner).getText();
            Assert.assertTrue(bannerTxt.contains(LocaleWeb.AccountTransfers.somethingChanged), String.format("'%s' expected txt not seen on Banner '%s'", LocaleWeb.AccountTransfers.somethingChanged, bannerTxt));
            Assert.assertTrue(bannerTxt.contains(LocaleWeb.AccountTransfers.checkExchangeMsg), String.format("'%s' expected txt not seen on Banner '%s'", LocaleWeb.AccountTransfers.checkExchangeMsg, bannerTxt));
            accTrf.setTransferAmount((String) exchangeResp.get(BOS_Base.Key.convertedAmount));
            accountTransferTransaction.setAccountTransferData(accTrf);
        }
        if (employeeRate) {
            Logger.logComment("Verifying Employee Rate Notification Banner");
            waitForElementToLoadBy(employeeRateNotificationBanner, WAIT_TIME_30S);
            waitForElementToLoadBy(employeeRateNotificationBannerTxt, WAIT_TIME_30S);
            if (exchangeResp.containsKey(BOS_Base.Key.convertedAmount) == true) accTrf.setTransferAmount((String) exchangeResp.get(BOS_Base.Key.convertedAmount));
            accountTransferTransaction.setAccountTransferData(accTrf);
        }
    }

    @Override
    public void verifyEstAmountAndExchangeRateStep1() throws Exception {
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        BOS_ExchangeRate.bosExchangeRate(accTrf.getFromAccountIndex(), accTrf.getToAccountIndex(), accTrf.getTransferAmount(), accTrf.getTransferCurrency());
        HashMap<String, Object> exchangeResp = BOS_ExchangeRate.bosExchangeRateValuesMap();
        String estimatedMsg = String.format(LocaleWeb.AccountTransfers.estimatedAmountMsg, "USD");
        if (LocaleWeb.isFrench()) {
            estimatedMsg = String.format(LocaleWeb.AccountTransfers.estimatedAmountMsg, "US");
        }
        if (accTrf.getTransferCurrency().equalsIgnoreCase("USD") && LocaleWeb.isEnglish())
            estimatedMsg = String.format(LocaleWeb.AccountTransfers.estimatedAmountMsg, "CAD");
        else if ((accTrf.getTransferCurrency().equalsIgnoreCase("USD") && LocaleWeb.isFrench()))
            estimatedMsg = String.format(LocaleWeb.AccountTransfers.estimatedAmountMsg, "CA");
        waitForElementToPresentAndDisplayed(exchangeRateXpath, AutomationData.WAIT_TIME_60S);
        Logger.logComment(String.format("Verifying msg '%s'", estimatedMsg));
        common.verifyTextByContainText(estimatedMsg);
        String expAmount = common.currencyFormatter(common.parseAmount((String) exchangeResp.get(BOS_Base.Key.amount), Locale.CANADA));
        Logger.logComment(String.format("Verifying msg '%s'", expAmount));
        common.verifyTextByContainText(replaceNBSP(expAmount));
        common.verifyTextByContainText(LocaleWeb.AccountTransfers.exchangeRateMsg);
        //API response is always in Decimal format
        BigDecimal currencyAmt = common.parseAmount((String) exchangeResp.get(BOS_Base.Key.rate), Locale.CANADA);
        //Exchange Rate will always 4 Digits
        String expExchangeRate;
        if (LocaleWeb.isEnglish()) {
            expExchangeRate = replaceNBSP(common.currencyFormatterFixedDecimalDigits(currencyAmt, Locale.CANADA, 4));
        } else {
            expExchangeRate = replaceNBSP(common.currencyFormatterFixedDecimalDigits(currencyAmt, Locale.CANADA_FRENCH, 4));
        }
        String exchangeRateVal = String.format(LocaleWeb.AccountTransfers.exchangeRateVal, expExchangeRate);
        common.verifyTextByContainText(exchangeRateVal);
    }

    @Override
    public void verifyEstAmountAndExchangeRateOnTakeOver() throws Exception {
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        HashMap<String, Object> exchangeResp = BOS_ExchangeRate.bosExchangeRateValuesMap();
        String estimatedMsg = String.format(LocaleWeb.AccountTransfers.estimatedAmountMsg, "USD");
        if (LocaleWeb.isFrench()) {
            estimatedMsg = String.format(LocaleWeb.AccountTransfers.estimatedAmountMsg, "US");
        }
        if (accTrf.getTransferCurrency().equalsIgnoreCase("USD") && LocaleWeb.isEnglish())
            estimatedMsg = String.format(LocaleWeb.AccountTransfers.estimatedAmountMsg, "CAD");
        else if ((accTrf.getTransferCurrency().equalsIgnoreCase("USD") && LocaleWeb.isFrench()))
            estimatedMsg = String.format(LocaleWeb.AccountTransfers.estimatedAmountMsg, "CA");
        String takeOverContent = replaceNBSP(takeover.getModalTileOrBodyText(takeOverContentXpath, AutomationData.WAIT_TIME_20S));
        String expAmount = replaceNBSP(common.currencyFormatter(common.parseAmount((String) exchangeResp.get(BOS_Base.Key.amount), Locale.CANADA)));
        //API response is always in Decimal format
        BigDecimal currencyAmt = common.parseAmount((String) exchangeResp.get(BOS_Base.Key.rate), Locale.CANADA);
        //Exchange Rate will always 4 Digits
        String expExchangeRate;
        if (LocaleWeb.isEnglish()) {
            expExchangeRate = replaceNBSP(common.currencyFormatterFixedDecimalDigits(currencyAmt, Locale.CANADA, 4));
        } else {
            expExchangeRate = replaceNBSP(common.currencyFormatterFixedDecimalDigits(currencyAmt, Locale.CANADA_FRENCH, 4));
        }
        String exchangeRateVal = String.format(LocaleWeb.AccountTransfers.exchangeRateVal, expExchangeRate);
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.AccountTransfers.exchangeRateMsg);
        takeOverLabel.add(estimatedMsg);
        takeOverLabel.add(expAmount);
        takeOverLabel.add(exchangeRateVal);
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(takeOverContent.contains(label),
                    String.format("'%s' expected label not seen in actual content '%s'", label, takeOverContent));
        });
    }

    @Override
    public void verifyStep2TransferBackMsg() throws Exception {
        waitForElementToPresentAndDisplayed(step2TransferBackMsgBoxXpath, WAIT_TIME_20S);
        String msgBoxTxt = findElementBy(step2TransferBackMsgBoxXpath).getAttribute("innerText");
        Logger.logComment(String.format("Verifying '%s' Text on Step-2", LocaleWeb.AccountTransfers.headsUpTitle));
        Assert.assertTrue(msgBoxTxt.contains(LocaleWeb.AccountTransfers.headsUpTitle), String.format("Expected Txt '%s' not seen on Msg Box Step 2 '%s'", LocaleWeb.AccountTransfers.headsUpTitle, msgBoxTxt));
        Logger.logComment(String.format("Verifying '%s' Text on Step-2", LocaleWeb.AccountTransfers.transferBackMsg));
        Assert.assertTrue(msgBoxTxt.contains(LocaleWeb.AccountTransfers.transferBackMsg), String.format("Expected Txt '%s' not seen on Msg Box Step 2 '%s'", LocaleWeb.AccountTransfers.transferBackMsg, msgBoxTxt));
    }

    @Override
    public void clickOnEditTransfer() throws Exception {
        takeover.clickOnEditButton(takeOverEditButtonXpath);
    }


    @Override
    public void verifyCrossCurrencyAccountTransferStep3() throws Exception {
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        waitForElementToPresentAndDisplayed(referenceNumberXpath, AutomationData.WAIT_TIME_60S);
        //Printer and Image Check are Mobile/Web Specific
        common.checkImageElementOnScreen(transferSuccessImgXpath);
        common.checkPrintElementOnScreen(takeOverPrinterIconXpath);
        takeover.verifyPrimaryButtonOnStepX(3, takeOverPrimaryButtonXpath, LocaleWeb.AccountTransfers.continueButton, LocaleWeb.AccountTransfers.confirmTransferButton, LocaleWeb.AccountTransfers.allDoneButtonLabel);
        String takeOverTileTxt = takeover.getModalTileOrBodyText(takeOverTitleXpath, AutomationData.WAIT_TIME_20S);
        String takeOverContent = replaceNBSP(takeover.getModalTileOrBodyText(takeOverContentXpath, AutomationData.WAIT_TIME_20S));
        Assert.assertEquals(takeOverTileTxt, LocaleWeb.AccountTransfers.makeATransferTitle);
        common.verifyPageTitle(LocaleWeb.AccountTransfers.makeATransferStep3PageTitle);
        String amount = common.getCurrencyFormat(new BigDecimal(accTrf.getTransferAmount()));
        String transferDate = common.getShortDateFormat(common.getDate(accTrf.getTransferDate()));
        ArrayList<String> textToVerifyLst = new ArrayList<>();
        textToVerifyLst.add(LocaleWeb.AccountTransfers.amtColHdr);
        textToVerifyLst.add(LocaleWeb.AccountTransfers.fromColHdr);
        textToVerifyLst.add(LocaleWeb.AccountTransfers.toColHdr);
        textToVerifyLst.add(LocaleWeb.AccountTransfers.accountTransferStep3Txt);
        textToVerifyLst.add(LocaleWeb.AccountTransfers.referenceNumberMsg);
        String usdCurrencyLabel;
        if (LocaleWeb.isEnglish()) {
            usdCurrencyLabel = "USD";
        } else {
            usdCurrencyLabel = "US";
        }
        if (accTrf.getTransferCurrency().equalsIgnoreCase("USD")) {
            amount = String.format("%s %s", amount, usdCurrencyLabel);
        }
        textToVerifyLst.add(amount);
        textToVerifyLst.add(accTrf.getFromAccount());
        textToVerifyLst.add(accTrf.getToAccount());
        textToVerifyLst.add(transferDate);
        textToVerifyLst.add(LocaleWeb.AccountTransfers.dateColHdr);
        for (String txtToVerify : textToVerifyLst) {
            Logger.logComment(String.format("Verifying '%s' Text on Step 3", txtToVerify));
            Assert.assertTrue(takeOverContent.contains(txtToVerify), String.format("'%s' expected text not seen on takeOver content '%s'", txtToVerify, takeOverContent));
        }
        //Reference Number not generated
        String refNumber = findElementBy(referenceNumberXpath).getText().replaceAll("[^0-9]", "");
        Assert.assertTrue(refNumber.length() > 0, String.format("Reference Number cannot be blank: '%s'", findElementBy(referenceNumberXpath).getText()));
        //Reference Number Update
        accTrf.setReferenceNum(refNumber);
        accountTransferTransaction.setAccountTransferData(accTrf);
    }

    @Override
    public void clickOnEditTransferLinkDetailsPage() throws Exception {
        waitForElementToLoadBy(editTransferButtonXpath, AutomationData.WAIT_TIME_60S);
        findElementBy(editTransferButtonXpath).click();
    }


    @Override
    public void clickOnBackToTransferActivity() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(backToTransferActivityLinkXpath, WAIT_TIME_60S);
        findElementBy(backToTransferActivityLinkXpath).click();
    }

    @Override
    public void verifySameDayOverLimitStep3() throws Exception {
        AccountTransferTransaction.AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        waitForElementToPresentAndDisplayed(referenceNumberXpath, AutomationData.WAIT_TIME_20S);
        common.checkImageElementOnScreen(transferSuccessImgXpath);
        common.checkPrintElementOnScreen(takeOverPrinterIconXpath);
        takeover.verifyPrimaryButtonOnStepX(3, takeOverPrimaryButtonXpath, LocaleWeb.AccountTransfers.continueButton, LocaleWeb.AccountTransfers.confirmTransferButton, LocaleWeb.AccountTransfers.allDoneButtonLabel);
        String takeOverTileTxt = takeover.getModalTileOrBodyText(takeOverTitleXpath, AutomationData.WAIT_TIME_20S);
        Assert.assertEquals(takeOverTileTxt, LocaleWeb.AccountTransfers.makeATransferTitle);
        common.verifyPageTitle(LocaleWeb.AccountTransfers.makeATransferStep3PageTitle);
        String takeOverContent = replaceNBSP(takeover.getModalTileOrBodyText(takeOverContentXpath, AutomationData.WAIT_TIME_20S));
        ArrayList<String> textToVerifyLst = new ArrayList<>();
        textToVerifyLst.add(LocaleWeb.AccountTransfers.referenceNumberMsg);
        textToVerifyLst.add(LocaleWeb.AccountTransfers.leaveItWithUsTxt);
        textToVerifyLst.add(LocaleWeb.AccountTransfers.overLimitStep3Txt);
        textToVerifyLst.add(LocaleWeb.AccountTransfers.overLimitStep3Txt2);
        textToVerifyLst.add(LocaleWeb.AccountTransfers.fromColHdr);
        textToVerifyLst.add(LocaleWeb.AccountTransfers.toColHdr);
        textToVerifyLst.add(LocaleWeb.AccountTransfers.dateColHdr);
        textToVerifyLst.add(accTrf.getFromAccount());
        textToVerifyLst.add(accTrf.getToAccount());
        textToVerifyLst.add(common.getShortDateFormat(common.getDate(accTrf.getTransferDate())));
        for (String txtToVerify : textToVerifyLst) {
            Logger.logComment(String.format("Verifying '%s' Text on Step 3", txtToVerify));
            Assert.assertTrue(takeOverContent.contains(txtToVerify), String.format("'%s' expected text not seen on takeOver content '%s'", txtToVerify, takeOverContent));
        }
        String refNumber = findElementBy(referenceNumberXpath).getText().replaceAll("[^0-9]", "");
        Assert.assertTrue(refNumber.length() > 0, String.format("Reference Number cannot be blank: '%s'", findElementBy(referenceNumberXpath).getText()));
        //Reference Number Update
        accTrf.setReferenceNum(refNumber);
        accountTransferTransaction.setAccountTransferData(accTrf);
    }

    @Override
    public void verifyMoreThanUSDAmountLimitErrorBanner() throws Exception {
        waitForElementToPresentAndDisplayed(step1ErrorBannerXpath, WAIT_TIME_60S);
        WebElement banner = findElementBy(step1ErrorBannerXpath);
        String bannerTxt = banner.getAttribute("innerText").trim();
        Logger.logComment(String.format("Error Banner txt '%s'", bannerTxt));
        Pattern pattern = Pattern.compile(LocaleWeb.AccountTransfers.overUSDAmountLimitError);
        boolean stringContainsFnd = pattern.matcher(bannerTxt).find();
        Assert.assertTrue(stringContainsFnd, String.format(
                "Expected txt '%s' not found in actual text '%s'", LocaleWeb.AccountTransfers.overUSDAmountLimitError, bannerTxt));
        Assert.assertTrue(bannerTxt.contains(BOS_Base.ErrorCodes.CCXHUB00531), String.format(
                "Expected txt '%s' not found in actual text '%s'", BOS_Base.ErrorCodes.CCXHUB00531, bannerTxt));
    }

    @Override
    public void verifyMoreThanExchangeUSDLimitErrorBanner() throws Exception {
        waitForElementToPresentAndDisplayed(step1ErrorBannerXpath, WAIT_TIME_60S);
        WebElement banner = findElementBy(step1ErrorBannerXpath);
        String bannerTxt = banner.getAttribute("innerText").trim();
        Logger.logComment(String.format("Error Banner txt '%s'", bannerTxt));
        Pattern pattern = Pattern.compile(LocaleWeb.AccountTransfers.overUSDExchangeLimitError);
        boolean stringContainsFnd = pattern.matcher(bannerTxt).find();
        Assert.assertTrue(stringContainsFnd, String.format(
                "Expected txt '%s' not found in actual text '%s'", LocaleWeb.AccountTransfers.overUSDExchangeLimitError, bannerTxt));
        Assert.assertTrue(bannerTxt.contains(BOS_Base.ErrorCodes.CCXHUB00532), String.format(
                "Expected txt '%s' not found in actual text '%s'", BOS_Base.ErrorCodes.CCXHUB00532, bannerTxt));
    }

    @Override
    public void clickOnBackToAccountTransfers() throws Exception {
        waitForElementToPresentAndDisplayed(backToAccountTransfersLinkXpath, WAIT_TIME_60S);
        common.scrollAndClickElement(backToAccountTransfersLinkXpath);
    }

    @Override
    public void verifyCrossCurrencyAmountInLineError() throws Exception {
        ElementInLineErrors amountInputBox = new ElementInLineErrors(amountXpath);
        scrollToElement(new ByChained(amountXpath, helperTextXpath));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.AccountTransfers.crossCurrencyAmountInlineError));
        amountInputBox.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    /**
     * Verify the content on Account Transfers page when card has ineligible accounts
     * @throws Exception
     */
    @Override
    public void verifySBNoEligibleAccountTransfersPage() throws Exception {
        Logger.logAction("Verifying content on Small Business Account Transfer when accounts are ineligible");
        makeATransfer.waitForAccountTransfersToLoad();
        waitForAnElementPresenceToBeLocatedBy(noAccountTransfersContentXpath, AutomationData.WAIT_TIME_60S);
        scrollToElement(noAccountTransfersContentXpath);
        String noAccountsTxt = findElementBy(noAccountTransfersContentXpath).getAttribute("innerText");
        Assert.assertTrue(noAccountsTxt.contains(LocaleWeb.AccountTransfers.sbNoEligibleAccountsHeaderTxt), String.format(
                "'%s' Button Txt is not as expected '%s'", noAccountsTxt, LocaleWeb.AccountTransfers.sbNoEligibleAccountsHeaderTxt));
        String transferText = findElementBy(transferTextXpath).getAttribute("innerText");
        Assert.assertEquals(transferText.trim().toLowerCase(),LocaleWeb.AccountTransfers.sbNoEligibleAccountsBodyTxt.toLowerCase(), String.format(
                "'%s' Transfer Txt is not as expected '%s'",transferText, LocaleWeb.AccountTransfers.sbNoEligibleAccountsBodyTxt));
    }

    /**
     * Verify and click Open a Bank Account
     * @throws Exception
     */
    @Override
    public void verifyAndClickOpenNewBankAccountLinkAccountTransfersPage()throws Exception{
        Logger.logAction("Verifying Open an Account link and navigation");
        waitForAnElementPresenceToBeLocatedBy(openNewAccountButtonXpath,AutomationData.WAIT_TIME_5S);
        accountSummary.verifyTextByLocatorAndExpectedText(openNewAccountButtonXpath,LocaleWeb.AccountTransfers.openNewAcctTxt);
        clickElementBy(openNewAccountButtonXpath,AutomationData.WAIT_TIME_5S);
        verifyLinkOnNewWindow(LocaleWeb.AccountTransfers.openAnAccountLink);
    }

    @Override
    public void verifyContentOfAccTrfLandingPageSBCreditCardLogin() throws Exception {
        Logger.logAction("Verifying Content of Account Transfer Landing Page for SB Credit Card Login");
        //Page-Title
        waitForAnElementPresenceToBeLocatedBy(accTrfTitleXpath,AutomationData.WAIT_TIME_20S);
        accountSummary.verifyTextByLocatorAndExpectedText(accTrfTitleXpath,LocaleWeb.AccountTransfers.accountTransferTitle);
        //Body-Header-Text
        waitForAnElementPresenceToBeLocatedBy(debitSalesBodyTxt,AutomationData.WAIT_TIME_10S);
        accountSummary.verifyTextByLocatorAndExpectedText(debitSalesHeaderTxt,LocaleWeb.Globals.sorryCreditCardLoginWontWork);
        //Body-Text
        waitForAnElementPresenceToBeLocatedBy(debitSalesBodyTxt,AutomationData.WAIT_TIME_10S);
        accountSummary.verifyTextByLocatorAndExpectedText(debitSalesBodyTxt,LocaleWeb.AccountTransfers.debitSalesMessageTxt);
        //Open an account button
        waitForAnElementPresenceToBeLocatedBy(openNewAccountButtonXpath,AutomationData.WAIT_TIME_10S);
        accountSummary.verifyTextByLocatorAndExpectedText(openNewAccountButtonXpath,LocaleWeb.AccountTransfers.openAnAccountTxt);
    }

    @Override
    public void verifyContentOfAccTrfLandingPage() throws Exception {
        Logger.logAction("Verifying the Content of Account Transfer Landing Page");
        //Page-Title
        waitForAnElementPresenceToBeLocatedBy(accTrfTitleXpath,AutomationData.WAIT_TIME_20S);
        accountSummary.verifyTextByLocatorAndExpectedText(accTrfTitleXpath,LocaleWeb.AccountTransfers.accountTransferTitle);
        //Make-A-Transfer tab
        waitForAnElementPresenceToBeLocatedBy(makeATransferTabXpath, AutomationData.WAIT_TIME_10S);
        accountSummary.verifyTextByLocatorAndExpectedText(makeATransferTabXpath,LocaleWeb.AccountTransfers.makeATransferTitle);
        //Transfer Activity Tab
        waitForAnElementPresenceToBeLocatedBy(transferActivityTabXpath, AutomationData.WAIT_TIME_10S);
        accountSummary.verifyTextByLocatorAndExpectedText(transferActivityTabXpath,LocaleWeb.AccountTransfers.transferActivityLabel);
        //Open an Account button
        waitForAnElementPresenceToBeLocatedBy(openNewAccountButtonXpath, AutomationData.WAIT_TIME_10S);
        accountSummary.verifyTextByLocatorAndExpectedText(openNewAccountButtonXpath,LocaleWeb.AccountTransfers.openAnAccountTxt);
    }
}

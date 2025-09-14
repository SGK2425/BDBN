package com.quantum.steps.ui.billPayment.makeAPayment;

import com.quantum.interfaces.MakeAPaymentInterface;
import com.quantum.locale.LocaleBase;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.billPayment.*;
import com.quantum.steps.api.bos.signIn.BOS_Authentication;
import com.quantum.steps.transactions.BillPaymentTransactions;
import com.quantum.steps.transactions.PayeeTransactions;
import com.quantum.steps.ui.billPayment.paymentActivities.upcomingPayments.UpcomingPaymentWeb;
import com.quantum.steps.ui.globals.freddy.*;
import org.apache.commons.lang.StringUtils;
import org.joda.time.DateTimeComparator;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static com.quantum.steps.AutomationData.*;

public abstract class MakeAPaymentBase extends PageObject_Base implements MakeAPaymentInterface {

    public static final By appPayeeCardLogoXpath = By.xpath(".//app-payee-logo//img");
    public static final By appPayeeCardXpath = By.xpath("//app-payee-card");
    public static final By makeAPaymentTxtXpath = By.xpath("//app-bill-pay//fdc-tab-container//*[contains(@id,'-tab-0')]");
    public static final By paymentActivityTabXpath = By.xpath("//app-bill-pay//fdc-tab-container//*[contains(@id,'-tab-1')]");
    public static final By paymentActivityTxtXpath = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.BillPayments.paymentActivityTxt));
    public static final By accountNumberInfoIconXpath = By.xpath(".//fdc-popover//fdc-icon-button//button[contains(@id,'popover-ariaDescribedby-btn')]");
    public static final By accountNumberPopOverXpath = By.xpath("//*[contains(@id,'popover-popover-content')]");
    public static final By accountNumberPopOverCloseXpath = By.xpath("//button[contains(@id,'popover-popover-close-btn')]");
    private static final By additionalInfoCardXpath = By.xpath("//app-bill-pay-payment//app-additional-info//fdc-card/div");
    private static final By quickPayLinkXpath = By.xpath("//fdc-link[@id='bill-pay-landing-quick-pay-cta']//a");
    private static final By emptyPayeeImgXpath = By.xpath("//*[contains(@src,'assets/images/Illustration_m_empty-owl.svg')]");
    private static final By showMorePayees = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.BillPayments.ShowMorePayees));
    private static final By emptyContainerXpath = By.xpath("//*[contains(@class,'empty-container')]");
    private static final By addPayeeSectionXpath = By.xpath("//*[contains(@class,'add-payee card-border')]");
    private static final By addPayeeCircleXpath = By.xpath("//*[contains(@class,'circle-with-plus')]");
    private static final By choosePayeeTxtXpath = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.BillPayments.choosePayeeTxt));
    private static final By addPayeeButtonXpath = By.xpath(".//app-bill-pay-payment//fdc-card//fdc-button");
    private static final By addPayeeLinkXpath = By.xpath(String.format("//fdc-link[@iconcolor='blue' and starts-with(@id,'add-payee-link')]//*[contains(text(),'%s')]//ancestor::a", LocaleWeb.BillPayments.addAPayee));
    private static final By recentPaymentsCard = By.xpath("//app-recent-payment-item");
    private static final By cancelPaymentWarningHdrXpath = By.xpath(String.format("//app-recent-payments//*[contains(text(),'%s')]", LocaleWeb.BillPayments.cancellingAPaymentHdr));
    private static final By cancelPaymentWarningTxt = By.xpath(String.format("//app-recent-payments//*[contains(text(),'%s')]/ancestor::div", LocaleWeb.BillPayments.cancellingAPaymentHdr));
    public static final By fullPaymentHistoryLinkXpath = By.xpath("//*[starts-with(@id,'full-payment-history-link')]/a");
    private static final By takeOverXpath = By.xpath("//app-make-payment//app-inline-takeover");
    public final Takeover takeover = new Takeover(takeOverXpath, 3);
    public static final By takeOverTitleXpath = By.xpath("//h1[contains(@id,'takeover-title')]");
    public static final By takeOverContentXpath = By.xpath("//*[contains(@class,'takeover-body')]");
    private static final By takeOverPayeeCardXpath = By.xpath("//app-payee-card");
    private static final By takeOverCancelButtonXpath = By.xpath("//*[contains(@id,'takeover-takeover-bottom-link')]//button");
    public static final By takeOverPrimaryButtonXpath = By.xpath("//*[contains(@id,'make-payment-inline-takeover-takeover-primary-button')]//button");
    private static final By takeOverEditButtonXpath = By.xpath("//*[contains(@id,'takeover-secondary-button')]//button");
    public static final By makeAnotherPaymentButtonXpath = By.xpath("//*[@id='make-payment-inline-takeover-takeover-secondary-button']//button");
    private static final By fromAccountXpath = By.xpath(String.format("//label[text()='%s']/ancestor::fdc-dropdown", LocaleWeb.BillPayments.fromAccountHdr));
    private static final By payeeDropDownSelectXpath = By.xpath(String.format("//label[text()='%s']/ancestor::fdc-dropdown//select", LocaleWeb.BillPayments.payeeColHdr));
    private static final By payeeDropDownXpath = By.xpath(String.format("//label[text()='%s']/ancestor::fdc-dropdown/div", LocaleWeb.BillPayments.payeeColHdr));
    private static final By amountXpath = By.xpath("//app-make-payment-step1//fdc-currency-input[contains(@id,'step-1-amount')]");
    private static final By amountInputXpath = By.xpath(".//input[contains(@id,'currency-input')]");
    private static final By fromAccountSelectXpath = By.xpath(String.format("//label[text()='%s']/ancestor::fdc-dropdown//select", LocaleWeb.BillPayments.fromAccountHdr));
    private static final By billPaymentDatePickerButtonXpath = By.xpath("//*[starts-with(@id,'make-payment-step-1-datepicker-transfer-date')]//*[starts-with(@id,'datepickerCalendarButton')]");
    private static final By billPaymentDatePickerXpath = By.xpath("//*[starts-with(@id,'make-payment-step-1-datepicker-transfer-date')]");
    private static final By billPaymentDatePickerInputXpath = By.xpath("//*[starts-with(@id,'make-payment-step-1-datepicker-transfer-date')]//input");
    private static final By amountNodeVisibleXpath = By.xpath("//app-make-payment-step1//fdc-currency-input[contains(@id,'step-1-amount')]//div[not(@hidden) and @class='input-container']//input");
    private static final By billPaymentFrequencyXpath = By.xpath("//*[starts-with(@id,'frequency')]//select");
    private static final By datePickerLabelXpath = By.xpath("//*[starts-with(@id,'datepickerLabel')]");
    private static final By datePickerInputXpath = By.xpath("//*[starts-with(@id,'datepickerInput')]");
    public static final By referenceNumberXpath = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.BillPayments.referenceNumberMsg));
    private static final By paymentActivityLinkXpath = By.xpath("//fdc-link[@icon='arrow-left' and @class='breadcrumb-link']//a");
    private static final By noEndingRadioXpath = By.xpath(String.format("//label[contains(text(),'%s')]", LocaleWeb.BillPayments.noEndingLabel));
    private static final By endDateRadioXpath = By.xpath(String.format("//label[contains(text(),'%s')]", LocaleWeb.BillPayments.endDateLabel));
    private static final By numberOfPaymentsRadioXpath = By.xpath(String.format("//label[contains(text(),'%s')]", LocaleWeb.BillPayments.numberOfPayments));
    private static final By noEndingRadioInputXpath = By.xpath("//input[@value='ONGOING']");
    private static final By endDateRadioInputXpath = By.xpath("//input[@value='FIXED_END_DATE']");
    private static final By numberOfPaymentsRadioInputXpath = By.xpath("//input[@value='FIXED_NUMBER']");
    private static final By billPaymentEndDatePickerButtonXpath = By.xpath("//*[starts-with(@id,'make-payment-step-1-datepicker-transfer-end-date')]//*[starts-with(@id,'datepickerCalendarButton')]");
    private static final By billPaymentEndDatePickerXpath = By.xpath("//*[starts-with(@id,'make-payment-step-1-datepicker-transfer-end-date')]");
    private static final By billPaymentEndDatePickerInputXpath = By.xpath("//*[starts-with(@id,'make-payment-step-1-datepicker-transfer-end-date')]//input");
    private static final By maxNumberOfPaymentsInputXpath = By.xpath("//*[@id='make-payment-step-1-no-of-transfer']/*/div/input");
    private static final By maxNumberOfPaymentsXpath = By.xpath("//*[@id='make-payment-step-1-transfer-end']/div/fieldset");
    private static final By addPayeeTakeOverXpath = By.xpath("//app-inline-takeover[@id='add-payee-modal']");
    private static final By addPayeeTakeOverTitleXpath = By.xpath(".//*[starts-with(@id,'add-payee-modal-takeover-title')]");
    private static final By searchPayeeInputXpath = By.xpath(".//fdc-predictive-input[starts-with(@id,'add-payee-search-input')]//input");
    private static final By addPayeeContentXpath = By.xpath(".//*[contains(@class,'takeover-body')]");
    private static final By addPayeeButtonOnTakeOverXpath = By.xpath(".//fdc-button[starts-with(@id,'add-payee-modal-takeover-primary-button')]//button");
    private static final By addPayeeCancelButtonOnTakeOverXpath = By.xpath(".//fdc-button[starts-with(@id,'add-payee-modal-takeover-bottom-link')]//button");
    private static final By predictiveResponseListXpath = By.xpath("//*[@id='add-payee-search-input']//li");
    private static final By accountNumberInputXpath = By.xpath("//*[starts-with(@id,'payee-account-number')]//input");
    private static final By payeeNickNameInputXpath = By.xpath("//*[starts-with(@id,'payee-nickname')]//input");
    private static final By payeeNickNameXpath = By.xpath("//*[starts-with(@id,'payee-nickname')]");
    private static final By editPaymentPageTitleXpath = By.xpath(String.format("//span[contains(text(),'%s')]", LocaleWeb.BillPayments.editBillPaymentTitle));
    public static final By printerIconXpath = By.xpath("//*[@icon='printer']");
    public static final By investigateAPaymentXpath = By.xpath("//*[starts-with(@id,'investigate-payment-cta')]//a");
    public static final By paymentHistoryTabXpath = By.xpath("//*[starts-with(@id,'0-content')]");
    private static final By paymentEndDatePickerShortTermXpath = By.xpath("//*[contains(@class,'bmo-card hover calendar-widget short-term active')]");
    private static final By paymentDatePickerShortTermXpath = By.xpath("//*[contains(@class,'bmo-card hover calendar-widget short-term active')]");
    private static final By creditCardFeeHighlightXpath = By.xpath(String.format("//*[contains(text(),'%s')]//ancestor::div[contains(@class,'info-bar')]", LocaleWeb.BillPayments.feesQuestionTxt));
    private static final By locInterestHighlightXpath = By.xpath(String.format("//*[contains(text(),'%s')]//ancestor::div[contains(@class,'info-bar')]", LocaleWeb.BillPayments.interestQuestionTxt));
    private static final By availableFundsCardXpath = By.xpath("//*[contains(@class,'available-balance')]");
    private static final By availableFundsInfoXpath = By.xpath("//*[contains(@class,'available-balance')]//fdc-popover//button");
    private static final By availableFundsInfoTxtXpath = By.xpath("//*[@id='availableBalanceInfo-popover-content']/div");
    private static final By availableFundsInfoCloseXpath = By.xpath("//*[@id='availableBalanceInfo-popover-close-btn']/span[2]/fdc-icon/span");
    private static final By frequencyLabelXpath = By.xpath(String.format("//label[contains(text(),'%s')]", LocaleWeb.BillPayments.frequencyColHdr));
    private static final By headsUpTitleXpath = By.xpath(String.format("//fdc-info-bar//*[contains(text(),'%s')]", LocaleWeb.BillPayments.headsUPTitle));
    private static final By lastDayOfMonthHeadsUpTxtXpath = By.xpath(String.format("//fdc-info-bar//*[contains(text(),'%s')]", LocaleWeb.BillPayments.paymentSentLastDayMonthTxt));
    private static final By preAuthPaymentLearMoreLinkXpath = By.xpath("//*[@id='bill-pay-landing-pre-authorized-cta']//a");
    private static final String powerSwitchWebUrl = "source=bill-pay";
    private static final By helperTextXpath = By.xpath(".//*[contains(@class,'input-helper')]");
    private static String fromAccountBalanceCardXpath = "//app-inline-takeover//app-accounts-list-group-item//span[contains(text(),'%s')]//ancestor::div[contains(@class,'bank-accounts-border')]";
    public static By takeoverConfirmCancellationStayButtonBy = By.xpath(String.format("//*[@id='overlay-banner-secondary-button']//*[contains(text(),'%s')]//ancestor::button", LocaleWeb.BillPayments.stayButton));
    public static By takeoverConfirmCancellationLeaveButtonBy = By.xpath("//*[@id='overlay-banner-primary-button']//button");
    public static By nickNameHelperTextXpath = By.xpath(String.format("//*[contains(text(),\"%s\")]", LocaleWeb.BillPayments.nickNameHelperText));
    private static final By transferErrorImgXpath = By.xpath("//img[starts-with(@src,'assets/system-error.svg')]");
    private static final By backToBillPaymentsXpath = By.xpath(String.format("//*[@id='take-over-in-page-error-link']//*[contains(text(),'%s')]//ancestor::a", LocaleWeb.BillPayments.goToBillPayments));
    private static final By exitAddPayeeBannerXpath = By.xpath("//*[@id='overlay-banner-container']/fdc-overlay-banner/fdc-overlay/div[1]");
    private static final By leaveButtonBannerXpath = By.xpath(".//fdc-button[@id='overlay-banner-primary-button']//button");
    private static final By stayButtonBannerXpath = By.xpath(".//fdc-button[@id='overlay-banner-secondary-button']//button");
    private static final By openAnAccountEmptyStateImageXpath = By.xpath("//img[@id='register-bill-pay-image']");
    private static final By openNewAccountButtonXpath = By.xpath(String.format("//app-account-links//*[contains(@id,'bank-account-link-button-style')]//*[contains(text(),'%s')]//ancestor::button", LocaleWeb.AutoDeposit.openNewAccountLabel));
    private static final By openAnAccountEmptyStateTitleXpath = By.xpath(String.format("//app-bill-pay-empty-state//*[contains(text(),\"%s\")]", LocaleWeb.BillPayments.youllNeedAccountToPayBill));
    private static final By openAnAccountEmptyStateBodyXpath = By.xpath(String.format("//app-bill-pay-empty-state//*[contains(text(),\"%s\")]", LocaleWeb.BillPayments.looksLikeYouHaveNoAccount));
    //SB Credit Card Login Bill Payments Landing Page Xpath
    private static final By billPaymentsPageTitle = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.PowerSwitch.breadcrumbBillPaymentTxt));
    private static final By debitSalesHeaderTxt = By.xpath("//app-bill-pay-empty-state//div[contains(@class,'fdc-heading2')]");
    private static final By debitSalesBodyTxt = By.xpath("//app-bill-pay-empty-state//div[contains(@class,'fdc-body1')]");
    private static final By openAnAccountButtonXpath = By.xpath(String.format("//app-account-links//*[contains(@id,'bank-account-link-button-style')]//*[contains(text(),'%s')]//ancestor::button", LocaleWeb.AccountTransfers.openNewAcctTxt));
   //Close Help Link
    private static final By closeHelpLinkXpath = By.xpath("//span[@class='icon medium granite close']");
    /**
     * Via BOS API, Get the List of Payee For the given Customer
     *
     * @throws Exception
     */
    public void bosGetPayeeList() throws Exception {
        Logger.logAction("BOS - Get Customer Payee List");
        BOS_GetCustomerPayeeList.bosGetCustomerPayeeList();
    }

    /**
     * Via BOS API, Cancel Existing Bill Payments for given amount and frequency
     *
     * @throws Exception
     */
    public void bosCancelDefaultBillPaymentHistoryBasedOnAmt(String amount) throws Exception {
        Logger.logAction("BOS - Cancelling Bill Payment History Default Bill Payments");
        BOS_CancelBillPayment.cancelAllDefaultBillPayments(amount);
    }

    /**
     * Via BOS API, Cancel Scheduled Bill Payments for given amount and frequency
     *
     * @throws Exception
     */
    public void bosCancelScheduledDefaultBillPayment(String amount, String freq) throws Exception {
        Logger.logAction("BOS - Cancelling Scheduled Default Bill Payments");
        BOS_CancelScheduledPaymentsV02.cancelScheduledDefaultBillPayments(amount, freq);
    }

    /**
     * Via BOS API, Delete Payee
     *
     * @param billerID
     * @param accountNumber
     * @throws Exception
     */
    public void deletePayee(String billerID, String accountNumber, boolean isMasked) throws Exception {
        BOS_GetCustomerPayeeList.bosGetCustomerPayeeList();
        String payeeAccountNumber = accountNumber;
        if (isMasked) {
            payeeAccountNumber = String.format("xxxxx%s", getLast4Characters(accountNumber));
        }
        if (BOS_GetCustomerPayeeList.isPayeePresentInList(billerID, payeeAccountNumber)) {
            Logger.logAction(String.format("BOS - Deleting Payee with Biller ID '%s' & Account Number '%s'", billerID, accountNumber));
            BOS_DeletePayee.bosPayeeExistDelete(billerID, accountNumber);
            payee.updateStatusOfTransaction(accountNumber, PayeeTransactions.payeeStatus.DELETED.toString());
        } else {
            Logger.logComment(String.format("Payee with Biller ID '%s' and Account Number '%s'  not found in the customer Payee list", billerID, accountNumber));
        }

    }

    /**
     * Bill Payment submission
     */
    public void addBillPaymentTransaction() throws Exception {
        Logger.logAction("Sending Bill Payment Transaction Object");
        JSONObject sendBillPaymentObj = new JSONObject();
        sendBillPaymentObj = billPay.addTransaction(billPay.getBillPaymentFromAccount(), billPay.getBillPaymentToPayee(), billPay.getPayeeNextPaymentDate(), billPay.getPayeeLastPaymentDate(), billPay.getPayeeNextPaymentAmount(),
                billPay.getPayeeLastPaymentAmount(), billPay.getPayeeAccountNumber(), billPay.getBillPaymentFromAccountBalance(), billPay.getBillPaymentTransactionAmount(),
                billPay.getBillPaymentDate(), billPay.getBillPaymentEndDate(), billPay.getBillPaymentFrequency(), billPay.getBillPaymentEndingValue(), billPay.getBillPaymentEndingLabel(),
                billPay.getBillPaymentReferenceNumber(), billPay.getBillPaymentCreditCardAccount(), billPay.getBillPaymentFromAccountIndex(), billPay.getBillPaymentFromAccountFullName(),
                BillPaymentTransactions.TransactionStatus.IN_PROGRESS.toString());
        billPay.createTransactionObject(sendBillPaymentObj);
        Logger.logComment("JSON Transaction: " + billPay.getTotalBillPayments().toJSONString());
        billPay.resetAll();
    }

    @Override
    public void verifyAdditionalInfoOnMakeAPaymentTab() throws Exception {
        waitForElementToPresentAndDisplayed(additionalInfoCardXpath, AutomationData.WAIT_TIME_20S);
        ArrayList<String> listOfTxtToVerify = new ArrayList<>();
        listOfTxtToVerify.add(LocaleWeb.BillPayments.moreWaysToPay);
        listOfTxtToVerify.add(LocaleWeb.BillPayments.preAuthPaymentHdr);
        listOfTxtToVerify.add(LocaleWeb.BillPayments.preAuthPaymentTxt);
        listOfTxtToVerify.add(LocaleWeb.BillPayments.preAuthPaymentLearMoreLinkText);
        //Quick Pay List
        ArrayList<String> quickTxtToVerify = new ArrayList<>();
        quickTxtToVerify.add(LocaleWeb.BillPayments.useBMOQuickPayHdr);
        quickTxtToVerify.add(LocaleWeb.BillPayments.useBMOQuickPayTxt);
        quickTxtToVerify.add(LocaleWeb.BillPayments.quickPayLinkTxt);
        //Quick Link navigation and Text Expected in English
        String additionalInfoCard = findElementBy(additionalInfoCardXpath).getAttribute("innerText");
        if (LocaleBase.isEnglish()) {
            listOfTxtToVerify.addAll(quickTxtToVerify);
            waitForElementToPresentAndDisplayed(quickPayLinkXpath, AutomationData.WAIT_TIME_20S);
            WebElement quickPayLinkElem = findElementBy(quickPayLinkXpath);
            Assert.assertTrue(quickPayLinkElem.isDisplayed(), "Quick Pay BMO Link not seen");
            quickPayLinkElem.click();
            //Waiting for than 1 Tab opened
            waitForNewBrowserWindow(5);
            verifyLinkOnNewWindow(LocaleWeb.BillPayments.bmoQuickPayWebLink);
        } else {
            //Quick Link are not expected in FRENCH Language
            waitForElementToDisappearBy(quickPayLinkXpath, AutomationData.WAIT_TIME_20S);
            for (String itemToVerify : quickTxtToVerify) {
                Assert.assertFalse(additionalInfoCard.contains(itemToVerify), String.format(
                        "Expected txt '%s' not expected but found in actual text '%s'", itemToVerify, additionalInfoCard));
            }
        }
        for (String itemToVerify : listOfTxtToVerify) {
            Logger.logComment(String.format("Verifying TXT '%s' on Additional Info Card", itemToVerify));
            Assert.assertTrue(additionalInfoCard.contains(itemToVerify), String.format(
                    "Expected txt '%s' not found in actual text '%s'", itemToVerify, additionalInfoCard));
        }
    }

    @Override
    public void clickShowMorePayee() throws Exception {
            waitForElementToPresentAndDisplayed(showMorePayees, AutomationData.WAIT_TIME_20S);
            common.scrollAndClickElement(showMorePayees);
    }
    @Override
    public void verifyPayeeCardOnMakeAPayment() throws Exception {
        List<Map> payeeList = BOS_GetCustomerPayeeList.getPayeeList();
        //If no Payee are present for the Card User - Empty Container Img and Txt
        if (payeeList.size() == 0) {
            waitForElementToPresentAndDisplayed(emptyPayeeImgXpath, AutomationData.WAIT_TIME_20S);
            waitForElementToPresentAndDisplayed(emptyContainerXpath, AutomationData.WAIT_TIME_20S);
            String emptyContainerTxt = findElementBy(emptyContainerXpath).getText();
            Assert.assertTrue(emptyContainerTxt.contains(LocaleWeb.BillPayments.noPayeeHdr), String.format(
                    "Expected txt '%s' not found in actual text '%s'", LocaleWeb.BillPayments.noPayeeHdr, emptyContainerTxt));
            Assert.assertTrue(emptyContainerTxt.contains(LocaleWeb.BillPayments.noPayeeTxt), String.format(
                    "Expected txt '%s' not found in actual text '%s'", LocaleWeb.BillPayments.noPayeeTxt, emptyContainerTxt));
            return;
        }
        List<WebElement> payeeCardLst = findElementsBy(appPayeeCardXpath);
        Assert.assertEquals(payeeList.size(), payeeCardLst.size(), String.format("'%s' Expected count of Payee not matching actual count '%s'"
                , payeeList.size(), payeeCardLst.size()));
        for (WebElement payeeCard : payeeCardLst) {
            scrollToElement(payeeCard);
            String name;
            int i;
            String payeeName = "";
            String accountNumber = "";
            String lastPaymentDate = null;
            String nextPaymentDate = null;
            String lastPaymentAmount = null;
            String nextPaymentAmount = null;
            String payeeCardTxt = payeeCard.getAttribute("innerText").trim();
            Logger.logComment(String.format("Payee Card Txt : '%s'", payeeCardTxt));
            //Order of the API response and UI are not matching
            for (i = 0; i < payeeList.size(); i++) {
                name = (String) payeeList.get(i).get(BOS_Base.Key.name);
                accountNumber = (String) payeeList.get(i).get(BOS_Base.Key.accountNumber);
                if (payeeList.get(i).get(BOS_Base.Key.nickName) != "") {
                    payeeName = String.format("%s (%s)", name, payeeList.get(i).get(BOS_Base.Key.nickName));
                } else {
                    payeeName = name;
                }
                Logger.logComment(String.format("Searching for '%s' payee Name", payeeName));
                Logger.logComment(String.format("Searching for '%s' account number", accountNumber));
                if (payeeCardTxt.contains(payeeName) && payeeCardTxt.contains(accountNumber)) {
                    Logger.logComment(String.format("Payee Matched at index : %s", i));
                    break;
                }
            }
            Assert.assertTrue(i < payeeList.size(), String.format("'%s' ,'%s' Payee not found in API response '%s'", payeeName, accountNumber, payeeList));
            Boolean isMasked = (Boolean) payeeList.get(i).get(BOS_Base.Key.maskedAccountFlag);
            if (isMasked) {
                Assert.assertTrue(accountNumber.contains("xxxxx"), "Account Number is expected to be masked but is unmasked " + accountNumber);
            }
            //Payee Card can have last Paid Txt
            if (payeeList.get(i).containsKey(BOS_Base.Key.lastPaymentDate)) {
                lastPaymentAmount = (String) payeeList.get(i).get(BOS_Base.Key.lastPaymentAmount);
                lastPaymentDate = (String) payeeList.get(i).get(BOS_Base.Key.lastPaymentDate);
            }
            //Payee Card can have Next to be Paid Txt
            if (payeeList.get(i).containsKey(BOS_Base.Key.nextPaymentDate)) {
                nextPaymentAmount = (String) payeeList.get(i).get(BOS_Base.Key.nextPaymentAmount);
                nextPaymentDate = (String) payeeList.get(i).get(BOS_Base.Key.nextPaymentDate);
            }
            makeAPayment.validatePayeeCard(payeeCard,payeeName, accountNumber);
        }
    }

    @Override
    public void verifyAddAPayeeSectionOnMakeAPayment() throws Exception {
        List<Map> payeeList = BOS_GetCustomerPayeeList.getPayeeList();
        //If no Payee are present for the Card User - Only a Add Payee Button is shown
        if (payeeList.size() == 0) {
            Logger.logComment("Add Payee Button is only seen in case no Payee is present");
            waitForElementToPresentAndDisplayed(addPayeeButtonXpath, AutomationData.WAIT_TIME_60S);
            return;
        }
        waitForElementToPresentAndDisplayed(addPayeeSectionXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(choosePayeeTxtXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(addPayeeCircleXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(addPayeeLinkXpath, AutomationData.WAIT_TIME_60S);
        Assert.assertTrue(findElementBy(addPayeeLinkXpath).isEnabled(), String.format("'%s' Link is expected to be enabled", addPayeeLinkXpath));
    }

    @Override
    public void clickOnAddPayeeLink() throws Exception {
        waitForElementToPresentAndDisplayed(addPayeeLinkXpath, AutomationData.WAIT_TIME_20S);
        findElementBy(addPayeeLinkXpath).click();
    }

    /**
     * Via BOS API, Verify the Top 3 Payment History For the given Customer
     * <p>
     * throws Exception
     */
    @Override
    public void verifyRecentPaymentHistoryOnLandingPage() throws Exception {
        Logger.logAction("BOS - Get Payment History List");
        List<Map> paymentHistoryList = BOS_GetBillPaymentHistory.getListOfPaymentHistory();
        List<WebElement> recentPaymentCards = findElementsBy(recentPaymentsCard);
        Assert.assertTrue(recentPaymentCards.size() <= 3, String.format("'%s' Recent Payment Cards not seen, '%s' cards actually seen", 3, recentPaymentCards.size()));
        common.verifyTextByContainText(LocaleWeb.BillPayments.yourRecentPayments);
        waitForAnElementPresenceToBeLocatedBy(fullPaymentHistoryLinkXpath, AutomationData.WAIT_TIME_20S);
        scrollToElement(fullPaymentHistoryLinkXpath);
        WebElement fullPaymentHistoryLink = findElementBy(fullPaymentHistoryLinkXpath);
        waitForElementToLoadBy(fullPaymentHistoryLinkXpath, AutomationData.WAIT_TIME_20S);
        common.verifyTextByContainText(LocaleWeb.BillPayments.fullPaymentHistory);
        waitForElementToPresentAndDisplayed(cancelPaymentWarningHdrXpath, AutomationData.WAIT_TIME_20S);
        String warningTxt = findElementBy(cancelPaymentWarningTxt).getText();
        Assert.assertTrue(warningTxt.contains(LocaleWeb.BillPayments.cancellingAPaymentTxt), String.format(
                "Expected txt '%s' not found in actual text '%s'", LocaleWeb.BillPayments.cancellingAPaymentTxt, warningTxt));
        Assert.assertTrue(fullPaymentHistoryLink.isEnabled(), String.format("'%s' Link expected to be enabled", fullPaymentHistoryLink));
        if (paymentHistoryList.size() == 0) {
            Logger.logComment("No Payment History expected exiting the function");
            return;
        }
        //Check the first 3 Transaction in API response are seen on the UI
        //All the details of the Transactions that need to be validated
        int expectedCount;
        if (paymentHistoryList.size() >= 3) {
            expectedCount = 3;
        } else {
            expectedCount = paymentHistoryList.size();
        }
        for (int i = 0; i < expectedCount; i++) {
            Map paymentHistory = paymentHistoryList.get(i);
            WebElement recentPaymentCard = recentPaymentCards.get(i);
            scrollToElement(recentPaymentCard);
            String cardTxt = replaceNBSP(recentPaymentCard.getAttribute("innerText"));
            String payeeName;
            if (paymentHistory.containsKey(BOS_Base.Key.billerNickName) && !paymentHistory.get(BOS_Base.Key.billerNickName).equals(""))
                payeeName = String.format("%s (%s)", paymentHistory.get(BOS_Base.Key.billerName), paymentHistory.get(BOS_Base.Key.billerNickName));
            else
                payeeName = String.format("%s", paymentHistory.get(BOS_Base.Key.billerName));
            Date date = new SimpleDateFormat("yyyy-MM-dd").parse((String) paymentHistory.get(BOS_Base.Key.paymentDate));
            String paymentDate = replaceNBSP(common.getShortDateFormat(date));
            String paymentAmt = common.getCurrencyFormat(new BigDecimal((String) paymentHistory.get(BOS_Base.Key.paymentAmount)));
            String paymentRef = (String) paymentHistory.get(BOS_Base.Key.referenceNumber);
            String cancellable = (String) paymentHistory.get(BOS_Base.Key.cancellable);
            String regex = "[0-9]+";
            Pattern p = Pattern.compile(regex);
            Matcher m = p.matcher(paymentRef);
            //Assigning Default Value is it is not Number/Cancelled
            //TODO: To check what other API responses are possible
            String status = paymentRef;
            //API is always returning this in English
            if (m.matches() && cancellable.equalsIgnoreCase("Y")) {
                status = LocaleWeb.BillPayments.paidTxt;
            } else if (m.matches() && cancellable.equalsIgnoreCase("N")) {
                status = LocaleWeb.BillPayments.completedTxt;
            } else if (paymentRef.equalsIgnoreCase("cancelled")) {
                status = LocaleWeb.BillPayments.cancelledTxt;
            } else if (AutomationData.errorCodeListTransfersAndBillPay.contains(paymentRef)) {
                status = LocaleWeb.BillPayments.errorTxt;
            }
            status = StringUtils.capitalize(status.toLowerCase());
            Assert.assertTrue(cardTxt.contains(payeeName), String.format("'%s' Payment History doesn't contain expected text '%s'", cardTxt, payeeName));
            Assert.assertTrue(cardTxt.contains(paymentDate), String.format("'%s' Payment History doesn't contain expected text '%s'", cardTxt, paymentDate));
            Assert.assertTrue(cardTxt.contains(paymentAmt), String.format("'%s' Payment History doesn't contain expected text '%s'", cardTxt, paymentAmt));
            Assert.assertTrue(cardTxt.contains(status), String.format("'%s' Payment History doesn't contain expected text '%s'", cardTxt, status));
        }
    }

    @Override
    public void selectPayeeOnBillPayment(int payeeIndex) throws Exception {
        List<Map> payeeList = BOS_GetCustomerPayeeList.getPayeeList();
        Assert.assertTrue(payeeList.size() >= payeeIndex, String.format("Need at least '%s' Payees", payeeIndex));
        waitForAnElementPresenceToBeLocatedBy(appPayeeCardXpath, AutomationData.WAIT_TIME_10S);
        List<WebElement> payeeCardLst = findElementsBy(appPayeeCardXpath);
        boolean payeeFound = false;
        String name;
        String payeeName = "";
        String accountNumber = "";
        String lastPaymentAmount = null;
        String lastPaymentDate = null;
        String nextPaymentAmount = null;
        String nextPaymentDate = null;
        if (payeeList.get(payeeIndex).containsKey(BOS_Base.Key.lastPaymentDate)) {
            lastPaymentAmount = (String) payeeList.get(payeeIndex).get(BOS_Base.Key.lastPaymentAmount);
            lastPaymentDate = (String) payeeList.get(payeeIndex).get(BOS_Base.Key.lastPaymentDate);
        }
        //Payee Card can have Next to be Paid Txt
        if (payeeList.get(payeeIndex).containsKey(BOS_Base.Key.nextPaymentDate)) {
            nextPaymentAmount = (String) payeeList.get(payeeIndex).get(BOS_Base.Key.nextPaymentAmount);
            nextPaymentDate = (String) payeeList.get(payeeIndex).get(BOS_Base.Key.nextPaymentDate);
        }
        for (WebElement payeeCard : payeeCardLst) {
            scrollToElement(payeeCard);
            //Logo for each of Payee Card should be displayed
            Assert.assertTrue(payeeCard.findElement(appPayeeCardLogoXpath).isDisplayed(), String.format("Payee Logo '%s' is expected " +
                    "but not displayed", appPayeeCardLogoXpath));
            String payeeCardTxt = replaceNBSP(payeeCard.getText());
            //Order of the API response and UI are not matching
            name = (String) payeeList.get(payeeIndex).get(BOS_Base.Key.name);
            accountNumber = (String) payeeList.get(payeeIndex).get(BOS_Base.Key.accountNumber);
            if (payeeList.get(payeeIndex).get(BOS_Base.Key.nickName) != "") {
                payeeName = String.format("%s (%s)", name, payeeList.get(payeeIndex).get(BOS_Base.Key.nickName));
            } else {
                payeeName = name;
            }
            Logger.logComment(String.format("Searching for '%s' payee Name", payeeName));
            if (payeeCardTxt.contains(payeeName) && payeeCardTxt.contains(accountNumber)) {
                payeeFound = true;
                int row = payeeIndex + 1;
                By appPayeeCardXpath = By.xpath("(.//app-payee-logo//img)"+"["+row+"]");
                common.scrollAndClickElement(appPayeeCardXpath);
                break;
            }
        }
        Assert.assertTrue(payeeFound, String.format("'%s' Payee Index with payee name '%s' and number '%s' not found in UI", payeeIndex, payeeName, accountNumber));
        billPay.setBillPaymentToPayee(payeeName);
        billPay.setPayeeAccountNumber(accountNumber);
        billPay.setPayeeLastPaymentAmount(lastPaymentAmount);
        billPay.setPayeeLastPaymentDate(lastPaymentDate);
        billPay.setPayeeNextPaymentAmount(nextPaymentAmount);
        billPay.setPayeeNextPaymentDate(nextPaymentDate);
    }

    @Override
    public void verifyNewPayee(String payeeNickName, String payeeAccountNumber, boolean isPayeeMasked) throws Exception {
        boolean payeeFound = false;
        if (isPayeeMasked) {
            payeeAccountNumber = String.format("xxxxx%s", getLast4Characters(payeeAccountNumber));
        }
        List<WebElement> payeeCardLst = findElementsBy(appPayeeCardXpath);
        Logger.logComment(String.format("Verifying Payee Account Number: '%s'", payeeAccountNumber));
        for (WebElement payeeCard : payeeCardLst) {
            scrollToElement(payeeCard);
            String payeeCardTxt = replaceNBSP(payeeCard.getText());
            if (payeeNickName != null && payeeCardTxt.contains(payeeNickName) && payeeCardTxt.contains(payeeAccountNumber)) {
                Logger.logComment(String.format("Verifying Payee Nick Name: '%s'", payeeNickName));
                //Logo for each of Payee Card should be displayed
                Assert.assertTrue(payeeCard.findElement(appPayeeCardLogoXpath).isDisplayed(), String.format("Payee Logo '%s' is expected " +
                        "but not displayed", appPayeeCardLogoXpath));
                payeeFound = true;
                break;
            } else if (payeeNickName == null && payeeCardTxt.contains(payeeAccountNumber)) {
                //Logo for each of Payee Card should be displayed
                Assert.assertTrue(payeeCard.findElement(appPayeeCardLogoXpath).isDisplayed(), String.format("Payee Logo '%s' is expected " +
                        "but not displayed", appPayeeCardLogoXpath));
                payeeFound = true;
                break;
            }
        }
        Assert.assertTrue(payeeFound, String.format("Expected Payee '%s' not found", payeeNickName));
    }

    @Override
    public void verifyPayeeCardOnDetailsPage(String referenceNumber) throws Exception {
        JSONObject transaction = billPay.getTransactionForConfirmationNumber(referenceNumber);
        String payeeName = billPay.getToPayeeNameFromTransaction(transaction);
        WebElement payeeCard = findElementBy(appPayeeCardXpath);
        String payeeCardTxt = replaceNBSP(payeeCard.getText());
        Assert.assertTrue(payeeCard.findElement(appPayeeCardLogoXpath).isDisplayed(), String.format("Payee Logo '%s' is expected " +
                "but not displayed", appPayeeCardLogoXpath));
        common.verifyNonFormattedTxt(payeeCardTxt, payeeName);
        common.verifyNonFormattedTxt(payeeCardTxt, billPay.getToPayeeAccountNumberFromTransaction(transaction));
    }

    @Override
    public void userOnPaymentActivityTab() throws Exception {
        //Wait for tab content
        waitForElementToLoadBy(paymentActivityTxtXpath, false, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void userClickOnInvestigatePaymentLink() throws Exception {
        Logger.logStep("Click On Investigate Payment Link");
        waitForElementToLoadBy(investigateAPaymentXpath, false, AutomationData.WAIT_TIME_20S);
        common.scrollAndClickElement(investigateAPaymentXpath);
    }

    @Override
    public void verifyBillPaymentTakeoverNotOpened() throws Exception {
        takeover.exitInAnyCase(takeoverConfirmCancellationLeaveButtonBy, takeOverCancelButtonXpath, takeOverPrimaryButtonXpath);
    }

    @Override
    public void verifyBillPaymentTakeoverFromAccountPrefilled(String productName, String productIndex) throws Exception {
        takeover.isModalOpen(AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(fromAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(fromAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        Select fromAccount = new Select(findElementBy(fromAccountSelectXpath));
        String actualSelectedValue = fromAccount.getFirstSelectedOption().getAttribute("innerText");
        Logger.logComment(String.format("Verifying product name '%s' is preselected in the from account on takeover", productName));
        Assert.assertTrue(actualSelectedValue.contains(productName),
                String.format("'%s' Expected product name not seen on drop down '%s'", productName, actualSelectedValue));
        String[] displayedTxt = actualSelectedValue.split(" ");
        billPay.setBillPaymentFromAccount(displayedTxt[0]);
        billPay.setBillPaymentFromAccountBalance(displayedTxt[displayedTxt.length - 1].trim());
        billPay.setBillPaymentFromAccountIndex(productIndex);
    }

    @Override
    public void selectLinkedCCFromAccountOnBillPayment(String currency) throws Exception {
        List<Map> accountsFrom = BOS_InitPayBill.getAccountsWithCondition(BOS_Base.Key.fromAccountList, currency, "CREDIT_CARD");
        int index = -1;
        for (Map account : accountsFrom) {
            String actualCreditCardNumber = (String) account.get(BOS_Base.Key.number);
            actualCreditCardNumber = actualCreditCardNumber.replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", "");
            if (actualCreditCardNumber.equalsIgnoreCase(AutomationData.getLinkedCardNumberToClick())) {
                index = Integer.parseInt((String) account.get(BOS_Base.Key.accountFromIndex));
            }
        }
        Assert.assertTrue(index >= 0);
        //SendKeys Blank to SelectBox to trigger the events
        findElementBy(fromAccountSelectXpath).sendKeys("");
        Select fromAccount = new Select(findElementBy(fromAccountSelectXpath));
        fromAccount.selectByIndex(index + 1);
        waitForElementToPresentAndDisplayed(creditCardFeeHighlightXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToPresentAndDisplayed(availableFundsCardXpath, AutomationData.WAIT_TIME_30S);
        String[] displayedTxt = fromAccount.getFirstSelectedOption().getAttribute("innerText").split(" ");
        billPay.setBillPaymentFromAccount(displayedTxt[0]);
        billPay.setBillPaymentFromAccountBalance(displayedTxt[displayedTxt.length - 1].trim());
        billPay.setBillPaymentFromAccountIndex(String.valueOf(index));
        billPay.setBillPaymentCreditCardAccount(displayedTxt[0]);
    }

    @Override
    public String validatePayeeCard(WebElement payeeCard, String payeeName, String payeeAccountNumber) throws Exception {
        scrollToElement(payeeCard);
        //Logo for each of Payee Card should be displayed
        Assert.assertTrue(payeeCard.findElement(appPayeeCardLogoXpath).isDisplayed(), String.format("Payee Logo '%s' is expected " +
                "but not displayed", appPayeeCardLogoXpath));
        String payeeCardTxt = replaceNBSP(payeeCard.getText());
        Assert.assertTrue(payeeCardTxt.contains(payeeName), String.format(
                "Expected txt '%s' not found in actual text '%s'", payeeName, payeeCardTxt));
        Assert.assertTrue(payeeCardTxt.contains(payeeAccountNumber), String.format(
                "Expected txt '%s' not found in actual text '%s'", payeeAccountNumber, payeeCardTxt));
        return payeeCardTxt;
    }

    @Override
    public void validatePayeeLastPaymentNote(String payeeCardTxt, String payeeName, String lastPaymentDate, String lastPaymentAmount, String nextPaymentDate, String nextPaymentAmount) throws Exception {
        //Payee Card can have Never Paid Before Txt
        //PROD has same card for execution so in parallel the data could be out of sync
        if (!Environments.isProd()) {
            if (lastPaymentDate == null && nextPaymentDate == null) {
                //Removing nick Name
                String name = payeeName;
                if (payeeName.contains("("))
                    name = payeeName.split("\\(")[0].trim();
                String neverPaidBeforeTxt = String.format(LocaleWeb.BillPayments.payeeNeverPaidTxt, name);
                Logger.logComment(String.format("Verifying Txt '%s'", neverPaidBeforeTxt));
                Assert.assertFalse(payeeCardTxt.contains(neverPaidBeforeTxt), String.format(
                        "Text '%s' appeared but is should not have appeared", neverPaidBeforeTxt));
            }
            //Payee Card can have last Paid Txt
            if (lastPaymentDate != null) {
                BigDecimal amtPaid = new BigDecimal(lastPaymentAmount);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.CANADA);
                Date dateFormat = simpleDateFormat.parse(lastPaymentDate);
                String lastPaidTxt = String.format(LocaleWeb.BillPayments.payeeLastPaidTxt, common.getCurrencyFormat(amtPaid), common.getShortDateFormat(dateFormat));
                Logger.logComment(String.format("Verifying Txt '%s'", lastPaidTxt));
                Assert.assertTrue(payeeCardTxt.contains(lastPaidTxt), String.format(
                        "Expected txt '%s' not found in actual text '%s'", lastPaidTxt, payeeCardTxt));
            }
            //Payee Card can have Next to be Paid Txt
            if (nextPaymentDate != null) {
                BigDecimal amtPaid = new BigDecimal(nextPaymentAmount);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.CANADA);
                Date dateFormat = simpleDateFormat.parse(nextPaymentDate);
                String nextPaymentTxt = String.format(LocaleWeb.BillPayments.payeeNextPaymentTxt, common.getCurrencyFormat(amtPaid), common.getShortDateFormat(dateFormat));
                Logger.logComment(String.format("Verifying Txt '%s'", nextPaymentTxt));
                Assert.assertTrue(payeeCardTxt.contains(nextPaymentTxt), String.format(
                        "Expected txt '%s' not found in actual text '%s'", nextPaymentTxt, payeeCardTxt));
            }
        }
    }

    @Override
    public void payeeCardValidationNoPaymentInfo(WebElement payeeCard, String payeeName, String payeeAccountNumber) throws Exception {
        scrollToElement(payeeCard);
        //Logo for each of Payee Card should be displayed
        Assert.assertTrue(payeeCard.findElement(appPayeeCardLogoXpath).isDisplayed(), String.format("Payee Logo '%s' is expected " +
                "but not displayed", appPayeeCardLogoXpath));
        String payeeCardTxt = replaceNBSP(payeeCard.getText());
        Assert.assertTrue(payeeCardTxt.contains(payeeName), String.format(
                "Expected txt '%s' not found in actual text '%s'", payeeName, payeeCardTxt));
        Assert.assertTrue(payeeCardTxt.contains(payeeAccountNumber), String.format(
                "Expected txt '%s' not found in actual text '%s'", payeeAccountNumber, payeeCardTxt));
    }

    @Override
    public void enterAmountOnBillPayment(String amount) throws Exception {
        ElementInLineErrors amountTxtBox = new ElementInLineErrors(amountXpath);
        findElementBy(amountNodeVisibleXpath).click();
        billPay.setBillPaymentTransactionAmount(amount);
        amountTxtBox.wipeOutText(amountInputXpath, AutomationData.WAIT_TIME_20S);
        if (LocaleWeb.isFrench()) {
            amount = amount.replace(".", ",");
        }
        amountTxtBox.sendTextToInput(amountInputXpath, amount, AutomationData.WAIT_TIME_20S);
        amountTxtBox.sendTab(amountInputXpath, AutomationData.WAIT_TIME_5S);
    }

    @Override
    public void enterAmountOnEditBillPayment(String referenceNumber, String amount) throws Exception {
        enterAmountOnBillPayment(amount);
        billPay.updateAmountOfTransaction(referenceNumber, amount);
    }

    @Override
    public void selectBillPaymentFreq(String frequency) throws Exception {
        waitForElementToPresentAndDisplayed(billPaymentFrequencyXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToPresentAndDisplayed(frequencyLabelXpath, AutomationData.WAIT_TIME_60S);
        Select freqElement = new Select(findElementBy(billPaymentFrequencyXpath));
        freqElement.selectByVisibleText(frequency);
        billPay.setBillPaymentFrequency(frequency);
    }

    @Override
    public void selectBillPaymentFreqOnEdit(String referenceNumber, String frequency) throws Exception {
        selectBillPaymentFreq(frequency);
        billPay.updateFrequencyOfTransaction(referenceNumber, frequency);
    }

    @Override
    public void selectBillPaymentDate(LocalDate sDate) throws Exception {
        waitForElementToPresentAndDisplayed(billPaymentDatePickerButtonXpath, AutomationData.WAIT_TIME_20S);
        findElementBy(billPaymentDatePickerButtonXpath).click();
        DatePicker dp = new DatePicker(paymentDatePickerShortTermXpath, GlobalsWeb.leftArrowShortMedTerm, GlobalsWeb.rightArrowShortMedTerm,
                GlobalsWeb.selectableShortMedDate, GlobalsWeb.selectableShortMedAttribute, GlobalsWeb.datePickerCloseBtn, AutomationData.WAIT_TIME_5S);
        dp.shortMediumSelectDate(sDate);
        findElementBy(datePickerInputXpath).sendKeys(Keys.TAB);
        billPay.setBillPaymentDate(sDate);
        String datePickerLabel = findElementBy(datePickerLabelXpath).getText();
        if (!billPay.getBillPaymentFrequency().equals(LocaleWeb.Frequency.freqOnce)) {
            Assert.assertEquals(datePickerLabel.trim(), LocaleWeb.BillPayments.firstPaymentDateLabel, String.format("Date Picker label '%s' is not matching expected '%s'"
                    , datePickerLabel, LocaleWeb.BillPayments.firstPaymentDateLabel));
        } else {
            Assert.assertEquals(datePickerLabel.trim(), LocaleWeb.BillPayments.paymentDateHdr, String.format("Date Picker label '%s' is not matching expected '%s'"
                    , datePickerLabel, LocaleWeb.BillPayments.paymentDateHdr));
        }
    }


    @Override
    public void enterValidBillPaymentDate(LocalDate sDate) throws Exception {
        String dateString = common.getDateString(sDate);
        enterBillPaymentDate(dateString);
        billPay.setBillPaymentDate(sDate);
    }

    @Override
    public void selectBillPaymentDateOnEdit(String referenceNumber, LocalDate sDate) throws Exception {
        JSONObject transaction = billPay.getTransactionForConfirmationNumber(referenceNumber);
        waitForElementToPresentAndDisplayed(billPaymentDatePickerButtonXpath, AutomationData.WAIT_TIME_20S);
        findElementBy(billPaymentDatePickerButtonXpath).click();
        DatePicker dp = new DatePicker(paymentDatePickerShortTermXpath, GlobalsWeb.leftArrowShortMedTerm, GlobalsWeb.rightArrowShortMedTerm,
                GlobalsWeb.selectableShortMedDate, GlobalsWeb.selectableShortMedAttribute, GlobalsWeb.datePickerCloseBtn, AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(paymentDatePickerShortTermXpath, AutomationData.WAIT_TIME_20S);
        dp.shortMediumSelectDate(sDate);
        findElementBy(datePickerInputXpath).sendKeys(Keys.TAB);
        String datePickerLabel = findElementBy(datePickerLabelXpath).getText();
        if (!billPay.getPaymentFrequencyFromTransaction(transaction).equals(LocaleWeb.Frequency.freqOnce)) {
            Assert.assertEquals(datePickerLabel.trim(), LocaleWeb.BillPayments.nextPaymentDetailsHdr, String.format("Date Picker label '%s' is not matching expected '%s'"
                    , datePickerLabel, LocaleWeb.BillPayments.nextPaymentDetailsHdr));
        } else {
            Assert.assertEquals(datePickerLabel.trim(), LocaleWeb.BillPayments.paymentDateHdr, String.format("Date Picker label '%s' is not matching expected '%s'"
                    , datePickerLabel, LocaleWeb.BillPayments.paymentDateHdr));
        }
        billPay.updatePaymentDateOfTransaction(referenceNumber, sDate);
    }


    @Override
    public void clickOnTakeOverPrimaryButton() throws Exception {
        takeover.clickOnPrimaryButton(takeOverPrimaryButtonXpath);
    }

    @Override
    public void clickOnMakeAnotherPaymentButton() throws Exception {
        waitForElementToPresentAndDisplayed(makeAnotherPaymentButtonXpath, AutomationData.WAIT_TIME_10S);
        common.scrollAndClickElement(makeAnotherPaymentButtonXpath);
    }

    @Override
    public void verifyBillPaymentStep2() throws Exception {
        takeover.verifyExitButtonOnStepX(2, takeOverCancelButtonXpath, LocaleWeb.BillPayments.cancelButtonLabel);
        takeover.verifyEditButtonOnStepX(2, takeOverEditButtonXpath, LocaleWeb.TakeoverThreeSteps.editButtonText);
        takeover.verifyPrimaryButtonOnStepX(2, takeOverPrimaryButtonXpath, LocaleWeb.BillPayments.continueButton, LocaleWeb.BillPayments.confirmBillPayment, LocaleWeb.BillPayments.allDoneButton);
        common.verifyPageTitle(LocaleWeb.BillPayments.makeAPaymentStep2PageTitle);
        String takeOverTileTxt = takeover.getModalTileOrBodyText(takeOverTitleXpath, AutomationData.WAIT_TIME_20S);
        Assert.assertEquals(takeOverTileTxt, LocaleWeb.BillPayments.billPaymentTitle,
                String.format("'%s' Expected title and Actual title '%s' not matching", LocaleWeb.BillPayments.billPaymentTitle, takeOverTileTxt));
        String takeOverContent = replaceNBSP(takeover.getModalTileOrBodyText(takeOverContentXpath, AutomationData.WAIT_TIME_20S));
        String amount = common.getCurrencyFormat(new BigDecimal(billPay.getBillPaymentTransactionAmount()));
        String paymentDate = common.getShortDateFormat(common.getDate(billPay.getBillPaymentDate()));
        common.verifyNonFormattedTxt(takeOverContent, billPay.getBillPaymentFromAccount());
        ArrayList<String> textToVerifyLst = new ArrayList<>();
        textToVerifyLst.add(LocaleWeb.BillPayments.youAreAboutToPay);
        textToVerifyLst.add(LocaleWeb.BillPayments.toColHdr);
        textToVerifyLst.add(LocaleWeb.BillPayments.fromColHdr);
        textToVerifyLst.add(amount);
        textToVerifyLst.add(paymentDate);
        if (billPay.getBillPaymentEndingValue() == null ||
                billPay.getBillPaymentEndingValue().equals("")) {
            textToVerifyLst.add(LocaleWeb.BillPayments.dateColHdr);
        } else {
            textToVerifyLst.add(LocaleWeb.BillPayments.startDateLabel);
            textToVerifyLst.add(billPay.getBillPaymentFrequency());
            textToVerifyLst.add(billPay.getBillPaymentEndingValue());
            textToVerifyLst.add(billPay.getBillPaymentEndingLabel());
        }
        for (String txtToVerify : textToVerifyLst) {
            Logger.logComment(String.format("Verifying '%s' Text on Step 2", txtToVerify));
            Assert.assertTrue(takeOverContent.contains(txtToVerify), String.format("'%s' expected text not seen on takeOver content '%s'", txtToVerify, takeOverContent));
        }
        WebElement payeeCard = findElementBy(takeOverPayeeCardXpath);
        //Validate the Payee Card on the Bill Payment Step
        validatePayeeCard(payeeCard, billPay.getBillPaymentToPayee(), billPay.getPayeeAccountNumber());
    }


    @Override
    public void verifyEditBillPaymentStep2(String referenceNumber) throws Exception {
        takeover.verifyExitButtonOnStepX(2, takeOverCancelButtonXpath, LocaleWeb.BillPayments.cancelButtonLabel);
        takeover.verifyEditButtonOnStepX(2, takeOverEditButtonXpath, LocaleWeb.TakeoverThreeSteps.editButtonText);
        takeover.verifyPrimaryButtonOnStepX(2, takeOverPrimaryButtonXpath, LocaleWeb.BillPayments.continueButton, LocaleWeb.BillPayments.confirmBillPayment, LocaleWeb.BillPayments.allDoneButton);
        common.verifyPageTitle(LocaleWeb.BillPayments.editAPaymentStep2PageTitle);
        String takeOverTileTxt = takeover.getModalTileOrBodyText(takeOverTitleXpath, AutomationData.WAIT_TIME_20S);
        Assert.assertEquals(takeOverTileTxt, LocaleWeb.BillPayments.editBillPaymentTitle,
                String.format("'%s' Expected title and Actual title '%s' not matching", LocaleWeb.BillPayments.editBillPaymentTitle, takeOverTileTxt));
        String takeOverContent = replaceNBSP(takeover.getModalTileOrBodyText(takeOverContentXpath, AutomationData.WAIT_TIME_20S));
        ArrayList<String> textToVerifyLst = new ArrayList<>();
        textToVerifyLst.add(LocaleWeb.BillPayments.youAreAboutToPay);
        textToVerifyLst.add(LocaleWeb.BillPayments.toColHdr);
        textToVerifyLst.add(LocaleWeb.BillPayments.fromColHdr);
        JSONObject transaction = billPay.getTransactionForConfirmationNumber(referenceNumber);
        String amount = common.getCurrencyFormat(new BigDecimal(billPay.getBillPaymentAmountFromTransaction(transaction)));
        String paymentDate = common.getShortDateFormat(common.getDate(billPay.getPaymentDateFromTransaction(transaction)));
        common.verifyNonFormattedTxt(takeOverContent, billPay.getFromAccountFromTransaction(transaction));
        textToVerifyLst.add(amount);
        textToVerifyLst.add(paymentDate);
        if (billPay.getPaymentEndingValueFromTransaction(transaction) == null ||
                billPay.getPaymentEndingValueFromTransaction(transaction).equals("")) {
            textToVerifyLst.add(LocaleWeb.BillPayments.dateColHdr);
        } else {
            textToVerifyLst.add(LocaleWeb.BillPayments.nextPaymentDetailsHdr);
            textToVerifyLst.add(billPay.getPaymentFrequencyFromTransaction(transaction));
            textToVerifyLst.add(billPay.getPaymentEndingValueFromTransaction(transaction));
            textToVerifyLst.add(billPay.getPaymentEndingLabelFromTransaction(transaction));
        }
        for (String txtToVerify : textToVerifyLst) {
            Logger.logComment(String.format("Verifying '%s' Text on Step 2", txtToVerify));
            Assert.assertTrue(takeOverContent.contains(txtToVerify), String.format("'%s' expected text not seen on takeOver content '%s'", txtToVerify, takeOverContent));
        }
        WebElement payeeCard = findElementBy(takeOverPayeeCardXpath);
        payeeCardValidationNoPaymentInfo(payeeCard, billPay.getToPayeeNameFromTransaction(transaction), billPay.getToPayeeAccountNumberFromTransaction(transaction));
    }



    @Override
    public void verifyAccountBalanceCardsFromAPI() throws Exception {
        String takeOverContent = replaceNBSP(takeover.getModalTileOrBodyText(takeOverContentXpath, AutomationData.WAIT_TIME_20S));
        Logger.logComment(String.format("Verifying '%s' Text on Step 3", LocaleWeb.BillPayments.newAccountBalanceHdr));
        Assert.assertTrue(takeOverContent.contains(LocaleWeb.BillPayments.newAccountBalanceHdr),
                String.format("'%s' expected text not seen on takeOver content '%s'", LocaleWeb.BillPayments.newAccountBalanceHdr, takeOverContent));
        String fromAccountNumber = getLast4Characters(billPay.getBillPaymentFromAccount().replaceAll("[^0-9]", ""));
        By fromAccountBalanceCard = By.xpath(String.format(fromAccountBalanceCardXpath, fromAccountNumber));
        waitForElementToPresentAndDisplayed(fromAccountBalanceCard, AutomationData.WAIT_TIME_60S);
        String fromCardTxt = replaceNBSP(findElementBy(fromAccountBalanceCard).getAttribute("innerText"));
        if (!billPay.getBillPaymentFromAccount().equals(billPay.getBillPaymentCreditCardAccount())) {
            BOS_Authentication.bosVerifyCredentialsAndAuthenticate();
            BOS_InitPayBill.bosInitPayBill();
            Map accountInfo = BOS_InitPayBill.getAccountsWithIndex(BOS_Base.Key.fromAccountList, Integer.parseInt(billPay.getBillPaymentFromAccountIndex()));
            String fromAccountBalance = (String) accountInfo.get(BOS_Base.Key.availableBalance);
            BigDecimal updatedFromBalance = new BigDecimal(fromAccountBalance);
            Logger.logComment(String.format("Verifying '%s' on FROM Account Balance Card on Step 3", common.getCurrencyFormat(updatedFromBalance)));
            Assert.assertTrue(fromCardTxt.contains(common.getCurrencyFormat(updatedFromBalance)), String.format("'%s' expected text not seen on takeOver content '%s'", fromCardTxt, common.getCurrencyFormat(updatedFromBalance)));
        }
        common.verifyNonFormattedTxt(fromCardTxt, billPay.getBillPaymentFromAccount());
    }

    @Override
    public void cancelHistoricalBillPayFromBOS() throws Exception {
        for (String referenceNumber : billPay.getAllPendingConfirmationNumbers()) {
            Logger.logWarning(String.format("'%s' Bill Pay ID was not cancelled by UI, cancelling using API", referenceNumber));
            BOS_CancelBillPayment.cancelBillPaymentBasedOnInstructionID(referenceNumber);
            billPay.updateStatusOfTransaction(referenceNumber, BillPaymentTransactions.TransactionStatus.CANCELLED.toString());
        }
    }

    @Override
    public void cancelScheduledBillPayFromBOS() throws Exception {
        for (String referenceNumber : billPay.getAllPendingConfirmationNumbers()) {
            Logger.logWarning(String.format("'%s' Bill Pay ID was not cancelled by UI, cancelling using API", referenceNumber));
            BOS_CancelScheduledPaymentsV02.cancelScheduledBillPayments(referenceNumber);
        }
    }

    @Override
    public void clickOnPayeeActivityLinkOnDetails() throws Exception {
        scrollToElement(UpcomingPaymentWeb.upcomingPaymentDetailsTitleXpath);
        waitForElementToPresentAndDisplayed(paymentActivityLinkXpath, AutomationData.WAIT_TIME_60S);
        findElementBy(paymentActivityLinkXpath).click();
    }

    @Override
    public void selectEndDateRadioButton() throws Exception {
        waitForElementToPresentAndDisplayed(endDateRadioXpath, AutomationData.WAIT_TIME_20S);
        findElementBy(endDateRadioXpath).click();
    }

    @Override
    public void selectBillPaymentEndDate(LocalDate sDate) throws Exception {
        waitForElementToPresentAndDisplayed(billPaymentEndDatePickerButtonXpath, AutomationData.WAIT_TIME_20S);
        findElementBy(billPaymentEndDatePickerButtonXpath).click();
        waitForElementToPresentAndDisplayed(paymentEndDatePickerShortTermXpath, AutomationData.WAIT_TIME_20S);
        DatePicker dp = new DatePicker(paymentEndDatePickerShortTermXpath, GlobalsWeb.leftArrowShortMedTerm, GlobalsWeb.rightArrowShortMedTerm,
                GlobalsWeb.selectableShortMedDate, GlobalsWeb.selectableShortMedAttribute, GlobalsWeb.datePickerCloseBtn, AutomationData.WAIT_TIME_5S);
        dp.shortMediumSelectDate(sDate);
        billPay.setBillPaymentEndingValue(common.getShortDateFormat(common.getDate(sDate)));
        billPay.setBillPaymentEndingLabel(LocaleWeb.BillPayments.endDateLabel);
        billPay.setBillPaymentEndDate(sDate);
        common.verifyTextByContainText(LocaleWeb.BillPayments.endDatePickerLabel);
    }

    @Override
    public void selectBillPaymentEndDateOnEditPage(String referenceNumber, LocalDate sDate) throws Exception {
        selectBillPaymentEndDate(sDate);
        billPay.updatePaymentEndingValueOfTransaction(referenceNumber, common.getShortDateFormat(common.getDate(sDate)));
        billPay.updatePaymentEndingLabelOfTransaction(referenceNumber, LocaleWeb.BillPayments.endDateLabel);
        billPay.updatePaymentEndDateOfTransaction(referenceNumber, sDate);
    }

    @Override
    public void selectNumberOfPaymentsRadioButton() throws Exception {
        waitForElementToPresentAndDisplayed(numberOfPaymentsRadioXpath, AutomationData.WAIT_TIME_20S);
        findElementBy(numberOfPaymentsRadioXpath).click();
        common.verifyTextByContainText(LocaleWeb.BillPayments.numberOfPayments);
    }

    @Override
    public void enterNumberOfPayments(String numberOfPayments) throws Exception {
        waitForElementToPresentAndDisplayed(maxNumberOfPaymentsInputXpath, AutomationData.WAIT_TIME_20S);
        Logger.logComment(String.format("Enter '%s' Number of Payments", numberOfPayments));
        ElementInLineErrors maxNumber = new ElementInLineErrors(maxNumberOfPaymentsXpath);
        clearTextWithBackSpace(maxNumberOfPaymentsInputXpath);
        maxNumber.sendTextToInput(maxNumberOfPaymentsInputXpath, numberOfPayments, WAIT_TIME_5S);
        billPay.setBillPaymentEndingValue(numberOfPayments);
        billPay.setBillPaymentEndingLabel(LocaleWeb.BillPayments.numberOfPayments);
        common.verifyTextByContainText(LocaleWeb.BillPayments.maxNumberOfPaymentsLabel);
    }

    @Override
    public void enterNumberOfPaymentsOnEditPayment(String referenceNumber, String numberOfPayments) throws Exception {
        enterNumberOfPayments(numberOfPayments);
        billPay.updatePaymentEndingValueOfTransaction(referenceNumber, numberOfPayments);
        billPay.updatePaymentEndingLabelOfTransaction(referenceNumber, LocaleWeb.BillPayments.numberOfPayments);
    }

    @Override
    public void selectNOEndingRadioButton() throws Exception {
        waitForElementToPresentAndDisplayed(noEndingRadioXpath, AutomationData.WAIT_TIME_20S);
        findElementBy(noEndingRadioXpath).click();
        billPay.setBillPaymentEndingValue(LocaleWeb.BillPayments.noEndingLabel);
        billPay.setBillPaymentEndingLabel(LocaleWeb.BillPayments.paymentWillEnd);
    }

    @Override
    public void selectNOEndingRadioButtonOnEditBillPayment(String referenceNumber) throws Exception {
        waitForElementToPresentAndDisplayed(noEndingRadioXpath, AutomationData.WAIT_TIME_20S);
        findElementBy(noEndingRadioXpath).click();
        billPay.updatePaymentEndingValueOfTransaction(referenceNumber, LocaleWeb.BillPayments.noEndingLabel);
        billPay.updatePaymentEndingLabelOfTransaction(referenceNumber, LocaleWeb.BillPayments.paymentWillEnd);
    }

    @Override
    public void verifyMandatoryFromAccountInLineError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(fromAccountXpath);
        waitForElementToPresentAndDisplayed(fromAccountXpath, AutomationData.WAIT_TIME_20S);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.BillPayments.fromMandatoryDropDownErr));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyMandatoryAmountInLineError() throws Exception {
        ElementInLineErrors amountInputBox = new ElementInLineErrors(amountXpath);
        waitForElementToPresentAndDisplayed(amountXpath, AutomationData.WAIT_TIME_20S);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.BillPayments.amountMandatoryError));
        amountInputBox.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyMaxAmountInLineError() throws Exception {
        ElementInLineErrors amountInputBox = new ElementInLineErrors(amountXpath);
        waitForElementToPresentAndDisplayed(amountXpath, AutomationData.WAIT_TIME_20S);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.BillPayments.maxAmountErr));
        amountInputBox.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyInsufficientAccountBalanceInLineError() throws Exception {
        ElementInLineErrors amountInputBox = new ElementInLineErrors(amountXpath);
        waitForElementToPresentAndDisplayed(amountXpath, AutomationData.WAIT_TIME_20S);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.BillPayments.insufficientAmountErr));
        amountInputBox.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyZeroAmountInLineError() throws Exception {
        ElementInLineErrors amountInputBox = new ElementInLineErrors(amountXpath);
        waitForElementToPresentAndDisplayed(amountXpath, AutomationData.WAIT_TIME_20S);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.BillPayments.zeroAmountErr));
        amountInputBox.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyInvalidAmountInLineError() throws Exception {
        ElementInLineErrors amountInputBox = new ElementInLineErrors(amountXpath);
        waitForElementToPresentAndDisplayed(amountXpath, AutomationData.WAIT_TIME_20S);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.BillPayments.invalidAmountErr));
        amountInputBox.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyMaxMinSelectableDate() throws Exception {
        waitForElementToPresentAndDisplayed(billPaymentDatePickerButtonXpath, AutomationData.WAIT_TIME_20S);
        findElementBy(billPaymentDatePickerButtonXpath).click();
        DatePicker dp = new DatePicker(paymentDatePickerShortTermXpath, GlobalsWeb.leftArrowShortMedTerm, GlobalsWeb.rightArrowShortMedTerm,
                GlobalsWeb.selectableShortMedDate, GlobalsWeb.selectableShortMedAttribute, GlobalsWeb.datePickerCloseBtn, AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(paymentDatePickerShortTermXpath, AutomationData.WAIT_TIME_20S);
        String earliestDate = dp.lastSelectableLongTermDate("left");
        waitForElementToPresentAndDisplayed(billPaymentDatePickerButtonXpath, AutomationData.WAIT_TIME_20S);
        findElementBy(billPaymentDatePickerButtonXpath).click();
        waitForElementToPresentAndDisplayed(paymentDatePickerShortTermXpath, AutomationData.WAIT_TIME_20S);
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
    public void clearDateField() throws Exception {
        waitForElementToPresentAndDisplayed(billPaymentDatePickerXpath, AutomationData.WAIT_TIME_20S);
        ElementInLineErrors amountInputBox = new ElementInLineErrors(billPaymentDatePickerXpath);
        amountInputBox.wipeOutText(billPaymentDatePickerInputXpath, AutomationData.WAIT_TIME_20S);
        amountInputBox.sendTab(billPaymentDatePickerInputXpath, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void verifyMandatoryDateInLineError() throws Exception {
        ElementInLineErrors dateField = new ElementInLineErrors(billPaymentDatePickerXpath);
        scrollToElement(new ByChained(billPaymentDatePickerXpath, helperTextXpath));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.BillPayments.dateMandatoryErr));
        dateField.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void enterBillPaymentDate(String sDate) throws Exception {
        ElementInLineErrors dateField = new ElementInLineErrors(billPaymentDatePickerXpath);
        waitForElementToPresentAndDisplayed(billPaymentDatePickerInputXpath, AutomationData.WAIT_TIME_20S);
        dateField.wipeOutText(billPaymentDatePickerInputXpath, AutomationData.WAIT_TIME_20S);
        dateField.sendTextToInput(billPaymentDatePickerInputXpath, sDate, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void verifyInvalidFormatDateInLineError() throws Exception {
        ElementInLineErrors dateField = new ElementInLineErrors(billPaymentDatePickerXpath);
        scrollToElement(new ByChained(billPaymentDatePickerXpath, helperTextXpath));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.BillPayments.invalidDateFormatErr));
        dateField.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyPastDateInLineError() throws Exception {
        ElementInLineErrors dateField = new ElementInLineErrors(billPaymentDatePickerXpath);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.BillPayments.paymentCannotBePastErr));
        dateField.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyPaymentDateGreaterThan30YrInLineError() throws Exception {
        ElementInLineErrors dateField = new ElementInLineErrors(billPaymentDatePickerXpath);
        scrollToElement(new ByChained(billPaymentDatePickerXpath, helperTextXpath));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.BillPayments.dateEarlierThan30YrErr));
        dateField.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyEndDateGreaterThan30YrInLineError() throws Exception {
        ElementInLineErrors dateField = new ElementInLineErrors(billPaymentEndDatePickerXpath);
        scrollToElement(new ByChained(billPaymentEndDatePickerXpath, helperTextXpath));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.BillPayments.dateEarlierThan30YrErr));
        dateField.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyRecurringPaymentDateCannotBeTodayOrPastInLineError(boolean isEditFlow) throws Exception {
        ElementInLineErrors dateField = new ElementInLineErrors(billPaymentDatePickerXpath);
        scrollToElement(new ByChained(billPaymentDatePickerXpath, helperTextXpath));
        List<String> errorTabText = new ArrayList<>();
        if (isEditFlow) {
            errorTabText.add(LocaleWeb.BillPayments.nextPaymentDateCannotBeTodayOrPastErr);
        } else {
            errorTabText.add(LocaleWeb.BillPayments.firstPaymentDateCannotBeTodayOrPastErr);
        }
        dateField.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyMandatoryFirstPaymentDateInLineError() throws Exception {
        ElementInLineErrors dateField = new ElementInLineErrors(billPaymentDatePickerXpath);
        scrollToElement(new ByChained(billPaymentDatePickerXpath, helperTextXpath));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.BillPayments.firstPaymentDateMandatoryErr));
        dateField.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyMandatoryEndDateInLineError() throws Exception {
        ElementInLineErrors toDropDown = new ElementInLineErrors(billPaymentEndDatePickerXpath);
        scrollToElement(new ByChained(billPaymentEndDatePickerXpath, helperTextXpath));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.BillPayments.endDateMandatoryErr));
        toDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void enterBillPaymentEndDate(LocalDate sDate) throws Exception {
        ElementInLineErrors dateField = new ElementInLineErrors(billPaymentEndDatePickerXpath);
        waitForElementToPresentAndDisplayed(billPaymentEndDatePickerInputXpath, AutomationData.WAIT_TIME_20S);
        dateField.wipeOutText(billPaymentEndDatePickerInputXpath, AutomationData.WAIT_TIME_60S);
        dateField.sendTextToInput(billPaymentEndDatePickerInputXpath, common.getDateString(sDate), AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void verifyInvalidEndDateInLineError(boolean isEditFlow) throws Exception {
        ElementInLineErrors endDate = new ElementInLineErrors(billPaymentEndDatePickerXpath);
        scrollToElement(new ByChained(billPaymentEndDatePickerXpath, helperTextXpath));
        List<String> errorTabText;
        if (isEditFlow) {
            errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.BillPayments.endDateNeedsToAfterNextPaymentDateErr));
        } else {
            errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.BillPayments.endDateNeedsToAfterFirstPaymentDateErr));
        }
        endDate.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyPaymentDateAfterEndDateInLineError(boolean isEditFlow) throws Exception {
        ElementInLineErrors endDate = new ElementInLineErrors(billPaymentDatePickerXpath);
        scrollToElement(new ByChained(billPaymentDatePickerXpath, helperTextXpath));
        List<String> errorTabText;
        if (isEditFlow) {
            errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.BillPayments.nextPaymentShouldBeAfterEndDateErr));
        } else {
            errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.BillPayments.firstPaymentShouldBeAfterEndDateErr));
        }
        endDate.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void enterAlphanumericBillPaymentEndDate() throws Exception {
        ElementInLineErrors endDateField = new ElementInLineErrors(billPaymentEndDatePickerXpath);

        waitForElementToPresentAndDisplayed(billPaymentEndDatePickerInputXpath, AutomationData.WAIT_TIME_20S);
        endDateField.wipeOutText(billPaymentEndDatePickerInputXpath, AutomationData.WAIT_TIME_20S);
        endDateField.sendTextToInput(billPaymentEndDatePickerInputXpath, "ABCDEFGH", AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void verifyInvalidFormatEndDateInLineError() throws Exception {
        ElementInLineErrors dateField = new ElementInLineErrors(billPaymentEndDatePickerXpath);
        scrollToElement(new ByChained(billPaymentEndDatePickerXpath, helperTextXpath));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.BillPayments.invalidDateFormatErr));
        dateField.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyMandatoryNumberOfPaymentsInLineError() throws Exception {
        ElementInLineErrors numberOfPayments = new ElementInLineErrors(maxNumberOfPaymentsXpath);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.BillPayments.noOfPaymentsMandatoryErr));
        numberOfPayments.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        String maxNumberPaymentsAmount = findElementBy(maxNumberOfPaymentsInputXpath).getAttribute("textContent");
        Assert.assertEquals(maxNumberPaymentsAmount, "", String.format("'%s' Actual Txt is not matching the Expected '%s'", maxNumberPaymentsAmount, ""));
    }

    @Override
    public void verifyInvalidNumberOfPaymentsInLineError() throws Exception {
        ElementInLineErrors toDropDown = new ElementInLineErrors(maxNumberOfPaymentsXpath);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.BillPayments.noOfPaymentsInvalidErr));
        toDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyAddPayeeTakeOver() throws Exception {
        Takeover addPayeeTakeOver = new Takeover(addPayeeTakeOverXpath, 1);
        String title = addPayeeTakeOver.getModalTileOrBodyText(addPayeeTakeOverTitleXpath, AutomationData.WAIT_TIME_20S);
        Assert.assertEquals(title.trim().toLowerCase(), LocaleWeb.BillPayments.addAPayee.toLowerCase(), String.format("'%s' Takeover title doesn't match '%s'", title, LocaleWeb.BillPayments.addAPayee));
        common.verifyPageTitle(LocaleWeb.BillPayments.addPayeePageTitle);
        WebElement searchPayee = addPayeeTakeOver.getElementFromModal(searchPayeeInputXpath);
        Assert.assertTrue(searchPayee.isDisplayed(), "Search Payee should be displayed");
        Assert.assertTrue(searchPayee.isEnabled(), "Search Payee should be enabled");
        String content = addPayeeTakeOver.getModalTileOrBodyText(addPayeeContentXpath, AutomationData.WAIT_TIME_20S);
        ArrayList<String> itemsToVerify = new ArrayList<>();
        itemsToVerify.add(LocaleWeb.BillPayments.searchPayeeLabel);
        itemsToVerify.add(LocaleWeb.BillPayments.searchPayeeCondition);
        for (String itemToVerify : itemsToVerify) {
            Assert.assertTrue(content.contains(itemToVerify), String.format("'%s' expected content is not seen on modal content '%s'", itemToVerify, content));
        }
        WebElement addPayee = addPayeeTakeOver.getElementFromModal(addPayeeButtonOnTakeOverXpath, AutomationData.WAIT_TIME_5S);
        WebElement cancelButton = addPayeeTakeOver.getElementFromModal(addPayeeCancelButtonOnTakeOverXpath);
        Assert.assertTrue(addPayee.isDisplayed(), "Add Payee should be displayed");
        Assert.assertTrue(cancelButton.isDisplayed(), "Cancel Button should be displayed");
    }

    @Override
    public void enterSearchPayeeChar(String inputTxt) throws Exception {
        Modal addPayeeModal = new Modal(addPayeeTakeOverXpath);
        WebElement searchInput = addPayeeModal.getElementFromModal(searchPayeeInputXpath, AutomationData.WAIT_TIME_60S);
        inputTxt.chars().mapToObj(i -> (char) i).forEach(c -> searchInput.sendKeys(c.toString()));
        String[] searchStringLst = inputTxt.split(" ");
        StringBuilder apiSearchString = new StringBuilder();
        int i = 0;
        for (String searchString : searchStringLst) {
            if (searchString.length() >= 3) {
                apiSearchString.append(" ").append(searchString, 0, 3);
            } else {
                apiSearchString.append(" ").append(searchString);
            }
            i++;
            //Only first 2 digits with Space are used in search
            if (i > 1) {
                break;
            }
        }
        payee.setPayeeSearchApiInput(apiSearchString.toString().trim());
        payee.setPayeeSearchInput(inputTxt);
    }

    @Override
    public void verifyPredictiveSearchResults(boolean countMatch) throws Exception {
        Modal addPayeeModal = new Modal(addPayeeTakeOverXpath);
        BOS_InitPayBill.bosInitPayBill();
        //API Name will have 3 characters
        List<Map> billerList = BOS_GetBillerList.bosGetBillerList(payee.getPayeeSearchApiInput());
        Logger.logComment("Biller List: " + billerList.size());
        List<WebElement> predictedList = addPayeeModal.getElementsFromModal(predictiveResponseListXpath, AutomationData.WAIT_TIME_20S);
        if (predictedList.size() != billerList.size()) {
            Thread.sleep(2000);
            predictedList = addPayeeModal.getElementsFromModal(predictiveResponseListXpath, AutomationData.WAIT_TIME_20S);
        }
        if (countMatch)
            Assert.assertEquals(predictedList.size(), billerList.size(), String.format("'%s' Expected Biller List size not matching actual '%s'", billerList.size(), predictedList.size()));
        //Payee Name can even have single character that will be highlighted
        //So PayeeName is needed here
        String[] searchArray = payee.getPayeeSearchInput().toLowerCase().split(" ");
        ArrayList<String> searchArrayLst = new ArrayList<>(Arrays.asList(searchArray));
        ArrayList<String> expectedPayeeArrayLst = new ArrayList<>();
        for (Map map : billerList) {
            String expectedPayeeName = (String) map.get(BOS_Base.Key.name);
            expectedPayeeArrayLst.add(expectedPayeeName.replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", "").toLowerCase().trim());
        }
        for (WebElement predictedPayee : predictedList) {
            scrollToElement(predictedPayee);
            String actualPayeeName = predictedPayee.getAttribute("innerText").replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", "").toLowerCase().trim();
            Logger.logComment(String.format("Verifying Payee Name '%s'", actualPayeeName));
            Assert.assertTrue(expectedPayeeArrayLst.contains(actualPayeeName), String.format("'%s' actual Payee not in expected Lst: '%s'", actualPayeeName, expectedPayeeArrayLst));
            List<WebElement> strongTxtElemArray = predictedPayee.findElements(By.xpath(".//strong"));
            for (WebElement strongTxtElem : strongTxtElemArray) {
                String strongTxt = strongTxtElem.getAttribute("innerText");
                Logger.logComment(String.format("Verifying Strong Txt: '%s'", strongTxt));
                Assert.assertTrue(searchArrayLst.contains(strongTxt.toLowerCase()), String.format("'%s' Strong Txt is not expected as per search string '%s'", strongTxt, searchArrayLst));
            }
        }
    }

    @Override
    public void clearSearchPayeeInput() throws Exception {
        Modal addPayeeModal = new Modal(addPayeeTakeOverXpath);
        WebElement searchInput = addPayeeModal.getElementFromModal(searchPayeeInputXpath, AutomationData.WAIT_TIME_60S);
        String existingValue = searchInput.getAttribute("value");
        existingValue.codePoints().forEach(c -> searchInput.sendKeys(Keys.BACK_SPACE));
        searchInput.clear();
    }

    @Override
    public void removeXCharFromPayeeInput(String numberOfChar) throws Exception {
        Modal addPayeeModal = new Modal(addPayeeTakeOverXpath);
        WebElement searchInput = addPayeeModal.getElementFromModal(searchPayeeInputXpath, AutomationData.WAIT_TIME_60S);
        for (int i = 0; i < Integer.parseInt(numberOfChar); i++) {
            searchInput.click();
            searchInput.sendKeys(Keys.END);
            searchInput.sendKeys(Keys.BACK_SPACE);
        }
        searchInput = addPayeeModal.getElementFromModal(searchPayeeInputXpath, AutomationData.WAIT_TIME_60S);
        String[] existingValue = searchInput.getAttribute("value").split(" ");
        StringBuilder apiSearchString = new StringBuilder();
        for (String searchString : existingValue) {
            if (searchString.length() >= 3) {
                apiSearchString.append(" ").append(searchString, 0, 3);
            }
        }
        payee.setPayeeSearchInput(searchInput.getAttribute("value"));
        payee.setPayeeSearchApiInput(apiSearchString.toString().trim());
    }

    @Override
    public void selectSearchedPayee() throws Exception {
        Modal addPayeeModal = new Modal(addPayeeTakeOverXpath);
        List<WebElement> predictedList = addPayeeModal.getElementsFromModal(predictiveResponseListXpath, AutomationData.WAIT_TIME_20S);
        for (WebElement predictedPayee : predictedList) {
            scrollToElement(predictedPayee);
            String actualPayeeName = replaceNBSP(predictedPayee.getAttribute("innerText")).toLowerCase().trim();
            if (actualPayeeName.equalsIgnoreCase(payee.getPayeeSearchInput())) {
                predictedPayee.click();
                break;
            }
        }
    }

    @Override
    public void enterPayeeAccountNumber(String accountNumber, boolean maskedPayee) throws Exception {
        waitForElementToPresentAndDisplayed(accountNumberInputXpath, AutomationData.WAIT_TIME_30S);
        Modal addPayeeModal = new Modal(addPayeeTakeOverXpath);
        addPayeeModal.verifyModalContainsTxtByPassedText(LocaleWeb.BillPayments.accountNumberLabel, AutomationData.WAIT_TIME_60S);
        addPayeeModal.getElementFromModal(accountNumberInfoIconXpath).click();
        waitForElementToPresentAndDisplayed(accountNumberPopOverXpath, AutomationData.WAIT_TIME_30S);
        String popOverTxt = findElementBy(accountNumberPopOverXpath).getAttribute("innerText").trim();
        waitForElementToPresentAndDisplayed(accountNumberPopOverCloseXpath, AutomationData.WAIT_TIME_30S);
        Assert.assertEquals(popOverTxt, LocaleWeb.BillPayments.accountNumberPopUpContent,
                String.format("'%s' popOver content doesn't contain expected txt '%s'", popOverTxt, LocaleWeb.BillPayments.accountNumberPopUpContent));
        findElementBy(accountNumberPopOverCloseXpath).click();
        waitForElementToPresentAndDisplayed(accountNumberInputXpath, AutomationData.WAIT_TIME_30S);
        addPayeeModal.getElementFromModal(accountNumberInputXpath).click();
        addPayeeModal.getElementFromModal(accountNumberInputXpath).clear();
        addPayeeModal.getElementFromModal(accountNumberInputXpath).sendKeys(accountNumber);
        payee.setPayeeAccountNumber(accountNumber);
        payee.setPayeeMasked(maskedPayee);
    }

    @Override
    public void enterPayeeNickName(String payeeNickName) throws Exception {
        waitForElementToPresentAndDisplayed(payeeNickNameInputXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToPresentAndDisplayed(nickNameHelperTextXpath, WAIT_TIME_5S);
        Takeover addPayeeTakeOver = new Takeover(addPayeeTakeOverXpath, 1);
        addPayeeTakeOver.verifyModalContainsTxtByPassedText(LocaleWeb.BillPayments.nickNameLabel, WAIT_TIME_5S);
        addPayeeTakeOver.getElementFromModal(payeeNickNameInputXpath).sendKeys(payeeNickName);
        payee.setPayeeNickName(payeeNickName);
    }


    @Override
    public void clickAddPayeeOnTakeOver() throws Exception {
        Takeover addPayeeTakeOver = new Takeover(addPayeeTakeOverXpath, 1);
        addPayeeTakeOver.clickOnPrimaryButton(addPayeeButtonOnTakeOverXpath);
    }


    @Override
    public void setPayeeBillerID(String payeeBillerID) throws Exception {
        payee.setPayeeBillerID(payeeBillerID);
    }

    @Override
    public void verifyPayeeDropDownList() throws Exception {
        List<Map> payeeList = BOS_GetCustomerPayeeList.getPayeeList();
        String name;
        String accountNumber;
        ArrayList<String> expectedPayeeList = new ArrayList<>();
        expectedPayeeList.add(LocaleWeb.BillPayments.chooseAPayee);
        for (Map expectedPayee : payeeList) {
            name = (String) expectedPayee.get(BOS_Base.Key.name);
            accountNumber = (String) expectedPayee.get(BOS_Base.Key.accountNumber);
            if (expectedPayee.get(BOS_Base.Key.nickName) != "") {
                name = (String) expectedPayee.get(BOS_Base.Key.nickName);
            }
            expectedPayeeList.add(String.format("%s - %s", name, accountNumber));
        }
        waitForElementToPresentAndDisplayed(payeeDropDownSelectXpath, AutomationData.WAIT_TIME_60S);
        Select payeeDropDown = new Select(takeover.getElementFromModal(payeeDropDownSelectXpath, AutomationData.WAIT_TIME_60S));
        List<WebElement> actualOptionsLst = payeeDropDown.getOptions();
        for (WebElement actualOption : actualOptionsLst) {
            scrollToElement(takeOverTitleXpath);
            String payeeName = actualOption.getText();
            Logger.logComment(String.format("Verifying Payee: '%s' ", payeeName));
            payeeDropDown.selectByVisibleText(payeeName);
            Assert.assertTrue(expectedPayeeList.contains(payeeName), String.format("Actual Payee '%s' is not in the api returned list '%s'", payeeName, expectedPayeeList));
        }
    }

    @Override
    public void selectChooseAPayee() throws Exception {
        scrollToElement(takeOverTitleXpath);
        waitForElementToPresentAndDisplayed(payeeDropDownXpath, AutomationData.WAIT_TIME_30S);
        Select payeeDropDown = new Select(takeover.getElementFromModal(payeeDropDownSelectXpath, AutomationData.WAIT_TIME_60S));
        payeeDropDown.selectByVisibleText(LocaleWeb.BillPayments.chooseAPayee);
    }

    @Override
    public void verifyPayeeMandatoryError() throws Exception {
        scrollToElement(takeOverTitleXpath);
        waitForElementToDisappearBy(takeOverPayeeCardXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(payeeDropDownSelectXpath, AutomationData.WAIT_TIME_30S);
        ElementInLineErrors dropDown = new ElementInLineErrors(payeeDropDownXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.BillPayments.payeeMandatoryError));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.BillPayments.payeeMandatoryError));
        dropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void clickOnEditPayment() throws Exception {
        takeover.clickOnEditButton(takeOverEditButtonXpath);
    }

    @Override
    public void verifyEditTakeOverStep1Values(String referenceNumber) throws Exception {
        waitForElementToPresentAndDisplayed(editPaymentPageTitleXpath, AutomationData.WAIT_TIME_60S);
        common.verifyPageTitle(LocaleWeb.BillPayments.editAPaymentStep1PageTitle);
        takeover.verifyExitButtonOnStepX(1, takeOverCancelButtonXpath, LocaleWeb.BillPayments.cancelButtonLabel);
        takeover.verifyPrimaryButtonOnStepX(1, takeOverPrimaryButtonXpath, LocaleWeb.BillPayments.continueButton, LocaleWeb.BillPayments.confirmBillPayment, LocaleWeb.BillPayments.allDoneButton);
        String takeOverContent = takeover.getModalTileOrBodyText(takeOverContentXpath, AutomationData.WAIT_TIME_20S);
        List<String> labels = new ArrayList<>();
        /* Verify the Details Modal Static Txt like "TO/AMOUNT"*/
        labels.add(LocaleWeb.BillPayments.amountColHdr);
        labels.add(LocaleWeb.BillPayments.mandatoryFieldTxt);
        labels.add(LocaleWeb.BillPayments.youArePayingToLabel);
        JSONObject transaction = billPay.getTransactionForConfirmationNumber(referenceNumber);
        //Details Modal will not show frequency and Next Payment date for Once scheduled transfers
        Logger.logComment(String.format("Verifying '%s' Text on Step-1", billPay.getFromAccountFromTransaction(transaction)));
        String frequency = billPay.getPaymentFrequencyFromTransaction(transaction);
        if (billPay.getPaymentFrequencyFromTransaction(transaction).equals(LocaleWeb.Frequency.freqOnce)) {
            labels.add(LocaleWeb.BillPayments.paymentDateHdr);
        } else {
            labels.add(LocaleWeb.BillPayments.nextPaymentDetailsHdr);
            labels.add(LocaleWeb.BillPayments.detailsModalFreqLbl);
            //FREQ Check
            Select freqElement = new Select(findElementBy(billPaymentFrequencyXpath));
            String displayedTxt = freqElement.getFirstSelectedOption().getText();
            Logger.logComment(String.format("Verifying '%s' Text on Step-1", frequency));
            Assert.assertTrue(displayedTxt.contains(frequency), String.format(
                    "'%s' Frequency Txt is not as expected '%s'", displayedTxt, frequency));
        }
        for (String label : labels) {
            Assert.assertTrue(takeOverContent.contains(label),
                    String.format("TakeOver content '%s' doesn't contain expected Txt '%s'", takeOverContent, label));
        }
        /* Verify the Details Modal Title*/
        String takeOverTitle = takeover.getModalTileOrBodyText(takeOverTitleXpath, AutomationData.WAIT_TIME_20S).trim();
        Assert.assertEquals(takeOverTitle, LocaleWeb.BillPayments.editBillPaymentTitle, String.format(
                "Actual Title '%s' does not match the  expected Title '%s'", takeOverTitle, LocaleWeb.BillPayments.editBillPaymentTitle));
        /* Verify the Edit Payment values from the table
         * Next Payment Date value
         * Amount Value
         * FROM and TO Accounts*/
        //TO Account Check
        WebElement payeeCard = findElementBy(takeOverPayeeCardXpath);
        String payeeName = billPay.getToPayeeNameFromTransaction(transaction);
        if (payeeName.contains("(")) {
            String fullPayeeName = billPay.getToPayeeNameFromTransaction(transaction);
            payeeName = fullPayeeName.split("\\(")[0];
            Logger.logComment(payeeName);
        }
        payeeCardValidationNoPaymentInfo(payeeCard, payeeName.trim(), billPay.getToPayeeAccountNumberFromTransaction(transaction));
        //FROM Account Check
        common.verifyNonFormattedTxt(takeOverContent, billPay.getFromAccountFromTransaction(transaction));
        //AMOUNT Check
        WebElement amount = takeover.getElementFromModal(amountNodeVisibleXpath);
        String expectedAmount = billPay.getBillPaymentAmountFromTransaction(transaction);
        common.verifyNonFormattedTxt(amount.getAttribute("value"), expectedAmount);
        //Next Payment Date Check
        waitForElementToPresentAndDisplayed(datePickerLabelXpath, AutomationData.WAIT_TIME_60S);
        String date = findElementBy(datePickerInputXpath).getAttribute("value");
        String expectedDate = common.getFullDateFormat(common.getDate(billPay.getPaymentDateFromTransaction(transaction)));
        Logger.logComment(String.format("Verifying '%s' Text on Edit Payment Step-1", expectedDate));
        Assert.assertEquals(date, expectedDate, String.format(
                "'%s' Date Txt is not as expected '%s'", date, expectedDate));
    }

    @Override
    public void verifyPaymentEndingOnEDITTakeOver(String referenceNumber) throws Exception {
        JSONObject transaction = billPay.getTransactionForConfirmationNumber(referenceNumber);
        String endingValue;
        if (billPay.getPaymentEndingLabelFromTransaction(transaction).equals(LocaleWeb.BillPayments.endDateLabel)) {
            Assert.assertTrue(checkCheckboxCheckedStatus(endDateRadioInputXpath));
            endingValue = findElementBy(billPaymentEndDatePickerInputXpath).getAttribute("value");
            String expectedEndDate = common.getFullDateFormat(common.getDate(billPay.getPaymentEndDateFromTransaction(transaction)));
            Assert.assertEquals(endingValue, expectedEndDate,
                    String.format("'%s' Expected Date not matching Actual Date '%s'", expectedEndDate, endingValue));
        } else if (billPay.getPaymentEndingLabelFromTransaction(transaction).equals(LocaleWeb.BillPayments.numberOfPayments)) {
            Assert.assertTrue(checkCheckboxCheckedStatus(numberOfPaymentsRadioInputXpath));
            endingValue = findElementBy(maxNumberOfPaymentsInputXpath).getAttribute("value");
            Assert.assertEquals(endingValue, billPay.getPaymentEndingValueFromTransaction(transaction),
                    String.format("'%s' Expected ending not matching Actual ending '%s'", billPay.getPaymentEndingValueFromTransaction(transaction), endingValue));
        } else {
            Assert.assertTrue(checkCheckboxCheckedStatus(noEndingRadioInputXpath));
        }
    }

    @Override
    public void clearAmountField() throws Exception {
        waitForElementToPresentAndDisplayed(amountInputXpath, AutomationData.WAIT_TIME_20S);
        ElementInLineErrors amountInputBox = new ElementInLineErrors(amountXpath);
        amountInputBox.wipeOutText(amountInputXpath, AutomationData.WAIT_TIME_20S);
        amountInputBox.sendTab(amountInputXpath, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void clickOnTakeOverExit() throws Exception {
        takeover.clickOnExitButton(takeOverCancelButtonXpath);
    }

    @Override
    public void clickOnTakeOverLeave() throws Exception {
        waitForElementToPresentAndDisplayed(takeoverConfirmCancellationLeaveButtonBy, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(takeoverConfirmCancellationLeaveButtonBy);
    }

    @Override
    public void clickOnTakeOverStay() throws Exception {
        waitForElementToPresentAndDisplayed(takeoverConfirmCancellationStayButtonBy, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(takeoverConfirmCancellationStayButtonBy);
    }

    @Override
    public void clearENDDateField() throws Exception {
        waitForElementToPresentAndDisplayed(billPaymentEndDatePickerInputXpath, AutomationData.WAIT_TIME_20S);
        ElementInLineErrors amountInputBox = new ElementInLineErrors(billPaymentEndDatePickerXpath);
        amountInputBox.wipeOutText(billPaymentEndDatePickerInputXpath, AutomationData.WAIT_TIME_20S);
        amountInputBox.sendTab(billPaymentEndDatePickerInputXpath, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void selectBankAccFromAccountOnBillPayment(int accountIndex) throws Exception {
        List<Map> accountsFrom = BOS_InitPayBill.getAccountsWithCondition(BOS_Base.Key.fromAccountList, "CAD", "BANK_ACCOUNT");
        Assert.assertTrue(accountsFrom.size() >= accountIndex, String.format("Need at least '%s' Account available to Payment From: CAD BANK_ACCOUNT", accountIndex));
        waitForElementToPresentAndDisplayed(fromAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(fromAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        //SendKeys Blank to SelectBox to trigger the events
        findElementBy(fromAccountSelectXpath).sendKeys("");
        Select fromAccount = new Select(findElementBy(fromAccountSelectXpath));
        int index = Integer.parseInt((String) accountsFrom.get(accountIndex).get(BOS_Base.Key.accountFromIndex));
        fromAccount.selectByIndex(index + 1);
        String[] displayedTxt = fromAccount.getFirstSelectedOption().getAttribute("innerText").split(" ");
        billPay.setBillPaymentFromAccount(displayedTxt[0]);
        billPay.setBillPaymentFromAccountBalance(displayedTxt[displayedTxt.length - 1].trim());
        billPay.setBillPaymentFromAccountIndex((String) accountsFrom.get(accountIndex).get(BOS_Base.Key.accountFromIndex));
    }

    @Override
    public void selectCCFromAccountOnBillPay(int accountIndex) throws Exception {
        List<Map> accountsFrom = BOS_InitPayBill.getAccountsWithCondition(BOS_Base.Key.fromAccountList, "CAD", "CREDIT_CARD");
        Assert.assertTrue(accountsFrom.size() >= accountIndex, String.format("Need at least '%s' Account available to Payment From: CAD CREDIT_CARD", accountIndex));
        waitForElementToPresentAndDisplayed(fromAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(fromAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        //SendKeys Blank to SelectBox to trigger the events
        findElementBy(fromAccountSelectXpath).sendKeys("");
        Select fromAccount = new Select(findElementBy(fromAccountSelectXpath));
        int index = Integer.parseInt((String) accountsFrom.get(accountIndex).get(BOS_Base.Key.accountFromIndex));
        String funds = (String) accountsFrom.get(accountIndex).get(BOS_Base.Key.availableBalance);
        fromAccount.selectByIndex(index + 1);
        waitForElementToPresentAndDisplayed(creditCardFeeHighlightXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToPresentAndDisplayed(availableFundsCardXpath, AutomationData.WAIT_TIME_30S);
        String availableFunds = replaceNBSP(findElementBy(availableFundsCardXpath).getText()).trim();
        funds = common.getCurrencyFormat(new BigDecimal(funds));
        String expectedAvailableFunds = String.format(LocaleWeb.BillPayments.availableBalance, funds).trim();
        Assert.assertTrue(availableFunds.contains(expectedAvailableFunds), String.format("'%s' expected text not seen on Bill Payment Step-1 '%s'", expectedAvailableFunds, availableFunds));
        String feeTxt = findElementBy(creditCardFeeHighlightXpath).getText();
        ArrayList<String> textToVerifyLst = new ArrayList<>();
        textToVerifyLst.add(LocaleWeb.BillPayments.feesQuestionTxt);
        textToVerifyLst.add(LocaleWeb.BillPayments.feeCardTxt);
        textToVerifyLst.add(LocaleWeb.BillPayments.feeCardTxt2);
        textToVerifyLst.add(LocaleWeb.BillPayments.feeCardTxt3);
        for (String txtToVerify : textToVerifyLst) {
            Logger.logComment(String.format("Verifying '%s' Text on Step 1", txtToVerify));
            Assert.assertTrue(feeTxt.contains(txtToVerify), String.format("'%s' expected text not seen on Bill Payment Step-1 content '%s'", txtToVerify, feeTxt));
        }
        waitForElementToPresentAndDisplayed(availableFundsInfoXpath, AutomationData.WAIT_TIME_30S);
        findElementBy(availableFundsInfoXpath).click();
        waitForElementToPresentAndDisplayed(availableFundsInfoTxtXpath, AutomationData.WAIT_TIME_30S);
        String balanceInfoTxt = findElementBy(availableFundsInfoTxtXpath).getText();
        waitForElementToPresentAndDisplayed(availableFundsInfoCloseXpath, AutomationData.WAIT_TIME_30S);
        findElementBy(availableFundsInfoCloseXpath).click();
        Logger.logComment(String.format("Verifying '%s' txt on info screen", LocaleWeb.AccountTransfers.availableBalanceInfo));
        Assert.assertTrue(balanceInfoTxt.contains(LocaleWeb.BillPayments.availableBalanceInfo), String.format("'%s' expected text not seen in actual txt '%s'"
                , LocaleWeb.BillPayments.availableBalanceInfo, balanceInfoTxt));
        String[] displayedTxt = fromAccount.getFirstSelectedOption().getAttribute("innerText").split(" ");
        billPay.setBillPaymentFromAccount(displayedTxt[0]);
        billPay.setBillPaymentFromAccountBalance(displayedTxt[displayedTxt.length - 1].trim());
        billPay.setBillPaymentFromAccountIndex((String) accountsFrom.get(accountIndex).get(BOS_Base.Key.accountFromIndex));
        billPay.setBillPaymentCreditCardAccount(displayedTxt[0]);
    }

    @Override
    public void selectLOCFromAccountOnBillPay(int accountIndex) throws Exception {
        List<Map> accountsFrom = BOS_InitPayBill.getAccountsWithCondition(BOS_Base.Key.fromAccountList, "CAD", "LOAN_ACCOUNT");
        Assert.assertTrue(accountsFrom.size() >= accountIndex, String.format("Need at least '%s' Account available to Payment From: CAD LOAN_ACCOUNT", accountIndex));
        waitForElementToPresentAndDisplayed(fromAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(fromAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        //SendKeys Blank to SelectBox to trigger the events
        findElementBy(fromAccountSelectXpath).sendKeys("");
        Select fromAccount = new Select(findElementBy(fromAccountSelectXpath));
        int index = Integer.parseInt((String) accountsFrom.get(accountIndex).get(BOS_Base.Key.accountFromIndex));
        String funds = (String) accountsFrom.get(accountIndex).get(BOS_Base.Key.availableBalance);
        fromAccount.selectByIndex(index + 1);
        waitForElementToPresentAndDisplayed(locInterestHighlightXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToPresentAndDisplayed(availableFundsCardXpath, AutomationData.WAIT_TIME_30S);
        String availableFunds = replaceNBSP(findElementBy(availableFundsCardXpath).getText()).trim();
        funds = common.getCurrencyFormat(new BigDecimal(funds));
        String expectedAvailableFunds = String.format(LocaleWeb.BillPayments.availableBalance, funds).trim();
        Assert.assertTrue(availableFunds.contains(expectedAvailableFunds), String.format("'%s' expected text not seen on Bill Payment Step-1 '%s'", expectedAvailableFunds, availableFunds));
        String feeTxt = findElementBy(locInterestHighlightXpath).getText();
        ArrayList<String> textToVerifyLst = new ArrayList<>();
        textToVerifyLst.add(LocaleWeb.BillPayments.interestQuestionTxt);
        textToVerifyLst.add(LocaleWeb.BillPayments.interestCardTxt);
        for (String txtToVerify : textToVerifyLst) {
            Logger.logComment(String.format("Verifying '%s' Text on Step 1", txtToVerify));
            Assert.assertTrue(feeTxt.contains(txtToVerify), String.format("'%s' expected text not seen on Bill Payment Step-1 LOC content '%s'", txtToVerify, feeTxt));
        }
        waitForElementToPresentAndDisplayed(availableFundsInfoXpath, AutomationData.WAIT_TIME_30S);
        findElementBy(availableFundsInfoXpath).click();
        waitForElementToPresentAndDisplayed(availableFundsInfoTxtXpath, AutomationData.WAIT_TIME_30S);
        String balanceInfoTxt = findElementBy(availableFundsInfoTxtXpath).getText();
        waitForElementToPresentAndDisplayed(availableFundsInfoCloseXpath, AutomationData.WAIT_TIME_30S);
        findElementBy(availableFundsInfoCloseXpath).click();
        Logger.logComment(String.format("Verifying '%s' txt on info screen", LocaleWeb.AccountTransfers.availableBalanceInfo));
        Assert.assertTrue(balanceInfoTxt.contains(LocaleWeb.BillPayments.availableBalanceInfo), String.format("'%s' expected text not seen in actual txt '%s'"
                , LocaleWeb.BillPayments.availableBalanceInfo, balanceInfoTxt));
        String[] displayedTxt = fromAccount.getFirstSelectedOption().getAttribute("innerText").split(" ");
        billPay.setBillPaymentFromAccount(displayedTxt[0]);
        billPay.setBillPaymentFromAccountBalance(displayedTxt[displayedTxt.length - 1].trim());
        billPay.setBillPaymentFromAccountIndex((String) accountsFrom.get(accountIndex).get(BOS_Base.Key.accountFromIndex));
        billPay.setBillPaymentCreditCardAccount(displayedTxt[0]);
    }

    @Override
    public void verifyStep1OriginalValuesOnEDITClickOnStep2() throws Exception {
        WebElement payeeCard = findElementBy(takeOverPayeeCardXpath);
        //Validate the Payee Card on the Bill Payment Step
        String payeeCardText = validatePayeeCard(payeeCard, billPay.getBillPaymentToPayee(), billPay.getPayeeAccountNumber());
        validatePayeeLastPaymentNote(payeeCardText, billPay.getBillPaymentToPayee(),billPay.getPayeeLastPaymentDate(), billPay.getPayeeLastPaymentAmount()
                , billPay.getPayeeNextPaymentDate(), billPay.getPayeeNextPaymentAmount());
        waitForElementToPresentAndDisplayed(fromAccountSelectXpath, AutomationData.WAIT_TIME_60S);
        Select fromSelectBox = new Select(findElementBy(fromAccountSelectXpath));
        String displayedTxt = fromSelectBox.getFirstSelectedOption().getText();
        Logger.logComment(String.format("Verifying '%s' Text on Step-1", billPay.getBillPaymentFromAccount()));
        Assert.assertTrue(displayedTxt.contains(billPay.getBillPaymentFromAccount()), String.format(
                "'%s' From Txt is not as expected '%s'", displayedTxt, billPay.getBillPaymentFromAccount()));
        Logger.logComment(String.format("Verifying '%s' Text on Step-1", billPay.getBillPaymentFromAccountBalance()));
        Assert.assertTrue(displayedTxt.contains(billPay.getBillPaymentFromAccountBalance()), String.format(
                "'%s' Button Txt is not as expected '%s'", displayedTxt, billPay.getBillPaymentFromAccountBalance()));
        waitForElementToPresentAndDisplayed(amountNodeVisibleXpath, AutomationData.WAIT_TIME_60S);
        String amount = replaceNBSP(findElementBy(amountNodeVisibleXpath).getAttribute("value"));
        String expectedAmount = replaceNBSP(common.getCurrencyFormat(new BigDecimal(billPay.getBillPaymentTransactionAmount())));
        Logger.logComment(String.format("Verifying '%s' Text on Step-1", expectedAmount));
        Assert.assertEquals(amount, expectedAmount, String.format(
                "'%s' Amount Txt is not as expected '%s'", amount, expectedAmount));
        waitForElementToPresentAndDisplayed(billPaymentFrequencyXpath, AutomationData.WAIT_TIME_60S);
        Select freqElement = new Select(findElementBy(billPaymentFrequencyXpath));
        displayedTxt = freqElement.getFirstSelectedOption().getText();
        Logger.logComment(String.format("Verifying '%s' Text on Step-1", billPay.getBillPaymentFrequency()));
        Assert.assertTrue(displayedTxt.contains(billPay.getBillPaymentFrequency()), String.format(
                "'%s' Frequency Txt is not as expected '%s'", displayedTxt, billPay.getBillPaymentFrequency()));
        verifyBillPaymentDateOnStep1();
    }

    @Override
    public void verifyBillPaymentDateOnStep1() throws Exception {
        waitForElementToPresentAndDisplayed(datePickerLabelXpath, AutomationData.WAIT_TIME_60S);
        String date = findElementBy(datePickerInputXpath).getAttribute("value");
        String expectedDate = common.getFullDateFormat(common.getDate(billPay.getBillPaymentDate()));
        Logger.logComment(String.format("Verifying '%s' payment date on Step-1", expectedDate));
        Assert.assertEquals(date, expectedDate, String.format(
                "'%s' payment date is not as expected '%s'", date, expectedDate));
    }

    @Override
    public void verifyBillPaymentStep1() throws Exception {
        takeover.isModalOpen(AutomationData.WAIT_TIME_60S);
        common.verifyPageTitle(LocaleWeb.BillPayments.makeAPaymentStep1PageTitle);
        waitForElementToPresentAndDisplayed(takeOverPayeeCardXpath, AutomationData.WAIT_TIME_20S);
        takeover.verifyExitButtonOnStepX(1, takeOverCancelButtonXpath, LocaleWeb.BillPayments.cancelButtonLabel);
        takeover.verifyPrimaryButtonOnStepX(1, takeOverPrimaryButtonXpath, LocaleWeb.BillPayments.continueButton, LocaleWeb.BillPayments.confirmBillPayment, LocaleWeb.BillPayments.allDoneButton);
        String takeOverTileTxt = takeover.getModalTileOrBodyText(takeOverTitleXpath, AutomationData.WAIT_TIME_20S);
        Assert.assertEquals(takeOverTileTxt, LocaleWeb.BillPayments.billPaymentTitle,
                String.format("'%s' Expected title and Actual title '%s' not matching", LocaleWeb.BillPayments.billPaymentTitle, takeOverTileTxt));
        String takeOverContent = replaceNBSP(takeover.getModalTileOrBodyText(takeOverContentXpath, AutomationData.WAIT_TIME_20S));
        ArrayList<String> textToVerifyLst = new ArrayList<>();
        textToVerifyLst.add(LocaleWeb.BillPayments.mandatoryFieldTxt);
        textToVerifyLst.add(LocaleWeb.BillPayments.payeeColHdr);
        textToVerifyLst.add(LocaleWeb.BillPayments.amountColHdr);
        textToVerifyLst.add(LocaleWeb.BillPayments.frequencyColHdr);
        textToVerifyLst.add(LocaleWeb.BillPayments.paymentDateHdr);
        textToVerifyLst.add(LocaleWeb.BillPayments.fromAccountHdr);
        textToVerifyLst.add(LocaleWeb.BillPayments.headsUPTitle);
        textToVerifyLst.add(LocaleWeb.BillPayments.enoughMoneyInAccountTxt);
        for (String txtToVerify : textToVerifyLst) {
            Logger.logComment(String.format("Verifying '%s' Text on Bill Payment Step 1", txtToVerify));
            Assert.assertTrue(takeOverContent.contains(txtToVerify), String.format("'%s' expected text not seen on takeOver content '%s'", txtToVerify, takeOverContent));
        }
        WebElement payeeCard = findElementBy(takeOverPayeeCardXpath);
        //Validate the Payee Card on the Bill Payment Step
        String payeeCardText = validatePayeeCard(payeeCard, billPay.getBillPaymentToPayee(), billPay.getPayeeAccountNumber());
        validatePayeeLastPaymentNote(payeeCardText, billPay.getBillPaymentToPayee(), billPay.getPayeeLastPaymentDate(), billPay.getPayeeLastPaymentAmount()
                , billPay.getPayeeNextPaymentDate(), billPay.getPayeeNextPaymentAmount());
    }

    @Override
    public void verifyLastDayOfMonthHeadsUpTxt() throws Exception {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(DefaultTimeZone);
        calendar.set(Calendar.MONTH, billPay.getBillPaymentDate().getMonthValue() - 1);
        calendar.set(Calendar.DATE, calendar.getActualMaximum(Calendar.DATE));
        Date lastDate = calendar.getTime();
        Date transferDate = common.getDate(billPay.getBillPaymentDate());
        if (DateTimeComparator.getDateOnlyInstance().compare(lastDate, transferDate) == 0) {
            waitForElementToPresentAndDisplayed(headsUpTitleXpath, AutomationData.WAIT_TIME_20S);
            waitForElementToPresentAndDisplayed(lastDayOfMonthHeadsUpTxtXpath, AutomationData.WAIT_TIME_30S);
            common.verifyTextByContainText(LocaleWeb.BillPayments.paymentSentLastDayMonthTxt);
        }
    }

    @Override
    public void enterDuplicatePayeeNickNameOnAddPayee() throws Exception {
        makeAPayment.bosGetPayeeList();
        List<Map> payeeList = BOS_GetCustomerPayeeList.getPayeeList();
        String payeeNickName = "";
        for (Map payee : payeeList) {
            payeeNickName = (String) payee.get(BOS_Base.Key.nickName);
            if (payeeNickName.length() > 0) {
                break;
            }
        }
        waitForElementToPresentAndDisplayed(payeeNickNameInputXpath, AutomationData.WAIT_TIME_30S);
        Takeover addPayeeModal = new Takeover(addPayeeTakeOverXpath, 1);
        addPayeeModal.verifyModalContainsTxtByPassedText(LocaleWeb.BillPayments.nickNameLabel, AutomationData.WAIT_TIME_60S);
        addPayeeModal.getElementFromModal(payeeNickNameInputXpath).clear();
        addPayeeModal.getElementFromModal(payeeNickNameInputXpath).sendKeys(payeeNickName);
    }

    @Override
    public void verifyInvalidNickNameInLineError() throws Exception {
        ElementInLineErrors accountNumber = new ElementInLineErrors(payeeNickNameXpath);
        waitForElementToPresentAndDisplayed(payeeNickNameInputXpath, AutomationData.WAIT_TIME_20S);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.BillPayments.invalidNickNameErr));
        accountNumber.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void clickOnPreAuthPaymentLink() throws Exception {
        waitForElementToPresentAndDisplayed(preAuthPaymentLearMoreLinkXpath, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(preAuthPaymentLearMoreLinkXpath);
    }

    @Override
    public void verifyPreAuthPaymentLinkNavigation() throws Exception {
        clickOnPreAuthPaymentLink();
        verifyLinkNavigation(powerSwitchWebUrl);
    }

    @Override
    public void selectPayeeFromDropDownOnTakeOver(int payeeIndex) throws Exception {
        List<Map> payeeList = BOS_GetCustomerPayeeList.getPayeeList();
        String lastPaymentAmount = null;
        String lastPaymentDate = null;
        String nextPaymentAmount = null;
        String nextPaymentDate = null;
        Assert.assertTrue(payeeList.size() >= payeeIndex, String.format("Need at least '%s' Payees", payeeIndex));
        String payeeName = (String) payeeList.get(payeeIndex).get(BOS_Base.Key.name);
        String accountNumber = (String) payeeList.get(payeeIndex).get(BOS_Base.Key.accountNumber);
        if (payeeList.get(payeeIndex).containsKey(BOS_Base.Key.lastPaymentDate)) {
            lastPaymentAmount = (String) payeeList.get(payeeIndex).get(BOS_Base.Key.lastPaymentAmount);
            lastPaymentDate = (String) payeeList.get(payeeIndex).get(BOS_Base.Key.lastPaymentDate);
        }
        if (payeeList.get(payeeIndex).containsKey(BOS_Base.Key.nextPaymentDate)) {
            nextPaymentAmount = (String) payeeList.get(payeeIndex).get(BOS_Base.Key.nextPaymentAmount);
            nextPaymentDate = (String) payeeList.get(payeeIndex).get(BOS_Base.Key.nextPaymentDate);
        }
        waitForElementToPresentAndDisplayed(payeeDropDownXpath, AutomationData.WAIT_TIME_30S);
        Select payeeDropDown = new Select(takeover.getElementFromModal(payeeDropDownSelectXpath, AutomationData.WAIT_TIME_60S));
        String name = payeeName;
        if (payeeList.get(payeeIndex).get(BOS_Base.Key.nickName) != "") {
            name = (String) payeeList.get(payeeIndex).get(BOS_Base.Key.nickName);
            payeeName = String.format("%s (%s)", payeeName, payeeList.get(payeeIndex).get(BOS_Base.Key.nickName));
        }
        payeeDropDown.selectByVisibleText(String.format("%s - %s", name, accountNumber));
        billPay.setBillPaymentToPayee(payeeName);
        billPay.setPayeeAccountNumber(accountNumber);
        billPay.setPayeeLastPaymentAmount(lastPaymentAmount);
        billPay.setPayeeLastPaymentDate(lastPaymentDate);
        billPay.setPayeeNextPaymentAmount(nextPaymentAmount);
        billPay.setPayeeNextPaymentDate(nextPaymentDate);
    }

    @Override
    public void verifyErrorPageBillPaymentStep3(String errorCode, String errorTxt, String errorHdr) throws Exception {
        waitForElementToPresentAndDisplayed(transferErrorImgXpath, AutomationData.WAIT_TIME_60S);
        common.verifyPageTitle(LocaleWeb.BillPayments.errorSomethingWentWrongPageTitle);
        String takeOverTileTxt = takeover.getModalTileOrBodyText(takeOverTitleXpath, AutomationData.WAIT_TIME_20S);
        Assert.assertEquals(takeOverTileTxt, LocaleWeb.BillPayments.billPaymentTitle,
                String.format("'%s' Expected title and Actual title '%s' not matching", LocaleWeb.BillPayments.billPaymentTitle, takeOverTileTxt));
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
    public void clickOnBackToBillPaymentsButton() throws Exception {
        waitForElementToPresentAndDisplayed(backToBillPaymentsXpath, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(backToBillPaymentsXpath);
    }

    @Override
    public void clickOnCancelButtonOnAddPayee() throws Exception {
        Takeover addPayeeTakeOver = new Takeover(addPayeeTakeOverXpath, 1);
        addPayeeTakeOver.clickOnExitButton(addPayeeCancelButtonOnTakeOverXpath);
    }

    @Override
    public void clickOnLeaveButtonOnExitAddPayee() throws Exception {
        waitForElementToPresentAndDisplayed(exitAddPayeeBannerXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(exitAddPayeeBannerXpath, leaveButtonBannerXpath), AutomationData.WAIT_TIME_10S);
        waitForElementToPresentAndDisplayed(new ByChained(exitAddPayeeBannerXpath, stayButtonBannerXpath), AutomationData.WAIT_TIME_10S);
        String bannerTxt = findElementBy(exitAddPayeeBannerXpath).getAttribute("innerText");
        Logger.logComment(String.format("Verifying '%s' on Banner", LocaleWeb.AccountTransfers.exitBannerHdr));
        Assert.assertTrue(bannerTxt.contains(LocaleWeb.AccountTransfers.exitBannerHdr), String.format("'%s' actual title not matching expected '%s'", bannerTxt, LocaleWeb.AccountTransfers.exitBannerHdr));
        Logger.logComment(String.format("Verifying '%s' on Banner", LocaleWeb.AccountTransfers.exitBannerTxt));
        Assert.assertTrue(bannerTxt.contains(LocaleWeb.AccountTransfers.exitBannerTxt), String.format("'%s' actual txt not matching expected '%s'", bannerTxt, LocaleWeb.AccountTransfers.exitBannerTxt));
        common.scrollAndClickElement(new ByChained(exitAddPayeeBannerXpath, leaveButtonBannerXpath));
    }

    @Override
    public void verifyOpenAnAccountStateLandingPage() throws Exception {
        waitForElementToPresentAndDisplayed(openAnAccountEmptyStateImageXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(openNewAccountButtonXpath, AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(openAnAccountEmptyStateTitleXpath, AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(openAnAccountEmptyStateBodyXpath, AutomationData.WAIT_TIME_5S);
    }

    @Override
    public void verifyContentForBillPymtLandingPageSBCreditCardLogin() throws Exception {
        Logger.logAction("Verifying the Content for Bill Payment Landing Page for SB Credit Card Login");
        //Page-Title text
        waitForAnElementPresenceToBeLocatedBy(billPaymentsPageTitle,AutomationData.WAIT_TIME_20S);
        accountSummary.verifyTextByLocatorAndExpectedText(billPaymentsPageTitle,LocaleWeb.PowerSwitch.breadcrumbBillPaymentTxt);
        //Body-Header-Text
        waitForAnElementPresenceToBeLocatedBy(debitSalesHeaderTxt,AutomationData.WAIT_TIME_10S);
        accountSummary.verifyTextByLocatorAndExpectedText(debitSalesHeaderTxt,LocaleWeb.Globals.sorryCreditCardLoginWontWork);
        //Body-Text
        waitForAnElementPresenceToBeLocatedBy(debitSalesBodyTxt,AutomationData.WAIT_TIME_10S);
        accountSummary.verifyTextByLocatorAndExpectedText(debitSalesBodyTxt,LocaleWeb.AccountTransfers.debitSalesMessageTxt);
        //Open an account button
        waitForAnElementPresenceToBeLocatedBy(openAnAccountButtonXpath,AutomationData.WAIT_TIME_10S);
        accountSummary.verifyTextByLocatorAndExpectedText(openAnAccountButtonXpath, LocaleWeb.AccountTransfers.openAnAccountTxt);
    }

    @Override
    public void verifyContentForBillPymtLandingPage() throws Exception {
        Logger.logAction("Verifying the Content for Bill Payment Landing Page");
        //Page-Title text
        waitForAnElementPresenceToBeLocatedBy(billPaymentsPageTitle,AutomationData.WAIT_TIME_20S);
        accountSummary.verifyTextByLocatorAndExpectedText(billPaymentsPageTitle,LocaleWeb.PowerSwitch.breadcrumbBillPaymentTxt);
        //Make-A-Payment tab
        waitForAnElementPresenceToBeLocatedBy(makeAPaymentTxtXpath,AutomationData.WAIT_TIME_10S);
        accountSummary.verifyTextByLocatorAndExpectedText(makeAPaymentTxtXpath,LocaleWeb.BillPayments.makeAPaymentTab);
        //Payment-Activity
        waitForAnElementPresenceToBeLocatedBy(paymentActivityTabXpath,AutomationData.WAIT_TIME_10S);
        accountSummary.verifyTextByLocatorAndExpectedText(paymentActivityTabXpath,LocaleWeb.BillPayments.paymentActivityTab);
        //Add a payee button
        waitForAnElementPresenceToBeLocatedBy(addPayeeButtonXpath,AutomationData.WAIT_TIME_10S);
        accountSummary.verifyTextByLocatorAndExpectedText(addPayeeButtonXpath,LocaleWeb.BillPayments.addAPayee);
    }

    //TODO: Temp hack until PCI team suppresses this overlay for Mobile in July 2023 release
    @Override
    public void userClickOnCloseHelpLink() throws Exception {
        Logger.logStep("Click on 'Close' on Make a Payment Page");
        waitForElementToLoadBy(closeHelpLinkXpath, false, AutomationData.WAIT_TIME_20S);
        clickElement(closeHelpLinkXpath);
    }
}

package com.quantum.steps.ui.billPayment.makeAPayment;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.ui.billPayment.managePayees.ManagePayeesWeb;
import com.quantum.steps.ui.billPayment.paymentActivities.paymentHistory.PaymentHistoryWeb;
import com.quantum.steps.ui.billPayment.paymentActivities.upcomingPayments.UpcomingPaymentWeb;
import org.apache.commons.lang.StringUtils;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.math.BigDecimal;
import java.util.ArrayList;

public class MakeAPaymentWeb extends MakeAPaymentBase {

    public static final By makeAPaymentTabXpath = By.xpath(String.format("//li//span[contains(text(),'%s')]", LocaleWeb.BillPayments.makeAPaymentTab));
    private static final By makeAPaymentTitleXpath = By.xpath(String.format("//app-bill-pay//*[contains(text(),'%s')]", LocaleWeb.BillPayments.makeAPaymentTab));
    private static final By paymentActivityTabXpath = By.xpath(String.format("//li//span[contains(text(),'%s')]", LocaleWeb.BillPayments.paymentActivityTab));
    private static final By billPaySuccessImgXpath = By.xpath("//*[starts-with(@id,'make-payment-illustration-cheque-image-not-found')]");
    private static final By takeOverPrinterIconXpath = By.xpath(".//app-make-payment-step3//*[@icon='printer']");

    @Override
    public void verifyForBillPaymentTabsToLoad() throws Exception {
        waitForElementToPresentAndDisplayed(makeAPaymentTabXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(paymentActivityTabXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(ManagePayeesWeb.managePayeesTabXpath, AutomationData.WAIT_TIME_60S);
        common.verifyPageTitle(LocaleWeb.BillPayments.billPaymentLandingPageTitle);
        String makePaymentTxt = findElementBy(makeAPaymentTabXpath).getAttribute("innerText");
        String paymentActivityTxt = findElementBy(paymentActivityTabXpath).getAttribute("innerText");
        String managePayee = findElementBy(ManagePayeesWeb.managePayeesTabXpath).getAttribute("innerText");
        Assert.assertEquals(makePaymentTxt, LocaleWeb.BillPayments.makeAPaymentTab, String.format(
                "Actual Tab Txt '%s' does not match expected Txt '%s'", makePaymentTxt, LocaleWeb.BillPayments.makeAPaymentTab));
        Assert.assertEquals(paymentActivityTxt, LocaleWeb.BillPayments.paymentActivityTab, String.format(
                "Actual Tab Txt '%s' does not match expected Txt '%s'", paymentActivityTxt, LocaleWeb.BillPayments.paymentActivityTab));
        Assert.assertEquals(managePayee, StringUtils.capitalize(LocaleWeb.BillPayments.managePayeeTab.toLowerCase()), String.format(
                "Actual Tab Txt '%s' does not match expected Txt '%s'", managePayee, StringUtils.capitalize(LocaleWeb.BillPayments.managePayeeTab.toLowerCase())));
    }

    @Override
    public void clickOnMakeAPaymentTab() throws Exception {
        waitForElementToPresentAndDisplayed(makeAPaymentTabXpath, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(makeAPaymentTabXpath);
        waitForElementToLoadBy(makeAPaymentTitleXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void clickOnPaymentActivityTab() throws Exception {
        waitForElementToPresentAndDisplayed(paymentActivityTabXpath, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(paymentActivityTabXpath);
        waitForElementToLoadBy(paymentActivityTxtXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void verifyPaymentActivityTab() throws Exception {
        waitForElementToPresentAndDisplayed(paymentActivityTxtXpath, AutomationData.WAIT_TIME_20S);
        waitForAnElementPresenceToBeLocatedBy(printerIconXpath, AutomationData.WAIT_TIME_20S);
        waitForElementToPresentAndDisplayed(investigateAPaymentXpath, AutomationData.WAIT_TIME_20S);
        waitForElementToPresentAndDisplayed(paymentHistoryTabXpath, AutomationData.WAIT_TIME_20S);
        waitForAnElementPresenceToBeLocatedBy(UpcomingPaymentWeb.upcomingPaymentTabXpath, AutomationData.WAIT_TIME_20S);
        Assert.assertTrue(findElementBy(printerIconXpath).isEnabled(), String.format("'%s' icon is expected to be enabled", printerIconXpath));
        Assert.assertTrue(findElementBy(investigateAPaymentXpath).isEnabled(), String.format("'%s' icon is expected to be enabled", investigateAPaymentXpath));
    }

    @Override
    public void verifyPaymentHistPageLoadsOnClickLink() throws Exception {
        waitForElementToPresentAndDisplayed(fullPaymentHistoryLinkXpath, AutomationData.WAIT_TIME_20S);
        WebElement fullPaymentHistoryLink = findElementBy(fullPaymentHistoryLinkXpath);
        fullPaymentHistoryLink.click();
        waitForAnElementPresenceToBeLocatedBy(PaymentHistoryWeb.paymentHistoryTableXpath, AutomationData.WAIT_TIME_60S);
        makeAPayment.verifyPaymentActivityTab();
    }

    @Override
    public void verifyRecurringBillPaymentStep3() throws Exception {
        ArrayList<String> textToVerifyLst = new ArrayList<>();
        //Confirmation Image verification
        waitForElementToPresentAndDisplayed(billPaySuccessImgXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(makeAnotherPaymentButtonXpath, AutomationData.WAIT_TIME_10S);
        //Print Icon
        takeover.verifyPrintOnStepX(3, takeOverPrinterIconXpath);
        //Take Over Primary Button Label check
        takeover.verifyPrimaryButtonOnStepX(3, takeOverPrimaryButtonXpath, LocaleWeb.BillPayments.continueButton, LocaleWeb.BillPayments.confirmBillPayment, LocaleWeb.BillPayments.allDoneButton);
        common.verifyPageTitle(LocaleWeb.BillPayments.makeAPaymentStep3PageTitle);
        String takeOverTileTxt = takeover.getModalTileOrBodyText(takeOverTitleXpath, AutomationData.WAIT_TIME_20S);
        //Title Check
        Assert.assertEquals(takeOverTileTxt, LocaleWeb.BillPayments.billPaymentTitle,
                String.format("'%s' Expected title and Actual title '%s' not matching", LocaleWeb.BillPayments.billPaymentTitle, takeOverTileTxt));
        String takeOverContent = replaceNBSP(takeover.getModalTileOrBodyText(takeOverContentXpath, AutomationData.WAIT_TIME_20S));
        //Expected Formats for Currency and Payment Date
        String amount = common.getCurrencyFormat(new BigDecimal(billPay.getBillPaymentTransactionAmount()));
        String date = common.getShortDateFormat(common.getDate(billPay.getBillPaymentDate()));
        //Verify the Step-4 Static Labels
        //Like : Done! You're all set.
        textToVerifyLst.add(LocaleWeb.BillPayments.billPaymentDoneTxt);
        textToVerifyLst.add(LocaleWeb.BillPayments.referenceNumberMsg);

        //Payee Name and Payee Account Number both are expected in the Confirmation Msg
        String payeeName = String.format("%s %s", billPay.getBillPaymentToPayee(), billPay.getPayeeAccountNumber());
        String confirmationMsg;
        //Confirmation Message for Recurring Payments with END Date is Different than other types of Recurring Payments
        if (billPay.getBillPaymentEndingLabel().equalsIgnoreCase(LocaleWeb.BillPayments.endDateLabel)) {
            String endDate = common.getShortDateFormat(common.getDate(billPay.getBillPaymentEndDate()));
            confirmationMsg = String.format(LocaleWeb.BillPayments.recurringEndDateConfirmationMsg, amount, billPay.getBillPaymentFrequency().toLowerCase(), payeeName, billPay.getBillPaymentFromAccount(), date, endDate);
        } else {
            confirmationMsg = String.format(LocaleWeb.BillPayments.recurringConfirmationMsg, amount, billPay.getBillPaymentFrequency().toLowerCase(), payeeName, billPay.getBillPaymentFromAccount(), date);
        }
        //Number of Payments static Message check
        if (billPay.getBillPaymentEndingLabel().equalsIgnoreCase(LocaleWeb.BillPayments.numberOfPayments)) {
            textToVerifyLst.add(String.format(LocaleWeb.BillPayments.numberOfPaymentMsg, billPay.getBillPaymentEndingValue()));
        }
        textToVerifyLst.add(confirmationMsg);
        for (String txtToVerify : textToVerifyLst) {
            Logger.logComment(String.format("Verifying '%s' Text on Step 3", txtToVerify));
            Assert.assertTrue(takeOverContent.contains(txtToVerify), String.format("'%s' expected text not seen on takeOver content '%s'", txtToVerify, takeOverContent));
        }
        //Fetch the Reference Numbers
        waitForElementToPresentAndDisplayed(referenceNumberXpath, AutomationData.WAIT_TIME_20S);
        String refNumber = findElementBy(referenceNumberXpath).getText().replaceAll("[^0-9]", "");
        Assert.assertTrue(refNumber.length() > 0, String.format("Reference Number cannot be blank: '%s'", findElementBy(referenceNumberXpath).getText()));
        //Reference Number Update
        billPay.setBillPaymentReferenceNumber(refNumber);
    }

    @Override
    public void verifyRecurringEditBillPaymentStep3(String referenceNumber) throws Exception {
        JSONObject transaction = billPay.getTransactionForConfirmationNumber(referenceNumber);
        ArrayList<String> textToVerifyLst = new ArrayList<>();
        //Confirmation Image verification
        waitForElementToPresentAndDisplayed(billPaySuccessImgXpath, AutomationData.WAIT_TIME_60S);
        common.verifyPageTitle(LocaleWeb.BillPayments.editAPaymentStep3PageTitle);
        //Print Icon
        takeover.verifyPrintOnStepX(3, takeOverPrinterIconXpath);
        //Take Over Primary Button Label check
        takeover.verifyPrimaryButtonOnStepX(3, takeOverPrimaryButtonXpath, LocaleWeb.BillPayments.continueButton, LocaleWeb.BillPayments.confirmBillPayment, LocaleWeb.BillPayments.allDoneButton);
        String takeOverTileTxt = takeover.getModalTileOrBodyText(takeOverTitleXpath, AutomationData.WAIT_TIME_20S);
        //Title Check
        Assert.assertEquals(takeOverTileTxt, LocaleWeb.BillPayments.editBillPaymentTitle,
                String.format("'%s' Expected title and Actual title '%s' not matching", LocaleWeb.BillPayments.editBillPaymentTitle, takeOverTileTxt));
        String takeOverContent = replaceNBSP(takeover.getModalTileOrBodyText(takeOverContentXpath, AutomationData.WAIT_TIME_20S));
        //Expected Formats for Currency and Payment Date
        String amount = common.getCurrencyFormat(new BigDecimal(billPay.getBillPaymentAmountFromTransaction(transaction)));
        String date = common.getShortDateFormat(common.getDate(billPay.getPaymentDateFromTransaction(transaction)));
        //Verify the Step-4 Static Labels
        //Like : Done! You're all set.
        textToVerifyLst.add(LocaleWeb.BillPayments.billPaymentDoneTxt);
        textToVerifyLst.add(LocaleWeb.BillPayments.referenceNumberMsg);

        //Payee Name and Payee Account Number both are expected in the Confirmation Msg
        String payeeName = String.format("%s %s", billPay.getToPayeeNameFromTransaction(transaction), billPay.getToPayeeAccountNumberFromTransaction(transaction));
        String confirmationMsg;
        //Confirmation Message for Recurring Payments with END Date is Different than other types of Recurring Payments
        if (billPay.getPaymentEndingLabelFromTransaction(transaction).equalsIgnoreCase(LocaleWeb.BillPayments.endDateLabel)) {
            String endDate = common.getShortDateFormat(common.getDate(billPay.getPaymentEndDateFromTransaction(transaction)));
            confirmationMsg = String.format(LocaleWeb.BillPayments.recurringEndDateConfirmationMsg, amount, billPay.getPaymentFrequencyFromTransaction(transaction).toLowerCase(), payeeName, billPay.getFromAccountFromTransaction(transaction), date, endDate);
        } else {
            confirmationMsg = String.format(LocaleWeb.BillPayments.recurringConfirmationMsg, amount, billPay.getPaymentFrequencyFromTransaction(transaction).toLowerCase(), payeeName, billPay.getFromAccountFromTransaction(transaction), date);
        }
        //Number of Payments static Message check
        if (billPay.getPaymentEndingLabelFromTransaction(transaction).equalsIgnoreCase(LocaleWeb.BillPayments.numberOfPayments)) {
            textToVerifyLst.add(String.format(LocaleWeb.BillPayments.numberOfPaymentMsg, billPay.getPaymentEndingValueFromTransaction(transaction)));
        }
        textToVerifyLst.add(confirmationMsg);
        for (String txtToVerify : textToVerifyLst) {
            Logger.logComment(String.format("Verifying '%s' Text on Step 3", txtToVerify));
            Assert.assertTrue(takeOverContent.contains(txtToVerify), String.format("'%s' expected text not seen on takeOver content '%s'", txtToVerify, takeOverContent));
        }
        //Fetch the Reference Numbers
        waitForElementToPresentAndDisplayed(referenceNumberXpath, AutomationData.WAIT_TIME_20S);
        String refNumber = findElementBy(referenceNumberXpath).getText().replaceAll("[^0-9]", "");
        Assert.assertTrue(refNumber.length() > 0, String.format("Reference Number cannot be blank: '%s'", findElementBy(referenceNumberXpath).getText()));
        //Reference Number Update
        billPay.updateReferenceNumberOfTransaction(referenceNumber, refNumber);
    }

    @Override
    public void verifySameDayBillPaymentStep3() throws Exception {
        waitForElementToPresentAndDisplayed(billPaySuccessImgXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(referenceNumberXpath, AutomationData.WAIT_TIME_20S);
        waitForElementToPresentAndDisplayed(makeAnotherPaymentButtonXpath, AutomationData.WAIT_TIME_10S);
        common.verifyPageTitle(LocaleWeb.BillPayments.makeAPaymentStep3PageTitle);
        String refNumber = findElementBy(referenceNumberXpath).getText().replaceAll("[^0-9]", "");
        Assert.assertTrue(refNumber.length() > 0, String.format("Reference Number cannot be blank: '%s'", findElementBy(referenceNumberXpath).getText()));
        ArrayList<String> textToVerifyLst = new ArrayList<>();
        //Reference Number Update
        billPay.setBillPaymentReferenceNumber(refNumber);
        takeover.verifyPrintOnStepX(3, takeOverPrinterIconXpath);
        takeover.verifyPrimaryButtonOnStepX(3, takeOverPrimaryButtonXpath, LocaleWeb.BillPayments.continueButton, LocaleWeb.BillPayments.confirmBillPayment, LocaleWeb.BillPayments.allDoneButton);
        String takeOverTileTxt = takeover.getModalTileOrBodyText(takeOverTitleXpath, AutomationData.WAIT_TIME_20S);
        Assert.assertEquals(takeOverTileTxt, LocaleWeb.BillPayments.billPaymentTitle,
                String.format("'%s' Expected title and Actual title '%s' not matching", LocaleWeb.BillPayments.billPaymentTitle, takeOverTileTxt));
        String takeOverContent = replaceNBSP(takeover.getModalTileOrBodyText(takeOverContentXpath, AutomationData.WAIT_TIME_20S));
        String amount = common.getCurrencyFormat(new BigDecimal(billPay.getBillPaymentTransactionAmount()));
        String date = common.getShortDateFormat(common.getDate(billPay.getBillPaymentDate()));
        textToVerifyLst.add(LocaleWeb.BillPayments.billPaymentDoneTxt);
        textToVerifyLst.add(LocaleWeb.BillPayments.referenceNumberMsg);
        String payeeName = String.format("%s %s", billPay.getBillPaymentToPayee(), billPay.getPayeeAccountNumber());
        String confirmationMsg = String.format(LocaleWeb.BillPayments.oneTimeConfirmationMsg, amount, payeeName, billPay.getBillPaymentFromAccount(), date);
        textToVerifyLst.add(confirmationMsg);
        for (String txtToVerify : textToVerifyLst) {
            Logger.logComment(String.format("Verifying '%s' Text on Step 3", txtToVerify));
            Assert.assertTrue(takeOverContent.contains(txtToVerify), String.format("'%s' expected text not seen on takeOver content '%s'", txtToVerify, takeOverContent));
        }
    }


    @Override
    public void verifySameDayEditBillPaymentStep3(String referenceNumber) throws Exception {
        JSONObject transaction = billPay.getTransactionForConfirmationNumber(referenceNumber);
        waitForElementToPresentAndDisplayed(billPaySuccessImgXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(referenceNumberXpath, AutomationData.WAIT_TIME_20S);
        common.verifyPageTitle(LocaleWeb.BillPayments.editAPaymentStep3PageTitle);
        String refNumber = findElementBy(referenceNumberXpath).getText().replaceAll("[^0-9]", "");
        Assert.assertTrue(refNumber.length() > 0, String.format("Reference Number cannot be blank: '%s'", findElementBy(referenceNumberXpath).getText()));
        ArrayList<String> textToVerifyLst = new ArrayList<>();
        //Reference Number Update
        billPay.updateReferenceNumberOfTransaction(referenceNumber, refNumber);
        takeover.verifyPrintOnStepX(3, takeOverPrinterIconXpath);
        takeover.verifyPrimaryButtonOnStepX(3, takeOverPrimaryButtonXpath, LocaleWeb.BillPayments.continueButton, LocaleWeb.BillPayments.confirmBillPayment, LocaleWeb.BillPayments.allDoneButton);
        String takeOverTileTxt = takeover.getModalTileOrBodyText(takeOverTitleXpath, AutomationData.WAIT_TIME_20S);
        Assert.assertEquals(takeOverTileTxt, LocaleWeb.BillPayments.editBillPaymentTitle,
                String.format("'%s' Expected title and Actual title '%s' not matching", LocaleWeb.BillPayments.editBillPaymentTitle, takeOverTileTxt));
        String takeOverContent = replaceNBSP(takeover.getModalTileOrBodyText(takeOverContentXpath, AutomationData.WAIT_TIME_20S));
        String amount = common.getCurrencyFormat(new BigDecimal(billPay.getBillPaymentAmountFromTransaction(transaction)));
        String date = common.getShortDateFormat(common.getDate(billPay.getPaymentDateFromTransaction(transaction)));
        textToVerifyLst.add(LocaleWeb.BillPayments.billPaymentDoneTxt);
        textToVerifyLst.add(LocaleWeb.BillPayments.referenceNumberMsg);
        String payeeName = String.format("%s %s", billPay.getToPayeeNameFromTransaction(transaction), billPay.getToPayeeAccountNumberFromTransaction(transaction));
        String confirmationMsg = String.format(LocaleWeb.BillPayments.oneTimeConfirmationMsg, amount, payeeName, billPay.getFromAccountFromTransaction(transaction), date);
        textToVerifyLst.add(confirmationMsg);
        for (String txtToVerify : textToVerifyLst) {
            Logger.logComment(String.format("Verifying '%s' Text on Step 3", txtToVerify));
            Assert.assertTrue(takeOverContent.contains(txtToVerify), String.format("'%s' expected text not seen on takeOver content '%s'", txtToVerify, takeOverContent));
        }
    }


}
package com.quantum.steps.ui.billPayment.paymentActivities.upcomingPayments;

import com.quantum.interfaces.UpcomingPaymentInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.billPayment.BOS_GetScheduledPaymentListV02;
import com.quantum.steps.api.bos.billPayment.BOS_InitPayBill;
import com.quantum.steps.api.bos.signIn.BOS_Authentication;
import com.quantum.steps.transactions.BillPaymentTransactions;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Table;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;

import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

import static com.quantum.steps.AutomationData.RE_TRY_3;
import static com.quantum.steps.AutomationData.RE_TRY_5;

public abstract class UpcomingPaymentBase extends PageObject_Base implements UpcomingPaymentInterface {

  public static final By upcomingPaymentDetailsTitleXpath = By.xpath("//app-payment-details//h1[contains(@class,'fdc-heading1')]");
    private static final By upcomingPaymentDetailsContentXpath = By.xpath("//app-payment-details//div[contains(@class,'content-container')]");
    private static final By editPaymentsButtonOnDetailsXpath = By.xpath("//app-payment-details//*[starts-with(@id,'scheduled-bill-pay-details-edit-link')]//button");
    private static final By editPaymentsLinkOnDetailsXpath = By.xpath("//app-payment-details//*[starts-with(@id,'scheduled-bill-pay-details-edit-link')]");
    private static final By cancelUpcomingPaymentOnDetailsLnkXpath = By.xpath("//app-payment-details//*[starts-with(@id,'scheduled-bill-pay-details-cancel-link')]");
    private static final By cancelUpcomingPaymentButtonOnDetailsXpath = By.xpath("//app-payment-details//*[starts-with(@id,'scheduled-bill-pay-details-cancel-link')]//button");
    private static final By cancelUpcomingPaymentBannerXpath = By.xpath("//fdc-overlay//*[contains(@class,'banner')]");
    private static final By cancelUpcomingPaymentBannerTitleXpath = By.xpath(".//*[@id='payment-details-takeover-banner-banner-header']");
    private static final By cancelUpcomingPaymentBannerBodyXpath = By.xpath(".//*[contains(@class,'dismiss-message')]");
    private static final By cancelButtonOnBannerXpath = By.xpath(".//*[@id='payment-details-takeover-banner-primary-button']//button");
    private static final By keepButtonOnBannerXpath = By.xpath(String.format(".//*[@id='payment-details-takeover-banner-secondary-button']//button//*[contains(text(),'%s')]", LocaleWeb.BillPayments.keepLabel));
    public static final By upcomingPaymentsPaginationSectionXpath = By.xpath("//fdc-pagination");

    /**
     * Via BOS API, Get the Upcoming Payments For the given Customer
     *
     * @return List<Map < String, String>> - Object of all Transaction to be seen on UI
     * throws Exception
     */
    @Override
    public List<Map<String, String>> bosGetUpcomingPayments() throws Exception {
        Logger.logAction("BOS - Get Upcoming Payments List");
        BOS_Authentication.bosVerifyCredentialsAndAuthenticate();
        BOS_InitPayBill.bosInitPayBill();
        BOS_GetScheduledPaymentListV02.bosGetSchedulePaymentLst();
        List<Map> scheduledPaymentLst = BOS_GetScheduledPaymentListV02.getScheduledPaymentList();
        List<Map<String, String>> expRowValuesList = new ArrayList<>();
        //Creating a custom object for the comparison with Table Object
        //Date Format,Currency,Payee Name,From Account,Amount,Frequency
        //All values are added in a Map corresponding the Table column header.
        for (Map scheduledPayment : scheduledPaymentLst) {
            Map<String, String> expRowValueMap = new HashMap<>();
            //Creating Formatted Object to match Table Response
            //Adding the Next Payment Date
            Date nextTrfDate = new SimpleDateFormat("yyyy-MM-dd").parse((String) scheduledPayment.get(BOS_Base.Key.nextPaymentDate));
            expRowValueMap.put(LocaleWeb.BillPayments.nextPaymentColHdr, common.getShortDateFormat(nextTrfDate).replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", ""));
            //Adding the Payee Name and Number
            String payeeName;
            if (scheduledPayment.containsKey(BOS_Base.Key.billerNickName) && !scheduledPayment.get(BOS_Base.Key.billerNickName).equals(""))
                payeeName = String.format("%s (%s) %s", scheduledPayment.get(BOS_Base.Key.billerName), scheduledPayment.get(BOS_Base.Key.billerNickName), scheduledPayment.get(BOS_Base.Key.billerAccountNo));
            else
                payeeName = String.format("%s %s", scheduledPayment.get(BOS_Base.Key.billerName), scheduledPayment.get(BOS_Base.Key.billerAccountNo));
            expRowValueMap.put(LocaleWeb.BillPayments.payeeColHdr, payeeName.replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", ""));
            //Adding the From Account Name and Number
            String fromAccountNumber = ((String) scheduledPayment.get(BOS_Base.Key.fromAccountNumber)).replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", "");
            String fromName = String.format("%s %s", scheduledPayment.get(BOS_Base.Key.fromAccountName), getLast4Characters(fromAccountNumber));
            expRowValueMap.put(LocaleWeb.BillPayments.fromColHdr, fromName.replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", ""));
            //Adding the Amount
            String amount = (String) scheduledPayment.get(BOS_Base.Key.paymentAmount);
            expRowValueMap.put(LocaleWeb.BillPayments.amountColHdr, amount.replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", ""));
            String type = (String) scheduledPayment.get(BOS_Base.Key.type);
            String frequency;
            if (type.equals("Recurring")) {
                Map recurringInstructions = (Map) scheduledPayment.get(BOS_Base.Key.recurringInstruction);
                frequency = (String) recurringInstructions.get(BOS_Base.Key.frequency);
            } else {
                frequency = type;
            }
            //Adding the Frequency
            expRowValueMap.put(LocaleWeb.BillPayments.frequencyColHdr, AutomationData.mapOfApiValueAndTableFrequencies.get(frequency).replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", ""));
            expRowValuesList.add(expRowValueMap);
        }
        return expRowValuesList;
    }

    @Override
    public void verifyUpcomingBillPaymentDetails(String referenceNumber) throws Exception {
        waitForElementToPresentAndDisplayed(upcomingPaymentDetailsTitleXpath, AutomationData.WAIT_TIME_20S);
        common.verifyPageTitle(LocaleWeb.BillPayments.upcomingPaymentDetailsPageTitle);
        /* Verify the Details Modal Title*/
        String detailsPageTitle = findElementBy(upcomingPaymentDetailsTitleXpath).getText().trim();
        Assert.assertEquals(detailsPageTitle, LocaleWeb.BillPayments.upcomingPaymentDetailsTitle, String.format(
                "Actual Title '%s' does not match the  expected Title '%s'", detailsPageTitle, LocaleWeb.BillPayments.upcomingPaymentDetailsTitle));
        List<String> detailsPageLabels = new ArrayList<>();
        /* Verify the Details Modal Static Txt like "FROM/TO/AMOUNT"*/
        detailsPageLabels.add(LocaleWeb.BillPayments.fromColHdr);
        //Read the values passed set from Above step
        //Details Screen will not show frequency and Next Payment date for Once scheduled transfers
        JSONObject transaction = billPay.getTransactionForConfirmationNumber(referenceNumber);
        String frequency = billPay.getPaymentFrequencyFromTransaction(transaction);
        if (frequency.equalsIgnoreCase(LocaleWeb.Frequency.freqOnce)) {
            detailsPageLabels.add(LocaleWeb.BillPayments.paymentDateHdr);
        } else {
            detailsPageLabels.add(LocaleWeb.BillPayments.nextPaymentDetailsHdr);
            detailsPageLabels.add(LocaleWeb.BillPayments.frequencyColHdr);
            //Frequency Check
            detailsPageLabels.add(frequency);
        }
        makeAPayment.verifyPayeeCardOnDetailsPage(referenceNumber);
        //AMOUNT Check
        String expectedAmount = common.getCurrencyFormat(common.parseAmount(billPay.getBillPaymentAmountFromTransaction(transaction), Locale.CANADA));
        detailsPageLabels.add(expectedAmount);
        //Next Payment Date Check
        String expectedDate = common.getShortDateFormat(common.getDate(billPay.getPaymentDateFromTransaction(transaction)));
        detailsPageLabels.add(expectedDate);
        String detailsPageContent = replaceNBSP(findElementBy(upcomingPaymentDetailsContentXpath).getAttribute("innerText"));
        for (String txtToVerify : detailsPageLabels) {
            Logger.logComment(String.format("Verifying '%s' Text on Payments Details", txtToVerify));
            Assert.assertTrue(detailsPageContent.contains(txtToVerify), String.format("'%s' expected text not seen on Payments details '%s'", txtToVerify, detailsPageContent));
        }
        //FROM Account Check
        common.verifyNonFormattedTxt(detailsPageContent, billPay.getFromAccountFullNameFromTransaction(transaction));
        WebElement editBillPaymentElem = findElementBy(editPaymentsLinkOnDetailsXpath);
        WebElement cancelBillPaymentElem = findElementBy(cancelUpcomingPaymentOnDetailsLnkXpath);
        Logger.logComment(String.format("Verifying on %s txt on Payment Details", LocaleWeb.BillPayments.editPaymentsLink));
        Assert.assertEquals(editBillPaymentElem.getText().trim().toLowerCase(), LocaleWeb.BillPayments.editPaymentsLink.toLowerCase(), String.format(
                "Actual Txt '%s' does not match the  expected Txt '%s'", editBillPaymentElem.getText().trim(), LocaleWeb.BillPayments.editPaymentsLink));
        Logger.logComment(String.format("Verifying on %s txt on Payment Details", LocaleWeb.BillPayments.cancelUpcomingPaymentsLink));
        Assert.assertEquals(cancelBillPaymentElem.getText().trim().toLowerCase(), LocaleWeb.BillPayments.cancelUpcomingPaymentsLink.toLowerCase(), String.format(
                "Actual Txt '%s' does not match the  expected Txt '%s'", cancelBillPaymentElem.getText().trim(), LocaleWeb.BillPayments.cancelUpcomingPaymentsLink));
        Assert.assertTrue(editBillPaymentElem.isEnabled() && editBillPaymentElem.isDisplayed(), "Edit Payment Link is not displayed or not enabled");
        Assert.assertTrue(cancelBillPaymentElem.isEnabled() && cancelBillPaymentElem.isDisplayed(), "Cancel Payment Link is not displayed or not enabled");
        Logger.logComment(String.format("Verifying on %s icon on Payment Details", "edit"));
        Assert.assertEquals(editBillPaymentElem.getAttribute("icon"), "edit", String.format(
                "Actual Icon '%s' does not match the  expected Icon '%s'", editBillPaymentElem.getAttribute("icon"), "edit"));
        Logger.logComment(String.format("Verifying on %s icon on Payment Details", "trash"));
        Assert.assertEquals(cancelBillPaymentElem.getAttribute("icon"), "trash", String.format(
                "Actual Icon '%s' does not match the  expected Icon '%s'", cancelBillPaymentElem.getAttribute("icon"), "trash"));
    }

    @Override
    public void clickOnCancelUpcomingBillPaymentsOnDetails() throws Exception {
        waitForElementToPresentAndDisplayed(cancelUpcomingPaymentButtonOnDetailsXpath, AutomationData.WAIT_TIME_20S);
        WebElement cancelUpcomingPaymentsElem = findElementBy(cancelUpcomingPaymentButtonOnDetailsXpath);
        cancelUpcomingPaymentsElem.click();
    }

    @Override
    public void verifyPaymentEndingOnPaymentDetails(String referenceNumber) throws Exception {
        JSONObject transaction = billPay.getTransactionForConfirmationNumber(referenceNumber);
        String paymentDetails = findElementBy(upcomingPaymentDetailsContentXpath).getAttribute("innerText");
        String transferEndingLabel;
        if (billPay.getPaymentEndingLabelFromTransaction(transaction).equals(LocaleWeb.BillPayments.numberOfPayments)) {
            transferEndingLabel = LocaleWeb.BillPayments.numberOfPayments;
        } else {
            transferEndingLabel = LocaleWeb.BillPayments.endDateLabel;
        }
        Logger.logComment(String.format("Verifying '%s' Text on Payment Details", transferEndingLabel));
        Assert.assertTrue(paymentDetails.contains(transferEndingLabel), String.format("'%s' expected Txt not seen on Payment Details '%s'", transferEndingLabel, paymentDetails));
        Logger.logComment(String.format("Verifying '%s' Text on Payment Details", billPay.getPaymentEndingValueFromTransaction(transaction)));
        Assert.assertTrue(paymentDetails.contains(billPay.getPaymentEndingValueFromTransaction(transaction)), String.format("'%s' expected Txt not seen on Payment Details '%s'", billPay.getPaymentEndingValueFromTransaction(transaction), paymentDetails));
    }

    @Override
    public void clickOnEditPaymentsLinkDetailsPage() throws Exception {
        waitForElementToLoadBy(editPaymentsButtonOnDetailsXpath, AutomationData.WAIT_TIME_60S);
        findElementBy(editPaymentsButtonOnDetailsXpath).click();
    }

    @Override
    public void verifyCancelUpcomingPaymentsBanner() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(cancelUpcomingPaymentBannerXpath, cancelUpcomingPaymentBannerTitleXpath), AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(cancelUpcomingPaymentBannerXpath, cancelButtonOnBannerXpath), AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(cancelUpcomingPaymentBannerXpath, keepButtonOnBannerXpath), AutomationData.WAIT_TIME_60S);
        String actualBannerTxt = findElementBy(new ByChained(cancelUpcomingPaymentBannerXpath, cancelUpcomingPaymentBannerBodyXpath)).getAttribute("innerText").trim();
        String actualBannerTitle = findElementBy(new ByChained(cancelUpcomingPaymentBannerXpath, cancelUpcomingPaymentBannerTitleXpath)).getAttribute("innerText").trim();
        Assert.assertEquals(actualBannerTitle, LocaleWeb.BillPayments.cancelBillPaymentTitle,
                String.format("'%s' Expected Title and Actual Title '%s' don't match", LocaleWeb.BillPayments.cancelBillPaymentTitle, actualBannerTitle));
        Assert.assertTrue(actualBannerTxt.contains(LocaleWeb.BillPayments.cancellingRepeatingWarning),
                String.format("'%s' Expected Txt not seen actual txt '%s'", LocaleWeb.BillPayments.cancellingRepeatingWarning, actualBannerTxt));
        Assert.assertTrue(actualBannerTxt.contains(LocaleWeb.BillPayments.headsUPTitle),
                String.format("'%s' Expected Txt not seen actual txt '%s'", LocaleWeb.BillPayments.headsUPTitle, actualBannerTxt));
    }
    public void verifyCancelOnetimesBanner() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(cancelUpcomingPaymentBannerXpath, cancelUpcomingPaymentBannerTitleXpath), AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(cancelUpcomingPaymentBannerXpath, cancelButtonOnBannerXpath), AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(cancelUpcomingPaymentBannerXpath, keepButtonOnBannerXpath), AutomationData.WAIT_TIME_60S);
        String actualBannerTxt = findElementBy(new ByChained(cancelUpcomingPaymentBannerXpath, cancelUpcomingPaymentBannerBodyXpath)).getAttribute("innerText").trim();
        String actualBannerTitle = findElementBy(new ByChained(cancelUpcomingPaymentBannerXpath, cancelUpcomingPaymentBannerTitleXpath)).getAttribute("innerText").trim();
        Assert.assertEquals(actualBannerTitle, LocaleWeb.BillPayments.cancelBillPaymentTitle,
                String.format("'%s' Expected Title and Actual Title '%s' don't match", LocaleWeb.BillPayments.cancelBillPaymentTitle, actualBannerTitle));
        Assert.assertTrue(actualBannerTxt.contains(LocaleWeb.BillPayments.cancellingOnetimeWarning),
                String.format("'%s' Expected Txt not seen actual txt '%s'", LocaleWeb.BillPayments.cancellingOnetimeWarning, actualBannerTxt));
        Assert.assertTrue(actualBannerTxt.contains(LocaleWeb.BillPayments.cancelBillPaymentTitle),
                String.format("'%s' Expected Txt not seen actual txt '%s'", LocaleWeb.BillPayments.cancelBillPaymentTitle, actualBannerTxt));
    }
    @Override
    public void clickOnCancelButtonOnBanner() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(cancelUpcomingPaymentBannerXpath, cancelButtonOnBannerXpath), AutomationData.WAIT_TIME_60S);
        String buttonLabel = findElementBy(new ByChained(cancelUpcomingPaymentBannerXpath, cancelButtonOnBannerXpath)).getAttribute("innerText").toLowerCase().trim();
        Assert.assertEquals(buttonLabel, LocaleWeb.BillPayments.cancelLabel.toLowerCase(),
                String.format("'%s' Expected Label and Actual Label '%s' don't match", LocaleWeb.BillPayments.cancelLabel.toLowerCase(), buttonLabel));
        common.scrollAndClickElement(new ByChained(cancelUpcomingPaymentBannerXpath, cancelButtonOnBannerXpath));
    }

}

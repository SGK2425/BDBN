package com.quantum.steps.ui.billPayment.paymentActivities.paymentHistory;

import com.quantum.locale.LocaleBase;
import com.quantum.locale.LocaleMobile;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class PaymentHistoryMWeb extends PaymentHistoryBase {
    private By billPaymentsLocator = By.xpath(String.format("//*[@data-ana='%s']", LocaleMobile.MoreMenuTab.billPaymentSection));
    private By reviewBillPaymentsLocator = By.xpath(String.format("//*[@data-ana='%s']", LocaleMobile.MoreMenuTab.reviewBillPaymentSubsection));
    private By listOfAllPayments = By.xpath("//li");
    private By uncancelledPaymentsToday = By.xpath(String.format("//li[@ng-reflect-status=''][@ng-reflect-line2='%s']", customDateFormat(new Date())));
    private By cancelBillPaymentButton = By.xpath(String.format("//button[@ng-reflect-analytics='%s']", LocaleMobile.Transfer.cancelTransaction));
    private By confirmCancelBillPaymentButton = By.xpath(String.format("//li[@ng-reflect-label=\"%s\"]", LocaleMobile.Transfer.confirmCancelTransaction));

    private String customDateFormat(Date date) {
        SimpleDateFormat formatter = new SimpleDateFormat(LocaleMobile.Transfer.dateFormatPattern);
        return LocaleBase.isFrench() ? formatter.format(date).toLowerCase().replace(".", "") : formatter.format(date).replace(".", "");
    }

    @Override
    public void verifyColumnsPaymentHistoryTable() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyDefaultSortingForPaymentHistory() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void navigateToPaymentHistoryTableAndRetryToLoad() throws Exception {
        Logger.logAction("Navigate to Bill Payments History from More menu options");
        common.selectTabBarMoreMenu();
        waitForElementToPresentAndDisplayed(billPaymentsLocator, AutomationData.WAIT_TIME_5_MS);
        clickElement(billPaymentsLocator);
        waitForElementToPresentAndDisplayed(reviewBillPaymentsLocator, AutomationData.WAIT_TIME_5_MS);
        clickElement(reviewBillPaymentsLocator);
    }

    @Override
    public void searchAndClickOnCancelForBillPaymentTrans(String referenceNumber) throws Exception {
        List<WebElement> listOfBillPayments = findElementsBy(uncancelledPaymentsToday);
        for (int i = 0; i < listOfBillPayments.size(); i++) {
            common.waitForLoadingIndicatorToDisappear();
            waitForElementToPresentAndDisplayed(listOfAllPayments, AutomationData.WAIT_TIME_5_MS);
            listOfBillPayments = findElementsBy(uncancelledPaymentsToday);
            listOfBillPayments.get(i).click();
            if (isElementExists(By.xpath(String.format("//*[contains(@ng-reflect-line1, '%s')]", referenceNumber)))) {
                Logger.logComment(String.format("Found Bill Payment to Cancel with Confirmation Number: %s", referenceNumber));
                clickElement(cancelBillPaymentButton);
                waitForElementToPresentAndDisplayed(confirmCancelBillPaymentButton, AutomationData.WAIT_TIME_5_MS);
                clickElement(confirmCancelBillPaymentButton);
                break;
            } else {
                common.selectBack();
            }
        }
        common.waitForLoadingIndicatorToDisappear();
        waitForElementToPresentAndDisplayed(listOfAllPayments, AutomationData.WAIT_TIME_5_MS);
    }

    @Override
    public void verifyCancelledExistingPaymentIsNotSeen(String referenceNumber) throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void verifyCancelPaymentsBanner() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }

    @Override
    public void clickOnCancelButtonOnBanner() throws Exception {
        throw new Exception("Not yet implemented for mobile web !!!");
    }
}

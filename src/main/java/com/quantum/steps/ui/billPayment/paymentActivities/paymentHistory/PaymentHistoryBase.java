package com.quantum.steps.ui.billPayment.paymentActivities.paymentHistory;

import com.quantum.interfaces.PaymentHistoryInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import org.apache.commons.lang.StringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;

import java.util.*;

import static com.quantum.steps.AutomationData.*;

public abstract class PaymentHistoryBase extends PageObject_Base implements PaymentHistoryInterface {

    private static final By cancelPaymentBannerXpath = By.xpath("//fdc-overlay//*[contains(@class,'banner')]");
    private static final By cancelPaymentBannerTitleXpath = By.xpath(".//*[@id='payment-history-takeover-banner-banner-header']");
    private static final By cancelPaymentBannerBodyXpath = By.xpath(".//*[contains(@class,'dismiss-message')]");
    private static final By cancelButtonOnBannerXpath = By.xpath(".//*[@id='payment-history-takeover-banner-primary-button']//button");
    private static final By keepButtonOnBannerXpath = By.xpath(String.format(".//*[@id='payment-history-takeover-banner-secondary-button']//button//*[contains(text(),'%s')]", LocaleWeb.BillPayments.keepLabel));
    public static final By paymentHistoryPaginationSectionXpath = By.xpath("//fdc-pagination");
    public static final By paymentHistoryTabXpath = By.xpath("//*[starts-with(@id,'0-content')]");
    private static final By paymentHistoryDetailsBannerErrorXpath = By.xpath("//*[@id='payment-history-details-banner-error']/div");
    private static final By errorRedIconXpath = By.xpath("//*[contains(@class,'icon notification-icon medium error-red')]");
    private static final By cancelPaymentLnkXpath = By.xpath("//*[starts-with(@id,'bill-payment-history-details-cancel-link')]");
    public static final By cancelPaymentXpath = By.xpath(String.format("//button//*[contains(text(),'%s')]", LocaleWeb.BillPayments.cancelPaymentsHistoryLink));
    public static final By paymentHistoryDetailsPageBreadCrumbXpath = By.xpath(String.format(".//*[contains(@class,'breadcrumb')]//*[contains(text(),'%s')]//ancestor::a", StringUtils.capitalize(LocaleWeb.BillPayments.paymentActivityTab.toLowerCase())));
    private static final By paymentHistoryDetailsPageHeaderXpath = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.BillPayments.paymentHistoryDetailsTitle));;
    public static final By PAYMENT_HISTORY_DETAILS_PAGE_HEADER_XPATH = paymentHistoryDetailsPageHeaderXpath;
    private static final By paymentHistoryDetailsPageContentXpath = By.xpath(".//div[starts-with(@class,'content')]");
    public static final By paymentHistoryDetailsPageXpath = By.xpath("//app-bill-pay-history");
    public static final By statusPaymentXpath = By.xpath(String.format("//app-bill-pay-history//*[contains(text(),'%s')]", LocaleWeb.BillPayments.cancelledTxt));
    public static final By backToPaymentActivityLinkXpath = By.xpath("//fdc-breadcrumb//fdc-link[@icon='arrow-left']//a");


    @Override
    public void verifyCancelPaymentsBanner() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(cancelPaymentBannerXpath, cancelPaymentBannerTitleXpath), AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(cancelPaymentBannerXpath, cancelButtonOnBannerXpath), AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(cancelPaymentBannerXpath, keepButtonOnBannerXpath), AutomationData.WAIT_TIME_60S);
        String actualBannerTxt = findElementBy(new ByChained(cancelPaymentBannerXpath, cancelPaymentBannerBodyXpath)).getAttribute("innerText").trim();
        String actualBannerTitle = findElementBy(new ByChained(cancelPaymentBannerXpath, cancelPaymentBannerTitleXpath)).getAttribute("innerText").trim();
        Assert.assertEquals(actualBannerTitle, LocaleWeb.BillPayments.cancelBillPaymentTitle,
                String.format("'%s' Expected Title and Actual Title '%s' don't match", LocaleWeb.BillPayments.cancelBillPaymentTitle, actualBannerTitle));
        Assert.assertTrue(actualBannerTxt.contains(LocaleWeb.BillPayments.cancellingRepeatingWarning),
                String.format("'%s' Expected Txt not seen actual txt '%s'", LocaleWeb.BillPayments.cancellingRepeatingWarning, actualBannerTxt));
    }

    @Override
    public void clickOnCancelButtonOnBanner() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(cancelPaymentBannerXpath, cancelButtonOnBannerXpath), AutomationData.WAIT_TIME_60S);
        String buttonLabel = findElementBy(new ByChained(cancelPaymentBannerXpath, cancelButtonOnBannerXpath)).getAttribute("innerText").toLowerCase().trim();
        Assert.assertEquals(buttonLabel, LocaleWeb.BillPayments.cancelPaymentsHistoryLink.toLowerCase(),
                String.format("'%s' Expected Label and Actual Label '%s' don't match", LocaleWeb.BillPayments.cancelPaymentsHistoryLink.toLowerCase(), buttonLabel));
        common.scrollAndClickElement(new ByChained(cancelPaymentBannerXpath, cancelButtonOnBannerXpath));
    }
    @Override
    public void waitForPaymentHistoryToLoad() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(paymentHistoryTabXpath, WAIT_TIME_60S);
        scrollToElement(findElementBy(paymentHistoryTabXpath));
    }

    @Override
    public boolean isDetailsPageVerified(String toAccount, String fromAccount, String amount, String date) throws Exception {
        waitForElementToLoadBy(paymentHistoryDetailsPageHeaderXpath, AutomationData.WAIT_TIME_20S);
        String detailsPageContent = replaceNBSP(findElementBy(new ByChained(paymentHistoryDetailsPageXpath, paymentHistoryDetailsPageContentXpath)).getAttribute("innerText")).trim();
        List<String> modalLabels = new ArrayList<>();
        /* Verify the Details Page Static Txt like "FROM/TO/AMOUNT"*/
        modalLabels.add(LocaleWeb.BillPayments.statusColHdr);
        modalLabels.add(LocaleWeb.BillPayments.amountColHdr);
        modalLabels.add(LocaleWeb.BillPayments.dateColHdr);
        modalLabels.add(LocaleWeb.BillPayments.typeColHdr);
        modalLabels.add(LocaleWeb.BillPayments.payeeColHdr);
        for (String label : modalLabels) {
            Assert.assertTrue(detailsPageContent.contains(label), String.format(
                    "Actual Txt '%s' does not contain the expected Txt '%s'", detailsPageContent, label));
        }
        /* Verify the Details Page Title*/
        String modalTitle = findElementBy(new ByChained(paymentHistoryDetailsPageXpath, paymentHistoryDetailsPageHeaderXpath)).getAttribute("innerText").trim();
        Assert.assertEquals(modalTitle, LocaleWeb.BillPayments.paymentHistoryDetailsTitle, String.format(
                "Actual Title '%s' does not match the  expected Title '%s'", modalTitle, LocaleWeb.BillPayments.paymentHistoryDetailsTitle));
        /* Verify the Details Page values from the table
         * Amount Value
         * FROM and TO Accounts*/
        //TO Account Check
        common.verifyNonFormattedTxt(detailsPageContent, toAccount.replaceAll("\\(", "").replaceAll("\\)", ""));
        //FROM Account Check
        //common.verifyNonFormattedTxt(detailsPageContent, fromAccount.replaceAll("\\(", "").replaceAll("\\)", ""));
        //AMOUNT Check
        common.verifyNonFormattedTxt(detailsPageContent, amount);
        //Transfer Date Check
        common.verifyNonFormattedTxt(detailsPageContent, date);
        common.verifyNonFormattedTxt(detailsPageContent,LocaleWeb.BillPayments.oneTimeTransaction );
        /* Verify the Details Page Links are present and Enabled
         * Cancel bill payment button should be enabled,text verification*/
        WebElement cancelTransElem = findElementBy(cancelPaymentXpath);
        Logger.logComment(String.format("Verifying on %s txt on Details Page", LocaleWeb.BillPayments.cancelPaymentsHistoryLink));
        Assert.assertEquals(cancelTransElem.getText().toLowerCase().trim(), LocaleWeb.BillPayments.cancelPaymentsHistoryLink.toLowerCase(), String.format(
                "Actual Txt '%s' does not match the  expected Txt '%s'", cancelTransElem.getText().toLowerCase().trim(), LocaleWeb.BillPayments.cancelPaymentsHistoryLink).toLowerCase());
        Assert.assertTrue(cancelTransElem.isEnabled() && cancelTransElem.isDisplayed(), "Cancel Transfer Link is not displayed or not enabled");
        return true;
    }

}


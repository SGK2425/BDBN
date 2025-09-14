package com.quantum.steps.ui.accountTransfers.transferActivity.transferHistory;

import com.google.common.collect.ImmutableMap;
import com.quantum.interfaces.TransferHistoryInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;
import org.testng.Assert;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import static com.quantum.steps.AutomationData.WAIT_TIME_20S;
import static com.quantum.steps.AutomationData.WAIT_TIME_60S;

public abstract class TransferHistoryBase extends PageObject_Base implements TransferHistoryInterface {

    //Map of Frequency and Type mapping
    public static Map<String, String> mapOfTableAPITypeAndUIType = ImmutableMap.<String, String>builder()
            .put(LocaleWeb.Type.recurring, LocaleWeb.AccountTransfers.repeating)
            .put(LocaleWeb.Type.once, LocaleWeb.AccountTransfers.oneTime)
            .build();

    public static final By transferActivityPageTxtXpath = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.AccountTransfers.transferActivityTxt));
    public static final By transferHistoryTableXpath = By.xpath("//app-transfer-history-tab//table[contains(@id,'fdc-table')]");
    private static final By transferHistoryTableRowXpath = By.xpath("//app-transfer-history-tab//table[contains(@id,'fdc-table')]/tbody/tr");

    public static final By transferHistoryTabXpath = By.xpath("//*[starts-with(@id,'0-content')]");
    private static final By printerIconXpath = By.xpath("//*[@icon='printer']");

    public static final By transferHistoryPaginationSectionXpath = By.xpath("//app-transfer-history-tab//fdc-pagination");
    private static final By transferHistoryContentXpath = By.xpath("//*[starts-with(@id,'tab-0-panel')]");
    public final String filterValueKey = "filterValueKey";
    private static ThreadLocal<ConcurrentHashMap<String, String>> transactionHistoryMapThread = ThreadLocal.withInitial(() -> new ConcurrentHashMap<>());
    private static final By transferHistoryDetailsBannerErrorXpath = By.xpath("//*[@id='transfer-history-details-banner-error']/div");
    private static final By errorRedIconXpath = By.xpath("//*[contains(@class,'icon notification-icon medium error-red')]");

    /**
     * Return the Transaction History ConcurrentHashMap for Verification *
     *
     * @return - Map Object <String,String>
     */
    public ConcurrentHashMap<String, String> getTransactionHistoryMap() {
        return transactionHistoryMapThread.get();
    }

    /**
     * Set the Transaction History ConcurrentHashMap for Verification  *
     *
     * @param transactionHistoryMap - ConcurrentHashMap Object <String,String>
     */
    public void setTransactionHistoryMap(ConcurrentHashMap<String, String> transactionHistoryMap) {
        transactionHistoryMapThread.set(transactionHistoryMap);
    }

    @Override
    public void waitForTransferHistoryToLoad() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(transferHistoryTabXpath, WAIT_TIME_60S);
        scrollToElement(findElementBy(transferHistoryTabXpath));
        waitForElementToLoadBy(transferHistoryTabXpath, WAIT_TIME_60S);
    }

    @Override
    public void clickOnTransferHistoryTab() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(transferHistoryTabXpath, WAIT_TIME_60S);
        scrollToElement(findElementBy(transferHistoryTabXpath));
        waitForElementToLoadBy(transferHistoryTabXpath, WAIT_TIME_60S);
        Logger.logComment(String.format("Clicking on '%s' link", transferHistoryTabXpath));
        findElementBy(transferHistoryTabXpath).click();
        waitForElementToLoadBy(transferHistoryContentXpath, WAIT_TIME_60S);
    }

    @Override
    public void detailsPageErrorBanner() throws Exception {
        Logger.logComment(String.format("Verifying Banner on '%s' Details Page", transferHistoryDetailsBannerErrorXpath));
        waitForAnElementPresenceToBeLocatedBy(transferHistoryDetailsBannerErrorXpath, WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(errorRedIconXpath,WAIT_TIME_20S);
        String bannerContent = findElementBy(transferHistoryDetailsBannerErrorXpath).getAttribute("innerText");
        Logger.logComment(String.format("Verifying Text '%s' on Error Banner Details Page", LocaleWeb.AccountTransfers.errorTransferBannerCode));
        Assert.assertTrue(bannerContent.contains(LocaleWeb.AccountTransfers.errorTransferBannerCode),
                String.format("Expected text '%s' not seen in the Banner content '%s'",LocaleWeb.AccountTransfers.errorTransferBannerCode,bannerContent));
        Logger.logComment(String.format("Verifying Text '%s' on Error Banner Details Page", LocaleWeb.AccountTransfers.referenceTooltipErrorTxt));
        Assert.assertTrue(bannerContent.contains(LocaleWeb.AccountTransfers.referenceTooltipErrorTxt),
                String.format("Expected text '%s' not seen in the Banner content '%s'",LocaleWeb.AccountTransfers.referenceTooltipErrorTxt,bannerContent));
    }
}

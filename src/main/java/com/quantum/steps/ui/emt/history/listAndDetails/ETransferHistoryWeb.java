package com.quantum.steps.ui.emt.history.listAndDetails;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.ui.emt.history.moneyYouSent.MoneyYouSentBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;

public class ETransferHistoryWeb extends ETransferHistoryBase {

    private static final By uiTransactionStatusSend = By.xpath("//tbody//td[4]//span[contains(@class, 'primary-text')]");
    private static final By uiTransactionStatusRequest = By.xpath("//tbody//td[4]//div[contains(@class, 'fdc-body2')]");
    public static final By detailsPageContentXpath = By.xpath("./div");

    @Override
    public String getConfirmationNumber() throws Exception {
        throw new Exception("Not yet implemented for Web");
    }

    @Override
    public void cancelMoneyTransfersSent() throws Exception {
        throw new Exception("Not yet implemented for Web");
    }

    @Override
    public void cancelMoneyRequestsSent() throws Exception {
        throw new Exception("Not yet implemented for Web");
    }

    @Override
    public void verifyMoneyTransferCancelled(String emtConfirmationNumber) throws Exception {
        throw new Exception("Not yet implemented for Web");
    }

    @Override
    public void verifyMoneyRequestCancelled(String emtConfirmationNumber) throws Exception {
        throw new Exception("Not yet implemented for Web");
    }

    @Override
    public void verifyHistoryCategoriesAndSelectMoneySent() throws Exception {
        throw new Exception("Not yet implemented for Web");
    }

    @Override
    public void verifyHistoryCategoriesAndSelectMoneyRequested() throws Exception {
        throw new Exception("Not yet implemented for Web");
    }

    @Override
    public void verifyHistoryCategoriesAndSelectMoneyReceived() throws Exception {
        throw new Exception("Not yet implemented for Web");
    }

    @Override
    public void verifyHistoryCategories() throws Exception {
        throw new Exception("Not yet implemented for Web");
    }

    @Override
    public void verifyHistoryListAndDetailForMoneySent() throws Exception {
        throw new Exception("Not yet implemented for Web");
    }

    @Override
    public void verifyHistoryListAndDetailForMoneyRequested() throws Exception {
        throw new Exception("Not yet implemented for Web");
    }

    @Override
    public void verifyHistoryListAndDetailForMoneyReceived() throws Exception {
        throw new Exception("Not yet implemented for Web");
    }

    @Override
    public void waitForMoneySentCategoryListToLoad() throws Exception {
        throw new Exception("Not yet implemented for Web");
    }

    @Override
    public void waitForMoneyRequestedCategoryListToLoad() throws Exception {
        throw new Exception("Not yet implemented for Web");
    }

    @Override
    public void waitForMoneyReceivedCategoryListToLoad() throws Exception {
        throw new Exception("Not yet implemented for Web");
    }

    @Override
    public boolean clickOnContactAndCheckConfirmationNumberOnDetails(WebElement rowToClick, String emtConfirmationNumber, By detailsPage) throws Exception {
        String transactionStatus;

        // Transaction status locator on Money Sent table vs Money Request / Money Received table is different, hence need this condition.
        if (detailsPage.equals(MoneyYouSentBase.moneySentDetailsPageXpath)) {
            transactionStatus = rowToClick.findElement(uiTransactionStatusSend).getAttribute("innerText").trim();
        } else {
            transactionStatus = rowToClick.findElement(uiTransactionStatusRequest).getAttribute("innerText").trim();
        }

        // Expecting a non cancelled transaction
        if (!transactionStatus.equalsIgnoreCase(LocaleWeb.ETransfer.cancelled)) {
            rowToClick.findElement(By.xpath(".//a")).click();
            waitForAnElementPresenceToBeLocatedBy(new ByChained(detailsPage, detailsPageContentXpath), AutomationData.WAIT_TIME_60S);
            common.verifyPageTitle(LocaleWeb.ETransfer.eTransferDetailsPageTitle);
            String pageContent = findElementBy(new ByChained(detailsPage, detailsPageContentXpath)).getAttribute("innerText");
            Logger.logComment(String.format("Verifying the value '%s' in content", emtConfirmationNumber));
            return pageContent.contains(emtConfirmationNumber);
        }
        return false;
    }
}

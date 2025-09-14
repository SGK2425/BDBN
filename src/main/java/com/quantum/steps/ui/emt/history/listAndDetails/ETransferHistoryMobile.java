package com.quantum.steps.ui.emt.history.listAndDetails;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;

public class ETransferHistoryMobile extends ETransferHistoryBase {

    static final By uiTransactionStatus = By.xpath("//div[contains(@class, 'fdc-body2')]");

    @Override
    public String getConfirmationNumber() throws Exception {
        throw new Exception("Not yet implemented for Mobile");
    }

    @Override
    public void cancelMoneyTransfersSent() throws Exception {
        throw new Exception("Not yet implemented for Mobile");
    }

    @Override
    public void cancelMoneyRequestsSent() throws Exception {
        throw new Exception("Not yet implemented for Mobile");
    }

    @Override
    public void verifyMoneyTransferCancelled(String emtConfirmationNumber) throws Exception {
        throw new Exception("Not yet implemented for Mobile");
    }

    @Override
    public void verifyMoneyRequestCancelled(String emtConfirmationNumber) throws Exception {
        throw new Exception("Not yet implemented for Mobile");
    }

    @Override
    public void verifyHistoryCategoriesAndSelectMoneySent() throws Exception {
        throw new Exception("Not yet implemented for Mobile");
    }

    @Override
    public void verifyHistoryCategoriesAndSelectMoneyRequested() throws Exception {
        throw new Exception("Not yet implemented for Mobile");
    }

    @Override
    public void verifyHistoryCategoriesAndSelectMoneyReceived() throws Exception {
        throw new Exception("Not yet implemented for Mobile");
    }

    @Override
    public void verifyHistoryCategories() throws Exception {
        throw new Exception("Not yet implemented for Mobile");
    }

    @Override
    public void verifyHistoryListAndDetailForMoneySent() throws Exception {
        throw new Exception("Not yet implemented for Mobile");
    }

    @Override
    public void verifyHistoryListAndDetailForMoneyRequested() throws Exception {
        throw new Exception("Not yet implemented for Mobile");
    }

    @Override
    public void verifyHistoryListAndDetailForMoneyReceived() throws Exception {
        throw new Exception("Not yet implemented for Mobile");
    }

    @Override
    public void waitForMoneySentCategoryListToLoad() throws Exception {
        throw new Exception("Not yet implemented for Mobile");
    }

    @Override
    public void waitForMoneyRequestedCategoryListToLoad() throws Exception {
        throw new Exception("Not yet implemented for Mobile");
    }

    @Override
    public void waitForMoneyReceivedCategoryListToLoad() throws Exception {
        throw new Exception("Not yet implemented for Mobile");
    }

    @Override
    public boolean clickOnContactAndCheckConfirmationNumberOnDetails(WebElement rowToClick, String emtConfirmationNumber, By detailsPage) throws Exception {
        String transactionStatus = rowToClick.findElement(uiTransactionStatus).getAttribute("innerText").trim();
        WebElement rowToClickElement = rowToClick.findElement(By.xpath(".//div[@role='link']"));
        if (!transactionStatus.equalsIgnoreCase(LocaleWeb.ETransfer.cancelled)) {
            Logger.logComment("Selected row will be clicked");
            common.scrollAndClickElement(rowToClickElement);
            waitForAnElementPresenceToBeLocatedBy(new ByChained(detailsPage, detailsPageContentXpath), AutomationData.WAIT_TIME_60S);
            common.verifyPageTitle(LocaleWeb.ETransfer.eTransferDetailsPageTitle);
            String pageContent = findElementBy(new ByChained(detailsPage, detailsPageContentXpath)).getAttribute("innerText");
            Logger.logComment(String.format("Verifying the value '%s' in content", emtConfirmationNumber));
            return pageContent.contains(emtConfirmationNumber);
        }
        return false;
    }
}
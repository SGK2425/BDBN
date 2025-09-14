package com.quantum.steps.ui.accountTransfers.makeATransfer;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.ui.accountTransfers.transferActivity.transferHistory.TransferHistoryWeb;
import org.openqa.selenium.By;
import org.testng.Assert;
public class MakeATransferWeb extends MakeATransferBase {

    private final By makeATransferTabXpath = By.xpath("//app-transfers//fdc-tab-container//*[contains(@id,'-tab-0')]");
    private final By transferActivityTabXpath = By.xpath("//app-transfers//fdc-tab-container//*[contains(@id,'-tab-1')]");
    private final By referenceTooltipXpath = By.xpath("((//table//*[@class='icon medium blue information']))[1]");
    private final By referenceTooltipContentXpath = By.xpath("(//table//div[contains(@id, 'referenceNumber-popover')]//div[@popovercontent])[1]");

    @Override
    public void waitForAccountTransfersToLoad() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(accountTransferPageTitleXpath, AutomationData.WAIT_TIME_20S);
        scrollToElement(accountTransferPageTitleXpath);
        waitForElementToLoadBy(accountTransferPageTitleXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(makeATransferTabXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(transferActivityTabXpath, AutomationData.WAIT_TIME_60S);
        common.verifyPageTitle(LocaleWeb.AccountTransfers.makeATransferLandingPageTitle);
    }

    @Override
    public void clickOnMakeATransferTab() throws Exception {
        waitForElementToPresentAndDisplayed(makeATransferTabXpath, AutomationData.WAIT_TIME_60S);
        Logger.logComment(String.format("Clicking on %s link", makeATransferTabXpath));
        findElementBy(makeATransferTabXpath).click();
    }

    @Override
    public void clickOnTransferActivityTab() throws Exception {
        waitForElementToLoadBy(transferActivityTabXpath, AutomationData.WAIT_TIME_60S);
        Logger.logComment(String.format("Clicking on %s link", transferActivityTabXpath));
        findElementBy(transferActivityTabXpath).click();
        waitForElementToLoadBy(TransferHistoryWeb.transferActivityPageTxtXpath, AutomationData.WAIT_TIME_60S);
    }
}
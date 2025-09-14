package com.quantum.steps.ui.accountTransfers.transferActivity.upcomingTransfers;

import com.quantum.interfaces.UpcomingTransfersInterface;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;

public abstract class UpcomingTransfersBase extends PageObject_Base implements UpcomingTransfersInterface {

    public static final By upcomingTransferTabXpath = By.xpath("//*[starts-with(@id,'1-content')]");
    private static final By upcomingTransferContentXpath = By.xpath("//*[starts-with(@id,'tab-1-panel')]");
    private static final By printerIconXpath = By.xpath("//*[@icon='printer']");

    @Override
    public void clickOnUpcomingTransfersTab() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(upcomingTransferTabXpath, AutomationData.WAIT_TIME_60S);
        scrollToElement(findElementBy(upcomingTransferTabXpath));
        waitForElementToLoadBy(upcomingTransferTabXpath, AutomationData.WAIT_TIME_60S);
        Logger.logComment(String.format("Clicking on %s link", upcomingTransferTabXpath));
        findElementBy(upcomingTransferTabXpath).click();
        waitForElementToLoadBy(upcomingTransferContentXpath, AutomationData.WAIT_TIME_60S);
    }

    public void waitForUpcomingTransfersToLoad() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(upcomingTransferTabXpath, AutomationData.WAIT_TIME_60S);
        scrollToElement(findElementBy(upcomingTransferTabXpath));
        waitForElementToLoadBy(upcomingTransferTabXpath, AutomationData.WAIT_TIME_60S);
        common.checkPrintElementOnScreen(printerIconXpath);
    }
}

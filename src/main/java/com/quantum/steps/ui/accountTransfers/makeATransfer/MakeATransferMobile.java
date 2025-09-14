package com.quantum.steps.ui.accountTransfers.makeATransfer;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import org.openqa.selenium.By;
public class MakeATransferMobile extends MakeATransferBase {

    private final By makeATransferTabXpath = By.xpath(String.format("//*[contains(@class,'tab-list disable-dropdown-mobile')]//span[contains(text(), '%s')]", LocaleWeb.AccountTransfers.makeATransferTitle));
    private final By transferActivityTabXpath = By.xpath(String.format("//*[contains(@class,'tab-list disable-dropdown-mobile')]//span[contains(text(), '%s')]", LocaleWeb.AccountTransfers.transferActivityLabel));

    @Override
    public void waitForAccountTransfersToLoad() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(accountTransferPageTitleXpath, AutomationData.WAIT_TIME_20S);
        scrollToElement(accountTransferPageTitleXpath);
        waitForElementToLoadBy(accountTransferPageTitleXpath, AutomationData.WAIT_TIME_1S);
    }

    @Override
    public void clickOnMakeATransferTab() throws Exception {
        waitForElementToPresentAndDisplayed(makeATransferTabXpath, AutomationData.WAIT_TIME_30S);
        findElementBy(makeATransferTabXpath).click();
    }

    @Override
    public void clickOnTransferActivityTab() throws Exception {
        waitForElementToPresentAndDisplayed(transferActivityTabXpath, AutomationData.WAIT_TIME_60S);
        findElementBy(transferActivityTabXpath).click();
    }
}

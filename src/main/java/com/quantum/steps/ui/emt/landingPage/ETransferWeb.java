/**
 * eTransfer WEB methods to be defined in here. Created by Vivek Gupta - 28th September 2020
 */
package com.quantum.steps.ui.emt.landingPage;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.ui.emt.history.moneyYouReceived.MoneyYouReceivedWeb;
import com.quantum.steps.ui.emt.history.moneyYouRequested.MoneyYouRequestedWeb;
import com.quantum.steps.ui.emt.history.moneyYouSent.MoneyYouSentWeb;
import org.openqa.selenium.By;
import org.testng.Assert;


public class ETransferWeb extends ETransferBase {

    private static final By sendRequestMoneyTabXpath = By.xpath("//app-emt//fdc-tab-container//*[contains(@id,'-tab-0')]");
    private static final By eTransferHistoryTabXpath = By.xpath("//app-emt//fdc-tab-container//*[contains(@id,'-tab-1')]");
    private static final By manageContactTabXpath = By.xpath("//app-emt//fdc-tab-container//*[contains(@id,'-tab-2')]");
    private static final By manageAutoDepositTabXpath = By.xpath("//app-emt//fdc-tab-container//*[contains(@id,'-tab-3')]");
    private static final By printerIconXpath = By.xpath("//*[@icon='printer']");
    private static final By moreTabsRightButtonXpath = By.xpath("//fdc-icon-button[@icon='chevron-right']//*[contains(@aria-label,'View more tabs')]");

    @Override
    public void verifyETransfersTabsLoaded() throws Exception {
        waitForElementToPresentAndDisplayed(sendRequestMoneyTabXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(eTransferHistoryTabXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(manageContactTabXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(manageAutoDepositTabXpath, AutomationData.WAIT_TIME_60S);
        String sendRequestMoneyTxt = findElementBy(sendRequestMoneyTabXpath).getAttribute("innerText");
        String eTransferHistoryTxt = findElementBy(eTransferHistoryTabXpath).getAttribute("innerText");
        String manageContactTxt = findElementBy(manageContactTabXpath).getAttribute("innerText");
        String manageAutoDepositTxt = findElementBy(manageAutoDepositTabXpath).getAttribute("innerText");
        Assert.assertEquals(sendRequestMoneyTxt, LocaleWeb.ETransfer.sendOrRequestMoney, String.format("Actual Tab Txt '%s' does not match expected Txt '%s'", sendRequestMoneyTxt, LocaleWeb.ETransfer.sendOrRequestMoney));
        Assert.assertEquals(eTransferHistoryTxt, LocaleWeb.ETransfer.eTransferHistory, String.format("Actual Tab Txt '%s' does not match expected Txt '%s'", eTransferHistoryTxt, LocaleWeb.ETransfer.eTransferHistory));
        Assert.assertEquals(manageContactTxt, LocaleWeb.ETransfer.manageContacts, String.format("Actual Tab Txt '%s' does not match expected Txt '%s'", manageContactTxt, LocaleWeb.ETransfer.manageContacts));
        Assert.assertEquals(manageAutoDepositTxt, LocaleWeb.ETransfer.manageAutoDeposit, String.format("Actual Tab Txt '%s' does not match expected Txt '%s'", manageAutoDepositTxt, LocaleWeb.ETransfer.manageAutoDeposit));
    }

    @Override
    public void clickOnSendOrRequestMoneyTab() throws Exception {
        waitForElementToPresentAndDisplayed(sendRequestMoneyTabXpath, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(sendRequestMoneyTabXpath);
    }

    @Override
    public void clickOnETransferHistoryTab() throws Exception {
        waitForElementToPresentAndDisplayed(eTransferHistoryTabXpath, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(eTransferHistoryTabXpath);
        waitForAnElementPresenceToBeLocatedBy(MoneyYouReceivedWeb.moneyYouReceivedTabXpath, AutomationData.WAIT_TIME_30S);
        waitForAnElementPresenceToBeLocatedBy(MoneyYouSentWeb.moneyYouSentTabXpath, AutomationData.WAIT_TIME_30S);
        waitForAnElementPresenceToBeLocatedBy(MoneyYouRequestedWeb.moneyYouRequestedTabXpath, AutomationData.WAIT_TIME_30S);
        waitForAnElementPresenceToBeLocatedBy(printerIconXpath, AutomationData.WAIT_TIME_60S);
        common.verifyTextByContainText(LocaleWeb.ETransfer.eTransferHistoryTxt);
    }

    @Override
    public void clickOnManageAutoDepositTab() throws Exception {
        waitForElementToPresentAndDisplayed(manageAutoDepositTabXpath, AutomationData.WAIT_TIME_60S);
        //Right Button is sometime seen based on length of TABS
        if (common.checkElementPresentOrNotAfter(moreTabsRightButtonXpath)) {
            findElementBy(moreTabsRightButtonXpath).click();
        }
        common.scrollAndClickElement(manageAutoDepositTabXpath);
    }

    @Override
    public void clickOnShowMoreContacts() throws Exception {
        Logger.logComment("Show more contacts not for web");
    }
}
/**
 * eTransfer mobile methods to be defined in here. Created by Roland Castelino - 9th March 2020
 */
package com.quantum.steps.ui.emt.landingPage;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.api.bos.emt.BOS_getEMTRecipientListV02;
import org.openqa.selenium.By;
import java.util.List;
import java.util.Map;

public class ETransferMobile extends ETransferBase {

    private static final By eTransferMenuTabXpath = By.xpath(String.format("//fdc-tab-container//li[3]/span[contains(text(),'%s')]", LocaleWeb.ETransfer.eTransferHistoryTitle));
    private static final By sendRequestMoneyTabXpath = By.xpath(String.format("//fdc-tab-container//li/span[contains(text(), '%s')]", LocaleWeb.ETransfer.sendOrRequestMoney));
    private static final By manageAutoDepositTabXpath = By.xpath(String.format("//fdc-tab-container//li/span[contains(text(), '%s')]", LocaleWeb.ETransfer.manageAutoDeposit));
    private static final By eTransferHistoryTitleTabXpath = By.xpath(String.format("//fdc-tab-container//li/span[contains(text(),'%s')]", LocaleWeb.ETransfer.eTransferHistoryTitle));

    @Override
    public void verifyETransfersTabsLoaded() throws Exception {
        waitForElementToPresentAndDisplayed(eTransferMenuTabXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void clickOnSendOrRequestMoneyTab() throws Exception {
        waitForElementToPresentAndDisplayed(sendRequestMoneyTabXpath, AutomationData.WAIT_TIME_60S);
        findElementBy(sendRequestMoneyTabXpath).click();
    }

    @Override
    public void clickOnETransferHistoryTab() throws Exception {
        waitForElementToPresentAndDisplayed(eTransferHistoryTitleTabXpath, AutomationData.WAIT_TIME_30S);
        clickElement(eTransferHistoryTitleTabXpath);
    }

    @Override
    public void clickOnManageAutoDepositTab() throws Exception {
        waitForElementToPresentAndDisplayed(manageAutoDepositTabXpath, AutomationData.WAIT_TIME_60S);
        findElementBy(manageAutoDepositTabXpath).click();
    }

    @Override
    public void clickOnShowMoreContacts() throws Exception {
        List<Map> recipientList = BOS_getEMTRecipientListV02.getRecipientList();
        if(recipientList.size() > 10) {
            findAndClickElementWithXpathUsingText(LocaleWeb.ETransfer.showMoreContacts);
        }
    }
}
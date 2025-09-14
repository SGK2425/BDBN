package com.quantum.steps.ui.emt.history.cancel;

import com.quantum.interfaces.CancelMoneyTransferInterface;
import com.quantum.listeners.CustomITestListener;
import com.quantum.locale.LocaleBase;
import com.quantum.locale.LocaleMobile;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.common.CommonFunctionsMWeb;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

import static java.lang.Thread.sleep;

public class CancelMoneyTransferMWeb extends PageObject_Base implements CancelMoneyTransferInterface {

    private static String cancelScreenHeaderLocator = String.format("//*[contains(@class, '%s') and contains(text(), '%s')]", CommonFunctionsMWeb.classTitle, LocaleMobile.EMTHistory.cancelETransferButton);
    private static String cancelEMTButtonLocator = String.format("//*[contains(text(), '%s')]/..", LocaleMobile.EMTHistory.btnCancelEMT);
    private static String cancelConfirmTitleLocator = String.format("//*[contains(@class, '%s') and contains(text(), '%s')]", CommonFunctionsMWeb.classTitle, LocaleMobile.SendMoney.reviewAndConfirm);
    private static String cancelConfirmButtonLocator = String.format("//*[contains(text(), '%s')]/..", LocaleMobile.EMTHistory.btnConfirmCancel);
    private static String allDoneLocator = String.format("//*[contains(text(), '%s')]/..", LocaleBase.Commons.allDoneCaps);
    private By pendingTransfers = By.xpath(String.format("//li[@ng-reflect-status-label='%s']|//li[@ng-reflect-status-label='%s']", LocaleMobile.Transfer.pendingLabel, LocaleMobile.Transfer.invalidEmailLabel));
    private By cancelTransferSentButton = By.xpath(String.format("//button[contains(text(),\"%s\")]", LocaleMobile.Transfer.cancelTransfer));
    private By cancelTransferRequestButton = By.xpath(String.format("//button[contains(text(),\"%s\")]", LocaleMobile.EMTHistory.cancelRequestButton));
    private By continueCancelTransferSentButton = By.xpath(String.format("//span[contains(text(),'%s')]/parent::button", LocaleMobile.Transfer.cancelTransaction));
    private By confirmCancelTransferSentButton = By.xpath(String.format("//span[contains(text(),\"%s\")]/parent::button", LocaleMobile.Transfer.confirmCancelTransaction));
    private By confirmCancelTransferRequestButton = By.xpath(String.format("//li[@ng-reflect-label=\"%s\"]", LocaleMobile.Transfer.confirmCancelTransaction));
    private static By accountListXpath = By.xpath(String.format("//div[@aria-label='%s']/select-list-item", LocaleMobile.Transfer.listOfAccounts));
    private static By allDoneButtonCapsXpath = By.xpath(String.format("//round-button[contains(@ng-reflect-analytics,'%s')]", LocaleMobile.Transfer.allDoneButtonCaps));
    private static By allDoneButtonLowerXpath = By.xpath(String.format("//round-button[contains(@ng-reflect-analytics,'%s')]", LocaleMobile.Transfer.allDoneButtonLower));

    private By paySectionFieldLocator(String label) {
        return By.xpath(String.format("//*[@ng-reflect-label='%s']", label));
    }

    @Override
    public void cancelAllPendingTransfersSent() throws Exception {
        int retryCount = 0;
        int retryMax = 20;
        eTransfer.navigateToETransfer();
        eTransfer.clickOnETransferHistoryTab();
        while (CustomITestListener.sentMoneyCancellationLockStatus && retryCount < retryMax) {
            sleep(AutomationData.WAIT_TIME_20_MS);
            retryCount++;
        }
        if (CustomITestListener.sentMoneyCancellationLockStatus) {
            Logger.logAction("Could not cancel sent money transfers because other threads were doing it");
        } else {
            CustomITestListener.sentMoneyCancellationLockStatus = true;
            try {
                findElementAndClickByText(LocaleMobile.EMTHistory.moneyYouSentOption);
                emtHistory.waitForMoneySentCategoryListToLoad();

                while (isElementExists(pendingTransfers)) {
                    findElementBy(pendingTransfers).click();
                    waitForElementToPresentAndDisplayed(cancelTransferSentButton, AutomationData.WAIT_TIME_5_MS);
                    findElementBy(cancelTransferSentButton).click();
                    selectBankAccForCancelTrans(0);
                    waitForElementToPresentAndDisplayed(continueCancelTransferSentButton, AutomationData.WAIT_TIME_5_MS);
                    findElementBy(continueCancelTransferSentButton).click();
                    waitForElementToPresentAndDisplayed(confirmCancelTransferSentButton, AutomationData.WAIT_TIME_5_MS);
                    findElementBy(confirmCancelTransferSentButton).click();
                    common.waitForLoadingIndicatorToDisappear();
                    waitForElementToPresentAndDisplayed(allDoneButtonLowerXpath, AutomationData.WAIT_TIME_20S);
                    findElementBy(allDoneButtonLowerXpath).click();
                    emtHistory.waitForMoneySentCategoryListToLoad();
                }
                CustomITestListener.sentMoneyCancellationLockStatus = false;
            } catch (Exception e) {
                CustomITestListener.sentMoneyCancellationLockStatus = false;
            }
        }
    }

    @Override
    public void cancelAllPendingTransfersRequested() throws Exception {
        int retryCount = 0;
        int retryMax = 20;
        eTransfer.navigateToETransfer();
        eTransfer.clickOnETransferHistoryTab();
        while (CustomITestListener.requestedMoneyCancellationLockStatus && retryCount < retryMax) {
            sleep(AutomationData.WAIT_TIME_20_MS);
            retryCount++;
        }
        if (CustomITestListener.requestedMoneyCancellationLockStatus) {
            Logger.logAction("Could not cancel requested money transfers because other threads were doing it");
        } else {
            CustomITestListener.requestedMoneyCancellationLockStatus = true;
            try {
                findElementAndClickByText(LocaleMobile.EMTHistory.moneyYouRequestedOption);
                emtHistory.waitForMoneyRequestedCategoryListToLoad();

                while (isElementExists(pendingTransfers)) {
                    findElementBy(pendingTransfers).click();
                    waitForElementToPresentAndDisplayed(cancelTransferRequestButton, AutomationData.WAIT_TIME_5_MS);
                    findElementBy(cancelTransferRequestButton).click();
                    waitForElementToPresentAndDisplayed(confirmCancelTransferRequestButton, AutomationData.WAIT_TIME_5_MS);
                    findElementBy(confirmCancelTransferRequestButton).click();
                    common.waitForLoadingIndicatorToDisappear();
                    emtHistory.waitForMoneyRequestedCategoryListToLoad();
                }
                CustomITestListener.requestedMoneyCancellationLockStatus = false;
            } catch (Exception e) {
                CustomITestListener.requestedMoneyCancellationLockStatus = false;
            }
        }
    }

    @Override
    public void waitForCancelTransfersScreenToLoad() throws Exception {
        waitForElementToLoadByLocator(cancelScreenHeaderLocator, AutomationData.WAIT_TIME_30_MS);
    }

    @Override
    public void selectDepositBackToAccount() throws Exception {
        findElementAndClickByText(LocaleMobile.EMTHistory.depositBackToAccount);
    }

    @Override
    public void selectAccountByIndex(int index) throws Exception {
        Logger.logAction("Select account in Cancel form");
        index = 1;

        eTransfer.setEMTTransactionType(LocaleMobile.EMTHistory.cancelETransferButton);
        accountList.selectAccountByIndex(index);
    }

    @Override
    public void completeCancelEMT() throws Exception {
        Logger.logComment("Completing Cancel by selecting 'Yes' on the Overlay");
        clickElementByXPath(cancelEMTButtonLocator);
        waitForElementToLoadByLocator(cancelConfirmTitleLocator, AutomationData.WAIT_TIME_30_MS);
        clickElementByXPath(cancelConfirmButtonLocator);
        waitForElementToLoadByLocator(allDoneLocator);
        clickElementByXPath(allDoneLocator);
        emtHistory.waitForMoneySentCategoryListToLoad();
    }

    private void selectBankAccForCancelTrans(int accountIndex) throws Exception {
        //List<Map> accountsFrom = BOS_InitTransfer.getAccountsWithCondition(BOS_Base.Key.fromList, "CAD", "BANK_ACCOUNT");
        //Assert.assertTrue(accountsFrom.size() >= accountIndex, String.format("Need at least '%s' Account available to Transfer From: CAD BANK_ACCOUNT", accountIndex));
        waitForElementToPresentAndDisplayed(paySectionFieldLocator(LocaleMobile.Transfer.depositBackToYourAccount), AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(paySectionFieldLocator(LocaleMobile.Transfer.depositBackToYourAccount), AutomationData.WAIT_TIME_30S);
        clickElement(paySectionFieldLocator(LocaleMobile.Transfer.depositBackToYourAccount));
        waitForElementToPresentAndDisplayed(accountListXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(accountListXpath, AutomationData.WAIT_TIME_30S);
        List<WebElement> accountList = findElementsBy(accountListXpath);
        String[] displayedTxt = accountList.get(accountIndex).getAttribute("innerText").split(" ");
        accountList.get(accountIndex).click();
    }
}

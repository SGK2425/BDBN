/**
 * Cancel Money Transfer related mobile methods to be defined in here. Created by Roland Castelino - 7th May 2020
 */
package com.quantum.steps.ui.emt.history.cancel;

import com.quantum.interfaces.CancelMoneyTransferInterface;
import com.quantum.locale.LocaleMobile;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.common.CommonFunctionsMobile;

public class CancelMoneyTransferMobile extends PageObject_Base implements CancelMoneyTransferInterface {

    // texts and labels
    private static String cancelTransfersLabel = "cancel e-transfer";
    public static String cancelTransferTitle = "Cancel this e-Transfer";
    private static String confirmCancel = "yes, cancel";
    // Locators
    private static String cancelTransferButtonLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, cancelTransfersLabel);
    private static String backToAccountLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, LocaleMobile.EMTHistory.depositBackToAccount);
    private String confirmCancelButtonLocator = String.format("//*[%s='%s']", CommonFunctionsMobile.idType, confirmCancel);

    @Override
    public void cancelAllPendingTransfersSent() throws Exception {
        throw new Exception("Not yet implemented for Mobile");
    }

    @Override
    public void cancelAllPendingTransfersRequested() throws Exception {
        throw new Exception("Not yet implemented for Mobile");
    }

    public void waitForCancelTransfersScreenToLoad() throws Exception {
        Logger.logAction("Waiting for Cancel eTransfer to Load");
        waitForElementToLoadByLocator(cancelTransferButtonLocator);
    }

    public void selectDepositBackToAccount() throws Exception {
        Logger.logAction("Select Deposit Back to Account");
        findElementAndClickByXpath(backToAccountLocator);
        accountList.waitForAccountsListToLoad();
    }

    public void selectAccountByIndex(int index) throws Exception {
        Logger.logAction("Select account in Cancel form");
        index = 1;

        eTransfer.setEMTTransactionType(LocaleMobile.EMTHistory.cancelETransferButton);
        accountList.selectAccountByIndex(index);
    }

    public void completeCancelEMT() throws Exception {
        Logger.logComment("Completing Cancel by selecting 'Yes' on the Overlay");
        findElementAndClickByXpath(cancelTransferButtonLocator);
        waitForElementToLoadByLocator(confirmCancelButtonLocator);
        clickButtonByLabel(confirmCancel);
        clickElementByXPath(CommonFunctionsMobile.allDoneLocator);
        common.waitForLoadingIndicatorToDisappear();
    }

}
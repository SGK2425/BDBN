package com.quantum.steps.ui.emt.history.cancel;

import com.quantum.interfaces.CancelMoneyTransferInterface;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;

public class CancelMoneyTransferOLB extends PageObject_Base implements CancelMoneyTransferInterface {

    private final String verifyEtransferCancelbtnID = "btnVerifyEtransferCancel";
    private final String EtransferCancelbtnID = "btnCancelEtransfer";
    private final String emtHistoryXpath = "//*[@id='sideMenu']//a[contains(.,'e-Transfer History')]";
    private final String cancelEransferSucessPageHeaderXpath = "//*[@id='homepage_right_column_body']/h2";
    private final String cancelEransferSucessPageHeaderText = "Your Interac e-Transfer has been cancelled";

    @Override
    public void cancelAllPendingTransfersSent() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void cancelAllPendingTransfersRequested() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void waitForCancelTransfersScreenToLoad() throws Exception {
        Logger.logComment("Waiting for cancel eTransfer page to load");
        waitForElementToLoadByID("mainHeader");
        verifyElementIDHasText("mainHeader", "Cancel E-Transfer");
    }

    @Override
    public void selectDepositBackToAccount() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void selectAccountByIndex(int index) throws Exception {
        Logger.logAction("Select account in Cancel form");
        index = 1;
        accountList.selectAccountByIndex(index);
    }

    @Override
    public void completeCancelEMT() throws Exception {
        Logger.logComment("Completing cancel e-Transfer");
        selectAccountByIndex(1);
        findElementAndClickByID(verifyEtransferCancelbtnID);
        waitForElementToLoadByID(EtransferCancelbtnID);
        findElementAndClickByID(EtransferCancelbtnID);
        verifyElementXpathHasText(cancelEransferSucessPageHeaderXpath, cancelEransferSucessPageHeaderText);
        findElementAndClickByXpath(emtHistoryXpath);
    }

}

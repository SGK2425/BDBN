package com.quantum.steps.ui.emt.requestMoney.confirmation;

import com.quantum.locale.LocaleOLB;
import com.quantum.steps.Logger;
import org.testng.Assert;

public class RequestMoneyConfirmationOLB extends RequestMoneyConfirmationBase {

    protected static final String mainHeaderID = "mainHeader";
    protected static final String confirmationNumberID = "//*[@id='homepage_right_column_body']/div[1]/p/b";
    protected static final String rmConfirmationLocator = "//*[@id='homepage_right_column_body']/h2";
    protected static final String rmInfoLocator = "//*[@class='bodyCopy']";
    protected static final String requestMoneyAmountLocator = "//*[@id='infoBox']/dl[3]/dd[1]";
    protected static final String requestMoneyAccountLocator = "//*[@id='infoBox']/dl[3]/dd[2]";
    protected static final String requestMoneyMessageLocator = "//*[@id='infoBox']/dl[3]/dd[3]";
    protected static final String rmSendAnotherBtn = String.format("//*[@id='ptBottomMenu']//*[contains(text(),'%s')]", LocaleOLB.RequestMoney.sendAnotherRequest);

    protected static final String rmConfirmationText = LocaleOLB.RequestMoney.confirmationMessage;
    protected static final String rmInfoText = LocaleOLB.RequestMoney.partialConfirmationText;

    @Override
    public void waitForConfirmationScreenToLoad() throws Exception {
        Logger.logAction("Wait for confirmation screen to load");
        waitForElementToLoadByID(mainHeaderID);
    }

    @Override
    public void verifyContentAndSelectAllDoneButton() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyContentAndSelectSendAnotherRequestButton() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyConfirmationContent() throws Exception {
        Logger.logAction("Verify content on the confirmation screen");
        waitForConfirmationScreenToLoad();

        String confirmationNumber = getElementTextByXPath(confirmationNumberID);
        Logger.logComment(String.format("Confirmation number of the Request Money transaction '%s'", confirmationNumber));
        moneyRequest.setConfirmationNumber(confirmationNumber);

        verifyElementXpathContainsPartialText(rmConfirmationLocator, rmConfirmationText);
        verifyElementXpathHasText(rmInfoLocator, String.format(rmInfoText, confirmationNumber));

        Logger.logAction("Verify Request Money Information");
        String onScreenAmount = getElementTextByXPath(requestMoneyAmountLocator).replaceAll(" ", "");
        Assert.assertEquals(onScreenAmount, moneyRequest.getAmount(), String.format("Request money amount (`%s`), does match with the expected amount: (`%s`)", onScreenAmount, moneyTransfer.getAmount()));
        verifyElementXpathHasText(requestMoneyAccountLocator, moneyRequest.getAccount());
        verifyElementXpathHasText(requestMoneyMessageLocator, moneyRequest.getMessage());

        // Creating the money request transaction object
        requestMoneyConfirmation.addToTransactionObject();
    }

    @Override
    public void selectSendAnotherRequestButton() throws Exception {
        Logger.logAction("Select send another request button");
        findElementAndClickByXpath(rmSendAnotherBtn);
    }

    @Override
    public void verifyContentAndSelectMayBeLaterButton() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyContentAndSelectViewRequestsButton() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyContentAndSelectNotNowButton() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyContentAndSelectSendNewRequestsButton() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void selectAllDoneButton() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }
}

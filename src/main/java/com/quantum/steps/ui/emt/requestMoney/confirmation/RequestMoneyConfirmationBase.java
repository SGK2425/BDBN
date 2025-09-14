package com.quantum.steps.ui.emt.requestMoney.confirmation;

import com.quantum.interfaces.RequestMoneyConfirmationInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.emt.BOS_cancelEMTMoneyRequest;
import com.quantum.steps.transactions.MoneyRequestTransactions;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;

import java.math.BigDecimal;
import java.util.ArrayList;

public abstract class RequestMoneyConfirmationBase extends PageObject_Base implements RequestMoneyConfirmationInterface {

    private static final By takeOverXpath = By.xpath("//app-request-money-step3//app-inline-takeover");
    private static final Takeover takeover = new Takeover(takeOverXpath, 3);
    private static final By takeOverContentXpath = By.xpath(".//*[@class='takeover-body']");
    private static final By takeOverTitleXpath = By.xpath(".//*[@id='request-money-step1-takeover-title']");
    private static final By confirmationNumberXpath = By.xpath(String.format(".//*[contains(text(),\"%s\")]", LocaleWeb.RequestMoney.confirmationNumberLabel));
    private static final By successImgXpath = By.xpath(".//*[starts-with(@id,'request-money-success-image-not-found')]");
    private static final By takeOverPrinterIconXpath = By.xpath(".//fdc-print-button[@id='request-money-print-button']");
    private static final By primaryButtonXpath = By.xpath(".//*[contains(@id,'request-money-step1-takeover-primary-button')]//button");
    private static final By eTransferHistoryButtonXpath = By.xpath(".//*[contains(@id,'request-money-step1-takeover-bottom-link')]//button");


    /**
     * Add the Mobile UI Money Request transaction to a JSONObject so that it can be compared later with Verification / Confirmation / History screens
     *
     * @throws Exception
     */
    public void addToTransactionObject() throws Exception {
        Logger.logAction("Creating Money Request Object");

        moneyRequest.setStatus(MoneyRequestTransactions.transactionStatus.IN_PROGRESS.toString());

        JSONObject sendEMTObj;
        sendEMTObj = moneyRequest.addTransaction(AutomationData.getApplicationType(), moneyRequest.getAmount(), moneyRequest.getAccount(), moneyRequest.getContactName(), moneyRequest.getContactEmail(),
                moneyRequest.getMessage(), moneyRequest.getSenderEmail(), moneyRequest.getStatus(), moneyRequest.getConfirmationNumber(),moneyRequest.getRequestEMTDate(),moneyRequest.getRequestEMTExpiryDate());

        moneyRequest.createTransactionObject(sendEMTObj);

        Logger.logComment("JSON Transaction: " + moneyRequest.getTotalMoneyRequests().toJSONString());

        moneyRequest.resetAll();
    }

    @Override
    public void bosCancelMoneyRequest() throws Exception {
        ArrayList<String> listAllConfirmationNumbers = moneyRequest.getAllConfirmationNumbersToBeCancelled();
        listAllConfirmationNumbers.forEach(confirmationNumber -> {
            Logger.logComment(String.format("Cancelling Money Request for confirmation Number: '%s'", confirmationNumber));
            if (confirmationNumber.length() > 0) {
                try {
                    BOS_cancelEMTMoneyRequest.bosCancelEMTMoneyRequest(confirmationNumber);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    @Override
    public void waitForConfirmationScreenToLoad() throws Exception {
        takeover.isModalOpen(AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void verifyContentAndSelectAllDoneButton() throws Exception {
        verifyConfirmationContent();
        selectAllDoneButton();
    }

    @Override
    public void verifyContentAndSelectSendAnotherRequestButton() throws Exception {
        verifyConfirmationContent();
    }

    @Override
    public void verifyConfirmationContent() throws Exception {
        Logger.logAction("Verify content on the confirmation screen");
        waitForConfirmationScreenToLoad();
        waitForAnElementPresenceToBeLocatedBy(new ByChained(takeOverXpath, successImgXpath), AutomationData.WAIT_TIME_60S);
        common.verifyPageTitle(LocaleWeb.RequestMoney.requestMoneyStep3PageTitle);
        //Take Over Primary Button Label check
        takeover.verifyPrimaryButtonOnStepX(3, primaryButtonXpath, LocaleWeb.RequestMoney.continueButton, LocaleWeb.RequestMoney.sendRequestButton, LocaleWeb.RequestMoney.step3ButtonLabel);
        String takeOverTileTxt = takeover.getModalTileOrBodyText(takeOverTitleXpath, AutomationData.WAIT_TIME_20S);
        Assert.assertTrue(takeOverTileTxt.contains(LocaleWeb.RequestMoney.requestMoney),
                String.format("Confirmation Msg '%s' not seen on Confirmation screen '%s'", LocaleWeb.RequestMoney.requestMoney, takeOverTileTxt));
        String expectedAmount = moneyRequest.getAmount().replace("$", "");
        expectedAmount = common.getCurrencyFormat(new BigDecimal(expectedAmount));
        String confirmationMsg = String.format(LocaleWeb.RequestMoney.confirmationMsg, expectedAmount, moneyRequest.getContactName(), moneyRequest.getContactEmail(), moneyRequest.getAccount());
        String confirmationDetailsOnScreen = takeover.getModalTileOrBodyText(takeOverContentXpath, AutomationData.WAIT_TIME_60S);
        Assert.assertTrue(confirmationDetailsOnScreen.contains(LocaleWeb.RequestMoney.allDoneLabel),
                String.format("Confirmation Msg '%s' not seen on Confirmation screen '%s'", LocaleWeb.RequestMoney.allDoneLabel, confirmationDetailsOnScreen));
        Assert.assertTrue(confirmationDetailsOnScreen.contains(confirmationMsg),
                String.format("Confirmation Msg '%s' not seen on Confirmation screen '%s'", confirmationMsg, confirmationDetailsOnScreen));
        Assert.assertTrue(confirmationDetailsOnScreen.contains(LocaleWeb.RequestMoney.confirmationScreenStaticText),
                String.format("Confirmation Msg '%s' not seen on Confirmation screen '%s'", LocaleWeb.RequestMoney.confirmationScreenStaticText, confirmationDetailsOnScreen));
        String confirmationNumber = takeover.getElementFromModal(confirmationNumberXpath).getAttribute("innerText");
        Assert.assertTrue(confirmationNumber.contains(LocaleWeb.RequestMoney.confirmationNumberLabel),
                String.format("Confirmation Msg '%s' not seen on Confirmation screen '%s'", LocaleWeb.RequestMoney.confirmationNumberLabel, confirmationNumber));
        confirmationNumber = confirmationNumber.replace(LocaleWeb.RequestMoney.confirmationNumberLabel, "").trim();
        Assert.assertTrue(confirmationNumber.length() > 0, "Confirmation Number# Not available");
        Logger.logComment(String.format("Confirmation Number generated : '%s'", confirmationNumber));
        moneyRequest.setConfirmationNumber(confirmationNumber);
        common.checkPrintElementOnScreen(new ByChained(takeOverXpath, takeOverPrinterIconXpath));
        common.checkImageElementOnScreen(new ByChained(takeOverXpath, eTransferHistoryButtonXpath));
    }

    @Override
    public void selectSendAnotherRequestButton() throws Exception {
        throw new Exception("Not yet implemented for WEB");
    }

    @Override
    public void verifyContentAndSelectMayBeLaterButton() throws Exception {
        throw new Exception("Not yet implemented for WEB");
    }

    @Override
    public void verifyContentAndSelectViewRequestsButton() throws Exception {
        throw new Exception("Not yet implemented for WEB");
    }

    @Override
    public void verifyContentAndSelectNotNowButton() throws Exception {
        throw new Exception("Not yet implemented for WEB");
    }

    @Override
    public void verifyContentAndSelectSendNewRequestsButton() throws Exception {
        throw new Exception("Not yet implemented for WEB");
    }

    @Override
    public void selectAllDoneButton() throws Exception {
        takeover.clickOnPrimaryButton();
        requestMoneyConfirmation.addToTransactionObject();
    }
}

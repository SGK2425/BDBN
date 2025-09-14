/**
 * Send Money Confirmation common methods to be defined in here. Created by Roland Castelino - 16th March 2020
 */
package com.quantum.steps.ui.emt.sendMoney.confirmation;

import com.quantum.interfaces.SendMoneyConfirmationInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.chs.ChannelServices_Base;
import com.quantum.steps.api.chs.emt.moneyTransfer.CHS_MoneyTransfer;
import com.quantum.steps.transactions.MoneyTransferTransactions;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Map;

public abstract class SendMoneyConfirmationBase extends PageObject_Base implements SendMoneyConfirmationInterface {

    private static final By takeOverXpath = By.xpath("//app-send-money-step3//app-inline-takeover");
    private static final Takeover takeover = new Takeover(takeOverXpath, 3);
    private static final By takeOverContentXpath = By.xpath(".//*[@class='takeover-body']");
    private static final By takeOverTitleXpath = By.xpath(".//*[@id='send-emt-step3-takeover-title']");
    private static final By referenceNumberXpath = By.xpath(String.format(".//*[contains(text(),\"%s\")]", LocaleWeb.SendMoney.yourReferenceNumberLabel));
    private static final By successImgXpath = By.xpath(".//*[starts-with(@id,'send-money-step-3-ere-image')]");
    private static final By takeOverPrinterIconXpath = By.xpath(".//fdc-print-button[@id='send-money-step-3-print-button']");
    private static final By primaryButtonXpath = By.xpath(".//*[contains(@id,'send-emt-step3-takeover-primary-button')]//button");
    private static final By eTransferHistoryButtonXpath = By.xpath(".//*[contains(@id,'send-emt-step3-takeover-bottom-link')]//button");

    /**
     * Add the Mobile UI Money Transfer transaction to a JSONObject so that it can be compared later with Verification / Confirmation / History screens
     *
     * @throws Exception
     */
    public void addToTransactionObject() throws Exception {
        Logger.logAction("Creating Money Transfer Object");

        moneyTransfer.setStatus(MoneyTransferTransactions.transactionStatus.IN_PROGRESS.toString());

        JSONObject sendEMTObj;
        sendEMTObj = moneyTransfer.addTransaction(AutomationData.getApplicationType(), moneyTransfer.getAmount(), moneyTransfer.getAccount(), moneyTransfer.getContactName(), moneyTransfer.getContactEmail(),
                moneyTransfer.getMessage(), moneyTransfer.getSenderEmail(), moneyTransfer.getStatus(), moneyTransfer.getConfirmationNumber(), moneyTransfer.getSendEMTDate(), moneyTransfer.getContactRegisterLegalNameKey());

        moneyTransfer.createTransactionObject(sendEMTObj);

        Logger.logComment("JSON Transaction: " + moneyTransfer.getTotalMoneyTransfers().toJSONString());

        moneyTransfer.resetAll();
    }

    @Override
    public String chsSendMoney() throws Exception {
        String token = CHS_MoneyTransfer.sendMoneyTransfers(1).get(0);
        if (isWeb()) {
            AutomationData.setApplicationType(AutomationData.ApplicationType.web);
        }
        Map moneyTransferMap = CHS_MoneyTransfer.getMoneyTransfer(token);
        moneyTransfer.setContactName((String) moneyTransferMap.get(ChannelServices_Base.Key.recipientName));
        moneyTransfer.setContactEmail((String) moneyTransferMap.get(ChannelServices_Base.Key.recipientEmailAddress));
        moneyTransfer.setAmount(String.valueOf(moneyTransferMap.get(ChannelServices_Base.Key.transactionAmount)));
        moneyTransfer.setStatus(MoneyTransferTransactions.transactionStatus.IN_PROGRESS.toString());
        moneyTransfer.setConfirmationNumber((String) moneyTransferMap.get(ChannelServices_Base.Key.customerTransactionNumber));
        String sentDate = (String) moneyTransferMap.get(ChannelServices_Base.Key.transactionDate);
        sentDate = sentDate.split("T")[0];
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date sentTransferDate = dateFormat.parse(sentDate);
        String expectedDate = common.getShortDateFormat(sentTransferDate);
        moneyTransfer.setSendEMTDate(expectedDate);
        sendMoneyConfirmation.addToTransactionObject();
        return token;
    }

    @Override
    public void waitForConfirmationScreenToLoad() throws Exception {
        takeover.isModalOpen(AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(takeOverTitleXpath, AutomationData.WAIT_TIME_60S);
        common.checkImageElementOnScreen(successImgXpath);
        common.checkPrintElementOnScreen(new ByChained(takeOverXpath, takeOverPrinterIconXpath));
        common.verifyPageTitle(LocaleWeb.SendMoney.sendMoneyStep3PageTitle);
    }

    @Override
    public void selectSendAnother() throws Exception {
        throw new Exception("Not yet implemented for CDB");
    }

    @Override
    public void verifySendMoneySuccessScreenDetails() throws Exception {
        Logger.logAction("Verify content on the confirmation screen");
        waitForConfirmationScreenToLoad();
        waitForAnElementPresenceToBeLocatedBy(new ByChained(takeOverXpath, successImgXpath), AutomationData.WAIT_TIME_60S);
        //Take Over Primary Button Label check
        takeover.verifyPrimaryButtonOnStepX(3, primaryButtonXpath, LocaleWeb.SendMoney.continueButton, LocaleWeb.SendMoney.sendMoneyButtonLabel, LocaleWeb.SendMoney.allDoneLabel);
        String takeOverTileTxt = takeover.getModalTileOrBodyText(takeOverTitleXpath, AutomationData.WAIT_TIME_20S);
        Assert.assertTrue(takeOverTileTxt.contains(LocaleWeb.SendMoney.sendMoneyTitleStep3),
                String.format("Confirmation Msg '%s' not seen on Confirmation screen '%s'", LocaleWeb.SendMoney.sendMoneyTitleStep3, takeOverTileTxt));
        String expectedAmount = moneyTransfer.getAmount().replace("$", "");
        expectedAmount = common.getCurrencyFormat(new BigDecimal(expectedAmount));
        String confirmationMsg = String.format(LocaleWeb.SendMoney.confirmationMsg, expectedAmount, moneyTransfer.getContactName(), moneyTransfer.getContactEmail(), moneyTransfer.getAccount());
        String confirmationDetailsOnScreen = takeover.getModalTileOrBodyText(takeOverContentXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(confirmationMsg);
        takeOverLabel.add(LocaleWeb.SendMoney.doneLabel);
        if (!moneyTransfer.isAutoDeposit()) {
            takeOverLabel.add(LocaleWeb.SendMoney.cancellationFeeLabel);
            takeOverLabel.add(LocaleWeb.SendMoney.cancellationFeeTxt);
        }
        takeOverLabel.add(LocaleWeb.SendMoney.updateBalanceLabel);
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(confirmationDetailsOnScreen.contains(label),
                    String.format("'%s' expected label not seen in actual content '%s'", label, confirmationDetailsOnScreen));
        });
        String referenceNumber = takeover.getElementFromModal(referenceNumberXpath).getAttribute("innerText");
        referenceNumber = referenceNumber.replace(LocaleWeb.SendMoney.yourReferenceNumberLabel, "").trim();
        Assert.assertTrue(referenceNumber.length() > 0, "Reference Number# Not available");
        Logger.logComment(String.format("Reference Number generated : '%s'", referenceNumber));
        moneyTransfer.setConfirmationNumber(referenceNumber);
        common.checkPrintElementOnScreen(new ByChained(takeOverXpath, takeOverPrinterIconXpath));
        waitForElementToPresentAndDisplayed(new ByChained(takeOverXpath, eTransferHistoryButtonXpath), AutomationData.WAIT_TIME_60S);
    }
}

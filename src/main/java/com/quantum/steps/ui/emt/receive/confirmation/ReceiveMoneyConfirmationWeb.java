package com.quantum.steps.ui.emt.receive.confirmation;

import com.quantum.interfaces.ReceiveMoneyConfirmationInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.emt.BOS_initReceiveEMTV02;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

public class ReceiveMoneyConfirmationWeb extends PageObject_Base implements ReceiveMoneyConfirmationInterface {

    private static final By formTitleLocator = By.xpath(String.format("//app-receive-money-step3//*[(@id ='cancel-emt-step3-takeover-title') and contains(text(), '%s')]", LocaleWeb.ReceiveMoney.formTitle));
    private static final By formContentXpath = By.xpath(".//*[@class='takeover-body']");
    private static final By takeOverXpath = By.xpath("//app-receive-money-step3//app-inline-takeover");
    private static final Takeover takeover = new Takeover(takeOverXpath, 3);
    private static final By successImgXpath = By.xpath("//*[@id='receive-money-step-3-success-image']");
    private static final By printIconXpath = By.xpath("//*[@id='receive-money-step-3-print-button']//a");
    private static final By allDoneButtonXpath = By.xpath(".//*[@id='cancel-emt-step3-takeover-primary-button']");
    private static final By eTransferHistoryButtonXpath = By.xpath(".//*[@id='cancel-emt-step3-takeover-bottom-link']");
    private static final By setupAutoDepositXpath = By.xpath(".//*[@id='receive-money-step-3auto-deposit-link']//a");
    private static final By updatedBalanceCardXpath = By.xpath(".//fdc-card//app-account-card-item//app-account-card-product//div");
    private static final By referenceNumberXpath = By.xpath(".//*[contains(@class,'fdc-subtitle2')]");

    @Override
    public void waitForConfirmationScreenToLoad() throws Exception {
        waitForElementToPresentAndDisplayed(formTitleLocator,AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(successImgXpath,AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(printIconXpath,AutomationData.WAIT_TIME_60S);
        common.verifyPageTitle(LocaleWeb.ReceiveMoney.depositMoneyStep3PageTitle);
    }

    @Override
    public void verifyConfirmationScreen() throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar calendar = Calendar.getInstance();
        Date today = calendar.getTime();
        String expectedDate = common.getShortDateFormat(today);
        String formContent = takeover.getModalTileOrBodyText(formContentXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(new ByChained(takeOverXpath,allDoneButtonXpath),AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(new ByChained(takeOverXpath,eTransferHistoryButtonXpath),AutomationData.WAIT_TIME_60S);
        //waitForAnElementPresenceToBeLocatedBy(new ByChained(takeOverXpath,setupAutoDepositXpath),AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(new ByChained(takeOverXpath,updatedBalanceCardXpath),AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.ReceiveMoney.doneLabel);
        takeOverLabel.add(LocaleWeb.ReceiveMoney.easierWayHdr);
        takeOverLabel.add(LocaleWeb.ReceiveMoney.easierWayTxt);
        takeOverLabel.add(LocaleWeb.ReceiveMoney.updatedBalanceHdr);
        int count = moneyReceive.getTotalMoneyReceiveCount();
        String confirmation = "";
        for (int i = 0; i < count; i++) {
            JSONObject transaction = moneyReceive.getTransaction(i);
            String amount = common.getCurrencyFormat(new BigDecimal((String) transaction.get(moneyReceive.getAmountKey())));
            String accountName = BOS_initReceiveEMTV02.getAccountNameToCredit();
            confirmation = String.format(LocaleWeb.ReceiveMoney.confirmationTxt,amount,
                    transaction.get(moneyReceive.getSenderNameKey()),accountName);
            Logger.logComment("Confirmation Msg : " + confirmation);
            takeOverLabel.add(confirmation);
            takeOverLabel.forEach(label -> {
                Logger.logComment(String.format("Verifying '%s' in confirmation content", label));
                Assert.assertTrue(formContent.contains(label),
                        String.format("Expected '%s' not seen in actual confirmation content '%s'", label, formContent));
            });
            waitForElementToPresentAndDisplayed(new ByChained(takeOverXpath,referenceNumberXpath), AutomationData.WAIT_TIME_20S);
            String refNumber = findElementBy(new ByChained(takeOverXpath,referenceNumberXpath)).getText().replaceAll("[^0-9]", "");
            Assert.assertTrue(refNumber.length() > 0, String.format("Reference Number cannot be blank: '%s'", findElementBy(new ByChained(takeOverXpath,referenceNumberXpath)).getText()));
            moneyReceive.updateConfirmationNumberOfTransaction(i,refNumber);
            moneyReceive.updateReceiveDateOfTransaction(i,expectedDate);
        }
    }

    @Override
    public void dismissConfirmationScreen() throws Exception {
        takeover.getElementFromModal(allDoneButtonXpath).click();
    }

    @Override
    public void navigateToAutoDepositForm() throws Exception {
        takeover.getElementFromModal(setupAutoDepositXpath).click();
    }
}

package com.quantum.steps.ui.emt.receive.review;

import com.quantum.interfaces.ReceiveMoneyReviewInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.testng.Assert;

import java.math.BigDecimal;
import java.util.ArrayList;

public class ReceiveMoneyReviewWeb extends PageObject_Base implements ReceiveMoneyReviewInterface {

    private static final By formTitleLocator = By.xpath(String.format("//app-receive-money-step2//*[(@id ='receive-money-step2-takeover-title') and contains(text(), '%s')]", LocaleWeb.ReceiveMoney.formTitle));
    private static final By formContentXpath = By.xpath(".//*[@class='takeover-body']");
    private static final By takeOverXpath = By.xpath("//app-receive-money-step2//app-inline-takeover");
    private static final Takeover takeover = new Takeover(takeOverXpath, 3);
    private static final By editButtonXpath = By.xpath("//*[@id='receive-money-step2-takeover-secondary-button']//button");
    private static final By cancelButtonXpath = By.xpath("//*[@id='receive-money-step2-takeover-bottom-link']//button");
    private static final By depositMoneyButtonXpath = By.xpath(".//*[@id='receive-money-step2-takeover-primary-button']//button");

    @Override
    public void waitForReviewScreenToLoad() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(formTitleLocator,AutomationData.WAIT_TIME_60S);
        common.verifyPageTitle(LocaleWeb.ReceiveMoney.depositMoneyStep2PageTitle);
    }

    @Override
    public void verifyReviewScreen() throws Exception {
        // Verify form headers, labels
        String formContent = takeover.getModalTileOrBodyText(formContentXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.ReceiveMoney.youAreAboutToDepositLabel);
        takeOverLabel.add(LocaleWeb.ReceiveMoney.fromLabel);
        takeOverLabel.add(LocaleWeb.ReceiveMoney.formDepositIntoAccountLabel);
        takeOverLabel.add(LocaleWeb.ReceiveMoney.securityQuestionLabel);
        takeOverLabel.add(LocaleWeb.ReceiveMoney.formMessageLabel);
        takeOverLabel.add(LocaleWeb.ReceiveMoney.yourAnswerLabel);
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(formContent.contains(label),
                    String.format("'%s' expected label not seen in actual content '%s'", label, formContent));
        });
        int count = moneyReceive.getTotalMoneyReceiveCount();
        ArrayList<String> takeOverValues = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            JSONObject transaction = moneyReceive.getTransaction(i);
            Logger.logComment(String.format("Validating details for Token: '%s'",transaction.get(moneyReceive.getTokenKey())));
            String amount = common.getCurrencyFormat(new BigDecimal((String) transaction.get(moneyReceive.getAmountKey())));
            takeOverValues.add(amount);
            takeOverValues.add((String) transaction.get(moneyReceive.getSenderNameKey()));
            takeOverValues.add((String) transaction.get(moneyReceive.getSecurityQuestionKey()));
            takeOverValues.add((String) transaction.get(moneyReceive.getSecurityAnswerKey()));
            takeOverValues.add((String) transaction.get(moneyReceive.getMessageKey()));
        }
        takeOverValues.forEach(label -> {
            Logger.logComment(String.format("Verifying the receive EMT value '%s' in review content", label));
            Assert.assertTrue(formContent.contains(label),
                    String.format("'%s' Expected receive EMT value not seen in actual review content '%s'", label, formContent));
        });
        takeover.verifyEditButtonOnStepX(2,editButtonXpath,LocaleWeb.ReceiveMoney.editButtonLabel);
        takeover.verifyExitButtonOnStepX(2,cancelButtonXpath,LocaleWeb.ReceiveMoney.cancelButtonLabel);
    }

    @Override
    public void depositMoney() throws Exception {
        takeover.clickOnPrimaryButton(depositMoneyButtonXpath);
    }
}

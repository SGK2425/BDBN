package com.quantum.steps.ui.emt.sendMoney.reviewScreen;

import com.quantum.interfaces.SendMoneyReviewInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.openqa.selenium.By;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

import static com.quantum.steps.ui.emt.sendMoney.form.SendMoneyFormSteps.getSecurityAnswer;
import static com.quantum.steps.ui.emt.sendMoney.form.SendMoneyFormSteps.getSecurityQuestion;

public class SendMoneyReviewBase extends PageObject_Base implements SendMoneyReviewInterface {
    private static final By takeOverXpath = By.xpath("//app-send-money-step2//app-inline-takeover");
    private static final Takeover takeover = new Takeover(takeOverXpath, 3);
    private static final By headingLocatorXpath = By.xpath(".//*[@id='send-money-step2-takeover-title']");
    private static final By recipientCardXpath = By.xpath(".//app-contact-card//div[contains(@class,'content')]");
    private static final By takeOverContentXpath = By.xpath(".//*[@class='takeover-body']");
    private static final By primaryButtonXpath = By.xpath(".//*[contains(@id,'takeover-primary-button')]//button");
    private static final By editButtonXpath = By.xpath(".//*[contains(@id,'takeover-secondary-button')]//button");
    private static final By exitButtonXpath = By.xpath(".//*[contains(@id,'takeover-bottom-link')]//button");

    @Override
    public void waitForReviewScreenToLoad() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(takeOverXpath, headingLocatorXpath), AutomationData.WAIT_TIME_60S);
        common.verifyPageTitle(LocaleWeb.SendMoney.sendMoneyStep2PageTitle);
    }

    @Override
    public void submitReviewAndConfirmScreen() throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar calendar = Calendar.getInstance();
        Date today = calendar.getTime();
        String expectedDate = common.getShortDateFormat(today);
        moneyTransfer.setSendEMTDate(expectedDate);
        takeover.clickOnPrimaryButton(primaryButtonXpath);
        

    }

    @Override
    public void verifyReviewScreen() throws Exception {
        String title = takeover.getElementFromModal(headingLocatorXpath).getAttribute("innerText");
        Assert.assertEquals(title.trim(), LocaleWeb.SendMoney.sendMoneyTitleStep2, "Review Screen Heading title does NOT match");
        String takeOverContent = takeover.getModalTileOrBodyText(takeOverContentXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.SendMoney.youAboutToSend);
        takeOverLabel.add(LocaleWeb.SendMoney.toLabel);
        takeOverLabel.add(LocaleWeb.SendMoney.fromAccountLabel);
        if (!moneyTransfer.isAutoDeposit()) {
            takeOverLabel.add(LocaleWeb.SendMoney.securityQuestionLabel);
            takeOverLabel.add(LocaleWeb.SendMoney.yourAnswerLabel);
        }
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(takeOverContent.contains(label),
                    String.format("'%s' expected label not seen in actual content '%s'", label, takeOverContent));
        });
        takeover.verifyPrimaryButtonOnStepX(2, primaryButtonXpath, LocaleWeb.SendMoney.continueButton, LocaleWeb.SendMoney.sendMoneyButtonLabel, LocaleWeb.SendMoney.allDoneLabel);
        takeover.verifyExitButtonOnStepX(2, exitButtonXpath, LocaleWeb.SendMoney.cancelButton);
        takeover.verifyEditButtonOnStepX(2, editButtonXpath, LocaleWeb.SendMoney.editButtonLabel);
    }

    @Override
    public void verifySendMoneyReviewScreenValues() throws Exception {
        String takeOverContent = takeover.getModalTileOrBodyText(takeOverContentXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverValues = new ArrayList<>();
        String expectedAmount = common.getCurrencyFormat(new BigDecimal(moneyTransfer.getAmount().replace("$", "")));
        takeOverValues.add(expectedAmount);
        takeOverValues.add(moneyTransfer.getMessage());
        if (!moneyTransfer.isAutoDeposit()) {
            takeOverValues.add(getSecurityQuestion());
            takeOverValues.add(getSecurityAnswer());
        }
        takeOverValues.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(takeOverContent.contains(label),
                    String.format("'%s' expected label not seen in actual content '%s'", label, takeOverContent));
        });
        moneyYouRequested.verifyContactCard(new ByChained(takeOverXpath, recipientCardXpath),
                moneyTransfer.getContactName(), moneyTransfer.getContactEmail());
    }
}

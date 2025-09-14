/**
 * Send Money Form mobile methods to be defined in here. Created by Vivek Gupta - 7th January 2022
 */
package com.quantum.steps.ui.emt.sendMoney.form;

import com.quantum.interfaces.SendMoneyFormInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.emt.BOS_initSendEMT;
import com.quantum.steps.ui.globals.freddy.ElementInLineErrors;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.openqa.selenium.By;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.math.BigDecimal;
import java.util.*;

public abstract class SendMoneyFormBase extends PageObject_Base implements SendMoneyFormInterface {

    private static final By takeOverXpath = By.xpath("//app-send-money-step1//app-inline-takeover");
    private static final Takeover takeover = new Takeover(takeOverXpath, 3);
    private static final By takeOverTitleXpath = By.xpath(".//*[@id='send-money-step1-takeover-title']");
    private static final By amountXpath = By.xpath("//app-send-money-step1//fdc-currency-input[@formcontrolname='amount']");
    private static final By fromYourAccountXpath = By.xpath("//app-send-money-step1//app-accounts-dropdown//fdc-dropdown");
    private static final By fromYourAccountSelectXpath = By.xpath("//app-send-money-step1//app-accounts-dropdown//fdc-dropdown//select");
    private static final By messageTxtAreaXpath = By.xpath("//fdc-text-area//textarea[@id='send-money-step1-text-area-id-textarea']");
    private static final By primaryButtonXpath = By.xpath(".//*[contains(@id,'takeover-primary-button')]//button");
    private static final By cancelButtonXpath = By.xpath(".//*[contains(@id,'takeover-bottom-link')]//button");
    private static final By sendMoneyTakeOverBodyXpath = By.xpath(".//*[@class='takeover-body']");
    private static final By recipientCardXpath = By.xpath(".//app-contact-card//div[contains(@class,'content')]");
    private static final By inputXpath = By.xpath(".//input");
    private static final By securityQuestionXpath = By.xpath("//app-send-money-step1//fdc-input[@formcontrolname='securityQuestion']");
    private static final By answerXpath = By.xpath("//app-send-money-step1//fdc-input[@formcontrolname='securityAnswer']");
    private static final By reAnswerXpath = By.xpath("//app-send-money-step1//fdc-input[@formcontrolname='securityReAnswer']");
    private static final By contactCardEditLinkXpath = By.xpath(String.format("//app-contact-card//fdc-link[@icon='edit']//*[contains(text(),'%s')]//ancestor::a",LocaleWeb.ETransfer.editContactLinkLabel));
    public static By takeoverConfirmCancellationStayButtonBy = By.xpath("//*[@id='send-money-step1-takeover-banner-secondary-button']//button");
    public static By takeoverConfirmCancellationLeaveButtonBy = By.xpath("//*[@id='send-money-step1-takeover-banner-primary-button']//button");


    @Override
    public void verifyEmptySendMoneyForm() throws Exception {
        String formContent = takeover.getModalTileOrBodyText(sendMoneyTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.SendMoney.contactLabel);
        takeOverLabel.add(LocaleWeb.SendMoney.fromYourAccountLabel);
        takeOverLabel.add(LocaleWeb.SendMoney.amountLabel);
        takeOverLabel.add(LocaleWeb.SendMoney.messageLabel);
        takeOverLabel.add(LocaleWeb.SendMoney.limitTxt);
        HashMap minMaxResponse = BOS_initSendEMT.bosGetMinMaxResponses();

        String maxPerDay = common.getCurrencyFormat(new BigDecimal((String) minMaxResponse.get(BOS_Base.Key.maxPerDay)));
        String maxPerWeek = common.getCurrencyFormat(new BigDecimal((String) minMaxResponse.get(BOS_Base.Key.maxPerWeek)));
        String maxPerMonth = common.getCurrencyFormat(new BigDecimal((String) minMaxResponse.get(BOS_Base.Key.maxPerMonth)));

        takeOverLabel.add(String.format(LocaleWeb.SendMoney.perDayLimitTxt, maxPerDay));
        takeOverLabel.add(String.format(LocaleWeb.SendMoney.perWeekLimit, maxPerWeek));
        takeOverLabel.add(String.format(LocaleWeb.SendMoney.perMonthLimitTxt, maxPerMonth));
        //AutoDeposit Msg for an AutoDeposit Contact
        if (moneyTransfer.isAutoDeposit()) {
            takeOverLabel.add(LocaleWeb.SendMoney.noSecurityQuestionHdr);
            takeOverLabel.add(String.format(LocaleWeb.SendMoney.noSecurityQuestionTxt, moneyTransfer.getSendEMTContactRegisterLegalName()));
        }
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(formContent.contains(label),
                    String.format("'%s' expected label not seen in actual content '%s'", label, formContent));
        });
        moneyYouRequested.verifyContactCard(new ByChained(takeOverXpath, recipientCardXpath),
                moneyTransfer.getContactName(), moneyTransfer.getContactEmail());

    }

    @Override
    public void verifyEmptySecurityQuestionAnswerOnSendMoneyForm() throws Exception {
        String formContent = takeover.getModalTileOrBodyText(sendMoneyTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.SendMoney.yourSecurityQuestionLabel);
        takeOverLabel.add(LocaleWeb.SendMoney.yourAnswerLabel);
        takeOverLabel.add(LocaleWeb.SendMoney.reAnswerLabel);
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(formContent.contains(label),
                    String.format("'%s' expected label not seen in actual content '%s'", label, formContent));
        });
    }

    @Override
    public void verifyMandatoryAmountInLineError() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(amountXpath, inputXpath), AutomationData.WAIT_TIME_60S);
        ElementInLineErrors fdcAmount = new ElementInLineErrors(amountXpath);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.SendMoney.amountInLineError));
        fdcAmount.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyMandatoryAccountInLineError() throws Exception {
        waitForElementToPresentAndDisplayed(fromYourAccountSelectXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors depositIntoAccount = new ElementInLineErrors(fromYourAccountXpath);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.SendMoney.accountInLineError));
        depositIntoAccount.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyMandatorySecurityQuestionInLineError() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(securityQuestionXpath, inputXpath), AutomationData.WAIT_TIME_60S);
        ElementInLineErrors fdcAmount = new ElementInLineErrors(securityQuestionXpath);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.SendMoney.securityQuestionInLineError));
        fdcAmount.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyMandatoryAnswerInLineError() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(answerXpath, inputXpath), AutomationData.WAIT_TIME_60S);
        ElementInLineErrors fdcAmount = new ElementInLineErrors(answerXpath);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.SendMoney.answerInLineError));
        fdcAmount.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyMandatoryReAnswerInLineError() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(reAnswerXpath, inputXpath), AutomationData.WAIT_TIME_60S);
        ElementInLineErrors fdcAmount = new ElementInLineErrors(reAnswerXpath);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.SendMoney.answerInLineError));
        fdcAmount.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyMaxAmountInLineError() throws Exception {
//       TO DO Implement Dynamically day limit amount changes per transaction of 0.40 less from initial 5000 limit
        scrollToElement(new ByChained(takeOverXpath, takeOverTitleXpath));
        HashMap minMaxResponse = BOS_initSendEMT.bosGetMinMaxResponses();
        String maxPerTrans = common.getCurrencyFormat(new BigDecimal((String) minMaxResponse.get(BOS_Base.Key.maxPerTrans)));
        waitForElementToPresentAndDisplayed(new ByChained(amountXpath, inputXpath), AutomationData.WAIT_TIME_60S);
        ElementInLineErrors fdcAmount = new ElementInLineErrors(amountXpath);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(String.format(LocaleWeb.SendMoney.maxAmountInLineError, maxPerTrans)));
        fdcAmount.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyInvalidQuestionAnswerInLineError() throws Exception {
        waitForElementToPresentAndDisplayed(securityQuestionXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors fdcQuestion = new ElementInLineErrors(securityQuestionXpath);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.SendMoney.invalidSecurityQuestionError));
        fdcQuestion.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        waitForElementToPresentAndDisplayed(answerXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors fdcAnswer = new ElementInLineErrors(answerXpath);
        errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.SendMoney.invalidSecurityAnswerError));
        fdcAnswer.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifySameQuestionAnswerInLineError() throws Exception {
        waitForElementToPresentAndDisplayed(securityQuestionXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors fdcQuestion = new ElementInLineErrors(securityQuestionXpath);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.SendMoney.questionSameAsAnswerError));
        fdcQuestion.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        waitForElementToPresentAndDisplayed(answerXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors fdcAnswer = new ElementInLineErrors(answerXpath);
        errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.SendMoney.answerSameAsQuestionError));
        fdcAnswer.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyMismatchedReAnswerInLineError() throws Exception {
        waitForElementToPresentAndDisplayed(reAnswerXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors fdcReAnswer = new ElementInLineErrors(reAnswerXpath);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.SendMoney.mismatchAnswerError));
        fdcReAnswer.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        waitForElementToPresentAndDisplayed(answerXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors fdcAnswer = new ElementInLineErrors(answerXpath);
        errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.SendMoney.mismatchAnswerError));
        fdcAnswer.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void enterAmount(String amount) throws Exception {
        scrollToElement(new ByChained(takeOverXpath, takeOverTitleXpath));
        moneyTransfer.setAmount(amount);
        ElementInLineErrors fdcAmount = new ElementInLineErrors(amountXpath);
        findElementBy(new ByChained(takeOverXpath, inputXpath)).click();
        findElementBy(new ByChained(takeOverXpath, inputXpath)).clear();
        fdcAmount.wipeOutText(inputXpath, AutomationData.WAIT_TIME_60S);
        if (LocaleWeb.isFrench()) {
            amount = amount.replace(".", ",");
        }
        fdcAmount.sendTextToInput(inputXpath, amount, AutomationData.WAIT_TIME_60S);
        fdcAmount.sendTab(inputXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void waitForSendMoneyForm() throws Exception {
        waitForNoContactSelectedSendMoneyForm();
        if (!moneyTransfer.isAutoDeposit()) {
            waitForAnElementPresenceToBeLocatedBy(new ByChained(securityQuestionXpath, inputXpath), AutomationData.WAIT_TIME_60S);
            waitForAnElementPresenceToBeLocatedBy(new ByChained(answerXpath, inputXpath), AutomationData.WAIT_TIME_60S);
            waitForAnElementPresenceToBeLocatedBy(new ByChained(reAnswerXpath, inputXpath), AutomationData.WAIT_TIME_60S);
        }
    }

    @Override
    public void waitForNoContactSelectedSendMoneyForm() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(takeOverXpath,AutomationData.WAIT_TIME_60S);
        takeover.isModalOpen(AutomationData.WAIT_TIME_60S);
        takeover.verifyPrimaryButtonOnStepX(1, primaryButtonXpath, LocaleWeb.SendMoney.continueButton, LocaleWeb.SendMoney.continueButton, LocaleWeb.SendMoney.sendMoneyButtonLabel);
        takeover.verifyExitButtonOnStepX(1, cancelButtonXpath, LocaleWeb.SendMoney.cancelButton);
        common.verifyPageTitle(LocaleWeb.SendMoney.sendMoneyStep1PageTitle);
    }

    @Override
    public void clickCancelButtonOnTakeOver() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(takeOverXpath, cancelButtonXpath),AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(new ByChained(takeOverXpath, cancelButtonXpath));
    }

    @Override
    public void enterMessage(String message) throws Exception {
        waitForElementToPresentAndDisplayed(messageTxtAreaXpath, AutomationData.WAIT_TIME_60S);
        findElementBy(messageTxtAreaXpath).sendKeys(message);
        moneyTransfer.setMessage(message);
    }

    @Override
    public void selectContinueButtonOnSendMoney() throws Exception {
        waitForSendMoneyForm();
        takeover.clickOnPrimaryButton();
    }

    @Override
    public String getSenderEmailInForm() throws Exception {
        throw new Exception("Not yet implemented for WEB");
    }

    @Override
    public void verifySendMoneyFormValues() throws Exception {
        throw new Exception("Not yet implemented for WEB");
    }

    @Override
    public void enterSecurityQuestionAnswer() throws Exception {
        enterSecurityQuestion(AutomationData.secQuestion);
        enterSecurityAnswer(AutomationData.enterSecurityAnswer);
        enterReAnswer(AutomationData.reenterSecurityAnswer);
    }

    @Override
    public void enterSecurityQuestion(String securityQuestion) throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(securityQuestionXpath, inputXpath), AutomationData.WAIT_TIME_60S);
        ElementInLineErrors fdcQuestion = new ElementInLineErrors(securityQuestionXpath);
        fdcQuestion.wipeOutText(inputXpath, AutomationData.WAIT_TIME_60S);
        fdcQuestion.sendTextToInput(inputXpath, securityQuestion, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void enterSecurityAnswer(String answer) throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(answerXpath, inputXpath), AutomationData.WAIT_TIME_60S);
        ElementInLineErrors fdcAnswer = new ElementInLineErrors(answerXpath);
        fdcAnswer.wipeOutText(inputXpath, AutomationData.WAIT_TIME_60S);
        fdcAnswer.sendTextToInput(inputXpath, answer, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void enterReAnswer(String reAnswer) throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(reAnswerXpath, inputXpath), AutomationData.WAIT_TIME_60S);
        ElementInLineErrors fdcReAnswer = new ElementInLineErrors(reAnswerXpath);
        fdcReAnswer.wipeOutText(inputXpath, AutomationData.WAIT_TIME_60S);
        fdcReAnswer.sendTextToInput(inputXpath, reAnswer, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public boolean isContactRegisteredForAutoDeposit() throws Exception {
        throw new Exception("Not yet implemented for WEB");
    }

    @Override
    public void waitForSecurityQAndAScreenToLoad() throws Exception {
        throw new Exception("Not yet implemented for WEB");
    }

    @Override
    public void selectFromAccountOnSendMoneyForm() throws Exception {
        waitForElementToPresentAndDisplayed(fromYourAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(fromYourAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        //SendKeys Blank to SelectBox to trigger the events
        findElementBy(fromYourAccountSelectXpath).sendKeys("");
        Select depositIntoAccount = new Select(findElementBy(fromYourAccountSelectXpath));
        String amount = moneyTransfer.getAmount().replace("$", "");
        Assert.assertNotNull(BOS_initSendEMT.bosGetAccountIndex(amount),String.format("No account found with balance greater than '%s' please recheck data",amount));
        int index = Integer.parseInt(BOS_initSendEMT.bosGetAccountIndex(amount));
        scrollToElement(new ByChained(takeOverXpath, takeOverTitleXpath));
        depositIntoAccount.selectByIndex(index + 1);
        String[] displayedTxt = depositIntoAccount.getFirstSelectedOption().getAttribute("innerText").split(" ");
        moneyTransfer.setAccount(displayedTxt[0]);
    }

    @Override
    public void clickEditOnContactCard() throws Exception {
        waitForElementToPresentAndDisplayed(contactCardEditLinkXpath,AutomationData.WAIT_TIME_20S);
        common.scrollAndClickElement(contactCardEditLinkXpath);
    }

    @Override
    public void verifySendMoneyTakeoverFromAccountPrefilled(String productName) throws Exception {
        takeover.isModalOpen(AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(fromYourAccountXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(fromYourAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        Select fromAccount = new Select(findElementBy(fromYourAccountSelectXpath));
        String actualSelectedValue = fromAccount.getFirstSelectedOption().getAttribute("innerText");
        Logger.logComment(String.format("Verifying product name '%s' is preselected in the from account on takeover",productName));
        Assert.assertTrue(actualSelectedValue.contains(productName),
                String.format("'%s' Expected product name not seen on drop down '%s'", productName, actualSelectedValue));
    }

    @Override
    public void clickOnTakeOverLeaveBanner() throws Exception {
        waitForElementToPresentAndDisplayed(takeoverConfirmCancellationLeaveButtonBy, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(takeoverConfirmCancellationLeaveButtonBy);
    }

}

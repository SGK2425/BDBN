package com.quantum.steps.ui.emt.receive.form;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.emt.BOS_initReceiveEMTV02;
import com.quantum.steps.ui.globals.freddy.ElementInLineErrors;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Takeover;
import com.quantum.steps.ui.login.LoginWeb;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static com.quantum.steps.api.chs.emt.moneyTransfer.CHS_MoneyTransfer.defaultAnswer;

public class ReceiveMoneyFormWeb extends ReceiveMoneyFormBase {

    private static final String formTitleLocator = String.format("//app-receive-money-step1//*[(@id ='receive-money-step1-takeover-title') and contains(text(), '%s')]", LocaleWeb.ReceiveMoney.formTitle);
    private static final By formContentXpath = By.xpath(".//*[@class='takeover-body']");
    private static final By takeOverXpath = By.xpath("//app-receive-money-step1//app-inline-takeover");
    private static final Takeover takeover = new Takeover(takeOverXpath, 3);
    private static final By answerXpath = By.xpath("//fdc-input[@id='receive-money-step1-answer']");
    private static final By answerInputXpath = By.xpath("//fdc-input[@id='receive-money-step1-answer']//input");
    private static final By depositIntoAccountXpath = By.xpath("//app-receive-money-step1//fdc-dropdown");
    private static final By depositIntoAccountSelectXpath = By.xpath("//app-receive-money-step1//fdc-dropdown//select");
    private static final By continueButtonXpath = By.xpath(".//*[@id='receive-money-step1-takeover-primary-button']//button");
    private static final String fromAccountStep2 = "//app-receive-money-step2//*[contains(text(),'%s')]";

    @Override
    public void navigateToReceiveForm(String token) throws Exception {
        moneyReceive.setToken(token);
        //Set the EMT transaction type since this takes us to Receive Money Form
        eTransfer.setEMTTransactionType(LocaleWeb.ETransfer.receiveMoney);
        String env = AutomationData.Environments.getWebEnv();
        Logger.logAction(String.format("Navigate to Receive Money form with token - %s", token));
        getDriver().manage().window().maximize();
        //URL is same as Legacy will change in the future
        //OLD URL: https://www.olb-%s.dev.bmo.com/onlinebanking/cgi-bin/netbnx/NBmain?&uP2PrpId=%s
        String navigationURL = AutomationData.Environments.getDeepLinkWebEnvironmentURL(AutomationData.DEEPLINK_TOKEN_PREFIX.RECEIVE.getPrefix(), token);
        //TODO : Remove the workaround once we have fix for FRENCH session
        if (LocaleWeb.isFrench()) {
            getDriver().get(getWebURL());
            acceptBrowserAlert();
            loginScreen.toggleLanguage();
            waitForElementToPresentAndDisplayed(By.xpath(LoginWeb.loginButtonLocator), AutomationData.WAIT_TIME_60S);
        }
        //TODO: Workaround END
        Logger.logComment(String.format("Navigating to the url '%s'", navigationURL));
        getDriver().get(navigationURL);
        acceptBrowserAlert();
        waitForElementToPresentAndDisplayed(By.xpath(LoginWeb.loginButtonLocator), AutomationData.WAIT_TIME_60S);
        loginScreen.verifyOnlineBankingForBusinessTile();
        Logger.logComment(String.format("Current Page url: '%s'", getDriver().getCurrentUrl()));
        String expectedURL = getWebRedirectURL().replace("index.html", "");
        Assert.assertTrue(getDriver().getCurrentUrl().contains(expectedURL),
                String.format("'%s' URL doesn't contain expected URL '%s'", getDriver().getCurrentUrl(), expectedURL));
    }

    @Override
    public void waitForReceiveMoneyFormToLoad() throws Exception {
        waitForElementToLoadByLocator(formTitleLocator);
        common.verifyPageTitle(LocaleWeb.ReceiveMoney.depositMoneyStep1PageTitle);
    }

    @Override
    public void verifyReceiveMoneyForm() throws Exception {
        waitForReceiveMoneyFormToLoad();
        takeover.clickOnPrimaryButton(continueButtonXpath);
        // Verify form headers, labels
        String formContent = takeover.getModalTileOrBodyText(formContentXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.ReceiveMoney.mandatoryTxt);
        takeOverLabel.add(LocaleWeb.ReceiveMoney.formAmountLabel);
        takeOverLabel.add(LocaleWeb.ReceiveMoney.formSenderLabel);
        takeOverLabel.add(LocaleWeb.ReceiveMoney.formMessageLabel);
        takeOverLabel.add(LocaleWeb.ReceiveMoney.securityQuestionLabel);
        takeOverLabel.add(LocaleWeb.ReceiveMoney.formEnterYourAnswerLabel);
        takeOverLabel.add(LocaleWeb.ReceiveMoney.formDepositIntoAccountLabel);
        takeOverLabel.add(LocaleWeb.ReceiveMoney.maxAmountTxt);
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(formContent.contains(label),
                    String.format("'%s' expected label not seen in actual content '%s'", label, formContent));
        });
        int count = moneyReceive.getTotalMoneyReceiveCount();
        ArrayList<String> takeOverValues = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            JSONObject transaction = moneyReceive.getTransaction(i);
            Logger.logComment(String.format("Validating details for Token: '%s'", transaction.get(moneyReceive.getTokenKey())));
            String amount = common.getCurrencyFormat(new BigDecimal((String) transaction.get(moneyReceive.getAmountKey())));
            takeOverValues.add(amount);
            takeOverValues.add((String) transaction.get(moneyReceive.getMessageKey()));
            takeOverValues.add((String) transaction.get(moneyReceive.getSenderNameKey()));
            takeOverValues.add((String) transaction.get(moneyReceive.getSecurityQuestionKey()));
        }
        takeOverValues.forEach(label -> {
            Logger.logComment(String.format("Verifying the receive EMT value '%s' in content", label));
            Assert.assertTrue(formContent.contains(label),
                    String.format("'%s' Expected receive EMT value not seen in actual content '%s'", label, formContent));
        });
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.ReceiveMoney.securityInlineError));
        ElementInLineErrors answers = new ElementInLineErrors(answerXpath);
        waitForAnElementPresenceToBeLocatedBy(answerXpath, AutomationData.WAIT_TIME_20S);
        answers.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.ReceiveMoney.accountInLineError));
        ElementInLineErrors depositIntoAccount = new ElementInLineErrors(depositIntoAccountXpath);
        waitForAnElementPresenceToBeLocatedBy(depositIntoAccountXpath, AutomationData.WAIT_TIME_20S);
        depositIntoAccount.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void fillReceiveMoneyFormAndProceed() throws Exception {
        // select account
        Select depositIntoAccount = new Select(findElementBy(depositIntoAccountSelectXpath));
        int index = Integer.parseInt(BOS_initReceiveEMTV02.bosGetAccountToCreditIndex());
        depositIntoAccount.selectByIndex(index + 1);
        String[] displayedTxt = depositIntoAccount.getFirstSelectedOption().getAttribute("innerText").split(" ");
        // enter security answer
        ElementInLineErrors answers = new ElementInLineErrors(answerXpath);
        answers.sendTextToInput(answerInputXpath, defaultAnswer, AutomationData.WAIT_TIME_60S);
        takeover.clickOnPrimaryButton(continueButtonXpath);
        receiveReview.waitForReviewScreenToLoad();
        By fromAccountXpath = By.xpath(String.format(fromAccountStep2, displayedTxt[0]));
        waitForElementToPresentAndDisplayed(fromAccountXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void verifyReceiveSameCardError() throws Exception {
        List<String> expectedContent = Arrays.asList(LocaleWeb.ReceiveMoney.hmmThisWontWork,
                "ER/J/EMT-R-CP-321", LocaleWeb.ReceiveMoney.receiveSameAsSenderErr);
        eTransfer.verifyErrorStateLandingPage(expectedContent);
    }

    @Override
    public void verifyInvalidReceiveTokenError() throws Exception {
        List<String> expectedContent = Arrays.asList(LocaleWeb.ReceiveMoney.hmmThisWontWork2,
                "ER/J/EMT-R-CP-305", LocaleWeb.ReceiveMoney.weCantFindETransfer, LocaleWeb.ReceiveMoney.businessBanking, LocaleWeb.ReceiveMoney.personalBanking);
        eTransfer.verifyErrorStateLandingPage(expectedContent);
    }

}

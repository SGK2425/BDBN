package com.quantum.steps.ui.emt.fulFill;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.emt.BOS_initFulfillMoneyRequest;
import com.quantum.steps.ui.globals.freddy.ElementInLineErrors;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Takeover;
import com.quantum.steps.ui.login.LoginWeb;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.math.BigDecimal;
import java.util.*;

public class FulFillMoneyWeb extends FulFillMoneyBase {

    private static final By formTitleXpath = By.xpath(String.format(".//*[contains(@id,'takeover-title') and contains(text(), '%s')]", LocaleWeb.FulfillMoney.formTitle));
    private static final By step3TitleXpath = By.xpath(String.format(".//*[contains(@id,'takeover-title') and contains(text(), '%s')]", LocaleWeb.FulfillMoney.step3Title));
    private static final By formContentXpath = By.xpath(".//*[@class='takeover-body']");
    private static final By step1TakeOverXpath = By.xpath("//app-fulfill-step1//app-inline-takeover");
    private static final By step2TakeOverXpath = By.xpath("//app-fulfill-step2//app-inline-takeover");
    private static final By step3TakeOverXpath = By.xpath("//app-fulfill-money-step3//app-inline-takeover");
    private static final By continueButtonXpath = By.xpath(".//*[@id='FULFILL-money-step1-takeover-primary-button']//button");
    private static final By recipientCardXpath = By.xpath(".//app-contact-card//div[contains(@class,'content')]");
    private static final By fromAccountXpath = By.xpath("//app-fulfill-step1//fdc-dropdown");
    private static final By fromAccountSelectXpath = By.xpath("//app-fulfill-step1//fdc-dropdown//select");
    private static final By messageXpath = By.xpath("//fdc-text-area[@id='request-money-step1-text-area']");
    private static final By messageInputXpath = By.xpath("//fdc-text-area//textarea[@id='request-money-step1-text-area-id-textarea']");
    private static final By successImgXpath = By.xpath("//*[@id='fulfill-money-step-3-success-image']");
    private static final By printIconXpath = By.xpath("//*[@id='fulfill-money-step-3-print-button']//a");
    private static final By referenceNumberXpath = By.xpath(".//*[contains(@class,'fdc-subtitle2')]");
    private static final By sendMoneyButtonXpath = By.xpath(".//*[@id='fulfill-money-step2-takeover-primary-button']//button");
    private static final By allDoneButtonXpath = By.xpath(".//*[@id='fulfill-emt-step3-takeover-primary-button']//button");
    private static final By updatedBalanceCardXpath = By.xpath(".//fdc-card//app-account-card-item//app-account-card-product//div");

    @Override
    public void navigateToFulFillForm(String token) throws Exception {
        //Set the EMT transaction type since this takes us to Fulfill Money Form
        eTransfer.setEMTTransactionType(LocaleWeb.ETransfer.fulFillRequest);
        String env = AutomationData.Environments.getWebEnv();
        Logger.logAction(String.format("Navigate to Fulfill Money form with token - %s", token));
        getDriver().manage().window().maximize();
        //URL is same as Legacy will change in the future
        //OLD URL: https://www.olb-%s.dev.bmo.com/onlinebanking/cgi-bin/netbnx/NBmain?&uP2PrpId=%s
        String navigationURL = AutomationData.Environments.getDeepLinkWebEnvironmentURL(AutomationData.DEEPLINK_TOKEN_PREFIX.FULFILL.getPrefix(), token);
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
        Assert.assertTrue(getDriver().getCurrentUrl().contains(expectedURL), String.format("'%s' URL doesn't contain expected URL '%s'", getDriver().getCurrentUrl(), expectedURL));
    }

    @Override
    public void waitForFulFillMoneyFormToLoad() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(step1TakeOverXpath, formTitleXpath), AutomationData.WAIT_TIME_60S);
        common.verifyPageTitle(LocaleWeb.FulfillMoney.acceptRequestStep1PageTitle);
    }

    @Override
    public void verifyFulFillMoneyForm() throws Exception {
        waitForFulFillMoneyFormToLoad();
        Takeover takeover = new Takeover(step1TakeOverXpath, 3);
        takeover.clickOnPrimaryButton(continueButtonXpath);
        //Verify form headers, labels
        String formContent = takeover.getModalTileOrBodyText(formContentXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.FulfillMoney.mandatoryTxt);
        takeOverLabel.add(LocaleWeb.FulfillMoney.formAmountLabel);
        takeOverLabel.add(LocaleWeb.FulfillMoney.formMessageLabel);
        takeOverLabel.add(LocaleWeb.FulfillMoney.formContactLabel);
        takeOverLabel.add(LocaleWeb.FulfillMoney.formRequesterMessageLabel);
        takeOverLabel.add(LocaleWeb.FulfillMoney.formAccountLabel);
        takeOverLabel.add(LocaleWeb.FulfillMoney.limitTxt);
        takeOverLabel.add(LocaleWeb.FulfillMoney.formExpiryDateLabel);
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' on Fulfill form screen", label));
            Assert.assertTrue(formContent.contains(label), String.format("'%s' expected label not seen on Fulfill form screen content '%s'", label, formContent));
        });
        int count = moneyFulfill.getTotalMoneyFulfilledCount();
        ArrayList<String> takeOverValues = new ArrayList<>();
        HashMap minMaxResponse = BOS_initFulfillMoneyRequest.bosGetMinMaxResponses();
        String maxPerTrans = common.getCurrencyFormat(new BigDecimal((String) minMaxResponse.get(BOS_Base.Key.maxPerTrans)));
        String maxPerDay = common.getCurrencyFormat(new BigDecimal((String) minMaxResponse.get(BOS_Base.Key.maxPerDay)));
        String maxPerWeek = common.getCurrencyFormat(new BigDecimal((String) minMaxResponse.get(BOS_Base.Key.maxPerWeek)));
        String maxPerMonth = common.getCurrencyFormat(new BigDecimal((String) minMaxResponse.get(BOS_Base.Key.maxPerMonth)));
        //Verify form values from Transaction
        for (int i = 0; i < count; i++) {
            JSONObject transaction = moneyFulfill.getTransaction(i);
            Logger.logComment(String.format("Validating details Fulfill form screen for Token: '%s'", transaction.get(moneyFulfill.getTokenKey())));
            String amount = common.getCurrencyFormat(new BigDecimal((String) transaction.get(moneyFulfill.getAmountKey())));
            takeOverValues.add(amount);
            takeOverValues.add((String) transaction.get(moneyFulfill.getMessageKey()));
            takeOverValues.add((String) transaction.get(moneyFulfill.getRequesterNameKey()));
            takeOverValues.add((String) transaction.get(moneyFulfill.getEMTExpiryDateKey()));
            takeOverValues.add(String.format(LocaleWeb.FulfillMoney.perDayLimitTxt, maxPerDay));
            takeOverValues.add(String.format(LocaleWeb.FulfillMoney.perWeekLimit, maxPerWeek));
            takeOverValues.add(String.format(LocaleWeb.FulfillMoney.perMonthLimitTxt, maxPerMonth));
            takeOverValues.add(String.format(LocaleWeb.FulfillMoney.requesterInformationTxt, transaction.get(moneyFulfill.getRequesterNameKey())));
            moneyYouRequested.verifyContactCard(new ByChained(step1TakeOverXpath, recipientCardXpath), (String) transaction.get(moneyFulfill.getRequesterNameKey()), (String) transaction.get(moneyFulfill.getRequesterEmailKey()));
        }
        takeOverValues.forEach(label -> {
            Logger.logComment(String.format("Verifying the value '%s' on Fulfill form screen", label));
            Assert.assertTrue(formContent.contains(label), String.format("'%s' expected value not seen in actual Fulfill form content '%s'", label, formContent));
        });
        //Verify form In line Error Message
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.FulfillMoney.accountMandatoryErr));
        ElementInLineErrors depositIntoAccount = new ElementInLineErrors(fromAccountXpath);
        scrollToElement(fromAccountSelectXpath);
        waitForAnElementPresenceToBeLocatedBy(fromAccountXpath, AutomationData.WAIT_TIME_20S);
        depositIntoAccount.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void fillFulFillMoneyFormAndProceed() throws Exception {
        Takeover takeover = new Takeover(step1TakeOverXpath, 3);
        Select depositIntoAccount = new Select(findElementBy(fromAccountSelectXpath));
        int count = moneyFulfill.getTotalMoneyFulfilledCount();
        int index = 0;
        for (int i = 0; i < count; i++) {
            JSONObject transaction = moneyFulfill.getTransaction(i);
            String amount = (String) transaction.get(moneyFulfill.getAmountKey());
            String apiIndex = BOS_initFulfillMoneyRequest.bosGetAccountToDebitIndex(amount);
            if (apiIndex != null) {
                index = Integer.parseInt(apiIndex);
            }
        }
        depositIntoAccount.selectByIndex(index + 1);
        String[] displayedTxt = depositIntoAccount.getFirstSelectedOption().getAttribute("innerText").split(" ");
        moneyFulfill.setAccount(displayedTxt[0]);
        //Enter Optional default message
        ElementInLineErrors answers = new ElementInLineErrors(messageXpath);
        answers.sendTextToInput(messageInputXpath, defaultMessage, AutomationData.WAIT_TIME_60S);
        takeover.clickOnPrimaryButton(continueButtonXpath);
        fulFillMoney.waitForReviewScreenToLoad();
    }

    @Override
    public void waitForReviewScreenToLoad() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(step2TakeOverXpath, formTitleXpath), AutomationData.WAIT_TIME_60S);
        common.verifyPageTitle(LocaleWeb.FulfillMoney.acceptRequestStep2PageTitle);
    }

    @Override
    public void verifyReviewScreen() throws Exception {
        Takeover takeover = new Takeover(step2TakeOverXpath, 3);
        //Verify form headers, labels
        String formContent = takeover.getModalTileOrBodyText(formContentXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.FulfillMoney.youAreAboutToSendTxt);
        takeOverLabel.add(LocaleWeb.FulfillMoney.toHeader);
        takeOverLabel.add(LocaleWeb.FulfillMoney.formAccountLabel);
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in Fulfill Review screen", label));
            Assert.assertTrue(formContent.contains(label), String.format("'%s' expected label not seen in actual Fulfill Review screen content '%s'", label, formContent));
        });
        int count = moneyFulfill.getTotalMoneyFulfilledCount();
        ArrayList<String> takeOverValues = new ArrayList<>();
        //Verify form values from Transaction
        for (int i = 0; i < count; i++) {
            JSONObject transaction = moneyFulfill.getTransaction(i);
            Logger.logComment(String.format("Validating Fulfill Review screen details for Token: '%s'", transaction.get(moneyFulfill.getTokenKey())));
            String amount = common.getCurrencyFormat(new BigDecimal((String) transaction.get(moneyFulfill.getAmountKey())));
            takeOverValues.add(amount);
            moneyYouRequested.verifyContactCard(new ByChained(step2TakeOverXpath, recipientCardXpath), (String) transaction.get(moneyFulfill.getRequesterNameKey()), (String) transaction.get(moneyFulfill.getRequesterEmailKey()));
        }
        takeOverValues.forEach(label -> {
            Logger.logComment(String.format("Verifying the Fulfill Review screen value '%s' in content", label));
            Assert.assertTrue(formContent.contains(label), String.format("'%s' expected value not seen in actual Fulfill Review screen content '%s'", label, formContent));
        });
    }

    @Override
    public void acceptRequest() throws Exception {
        Takeover takeover = new Takeover(step2TakeOverXpath, 3);
        takeover.clickOnPrimaryButton(sendMoneyButtonXpath);
    }

    @Override
    public void waitForConfirmationScreenToLoad() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(step3TakeOverXpath, formTitleXpath), AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(successImgXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(printIconXpath, AutomationData.WAIT_TIME_60S);
        common.verifyPageTitle(LocaleWeb.FulfillMoney.acceptRequestStep3PageTitle);
    }

    @Override
    public void verifyConfirmationScreen() throws Exception {
        Takeover takeover = new Takeover(step3TakeOverXpath, 3);
        // Verify form headers, labels
        String formContent = takeover.getModalTileOrBodyText(formContentXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.FulfillMoney.successMsg);
        takeOverLabel.add(LocaleWeb.FulfillMoney.updatedBalanceHdr);
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' on Fulfill confirmation screen content", label));
            Assert.assertTrue(formContent.contains(label), String.format("'%s' expected label not seen on Fulfill confirmation screen content '%s'", label, formContent));
        });
        int count = moneyFulfill.getTotalMoneyFulfilledCount();
        String accountName = moneyFulfill.getAccount();
        ArrayList<String> takeOverValues = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            JSONObject transaction = moneyFulfill.getTransaction(i);
            Logger.logComment(String.format("Validating details for Token: '%s'", transaction.get(moneyFulfill.getTokenKey())));
            String amount = common.getCurrencyFormat(new BigDecimal((String) transaction.get(moneyFulfill.getAmountKey())));
            takeOverValues.add(amount);

            String summaryMsg = String.format(LocaleWeb.FulfillMoney.summaryMsg, amount, transaction.get(moneyFulfill.getRequesterNameKey()), transaction.get(moneyFulfill.getRequesterEmailKey()), accountName);
            takeOverValues.add(summaryMsg);
        }
        takeOverValues.forEach(label -> {
            Logger.logComment(String.format("Verifying the value '%s' on Fulfill confirmation screen content", label));
            Assert.assertTrue(formContent.contains(label), String.format("'%s' expected value not seen on actual Fulfill confirmation screen content '%s'", label, formContent));
        });
        waitForElementToPresentAndDisplayed(new ByChained(step3TakeOverXpath, referenceNumberXpath), AutomationData.WAIT_TIME_20S);
        String refNumber = findElementBy(new ByChained(step3TakeOverXpath, referenceNumberXpath)).getText();
        Assert.assertTrue(refNumber.length() > 0, String.format("Reference Number cannot be blank: '%s'", refNumber));
        waitForElementToPresentAndDisplayed(new ByChained(step3TakeOverXpath, updatedBalanceCardXpath), AutomationData.WAIT_TIME_60S);
        String balanceCardTxt = findElementBy(new ByChained(step3TakeOverXpath, updatedBalanceCardXpath)).getAttribute("innerText");
        String balanceCardAccountName = accountName.replaceAll(" ", "");
        Assert.assertTrue(balanceCardTxt.contains(balanceCardAccountName), String.format("Expected '%s' not seen in actual balance card content '%s'", balanceCardAccountName, balanceCardTxt));
    }

    @Override
    public void doneConfirmationScreen() throws Exception {
        Takeover takeover = new Takeover(step3TakeOverXpath, 3);
        takeover.clickOnPrimaryButton(allDoneButtonXpath);
        accountSummary.waitForAccountsSummaryScreenToLoad();
    }

    @Override
    public void verifyFulfillRespondedSameCardError() throws Exception {
        List<String> expectedContent = Arrays.asList(LocaleWeb.FulfillMoney.sameCardAsRequester, "EF/J/EMT-F-CP-321", LocaleWeb.FulfillMoney.hmmThisWontWork);
        eTransfer.verifyErrorStateLandingPage(expectedContent);
    }

    @Override
    public void verifyInvalidFulfillTokenError() throws Exception {
        List<String> expectedContent = Arrays.asList(LocaleWeb.FulfillMoney.someWrongOurEnd, "EF/J/EMT-F-CP-511", LocaleWeb.FulfillMoney.weAreWorkingTryAgain);
        eTransfer.verifyErrorStateLandingPage(expectedContent);
    }


}

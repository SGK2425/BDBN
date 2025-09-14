package com.quantum.steps.ui.emt.history.moneyYouSent;

import com.quantum.interfaces.MoneyYouSentInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.emt.BOS_cancelEMT;
import com.quantum.steps.api.bos.emt.BOS_getEMTProfile;
import com.quantum.steps.api.bos.emt.BOS_initCancelEMT;
import com.quantum.steps.transactions.MoneyTransferTransactions;
import com.quantum.steps.ui.globals.freddy.ElementInLineErrors;
import com.quantum.steps.ui.globals.freddy.GlobalsBase;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Takeover;
import com.quantum.steps.ui.login.LoginWeb;
import io.restassured.response.Response;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.math.BigDecimal;
import java.util.*;

public abstract class MoneyYouSentBase extends PageObject_Base implements MoneyYouSentInterface {


    public static By moneyYouSentTabXpath = By.xpath("//app-emt-history//li[contains(@id,'tab-0')]");

    public static final By moneyYouSentPaginationSectionXpath = By.xpath("//app-emt-history-send//fdc-pagination");
    static final By dateHeadingColumnXpath = By.xpath(String.format("//app-emt-history-send//table//th//span[contains(text(),'%s')]", LocaleWeb.ETransfer.dateLabel));
    public static final By moneySentDetailsPageXpath = By.xpath("//app-sent-money-details-page//fdc-details-page");
    private static final By recipientCardXpath = By.xpath(".//app-contact-card//div[contains(@class,'content')]");
    private static final By formTitleXpath = By.xpath(String.format(".//*[contains(text(), '%s')]", LocaleWeb.CancelMoneyTransfer.formTitle));
    private static final By formContentXpath = By.xpath(".//*[@class='takeover-body']");
    private static final By step1TakeOverXpath = By.xpath("//app-cancel-emt-step1//app-inline-takeover");
    private static final Takeover step1Takeover = new Takeover(step1TakeOverXpath, 3);
    private static final By step2TakeOverXpath = By.xpath("//app-cancel-emt-step2//app-inline-takeover");
    private static final Takeover step2Takeover = new Takeover(step2TakeOverXpath, 3);
    private static final By step3TakeOverXpath = By.xpath("//app-cancel-emt-step3//app-inline-takeover");
    private static final Takeover step3Takeover = new Takeover(step3TakeOverXpath, 3);
    private static final By cancelETransferButtonXpath = By.xpath(".//*[contains(@id,'takeover-primary-button')]//button");
    private static final By depositIntoAccountXpath = By.xpath("//app-cancel-emt-step1//fdc-dropdown");
    private static final By depositIntoAccountSelectXpath = By.xpath("//app-cancel-emt-step1//fdc-dropdown//select");
    private static final By messageTxtAreaXpath = By.xpath("//app-cancel-emt-step1//fdc-text-area//textarea");
    private static final String fromAccountStep2 = "//app-cancel-emt-step2//*[contains(text(),'%s')]";
    private static final By editButtonXpath = By.xpath("//*[@id='cancel-emt-step2-takeover-secondary-button']//button");
    private static final By cancelButtonXpath = By.xpath("//*[@id='cancel-emt-step2-takeover-bottom-link']//button");
    private static final By updatedBalanceCardXpath = By.xpath("//app-accounts-list-group-item[@id='cancel-money-step-3-account-details']");
    private static final By referenceNumberXpath = By.xpath(".//*[contains(@class,'fdc-subtitle2')]");
    private static final By successImgXpath = By.xpath("//*[@id='cancel-emt-success-image-not-found']");
    private static final By cancelEMTPrintIconXpath = By.xpath("//*[@id='cancel-emt-print-button']//a");
    private static final By allDoneButtonXpath = By.xpath(".//*[@id='cancel-emt-step3-takeover-primary-button']//button");
    private static final By exitButtonXpath = By.xpath(".//*[@id='cancel-emt-step2-takeover-bottom-link']//button");
    private static final By overlayBannerXpath = By.xpath("//*[@id='cancel-emt-step1-takeover-banner']");
    private static final By overlayLeaveButton = By.xpath(".//*[@id='cancel-emt-step1-takeover-banner-primary-button']//button");
    static final By cancelRequestButtonXpath = By.xpath(".//fdc-button[contains(@id,'detail-cancel-emt-button')]//button");
    private static final By sendReminderButtonXpath = By.xpath(".//fdc-button[contains(@id,'detail-send-reminder-button')]//button");
    private static final By detailsPageTitleXpath = By.xpath(".//h1[contains(@class,'fdc-heading1')]");
    static final By detailsPageContentXpath = By.xpath("./div");
    private static final By printIconXpath = By.xpath(".//*[@icon='printer']");
    private static final By uiTransactionStatus = By.xpath("//tbody//td[4]//span[contains(@class, 'primary-text')]");
    private static final By sendReminderTitleXpath = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.SendMoney.sendReminderEmailTitle));
    private static final By sendReminderBannerXpath = By.xpath("//*[@id='send-reminder-takeover-banner']");
    private static final By sendReminderBannerContentXpath = By.xpath(".//*[contains(@class,'dismiss-message')]");
    private static final By bannerSendReminderButtonXpath = By.xpath(".//*[@id='send-reminder-takeover-banner-primary-button']//button");
    private static final By accountErrorLinkXpath = By.xpath(String.format("//fdc-link//a//span[contains(text(), \"%s\")]", LocaleWeb.CancelMoneyTransfer.accountMandatoryError));
    private static final String patternReferenceNumber = "^[A-Z0-9]{6,6}$";

    @Override
    public void bosCancelEMTTransaction() throws Exception {
        int count = moneyTransfer.getCountOfPendingMoneyTransfers();
        String confirmation;
        for (int i = 0; i < count; i++) {
            JSONObject transaction = moneyTransfer.getPendingTransaction(i);
            confirmation = (String) transaction.get(moneyTransfer.getConfirmationKey());
            Response response = BOS_initCancelEMT.bosInitCancelEMT(confirmation);
            if (response != null) {
                BOS_cancelEMT.bosCancelEMT();
            } else {
                Logger.logComment(String.format("'%s' confirmation number not found in Transaction History, could be already cancelled", confirmation));
            }
        }
    }

    @Override
    public void clickOnMoneyYouSentTab() throws Exception {
        waitForElementToPresentAndDisplayed(moneyYouSentTabXpath, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(moneyYouSentTabXpath);
    }

    @Override
    public void clickCancelOnMoneyYouSentDetails() throws Exception {
        findElementBy(new ByChained(moneySentDetailsPageXpath, cancelRequestButtonXpath)).click();
    }

    @Override
    public void clickSendReminderOnMoneyYouSentDetails() throws Exception {
        findElementBy(new ByChained(moneySentDetailsPageXpath, sendReminderButtonXpath)).click();
    }

    @Override
    public void navigateToCancelMoneyTransfersForm(String token) throws Exception {
        //Set the EMT transaction type since this takes us to Receive Money Form
        eTransfer.setEMTTransactionType(LocaleWeb.ETransfer.cancelMoney);
        String env = AutomationData.Environments.getWebEnv();
        Logger.logAction(String.format("Navigate to Cancel Money form with token - %s", token));
        getDriver().manage().window().maximize();
        //URL is same as Legacy will change in the future
        //OLD URL: https://www.olb-%s.dev.bmo.com/onlinebanking/cgi-bin/netbnx/NBmain?&uP2PrpId=%s
        String navigationURL = AutomationData.Environments.getDeepLinkWebEnvironmentURL(AutomationData.DEEPLINK_TOKEN_PREFIX.CANCEL.getPrefix(), token);
        //TODO : Remove the workaround once we have fix for FRENCH session
        if (LocaleWeb.isFrench()) {
            getDriver().get(getWebURL());
            acceptBrowserAlert();
            loginScreen.toggleLanguage();
            waitForElementToPresentAndDisplayed(By.xpath(LoginWeb.loginButtonLocator), AutomationData.WAIT_TIME_60S);
        }
        //TODO: Workaround END
        Logger.logComment(String.format("Navigating to the url '%s'", navigationURL));
        AutomationData.setApplicationType(AutomationData.ApplicationType.web);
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
    public void waitForCancelMoneyTransferFormToLoad() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(step1TakeOverXpath, formTitleXpath), AutomationData.WAIT_TIME_60S);
        common.verifyPageTitle(LocaleWeb.CancelMoneyTransfer.cancelTransferStep1PageTitle);
    }

    @Override
    public void waitForCancelMoneyTransferReviewScreenToLoad() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(step2TakeOverXpath, formTitleXpath), AutomationData.WAIT_TIME_60S);
        common.verifyPageTitle(LocaleWeb.CancelMoneyTransfer.cancelTransferStep2PageTitle);
    }

    @Override
    public void waitForCancelMoneyTransferConfirmationScreenToLoad() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(step3TakeOverXpath, formTitleXpath), AutomationData.WAIT_TIME_60S);
        common.checkImageElementOnScreen(successImgXpath);
        common.checkPrintElementOnScreen(cancelEMTPrintIconXpath);
        common.verifyPageTitle(LocaleWeb.CancelMoneyTransfer.cancelTransferStep3PageTitle);
    }

    @Override
    public void verifyCancelMoneyTransferForm() throws Exception {
        waitForCancelMoneyTransferFormToLoad();
        step1Takeover.clickOnPrimaryButton(cancelETransferButtonXpath);
        // Verify form headers, labels
        String formContent = step1Takeover.getModalTileOrBodyText(formContentXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.CancelMoneyTransfer.mandatoryTxt);
        takeOverLabel.add(LocaleWeb.CancelMoneyTransfer.formAmountLabel);
        takeOverLabel.add(LocaleWeb.CancelMoneyTransfer.formContactLabel);
        takeOverLabel.add(LocaleWeb.CancelMoneyTransfer.formDepositIntoAccountLabel);
        takeOverLabel.add(LocaleWeb.CancelMoneyTransfer.formMessageLabel);
        takeOverLabel.add(LocaleWeb.CancelMoneyTransfer.informationTxt);
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(formContent.contains(label),
                    String.format("'%s' expected label not seen in actual content '%s'", label, formContent));
        });
        int count = moneyTransfer.getCountOfPendingMoneyTransfers();
        ArrayList<String> takeOverValues = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            JSONObject transaction = moneyTransfer.getPendingTransaction(i);
            String expectedAmount = transaction.get(moneyTransfer.getAmountKey()).toString().replace("$", "");
            expectedAmount = common.getCurrencyFormat(new BigDecimal(expectedAmount));
            Logger.logComment(String.format("Validating details for Token: '%s'", transaction.get(moneyTransfer.getConfirmationKey())));
            takeOverValues.add(expectedAmount);
            moneyYouRequested.verifyContactCard(new ByChained(step1TakeOverXpath, recipientCardXpath), (String) transaction.get(moneyTransfer.getContactNameKey()), (String) transaction.get(moneyTransfer.getContactEmailKey()));
        }
        takeOverValues.forEach(label -> {
            Logger.logComment(String.format("Verifying the receive EMT value '%s' in content", label));
            Assert.assertTrue(formContent.contains(label),
                    String.format("'%s' Expected receive EMT value not seen in actual content '%s'", label, formContent));
        });
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.CancelMoneyTransfer.accountMandatoryError));
        ElementInLineErrors answers = new ElementInLineErrors(depositIntoAccountXpath);
        waitForAnElementPresenceToBeLocatedBy(depositIntoAccountXpath, AutomationData.WAIT_TIME_20S);
        answers.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));

        // Checking inline error banners
        ArrayList<By> inlineErrorBanner = new ArrayList<>();
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerXpath);
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerHeadingXpath);
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerContentXpath);
        inlineErrorBanner.add(accountErrorLinkXpath);
        common.verifyErrorBannerWithScrollability(inlineErrorBanner);
        common.verifyElementFocused(depositIntoAccountSelectXpath);
    }

    @Override
    public void fillCancelMoneyTransferFormAndProceed(String message) throws Exception {
        // select account
        Select depositIntoAccount = new Select(findElementBy(depositIntoAccountSelectXpath));
        List<Map> accountToCreditMap = BOS_getEMTProfile.getAccounts(BOS_Base.Key.accountsToCredit);
        int index = Integer.parseInt((String) accountToCreditMap.get(0).get(BOS_Base.Key.index));
        depositIntoAccount.selectByIndex(index + 1);
        String[] displayedTxt = depositIntoAccount.getFirstSelectedOption().getAttribute("innerText").split(" ");
        int count = moneyTransfer.getCountOfPendingMoneyTransfers();
        for (int i = 0; i < count; i++) {
            JSONObject transaction = moneyTransfer.getPendingTransaction(i);
            String confirmationNumber = (String) transaction.get(moneyTransfer.getConfirmationKey());
            Logger.logComment(String.format("Validating details for Token: '%s'", confirmationNumber));
            moneyTransfer.updateAccountOfTransaction(confirmationNumber, displayedTxt[0]);
        }
        // Enter Message
        findElementBy(messageTxtAreaXpath).sendKeys(message);
        step1Takeover.clickOnPrimaryButton(cancelETransferButtonXpath);
        waitForCancelMoneyTransferReviewScreenToLoad();
    }

    @Override
    public void clickCancelTransferButtonOnReviewScreen() throws Exception {
        step2Takeover.clickOnPrimaryButton(cancelETransferButtonXpath);
    }

    @Override
    public void clickOnExitButtonReviewScreen() throws Exception {
        step2Takeover.clickOnExitButton(exitButtonXpath);
    }

    @Override
    public void clickOnBannerLeaveButton() throws Exception {
        waitForElementToPresentAndDisplayed(overlayBannerXpath, AutomationData.WAIT_TIME_60S);
        findElementBy(new ByChained(overlayBannerXpath, overlayLeaveButton)).click();
    }


    @Override
    public void verifyCancelMoneyTransferReviewScreen() throws Exception {
        // Verify form headers, labels
        String formContent = step2Takeover.getModalTileOrBodyText(formContentXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.CancelMoneyTransfer.youAreAboutToCancel);
        takeOverLabel.add(LocaleWeb.CancelMoneyTransfer.formContactLabel);
        takeOverLabel.add(LocaleWeb.CancelMoneyTransfer.formDepositIntoAccountLabel);
        takeOverLabel.add(LocaleWeb.CancelMoneyTransfer.formMessageLabel);
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(formContent.contains(label),
                    String.format("'%s' expected label not seen in actual content '%s'", label, formContent));
        });
        int count = moneyTransfer.getCountOfPendingMoneyTransfers();
        ArrayList<String> takeOverValues = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            JSONObject transaction = moneyTransfer.getPendingTransaction(i);
            Logger.logComment("Transaction object: " + transaction.toJSONString());
            By fromAccountXpath = By.xpath(String.format(fromAccountStep2, transaction.get(moneyTransfer.getAccountKey())));
            waitForElementToPresentAndDisplayed(fromAccountXpath, AutomationData.WAIT_TIME_60S);
            String expectedAmount = transaction.get(moneyTransfer.getAmountKey()).toString().replace("$", "");
            expectedAmount = common.getCurrencyFormat(new BigDecimal(expectedAmount));
            Logger.logComment(String.format("Validating details for Token: '%s'", transaction.get(moneyTransfer.getConfirmationKey())));
            takeOverValues.add(expectedAmount);
            moneyYouRequested.verifyContactCard(new ByChained(step2TakeOverXpath, recipientCardXpath), (String) transaction.get(moneyTransfer.getContactNameKey()), (String) transaction.get(moneyTransfer.getContactEmailKey()));
        }
        takeOverValues.forEach(label -> {
            Logger.logComment(String.format("Verifying the receive EMT value '%s' in review content", label));
            Assert.assertTrue(formContent.contains(label),
                    String.format("'%s' Expected receive EMT value not seen in actual review content '%s'", label, formContent));
        });
        step2Takeover.verifyEditButtonOnStepX(2, editButtonXpath, LocaleWeb.CancelMoneyTransfer.editButtonLabel);
        step2Takeover.verifyExitButtonOnStepX(2, cancelButtonXpath, LocaleWeb.CancelMoneyTransfer.exitButtonLabel);
    }

    @Override
    public void verifyCancelMoneyTransferConfirmationScreen() throws Exception {
        waitForCancelMoneyTransferConfirmationScreenToLoad();
        waitForAnElementPresenceToBeLocatedBy(new ByChained(step3TakeOverXpath, allDoneButtonXpath), AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(new ByChained(step3TakeOverXpath, updatedBalanceCardXpath), AutomationData.WAIT_TIME_60S);
        // Verify form headers, labels
        String formContent = step3Takeover.getModalTileOrBodyText(formContentXpath, AutomationData.WAIT_TIME_60S);
        Logger.logComment(String.format("Confirmation screen content : %s", formContent));
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.CancelMoneyTransfer.doneLabel);
        takeOverLabel.add(LocaleWeb.CancelMoneyTransfer.updatedBalanceHdr);
        int count = moneyTransfer.getCountOfPendingMoneyTransfers();
        String confirmation = "", accountName = "";
        for (int i = 0; i < count; i++) {
            JSONObject transaction = moneyTransfer.getPendingTransaction(i);
            String expectedAmount = transaction.get(moneyTransfer.getAmountKey()).toString().replace("$", "");
            expectedAmount = common.getCurrencyFormat(new BigDecimal(expectedAmount));
            String confirmationNumber = (String) transaction.get(moneyTransfer.getConfirmationKey());
            confirmation = String.format(LocaleWeb.CancelMoneyTransfer.confirmationTxt, expectedAmount,
                    transaction.get(moneyTransfer.getContactNameKey()), transaction.get(moneyTransfer.getContactEmailKey()), transaction.get(moneyTransfer.getAccountKey()));
            accountName = (String) transaction.get(moneyTransfer.getAccountKey());
            moneyTransfer.updateStatusOfTransaction(confirmationNumber, MoneyTransferTransactions.transactionStatus.CANCELLED.toString());
        }
        Logger.logComment("Confirmation Msg : " + confirmation);
        takeOverLabel.add(confirmation);
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying '%s' in confirmation content", label));
            Assert.assertTrue(formContent.contains(label),
                    String.format("Expected '%s' not seen in actual confirmation content '%s'", label, formContent));
        });

        // Replace all new line characters
        String balanceCardTxt = findElementBy(new ByChained(step3TakeOverXpath, updatedBalanceCardXpath)).getAttribute("innerText").replaceAll("[\\t\\n\\r]+"," ");
        Assert.assertTrue(balanceCardTxt.contains(accountName),
                String.format("Expected '%s' not seen in actual balance card content '%s'", accountName, balanceCardTxt));
        String refNumber = findElementBy(new ByChained(step3TakeOverXpath, referenceNumberXpath)).getText();
        Assert.assertTrue(isPatternMatches(refNumber.split(": ")[1], patternReferenceNumber), String.format("Reference Number pattern does NOT match: '%s'", refNumber));
    }

    @Override
    public void verifyAutoDepositTransactionOnMoneyYouSent() throws Exception {
        int rowNumberToClick = searchAndVerifyDetailsOnMoneyYouSent(true);
        Assert.assertTrue(rowNumberToClick >= 0, "Auto Deposit record not found on the table");
    }

    @Override
    public void clickSendReminderOnBanner() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(sendReminderBannerXpath, sendReminderTitleXpath), AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(sendReminderBannerXpath, bannerSendReminderButtonXpath), AutomationData.WAIT_TIME_60S);
        String bannerContent = findElementBy(new ByChained(sendReminderBannerXpath, sendReminderBannerContentXpath)).getAttribute("innerText");
        Logger.logComment(String.format("Verifying Txt '%s'", LocaleWeb.SendMoney.sendReminderTxt));
        Assert.assertTrue(bannerContent.contains(LocaleWeb.SendMoney.sendReminderTxt),
                String.format("Expected txt '%s' not seen on the banner content '%s'", LocaleWeb.SendMoney.sendReminderTxt, bannerContent));
        findElementBy(new ByChained(sendReminderBannerXpath, bannerSendReminderButtonXpath)).click();
    }

    /**
     * To verify the Money Sent Details page.
     * all labels, contact card information is validated
     *
     * @param emtConfirmationNumber  - Confirmation Number of transaction
     * @param expectedStatus         - Status on Money Sent Transaction
     * @param autoDepositTransaction - if autoDepositTransaction then True else false
     * @throws Exception - Exception
     */
    public void verifyMoneySentDetails(String emtConfirmationNumber, String expectedStatus, boolean autoDepositTransaction) throws Exception {
        Logger.logAction(String.format("Verifying EMT History details for Money Request with confirmation number: %s", emtConfirmationNumber));
        waitForAnElementPresenceToBeLocatedBy(moneySentDetailsPageXpath, AutomationData.WAIT_TIME_60S);
        common.verifyPageTitle(LocaleWeb.ETransfer.eTransferDetailsPageTitle);
        ArrayList<String> labelsToCheckList = new ArrayList<>();
        if (!autoDepositTransaction) {
            waitForElementToPresentAndDisplayed(new ByChained(moneySentDetailsPageXpath, cancelRequestButtonXpath), AutomationData.WAIT_TIME_60S);
            if (expectedStatus.equalsIgnoreCase(LocaleWeb.ETransfer.inProgress)) {
                labelsToCheckList.add(LocaleWeb.EMTHistory.moneySentDetail);
                waitForElementToPresentAndDisplayed(new ByChained(moneySentDetailsPageXpath, sendReminderButtonXpath), AutomationData.WAIT_TIME_60S);
            }
        }
        String pageTitle = findElementBy(new ByChained(moneySentDetailsPageXpath, detailsPageTitleXpath)).getAttribute("innerText");
        Assert.assertEquals(pageTitle, LocaleWeb.EMTHistory.eTransferDetailsTitle,
                String.format("'%s' expected title not matching actual '%s'", LocaleWeb.EMTHistory.eTransferDetailsTitle, pageTitle));
        waitForAnElementPresenceToBeLocatedBy(new ByChained(moneySentDetailsPageXpath, printIconXpath), AutomationData.WAIT_TIME_60S);
        String pageContent = findElementBy(new ByChained(moneySentDetailsPageXpath, detailsPageContentXpath)).getAttribute("innerText");
        // Get the transaction Object for confirmation number
        JSONObject transaction = moneyTransfer.getTransactionForConfirmationNumber(emtConfirmationNumber);
        // Check elements on screen match with transaction details
        labelsToCheckList.add(LocaleWeb.EMTHistory.dateHeader);
        labelsToCheckList.add(LocaleWeb.EMTHistory.statusLabel);
        labelsToCheckList.add(LocaleWeb.EMTHistory.referenceNumberTxt);
        labelsToCheckList.add(LocaleWeb.EMTHistory.typeLabel);
        labelsToCheckList.add(LocaleWeb.EMTHistory.youSentTxt);
        labelsToCheckList.add(LocaleWeb.EMTHistory.moneySentTypeText);
        labelsToCheckList.add(LocaleWeb.EMTHistory.toHeader);
        labelsToCheckList.add(expectedStatus);
        labelsToCheckList.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(pageContent.contains(label),
                    String.format("'%s' expected label not seen in actual content '%s'", label, pageContent));
        });
        //Contact Card Verification
        moneyYouRequested.verifyContactCard(new ByChained(moneySentDetailsPageXpath, recipientCardXpath), transaction.get(moneyTransfer.getContactNameKey()).toString(), transaction.get(moneyTransfer.getContactEmailKey()).toString());
        String expectedAmount = transaction.get(moneyTransfer.getAmountKey()).toString().replace("$", "");
        expectedAmount = common.getCurrencyFormat(new BigDecimal(expectedAmount));
        String expectedDate = transaction.get(moneyTransfer.getMoneyTransferDateKey()).toString();
        ArrayList<String> expectedValuesToCheckList = new ArrayList<>();
        expectedValuesToCheckList.add(expectedAmount);
        expectedValuesToCheckList.add(emtConfirmationNumber);
        expectedValuesToCheckList.add(expectedDate);
        expectedValuesToCheckList.forEach(label -> {
            Logger.logComment(String.format("Verifying the value '%s' in content", label));
            Assert.assertTrue(pageContent.contains(label),
                    String.format("'%s' expected value not seen in actual content '%s'", label, pageContent));
        });
    }

    @Override
    public void verifyInvalidCancelTokenError() throws Exception {
        List<String> expectedContent = Arrays.asList(LocaleWeb.CancelMoneyTransfer.sorrySomethingWentWrong,
                "EMT/B/102", LocaleWeb.CancelMoneyTransfer.weAreWorking);
        eTransfer.verifyErrorStateLandingPage(expectedContent);
    }
}
package com.quantum.steps.ui.emt.requestMoney.form;

import com.quantum.interfaces.RequestMoneyFormInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.emt.BOS_getEMTProfile;
import com.quantum.steps.api.bos.emt.BOS_initSendEMTMoneyRequest;
import com.quantum.steps.ui.globals.freddy.ElementInLineErrors;
import com.quantum.steps.ui.globals.freddy.GlobalsBase;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.openqa.selenium.By;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public abstract class RequestMoneyFormBase extends PageObject_Base implements RequestMoneyFormInterface {

    private static final By takeOverXpath = By.xpath("//app-request-money-step1//app-inline-takeover");
    private static final Takeover takeover = new Takeover(takeOverXpath, 3);
    private static final By amountXpath = By.xpath("//app-request-money-step1//fdc-currency-input[@id='request-money-step-1-amount']");
    private static final By amountInputXpath = By.xpath(".//input");
    private static final By depositIntoAccountXpath = By.xpath("//app-request-money-step1//app-accounts-dropdown//fdc-dropdown");
    private static final By depositIntoAccountSelectXpath = By.xpath("//app-request-money-step1//app-accounts-dropdown//fdc-dropdown//select");
    private static final By messageTxtAreaXpath = By.xpath("//fdc-text-area//textarea");
    private static final By amountLimitInfoBarXpath = By.xpath(String.format(".//fdc-info-bar//*[contains(text(),'%s')]//ancestor::fdc-info-bar", LocaleWeb.RequestMoney.limitForRequestingMoneyLabel));
    private static final By primaryButtonXpath = By.xpath(".//*[contains(@id,'takeover-primary-button')]//button");
    private static final By cancelButtonXpath = By.xpath(".//*[contains(@id,'takeover-bottom-link')]//button");
    private static final By amountErrorLinkXpath = By.xpath(String.format("//fdc-link//a//span[contains(text(), '%s')]", LocaleWeb.RequestMoney.amountInLineError));
    private static final By amountMaxErrorLinkXpath = By.xpath(String.format("//fdc-link//a//span[contains(text(), '%s')]", LocaleWeb.RequestMoney.maxAmountInLineError));
    private static final By accountErrorLinkXpath = By.xpath(String.format("//fdc-link//a//span[contains(text(), \"%s\")]", LocaleWeb.RequestMoney.accountInLineError));



    @Override
    public void navigateToRequestMoneyContacts() throws Exception {
        throw new Exception("Not yet implemented for Web");
    }

    @Override
    public void waitForRequestMoneyContactScreenToLoad() throws Exception {
        throw new Exception("Not yet implemented for Web");
    }

    @Override
    public void verifyRequestMoneyFormEmptyField() throws Exception {
        throw new Exception("Not yet implemented for Web");
    }

    @Override
    public void verifyRequestMoneyFormAllFieldValues() throws Exception {
        throw new Exception("Not yet implemented for Web");
    }

    @Override
    public void waitForRequestMoneyForm() throws Exception {
        waitForElementToPresentAndDisplayed(takeOverXpath, AutomationData.WAIT_TIME_60S);
        takeover.isModalOpen(AutomationData.WAIT_TIME_60S);
        takeover.verifyPrimaryButtonOnStepX(1, primaryButtonXpath, LocaleWeb.RequestMoney.continueButton, LocaleWeb.RequestMoney.sendRequestButton, LocaleWeb.RequestMoney.sendRequestButton);
        takeover.verifyExitButtonOnStepX(1, cancelButtonXpath, LocaleWeb.RequestMoney.cancelRequest);
        common.verifyPageTitle(LocaleWeb.RequestMoney.requestMoneyStep1PageTitle);
    }

    @Override
    public void selectYesButton() throws Exception {
        throw new Exception("Not yet implemented for Web");
    }

    @Override
    public void clickCancelRequestButton() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(takeOverXpath, cancelButtonXpath), AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(new ByChained(takeOverXpath, cancelButtonXpath));
    }

    @Override
    public void selectNoButton() throws Exception {
        throw new Exception("Not yet implemented for Web");
    }

    @Override
    public void navigateBackToContactScreen() throws Exception {
        throw new Exception("Not yet implemented for Web");
    }

    @Override
    public void navigateToVerificationScreen() throws Exception {
        waitForRequestMoneyForm();
        takeover.clickOnPrimaryButton();
    }

    @Override
    public void enterRequestMoneyAmount(String amount) throws Exception {
        String maxOutgoingMoneyRequestAmount = BOS_initSendEMTMoneyRequest.bosGetMaxOutgoingMoneyRequestAmount();
        maxOutgoingMoneyRequestAmount = common.currencyFormatter(new BigDecimal(maxOutgoingMoneyRequestAmount));
        waitForElementToPresentAndDisplayed(amountLimitInfoBarXpath, AutomationData.WAIT_TIME_60S);
        moneyRequest.setAmount(amount);
        String infoBarContent = replaceNBSP(takeover.getModalTileOrBodyText(amountLimitInfoBarXpath, AutomationData.WAIT_TIME_60S));
        String limitForRequestMoney = replaceNBSP(String.format(LocaleWeb.RequestMoney.limitForRequestMoney, maxOutgoingMoneyRequestAmount));
        Assert.assertTrue(infoBarContent.contains(limitForRequestMoney),
                String.format("Actual Info Bar Txt '%s' doesn't contain expected '%s'", infoBarContent, limitForRequestMoney));
        ElementInLineErrors fdcAmount = new ElementInLineErrors(amountXpath);
        findElementBy(new ByChained(takeOverXpath, amountInputXpath)).click();
        findElementBy(new ByChained(takeOverXpath, amountInputXpath)).clear();
        fdcAmount.wipeOutText(amountInputXpath, AutomationData.WAIT_TIME_60S);
        if (LocaleWeb.isFrench()) {
            amount = amount.replace(".", ",");
        }
        fdcAmount.sendTextToInput(amountInputXpath, amount, AutomationData.WAIT_TIME_60S);
        fdcAmount.sendTab(amountInputXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void enterMessage(String message) throws Exception {
        waitForElementToPresentAndDisplayed(messageTxtAreaXpath, AutomationData.WAIT_TIME_60S);
        findElementBy(messageTxtAreaXpath).sendKeys(message);
    }

    @Override
    public void verifyAmountInLineError() throws Exception {
        ElementInLineErrors fdcAmount = new ElementInLineErrors(amountXpath);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RequestMoney.amountInLineError));
        fdcAmount.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));

        // Checking inline error banners
        ArrayList<By> inlineErrorBanner = new ArrayList<>();
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerXpath);
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerHeadingXpath);
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerContentXpath);
        inlineErrorBanner.add(amountErrorLinkXpath);
        common.verifyErrorBannerWithScrollability(inlineErrorBanner);
        common.verifyElementFocused(new ByChained(amountXpath, amountInputXpath));
    }

    @Override
    public void verifyAccountInLineError() throws Exception {
        ElementInLineErrors depositIntoAccount = new ElementInLineErrors(depositIntoAccountXpath);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RequestMoney.accountInLineError));
        depositIntoAccount.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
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
    public void verifyMaxAmountInLineError() throws Exception {
        ElementInLineErrors fdcAmount = new ElementInLineErrors(amountXpath);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RequestMoney.maxAmountInLineError));
        fdcAmount.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));

        // Checking inline error banners
        ArrayList<By> inlineErrorBanner = new ArrayList<>();
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerXpath);
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerHeadingXpath);
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerContentXpath);
        inlineErrorBanner.add(amountMaxErrorLinkXpath);
        common.verifyErrorBannerWithScrollability(inlineErrorBanner);
        common.verifyElementFocused(new ByChained(amountXpath, amountInputXpath));
    }

    @Override
    public void verifyAmountAndAccountEmptyInlineError() throws Exception {
        verifyAmountInLineError();
        verifyAccountInLineError();
    }

    @Override
    public void verifyAmountMaxAndAccountEmptyInlineError() throws Exception {
        verifyMaxAmountInLineError();
        verifyAccountInLineError();
    }

    @Override
    public void selectDepositIntoAccountOnRequestMoneyForm(int accountIndex) throws Exception {
        List<Map> accountsFrom = BOS_getEMTProfile.getAccounts(BOS_Base.Key.accountsToCredit);
        Assert.assertTrue(accountsFrom.size() >= accountIndex, String.format("Need at least '%s' Account available to Payment From: CAD BANK_ACCOUNT", accountIndex));
        waitForElementToPresentAndDisplayed(depositIntoAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(depositIntoAccountSelectXpath, AutomationData.WAIT_TIME_30S);
        //SendKeys Blank to SelectBox to trigger the events
        findElementBy(depositIntoAccountSelectXpath).sendKeys("");
        Select depositIntoAccount = new Select(findElementBy(depositIntoAccountSelectXpath));
        int index = Integer.parseInt((String) accountsFrom.get(accountIndex).get(BOS_Base.Key.index));
        depositIntoAccount.selectByIndex(index + 1);
        String[] displayedTxt = depositIntoAccount.getFirstSelectedOption().getAttribute("innerText").split(" ");
        moneyRequest.setAccount(displayedTxt[0]);
    }

    @Override
    public void verifyContactCardOnMoneyRequestForm() throws Exception {
        requestMoneyReview.verifyContactCard(takeover);
    }
}

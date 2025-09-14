package com.quantum.steps.ui.emt.receive.form;

import com.quantum.locale.LocaleMobile;
import com.quantum.steps.Logger;
import com.quantum.steps.api.chs.emt.moneyTransfer.CHS_MoneyTransfer;
import com.quantum.steps.ui.common.CommonFunctionsMWeb;
import com.quantum.steps.ui.login.LoginBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.List;

public class ReceiveMoneyFormMWeb extends ReceiveMoneyFormBase {

    private static String formTitleLocator = String.format("//*[contains(@class,'%s') and contains(text(), '%s')]", CommonFunctionsMWeb.classTitle, LocaleMobile.ReceiveMoney.formTitle);
    private static String header1Locator = String.format("(//*[contains(@class,'%s')])[2]", CommonFunctionsMWeb.classTitle);
    private static String header2Locator = String.format("//*[contains(@class,'%s') and contains(text(), '%s')]", CommonFunctionsMWeb.classTitle, LocaleMobile.ReceiveMoney.header2);
    private static String amountLocator = String.format("//*[contains(@class,'%s') and contains(text(), '%s')]", CommonFunctionsMWeb.classLabel, LocaleMobile.ReceiveMoney.formAmountLabel);
    private static String accountLocator = String.format("//*[contains(@class,'%s') and contains(text(), '%s')]", CommonFunctionsMWeb.classLabel, LocaleMobile.ReceiveMoney.formAccountLabel);
    private static String securityQuestionLocator = String.format("//*[contains(@class,'%s') and contains(text(), '%s')]", CommonFunctionsMWeb.classLabel, LocaleMobile.ReceiveMoney.formSecurityQuestionLabel);
    private static String messageLocator = String.format("//*[contains(@class,'%s') and contains(text(), '%s')]", CommonFunctionsMWeb.classLabel, LocaleMobile.ReceiveMoney.formAccountLabel);

    private static String questionLabelLocator = String.format("//*[contains(@class,'%s') and contains(text(), '%s')]", CommonFunctionsMWeb.classLabel, LocaleMobile.ReceiveMoney.securityQuestionLabel);
    private static String questionValueLocator = String.format("//*[contains(@class,'%s') and contains(text(), '%s')]", CommonFunctionsMWeb.classLine1, CHS_MoneyTransfer.defaultQuestion);


    @Override
    public void navigateToReceiveForm(String token) throws Exception {
        //Set the EMT transaction type since this takes us to Receive Money Form
        eTransfer.setEMTTransactionType(LocaleMobile.EMTLanding.receiveMoney);
        Logger.logAction(String.format("Navigate to Receive Money form with token - %s", token));

        // TODO: MFP8 support is only temporary. Once this goes to production, update logic since we no longer would need isMFP8()
        // Launch Bridge Page with receive token and select Deposit money option
        if (isMPF8()) {
            getDriver().get(String.format("%s/BMOMobile/BMOMobileBanking.html?receiveEmtToken=%s", getMobileURL(), token));
        } else {
            bridgePage.launchReceiveBridgePage(token);
            bridgePage.selectDepositMoneyOnBridgePage();
        }

        // Wait for Login screen to load
        loginScreen.waitForLoginScreenToLoad();

        // Set Login test card to receiver card. Login and wait for Receive Money form to load.
        testData.setDebitCardDataIndexToUse(1);
        loginScreen.loginCardHolderType(LoginBase.cardTypes.DEBIT_CARD.toString());
        waitForReceiveMoneyFormToLoad();
    }

    @Override
    public void waitForReceiveMoneyFormToLoad() throws Exception {
        waitForElementToLoadByLocator(formTitleLocator);
    }

    @Override
    public void verifyReceiveMoneyForm() throws Exception {
        common.selectContinue();

        // Verify form headers, labels
        Assert.assertTrue(getElementTextByXPath(header1Locator).contains(LocaleMobile.ReceiveMoney.header1), "Header 'You are receiving money from' does NOT exist");
        Assert.assertTrue(isElementExistsOnScreenByXpath(header2Locator), "Header 'You are eTransfer details' does NOT exist");
        Assert.assertTrue(isElementExistsOnScreenByXpath(amountLocator), "Amount locator does NOT exist");
        Assert.assertTrue(isElementExistsOnScreenByXpath(accountLocator), "Account locator does NOT exist");
        Assert.assertTrue(isElementExistsOnScreenByXpath(securityQuestionLocator), "Security Question locator does NOT exist");
        Assert.assertTrue(isElementExistsOnScreenByXpath(messageLocator), "Message locator does NOT exist");

        // Verify inline errors
        List<WebElement> inlineErrors = findElementsBy(By.xpath(CommonFunctionsMWeb.inlineErrorLocator));
        Assert.assertTrue(inlineErrors.get(0).getText().contains(LocaleMobile.ReceiveMoney.accountInLineError), "Inline Error for empty Account does NOT match");
        Assert.assertTrue(inlineErrors.get(1).getText().contains(LocaleMobile.ReceiveMoney.securityInlineError), "Inline Error for empty Security Question does NOT match");
    }

    @Override
    public void fillReceiveMoneyFormAndProceed() throws Exception {
        // select account
        accountList.navigateToAccountListAndSelectAccountByIndex(1);

        // enter security answer
        clickElementByXPath(securityQuestionLocator);
        waitForElementToLoadByLocator(questionLabelLocator);
        Assert.assertTrue(isElementExistsOnScreenByXpath(questionValueLocator), "Security Question does NOT match or NOT found at receiver side");
        enterText(CommonFunctionsMWeb.inputLocator, CHS_MoneyTransfer.defaultAnswer);
        common.selectDone();
        // proceed to review screen
        waitForReceiveMoneyFormToLoad();
        common.selectContinue();
        receiveReview.waitForReviewScreenToLoad();
    }

    @Override
    public void verifyReceiveSameCardError() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyInvalidReceiveTokenError() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }
}

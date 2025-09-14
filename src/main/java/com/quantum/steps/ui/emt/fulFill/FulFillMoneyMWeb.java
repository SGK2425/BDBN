package com.quantum.steps.ui.emt.fulFill;

import com.quantum.locale.LocaleMobile;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.chs.emt.moneyRequest.CHS_MoneyRequest;
import com.quantum.steps.ui.common.CommonFunctionsMWeb;
import com.quantum.steps.ui.login.LoginBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.List;

public class FulFillMoneyMWeb extends FulFillMoneyBase {

    private static String formTitleLocator = String.format("//*[contains(@class,'%s') and contains(text(), '%s')]", CommonFunctionsMWeb.classTitle, LocaleMobile.FulFillMoney.formTitle);
    private static String header1Locator = String.format("(//*[contains(@class,'%s')])[2]", CommonFunctionsMWeb.classTitle);
    private static String formRequesterName = String.format("//*[contains(@class,'%s')]", CommonFunctionsMWeb.classHeaderTitle);
    private static String formRequesterEmail = String.format("//*[contains(@class,'%s')]", CommonFunctionsMWeb.classSecondaryTitle);
    private static String header2Locator = String.format("//*[contains(@class,'%s') and contains(text(), '%s')]", CommonFunctionsMWeb.classTitle, LocaleMobile.FulFillMoney.header2);
    private static String header3Locator = String.format("//*[contains(@class,'%s') and contains(text(), '%s')]", CommonFunctionsMWeb.classTitle, LocaleMobile.FulFillMoney.header3);
    private static String amountLocator = String.format("//*[contains(@class,'%s') and contains(text(), '%s')]", CommonFunctionsMWeb.classLabel, LocaleMobile.FulFillMoney.formAmountLabel);
    private static String requesterMessageLocator = String.format("(//*[contains(@class, '%s')])[2]", CommonFunctionsMWeb.classLabel);
    private static String requesterMessageValueLocator = String.format("%s/following-sibling::*", requesterMessageLocator);
    private static String accountLocator = String.format("//*[contains(@class,'%s') and contains(text(), '%s')]", CommonFunctionsMWeb.classLabel, LocaleMobile.FulFillMoney.formAccountLabel);
    private static String formMessageLocator = String.format("//*[contains(@class,'%s') and contains(text(), '%s')]", CommonFunctionsMWeb.classLabel, LocaleMobile.FulFillMoney.formMessageLabel);
    private static String formNameAndEmailLocator = String.format("//*[contains(@class,'%s') and contains(text(), '%s')]", CommonFunctionsMWeb.classLabel, LocaleMobile.FulFillMoney.formNameAndEmailLabel);

    private static String reviewTitleLocator = String.format("//*[contains(@class,'%s') and contains(text(), '%s')]", CommonFunctionsMWeb.classTitle, LocaleMobile.FulFillMoney.reviewTitle);
    private static String titleLocator = "//*[contains(@class,reviewFormTitle)]";
    private static String reviewAmountLocator = "//*[contains(@class,verificationAmount)]";
    private static String reviewFormLabelClass = "reviewFormLabel";
    private static String reviewFormValueClass = "reviewFormValue";
    private static String reviewFormValueLocator = String.format("//*[contains(@class, '%s')]", reviewFormValueClass);
    private static String acceptRequestBtnLocator = String.format("(//*[contains(text(), '%s')]/..)[2]", LocaleMobile.FulFillMoney.btnAcceptRequest);

    private static String confirmationMessageLocator = String.format("//*[contains(text(), '%s')]", LocaleMobile.Commons.successText);
    private static String fulFillConfirmLocator = String.format("//*[contains(text(), '%s')]", LocaleMobile.FulFillMoney.fulfillConfirmText);
    private static String confirmationLocator = "//*[contains(@class, 'ref')]";
    private static String allDoneButtonLocator = String.format("//*[contains(text(), '%s')]/..", LocaleMobile.FulFillMoney.btnAllDoneCaps);


    @Override
    public void navigateToFulFillForm(String token) throws Exception {
        Logger.logAction(String.format("Navigate to FulFill Money form with token - %s", token));
        // Set the EMT transaction type since this takes us to the FullFill Money Form
        eTransfer.setEMTTransactionType(LocaleMobile.EMTLanding.fulFillRequest);
        // TODO: MFP8 support is only temporary. Once this goes to production, update logic since we no longer would need isMFP8()
        // Launch Bridge Page with fulfill token and select Accept Request option
        if (isMPF8()) {
            getDriver().get(String.format("%s/BMOMobile/BMOMobileBanking.html?receiveFulfillToken=%s", getMobileURL(), token));
        } else {
            bridgePage.launchFulFillBridgePage(token);
            bridgePage.selectFulFillMoneyOnBridgePage();
        }

        // Wait for Login screen to load
        loginScreen.waitForLoginScreenToLoad();

        // Set Login test card to receiver card. Login and wait for FulFill Money form to load.
        testData.setDebitCardDataIndexToUse(1);
        loginScreen.loginCardHolderType(LoginBase.cardTypes.DEBIT_CARD.toString());
        waitForFulFillMoneyFormToLoad();
    }

    @Override
    public void waitForFulFillMoneyFormToLoad() throws Exception {
        waitForElementToLoadByLocator(formTitleLocator);
    }

    @Override
    public void verifyFulFillMoneyForm() throws Exception {
        common.selectContinue();

        // Verify form headers, labels
        Assert.assertTrue(getElementTextByXPath(header1Locator).contains(LocaleMobile.FulFillMoney.header1), "Header 'You are accepting request from' does NOT exist");
        Assert.assertFalse(getElementTextByXPath(formRequesterName).isEmpty(), "Requester Name does NOT exist");
        Assert.assertTrue(isEmailValid(getElementTextByXPath(formRequesterEmail)), "Requester Email NOT valid or does NOT exist");
        Assert.assertTrue(getElementTextByXPath(header1Locator).contains(LocaleMobile.FulFillMoney.header1), "Header 'You are receiving money from' does NOT exist");

        Assert.assertTrue(isElementExistsOnScreenByXpath(header2Locator), "Header 'Request details' does NOT exist");
        Assert.assertTrue(isElementExistsOnScreenByXpath(amountLocator), "Amount locator does NOT exist");
        Assert.assertTrue(getElementTextByXPath(requesterMessageLocator).contains(LocaleMobile.FulFillMoney.formRequesterMessageLabel), "Header 'Requester's Message' does NOT exist");
        Assert.assertTrue(getElementTextByXPath(requesterMessageValueLocator).contains(CHS_MoneyRequest.defaultMoneyRequestMessage), "'Requester's Message' does NOT match or does NOT exist");

        Assert.assertTrue(isElementExistsOnScreenByXpath(header3Locator), "Header 'You eTransfer details' does NOT exist");
        Assert.assertTrue(isElementExistsOnScreenByXpath(accountLocator), "Account locator does NOT exist");
        Assert.assertTrue(isElementExistsOnScreenByXpath(formMessageLocator), "Message locator does NOT exist");
        Assert.assertTrue(isElementExistsOnScreenByXpath(formNameAndEmailLocator), "Sender Name and Email locator does NOT exist");

        // Verify inline errors
        List<WebElement> inlineErrors = findElementsBy(By.xpath(CommonFunctionsMWeb.inlineErrorLocator));
        Assert.assertTrue(inlineErrors.get(0).getText().contains(LocaleMobile.FulFillMoney.accountInLineError), "Inline Error for empty Account does NOT match");
    }

    @Override
    public void fillFulFillMoneyFormAndProceed() throws Exception {
        accountList.navigateToAccountListAndSelectAccountByIndex(1);
        common.selectAndEnterMessage(defaultMessage);
        waitForFulFillMoneyFormToLoad();
        common.selectContinue();
        fulFillMoney.waitForReviewScreenToLoad();
    }

    @Override
    public void waitForReviewScreenToLoad() throws Exception {
        waitForElementToLoadByLocator(reviewTitleLocator, AutomationData.WAIT_TIME_5_MS);
    }

    @Override
    public void verifyReviewScreen() throws Exception {
        Assert.assertTrue(getElementTextByXPath(titleLocator).contains(LocaleMobile.FulFillMoney.formTitle), "Accept request title locator does NOT match");
        Assert.assertTrue(isElementExistsOnScreenByXpath(reviewAmountLocator), "Amount locator does NOT exist");
        Assert.assertTrue(isElementExistsOnScreenByXpath(CommonFunctionsMWeb.backButtonLocator), "Back button does NOT exist");

        // Verify labels and values in Review screen
        List<WebElement> elementLabel = findElementsBy(By.className(reviewFormLabelClass));
        List<WebElement> elementValue = findElementsBy(By.xpath(reviewFormValueLocator));

        Assert.assertEquals(elementLabel.get(0).getText().trim(), LocaleMobile.FulFillMoney.sendingToLabel, "Sending to Label does NOT exist");
        Assert.assertFalse(elementValue.get(0).getText().trim().isEmpty(), "Requester Name does NOT exist");
        Assert.assertTrue(isEmailValid(elementValue.get(1).getText().trim()), "Requester Email does NOT exist");

        Assert.assertEquals(elementLabel.get(1).getText().trim(), LocaleMobile.FulFillMoney.formAccountLabel, "From your Account Label does NOT exist");
        Assert.assertFalse(elementValue.get(2).getText().trim().isEmpty(), "FulFill Account does NOT exist");

        Assert.assertTrue(LocaleMobile.FulFillMoney.formMessageLabel.contains(elementLabel.get(2).getText().trim()), "FulFill Message Label does NOT exist");
        Assert.assertTrue(elementValue.get(3).getText().trim().contains(defaultMessage), "FulFill Message does NOT match");

        Assert.assertEquals(elementLabel.get(3).getText().trim(), LocaleMobile.FulFillMoney.reviewEmailLabel, "Your email address Label does NOT exist");
        Assert.assertTrue(isEmailValid(elementValue.get(4).getText().trim()), "Your email address does NOT exist");

        Assert.assertTrue(isElementExistsOnScreenByXpath(acceptRequestBtnLocator), "Accept Request Button does NOT match");
    }

    @Override
    public void acceptRequest() throws Exception {
        clickElementByXPath(acceptRequestBtnLocator);
    }

    @Override
    public void waitForConfirmationScreenToLoad() throws Exception {
        waitForElementToLoadByLocator(confirmationMessageLocator, AutomationData.WAIT_TIME_30_MS);
    }

    @Override
    public void verifyConfirmationScreen() throws Exception {
        Assert.assertTrue(getElementTextByXPath(fulFillConfirmLocator).contains(CHS_MoneyRequest.defaultAmount), "Amount Sent Text either does NOT exist or does NOT match");
        Assert.assertTrue(isElementExistsOnScreenByXpath(CommonFunctionsMWeb.closeButtonLocator), "Close button does NOT exist");

        // Verify Button options on Confirmation screen
        Assert.assertTrue(isElementExistsOnScreenByXpath(allDoneButtonLocator), "'All Done' button does NOT exist");
        List<WebElement> confirmationNumberElements = findElementByXpath(confirmationLocator).findElements(By.xpath(".//*"));
        Assert.assertEquals(confirmationNumberElements.get(0).getText(), LocaleMobile.FulFillMoney.confirmationLabel, "Confirmation Label NOT correct");
        Assert.assertFalse(confirmationNumberElements.get(1).getText().isEmpty(), "Confirmation Number# Not available");
    }

    @Override
    public void doneConfirmationScreen() throws Exception {
        clickElementByXPath(allDoneButtonLocator);
        accountSummary.waitForAccountsSummaryScreenToLoad();
    }

    @Override
    public void verifyFulfillRespondedSameCardError() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyInvalidFulfillTokenError() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

}

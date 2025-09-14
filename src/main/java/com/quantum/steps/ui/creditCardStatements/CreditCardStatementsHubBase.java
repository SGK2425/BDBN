package com.quantum.steps.ui.creditCardStatements;

import com.quantum.interfaces.CreditCardStatementsHubInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.asserts.SoftAssert;

import java.util.List;

public class CreditCardStatementsHubBase extends PageObject_Base implements CreditCardStatementsHubInterface {
    private Takeover takeover = new Takeover(GlobalsWeb.takeoverDivBy, 3);
    private static By tabCreditCardStatementsBy = By.xpath("//li[contains(@id,'manage-statements-tab')]");
    private static By creditCardStatementControlsBy = By.xpath(String.format("//app-view-account-statements//*[starts-with(@class,'account-statements-container')]"));
    private static By requestPaperStatementLinkBy = By.xpath(String.format("//app-view-account-statements//fdc-link//*[contains(text(), '%s')]", LocaleWeb.CreditCardStatementsHubPage.requestPaperStatementTitle));
    public static final By eStatemntErrorMsgLine1Xpath = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.AccountDetails.eStatementErrorMsg1));
    private static final By eStatemntErrorMsgLine2Xpath = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.AccountDetails.eStatementErrorMsg2));
    private static final By eStatemntErrorMsgLine3Xpath = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.AccountDetails.eStatementErrorMsg3));
    private static final By eStatemntErrorMsgLine4Xpath = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.AccountDetails.eStatementErrorMsg4));
    @Override
    public void clickCreditCardStatementsTab() throws Exception {
        Logger.logStep("Click on Credit Card Statements Tab");
        accountDetails.selectStatementsTab();
    }

    @Override
    public void verifyCreditCardStatementsTabTitle() throws Exception {
        waitForElementToLoadBy(creditCardStatementControlsBy, false, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void verifyRequestPaperStatementCard() throws Exception {
        waitForElementToLoadBy(requestPaperStatementLinkBy, false, AutomationData.WAIT_TIME_10S);
    }

    @Override
    public void clickOnRequestPaperStatementCard() throws Exception {
        common.scrollAndClickElement(requestPaperStatementLinkBy);

        waitForElementToLoadBy(GlobalsWeb.takeoverExitButtonBy, false, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void closePopupAndVerifyPopupClosed() throws Exception {
        takeover.clickOnExitButton();
    }

    @Override
    public void verifyErrorMessages() throws Exception {

            SoftAssert softAssertion = new SoftAssert();
            List<WebElement> errorList1 = findElementsBy(eStatemntErrorMsgLine1Xpath);
            if (errorList1.size() != 0) {
                String error1 = getElementText(eStatemntErrorMsgLine1Xpath).trim();
                softAssertion.assertEquals(LocaleWeb.AccountDetails.eStatementErrorBanner1, error1);
                Logger.logComment(String.format(" '%s' indicates the account that you've selected isn't eligible for eStatements at this time.", error1));
            }

            List<WebElement> errorList2 = findElementsBy(eStatemntErrorMsgLine2Xpath);
            if (errorList2.size() != 0) {
                String error2 = getElementText(eStatemntErrorMsgLine2Xpath).trim();
                softAssertion.assertEquals(LocaleWeb.AccountDetails.eStatementErrorBanner2, error2);
                Logger.logComment(String.format(" '%s' indicates There are no eStatements for the account you selected.", error2));
            }

            List<WebElement> errorList3 = findElementsBy(eStatemntErrorMsgLine3Xpath);
            if (errorList3.size() != 0) {
                String error3 = getElementText(eStatemntErrorMsgLine3Xpath).trim();
                softAssertion.assertEquals(LocaleWeb.AccountDetails.eStatementErrorBanner3, error3);
                Logger.logComment(String.format(" '%s' indicates Keep monitoring this space to view your eStatements or trade confirmation.", error3));
            }

            List<WebElement> errorList4 = findElementsBy(eStatemntErrorMsgLine4Xpath);
            if (errorList4.size() != 0) {
                String error4 = getElementText(eStatemntErrorMsgLine4Xpath).trim();
                softAssertion.assertEquals(LocaleWeb.AccountDetails.eStatementErrorBanner4, error4);
                Logger.logComment(String.format(" '%s' indicates We're working hard to fix it, so please try again soon.", error4));
            }

            else if (errorList1.size() == 0 && errorList2.size() == 0 && errorList3.size() == 0 && errorList4.size() == 0){
                Logger.logComment("eStatement Table is available");
            }
        softAssertion.assertAll();
    }
}


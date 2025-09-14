/**
 * Send Money Review olb methods to be defined in here. Created by Roland Castelino - 16th March 2020
 */
package com.quantum.steps.ui.emt.sendMoney.reviewScreen;

import com.quantum.interfaces.SendMoneyReviewInterface;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import org.testng.Assert;

public class SendMoneyReviewOLB extends PageObject_Base implements SendMoneyReviewInterface {

    // ************************* OLB - Locators and Static Text - Start ********************************************
    protected static final String mainHeaderID = "mainHeader";
    protected static final String reviewScreenSectionHeaderLocator = "//*[@id='homepage_right_column_body']/h2";
    protected static final String reviewScreenInfoLocator = "//*[@id='homepage_right_column_body']/div[1]/p";
    protected static final String eTransferInfoAmountLocator = "//*[@id='infoBox']/dl[3]/dd[1]";
    protected static final String eTransferInfoAccountLocator = "//*[@id='infoBox']/dl[3]/dd[2]";
    protected static final String eTransferInfoMessageLocator = "//*[@id='infoBox']/dl[3]/dd[3]";
    protected static final String securityInfoHeader = "//*[@id='infoBox']/h3[3]";
    protected static final String securityQuestionLocator = "//*[@id='infoBox']/dl[4]/dd[1]";
    protected static final String securityAnswerLocator = "//*[@id='infoBox']/dl[4]/dd[2]";
    protected static final String sendETransferBtnID = "btnSendEtransfer";

    protected static final String titleSendMoney = "Send e-transfer";
    protected static final String reviewScreenSectionHeaderText = "Verify your Interac® e-Transfer details";
    protected static final String reviewScreenInfoText = "Please review your e-Transfer information. If correct, select Send e-Transfer to complete your request. If there are errors, select Back to make the necessary corrections.";


    @Override
    public void waitForReviewScreenToLoad() throws Exception {
        waitForElementToLoadByID(mainHeaderID);
    }

    @Override
    public void submitReviewAndConfirmScreen() throws Exception {
        findElementAndClickByID(sendETransferBtnID);
        waitForElementToLoadByID(mainHeaderID);
    }

    @Override
    public void verifyReviewScreen() throws Exception {
        Logger.logAction("Verify EMT review screen mains and section headers");
        verifyElementIDHasText(mainHeaderID, titleSendMoney);
        verifyElementXpathHasText(reviewScreenSectionHeaderLocator, reviewScreenSectionHeaderText);
        verifyElementXpathHasText(reviewScreenInfoLocator, reviewScreenInfoText);
    }

    @Override
    public void verifySendMoneyReviewScreenValues() throws Exception {
        Logger.logAction("Verify e-Transfer Information");
        String onScreenAmount = getElementTextByXPath(eTransferInfoAmountLocator).replaceAll(" ", "");
        Assert.assertEquals(onScreenAmount, moneyTransfer.getAmount(), String.format("Send money amount (`%s`), does match with the expected amount: (`%s`)", onScreenAmount, moneyTransfer.getAmount()));
        verifyElementXpathHasText(eTransferInfoAccountLocator, moneyTransfer.getAccount());
        verifyElementXpathHasText(eTransferInfoMessageLocator, moneyTransfer.getMessage());

        Logger.logComment("Verify Security Information");
        if (!moneyTransfer.isAutoDeposit()) {
            verifyElementXpathHasText(securityQuestionLocator, AutomationData.secQuestion);
            verifyElementXpathHasText(securityAnswerLocator, AutomationData.enterSecurityAnswer);
        } else if (!isElementExistsOnScreenByXpath(securityInfoHeader)) {
            Logger.logComment("Your Contact has Auto Deposit setup message displayed as expected");
        } else {
            Logger.logWarning("As the security Q & A is not displayed on the review screen, assuming that the contact selected to send EMT is registered for autodeposit");
            throw new Exception(String.format(("As the security Q & A is not displayed on the review screen, assuming that the contact selected to send EMT is registered for autodeposit")));
        }
    }
}

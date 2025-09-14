/**
 * Send Money Confirmation olb methods to be defined in here. Created by Roland Castelino - 16th March 2020
 */
package com.quantum.steps.ui.emt.sendMoney.confirmation;

import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import org.testng.Assert;

public class SendMoneyConfirmationOLB extends SendMoneyConfirmationBase {

    // ************************* OLB - Locators and Static Text - Start ********************************************
    protected static final String mainHeaderID = "mainHeader";
    protected static final String confirmationNumberID = "//*[@id='homepage_right_column_body']/div[1]/p/b";
    protected static final String emtSentInfoLocator = "//*[@class='bodyCopy']";
    protected static final String emtConfirmationLocator = "//*[@id='homepage_right_column_body']/h2";
    protected static final String eTransferInfoAmountLocator = "//*[@id='infoBox']/dl[3]/dd[1]";
    protected static final String eTransferInfoAccountLocator = "//*[@id='infoBox']/dl[3]/dd[2]";
    protected static final String eTransferInfoMessageLocator = "//*[@id='infoBox']/dl[3]/dd[3]";
    protected static final String securityInfoHeader = "//*[@id='infoBox']/h3[3]";
    protected static final String securityQuestionLocator = "//*[@id='infoBox']/dl[4]/dd[1]";

    protected static final String emtConfirmationText = "Your Interac e-Transfer has been sent";
    protected static final String emtSentInfoText = "Your Interac® e-Transfer is complete and a notification email has been sent to your recipient. Your confirmation number is %s.\n" +
            "\nFunds must be collected within 90 days. You will receive an email notification when the funds have been collected." +
            "\nFunds not accepted or re-deposited after 90 days will automatically be cancelled and the funds returned to your account.";

    @Override
    public void waitForConfirmationScreenToLoad() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void selectSendAnother() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void selectAllDone() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifySendMoneySuccessScreenDetails() throws Exception {
        Logger.logAction("Verify send money details of the confirmation page");
        String confirmationNumber = getElementTextByXPath(confirmationNumberID);
        Logger.logComment(String.format("Confirmation number of the Send Money transaction '%s'", confirmationNumber));
        moneyTransfer.setConfirmationNumber(confirmationNumber);

        verifyElementXpathContainsPartialText(emtConfirmationLocator, emtConfirmationText);
        verifyElementXpathHasText(emtSentInfoLocator, String.format(emtSentInfoText, confirmationNumber));

        Logger.logComment("Verify e-Transfer Information");
        String onScreenAmount = getElementTextByXPath(eTransferInfoAmountLocator).replaceAll(" ", "");
        Assert.assertEquals(onScreenAmount, moneyTransfer.getAmount(), String.format("Send money amount (`%s`), does match with the expected amount: (`%s`)", onScreenAmount, moneyTransfer.getAmount()));
        verifyElementXpathHasText(eTransferInfoAccountLocator, moneyTransfer.getAccount());
        verifyElementXpathHasText(eTransferInfoMessageLocator, moneyTransfer.getMessage());

        Logger.logComment("Verify Security Information");
        if (!moneyTransfer.isAutoDeposit()) {
            verifyElementXpathHasText(securityQuestionLocator, AutomationData.secQuestion);
        } else if (!isElementExistsOnScreenByXpath(securityInfoHeader)) {
            Logger.logComment("Your Contact has Auto Deposit setup message displayed as expected");
        } else {
            Logger.logWarning("As the security Q & A is not displayed on the confirmation screen, assuming that the contact selected to send EMT is registered for autodeposit");
            throw new Exception(String.format(("As the security Q & A is not displayed on the confirmation screen, assuming that the contact selected to send EMT is registered for autodeposit")));
        }
    }
}

package com.quantum.steps.ui.emt.autoDeposit.confirmation;

import com.quantum.interfaces.AutoDepositConfirmationInterface;
import com.quantum.locale.LocaleOLB;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;

public class AutoDepositConfirmationOLB extends AutoDepositConfirmationBase {

    public final String errorMessageID = "generalErrorMsg";
    public final String confirmationMessageXpath = String.format("//*[@id='generalErrorMsg']//*[contains(text(),'%s')]", LocaleOLB.AutoDeposit.almostDoneText);
    public static String partialConfirmationText = LocaleOLB.AutoDeposit.partialConfirmationText;

    @Override
    public void waitForAutoDepositConfirmationScreen() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyConfirmationScreen() throws Exception {
        Logger.logAction("Verifying AD registration confirmation message");
        waitForElementToLoadByLocator(confirmationMessageXpath);
        verifyElementXpathContainsPartialText(confirmationMessageXpath, partialConfirmationText);

        // Verify partial confirmation message until autodeposit object is created.
        /*String email = "production@bmo.com";
        String accountName = moneyTransfer.getAccount();
        String expectedAccountName = accountName.substring(0, accountName.indexOf("$")).trim();
        String expectedConfirmationText = String.format(confirmationText, email , expectedAccountName);
        String adText = findElementByID(errorMessageID).getText();
        Logger.logComment(String.format("Expected confirmation text: %s", expectedConfirmationText));
        Logger.logComment(String.format("Confirmation text: %s", adText));
        verifyElementIDHasText(errorMessageID,expectedConfirmationText);*/
    }

    @Override
    public void selectGotItButton() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void registerAndVerifyEmailAndAccountOnConfirmation() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyAutoDepositConfirmationBanner() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

}

package com.quantum.steps.ui.emt.sendMoney.confirmation;

import com.quantum.locale.LocaleMobile;
import com.quantum.steps.api.chs.ChannelServices_Base;
import com.quantum.steps.api.chs.emt.moneyTransfer.CHS_MoneyTransfer;
import com.quantum.steps.transactions.MoneyTransferTransactions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

public class SendMoneyConfirmationMWeb extends SendMoneyConfirmationBase {

    private static String confirmationMessageLocator = String.format("//*[contains(text(), '%s')]", LocaleMobile.SendMoney.confirmationMessage);
    private static String confirmationDetailsLocator = String.format("//*[contains(text(), '%s') and (@aria-hidden = 'true')]", LocaleMobile.SendMoney.partialConfirmationText);
    private static String confirmationLocator = "//*[contains(@class, 'ref')]";
    private static String allDoneButtonLocator = String.format("//*[contains(text(), '%s')]/..", LocaleMobile.SendMoney.btnAllDoneCaps);

    @Override
    public void waitForConfirmationScreenToLoad() throws Exception {
        waitForElementToLoadByLocator(confirmationMessageLocator);
    }

    @Override
    public void selectSendAnother() throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
    }

    @Override
    public void selectAllDone() throws Exception {
        clickElementByXPath(allDoneButtonLocator);
        eTransfer.waitForEMTLandingScreenToLoad();
    }

    @Override
    public void verifySendMoneySuccessScreenDetails() throws Exception {
        String confirmationDetailsOnScreen = getElementTextByXPath(confirmationDetailsLocator);
        Assert.assertTrue(confirmationDetailsOnScreen.contains(moneyTransfer.getAmount()), "Amount in Confirmation screen and Send Money form NOT match");
        Assert.assertTrue(confirmationDetailsOnScreen.contains(moneyTransfer.getContactName()), "Contact Name in Confirmation screen and Send Money form NOT match");
        Assert.assertTrue(confirmationDetailsOnScreen.contains(moneyTransfer.getContactEmail()), "Contact Email in Confirmation screen and Send Money form NOT match");
        Assert.assertTrue(confirmationDetailsOnScreen.contains(moneyTransfer.getAccount()), "Account in Confirmation screen and Send Money form NOT match");

        List<WebElement> confirmationNumberElements = findElementByXpath(confirmationLocator).findElements(By.xpath(".//*"));
        Assert.assertEquals(confirmationNumberElements.get(0).getText(), LocaleMobile.SendMoney.confirmationLabel, "Confirmation Label NOT correct");
        Assert.assertFalse(confirmationNumberElements.get(1).getText().isEmpty(), "Confirmation Number# Not available");
        moneyTransfer.setConfirmationNumber(confirmationNumberElements.get(1).getText());
    }

}

package com.quantum.steps.ui.emt.requestMoney.confirmation;

import com.quantum.locale.LocaleMobile;
import org.testng.Assert;

public class RequestMoneyConfirmationMWeb extends RequestMoneyConfirmationBase {

    private static String confirmationMessageLocator = String.format("//*[contains(text(), '%s')]", LocaleMobile.RequestMoney.confirmationMessage);
    private static String confirmationDetailsLocator = String.format("//*[contains(text(), '%s')]", LocaleMobile.RequestMoney.partialConfirmationText);
    private static String confirmationLabelLocator = String.format("//*[contains(text(), '%s')]", LocaleMobile.RequestMoney.confirmationNumberLabel);
    private static String confirmationNumberLocator = String.format("//*[contains(text(), '%s')]/following-sibling::*", LocaleMobile.RequestMoney.confirmationNumberLabel);
    private static String allDoneButtonLocator = String.format("//*[contains(text(), '%s')]/..", LocaleMobile.RequestMoney.btnAllDoneCaps);
    private static String sendAnotherButtonLocator = String.format("//*[contains(text(), '%s')]/..", LocaleMobile.RequestMoney.btnSendAnotherRequestCaps);

    @Override
    public void waitForConfirmationScreenToLoad() throws Exception {
        waitForElementToLoadByLocator(confirmationMessageLocator);
    }

    @Override
    public void verifyContentAndSelectAllDoneButton() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyContentAndSelectSendAnotherRequestButton() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyConfirmationContent() throws Exception {
        waitForConfirmationScreenToLoad();
        String confirmationDetailsOnScreen = getElementTextByXPath(confirmationDetailsLocator);
        Assert.assertTrue(confirmationDetailsOnScreen.contains(moneyRequest.getAmount()), "Amount in Confirmation screen and Request Money form NOT match");
        Assert.assertTrue(confirmationDetailsOnScreen.contains(moneyRequest.getContactName()), "Contact Name in Confirmation screen and Request Money form NOT match");
        Assert.assertTrue(confirmationDetailsOnScreen.contains(moneyRequest.getContactEmail()), "Contact Email in Confirmation screen and Request Money form NOT match");

        Assert.assertNotNull(findElementByText(LocaleMobile.RequestMoney.confirmationScreenStaticText), "Confirmation screen message does NOT match");
        Assert.assertEquals(getElementTextByXPath(confirmationLabelLocator), LocaleMobile.RequestMoney.confirmationNumberLabel, "Confirmation Label NOT correct");
        String confirmationNumber = getElementTextByXPath(confirmationNumberLocator);
        Assert.assertFalse(confirmationNumber.isEmpty(), "Confirmation Number# Not available");
        moneyRequest.setConfirmationNumber(confirmationNumber);
    }

    @Override
    public void selectSendAnotherRequestButton() throws Exception {
        clickElementByXPath(sendAnotherButtonLocator);
        requestMoneyConfirmation.addToTransactionObject();
    }

    @Override
    public void verifyContentAndSelectMayBeLaterButton() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyContentAndSelectViewRequestsButton() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyContentAndSelectNotNowButton() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyContentAndSelectSendNewRequestsButton() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void selectAllDoneButton() throws Exception {
        clickElementByXPath(allDoneButtonLocator);
        requestMoneyConfirmation.addToTransactionObject();
    }
}

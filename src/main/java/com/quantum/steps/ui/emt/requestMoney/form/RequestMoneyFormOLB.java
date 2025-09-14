package com.quantum.steps.ui.emt.requestMoney.form;

import com.quantum.interfaces.RequestMoneyFormInterface;
import com.quantum.locale.LocaleOLB;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import org.testng.Assert;

public class RequestMoneyFormOLB extends PageObject_Base implements RequestMoneyFormInterface {
    protected static final String verifyRequestID = "btnVerifySendMoneyRequest";
    protected static final String errorMessageID = "generalErrorMsg";
    protected static final String rmAmountID = "etAmtInCAD";
    protected static final String rmMessageID = "etAddMsg";
    protected static final String rmAccount = "etAccToDebit";

    protected static final String rmInfoLocator = "//*[@class='bodyCopy noPrint']";
    protected static final String requestMoneyEmailXpath = "//*[@id='infoBox']/dl[1]/dd[2]";
    public static final String rmYourEmailLabelXpath = "//*[@id='infoBox']/dl[1]/dt[2]";
    protected static final String labelRmRecipientID = "lblEtRecipient";
    protected static final String labelRmRecipientNameID = "lblEtRecipientName";
    protected static final String labelRmRecipientEmailID = "lblEtRecipientEmail";
    protected static final String labelRmAmountID = "lblEtAmtInCAD";
    protected static final String labelRmAccountToDebit = "lblEtAccToDebit";
    protected static final String labelRmAddMessageID = "lblEtAddMsg";
    public static final String rmRecipientNameID = "etRecipientName";
    public static final String rmRecipientEmailID = "etRecipientEmail";

    protected static final String yourEmailAddress = LocaleOLB.RequestMoney.yourEmailAddress;
    protected static final String recipientText = LocaleOLB.RequestMoney.recipient;
    protected static final String recipientNameText = LocaleOLB.RequestMoney.recipientName;
    protected static final String recipientEmailText = LocaleOLB.RequestMoney.recipientEmailAddress;

    protected static final String rmAmountText = LocaleOLB.RequestMoney.amountLabel;
    protected static final String rmAccountText = LocaleOLB.RequestMoney.yourDepositAccount;
    protected static final String rmMessageText = LocaleOLB.RequestMoney.messageLabel;

    public final String errorMessageText = LocaleOLB.AutoDeposit.errorMessageText;
    protected static final String rmInfoText = LocaleOLB.RequestMoney.requestMoneyInfoText;

    @Override
    public void navigateToRequestMoneyContacts() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void waitForRequestMoneyContactScreenToLoad() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyRequestMoneyFormEmptyField() throws Exception {
        Logger.logAction("Verify Request Money Empty Form");

        //verify the static text on request money form
        verifyElementXpathContainsPartialText(rmInfoLocator, rmInfoText);
        verifyEmailFormat(getElementTextByXPath(requestMoneyEmailXpath));
        verifyElementXpathHasText(rmYourEmailLabelXpath, yourEmailAddress);
        verifyElementIDHasText(labelRmRecipientID, recipientText);
        verifyElementIDHasText(labelRmRecipientNameID, recipientNameText);
        verifyElementIDHasText(labelRmRecipientEmailID, recipientEmailText);

        verifyElementIDHasText(labelRmAmountID, rmAmountText);
        verifyElementIDHasText(labelRmAccountToDebit, rmAccountText);
        verifyElementIDHasText(labelRmAddMessageID, rmMessageText);

        //Verify the input field values on the request money form are empty
        verifyValueOfElementIsEmptyByID(rmRecipientNameID);
        verifyValueOfElementIsEmptyByID(rmRecipientEmailID);
        verifyValueOfElementIsEmptyByID(rmAmountID);
        verifyValueOfElementIsEmptyByID(rmMessageID);
    }

    @Override
    public void verifyRequestMoneyFormAllFieldValues() throws Exception {
        Assert.assertEquals("$"+getElementValueByID(rmAmountID), moneyRequest.getAmount(), "Amount present on the form does NOT match");
        Assert.assertEquals(getElementTextByID(rmAccount), moneyRequest.getAccount(), "Account Value on the form does NOT match");
    }

    @Override
    public void waitForRequestMoneyForm() throws Exception {
       waitForElementToLoadByID(verifyRequestID);
    }

    @Override
    public void selectYesButton() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void selectNoButton() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void navigateBackToContactScreen() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void navigateToVerificationScreen() throws Exception {
        findElementAndClickByID(verifyRequestID);
    }

    @Override
    public void enterRequestMoneyAmount(String amount) throws Exception {
        Logger.logAction(String.format("Enter amount in request money form: %s", amount));
        enterTextByID(rmAmountID, amount);
        moneyRequest.setAmount(amount);
    }

    @Override
    public void enterMessage(String message) throws Exception {
        enterTextByID(rmMessageID,message);
        moneyTransfer.setMessage(message);
    }

    @Override
    public void verifyAmountInLineError() throws Exception {
        verifyElementIDHasText(errorMessageID, errorMessageText);
    }

    @Override
    public void verifyAccountInLineError() throws Exception {
        verifyElementIDHasText(errorMessageID, errorMessageText);
    }

    @Override
    public void verifyMaxAmountInLineError() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyAmountAndAccountEmptyInlineError() throws Exception {
        verifyAmountInLineError();
        verifyAccountInLineError();
    }

    @Override
    public void verifyAmountMaxAndAccountEmptyInlineError() throws Exception {
        verifyElementIDHasText(errorMessageID, errorMessageText);
    }

    @Override
    public void selectDepositIntoAccountOnRequestMoneyForm(int accountIndex) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickCancelRequestButton() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyContactCardOnMoneyRequestForm() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }
}

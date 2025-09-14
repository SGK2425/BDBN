/**
 * Send Money Form mobile methods to be defined in here. Created by Roland Castelino - 9th March 2020
 */
package com.quantum.steps.ui.emt.sendMoney.form;

import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import org.testng.Assert;

public class SendMoneyFormOLB extends SendMoneyFormBase {

    // ************************* OLB - Locators and Static Text - Start ********************************************
    protected static final String emtInfoText = "e-Transfer to anyone with an email address and a bank account in Canada." +
            "\nInterac e-Transfers are subject to applicable account transaction fees";
    protected static final String emtInfoLocator = "//*[@class='bodyCopy noPrint']";
    protected static final String securityInfoLocator = "//*[@class='securityInfo']";
    protected static final String etransferEmailID = "etEmail";
    protected static final String labelEtransferEmailID = "lblEtEmail";
    protected static final String labelEtRecipientID = "lblEtRecipient";
    protected static final String labelEtRecipientNameID = "lblEtRecipientName";
    protected static final String labelEtRecipientEmailID = "lblEtRecipientEmail";
    protected static final String labelEtAmountID = "lblEtAmtInCAD";
    protected static final String labelEtAccountToDebit = "lblEtAccToDebit";
    protected static final String labelEtAddMessageID = "lblEtAddMsg";
    protected static final String labelEtSecQuestionID = "lblEtSecQuestion";
    protected static final String labelEtSecResponseID = "lblEtSecResponse";
    protected static final String labelEtSecResponseReID = "lblEtSecResponseRe";
    public static final String emtRecipientNameID = "etRecipientName";
    public static final String emtRecipientEmailID = "etRecipientEmail";
    protected static final String emtAmountID = "etAmtInCAD";
    protected static final String emtMessageID = "etAddMsg";
    protected static final String emtSecQuestionID = "etSecQuestion";
    protected static final String emtSecResponseID = "etSecResponse";
    protected static final String emtSecResponseReID = "etSecResponseRe";
    private static final String emtENLanguageID = "etRecipientLangEng";
    private static final String emtFRLanguageID = "etRecipientLangFr";

    protected static final String eTransferEmailText = "Sending From:";
    protected static final String recipientText = "Recipient:";
    protected static final String recipientNameText = "*Recipient Name:";
    protected static final String recipientEmailText = "*Recipient Email Address:";
    protected static final String recipientLanguageText = "*Recipient Language:";
    protected static final String emtAmountText = "*Amount:";
    protected static final String emtAccountText = "*Account to Debit:";
    protected static final String emtMessageText = "Add a Message:";
    protected static final String emtSecQuestionText = "*Create a Security Question:";
    protected static final String emtSecResponseText = "*Create a Security Response:";
    protected static final String emtSecResponseReText = "*Re-enter Security Response:";
    protected static final String autoDepositMessageLocator = "//*[@class='etAutoDepositPopUp']";
    protected static final String continueBtnID = "btnVerifyEtransfer";
    protected static final String securityInfoText = "Once the Interac e-Transfer has been received, the recipient must correctly answer the security question to deposit the money." +
            "\n\nTo help ensure your recipient is the only person who can deposit this Interac e-Transfer, create a security question only your recipient can answer." +
            "\n\nFor security reasons, do not email the response to your recipient or include it in the Interac e-Transfer message field." +
            "\n\nPlease note, the security question and response that you enter below will apply to this transfer and all previous transfers for this recipient that have not yet been claimed.";
    // ************************* OLB - Locators and Static Text - End ********************************************

    @Override
    public void verifyEmptySendMoneyForm() throws Exception {
        //verify the static text on send money form

        verifyElementXpathContainsPartialText(emtInfoLocator, emtInfoText);
        verifyElementXpathHasText(securityInfoLocator, securityInfoText);
        verifyEmailFormat(getElementValueByID(etransferEmailID));
        verifyElementIDHasText(labelEtransferEmailID, eTransferEmailText);
        verifyElementIDHasText(labelEtRecipientID, recipientText);
        verifyElementIDHasText(labelEtRecipientNameID, recipientNameText);
        verifyElementIDHasText(labelEtRecipientEmailID, recipientEmailText);
        verifyElementIDHasText(labelEtAmountID, emtAmountText);
        verifyElementIDHasText(labelEtAccountToDebit, emtAccountText);
        verifyElementIDHasText(labelEtAddMessageID, emtMessageText);
        verifyElementIDHasText(labelEtSecQuestionID, emtSecQuestionText);
        verifyElementIDHasText(labelEtSecResponseID, emtSecResponseText);
        verifyElementIDHasText(labelEtSecResponseReID, emtSecResponseReText);

        //Verify the input field values on the send money are empty
        verifyValueOfElementIsEmptyByID(emtRecipientNameID);
        verifyValueOfElementIsEmptyByID(emtRecipientEmailID);
        verifyLanguageIsEN();
        verifyValueOfElementIsEmptyByID(emtAmountID);
        verifyValueOfElementIsEmptyByID(emtMessageID);
        verifyValueOfElementIsEmptyByID(emtSecQuestionID);
        verifyValueOfElementIsEmptyByID(emtSecResponseID);
        verifyValueOfElementIsEmptyByID(emtSecResponseReID);

        moneyTransfer.setSenderEmail(getElementValueByID(etransferEmailID));
    }

    @Override
    public void enterAmount(String amount) throws Exception {
        Logger.logAction(String.format("Enter amount in Send Money form: %s", amount));
        enterTextByID(emtAmountID, amount);
        moneyTransfer.setAmount(amount);
    }

    @Override
    public void waitForSendMoneyForm() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void enterMessage(String message) throws Exception {
        enterTextByID(emtMessageID, message);
        moneyTransfer.setMessage(message);
    }

    @Override
    public void selectContinueButtonOnSendMoney() throws Exception {
        findElementAndClickByID(continueBtnID);
    }

    @Override
    public String getSenderEmailInForm() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifySendMoneyFormValues() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void enterSecurityQuestionAnswer() throws Exception {
        Logger.logAction("Entering the Security Question and Answers");
        enterTextByID(emtSecQuestionID, AutomationData.secQuestion);
        enterTextByID(emtSecResponseID, AutomationData.enterSecurityAnswer);
        enterTextByID(emtSecResponseReID, AutomationData.reenterSecurityAnswer);

    }

    @Override
    public boolean isContactRegisteredForAutoDeposit() throws Exception {
        Logger.logAction("Check if Contact selected is registered for Auto deposit");
        return isElementExistsByXpath(autoDepositMessageLocator, AutomationData.WAIT_TIME_5_MS);
    }

    @Override
    public void waitForSecurityQAndAScreenToLoad() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyMandatoryAmountInLineError() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyMandatoryAccountInLineError() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyMandatorySecurityQuestionInLineError() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyMandatoryAnswerInLineError() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyMandatoryReAnswerInLineError() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyMaxAmountInLineError() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyEmptySecurityQuestionAnswerOnSendMoneyForm() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void selectFromAccountOnSendMoneyForm() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyInvalidQuestionAnswerInLineError() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void enterSecurityQuestion(String securityQuestion) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void enterSecurityAnswer(String answer) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void enterReAnswer(String reAnswer) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyMismatchedReAnswerInLineError() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifySameQuestionAnswerInLineError() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickCancelButtonOnTakeOver() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickEditOnContactCard() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifySendMoneyTakeoverFromAccountPrefilled(String productName) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickOnTakeOverLeaveBanner() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void waitForNoContactSelectedSendMoneyForm() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }


    /**
     * Verify recipient language in Send Money form is EN
     *
     * @throws Exception
     */
    private void verifyLanguageIsEN() throws Exception {
        Assert.assertTrue(Boolean.parseBoolean(getElementAttributeValueByID(emtENLanguageID, "aria-checked")), "Language in Send Money form is NOT English");
    }

    /**
     * Verify recipient language in Send Money form is FR
     *
     * @throws Exception
     */
    private void verifyLanguageIsFR() throws Exception {
        Assert.assertTrue(Boolean.parseBoolean(getElementAttributeValueByID(emtFRLanguageID, "aria-checked")), "Language in Send Money form is NOT French");
    }
}

package com.quantum.steps.ui.emt.sendMoney.form;

import com.quantum.locale.LocaleMobile;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.ui.common.CommonFunctionsMWeb;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class SendMoneyFormMWeb extends SendMoneyFormBase {

    public static String amountLocator = String.format("//*[contains(@id, '%s')]", "-input-");
    public static String autoDepositMessageLocator = String.format("//*[contains(text(), '%s')]", LocaleMobile.SendMoney.autoDepositMessage);


    @Override
    public void verifyEmptySendMoneyForm() throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
    }

    @Override
    public void enterAmount(String amount) throws Exception {
        Logger.logAction(String.format("Enter amount in Send Money form: %s", amount));
        clearText(amountLocator);
        enterText(amountLocator, amount);
        moneyTransfer.setAmount(amount);
    }

    @Override
    public void waitForSendMoneyForm() throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
    }

    @Override
    public void enterMessage(String message) throws Exception {
        common.selectAndEnterMessage(message);
        eTransfer.waitForEMTScreenToLoad();
        moneyTransfer.setMessage(message);
    }

    @Override
    public void selectContinueButtonOnSendMoney() throws Exception {
        common.selectContinue();
    }

    @Override
    public String getSenderEmailInForm() throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
    }

    @Override
    public void verifySendMoneyFormValues() throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
    }

    @Override
    public void enterSecurityQuestionAnswer() throws Exception {
        findElementAndClickByText(LocaleMobile.SendMoney.securityQuestionLabel);
        findElementByText(LocaleMobile.SendMoney.enterYourQuestion);
        findElementByText(LocaleMobile.SendMoney.enterYourAnswer);
        findElementByText(LocaleMobile.SendMoney.reEnterYourAnswer);

        List<WebElement> inputFields = findElementsBy(By.xpath(CommonFunctionsMWeb.inputLocator));

        inputFields.get(0).sendKeys(AutomationData.secQuestion);
        inputFields.get(1).sendKeys(AutomationData.enterSecurityAnswer);
        inputFields.get(2).sendKeys(AutomationData.reenterSecurityAnswer);

        common.selectDone();
        // The line below expects the Review Page button to exist, which requires a click on Continue to get there
        //eTransfer.waitForEMTScreenToLoad();
    }

    @Override
    public boolean isContactRegisteredForAutoDeposit() throws Exception {
        Logger.logComment("Check if Contact selected is registered for Auto deposit");
        return isElementExistsByXpath(autoDepositMessageLocator, AutomationData.WAIT_TIME_1_MS);
    }

    @Override
    public void waitForSecurityQAndAScreenToLoad() throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
    }

    @Override
    public void verifyMandatoryAmountInLineError() throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
    }

    @Override
    public void verifyMandatoryAccountInLineError() throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
    }

    @Override
    public void verifyMandatorySecurityQuestionInLineError() throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
    }

    @Override
    public void verifyMandatoryAnswerInLineError() throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
    }

    @Override
    public void verifyMandatoryReAnswerInLineError() throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
    }

    @Override
    public void verifyMaxAmountInLineError() throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
    }

    @Override
    public void verifyEmptySecurityQuestionAnswerOnSendMoneyForm() throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
    }

    @Override
    public void selectFromAccountOnSendMoneyForm() throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
    }

    @Override
    public void verifyInvalidQuestionAnswerInLineError() throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
    }

    @Override
    public void enterSecurityQuestion(String securityQuestion) throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
    }

    @Override
    public void enterSecurityAnswer(String answer) throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
    }

    @Override
    public void enterReAnswer(String reAnswer) throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
    }

    @Override
    public void verifyMismatchedReAnswerInLineError() throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
    }

    @Override
    public void verifySameQuestionAnswerInLineError() throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
    }

    @Override
    public void clickCancelButtonOnTakeOver() throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
    }

    @Override
    public void clickEditOnContactCard() throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
    }

    @Override
    public void verifySendMoneyTakeoverFromAccountPrefilled(String productName) throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
    }

    @Override
    public void clickOnTakeOverLeaveBanner() throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
    }

    @Override
    public void waitForNoContactSelectedSendMoneyForm() throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
    }

}

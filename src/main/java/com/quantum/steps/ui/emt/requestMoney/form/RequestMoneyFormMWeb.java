package com.quantum.steps.ui.emt.requestMoney.form;

import com.quantum.interfaces.RequestMoneyFormInterface;
import com.quantum.locale.LocaleMobile;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.common.CommonFunctionsMWeb;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import static com.quantum.steps.ui.common.CommonFunctionsMWeb.idInput;
import static com.quantum.steps.ui.common.CommonFunctionsMobile.idType;

public class RequestMoneyFormMWeb extends PageObject_Base implements RequestMoneyFormInterface {

    private static String formTitleLocator = String.format("//*[contains(@class, '%s') and contains(text(), '%s')]", CommonFunctionsMWeb.classTitle, LocaleMobile.RequestMoney.formTitle);
    private static String amountLocator  = String.format("//*[contains(@id, '%s')]", "-input-");
    private static String errorLocator = "//*[contains(@class, 'icon-error')]/following-sibling::*/child::*[2]";
    private static String senderEmailLocator = "//*[contains(@class, 'line2')]/child::*";
    private static String accountLocator = String.format("//*[contains(@class,'%s')]", CommonFunctionsMWeb.classLine1);
    private static String contactNameLocator = String.format("//*[contains(@class, '%s')]", CommonFunctionsMWeb.classHeaderTitle);
    private static String contactEmailLocator = String.format("//*[contains(@class, '%s')]", CommonFunctionsMWeb.classSecondaryTitle);
    public static String messageLocator = String.format("//*[contains(text(), '%s')]", LocaleMobile.SendMoney.messageBoxFilledForm);
    public static String inputLocator = String.format("//*[contains(@id, '%s')]", idInput);
    protected static final String depositAccount = LocaleMobile.RequestMoney.yourDepositAccount;
    public static final  String depositAccountLocator  = String.format("//*[contains(%s,'%s')]", idType, depositAccount);

    @Override
    public void navigateToRequestMoneyContacts() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void waitForRequestMoneyContactScreenToLoad() throws Exception {
        contacts.waitForContactScreenLoad();
    }

    @Override
    public void verifyRequestMoneyFormEmptyField() throws Exception {
        waitForRequestMoneyForm();
        Assert.assertTrue(getElementTextByXPath(accountLocator).isEmpty(), "Account field is NOT empty");
        Assert.assertEquals(getElementTextByXPath(contactNameLocator).trim(), moneyRequest.getContactName(), "Contact Name in form does NOT match selected contact");
        Assert.assertEquals(getElementTextByXPath(contactEmailLocator).trim(), moneyRequest.getContactEmail(), "Contact Email in form does NOT match selected contact");
    }

    @Override
    public void verifyRequestMoneyFormAllFieldValues() throws Exception {
        waitForRequestMoneyForm();
        Assert.assertEquals(getElementTextByXPath(accountLocator).trim(), moneyRequest.getAccount(), "Account Value in form does NOT match");
        Assert.assertEquals(getElementTextByXPath(contactNameLocator).trim(), moneyRequest.getContactName(), "Contact Name in form does NOT match selected contact");
        Assert.assertEquals(getElementTextByXPath(contactEmailLocator).trim(), moneyRequest.getContactEmail(), "Contact Email in form does NOT match selected contact");
    }

    @Override
    public void waitForRequestMoneyForm() throws Exception {
        waitForElementToLoadBy(By.xpath(formTitleLocator), AutomationData.WAIT_TIME_10S);
    }

    @Override
    public void selectYesButton() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void selectNoButton() throws Exception {
        common.selectBack();
        common.selectClose();
        common.selectNo();
    }

    @Override
    public void navigateBackToContactScreen() throws Exception {
        common.selectBack();
    }

    @Override
    public void navigateToVerificationScreen() throws Exception {
        waitForRequestMoneyForm();
        moneyRequest.setSenderEmail(getElementTextByXPath(senderEmailLocator));
        common.selectContinue();
    }

    @Override
    public void enterRequestMoneyAmount(String amount) throws Exception {
        clearText(amountLocator);
        WebElement amountTxtBox = enterText(amountLocator, amount);
        amountTxtBox.sendKeys(Keys.TAB);
        moneyRequest.setAmount(amount);
    }

    @Override
    public void enterMessage(String message) throws Exception {
        Logger.logAction(String.format("Select Message field and enter message - %s", message));
        WebElement messageElement = findElementByXpath(messageLocator, AutomationData.WAIT_TIME_5_MS);
        messageElement.click();
        messageElement = findElementByXpath(inputLocator, AutomationData.WAIT_TIME_10_MS);
        messageElement.sendKeys(message);
        common.selectDone();
        eTransfer.waitForEMTScreenToLoad();
    }

    @Override
    public void verifyAmountInLineError() throws Exception {
        Assert.assertTrue(LocaleMobile.RequestMoney.amountInLineError.contains(findElementsBy(By.xpath(errorLocator)).get(0).getText()), "Amount Inline error does NOT match");
    }

    @Override
    public void verifyAccountInLineError() throws Exception {
        Assert.assertTrue(LocaleMobile.RequestMoney.accountInLineError.contains(findElementsBy(By.xpath(errorLocator)).get(1).getText()), "Account Inline error does NOT match");
    }

    @Override
    public void verifyMaxAmountInLineError() throws Exception {
        Assert.assertTrue(LocaleMobile.RequestMoney.maxAmountInLineError.contains(findElementsBy(By.xpath(errorLocator)).get(0).getText()), "Account Inline error does NOT match");
    }

    @Override
    public void verifyAmountAndAccountEmptyInlineError() throws Exception {
        verifyAmountInLineError();
        verifyAccountInLineError();
    }

    @Override
    public void verifyAmountMaxAndAccountEmptyInlineError() throws Exception {
        verifyMaxAmountInLineError();
        verifyAccountInLineError();
    }

    @Override
    public void selectDepositIntoAccountOnRequestMoneyForm(int accountIndex) throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void clickCancelRequestButton() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyContactCardOnMoneyRequestForm() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

}

package com.quantum.steps.ui.emt.autoDeposit.form;

import com.quantum.locale.LocaleMobile;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.ui.common.CommonFunctionsMWeb;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.List;

public class AutoDepositFormMWeb extends AutoDepositFormBase {

    private static String formTitleLocator = String.format("//*[contains(@class, '%s') and contains(text(), '%s')]", CommonFunctionsMWeb.classTitle, LocaleMobile.AutoDeposit.registerForAutoDepositTitle);
    private static String helperTextLocator = "//*[contains(@class, 'instructions intro')]";
    private static String legalNameLocator = "//*[contains(@class, 'legal-name')]";
    private static String formInfoLocator = "//*[(@class = 'instructions')]";
    private static String formFieldLocator = "//*[(@class = 'content')]";
    private static String registerButtonLocator = String.format("//*[contains(text(), '%s')]/..", LocaleMobile.AutoDeposit.registerBtnCaps);
    private static String errorMessageLocator = String.format("//*[contains(text(), '%s')]/following-sibling::*", LocaleMobile.AutoDeposit.errorIcon);
    private static String emailScreenTitleLocator = String.format("//*[contains(@class, '%s') and contains(text(), '%s')]", CommonFunctionsMWeb.classTitle, LocaleMobile.AutoDeposit.autoDepositEmailLabel);


    @Override
    public void waitForAutoDepositRegistrationForm() throws Exception {
        waitForElementToLoadByLocator(formTitleLocator, AutomationData.WAIT_TIME_10_MS);
    }

    @Override
    public void selectYesAndVerifyADRegistrationFlow() throws Exception {
        waitForElementToLoadByLocator(CommonFunctionsMWeb.yesExitLocator);
        clickElementByXPath(CommonFunctionsMWeb.yesExitLocator);
        autoDepositList.waitForManageAutoDepositListScreen();
    }

    @Override
    public void selectNoAndVerifyADRegistrationFlow() throws Exception {
        waitForElementToLoadByLocator(CommonFunctionsMWeb.noStayLocator);
        clickElementByXPath(CommonFunctionsMWeb.noStayLocator);
        waitForAutoDepositRegistrationForm();
    }

    @Override
    public void selectXToCloseADRegistrationForm() throws Exception {
        common.selectClose();
    }

    @Override
    public void verifyRetailCustomerNameExists() throws Exception {
        Assert.assertFalse(getWebElementText(legalNameLocator).isEmpty(), "Legal Name NOT available on Form");
    }

    @Override
    public void verifySmallBusinessCustomerNameExists() throws Exception {
        Assert.assertFalse(getWebElementText(legalNameLocator).isEmpty(), "Legal Name NOT available on Form");
    }

    @Override
    public void verifyAutoDepositRegistrationForm() throws Exception {
        Logger.logAction("Verifying empty Auto Deposit registration form");
        waitForAutoDepositRegistrationForm();
        Assert.assertEquals(getWebElementText(helperTextLocator).trim(), LocaleMobile.AutoDeposit.informationText, "Information text on Form NOT matches");
        Assert.assertFalse(getWebElementText(legalNameLocator).isEmpty(), "Legal Name NOT available on Form");

        List<WebElement> infoElements = findElementsBy(By.xpath(formInfoLocator));
        Assert.assertEquals(infoElements.get(1).getText().trim(), String.format("%s %s", LocaleMobile.AutoDeposit.noteLabel, LocaleMobile.AutoDeposit.noteText_AD),
                "Line 1 information NOT matches");
        Assert.assertEquals(infoElements.get(2).getText().trim(), LocaleMobile.AutoDeposit.adRegistrationHelperText, "Line 2 information NOT matches");

        Assert.assertNotNull(findElementByText(LocaleMobile.AutoDeposit.yourEmailAddress), "Email Address field NOT available");
        Assert.assertNotNull(findElementByText(LocaleMobile.AutoDeposit.autoDepositAccountLabel), "Account field NOT available");
        Assert.assertNotNull(findElementByXpath(registerButtonLocator, AutomationData.WAIT_TIME_1_MS), "Register button NOT available");
    }

    @Override
    public void verifyEmailPrePopulated() throws Exception {
        Assert.assertTrue(getEmail().contains("@"), "Email is NOT pre-populated");
    }

    @Override
    public String getEmail() throws Exception {
        return findElementByClassName(CommonFunctionsMWeb.classLine1).getText().trim();
    }

    @Override
    public String getADFormAccountValue() throws Exception {
        throw new Exception("No Implementation please delete in future");
    }

    @Override
    public void verifyEmailOnAutoDepositRegistrationForm(String email) throws Exception {
        autoDepositForm.waitForAutoDepositRegistrationForm();
        String emailInForm = getEmail();
        Assert.assertEquals(email, emailInForm, "Email entered does not match with Email in Auto Deposit form");
    }

    @Override
    public void verifyEmailNotEnteredError() throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
    }

    @Override
    public void verifyAccountNotSelectedError() throws Exception {
        List<WebElement> errorElements = findElementsBy(By.xpath(errorMessageLocator));

        if (errorElements.size() == 0) {
            throw new Exception("No inline error messages found");
        } else if (errorElements.size() == 1) {
            Logger.logComment("Found 1 inline error");
        } else if (errorElements.size() == 2) {
            Logger.logComment("Found 2 inline errors");
        } else {
            throw new Exception("More than 2 inline error messages found");
        }

        int index = errorElements.size() - 1;

        Assert.assertTrue(LocaleMobile.AutoDeposit.adRegistrationNoAccountError.contains(errorElements.get(index).getText().trim()), "No Account inline error NOT matches");
    }

    @Override
    public void verifyADRegistrationFormErrors() throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
    }

    @Override
    public void selectEmailOnADRegistrationForm() throws Exception {
        findElementsBy(By.xpath(formFieldLocator)).get(0).click();
        waitForEmailOfAutoDepositRegistrationForm();

    }

    @Override
    public void selectRegister() throws Exception {
        clickElementByXPath(registerButtonLocator);
    }

    @Override
    public void waitForEmailOfAutoDepositRegistrationForm() throws Exception {
        waitForElementToLoadByLocator(emailScreenTitleLocator, AutomationData.WAIT_TIME_10_MS);
    }

    @Override
    public void cancelEditEmail() throws Exception {
        common.selectBack();
    }

    @Override
    public void selectDoneOnEditEmail() throws Exception {
        waitForElementToLoadByLocator(CommonFunctionsMWeb.doneButtonLocator);
        common.selectDone();
    }

    @Override
    public void enterEmailToEdit(String email) throws Exception {
        clearEmailInEditForm();
        findElementByXpath(CommonFunctionsMWeb.inputLocator).sendKeys(email);
    }

    @Override
    public void clearEmailInEditForm() throws Exception {
        findElementByXpath(CommonFunctionsMWeb.inputLocator).click();
        clearText(CommonFunctionsMWeb.inputLocator);
        findElementByXpath(CommonFunctionsMWeb.inputLocator).sendKeys("   ");
        findElementByXpath(CommonFunctionsMWeb.titleLocator).click();
    }

    @Override
    public void verifyEmptyErrorOnEmailEditForm() throws Exception {
        Assert.assertEquals(getWebElementText(errorMessageLocator).trim(), LocaleMobile.AutoDeposit.emptyEmailError, "Empty Email error NOT shown or Does NOT match");
    }

    @Override
    public void verifyIncorrectErrorOnEmailEditForm() throws Exception {
        Assert.assertEquals(getWebElementText(errorMessageLocator).trim(), LocaleMobile.AutoDeposit.incorrectEmailFormatError, "Incorrect Email error NOT shown or Does NOT match");
    }

    @Override
    public void verifyRegisteredErrorOnEmailEditForm() throws Exception {
        Assert.assertEquals(getWebElementText(errorMessageLocator).trim(), LocaleMobile.AutoDeposit.emailErrorAlreadyRegistered, "Email already registered error NOT shown or Does NOT match");
    }

    @Override
    public void clickCancelToCloseADRegistrationForm() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void clickOnLeaveBanner() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void enterEmail(String email) throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void selectAccountOnADForm(int index) throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyEditADForm() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void clickUpdate() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void selectAccountOnEditADForm(int index) throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void enterDuplicateEmailOnADForm() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyDuplicateEmailEnteredError() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

}

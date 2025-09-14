/**
 * Overview Tab WEB methods to be defined in here. Created by Vivek Gupta - 2nd March 2021
 */
package com.quantum.steps.ui.investmentAccount;

import com.quantum.interfaces.InvestmentAccountPageInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.Modal;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import static org.testng.Assert.assertTrue;


public abstract class InvestmentAccountPageBase extends PageObject_Base implements InvestmentAccountPageInterface {

    private Modal modal = new Modal(By.id("investment-login"));
    private Modal modalUpdatePwd = new Modal(By.id("investment-change-password"));
    private static By closeIconBy = By.xpath("//fdc-button//*[@id='investment-login-modal-close-button']");
    private static By updatePwdModalCloseIconBy = By.xpath("//fdc-button//*[@id='investment-change-password-modal-close-button']");
    private static By userIdInputFieldLocator = By.xpath("//fdc-input[@type='text']//div//div//input");
    private static By passwordInputFieldLocator = By.xpath(String.format("//fdc-input[@formcontrolname='password']//div//div//span[contains(@aria-label,'%s')]//ancestor::div/input", LocaleWeb.investmentAccountModalText.showPasswordText));
    private static By showPasswordLocator = By.xpath(String.format("//fdc-input[@formcontrolname='password']//div//div//*[contains(@aria-label,'%s')]",LocaleWeb.investmentAccountModalText.showPasswordText));
    private static By hidePasswordLocator = By.xpath(String.format("//fdc-input[@formcontrolname='password']//div//div//*[contains(@aria-label,'%s')]",LocaleWeb.investmentAccountModalText.hidePasswordText));

    @Override
    public void verifyInvestmentAccountModalOpened() throws Exception {
        Assert.assertTrue(modal.isModalOpen(AutomationData.WAIT_TIME_10S),
                "Test data is not same i.e. 'Locked', 'Update' or 'Unavailable' hence failed to Open Investment Account model."
        );
    }

    @Override
    public void verifyUpdatePwdInvestmentAccountModalOpened() throws Exception {
        Assert.assertTrue(modalUpdatePwd.isModalOpen(AutomationData.WAIT_TIME_10S),
                "Test data is not same i.e. 'Locked', 'Update' or 'Unavailable' hence failed to Open Investment Account model."
        );
    }

    @Override
    public void verifyTextOnModalForBMOSmartFolioAccount() throws Exception {
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.bmoSmartFolioModalDes, true);
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.userIDLabel, true);
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.passwordLabel, true);
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.bmoSmartFolioInfoBarTitle, true);
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.bmoSmartFolioInfoBarDes, true);
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.verifyAccountButtonText, false);
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.exitButtonText, false);

        //verify required field validation for UserID input box
        clearAndSendKeysToTextBox(userIdInputFieldLocator,"",30);
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.errorRequiredFieldUserID, false);

        //verify invalid field format validation for UserID input box
        clearAndSendKeysToTextBox(userIdInputFieldLocator,"123 test",30);
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.errorInvalidFormat, false);

        //verify required field validation for password input box
        clearAndSendKeysToTextBox(passwordInputFieldLocator,"",30);
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.errorRequiredFieldPassword, false);

        //Verify Show and Hide password functionality
        clearAndSendKeysToTextBox(passwordInputFieldLocator,"test123",30);
        WebElement masked = modal.getElementFromModal(showPasswordLocator, AutomationData.WAIT_TIME_20S);
        masked.click();
        waitForElementToDisappearBy(hidePasswordLocator, AutomationData.WAIT_TIME_5S);
        WebElement maskedAgain = modal.getElementFromModal(showPasswordLocator, AutomationData.WAIT_TIME_5S);
        assertTrue(maskedAgain != null, "check if password is masked after 5 secs");
    }

    @Override
    public void verifyTextOnModalForBMOSmartFolioAccountWithUpdatePwd() throws Exception {
        modalUpdatePwd.getElementByInnerText(LocaleWeb.investmentAccountModalText.bmoSmartFolioUpdatePasswordModalDes, true);
        modalUpdatePwd.getElementByInnerText(LocaleWeb.investmentAccountModalText.userIDAndAccountNumberLabel, true);
        modalUpdatePwd.getElementByInnerText(LocaleWeb.investmentAccountModalText.passwordLabel, true);
        modalUpdatePwd.getElementByInnerText(LocaleWeb.investmentAccountModalText.verifyAccountButtonText, true);
        modalUpdatePwd.getElementByInnerText(LocaleWeb.investmentAccountModalText.exitButtonText, true);

        //verify required field validation for password input box
        clearAndSendKeysToTextBox(passwordInputFieldLocator,"",30);
        modalUpdatePwd.getElementByInnerText(LocaleWeb.investmentAccountModalText.errorRequiredFieldPasswordForUpdatePwd, false);

        //Verify Show and Hide password functionality
        clearAndSendKeysToTextBox(passwordInputFieldLocator,"test123",30);
        WebElement masked = modalUpdatePwd.getElementFromModal(showPasswordLocator, AutomationData.WAIT_TIME_20S);
        masked.click();
        waitForElementToDisappearBy(hidePasswordLocator, AutomationData.WAIT_TIME_5S);
        WebElement maskedAgain = modalUpdatePwd.getElementFromModal(showPasswordLocator, AutomationData.WAIT_TIME_5S);
        assertTrue(maskedAgain != null, "check if password is masked after 5 secs");
    }

    @Override
    public void verifyTextOnModalForBMONesbittBurnsAccount() throws Exception {
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.bmoNesbittBurnsModalDes, true);
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.bmoNesbittBurnsModalDesL, true);
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.bmoNesbittBurnsInfoBarTitle, false);
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.bmoNesbittBurnsInfoBarDes, false);
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.bmoNesbittBurnsInfoBarDesL, false);
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.userIDLabel, true);
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.passwordLabel, true);
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.verifyAccountButtonText, false);
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.exitButtonText, false);

        //verify required field validation for UserID input box
        clearAndSendKeysToTextBox(userIdInputFieldLocator,"",30);
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.errorRequiredFieldUserID, false);

        //verify invalid field format validation for UserID input box
        clearAndSendKeysToTextBox(userIdInputFieldLocator,"123test!#",30);
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.errorInvalidFormat, false);

        //verify required field validation for password input box
        clearAndSendKeysToTextBox(passwordInputFieldLocator,"",30);
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.errorRequiredFieldPassword, false);

        //Verify Show and Hide password functionality
        clearAndSendKeysToTextBox(passwordInputFieldLocator,"test123",30);
        WebElement masked = modal.getElementFromModal(showPasswordLocator, AutomationData.WAIT_TIME_20S);
        masked.click();
        waitForElementToDisappearBy(hidePasswordLocator, AutomationData.WAIT_TIME_5S);
        WebElement maskedAgain = modal.getElementFromModal(showPasswordLocator, AutomationData.WAIT_TIME_5S);
        assertTrue(maskedAgain != null, "check if password is masked after 5 secs");
    }

    @Override
    public void verifyTextOnModalForBMONesbittBurnsAccountWithUpdatePwd() throws Exception {
        modalUpdatePwd.getElementByInnerText(LocaleWeb.investmentAccountModalText.bmoSmartFolioUpdatePasswordModalDes, true);
        modalUpdatePwd.getElementByInnerText(LocaleWeb.investmentAccountModalText.userIDAndAccountNumberLabel, true);
        modalUpdatePwd.getElementByInnerText(LocaleWeb.investmentAccountModalText.passwordLabel, true);
        modalUpdatePwd.getElementByInnerText(LocaleWeb.investmentAccountModalText.verifyAccountButtonText, true);
        modalUpdatePwd.getElementByInnerText(LocaleWeb.investmentAccountModalText.exitButtonText, true);

        //verify required field validation for password input box
        clearAndSendKeysToTextBox(passwordInputFieldLocator,"",30);
        modalUpdatePwd.getElementByInnerText(LocaleWeb.investmentAccountModalText.errorRequiredFieldPasswordForUpdatePwd, false);

        //Verify Show and Hide password functionality
        clearAndSendKeysToTextBox(passwordInputFieldLocator,"test123",30);
        WebElement masked = modalUpdatePwd.getElementFromModal(showPasswordLocator, AutomationData.WAIT_TIME_20S);
        masked.click();
        waitForElementToDisappearBy(hidePasswordLocator, AutomationData.WAIT_TIME_5S);
        WebElement maskedAgain = modalUpdatePwd.getElementFromModal(showPasswordLocator, AutomationData.WAIT_TIME_5S);
        assertTrue(maskedAgain != null, "check if password is masked after 5 secs");
    }

    @Override
    public void verifyTextOnModalForBMOInvestorLineAccount() throws Exception {
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.bmoInvestorLineModalDes, false);
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.bmoInvestorLineInfoBarTitle, false);
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.bmoInvestorLineInfoBarDes, false);
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.bmoInvestorLineUserIDLabel, false);
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.passwordLabel, false);
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.verifyAccountButtonText, false);
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.exitButtonText, false);

        //verify required field validation for UserID input box
        clearAndSendKeysToTextBox(userIdInputFieldLocator,"",30);
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.errorRequiredFieldUserIDAndAccountNumber, false);

        //verify invalid field format validation for UserID input box
        clearAndSendKeysToTextBox(userIdInputFieldLocator,"123 test",30);
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.errorInvalidFormat, false);

        //verify required field validation for password input box
        clearAndSendKeysToTextBox(passwordInputFieldLocator,"",30);
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.errorRequiredFieldPassword, false);

        //Verify Show and Hide password functionality
        clearAndSendKeysToTextBox(passwordInputFieldLocator,"test123",30);
        WebElement masked = modal.getElementFromModal(showPasswordLocator, AutomationData.WAIT_TIME_20S);
        masked.click();
        waitForElementToDisappearBy(hidePasswordLocator, AutomationData.WAIT_TIME_5S);
        WebElement maskedAgain = modal.getElementFromModal(showPasswordLocator, AutomationData.WAIT_TIME_5S);
        assertTrue(maskedAgain != null, "check if password is masked after 5 secs");
    }

    @Override
    public void verifyTextOnModalForBMOInvestorLineAccountWithUpdatePwd() throws Exception {
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.bmoSmartFolioUpdatePasswordModalDes, true);
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.userIDAndAccountNumberLabel, true);
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.passwordLabel, true);
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.verifyAccountButtonText, true);
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.exitButtonText, true);

        //verify required field validation for password input box
        clearAndSendKeysToTextBox(passwordInputFieldLocator,"",30);
        modal.getElementByInnerText(LocaleWeb.investmentAccountModalText.errorRequiredFieldPasswordForUpdatePwd, false);

        //Verify Show and Hide password functionality
        clearAndSendKeysToTextBox(passwordInputFieldLocator,"test123",30);
        WebElement masked = modal.getElementFromModal(showPasswordLocator, AutomationData.WAIT_TIME_20S);
        masked.click();
        waitForElementToDisappearBy(hidePasswordLocator, AutomationData.WAIT_TIME_5S);
        WebElement maskedAgain = modal.getElementFromModal(showPasswordLocator, AutomationData.WAIT_TIME_5S);
        assertTrue(maskedAgain != null, "check if password is masked after 5 secs");
    }

    @Override
    public void closeModalInAnyCase() throws Exception {
        if(modal.isModalOpen(AutomationData.WAIT_TIME_10S)){
            Logger.logComment("Trying to close already opened Modal in case of failure");
            userClickCloseIcon();
        }
    }

    @Override
    public void closeUpdatePwdModalInAnyCase() throws Exception {
        if(modalUpdatePwd.isModalOpen(AutomationData.WAIT_TIME_10S)){
            Logger.logComment("Trying to close already opened Modal in case of failure");
            userClickCloseIcon();
        }
    }

    @Override
    public void userClickCloseIcon() throws Exception {
        clickElementBy(closeIconBy, AutomationData.WAIT_TIME_10S);
    }

    @Override
    public void userClickCloseIconOnUpdatePwdModal() throws Exception {
        clickElementBy(updatePwdModalCloseIconBy, AutomationData.WAIT_TIME_10S);
    }
}

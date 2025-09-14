package com.quantum.steps.ui.accountDetailOptions;

import com.quantum.interfaces.AccountDetailOptionsInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static org.testng.Assert.assertEquals;

public abstract class AccountDetailOptionsBase extends PageObject_Base implements AccountDetailOptionsInterface {
    private Takeover takeover = new Takeover(GlobalsWeb.takeoverDivBy, 3);

    private static By tabAccountOptionsBy = By.xpath("//li[contains(@id,'account-options') and contains(@id,'list-item')]");
    private static By accountOptionsTitleBy = By.xpath(String.format("//app-bank-account-manage-card//h2[contains(text(),'%s')]", LocaleWeb.AccountDetailOptions.headerText));
    private static By changeCreditLimitTitleBy = By.xpath("//*[contains(@id,'account-options-change-credit-limit-title')]");
    private static By changeCreditLimitDescriptionBy = By.xpath("//*[contains(@id,'account-options-change-credit-limit-description')]");
    private static By raiseCreditLimitLinkTextBy = By.xpath(String.format("//fdc-link//span[contains(text(),'%s')]", LocaleWeb.AccountDetailOptions.changeCreditLimitRaiseLinkText));
    private static By lowerCreditLimitLinkTextBy = By.xpath(String.format("//fdc-link//span[contains(text(),'%s')]", LocaleWeb.AccountDetailOptions.changeCreditLimitLowerLinkText));
    private static By lowerCreditLimitExitButtonBy = By.xpath("//*[contains(@id,'lower-limit-exit-button')]//span[contains(@class, 'content-span')]");

    private static By autoPayCreditCardBillTitleBy = By.xpath("//*[contains(@id,'account-options-auto-pay-card-header']')]");
    private static By autoPayCreditCardBillDescriptionBy = By.xpath("//*[contains(@id,'account-options-auto-pay-card-content')]");
    private static By autoPayCreditCardBillLinkBy = By.xpath("(//*[contains(@id,'account-options-auto-pay-card')]//div)[1]");

    private static By addAuthorizedUserTitleBy = By.xpath("//*[contains(@id,'account-options-add-auth-user-card-heading')]");
    private static By addAuthorizedUserDescriptionBy = By.xpath("//*[contains(@id,'account-options-add-auth-user-card-content')]");
    private static By addAuthorizedUserLinkBy = By.xpath("(//*[contains(@id,'account-options-add-auth-user-card')]//div)[1]");
    private static By addAuthorizedUserTakeoverExitBy = By.xpath("//*[contains(@id,'add-authorized-user-step1-takeover-bottom-link-text')]");

    private static By balanceTransferFromOtherFIOrCCTitleBy = By.xpath("//*[contains(@id,'account-options-transfer-balance-card-heading')]");
    private static By balanceTransferFromOtherFIOrCCDescriptionBy = By.xpath("//*[contains(@id,'account-options-transfer-balance-card-content')]");
    private static By balanceTransferFromOtherFIOrCCLinkBy = By.xpath("//*[contains(@id,'account-options-transfer-balance-card')]//p");

    private static By disputeChargeTitleBy = By.xpath("//*[contains(@id,'account-options-dispute-charge-card-heading')]");
    private static By disputeChargeDescriptionBy = By.xpath("//*[contains(@id,'account-options-dispute-charge-card-content')]");
    private static By disputeChargeLinkBy = By.xpath("(//*[contains(@id,'account-options-dispute-charge-card']//div)[1]");

    public void clickAccountOptionsTab() throws Exception {
        Logger.logStep("Click on Account Options Tab");

        waitForElementToLoadBy(tabAccountOptionsBy, false, AutomationData.WAIT_TIME_20S);
        common.scrollAndClickElement(tabAccountOptionsBy);

        waitForElementToLoadBy(accountOptionsTitleBy, false, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void verifyAccountOptionsTabTitle() throws Exception {
        validateLabelText(accountOptionsTitleBy, LocaleWeb.AccountDetailOptions.headerText);
    }

    @Override
    public void verifyChangeCreditLimitTitle() throws Exception {
        validateLabelText(changeCreditLimitTitleBy, LocaleWeb.AccountDetailOptions.changeCreditLimitTitleText);
    }

    @Override
    public void verifyChangeCreditLimitDescription() throws Exception {
        validateLabelText(changeCreditLimitDescriptionBy, LocaleWeb.AccountDetailOptions.changeCreditLimitDescriptionText);
    }

    @Override
    public void verifyRaiseCreditLimitLinkText() throws Exception {
        validateButtonText(raiseCreditLimitLinkTextBy, LocaleWeb.AccountDetailOptions.changeCreditLimitRaiseLinkText);
    }

    @Override
    public void verifyLowerCreditLimitLinkText() throws Exception {
        validateButtonText(lowerCreditLimitLinkTextBy, LocaleWeb.AccountDetailOptions.changeCreditLimitLowerLinkText);
    }

    @Override
    public void clickRaiseCreditLimitLink() throws Exception {
        common.scrollAndClickElement(raiseCreditLimitLinkTextBy);
    }

    @Override
    public void clickDecreaseCreditLimitLink() throws Exception {
        common.scrollAndClickElement(lowerCreditLimitLinkTextBy);
    }

    @Override
    public void clickLowerCreditLimitLink() throws Exception {
        common.scrollAndClickElement(lowerCreditLimitLinkTextBy);
    }

    @Override
    public void verifyAutoPayCreditCardBillTitle() throws Exception {
        validateLabelText(autoPayCreditCardBillTitleBy, LocaleWeb.AccountDetailOptions.autoPayCreditCardBillTitleText);
    }

    @Override
    public void verifyAutoPayCreditCardBillDescription() throws Exception {
        validateLabelText(autoPayCreditCardBillDescriptionBy, LocaleWeb.AccountDetailOptions.autoPayCreditCardBillDescriptionText);
    }

    @Override
    public void clickAutoPayCreditCardBillLink() throws Exception {
        common.scrollAndClickElement(autoPayCreditCardBillLinkBy);
    }

    @Override
    public void verifyAddAuthorizedUserTitle() throws Exception {
        validateLabelText(addAuthorizedUserTitleBy, LocaleWeb.AccountDetailOptions.addAuthorizedUserTitleText);
    }

    @Override
    public void verifyAddAuthorizedUserDescription() throws Exception {
        validateLabelText(addAuthorizedUserDescriptionBy, LocaleWeb.AccountDetailOptions.addAuthorizedUserDescriptionText);
    }

    @Override
    public void clickAddAuthorizedUserLink() throws Exception {
        common.scrollAndClickElement(addAuthorizedUserLinkBy);
    }

    @Override
    public void verifyBalanceTransferFromOtherFIOrCCTitle() throws Exception {
        validateLabelText(balanceTransferFromOtherFIOrCCTitleBy, LocaleWeb.AccountDetailOptions.balanceTransferFromOtherFIOrCCTitleText);
    }

    @Override
    public void verifyBalanceTransferFromOtherFIOrCCDescription() throws Exception {
        validateLabelText(balanceTransferFromOtherFIOrCCDescriptionBy, LocaleWeb.AccountDetailOptions.balanceTransferFromOtherFIOrCCDescriptionText);
    }

    @Override
    public void clickBalanceTransferFromOtherFIOrCCLink() throws Exception {
        common.scrollAndClickElement(balanceTransferFromOtherFIOrCCLinkBy);
    }

    @Override
    public void verifyAccountOptionsTabOpen() throws Exception {
        //Wait for tab content
        waitForElementToLoadBy(accountOptionsTitleBy, false, AutomationData.WAIT_TIME_20S);
        validateLabelText(accountOptionsTitleBy, LocaleWeb.AccountDetailOptions.headerText);
    }

    @Override
    public void clickOnDisputeChargeCard() throws Exception {
        Logger.logStep("Click on Dispute Charge Card");
        waitForElementToLoadBy(disputeChargeTitleBy, false, AutomationData.WAIT_TIME_20S);
        scrollToElement(disputeChargeDescriptionBy);
        findElementBy(disputeChargeTitleBy).click();
    }

    @Override
    public void exitTakeover() throws Exception {
        takeover.clickOnExitButton();
    }

    @Override
    public void exitAddAuthorizedUserTakeover() throws Exception {
        common.scrollAndClickElement(addAuthorizedUserTakeoverExitBy);
    }

    @Override
    public void exitModal() throws Exception {
        common.scrollAndClickElement(lowerCreditLimitExitButtonBy);
    }

    private void validateLabelText(By labelId, String expectedText) throws Exception {
        WebElement label = findElementBy(labelId);
        scrollToElement(label);
        String actualText = replaceNBSP(label.getText());
        assertEquals(actualText, expectedText.trim(), String.format("Actual Text '%s' does not contain expected Text '%s'", actualText, expectedText));
    }

    private void validateButtonText(By labelId, String expectedText) throws Exception {
        WebElement label = findElementBy(labelId);
        scrollToElement(label);
        String actualText = replaceNBSP(label.getAttribute("innerText"));
        assertEquals(actualText, expectedText.trim(), String.format("Actual Text '%s' does not contain expected Text '%s'", actualText, expectedText));
    }
}

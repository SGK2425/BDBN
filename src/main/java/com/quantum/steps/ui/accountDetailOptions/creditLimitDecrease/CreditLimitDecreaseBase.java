package com.quantum.steps.ui.accountDetailOptions.creditLimitDecrease;

import com.quantum.interfaces.CreditLimitDecreaseInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.AmountValidator;
import com.quantum.steps.ui.globals.freddy.InputLocatorProvider;
import com.quantum.steps.ui.globals.freddy.Modal;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.math.BigDecimal;

import static org.testng.Assert.assertTrue;

public abstract class CreditLimitDecreaseBase extends PageObject_Base implements CreditLimitDecreaseInterface {
    private Modal modal = new Modal(By.xpath(modalContainer));
    private String newCreditLimit = "0";
    private static BigDecimal minCreditLimitAmount = new BigDecimal("100.00");
    private static BigDecimal maxCreditLimitAmount = new BigDecimal("999999.00");
    private static int amountMaxLength = 20;

    private static String modalContainer = "//fdc-modal[contains(@id,'lowerLimit.id')]";
    private static By headerBy = By.xpath(String.format("%s//*[contains(@id,'lowerLimit.id-modal-title')]", modalContainer));
    private static By introTextBy = By.xpath(String.format("%s//*[contains(@id,'lower-limit-decrease-limit-intro-text')]", modalContainer));
    private static By currentLimitLabelBy = By.xpath(String.format("%s//*[contains(@id,'llc-current-limit-label')]", modalContainer));
    private static By currentLimitAmountLabelBy = By.xpath(String.format("%s//*[contains(@id,'lower-limitcurrent-limit-amount')]//span", modalContainer));
    private static By submitButtonBy = By.xpath(String.format("%s//*[contains(@id,'llc-submit')]", modalContainer));
    private static By exitButtonBy = By.xpath(String.format("%s//*[contains(@id,'lower-limit-exit-button')]", modalContainer));
    private static By closeIconBy = By.xpath(String.format("%s//*[contains(@id,'lowerLimit.id-modal-close-button')]", modalContainer));

    private static By successMessageContainerBy = By.xpath("//fdc-notification-banner[contains(@id,'mah-ll-success-notification')]");
    private static By successMessageContainerIconBy = By.xpath("//fdc-notification-banner[contains(@id,'mah-ll-success-notification')]//span[contains(@class, 'success-green')]");
    private static By successMessageMessageContainerBy = By.xpath("//fdc-notification-banner[contains(@id,'mah-ll-success-notification')]//div[contains(@class, 'alert-message-wrap')]");
    private static By successMessageCloseIcon = By.xpath("//fdc-notification-banner[contains(@id,'mah-ll-success-notification')]//fdc-icon//span");

    private static InputLocatorProvider decreaseAmountLocator = new InputLocatorProvider("lower-limit-new-limit-input",
            InputLocatorProvider.ControlType.CurrencyInput,
            By.xpath(modalContainer));

    @Override
    public void verifyCreditLimitDecreaseModalOpened() throws Exception {
        Assert.assertTrue(modal.isModalOpen(AutomationData.WAIT_TIME_10S),
                "Credit limit decrease model does not open."
        );
    }

    @Override
    public void verifyFormFieldValidations() throws Exception {
        BigDecimal maxDecreaseAmount = new BigDecimal(String.format("%s.00",
                common.getAmountToIntByFormat(getLabelText(currentLimitAmountLabelBy)))).subtract(new BigDecimal("1.00"));

        // Validate monthly rent or mortgage amount
        AmountValidator amountValidator = new AmountValidator.Builder(
                AmountValidator.AmountType.IntegerAmount,
                decreaseAmountLocator.getFormFieldLocator(),
                decreaseAmountLocator.getFieldErrorLabelLocator(),
                minCreditLimitAmount,
                maxDecreaseAmount,
                amountMaxLength)
                .withRequiredValidation(LocaleWeb.CreditLimitDecrease.newCreditLimitRequiredErrorLabel)
                .withMinimumAmountValidation(LocaleWeb.CreditLimitDecrease.newCreditLimitFormattingErrorLabel)
                //TODO: Get Business Feedback. We cannot have 2 messages
                //Your new credit limit needs to be less than your current limit.
                //Your new credit limit needs to be less than $1,000,000
                .withMaximumAmountValidation(LocaleWeb.CreditLimitDecrease.newCreditLimitFormattingMustLessThanCurrentErrorLabel)
                .withNotAllowedCharsValidation(LocaleWeb.CreditLimitDecrease.newCreditLimitFormattingAcceptedFormatError)
                .withValidRangeValidation()
                .build();

        amountValidator.validate();
    }

    @Override
    public void userEntersValidDataToForm() throws Exception {
        setValidNewCreditLimit(currentLimitAmountLabelBy);
        clearAndSendKeysToCurrencyInput(decreaseAmountLocator.getFormFieldLocator(), newCreditLimit);
    }

    @Override
    public void userClickPrimaryButton() throws Exception {
        common.scrollAndClickElement(submitButtonBy);
    }

    @Override
    public void verifyModalComponents() throws Exception {
        verifyElementText(headerBy, LocaleWeb.CreditLimitDecrease.header);
        verifyElementText(introTextBy, LocaleWeb.CreditLimitDecrease.introText);
        verifyElementText(currentLimitLabelBy, LocaleWeb.CreditLimitDecrease.currentLimitLabel);

        //Check current credit limit amount is valid
        assertTrue(common.getAmountToIntByFormat(getLabelText(currentLimitAmountLabelBy)) > -1, "Current credit limit is valid.");

        verifyElementText(decreaseAmountLocator.getFieldLabelLocator(), LocaleWeb.CreditLimitDecrease.newCreditLimitLabel);
    }

    @Override
    public void userClickExitButton() throws Exception {
        clickElementBy(exitButtonBy, AutomationData.WAIT_TIME_10S);
    }

    @Override
    public void userClickCloseIcon() throws Exception {
        clickElementBy(closeIconBy, AutomationData.WAIT_TIME_10S);
    }

    @Override
    public void verifySuccessBannerDisplayed() throws Exception {
        waitForElementToLoadBy(successMessageContainerBy, false, AutomationData.WAIT_TIME_5S);
        waitForElementToLoadBy(successMessageContainerIconBy, false, AutomationData.WAIT_TIME_5S);

        verifyElementText(successMessageContainerBy,
                LocaleWeb.CreditLimitDecrease.successMessageHeader);
        verifyElementText(successMessageContainerBy,
                String.format(LocaleWeb.CreditLimitDecrease.successMessageInfo,
                        common.getCurrencyFormat(new BigDecimal(newCreditLimit))));
        verifyElementText(successMessageContainerBy,
                LocaleWeb.CreditLimitDecrease.successMessageReference);
    }

    @Override
    public void userClickOnCloseButtonOfSuccessBanner() throws Exception {
        common.scrollAndClickElement(successMessageCloseIcon);
    }

    @Override
    public void verifySuccessBannerDisappear() throws Exception {
        Assert.assertTrue(!isElementExistsOnScreenBy(successMessageContainerBy),
                "Credit limit decrease modal does not visible.");
    }

    private void setValidNewCreditLimit(By by) throws Exception {
        int currentCreditLimit = common.getAmountToIntByFormat(getLabelText(by));

        int newLimit = currentCreditLimit - 1;
        if (newLimit < minCreditLimitAmount.intValue())
            newLimit = minCreditLimitAmount.intValue() + 1;

        newCreditLimit = String.valueOf(newLimit);
    }

    private String getLabelText(By by) throws Exception {
        WebElement label = findElementBy(by);
        return replaceNBSP(label.getText());
    }
}
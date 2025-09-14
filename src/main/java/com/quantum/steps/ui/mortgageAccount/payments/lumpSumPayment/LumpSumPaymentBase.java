package com.quantum.steps.ui.mortgageAccount.payments.lumpSumPayment;

import com.quantum.interfaces.LumpSumPaymentInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.transactions.LumpSumPaymentTransaction;
import com.quantum.steps.ui.globals.freddy.AmountValidator;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.InputLocatorProvider;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;

import java.math.BigDecimal;
import java.util.List;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public abstract class LumpSumPaymentBase extends PageObject_Base implements LumpSumPaymentInterface {
    private Takeover takeover = new Takeover(GlobalsWeb.takeoverDivBy, 3);

    private static BigDecimal minPaymentAmount = new BigDecimal("100.00");
    private static BigDecimal maxPaymentAmount = new BigDecimal("99999999.99");
    private static int maxAmountLength = 20;

    // Global Locators Start
    private static By step3PrintButtonBy = By.id("lump-sum-step-3-print-button");
    private static By step3ReferenceNumberLabelBy = By.xpath(".//*[contains(@class, 'reference-number')]");

    // Global Locators End

    private static By bmoLogoBy = By.id("header_logo");
    private static By mortgageAccountBy = By.xpath("//*[contains(@class, 'mortgage-account')]");
    private static By learnMoreAboutPrepaymentLink = By.xpath(".//fdc-link//a");
    private static By paymentAmountToolTipIconOpenBy = By.xpath(".//fdc-icon//span[contains(@class, 'icon') and contains(@class, 'information')]");
    private static By paymentAmountToolTipIconCloseBy = By.xpath(".//fdc-icon//span[contains(@class, 'icon') and contains(@class, 'close')]");
    private static By toolTipContentBy = By.xpath(".//div[contains(@class, 'popover-content')]");

    private InputLocatorProvider paymentAmount = new InputLocatorProvider("lump-sum-step1-amount",
            InputLocatorProvider.ControlType.CurrencyInput,
            this.takeover.getModalWindowLocator());
    private InputLocatorProvider accountToDebit = new InputLocatorProvider("lump-sum-step1-from-account",
            InputLocatorProvider.ControlType.Dropdown,
            this.takeover.getModalWindowLocator());

    @Override
    public void verifyTakeoverOnStepX(int currentStep) throws Exception {
        //Verify TakeOver Header
        takeover.verifyTakeoverHeader(GlobalsWeb.takeoverHeaderBy, LocaleWeb.LumpSumPayment.header);
        //Verify Stepper Label
        takeover.verifyStepLabelOnStepX(currentStep,
                GlobalsWeb.stepperTitleBy,
                new String[]{
                        LocaleWeb.TakeoverThreeSteps.stepOneProgressBarTitle,
                        LocaleWeb.TakeoverThreeSteps.stepTwoProgressBarTitle,
                        LocaleWeb.TakeoverThreeSteps.stepThreeProgressBarTitle
                });
        //Verify Stepper's Label
        takeover.verifyStepTextOnStepX(currentStep, GlobalsWeb.stepperProgressBarTextBy, LocaleWeb.TakeoverThreeSteps.stepProgressBarText);
        //Verify the Progress Bar
        takeover.verifyProgressBarOnStepX(currentStep, GlobalsWeb.stepperProgressBarIndicatorsBy);
        //Verify Exit Button is present
        takeover.verifyExitButtonOnStepX(currentStep, GlobalsWeb.takeoverExitButtonBy, LocaleWeb.LumpSumPayment.exitButtonText);
        //Verify Primary Button is present
        takeover.verifyPrimaryButtonOnStepX(currentStep,
                GlobalsWeb.takeoverPrimaryButtonBy,
                LocaleWeb.TakeoverThreeSteps.continueButtonText,
                LocaleWeb.LumpSumPayment.step2PrimaryButton,
                LocaleWeb.LumpSumPayment.step3PrimaryButton);
        //Verify Print Button is present
        takeover.verifyPrintOnStepX(currentStep, step3PrintButtonBy);
        //Verify Print Button is present
        takeover.verifyReferenceNumberOnStepX(currentStep, step3ReferenceNumberLabelBy, LocaleWeb.LumpSumPayment.step3ReferenceNumber);
    }

    @Override
    public void verifyUserIsOnTakeoverStepX(int currentStep) throws Exception {
        takeover.verifyStepTextOnStepX(currentStep, GlobalsWeb.stepperProgressBarTextBy, LocaleWeb.TakeoverThreeSteps.stepProgressBarText);
    }

    @Override
    public void clickOnTakeoverPrimaryButton() throws Exception {
        takeover.clickOnPrimaryButton();
    }

    @Override
    public void clickOnTakeoverExitButton() throws Exception {
        takeover.clickOnExitButton();
    }

    @Override
    public void clickOnTakeoverEditButton() throws Exception {
        takeover.clickOnEditButton();
    }

    @Override
    public void verifyConfirmCancellationComponents() throws Exception {
        takeover.verifyConfirmCancellationHeader(
                GlobalsWeb.takeoverConfirmCancellationHeaderBy,
                LocaleWeb.TakeoverThreeSteps.confirmCancellationHeader);
        takeover.verifyConfirmCancellationInstructions(
                GlobalsWeb.takeoverConfirmCancellationInstructionsBy,
                LocaleWeb.TakeoverThreeSteps.confirmCancellationInstructions);
        takeover.verifyConfirmCancellationLeaveButton(
                GlobalsWeb.takeoverConfirmCancellationLeaveButtonBy,
                LocaleWeb.TakeoverThreeSteps.confirmCancellationLeaveButtonText);
        takeover.verifyConfirmCancellationStayButton(
                GlobalsWeb.takeoverConfirmCancellationStayButtonBy,
                LocaleWeb.TakeoverThreeSteps.confirmCancellationStayButtonText);
    }

    @Override
    public void clickOnTakeoverStayButton() throws Exception {
        takeover.clickOnStayButton();
    }

    @Override
    public void clickOnTakeoverLeaveButton() throws Exception {
        takeover.clickOnLeaveButton();
    }

    @Override
    public void verifyTakeoverOpenedOrClosed(boolean checkForOpen) throws Exception {
        if (checkForOpen)
            assertTrue(takeover.isModalOpen(AutomationData.WAIT_TIME_60S), "Takeover has not opened");
        else
            takeover.exitInAnyCase();
    }

    @Override
    public void verifyInitialView() throws Exception {
        assertTrue(
                getDropdownSelectedOptionText(
                        accountToDebit.getFormFieldLocator()).contains(LocaleWeb.LumpSumPayment.accountToDebitDefaultText),
                String.format("Selected value of dropdown by '%s' does not contain expected Text '%s'",
                        accountToDebit.getFormFieldLocator(), LocaleWeb.LumpSumPayment.accountToDebitDefaultText));
    }

    @Override
    public void initiateLumpSumPayment() throws Exception {
        initiateData();
    }

    @Override
    public void verifyFormComponents() throws Exception {
        verifyComponents();
    }

    @Override
    public void userEntersValidDataToForm() throws Exception {
        fillData();
    }

    @Override
    public void verifyDetailsBasedOnDataProvidedByUser() throws Exception {
        verifyDetails();
    }

    @Override
    public void verifyConfirmationDetails() throws Exception {
        verifyConfirmation();
    }

    @Override
    public void verifyRequiredFieldValidation() throws Exception {
        verifyRequiredFields();
    }

    @Override
    public void verifyFormatFieldValidation() throws Exception {
        verifyFormatValidations();
    }

    @Override
    public void verifyFormDataStillPersists() throws Exception {
        verifyFormDataPersistence();
    }

    @Override
    public void verifyPrepaymentOptionsLinkNavigation() throws Exception {
        verifyLinkNavigation(new ByChained(takeover.getModalWindowLocator(), learnMoreAboutPrepaymentLink),
                LocaleWeb.LumpSumPayment.learnMoreAboutPrepaymentLink);
    }

    @Override
    public void verifyPaymentAmountToolTip() throws Exception {
        findElementBy(new ByChained(this.takeover.getModalWindowLocator(), paymentAmountToolTipIconOpenBy)).click();
        verifyElementText(new ByChained(takeover.getModalWindowLocator(), toolTipContentBy), LocaleWeb.LumpSumPayment.paymentAmountToolTip);
        waitForElementToLoadBy(new ByChained(this.takeover.getModalWindowLocator(), paymentAmountToolTipIconCloseBy), AutomationData.WAIT_TIME_5S);
        findElementBy(new ByChained(this.takeover.getModalWindowLocator(), paymentAmountToolTipIconCloseBy)).click();
        assertFalse(
                isElementExistsOnScreenBy(new ByChained(this.takeover.getModalWindowLocator(), paymentAmountToolTipIconCloseBy)),
                "Tool tip must be closed.");
    }

    /**
     * Verify Form Data Still Persists
     * @throws Exception
     */
    private void verifyFormDataPersistence() throws Exception {
        verifyElementText(mortgageAccountBy, lumpSumPaymentTransaction.getLumpSumPaymentData().getMortgageAccount());

        verifyCurrencyInputFormat(
                paymentAmount.getFormFieldLocator(),
                common.getCurrencyFormat(lumpSumPaymentTransaction.getLumpSumPaymentData().getPaymentAmount()));

        assertTrue(getDropdownSelectedOptionText(
                accountToDebit.getFormFieldLocator()).contains(lumpSumPaymentTransaction.getLumpSumPaymentData().getAccountToDebit()),
                String.format("Selected value of dropdown by '%s' does not contain expected Text '%s'",
                        accountToDebit.getFormFieldLocator(), lumpSumPaymentTransaction.getLumpSumPaymentData().getAccountToDebit()));
    }

    /**
     * Verify Required Fields
     *
     * @throws Exception
     */
    private void verifyRequiredFields() throws Exception {
        verifyElementText(paymentAmount.getFieldErrorLabelLocator(),
                LocaleWeb.LumpSumPayment.paymentAmountRequiredFieldError);
        verifyElementText(accountToDebit.getFieldErrorLabelLocator(),
                LocaleWeb.LumpSumPayment.accountToDebitRequiredFieldError);
    }

    /**
     * Verify Format Validations
     *
     * @throws Exception
     */
    private void verifyFormatValidations() throws Exception {
        AmountValidator seriesOfChequesAmountValidator = new AmountValidator.Builder(
                paymentAmount.getFormFieldLocator(),
                paymentAmount.getFieldErrorLabelLocator(),
                minPaymentAmount,
                maxPaymentAmount,
                maxAmountLength)
                .withRequiredValidation(LocaleWeb.LumpSumPayment.paymentAmountRequiredFieldError)
                .withMinimumAmountValidation(LocaleWeb.LumpSumPayment.paymentAmountFormatFieldError)
                .withMaximumAmountValidation(LocaleWeb.LumpSumPayment.paymentAmountFormatFieldLessThanError)
                .withNotAllowedCharsValidation(LocaleWeb.LumpSumPayment.paymentAmountFormatFieldAcceptedFormatError)
                .withValidRangeValidation()
                .build();

        seriesOfChequesAmountValidator.validate();
    }


    /**
     * Verify All Form Components Are Present Based On Payment Type Selected
     *
     * @throws Exception
     */
    private void verifyComponents() throws Exception {
        takeover.verifyContainedText(LocaleWeb.LumpSumPayment.intro1, false);
        takeover.verifyContainedText(LocaleWeb.LumpSumPayment.intro2, false);
        takeover.verifyContainedText(LocaleWeb.LumpSumPayment.intro3, false);
        takeover.verifyContainedText(LocaleWeb.LumpSumPayment.intro4, false);
        takeover.verifyContainedText(LocaleWeb.LumpSumPayment.intro5, false);
        verifyElementText(mortgageAccountBy, LocaleWeb.LumpSumPayment.mortgageAccount);
        verifyElementText(mortgageAccountBy, lumpSumPaymentTransaction.getLumpSumPaymentData().getMortgageAccount());
        takeover.verifyContainedText(LocaleWeb.LumpSumPayment.allFieldsRequired, false);

        isElementExists(paymentAmount.getFormFieldLocator());
        verifyElementText(paymentAmount.getFieldLabelLocator(), LocaleWeb.LumpSumPayment.paymentAmount);
        verifyElementText(paymentAmount.getFieldInfoLocator(), LocaleWeb.LumpSumPayment.paymentAmountInfo);

        isElementExists(accountToDebit.getFormFieldLocator());
        verifyElementText(accountToDebit.getFieldLabelLocator(), LocaleWeb.LumpSumPayment.accountToDebit);

        takeover.verifyContainedText(LocaleWeb.LumpSumPayment.learnMoreAboutPrepaymentLinkText, false);
        takeover.verifyContainedText(LocaleWeb.LumpSumPayment.learnMoreAboutPrepaymentText, false);
    }

    /**
     * Verify Step 3 Confirmation Components Are Present Based On Payment Type Selected
     *
     * @throws Exception
     */
    private void verifyConfirmation() throws Exception {
        takeover.verifyContainedText(LocaleWeb.LumpSumPayment.step3Header, false);
        takeover.verifyContainedText(LocaleWeb.LumpSumPayment.step3SubHeader, false);
        takeover.verifyContainedText(LocaleWeb.LumpSumPayment.step3MortgageAccount, false);
        takeover.verifyContainedText(lumpSumPaymentTransaction.getLumpSumPaymentData().getMortgageAccount(), false);
        takeover.verifyContainedText(LocaleWeb.LumpSumPayment.step3PaymentAmount, false);
        takeover.verifyContainedText(common.getCurrencyFormat(lumpSumPaymentTransaction.getLumpSumPaymentData().getPaymentAmount()), false);
        takeover.verifyContainedText(LocaleWeb.LumpSumPayment.step3AccountToDebit, false);
        takeover.verifyContainedText(lumpSumPaymentTransaction.getLumpSumPaymentData().getAccountToDebit(), false);
    }

    /**
     * Verify Step 2 Details Components Are Present Based On Payment Type Selected
     *
     * @throws Exception
     */
    private void verifyDetails() throws Exception {
        takeover.verifyContainedText(LocaleWeb.LumpSumPayment.step2Header, false);
        takeover.verifyContainedText(LocaleWeb.LumpSumPayment.step2MortgageAccount, false);
        takeover.verifyContainedText(lumpSumPaymentTransaction.getLumpSumPaymentData().getMortgageAccount(), false);
        takeover.verifyContainedText(LocaleWeb.LumpSumPayment.step2PaymentAmount, false);
        takeover.verifyContainedText(common.getCurrencyFormat(lumpSumPaymentTransaction.getLumpSumPaymentData().getPaymentAmount()), false);
        takeover.verifyContainedText(LocaleWeb.LumpSumPayment.step2AccountToDebit, false);
        takeover.verifyContainedText(lumpSumPaymentTransaction.getLumpSumPaymentData().getAccountToDebit(), false);
    }

    /**
     * Fill Data To Form On Step 1
     *
     * @throws Exception
     */
    private void fillData() throws Exception {
        selectDropdownByVisibleText(accountToDebit.getFormFieldLocator(),
                lumpSumPaymentTransaction.getLumpSumPaymentData().getAccountToDebit(), true);
        clearAndSendKeysToCurrencyInput(paymentAmount.getFormFieldLocator(),
                lumpSumPaymentTransaction.getLumpSumPaymentData().getPaymentAmount(), true);
    }

    /**
     * Initiate The Data Transfer Object
     *
     * @throws Exception
     */
    private void initiateData() throws Exception {
        lumpSumPaymentTransaction.setLumpSumPaymentData(new LumpSumPaymentTransaction.LumpSumPaymentData());

        List<WebElement> options = getDorpdownOptions(accountToDebit.getFormFieldLocator());
        if(options.size() < 2)
            throw new Exception("List must have at-least one account to debit.");

        lumpSumPaymentTransaction.getLumpSumPaymentData().setMortgageAccount(AutomationData.getLinkedMortgageAccountToClick());
        lumpSumPaymentTransaction.getLumpSumPaymentData().setPaymentAmount(new BigDecimal(String.format("%s.%s", getRandomNumber(100, 99999999), getRandomNumber(11, 99))));
        lumpSumPaymentTransaction.getLumpSumPaymentData().setAccountToDebit(options.get(getRandomNumber(1, options.size() - 1)).getText());
    }
}
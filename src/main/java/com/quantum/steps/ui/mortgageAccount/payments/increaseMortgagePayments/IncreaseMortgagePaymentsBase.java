package com.quantum.steps.ui.mortgageAccount.payments.increaseMortgagePayments;

import com.quantum.interfaces.IncreaseMortgagePaymentsInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.transactions.IncreaseMortgagePaymentsTransaction;
import com.quantum.steps.ui.globals.freddy.AmountValidator;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.InputLocatorProvider;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.openqa.selenium.By;
import org.openqa.selenium.support.pagefactory.ByChained;

import java.math.BigDecimal;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public abstract class IncreaseMortgagePaymentsBase extends PageObject_Base implements IncreaseMortgagePaymentsInterface {
    private Takeover takeover = new Takeover(GlobalsWeb.takeoverDivBy, 3);

    private static BigDecimal minNewAmount = new BigDecimal("0.01");
    private static BigDecimal maxNewAmount = new BigDecimal("99999999.99");
    private static int maxAmountLength = 20;
    private static int maxPercentageIncrease = 20;
    private static int maxPercentageIncreaseLength = 2;

    // Global Locators Start
    private static By step3PrintButtonBy = By.id("increase-payments-step-3-print-button");
    private static By step3ReferenceNumberLabelBy = By.xpath(".//p[contains(@class,'granite')]");
    // Global Locators End

    private static By bmoLogoBy = By.id("header_logo");
    private static By learnMoreAboutPrepaymentLinkBy = By.xpath(".//fdc-link//a");
    private static By newPaymentAmountToolTipIconOpenBy = By.xpath(".//fdc-icon//span[contains(@class, 'icon') and contains(@class, 'information')]");
    private static By newPaymentAmountToolTipIconCloseBy = By.xpath(".//fdc-icon//span[contains(@class, 'icon') and contains(@class, 'close')]");
    private static By intro1By = By.id("increase-payments-step-1body-text-1");
    private static By intro2By = By.id("increase-payments-step-1info-text-1");
    private static By intro3By = By.id("increase-payments-step-1info-text-2");
    private static String intro4 = "//*[@id='increase-payments-step-1body-text-3' and contains(.,'%s')]";

    private InputLocatorProvider increasePaymentsOption = new InputLocatorProvider("increase-payments-step-1payment-amount",
            InputLocatorProvider.ControlType.RadioGroup,
            this.takeover.getModalWindowLocator());
    private InputLocatorProvider newAmount = new InputLocatorProvider("increase-payments-step-1increase-amount",
            InputLocatorProvider.ControlType.CurrencyInput,
            this.takeover.getModalWindowLocator());
    private InputLocatorProvider percentageIncrease = new InputLocatorProvider("increase-payments-step-1increase-percentage",
            this.takeover.getModalWindowLocator());
    private InputLocatorProvider haveCoBorrower = new InputLocatorProvider("increase-payments-step-1have-co-borrower",
            InputLocatorProvider.ControlType.RadioGroup,
            this.takeover.getModalWindowLocator());
    private InputLocatorProvider haveGuarantor = new InputLocatorProvider("increase-payments-step-1have-guarantor",
            InputLocatorProvider.ControlType.RadioGroup,
            this.takeover.getModalWindowLocator());

    @Override
    public void verifyTakeoverOnStepX(int currentStep) throws Exception {
        //Verify TakeOver Header
        takeover.verifyTakeoverHeader(GlobalsWeb.takeoverHeaderBy, LocaleWeb.IncreaseMortgagePayments.header);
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
        //TODO: Uncomment after fix
        //takeover.verifyExitButtonOnStepX(currentStep, GlobalsWeb.takeoverExitButtonBy, LocaleWeb.IncreaseMortgagePayments.exitButtonText);
        //Verify Primary Button is present
        takeover.verifyPrimaryButtonOnStepX(currentStep,
                GlobalsWeb.takeoverPrimaryButtonBy,
                LocaleWeb.TakeoverThreeSteps.continueButtonText,
                LocaleWeb.IncreaseMortgagePayments.step2PrimaryButton,
                LocaleWeb.IncreaseMortgagePayments.step3PrimaryButton);
        //Verify Print Button is present
        takeover.verifyPrintOnStepX(currentStep, step3PrintButtonBy);
        //Verify Print Button is present
        takeover.verifyReferenceNumberOnStepX(currentStep, step3ReferenceNumberLabelBy, LocaleWeb.IncreaseMortgagePayments.step3ReferenceNumber);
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

    }

    @Override
    public void initiateIncreaseMortgagePayments(String increasePaymentsOption, boolean haveCoBorrower, boolean haveGuarantor) throws Exception {
        initiateData(increasePaymentsOption, haveCoBorrower, haveGuarantor);
        selectFormOptions();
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
        verifyLinkNavigation(new ByChained(takeover.getModalWindowLocator(), learnMoreAboutPrepaymentLinkBy),
                LocaleWeb.LumpSumPayment.learnMoreAboutPrepaymentLink);
    }

    @Override
    public void verifyNewPaymentAmountToolTip() throws Exception {
        findElementBy(new ByChained(this.takeover.getModalWindowLocator(), newPaymentAmountToolTipIconOpenBy)).click();
        takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.newPaymentAmountToolTip, false);
        waitForElementToLoadBy(new ByChained(this.takeover.getModalWindowLocator(), newPaymentAmountToolTipIconCloseBy), AutomationData.WAIT_TIME_5S);
        findElementBy(new ByChained(this.takeover.getModalWindowLocator(), newPaymentAmountToolTipIconCloseBy)).click();
        assertFalse(
                isElementExistsOnScreenBy(new ByChained(this.takeover.getModalWindowLocator(), newPaymentAmountToolTipIconCloseBy)),
                "Tool tip must be closed.");
    }

    private void verifyFormDataPersistence() throws Exception {
        takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.mortgageAccount, false);

        if (increaseMortgagePaymentsTransaction.getIncreaseMortgagePaymentsData().getPaymentsIncreaseOption() == IncreaseMortgagePaymentsTransaction.IncreaseMortgagePaymentsOption.PercentageIncrease) {
            assertTrue(checkCheckboxCheckedStatus(
                    findElementByIndex(increasePaymentsOption.getFormFieldLocator(), 1)),
                    "Percentage increase option must be selected.");

            verifyTextBoxData(
                    percentageIncrease.getFormFieldLocator(),
                    Integer.toString(increaseMortgagePaymentsTransaction.getIncreaseMortgagePaymentsData().getPercentageIncrease()),
                    true);
        }
        else {
            assertTrue(checkCheckboxCheckedStatus(
                    findElementByIndex(increasePaymentsOption.getFormFieldLocator(), 0)),
                    "New amount option must be selected.");

            verifyCurrencyInputFormat(
                    newAmount.getFormFieldLocator(),
                    common.getCurrencyFormat(increaseMortgagePaymentsTransaction.getIncreaseMortgagePaymentsData().getNewAmount()));
        }

        if (increaseMortgagePaymentsTransaction.getIncreaseMortgagePaymentsData().getHaveCoBorrower()) {
            assertTrue(checkCheckboxCheckedStatus(
                    findElementByIndex(haveCoBorrower.getFormFieldLocator(), 0)),
                    "Have Co-Borrower must be selected as Yes.");
        } else {
            assertTrue(checkCheckboxCheckedStatus(
                    findElementByIndex(haveCoBorrower.getFormFieldLocator(), 1)),
                    "Have Co-Borrower must be selected as No.");
        }

        if (increaseMortgagePaymentsTransaction.getIncreaseMortgagePaymentsData().getHaveGuarantor()) {
            assertTrue(checkCheckboxCheckedStatus(
                    findElementByIndex(haveGuarantor.getFormFieldLocator(), 0)),
                    "Have Guarantor must be selected as Yes.");
        } else {
            assertTrue(checkCheckboxCheckedStatus(
                    findElementByIndex(haveGuarantor.getFormFieldLocator(), 1)),
                    "Have Guarantor must be selected as No.");
        }
    }

    /**
     * Verify Required Fields
     *
     * @throws Exception
     */
    private void verifyRequiredFields() throws Exception {
        if (increaseMortgagePaymentsTransaction.getIncreaseMortgagePaymentsData().getPaymentsIncreaseOption() == IncreaseMortgagePaymentsTransaction.IncreaseMortgagePaymentsOption.PercentageIncrease) {
            verifyElementText(percentageIncrease.getFieldErrorLabelLocator(),
                    LocaleWeb.IncreaseMortgagePayments.percentageIncreaseRequiredFieldError);
        }
        else {
            verifyElementText(newAmount.getFieldErrorLabelLocator(),
                    LocaleWeb.IncreaseMortgagePayments.newPaymentAmountRequiredFieldError);
        }

        verifyElementText(haveCoBorrower.getFieldErrorLabelLocator(),
                LocaleWeb.IncreaseMortgagePayments.haveCoBorrowerRequiredFieldError);
        verifyElementText(haveGuarantor.getFieldErrorLabelLocator(),
                LocaleWeb.IncreaseMortgagePayments.haveGuarantorRequiredFieldError);
    }

    /**
     * Verify Format Validations
     *
     * @throws Exception
     */
    private void verifyFormatValidations() throws Exception {
        if (increaseMortgagePaymentsTransaction.getIncreaseMortgagePaymentsData().getPaymentsIncreaseOption() == IncreaseMortgagePaymentsTransaction.IncreaseMortgagePaymentsOption.PercentageIncrease) {
            clearAndSendKeysToTextBox(percentageIncrease.getFormFieldLocator(),
                    "AB", maxPercentageIncreaseLength, true);
            verifyElementText(percentageIncrease.getFieldErrorLabelLocator(),
                    LocaleWeb.IncreaseMortgagePayments.percentageIncreaseFormatFieldError);
            clearAndSendKeysToTextBox(percentageIncrease.getFormFieldLocator(),
                    "50", maxPercentageIncreaseLength, true);
            verifyElementText(percentageIncrease.getFieldErrorLabelLocator(),
                    LocaleWeb.IncreaseMortgagePayments.percentageIncreaseFormatFieldLessThanError);
            clearAndSendKeysToTextBox(percentageIncrease.getFormFieldLocator(),
                    "0", maxPercentageIncreaseLength, true);
            verifyElementText(percentageIncrease.getFieldErrorLabelLocator(),
                    LocaleWeb.IncreaseMortgagePayments.percentageIncreaseFormatFieldAtLeast1Percent);
        }
        else {
            AmountValidator seriesOfChequesAmountValidator = new AmountValidator.Builder(
                    newAmount.getFormFieldLocator(),
                    newAmount.getFieldErrorLabelLocator(),
                    minNewAmount,
                    maxNewAmount,
                    maxAmountLength)
                    .withRequiredValidation(LocaleWeb.IncreaseMortgagePayments.newPaymentAmountRequiredFieldError)
                    .withMinimumAmountValidation(LocaleWeb.IncreaseMortgagePayments.newPaymentAmountFormatFieldError)
                    .withMaximumAmountValidation(LocaleWeb.IncreaseMortgagePayments.newPaymentAmountFormatFieldLessThanError)
                    .withNotAllowedCharsValidation(LocaleWeb.IncreaseMortgagePayments.newPaymentAmountFormatFieldAcceptedFormatError)
                    .withValidRangeValidation()
                    .build();

            seriesOfChequesAmountValidator.validate();
        }
    }

    /**
     * Verify All Form Components Are Present Based On Payment Type Selected
     *
     * @throws Exception
     */
    private void verifyComponents() throws Exception {
        verifyElementText(intro1By, LocaleWeb.IncreaseMortgagePayments.intro1);
        verifyElementText(intro2By, LocaleWeb.IncreaseMortgagePayments.intro2);
        verifyElementText(intro3By, LocaleWeb.IncreaseMortgagePayments.intro3);
        takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.help1, false);
        takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.help2, false);
        takeover.getElementFromModal(By.xpath(String.format(intro4,LocaleWeb.IncreaseMortgagePayments.help3)));
        takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.mortgageAccount, false);
        takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.increasePaymentsOptionTitle, false);
        takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.increasePaymentsOptionAmount, false);
        takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.increasePaymentsOptionPercentage, false);

        if (increaseMortgagePaymentsTransaction.getIncreaseMortgagePaymentsData().getPaymentsIncreaseOption() == IncreaseMortgagePaymentsTransaction.IncreaseMortgagePaymentsOption.PercentageIncrease) {
            isElementExists(percentageIncrease.getFormFieldLocator());
            verifyElementText(percentageIncrease.getFieldLabelLocator(), LocaleWeb.IncreaseMortgagePayments.percentageIncrease);
            verifyElementText(percentageIncrease.getFieldInfoLocator(), LocaleWeb.IncreaseMortgagePayments.percentageIncreaseInfo);
        }
        else {
            isElementExists(newAmount.getFormFieldLocator());
            verifyElementText(newAmount.getFieldLabelLocator(), LocaleWeb.IncreaseMortgagePayments.newPaymentAmount);
            verifyElementText(newAmount.getFieldInfoLocator(), LocaleWeb.IncreaseMortgagePayments.newPaymentAmountInfo);
        }

        takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.haveCoBorrower, false);
        takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.haveCoBorrowerYes, false);
        takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.haveCoBorrowerNo, false);
        findElementByIndex(haveCoBorrower.getFormFieldInteractiveElementLocator(), 0);
        findElementByIndex(haveCoBorrower.getFormFieldInteractiveElementLocator(), 1);

        takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.haveGuarantor, false);
        takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.haveGuarantorYes, false);
        takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.haveGuarantorNo, false);
        findElementByIndex(haveGuarantor.getFormFieldInteractiveElementLocator(), 0);
        findElementByIndex(haveGuarantor.getFormFieldInteractiveElementLocator(), 1);
    }

    /**
     * Verify Step 3 Confirmation Components Are Present Based On Payment Type Selected
     *
     * @throws Exception
     */
    private void verifyConfirmation() throws Exception {
        takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.step3Header, false);
        takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.step3SubHeader, false);
        takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.step3MortgageAccount, false);
        takeover.getElementByInnerText(increaseMortgagePaymentsTransaction.getIncreaseMortgagePaymentsData().getMortgageAccount(), false);

        if (increaseMortgagePaymentsTransaction.getIncreaseMortgagePaymentsData().getPaymentsIncreaseOption() == IncreaseMortgagePaymentsTransaction.IncreaseMortgagePaymentsOption.PercentageIncrease) {
            takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.step2PercentageIncrease, false);
            takeover.getElementByInnerText(Integer.toString(increaseMortgagePaymentsTransaction.getIncreaseMortgagePaymentsData().getPercentageIncrease()), false);
        }
        else {
            takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.step3NewPaymentAmount, false);
            takeover.getElementByInnerText(common.getCurrencyFormat(increaseMortgagePaymentsTransaction.getIncreaseMortgagePaymentsData().getNewAmount()), false);
        }

        takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.step3CoBorrower, false);
        if(increaseMortgagePaymentsTransaction.getIncreaseMortgagePaymentsData().getHaveCoBorrower())
            takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.haveCoBorrowerYes, false);
        else
            takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.haveCoBorrowerNo, false);

        takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.step3Guarantor, false);
        if(increaseMortgagePaymentsTransaction.getIncreaseMortgagePaymentsData().getHaveGuarantor())
            takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.haveGuarantorYes, false);
        else
            takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.haveGuarantorNo, false);
    }

    /**
     * Verify Step 2 Details Components Are Present Based On Payment Type Selected
     *
     * @throws Exception
     */
    private void verifyDetails() throws Exception {
        takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.step2Header, false);
        takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.step2MortgageAccount, false);
        takeover.getElementByInnerText(increaseMortgagePaymentsTransaction.getIncreaseMortgagePaymentsData().getMortgageAccount(), false);

        if (increaseMortgagePaymentsTransaction.getIncreaseMortgagePaymentsData().getPaymentsIncreaseOption() == IncreaseMortgagePaymentsTransaction.IncreaseMortgagePaymentsOption.PercentageIncrease) {
            takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.step2PercentageIncrease, false);
            takeover.getElementByInnerText(Integer.toString(increaseMortgagePaymentsTransaction.getIncreaseMortgagePaymentsData().getPercentageIncrease()), false);
        }
        else {
            takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.step2NewPaymentAmount, false);
            takeover.getElementByInnerText(common.getCurrencyFormat(increaseMortgagePaymentsTransaction.getIncreaseMortgagePaymentsData().getNewAmount()), false);
        }

        takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.step2CoBorrower, false);
        if(increaseMortgagePaymentsTransaction.getIncreaseMortgagePaymentsData().getHaveCoBorrower())
            takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.haveCoBorrowerYes, false);
        else
            takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.haveCoBorrowerNo, false);

        takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.step2Guarantor, false);
        if(increaseMortgagePaymentsTransaction.getIncreaseMortgagePaymentsData().getHaveGuarantor())
            takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.haveGuarantorYes, false);
        else
            takeover.getElementByInnerText(LocaleWeb.IncreaseMortgagePayments.haveGuarantorNo, false);
    }

    /**
     * Fill Data To Form On Step 1 Based On Payment Type Selected
     *
     * @throws Exception
     */
    private void fillData() throws Exception {
        if (increaseMortgagePaymentsTransaction.getIncreaseMortgagePaymentsData().getPaymentsIncreaseOption() == IncreaseMortgagePaymentsTransaction.IncreaseMortgagePaymentsOption.PercentageIncrease)
            clearAndSendKeysToTextBox(percentageIncrease.getFormFieldLocator(),
                    Integer.toString(increaseMortgagePaymentsTransaction.getIncreaseMortgagePaymentsData().getPercentageIncrease()), maxPercentageIncreaseLength, true);
        else
            clearAndSendKeysToCurrencyInput(newAmount.getFormFieldLocator(),
                    increaseMortgagePaymentsTransaction.getIncreaseMortgagePaymentsData().getNewAmount(), true);

        if (increaseMortgagePaymentsTransaction.getIncreaseMortgagePaymentsData().getHaveCoBorrower())
            common.scrollAndClickElement(findElementByIndex(haveCoBorrower.getFormFieldInteractiveElementLocator(), 0));
        else
            common.scrollAndClickElement(findElementByIndex(haveCoBorrower.getFormFieldInteractiveElementLocator(), 1));

        if (increaseMortgagePaymentsTransaction.getIncreaseMortgagePaymentsData().getHaveGuarantor())
            common.scrollAndClickElement(findElementByIndex(haveGuarantor.getFormFieldInteractiveElementLocator(), 0));
        else
            common.scrollAndClickElement(findElementByIndex(haveGuarantor.getFormFieldInteractiveElementLocator(), 1));
    }

    /**
     * Initiate The Data Transfer Object
     *
     * @throws Exception
     */
    private void initiateData(String increasePaymentsOption, boolean haveCoBorrower, boolean haveGuarantor) throws Exception {
        increaseMortgagePaymentsTransaction.setIncreaseMortgagePaymentsData(new IncreaseMortgagePaymentsTransaction.IncreaseMortgagePaymentsData(increasePaymentsOption));

        increaseMortgagePaymentsTransaction.getIncreaseMortgagePaymentsData().setMortgageAccount(AutomationData.getLinkedMortgageAccountToClick());
        if (increaseMortgagePaymentsTransaction.getIncreaseMortgagePaymentsData().getPaymentsIncreaseOption() == IncreaseMortgagePaymentsTransaction.IncreaseMortgagePaymentsOption.PercentageIncrease)
            increaseMortgagePaymentsTransaction.getIncreaseMortgagePaymentsData().setPercentageIncrease(getRandomNumber(1, 20));
        else
            increaseMortgagePaymentsTransaction.getIncreaseMortgagePaymentsData().setNewAmount(new BigDecimal(String.format("%s.%s", getRandomNumber(100, 99999999), getRandomNumber(11, 99))));
        increaseMortgagePaymentsTransaction.getIncreaseMortgagePaymentsData().setHaveCoBorrower(haveCoBorrower);
        increaseMortgagePaymentsTransaction.getIncreaseMortgagePaymentsData().setHaveGuarantor(haveGuarantor);
    }

    /**
     * Select Form Options
     *
     * @throws Exception
     */
    private void selectFormOptions() throws Exception {
        if (increaseMortgagePaymentsTransaction.getIncreaseMortgagePaymentsData().getPaymentsIncreaseOption() == IncreaseMortgagePaymentsTransaction.IncreaseMortgagePaymentsOption.PercentageIncrease) {
            common.scrollAndClickElement(findElementByIndex(increasePaymentsOption.getFormFieldInteractiveElementLocator(), 0));
            common.scrollAndClickElement(findElementByIndex(increasePaymentsOption.getFormFieldInteractiveElementLocator(), 1));
        }
        else {
            common.scrollAndClickElement(findElementByIndex(increasePaymentsOption.getFormFieldInteractiveElementLocator(), 1));
            common.scrollAndClickElement(findElementByIndex(increasePaymentsOption.getFormFieldInteractiveElementLocator(), 0));
        }
    }
}
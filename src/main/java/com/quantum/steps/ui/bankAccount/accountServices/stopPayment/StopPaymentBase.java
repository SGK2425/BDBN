package com.quantum.steps.ui.bankAccount.accountServices.stopPayment;

import com.quantum.interfaces.StopPaymentInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.transactions.StopPaymentTransaction;
import com.quantum.steps.ui.globals.freddy.*;
import org.apache.commons.lang.StringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.TimeZone;
import java.util.regex.Pattern;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public abstract class StopPaymentBase extends PageObject_Base implements StopPaymentInterface {
    private static final String stopPaymentTakeoverByPath = "//app-stop-payment//app-inline-takeover//div[contains(@class,'inline-takeover')]";
    private static final By stopPaymentTakeoverBy = By.xpath(stopPaymentTakeoverByPath);
    private Takeover takeover = new Takeover(stopPaymentTakeoverBy, 3);

    private static final Pattern patternPayeeName = Pattern.compile("^[a-zA-ZÀ-ÿ0-9-,'/. ]+$");
    private static final String[] listNotAllowedFrenchCharacters = {"Œ", "œ", "Ÿ", "ÿ"};

    private static final BigDecimal minChequeAmount = new BigDecimal("0.01");
    private static final BigDecimal maxChequeAmount = new BigDecimal("99999999.99");
    private static final int chequeNumberLength = 3;
    private static final int maxPayeeNameLength = 45;
    private static final int maxNoOfPaymentsLength = 3;
    private static final int maxAmountLength = 20;

    // Global Locators Start

    private static final InputLocatorProvider paymentType =
            new InputLocatorProvider("stop-payment-step-1-radio-button-single-cheque",
                    InputLocatorProvider.ControlType.RadioGroup,
                    stopPaymentTakeoverBy);

    private static final By associatedFeeCardBy = By.xpath(String.format("%s//*[contains(@class, 'stop-payment__fee-card')]", stopPaymentTakeoverByPath));
    private static final By paymentDetailsCardBy = By.xpath(String.format("%s//*[contains(@class, 'fdc-title2 bold mb-16p')]/..", stopPaymentTakeoverByPath));
    private static final By infoBarBy = By.xpath(String.format("%s//*[contains(@id,'stopPayment-info-bar')]", stopPaymentTakeoverByPath));

    private static final By step2InfoBarBy = By.xpath(String.format("%s//*[contains(@class, 'info-bar--fill')]", stopPaymentTakeoverByPath));

    private static final String step2AmountDynamicLocator =
            String.format("(%s//*[contains(@class, 'verify-stop-cheque__formGroupItem--text-bold')])", stopPaymentTakeoverByPath) + "[%s]";

    private static final By step3PrintButtonBy = By.xpath(String.format("%s//*[contains(@id,'takeover-print-button')]", stopPaymentTakeoverByPath));
    private static final By step3ReferenceNumberLabelBy = By.xpath(String.format("%s//*[contains(@id,'stop-payment-success-reference')]", stopPaymentTakeoverByPath));
    private static final By step3AmountBy = By.xpath(String.format("%s//*[contains(@id,'stop-payment-success-amount')]", stopPaymentTakeoverByPath));

    // Global Locators End

    // Single Cheque Start

    private static final InputLocatorProvider singleChequeStep1ChequeNumber = new InputLocatorProvider("stopPayment-cheque-number", stopPaymentTakeoverBy);
    private static final InputLocatorProvider singleChequeStep1ChequeDate = new InputLocatorProvider("stopPayment-datepicker-single-cheque-date",
            InputLocatorProvider.ControlType.DatePicker,
            stopPaymentTakeoverBy);
    private static final InputLocatorProvider singleChequeStep1PayeeName = new InputLocatorProvider("stopPayment-payee-name", stopPaymentTakeoverBy);
    private static final InputLocatorProvider singleChequeStep1Amount = new InputLocatorProvider("stopPayment-input-amount",
            InputLocatorProvider.ControlType.CurrencyInput,
            stopPaymentTakeoverBy);

    // Single Cheque End

    // Series Of Cheques Start

    private static final By seriesOfChequesStep1FromLabelBy = By.xpath(
            String.format("%s//*[contains(@class, 'stop-payment__form')]//*[contains(text(), \"%s\")]",
                    stopPaymentTakeoverByPath,
                    LocaleWeb.StopPayment.SeriesOfCheques.chequeNumberFrom));
    private static final By seriesOfChequesStep1ToLabelBy = By.xpath(
            String.format("%s//*[contains(@class, 'stop-payment__form')]//*[contains(text(), \"%s\")]",
                    stopPaymentTakeoverByPath,
                    LocaleWeb.StopPayment.SeriesOfCheques.chequeNumberTo));

    private static final InputLocatorProvider seriesOfChequesStep1FirstChequeNumber = new InputLocatorProvider("stopPayment-cheque-from-number", stopPaymentTakeoverBy);
    private static final InputLocatorProvider seriesOfChequesStep1LastChequeNumber = new InputLocatorProvider("stopPayment-cheque-to-number", stopPaymentTakeoverBy);
    private static final InputLocatorProvider seriesOfChequesStep1PayeeName = new InputLocatorProvider("stopPayment-payee-name", stopPaymentTakeoverBy);
    private static final InputLocatorProvider seriesOfChequesStep1Amount = new InputLocatorProvider("stopPayment-input-amount",
            InputLocatorProvider.ControlType.CurrencyInput,
            stopPaymentTakeoverBy);

    // Series Of Cheques End

    // Pre Authorized Debit Start

    private static final InputLocatorProvider preAuthorizedDebitStep1PaymentDate = new InputLocatorProvider("stop-payment-step-1-datepicker-payment-date",
            InputLocatorProvider.ControlType.DatePicker,
            stopPaymentTakeoverBy);
    private static final InputLocatorProvider preAuthorizedDebitStep1PayeeName = new InputLocatorProvider("stopPayment-payee-name", stopPaymentTakeoverBy);
    private static final InputLocatorProvider preAuthorizedDebitStep1Amount = new InputLocatorProvider("stopPayment-input-amount",
            InputLocatorProvider.ControlType.CurrencyInput,
            stopPaymentTakeoverBy);
    private static final InputLocatorProvider preAuthorizedDebitStep1Frequency = new InputLocatorProvider("frequency",
            InputLocatorProvider.ControlType.Dropdown,
            stopPaymentTakeoverBy);
    private static final InputLocatorProvider preAuthorizedDebitStep1NoOfPayments = new InputLocatorProvider("stopPayment-number-of-payments", stopPaymentTakeoverBy);

    // Pre Authorized Debit End

    @Override
    public void verifyTakeoverOnStepX(int currentStep) throws Exception {
        //Verify TakeOver Header
        takeover.verifyTakeoverHeader(GlobalsWeb.takeoverHeaderBy, LocaleWeb.StopPayment.header);
        //Verify Stepper Label
        takeover.verifyStepLabelOnStepX(currentStep,
                GlobalsWeb.stepperTitleBy,
                new String[]{
                        LocaleWeb.TakeoverThreeSteps.stepOneProgressBarTitle,
                        LocaleWeb.StopPayment.step2ProgressBarTitle,
                        LocaleWeb.TakeoverThreeSteps.stepThreeProgressBarTitle
                });
        //Verify Stepper's Label
        takeover.verifyStepTextOnStepX(currentStep, GlobalsWeb.stepperProgressBarTextBy, LocaleWeb.TakeoverThreeSteps.stepProgressBarText);
        //Verify the Progress Bar
        takeover.verifyProgressBarOnStepX(currentStep, GlobalsWeb.stepperProgressBarIndicatorsBy);
        //Verify Exit Button is present
        takeover.verifyExitButtonOnStepX(currentStep, GlobalsWeb.takeoverExitButtonBy, LocaleWeb.BankAccountServicesHubPage.exitButtonText);
        //Verify Primary Button is present
        takeover.verifyPrimaryButtonOnStepX(currentStep,
                GlobalsWeb.takeoverPrimaryButtonBy,
                LocaleWeb.StopPayment.step1Confirm,
                LocaleWeb.StopPayment.step2Confirm,
                LocaleWeb.StopPayment.step3Confirm);
        //Verify Print Button is present
        takeover.verifyPrintOnStepX(currentStep, step3PrintButtonBy);
        //Verify Print Button is present
        takeover.verifyReferenceNumberOnStepX(currentStep, step3ReferenceNumberLabelBy, LocaleWeb.StopPayment.referenceNumberText);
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
        if (checkForOpen) {
            waitForElementToPresentAndDisplayed(stopPaymentTakeoverBy, AutomationData.WAIT_TIME_20S);
            assertTrue(takeover.isModalOpen(AutomationData.WAIT_TIME_60S), "Takeover has not opened");
        } else
            takeover.exitInAnyCase();
    }

    @Override
    public void verifyInitialView() throws Exception {
        assertTrue(checkCheckboxCheckedStatus(findElementByIndex(paymentType.getFormFieldLocator(),
                0)),
                "The single cheque option must be selected by default.");
    }

    @Override
    public void initiateStopPayment(String paymentType) throws Exception {
        initiateData(paymentType);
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
    public void verifyCheckNumberFromAndToRange() throws Exception {
        verifyCheckNumberFromAndToValidation();
    }

    @Override
    public void verifyFormatFieldValidation(
            String[] chequeNumberVerificationData,
            String[] payeeNameVerificationData,
            int[] frequencyVerificationData,
            String[] noOfPaymentsVerificationData
    ) throws Exception {
        verifyFormatValidations(
                chequeNumberVerificationData,
                payeeNameVerificationData,
                frequencyVerificationData,
                noOfPaymentsVerificationData);
    }

    @Override
    public void verifyFormDataStillPersists() throws Exception {
        verifyFormDataPersistence();
    }

    /**
     * Verify Check Number From And To Validation
     *
     * @throws Exception Exception
     */
    private void verifyCheckNumberFromAndToValidation() throws Exception {
        clearAndSendKeysToTextBox(
                seriesOfChequesStep1FirstChequeNumber.getFormFieldLocator(),
                "099", chequeNumberLength, true);

        clearAndSendKeysToTextBox(
                seriesOfChequesStep1LastChequeNumber.getFormFieldLocator(),
                "010", chequeNumberLength, true);

        takeover.clickOnPrimaryButton();

        takeover.getElementByInnerText(LocaleWeb.StopPayment.SeriesOfCheques.bannerErrorTitle, false);
        takeover.getElementByInnerText(LocaleWeb.StopPayment.SeriesOfCheques.bannerErrorDescription, false);
    }

    private void verifyFormDataPersistence() throws Exception {
        switch (stopPaymentTransaction.getStopPaymentData().getPaymentType()) {
            case SingleCheque:
                if (!StringUtils.isEmpty(stopPaymentTransaction.getStopPaymentData().getSingleCheque().getNumber()))
                    verifyTextBoxData(singleChequeStep1ChequeNumber.getFormFieldLocator(),
                            stopPaymentTransaction.getStopPaymentData().getSingleCheque().getNumber(), true);
                if (stopPaymentTransaction.getStopPaymentData().getSingleCheque().getDate() != null)
                    verifyTextBoxData(
                            singleChequeStep1ChequeDate.getFormFieldLocator(),
                            common.getFullDateFormat(common.getDate(stopPaymentTransaction.getStopPaymentData().getSingleCheque().getDate())),
                            true);
                verifyTextBoxData(singleChequeStep1PayeeName.getFormFieldLocator(),
                        stopPaymentTransaction.getStopPaymentData().getSingleCheque().getPayeeName(), true);
                verifyCurrencyInputFormat(
                        singleChequeStep1Amount.getFormFieldLocator(),
                        common.getCurrencyFormat(stopPaymentTransaction.getStopPaymentData().getSingleCheque().getAmount()));
                break;
            case SeriesOfCheques:
                verifyTextBoxData(seriesOfChequesStep1FirstChequeNumber.getFormFieldLocator(),
                        stopPaymentTransaction.getStopPaymentData().getSeriesOfCheques().getFirstChequeNumber(), true);
                verifyTextBoxData(seriesOfChequesStep1LastChequeNumber.getFormFieldLocator(),
                        stopPaymentTransaction.getStopPaymentData().getSeriesOfCheques().getLastChequeNumber(), true);
                if (!StringUtils.isEmpty(stopPaymentTransaction.getStopPaymentData().getSeriesOfCheques().getPayeeName()))
                    verifyTextBoxData(seriesOfChequesStep1PayeeName.getFormFieldLocator(),
                            stopPaymentTransaction.getStopPaymentData().getSeriesOfCheques().getPayeeName(), true);
                if (stopPaymentTransaction.getStopPaymentData().getSeriesOfCheques().getAmount() != null)
                    verifyCurrencyInputFormat(
                            seriesOfChequesStep1Amount.getFormFieldLocator(),
                            common.getCurrencyFormat(stopPaymentTransaction.getStopPaymentData().getSeriesOfCheques().getAmount()));
                break;
            case PreAuthorizedDebit:
                verifyTextBoxData(
                        preAuthorizedDebitStep1PaymentDate.getFormFieldLocator(),
                        common.getFullDateFormat(common.getDate(stopPaymentTransaction.getStopPaymentData().getPreAuthorizedDebit().getPaymentDate())),
                        true);
                verifyTextBoxData(preAuthorizedDebitStep1PayeeName.getFormFieldLocator(),
                        stopPaymentTransaction.getStopPaymentData().getPreAuthorizedDebit().getPayeeName(), true);
                verifyCurrencyInputFormat(
                        preAuthorizedDebitStep1Amount.getFormFieldLocator(),
                        common.getCurrencyFormat(stopPaymentTransaction.getStopPaymentData().getPreAuthorizedDebit().getAmount()));

                String actualText = (new Select(findElementBy(preAuthorizedDebitStep1Frequency.getFormFieldLocator())))
                        .getFirstSelectedOption().getText();
                assertTrue(actualText.contains(stopPaymentTransaction.getStopPaymentData().getPreAuthorizedDebit().getFrequency().trim()),
                        String.format("Actual Text '%s' does not contain expected Text '%s'", actualText,
                                stopPaymentTransaction.getStopPaymentData().getPreAuthorizedDebit().getFrequency()));

                verifyTextBoxData(preAuthorizedDebitStep1NoOfPayments.getFormFieldLocator(),
                        stopPaymentTransaction.getStopPaymentData().getPreAuthorizedDebit().getNumberOfPayments(), true);
                break;
            default:
                throw new Exception("The payment type is expected.");
        }
    }

    /**
     * Verify Required Fields
     *
     * @throws Exception Exception
     */
    private void verifyRequiredFields() throws Exception {
        switch (stopPaymentTransaction.getStopPaymentData().getPaymentType()) {
            case SingleCheque:
                verifyElementText(singleChequeStep1PayeeName.getFieldErrorLabelLocator(),
                        LocaleWeb.StopPayment.SingleCheque.payeeNameRequiredFieldError);
                verifyElementText(singleChequeStep1Amount.getFieldErrorLabelLocator(),
                        LocaleWeb.StopPayment.SingleCheque.chequeAmountRequiredFieldError);
                break;
            case SeriesOfCheques:
                verifyElementText(seriesOfChequesStep1FirstChequeNumber.getFieldErrorLabelLocator(),
                        LocaleWeb.StopPayment.SeriesOfCheques.chequeNumberFirstRequiredFieldError);
                verifyElementText(seriesOfChequesStep1LastChequeNumber.getFieldErrorLabelLocator(),
                        LocaleWeb.StopPayment.SeriesOfCheques.chequeNumberLastRequiredFieldError);
                break;
            case PreAuthorizedDebit:
                verifyElementText(preAuthorizedDebitStep1PaymentDate.getFieldErrorLabelLocator(),
                        LocaleWeb.StopPayment.PreAuthorizedDebit.paymentDateRequiredFieldError);
                verifyElementText(preAuthorizedDebitStep1PayeeName.getFieldErrorLabelLocator(),
                        LocaleWeb.StopPayment.PreAuthorizedDebit.payeeNameRequiredFieldError);
                verifyElementText(preAuthorizedDebitStep1Amount.getFieldErrorLabelLocator(),
                        LocaleWeb.StopPayment.PreAuthorizedDebit.paymentAmountRequiredFieldError);
                verifyElementText(preAuthorizedDebitStep1Frequency.getFieldErrorLabelLocator(),
                        LocaleWeb.StopPayment.PreAuthorizedDebit.frequencyRequiredFieldError);
                verifyElementText(preAuthorizedDebitStep1NoOfPayments.getFieldErrorLabelLocator(),
                        LocaleWeb.StopPayment.PreAuthorizedDebit.numberOfPaymentsRequiredFieldError);
                break;
            default:
                throw new Exception("The payment type is expected.");
        }
    }

    /**
     * Verify Format Validations
     *
     * @param chequeNumberVerificationData Cheque Number Verification Data
     * @param payeeNameVerificationData Payee Name Verification Data
     * @param frequencyVerificationData Frequency Verification Data
     * @param noOfPaymentsVerificationData No Of Payments Verification Data
     * @throws Exception Exception
     */
    private void verifyFormatValidations(
            String[] chequeNumberVerificationData,
            String[] payeeNameVerificationData,
            int[] frequencyVerificationData,
            String[] noOfPaymentsVerificationData

    ) throws Exception {
        switch (stopPaymentTransaction.getStopPaymentData().getPaymentType()) {
            case SingleCheque:
                verifySingleChequeValidations(
                        chequeNumberVerificationData,
                        payeeNameVerificationData
                );
                break;
            case SeriesOfCheques:
                verifySeriesOfChequesValidations(
                        chequeNumberVerificationData,
                        chequeNumberVerificationData,
                        payeeNameVerificationData
                );
                break;
            case PreAuthorizedDebit:
                verifyPreAuthorizedDebitValidations(
                        payeeNameVerificationData,
                        frequencyVerificationData,
                        noOfPaymentsVerificationData
                );
                break;
            default:
                throw new Exception("The payment type is expected.");
        }
    }

    /**
     * Verify Single Cheque Validations
     * @param chequeNumberVerificationData Cheque Number Verification Data
     * @param payeeNameVerificationData Payee Name Verification Data
     * @throws Exception Exception
     */
    private void verifySingleChequeValidations(
            String[] chequeNumberVerificationData,
            String[] payeeNameVerificationData
    ) throws Exception {

        // Validate Cheque Number
        for (String chequeNumber : chequeNumberVerificationData) {
            validateChequeNumber(chequeNumber, singleChequeStep1ChequeNumber.getFormFieldLocator(),
                    singleChequeStep1ChequeNumber.getFieldErrorLabelLocator(), chequeNumberLength,
                    "",
                    LocaleWeb.StopPayment.SingleCheque.chequeNumberFormatFieldError,
                    false);
        }

        // Validate Cheque Date
        validateDateField(singleChequeStep1ChequeDate,
                LocaleWeb.StopPayment.SingleCheque.chequeDateFormatFieldError);

        // Validate Payee Name
        for (String payeeName : payeeNameVerificationData) {
            validateTextField(payeeName, singleChequeStep1PayeeName.getFormFieldLocator(),
                    singleChequeStep1PayeeName.getFieldErrorLabelLocator(), maxPayeeNameLength,
                    LocaleWeb.StopPayment.SingleCheque.payeeNameRequiredFieldError,
                    LocaleWeb.StopPayment.SingleCheque.payeeNameFormatFieldError,
                    LocaleWeb.StopPayment.SingleCheque.payeeNameFormatFieldErrorFrenchCharacter,
                    patternPayeeName, true);
        }

        AmountValidator singleChequeStepAmountValidator = new AmountValidator.Builder(
                singleChequeStep1Amount.getFormFieldLocator(),
                singleChequeStep1Amount.getFieldErrorLabelLocator(),
                minChequeAmount,
                maxChequeAmount,
                maxAmountLength)
                .withRequiredValidation(LocaleWeb.StopPayment.SingleCheque.chequeAmountRequiredFieldError)
                .withMinimumAmountValidation(LocaleWeb.StopPayment.SingleCheque.chequeAmountFormatFieldError)
                .withMaximumAmountValidation(LocaleWeb.StopPayment.SingleCheque.chequeAmountFormatFieldLessThanError)
                .withNotAllowedCharsValidation(LocaleWeb.StopPayment.SingleCheque.chequeAmountFormatFieldAcceptedFormatError)
                .withValidRangeValidation()
                .build();

        singleChequeStepAmountValidator.validate();
    }

    /**
     * Verify Series Of Cheques Validations
     *
     * @param fromChequeNumberVerificationData From Cheque Number Verification Data
     * @param toChequeNumberVerificationData To Cheque Number Verification Data
     * @param payeeNameVerificationData Payee Name Verification Data
     * @throws Exception Exception
     */
    private void verifySeriesOfChequesValidations(
            String[] fromChequeNumberVerificationData,
            String[] toChequeNumberVerificationData,
            String[] payeeNameVerificationData
    ) throws Exception {
        // Validate From Cheque Number
        for (String chequeNumber : fromChequeNumberVerificationData) {
            validateChequeNumber(chequeNumber, seriesOfChequesStep1FirstChequeNumber.getFormFieldLocator(),
                    seriesOfChequesStep1FirstChequeNumber.getFieldErrorLabelLocator(), chequeNumberLength,
                    LocaleWeb.StopPayment.SeriesOfCheques.chequeNumberFirstRequiredFieldError,
                    LocaleWeb.StopPayment.SeriesOfCheques.chequeNumberFirstFormatFieldError,
                    true);
        }

        // Validate To Cheque Number
        for (String chequeNumber : toChequeNumberVerificationData) {
            validateChequeNumber(chequeNumber, seriesOfChequesStep1LastChequeNumber.getFormFieldLocator(),
                    seriesOfChequesStep1LastChequeNumber.getFieldErrorLabelLocator(), chequeNumberLength,
                    LocaleWeb.StopPayment.SeriesOfCheques.chequeNumberLastRequiredFieldError,
                    LocaleWeb.StopPayment.SeriesOfCheques.chequeNumberLastFormatFieldError,
                    true);
        }

        // Validate Payee Name
        for (String payeeName : payeeNameVerificationData) {
            validateTextField(payeeName, seriesOfChequesStep1PayeeName.getFormFieldLocator(),
                    seriesOfChequesStep1PayeeName.getFieldErrorLabelLocator(), maxPayeeNameLength,
                    "",
                    LocaleWeb.StopPayment.SeriesOfCheques.payeeNameFormatFieldError,
                    LocaleWeb.StopPayment.SeriesOfCheques.payeeNameFormatFieldErrorFrenchCharacter,
                    patternPayeeName, false);
        }

        AmountValidator seriesOfChequesAmountValidator = new AmountValidator.Builder(
                seriesOfChequesStep1Amount.getFormFieldLocator(),
                seriesOfChequesStep1Amount.getFieldErrorLabelLocator(),
                minChequeAmount,
                maxChequeAmount,
                maxAmountLength)
                .withMinimumAmountValidation(LocaleWeb.StopPayment.SeriesOfCheques.chequeAmountFormatFieldError)
                .withMaximumAmountValidation(LocaleWeb.StopPayment.SeriesOfCheques.chequeAmountFormatFieldLessThanError)
                .withNotAllowedCharsValidation(LocaleWeb.StopPayment.SeriesOfCheques.chequeAmountFormatFieldAcceptedFormatError)
                .withValidRangeValidation()
                .build();

        seriesOfChequesAmountValidator.validate();
    }

    /**
     * Verify Pre Authorized Debit Validations
     *
     * @param payeeNameVerificationData Payee Name Verification Data
     * @param frequencyVerificationData Frequency Verification Data
     * @param noOfPaymentsVerificationData No Of Payments Verification Data
     * @throws Exception Exception
     */
    private void verifyPreAuthorizedDebitValidations(
            String[] payeeNameVerificationData,
            int[] frequencyVerificationData,
            String[] noOfPaymentsVerificationData
    ) throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);

        // Validate Past Date Range
        Calendar calendarPastDate = Calendar.getInstance();
        calendarPastDate.add(calendarPastDate.YEAR, -2);
        clearAndSendKeysToTextBox(preAuthorizedDebitStep1PaymentDate.getFormFieldLocator(),
                common.getDateString(calendarPastDate.getTime()), 12);
        verifyElementText(preAuthorizedDebitStep1PaymentDate.getFieldErrorLabelLocator(),
                LocaleWeb.StopPayment.PreAuthorizedDebit.paymentDateFormatFieldErrorPastYears);

        // Validate Future Date Range
        Calendar calendarFutureDate = Calendar.getInstance();
        calendarFutureDate.add(calendarFutureDate.YEAR, 6);
        clearAndSendKeysToTextBox(preAuthorizedDebitStep1PaymentDate.getFormFieldLocator(),
                common.getDateString(calendarFutureDate.getTime()), 12);
        verifyElementText(preAuthorizedDebitStep1PaymentDate.getFieldErrorLabelLocator(),
                LocaleWeb.StopPayment.PreAuthorizedDebit.paymentDateFormatFieldErrorMoreThan5Years);

        // Validate Cheque Date
        validateDateField(preAuthorizedDebitStep1PaymentDate,
                LocaleWeb.StopPayment.PreAuthorizedDebit.paymentDateFormatFieldError);

        // Validate Payee Name
        for (String payeeName : payeeNameVerificationData) {
            validateTextField(payeeName, preAuthorizedDebitStep1PayeeName.getFormFieldLocator(),
                    preAuthorizedDebitStep1PayeeName.getFieldErrorLabelLocator(), maxPayeeNameLength,
                    LocaleWeb.StopPayment.PreAuthorizedDebit.payeeNameRequiredFieldError,
                    LocaleWeb.StopPayment.PreAuthorizedDebit.payeeNameFormatFieldError,
                    LocaleWeb.StopPayment.PreAuthorizedDebit.payeeNameFormatFieldErrorFrenchCharacter,
                    patternPayeeName, true);
        }

        AmountValidator preAuthorizedDebitAmountValidator = new AmountValidator.Builder(
                preAuthorizedDebitStep1Amount.getFormFieldLocator(),
                preAuthorizedDebitStep1Amount.getFieldErrorLabelLocator(),
                minChequeAmount,
                maxChequeAmount,
                maxAmountLength)
                .withRequiredValidation(LocaleWeb.StopPayment.PreAuthorizedDebit.paymentAmountRequiredFieldError)
                .withMinimumAmountValidation(LocaleWeb.StopPayment.PreAuthorizedDebit.paymentAmountFormatFieldError)
                .withMaximumAmountValidation(LocaleWeb.StopPayment.PreAuthorizedDebit.paymentAmountFormatFieldLessThanError)
                .withNotAllowedCharsValidation(LocaleWeb.StopPayment.PreAuthorizedDebit.paymentAmountFormatFieldAcceptedFormatError)
                .withValidRangeValidation()
                .build();

        preAuthorizedDebitAmountValidator.validate();

        // Validate Payment Frequency
        for (int index : frequencyVerificationData) {
            selectDropdownByIndex(preAuthorizedDebitStep1Frequency.getFormFieldLocator(), index, true);

            if (index < 1)
                verifyElementText(
                        preAuthorizedDebitStep1Frequency.getFieldErrorLabelLocator(),
                        LocaleWeb.StopPayment.PreAuthorizedDebit.frequencyRequiredFieldError);
        }

        // Validate No Of Payments
        for (String noOfPayments : noOfPaymentsVerificationData) {
            validateChequeNumber(noOfPayments, preAuthorizedDebitStep1NoOfPayments.getFormFieldLocator(),
                    preAuthorizedDebitStep1NoOfPayments.getFieldErrorLabelLocator(), maxNoOfPaymentsLength,
                    LocaleWeb.StopPayment.PreAuthorizedDebit.numberOfPaymentsRequiredFieldError,
                    LocaleWeb.StopPayment.PreAuthorizedDebit.numberOfPaymentsFormatFieldError,
                    true);
        }
    }

    /**
     * Verify All Form Components Are Present Based On Payment Type Selected
     *
     * @throws Exception Exception
     */
    private void verifyComponents() throws Exception {
        takeover.getElementByInnerText(LocaleWeb.StopPayment.intro, false);
        takeover.getElementByInnerText(LocaleWeb.StopPayment.accountToDebit, false);
        verifyElementText(findElementByIndex(paymentType.getFormFieldInteractiveElementLocator(), 0),
                LocaleWeb.StopPayment.optionSingleCheque);
        verifyElementText(findElementByIndex(paymentType.getFormFieldInteractiveElementLocator(), 1),
                LocaleWeb.StopPayment.optionConsecutiveSeriesOfCheques);
        verifyElementText(findElementByIndex(paymentType.getFormFieldInteractiveElementLocator(), 2),
                LocaleWeb.StopPayment.optionPreAuthorizedDebit);
        takeover.getElementByInnerText(LocaleWeb.StopPayment.termsAndConditionsTitle, false);
        takeover.getElementByInnerText(LocaleWeb.StopPayment.termsAndConditionsDescription1, false);
        takeover.getElementByInnerText(LocaleWeb.StopPayment.termsAndConditionsDescription2, false);

        switch (stopPaymentTransaction.getStopPaymentData().getPaymentType()) {
            case SingleCheque:
                verifyElementText(associatedFeeCardBy, LocaleWeb.StopPayment.SingleCheque.associatedFeesTitle);
                verifyElementText(associatedFeeCardBy, LocaleWeb.StopPayment.SingleCheque.associatedFeesDescription);
                verifyElementText(paymentDetailsCardBy, LocaleWeb.StopPayment.SingleCheque.chequeDetailsTitle);
                verifyElementText(paymentDetailsCardBy, LocaleWeb.StopPayment.SingleCheque.chequeDetailsDescription);

                isElementExists(singleChequeStep1ChequeNumber.getFormFieldLocator());
                verifyElementText(singleChequeStep1ChequeNumber.getFieldLabelLocator(), LocaleWeb.StopPayment.SingleCheque.chequeNumber);

                verifyElementText(infoBarBy, LocaleWeb.StopPayment.SingleCheque.headsUpTitle);
                verifyElementText(infoBarBy, LocaleWeb.StopPayment.SingleCheque.headsUpDescription);

                isElementExists(singleChequeStep1ChequeDate.getFormFieldLocator());
                verifyElementText(singleChequeStep1ChequeDate.getFieldLabelLocator(), LocaleWeb.StopPayment.SingleCheque.chequeDate);
                verifyElementText(singleChequeStep1ChequeDate.getFieldInfoLocator(), LocaleWeb.StopPayment.SingleCheque.chequeDateInfo);

                isElementExists(singleChequeStep1PayeeName.getFormFieldLocator());
                verifyElementText(singleChequeStep1PayeeName.getFieldLabelLocator(), LocaleWeb.StopPayment.SingleCheque.payeeName);

                isElementExists(singleChequeStep1Amount.getFormFieldLocator());
                verifyElementText(singleChequeStep1Amount.getFieldLabelLocator(), LocaleWeb.StopPayment.SingleCheque.chequeAmount);
                break;
            case SeriesOfCheques:
                verifyElementText(associatedFeeCardBy, LocaleWeb.StopPayment.SeriesOfCheques.associatedFeesTitle);
                verifyElementText(associatedFeeCardBy, LocaleWeb.StopPayment.SeriesOfCheques.associatedFeesDescription);
                verifyElementText(paymentDetailsCardBy, LocaleWeb.StopPayment.SeriesOfCheques.chequeDetailsTitle);
                verifyElementText(paymentDetailsCardBy, LocaleWeb.StopPayment.SeriesOfCheques.chequeDetailsDescription);

                isElementExists(seriesOfChequesStep1FromLabelBy);
                isElementExists(seriesOfChequesStep1FirstChequeNumber.getFormFieldLocator());
                verifyElementText(seriesOfChequesStep1FirstChequeNumber.getFieldLabelLocator(), LocaleWeb.StopPayment.SeriesOfCheques.chequeNumberFirst);

                isElementExists(seriesOfChequesStep1ToLabelBy);
                isElementExists(seriesOfChequesStep1LastChequeNumber.getFormFieldLocator());
                verifyElementText(seriesOfChequesStep1LastChequeNumber.getFieldLabelLocator(), LocaleWeb.StopPayment.SeriesOfCheques.chequeNumberLast);

                verifyElementText(infoBarBy, LocaleWeb.StopPayment.SeriesOfCheques.headsUpTitle);
                verifyElementText(infoBarBy, LocaleWeb.StopPayment.SeriesOfCheques.headsUpDescription);

                isElementExists(seriesOfChequesStep1PayeeName.getFormFieldLocator());
                verifyElementText(seriesOfChequesStep1PayeeName.getFieldLabelLocator(), LocaleWeb.StopPayment.SeriesOfCheques.payeeName);

                isElementExists(seriesOfChequesStep1Amount.getFormFieldLocator());
                verifyElementText(seriesOfChequesStep1Amount.getFieldLabelLocator(), LocaleWeb.StopPayment.SeriesOfCheques.chequeAmount);
                break;
            case PreAuthorizedDebit:
                verifyElementText(associatedFeeCardBy, LocaleWeb.StopPayment.PreAuthorizedDebit.associatedFeesTitle);
                verifyElementText(associatedFeeCardBy, LocaleWeb.StopPayment.PreAuthorizedDebit.associatedFeesDescription);
                verifyElementText(paymentDetailsCardBy, LocaleWeb.StopPayment.PreAuthorizedDebit.paymentDetailsTitle);
                verifyElementText(paymentDetailsCardBy, LocaleWeb.StopPayment.PreAuthorizedDebit.paymentDetailsDescription);
                verifyElementText(infoBarBy, LocaleWeb.StopPayment.PreAuthorizedDebit.headsUpTitle);
                verifyElementText(infoBarBy, LocaleWeb.StopPayment.PreAuthorizedDebit.headsUpDescription);

                isElementExists(preAuthorizedDebitStep1PaymentDate.getFormFieldLocator());
                verifyElementText(preAuthorizedDebitStep1PaymentDate.getFieldLabelLocator(), LocaleWeb.StopPayment.PreAuthorizedDebit.paymentDate);
                verifyElementText(preAuthorizedDebitStep1PaymentDate.getFieldInfoLocator(), LocaleWeb.StopPayment.PreAuthorizedDebit.paymentDateInfo);

                isElementExists(preAuthorizedDebitStep1PayeeName.getFormFieldLocator());
                verifyElementText(preAuthorizedDebitStep1PayeeName.getFieldLabelLocator(), LocaleWeb.StopPayment.PreAuthorizedDebit.payeeName);

                isElementExists(preAuthorizedDebitStep1Frequency.getFormFieldLocator());
                verifyElementText(preAuthorizedDebitStep1Frequency.getFieldLabelLocator(), LocaleWeb.StopPayment.PreAuthorizedDebit.frequency);

                isElementExists(preAuthorizedDebitStep1NoOfPayments.getFormFieldLocator());
                verifyElementText(preAuthorizedDebitStep1NoOfPayments.getFieldLabelLocator(), LocaleWeb.StopPayment.PreAuthorizedDebit.numberOfPayments);
                break;
            default:
                throw new Exception("The payment type is expected.");
        }
    }

    /**
     * Verify Step 3 Confirmation Components Are Present Based On Payment Type Selected
     *
     * @throws Exception Exception
     */
    private void verifyConfirmation() throws Exception {
        switch (stopPaymentTransaction.getStopPaymentData().getPaymentType()) {
            case SingleCheque:
                takeover.getElementByInnerText(LocaleWeb.StopPayment.SingleCheque.step3Header, false);
                takeover.getElementByInnerText(LocaleWeb.StopPayment.SingleCheque.step3SubHeader, false);
                takeover.getElementByInnerText(LocaleWeb.StopPayment.SingleCheque.step3Title, false);
                takeover.getElementByInnerText(LocaleWeb.StopPayment.SingleCheque.step3HeadsUpTitle, false);
                takeover.getElementByInnerText(LocaleWeb.StopPayment.SingleCheque.step3HeadsUpDescription, false);

                if (!StringUtils.isEmpty(stopPaymentTransaction.getStopPaymentData().getSingleCheque().getNumber())) {
                    takeover.getElementByInnerText(String.format(LocaleWeb.StopPayment.SingleCheque.step3ChequeNumber,
                            stopPaymentTransaction.getStopPaymentData().getSingleCheque().getNumber()), false);
                }
                if (stopPaymentTransaction.getStopPaymentData().getSingleCheque().getDate() != null) {
                    //TODO: Will be updated in R1
                    //takeover.getElementByInnerText(common.getShortDateFormat(common.getDate(stopPaymentTransaction.getStopPaymentData().getSingleCheque().getDate())), false);
                }

                verifyElementText(step3AmountBy, common.getCurrencyFormat(stopPaymentTransaction.getStopPaymentData().getSingleCheque().getAmount()));
                takeover.getElementByInnerText(String.format(LocaleWeb.StopPayment.SingleCheque.step3For,
                        common.getCurrencyFormat(stopPaymentTransaction.getStopPaymentData().getSingleCheque().getAmount())), false);
                takeover.getElementByInnerText(String.format(LocaleWeb.StopPayment.SingleCheque.step3PaidTo,
                        stopPaymentTransaction.getStopPaymentData().getSingleCheque().getPayeeName()), false);
                break;
            case SeriesOfCheques:
                takeover.getElementByInnerText(LocaleWeb.StopPayment.SeriesOfCheques.step3Header, false);
                takeover.getElementByInnerText(LocaleWeb.StopPayment.SeriesOfCheques.step3SubHeader, false);
                takeover.getElementByInnerText(LocaleWeb.StopPayment.SeriesOfCheques.step3Title, false);
                takeover.getElementByInnerText(LocaleWeb.StopPayment.SeriesOfCheques.step3HeadsUpTitle, false);
                takeover.getElementByInnerText(LocaleWeb.StopPayment.SeriesOfCheques.step3HeadsUpDescription, false);

                takeover.getElementByInnerText(String.format(LocaleWeb.StopPayment.SeriesOfCheques.step3ChequeNumber,
                        stopPaymentTransaction.getStopPaymentData().getSeriesOfCheques().getFirstChequeNumber(), stopPaymentTransaction.getStopPaymentData().getSeriesOfCheques().getLastChequeNumber()), false);

                if (stopPaymentTransaction.getStopPaymentData().getSeriesOfCheques().getAmount() != null) {
                    verifyElementText(step3AmountBy, String.format(LocaleWeb.StopPayment.SeriesOfCheques.step3For,
                            common.getCurrencyFormat(stopPaymentTransaction.getStopPaymentData().getSeriesOfCheques().getAmount())));
                }

                if (!StringUtils.isEmpty(stopPaymentTransaction.getStopPaymentData().getSeriesOfCheques().getPayeeName())) {
                    takeover.getElementByInnerText(String.format(LocaleWeb.StopPayment.SeriesOfCheques.step3PaidTo,
                            stopPaymentTransaction.getStopPaymentData().getSeriesOfCheques().getPayeeName()), false);
                }
                break;
            case PreAuthorizedDebit:
                takeover.getElementByInnerText(LocaleWeb.StopPayment.PreAuthorizedDebit.step3Header, false);
                takeover.getElementByInnerText(LocaleWeb.StopPayment.PreAuthorizedDebit.step3SubHeader, false);
                takeover.getElementByInnerText(LocaleWeb.StopPayment.PreAuthorizedDebit.step3Title, false);
                takeover.getElementByInnerText(LocaleWeb.StopPayment.PreAuthorizedDebit.step3HeadsUpTitle, false);
                takeover.getElementByInnerText(LocaleWeb.StopPayment.PreAuthorizedDebit.step3HeadsUpDescription, false);

                //TODO: Will be updated in R1
//                takeover.getElementByInnerText(
//                        String.format(LocaleWeb.StopPayment.PreAuthorizedDebit.step3PaymentDyeOn,
//                                common.getShortDateFormat(
//                                        common.getDate(stopPaymentTransaction.getStopPaymentData().getPreAuthorizedDebit().getPaymentDate()))), false);

                takeover.getElementByInnerText(String.format(LocaleWeb.StopPayment.PreAuthorizedDebit.step3For,
                        common.getCurrencyFormat(stopPaymentTransaction.getStopPaymentData().getPreAuthorizedDebit().getAmount())), false);

                takeover.getElementByInnerText(String.format(LocaleWeb.StopPayment.PreAuthorizedDebit.step3PaidTo,
                        stopPaymentTransaction.getStopPaymentData().getPreAuthorizedDebit().getPayeeName()), false);

                takeover.getElementByInnerText(String.format(LocaleWeb.StopPayment.PreAuthorizedDebit.step3Timeframe,
                        stopPaymentTransaction.getStopPaymentData().getPreAuthorizedDebit().getFrequency(), stopPaymentTransaction.getStopPaymentData().getPreAuthorizedDebit().getNumberOfPayments()), false);

                break;
            default:
                throw new Exception("The payment type is expected.");
        }
    }

    /**
     * Verify Step 2 Details Components Are Present Based On Payment Type Selected
     *
     * @throws Exception Exception
     */
    private void verifyDetails() throws Exception {
        int amountIndex = 3;

        switch (stopPaymentTransaction.getStopPaymentData().getPaymentType()) {
            case SingleCheque:
                verifyElementText(step2InfoBarBy, LocaleWeb.StopPayment.SingleCheque.step2TransactionFeeTitle);
                verifyElementText(step2InfoBarBy, LocaleWeb.StopPayment.SingleCheque.step2TransactionFeeDescription);
                if (!StringUtils.isEmpty(stopPaymentTransaction.getStopPaymentData().getSingleCheque().getNumber())) {
                    takeover.getElementByInnerText(LocaleWeb.StopPayment.SingleCheque.step2ChequeNumber, false);
                    takeover.getElementByInnerText(stopPaymentTransaction.getStopPaymentData().getSingleCheque().getNumber(), false);

                    amountIndex++;
                }
                if (stopPaymentTransaction.getStopPaymentData().getSingleCheque().getDate() != null) {
                    takeover.getElementByInnerText(LocaleWeb.StopPayment.SingleCheque.step2ChequeDate, false);
                    //TODO: Will be updated in R1
//                    takeover.getElementByInnerText(
//                            common.getShortDateFormat(
//                                    common.getDate(stopPaymentTransaction.getStopPaymentData().getSingleCheque().getDate())), false);

                    amountIndex++;
                }
                takeover.getElementByInnerText(LocaleWeb.StopPayment.SingleCheque.step2Payee, false);
                takeover.getElementByInnerText(stopPaymentTransaction.getStopPaymentData().getSingleCheque().getPayeeName(), false);
                takeover.getElementByInnerText(LocaleWeb.StopPayment.SingleCheque.step2ChequeAmount, false);

                verifyElementText(getXpathDynamicallyByIndex(step2AmountDynamicLocator, amountIndex),
                        common.getCurrencyFormat(stopPaymentTransaction.getStopPaymentData().getSingleCheque().getAmount()));
                break;
            case SeriesOfCheques:
                verifyElementText(step2InfoBarBy, LocaleWeb.StopPayment.SeriesOfCheques.step2TransactionFeeTitle);
                verifyElementText(step2InfoBarBy, LocaleWeb.StopPayment.SeriesOfCheques.step2TransactionFeeDescription);
                takeover.getElementByInnerText(LocaleWeb.StopPayment.SeriesOfCheques.step2ChequeNumbers, false);
                takeover.getElementByInnerText(String.format("%s-%s",
                        stopPaymentTransaction.getStopPaymentData().getSeriesOfCheques().getFirstChequeNumber(), stopPaymentTransaction.getStopPaymentData().getSeriesOfCheques().getLastChequeNumber()), false);

                if (!StringUtils.isEmpty(stopPaymentTransaction.getStopPaymentData().getSeriesOfCheques().getPayeeName())) {
                    takeover.getElementByInnerText(LocaleWeb.StopPayment.SeriesOfCheques.step2Payee, false);
                    takeover.getElementByInnerText(stopPaymentTransaction.getStopPaymentData().getSeriesOfCheques().getPayeeName(), false);

                    amountIndex++;
                }
                if (stopPaymentTransaction.getStopPaymentData().getSeriesOfCheques().getAmount() != null) {
                    takeover.getElementByInnerText(LocaleWeb.StopPayment.SeriesOfCheques.step2ChequeAmount, false);
                    verifyElementText(getXpathDynamicallyByIndex(step2AmountDynamicLocator, amountIndex),
                            common.getCurrencyFormat(stopPaymentTransaction.getStopPaymentData().getSeriesOfCheques().getAmount()));
                }
                break;
            case PreAuthorizedDebit:
                verifyElementText(step2InfoBarBy, LocaleWeb.StopPayment.PreAuthorizedDebit.step2TransactionFeeTitle);
                if (Integer.parseInt(stopPaymentTransaction.getStopPaymentData().getPreAuthorizedDebit().getNumberOfPayments()) > 1)
                    verifyElementText(step2InfoBarBy,
                            String.format(LocaleWeb.StopPayment.PreAuthorizedDebit.step2TransactionFeeDescription,
                                    common.getCurrencyFormat(new BigDecimal("20.00"))));
                else
                    verifyElementText(step2InfoBarBy,
                            String.format(LocaleWeb.StopPayment.PreAuthorizedDebit.step2TransactionFeeDescription,
                                    common.getCurrencyFormat(new BigDecimal("12.50"))));

                takeover.getElementByInnerText(LocaleWeb.StopPayment.PreAuthorizedDebit.step2NextPaymentDate, false);
                //TODO: Will be updated in R1
                //takeover.getElementByInnerText(common.getShortDateFormat(common.getDate(stopPaymentTransaction.getStopPaymentData().getPreAuthorizedDebit().getPaymentDate())), false);
                takeover.getElementByInnerText(LocaleWeb.StopPayment.PreAuthorizedDebit.step2Payee, false);
                takeover.getElementByInnerText(stopPaymentTransaction.getStopPaymentData().getPreAuthorizedDebit().getPayeeName(), false);
                takeover.getElementByInnerText(LocaleWeb.StopPayment.PreAuthorizedDebit.step2Amount, false);
                verifyElementText(getXpathDynamicallyByIndex(step2AmountDynamicLocator, 4),
                        common.getCurrencyFormat(stopPaymentTransaction.getStopPaymentData().getPreAuthorizedDebit().getAmount()));
                takeover.getElementByInnerText(LocaleWeb.StopPayment.PreAuthorizedDebit.step2Frequency, false);
                takeover.getElementByInnerText(stopPaymentTransaction.getStopPaymentData().getPreAuthorizedDebit().getFrequency(), false);
                takeover.getElementByInnerText(LocaleWeb.StopPayment.PreAuthorizedDebit.step2NumberOfPayments, false);
                takeover.getElementByInnerText(stopPaymentTransaction.getStopPaymentData().getPreAuthorizedDebit().getNumberOfPayments(), false);
                break;
            default:
                throw new Exception("The payment type is expected.");
        }
    }

    /**
     * Fill Data To Form On Step 1 Based On Payment Type Selected
     *
     * @throws Exception Exception
     */
    private void fillData() throws Exception {
        switch (stopPaymentTransaction.getStopPaymentData().getPaymentType()) {
            case SingleCheque:
                if (!StringUtils.isEmpty(stopPaymentTransaction.getStopPaymentData().getSingleCheque().getNumber()))
                    clearAndSendKeysToTextBox(singleChequeStep1ChequeNumber.getFormFieldLocator(),
                            stopPaymentTransaction.getStopPaymentData().getSingleCheque().getNumber(), chequeNumberLength, true);
                if (stopPaymentTransaction.getStopPaymentData().getSingleCheque().getDate() != null)
                    selectDate(singleChequeStep1ChequeDate.getFormFieldLocator(),
                            singleChequeStep1ChequeDate.getFormFieldInteractiveElementLocator(),
                            stopPaymentTransaction.getStopPaymentData().getSingleCheque().getDate());
                clearAndSendKeysToTextBox(singleChequeStep1PayeeName.getFormFieldLocator(),
                        stopPaymentTransaction.getStopPaymentData().getSingleCheque().getPayeeName(), maxPayeeNameLength, true);
                clearAndSendKeysToCurrencyInput(singleChequeStep1Amount.getFormFieldLocator(),
                        stopPaymentTransaction.getStopPaymentData().getSingleCheque().getAmount(), true);
                break;
            case SeriesOfCheques:
                clearAndSendKeysToTextBox(seriesOfChequesStep1FirstChequeNumber.getFormFieldLocator(),
                        stopPaymentTransaction.getStopPaymentData().getSeriesOfCheques().getFirstChequeNumber(), chequeNumberLength, true);
                clearAndSendKeysToTextBox(seriesOfChequesStep1LastChequeNumber.getFormFieldLocator(),
                        stopPaymentTransaction.getStopPaymentData().getSeriesOfCheques().getLastChequeNumber(), chequeNumberLength, true);
                if (!StringUtils.isEmpty(stopPaymentTransaction.getStopPaymentData().getSeriesOfCheques().getPayeeName()))
                    clearAndSendKeysToTextBox(seriesOfChequesStep1PayeeName.getFormFieldLocator(),
                            stopPaymentTransaction.getStopPaymentData().getSeriesOfCheques().getPayeeName(), maxPayeeNameLength, true);
                if (stopPaymentTransaction.getStopPaymentData().getSeriesOfCheques().getAmount() != null)
                    clearAndSendKeysToCurrencyInput(seriesOfChequesStep1Amount.getFormFieldLocator(),
                            stopPaymentTransaction.getStopPaymentData().getSeriesOfCheques().getAmount(), true);
                break;
            case PreAuthorizedDebit:
                selectDate(preAuthorizedDebitStep1PaymentDate.getFormFieldLocator(),
                        preAuthorizedDebitStep1PaymentDate.getFormFieldInteractiveElementLocator(),
                        stopPaymentTransaction.getStopPaymentData().getPreAuthorizedDebit().getPaymentDate());
                clearAndSendKeysToTextBox(preAuthorizedDebitStep1PayeeName.getFormFieldLocator(),
                        stopPaymentTransaction.getStopPaymentData().getPreAuthorizedDebit().getPayeeName(), maxPayeeNameLength, true);
                clearAndSendKeysToCurrencyInput(preAuthorizedDebitStep1Amount.getFormFieldLocator(),
                        stopPaymentTransaction.getStopPaymentData().getPreAuthorizedDebit().getAmount(), true);
                selectDropdownByVisibleText(preAuthorizedDebitStep1Frequency.getFormFieldLocator()
                        , stopPaymentTransaction.getStopPaymentData().getPreAuthorizedDebit().getFrequency(), true);
                clearAndSendKeysToTextBox(preAuthorizedDebitStep1NoOfPayments.getFormFieldLocator(),
                        stopPaymentTransaction.getStopPaymentData().getPreAuthorizedDebit().getNumberOfPayments(), maxPayeeNameLength, true);
                break;
            default:
                throw new Exception("The payment type is expected.");
        }
    }

    /**
     * /**
     * Initiate The Data Transfer Object Based On Payment Type Selected
     *
     * @param paymentType Payment Type
     * @throws Exception Exception
     */
    private void initiateData(String paymentType) throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);

        if (paymentType.equalsIgnoreCase("Dynamic")) {
            int min = 1, max = 3;
            int dynamic = min + (int) (Math.random() * ((max - min) + 1));

            switch (dynamic) {
                case 1:
                    paymentType = "Series Of Cheques";
                    break;
                case 2:
                    paymentType = "Pre-Authorized Debit";
                    break;
                default:
                    paymentType = "Single Cheque";
                    break;
            }
        }

        stopPaymentTransaction.setStopPaymentData(new StopPaymentTransaction.StopPaymentData(paymentType));

        switch (stopPaymentTransaction.getStopPaymentData().getPaymentType()) {
            case SingleCheque:
                stopPaymentTransaction.getStopPaymentData().setSingleCheque(
                        new StopPaymentTransaction.SingleCheque() {{
                            if (getRandomTrueOrFalse()) {
                                Calendar calendar = Calendar.getInstance();
                                calendar.add(calendar.YEAR, -2);

                                setNumber(Integer.toString(getRandomNumber(100, 999)));
                                setDate(common.getLocalDate(calendar.getTime()));
                            }
                            setPayeeName("Payee Name Single Cheque");
                            setAmount(new BigDecimal(getRandomNumber(100, 99999)));
                        }});
                break;
            case SeriesOfCheques:
                stopPaymentTransaction.getStopPaymentData().setSeriesOfCheques(
                        new StopPaymentTransaction.SeriesOfCheques() {{
                            setFirstChequeNumber(Integer.toString(getRandomNumber(100, 500)));
                            setLastChequeNumber(Integer.toString(getRandomNumber(501, 999)));
                            if (getRandomTrueOrFalse()) {
                                setPayeeName("Payee Name Series Of Cheques");
                                setAmount(new BigDecimal(getRandomNumber(100, 99999)));
                            }
                        }});
                break;
            case PreAuthorizedDebit:
                stopPaymentTransaction.getStopPaymentData().setPreAuthorizedDebit(
                        new StopPaymentTransaction.PreAuthorizedDebit() {{
                            Calendar calendar = Calendar.getInstance();
                            calendar.add(calendar.YEAR, 2);

                            setPaymentDate(common.getLocalDate(calendar.getTime()));
                            setPayeeName("Payee Name Pre Authorized Debit");
                            setAmount(new BigDecimal(getRandomNumber(100, 99999)));
                            setFrequency(getRandomNumber(1, 4));
                            setNumberOfPayments(Integer.toString(getRandomNumber(1, 2)));
                        }});
                break;
            default:
                throw new Exception("The payment type is expected.");
        }
    }

    /**
     * Select Form Options
     *
     * @throws Exception Exception
     */
    private void selectFormOptions() throws Exception {
        switch (stopPaymentTransaction.getStopPaymentData().getPaymentType()) {
            case SingleCheque:
                common.scrollAndClickElement(findElementByIndex(paymentType.getFormFieldInteractiveElementLocator(), 1));
                common.scrollAndClickElement(findElementByIndex(paymentType.getFormFieldInteractiveElementLocator(), 2));
                common.scrollAndClickElement(findElementByIndex(paymentType.getFormFieldInteractiveElementLocator(), 0));
                break;
            case SeriesOfCheques:
                common.scrollAndClickElement(findElementByIndex(paymentType.getFormFieldInteractiveElementLocator(), 0));
                common.scrollAndClickElement(findElementByIndex(paymentType.getFormFieldInteractiveElementLocator(), 2));
                common.scrollAndClickElement(findElementByIndex(paymentType.getFormFieldInteractiveElementLocator(), 1));
                break;
            case PreAuthorizedDebit:
                common.scrollAndClickElement(findElementByIndex(paymentType.getFormFieldInteractiveElementLocator(), 0));
                common.scrollAndClickElement(findElementByIndex(paymentType.getFormFieldInteractiveElementLocator(), 1));
                common.scrollAndClickElement(findElementByIndex(paymentType.getFormFieldInteractiveElementLocator(), 2));
                break;
            default:
                throw new Exception("The payment type is expected.");
        }
    }

    /**
     * Select Date
     * @param inputBy Input By
     * @param iconBy Icon By
     * @param date Date
     * @throws Exception Exception
     */
    private void selectDate(By inputBy, By iconBy, LocalDate date) throws Exception {
        scrollToElement(inputBy);
        findElementBy(iconBy).click();

        DatePicker dp = new DatePicker(GlobalsWeb.datePickerLongTerm, GlobalsWeb.leftArrowLongTerm,
                GlobalsWeb.rightArrowLongTerm, GlobalsWeb.selectableLongTermDate,
                GlobalsWeb.selectableLongTermAttribute, GlobalsWeb.datePickerCloseBtn,
                AutomationData.WAIT_TIME_1S);

        dp.longTermSelectDate(date);
    }

    /**
     * Validate Text Field
     *
     * @param text Text
     * @param textBoxBy TextBoxBy
     * @param errorLabelBy ErrorLabelBy
     * @param maxLength MaxLength
     * @param errorMessage Error Message
     * @param formatErrorMessage Format Error Message
     * @param formatFrenchErrorMessage Format French Error Message
     * @param pattern Pattern
     * @param showRequiredError Show Required Error
     * @throws Exception Exception
     */
    private void validateTextField(
            String text, By textBoxBy, By errorLabelBy, int maxLength,
            String errorMessage, String formatErrorMessage, String formatFrenchErrorMessage,
            Pattern pattern, boolean showRequiredError
    ) throws Exception {
        WebElement element = findElementBy(textBoxBy);
        clearAndSendKeysToTextBox(element, text, maxLength, true);
        String textBoxValue = getDataFromTextBox(element);

        Logger.logAction(String.format("Validate Text Field by %s and the textbox value is '%s'.", textBoxBy.toString(), textBoxValue));
        if (StringUtils.isEmpty(textBoxValue)) {
            if (showRequiredError)
                verifyElementText(errorLabelBy, errorMessage);
        } else if (Arrays.stream(listNotAllowedFrenchCharacters).anyMatch(textBoxValue::contains))
            verifyElementText(errorLabelBy, formatFrenchErrorMessage);
        else if (!isPatternMatches(textBoxValue, pattern, true))
            verifyElementText(errorLabelBy, formatErrorMessage);
        else if (textBoxValue.length() > maxLength)
            Assert.fail(String.format("Provided text length '%s' is more then expected '%s'.", textBoxValue.length(), maxLength));
        else
            assertFalse(isElementExistsOnScreenBy(errorLabelBy), String.format("The element by locator '%s' must not present.", errorLabelBy));
    }

    /**
     * Validate Cheque Number
     *
     * @param chequeNumber Cheque Number
     * @param textBoxBy Text Box By
     * @param errorLabelBy Error Label By
     * @param length Length
     * @param errorMessage Error Message
     * @param formatErrorMessage Format Error Message
     * @param showRequiredError Show Required Error
     * @throws Exception Exception
     */
    private void validateChequeNumber(String chequeNumber, By textBoxBy, By errorLabelBy,
                                      int length, String errorMessage, String formatErrorMessage,
                                      boolean showRequiredError) throws Exception {
        clearAndSendKeysToTextBox(textBoxBy, chequeNumber, length, true);
        String textBoxValue = getDataFromTextBox(textBoxBy);
        String textBoxIntValue = common.getNumbersOrEmptyValueFromString(textBoxValue, length);
        String expectedValueInTextBox = common.getNumbersOrEmptyValueFromString(chequeNumber, length);

        if (StringUtils.isEmpty(expectedValueInTextBox)) {
            if (showRequiredError)
                verifyElementText(errorLabelBy, errorMessage);
        } else if (textBoxIntValue.equals(expectedValueInTextBox)) {
            if (textBoxValue.length() < length) {
                verifyElementText(errorLabelBy, String.format(formatErrorMessage, textBoxValue));
            } else {
                Assert.assertEquals(length, textBoxValue.length(), String.format("The cheque number textBox is accepting invalid cheque number(%s)", textBoxValue));
            }
        } else {
            Assert.assertEquals(expectedValueInTextBox, textBoxValue, String.format("The expected value '%s' does not match '%s'.", expectedValueInTextBox, textBoxValue));
        }
    }

    /**
     * Validate Date Field
     *
     * @param inputDate Input Date
     * @param formatErrorMessage Format Error Message
     * @throws Exception Exception
     */
    private void validateDateField(
            InputLocatorProvider inputDate,
            String formatErrorMessage
    ) throws Exception {
        WebElement calenderBox = findElementBy(inputDate.getFormFieldLocator());

        ArrayList<String> invalidValues = new ArrayList<>(Arrays.asList("ABCDEFGH", "!@#$%^&*"));

        //Verify All possible invalid values
        for (String inputVal : invalidValues) {
            clearAndSendKeysToTextBox(calenderBox, inputVal, 20, true);
            verifyElementText(inputDate.getFieldErrorLabelLocator(), formatErrorMessage);
        }
    }
}
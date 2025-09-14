package com.quantum.steps.ui.billPayment.paymentActivities;

import com.github.javafaker.Faker;
import com.quantum.interfaces.InvestigatePaymentInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.transactions.InvestigatePaymentTransaction;
import com.quantum.steps.ui.globals.freddy.*;
import org.apache.commons.lang.StringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.TimeZone;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public abstract class InvestigatePaymentBase extends PageObject_Base implements InvestigatePaymentInterface {
    private static String investigatePaymentTakeoverPathBy = "//app-investigate-payment//fdc-takeover//div[@role='dialog']";
    private Takeover takeover = new Takeover(By.xpath(investigatePaymentTakeoverPathBy), 3);

    private static int maxPaymentAmountLength = 15;
    private static int maxReferenceNumberLength = 10;
    private static int maxAdditionalInformationLength = 3100;
    private static BigDecimal minPaymentAmount = new BigDecimal(0.01);
    private static int maxAmountLength = 20;

    //char-count assistive-text
    private static By additionalInfoAssistiveCountText = By.xpath(".//*[contains(@class, 'char-count') and contains(@class, 'assistive-text')]");

    public static By referenceNumberToolTip = By.xpath(".//*[@class='popover-wrapper']");
    public static By referenceNumberToolTipButton = By.xpath("(.//*[@class='popover-wrapper']//button)[1]");
    public static By referenceNumberToolTipHeader = By.xpath(".//*[contains(@id,'null-popover-header')]");
    public static By referenceNumberToolTipBody = By.xpath(".//*[contains(@id,'null-popover-content')]");
    public static By referenceNumberToolTipCloseBtn = By.xpath(".//*[contains(@id,'null-popover-close-btn')]");

    private static By step3PrintButtonBy = By.xpath(String.format("%s//*[contains(@id,'investigate-payment-print-button')]", investigatePaymentTakeoverPathBy));

    private static By step3ReferenceNumberLabelBy = By.xpath(String.format("%s//*[contains(@id,'investigate-payment-success-reference')]", investigatePaymentTakeoverPathBy));

    private InputLocatorProvider payee = new InputLocatorProvider("investigate-payment-step1investigate-payment-payee-dropdown",
            InputLocatorProvider.ControlType.Dropdown,
            this.takeover.getModalWindowLocator());
    private InputLocatorProvider paymentAmount = new InputLocatorProvider("investigate-payment-step1-amount-input",
            InputLocatorProvider.ControlType.CurrencyInput,
            this.takeover.getModalWindowLocator());
    private InputLocatorProvider paidFrom = new InputLocatorProvider("investigate-payment-step1-paid-from-dropdown",
            InputLocatorProvider.ControlType.Dropdown,
            this.takeover.getModalWindowLocator());
    private InputLocatorProvider paymentDate = new InputLocatorProvider("investigate-payment-step1-date",
            InputLocatorProvider.ControlType.DatePicker,
            this.takeover.getModalWindowLocator());
    private InputLocatorProvider referenceNumber = new InputLocatorProvider("investigate-payment-step1-reference-input",
            this.takeover.getModalWindowLocator());
    private InputLocatorProvider purposeOfInvestigation = new InputLocatorProvider("investigate-payment-step1-purpose-dropdown",
            InputLocatorProvider.ControlType.Dropdown,
            this.takeover.getModalWindowLocator());
    private InputLocatorProvider additionalInformation = new InputLocatorProvider("investigate-payment-step1-details-text-area",
            InputLocatorProvider.ControlType.TextArea,
            this.takeover.getModalWindowLocator());

    @Override
    public void verifyTakeoverOnStepX(int currentStep) throws Exception {
        //Verify TakeOver Header
        takeover.verifyTakeoverHeader(GlobalsWeb.takeoverHeaderBy, LocaleWeb.InvestigatePayment.header);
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
        takeover.verifyExitButtonOnStepX(currentStep, GlobalsWeb.takeoverExitButtonBy, LocaleWeb.TakeoverThreeSteps.exitButtonText);
        //Verify Primary Button is present
        takeover.verifyPrimaryButtonOnStepX(currentStep,
                GlobalsWeb.takeoverPrimaryButtonBy,
                LocaleWeb.InvestigatePayment.step1PrimaryButton,
                LocaleWeb.InvestigatePayment.step2PrimaryButton,
                LocaleWeb.InvestigatePayment.step3PrimaryButton);
        //Verify Print Button is present
        takeover.verifyPrintOnStepX(currentStep, step3PrintButtonBy);
        //Verify Print Button is present
        takeover.verifyReferenceNumberOnStepX(currentStep, step3ReferenceNumberLabelBy, LocaleWeb.InvestigatePayment.step3ReferenceNumber);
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
        verifyInitialState();
    }

    @Override
    public void initiateInvestigatePayment() throws Exception {
        initiateData(false);
    }

    @Override
    public void initiateInvestigatePaymentEdit() throws Exception {
        initiateData(true);
    }

    @Override
    public void verifyFormComponents() throws Exception {
        verifyComponents();
    }

    @Override
    public void userEntersValidDataToForm() throws Exception {
        fillData();
        updateData();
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
        verifyAdditionalInfoAsRequired();
    }

    @Override
    public void verifyFormatFieldValidation() throws Exception {
        verifyFormatValidations();
    }

    @Override
    public void verifyFormDataStillPersists() throws Exception {
        verifyFormDataPersistence();
    }

    /**
     * Verify Form Data Persistence
     *
     * @throws Exception
     */
    private void verifyFormDataPersistence() throws Exception {
        validateDropdownSelectedText(payee.getFormFieldLocator(), investigatePaymentTransaction.getInvestigatePaymentData().getPayee());
        verifyCurrencyInputFormat(
                paymentAmount.getFormFieldLocator(),
                common.getCurrencyFormat(investigatePaymentTransaction.getInvestigatePaymentData().getPaymentAmount()));
        validateDropdownSelectedText(paidFrom.getFormFieldLocator(), investigatePaymentTransaction.getInvestigatePaymentData().getPaidFrom());
        // TODO: Need to update because of datepicker enhancements
        //  for (https://bmo-qaed.app.perfectomobile.com/reporting/library?externalId%5B0%5D=d162fe9a-4973-471d-872d-29ae2ac4eca8)
        //  Actual Text 'Jun 1, 2011' does not contain expected Text 'Jun 01, 2011'
//        verifyTextBoxData(
//                paymentDate.getFormFieldLocator(),
//                common.getShortDateFormat(common.getDate(investigatePaymentTransaction.getInvestigatePaymentData().getPaymentDate())),
//                false);
        if (!StringUtils.isEmpty(investigatePaymentTransaction.getInvestigatePaymentData().getReferenceNumber())) {
            verifyTextBoxData(
                    referenceNumber.getFormFieldLocator(),
                    investigatePaymentTransaction.getInvestigatePaymentData().getReferenceNumber(),
                    false);
        }

        validateDropdownSelectedText(purposeOfInvestigation.getFormFieldLocator(), investigatePaymentTransaction.getInvestigatePaymentData().getPurposeOfInvestigation());

        if (!StringUtils.isEmpty(investigatePaymentTransaction.getInvestigatePaymentData().getAdditionalInformation())) {
            verifyTextBoxData(
                    additionalInformation.getFormFieldLocator(),
                    investigatePaymentTransaction.getInvestigatePaymentData().getAdditionalInformation(),
                    false);
        }
    }

    /**
     * Verify Initial State
     *
     * @throws Exception
     */
    private void verifyInitialState() throws Exception {
        validateDropdownSelectedText(payee.getFormFieldLocator(), LocaleWeb.InvestigatePayment.payeeDefaultValue);
        validateDropdownSelectedText(paidFrom.getFormFieldLocator(), LocaleWeb.InvestigatePayment.paidFromDefaultValue);
        validateDropdownSelectedText(purposeOfInvestigation.getFormFieldLocator(), LocaleWeb.InvestigatePayment.purposeOfInvestigationDefaultValue);

        verifyElementText(this.takeover.getElementFromModal(additionalInfoAssistiveCountText),
                String.format("0/%s", maxAdditionalInformationLength));
    }

    /**
     * Initiate Data
     *
     * @throws Exception
     */
    private void initiateData(boolean isEdit) throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Faker faker = new Faker();

        Calendar calendar = Calendar.getInstance();
        calendar.add(calendar.YEAR, getRandomNumber(-10, -2));

        investigatePaymentTransaction.setInvestigatePaymentData(new InvestigatePaymentTransaction.InvestigatePaymentData());

        investigatePaymentTransaction.getInvestigatePaymentData().setPayeeIndex(getRandomNumber(1, getDorpdownOptions(payee.getFormFieldLocator()).size() - 1));
        investigatePaymentTransaction.getInvestigatePaymentData().setPaymentAmount(new BigDecimal(getRandomNumber(100, 99999)));
        investigatePaymentTransaction.getInvestigatePaymentData().setPaidFromIndex(getRandomNumber(1, getDorpdownOptions(paidFrom.getFormFieldLocator()).size() - 1));
        investigatePaymentTransaction.getInvestigatePaymentData().setPaymentDate(common.getLocalDate(calendar.getTime()));

        if (isEdit) {
            investigatePaymentTransaction.getInvestigatePaymentData().setReferenceNumber(Integer.toString(getRandomNumber(100000, 999999)));

            investigatePaymentTransaction.getInvestigatePaymentData().setPurposeOfInvestigationIndex(getRandomNumber(1, getDorpdownOptions(purposeOfInvestigation.getFormFieldLocator()).size() - 2));
            investigatePaymentTransaction.getInvestigatePaymentData().setAdditionalInformationCharLength(getRandomNumber(10, 20));
            investigatePaymentTransaction.getInvestigatePaymentData().setAdditionalInformation(faker.lorem().fixedString(investigatePaymentTransaction.getInvestigatePaymentData().getAdditionalInformationCharLength()));
        } else {
            if (getRandomTrueOrFalse()) {
                if (getRandomTrueOrFalse())
                    investigatePaymentTransaction.getInvestigatePaymentData().setReferenceNumber(Integer.toString(getRandomNumber(100000, 999999)));
                else
                    investigatePaymentTransaction.getInvestigatePaymentData().setReferenceNumber(String.format("A%s", getRandomNumber(100000000, 199999999)));
            } else {
                investigatePaymentTransaction.getInvestigatePaymentData().setReferenceNumber("");
            }

            investigatePaymentTransaction.getInvestigatePaymentData().setPurposeOfInvestigationIndex(getRandomNumber(1, getDorpdownOptions(purposeOfInvestigation.getFormFieldLocator()).size() - 1));

            // If Other Purpose Of Investigation
            if (investigatePaymentTransaction.getInvestigatePaymentData().getPurposeOfInvestigationIndex() == getDorpdownOptions(purposeOfInvestigation.getFormFieldLocator()).size() - 1) {
                investigatePaymentTransaction.getInvestigatePaymentData().setAdditionalInformationCharLength(getRandomNumber(10, 20));
                investigatePaymentTransaction.getInvestigatePaymentData().setAdditionalInformation(faker.lorem().fixedString(investigatePaymentTransaction.getInvestigatePaymentData().getAdditionalInformationCharLength()));
            } else {
                if (getRandomTrueOrFalse()) {
                    investigatePaymentTransaction.getInvestigatePaymentData().setAdditionalInformationCharLength(getRandomNumber(10, 20));
                    investigatePaymentTransaction.getInvestigatePaymentData().setAdditionalInformation(faker.lorem().fixedString(investigatePaymentTransaction.getInvestigatePaymentData().getAdditionalInformationCharLength()));
                } else {
                    investigatePaymentTransaction.getInvestigatePaymentData().setAdditionalInformationCharLength(0);
                    investigatePaymentTransaction.getInvestigatePaymentData().setAdditionalInformation("");
                }
            }
        }
    }

    /**
     * Verify All Form Components Are Present
     *
     * @throws Exception
     */
    private void verifyComponents() throws Exception {
        takeover.getElementByInnerText(LocaleWeb.InvestigatePayment.info1, false);
        takeover.getElementByInnerText(LocaleWeb.InvestigatePayment.info2, false);
        takeover.getElementByInnerText(LocaleWeb.InvestigatePayment.info3, false);
        takeover.getElementByInnerText(LocaleWeb.InvestigatePayment.paymentDetails, false);

        verifyElementText(payee.getFieldLabelLocator(), LocaleWeb.InvestigatePayment.payee);
        verifyElementExist(payee.getFormFieldLocator());

        verifyElementText(paymentAmount.getFieldLabelLocator(), LocaleWeb.InvestigatePayment.paymentAmount);
        verifyElementExist(paymentAmount.getFormFieldLocator());

        verifyElementText(paidFrom.getFieldLabelLocator(), LocaleWeb.InvestigatePayment.paidFrom);
        verifyElementExist(paidFrom.getFormFieldLocator());

        verifyElementText(paymentDate.getFieldLabelLocator(), LocaleWeb.InvestigatePayment.paymentDate);
        verifyElementExist(paymentDate.getFormFieldLocator());
        verifyElementText(paymentDate.getFieldInfoLocator(), LocaleWeb.InvestigatePayment.paymentDateInfo);

        takeover.getElementByInnerText(LocaleWeb.InvestigatePayment.referenceNumber, false);
        verifyElementExist(referenceNumber.getFormFieldLocator());

        takeover.getElementByInnerText(LocaleWeb.InvestigatePayment.purposeOfInvestigationDetails, false);

        verifyElementText(purposeOfInvestigation.getFieldLabelLocator(), LocaleWeb.InvestigatePayment.purposeOfInvestigation);
        verifyElementExist(purposeOfInvestigation.getFormFieldLocator());

        verifyElementText(purposeOfInvestigation.getFieldLabelLocator(), LocaleWeb.InvestigatePayment.purposeOfInvestigation);
        verifyElementExist(purposeOfInvestigation.getFormFieldLocator());

        takeover.getElementByInnerText(LocaleWeb.InvestigatePayment.additionalInformation, false);
        verifyElementExist(additionalInformation.getFormFieldLocator());

        verifyElementExist(new ByChained(this.takeover.getModalWindowLocator(), additionalInfoAssistiveCountText));

        // TODO: Uncomment after fix
        //verifyReferenceNumberToolTip();
    }

    /**
     * Fill Data To Form On Step 1
     *
     * @throws Exception
     */
    private void fillData() throws Exception {
        //Clean optional data
        wipeOutTextBox(referenceNumber.getFormFieldLocator(), true);
        wipeOutTextBox(additionalInformation.getFormFieldLocator(), true);

        //Start filling data
        selectDropdownByIndex(payee.getFormFieldLocator(), investigatePaymentTransaction.getInvestigatePaymentData().getPayeeIndex(), true);
        clearAndSendKeysToCurrencyInput(paymentAmount.getFormFieldLocator(),
                investigatePaymentTransaction.getInvestigatePaymentData().getPaymentAmount(),
                true);
        selectDropdownByIndex(paidFrom.getFormFieldLocator(), investigatePaymentTransaction.getInvestigatePaymentData().getPaidFromIndex(), true);
        selectDate(paymentDate.getFormFieldLocator(),
                paymentDate.getFormFieldInteractiveElementLocator(),
                investigatePaymentTransaction.getInvestigatePaymentData().getPaymentDate());
        if (!StringUtils.isEmpty(investigatePaymentTransaction.getInvestigatePaymentData().getReferenceNumber()))
            clearAndSendKeysToTextBox(referenceNumber.getFormFieldLocator(), investigatePaymentTransaction.getInvestigatePaymentData().getReferenceNumber(),
                    maxReferenceNumberLength, true);
        selectDropdownByIndex(purposeOfInvestigation.getFormFieldLocator(), investigatePaymentTransaction.getInvestigatePaymentData().getPurposeOfInvestigationIndex(), true);
        if (!StringUtils.isEmpty(investigatePaymentTransaction.getInvestigatePaymentData().getAdditionalInformation())) {
            clearAndSendKeysToTextBox(additionalInformation.getFormFieldLocator(),
                    investigatePaymentTransaction.getInvestigatePaymentData().getAdditionalInformation(), investigatePaymentTransaction.getInvestigatePaymentData().getAdditionalInformationCharLength(), true);

            verifyElementText(this.takeover.getElementFromModal(additionalInfoAssistiveCountText), String.format("%s/%s",
                    investigatePaymentTransaction.getInvestigatePaymentData().getAdditionalInformationCharLength(), maxAdditionalInformationLength));
        }
    }

    /**
     * Update Data
     *
     * @throws Exception
     */
    private void updateData() throws Exception {
        investigatePaymentTransaction.getInvestigatePaymentData().setPayee(getDropdownSelectedOptionText(payee.getFormFieldLocator()));
        investigatePaymentTransaction.getInvestigatePaymentData().setPaidFrom(getDropdownSelectedOptionText(paidFrom.getFormFieldLocator()));
        investigatePaymentTransaction.getInvestigatePaymentData().setPurposeOfInvestigation(getDropdownSelectedOptionText(purposeOfInvestigation.getFormFieldLocator()));
    }

    /**
     * Verify Details on Step 2
     *
     * @throws Exception
     */
    private void verifyDetails() throws Exception {
        takeover.getElementByInnerText(LocaleWeb.InvestigatePayment.step2HeadsUpTitle, false);
        takeover.getElementByInnerText(LocaleWeb.InvestigatePayment.step2HeadsUpDescription, false);
        takeover.getElementByInnerText(LocaleWeb.InvestigatePayment.step2PaymentDetails, false);

        takeover.getElementFromModal(getFieldLabelLocator(LocaleWeb.InvestigatePayment.step2Payee), false);
        takeover.getElementFromModal(getFieldValueLocator(investigatePaymentTransaction.getInvestigatePaymentData().getPayee()), false);

        takeover.getElementFromModal(getFieldLabelLocator(LocaleWeb.InvestigatePayment.step2PaymentAmount), false);
        takeover.getElementFromModal(getFieldValueLocator(common.getCurrencyFormat(investigatePaymentTransaction.getInvestigatePaymentData().getPaymentAmount())), false);

        takeover.getElementFromModal(getFieldLabelLocator(LocaleWeb.InvestigatePayment.step2PaidFrom), false);
        takeover.getElementFromModal(getFieldValueLocator(investigatePaymentTransaction.getInvestigatePaymentData().getPaidFrom()), false);

        takeover.getElementFromModal(getFieldLabelLocator(LocaleWeb.InvestigatePayment.step2PaymentDate), false);
        takeover.getElementFromModal(getFieldValueLocator(common.getShortDateFormat(common.getDate(investigatePaymentTransaction.getInvestigatePaymentData().getPaymentDate()))), false);

        if (!StringUtils.isEmpty(investigatePaymentTransaction.getInvestigatePaymentData().getReferenceNumber())) {
            takeover.getElementFromModal(getFieldLabelLocator(LocaleWeb.InvestigatePayment.step2ReferenceNumber), false);
            takeover.getElementFromModal(getFieldValueLocator(investigatePaymentTransaction.getInvestigatePaymentData().getReferenceNumber()), false);
        } else {
            assertFalse(isElementExists(getContainsTextBy(LocaleWeb.InvestigatePayment.step2ReferenceNumber)),
                    "Reference number label must not exist on step 2.");
        }

        takeover.getElementByInnerText(LocaleWeb.InvestigatePayment.step2InvestigationDetails, false);

        takeover.getElementFromModal(getFieldLabelLocator(LocaleWeb.InvestigatePayment.step2PurposeOfInvestigation), false);
        takeover.getElementFromModal(getFieldValueLocator(investigatePaymentTransaction.getInvestigatePaymentData().getPurposeOfInvestigation()), false);

        if (!StringUtils.isEmpty(investigatePaymentTransaction.getInvestigatePaymentData().getAdditionalInformation())) {
            takeover.getElementFromModal(getFieldLabelLocator(LocaleWeb.InvestigatePayment.step2AdditionalInformation), false);
            takeover.getElementFromModal(getFieldValueLocator(investigatePaymentTransaction.getInvestigatePaymentData().getAdditionalInformation()), false);
        } else {
            assertFalse(isElementExists(getFieldLabelLocator(LocaleWeb.InvestigatePayment.step2AdditionalInformation)),
                    "Additional information label must not exist on step 2.");
        }
    }

    /**
     * Verify Confirmation on Step 3
     *
     * @throws Exception
     */
    public void verifyConfirmation() throws Exception {
        takeover.getElementByInnerText(LocaleWeb.InvestigatePayment.step3Heading, false);
        takeover.getElementByInnerText(LocaleWeb.InvestigatePayment.step3SubHeading, false);
        takeover.getElementByInnerText(LocaleWeb.InvestigatePayment.step3Message, false);
        takeover.getElementByInnerText(LocaleWeb.InvestigatePayment.step3BillDetails, false);
        takeover.getElementByInnerText(String.format(LocaleWeb.InvestigatePayment.step3PaidTo, investigatePaymentTransaction.getInvestigatePaymentData().getPayee()), false);
        takeover.getElementByInnerText(String.format(LocaleWeb.InvestigatePayment.step3For,
                common.getCurrencyFormat(investigatePaymentTransaction.getInvestigatePaymentData().getPaymentAmount())), false);
        takeover.getElementByInnerText(String.format(LocaleWeb.InvestigatePayment.step3PaidFrom, investigatePaymentTransaction.getInvestigatePaymentData().getPaidFrom()), false);
        takeover.getElementByInnerText(String.format(LocaleWeb.InvestigatePayment.step3On,
                common.getShortDateFormat(common.getDate(investigatePaymentTransaction.getInvestigatePaymentData().getPaymentDate()))), false);
        if (!StringUtils.isEmpty(investigatePaymentTransaction.getInvestigatePaymentData().getReferenceNumber())) {
            takeover.getElementByInnerText(
                    String.format(LocaleWeb.InvestigatePayment.step3PaymentReferenceNumber, investigatePaymentTransaction.getInvestigatePaymentData().getReferenceNumber()), false);
        } else {
            assertFalse(
                    isElementExists(
                            getContainsTextBy(
                                    String.format(LocaleWeb.InvestigatePayment.step3PaymentReferenceNumber, investigatePaymentTransaction.getInvestigatePaymentData().getReferenceNumber()))),
                    "Reference number label must not exist on step 3.");
        }
    }

    /**
     * Verify Reference Number Tool Tip
     *
     * @throws Exception
     */
    public void verifyReferenceNumberToolTip() throws Exception {
        Logger.logAction("Validating Reference Number Popover tooltip with all tooltip scenarios");
        scrollToElement(referenceNumber.getFormFieldLocator());
        Tooltip myTooltip = new Tooltip(new ByChained(this.takeover.getModalWindowLocator(), referenceNumberToolTip));
        myTooltip.clickOnToolTip(AutomationData.WAIT_TIME_20S);
        String toolTipHeader = myTooltip.getTextElementByInTooTip(referenceNumberToolTipHeader, AutomationData.WAIT_TIME_20S);
        assertTrue(toolTipHeader.contains(LocaleWeb.InvestigatePayment.referenceNumberToolTipTitle),
                String.format("Reference number tool tip content does not contains %s.", LocaleWeb.InvestigatePayment.referenceNumberToolTipTitle));
        String toolTipBody = myTooltip.getTextElementByInTooTip(referenceNumberToolTipBody, AutomationData.WAIT_TIME_20S);
        assertTrue(toolTipBody.contains(LocaleWeb.InvestigatePayment.referenceNumberToolTipDescription),
                String.format("Reference number tool tip content does not contains %s.", LocaleWeb.InvestigatePayment.referenceNumberToolTipDescription));
        assertTrue(myTooltip.isTooltipOpen(referenceNumberToolTipHeader, AutomationData.WAIT_TIME_20S),
                "Check if popover no link is open");
        myTooltip.clickOnTooltipCloseBtn(referenceNumberToolTipCloseBtn, AutomationData.WAIT_TIME_20S);
        assertFalse(myTooltip.isTooltipOpen(referenceNumberToolTipHeader, AutomationData.WAIT_TIME_20S),
                "Check if popover no link is closed");

        //Clean optional data
        wipeOutTextBox(referenceNumber.getFormFieldLocator(), true);
    }

    /**
     * Verify Format Validations
     *
     * @throws Exception
     */
    private void verifyFormatValidations() throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Faker faker = new Faker();

        // Validate Future Date Range
        Calendar calendarFutureDate = Calendar.getInstance();
        calendarFutureDate.add(calendarFutureDate.YEAR, 1);
        clearAndSendKeysToTextBox(paymentDate.getFormFieldLocator(),
                common.getDateString(calendarFutureDate.getTime()), 12);
        verifyElementText(paymentDate.getFieldErrorLabelLocator(),
                LocaleWeb.InvestigatePayment.paymentDateFutureFormatFieldError);

        // Validate Payment Date
        validateDateField(paymentDate,
                LocaleWeb.InvestigatePayment.paymentDateFormatFieldError);

        // Validate Payment Amount
        AmountValidator paymentAmountValidator = new AmountValidator.Builder(
                paymentAmount.getFormFieldLocator(),
                paymentAmount.getFieldErrorLabelLocator(),
                new BigDecimal("0.01"),
                new BigDecimal("99999999.99"),
                maxAmountLength)
                .withRequiredValidation(LocaleWeb.InvestigatePayment.paymentAmountRequiredFieldError)
                .withMinimumAmountValidation(LocaleWeb.InvestigatePayment.paymentAmountFormatFieldError)
                .withMaximumAmountValidation(LocaleWeb.InvestigatePayment.paymentAmountFormattingTooHighErrorLabel)
                .withNotAllowedCharsValidation(LocaleWeb.InvestigatePayment.paymentAmountFormattingAcceptedFormatErrorLabel)
                .withValidRangeValidation()
                .build();

        paymentAmountValidator.validate();

        // Validate Reference Number
        ArrayList<String> invalidReferenceNumbers = new ArrayList<>(Arrays.asList("ABCDEFGH",
                "!@#$%^&*",
                Integer.toString(getRandomNumber(10000, 99999)),
                String.format("A%s", getRandomNumber(1000000, 1999999))));

        //Verify All possible invalid values
        for (String inputVal : invalidReferenceNumbers) {
            clearAndSendKeysToTextBox(referenceNumber.getFormFieldLocator(), inputVal, this.maxReferenceNumberLength, true);
            verifyElementText(referenceNumber.getFieldErrorLabelLocator(), LocaleWeb.InvestigatePayment.referenceNumberFormatFieldError);
        }

        ArrayList<String> validReferenceNumbers = new ArrayList<>(Arrays.asList(
                Integer.toString(getRandomNumber(100000, 999999)),
                String.format("A%s", getRandomNumber(100000000, 199999999))));

        //Verify All possible valid values
        for (String inputVal : validReferenceNumbers) {
            clearAndSendKeysToTextBox(referenceNumber.getFormFieldLocator(), inputVal, this.maxReferenceNumberLength, true);
            Assert.assertFalse(isElementExistsOnScreenBy(referenceNumber.getFieldErrorLabelLocator()),
                    String.format("The error must not appear for reference number: %s .", inputVal));
        }

        // Validate Additional Information
        int additionalInfoCharLength = maxAdditionalInformationLength + getRandomNumber(1, 5);
        String additionalInfo = faker.lorem().fixedString(additionalInfoCharLength);
        wipeOutTextBox(additionalInformation.getFormFieldLocator(), true);
        clearAndSendKeysToTextBox(additionalInformation.getFormFieldLocator(), additionalInfo, 0, true);
        verifyElementText(additionalInformation.getFieldErrorLabelLocator(),
                LocaleWeb.InvestigatePayment.additionalInformationFormatFieldError);

        additionalInfoCharLength = maxAdditionalInformationLength - getRandomNumber(1, 5);
        additionalInfo = faker.lorem().fixedString(additionalInfoCharLength);
        wipeOutTextBox(additionalInformation.getFormFieldLocator(), true);
        clearAndSendKeysToTextBox(additionalInformation.getFormFieldLocator(), additionalInfo, 0, true);
        Assert.assertFalse(isElementExistsOnScreenBy(additionalInformation.getFieldErrorLabelLocator()),
                String.format("The error must not appear for additional information with $s char length for: %s .",
                        additionalInfoCharLength, additionalInfo));
    }

    /**
     * Verify Required Fields
     *
     * @throws Exception
     */
    private void verifyRequiredFields() throws Exception {
        verifyElementText(payee.getFieldErrorLabelLocator(), LocaleWeb.InvestigatePayment.payeeRequiredFieldError);
        verifyElementText(paymentAmount.getFieldErrorLabelLocator(), LocaleWeb.InvestigatePayment.paymentAmountRequiredFieldError);
        verifyElementText(paidFrom.getFieldErrorLabelLocator(), LocaleWeb.InvestigatePayment.paidFromRequiredFieldError);
        verifyElementText(paymentDate.getFieldErrorLabelLocator(), LocaleWeb.InvestigatePayment.paymentDateRequiredFieldError);
        verifyElementText(purposeOfInvestigation.getFieldErrorLabelLocator(), LocaleWeb.InvestigatePayment.purposeOfInvestigationRequiredFieldError);
    }

    /**
     * Verify Additional Information As Required Field
     *
     * @throws Exception
     */
    private void verifyAdditionalInfoAsRequired() throws Exception {
        selectDropdownByIndex(purposeOfInvestigation.getFormFieldLocator(),
                getDorpdownOptions(purposeOfInvestigation.getFormFieldLocator()).size() - 1,
                true);

        verifyElementText(additionalInformation.getFieldErrorLabelLocator(),
                LocaleWeb.InvestigatePayment.additionalInformationRequiredFieldError);
    }

    /**
     * Select Date
     * @param inputBy
     * @param iconBy
     * @param date
     * @throws Exception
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
     * Validate Date Field
     *
     * @param inputDate
     * @param formatErrorMessage
     * @throws Exception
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

    /**
     * Validate Dropdown Selected Text
     *
     * @param by
     * @param value
     * @throws Exception
     */
    private void validateDropdownSelectedText(By by, String value) throws Exception {
        assertTrue(getDropdownSelectedOptionText(by).contains(value),
                String.format("Selected value of dropdown by '%s' does not contain expected Text '%s'",
                        getDropdownSelectedOptionText(by), value));
    }

    /**
     * Get Field Label Locator
     *
     * @param text
     * @return
     * @throws Exception
     */
    private By getFieldLabelLocator(String text) throws Exception {
        return By.xpath(
                String.format(".//*[contains(@class, 'verify-investigate-payment__formGroupItem--text-label') and text()[contains(., \"%s\")]]",
                        text));
    }

    /**
     * Get Field Value Locator
     *
     * @param text
     * @return
     * @throws Exception
     */
    private By getFieldValueLocator(String text) throws Exception {
        return By.xpath(
                String.format(".//*[contains(@class, 'verify-investigate-payment__formGroupItem--text-bold') and text()[contains(., \"%s\")]]",
                        text));
    }
}
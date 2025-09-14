package com.quantum.steps.ui.accountDetailOptions.creditLimitIncrease;

import com.quantum.interfaces.CreditLimitIncreaseInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.AmountValidator;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.InputLocatorProvider;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.apache.commons.lang.StringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.regex.Pattern;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public abstract class CreditLimitIncreaseBase extends PageObject_Base implements CreditLimitIncreaseInterface {
    private Takeover takeover = new Takeover(creditLimitIncreaseContainerBy, 3);
    private static ThreadLocal<String> newCreditLimit = new ThreadLocal<>();

    private static Pattern patternEmployerName = Pattern.compile("^[a-zA-ZÀ-ÿ0-9-.' ]+$");
    private static Pattern patternEmploymentJobTitle = Pattern.compile("^[a-zA-ZÀ-ÿ0-9-. ]+$");
    private static Pattern patternOtherIncomeSource = Pattern.compile("^[a-zA-ZÀ-ÿ0-9-. ]+$");

    private static String[] listNotAllowedFrenchCharacters = {"Æ", "æ", "Ä", "ä", "Ë", "ë", "Î", "î", "Œ", "œ", "Ö", "ö", "Ù", "ù", "Ÿ", "ÿ"};
    private static int employerNameMaxLength = 30;
    private static int employmentJobTitleMaxLength = 20;
    private static int otherIncomeSourceMaxLength = 20;
    private static BigDecimal minZeroAmount = new BigDecimal("0.00");
    private static BigDecimal minCreditLimitAmount = new BigDecimal("1000.00");
    private static BigDecimal maxCreditLimitAmount = new BigDecimal("999999.00");
    private static BigDecimal maxMonthlyRentOrMortgageAmount = new BigDecimal("99999.00");
    private static BigDecimal maxMonthlyEmploymentIncomeAmount = new BigDecimal("9999999.00");
    private static BigDecimal maxMonthlyHouseholdIncomeAmount = new BigDecimal("99999.00");
    private static int amountMaxLength = 20;

    private static Pattern patternNumericOnlyTwoDigit = Pattern.compile("^[0-9]{1,2}+$");

    private static String creditLimitIncreaseTakeoverByPath = "//app-three-step-raise-limit-form//fdc-takeover//div[@role='dialog']";
    private static By creditLimitIncreaseContainerBy = By.xpath(creditLimitIncreaseTakeoverByPath);

    // Enter Details Start

    private static By bannerErrorIcon = By.xpath(String.format("%s//*[@type='danger']//span[contains(@class, 'notification-icon')]", creditLimitIncreaseTakeoverByPath));
    private static By bannerCloseButton = By.xpath(String.format("%s//*[@type='danger']//button[contains(@class, 'alert-close')]", creditLimitIncreaseTakeoverByPath));
    private static By bannerErrorTitleBy = By.xpath(String.format("%s//*[contains(@id,'raise-limit-step-1-notification-banner-title')]", creditLimitIncreaseTakeoverByPath));
    private static By bannerErrorMessageBy = By.xpath(String.format("%s//*[contains(@id,'raise-limit-step-1-notification-banner-body')]", creditLimitIncreaseTakeoverByPath));

    private static InputLocatorProvider increaseAmountLocator = new InputLocatorProvider("increaseAmount",
            InputLocatorProvider.ControlType.CurrencyInput,
            creditLimitIncreaseContainerBy);
    private static InputLocatorProvider housingStatusLocator = new InputLocatorProvider("housingStatus",
            InputLocatorProvider.ControlType.Dropdown,
            creditLimitIncreaseContainerBy);
    private static InputLocatorProvider monthlyRentMortgageAmountLocator = new InputLocatorProvider("monthlyRentMortgageAmount",
            InputLocatorProvider.ControlType.CurrencyInput,
            creditLimitIncreaseContainerBy);
    private static InputLocatorProvider employerNameLocator = new InputLocatorProvider("employerName", creditLimitIncreaseContainerBy);
    private static InputLocatorProvider employmentYearLocator = new InputLocatorProvider("employmentYear", creditLimitIncreaseContainerBy);
    private static InputLocatorProvider employmentMonthLocator = new InputLocatorProvider("employmentMonth", creditLimitIncreaseContainerBy);
    private static InputLocatorProvider employmentJobTitleLocator = new InputLocatorProvider("employmentJobTitle", creditLimitIncreaseContainerBy);
    private static InputLocatorProvider employmentMonthlyIncomeLocator = new InputLocatorProvider("employmentMonthlyIncome",
            InputLocatorProvider.ControlType.CurrencyInput,
            creditLimitIncreaseContainerBy);
    private static InputLocatorProvider otherIncomeAmountLocator = new InputLocatorProvider("otherIncomeAmount",
            InputLocatorProvider.ControlType.CurrencyInput,
            creditLimitIncreaseContainerBy);
    private static InputLocatorProvider otherIncomeSourceLocator = new InputLocatorProvider("otherIncomeSource");

    private static By step1IllustrationImageBy = By.xpath(String.format("%s//*[contains(@id,'raise-limit-step-1-illustration-air-balloon')]", creditLimitIncreaseTakeoverByPath));
    private static By step1ExplanatoryTextBy = By.xpath(String.format("%s//*[contains(@id,'raise-limit-step-1-explanatory-text')]", creditLimitIncreaseTakeoverByPath));
    private static By step1CurrentCreditLimitLabelBy = By.xpath(String.format("%s//*[contains(@id,'raise-limit-step-1-current-credit-limit')]", creditLimitIncreaseTakeoverByPath));
    private static By step1CurrentCreditLimitAmountLabelBy = By.xpath(String.format("%s//*[contains(@id,'raise-limit-step-1-current-credit-limit')]//following-sibling::span[contains(@class, 'amount')]", creditLimitIncreaseTakeoverByPath));
    private static By step1SubSectionBasicInfoLabelBy = By.xpath(String.format("%s//*[contains(@id,'raise-limit-step-1-basic-info-header')]", creditLimitIncreaseTakeoverByPath));
    private static By step1SubSectionEmploymentInfoLabelBy = By.xpath(String.format("%s//*[contains(@id,'raise-limit-step-1-employment-info-header')]", creditLimitIncreaseTakeoverByPath));
    private static By step1subSectionOtherIncomeLabelBy = By.xpath(String.format("%s//*[contains(@id,'raise-limit-step-1-other-income-header')]", creditLimitIncreaseTakeoverByPath));
    private static By step1OtherIncomeExplanatoryTextLabelBy = By.xpath(String.format("%s//*[contains(@id,'raise-limit-step-1-other-income-explanatory-text')]", creditLimitIncreaseTakeoverByPath));

    // Enter Details End

    // Verify Details Start

    private static By step2NewCreditLimitLabelBy = By.xpath(String.format("%s//*[contains(@id,'raise-limit-step-2-new-limit-label')]", creditLimitIncreaseTakeoverByPath));
    private static By step2NewCreditLimitValueLabelBy = By.xpath(String.format("%s//*[contains(@id,'raise-limit-step-2-new-limit-amount')]", creditLimitIncreaseTakeoverByPath));
    private static By step2HousingStatusLabelBy = By.xpath(String.format("%s//*[contains(@id,'raise-limit-step-2-housing-status-label')]", creditLimitIncreaseTakeoverByPath));
    private static By step2HousingStatusValueLabelBy = By.xpath(String.format("%s//*[contains(@id,'raise-limit-step-2-housing-status')]", creditLimitIncreaseTakeoverByPath));
    private static By step2MonthlyPaymentLabelBy = By.xpath(String.format("%s//*[contains(@id,'raise-limit-step-2-monthly-payment-label')]", creditLimitIncreaseTakeoverByPath));
    private static By step2MonthlyPaymentValueLabelBy = By.xpath(String.format("%s//*[contains(@id,'raise-limit-step-2rent-or-mortgage-payment')]", creditLimitIncreaseTakeoverByPath));
    private static By step2EmployerLabelBy = By.xpath(String.format("%s//*[contains(@id,'raise-limit-step-2-employer-label')]", creditLimitIncreaseTakeoverByPath));
    private static By step2EmployerValueLabelBy = By.xpath(String.format("%s//*[contains(@id,'raise-limit-step-2-employer-name')]", creditLimitIncreaseTakeoverByPath));
    private static By step2LengthOfEmploymentLabelBy = By.xpath(String.format("%s//*[contains(@id,'raise-limit-step-2-length-of-employment-label')]", creditLimitIncreaseTakeoverByPath));
    private static By step2LengthOfEmploymentValueLabelBy = By.xpath(String.format("%s//*[contains(@id,'raise-limit-step-2-length-of-employment')]", creditLimitIncreaseTakeoverByPath));
    private static By step2JobTitleLabelBy = By.xpath(String.format("%s//*[contains(@id,'raise-limit-step-2-job-title-label')]", creditLimitIncreaseTakeoverByPath));
    private static By step2JobTitleValueLabelBy = By.xpath(String.format("%s//*[contains(@id,'raise-limit-step-2-occupation')]", creditLimitIncreaseTakeoverByPath));
    private static By step2EmploymentIncomeLabelBy = By.xpath(String.format("%s//*[contains(@id,'raise-limit-step-2-employment-income-label')]", creditLimitIncreaseTakeoverByPath));
    private static By step2EmploymentIncomeValueLabelBy = By.xpath(String.format("%s//*[contains(@id,'raise-limit-step-2-employment-income-amount')]", creditLimitIncreaseTakeoverByPath));
    private static By step2OtherHouseholdIncomeLabelBy = By.xpath(String.format("%s//*[contains(@id,'raise-limit-step-2-other-household-label')]", creditLimitIncreaseTakeoverByPath));
    private static By step2OtherHouseholdIncomeValueLabelBy = By.xpath(String.format("%s//*[contains(@id,'raise-limit-step-2-other-income-amount')]", creditLimitIncreaseTakeoverByPath));
    private static By step2OtherHouseholdIncomeSourceLabelBy = By.xpath(String.format("%s//*[contains(@id,'raise-limit-step-2-other-income-source-label')]", creditLimitIncreaseTakeoverByPath));
    private static By step2OtherHouseholdIncomeSourceValueLabelBy = By.xpath(String.format("%s//*[contains(@id,'raise-limit-step-2-other-income-source')]", creditLimitIncreaseTakeoverByPath));

    // Verify Details End

    // Confirmation Start

    private static By step3PrintButtonBy = By.xpath(String.format("%s//*[contains(@id,'raise-limit-step-3-print-button')]", creditLimitIncreaseTakeoverByPath));
    private static By step3IllustrationImageBy = By.xpath(String.format("%s//*[contains(@id,'raise-limit-step-3-raise-limit-success-illustration')]", creditLimitIncreaseTakeoverByPath));
    private static By step3ConfirmationSuccessHeaderBy = By.xpath(String.format("%s//*[contains(@id,'raise-limit-step-3-success-header')]", creditLimitIncreaseTakeoverByPath));
    private static By step3ConfirmationSuccessBody1By = By.xpath(String.format("%s//*[contains(@id,'raise-limit-step-3-success-subtitle')]", creditLimitIncreaseTakeoverByPath));
    private static By step3ConfirmationSuccessBody2By = By.xpath(String.format("%s//*[contains(@id,'raise-limit-step-3body-description')]", creditLimitIncreaseTakeoverByPath));
    private static By step3ReferenceNumberLabelBy = By.xpath(String.format("%s//*[contains(@id,'raise-limit-step-3-body-reference')]", creditLimitIncreaseTakeoverByPath));

    public String getNewCreditLimit() {
        return newCreditLimit.get();
    }

    public void setNewCreditLimit(String newLimit) {
        newCreditLimit.set(newLimit);
    }

    // Confirmation End

    @Override
    public void verifyTakeoverOpenedOrClosed(boolean checkForOpen) throws Exception {
        if (checkForOpen)
            assertTrue(takeover.isModalOpen(AutomationData.WAIT_TIME_60S), "Takeover has not opened");
        else
            takeover.exitInAnyCase();
    }

    @Override
    public void verifyCreditLimitIncreaseTakeoverOnStepX(int currentStep) throws Exception {
        //Verify TakeOver Header
        takeover.verifyTakeoverHeader(GlobalsWeb.takeoverHeaderBy, LocaleWeb.CreditLimitIncrease.header);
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
                LocaleWeb.TakeoverThreeSteps.continueButtonText,
                LocaleWeb.CreditLimitIncrease.submitButtonRequestLimit,
                LocaleWeb.TakeoverThreeSteps.closeButtonText);
        //Verify Print Button is present
        takeover.verifyPrintOnStepX(currentStep, step3PrintButtonBy);
        //Verify Print Button is present
        takeover.verifyReferenceNumberOnStepX(currentStep, step3ReferenceNumberLabelBy);
    }

    @Override
    public void userIsOnCreditLimitIncreaseTakeoverStepX(int currentStep) throws Exception {
        takeover.verifyStepTextOnStepX(currentStep, GlobalsWeb.stepperProgressBarTextBy, LocaleWeb.TakeoverThreeSteps.stepProgressBarText);
    }

    @Override
    public void userClickOnCreditLimitIncreasePrimaryButton() throws Exception {
        takeover.clickOnPrimaryButton();
    }

    @Override
    public void userClickOnCreditLimitIncreaseExitButton() throws Exception {
        takeover.clickOnExitButton();
    }

    @Override
    public void userClickOnCreditLimitIncreaseTakeoverEditButton() throws Exception {
        takeover.clickOnEditButton();
    }

    @Override
    public void verifyCreditLimitIncreaseConfirmCancellationComponents() throws Exception {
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
    public void userClickOnCreditLimitIncreaseConfirmCancellationLeaveButton() throws Exception {
        takeover.clickOnLeaveButton();
    }

    @Override
    public void verifyRequiredFieldValidations() throws Exception {
        verifyElementText(increaseAmountLocator.getFieldErrorLabelLocator(), LocaleWeb.CreditLimitIncrease.amountRequiredErrorLabel);
        verifyElementText(housingStatusLocator.getFieldErrorLabelLocator(), LocaleWeb.CreditLimitIncrease.housingStatusRequiredErrorLabel);
        verifyElementText(monthlyRentMortgageAmountLocator.getFieldErrorLabelLocator(), LocaleWeb.CreditLimitIncrease.monthlyRentOrMortgageRequiredErrorLabel);
        verifyElementText(employerNameLocator.getFieldErrorLabelLocator(), LocaleWeb.CreditLimitIncrease.employerNameRequiredErrorLabel);
        verifyElementText(employmentYearLocator.getFieldErrorLabelLocator(), LocaleWeb.CreditLimitIncrease.employmentDurationYearsRequiredErrorLabel);
        verifyElementText(employmentMonthLocator.getFieldErrorLabelLocator(), LocaleWeb.CreditLimitIncrease.employmentDurationMonthsRequiredErrorLabel);
        verifyElementText(employmentJobTitleLocator.getFieldErrorLabelLocator(), LocaleWeb.CreditLimitIncrease.employmentJobTitleRequiredErrorLabel);
        verifyElementText(employmentMonthlyIncomeLocator.getFieldErrorLabelLocator(), LocaleWeb.CreditLimitIncrease.employmentMonthlyIncomeRequiredErrorLabel);
    }

    @Override
    public void verifyFormatFieldValidations(
            String[] employerNameVerificationData,
            String[] employmentYearVerificationData,
            String[] employmentMonthVerificationData,
            String[] jobTitleVerificationData,
            String[] otherHouseholdIncomeSourceVerificationData) throws Exception {

        // Validate new credit limit data
        AmountValidator increaseAmountValidator = new AmountValidator.Builder(
                AmountValidator.AmountType.IntegerAmount,
                increaseAmountLocator.getFormFieldLocator(),
                increaseAmountLocator.getFieldErrorLabelLocator(),
                minCreditLimitAmount,
                maxCreditLimitAmount,
                amountMaxLength)
                .withRequiredValidation(LocaleWeb.CreditLimitIncrease.amountRequiredErrorLabel)
                .withMinimumAmountValidation(LocaleWeb.CreditLimitIncrease.amountFormattingErrorLabel)
                .withMaximumAmountValidation(LocaleWeb.CreditLimitIncrease.amountFormattingTooHighErrorLabel)
                .withNotAllowedCharsValidation(LocaleWeb.CreditLimitIncrease.amountFormattingAcceptedFormatErrorLabel)
                .withValidRangeValidation()
                .build();

        increaseAmountValidator.validate();

        // Validate monthly rent or mortgage amount
        AmountValidator monthlyRentOrMortgageAmountValidator = new AmountValidator.Builder(
                AmountValidator.AmountType.IntegerAmount,
                monthlyRentMortgageAmountLocator.getFormFieldLocator(),
                monthlyRentMortgageAmountLocator.getFieldErrorLabelLocator(),
                minZeroAmount,
                maxMonthlyRentOrMortgageAmount,
                amountMaxLength)
                .withRequiredValidation(LocaleWeb.CreditLimitIncrease.monthlyRentOrMortgageRequiredErrorLabel)
                .withMaximumAmountValidation(LocaleWeb.CreditLimitIncrease.monthlyRentOrMortgageTooHighErrorLabel)
                .withNotAllowedCharsValidation(LocaleWeb.CreditLimitIncrease.monthlyRentOrMortgageAcceptedFormatErrorLabel)
                .withValidRangeValidation()
                .build();

        monthlyRentOrMortgageAmountValidator.validate();

        // Validate employer name data
        for (String employerName : employerNameVerificationData) {
            verifyEmployerNameFormatValidation(employerName);
        }
        // Validate employment year data
        for (String year : employmentYearVerificationData) {
            verifyEmploymentYearFormatValidation(year);
        }
        // Validate employment month data
        for (String month : employmentMonthVerificationData) {
            verifyEmploymentMonthFormatValidation(month);
        }
        // Validate job title data
        for (String jobTitle : jobTitleVerificationData) {
            verifyJobTitleFormatValidation(jobTitle);
        }

        // Validate monthly income amount
        AmountValidator monthlyIncomeAmountValidator = new AmountValidator.Builder(
                AmountValidator.AmountType.IntegerAmount,
                employmentMonthlyIncomeLocator.getFormFieldLocator(),
                employmentMonthlyIncomeLocator.getFieldErrorLabelLocator(),
                minZeroAmount,
                maxMonthlyEmploymentIncomeAmount,
                amountMaxLength)
                .withRequiredValidation(LocaleWeb.CreditLimitIncrease.employmentMonthlyIncomeRequiredErrorLabel)
                .withMaximumAmountValidation(LocaleWeb.CreditLimitIncrease.employmentMonthlyIncomeTooHighErrorLabel)
                .withNotAllowedCharsValidation(LocaleWeb.CreditLimitIncrease.employmentMonthlyIncomeAcceptedFormatErrorLabel)
                .withValidRangeValidation()
                .build();

        monthlyIncomeAmountValidator.validate();

        // Validate other household income amount
        AmountValidator otherHouseholdIncomeAmountValidator = new AmountValidator.Builder(
                AmountValidator.AmountType.IntegerAmount,
                otherIncomeAmountLocator.getFormFieldLocator(),
                otherIncomeAmountLocator.getFieldErrorLabelLocator(),
                minZeroAmount,
                maxMonthlyHouseholdIncomeAmount,
                amountMaxLength)
                .withMaximumAmountValidation(LocaleWeb.CreditLimitIncrease.otherIncomeAmountTooHighErrorLabel)
                .withNotAllowedCharsValidation(LocaleWeb.CreditLimitIncrease.otherIncomeAmountAcceptedFormatErrorLabel)
                .withValidRangeValidation()
                .build();

        otherHouseholdIncomeAmountValidator.validate();

        // Validate other household income source data
        for (String otherHouseholdIncomeSource : otherHouseholdIncomeSourceVerificationData) {
            verifyOtherHouseholdIncomeSourceFormatValidation(otherHouseholdIncomeSource);
        }
    }

    @Override
    public void verifyOtherHouseholdIncomeRequiredFieldValidation(String source) throws Exception {
        clearAndSendKeysToTextBox(otherIncomeSourceLocator.getFormFieldLocator(), source, otherIncomeSourceMaxLength);
        //TODO: Will be updated in R1
        //verifyElementText(otherIncomeAmountLocator.getFieldErrorLabelLocator(), LocaleWeb.CreditLimitIncrease.otherIncomeAmountRequiredErrorLabel);
    }

    @Override
    public void verifyOtherHouseholdIncomeSourceRequiredFieldValidation(String amount) throws Exception {
        clearAndSendKeysToCurrencyInput(otherIncomeAmountLocator.getFormFieldLocator(), amount);
        //TODO: Will be updated in R1
        //verifyElementText(otherIncomeSourceLocator.getFieldErrorLabelLocator(), LocaleWeb.CreditLimitIncrease.otherIncomeSourceRequiredErrorLabel);
    }

    @Override
    public void userChangedCreditLimitNewAmountLessThenCurrentLimit() throws Exception {
        int currentCreditLimit = common.getAmountToIntByFormat(getLabelText(step1CurrentCreditLimitAmountLabelBy));

        if (currentCreditLimit > 0)
            currentCreditLimit = currentCreditLimit - 1;

        clearAndSendKeysToCurrencyInput(increaseAmountLocator.getFormFieldLocator(), String.valueOf(currentCreditLimit));
    }

    @Override
    public void verifyMinimumCreditLimitBannerAppear() throws Exception {
        waitForElementToPresentAndDisplayed(bannerErrorTitleBy, AutomationData.WAIT_TIME_10S);

        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorIcon), "Banner error icon is not present");
        Assert.assertTrue(getLabelText(bannerErrorTitleBy).contains(LocaleWeb.CreditLimitIncrease.bannerErrorTitle),
                String.format("Banner error does not contain '%s'", LocaleWeb.CreditLimitIncrease.bannerErrorTitle));
        Assert.assertTrue(getLabelText(bannerErrorMessageBy).contains(LocaleWeb.CreditLimitIncrease.newCreditLimitError),
                String.format("Banner error does not contain '%s'", LocaleWeb.CreditLimitIncrease.newCreditLimitError));
    }

    @Override
    public void userClickOnCreditLimitErrorBannerCloseButton() throws Exception {
        common.scrollAndClickElement(bannerCloseButton);
    }

    @Override
    public void verifyMinimumCreditLimitErrorBannerDisappear() throws Exception {
        Assert.assertTrue(!isElementExistsOnScreenBy(bannerErrorTitleBy), "Banner error do not disappear on the click of close icon.");
    }

    @Override
    public void verifyCreditLimitIncreaseFormComponents() throws Exception {
        //General Components
        verifyElementText(step1ExplanatoryTextBy, LocaleWeb.CreditLimitIncrease.explanatoryText);
        verifyElementText(step1CurrentCreditLimitLabelBy, LocaleWeb.CreditLimitIncrease.currentCreditLimitLabel);
        //Check current credit limit amount is valid
        assertTrue(common.getAmountToIntByFormat(getLabelText(step1CurrentCreditLimitAmountLabelBy)) > -1, "Current credit limit is valid.");
        validatePresence(step1IllustrationImageBy);

        // Basic Information Components
        verifyElementText(step1SubSectionBasicInfoLabelBy, LocaleWeb.CreditLimitIncrease.subSectionBasicInfoLabel);
        verifyElementText(increaseAmountLocator.getFieldLabelLocator(), LocaleWeb.CreditLimitIncrease.amountInputLabel);
        validatePresence(increaseAmountLocator.getFormFieldLocator());
        verifyElementText(housingStatusLocator.getFieldLabelLocator(), LocaleWeb.CreditLimitIncrease.housingStatusInputLabel);
        validatePresence(housingStatusLocator.getFormFieldLocator());
        verifyElementText(monthlyRentMortgageAmountLocator.getFieldLabelLocator(), LocaleWeb.CreditLimitIncrease.monthlyRentOrMortgageInputLabel);
        validatePresence(monthlyRentMortgageAmountLocator.getFormFieldLocator());

        // Employment Information Components
        verifyElementText(step1SubSectionEmploymentInfoLabelBy, LocaleWeb.CreditLimitIncrease.subSectionEmploymentInfoLabel);
        verifyElementText(employerNameLocator.getFieldLabelLocator(), LocaleWeb.CreditLimitIncrease.employerNameInputLabel);
        validatePresence(employerNameLocator.getFormFieldLocator());
        verifyElementText(employmentYearLocator.getFieldLabelLocator(), LocaleWeb.CreditLimitIncrease.employmentDurationYearsInputLabel);
        validatePresence(employmentYearLocator.getFormFieldLocator());
        verifyElementText(employmentMonthLocator.getFieldLabelLocator(), LocaleWeb.CreditLimitIncrease.employmentDurationMonthsInputLabel);
        validatePresence(employmentMonthLocator.getFormFieldLocator());
        verifyElementText(employmentJobTitleLocator.getFieldLabelLocator(), LocaleWeb.CreditLimitIncrease.employmentJobTitleInputLabel);
        validatePresence(employmentJobTitleLocator.getFormFieldLocator());
        verifyElementText(employmentMonthlyIncomeLocator.getFieldLabelLocator(), LocaleWeb.CreditLimitIncrease.employmentMonthlyIncomeInputLabel);
        validatePresence(employmentMonthlyIncomeLocator.getFormFieldLocator());

        // Other Income Information Components
        verifyElementText(step1subSectionOtherIncomeLabelBy, LocaleWeb.CreditLimitIncrease.subSectionOtherIncomeLabel);
        verifyElementText(step1OtherIncomeExplanatoryTextLabelBy, LocaleWeb.CreditLimitIncrease.otherIncomeExplanatoryText);
        verifyElementText(otherIncomeAmountLocator.getFieldLabelLocator(), LocaleWeb.CreditLimitIncrease.otherIncomeAmountInputLabel);
        validatePresence(otherIncomeAmountLocator.getFormFieldLocator());
        verifyElementText(otherIncomeSourceLocator.getFieldLabelLocator(), LocaleWeb.CreditLimitIncrease.otherIncomeSourceInputLabel);
        validatePresence(otherIncomeSourceLocator.getFormFieldLocator());
    }

    @Override
    public void verifyCreditLimitIncreaseVerifyDetailsBasedOnDataProvidedByUser(
            int housingStatus,
            String monthlyRentMortgageAmount,
            String employerName,
            String employmentYear,
            String employmentMonth,
            String employmentJobTitle,
            String employmentMonthlyIncome,
            String otherIncome,
            String otherIncomeSource
    ) throws Exception {
        takeover.getElementByInnerText(LocaleWeb.CreditLimitIncrease.verifyDetailsNewCreditLimitLabel, false);
        validateAmountFormatLabel(step2NewCreditLimitValueLabelBy, getNewCreditLimit());
        takeover.getElementByInnerText(LocaleWeb.CreditLimitIncrease.verifyDetailsHousingStatusLabel, false);
        if (housingStatus == 1)
            takeover.getElementByInnerText(LocaleWeb.CreditLimitIncrease.verifyDetailsOwn, false);
        else
            takeover.getElementByInnerText(LocaleWeb.CreditLimitIncrease.verifyDetailsRent, false);
        takeover.getElementByInnerText(LocaleWeb.CreditLimitIncrease.verifyDetailsMonthlyPaymentLabel, false);
        validateAmountFormatLabel(step2MonthlyPaymentValueLabelBy, monthlyRentMortgageAmount);
        takeover.getElementByInnerText(LocaleWeb.CreditLimitIncrease.verifyDetailsEmployerLabel, false);
        takeover.getElementByInnerText(employerName, false);
        takeover.getElementByInnerText(LocaleWeb.CreditLimitIncrease.verifyDetailsLengthOfEmploymentLabel, false);
        takeover.getElementByInnerText(String.format(LocaleWeb.CreditLimitIncrease.verifyDetailsYearAndMonthLabel,
                employmentYear, employmentMonth), false);
        takeover.getElementByInnerText(LocaleWeb.CreditLimitIncrease.verifyDetailsJobTitleLabel, false);
        takeover.getElementByInnerText(employmentJobTitle, false);
        takeover.getElementByInnerText(LocaleWeb.CreditLimitIncrease.verifyDetailsEmploymentIncomeLabel, false);
        validateAmountFormatLabel(step2EmploymentIncomeValueLabelBy, employmentMonthlyIncome);

        if (!StringUtils.isEmpty(otherIncome) && !StringUtils.isEmpty(otherIncomeSource)) {
            takeover.getElementByInnerText(LocaleWeb.CreditLimitIncrease.verifyDetailsOtherHouseholdIncomeLabel, false);
            validateAmountFormatLabel(step2OtherHouseholdIncomeValueLabelBy, otherIncome);
            takeover.getElementByInnerText(LocaleWeb.CreditLimitIncrease.verifyDetailsOtherHouseholdIncomeSourceLabel, false);
            takeover.getElementByInnerText(otherIncomeSource, false);
        } else {
            assertTrue(!isElementExistsOnScreenBy(step2OtherHouseholdIncomeLabelBy),
                    "Other income label must not be visible.");
            assertTrue(!isElementExistsOnScreenBy(step2OtherHouseholdIncomeValueLabelBy),
                    "Other income label value must not be visible.");
            assertTrue(!isElementExistsOnScreenBy(step2OtherHouseholdIncomeSourceLabelBy),
                    "Other income source label must not be visible.");
            assertTrue(!isElementExistsOnScreenBy(step2OtherHouseholdIncomeSourceValueLabelBy),
                    "Other income source label value must not be visible.");
        }
    }

    @Override
    public void verifyCreditLimitIncreaseConfirmationDetails() throws Exception {
        // Validate thumb image
        validatePresence(step3IllustrationImageBy);
        // Validate success header
        verifyElementText(step3ConfirmationSuccessHeaderBy, LocaleWeb.CreditLimitIncrease.confirmationSuccessHeader);
        // Validate success body 1
        String confirmationSuccessBody = getLabelText(step3ConfirmationSuccessBody1By);
        String expectedSuccessBody1 = String.format(LocaleWeb.CreditLimitIncrease.confirmationSuccessBody1,
                common.getCurrencyFormat(new BigDecimal(getNewCreditLimit())));
        assertEquals(confirmationSuccessBody, expectedSuccessBody1,
                String.format("Actual Text '%s' does not contain expected Text '%s'", confirmationSuccessBody, expectedSuccessBody1));
        // Validate success body 2
        verifyElementText(step3ConfirmationSuccessBody2By, LocaleWeb.CreditLimitIncrease.confirmationSuccessBody2);
    }

    @Override
    public void userEntersValidDataToCreditLimitIncreaseForm(
            int housingStatus,
            String monthlyRentMortgageAmount,
            String employerName,
            String employmentYear,
            String employmentMonth,
            String employmentJobTitle,
            String employmentMonthlyIncome,
            String otherIncome,
            String otherIncomeSource
    ) throws Exception {
        //Set the credit limit to be used in next steps
        setValidNewCreditLimit(step1CurrentCreditLimitAmountLabelBy);

        clearAndSendKeysToCurrencyInput(increaseAmountLocator.getFormFieldLocator(), getNewCreditLimit());
        selectHousingStatus(housingStatusLocator.getFormFieldLocator(), housingStatus);
        clearAndSendKeysToCurrencyInput(monthlyRentMortgageAmountLocator.getFormFieldLocator(), monthlyRentMortgageAmount);
        clearAndSendKeysToTextBox(employerNameLocator.getFormFieldLocator(), employerName, employerNameMaxLength);
        clearAndSendKeysToTextBox(employmentYearLocator.getFormFieldLocator(), employmentYear, 2);
        clearAndSendKeysToTextBox(employmentMonthLocator.getFormFieldLocator(), employmentMonth, 2);
        clearAndSendKeysToTextBox(employmentJobTitleLocator.getFormFieldLocator(), employmentJobTitle, employmentJobTitleMaxLength);
        clearAndSendKeysToCurrencyInput(employmentMonthlyIncomeLocator.getFormFieldLocator(), employmentMonthlyIncome);
        clearAndSendKeysToCurrencyInput(otherIncomeAmountLocator.getFormFieldLocator(), otherIncome);
        clearAndSendKeysToTextBox(otherIncomeSourceLocator.getFormFieldLocator(), otherIncomeSource, otherIncomeSourceMaxLength);
    }

    private void setValidNewCreditLimit(By by) throws Exception {
        int currentCreditLimit = common.getAmountToIntByFormat(getLabelText(by));

        int newLimit = currentCreditLimit + 1;
        if (newLimit < minCreditLimitAmount.intValue())
            newLimit = minCreditLimitAmount.intValue() + 1;

        setNewCreditLimit(String.valueOf(newLimit));
    }

    private void verifyEmployerNameFormatValidation(String employerName) throws Exception {
        validateTextFields(employerName, employerNameLocator.getFormFieldLocator(),
                employerNameLocator.getFieldErrorLabelLocator(), employerNameMaxLength,
                LocaleWeb.CreditLimitIncrease.employerNameRequiredErrorLabel,
                LocaleWeb.CreditLimitIncrease.employerNameFormattingErrorLabel,
                patternEmployerName, true);
    }

    private void verifyEmploymentYearFormatValidation(String year) throws Exception {
        validateYearOrMonth(year, employmentYearLocator.getFormFieldLocator(), employmentYearLocator.getFieldErrorLabelLocator(),
                LocaleWeb.CreditLimitIncrease.employmentDurationYearsRequiredErrorLabel,
                LocaleWeb.CreditLimitIncrease.employmentDurationYearsFormattingErrorLabel);
    }

    private void verifyEmploymentMonthFormatValidation(String month) throws Exception {
        validateYearOrMonth(month, employmentMonthLocator.getFormFieldLocator(), employmentMonthLocator.getFieldErrorLabelLocator(),
                LocaleWeb.CreditLimitIncrease.employmentDurationMonthsRequiredErrorLabel,
                LocaleWeb.CreditLimitIncrease.employmentDurationMonthsFormattingErrorLabel);
    }

    private void verifyJobTitleFormatValidation(String jobTitle) throws Exception {
        validateTextFields(jobTitle, employmentJobTitleLocator.getFormFieldLocator(),
                employmentJobTitleLocator.getFieldErrorLabelLocator(), employmentJobTitleMaxLength,
                LocaleWeb.CreditLimitIncrease.employmentJobTitleRequiredErrorLabel,
                LocaleWeb.CreditLimitIncrease.employmentJobTitleFormattingErrorLabel,
                patternEmploymentJobTitle, true);
    }

    private void verifyOtherHouseholdIncomeSourceFormatValidation(String source) throws Exception {
        validateTextFields(source, otherIncomeSourceLocator.getFormFieldLocator(),
                otherIncomeSourceLocator.getFieldErrorLabelLocator(), otherIncomeSourceMaxLength,
                LocaleWeb.CreditLimitIncrease.otherIncomeSourceRequiredErrorLabel,
                LocaleWeb.CreditLimitIncrease.otherIncomeSourceFormattingErrorLabel,
                patternOtherIncomeSource, false);
    }

    private void selectHousingStatus(By by, int index) throws Exception {
        Select select = new Select(findElementBy(by));
        scrollToElement(findElementBy(by));
        select.selectByIndex(index);
    }

    private void validateAmountFormatLabel(By by, String expectedAmount) throws Exception {
        WebElement label = findElementBy(by);
        scrollToElement(label);
        String actualText = replaceNBSP(label.getText());
        assertTrue(common.isAmountFormatMatchWithActualAmount(actualText, new BigDecimal(expectedAmount.trim())),
                String.format("Actual amount '%s' does not match expected amount '%s'", actualText, expectedAmount));
    }

    private void validatePresence(By by) throws Exception {
        WebElement element = findElementBy(by);
        scrollToElement(element);
        assertTrue(isElementExistsOnScreenBy(by), "The element by locator '%s' is not present.");
    }

    private String getLabelText(By by) throws Exception {
        WebElement label = findElementBy(by);
        scrollToElement(label);
        return replaceNBSP(label.getText());
    }

    private void SendSpecialKeys(By by, Keys keys) throws Exception {
        WebElement element = findElementBy(by);
        scrollToElement(element);
        element.sendKeys(keys);
    }

    private void validateYearOrMonth(String number, By textboxBy, By errorLabelBy, String errorMessage, String formatErrorMessage) throws Exception {
        clearAndSendKeysToTextBox(textboxBy, number, 2);
        String textBoxValue = replaceNBSP(getDataFromTextBox(textboxBy));
        SendSpecialKeys(textboxBy, Keys.TAB);

        if (StringUtils.isEmpty(textBoxValue))
            verifyElementText(errorLabelBy, errorMessage);
        else if (!isPatternMatches(textBoxValue, patternNumericOnlyTwoDigit, true))
            verifyElementText(errorLabelBy, formatErrorMessage);
    }

    private void validateTextFields(String text, By textboxBy, By errorLabelBy, int maxLength, String errorMessage, String formatErrorMessage, Pattern pattern, boolean showRequiredError) throws Exception {
        clearAndSendKeysToTextBox(textboxBy, text, maxLength);
        String textBoxValue = replaceNBSP(getDataFromTextBox(textboxBy));

        Logger.logStep(String.format("Validate Text Field by %s and the textbox value is '%s'.", textboxBy.toString(), textBoxValue));
        if (StringUtils.isEmpty(textBoxValue)) {
            if (showRequiredError)
                verifyElementText(errorLabelBy, errorMessage);
        } else if (Arrays.stream(listNotAllowedFrenchCharacters).anyMatch(textBoxValue::contains))
            verifyElementText(errorLabelBy, formatErrorMessage);
        else if (!isPatternMatches(textBoxValue, pattern, true))
            verifyElementText(errorLabelBy, formatErrorMessage);
        else if (textBoxValue.length() > maxLength)
            Assert.assertTrue(false,
                    String.format("Provided text length '%s' is more then expected '%s'.", textBoxValue.length(), maxLength));
    }
}

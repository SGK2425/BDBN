package com.quantum.steps.ui.mortgageAccount.payments.skipMortgagePayment;

import com.quantum.interfaces.SkipMortgagePaymentInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.transactions.SkipMortgagePaymentTransaction;
import com.quantum.steps.ui.globals.freddy.DatePicker;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.InputLocatorProvider;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.apache.commons.lang.StringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public abstract class SkipMortgagePaymentBase extends PageObject_Base implements SkipMortgagePaymentInterface {
    private Takeover takeover = new Takeover(GlobalsWeb.takeoverDivBy, 3);

    private static BigDecimal minPaymentAmount = new BigDecimal("100.00");
    private static BigDecimal maxPaymentAmount = new BigDecimal("99999999.99");
    private static int maxAmountLength = 20;
    private static int minTextAreaLength = 10;
    private static int maxDateLength = 12;

    // Global Locators Start

    private static By introLinkBy = By.xpath("(//fdc-link[@id='skip-payment-step-1-intro-text-link']//a)[1]");
    private static By step3PrintButtonBy = By.id("skip-payment-step-3-print-button"); //TODO: Update Id
    private static By step3ReferenceNumberLabelBy = By.xpath(".//*[contains(@class, 'reference-number')]");

    // Global Locators End

    private static By bmoLogoBy = By.id("mega-menu--secondary-header--logo-image");
    private static By learnMoreAboutSkippingPaymentsLinkBy = By.xpath("(.//fdc-link//a)[1]");
    private static By termsConditionsLinkBy = By.xpath("(.//fdc-link//a)[2]");
    private static By dateOfNextPaymentToolTipIconOpenBy = By.xpath(".//fdc-icon//span[contains(@class, 'icon') and contains(@class, 'information')]");
    private static By dateOfNextPaymentToolTipIconCloseBy = By.xpath(".//fdc-icon//span[contains(@class, 'icon') and contains(@class, 'close')]");

    private InputLocatorProvider numberOfPaymentsToSkip = new InputLocatorProvider("skip-payment-step-1-number-of-skipped-payments-dropdown",
            InputLocatorProvider.ControlType.Dropdown,
            this.takeover.getModalWindowLocator());
    private InputLocatorProvider dateOfNextPayment = new InputLocatorProvider("skip-payment-step-1-payment-date-date-picker",
            InputLocatorProvider.ControlType.DatePicker,
            this.takeover.getModalWindowLocator());
    private InputLocatorProvider haveCoBorrower = new InputLocatorProvider("skip-payment-step-1have-co-borrower",
            InputLocatorProvider.ControlType.RadioGroup,
            this.takeover.getModalWindowLocator());
    private InputLocatorProvider haveGuarantor = new InputLocatorProvider("skip-payment-step-1have-guarantor",
            InputLocatorProvider.ControlType.RadioGroup,
            this.takeover.getModalWindowLocator());
    private InputLocatorProvider additionalDetails = new InputLocatorProvider("skip-payment-step-1-details-text-area",
            InputLocatorProvider.ControlType.TextArea,
            this.takeover.getModalWindowLocator());

    @Override
    public void verifyTakeoverOnStepX(int currentStep) throws Exception {
        //Verify TakeOver Header
        takeover.verifyTakeoverHeader(GlobalsWeb.takeoverHeaderBy, LocaleWeb.SkipMortgagePayment.header);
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
        takeover.verifyExitButtonOnStepX(currentStep, GlobalsWeb.takeoverExitButtonBy, LocaleWeb.SkipMortgagePayment.exitButtonText);
        //Verify Primary Button is present
        takeover.verifyPrimaryButtonOnStepX(currentStep,
                GlobalsWeb.takeoverPrimaryButtonBy,
                LocaleWeb.TakeoverThreeSteps.continueButtonText,
                LocaleWeb.SkipMortgagePayment.step2PrimaryButton,
                LocaleWeb.SkipMortgagePayment.step3PrimaryButton);
        //Verify Print Button is present
        takeover.verifyPrintOnStepX(currentStep, step3PrintButtonBy);
        //Verify Print Button is present
        takeover.verifyReferenceNumberOnStepX(currentStep, step3ReferenceNumberLabelBy, LocaleWeb.SkipMortgagePayment.step3ReferenceNumber);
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
                        numberOfPaymentsToSkip.getFormFieldLocator()).contains(LocaleWeb.SkipMortgagePayment.numberOfPaymentsDefaultText),
                String.format("Selected value of dropdown by '%s' does not contain expected Text '%s'",
                        numberOfPaymentsToSkip.getFormFieldLocator(), LocaleWeb.SkipMortgagePayment.numberOfPaymentsDefaultText));
    }

    @Override
    public void initiateSkipMortgagePayment(boolean haveCoBorrower, boolean haveGuarantor) throws Exception {
        initiateData(haveCoBorrower, haveGuarantor);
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
    public void verifyLearnMoreAboutSkippingPaymentsLinkNavigation() throws Exception {
        verifyLinkNavigation(new ByChained(takeover.getModalWindowLocator(), learnMoreAboutSkippingPaymentsLinkBy),
                LocaleWeb.SkipMortgagePayment.introLink);
    }

    @Override
    public void verifyTermsConditionsLinkNavigation() throws Exception {
        String winHandleBefore = getDriver().getWindowHandle();

        try {
            common.scrollAndClickElement(takeover.getElementFromModal(termsConditionsLinkBy));
            for (String winHandle : getDriver().getWindowHandles()) {
                if (!winHandle.equals(winHandleBefore))
                    getDriver().switchTo().window(winHandle);
            }

            findElementByAndTime(GlobalsWeb.appHeaderIcon, AutomationData.WAIT_TIME_60S);

            String currentURL = getDriver().getCurrentUrl().toLowerCase();
            assertTrue(currentURL.contains(LocaleWeb.SkipMortgagePayment.termsAndConditionsLink.toLowerCase()),
                    String.format("Learn more about skipping payments url %s does not contains %s",
                            currentURL, LocaleWeb.SkipMortgagePayment.termsAndConditionsLink.toLowerCase()));

            getDriver().close();
        }
        finally {
            getDriver().switchTo().window(winHandleBefore);
        }
    }

    @Override
    public void verifyDateOfNextPaymentToolTip() throws Exception {
        findElementBy(new ByChained(this.takeover.getModalWindowLocator(), dateOfNextPaymentToolTipIconOpenBy)).click();
        takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.dateOfNextPaymentToolTip, false);
        waitForElementToLoadBy(new ByChained(this.takeover.getModalWindowLocator(), dateOfNextPaymentToolTipIconCloseBy), AutomationData.WAIT_TIME_5S);
        findElementBy(new ByChained(this.takeover.getModalWindowLocator(), dateOfNextPaymentToolTipIconCloseBy)).click();
        assertFalse(
                isElementExistsOnScreenBy(new ByChained(this.takeover.getModalWindowLocator(), dateOfNextPaymentToolTipIconCloseBy)),
                "Tool tip must be closed.");
    }

    /**
     * Verify Form Data Still Persists
     * @throws Exception
     */
    private void verifyFormDataPersistence() throws Exception {
        takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.mortgageAccount, false);

        assertTrue(getDropdownSelectedOptionText(
                numberOfPaymentsToSkip.getFormFieldLocator()).contains(skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getNumberOfPaymentsToSkip()),
                String.format("Selected value of dropdown by '%s' does not contain expected Text '%s'",
                        numberOfPaymentsToSkip.getFormFieldLocator(), skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getNumberOfPaymentsToSkip()));

        verifyTextBoxData(
                dateOfNextPayment.getFormFieldLocator(),
                common.getFullDateFormat(common.getDate(skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getDateOfNextPayment())),
                false);

        if (skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getHaveCoBorrower()) {
            assertTrue(checkCheckboxCheckedStatus(
                    findElementByIndex(haveCoBorrower.getFormFieldLocator(), 0)),
                    "Have Co-Borrower must be selected as Yes.");
        } else {
            assertTrue(checkCheckboxCheckedStatus(
                    findElementByIndex(haveCoBorrower.getFormFieldLocator(), 1)),
                    "Have Co-Borrower must be selected as No.");
        }

        if (skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getHaveGuarantor()) {
            assertTrue(checkCheckboxCheckedStatus(
                    findElementByIndex(haveGuarantor.getFormFieldLocator(), 0)),
                    "Have Guarantor must be selected as Yes.");
        } else {
            assertTrue(checkCheckboxCheckedStatus(
                    findElementByIndex(haveGuarantor.getFormFieldLocator(), 1)),
                    "Have Guarantor must be selected as No.");
        }

        if (!skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getHaveCoBorrower() &&
                !skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getHaveGuarantor() &&
                !StringUtils.isEmpty(skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getAdditionalDetails()))
        {
            verifyTextBoxData(
                    additionalDetails.getFormFieldLocator(),
                    skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getAdditionalDetails(),
                    false);
        }
    }

    /**
     * Verify Required Fields
     *
     * @throws Exception
     */
    private void verifyRequiredFields() throws Exception {
        verifyElementText(numberOfPaymentsToSkip.getFieldErrorLabelLocator(),
                LocaleWeb.SkipMortgagePayment.numberOfPaymentsRequiredFieldError);
        verifyElementText(dateOfNextPayment.getFieldErrorLabelLocator(),
                LocaleWeb.SkipMortgagePayment.dateOfNextPaymentRequiredFieldError);
        verifyElementText(haveCoBorrower.getFieldErrorLabelLocator(),
                LocaleWeb.SkipMortgagePayment.haveCoBorrowerRequiredFieldError);
        verifyElementText(haveGuarantor.getFieldErrorLabelLocator(),
                LocaleWeb.SkipMortgagePayment.haveGuarantorRequiredFieldError);
    }

    /**
     * Verify Format Validations
     *
     * @throws Exception
     */
    private void verifyFormatValidations() throws Exception {
        // Validate date of next payment to be skipped
        validateDateField(dateOfNextPayment,
                LocaleWeb.SkipMortgagePayment.dateOfNextPaymentFormatFieldError);

        // Validate future date of next payment to be skipped
        Calendar dateOfNextPaymentFutureDate = Calendar.getInstance();
        dateOfNextPaymentFutureDate.add(dateOfNextPaymentFutureDate.YEAR, 2);
        clearAndSendKeysToTextBox(dateOfNextPayment.getFormFieldLocator(),
                common.getDateString(dateOfNextPaymentFutureDate.getTime()), maxDateLength);
        verifyElementText(dateOfNextPayment.getFieldErrorLabelLocator(),
                LocaleWeb.SkipMortgagePayment.dateOfNextPaymentFormatNotMoreThanYear);

        // Validate past date of next payment to be skipped
        Calendar dateOfNextPaymentPastDate = Calendar.getInstance();
        dateOfNextPaymentPastDate.add(dateOfNextPaymentPastDate.YEAR, -2);
        clearAndSendKeysToTextBox(dateOfNextPayment.getFormFieldLocator(),
                common.getDateString(dateOfNextPaymentPastDate.getTime()), maxDateLength);
        verifyElementText(dateOfNextPayment.getFieldErrorLabelLocator(),
                LocaleWeb.SkipMortgagePayment.dateOfNextPaymentFormat7DaysFromToday);

        // Validate 7 days range for date of next payment to be skipped
        Calendar dateOfNextPayment7DaysRangeDate = Calendar.getInstance();
        dateOfNextPayment7DaysRangeDate.add(dateOfNextPayment7DaysRangeDate.DATE, 2);
        clearAndSendKeysToTextBox(dateOfNextPayment.getFormFieldLocator(),
                common.getDateString(dateOfNextPayment7DaysRangeDate.getTime()), maxDateLength);
        verifyElementText(dateOfNextPayment.getFieldErrorLabelLocator(),
                LocaleWeb.SkipMortgagePayment.dateOfNextPaymentFormat7DaysFromToday);
    }

    /**
     * Verify All Form Components Are Present Based On Payment Type Selected
     *
     * @throws Exception
     */
    private void verifyComponents() throws Exception {
        takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.intro1, false);
        takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.intro2, false);
        verifyElementAttributeText(introLinkBy, "href", LocaleWeb.SkipMortgagePayment.introLink);
        takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.introLinkText, false);
        takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.mortgageAccount, false);
        takeover.getElementByInnerText(skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getMortgageAccount(), false);
        takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.allFieldsRequired, false);

        isElementExists(numberOfPaymentsToSkip.getFormFieldLocator());
        verifyElementText(numberOfPaymentsToSkip.getFieldLabelLocator(), LocaleWeb.SkipMortgagePayment.numberOfPayments);

        isElementExists(dateOfNextPayment.getFormFieldLocator());
        verifyElementText(dateOfNextPayment.getFieldLabelLocator(), LocaleWeb.SkipMortgagePayment.dateOfNextPayment);
        verifyElementText(dateOfNextPayment.getFieldInfoLocator(), LocaleWeb.SkipMortgagePayment.dateOfNextPaymentInfo);

        takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.haveCoBorrower, false);
        takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.haveCoBorrowerYes, false);
        takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.haveCoBorrowerNo, false);
        findElementByIndex(haveCoBorrower.getFormFieldInteractiveElementLocator(), 0);
        findElementByIndex(haveCoBorrower.getFormFieldInteractiveElementLocator(), 1);

        takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.haveGuarantor, false);
        takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.haveGuarantorYes, false);
        takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.haveGuarantorNo, false);
        findElementByIndex(haveGuarantor.getFormFieldInteractiveElementLocator(), 0);
        findElementByIndex(haveGuarantor.getFormFieldInteractiveElementLocator(), 1);

        takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.additionalDetails, false);
        takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.additionalDetailsLabel, false);
        isElementExists(additionalDetails.getFormFieldLocator());

        //TODO: Failure
        //takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.termsAndConditionsHelpText, false);
        takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.termsAndConditionsLinkText, false);
    }

    /**
     * Verify Step 3 Confirmation Components Are Present Based On Payment Type Selected
     *
     * @throws Exception
     */
    private void verifyConfirmation() throws Exception {
        if(skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getHaveCoBorrower() || skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getHaveGuarantor())
            throw new Exception("User cannot proceed to step 3 if co borrower or guarantor is present.");

        takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.step3Header, false);
        takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.step3SubHeader, false);
        takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.step3MortgageAccount, false);
        takeover.getElementByInnerText(skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getMortgageAccount(), false);
        takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.step3numberOfPayments, false);
        takeover.getElementByInnerText(skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getNumberOfPaymentsToSkip(), false);
        takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.step3dateOfNextPayment, false);
        //TODO: Date format issue
//        takeover.getElementByInnerText(
//                common.getFullDateFormat(
//                        common.getDate(skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getDateOfNextPayment())), false);

        takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.step3CoBorrower, false);
        if(skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getHaveCoBorrower())
            takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.haveCoBorrowerYes, false);
        else
            takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.haveCoBorrowerNo, false);

        takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.step3Guarantor, false);
        if(skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getHaveGuarantor())
            takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.haveGuarantorYes, false);
        else
            takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.haveGuarantorNo, false);

        if (!StringUtils.isEmpty(skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getAdditionalDetails()))
        {
            takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.step3AdditionalDetails, false);
            takeover.getElementByInnerText(skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getAdditionalDetails(), false);
        }
    }

    /**
     * Verify Step 2 Details Components Are Present Based On Payment Type Selected
     *
     * @throws Exception
     */
    private void verifyDetails() throws Exception {
        if(skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getHaveCoBorrower() || skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getHaveGuarantor())
            throw new Exception("User cannot proceed to step 2 if co borrower or guarantor is present.");

        takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.step2Header, false);
        takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.step2MortgageAccount, false);
        takeover.getElementByInnerText(skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getMortgageAccount(), false);
        takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.step2numberOfPayments, false);
        takeover.getElementByInnerText(skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getNumberOfPaymentsToSkip(), false);
        takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.step2dateOfNextPayment, false);
        //TODO: Date format issue
//        takeover.getElementByInnerText(
//                common.getFullDateFormat(
//                        common.getDate(skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getDateOfNextPayment())), false);

        takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.step2CoBorrower, false);
        if(skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getHaveCoBorrower())
            takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.haveCoBorrowerYes, false);
        else
            takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.haveCoBorrowerNo, false);

        takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.step2Guarantor, false);
        if(skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getHaveGuarantor())
            takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.haveGuarantorYes, false);
        else
            takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.haveGuarantorNo, false);

        if (!skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getHaveCoBorrower() &&
                !skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getHaveGuarantor() &&
                !StringUtils.isEmpty(skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getAdditionalDetails()))
        {
            takeover.getElementByInnerText(LocaleWeb.SkipMortgagePayment.step2AdditionalDetails, false);
            takeover.getElementByInnerText(skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getAdditionalDetails(), false);
        }
    }

    /**
     * Fill Data To Form On Step 1 Based On Payment Type Selected
     *
     * @throws Exception
     */
    private void fillData() throws Exception {
        wipeOutTextBox(additionalDetails.getFormFieldLocator(), true);

        selectDropdownByVisibleText(numberOfPaymentsToSkip.getFormFieldLocator(),
                skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getNumberOfPaymentsToSkip(), true);

        selectDate(dateOfNextPayment.getFormFieldLocator(),
                dateOfNextPayment.getFormFieldInteractiveElementLocator(),
                skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getDateOfNextPayment());

        if (skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getHaveCoBorrower())
            common.scrollAndClickElement(findElementByIndex(haveCoBorrower.getFormFieldInteractiveElementLocator(), 0));
        else
            common.scrollAndClickElement(findElementByIndex(haveCoBorrower.getFormFieldInteractiveElementLocator(), 1));

        if (skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getHaveGuarantor())
            common.scrollAndClickElement(findElementByIndex(haveGuarantor.getFormFieldInteractiveElementLocator(), 0));
        else
            common.scrollAndClickElement(findElementByIndex(haveGuarantor.getFormFieldInteractiveElementLocator(), 1));

        if (!skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getHaveCoBorrower() &&
                !skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getHaveGuarantor() &&
                !StringUtils.isEmpty(skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getAdditionalDetails()))
            clearAndSendKeysToTextBox(additionalDetails.getFormFieldLocator(),
                    skipMortgagePaymentTransaction.getSkipMortgagePaymentData().getAdditionalDetails(),
                    minTextAreaLength, true);
    }

    /**
     * Initiate The Data Transfer Object
     *
     * @throws Exception
     */
    private void initiateData(boolean haveCoBorrower, boolean haveGuarantor) throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);

        List<WebElement> options = getDorpdownOptions(numberOfPaymentsToSkip.getFormFieldLocator());
        if (options.size() < 2)
            throw new Exception("List must have at-least one option to select.");

        Calendar calendar = Calendar.getInstance();
        calendar.add(calendar.MONTH, getRandomNumber(2, 10));

        skipMortgagePaymentTransaction.setSkipMortgagePaymentData(new SkipMortgagePaymentTransaction.SkipMortgagePaymentData());
        skipMortgagePaymentTransaction.getSkipMortgagePaymentData().setMortgageAccount(AutomationData.getLinkedMortgageAccountToClick());
        skipMortgagePaymentTransaction.getSkipMortgagePaymentData().setNumberOfPaymentsToSkip(options.get(getRandomNumber(1, options.size() - 1)).getText());
        skipMortgagePaymentTransaction.getSkipMortgagePaymentData().setDateOfNextPayment(common.getLocalDate(calendar.getTime()));
        skipMortgagePaymentTransaction.getSkipMortgagePaymentData().setHaveCoBorrower(haveCoBorrower);
        skipMortgagePaymentTransaction.getSkipMortgagePaymentData().setHaveGuarantor(haveGuarantor);

        if (getRandomTrueOrFalse())
            skipMortgagePaymentTransaction.getSkipMortgagePaymentData().setAdditionalDetails((AutomationData.getFakeData()).lorem().fixedString(getRandomNumber(100, 200)));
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
}
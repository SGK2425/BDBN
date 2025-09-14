package com.quantum.steps.ui.creditCardStatements.requestStatement;

import com.quantum.interfaces.RequestStatementCopyInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.transactions.RequestStatementCopyTransaction;
import com.quantum.steps.ui.globals.freddy.DatePicker;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.InputLocatorProvider;
import com.quantum.steps.ui.globals.freddy.Takeover;
import oracle.ucp.util.Pair;
import org.apache.commons.lang.StringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.math.BigDecimal;
import java.util.*;
import java.util.regex.Pattern;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public abstract class RequestStatementCopyBase extends PageObject_Base implements RequestStatementCopyInterface {
    private static String requestStatementCopyTakeoverPathBy = "//app-request-statement//fdc-takeover//div[@role='dialog']";
    private static By requestStatementCopyTakeoverBy = By.xpath("//app-request-statement//fdc-takeover//div[@role='dialog']");
    private Takeover takeover = new Takeover(requestStatementCopyTakeoverBy, 3);

    private static Pattern patternAddressFields = Pattern.compile("^[a-zA-ZÀ-ÿ0-9-_#. ]+$");
    private static Pattern patternPostalCode = Pattern.compile("[a-zA-Z][0-9][a-zA-Z][0-9][a-zA-Z][0-9]");

    private static String[] listNotAllowedFrenchCharacters = {"Æ", "æ", "Ä", "ä", "Ë", "ë", "Î", "î", "Œ", "œ", "Ö", "ö", "Ù", "ù", "Ÿ", "ÿ"};

    private static int maxIndividualStatementsCount = 3;
    private static int streetNumberMaxLength = 6;
    private static int streetNameMaxLength = 35;
    private static int aptOrSuiteNumberMaxLength = 6;
    private static int cityMaxLength = 20;
    private static int postalCodeMaxLength = 6;

    //Enter details locators start

    private static By explanatoryTextContainerID = By.xpath(String.format("%s//*[contains(@id,'rsc-step2-total-title')]", requestStatementCopyTakeoverPathBy));
    private static By optionHeaderContainerID = By.xpath("//*[contains(@id,'request-statement-step1-statement-option')]//legend");

    private static String datePickerIndividualDynamicID = "request-statement-step1-individual-date-%s";

    private static List<InputLocatorProvider> datePickerIndividualList = List.of(
        new InputLocatorProvider(String.format(datePickerIndividualDynamicID, 0), requestStatementCopyTakeoverBy),
        new InputLocatorProvider(String.format(datePickerIndividualDynamicID, 1), requestStatementCopyTakeoverBy),
        new InputLocatorProvider(String.format(datePickerIndividualDynamicID, 2), requestStatementCopyTakeoverBy)
    );

    private InputLocatorProvider statementOption =
            new InputLocatorProvider("request-statement-step1-statement-option",
                    InputLocatorProvider.ControlType.RadioGroup,
                    this.takeover.getModalWindowLocator());

    private InputLocatorProvider statementAddressType =
            new InputLocatorProvider("request-statement-step1-address-type",
                    InputLocatorProvider.ControlType.RadioGroup,
                    this.takeover.getModalWindowLocator());

    private static By addAnotherStatementLinkBy = By.xpath(String.format("%s//*[contains(@id,'request-statement-step1-add-another-statement')]",
            requestStatementCopyTakeoverPathBy));
    private static String deleteIndividualButtonDynamicID = "rsc-%s-delete";
    private static String deleteIndividualButtonDynamicXpath = String.format("%s//fdc-link[contains(@id,'%s')]//a", requestStatementCopyTakeoverPathBy, deleteIndividualButtonDynamicID);
    private static By addressTypeOptionLabelBy = By.xpath(String.format("%s//*[contains(@id,'request-statement-step1-address-type')]//legend",
            requestStatementCopyTakeoverPathBy));

    private static InputLocatorProvider datePickerSeriesFromLocator = new InputLocatorProvider("request-statement-step1-series-from");
    private static InputLocatorProvider datePickerSeriesToLocator = new InputLocatorProvider("request-statement-step1-series-to");

    private static InputLocatorProvider streetNumberLocator = new InputLocatorProvider("rsc-street-number");
    private static InputLocatorProvider streetNameLocator = new InputLocatorProvider("rsc-street-name");
    private static InputLocatorProvider aptOrSuiteNumberLocator = new InputLocatorProvider("rsc-unit-number");
    private static InputLocatorProvider cityLocator = new InputLocatorProvider("rsc-city");
    private static InputLocatorProvider provinceLocator = new InputLocatorProvider("rsc-province", InputLocatorProvider.ControlType.Dropdown);
    private static InputLocatorProvider postalCodeLocator = new InputLocatorProvider("rsc-postal-code");

    private static By addressHomeBy = By.xpath(String.format("%s//*[contains(@id,'request-statement-step1-home-address')]", requestStatementCopyTakeoverPathBy));

    //Enter details locators end

    //Verify details locators start

    private static By step2EstimatedCostValueLabelBy = By.xpath(String.format("%s//*[contains(@id,'request-statement-step-2-estimated-cost') and not(contains(@id, 'label'))]", requestStatementCopyTakeoverPathBy));

    //Verify details locators end

    //Confirmation locators start

    private static By step3PrintButtonBy = By.xpath(String.format("%s//*[contains(@id,'request-statement-print-button')]", requestStatementCopyTakeoverPathBy));
    private static By step3ReferenceNumberLabelBy = By.xpath(String.format("%s//*[contains(@id,'request-statement-success-reference')]", requestStatementCopyTakeoverPathBy));

    //Confirmation locators end

    @Override
    public void verifyTakeoverOnStepX(int currentStep) throws Exception {
        //Verify TakeOver Header
        takeover.verifyTakeoverHeader(GlobalsWeb.takeoverHeaderBy, LocaleWeb.RequestStatementCopy.header);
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
                LocaleWeb.RequestStatementCopy.step2Confirm,
                LocaleWeb.TakeoverThreeSteps.closeButtonText);
        //Verify Print Button is present
        takeover.verifyPrintOnStepX(currentStep, step3PrintButtonBy);
        //Verify Print Button is present
        takeover.verifyReferenceNumberOnStepX(currentStep, step3ReferenceNumberLabelBy);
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
    public void initiateRequestStatementCopy(boolean isHomeAddress, boolean isIndividual, int noOfStatements) throws Exception {
        initiateData(isHomeAddress, isIndividual, noOfStatements);
        selectFormOptions();
    }

    @Override
    public void enterValidDataToForm() throws Exception {
        fillData();
    }

    @Override
    public void verifyCreditCardStatementDetails() throws Exception {
        verifyDetails();
    }

    @Override
    public void verifyConfirmationDetails() throws Exception {
        verifyConfirmation();
    }

    @Override
    public void verifyFieldsValidation(
            String[] streetNumberVerificationData,
            String[] streetNameVerificationData,
            String[] apartmentNumberVerificationData,
            String[] cityVerificationData,
            int[] provinceVerificationData,
            String[] postalCodeVerificationData
    ) throws Exception {

        if (requestStatementCopyTransaction.getRequestStatementCopyData().getIsIndividual()) {
            verifyIndividualStatements();
        } else {
            verifySeriesStatements();
        }

        if (!requestStatementCopyTransaction.getRequestStatementCopyData().getIsHomeAddress()) {
            verifyAlternateAddress(
                    streetNumberVerificationData,
                    streetNameVerificationData,
                    apartmentNumberVerificationData,
                    cityVerificationData,
                    provinceVerificationData,
                    postalCodeVerificationData
            );
        }
    }

    @Override
    public void verifyFormDataStillPersists() throws Exception {
        if (requestStatementCopyTransaction.getRequestStatementCopyData().getIsIndividual()) {
            verifyIndividualStatementFormElements();
        } else {
            verifySeriesStatementsFormElements();
        }

        if (requestStatementCopyTransaction.getRequestStatementCopyData().getIsHomeAddress()) {
            verifyHomeAddressFormElements();
        } else {
            verifyAlternateAddressFormElements();
        }
    }

    @Override
    public void userDeleteXNumberOfIndividualStatement(int individualStatementCount) throws Exception {
        if (individualStatementCount >= maxIndividualStatementsCount)
            throw new Exception(String.format("The individual statements delete count %s cannot be more than or equals the max individual statements %s"
                    , individualStatementCount, maxIndividualStatementsCount));

        if (individualStatementCount > requestStatementCopyTransaction.getRequestStatementCopyData().getListIndividualStatements().size() - 1)
            throw new Exception(String.format("The individual statements delete count %s cannot be more than or equals the individual statements list size %s"
                    , individualStatementCount, requestStatementCopyTransaction.getRequestStatementCopyData().getListIndividualStatements().size()));

        for (int j = requestStatementCopyTransaction.getRequestStatementCopyData().getListIndividualStatements().size() - 1; j > 0; j--) {
            common.scrollAndClickElement(getDynamicLocatorByXpath(deleteIndividualButtonDynamicXpath, j));

            requestStatementCopyTransaction.getRequestStatementCopyData().getListIndividualStatements().remove(j);
        }
    }

    @Override
    public void userAddXNumberOfIndividualStatement(int individualStatementCount) throws Exception {
        if(individualStatementCount > maxIndividualStatementsCount)
            throw new Exception(String.format("The individual statement add count %s cannot be more than or equals the max individual statements %s"
                    , individualStatementCount, maxIndividualStatementsCount));

        if(individualStatementCount + requestStatementCopyTransaction.getRequestStatementCopyData().getListIndividualStatements().size() > maxIndividualStatementsCount)
            throw new Exception(String.format("The individual statement add count %s cannot be more than or equals the max individual statements %s"
                    , individualStatementCount + requestStatementCopyTransaction.getRequestStatementCopyData().getListIndividualStatements().size(), maxIndividualStatementsCount));

        for (int i = 0; i < individualStatementCount; i++) {
            requestStatementCopyTransaction.getRequestStatementCopyData().getListIndividualStatements().add(getRandomMonthAndYear());

            if (i < maxIndividualStatementsCount - 1) {
                common.scrollAndClickElement(addAnotherStatementLinkBy);
            }
        }
    }

    @Override
    public void userEditNumberXIndividualStatement(int index) throws Exception {
        index--;

        if(index < 0)
            throw new Exception(String.format("User can't edit individual statement at index %s.", index));

        requestStatementCopyTransaction.getRequestStatementCopyData().getListIndividualStatements().set(index, getRandomMonthAndYear());
    }

    @Override
    public void verifyFormComponents() throws Exception {
        verifyElementText(explanatoryTextContainerID, LocaleWeb.RequestStatementCopy.explanatoryTextHeader);
        verifyElementText(explanatoryTextContainerID, LocaleWeb.RequestStatementCopy.explanatoryText);
        verifyElementText(optionHeaderContainerID, LocaleWeb.RequestStatementCopy.optionHeader);

        verifyElementText(findElementByIndex(statementOption.getFormFieldInteractiveElementLocator(), 0),
                LocaleWeb.RequestStatementCopy.optionIndividualStatement);
        verifyElementText(findElementByIndex(statementOption.getFormFieldInteractiveElementLocator(), 1),
                LocaleWeb.RequestStatementCopy.optionSeriesOfStatements);

        verifyElementText(addressTypeOptionLabelBy, LocaleWeb.RequestStatementCopy.optionMailingAddressHeader);
        verifyElementText(findElementByIndex(statementAddressType.getFormFieldInteractiveElementLocator(), 0),
                LocaleWeb.RequestStatementCopy.optionHomeAddress);
        verifyElementText(findElementByIndex(statementAddressType.getFormFieldInteractiveElementLocator(), 1),
                LocaleWeb.RequestStatementCopy.optionOtherAddress);

        if (requestStatementCopyTransaction.getRequestStatementCopyData().getIsIndividual()) {
            if (maxIndividualStatementsCount != requestStatementCopyTransaction.getRequestStatementCopyData().getListIndividualStatements().size())
            {
                validatePresence(addAnotherStatementLinkBy);
                verifyInnerText(addAnotherStatementLinkBy, LocaleWeb.RequestStatementCopy.additionalIndividualStatement);
            }

            for (int i = 0; i < requestStatementCopyTransaction.getRequestStatementCopyData().getListIndividualStatements().size(); i++) {
                if(requestStatementCopyTransaction.getRequestStatementCopyData().getListIndividualStatements().size() > 1)
                    validatePresence(getDynamicLocatorByID(deleteIndividualButtonDynamicID, i, requestStatementCopyTakeoverBy));
                else
                    assertFalse(isElementExistsOnScreenBy(getDynamicLocatorByID(deleteIndividualButtonDynamicID, i, requestStatementCopyTakeoverBy)),
                            "Delete button exists for single balance transfer.");

                verifyElementText(datePickerIndividualList.get(i).getFieldLabelLocator(), LocaleWeb.RequestStatementCopy.datePickerHeaderIndividual);
                validatePresence(datePickerIndividualList.get(i).getFormFieldLocator());
                verifyElementText(datePickerIndividualList.get(i).getFieldInfoLocator(), LocaleWeb.RequestStatementCopy.datePickerDateFormat);
            }
        } else {
            verifyElementText(datePickerSeriesFromLocator.getFieldLabelLocator(), LocaleWeb.RequestStatementCopy.statementRangeFromTitle);
            validatePresence(datePickerSeriesFromLocator.getFormFieldLocator());
            verifyElementText(datePickerSeriesFromLocator.getFieldInfoLocator(), LocaleWeb.RequestStatementCopy.datePickerDateFormat);

            verifyElementText(datePickerSeriesToLocator.getFieldLabelLocator(), LocaleWeb.RequestStatementCopy.statementRangeToTitle);
            validatePresence(datePickerSeriesToLocator.getFormFieldLocator());
            verifyElementText(datePickerSeriesToLocator.getFieldInfoLocator(), LocaleWeb.RequestStatementCopy.datePickerDateFormat);
        }

        if (!requestStatementCopyTransaction.getRequestStatementCopyData().getIsHomeAddress()) {
            verifyElementText(streetNumberLocator.getFieldLabelLocator(), LocaleWeb.RequestStatementCopy.streetNumber);
            validatePresence(streetNumberLocator.getFormFieldLocator());
            verifyElementText(streetNameLocator.getFieldLabelLocator(), LocaleWeb.RequestStatementCopy.streetName);
            validatePresence(streetNameLocator.getFormFieldLocator());
            verifyElementText(aptOrSuiteNumberLocator.getFieldLabelLocator(), LocaleWeb.RequestStatementCopy.aptOrSuiteNumber);
            validatePresence(aptOrSuiteNumberLocator.getFormFieldLocator());
            verifyElementText(cityLocator.getFieldLabelLocator(), LocaleWeb.RequestStatementCopy.city);
            validatePresence(cityLocator.getFormFieldLocator());
            verifyElementText(provinceLocator.getFieldLabelLocator(), LocaleWeb.RequestStatementCopy.province);
            validatePresence(provinceLocator.getFormFieldLocator());
            verifyElementText(postalCodeLocator.getFieldLabelLocator(), LocaleWeb.RequestStatementCopy.postalCode);
            validatePresence(postalCodeLocator.getFormFieldLocator());
        }
    }

    @Override
    public void verifyInitialView() throws Exception {
        assertTrue(checkCheckboxCheckedStatus(findElementByIndex(statementOption.getFormFieldLocator(), 0)),
                "The individual option must be selected by default.");
        assertTrue(checkCheckboxCheckedStatus(findElementByIndex(statementAddressType.getFormFieldLocator(), 0)),
                "Home address must be selected as default option.");

        validatePresence(addAnotherStatementLinkBy);
    }

    private void verifyIndividualStatementFormElements() throws Exception {
        for (int i = 0; i < requestStatementCopyTransaction.getRequestStatementCopyData().getListIndividualStatements().size(); i++) {
            verifyTextBoxData(datePickerIndividualList.get(i).getFormFieldLocator(),
                    common.getMonthAndYearFormat(requestStatementCopyTransaction.getRequestStatementCopyData().getListIndividualStatements().get(i), false), false);
        }
    }

    private void verifySeriesStatementsFormElements() throws Exception {
        verifyTextBoxData(datePickerSeriesFromLocator.getFormFieldLocator(),
                common.getMonthAndYearFormat(requestStatementCopyTransaction.getRequestStatementCopyData().getSeriesFromDate(), false), false);

        verifyTextBoxData(datePickerSeriesToLocator.getFormFieldLocator(),
                common.getMonthAndYearFormat(requestStatementCopyTransaction.getRequestStatementCopyData().getSeriesToDate(), false), false);
    }

    private void verifyAlternateAddressFormElements() throws Exception {
        verifyTextBoxData(streetNumberLocator.getFormFieldLocator(),
                requestStatementCopyTransaction.getRequestStatementCopyData().getAlternateAddress().getStreetNumber(), false);

        verifyTextBoxData(streetNameLocator.getFormFieldLocator(),
                requestStatementCopyTransaction.getRequestStatementCopyData().getAlternateAddress().getStreetName(), false);

        verifyTextBoxData(aptOrSuiteNumberLocator.getFormFieldLocator(),
                requestStatementCopyTransaction.getRequestStatementCopyData().getAlternateAddress().getApartmentNumber(), false);

        verifyTextBoxData(cityLocator.getFormFieldLocator(),
                requestStatementCopyTransaction.getRequestStatementCopyData().getAlternateAddress().getCity(), false);

        verifyTextBoxData(provinceLocator.getFormFieldLocator(),
                requestStatementCopyTransaction.getRequestStatementCopyData().getAlternateAddress().getProvinceCode(), false);

        verifyTextBoxData(postalCodeLocator.getFormFieldLocator(),
                requestStatementCopyTransaction.getRequestStatementCopyData().getAlternateAddress().getPostalCode(), true);
    }

    private void verifyHomeAddressFormElements() throws Exception {
        findElementByInnerTextInTakeover(requestStatementCopyTransaction.getRequestStatementCopyData().getHomeAddress1(), true);
        findElementByInnerTextInTakeover(requestStatementCopyTransaction.getRequestStatementCopyData().getHomeAddress2(), true);
    }

    private void verifyIndividualStatements() throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar c = Calendar.getInstance();
        int endYear = c.get(Calendar.YEAR);
        int invalidPreviousYear = endYear - 8;
        int invalidFutureYear = endYear + 1;

        for (int i = 0; i < requestStatementCopyTransaction.getRequestStatementCopyData().getListIndividualStatements().size(); i++) {
            //Required field validations
            waitForElementToLoadBy(datePickerIndividualList.get(i).getFieldErrorLabelLocator(), false, AutomationData.WAIT_TIME_5S);
            verifyElementText(datePickerIndividualList.get(i).getFieldErrorLabelLocator(), LocaleWeb.RequestStatementCopy.statementIndividualRequiredFieldError);

            //7 years ago field validations
            clearAndSendKeysToCalanderBox(datePickerIndividualList.get(i).getFormFieldLocator(), String.format("%s/%s", "01", invalidPreviousYear));
            waitForElementToLoadBy(datePickerIndividualList.get(i).getFieldErrorLabelLocator(), false, AutomationData.WAIT_TIME_5S);
            verifyElementText(datePickerIndividualList.get(i).getFieldErrorLabelLocator(), LocaleWeb.RequestStatementCopy.statement7YearsAgoDateError);

            //Future date field validations
            clearAndSendKeysToCalanderBox(datePickerIndividualList.get(i).getFormFieldLocator(), String.format("%s/%s", "01", invalidFutureYear));
            waitForElementToLoadBy(datePickerIndividualList.get(i).getFieldErrorLabelLocator(), false, AutomationData.WAIT_TIME_5S);
            verifyElementText(datePickerIndividualList.get(i).getFieldErrorLabelLocator(), LocaleWeb.RequestStatementCopy.statementFutureDateError);

            //No validations
            clearAndSendKeysToCalanderBox(datePickerIndividualList.get(i).getFormFieldLocator(), getRandomMonthAndYear());
            assertFalse(isElementExistsOnScreenBy(datePickerIndividualList.get(i).getFieldErrorLabelLocator()),
                    String.format("The element by locator '%s' must not present.", datePickerSeriesToLocator.getFormFieldLocator()));
        }
    }

    private void verifySeriesStatements() throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar c = Calendar.getInstance();
        int endYear = c.get(Calendar.YEAR);
        int invalidPreviousYear = endYear - 8;
        int invalidFutureYear = endYear + 1;
        int invalidFromDate = endYear - 4;
        int invalidToDate = endYear - 5;
        int validFromDate = endYear - 5;
        int validToDate = endYear - 4;

        //Required field validations
        verifyElementText(datePickerSeriesFromLocator.getFieldErrorLabelLocator(), LocaleWeb.RequestStatementCopy.statementRangeFromRequiredFieldError);
        verifyElementText(datePickerSeriesToLocator.getFieldErrorLabelLocator(), LocaleWeb.RequestStatementCopy.statementRangeToRequiredFieldError);

        //7 years ago field validations
        clearAndSendKeysToCalanderBox(datePickerSeriesFromLocator.getFormFieldLocator(), String.format("%s/%s", "01", invalidPreviousYear));
        clearAndSendKeysToCalanderBox(datePickerSeriesToLocator.getFormFieldLocator(), String.format("%s/%s", "01", invalidPreviousYear));
        verifyElementText(datePickerSeriesFromLocator.getFieldErrorLabelLocator(), LocaleWeb.RequestStatementCopy.statement7YearsAgoDateError);
        verifyElementText(datePickerSeriesToLocator.getFieldErrorLabelLocator(), LocaleWeb.RequestStatementCopy.statement7YearsAgoDateError);

        //Future date field validations
        clearAndSendKeysToCalanderBox(datePickerSeriesFromLocator.getFormFieldLocator(), String.format("%s/%s", "01", invalidFutureYear));
        clearAndSendKeysToCalanderBox(datePickerSeriesToLocator.getFormFieldLocator(), String.format("%s/%s", "01", invalidFutureYear));
        verifyElementText(datePickerSeriesFromLocator.getFieldErrorLabelLocator(), LocaleWeb.RequestStatementCopy.statementFutureDateError);
        verifyElementText(datePickerSeriesToLocator.getFieldErrorLabelLocator(), LocaleWeb.RequestStatementCopy.statementFutureDateError);

        //To date after from date validations
        clearAndSendKeysToCalanderBox(datePickerSeriesFromLocator.getFormFieldLocator(), String.format("%s/%s", "01", invalidFromDate));
        clearAndSendKeysToCalanderBox(datePickerSeriesToLocator.getFormFieldLocator(), String.format("%s/%s", "01", invalidToDate));
        assertFalse(isElementExistsOnScreenBy(datePickerSeriesFromLocator.getFieldErrorLabelLocator()),
                String.format("The element by locator '%s' must not present.", datePickerSeriesFromLocator.getFieldErrorLabelLocator()));
        verifyElementText(datePickerSeriesToLocator.getFieldErrorLabelLocator(), LocaleWeb.RequestStatementCopy.statementRangeToDateAfterFromDateError);

        //No validations fired
        clearAndSendKeysToCalanderBox(datePickerSeriesFromLocator.getFormFieldLocator(), String.format("%s/%s", "01", validFromDate));
        clearAndSendKeysToCalanderBox(datePickerSeriesToLocator.getFormFieldLocator(), String.format("%s/%s", "01", validToDate));
        assertFalse(isElementExistsOnScreenBy(datePickerSeriesFromLocator.getFieldErrorLabelLocator()),
                String.format("The element by locator '%s' must not present.", datePickerSeriesFromLocator.getFieldErrorLabelLocator()));
        assertFalse(isElementExistsOnScreenBy(datePickerSeriesToLocator.getFieldErrorLabelLocator()),
                String.format("The element by locator '%s' must not present.", datePickerSeriesToLocator.getFormFieldLocator()));
    }

    private void verifyAlternateAddress(
            String[] streetNumberVerificationData,
            String[] streetNameVerificationData,
            String[] apartmentNumberVerificationData,
            String[] cityVerificationData,
            int[] provinceVerificationData,
            String[] postalCodeVerificationData
    ) throws Exception {
        // Validate Street Number
        for (String streetNumber : streetNumberVerificationData) {
            validateTextFields(streetNumber, streetNumberLocator.getFormFieldLocator(),
                    streetNumberLocator.getFieldErrorLabelLocator(), streetNumberMaxLength,
                    LocaleWeb.RequestStatementCopy.streetNumberRequiredFieldError,
                    LocaleWeb.RequestStatementCopy.streetNumberFormatFieldError,
                    patternAddressFields, true);
        }

        // Validate Street Name
        for (String streetName : streetNameVerificationData) {
            validateTextFields(streetName, streetNameLocator.getFormFieldLocator(),
                    streetNameLocator.getFieldErrorLabelLocator(), streetNameMaxLength,
                    LocaleWeb.RequestStatementCopy.streetNameRequiredFieldError,
                    LocaleWeb.RequestStatementCopy.streetNameFormatFieldError,
                    patternAddressFields, true);
        }

        // Validate Apartment Number
        for (String apartmentNumber : apartmentNumberVerificationData) {
            validateTextFields(apartmentNumber, aptOrSuiteNumberLocator.getFormFieldLocator(),
                    aptOrSuiteNumberLocator.getFieldErrorLabelLocator(), aptOrSuiteNumberMaxLength,
                    LocaleWeb.RequestStatementCopy.aptOrSuiteNumberRequiredFieldError,
                    LocaleWeb.RequestStatementCopy.aptOrSuiteNumberFormatFieldError,
                    patternAddressFields, false);
        }

        // Validate City
        for (String city : cityVerificationData) {
            validateTextFields(city, cityLocator.getFormFieldLocator(),
                    cityLocator.getFieldErrorLabelLocator(), cityMaxLength,
                    LocaleWeb.RequestStatementCopy.cityRequiredFieldError,
                    LocaleWeb.RequestStatementCopy.cityFormatFieldError,
                    patternAddressFields, true);
        }

        // Validate Province
        for (int provinceIndex : provinceVerificationData) {
            validateDropdownFields(provinceIndex, provinceLocator.getFormFieldLocator(),
                    provinceLocator.getFieldErrorLabelLocator(), LocaleWeb.RequestStatementCopy.provinceRequiredFieldError, true);
        }

        // Validate Postal Code
        for (String postalCode : postalCodeVerificationData) {
            validatePostalFields(postalCode, postalCodeLocator.getFormFieldLocator(),
                    postalCodeLocator.getFieldErrorLabelLocator(), postalCodeMaxLength,
                    LocaleWeb.RequestStatementCopy.postalCodeRequiredFieldError,
                    LocaleWeb.RequestStatementCopy.postalCodeFormatFieldError,
                    patternPostalCode, true);
        }
    }

    private void verifyConfirmation() throws Exception {
        findElementByInnerTextInTakeover(LocaleWeb.RequestStatementCopy.step3SuccessHeader);
        findElementByInnerTextInTakeover(LocaleWeb.RequestStatementCopy.step3SuccessBody);
        findElementByInnerTextInTakeover(LocaleWeb.RequestStatementCopy.step3SuccessMessage);

        if (requestStatementCopyTransaction.getRequestStatementCopyData().getIsIndividual()) {
            for (String statement : requestStatementCopyTransaction.getRequestStatementCopyData().getListIndividualStatements()) {
                findElementByInnerTextInTakeover(common.getMonthAndYearFormat(statement, true));
            }
        } else {
            findElementByInnerTextInTakeover(String.format(LocaleWeb.RequestStatementCopy.step3SeriesFromTo,
                    common.getMonthAndYearFormat(requestStatementCopyTransaction.getRequestStatementCopyData().getSeriesFromDate(), true),
                    common.getMonthAndYearFormat(requestStatementCopyTransaction.getRequestStatementCopyData().getSeriesToDate(), true)));
        }
    }

    private void verifyDetails() throws Exception {
        findElementByInnerTextInTakeover(LocaleWeb.RequestStatementCopy.step2StatementsHeader);
        findElementByInnerTextInTakeover(LocaleWeb.RequestStatementCopy.step2EstimatedCostHeader);
        findElementByInnerTextInTakeover(LocaleWeb.RequestStatementCopy.step2MailingAddressHeader);

        if (requestStatementCopyTransaction.getRequestStatementCopyData().getIsIndividual()) {
            verifyElementText(step2EstimatedCostValueLabelBy,
                    common.getCurrencyFormat(
                            new BigDecimal(
                                    requestStatementCopyTransaction.getRequestStatementCopyData().getCostPerStatement()
                                            * requestStatementCopyTransaction.getRequestStatementCopyData().getListIndividualStatements().size())));
        } else {
            verifyElementText(step2EstimatedCostValueLabelBy,
                    common.getCurrencyFormat(
                            new BigDecimal(
                                    requestStatementCopyTransaction.getRequestStatementCopyData().getCostPerStatement()
                                            * common.getNumberOfMonthsWithinRange(requestStatementCopyTransaction.getRequestStatementCopyData().getSeriesFromDate(),
                                            requestStatementCopyTransaction.getRequestStatementCopyData().getSeriesToDate()))));
        }

        if (requestStatementCopyTransaction.getRequestStatementCopyData().getIsIndividual()) {
            for (String statement : requestStatementCopyTransaction.getRequestStatementCopyData().getListIndividualStatements()) {
                findElementByInnerTextInTakeover(common.getMonthAndYearFormat(statement, true));
            }
        } else {
            findElementByInnerTextInTakeover(String.format(LocaleWeb.RequestStatementCopy.step2SeriesFromTo,
                    common.getMonthAndYearFormat(requestStatementCopyTransaction.getRequestStatementCopyData().getSeriesFromDate(), true),
                    common.getMonthAndYearFormat(requestStatementCopyTransaction.getRequestStatementCopyData().getSeriesToDate(), true)));
        }

        if (requestStatementCopyTransaction.getRequestStatementCopyData().getIsHomeAddress()) {
            findElementByInnerTextInTakeover(requestStatementCopyTransaction.getRequestStatementCopyData().getHomeAddress1(), true);
            findElementByInnerTextInTakeover(requestStatementCopyTransaction.getRequestStatementCopyData().getHomeAddress2(), true);
        } else {
            findElementByInnerTextInTakeover(requestStatementCopyTransaction.getRequestStatementCopyData().getAlternateAddress().getAddress1(), true);
            findElementByInnerTextInTakeover(requestStatementCopyTransaction.getRequestStatementCopyData().getAlternateAddress().getAddress2(), true);
        }
    }

    private void fillData() throws Exception {
        if (requestStatementCopyTransaction.getRequestStatementCopyData().getIsIndividual()) {
            for (int i = 0; i < requestStatementCopyTransaction.getRequestStatementCopyData().getListIndividualStatements().size(); i++) {
                scrollToElement(datePickerIndividualList.get(i).getFormFieldLocator());
                findElementsBy(GlobalsWeb.datePickerButton).get(i).click();
                DatePicker dp = new DatePicker(GlobalsWeb.datePickerLongTerm, GlobalsWeb.selectableLongTermDate, GlobalsWeb.selectableLongTermAttribute,
                        GlobalsWeb.datePickerCloseBtn, AutomationData.WAIT_TIME_5S);

                dp.longTermMonthYear(requestStatementCopyTransaction.getRequestStatementCopyData().getListIndividualStatements().get(i), false);
            }
        } else {
            scrollToElement(datePickerSeriesFromLocator.getFormFieldLocator());
            findElementsBy(GlobalsWeb.datePickerButton).get(0).click();
            DatePicker dpFrom = new DatePicker(GlobalsWeb.datePickerLongTerm, GlobalsWeb.selectableLongTermDate, GlobalsWeb.selectableLongTermAttribute,
                    GlobalsWeb.datePickerCloseBtn, AutomationData.WAIT_TIME_5S);
            dpFrom.longTermMonthYear(requestStatementCopyTransaction.getRequestStatementCopyData().getSeriesFromDate(), false);

            scrollToElement(datePickerSeriesToLocator.getFormFieldLocator());
            findElementsBy(GlobalsWeb.datePickerButton).get(1).click();
            DatePicker dpTo = new DatePicker(GlobalsWeb.datePickerLongTerm, GlobalsWeb.selectableLongTermDate, GlobalsWeb.selectableLongTermAttribute,
                    GlobalsWeb.datePickerCloseBtn, AutomationData.WAIT_TIME_5S);
            dpTo.longTermMonthYear(requestStatementCopyTransaction.getRequestStatementCopyData().getSeriesToDate(), false);
        }

        if (!requestStatementCopyTransaction.getRequestStatementCopyData().getIsHomeAddress()) {
            clearAndSendKeysToTextBox(streetNumberLocator.getFormFieldLocator(),
                    requestStatementCopyTransaction.getRequestStatementCopyData().getAlternateAddress().getStreetNumber(),
                    streetNumberMaxLength);
            clearAndSendKeysToTextBox(streetNameLocator.getFormFieldLocator(),
                    requestStatementCopyTransaction.getRequestStatementCopyData().getAlternateAddress().getStreetName(),
                    streetNameMaxLength);
            clearAndSendKeysToTextBox(aptOrSuiteNumberLocator.getFormFieldLocator(),
                    requestStatementCopyTransaction.getRequestStatementCopyData().getAlternateAddress().getApartmentNumber(),
                    aptOrSuiteNumberMaxLength);
            clearAndSendKeysToTextBox(cityLocator.getFormFieldLocator(),
                    requestStatementCopyTransaction.getRequestStatementCopyData().getAlternateAddress().getCity(),
                    cityMaxLength);
            selectDropdown(provinceLocator.getFormFieldLocator(),
                    requestStatementCopyTransaction.getRequestStatementCopyData().getAlternateAddress().getProvinceCode());
            clearAndSendKeysToTextBox(postalCodeLocator.getFormFieldLocator(),
                    requestStatementCopyTransaction.getRequestStatementCopyData().getAlternateAddress().getPostalCode(),
                    postalCodeMaxLength);
        }
    }

    private void selectFormOptions() throws Exception {
        if (requestStatementCopyTransaction.getRequestStatementCopyData().getIsIndividual()) {
            common.scrollAndClickElement(findElementByIndex(statementOption.getFormFieldInteractiveElementLocator(), 1));
            common.scrollAndClickElement(findElementByIndex(statementOption.getFormFieldInteractiveElementLocator(), 0));

            for (int i = 0; i < requestStatementCopyTransaction.getRequestStatementCopyData().getListIndividualStatements().size() - 1; i++) {
                if (i < maxIndividualStatementsCount - 1)
                    common.scrollAndClickElement(addAnotherStatementLinkBy);
            }
        } else {
            common.scrollAndClickElement(findElementByIndex(statementOption.getFormFieldInteractiveElementLocator(), 0));
            common.scrollAndClickElement(findElementByIndex(statementOption.getFormFieldInteractiveElementLocator(), 1));
        }

        if (requestStatementCopyTransaction.getRequestStatementCopyData().getIsHomeAddress()) {
            common.scrollAndClickElement(findElementByIndex(statementAddressType.getFormFieldInteractiveElementLocator(), 1));
            common.scrollAndClickElement(findElementByIndex(statementAddressType.getFormFieldInteractiveElementLocator(), 0));

            // Home address can be set at this point only and not on initilization
            setHomeAddress();

        } else {
            common.scrollAndClickElement(findElementByIndex(statementAddressType.getFormFieldInteractiveElementLocator(), 0));
            common.scrollAndClickElement(findElementByIndex(statementAddressType.getFormFieldInteractiveElementLocator(), 1));
        }
    }

    private void initiateData(boolean isHomeAddress, boolean isIndividual, int noOfStatements) throws Exception {
        if (isIndividual && noOfStatements > maxIndividualStatementsCount)
            throw new Exception(String.format("No. of individual statements cannot be greater than %s", maxIndividualStatementsCount));

        requestStatementCopyTransaction.setRequestStatementCopyData(new RequestStatementCopyTransaction.RequestStatementCopyData());
        
        requestStatementCopyTransaction.getRequestStatementCopyData().setIsHomeAddress(isHomeAddress);
        requestStatementCopyTransaction.getRequestStatementCopyData().setIsIndividual(isIndividual);

        if (!isHomeAddress) {
            requestStatementCopyTransaction.getRequestStatementCopyData().setAlternateAddress(
                    new RequestStatementCopyTransaction.AlternateAddressData() {{
                        setStreetNumber("1234");
                        setStreetName("My Street Name");
                        setApartmentNumber("13");
                        setCity("My City");
                        setProvinceCode("ON");
                        setProvinceName("Ontario");
                        setPostalCode("M5X1C7");
                    }});
        }

        if (isIndividual) {
            List<String> list = new ArrayList<String>();
            for (int i = 0; i < noOfStatements; i++) {
                list.add(getRandomMonthAndYear());
            }

            requestStatementCopyTransaction.getRequestStatementCopyData().setListIndividualStatements(list);
        } else {
            Pair<String, String> pair = getRandomSeriesMonthAndYear();
            requestStatementCopyTransaction.getRequestStatementCopyData().setSeriesFromDate(pair.get1st());
            requestStatementCopyTransaction.getRequestStatementCopyData().setSeriesToDate(pair.get2nd());
        }
    }

    private String addDayInMiddleToMonthAndYear(int day, String monthAndYear) throws Exception {
        if (monthAndYear.indexOf('/') < 0)
            throw new Exception("From date format is not correct");
        if (monthAndYear.indexOf('/') < 0)
            throw new Exception("To date format is not correct");

        String[] monthAndYearArray = monthAndYear.split("/");
        String monthPassed = monthAndYearArray[0];
        String yearPassed = monthAndYearArray[1];

        if (day < 10)
            return String.format("%s/0%s/%s", monthPassed, day, yearPassed);
        else
            return String.format("%s/%s/%s", monthPassed, day, yearPassed);
    }

    private Pair<String, String> getRandomSeriesFullDate() throws Exception {
        int seriesFromDay = getRandomNumber(1, 25);
        int seriesToDay = getRandomNumber(1, 25);
        String seriesFromDate, seriesToDate;

        Pair<String, String> pair = getRandomSeriesMonthAndYear();
        seriesFromDate = addDayInMiddleToMonthAndYear(seriesFromDay, pair.get1st());
        seriesToDate = addDayInMiddleToMonthAndYear(seriesToDay, pair.get1st());

        return new Pair<>(seriesFromDate, seriesToDate);
    }

    private Pair<String, String> getRandomSeriesMonthAndYear() throws Exception {
        String seriesFromDate, seriesToDate;

        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar c = Calendar.getInstance();
        int endYear = c.get(Calendar.YEAR);
        int startYear = endYear - 6;
        endYear = endYear - 1;

        int seriesStartYear = getRandomNumber(startYear, startYear + 2);
        int seriesEndYear = getRandomNumber(startYear + 3, endYear);

        int seriesStartMonth = getRandomNumber(1, 12);
        int seriesEndMonth = getRandomNumber(1, 12);

        if (seriesStartMonth < 10)
            seriesFromDate = String.format("0%s/%s", seriesStartMonth, seriesStartYear);
        else
            seriesFromDate = String.format("%s/%s", seriesStartMonth, seriesStartYear);

        if (seriesEndMonth < 10)
            seriesToDate = String.format("0%s/%s", seriesEndMonth, seriesEndYear);
        else
            seriesToDate = String.format("%s/%s", seriesEndMonth, seriesEndYear);

        return new Pair<>(seriesFromDate, seriesToDate);
    }

    private String getRandomFullDate() throws Exception {
        return addDayInMiddleToMonthAndYear(getRandomNumber(1, 25), getRandomMonthAndYear());
    }

    private String getRandomMonthAndYear() throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar c = Calendar.getInstance();
        int endYear = c.get(Calendar.YEAR);
        int startYear = endYear - 6;
        endYear = endYear - 1;

        int randomYear = getRandomNumber(startYear, endYear);
        int randomMonth = getRandomNumber(1, 12);

        if (randomMonth < 10)
            return String.format("0%s/%s", randomMonth, randomYear);
        else
            return String.format("%s/%s", randomMonth, randomYear);
    }

    private void setHomeAddress() throws Exception {
        waitForElementToLoadBy(addressHomeBy, false, AutomationData.WAIT_TIME_10S);
        WebElement element = findElementBy(addressHomeBy);
        String[] list = element.getAttribute("innerHTML").split("<br>");
        if (list.length > 1) {
            requestStatementCopyTransaction.getRequestStatementCopyData().setHomeAddress1(list[0]);
            requestStatementCopyTransaction.getRequestStatementCopyData().setHomeAddress2(list[1]);
        } else if (list.length > 0) {
            requestStatementCopyTransaction.getRequestStatementCopyData().setHomeAddress1(list[0]);
            requestStatementCopyTransaction.getRequestStatementCopyData().setHomeAddress2("");
        } else {
            requestStatementCopyTransaction.getRequestStatementCopyData().setHomeAddress1("");
            requestStatementCopyTransaction.getRequestStatementCopyData().setHomeAddress2("");
        }
    }

    private void clearAndSendKeysToCalanderBox(By by, String keys) throws Exception {
        WebElement element = findElementBy(by);
        scrollToElement(element);
        element.sendKeys(Keys.TAB);
        for (int i = 0; i < 12; i++)
            element.sendKeys(Keys.BACK_SPACE);
        element.sendKeys(Keys.TAB);
        for (int i = 0; i < 12; i++)
            element.sendKeys(Keys.DELETE);
        element.sendKeys(Keys.TAB);
        element.sendKeys(keys);
        element.sendKeys(Keys.TAB);
    }

    private void selectDropdown(By by, String value) throws Exception {
        Select select = new Select(findElementBy(by));
        scrollToElement(findElementBy(by));
        select.selectByValue(value);
    }

    private void validatePresence(By by) throws Exception {
        WebElement element = findElementBy(by);
        scrollToElement(element);
        assertTrue(isElementExistsOnScreenBy(by), "The element by locator '%s' is not present.");
    }

    private void findElementByInnerTextInTakeover(String text) throws Exception {
        findElementByInnerTextInTakeover(text, false);
    }

    private void findElementByInnerTextInTakeover(String text, boolean isUpperCase) throws Exception {
        if (isUpperCase)
            text = text.toUpperCase();

        takeover.getElementFromModal(By.xpath(String.format(".//*[text()[contains(., \"%s\")]]", text)), AutomationData.WAIT_TIME_10S);
    }

    private void validateDropdownFields(int option, By dorpdownBy, By errorLabelBy,
                                        String errorMessage, boolean showRequiredError) throws Exception {

        Logger.logAction(String.format("Validate dropdown field by %s and the dropdown selected index is '%s'.", dorpdownBy.toString(), option));

        Select select = new Select(findElementBy(dorpdownBy));
        scrollToElement(findElementBy(dorpdownBy));
        select.selectByIndex(option);

        if (option < 1 && showRequiredError) {
            verifyElementText(errorLabelBy, errorMessage);
        } else {
            assertFalse(isElementExistsOnScreenBy(errorLabelBy), String.format("The element by locator '%s' must not present.", errorLabelBy));
        }
    }

    private void validateTextFields(String text, By textboxBy, By errorLabelBy,
                                    int maxLength, String errorMessage, String formatErrorMessage,
                                    Pattern pattern, boolean showRequiredError) throws Exception {
        WebElement element = findElementBy(textboxBy);
        clearAndSendKeysToTextBox(element, text, maxLength);
        String textBoxValue = getDataFromTextBox(element);

        Logger.logAction(String.format("Validate Text Field by %s and the textbox value is '%s'.", textboxBy.toString(), textBoxValue));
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
        else
            assertFalse(isElementExistsOnScreenBy(errorLabelBy), String.format("The element by locator '%s' must not present.", errorLabelBy));
    }

    private void validatePostalFields(String text, By textboxBy, By errorLabelBy,
                                      int maxLength, String errorMessage, String formatErrorMessage,
                                      Pattern pattern, boolean showRequiredError) throws Exception {
        WebElement element = findElementBy(textboxBy);
        clearAndSendKeysToTextBox(element, text, maxLength);
        String textBoxValue = getDataFromTextBox(element);

        Logger.logAction(String.format("Validate Text Field by %s and the textbox value is '%s'.", textboxBy.toString(), textBoxValue));
        if (StringUtils.isEmpty(textBoxValue)) {
            if (showRequiredError)
                verifyElementText(errorLabelBy, errorMessage);
        } else if (Arrays.stream(listNotAllowedFrenchCharacters).anyMatch(textBoxValue::contains))
            verifyElementText(errorLabelBy, formatErrorMessage);
        else if (!isPatternMatches(textBoxValue, pattern, true))
            verifyElementText(errorLabelBy, formatErrorMessage);
        else if (textBoxValue.length() != maxLength)
            Assert.assertTrue(false,
                    String.format("Provided text length '%s' is not equals '%s'.", textBoxValue.length(), maxLength));
        else
            assertFalse(isElementExistsOnScreenBy(errorLabelBy), String.format("The element by locator '%s' must not present.", errorLabelBy));
    }

    private By getDynamicLocatorByXpath(String locator, int index) {
        return By.xpath(String.format(locator, index));
    }
}
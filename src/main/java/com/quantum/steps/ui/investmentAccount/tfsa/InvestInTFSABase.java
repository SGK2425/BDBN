package com.quantum.steps.ui.investmentAccount.tfsa;

import com.quantum.interfaces.InvestInTFSAInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.transactions.InvestInTFSATransaction;
import com.quantum.steps.ui.globals.freddy.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

import static org.testng.Assert.assertTrue;

public abstract class InvestInTFSABase extends PageObject_Base implements InvestInTFSAInterface {
    private static BigDecimal minAmount = new BigDecimal("50.00");
    private static BigDecimal maxAmount = new BigDecimal("9999999999.99");
    private static int maxDateLength = 20;
    private static int maxAmountLength = 20;
    private static int maxSinLength = 9;
    private static int maxJobRoleLength = 27;
    // Global Locators Start

    private Takeover takeoverInvalidAddress = new Takeover(By.xpath("//app-inline-takeover-error//div[contains(@class,'inline-takeover')]"), 3);

    private List<Takeover> takeovers = List.of(
            new Takeover(By.xpath("//app-tfsa-purchase-step0//div[contains(@class,'inline-takeover')]"), 3),
            new Takeover(By.xpath("//app-tfsa-purchase-step1//div[contains(@class,'inline-takeover')]"), 3),
            new Takeover(By.xpath("//app-tfsa-purchase-step2//div[contains(@class,'inline-takeover')]"), 3),
            new Takeover(By.xpath("//app-tfsa-purchase-step3//div[contains(@class,'inline-takeover')]"), 3));

    private static List<By> titleBys = List.of(
            By.id("tfsa-purchase-step-0-takeover-takeover-title"),
            By.id("tfsa-purchase-step1-inline-takeover-takeover-title"),
            By.id("tfsa-purchase-step-2-takeover-takeover-title"),
            By.id("tfsa-purchase-step-3-takeover-takeover-title"));

    private static List<By> exitButtonBys = List.of(
            By.xpath(".//*[@id='tfsa-purchase-step-0-takeover-takeover-bottom-link']//button"),
            By.xpath(".//*[@id='tfsa-purchase-step1-inline-takeover-takeover-bottom-link']//button"),
            By.xpath(".//*[@id='tfsa-purchase-step-2-takeover-takeover-bottom-link']//button"),
            By.xpath(".//*[@id='tfsa-purchase-step-3-takeover-takeover-bottom-link']//button"));

    private static List<By> primaryButtonBys = List.of(
            By.xpath(".//*[@id='tfsa-purchase-step-0-takeover-takeover-primary-button']//button"),
            By.xpath(".//*[@id='tfsa-purchase-step1-inline-takeover-takeover-primary-button']//button"),
            By.xpath(".//*[@id='tfsa-purchase-step-2-takeover-takeover-primary-button']//button"),
            By.xpath(".//*[@id='tfsa-purchase-step-3-takeover-takeover-primary-button']//button"));

    private static List<By> confirmCancellationHeaderBys = List.of(
            By.xpath("//*[@id='overlay-container']//*[contains(@class, 'dismiss-message')]//h2"),
            By.xpath("//*[@id='overlay-container']//*[contains(@class, 'dismiss-message')]//h2"),
            By.xpath("//*[@id='overlay-container']//*[contains(@class, 'dismiss-message')]//h2"),
            By.xpath("//*[@id='overlay-container']//*[contains(@class, 'dismiss-message')]//h2"));

    private static List<By> confirmCancellationInstructionsBys = List.of(
            By.xpath("//*[@id='overlay-container']//*[contains(@class, 'dismiss-body')]"),
            By.xpath("//*[@id='overlay-container']//*[contains(@class, 'dismiss-body')]"),
            By.xpath("//*[@id='overlay-container']//*[contains(@class, 'dismiss-body')]"),
            By.xpath("//*[@id='overlay-container']//*[contains(@class, 'dismiss-body')]"));

    private static List<By> confirmCancellationLeaveButtonBys = List.of(
            By.xpath("//*[@id='tfsa-purchase-step-0-takeover-banner-primary-button']//span[contains(@class, 'content-span')]"),
            By.xpath("//*[@id='overlay-banner-primary-button']//span[contains(@class, 'content-span')]"),
            By.xpath("//*[@id='tfsa-purchase-step-2-takeover-banner-primary-button']//span[contains(@class, 'content-span')]"),
            By.xpath("//*[@id='tfsa-purchase-step-3-takeover-banner-primary-button']//span[contains(@class, 'content-span')]"));

    private static List<By> confirmCancellationStayButtonBys = List.of(
            By.xpath("//*[@id='tfsa-purchase-step-0-takeover-banner-secondary-button']//span[contains(@class, 'content-span')]"),
            By.xpath("//*[@id='overlay-banner-secondary-button']//span[contains(@class, 'content-span')]"),
            By.xpath("//*[@id='tfsa-purchase-step-2-takeover-banner-secondary-button']//span[contains(@class, 'content-span')]"),
            By.xpath("//*[@id='tfsa-purchase-step-3-takeover-banner-secondary-button']//span[contains(@class, 'content-span')]"));

    private static List<By> stepperProgressBarTextBys = List.of(
            By.id("tfsa-purchase-step-0-inline-takeover-takeover-stepper-step-label"),
            By.id("tfsa-purchase-step1-inline-takeover-takeover-stepper-step-label"),
            By.id("tfsa-purchase-step-2-takeover-takeover-stepper-step-label"),
            By.id("tfsa-purchase-step-3-takeover-takeover-stepper-step-label"));

    private static List<By> stepperTitleBys = List.of(
            By.id("tfsa-purchase-step-0-inline-takeover-takeover-stepper-step-name"),
            By.id("tfsa-purchase-step1-inline-takeover-takeover-stepper-step-name"),
            By.id("tfsa-purchase-step-2-takeover-takeover-stepper-step-name"),
            By.id("tfsa-purchase-step-3-takeover-takeover-stepper-step-name"));

    private static By step2EditButtonBy = By.xpath(".//*[@id='tfsa-purchase-step-2-takeover-takeover-secondary-button']//span[contains(@class, 'content-span')]");
    private static By step3HeaderBy = By.id("tfsa-purchase-step-3-title");
    private static By step3SubHeaderBy = By.id("tfsa-purchase-step-3-description");
    private static By step3PrintButtonBy = By.id("tfsa-purchase-step-3-print-button");
    private static By step3ReferenceNumberLabelBy = By.id("tfsa-purchase-step-3-reference");

    private static By link = By.xpath(".//a[contains(@class, 'link')]");

    // Global Locators End

    // Step 0 Locators
    private static By bmoLinkBy = By.xpath("//fdc-link[@id='tfsa-purchase-step-0-gic-products-link']//a");
    private static By helpMeChooseLinkBy = By.xpath("//fdc-link[@id='tfsa-purchase-step-0-help-choose-investment-link']//a");
    private static By investmentLearningCentreLinkBy = By.xpath("//fdc-link[@id='tfsa-purchase-step-0-learning-centre-link']//a");
    private static By onlineAppointmentBookingLinkBy = By.xpath("//fdc-link[@id='tfsa-purchase-step-0-book-appointment-link']//a");
    private static By taxFreeSavingsAccountAgreementsLinkBy = By.xpath("//fdc-link[@id='tfsa-purchase-step-0-tfsa-agreements-link']//a");
    private static By privacyDisclosureConsentLinkBy = By.xpath("//fdc-link[@id='tfsa-purchase-step-0-privacy-disclosure-link']//a");
    private static By consentToElectronicDeliveryLinkBy = By.xpath("//fdc-link[@id='tfsa-purchase-step-0-electronic-consent-link']//a");
    private static By ratesTableLinkBy = By.xpath("//fdc-link[@id='tfsa-purchase-step-0-interest-rates-link']//a");
    private static By canadaDepositInsuranceCorporationProtectionLinkBy = By.xpath("//fdc-link[@id='tfsa-purchase-step-0-cdic-link']//a");
    private static By privacyCodeLinkBy = By.xpath("//fdc-link[@id='tfsa-purchase-step-0-privacy-code-link']//a");

    private InputLocatorProvider step0ConfirmsHeWillThisAccountAlone =
            new InputLocatorProvider("tfsa-purchase-step-0-personal-transaction-button",
                    InputLocatorProvider.ControlType.RadioGroup,
                    this.takeovers.get(0).getModalWindowLocator());

    // Step 1 Locators
    private static By hideShowSin = By.xpath(".//fdc-input[@id='tfsa-purchase-step1-sin']//span[contains(@class, 'icon-button')]");
    private InputLocatorProvider sin = new InputLocatorProvider("tfsa-purchase-step1-sin",
            this.takeovers.get(1).getModalWindowLocator());
    private InputLocatorProvider dateOfBirth = new InputLocatorProvider("tfsa-purchase-step1-dob",
            InputLocatorProvider.ControlType.DatePicker,
            this.takeovers.get(1).getModalWindowLocator());
    private InputLocatorProvider employmentStatus = new InputLocatorProvider("tfsa-purchase-step1-employment-status",
            InputLocatorProvider.ControlType.Dropdown,
            this.takeovers.get(1).getModalWindowLocator());
    private InputLocatorProvider jobCategory = new InputLocatorProvider("tfsa-purchase-step1-employment-category",
            InputLocatorProvider.ControlType.Dropdown,
            this.takeovers.get(1).getModalWindowLocator());
    private InputLocatorProvider jobTitle = new InputLocatorProvider("tfsa-purchase-step1-employment-title",
            InputLocatorProvider.ControlType.Dropdown,
            this.takeovers.get(1).getModalWindowLocator());
    private InputLocatorProvider jobRole = new InputLocatorProvider("tfsa-purchase-step1-employment-description",
            this.takeovers.get(1).getModalWindowLocator());
    private InputLocatorProvider openNewAccount = new InputLocatorProvider("tfsa-purchase-step1-tfsa-existing",
            InputLocatorProvider.ControlType.RadioGroup,
            this.takeovers.get(1).getModalWindowLocator());

    private InputLocatorProvider contributeToTFSA = new InputLocatorProvider("tfsa-purchase-step1-tfsa-account",
            InputLocatorProvider.ControlType.Dropdown,
            this.takeovers.get(1).getModalWindowLocator());
    private InputLocatorProvider accountToDebit = new InputLocatorProvider("tfsa-purchase-step1-from-account",
            InputLocatorProvider.ControlType.Dropdown,
            this.takeovers.get(1).getModalWindowLocator());
    private InputLocatorProvider amountToInvest = new InputLocatorProvider("tfsa-purchase-step1-amount",
            InputLocatorProvider.ControlType.CurrencyInput,
            this.takeovers.get(1).getModalWindowLocator());

    private By manageProfileTitle = By.xpath(String.format("//app-landing//*[text()[contains(., \"%s\")]]",
            LocaleWeb.ManageProfile.myProfileTitleText));

    // Step 2 Locators
    private static By step2HideShowSin = By.xpath(".//fdc-input[@id='tfsa-purchase-step-2-sin-value']//span[@role='switch']");

    @Override
    public void verifyTakeoverOnStepX(int currentStep) throws Exception {
        Takeover takeover = takeovers.get(currentStep);

        //Verify TakeOver Header
        takeover.verifyTakeoverHeader(titleBys.get(currentStep), LocaleWeb.InvestInTFSA.header);
        //Verify Stepper Label
        takeover.verifyStepLabelOnStepX(currentStep,
                stepperTitleBys.get(currentStep),
                new String[]{
                        LocaleWeb.TakeoverThreeSteps.stepOneProgressBarTitle,
                        LocaleWeb.InvestInTFSA.step2ProgressBarTitle,
                        LocaleWeb.TakeoverThreeSteps.stepThreeProgressBarTitle
                });
        //Verify Stepper's Label
        takeover.verifyStepTextOnStepX(currentStep,
                stepperProgressBarTextBys.get(currentStep),
                LocaleWeb.TakeoverThreeSteps.stepProgressBarText);
        //Verify the Progress Bar
        takeover.verifyProgressBarOnStepX(currentStep,
                GlobalsWeb.stepperProgressBarIndicatorsBy);
        //Verify Exit Button is present
        takeover.verifyExitButtonOnStepX(currentStep,
                exitButtonBys.toArray(new By[exitButtonBys.size()]),
                new String[]{
                        LocaleWeb.InvestInTFSA.exitButton,
                        LocaleWeb.InvestInTFSA.exitButton,
                        LocaleWeb.InvestInTFSA.exitButton
                },
                true);
        //Verify Primary Button is present
        takeover.verifyPrimaryButtonOnStepX(currentStep,
                primaryButtonBys.toArray(new By[primaryButtonBys.size()]),
                new String[]{
                        LocaleWeb.InvestInTFSA.step0PrimaryButton,
                        LocaleWeb.InvestInTFSA.primaryButton,
                        LocaleWeb.InvestInTFSA.step2PrimaryButton,
                        LocaleWeb.InvestInTFSA.step3PrimaryButton
                },
                true);
        //Verify Print Button is present
        takeover.verifyPrintOnStepX(currentStep, step3PrintButtonBy);
        //Verify Reference Number is present
        takeover.verifyReferenceNumberOnStepX(currentStep,
                step3ReferenceNumberLabelBy,
                LocaleWeb.InvestInTFSA.step3RefNumberHeader);
    }

    @Override
    public void verifyUserIsOnTakeoverStepX(int currentStep) throws Exception {
        takeovers.get(currentStep).verifyStepTextOnStepX(currentStep,
                stepperProgressBarTextBys.get(currentStep),
                LocaleWeb.TakeoverThreeSteps.stepProgressBarText);
    }

    @Override
    public void clickOnTakeoverPrimaryButton(int currentStep) throws Exception {
        Thread.sleep(3000);
        takeovers.get(currentStep).clickOnPrimaryButton(primaryButtonBys.get(currentStep));
    }

    @Override
    public void clickOnTakeoverExitButton(int currentStep) throws Exception {
        takeovers.get(currentStep).clickOnExitButton(exitButtonBys.get(currentStep));
    }

    @Override
    public void clickOnTakeoverEditButton() throws Exception {
        takeovers.get(2).clickOnEditButton(step2EditButtonBy);
    }

    @Override
    public void verifyConfirmCancellationComponents(int currentStep) throws Exception {
        Takeover takeover = takeovers.get(currentStep);

        takeover.verifyConfirmCancellationHeader(
                confirmCancellationHeaderBys.get(currentStep),
                LocaleWeb.TakeoverThreeSteps.confirmCancellationHeader);
        takeover.verifyConfirmCancellationInstructions(
                confirmCancellationInstructionsBys.get(currentStep),
                LocaleWeb.TakeoverThreeSteps.confirmCancellationInstructions);
        takeover.verifyConfirmCancellationLeaveButton(
                confirmCancellationLeaveButtonBys.get(currentStep),
                LocaleWeb.TakeoverThreeSteps.confirmCancellationLeaveButtonText);
        takeover.verifyConfirmCancellationStayButton(
                confirmCancellationStayButtonBys.get(currentStep),
                LocaleWeb.TakeoverThreeSteps.confirmCancellationStayButtonText);
    }

    @Override
    public void clickOnTakeoverStayButton(int currentStep) throws Exception {
        takeovers.get(currentStep).clickOnStayButton(confirmCancellationStayButtonBys.get(currentStep));
    }

    @Override
    public void clickOnTakeoverLeaveButton(int currentStep) throws Exception {
        takeovers.get(currentStep).clickOnLeaveButton(confirmCancellationLeaveButtonBys.get(currentStep));
    }

    @Override
    public void verifyTakeoverOpenedOrClosed(boolean checkForOpen) throws Exception {
        if (checkForOpen) {
            Thread.sleep(1000);
            assertTrue(takeovers.get(0).isModalOpen(AutomationData.WAIT_TIME_60S), "Takeover has not opened");
        } else {
            for (int i = 0; i < takeovers.size(); i++) {
                Logger.logComment(String.format("Try exiting takeover from step (%s)", i));
                takeovers.get(i)
                        .exitInAnyCase(confirmCancellationLeaveButtonBys.get(i),
                                exitButtonBys.get(i),
                                primaryButtonBys.get(i));
            }
        }
    }

    @Override
    public void verifyInitialView() throws Exception {
        verifyInitialState();
    }

    @Override
    public void initiateInvestInTFSA(boolean hasAnExistingTFSA) throws Exception {
        initiateData(hasAnExistingTFSA);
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
    public void verifyRequiredFieldValidationOnInitialView() throws Exception {
        verifyRequiredFieldsOnInitialView();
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
    }

    @Override
    public void verifyPaymentAmountToolTip() throws Exception {
    }

    @Override
    public void userConfirmsWhoWillUseTheAccount(boolean onlyOneUsingAccount) throws Exception {
        investInTFSATransaction.setOnlyOneUsingAccount(onlyOneUsingAccount);
        if (onlyOneUsingAccount)
            common.scrollAndClickElement(
                    findElementByIndex(step0ConfirmsHeWillThisAccountAlone.getFormFieldInteractiveElementLocator(),
                            0));
        else
            common.scrollAndClickElement(
                    findElementByIndex(step0ConfirmsHeWillThisAccountAlone.getFormFieldInteractiveElementLocator(),
                            1));
    }

    @Override
    public void userEntersInvalidSin() throws Exception {
        clearAndSendKeysToTextBox(sin.getFormFieldLocator(),
                "111111111",
                maxSinLength, true);
    }

    @Override
    public void verifyInvestInTFSAInvalidSin() throws Exception {
        verifyElementText(sin.getFieldErrorLabelLocator(), LocaleWeb.InvestInTFSA.sinFormatFieldError);
        scrollToElement(sin.getFieldErrorLabelLocator());
    }

    @Override
    public void verifyContentOnInitialStep() throws Exception {
        Takeover takeover = this.takeovers.get(0);

        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step0Content1, false);
        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step0Content2, false);
        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step0Content3, false);
        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step0Content4, false);
        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step0Content5, false);
        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step0Content6, false);
        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step0Content7, false);
        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step0Content8, false);
        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step0Content9, false);
        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step0Content10, false);
        takeover.verifyContainedText(LocaleWeb.InvestInTFSA.step0Content11, false);
        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step0OnlyOneUsingThisAccount, false);
        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step0OnlyOneUsingThisAccountYes, false);
        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step0OnlyOneUsingThisAccountNo, false);

        if (investInTFSATransaction.getOnlyOneUsingAccount()) {
            takeover.verifyContainedText(LocaleWeb.InvestInTFSA.step0OnlyOneUsingThisAccountYesContent1, false);
            takeover.verifyContainedText(LocaleWeb.InvestInTFSA.step0OnlyOneUsingThisAccountYesContent2, false);
            takeover.verifyContainedText(LocaleWeb.InvestInTFSA.step0OnlyOneUsingThisAccountYesContent3, false);
            takeover.verifyContainedText(LocaleWeb.InvestInTFSA.step0OnlyOneUsingThisAccountYesContent4, false);
            takeover.verifyContainedText(LocaleWeb.InvestInTFSA.step0OnlyOneUsingThisAccountYesContent5, false);
            takeover.verifyContainedText(LocaleWeb.InvestInTFSA.step0OnlyOneUsingThisAccountYesContent6, false);
            takeover.verifyContainedText(LocaleWeb.InvestInTFSA.step0OnlyOneUsingThisAccountYesContent7, false);
            takeover.verifyContainedText(LocaleWeb.InvestInTFSA.step0OnlyOneUsingThisAccountYesContent8, false);
            takeover.verifyContainedText(LocaleWeb.InvestInTFSA.step0OnlyOneUsingThisAccountYesContent9, false);
            takeover.verifyContainedText(LocaleWeb.InvestInTFSA.step0OnlyOneUsingThisAccountYesContent10, false);
            takeover.verifyContainedText(LocaleWeb.InvestInTFSA.step0OnlyOneUsingThisAccountYesContent11, false);
            takeover.verifyContainedText(LocaleWeb.InvestInTFSA.step0OnlyOneUsingThisAccountYesContent12, false);
        } else {
            takeover.verifyContainedText(LocaleWeb.InvestInTFSA.step0OnlyOneUsingThisAccountNoContent1, false);
            takeover.verifyContainedText(LocaleWeb.InvestInTFSA.step0OnlyOneUsingThisAccountNoContent2, false);
        }
    }

    @Override
    public void verifyNavigationLinks() throws Exception {
        verifyLinkNavigation(bmoLinkBy, LocaleWeb.InvestInTFSA.step0BmoLink);
        verifyLinkNavigation(helpMeChooseLinkBy, LocaleWeb.InvestInTFSA.step0helpMeChooseLink);
        verifyLinkNavigation(investmentLearningCentreLinkBy, LocaleWeb.InvestInTFSA.step0InvestmentLearningCentreLink);
        // TODO: Uncomment after https://jira.bmogc.net/browse/BDBN-7156
        // verifyLinkNavigation(onlineAppointmentBookingLinkBy, LocaleWeb.InvestInTFSA.step0OnlineAppointmentBookingLink);
        verifyLinkNavigation(taxFreeSavingsAccountAgreementsLinkBy, LocaleWeb.InvestInTFSA.step0TaxFreeSavingsAccountAgreementsLink);
        verifyLinkNavigation(privacyDisclosureConsentLinkBy, LocaleWeb.InvestInTFSA.step0PrivacyDisclosureConsentLink);
        verifyLinkNavigation(consentToElectronicDeliveryLinkBy, LocaleWeb.InvestInTFSA.step0ConsentToElectronicDeliveryLink);
        verifyLinkNavigation(ratesTableLinkBy, LocaleWeb.InvestInTFSA.step0RatesTableLink);
        verifyLinkNavigation(canadaDepositInsuranceCorporationProtectionLinkBy, LocaleWeb.InvestInTFSA.step0CanadaDepositInsuranceCorporationProtectionLink);
        verifyLinkNavigation(privacyCodeLinkBy, LocaleWeb.InvestInTFSA.step0PrivacyCodeLink);
    }

    @Override
    public void verifyUpdateContactDetailsNavigation() throws Exception {
        Takeover takeover = this.takeovers.get(1);
        common.scrollAndClickElement(new ByChained(takeover.getModalWindowLocator(), link));

        verifyConfirmCancellationComponents(1);

        takeover.clickOnLeaveButton(confirmCancellationLeaveButtonBys.get(1));
        waitForElementToLoadBy(manageProfileTitle, AutomationData.WAIT_TIME_5S);
    }

    @Override
    public void verifyProblemWithYourAddressScreen() throws Exception {
        waitForElementToLoadBy(takeoverInvalidAddress.getModalWindowLocator(), AutomationData.WAIT_TIME_5S);

        takeoverInvalidAddress.verifyContainedText(LocaleWeb.InvestInTFSA.invalidAddressHeader, false);
        takeoverInvalidAddress.verifyContainedText(LocaleWeb.InvestInTFSA.invalidAddressContent1, false);
        takeoverInvalidAddress.verifyContainedText(LocaleWeb.InvestInTFSA.invalidAddressContent2, false);
        takeoverInvalidAddress.verifyContainedText(LocaleWeb.InvestInTFSA.invalidAddressContent3, false);
    }

    /**
     * Verify Initial State
     *
     * @throws Exception
     */
    private void verifyInitialState() throws Exception {
        validateDropdownSelectedText(employmentStatus.getFormFieldLocator(), LocaleWeb.InvestInTFSA.employmentStatusDefaultText);
        validateDropdownSelectedText(jobCategory.getFormFieldLocator(), LocaleWeb.InvestInTFSA.jobCategoryDefaultText);

        //TODO: R2 Cannot check before initiateData(hasAnExistingTFSA);
//        if (investInTFSATransaction.getInvestInTFSAData().getHasAnExistingTFSA()) {
//            assertTrue(checkCheckboxCheckedStatus(
//                    findElementByIndex(openNewAccount.getFormFieldLocator(), 0)),
//                    "Contribute to an existing TFSA account must be selected as Yes.");
//
//
//            validateDropdownSelectedText(contributeToTFSA.getFormFieldLocator(), LocaleWeb.InvestInTFSA.existingTFSADefaultText);
//        }

        validateDropdownSelectedText(accountToDebit.getFormFieldLocator(), LocaleWeb.InvestInTFSA.accountToDebitDefaultText);
    }

    /**
     * Verify Form Data Still Persists
     *
     * @throws Exception
     */
    private void verifyFormDataPersistence() throws Exception {
        Takeover takeover = takeovers.get(1);

        //TODO: Check after address implementation
//        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.address, false);
//        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.homePhone, false);
//        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.mobilePhone, false);
//        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.businessPhone, false);
//        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.email, false);
//        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.fax, false);
//        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.somethingNotRight, false);

        verifyTextBoxData(
                sin.getFormFieldLocator(),
                investInTFSATransaction.getInvestInTFSAData().getSin(),
                false);

        verifyTextBoxData(
                dateOfBirth.getFormFieldLocator(),
                common.getFullDateFormat(common.getDate(investInTFSATransaction.getInvestInTFSAData().getDateOfBirth())),
                false);

        validateDropdownSelectedText(employmentStatus.getFormFieldLocator(), investInTFSATransaction.getInvestInTFSAData().getEmploymentStatus());

        validateDropdownSelectedText(jobCategory.getFormFieldLocator(), investInTFSATransaction.getInvestInTFSAData().getJobCategory());

        if (investInTFSATransaction.getInvestInTFSAData().getJobTitleRequired())
            validateDropdownSelectedText(jobTitle.getFormFieldLocator(), investInTFSATransaction.getInvestInTFSAData().getJobTitle());
        //TODO: Uncomment in R2
//        else
//            assertTrue(isElementExists(jobTitle.getFormFieldLocator()),
//                    String.format("Job title must not exists for (%s) category.", investInTFSATransaction.getInvestInTFSAData().getJobCategory()));

        if (investInTFSATransaction.getInvestInTFSAData().getJobRoleRequired())
            verifyTextBoxData(
                    jobRole.getFormFieldLocator(),
                    investInTFSATransaction.getInvestInTFSAData().getJobRole(),
                    false);
        //TODO: Uncomment in R2
//        else
//            assertTrue(isElementExists(jobRole.getFormFieldLocator()),
//                    String.format("Job role/description must not exists for (%s) category.", investInTFSATransaction.getInvestInTFSAData().getJobCategory()));

        if (investInTFSATransaction.getInvestInTFSAData().getHasAnExistingTFSA()) {
            if (investInTFSATransaction.getInvestInTFSAData().getOpenNewAccount()) {
                assertTrue(checkCheckboxCheckedStatus(findElementByIndex(openNewAccount.getFormFieldLocator(), 1)),
                        "Open new account checkbox must be checked");

            } else {
                assertTrue(checkCheckboxCheckedStatus(findElementByIndex(openNewAccount.getFormFieldLocator(), 0)),
                        "Contribute to an existing TFSA account checkbox must be checked");

                validateDropdownSelectedText(contributeToTFSA.getFormFieldLocator(), investInTFSATransaction.getInvestInTFSAData().getContributeToTFSA());
            }
        }

        validateDropdownSelectedText(accountToDebit.getFormFieldLocator(), investInTFSATransaction.getInvestInTFSAData().getAccountToDebit());

        verifyCurrencyInputFormat(
                amountToInvest.getFormFieldLocator(),
                common.getCurrencyFormat(investInTFSATransaction.getInvestInTFSAData().getAmountToInvest()));
    }

    /**
     * Verify Required Fields
     *
     * @throws Exception
     */
    private void verifyRequiredFieldsOnInitialView() throws Exception {
        takeovers.get(0).verifyContainedText(LocaleWeb.InvestInTFSA.step0OnlyOneUsingThisAccountRequiredFieldError, false);
    }

    /**
     * Verify Required Fields
     *
     * @throws Exception
     */
    private void verifyRequiredFields() throws Exception {
        verifyElementText(sin.getFieldErrorLabelLocator(), LocaleWeb.InvestInTFSA.sinRequiredFieldError);
        verifyElementText(dateOfBirth.getFieldErrorLabelLocator(), LocaleWeb.InvestInTFSA.dateOfBirthRequiredFieldError);
        verifyElementText(employmentStatus.getFieldErrorLabelLocator(), LocaleWeb.InvestInTFSA.employmentStatusRequiredFieldError);
        verifyElementText(jobCategory.getFieldErrorLabelLocator(), LocaleWeb.InvestInTFSA.jobCategoryRequiredFieldError);
        if (investInTFSATransaction.getInvestInTFSAData().getJobTitleRequired()) {
            //TODO: https://jira.bmogc.net/browse/BDBN-7070
            //Also need to select category dropdown first to verify this error message
            //verifyElementText(jobTitle.getFieldErrorLabelLocator(), LocaleWeb.InvestInTFSA.jobTitleRequiredFieldError);
        }
        if (investInTFSATransaction.getInvestInTFSAData().getJobRoleRequired()) {
            //TODO: https://jira.bmogc.net/browse/BDBN-7070
            //Also need to select category dropdown first to verify this error message
            //verifyElementText(jobRole.getFieldErrorLabelLocator(), LocaleWeb.InvestInTFSA.jobRoleRequiredFieldError);
        }

        if (investInTFSATransaction.getInvestInTFSAData().getHasAnExistingTFSA() && !investInTFSATransaction.getInvestInTFSAData().getOpenNewAccount()) {
            verifyElementText(contributeToTFSA.getFieldErrorLabelLocator(), LocaleWeb.InvestInTFSA.existingTFSARequiredFieldError);
        }

        verifyElementText(accountToDebit.getFieldErrorLabelLocator(), LocaleWeb.InvestInTFSA.accountToDebitRequiredFieldError);
        verifyElementText(amountToInvest.getFieldErrorLabelLocator(), LocaleWeb.InvestInTFSA.amountToInvestRequiredFieldError);
    }

    /**
     * Verify Format Validations
     *
     * @throws Exception
     */
    private void verifyFormatValidations() throws Exception {
        //Verify Sin
        clearAndSendKeysToTextBox(sin.getFormFieldLocator(),
                "123",
                maxSinLength, true);

        verifyElementText(sin.getFieldErrorLabelLocator(), LocaleWeb.InvestInTFSA.sinFormatFieldValidError);

        // Validate Date of Birth
        validateDateField(dateOfBirth,
                LocaleWeb.InvestInTFSA.dateOfBirthFormatFieldError);

        // Validate Less Than 18 Years Date
        Calendar lessThan18YearsDate = Calendar.getInstance();
        lessThan18YearsDate.add(lessThan18YearsDate.YEAR, 1);
        clearAndSendKeysToTextBox(dateOfBirth.getFormFieldLocator(),
                common.getDateString(lessThan18YearsDate.getTime()), maxDateLength);
        verifyElementText(dateOfBirth.getFieldErrorLabelLocator(),
                LocaleWeb.InvestInTFSA.dateOfBirthFormatMinimum18Years);

        // Validate More Than 100 Years Date
        Calendar moreThan100YearsDate = Calendar.getInstance();
        moreThan100YearsDate.add(moreThan100YearsDate.YEAR, -101);
        clearAndSendKeysToTextBox(dateOfBirth.getFormFieldLocator(),
                common.getDateString(moreThan100YearsDate.getTime()), maxDateLength);
        verifyElementText(dateOfBirth.getFieldErrorLabelLocator(),
                LocaleWeb.InvestInTFSA.dateOfBirthFormatMaximum100Years);

        AmountValidator amountToInvestValidator = new AmountValidator.Builder(
                amountToInvest.getFormFieldLocator(),
                amountToInvest.getFieldErrorLabelLocator(),
                minAmount,
                maxAmount,
                maxAmountLength)
                .withRequiredValidation(LocaleWeb.InvestInTFSA.amountToInvestRequiredFieldError)
                .withMinimumAmountValidation(LocaleWeb.InvestInTFSA.amountToInvestFormatFieldError)
                .withMaximumAmountValidation(LocaleWeb.InvestInTFSA.amountToInvestFormatFieldLessThanError)
                .withNotAllowedCharsValidation(LocaleWeb.InvestInTFSA.amountToInvestFormatFieldAcceptedFormatError)
                .withValidRangeValidation()
                .build();

        amountToInvestValidator.validate();
    }

    /**
     * Verify All Form Components Are Present Based On Payment Type Selected
     *
     * @throws Exception
     */
    private void verifyComponents() throws Exception {
        Takeover takeover = takeovers.get(1);

        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.header, false);
        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.subHeader, false);

        //TODO: Check after address implementation
//        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.address, false);
//        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.homePhone, false);
//        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.mobilePhone, false);
//        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.businessPhone, false);
//        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.email, false);
//        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.fax, false);
//        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.somethingNotRight, false);

        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.allFieldsRequired, false);
        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.header, false);

        scrollToElement(sin.getFieldLabelLocator());
        verifyElementText(sin.getFieldLabelLocator(), LocaleWeb.InvestInTFSA.sin);
        verifyElementExist(sin.getFormFieldLocator());

        verifyElementText(dateOfBirth.getFieldLabelLocator(), LocaleWeb.InvestInTFSA.dateOfBirth);
        verifyElementExist(dateOfBirth.getFormFieldLocator());
        verifyElementText(dateOfBirth.getFieldInfoLocator(), LocaleWeb.InvestInTFSA.dateOfBirthInfo);

        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.employmentInfoHeader, false);

        verifyElementText(employmentStatus.getFieldLabelLocator(), LocaleWeb.InvestInTFSA.employmentStatus);
        verifyElementExist(employmentStatus.getFormFieldLocator());

        verifyElementText(jobCategory.getFieldLabelLocator(), LocaleWeb.InvestInTFSA.jobCategory);
        verifyElementExist(jobCategory.getFormFieldLocator());

        //TODO: Check again and move to another location
//        if (investInTFSATransaction.getInvestInTFSAData().getJobTitleRequired()) {
//            verifyElementText(jobTitle.getFieldLabelLocator(), LocaleWeb.InvestInTFSA.jobTitle);
//            verifyElementExist(jobTitle.getFormFieldLocator());
//        }
//
//        if (investInTFSATransaction.getInvestInTFSAData().getJobRoleRequired()) {
//            verifyElementText(jobRole.getFieldLabelLocator(), LocaleWeb.InvestInTFSA.jobRole);
//            verifyElementExist(jobRole.getFormFieldLocator());
//        }

        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.tfsaContributionDetailsHeader, false);

        if (investInTFSATransaction.getInvestInTFSAData().getHasAnExistingTFSA()) {
            takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.tfsaOptionHeader, false);
            takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.tfsaOptionExisting, false);
            takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.tfsaOptionNew, false);

            findElementByIndex(openNewAccount.getFormFieldInteractiveElementLocator(), 0);
            findElementByIndex(openNewAccount.getFormFieldInteractiveElementLocator(), 1);

            if (!investInTFSATransaction.getInvestInTFSAData().getOpenNewAccount()) {
                verifyElementText(contributeToTFSA.getFieldLabelLocator(), LocaleWeb.InvestInTFSA.existingTFSA);
                verifyElementExist(contributeToTFSA.getFormFieldLocator());
            }
        }

        verifyElementText(accountToDebit.getFieldLabelLocator(), LocaleWeb.InvestInTFSA.accountToDebit);
        verifyElementExist(accountToDebit.getFormFieldLocator());

        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.tfsaContributionRoomHeader, false);
        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.tfsaContributionRoomContent, false);

        verifyElementText(amountToInvest.getFieldLabelLocator(), LocaleWeb.InvestInTFSA.amountToInvest);
        verifyElementExist(amountToInvest.getFormFieldLocator());
        verifyElementText(amountToInvest.getFieldInfoLocator(), LocaleWeb.InvestInTFSA.amountToInvestInfo);
    }

    /**
     * Verify Step 3 Confirmation Components Are Present Based On Payment Type Selected
     *
     * @throws Exception
     */
    private void verifyConfirmation() throws Exception {
        Takeover takeover = takeovers.get(3);

        verifyElementText(step3HeaderBy, LocaleWeb.InvestInTFSA.step3Header);
        verifyElementText(step3SubHeaderBy, LocaleWeb.InvestInTFSA.step3SubHeader);

//        //TODO: Check after address implementation
//        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step3Address, false);
//        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step3HomePhone, false);
//        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step3MobilePhone, false);
//        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step3BusinessPhone, false);
//        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step3Email, false);
//        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step3Fax, false);

        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step3SIN, false);
        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step3dateOfBirth, false);

        // TODO: Uncomment after https://jira.bmogc.net/browse/BDBN-6961
        // takeover.getElementByInnerText(common.getFullDateFormat(common.getDate(investInTFSATransaction.getInvestInTFSAData().getDateOfBirth())), false);
        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step3employmentStatus, false);
        takeover.verifyContainedText(investInTFSATransaction.getInvestInTFSAData().getEmploymentStatus(), false);

        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step3JobCategory, false);
        for (String str: investInTFSATransaction.getInvestInTFSAData().getJobCategory().split("\\s+")) {
            if (!str.trim().equals(""))
                takeover.verifyContainedText(str, false);
        }

        if (investInTFSATransaction.getInvestInTFSAData().getJobTitleRequired()) {
            takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step3JobTitle, false);
            takeover.verifyContainedText(investInTFSATransaction.getInvestInTFSAData().getJobTitle(), false);
        }

        if (investInTFSATransaction.getInvestInTFSAData().getJobRoleRequired()) {
            takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step3JobRole, false);
            takeover.verifyContainedText(investInTFSATransaction.getInvestInTFSAData().getJobRole(), false);
        }

        if (investInTFSATransaction.getInvestInTFSAData().getHasAnExistingTFSA()
                && !investInTFSATransaction.getInvestInTFSAData().getOpenNewAccount()) {
            takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step3TFSAContributionDetailsHeader, false);
            takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step3ContributingTo, false);
            takeover.verifyContainedText(investInTFSATransaction.getInvestInTFSAData().getContributeToTFSA(), false);
        }

        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step3AccountToDebit, false);
        takeover.verifyContainedText(investInTFSATransaction.getInvestInTFSAData().getAccountToDebit(), false);

        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step3AmountToInvest, false);
        takeover.getElementByInnerText(common.getCurrencyFormat(investInTFSATransaction.getInvestInTFSAData().getAmountToInvest()), false);
    }

    /**
     * Verify Step 2 Details Components Are Present Based On Payment Type Selected
     *
     * @throws Exception
     */
    private void verifyDetails() throws Exception {
        Takeover takeover = takeovers.get(2);
        common.scrollAndClickElement(new ByChained(takeover.getModalWindowLocator(), step2HideShowSin));

        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step2Header, false);

        //TODO: Check after address implementation
//        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step2Address, false);
//        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step2HomePhone, false);
//        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step2MobilePhone, false);
//        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step2BusinessPhone, false);
//        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step2Email, false);
//        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step2Fax, false);

        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step2SIN, false);
        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step2dateOfBirth, false);
        // TODO: Uncomment after https://jira.bmogc.net/browse/BDBN-6961
        // takeover.getElementByInnerText(common.getFullDateFormat(common.getDate(investInTFSATransaction.getInvestInTFSAData().getDateOfBirth())), false);
        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step2employmentStatus, false);
        takeover.verifyContainedText(investInTFSATransaction.getInvestInTFSAData().getEmploymentStatus(), false);

        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step2JobCategory, false);
        for (String str: investInTFSATransaction.getInvestInTFSAData().getJobCategory().split("\\s+")) {
            if (!str.trim().equals(""))
                takeover.verifyContainedText(str, false);
        }

        if (investInTFSATransaction.getInvestInTFSAData().getJobTitleRequired()) {
            takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step2JobTitle, false);
            takeover.verifyContainedText(investInTFSATransaction.getInvestInTFSAData().getJobTitle(), false);
        }

        if (investInTFSATransaction.getInvestInTFSAData().getJobRoleRequired()) {
            takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step2JobRole, false);
            takeover.verifyContainedText(investInTFSATransaction.getInvestInTFSAData().getJobRole(), false);
        }

        if (investInTFSATransaction.getInvestInTFSAData().getHasAnExistingTFSA()
                && !investInTFSATransaction.getInvestInTFSAData().getOpenNewAccount()) {
            takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step2TFSAContributionDetailsHeader, false);
            takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step2ContributingTo, false);
            takeover.verifyContainedText(investInTFSATransaction.getInvestInTFSAData().getContributeToTFSA(), false);
        }

        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step2AccountToDebit, false);
        takeover.verifyContainedText(investInTFSATransaction.getInvestInTFSAData().getAccountToDebit(), false);

        takeover.getElementByInnerText(LocaleWeb.InvestInTFSA.step2AmountToInvest, false);
        takeover.getElementByInnerText(common.getCurrencyFormat(investInTFSATransaction.getInvestInTFSAData().getAmountToInvest()), false);
    }

    /**
     * Fill Data To Form On Step 1
     *
     * @throws Exception
     */
    private void fillData() throws Exception {
        Takeover takeover = takeovers.get(1);

        common.scrollAndClickElement(new ByChained(takeover.getModalWindowLocator(), hideShowSin));

        clearAndSendKeysToTextBox(sin.getFormFieldLocator(),
                investInTFSATransaction.getInvestInTFSAData().getSin(),
                maxSinLength, true);

        selectDate(dateOfBirth.getFormFieldLocator(),
                dateOfBirth.getFormFieldInteractiveElementLocator(),
                investInTFSATransaction.getInvestInTFSAData().getDateOfBirth());

        selectDropdownByVisibleText(employmentStatus.getFormFieldLocator(), investInTFSATransaction.getInvestInTFSAData().getEmploymentStatus(), true);

        Logger.logComment(String.format("The job category to select is (%s)", investInTFSATransaction.getInvestInTFSAData().getJobCategory()));
        selectDropdownByVisibleText(jobCategory.getFormFieldLocator(), investInTFSATransaction.getInvestInTFSAData().getJobCategory(), true);

        if (investInTFSATransaction.getInvestInTFSAData().getJobTitleRequired()) {
            //Wait for cascade dropdown to appear
            Thread.sleep(2000);

            List<WebElement> jobTitleList = getDorpdownOptions(jobTitle.getFormFieldLocator());
            int randomIndex = getRandomNumber(1, jobTitleList.size() - 1);
            Logger.logComment(String.format("Job title list count is %s", jobTitleList.size()));
            investInTFSATransaction.getInvestInTFSAData().setJobTitle(jobTitleList.get(randomIndex).getText());

            Thread.sleep(4000);
            Logger.logComment(String.format("The job title to select is (%s)", investInTFSATransaction.getInvestInTFSAData().getJobTitle()));
            common.scrollAndClickElement(jobTitle.getFormFieldLocator());
            selectDropdownByIndex(jobTitle.getFormFieldLocator(), randomIndex, true);
        }

        if (investInTFSATransaction.getInvestInTFSAData().getHasAnExistingTFSA()) {
            if (investInTFSATransaction.getInvestInTFSAData().getOpenNewAccount()) {
                common.scrollAndClickElement(findElementByIndex(openNewAccount.getFormFieldInteractiveElementLocator(), 1));
            } else {
                common.scrollAndClickElement(findElementByIndex(openNewAccount.getFormFieldInteractiveElementLocator(), 0));
                selectDropdownByVisibleText(contributeToTFSA.getFormFieldLocator(), investInTFSATransaction.getInvestInTFSAData().getContributeToTFSA(), true);
            }
        }

        selectDropdownByVisibleText(accountToDebit.getFormFieldLocator(), investInTFSATransaction.getInvestInTFSAData().getAccountToDebit(), true);

        clearAndSendKeysToCurrencyInput(amountToInvest.getFormFieldLocator(),
                investInTFSATransaction.getInvestInTFSAData().getAmountToInvest(),
                true);
    }

    /**
     * Update Data
     *
     * @throws Exception
     */
    private void updateData() throws Exception {
        if (investInTFSATransaction.getInvestInTFSAData().getJobTitleRequired() &&
                AutomationData.jobCategoriesNeedsJobTitle.get(investInTFSATransaction.getInvestInTFSAData().getJobCategory()).equals(investInTFSATransaction.getInvestInTFSAData().getJobTitle()))
            investInTFSATransaction.getInvestInTFSAData().setJobRoleRequired(true);
        else if(AutomationData.jobCategoriesNeedsJobDescription.containsKey(investInTFSATransaction.getInvestInTFSAData().getJobCategory()))
            investInTFSATransaction.getInvestInTFSAData().setJobRoleRequired(true);
        else
            investInTFSATransaction.getInvestInTFSAData().setJobRoleRequired(false);

        if(investInTFSATransaction.getInvestInTFSAData().getJobRoleRequired())
        {
            //Wait for cascade text box to appear
            Thread.sleep(4000);

            investInTFSATransaction.getInvestInTFSAData().setJobRole(
                    AutomationData
                            .getFakeData()
                            .lorem()
                            .fixedString(getRandomNumber(1, 20)).replaceAll("[^A-Za-z]", ""));

            Logger.logComment(String.format("The job role/description to set as (%s)", investInTFSATransaction.getInvestInTFSAData().getJobRole()));
            clearAndSendKeysToTextBox(jobRole.getFormFieldLocator(),
                    investInTFSATransaction.getInvestInTFSAData().getJobRole(),
                    maxJobRoleLength, true);
        }
    }

    /**
     * Initiate The Data Transfer Object
     *
     * @param hasAnExistingTFSA
     * @throws Exception
     */
    private void initiateData(boolean hasAnExistingTFSA) throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);

        Calendar calendar = Calendar.getInstance();
        calendar.add(calendar.YEAR, getRandomNumber(-19, -50));

        investInTFSATransaction.setInvestInTFSAData(new InvestInTFSATransaction.InvestInTFSAData(hasAnExistingTFSA));

        if (getDorpdownOptions(accountToDebit.getFormFieldLocator()).size() < 2) {
            Logger.logWarning("Data Issue: Account to Debit dropdown must have an existing account to debit from.");
            throw new Exception("Data Issue: Account to Debit dropdown must have an existing account to debit from.");
        }

        // Because of edit flow need to set contribution towards to default
        if (investInTFSATransaction.getInvestInTFSAData().getHasAnExistingTFSA()) {
            common.scrollAndClickElement(findElementByIndex(openNewAccount.getFormFieldInteractiveElementLocator(), 0));
        }

        investInTFSATransaction.getInvestInTFSAData().setSin(AutomationData.getBillerAccountNumber());
        investInTFSATransaction.getInvestInTFSAData().setDateOfBirth(common.getLocalDate(calendar.getTime()));

        List<WebElement> employmentStatusList = getDorpdownOptions(employmentStatus.getFormFieldLocator());
        investInTFSATransaction.getInvestInTFSAData().setEmploymentStatus(employmentStatusList.get(getRandomNumber(1, employmentStatusList.size() - 1)).getText());

        //Set Category
        if(getRandomTrueOrFalse())
        {
            int randomNumber = getRandomNumber(0, AutomationData.jobCategoriesNeedsJobTitle.size() - 1);
            investInTFSATransaction.getInvestInTFSAData().setJobCategory(AutomationData.jobCategoriesNeedsJobTitle.keySet().toArray()[randomNumber].toString());
        }
        else
        {
            List<WebElement> jobCategoryList = getDorpdownOptions(jobCategory.getFormFieldLocator());
            WebElement selectedOption = jobCategoryList.get(getRandomNumber(1, jobCategoryList.size() - 1));
            investInTFSATransaction.getInvestInTFSAData().setJobCategory(selectedOption.getText());
        }

        //Set Title and Description/Role
        investInTFSATransaction.getInvestInTFSAData().setJobTitleRequired(AutomationData.jobCategoriesNeedsJobTitle.containsKey(investInTFSATransaction.getInvestInTFSAData().getJobCategory()));

        if (investInTFSATransaction.getInvestInTFSAData().getHasAnExistingTFSA()) {
            investInTFSATransaction.getInvestInTFSAData().setOpenNewAccount(getRandomTrueOrFalse());

            // Because of edit flow need to click on the checkbox first
            if (investInTFSATransaction.getInvestInTFSAData().getOpenNewAccount()) {
                common.scrollAndClickElement(findElementByIndex(openNewAccount.getFormFieldInteractiveElementLocator(), 1));
            } else {
                common.scrollAndClickElement(findElementByIndex(openNewAccount.getFormFieldInteractiveElementLocator(), 0));
                if (getDorpdownOptions(contributeToTFSA.getFormFieldLocator()).size() < 2) {
                    Logger.logWarning("Data Issue: Contribute to TFSA dropdown must have an existing TFSA account to contribute to.");
                    throw new Exception("Data Issue: Contribute to TFSA dropdown must have an existing TFSA account to contribute to.");
                }

                List<WebElement> contributeToTFSAAccountList = getDorpdownOptions(contributeToTFSA.getFormFieldLocator());
                investInTFSATransaction.getInvestInTFSAData().setContributeToTFSA(contributeToTFSAAccountList.get(getRandomNumber(1, contributeToTFSAAccountList.size() - 1)).getText());
            }
        } else {
            investInTFSATransaction.getInvestInTFSAData().setOpenNewAccount(true);
        }

        List<WebElement> accountToDebitList = getDorpdownOptions(accountToDebit.getFormFieldLocator());
        investInTFSATransaction.getInvestInTFSAData().setAccountToDebit(accountToDebitList.get(getRandomNumber(1, accountToDebitList.size() - 1)).getText());

        investInTFSATransaction.getInvestInTFSAData().setAmountToInvest(new BigDecimal(String.format("%s.%s", getRandomNumber(111111, 999999), getRandomNumber(11, 99))));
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
package com.quantum.steps.ui.accountDetailOptions.disputeCharge;

import com.quantum.interfaces.DisputeChargeInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.transactions.DisputeChargeTransaction;
import com.quantum.steps.ui.globals.freddy.*;
import org.apache.commons.lang.StringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.regex.Pattern;

import static com.quantum.steps.AutomationData.getDisputableTransactionChargedCreditCardLast4Digits;
import static org.testng.Assert.*;

public class DisputeChargeBase extends PageObject_Base implements DisputeChargeInterface {
    private static String disputeChargeTakeoverPathBy = "//app-dispute-charge//fdc-takeover//div[@role='dialog']";
    private Takeover takeover = new Takeover(By.xpath(disputeChargeTakeoverPathBy), 3);

    // Dispute Charge Common Properties
    private static Pattern patternMerchantName = Pattern.compile("^[a-zA-ZÀ-ÿ0-9-,'/. ]+$");
    private static String[] listNotAllowedCharacters = {"`", "%", "{", "}", "[", "]", "\\", "\"", "<", ">"};

    private static int maxCreditCardLength = 16;
    private static int maxAmountLength = 20;
    private static int maxDateLength = 12;
    private static int maxMerchantNameLength = 40;
    private static int maxTextAreaLength = 1000;
    private static int maxOtherCancellationMethodLength = 30;
    private static int minTextAreaLength = 10;

    private static BigDecimal minAmount = new BigDecimal(0.01);
    private static BigDecimal maxAmount = new BigDecimal(9999999999.99);

    private static int validNoOfYearsToAdd = -1;
    private static int validNoOfDaysToAddCancelledCharge = -20;
    private static int validNoOfDaysToAdd = 20;
    private static int additionalInformationInvalidCharLength = 1010;

    private Map<DisputeChargeTransaction.ReasonForDispute, String> reasonForDisputeList = new HashMap<>() {{
        put(DisputeChargeTransaction.ReasonForDispute.None, LocaleWeb.DisputeCharge.reasonForDisputeDefaultValue);
        put(DisputeChargeTransaction.ReasonForDispute.CancelledCharge, LocaleWeb.DisputeCharge.reasonForDisputeCancelledChargeTitle);
        put(DisputeChargeTransaction.ReasonForDispute.ServiceNeverReceived, LocaleWeb.DisputeCharge.reasonForDisputeMerchandiseServiceNeverReceivedTitle);
        put(DisputeChargeTransaction.ReasonForDispute.DoubleCharged, LocaleWeb.DisputeCharge.reasonForDisputeDoubleChargedTitle);
        put(DisputeChargeTransaction.ReasonForDispute.ChargedWrongAmount, LocaleWeb.DisputeCharge.reasonForDisputeChargedWrongAmountTitle);
        put(DisputeChargeTransaction.ReasonForDispute.NeverReceivedRefund, LocaleWeb.DisputeCharge.reasonForDisputeNeverReceivedRefundTitle);
        put(DisputeChargeTransaction.ReasonForDispute.DidNotAuthorizeTransaction, LocaleWeb.DisputeCharge.reasonForDisputeDidNotAuthorizeTransactionTitle);
        put(DisputeChargeTransaction.ReasonForDispute.OtherReason, LocaleWeb.DisputeCharge.reasonForDisputeOtherTitle);
    }};

    private Map<DisputeChargeTransaction.CancellationMethod, String> cancellationMethodsList = new HashMap<>() {{
        put(DisputeChargeTransaction.CancellationMethod.None, LocaleWeb.DisputeCharge.CancelledCharge.cancellationMethodDefaultValue);
        put(DisputeChargeTransaction.CancellationMethod.Email, LocaleWeb.DisputeCharge.CancelledCharge.cancellationMethodEmail);
        put(DisputeChargeTransaction.CancellationMethod.Online, LocaleWeb.DisputeCharge.CancelledCharge.cancellationMethodOnline);
        put(DisputeChargeTransaction.CancellationMethod.Phone, LocaleWeb.DisputeCharge.CancelledCharge.cancellationMethodPhone);
        put(DisputeChargeTransaction.CancellationMethod.Other, LocaleWeb.DisputeCharge.CancelledCharge.cancellationMethodOther);
    }};

    private Map<DisputeChargeTransaction.PaymentMethod, String> paymentMethodsList = new HashMap<>() {{
        put(DisputeChargeTransaction.PaymentMethod.None, LocaleWeb.DisputeCharge.DoubleCharged.paymentMethodDefaultValue);
        put(DisputeChargeTransaction.PaymentMethod.BMOCreditCard, LocaleWeb.DisputeCharge.DoubleCharged.paymentMethodBMOCreditCard);
        put(DisputeChargeTransaction.PaymentMethod.AnotherCreditCard, LocaleWeb.DisputeCharge.DoubleCharged.paymentMethodAnotherCreditCard);
        put(DisputeChargeTransaction.PaymentMethod.DebitCard, LocaleWeb.DisputeCharge.DoubleCharged.paymentMethodDebitCard);
        put(DisputeChargeTransaction.PaymentMethod.Cash, LocaleWeb.DisputeCharge.DoubleCharged.paymentMethodCash);
    }};

    private static By creditCardTransactionDetailsHolderBy = By.xpath("//app-credit-card-transaction-details");
    private static By disputeTransactionDetailsLinkBy = By.xpath("(.//fdc-button[contains(@id,'dispute-modal-link')]//span)[4]");
    private static By disputeTransactionDetailsAmountLinkBy = By.xpath("(.//fdc-card//*[contains(@class, 'fdc-row')])[2]");
    private static By disputeTransactionDetailsDateLinkBy = By.xpath("(.//fdc-card//*[contains(@class, 'fdc-row')])[3]//*[contains(@class, 'fdc-col-9')]");
    private static By disputeTransactionDetailsPostedDateLinkBy = By.xpath(".//fdc-card//*[contains(@class, 'slate fdc-body1 ng-star-inserted')]");

    // Dispute Charge Common Form Locators
    private InputLocatorProvider creditCardUsed = new InputLocatorProvider("dispute-charge-step1-credit-card-dropdown",
            InputLocatorProvider.ControlType.Dropdown,
            this.takeover.getModalWindowLocator());
    private InputLocatorProvider otherCreditCardUsed = new InputLocatorProvider("dispute-charge-step1-other-credit-card-input",
            this.takeover.getModalWindowLocator());
    private InputLocatorProvider transactionDate = new InputLocatorProvider("dispute-charge-step1-transaction-date-picker",
            InputLocatorProvider.ControlType.DatePicker,
            this.takeover.getModalWindowLocator());
    private InputLocatorProvider postedDate = new InputLocatorProvider("dispute-charge-step1-posted-date-picker",
            InputLocatorProvider.ControlType.DatePicker,
            this.takeover.getModalWindowLocator());
    private static By postedDateLabelBy = By.xpath(
            String.format("%s//fdc-popover-label[contains(@id,'dispute-charge-step1-posted-date-picker-label')]//label",
                    disputeChargeTakeoverPathBy));
    private InputLocatorProvider transactionAmount = new InputLocatorProvider("dispute-charge-step1-amount-input",
            InputLocatorProvider.ControlType.CurrencyInput,
            this.takeover.getModalWindowLocator());
    private InputLocatorProvider merchantName = new InputLocatorProvider("dispute-charge-step1-merchant-input",
            this.takeover.getModalWindowLocator());
    private InputLocatorProvider contactedToMerchant = new InputLocatorProvider("dispute-charge-step1-merchant-contact-button-group",
            InputLocatorProvider.ControlType.RadioGroup,
            this.takeover.getModalWindowLocator());
    private InputLocatorProvider reasonForDispute = new InputLocatorProvider("dispute-charge-step1-reason-dropdown",
            InputLocatorProvider.ControlType.Dropdown,
            this.takeover.getModalWindowLocator());

    // Cancelled Charge Form Locators
    private InputLocatorProvider cancellationDate = new InputLocatorProvider("dispute-charge-step1-cancellation-date-picker",
            InputLocatorProvider.ControlType.DatePicker,
            this.takeover.getModalWindowLocator());
    private static By cancellationDateLabelBy = By.xpath(
            String.format("%s//fdc-popover-label//*[contains(@id,'dispute-charge-step1-cancellation-date-picker-label-text')]//span",
                    disputeChargeTakeoverPathBy));
    private InputLocatorProvider cancellationMethod = new InputLocatorProvider("dispute-charge-step1-cancellation-method-dropdown",
            InputLocatorProvider.ControlType.Dropdown,
            this.takeover.getModalWindowLocator());
    private InputLocatorProvider cancellationOtherMethod = new InputLocatorProvider("dispute-charge-step1-cancellation-other-method-input",
            this.takeover.getModalWindowLocator());
    private InputLocatorProvider cancellationProof = new InputLocatorProvider("dispute-charge-step1-cancellation-proof-radio",
            InputLocatorProvider.ControlType.RadioGroup,
            this.takeover.getModalWindowLocator());
    private InputLocatorProvider cancellationAdditionalInformation = new InputLocatorProvider("dispute-charge-step1-cancellation-details-text-area",
            InputLocatorProvider.ControlType.TextArea,
            this.takeover.getModalWindowLocator());

    // Service Never Received Form Locators
    private InputLocatorProvider serviceNeverReceivedExpectedDeliveryDate = new InputLocatorProvider("dispute-charge-step1-expected-date-picker",
            InputLocatorProvider.ControlType.DatePicker,
            this.takeover.getModalWindowLocator());
    private InputLocatorProvider serviceNeverReceivedAdditionalInformation = new InputLocatorProvider("dispute-charge-step1-expectation-text-area",
            InputLocatorProvider.ControlType.TextArea,
            this.takeover.getModalWindowLocator());
    private InputLocatorProvider serviceNeverReceivedTriedToResolve = new InputLocatorProvider("dispute-charge-step1-attemptedResolution-text-area",
            InputLocatorProvider.ControlType.TextArea,
            this.takeover.getModalWindowLocator());

    // Double Charged Form Locators
    private InputLocatorProvider doubleChargedPaymentMethod = new InputLocatorProvider("dispute-charge-step1-double-charge-method-dropdown",
            InputLocatorProvider.ControlType.Dropdown,
            this.takeover.getModalWindowLocator());
    private InputLocatorProvider doubleChargedHaveProof = new InputLocatorProvider("dispute-charge-step1-double-charge-receipt-radio-group",
            InputLocatorProvider.ControlType.RadioGroup,
            this.takeover.getModalWindowLocator());
    private InputLocatorProvider doubleChargedAdditionalInformation = new InputLocatorProvider("dispute-charge-step1-double-charge-details-text-area",
            InputLocatorProvider.ControlType.TextArea,
            this.takeover.getModalWindowLocator());

    // Charged Wrong Amount Form Locators
    private InputLocatorProvider chargedWrongAmountHaveProof = new InputLocatorProvider("dispute-charge-step1-wrong-amount-invoice-button-group",
            InputLocatorProvider.ControlType.RadioGroup,
            this.takeover.getModalWindowLocator());
    private InputLocatorProvider chargedWrongAmountTransactionAmount = new InputLocatorProvider("dispute-charge-step1-wrong-amount-input",
            InputLocatorProvider.ControlType.CurrencyInput,
            this.takeover.getModalWindowLocator());
    private InputLocatorProvider chargedWrongAmountAdditionalInformation = new InputLocatorProvider("dispute-charge-step1-details-text-area",
            InputLocatorProvider.ControlType.TextArea,
            this.takeover.getModalWindowLocator());

    // Never Received Refund Form Locators
    private InputLocatorProvider neverReceivedRefundHaveProof = new InputLocatorProvider("dispute-charge-step1-missing-refund-proof-button-group",
            InputLocatorProvider.ControlType.RadioGroup,
            this.takeover.getModalWindowLocator());
    private InputLocatorProvider neverReceivedRefundAdditionalInformation = new InputLocatorProvider("dispute-charge-step1-details-text-area",
            InputLocatorProvider.ControlType.TextArea,
            this.takeover.getModalWindowLocator());

    // Did Not Authorize Transaction Form Locators
    private InputLocatorProvider didNotAuthorizeTransactionAlreadyCancelledCreditCard = new InputLocatorProvider("dispute-charge-step1-card-cancelled-button-group",
            InputLocatorProvider.ControlType.RadioGroup,
            this.takeover.getModalWindowLocator());
    private InputLocatorProvider didNotAuthorizeTransactionAdditionalInformation = new InputLocatorProvider("dispute-charge-step1-details-text-area",
            InputLocatorProvider.ControlType.TextArea,
            this.takeover.getModalWindowLocator());

    // Other Reason Form Locators
    private InputLocatorProvider otherReasonActionsTaken = new InputLocatorProvider("dispute-charge-step1-other-actions-text-area",
            InputLocatorProvider.ControlType.TextArea,
            this.takeover.getModalWindowLocator());
    private InputLocatorProvider otherReasonResolutionDate = new InputLocatorProvider("dispute-charge-step1-other-date-picker",
            InputLocatorProvider.ControlType.DatePicker,
            this.takeover.getModalWindowLocator());
    private InputLocatorProvider otherReasonAdditionalInformation = new InputLocatorProvider("dispute-charge-step1-other-details-text-area",
            InputLocatorProvider.ControlType.TextArea,
            this.takeover.getModalWindowLocator());

    // Additional Locators
    private static By severalReasonsLinkBy = By.xpath(String.format("//a[contains(@href, \"%s\")]", LocaleWeb.DisputeCharge.introLink));
    private static By reasonForDisputeAccordionACBy = By.xpath(String.format(".//*[@aria-label[contains(., \"%s\")]]", LocaleWeb.DisputeCharge.reasonForDisputeAccordionAC));
    private static By step3PrintButtonBy = By.xpath(".//*[contains(@id,'dispute-charge-print-button')]//span[2]");
    private static By step3ReferenceNumberLabelBy = By.xpath(String.format(".//*[text()[contains(., \"%s\")]]", LocaleWeb.DisputeCharge.step3ReferenceNumber));

    @Override
    public void verifyTakeoverOnStepX(int currentStep) throws Exception {
        //Verify TakeOver Header
        takeover.verifyTakeoverHeader(GlobalsWeb.takeoverHeaderBy, LocaleWeb.DisputeCharge.header);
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
                LocaleWeb.DisputeCharge.step2Confirm,
                LocaleWeb.DisputeCharge.step3Confirm);
        //Verify Print Button is present
        takeover.verifyPrintOnStepX(currentStep, step3PrintButtonBy);
        //Verify Print Button is present
        takeover.verifyReferenceNumberOnStepX(currentStep, step3ReferenceNumberLabelBy, LocaleWeb.DisputeCharge.step3ReferenceNumber);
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
    public void initiateDisputeCharge(String reasonForDispute) throws Exception {
        initiateData(reasonForDispute);
        selectFormOptions();
    }

    @Override
    public void initiateDisputeCharge(String reasonForDispute, boolean withProof) throws Exception {
        initiateDataWithProof(reasonForDispute, withProof);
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
    public void verifyCommonRequiredFieldValidation() throws Exception {
        verifyCommonRequiredFields();
    }

    @Override
    public void verifyRequiredFieldValidation() throws Exception {
        verifyRequiredFields();
    }

    @Override
    public void verifyCommonFormatFieldValidation() throws Exception {
        verifyCommonFormatFields();
    }

    @Override
    public void verifyFormatFieldValidation() throws Exception {
        // Fill data is exceptional case only for dispute a charge for because of different combinations
        fillData();
        verifyFormatValidations();
    }

    @Override
    public void verifyFormDataStillPersists() throws Exception {
        verifyFormDataPersistence();
    }

    @Override
    public void userEntersTransactionDate() throws Exception {
        if (!disputeChargeTransaction.getIsTransactionPreSelected())
            selectTransactionDate();
    }

    @Override
    public void clearFormData() throws Exception {
        clearFormFields();
    }

    @Override
    public void verifyUserDoNotProceed() throws Exception {
        //Verify Stepper's Label
        takeover.verifyStepTextOnStepX(1, GlobalsWeb.stepperProgressBarTextBy, LocaleWeb.TakeoverThreeSteps.stepProgressBarText);
        //Verify the Progress Bar
        takeover.verifyProgressBarOnStepX(1, GlobalsWeb.stepperProgressBarIndicatorsBy);

        switch (disputeChargeTransaction.getDisputeChargeData().getReasonForDispute()) {
            case DoubleCharged:
                verifyUserDoNotProceedForDoubleCharged();
                break;
            case ChargedWrongAmount:
                verifyUserDoNotProceedForChargedWrongAmount();
                break;
            case NeverReceivedRefund:
                verifyUserDoNotProceedForNeverReceivedRefund();
                break;
            default:
                throw new Exception("User should be able to proceed to next step.");
        }
    }

    @Override
    public void clickDisputeTransactionButton() throws Exception {
        fillTransactionDetails();
        getElementChainedByAndTime(creditCardTransactionDetailsHolderBy, disputeTransactionDetailsLinkBy,AutomationData.WAIT_TIME_3S).click();
    }

    /**
     * Fill Transaction Details
     * @throws Exception
     */
    private void fillTransactionDetails() throws Exception {
        disputeChargeTransaction.setIsTransactionPreSelected(true);
        disputeChargeTransaction.setTransactionDetails(new DisputeChargeTransaction.DisputeChargeTransactionData());
        disputeChargeTransaction.getTransactionDetails().setMerchantName(AutomationData.getDisputableTransactionName(true));
        disputeChargeTransaction.getTransactionDetails().setCreditCardCharged(getLast4Characters(AutomationData.getLinkedCardNumberToClick()));

        String transactionAmount = replaceNBSP(
                findElementBy(
                        new ByChained(creditCardTransactionDetailsHolderBy, disputeTransactionDetailsAmountLinkBy)).getText());
        String transactionDate = replaceNBSP(
                findElementBy(
                        new ByChained(creditCardTransactionDetailsHolderBy, disputeTransactionDetailsDateLinkBy)).getText());
        String transactionPostedDate = replaceNBSP(
                findElementBy(
                        new ByChained(creditCardTransactionDetailsHolderBy, disputeTransactionDetailsPostedDateLinkBy)).getText());
        disputeChargeTransaction.getTransactionDetails().setAmount(common.parseAmount(transactionAmount));
        disputeChargeTransaction.getTransactionDetails().setDate(common.getDateFromString(transactionDate));
        disputeChargeTransaction.getTransactionDetails().setPostedDate(common.getDateFromString(transactionPostedDate));
    }

    /**
     * Verify User Do Not Proceed For Double Charged
     * @throws Exception
     */
    private void verifyUserDoNotProceedForDoubleCharged() throws Exception {
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.DoubleCharged.headsUpNoTitle, false);
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.DoubleCharged.headsUpNoDescription, false);
    }

    /**
     * Verify User Do Not Proceed For Charged Wrong Amount
     * @throws Exception
     */
    private void verifyUserDoNotProceedForChargedWrongAmount() throws Exception {
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.ChargedWrongAmount.headsUpNoTitle, false);
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.ChargedWrongAmount.headsUpNoDescription, false);
    }

    /**
     * Verify User Do Not Proceed For Never Received Refund
     * @throws Exception
     */
    private void verifyUserDoNotProceedForNeverReceivedRefund() throws Exception {
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.NeverReceivedRefund.headsUpNoTitle, false);
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.NeverReceivedRefund.headsUpNoDescription, false);
    }

    /**
     * Verify Form Data Persistence
     *
     * @throws Exception
     */
    private void verifyFormDataPersistence() throws Exception {
        verifyCommonFormDataPersistence();

        switch (disputeChargeTransaction.getDisputeChargeData().getReasonForDispute()) {
            case CancelledCharge:
                verifyCancelledChargeDataPersistence();
                break;
            case ServiceNeverReceived:
                verifyServiceNeverReceivedDataPersistence();
                break;
            case DoubleCharged:
                verifyDoubleChargedDataPersistence();
                break;
            case ChargedWrongAmount:
                verifyChargedWrongAmountDataPersistence();
                break;
            case NeverReceivedRefund:
                verifyNeverReceivedRefundDataPersistence();
                break;
            case DidNotAuthorizeTransaction:
                verifyDidNotAuthorizeTransactionDataPersistence();
                break;
            case OtherReason:
                verifyOtherReasonDataPersistence();
                break;
            default:
                throw new Exception("Reason for dispute type is expected to verify components.");
        }
    }

    /**
     * Verify Cancelled Charge Data Persistence
     */
    private void verifyCancelledChargeDataPersistence() throws Exception  {
        //TODO: Will be updated in R1
//        verifyTextBoxData(
//                cancellationDate.getFormFieldLocator(),
//                common.getShortDateFormat(common.getDate(disputeChargeTransaction.getDisputeChargeData().getCancelledCharge().getCancellationDate()), false),
//                false);

        validateDropdownSelectedText(
                cancellationMethod.getFormFieldLocator(),
                this.cancellationMethodsList.get(disputeChargeTransaction.getDisputeChargeData().getCancelledCharge().getCancellationMethod()));

        if(disputeChargeTransaction.getDisputeChargeData().getCancelledCharge().getCancellationMethod() == DisputeChargeTransaction.CancellationMethod.Other)
        {
            verifyTextBoxData(
                    cancellationOtherMethod.getFormFieldLocator(),
                    disputeChargeTransaction.getDisputeChargeData().getCancelledCharge().getOtherCancellationMethod(),
                    false);
        }
        else
        {
            assertFalse(isElementExists(cancellationOtherMethod.getFormFieldLocator()),
                    "Other cancellation method text box must not exists.");
        }

        if(disputeChargeTransaction.getDisputeChargeData().getCancelledCharge().isProofOfCancellation())
        {
            assertTrue(checkCheckboxCheckedStatus(
                    findElementByIndex(cancellationProof.getFormFieldLocator(), 0)),
                    "Cancellation proof must be selected as Yes.");
        }
        else
        {
            assertTrue(checkCheckboxCheckedStatus(
                    findElementByIndex(cancellationProof.getFormFieldLocator(), 1)),
                    "Cancellation proof must be selected as No.");
        }

        if (!StringUtils.isEmpty(disputeChargeTransaction.getDisputeChargeData().getCancelledCharge().getAdditionalInformation())) {
            verifyTextBoxData(
                    cancellationAdditionalInformation.getFormFieldLocator(),
                    disputeChargeTransaction.getDisputeChargeData().getCancelledCharge().getAdditionalInformation(),
                    false);
        }
    }

    /**
     * Verify Service Never Received Data Persistence
     */
    private void verifyServiceNeverReceivedDataPersistence() throws Exception  {
        if (disputeChargeTransaction.getDisputeChargeData().isContactedToMerchant()) {
            verifyTextBoxData(
                    serviceNeverReceivedTriedToResolve.getFormFieldLocator(),
                    disputeChargeTransaction.getDisputeChargeData().getServiceNeverReceived().getTriedToResolve(),
                    false);
        }

        //TODO: Will be updated in R1
//        verifyTextBoxData(
//                serviceNeverReceivedExpectedDeliveryDate.getFormFieldLocator(),
//                common.getShortDateFormat(common.getDate(disputeChargeTransaction.getDisputeChargeData().getServiceNeverReceived().getExpectedDeliveryDate()), false),
//                false);

        verifyTextBoxData(
                serviceNeverReceivedAdditionalInformation.getFormFieldLocator(),
                disputeChargeTransaction.getDisputeChargeData().getServiceNeverReceived().getAdditionalInformation(),
                false);
    }

    /**
     * Verify Double Charged Data Persistence
     */
    private void verifyDoubleChargedDataPersistence() throws Exception  {
        validateDropdownSelectedText(
                doubleChargedPaymentMethod.getFormFieldLocator(),
                this.paymentMethodsList.get(disputeChargeTransaction.getDisputeChargeData().getDoubleCharged().getPaymentMethod()));

        if (disputeChargeTransaction.getDisputeChargeData().getDoubleCharged().getHaveProof())
        {
            assertTrue(checkCheckboxCheckedStatus(
                    findElementByIndex(doubleChargedHaveProof.getFormFieldLocator(), 0)),
                    "Double charged proof must be selected as Yes.");
        }
        else
        {
            assertTrue(checkCheckboxCheckedStatus(
                    findElementByIndex(doubleChargedHaveProof.getFormFieldLocator(), 1)),
                    "Double charged proof must be selected as No.");
        }

        if (!StringUtils.isEmpty(disputeChargeTransaction.getDisputeChargeData().getDoubleCharged().getAdditionalInformation())) {
            verifyTextBoxData(
                    doubleChargedAdditionalInformation.getFormFieldLocator(),
                    disputeChargeTransaction.getDisputeChargeData().getDoubleCharged().getAdditionalInformation(),
                    false);
        }
    }

    /**
     * Verify Charged Wrong Amount Data Persistence
     */
    private void verifyChargedWrongAmountDataPersistence() throws Exception  {
        if (disputeChargeTransaction.getDisputeChargeData().getChargedWrongAmount().getHaveReceipt()) {
            assertTrue(checkCheckboxCheckedStatus(
                    findElementByIndex(chargedWrongAmountHaveProof.getFormFieldLocator(), 0)),
                    "Charged wrong amount proof must be selected as Yes.");

            verifyCurrencyInputFormat(
                    chargedWrongAmountTransactionAmount.getFormFieldLocator(),
                    common.getCurrencyFormat(disputeChargeTransaction.getDisputeChargeData().getChargedWrongAmount().getTransactionAmount()));

            if (!StringUtils.isEmpty(disputeChargeTransaction.getDisputeChargeData().getChargedWrongAmount().getAdditionalInformation())) {
                verifyTextBoxData(
                        chargedWrongAmountAdditionalInformation.getFormFieldLocator(),
                        disputeChargeTransaction.getDisputeChargeData().getChargedWrongAmount().getAdditionalInformation(),
                        false);
            }
        } else {
            assertTrue(checkCheckboxCheckedStatus(
                    findElementByIndex(chargedWrongAmountHaveProof.getFormFieldLocator(), 1)),
                    "Charged wrong amount proof must be selected as No.");
        }
    }

    /**
     * Verify Never Received Refund Data Persistence
     */
    private void verifyNeverReceivedRefundDataPersistence() throws Exception {
        if (disputeChargeTransaction.getDisputeChargeData().getNeverReceivedRefund().getHaveProof()) {
            assertTrue(checkCheckboxCheckedStatus(
                    findElementByIndex(neverReceivedRefundHaveProof.getFormFieldLocator(), 0)),
                    "Never received refund proof must be selected as Yes.");


            if (!StringUtils.isEmpty(disputeChargeTransaction.getDisputeChargeData().getNeverReceivedRefund().getAdditionalInformation())) {
                verifyTextBoxData(
                        neverReceivedRefundAdditionalInformation.getFormFieldLocator(),
                        disputeChargeTransaction.getDisputeChargeData().getNeverReceivedRefund().getAdditionalInformation(),
                        false);
            }
        } else {
            assertTrue(checkCheckboxCheckedStatus(
                    findElementByIndex(neverReceivedRefundHaveProof.getFormFieldLocator(), 1)),
                    "Never received refund proof must be selected as No.");
        }
    }

    /**
     * Verify Did Not Authorize Transaction Data Persistence
     */
    private void verifyDidNotAuthorizeTransactionDataPersistence() throws Exception {
        if (!disputeChargeTransaction.getDisputeChargeData().isContactedToMerchant()) {
            if (disputeChargeTransaction.getDisputeChargeData().getDidNotAuthorizeTransaction().isAlreadyCancelledCreditCard()) {
                assertTrue(checkCheckboxCheckedStatus(
                        findElementByIndex(didNotAuthorizeTransactionAlreadyCancelledCreditCard.getFormFieldLocator(), 0)),
                        "Transaction already cancelled must be selected as Yes.");
            } else {
                assertTrue(checkCheckboxCheckedStatus(
                        findElementByIndex(didNotAuthorizeTransactionAlreadyCancelledCreditCard.getFormFieldLocator(), 1)),
                        "Transaction already cancelled must be selected as No.");
            }
        }

        if (!StringUtils.isEmpty(disputeChargeTransaction.getDisputeChargeData().getDidNotAuthorizeTransaction().getAdditionalInformation())) {
            verifyTextBoxData(
                    didNotAuthorizeTransactionAdditionalInformation.getFormFieldLocator(),
                    disputeChargeTransaction.getDisputeChargeData().getDidNotAuthorizeTransaction().getAdditionalInformation(),
                    false);
        }
    }

    /**
     * Verify Other Reason Data Persistence
     */
    private void verifyOtherReasonDataPersistence()  throws Exception {
        if (disputeChargeTransaction.getDisputeChargeData().isContactedToMerchant()) {
            verifyTextBoxData(
                    otherReasonActionsTaken.getFormFieldLocator(),
                    disputeChargeTransaction.getDisputeChargeData().getOtherReason().getActionsTaken(),
                    false);
        }

        verifyTextBoxData(
                otherReasonAdditionalInformation.getFormFieldLocator(),
                disputeChargeTransaction.getDisputeChargeData().getOtherReason().getAdditionalInformation(),
                false);

        //TODO: Will be updated in R1
//        verifyTextBoxData(
//                otherReasonResolutionDate.getFormFieldLocator(),
//                common.getShortDateFormat(common.getDate(disputeChargeTransaction.getDisputeChargeData().getOtherReason().getResolutionDate()), false),
//                false);
    }

    /**
     * Verify Common Form Data Persistence
     * @throws Exception
     */
    private void verifyCommonFormDataPersistence() throws Exception {
        if(!disputeChargeTransaction.getIsTransactionPreSelected()) {
            if (disputeChargeTransaction.getDisputeChargeData().isOtherCreditCardUsed()) {
                validateDropdownSelectedText(creditCardUsed.getFormFieldLocator(), LocaleWeb.DisputeCharge.creditCardUsedDefaultBMOValue);

                verifyTextBoxData(
                        otherCreditCardUsed.getFormFieldLocator(),
                        disputeChargeTransaction.getDisputeChargeData().getCreditCardUsed(),
                        false);
            } else {
                validateDropdownSelectedText(creditCardUsed.getFormFieldLocator(), disputeChargeTransaction.getDisputeChargeData().getCreditCardUsed());
            }

            //TODO: Will be updated in R1
//        verifyTextBoxData(
//                transactionDate.getFormFieldLocator(),
//                common.getShortDateFormat(common.getDate(disputeChargeTransaction.getDisputeChargeData().getTransactionDate()), false),
//                false);
//
//        verifyTextBoxData(
//                postedDate.getFormFieldLocator(),
//                common.getShortDateFormat(common.getDate(disputeChargeTransaction.getDisputeChargeData().getPostedDate()), false),
//                false);

            verifyCurrencyInputFormat(
                    transactionAmount.getFormFieldLocator(),
                    common.getCurrencyFormat(disputeChargeTransaction.getDisputeChargeData().getTransactionAmount()));

            verifyTextBoxData(
                    merchantName.getFormFieldLocator(),
                    disputeChargeTransaction.getDisputeChargeData().getMerchantName(),
                    false);
        }

        if(disputeChargeTransaction.getDisputeChargeData().isContactedToMerchant())
        {
            assertTrue(checkCheckboxCheckedStatus(
                    findElementByIndex(contactedToMerchant.getFormFieldLocator(), 0)),
                    "Contacted to merchant must be selected as Yes.");
        }
        else
        {
            assertTrue(checkCheckboxCheckedStatus(
                    findElementByIndex(contactedToMerchant.getFormFieldLocator(), 1)),
                    "Contacted to merchant must be selected as No.");
        }
    }

    /**
     * Clear Form Fields
     *
     * @throws Exception
     */
    private void clearFormFields() throws Exception {
        if (!disputeChargeTransaction.getIsTransactionPreSelected()) {
            wipeOutTextBox(merchantName.getFormFieldLocator(), true);
            selectDropdownByIndex(creditCardUsed.getFormFieldLocator(), 0, true);
            clearAndSendKeysToTextBox(merchantName.getFormFieldLocator(), "M", maxMerchantNameLength, true);
            clearTextBox(postedDate.getFormFieldLocator(), maxDateLength, true);
            clearTextBox(transactionDate.getFormFieldLocator(), maxDateLength, true);
            clearCurrencyInput(transactionAmount.getFormFieldLocator(), true);
            clearTextBox(merchantName.getFormFieldLocator(), maxMerchantNameLength, true);
        }
    }

    /**
     * Select Transaction Date
     *
     * @throws Exception
     */
    private void selectTransactionDate() throws Exception {
        Calendar calendar = Calendar.getInstance();
        //TODO: Cross check date again
        calendar.add(calendar.YEAR, validNoOfYearsToAdd);

        selectDate(transactionDate.getFormFieldLocator(),
                transactionDate.getFormFieldInteractiveElementLocator(),
                common.getLocalDate(calendar.getTime()));
    }

    /**
     * Verify Common Format Fields
     *
     * @throws Exception
     */
    private void verifyCommonFormatFields() throws Exception {
        if(!disputeChargeTransaction.getIsTransactionPreSelected()) {
            String[] merchantNameData = {
                    "ÆæÄäËëÎîÖöÙù-ABC, xy'z Payee name. /hi",
                    "A1#ÆæÄäËëÎîŒœÖöÙùŸÿB2!@#$%^&*()<>?/{}[]`~<>?|C3",
                    "This is Merchant name 123456789",
                    "!@#$%^&*()<>?/{}[]`~<>?|C3",
                    "ÆæÄäËëÎîŒœÖöÙùŸÿ", "!@#$% 999 ÆæÄä 500 Merchant Number ËëÎîŒœÖöÙùŸÿ"};

            AmountValidator transactionAmountValidator = new AmountValidator.Builder(
                    transactionAmount.getFormFieldLocator(),
                    transactionAmount.getFieldErrorLabelLocator(),
                    new BigDecimal("0.01"),
                    new BigDecimal("999999999.99"),
                    maxAmountLength)
                    .withRequiredValidation(LocaleWeb.DisputeCharge.transactionAmountRequiredFieldError)
                    .withMinimumAmountValidation(LocaleWeb.DisputeCharge.transactionAmountFormatFieldError)
                    .withMaximumAmountValidation(LocaleWeb.DisputeCharge.transactionAmountFormatFieldLessThanError)
                    .withNotAllowedCharsValidation(LocaleWeb.DisputeCharge.transactionAmountFormatFieldAcceptedFormatError)
                    .withValidRangeValidation()
                    .build();

            transactionAmountValidator.validate();

            // Validate Transaction Date
            validateDateField(transactionDate,
                    LocaleWeb.DisputeCharge.transactionDateFormatFieldError);

            // Validate Future Transaction Date
            Calendar transactionFutureDate = Calendar.getInstance();
            transactionFutureDate.add(transactionFutureDate.YEAR, 1);
            clearAndSendKeysToTextBox(transactionDate.getFormFieldLocator(),
                    common.getDateString(transactionFutureDate.getTime()), maxDateLength);
            verifyElementText(transactionDate.getFieldErrorLabelLocator(),
                    LocaleWeb.DisputeCharge.transactionDateFutureError);

            // Validate Past Transaction Date
            Calendar transactionPastDate = Calendar.getInstance();
            transactionPastDate.add(transactionPastDate.YEAR, -5);
            clearAndSendKeysToTextBox(transactionDate.getFormFieldLocator(),
                    common.getDateString(transactionPastDate.getTime()), maxDateLength);
            verifyElementText(transactionDate.getFieldErrorLabelLocator(),
                    LocaleWeb.DisputeCharge.transactionDatePastError);

            // Set Valid Transaction Date
            selectTransactionDate();

            // Validate Posted Date
            validateDateField(postedDate,
                    LocaleWeb.DisputeCharge.postedDateFormatFieldError);

            // Validate Future Posted Date
            Calendar postedFutureDate = Calendar.getInstance();
            postedFutureDate.add(postedFutureDate.YEAR, 1);
            clearAndSendKeysToTextBox(postedDate.getFormFieldLocator(),
                    common.getDateString(postedFutureDate.getTime()), maxDateLength);
            verifyElementText(postedDate.getFieldErrorLabelLocator(),
                    LocaleWeb.DisputeCharge.postedDateFutureError);

            // Validate Past Posted Date
            Calendar postedDateWithinRange = Calendar.getInstance();
            postedDateWithinRange.add(postedDateWithinRange.YEAR, -2);
            clearAndSendKeysToTextBox(postedDate.getFormFieldLocator(),
                    common.getDateString(postedDateWithinRange.getTime()), maxDateLength);
            verifyElementText(postedDate.getFieldErrorLabelLocator(),
                    LocaleWeb.DisputeCharge.postedDateAdditionalFormatFieldError);

            // Validate Merchant Name
            for (String strMerchantName : merchantNameData) {
                validateMerchantName(strMerchantName, merchantName.getFormFieldLocator(),
                        merchantName.getFieldErrorLabelLocator(), maxMerchantNameLength,
                        LocaleWeb.DisputeCharge.merchantNameRequiredFieldError,
                        LocaleWeb.DisputeCharge.merchantNameFormatFieldError, true);
            }
        }
    }

    /**
     * Verify Format Validations
     *
     * @throws Exception
     */
    private void verifyFormatValidations() throws Exception {
        switch (disputeChargeTransaction.getDisputeChargeData().getReasonForDispute()) {
            case CancelledCharge:
                verifyCancelledChargeFormatValidations();
                break;
            case ServiceNeverReceived:
                verifyServiceNeverReceivedFormatValidations();
                break;
            case DoubleCharged:
                verifyDoubleChargedFormatValidations();
                break;
            case ChargedWrongAmount:
                verifyChargedWrongAmountFormatValidations();
                break;
            case NeverReceivedRefund:
                verifyNeverReceivedRefundFormatValidations();
                break;
            case DidNotAuthorizeTransaction:
                verifyDidNotAuthorizeTransactionFormatValidations();
                break;
            case OtherReason:
                verifyOtherReasonFormatValidations();
                break;
            default:
                throw new Exception("Reason for dispute type is expected to verify components.");
        }
    }

    /**
     * Verify Cancelled Charge Format Validations
     * @throws Exception
     */
    private void verifyCancelledChargeFormatValidations() throws Exception {
        // Validate Cancellation Date
        validateDateField(cancellationDate,
                LocaleWeb.DisputeCharge.CancelledCharge.cancellationDateFormatFieldError);

        // Validate Future Cancellation Date
        Calendar cancellationFutureDate = Calendar.getInstance();
        cancellationFutureDate.add(cancellationFutureDate.YEAR, 1);
        clearAndSendKeysToTextBox(cancellationDate.getFormFieldLocator(),
                common.getDateString(cancellationFutureDate.getTime()), maxDateLength);
        verifyElementText(cancellationDate.getFieldErrorLabelLocator(),
                LocaleWeb.DisputeCharge.CancelledCharge.cancellationDateFutureError);

        // Validate Past Cancellation Date
        Calendar cancellationPastDate = Calendar.getInstance();
        cancellationPastDate.add(cancellationPastDate.YEAR, -5);
        clearAndSendKeysToTextBox(cancellationDate.getFormFieldLocator(),
                common.getDateString(cancellationPastDate.getTime()), maxDateLength);
        verifyElementText(cancellationDate.getFieldErrorLabelLocator(),
                LocaleWeb.DisputeCharge.CancelledCharge.cancellationDatePastError);

        // Validate Additional Information
        String additionalInfo = AutomationData.getFakeData().lorem().fixedString(additionalInformationInvalidCharLength);
        wipeOutTextBox(cancellationAdditionalInformation.getFormFieldLocator(), true);
        clearAndSendKeysToTextBox(cancellationAdditionalInformation.getFormFieldLocator(), additionalInfo, 0, true);
        verifyElementText(cancellationAdditionalInformation.getFieldErrorLabelLocator(),
                LocaleWeb.DisputeCharge.reached1000Chars);
    }

    /**
     * Verify Service Never Received Format Validations
     * @throws Exception
     */
    private void verifyServiceNeverReceivedFormatValidations() throws Exception {
        String additionalInfo = AutomationData.getFakeData().lorem().fixedString(additionalInformationInvalidCharLength);
        if (disputeChargeTransaction.getDisputeChargeData().isContactedToMerchant()) {
            // Validate Tried To Resolve Information
            wipeOutTextBox(serviceNeverReceivedTriedToResolve.getFormFieldLocator(), true);
            clearAndSendKeysToTextBox(serviceNeverReceivedTriedToResolve.getFormFieldLocator(), additionalInfo, 0, true);
            verifyElementText(serviceNeverReceivedTriedToResolve.getFieldErrorLabelLocator(),
                    LocaleWeb.DisputeCharge.reached1000Chars);
        }

        // Validate Tried To Resolve Information
        wipeOutTextBox(serviceNeverReceivedAdditionalInformation.getFormFieldLocator(), true);
        clearAndSendKeysToTextBox(serviceNeverReceivedAdditionalInformation.getFormFieldLocator(), additionalInfo, 0, true);
        verifyElementText(serviceNeverReceivedAdditionalInformation.getFieldErrorLabelLocator(),
                LocaleWeb.DisputeCharge.reached1000Chars);

        // Validate Expected Delivery Date
        validateDateField(serviceNeverReceivedExpectedDeliveryDate,
                LocaleWeb.DisputeCharge.ServiceNeverReceived.expectedDeliveryDateFormatFieldError);

        // Validate Future Expected Delivery Date
        // Accepted date range is (today - 3 years) to (December 31, current year + 30 years) (e.g. IF today is March 1, 2021, the accepted range is March 1, 2018 - December 31, 2051)
        Calendar expectedDeliveryFutureDate = Calendar.getInstance();
        expectedDeliveryFutureDate.add(expectedDeliveryFutureDate.YEAR, 35);
        clearAndSendKeysToTextBox(serviceNeverReceivedExpectedDeliveryDate.getFormFieldLocator(),
                common.getDateString(expectedDeliveryFutureDate.getTime()), maxDateLength);
        verifyElementText(serviceNeverReceivedExpectedDeliveryDate.getFieldErrorLabelLocator(),
                LocaleWeb.DisputeCharge.ServiceNeverReceived.expectedDeliveryDateFutureError);

        // Validate Past Expected Delivery Date
        Calendar expectedDeliveryPastDate = Calendar.getInstance();
        expectedDeliveryPastDate.add(expectedDeliveryPastDate.YEAR, -5);
        clearAndSendKeysToTextBox(serviceNeverReceivedExpectedDeliveryDate.getFormFieldLocator(),
                common.getDateString(expectedDeliveryPastDate.getTime()), maxDateLength);
        verifyElementText(serviceNeverReceivedExpectedDeliveryDate.getFieldErrorLabelLocator(),
                LocaleWeb.DisputeCharge.ServiceNeverReceived.expectedDeliveryDatePastError);
    }

    /**
     * Verify Double Charged Format Validations
     * @throws Exception
     */
    private void verifyDoubleChargedFormatValidations() throws Exception {
        String additionalInfo = AutomationData.getFakeData().lorem().fixedString(additionalInformationInvalidCharLength);

        switch (disputeChargeTransaction.getDisputeChargeData().getDoubleCharged().getPaymentMethod()) {
            case BMOCreditCard:
                // Validate Additional Information
                wipeOutTextBox(doubleChargedAdditionalInformation.getFormFieldLocator(), true);
                clearAndSendKeysToTextBox(doubleChargedAdditionalInformation.getFormFieldLocator(), additionalInfo, 0, true);
                verifyElementText(doubleChargedAdditionalInformation.getFieldErrorLabelLocator(),
                        LocaleWeb.DisputeCharge.reached1000Chars);
                break;
            case AnotherCreditCard:
            case DebitCard:
            case Cash:
                if(disputeChargeTransaction.getDisputeChargeData().getDoubleCharged().getHaveProof())
                {
                    // Validate Additional Information
                    wipeOutTextBox(doubleChargedAdditionalInformation.getFormFieldLocator(), true);
                    clearAndSendKeysToTextBox(doubleChargedAdditionalInformation.getFormFieldLocator(), additionalInfo, 0, true);
                    verifyElementText(doubleChargedAdditionalInformation.getFieldErrorLabelLocator(),
                            LocaleWeb.DisputeCharge.reached1000Chars);
                }
                else {
                    assertFalse(isElementExists(doubleChargedAdditionalInformation.getFormFieldLocator()),
                            "Additional information must not exists.");
                }
                break;
            default:
                fail("Payment method must be provided.");
                break;
        }
    }

    /**
     * Verify Charged Wrong Amount Format Validations
     * @throws Exception
     */
    private void verifyChargedWrongAmountFormatValidations() throws Exception {
        if (disputeChargeTransaction.getDisputeChargeData().getChargedWrongAmount().getHaveReceipt()) {
            AmountValidator transactionAmountValidator = new AmountValidator.Builder(
                    chargedWrongAmountTransactionAmount.getFormFieldLocator(),
                    chargedWrongAmountTransactionAmount.getFieldErrorLabelLocator(),
                    new BigDecimal("0.01"),
                    new BigDecimal("999999999.99"),
                    maxAmountLength)
                    .withRequiredValidation(LocaleWeb.DisputeCharge.ChargedWrongAmount.transactionAmountRequiredFieldError)
                    .withMinimumAmountValidation(LocaleWeb.DisputeCharge.ChargedWrongAmount.transactionAmountFormatFieldError)
                    .withMaximumAmountValidation(LocaleWeb.DisputeCharge.ChargedWrongAmount.transactionAmountFormatFieldLessThanError)
                    .withNotAllowedCharsValidation(LocaleWeb.DisputeCharge.ChargedWrongAmount.transactionAmountFormatFieldAcceptedFormatError)
                    .withValidRangeValidation()
                    .build();

            transactionAmountValidator.validate();

            String additionalInfo = AutomationData.getFakeData().lorem().fixedString(additionalInformationInvalidCharLength);
            // Validate Additional Information
            wipeOutTextBox(chargedWrongAmountAdditionalInformation.getFormFieldLocator(), true);
            clearAndSendKeysToTextBox(chargedWrongAmountAdditionalInformation.getFormFieldLocator(), additionalInfo, 0, true);
            verifyElementText(chargedWrongAmountAdditionalInformation.getFieldErrorLabelLocator(),
                    LocaleWeb.DisputeCharge.reached1000Chars);
        }
    }

    /**
     * Verify Never Received Refund Format Validations
     * @throws Exception
     */
    private void verifyNeverReceivedRefundFormatValidations() throws Exception {
        if (disputeChargeTransaction.getDisputeChargeData().getNeverReceivedRefund().getHaveProof()) {
            String additionalInfo = AutomationData.getFakeData().lorem().fixedString(additionalInformationInvalidCharLength);
            // Validate Additional Information
            wipeOutTextBox(neverReceivedRefundAdditionalInformation.getFormFieldLocator(), true);
            clearAndSendKeysToTextBox(neverReceivedRefundAdditionalInformation.getFormFieldLocator(), additionalInfo, 0, true);
            verifyElementText(neverReceivedRefundAdditionalInformation.getFieldErrorLabelLocator(),
                    LocaleWeb.DisputeCharge.reached1000Chars);
        }
        else {
            assertFalse(isElementExists(neverReceivedRefundAdditionalInformation.getFormFieldLocator()),
                    "Additional information must not exists.");
        }
    }

    /**
     * Verify Did Not Authorize Transaction Format Validations
     * @throws Exception
     */
    private void verifyDidNotAuthorizeTransactionFormatValidations() throws Exception {
        String additionalInfo = AutomationData.getFakeData().lorem().fixedString(additionalInformationInvalidCharLength);
        // Validate Additional Information
        wipeOutTextBox(didNotAuthorizeTransactionAdditionalInformation.getFormFieldLocator(), true);
        clearAndSendKeysToTextBox(didNotAuthorizeTransactionAdditionalInformation.getFormFieldLocator(), additionalInfo, 0, true);
        verifyElementText(didNotAuthorizeTransactionAdditionalInformation.getFieldErrorLabelLocator(),
                LocaleWeb.DisputeCharge.reached1000Chars);
    }

    /**
     * Verify Other Reason Format Validations
     * @throws Exception
     */
    private void verifyOtherReasonFormatValidations() throws Exception {
        String additionalInfo = AutomationData.getFakeData().lorem().fixedString(additionalInformationInvalidCharLength);
        if (disputeChargeTransaction.getDisputeChargeData().isContactedToMerchant()) {
            // Validate Actions Taken Information
            wipeOutTextBox(otherReasonActionsTaken.getFormFieldLocator(), true);
            clearAndSendKeysToTextBox(otherReasonActionsTaken.getFormFieldLocator(), additionalInfo, 0, true);
            verifyElementText(otherReasonActionsTaken.getFieldErrorLabelLocator(),
                    LocaleWeb.DisputeCharge.reached1000Chars);
        }

        // Validate Cancellation Date
        validateDateField(otherReasonResolutionDate,
                LocaleWeb.DisputeCharge.OtherReason.resolutionDateFormatFieldError);

        // Validate Future Cancellation Date
        Calendar otherReasonResolutionFutureDate = Calendar.getInstance();
        otherReasonResolutionFutureDate.add(otherReasonResolutionFutureDate.YEAR, 1);
        clearAndSendKeysToTextBox(otherReasonResolutionDate.getFormFieldLocator(),
                common.getDateString(otherReasonResolutionFutureDate.getTime()), maxDateLength);
        verifyElementText(otherReasonResolutionDate.getFieldErrorLabelLocator(),
                LocaleWeb.DisputeCharge.OtherReason.resolutionDateFutureError);

        // Validate Past Cancellation Date
        Calendar otherReasonResolutionPastDate = Calendar.getInstance();
        otherReasonResolutionPastDate.add(otherReasonResolutionPastDate.YEAR, -5);
        clearAndSendKeysToTextBox(otherReasonResolutionDate.getFormFieldLocator(),
                common.getDateString(otherReasonResolutionPastDate.getTime()), maxDateLength);
        verifyElementText(otherReasonResolutionDate.getFieldErrorLabelLocator(),
                LocaleWeb.DisputeCharge.OtherReason.resolutionDatePastError);

        // Validate Additional Information
        wipeOutTextBox(otherReasonAdditionalInformation.getFormFieldLocator(), true);
        clearAndSendKeysToTextBox(otherReasonAdditionalInformation.getFormFieldLocator(), additionalInfo, 0, true);
        verifyElementText(otherReasonAdditionalInformation.getFieldErrorLabelLocator(),
                LocaleWeb.DisputeCharge.reached1000Chars);
    }

    /**
     * Verify Common Required Fields
     *
     * @throws Exception
     */
    private void verifyCommonRequiredFields() throws Exception {
        if(!disputeChargeTransaction.getIsTransactionPreSelected()) {
            verifyElementText(creditCardUsed.getFieldErrorLabelLocator(),
                    LocaleWeb.DisputeCharge.creditCardUsedRequiredFieldError);
            verifyElementText(transactionDate.getFieldErrorLabelLocator(),
                    LocaleWeb.DisputeCharge.transactionDateRequiredFieldError);
            verifyElementText(transactionAmount.getFieldErrorLabelLocator(),
                    LocaleWeb.DisputeCharge.transactionAmountRequiredFieldError);
            verifyElementText(merchantName.getFieldErrorLabelLocator(),
                    LocaleWeb.DisputeCharge.merchantNameRequiredFieldError);

            selectTransactionDate();

            clearTextBox(postedDate.getFormFieldLocator(), maxDateLength, true);
            verifyElementText(postedDate.getFieldErrorLabelLocator(),
                    LocaleWeb.DisputeCharge.postedDateRequiredFieldError);
        }

        verifyElementText(contactedToMerchant.getFieldErrorLabelLocator(),
                LocaleWeb.DisputeCharge.contactedToMerchantRequiredFieldError);
        verifyElementText(reasonForDispute.getFieldErrorLabelLocator(),
                LocaleWeb.DisputeCharge.reasonForDisputeRequiredFieldError);
    }

    /**
     * Verify Required Fields
     *
     * @throws Exception
     */
    private void verifyRequiredFields() throws Exception {
        switch (disputeChargeTransaction.getDisputeChargeData().getReasonForDispute()) {
            case CancelledCharge:
                verifyCancelledChargeRequiredFields();
                break;
            case ServiceNeverReceived:
                verifyServiceNeverReceivedRequiredFields();
                break;
            case DoubleCharged:
                verifyDoubleChargedRequiredFields();
                break;
            case ChargedWrongAmount:
                verifyChargedWrongAmountRequiredFields();
                break;
            case NeverReceivedRefund:
                verifyNeverReceivedRefundRequiredFields();
                break;
            case DidNotAuthorizeTransaction:
                verifyDidNotAuthorizeTransactionRequiredFields();
                break;
            case OtherReason:
                verifyOtherReasonRequiredFields();
                break;
            default:
                throw new Exception("Reason for dispute type is expected to verify components.");
        }
    }

    /**
     * Verify Cancelled Charge Required Fields
     *
     * @throws Exception
     */
    private void verifyCancelledChargeRequiredFields() throws Exception {
        verifyElementText(cancellationDate.getFieldErrorLabelLocator(),
                LocaleWeb.DisputeCharge.CancelledCharge.cancellationDateRequiredFieldError);
        verifyElementText(cancellationMethod.getFieldErrorLabelLocator(),
                LocaleWeb.DisputeCharge.CancelledCharge.cancellationMethodRequiredFieldError);
        verifyElementText(cancellationProof.getFieldErrorLabelLocator(),
                LocaleWeb.DisputeCharge.CancelledCharge.proofOfCancellationTitleRequiredFieldError);
    }

    /**
     * Verify Service Never Received Required Fields
     *
     * @throws Exception
     */
    private void verifyServiceNeverReceivedRequiredFields() throws Exception {
        if (disputeChargeTransaction.getDisputeChargeData().isContactedToMerchant())
            verifyElementText(serviceNeverReceivedTriedToResolve.getFieldErrorLabelLocator(),
                    LocaleWeb.DisputeCharge.ServiceNeverReceived.triedToResolveDetailsRequiredFieldError);
        else
            assertFalse(isElementExists(
                    serviceNeverReceivedTriedToResolve.getFieldErrorLabelLocator()),
                    "Tried to resolve error label must not exist.");

        verifyElementText(serviceNeverReceivedAdditionalInformation.getFieldErrorLabelLocator(),
                LocaleWeb.DisputeCharge.ServiceNeverReceived.detailsRequiredFieldError);
        verifyElementText(serviceNeverReceivedExpectedDeliveryDate.getFieldErrorLabelLocator(),
                LocaleWeb.DisputeCharge.ServiceNeverReceived.expectedDeliveryDateRequiredFieldError);
    }

    /**
     * Verify Double Charged Required Fields
     *
     * @throws Exception
     */
    private void verifyDoubleChargedRequiredFields() throws Exception {
        verifyElementText(doubleChargedPaymentMethod.getFieldErrorLabelLocator(),
                LocaleWeb.DisputeCharge.DoubleCharged.paymentMethodRequiredFieldError);

        selectDropdownByIndex(doubleChargedPaymentMethod.getFormFieldLocator(),
                disputeChargeTransaction.getDisputeChargeData().getDoubleCharged().getPaymentMethodIndex(), true);

        takeover.clickOnPrimaryButton();

        switch (disputeChargeTransaction.getDisputeChargeData().getDoubleCharged().getPaymentMethod()) {
            case BMOCreditCard:
                verifyElementText(doubleChargedHaveProof.getFieldErrorLabelLocator(),
                        LocaleWeb.DisputeCharge.DoubleCharged.bmoCreditCardHaveReceiptRequiredFieldError);
                break;
            case AnotherCreditCard:
                verifyElementText(doubleChargedHaveProof.getFieldErrorLabelLocator(),
                        LocaleWeb.DisputeCharge.DoubleCharged.anotherCreditCardHaveStatementRequiredFieldError);
                break;
            case DebitCard:
                verifyElementText(doubleChargedHaveProof.getFieldErrorLabelLocator(),
                        LocaleWeb.DisputeCharge.DoubleCharged.debitCardHaveBankStatementRequiredFieldError);
                break;
            case Cash:
                verifyElementText(doubleChargedHaveProof.getFieldErrorLabelLocator(),
                        LocaleWeb.DisputeCharge.DoubleCharged.cashHaveReceiptRequiredFieldError);
                break;
            default:
                fail("Payment method must be provided.");
                break;
        }
    }

    /**
     * Verify Charged Wrong Amount Required Fields
     *
     * @throws Exception
     */
    private void verifyChargedWrongAmountRequiredFields() throws Exception {
        verifyElementText(chargedWrongAmountHaveProof.getFieldErrorLabelLocator(),
                LocaleWeb.DisputeCharge.ChargedWrongAmount.haveReceiptRequiredFieldError);

        if (disputeChargeTransaction.getDisputeChargeData().getChargedWrongAmount().getHaveReceipt()) {
            common.scrollAndClickElement(
                    findElementByIndex(chargedWrongAmountHaveProof.getFormFieldInteractiveElementLocator(), 0));

            sendSpecialKeys(chargedWrongAmountTransactionAmount.getFormFieldLocator(), Keys.TAB, true);

            verifyElementText(chargedWrongAmountTransactionAmount.getFieldErrorLabelLocator(),
                    LocaleWeb.DisputeCharge.ChargedWrongAmount.transactionAmountRequiredFieldError);
        } else {
            assertFalse(isElementExists(chargedWrongAmountTransactionAmount.getFieldErrorLabelLocator()),
                    "Transaction amount error label must not exist.");
        }
    }

    /**
     * Verify Never Received Refund Required Fields
     *
     * @throws Exception
     */
    private void verifyNeverReceivedRefundRequiredFields() throws Exception {
        verifyElementText(neverReceivedRefundHaveProof.getFieldErrorLabelLocator(),
                LocaleWeb.DisputeCharge.NeverReceivedRefund.haveProofRequiredFieldError);
    }

    /**
     * Verify Did Not Authorize Transaction Required Fields
     *
     * @throws Exception
     */
    private void verifyDidNotAuthorizeTransactionRequiredFields() throws Exception {
        if (!disputeChargeTransaction.getDisputeChargeData().isContactedToMerchant()) {
            takeover.clickOnPrimaryButton();

            verifyElementText(didNotAuthorizeTransactionAlreadyCancelledCreditCard.getFieldErrorLabelLocator(),
                    LocaleWeb.DisputeCharge.DidNotAuthorizeTransaction.cancelledCreditCardRequiredFieldError);
        }
    }

    /**
     * Verify Other Reason Required Fields
     *
     * @throws Exception
     */
    private void verifyOtherReasonRequiredFields() throws Exception {
        if (disputeChargeTransaction.getDisputeChargeData().isContactedToMerchant()) {
            verifyElementText(otherReasonActionsTaken.getFieldErrorLabelLocator(),
                    LocaleWeb.DisputeCharge.OtherReason.actionsTakenRequiredFieldError);
        }

        verifyElementText(otherReasonResolutionDate.getFieldErrorLabelLocator(),
                LocaleWeb.DisputeCharge.OtherReason.resolutionDateRequiredFieldError);
        verifyElementText(otherReasonAdditionalInformation.getFieldErrorLabelLocator(),
                LocaleWeb.DisputeCharge.OtherReason.additionalInformationDetailsRequiredFieldError);
    }

    /**
     * Verify All Form Components Are Present
     *
     * @throws Exception
     */
    private void verifyComponents() throws Exception {
        verifyDisputeChargeCommonComponents();

        switch (disputeChargeTransaction.getDisputeChargeData().getReasonForDispute()) {
            case CancelledCharge:
                verifyCancelledChargeComponents();
                break;
            case ServiceNeverReceived:
                verifyServiceNeverReceivedComponents();
                break;
            case DoubleCharged:
                verifyDoubleChargedComponents();
                break;
            case ChargedWrongAmount:
                verifyChargedWrongAmountComponents();
                break;
            case NeverReceivedRefund:
                verifyNeverReceivedRefundComponents();
                break;
            case DidNotAuthorizeTransaction:
                verifyDidNotAuthorizeTransactionComponents();
                break;
            case OtherReason:
                verifyOtherReasonComponents();
                break;
            default:
                throw new Exception("Reason for dispute type is expected to verify components.");
        }
    }

    /**
     * Verify Dispute Charge Common Components
     *
     * @throws Exception
     */
    private void verifyDisputeChargeCommonComponents() throws Exception {
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.intro1, false);
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.intro2, false);
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.intro3, false);

        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.titleTransactionDetails, false);

        if(disputeChargeTransaction.getIsTransactionPreSelected())
        {
            takeover.getElementByInnerText(LocaleWeb.DisputeCharge.creditCardUsed, false);
            takeover.getElementByInnerText(LocaleWeb.DisputeCharge.transactionDate, false);
            takeover.getElementByInnerText(LocaleWeb.DisputeCharge.postedDate, false);
            takeover.getElementByInnerText(LocaleWeb.DisputeCharge.transactionAmount, false);
            takeover.getElementByInnerText(LocaleWeb.DisputeCharge.merchantName, false);
        }
        else
        {
            verifyElementText(creditCardUsed.getFieldLabelLocator(), LocaleWeb.DisputeCharge.creditCardUsed);
            verifyElementExist(creditCardUsed.getFormFieldLocator());

            verifyElementText(transactionDate.getFieldLabelLocator(), LocaleWeb.DisputeCharge.transactionDate);
            verifyElementExist(transactionDate.getFormFieldLocator());

            verifyElementText(transactionDate.getFieldLabelLocator(), LocaleWeb.DisputeCharge.transactionDate);
            verifyElementExist(transactionDate.getFormFieldLocator());
            verifyElementText(transactionDate.getFieldInfoLocator(), LocaleWeb.DisputeCharge.transactionDateInfo);

            verifyElementText(postedDateLabelBy, LocaleWeb.DisputeCharge.postedDate);
            verifyElementExist(postedDate.getFormFieldLocator());
            verifyElementText(postedDate.getFieldInfoLocator(), LocaleWeb.DisputeCharge.postedDateInfo);

            verifyElementText(transactionAmount.getFieldLabelLocator(), LocaleWeb.DisputeCharge.transactionAmount);
            verifyElementExist(transactionAmount.getFormFieldLocator());

            takeover.getElementByInnerText(LocaleWeb.DisputeCharge.titleMerchantDetails, false);

            verifyElementText(merchantName.getFieldLabelLocator(), LocaleWeb.DisputeCharge.merchantName);
            verifyElementExist(merchantName.getFormFieldLocator());
        }

        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.contactedToMerchantTitle, false);
        findElementByIndex(contactedToMerchant.getFormFieldInteractiveElementLocator(), 0);
        findElementByIndex(contactedToMerchant.getFormFieldInteractiveElementLocator(), 1);

        verifyElementText(reasonForDispute.getFieldLabelLocator(), LocaleWeb.DisputeCharge.reasonForDispute);
        verifyElementExist(reasonForDispute.getFormFieldLocator());

        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.reasonForDisputeAccordion, false);
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.reasonForDisputeCancelledChargeTitle, false);
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.reasonForDisputeCancelledChargeDescription, false);
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.reasonForDisputeMerchandiseServiceNeverReceivedTitle, false);
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.reasonForDisputeMerchandiseServiceNeverReceivedDescription, false);
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.reasonForDisputeDoubleChargedTitle, false);
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.reasonForDisputeDoubleChargedDescription, false);
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.reasonForDisputeChargedWrongAmountTitle, false);
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.reasonForDisputeChargedWrongAmountDescription, false);
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.reasonForDisputeNeverReceivedRefundTitle, false);
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.reasonForDisputeNeverReceivedRefundDescription, false);
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.reasonForDisputeDidNotAuthorizeTransactionTitle, false);
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.reasonForDisputeDidNotAuthorizeTransactionDescription, false);
    }

    /**
     * Verify Cancelled Charge Components
     *
     * @throws Exception
     */
    private void verifyCancelledChargeComponents() throws Exception {
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.reasonForDisputeDetails, false);

        verifyElementText(cancellationDateLabelBy, LocaleWeb.DisputeCharge.CancelledCharge.cancellationDate);
        verifyElementExist(cancellationDate.getFormFieldLocator());
        verifyElementText(cancellationDate.getFieldInfoLocator(), LocaleWeb.DisputeCharge.CancelledCharge.cancellationDateInfo);

        verifyElementText(cancellationMethod.getFieldLabelLocator(), LocaleWeb.DisputeCharge.CancelledCharge.cancellationMethod);
        verifyElementExist(cancellationMethod.getFormFieldLocator());

        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.CancelledCharge.proofOfCancellationTitle, false);
        findElementByIndex(cancellationProof.getFormFieldInteractiveElementLocator(), 0);
        findElementByIndex(cancellationProof.getFormFieldInteractiveElementLocator(), 1);

        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.CancelledCharge.additionalInformationTitle, false);
        //TODO: Check again
//        verifyElementText(cancellationAdditionalInformation.getFieldLabelLocator(),
//                LocaleWeb.DisputeCharge.CancelledCharge.additionalInformationDetails);
        verifyElementExist(cancellationAdditionalInformation.getFormFieldLocator());
//        verifyAriaLabel(cancellationAdditionalInformation.getFormFieldLocator(),
//                LocaleWeb.DisputeCharge.CancelledCharge.additionalInformationDetailsAC);
        //TODO: Check for french
//        verifyElementText(cancellationAdditionalInformation.getFieldInfoLocator(),
//                LocaleWeb.DisputeCharge.CancelledCharge.additionalInformationDetailsInfo);
    }

    /**
     * Verify Service Never Received Components
     *
     * @throws Exception
     */
    private void verifyServiceNeverReceivedComponents() throws Exception {
        //TODO: Check this again in next PR
//        if (disputeChargeTransaction.getDisputeChargeData().isContactedToMerchant()) {
//            takeover.getElementByInnerText(LocaleWeb.DisputeCharge.ServiceNeverReceived.triedToResolveTitle, false);
//
//            verifyElementText(serviceNeverReceivedTriedToResolve.getFieldLabelLocator(),
//                    LocaleWeb.DisputeCharge.ServiceNeverReceived.triedToResolveDetails);
//            verifyElementExist(serviceNeverReceivedTriedToResolve.getFormFieldLocator());
//            verifyAriaLabel(serviceNeverReceivedTriedToResolve.getFormFieldLocator(),
//                    LocaleWeb.DisputeCharge.ServiceNeverReceived.triedToResolveDetailsAC);
//
//            //TODO: Check for french
////            verifyElementText(serviceNeverReceivedTriedToResolve.getFieldInfoLocator(),
////                    LocaleWeb.DisputeCharge.ServiceNeverReceived.triedToResolveDetailsInfo);
//        }
//        else {
//            assertFalse(isElementExists(
//                    serviceNeverReceivedTriedToResolve.getFieldErrorLabelLocator()),
//                    "Tried to resolve error label must not exist.");
//        }
//
//        verifyElementText(serviceNeverReceivedAdditionalInformation.getFieldErrorLabelLocator(),
//                LocaleWeb.DisputeCharge.ServiceNeverReceived.detailsRequiredFieldError);
//        verifyElementText(serviceNeverReceivedExpectedDeliveryDate.getFieldErrorLabelLocator(),
//                LocaleWeb.DisputeCharge.ServiceNeverReceived.expectedDeliveryDateRequiredFieldError);
    }

    /**
     * Verify Double Charged Components
     *
     * @throws Exception
     */
    private void verifyDoubleChargedComponents() throws Exception {

    }

    /**
     * Verify Charged Wrong Amount Components
     *
     * @throws Exception
     */
    private void verifyChargedWrongAmountComponents() throws Exception {

    }

    /**
     * Verify Never Received Refund Components
     *
     * @throws Exception
     */
    private void verifyNeverReceivedRefundComponents() throws Exception {

    }

    /**
     * Verify Did Not Authorize Transaction Components
     *
     * @throws Exception
     */
    private void verifyDidNotAuthorizeTransactionComponents() throws Exception {

    }

    /**
     * Verify Other Reason Components
     *
     * @throws Exception
     */
    private void verifyOtherReasonComponents() throws Exception {

    }

    /**
     * Verify Initial State on Step 1
     *
     * @throws Exception
     */
    private void verifyInitialState() throws Exception {
        if(!disputeChargeTransaction.getIsTransactionPreSelected())
            validateDropdownSelectedText(creditCardUsed.getFormFieldLocator(), LocaleWeb.DisputeCharge.creditCardUsedDefaultValue);

        validateDropdownSelectedText(reasonForDispute.getFormFieldLocator(), LocaleWeb.DisputeCharge.reasonForDisputeDefaultValue);
    }

    /**
     * Verify Confirmation on Step 3
     *
     * @throws Exception
     */
    private void verifyConfirmation() throws Exception {
        verifyDisputeChargeCommonConfirmation();

        switch (disputeChargeTransaction.getDisputeChargeData().getReasonForDispute()) {
            case CancelledCharge:
                verifyCancelledChargeConfirmation();
                break;
            case ServiceNeverReceived:
                verifyServiceNeverReceivedConfirmation();
                break;
            case DoubleCharged:
                verifyDoubleChargedConfirmation();
                break;
            case ChargedWrongAmount:
                verifyChargedWrongAmountConfirmation();
                break;
            case NeverReceivedRefund:
                verifyNeverReceivedRefundConfirmation();
                break;
            case DidNotAuthorizeTransaction:
                verifyDidNotAuthorizeTransactionConfirmation();
                break;
            case OtherReason:
                verifyOtherReasonConfirmation();
                break;
            default:
                throw new Exception("Reason for dispute type is expected to verify confirmation.");
        }
    }

    /**
     * Verify Dispute Charge Common Confirmation
     *
     * @throws Exception
     */
    private void verifyDisputeChargeCommonConfirmation() throws Exception {
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.step3Heading, false);
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.step3SubHeading, false);
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.step3Message, false);
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.step3CreditCardAccount, false);
        takeover.getElementByInnerText(getDisputableTransactionChargedCreditCardLast4Digits(), false);
        takeover.getElementByInnerText(String.format(LocaleWeb.DisputeCharge.step3TransactionDate,
                common.getShortDateFormat(
                        common.getDate(disputeChargeTransaction.getDisputeChargeData().getTransactionDate()))), false);
        takeover.getElementByInnerText(String.format(LocaleWeb.DisputeCharge.step3PostedDate,
                common.getShortDateFormat(
                        common.getDate(disputeChargeTransaction.getDisputeChargeData().getPostedDate()))), false);
        takeover.getElementByInnerText(String.format(LocaleWeb.DisputeCharge.step3TransactionAmount,
                common.getCurrencyFormat(disputeChargeTransaction.getDisputeChargeData().getTransactionAmount())), false);
        takeover.getElementByInnerText(String.format(LocaleWeb.DisputeCharge.step3MerchantName,
                disputeChargeTransaction.getDisputeChargeData().getMerchantName()), false);

        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.step3ContactedMerchant, false);
        if (disputeChargeTransaction.getDisputeChargeData().isContactedToMerchant())
            takeover.getElementByInnerText(LocaleWeb.DisputeCharge.step3ContactedToMerchantYes, false);
        else
            takeover.getElementByInnerText(LocaleWeb.DisputeCharge.step3ContactedToMerchantNo, false);

        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.step3ReasonForDispute, false);
        takeover.getElementByInnerText(disputeChargeTransaction.getDisputeChargeData().getReasonForDisputeDetails(), false);
    }

    /**
     * Verify Cancelled Charge Confirmation on Step 3
     *
     * @throws Exception
     */
    private void verifyCancelledChargeConfirmation() throws Exception {
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.CancelledCharge.step3CancellationDate, false);
        takeover.getElementByInnerText(
                common.getShortDateFormat(
                        common.getDate(disputeChargeTransaction.getDisputeChargeData().getCancelledCharge().getCancellationDate())), false);
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.CancelledCharge.step3CancellationMethod, false);
        takeover.getElementByInnerText(this.cancellationMethodsList.get(disputeChargeTransaction.getDisputeChargeData().getCancelledCharge().getCancellationMethod()), false);

        if (disputeChargeTransaction.getDisputeChargeData().getCancelledCharge().isOtherCancellationMethodUsed()) {
            takeover.getElementByInnerText(LocaleWeb.DisputeCharge.CancelledCharge.step3CancellationMethodDescription, false);
            takeover.getElementByInnerText(disputeChargeTransaction.getDisputeChargeData().getCancelledCharge().getOtherCancellationMethod(), false);
        } else {
            assertFalse(isElementExists(getContainsTextBy(LocaleWeb.DisputeCharge.CancelledCharge.step3CancellationMethodDescription)),
                    "Method description label must not exist on step 3.");
        }

        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.CancelledCharge.step3ProofOfCancellation, false);

        if (disputeChargeTransaction.getDisputeChargeData().getCancelledCharge().isProofOfCancellation()) {
            takeover.getElementByExactText(LocaleWeb.DisputeCharge.step3ContactedToMerchantYes, false);
        } else {
            takeover.getElementByExactText(LocaleWeb.DisputeCharge.step3ContactedToMerchantNo, false);
        }

        if (!StringUtils.isEmpty(disputeChargeTransaction.getDisputeChargeData().getCancelledCharge().getAdditionalInformation())) {
            takeover.getElementByInnerText(LocaleWeb.DisputeCharge.CancelledCharge.step3MoreDetails, false);
            takeover.getElementByInnerText(disputeChargeTransaction.getDisputeChargeData().getCancelledCharge().getAdditionalInformation(), false);
        } else {
            assertFalse(isElementExists(getContainsTextBy(LocaleWeb.DisputeCharge.CancelledCharge.step3MoreDetails)),
                    "Method details label must not exist on step 3.");
        }
    }

    /**
     * Verify Service Never Received Confirmation
     *
     * @throws Exception
     */
    private void verifyServiceNeverReceivedConfirmation() throws Exception {
        if (disputeChargeTransaction.getDisputeChargeData().isContactedToMerchant()) {
            takeover.getElementByInnerText(LocaleWeb.DisputeCharge.ServiceNeverReceived.step3TriedToResolve, false);
            takeover.getElementByInnerText(disputeChargeTransaction.getDisputeChargeData().getServiceNeverReceived().getTriedToResolve(), false);
        } else {
            assertFalse(isElementExists(getContainsTextBy(LocaleWeb.DisputeCharge.ServiceNeverReceived.step3TriedToResolve)),
                    "Method description label must not exist on step 2.");
        }

        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.ServiceNeverReceived.step3ExpectedDeliveryDate, false);
        takeover.getElementByInnerText(
                common.getShortDateFormat(
                        common.getDate(disputeChargeTransaction.getDisputeChargeData().getServiceNeverReceived().getExpectedDeliveryDate())), false);
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.ServiceNeverReceived.step3Details, false);
        takeover.getElementByInnerText(disputeChargeTransaction.getDisputeChargeData().getServiceNeverReceived().getAdditionalInformation(), false);
    }

    /**
     * Verify Double Charged Confirmation
     *
     * @throws Exception
     */
    private void verifyDoubleChargedConfirmation() throws Exception {
        if(disputeChargeTransaction.getDisputeChargeData().getDoubleCharged().getPaymentMethod() == DisputeChargeTransaction.PaymentMethod.BMOCreditCard)
        {
            takeover.getElementByInnerText(LocaleWeb.DisputeCharge.DoubleCharged.step3PaymentMethod, false);
            takeover.getElementByInnerText(
                    this.paymentMethodsList.get(
                            disputeChargeTransaction.getDisputeChargeData().getDoubleCharged().getPaymentMethod()), false);
            takeover.getElementByInnerText(LocaleWeb.DisputeCharge.DoubleCharged.step3CreditCardReceipt, false);
            takeover.getElementByExactText(LocaleWeb.DisputeCharge.DoubleCharged.cashHaveReceiptYes, false);

            if (!StringUtils.isEmpty(disputeChargeTransaction.getDisputeChargeData().getDoubleCharged().getAdditionalInformation())) {
                takeover.getElementByInnerText(LocaleWeb.DisputeCharge.DoubleCharged.step3MoreDetails, false);
                takeover.getElementByInnerText(disputeChargeTransaction.getDisputeChargeData().getDoubleCharged().getAdditionalInformation(), false);
            } else {
                assertFalse(isElementExists(getContainsTextBy(LocaleWeb.DisputeCharge.DoubleCharged.step3MoreDetails)),
                        "Method details label must not exist on step 3.");
            }
        }
        else
        {
            if (disputeChargeTransaction.getDisputeChargeData().getDoubleCharged().getHaveProof()) {
                takeover.getElementByInnerText(LocaleWeb.DisputeCharge.DoubleCharged.step3PaymentMethod, false);
                takeover.getElementByInnerText(
                        this.paymentMethodsList.get(
                                disputeChargeTransaction.getDisputeChargeData().getDoubleCharged().getPaymentMethod()), false);

                switch (disputeChargeTransaction.getDisputeChargeData().getDoubleCharged().getPaymentMethod()) {
                    case DebitCard:
                        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.DoubleCharged.step3DebitCardStatement, false);
                        break;
                    case Cash:
                        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.DoubleCharged.step3CashReceipt, false);
                        break;
                    case AnotherCreditCard:
                        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.DoubleCharged.step3CreditCardReceipt, false);
                        break;
                    default:
                        fail("Payment method must be provided.");
                        break;
                }

                takeover.getElementByExactText(LocaleWeb.DisputeCharge.DoubleCharged.cashHaveReceiptYes, false);

                if (!StringUtils.isEmpty(disputeChargeTransaction.getDisputeChargeData().getDoubleCharged().getAdditionalInformation())) {
                    takeover.getElementByInnerText(LocaleWeb.DisputeCharge.DoubleCharged.step3MoreDetails, false);
                    takeover.getElementByInnerText(disputeChargeTransaction.getDisputeChargeData().getDoubleCharged().getAdditionalInformation(), false);
                } else {
                    assertFalse(isElementExists(getContainsTextBy(LocaleWeb.DisputeCharge.DoubleCharged.step3MoreDetails)),
                            "Method details label must not exist on step 3.");
                }

            } else {
                fail("Can't navigate to step 3 without proof.");
            }
        }
    }

    /**
     * Verify Charged Wrong Amount Confirmation
     *
     * @throws Exception
     */
    private void verifyChargedWrongAmountConfirmation() throws Exception {
        if (disputeChargeTransaction.getDisputeChargeData().getChargedWrongAmount().getHaveReceipt()) {
            takeover.getElementByInnerText(LocaleWeb.DisputeCharge.ChargedWrongAmount.step3ProofOfPurchase, false);
            takeover.getElementByExactText(LocaleWeb.DisputeCharge.ChargedWrongAmount.haveReceiptYes, false);
            takeover.getElementByInnerText(LocaleWeb.DisputeCharge.ChargedWrongAmount.step3TransactionAmount, false);
            takeover.getElementByInnerText(
                    common.getCurrencyFormat(disputeChargeTransaction.getDisputeChargeData().getChargedWrongAmount().getTransactionAmount()), false);

            if (!StringUtils.isEmpty(disputeChargeTransaction.getDisputeChargeData().getChargedWrongAmount().getAdditionalInformation())) {
                takeover.getElementByExactText(LocaleWeb.DisputeCharge.ChargedWrongAmount.step3MoreDetails, false);
                takeover.getElementByInnerText(disputeChargeTransaction.getDisputeChargeData().getChargedWrongAmount().getAdditionalInformation(), false);
            } else {
                assertFalse(isElementExists(getContainsTextBy(LocaleWeb.DisputeCharge.ChargedWrongAmount.step3MoreDetails)),
                        "Method details label must not exist on step 3.");
            }
        } else {
            fail("Can't navigate to step 3 without receipt.");
        }
    }

    /**
     * Verify Never Received Refund Confirmation
     *
     * @throws Exception
     */
    private void verifyNeverReceivedRefundConfirmation() throws Exception {
        if (disputeChargeTransaction.getDisputeChargeData().getNeverReceivedRefund().getHaveProof()) {
            takeover.getElementByInnerText(LocaleWeb.DisputeCharge.NeverReceivedRefund.step3ProofOfRefund, false);
            takeover.getElementByExactText(LocaleWeb.DisputeCharge.NeverReceivedRefund.haveProofYes, false);

            if (!StringUtils.isEmpty(disputeChargeTransaction.getDisputeChargeData().getNeverReceivedRefund().getAdditionalInformation())) {
                takeover.getElementByExactText(LocaleWeb.DisputeCharge.NeverReceivedRefund.step3MoreDetails, false);
                takeover.getElementByInnerText(disputeChargeTransaction.getDisputeChargeData().getNeverReceivedRefund().getAdditionalInformation(), false);
            } else {
                assertFalse(isElementExists(getContainsTextBy(LocaleWeb.DisputeCharge.NeverReceivedRefund.step3MoreDetails)),
                        "Method details label must not exist on step 3.");
            }
        } else {
            fail("Can't navigate to step 3 without proof.");
        }
    }

    /**
     * Verify Did Not Authorize Transaction Confirmation
     *
     * @throws Exception
     */
    private void verifyDidNotAuthorizeTransactionConfirmation() throws Exception {
        if (!disputeChargeTransaction.getDisputeChargeData().isContactedToMerchant()) {
            takeover.getElementByInnerText(
                    LocaleWeb.DisputeCharge.DidNotAuthorizeTransaction.step3CancelledCreditCard, false);

            if (disputeChargeTransaction.getDisputeChargeData().getDidNotAuthorizeTransaction().isAlreadyCancelledCreditCard()) {
                takeover.getElementByExactText(
                        LocaleWeb.DisputeCharge.DidNotAuthorizeTransaction.cancelledCreditCardYes, false);
            } else {
                takeover.getElementByExactText(
                        LocaleWeb.DisputeCharge.DidNotAuthorizeTransaction.cancelledCreditCardNo, false);
            }
        }

        if (!StringUtils.isEmpty(disputeChargeTransaction.getDisputeChargeData().getDidNotAuthorizeTransaction().getAdditionalInformation())) {
            takeover.getElementByExactText(LocaleWeb.DisputeCharge.DidNotAuthorizeTransaction.step3MoreDetails, false);
            takeover.getElementByInnerText(disputeChargeTransaction.getDisputeChargeData().getDidNotAuthorizeTransaction().getAdditionalInformation(), false);
        } else {
            assertFalse(isElementExists(getContainsTextBy(LocaleWeb.DisputeCharge.DidNotAuthorizeTransaction.step3MoreDetails)),
                    "Method details label must not exist on step 3.");
        }
    }

    /**
     * Verify Other Reason Confirmation
     *
     * @throws Exception
     */
    private void verifyOtherReasonConfirmation() throws Exception {
        if (disputeChargeTransaction.getDisputeChargeData().isContactedToMerchant()) {
            takeover.getElementByInnerText(LocaleWeb.DisputeCharge.OtherReason.step3ActionsTaken, false);
            takeover.getElementByInnerText(disputeChargeTransaction.getDisputeChargeData().getOtherReason().getActionsTaken(), false);
        } else {
            assertFalse(isElementExists(getContainsTextBy(LocaleWeb.DisputeCharge.OtherReason.step3ActionsTaken)),
                    "Actions taken label must not exist on step 2.");
        }

        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.OtherReason.step3MoreDetails, false);
        takeover.getElementByInnerText(disputeChargeTransaction.getDisputeChargeData().getOtherReason().getAdditionalInformation(), false);

        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.OtherReason.step3ResolutionDate, false);
        takeover.getElementByInnerText(
                common.getShortDateFormat(
                        common.getDate(disputeChargeTransaction.getDisputeChargeData().getOtherReason().getResolutionDate())), false);
    }

    /**
     * Verify Details on Step 2
     *
     * @throws Exception
     */
    private void verifyDetails() throws Exception {
        verifyDisputeChargeCommonDetails();

        switch (disputeChargeTransaction.getDisputeChargeData().getReasonForDispute()) {
            case CancelledCharge:
                verifyCancelledChargeDetails();
                break;
            case ServiceNeverReceived:
                verifyServiceNeverReceivedDetails();
                break;
            case DoubleCharged:
                verifyDoubleChargedDetails();
                break;
            case ChargedWrongAmount:
                verifyChargedWrongAmountDetails();
                break;
            case NeverReceivedRefund:
                verifyNeverReceivedRefundDetails();
                break;
            case DidNotAuthorizeTransaction:
                verifyDidNotAuthorizeTransactionDetails();
                break;
            case OtherReason:
                verifyOtherReasonDetails();
                break;
            default:
                throw new Exception("Reason for dispute type is expected to verify details.");
        }
    }

    /**
     * Verify Dispute Charge Common Details on Step 2
     *
     * @throws Exception
     */
    private void verifyDisputeChargeCommonDetails() throws Exception {
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.step2CreditCardAccount, false);
        takeover.getElementByInnerText(getDisputableTransactionChargedCreditCardLast4Digits(), false);
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.step2TransactionDate, false);
        takeover.getElementByInnerText(
                common.getShortDateFormat(
                        common.getDate(disputeChargeTransaction.getDisputeChargeData().getTransactionDate())), false);
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.step2PostedDate, false);
        takeover.getElementByInnerText(
                common.getShortDateFormat(
                        common.getDate(disputeChargeTransaction.getDisputeChargeData().getPostedDate())), false);
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.step2TransactionAmount, false);
        takeover.getElementByInnerText(common.getCurrencyFormat(disputeChargeTransaction.getDisputeChargeData().getTransactionAmount()), false);
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.step2MerchantName, false);
        takeover.getElementByInnerText(disputeChargeTransaction.getDisputeChargeData().getMerchantName(), false);
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.step2ContactedMerchant, false);
        if (disputeChargeTransaction.getDisputeChargeData().isContactedToMerchant())
            takeover.getElementByInnerText(LocaleWeb.DisputeCharge.step2ContactedToMerchantYes, false);
        else
            takeover.getElementByInnerText(LocaleWeb.DisputeCharge.step2ContactedToMerchantNo, false);
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.step2ReasonForDispute, false);
        takeover.getElementByInnerText(disputeChargeTransaction.getDisputeChargeData().getReasonForDisputeDetails(), false);
    }

    /**
     * Verify Cancelled Charge Details on Step 2
     *
     * @throws Exception
     */
    private void verifyCancelledChargeDetails() throws Exception {
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.CancelledCharge.step2CancellationDate, false);
        takeover.getElementByInnerText(
                common.getShortDateFormat(
                        common.getDate(disputeChargeTransaction.getDisputeChargeData().getCancelledCharge().getCancellationDate())), false);
        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.CancelledCharge.step2CancellationMethod, false);
        takeover.getElementByInnerText(
                this.cancellationMethodsList.get(
                        disputeChargeTransaction.getDisputeChargeData().getCancelledCharge().getCancellationMethod()), false);

        if (disputeChargeTransaction.getDisputeChargeData().getCancelledCharge().isOtherCancellationMethodUsed()) {
            takeover.getElementByInnerText(LocaleWeb.DisputeCharge.CancelledCharge.step2CancellationMethodDescription, false);
            takeover.getElementByInnerText(disputeChargeTransaction.getDisputeChargeData().getCancelledCharge().getOtherCancellationMethod(), false);
        } else {
            assertFalse(isElementExists(getContainsTextBy(LocaleWeb.DisputeCharge.CancelledCharge.step2CancellationMethodDescription)),
                    "Method description label must not exist on step 2.");
        }

        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.CancelledCharge.step2ProofOfCancellation, false);

        if (disputeChargeTransaction.getDisputeChargeData().getCancelledCharge().isProofOfCancellation()) {
            takeover.getElementByExactText(LocaleWeb.DisputeCharge.step2ContactedToMerchantYes, false);
        } else {
            takeover.getElementByExactText(LocaleWeb.DisputeCharge.step2ContactedToMerchantNo, false);
        }

        if (!StringUtils.isEmpty(disputeChargeTransaction.getDisputeChargeData().getCancelledCharge().getAdditionalInformation())) {
            takeover.getElementByInnerText(LocaleWeb.DisputeCharge.CancelledCharge.step2MoreDetails, false);
            takeover.getElementByInnerText(disputeChargeTransaction.getDisputeChargeData().getCancelledCharge().getAdditionalInformation(), false);
        } else {
            assertFalse(isElementExists(getContainsTextBy(LocaleWeb.DisputeCharge.CancelledCharge.step2MoreDetails)),
                    "Method details label must not exist on step 2.");
        }
    }

    /**
     * Verify Service Never Received Details on Step 2
     *
     * @throws Exception
     */
    private void verifyServiceNeverReceivedDetails() throws Exception {
        if (disputeChargeTransaction.getDisputeChargeData().isContactedToMerchant()) {
            takeover.getElementByInnerText(LocaleWeb.DisputeCharge.ServiceNeverReceived.step2TriedToResolve, false);
            takeover.getElementByInnerText(disputeChargeTransaction.getDisputeChargeData().getServiceNeverReceived().getTriedToResolve(), false);
        } else {
            assertFalse(isElementExists(getContainsTextBy(LocaleWeb.DisputeCharge.ServiceNeverReceived.step2TriedToResolve)),
                    "Method description label must not exist on step 2.");
        }

        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.ServiceNeverReceived.step2ExpectedDeliveryDate, false);
        takeover.getElementByInnerText(
                common.getShortDateFormat(
                        common.getDate(disputeChargeTransaction.getDisputeChargeData().getServiceNeverReceived().getExpectedDeliveryDate())), false);

        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.ServiceNeverReceived.step2Details, false);
        takeover.getElementByInnerText(disputeChargeTransaction.getDisputeChargeData().getServiceNeverReceived().getAdditionalInformation(), false);
    }

    /**
     * Verify Double Charged Details on Step 2
     *
     * @throws Exception
     */
    private void verifyDoubleChargedDetails() throws Exception {
        if(disputeChargeTransaction.getDisputeChargeData().getDoubleCharged().getPaymentMethod() == DisputeChargeTransaction.PaymentMethod.BMOCreditCard)
        {
            takeover.getElementByInnerText(LocaleWeb.DisputeCharge.DoubleCharged.step2PaymentMethod, false);
            takeover.getElementByInnerText(
                    this.paymentMethodsList.get(
                            disputeChargeTransaction.getDisputeChargeData().getDoubleCharged().getPaymentMethod()), false);
            takeover.getElementByInnerText(LocaleWeb.DisputeCharge.DoubleCharged.step2CreditCardReceipt, false);
            takeover.getElementByExactText(LocaleWeb.DisputeCharge.DoubleCharged.cashHaveReceiptYes, false);

            if (!StringUtils.isEmpty(disputeChargeTransaction.getDisputeChargeData().getDoubleCharged().getAdditionalInformation())) {
                takeover.getElementByInnerText(LocaleWeb.DisputeCharge.DoubleCharged.step2MoreDetails, false);
                takeover.getElementByInnerText(disputeChargeTransaction.getDisputeChargeData().getDoubleCharged().getAdditionalInformation(), false);
            } else {
                assertFalse(isElementExists(getContainsTextBy(LocaleWeb.DisputeCharge.DoubleCharged.step2MoreDetails)),
                        "Method details label must not exist on step 2.");
            }
        }
        else
        {
            if (disputeChargeTransaction.getDisputeChargeData().getDoubleCharged().getHaveProof()) {
                takeover.getElementByInnerText(LocaleWeb.DisputeCharge.DoubleCharged.step2PaymentMethod, false);
                takeover.getElementByInnerText(
                        this.paymentMethodsList.get(
                                disputeChargeTransaction.getDisputeChargeData().getDoubleCharged().getPaymentMethod()), false);

                switch (disputeChargeTransaction.getDisputeChargeData().getDoubleCharged().getPaymentMethod()) {
                    case DebitCard:
                        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.DoubleCharged.step2DebitCardStatement, false);
                        break;
                    case Cash:
                        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.DoubleCharged.step2CashReceipt, false);
                        break;
                    case AnotherCreditCard:
                        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.DoubleCharged.step2CreditCardReceipt, false);
                        break;
                    default:
                        fail("Payment method must be provided.");
                        break;
                }

                takeover.getElementByExactText(LocaleWeb.DisputeCharge.DoubleCharged.cashHaveReceiptYes, false);

                if (!StringUtils.isEmpty(disputeChargeTransaction.getDisputeChargeData().getDoubleCharged().getAdditionalInformation())) {
                    takeover.getElementByInnerText(LocaleWeb.DisputeCharge.DoubleCharged.step2MoreDetails, false);
                    takeover.getElementByInnerText(disputeChargeTransaction.getDisputeChargeData().getDoubleCharged().getAdditionalInformation(), false);
                } else {
                    assertFalse(isElementExists(getContainsTextBy(LocaleWeb.DisputeCharge.DoubleCharged.step2MoreDetails)),
                            "Method details label must not exist on step 2.");
                }

            } else {
                fail("Can't navigate to step 2 without proof.");
            }
        }
    }

    /**
     * Verify Charged Wrong Amount Details on Step 2
     *
     * @throws Exception
     */
    private void verifyChargedWrongAmountDetails() throws Exception {
        if (disputeChargeTransaction.getDisputeChargeData().getChargedWrongAmount().getHaveReceipt()) {
            takeover.getElementByExactText(LocaleWeb.DisputeCharge.ChargedWrongAmount.step2ProofOfPurchase, false);
            takeover.getElementByExactText(LocaleWeb.DisputeCharge.ChargedWrongAmount.haveReceiptYes, false);
            takeover.getElementByExactText(LocaleWeb.DisputeCharge.ChargedWrongAmount.step2TransactionAmount, false);
            takeover.getElementByInnerText(
                    common.getCurrencyFormat(disputeChargeTransaction.getDisputeChargeData().getChargedWrongAmount().getTransactionAmount()), false);

            if (!StringUtils.isEmpty(disputeChargeTransaction.getDisputeChargeData().getChargedWrongAmount().getAdditionalInformation())) {
                takeover.getElementByExactText(LocaleWeb.DisputeCharge.ChargedWrongAmount.step2MoreDetails, false);
                takeover.getElementByInnerText(disputeChargeTransaction.getDisputeChargeData().getChargedWrongAmount().getAdditionalInformation(), false);
            } else {
                assertFalse(isElementExists(getContainsTextBy(LocaleWeb.DisputeCharge.ChargedWrongAmount.step2MoreDetails)),
                        "Method details label must not exist on step 2.");
            }
        } else {
            fail("Can't navigate to step 2 without receipt.");
        }
    }

    /**
     * Verify Never Received Refund Details on Step 2
     *
     * @throws Exception
     */
    private void verifyNeverReceivedRefundDetails() throws Exception {
        if (disputeChargeTransaction.getDisputeChargeData().getNeverReceivedRefund().getHaveProof()) {
            takeover.getElementByExactText(LocaleWeb.DisputeCharge.NeverReceivedRefund.step2ProofOfRefund, false);
            takeover.getElementByExactText(LocaleWeb.DisputeCharge.NeverReceivedRefund.haveProofYes, false);

            if (!StringUtils.isEmpty(disputeChargeTransaction.getDisputeChargeData().getNeverReceivedRefund().getAdditionalInformation())) {
                takeover.getElementByExactText(LocaleWeb.DisputeCharge.NeverReceivedRefund.step2MoreDetails, false);
                takeover.getElementByInnerText(disputeChargeTransaction.getDisputeChargeData().getNeverReceivedRefund().getAdditionalInformation(), false);
            } else {
                assertFalse(isElementExists(getContainsTextBy(LocaleWeb.DisputeCharge.NeverReceivedRefund.step2MoreDetails)),
                        "Method details label must not exist on step 2.");
            }
        } else {
            fail("Can't navigate to step 2 without proof.");
        }
    }

    /**
     * Verify Did Not Authorize Transaction Details on Step 2
     *
     * @throws Exception
     */
    private void verifyDidNotAuthorizeTransactionDetails() throws Exception {
        if (!disputeChargeTransaction.getDisputeChargeData().isContactedToMerchant()) {
            takeover.getElementByExactText(
                    LocaleWeb.DisputeCharge.DidNotAuthorizeTransaction.step2CancelledCreditCard, false);

            if (disputeChargeTransaction.getDisputeChargeData().getDidNotAuthorizeTransaction().isAlreadyCancelledCreditCard()) {
                takeover.getElementByExactText(
                        LocaleWeb.DisputeCharge.DidNotAuthorizeTransaction.cancelledCreditCardYes, false);
            } else {
                takeover.getElementByExactText(
                        LocaleWeb.DisputeCharge.DidNotAuthorizeTransaction.cancelledCreditCardNo, false);
            }
        }

        if (!StringUtils.isEmpty(disputeChargeTransaction.getDisputeChargeData().getDidNotAuthorizeTransaction().getAdditionalInformation())) {
            takeover.getElementByExactText(LocaleWeb.DisputeCharge.DidNotAuthorizeTransaction.step2MoreDetails, false);
            takeover.getElementByInnerText(disputeChargeTransaction.getDisputeChargeData().getDidNotAuthorizeTransaction().getAdditionalInformation(), false);
        } else {
            assertFalse(isElementExists(getContainsTextBy(LocaleWeb.DisputeCharge.DidNotAuthorizeTransaction.step2MoreDetails)),
                    "Method details label must not exist on step 2.");
        }
    }

    /**
     * Verify Other Reason Details on Step 2
     *
     * @throws Exception
     */
    private void verifyOtherReasonDetails() throws Exception {
        if (disputeChargeTransaction.getDisputeChargeData().isContactedToMerchant()) {
            takeover.getElementByExactText(LocaleWeb.DisputeCharge.OtherReason.step2ActionsTaken, false);
            takeover.getElementByInnerText(disputeChargeTransaction.getDisputeChargeData().getOtherReason().getActionsTaken(), false);
        } else {
            assertFalse(isElementExists(getContainsTextBy(LocaleWeb.DisputeCharge.OtherReason.step2ActionsTaken)),
                    "Actions taken label must not exist on step 2.");
        }

        takeover.getElementByExactText(LocaleWeb.DisputeCharge.OtherReason.step2MoreDetails, false);
        takeover.getElementByInnerText(disputeChargeTransaction.getDisputeChargeData().getOtherReason().getAdditionalInformation(), false);

        takeover.getElementByInnerText(LocaleWeb.DisputeCharge.OtherReason.step2ResolutionDate, false);
        takeover.getElementByInnerText(
                common.getShortDateFormat(
                        common.getDate(disputeChargeTransaction.getDisputeChargeData().getOtherReason().getResolutionDate())), false);
    }

    /**
     *
     * Initiate The Data Transfer Object Based On Option Selected
     *
     * @param reasonForDispute
     * @throws Exception
     */
    private void initiateData(String reasonForDispute) throws Exception {

        // Assign new instance before proceeding to the dispute options
        initiateDisputeChargeBase(reasonForDispute);

        switch (disputeChargeTransaction.getDisputeChargeData().getReasonForDispute()) {
            case CancelledCharge:
                initiateCancelledCharge(getRandomTrueOrFalse());
                break;
            case ServiceNeverReceived:
                initiateServiceNeverReceived();
                break;
            case DoubleCharged:
                initiateDoubleCharged(true);
                break;
            case ChargedWrongAmount:
                initiateChargedWrongAmount(true);
                break;
            case NeverReceivedRefund:
                initiateNeverReceivedRefund(true);
                break;
            case DidNotAuthorizeTransaction:
                initiateDidNotAuthorizeTransaction(getRandomTrueOrFalse());
                break;
            case OtherReason:
                initiateOtherReason();
                break;
            default:
                throw new Exception("Reason for dispute type is expected.");
        }
    }

    /**
     *
     * Initiate The Data Transfer Object Based On Option Selected
     *
     * @param reasonForDispute
     * @throws Exception
     */
    private void initiateDataWithProof(String reasonForDispute, boolean withProof) throws Exception {

        // Assign new instance before proceeding to the dispute options
        initiateDisputeChargeBase(reasonForDispute);

        switch (disputeChargeTransaction.getDisputeChargeData().getReasonForDispute()) {
            case CancelledCharge:
                initiateCancelledCharge(withProof);
                break;
            case ServiceNeverReceived:
                initiateServiceNeverReceived();
                break;
            case DoubleCharged:
                initiateDoubleCharged(withProof);
                break;
            case ChargedWrongAmount:
                initiateChargedWrongAmount(withProof);
                break;
            case NeverReceivedRefund:
                initiateNeverReceivedRefund(withProof);
                break;
            case DidNotAuthorizeTransaction:
                initiateDidNotAuthorizeTransaction(withProof);
                break;
            case OtherReason:
                initiateOtherReason();
                break;
            default:
                throw new Exception("Reason for dispute type is expected.");
        }
    }

    /**
     * Initiate Dispute Charge Base
     * @param reasonForDispute
     * @throws Exception
     */
    private void initiateDisputeChargeBase(String reasonForDispute) throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        disputeChargeTransaction.setDisputeChargeData(new DisputeChargeTransaction.DisputeChargeData(reasonForDispute));

        // Set the Reason For Dispute String Value
        disputeChargeTransaction.getDisputeChargeData().setReasonForDisputeDetails(reasonForDisputeList.get(disputeChargeTransaction.getDisputeChargeData().getReasonForDispute()));
        disputeChargeTransaction.getDisputeChargeData().setContactedToMerchant(getRandomTrueOrFalse());

        if(disputeChargeTransaction.getIsTransactionPreSelected())
        {
            disputeChargeTransaction.getDisputeChargeData().setCreditCardUsed(disputeChargeTransaction.getTransactionDetails().getCreditCardCharged());
            disputeChargeTransaction.getDisputeChargeData().setTransactionDate(disputeChargeTransaction.getTransactionDetails().getDate());
            disputeChargeTransaction.getDisputeChargeData().setPostedDate(disputeChargeTransaction.getTransactionDetails().getPostedDate());
            disputeChargeTransaction.getDisputeChargeData().setTransactionAmount(disputeChargeTransaction.getTransactionDetails().getAmount());
            disputeChargeTransaction.getDisputeChargeData().setMerchantName(disputeChargeTransaction.getTransactionDetails().getMerchantName());
        }
        else {
            Calendar calendar = Calendar.getInstance();
            //TODO: Cross check date again
            calendar.add(calendar.YEAR, validNoOfYearsToAdd);

            int creditCardSelectableListSize = getDorpdownOptions(creditCardUsed.getFormFieldLocator()).size() - 1;
            int indexToSelect = getRandomNumber(1, creditCardSelectableListSize);

            disputeChargeTransaction.getDisputeChargeData().setCreditCardUsedIndex(indexToSelect);
            // If true select other card
            if (indexToSelect == creditCardSelectableListSize) {
                disputeChargeTransaction.getDisputeChargeData().setOtherCreditCardUsed(true);
                disputeChargeTransaction.getDisputeChargeData().setCreditCardUsed("1234567890123456");
            } else {
                disputeChargeTransaction.getDisputeChargeData().setOtherCreditCardUsed(false);
                disputeChargeTransaction.getDisputeChargeData().setCreditCardUsed(getDorpdownOptions(creditCardUsed.getFormFieldLocator()).get(indexToSelect).getText());
            }

            disputeChargeTransaction.getDisputeChargeData().setTransactionDate(common.getLocalDate(calendar.getTime()));
            disputeChargeTransaction.getDisputeChargeData().setPostedDate(common.getLocalDate(calendar.getTime()));
            disputeChargeTransaction.getDisputeChargeData().setTransactionAmount(new BigDecimal(String.format("%s.%s", getRandomNumber(111111, 999999), getRandomNumber(11, 99))));
            disputeChargeTransaction.getDisputeChargeData().setMerchantName(String.format("M%s %s", getRandomNumber(1, 10), disputeChargeTransaction.getDisputeChargeData().getReasonForDispute().toString()));
        }
    }

    /**
     * Initiate Cancelled Charge
     *
     * @throws Exception
     */
    private void initiateCancelledCharge(boolean withProof) throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);

        int indexToSelect = getRandomNumber(1, 4);
        Calendar calendar = Calendar.getInstance();
        //TODO: Cross check date again
        calendar.add(calendar.YEAR, validNoOfYearsToAdd);
        calendar.add(calendar.DATE, validNoOfDaysToAddCancelledCharge);

        DisputeChargeTransaction.CancelledCharge cancelledCharge = new DisputeChargeTransaction.CancelledCharge();
        cancelledCharge.setCancellationDate(common.getLocalDate(calendar.getTime()));
        cancelledCharge.setProofOfCancellation(withProof);
        cancelledCharge.setAdditionalInformation((AutomationData.getFakeData()).lorem().fixedString(getRandomNumber(100, 200)));
        cancelledCharge.setCancellationMethodIndex(indexToSelect);

        switch (indexToSelect) {
            case 1:
                cancelledCharge.setCancellationMethod(DisputeChargeTransaction.CancellationMethod.Email);
                break;
            case 2:
                cancelledCharge.setCancellationMethod(DisputeChargeTransaction.CancellationMethod.Online);
                break;
            case 3:
                cancelledCharge.setCancellationMethod(DisputeChargeTransaction.CancellationMethod.Phone);
                break;
            case 4:
                cancelledCharge.setCancellationMethod(DisputeChargeTransaction.CancellationMethod.Other);
                break;
            case 0:
            default:
                cancelledCharge.setCancellationMethod(DisputeChargeTransaction.CancellationMethod.None);
                break;
        }

        if (indexToSelect == 4) {
            cancelledCharge.setOtherCancellationMethodUsed(true);
            cancelledCharge.setOtherCancellationMethod("Other Cancellation Method");
        } else {
            cancelledCharge.setOtherCancellationMethodUsed(false);
            cancelledCharge.setOtherCancellationMethod(null);
        }

        disputeChargeTransaction.getDisputeChargeData().setCancelledCharge(cancelledCharge);
    }

    /**
     * Initiate Service Never Received
     *
     * @throws Exception
     */
    private void initiateServiceNeverReceived() throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);

        Calendar calendar = Calendar.getInstance();
        //TODO: Cross check date again
        calendar.add(calendar.YEAR, validNoOfYearsToAdd);
        calendar.add(calendar.DATE, validNoOfDaysToAdd);

        DisputeChargeTransaction.ServiceNeverReceived serviceNeverReceived = new DisputeChargeTransaction.ServiceNeverReceived();
        serviceNeverReceived.setExpectedDeliveryDate(common.getLocalDate(calendar.getTime()));
        serviceNeverReceived.setAdditionalInformation((AutomationData.getFakeData()).lorem().fixedString(getRandomNumber(100, 200)));

        if (disputeChargeTransaction.getDisputeChargeData().isContactedToMerchant())
            serviceNeverReceived.setTriedToResolve((AutomationData.getFakeData()).lorem().fixedString(getRandomNumber(100, 200)));

        disputeChargeTransaction.getDisputeChargeData().setServiceNeverReceived(serviceNeverReceived);
    }

    /**
     * Initiate Double Charged
     *
     * @param withProof
     * @throws Exception
     */
    private void initiateDoubleCharged(boolean withProof) throws Exception {
        int indexToSelect = getRandomNumber(1, 4);

        // User can proceed with no proof as well whn its BMO card only but we restrict in code just to validate different negative scenarios
        if(!withProof)
            indexToSelect = getRandomNumber(2, 4);

        DisputeChargeTransaction.PaymentMethod paymentMethod;

        switch (indexToSelect) {
            case 1:
                paymentMethod = DisputeChargeTransaction.PaymentMethod.BMOCreditCard;
                break;
            case 2:
                paymentMethod = DisputeChargeTransaction.PaymentMethod.AnotherCreditCard;
                break;
            case 3:
                paymentMethod = DisputeChargeTransaction.PaymentMethod.DebitCard;
                break;
            case 4:
                paymentMethod = DisputeChargeTransaction.PaymentMethod.Cash;
                break;
            case 0:
            default:
                paymentMethod = DisputeChargeTransaction.PaymentMethod.None;
                break;
        }

        DisputeChargeTransaction.DoubleCharged doubleCharged = new DisputeChargeTransaction.DoubleCharged(paymentMethod);
        doubleCharged.setPaymentMethodIndex(indexToSelect);
        doubleCharged.setHaveProof(withProof);
        if (getRandomTrueOrFalse())
            doubleCharged.setAdditionalInformation((AutomationData.getFakeData()).lorem().fixedString(getRandomNumber(100, 200)));

        disputeChargeTransaction.getDisputeChargeData().setDoubleCharged(doubleCharged);
    }

    /**
     * Initiate Charged Wrong Amount
     *
     * @param withProof
     * @throws Exception
     */
    private void initiateChargedWrongAmount(boolean withProof) throws Exception {
        DisputeChargeTransaction.ChargedWrongAmount chargedWrongAmount = new DisputeChargeTransaction.ChargedWrongAmount();
        chargedWrongAmount.setHaveReceipt(withProof);
        chargedWrongAmount.setTransactionAmount(new BigDecimal("999999.99"));

        if (getRandomTrueOrFalse())
            chargedWrongAmount.setAdditionalInformation((AutomationData.getFakeData()).lorem().fixedString(getRandomNumber(100, 200)));

        disputeChargeTransaction.getDisputeChargeData().setChargedWrongAmount(chargedWrongAmount);
    }

    /**
     * Initiate Never Received Refund
     *
     * @param withProof
     * @throws Exception
     */
    private void initiateNeverReceivedRefund(boolean withProof) throws Exception {
        DisputeChargeTransaction.NeverReceivedRefund neverReceivedRefund = new DisputeChargeTransaction.NeverReceivedRefund();
        neverReceivedRefund.setHaveProof(withProof);

        if (getRandomTrueOrFalse())
            neverReceivedRefund.setAdditionalInformation((AutomationData.getFakeData()).lorem().fixedString(getRandomNumber(100, 200)));

        disputeChargeTransaction.getDisputeChargeData().setNeverReceivedRefund(neverReceivedRefund);
    }

    /**
     * Initiate Did Not Authorize Transaction
     *
     * @throws Exception
     */
    private void initiateDidNotAuthorizeTransaction(boolean cancelledCreditCard) throws Exception {
        DisputeChargeTransaction.DidNotAuthorizeTransaction didNotAuthorizeTransaction = new DisputeChargeTransaction.DidNotAuthorizeTransaction();

        if (!disputeChargeTransaction.getDisputeChargeData().isContactedToMerchant())
            didNotAuthorizeTransaction.setAlreadyCancelledCreditCard(getRandomTrueOrFalse());

        if (getRandomTrueOrFalse())
            didNotAuthorizeTransaction.setAdditionalInformation((AutomationData.getFakeData()).lorem().fixedString(getRandomNumber(100, 200)));

        disputeChargeTransaction.getDisputeChargeData().setDidNotAuthorizeTransaction(didNotAuthorizeTransaction);
    }

    /**
     * Initiate Other Reason
     *
     * @throws Exception
     */
    private void initiateOtherReason() throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);

        Calendar calendar = Calendar.getInstance();
        //TODO: Cross check date again
        calendar.add(calendar.YEAR, validNoOfYearsToAdd);
        calendar.add(calendar.DATE, validNoOfDaysToAdd);

        DisputeChargeTransaction.OtherReason otherReason = new DisputeChargeTransaction.OtherReason();

        if (disputeChargeTransaction.getDisputeChargeData().isContactedToMerchant())
            otherReason.setActionsTaken((AutomationData.getFakeData()).lorem().fixedString(getRandomNumber(100, 200)));

        otherReason.setResolutionDate(common.getLocalDate(calendar.getTime()));
        otherReason.setAdditionalInformation((AutomationData.getFakeData()).lorem().fixedString(getRandomNumber(100, 200)));

        disputeChargeTransaction.getDisputeChargeData().setOtherReason(otherReason);
    }

    /**
     * Select Form Options
     *
     * @throws Exception
     */
    private void selectFormOptions() throws Exception {
        if (!disputeChargeTransaction.getIsTransactionPreSelected())
            selectDate(transactionDate.getFormFieldLocator(),
                    transactionDate.getFormFieldInteractiveElementLocator(),
                    disputeChargeTransaction.getDisputeChargeData().getTransactionDate());

        if (disputeChargeTransaction.getDisputeChargeData().isContactedToMerchant())
            common.scrollAndClickElement(findElementByIndex(contactedToMerchant.getFormFieldInteractiveElementLocator(), 0));
        else
            common.scrollAndClickElement(findElementByIndex(contactedToMerchant.getFormFieldInteractiveElementLocator(), 1));

        selectDropdownByVisibleText(reasonForDispute.getFormFieldLocator(),
                disputeChargeTransaction.getDisputeChargeData().getReasonForDisputeDetails(),
                true);
    }

    /**
     * Fill Data To Form On Step 1 Based On Option Selected
     *
     * @throws Exception
     */
    private void fillData() throws Exception {
        fillDisputeChargeCommonData();

        switch (disputeChargeTransaction.getDisputeChargeData().getReasonForDispute()) {
            case CancelledCharge:
                fillCancelledChargeData();
                break;
            case ServiceNeverReceived:
                fillServiceNeverReceivedData();
                break;
            case DoubleCharged:
                fillDoubleChargedData();
                break;
            case ChargedWrongAmount:
                fillChargedWrongAmountData();
                break;
            case NeverReceivedRefund:
                fillNeverReceivedRefundData();
                break;
            case DidNotAuthorizeTransaction:
                fillDidNotAuthorizeTransactionData();
                break;
            case OtherReason:
                fillOtherReasonData();
                break;
            default:
                throw new Exception("Reason for dispute is expected.");
        }
    }

    /**
     * Fill Dispute Charge Common Data
     *
     * @throws Exception
     */
    private void fillDisputeChargeCommonData() throws Exception {
        if(!disputeChargeTransaction.getIsTransactionPreSelected()) {
            wipeOutTextBox(merchantName.getFormFieldLocator(), true);
            selectDropdownByIndex(creditCardUsed.getFormFieldLocator(), disputeChargeTransaction.getDisputeChargeData().getCreditCardUsedIndex(), true);
            if (disputeChargeTransaction.getDisputeChargeData().isOtherCreditCardUsed()) {
                clearAndSendKeysToTextBox(otherCreditCardUsed.getFormFieldLocator(),
                        disputeChargeTransaction.getDisputeChargeData().getCreditCardUsed(), maxCreditCardLength, true);
            }
            //TODO: Cross check
            //selectDate(transactionDate.getFormFieldLocator(), disputeChargeTransaction.getDisputeChargeData().getTransactionDate(), 0);
            selectDate(postedDate.getFormFieldLocator(),
                    postedDate.getFormFieldInteractiveElementLocator(),
                    disputeChargeTransaction.getDisputeChargeData().getPostedDate());
            clearAndSendKeysToCurrencyInput(transactionAmount.getFormFieldLocator(),
                    disputeChargeTransaction.getDisputeChargeData().getTransactionAmount(), true);
            clearAndSendKeysToTextBox(merchantName.getFormFieldLocator(),
                    disputeChargeTransaction.getDisputeChargeData().getMerchantName(), maxMerchantNameLength, true);
        }
    }

    /**
     * Fill Cancelled Charge Data
     *
     * @throws Exception
     */
    private void fillCancelledChargeData() throws Exception {
        wipeOutTextBox(cancellationAdditionalInformation.getFormFieldLocator(), true);
        selectDate(cancellationDate.getFormFieldLocator(),
                cancellationDate.getFormFieldInteractiveElementLocator(),
                disputeChargeTransaction.getDisputeChargeData().getCancelledCharge().getCancellationDate());
        selectDropdownByIndex(cancellationMethod.getFormFieldLocator(), disputeChargeTransaction.getDisputeChargeData().getCancelledCharge().getCancellationMethodIndex(), true);

        if (disputeChargeTransaction.getDisputeChargeData().getCancelledCharge().isOtherCancellationMethodUsed()) {
            clearAndSendKeysToTextBox(cancellationOtherMethod.getFormFieldLocator(),
                    disputeChargeTransaction.getDisputeChargeData().getCancelledCharge().getOtherCancellationMethod(), maxOtherCancellationMethodLength, true);
        }

        if (disputeChargeTransaction.getDisputeChargeData().getCancelledCharge().isProofOfCancellation())
            common.scrollAndClickElement(findElementByIndex(cancellationProof.getFormFieldInteractiveElementLocator(), 0));
        else
            common.scrollAndClickElement(findElementByIndex(cancellationProof.getFormFieldInteractiveElementLocator(), 1));

        clearAndSendKeysToTextBox(cancellationAdditionalInformation.getFormFieldLocator(),
                disputeChargeTransaction.getDisputeChargeData().getCancelledCharge().getAdditionalInformation(),
                minTextAreaLength, true);
    }

    /**
     * Fill Service Never Received Data
     *
     * @throws Exception
     */
    private void fillServiceNeverReceivedData() throws Exception {
        wipeOutTextBox(serviceNeverReceivedAdditionalInformation.getFormFieldLocator(), true);
        if (disputeChargeTransaction.getDisputeChargeData().isContactedToMerchant())
            wipeOutTextBox(serviceNeverReceivedTriedToResolve.getFormFieldLocator(), true);

        selectDate(serviceNeverReceivedExpectedDeliveryDate.getFormFieldLocator(),
                serviceNeverReceivedExpectedDeliveryDate.getFormFieldInteractiveElementLocator(),
                disputeChargeTransaction.getDisputeChargeData().getServiceNeverReceived().getExpectedDeliveryDate());
        clearAndSendKeysToTextBox(serviceNeverReceivedAdditionalInformation.getFormFieldLocator(),
                disputeChargeTransaction.getDisputeChargeData().getServiceNeverReceived().getAdditionalInformation(),
                minTextAreaLength, true);

        if (disputeChargeTransaction.getDisputeChargeData().isContactedToMerchant())
            clearAndSendKeysToTextBox(serviceNeverReceivedTriedToResolve.getFormFieldLocator(),
                    disputeChargeTransaction.getDisputeChargeData().getServiceNeverReceived().getTriedToResolve(),
                    minTextAreaLength, true);
    }

    /**
     * Fill Double Charged Data
     *
     * @throws Exception
     */
    private void fillDoubleChargedData() throws Exception {
        // Maintain the order to fill data using UI components
        selectDropdownByIndex(doubleChargedPaymentMethod.getFormFieldLocator(),
                disputeChargeTransaction.getDisputeChargeData().getDoubleCharged().getPaymentMethodIndex(), true);

        if (disputeChargeTransaction.getDisputeChargeData().getDoubleCharged().getHaveProof()) {
            common.scrollAndClickElement(findElementByIndex(doubleChargedHaveProof.getFormFieldInteractiveElementLocator(), 0));

            wipeOutTextBox(doubleChargedAdditionalInformation.getFormFieldLocator(), true);

            if (!StringUtils.isEmpty(disputeChargeTransaction.getDisputeChargeData().getDoubleCharged().getAdditionalInformation()))
                clearAndSendKeysToTextBox(doubleChargedAdditionalInformation.getFormFieldLocator(),
                        disputeChargeTransaction.getDisputeChargeData().getDoubleCharged().getAdditionalInformation(),
                        minTextAreaLength, true);
        }
        else {
            common.scrollAndClickElement(findElementByIndex(doubleChargedHaveProof.getFormFieldInteractiveElementLocator(), 1));
        }
    }

    /**
     * Fill Charged Wrong Amount Data
     *
     * @throws Exception
     */
    private void fillChargedWrongAmountData() throws Exception {
        if (disputeChargeTransaction.getDisputeChargeData().getChargedWrongAmount().getHaveReceipt()) {
            common.scrollAndClickElement(
                    findElementByIndex(chargedWrongAmountHaveProof.getFormFieldInteractiveElementLocator(), 0));
            wipeOutTextBox(chargedWrongAmountAdditionalInformation.getFormFieldLocator(), true);
            clearAndSendKeysToCurrencyInput(chargedWrongAmountTransactionAmount.getFormFieldLocator(),
                    disputeChargeTransaction.getDisputeChargeData().getChargedWrongAmount().getTransactionAmount(), true);

            if (!StringUtils.isEmpty(disputeChargeTransaction.getDisputeChargeData().getChargedWrongAmount().getAdditionalInformation()))
                clearAndSendKeysToTextBox(chargedWrongAmountAdditionalInformation.getFormFieldLocator(),
                        disputeChargeTransaction.getDisputeChargeData().getChargedWrongAmount().getAdditionalInformation(),
                        minTextAreaLength, true);
        } else {
            common.scrollAndClickElement(
                    findElementByIndex(chargedWrongAmountHaveProof.getFormFieldInteractiveElementLocator(), 1));
        }
    }

    /**
     * Fill Never Received Refund Data
     *
     * @throws Exception
     */
    private void fillNeverReceivedRefundData() throws Exception {
        if (disputeChargeTransaction.getDisputeChargeData().getNeverReceivedRefund().getHaveProof()) {
            common.scrollAndClickElement(findElementByIndex(neverReceivedRefundHaveProof.getFormFieldInteractiveElementLocator(), 0));
            wipeOutTextBox(neverReceivedRefundAdditionalInformation.getFormFieldLocator(), true);

            if (!StringUtils.isEmpty(disputeChargeTransaction.getDisputeChargeData().getNeverReceivedRefund().getAdditionalInformation()))
                clearAndSendKeysToTextBox(neverReceivedRefundAdditionalInformation.getFormFieldLocator(),
                        disputeChargeTransaction.getDisputeChargeData().getNeverReceivedRefund().getAdditionalInformation(),
                        minTextAreaLength, true);
        } else {
            common.scrollAndClickElement(findElementByIndex(neverReceivedRefundHaveProof.getFormFieldInteractiveElementLocator(), 1));
        }
    }

    /**
     * Fill Did Not Authorize Transaction Data
     *
     * @throws Exception
     */
    private void fillDidNotAuthorizeTransactionData() throws Exception {
        if (!disputeChargeTransaction.getDisputeChargeData().isContactedToMerchant()) {
            if (disputeChargeTransaction.getDisputeChargeData().getDidNotAuthorizeTransaction().isAlreadyCancelledCreditCard()) {
                common.scrollAndClickElement(
                        findElementByIndex(didNotAuthorizeTransactionAlreadyCancelledCreditCard.getFormFieldInteractiveElementLocator(),
                                0));
            } else {
                common.scrollAndClickElement(
                        findElementByIndex(didNotAuthorizeTransactionAlreadyCancelledCreditCard.getFormFieldInteractiveElementLocator(),
                                1));
            }
        }

        wipeOutTextBox(didNotAuthorizeTransactionAdditionalInformation.getFormFieldLocator(), true);

        if (!StringUtils.isEmpty(disputeChargeTransaction.getDisputeChargeData().getDidNotAuthorizeTransaction().getAdditionalInformation()))
            clearAndSendKeysToTextBox(didNotAuthorizeTransactionAdditionalInformation.getFormFieldLocator(),
                    disputeChargeTransaction.getDisputeChargeData().getDidNotAuthorizeTransaction().getAdditionalInformation(),
                    minTextAreaLength, true);

    }

    /**
     * Fill Other Reason Data
     *
     * @throws Exception
     */
    private void fillOtherReasonData() throws Exception {
        wipeOutTextBox(otherReasonAdditionalInformation.getFormFieldLocator(), true);

        if (disputeChargeTransaction.getDisputeChargeData().isContactedToMerchant()) {
            wipeOutTextBox(otherReasonActionsTaken.getFormFieldLocator(), true);

            clearAndSendKeysToTextBox(otherReasonActionsTaken.getFormFieldLocator(),
                    disputeChargeTransaction.getDisputeChargeData().getOtherReason().getActionsTaken(),
                    minTextAreaLength, true);
        }

        clearAndSendKeysToTextBox(otherReasonAdditionalInformation.getFormFieldLocator(),
                disputeChargeTransaction.getDisputeChargeData().getOtherReason().getAdditionalInformation(),
                minTextAreaLength, true);

        selectDate(otherReasonResolutionDate.getFormFieldLocator(),
                otherReasonResolutionDate.getFormFieldInteractiveElementLocator(),
                disputeChargeTransaction.getDisputeChargeData().getOtherReason().getResolutionDate());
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

    /**
     * Validate Merchant Name Field
     *
     * @param text
     * @param textBoxBy
     * @param errorLabelBy
     * @param maxLength
     * @param errorMessage
     * @param formatErrorMessage
     * @param showRequiredError
     * @throws Exception
     */
    private void validateMerchantName(
            String text, By textBoxBy, By errorLabelBy, int maxLength,
            String errorMessage, String formatErrorMessage, boolean showRequiredError
    ) throws Exception {
        WebElement element = findElementBy(textBoxBy);
        clearAndSendKeysToTextBox(element, text, maxLength, true);
        String textBoxValue = getDataFromTextBox(element);

        Logger.logAction(String.format("Validate Text Field by %s and the textbox value is '%s'.", textBoxBy.toString(), textBoxValue));
        if (StringUtils.isEmpty(textBoxValue)) {
            if (showRequiredError)
                verifyElementText(errorLabelBy, errorMessage);
        } else if (Arrays.stream(listNotAllowedCharacters).anyMatch(textBoxValue::contains))
            verifyElementText(errorLabelBy, formatErrorMessage);
        else if (textBoxValue.length() > maxLength)
            Assert.assertTrue(false,
                    String.format("Provided text length '%s' is more then expected '%s'.", textBoxValue.length(), maxLength));
        else
            assertFalse(isElementExistsOnScreenBy(errorLabelBy), String.format("The element by locator '%s' must not present.", errorLabelBy));
    }
}
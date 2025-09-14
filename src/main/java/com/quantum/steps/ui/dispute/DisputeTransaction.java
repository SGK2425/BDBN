/**
 * @Author - Created by Rama Reddy on 7th Nov, 2019
 *  * This class is used to verify dispute reasons form verification and disputing a transaction using various dispute reasons
 */
package com.quantum.steps.ui.dispute;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.common.CommonFunctionsMobile;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import java.util.Arrays;
import java.util.List;

public class DisputeTransaction extends PageObject_Base {

    //declaration - static Texts and labels
    private final String yesButtonLabel = "Yes";
    protected final String noButtonLabel = "No";
    private String okayButtonLabel = "okay";
    private String filterText = "Filtered";
    public final String genericMessage = "New Message - This is TEST via Scripts - DO NOT DISPUTE";
    private static String selected = ", Selected";

    private String cancellationMethodOther = "Walk-in";
    private String cancellationMethodLabel = "enter the cancellation method";

    protected static String disputeTransaction = "Dispute this transaction";
    protected static String disputeReasonsTitle = "What is the reason for this dispute?";
    protected static String haveYouContactedMerchantLabel = "Have you contacted the merchant?";
    protected static String previousMonthButtonLabel = "Previous month";
    protected static String whatDateLabel = "What date ";
    public static String messageDispute = "Enter information";
    protected static String methodOfCancellationLabel = "What was your method of cancellation?";
    protected static String proofOfCancellation = "Do you have proof of cancellation?";
    protected static String proofOfCancellationYesHeadsUpMessage = "Please hold on to your supporting documentation for up to one calendar year";
    protected static String proofOfCancellationNoHeadsUpMessage = "Heads-up: Your claim may be unsuccessful";
    protected static String anyAdditionalInfoLabel = "Any additional information that will help us resolve this dispute?";
    protected static String howHaveYouAttemptedLabel = "How have you attempted to resolve the situation with them so far?";
    protected static String howHaveYouAttemptedDescription = "How did you contact them? What was their response? We want to know as many details as possible!";
    protected static String whatWasExpectedLabel = "What was expected but not provided?";
    protected static String whatWasExpectedLabelDescription = "The more details the better (e.g. the quantities and descriptions listed on your receipt or invoice)";
    protected static String beforeWeContinueLabel = "Before we continue";
    protected static String keepYourReceiptMessage = "Please keep your receipt or invoice for this transaction. It’ll help us verify and resolve your dispute with the merchant.";
    protected static String softWarningMessage = "If you don’t have a receipt or an invoice, you won’t be able to dispute this transaction online.";
    protected static String didYouUseAnotherPaymentMethodLabel = "Did you use another payment method?";
    protected static String doYouHaveDocumentationTitle = "Do you have documentation like a receipt, statement or invoice to support your dispute?";
    protected static String doYouHaveDocumentationHeadsUpMessage = "Heads-up: We might need to get a copy of your supporting documents, so please make sure you hold onto them.";
    protected static String unableToProceedDisputeMessage = "Sorry, we’re unable to proceed with your dispute without the supporting documents.";
    protected static String toChatWithUsMessage = "To chat with us about your options, please call";
    protected static String contactNumber = "1-800-263-2263";
    protected static String clientsWhoAreDeafOrHardOfHearingMessage = ". For clients who are deaf or hard of hearing, we supports calls from third-party relay service providers.";
    protected static String outsideNorthAmericaMessage = "Outside North America? Call";
    protected static String describeYourDetailsWithMerchantLabel = "Please describe your dispute with the merchant in as much detail as possible.";
    protected static String describeYourDetailsWithMerchantDetails = "Including billing details prior to dealings with the merchant, contracts/agreements that you may have, etc.";
    protected static String doYouHaveDocForWrongAmountLabel = "Do you have documentation like a receipt, statement or invoice to support your dispute?";
    protected static String errorCondition = "Error:";
    protected static String haveYouAlreadyCancelledCreditCardLabel = "Have you already cancelled your credit card?";
    protected static String whatDateDidYouMakeCancellationLabel = "What date did you make the cancellation?";
    protected static String whatDateDidYouExpectDeliveryLabel = "What date did you expect the delivery or service?";
    protected static String whatDateDidYouAttemptResolution = "What date did you attempt a resolution?";
    protected static String receiptAmountLabel = "Receipt amount";

    //Locators
    public static String disputeTransactionLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, disputeTransaction);
    public static String disputeReasonsTitleLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, disputeReasonsTitle);
    public static String haveYouContactedMerchantLabelLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, haveYouContactedMerchantLabel);
    public static String calendarMonthLocator  = String.format("//*[contains(%s,'%s')]/following-sibling::*[1]", CommonFunctionsMobile.idType, previousMonthButtonLabel);
    public static String whatDateLabelLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, whatDateLabel);
    public static String methodOfCancellationLabelLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, methodOfCancellationLabel);
    public static String proofOfCancellationLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, proofOfCancellation);
    public static String proofOfCancellationYesHeadsUpMessageLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, proofOfCancellationYesHeadsUpMessage);
    public static String proofOfCancellationNoHeadsUpMessageLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, proofOfCancellationNoHeadsUpMessage);
    public static String anyAdditionalInfoLabelLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, anyAdditionalInfoLabel);
    public static String howHaveYouAttemptedLabelLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, howHaveYouAttemptedLabel);
    public static String howHaveYouAttemptedDescriptionLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, howHaveYouAttemptedDescription);
    public static String whatWasExpectedLabelLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, whatWasExpectedLabel);
    public static String whatWasExpectedLabelDescriptionLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, whatWasExpectedLabelDescription);
    public static String beforeWeContinueLabelLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, beforeWeContinueLabel);
    public static String keepYourReceiptMessageLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, keepYourReceiptMessage);
    public static String softWarningMessageLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, softWarningMessage);
    public static String didYouUseAnotherPaymentMethodLabelLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, didYouUseAnotherPaymentMethodLabel);
    public static String doYouHaveDocumentationTitleLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, doYouHaveDocumentationTitle);
    public static String doYouHaveDocumentationHeadsUpMessageLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, doYouHaveDocumentationHeadsUpMessage);
    public static String unableToProceedDisputeMessageLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, unableToProceedDisputeMessage);
    public static String toChatWithUsMessageLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, toChatWithUsMessage);
    public static String contactNumberLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, contactNumber);
    public static String clientsWhoAreDeafOrHardOfHearingMessageLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, clientsWhoAreDeafOrHardOfHearingMessage);
    public static String outsideNorthAmericaMessageLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, outsideNorthAmericaMessage);
    public static String describeYourDetailsWithMerchantLabelLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, describeYourDetailsWithMerchantLabel);
    public static String describeYourDetailsWithMerchantDetailsLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, describeYourDetailsWithMerchantDetails);
    public static String doYouHaveDocForWrongAmountLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, doYouHaveDocForWrongAmountLabel);
    public static  String errorMessageLocator  = String.format("(//*[contains(%s,'%s')]/following-sibling::*)[1]", CommonFunctionsMobile.idType, errorCondition);
    public static String haveYouAlreadyCancelledCreditCardLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, haveYouAlreadyCancelledCreditCardLabel);
    public static String whatDateDidYouExpectDeliveryLabelLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, whatDateDidYouExpectDeliveryLabel);
    public static String whatDateDidYouAttemptResolutionLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, whatDateDidYouAttemptResolution);


    /**
     * Select 'Dispute this transaction' link from transaction details
     * @throws Exception
     */
    @QAFTestStep
    @When("Select Dispute this transaction link from transaction details screen")
    public void selectDisputeThisTransactionLink() throws Exception {
        Logger.logAction("Select Dispute this transaction link from transaction details screen");
        scrollAndSelectButtonByName(disputeTransaction);
        waitForDisputeThisTransactionFormLoad();
    }

    /**
     * Enum to define list of dispute reasons
     */
    public enum disputeReasonList {
        CancelSubscription("I'm still being charged for a cancelled subscription or recurring charge"),
        NeverReceivedMerchandise("I was charged but never received the merchandise or service"),
        DoubleCharged("I was double-charged/I used another payment method"),
        WrongAmount("I was charged the wrong amount"),
        NeverReceivedRefund("I never received the refund I was promised"),
        DidNotAuthorise("I did not authorize this transaction"),
        Other("Other");

        private final String reason;
        disputeReasonList(final String reason) {
            this.reason = reason;
        }

        @Override
        public String toString() {
            return reason;
        }
    }

    /**
     * Enum to define Cancellation method options
     */
    public enum cancellationMethodOptions {
        Email("Email"),
        Online("Online"),
        Phone("Phone"),
        Other("Other");

        private final String option;
        cancellationMethodOptions(final String option) {
            this.option = option;
        }

        @Override
        public String toString() {
            return option;
        }
    }

    /**
     * Enum to define error messages
     */
    public enum disputeErrorMessages {
        oopsYouNeedToMakeSelectionError("Oops, you'll need to make a selection."),
        oopsYouNeedToGiveSomeDetailsError("Oops, you’ll need to give us some details."),
        oopsYouNeedToEnterAnAmountError("Oops, you'll need to enter an amount.");

        private final String errorMessage;
        disputeErrorMessages(final String errorMessage) {
            this.errorMessage = errorMessage;
        }

        @Override
        public String toString() {
            return errorMessage;
        }
    }

    /**
     * Enum to define Payment method options
     */
    public enum paymentMethodOptions {
        BMOCreditCard("No, only this BMO credit card"),
        AnotherCreditCard("Another credit card"),
        DebitCard("Debit card"),
        Cash("Cash");

        private final String paymentMethod;
        paymentMethodOptions(final String payMethod) {
            this.paymentMethod = payMethod;
        }

        @Override
        public String toString() {
            return paymentMethod;
        }
    }

    /**
     * Wait for Dispute this transaction form to load
     * @throws Exception
     */
    private void waitForDisputeThisTransactionFormLoad() throws Exception {
        Logger.logAction("Wait for Dispute this transaction form to load");
        waitForElementToLoadByLocator(CommonFunctionsMobile.closeButtonLocator);
        waitForElementToLoadByLocator(disputeTransactionLocator);
        waitForElementToLoadByLocator(disputeReasonsTitleLocator);
    }

    /**
     * get list of dispute reasons
     * @throws Exception
     */
    private List<WebElement> getDisputeReasons() throws Exception {
        Logger.logAction("Reading dispute reasons");
        List<WebElement> disputeReasons = findElementsByClassName(CommonFunctionsMobile.buttonClassLocator);
        disputeReasons.remove(0); //Remove close button
        return disputeReasons;
    }

    /**
     * Verify all the dispute reasons exists on dispute reasons form and order of the reasons displayed
     */
    @QAFTestStep
    @Then("Verify all dispute reasons displayed as expected")
    public void verifyDisputeReasons() throws Exception {
        Logger.logAction("Verify dispute reasons");
        List<WebElement> disputeReasonsListFromApplication = getDisputeReasons();
        for(int i = 0; i < disputeReasonsListFromApplication.size(); i++){
            if(disputeReasonsListFromApplication.get(i).getText().equalsIgnoreCase(disputeReasonList.values()[i].toString())){
                Logger.logComment(String.format("Dispute reason: %s is matching with expected: %s", disputeReasonList.values()[i].toString(), disputeReasonsListFromApplication.get(i).getText()));
            } else {
                Logger.logWarning(String.format("Dispute reason: %s is NOT matching with expected: %s", disputeReasonList.values()[i].toString(), disputeReasonsListFromApplication.get(i).getText()));
            }
        }
    }

    /**
     * Select dispute reason from reasons list
     * @param disputeReason - Dispute reason to select
     * @throws Exception
     */
    @QAFTestStep
    @When("Select dispute reason \"(.+)\"")
    public void selectDisputeReason(String disputeReason) throws Exception {
        Logger.logAction(String.format("Select dispute reason: %s",disputeReason));
        scrollAndSelectButtonByName(disputeReason);

        // Reset the dispute reasons and details object each time we select a Reason from list
        dispute.resetDisputeReasonsAndDetails();
        dispute.setIsDisputable(true);
        dispute.addDisputeFormDetails(dispute.reason, disputeReason);
        waitForElementToLoadByLocator(CommonFunctionsMobile.backButtonLocator);
    }

    /**
     * Select Do you have documentation like a receipt.. button as No
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Do you have documentation screen and select - No")
    public void selectDoYouHaveDocumentationOptionAsNo() throws Exception {
        verifyDoYouHaveDocumentationScreenAndProceed(noButtonLabel);
    }

    /**
     * Select dispute reason - I'm still being charged for a cancelled subscription or recurring charge
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select dispute reason as - I'm still being charged for a cancelled subscription or recurring charge")
    public void selectDisputeReasonCancelSubscription() throws Exception {
        selectDisputeReason(disputeReasonList.CancelSubscription.toString());
    }

    /**
     * Select dispute reason - I was charged the wrong amount
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select dispute reason as - I was charged the wrong amount")
    public void selectDisputeReasonWrongAmount() throws Exception {
        selectDisputeReason(disputeReasonList.WrongAmount.toString());
    }

    /**
     * Select dispute reason - I was charged but never received the merchandise or service
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select dispute reason as - I never received the refund I was promised")
    public void selectDisputeReasonNeverReceivedRefund() throws Exception {
        selectDisputeReason(disputeReasonList.NeverReceivedRefund.toString());
    }

    /**
     * Select dispute reason - I was double-charged/I used another payment method
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select dispute reason as - I was double-charged/I used another payment method")
    public void selectDisputeReasonDoubleCharged() throws Exception{
        selectDisputeReason(disputeReasonList.DoubleCharged.toString());
    }

    /**
     * Select dispute reason - I never received the refund I was promised
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select dispute reason as - I was charged but never received the merchandise or service")
    public void selectDisputeReasonNeverReceivedMerchandise() throws Exception {
        selectDisputeReason(disputeReasonList.NeverReceivedMerchandise.toString());
    }

    /**
     * Select dispute reason - I did not authorize this transaction
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select dispute reason as - I did not authorize this transaction")
    public void selectDisputeReasonDidNotAuthorise() throws Exception {
        selectDisputeReason(disputeReasonList.DidNotAuthorise.toString());
    }

    /**
     * Select dispute reason - Other
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select dispute reason as - Other")
    public void selectDisputeReasonUsingOther() throws Exception {
        scrollDown(1);
        scrollToFindElementByLabel(disputeReasonList.Other.toString());
        selectDisputeReason(disputeReasonList.Other.toString());
    }

    /**
     * Verify Have you contacted Merchant section and select Yes/No radio button
     * @param haveYouContactedMerchantFlag - Have you contacted the merchant to Yes/No
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Have you contacted the merchant screen and select \"(.+)\"")
    public void selectHaveYouContactedMerchantQuestion(String haveYouContactedMerchantFlag) throws Exception {
        Logger.logAction("Verify Have you contacted Merchant section");
        waitForElementToLoadByLocator(haveYouContactedMerchantLabelLocator);
        clickButtonByLabel(haveYouContactedMerchantFlag);
        dispute.addDisputeFormDetails(haveYouContactedMerchantLabel, haveYouContactedMerchantFlag);
        selectNextButton();
    }

    /**
     * Verify Have you already cancelled your credit card question and proceed
     * @param optionFlag - Yes/No option for selection
     * @throws Exception
     */
    public void selectHaveYouAlreadyCancelledCreditCardQuestionAndProceed(String optionFlag) throws Exception {
        Logger.logAction("Verify Have you already cancelled your credit card question and proceed");
        waitForElementToLoadByLocator(haveYouAlreadyCancelledCreditCardLocator);
        clickButtonByLabel(optionFlag);
        dispute.addDisputeFormDetails(haveYouAlreadyCancelledCreditCardLabel, optionFlag);
        selectNextButton();
    }
    
    /**
     * Select - Have you already cancelled your credit card question Yes and proceed
     * @throws Exception
     */
    public void selectCancelledCreditCardQuestionAsNoAndProceed() throws Exception {
        Logger.logAction("Select Have you already cancelled your credit card question as No and proceed");
        waitForElementToLoadByLocator(haveYouAlreadyCancelledCreditCardLocator);
        clickButtonByLabel(noButtonLabel);  //Button selection is not working when 2 Yes & 2 No buttons present on the screen
        dispute.addDisputeFormDetails(haveYouAlreadyCancelledCreditCardLabel, noButtonLabel);
        selectNextButton();
    }
    
    /**
     * Verify Have you contacted Merchant section and select Yes button
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Have you contacted the merchant screen and select - Yes")
    public void selectHaveYouContactedMerchantQuestionAsYes() throws Exception {
        Logger.logAction(String.format("Verify Have you contacted Merchant section & Select %s", yesButtonLabel));
        selectHaveYouContactedMerchantQuestion(yesButtonLabel);
    }

    /**
     * Verify Have you contacted Merchant section and select No button
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Have you contacted the merchant screen and select - No")
    public void selectHaveYouContactedMerchantQuestionAsNo() throws Exception {
        Logger.logAction(String.format("Verify Have you contacted Merchant section & Select %s", noButtonLabel));
        selectHaveYouContactedMerchantQuestion(noButtonLabel);
    }

    /**
     * To Select a past random date from the calendars by going back to given months
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select a random calendar date back to \"(.+)\" months ")
    public void selectDateFromCalendarBackToGivenMonths(int monthsToGoBack) throws Exception {
        Logger.logAction(String.format("Randomly deciding a calendar date to select by going back - %s previous months", monthsToGoBack));
        String dateToSelect = getDateMinusMonthInFormat(monthsToGoBack, AutomationData.DateFormats.MMMM_D_YYYY);
        selectDateFromCalendar(dateToSelect);
    }

    /**
     * Select a calendar date from Calendar component
     * @param dateToSelect  - Date to select from the Calendar in format 'October 3 2019'
     * @throws Exception
     */
    @QAFTestStep
    @When("Select calendar date of \"(.+)\"")
    public void selectDateFromCalendar(String dateToSelect) throws Exception {
        Logger.logAction(String.format("Select date - %s from Calendar", dateToSelect));

        // Convert date to the format that shows up in review screen to compare later via object
        String dateForDisputeObject = getDateInFormat(dateToSelect, AutomationData.DateFormats.MMMM_D_YYYY, AutomationData.DateFormats.MMM_D_COMMA_YYYY).replace(".", "");

        // Update format of date to remove the year since it is not available on screen during date selection via calendar
        dateToSelect = getDateInFormat(dateToSelect, AutomationData.DateFormats.MMMM_D_YYYY, AutomationData.DateFormats.EEEE_MMMM_D);

        // Navigate to Calendar Month
        scrollToFindElement(whatDateLabelLocator);
        String expectedCalendarMonth = getExpectedCalendarMonth(dateToSelect);
        navigateToPreviousCalendarMonth(expectedCalendarMonth);

        // Getting the date selector question to store in object to compare in review screen via dispute object
        String whatDateCompleteText = getDateQuestion();
        dispute.addDisputeFormDetails(whatDateCompleteText, dateForDisputeObject);

        String dayOfMonth = dateToSelect.split(" ")[2];
        String dateToSelectLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, dateToSelect);
        scrollToElementByLocAndClick(dateToSelectLocator);

        String dateSelected = "";
        boolean isCorrectDateSelected;
        int retry = 0;

        // Loop to ensure we select the correct date from Calendar. Retry few times if correct date not selected
        while (true) {
            try {
                refreshDOM();
                // On Android app, the date locator gets all contents on screen
                //*[@text="Thursday October 17 , Selected"]
                String dateSelectedLocator = String.format("//*[%s='%s']", CommonFunctionsMobile.idType, dateToSelect + " " + selected);
                if (isElementExistsOnScreenByXpath(dateSelectedLocator)) {
                    Logger.logComment(String.format("Date Selected - %s", dateToSelect));
                    break;
                } else {
                    Logger.logWarning(String.format("Looks like we selected a wrong date '%s' instead of '%s'. Re-trying differently", dateSelected, dateToSelect));
                    scrollToElementByLocAndClick(dateToSelectLocator);
                }
            } catch (Exception ex) {
                Logger.logWarning(String.format("Unable to select correct date '%s'. Catching an Exception - %s", dateToSelect, ex.getMessage()));
            }
            retry++;
            // Retry only few times
            if (retry >= AutomationData.RE_TRY_3){
                Logger.logWarning(String.format("Unable to select correct date '%s' after '%d' tries, please check code or could be a bug. Breaking now.", dateToSelect, retry));
                throw new Exception(String.format("Unable to select correct date '%s' after '%d' tries, please check code or could be a bug. Breaking now.", dateToSelect, retry));
            }
        }
    }

    /**
     * Get the Date Question
     * @return actual date question
     * @throws Exception
     */
    private String getDateQuestion() throws Exception {
        Logger.logAction(String.format("Getting date question label with locator '%s'", whatDateLabelLocator));
        String dateQuestion = getElementText(whatDateLabelLocator);

        // Date titles can be different based on calendars and we need to manipulate the string to get the actual Date related question on Apps
        if (isMobileApp()) {
            dateQuestion = dateQuestion.split(previousMonthButtonLabel)[0];
            dateQuestion = dateQuestion.split("% ")[1].trim();
        }

        Logger.logComment(String.format("Found Date Question as '%s'", dateQuestion));
        return dateQuestion;
    }

    /**
     * Get the Calendar Month value to navigate to on calendar component.
     * @param dateToSelect complete date format in calendar that we need to select
     * @return month of the calendar
     * @throws Exception
     */
    private String getExpectedCalendarMonth(String dateToSelect) throws Exception {
        Logger.logComment(String.format("Date to select: %s", dateToSelect));
        String expectedCalendarMonth = dateToSelect.split(" ")[1];
        Logger.logComment(String.format("Expected Calendar month we need to navigate to is: %s", expectedCalendarMonth));
        return expectedCalendarMonth;
    }

    /**
     * Within the calendar, navigate to previous month
     * @param expectedCalendarMonth - expected calendar month
     * @throws Exception
     */
    private void navigateToPreviousCalendarMonth(String expectedCalendarMonth) throws Exception {
        Logger.logComment(String.format("Navigating to Calendar month: %s", expectedCalendarMonth));
        refreshDOM();
        int counter = 1;
        scrollUp(2);
        String onScreenCalendarMonth = getElementTextByXPath(calendarMonthLocator);
        while (!onScreenCalendarMonth.contains(expectedCalendarMonth)) {
            Logger.logComment(String.format("On Screen Calendar Month: %s", onScreenCalendarMonth));
            selectButtonByName(previousMonthButtonLabel);
            refreshDOM();
            onScreenCalendarMonth = getElementTextByXPath(calendarMonthLocator);
            counter++;
            if(counter > 12) {    //Counter is added to avoid getting into unexpected infinite loop
                Logger.logWarning(String.format("Attempted to navigate to Calendar Month - %s but failed in %d attempts", expectedCalendarMonth, counter));
                throw new Exception(String.format("Attempted to navigate to Calendar Month - %s but failed in %d attempts", expectedCalendarMonth, counter));
            }
        }
    }

    /**
     * Verify cancellation method screen and select cancellation method option
     * @param cancellationMethod - Method of cancellation
     */
    @QAFTestStep
    @Then("Verify Cancellation method screen and select Cancellation method \"(.+)\"")
    public void verifyAndSelectMethodOfCancellation(String cancellationMethod) throws Exception {
        Logger.logAction(String.format("Verify Cancellation method screen and select Cancellation method - %s", cancellationMethod));
        waitForElementToLoadByLocator(disputeTransactionLocator);
        waitForElementToLoadByLocator(methodOfCancellationLabelLocator);
        verifyCancellationMethodOptions();
        scrollAndSelectButtonByName(cancellationMethod);
        dispute.addDisputeFormDetails(methodOfCancellationLabel, cancellationMethod);
        selectNextButton();
    }

    /**
     * Verify cancellation method screen and select cancellation method as Email
     */
    @QAFTestStep
    @Then("Verify Cancellation method screen and select Cancellation method as - Email")
    public void verifyAndSelectMethodOfCancellationMethodAsEmail() throws Exception {
        verifyAndSelectMethodOfCancellation(cancellationMethodOptions.Email.toString());
    }

    /**
     * Verify cancellation method screen and select cancellation method as Phone
     */
    @QAFTestStep
    @Then("Verify Cancellation method screen and select Cancellation method as - Phone")
    public void verifyAndSelectMethodOfCancellationMethodAsPhone() throws Exception {
        verifyAndSelectMethodOfCancellation(cancellationMethodOptions.Phone.toString());
    }

    /**
     * Verify cancellation method screen and select cancellation method as Online
     */
    @QAFTestStep
    @Then("Verify Cancellation method screen and select Cancellation method as - Online")
    public void verifyAndSelectMethodOfCancellationMethodAsOnline() throws Exception {
        verifyAndSelectMethodOfCancellation(cancellationMethodOptions.Online.toString());
    }

    /**
     * Verify cancellation method screen and select cancellation method as Other
     */
    @QAFTestStep
    @Then("Verify Cancellation method screen and select Cancellation method as - Other")
    public void verifyAndSelectMethodOfCancellationMethodAsOther() throws Exception {
        verifyAndSelectMethodOfCancellation(cancellationMethodOptions.Other.toString());
        enterTextboxByLabel(cancellationMethodLabel, cancellationMethodOther);
        dispute.addDisputeFormDetails(methodOfCancellationLabel, cancellationMethodOptions.Other.toString() + " - "+ cancellationMethodOther);
    }

    /**
     * Verify Cancellation method options
     * @throws Exception
     */
    private void verifyCancellationMethodOptions() throws Exception {
        Logger.logAction("Verify Cancellation method options");
        List<WebElement> cancellationMethods = getOptionsFromScreen();
        List<Enum> cancellationMethodList = Arrays.asList(cancellationMethodOptions.values());
        compareElementTextsWithList(cancellationMethods, cancellationMethodList);
    }

    /**
     * get list of options (Cancellation methods/payment methods) from screen
     * @throws Exception
     */
    private List<WebElement> getOptionsFromScreen() throws Exception {
        Logger.logAction("get list of options (Cancellation methods/payment methods) from screen");
        List<WebElement> cancelOptions = findElementsByClassName(CommonFunctionsMobile.buttonClassLocator);
        for(int i = 0; i < cancelOptions.size() - 1; i++ ){
            System.out.println(cancelOptions.get(i).getText());
        }
        //Remove back button
        cancelOptions.remove(0);
        //remove last 2 records of next & cancel button
        cancelOptions.remove(cancelOptions.size() - 1);
        cancelOptions.remove(cancelOptions.size() - 1);
        return cancelOptions;
    }

    /**
     * Verify user is landed on the transaction list screen
     * @throws Exception
     */
    @QAFTestStep
    @Given("I landed on the transaction list screen")
    public void verifyUserLandedOnTheTransactionListScreen() throws Exception {
        Logger.logAction("Verify user is landed on the transaction list screen");
        transactionList.waitForTransactionListScreenToLoad();
    }

    /**
     * Verify Do you have proof of Cancellation screen and select cancellation option (Yes/No)
     * @param proofOfCancellation
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Do you have proof of Cancellation screen and select \"(.+)\"")
    public void selectProofOfCancellation(String proofOfCancellation) throws Exception {
        Logger.logAction(String.format("Select Do you have proof of Cancellation as: %s", proofOfCancellation));
        waitForElementToLoadByLocator(proofOfCancellationLocator);

        if(proofOfCancellation.equalsIgnoreCase("yes")) {
            proofOfCancellation = yesButtonLabel;
        } else if (proofOfCancellation.equalsIgnoreCase("no")) {
            proofOfCancellation = noButtonLabel;
        } else {
            throw new Exception(String.format("proofOfCancellation should be only Yes / No, the value entered is not valid: %s", proofOfCancellation));
        }

        clickButtonByLabel(proofOfCancellation);
        if(proofOfCancellation.equals(yesButtonLabel)){
            waitForElementToLoadByLocator(proofOfCancellationYesHeadsUpMessageLocator);
        } else {
            waitForElementToLoadByLocator(proofOfCancellationNoHeadsUpMessageLocator);
        }
        dispute.addDisputeFormDetails(DisputeTransaction.proofOfCancellation, proofOfCancellation);
        selectNextButton();
    }

    /**
     * Select Do you have proof of Cancellation screen option as Yes
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Do you have proof of Cancellation screen and select - Yes")
    public void selectDoYouHaveProofOfCancellationAsYes() throws Exception {
        selectProofOfCancellation(yesButtonLabel);
    }

    /**
     * Select Do you have proof of Cancellation screen option as No
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Do you have proof of Cancellation screen and select - No")
    public void selectDoYouHaveProofOfCancellationAsNo() throws Exception {
        selectProofOfCancellation(noButtonLabel);
    }

    /**
     * Select next button
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select next button")
    public void selectNextButton() throws Exception {
        Logger.logAction("Select Next button");
        common.scrollAndClickButtonByLabel(CommonFunctionsMobile.next);
    }

    /**
     * Verify Any additional info screen and submit message
     * @param messageToEnter - Any additional information message
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify any additional information screen and enter message \"(.+)\"")
    public void verifyAnyAdditionalInfoScreenAndSubmitMessage(String messageToEnter) throws Exception {
        Logger.logAction("Verify Any additional info screen and submit message");
        waitForElementToLoadByLocator(anyAdditionalInfoLabelLocator);
        setMessageText(messageToEnter);
        dispute.addDisputeFormDetails(anyAdditionalInfoLabel, messageToEnter);
        selectNextButton();
    }

    /**
     * Enter message to How have you attempted field and submit
     * @param messageToEnter - Any additional information message
     * @throws Exception
     */
    @QAFTestStep
    @Then("Enter message to How have you attempted field \"(.+)\"")
    public void enterMessageToHowHaveYouAttemptedField(String messageToEnter) throws Exception {
        Logger.logAction("Enter message to How have you attempted field and submit");
        String howHaveYouAttemptedDescriptionFromScreen;
        waitForElementToLoadByLocator(howHaveYouAttemptedLabelLocator);

        howHaveYouAttemptedDescriptionFromScreen = getWebElementText(howHaveYouAttemptedDescriptionLocator);
        Assert.assertTrue(howHaveYouAttemptedDescriptionFromScreen.contains(howHaveYouAttemptedDescription), String.format("How have you attempted description: (`%s`), is not displayed as expected: (`%s`)", howHaveYouAttemptedDescriptionFromScreen, howHaveYouAttemptedDescription));

        setMessageText(messageToEnter);
        dispute.addDisputeFormDetails(howHaveYouAttemptedLabel, messageToEnter);
        selectNextButton();
    }

    /**
     * Enter message to Please describe your dispute.. field and submit
     * @param messageToEnter - Please describe your dispute with merchant field message
     * @throws Exception
     */
    @QAFTestStep
    @Then("Enter message to describe your dispute with merchant \"(.+)\"")
    public void enterMessageToDescribeYourDisputeWithMerchantField(String messageToEnter) throws Exception {
        Logger.logAction("Enter message to Please describe your dispute.. field and submit");
        waitForElementToLoadByLocator(describeYourDetailsWithMerchantLabelLocator);

        String describeYourDisputeFieldTextFromScreen = getWebElementText(describeYourDetailsWithMerchantDetailsLocator);
        Assert.assertTrue(describeYourDisputeFieldTextFromScreen.contains(describeYourDetailsWithMerchantDetails), String.format("Please describe your dispute details with merchant description: (`%s`), is not displayed as expected: (`%s`)", describeYourDisputeFieldTextFromScreen, describeYourDetailsWithMerchantDetails));

        setMessageText(messageToEnter);
        dispute.addDisputeFormDetails(describeYourDetailsWithMerchantLabel, messageToEnter);
        selectNextButton();
    }

    /**
     * set message field value
     * @param messageText - Message to set
     * @throws Exception
     */
    @QAFTestStep
    @Then("Enter message \"(.+)\"")
    public void setMessageText(String messageText) throws Exception {
        Logger.logAction(String.format("enter message to text box %s", messageText));
        enterTextByLabel(messageDispute, messageText, 1);
    }

    /**
     * Enter message to What was expected but not provided field and submit
     * @param messageToEnter - Any additional information message
     * @throws Exception
     */
    @QAFTestStep
    @Then("Enter message to What was expected but not provided \"(.+)\"")
    public void enterWhatWasExpectedButNotProvidedAndSubmitMessage(String messageToEnter) throws Exception {
        Logger.logAction("Enter message to What was expected but not provided field and submit");
        String whatWasExpectedDescriptionFromScreen;
        waitForElementToLoadByLocator(whatWasExpectedLabelLocator);

        whatWasExpectedDescriptionFromScreen = getWebElementText(whatWasExpectedLabelDescriptionLocator);
        Assert.assertTrue(whatWasExpectedDescriptionFromScreen.contains(whatWasExpectedLabelDescription), String.format("What was expected but not provided description: (`%s`), is not displayed as expected on screen: (`%s`)", whatWasExpectedLabelDescription, whatWasExpectedDescriptionFromScreen));

        setMessageText(messageToEnter);
        dispute.addDisputeFormDetails(whatWasExpectedLabel, messageToEnter);
        selectNextButton();
    }

    /**
     * Verify soft warning screen and select continue
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify soft warning screen and select continue")
    public void verifySoftWarningScreenAndProceed() throws Exception {
        Logger.logAction("Verify soft warning screen and select continue");
        String keepReceiptORInvoiceTextFromScreen, softWarningTextFromScreen;
        waitForElementToLoadByLocator(beforeWeContinueLabelLocator);

        keepReceiptORInvoiceTextFromScreen = getWebElementText(keepYourReceiptMessageLocator);
        Assert.assertTrue(keepReceiptORInvoiceTextFromScreen.equalsIgnoreCase(keepYourReceiptMessage), String.format("Please keep your invoice or message: (`%s`), is not displayed as expected on screen: (`%s`)", keepYourReceiptMessage, keepReceiptORInvoiceTextFromScreen));

        softWarningTextFromScreen = getWebElementText(softWarningMessageLocator);
        Assert.assertTrue(softWarningTextFromScreen.contains(softWarningMessage), String.format("If you don't have receipt or invoice text: (`%s`), is not displayed as expected on screen: (`%s`)", softWarningTextFromScreen, softWarningMessage));

        common.selectContinue();
    }

    /**
     * Verify and select Did you use another payment method screen
     * @param paymentMethod - Payment method used for dispute transaction
     */
    @QAFTestStep
    @Then("Verify Did you use another Payment method screen and select \"(.+)\"")
    public void verifyAndSelectDidYouUseAnotherPaymentMethod(String paymentMethod) throws Exception {
        Logger.logAction("Verify and select Did you use another payment method screen");
        waitForElementToLoadByLocator(didYouUseAnotherPaymentMethodLabelLocator);
        verifyPaymentMethodOptions();
        clickButtonByLabel(paymentMethod);
        dispute.addDisputeFormDetails(didYouUseAnotherPaymentMethodLabel, paymentMethod);
        selectNextButton();
    }

    /**
     * Verify Payment method options
     * @throws Exception
     */
    private void verifyPaymentMethodOptions() throws Exception {
        Logger.logAction("Verify Payment method options");
        List<WebElement> paymentMethodElements = getOptionsFromScreen();
        List<Enum> paymentMethodList = Arrays.asList(paymentMethodOptions.values());
        compareElementTextsWithList(paymentMethodElements, paymentMethodList);
    }

    /**
     * Select Did you use another payment method as - Another credit card
     */
    @QAFTestStep
    @Then("Verify Did you use another Payment method screen and select - Another credit card")
    public void verifyAndSelectDidYouUseAnotherPaymentMethodAsAnotherCreditCard() throws Exception {
        verifyAndSelectDidYouUseAnotherPaymentMethod(paymentMethodOptions.AnotherCreditCard.toString());
    }

    /**
     * Select Did you use another payment method as - No, only this BMO credit card
     */
    @QAFTestStep
    @Then("Verify Did you use another Payment method screen and select - BMOCreditCard")
    public void verifyAndSelectDidYouUseAnotherPaymentMethodAsBMOCreditCard() throws Exception {
        verifyAndSelectDidYouUseAnotherPaymentMethod(paymentMethodOptions.BMOCreditCard.toString());
    }

    /**
     * Select Did you use another payment method as -Debit card
     */
    @QAFTestStep
    @Then("verify Did you use another Payment method screen and select - DebitCard")
    public void verifyAndSelectDidYouUseAnotherPaymentMethodAsDebitCard() throws Exception {
        verifyAndSelectDidYouUseAnotherPaymentMethod(paymentMethodOptions.DebitCard.toString());
    }

    /**
     * Select Did you use another payment method as - Cash
     */
    @QAFTestStep
    @Then("verify Did you use another Payment method screen and select - Cash")
    public void verifyAndSelectDidYouUseAnotherPaymentMethodAsCash() throws Exception {
        verifyAndSelectDidYouUseAnotherPaymentMethod(paymentMethodOptions.Cash.toString());
    }

    /**
     * Verify Do you have documentation screen and select next
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Do you have documentation screen and select \"(.+)\"")
    public void verifyDoYouHaveDocumentationScreenAndProceed(String doYouHaveDocumentationOption) throws Exception {
        Logger.logAction("Verify Do you have documentation screen and select next");
        String documentationHeadsUpMessageFromScreen;

        waitForElementToLoadByLocator(doYouHaveDocumentationTitleLocator);
        clickButtonByLabel(doYouHaveDocumentationOption);

        if(doYouHaveDocumentationOption.equalsIgnoreCase(yesButtonLabel.toLowerCase())){
            refreshDOM();
            documentationHeadsUpMessageFromScreen = getWebElementText(doYouHaveDocumentationHeadsUpMessageLocator);
            Assert.assertTrue(documentationHeadsUpMessageFromScreen.contains(doYouHaveDocumentationHeadsUpMessage), String.format("Do you have documentation Heads-up message : (`%s`), is not displayed as expected on screen: (`%s`)", doYouHaveDocumentationHeadsUpMessage, documentationHeadsUpMessageFromScreen));
        }
        selectNextButton();
    }

    /**
     * Select Do you have documentation like a receipt as Yes
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Do you have documentation screen and select - Yes, and Verify Heads Up text")
    public void selectDoYouHaveDocumentationOptionAsYes() throws Exception {
        verifyDoYouHaveDocumentationScreenAndProceed(yesButtonLabel);
    }

    /**
     * Verify unable to dispute flow window and dismiss
     */
    @QAFTestStep
    @Then("Verify unable to dispute flow window and dismiss")
    public void verifyUnableToDisputeScreenAndDismiss() throws Exception {
        Logger.logAction("Verify unable to dispute flow window and dismiss");
        String chatWithUsMessageFromScreen, contactNumberFromScreen, clientsWhoAreDeafMessageFromScreen, outSideNorthAmericaMessageFromScreen;

        waitForElementToLoadByLocator(unableToProceedDisputeMessageLocator);
        chatWithUsMessageFromScreen = getWebElementText(toChatWithUsMessageLocator);
        Assert.assertTrue(chatWithUsMessageFromScreen.contains(toChatWithUsMessage), String.format("To Chat with us... message text: (`%s`), is not displayed as expected on screen: (`%s`)", chatWithUsMessageFromScreen, toChatWithUsMessage));

        contactNumberFromScreen = getWebElementText(contactNumberLocator);
        Assert.assertTrue(contactNumberFromScreen.contains(contactNumber), String.format("Contact Number... displayed on screen: (`%s`), is not displayed as expected on screen: (`%s`)", contactNumberFromScreen, contactNumber));

        clientsWhoAreDeafMessageFromScreen = getWebElementText(clientsWhoAreDeafOrHardOfHearingMessageLocator);
        Assert.assertTrue(clientsWhoAreDeafMessageFromScreen.contains(clientsWhoAreDeafOrHardOfHearingMessage), String.format("For clients who are deaf...message displayed on screen: (`%s`), is not displayed as expected on screen: (`%s`)", clientsWhoAreDeafMessageFromScreen, clientsWhoAreDeafOrHardOfHearingMessage));

        outSideNorthAmericaMessageFromScreen = getWebElementText(outsideNorthAmericaMessageLocator);
        Assert.assertTrue(outSideNorthAmericaMessageFromScreen.contains(outsideNorthAmericaMessage), String.format("Outside North America... message displayed on screen: (`%s`), is not displayed as expected on screen: (`%s`)", outSideNorthAmericaMessageFromScreen, outsideNorthAmericaMessage));

        scrollAndSelectButtonByName(okayButtonLabel);
    }

    /**
     * Verify Do you have documentation for Charged wrong amount screen and select no
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Do you have documentation screen for charged wrong amount and select - No")
    public void verifyDoYouHaveDocumentationScreenForWrongAmountAndSelectNo() throws Exception {
        Logger.logAction("Verify Do you have documentation for Charged wrong amount screen and select no");
        waitForElementToLoadByLocator(doYouHaveDocForWrongAmountLocator);
        clickButtonByLabel(noButtonLabel);
        dispute.addDisputeFormDetails(doYouHaveDocForWrongAmountLabel, noButtonLabel);
        selectNextButton();
    }

    /**
     * Verify Do you have documentation for Charged wrong amount screen and select Yes
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Do you have documentation screen for charged wrong amount and select - Yes")
    public void verifyDoYouHaveDocumentationScreenForChargedWrongAmountAndSelectYes() throws Exception {
        Logger.logAction("Verify Do you have documentation for Charged wrong amount screen and select Yes");
        waitForElementToLoadByLocator(doYouHaveDocForWrongAmountLocator);
        clickButtonByLabel(yesButtonLabel);
        dispute.addDisputeFormDetails(doYouHaveDocForWrongAmountLabel, yesButtonLabel);
    }

    /**
     * Enters $ Amount to receipt amount field
     * @param amount - $ amount value to set to amount field
     * @throws Exception
     */
    @QAFTestStep
    @Then("Enter amount \"(.+)\" in receipt amount and select next")
    public void enterReceiptAmount(String amount) throws Exception {
        Logger.logAction(String.format("Enter $ - %s amount to receipt amount field", amount));
        enterTextByLabel(receiptAmountLabel, amount.replace(".", ""), 1);
        dispute.addDisputeFormDetails(receiptAmountLabel, "$" + amount);
        hideKeyboard();
        selectNextButton();
    }

    /**
     * Confirm the transaction list screen is displayed
     * @throws Exception
     */
    @QAFTestStep
    @Then("Confirm the transaction list screen is displayed")
    public void confirmTransactionListScreenIsDisplayed() throws Exception {
        Logger.logAction("Confirm transaction list screen is displayed");
        transactionList.waitForTransactionListScreenToLoad();
        String filterTransactionsText = getElementTextByXPath(transactionList.filterTransactionsLocator);
        Assert.assertTrue(filterTransactionsText.contains(filterText), String.format("Transaction filter text  (`%s`), does not match with expected text:(`%s`)", filterTransactionsText, filterText));
    }

    /**
     * Verify error message for - Have you contacted the merchant - No
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify error for have you contacted the merchant question No")
    public void verifyErrorForHaveYouContactedMerchantQuestionNo() throws Exception {
        verifyErrorForGivenQuestion(haveYouContactedMerchantLabel, haveYouContactedMerchantLabelLocator ,disputeErrorMessages.oopsYouNeedToMakeSelectionError.toString());
        selectHaveYouContactedMerchantQuestionAsNo();
    }

    /**
     * Verify error message for - Have you contacted the merchant - Yes
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify error for have you contacted the merchant question Yes")
    public void verifyErrorForHaveYouContactedMerchantQuestionYes() throws Exception {
        verifyErrorForGivenQuestion(haveYouContactedMerchantLabel, haveYouContactedMerchantLabelLocator ,disputeErrorMessages.oopsYouNeedToMakeSelectionError.toString());
        selectHaveYouContactedMerchantQuestionAsYes();
    }

    /**
     * Verify error message for - Have you already cancelled your credit card?
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify error for have you already cancelled credit card and proceed")
    public void verifyErrorForHaveYouAlreadyCancelledCreditCard() throws Exception {
        verifyErrorForGivenQuestion(haveYouAlreadyCancelledCreditCardLabel,haveYouAlreadyCancelledCreditCardLocator ,disputeErrorMessages.oopsYouNeedToMakeSelectionError.toString());
        selectHaveYouAlreadyCancelledCreditCardQuestionAndProceed(yesButtonLabel);
    }

    /**
     * Verify error message for given question
     * @param question - Dispute question to Verify error message
     * @param locator - locator of the element/title for wait purpose
     * @param errorExpected - Expected error message
     * @throws Exception
     */
    private void verifyErrorForGivenQuestion(String question, String locator, String errorExpected) throws Exception {
        Logger.logAction(String.format("Verify error message for given question - %s", question));
        waitForElementToLoadByLocator(locator);
        selectNextButton();
        refreshDOM();
        String errorActual = getElementTextByXPath(errorMessageLocator);
        Assert.assertEquals(errorActual, errorExpected, String.format("%s - error message (`%s`), is not matching with expected message:(`%s`)", question, errorExpected, errorActual));
    }

    /**
     * Verify error for What date did you make the cancellation? question
     */
    @QAFTestStep
    @Then("Verify error for What date did you make the cancellation question")
    public void verifyErrorForDateOfCancellationCalendar() throws Exception {
        verifyErrorForGivenQuestion(whatDateDidYouMakeCancellationLabel, whatDateLabelLocator, disputeErrorMessages.oopsYouNeedToMakeSelectionError.toString());
        selectDateFromCalendarDefaultBackToThreeMonths();
        selectNextButton();
    }

    /**
     * Verify error for What was your method of cancellation question
     */
    @QAFTestStep
    @Then("Verify error for What was your method of cancellation question")
    public void verifyErrorForMethodOfCancellation() throws Exception {
        verifyErrorForGivenQuestion(methodOfCancellationLabel, methodOfCancellationLabelLocator, disputeErrorMessages.oopsYouNeedToMakeSelectionError.toString());
        verifyAndSelectMethodOfCancellationMethodAsOnline();
    }

    /**
     * Verify error for Do you have proof of cancellation question
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify error for Do you have proof of cancellation question")
    public void verifyErrorForProofOfCancellation() throws Exception {
        verifyErrorForGivenQuestion(proofOfCancellation, proofOfCancellationLocator, disputeErrorMessages.oopsYouNeedToMakeSelectionError.toString());
        selectDoYouHaveProofOfCancellationAsNo();
    }

    /**
     * Verify error for how have you attempted to resolve situation question
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify error for How have you attempted to resolve the situation with them so far question")
    public void verifyErrorForHowHaveYouAttemptedToResolveSituation() throws Exception {
        verifyErrorForGivenQuestion(howHaveYouAttemptedLabel, howHaveYouAttemptedLabelLocator, disputeErrorMessages.oopsYouNeedToGiveSomeDetailsError.toString());
        enterMessageToHowHaveYouAttemptedField(genericMessage);
    }

    /**
     * Verify error for What was expected but not provided question
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify error for What was expected but not provided question")
    public void verifyErrorForWhatWasExpectedButNotProvided() throws Exception {
        verifyErrorForGivenQuestion(whatWasExpectedLabel, whatWasExpectedLabelLocator, disputeErrorMessages.oopsYouNeedToGiveSomeDetailsError.toString());
        enterWhatWasExpectedButNotProvidedAndSubmitMessage(genericMessage);
    }

    /**
     * Verify error for What date did you expect the delivery or service question
     */
    @QAFTestStep
    @Then("Verify error for What date did you expect the delivery or service question")
    public void verifyErrorForDateOfDeliveryCalendar() throws Exception {
        verifyErrorForGivenQuestion(whatDateDidYouExpectDeliveryLabel, whatDateDidYouExpectDeliveryLabelLocator, disputeErrorMessages.oopsYouNeedToMakeSelectionError.toString());
        selectDateFromCalendarDefaultBackToThreeMonths();
        selectNextButton();
    }

    /**
     * Verify error for Did you use another payment method question
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify error for Did you use another payment method question")
    public void verifyErrorForDidYouAnotherPaymentMethod() throws Exception {
        verifyErrorForGivenQuestion(didYouUseAnotherPaymentMethodLabel, didYouUseAnotherPaymentMethodLabelLocator, disputeErrorMessages.oopsYouNeedToMakeSelectionError.toString());
        verifyAndSelectDidYouUseAnotherPaymentMethodAsAnotherCreditCard();
    }

    /**
     * Verify error for Do you have documentation question, for wrong amount charged. Heads up text not shown hence not verified
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify error for Do you have documentation question and select Yes")
    public void verifyErrorForDoYouHaveDocumentationForChargedWrongAmountAndSelectYes() throws Exception {
        verifyErrorForGivenQuestion(doYouHaveDocumentationTitle, doYouHaveDocumentationTitleLocator, disputeErrorMessages.oopsYouNeedToMakeSelectionError.toString());
        verifyDoYouHaveDocumentationScreenForChargedWrongAmountAndSelectYes();
    }

    /**
     * Verify error for Do you have documentation question and select Yes after verifying inline error.
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify error for Do you have documentation question and select Yes, and Verify Heads Up text")
    public void verifyErrorForDoYouHaveDocumentationAndSelectYes() throws Exception {
        verifyErrorForGivenQuestion(doYouHaveDocumentationTitle, doYouHaveDocumentationTitleLocator, disputeErrorMessages.oopsYouNeedToMakeSelectionError.toString());
        selectDoYouHaveDocumentationOptionAsYes();
    }

    /**
     * Verify error for receipt amount
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify error for receipt amount")
    public void verifyErrorForReceiptAmount() throws Exception {
        String tempAmount = "10.10";
        verifyErrorForGivenQuestion(doYouHaveDocumentationTitle, doYouHaveDocumentationTitleLocator, disputeErrorMessages.oopsYouNeedToEnterAnAmountError.toString());
        enterReceiptAmount(tempAmount);
    }

    /**
     * Verify error for Please describe your dispute with the merchant in as much detail as possible question
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify error for Please describe your dispute with the merchant in as much detail as possible question")
    public void verifyErrorForPleaseDescribeYourDisputeWithMerchant() throws Exception {
        verifyErrorForGivenQuestion(describeYourDetailsWithMerchantLabel , describeYourDetailsWithMerchantLabelLocator, disputeErrorMessages.oopsYouNeedToGiveSomeDetailsError.toString());
        enterMessageToDescribeYourDisputeWithMerchantField(genericMessage);
    }

    /**
     * Verify error for What date did you expect the delivery or service question
     */
    @QAFTestStep
    @Then("Verify error for What date did you attempt a resolution question")
    public void verifyErrorForWhatDateDidYouAttemptResolution() throws Exception {
        verifyErrorForGivenQuestion(whatDateDidYouAttemptResolution, whatDateDidYouAttemptResolutionLocator, disputeErrorMessages.oopsYouNeedToMakeSelectionError.toString());
        selectDateFromCalendarDefaultBackToThreeMonths();
        selectNextButton();
    }

    /**
     * To Select a random date from any of the calendars in Dispute Forms
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select a random yet valid calendar date")
    public void selectDateFromCalendarDefaultBackToThreeMonths() throws Exception {
        Logger.logAction("Randomly deciding a calendar date to select from previous months");
        selectDateFromCalendarBackToGivenMonths(3);
    }
}

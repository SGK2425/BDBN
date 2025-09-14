package com.quantum.steps.ui.dispute;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.common.CommonFunctionsMobile;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.testng.Assert;

public class ReviewScreen extends PageObject_Base {

    //declaration - static Texts and labels
    private String confirmLeave = "yes, leave";
    private String confirmStay = "no, stay";

    protected static String reviewScreenTitle = "Take a minute to review your dispute";
    protected static String transactionDetailsTitle ="Transaction details";
    protected static String transactionAmount = "Transaction amount:";
    protected static String merchantName = "Merchant name:";
    protected static String transactionDate = "Transaction date:";
    protected static String postedDate = "Posted date:";
    protected static String creditCardCharged = "Credit card charged:";
    protected static String reasonForDispute = "What is the reason for this dispute?";
    protected static String submitDisputeLabel = "submit dispute";
    protected static String confirmMessage = "I confirm that the info I've provided is accurate, and understand that BMO may use it to process a dispute claim.";
    protected static String progressDescription = "progressAriaDescription";
    protected static String editButton = "EDIT";

    // Transaction Details locator
    public static String transactionDetailsTitleLocator = String.format("//*[%s='%s']", CommonFunctionsMobile.idType, transactionDetailsTitle);
    public static String transactionAmountLocator = String.format("%s/following-sibling::*[1]", transactionDetailsTitleLocator);
    public static String merchantNameLocator = String.format("%s/following-sibling::*[2]", transactionDetailsTitleLocator);
    public static String transactionDateLocator = String.format("%s/following-sibling::*[3]", transactionDetailsTitleLocator);
    public static String postedDateLocator = String.format("%s/following-sibling::*[4]", transactionDetailsTitleLocator);
    public static String creditCardChargedLocator = String.format("%s/following-sibling::*[5]", transactionDetailsTitleLocator);
    public static String progressDescriptionLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.valueType, progressDescription);


    public static String disputeReasonSelectedLocator = String.format("(//*[contains(%s,'%s')]/following-sibling::*)[2]", CommonFunctionsMobile.idType, reasonForDispute);
    public static String reviewScreenTitleLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, reviewScreenTitle);
    public static String cancelButtonLocator = String.format("(//*[contains(%s,'%s')]/parent::*)/parent::*/following-sibling::*/descendant::%s", CommonFunctionsMobile.idType, submitDisputeLabel, CommonFunctionsMobile.buttonClassLocator);


    /**
     * Verify dispute review screen is displayed
     * @throws Exception
     */
    @QAFTestStep
    @Then("Dispute review screen is displayed")
    public void waitForDisputeReviewScreenToLoad() throws Exception {
        Logger.logAction("Wait for Dispute Review Screen to load");
        verifyEditOptionAvailableOnReviewScreen();
    }

    /**
     * verify submitted transaction details under review screen
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify all the dispute details displayed under review screen")
    public void verifyReviewScreenDisputeDetails() throws Exception {
        Logger.logAction("Verify transaction details from review screen");
        waitForDisputeReviewScreenToLoad();

        // ************************* Create the Dispute object with Transaction Details / Reasons and Dispute Form Details *************************
        addToDisputeObject();
        // ******************************************************************************************************************************************

        // Dispute Index is the dispute number # to select from the Object
        int disputeIndex = ((JSONArray) dispute.getAllDisputes().get(dispute.disputes)).size() - 1;
        Logger.logComment(String.format("Total number of disputes submitted in this Thread '%d'. We shall get the latest dispute submitted i.e index '%d'", (disputeIndex + 1), disputeIndex));

        // JSONObject to get dispute transaction details
        JSONObject disputeObj;
        disputeObj = dispute.getDisputeDetailsByIndex(disputeIndex);
        verifyReviewScreenDisputeTransactionDetails(disputeObj);

        // Reusing the same JSONObject to get dispute reason and details
        disputeObj = (JSONObject) dispute.getDisputeDetailsByIndex(disputeIndex).get(dispute.getDisputeReasonAndDetailsKey());
        verifyReviewScreenDisputeReasonAndDetails(disputeObj);
    }

    /**
     * Use this to add tranaction and dispute details to Dispute Object. Each time this method is called, an entry is added to Dispute Object.
     * @throws Exception
     */
    private void addToDisputeObject() throws Exception {
        Logger.logComment("Creating the Dispute Object");
        JSONObject disputeObj;
        disputeObj = dispute.addDisputeDetails(dispute.getAmount(), dispute.getMerchantName(), dispute.getTransactionDate(), dispute.getPostedDate(), dispute.getCreditCardCharged(),
                dispute.isTxnDisputable(), dispute.getDisputeReasonsAndDetailsDataObject());
        dispute.createDisputeObject(disputeObj);

        Logger.logComment("Dispute Object: " + dispute.getAllDisputes());
    }

    /**
     * Verify review screen is displayed
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify review screen is displayed")
    public void verifyReviewScreenIsDisplayed() throws Exception {
        Logger.logAction("Verify review screen is displayed");
        waitForDisputeReviewScreenToLoad();
    }

    /**
     * Verify review screen is displayed and exit from the dispute flow
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify review screen is displayed and exit from the dispute flow")
    public void verifyReviewScreenAndExitFromDisputeFlow() throws Exception {
        Logger.logAction("Verify review screen is displayed and exit from the dispute flow");
        waitForDisputeReviewScreenToLoad();
        exitFromDisputeFlow();
    }

    /**
     * Exit from the dispute flow
     * @throws Exception
     */
    @QAFTestStep
    @Then("Exit from the dispute flow")
    public void exitFromDisputeFlow() throws Exception {
        Logger.logAction("Exit from the dispute flow");
        scrollToFindElementByLabel(submitDisputeLabel);
        scrollDown(1);
        clickElementByXPath(cancelButtonLocator);
        common.scrollAndClickButtonByLabel(confirmLeave);
    }

    /**
     * Verify the Dispute Transaction Details in Review Screen by using Dispute Object
     * @param disputeObj dispute transaction object
     * @throws Exception
     */
    private void verifyReviewScreenDisputeTransactionDetails(JSONObject disputeObj) throws Exception {

        String txnAmount, txnMerchantName, txnDate, txnPostedDate, txnCreditCardCharged;
        printDOMtoLog();
        txnAmount = verifyAndGetTransactionDetailOnScreen(getElementText(transactionAmountLocator), transactionAmount);
        Assert.assertEquals(txnAmount, disputeObj.get(dispute.getAmountKey()), String.format("Transaction amount displayed on screen: (`%s`), is not matching with: (`%s`)", txnAmount, disputeObj.get(dispute.getAmountKey())));

        txnMerchantName = verifyAndGetTransactionDetailOnScreen(getElementText(merchantNameLocator), merchantName);
        Assert.assertTrue(txnMerchantName.trim().equalsIgnoreCase(disputeObj.get(dispute.getMerchantNameKey()).toString()), String.format("Merchant name displayed on screen: (`%s`), is not matching with: (`%s`)", txnMerchantName, disputeObj.get(dispute.getMerchantNameKey())));

        txnDate = verifyAndGetTransactionDetailOnScreen(getElementText(transactionDateLocator), transactionDate);
        Assert.assertTrue(txnDate.trim().equalsIgnoreCase(disputeObj.get(dispute.getTransactionDateKey()).toString()), String.format("Transaction date displayed on screen: (`%s`), is not matching with: (`%s`)", txnDate, disputeObj.get(dispute.getTransactionDateKey())));

        txnPostedDate = verifyAndGetTransactionDetailOnScreen(getElementText(postedDateLocator), postedDate);
        Assert.assertTrue(txnPostedDate.trim().equalsIgnoreCase(disputeObj.get(dispute.getPostedDateKey()).toString()), String.format("Posted date displayed on screen: (`%s`), is not matching with: (`%s`)", txnPostedDate, disputeObj.get(dispute.getPostedDateKey())));

        txnCreditCardCharged = verifyAndGetTransactionDetailOnScreen(getElementText(creditCardChargedLocator), creditCardCharged);
        Assert.assertTrue(txnCreditCardCharged.trim().equalsIgnoreCase(disputeObj.get(dispute.getCreditCardChargedKey()).toString()), String.format("Credit card charged displayed on screen: (`%s`), is not matching with: (`%s`)", txnCreditCardCharged, disputeObj.get(dispute.getCreditCardChargedKey())));
    }

    /**
     * Verify transaction detail labels are shown on screen and get their values. Eg. transaction data / posted date / merchant name etc
     * @param transactionDetailOnScreen - screen details obtained via locator
     * @param transactionDetailExpected - expected labels
     * @return value of the labels . E.g value of transaction data / posted date / merchant name etc
     * @throws Exception
     */
    private String verifyAndGetTransactionDetailOnScreen(String transactionDetailOnScreen, String transactionDetailExpected) throws Exception {
        Logger.logAction(String.format("Verify if transaction detail label '%s' exists and get its value", transactionDetailExpected));
        Logger.logComment(String.format("On screen details found as '%s'", transactionDetailOnScreen));

        String transactionDetailValue;
        Assert.assertTrue(transactionDetailOnScreen.contains(transactionDetailExpected), String.format("On screen details '%s' does NOT contain expected detail label '%s'", transactionDetailOnScreen, transactionDetailExpected));
        transactionDetailValue = getPartialStringByDelimiterByIndex(transactionDetailOnScreen, ": ", 1);

        return transactionDetailValue;
    }

    /**
     * Verify the Dispute Reasons and Details in Review Screen by using Dispute Object
     * @param disputeReasonObj dispute reason and details object
     * @throws Exception
     */
    private void verifyReviewScreenDisputeReasonAndDetails(JSONObject disputeReasonObj) throws Exception {
        Logger.logAction(String.format("Verifying details on screen vs dispute object for details: %s", disputeReasonObj));
        Logger.logComment(String.format("There are %d number of details that we will now verify including reason of dispute", disputeReasonObj.keySet().size()));

        scrollToFindElement(disputeReasonSelectedLocator);
        String disputeReasonFromScreen = getElementTextByXPath(disputeReasonSelectedLocator);
        Assert.assertEquals(disputeReasonFromScreen, disputeReasonObj.get(dispute.reason),
                String.format("Reason for dispute DO NOT match. \nOn Screen: %s\nExpected from object: %s", disputeReasonFromScreen, disputeReasonObj.get(dispute.reason)));

        // Iterate the keySet of dispute reason and details object to verify reason details on screen
        for (Object key : disputeReasonObj.keySet()) {

            // Ignore the 'reason' key since it is already verified above.
            if (!key.toString().equalsIgnoreCase(dispute.reason)) {
                String expectedQuestion = key.toString();
                String expectedAnswer = disputeReasonObj.get(key).toString();
                String onScreenAnswer;

                // To verify that the question is found
                Logger.logComment(String.format("Scrolling to find Dispute Question: %s", expectedQuestion));
                scrollUp(1);
                scrollToFindElementByLabel(expectedQuestion);
                Logger.logComment(String.format("Found Dispute Question: %s", expectedQuestion));

                // To verify that the answer or information given is found
                String onScreenAnswerLocator = String.format("(//*[contains(%s,'%s')]/following-sibling::*)[2]", CommonFunctionsMobile.idType, expectedQuestion);
                Logger.logComment(String.format("Verifying Dispute Answer: %s", expectedAnswer));
                scrollToFindElement(onScreenAnswerLocator);
                onScreenAnswer = getElementTextByXPath(onScreenAnswerLocator);

                Assert.assertEquals(onScreenAnswer, expectedAnswer,
                        String.format("Dispute Answer / Information DOES NOT match. \nOn Screen: %s\nExpected from object: %s", onScreenAnswer, expectedAnswer));
            }
        }
    }

    /**
     * Submit dispute using 'Submit this dispute' button on review screen
     * @throws Exception
     */
    @QAFTestStep
    @Then("Submit dispute form")
    public void submitDisputeForm() throws Exception {
        Logger.logAction("Submit dispute form");
        common.scrollAndClickButtonByLabel(confirmMessage);
        common.scrollAndClickButtonByLabel(submitDisputeLabel);
        confirmationDispute.waitForDisputeConfirmationScreen();
    }

    /**
     * Edit Have you contacted the merchant question for did not authorise reason to Yes
     * @throws Exception
     */
    @QAFTestStep
    @Then("Edit - Have you contacted the merchant question for did not authorise reason to Yes")
    public void editHaveYouContactedTheMerchantForDidNotAuthorizeToYes() throws Exception {
        Logger.logAction("Edit & select - 'Have you contacted the merchant' question to Yes for - Did not authorise reason");
        waitForDisputeReviewScreenToLoad();
        selectQuestionForEditAndNavigateToScreen(disputeForm.haveYouContactedMerchantLabel);
        disputeForm.selectHaveYouContactedMerchantQuestionAsYes();
        navigateToReviewScreen();
    }

    /**
     * Edit Have you contacted the merchant question for did not authorise reason to No
     * @throws Exception
     */
    @QAFTestStep
    @Then("Edit - Have you contacted the merchant question for did not authorise reason to No")
    public void editHaveYouContactedTheMerchantForDidNotAuthorizeToNo() throws Exception {
        Logger.logAction("Edit & select - 'Have you contacted the merchant' question to No for did not authorise reason");
        waitForDisputeReviewScreenToLoad();
        selectQuestionForEditAndNavigateToScreen(disputeForm.haveYouContactedMerchantLabel);
        disputeForm.selectHaveYouContactedMerchantQuestionAsNo();
        navigateToReviewScreen();
    }

    /**
     * Edit - Have you contacted the merchant question and select Yes
     * @throws Exception
     */
    @QAFTestStep
    @Then("Edit - Have you contacted the merchant question and select Yes")
    public void editHaveYouContactedTheMerchantAndSelectYes() throws Exception {
        Logger.logAction("Edit - Have you contacted the merchant question and select Yes");
        selectQuestionForEditAndNavigateToScreen(disputeForm.haveYouContactedMerchantLabel);
        disputeForm.selectHaveYouContactedMerchantQuestionAsYes();
        navigateToReviewScreen();
    }

    /**
     * Edit Have you contacted the merchant question and Select No
     * @throws Exception
     */
    @QAFTestStep
    @Then("Edit - Have you contacted the merchant question and select No")
    public void editHaveYouContactedTheMerchantAndSelectNo() throws Exception {
        Logger.logAction("Edit - Have you contacted the merchant question and select No");
        selectQuestionForEditAndNavigateToScreen(disputeForm.haveYouContactedMerchantLabel);
        disputeForm.selectHaveYouContactedMerchantQuestionAsNo();
        navigateToReviewScreen();
    }

    /**
     * Navigate to review screen from any given sub-question on dispute form
     * @throws Exception
     */
    @QAFTestStep
    @Then("Navigate to dispute review screen")
    public void navigateToReviewScreen() throws Exception {
        Logger.logAction("Navigate to dispute review screen by selecting next button");
        int screenSteps = 1;
        scrollToFindElement(progressDescriptionLocator);
        //repeat loop and select next button until all the sub-questions of dispute flow are selected
        while(!getElementTextByXPath(progressDescriptionLocator).equals("100%") && screenSteps <= 5){
            waitForElementToLoadByLocator(CommonFunctionsMobile.nextLocator);
            disputeForm.selectNextButton();
            refreshDOM();
            screenSteps++;
        }
        //After reaching to last step prior to review screen, needs one more click 'next' to move to review screen
        if(!(isElementExistsOnScreenByText(reviewScreenTitle))){
            disputeForm.selectNextButton();
        }
    }

    /**
     * Edit any additional information question and navigate back to review screen
     * @throws Exception
     */
    @QAFTestStep
    @Then("Edit - Any additional information that will help us resolve this dispute question")
    public void editAnyAdditionalInformationQuestion() throws Exception {
        Logger.logAction("Edit any additional information question");
        selectQuestionForEditAndNavigateToScreen(disputeForm.anyAdditionalInfoLabel);
        disputeForm.verifyAnyAdditionalInfoScreenAndSubmitMessage(disputeForm.genericMessage);
    }

    /**
     * Select Edit and navigate to screen for any given question
     * @param questionLabel - Dispute question label for edit selection
     * @throws Exception
     */
    public void selectQuestionForEditAndNavigateToScreen(String questionLabel) throws Exception {
        Logger.logAction(String.format("Select edit for - '%s' question and navigate to corresponding screen", questionLabel));
        String questionEditLocator = String.format("(//*[contains(%s,'%s')]/following-sibling::*)[1]", CommonFunctionsMobile.idType, questionLabel);
        scrollToFindElementByLabel(questionLabel);
        clickElementByXPath(questionEditLocator);
        String questionLabelLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, questionLabel);
        waitForElementToLoadByLocator(questionLabelLocator, AutomationData.WAIT_TIME_10_MS);
    }

    /**
     * Edit What date did you make the cancellation question question and navigate back to review screen
     * @throws Exception
     */
    @QAFTestStep
    @Then("Edit - What date did you make the cancellation question")
    public void editWhatDateDidYouMakeCancellationQuestion() throws Exception {
        Logger.logAction("Edit What date did you make the cancellation question");
        selectQuestionForEditAndNavigateToScreen(disputeForm.whatDateDidYouMakeCancellationLabel);
        disputeForm.selectDateFromCalendarBackToGivenMonths(4);
        navigateToReviewScreen();
    }

    /**
     * Edit - What was your method of cancellation
     * @param cancellationMethod - Cancellation method (Email/Phone/Online)
     * @throws Exception
     */
    @QAFTestStep
    @Then("Edit - What was your method of cancellation to \"(.+)\"")
    public void editCancellationMethod(String cancellationMethod) throws Exception{
        Logger.logAction(String.format("Edit - What was your method of cancellation and select - %s", cancellationMethod));
        selectQuestionForEditAndNavigateToScreen(disputeForm.methodOfCancellationLabel);
        disputeForm.verifyAndSelectMethodOfCancellation(cancellationMethod);
        navigateToReviewScreen();
    }

    /**
     * Edit - What was your method of cancellation and select - Email
     * @throws Exception
     */
    @QAFTestStep
    @Then("Edit - What was your method of cancellation and select - Email")
    public void editCancellationMethodAsEmail() throws Exception {
        Logger.logAction("Edit & Select - What was your method of cancellation - 'Email'");
        editCancellationMethod(DisputeTransaction.cancellationMethodOptions.Email.toString());
    }

    /**
     * Edit - What was your method of cancellation and select - Online
     * @throws Exception
     */
    @QAFTestStep
    @Then("Edit - What was your method of cancellation and select - Online")
    public void editCancellationMethodAsOnline() throws Exception {
        Logger.logAction("Edit & Select - What was your method of cancellation - 'Online'");
        editCancellationMethod(DisputeTransaction.cancellationMethodOptions.Online.toString());
    }

    /**
     * Edit - What was your method of cancellation and select - Phone
     * @throws Exception
     */
    @QAFTestStep
    @Then("Edit - What was your method of cancellation and select - Phone")
    public void editCancellationMethodAsPhone() throws Exception {
        Logger.logAction("Edit & Select - What was your method of cancellation - 'Phone'");
        editCancellationMethod(DisputeTransaction.cancellationMethodOptions.Phone.toString());
    }

    /**
     * Edit - What was your method of cancellation and select - Other
     * @throws Exception
     */
    @QAFTestStep
    @Then("Edit - What was your method of cancellation and select - Other")
    public void editCancellationMethodAsOther() throws Exception{
        Logger.logAction("Edit & Select - What was your method of cancellation - 'Other'");
        selectQuestionForEditAndNavigateToScreen(disputeForm.methodOfCancellationLabel);
        disputeForm.verifyAndSelectMethodOfCancellationMethodAsOther();
        navigateToReviewScreen();
    }

    /**
     * Edit - Do you have proof of cancellation question and select No
     * @throws Exception
     */
    @QAFTestStep
    @Then("Edit - Do you have proof of cancellation question as No")
    public void selectDoYouHaveProofOfCancellationEditAsNo() throws Exception {
        Logger.logAction("Edit - Do you have proof of cancellation question");
        selectQuestionForEditAndNavigateToScreen(disputeForm.proofOfCancellation);
        disputeForm.selectDoYouHaveProofOfCancellationAsNo();
    }

    /**
     * Edit - What date did you expect the delivery or service question
     * @throws Exception
     */
    @QAFTestStep
    @Then("Edit - What date did you expect the delivery or service question")
    public void editWhatDateDidYouExpectTheDeliveryORService() throws Exception {
        Logger.logAction("Edit - What date did you expect the delivery or service question");
        selectQuestionForEditAndNavigateToScreen(disputeForm.whatDateDidYouExpectDeliveryLabel);
        disputeForm.selectDateFromCalendarBackToGivenMonths(4);
        navigateToReviewScreen();
    }

    /**
     * Edit - How have you attempted to resolve the situation with them so far question
     * @throws Exception
     */
    @QAFTestStep
    @Then("Edit - How have you attempted to resolve the situation with them so far question")
    public void editHowHaveYouAttemptedToResolveTheSituation() throws Exception {
        Logger.logAction("Edit - How have you attempted to resolve the situation with them so far question");
        selectQuestionForEditAndNavigateToScreen(disputeForm.howHaveYouAttemptedLabel);
        disputeForm.enterMessageToHowHaveYouAttemptedField(disputeForm.genericMessage);
        navigateToReviewScreen();
    }

    /**
     * Edit - What was expected but not provided question
     * @throws Exception
     */
    @QAFTestStep
    @Then("Edit - What was expected but not provided question")
    public void editWhatWasExpectedButNotProvided() throws Exception {
        Logger.logAction("Edit - What was expected but not provided question");
        selectQuestionForEditAndNavigateToScreen(disputeForm.whatWasExpectedLabel);
        disputeForm.enterWhatWasExpectedButNotProvidedAndSubmitMessage(disputeForm.genericMessage);
        navigateToReviewScreen();
    }

    /**
     * Edit - Did you use another payment method question
     * @param paymentMethod - Payment method option to select
     * @throws Exception
     */
    private void editDidYouUseAnotherPaymentMethod(String paymentMethod) throws Exception {
        Logger.logAction(String.format("Edit - Did you use another payment method question as - %s", paymentMethod));
        selectQuestionForEditAndNavigateToScreen(disputeForm.didYouUseAnotherPaymentMethodLabel);
        disputeForm.verifyAndSelectDidYouUseAnotherPaymentMethod(paymentMethod);
        navigateToReviewScreen();
    }

    /**
     * Edit - Did you use another payment method question as - Debit Card
     * @throws Exception
     */
    @QAFTestStep
    @Then("Edit - Did you use another payment method question as - Debit card")
    public void editDidYouUseAnotherPaymentMethodAsDebitCard() throws Exception {
        Logger.logAction(String.format("Edit & Select - Did you use another payment method to 'Debit card'"));
        editDidYouUseAnotherPaymentMethod(DisputeTransaction.paymentMethodOptions.DebitCard.toString());
    }

    /**
     * Edit - Did you use another payment method question as - BMO credit card
     * @throws Exception
     */
    @QAFTestStep
    @Then("Edit - Did you use another payment method question as - BMO credit card")
    public void editDidYouUseAnotherPaymentMethodAsBMOCreditCard() throws Exception {
        Logger.logAction(String.format("Edit & Select - Did you use another payment method to 'BMO credit card'"));
        editDidYouUseAnotherPaymentMethod(DisputeTransaction.paymentMethodOptions.BMOCreditCard.toString());
    }

    /**
     * Edit - Did you use another payment method question as - Cash
     * @throws Exception
     */
    @QAFTestStep
    @Then("Edit - Did you use another payment method question as - Cash")
    public void editDidYouUseAnotherPaymentMethodAsCash() throws Exception {
        Logger.logAction(String.format("Edit & Select - Did you use another payment method to Cash"));
        editDidYouUseAnotherPaymentMethod(DisputeTransaction.paymentMethodOptions.Cash.toString());
    }

    /**
     * Edit - Did you use another payment method question as - Another credit card
     * @throws Exception
     */
    @QAFTestStep
    @Then("Edit - Did you use another payment method question as - Another credit card")
    public void editDidYouUseAnotherPaymentMethodAsAnotherCreditCard() throws Exception {
        Logger.logAction(String.format("Edit & Select - Did you use another payment method to 'Another credit card'"));
        editDidYouUseAnotherPaymentMethod(DisputeTransaction.paymentMethodOptions.AnotherCreditCard.toString());
    }

    /**
     * Edit - Do you have documentation like a receipt, statement or invoice to support your dispute - No
     * @throws Exception
     */
    @QAFTestStep
    @Then("Edit - Do you have documentation like a receipt, statement or invoice to support your dispute - No")
    public void editDoYouHaveDocumentationQuestionSelectNo() throws Exception {
        Logger.logAction("Edit - Do you have documentation like a receipt, statement or invoice to support your dispute question");
        selectQuestionForEditAndNavigateToScreen(disputeForm.doYouHaveDocumentationTitle);
        disputeForm.verifyDoYouHaveDocumentationScreenForWrongAmountAndSelectNo();
    }

    /**
     * Edit - Do you have documentation like a receipt, statement or invoice to support your dispute - Yes
     * @throws Exception
     */
    @QAFTestStep
    @Then("Edit - Do you have documentation like a receipt, statement or invoice to support your dispute - Yes")
    public void editDoYouHaveDocumentationQuestionSelectYes() throws Exception {
        Logger.logAction("Edit - Do you have documentation like a receipt, statement or invoice to support your dispute question");
        selectQuestionForEditAndNavigateToScreen(disputeForm.doYouHaveDocumentationTitle);
        navigateToReviewScreen();
    }

    /**
     * Edit and update receipt amount for do you have documentation like a receipt, statement or invoice to support your dispute
     * @throws Exception
     */
    @QAFTestStep
    @Then("Edit - receipt amount to \"(.+)\" for Do you have documentation like a receipt, statement or invoice")
    public void editReceiptAmountForDoYouHaveDocLikeReceipt(String amount) throws Exception {
        Logger.logAction("Edit - receipt amount for Do you have documentation like a receipt, statement or invoice");
        selectQuestionForEditAndNavigateToScreen(disputeForm.doYouHaveDocumentationTitle);
        disputeForm.enterReceiptAmount(amount);
        navigateToReviewScreen();
    }

    /**
     * Edit - What date did you attempt a resolution?
     * @throws Exception
     */
    @QAFTestStep
    @Then("Edit - What date did you attempt a resolution question")
    public void editWhatDateDidYouAttemptResolution() throws Exception {
        Logger.logAction("What date did you attempt a resolution?");
        selectQuestionForEditAndNavigateToScreen(disputeForm.whatDateDidYouAttemptResolution);
        disputeForm.selectDateFromCalendarBackToGivenMonths(4);
        navigateToReviewScreen();
    }

    /**
     * Edit - Please describe your dispute with the merchant in as much detail as possible question
     * @throws Exception
     */
    @QAFTestStep
    @Then("Edit - Please describe your dispute with the merchant in as much detail as possible question")
    public void editPleaseDescribeYourDisputeWithMerchant() throws Exception {
        Logger.logAction("Edit - Please describe your dispute with the merchant in as much detail as possible question");
        selectQuestionForEditAndNavigateToScreen(disputeForm.describeYourDetailsWithMerchantLabel);
        disputeForm.enterMessageToDescribeYourDisputeWithMerchantField(disputeForm.genericMessage);
        navigateToReviewScreen();
    }

    /**
     * Edit Have you contacted the merchant question and Select No for Dispute reason - Other
     * @throws Exception
     */
    @QAFTestStep
    @Then("Edit - Have you contacted the merchant question for Other and select No")
    public void editHaveYouContactedTheMerchantForOtherAndSelectNo() throws Exception {
        Logger.logAction("Edit - Have you contacted the merchant question for Other and select No");
        selectQuestionForEditAndNavigateToScreen(disputeForm.haveYouContactedMerchantLabel);
        disputeForm.selectHaveYouContactedMerchantQuestionAsNo();
        dispute.removeDisputeFormDetails(disputeForm.howHaveYouAttemptedLabel);
    }

    /**
     * Edit - Have you contacted the merchant question for Charged but never received reason to No
     * @throws Exception
     */
    @QAFTestStep
    @Then("Edit - Have you contacted the merchant question for Charged but never received to - No")
    public void editHaveYouContactedTheMerchantForChargedButNeverReceivedAndSelectNo() throws Exception {
        Logger.logAction("Edit - Have you contacted the merchant question for Charged but never received to No");
        selectQuestionForEditAndNavigateToScreen(disputeForm.haveYouContactedMerchantLabel);
        disputeForm.selectHaveYouContactedMerchantQuestionAsNo();
        dispute.removeDisputeFormDetails(disputeForm.howHaveYouAttemptedLabel);
    }

    /**
     * Verify if the review screen with - 'edits' is displayed
     * @throws Exception
     */
    @QAFTestStep
    @Given("Edit option is available on review screen")
    public void verifyEditOptionAvailableOnReviewScreen() throws Exception {
        Logger.logAction("Wait for Dispute Review Screen to appear");
        if(isElementExistsOnScreenByClassNameAndText(CommonFunctionsMobile.buttonClassLocator, editButton)){
            Logger.logComment("Dispute review screen is displayed as expected");
        } else {
            throw new Exception("Dispute review screen is not displayed, please check and navigate to review screen");
        }
    }
}

/**
 * Send Money Form steps to use in feature files. Created by Roland Castelino - 9th March 2020
 */
package com.quantum.steps.ui.emt.sendMoney.form;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.entitlements.BOS_Entitlements;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

import java.util.HashMap;

public class SendMoneyFormSteps extends PageObject_Base {

    private static String securityQuestion;
    private static String securityAnswer;

    @QAFTestStep
    @Then("Verify Send Money form with empty fields")
    public void verifyEmptySendMoneyForm() throws Exception {
        Logger.logStep("Verifying Empty or Blank Send Money Form");
        sendMoneyForm.verifyEmptySendMoneyForm();
    }

    @QAFTestStep
    @Then("Verify Send Money form with empty Security Question Answer fields")
    public void verifyEmptyQuestionAnswerSendMoneyForm() throws Exception {
        Logger.logStep("Verifying Empty or Blank Send Money Form");
        sendMoneyForm.verifyEmptySecurityQuestionAnswerOnSendMoneyForm();
    }

    @QAFTestStep
    @Then("Enter amount \"(.+)\" in Send Money form")
    public void enterAmount(String amount) throws Exception {
        Logger.logStep(String.format("Enter '%s' in Send Money Form", amount));
        sendMoneyForm.enterAmount(amount);
    }


    @QAFTestStep
    @Then("Wait for Send Money form to load")
    public void waitForSendMoneyForm() throws Exception {
        Logger.logStep("Wait for Send Money form to load");
        sendMoneyForm.waitForSendMoneyForm();
    }

    @QAFTestStep
    @Then("Enter message \"(.+)\" in Send Money form")
    public void enterMessage(String message) throws Exception {
        Logger.logStep(String.format("Enter message in Send Money form - %s", message));
        sendMoneyForm.enterMessage(message);
    }

    @QAFTestStep
    @Then("Select Continue Button on Send Money Form")
    public void selectContinueButtonOnSendMoney() throws Exception {
        Logger.logStep("Selecting Continue button on Send Money form");
        sendMoneyForm.selectContinueButtonOnSendMoney();
    }

    @QAFTestStep
    @Then("I verify input values displayed on Send money form")
    public void verifyFieldValuesDisplayedOnSendMoneyForm() throws Exception {
        Logger.logStep("Verify Send money form values displayed are correct");
        eTransfer.waitForEMTScreenToLoad();
        sendMoneyForm.verifySendMoneyFormValues();
    }

    @QAFTestStep
    @Then("Select and input Security question and navigate back to Send Money Form")
    public void selectAndEnterSecurityQuestionAnswer() throws Exception {
        Logger.logStep("Selecting the Security question and answer");

        //check if Contact has auto deposit set up, since security Q&A is only required when Contact has no auto deposit setup
        if (sendMoneyForm.isContactRegisteredForAutoDeposit()) {
            moneyTransfer.setAutoDepositStatus(true);
            Logger.logComment("Your contact is registered for AutoDeposit. You don’t need to set a security question");
            return;
        }
        Logger.logComment("Contact is not registered for auto deposit so setting security question & answer");
        moneyTransfer.setAutoDepositStatus(false);
        sendMoneyForm.enterSecurityQuestionAnswer();
        setEMTSecurityData(AutomationData.secQuestion, AutomationData.enterSecurityAnswer);
    }

    /**
     * sets Security question for verification
     *
     * @param secQuestion - Security question
     */
    private void setSecurityQuestion(String secQuestion) {
        this.securityQuestion = secQuestion;
    }

    /**
     * set Security answer for verification
     *
     * @param secAnswer - Security question answer
     */
    private void setSecurityAnswer(String secAnswer) {
        this.securityAnswer = secAnswer;
    }

    /**
     * get Security question for verification
     *
     * @return - Security question
     */
    public static String getSecurityQuestion() {
        return securityQuestion;
    }

    /**
     * get Security question for verification
     *
     * @return
     */
    public static String getSecurityAnswer() {
        return securityAnswer;
    }

    /**
     * Set security Q&A for later verification
     *
     * @param secQuestion - Security question
     * @param secAnswer   - Security answer
     */
    private void setEMTSecurityData(String secQuestion, String secAnswer) {
        setSecurityQuestion(secQuestion);
        setSecurityAnswer(secAnswer);
    }

    /**
     * To Verify Amount,Account and Security Question Answer Empty In-Line error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Amount,Account and Security Question Answer Empty In-Line error")
    public void verifyAmountAccountQuestionAnswerEmptyInlineError() throws Exception {
        Logger.logAction("Verifying Amount,Account,Security Question and Answer In Line Error in Send Money Form");
        sendMoneyForm.verifyMandatoryAmountInLineError();
        sendMoneyForm.verifyMandatoryAccountInLineError();
        sendMoneyForm.verifyMandatorySecurityQuestionInLineError();
        sendMoneyForm.verifyMandatoryAnswerInLineError();
        sendMoneyForm.verifyMandatoryReAnswerInLineError();
    }

    /**
     * To Verify Amount,Account Empty In-Line error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Amount,Account Empty In-Line error")
    public void verifyAmountAccountEmptyInlineError() throws Exception {
        Logger.logAction("Verifying Amount,Account,Security Question and Answer In Line Error in Send Money Form");
        sendMoneyForm.verifyMandatoryAmountInLineError();
        sendMoneyForm.verifyMandatoryAccountInLineError();
    }

    /**
     * Verify Amount Max limit In-Line error on Send Money Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Amount Max limit In-Line error on Send Money Form")
    public void verifyAmountMaxOnSendMoneyInlineError() throws Exception {
        Logger.logAction("Verify Amount Max limit In-Line error on Send Money Form");
        sendMoneyForm.verifyMaxAmountInLineError();
    }

    /**
     * Select From your Account on Send Money Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select From your Account on Send Money Form")
    public void selectFromYourAccountOnSendMoneyForm() throws Exception {
        Logger.logAction("Select From your Account on Send Money Form");
        sendMoneyForm.selectFromAccountOnSendMoneyForm();
    }

    @QAFTestStep
    @Then("Input Security question and answer on Send Money Form")
    public void inputSecurityQuestionAnswer() throws Exception {
        Logger.logStep("Input Security question and answer");
        moneyTransfer.setAutoDepositStatus(false);
        setEMTSecurityData(AutomationData.secQuestion, AutomationData.enterSecurityAnswer);
        sendMoneyForm.enterSecurityQuestionAnswer();
    }

    @QAFTestStep
    @Then("Input Invalid values in Security question and answer on Send Money Form")
    public void inputInvalidSecurityQuestionAnswer() throws Exception {
        Logger.logStep("Input Invalid Security question and answer");
        moneyTransfer.setAutoDepositStatus(false);
        sendMoneyForm.enterSecurityQuestion("TX");
        sendMoneyForm.enterSecurityAnswer("AN");
        sendMoneyForm.enterReAnswer("AN");
    }

    /**
     * Verify Invalid Security Question and Answer In-Line error on Send Money Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Invalid Security Question and Answer In-Line error on Send Money Form")
    public void verifyInvalidSecurityQuestionAnswerOnSendMoneyInlineError() throws Exception {
        Logger.logAction("Verify Invalid Security Question and Answer In-Line error on Send Money Form");
        sendMoneyForm.verifyInvalidQuestionAnswerInLineError();
    }

    @QAFTestStep
    @Then("Input Mismatched values in reanswer on Send Money Form")
    public void inputMismatchedSecurityAnswer() throws Exception {
        Logger.logStep("Input Mismatched Security question and answer");
        moneyTransfer.setAutoDepositStatus(false);
        sendMoneyForm.enterSecurityQuestion(AutomationData.secQuestion);
        sendMoneyForm.enterSecurityAnswer(AutomationData.enterSecurityAnswer);
        sendMoneyForm.enterReAnswer("blue");
    }

    @QAFTestStep
    @Then("Input same values in question and answer on Send Money Form")
    public void inputSameValueInQuestionSecurityAnswer() throws Exception {
        Logger.logStep("Input Mismatched Security question and answer");
        moneyTransfer.setAutoDepositStatus(false);
        sendMoneyForm.enterSecurityQuestion(AutomationData.enterSecurityAnswer);
        sendMoneyForm.enterSecurityAnswer(AutomationData.enterSecurityAnswer);
        sendMoneyForm.enterReAnswer(AutomationData.enterSecurityAnswer);
    }

    /**
     * Verify Mismatched Answer In-Line error on Send Money Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Mismatched Answer In-Line error on Send Money Form")
    public void verifyMismatchedAnswerOnSendMoneyInlineError() throws Exception {
        Logger.logAction("Verify Mismatched Answer In-Line error on Send Money Form");
        sendMoneyForm.verifyMismatchedReAnswerInLineError();
    }

    /**
     * Verify Same Question and Answer In-Line error on Send Money Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Same Question and Answer In-Line error on Send Money Form")
    public void verifySameQuestionAnswerSendMoneyInlineError() throws Exception {
        Logger.logAction("Verify Same Question and Answer In-Line error on Send Money Form");
        sendMoneyForm.verifySameQuestionAnswerInLineError();
    }

    /**
     * Click 'Cancel' on Send Money Form TakeOver
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Click 'Cancel' on Send Money Form TakeOver")
    public void clickCancelOnSendMoneyFormTakeOver() throws Exception {
        Logger.logAction("Click 'Cancel' on Send Money Form TakeOver");
        sendMoneyForm.clickCancelButtonOnTakeOver();
    }

    /**
     * Click 'Edit' on Contact card
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Click 'Edit' on Contact card")
    public void clickEditOnContactCard() throws Exception {
        Logger.logAction("Click 'Edit' on Contact card");
        sendMoneyForm.clickEditOnContactCard();
    }

    /**
     * Verify Send Money from account is preselected from overview values
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Send Money from account is preselected from overview values")
    public void verifySendMoneyFormOpenAndFromAccountIsSelected() throws Exception {
        sendMoneyForm.waitForNoContactSelectedSendMoneyForm();
        String accountNumber = BOS_Entitlements.getAcctNumberBasedOnAccountTypeAndKey(BOS_Entitlements.AccountType.bankAccounts, BOS_Base.Key.allowInteracETransfersSendMoneyAsFromAccount, true);
        HashMap prodObj = BOS_Base.getAcctInfoMapForAccount(AutomationData.ACCT_CATEGORY.BANKACCOUNTS, accountNumber);
        String productName = String.format("%s %s",prodObj.get(BOS_Base.Key.productName), getLast4Characters(accountNumber)) ;
        sendMoneyForm.verifySendMoneyTakeoverFromAccountPrefilled(productName);
    }

    /**
     * Click On LEAVE Button on Send Money form banner
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click On LEAVE Button on Send Money form banner")
    public void clickOnLeaveButtonOnSendMoneyTakeOver() throws Exception {
        sendMoneyForm.clickOnTakeOverLeaveBanner();
    }



}

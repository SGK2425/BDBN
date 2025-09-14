package com.quantum.steps.ui.login.enrollment;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class MFAEnrollmentSteps extends PageObject_Base {
    @QAFTestStep
    @Then("Verify MFA Intro page appears")
    public void verifyMFAIntroPage() throws Exception {
        Logger.logStep("Verify MFA Intro page header");
        mfaEnrollment.verifyMFAIntroPage();
    }

    @QAFTestStep
    @When("Click Get Started")
    public void clickGetStarted() throws Exception {
        Logger.logStep("click Get Started Button");
        mfaEnrollment.clickGetStarted();
    }

    @QAFTestStep
    @When("Click Continue")
    public void clickContinue() throws Exception {
        Logger.logStep("click Continue Button");
        mfaEnrollment.clickContinue();
    }

    @QAFTestStep
    @Then("Verify MFA Questions page appears")
    public void verifyMFAQuestionsPage() throws Exception {
        Logger.logStep("Verify MFA Questions page header");
        mfaEnrollment.verifyMFAQuestionsPage();
    }

    @QAFTestStep
    @Then("Verify Error Message for Question Not Set")
    public void verifyErrorMsgQuestionNotSet() throws Exception {
        Logger.logStep("Verify Error Message for Question Not Set");
        mfaEnrollment.verifyErrorMsgQuestionNotSet();
    }

    @QAFTestStep
    @Then("Verify Error Message for Answer Not Set")
    public void verifyErrorMsgAnswerNotSet() throws Exception {
        Logger.logStep("Verify Error Message for Answer Not Set");
        mfaEnrollment.verifyErrorMsgAnswerNotSet();
    }

    @QAFTestStep
    @When("Select Duplicate Questions")
    public void selectDuplicateQuestions() throws Exception {
        Logger.logStep("Select Duplicate Questions");
        mfaEnrollment.selectDuplicateQuestions();
    }

    @QAFTestStep
    @Then("Verify Error Message for Duplicate Questions")
    public void verifyErrorMsgDuplicateQuestions() throws Exception {
        Logger.logStep("Verify Error Message for Duplicate Questions");
        mfaEnrollment.verifyErrorMsgDuplicateQuestion();
    }

    @QAFTestStep
    @When("Enter special character in Answer field")
    public void enterSpecialChar() throws Exception {
        Logger.logStep("Enter special character in Answer field");
        mfaEnrollment.enterSpecialCharInAnswerFieldX('@',2);
    }

    @QAFTestStep
    @When("Enter one character in Answer field")
    public void enterOneChar() throws Exception {
        Logger.logStep("Enter one character in Answer field");
        mfaEnrollment.enterOneCharInAnswerFieldX('a',1);
    }

    @QAFTestStep
    @Then("Verify Error Message for Invalid character")
    public void verifyErrorMsgInvalidChar() throws Exception {
        Logger.logStep("Verify Error Message for Invalid Char");
        mfaEnrollment.verifyErrorMsgSpecialChar();
    }

    @QAFTestStep
    @Then("Verify Error Message for Character length")
    public void verifyErrorMsgCharLength() throws Exception {
        Logger.logStep("Verify Error Message for Character length");
        mfaEnrollment.verifyErrorMsgOneChar();
    }

    @QAFTestStep
    @When("Answer all questions")
    public void answerAllQuestions() throws Exception {
        Logger.logStep("Answer all questions");
        mfaEnrollment.selectQuestionsAnswers();
    }

    @QAFTestStep
    @Then("Verify MFA Review page appears")
    public void verifyMFAReviewPage() throws Exception {
        Logger.logStep("Verify MFA Review Page " + LocaleWeb.MFAEnrollment.step3title);
        mfaEnrollment.verifyMFAReviewPage();

    }

    @QAFTestStep
    @When("Click Edit")
    public void clickEdit() throws Exception {
        Logger.logStep("Click Edit");
        mfaEnrollment.clickEdit();
    }

    @QAFTestStep
    @When("Click Confirm")
    public void clickConfirm() throws Exception {
        Logger.logStep("Click Confirm");
        mfaEnrollment.clickConfirm();
    }

    @QAFTestStep
    @Then("Verify MFA Confirmation page appears")
    public void verifyMFAConfirmationPage() throws Exception {
        Logger.logStep("Verify MFA Confirmation Page " + LocaleWeb.MFAEnrollment.confirmationPage);
        mfaEnrollment.verifyMFAConfirmationPage();
    }

    @QAFTestStep
    @When("Click Continue to Online Banking")
    public void clickOnContinueToOnlineBanking() throws Exception {
        Logger.logStep("Click on Continue to online banking");
        mfaEnrollment.clickContinueToOnlineBanking();
    }

    @QAFTestStep
    @When("Trust the device")
    public void trustTheDevice() throws Exception {
        Logger.logStep("Trust the device");
        mfaEnrollment.trustTheDevice(true);
    }

    @QAFTestStep
    @When("Untrust the device")
    public void untrustTheDevice() throws Exception {
        Logger.logStep("Untrust the device");
        mfaEnrollment.trustTheDevice(false);
    }

    @QAFTestStep
    @Then("Verify device is trusted")
    public void verifyDeviceIsTrusted() throws Exception {
        Logger.logStep("Verify Device is trusted");
        mfaEnrollment.verifyTrustTheDevice(true);
    }

    @QAFTestStep
    @Then("Verify device is untrusted")
    public void verifyDeviceIsUntrusted() throws Exception {
        Logger.logStep("Verify device is untrusted");
        mfaEnrollment.verifyTrustTheDevice(false);
    }

    @QAFTestStep
    @When("Answer MFA Questions and trust the device")
    public void answerMFAQuestionsAndTrustDevice() throws Exception {
        verifyMFAQuestionsPage();
        answerAllQuestions();
//        trustTheDevice();
        clickContinue();
    }

    @QAFTestStep
    @When("Answer MFA Questions and untrust the device")
    public void answerMFAQuestionsAndUnTrustDevice() throws Exception {
        verifyMFAQuestionsPage();
        answerAllQuestions();
//        untrustTheDevice();
        clickContinue();
    }

    @QAFTestStep
    @When("Enter more than 30 chars in Answer field")
    public void enterMoreThanThirtyChars() throws Exception {
        Logger.logStep("Enter more than 30 chars in Answer field");
        mfaEnrollment.enterTextInAnswerFieldX("ABCDEabcde123456789009876543211",3);
    }

    @QAFTestStep
    @Then("Verify 30 chars are allowed")
    public void verifyThirtyCharsAreAllowed() throws Exception {
        Logger.logStep("Verify 30 chars are allowed");
        mfaEnrollment.verifyThirtyCharsAreAllowed(3);
    }

    @QAFTestStep
    @When("Bind the device and Continue")
    public void bindDeviceAndContinue() throws Exception {
        Logger.logStep("Bind the Device and Continue");
        mfaEnrollment.clickContinueButtonOnBinding();
    }
}

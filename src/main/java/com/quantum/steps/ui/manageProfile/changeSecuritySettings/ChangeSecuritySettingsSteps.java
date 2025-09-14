package com.quantum.steps.ui.manageProfile.changeSecuritySettings;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class ChangeSecuritySettingsSteps extends PageObject_Base {
    @QAFTestStep
    @When("Click Change Security Questions")
    public void clickChangeSecurityQuestions() throws Exception {
        Logger.logStep("Click Change Security Questions");
        changeSecuritySettings.clickChangeSecurityQuestions();
        changeSecuritySettings.verifyChangeSecurityQuestionsPage();
    }

    @QAFTestStep
    @When("Click Exit")
    public void clickExit() throws Exception {
        Logger.logStep("Click Exit");
        changeSecuritySettings.clickExitButton();
    }

    @QAFTestStep
    @When("Answer all Security Questions")
    public void answerAllQuestions() throws Exception {
        Logger.logStep("Answer all Security Questions");
        changeSecuritySettings.answerAllSecurityQuestions();
    }

    @QAFTestStep
    @When("Select Duplicate Security Questions")
    public void selectDuplicateSecurityQuestions() throws Exception {
        Logger.logStep("Select Duplicate Security Questions");
        changeSecuritySettings.selectDuplicateQuestions();
    }

    @QAFTestStep
    @When("Click Edit Button")
    public void clickEditButton() throws Exception {
        Logger.logStep("Click Edit Button");
        changeSecuritySettings.clickEditButton();
    }

    @QAFTestStep
    @When("Change All Security Questions")
    public void changeSecurityQuestions() throws Exception {
        Logger.logStep("Change All Security Questions");
        changeSecuritySettings.answerAllSecurityQuestions();
        changeSecuritySettings.clickContinueButton();
        changeSecuritySettings.clickEditButton();
        changeSecuritySettings.verifyChangeSecurityQuestionsPage();
        //Click Change your Security Questions button
        changeSecuritySettings.clickContinueButton();
        //Click Continue
        changeSecuritySettings.clickContinueButton();
    }

    @QAFTestStep
    @When("UnChange Security Questions and Verify Answers are masked")
    public void unChangeSecurityQuestions() throws Exception {
        Logger.logStep("UnChange Security Questions and Verify Answers are masked");
        changeSecuritySettings.clickChangeSecurityQuestions();
        changeSecuritySettings.clickContinueButton();
        changeSecuritySettings.verifyUnChangedSecurityQuestions(3);
        changeSecuritySettings.clickEditButton();
        changeSecuritySettings.verifyChangeSecurityQuestionsPage();
    }

    @QAFTestStep
    @When("Change one security Question and Verify Answer")
    public void changeOneQuestionAndVerifyAnswer() throws Exception {
        Logger.logStep("Change one security Question and Verify Answer");
        changeSecuritySettings.answerSecurityQuestion(1);
        changeSecuritySettings.clickContinueButton();
        changeSecuritySettings.verifyUnChangedSecurityQuestions(2);
        changeSecuritySettings.clickEditButton();
        changeSecuritySettings.verifyChangeSecurityQuestionsPage();
    }

    @QAFTestStep
    @When("Click Got it")
    public void clickGotIt() throws Exception {
        Logger.logStep("Click Got it");
        changeSecuritySettings.clickContinueButton();
    }

    @QAFTestStep
    @Then("Verify Change Security Questions page appears")
    public void verifyChangeSecurityQuestionsPage() throws Exception {
        Logger.logStep("Verify Change Security Questions page appears");
        changeSecuritySettings.verifyChangeSecurityQuestionsPage();
    }

    @QAFTestStep
    @Then("Verify Security Question Confirmation page appears")
    public void verifySecurityQuestionConfirmationPage() throws Exception {
        Logger.logStep("Verify Security Question Confirmation page appears");
        changeSecuritySettings.verifySecurityQuestionsConfirmationPage();
    }

    @QAFTestStep
    @Then("Verify Review Security Questions Page")
    public void verifyReviewSecurityQuestionsPage() throws Exception {
        Logger.logStep("Verify Review Security Questions Page");
        changeSecuritySettings.verifyReviewSecurityQuestionsTitle();
    }

    @QAFTestStep
    @When("Click Continue without Security Questions changed")
    public void clickContinueWithoutSecurityQuestionsChanged() throws Exception {
        Logger.logStep("Click Continue without Security Questions changed");
        //Click Change your Security Questions button
        changeSecuritySettings.clickOnContinueButton();
        //Click Continue
        changeSecuritySettings.clickOnChangeSecurityQuestion();

    }
}

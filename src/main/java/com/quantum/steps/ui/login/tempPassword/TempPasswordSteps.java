package com.quantum.steps.ui.login.tempPassword;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

import java.util.Random;

public class TempPasswordSteps extends PageObject_Base {
    @QAFTestStep
    @Then("Verify create password page header")
    public void loginWithTempPassword() throws Exception {
        Logger.logStep("Verify Page Title for Create new password");
        tempPassword.verifyPageHeader();
    }

    @QAFTestStep
    @When("Enter Blank Password")
    public void enterBlankPassword() throws Exception {
        Logger.logStep("Enter blank password");
        tempPassword.enterNewPassword("");
        tempPassword.clickUpdatePassword();
    }

    @QAFTestStep
    @Then("Verify Error message for Blank Password")
    public void verifyErrorMsgBlankPassword() throws Exception {
        Logger.logStep("Verify Error Message for blank password");
        tempPassword.verifyPageHeader();
        tempPassword.verifyErrorMessageBlankPassword();
    }

    @QAFTestStep
    @When("Enter Blacklisted Password")
    public void enterBlackListedPassword() throws Exception {
        Logger.logStep("Enter blacklisted password");
        tempPassword.enterNewPassword("Oper@tion888");
        tempPassword.clickUpdatePassword();
    }

    @QAFTestStep
    @Then("Verify Error Message for Blacklisted Password")
    public void verifyErrorMsgBlacklistedPassword() throws Exception {
        Logger.logStep("Verify Error Message for Blacklisted password");
        tempPassword.verifyErrorMessageBlacklisted();
    }

    @QAFTestStep
    @When("Enter Password that results in back end validation check failure")
    public void enterBackendCheckPassword() throws Exception {
        Logger.logStep("Enter Password that results in back end validation check failure");
        tempPassword.enterNewPassword("Pas wor 1#ds");
        tempPassword.clickUpdatePassword();
    }

    @QAFTestStep
    @Then("Verify Error Message for Backend Validation check")
    public void verifyErrorMsgBackEndValidationPassword() throws Exception {
        Logger.logStep("Verify Error Message for Backend validation password");
        tempPassword.verifyErrorMessageBackEndValidationCheck();
    }

    @QAFTestStep
    @When("Enter French Character in Password")
    public void enterFrenchCharPassword() throws Exception {
        Logger.logStep("Enter blacklisted password");
        tempPassword.enterNewPassword("Ââ");
        tempPassword.clickUpdatePassword();
    }

    @QAFTestStep
    @Then("Verify Error Message for Invalid character in password")
    public void verifyErrorInvalidCharPassword() throws Exception {
        Logger.logStep("Verify Error Message for Invalid character in password");
        tempPassword.verifyErrorMessageInvalidChar();
    }

    @QAFTestStep
    @When("Enter valid password")
    public void enterValidPassword() throws Exception {
        Logger.logStep("Enter Valid password");
        tempPassword.enterNewPassword(AutomationData.PASSWORD + new Random().nextInt(1000));
    }

    @QAFTestStep
    @When("Unmask the password field")
    public void unmaskThePasswordField() throws Exception {
        Logger.logStep("Unmask the password field");
        tempPassword.unMaskPassword();
    }

    @QAFTestStep
    @Then("Verify Password field is masked after 5 secs")
    public void verifyPasswordIsMaskedAfterFiveSeconds() throws Exception {
        Logger.logStep("Verify Password field is masked after 5 secs");
        Thread.sleep(5000);
        tempPassword.verifyPasswordIsMasked();
    }

    @QAFTestStep
    @When("Click Update Password")
    public void clickUpdatePassword() throws Exception {
        Logger.logStep("Click Update Password button");
        tempPassword.clickUpdatePassword();
    }

    @QAFTestStep
    @Then("Verify Confirmation Page")
    public void verifyConfirmationPage() throws Exception {
        Logger.logStep("Verify Confirmation Page");
        tempPassword.verifyConfirmationPage();
    }

    @QAFTestStep
    @When("Create new password and continue")
    public void createNewPasswordAndContinue() throws Exception {
        Logger.logStep("Click Update Password button");
        tempPassword.enterNewPassword(AutomationData.PASSWORD + new Random().nextInt(1000));
        tempPassword.clickUpdatePassword();
        tempPassword.verifyConfirmationPage();
    }

    @QAFTestStep
    @When("Create previously used password and continue")
    public void createPreviouslyUsedPasswordAndContinue() throws Exception {
        Logger.logStep("Create previously used password and continue");
        tempPassword.enterNewPassword(tempPassword.getCurrentPassword());
        tempPassword.clickUpdatePassword();
    }

    @QAFTestStep
    @Then("Verify Error Message for Previously used password")
    public void verifyErrorMsgPreviousPassword() throws Exception {
        Logger.logStep("Verify Error Message for Previous password");
        tempPassword.verifyErrorMessageReUsePassword();
    }

    @QAFTestStep
    @When("Click Continue to Online Banking on password page")
    public void clickContinueOnlineBanking() throws Exception {
        Logger.logStep("Click Continue to Online Banking on password page");
        tempPassword.clickContinueToOnlineBanking();
    }

    @QAFTestStep
    @When("Enter password less than 8 chars")
    public void enterPasswordLessThanEightChars() throws Exception {
        Logger.logStep("Enter password less than 8 chars");
        tempPassword.enterNewPassword("Pass1@7");
        tempPassword.clickUpdatePassword();
    }

    @QAFTestStep
    @When("Enter password more than 32 chars")
    public void enterPasswordMoreThanThirtyTwoChars() throws Exception {
        Logger.logStep("Enter password more than 32 chars");
        tempPassword.enterNewPassword("Pass1@700012345678901234567890123");
    }

    @QAFTestStep
    @Then("Verify password field cannot have more than 32 chars")
    public void verifyPasswordFieldLengthMax() throws Exception {
        Logger.logStep("Verify password field cannot have more than 32 chars");
        tempPassword.verifyPasswordLength(32);
    }

    @QAFTestStep
    @When("Enter invalid password Max Attempts")
    public void enterInvalidPassMaxAttempts() throws Exception {
        Logger.logStep("Enter invalid password Max Attempts");
        for (int i = 1; i <= 9; i++) {
            Logger.logComment("Attempt -> " + i);
            tempPassword.enterNewPassword("Oper@tion888");
            tempPassword.clickUpdatePassword();
            if (i == 9)
                continue;
            tempPassword.verifyErrorMessageBlacklisted();
        }
    }

    @QAFTestStep
    @Then("Verify Error Message for Max Attempts on Login screen")
    public void verifyErrorMessageForMaxAttempts() throws Exception {
        Logger.logStep("Verify Error Message for Max Attempts on Login screen");
        tempPassword.verifyErrorMessageMaxAttempts();
    }

    @QAFTestStep
    @When("Enter valid password and continue")
    public void enterValidPasswordAndContinue() throws Exception {
        Logger.logStep("Enter valid password and continue");
        tempPassword.enterNewPassword(AutomationData.PASSWORD + new Random().nextInt(1000));
        tempPassword.clickUpdatePassword();
        tempPassword.verifyConfirmationPage();
    }
}

package com.quantum.steps.ui.manageProfile.changePassword;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

import java.util.Random;

public class ChangePasswordSteps extends PageObject_Base {
    @QAFTestStep
    @Then("Verify User is in Change Password Screen")
    public void verifyUserIsInChangePasswordScreen() throws Exception {
        Logger.logStep("Verify User is in Change Password Screen");
        changePassword.verifyChangePasswordHeaderTitle();
    }

    @QAFTestStep
    @When("Click Update password button")
    public void clickUpdatePasswordButton() throws Exception {
        Logger.logStep("Click Update password button");
        changePassword.clickChangePasswordButton();
    }

    @QAFTestStep
    @When("Click Update password button and do not expect OTP")
    public void clickUpdatePasswordButtonNoOTP() throws Exception {
        Logger.logStep("Click Update password button and do not expect OTP");
        changePassword.clickChangePasswordButton(false);
    }

    @QAFTestStep
    @Then("Verify Inline Error for empty fields")
    public void verifyInlineErrorForEmptyFields() throws Exception {
        Logger.logStep("Verify Inline Error for empty fields");
        changePassword.verifyInlineErrorsEmptyFields();
    }

    @QAFTestStep
    @When("User change password")
    public void userChangePassword() throws Exception {
        Logger.logStep("User change password");
        changePassword.changeNewPassword(tempPassword.getCurrentPassword(),
                AutomationData.PASSWORD + new Random().nextInt(1000), true);
    }

    @QAFTestStep
    @When("User change password from \"(.+)\" to \"(.+)\"")
    public void userChangePasswordOTPCheck(String currentPassword, String newPassword) throws Exception {
        Logger.logStep("User change password");
        changePassword.changeNewPassword(currentPassword, newPassword, true);
    }

    @QAFTestStep
    @When("Click Got It button from Password Confirmation page")
    public void clickGotItPasswordConfirmation() throws Exception {
        Logger.logStep("Click Got It button from Password Confirmation page");
        changePassword.clickGotItButton();
    }

    @QAFTestStep
    @When("Enter Invalid characters in new password field")
    public void enterInvalidCharNewPasswordField() throws Exception {
        Logger.logStep("Enter Invalid characters in new password field");
        changePassword.changeNewPassword("", "ÀàP@ÊêÎîÔôŒœÙù1", false);
    }

    @QAFTestStep
    @Then("Verify Invalid char inline error new password field")
    public void verifyInvalidCharInlineNewPassword() throws Exception {
        Logger.logStep("Verify Invalid char inline error new password field");
        changePassword.verifyInlineErrorNewPasswordInvalidChar();
    }

    @QAFTestStep
    @Then("Verify Change Password Criteria")
    public void verifyChangePasswordCriteria() throws Exception {
        Logger.logStep("Verify Change Password Criteria");
        changePassword.verifyChangePasswordCriteria();
    }

    @QAFTestStep
    @Then("User click on unmask password will be masked again after five seconds")
    public void unMaskForFiveSeconds() throws Exception {
        Logger.logStep("User click on unmask password will be masked again after five seconds");
        changePassword.unMaskPasswordFiveSeconds();
    }

    @QAFTestStep
    @Then("Reuse previous password and verify error message")
    public void reusePreviousPasswordAndVerifyError() throws Exception {
        Logger.logStep("Reuse previous password and verify error message");
        changePassword.changeNewPassword(ChangePasswordWeb.currentPassword.get(), tempPassword.getCurrentPassword(), false);
        changePassword.clickChangePasswordButton();
        changePassword.verifyErrorMessagePreviouslyUsedPassword();
    }

    @QAFTestStep
    @Then("Verify Change password Confirmation page")
    public void verifyChangePasswordConfirmationPage() throws Exception {
        Logger.logStep("Verify Change password Confirmation page");
        changePassword.verifyChangePasswordConfirmationPage();
    }

    @QAFTestStep
    @Then("User enter wrong current password and verify error message")
    public void userEnterWrongCurrentPasswordVerifyError() throws Exception {
        Logger.logStep("User enter wrong current password and verify error message");
        changePassword.changeNewPassword("wrong", AutomationData.PASSWORD, false);
        changePassword.clickChangePasswordButton();
        changePassword.verifyErrorMessageWrongCurrentPassword();
    }

    @QAFTestStep
    @When("User enter a new password that fails blacklist check and is ineligible")
    public void userEnterNewBlackListPassword() throws Exception {
        Logger.logStep("User enter a new password that fails blacklist check and is ineligible");
        changePassword.changeNewPassword(tempPassword.getCurrentPassword(),"Oper@tion888", false);
    }

    @QAFTestStep
    @Then("Verify Error Message for New Blacklisted Password")
    public void verifyErrorNewBlackListedPassword() throws Exception {
        Logger.logStep("Verify Error Message for New Blacklisted Password");
        changePassword.verifyErrorMessageBlacklistedPassword();
    }

    @QAFTestStep
    @When("Click Cancel on Change Password Takeover")
    public void clickCancelOnChangePasswordTakeover() throws Exception {
        Logger.logStep("Click Cancel on Change Password Takeover");
        changePassword.clickCancelButton();
    }

    @QAFTestStep
    @When("User enter wrong current password three times")
    public void enterWrongCurrentPasswordThree() throws Exception {
        Logger.logStep("User enter wrong current password three times");
        for(int i=1; i<3; i++) {
            changePassword.changeNewPassword("Oper@tion888", AutomationData.PASSWORD, false);
            changePassword.clickChangePasswordButton();
            if(i==2)
                continue;
            changePassword.verifyErrorMessageWrongCurrentPassword();
        }
    }

    @QAFTestStep
    @Then("Verify full page error for Locked out due to current password blacklisted")
    public void verifyFullPageErrorCurrentPassword() throws Exception {
        Logger.logStep("Verify full page error for Locked out due to current password blacklisted");
        changePassword.verifyFullPageErrorLockedOutCurrentPassword();
    }

    @QAFTestStep
    @When("User attempted ten times to change password")
    public void userAttemptsTenTimesPasswordChange() throws Exception {
        Logger.logStep("User attempted ten times to change password");
        for (int i = 1; i <= 10; i++) { // i=1 is current password now since it was used in temp password screen
            changePassword.changeNewPassword(tempPassword.getCurrentPassword(), "Oper@tion888", false);
            clickUpdatePasswordButton();
            if (i <= 9)
                changePassword.verifyErrorMessageBlacklistedPassword();
        }
    }

    @QAFTestStep
    @Then("Navigate the customer back to the Sign-In page with the error banner max attempts")
    public void verifyErrorBannerMaxAttemptsPassword() throws Exception {
        Logger.logStep("Navigate the customer back to the Sign-In page with the error banner max attempts");
        changePassword.verifyErrorBannerMaxIncorrectPasswordAttempts();
    }

}

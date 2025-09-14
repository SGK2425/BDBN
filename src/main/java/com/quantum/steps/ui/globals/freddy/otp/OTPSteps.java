package com.quantum.steps.ui.globals.freddy.otp;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.utils.TwilioClient;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class OTPSteps extends PageObject_Base {
    @QAFTestStep
    @Then("Verify OTP Security Verification screen")
    public void verifyOTPSecurityVerificationScreen() throws Exception {
        Logger.logStep("Verify OTP Security Verification screen");
        otpModal.waitForOTPModalToDisplay(false);
        otpModal.verifyOTPVerificationPage();
    }

    @QAFTestStep
    @When("Click Continue Button")
    public void clickContinueButton() throws Exception {
        Logger.logStep("Click Continue Button");
        otpModal.clickSubmitButton();
    }

    @QAFTestStep
    @Then("Verify Request Code Page appears")
    public void verifyRequestCodePage() throws Exception {
        Logger.logStep("Verify Request Code Page appears");
        otpModal.verifyRequestCodePage();
    }

    @QAFTestStep
    @When("Select SMS Text to receive OTP")
    public void selectSMSTextToReceiveOTP() throws Exception {
        Logger.logStep("Select SMS Text to receive OTP");
        otpModal.selectSMSTextRadio();
    }

    @QAFTestStep
    @When("Select Email to receive OTP")
    public void selectEmailToReceiveOTP() throws Exception {
        Logger.logStep("Select Email to receive OTP");
        otpModal.selectEmailRadio();
    }

    @QAFTestStep
    @When("Select Phone to receive OTP")
    public void selectPhoneToReceiveOTP() throws Exception {
        Logger.logStep("Select Phone to receive OTP");
        otpModal.selectPhoneRadio();
    }

    @QAFTestStep
    @Then("Verify Enter Verification Code Screen appears")
    public void verifyVerificationCodePage() throws Exception {
        Logger.logStep("Verify Enter Verification Code Screen appears");
        otpModal.verifyEnterCodePage();
    }

    @QAFTestStep
    @When("Click Back Button")
    public void clickBackButton() throws Exception {
        Logger.logStep("Click Back Button");
        otpModal.clickBackButton();
    }

    @QAFTestStep
    @When("Enter Blank Verification Code")
    public void enterBlankVerificationCode() throws Exception {
        Logger.logStep("Enter Blank Verification Code");
        otpModal.enterVerificationCode("");
    }

    @QAFTestStep
    @When("Enter Verification Code with alphabets and special characters")
    public void enterAlphaSpecialCharsInVerificationCode() throws Exception {
        Logger.logStep("Enter Verification Code with alphabets and special characters");
        otpModal.enterVerificationCode("ABCad#$");
    }

    @QAFTestStep
    @When("Enter Verification Code with more than 10 chars")
    public void enterVerificationCodeMoreThanTenChars() throws Exception {
        Logger.logStep("Enter Verification Code with more than 10 chars");
        otpModal.enterVerificationCode("12345678901");
    }

    @QAFTestStep
    @When("Enter Invalid Verification Code")
    public void enterInvalidVerificationCode() throws Exception {
        Logger.logStep("Enter Invalid Verification Code");
        otpModal.enterVerificationCode("123456");
    }

    @QAFTestStep
    @Then("Verify Confirm button is disabled")
    public void verifyConfirmButtonIsDisabled() throws Exception {
        Logger.logStep("Verify Confirm button is disabled");
        otpModal.verifyConfirmButtonIsDisabled();
    }

    @QAFTestStep
    @Then("Verify Verification Input do not accept alphabets and special characters")
    public void verifyVerificationInputDoNotAcceptAlphaSpecialChars() throws Exception {
        Logger.logStep("Verify Verification Input do not accept alphabets and special characters");
        otpModal.verifyOTPFieldIsBlank();
    }

    @QAFTestStep
    @Then("Verify Verification Code Field accepts 10 chars as Max")
    public void verifyMaxCharsInVerificationCode() throws Exception {
        Logger.logStep("Verify Verification Code Field accepts 10 chars as Max");
        otpModal.verifyMaxLengthVerificationCodeInput();
    }

    @QAFTestStep
    @Then("Verify Error Message for Invalid OTP")
    public void verifyErrorMessageForInvalidOTP() throws Exception {
        Logger.logStep("Verify Error Message for Invalid OTP");
        otpModal.verifyInvalidOTPCodeMessage();
    }

    @QAFTestStep
    @Then("Verify SMS Text is Selected and Masked")
    public void verifySMSTextIsSelectedAndMasked() throws Exception {
        Logger.logStep("Verify SMS Text is Selected and Masked");
        otpModal.verifySMSTextIsSelectedAndMasked();
    }

    @QAFTestStep
    @Then("Verify Email is Selected and Masked")
    public void verifyEmailIsSelectedAndMasked() throws Exception {
        Logger.logStep("Verify Email is Selected and Masked");
        otpModal.verifyEmailIsSelectedAndMasked();
    }

    @QAFTestStep
    @Then("Verify Phone is Selected and Masked")
    public void verifyPhoneIsSelectedAndMasked() throws Exception {
        Logger.logStep("Verify Phone is Selected and Masked");
        otpModal.verifyPhoneIsSelectedAndMasked();
    }

    @QAFTestStep
    @When("Click OTP Close Button")
    public void clickOTPCloseButton() throws Exception {
        Logger.logStep("Click OTP Close Button");
        otpModal.closeOTPModal();
    }

    @QAFTestStep
    @When("Click Send a new code")
    public void clickSendNewCode() throws Exception {
        Logger.logStep("Click Send a new code");
        otpModal.clickSendANewCode();
    }

    @QAFTestStep
    @Then("Verify Message for New Code")
    public void verifyMessageForNewCode() throws Exception {
        Logger.logStep("Verify Message for New Code");
        otpModal.verifyMessageSendNewCode();
    }

    @QAFTestStep
    @When("Enter Valid Verification Code")
    public void enterValidVerificationCode() throws Exception {
        Logger.logStep("Enter Valid Verification Code");
        otpModal.enterVerificationCode(TwilioClient.getOTPSMS());
    }

    @QAFTestStep
    @When("Authenticate with OTP")
    public void authenticateWithOTP() throws Exception {
        Logger.logStep("Authenticate with OTP flow");
        try {
            otpModal.authenticateWithOTP();
        } catch (Exception e) {
            Logger.logComment("Device is bound to the browser");
        }
    }

    @QAFTestStep
    @When("Enter Incorrect Verification Code for 6 attempts")
    public void enterOTPSixAttempts() throws Exception {
        otpModal.enterIncorrectOTPSixAttempts();
    }

    @QAFTestStep
    @Then("Verify OTP Locked out Page")
    public void verifyOTPLockedOutPage() throws Exception {
        otpModal.verifyOTPLockedOut();
    }

    @QAFTestStep
    @When("Validate Transaction using OTP method")
    public void performOTPTransaction() throws Exception {
        Logger.logStep("Validate Transaction using OTP method");
        otpModal.validateTransactionWithOTP();
    }
}

package com.quantum.steps.ui.applePay;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.qmetry.qaf.automation.step.QAFTestStepProvider;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

@QAFTestStepProvider
public class ApplePaySteps extends PageObject_Base {

    @QAFTestStep
    @And("^Click Apple Pay on Profile and Settings page$")
    public void clickApplePayOnProfileAndSettingsPage() throws Exception {
        Logger.logStep("Click Apple Pay on Profile and Settings page");
        applePay.clickApplePay();
    }

    @QAFTestStep
    @And("^Navigate to the Set up Apple Pay page step one$")
    public void navigateToTheSetUpApplePayPageStepOne() throws Exception {
        Logger.logStep("Navigate to the Set up Apple Pay page step one");
        applePay.navigateToSetupApplePayStepOne();
    }

    @QAFTestStep
    @And("^Verify Set up Apple Pay step one page content$")
    public void verifySetUpApplePayStepOnePageContent() throws Exception {
        Logger.logStep("Verify Set up Apple Pay step one page content");
        applePay.verifySetupApplePayStepOnePageContent();
    }

    @QAFTestStep
    @Given("^User click Cancel on Set up Apple Pay page$")
    public void userClickCancelOnSetUpApplePayPage() throws Exception {
        Logger.logStep("User click Cancel on Set up Apple Pay page");
        applePay.clickCancelButton();
    }

    @QAFTestStep
    @When("^User will navigate to profile and settings page$")
    public void userWillNavigateToProfileAndSettingsPage() throws Exception {
        Logger.logStep("User will navigate to profile and settings page");
        applePay.navigateToProfileAndSettingsPage();
    }

    @QAFTestStep
    @And("^Enter 3 Digit invalid CVC at Set up Apple Pay page$")
    public void enterDigitInvalidSecurityCodeAtSetUpApplePayPage() throws Exception {
        Logger.logStep("Enter 3 Digit invalid CVC at Set up Apple Pay page");
        applePay.enterSecurityCode("000");
    }

    @QAFTestStep
    @And("^Enter 2 Digit invalid CVC at Set up Apple Pay page$")
    public void enterDigitInvalidCVCAtSetUpApplePayPage() throws Exception {
        Logger.logStep("Enter 2 Digit invalid CVC at Set up Apple Pay page");
        applePay.enterSecurityCode("00");

    }

    @QAFTestStep
    @And("^Verify dismissal banner on Set up Apple Pay page$")
    public void verifyDismissalBannerOnSetUpApplePayPage() throws Exception {
        Logger.logStep("Verify dismissal banner on Set up Apple Pay page");
        applePay.verifyDismissalBanner();
    }

    @QAFTestStep
    @And("^Click on Add to Apple Wallet button$")
    public void clickOnAddToAppleWalletButton() throws Exception {
        Logger.logStep("Click on Add to Apple Wallet button");
        applePay.clickAddToAppleWalletButton();
    }

    @QAFTestStep
    @And("^Verify banner and inline error for card and CVC fields$")
    public void verifyBannerAndInlineErrorForCardAndCVCFields() throws Exception {
        Logger.logStep("Verify banner and inline error for card and CVC fields");
        applePay.verifyNotificationBannerError();
        applePay.verifyBannerErrorChooseCardLink();
        applePay.verifyBannerErrorEmptySecurityCodeLink();
        applePay.verifyChooseCardFieldInlineError();
        applePay.verifyEmptySecurityCodeFieldInlineError();
    }

    @QAFTestStep
    @Given("^User choose a card from the list for set up apple pay$")
    public void userChooseACardFromTheListForSetUpApplePay() throws Exception {
        Logger.logStep("User choose a card from the list for set up apple pay");
        applePay.clickChooseACardDropdown();
        switchToNativeContext();
        applePay.selectACardFromDropdown();
        switchToWebViewContext();
    }

    @QAFTestStep
    @When("^Click security code input box and tab away$")
    public void clickSecurityCodeInputBoxAndTabAway() throws Exception {
        Logger.logStep("Click security code input box and tab away");
        applePay.clickSecurityCodeInputBox();
        hideKeyboard();
    }

    @QAFTestStep
    @And("^Verify inline error for empty security code$")
    public void verifyInlineErrorForEmptySecurityCode() throws Exception {
        Logger.logStep("Verify inline error for empty security code");
        applePay.verifyEmptySecurityCodeFieldInlineError();
    }

    @QAFTestStep
    @And("^Verify banner and inline error for empty security code$")
    public void verifyBannerAndInlineErrorForEmptySecurityCode() throws Exception {
        Logger.logStep("Verify banner and inline error for empty security code");
        applePay.verifyNotificationBannerError();
        applePay.verifyBannerErrorEmptySecurityCodeLink();
        applePay.verifyEmptySecurityCodeFieldInlineError();
    }

    @QAFTestStep
    @And("^Verify inline error for invalid security code$")
    public void verifyInlineErrorForInvalidSecurityCode() throws Exception {
        Logger.logStep("Verify inline error for invalid security code");
        applePay.verifyInvalidSecurityCodeFieldInlineError();
    }

    @QAFTestStep
    @And("^Verify banner and inline error for choose card filed$")
    public void verifyBannerAndInlineErrorForChooseCardFiled() throws Exception {
        Logger.logStep("Verify banner and inline error for choose card filed");
        applePay.verifyNotificationBannerError();
        applePay.verifyBannerErrorChooseCardLink();
        applePay.verifyChooseCardFieldInlineError();
    }

    @QAFTestStep
    @And("^Click cancel button and confirm cancel on Set up Apple Pay page$")
    public void clickCancelButtonAndConfirmCancelOnSetUpApplePayPage() throws Exception {
        Logger.logStep("Click cancel button and confirm cancel on Set up Apple Pay page");
        applePay.clickCancelButton();
        applePay.clickDismissalBannerLeaveButton();
    }

    @QAFTestStep
    @And("^Verify banner and inline error for invalid security code$")
    public void verifyBannerAndInlineErrorForInvalidSecurityCode() throws Exception {
        Logger.logStep("Verify banner and inline error for invalid security code");
        applePay.verifyNotificationBannerError();
        applePay.verifyBannerErrorInvalidSecurityCodeLink();
        applePay.verifyInvalidSecurityCodeFieldInlineError();
    }

    @QAFTestStep
    @Then("^Verify full page error for password change within fourteen days$")
    public void verifyFullPageErrorForPasswordChangeWithinFourteenDays() throws Exception {
        applePay.verifyFullPageErrorForPasswordChange();
    }

    @QAFTestStep
    @And("^Click Back to Accounts link on full page error$")
    public void clickBackToAccountsLinkOnFullPageError() throws Exception {
        applePay.clickBackToAccountsLink();
    }

    @QAFTestStep
    @And("^Navigate back to Account Summary from Apple Pay full page error$")
    public void navigateBackToAccountSummaryFromApplePayFullPageError() throws Exception {
        accountSummary.waitForAccountsSummaryScreenToLoad();
    }
}

package com.quantum.steps.ui.westernUnion.landingPage;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class WULandingSteps extends PageObject_Base {

    @QAFTestStep
    @Then("^Verify user is on Western Union Money Transfer$")
    public void verifyUserIsOnWULandingPage() throws Exception {
        Logger.logStep(String.format("Verifying user is on Western Union Money Transfer Landing screen"));
        westernUnionLanding.verifyUserIsOnWesternUnionLandingPage();
    }

    @QAFTestStep
    @Then("^Verify Email Tile on Western Union Money Transfer Landing page$")
    public void verifyEmailTileOnWULandingPage() throws Exception {
        Logger.logStep("Verifying the Email Tile on Western Union Money Transfer Landing screen");
        westernUnionLanding.verifyEmailTileOnLandingPage();
    }

    @QAFTestStep
    @Then("^Verify content of Western Union Non Registered Landing page$")
    public void verifyContentWUNonRegistered() throws Exception {
        Logger.logStep("Verifying content on Western Union Non Registered landing page");
        westernUnionLanding.verifyContentNonRegisteredLandingPage();
    }

    @QAFTestStep
    @Then("^Verify the Send Money Transfer Tile on Western Union Landing Page$")
    public void verifySendMoneyTileOnWULandingPage() throws Exception {
        westernUnionLanding.verifySendMoneyTileOnWULandingPage();
    }

    @QAFTestStep
    @And("^Click on Register CTA on Western Union Non-Registered Landing Page$")
    public void clickOnWURegisterCTA() throws Exception {
        westernUnionLanding.clickOnWURegisterCTA();
    }

    @QAFTestStep
    @And("^Verify user is on Western Union Registration Page$")
    public void verifyWURegistrationPage() throws Exception {
        westernUnionLanding.verifyContentOnWURegisterPage();
    }

    @QAFTestStep
    @And("^User clicks Cancel on Western Union Registration Page$")
    public void clickCancelOnWURegisterPage() throws Exception {
        westernUnionLanding.clickCancelOnWURegisterPage();
    }

    @QAFTestStep
    @And("^User clicks Continue on Western Union Registration Page$")
    public void clickContinueOnWURegisterPage() throws Exception {
        westernUnionLanding.clickContinueOnWURegisterPage();
    }

    @QAFTestStep
    @And("^User enters Email address on Western Union Registration Page$")
    public void enterEmailAddressOnWURegisterPage() throws Exception {
        westernUnionLanding.enterValidEmailOnWURegisterPage();
    }

    @QAFTestStep
    @And("^User clicks on Stay on Western Union Registration Page$")
    public void wuClickOnStayCTA() throws Exception {
        westernUnionLanding.clickOnStayCTA();
    }

    @QAFTestStep
    @And("^User clicks on Leave on Western Union Registration Page$")
    public void wuClickOnLeaveCTA() throws Exception {
        westernUnionLanding.clickOnLeaveCTA();
    }

    @QAFTestStep
    @Then("^Click on Money Transfer History tab on Western Union Landing Page$")
    public void wuClickOnTransferHistoryTab() throws Exception {
        westernUnionLanding.clickOnTransferHistoryTab();
    }

    @QAFTestStep
    @And("^Click on Send Money button on Western Union Landing Page$")
    public void wuClickOnSendMoneyBtn() throws Exception {
        westernUnionLanding.clickOnSendMoneyBtn();
    }

    @QAFTestStep
    @And("^User Clicks on Send Money tab on Western Union Landing Page$")
    public void wuClickOnSendMoneyTab() throws Exception {
        westernUnionLanding.clickOnSendMoneyTab();
    }

    @QAFTestStep
    @And("^Check for Fraud Modal on Western Union Money Transfer$")
    public void wuCheckForFraudModal() throws Exception {
        westernUnionLanding.checkForFraudModal();
    }

    @QAFTestStep
    @And("^User Clicks on the Fraud Modal checkbox$")
    public void wuClickOnFraudModalCheckbox() throws Exception {
        westernUnionLanding.clickOnFraudModalCheckbox();
    }

    @QAFTestStep
    @And("^Click Cancel on Fraud Modal takeover for Western Union Money Transfer$")
    public void wuClickCancelOnFraudModal() throws Exception {
        westernUnionLanding.clickCancelOnFraudModal();
    }

    @QAFTestStep
    @And("^Click Continue on Fraud Modal takeover for Western Union Money Transfer$")
    public void wuClickContinueOnFraudModal() throws Exception {
        westernUnionLanding.clickContinueOnFraudModal();
    }

    @QAFTestStep
    @And("^User clicks on Stay CTA on Fraud Modal dismiss banner$")
    public void wuClickFraudModalStayCTA() throws Exception {
        westernUnionLanding.wuFraudModalClickOnStayCTA();
    }

    @QAFTestStep
    @And("^User clicks on Leave CTA on Fraud Modal dismiss banner$")
    public void wuClickFraudModalLeaveCTA() throws Exception {
        westernUnionLanding.wuFraudModalClickOnLeaveCTA();
    }

    @QAFTestStep
    @Then("^Verify the inline errors on WU- Registration page$")
    public void wuVerifyInlineErrorsRegistration() throws Exception {
        Logger.logStep("Verify the inline errors on WU- Registration page");
        westernUnionLanding.verifyEmailAddressErrors();
    }

    @QAFTestStep
    @Then("^Verify content and update Edit WU Email address on Edit Modal$")
    public void wuVerifyEditEmailModalUpdateEmail() throws Exception {
        Logger.logStep("Verifying the content on Edit WU email modal and updating the email address");
        westernUnionLanding.verifyEditWUEmailAddressModal();
        westernUnionLanding.inputEmailAddressEditWUEmailAddress(AutomationData.getFakeData().internet().emailAddress());
        westernUnionLanding.clickContinueOnEditWUEmailModal();
        westernUnionLanding.verifyLoadingStateOnContinueBtnEditWUModal();
        westernUnionLanding.verifyEditEmailSuccessAlert();
    }

    @QAFTestStep
    @And("^Verify Inline Errors on Edit Western Union Email Modal$")
    public void wuVerifyEditModalInlineErrs() throws Exception {
        Logger.logStep("Verifying all the inline errors for email address field on WU Edit modal");
        westernUnionLanding.verifyInlineErrorsOnEditWUModal();
    }

    @QAFTestStep
    @And("^Click on Cancel button on WU Edit Email Address modal$")
    public void wuClickCancelCTAOnEditModal() throws Exception {
        Logger.logStep("Verifying user is able to click on Cancel CTA on Edit WU Email address modal");
        westernUnionLanding.clickCancelOnEditWUEmailModal();
    }

    @QAFTestStep
    @And("^Click on Continue button on WU Edit Email Address modal$")
    public void wuClickContinueCTAOnEditModal() throws Exception {
        Logger.logStep("Verifying user is able to click on Continue CTA on Edit WU Email address modal");
        westernUnionLanding.clickContinueOnEditWUEmailModal();
    }

    @QAFTestStep
    @And("^Click on Close button on WU Edit Email Address modal$")
    public void wuClickCloseCTAOnEditModal() throws Exception {
        Logger.logStep("Verifying user is able to click on Close CTA on Edit WU Email address modal");
        westernUnionLanding.clickCloseBtnOnEditWUEmailModal();
    }

    @QAFTestStep
    @When("^User clicks on Edit button on WU Landing page$")
    public void wuClickEditEmailAddressBtn() throws Exception {
        Logger.logStep("Clicking on Edit button on WU Landing page");
        westernUnionLanding.clickEmailEditCTA();
    }

    @QAFTestStep
    @When("^Verify Edit WU Email Address modal is displayed$")
    public void wuVerifyEditWUEmailModalDisplay() throws Exception {
        Logger.logStep("Verifying Edit WU Email Address modal is displayed");
        westernUnionLanding.verifyEditEmailModalDisplayed();
    }
}
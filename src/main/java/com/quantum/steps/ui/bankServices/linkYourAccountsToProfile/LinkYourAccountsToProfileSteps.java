package com.quantum.steps.ui.bankServices.linkYourAccountsToProfile;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class LinkYourAccountsToProfileSteps extends PageObject_Base {

    @QAFTestStep
    @When("User Click on Link Accounts To Your Profile card")
    public void userClickOnLinkAccountsToYourProfileCard() throws Exception {
        linkAccountsToProfile.userValidateAndClickOnLinkAccountsToYourProfile();
    }

    @QAFTestStep
    @Then("^Verify Link Accounts To Your Profile Page Header$")
    public void verifyLinkAccountsToYourProfilePageHeader() throws Exception {
        linkAccountsToProfile.verifyLinkAccountsToYourProfilePageHeader();
    }

    @QAFTestStep
    @And("^Verify Link Accounts To Your Profile Page Body$")
    public void verifyLinkAccountsToYourProfilePageBody() throws Exception {
        linkAccountsToProfile.verifyLinkAccountsToYourProfilePageBody();
    }

    @QAFTestStep
    @And("^Verify Link Accounts To Your Profile Page Body Extended$")
    public void verifyLinkAccountsToYourProfilePageBodyExtended() throws Exception{
        linkAccountsToProfile.verifyLinkAccountsToYourProfilePageBodyExtended();
    }

    @QAFTestStep
    @Given("^User Click On Cancel Button On Link Your Accounts To Profile Initial Page$")
    public void userClickOnCancelButtonInitialPageLinkYourAccountsToProfile() throws Exception{
        linkAccountsToProfile.userClickOnCancelButtonInitialPageLinkYourAccountsToProfile();
    }

    @QAFTestStep
    @And("^User Click On Continue Button On Link Your Accounts To Profile Initial Page$")
    public void userClickOnContinueButtonInitialPageLinkYourAccountsToProfile() throws Exception{
        linkAccountsToProfile.userClickOnContinueButtonInitialPageLinkYourAccountsToProfile();
    }

    @QAFTestStep
    @Then("^Verify Overlay Banner is present and validate functionality$")
    public void verifyOverlayBannerIsPresentAndValidateFunctionality() throws Exception {
        linkAccountsToProfile.verifyOverlayBannerIsPresentAndValidateFunctionality();
    }

    @QAFTestStep
    @And("^User Validate Inline Errors in Link Accounts To Your Profile Initial Page$")
    public void userValidateInlineErrorsLinkAccountsToYourProfileInitialPage() throws Exception {
        linkAccountsToProfile.userValidateInlineErrorsLinkAccountsToYourProfileInitialPage();
    }

    @QAFTestStep
    @Given("^User Enter Valid Data Link Your Accounts To Profile$")
    public void userEnterValidDataLinkYourAccountsToProfile() throws Exception{
        linkAccountsToProfile.userEnterValidDataLinkYourAccountsToProfile();
    }

    @QAFTestStep
    @Then("^Verify Link Accounts To Your Profile Second Page Header$")
    public void verifyLinkAccountsToYourProfileSecondPageHeader() throws Exception{
        linkAccountsToProfile.verifyLinkAccountsToYourProfileSecondPageHeader();
    }

    @QAFTestStep
    @And("^User Click On Edit Button On Link Your Accounts To Profile Second Page$")
    public void userClickOnEditButtonOnLinkYourAccountsToProfileSecondPage() throws Exception{
        linkAccountsToProfile.userClickOnEditButtonOnLinkYourAccountsToProfileSecondPage();
    }

    @QAFTestStep
    @And("^Validate Data Entered before is still present$")
    public void validateDataEnteredBeforeIsStillPresent() throws Exception {
        linkAccountsToProfile.validateDataEnteredBeforeIsStillPresent();
    }

    @QAFTestStep
    @And("^Verify Link Accounts To Your Profile Second Page Body$")
    public void verifyLinkAccountsToYourProfileSecondPageBody() throws Exception{
        linkAccountsToProfile.verifyLinkAccountsToYourProfileSecondPageBody();
    }

    @QAFTestStep
    @Given("^User Click On Update Button On Link Your Accounts To Profile Second Page$")
    public void userClickOnUpdateButtonOnLinkYourAccountsToProfileSecondPage() throws Exception{
        linkAccountsToProfile.userClickOnUpdateButtonOnLinkYourAccountsToProfileSecondPage();
    }

    @QAFTestStep
    @And("^Verify Link Accounts To Your Profile Confirmation Page Body$")
    public void verifyLinkAccountsToYourProfileConfirmationPageBody() throws Exception{
        linkAccountsToProfile.verifyLinkAccountsToYourProfileConfirmationPageBody();
    }

    @QAFTestStep
    @Then("^Verify Link Accounts To Your Profile Confirmation Page Header$")
    public void verifyLinkAccountsToYourProfileConfirmationPageHeader() throws Exception{
        linkAccountsToProfile.verifyLinkAccountsToYourProfileConfirmationPageHeader();
    }

    @QAFTestStep
    @And("^User Click On Okay Button On Link Your Accounts To Profile Confirmation Page$")
    public void userClickOnOkayButtonOnLinkYourAccountsToProfileConfirmationPage() throws Exception{
        linkAccountsToProfile.userClickOnOkayButtonOnLinkYourAccountsToProfileConfirmationPage();
    }

    @QAFTestStep
    @And("^User Click On Cancel Button On Link Your Accounts To Profile Second Page$")
    public void userClickOnCancelButtonOnLinkYourAccountsToProfileSecondPage() throws Exception{
        linkAccountsToProfile.userClickOnCancelButtonOnLinkYourAccountsToProfileSecondPage();
    }

    @QAFTestStep
    @And("^User validate Overlay Banner and stay On Link Your Accounts To Profile Second Page$")
    public void userValidateOverlayBannerAndStayOnLinkYourAccountsToProfileSecondPage() throws Exception {
        linkAccountsToProfile.userValidateOverlayBannerAndStayOnLinkYourAccountsToProfileSecondPage();
    }
}

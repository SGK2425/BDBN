package com.quantum.steps.ui.manageProfile;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class ManageProfileSteps extends PageObject_Base {

    @QAFTestStep
    @And("^User Click on Profile header link$")
    public void userClickOnProfileHeaderLink() throws Exception {
        globalsNavigation.clickOnProfileIcon();
    }

    @QAFTestStep
    @And("^User go to Change Password Screen$")
    public void userGoToChangePasswordScreen() throws Exception {
        manageProfile.goToChangePasswordScreen();
    }

    @QAFTestStep
    @When("^Login customer with temporary password$")
    public void loginCustomerWithTemporaryPassword() throws Exception {
        manageProfile.loginWithTempPassword();
    }

    @QAFTestStep
    @When("Click on Review Security Settings")
    public void clickReviewSecuritySettings() throws Exception {
        Logger.logStep("Click on Review Security Settings");
        manageProfile.clickReviewSecuritySettings();
        manageProfile.verifySecuritySettingsPage();
    }

    @QAFTestStep
    @Then("Verify Title of My Profile page")
    public void verifyTitleOfMyProfilePage() throws Exception {
        Logger.logStep("Verify main title of My Profile page");
        manageProfile.verifyMyProfileTitle();
    }

    @QAFTestStep
    @Then("Verify Profile Sub-section on My Profile landing page")
    public void verifyProfileSubSection() throws Exception {
        Logger.logStep("Verify Profile Sub-section on My Profile landing page");
        manageProfile.verifyProfileSubSection();
    }

    @QAFTestStep
    @Then("Navigate to Profile page")
    public void navigateToProfilePage() throws Exception {
        Logger.logStep("Navigate to Profile page");
        manageProfile.navigateToProfilePage();
    }

    @QAFTestStep
    @Then("Navigate to My Profile Landing page")
    public void navigateToMyProfileLandingPage() throws Exception {
        Logger.logStep("Navigate to My Profile Landing page");
        manageProfile.navigateToMyProfileLandingPage();
    }

    @QAFTestStep
    @Then("Verify banner error when there is no email")
    public void verifyBannerErrorWhenNoEmail() throws Exception {
        Logger.logStep("Verify banner error on My Profile page when no email exist");
        manageProfile.verifyNoEmailBannerError();
    }

    @QAFTestStep
    @Then("Verify banner error when Primary International Address is Invalid Address")
    public void verifyBannerErrorPrimaryInternationalAddressIsInvalidAddress() throws Exception {
        Logger.logStep("Verify banner error on My Profile when Primary International Address is Invalid Addres");
        manageProfile.verifyBannerErrorPrimaryInternationalAddressIsInvalid();
    }

    @QAFTestStep
    @Then("Verify Contact Info section of My Profile page")
    public void verifyContactInfoSection() throws Exception {
        Logger.logStep("Verify contact info section of My Profile page");
        manageProfile.verifyContactInfoSection();
    }

    @QAFTestStep
    @Then("Verify Employment Details on My Profile page")
    public void verifyProfileEmploymentDetails() throws Exception {
        Logger.logStep("Verify employment section of My Profile page");
        manageProfile.verifyProfileEmploymentDetails();
    }

    @QAFTestStep
    @Then("Verify Primary international address on My Profile page")
    public void verifyPrimaryInternationalAddress() throws Exception {
        Logger.logStep("Verify primary international address on My Profile page");
        manageProfile.verifyPrimaryInternationalAddress();
    }

    @QAFTestStep
    @Then("Verify Physical address on My Profile page")
    public void verifyPhysicalAddress() throws Exception {
        Logger.logStep("Verify physical address on My Profile page");
        manageProfile.verifyPhysicalAddress();
    }

    @QAFTestStep
    @Then("Verify Non-Physical address Banner and Tooltip on My Profile page")
    public void verifyNonPhysicalAddressWarning() throws Exception {
        Logger.logStep("Verify Non-Physical address Banner and Tooltip on My Profile page");
        manageProfile.verifyNonPhysicalAddressWarning();
    }

    @QAFTestStep
    @Then("Verify Primary Physical Canadian address on My Profile page")
    public void verifyPrimaryPhysicalCanadianAddress() throws Exception {
        Logger.logStep("Verify primary international address on My Profile page");
        manageProfile.verifyPrimaryPhysicalCanadianAddress();
    }

    @QAFTestStep
    @Then("Verify Primary PO BOX Canadian address on My Profile page")
    public void verifyPrimaryPoBoxCanadianAddress() throws Exception {
        Logger.logStep("Verify primary international address on My Profile page");
        manageProfile.verifyPrimaryPoBoxCanadianAddress();
    }

    @QAFTestStep
    @Then("Verify Physical address is suppressed on My Profile page")
    public void verifySuppressPhysicalAddress() throws Exception {
        Logger.logStep("Verify physical address is suppressed on My Profile page");
        manageProfile.verifySuppressPhysicalAddress();
    }

    @QAFTestStep
    @Then("Navigate to Edit Your Information takeOver page")
    public void goToEditYourInformationTakeOverPage() throws Exception {
        Logger.logStep("Click on Edit button to open Edit Your Information takeOver page");
        manageProfile.goToEditYourInformationTakeOverPage();
    }

    @QAFTestStep
    @When("Click on View Statements")
    public void clickOnViewStatements() throws Exception {
        Logger.logStep("Click on View Statements");
        manageProfile.clickViewStatementsButton();
    }

    @QAFTestStep
    @When("Navigate to Privacy and Security")
    public void navigateToPrivacyAndSecurity() throws Exception {
        Logger.logStep("Navigate to Privacy and Security");
        manageProfile.clickPrivacyAndSecurityButton();
    }

    @QAFTestStep
    @When("Click Challenge Questions section")
    public void clickChallengeQuestionsSection() throws Exception {
        Logger.logStep("Click Challenge Questions section");
        manageProfile.clickChallengeQuestionsSection();
    }

    @QAFTestStep
    @When("Click Change Password section")
    public void clickChangePasswordSection() throws Exception {
        Logger.logStep("Click Change Password section");
        manageProfile.clickChangePasswordSection();
    }

    @QAFTestStep
    @Then("Navigate to Alerts Preferences page")
    public void navigateToAlertsPreferencesPage() throws Exception {
        Logger.logStep("Navigate to Alerts Preferences page");
        manageProfile.navigateToAlertPreferences();
    }

    @QAFTestStep
    @And("^User click on Account Documents$")
    public void userClickOnAccountDocuments() throws Exception {
        Logger.logStep("Navigate to Account Documents page");
        manageProfile.navigateToAccountDocuments();
    }

    @QAFTestStep
    @And("^Click on VMe card$")
    public void clickonVerifiedMeCard() throws  Exception {
        Logger.logStep(("click on Verified Me card"));
        manageProfile.clickVerifiedMeCard();
    }
    @QAFTestStep
    @And("^Verify Continue Button for VMe$")
    public void verifyContinueButton() throws Exception{
        Logger.logStep(("Verify Privacy and Setting Screen"));
        manageProfile.verifyContinueButton();
    }
    @QAFTestStep
    @And("^Click on Profile and Settings$")
    public void clickProfileandSettings() throws Exception{
        Logger.logStep(("User click at Profile and Settings"));
        manageProfile.clickProfileandSettings();
    }
    @QAFTestStep
    @And("^Click on Cancel Button$")
    public void clickCancelButton() throws Exception {
        Logger.logStep(("User CLick on Cancel Button Verified Me"));
        manageProfile.clickCancelButton();
    }
    @QAFTestStep
    @And("^Click on Leave Button on Leave and Stay Banner$")
    public void clickOnLeaveButton() throws Exception {
        Logger.logStep(("User CLick on Leave Button Verified Me"));
        manageProfile.clickLeaveButton();
    }
    @QAFTestStep
    @And("^Click on Stay Button on Leave and Stay Banner$")
    public void clickOnStayButton() throws Exception {
        Logger.logStep(("User CLick on Stay Button Verified Me"));
       manageProfile.clickStayButton();
    }
    @QAFTestStep
    @And("^Verify VMe Static Screen content$")
    public void verifyVmeStaticScreen() throws Exception{
        Logger.logStep(("User verifies Title, Sub-title and Body Content"));
        manageProfile.verifyVmeStaticScreenContent();
    }
    @QAFTestStep
    @And("^Verify static text for Leave and Stay banner$")
    public void verifyBanner_SubBannerText() throws Exception {
        Logger.logStep(("User Verify Leave and Stay banner Texts"));
        manageProfile.verifyBannerSubBannerText();
    }
    @QAFTestStep
    @And("^Verify VMe card$")
    public void verifyVMecard() throws Exception {
        Logger.logStep(("Verfiy VMe Card"));
        manageProfile.verifyVMeCard();
    }
    @QAFTestStep
    @And("^Verify Privacy and Security screen$")
    public void verifyPrivacySettingScreen() throws Exception{
        Logger.logStep(("Verify Privacy and Setting Screen"));
        manageProfile.verifyPrivacySettingScreen();

    }
}


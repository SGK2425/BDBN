//created by Ahmad Fahim on Nov 02 2022.
package com.quantum.steps.ui.gal;
import com.qmetry.qaf.automation.step.QAFTestStep;
import com.qmetry.qaf.automation.testng.dataprovider.QAFDataProvider;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
@QAFDataProvider
public class ApplicationFormSteps extends PageObject_Base {

    @QAFTestStep
    @When("^User Click on the Apply for a line of credit link$")
    public void clickOnApplyForLineOfCredit() throws Exception{
        GALApplicationForm.applyForLineOfCredit();
    }
    @QAFTestStep
    @When("^User Click on the Apply for a line of credit link for Ineligible page$")
    public void applyForLineOfCreditInEligible() throws Exception{
        GALApplicationForm.applyForLineOfCreditInEligible();
    }
    @QAFTestStep
    @Then("^User clicks on Privacy_Code and Verify privacy code link work as expected$")
    public void verifyPrivacyCode() throws Exception {
        GALApplicationForm.verifyPrivacyCode();
    }
    @QAFTestStep
    @Then("^User verified that APPLYNOW Button is clicked$")
    public void verifyApplyNowButtonClicked() throws Exception {
        GALApplicationForm.verifyPrivacyCode();
    }
    @QAFTestStep
    @Then("^User click on LearnMore and Verifies LearnMore page$")
    public void verifyLearnMorePage() throws Exception {
        GALApplicationForm.verifyLearnMorePage();
    }
    @QAFTestStep
    @And("^User click on ApplyNow depending on the page$")
    public  void conditionalApplyNowButton() throws Exception {
        GALApplicationForm.conditionalApplyNowButton();
    }
    @QAFTestStep
    @And("^User clicks the Apply Now button$")
    public void clickOnApplyNowButton() throws Exception {
        GALApplicationForm.clickOnApplyNowButton();
    }
    @QAFTestStep
    @And("^User provides his/her ON Phone Number starting with 416$")
    public void setPhoneON416() throws Exception {
    GALApplicationForm.setPhoneON416();
    }
    @QAFTestStep
    @And("^User provides his/her MB Phone Number starting with 204$")
    public void setPhoneMB206() throws Exception {
        GALApplicationForm.setPhoneMB206();
    }
    @QAFTestStep
    @And("^User Provides his/her email address$")
    public void setEmailAddress() throws Exception {
        GALApplicationForm.setEmailAddress();
    }
    @QAFTestStep
    @And("^User Provides his/her MB address$")
    public void checkAndSetAddressMB() throws Exception{
        GALApplicationForm.setAddressMB();
    }
    @QAFTestStep
    @And("^User Provides his/her ON address$")
    public void setAddressON() throws Exception{
        GALApplicationForm.setAddressON();
    }
    @QAFTestStep
    @And("^User Confirm His/Her MB Address$")
    public void confirmYourAddressMB() throws Exception{
        GALApplicationForm.confirmYourAddressMB();
    }
    @QAFTestStep
    @And("^User provides or confirms His/Her Address for Approved Digital$")
    public void addressAPDL() throws Exception{
        GALApplicationForm.enhancedAddressForAPDL();
    }
    @QAFTestStep
    @And("^User provides His/Her Address for Approved Branch$")
    public void addressAPBR() throws Exception{
        GALApplicationForm.enhancedAddressForAPBR();
    }
    @QAFTestStep
    @And("^User provides or confirms His/Her Address for APDL$")
    public void conditionalAddressConfirmationAPDL() throws Exception{
        GALApplicationForm.enhancedAddressForAPDL();
    }
    @QAFTestStep
    @And("User provides or confirms His/Her Address for Pending$")
    public void conditionalAddressConfirmationPending() throws Exception{
        GALApplicationForm.enhancedAddressForPending();
    }
    @QAFTestStep
    @And("^User Confirm His/Her ON Address$")
    public void confirmYourAddressON() throws Exception{
        GALApplicationForm.confirmYourAddressON();
    }
    @QAFTestStep
    @And("^User provides Live Here Since Date and clicks Next$")
    public void confirmLiveHereSince() throws Exception {
        GALApplicationForm.iLiveHereSince();
    }
    @QAFTestStep
    @And("^User clicks on the Housing Status and Selects the Housing Status from the dropdown$")
    public void setHousingStatus() throws Exception {
        GALApplicationForm.setHousingStatus();
    }
    @QAFTestStep
    @And("^User Populate the Monthly Payment field and Clicks Next$")
    public void setMonthlyPayment() throws Exception {
        GALApplicationForm.setMonthlyPayment();
    }
    @QAFTestStep
    @And("^User checks employment page requirement and populate input fields accordingly$")
    public  void populateEmploymentPage() throws Exception {

        GALApplicationForm.employmentDetails();
    }
    @QAFTestStep
    @And("^User confirms Employment details$")
    public void confirmEmploymentDetail() throws Exception {
        GALApplicationForm.enhancedEmploymentInfo();
    }
    @QAFTestStep
    @And("^User confirms UnEmployment status and date$")
    public void confirmUnEmployment() throws Exception{
        GALApplicationForm.confirmUnEmploymentStatus();
    }
    @QAFTestStep
    @And("^User confirms Retirement status and date$")
    public void confirmRetirementStatus() throws Exception{
        GALApplicationForm.confirmRetirementStatus();
    }
    @QAFTestStep
    @And("^User confirms Overall Employment status, custom select employment fields$")
    public void confirmOverallEmploymentStatus() throws Exception{
        GALApplicationForm.confirmOverallEmploymentStatus(1, 6, "BMO", "092020" );
    }
    @QAFTestStep
    @And("^User confirms Employment status as Student, custom select employment fields$")
    public void confirmStudentEmploymentStatus() throws Exception{
        GALApplicationForm.confirmEmploymentStatusStudent(5, 2,  "092020" );
    }
    @QAFTestStep
    @And("^User confirms Employment status as Retired, custom select employment fields$")
    public void confirmRetiredStatus() throws Exception{
        GALApplicationForm.confirmEmploymentStatusRetired(7, 5, "BMO", "092020" );
    }
    @QAFTestStep
    @And("^User confirms Employment status as SelfEmployed, custom select employment fields$")
    public void confirmSelfEmployedStatus() throws Exception{
        GALApplicationForm.confirmSelfEmploymentStatus(9, 5, "BMO", "092020");
    }
    @QAFTestStep
    @And("^User confirms Employment status as UnEmployed, custom select employment fields$")
    public void confirmUnEmployedStatus() throws Exception{
        GALApplicationForm.confirmUnEmploymentStatus();
    }
    @QAFTestStep
    @And("^User confirms Employment status as HomeMaker, custom select employment fields$")
    public void confirmHomeMakerStatus() throws Exception{
        GALApplicationForm.confirmHomeMakerStatus();
    }
    @QAFTestStep
    @And("^User Confirm His/Her Employment Start Date and Clicks Next$")
    public void confirmEmploymentStartDate() throws Exception {
        GALApplicationForm.confirmEmploymentStartDate();
    }
    @QAFTestStep
    @And("^User Populates employment Address field$")
    public void setEmploymentAddress()throws Exception {
        GALApplicationForm.setEmploymentAddress();
    }
    @QAFTestStep
    @And("^User Provides Source and Annual Income Amount$")
    public void incomeSourceAPDL() throws Exception {
        GALApplicationForm.incomeSourceAPDL ("67890");
    }
    @QAFTestStep
    @And("^User Provides Source and Annual Income Amount for TurnDown Decision Page$")
    public void incomeSourceTurnDown() throws Exception{
        GALApplicationForm.incomeSourceTurnDown("1200");
    }
    @QAFTestStep
    @And("^User Provides Source and Annual Income Amount for Pending Decision Page Student$")
    public void incomeSourcePendingStudent() throws Exception{
        GALApplicationForm.incomeSourcePending();
    }
    @QAFTestStep
    @And("^User Provides Source and Annual Income Amount For Employment. Customize the income amount using the String parameter$")
    public void incomeSourceAll() throws Exception{
        GALApplicationForm.incomeSourceEmployed("67890");
    }
    @QAFTestStep
    @And("^User Provides Source and Annual Income Amount for Pending Decision Page$")
    public void incomeSourcePending() throws Exception{
        GALApplicationForm.incomeSourcePending();
    }
    @QAFTestStep
    @And ("^User Authorizes Credit Bureau and Click Next to navigate to SIN Page$")
    public void creditBureauAuthorization() throws Exception{
        GALApplicationForm.creditBureauAuthorization ();
    }
    @QAFTestStep
    @And ("^User Skips the SIN Step and navigate to Account Purpose$")
    public void socialInsuranceNumber() throws Exception {
        GALApplicationForm.socialInsuranceNumber();
    }
    @QAFTestStep
    @And ("^User Confirms Account Purpose and navigates to Credit Protection Page$")
    public  void accountPurpose() throws  Exception {
        GALApplicationForm.accountPurpose();
    }
    @QAFTestStep
    @And ("^User denies Credit Protection by clicking No and Next to navigate to Review Page$")
    public void creditProtection() throws Exception {
        GALApplicationForm.creditProtection();
    }
    @QAFTestStep
    @And("^User Does not Change any info in Review Page and clicks Submit and wait for Decision Page to display$")
    public void reviewPageNoChange() throws Exception {
        GALApplicationForm.reviewPageNoChange();
    }
    @QAFTestStep
    @And("^User crosscheck the review page to match data for APDL, clicks Submit and wait for Decision Page to display$")
    public void enhancedReviewPageAPDL() throws Exception {
        GALApplicationForm.dataValidation();
    }
    @QAFTestStep
    @And("^User crosscheck the review page to match data for Pending, clicks Submit and wait for Decision Page to display$")
    public void enhancedReviewPagePending() throws Exception {
        GALApplicationForm.reviewPageDataValidationPending();
    }
    @QAFTestStep
    @And("^User crosscheck the review page to match data for APBR, clicks Submit and wait for Decision Page to display$")
    public void enhancedReviewPageAPBR() throws Exception {
        GALApplicationForm.reviewPageDataValidationAPBR();
    }
    @QAFTestStep
    @And("^User crosscheck the review page to match data for TurnDown, clicks Submit and wait for Decision Page to display$")
    public void enhancedReviewPageTurnDown() throws Exception {
        GALApplicationForm.reviewPageDataValidationTurnDown();
    }
    @QAFTestStep
    @And("^User checks the address, phone number and income field values and asserts decision pages accordingly$")
    public void enhancedReviewPage() throws Exception {
        GALApplicationForm.dataValidation();
    }
    @QAFTestStep
    @And ("^User Clicks Submit and waits for the APDL decision page to display$")
    public void reviewPage() throws Exception {
        GALApplicationForm.reviewPageForAPDL();
    }
    @QAFTestStep
    @Then("^User Verifies that Application has been submitted and APDL decision is displayed$")
    public void approvedDigital() throws Exception {
        GALApplicationForm.verifyApprovedDigital();
    }
    @QAFTestStep
    @And("^User Accepts Terms & Condition and APDL LOC and navigates to Reference$")
    public void approvedDigitalAccept() throws Exception {
        GALApplicationForm.approvedDigitalAccept();
    }
    @QAFTestStep
    @And("^User Declines the APDL offer then provide reasons for abandoning and exit$")
    public void approvedDigitalDecline() throws Exception{
        GALApplicationForm.approvedDigitalDecline();
    }
    @QAFTestStep
    @Then("^User Verifies the APDL Reference page and clicks All Done and is redirected BMO Main page$")
    public void verifyAPDLIsComplete ()throws Exception{
        GALApplicationForm.verifyAPDLIsComplete();
    }
    @QAFTestStep
    @Then("^User Verifies TurnDown page and exits to BMO main page$")
    public void verifyTurnDownPage() throws Exception {
        GALApplicationForm.verifyTurnDownPage();
    }
    @QAFTestStep
    @Then("^User Verifies that Application has been submitted and APBR decision is displayed And verify it$")
    public void verifyAPBRPageAndExit() throws Exception {
        GALApplicationForm.verifyAPBRDecisionPageAndExit();
    }
    @QAFTestStep
    @Then("^User verifies Pending Decision Page and Exits$")
    public void  validatePendingDecisionFormPage() throws Exception{
        GALApplicationForm.validatePendingDecisionFormPage();
    }
    @QAFTestStep
    @And("^User Verify User has exited the application and is redirected to BMO's Main page$")
    public void verifyUserHasExitedDLOCApplication() throws Exception {
        GALApplicationForm.verifyUserHasExitedDLOCApplication();
    }
    @QAFTestStep
    @And("^PAPLOC-User Click PAPLOC Banner Continue Button to Apply for PAPLOC$")
    public void clickPAPLOCBannerContinue() throws Exception{
        GALApplicationForm.clickPAPLOCBannerContinue();
    }
    @QAFTestStep
    @And("^PAPLOC-User verifies the PAPLOC product info page and clicks Continue$")
    public void clickContinueOnProductInfoPagePAPLOC()throws Exception {
        GALApplicationForm.clickContinueOnProductInfoPagePAPLOC();
    }
    @QAFTestStep
    @And("^PAPLOC-User Confirm terms and condition for PAPLOC and clicks Continue$")
    public void confirmPAPLOCTermsAndCondition() throws Exception{
        GALApplicationForm.confirmPAPLOCTermsAndCondition();
    }
    @QAFTestStep
    @And("^PAPLOC-User provides Addres in PAPLOC review page$")
    public void populatePAPLOCReviewPageAddress() throws Exception{
        GALApplicationForm.populatePAPLOCReviewPageAddress();
    }
    @QAFTestStep
    @And("^PAPLOC-User Confirm Live here since in PAPLOC Review page$")
    public void reviewPagePAPLOCLiveHereSince() throws Exception {
        GALApplicationForm.reviewPagePAPLOCLiveHereSince();
    }
    @QAFTestStep
    @And("^PAPLOC-User Confirm Work Address in PAPLOC Review page$")
    public void reviewPagePAPLOCWorkAddress() throws Exception {
        GALApplicationForm.reviewPagePAPLOCWorkAddress();
    }
    @QAFTestStep
    @And("^PAPLOC-User Selects No for PAPLOC Optional Insurance$" )
    public void optionalInsurancePAPLOC() throws Exception {
        GALApplicationForm.optionalInsurancePAPLOC();
    }
    @QAFTestStep
    @And("^PAPLOC-User Clicks Submit and verifies PAPLOC decision page and exits$" )
    public void verifyPAPLOCApprovedDecisionPage() throws Exception {
        GALApplicationForm.verifyPAPLOCApprovedDecisionPage();
    }
    @QAFTestStep
    @Then("^User Verify the user is on Ineligible page and Exit$")
    public void verifyIneligibleDecisionPage() throws Exception {
        GALApplicationForm.verifyIneligibleDecisionPage();
    }
    @QAFTestStep
    @And("^PACLI-User Click PACLI Banner Continue Button to Apply for PACLI$")
    public void clickPACLIBannerContinue() throws Exception{
        GALApplicationForm.clickPACLIBannerContinue();
    }
    @QAFTestStep
    @And("^PACLI-User verifies the PACLI product info page and clicks Continue$")
    public void PACLIProductInfoPage()throws Exception {
        GALApplicationForm.PACLIProductInfoPage();
    }

    @QAFTestStep
    @And("PACLI-Confirm terms and condition for PACLI and clicks Continue")
    public void PACLITermsAndConditionPage()throws Exception {
        GALApplicationForm.PACLITermsAndConditionPage();
    }
    @QAFTestStep
    @And("PACLI-User Confirm Live here since in PACLI Review page")
    public void PACLILiveHereSinceDate()throws Exception {
        GALApplicationForm.PACLILiveHereSinceDate();
    }
    @QAFTestStep
    @And("PACLI-User Confirm Phone input in PACLI Review page")
    public void PACLIPhoneInput()throws Exception {
        GALApplicationForm.PACLIPhoneInput();
    }
    @QAFTestStep
    @And("RACLI-User verifies the RACLI product info page and clicks Continue")
    public void RACLIProductInfoPage()throws Exception {
        GALApplicationForm.RACLIProductInfoPage();
    }
    @QAFTestStep
    @And("RACLI-Confirm terms and condition for RACLI and clicks Continue")
    public void RACLITermsAndConditionPage()throws Exception {
        GALApplicationForm.PACLITermsAndConditionPage();
    }
    @QAFTestStep
    @And("RACLI-User Confirm Live here since in RACLI Review page")
    public void RACLILiveHereSinceDate()throws Exception {
        GALApplicationForm.PACLILiveHereSinceDate();
    }
    @QAFTestStep
    @And("RACLI-User Confirm Phone input in RACLI Review page")
    public void RACLIPhoneInput()throws Exception {
        GALApplicationForm.PACLIPhoneInput();
    }
    @QAFTestStep
    @And("RACLI-User Click RACLI Link Continue Button to Apply for RACLI and is redirected to VisitBranch page")
    public void RACLIApplicationLinkVisitBranch()throws Exception {
        GALApplicationForm.RACLIApplicationLinkVisitBranch();
    }
    @QAFTestStep
    @And("RACLI-User Click RACLI Links to Apply for RACLI")
    public void RACLIApplicationLink()throws Exception {
        GALApplicationForm.RACLIApplicationLink();
    }
    @QAFTestStep
    @And("RACLI-User verifies the RACLI VisitBranch page displays")
    public void RACLIVisitBranchVerification()throws Exception {
        GALApplicationForm.RACLIVisitBranchVerification();
    }
    @QAFTestStep
    @And("RACLI-User verifies the RACLI Optional Insurance Container is displayed")
    public void RACLIOptionalInsuranceVerification()throws Exception {
        GALApplicationForm.RACLIOptionalInsuranceVerification();
    }
}

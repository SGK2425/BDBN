//created by Ahmad Fahim on Nov 02 2022.

package com.quantum.interfaces.gal;

public interface GALApplicationFormInterface {

    /**
     * To click applyForLineOfCreditLink
     *
     * @throws Exception
     */
    void applyForLineOfCredit() throws Exception;

    /**
     *  To Verify that apply now button has been clicked
     *
     * @throws Exception
     */
    void verifyApplyNowButtonClicked() throws Exception;

    /**
     * To click Continue Button
     *
     * @throws Exception
     */
    void clickContinueButton() throws Exception;

    /**
     *
     * @throws Exception
     */
    void waitForIneligibleNewLinkAndNavigateToIt() throws Exception;

    /**
     * To populate employment details
     *
     * @throws Exception
     */
    void employmentDetails() throws Exception;

    /**
     * To for next page to load
     *
     * @throws Exception
     */
     void waitForNextPageToLoad(String uRL)throws Exception;

    /**
     * To click applyForLineOfCreditLink for Ineligible Scenario
     *
     * @throws Exception
     */
    void applyForLineOfCreditInEligible() throws Exception;

    /**
     *To Verify privacyCode page
     *
     * @throws Exception
     */
    void verifyPrivacyCode() throws Exception;

    /**
     * To click the next Button in CreditProtection page
     *
     * @throws Exception
     */
     void nextButtonCreditProtection() throws Exception;

    /**
     *To Verify LearnMore Page
     *
     * @throws Exception
     */
    void verifyLearnMorePage() throws Exception;

    /**
     *To ClickApplyNowButton Conditional to Page
     *
     * @throws Exception
     */
     void conditionalApplyNowButton() throws Exception;

    /**
     * To Click Apply Now Button
     *
     * @throws Exception
     */
    void clickOnApplyNowButton() throws Exception;

    /**
     * To Populate the Phone number to Manitoba and area code 206
     *
     * @throws Exception
     */
    void setPhoneMB206() throws Exception;

    /**
     * To Populate the Phone number to Ontario and area code 416
     *
     * @throws Exception
     */
     void setPhoneON416() throws Exception;

    /**
     * To interact with PAPLOC banner
     * @throws Exception
     */
    void clickPAPLOCBannerContinue() throws Exception;

    /**
     * To Populate Email Address
     *
     * @throws Exception
     */
    void setEmailAddress() throws Exception;

    /**
     * To Populate Address To Manitoba
     *
     * @throws Exception
     */
    void setAddressMB() throws Exception;

    /**
     *To Populate Address To Ontario
     *
     * @throws Exception
     */
     void setAddressON() throws Exception;

    /**
     * To Confirm Address MB
     *
     * @throws Exception
     */
    void confirmYourAddressMB() throws Exception;

    /**
     *To Confirm address for APDL HP
     *
     * @throws Exception
     */
     void addressConfirmationAPDL() throws Exception;

    /**
     * To Confirm address for ON
     *
     * @throws Exception
     */
     void confirmYourAddressON() throws Exception;

    /**
     * To check Address data for Pending decision page
     *
     * @throws Exception
     */
    void enhancedAddressForPending() throws Exception;

    /** To confirm or set Address for APDL
     *
     * @throws Exception
     */
    void enhancedAddressForAPDL() throws Exception;

    /**
     * To confirm APBR address based on the given condition
     *
     * @throws Exception
     */
    void enhancedAddressForAPBR() throws Exception;

    /**
     * To confirm APBR address based on the given condition
     *
     * @throws Exception
     */
     void conditionalAddressConfirmationAPDL() throws Exception;

    /**
     * To populate I live here since Date
     *
     * @throws Exception
     */

    void iLiveHereSince() throws Exception;

    /**
     * To Click Next Button
     *
     * @throws Exception
     */
    void clickNextButton() throws Exception;

    /**
     * To populate Housing input
     *
     * @throws Exception
     */
    void setHousingStatus() throws Exception;

    /**
     * To set Monthly payment
     *
     * @throws Exception
     */
    void setMonthlyPayment() throws Exception;

    /**
     *To Confirm Employment Details
     *
     * @throws Exception
     */
    void confirmEmploymentDetail() throws Exception;

    /**
     * To Confirm Employment Start date
     *
     * @throws Exception
     */
    void confirmEmploymentStartDate() throws Exception;

    /**
     * To Confirm UnemploymentStatus
     *
     * @throws Exception
     */
    void confirmUnEmploymentStatus() throws Exception;

    /**
     * To confirm Retirement Status
     *
     * @throws Exception
     */
     void confirmRetirementStatus() throws Exception;

    /**
     *To Overall Employment Status
     *
     * @throws Exception
     */
     void confirmOverallEmploymentStatus(int employmentIndex, int occupationIndex, String workPlace, String workOrRetireHereSince ) throws Exception;

    /**
     * To Confirm Employment Status as Student
     *
     * @throws Exception
     */
     void confirmEmploymentStatusStudent(int employmentIndex, int occupationIndex, String workOrRetireHereSince ) throws Exception;

    /**
     * To Set Employment Address
     *
     * @throws Exception
     */
    void setEmploymentAddress() throws Exception;

    /**
     * To Set Income Source for APDL
     *
     * @throws Exception
     */
    void incomeSourceAPDL(String incomeAmount) throws Exception;

    /**
     * To Set Income Source for Employed Option
     *
     * @throws Exception
     */
    void incomeSourceEmployed(String incomeAmount) throws Exception;

    /**
     * To Confirm Employment Status as Retired
     *
     *
     * @throws Exception
     */
     void confirmEmploymentStatusRetired(int employmentIndex, int occupationIndex, String workPlace, String workOrRetireHereSince ) throws Exception;

    /**
     * To Confirm Self Employment Status
     *
     *
     * @throws Exception
     */
     void confirmSelfEmploymentStatus(int employmentIndex, int occupationIndex, String workPlace, String workOrRetireHereSince ) throws Exception;

    /**
     * To confirm Homemaker Status
     *
     * @throws Exception
     */
    void confirmHomeMakerStatus() throws Exception;

    /**
     * To populate credit Bureau Authorization page
     *
     * @throws Exception
     */
    void creditBureauAuthorization() throws Exception;

    /**
     * To populate SocialInsurance Page
     *
     * @throws Exception
     */
     void socialInsuranceNumber() throws Exception;

    /**
     * To populate AccountPurpose page
     *
     * @throws Exception
     */
     void accountPurpose() throws Exception;

    /**
     * To populate creditProtection page
     *
     * @throws Exception
     */
     void creditProtection() throws Exception;

    /**
     * To populate review page
     *
     * @throws Exception
     */
     void reviewPageForAPDL() throws Exception;
    /**
     * To click update button
     *
     * @throws Exception
     */
     void updateButton() throws Exception;

    /**
     * To validate the happypath Data for Pending in review page.
     *
     * @throws Exception
     */
    void reviewPageDataValidationPending() throws Exception;

    /**
     * To validate the happypath Data for TurnDown in review page.
     *
     * @throws Exception
     */
    void reviewPageDataValidationTurnDown() throws Exception;

    /**
     * To validate the happypath Data for APBR in review page.
     *
     * @throws Exception
     */
    void reviewPageDataValidationAPBR() throws Exception;

    /**
     * To check whether the happy-path is matching the intended application decision page
     *
     * @throws Exception
     */
    void dataValidation() throws Exception;

    /**
     * To Verify Approved Digital decision page
     *
     * @throws Exception
     */
     void verifyApprovedDigital() throws Exception;

    /**
     * To Verify Approved Digital decision page and accept the LOC
     *
     * @throws Exception
     */
     void approvedDigitalAccept() throws Exception;

    /**
     * To Verify Approved Digital decision page and decline the LOC
     *
     * @throws Exception
     */
     void approvedDigitalDecline() throws Exception;

    /**
     * To Verify Approved Digital decision page and conclude the APDL application
     *
     * @throws Exception
     */
     void verifyAPDLIsComplete()throws Exception;

    /**
     * To populate Employment details
     *
     * @throws Exception
     */
    void enhancedEmploymentInfo() throws Exception;

    /**
     * To Verify Approved Branch decision page and conclude the APDL application
     *
     * @throws Exception
     */
     void verifyAPBRDecisionPageAndExit() throws Exception;

    /**
     * To verify the user has successfully exited
     *
     * @throws Exception
     */
     void verifyUserHasExitedDLOCApplication() throws Exception;

    /**
     * To Verify Turn down decision page
     *
     * @throws Exception
     */
    void verifyTurnDownPage() throws Exception;

    /**
     * To populate Income Source for TurnDown Decision page
     *
     * @throws Exception
     */
     void incomeSourceTurnDown(String incomeAmount) throws Exception;

    /**
     * To click PAPLOC Continue button on product info page
     *
     * @throws Exception
     */
    void clickContinueOnProductInfoPagePAPLOC()throws Exception;

    /**
     * To confirm PAPLOC terms and conditions
     *
     * @throws Exception
     */
    void confirmPAPLOCTermsAndCondition() throws Exception;

    /**
     * To populate PAPLOC Review page I live her since date
     *
     * @throws Exception
     */
     void reviewPagePAPLOCLiveHereSince() throws Exception;

    /**
     * To populate PAPLOC Review page Work Address
     *
     * @throws Exception
     */
     void reviewPagePAPLOCWorkAddress() throws Exception;

    /**
     * To populate PAPLOC Optional Insurance
     *
     * @throws Exception
     */
    void optionalInsurancePAPLOC() throws Exception;

    /**
     * To Populate IncomeSource for Pending decision page
     *
     * @throws Exception
     */
    void incomeSourcePending() throws Exception;

    /**
     * To validate IncomeSource for Pending decision page
     *
     * @throws Exception
     */
    void  validatePendingDecisionFormPage() throws Exception;

    /**
     * To validate the PAPLOC Decision Page
     *
     * @throws Exception
     */
    void verifyPAPLOCApprovedDecisionPage() throws Exception;

    /**
     * To Populate the PAPLOC review page address
     *
     * @throws Exception
     */
    void populatePAPLOCReviewPageAddress() throws Exception;

    /**
     * To Populate review page with no change
     *
     * @throws Exception
     */
    void reviewPageNoChange() throws Exception;

    /**
     * To verify Ineligible Page
     *
     * @throws Exception
     */
     void verifyIneligibleDecisionPage() throws Exception;

    /**
     * To interact with PACLI Banner "continue button"
     *
     * @throws Exception
     */
    void clickPACLIBannerContinue() throws Exception;

    /**
     * To populate the PACLI product info page
     *
     * @throws Exception
     */
     void PACLIProductInfoPage()throws Exception;

    /**
     * To checkmark the PACLI terms and conditions checkbox
     *
     * @throws Exception
     */
    void PACLITermsAndConditionPage()throws Exception;

    /**
     * To Provide LiveHereSince date in PACLI review page
     *
     * @throws Exception
     */
    void PACLILiveHereSinceDate()throws Exception;


    /**
     *To provide Phone Input in PACLI review page
     *
     * @throws Exception
     */
    void PACLIPhoneInput()throws Exception;

    /**
     * To click on RACLI link for VisitBranch Scenario
     *
     * @throws Exception
     */
    void RACLIApplicationLinkVisitBranch()throws Exception;

    /**
     * To click on RACLI Link
     *
     * @throws Exception
     */
     void RACLIApplicationLink()throws Exception;

    /**
     * To verify and interact with RACLI product info page
     *
     * @throws Exception
     */
    void RACLIProductInfoPage()throws Exception;

    /**
     * To verify RACLI visit branch page
     *
     * @throws Exception
     */
    void RACLIVisitBranchVerification()throws Exception;

    /**
     * To verify RACLI Optional Insurance
     *
     * @throws Exception
     */
    void RACLIOptionalInsuranceVerification()throws Exception;
}

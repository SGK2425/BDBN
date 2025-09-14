package com.quantum.interfaces;

public interface ManageProfileInterface {
    /**
     * click on header profile link
     *
     * @throws Exception
     */
    void clickOnProfileLink() throws Exception;
     /**
     * click at Verified Me card
     *
     * @throws Exception
     */
     void clickVerifiedMeCard() throws Exception;
    /**
     * VerifyContinueButton
     * @throws Exception
     */
    void verifyContinueButton() throws Exception;

    /**
     * Click on Cancel Button for Verified Me
     * @throws Exception
     */
    void clickCancelButton() throws Exception;
    /**
     * Click on Leave Button after Cancel
     * @throws Exception
     */
    void clickLeaveButton() throws Exception;
    /**
     * CLick on Stay after Cancel
     * @throws Exception
     */
    void clickStayButton() throws Exception;
    /**
     * Verify VMe static screen content
     * @throws Exception
     */
    void verifyVmeStaticScreenContent() throws  Exception;
    /**
     * VerifyVMeCard
     * @throws Exception
     */
    void verifyVMeCard() throws  Exception;
    /**
     * Verify BannerSubBanner Text
     * @throws Exception
     */
    void verifyBannerSubBannerText() throws  Exception;
    /**
     * click on Profile and Settings
     * @throws Exception
     */
    void clickProfileandSettings() throws Exception;
    /**
     * login using temp password
     *
     * @throws Exception
     */
    void loginWithTempPassword() throws Exception;

    /**
     * click Review security settings from Profile page
     *
     * @throws Exception
     */
    void clickReviewSecuritySettings() throws Exception;
    /**
     * go to change password screen
     * @throws Exception
     */
    void goToChangePasswordScreen() throws Exception;
    /**
     * verify Security Settings page
     *
     * @throws Exception
     */
    void verifySecuritySettingsPage() throws Exception;
    /**
     * Verify Title of My profile page
     * @throws Exception
     */
    void verifyMyProfileTitle() throws Exception;
    /**
     * Verify profile subsection on My profile landing page
     * @throws Exception
     */
    void verifyProfileSubSection() throws Exception;
    /**
     * navigate to profile page
     * @throws Exception
     */
    void navigateToProfilePage() throws Exception;
    /**
     * Click and Verify navigation to My profile landing page
     * @throws Exception
     */
    void navigateToMyProfileLandingPage() throws Exception;
    /**
     * Verify no email banner error text
     * @throws Exception
     */
    void verifyNoEmailBannerError() throws Exception;
    /**
     * Verify contact info section
     * @throws Exception
     */
    void verifyContactInfoSection() throws Exception;
    /**
     * Verify employment info details
     * @throws Exception
     */
    void verifyProfileEmploymentDetails() throws Exception;
    /**
     * Verify Primary International Address
     * @throws Exception
     */
    void verifyPrimaryInternationalAddress() throws Exception;
    /**
     * Verify Physical Address
     * @throws Exception
     */
    void verifyPhysicalAddress() throws Exception;
    /**
     * Verify Non Physical Address warning and address outline
     * @throws Exception
     */
    void verifyNonPhysicalAddressWarning() throws Exception;
    /**
     * Verify Primary Physical Canadian Address
     * @throws Exception
     */
    void verifyPrimaryPhysicalCanadianAddress() throws Exception;
    /**
     * Verify Primary Po Box Canadian Address
     * @throws Exception
     */
    void verifyPrimaryPoBoxCanadianAddress() throws Exception;
    /** Verify banner for Primary International Address Invalid
     * @throws Exception
     */
    void verifyBannerErrorPrimaryInternationalAddressIsInvalid() throws Exception;
    /**
     * Verify Physical Address is suppressed on my profile page
     * @throws Exception
     */
    void verifySuppressPhysicalAddress() throws Exception;
    /**
     * Click on "Edit" button on Your Information page
     * @throws Exception
     */
    void goToEditYourInformationTakeOverPage() throws Exception;
    /**
     * Click on "Edit" button on Physical Address page
     * @throws Exception
     */
    void goToEditPhysicalAddressTakeOverPage() throws Exception;
    /**
     * Click on View Statements button
     * @throws Exception
     */
    void clickViewStatementsButton() throws Exception;
    /**
     * Click Privacy and security button
     * @throws Exception
     */
    void clickPrivacyAndSecurityButton() throws Exception;
    /**
     * Click Change password section
     * @throws Exception
     */
    void clickChangePasswordSection() throws Exception;
    /**
     *Verify Privacy and Setting
     * @throws Exception
     */
    void verifyPrivacySettingScreen() throws Exception;
    /**
     * Click Challenge Questions section
     * @throws Exception
     */
    void clickChallengeQuestionsSection() throws Exception;
    /**
     * Click and open Alerts Preferences page
     * @throws Exception
     */
    void navigateToAlertPreferences() throws Exception;
    /** check and navigate to Account Documents
     * @throws Exception
     */
    void navigateToAccountDocuments() throws Exception;

}

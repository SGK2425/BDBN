package com.quantum.interfaces;

public interface PowerSwitchInterface {
    /**
     * Verify PowerSwitch screen Header.
     * @throws Exception
     */
    void verifyPowerSwitchScreenHeader() throws Exception;

    /**
     * Verify PowerSwitch screen content.
     * @throws Exception
     */
    void verifyPowerSwitchScreenContent() throws Exception;

    /**
     * Verify PowerSwitch external link is present on landing page.
     * @throws Exception
     */
    void verifyPowerSwitchExternalLinkIsPresent() throws Exception;

    /**
     * Click on JumpToPowerSwitch Link
     * @throws Exception
     */
    void clickOnPowerSwitchExternalLink() throws Exception;

    /**
     * Verify PowerSwitch external link is not present on landing page.
     * @throws Exception
     */
    void verifyPowerSwitchExternalLinkIsNotPresent() throws Exception;

    /**
     * Click on JumpToPowerSwitch Link
     * @throws Exception
     */
    void clickOnBreadCrumbLink() throws Exception;

    /**
     * Verify Breadcrumb link.
     * @throws Exception
     */
    void verifyDynamicBreadcrumbLabelAndNavigation() throws Exception;

    /**
     * Verify Profile link.
     * @throws Exception
     */
    void verifyProfileLink() throws Exception;

    /**
     * Click on Profile link.
     * @throws Exception
     */
    void clickOnProfileLink() throws Exception;

    /**
     * Verify PowerSwitch screen address validation failure error banner message and code.
     *
     * @throws Exception
     */
    void verifyAddressValidationFailureErrorBanner() throws Exception;

    /**
     * Verify PowerSwitch screen primary phone (missing home phone) validation failure error banner message and code.
     *
     * @throws Exception
     */
    void verifyPrimaryPhoneValidationFailureErrorBanner() throws Exception;

    /**
     * Verify PowerSwitch error banner message when all the account are not eligible.
     *
     * @throws Exception
     */
    void verifyAllAccountsNotEligibleErrorBanner() throws Exception;

    /**
     * Verify the External Power Switch URL
     * @throws Exception
     */
    void verifyExternalPowerSwitchURL() throws Exception;
}

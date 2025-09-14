package com.quantum.steps.ui.billPayment.powerSwitch.landingPage;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import cucumber.api.java.en.Then;
import com.quantum.steps.PageObject_Base;

public class PowerSwitchSteps extends PageObject_Base {

    /**
     * Verify PowerSwitch screen header text
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @Then("Verify PowerSwitch screen header")
    public void verifyPowerSwitchScreenHeader() throws Exception {
        Logger.logStep("Verify PowerSwitch Screen Header");
        powerSwitch.verifyPowerSwitchScreenHeader();
    }

    /**
     * Click on BreadCrumb link on PowerSwitch landing page
     * <p>
     * throws Exception
     */

    @QAFTestStep
    @Then("Click on BreadCrumb link on PowerSwitch landing page")
    public void clickOnBreadCrumbLink() throws Exception {
        Logger.logStep("Clicking on BreadCrumb link on PowerSwitch landing page");
        powerSwitch.clickOnBreadCrumbLink();
    }

    /**
     * Click on Profile link on PowerSwitch landing page
     * <p>
     * throws Exception
     */

    @QAFTestStep
    @Then("Click on Profile link on PowerSwitch landing page")
    public void clickOnProfileLink() throws Exception {
        Logger.logStep("Clicking on Profile link on PowerSwitch landing page");
        powerSwitch.clickOnProfileLink();
    }

    /**
     * Verify content of the PowerSwitch feature brief description.
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @Then("Verify content of PowerSwitch feature description")
    public void verifyPowerSwitchScreenContent() throws Exception {
        Logger.logStep("Verify PowerSwitch Screen Content");
        powerSwitch.verifyPowerSwitchScreenContent();
    }

    /**
     * Verify PowerSwitch external link is present on landing page.
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @Then("Verify PowerSwitch External Link is Present")
    public void verifyPowerSwitchExternalLinkIsPresent() throws Exception {
        Logger.logStep("Verify PowerSwitch External is Present");
        powerSwitch.verifyPowerSwitchExternalLinkIsPresent();
    }

    /**
     * Click on PowerSwitch external link is present on landing page.
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @Then("Click on PowerSwitch external link is present on landing page")
    public void clickPowerSwitchExternalLinkIsPresent() throws Exception {
        Logger.logStep("Click on PowerSwitch external link is present on landing page");
        powerSwitch.clickOnPowerSwitchExternalLink();
    }

    /**
     * Verify PowerSwitch external link is not present on landing page.
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @Then("Verify PowerSwitch External Link is Not Present")
    public void verifyPowerSwitchExternalLinkIsNotPresent() throws Exception {
        Logger.logStep("Verify PowerSwitch External is Present");
        powerSwitch.verifyPowerSwitchExternalLinkIsNotPresent();
    }

    /**
     * Verify PowerSwitch screen breadcrumb link behavior.
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @Then("Verify PowerSwitch screen breadcrumb link")
    public void verifyPowerSwitchScreenBreadCrumbLink() throws Exception {
        Logger.logStep("Verify PowerSwitch Screen breadcrumb link");
        powerSwitch.verifyDynamicBreadcrumbLabelAndNavigation();
    }

    /**
     * Verify PowerSwitch screen Profile link behavior.
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @Then("Verify PowerSwitch screen Profile link")
    public void verifyPowerSwitchScreenProfileLink() throws Exception {
        Logger.logStep("Verify PowerSwitch Screen breadcrumb link");
        powerSwitch.verifyProfileLink();
    }

    /**
     * Verify PowerSwitch External Launched url.
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @Then("Verify PowerSwitch External Launched url")
    public void verifyPowerSwitchExternalURL() throws Exception {
        Logger.logStep("Verify PowerSwitch External Launched url");
        powerSwitch.verifyExternalPowerSwitchURL();
    }

    /**
     * Verify content of PowerSwitch address validation failure error banner message and code
     * <p>
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify PowerSwitch Page With Address Validation Failure Error Banner Message and Code")
    public void verifyPowerSwitchAddressValidationErrorBanner() throws Exception {
        Logger.logStep("Verify PowerSwitch Address Validation Failure Error Banner Message and Code");
        powerSwitch.verifyAddressValidationFailureErrorBanner();
    }

    /**
     * Verify content of PowerSwitch primary phone (missing mobile phone) validation failure error banner message and code
     * <p>
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify PowerSwitch Page With Primary Phone Validation Failure Error Banner Message and Code")
    public void verifyPowerSwitchPhoneValidationErrorBanner() throws Exception {
        Logger.logStep("Verify PowerSwitch Primary Phone Validation Failure Error Banner Message and Code");
        powerSwitch.verifyPrimaryPhoneValidationFailureErrorBanner();
    }

    /**
     * Verify content of PowerSwitch all accounts not eligible error banner message and code
     * <p>
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify PowerSwitch Page With All Accounts Not Eligible Failure Error Banner Message")
    public void verifyPowerSwitchNoAccountsEligibleErrorBanner() throws Exception {
        Logger.logStep("Verify PowerSwitch All Accounts Not Eligible Error Banner Message");
        powerSwitch.verifyAllAccountsNotEligibleErrorBanner();
    }

}

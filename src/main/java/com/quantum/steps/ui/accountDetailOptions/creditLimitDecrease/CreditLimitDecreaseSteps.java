package com.quantum.steps.ui.accountDetailOptions.creditLimitDecrease;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class CreditLimitDecreaseSteps extends PageObject_Base {
    /**
     * Verify Credit Limit Decrease Modal Opened
     * @throws Exception
     */
    @QAFTestStep
    @When("^Verify Credit Limit Decrease Modal Opened$")
    public void verifyCreditLimitDecreaseModalOpened() throws Exception {
        Logger.logStep("Verify Credit Limit Decrease Modal Opened");
        creditLimitDecrease.verifyCreditLimitDecreaseModalOpened();
    }

    /**
     * Verify Credit Limit Decrease Form Field Validations
     * @throws Exception
     */
    @QAFTestStep
    @When("^Verify Credit Limit Decrease Form Field Validations$")
    public void verifyFormFieldValidations() throws Exception {
        Logger.logStep("Verify Credit Limit Decrease Form Field Validations");
        creditLimitDecrease.verifyFormFieldValidations();
    }

    /**
     * User Enters Valid Data to Credit Limit Decrease Form
     * @throws Exception
     */
    @QAFTestStep
    @When("^User Enters Valid Data to Credit Limit Decrease Form$")
    public void userEntersValidDataToForm() throws Exception {
        Logger.logStep("User Enters Valid Data to Credit Limit Decrease Form");
        creditLimitDecrease.userEntersValidDataToForm();
    }

    /**
     * User Click Decrease Credit Limit Primary Button
     * @throws Exception
     */
    @QAFTestStep
    @When("^User Click Credit Limit Decrease Primary Button$")
    public void userClickPrimaryButton() throws Exception {
        Logger.logStep("User Click Decrease Credit Limit Primary Button");
        creditLimitDecrease.userClickPrimaryButton();
    }

    /**
     * Verify Credit Limit Decrease Modal Components
     * @throws Exception
     */
    @QAFTestStep
    @When("^Verify Credit Limit Decrease Modal Components$")
    public void verifyModalComponents() throws Exception {
        Logger.logStep("Verify Credit Limit Decrease Modal Components");
        creditLimitDecrease.verifyModalComponents();
    }

    /**
     * User Click Credit Limit Decrease Exit Button
     * @throws Exception
     */
    @QAFTestStep
    @When("^User Click Credit Limit Decrease Exit Button$")
    public void userClickExitButton() throws Exception {
        Logger.logStep("User Click Credit Limit Decrease Exit Button");
        creditLimitDecrease.userClickExitButton();
    }

    /**
     * User Click Credit Limit Decrease Close Icon
     * @throws Exception
     */
    @QAFTestStep
    @When("^User Click Credit Limit Decrease Close Icon$")
    public void userClickCloseIcon() throws Exception {
        Logger.logStep("User Click Credit Limit Decrease Close Icon");
        creditLimitDecrease.userClickCloseIcon();
    }

    /**
     * Verify Decrease Credit Limit Success Banner Displayed on Manage Account Hub Page
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Decrease Credit Limit Success Banner Displayed on Manage Account Hub Page$")
    public void verifySuccessBannerDisplayed() throws Exception {
        Logger.logStep("Verify Decrease Credit Limit Success Banner Displayed on Manage Account Hub Page");
        creditLimitDecrease.verifySuccessBannerDisplayed();
    }

    /**
     * User Click on Close Button for Decrease Credit Limit Success Banner on Manage Account Hub Page
     * @throws Exception
     */
    @QAFTestStep
    @Then("^User Click on Close Button for Decrease Credit Limit Success Banner on Manage Account Hub Page$")
    public void userClickOnCloseButtonOfSuccessBanner() throws Exception {
        Logger.logStep("User Click on Close Button for Decrease Credit Limit Success Banner on Manage Account Hub Page$");
        creditLimitDecrease.userClickOnCloseButtonOfSuccessBanner();
    }

    /**
     * Verify Credit Limit Success Banner Disappear on Manage Account Hub Page
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Credit Limit Success Banner Disappear on Manage Account Hub Page$")
    public void verifySuccessBannerDisappear() throws Exception {
        Logger.logStep("Verify Credit Limit Success Banner Disappear on Manage Account Hub Page");
        creditLimitDecrease.verifySuccessBannerDisappear();
    }
}

package com.quantum.steps.ui.investmentAccount.gic;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class PurchaseGICSteps extends PageObject_Base {
    /**
     * Verify Purchase GIC Takeover Opened
     * @throws Exception
     */
    @QAFTestStep
    @When("^Verify Purchase GIC Takeover Opened$")
    public void verifyPurchaseGICTakeoverOpened() throws Exception {
        Logger.logStep("Verify Purchase GIC Takeover Opened");
        purchaseGIC.verifyTakeoverOpenedOrClosed(true);
    }

    /**
     * Purchase GIC Takeover Is Not Opened
     * @throws Exception
     */
    @QAFTestStep
    @Given("^Purchase GIC Takeover Is Not Opened$")
    public void verifyPurchaseGICTakeoverNotOpened() throws Exception {
        Logger.logStep("Purchase GIC Takeover Is Not Opened");
        purchaseGIC.verifyTakeoverOpenedOrClosed(false);
    }

    /**
     * User Close Purchase GIC Takeover
     * @throws Exception
     */
    @QAFTestStep
    @Given("^User Close Purchase GIC Takeover$")
    public void userClosePurchaseGICTakeover() throws Exception {
        Logger.logStep("User Close Purchase GIC Takeover");
        purchaseGIC.verifyTakeoverOpenedOrClosed(false);
    }

    /**
     * User is on Purchase GIC Takeover on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Given("^User is on Purchase GIC Takeover on Step \"(.+)\"$")
    public void userIsOnPurchaseGICTakeoverStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("User is on Purchase GIC Takeover on Step %s", currentStep));
        purchaseGIC.verifyUserIsOnTakeoverStepX(currentStep);
    }

    /**
     * Verify Purchase GIC Takeover on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Purchase GIC Takeover on Step \"(.+)\"$")
    public void verifyPurchaseGICTakeoverOnStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Verify Purchase GIC Takeover on Step %s", currentStep));
        purchaseGIC.verifyTakeoverOnStepX(currentStep);
    }

    /**
     * User Click on Purchase GIC Primary Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Purchase GIC Takeover Primary Button on Step \"(.+)\"$")
    public void clickOnPurchaseGICTakeoverPrimaryButton(int currentStep) throws Exception {
        Logger.logStep(String.format("User Click on Purchase GIC Primary Button"));
        purchaseGIC.clickOnTakeoverPrimaryButton(currentStep);
    }

    /**
     * User Click on Purchase GIC Takeover Exit Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Purchase GIC Takeover Exit Button on Step \"(.+)\"$")
    public void clickOnPurchaseGICTakeoverExitButton(int currentStep) throws Exception {
        Logger.logStep(String.format("User Click on Purchase GIC Exit Button"));
        purchaseGIC.clickOnTakeoverExitButton(currentStep);
    }

    /**
     * User Click on Purchase GIC Takeover Edit Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Purchase GIC Takeover Edit Button$")
    public void clickOnPurchaseGICTakeoverEditButton() throws Exception {
        Logger.logStep(String.format("User Click on Purchase GIC Takeover Edit Button"));
        purchaseGIC.clickOnTakeoverEditButton();
    }

    /**
     * Verify Purchase GIC Confirm Cancellation Components
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Purchase GIC Confirm Cancellation Components on Step \"(.+)\"$")
    public void verifyPurchaseGICConfirmCancellationComponents(int currentStep) throws Exception {
        Logger.logStep(String.format("Verify Purchase GIC Confirm Cancellation Components"));
        purchaseGIC.verifyConfirmCancellationComponents(currentStep);
    }

    /**
     * User Click on Purchase GIC Confirm Cancellation Stay Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Purchase GIC Confirm Cancellation Stay Button on Step \"(.+)\"$")
    public void clickOnPurchaseGICTakeoverStayButton(int currentStep) throws Exception {
        Logger.logStep(String.format("User Click on Purchase GIC Confirm Cancellation Stay Button"));
        purchaseGIC.clickOnTakeoverStayButton(currentStep);
    }

    /**
     * User Click on Purchase GIC Confirm Cancellation Leave Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Purchase GIC Confirm Cancellation Leave Button on Step \"(.+)\"$")
    public void clickOnPurchaseGICTakeoverLeaveButton(int currentStep) throws Exception {
        Logger.logStep(String.format("User Click on Purchase GIC Confirm Cancellation Leave Button"));
        purchaseGIC.clickOnTakeoverLeaveButton(currentStep);
    }

    /**
     * Verify Purchase GIC Contact Details on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Purchase GIC Contact Details on Step \"(.+)\"$")
    public void verifyPurchaseGICContactDetailsOnStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Verify Purchase GIC Contact Details on Step %s", currentStep));
        purchaseGIC.verifyContactDetailsOnStep(currentStep);
    }

    /**
     * Verify Purchase GIC Percentage Details on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Purchase GIC Percentage Details on Step \"(.+)\"$")
    public void verifyPurchaseGICContactPercentageOnStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Verify Purchase GIC Percentage Details on Step %s", currentStep));
        purchaseGIC.verifyPercentageDetailsOnStep(currentStep);
    }

    /**
     * Verify Purchase GIC Form Initial View
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Purchase GIC Form Initial View$")
    public void verifyPurchaseGICFormInitialView() throws Exception {
        Logger.logStep(String.format("Verify Purchase GIC Form Initial View"));
        purchaseGIC.verifyInitialView();
    }

    /**
     * User Initiate Purchase GIC
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Initiate Purchase GIC With \"(.+)\" Investment Option Selected and Has an Existing GIC \"(.+)\"$")
    public void initiatePurchaseGIC(String investmentOption, boolean hasAnExistingGIC) throws Exception {
        Logger.logStep(String.format("User Initiate Purchase GIC %s", hasAnExistingGIC));
        purchaseGIC.initiate(investmentOption, hasAnExistingGIC);
    }

    /**
     * Verify Purchase GIC Form Components
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Purchase GIC Form Components$")
    public void verifyPurchaseGICFormComponents() throws Exception {
        Logger.logStep(String.format("Verify Purchase GIC Form Components"));
        purchaseGIC.verifyFormComponents();
    }

    /**
     * User Enters Valid Data to Purchase GIC Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Enters Valid Data to Purchase GIC Form$")
    public void userEntersValidDataToPurchaseGICForm() throws Exception {
        Logger.logStep(String.format("User Enters Valid Data to Purchase GIC Form"));
        purchaseGIC.userEntersValidDataToForm();
    }

    /**
     * Verify Purchase GIC Details Based on Data Provided by User
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Purchase GIC Details Based on Data Provided by User$")
    public void verifyPurchaseGICDetailsBasedOnDataProvidedByUser() throws Exception {
        Logger.logStep(String.format("Verify Purchase GIC Details Based on Data Provided by User"));
        purchaseGIC.verifyDetailsBasedOnDataProvidedByUser();
    }

    /**
     * Verify Purchase GIC Confirmation Details
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Purchase GIC Confirmation Details$")
    public void verifyPurchaseGICConfirmationDetails() throws Exception {
        Logger.logStep(String.format("Verify Purchase GIC Confirmation Details"));
        purchaseGIC.verifyConfirmationDetails();
    }

    /**
     * Verify Purchase GIC Required Field Validation on Initial View
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Purchase GIC Required Field Validation on Initial View$")
    public void verifyPurchaseGICRequiredFieldValidationOnInitialView() throws Exception {
        Logger.logStep(String.format("Verify Purchase GIC Required Field Validation"));
        purchaseGIC.verifyRequiredFieldValidationOnInitialView();
    }

    /**
     * Verify Purchase GIC Required Field Validation
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Purchase GIC Required Field Validation$")
    public void verifyPurchaseGICRequiredFieldValidation() throws Exception {
        Logger.logStep(String.format("Verify Purchase GIC Required Field Validation"));
        purchaseGIC.verifyRequiredFieldValidation();
    }

    /**
     * Verify Purchase GIC Job Related Field Validation
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Purchase GIC Job Related Field Validation$")
    public void verifyPurchaseGICJobRelatedFieldValidation() throws Exception {
        Logger.logStep(String.format("Verify Purchase GIC Job Related Field Validation"));
        purchaseGIC.verifyJobRelatedFieldValidation();
    }

    /**
     * Verify Purchase GIC Format Field Validation
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Purchase GIC Format Field Validation$")
    public void verifyPurchaseGICFormatFieldValidation() throws Exception {
        Logger.logStep("Verify Purchase GIC Field Validation");
        purchaseGIC.verifyFormatFieldValidation();
    }

    /**
     * Verify Purchase GIC Amount Format Field Validation
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Purchase GIC Amount Format Field Validation$")
    public void verifyPurchaseGICAmountFormatFieldValidation() throws Exception {
        Logger.logStep("Verify Purchase GIC Amount Format Field Validation");
        purchaseGIC.verifyAmountFormatFieldValidation();
    }

    /**
     * Verify Important Information For Purchase GIC
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Important Information For Purchase GIC$")
    public void verifyPurchaseGICImportantInformation() throws Exception {
        Logger.logStep("Verify Important Information For Purchase GIC");
        purchaseGIC.verifyImportantInformation();
    }

    /**
     * Verify Important Information Links For Purchase GIC
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Important Information Links For Purchase GIC$")
    public void verifyPurchaseGICImportantInformationLinks() throws Exception {
        Logger.logStep("Verify Important Information Links For Purchase GIC");
        purchaseGIC.verifyImportantInformationLinks();
    }

    /**
     * Verify Purchase GIC Form Data Still Persists
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Purchase GIC Form Data Still Persists$")
    public void verifyPurchaseGICFormDataStillPersists() throws Exception {
        Logger.logStep(String.format("Verify Purchase GIC Form Data Still Persists"));
        purchaseGIC.verifyFormDataStillPersists();
    }

    /**
     * User Confirms that He Will be the Only One Using this Account as "true/false"
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Confirms that He Will be the Only One Using this Account as \"(.+)\" on Purchase GIC Form$")
    public void userConfirmsWhoWillUseTheAccountOnPurchaseGIC(boolean onlyOneUsingAccount) throws Exception {
        Logger.logStep(String.format("User Confirms that He Will be the Only One Using this Account as \"%s\" on Purchase GIC Form", onlyOneUsingAccount));
        purchaseGIC.userConfirmsWhoWillUseTheAccount(onlyOneUsingAccount);
    }

    /**
     * User Enters Invalid SIN to Purchase GIC Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Enters Invalid SIN to Purchase GIC Form$")
    public void userEntersInvalidSinToPurchaseGICForm() throws Exception {
        Logger.logStep(String.format("User Enters Invalid SIN to Purchase GIC Form"));
        purchaseGIC.userEntersInvalidSin();
    }

    /**
     * Verify Purchase GIC Invalid SIN Format Field Validation
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Purchase GIC Invalid SIN Format Field Validation$")
    public void verifyPurchaseGICInvalidSinFormatFieldValidation() throws Exception {
        Logger.logStep("Verify Purchase GIC Invalid SIN Format Field Validation");
        purchaseGIC.verifyInvalidSin();
    }

    /**
     * Verify the Content on Purchase GIC Takeover Initial Step
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify the Content on Purchase GIC Takeover Initial Step$")
    public void verifyContentOnPurchaseGICInitialStep() throws Exception {
        Logger.logStep(String.format("Verify the Content on Purchase GIC Takeover Initial Step"));
        purchaseGIC.verifyContentOnInitialStep();
    }

    /**
     * Verify the Navigation Links on Purchase GIC Takeover Initial Step
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify the Navigation Links on Purchase GIC Takeover Initial Step$")
    public void verifyNavigationLinksOnPurchaseGICTakeoverInitialStep() throws Exception {
        Logger.logStep(String.format("Verify the Navigation Links on Purchase GIC Takeover Initial Step"));
        purchaseGIC.verifyNavigationLinks();
    }

    /**
     * Verify Update Contact Details Navigation from Purchase GIC Takeover
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Update Contact Details Navigation from Purchase GIC Takeover$")
    public void verifyUpdateContactDetailsNavigationFromPurchaseGIC() throws Exception {
        Logger.logStep(String.format(" Verify Update Contact Details Navigation from Purchase GIC Takeover"));
        purchaseGIC.verifyUpdateContactDetailsNavigation();
    }

    /**
     * Verify Purchase GIC Form Tooltips
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Purchase GIC Form Tooltips$")
    public void verifyPurchaseGICFormTooltips() throws Exception {
        Logger.logStep(String.format("Verify Purchase GIC Form Tooltips"));
        purchaseGIC.verifyFormTooltips();
    }

    /**
     * Verify Problem With Your Address Screen Appears in Purchase GIC Takeover
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Problem With Your Address Screen Appears on Purchase GIC Takeover$")
    public void verifyProblemWithYourAddressScreenAppearsOnPurchaseGIC() throws Exception {
        Logger.logStep(String.format("Verify Problem With Your Address Screen Appears in Purchase GIC Takeover"));
        purchaseGIC.verifyProblemWithYourAddressScreen();
    }
}
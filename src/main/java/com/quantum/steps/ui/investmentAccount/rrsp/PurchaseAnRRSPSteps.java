package com.quantum.steps.ui.investmentAccount.rrsp;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class PurchaseAnRRSPSteps extends PageObject_Base {
    /**
     * Verify Purchase an RRSP Takeover Opened
     * @throws Exception
     */
    @QAFTestStep
    @When("^Verify Purchase an RRSP Takeover Opened$")
    public void verifyPurchaseAnRRSPTakeoverOpened() throws Exception {
        Logger.logStep("Verify Purchase an RRSP Takeover Opened");
        purchaseAnRRSP.verifyTakeoverOpenedOrClosed(true);
    }

    /**
     * Purchase an RRSP Takeover Is Not Opened
     * @throws Exception
     */
    @QAFTestStep
    @Given("^Purchase an RRSP Takeover Is Not Opened$")
    public void verifyPurchaseAnRRSPTakeoverNotOpened() throws Exception {
        Logger.logStep("Purchase an RRSP Takeover Is Not Opened");
        purchaseAnRRSP.verifyTakeoverOpenedOrClosed(false);
    }

    /**
     * User Close Purchase an RRSP Takeover
     * @throws Exception
     */
    @QAFTestStep
    @Given("^User Close Purchase an RRSP Takeover$")
    public void userClosePurchaseAnRRSPTakeover() throws Exception {
        Logger.logStep("User Close Purchase an RRSP Takeover");
        purchaseAnRRSP.verifyTakeoverOpenedOrClosed(false);
    }

    /**
     * User is on Purchase an RRSP Takeover on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Given("^User is on Purchase an RRSP Takeover on Step \"(.+)\"$")
    public void userIsOnPurchaseAnRRSPTakeoverStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("User is on Purchase an RRSP Takeover on Step %s", currentStep));
        purchaseAnRRSP.verifyUserIsOnTakeoverStepX(currentStep);
    }

    /**
     * Verify Purchase an RRSP Takeover on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Purchase an RRSP Takeover on Step \"(.+)\"$")
    public void verifyPurchaseAnRRSPTakeoverOnStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Verify Purchase an RRSP Takeover on Step %s", currentStep));
        purchaseAnRRSP.verifyTakeoverOnStepX(currentStep);
    }

    /**
     * User Click on Purchase an RRSP Primary Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Purchase an RRSP Takeover Primary Button on Step \"(.+)\"$")
    public void clickOnPurchaseAnRRSPTakeoverPrimaryButton(int currentStep) throws Exception {
        Logger.logStep(String.format("User Click on Purchase an RRSP Primary Button"));
        purchaseAnRRSP.clickOnTakeoverPrimaryButton(currentStep);
    }

    /**
     * User Click on Purchase an RRSP Takeover Exit Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Purchase an RRSP Takeover Exit Button on Step \"(.+)\"$")
    public void clickOnPurchaseAnRRSPTakeoverExitButton(int currentStep) throws Exception {
        Logger.logStep(String.format("User Click on Purchase an RRSP Exit Button"));
        purchaseAnRRSP.clickOnTakeoverExitButton(currentStep);
    }

    /**
     * User Click on Purchase an RRSP Takeover Edit Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Purchase an RRSP Takeover Edit Button$")
    public void clickOnPurchaseAnRRSPTakeoverEditButton() throws Exception {
        Logger.logStep(String.format("User Click on Purchase an RRSP Takeover Edit Button"));
        purchaseAnRRSP.clickOnTakeoverEditButton();
    }

    /**
     * Verify Purchase an RRSP Confirm Cancellation Components
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Purchase an RRSP Confirm Cancellation Components on Step \"(.+)\"$")
    public void verifyPurchaseAnRRSPConfirmCancellationComponents(int currentStep) throws Exception {
        Logger.logStep(String.format("Verify Purchase an RRSP Confirm Cancellation Components"));
        purchaseAnRRSP.verifyConfirmCancellationComponents(currentStep);
    }

    /**
     * User Click on Purchase an RRSP Confirm Cancellation Stay Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Purchase an RRSP Confirm Cancellation Stay Button on Step \"(.+)\"$")
    public void clickOnPurchaseAnRRSPTakeoverStayButton(int currentStep) throws Exception {
        Logger.logStep(String.format("User Click on Purchase an RRSP Confirm Cancellation Stay Button"));
        purchaseAnRRSP.clickOnTakeoverStayButton(currentStep);
    }

    /**
     * User Click on Purchase an RRSP Confirm Cancellation Leave Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Purchase an RRSP Confirm Cancellation Leave Button on Step \"(.+)\"$")
    public void clickOnPurchaseAnRRSPTakeoverLeaveButton(int currentStep) throws Exception {
        Logger.logStep(String.format("User Click on Purchase an RRSP Confirm Cancellation Leave Button"));
        purchaseAnRRSP.clickOnTakeoverLeaveButton(currentStep);
    }

    /**
     * Verify Purchase an RRSP Contact Details on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Purchase an RRSP Contact Details on Step \"(.+)\"$")
    public void verifyPurchaseAnRRSPContactDetailsOnStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Verify Purchase an RRSP Contact Details on Step %s", currentStep));
        purchaseAnRRSP.verifyContactDetailsOnStep(currentStep);
    }

    /**
     * Verify Purchase an RRSP Percentage Details on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Purchase an RRSP Percentage Details on Step \"(.+)\"$")
    public void verifyPurchaseAnRRSPContactPercentageOnStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Verify Purchase an RRSP Percentage Details on Step %s", currentStep));
        purchaseAnRRSP.verifyPercentageDetailsOnStep(currentStep);
    }

    /**
     * Verify Purchase an RRSP Form Initial View
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Purchase an RRSP Form Initial View$")
    public void verifyPurchaseAnRRSPFormInitialView() throws Exception {
        Logger.logStep(String.format("Verify Purchase an RRSP Form Initial View"));
        purchaseAnRRSP.verifyInitialView();
    }

    /**
     * User Initiate Purchase an RRSP
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Initiate Purchase an RRSP With \"(.+)\" Investment Option Selected and Has an Existing RRSP \"(.+)\"$")
    public void initiatePurchaseAnRRSP(String investmentOption, boolean hasAnExistingRRSP) throws Exception {
        Logger.logStep(String.format("User Initiate Purchase an RRSP %s", hasAnExistingRRSP));
        purchaseAnRRSP.initiate(investmentOption, hasAnExistingRRSP);
    }

    /**
     * Verify Purchase an RRSP Form Components
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Purchase an RRSP Form Components$")
    public void verifyPurchaseAnRRSPFormComponents() throws Exception {
        Logger.logStep(String.format("Verify Purchase an RRSP Form Components"));
        purchaseAnRRSP.verifyFormComponents();
    }

    /**
     * User Enters Valid Data to Purchase an RRSP Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Enters Valid Data to Purchase an RRSP Form$")
    public void userEntersValidDataToPurchaseAnRRSPForm() throws Exception {
        Logger.logStep(String.format("User Enters Valid Data to Purchase an RRSP Form"));
        purchaseAnRRSP.userEntersValidDataToForm();
    }

    /**
     * Verify Purchase an RRSP Details Based on Data Provided by User
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Purchase an RRSP Details Based on Data Provided by User$")
    public void verifyPurchaseAnRRSPDetailsBasedOnDataProvidedByUser() throws Exception {
        Logger.logStep(String.format("Verify Purchase an RRSP Details Based on Data Provided by User"));
        purchaseAnRRSP.verifyDetailsBasedOnDataProvidedByUser();
    }

    /**
     * Verify Purchase an RRSP Confirmation Details
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Purchase an RRSP Confirmation Details$")
    public void verifyPurchaseAnRRSPConfirmationDetails() throws Exception {
        Logger.logStep(String.format("Verify Purchase an RRSP Confirmation Details"));
        purchaseAnRRSP.verifyConfirmationDetails();
    }

    /**
     * Verify Purchase an RRSP Required Field Validation on Initial View
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Purchase an RRSP Required Field Validation on Initial View$")
    public void verifyPurchaseAnRRSPRequiredFieldValidationOnInitialView() throws Exception {
        Logger.logStep(String.format("Verify Purchase an RRSP Required Field Validation"));
        purchaseAnRRSP.verifyRequiredFieldValidationOnInitialView();
    }

    /**
     * Verify Purchase an RRSP Required Field Validation
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Purchase an RRSP Required Field Validation$")
    public void verifyPurchaseAnRRSPRequiredFieldValidation() throws Exception {
        Logger.logStep(String.format("Verify Purchase an RRSP Required Field Validation"));
        purchaseAnRRSP.verifyRequiredFieldValidation();
    }

    /**
     * Verify Purchase an RRSP Job Related Field Validation
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Purchase an RRSP Job Related Field Validation$")
    public void verifyPurchaseAnRRSPJobRelatedFieldValidation() throws Exception {
        Logger.logStep(String.format("Verify Purchase an RRSP Job Related Field Validation"));
        purchaseAnRRSP.verifyJobRelatedFieldValidation();
    }

    /**
     * Verify Purchase an RRSP Format Field Validation
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Purchase an RRSP Format Field Validation$")
    public void verifyPurchaseAnRRSPFormatFieldValidation() throws Exception {
        Logger.logStep("Verify Purchase an RRSP Field Validation");
        purchaseAnRRSP.verifyFormatFieldValidation();
    }

    /**
     * Verify Purchase an RRSP Amount Format Field Validation
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Purchase an RRSP Amount Format Field Validation$")
    public void verifyPurchaseAnRRSPAmountFormatFieldValidation() throws Exception {
        Logger.logStep("Verify Purchase an RRSP Amount Format Field Validation");
        purchaseAnRRSP.verifyAmountFormatFieldValidation();
    }

    /**
     * Verify Important Information For Purchase an RRSP
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Important Information For Purchase an RRSP$")
    public void verifyPurchaseAnRRSPImportantInformation() throws Exception {
        Logger.logStep("Verify Important Information For Purchase an RRSP");
        purchaseAnRRSP.verifyImportantInformation();
    }

    /**
     * Verify Important Information Links For Purchase an RRSP
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Important Information Links For Purchase an RRSP$")
    public void verifyPurchaseAnRRSPImportantInformationLinks() throws Exception {
        Logger.logStep("Verify Important Information Links For Purchase an RRSP");
        purchaseAnRRSP.verifyImportantInformationLinks();
    }

    /**
     * Verify Purchase an RRSP Form Data Still Persists
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Purchase an RRSP Form Data Still Persists$")
    public void verifyPurchaseAnRRSPFormDataStillPersists() throws Exception {
        Logger.logStep(String.format("Verify Purchase an RRSP Form Data Still Persists"));
        purchaseAnRRSP.verifyFormDataStillPersists();
    }

    /**
     * User Confirms that He Will be the Only One Using this Account as "true/false"
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Confirms that He Will be the Only One Using this Account as \"(.+)\" on Purchase an RRSP Form$")
    public void userConfirmsWhoWillUseTheAccountOnPurchaseAnRRSP(boolean onlyOneUsingAccount) throws Exception {
        Logger.logStep(String.format("User Confirms that He Will be the Only One Using this Account as \"%s\" on Purchase an RRSP Form", onlyOneUsingAccount));
        purchaseAnRRSP.userConfirmsWhoWillUseTheAccount(onlyOneUsingAccount);
    }

    /**
     * User Enters Invalid SIN to Purchase an RRSP Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Enters Invalid SIN to Purchase an RRSP Form$")
    public void userEntersInvalidSinToPurchaseAnRRSPForm() throws Exception {
        Logger.logStep(String.format("User Enters Invalid SIN to Purchase an RRSP Form"));
        purchaseAnRRSP.userEntersInvalidSin();
    }

    /**
     * Verify Purchase an RRSP Invalid SIN Format Field Validation
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Purchase an RRSP Invalid SIN Format Field Validation$")
    public void verifyPurchaseAnRRSPInvalidSinFormatFieldValidation() throws Exception {
        Logger.logStep("Verify Purchase an RRSP Invalid SIN Format Field Validation");
        purchaseAnRRSP.verifyInvalidSin();
    }

    /**
     * Verify the Content on Purchase an RRSP Takeover Initial Step
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify the Content on Purchase an RRSP Takeover Initial Step$")
    public void verifyContentOnPurchaseAnRRSPInitialStep() throws Exception {
        Logger.logStep(String.format("Verify the Content on Purchase an RRSP Takeover Initial Step"));
        purchaseAnRRSP.verifyContentOnInitialStep();
    }

    /**
     * Verify the Navigation Links on Purchase an RRSP Takeover Initial Step
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify the Navigation Links on Purchase an RRSP Takeover Initial Step$")
    public void verifyNavigationLinksOnPurchaseAnRRSPTakeoverInitialStep() throws Exception {
        Logger.logStep(String.format("Verify the Navigation Links on Purchase an RRSP Takeover Initial Step"));
        purchaseAnRRSP.verifyNavigationLinks();
    }

    /**
     * Verify Update Contact Details Navigation from Purchase an RRSP Takeover
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Update Contact Details Navigation from Purchase an RRSP Takeover$")
    public void verifyUpdateContactDetailsNavigationFromPurchaseAnRRSP() throws Exception {
        Logger.logStep(String.format(" Verify Update Contact Details Navigation from Purchase an RRSP Takeover"));
        purchaseAnRRSP.verifyUpdateContactDetailsNavigation();
    }

    /**
     * Verify Purchase an RRSP Form Tooltips
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Purchase an RRSP Form Tooltips$")
    public void verifyPurchaseAnRRSPFormTooltips() throws Exception {
        Logger.logStep(String.format("Verify Purchase an RRSP Form Tooltips"));
        purchaseAnRRSP.verifyFormTooltips();
    }

    /**
     * Verify Problem With Your Address Screen Appears on Purchase an RRSP Takeover
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Problem With Your Address Screen Appears on Purchase an RRSP Takeover$")
    public void verifyProblemWithYourAddressScreenAppearsOnPurchaseAnRRSP() throws Exception {
        Logger.logStep(String.format("Verify Problem With Your Address Screen Appears on Purchase an RRSP Takeover"));
        purchaseAnRRSP.verifyProblemWithYourAddressScreen();
    }
}
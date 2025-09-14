package com.quantum.steps.ui.investmentAccount.tfsa;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class InvestInTFSASteps extends PageObject_Base {
    /**
     * Verify Invest in TFSA Takeover Opened
     * @throws Exception
     */
    @QAFTestStep
    @When("^Verify Invest in TFSA Takeover Opened$")
    public void verifyInvestInTFSATakeoverOpened() throws Exception {
        Logger.logStep("Verify Invest in TFSA Takeover Opened");
        investInTFSA.verifyTakeoverOpenedOrClosed(true);
    }

    /**
     * Invest in TFSA Takeover Is Not Opened
     * @throws Exception
     */
    @QAFTestStep
    @Given("^Invest in TFSA Takeover Is Not Opened$")
    public void verifyInvestInTFSATakeoverNotOpened() throws Exception {
        Logger.logStep("Invest in TFSA Takeover Is Not Opened");
        investInTFSA.verifyTakeoverOpenedOrClosed(false);
    }

    /**
     * User Close Invest in TFSA Takeover
     * @throws Exception
     */
    @QAFTestStep
    @Given("^User Close Invest in TFSA Takeover$")
    public void userCloseInvestInTFSATakeover() throws Exception {
        Logger.logStep("User Close Invest in TFSA Takeover");
        investInTFSA.verifyTakeoverOpenedOrClosed(false);
    }

    /**
     * User is on Invest in TFSA Takeover on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Given("^User is on Invest in TFSA Takeover on Step \"(.+)\"$")
    public void userIsOnInvestInTFSATakeoverStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("User is on Invest in TFSA Takeover on Step %s", currentStep));
        investInTFSA.verifyUserIsOnTakeoverStepX(currentStep);
    }

    /**
     * Verify Invest in TFSA Takeover on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Invest in TFSA Takeover on Step \"(.+)\"$")
    public void verifyInvestInTFSATakeoverOnStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Verify Invest in TFSA Takeover on Step %s", currentStep));
        investInTFSA.verifyTakeoverOnStepX(currentStep);
    }

    /**
     * User Click on Invest in TFSA Primary Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Invest in TFSA Takeover Primary Button on Step \"(.+)\"$")
    public void clickOnInvestInTFSATakeoverPrimaryButton(int currentStep) throws Exception {
        Logger.logStep(String.format("User Click on Invest in TFSA Primary Button"));
        investInTFSA.clickOnTakeoverPrimaryButton(currentStep);
    }

    /**
     * User Click on Invest in TFSA Takeover Exit Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Invest in TFSA Takeover Exit Button on Step \"(.+)\"$")
    public void clickOnInvestInTFSATakeoverExitButton(int currentStep) throws Exception {
        Logger.logStep(String.format("User Click on Invest in TFSA Exit Button"));
        investInTFSA.clickOnTakeoverExitButton(currentStep);
    }

    /**
     * User Click on Invest in TFSA Takeover Edit Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Invest in TFSA Takeover Edit Button$")
    public void clickOnInvestInTFSATakeoverEditButton() throws Exception {
        Logger.logStep(String.format("User Click on Invest in TFSA Takeover Edit Button"));
        investInTFSA.clickOnTakeoverEditButton();
    }

    /**
     * Verify Invest in TFSA Confirm Cancellation Components
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Invest in TFSA Confirm Cancellation Components on Step \"(.+)\"$")
    public void verifyInvestInTFSAConfirmCancellationComponents(int currentStep) throws Exception {
        Logger.logStep(String.format("Verify Invest in TFSA Confirm Cancellation Components"));
        investInTFSA.verifyConfirmCancellationComponents(currentStep);
    }

    /**
     * User Click on Invest in TFSA Confirm Cancellation Stay Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Invest in TFSA Confirm Cancellation Stay Button on Step \"(.+)\"$")
    public void clickOnInvestInTFSATakeoverStayButton(int currentStep) throws Exception {
        Logger.logStep(String.format("User Click on Invest in TFSA Confirm Cancellation Stay Button"));
        investInTFSA.clickOnTakeoverStayButton(currentStep);
    }

    /**
     * User Click on Invest in TFSA Confirm Cancellation Leave Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Invest in TFSA Confirm Cancellation Leave Button on Step \"(.+)\"$")
    public void clickOnInvestInTFSATakeoverLeaveButton(int currentStep) throws Exception {
        Logger.logStep(String.format("User Click on Invest in TFSA Confirm Cancellation Leave Button"));
        investInTFSA.clickOnTakeoverLeaveButton(currentStep);
    }

    /**
     * Verify Invest in TFSA Form Initial View
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Invest in TFSA Form Initial View$")
    public void verifyInvestInTFSAFormInitialView() throws Exception {
        Logger.logStep(String.format("Verify Invest in TFSA Form Initial View"));
        investInTFSA.verifyInitialView();
    }

    /**
     * User Initiate Invest in TFSA
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Initiate Invest in TFSA and Has an Existing TFSA \"(.+)\"$")
    public void initiateInvestInTFSA(boolean hasAnExistingTFSA) throws Exception {
        Logger.logStep(String.format("User Initiate Invest in TFSA %s", hasAnExistingTFSA));
        investInTFSA.initiateInvestInTFSA(hasAnExistingTFSA);
    }

    /**
     * Verify Invest in TFSA Form Components
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Invest in TFSA Form Components$")
    public void verifyInvestInTFSAFormComponents() throws Exception {
        Logger.logStep(String.format("Verify Invest in TFSA Form Components"));
        investInTFSA.verifyFormComponents();
    }

    /**
     * User Enters Valid Data to Invest in TFSA Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Enters Valid Data to Invest in TFSA Form$")
    public void userEntersValidDataToInvestInTFSAForm() throws Exception {
        Logger.logStep(String.format("User Enters Valid Data to Invest in TFSA Form"));
        investInTFSA.userEntersValidDataToForm();
    }

    /**
     * Verify Invest in TFSA Details Based on Data Provided by User
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Invest in TFSA Details Based on Data Provided by User$")
    public void verifyInvestInTFSADetailsBasedOnDataProvidedByUser() throws Exception {
        Logger.logStep(String.format("Verify Invest in TFSA Details Based on Data Provided by User"));
        investInTFSA.verifyDetailsBasedOnDataProvidedByUser();
    }

    /**
     * Verify Invest in TFSA Confirmation Details
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Invest in TFSA Confirmation Details$")
    public void verifyInvestInTFSAConfirmationDetails() throws Exception {
        Logger.logStep(String.format("Verify Invest in TFSA Confirmation Details"));
        investInTFSA.verifyConfirmationDetails();
    }

    /**
     * Verify Invest in TFSA Required Field Validation on Initial View
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Invest in TFSA Required Field Validation on Initial View$")
    public void verifyInvestInTFSARequiredFieldValidationOnInitialView() throws Exception {
        Logger.logStep(String.format("Verify Invest in TFSA Required Field Validation"));
        investInTFSA.verifyRequiredFieldValidationOnInitialView();
    }

    /**
     * Verify Invest in TFSA Required Field Validation
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Invest in TFSA Required Field Validation$")
    public void verifyInvestInTFSARequiredFieldValidation() throws Exception {
        Logger.logStep(String.format("Verify Invest in TFSA Required Field Validation"));
        investInTFSA.verifyRequiredFieldValidation();
    }

    /**
     * Verify Invest in TFSA Format Field Validation
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Invest in TFSA Format Field Validation$")
    public void verifyInvestInTFSAFormatFieldValidation() throws Exception {
        Logger.logStep("Verify Invest in TFSA Field Validation");
        investInTFSA.verifyFormatFieldValidation();
    }

    /**
     * Verify Invest in TFSA Form Data Still Persists
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Invest in TFSA Form Data Still Persists$")
    public void verifyInvestInTFSAFormDataStillPersists() throws Exception {
        Logger.logStep(String.format("Verify Invest in TFSA Form Data Still Persists"));
        investInTFSA.verifyFormDataStillPersists();
    }

    /**
     * Verify Prepayment Options Link Navigation Works on Invest in TFSA
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Prepayment Options Link Navigation Works on Invest in TFSA$")
    public void verifyPrepaymentOptionsLinkNavigationWorksOnInvestInTFSA() throws Exception {
        Logger.logStep(String.format("Verify Prepayment Options Link Navigation Works on Invest in TFSA"));
        investInTFSA.verifyPrepaymentOptionsLinkNavigation();
    }

    /**
     * Verify Payment Amount Tool Tip on Invest in TFSA
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Payment Amount Tool Tip on Invest in TFSA$")
    public void verifyPaymentAmountToolTipOnInvestInTFSA() throws Exception {
        Logger.logStep(String.format("Verify Payment Amount Tool Tip on Invest in TFSA"));
        investInTFSA.verifyPaymentAmountToolTip();
    }

    /**
     * User Confirms that He Will be the Only One Using this Account as "true/false"
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Confirms that He Will be the Only One Using this Account as \"(.+)\"$")
    public void userConfirmsWhoWillUseTheAccountOnInvestInTFSA(boolean onlyOneUsingAccount) throws Exception {
        Logger.logStep(String.format("User Confirms that He Will be the Only One Using this Account as \"%s\"", onlyOneUsingAccount));
        investInTFSA.userConfirmsWhoWillUseTheAccount(onlyOneUsingAccount);
    }

    /**
     * User Enters Invalid SIN to Invest in TFSA Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Enters Invalid SIN to Invest in TFSA Form$")
    public void userEntersInvalidSinToInvestInTFSAForm() throws Exception {
        Logger.logStep(String.format("User Enters Invalid SIN to Invest in TFSA Form"));
        investInTFSA.userEntersInvalidSin();
    }

    /**
     * Verify Invest in TFSA Invalid SIN Format Field Validation
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Invest in TFSA Invalid SIN Format Field Validation$")
    public void verifyInvestInTFSAInvalidSinFormatFieldValidation() throws Exception {
        Logger.logStep("Verify Invest in TFSA Invalid SIN Format Field Validation");
        investInTFSA.verifyInvestInTFSAInvalidSin();
    }

    /**
     * Verify the Content on Invest in TFSA Takeover Initial Step
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify the Content on Invest in TFSA Takeover Initial Step$")
    public void verifyContentOnInvestInTFSAInitialStep() throws Exception {
        Logger.logStep(String.format("Verify the Content on Invest in TFSA Takeover Initial Step"));
        investInTFSA.verifyContentOnInitialStep();
    }

    /**
     * Verify the Navigation Links on Invest in TFSA Takeover Initial Step
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify the Navigation Links on Invest in TFSA Takeover Initial Step$")
    public void verifyNavigationLinksOnInvestInTFSATakeoverInitialStep() throws Exception {
        Logger.logStep(String.format("Verify the Navigation Links on Invest in TFSA Takeover Initial Step"));
        investInTFSA.verifyNavigationLinks();
    }

    /**
     * Verify Update Contact Details Navigation from Invest in TFSA Takeover
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Update Contact Details Navigation from Invest in TFSA Takeover$")
    public void verifyUpdateContactDetailsNavigationFromInvestInTFSA() throws Exception {
        Logger.logStep(String.format("Verify Update Contact Details Navigation from Invest in TFSA Takeover"));
        investInTFSA.verifyUpdateContactDetailsNavigation();
    }

    /**
     * Verify Problem With Your Address Screen Appears on Invest in TFSA Takeover
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Problem With Your Address Screen Appears on Invest in TFSA Takeover$")
    public void verifyProblemWithYourAddressScreenAppearsInInvestInTFSA() throws Exception {
        Logger.logStep(String.format("Verify Problem With Your Address Screen Appears on Invest in TFSA Takeover"));
        investInTFSA.verifyProblemWithYourAddressScreen();
    }
}
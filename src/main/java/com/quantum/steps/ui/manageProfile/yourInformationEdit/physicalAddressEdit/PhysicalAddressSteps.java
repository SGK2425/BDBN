package com.quantum.steps.ui.manageProfile.yourInformationEdit.physicalAddressEdit;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class PhysicalAddressSteps extends PageObject_Base {

    @QAFTestStep
    @Then("^Navigate to Edit Physical Address takeOver page$")
    public void goToEditPhysicalAddressTakeOverPage() throws Exception {
        Logger.logStep("Click on Edit button to open Edit Physical Address takeOver page");
        manageProfile.goToEditPhysicalAddressTakeOverPage();
    }

    /**
     * Verify Physical Address Takeover Opened
     * @throws Exception
     */
    @QAFTestStep
    @When("^Verify Physical Address Takeover Opened$")
    public void verifyPhysicalAddressTakeoverOpened() throws Exception {
        Logger.logStep("Verify Physical Address Takeover Opened");
        physicalAddress.verifyTakeoverOpenedOrClosed(true);
    }

    /**
     * Physical Address Takeover Is Not Opened
     * @throws Exception
     */
    @QAFTestStep
    @Given("^Physical Address Takeover Is Not Opened$")
    public void verifyPhysicalAddressTakeoverNotOpened() throws Exception {
        Logger.logStep("Physical Address Takeover Is Not Opened");
        physicalAddress.verifyTakeoverOpenedOrClosed(false);
    }

    /**
     * User Close Physical Address Takeover
     * @throws Exception
     */
    @QAFTestStep
    @Given("^User Close Physical Address Takeover$")
    public void userClosePhysicalAddressTakeover() throws Exception {
        Logger.logStep("User Close Physical Address Takeover");
        physicalAddress.verifyTakeoverOpenedOrClosed(false);
    }

    /**
     * User is on Physical Address Takeover on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Given("^User is on Physical Address Takeover on Step \"(.+)\"$")
    public void userIsOnPhysicalAddressTakeoverStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("User is on Physical Address Takeover on Step %s", currentStep));
        physicalAddress.verifyUserIsOnTakeoverStepX(currentStep);
    }

    /**
     * Verify Physical Address Takeover on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Physical Address Takeover on Step \"(.+)\"$")
    public void verifyPhysicalAddressTakeoverOnStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Verify Physical Address Takeover on Step %s", currentStep));
        physicalAddress.verifyTakeoverOnStepX(currentStep);
    }

    /**
     * User Click on Physical Address Primary Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Physical Address Takeover Primary Button on Step \"(.+)\"$")
    public void clickOnPhysicalAddressTakeoverPrimaryButton(int currentStep) throws Exception {
        Logger.logStep(String.format("User Click on Physical Address Primary Button '%s'", currentStep));
        physicalAddress.clickOnTakeoverPrimaryButton(currentStep);
    }

    /**
     * User Click on Physical Address Takeover Exit Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Physical Address Takeover Exit Button on Step \"(.+)\"$")
    public void clickOnPhysicalAddressTakeoverExitButton(int currentStep) throws Exception {
        Logger.logStep("User Click on Physical Address Exit Button");
        physicalAddress.clickOnTakeoverExitButton(currentStep);
    }


    /**
     * Verify Physical Address Confirm Cancellation Components
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Physical Address Confirm Cancellation Components on Step \"(.+)\"$")
    public void verifyPhysicalAddressConfirmCancellationComponents(int currentStep) throws Exception {
        Logger.logStep("Verify Physical Address Confirm Cancellation Components");
        physicalAddress.verifyConfirmCancellationComponents(currentStep);
    }

    /**
     * User Click on Physical Address Confirm Cancellation Stay Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Physical Address Confirm Cancellation Stay Button on Step \"(.+)\"$")
    public void clickOnPhysicalAddressTakeoverStayButton(int currentStep) throws Exception {
        Logger.logStep("User Click on Physical Address Confirm Cancellation Stay Button");
        physicalAddress.clickOnTakeoverStayButton(currentStep);
    }

    /**
     * User Click on Physical Address Confirm Cancellation Leave Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Physical Address Confirm Cancellation Leave Button on Step \"(.+)\"$")
    public void clickOnPhysicalAddressTakeoverLeaveButton(int currentStep) throws Exception {
        Logger.logStep("User Click on Physical Address Confirm Cancellation Leave Button");
        physicalAddress.clickOnTakeoverLeaveButton(currentStep);
    }

    /**
     * Verify All labels and content on Physical Address take over
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify All the labels and content on Physical Address Step \"(.+)\"$")
    public void verifyAllLabelsAndContentOnPhysicalAddress(int currentStep) throws Exception {
        Logger.logStep(String.format("Verify all labels on Physical Address Takeover on Step %s", currentStep));
        physicalAddress.verifyAllLabelsAndContent(currentStep);
    }

    /**
     * Step: Get Profile Info (both debit and credit card) Return response for UI verification
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Get Profile : Info Response and Store data$")
    public void bosGetProfileInfoResponse() throws Exception {
        Logger.logStep(String.format("BOS - Get Profile Info Response and Store data"));
        yourInformation.getProfileInfoResponseAndStoreData();
    }


    /**
     * User Enters Valid Data to Physical Address takeOver
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^User Enters And Validate Data to Physical Address take over form Step \"(.+)\"$")
    public void userEntersValidDataToPhysicalAddressTakeOverForm(int currentStep) throws Exception {
        Logger.logStep(String.format("User enters valid data on Physical Address take over form step %s", currentStep));
        physicalAddress.userEntersValidDataToPhysicalAddressTakeOverForm(currentStep);
    }


    /**
     * User clears Data to Physical Address takeOver and verify inline error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Inline errors on Physical Address take over")
    public void verifyInlineErrorsOnPhysicalAddressTakeOverForm() throws Exception {
        Logger.logStep(String.format("Verify Inline errors on Physical Address take over"));
        physicalAddress.verifyPhysicalAddressInLineError();
    }

    /**
     * User clears Data to Physical Address takeOver and verify inline error
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Clear all the input fields on Physical Address take over")
    public void clearAllFieldsOnPhysicalAddressTakeOverForm() throws Exception {
        Logger.logStep(String.format("Clear all the input fields on Physical Address take over"));
        physicalAddress.clearAllFieldsOnPhysicalAddressTakeOver();
    }


    /**
     * Enter only Street Number on Physical Address takeOver and verify inline error
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Inline Error for StreetName field on Physical Address take over")
    public void verifyInlineErrorForStreetNameOnPhysicalAddressTakeOverForm() throws Exception {
        Logger.logStep(String.format("Enter only Street Number on Physical Address takeOver and verify inline error"));
        physicalAddress.verifyInlineErrorWhenStreetNumberProvided();
    }

    /**
     * Enter only Street Name on Physical Address takeOver and verify inline error
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Inline Error for StreetNumber And Description fields on Physical Address take over")
    public void verifyInlineErrorForStreetNumberOnPhysicalAddressTakeOverForm() throws Exception {
        Logger.logStep(String.format("Enter only Street Name on Physical Address takeOver and verify inline error"));
        physicalAddress.verifyInlineErrorWhenStreetNameProvided();
    }

    @QAFTestStep
    @Then("^User Enters Prohibited Value for \"(.+)\" field on Physical Address take over$")
    public void userEntersProhibitedValueOnPhysicalAddressTakeOver(String fieldName) throws Exception{
        Logger.logStep(String.format("Enter prohibited value for %s and Valid values for other fields on Physical Address takeover",fieldName));
        physicalAddress.userEntersProhibitedValueOnPhysicalAddressTakeOver(fieldName);
    }

    @QAFTestStep
    @Then("Verify The Top Notification Error Banner")
    public void verifyTopNotificationErrorBannerOnPhysicalAddressTakeOver() throws Exception{
        Logger.logStep(String.format("Verify the Top Notification Error Banner on Physical Address "));
        physicalAddress.verifyTopNotificationErrorBannerOnPhysicalAddressTakeOver();
    }

    @QAFTestStep
    @And("^User Clear \"(.+)\" Input field on Physical Address take over$")
    public void userClearsInputValueOnPhysicalAddressTakeover(String fieldName) throws Exception{
        Logger.logStep(String.format("User clear %s input field on Physical address takeover",fieldName));
        physicalAddress.clearInputFieldOnPhysicalAddressTakeover(fieldName);
    }

    @QAFTestStep
    @And("^User Enters Invalid Data on Physical Address Takeover$")
    public void userEntersInvalidValueOnPhysicalAddressTakeover() throws Exception{
        Logger.logStep("User enters invalid value on Physical Address takeover");
        physicalAddress.userEntersInvalidValueOnPhysicalAddressTakeover();
    }

    @QAFTestStep
    @Then("^Verify Invalid Inline Errors on Physical Address Takeover$")
    public void verifyInvalidInLineErrorPhysicalAddressTakeover() throws Exception{
        Logger.logStep("Verify inline errors when user enters invalid values on Physical Address takeover");
        physicalAddress.verifyInvalidInLineErrorPhysicalAddressTakeover();
    }
}

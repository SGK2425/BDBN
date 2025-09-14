package com.quantum.steps.ui.creditCardStatements.requestStatement;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.qmetry.qaf.automation.step.QAFTestStepProvider;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

@QAFTestStepProvider
public class RequestStatementCopySteps extends PageObject_Base {
    /**
     * Verify Credit Card Statement Takeover Opened
     * @throws Exception
     */
    @QAFTestStep
    @When("^Verify Credit Card Statement Takeover Opened$")
    public void verifyCreditCardStatementTakeoverOpened() throws Exception {
        Logger.logStep("Verify Credit Card Statement Takeover Opened");
        requestStatementCopy.verifyTakeoverOpenedOrClosed(true);
    }

    /**
     * Credit Card Statement Takeover Is Not Opened
     * @throws Exception
     */
    @QAFTestStep
    @Given("^Credit Card Statement Takeover Is Not Opened$")
    public void verifyCreditCardStatementTakeoverNotOpened() throws Exception {
        Logger.logStep("Credit Card Statement Takeover Is Not Opened");
        requestStatementCopy.verifyTakeoverOpenedOrClosed(false);
    }

    /**
     * User is on Credit Card Statement Takeover on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Given("^User is on Credit Card Statement Takeover on Step \"(.+)\"$")
    public void userIsOnCreditCardStatementTakeoverStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("User is on Credit Card Statement Takeover on Step %s", currentStep));
        requestStatementCopy.verifyUserIsOnTakeoverStepX(currentStep);
    }

    /**
     * Verify Credit Card Statement Takeover on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Credit Card Statement Takeover on Step \"(.+)\"$")
    public void verifyCreditCardStatementTakeoverOnStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Verify Credit Card Statement Takeover on Step %s", currentStep));
        requestStatementCopy.verifyTakeoverOnStepX(currentStep);
    }

    /**
     * User Click on Credit Card Statement Primary Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Credit Card Statement Takeover Primary Button$")
    public void clickOnCreditCardStatementTakeoverPrimaryButton() throws Exception {
        Logger.logStep(String.format("User Click on Credit Card Statement Primary Button"));
        requestStatementCopy.clickOnTakeoverPrimaryButton();
    }

    /**
     * User Click on Credit Card Statement Takeover Exit Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Credit Card Statement Takeover Exit Button$")
    public void clickOnCreditCardStatementTakeoverExitButton() throws Exception {
        Logger.logStep(String.format("User Click on Credit Card Statement Exit Button"));
        requestStatementCopy.clickOnTakeoverExitButton();
    }

    /**
     * User Click on Credit Card Statement Takeover Edit Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Credit Card Statement Takeover Edit Button$")
    public void clickOnCreditCardStatementTakeoverEditButton() throws Exception {
        Logger.logStep(String.format("User Click on Credit Card Statement Takeover Edit Button"));
        requestStatementCopy.clickOnTakeoverEditButton();
    }

    /**
     * Verify Credit Card Statement Confirm Cancellation Components
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Credit Card Statement Confirm Cancellation Components$")
    public void verifyCreditCardStatementConfirmCancellationComponents() throws Exception {
        Logger.logStep(String.format("Verify Credit Card Statement Confirm Cancellation Components"));
        requestStatementCopy.verifyConfirmCancellationComponents();
    }

    /**
     * User Click on Credit Card Statement Confirm Cancellation Stay Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Credit Card Statement Confirm Cancellation Stay Button$")
    public void clickOnCreditCardStatementTakeoverStayButton() throws Exception {
        Logger.logStep(String.format("User Click on Credit Card Statement Confirm Cancellation Stay Button"));
        requestStatementCopy.clickOnTakeoverStayButton();
    }

    /**
     * User Click on Credit Card Statement Confirm Cancellation Leave Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Credit Card Statement Confirm Cancellation Leave Button$")
    public void clickOnCreditCardStatementTakeoverLeaveButton() throws Exception {
        Logger.logStep(String.format("User Click on Credit Card Statement Confirm Cancellation Leave Button"));
        requestStatementCopy.clickOnTakeoverLeaveButton();
    }

    /**
     * User Select Home Address Option as "True/False" and Individual Statement Option as "True/False"
     * with "X" Number of Individual Statement(s)
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Select Home Address Option as \"(.+)\" and Individual Statement Option as \"(.+)\" with \"(.+)\" Number of Individual Statement\\(s\\)$")
    public void initiateCreditCardStatementRequestStatementCopy(boolean isHomeAddress, boolean isIndividual, int noOfStatements) throws Exception {
        Logger.logStep(String.format("User Select Individual Statement Option as %s with %s Number of Individual Statement(s)",
                isIndividual, noOfStatements));
        requestStatementCopy.initiateRequestStatementCopy(isHomeAddress, isIndividual, noOfStatements);
    }

    /**
     * User Enters Valid Data to Credit Card Statement Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Enters Valid Data to Credit Card Statement Form$")
    public void enterValidDataToCreditCardStatementForm() throws Exception {
        Logger.logStep(String.format("User Enters Valid Data to Credit Card Statement Form"));
        requestStatementCopy.enterValidDataToForm();
    }

    /**
     * Verify Credit Card Statement Details Based on Data Provided by User
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Credit Card Statement Details Based on Data Provided by User$")
    public void verifyCreditCardStatementDetails() throws Exception {
        Logger.logStep(String.format("Verify Credit Card Statement Details Based on Data Provided by User"));
        requestStatementCopy.verifyCreditCardStatementDetails();
    }

    /**
     * Verify Credit Card Statement Confirmation Details
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Credit Card Statement Confirmation Details$")
    public void verifyCreditCardStatementConfirmationDetails() throws Exception {
        Logger.logStep(String.format("Verify Credit Card Statement Confirmation Details"));
        requestStatementCopy.verifyConfirmationDetails();
    }

    /**
     * Verify Credit Card Statement Field Validation
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Credit Card Statement Field Validation$")
    public void verifyCreditCardStatementFieldValidation() throws Exception {
        Logger.logStep(String.format("Verify Credit Card Statement Format Field Validation"));

        int[] provinceValidationData = {
                0, 1};

        String[] textValidationData = {
                "-1101010", "500 Street Number Street Address City Province, P1P1P1P.",
                "500 Street Number Street Address City Province !@#$% 999", "!@#$%^&*()<>?/{}[]`~<>?|",
                "ÆæÄäËëÎîŒœÖöÙùŸÿ", "!@#$% 999 ÆæÄä 500 Street Number ËëÎîŒœÖöÙùŸÿ"};

        String[] postalCodeValidationData = {
                "-1101010", "123456",
                "500 Street Number Street Address City Province !@#$% 999", "!@#$%^&*()<>?/{}[]`~<>?|",
                "ÆæÄäËëÎîŒœÖöÙùŸÿ", "A1B2C3", "Z0X9Y8"};

        requestStatementCopy.verifyFieldsValidation(
                textValidationData,
                textValidationData,
                textValidationData,
                textValidationData,
                provinceValidationData,
                postalCodeValidationData
        );
    }

    /**
     * Verify Credit Card Statement Form Data Still Persists
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Credit Card Statement Form Data Still Persists$")
    public void verifyCreditCardStatementFormDataStillPersists() throws Exception {
        Logger.logStep(String.format("Verify Credit Card Statement Form Data Still Persists"));
        requestStatementCopy.verifyFormDataStillPersists();
    }

    /**
     * User Delete X number of Individual Statement(s)
     * @param individualStatementCount
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Delete \"(.+)\" Individual Statement\\(s\\)$")
    public void userDeleteXNumberOfIndividualStatement(int individualStatementCount) throws Exception {
        Logger.logStep(String.format("User Delete %s Individual Statement(s)", individualStatementCount));
        requestStatementCopy.userDeleteXNumberOfIndividualStatement(individualStatementCount);
    }

    /**
     * User Add X number of Individual Statement(s)
     * @param individualStatementCount
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Add \"(.+)\" Individual Statement\\(s\\)$")
    public void userAddXNumberOfIndividualStatement(int individualStatementCount) throws Exception {
        Logger.logStep(String.format("User Add %s Individual Statement(s)", individualStatementCount));
        requestStatementCopy.userAddXNumberOfIndividualStatement(individualStatementCount);
    }

    /**
     * User Edit Number X Individual Statement
     * @param index
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Edit Number \"(.+)\" Individual Statement$")
    public void userEditNumberXIndividualStatement(int index) throws Exception {
        Logger.logStep(String.format("User Edit Number %s Individual Statement", index));
        requestStatementCopy.userEditNumberXIndividualStatement(index);
    }

    /**
     * Verify Credit Card Statement Form Components
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Credit Card Statement Form Components$")
    public void verifyCreditCardStatementFormComponents() throws Exception {
        Logger.logStep(String.format("Verify Credit Card Statement Form Components"));
        requestStatementCopy.verifyFormComponents();
    }

    /**
     * Verify Credit Card Statement Form Initial View
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Credit Card Statement Form Initial View$")
    public void verifyCreditCardStatementInitialView() throws Exception {
        Logger.logStep(String.format("Verify Credit Card Statement Form Initial View"));
        requestStatementCopy.verifyInitialView();
    }
}

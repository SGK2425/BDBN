package com.quantum.steps.ui.accountDetailOptions.creditLimitIncrease;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import org.json.simple.JSONObject;

public class CreditLimitIncreaseSteps extends PageObject_Base {
    /**
     * Verify Credit Limit Increase Takeover Opened
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("^Verify Credit Limit Increase Takeover Opened$")
    public void verifyCreditLimitIncreaseTakeoverOpened() throws Exception {
        Logger.logStep("Verify Credit Limit Increase Takeover Opened");
        creditLimitIncrease.verifyTakeoverOpenedOrClosed(true);
    }

    /**
     * Credit Limit Increase Takeover Is Not Opened
     * @throws Exception
     */
    @QAFTestStep
    @Given("^Credit Limit Increase Takeover Is Not Opened$")
    public void verifyCreditLimitIncreaseTakeoverNotOpened() throws Exception {
        Logger.logStep("Credit Limit Increase Takeover Is Not Opened");
        creditLimitIncrease.verifyTakeoverOpenedOrClosed(false);
    }

    /**
     * User is on Credit Limit Increase Takeover Step
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Given("^User is on Credit Limit Increase Takeover on Step \"(.+)\"$")
    public void userIsOnCreditLimitIncreaseTakeoverStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("User is on Credit Limit Increase Takeover on Step %s", currentStep));
        creditLimitIncrease.userIsOnCreditLimitIncreaseTakeoverStepX(currentStep);
    }

    /**
     * Verify Credit Limit Increase Heading on Step
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Credit Limit Increase Takeover on Step \"(.+)\"$")
    public void verifyCreditLimitIncreaseTakeoverOnStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Verify Credit Limit Increase Heading on Step %s", currentStep));
        creditLimitIncrease.verifyCreditLimitIncreaseTakeoverOnStepX(currentStep);
    }

    /**
     * User Click on Credit Limit Increase Primary Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Credit Limit Increase Takeover Primary Button$")
    public void userClickOnCreditLimitIncreasePrimaryButton() throws Exception {
        Logger.logStep(String.format("User Click on Credit Limit Increase Primary Button"));
        creditLimitIncrease.userClickOnCreditLimitIncreasePrimaryButton();
    }

    /**
     * User Click on Credit Limit Increase Primary Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Credit Limit Increase Takeover Exit Button$")
    public void userClickOnCreditLimitIncreaseExitButton() throws Exception {
        Logger.logStep(String.format("User Click on Credit Limit Increase Exit Button"));
        creditLimitIncrease.userClickOnCreditLimitIncreaseExitButton();
    }

    /**
     * User Click on Credit Limit Increase Takeover Edit Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Credit Limit Increase Takeover Edit Button$")
    public void userClickOnCreditLimitIncreaseTakeoverEditButton() throws Exception {
        Logger.logStep(String.format("User Click on Credit Limit Increase Takeover Edit Button"));
        creditLimitIncrease.userClickOnCreditLimitIncreaseTakeoverEditButton();
    }

    /**
     * Verify Credit Limit Increase Confirm Cancellation Components
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Credit Limit Increase Confirm Cancellation Components$")
    public void verifyCreditLimitIncreaseConfirmCancellationComponents() throws Exception {
        Logger.logStep(String.format("Verify Credit Limit Increase Confirm Cancellation Components"));
        creditLimitIncrease.verifyCreditLimitIncreaseConfirmCancellationComponents();
    }

    /**
     * Verify Credit Limit Increase Verify Details Based on Data Provided by User
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Credit Limit Increase Verify Details Based on Data Provided by User$")
    public void verifyCreditLimitIncreaseVerifyDetailsBasedOnDataProvidedByUser() throws Exception {
        Logger.logStep(String.format("Verify Credit Limit Increase Verify Details Based on Data Provided by User"));
        JSONObject json = AutomationData.getWorksheetFromExcel("creditLimitIncreaseValidation");

        creditLimitIncrease.verifyCreditLimitIncreaseVerifyDetailsBasedOnDataProvidedByUser(
                1, //Own
                "2000",
                "My Current Company",
                "5",
                "10",
                "My Current Job Title",
                "4000",
                "1000",
                "Internet Marketing"
        );
    }

    /**
     * Verify Credit Limit Increase Verify Details Based on Data Provided by User
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Credit Limit Increase Confirmation Details$")
    public void verifyCreditLimitIncreaseConfirmationDetails() throws Exception {
        Logger.logStep(String.format("Verify Credit Limit Increase Confirmation Details"));
        creditLimitIncrease.verifyCreditLimitIncreaseConfirmationDetails();
    }

    /**
     * Verify Credit Limit Increase Form Components
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Credit Limit Increase Form Components$")
    public void verifyCreditLimitIncreaseFormComponents() throws Exception {
        Logger.logStep(String.format("Verify Credit Limit Increase Form Components"));
        creditLimitIncrease.verifyCreditLimitIncreaseFormComponents();
    }

    /**
     * User Enters Valid Data to Credit Limit Increase Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^User Enters Valid Data to Credit Limit Increase Form$")
    public void userEntersValidDataToCreditLimitIncreaseForm() throws Exception {
        creditLimitIncrease.userEntersValidDataToCreditLimitIncreaseForm(
                1, //Own
                "2000",
                "My Current Company",
                "5",
                "10",
                "My Current Job Title",
                "4000",
                "1000",
                "Internet Marketing"
        );
    }

    /**
     * User Enters Data to Credit Limit Increase Form Which Will Be Edited Again
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^User Enters Data to Credit Limit Increase Form Which Will Be Edited Again$")
    public void userEntersDataToCreditLimitIncreaseFormWhichWillBeEditedAgain() throws Exception {
        creditLimitIncrease.userEntersValidDataToCreditLimitIncreaseForm(
                2,// Rent
                "3000",
                "My Previous Company",
                "10",
                "5",
                "My Previous Job",
                "5000",
                "",
                ""
        );
    }

    /**
     * Verify Credit Limit Increase Details Based on Data Provided by User Which Will Be Edited Again
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Credit Limit Increase Details Based on Data Provided by User Which Will Be Edited Again$")
    public void VerifyCreditLimitIncreaseDetailsBasedOnDataProvidedByUserWhichWillBeEditedAgain() throws Exception {
        Logger.logStep(String.format("Verify Credit Limit Increase Details Based on Data Provided by User Which Will Be Edited Again"));
        JSONObject json = AutomationData.getWorksheetFromExcel("creditLimitIncreaseValidation");

        creditLimitIncrease.verifyCreditLimitIncreaseVerifyDetailsBasedOnDataProvidedByUser(
                2,// Rent
                "3000",
                "My Previous Company",
                "10",
                "5",
                "My Previous Job",
                "5000",
                "",
                ""
        );
    }

    /**
     * User Click on Credit Limit Increase Primary Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Credit Limit Increase Confirm Cancellation Leave Button$")
    public void userClickOnCreditLimitIncreaseConfirmCancellationLeaveButton() throws Exception {
        Logger.logStep(String.format("User Click on Credit Limit Increase Confirm Cancellation Leave Button"));
        creditLimitIncrease.userClickOnCreditLimitIncreaseConfirmCancellationLeaveButton();
    }

    /**
     * Verify Raise Credit Limit Increase Amount Required Field Validation
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Raise Credit Limit Increase Required Field Validations$")
    public void verifyRequiredFieldValidations() throws Exception {
        Logger.logStep(String.format("Verify Raise Credit Limit Increase Required Field Validations"));
        creditLimitIncrease.verifyRequiredFieldValidations();
    }

    /**
     * Verify Raise Credit Limit Increase Format Field Validation
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Raise Credit Limit Increase Format Field Validation$")
    public void verifyFormatFieldValidations() throws Exception {
        Logger.logStep(String.format("Verify Raise Credit Limit Increase Format Field Validation"));

        String[] numberValidationData = {
                "-100", "10", "12", "99", "500", "999", "1000",
                "1001", "5000", "99998", "99999",
                // TODO: Revisit because of BDBN-5668
                // "ÆæÄäËëÎîŒœÖöÙùŸÿ", "ABC XYZ", "!@#$%^&*()<>?/{}[]`~<>?|",
                "A1B2C34", "A8B0C0"};
        String[] textValidationData = {
                "-1101010", "500 My Company Name or Job Title.",
                "My Company Name or Job Title !@#$% 999", "!@#$%^&*()<>?/{}[]`~<>?|", //"",
                "ÆæÄäËëÎîŒœÖöÙùŸÿ"};

        creditLimitIncrease.verifyFormatFieldValidations(
                textValidationData,
                numberValidationData,
                numberValidationData,
                textValidationData,
                textValidationData);
    }

    /**
     * Verify Raise Credit Limit Increase Other Household Income Required Field Validation
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Raise Credit Limit Increase Other Household Income Required Field Validation$")
    public void verifyOtherHouseholdIncomeRequiredFieldValidation() throws Exception {
        Logger.logStep(String.format("Verify Raise Credit Limit Increase Other Household Income Required Field Validation"));
        creditLimitIncrease.verifyOtherHouseholdIncomeRequiredFieldValidation("This is a test.");
    }

    /**
     * Verify Raise Credit Limit Increase Other Household Income Source Required Field Validation
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Raise Credit Limit Increase Other Household Income Source Required Field Validation$")
    public void verifyOtherHouseholdIncomeSourceRequiredFieldValidation() throws Exception {
        Logger.logStep(String.format("Verify Raise Credit Limit Increase Other Household Income Source Required Field Validation"));
        creditLimitIncrease.verifyOtherHouseholdIncomeSourceRequiredFieldValidation("1000");
    }

    /**
     * User Changed the Credit Limit New Amount Less Then Current Limit on Credit Limit Increase Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Changed the Credit Limit New Amount Less Then Current Limit on Credit Limit Increase Form$")
    public void userChangedCreditLimitNewAmountLessThenCurrentLimit() throws Exception {
        Logger.logStep(String.format("User Changed the Credit Limit New Amount Less Then Current Limit on Credit Limit Increase Form"));
        creditLimitIncrease.userChangedCreditLimitNewAmountLessThenCurrentLimit();
    }

    /**
     * Verify Minimum Credit Limit Error Banner Appear on Credit Limit Increase Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Minimum Credit Limit Error Banner Appear on Credit Limit Increase Form$")
    public void verifyMinimumCreditLimitBannerAppear() throws Exception {
        Logger.logStep(String.format("Verify Minimum Credit Limit Error Banner Appear on Credit Limit Increase Form"));
        creditLimitIncrease.verifyMinimumCreditLimitBannerAppear();
    }

    /**
     * User Click on Credit Limit Error Banner Close Button on Credit Limit Increase Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Credit Limit Error Banner Close Button on Credit Limit Increase Form$")
    public void userClickOnCreditLimitErrorBannerCloseButton() throws Exception {
        Logger.logStep(String.format("User Click on Credit Limit Error Banner Close Button on Credit Limit Increase Form"));
        creditLimitIncrease.userClickOnCreditLimitErrorBannerCloseButton();
    }

    /**
     * Verify Minimum Credit Limit Error Banner Disappear from Credit Limit Increase Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Minimum Credit Limit Error Banner Disappear from Credit Limit Increase Form$")
    public void verifyMinimumCreditLimitErrorBannerDisappear() throws Exception {
        Logger.logStep(String.format("Verify Minimum Credit Limit Error Banner Disappear from Credit Limit Increase Form"));
        creditLimitIncrease.verifyMinimumCreditLimitErrorBannerDisappear();
    }
}

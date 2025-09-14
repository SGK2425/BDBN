package com.quantum.steps.ui.autoPayCreditCardBill;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class AutoPayCreditCardBillSteps extends PageObject_Base {

    @QAFTestStep
    @And("^User Click on Credit Card Account Autopay Bill$")
    public void userClickOnCreditCardAccountAutopayBill() throws Exception {
        autoPayCreditCard.clickOnAccount();
    }

    @QAFTestStep
    @Then("^Verify Auto Pay Credit Card Bill Header$")
    public void verifyAutoPayCreditCardBillHeader() throws Exception {
        autoPayCreditCard.verifyCreditCardAutoPayBillHeader();
    }

    @QAFTestStep
    @And("^Verify Auto Pay Credit Card Bill Explanatory Text$")
    public void verifyAutoPayCreditCardBillExplanatoryText() throws Exception {
        autoPayCreditCard.verifyCreditCardAutoPayBillBody();
    }

    @QAFTestStep
    @And("^Verify Tool Tip for Account to Debit$")
    public void verifyToolTipForAccountToDebit() throws Exception {
        autoPayCreditCard.verifyCreditCardAutoPayToolTip();
    }

    @QAFTestStep
    @And("^User click on Auto Pay card$")
    public void userClickOnAutoPayCard() throws Exception {
        autoPayCreditCard.clickAndVerifyAutoPayCard();
    }

    @QAFTestStep
    @When("^Click Drop down for Account to Debit and verify list of Account to Debit$")
    public void clickDropDownForAccountToDebit() throws Exception {
        autoPayCreditCard.clickOnAccountToDebitSelectAndVerify();
    }

    @QAFTestStep
    @Then("^Click Drop down for Payment Options and Verify Payment Options$")
    public void clickDropDownForPayementOptionsAndVerifyPaymentOptions() throws Exception {
        autoPayCreditCard.clickOnPaymentOptionSelectAndVerify();
    }

    @QAFTestStep
    @When("^Click on ToolTip and Verify tooltip Account to Debit Instructions$")
    public void clickOnToolTipAndVerifyTooltipAccountToDebitInstructions() throws Exception {
        autoPayCreditCard.clickOnAutoPayDebitToolTipAndVerify();
    }

    @QAFTestStep
    @When("^Click on Terms and Conditions user navigate to Public site Terms and Conditions$")
    public void clickOnTermsAndConditions() throws Exception {
        autoPayCreditCard.clickOnTCAndVerifyLink();
    }

    @QAFTestStep
    @When("^User entered mandatory fields$")
    public void userEnteredMandatoryFields() throws Exception {
        autoPayCreditCard.selectMandatoryFields();
    }

    @QAFTestStep
    @Then("^User is moved to verify request details$")
    public void userIsMovedToVerifyRequestDetails() throws Exception {
        autoPayCreditCard.verifyPageVerifyRequestDetails();
    }

    @QAFTestStep
    @When("^User Click on Continue Button$")
    public void userClickOnContinueButton() throws Exception {
        autoPayCreditCard.clickContinueButton();
    }

    @QAFTestStep
    @Then("^Check Inline error for all fields$")
    public void checkInlineErrorForAllFields() throws Exception {
        autoPayCreditCard.checkInlineErrorsForAutoPay();
    }

    @QAFTestStep
    @When("^User validate errors and enter fields for Other Financial Institution$")
    public void userEnterFieldsForOtherFinancialInstitution() throws Exception {
        autoPayCreditCard.enterAndVerifyFieldsForOtherBank();
    }

    @QAFTestStep
    @And("^Validate InLine Errors for Other Bank are empty after proper values entered$")
    public void validateInLineErrorsForOtherBankAreEmptyAfterProperValuesEntered() throws Exception {
        autoPayCreditCard.validateOtherBankFieldsNoError();
    }

    @QAFTestStep
    @And("^Validate Review page for BMO Bank$")
    public void validateReviewPage() throws Exception {
        autoPayCreditCard.validateReviewPageBMOAccount();
    }

    @QAFTestStep
    @And("^Validate Confirmation Page for BMO Bank$")
    public void validateConfirmationPage() throws Exception {
        autoPayCreditCard.validateConfirmationPageBMOAccount();
    }

    @QAFTestStep
    @And("^User Click On GotIt Button$")
    public void userClickOnGotItButton() throws Exception {
        autoPayCreditCard.clickOnGotItButton();
    }

    @QAFTestStep
    @When("^Validate Review page for Other Bank$")
    public void validateReviewPageForOtherBank() throws Exception {
        autoPayCreditCard.validateReviewPageOtherBankAccount();
    }

    @QAFTestStep
    @Then("^Validate Confirmation Page for Other Bank$")
    public void validateConfirmationPageForOtherBank() throws Exception {
        autoPayCreditCard.validateConfirmationPageOtherBankAccount();
    }

    @QAFTestStep
    @Given("^User Click on Credit Card Account with no linkage$")
    public void userClickOnCreditCardAccountWithNoLinkage() throws Exception {
        autoPayCreditCard.clickOnCardNoLinkage();
    }

    @QAFTestStep
    @And("^Click On which account used to pay dropDown and Only Other FI available$")
    public void clickOnWhichAccountUsedToPayDropDown() throws Exception {
        autoPayCreditCard.clickOnWhichAcctToPayDropDown();
    }

    @QAFTestStep
    @And("^User Click on I Agree Button$")
    public void userClickOnIAgreeButton() throws Exception {
        autoPayCreditCard.clickOnIAgreeButton();
    }
}

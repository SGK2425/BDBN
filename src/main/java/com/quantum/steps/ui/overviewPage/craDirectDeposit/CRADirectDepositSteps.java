package com.quantum.steps.ui.overviewPage.craDirectDeposit;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class CRADirectDepositSteps extends PageObject_Base {
    @QAFTestStep
    @When("User click on CRA Direct Deposit Link")
    public void clickCRADirectDepositLink() throws Exception {
        Logger.logStep("User click on CRA Direct Deposit Link");
        craDirectDeposit.clickCRADirectDepositLink();
    }

    @QAFTestStep
    @Then("Verify CRA Direct Deposit Link")
    public void verifyCRADirectDepositLink() throws Exception {
        Logger.logStep("Verify CRA Direct Deposit Link");
        craDirectDeposit.verifyCRADirectDepositLink();
    }

    @QAFTestStep
    @Then("Verify Enter details Header")
    public void verifyEnterDetailsHeader() throws Exception {
        Logger.logStep("Verify Enter details Header");
        craDirectDeposit.verifyEnterDetailsTakeoverHeaderTitle();
    }

    @QAFTestStep
    @Then("Verify Enter details content")
    public void verifyEnterDetailsContent() throws Exception {
        Logger.logStep("Verify Enter details content");
        craDirectDeposit.verifyEnterDetailsContent();
    }

    @QAFTestStep
    @When("Click Cancel and Stay on Takeover")
    public void clickCancelAndStayBack() throws Exception {
        Logger.logStep("Click Cancel and Stay on Takeover");
        craDirectDeposit.clickExitButton();
        craDirectDeposit.clickOnTakeoverStayButton();
    }

    @QAFTestStep
    @When("Click Cancel and Leave Takeover")
    public void clickCancelAndLeave() throws Exception {
        Logger.logStep("Click Cancel and Stay Leave");
        craDirectDeposit.clickExitButton();
        craDirectDeposit.clickOnTakeoverLeaveButton();
    }

    @QAFTestStep
    @When("Select Choose Account from Dropdown")
    public void chooseAccountFromDropdown() throws Exception {
        Logger.logStep("Select Choose Account from Dropdown");
        craDirectDeposit.selectAccountFromDropdownByValue(LocaleWeb.CRADirectDeposit.accountLabel);
    }

    @QAFTestStep
    @When("Select an Account from Dropdown for CRA Deposit")
    public void chooseAccountCRAFromDropdown() throws Exception {
        Logger.logStep("Select an Account from Dropdown for CRA Deposit");
        craDirectDeposit.selectAccountFromDropdown();
    }

    @QAFTestStep
    @Then("Verify Error Message When No Account is selected")
    public void verifyErrorNoAccountSelected() throws Exception {
        Logger.logStep("Verify Error Message When No Account is selected");
        craDirectDeposit.verifyErrorNoAccountSelected();
    }

    @QAFTestStep
    @When("User click Continue on Enter details")
    public void clickContinueOnEnterDetails() throws Exception {
        Logger.logStep("User click Continue on Enter details");
        craDirectDeposit.clickPrimaryButton();
    }

    @QAFTestStep
    @Then("Verify Error Message when No SIN is entered")
    public void verifyErrorNoSINEntered() throws Exception {
        Logger.logStep("Verify Error Message when No SIN is entered");
        craDirectDeposit.verifyErrorWhenNoSINIsEntered();
    }

    @QAFTestStep
    @When("User enter Invalid SIN")
    public void enterInvalidSIN() throws Exception {
        Logger.logStep("User enter Invalid SIN");
        craDirectDeposit.enterSINNumber("123456789");
    }

    @QAFTestStep
    @Then("Verify Error Message for Invalid SIN")
    public void verifyErrorInvalidSIN() throws Exception {
        Logger.logStep("Verify Error Message for Invalid SIN");
        craDirectDeposit.verifyErrorForInvalidSIN();
    }

    @QAFTestStep
    @When("User enter SIN Starts with zero")
    public void enterSINStartsWithZero() throws Exception {
        Logger.logStep("User enter SIN Starts with zero");
        craDirectDeposit.enterSINNumber("01234");
    }

    @QAFTestStep
    @When("User enter Incorrect SIN")
    public void enterIncorrectSIN() throws Exception {
        Logger.logStep("User enter Incorrect SIN");
        craDirectDeposit.enterSINNumber("1234523");
    }

    @QAFTestStep
    @Then("Verify Error Message for Incorrect SIN")
    public void verifyErrorIncorrectSIN() throws Exception {
        Logger.logStep("Verify Error Message for Incorrect SIN");
        craDirectDeposit.verifyErrorIncorrectSINFormat();
    }

    @QAFTestStep
    @When("User enter valid SIN")
    public void enterValidSIN() throws Exception {
        Logger.logStep("User enter valid SIN");
        craDirectDeposit.enterSINNumber(AutomationData.VALID_SIN);
    }

    @QAFTestStep
    @Then("Verify User is on CRA Review page")
    public void verifyUserOnVerifyChangesPage() throws Exception {
        Logger.logStep("Verify User is on CRA Review page");
        craDirectDeposit.verifyReviewHeader();
    }

    @QAFTestStep
    @When("UnMask the SIN Number value and verify")
    public void unMaskSINNumber() throws Exception {
        Logger.logStep("UnMask the SIN Number value");
        craDirectDeposit.unMaskSINNumber(AutomationData.VALID_SIN);
    }

    @QAFTestStep
    @When("Mask the SIN Number value and verify")
    public void maskSINNumber() throws Exception {
        Logger.logStep("Mask the SIN Number value and verify");
        craDirectDeposit.maskSINNumber();
    }

    @QAFTestStep
    @Then("Verify Content on Review page")
    public void verifyContentOnReview() throws Exception {
        Logger.logStep("Verify Content on Review page");
        craDirectDeposit.verifyReviewBodyAndContent();
    }

    @QAFTestStep
    @Then("Verify Account Number on Review page")
    public void verifyAccountNumberOnReview() throws Exception {
        Logger.logStep("Verify Account Number on Review page");
        craDirectDeposit.verifyAccountNumberOnReviewPage();
    }

    @QAFTestStep
    @Then("Verify Terms and Condition Link on CRA Review")
    public void verifyTermsAndConditionLinkCRA() throws Exception {
        Logger.logStep("Verify Terms and Condition Link on CRA Review");
        craDirectDeposit.verifyTermsAndConditionLink();
    }

    @QAFTestStep
    @Then("Verify User is on CRA Confirmation page")
    public void verifyCRAConfirmationPage() throws Exception {
        Logger.logStep("Verify User is on CRA Confirmation page");
        craDirectDeposit.verifyConfirmationHeader();
    }

    @QAFTestStep
    @Then("Verify CRA Confirmation Content")
    public void verifyCRAConfirmationContent() throws Exception {
        Logger.logStep("Verify CRA Confirmation Content");
        craDirectDeposit.verifyConfirmationBodyAndContent();
        craDirectDeposit.verifyConfirmationBodyAndImageIcons();
    }

    @QAFTestStep
    @When("User click Edit on Review")
    public void clickEditOnReview() throws Exception {
        Logger.logStep("User click Edit on Review");
        craDirectDeposit.clickEditButton();
    }

    @QAFTestStep
    @When("Choose an Account from Dropdown")
    public void chooseAccount() throws Exception {
        Logger.logStep("Choose an Account from Dropdown");
        craDirectDeposit.selectAccountFromDropdown();
    }

    @QAFTestStep
    @When("SIN Field is empty")
    public void sinFieldEmpty() throws Exception {
        Logger.logStep("SIN Field is empty");
        craDirectDeposit.clearSINNumber();
    }

    @QAFTestStep
    @When("UnMask the SIN Number value on Review and verify")
    public void unMaskSINReview() throws Exception {
        Logger.logStep("UnMask the SIN Number value on Review and verify");
        craDirectDeposit.unMaskAndVerifyReviewSIN(AutomationData.VALID_SIN);
    }

    @QAFTestStep
    @When("Mask the SIN Number value on Review and verify")
    public void maskSINReview() throws Exception {
        Logger.logStep("Mask the SIN Number value on Review and verify");
        craDirectDeposit.maskAndVerifyReviewSIN();
    }

    @QAFTestStep
    @When("Enter alphanumeric chars in SIN field and verify")
    public void enterAlphanumericCharsSIN() throws Exception {
        Logger.logStep("Enter alphanumeric chars in SIN field and verify");
        craDirectDeposit.enterSINNumber("ABcd@123");
        craDirectDeposit.verifySINNumber("123");
    }

    @QAFTestStep
    @Then("Enter SIN greater than 9 chars and verify")
    public void enterMorethanNineCharsSIN() throws Exception {
        Logger.logStep("Enter SIN greater than 9 chars and verify");
        craDirectDeposit.enterSINNumber("12345678901");
        craDirectDeposit.verifySINNumber("123456789");
    }

    @QAFTestStep
    @When("Click Cancel on Enter details")
    public void clickCancelOnEnterDetails() throws Exception {
        Logger.logStep("Click Cancel on Enter details");
        craDirectDeposit.clickExitButton();
    }

    @QAFTestStep
    @When("Click Terms and Condition Link on CRA Review")
    public void clickTCOnReviewPage() throws Exception {
        Logger.logStep("Click Terms and Condition Link on CRA Review");
        craDirectDeposit.clickTermsConditionsCRA();
    }

    @QAFTestStep
    @Then("Verify Navigation to Terms and Condition Tab CRA")
    public void verifyTCNavigation() throws Exception {
        Logger.logStep("Verify Navigation to Terms and Condition Tab CRA");
        craDirectDeposit.verifyTermsConditionsNavigationCRA();
    }

    @QAFTestStep
    @Then("Verify Content on Terms and Condition Tab CRA")
    public void verifyContentTCTab() throws Exception {
        Logger.logStep("Verify Content on Terms and Condition Tab CRA");
        craDirectDeposit.verifyContentTermsCRA();
    }

    @QAFTestStep
    @And("^Verify HeadsUp Content for SIN Field$")
    public void verifyHeadsUpContentForSINField() throws Exception {
        Logger.logStep("Verify HeadsUp Content for SIN Field");
        craDirectDeposit.verifyHeadsUpContent();
    }
    @QAFTestStep
    @And("^Verify Navigation to InfoSource and Closed$")
    public void verifyNavigationToInfoSource() throws Exception {
        craDirectDeposit.clickInfoSourceLink();
        craDirectDeposit.verifyInfoSourceExternalLinkClosed();
    }
    @QAFTestStep
    @And("^Verify Terms and Conditions is closed$")
    public void verifyTermsAndConditionsIsClosed() throws  Exception{
        craDirectDeposit.closeTermsConditions();
    }
}

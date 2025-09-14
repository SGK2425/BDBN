package com.quantum.steps.ui.orderCheque;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class OrderChequeSteps extends PageObject_Base {

    @QAFTestStep
    @When("User Click on Order Cheque card")
    public void userClickOnOrderChequeCard() throws Exception {
        orderCheque.userValidateAndClickOnOrderCheque();
    }

    @QAFTestStep
    @Then("^Verify Order Cheque Page Header$")
    public void verifyOrderChequePageHeader() throws Exception {
        orderCheque.validateOrderChequePageHeader();
    }

    @QAFTestStep
    @And("^Verify Order Cheque Page Body$")
    public void verifyOrderChequePageBody() throws Exception {
        orderCheque.validateOrderChequePageBody(true);
    }

    // QTF could not generate test method starting with setup
    @QAFTestStep
    @Then("^Setup Data for OrderCheque Execution$")
    public void setupDataForOrderChequeExecution() throws Exception {
        orderCheque.setupExecutionData();
    }

    @QAFTestStep
    @Given("^User Click on Order Cheque Cancel button$")
    public void userClickOnOrderChequeCancelButton() throws Exception {
        orderCheque.clickOnCancelButton();
    }

    @QAFTestStep
    @Then("^Verify Banner is not present$")
    public void verifyBannerIsNotPresent() throws Exception {
        orderCheque.verifyBannerIsNotPresent();
    }

    @QAFTestStep
    @And("^User Click on Add Additional Names button$")
    public void userClickOnAddAdditionalNamesButton() throws Exception {
        orderCheque.clickOnAddAdditionalNameButton();
    }

    @QAFTestStep
    @And("^User Click on Order Cheque Continue button$")
    public void userClickOnOrderChequeContinueButton() throws Exception {
        orderCheque.clickOnContinueButton();
    }

    @QAFTestStep
    @Then("^Verify Inline Errors Order Cheque$")
    public void verifyInlineErrorsOrderCheque() throws Exception {
        orderCheque.verifyInlineErrorsOrderCheque();
    }

    @QAFTestStep
    @Then("^Verify Banner is present and validate buttons and functionality$")
    public void verifyBannerIsPresentAndValidateButtonsAndFunctionality() throws Exception {
        orderCheque.verifyBannerFunctionality();
    }

    @QAFTestStep
    @And("^User Enter Data on Order Cheque Page$")
    public void userEnterDataOnOrderChequePage() throws Exception {
        orderCheque.userEnterDataOnOrderChequePage();
    }

    @QAFTestStep
    @Then("^Verify Order Cheque Verify Page Header$")
    public void verifyOrderChequeVerifyPageHeader() throws Exception {
        orderCheque.userVerifyOrderChequeVerifyPageHeader();
    }

    @QAFTestStep
    @And("^Click on Checking Account$")
    public void clickOnCheckingAccount() throws Exception {
        orderCheque.clickOnCheckingAccount();
    }

    @QAFTestStep
    @And("^User Click On Edit Button Verify Page$")
    public void userClickOnEditButtonVerifyPage() throws Exception {
        orderCheque.userClickOnEditButtonVerifyPage();
    }

    @QAFTestStep
    @And("^Verify Data Entered before$")
    public void verifyDataEnteredBefore() throws Exception {
        orderCheque.validateDataEntered();
    }

    @QAFTestStep
    @And("^Verify Order Cheque Verify Page Body$")
    public void verifyOrderChequeVerifyPageBody() throws Exception {
        orderCheque.validateVerifyPageBody();
    }

    @QAFTestStep
    @Given("^User Click On Continue Button Verify Page$")
    public void userClickOnContinueButtonVerifyPage() throws Exception {
        orderCheque.userClickOnContinueButtonVerifyPage();
    }

    @QAFTestStep
    @Then("^Verify Henderson page$")
    public void verifyHendersonPage() throws Exception {
        orderCheque.verifyHendersonPage();
    }

    @QAFTestStep
    @And("^Click on Your Information Link$")
    public void clickOnYourInformationLink() throws Exception {
        orderCheque.clickOnYourInformationLink();
    }

    @QAFTestStep
    @Then("^Validate Your Information Page$")
    public void validateYourInformationPage() throws Exception {
        orderCheque.verifyYourInformationPage();
    }

    @QAFTestStep
    @And("^Verify Order Cheque Page Body when click Edit button on Verify Page$")
    public void verifyOrderChequePageBodyWhenClickEditButtonOnVerifyPage() throws Exception {
        orderCheque.validateOrderChequePageBody(true);
    }

    @QAFTestStep
    @And("^User Click on Cancel Button On Verify Page$")
    public void userClickOnCancelButtonOnVerifyPage() throws Exception{
        orderCheque.userClickOnCancelButtonOnVerifyPage();
    }

    @QAFTestStep
    @Then("^Verify Yellow Banner is present$")
    public void verifyYellowBannerIsPresent() throws Exception {
        orderCheque.verifyYellowBannerIsPresent();
    }

    @QAFTestStep
    @Then("^Verify Blue Banner is present$")
    public void verifyBlueBannerIsPresent() throws Exception {
        orderCheque.verifyBlueBannerIsPresent();
    }

    @QAFTestStep
    @And("^Verify Your Information hyperlink$")
    public void verifyYourInformationHyperlink() throws Exception{
        orderCheque.verifyYourInformationHyperlink();
    }

    @QAFTestStep
    @And("^User Click on Order Cheque card Bank Services$")
    public void userClickOnOrderChequeCardBankServices() throws Exception{
        orderCheque.verifyAndClickOrderChequeCardBankServices();
    }
}

package com.quantum.steps.ui.bankServices.linkBankAccountsToDebitCard;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class LinkBankAccountsToDebitCardSteps extends PageObject_Base {

    @QAFTestStep
    @And("^User Click on Link Accounts To Debit Card$")
    public void userClickOnLinkAccountsToDebitCard() throws Exception {
        linkBankAccountsToDebitCard.userClickOnLinkAccountsToDebitCard();
    }

    @QAFTestStep
    @Then("^Verify Link Bank Accounts To Debit Card Page Header$")
    public void verifyLinkBankAccountsToDebitCardPageHeader() throws Exception {
        linkBankAccountsToDebitCard.verifyLinkBankAccountsToDebitCardPageHeader();
    }

    @QAFTestStep
    @And("^Verify Link Bank Accounts To Debit Card Page Body$")
    public void verifyLinkBankAccountsToDebitCardPageBody() throws Exception {
        linkBankAccountsToDebitCard.verifyLinkBankAccountsToDebitCardPageBody();
    }

    @QAFTestStep
    @And("^Verify Link Bank Accounts To Debit Card Extended Page Body$")
    public void verifyLinkBankAccountsToDebitCardExtendedPageBody() throws Exception {
        linkBankAccountsToDebitCard.verifyLinkBankAccountsToDebitCardExtendedPageBody();
    }

    @QAFTestStep
    @And("^Setup Data for Link Accounts to Debit Card$")
    public void setupDataForLinkAccountsToDebitCard() throws Exception {
        linkBankAccountsToDebitCard.setupDataForLinkAccountsToDebitCard();
    }

    @QAFTestStep
    @Given("^User Click On Cancel Button On Link Your Accounts To Debit Card Initial Page$")
    public void userClickOnCancelButtonOnLinkYourAccountsToDebitCardInitialPage() throws Exception {
        linkBankAccountsToDebitCard.userClickOnCancelButtonOnLinkYourAccountsToDebitCardInitialPage();
    }

    @QAFTestStep
    @Then("^Verify Overlay Banner is present Link Your Accounts to Debit Card and validate functionality$")
    public void verifyOverlayBannerIsPresentLinkYourAccountsToDebitCardAndValidateFunctionality() throws Exception {
        linkBankAccountsToDebitCard.verifyOverlayBanner();
    }

    @QAFTestStep
    @When("^User Click On Continue Button On Link Your Accounts To Debit Card Initial Page$")
    public void userClickOnContinueButtonOnLinkYourAccountsToDebitCardInitialPage() throws Exception {
        linkBankAccountsToDebitCard.clickContinueButton();
    }

    @QAFTestStep
    @Then("^Verify Bottom Page Inline Error$")
    public void verifyBottomPageInlineError() throws Exception {
        linkBankAccountsToDebitCard.verifyBottomPageInlineError();
    }

    @QAFTestStep
    @And("^Verify InLine Errors$")
    public void verifyInLineErrors() throws Exception {
        linkBankAccountsToDebitCard.verifyPageInlineError();
    }

    @QAFTestStep
    @Given("^User Enter Valid Data Link Your Accounts To Debit Card$")
    public void userEnterValidDataLinkYourAccountsToDebitCard() throws Exception {
        linkBankAccountsToDebitCard.userEnterValidDataLinkYourAccountsToDebitCard();
    }

    @QAFTestStep
    @Then("^Verify Link Accounts To Debit Card Second Page Header$")
    public void verifyLinkAccountsToDebitCardSecondPageHeader() throws Exception {
        linkBankAccountsToDebitCard.verifyLinkAccountsToDebitCardSecondPageHeader();
    }

    @QAFTestStep
    @And("^User Click On Edit Button On Link Your Accounts To Debit Card Second Page$")
    public void userClickOnEditButtonOnLinkYourAccountsToDebitCardSecondPage() throws Exception {
        linkBankAccountsToDebitCard.clickEditButton();
    }

    @QAFTestStep
    @And("^Validate Data Entered before in Debit Card page is still present$")
    public void validateDataEnteredBeforeInDebitCardPageIsStillPresent() throws Exception {
        linkBankAccountsToDebitCard.validateDataEnteredBefore();
    }

    @QAFTestStep
    @And("^Verify Link Accounts To Your Debit Card Second Page Body$")
    public void verifyLinkAccountsToYourDebitCardSecondPageBody() throws Exception {
        linkBankAccountsToDebitCard.validateSecondPageBody();
    }

    @QAFTestStep
    @And("^User Click On Cancel Button On Link Your Accounts To Debit Card Second Page$")
    public void userClickOnCancelButtonOnLinkYourAccountsToDebitCardSecondPage() throws Exception {
        linkBankAccountsToDebitCard.clickCancelPage2Btn();
    }

    @QAFTestStep
    @And("^User validate Overlay Banner and stay On Link Your Accounts To Debit Card Second Page$")
    public void userValidateOverlayBannerAndStayOnLinkYourAccountsToDebitCardSecondPage() throws Exception {
        linkBankAccountsToDebitCard.overlayBannerPage2();
    }

    @QAFTestStep
    @And("^User Click On Update Button On Link Your Accounts To Debit Card Second Page$")
    public void userClickOnUpdateButtonOnLinkYourAccountsToDebitCardSecondPage() throws Exception {
        linkBankAccountsToDebitCard.clickUpdateBtnPage2();
    }

    @QAFTestStep
    @Then("^Verify Link Accounts To Debit Card Confirmation Page Header$")
    public void verifyLinkAccountsToDebitCardConfirmationPageHeader() throws Exception {
        linkBankAccountsToDebitCard.verifyConfirmationPage();
    }

    @QAFTestStep
    @And("^Verify Link Accounts To Debit Card Confirmation Page Body$")
    public void verifyLinkAccountsToDebitCardConfirmationPageBody() throws Exception {
        linkBankAccountsToDebitCard.verifyConfirmationPageBody();
    }

    @QAFTestStep
    @And("^User Click On Okay Button On Link Your Accounts To Debit Card Confirmation Page$")
    public void userClickOnOkayButtonOnLinkYourAccountsToDebitCardConfirmationPage() throws Exception {
        linkBankAccountsToDebitCard.clickOkayConfirmationPageBody();
    }
}

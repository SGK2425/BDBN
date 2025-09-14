package com.quantum.steps.ui.cardRegistration;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.qmetry.qaf.automation.step.QAFTestStepProvider;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

@QAFTestStepProvider
public class DebitCardRegistrationSteps extends PageObject_Base {

    @QAFTestStep
    @Then("^Navigate to Debit card registration step one$")
    public void userWillNavigatesToTheDebitCardRegistrationStepOne() throws Exception {
        Logger.logStep("Navigate to Step 1 of 3 - Set up your digital banking features page");
        debitCardRegistration.navigateToDebitCardRegistrationStepOne();
    }

    @QAFTestStep
    @And("^Navigate to Debit card registration step two$")
    public void userWillNavigatesToTheDebitCardRegistrationStepTwo() throws Exception {
        Logger.logStep("Navigate to Step 2 of 3 - Enter your details page");
        debitCardRegistration.navigateToDebitCardRegistrationStepTwo();
    }

    @QAFTestStep
    @Then("^User go back to the sign in page$")
    public void userGoBackToTheSignInPage() throws Exception {
        Logger.logStep("Navigate back to sign is screen");
        loginScreen.waitForLoginScreenToLoad();
    }

    @QAFTestStep
    @Then("^Verify Debit card registration step one page context$")
    public void verifyDebitCardRegistrationStepOnePageContext() throws Exception {
        Logger.logStep("Verify Step 1 of 3 - Set up your digital banking features page context");
        debitCardRegistration.verifyDebitCardRegistrationStepOnePageContext();
    }

    @QAFTestStep
    @Then("^Verify Debit card registration step two page context$")
    public void verifyDebitCardRegistrationStepTwoPageContext() throws Exception {
        Logger.logStep("Verify Step 2 of 3 - Enter your details page context");
        debitCardRegistration.verifyDebitCardRegistrationStepTwoPageContext();
    }

    @QAFTestStep
    @When("^User enters Card Number and Phone Number$")
    public void userEntersCardNumberAndPhoneNumber() throws Exception {
        Logger.logStep("Enter Debit card number and phone number");
        debitCardRegistration.enterCardAndPhoneNumber(AutomationData.getLoginCardNumber(), AutomationData.getUserPhoneNumber());
    }

    @QAFTestStep
    @Then("^Dismissal banner displays for confirmation$")
    public void dismissalBannerDisplaysForConfirmation() throws Exception {
        Logger.logStep("Verify bottom dismissal banner");
        debitCardRegistration.verifyDismissalBanner();
    }

    @QAFTestStep
    @And("^Navigate to registration experience page$")
    public void navigateToRegistrationExperiencePage() throws Exception {
        Logger.logStep("Navigate to registration experience page");
        debitCardRegistration.navigateToRegistrationExperiencePage();
    }

    @QAFTestStep
    @And("^Click on Register Without Added Features button$")
    public void clickOnRegisterWithoutAddedFeaturesButton() throws Exception {
        Logger.logStep("Click Register without added features button");
        debitCardRegistration.clickRegisterWithoutAddedFeaturesButton();
    }

    @QAFTestStep
    @Given("^Click on Quick Setup Terms link - Debit Card Registration$")
    public void clickOnQuickSetupTermsLinkDebitCardRegistration() throws Exception {
        Logger.logStep("Click on Quick Setup Terms link - Debit Card Registration");
        debitCardRegistration.clickQuickSetupTermsLink();
    }

    @QAFTestStep
    @When("^Navigate to quick setup terms page content$")
    public void navigateToQuickSetupTermsPageContent() throws Exception {
        Logger.logStep("Navigate to Quick setup terms page");
        debitCardRegistration.navigateToQuickSetupTermsPage();
    }

    @QAFTestStep
    @Then("^Click on close button on quick setup terms page$")
    public void clickOnCloseButtonOnQuickSetupTermsPage() throws Exception {
        Logger.logStep("Click Quick setup terms page close icon");
        debitCardRegistration.clickQuickSetupTermsPageCloseIcon();
    }

    @QAFTestStep
    @Given("^Click on Electronic Banking Service Agreement - Debit Card Registration$")
    public void clickOnElectronicBankingServiceAgreementLinkDebitCardRegistration() throws Exception {
        Logger.logStep("Click on Electronic Banking Service Agreement link");
        debitCardRegistration.clickElectronicBankingServiceAgreementLink();

    }

    @QAFTestStep
    @When("^Navigate to Electronic Banking Service Agreement page$")
    public void navigateToElectronicBankingServiceAgreementPage() throws Exception {
        Logger.logStep("Navigate to Electronic Banking Service Agreement page");
        debitCardRegistration.navigateToElectronicBankingServiceAgreementPage();
    }

    @QAFTestStep
    @Then("^Click on close button on Electronic Banking Service Agreement page$")
    public void clickOnCloseButtonOnElectronicBankingServiceAgreementPage() throws Exception {
        Logger.logStep("Click on close button on Electronic Banking Service Agreement page");
        debitCardRegistration.clickElectronicBankingServiceAgreementPageCloseIcon();
    }

    @QAFTestStep
    @And("^Click on No Stay button on notification popup$")
    public void clickOnNoStayButtonOnNotificationPopup() throws Exception {
        Logger.logStep("Click on No Stay button on notification popup");
        debitCardRegistration.clickNoStayButtonOnLeavingNotification();
    }

    @QAFTestStep
    @And("^Click on Yes leave button on notification popup$")
    public void clickOnYesLeaveButtonOnNotificationPopup() throws Exception {
        Logger.logStep("Click on Yes leave button on notification popup");
        debitCardRegistration.clickYesLeaveButtonOnLeavingNotification();
    }

    @QAFTestStep
    @Given("^Click on Continue button - Debit Card Registration$")
    public void clickOnContinueButtonDebitCardRegistration() throws Exception {
        Logger.logStep(("User Click on Continue Button - Debit Card Registration"));
        debitCardRegistration.clickContinueButton();
    }

    @QAFTestStep
    @And("^Click on Cancel Button - Debit Card Registration$")
    public void clickOnCancelButtonDebitCardRegistration() throws Exception {
        Logger.logStep(("User Click on Cancel Button - Debit Card Registration"));
        debitCardRegistration.clickCancelButton();
    }

    @QAFTestStep
    @And("^Navigate to Debit card registration step three$")
    public void navigateToDebitCardRegistrationStepThree() throws Exception {
        Logger.logStep("Navigate to Step 3 of 3 - Create a new password page");
        debitCardRegistration.navigateToDebitCardRegistrationStepThree();
    }

    @QAFTestStep
    @And("^Verify Debit card registration step three page context$")
    public void verifyDebitCardRegistrationStepThreePageContext() throws Exception {
        Logger.logStep("Verify Step 3 of 3 - Create a new password page context");
        debitCardRegistration.verifyDebitCardRegistrationStepThreePageContext();
    }

    @QAFTestStep
    @And("^Click on info icon beside the special characters criteria$")
    public void clickOnInfoIconBesideTheSpecialCharactersCriteria() throws Exception {
        Logger.logStep("Click on info icon beside the special characters criteria");
        debitCardRegistration.clickSpecialCharacterInfoIcon();
    }

    @QAFTestStep
    @And("^Verify special characters description popup content$")
    public void verifySpecialCharacterDescriptionPopupContent() throws Exception {
        Logger.logStep("Verify special character description popup content");
        debitCardRegistration.verifySpecialCharactersInfoPopoverContent();
    }

    @QAFTestStep
    @And("^User enters valid password in create password field$")
    public void userEntersValidPasswordInCreatePasswordField() throws Exception {
        Logger.logStep("User enters valid password in create password field");
        debitCardRegistration.enterDataInCreatePasswordField(AutomationData.PASSWORD);
    }

    @QAFTestStep
    @And("^Click on SAVE PASSWORD button - Debit Card Registration$")
    public void clickOnSAVEPASSWORDButtonDebitCardRegistration() throws Exception {
        Logger.logStep("Click on SAVE PASSWORD button - Debit Card Registration");
        debitCardRegistration.clickSavePasswordButton();
    }

    @QAFTestStep
    @Then("^User will be taken to the Registration success screen$")
    public void userWillBeTakenToTheRegistrationSuccessScreen() throws Exception {
        Logger.logStep("User will be taken to the Registration success screen");
        debitCardRegistration.verifyDebitCardRegistrationSuccessScreen();
    }

    @QAFTestStep
    @Then("^Verify system highlight the input field and criteria in red$")
    public void verifySystemHighlightTheInputFieldAndCriteriaInRed() throws Exception {
        Logger.logStep("Verify system highlight the input field and criteria in red");
        debitCardRegistration.verifyPasswordInputFieldHighlights();
    }

    @QAFTestStep
    @Given("^Remove card from database - Debit Card Registration$")
    public void removeCardFromDatabaseDebitCardRegistration() throws Exception {
        Logger.logStep("Remove card from database if already registered");
        debitCardRegistration.deleteCardFromDataBase();
    }

    @QAFTestStep
    @And("^User enters valid Phone Number - Debit Card Registration$")
    public void userEntersValidPhoneNumberDebitCardRegistration() throws Exception {
        Logger.logStep("User enters valid Phone Number - Debit Card Registration");
        debitCardRegistration.enterPhoneNumber(AutomationData.getUserPhoneNumber());
    }

    @QAFTestStep
    @And("^Verify inline error for enter debit card number field$")
    public void verifyInlineErrorForEnterDebitCardNumberField() throws Exception {
        Logger.logStep("Verify inline error for enter debit card number field");
        debitCardRegistration.verifyDebitCardFieldInlineError();
    }

    @QAFTestStep
    @And("^User enters invalid debit card number$")
    public void userEntersInvalidDebitCardNumber() throws Exception {
        Logger.logStep("User enters invalid debit card number");
        debitCardRegistration.enterCardNumber("12345");
    }

    @QAFTestStep
    @And("^User enters a valid debit card number$")
    public void userEntersValidDebitCardNumber() throws Exception {
        Logger.logStep("User enters a valid debit card card number");
        debitCardRegistration.enterCardNumber(AutomationData.getCardNumber());
    }

    @QAFTestStep
    @And("^Verify inline error for phone number field$")
    public void verifyInlineErrorForPhoneNumberField() throws Exception {
        Logger.logStep("Verify inline error for phone number field");
        debitCardRegistration.verifyPhoneNumberFieldInlineError();
    }

    @QAFTestStep
    @And("^User enters invalid phone number - Debit Card Registration$")
    public void userEntersInvalidPhoneNumberDebitCardRegistration() throws Exception {
        Logger.logStep("User enters invalid phone number");
        debitCardRegistration.enterPhoneNumber("12345");
    }

    @QAFTestStep
    @And("^Verify banner and inline error for debit card and phone number fields$")
    public void verifyBannerAndInlineErrorForDebitCardAndPhoneNumberFields() throws Exception {
        Logger.logStep("Verify banner and inline error for debit card and phone number fields");
        debitCardRegistration.verifyBannerErrorForInvalidCardAndPhoneNumberFields();
        debitCardRegistration.verifyBannerErrorDebitCardNumberLink();
        debitCardRegistration.verifyBannerErrorPhoneNumberLink();
        debitCardRegistration.verifyDebitCardFieldInlineError();
        debitCardRegistration.verifyPhoneNumberFieldInlineError();
    }

    @QAFTestStep
    @And("^User click Cancel and Leave button and back to sign in page$")
    public void userClickCancelAndLeaveButtonAndBackToSignInPage() throws Exception {
        Logger.logStep(("User click Cancel and Leave button and back to sign in page"));
        debitCardRegistration.clickCancelButton();
        debitCardRegistration.clickLeaveButton();
        loginScreen.waitForLoginScreenToLoad();
    }

    @QAFTestStep
    @And("^User enters a valid debit card and a phone number does not match$")
    public void userEntersAValidDebitCardAndAPhoneNumberDoesNotMatch() throws Exception {
        Logger.logStep(("User enters a valid debit card and a phone number does not match"));
        debitCardRegistration.enterCardAndPhoneNumber(AutomationData.getCardNumber(), "1234567890");
    }

    @QAFTestStep
    @And("^Verify banner error for the information does not match records$")
    public void verifyBannerErrorForTheInformationDoesNotMatchRecords() throws Exception {
        Logger.logStep(("Verify banner error for the information does not match records"));
        debitCardRegistration.verifyBannerErrorForInformationDoesNotMatchRecords();
    }

    @QAFTestStep
    @And("^Verify banner error for debit card already registered$")
    public void verifyBannerErrorForDebitCardAlreadyRegistered() throws Exception {
        Logger.logStep(("Verify banner error for debit card already registered"));
        debitCardRegistration.verifyBannerErrorForDebitCardAlreadyRegistered();
    }

    @QAFTestStep
    @And("^User click back to sign in link on the banner error$")
    public void userClickBackToSignInLinkOnTheBannerError() throws Exception {
        Logger.logStep(("User click back to sign in link on the banner error"));
        debitCardRegistration.clickBannerErrorBackToSignInLink();
    }

    @QAFTestStep
    @And("^User enters a Credit Card Number and Phone Number$")
    public void userEntersACreditCardNumberAndPhoneNumber() throws Exception {
        Logger.logStep(("User enters a Credit Card Number and Phone Number"));
        AutomationData.switchCustomer(AutomationData.getAnotherCardNumberForETransfer(), AutomationData.getAnotherCardPasswordForETransfer(), AutomationData.FEATURE.DEBITCARDREGISTRATION);
        debitCardRegistration.enterCardAndPhoneNumber(AutomationData.getAnotherCardNumberForETransfer(),"1234567890");
    }

    @QAFTestStep
    @And("^Verify banner error for attempting with credit card$")
    public void verifyBannerErrorForAttemptingWithCreditCard() throws Exception {
        Logger.logStep(("Verify banner error for attempting with credit card"));
        debitCardRegistration.verifyBannerErrorForAttemptingWithCreditCard();
    }

    @QAFTestStep
    @And("^User enters a Small Business Card Number and Phone Number$")
    public void userEntersASmallBusinessCardNumberAndPhoneNumber() throws Exception {
        Logger.logStep(("User enters a Small Business Card Number and Phone Number"));
        debitCardRegistration.enterCardAndPhoneNumber(AutomationData.getLoginCardNumber(), "1234567890");
    }

    @QAFTestStep
    @And("^Verify banner error for attempting with Small Business Card$")
    public void verifyBannerErrorForAttemptingWithSmallBusinessCard() throws Exception {
        Logger.logStep(("Verify banner error for attempting with Small Business Card"));
        debitCardRegistration.verifyBannerErrorForAttemptingWithSmallBusinessCard();
    }

    @QAFTestStep
    @And("^Debit Card Register - Verify leave or stay notification popup content$")
    public void debitCardRegisterVerifyLeaveOrStayNotificationPopupContent() throws Exception {
        Logger.logStep(("Verify leave or stay notification popup content"));
        debitCardRegistration.verifyLeaveOrStayConfirmationPopup();
    }
}

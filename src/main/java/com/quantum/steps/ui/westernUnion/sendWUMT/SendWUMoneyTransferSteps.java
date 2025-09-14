package com.quantum.steps.ui.westernUnion.sendWUMT;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;

public class SendWUMoneyTransferSteps extends PageObject_Base {

    @QAFTestStep
    @Then("^Setup data for WU Money Transfer$")
    public void setupExecutionDataWUStep() throws Exception {
        sendWU.setupExecutionDataForWU();
    }

    @QAFTestStep
    @Then("^Verify Send Western Union Money Transfer Step 1 Content$")
    public void verifySendWUStep1Content() throws Exception {
        Logger.logStep("Verifying Send WU Step 1");
        sendWU.validateSendMoneyTransferStep1Content();
    }

    @QAFTestStep
    @And("^Verify User is on Send Western Union Money Transfer Step 1$")
    public void verifyUserIsOnSendWUStep1() throws Exception {
        Logger.logStep("Verifying User is on Step 1 of Send Western Union Monwy Transfer");
        sendWU.verifyUserIsOnSendWUStep1();
    }

    @QAFTestStep
    @Then("^Select \"(.+)\" from Country dropdown on Send Western Union Money Transfer$")
    public void selectCountrySendWUForm(String country) throws Exception {
        Logger.logStep(String.format("Selecting %s from the dropdown",country));
        sendWU.selectCountryFromDropdownInSendWUForm(country);
    }

    @QAFTestStep
    @Then("^Select Province and City on Send Western Union$")
    public void selectProvinceAndCity() throws Exception {
        Logger.logStep("Verify user is able to select Province and City for Eligible Countries");
        sendWU.selectProvinceAndCityOnSendWU();
    }

    @QAFTestStep
    @Then("^Verify Restriction Message for the country$")
    public void verifyRestrictionMessage() throws Exception {
        Logger.logStep("Verify Restriction Message displayed for the selected country");
        sendWU.verifyRestrictionMessage();
    }

    @QAFTestStep
    @Then("^Select Currency from the dropdown of Send Western Union Money Transfer$")
    public void selectCurrencySendWUForm() throws Exception {
        Logger.logStep("Selecting currency from the dropdown");
        sendWU.selectCurrencyInSendWUForm();
        sendWU.getCurrencyCodeForSelectedCurrency();
    }

    @QAFTestStep
    @Then("^Verify Content when Currency is Selected on Send Western Union Money Transfer$")
    public void verifyTransactionFormSendWUForm() throws Exception {
        Logger.logStep("Verify Content when Currency is Selected on Send Western Union Money Transfer");
        sendWU.verifyCurrencySelectionContent();
    }

    @QAFTestStep
    @Then("^Enter amount \"(.+)\" in \"(.+)\" field and verify Exchange Rate on Send Western Union Money Transfer$")
    public void verifyExchangeCTASendWUForm(String amount, String source) throws Exception {
        Logger.logStep("Verifying Exchange CTA behavior");
        sendWU.verifyExchangeCTAFunctionality(amount,source);
    }

    @QAFTestStep
    @Then("^Enter Promo code - \"(.+)\" in Send Western Union Money Transfer$")
    public void enterPromoCodeSendWUForm(String promoCode) throws Exception {
        Logger.logStep(String.format("Entering '%s' in Promotion Code field",promoCode));
        sendWU.enterPromoCode(promoCode);
    }

    @QAFTestStep
    @And("^Enter Recipient's First Name on Send Western Union Money Transfer$")
    public void enterFirstNameSendWUForm() throws Exception {
        Logger.logStep("Entering first name on Send Western Union Money Transfer form");
        sendWU.enterRecipientFirstNameWU(AutomationData.getFakeData().name().firstName());
    }

    @QAFTestStep
    @And("^Enter Recipient's Last Name on Send Western Union Money Transfer$")
    public void enterLastNameSendWUForm() throws Exception {
        Logger.logStep("Entering last name on Send Western Union Money Transfer form");
        sendWU.enterRecipientLastNameWU(AutomationData.getFakeData().name().lastName());
    }

    @QAFTestStep
    @And("^Enter Recipient's Email on Send Western Union Money Transfer$")
    public void enterEmailSendWUForm() throws Exception {
        Logger.logStep("Entering Email address on Send Western Union Money Transfer form");
        sendWU.enterRecipientEmailWU(AutomationData.getFakeData().internet().emailAddress());
    }

    @QAFTestStep
    @Then("^Click on - Send your recipient a notification email checkbox$")
    public void clickNotifiyCheckboxSendWUForm() throws Exception {
        Logger.logStep("Clicking on Send your recipient a notification email checkbox");
        sendWU.clickNotifyCheckbox();
    }

    @QAFTestStep
    @And("^Select account from the dropdown on Send Western Union Money Transfer$")
    public void selectAccountSendWUForm() throws Exception {
        Logger.logStep("Selecting the account from dropdown");
        sendWU.selectAccountInSendWUForm();
    }

    @QAFTestStep
    @And("^Verify Security Information section on Send Western Union Money Transfer$")
    public void verifySecurityInfoSendWUForm() throws Exception {
        Logger.logStep("Verifying the Security Information section on Send Western Union Money Transfer form");
        sendWU.verifySecurityQuestionSection();
    }

    @QAFTestStep
    @And("^Enter Security Question on Send Western Union Money Transfer$")
    public void enterSecurityQuestionSendWUForm() throws Exception {
        Logger.logStep("Entering Security Question on Send Western Union Money Transfer form");
        sendWU.enterSecurityQuestionWU(AutomationData.secQuestion.replace("?",""));
    }

    @QAFTestStep
    @And("^Enter Security Answer on Send Western Union Money Transfer$")
    public void enterSecurityAnswerSendWUForm() throws Exception {
        Logger.logStep("Entering Security Answer on Send Western Union Money Transfer form");
        sendWU.enterSecurityAnswerWU(AutomationData.enterSecurityAnswer);
    }

    @QAFTestStep
    @And("^Re-Enter Security Question on Send Western Union Money Transfer$")
    public void reEnterSecurityQuestionSendWUForm() throws Exception {
        Logger.logStep("Re-entering Security Answer on Send Western Union Money Transfer form");
        sendWU.enterSecurityAnswerReEnteredWU(AutomationData.reenterSecurityAnswer);
    }

    @QAFTestStep
    @Then("^Verify Exchange Rate Information Based On Country Selected$")
    public void verifyExchangeRateInfoSendWUForm() throws Exception {
        Logger.logStep("Verifying the Exchange Rate Info");
        sendWU.verifyExchangeRateInformation();
    }

    @QAFTestStep
    @Then("^Verify Inline Errors On Send WU Form When Dropdowns Not Selected$")
    public void verifyDropdownErrorsSendWUForm() throws Exception {
        Logger.logStep("Verify Inline Errors and top notification errors when dropdowns not selected");
        sendWU.verifyDropdownErrorsOnWUForm();
    }

    @QAFTestStep
    @Then("^User Clicks on Continue Button on Send Western Union Money Transfer$")
    public void clickContinueCTASendWUForm() throws Exception {
        Logger.logStep("Click on Continue button on Send WU MT");
        sendWU.clickOnSendWUContinueBtn();
    }

    @QAFTestStep
    @Then("^User Clicks on Cancel Button on Send Western Union Money Transfer$")
    public void clickCancelCTASendWUForm() throws Exception {
        Logger.logStep("Click on Cancel button on Send WU MT");
        sendWU.clickOnSendWUCancelBtn();
    }


    @QAFTestStep
    @And("^User Clicks Leave Button on Send Western Union Money Transfer - Step \"(.+)\"$")
    public void clickLeaveButtonSendWUFormStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Clicking Leave button Step '%s'",currentStep));
        sendWU.clickOnLeaveButtonWUStepX(currentStep);
    }

    @QAFTestStep
    @And("^User Clicks Stay Button on Send Western Union Money Transfer - Step \"(.+)\"$")
    public void clickStayButtonSendWUFormStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Clicking Stay button Step '%s'",currentStep));
       sendWU.clickOnStayButtonWUStepX(currentStep);
    }

    @QAFTestStep
    @Then("^Verify Cancel banner content on Send Western Union Money Transfer - Step \"(.+)\"$")
    public void verifyCancelBannerContentSendWUForm(int currentStep) throws Exception {
        Logger.logStep("Verifying the content of Cancel Banner");
        sendWU.verifyCancelBannerWUStepX(currentStep);
    }

    @QAFTestStep
    @And("^Verify User is on Send Western Union Money Transfer Step 2$")
    public void verifyUserIsOnSendWUStep2() throws Exception {
        Logger.logStep("Verifying User is on Step 2 of Send Western Union Money Transfer");
        sendWU.verifyUserIsOnSendWUStep2();
    }

    @QAFTestStep
    @And("^Verify Send Western Union Money Transfer Step 2$")
    public void verifySendWUFormStep2Details() throws Exception {
        Logger.logStep("Verifying the details on Send Western Union Money Transfer Step 2");
        sendWU.verifySendWUReviewPage();
    }

    @QAFTestStep
    @And("^User Clicks Edit button Send Western Union Money Transfer - Step 2$")
    public void userClicksOnEditBtnSendWUStep2() throws Exception {
        Logger.logStep("Clicking Edit button on Send Western Union Money Transfer - Step 2");
        sendWU.userClicksEditBtnOnSendWUStep2();
    }

    @QAFTestStep
    @And("^User Clicks Continue button Send Western Union Money Transfer - Step 2$")
    public void userClicksOnContinueBtnSendWUStep2() throws Exception {
        Logger.logStep("Clicking Continue button on Send Western Union Money Transfer - Step 2");
        sendWU.userClicksContinueBtnOnSendWUStep2();
    }

    @QAFTestStep
    @And("^Verify Send Western Union Money Transfer Step 3$")
    public void verifySendWUFormStep3Details() throws Exception {
        Logger.logStep("Verifying the details on Send Western Union Money Transfer Step 3");
        sendWU.verifySendWUSuccessPage();
        sendWU.addToTransactionObject();
    }

    @QAFTestStep
    @And("^Click on Terms and Conditions checkbox on Send Western Union Money Transfer - Step 2$")
    public void userClicksTCSendWUFormStep2() throws Exception {
        Logger.logStep("Click on Terms and Conditions checkbox on Send WU Step 2");
        sendWU.userClicksOnTermsAndConditionsCheckbox();
    }

    /**
     * Verify RSA Challenge Screen and Submit
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify and Submit RSA Challenge prompt on Send Western Union Money Transfer - Step 2$")
    public void verifySendWURSAChallenge() throws Exception {
        Logger.logStep(String.format("Verify and Submit RSA Challenge prompt on Send WU - Step 2"));
        sendWU.verifyWURSAChallenge();
    }

    @QAFTestStep
    @And("^Click on Done Button on Send Western Union Money Transfer - Step 3$")
    public void clickOnDoneSendWUForm() throws Exception {
        Logger.logStep("Clicking on Done Button on Send Western Union Money Transfer - Step 3");
        sendWU.clickDoneButtonOnSendWU();
    }

    @QAFTestStep
    @And("^Verify Transaction details on WU Money Transfer$")
    public void verifyDetailsOnMoneyTransfer() throws Exception {
        Logger.logStep("Searching the transaction and verifying the details");
        wuTransferHistory.searchAndVerifyDetailsOnWUMoneySent();
    }

    @QAFTestStep
    @Then("^WU - Verify Inline Errors On Send WU Form - Recipient Info section$")
    public void verifyRecipientInfoErrorsSendWUForm() throws Exception {
        Logger.logStep("Verify Inline Errors on the Recipient Info");
        sendWU.verifyRecipientInfoErrors();
    }

    @QAFTestStep
    @Then("^WU - Verify Inline Errors On Send WU Form - Security Info section$")
    public void verifySecurityInfoErrorsSendWUForm() throws Exception {
        Logger.logStep("Verify Inline Errors on the Security Info");
        sendWU.verifySecurityInfoErrors();
    }

    @QAFTestStep
    @Then("^WU - Verify Inline Errors On Send WU Form - Exchange component section$")
    public void verifyExchangeComponentErrorsSendWUForm() throws Exception {
        Logger.logStep("Verify Inline Errors on the Exchange Component");
        sendWU.verifyExchangeComponentErrors();
    }

    @QAFTestStep
    @Then("^WU - Verify Exchange Warning Banner on Send WU Form$")
    public void verifyExchangeWarningBannerSendWUForm() throws Exception {
        Logger.logStep("Verify warning banner on the Exchange Component");
        sendWU.verifyExchangeWarningBanner();
    }

    @QAFTestStep
    @Then("^WU - Verify Promotion Code Error on Send WU Form$")
    public void verifyPromotionCodeErrorSendWUForm() throws Exception {
        Logger.logStep("Verify Promotion code error");
        sendWU.verifyPromoCodeError();
    }
}
/**
 * Register for EMT steps to be used by feature files / scripts to be defined in here. Created by Vivek Gupta - 10th FEB 2022
 */
package com.quantum.steps.ui.emt.registerEMT;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.Then;

public class RegisterEMTSteps extends PageObject_Base {




    @QAFTestStep
    @Then("Verify Register EMT Landing Page")
    public void verifyRegisterEMTLandingPage() throws Exception {
        Logger.logComment("Verify Register EMT Landing Page");
        registerEMT.verifyRegisterEMTLandingPage();
    }

    @QAFTestStep
    @Then("Click on Register EMT Button")
    public void clickOnRegisterEMTButton() throws Exception {
        Logger.logComment("Click on Register EMT Button");
        registerEMT.clickOnRegisterButton();
    }

    @QAFTestStep
    @Then("Verify Register EMT TakeOver")
    public void verifyRegisterEMTTakeOver() throws Exception {
        Logger.logComment("Verify Register EMT TakeOver");
        registerEMT.verifyRegisterEMTTakeOver();
    }

    @QAFTestStep
    @Then("Click on Agree and Register Button on TakeOver")
    public void clickOnAgreeAndRegisterButton() throws Exception {
        Logger.logComment("Click on Agree and Register Button on TakeOver");
        registerEMT.clickOnAgreeAndRegisterButton();
    }

    @QAFTestStep
    @Then("Verify Mandatory email Address Inline Error for register EMT")
    public void verifyMandatoryEmailInlineErrorRegisterEMT() throws Exception {
        Logger.logComment("Verify Mandatory email Address Inline Error for register EMT");
        registerEMT.verifyMandatoryEmailInLineError();
    }

    @QAFTestStep
    @Then("Verify Invalid format email Address Inline Error on register EMT")
    public void verifyInvalidFormatEmailInlineErrorRegisterEMT() throws Exception {
        Logger.logComment("Verify Invalid format email Address Inline Error on register EMT");
        registerEMT.verifyInvalidFormatEmailInLineError();
    }

    @QAFTestStep
    @Then("Verify Invalid character email Address Inline Error on register EMT")
    public void verifyInvalidCharacterEmailInlineErrorRegisterEMT() throws Exception {
        Logger.logComment("Verify Invalid character email Address Inline Error on register EMT");
        registerEMT.verifyInvalidCharacterEmailInLineError();
    }

    @QAFTestStep
    @Then("Enter Invalid format email Address on register EMT")
    public void enterInvalidFormatEmailAddressRegisterEMT() throws Exception {
        Logger.logComment("Enter Invalid format email Address");
        registerEMT.enterEmailOnTakeOver(AutomationData.invalidFormatEmailAddress);
    }

    @QAFTestStep
    @Then("Enter Invalid character email Address on register EMT")
    public void enterInvalidCharacterEmailAddressRegisterEMT() throws Exception {
        Logger.logComment("Enter Invalid character email Address");
        registerEMT.enterEmailOnTakeOver(AutomationData.invalidCharacterEmailAddress);
    }

    @QAFTestStep
    @Then("Enter random valid email Address on register EMT takeover")
    public void enterRandomValidEmailAddressOnRegisterEMT() throws Exception {
        Logger.logComment("Enter random valid email Address on register EMT takeover");
        registerEMT.enterEmailOnTakeOver(AutomationData.getFakeData().internet().emailAddress());
    }

    @QAFTestStep
    @Then("Enter more than max length email Address for register EMT")
    public void enterMaxLengthEmailAddressRegisterEMT() throws Exception {
        Logger.logComment("Enter max length email Address for register EMT");
        registerEMT.enterEmailOnTakeOver(AutomationData.getFakeData().bothify("?#?#?#?#?#?#?#?#?#?#?#?#?#?#?#?#?#?#?#?#?#?#?#?#?#?#?#?#?#?#?#"));
    }

    @QAFTestStep
    @Then("Verify max length email Address Inline Error for register EMT")
    public void verifyMaxLengthEmailInlineError() throws Exception {
        Logger.logComment("Verify max length email Address Inline Error for register EMT");
        registerEMT.verifyMaxLengthEmailInLineError();
    }

    @QAFTestStep
    @Then("Click on Cancel Button on Register TakeOver")
    public void clickOnCancelButtonRegisterTakeOver() throws Exception {
        Logger.logComment("Click on Cancel Button on Register TakeOver");
        registerEMT.clickOnTakeOverCancelButton();
    }

    @QAFTestStep
    @Then("Click on Leave Button on Register Exit banner")
    public void clickOnLeaveButtonOnRegisterExitBanner() throws Exception {
        Logger.logComment("Click on Leave Button on Register Exit banner");
        registerEMT.clickOnLeaveButtonOnBanner();
    }

    @QAFTestStep
    @Then("Verify EMT Register confirmed modal")
    public void verifyEMTRegisterConfirmedModal() throws Exception {
        Logger.logComment("Verify EMT Register confirmed modal");
        registerEMT.verifyRegisteredEMTConfirmationModal();
    }

    @QAFTestStep
    @Then("Click on 'Setup AutoDeposit' on EMT Register confirmed modal")
    public void clickOnSetupAutoDepositOnRegisterModal() throws Exception {
        Logger.logComment("Click on 'Setup AutoDeposit' on EMT Register confirmed modal");
        registerEMT.clickOnSetupAutoDeposit();
    }

    @QAFTestStep
    @Then("^Verify Small Business Interac Register form when Legal Name Same as Trade Name")
    public void verifySBInteracRegisterPageSameLegalTrade() throws Exception {
        Logger.logStep("Verifying the small business Interac Register page when Legal Name is equal to Trade Name");
        registerEMT.verifyRegisterForInteracTransferSB(RegisterEMTBase.SB_EMT_PROFILE_NAME_CONDITION.SAME_LEGAL_NAME_TRADE_NAME);
    }

    @QAFTestStep
    @Then("^Verify Small Business Interac Register form when Legal Name Not Same as Trade Name")
    public void verifySBInteracRegisterPageNotSameLegalTrade() throws Exception {
        Logger.logStep("Verifying the small business Interac Register page when Legal Name is not equal to Trade Name");
        registerEMT.verifyRegisterForInteracTransferSB(RegisterEMTBase.SB_EMT_PROFILE_NAME_CONDITION.NOT_SAME_LEGAL_NAME_TRADE_NAME);
    }

    @QAFTestStep
    @Then("^Verify Small Business Interac Register form when No Trade Name")
    public void verifySBInteracRegisterPageOnlyLegal() throws Exception {
        Logger.logStep("Verifying the small business Interac Register page when Legal Name is not equal to Trade Name");
        registerEMT.verifyRegisterForInteracTransferSB(RegisterEMTBase.SB_EMT_PROFILE_NAME_CONDITION.NO_TRADE_NAME);
    }

    @QAFTestStep
    @Then("^Select Business Name On SB Interac Register$")
    public void clickOnBusinessNameRadioBtn() throws Exception {
        Logger.logStep("Verifying the Business name is selected");
        registerEMT.selectBusinessNameRadioButton();
    }

    @QAFTestStep
    @Then("^Verify Top Notification Banner on SB Interac Register$")
    public void verifyTopNotificationBannerSB() throws Exception {
        Logger.logStep("Verifying the Top notification banner");
        registerEMT.verifyTopNotificationBanner();
    }
}

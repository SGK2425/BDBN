package com.quantum.steps.ui.accountTransfers.mobileChequeDeposit;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;

public class MobileChequeDepositSteps extends PageObject_Base {

    @QAFTestStep
    @And("^Verify Deposit a cheque link exists or not$")
    public void  verifyDepositCheque() throws Exception {
        mobileChequeDeposit.verifyDepositCheque();
    }

    @QAFTestStep
    @And("^Click on Deposit a Cheque Link$")
    public void  clickOnDepositChequeLink() throws Exception {
        mobileChequeDeposit.clickOnDepositChequeLink();
    }
    @QAFTestStep
    @And("^Verify static text for Deposit a cheque screen$")
    public void verifyEligibleAccountTransfers() throws Exception {
        mobileChequeDeposit.verifyStaticTextMobileChequeDepositScreen();
    }

    @QAFTestStep
    @And("^Enter Random transfer Amount on Deposit Cheque Page$")
    public void enterAmountOnDepositCheque() throws Exception {
        mobileChequeDeposit.enterAmountOnDepositCheque();
    }

    @QAFTestStep
    @And("^Enter Zero transfer Amount on Deposit Cheque Page$")
    public void enterZeroAmountOnDepositCheque() throws Exception {
        mobileChequeDeposit.enterZeroAmountOnDepositCheque();
    }
    @QAFTestStep
    @And("^Select choose and Account on Deposit Cheque Page$")
    public void selectChooseAccountDepositChequePage() throws Exception{
        mobileChequeDeposit.selectChooseAnAccount();
    }

    @QAFTestStep
    @And("^Select the front image button to upload the front end of cheque$")
    public void selectFrontPhotoButton() throws Exception {
        mobileChequeDeposit.selectFrontPhotoButton();
    }

    @QAFTestStep
    @And("^Verify full page error for the ineligible card$")
    public void verifyFullPageErrorInelgibbleCard() throws Exception {
        mobileChequeDeposit.verifyFullPageErrorIneligibleCard();
    }

    @QAFTestStep
    @And("^Verify full page banner error for camera access$")
    public void verifyFullPageErrorCameraAccess() throws Exception {
        mobileChequeDeposit.verifyFullPageErrorCameraAccess();
    }

    @QAFTestStep
    @And("^Click on Don't show this screen button$")
    public void clickDontShowScreen() throws Exception {
        mobileChequeDeposit.clickDontShowScreen();
    }

    @QAFTestStep
    @And("^Click on Edit button on deposit cheque screen$")
    public void clickEditDepositCheque() throws Exception {
        mobileChequeDeposit.clickEditDepositCheque();
    }
    @QAFTestStep
    @And("^Verify Static Content on Photo Instructions Screen$")
    public void verifyStaticTextStepsScreen() throws Exception {
        mobileChequeDeposit.verifyStaticTextStepsScreen();
    }

    @QAFTestStep
    @And("^Upload the front image of the cheque$")
    public void uploadFrontPhotoCheque() throws Exception {
        mobileChequeDeposit.uploadFrontPhotoCheque();
    }

    @QAFTestStep
    @And("^Click on Cancel Capture Button on image upload screen$")
    public void clickCancelCapture() throws Exception {
        mobileChequeDeposit.clickCancelCapture();
    }
    @QAFTestStep
    @And("^Select the back image button to upload the back end of cheque$")
    public void selectBackPhotoButton() throws Exception {
        mobileChequeDeposit.selectBackPhotoButton();
    }
    @QAFTestStep
    @And("^Click on Continue button on deposit cheque screen$")
    public void clickContButton() throws Exception {
        mobileChequeDeposit.clickContinueButtonMobileChequeDepositScreen();
    }
    @QAFTestStep
    @And("^Upload the back image of the cheque$")
    public void uploadBackImageCheque() throws Exception {
        mobileChequeDeposit.uploadBackPhotoCheque();
    }
    @QAFTestStep
    @And("^Verify static text on submitting the cheque screen$")
    public void verifyStaticTextSubmitCheque() throws  Exception {
        mobileChequeDeposit.verifyStaticTextSubmitCheque();
    }
    @QAFTestStep
    @And("^Click on Deposit a Cheque button on submit cheque screen$")
    public void clickDepositChequeButton() throws Exception {
        mobileChequeDeposit.clickDepositChequeButton();
    }
    @QAFTestStep
    @And("^Verify the Error confirmation screen$")
    public void verifyErrorConfirmationScreen() throws Exception {
        mobileChequeDeposit.verifyErrorConfirmationScreen();
    }

    @QAFTestStep
    @And("^Verify static text for banner error and inline error when Amount is entered$")
    public void verifyStaticTextBannerInlineErrorAmountEntered() throws Exception {
        mobileChequeDeposit.verifyBannerErrorDepositChequeAmountEntered();
    }

    @QAFTestStep
    @And("^Verify static text for banner error and inline error when Account is selected$")
    public void verifyBannerErrorDepositChequeAccountSelected() throws Exception {
        mobileChequeDeposit.verifyBannerErrorDepositChequeAccountSelected();
    }

    @QAFTestStep
    @And("^Verify static text for banner error and inline error when Image is uploaded$")
    public void verifyBannerErrorDepositChequeImageUploaded() throws Exception {
        mobileChequeDeposit.verifyBannerErrorDepositChequeImageUploaded();
    }

    @QAFTestStep
    @And("^Verify full page banner and inline errors on deposit cheque screen$")
    public void verifyFullPageBannerInlineErrorDepositCheque() throws Exception {
        mobileChequeDeposit.verifyFullPageBannerInlineErrorDepositCheque();
    }

    @QAFTestStep
    @And("^Click on Retake front photo button$")
    public void clickRetakeFrontButton() throws Exception {
        mobileChequeDeposit.clickRetakeFrontButton();
    }
    @QAFTestStep
    @And("^Click on Retake back photo button$")
    public void clickRetakeBackButton() throws Exception {
        mobileChequeDeposit.clickRetakeBackButton();
    }

    @QAFTestStep
    @And("^Verify inline and banner errors on the cheque deposit screen$")
    public void verifyInlineBannerErrorChequeDeposit() throws Exception {
        mobileChequeDeposit.verifyInlineBannerErrorChequeDeposit();
    }
}

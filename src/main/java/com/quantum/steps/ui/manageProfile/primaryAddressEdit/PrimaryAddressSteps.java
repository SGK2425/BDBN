package com.quantum.steps.ui.manageProfile.primaryAddressEdit;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;

public class PrimaryAddressSteps extends PageObject_Base {

    @QAFTestStep
    @And("^User click on Edit Primary Address$")
    public void userClickOnPrimaryAddressLink() throws Exception {
        primaryAddress.clickOnPrimaryAddressLink();
    }

    @QAFTestStep
    @And("^Validate Edit Primary Address Initial Page Header$")
    public void validateInitialPageEditPrimaryAddressHeader() throws Exception {
        primaryAddress.validateInitialPageEditPrimaryAddressHeaderUI();
    }

    @QAFTestStep
    @And("^Validate Edit Primary Address Initial Page Footer$")
    public void validateInitialPageEditPrimaryAddressFooter() throws Exception {
        primaryAddress.validateInitialPageEditPrimaryAddressFooterUI();
    }

    @QAFTestStep
    @And("^Validate Edit Primary Address Initial Page Body$")
    public void validateInitialPageEditPrimaryAddressBody() throws Exception {
        primaryAddress.validateInitialPageEditPrimaryAddressBodyUI();
    }

    @QAFTestStep
    @And("^User click on Cancel Button Edit Primary Page$")
    public void clickOnCancelButtonEditPrimaryAddress() throws Exception {
        primaryAddress.clickOnCancelButtonEditPrimaryAddressPageUI();
    }

    @QAFTestStep
    @And("^Validate Edit Primary Address Banner and click Stay button$")
    public void validateBannerEditPrimaryAddressAndStay() throws Exception {
        primaryAddress.validateBannerEditPrimaryAddressAndStayInPageUI();
    }

    @QAFTestStep
    @And("^User click on Leave button on Banner from Edit Primary Address page$")
    public void clickLeaveButtonBannerEditPrimaryAddress() throws Exception {
        primaryAddress.clickLeaveButtonBannerEditPrimaryAddressPageUI();
    }

    @QAFTestStep
    @And("^User force errors on mandatory fields$")
    public void generateErrorsOnBannerEditPrimaryAddress() throws Exception {
        primaryAddress.generateErrorsOnEditPrimaryAddressPageUI();
    }

    @QAFTestStep
    @And("^User validate inline errors$")
    public void validateInlineErrorsOnEditPrimaryAddress() throws Exception {
        primaryAddress.validateInlineErrorsOnEditPrimaryAddressPageUI();
    }

    @QAFTestStep
    @And("^Verify User is on Profile and Preferences Page$")
    public void verifyUserIsInProfileAndPreferencesPage() throws Exception {
        primaryAddress.verifyUserIsInProfileAndPreferencesPageUI();
    }

    @QAFTestStep
    @And("^BOS - GetProfileInfo : Get Primary Address from Profile$")
    public void getPrimaryAddressFromProfile() throws Exception {
        primaryAddress.getPrimaryAddressFromProfileAPI();
    }

    @QAFTestStep
    @And("^User Edit Primary Address$")
    public void editPrimaryAddressPage() throws Exception {
        primaryAddress.editPrimaryAddressPageUI();
    }

    @QAFTestStep
    @And("^Click On Continue Button on Edit Primary Address Page$")
    public void clickOnContinueButtonPrimaryAddressPage() throws Exception {
        primaryAddress.clickOnContinueButtonPrimaryAddressPageUI();
    }

    @QAFTestStep
    @And("^Validate Edit Primary Address Second Page Header$")
    public void validateEditPrimaryAddressSecondPageHeader() throws Exception {
        primaryAddress.validateEditPrimaryAddressSecondPageHeaderUI();
    }

    @QAFTestStep
    @And("^Validate Edit Primary Address Second Page Footer$")
    public void validateEditPrimaryAddressSecondPageFooter() throws Exception {
        primaryAddress.validateEditPrimaryAddressSecondPageFooterUI();
    }

    @QAFTestStep
    @And("^Validate Edit Primary Address Second Page Body Canada Post validation$")
    public void validateEditPrimaryAddressSecondPageBodyCanadPost() throws Exception {
        primaryAddress.validateEditPrimaryAddressSecondPageBodyCanadaPostValidationUI();
    }

    @QAFTestStep
    @And("^Validate Products in second page$")
    public void validateEditPrimaryAddressSecondPageBodyProducts() throws Exception {
        primaryAddress.validateEditPrimaryAddressSecondPageBodyProductsUI();
    }

    @QAFTestStep
    @And("^User click on Edit Button$")
    public void userClickOnEditButtonEditPrimaryAddressSecondPage() throws Exception {
        primaryAddress.userClickOnEditButtonEditPrimaryAddressSecondPageUI();
    }

    @QAFTestStep
    @And("^User Validate previous entered data is still present$")
    public void userValidatePreviousEnteredDataEditPrimaryAddressPage() throws Exception {
        primaryAddress.userValidatePreviousEnteredDataEditPrimaryAddressPageUI();
    }

    @QAFTestStep
    @And("^User Enter Data for Normal Address$")
    public void userEnterDataNormalAddressEditPrimaryAddressPage() throws Exception {
        primaryAddress.userEnterDataNormalAddressEditPrimaryAddressPageUI();
    }

    @QAFTestStep
    @And("^Validate Edit Primary Address Second Page Body Normal Address$")
    public void userValidateEditPrimaryAddressSecondPageNormalAddress() throws Exception {
        primaryAddress.userValidateEditPrimaryAddressSecondPageNormalAddressUI();
    }

    @QAFTestStep
    @And("^User Enter Data for Error Page Address$")
    public void userEnterDataEditPrimaryAddressErrorPage() throws Exception {
        primaryAddress.userEnterDataEditPrimaryAddressErrorPageUI();
    }

    @QAFTestStep
    @And("^Validate Edit Primary Address Second Page Error$")
    public void userValidatePrimaryAddressSecondErrorPage() throws Exception {
        primaryAddress.userValidatePrimaryAddressSecondErrorPageUI();
    }

    @QAFTestStep
    @And("^User click on Back button on Error page$")
    public void userClickPrimaryAddressErrorPageBackButton() throws Exception {
        primaryAddress.userClickPrimaryAddressErrorPageBackButtonUI();
    }

    @QAFTestStep
    @And("^User Enter Data to remove Error Page Address$")
    public void userEnterDataToRemoveAddressErrorPage() throws Exception {
        primaryAddress.userEnterDataToRemoveAddressErrorPageUI();
    }

    @QAFTestStep
    @And("^User Click Update button on Second Page$")
    public void userClickUpdateButtonOnSecondPage() throws Exception {
        primaryAddress.userClickUpdateButtonOnSecondPageUI();
    }

    @QAFTestStep
    @And("^Validate Edit Primary Address Confirmation Page Header$")
    public void userValidatePrimaryAddressHeaderOnConfirmationPage() throws Exception {
        primaryAddress.userValidatePrimaryAddressHeaderOnConfirmationPageUI();
    }

    @QAFTestStep
    @And("^Validate Edit Primary Address Confirmation Page Footer$")
    public void userValidatePrimaryAddressFooterOnConfirmationPage() throws Exception {
        primaryAddress.userValidatePrimaryAddressFooterOnConfirmationPageUI();
    }

    @QAFTestStep
    @And("^User Click Okay Button Confirmation Page$")
    public void userClickOkayButtonOnConfirmationPage() throws Exception {
        primaryAddress.userClickOkayButtonOnConfirmationPageUI();
    }

}

package com.quantum.steps.ui.addAuthorizedCardUser;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import org.openqa.selenium.WebElement;

public class AddAuthorizedCardSteps extends PageObject_Base {

    @QAFTestStep
    @And("^User Select Credit Card Account$")
    public void userClickOnDesiredAccount() throws Exception {
        addAuthorizedCardUser.clickOnCreditCardAccount();
    }

    @QAFTestStep
    @And("^User Click on Add Authorized Card User$")
    public void userClickOnAddAuthorizedCardUser() throws Exception {
        addAuthorizedCardUser.clickAndVerifyAddAuthorizedUser();
    }

    @QAFTestStep
    @And("^Verify Add Authorized Card User Initial View$")
    public void verifyAddAuthorizedCardUserInitialView() throws Exception {
        addAuthorizedCardUser.verifyAddAuthorizedUser();
    }

    @QAFTestStep
    @And("^User is in AddAuthorizedCardUser Page$")
    public void userIsInAddAuthorizedCardUserPage() throws Exception {
        addAuthorizedCardUser.verifyUserIsInAddAuthorizedUserPage();
    }

    @QAFTestStep
    @And("^User Click on Continue Button AddAuthorizedUser Page$")
    public void userClickOnContinueButtonAddAuthorizedUserPage() throws Exception {
        addAuthorizedCardUser.clickContinueButtonAddAuthorizedUserPage();
    }

    @QAFTestStep
    @And("^User Click on Edit Button AddAuthorizedUser Request Page$")
    public void userClickOnEditButtonAddAuthorizedUserRequestPage() throws Exception {
        addAuthorizedCardUser.clickOnEditButtonAddAuthorizedUserRequestPage();
    }

    @QAFTestStep
    @And("^Validate Inline Errors for UI fields$")
    public void validateInlineErrorsForUIFields() throws Exception {
        addAuthorizedCardUser.validateInlineErrorsForUIFieldsAddAuthorizedUser();
    }

    @QAFTestStep
    @And("^Enter User Personal Data$")
    public void enterAndValidateUserPersonalData() throws Exception {
        addAuthorizedCardUser.enterAndValidateUserPersonalDataUIFields();
    }

    @QAFTestStep
    @And("^Enter User Address Information$")
    public void enterAndValidateUserAddressInfo() throws Exception {
        addAuthorizedCardUser.enterAndValidateUserAddressInfoUIFields();
    }

    @QAFTestStep
    @And("^Enter User Occupation Details$")
    public void enterAndValidateUserOccupationDetails() throws Exception {
        addAuthorizedCardUser.enterAndValidateUserOccupationDetailsUIFields();
    }

    @QAFTestStep
    @And("^Click and Verify Terms and Conditions$")
    public void clickAndValidateTermsAndConditions() throws Exception {
        addAuthorizedCardUser.clickAndValidateTermsAndConditionsPage();
    }

    @QAFTestStep
    @And("^Click Same Address and verify Different address is wiped out$")
    public void clickAndValidateWippedOutDifferentAddress() throws Exception {
        addAuthorizedCardUser.clickAndValidateWipedOutDifferentAddressUIFields();
    }

    @QAFTestStep
    @And("^Click on Add Authorized User Continue Button$")
    public void clickAddAuthorizeUserContinueButton() throws Exception {
        addAuthorizedCardUser.clickAddAuthorizeUserContinueButtonUI();
    }

    @QAFTestStep
    @And("^Click on AddAuthorize User Cancel Button$")
    public void clickAddAuthorizeUserCancelButton() throws Exception {
        addAuthorizedCardUser.clickAddAuthorizeUserCancelButtonUI();
    }

    @QAFTestStep
    @And("^Validate AddAuthorizeUser Request Page for Different Address$")
    public void validateAddAuthorizeUserRequestPage() throws Exception {
        addAuthorizedCardUser.validateAddAuthorizeUserRequestPageUI(false);
    }

    @QAFTestStep
    @And("^Validate same values in initial page are present$")
    public void clickEditAndValidateInitialPage() throws Exception {
        addAuthorizedCardUser.validateInitialPageValuesUI();
    }

    @QAFTestStep
    @And("^Validate Job Title for eligible categories$")
    public void validateJobTitleForEligibleCategoriesInitialPage() throws Exception {
        addAuthorizedCardUser.validateJobTitleForEligibleCategoriesInitialPageUI();
    }

    @QAFTestStep
    @And("^Click on AddAuthorize User Confirm Button$")
    public void clickOnConfirmButtonRequestPage() throws Exception {
        addAuthorizedCardUser.clickOnConfirmButtonRequestPageUI();
    }

    @QAFTestStep
    @And("^Validate AddAuthorizeUser Confirmation Page for Different Address$")
    public void validateAddAuthorizedUserConfirmationPage() throws Exception {
        addAuthorizedCardUser.validateAddAuthorizedUserConfirmationPageUI(false);
    }

    @QAFTestStep
    @And("^User Click On Got It Button in Authorized User Confirmation Page$")
    public void clickOnAuthorizedUserGotItBtnConfirmationPage() throws Exception {
        addAuthorizedCardUser.clickOnAuthorizedUserGotItBtnConfirmationPageUI();
    }

    @QAFTestStep
    @And("^User Verify and Click On Add Authorized User Link$")
    public void userVerifyAndClickOnAddAuthorizedUserLink() throws Exception {
        addAuthorizedCardUser.userVerifyAndClickOnAddAuthorizedUserLinkUI();
    }

    @QAFTestStep
    @And("^Validate Add Authorized User Request Page for Same Address$")
    public void validateAddAuthorizedUserRequestPageSameAddress() throws Exception {
        addAuthorizedCardUser.validateAddAuthorizeUserRequestPageUI(true);
    }

    @QAFTestStep
    @And("^Validate Add Authorized User Confirmation Page for Same Address$")
    public void validateAddAuthorizedUserConfirmationPageSameAddress() throws Exception {
        addAuthorizedCardUser.validateAddAuthorizedUserConfirmationPageUI(true);
    }

    @QAFTestStep
    @And("^Click on Cancel Button Add Authorized user page$")
    public void clickOnAuthorizedUserCancelBtnInitialPage() throws Exception {
        addAuthorizedCardUser.clickOnAuthorizedUserCancelBtnInitialPageUI();
    }

    @QAFTestStep
    @And("^Validate Banner and click Stay button$")
    public void validateBannerAndClickStayButtonInitialPage() throws Exception {
        addAuthorizedCardUser.validateBannerAndClickStayButtonInitialPageUI();
    }

    @QAFTestStep
    @And("^User Click on Leave Button$")
    public void userClickOnLeaveButtonInitialPage() throws Exception {
        addAuthorizedCardUser.userClickOnLeaveButtonInitialPageUI();
    }

    @QAFTestStep
    @And("^User Click on Different Address Radio Button$")
    public void clickOnRadioButtonDifferentAddress() throws Exception {
        addAuthorizedCardUser.clickOnRadioButtonDifferentAddressUI();
    }

    @QAFTestStep
    @And("^BOS - GetProfileInfo : Get Customer Address from Profile$")
    public void loadData() throws Exception {
        addAuthorizedCardUser.loadDataAuthorizedUser();
    }

}

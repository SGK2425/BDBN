package com.quantum.steps.ui.salesOffers.paplp;
import com.qmetry.qaf.automation.step.QAFTestStep;
import com.qmetry.qaf.automation.testng.dataprovider.QAFDataProvider;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.Then;

public class PAPLPApplicationFormSteps extends PageObject_Base {
    @QAFTestStep
    @Then("^PAPLP - User clicks the Accept Now button$")
    public void clickPAPLPBannerAcceptNowButton() throws Exception {
        paplpApplicationForm.clickPAPLPBannerAcceptNowButton();
    }
    @QAFTestStep
    @Then("^PAPLP - User clicks on Continue button on Landing Page$")
    public void clickOnContinueButtonOnLandingPage() throws Exception {
        paplpApplicationForm.clickOnContinueButtonOnLandingPage();
    }
    @QAFTestStep
    @Then("^PAPLP - User clicks on Checkbox on T/C Page$")
    public void clickOnCheckboxOnTCPage() throws Exception {
        paplpApplicationForm.clickOnCheckboxOnTCPage();
    }
    @QAFTestStep
    @Then("^PAPLP - User clicks on Continue button on T/C Page$")
    public void clickOnContinueButtonOnTCPage() throws Exception {
        paplpApplicationForm.clickOnContinueButtonOnTCPage();
    }
    @QAFTestStep
    @Then("^PAPLP - User clicks on DatePicker in Address Section$")
    public void clickOnDatePickerInAddressSection() throws Exception {
        paplpApplicationForm.clickOnAddressDatePicker();
    }
    @QAFTestStep
    @Then("^PAPLP - User clicks on Work Phone Number$")
    public void clickOnWorkPhoneNumber() throws Exception {
        paplpApplicationForm.clickOnWorkPhoneNumber();
    }
    @QAFTestStep
    @Then("^PAPLP - User clicks on Loan Purpose Dropdown$")
    public void clickOnLoanPurposeDropdown() throws Exception {
        paplpApplicationForm.clickOnLoanPurposeDropdown();
    }
    @QAFTestStep
    @Then("^PAPLP - User selects No for Insurance$")
    public void selectNoRadioButton() throws Exception {
        paplpApplicationForm.selectNoRadioButton();
    }
    @QAFTestStep
    @Then("^PAPLP - User clicks on Submit button$")
    public void clickOnSubmitButton() throws Exception {
        paplpApplicationForm.clickSubmitButton();
    }
    @QAFTestStep
    @Then("^PAPLP - User verifies if submission is successful$")
    public void verifyConfirmationScreen() throws Exception {
        paplpApplicationForm.verifyConfirmationScreen();
    }
}

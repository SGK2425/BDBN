package com.quantum.steps.ui.emt.autoDeposit.form;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class AutoDepositFormSteps extends PageObject_Base {

    /**
     * Select Yes to Exit AD Registration form and verify screen
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select 'Yes Exit' and verify Customer in Manage Auto Deposit list")
    public void selectYesAndVerifyADRegistrationFlow() throws Exception {
        autoDepositForm.selectYesAndVerifyADRegistrationFlow();
    }

    /**
     * Select No to Stay in AD Registration form and verify screen
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select 'No Stay' and verify Customer in Auto Deposit Registration form")
    public void selectNoAndVerifyADRegistrationFlow() throws Exception {
        autoDepositForm.selectNoAndVerifyADRegistrationFlow();
    }

    /**
     * Select X to close AD Registration form
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select X to Close Autodeposit Registration Form")
    public void selectXToCloseADRegistrationForm() throws Exception {
        Logger.logAction("Selecting X to close AD Registration form");
        autoDepositForm.selectXToCloseADRegistrationForm();
    }

    /**
     * Click Cancel to close AD Registration form
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Click Cancel to Close Autodeposit Registration Form")
    public void selectCancelToCloseADRegistrationForm() throws Exception {
        Logger.logAction("Selecting Cancel to close AD Registration form");
        autoDepositForm.clickCancelToCloseADRegistrationForm();
    }

    /**
     * Click Leave Button on Banner Close AD Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Click Leave Button on Banner Close AD Form")
    public void clickOnLeaveButtonOnBanner() throws Exception {
        Logger.logAction("Click on Leave on Banner to close AD Registration form");
        autoDepositForm.clickOnLeaveBanner();
    }

    /**
     * Check Retail Customer name string exists
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Legal name for Retail customer")
    public void verifyRetailCustomerNameExists() throws Exception {
        Logger.logAction("Verifying Retail customer Legal name is shown on Autodeposit Registration form");
        autoDepositForm.verifyRetailCustomerNameExists();
    }

    /**
     * Check Small Business Customer name string exists with '(' and ')' for the Trade Name
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Legal and Trade name for Small Business customer")
    public void verifySmallBusinessCustomerNameExists() throws Exception {
        Logger.logAction("Verifying Small Business customer Legal name is shown on Autodeposit Registration form");
        autoDepositForm.verifySmallBusinessCustomerNameExists();
    }

    /**
     * Verify contents of Auto Deposit Registration form
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Autodeposit Registration form")
    public void verifyAutoDepositRegistrationForm() throws Exception {
        Logger.logAction("Verifying the content of AutoDeposit Registration form");
        autoDepositForm.verifyAutoDepositRegistrationForm();
    }

    /**
     * Verify Email is Pre Populated in AD Registration form
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Email is Pre-Populated in Registration form")
    public void verifyEmailPrePopulated() throws Exception {
        Logger.logAction("Verifying Email is pre-populated in AutoDeposit Registration form and its format");
        autoDepositForm.verifyEmailPrePopulated();
    }

    /**
     * Verify email on Autodeposit registration form
     *
     * @param email email address to be verified
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify email \"(.+)\" on Autodeposit Registration Form")
    public void verifyEmailOnAutoDepositRegistrationForm(String email) throws Exception {
        Logger.logAction(String.format("Verify email '%s' on Autodeposit Registration Form", email));
        autoDepositForm.verifyEmailOnAutoDepositRegistrationForm(email);
    }

    /**
     * Verify email not entered error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Empty Email Error state on AD Registration form")
    public void verifyEmailNotEnteredError() throws Exception {
        Logger.logAction("Verify Email Not Entered error");
        autoDepositForm.verifyEmailNotEnteredError();
    }

    /**
     * Verify account not selected error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Account not selected Error state on AD Registration form")
    public void verifyAccountNotSelectedError() throws Exception {
        Logger.logAction("Verify Account Not Selected error");
        autoDepositForm.verifyAccountNotSelectedError();
    }

    /**
     * Verify errors on AD Registration form
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Error states on AD Registration form")
    public void verifyADRegistrationFormErrors() throws Exception {
        Logger.logAction("Invoking error states for AD registration form and verifying error messages");
        autoDepositForm.verifyADRegistrationFormErrors();
    }

    /**
     * Verify duplicate auto deposit email error on AD Registration form
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify duplicate auto deposit email error on AD Registration form")
    public void verifyDuplicateADEmailOnRegistrationForm() throws Exception {
        Logger.logAction("Verify duplicate auto deposit email error on AD Registration form");
        autoDepositForm.verifyDuplicateEmailEnteredError();
    }

    /**
     * Select email on Autodeposit registration form
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Select email on Autodeposit Registration Form")
    public void selectEmailOnADRegistrationForm() throws Exception {
        Logger.logAction("Select email on Autodeposit Registration Form");
        autoDepositForm.selectEmailOnADRegistrationForm();
    }

    /**
     * Click Register button
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select 'Register' button to Submit AD Registration form")
    public void selectRegister() throws Exception {
        Logger.logAction("Selecting AD Register button");
        autoDepositForm.selectRegister();
    }

    /**
     * Cancel email editing from Autodeposit registration form
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Cancel email editing and navigate back to Autodeposit Registration Form")
    public void cancelEditEmail() throws Exception {
        Logger.logAction("Cancel email editing from Autodeposit Registration Form");
        autoDepositForm.cancelEditEmail();
    }

    /**
     * Done email editing on Autodeposit registration form
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Select 'Done' on Edit Email Form")
    public void selectDoneOnEditEmail() throws Exception {
        Logger.logAction("Done email editing on Autodeposit Registration Form");
        autoDepositForm.selectDoneOnEditEmail();
    }

    /**
     * Edit email to {new email address} on Autodeposit registration form
     *
     * @param email
     * @throws Exception
     */
    @QAFTestStep
    @When("Edit email to \"(.+)\" on Edit Email Screen")
    public void enterEmailToEdit(String email) throws Exception {
        Logger.logAction(String.format("Edit email to %s on Autodeposit Registration Form", email));
        autoDepositForm.enterEmailToEdit(email);
    }

    /**
     * Enter email to {new email address} on Autodeposit registration form
     *
     * @param email
     * @throws Exception
     */
    @QAFTestStep
    @When("Enter email to \"(.+)\" on Autodeposit registration form")
    public void enterEmailToADForm(String email) throws Exception {
        Logger.logAction(String.format("Enter email to '%s' on Autodeposit registration form", email));
        autoDepositForm.enterEmail(email);
    }

    /**
     * Clear email on Autodeposit registration form
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Clear email on Autodeposit Registration Form")
    public void clearEmailInEditForm() throws Exception {
        Logger.logAction("Clear email on Autodeposit Registration Form");
        autoDepositForm.clearEmailInEditForm();
    }

    /**
     * Verify empty error on email editing screen of Autodeposit registration form
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Verify empty email error on email editing of Autodeposit Registration Form")
    public void verifyEmptyErrorOnEmailEditForm() throws Exception {
        Logger.logAction("Verify empty email error on email editing of Autodeposit Registration Form");
        autoDepositForm.verifyEmptyErrorOnEmailEditForm();
    }

    /**
     * Verify error of incorrect email format on email editing screen of Autodeposit registration form
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Verify incorrect email error on email editing of Autodeposit Registration Form")
    public void verifyIncorrectErrorOnEmailEditForm() throws Exception {
        Logger.logAction("Verify incorrect email error on email editing of Autodeposit Registration Form");
        autoDepositForm.verifyIncorrectErrorOnEmailEditForm();
    }

    /**
     * Verify error on registered email on email editing screen on Autodeposit registration form
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Verify registered email error on email editing of Autodeposit Registration Form")
    public void verifyRegisteredErrorOnEmailEditForm() throws Exception {
        Logger.logAction("Verify registered email error on email editing of Autodeposit Registration Form");
        autoDepositForm.verifyRegisteredErrorOnEmailEditForm();
    }

    /**
     * Wait For AutoDeposit Form to Load
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Wait For AutoDeposit Form to Load")
    public void waitForAutoDepositFormToLoad() throws Exception {
        Logger.logAction("Wait For AutoDeposit Form to Load");
        autoDepositForm.waitForAutoDepositRegistrationForm();
    }

    /**
     * Select "(.+)" index Account on AD form
     * @param index - index of th
     * @throws Exception
     */
    @QAFTestStep
    @When("Select \"(.+)\" index Account on AD form")
    public void selectAccountOnADForm(String index) throws Exception {
        autoDepositForm.selectAccountOnADForm(Integer.parseInt(index));
    }

    /**
     * Verify content of Edit Auto Deposit form
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify content of Edit Auto Deposit form")
    public void verifyContentOfEditADForm() throws Exception {
        Logger.logAction("Verify content of Edit Auto Deposit form");
        autoDepositForm.verifyEditADForm();
    }

    /**
     * Select "(.+)" index Account on Edit AD form
     * @param index - index of th
     * @throws Exception
     */
    @QAFTestStep
    @When("Select \"(.+)\" index Account on Edit AD form")
    public void selectAccountOnEditADForm(String index) throws Exception {
        autoDepositForm.selectAccountOnEditADForm(Integer.parseInt(index));
    }

    /**
     * Click Update button
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Click 'Update' button to Submit Edit AD Registration form")
    public void clickUpdateOnEditADForm() throws Exception {
        Logger.logAction("Click Edit AD update button");
        autoDepositForm.clickUpdate();
    }

    /**
     * Enter a duplicate Email ID on AD Registration form
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Enter a duplicate Email ID on AD Registration form")
    public void enterDuplicateEmailOnADForm() throws Exception {
        Logger.logAction("Enter a duplicate Email ID on AD Registration form");
        autoDepositForm.enterDuplicateEmailOnADForm();
    }


}

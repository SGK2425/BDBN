package com.quantum.steps.ui.manageCard.creditCardActivation.form;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.When;

public class CreditCardActivationFormSteps extends PageObject_Base {
    /**
     * Verify Content of Activate Your New card takeover
     * throws Exception
     */
    @QAFTestStep
    @When("^Credit Card Activation - Verify Activate Your New Card takeover content$")
    public void verifyActivateYourNewCardTakeOver() throws Exception {
        creditCardActivationForm.verifyActivateYourNewCardTakeOver();
    }

    /**
     * Click on cancel button on the Activate Your New card takeover
     * throws Exception
     */
    @QAFTestStep
    @When("^Credit Card Activation - User clicks on cancel button on Activate Your New Card takeover$")
    public void clickOnCancelBtnOnActivateYourNewCardTakeOver() throws Exception {
        creditCardActivationForm.clickOnCancelActivateYourNewCardTakeOver();
    }

    /**
     * Click on submit button on the Activate Your New card takeover
     * throws Exception
     */
    @QAFTestStep
    @When("^Credit Card Activation - User clicks on submit button on Activate Your New Card takeover$")
    public void clickOnSubmitBtnOnActivateYourNewCardTakeOver() throws Exception {
        creditCardActivationForm.clickOnSubmitActivateYourNewCardTakeOver();
    }

    /**
     * invalid Values check on Enter Date Field
     * throws Exception
     */
    @QAFTestStep
    @When("^Credit Card Activation - Invalid values check on Date field$")
    public void invalidValueCheckOnDateField() throws Exception {
        creditCardActivationForm.invalidValueCheckOnDateField();
    }

    /**
     * invalid Values check on Enter Cvv Field
     * throws Exception
     */
    @QAFTestStep
    @When("^Credit Card Activation - Invalid values check on CVV field$")
    public void invalidValueCheckOnCvvField() throws Exception {
        creditCardActivationForm.invalidValueCheckOnCvvField();
    }
}

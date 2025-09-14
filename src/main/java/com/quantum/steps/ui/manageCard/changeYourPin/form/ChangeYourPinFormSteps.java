package com.quantum.steps.ui.manageCard.changeYourPin.form;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.When;

public class ChangeYourPinFormSteps extends PageObject_Base {
    /**
     * Verify Change Your PIN TakeOver
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Change Your Pin - Verify Change your PIN TakeOver")
    public void verifyChangeYourPINTakeOver() throws Exception {
        changeYourPinFormInterface.verifyChangeYourPINTakeOver();
    }
    /**
     * Enter Valid Value on Enter your new PIN
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Change Your Pin - Enter a valid value on Enter your new PIN")
    public void enterAValidValueOnEnterYourNewPIN() throws Exception {
        changeYourPinFormInterface.enterAValidValueOnEnterYourNewPIN();
    }
    /**
     * Enter Valid Value on Re-Enter your new PIN
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Change Your Pin - Enter a valid value on Re-Enter your new PIN")
    public void enterAValidValueOnReEnterYourNewPIN() throws Exception {
        changeYourPinFormInterface.enterAValidValueOnReEnterYourNewPIN();
    }
    /**
     * Invalid Values check on Enter your new PIN
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Change Your Pin - Invalid values check on Enter your new PIN")
    public void invalidValueCheckOnEnterYourNewPIN() throws Exception {
        changeYourPinFormInterface.enterABlankValueOnEnterYourNewPIN();
        changeYourPinFormInterface.invalidValueOnEnterYourNewPIN();
        changeYourPinFormInterface.invalidNumbersOnEnterYourNewPIN();
    }
    /**
     * Enter InValid Values on Re-Enter your new PIN
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Change Your Pin - Enter invalid values on Re-Enter your new PIN")
    public void enterInValidValuesOnReEnterYourNewPIN() throws Exception {
        changeYourPinFormInterface.enterABlankValueOnReEnterYourNewPIN();
        changeYourPinFormInterface.enterAInvalidValueOnReEnterYourNewPIN();
    }
    /**
     * Verify the PIN Match Container
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Change Your Pin - Verify the PIN match container")
    public void verifyThePINMatchContainer() throws Exception {
        changeYourPinFormInterface.verifyPINMatchContainer();
    }
    /**
     * Click on Change PIN Button
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Change Your Pin - Click on Change PIN Button")
    public void clickOnChangePINButton() throws Exception {
        changeYourPinFormInterface.clickOnChangePINPrimaryButton();
    }
    /**
     * Click on 'Back to ManageCard' Button
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Change Your Pin - Click on 'Back to ManageCard' Button")
    public void clickOnBackToManageCardButton() throws Exception {
        changeYourPinFormInterface.clickOnChangePINPrimaryButton();
    }
    /**
     * Click on Cancel Change Your PIN TakeOver
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Change Your Pin - Click on Close Button on Change your PIN TakeOver")
    public void clickOnCloseButtonChangeYourPINTakeOver() throws Exception {
        changeYourPinFormInterface.clickOnCloseChangeYourPINTakeOver();
        changeYourPinFormInterface.clickOnChangePINLeaveButtonOnTakeOver();
    }
}

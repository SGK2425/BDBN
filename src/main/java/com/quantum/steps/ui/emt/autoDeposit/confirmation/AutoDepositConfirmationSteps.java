package com.quantum.steps.ui.emt.autoDeposit.confirmation;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.Then;

/**
 * Created by roland.castelino on 2018-04-16
 */
public class AutoDepositConfirmationSteps extends PageObject_Base {

    /**
     * Verify the AD Registration Confirmation screen components
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Auto Deposit Registration Confirmation screen")
    public void verifyConfirmationScreen() throws Exception {
        Logger.logAction("Verify Auto Deposit Confirmation screen contents");
        autoDepositConfirmation.verifyConfirmationScreen();
    }

    /**
     * Select the 'Got It!' button to dismiss AutoDeposit confirmation screen
     * @throws Exception
     */
    @QAFTestStep
    @Then("Dismiss Auto Deposit Confirmation screen and Wait for Auto Deposit List")
    public void selectGotItButton() throws Exception {
        Logger.logAction("Select Got It button to dismiss AutoDeposit confirmation screen");
        autoDepositConfirmation.selectGotItButton();
    }

    /**
     * Select Register on Form and Verify Confirmation screen with Email and Account values
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select 'Register' and Verify Email & Account details on Confirmation screen")
    public void registerAndVerifyEmailAndAccountOnConfirmation() throws Exception {
        Logger.logAction("Registering for Auto Deposit and Verifying Email / Account details on Confirmation screen");
        autoDepositConfirmation.registerAndVerifyEmailAndAccountOnConfirmation();
    }

    /**
     * Verify AutoDeposit confirmation Banner
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify AutoDeposit confirmation Banner")
    public void verifyAutoDepositConfirmationBanner() throws Exception {
        Logger.logAction("Verify AutoDeposit confirmation Banner");
        autoDepositConfirmation.verifyAutoDepositConfirmationBanner();
    }
}

/**
 * @Author - Created by Rama Reddy on 4th Sep, 2019
 * * This class is used to verify Send Money Confirmation screen, all elements expected on the screen
 * * And Selecting Send another transaction or All Done button to navigate back to EMT landing screen
 */
package com.quantum.steps.ui.emt.sendMoney.confirmation;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.Then;

public class SendMoneyConfirmationSteps extends PageObject_Base {

    /**
     * Verify Send money Success screen is displayed
     * @throws Exception
     */
    @QAFTestStep
    @Then("Send Money Confirmation screen is displayed")
    public void verifySendMoneyConfirmationScreenDisplayed() throws Exception {
        Logger.logAction("Verify Send Money Confirmation/Success screen is displayed");
        //Feature will come back next sprint
//        experienceDialog.closeExperienceDialog();
        sendMoneyConfirmation.waitForConfirmationScreenToLoad();
    }

    /**
     * Select Send another button on Confirmation screen
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select 'Send Another' in Send Money Confirmation screen")
    public void selectSendAnother() throws Exception {
        Logger.logComment("Select Send another button from Confirmation screen");
        sendMoneyConfirmation.selectSendAnother();
    }

    /**
     * Select All done button on Confirmation screen
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select 'All Done' in Send Money Confirmation screen")
    public void selectAllDone() throws Exception {
        Logger.logComment("Select All Done button from Confirmation screen");
        sendMoneyConfirmation.selectAllDone();
        experienceDialog.closeExperienceDialog();
    }

    /**
     * Verify all details displayed on Send Money Confirmation screen are as expected
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify details displayed on Send Money confirmation screen are as expected")
    public void verifySendMoneySuccessScreenDetails() throws Exception {
        Logger.logAction("Verify Send Money Confirmation/Success details displayed are correct");
        sendMoneyConfirmation.verifySendMoneySuccessScreenDetails();
        // Create EMT Transaction Object for Money transfer
        sendMoneyConfirmation.addToTransactionObject();
    }

    @QAFTestStep
    @Then("Send a Money Transfer via API")
    public void chsApiSendMoney() throws Exception {
        Logger.logStep("Send Money Transfer via API");
        sendMoneyConfirmation.chsSendMoney();
    }
}

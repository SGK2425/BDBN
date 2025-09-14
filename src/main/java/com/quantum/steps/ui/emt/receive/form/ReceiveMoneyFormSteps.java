package com.quantum.steps.ui.emt.receive.form;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.locale.LocaleMobile;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.Then;

public class ReceiveMoneyFormSteps extends PageObject_Base {


    @QAFTestStep
    @Then("Send a Money Transfer via API and use token to Navigate to Receive Money Form")
    public void apiSendMoneyAndNavigateToReceiveMoneyForm() throws Exception {
        Logger.logStep("Send Money Transfer via API and Navigate to Receive Money Form");
        String token = receiveForm.getReceiveToken();
        receiveForm.navigateToReceiveForm(token);
    }

    @QAFTestStep
    @Then("BOS: Get Details for the money received request for the token")
    public void bosInitReceiveAPIGetDetailsForToken() throws Exception {
        Logger.logStep("Get Money Received Details for the token");
        receiveForm.bosInitReceiveEMTV02ForSessionToken();
    }

    @QAFTestStep
    @Then("Verify Receive Money form and Inline Errors")
    public void verifyReceiveMoneyForm() throws Exception {
        Logger.logStep("Verify Receive Money form with Inline errors");
        receiveForm.verifyReceiveMoneyForm();
    }

    @QAFTestStep
    @Then("Enter details in Receive Money form and Proceed to Review")
    public void fillReceiveMoneyFormAndProceed() throws Exception {
        Logger.logStep("Enter details in Receive Money form and Proceed to Review");
        receiveForm.fillReceiveMoneyFormAndProceed();
    }

    @QAFTestStep
    @Then("Use an Invalid token to Navigate to Receive Money Form")
    public void invalidTokenNavigateToReceiveMoneyForm() throws Exception {
        Logger.logStep("Use an Invalid token to Navigate to Receive Money Form");
        receiveForm.navigateToReceiveForm(AutomationData.invalidETransferToken);
    }

    /**
     * Verify 'Sent Money is being received to by the same bank card that sent it' Error Landing page
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify 'Sent Money is being received to by the same bank card that sent it' Error Landing page")
    public void verifySentMoneyReceivedBySameCardLandingPage() throws Exception {
        Logger.logAction("Verify 'Sent Money is being received to by the same bank card that sent it' Error Landing page");
        receiveForm.verifyReceiveSameCardError();
    }

    /**
     * Verify 'Invalid Receive Token' Error Landing page
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify 'Invalid Receive Token' Error Landing page")
    public void verifyInvalidReceiveTokenLandingPage() throws Exception {
        Logger.logAction("Verify 'Invalid Receive Token' Error Landing page");
        receiveForm.verifyInvalidReceiveTokenError();
    }
}

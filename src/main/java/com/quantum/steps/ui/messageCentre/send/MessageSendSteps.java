package com.quantum.steps.ui.messageCentre.send;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.When;

public class MessageSendSteps extends PageObject_Base {

    /**
     * Send Message Form has Opened in Message Centre
     * @throws Exception
     */
    @QAFTestStep
    @When("^Send Message Form has Opened in Message Centre$")
    public void verifyMessageCentreSendMessageFormOpened() throws Exception {
        Logger.logStep("Send Message Form has Opened in Message Centre");
        messageSend.verifySendMessageFormOpened();
    }

    /**
     * Verify Components on Message Centre HUB
     * @throws Exception
     */
    @QAFTestStep
    @When("^Verify Components on Send Message Form$")
    public void verifyComponentsSendMessageForm() throws Exception {
        Logger.logStep("Verify Components on Send Message Form");
        messageSend.verifyComponents();
    }

    /**
     * User Enters Valid Data to Send Message Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Enters Valid Data to Send Message Form$")
    public void userEntersValidDataToSendMessageForm() throws Exception {
        Logger.logStep(String.format("User Enters Valid Data to Send Message Form"));
        messageSend.userEntersValidDataToForm();
    }

    /**
     * User Enters Malicious Data to Send Message Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Enters Malicious Data to Send Message Form$")
    public void userEntersMaliciousDataToSendMessageForm() throws Exception {
        Logger.logStep(String.format("User Enters Malicious Data to Send Message Form"));
        messageSend.userEntersMaliciousDataToForm();
    }

    /**
     * User Click on Send Message Form Primary Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Send Message Form Primary Button$")
    public void clickOnSendMessageFormPrimaryButton() throws Exception {
        Logger.logStep(String.format("User Click on Send Message Form Primary Button"));
        messageSend.clickOnPrimaryButton();
    }

    /**
     * User Click on Send Message Form Exit Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Send Message Form Exit Button$")
    public void clickOnSendMessageFormExitButton() throws Exception {
        Logger.logStep(String.format("User Click on Send Message Form Exit Button"));
        messageSend.clickOnExitButton();
    }

    /**
     * User Click on Send Message Form Confirm Cancellation Leave Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Send Message Form Confirm Cancellation Leave Button$")
    public void clickOnSendMessageFormConfirmCancellationLeaveButton() throws Exception {
        Logger.logStep(String.format("User Click on Send Message Form Confirm Cancellation Leave Button"));
        messageSend.clickOnLeaveButton();
    }

    /**
     * User Click on Send Message Form Confirm Cancellation Stay Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Send Message Form Confirm Cancellation Stay Button$")
    public void clickOnSendMessageFormConfirmCancellationStayButton() throws Exception {
        Logger.logStep(String.format("User Click on Send Message Form Confirm Cancellation Stay Button"));
        messageSend.clickOnStayButton();
    }

    /**
     * Verify Send Message Form Confirm Cancellation Components
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Send Message Form Confirm Cancellation Components$")
    public void verifySendMessageFormConfirmCancellationComponents() throws Exception {
        Logger.logStep(String.format("Verify Send Message Form Confirm Cancellation Components"));
        messageSend.verifyConfirmCancellationComponents();
    }

    /**
     * Verify Send Message Form Required Field Validation in Message Centre
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Send Message Form Required Field Validation in Message Centre$")
    public void verifySendMessageFormRequiredFieldValidation() throws Exception {
        Logger.logStep(String.format("Verify Send Message Form Required Field Validation in Message Centre"));
        messageSend.verifyRequiredFieldValidation();
    }

    /**
     * Verify Send Message Form Format Field Validation in Message Centre
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Send Message Form Format Field Validation in Message Centre$")
    public void verifySendMessageFormFormatFieldValidation() throws Exception {
        Logger.logStep("Verify Send Message Form Format Field Validation in Message Centre");
        messageSend.verifyFormatFieldValidation();
    }

    /**
     * Verify Send Message Error Screen on Send Message Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Send Message Error Screen on Send Message Form$")
    public void verifySendMessageErrorScreenOnSendMessageForm() throws Exception {
        Logger.logStep(String.format("Verify Send Message Error Screen on Send Message Form"));
        messageSend.verifySendMessageErrorScreen();
    }

    /**
     * User Click on Back to Message Centre Link
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Back to Message Centre Link$")
    public void clickOnBackToMessageCentreLink() throws Exception {
        Logger.logStep(String.format("User Click on Back to Message Centre Link"));
        messageSend.clickOnBackToMessageCentre();
    }
}
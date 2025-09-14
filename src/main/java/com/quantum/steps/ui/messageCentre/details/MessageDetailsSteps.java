package com.quantum.steps.ui.messageCentre.details;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.When;

public class MessageDetailsSteps extends PageObject_Base {

    /**
     * Verify Message Details has Opened in Message Centre
     * @throws Exception
     */
    @QAFTestStep
    @When("^Verify Message Details has Opened in Message Centre$")
    public void verifyMessageDetailsOpenedInMessageCentre() throws Exception {
        Logger.logStep("Verify Components on Message Details");
        messageDetails.verifyMessageDetailsOpened();
    }

    /**
     * Verify Components on Message Centre HUB
     * @throws Exception
     */
    @QAFTestStep
    @When("^Verify Components on Message Details$")
    public void verifyComponentsOnMessageDetails() throws Exception {
        Logger.logStep("Verify Components on Message Details");
        messageDetails.verifyComponents();
    }

    /**
     * Verify Components on Message Details By Reference Number
     * @throws Exception
     */
    @QAFTestStep
    @When("^Verify Components on Message Details By Reference Number$")
    public void verifyComponentsOnMessageDetailsByReferenceNumber() throws Exception {
        Logger.logStep("Verify Components on Message Details By Reference Number");
        messageDetails.verifyComponentsByReferenceNumber();
    }

    /**
     * User Click on Delete Link on Message Details in Message Centre
     * @throws Exception
     */
    @QAFTestStep
    @When("^User Click on Delete Link on Message Details in Message Centre$")
    public void userClickOnDeleteLinkOnMessageDetails() throws Exception {
        Logger.logStep("User Click on Delete Link on Message Details in Message Centre");
        messageDetails.userClickOnDeleteLink();
    }

    /**
     * Verify Confirm Delete Message on Message Details in Message Centre
     * @throws Exception
     */
    @QAFTestStep
    @When("^Verify Confirm Delete Message on Message Details in Message Centre$")
    public void verifyConfirmDeleteMessageOnMessageDetails() throws Exception {
        Logger.logStep("Verify Confirm Delete Message on Message Details in Message Centre");
        messageDetails.verifyConfirmDeleteMessage();
    }

    /**
     * User Click on Confirm Delete Button on Message Details in Message Centre
     * @throws Exception
     */
    @QAFTestStep
    @When("^User Click on Confirm Delete Button on Message Details in Message Centre$")
    public void userClickOnConfirmDeleteButtonOnMessageDetails() throws Exception {
        Logger.logStep("User Click on Confirm Delete Button on Message Details in Message Centre");
        messageDetails.userClickConfirmDeleteLink();
    }

    /**
     * User Click on Back to Message Centre Link on Message Details in Message Centre
     * @throws Exception
     */
    @QAFTestStep
    @When("^User Click on Back to Message Centre Link on Message Details in Message Centre$")
    public void userClickOnBackToMessageCentreLinkOnMessageDetails() throws Exception {
        Logger.logStep("User Click on Back to Message Centre Link on Message Details in Message Centre");
        messageDetails.userClickOnBackToMessageCentreLink();
    }
}
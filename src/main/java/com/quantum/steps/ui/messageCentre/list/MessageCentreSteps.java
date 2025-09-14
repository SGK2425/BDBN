package com.quantum.steps.ui.messageCentre.list;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class MessageCentreSteps extends PageObject_Base {

    /**
     * Message Centre HUB is Opened
     * @throws Exception
     */
    @QAFTestStep
    @Given("^Message Centre HUB is Opened$")
    public void verifyMessageCentreHUBOpened() throws Exception {
        Logger.logStep("Message Centre HUB is Opened");
        messageCentre.VerifyMessageCentreOpened();
    }

    /**
     * Verify Components on Message Centre HUB
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Components on Message Centre HUB$")
    public void verifyComponentsOnMessageCentreHUB() throws Exception {
        Logger.logStep("Verify Components on Message Centre HUB");
        messageCentre.verifyComponents();
    }

    /**
     * Verify Inbox Tab Components on Message Centre HUB
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Inbox Tab Components on Message Centre HUB$")
    public void verifyInboxTabComponentsOnMessageCentreHUB() throws Exception {
        Logger.logStep("Verify Components on Message Centre HUB");
        messageCentre.verifyInboxTabComponents();
    }

    /**
     * Verify Notices Tab Components on Message Centre HUB
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Notices Tab Components on Message Centre HUB$")
    public void verifyNoticesTabComponentsOnMessageCentreHUB() throws Exception {
        Logger.logStep("Verify Notices Tab Components on Message Centre HUB");
        messageCentre.verifyNoticesTabComponents();
    }

    /**
     * Verify Submitted Items Tab Components on Message Centre HUB
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Submitted Items Tab Components on Message Centre HUB$")
    public void verifySubmittedItemsTabComponentsOnMessageCentreHUB() throws Exception {
        Logger.logStep("Verify Submitted Items Tab Components on Message Centre HUB");
        messageCentre.verifySubmittedItemsTabComponents();
    }

    /**
     * User Click on Send Message Button on Message Centre HUB
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Send Message Button on Message Centre HUB$")
    public void userClickSendMessageOnMessageCentreHUB() throws Exception {
        Logger.logStep("User Click on Send Message Button on Message Centre HUB");
        messageCentre.clickSendMessage();
    }

    /**
     * User Click on Inbox Tab on Message Centre HUB
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Inbox Tab on Message Centre HUB$")
    public void userClickInboxTabOnMessageCentreHUB() throws Exception {
        Logger.logStep("User Click on Inbox Tab on Message Centre HUB");
        messageCentre.clickInboxTab();
    }

    /**
     * User Click on Notices Tab on Message Centre HUB
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Notices Tab on Message Centre HUB$")
    public void userClickNoticesTabOnMessageCentreHUB() throws Exception {
        Logger.logStep("User Click on Notices Tab on Message Centre HUB");
        messageCentre.clickNoticesTab();
    }

    /**
     * User Click on Submitted Items Tab on Message Centre HUB
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Submitted Items Tab on Message Centre HUB$")
    public void userClickSubmittedItemsTabOnMessageCentreHUB() throws Exception {
        Logger.logStep("User Click on Submitted Items Tab on Message Centre HUB");
        messageCentre.clickSubmittedItemsTab();
    }

    /**
     * Verify Sent Message Reference Number on Message Centre HUB
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Sent Message Reference Number on Message Centre HUB$")
    public void verifySentMessageReferenceNumberOnMessageCentreHUB() throws Exception {
        Logger.logStep("Verify Sent Message Reference Number on Message Centre HUB");
        messageCentre.verifySentMessageReferenceNumber();
    }

    /**
     * Verify Message With Reference Number Exists in List on Message Centre HUB
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Message With Reference Number Exists in List on Message Centre HUB$")
    public void verifyMessageWithReferenceNumberExistsInListOnMessageCentreHUB() throws Exception {
        Logger.logStep("Verify Message With Reference Number Exists in List on Message Centre HUB");
        messageCentre.verifyMessageWithReferenceNumberExists();
    }

    /**
     * User Click Message With Reference Number on Submitted Items Tab on Message Centre HUB
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click Message With Reference Number on Submitted Items Tab on Message Centre HUB$")
    public void userClickMessageWithReferenceNumberOnSubmittedItemsTabOnMessageCentreHUB() throws Exception {
        Logger.logStep("Verify Message With Reference Number Exists in List on Message Centre HUB");
        messageCentre.userClickMessageWithReferenceNumberOnSubmittedItemsTab();
    }

    /**
     * Verify Message With Reference Number Do Not Exist in List on Message Centre HUB
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Message With Reference Number Do Not Exist in List on Message Centre HUB$")
    public void verifyMessageWithReferenceNumberDoNotExistInListOnMessageCentreHUB() throws Exception {
        Logger.logStep("Verify Message With Reference Number Do Not Exist in List on Message Centre HUB");
        messageCentre.verifyMessageWithReferenceNumberDoNotExist();
    }

    /**
     * Initialize Message Centre HUB Data
     * @throws Exception
     */
    @QAFTestStep
    @And("^Initialize Message Centre HUB Data$")
    public void initializeMessageCentreHUBData() throws Exception {
        Logger.logStep("Initialize Message Centre HUB Data");
        messageCentre.initializeData();
    }

    /**
     * User Click on Delete Link By Reference Number Under Inbox Tab on Message Centre HUB
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Delete Link By Reference Number Under Inbox Tab on Message Centre HUB$")
    public void userClickDeleteLinkByRefNoUnderInboxOnMessageCentreHUB() throws Exception {
        Logger.logStep("User Click on Delete Link By Reference Number Under Inbox Tab on Message Centre HUB");
        messageCentre.userClickDeleteLinkByRefNoUnderInbox();
    }

    /**
     * Verify Confirm Delete Message By Reference Number Under Inbox Tab on Message Centre HUB
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Confirm Delete Message By Reference Number Under Inbox Tab on Message Centre HUB$")
    public void verifyConfirmDeleteMessageByReferenceNumberUnderInboxTabOnMessageCentreHUB() throws Exception {
        Logger.logStep("Verify Confirm Delete Message By Reference Number Under Inbox Tab on Message Centre HUB");
        messageCentre.verifyConfirmDeleteMessageByReferenceNumber();
    }

    /**
     * User Click on Confirm Delete Button By Reference Number Under Inbox Tab on Message Centre HUB
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Confirm Delete Button By Reference Number Under Inbox Tab on Message Centre HUB$")
    public void userClickConfirmDeleteLinkByRefNoUnderInboxOnMessageCentreHUB() throws Exception {
        Logger.logStep("User Click on Confirm Delete Button By Reference Number Under Inbox Tab on Message Centre HUB");
        messageCentre.userClickConfirmDeleteLinkByRefNoUnderInbox();
    }

    /**
     * User Click on Subject Link By Reference Number Under Inbox Tab on Message Centre HUB
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Subject Link By Reference Number Under Inbox Tab on Message Centre HUB$")
    public void userClickSubjectLinkByRefNoUnderInboxOnMessageCentreHUB() throws Exception {
        Logger.logStep("User Click on Subject Link By Reference Number Under Inbox Tab on Message Centre HUB");
        messageCentre.userClickSubjectLinkByRefNoUnderInbox();
    }

    /**
     * Verify User Delete First Message Under Inbox Tab on Message Centre HUB
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify User Delete First Message Under Inbox Tab on Message Centre HUB$")
    public void verifyUserDeleteFirstMessageUnderInboxTabOnMessageCentreHUB() throws Exception {
        Logger.logStep("Verify User Delete First Message Under Inbox Tab on Message Centre HUB");
        messageCentre.verifyUserDeleteFirstMessage();
    }

    /**
     * Verify User Delete First Message By Navigating to Message Details on Message Centre HUB
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify User Delete First Message By Navigating to Message Details on Message Centre HUB$")
    public void verifyUserDeleteFirstMessageByNavigatingToMessageDetailsOnMessageCentreHUB() throws Exception {
        Logger.logStep("Verify User Delete First Message By Navigating to Message Details on Message Centre HUB");
        messageCentre.verifyUserDeleteFirstMessageByNavigatingToMessageDetails();
    }

    /**
     * Verify First Message Details Under Inbox Tab on Message Centre HUB
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify First Message Details Under Inbox Tab on Message Centre HUB$")
    public void verifyFirstMessageDetailsUnderInboxTabOnMessageCentreHUB() throws Exception {
        Logger.logStep("Verify First Message Details Under Inbox Tab on Message Centre HUB");
        messageCentre.verifyFirstMessageDetailsUnderInboxTab();
    }

    /**
     * Verify First Message Details Under Notices Tab on Message Centre HUB
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify First Message Details Under Notices Tab on Message Centre HUB$")
    public void verifyFirstMessageDetailsUnderNoticesTabOnMessageCentreHUB() throws Exception {
        Logger.logStep("Verify First Message Details Under Notices Tab on Message Centre HUB");
        messageCentre.verifyFirstMessageDetailsUnderNoticesTab();
    }

    /**
     * Verify First Message Details Under Submitted Items Tab on Message Centre HUB
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify First Message Details Under Submitted Items Tab on Message Centre HUB$")
    public void verifyFirstMessageDetailsUnderSubmittedItemsTabOnMessageCentreHUB() throws Exception {
        Logger.logStep("Verify First Message Details Under Submitted Items Tab on Message Centre HUB");
        messageCentre.verifyFirstMessageDetailsUnderSubmittedItemsTab();
    }
}
package com.quantum.interfaces;

public interface MessageCentreInterface {

    /**
     * Verify Message Centre has Opened
     * @throws Exception
     */
    void VerifyMessageCentreOpened() throws Exception;

    /**
     * Verify Components
     * @throws Exception
     */
    void verifyComponents() throws Exception;

    /**
     * Verify Inbox Tab Components
     * @throws Exception
     */
    void verifyInboxTabComponents() throws Exception;

    /**
     * Verify Notices Tab Components
     * @throws Exception
     */
    void verifyNoticesTabComponents() throws Exception;

    /**
     * Verify Submitted Items Tab Components
     * @throws Exception
     */
    void verifySubmittedItemsTabComponents() throws Exception;

    /**
     * Click Send Message
     * @throws Exception
     */
    void clickSendMessage() throws Exception;

    /**
     * Click Inbox Tab
     * @throws Exception
     */
    void clickInboxTab() throws Exception;

    /**
     * Click Notices Tab
     * @throws Exception
     */
    void clickNoticesTab() throws Exception;

    /**
     * Click Submitted Items Tab
     * @throws Exception
     */
    void clickSubmittedItemsTab() throws Exception;

    /**
     * Verify Sent Message Reference Number
     * @throws Exception
     */
    void verifySentMessageReferenceNumber() throws Exception;

    /**
     * Verify Message With Reference Number Exists in List
     * @throws Exception
     */
    void verifyMessageWithReferenceNumberExists() throws Exception;

    /**
     * User Click Message With Reference Number on Submitted Items Tab
     * @throws Exception
     */
    void userClickMessageWithReferenceNumberOnSubmittedItemsTab() throws Exception;

    /**
     * Verify Message With Reference Number Do Not Exist in List on Message Centre HUB
     * @throws Exception
     */
    void verifyMessageWithReferenceNumberDoNotExist() throws Exception;

    /**
     * Initialize Data
     * @throws Exception
     */
    void initializeData() throws Exception;

    /**
     * User Click on Delete Link By Reference Number Under Inbox Tab
     * @throws Exception
     */
    void userClickDeleteLinkByRefNoUnderInbox() throws Exception;

    /**
     * Verify Confirm Delete Message By Reference Number Under Inbox Tab
     * @throws Exception
     */
    void verifyConfirmDeleteMessageByReferenceNumber() throws Exception;

    /**
     * User Click on Confirm Delete Button By Reference Number Under Inbox Tab on Message Centre HUB
     * @throws Exception
     */
    void userClickConfirmDeleteLinkByRefNoUnderInbox() throws Exception;

    /**
     * User Click on Subject Link By Reference Number
     * @throws Exception
     */
    void userClickSubjectLinkByRefNoUnderInbox() throws Exception;

    /**
     * Verify User Delete First Message
     * @throws Exception
     */
    void verifyUserDeleteFirstMessage() throws Exception;

    /**
     * Verify User Delete First Message By Navigating to Message Details
     * @throws Exception
     */
    void verifyUserDeleteFirstMessageByNavigatingToMessageDetails() throws Exception;

    /**
     * Verify First Message Details Under Inbox Tab
     * @throws Exception
     */
    void verifyFirstMessageDetailsUnderInboxTab() throws Exception;

    /**
     * Verify First Message Details Under Notices Tab
     * @throws Exception
     */
    void verifyFirstMessageDetailsUnderNoticesTab() throws Exception;

    /**
     * Verify First Message Details Under Submitted Items Tab
     * @throws Exception
     */
    void verifyFirstMessageDetailsUnderSubmittedItemsTab() throws Exception;

}
package com.quantum.interfaces;

public interface MessageDetailsInterface {

    /**
     * Verify Message Details has Opened
     * @throws Exception
     */
    void verifyMessageDetailsOpened() throws Exception;

    /**
     * Verify Components
     * @throws Exception
     */
    void verifyComponents() throws Exception;

    /**
     * Verify Components By Reference Number
     * @throws Exception
     */
    void verifyComponentsByReferenceNumber() throws Exception;

    /**
     * User Click on Delete Link
     * @throws Exception
     */
    void userClickOnDeleteLink() throws Exception;

    /**
     * Verify Confirm Delete Message on Message Details
     * @throws Exception
     */
    void verifyConfirmDeleteMessage() throws Exception;

    /**
     * User Click on Confirm Delete Button on Message Details
     * @throws Exception
     */
    void userClickConfirmDeleteLink() throws Exception;

    /**
     * User Click on Back to Message Centre Link
     * @throws Exception
     */
    void userClickOnBackToMessageCentreLink() throws Exception;
}
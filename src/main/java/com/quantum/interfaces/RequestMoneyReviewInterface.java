package com.quantum.interfaces;

import com.quantum.steps.ui.globals.freddy.Takeover;

public interface RequestMoneyReviewInterface {

    /**
     * Wait for Review and Confirm screen to load
     *
     * @throws Exception
     */
    void waitForReviewScreenToLoad() throws Exception;

    /**
     * Selects the send request button in Request Money verification screen and verify the data are same as in Request Money Form
     *
     * @throws Exception
     */
    void selectSendRequestButton() throws Exception;

    /**
     * Verify the contents are as per the verification screen copy And Selects the Send Request Button
     *
     * @throws Exception
     */
    void verifyContentAndSelectSendRequestButton() throws Exception;

    /**
     * Verify the contents are as per the verification screen copy And Selects the Send Request Button
     *
     * @throws Exception
     */
    void verifyContent() throws Exception;

    /**
     * Selects the send request button in Request Money verification screen and verify the data are same as in Request Money Form
     *
     * @throws Exception
     */
    void verifyRequestMoneyDetails() throws Exception;

    /**
     * Verify the Contact Card on Review Screen
     *
     * @param takeOver
     * @throws Exception
     */
    void verifyContactCard(Takeover takeOver) throws Exception;
}

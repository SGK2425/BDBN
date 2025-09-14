package com.quantum.interfaces;

public interface HelpCentreInterface {
    /**
     * Click Help centre link
     *
     * @throws Exception
     */
    void clickHelpCentreLink() throws Exception;

    /**
     * verify Help centre title
     *
     * @throws Exception
     */
    void verifyHelpCentreTitle() throws Exception;

    /**
     * verify Get Answers Fast label
     *
     * @throws Exception
     */
    void verifyGetAnswersFastLabel() throws Exception;

    /**
     * verify Online support link
     *
     * @throws Exception
     */
    void verifyOnlineSupportToolLink() throws Exception;

    /**
     * Click online support tool
     *
     * @throws Exception
     */
    void clickOnlineSupportTool() throws Exception;

    /**
     * Verify FAQ Link
     *
     * @throws Exception
     */
    void verifyFrequentlyAskedQuestionsLink() throws Exception;

    /**
     * Click FAQ
     *
     * @throws Exception
     */
    void clickFAQ() throws Exception;

    /**
     * Verify Get in touch label
     *
     * @throws Exception
     */
    void verifyGetInTouchLabel() throws Exception;

    /**
     * Verify Book an Appointment content
     *
     * @throws Exception
     */
    void verifyBookAnAppointmentContent() throws Exception;

    /**
     * Click Book an Appointment
     *
     * @throws Exception
     */
    void clickBookAnAppointment() throws Exception;

    /**
     * Verify ATM and branch locator
     *
     * @throws Exception
     */
    void verifyATMAndBranchLocatorContent() throws Exception;

    /**
     * Click ATM and branch locator
     *
     * @throws Exception
     */
    void clickATMAndBranchLocator() throws Exception;

    /**
     * Verify send us a message
     *
     * @throws Exception
     */
    void verifySendAMessageContent() throws Exception;

    /**
     * Click Send us a message
     *
     * @throws Exception
     */
    void clickSendAMessage() throws Exception;

    /**
     * Verify Give us a call label
     *
     * @throws Exception
     */
    void verifyGiveUsACallLabel() throws Exception;

    /**
     * Verify Online banking content
     *
     * @throws Exception
     */
    void verifyOnlineBankingContent() throws Exception;

    /**
     * Verify General Inquiries button
     *
     * @throws Exception
     */
    void verifyGeneralInquiriesButton() throws Exception;

    /**
     * Verify BMO Master card
     *
     * @throws Exception
     */
    void verifyBMOMasterCardButton() throws Exception;

    /**
     * Verify Investment Advice Button
     *
     * @throws Exception
     */
    void verifyInvestmentAdviceButton() throws Exception;

    /**
     * Verify Navigation for Online support tool
     *
     * @throws Exception
     */
    void verifyNavigationOnlineSupportTool() throws Exception;

    /**
     * Verify Navigation for FAQ
     *
     * @throws Exception
     */
    void verifyNavigationFAQ() throws Exception;

    /**
     * Verify Navigation for Book appointment
     *
     * @throws Exception
     */
    void verifyNavigationBookAppointment() throws Exception;

    /**
     * Verify Navigation for ATM Locator
     *
     * @throws Exception
     */
    void verifyNavigationATMLocator() throws Exception;

    /**
     * Verify Navigation for Send us message
     *
     * @throws Exception
     */
    void verifyNavigationSendMessage() throws Exception;

    /**
     * Search for a question on online banking
     *
     * @param question
     * @throws Exception
     */
    void searchForQuestion(String question) throws Exception;

    /**
     * Verify answer displays
     *
     * @throws Exception
     */
    void verifyAnswerIsDisplayed() throws Exception;

    /**
     * Verify Inline error message when empty question is searched
     *
     * @throws Exception
     */
    void verifyInlineErrorEmptyQuestion() throws Exception;

    /**
     * Verify Search And Support Help Articles And Digitals Demos  accordions
     * @throws Exception
     */
    void verifySearchAndSupportHelpArticlesAndDigitalsDemos() throws Exception;
    /**
     * Verify app version at the bottom of the help centre page
     * @throws Exception
     */
    void verifyAppVersionHelpCentre() throws Exception;
}

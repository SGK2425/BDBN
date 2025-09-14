package com.quantum.interfaces;

public interface HelpCentreBeforeLogInInterface {
    /**
     * Click Help centre link
     *
     * @throws Exception
     */
    void clickHelpCentreLink() throws Exception;

    /**
     * verify Help centre content
     *
     * @throws Exception
     */
    void verifyHelpCentreContent() throws Exception;

    /**
     * verify Frequently Asked Questions Link Title
     *
     * @throws Exception
     */

    void verifyFrequentlyAskedQuestionsLinkTitle() throws Exception;

    /**
     * Click FAQ
     *
     * @throws Exception
     */
    void selectFAQ() throws Exception;

    /**
     * Click Demo
     *
     * @throws Exception
     */
    void selectDemo() throws Exception;

    /**
     * search for  questions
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
     * navigate back to help center modal
     *
     * @throws Exception
     */
    void navigateBackFromFAQ() throws Exception;

    /**
     * Verify  Digitals Demos  shows up
     *
     * @throws Exception
     */
    void verifyDigitalDemos() throws Exception;

}

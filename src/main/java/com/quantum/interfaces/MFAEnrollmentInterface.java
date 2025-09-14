package com.quantum.interfaces;

public interface MFAEnrollmentInterface {
    /**
     *  verify MFA Intro page when enroll with unenrolled card
     * @throws Exception
     */
    void verifyMFAIntroPage() throws Exception;

    /**
     *  click GET STARTED button on Intro page
     * @throws Exception
     */
    void clickGetStarted() throws Exception;

    /**
     *  verify MFA Questions page
     * @throws Exception
     */
    void verifyMFAQuestionsPage() throws Exception;

    /**
     *  click CONTINUE button
     * @throws Exception
     */
    void clickContinue() throws Exception;

    /**
     *  verify Error Message when No question is selected
     * @throws Exception
     */
    void verifyErrorMsgQuestionNotSet() throws Exception;

    /**
     *  verify Error Message when No Answer is set
     * @throws Exception
     */
    void verifyErrorMsgAnswerNotSet() throws Exception;

    /**
     *  select duplicate questions
     * @throws Exception
     */
    void selectDuplicateQuestions() throws Exception;

    /**
     *  verify Error Message when No question is selected
     * @throws Exception
     */
    void verifyErrorMsgDuplicateQuestion() throws Exception;

    /**
     *  enter Special char in Answer field
     * @Params char -> special char
     * field -> (1-3) value to enter in answer fields
     * @throws Exception
     */
    void enterSpecialCharInAnswerFieldX(char ch, int field) throws Exception;

    /**
     *  verify Error Message when Special char is entered
     * @throws Exception
     */
    void verifyErrorMsgSpecialChar() throws Exception;

    /**
     *  enter one char in Answer field
     *  @Params char -> special char
     *    field -> (1-3) value to enter in answer fields
     * @throws Exception
     */
    void enterOneCharInAnswerFieldX(char ch, int field) throws Exception;

    /**
     *  verify Error Message when one char is entered
     * @throws Exception
     */
    void verifyErrorMsgOneChar() throws Exception;

    /**
     *  select Questions and set Answers
     * @throws Exception
     */
    void selectQuestionsAnswers() throws Exception;

    /**
     *  Trust/Untrust device
     * @Params trust true/false
     * @throws Exception
     */
    void trustTheDevice(Boolean trust) throws Exception;

    /**
     *  verify MFA Review page
     * @throws Exception
     */
    void verifyMFAReviewPage() throws Exception;

    /**
     *  verify MFA Review page
     *  @Params trust true/false
     * @throws Exception
     */
    void verifyTrustTheDevice(Boolean trust) throws Exception;

    /**
     *  click EDIT button
     * @throws Exception
     */
    void clickEdit() throws Exception;

    /**
     *  click CONFIRM button
     * @throws Exception
     */
    void clickConfirm() throws Exception;

    /**
     *  verify MFA Confirmation page
     * @throws Exception
     */
    void verifyMFAConfirmationPage() throws Exception;

    /**
     *  click CONTINUE To ONLINE BANKING button
     * @throws Exception
     */
    void clickContinueToOnlineBanking() throws Exception;

    /**
     * Enter Answer by field
     * @param answer
     * @param field
     * @throws Exception
     */
    void enterTextInAnswerFieldX(String answer, int field) throws Exception;

    /**
     * Verify Thirty Chars Are Allowed by field
     *  @param field
     * @throws Exception
     */
    void verifyThirtyCharsAreAllowed(int field) throws Exception;

    /**
     * Click continue button on Binding screen
     * @throws Exception
     */
    void clickContinueButtonOnBinding() throws Exception;
}

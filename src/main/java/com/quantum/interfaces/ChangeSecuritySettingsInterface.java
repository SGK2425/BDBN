package com.quantum.interfaces;

public interface ChangeSecuritySettingsInterface {
    /**
     * Click Change security questions
     *
     * @throws Exception
     */
    void clickChangeSecurityQuestions() throws Exception;

    /**
     * select Duplicate Questions
     *
     * @throws Exception
     */
    void selectDuplicateQuestions() throws Exception;

    /**
     * Select all questions and answers
     *
     * @throws Exception
     */
    void answerAllSecurityQuestions() throws Exception;

    /**
     * Answer question by Answer field
     * @params ques number to answer
     *
     * @throws Exception
     */
    void answerSecurityQuestion(int quesNum) throws Exception;

    /**
     * click Exit button
     *
     * @throws Exception
     */
    void clickExitButton() throws Exception;

    /**
     * click Edit button
     *
     * @throws Exception
     */
    void clickEditButton() throws Exception;

    /**
     * click Primary button
     *
     * @throws Exception
     */
    void clickPrimaryButton() throws Exception;

    /**
     * click Continue button
     *
     * @throws Exception
     */
    void clickOnContinueButton() throws Exception;

    /**
     * click ChangeSecurityQuestion button
     *
     * @throws Exception
     */
    void clickOnChangeSecurityQuestion() throws Exception;

    /**
     * click Verify Change Security Questions page
     *
     * @throws Exception
     */
    void verifyChangeSecurityQuestionsPage() throws Exception;

    /**
     * Verify Unchanged Security Questions
     * @params no of questions expected
     * @throws Exception
     */
    void verifyUnChangedSecurityQuestions(int questionsCount) throws Exception;

    /**
     * Verify Security Questions Confirmation Page
     *
     * @throws Exception
     */
    void verifySecurityQuestionsConfirmationPage() throws Exception;

    /**
     * Verify Review Security Questions Title
     * @throws Exception
     */
    void verifyReviewSecurityQuestionsTitle() throws Exception;

    /**
     * Click Continue button
     * @throws Exception
     */
    void clickContinueButton() throws Exception;
}

package com.quantum.interfaces;

public interface ClickToPayInterface {

    /**
     * Click on Mange card back arrow in "Set up click to Pay" Page
     *
     * @throws Exception
     */
    void clickOnManageCardBackArrowLink() throws Exception;

    /**
     * Back To Previous Page
     *
     * @throws Exception
     */
    void backToPreviousPage() throws Exception;

    /**
     * Check The Title of "Click To Pay" page
     *
     * @throws Exception
     */
    void checkTheTitleC2P() throws Exception;

    /**
     * Check The Image of "Click To Pay" page
     *
     * @throws Exception
     */
    void checkImageSize() throws Exception;

    /**
     * Check The Content of "Click To Pay" page
     *
     * @throws Exception
     */
    void checkTheContentOfBodyOnC2P() throws Exception;

    /**
     * Verify SetUp Btn Displayed
     *
     * @throws Exception
     */
    void verifySetUpBtnDisplayed() throws Exception;

    /**
     * Click SetUpNow And Continue Btn
     *
     * @throws Exception
     */
    void clickSetUpNowAndContinueBtn() throws Exception;

    /**
     * Click SetUpNow Btn
     *
     * @throws Exception
     */
    void clickSetUpNowBtn() throws Exception;

    /**
     * Click on Continue Btn
     * @throws Exception
     */
    void clickContinueBtn() throws Exception;

    /**
     * Verify The Content Of ConfirmationModal Screen
     *
     * @throws Exception
     */
    void verifyTheContentOfConfirmationModalScreen() throws Exception;

    /**
     * Verify Navigate To External Page
     *
     * @throws Exception
     */
    void verifyNavigateToExternalPage() throws Exception;

    /**
     * Verify Cross Btn Functionality on ConfirmationModal Screen
     * @throws Exception
     */
    void verifyCrossBtnFunctionality() throws Exception;

    /**
     * Navigate Back To "Click To Pay" Screen
     *
     * @throws Exception
     */
    void navigateBackToClickToPayScreen() throws Exception;

    /**
     * Verify CLick To Pay Information Page Section2 Header
     *
     * @throws Exception
     */
    void verifyCLickToPayInformationPageSection2Header() throws Exception;

    /**
     * Verify Sub-Headings And Body
     *
     * @throws Exception
     */
    void verifySubHeadingsAndBody() throws Exception;

    /**
     * Scroll Down To FAQ Questions
     *
     * @throws Exception
     */
    void scrollDownToFAQQuestions() throws Exception;

    /**
     * Validate All FAQ Chevrons Are In Collapse State ByDefault
     *
     * @throws Exception
     */
    void validateAllFAQChevronsAreInCollapseStateByDefault() throws Exception;

    /**
     * Verify All The FAQ Questions
     *
     * @throws Exception
     */
    void verifyAllTheFAQQuestion() throws Exception;

    /**
     * Click On The Nth FAQ Chevron And Verify Is Expended And Check Its Answer
     *
     * @throws Exception
     */
    void clickOnTheNthFAQChevronAndVerifyIsExpendedAndCheckItsAnswer( String nthFAQChevrod ) throws Exception;

    /**
     * Validate Footer Of The Click To Pay Page
     *
     * @throws Exception
     */
    void validateFooterOfTheClickToPayPage() throws Exception;

    /**
     * Click On Last FAQ Question
     *
     * @throws Exception
     */
    void clickOnLastFAQQuestion() throws Exception;

    /**
     * Click On The Hyper link in Last FAQ Answer
     *
     * @throws Exception
     */
    void clickOnTheHyperlink() throws Exception;

}

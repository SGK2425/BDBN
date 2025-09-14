package com.quantum.interfaces;


public interface GlobalsInterface {
    /**
     * Method will verify error icon is visible.
     *
     * @throws Exception
     */
    void verifyErrorIcon() throws Exception;

    void verifyErrorHeader() throws Exception;

    void verifyErrorText() throws Exception;

    void verifyErrorCodeText() throws Exception;

    void verifyWarningMessageAndComponents(String warnXpath) throws Exception;

    void clickCloseButtonWarningMessage() throws Exception;

    void clickCTALinkAndVerifyLocation(String linkXpath, String confirmHeader) throws Exception;

    /**
     * Method will click a button that will require a page reload/refresh
     *
     * @throws Exception
     */
    void clickOnButtonToLoadPage() throws Exception;

    /**
     * Method will verify that the Page is Loading by verifying spinner is visible
     *
     * @throws Exception
     */
    void verifyPageLoading() throws Exception;

    /**
     * Method will verify Page Loading Message is visible
     *
     * @throws Exception
     */
    void verifyPageLoadingMessage() throws Exception;

    /**
     * Method will verify Page is no longer loading by verifying spinner and message are no longer visible
     *
     * @throws Exception
     */
    void verifyPageNoLongerLoading() throws Exception;

    /**
     * Method will verify that the page is displayed
     *
     * @throws Exception
     */
    void verifyPageDisplayed() throws Exception;

    /**
     * Method will click a button that would require a form to be submitted
     *
     * @throws Exception
     */
    void clickButtonToSubmitForm() throws Exception;

    /**
     * Method will verify the checkmark is visble on the button once the page has been loaded
     * Method will verify the notification for page loaded page appears
     *
     * @throws Exception
     */
    void verifyTickIsVisibleOnButton() throws Exception;

    /**
     * Method will verify if page is present.
     *
     * @throws Exception
     */
    void waitForPageAfterLoginToLoad() throws Exception;

    /**
     * Method will verify the title of stepper
     *
     * @throws Exception
     */
    void verifyStepperTitle(String stepperTitle) throws Exception;

    /**
     * Method will verify stepper step in the format. Example -> Step 2 of 4
     *
     * @throws Exception
     */
    void verifyStepperStepOfTotalSteps(String currentStep, String totalSteps) throws Exception;

    /**
     * Method will verify current stepper step
     *
     * @throws Exception
     */
    void verifyCurrentStepperStep(String currentStep) throws Exception;

    /**
     * Method will scroll in Web
     *
     * @throws Exception
     */
    void scrollInWebPage() throws Exception;


    /**
     * Method will verify pre-sign in header components.
     *
     * @throws Exception
     */
    void verifyHeaderComponents() throws Exception;

    /**
     * Method will verify pre-sign in header logo.
     *
     * @throws Exception
     */
    void verifyBMOLogo() throws Exception;

    /**
     * Method will verify pre-sign in language toggle and captions load in EN/FR language.
     *
     * @throws Exception
     */
    void toggleSystemLanguage() throws Exception;

    /**
     * Method will perform click based on "link text"
     *
     * @throws Exception
     */
    void clickLinkByLinkText(String linkText) throws Exception;


    /**
     * Method will verify whether user has navigated to expected page
     *
     * @throws Exception
     */
    void verifyHelpCentreLinkNavigationPostSignIn() throws Exception;

    /**
     * Method will click on modal
     *
     * @throws Exception
     */
    void selectModal() throws Exception;

    /**
     * Method will check modal is open
     *
     * @throws Exception
     */
    void verifyModalIsOpen() throws Exception;

    /**
     * Method will close modal from CloseBtn
     *
     * @throws Exception
     */
    void userSelectModalCloseBtn() throws Exception;

    /**
     * Method will check modal is closed
     *
     * @throws Exception
     */
    void verifyModalIsClosed() throws Exception;

    /**
     * Method will click outside modal
     *
     * @throws Exception
     */
    void clickOutsideModal() throws Exception;

    /**
     * Check if ErrorPage is Displayed
     */
    void verifyErrorPageIsDisplayed();

    /**
     * Check if ErrorPage Title is Displayed
     */
    void verifyErrorPageTitleIsDisplayed();

    /**
     * Check if ErrorPage Body is Displayed
     */
    void verifyErrorPageBodyIsDisplayed();

    /**
     * Check if ErrorPage Button is Displayed
     */
    void verifyErrorPageButtonIsDisplayed();

    /**
     * Select ErrorPage Button
     */
    void selectErrorPageButton();

    /**
     * Verify previous Page Menu
     */
    void verifyPreviousPageMenu();

    /**
     * Verify modal title and body
     */
    void verifyTitleAndBodyForModal() throws Exception;

    /**
     * Verify accordion features
     */
    void checkAccordion() throws Exception;

    /**
     * Verify acct drop down list
     */
    void checkAcctDropDownList() throws Exception;

    /**
     * Validate if a table is empty - default
     *
     * @throws Exception
     */
    void validateEmptyDefaultTable() throws Exception;

    /**
     * Navigate to Message Centre
     *
     * @throws Exception
     */
    void navigateToMessageCentre() throws Exception;

    /**
     * Click on Profile Icon
     *
     * @throws Exception
     */
    void clickOnProfileIcon() throws Exception;
    /**
     * Click on Profile Icon and Navigate to Profile and Settings
     * @throws Exception
     */
    void clickOnProfileHeaderAndNavigateToProfileAndSettings() throws Exception;

    /**
     * Validate Account Transfer Ineligible account Landing Page
     *
     * @throws Exception
     */
    void validateAccountTransferInEligibleErrorPage() throws Exception;

    /**
     * Validate E-Transfer Ineligible account Landing Page
     *
     * @throws Exception
     */
    void validateETransferInEligibleErrorPage() throws Exception;

    /**
     * Validate BillPayment Ineligible account Landing Page
     *
     * @throws Exception
     */
    void validateBillPaymentInEligibleErrorPage() throws Exception;

    /**
     * Click on Back to Accounts link
     * @throws Exception
     */
    void clickBackToAccountsLink() throws Exception;

    /**
     * Check if Table List or Table component is on screen
     * @return true if Table List. false if Table
     * @throws Exception
     */
    boolean isTableList() throws Exception;

}
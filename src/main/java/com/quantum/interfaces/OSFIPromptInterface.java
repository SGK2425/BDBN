package com.quantum.interfaces;

public interface OSFIPromptInterface {
    /**
     * Check the Content of OSFI Prompt
     * @throws Exception
     */
    void checkTheContentOfOSFIPrompt() throws Exception;
    /**
     * Check if the error banners are displayed or not
     * @throws Exception
     */
    void checkIfErrorBannersAreDisplayed() throws Exception;
    /**
     * Check whether the OSFI Prompt is Standard or Access Restrict
     * @throws Exception
     */
    void checkTheTypeOfOSFIPrompt() throws Exception;
    /**
     * Click on Edit Button of the OSFI Prompt
     * @throws Exception
     */
    void clickOnEditOfOSFIPrompt() throws Exception;
    /**
     * Check the content of 5.2 OSFI Address Prompt
     * @throws Exception
     */
    void verifyTheContentOfAddressPrompt() throws Exception;
    /**
     * Click on Yes it's Right Button on 5.2 Prompt
     * @throws Exception
     */
    void clickOnYesItsRightBtnOnAddressPrompt() throws Exception;
    /**
     * Click on No it's Not Button on 5.2 Prompt
     * @throws Exception
     */
    void clickOnNoItsNotBtnOnAddressPrompt() throws Exception;
    /**
     * Check the Content on Yes it's Right Screen of 5.2 Prompt
     * @throws Exception
     */
    void verifyTheContentOnYesItsRightScreenOfAddressPrompt() throws Exception;
    /**
     * Click on Back Button on Yes it's Right screen of 5.2 Prompt
     * @throws Exception
     */
    void clickOnBackBtnOnYesItsRightScreen() throws Exception;
    /**
     * Check the Content on No it's Not Screen of 5.2 Prompt
     * @throws Exception
     */
    void verifyTheContentOnNoItsNotScreenOfAddressPrompt() throws Exception;

    /**
     * Click on "Add Physical Address" button on Yes It's Right screen of 5.2 prompt
     * @throws Exception
     */
    void clickOnAddPhysicalAddressBtnOnAddressPrompt() throws Exception;
    /**
     * Yes it's Right Screen of 5.2 Prompt click on UpdateInfo Button
     * @throws Exception
     */
    void clickOnUpdateInfoButton() throws Exception;

    /**
     * Click on Confirm Button of the OSFI Prompt
     * @throws Exception
     */
    void clickOnConfirmOfOSFIPrompt() throws Exception;

    /**
     /**
     * Dismiss OSFI prompt if not used for OSFI test
     */
    void dismissOSFIPromptData() throws Exception;

    /**
     * Click on Remindme Later button on Incorrect Address Page(No It's Not) of 5.2 prompt
     */
    void clickOnRemindMeLaterIncorrectAddressOnAddressPrompt() throws Exception;

    /**
     * Click on Go to accounts link on 1.4 takeover error page
     */
    void clickOnGoToAccountsPageOnProfilePromptFullError() throws Exception;

    /**
     * Click on Go to accounts link on 5.2 modal error
     */
    void clickOnGoToAccountsPageOnAddressPromptError() throws Exception;

    /**
     * Check if OSFI prompt is displayed
     */
    boolean isOSFIPromptExist() throws Exception;
}

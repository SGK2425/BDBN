package com.quantum.interfaces;

import java.util.List;

public interface LinkBankAccountsToDebitCardInterface {


    /**
     * User click on Link Account to debit card and validate this card
     *
     * @throws Exception
     */
    void userClickOnLinkAccountsToDebitCard() throws Exception;

    /**
     * verify Link Accounts to Debit card Page Header
     *
     * @throws Exception
     */
    void verifyLinkBankAccountsToDebitCardPageHeader() throws Exception;

    /**
     * verify Link accounts to Debit card page Body
     *
     * @throws Exception
     */
    void verifyLinkBankAccountsToDebitCardPageBody() throws Exception;

    /**
     * get Link accounts to Debit card list
     *
     * @throws Exception
     */
    List<String> getToBeLinkAccountsListed() throws Exception;

    /**
     * get Already Linked accounts to Debit card list
     *
     * @return
     * @throws Exception
     */
    List<String> getAlreadyLinkedAccountsList() throws Exception;

    /**
     * verify extended page after checkBoxes are revealed
     *
     * @throws Exception
     */
    void verifyLinkBankAccountsToDebitCardExtendedPageBody() throws Exception;

    /**
     * Setup data for Link Bank accounts
     *
     * @throws Exception
     */
    void setupDataForLinkAccountsToDebitCard() throws Exception;

    /**
     * Click On cancel Button On Link Accounts to Debit Card
     *
     * @throws Exception
     */
    void userClickOnCancelButtonOnLinkYourAccountsToDebitCardInitialPage() throws Exception;

    /**
     * verify Overlay Banner in Link Accounts to Debit Card
     *
     * @throws Exception
     */
    void verifyOverlayBanner() throws Exception;

    /**
     * click Continue button in Link Accounts to Debit Card
     *
     * @throws Exception
     */
    void clickContinueButton() throws Exception;

    /**
     * Verify Inline Errors on Bottom Page
     *
     * @throws Exception
     */
    void verifyBottomPageInlineError() throws Exception;

    /**
     * Verify Inline Errors on Page
     *
     * @throws Exception
     */
    void verifyPageInlineError() throws Exception;

    /**
     * Enter data in Debit Card page 1
     *
     * @throws Exception
     */
    void userEnterValidDataLinkYourAccountsToDebitCard() throws Exception;

    /**
     * verify Link Accounts to Debit card Page2 Header
     *
     * @throws Exception
     */
    void verifyLinkAccountsToDebitCardSecondPageHeader() throws Exception;

    /**
     * click on Edit Button
     *
     * @throws Exception
     */
    void clickEditButton() throws Exception;

    /**
     * validate Data Entered before
     *
     * @throws Exception
     */
    void validateDataEnteredBefore() throws Exception;

    /**
     * validate Second Page Body
     *
     * @throws Exception
     */
    void validateSecondPageBody() throws Exception;

    /**
     * click Cancel button on second page
     *
     * @throws Exception
     */
    void clickCancelPage2Btn() throws Exception;

    /**
     * overlay Banner Page 2
     *
     * @throws Exception
     */
    void overlayBannerPage2() throws Exception;

    /**
     * click Update button in Second Page
     *
     * @throws Exception
     */
    void clickUpdateBtnPage2() throws Exception;

    /**
     * verify Confirmation Page
     *
     * @throws Exception
     */
    void verifyConfirmationPage() throws Exception;

    /**
     * verify Confirmation Page Body
     *
     * @throws Exception
     */
    void verifyConfirmationPageBody() throws Exception;

    /**
     * click Okay Confirmation Page Body
     *
     * @throws Exception
     */
    void clickOkayConfirmationPageBody() throws Exception;
}

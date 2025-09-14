package com.quantum.interfaces;

public interface WUTransferHistoryInterface {
    /**
     * Verify the user is on Western Union Money Transfer - History Tab
     * @throws Exception
     */
    void verifyUserIsOnWUTransferHistoryPage() throws Exception;

    /**
     * Click on Filter button on Western Union Money Transfer - History Tab
     * @throws Exception
     */
    void clickOnFilterButtonOnWUTransferHistoryPage() throws Exception;

    /**
     * Verify the filter modal displayed on Western Union Money Transfer - History Tab
     * @throws Exception
     */
    void validateFilterModalOnWUTransferHistoryPage() throws Exception;

    /**
     * Select Filter based on the status passed on Western Union Money Transfer History Filter Modal
     * @param status
     * @throws Exception
     */
    void selectFilterStatusWUTransferHistory(String status) throws Exception;

    /**
     * Click Outside the filter modal on Western Union Money Transfer - History Tab
     * @throws Exception
     */
    void clickOutsideModalOnWUTransferHistoryPage() throws Exception;

    /**
     * Click Close button on filter modal of Western Union Money Transfer - History Tab
     * @throws Exception
     */
    void clickCloseBtnOnWUTransferHistoryPage() throws Exception;

    /**
     * Verify the Filter modal is displayed on Western Union Money Transfer - History Tab
     * @throws Exception
     */
    void verifyFilterModalDisplayedWUTransferHistoryPage() throws Exception;

    /**
     * Verify the default state is displayed when Reset button is clicked
     * @throws Exception
     */
    void verifyResetButtonWUTransferHistory() throws  Exception;

    /**
     * Verify the content of the Money Transfer History for Empty State
     * @throws Exception
     */
    void verifyTheEmptyMoneyTransferHistoryPage() throws Exception;

    /**
     * Verify the columns on Western Union Money Transfer - History Tab
     * @throws Exception
     */
    void verifyWuColumnsTransferHistoryTable() throws Exception;

    /**
     * Verify the filter results on Western Union Money Transfer - History Tab
     * @throws Exception
     */
    void verifyWUFilterResults() throws Exception;

    /**
     * Verify the Apply Button on Western Union Money Transfer - History Tab
     * @throws Exception
     */
    void verifyApplyButtonWUTransferHistory() throws  Exception;

    /**
     * Verify the Date sorting on Western Union Money Transfer - History Tab
     * @throws Exception
     */
    void verifyWUDateColumnSorting() throws Exception;

    /**
     * Verify the Recipient sorting on Western Union Money Transfer - History Tab
     * @throws Exception
     */
    void verifyWURecipientColumnSorting() throws Exception;

    /**
     * Verify the Confirmation number sorting on Western Union Money Transfer - History Tab
     * @throws Exception
     */
    void verifyWUConfirmationNumberColumnSorting() throws Exception;

    /**
     * Verify the Status sorting on Western Union Money Transfer - History Tab
     * @throws Exception
     */
    void verifyWUStatusColumnSorting() throws Exception;

    /**
     * Verify the Amount sorting on Western Union Money Transfer - History Tab
     * @throws Exception
     */
    void verifyWUAmountColumnSorting() throws Exception;

    /**
     * Click on a payee from the WU History list
     * @throws Exception
     */
    void clickAPayeeOnWUHistoryList() throws Exception;

    /**
     * Click on Cancel Transfer CTA on Money Transfer Details page
     * @throws Exception
     */
    void clickCancelTransferCTAOnDetails() throws Exception;

    /**
     * Validate Cancel Transfer details page
     * @throws Exception
     */
    void validateCancelTransfer() throws Exception;

    /**
     * Verify the details on Money Transfer Details page
     * @throws Exception
     */
    void verifyMoneyTransferDetailsPage() throws Exception;

    /**
     * Search and verify the details for the WU Transaction placed.
     * @throws Exception
     */
    void searchAndVerifyDetailsOnWUMoneySent() throws Exception;

    /**
     * User selects an account on Cancel WU form
     * @throws Exception
     */
    void selectAccountInCancelWUForm() throws Exception;

    /**
     * Click Continue button on Cancel Money Transfer Step 1
     * @throws Exception
     */
    void clickContinueBtnCancelMoneyTransferStep1() throws Exception;

    /**
     * Validate the details on Cancel your money transfer Step 2
     * @throws Exception
     */
    void validateCancelTransferDetailsStep2() throws Exception;

    /**
     * Validate the details on Cancel your money transfer Step 3
     * @throws Exception
     */
    void validateCancelTransferSuccess() throws Exception;

    /**
     * Click on Continue button of Cancel Money Transfer Step 2
     * @throws Exception
     */
    void clickContinueOnCancelMoneyTransferStep2() throws Exception;

    /**
     * Click on Terms and Conditions Step 2
     * @throws Exception
     */
    void clickCancelTermsAndConditionsStep2() throws Exception;

    /**
     * Click on Edit Recipient Button
     * @throws Exception
     */
    void clickEditRecipientCTA() throws Exception;

    /**
     * Validate Change Recipient Name Modal
     * @throws Exception
     */
    void validateChangeRecipientNameModal() throws Exception;

    /**
     * Enter Recipient's First Name on the Change Recipient Modal
     * @param fName
     * @throws Exception
     */
    void enterRecipientFirstNameOnChangeRecipientModal(String fName) throws Exception;

    /**
     * Enter Recipient's Last Name on the Change Recipient Modal
     * @param lName
     * @throws Exception
     */
    void enterRecipientLastNameOnChangeRecipientModal(String lName) throws Exception;

    /**
     * Click on Terms and Conditions On Change Recipient Modal
     * @throws Exception
     */
    void clickTermsAndConditionsOnChangeRecipientModal() throws Exception;

    /**
     * Click Update Recipient Name button on the Change Recipient Name Modal
     * @throws Exception
     */
    void clickUpdateRecipientNameCTA() throws Exception;

    /**
     * Click Done button on success page of Cancel Money Transfer
     * @throws Exception
     */
    void clickDoneCancelSuccess() throws Exception;

    /**
     * Verify the success message upon recipient name update
     * @throws Exception
     */
    void verifyUpdateRecipientSuccesMsg() throws Exception;

    /**
     * Verify User is on Money Transfer Details page
     * @throws Exception
     */
    void verifyUserIsOnMoneyTransferDetails() throws Exception;

    /**
     * Click on Money Details breadcrumb on Money Transfer Details page
     * @throws Exception
     */
    void clickMoneyDetailsBreadcrumb() throws Exception;

    /**
     * Verify Mandatory First Name Error on Change Recipient Name Modal
     * @throws Exception
     */
    void verifyMandatoryFirstNameErrorBannerAndInline() throws Exception;

    /**
     * Verify Mandatory Last Name Error on Change Recipient Name Modal
     * @throws Exception
     */
    void verifyMandatoryLastNameErrorBannerAndInline() throws Exception;

    /**
     * Verify Special Character First Name Error on Change Recipient Name Modal
     * @throws Exception
     */
    void verifySpecialCharactersLastNameErrorBannerAndInline() throws Exception;

    /**
     * Verify Special Character Last Name Error on Change Recipient Name Modal
     * @throws Exception
     */
    void verifySpecialCharactersFirstNameErrorBannerAndInline() throws Exception;

    /**
     * Verify Mandatory Terms and Conditions checkbox Error on Change Recipient Name Modal
     * @throws Exception
     */
    void verifyMandatoryTermsAndConditionsErrorBannerAndInline() throws Exception;

    /**
     * Clear the existing values on Change Recipient Name modal fields.
     * @throws Exception
     */
    void clearValuesOnChangeRecipientNameModal() throws Exception;

    /**
     * Enter Special Characters to First Name field
     * @throws Exception
     */
    void enterSpecialCharactersToFirstNameChangeRecipient() throws Exception;

    /**
     * Click on Close button of Chnage Recipient Name modal
     * @throws Exception
     */
    void closeChangeRecipientNameModal() throws Exception;

    /**
     * Enter Special Characters to Last Name field
     * @throws Exception
     */
    void enterSpecialCharactersToLastNameChangeRecipient() throws Exception;
}

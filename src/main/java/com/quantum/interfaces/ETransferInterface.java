//Created by Roland Castelino - 9th March 2020
package com.quantum.interfaces;

import org.openqa.selenium.WebElement;

import java.util.List;

public interface ETransferInterface {

    /**
     * Setting EMT type to determine type of EMT
     *
     * @param type - Type of EMT (Send money/Request)
     * @throws Exception
     */
    void setEMTTransactionType(String type) throws Exception;

    /**
     * Get EMT transaction type
     *
     * @return Send money / Request money etc
     * @throws Exception
     */
    String getEMTTransactionType() throws Exception;

    /**
     * To Navigate to Interac E Transfer landing screen via More Menu
     *
     * @throws Exception
     */
    void navigateToETransfer() throws Exception;

    /**
     * Wait for Interac e-Transfer landing screen displayed
     *
     * @throws Exception
     */
    void waitForEMTLandingScreenToLoad() throws Exception;

    /**
     * Wait for EMT screen to load
     *
     * @throws Exception
     */
    void waitForEMTScreenToLoad() throws Exception;

    /**
     * Wait for load EMTTransaction screen load
     *
     * @param emtOption EMTTransaction type
     * @throws Exception
     */
    void waitForEMTScreenToLoad(String emtOption) throws Exception;

    /**
     * Verify e-Transfer option exists
     *
     * @param option - EMT option to verify
     * @return WebElement - WebElement
     * @throws Exception
     */
    WebElement verifyETransferMenuItemExists(String option) throws Exception;

    /**
     * Select EMT option from e-Transfer landing screen
     *
     * @param option - EMT option to select
     * @throws Exception
     */
    void selectEMTTypeMenuOption(String option) throws Exception;

    /**
     * Navigate to Manage Auto Deposit in eTransfer Menu
     *
     * @throws Exception
     */
    void navigateToManageAutoDeposit() throws Exception;

    /**
     * To verify amount in-line Error on EMT form
     *
     * @throws Exception
     */
    void verifyEMTAmountInLineError() throws Exception;

    /**
     * verify account in-line error on EMT Form
     *
     * @throws Exception
     */
    void verifyEMTAccountInLineError() throws Exception;

    /**
     * Verify Security Q&A in-line errors on EMT form
     *
     * @throws Exception
     */
    void verifySecurityQuestionInLineError() throws Exception;

    /**
     * Verify $amount Max limit error on EMT form
     *
     * @throws Exception
     */
    void verifyEMTMaxAmountLimitInlineError() throws Exception;

    /**
     * Check if transaction type was set to Money Request
     *
     * @return true if Money Request
     * @throws Exception
     */
    boolean isMoneyRequest() throws Exception;

    /**
     * Check if transaction type was set to Money Transfer (Send Money)
     *
     * @return true if Money Transfer
     * @throws Exception
     */
    boolean isMoneyTransfer() throws Exception;

    /**
     * Check if transaction type was auto deposit registration
     *
     * @return true if AD registration
     * @throws Exception
     */
    boolean isAutoDepositRegistration() throws Exception;

    /**
     * Check if transaction type was manage contacts
     *
     * @return true if Manage Contacts
     * @throws Exception
     */
    boolean isManageContacts() throws Exception;

    /**
     * Check if transaction type is Review History
     *
     * @return true if Review History
     * @throws Exception
     */
    boolean isEMTReviewHistory() throws Exception;

    /**
     * Check if transaction type is Cancel ETransfer
     *
     * @return true if Cancel ETransfer
     * @throws Exception
     */
    boolean isCancelETransfer() throws Exception;

    /**
     * Check if transaction type is Receive ETransfer
     *
     * @return true if Receive ETransfer
     * @throws Exception
     */
    boolean isReceiveMoney() throws Exception;

    /**
     * Check if transaction type is FulFill ETransfer
     *
     * @return true if FulFill ETransfer
     * @throws Exception
     */
    boolean isFulFillRequest() throws Exception;

    /**
     * Verify All TABS are loaded shown on the ETransfer Landing Page
     *
     * @throws Exception
     */
    void verifyETransfersTabsLoaded() throws Exception;

    /**
     * Click on Send Or Request Money TAB
     *
     * @throws Exception
     */
    void clickOnSendOrRequestMoneyTab() throws Exception;

    /**
     * Click on E-Transfer History TAB
     *
     * @throws Exception
     */
    void clickOnETransferHistoryTab() throws Exception;

    /**
     * Click on Manage Auto Deposit TAB
     *
     * @throws Exception
     */
    void clickOnManageAutoDepositTab() throws Exception;

    /**
     * Verify EMT Recipient card shown on ETransfer Landing Page
     *
     * @throws Exception
     */
    void verifyEMTRecipientCardOnETransfer() throws Exception;

    /**
     * Via BOS API, Verify the Top 3 EMT Transaction History For the given Customer
     * throws Exception
     */
    void verifyEMTHistoryOnLandingPage() throws Exception;

    /**
     * Via BOS API, Get Registered EMAIL ID and verify it on Landing Page
     *
     * @throws Exception
     */
    void verifyETransferEmailAddressOnLandingPage() throws Exception;

    /**
     * Verify the Details on the E-Transfer profile info tile
     * @throws Exception
     */
    void verifyETransferProfileInfoTile() throws Exception;

    /**
     * Verify Add/Search Contact Section on the Landing Page
     *
     * @throws Exception
     */
    void verifyAddSearchAContactOnSendOrRequestMoney() throws Exception;

    /**
     * Via BOS API, Check the AutoDepositRegistration List
     * If none add 3
     *
     * @throws Exception
     */
    void bosCheckAndAddAutoDepositRegistration() throws Exception;

    /**
     * Verify AutoDeposit Setting Tile on Landing Page
     *
     * @throws Exception
     */
    void verifyAutoDepositSettingTileOnLandingPage() throws Exception;

    /**
     * Verify AutoEmail on Landing Page
     *
     * @throws Exception
     */
    void verifyAddEmailOnAutodeposit() throws Exception;

    /**
     * Add AutoDeposit to the current card to Max Limit
     *
     * @throws Exception
     */
    void bosAddMaxAutoDepositRegistration() throws Exception;

    /**
     * Via BOS Delete the newly added Auto Deposit
     *
     * @throws Exception
     */
    void bosDeleteNewAutoDepositRegistration() throws Exception;

    /**
     * Verify Expanded Contact card
     *
     * @throws Exception
     */
    void verifyExpandedContactCard(int index) throws Exception;

    /**
     * Verify Collapsed Contact card
     *
     * @throws Exception
     */
    void verifyCollapsedContactCard(int index) throws Exception;

    /**
     * Enter Contact to Search
     *
     * @throws Exception
     */
    void enterSearchContactChar(String inputTxt) throws Exception;

    /**
     * Verify Predictive Search results
     *
     * @throws Exception
     */
    void verifyContactsPredictiveSearchResults() throws Exception;

    /**
     * Clear Contact to Search Input
     *
     * @throws Exception
     */
    void clearSearchContactInput() throws Exception;

    /**
     * Select Contact on index based on search
     *
     * @param index - index of the searched contact to be selected
     * @throws Exception
     */
    void selectContactsPredictiveSearchResult(int index) throws Exception;

    /**
     * Click on Contact card based on index
     *
     * @param index - index of the contact card to be clicked
     * @throws Exception
     */
    void clickOnContactCard(int index) throws Exception;

    /**
     * Click on a Add Contact Link
     *
     * @throws Exception
     */
    void clickOnAddContactLink() throws Exception;

    /**
     * Verify Add Contact TakeOver
     *
     * @throws Exception
     */
    void verifyAddContactTakeOver() throws Exception;

    /**
     * Enter Contact Name
     *
     * @throws Exception
     */
    void enterContactName(String name) throws Exception;

    /**
     * Enter Email
     *
     * @throws Exception
     */
    void enterEmail(String email) throws Exception;

    /**
     * Reset Contact Data Object
     *
     * @throws Exception
     */
    void resetContactDataObject() throws Exception;

    /**
     * Click on Add Contact Button on TakeOver
     *
     * @throws Exception
     */
    void clickOnAddContactButtonOnTakeOver() throws Exception;

    /**
     * Verify Add Contact Success Modal
     *
     * @throws Exception
     */
    void verifyAddContactSuccessModal() throws Exception;

    /**
     * Click on ALL DONE Button on Modal
     *
     * @throws Exception
     */
    void clickOnAllDoneButtonOnModal() throws Exception;

    /**
     * Verify Newly Added EMT Recipient
     *
     * @throws Exception
     */
    void verifyNewAddedEMTRecipientCardOnETransfer() throws Exception;

    /**
     * Delete Newly Added EMT Recipient
     *
     * @throws Exception
     */
    void bosDeleteNewContact() throws Exception;

    /**
     * Click on EDIT on Your EMT Address
     *
     * @throws Exception
     */
    void clickOnEditYourEMTEmailAddress() throws Exception;

    /**
     * Verify EDIT EMT Address Modal
     *
     * @throws Exception
     */
    void verifyEditEmailAddressModal() throws Exception;

    /**
     * Verify EDIT EMT Address Modal for Small Business Debit Card
     *
     * @throws Exception
     */
    void verifyEditEmailModalSB() throws Exception;

    /**
     * Clear EDIT EMT Address Input
     *
     * @throws Exception
     */
    void clearEditYourEMTEmailAddress() throws Exception;

    /**
     * Enter EDIT EMT Address Input
     *
     * @param email
     * @throws Exception
     */
    void enterEditYourEMTEmailAddress(String email) throws Exception;

    /**
     * Click on Update Email Button
     *
     * @throws Exception
     */
    void clickOnUpdateEmailButton() throws Exception;

    /**
     * Verify Mandatory Error for Email Address
     *
     * @throws Exception
     */
    void verifyMandatoryYourEMTEmailAddressError() throws Exception;

    /**
     * Verify Invalid Email Error for Email Address
     *
     * @throws Exception
     */
    void verifyInvalidYourEMTEmailAddressError() throws Exception;

    /**
     * Get Registered Email Address from Profile
     *
     * @throws Exception
     */
    void getRegisteredEMTEmailAddress() throws Exception;

    /**
     * Set Registered Email Address
     *
     * @param value
     * @throws Exception
     */
    void setEmtEmailAddress(String value);

    /**
     * Get Registered Email Address
     *
     * @throws Exception
     */
    String getEmtEmailAddress();

    /**
     * Click on Request Money Button on the Contact card based on index
     *
     * @param index - index of the contact card to be clicked
     * @throws Exception
     */
    void clickOnRequestMoneyButton(int index) throws Exception;

    /**
     * Click on Send Money Button on the Contact card based on index
     *
     * @param index - index of the contact card to be clicked
     * @throws Exception
     */
    void clickOnSendMoneyButton(int index) throws Exception;

    /**
     * Verify EDIT Contact TakeOver
     *
     * @throws Exception
     */
    void verifyEditContactTakeOver() throws Exception;

    /**
     * Select Language other than Default Language
     *
     * @param existingEmail
     * @throws Exception
     */
    void updateLanguageOtherThanDefault(String existingEmail) throws Exception;

    /**
     * Click on Send Money Button on the Auto Deposit Contact card
     *
     * @throws Exception
     */
    void clickOnSendMoneyOnAutoDepositContactCard() throws Exception;

    /**
     * Click on Add Auto Deposit link on Landing Page
     *
     * @throws Exception
     */
    void clickOnAddAutoDepositEmail() throws Exception;

    /**
     * Verify Pending Auto Deposit created in session on Landing Page
     *
     * @throws Exception
     */
    void verifyPendingADCreatedInSessionOnLandingPage() throws Exception;

    /**
     * Verify Deleted Auto Deposit in session not seen on Landing Page
     *
     * @throws Exception
     */
    void verifyDeletedADInSessionOnLandingPage() throws Exception;

    /**
     * Verify Registered Auto Deposit in session are seen on Landing Page
     *
     * @throws Exception
     */
    void verifyEditedADInSessionOnLandingPage() throws Exception;

    /**
     * Click on Add Email Button in AutoDeposit Settings on Landing Page
     *
     * @throws Exception
     */
    void clickOnAddAutoDepositEmailButtonOnLandingPage() throws Exception;

    /**
     * Verify No Account to Credit Error Banner on Landing Page
     *
     * @throws Exception
     */
    void verifyNoAccountToCreditErrorBanner() throws Exception;

    /**
     * Verify open An Account Page on E Transfers Landing
     *
     * @throws Exception
     */
    void verifyOpenAnAccountStateLandingPage() throws Exception;

    /**
     * Verify Error Messages on E Transfers Landing
     *
     * @throws Exception
     */
    void verifyErrorStateLandingPage(List<String> expectedContentList) throws Exception;

    /**
     * Verify Name field mandatory on Add/Edit Contact
     *
     * @throws Exception
     */
    void verifyMandatoryNameInLineError() throws Exception;

    /**
     * Verify Email field mandatory on Add/Edit Contact
     *
     * @throws Exception
     */
    void verifyMandatoryEmailInLineError() throws Exception;

    /**
     * Verify Special Character Name field inline Error on Add/Edit Contact
     *
     * @throws Exception
     */
    void verifySpecialCharNameInLineError() throws Exception;

    /**
     * Verify Special Character Email field inline Error on Add/Edit Contact
     *
     * @throws Exception
     */
    void verifySpecialCharEmailInLineError() throws Exception;

    /**
     * Enter a Duplicate Name on Add/Edit Contact
     *
     * @throws Exception
     */
    void enterDuplicateContactName() throws Exception;

    /**
     * Enter a Duplicate Email on Add/Edit Contact
     *
     * @throws Exception
     */
    void enterDuplicateEmail() throws Exception;

    /**
     * Verify Duplicate Contact Name banner Error on Add/Edit Contact
     *
     * @throws Exception
     */
    void verifyDuplicateRecipientNameErrorBanner() throws Exception;

    /**
     * Verify Duplicate Contact Email banner Error on Add/Edit Contact
     *
     * @throws Exception
     */
    void verifyDuplicateRecipientEmailErrorBanner() throws Exception;

    /**
     * Clear Contact Name field on Add/Edit Contact
     *
     * @throws Exception
     */
    void clearContactName() throws Exception;

    /**
     * Clear Contact Email field on Add/Edit Contact
     *
     * @throws Exception
     */
    void clearContactEmail() throws Exception;

    /**
     * Search and Open Details of AutoDeposit that will be deleted from API
     *
     * @throws Exception
     */
    void searchAndOpenDetailsOfAutoDepositToBeDeleted() throws Exception;

    /**
     * Click on Send Money Button on the Add Recipient Success Modal
     *
     * @throws Exception
     */
    void clickOnSendMoneyButtonOnModal() throws Exception;

    /**
     * Click on Request Money Button on the Add Recipient Success Modal
     *
     * @throws Exception
     */
    void clickOnRequestMoneyButtonOnModal() throws Exception;

    /**
     * Update Contact Name
     *
     * @throws Exception
     */
    void updateContactName(String existingName,String updatedName) throws Exception;

    /**
     * Update Contact Email
     *
     * @throws Exception
     */
    void updateEmail(String existingEmail,String updatedEmail) throws Exception;

    /**
     * BOS - Delete if existing Automation Auto Deposit Email ID
     *
     * @throws Exception
     */
    void bosDeleteAutoDepositRecipientContact() throws Exception;

    /**
     * BOS - Fetch Details for Automation Auto Deposit Email ID
     *
     * @throws Exception
     */
    void bosFetchAutoDepositDetails() throws Exception;

    /**
     * Verify a newly registered Empty EMT Page
     *
     * @throws Exception
     */
    void verifyEmptyEMTLandingPage() throws Exception;

    /**
     * Verify Inelible Debit account ETransfer Landing page
     *
     */
    void validateEtransferIneligibleDebitActPage() throws Exception;

    /**
     * Verify Inelible Credit account ETransfer Landing page
     *
     */
    void validateEtransferIneligibleCreditActPage() throws Exception;
    /**
     * Verify ShowMoreContacts button if card contains more than 10 contacts
     *
     */
    void clickOnShowMoreContacts() throws Exception;

    /**
     * Verify ShowLessContacts button if card contains more than 10 contacts
     *
     */
    void clickOnShowLessContacts() throws Exception;

    /**
     *  Verify Contacts - Show More / Show Less behavior
     *
     */
    void verifyShowMoreShowLess() throws Exception;

    /**
     *  Verify Content on Interac e-Transfer Landing Page for SB Credit Card Login
     *
     */
    void verifyContentOnETransferLandingPageSBCreditCard() throws Exception;

    /**
     *  Verify Content on Interac e-Transfer Landing Page
     *
     */
    void verifyContentOfETransferLandingPage() throws Exception;

    /**
     * Verify the full page error when user cannot Send or Receive EMT as it has no Debit or Credit privileges.
     * @throws Exception
     */
    void verifySBNoCreditDebitError() throws Exception;

    /**
     * Verify error banner when user cannot Send Money as the user has no Debit privilege
     * @throws Exception
     */
    void verifySBNoAccountToDebitError() throws Exception;
}

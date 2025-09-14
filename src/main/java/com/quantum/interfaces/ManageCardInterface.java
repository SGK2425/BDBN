//Created by Vivek Gupta - 3rd March 2021
package com.quantum.interfaces;

import java.util.Date;

public interface ManageCardInterface {

    /**
     * Scrolling and verifying to the Lock your card Text
     * <p>
     * throws Exception
     */
    void verifyLockYourCardTile() throws Exception;

    /**
     * Wait for Overview Tab to load
     * <p>
     * throws Exception
     */
    void waitForManageCardTabToLoad() throws Exception;

    /**
     * Lock your Card On Manage Card Tab
     * <p>
     * throws Exception
     */
    void lockYourCardFromManageCard() throws Exception;

    /**
     * Unlock your Card On Manage Card Tab
     * <p>
     * throws Exception
     */
    void unLockYourCardFromManageCard() throws Exception;

    /**
     * Verify Stolen Card Banner and Text On Manage Card Tab
     * <p>
     * throws Exception
     */
    void verifyStolenCardBanner() throws Exception;

    /**
     * Verify Missing Card Banner and Text On Manage Card Tab
     * <p>
     * throws Exception
     */
    void verifyMissingCardBanner() throws Exception;

    /**
     * Verify Lock your card Modal Details and click on Lock Your Card
     */
    void verifyLockModalDetails() throws Exception;

    /**
     * Verify Lock your card Banner Header and Text on Tab
     */
    void verifyLockedCardBanner() throws Exception;

    /**
     * Verify UnLock your card Modal Details and click on UnLock Your Card
     */
    void verifyUnLockModalDetails() throws Exception;

    /**
     * Verify Lock your card Banner Header and Text on Tab
     */
    void verifyUnLockedCardBanner() throws Exception;

    /**
     * Verify UnLocked Toggle Status on Tab
     */
    void verifyUnLockedToggleMngCard() throws Exception;

    /**
     * Verify Locked Toggle Status on Tab
     */
    void verifyLockedToggleMngCard() throws Exception;

    /**
     * Verify UnLocked Tile on ManageCard Tab
     */
    void verifyUnLockYourCardTile() throws Exception;

    /**
     * Click on Exit UnLock Modal
     */
    void clickOnExitFromUnlckModal() throws Exception;

    /**
     * Click on Exit Lock Modal
     */
    void clickOnExitFromlckModal() throws Exception;

    /**
     * Click on Lock Your Card Tile Lock Modal
     */
    void clickOnLockYourCardTile() throws Exception;

    /**
     * Click on Un-Lock Your Card Tile Lock Modal
     */
    void clickOnUnLockYourCardTile() throws Exception;


    /**
     * Check "Set up Click to Pay" Modal in Manage Card Tab
     */
    void checkSetUpClickToPayTile() throws Exception;

    /**
     * Click on Set up Click to Pay Modal
     */
    void clickOnSetUpClickToPayTile() throws Exception;

    /**
     * Verify Lost/Stolen Tile on ManageCard Tab
     */
    void verifyLostOrStolenTile() throws Exception;

    /**
     * Verify Damaged Card Tile on ManageCard Tab
     */
    void verifyDamagedCardTile() throws Exception;

    /**
     * Click on UnLock Button on Unlock Modal
     */
    void clickOnUnlockCardButton() throws Exception;

    /**
     * Enter Security Code on Unlock Modal
     */
    void enterSecurityCodeOnUnlockModal(String creditCardCVC) throws Exception;

    /**
     * Verify InLine Error on Unlock Modal
     */
    void verifyInlineErrorMessage() throws Exception;

    /**
     * Verify Unable to UnLock Banner on Tab
     */
    void verifyUnableToUnlockBanner() throws Exception;

    /**
     * Click on Lock Button on lock Modal
     */
    void clickOnLockCardButton() throws Exception;

    /**
     * Click on Lost Or Stolen Tile Lock Modal
     */
    void clickOnLostOrStolenCardTile() throws Exception;

    /**
     * Click on Calendar Button
     */
    void clickOnCalendarButton() throws Exception;

    /**
     * Select the Date (2 days before Current UTC Date) on Calendar Event
     */
    void selectCalendarToMinusTwoTodayDate() throws Exception;

    /**
     * Select the Date (Current UTC Date) on Calendar Event
     */
    void selectTodayDate() throws Exception;

    /**
     * Select Any Passed Date on Calendar Event
     */
    void selectAnyPassedDate(Date sDate) throws Exception;

    /**
     * Click on Lost Card Button on Lost/Stolen Take Over
     */
    void selectLostCardButton() throws Exception;

    /**
     * Click on Stolen Card Button on Lost/Stolen Take Over
     */
    void selectStolenCardButton() throws Exception;

    /**
     * Click on YES PIN Compromised Button on Lost/Stolen Take Over
     */
    void selectPinCompromisedYesButton() throws Exception;

    /**
     * Click on NO PIN Compromised Button on Lost/Stolen Take Over
     */
    void selectPinCompromisedNoButton() throws Exception;

    /**
     * Select a Time on Lost/Stolen Take Over
     */
    void selectTimeDropDown() throws Exception;

    /**
     * Click on Check Details Button on Lost/Stolen Take Over
     */
    void clickOnCheckDetailsButton() throws Exception;

    /**
     * Click on Exit Button on Lost/Stolen Take Over
     */
    void clickOnExitTakeOverButton() throws Exception;

    /**
     * Verify List of Value in Time Drop down on Lost/Stolen Take Over For Today
     */
    void verifyTimeDropDownValuesForToday() throws Exception;

    /**
     * Verify Details Screen on Step 2 on Lost/Stolen Take Over
     */
    void verifyDetailsOnCheckDetailsStep() throws Exception;

    /**
     * Generic Method to get Last Selectable Date from TakeOver Component
     */
    String getLastSelectableDate() throws Exception;

    /**
     * Click On Edit Button from Lost/Stolen Step 2 Takeover
     */
    void clickOnEditTakeOverButton() throws Exception;

    /**
     * Verify the text On Contact Over Txt Banner Step 1 Takeover
     */
    void verifyOverThePhoneTxt() throws Exception;

    /**
     * Verify the text On Contact Over Txt Banner for address Step 1 Takeover
     */
    void verifyOverThePhoneAddressTxt() throws Exception;

    /**
     * Click On Different Address Checkbox on Lost/Stolen Step 1 Takeover
     */
    void clickOnDifferentAddressCheckBox() throws Exception;

    /**
     * Verify Disabled Button status on Lost/Stolen Step 1 Takeover
     */
    void verifyDisabledCheckDetailsButton() throws Exception;

    /**
     * Verify Enabled Button status on Lost/Stolen Step 1 Takeover
     */
    void verifyEnabledCheckDetailsButton() throws Exception;

    /**
     * Verify Replace Your Card TakeOver on Any Step
     *
     * @param currentStep throws Exception
     */
    void verifyReplaceYourLostOrStolenTakeOverOnStepX(int currentStep) throws Exception;

    /**
     * Verify Global component Date Format on Replace Your Card TakeOver
     * throws Exception
     */
    void verifyGlobalDateTextBoxFormat() throws Exception;

    /**
     * Verify Take Over Txt content on Replace Your Card TakeOver
     * throws Exception
     */
    void verifyTakeOverTxtContentOnReplaceYourLostOrStolen() throws Exception;

    /**
     * Verify Take Over Time selected on Replace Your Card TakeOver
     * throws Exception
     */
    void verifyTimeTextBoxContent() throws Exception;

    /**
     * Verify List of Value in Time Drop down on Lost/Stolen Take Over For Past
     * The time value for any past date are all values shown from 12:00 AM to 12:00 PM
     * The function just validates if all the expected times are shown in the drop down
     */
    void verifyTimeDropDownValuesForPast() throws Exception;

    /**
     * Returns the status of Tile on Manage Card Hub Page
     * Parameter - tileHdrTxt - The main Title of Tile is to be used
     * throws Exception
     */
    boolean getEnabledTileStatus(String tileHdrTxt) throws Exception;

    /**
     * Returns the status of Card on Manage Card Hub Page
     * True - If Card is Locked
     * False - If Card is unlocked
     * throws Exception
     */
    boolean lockedCardStatusFromManageTab() throws Exception;

    /**
     * Verify content of Disabled Tile on Manage Card Hub Page
     * parameter - By Object of the Tile
     * throws Exception
     */
    void verifyTileNotEnabledOnManageTab(String tileHdrTxt, String tileTxtToVerify) throws Exception;

    /**
     * Verify that Max Current Date is selectable
     * Also the Next Month button is disabled.
     */
    void verifyFutureCalendarDateDisabled() throws Exception;

    /**
     * Verify that Pin Info Txt is loaded
     */
    void verifyPinCompromisedMessage() throws Exception;

    /**
     * Verify that Lock or unlock this card tile is loaded & disabled & has txt in case of Inactive card
     */
    void verifyLockUnLockYourCardTileInactiveCard() throws Exception;

    /**
     * Verify that Lost/Stolen card tile is loaded & disabled & has txt in case of Inactive card
     */
    void verifyLostOrStolenTileInactiveCard() throws Exception;

    /**
     * Verify that Damaged card tile is loaded & disabled & has txt in case of Inactive card
     */
    void verifyDamagedCardTileInactiveCard() throws Exception;

    /**
     * Click on Damaged Card Tile
     */
    void clickOnDamagedCardTile() throws Exception;

    /**
     * Verify the content on Replace Damaged Card Modal
     */
    void verifyReplaceYourDamagedCardModal() throws Exception;

    /**
     * Click on EXIT on Replace Damaged Card Modal
     */
    void clickOnExitFromReplaceDamagedCardModal() throws Exception;

    /**
     * Verify Lost/Stolen Reason Inline Error on TakeOver Screen
     */
    void verifyLostStolenSelectionInLineError() throws Exception;

    /**
     * Verify PIN Compromised Inline Error on TakeOver Screen
     */
    void verifyPinCompromisedInLineError() throws Exception;

    /**
     * Verify Date Lost/Stolen Inline Error on TakeOver Screen
     */
    void verifyDateInLineError() throws Exception;

    /**
     * Verify Time Lost/Stolen Inline Error on TakeOver Screen
     */
    void verifyTimeInLineError() throws Exception;

    /**
     * Enter and Verify Invalid Dates on  Lost/Stolen Inline Error on TakeOver Screen
     */
    void enterAndVerifyInvalidDates() throws Exception;

    /**
     * Verify that The Focus on Lost/Stolen Radio Grp
     */
    void verifyLostStolenButtonFocused() throws Exception;

    /**
     * Verify that The Focus on Date Input Box
     */
    void verifyDateFieldFocused() throws Exception;

    /**
     * Verify that The Focus on Time Field
     */
    void verifyTimeFieldFocused() throws Exception;
    /**
     * Verify that The Focus on PIN Compromised Radio Grp
     */
    void verifyPINCompromisedButtonFocused() throws Exception;

    /**
     * Verify Takeover Is Not Opened
     * <p>
     * throws Exception
     */
    void verifyTakeoverNotOpened() throws Exception;

    /**
     * Enter and Verify Future Date on  Lost/Stolen Inline Error on TakeOver Screen
     */
    void enterFutureDateAndError() throws Exception;

    /**
     * Enter and Verify Past Date on  Lost/Stolen Inline Error on TakeOver Screen
     */
    void enterPastDateAndError() throws Exception;

    /**
     * Read the Address on Lost/Stolen TakeOver Screen
     */
    void readAddressField() throws Exception;

    /**
     * Verify Address on Details Step on TakeOver Stepper
     */
    void verifyAddressOnCheckDetailsStep() throws Exception;

    /**
     * Verify Change Your PIN Disabled Tile
     */
    void verifyChangeYourPINDisabledOnManageTab() throws Exception;

    /**
     * Verify Change Your PIN Tile - At run time decide - Enabled/Disabled
     */
    void verifyChangeYourPINTile() throws Exception;

    /**
     * Verify Change Your PIN Inactive Card
     */
    void verifyChangeYourPINTileInactiveCard() throws Exception;

    /**
     * Click on Change Your PIN enabled Tile
     */
    void clickOnChangeYourPINTile() throws Exception;

    /**
     * Verify Credit card activation tile is present
     */
    void verifyCCActivationTile() throws Exception;

    /**
     *  Click on the CC Activation tile on the page
     */
    void clickOnCCActivationTile() throws Exception;

    /**
     * Verify the CCA tile state and content on the tile for a card that is eligible for activation.
     */
    void verifyCCActivationTileStatusAndContentForEligibleCards() throws Exception;

    /**
     * Verify CCA tips message displayed on the right hand side of the page.
     */
    void verifyCCActivationTipsContent() throws Exception;

    /**
     * Get entire text content of CCA Activation tile.
     */
    String getCCATileContent() throws Exception;

    /**
     * Verify generic status and content of CCA disabled tile.
     * @param tileContent
     */
    void verifyCCActivationDisabledTileGenericContent(String tileContent) throws Exception;

    /**
     * Verify CCA tile state and content on the tile for a card that has AML Error.
     */
    void verifyCCActivationTileStatusAndContentForAMLErrorCards() throws Exception;

    /**
     * Verify CCA tile state and content on the tile for a card that has OCIF Error.
     */
    void verifyCCActivationTileStatusAndContentForOCIFErrorCards() throws Exception;

    /**
     * Verify CCA tile state and content on the tile for a card that has Bad Status Error.
     */
    void verifyCCActivationTileStatusAndContentForBadStatusErrorCards() throws Exception;

    /**
     * Verify CCA tile state and content on the tile for a card that has AlrdyActivated Error.
     */
    void verifyCCActivationTileStatusAndContentForAlreadyActivatedErrorCards() throws Exception;

    /**
     * Wait for Manage your Mastercard page loads
     * @throws Exception
     */
    void waitForManageYourMCToLoad() throws Exception;

    /**
     * Verify Cancel Employee Card tile is displayed.
     * @throws Exception
     */
    void verifyCancelEmployeeCardDisplay() throws Exception;

    /**
     * Verify user clicks on Cancel Employee Card tile
     * @throws Exception
     */
    void clickOnCancelEmployeeCardTile() throws Exception;

    /**
     * Verify Cancel Employee Card tile is not displayed.
     * @throws Exception
     */
    void verifyCancelEmployeeCardTileNotDisplayed() throws Exception;

    /**
     * Verify Set up employee cards tile is displayed
     * @throws Exception
     */
    void verifySetupEmployeeCCDisplay() throws Exception;

    /**
     * Verify user clicks on Set up employee cards tile
     * @throws Exception
     */
    void clickOnSetupEmployeeCardTile() throws Exception;

    /**
     * Verify user clicks on Manage Cash Advance Preferences tile
     * @throws Exception
     */
    void clickOnManageCashAdvanceTile() throws Exception;

    /**
     * Verify Setup Employee Card tile is not displayed.
     * @throws Exception
     */
    void verifySetupEmployeeCardTileNotDisplayed() throws Exception;

    /**
     * Verify Manage Cash Advance Preferences tile is displayed
     * @throws Exception
     */
    void verifyManageCashAdvanceDisplay() throws Exception;

    /**
     * Verify Manage Cash Advance Preferences tile is not displayed
     * @throws Exception
     */
    void verifyManageCashAdvanceTileNotDisplayed() throws Exception;

    /**
     * Click Account Details link to navigate back AccountOptions Tab
     *
     * @throws Exception
     */
    void clickAccountDetailsLinkBack() throws Exception;

}
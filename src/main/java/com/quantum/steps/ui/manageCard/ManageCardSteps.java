/**
 * Manage Card steps to be used by feature files / scripts to be defined in here. Created by Vivek Gupta - 3rd March 2021
 */
package com.quantum.steps.ui.manageCard;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import org.testng.Assert;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Locale;

public class ManageCardSteps extends PageObject_Base {
    /**
     * Lock Your Card from Tab
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Lock your card from Tab")
    public void lockYourCardFromManageCard() throws Exception {
        manageCard.lockYourCardFromManageCard();
    }

    /**
     * UnLock Your Card from Tab
     *
     * throws Exception
     */
    @QAFTestStep
    @When("UnLock your card from Tab")
    public void unlockYourCardFromManageCard() throws Exception {
        manageCard.unLockYourCardFromManageCard();
    }

    /**
     * Wait for Manage Card Tab to Load
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Wait for Manage Card Tab to load")
    public void waitForManageCardTabToLoad() throws Exception {
        manageCard.waitForManageCardTabToLoad();
    }

    /**
     * Verify Missing Card banner for Manage Card Tab to Load
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify MissingCard banner and text on Manage Card Tab")
    public void verifyMissingCardBanneronManageCardTab() throws Exception {
        manageCard.verifyMissingCardBanner();
    }

    /**
     * Verify Stolen Card banner for Manage Card Tab to Load
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify StolenCard banner and text on Manage Card Tab")
    public void verifyStolenCardBannerOnManageCardTab() throws Exception {
        manageCard.verifyStolenCardBanner();
    }

    /**
     * Check UnLocked Banner on any Tab
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify UnLocked Card Banner")
    public void verifyUnlockedCardBannerOnTab() throws Exception {
        manageCard.verifyUnLockedCardBanner();
    }

    /**
     * Check Locked Banner on any Tab
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Locked Card Banner")
    public void verifyLockedCardBannerOnTab() throws Exception {
        manageCard.verifyLockedCardBanner();
    }

    /**
     * Check Locked Toggle on ManageCard Tab
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Locked Card Toggle on Manage Card")
    public void verifyLockedCardToggleOnManageCard() throws Exception {
        manageCard.verifyLockedToggleMngCard();
    }

    /**
     * Check UnLocked Toggle on any Tab
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify UnLocked Card Toggle on Manage Card")
    public void verifyUnlockedCardToggleOnManageCard() throws Exception {
        manageCard.verifyUnLockedToggleMngCard();
    }

    /**
     * Verify and Click on Exit on Lock your Card Modal
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify and Click on Exit on Lock your Card Modal")
    public void verifyAndClickExitOnLckCardMdl() throws Exception {
        manageCard.clickOnExitFromlckModal();
    }

    /**
     * Verify and Click on Exit on UnLock your Card Modal
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify and Click on Exit on UnLock your Card Modal")
    public void verifyAndClickExitOnUnlckCardMdl() throws Exception {
        manageCard.clickOnExitFromUnlckModal();
    }

    /**
     * UnLck Card Modal and Click on Unlock Button
     *
     * throws Exception
     */
    @QAFTestStep
    @Then("Click on UnLock Button on UnLock your Card Modal")
    public void clickOnUnlockButtonOnUnlckModal() throws Exception {
        manageCard.clickOnUnlockCardButton();
    }

    /**
     * Enter an Invalid 2 Digit Security Code
     *
     * throws Exception
     */
    @QAFTestStep
    @Then("Enter 2 Digit Invalid Security Code")
    public void enterTwoDigitSecurityCode() throws Exception {
        manageCard.enterSecurityCodeOnUnlockModal("22");
    }

    /**
     * Enter an Invalid Security Code
     *
     * throws Exception
     */
    @QAFTestStep
    @Then("Enter Invalid Security Code")
    public void enterAnInvlaidSecurityCode() throws Exception {
        manageCard.enterSecurityCodeOnUnlockModal("000");
    }

    /**
     * Check InLine Error Message
     *
     * throws Exception
     */
    @QAFTestStep
    @Then("Verify Inline Error Message on UnLock Card Modal")
    public void verifyInlineErrorMessageOnUnLckModal() throws Exception {
        manageCard.verifyInlineErrorMessage();
    }

    /**
     * Verify Lock your Card Tile exist on ManageCard Tab
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Lock your Card Tile on Manage Card Tab")
    public void verifyLckYourCardTile() throws Exception {
        manageCard.verifyLockYourCardTile();
    }

    /**
     * Verify UnLock your Card Tile exist on ManageCard Tab
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify UnLock your Card Tile on Manage Card Tab")
    public void verifyUnlckYourCardTile() throws Exception {
        manageCard.verifyUnLockYourCardTile();
    }

    /**
     * Verify Lost/Stolen Card Tile exist on ManageCard Tab
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Lost/Stolen Tile on Manage Card Tab")
    public void verifyLstStolenCardTile() throws Exception {
        manageCard.verifyLostOrStolenTile();
    }

    /**
     * Verify Damaged Card Tile exist on ManageCard Tab
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Damaged Card Tile on Manage Card Tab")
    public void verifyDamagedCardTile() throws Exception {
        manageCard.verifyDamagedCardTile();
    }

    /**
     * Verify and Click on UnLock your Card Tile on ManageCard Tab
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify and Click on Unlock your Card on Manage Card Tab")
    public void verifyAndClickOnUnlockYourCardFromManageCard() throws Exception {
        manageCard.verifyUnLockYourCardTile();
        manageCard.clickOnUnLockYourCardTile();
    }

    /**
     * Verify and Click on Lock your Card Tile on ManageCard Tab
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify and Click on lock your Card on Manage Card Tab")
    public void verifyAndClickOnLockYourCardFromManageCard() throws Exception {
        manageCard.verifyLockYourCardTile();
        manageCard.clickOnLockYourCardTile();
    }

    /**
     * Verify Unable to UnLock Banner on any Tab
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Unable to Unlock Card Banner")
    public void verifyUnableToUnlockCardBannerOnTab() throws Exception {
        manageCard.verifyUnableToUnlockBanner();
    }

    /**
     * Verify and Click on Lost/Stolen Tile on ManageCard Tab
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify and Click on Lost or Stolen on Manage Card Tab")
    public void verifyAndClickOnLostOrStolenFromManageCard() throws Exception {
        manageCard.verifyTakeoverNotOpened();
        manageCard.verifyLostOrStolenTile();
        manageCard.clickOnLostOrStolenCardTile();
    }

    /**
     * Verify and Click on Calendar Button on Lost/Stolen TakeOver
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify and Click on the Calendar Button")
    public void verifyAndClickOnCalendarButton() throws Exception {
        manageCard.clickOnCalendarButton();
    }

    /**
     * Select a Date on the Stolen/Lost Card Page - Date Picker
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Select a date 2 days before today on Calendar")
    public void selectATwoMinusDate() throws Exception {
        manageCard.selectCalendarToMinusTwoTodayDate();
    }

    /**
     * Verify the last Selectable Date is in 6 Month Range on the Stolen/Lost Card TakeOver
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify last selectable Date on Calendar on Lost/Stolen takeover is with in range")
    public void verifyLastSelectableDateInRange() throws Exception {
        String sLastSelectableDate = manageCard.getLastSelectableDate();
        LocalDate lastDate;
        if (LocaleWeb.isFrench()) {
            lastDate = LocalDate.parse(sLastSelectableDate, DateTimeFormatter.ofPattern("d/M/yyyy").withLocale(Locale.CANADA_FRENCH));
        } else {
            lastDate = LocalDate.parse(sLastSelectableDate, DateTimeFormatter.ofPattern("M/d/yyyy").withLocale(Locale.CANADA));
        }
        LocalDate currentDate = LocalDate.now(AutomationData.DefaultTimeZoneId);
        long differenceInMonths = ChronoUnit.MONTHS.between(lastDate, currentDate);
        Logger.logComment(String.format("Check the Last Selectable Date '%s' was 6 months before today: ", sLastSelectableDate));
        Assert.assertEquals(differenceInMonths, 6, String.format(
                "Actual Months Difference '%s' does not match expected Difference '%s'", differenceInMonths, 6));
    }

    /**
     * Click on Details Screen on the Stolen/Lost Card TakeOver
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Details on Check Details Step on Lost/Stolen takeover")
    public void verifyDetailsOnCheckDetailsStep() throws Exception {
        manageCard.verifyDetailsOnCheckDetailsStep();
    }

    /**
     * Click on Edit on the Stolen/Lost Card TakeOver
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Edit on Lost/Stolen takeover")
    public void clickOnEditOnLostStolenTakeOver() throws Exception {
        manageCard.clickOnEditTakeOverButton();
    }

    /**
     * Get Sort Over the phone container Text
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Over the phone text on Lost/Stolen takeover")
    public void verifyOverThePhoneTextOnLostStolenTakeOver() throws Exception {
        manageCard.verifyOverThePhoneTxt();
    }

    /**
     * Get Sort Over the phone container Text for Address
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Over the phone text for address on Lost/Stolen takeover")
    public void verifyOverThePhoneTextAddressOnLostStolenTakeOver() throws Exception {
        manageCard.verifyOverThePhoneAddressTxt();
    }

    /**
     * Get Sort Over the phone container Text
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Select Different address checkbox")
    public void selectDiffAddrChckBoxOnLostStolenTakeOver() throws Exception {
        manageCard.clickOnDifferentAddressCheckBox();
    }

    /**
     * Verify Disabled Check Details Button Status
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Disabled Check Details button on Lost/Stolen takeover")
    public void verifyDisabledCheckDetailsButtonOnLostStolenTakeOver() throws Exception {
        manageCard.verifyDisabledCheckDetailsButton();
    }

    /**
     * Verify Disabled Check Details Button Status
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Enabled Check Details button on Lost/Stolen takeover")
    public void verifyEnabledCheckDetailsButtonOnLostStolenTakeOver() throws Exception {
        manageCard.verifyEnabledCheckDetailsButton();
    }

    /**
     * Verify Replace Your Lost/Stolen Card Takeover on corresponding Step
     *
     * @param currentStep
     * throws Exception
     */
    @QAFTestStep
    @Given("^Verify Replace your lost or stolen card Takeover on Step \"(.+)\"$")
    public void validateReplaceYourLostOrStolenCardTakeOverOnStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("User is on Replace your lost or stolen card Takeover on Step %s", currentStep));
        manageCard.verifyReplaceYourLostOrStolenTakeOverOnStepX(currentStep);
    }

    /**
     * Verify Global Date Format on Lost/Stolen Card TakeOver
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Global date format on Replace your lost or stolen card takeover")
    public void verifyGlobalDateFormatOnReplaceYourLostOrStolenCard() throws Exception {
        manageCard.verifyGlobalDateTextBoxFormat();
    }

    /**
     * Verify TakeOver Txt Content on Lost/Stolen Card TakeOver
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify TakeOver txt content on Replace your lost or stolen card takeover")
    public void verifyTakeOverTxtContentOnReplaceYourLostOrStolenCard() throws Exception {
        manageCard.verifyTakeOverTxtContentOnReplaceYourLostOrStolen();
    }

    /**
     * Verify Global Date Format on Lost/Stolen Card TakeOver
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Selected time on Replace your lost or stolen card takeover")
    public void verifySelectedTimeOnReplaceYourLostOrStolenCard() throws Exception {
        manageCard.verifyTimeTextBoxContent();
    }

    /**
     * Verify the last Selectable Date is in 6 Month Range on the Stolen/Lost Card TakeOver
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify future Date on Calendar on Lost/Stolen takeover is disabled")
    public void verifyFutureDateIsDisabled() throws Exception {
        manageCard.verifyFutureCalendarDateDisabled();
    }

    /**
     * Verify the last Selectable Date is in 6 Month Range on the Stolen/Lost Card TakeOver
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify PIN Compromised Info Txt on Lost/Stolen takeover")
    public void verifyPinInfoTxt() throws Exception {
        manageCard.verifyPinCompromisedMessage();
    }

    /**
     * Select a Today's Date on the Stolen/Lost Card Page - Date Picker
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Select a Today's Date on Calendar")
    public void selectTodaysDateOnCalendar() throws Exception {
        manageCard.selectTodayDate();
    }

    /**
     * Select a Lost Button the Stolen/Lost Card Page
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Select a Lost Button on Lost/Stolen Page")
    public void selectLostButtonOnLostStolenPage() throws Exception {
        manageCard.selectLostCardButton();
    }

    /**
     * Select a Stolen Button the Stolen/Lost Card Page
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Select a Stolen Button on Lost/Stolen Page")
    public void selectStolenButtonOnLostStolenPage() throws Exception {
        manageCard.selectStolenCardButton();
    }

    /**
     * Select a No Compromised PIN Button the Stolen/Lost Card Page
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Select No Compromised PIN Button on Lost/Stolen Page")
    public void selectNoCompromisedPINButton() throws Exception {
        manageCard.selectPinCompromisedNoButton();
    }

    /**
     * Select a Yes Compromised PIN Button the Stolen/Lost Card Page
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Select Yes Compromised PIN Button on Lost/Stolen Page")
    public void selectYesCompromisedPINButton() throws Exception {
        manageCard.selectPinCompromisedYesButton();
    }

    /**
     * Select a Time on the Stolen/Lost Card Page
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Select time on Lost/Stolen Page")
    public void selectTimeonLostStolenPage() throws Exception {
        manageCard.selectTimeDropDown();
    }

    /**
     * Click on Check Details on the Stolen/Lost Card TakeOver
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Check Details on Lost/Stolen takeover")
    public void clickOnCheckDetailsOnLostStolenTakeOver() throws Exception {
        manageCard.clickOnCheckDetailsButton();
    }

    /**
     * Click on Exit on the Stolen/Lost Card TakeOver
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Exit on Lost/Stolen takeover")
    public void clickOnExitOnLostStolenTakeOver() throws Exception {
        manageCard.clickOnExitTakeOverButton();
    }

    /**
     * Check Times available in drop down on the Stolen/Lost Card TakeOver for Today
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Check times available till now on time drop down on Lost/Stolen takeover")
    public void checkTimesAvailTimeDropDownOnLostStolenTakeOver() throws Exception {
        manageCard.verifyTimeDropDownValuesForToday();
    }

    /**
     * Check Times available in drop down on the Stolen/Lost Card TakeOver for Past
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Check times available for past date on time drop down on Lost/Stolen takeover")
    public void checkTimesAvailTimeDropDownForPastOnLostStolenTakeOver() throws Exception {
        manageCard.verifyTimeDropDownValuesForPast();
    }

    /**
     * Verify Lock/Unlock Your card Tile on Manage Hub Page
     * This check the existing card status and will check Locked tile is card is locked
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Lock/Unlock Your Card Tile on Manage Card Tab")
    public void verifyLockUnlockYourCardTile() throws Exception {
        if (manageCard.lockedCardStatusFromManageTab()) {
            manageCard.verifyUnLockYourCardTile();
        } else {
            manageCard.verifyLockYourCardTile();
        }
    }

    /**
     * Verify Lock/Unlock Your card Tile on Manage Hub Page for an Inactive Card
     * This check the disabled & Txt content of the Tile
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Lock/Unlock Your Card Tile on Manage Card Tab for Inactive Card")
    public void verifyLockUnlockYourCardTileInactiveCard() throws Exception {
        manageCard.verifyLockUnLockYourCardTileInactiveCard();
    }

    /**
     * Verify Lost/Stolen Tile on Manage Hub Page for an Inactive Card
     * This check the disabled & Txt content of the Tile
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Lost/Stolen Tile on Manage Card Tab for Inactive Card")
    public void verifyLostStolenTileInactiveCard() throws Exception {
        manageCard.verifyLostOrStolenTileInactiveCard();
    }

    /**
     * Verify Damaged Card Tile on Manage Hub Page for an Inactive Card
     * This check the disabled & Txt content of the Tile
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Damaged Card Tile on Manage Card Tab for Inactive Card")
    public void verifyDamagedCardTileInactiveCard() throws Exception {
        manageCard.verifyDamagedCardTileInactiveCard();
    }

    /**
     * Verify and Click on Damaged Card Tile on ManageCard Tab
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify and Click on Damaged Card Tile on Manage Card Tab")
    public void verifyAndClickOnDamagedCardFromManageCard() throws Exception {
        manageCard.verifyDamagedCardTile();
        manageCard.clickOnDamagedCardTile();
    }

    /**
     * Verify Damaged Card Modal
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Damaged Card Modal")
    public void verifyDamagedCardModal() throws Exception {
        manageCard.verifyReplaceYourDamagedCardModal();
    }

    /**
     * Click on Exit Damaged Card Modal
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Exit Damaged Card Modal")
    public void clickOnExitDamagedCardModal() throws Exception {
        manageCard.clickOnExitFromReplaceDamagedCardModal();
    }

    /**
     * Verify the Mandatory Reason Code InLine Error is shown
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify reason mandatory Error on Lost/Stolen TakeOver")
    public void verifyReasonMandatoryOnLostStolenTakeOver() throws Exception {
        manageCard.verifyLostStolenSelectionInLineError();
    }

    /**
     * Verify the Mandatory PIN InLine Error is shown
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify pin mandatory Error on Lost/Stolen TakeOver")
    public void verifyPinMandatoryOnLostStolenTakeOver() throws Exception {
        manageCard.verifyPinCompromisedInLineError();
    }

    /**
     * Verify the Mandatory Date InLine Error is shown
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify date mandatory Error on Lost/Stolen TakeOver")
    public void verifyDateMandatoryOnLostStolenTakeOver() throws Exception {
        manageCard.verifyDateInLineError();
    }

    /**
     * Verify the Mandatory Time InLine Error is shown
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify time mandatory Error on Lost/Stolen TakeOver")
    public void verifyTimeMandatoryOnLostStolenTakeOver() throws Exception {
        manageCard.verifyTimeInLineError();
    }

    /**
     * Enter and Verify the InValid Date InLine Error is shown
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Enter invalid date and Verify Error on Lost/Stolen TakeOver")
    public void verifyInvalidDateErrorOnLostStolenTakeOver() throws Exception {
        manageCard.enterAndVerifyInvalidDates();
    }

    /**
     * Verify the Date field in Focus
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify date field in focus on Lost/Stolen TakeOver")
    public void verifyDateFieldInFocusOnLostStolenTakeOver() throws Exception {
        manageCard.verifyDateFieldFocused();
    }

    /**
     * Verify the Time field in Focus
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify time field in focus on Lost/Stolen TakeOver")
    public void verifyTimeFieldInFocusOnLostStolenTakeOver() throws Exception {
        manageCard.verifyTimeFieldFocused();
    }

    /**
     * Takeover Is Not Opened
     *
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify Takeover Is Not Open, Close if Takeover is open$")
    public void verifyLostStolenTakeoverNotOpened() throws Exception {
        Logger.logStep("Verify Takeover Is Not Open, Close if Takeover is open");
        manageCard.verifyTakeoverNotOpened();
    }

    /**
     * Enter and Verify the InValid Date InLine Error is shown
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Enter past date and Verify Error on Lost/Stolen TakeOver")
    public void verifyPastDateErrorOnLostStolenTakeOver() throws Exception {
        manageCard.enterPastDateAndError();
    }

    /**
     * Enter and Verify the Future Date InLine Error is shown
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Enter future date and Verify Error on Lost/Stolen TakeOver")
    public void verifyFutureDateErrorOnLostStolenTakeOver() throws Exception {
        manageCard.enterFutureDateAndError();
    }

    /**
     * Get Address from Stepper 1
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Read address on Lost/Stolen TakeOver")
    public void readAddressOnLostStolenTakeOver() throws Exception {
        manageCard.readAddressField();
    }

    /**
     * Verify Address on Details Screen
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify address on Lost/Stolen TakeOver")
    public void verifyAddressOnLostStolenTakeOver() throws Exception {
        manageCard.verifyAddressOnCheckDetailsStep();
    }

    /**
     * Verify Lock your Card Modal
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Lock your card Modal")
    public void verifyLockYourCardModal() throws Exception {
        manageCard.verifyLockModalDetails();
    }

    /**
     * Verify Change Your PIN Tile exist on ManageCard Tab
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Change Your PIN Tile on Manage Card Tab")
    public void verifyChangeYourPINTile() throws Exception {
        manageCard.verifyChangeYourPINTile();
    }

    /**
     * Verify Change Your PIN Tile on Manage Hub Page for an Inactive Card
     * This check the disabled & Txt content of the Tile
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Change your PIN Tile on Manage Card Tab for Inactive Card")
    public void verifyChangeYourPINTileInactiveCard() throws Exception {
        manageCard.verifyChangeYourPINTileInactiveCard();
    }

    /**
     * Verify and Click on Change Your PIN Tile on ManageCard Tab
     *
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify and Click on Change your PIN Tile on Manage Card Tab$")
    public void verifyAndClickOnChangeYourPINFromManageCard() throws Exception {
        manageCard.verifyChangeYourPINTile();
        manageCard.clickOnChangeYourPINTile();
    }

    /**
     * Click "Set Up Click to Pay" Tile
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("Click Set Up Click to Pay Tile")
    public void clickSetUpClickToPayTile() throws Exception {
        manageCard.clickOnSetUpClickToPayTile();
    }

    /**
     * Check Set Up Click to Pay Tile
     * throws Exception
     */
    @QAFTestStep
    @Then("Verify Click to Pay Tile on Manage Card Tab")
    public void verifyClickToPayTileOnManageCardTab() throws Exception {
        manageCard.checkSetUpClickToPayTile();
    }

    /**
     * Verify CC Activation Tile
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify CC Activation tile")
    public void verifyCCActivationTile() throws Exception {
        manageCard.verifyCCActivationTile();
    }

    /**
     * Verify CC Activation Tile content when the card is eligible for activation.
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify CC Activation tile content for eligible credit cards")
    public void verifyCCActivationTileContentEligibleCC() throws Exception {
        manageCard.verifyCCActivationTileStatusAndContentForEligibleCards();
    }

    /**
     * Verify CC Activation right-hand section Tips content
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify CC Activation right-hand section Tips content")
    public void verifyCCActivationTipsContent() throws Exception {
        manageCard.verifyCCActivationTipsContent();
    }

    /**
     * Verify AML error and Branch locator navigation on CC Activation Tile
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify CC Activation tile AML error content and Branch locator navigation")
    public void verifyCCActivationTileAMLErrorVerification() throws Exception {
        manageCard.verifyCCActivationTileStatusAndContentForAMLErrorCards();
    }

    /**
     * Verify OCIF error on CC Activation Tile
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify CC Activation tile OCIF error Content and Tile Status")
    public void verifyCCActivationTileOCIFError() throws Exception {
        manageCard.verifyCCActivationTileStatusAndContentForOCIFErrorCards();
    }

    /**
     * Verify BAD status error on CC Activation Tile
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify CC Activation tile BadStatus error Content and Tile Status")
    public void verifyCCActivationTileBadStatusError() throws Exception {
        manageCard.verifyCCActivationTileStatusAndContentForBadStatusErrorCards();
    }

    /**
     * Verify Already Card activated error on CC Activation Tile
     *
     * throws Exception
     */
    @QAFTestStep
    @When("Verify CC Activation tile AlreadyActivated Error Content and Tile Status")
    public void verifyCCActivationTileAlreadyActivatedError() throws Exception {
        manageCard.verifyCCActivationTileStatusAndContentForAlreadyActivatedErrorCards();
    }

    /**
     * Select the CC with good status
     *
     * throws Exception
     */
    @QAFTestStep
    @When("^User selects credit card with Good Status$")
    public void selectACreditCardWithGoodStatus() throws Exception {
        accountSummary.clickOnCreditCardToSelectBasedOnPartialText(getLast4Characters(AutomationData.getLinkedCardNumberToClick()));
    }

    /**
     * Select the CC with AML value other than 3
     *
     * throws Exception
     */
    @QAFTestStep
    @When("^User selects credit card with AML value other than 3$")
    public void selectACreditCardWithAMLValueOtherThan3() throws Exception {
        accountSummary.clickOnCreditCardToSelectBasedOnPartialText(getLast4Characters(AutomationData.getThirdMasterCard()));
    }

    /**
     * Select the CC with AML value equals Null
     *
     * throws Exception
     */
    @QAFTestStep
    @When("^User selects credit card with AML value Null$")
    public void selectACreditCardWithAMLValueNull() throws Exception {
        accountSummary.clickOnCreditCardToSelectBasedOnPartialText(getLast4Characters(AutomationData.getCreditCard1()));
    }

    /**
     * Select the CC with OCIF profile error
     *
     * throws Exception
     */
    @QAFTestStep
    @When("^User selects credit card with OCIF profile error$")
    public void selectACreditCardWithOCIFPrifileError() throws Exception {
        accountSummary.clickOnCreditCardToSelectBasedOnPartialText(getLast4Characters(AutomationData.getCreditCard2()));
    }

    /**
     * Select the CC with Bad Status Error
     *
     * throws Exception
     */
    @QAFTestStep
    @When("^User selects credit card with Bad Status error$")
    public void selectACreditCardWithBadStatusError() throws Exception {
        accountSummary.clickOnCreditCardToSelectBasedOnPartialText(getLast4Characters(AutomationData.getFirstMasterCard()));
    }

    /**
     * Select an already activated CC
     *
     * throws Exception
     */
    @QAFTestStep
    @When("^User selects already activated credit card$")
    public void selectACreditCardWithAlreadyActivatedError() throws Exception {
        accountSummary.clickOnCreditCardToSelectBasedOnPartialText(getLast4Characters(AutomationData.getSecondMasterCard()));
    }

    /**
     * Select the CC with AML value not 3 and Bad status.
     *
     * throws Exception
     */
    @QAFTestStep
    @When("^User selects credit card with both AML and Bad status errors$")
    public void selectACreditCardWithAMLAndBadStatusErrors() throws Exception {
        accountSummary.clickOnCreditCardToSelectBasedOnPartialText(getLast4Characters(AutomationData.getCreditCard3()));
    }

    /**
     * Select an Activated CC that has OCIF error.
     *
     * throws Exception
     */
    @QAFTestStep
    @When("^User selects credit card that is Activated but has OCIF profile error$")
    public void selectActivatedCreditCardWithOCIFError() throws Exception {
        accountSummary.clickOnCreditCardToSelectBasedOnPartialText(getLast4Characters(AutomationData.getCreditCard4()));
    }

    /**
     * Select an Activated CC but has BAD status.
     *
     * throws Exception
     */
    @QAFTestStep
    @When("^User selects credit card that is Activated but has BAD status errors$")
    public void selectActivatedCreditCardWithAMLAndBadStatusError() throws Exception {
        accountSummary.clickOnCreditCardToSelectBasedOnPartialText(getLast4Characters(AutomationData.getCreditCard5()));
    }


    /**
     * Click on Activate Your New card tile
     *
     * throws Exception
     */
    @QAFTestStep
    @When("^User clicks on Activate Your New Card tile$")
    public void clickOnActivateYourNewCardTile() throws Exception {
        manageCard.clickOnCCActivationTile();
    }

    @QAFTestStep
    @When("^Wait for Manage Your Mastercard page to load$")
    public void waitForManageYourMCToLoad() throws Exception {
        Logger.logStep("Waiting for the Manage Your Mastercard page loads.");
        manageCard.waitForManageYourMCToLoad();
    }

    @QAFTestStep
    @Then(("^Verify the Cancel Employee Card Tile Display$"))
    public void verifyCancelEmployeeCardTileDisplay() throws Exception{
        Logger.logStep("Verify the Cancel Employee Card Tile display for Owner Credit card");
        manageCard.verifyCancelEmployeeCardDisplay();
    }

    @QAFTestStep
    @Then("^Navigate to Cancel Employee Card$")
    public void navigateToCancelEmployeeCard() throws Exception {
        Logger.logStep("Verifying on click of Cancel Employee Card tile, user is navigated to Cancel Employee Card flow");
        manageCard.clickOnCancelEmployeeCardTile();
        cancelEmployeeCard.getAccountsEligibleInDropdown();
    }

    @QAFTestStep
    @Then("^Verify Cancel Employee Card tile is not displayed$")
    public void verifyCancelEmployeeCardNotDisplayed() throws Exception {
        Logger.logStep("Verifying Cancel Employee Card is not displayed for the Employee Credit card");
        manageCard.verifyCancelEmployeeCardTileNotDisplayed();
    }

    @QAFTestStep
    @Then("^Verify Setup Employee Cards Tile is Displayed$")
    public void verifySetupEmployeeCardDisplay() throws Exception {
        Logger.logStep("Verifying the Set up employee cards tile is displayed");
        manageCard.verifySetupEmployeeCCDisplay();
    }

    @QAFTestStep
    @Then("^Navigate to Setup Employee Card$")
    public void navigateToSetupEmployeeCard() throws Exception {
        Logger.logStep("Verifying on click of set up Employee Card tile, user is navigated to Setup Employee Card flow");
        manageCard.clickOnSetupEmployeeCardTile();
    }

    @QAFTestStep
    @And("^Verify Setup Employee Cards Tile is not Displayed$")
    public void verifySetupEmployeeCardTileNotDisplayed() throws Exception {
        Logger.logStep("Verifying Setup Employee Card is not displayed for the Employee Credit card");
        manageCard.verifySetupEmployeeCardTileNotDisplayed();
    }

    @QAFTestStep
    @Then("^Verify Manage Cash Advance Preference Tile is Displayed$")
    public void verifyManageCashAdvanceDisplay() throws Exception {
        Logger.logStep("Verifying the Manage Cash Advance Preference Tile is displayed");
        manageCard.verifyManageCashAdvanceDisplay();
    }

    @QAFTestStep
    @Then("^Navigate to Manage Cash Advance Preferences$")
    public void navigateToManageCashAdvancePreferences() throws Exception {
        Logger.logStep("Verifying user is navigated to Manage Cash Advance Preferences flow");
        manageCard.clickOnManageCashAdvanceTile();
    }

    @QAFTestStep
    @Then("^Verify Manage Cash Advance Preference Tile is not Displayed$")
    public void verifyManageCashAdvanceNotDisplayed() throws Exception {
        Logger.logStep("Verifying the Manage Cash Advance Preference Tile is not displayed");
        manageCard.verifyManageCashAdvanceTileNotDisplayed();
    }

    /**
     * Navigate back to Overview Tab from Manage Card screen
     *
     * @throws Exception - Exception
     */
    @QAFTestStep
    @Then("^Manage Card - Navigate back to Overview Tab from Manage Card screen$")
    public void navigateToOverviewTabBack() throws Exception {
        Logger.logStep("Manage Card - Navigate back to Overview Tab from Manage Card screen");
        manageCard.clickAccountDetailsLinkBack();
    }
}

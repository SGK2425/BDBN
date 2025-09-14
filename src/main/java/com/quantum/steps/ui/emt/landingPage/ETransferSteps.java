/**
 * eTransfer steps to use in feature files. Created by Roland Castelino - 9th March 2020
 */
package com.quantum.steps.ui.emt.landingPage;

import com.github.javafaker.Faker;
import com.qmetry.qaf.automation.step.QAFTestStep;
import com.qmetry.qaf.automation.step.QAFTestStepProvider;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import org.json.simple.JSONObject;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/**
 * @Author - Created by Roland Castelino on 18th Feb 2018
 * Holds all ETransfer landing screen related helper methods
 */
@QAFTestStepProvider
public class ETransferSteps extends PageObject_Base {

    @QAFTestStep
    @Then("Navigate and select INTERAC e-Transfer via More menu")
    public void navigateToETransferMenu() throws Exception {
        Logger.logComment("Navigating to More Menu and selecting INTERAC e-Transfer option");
        eTransfer.navigateToETransfer();
    }

    @QAFTestStep
    @Then("Wait for Interac eTransfer landing page is displayed")
    public void waitForEMTLandingScreenToLoad() throws Exception {
        Logger.logComment("Wait for Interac e-Transfer landing screen displayed");
        eTransfer.waitForEMTLandingScreenToLoad();
    }

    @QAFTestStep
    @Then("Verify \"(.+)\" option is shown in eTransfer landing screen")
    public void verifyETransferMenuItemExists(String option) throws Exception {
        Logger.logAction(String.format("Checking that '%s' option is available in eTransfer Landing screen", option));
        eTransfer.verifyETransferMenuItemExists(option);
    }

    /**
     * Select EMT option from e-Transfer landing screen
     *
     * @param option - EMT option to select
     */
    @QAFTestStep
    @Then("Select \"(.+)\" from eTransfer landing screen")
    public void selectEMTTypeMenuOption(String option) throws Exception {
        Logger.logStep(String.format("Selecting EMT Menu Option '%s'", option));
        eTransfer.selectEMTTypeMenuOption(option);
    }

    //**********EMT related common methods*******************

    /**
     * To verify amount, Sender's account and Security Q&A in-line errors on EMT form
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify amount, account and security question fields in-line errors on EMT form")
    public void verifyEMTAmountAccountAndSecurityQuestionEmptyInlineError() throws Exception {
        Logger.logAction(String.format("Verifying EMT amount, account & Security Q&A in-line errors on EMT form - %s", eTransfer.getEMTTransactionType()));
        eTransfer.verifyEMTAmountInLineError();
        eTransfer.verifyEMTAccountInLineError();
        eTransfer.verifySecurityQuestionInLineError();
    }

    /**
     * Verify $amount Max limit error on EMT form
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Amount Max limit error on EMT form")
    public void verifyEMTMaxAmountLimitInlineError() throws Exception {
        eTransfer.verifyEMTMaxAmountLimitInlineError();
    }

    /**
     * Verify All Tabs on ETransfer Screen are loaded
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Tabs on ETransfer screen")
    public void verifyTabsOnETransfer() throws Exception {
        eTransfer.verifyETransfersTabsLoaded();
    }

    /**
     * Click on Send or Request Money Tab on ETransfer
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Send or Request Money Tab on ETransfer")
    public void clickOnSendOrRequestMoneyTab() throws Exception {
        eTransfer.clickOnSendOrRequestMoneyTab();
    }

    /**
     * Verify Contacts - Show More / Show Less behavior
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify Contacts - Show More / Show Less behavior$")
    public void verifyShowMoreShowLess() throws Exception {
        eTransfer.verifyShowMoreShowLess();
    }

    /**
     * Click on E-Transfer History Tab on ETransfer
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on E Transfer HistoryTab on ETransfer")
    public void clickETransferHistoryTab() throws Exception {
        eTransfer.clickOnETransferHistoryTab();
    }

    /**
     * Click on Manage Autodeposit Tab on ETransfer
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Manage AutoDeposit Tab on ETransfer")
    public void clickOnManageAutoDepositTab() throws Exception {
        eTransfer.clickOnManageAutoDepositTab();
    }

    /**
     * Verify ShowMoreContacts button if card contains more than 10 contacts
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Click on Show more contacts Button$")
    public void clickOnShowMoreContacts() throws Exception {
        eTransfer.clickOnShowMoreContacts();
    }

    /**
     * Verify ShowLessContacts button if card contains more than 10 contacts
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Click on Show less contacts Button$")
    public void clickOnShowLessContacts() throws Exception {
        eTransfer.clickOnShowLessContacts();
    }


    /**
     * Verify the List of Recipients for the Card on Send or Request Money Tab
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Recipients on Send or Request Money Tab")
    public void verifyRecipientOnSendOrRequestTab() throws Exception {
        eTransfer.verifyEMTRecipientCardOnETransfer();
    }

    /**
     * Verify Recent EMT Transactions History on the Send or Request Money Tab
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Recent EMT Transactions History on the Send or Request Money Tab")
    public void verifyRecentEMTTransactionHistoryOnSendRequestTab() throws Exception {
        eTransfer.verifyEMTHistoryOnLandingPage();
    }

    /**
     * Verify ETransfer Email Address on the Send or Request Money Tab
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ETransfer Email Address on the Send or Request Money Tab")
    public void verifyETransferEmailAddressOnSendRequestTab() throws Exception {
        eTransfer.verifyETransferEmailAddressOnLandingPage();
    }

    /**
     * Verify Profile Information Tile details on the Send or Request Money Tab for SB Debit card login
     * <p>
     * throws Exception
     */
     @QAFTestStep
     @And("^Verify E-Transfer Profile Information Tile details for SB Debit Card$")
     public void verifyETransferProfileInfoTile() throws Exception {
         eTransfer.verifyETransferProfileInfoTile();
     }
    /**
     * Verify Add or Search a Contact section on Send or Request Money Tab
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Add or Search a Contact section on Send or Request Money Tab")
    public void verifyAddContactAndSearchOnSendRequestTab() throws Exception {
        eTransfer.verifyAddSearchAContactOnSendOrRequestMoney();
    }

    /**
     * BOS - EMT : Add Deposit Registrations if none available
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("BOS - EMT : Add Deposit Registrations if none available")
    public void addAutoDepositRegistrationFromBOS() throws Exception {
        eTransfer.bosCheckAndAddAutoDepositRegistration();
    }

    /**
     * Verify Auto Deposit Tile
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Auto Deposit Tile on Send or Request Money Tab")
    public void verifyAutoDepositTileOnSendOrRequestMoneyTab() throws Exception {
        eTransfer.verifyAutoDepositSettingTileOnLandingPage();
    }

    /**
     * Verify AutoEmail on Landing Page
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("^Verify Add Email button on Auto Deposit$")
    public void verifyAddEmailOnAutoDeposit() throws Exception {
        eTransfer.verifyAddEmailOnAutodeposit();
    }

    /**
     * Add AutoDeposit Registration to make them Max
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Add Max number of Auto Deposit Registration")
    public void addMaxAutoDepositRegistration() throws Exception {
        eTransfer.bosAddMaxAutoDepositRegistration();
    }

    /**
     * Add AutoDeposit Registration to make them Max
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("BOS - EMT : Delete added Auto Deposit Registration")
    public void deleteAddedAutoDepositRegistration() throws Exception {
        eTransfer.bosDeleteNewAutoDepositRegistration();
    }

    /**
     * Verify Send or Request Money Buttons for Contact Card
     * <p>
     *
     * @param index - contact card to verify
     *              throws Exception
     */
    @QAFTestStep
    @When("Verify Send or Request Money Buttons for \"(.+)\" Contact Card")
    public void verifyExpandedStateAtIndex(int index) throws Exception {
        eTransfer.verifyExpandedContactCard(index);
    }

    /**
     * Click on Contact Card
     * <p>
     *
     * @param index - contact card to click
     *              throws Exception
     */
    @QAFTestStep
    @When("Click on \"(.+)\" Contact Card")
    public void clickOnContactCardAtIndex(int index) throws Exception {
        eTransfer.clickOnContactCard(index);
    }

    /**
     * Click on autoDeposit Contact Card
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Send Money on autoDeposit Contact Card")
    public void clickOnAutoDepositContactCard() throws Exception {
        eTransfer.setEMTTransactionType(ETransferBase.EMTOption.EMT_OPTION_SEND_MONEY.getEmtOptionString());
        eTransfer.clickOnSendMoneyOnAutoDepositContactCard();
    }

    /**
     * Fetch the autoDeposit Contact Details
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Fetch the autoDeposit Contact Details")
    public void fetchAutoDepositContactDetails() throws Exception {
        eTransfer.bosFetchAutoDepositDetails();
    }

    /**
     * Verify collapsed state for Contact Card
     * <p>
     *
     * @param index - contact card collapsed
     *              throws Exception
     */
    @QAFTestStep
    @When("Verify Collapsed state for \"(.+)\" Contact Card")
    public void verifyCollapsedStateAtIndex(int index) throws Exception {
        eTransfer.verifyCollapsedContactCard(index);
    }

    /**
     * Enter Search String on Search Contact
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter \"(.+)\" string on Search Contact")
    public void enterStringOnSearchContact(String searchString) throws Exception {
        eTransfer.enterSearchContactChar(searchString);
    }

    /**
     * Verify Contacts Predictive Search Results
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Contacts Predictive Search Results")
    public void verifyContactPredictiveSearchResults() throws Exception {
        eTransfer.verifyContactsPredictiveSearchResults();
    }

    /**
     * Clear Contact Predictive Search InputBox
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Clear Contact Predictive Search InputBox")
    public void clearContactPredictiveInputBox() throws Exception {
        eTransfer.clearSearchContactInput();
    }

    /**
     * Click on Contact Card
     * <p>
     *
     * @param index - contact card to click
     *              throws Exception
     */
    @QAFTestStep
    @When("Select \"(.+)\" predictive result")
    public void selectAtIndexPredictiveResult(int index) throws Exception {
        eTransfer.selectContactsPredictiveSearchResult(index);
    }

    /**
     * Click on Add Contact Link on Send or Request Money Tab
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Add Contact link on Send or Request Money Tab")
    public void clickOnAddContactLinkOnSendOrRequestMoneyTab() throws Exception {
        eTransfer.clickOnAddContactLink();
    }

    /**
     * Verify Add Contact TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Add Contact TakeOver")
    public void verifyAddContactTakeOver() throws Exception {
        eTransfer.verifyAddContactTakeOver();
    }

    /**
     * Verify Edit Contact TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Edit Contact TakeOver")
    public void verifyEditContactTakeOver() throws Exception {
        eTransfer.verifyEditContactTakeOver();
    }

    /**
     * Enter Random Name on the Name field on TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter a random name on the name on TakeOver")
    public void enterRandomNameOnTakeOver() throws Exception {
        Faker faker = AutomationData.getFakeData();
        eTransfer.enterContactName(faker.name().fullName());
    }

    /**
     * Update Random Name for the contact
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Update Random name for contact")
    public void updateRandomNameForContact() throws Exception {
        List<JSONObject> contactList = emtContacts.getAddedStatusTransactions();
        Faker faker = AutomationData.getFakeData();
        eTransfer.updateContactName((String) contactList.get(emtContacts.getLastContactIndex()).get(emtContacts.getNameKey()),faker.name().fullName());
    }

    /**
     * Update Automation AutoDeposit Name for the contact
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Update Automation AutoDeposit Name for the contact")
    public void updateAutomationAutoDepositNameForContact() throws Exception {
        List<JSONObject> contactList = emtContacts.getAddedStatusTransactions();
        eTransfer.updateContactName((String) contactList.get(emtContacts.getLastContactIndex()).get(emtContacts.getNameKey()),ETransferBase.autoDepositRecipientName);
    }

    /**
     * Enter Special Char in Name on the Name field on TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter Special Char in Name on the Name field on TakeOver")
    public void enterSpecialCharInNameOnTakeOver() throws Exception {
        eTransfer.enterContactName(AutomationData.invalidCharacterEmailAddress);
    }

    /**
     * Enter Random Email on the Email field on TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter a random email on the email on TakeOver")
    public void enterRandomEmailOnTakeOver() throws Exception {
        Faker faker = AutomationData.getFakeData();
        eTransfer.enterEmail(faker.internet().emailAddress());
    }

    /**
     * Update Random Email for contact
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Update Random Email for contact")
    public void updateRandomEmailForContact() throws Exception {
        List<JSONObject> contactList = emtContacts.getAddedStatusTransactions();
        Faker faker = AutomationData.getFakeData();
        String randomEmail= faker.internet().emailAddress();
        eTransfer.updateEmail((String) contactList.get(emtContacts.getLastContactIndex()).get(emtContacts.getEmailKey()),randomEmail);
    }

    /**
     * Update Automation AutoDeposit Email for the contact
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Update Automation AutoDeposit Email for the contact")
    public void updateAutomationAutoDepositEmailForContact() throws Exception {
        List<JSONObject> contactList = emtContacts.getAddedStatusTransactions();
        eTransfer.updateEmail((String) contactList.get(emtContacts.getLastContactIndex()).get(emtContacts.getEmailKey()),ETransferBase.autoDepositRecipientEmailID);
    }

    /**
     * Enter Special Char on the Email field on TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter Special Char on the Email field on TakeOver")
    public void enterSpecialCharEmailOnTakeOver() throws Exception {
        eTransfer.enterEmail(AutomationData.invalidCharacterEmailAddress);
    }

    /**
     * Update Language other than default contact language
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Update language other than default contact language")
    public void selectLanguageOtherThanDefault() throws Exception {
        List<JSONObject> contactList = emtContacts.getAddedStatusTransactions();
        eTransfer.updateLanguageOtherThanDefault((String) contactList.get(emtContacts.getLastContactIndex()).get(emtContacts.getEmailKey()));
    }

    /**
     * Click on Add Contact Button on takeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Add Contact Button on takeOver")
    public void clickOnAddContactButtonOnTakeOver() throws Exception {
        eTransfer.clickOnAddContactButtonOnTakeOver();
    }

    /**
     * Click on Update Contact Button on Edit Contact from Send Money takeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Update Contact Button on Edit Contact from Send Money takeOver")
    public void clickUpdateContactOnEditFromSendMoneyTakeOver() throws Exception {
        eTransfer.clickOnAddContactButtonOnTakeOver();
        List<JSONObject> emtContactList = emtContacts.getAddedStatusTransactions();
        moneyTransfer.setContactName((String) emtContactList.get(emtContacts.getLastContactIndex()).get(emtContacts.getNameKey()));
        moneyTransfer.setContactEmail((String) emtContactList.get(emtContacts.getLastContactIndex()).get(emtContacts.getEmailKey()));
    }

    /**
     * Click on Update Contact Button on Edit Contact from Request Money takeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Update Contact Button on Edit Contact from Request Money takeOver")
    public void clickUpdateContactOnEditFromRequestMoneyTakeOver() throws Exception {
        eTransfer.clickOnAddContactButtonOnTakeOver();
        List<JSONObject> emtContactList = emtContacts.getAddedStatusTransactions();
        moneyRequest.setContactName((String) emtContactList.get(emtContacts.getLastContactIndex()).get(emtContacts.getNameKey()));
        moneyRequest.setContactEmail((String) emtContactList.get(emtContacts.getLastContactIndex()).get(emtContacts.getEmailKey()));
    }

    /**
     * Click on Add Contact Button on takeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Add Contact Button and Reset Object on takeOver")
    public void clickOnAddContactResetOnTakeOver() throws Exception {
        eTransfer.clickOnAddContactButtonOnTakeOver();
        emtContacts.addContactToDataObject();
        eTransfer.resetContactDataObject();
    }

    /**
     * Click on Add Contact Button on takeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Reset EMT Contact Data Object")
    public void resetEMTDataObject() throws Exception {
        eTransfer.resetContactDataObject();
    }

    /**
     * Verify on Add Contact Success Modal
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify on Add Contact Success Modal")
    public void verifyAddContactSuccessModal() throws Exception {
        eTransfer.verifyAddContactSuccessModal();
    }

    /**
     * Click on All Done Button on Success Modal
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on All Done Button on Success Modal")
    public void clickOnAllDoneOnSuccessModal() throws Exception {
        eTransfer.clickOnAllDoneButtonOnModal();
    }

    /**
     * Click on All Done Button on Success Modal
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on 'Send Money' Button on Success Modal")
    public void clickOnSendMoneyOnSuccessModal() throws Exception {
        eTransfer.clickOnSendMoneyButtonOnModal();
    }

    /**
     * Click on All Done Button on Success Modal
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on 'Request Money' Button on Success Modal")
    public void clickOnRequestMoneyOnSuccessModal() throws Exception {
        eTransfer.clickOnRequestMoneyButtonOnModal();
    }

    /**
     * Verify Added Receipt is seen on Landing page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Added Recipient is seen on Landing page")
    public void verifyAddedRecipientOnLandingPage() throws Exception {
        eTransfer.verifyNewAddedEMTRecipientCardOnETransfer();
    }

    /**
     * BOS - Delete the newly Added Receipt
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("BOS - Delete the newly Added Recipient")
    public void bosDeleteNewlyAddedRecipient() throws Exception {
        eTransfer.bosDeleteNewContact();
    }

    /**
     * Click on EDIT EMT Email Address
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on EDIT EMT Email Address")
    public void clickOnEditEMTEmailAddress() throws Exception {
        eTransfer.clickOnEditYourEMTEmailAddress();
    }

    /**
     * Verify EDIT EMT Email Address Modal
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify EDIT EMT Email Address Modal")
    public void verifyEditEMTEmailAddressModal() throws Exception {
        eTransfer.verifyEditEmailAddressModal();
    }

    /**
     * Verify EDIT EMT Email Address Modal
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("^Verify Contents of Edit Email Address modal for SB Debit Card$")
    public void verifyEditEmailModalSB() throws Exception {
        eTransfer.verifyEditEmailModalSB();
    }

    /**
     * Click on EDIT EMT Email Address
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Clear Email Address on EDIT EMT Email Address")
    public void clearEmailAddressOnEDITEmailAddress() throws Exception {
        eTransfer.clearEditYourEMTEmailAddress();
    }

    /**
     * Verify Mandatory Email Address Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Mandatory Email Address Inline Error")
    public void verifyMandatoryEmailAddressErr() throws Exception {
        eTransfer.verifyMandatoryYourEMTEmailAddressError();
    }

    /**
     * Click on Update EMAIL Address Button
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Update EMAIL Address Button")
    public void clickOnUpdateEmailButton() throws Exception {
        eTransfer.clickOnUpdateEmailButton();
    }

    /**
     * Enter Invalid Email Address
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter Invalid Email Address")
    public void enterInvalidEmailAddress() throws Exception {
        eTransfer.enterEditYourEMTEmailAddress("!#$%^&*(@*(!@#");
    }

    /**
     * Verify Invalid Email Address Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Invalid Email Address Inline Error")
    public void verifyInvalidEmailAddressErr() throws Exception {
        eTransfer.verifyInvalidYourEMTEmailAddressError();
    }

    /**
     * Enter Invalid Email Address
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter Random Email Address")
    public void enterRandomEmailAddress() throws Exception {
        Faker faker = AutomationData.getFakeData();
        eTransfer.enterEditYourEMTEmailAddress(faker.internet().emailAddress());
    }

    /**
     * Get Registered EMT Email Address
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Get Registered EMT Email Address")
    public void getRegisteredEMTEmailAddress() throws Exception {
        eTransfer.getRegisteredEMTEmailAddress();
    }

    /**
     * Click on Request Money for Contact Card
     * <p>
     *
     * @param index - contact card to click
     *              throws Exception
     */
    @QAFTestStep
    @When("Click Request Money on \"(.+)\" Contact Card")
    public void clickRequestMoneyOnContactCardAtIndex(int index) throws Exception {
        eTransfer.clickOnRequestMoneyButton(index);
        eTransfer.setEMTTransactionType(ETransferBase.EMTOption.EMT_OPTION_REQUEST_MONEY.getEmtOptionString());
    }

    /**
     * Click on Send Money for Contact Card
     * <p>
     *
     * @param index - contact card to click
     *              throws Exception
     */
    @QAFTestStep
    @When("Click Send Money on \"(.+)\" Contact Card")
    public void clickSendMoneyOnContactCardAtIndex(int index) throws Exception {
        eTransfer.clickOnSendMoneyButton(index);
        eTransfer.setEMTTransactionType(ETransferBase.EMTOption.EMT_OPTION_SEND_MONEY.getEmtOptionString());
    }

    /**
     * Click Add Email link on AutoDeposit Settings
     * <p>
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click Add Email link on AutoDeposit Settings")
    public void clickOnAddEmailLinkOnAutoDepositSettings() throws Exception {
        eTransfer.clickOnAddAutoDepositEmail();
    }

    /**
     * Verify Newly added AutoDeposit on Landing Page Auto Deposit Tile
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Newly added AutoDeposit on Landing Page Auto Deposit Tile")
    public void verifyNewADOnLandingPage() throws Exception {
        eTransfer.verifyPendingADCreatedInSessionOnLandingPage();
    }

    /**
     * Verify Deleted AutoDeposit not seen on Landing Page Auto Deposit Tile
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Deleted AutoDeposit not seen on Landing Page Auto Deposit Tile")
    public void verifyDeletedADOnLandingPage() throws Exception {
        Logger.logComment("Verify Deleted AutoDeposit not seen on Landing Page Auto Deposit Tile");
        eTransfer.verifyDeletedADInSessionOnLandingPage();
    }

    /**
     * Verify Newly added AutoDeposit on Landing Page Auto Deposit Tile
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify edited AutoDeposit on Landing Page Auto Deposit Tile")
    public void verifyEditedADOnLandingPage() throws Exception {
        Logger.logComment("Verify edited AutoDeposit on Landing Page Auto Deposit Tile");
        eTransfer.verifyEditedADInSessionOnLandingPage();
    }

    /**
     * Click on Add Email Button in AutoDeposit Settings on Landing Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Add Email Button in AutoDeposit Settings on Landing Page")
    public void clickAddEmailButtonOnAutoDepositTileLandingPage() throws Exception {
        Logger.logComment("Click on Add Email Button in AutoDeposit Settings on Landing Page");
        eTransfer.clickOnAddAutoDepositEmailButtonOnLandingPage();
    }

    /**
     * Verify No Account to Credit Error Banner
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify 'No Account to Credit' Error Banner on Landing page")
    public void verifyNoAccountToCreditErrorBannerOnLandingPage() throws Exception {
        Logger.logAction("Verify No Account to Credit Error Banner");
        eTransfer.verifyNoAccountToCreditErrorBanner();
    }

    /**
     * Verify 'Open an account' state ETransfer Landing page
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify 'Open an account' state ETransfer Landing page")
    public void verifyOpenAnAccountETransferLandingPage() throws Exception {
        Logger.logAction("Verify 'Open an account' state ETransfer Landing page");
        eTransfer.verifyOpenAnAccountStateLandingPage();
    }

    /**
     * Verify 'Contact Name' mandatory Inline Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify 'Contact Name' mandatory Inline Error")
    public void verifyContactNameMandatoryErr() throws Exception {
        Logger.logAction("Verify 'Contact Name' mandatory Inline Error");
        eTransfer.verifyMandatoryNameInLineError();
    }

    /**
     * Verify Inelible credit account ETransfer Landing page
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify e-Transfer Landing Page for No eligible debit accounts$")
    public void verifyIneligibletransferDebitActPage() throws Exception{
        eTransfer.validateEtransferIneligibleDebitActPage();
    }

    /**
     * Verify Inelible credit account ETransfer Landing page
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify e-Transfer Landing Page for No eligible credit accounts$")
    public void verifyIneligibletransferCreditActPage() throws Exception{
        eTransfer.validateEtransferIneligibleCreditActPage();
    }

    /**
     * Verify 'Contact Email' mandatory Inline Error
     *
     */
    @QAFTestStep
    @Then("Verify 'Contact Email' mandatory Inline Error")
    public void verifyContactEmailMandatoryErr() throws Exception {
        Logger.logAction("Verify 'Contact Email' mandatory Inline Error");
        eTransfer.verifyMandatoryEmailInLineError();
    }

    /**
     * Verify 'Contact Name' contains special characters Inline Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify 'Contact Name' contains special characters Inline Error")
    public void verifyContactNameSpecialCharErr() throws Exception {
        Logger.logAction("Verify 'Contact Name' contains special characters Inline Error");
        eTransfer.verifySpecialCharNameInLineError();
    }

    /**
     * Verify 'Contact Email' contains special characters Inline Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify 'Contact Email' contains special characters Inline Error")
    public void verifyContactEmailSpecialCharErr() throws Exception {
        Logger.logAction("Verify 'Contact Email' contains special characters Inline Error");
        eTransfer.verifySpecialCharEmailInLineError();
    }

    /**
     * Enter 'Duplicate Name' on Name field on TakeOver
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Enter 'Duplicate Name' on Name field on TakeOver")
    public void enterDuplicateNameOnNameField() throws Exception {
        Logger.logAction("Enter 'Duplicate Name' on Name field on TakeOver");
        eTransfer.enterDuplicateContactName();
    }

    /**
     * Enter 'Duplicate Email' on email field on TakeOver
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Enter 'Duplicate Email' on email field on TakeOver")
    public void enterDuplicateEmailOnEmailField() throws Exception {
        Logger.logAction("Enter 'Duplicate Email' on email field on TakeOver");
        eTransfer.enterDuplicateEmail();
    }

    /**
     * Verify 'Duplicate Recipient Name' error Banner on TakeOver
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify 'Duplicate Recipient Name' error Banner on TakeOver")
    public void verifyDuplicateRecipientNameErrorBanner() throws Exception {
        Logger.logAction("Verify 'Duplicate Recipient Name' error Banner on TakeOver");
        otpModal.authenticateWithOTP();
        eTransfer.verifyDuplicateRecipientNameErrorBanner();
    }

    /**
     * Verify 'Duplicate Recipient Email' error Banner on TakeOver
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify 'Duplicate Recipient Email' error Banner on TakeOver")
    public void verifyDuplicateRecipientEmailErrorBanner() throws Exception {
        Logger.logAction("Verify 'Duplicate Recipient Email' error Banner on TakeOver");
        otpModal.authenticateWithOTP();
        eTransfer.verifyDuplicateRecipientEmailErrorBanner();
    }

    /**
     * Clear contact name field on TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Clear contact name field on TakeOver")
    public void clearNameFieldOnTakeOver() throws Exception {
        eTransfer.clearContactName();
    }

    /**
     * Clear contact email field on TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Clear contact email field on TakeOver")
    public void clearContactEmailFieldOnTakeOver() throws Exception {
        eTransfer.clearContactEmail();
    }

    /**
     * Open 'Details' of auto Deposit to be deleted from the API
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("BOS - Search and Open 'Details' of auto Deposit to be deleted from the API")
    public void openDetailsOfAutoDepositToBeDeletedFromAPI() throws Exception {
        Logger.logAction("Open 'Details' of auto Deposit to be deleted from the API");
        eTransfer.searchAndOpenDetailsOfAutoDepositToBeDeleted();
    }

    /**
     * BOS - Delete the automation autodeposit Recipient if already exist
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("BOS - Delete the automation autodeposit Recipient if already exist")
    public void bosDeleteAutomationAutoDepositRecipient() throws Exception {
        eTransfer.bosDeleteAutoDepositRecipientContact();
    }

    /**
     * Verify Empty ETransfer Landing page
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Empty ETransfer Landing page")
    public void verifyEmptyETransferLandingPage() throws Exception {
        eTransfer.verifyEmptyEMTLandingPage();
    }

    /**
     * Verify Content on Interac e-Transfer Landing Page SB Credit Card Login
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify the Content on Interac e-Transfer Landing Page for SB Credit Card Login$")
    public void verifyContentOfETransferLandingPageforSBCreditCard() throws Exception {
        Logger.logStep("Checking the Content of ETransfer Landing Page");
        eTransfer.verifyContentOnETransferLandingPageSBCreditCard();
    }

    /**
     * Verify Content on Interac e-Transfer Landing Page
     * throws Exception
     */
    @QAFTestStep
    @And("^Verify the Content on Interac e-Transfer Landing Page$")
    public void verifyContentOfETransferLandingPage() throws Exception {
        Logger.logStep("Checking the Content of ETransfer Landing Page");
        eTransfer.verifyContentOfETransferLandingPage();
    }

    @QAFTestStep
    @And("^Verify the Content on SB Landing Page when card Ineligble for Interac$")
    public void verifyNoCreditDebitPrivilegeContentOfETransferLandingPage() throws Exception {
        Logger.logStep("Checking the Content of ETransfer Landing Page when user has no privilege to make Interac");
        eTransfer.verifySBNoCreditDebitError();
    }

    @QAFTestStep
    @Then("^Verify when No Accounts eligible to Debit$")
    public void verifyNoEligibleAccountsToDebit() throws Exception {
        Logger.logStep("Checking the Content when user has no eligible account to Debit");
        eTransfer.verifySBNoAccountToDebitError();
    }
}
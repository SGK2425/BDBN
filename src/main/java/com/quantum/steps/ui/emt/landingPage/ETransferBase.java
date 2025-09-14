/**
 * eTransfer related common methods to be defined in here. Created by Roland Castelino - 9th March 2020
 */
package com.quantum.steps.ui.emt.landingPage;

import com.google.common.collect.ImmutableMap;
import com.quantum.interfaces.ETransferInterface;
import com.quantum.locale.LocaleMobile;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.emt.*;
import com.quantum.steps.transactions.EMTContacts;
import com.quantum.steps.ui.globals.freddy.ElementInLineErrors;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Modal;
import com.quantum.steps.ui.globals.freddy.Takeover;
import com.quantum.steps.ui.globals.freddy.*;
import org.apache.commons.lang.StringUtils;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

import static com.quantum.steps.ui.globals.freddy.GlobalsBase.openANewAccountButtonXpath;

public abstract class ETransferBase extends PageObject_Base implements ETransferInterface {

    public static String autoDepositRecipientEmailID = "bmocdbtestautomation@gmail.com";
    public static String autoDepositRecipientName = "Automation User";
    private static final By recipientCardXpath = By.xpath("//app-contact-card//div[contains(@class,'content')]");
    private static final By recipientCardLogoXpath = By.xpath(".//app-contact-card-logo//img");
    private static final By expandedRecipientCardXpath = By.xpath("//app-contact-card//div[contains(@class,'content')]//ancestor::div[@role='listitem']");
    private static final By recentEMTTransactionHistoryCard = By.xpath("//app-recent-history-item");
    private static final By emtHistoryLinkXpath = By.xpath("//*[starts-with(@id,'emt-history-link')]/a");
    private static final By moneyYouHaveSentXpath = By.xpath(String.format("//*[contains(text(),\"%s\")]", LocaleWeb.ETransfer.moneyYouHaveSent));
    private static final By eTransferEmailAddressXpath = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.ETransfer.eTransferEmailAddress));
    private static final By eTransferProfileInfoTileXpath = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.ETransfer.eTransferProfileInfoTile));
    private static final By eTransferProfileInfoEmailXpath = By.xpath("(//app-sender-profile//div[contains(@class,'break-word')])[2]");
    private static final By editEmailAddressXpath = By.xpath("//app-sender-profile//fdc-link[@icon='edit']//a");
    private static final By addContactSectionXpath = By.xpath(String.format("//*[contains(text(),'%s')]",LocaleWeb.ETransfer.addAContactLabel));
    private static final By addContactCircleXpath = By.xpath("//*[starts-with(@class,'add-contact')]//*[starts-with(@class,'circle-with-plus')]");
    private static final By addEmailButtonAutoDeposit = By.xpath("//*[@id='emt-add-email-link']/a/span[2]");
    //TODO: Revert the fix post https://jira.bmogc.net/browse/BDBN-12581
    private static final By showMoreContacts = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.ETransfer.showMoreContacts));
    private static final By showLessContacts = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.ETransfer.showLessContacts));
    private static final By addContactLinkXpath = By.xpath(String.format("//*[contains(text(),'%s')]",LocaleWeb.ETransfer.addAContactLabel));
    private static final By chooseContactTxtXpath = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.ETransfer.yourContact));
    private static final By searchContactInputXpath = By.xpath("//fdc-predictive-input[@id='emt-search-contact']//input");
    private static final By manageAutoDepositXpath = By.xpath(String.format("//fdc-link[@id='emt-autodeposit-link']//*[contains(text(),'%s')]//ancestor::a", LocaleWeb.ETransfer.manageTxt));
    private static final By addEmailAutoDepositXpath = By.xpath(String.format("//*[contains(text(),'%s')]//ancestor::a|//fdc-button//*[contains(text(),'%s')]", LocaleWeb.ETransfer.addEmailTxt, LocaleWeb.ETransfer.addEmailTxt));
    private static final By addEmailAutoDepositButtonXpath = By.xpath(String.format("//app-autodeposit-settings//*[contains(text(),'%s')]//ancestor::button", LocaleWeb.ETransfer.addEmailTxt));
    private static final By autoDepositSettingsCardXpath = By.xpath("//app-autodeposit-settings/div");
    private static final By appAutoDepositItemXpath = By.xpath("//app-autodeposit-item/div");
    private static final By infoIconXpath = By.xpath("//fdc-popover[@id='AutodepositItemPendingToolTip_autodepositItem.autoDepositId-container']");
    private static final By infoBannerContentXpath = By.xpath(".//*[contains(@id,'autoDepositId-popover-content')]");
    private static final By infoBannerCloseBtnXpath = By.xpath(".//*[contains(@id,'autoDepositId-popover-close-btn')]");
    public static final String digitImageSrc = "-1.svg";
    private static final By sendMoneyBtnXpath = By.xpath(".//*[contains(@id,'send-money-button')]//button");
    private static final By requestMoneyBtnXpath = By.xpath(".//*[contains(@id,'request-money-button')]//button");
    private static final By predictiveResponseListXpath = By.xpath("//*[@id='list-emt-search-contact-input']//li");
    private static final By takeOverXpath = By.xpath("//app-inline-takeover//div[@class='inline-takeover']");
    private Takeover takeover = new Takeover(takeOverXpath, 1);
    protected static ThreadLocal<ConcurrentHashMap<String, String>> contactsMapThread = ThreadLocal.withInitial(() -> new ConcurrentHashMap<>());
    protected static String searchedContactKey = "searchedContactKey";
    protected static String searchedContactNameKey = "searchedContactNameKey";
    private static final By addContactTakeOverTitleXpath = By.xpath(".//*[@id='emt-new-contact-takeover-title']");
    private static final By addContactTakeOverBodyXpath = By.xpath(".//*[@class='takeover-body']");
    private static final By englishRadioXpath = By.xpath("//input[@type='radio' and @value='EN']");
    private static final By frenchRadioXpath = By.xpath("//input[@type='radio' and @value='FR']");
    private static final By addContactTakeOverButtonXpath = By.xpath("//fdc-button[@id='emt-new-contact-takeover-primary-button']//button");
    private static final By cancelTakeOverButtonXpath = By.xpath("//fdc-button[@id='emt-new-contact-takeover-bottom-link']//button");
    private static final By nameFieldXpath = By.xpath("//fdc-input[@id='emt-new-contact-name']");
    private static final By emailFieldXpath = By.xpath("//fdc-input[@id='emt-new-contact-email']");
    private static final By nameInputFieldXpath = By.xpath(".//*[@id='emt-new-contact-name']/div/div/input");
    private static final By emailInputFieldXpath = By.xpath(".//*[@id='emt-new-contact-email']/div/div/input");
    private static final By addSuccessModal = By.xpath("//fdc-modal[@id='add-emt-contact-success']");
    private static final By addSuccessModalTitle = By.xpath("//fdc-modal//*[@id='global-modal-title']");
    private static final By requestMoneyButton = By.xpath("//fdc-button//button[@id='add-emt-contact-success-request-money']");
    private static final By sendMoneyButton = By.xpath("//fdc-button//button[@id='add-emt-contact-success-send-money']");
    private static final By notNowButton = By.xpath("//fdc-button[4]/button/span[2][@class='content-span fade-in']");
    private static final By allDoneButton = By.xpath(String.format("//fdc-button//button//*[contains(text(),'%s')]", LocaleWeb.ETransfer.allDoneLabel));
    private static final By editEmailAddressModalXpath = By.xpath("//fdc-modal[@id='update-sender-email-modal']");
    private static final By editEmailAddressModalTitleXpath = By.xpath(".//*[@id='update-sender-email-modal-modal-title']");
    private static final By editEmailAddressModalContentXpath = By.xpath(".//*[@class='update-sender-email']");
    private static final By editEmailAddressModalBodyTxtXpath = By.xpath("(//*[@class='update-sender-email__form--content'])[1]");
    private static final By legalNameRadioButtonTxtXpath = By.xpath("(//input[@name='emt-profile-upate-legalname']//following-sibling::label)[1]");
    private static final By tradeNameRadioButtonTxtXpath = By.xpath("(//input[@name='emt-profile-upate-legalname']//following-sibling::label)[2]");
    private static final By messageForOnlyLegalNameOnModalXpath = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.ETransfer.messageForOnlyLegalNameOnModal));
    private static final By noTradeNameMessageXpath = By.xpath(String.format("//*contains[text(),'%s']",LocaleWeb.ETransfer.noTradeNameMessage));
    private static final By legalNameXpath = By.xpath("(//div[starts-with(@class,'fdc-subtitle1 bold')])[2]");
    private static final By fdcEditInputEmailXpath = By.xpath(".//fdc-input[@id='inputEmail']");
    private static final By yourEmailLabelXpath = By.xpath(String.format(".//label[contains(text(),'%s')]", LocaleWeb.ETransfer.yourEmailAddressLabel));
    private static final By inputEditEmailXpath = By.xpath(".//input");
    private static final By updateEmailButtonXpath = By.xpath(".//fdc-button[@id='update-button']//button");
    private static final By cancelButtonXpath = By.xpath(".//fdc-button[@id='cancel-button']//button");
    private static final By closeButtonXpath = By.xpath(".//*[@id='update-sender-email-modal-modal-close-button']");
    private static final By noSenderAccountBannerXpath = By.xpath("//*[@id='no_sneder_account_banner']");
    private static final By bannerContentXpath = By.xpath(".//*[@class='bmo-container']");
    private static final By openNewAccountLinkXpath = By.xpath(String.format(".//app-account-links//a//*[contains(text(),'%s')]", LocaleWeb.AutoDeposit.openAnAccountLabel));
    private static final By errorIconXpath = By.xpath(".//*[@class='icon notification-icon medium error-red']");
    private static final By noAutoDepositImgXpath = By.xpath("//*[contains(@src,'Illustration_s_empty-ledger.svg')]");
    private static final By openAnAccountEmptyStateImageXpath = By.xpath("//img[@id='register-emt-image' and @class='scotter']");
    private static final By openNewAccountButtonXpath = By.xpath(String.format("//app-account-links//*[contains(text(),'%s')]//ancestor::button", LocaleWeb.AutoDeposit.openAnAccountLabel));
    private static final By openAnAccountEmptyStateTitleXpath = By.xpath(String.format("//app-emt//*[contains(text(),\"%s\")]", LocaleWeb.ETransfer.letsStartFromBeginning));
    private static final By openAnAccountEmptyStateBodyXpath = By.xpath(String.format("//app-emt//*[contains(text(),\"%s\")]", LocaleWeb.ETransfer.youNeedBMOAccountFirst));
    private static final By recipientBannerError = By.xpath("//*[@id='edit-recipient-banner-error']/div");
    private static final By errorImageXpath = By.xpath("//img[@src='assets/system-error.svg']");
    private static final By backToETransferButtonXpath = By.xpath("//*[@id='emt-landing-page-full-page-error-with-tabs']");
    private static final By errorPageXpath = By.xpath("//fdc-in-page-error");
    private static final By sorryCreditCardWontworkXpath = By.xpath(String.format("//div[contains(text(),\"%s\")]",LocaleWeb.ETransfer.sorryCreditCardLoginWontWork));
    private static final By useDebitForMoveMoneyXpath = By.xpath(String.format("//div[contains(text(),\"%s\")]",LocaleWeb.ETransfer.useDebitForMoveMoney));
    private static final By useDebitCardForMoveMoneyXpath = By.xpath(String.format("//p[contains(text(),\"%s\")]",LocaleWeb.ETransfer.useDebitCardForMoveMoney));
    private static final By eTransferPageXpath = By.xpath("//app-emt");
    public static By eTransferPageTitleXpath = By.xpath("//app-emt//h1");

    protected static String sendMoney = LocaleMobile.EMTLanding.sendMoney;
    protected static String requestMoney = LocaleMobile.EMTLanding.requestMoney;

    private static final By eTransferEmptyContactsPageXpath = By.xpath("//app-emt-landing//app-contact-list//div[contains(@class,'show-empty')]");
    private static final By eTransferEmptyContactImgXpath = By.xpath(".//img[@src='assets/images/Illustration_m_empty-owl.svg']");
    private static final By eTransferEmptyContactButtonXpath = By.xpath(String.format(".//fdc-button//button//span[contains(text(),'%s')]", LocaleWeb.ETransfer.addContactLabel));
    private static final By eTransferEmptyHistoryXpath = By.xpath("//app-recent-send-money-history//div[contains(@class,'show-empty')]");
    private static final By eTransferEmptyHistoryImgXpath = By.xpath(".//img[@src='assets/images/Illustration_s_empty-ledger.svg']");
    private static final By eTransferEmptyAutoDepositXpath = By.xpath("//app-autodeposit-settings//div[contains(@class,'show-empty')]");
    private static final By eTransferEmptyAutoDepositImgXpath = By.xpath(".//img[@src='assets/images/Illustration_s_empty-ledger.svg']");

    private static final By nameErrorLinkXpath = By.xpath(String.format("//fdc-link//a//span[contains(text(), \"%s\")]", LocaleWeb.ETransfer.nameRequiredErr));
    private static final By emailErrorLinkXpath = By.xpath(String.format("//fdc-link//a//span[contains(text(), \"%s\")]", LocaleWeb.ETransfer.emailRequiredErr));
    private static final By nameSpecialErrorLinkXpath = By.xpath(String.format("//fdc-link//a//span[contains(text(), \"%s\")]", LocaleWeb.ETransfer.specialCharNameErr));
    private static final By emailSpecialErrorLinkXpath = By.xpath(String.format("//fdc-link//a//span[contains(text(), \"%s\")]", LocaleWeb.ETransfer.specialCharEmailErr));
    private static final By debitSalesBodyTxt = By.xpath("//app-emt//div[contains(@class,'fdc-body1')]");
    private static final By eTransferEmptyStateTxt = By.xpath(String.format("//app-emt//h2[contains(text(),'%s')]",LocaleWeb.AutoDeposit.emptyStateTitleText));
    private static final By eTransferRegisterTxt = By.xpath(String.format("//*[contains(text(),'%s')]",LocaleWeb.AutoDeposit.registerLabel));
    private static final By backToAccountsListLinkXpath = By.xpath("//app-emt//fdc-link[@id='emt-landing-page-full-page-error']//a");


    public enum EMTOption {
        EMT_OPTION_SEND_MONEY("Send money"),
        EMT_OPTION_REVIEW_HISTORY("Review History"),
        EMT_OPTION_MANAGE_CONTACTS("Manage Contacts"),
        EMT_OPTION_MANAGE_AUTO_DEPOSIT("Manage Autodeposit"),
        EMT_OPTION_REQUEST_MONEY("Request Money");

        private String emtOptionString;

        EMTOption(String optionValue) {
            this.emtOptionString = optionValue;
        }

        public String getEmtOptionString() {
            return this.emtOptionString;
        }
    }

    //TODO change all methods to use ENUM
    public final String EMT_OPTION_SEND_MONEY = "Send money";
    public final String EMT_OPTION_REVIEW_HISTORY = "Review History";
    public final String EMT_OPTION_MANAGE_CONTACTS = "Manage Contacts";
    public final String EMT_OPTION_MANAGE_AUTO_DEPOSIT = "Manage Autodeposit";
    public final String EMT_OPTION_REQUEST_MONEY = "Request Money";
    //Your Registered/Updated EMT email Address
    private static ThreadLocal<String> emtEmailAddress = new ThreadLocal<>();

    //Newly added autoDepositId will be added to this List
    private ThreadLocal<List<String>> autoDepositIdLst = ThreadLocal.withInitial(() -> new ArrayList<>());
    // Setting Transaction Type as a thread local since they are all shared among parallel tests and we need to retain value on thread.
    public static ThreadLocal<String> emtTransactionType = new ThreadLocal<>();

    @Override
    public void setEMTTransactionType(String type) throws Exception {
        emtTransactionType.set(type);
    }

    @Override
    public String getEMTTransactionType() throws Exception {
        return emtTransactionType.get();
    }

    @Override
    public void setEmtEmailAddress(String value) {
        emtEmailAddress.set(value);
    }

    @Override
    public String getEmtEmailAddress() {
        return emtEmailAddress.get();
    }


    @Override
    public boolean isFulFillRequest() throws Exception {
        try {
            return eTransfer.getEMTTransactionType().equalsIgnoreCase(LocaleMobile.EMTLanding.fulFillRequest);
        } catch (Exception ex) {
            return false;
        }

    }

    public List<String> getAutoDepositIdLst() {
        return autoDepositIdLst.get();
    }

    public void setAutoDepositIdLst(List<String> autoDepositIdList) {
        autoDepositIdLst.set(autoDepositIdList);
    }

    /**
     * Via BOS API, Get the AutoDepositRegistration List
     * If none add 3
     *
     * @throws Exception
     */
    public void bosCheckAndAddAutoDepositRegistration() throws Exception {
        BOS_getEMTAutoDepositRegistrationList.bosGetEMTAutoDepositRegistrationList();
        List<Map> autoDepositRegistrationList = BOS_getEMTAutoDepositRegistrationList.getAutoDepositRegistrationList();
        if (autoDepositRegistrationList.size() > 0) {
            Logger.logComment("Existing Auto Deposit Registration exist, no addition required");
            return;
        }
        bosAddAutoDepositRegistration(3);
    }

    /**
     * Via BOS API,Add Auto Deposit Registration
     *
     * @param count - Number of Auto Deposit Registration to be added
     * @throws Exception
     */
    public void bosAddAutoDepositRegistration(int count) throws Exception {
        ArrayList<String> temp = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            BOS_addEMTAutoDepositRegistration.bosAddEMTAutoDepositRegistration();
            String autoDepositID = BOS_addEMTAutoDepositRegistration.getAddedEMTAutoDepositRegistrationAutoDepositId();
            Logger.logComment(String.format("AutoDeposit Registration ID added: '%s'", autoDepositID));
            temp.add(autoDepositID);
        }
        setAutoDepositIdLst(temp);
    }

    /**
     * Via BOS API, Add Max number of allowed AutoDeposit Registrations
     *
     * @throws Exception
     */
    public void bosAddMaxAutoDepositRegistration() throws Exception {
        BOS_getEMTAutoDepositRegistrationList.bosGetEMTAutoDepositRegistrationList();
        List<Map> autoDepositRegistrationList = BOS_getEMTAutoDepositRegistrationList.getAutoDepositRegistrationList();
        int maxAutoDepositRegistrations = BOS_getEMTAutoDepositRegistrationList.getMaxAutoDepositRegistration();
        int transactionsToAdd = maxAutoDepositRegistrations - autoDepositRegistrationList.size();
        if (transactionsToAdd > 0)
            bosAddAutoDepositRegistration(transactionsToAdd);
    }

    /**
     * Via BOS API, delete newly added AutoDeposit Registrations
     *
     * @throws Exception
     */
    public void bosDeleteNewAutoDepositRegistration() throws Exception {
        Logger.logComment(String.format("Added auto Deposit ID count : '%s'", getAutoDepositIdLst().size()));
        for (String autoDepositId : getAutoDepositIdLst()) {
            if (autoDepositId.trim().length() > 0) {
                Logger.logComment("Deleting session added auto deposit ID: " + autoDepositId);
                BOS_deleteEMTAutoDepositRegistration.bosDeleteEMTAutoDepositRegistrationForAutoDepositId(autoDepositId);
            } else {
                Logger.logComment(String.format("No session auto deposit ID"));
            }
        }
        getAutoDepositIdLst().clear();
    }

    /**
     * Via BOS API, delete newly added Contact
     *
     * @throws Exception
     */
    public void bosDeleteNewContact() throws Exception {
        JSONObject BodyRq = new JSONObject();
        List<JSONObject> contactList = emtContacts.getAddedStatusTransactions();
        for (int i = 0; i < contactList.size(); i++) {
            String recipientName = (String) contactList.get(i).get(emtContacts.getNameKey());
            String recipientEmail = (String) contactList.get(i).get(emtContacts.getEmailKey());
            String recipientID = BOS_getEMTRecipientListV02.getRecipientID(recipientName, recipientEmail);
            if (recipientID != null && recipientID.length() > 0) {
                BodyRq.put(BOS_Base.Key.recipientId, recipientID);
                Logger.logComment(String.format("Deleting Recipient ID found for : '%s','%s'", recipientName, recipientEmail));
                BOS_deleteEMTRecipient.bosDeleteEMTRecipient(BodyRq);
                emtContacts.updateStatusOfTransaction(recipientEmail, EMTContacts.contactStatus.DELETED.toString());
            } else {
                Logger.logComment(String.format("Recipient ID is not found for : '%s','%s'", recipientName, recipientEmail));
            }
        }
    }

    public void bosFetchAutoDepositDetails() throws Exception {
        eTransfer.setEMTTransactionType(ETransferBase.EMTOption.EMT_OPTION_SEND_MONEY.getEmtOptionString());
        moneyTransfer.setAutoDepositStatus(true);
        Map autoDepositRecipient = BOS_getEMTRecipient.getAutoDepositRecipient(ETransferBase.autoDepositRecipientName, ETransferBase.autoDepositRecipientEmailID);
        String recipientLegalName = (String) autoDepositRecipient.get(BOS_Base.Key.recipientAutoDepositRegisterLegalName);
        moneyTransfer.setSendEMTContactRegisterLegalName(recipientLegalName);
    }

    /**
     * Via BOS API, delete automation AutoDeposit ID added Contact
     *
     * @throws Exception
     */
    public void bosDeleteAutoDepositRecipientContact() throws Exception {
        JSONObject BodyRq = new JSONObject();
        String recipientID = BOS_getEMTRecipientListV02.getRecipientID(autoDepositRecipientEmailID);
        if (recipientID != null && recipientID.length() > 0) {
            BodyRq.put(BOS_Base.Key.recipientId, recipientID);
            Logger.logComment(String.format("Deleting Recipient ID found for : '%s','%s'", autoDepositRecipientName, autoDepositRecipientEmailID));
            BOS_deleteEMTRecipient.bosDeleteEMTRecipient(BodyRq);
        } else {
            Logger.logComment(String.format("Recipient ID is not found for : '%s','%s'", autoDepositRecipientName, autoDepositRecipientEmailID));
        }
    }

    /**
     * Via BOS API, search and click on anyone auto deposit that will be deleted
     *
     * @throws Exception
     */
    public void searchAndOpenDetailsOfAutoDepositToBeDeleted() throws Exception {
        Map autoDeposit = null;
        for (String autoDepositId : getAutoDepositIdLst()) {
            if (autoDepositId.trim().length() > 0) {
                Logger.logComment("Get Auto Deposit for ID : " + autoDepositId.trim());
                autoDeposit = BOS_getEMTAutoDepositRegistrationList.getAutoDepositMapFromAutoDepositId(autoDepositId);
                break;
            } else {
                Logger.logComment(String.format("No session auto deposit ID"));
            }
        }
        autoDepositList.searchAndVerifyAutoDepositDetails(autoDeposit);
    }

    /**
     * Return the contacts Map Thread Object for Verification *
     *
     * @return - Map Object <String,String>
     */
    public ConcurrentHashMap<String, String> getContactsMap() {
        return contactsMapThread.get();
    }

    /**
     * Set the contacts Map Thread Object for Verification  *
     *
     * @param contactsMap - ConcurrentHashMap Object <String,String>
     */
    public void setContactsMap(ConcurrentHashMap<String, String> contactsMap) {
        contactsMapThread.set(contactsMap);
    }

    public static Map<String, String> mapOfAutoDepositStatus = ImmutableMap.<String, String>builder()
            .put("PendingConfirmation", LocaleWeb.ETransfer.pending)
            .put("Active", LocaleWeb.ETransfer.registered)
            .put("UnderReview", LocaleWeb.ETransfer.underReview)
            .build();

    public static Map<String, String> mapOfStatus = ImmutableMap.<String, String>builder()
            .put("SENT", LocaleWeb.ETransfer.inProgress)
            .put("FAILED SECURITY", LocaleWeb.ETransfer.securityFailed)
            .put("REJECTED", LocaleWeb.ETransfer.declined)
            .put("EXPIRED", LocaleWeb.ETransfer.expired)
            .put("INVALID EMAIL", LocaleWeb.ETransfer.invalidEmail)
            .put("CANCELLED", LocaleWeb.ETransfer.cancelled)
            .put("DEPOSITED", LocaleWeb.ETransfer.deposited)
            .put("DEPOSIT FAILED", LocaleWeb.ETransfer.depositFailed)
            .put("PENDING DEPOSIT", LocaleWeb.ETransfer.pendingDeposit)
            .build();

    public static Map<String, String> mapOfEmtType = ImmutableMap.<String, String>builder()
            .put("Regular", LocaleWeb.ETransfer.sentMoney)
            .put("DirectDeposit", LocaleWeb.ETransfer.sentMoney)
            .put("DirectDepositRealTime", LocaleWeb.ETransfer.sentMoney)
            .put("Fulfill", LocaleWeb.ETransfer.fulfilledRequest)
            .put("MoneyRequest", LocaleWeb.ETransfer.requestedMoney)
            .build();


    @Override
    public void navigateToETransfer() throws Exception {
        throw new Exception("Not yet implemented for WEB");
    }

    @Override
    public void waitForEMTLandingScreenToLoad() throws Exception {
        waitForElementToPresentAndDisplayed(ETransferWeb.eTransferPageTitleXpath, AutomationData.WAIT_TIME_60S);
        String eTransferTitle = replaceNBSP(findElementBy(ETransferWeb.eTransferPageTitleXpath).getAttribute("innerText")).trim();
        Assert.assertTrue(eTransferTitle.contains(LocaleWeb.Banking.labelEMT), String.format("'%s' EMT page title doesn't match expected txt '%s'", eTransferTitle, LocaleWeb.Banking.labelEMT));
        common.verifyPageTitle(LocaleWeb.ETransfer.emtLandingPageTitle);
    }

    @Override
    public void waitForEMTScreenToLoad() throws Exception {
        throw new Exception("Not yet implemented for WEB");
    }

    @Override
    public void waitForEMTScreenToLoad(String emtOption) throws Exception {
        throw new Exception("Not yet implemented for WEB");
    }

    @Override
    public WebElement verifyETransferMenuItemExists(String option) throws Exception {
        throw new Exception("Not yet implemented for WEB");
    }

    @Override
    public void selectEMTTypeMenuOption(String option) throws Exception {
        throw new Exception("Not yet implemented for WEB");
    }

    @Override
    public void navigateToManageAutoDeposit() throws Exception {
        throw new Exception("Not yet implemented for WEB");
    }

    @Override
    public void verifyEMTAmountInLineError() throws Exception {
        throw new Exception("Not yet implemented for WEB");
    }

    @Override
    public void verifyEMTAccountInLineError() throws Exception {
        throw new Exception("Not yet implemented for WEB");
    }

    @Override
    public void verifySecurityQuestionInLineError() throws Exception {
        throw new Exception("Not yet implemented for WEB");
    }

    @Override
    public void verifyEMTMaxAmountLimitInlineError() throws Exception {
        throw new Exception("Not yet implemented for WEB");
    }

    @Override
    public boolean isMoneyRequest() throws Exception {
        throw new Exception("Not yet implemented for WEB");
    }

    @Override
    public boolean isMoneyTransfer() throws Exception {
        throw new Exception("Not yet implemented for WEB");
    }

    @Override
    public boolean isAutoDepositRegistration() throws Exception {
        throw new Exception("Not yet implemented for WEB");
    }

    @Override
    public boolean isManageContacts() throws Exception {
        throw new Exception("Not yet implemented for WEB");
    }

    @Override
    public boolean isEMTReviewHistory() throws Exception {
        throw new Exception("Not yet implemented for WEB");
    }

    @Override
    public boolean isCancelETransfer() throws Exception {
        try {
            return eTransfer.getEMTTransactionType().equalsIgnoreCase(LocaleWeb.ETransfer.cancelMoney);
        } catch (Exception ex) {
            return false;
        }
    }

    @Override
    public void verifyEMTRecipientCardOnETransfer() throws Exception {
        List<Map> recipientList = BOS_getEMTRecipientListV02.getRecipientList();
        clickOnShowMoreContacts();
        List<WebElement> recipientCardLst = findElementsBy(recipientCardXpath);
        Assert.assertEquals(recipientList.size(), recipientCardLst.size(), String.format("'%s' Expected count of Recipient not matching actual count '%s'", recipientList.size(), recipientCardLst.size()));
        for (WebElement recipientCard : recipientCardLst) {
            String recipientName, recipientEmail, imageSrcName = "";
            Boolean isDigitFlag, isCardFound = false;
            scrollToElement(recipientCard);
            WebElement logo = recipientCard.findElement(recipientCardLogoXpath);
            Assert.assertTrue(logo.isDisplayed(), String.format("Recipient Logo '%s' is expected " + "but not displayed", recipientCardLogoXpath));
            String logoSrc = logo.getAttribute("src");
            String recipientCardTxt = replaceNBSP(recipientCard.getText());
            for (int i = 0; i < recipientList.size(); i++) {
                recipientName = (String) recipientList.get(i).get(BOS_Base.Key.recipientName);
                recipientEmail = (String) recipientList.get(i).get(BOS_Base.Key.recipientEmail);
                if (recipientCardTxt.contains(recipientName) && recipientCardTxt.contains(recipientEmail)) {
                    Logger.logComment(String.format("Verifying for '%s' recipient Name", recipientName));
                    Logger.logComment(String.format("Recipient Matched at index : %s", i));
                    isDigitFlag = Character.isDigit(recipientName.charAt(0));
                    if (isDigitFlag) imageSrcName = digitImageSrc;
                    else imageSrcName = StringUtils.capitalize(recipientName).charAt(0) + ".svg";
                    isCardFound = true;
                    recipientList.remove(i);
                    break;
                }
            }
            Assert.assertTrue(isCardFound, String.format("'%s' Recipient Card not found in API response '%s'", recipientCardTxt, recipientList));
            Logger.logComment(String.format("Validating Img Src: '%s'", imageSrcName));
            Assert.assertTrue(logoSrc.contains(imageSrcName), String.format("'%s' image src not as expected '%s'", logoSrc, imageSrcName));
        }
    }

    @Override
    public void verifyExpandedContactCard(int index) throws Exception {
        List<WebElement> expandedRecipientCardLst = findElementsBy(expandedRecipientCardXpath);
        WebElement expandedRecipientCard = expandedRecipientCardLst.get(index);
        String recipientCardContent = expandedRecipientCard.getAttribute("innerText");
        Assert.assertTrue(recipientCardContent.contains(LocaleWeb.ETransfer.sendOrRequestMoneyHdr), String.format("'%s' Contact Card content not as expected '%s'", recipientCardContent, LocaleWeb.ETransfer.sendOrRequestMoneyHdr));
        Assert.assertTrue(expandedRecipientCard.findElement(sendMoneyBtnXpath).isDisplayed(), String.format("'%s' button not displayed", sendMoneyBtnXpath));
        Assert.assertTrue(expandedRecipientCard.findElement(requestMoneyBtnXpath).isDisplayed(), String.format("'%s' button not displayed", requestMoneyBtnXpath));
        Assert.assertTrue(expandedRecipientCard.findElement(sendMoneyBtnXpath).isEnabled(), String.format("'%s' button not enabled", sendMoneyBtnXpath));
        Assert.assertTrue(expandedRecipientCard.findElement(requestMoneyBtnXpath).isEnabled(), String.format("'%s' button not enabled", requestMoneyBtnXpath));
        String sendMoneyBtn = expandedRecipientCard.findElement(sendMoneyBtnXpath).getAttribute("innerText").trim();
        String requestMoneyBtn = expandedRecipientCard.findElement(requestMoneyBtnXpath).getAttribute("innerText").trim();
        Logger.logComment(String.format("Verifying '%s' button", LocaleWeb.ETransfer.sendMoneyButton));
        Assert.assertEquals(sendMoneyBtn, LocaleWeb.ETransfer.sendMoneyButton, String.format("'%s' button Label not as expected '%s'", sendMoneyBtn, LocaleWeb.ETransfer.sendMoneyButton));
        Logger.logComment(String.format("Verifying '%s' button", LocaleWeb.ETransfer.requestMoneyButton));
        Assert.assertEquals(requestMoneyBtn, LocaleWeb.ETransfer.requestMoneyButton, String.format("'%s' button Label not as expected '%s'", requestMoneyBtn, LocaleWeb.ETransfer.requestMoneyButton));
    }

    @Override
    public void clickOnContactCard(int index) throws Exception {
        List<WebElement> recipientCardLst = findElementsBy(recipientCardXpath);
        WebElement recipientCard = recipientCardLst.get(index);
        scrollToElement(recipientCard);
        recipientCard.click();
        recipientCardLst = findElementsBy(recipientCardXpath);
        recipientCard = recipientCardLst.get(index);
        recipientCard.click();
    }

    @Override
    public void clickOnSendMoneyOnAutoDepositContactCard() throws Exception {
        Map autoDepositRecipient = BOS_getEMTRecipient.getAutoDepositRecipient();
        List<WebElement> recipientCardLst = findElementsBy(recipientCardXpath);
        String recipientName = (String) autoDepositRecipient.get(BOS_Base.Key.recipientName);
        String recipientEmail = (String) autoDepositRecipient.get(BOS_Base.Key.recipientEmail);
        String recipientLegalName = (String) autoDepositRecipient.get(BOS_Base.Key.recipientAutoDepositRegisterLegalName);
        int index = 0;
        for (WebElement recipientCard : recipientCardLst) {
            scrollToElement(recipientCard);
            String recipientCardTxt = replaceNBSP(recipientCard.getText());
            if (recipientCardTxt.contains(recipientName) && recipientCardTxt.contains(recipientEmail)) {
                recipientCard.click();
                List<WebElement> expandedRecipientCardLst = findElementsBy(expandedRecipientCardXpath);
                WebElement expandedRecipientCard = expandedRecipientCardLst.get(index);
                moneyTransfer.setContactName(recipientName);
                moneyTransfer.setContactEmail(recipientEmail);
                moneyTransfer.setSendEMTContactRegisterLegalName(recipientLegalName);
                moneyTransfer.setAutoDepositStatus(true);
                scrollToElement(expandedRecipientCard.findElement(sendMoneyBtnXpath));
                expandedRecipientCard.findElement(sendMoneyBtnXpath).click();
                break;
            }
            index++;
        }
    }

    @Override
    public void verifyCollapsedContactCard(int index) throws Exception {
        List<WebElement> recipientCardLst = findElementsBy(recipientCardXpath);
        WebElement recipientCard = recipientCardLst.get(index);
        scrollToElement(recipientCard);
        String recipientCardContent = recipientCard.getAttribute("innerText");
        Logger.logComment(String.format("Verifying collapsed state for contact card: '%s'", recipientCardContent));
        Assert.assertFalse(recipientCardContent.contains(LocaleWeb.ETransfer.sendOrRequestMoneyHdr), String.format("'%s' Contact Card content contains not expected txt '%s'", recipientCardContent, LocaleWeb.ETransfer.sendOrRequestMoneyHdr));
        try {
            WebElement sendButton = recipientCard.findElement(sendMoneyBtnXpath);
            WebElement requestButton = recipientCard.findElement(requestMoneyBtnXpath);
            Assert.assertFalse(sendButton.isDisplayed(), String.format("'%s' button displayed", sendMoneyBtnXpath));
            Assert.assertFalse(requestButton.isDisplayed(), String.format("'%s' button displayed", requestButton));
        } catch (NoSuchElementException e) {
            Logger.logComment("Send or Request Money Buttons are not displayed");
        }
    }

    @Override
    public void verifyEMTHistoryOnLandingPage() throws Exception {
        List<Map> emtTransactionHistoryList = BOS_getEMTTransactionHistoryV03.getListOfEMTTransaction();
        List<WebElement> recentTransactionCards = findElementsBy(recentEMTTransactionHistoryCard);
        Assert.assertTrue(recentTransactionCards.size() <= 3, String.format("'%s' Recent EMT Cards not seen, '%s' cards actually seen", 3, recentTransactionCards.size()));
        waitForElementToPresentAndDisplayed(moneyYouHaveSentXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(emtHistoryLinkXpath, AutomationData.WAIT_TIME_20S);
        scrollToElement(emtHistoryLinkXpath);
        WebElement emtHistoryLink = findElementBy(emtHistoryLinkXpath);
        waitForElementToLoadBy(emtHistoryLinkXpath, AutomationData.WAIT_TIME_20S);
        common.verifyTextByContainText(LocaleWeb.ETransfer.showFullHistory);
        Assert.assertTrue(emtHistoryLink.isEnabled(), String.format("'%s' Link expected to be enabled", emtHistoryLink));
        if (emtTransactionHistoryList.size() == 0) {
            Logger.logComment("No EMT History expected exiting the function");
            return;
        }
        //Check the first 3 Transaction in API response are seen on the UI
        //All the details of the Transactions that need to be validated
        int count = Math.min(emtTransactionHistoryList.size(), 3);
        for (int i = 0; i < count; i++) {
            Map emtHistory = emtTransactionHistoryList.get(i);
            WebElement recentTransactionCard = recentTransactionCards.get(i);
            scrollToElement(recentTransactionCard);
            String cardTxt = replaceNBSP(recentTransactionCard.getAttribute("innerText"));
            String recipientName = (String) emtHistory.get(BOS_Base.Key.recipientName);
            String sendDate = (String) emtHistory.get(BOS_Base.Key.sendDate);
            Date date = new SimpleDateFormat("yyyy-MM-dd").parse(sendDate.split(" ")[0]);
            String sendEMTDate = replaceNBSP(common.getShortDateFormat(date));
            String amount = common.getCurrencyFormat(new BigDecimal((String) emtHistory.get(BOS_Base.Key.amount)));
            String apiEMTStatus = (String) emtHistory.get(BOS_Base.Key.status);
            String apiEmtType = (String) emtHistory.get(BOS_Base.Key.type);
            String emtTypeOfRequest = mapOfEmtType.get(apiEmtType);
            String emtStatus = StringUtils.capitalize(mapOfStatus.get(apiEMTStatus).toLowerCase());
            Logger.logComment(String.format("Verifying EMT Transaction History contains expected text '%s'", recipientName));
            Assert.assertTrue(cardTxt.contains(recipientName), String.format("'%s' EMT Transaction History doesn't contain expected text '%s'", cardTxt, recipientName));
            Logger.logComment(String.format("Verifying EMT Transaction History contains expected text '%s'", sendEMTDate));
            Assert.assertTrue(cardTxt.contains(sendEMTDate), String.format("'%s' EMT Transaction doesn't contain expected text '%s'", cardTxt, sendEMTDate));
            Logger.logComment(String.format("Verifying EMT Transaction History contains expected text '%s'", amount));
            Assert.assertTrue(cardTxt.contains(amount), String.format("'%s' EMT Transaction doesn't contain expected text '%s'", cardTxt, amount));
            Logger.logComment(String.format("Verifying EMT Transaction History contains expected text '%s'", emtStatus));
            Assert.assertTrue(cardTxt.contains(emtStatus), String.format("'%s' EMT Transaction doesn't contain expected text '%s'", cardTxt, emtStatus));
            Logger.logComment(String.format("Verifying EMT Transaction History contains expected text '%s'", emtTypeOfRequest));
            Assert.assertTrue(cardTxt.contains(emtTypeOfRequest), String.format("'%s' EMT Transaction doesn't contain expected text '%s'", cardTxt, emtTypeOfRequest));
        }
    }

    @Override
    public void getRegisteredEMTEmailAddress() throws Exception {
        String registeredEmail = BOS_getEMTProfile.getRegisteredEmailAddress();
        eTransfer.setEmtEmailAddress(registeredEmail);
    }

    @Override
    public void verifyETransferEmailAddressOnLandingPage() throws Exception {
        waitForElementToPresentAndDisplayed(eTransferEmailAddressXpath, AutomationData.WAIT_TIME_60S);
        Logger.logComment(String.format("Verifying ETransfer Email Address contains expected text '%s'", LocaleWeb.ETransfer.eTransferEmailAddress));
        common.verifyTextByContainText(LocaleWeb.ETransfer.eTransferEmailAddress);
        String registeredEmail = eTransfer.getEmtEmailAddress();
        Logger.logComment(String.format("Verifying ETransfer Email Address contains expected text '%s'", registeredEmail));
        By registeredEmailXpath = By.xpath(String.format("//*[contains(text(),'%s')]//ancestor::div//div[contains(text(),'%s')]", LocaleWeb.ETransfer.eTransferEmailAddress, registeredEmail));
        waitForElementToPresentAndDisplayed(registeredEmailXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(editEmailAddressXpath, AutomationData.WAIT_TIME_60S);
        Assert.assertTrue(findElementBy(editEmailAddressXpath).isEnabled(), String.format("'%s' button is not enabled", editEmailAddressXpath));
    }

    @Override
    public void verifyETransferProfileInfoTile() throws Exception {
        waitForElementToPresentAndDisplayed(eTransferProfileInfoTileXpath, AutomationData.WAIT_TIME_60S);
        Logger.logComment(String.format("Verifying ETransfer Profile Info contains expected text '%s'", LocaleWeb.ETransfer.eTransferProfileInfoTile));
        common.verifyTextByContainText(LocaleWeb.ETransfer.eTransferProfileInfoTile);
        //Verifying the registered email address for e-Transfer
        common.verifyTextByLocatorAndExpectedText(eTransferProfileInfoEmailXpath,BOS_getEMTProfile.getRegisteredEmailAddress());
        //Verifying the GetEMTProfile API call by checking the values of Business Legal Name, Business Trade Name and Sender Business Name
        Logger.logComment(String.format("Business Legal Name is %s", BOS_getEMTProfile.getBusinessLegalName()));
        Logger.logComment(String.format("Business Trade Name is %s", BOS_getEMTProfile.getBusinessTradeName()));
        Logger.logComment(String.format("Sender Business Name is %s", BOS_getEMTProfile.getSenderBusinessName()));
    }

    @Override
    public void verifyAddSearchAContactOnSendOrRequestMoney() throws Exception {
        List<Map> recipientList = BOS_getEMTRecipientListV02.getRecipientList();
        //If no Recipient are present for the Card User - Only a Add Recipient Button is shown
        if (recipientList.size() == 0) {
            //TODO: Remove the below txt when actual Implementation is done.
            Logger.logComment("There is no contact avaiable right now");
            common.verifyTextByContainText("There is no contact avaiable right now");
            return;
        }
        Logger.logComment(String.format("Verifying Section '%s'", addContactSectionXpath));
        waitForElementToPresentAndDisplayed(addContactSectionXpath, AutomationData.WAIT_TIME_60S);
        Logger.logComment(String.format("Verifying Section '%s'", chooseContactTxtXpath));
        waitForElementToPresentAndDisplayed(chooseContactTxtXpath, AutomationData.WAIT_TIME_60S);
        Logger.logComment(String.format("Verifying Section '%s'", addContactCircleXpath));
        waitForElementToPresentAndDisplayed(addContactCircleXpath, AutomationData.WAIT_TIME_60S);
        Logger.logComment(String.format("Verifying Section '%s'", addContactLinkXpath));
        waitForElementToPresentAndDisplayed(addContactLinkXpath, AutomationData.WAIT_TIME_60S);
        Logger.logComment(String.format("Verifying Section '%s'", searchContactInputXpath));
        waitForElementToPresentAndDisplayed(searchContactInputXpath, AutomationData.WAIT_TIME_60S);
        Logger.logComment(String.format("Verifying Txt '%s'", LocaleWeb.ETransfer.searchYourContacts));
        common.verifyTextByContainText(LocaleWeb.ETransfer.searchYourContacts);
        Logger.logComment(String.format("Verifying Txt '%s'", LocaleWeb.ETransfer.searchContactTxt));
        common.verifyTextByContainText(LocaleWeb.ETransfer.searchContactTxt);
        Assert.assertTrue(findElementBy(addContactLinkXpath).isEnabled(), String.format("'%s' Link is expected to be enabled", addContactLinkXpath));
    }

    @Override
    public void clickOnAddContactLink() throws Exception {
        Logger.logComment(String.format("Verifying Section '%s'", addContactLinkXpath));
        waitForElementToPresentAndDisplayed(addContactLinkXpath, AutomationData.WAIT_TIME_60S);
        scrollToElement(addContactLinkXpath);
        clickElementBy(addContactLinkXpath,AutomationData.WAIT_TIME_10S);
    }

    @Override
    public void clickOnShowLessContacts() throws Exception {
        List<Map> recipientList = BOS_getEMTRecipientListV02.getRecipientList();
        if(recipientList.size() > 10) {
            findElementBy(showLessContacts).click();
        }
    }

    @Override
    public void verifyShowMoreShowLess() throws Exception {
        List<Map> recipientList = BOS_getEMTRecipientListV02.getRecipientList();
        if(recipientList.size() > 10) {
            waitForElementToPresentAndDisplayed(showMoreContacts, AutomationData.WAIT_TIME_60S);
            common.scrollAndClickElement(showMoreContacts);
            List<WebElement> recipientCardLst = findElementsBy(recipientCardXpath);
            Assert.assertEquals(recipientList.size(), recipientCardLst.size(), String.format("'%s' Expected count of Recipient not matching actual count '%s'", recipientList.size(), recipientCardLst.size()));
            common.scrollAndClickElement(showLessContacts);
            List<WebElement> recipientNewCardLst = findElementsBy(recipientCardXpath);
            Assert.assertEquals(10, recipientNewCardLst.size(), String.format("'%s' Expected count of Recipient not matching actual count '%s'", 10, recipientNewCardLst.size()));
        }
        else{
            Assert.assertFalse(isElementExistsOnScreenBy(showMoreContacts), String.format("'%s' button is expected to be disabled", showMoreContacts));
            Assert.assertFalse(isElementExistsOnScreenBy(showLessContacts), String.format("'%s' button is expected to be disabled", showLessContacts));
        }
    }


    @Override
    public void verifyAutoDepositSettingTileOnLandingPage() throws Exception {
        waitForElementToPresentAndDisplayed(autoDepositSettingsCardXpath, AutomationData.WAIT_TIME_60S);
        BOS_getEMTAutoDepositRegistrationList.bosGetEMTAutoDepositRegistrationList();
        List<Map> autoDepositRegistrationList = BOS_getEMTAutoDepositRegistrationList.getAutoDepositRegistrationList();
        int maxAutoDeposit = BOS_getEMTAutoDepositRegistrationList.getMaxAutoDepositRegistration();
        waitForElementToPresentAndDisplayed(manageAutoDepositXpath, AutomationData.WAIT_TIME_60S);
        Logger.logComment(String.format("Verifying auto Deposit Section '%s'", manageAutoDepositXpath));
        Assert.assertTrue(findElementBy(manageAutoDepositXpath).isEnabled(), String.format("'%s' Link should be enabled", manageAutoDepositXpath));
        if (autoDepositRegistrationList.size() < maxAutoDeposit) {
            Logger.logComment(String.format("Verifying auto Deposit Section '%s'", addEmailAutoDepositXpath));
            waitForAnElementPresenceToBeLocatedBy(addEmailAutoDepositXpath, AutomationData.WAIT_TIME_60S);
        }
        List<WebElement> autoDepositItems = findElementsBy(appAutoDepositItemXpath);
        Assert.assertEquals(autoDepositRegistrationList.size(), autoDepositItems.size(), String.format("Expected '%s' size not equal to actual '%s' size", autoDepositRegistrationList.size(), autoDepositItems.size()));
        for (Map autoDepositRegistration : autoDepositRegistrationList) {
            String autoDepositTypeValue = (String) autoDepositRegistration.get(BOS_Base.Key.autoDepositTypeValue);
            String accountName = (String) autoDepositRegistration.get(BOS_Base.Key.accountName);
            String accountNumber = (String) autoDepositRegistration.get(BOS_Base.Key.accountNumber);
            String autoDepositStatus = (String) autoDepositRegistration.get(BOS_Base.Key.autoDepositStatus);
            String status = mapOfAutoDepositStatus.get(autoDepositStatus);
            boolean autoDepositFound = false;
            for (WebElement autoDepositItem : autoDepositItems) {
                scrollToElement(autoDepositItem);
                String autoDepositItemContent = replaceNBSP(autoDepositItem.findElement(By.xpath("./div")).getAttribute("innerText"));
                if (autoDepositItemContent.contains(autoDepositTypeValue)) {
                    Logger.logComment(String.format("Verifying auto Deposit Section '%s'", autoDepositTypeValue));
                    Assert.assertTrue(autoDepositItemContent.contains(autoDepositTypeValue), String.format("'%s' does not contain '%s' ", autoDepositItemContent, autoDepositTypeValue));
                    String depositTxt = String.format(LocaleWeb.ETransfer.depositIntoTxt, accountName, accountNumber);
                    Logger.logComment(String.format("Verifying auto Deposit Section '%s'", depositTxt));
                    Assert.assertTrue(autoDepositItemContent.contains(depositTxt), String.format("'%s' does not contain '%s' ", autoDepositItemContent, depositTxt));
                    if (!autoDepositStatus.equals("Active")) {
                        Logger.logComment(String.format("Verifying auto Deposit Section '%s'", status));
                        Assert.assertTrue(autoDepositItemContent.contains(status), String.format("'%s' does not contain '%s' ", autoDepositItemContent, status));
                    }
                    if (status.equals(LocaleWeb.ETransfer.pending)) {
                        WebElement elementIcon = autoDepositItem.findElement(infoIconXpath);
                        elementIcon.click();
                        scrollToElement(autoDepositItem.findElement(infoBannerContentXpath));
                        String infoBannerContent = replaceNBSP(autoDepositItem.findElement(infoBannerContentXpath).getAttribute("innerText"));
                        String expectedTxt = String.format(LocaleWeb.ETransfer.pendingAutoDepositInfoTxt, autoDepositTypeValue, accountName, accountNumber);
                        Logger.logComment(String.format("Verifying auto Deposit Section '%s'", expectedTxt));
                        Logger.logComment(String.format("Actual Txt '%s'", infoBannerContent));
                        Assert.assertTrue(infoBannerContent.contains(expectedTxt), String.format("'%s' does not contain '%s' ", infoBannerContent, expectedTxt));
                    }
                    autoDepositFound = true;
                    break;
                }
            }
            Assert.assertTrue(autoDepositFound, String.format("'%s' not found", autoDepositTypeValue));
            boolean addEmailFound = isElementExistsOnScreenBy(addEmailButtonAutoDeposit);
            Assert.assertFalse(addEmailFound, String.format("'%s' is found", addEmailFound));
        }
    }
    @Override
    public void verifyAddEmailOnAutodeposit() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(addEmailButtonAutoDeposit, AutomationData.WAIT_TIME_60S);
    }


    @Override
    public void verifyPendingADCreatedInSessionOnLandingPage() throws Exception {
        for (int i = 0; i < autoDeposits.getCountOfPendingAutoDepositItems(); i++) {
            JSONObject adItem = autoDeposits.getPendingAutoDepositItem(i);
            String email = (String) adItem.get(autoDeposits.getEmailKey());
            String[] adAccountName = ((String) adItem.get(autoDeposits.getAccountKey())).split(" ");
            String accountName = adAccountName[0];
            String accountNumber = adAccountName[1];
            String status = LocaleWeb.ETransfer.pending;
            boolean autoDepositFound = isAutoDepositSeenOnLandingPage(email, accountName, accountNumber, status);
            Assert.assertTrue(autoDepositFound, String.format("'%s' not found", email));
        }
    }

    @Override
    public void verifyEditedADInSessionOnLandingPage() throws Exception {
        for (int i = 0; i < autoDeposits.getCountOfRegisteredAutoDepositItems(); i++) {
            JSONObject adItem = autoDeposits.getRegisteredAutoDepositItem(i);
            String email = (String) adItem.get(autoDeposits.getEmailKey());
            String[] adAccountName = ((String) adItem.get(autoDeposits.getAccountKey())).split(" ");
            String accountName = adAccountName[0];
            String accountNumber = adAccountName[1];
            String status = LocaleWeb.ETransfer.registered;
            Logger.logComment(String.format("Verifying edited '%s','%s','%s','%s' Auto Deposit seen on Landing Page", email, accountName, accountNumber, status));
            boolean autoDepositFound = isAutoDepositSeenOnLandingPage(email, accountName, accountNumber, status);
            Assert.assertTrue(autoDepositFound, String.format("'%s' not found", email));
        }
    }

    @Override
    public void verifyDeletedADInSessionOnLandingPage() throws Exception {
        for (int i = 0; i < autoDeposits.getCountOfPendingAutoDepositItems(); i++) {
            JSONObject adItem = autoDeposits.getPendingAutoDepositItem(i);
            String email = (String) adItem.get(autoDeposits.getEmailKey());
            String[] adAccountName = ((String) adItem.get(autoDeposits.getAccountKey())).split(" ");
            String accountName = adAccountName[0];
            String accountNumber = adAccountName[1];
            String status = LocaleWeb.ETransfer.pending;
            Logger.logComment(String.format("Verifying '%s' Deleted AD not found on Landing Page", email));
            boolean autoDepositFound = isAutoDepositSeenOnLandingPage(email, accountName, accountNumber, status);
            Assert.assertFalse(autoDepositFound, String.format("'%s' Deleted AD found on Landing Page", email));
        }
    }

    @Override
    public void enterSearchContactChar(String inputTxt) throws Exception {
        ConcurrentHashMap<String, String> searchedContactMap = new ConcurrentHashMap<>();
        WebElement searchInput = findElementBy(searchContactInputXpath);
        inputTxt.chars().mapToObj(i -> (char) i).forEach(c -> searchInput.sendKeys(c.toString()));
        Thread.sleep(1000);
        searchedContactMap.put(searchedContactKey, inputTxt);
        setContactsMap(searchedContactMap);
    }

    @Override
    public void verifyContactsPredictiveSearchResults() throws Exception {
        ConcurrentHashMap contactsMap = getContactsMap();
        List<Map> recipientMapList = BOS_getEMTRecipientListV02.getRecipientList();
        String searchedContact = (String) contactsMap.get(searchedContactKey);
        Set<String> expectedContactsLst = new HashSet<String>();
        String[] searchedContactArray = searchedContact.split(" ");
        List<String> boldArrayLst = new ArrayList<>();
        for (String searchString : searchedContactArray) {
            for (Map recipientMap : recipientMapList) {
                String recipientName = (String) recipientMap.get(BOS_Base.Key.recipientName);
                if (StringUtils.containsIgnoreCase(recipientName, searchString)) {
                    expectedContactsLst.add(recipientName.replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", "").toLowerCase().trim());
                }
            }
            boldArrayLst.add(searchString.toLowerCase());
        }
        List<WebElement> predictedList = findElementsBy(predictiveResponseListXpath);
        Assert.assertEquals(predictedList.size(), expectedContactsLst.size(), String.format("Expected Contact list size '%s' not same as actual '%s'", expectedContactsLst.size(), predictedList.size()));
        for (WebElement predictedContact : predictedList) {
            scrollToElement(predictedContact);
            String actualContactName = predictedContact.getAttribute("innerText").replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", "").toLowerCase().trim();
            Logger.logComment(String.format("Verifying Contact Name '%s'", actualContactName));
            Assert.assertTrue(expectedContactsLst.contains(actualContactName), String.format("'%s' actual Contact not in expected Lst: '%s'", actualContactName, expectedContactsLst));
            List<WebElement> strongTxtElemArray = predictedContact.findElements(By.xpath(".//strong"));
            for (WebElement strongTxtElem : strongTxtElemArray) {
                String strongTxt = strongTxtElem.getAttribute("innerText").toLowerCase();
                Logger.logComment(String.format("Verifying Strong Txt: '%s'", strongTxt));
                Assert.assertTrue(boldArrayLst.contains(strongTxt), String.format("'%s' Strong Txt is not expected as per search string '%s'", strongTxt, boldArrayLst));
            }
        }
    }

    @Override
    public void selectContactsPredictiveSearchResult(int index) throws Exception {
        List<WebElement> predictedList = findElementsBy(predictiveResponseListXpath);
        WebElement predictedContact = predictedList.get(index);
        scrollToElement(predictedContact);
        String actualContactName = predictedContact.getAttribute("innerText").trim();
        Logger.logComment(String.format("Verifying Contact Name '%s'", actualContactName));
        predictedContact.click();
        List<WebElement> contactCardLst = findElementsBy(recipientCardXpath);
        Assert.assertTrue(contactCardLst.size() == 1, String.format("'%s' Number of contact cards are not as expected", contactCardLst.size()));

    }

    @Override
    public void clearSearchContactInput() throws Exception {
        WebElement searchInput = findElementBy(searchContactInputXpath);
        String existingValue = searchInput.getAttribute("value");
        existingValue.codePoints().forEach(c -> searchInput.sendKeys(Keys.BACK_SPACE));
        searchInput.clear();
    }

    @Override
    public void verifyAddContactTakeOver() throws Exception {
        takeover.isModalOpen(AutomationData.WAIT_TIME_60S);
        String title = takeover.getElementFromModal(addContactTakeOverTitleXpath, AutomationData.WAIT_TIME_60S).getAttribute("innerText");
        Assert.assertEquals(title, LocaleWeb.ETransfer.addAContactTakeOverTitle, String.format("'%s' expected title and actual title not matching", LocaleWeb.ETransfer.addAContactTakeOverTitle, title));
        common.verifyPageTitle(LocaleWeb.ETransfer.addContactPageTitle);
        String formContent = takeover.getModalTileOrBodyText(addContactTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.ETransfer.requiredFieldTxt);
        takeOverLabel.add(LocaleWeb.ETransfer.nameLabel);
        takeOverLabel.add(LocaleWeb.ETransfer.emailAddressLabel);
        takeOverLabel.add(LocaleWeb.ETransfer.notificationLanguageLabel);
        takeOverLabel.add(LocaleWeb.ETransfer.notificationTxt);
        takeOverLabel.add(LocaleWeb.ETransfer.englishLabel);
        takeOverLabel.add(LocaleWeb.ETransfer.frenchLabel);
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(formContent.contains(label), String.format("'%s' expected label not seen in actual content '%s'", label, formContent));
        });
        waitForAnElementPresenceToBeLocatedBy(englishRadioXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(frenchRadioXpath, AutomationData.WAIT_TIME_60S);
        if (LocaleWeb.isEnglish()) {
            Assert.assertTrue(findElementBy(englishRadioXpath).isSelected(), String.format("English Radio is expected to be selected by Default"));
        } else {
            Assert.assertTrue(findElementBy(frenchRadioXpath).isSelected(), String.format("French Radio is expected to be selected by Default"));
        }
        waitForElementToPresentAndDisplayed(addContactTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(cancelTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void verifyEditContactTakeOver() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(takeOverXpath, AutomationData.WAIT_TIME_60S);
        common.verifyPageTitle(LocaleWeb.ETransfer.editContactPageTitle);
        String title = takeover.getElementFromModal(addContactTakeOverTitleXpath, AutomationData.WAIT_TIME_60S).getAttribute("innerText").trim();
        Assert.assertEquals(title, LocaleWeb.ETransfer.editContactTitle, String.format("'%s' expected title and actual title not matching", LocaleWeb.ETransfer.editContactTitle, title));
        String formContent = takeover.getModalTileOrBodyText(addContactTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.ETransfer.requiredFieldTxt);
        takeOverLabel.add(LocaleWeb.ETransfer.nameLabel);
        takeOverLabel.add(LocaleWeb.ETransfer.emailAddressLabel);
        takeOverLabel.add(LocaleWeb.ETransfer.notificationLanguageLabel);
        takeOverLabel.add(LocaleWeb.ETransfer.notificationTxt);
        takeOverLabel.add(LocaleWeb.ETransfer.englishLabel);
        takeOverLabel.add(LocaleWeb.ETransfer.frenchLabel);
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(formContent.contains(label), String.format("'%s' expected label not seen in actual content '%s'", label, formContent));
        });
        waitForAnElementPresenceToBeLocatedBy(englishRadioXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(frenchRadioXpath, AutomationData.WAIT_TIME_60S);
        if (LocaleWeb.isEnglish()) {
            Assert.assertTrue(findElementBy(englishRadioXpath).isSelected(), String.format("English Radio is expected to be selected by Default"));
        } else {
            Assert.assertTrue(findElementBy(frenchRadioXpath).isSelected(), String.format("French Radio is expected to be selected by Default"));
        }
        waitForElementToPresentAndDisplayed(addContactTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
        String updateButtonTxt = findElementBy(addContactTakeOverButtonXpath).getAttribute("innerText").toLowerCase().trim();
        Assert.assertTrue(updateButtonTxt.contains(LocaleWeb.ETransfer.updateContactLabel.toLowerCase()), String.format("Actual '%s' Button Label not as expected '%s'", updateButtonTxt, LocaleWeb.ETransfer.updateContactLabel));
        waitForElementToPresentAndDisplayed(cancelTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void enterContactName(String name) throws Exception {
        Logger.logComment(String.format("Entering Contact Name '%s'", name));
        WebElement nameInput = takeover.getElementFromModal(nameInputFieldXpath, AutomationData.WAIT_TIME_60S);
        nameInput.clear();
        nameInput.sendKeys(name);
        emtContacts.setContactName(name);
    }

    @Override
    public void updateContactName(String existingName, String updatedName) throws Exception {
        Logger.logComment(String.format("Updating Contact Name '%s'", updatedName));
        WebElement nameInput = takeover.getElementFromModal(nameInputFieldXpath, AutomationData.WAIT_TIME_60S);
        nameInput.clear();
        nameInput.sendKeys(updatedName);
        emtContacts.updateContactNameOfTransaction(existingName, updatedName);
    }

    @Override
    public void clearContactName() throws Exception {
        ElementInLineErrors name = new ElementInLineErrors(nameFieldXpath);
        WebElement element = findElementBy(nameInputFieldXpath);
        String inputTxt = findElementBy(nameInputFieldXpath).getAttribute("value");
        inputTxt.codePoints().forEach(c -> element.sendKeys(Keys.BACK_SPACE));
        name.sendTab(nameInputFieldXpath, AutomationData.WAIT_TIME_5S);
    }

    @Override
    public void clearContactEmail() throws Exception {
        ElementInLineErrors email = new ElementInLineErrors(emailFieldXpath);
        WebElement element = findElementBy(emailInputFieldXpath);
        String inputTxt = findElementBy(emailInputFieldXpath).getAttribute("value");
        inputTxt.codePoints().forEach(c -> element.sendKeys(Keys.BACK_SPACE));
        email.sendTab(emailInputFieldXpath, AutomationData.WAIT_TIME_5S);
    }

    @Override
    public void enterDuplicateContactName() throws Exception {
        List<Map> recipientList = BOS_getEMTRecipientListV02.getRecipientList();
        String recipientName = (String) recipientList.get(0).get(BOS_Base.Key.recipientName);
        Logger.logComment(String.format("Entering Duplicate Name '%s'", recipientName));
        enterContactName(recipientName);
    }

    @Override
    public void enterDuplicateEmail() throws Exception {
        List<Map> recipientList = BOS_getEMTRecipientListV02.getRecipientList();
        String recipientEmail = (String) recipientList.get(0).get(BOS_Base.Key.recipientEmail);
        Logger.logComment(String.format("Entering Duplicate Email '%s'", recipientEmail));
        enterEmail(recipientEmail);
    }

    @Override
    public void resetContactDataObject() throws Exception {
        emtContacts.resetAll();
        //Setting Contact Object Default Language
        emtContacts.setContactLanguage(EMTContacts.contactLanguage.EN.toString());
        if (LocaleWeb.isFrench()) {
            emtContacts.setContactLanguage(EMTContacts.contactLanguage.FR.toString());
        }
    }

    @Override
    public void enterEmail(String email) throws Exception {
        Logger.logComment(String.format("Entering Contact Name '%s'", email));
        WebElement emailInput = takeover.getElementFromModal(emailInputFieldXpath, AutomationData.WAIT_TIME_60S);
        emailInput.clear();
        emailInput.sendKeys(email);
        emtContacts.setContactEmail(email);
    }

    @Override
    public void updateEmail(String existingEmail, String updatedEmail) throws Exception {
        Logger.logComment(String.format("Updating Contact Name '%s'", updatedEmail));
        WebElement emailInput = takeover.getElementFromModal(emailInputFieldXpath, AutomationData.WAIT_TIME_60S);
        emailInput.clear();
        emailInput.sendKeys(updatedEmail);
        emtContacts.updateEmailOfTransaction(existingEmail, updatedEmail);
    }

    @Override
    public void updateLanguageOtherThanDefault(String existingEmail) throws Exception {
        By labelXpath;
        if (LocaleWeb.isFrench()) {
            waitForAnElementPresenceToBeLocatedBy(englishRadioXpath, AutomationData.WAIT_TIME_60S);
            labelXpath = By.xpath("//label[contains(text(),'English')]");
            emtContacts.updateLanguageOfTransaction(existingEmail, EMTContacts.contactLanguage.EN.toString());
        } else {
            waitForAnElementPresenceToBeLocatedBy(frenchRadioXpath, AutomationData.WAIT_TIME_60S);
            labelXpath = By.xpath("//label[contains(text(),'Francais')]");
            emtContacts.updateLanguageOfTransaction(existingEmail, EMTContacts.contactLanguage.FR.toString());
        }
        findElementBy(labelXpath).click();
    }

    @Override
    public void clickOnAddContactButtonOnTakeOver() throws Exception {
        waitForElementToPresentAndDisplayed(addContactTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(addContactTakeOverButtonXpath);
    }

    @Override
    public void verifyAddContactSuccessModal() throws Exception {
        JSONObject addedContact = emtContacts.getAddedStatusTransactions().get(emtContacts.getLastContactIndex());
        waitForElementToPresentAndDisplayed(addSuccessModal, AutomationData.WAIT_TIME_60S);
        String bannerText = findElementBy(addSuccessModalTitle).getAttribute("innerText").trim();
        Assert.assertEquals(bannerText, LocaleWeb.ETransfer.addContactSuccessModalTitle, String.format("'%s' expected text is not matching actual '%s'", LocaleWeb.ETransfer.addContactSuccessModalTitle, bannerText));
        String successTxt = String.format(LocaleWeb.ETransfer.addSuccessTxt, addedContact.get(emtContacts.getEmailKey()));
        common.verifyTextByContainText(successTxt);
        waitForElementToPresentAndDisplayed(sendMoneyButton, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(notNowButton, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(requestMoneyButton, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void clickOnAllDoneButtonOnModal() throws Exception {
        waitForElementToPresentAndDisplayed(allDoneButton, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(allDoneButton);
    }

    @Override
    public void clickOnSendMoneyButtonOnModal() throws Exception {
        otpModal.authenticateWithOTP();
        verifyAddContactSuccessModal();
        waitForElementToPresentAndDisplayed(sendMoneyButton, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(sendMoneyButton);
        List<JSONObject> emtContactList = emtContacts.getAddedStatusTransactions();
        moneyTransfer.setContactName((String) emtContactList.get(emtContacts.getLastContactIndex()).get(emtContacts.getNameKey()));
        moneyTransfer.setContactEmail((String) emtContactList.get(emtContacts.getLastContactIndex()).get(emtContacts.getEmailKey()));
    }

    @Override
    public void clickOnRequestMoneyButtonOnModal() throws Exception {
        otpModal.authenticateWithOTP();
        verifyAddContactSuccessModal();
        waitForElementToPresentAndDisplayed(requestMoneyButton, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(requestMoneyButton);
        List<JSONObject> emtContactList = emtContacts.getAddedStatusTransactions();
        moneyRequest.setContactName((String) emtContactList.get(emtContacts.getLastContactIndex()).get(emtContacts.getNameKey()));
        moneyRequest.setContactEmail((String) emtContactList.get(emtContacts.getLastContactIndex()).get(emtContacts.getEmailKey()));
    }

    @Override
    public void verifyNewAddedEMTRecipientCardOnETransfer() throws Exception {
        List<JSONObject> contactList = emtContacts.getAddedStatusTransactions();
        List<WebElement> recipientCardLst = findElementsBy(recipientCardXpath);
        Boolean isDigitFlag, isCardFound = false;
        String imageSrcName = "";
        String recipientName = (String) contactList.get(emtContacts.getLastContactIndex()).get(emtContacts.getNameKey());
        String recipientEmail = (String) contactList.get(emtContacts.getLastContactIndex()).get(emtContacts.getEmailKey());
        for (WebElement recipientCard : recipientCardLst) {
            scrollToElement(recipientCard);
            WebElement logo = recipientCard.findElement(recipientCardLogoXpath);
            Assert.assertTrue(logo.isDisplayed(), String.format("Recipient Logo '%s' is expected " + "but not displayed", recipientCardLogoXpath));
            String logoSrc = logo.getAttribute("src");
            String recipientCardTxt = replaceNBSP(recipientCard.getText());
            if (recipientCardTxt.contains(recipientName) && recipientCardTxt.contains(recipientEmail)) {
                Logger.logComment(String.format("Verifying for '%s' recipient Name", recipientName));
                isDigitFlag = Character.isDigit(recipientName.charAt(0));
                if (isDigitFlag) imageSrcName = digitImageSrc;
                else imageSrcName = StringUtils.capitalize(recipientName).charAt(0) + ".svg";
                Assert.assertTrue(logoSrc.contains(imageSrcName), String.format("'%s' image src not as expected '%s'", logoSrc, imageSrcName));
                isCardFound = true;
                break;
            }
        }
        Assert.assertTrue(isCardFound, String.format("'%s' Recipient Card not found on UI", recipientName));
        Logger.logComment(String.format("Validating Img Src: '%s'", imageSrcName));
    }

    @Override
    public void clickOnEditYourEMTEmailAddress() throws Exception {
        waitForElementToPresentAndDisplayed(editEmailAddressXpath, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(editEmailAddressXpath);
    }

    @Override
    public void verifyEditEmailAddressModal() throws Exception {
        Modal editEmailAddressModal = new Modal(editEmailAddressModalXpath);
        String modalTitle = editEmailAddressModal.getModalTileOrBodyText(editEmailAddressModalTitleXpath, AutomationData.WAIT_TIME_60S).trim();
        Assert.assertEquals(modalTitle, LocaleWeb.ETransfer.editYourEmailAddressTitle, String.format("'%s' expected Title not matching actual '%s'", LocaleWeb.ETransfer.editYourEmailAddressTitle, modalTitle));
        String modalContent = editEmailAddressModal.getModalTileOrBodyText(editEmailAddressModalContentXpath, AutomationData.WAIT_TIME_60S);
        Assert.assertTrue(modalContent.contains(LocaleWeb.ETransfer.editYourEmailAddressTxt), String.format("'%s' expected Txt not in actual '%s'", LocaleWeb.ETransfer.editYourEmailAddressTxt, modalContent));
        Assert.assertTrue(modalContent.contains(LocaleWeb.ETransfer.editYourEmailAddressTxt2), String.format("'%s' expected Txt not in actual '%s'", LocaleWeb.ETransfer.editYourEmailAddressTxt, modalContent));
        waitForElementToPresentAndDisplayed(yourEmailLabelXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(fdcEditInputEmailXpath, inputEditEmailXpath), AutomationData.WAIT_TIME_60S);
        WebElement inputEmail = editEmailAddressModal.getElementFromModal(inputEditEmailXpath, AutomationData.WAIT_TIME_60S);
        String registeredEmail = eTransfer.getEmtEmailAddress();
        Logger.logComment(String.format("Verifying ETransfer Email Address contains expected text '%s'", registeredEmail));
        String existingVal = inputEmail.getAttribute("value");
        Assert.assertEquals(existingVal, registeredEmail, String.format("'%s' expected Email not same as actual '%s'", registeredEmail, existingVal));
        waitForElementToPresentAndDisplayed(updateEmailButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(cancelButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(closeButtonXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void verifyEditEmailModalSB() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(editEmailAddressModalXpath,AutomationData.WAIT_TIME_5S);
        Logger.logAction("Checking the content of Edit Email address modal");
        common.verifyTextByLocatorAndExpectedText(editEmailAddressModalTitleXpath,LocaleWeb.ETransfer.editYourEmailModalTitle);
        common.verifyTextByLocatorAndExpectedText(editEmailAddressModalBodyTxtXpath,LocaleWeb.ETransfer.editYourEmailModalBodyTxt);
        //Checking for the Legal name and Trade name input radio buttons on the modal
        String legalName = BOS_getEMTProfile.getBusinessLegalName();
        String tradeName = BOS_getEMTProfile.getBusinessTradeName();
        //Checking the other elements on Modal depending on Legal Name and Trade Name
        if(legalName.equals(tradeName)){
                Logger.logComment("Profile does have a Trade Name which is equal to Legal Name");
                common.verifyTextByLocatorAndExpectedText(messageForOnlyLegalNameOnModalXpath,LocaleWeb.ETransfer.messageForOnlyLegalNameOnModal);
                common.verifyTextByLocatorAndExpectedText(legalNameXpath,legalName);
        } else {
            Logger.logComment("Checking for the Trade Name if it is available for the Profile and matches with the Legal Name");
            if(tradeName.isEmpty()){
                Logger.logComment("Profile does not have a Trade Name");
                common.verifyTextByLocatorAndExpectedText(noTradeNameMessageXpath,LocaleWeb.ETransfer.noTradeNameMessage);
                }
            Logger.logComment("Legal Name and Trade name for the Profile are different");
            common.verifyTextByLocatorAndExpectedText(legalNameRadioButtonTxtXpath, legalName);
            common.verifyTextByLocatorAndExpectedText(tradeNameRadioButtonTxtXpath, tradeName);
            }
        }

    @Override
    public void clearEditYourEMTEmailAddress() throws Exception {
        ElementInLineErrors inputEmail = new ElementInLineErrors(new ByChained(editEmailAddressModalXpath, fdcEditInputEmailXpath));
        findElementBy(new ByChained(editEmailAddressModalXpath, fdcEditInputEmailXpath, inputEditEmailXpath)).click();
        inputEmail.wipeOutText(inputEditEmailXpath, AutomationData.WAIT_TIME_60S);
        inputEmail.sendTab(inputEditEmailXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void enterEditYourEMTEmailAddress(String email) throws Exception {
        ElementInLineErrors inputEmail = new ElementInLineErrors(new ByChained(editEmailAddressModalXpath, fdcEditInputEmailXpath));
        findElementBy(new ByChained(editEmailAddressModalXpath, inputEditEmailXpath)).click();
        inputEmail.wipeOutText(inputEditEmailXpath, AutomationData.WAIT_TIME_60S);
        inputEmail.sendTextToInput(inputEditEmailXpath, email, AutomationData.WAIT_TIME_60S);
        eTransfer.setEmtEmailAddress(email);
    }

    @Override
    public void clickOnUpdateEmailButton() throws Exception {
        Modal editEmailAddressModal = new Modal(editEmailAddressModalXpath);
        WebElement updateButton = editEmailAddressModal.getElementFromModal(updateEmailButtonXpath);
        scrollToElement(updateButton);
        updateButton.click();
    }

    @Override
    public void verifyMandatoryYourEMTEmailAddressError() throws Exception {
        ElementInLineErrors inputEmail = new ElementInLineErrors(new ByChained(editEmailAddressModalXpath, fdcEditInputEmailXpath));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.ETransfer.mandatoryEmailAddressErr));
        inputEmail.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyInvalidYourEMTEmailAddressError() throws Exception {
        ElementInLineErrors inputEmail = new ElementInLineErrors(new ByChained(editEmailAddressModalXpath, fdcEditInputEmailXpath));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.ETransfer.invalidEmailAddressErr));
        inputEmail.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }


    @Override
    public void clickOnRequestMoneyButton(int index) throws Exception {
        List<WebElement> expandedRecipientCardLst = findElementsBy(expandedRecipientCardXpath);
        WebElement expandedRecipientCard = expandedRecipientCardLst.get(index);
        String contactName = expandedRecipientCard.findElement(By.xpath(".//div[contains(@class,'contact-name')]")).getAttribute("innerText");
        String contactEmail = expandedRecipientCard.findElement(By.xpath(".//div[contains(@class,'fdc-body2')]")).getAttribute("innerText");
        moneyRequest.setContactName(contactName);
        moneyRequest.setContactEmail(contactEmail);
        scrollToElement(expandedRecipientCard.findElement(requestMoneyBtnXpath));
        expandedRecipientCard.findElement(requestMoneyBtnXpath).click();
    }

    @Override
    public void clickOnSendMoneyButton(int index) throws Exception {
        List<WebElement> expandedRecipientCardLst = findElementsBy(expandedRecipientCardXpath);
        WebElement expandedRecipientCard = expandedRecipientCardLst.get(index);
        String contactName = expandedRecipientCard.findElement(By.xpath(".//div[contains(@class,'contact-name')]")).getAttribute("innerText");
        String contactEmail = expandedRecipientCard.findElement(By.xpath(".//div[contains(@class,'fdc-body2')]")).getAttribute("innerText");
        moneyTransfer.setContactName(contactName);
        moneyTransfer.setContactEmail(contactEmail);
        scrollToElement(expandedRecipientCard.findElement(sendMoneyBtnXpath));
        expandedRecipientCard.findElement(sendMoneyBtnXpath).click();
    }

    @Override
    public boolean isReceiveMoney() {
        try {
            return eTransfer.getEMTTransactionType().equalsIgnoreCase(LocaleWeb.ETransfer.receiveMoney);
        } catch (Exception ex) {
            return false;
        }
    }

    @Override
    public void clickOnAddAutoDepositEmail() throws Exception {
        scrollToElement(autoDepositSettingsCardXpath);
        waitForAnElementPresenceToBeLocatedBy(addEmailAutoDepositXpath, AutomationData.WAIT_TIME_60S);
        scrollToElement(addEmailAutoDepositXpath);
        clickElement(addEmailAutoDepositXpath);
    }

    @Override
    public void clickOnAddAutoDepositEmailButtonOnLandingPage() throws Exception {
        scrollToElement(autoDepositSettingsCardXpath);
        waitForElementToPresentAndDisplayed(noAutoDepositImgXpath, AutomationData.WAIT_TIME_60S);
        String actualTxt = findElementBy(autoDepositSettingsCardXpath).getAttribute("innerText");
        Assert.assertTrue(actualTxt.contains(LocaleWeb.ETransfer.notRegisteredForAutoDepositTxt), String.format("'%s' Expected Txt not seen in Actual tile '%s'", LocaleWeb.ETransfer.notRegisteredForAutoDepositTxt, actualTxt));
        Assert.assertTrue(actualTxt.contains(LocaleWeb.ETransfer.letsChangeThatTxt), String.format("'%s' Expected Txt not seen in Actual tile '%s'", LocaleWeb.ETransfer.letsChangeThatTxt, actualTxt));
        waitForAnElementPresenceToBeLocatedBy(addEmailAutoDepositButtonXpath, AutomationData.WAIT_TIME_60S);
        scrollToElement(addEmailAutoDepositButtonXpath);
        common.scrollAndClickElement(addEmailAutoDepositButtonXpath);
    }

    @Override
    public void verifyNoAccountToCreditErrorBanner() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(noSenderAccountBannerXpath, openNewAccountLinkXpath), AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(noSenderAccountBannerXpath, errorIconXpath), AutomationData.WAIT_TIME_60S);
        String actualContent = findElementBy(new ByChained(noSenderAccountBannerXpath, bannerContentXpath)).getAttribute("innerText");
        Logger.logComment(String.format("Verifying '%s' content", LocaleWeb.ETransfer.notSureWhichAccountToCredit));
        Assert.assertTrue(actualContent.contains(LocaleWeb.ETransfer.notSureWhichAccountToCredit), String.format("'%s' Expected Text not seen on the actual Banner content '%s'", LocaleWeb.ETransfer.notSureWhichAccountToCredit, actualContent));
        Logger.logComment(String.format("Verifying '%s' content", LocaleWeb.ETransfer.tellUsAccountForAutoDeposit));
        Assert.assertTrue(actualContent.contains(LocaleWeb.ETransfer.tellUsAccountForAutoDeposit), String.format("'%s' Expected Text not seen on the actual Banner content '%s'", LocaleWeb.ETransfer.tellUsAccountForAutoDeposit, actualContent));
    }

    @Override
    public void verifyOpenAnAccountStateLandingPage() throws Exception {
        waitForElementToPresentAndDisplayed(openAnAccountEmptyStateImageXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(openNewAccountButtonXpath, AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(openAnAccountEmptyStateTitleXpath, AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(openAnAccountEmptyStateBodyXpath, AutomationData.WAIT_TIME_5S);
    }
    @Override
    public void validateEtransferIneligibleDebitActPage() throws Exception{
        waitForElementToPresentAndDisplayed(openAnAccountEmptyStateImageXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(openNewAccountButtonXpath, AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(openAnAccountEmptyStateTitleXpath, AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(openAnAccountEmptyStateBodyXpath, AutomationData.WAIT_TIME_5S);
    }

    @Override
    public void validateEtransferIneligibleCreditActPage() throws Exception{
        waitForElementToPresentAndDisplayed(openANewAccountButtonXpath, AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(sorryCreditCardWontworkXpath, AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(useDebitForMoveMoneyXpath, AutomationData.WAIT_TIME_5S);
        String debitCardInnerText = findElementBy(useDebitForMoveMoneyXpath).getAttribute("innerText").trim();
        Assert.assertTrue(debitCardInnerText.contains(LocaleWeb.ETransfer.useDebitCardForMoveMoney), String.format("Expected text '%s' not seen in the actual text '%s'", LocaleWeb.ETransfer.useDebitCardForMoveMoney, debitCardInnerText));
        Logger.logComment(String.format("Verifying the text '%s' on E-Transfer Error Screen", debitCardInnerText));
    }

    @Override
    public void verifyErrorStateLandingPage(List<String> expectedContentList) throws Exception {
        waitForElementToPresentAndDisplayed(errorImageXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(backToETransferButtonXpath, AutomationData.WAIT_TIME_5S);
        String buttonTxt = findElementBy(backToETransferButtonXpath).getAttribute("innerText").trim();
        Assert.assertEquals(buttonTxt, LocaleWeb.ETransfer.backToETransfer, String.format("'%s' expected link text not seen on E-Transfer Error Screen back link'%s'", LocaleWeb.ETransfer.backToETransfer, buttonTxt));
        String errorPageContent = replaceNBSP(findElementBy(errorPageXpath).getAttribute("innerText")).trim();
        expectedContentList.forEach(label -> {
            Logger.logComment(String.format("Verifying the text '%s' on E-Transfer Error Screen", label));
            Pattern pattern = Pattern.compile(label);
            boolean stringContainsFnd = pattern.matcher(errorPageContent).find();
            Assert.assertTrue(stringContainsFnd, String.format("'%s' expected text not seen on E-Transfer Error Screen '%s'", label, errorPageContent));
        });
    }

    @Override
    public void verifyMandatoryNameInLineError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(nameFieldXpath);
        scrollToElement(new ByChained(nameFieldXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.ETransfer.nameRequiredErr));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));

        // Checking inline error banners
        ArrayList<By> inlineErrorBanner = new ArrayList<>();
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerXpath);
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerHeadingXpath);
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerContentXpath);
        inlineErrorBanner.add(nameErrorLinkXpath);
        common.verifyErrorBannerWithScrollability(inlineErrorBanner);
        common.verifyElementFocused(nameInputFieldXpath);
    }

    @Override
    public void verifyMandatoryEmailInLineError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(emailFieldXpath);
        scrollToElement(new ByChained(emailFieldXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.ETransfer.emailRequiredErr));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));

        // Checking inline error banners
        ArrayList<By> inlineErrorBanner = new ArrayList<>();
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerXpath);
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerHeadingXpath);
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerContentXpath);
        inlineErrorBanner.add(emailErrorLinkXpath);
        common.verifyErrorBannerWithScrollability(inlineErrorBanner);
        common.verifyElementFocused(emailInputFieldXpath);
    }

    @Override
    public void verifySpecialCharNameInLineError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(nameFieldXpath);
        scrollToElement(new ByChained(nameFieldXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.ETransfer.specialCharNameErr));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));

        // Checking inline error banners
        ArrayList<By> inlineErrorBanner = new ArrayList<>();
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerXpath);
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerHeadingXpath);
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerContentXpath);
        inlineErrorBanner.add(nameSpecialErrorLinkXpath);
        common.verifyErrorBannerWithScrollability(inlineErrorBanner);
        common.verifyElementFocused(nameInputFieldXpath);
    }

    @Override
    public void verifySpecialCharEmailInLineError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(emailFieldXpath);
        scrollToElement(new ByChained(emailFieldXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.ETransfer.specialCharEmailErr));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));

        // Checking inline error banners
        ArrayList<By> inlineErrorBanner = new ArrayList<>();
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerXpath);
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerHeadingXpath);
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerContentXpath);
        inlineErrorBanner.add(emailSpecialErrorLinkXpath);
        common.verifyErrorBannerWithScrollability(inlineErrorBanner);
        common.verifyElementFocused(emailInputFieldXpath);
    }

    @Override
    public void verifyDuplicateRecipientNameErrorBanner() throws Exception {
        ArrayList<String> takeOverValues = new ArrayList<>();
        takeOverValues.add("EMT/B/107");
        takeOverValues.add(LocaleWeb.ETransfer.someThingNotRight);
        takeOverValues.add(LocaleWeb.ETransfer.contactNameAlreadyExist);
        verifyRecipientErrorBanner(takeOverValues);
    }

    @Override
    public void verifyDuplicateRecipientEmailErrorBanner() throws Exception {
        ArrayList<String> takeOverValues = new ArrayList<>();
        takeOverValues.add("EMT/B/108");
        takeOverValues.add(LocaleWeb.ETransfer.someThingNotRight);
        takeOverValues.add(LocaleWeb.ETransfer.contactEmailAlreadyExist);
        verifyRecipientErrorBanner(takeOverValues);
    }

    private void verifyRecipientErrorBanner(ArrayList<String> expectedErrorList) throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(recipientBannerError, errorIconXpath), AutomationData.WAIT_TIME_60S);
        String actualContent = findElementBy(new ByChained(recipientBannerError, bannerContentXpath)).getAttribute("innerText");
        expectedErrorList.forEach(label -> {
            Logger.logComment(String.format("Verifying the Receipt Banner value '%s' in content", label));
            Assert.assertTrue(actualContent.contains(label), String.format("'%s' Expected Receipt Banner value not seen in actual content '%s'", label, actualContent));
        });
    }

    /**
     * Private method to search record on Landing Page
     *
     * @param email
     * @param accountName
     * @param accountNumber
     * @param status
     * @return boolean - true/false
     */
    private boolean isAutoDepositSeenOnLandingPage(String email, String accountName, String accountNumber, String status) throws Exception {
        waitForElementToPresentAndDisplayed(autoDepositSettingsCardXpath, AutomationData.WAIT_TIME_60S);
        scrollToElement(autoDepositSettingsCardXpath);
        List<WebElement> autoDepositItems = findElementsBy(appAutoDepositItemXpath);
        for (WebElement autoDepositItem : autoDepositItems) {
            scrollToElement(autoDepositItem);
            String autoDepositItemContent = replaceNBSP(autoDepositItem.findElement(By.xpath("./div")).getAttribute("innerText"));
            Logger.logComment("Content on Auto Deposit tile: " + autoDepositItemContent);
            if (autoDepositItemContent.contains(email)) {
                Logger.logComment(String.format("Verifying auto Deposit Section '%s'", email));
                Assert.assertTrue(autoDepositItemContent.contains(email), String.format("'%s' does not contain '%s' ", autoDepositItemContent, email));
                String depositTxt = String.format(LocaleWeb.ETransfer.depositIntoTxt, accountName, accountNumber);
                Logger.logComment(String.format("Verifying auto Deposit Section '%s'", depositTxt));
                Assert.assertTrue(autoDepositItemContent.contains(depositTxt), String.format("'%s' does not contain '%s' ", autoDepositItemContent, depositTxt));
                if (status.equalsIgnoreCase(LocaleWeb.ETransfer.pending)) {
                    WebElement elementIcon = autoDepositItem.findElement(infoIconXpath);
                    elementIcon.click();
                    scrollToElement(autoDepositItem.findElement(infoBannerContentXpath));
                    String infoBannerContent = replaceNBSP(autoDepositItem.findElement(infoBannerContentXpath).getAttribute("innerText"));
                    String expectedTxt = String.format(LocaleWeb.ETransfer.pendingAutoDepositInfoTxt, email, accountName, accountNumber);
                    Logger.logComment(String.format("Verifying auto Deposit Section '%s'", expectedTxt));
                    Logger.logComment(String.format("Actual Txt '%s'", infoBannerContent));
                    Assert.assertTrue(infoBannerContent.contains(expectedTxt), String.format("'%s' does not contain '%s' ", infoBannerContent, expectedTxt));
                    scrollToElement(autoDepositItem.findElement(infoBannerCloseBtnXpath));
                    autoDepositItem.findElement(infoBannerCloseBtnXpath).click();
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public void verifyEmptyEMTLandingPage() throws Exception {
        waitForElementToPresentAndDisplayed(eTransferEmptyContactsPageXpath, AutomationData.WAIT_TIME_60S);

        waitForElementToPresentAndDisplayed(new ByChained(eTransferEmptyContactsPageXpath, eTransferEmptyContactButtonXpath), AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(eTransferEmptyHistoryXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(eTransferEmptyAutoDepositXpath, AutomationData.WAIT_TIME_60S);

        common.checkImageElementOnScreen(new ByChained(eTransferEmptyAutoDepositXpath, eTransferEmptyAutoDepositImgXpath));
        common.checkImageElementOnScreen(new ByChained(eTransferEmptyContactsPageXpath, eTransferEmptyContactImgXpath));
        common.checkImageElementOnScreen(new ByChained(eTransferEmptyHistoryXpath, eTransferEmptyHistoryImgXpath));

        String emptyContactTxt = findElementBy(eTransferEmptyContactsPageXpath).getAttribute("innerText");
        String emptyHistoryTxt = findElementBy(eTransferEmptyHistoryXpath).getAttribute("innerText");
        String emptyAutoDepositTxt = findElementBy(eTransferEmptyAutoDepositXpath).getAttribute("innerText");

        Logger.logComment(String.format("Verifying '%s' text on Contact portion of Landing page", LocaleWeb.ETransfer.letsChangeThatTxt));
        Assert.assertTrue(emptyContactTxt.contains(LocaleWeb.ETransfer.letsChangeThatTxt), String.format("Expected text '%s' not seen in the actual text '%s'", LocaleWeb.ETransfer.letsChangeThatTxt, emptyContactTxt));

        Logger.logComment(String.format("Verifying '%s' text on Contact portion of Landing page", LocaleWeb.ETransfer.youHaventAddedAnyContact));
        Assert.assertTrue(emptyContactTxt.contains(LocaleWeb.ETransfer.youHaventAddedAnyContact), String.format("Expected text '%s' not seen in the actual text '%s'", LocaleWeb.ETransfer.youHaventAddedAnyContact, emptyContactTxt));

        Logger.logComment(String.format("Verifying '%s' text on History portion of Landing page", LocaleWeb.ETransfer.goOnMakeHistory));
        Assert.assertTrue(emptyHistoryTxt.contains(LocaleWeb.ETransfer.goOnMakeHistory), String.format("Expected text '%s' not seen in the actual text '%s'", LocaleWeb.ETransfer.goOnMakeHistory, emptyHistoryTxt));
        Logger.logComment(String.format("Verifying '%s' text on History portion of Landing page", LocaleWeb.ETransfer.onceYouSendInteracItWillShow));
        Assert.assertTrue(emptyHistoryTxt.contains(LocaleWeb.ETransfer.onceYouSendInteracItWillShow), String.format("Expected text '%s' not seen in the actual text '%s'", LocaleWeb.ETransfer.onceYouSendInteracItWillShow, emptyHistoryTxt));

        Logger.logComment(String.format("Verifying '%s' text on AutoDeposit portion of Landing page", LocaleWeb.ETransfer.youHaventRegisteredForAutoDeposit));
        Assert.assertTrue(emptyAutoDepositTxt.contains(LocaleWeb.ETransfer.youHaventRegisteredForAutoDeposit), String.format("Expected text '%s' not seen in the actual text '%s'", LocaleWeb.ETransfer.youHaventRegisteredForAutoDeposit, emptyAutoDepositTxt));
        Logger.logComment(String.format("Verifying '%s' text on AutoDeposit portion of Landing page", LocaleWeb.ETransfer.letsChangeThatTxt));
        Assert.assertTrue(emptyAutoDepositTxt.contains(LocaleWeb.ETransfer.letsChangeThatTxt), String.format("Expected text '%s' not seen in the actual text '%s'", LocaleWeb.ETransfer.letsChangeThatTxt, emptyAutoDepositTxt));
    }

    @Override
    public void verifyContentOnETransferLandingPageSBCreditCard() throws Exception {
        Logger.logAction("Verifying the Content on ETransfer Landing Page for SB Credit Card Login");
        //Page-Title
        waitForAnElementPresenceToBeLocatedBy(eTransferPageTitleXpath,AutomationData.WAIT_TIME_20S);
        accountSummary.verifyTextByLocatorAndExpectedText(eTransferPageTitleXpath,LocaleWeb.ReceiveMoney.interacLabel);
        //Body-Header-Text
        waitForAnElementPresenceToBeLocatedBy(sorryCreditCardWontworkXpath,AutomationData.WAIT_TIME_10S);
        accountSummary.verifyTextByLocatorAndExpectedText(sorryCreditCardWontworkXpath,LocaleWeb.Globals.sorryCreditCardLoginWontWork);
        //Body-Text
        waitForAnElementPresenceToBeLocatedBy(debitSalesBodyTxt,AutomationData.WAIT_TIME_10S);
        accountSummary.verifyTextByLocatorAndExpectedText(debitSalesBodyTxt,LocaleWeb.AccountTransfers.debitSalesMessageTxt);
        //Open an account
        waitForAnElementPresenceToBeLocatedBy(openANewAccountButtonXpath,AutomationData.WAIT_TIME_10S);
        accountSummary.verifyTextByLocatorAndExpectedText(openANewAccountButtonXpath,LocaleWeb.AccountTransfers.openAnAccountTxt);
    }

    @Override
    public void verifyContentOfETransferLandingPage() throws Exception {
        Logger.logAction("Verifying the Content on ETransfer Landing Page");
        waitForAnElementPresenceToBeLocatedBy(eTransferPageXpath,AutomationData.WAIT_TIME_20S);
        if(isElementExistsOnScreenBy(backToAccountsListLinkXpath, AutomationData.WAIT_TIME_20S)){
            Assert.fail("Full page error is displayed for Interac e-Transfer Landing page");
        } else {
            //Page-Title
            waitForAnElementPresenceToBeLocatedBy(eTransferPageTitleXpath,AutomationData.WAIT_TIME_20S);
            accountSummary.verifyTextByLocatorAndExpectedText(eTransferPageTitleXpath,LocaleWeb.ReceiveMoney.interacLabel);
            //Empty State Body Text
            waitForAnElementPresenceToBeLocatedBy(eTransferEmptyStateTxt,AutomationData.WAIT_TIME_10S);
            accountSummary.verifyTextByLocatorAndExpectedText(eTransferEmptyStateTxt,LocaleWeb.AutoDeposit.emptyStateTitleText);
            //Register text
            waitForAnElementPresenceToBeLocatedBy(eTransferRegisterTxt,AutomationData.WAIT_TIME_10S);
            accountSummary.verifyTextByLocatorAndExpectedText(eTransferRegisterTxt,LocaleWeb.AutoDeposit.registerLabel);
        }
    }

    /**
     * Verify the error message when the user has no account to Debit or Credit
     * @throws Exception
     */
    @Override
    public void verifySBNoCreditDebitError() throws Exception {
        Logger.logAction("Verifying the error message when user is registered to EMT but has no eligible Credit or debit privilege");
            if(BOS_getEMTProfile.getRegisteredEmailAddress()!= null) {
                Logger.logComment("SB card registered to EMT and verifying the error message.");
                waitForElementToLoadBy(openANewAccountButtonXpath, AutomationData.WAIT_TIME_30S);
                common.verifyTextByContainText(LocaleWeb.ETransfer.letsStartFromBeginning);
                common.verifyTextByContainText(LocaleWeb.ETransfer.sorryIneligibleInterac);
                common.verifyTextByContainText(LocaleWeb.ETransfer.visitBranch);
                common.verifyTextByContainText(LocaleWeb.ETransfer.openAnAcct);
                clickElement(openANewAccountButtonXpath);
                verifyLinkOnNewWindow(LocaleWeb.Globals.openAnAccountLinkSB);
            }
            else {
                Assert.fail("SB card not registered to EMT");
            }
    }

    /**
     * Verify error when user has no eligible account to Send Money
     * @throws Exception
     */
    @Override
    public void verifySBNoAccountToDebitError() throws Exception {
        Logger.logAction("Verifying the error message when there is no account to Debit");
            if(BOS_getEMTProfile.getRegisteredEmailAddress()!= null) {
                Logger.logComment("SB card registered to EMT and verifying the error message.");
                waitForElementToPresentAndDisplayed(new ByChained(noSenderAccountBannerXpath, openNewAccountLinkXpath), AutomationData.WAIT_TIME_60S);
                waitForElementToPresentAndDisplayed(new ByChained(noSenderAccountBannerXpath, errorIconXpath), AutomationData.WAIT_TIME_60S);
                verifyInnerText(bannerContentXpath,LocaleWeb.ETransfer.hmmThatWontWork);
                verifyInnerText(bannerContentXpath,LocaleWeb.ETransfer.sorryIneligibleInterac);
                verifyInnerText(bannerContentXpath,LocaleWeb.ETransfer.visitBranchSetupSendAccts);
                clickElement(openNewAccountLinkXpath);
                verifyLinkOnNewWindow(LocaleWeb.Globals.openAnAccountLinkSB);
            }
            else {
                Assert.fail("SB card not registered to EMT");
            }
    }
}
package com.quantum.steps.ui.manageCard;

import com.quantum.interfaces.ManageCardInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.entitlements.BOS_Entitlements;
import com.quantum.steps.api.bos.manageCards.BOS_ManageCards;
import com.quantum.steps.ui.globals.freddy.*;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.regex.Pattern;

public abstract class ManageCardBase extends PageObject_Base implements ManageCardInterface {

    private static final By accountDetailsTextXpath = By.xpath(String.format("//a[contains(.,\"%s\")]", LocaleWeb.ManageCard.backToAccountDetailsLink));
    private static final By lockUnlockCardParentTileXpath = By.xpath("//*[starts-with(@id,'manage-card-lock-card-tile')]");
    private static final By lockUnlockCardParentTileContentXpath = By.xpath("//*[starts-with(@id,'manage-card-lock-card-tile')]");
    private static final By lockCardTileXpath = By.xpath(String.format("//*[starts-with(@id,'manage-card-lock-card-tile')]//*[contains(text(),'%s')]", LocaleWeb.ManageCard.lckYourCard));
    private static final By unlockCardTileXpath = By.xpath(String.format("//*[starts-with(@id,'manage-card-lock-card-tile')]//*[contains(text(),'%s')]", LocaleWeb.ManageCard.unLckYourCard));
    private static final By missingCardBannerXpath = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.ManageCard.missingBannerRgt));
    private static final By manageCardTextXpath = By.xpath(String.format("//h2[contains(text(),'%s')]", LocaleWeb.ManageCard.manageCard));
    private static final By accountOptionsTextXpath = By.xpath(String.format("//h2[contains(text(),'%s')]", LocaleWeb.ManageCard.accountOptions));
    private static final By replaceCardHdrXpath = By.xpath(String.format("//*[starts-with(@id,'manage-damaged-card-tile')]//*[contains(text(),'%s')]", LocaleWeb.ManageCard.damagedCard));
    private static final By lostStolenCardTileXpath = By.xpath(String.format("//*[starts-with(@id,'manage-lost-or-stolen-card-tile')]//*[contains(text(),'%s')]", LocaleWeb.ManageCard.lostStolenCardHdr));
    private static final By lostStolenTileContentXpath = By.xpath("//*[starts-with(@id,'manage-lost-or-stolen-card-tile')]");
    private static final By changeYourPINTileXpath = By.xpath(String.format("//*[starts-with(@id,'manage-reset-cc-pin-tile')]//*[contains(text(),'%s')]", LocaleWeb.ManageCard.changeYourPIN));
    private static final By damagedCardTileXpath = By.xpath(String.format("//*[starts-with(@id,'manage-damaged-card-tile')]//*[contains(text(),'%s')]", LocaleWeb.ManageCard.damagedCard));
    private static final By damagedCardTileContentXpath = By.xpath("//*[starts-with(@id,'manage-damaged-card-tile')]");
    private static final By thirdCardTileXpath = By.xpath("((//app-manage-credit-card//fdc-card)[3]//p)[2]");
    //XPath and ID for locking and unlocking
    private static final By lockCardButtonXpath = By.xpath("//fdc-button[starts-with(@id,'lcc-lock-card')]//button");
    private static final By unlockButtonXpath = By.xpath("//fdc-button[starts-with(@id,'ucc-lock-card')]//button");
    private static final By unlockPinInputXpath = By.xpath("//*[starts-with(@id,'manage-card-ucc-fdc-input-input')]");
    private static final By bannerXpath = By.xpath("//app-credit-card-lock-banner//fdc-notification-banner/div");
    private static final By bannerCloseButtonXpath = By.xpath(".//*[contains(@class,'alert-close')]");
    private static final By lckButtonSpinnerXpath = By.xpath("//*[starts-with(@id,'lcc-lock-card-spinner')]");
    private static final By unlckButtonSpinnerXpath = By.xpath("//*[starts-with(@id,'ucc-lock-card-spinner')]");
    private static final By lckUnlckToggleXpath = By.xpath("//*[starts-with(@id,'manage-card-lock-switch') and @type='checkbox']");
    private static final By lckCardExitButtonXpath = By.xpath("//*[starts-with(@id,'lcc-exit')]");
    private static final By unlckCardExitButtonXpath = By.xpath("//*[starts-with(@id,'ucc-exit')]");
    private static final By lckCardModalXpath = By.xpath("//fdc-modal[starts-with(@id,'lcc-modal')]");
    private static final By unlckCardModalXpath = By.xpath("//fdc-modal[starts-with(@id,'manage-card-ucc-modal')]");
    private static final By bannerSuccessIconXpath = By.xpath(".//*[@class='icon notification-icon medium success-green']");
    private static final By bannerErrorIconXpath = By.xpath(".//*[@class='icon notification-icon medium error-red']");
    //ID for Replace/Stolen Card
    private static final By calendarButton = By.xpath("//*[@class='icon blue medium calendar']");
    private static final By lostCardXpath = By.xpath(String.format("//label[contains(text(),'%s')]", LocaleWeb.ManageCard.lostTxt));
    private static final By stolenCardXpath = By.xpath(String.format("//label[contains(text(),'%s')]", LocaleWeb.ManageCard.stolenTxt));
    private static final By pinCompromisedYesXpath = By.xpath(String.format("//label[contains(text(),'%s')]", LocaleWeb.ManageCard.yesTxt));
    private static final By pinCompromisedNoXpath = By.xpath(String.format("//label[contains(text(),'%s')]", LocaleWeb.ManageCard.noTxt));
    private static final By timeSelectDropDownXpath = By.xpath("//fdc-dropdown[starts-with(@id,'lost-or-stolen-tp-id')]//select");
    private static final By timeSelectedXpath = By.xpath("//fdc-dropdown[starts-with(@id,'lost-or-stolen-tp-id')]//*[@selected='true']");
    private static final By dateSelectedXpath = By.xpath("//*[@formcontrolname='dateDiscovered']//input[@type='text']");
    private static final By overThePhoneXpath = By.xpath("//*[contains(@class,'alert-notification alert-danger ')]");
    private static final By diffAddressCheckBoxXpath = By.xpath("//fdc-checkbox-refresh[@name='checkbox']//input[starts-with(@class,'checkbox-input block')]");
    private static final By disabledCheckDetailsButtonXpath = By.xpath("//*[starts-with(@id,'takeover-primary-button')]//button");
    private static final By replaceYourLostCardImgXpath = By.xpath("//*[@alt='card holder image']");
    private static final By replaceYourLostCardContentXpath = By.xpath("//app-report-card-details//*[@class='fdc-body1']");
    private static final By pinCompromisedInfoXpath = By.xpath("//*[starts-with(@id,'report-details-info-ariaDescribedby-btn')]");
    private static final By pinCompromisedTextXpath = By.xpath("//*[@id='report-details-info']");
    private static final By addressXpath = By.xpath("//*[starts-with(@id,'manage-lost-or-stolen-address')]/p");
    private final String detailsViewDateKey = "detailsViewDateKey";
    private final String dateKey = "dateKey";
    private final String timeSelectedKey = "timeSelectedKey";
    private final String detailsTimeSelectedKey = "detailsTimeSelectedKey";
    private final String isCardLostOrStolenKey = "cardLostOrStolenKey";
    private final String isPinCompromisedKey = "pinCompromisedKey";
    private final String addressKey = "addressKey";
    private final String isCardLockedKey = "isCardLockedKey";
    private static final By radioGroupReasonXpath = By.xpath("//*[@formcontrolname='radioReason']");
    private static final By radioGroupPINXpath = By.xpath("//*[@formcontrolname='radioPin']");
    private static final By dateDiscoveredXpath = By.xpath("//*[@formcontrolname='dateDiscovered']");
    private static final By timeDiscoveredXpath = By.xpath("//*[@formcontrolname='timeDiscovered']");
    private static final By dateInputXpath = By.xpath("//input[@type='text']");
    private static final By dateDiscoveredInputXpath = By.xpath("//*[@formcontrolname='dateDiscovered']//input[@type='text']");
    //ID for Damaged Card
    private static final By dmgCrdReplaceCardButtonXpath = By.xpath(String.format("//*[starts-with(@id,'rcc-modal')]//*[contains(text(),'%s')]", LocaleWeb.ManageCard.dmgCrdReplaceCardButton));
    private static final By dmgCrdExitButtonXpath = By.xpath(String.format("//*[starts-with(@id,'rcc-modal')]//*[contains(text(),'%s')]", LocaleWeb.ManageCard.dmgCrdExitButton));
    private static final By replaceDamageCardModalXpath = By.xpath("//app-replace-damaged-card//fdc-modal[starts-with(@id,'rcc-modal')]");
    private static final By dmgCrdDropDownXpath = By.xpath("//*[starts-with(@id,'rcc-modal')]//*[@class='alternate-address']");
    private static final By dmgCrdDropDownExpandedXpath = By.xpath("//*[starts-with(@id,'rcc-modal')]//*[@class='alternate-address']//*[@aria-expanded='true']");
    //ID for Change Your PIN
    private static final By deActivatedXpath = By.xpath("//*[contains(text(),\"" + LocaleWeb.ManageCard.deActivatedCardTxt + "\")]");
    private static final By actualAddressXpath = By.xpath("//app-report-card-checking-details//div[5]");
    private static final By changePINDisabledTileContent = By.xpath(String.format("//*[starts-with(@id,'manage-cards-tab')]//*[contains(text(),'%s')]/ancestor::fdc-card//div[contains(@class,'bmo-container')]", LocaleWeb.ManageCard.changeYourPIN));
    private static final By invalidSecurityCodeBannerXpath = By.xpath(".//fdc-notification-banner");
    public Takeover takeover = new Takeover(GlobalsWeb.takeoverDivBy, 3);
    public static By takeoverEditButtonBy = By.xpath("//*[contains(@id,'takeover-secondary-button')]//button");

    public static By clickToPayTile = By.xpath("//*[starts-with(@id,'manage-click-to-pay-tile')]");
    //id for CC_Activation tile  //TODO -- CC_Activation
    private static final By ccActivationTileId = By.xpath("//*[contains(@id,'manage-credit-card-activation-tile')]");
    private static final By ccActivationTileHeaderXpath = By.xpath("//*[contains(@id,'manage-credit-card-activation-tile')]//p");
    private static final By ccActivationTileTextEligibleCardXpath = By.xpath("(//*[contains(@id,'manage-credit-card-activation-tile')]//p)[2]");
    private static final By getCcActivationTileAMLErrBrnchLctrXpath = By.xpath(String.format("//*[contains(@id,'manage-credit-card-activation-tile')]//a"));
    //Cancel Employee Card:
    private static final By cancelEmployeeCardTile = By.xpath(String.format("//button//p[contains(text(),\"%s\")]", LocaleWeb.ManageCard.cancelEmployeeCardTile));
    private static final By cancelEmployeeCardTileDesc = By.xpath(String.format("//button//p[contains(text(),\"%s\")]", LocaleWeb.ManageCard.cancelEmployeeCardTileDesc));
    private static final By pageTitle = By.xpath("//h1[contains(@class,'page-title')]");

    //Setup an Employee Creditcard
    private static final By setupEmployeeCCTile = By.xpath(String.format("//button//p[contains(text(),\"%s\")]", LocaleWeb.ManageCard.setupEmployeeCardTile));
    private static final By setupEmployeeCCTileDesc = By.xpath(String.format("//button//p[contains(text(),\"%s\")]", LocaleWeb.ManageCard.setupEmployeeCarTileDesc));

    //Manage Cash advance Preference:
    private static final By manageCashAdvTile = By.xpath(String.format("//button//p[contains(text(),\"%s\")]", LocaleWeb.ManageCard.manageCashAdvanceTile));
    private static final By manageCashAdvTileDesc = By.xpath(String.format("//button//p[contains(text(),\"%s\")]", LocaleWeb.ManageCard.manageCashAdvanceTileDesc));
    // Back to Account details
    private static final By backToAccountDetailsLink = By.xpath(String.format("//span[contains(text(),\"%s\")]", LocaleWeb.ManageCard.backToAccountDetailsLink));

    @Override
    public void verifyLockYourCardTile() throws Exception {
        waitForElementToPresentAndDisplayed(lockUnlockCardParentTileXpath, AutomationData.WAIT_TIME_20S);
        WebElement lckTileText = findElementBy(lockUnlockCardParentTileXpath);
        Assert.assertTrue(lckTileText.getText().contains(LocaleWeb.ManageCard.lckYourCard), String.format(
                "Actual Text '%s' does not contain expected Text '%s'", lckTileText.getText(), LocaleWeb.ManageCard.lckYourCard));
        if (getEnabledTileStatus(LocaleWeb.ManageCard.lckYourCard)) {
            common.verifyTextByContainText(LocaleWeb.ManageCard.lckYourCardTxt);
        }
    }

    @Override
    public void verifyUnLockYourCardTile() throws Exception {
        waitForElementToPresentAndDisplayed(lockUnlockCardParentTileXpath, AutomationData.WAIT_TIME_30S);
        WebElement unlckTileText = findElementBy(lockUnlockCardParentTileXpath);
        Assert.assertTrue(unlckTileText.getText().contains(LocaleWeb.ManageCard.unLckYourCard), String.format(
                "Actual Text '%s' does not contain expected Text '%s'", unlckTileText.getText(), LocaleWeb.ManageCard.unLckYourCard));
        if (getEnabledTileStatus(LocaleWeb.ManageCard.unLckYourCard)) {
            Assert.assertTrue(unlckTileText.getText().contains(LocaleWeb.ManageCard.unLckYourCardTxt), String.format(
                    "Actual Text '%s' does not contain expected Text '%s'", unlckTileText.getText(), LocaleWeb.ManageCard.unLckYourCardTxt));
        }
    }

    @Override
    public void waitForManageCardTabToLoad() throws Exception {
        waitForElementToPresentAndDisplayed(manageCardTextXpath, AutomationData.WAIT_TIME_60S);
        String cardPartialTxt = getLast4Characters(AutomationData.getLinkedCardNumberToClick());
        By creditCardNumber = By.xpath(String.format("//*[contains(text(),'%s')]", cardPartialTxt));
        waitForElementToPresentAndDisplayed(creditCardNumber, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(accountOptionsTextXpath, AutomationData.WAIT_TIME_60S);
        common.verifyPageTitle(LocaleWeb.ManageCard.manageCardHubPageTitle);
    }

    @Override
    public void lockYourCardFromManageCard() throws Exception {
        manageCard.verifyLockModalDetails();
        manageCard.clickOnLockCardButton();
    }

    @Override
    public void unLockYourCardFromManageCard() throws Exception {
        String cvc = AutomationData.getCVC();
        manageCard.verifyUnLockModalDetails();
        manageCard.enterSecurityCodeOnUnlockModal(cvc);
        manageCard.clickOnUnlockCardButton();
        waitForElementToDisappearBy(unlckButtonSpinnerXpath, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void verifyStolenCardBanner() throws Exception {
        common.verifyTextByContainText(LocaleWeb.ManageCard.stolenBannerRgt);
        common.verifyTextByContainText(LocaleWeb.ManageCard.stolenTextRgt);
    }

    @Override
    public void verifyMissingCardBanner() throws Exception {
        common.verifyTextByContainText(LocaleWeb.ManageCard.missingBannerRgt);
        common.verifyTextByContainText(LocaleWeb.ManageCard.missingTextRgt);
    }

    @Override
    public void verifyLockModalDetails() throws Exception {
        waitForElementToPresentAndDisplayed(lockCardButtonXpath, AutomationData.WAIT_TIME_20S);
        Modal lckModal = new Modal(lckCardModalXpath);
        Logger.logComment(String.format("Verifying on %s txt on Lock Card Modal", LocaleWeb.ManageCard.lckYourCard));
        lckModal.verifyModalContainsTxtByPassedText(LocaleWeb.ManageCard.lckYourCard, AutomationData.WAIT_TIME_20S);
        Logger.logComment(String.format("Verifying on %s txt on Lock Card Modal", LocaleWeb.ManageCard.lckCardModalText));
        lckModal.verifyModalContainsTxtByPassedText(LocaleWeb.ManageCard.lckCardModalText, AutomationData.WAIT_TIME_20S);
        Logger.logComment(String.format("Verifying on %s txt on Lock Card Modal", LocaleWeb.ManageCard.lckCardModalText2));
        lckModal.verifyModalContainsTxtByPassedText(LocaleWeb.ManageCard.lckCardModalText2, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void verifyLockedCardBanner() throws Exception {
        Banner lckBanner = new Banner(bannerXpath);
        waitForElementToPresentAndDisplayed(bannerXpath, AutomationData.WAIT_TIME_60S);
        WebElement banner = findElementBy(bannerXpath);
        String bannerTxt = banner.getText();
        WebElement bannerIcon = lckBanner.getElementFromBanner(bannerSuccessIconXpath, AutomationData.WAIT_TIME_20S);
        Assert.assertTrue(bannerIcon.isDisplayed(), "Success Banner Icon not seen");
        WebElement closeButton = lckBanner.getElementFromBanner(bannerCloseButtonXpath, AutomationData.WAIT_TIME_20S);
        closeButton.click();
        Assert.assertFalse(common.checkElementPresentOrNotAfter(bannerXpath), "Banner found after closing the Banner button was clicked");
        Logger.logComment(String.format("Verifying on %s on Manage Card Tab", LocaleWeb.ManageCard.lckedCardBannerHeader));
        Assert.assertTrue(bannerTxt.contains(LocaleWeb.ManageCard.lckedCardBannerHeader), String.format(
                "Actual Modal Text '%s' does not contain expected Text '%s'", bannerTxt, LocaleWeb.ManageCard.lckedCardBannerHeader));
        Logger.logComment(String.format("Verifying on %s on Manage Card Tab", LocaleWeb.ManageCard.lckedCardBannerText));
        Assert.assertTrue(bannerTxt.contains(LocaleWeb.ManageCard.lckedCardBannerText), String.format(
                "Actual Modal Text '%s' does not contain expected Text '%s'", bannerTxt, LocaleWeb.ManageCard.lckedCardBannerText));
    }

    @Override
    public void verifyUnLockModalDetails() throws Exception {
        waitForElementToLoadBy(unlockPinInputXpath, AutomationData.WAIT_TIME_60S);
        Modal unlckModal = new Modal(unlckCardModalXpath);
        Logger.logComment(String.format("Verifying on %s txt on UnLock Card Modal", LocaleWeb.ManageCard.unLckYourCard));
        unlckModal.verifyModalContainsTxtByPassedText(LocaleWeb.ManageCard.unLckYourCard, AutomationData.WAIT_TIME_20S);
        Logger.logComment(String.format("Verifying on %s txt on UnLock Card Modal", LocaleWeb.ManageCard.unlckCardModalText));
        unlckModal.verifyModalContainsTxtByPassedText(LocaleWeb.ManageCard.unlckCardModalText, AutomationData.WAIT_TIME_20S);
        Logger.logComment(String.format("Verifying on %s txt on UnLock Card Modal", LocaleWeb.ManageCard.unlckCardModalText2));
        unlckModal.verifyModalContainsTxtByPassedText(LocaleWeb.ManageCard.unlckCardModalText2, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void verifyUnLockedCardBanner() throws Exception {
        waitForElementToPresentAndDisplayed(bannerXpath, AutomationData.WAIT_TIME_60S);
        Banner unlckBanner = new Banner(bannerXpath);
        WebElement banner = findElementBy(bannerXpath);
        String bannerTxt = banner.getText();
        WebElement bannerIcon = unlckBanner.getElementFromBanner(bannerSuccessIconXpath, AutomationData.WAIT_TIME_20S);
        Assert.assertTrue(bannerIcon.isDisplayed(), "Success Banner Icon not seen");
        WebElement closeButton = unlckBanner.getElementFromBanner(bannerCloseButtonXpath, AutomationData.WAIT_TIME_20S);
        closeButton.click();
        Assert.assertFalse(common.checkElementPresentOrNotAfter(bannerXpath), "Banner found after closing the Banner button was clicked");
        Logger.logStep("!!UnLock Banner Content: " + bannerTxt);
        Logger.logComment(String.format("Verifying on %s on Manage Card Tab", LocaleWeb.ManageCard.unLckedCardBannerHeader));
        Assert.assertTrue(bannerTxt.contains(LocaleWeb.ManageCard.unLckedCardBannerHeader), String.format(
                "Actual Modal Text '%s' does not contain expected Text '%s'", bannerTxt, LocaleWeb.ManageCard.unLckedCardBannerHeader));
        Logger.logComment(String.format("Verifying on %s on Manage Card Tab", LocaleWeb.ManageCard.unLckedCardBannerText));
        Assert.assertTrue(bannerTxt.contains(LocaleWeb.ManageCard.unLckedCardBannerText), String.format(
                "Actual Modal Text '%s' does not contain expected Text '%s'", bannerTxt, LocaleWeb.ManageCard.unLckedCardBannerText));
    }


    @Override
    public void verifyUnLockedToggleMngCard() throws Exception {
        WebElement toggleStatus = findElementBy(lckUnlckToggleXpath);
        String checkStatus = toggleStatus.getAttribute("checked");
        Logger.logComment(String.format("Verifying Toggle Checked attribute status '%s' is NULL", checkStatus));
        Assert.assertNull(checkStatus, String.format(
                "Lock/UnLock Toggle checked Attribute is expected to be null. Actual status: '%s'", checkStatus));
    }

    @Override
    public void verifyLockedToggleMngCard() throws Exception {
        WebElement toggleStatus = findElementBy(lckUnlckToggleXpath);
        String checkStatus = toggleStatus.getAttribute("checked");
        Logger.logComment(String.format("Verifying Toggle Checked attribute status '%s' is True", checkStatus));
        Assert.assertTrue(checkStatus.equalsIgnoreCase("true"), String.format(
                "Lock/UnLock Toggle status '%s' does not match expected true Status", checkStatus));
    }

    @Override
    public void clickOnExitFromUnlckModal() throws Exception {
        waitForElementToPresentAndDisplayed(unlckCardExitButtonXpath, AutomationData.WAIT_TIME_60S);
        Modal unlckModal = new Modal(unlckCardModalXpath);
        Logger.logComment(String.format("Clicking on %s Button on UnLock Card Modal", unlckCardExitButtonXpath));
        WebElement exitButton = unlckModal.getElementFromModal(unlckCardExitButtonXpath, AutomationData.WAIT_TIME_20S);
        exitButton.click();
    }

    @Override
    public void clickOnExitFromlckModal() throws Exception {
        waitForElementToPresentAndDisplayed(lckCardExitButtonXpath, AutomationData.WAIT_TIME_60S);
        Modal lckModal = new Modal(lckCardModalXpath);
        Logger.logComment(String.format("Clicking on %s Button on Lock Card Modal", lckCardExitButtonXpath));
        WebElement exitButton = lckModal.getElementFromModal(lckCardExitButtonXpath, AutomationData.WAIT_TIME_20S);
        exitButton.click();
    }

    @Override
    public void clickOnLockYourCardTile() throws Exception {
        waitForElementToPresentAndDisplayed(lockCardTileXpath, AutomationData.WAIT_TIME_60S);
        Logger.logComment(String.format("Clicking on %s Tile", lockCardTileXpath));
        Assert.assertTrue(getEnabledTileStatus(LocaleWeb.ManageCard.lckYourCard), String.format(
                "'%s' tile Expected to be TRUE but is '%s'", LocaleWeb.ManageCard.lckYourCard, getEnabledTileStatus(LocaleWeb.ManageCard.lckYourCard)));
        clickElementBy(lockCardTileXpath,AutomationData.WAIT_TIME_1S);

    }

    @Override
    public void clickOnUnLockYourCardTile() throws Exception {
        waitForElementToPresentAndDisplayed(unlockCardTileXpath, AutomationData.WAIT_TIME_60S);
        Logger.logComment(String.format("Clicking on %s Tile", unlockCardTileXpath));
        Assert.assertTrue(getEnabledTileStatus(LocaleWeb.ManageCard.unLckYourCard), String.format(
                "'%s' tile Expected to be TRUE but is '%s'", LocaleWeb.ManageCard.unLckYourCard, getEnabledTileStatus(LocaleWeb.ManageCard.unLckYourCard)));
        clickElementBy(unlockCardTileXpath,AutomationData.WAIT_TIME_1S);
    }

    @Override
    public void checkSetUpClickToPayTile() throws Exception {
        waitForPageToLoad();
        Thread.sleep(5000);
        common.verifyTextByContainText(LocaleWeb.ManageCard.setUpClickToPay);
        common.verifyTextByContainText(LocaleWeb.ManageCard.setUpClickToPayTxt);
    }

    @Override
    public void clickOnSetUpClickToPayTile() throws Exception {
        waitForPageToLoad();
        waitForElementToPresentAndDisplayed(clickToPayTile, AutomationData.WAIT_TIME_60S);
        Logger.logComment(String.format("Clicking on %s Tile", clickToPayTile));
        checkSetUpClickToPayTile();
        clickElementBy(clickToPayTile,AutomationData.WAIT_TIME_1S);
    }

    @Override
    public void clickOnLostOrStolenCardTile() throws Exception {
        waitForElementToPresentAndDisplayed(lostStolenCardTileXpath, AutomationData.WAIT_TIME_60S);
        Logger.logComment(String.format("Clicking on %s Tile", lostStolenCardTileXpath));
        Assert.assertTrue(getEnabledTileStatus(LocaleWeb.ManageCard.lostStolenCardHdr), String.format(
                "'%s' tile Expected to be TRUE but is '%s'", LocaleWeb.ManageCard.lostStolenCardHdr, getEnabledTileStatus(LocaleWeb.ManageCard.lostStolenCardHdr)));
        clickElementBy(lostStolenCardTileXpath,AutomationData.WAIT_TIME_1S);
    }

    @Override
    public void clickOnDamagedCardTile() throws Exception {
        waitForElementToPresentAndDisplayed(damagedCardTileXpath, AutomationData.WAIT_TIME_60S);
        Logger.logComment(String.format("Clicking on %s Tile", damagedCardTileXpath));
        Assert.assertTrue(getEnabledTileStatus(LocaleWeb.ManageCard.damagedCard), String.format(
                "'%s' tile Expected to be TRUE but is '%s'", LocaleWeb.ManageCard.damagedCard, getEnabledTileStatus(LocaleWeb.ManageCard.damagedCard)));
        clickElementBy(damagedCardTileXpath,AutomationData.WAIT_TIME_1S);
    }

    @Override
    public void verifyLostOrStolenTile() throws Exception {
        waitForElementToPresentAndDisplayed(lostStolenCardTileXpath, AutomationData.WAIT_TIME_20S);
        WebElement replaceCardHdr = findElementBy(damagedCardTileXpath);
        Logger.logComment(String.format("Verifying %s on Page", LocaleWeb.ManageCard.damagedCard));
        Assert.assertTrue(replaceCardHdr.getText().contains(LocaleWeb.ManageCard.damagedCard), String.format(
                "Actual Text '%s' does not contain expected Text '%s'", replaceCardHdr.getText(), LocaleWeb.ManageCard.damagedCard));
        WebElement lostTileText = findElementBy(lostStolenCardTileXpath);
        Logger.logComment(String.format("Verifying %s on Page", LocaleWeb.ManageCard.lostStolenCardHdr));
        Assert.assertTrue(lostTileText.getText().contains(LocaleWeb.ManageCard.lostStolenCardHdr), String.format(
                "Actual Text '%s' does not contain expected Text '%s'", lostTileText.getText(), LocaleWeb.ManageCard.lostStolenCardHdr));
        if (getEnabledTileStatus(LocaleWeb.ManageCard.lostStolenCardHdr)) {
            common.verifyTextByContainText(LocaleWeb.ManageCard.lostStolenCardTxt);
        } else {
            verifyTileNotEnabledOnManageTab(LocaleWeb.ManageCard.lostStolenCardHdr, LocaleWeb.ManageCard.lostCardDisabledTileTxt);
        }

    }

    @Override
    public void verifyDamagedCardTile() throws Exception {
        waitForElementToPresentAndDisplayed(damagedCardTileXpath, AutomationData.WAIT_TIME_20S);
        WebElement damagedTileText = findElementBy(damagedCardTileXpath);
        Logger.logComment(String.format("Verifying %s on Page", LocaleWeb.ManageCard.damagedCard));
        Assert.assertTrue(damagedTileText.getText().contains(LocaleWeb.ManageCard.damagedCard), String.format(
                "Actual Text '%s' does not contain expected Text '%s'", damagedTileText.getText(), LocaleWeb.ManageCard.damagedCard));
        waitForElementToPresentAndDisplayed(damagedCardTileContentXpath, AutomationData.WAIT_TIME_20S);
        if (getEnabledTileStatus(LocaleWeb.ManageCard.damagedCard)) {
            //Damaged card for force reissue check
            Boolean doForceReissue = ((Boolean) BOS_ManageCards.getValidateEligibilityKeyValue(BOS_Base.Key.doForceReissue));
            if (doForceReissue) {
                common.verifyTextByContainText(LocaleWeb.ManageCard.damagedCardNearExpiryTxt);
            } else {
                common.verifyTextByContainText(LocaleWeb.ManageCard.damagedCardTxt);
            }
        } else {
            verifyTileNotEnabledOnManageTab(LocaleWeb.ManageCard.damagedCard, LocaleWeb.ManageCard.damagedCardDisabledTileTxt);
        }
    }

    @Override
    public void clickOnUnlockCardButton() throws Exception {
        Modal unlckModal = new Modal(unlckCardModalXpath);
        WebElement unlckButtn = unlckModal.getElementFromModal(unlockButtonXpath, AutomationData.WAIT_TIME_20S);
        Logger.logComment(String.format("Clicking on %s on Modal", unlckCardModalXpath));
        unlckButtn.click();
    }

    @Override
    public void clickOnLockCardButton() throws Exception {
        Modal lckModal = new Modal(lckCardModalXpath);
        WebElement lockButton = lckModal.getElementFromModal(lockCardButtonXpath, AutomationData.WAIT_TIME_20S);
        Logger.logComment(String.format("Clicking on %s on Modal", lckCardModalXpath));
        lockButton.click();
        waitForElementToDisappearBy(lckButtonSpinnerXpath, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void enterSecurityCodeOnUnlockModal(String creditCardCVC) throws Exception {
        Modal unlckModal = new Modal(unlckCardModalXpath);
        WebElement unlckpintextbox = unlckModal.getElementFromModal(unlockPinInputXpath, AutomationData.WAIT_TIME_20S);
        Logger.logComment(String.format("Entering value on %s on Modal", creditCardCVC));
        unlckpintextbox.sendKeys(creditCardCVC);
    }

    @Override
    public void verifyInlineErrorMessage() throws Exception {
        waitForElementToPresentAndDisplayed(unlockPinInputXpath, AutomationData.WAIT_TIME_60S);
        Modal unlckModal = new Modal(unlckCardModalXpath);
        Logger.logComment(String.format("Verifying on %s on Modal", LocaleWeb.ManageCard.securityCodeError));
        unlckModal.verifyModalContainsTxtByPassedText(LocaleWeb.ManageCard.securityCodeError, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void verifyUnableToUnlockBanner() throws Exception {
        Modal unlckModal = new Modal(unlckCardModalXpath);
        waitForElementToPresentAndDisplayed(new ByChained(unlckCardModalXpath, invalidSecurityCodeBannerXpath), AutomationData.WAIT_TIME_60S);
        WebElement unableToLckBanner = unlckModal.getElementFromModal(invalidSecurityCodeBannerXpath, AutomationData.WAIT_TIME_60S);
        Logger.logComment(String.format("Verifying on %s on Manage Card Tab", LocaleWeb.ManageCard.unableToUnLockBannerHdr));
        String unableToLckBannerTxt = unableToLckBanner.getText();
        WebElement bannerIcon = unableToLckBanner.findElement(bannerErrorIconXpath);
        Assert.assertTrue(bannerIcon.isDisplayed(), "Success Banner Icon not seen");
        Logger.logComment("!!Banner Content: " + unableToLckBannerTxt);
        Assert.assertTrue(unableToLckBannerTxt.contains(LocaleWeb.ManageCard.unableToUnLockBannerHdr), String.format(
                "Actual Modal Text '%s' does not contain expected Text '%s'", unableToLckBannerTxt, LocaleWeb.ManageCard.unableToUnLockBannerHdr));
        Logger.logComment(String.format("Verifying on %s on Manage Card Tab", LocaleWeb.ManageCard.unableToUnLockBannerTxt));
        Assert.assertTrue(unableToLckBannerTxt.contains(LocaleWeb.ManageCard.unableToUnLockBannerTxt), String.format(
                "Actual Modal Text '%s' does not contain expected Text '%s'", unableToLckBannerTxt, LocaleWeb.ManageCard.unableToUnLockBannerTxt));
    }

    @Override
    public void clickOnCalendarButton() throws Exception {
        Logger.logComment(String.format("Clicking on %s on Lost/Stolen Takeover", "Calendar"));
        waitForElementToPresentAndDisplayed(calendarButton, AutomationData.WAIT_TIME_20S);
        scrollToElement(calendarButton);
        waitForElementToLoadBy(calendarButton, AutomationData.WAIT_TIME_20S);
        clickElementBy(calendarButton,AutomationData.WAIT_TIME_1S);
    }

    @Override
    public void selectCalendarToMinusTwoTodayDate() throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar c = Calendar.getInstance();
        c.add(Calendar.DATE, -2);
        Logger.logComment(String.format("Selecting the '%s' Date", c.getTime()));
        selectAnyPassedDate(c.getTime());
    }

    @Override
    public void selectTodayDate() throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar c = Calendar.getInstance();
        Logger.logComment(String.format("Selecting the '%s' Date", c.getTime()));
        selectAnyPassedDate(c.getTime());
    }

    @Override
    public void selectAnyPassedDate(Date sDate) throws Exception {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/dd/yyyy", Locale.CANADA);
        waitForElementToPresentAndDisplayed(GlobalsWeb.datePickerShortMedTerm, AutomationData.WAIT_TIME_5S);
        DatePicker datepicker = new DatePicker(GlobalsWeb.datePickerShortMedTerm, GlobalsWeb.leftArrowShortMedTerm, GlobalsWeb.rightArrowShortMedTerm,
                GlobalsWeb.selectableShortMedDate, GlobalsWeb.selectableShortMedAttribute, GlobalsWeb.datePickerCloseBtn, AutomationData.WAIT_TIME_5S);
        if (LocaleWeb.isFrench()) {
            simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.CANADA_FRENCH);
        }
        LocalDate lDate = sDate.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();
        datepicker.shortMediumSelectDate(lDate);
        HashMap<String, String> manageCardObject = manageCardTransaction.getManageCardObject();
        manageCardObject.put(detailsViewDateKey, common.getShortDateFormat(sDate));
        manageCardObject.put(dateKey, simpleDateFormat.format(sDate));
        String actualDateSelected = findElementBy(dateSelectedXpath).getAttribute("value");
        Logger.logComment("Actual Date Before TAB Selected: " + actualDateSelected);
        Logger.logComment("Verifying the Date Selected matches: " + simpleDateFormat.format(sDate));
        Assert.assertEquals(actualDateSelected, simpleDateFormat.format(sDate), String.format(
                "Actual Date '%s' does not match expected Date '%s'", actualDateSelected, simpleDateFormat.format(sDate)));
        findElementBy(dateSelectedXpath).sendKeys(Keys.TAB);
        manageCardTransaction.setManageCardObject(manageCardObject);
    }

    @Override
    public void verifyGlobalDateTextBoxFormat() throws Exception {
        String sDate = manageCardTransaction.getManageCardObject().get(dateKey);
        SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy");
        if (LocaleWeb.isFrench()) {
            dateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.CANADA_FRENCH);
        }
        Date expectedDate = dateFormat.parse(sDate);
        findElementAndClickByLoc("//*[@id='takeover-title']/span");
        String actualDateSelected = findElementBy(dateSelectedXpath).getAttribute("value");
        Logger.logComment("Verifying the Date Selected matches: " + common.getFullDateFormat(expectedDate));
        Assert.assertEquals(actualDateSelected, common.getFullDateFormat(expectedDate), String.format(
                "Actual Date '%s' does not match expected Date '%s'", actualDateSelected, common.getFullDateFormat(expectedDate)));
    }

    @Override
    public void selectLostCardButton() throws Exception {
        Logger.logComment(String.format("Clicking on %s on Lost/Stolen Takeover", "Lost"));
        HashMap<String, String> manageCardObj = manageCardTransaction.getManageCardObject();
        manageCardObj.put(isCardLostOrStolenKey, findElementBy(lostCardXpath).getText().trim());
        manageCardTransaction.setManageCardObject(manageCardObj);
        waitForElementToPresentAndDisplayed(lostCardXpath, AutomationData.WAIT_TIME_20S);
        common.scrollAndClickElement(lostCardXpath);

    }

    @Override
    public void selectStolenCardButton() throws Exception {
        Logger.logComment(String.format("Clicking on %s on Lost/Stolen Takeover", stolenCardXpath));
        HashMap<String, String> manageCardObj = manageCardTransaction.getManageCardObject();
        manageCardObj.put(isCardLostOrStolenKey, findElementBy(stolenCardXpath).getAttribute("innerHTML").trim());
        manageCardTransaction.setManageCardObject(manageCardObj);
        waitForElementToPresentAndDisplayed(stolenCardXpath, AutomationData.WAIT_TIME_20S);
        common.scrollAndClickElement(stolenCardXpath);
    }

    @Override
    public void selectPinCompromisedYesButton() throws Exception {
        waitForElementToPresentAndDisplayed(pinCompromisedYesXpath, AutomationData.WAIT_TIME_20S);
        common.scrollAndClickElement(pinCompromisedYesXpath);
        Logger.logComment(String.format("Clicking on %s on Lost/Stolen Takeover", pinCompromisedYesXpath));
        HashMap<String, String> manageCardObj = manageCardTransaction.getManageCardObject();
        manageCardObj.put(isPinCompromisedKey, findElementBy(pinCompromisedYesXpath).getText().trim());
        manageCardTransaction.setManageCardObject(manageCardObj);
    }

    @Override
    public void selectPinCompromisedNoButton() throws Exception {
        waitForElementToPresentAndDisplayed(pinCompromisedNoXpath, AutomationData.WAIT_TIME_20S);
        common.scrollAndClickElement(pinCompromisedNoXpath);
        Logger.logComment(String.format("Clicking on %s on Lost/Stolen Takeover", pinCompromisedNoXpath));
        HashMap<String, String> manageCardObj = manageCardTransaction.getManageCardObject();
        manageCardObj.put(isPinCompromisedKey, findElementBy(pinCompromisedNoXpath).getText().trim());
        manageCardTransaction.setManageCardObject(manageCardObj);
    }

    @Override
    public void selectTimeDropDown() throws Exception {
        Select time = new Select(findElementBy(timeSelectDropDownXpath));
        Logger.logComment(String.format("Selecting '%s' item on the List", "1"));
        //Selecting 12:00 AM as there was a issue with 12:00 AM conversion on Details screen.
        time.selectByIndex(1);
        //Fetching the selected Value
        WebElement timeActuallySelected = findElementBy(timeSelectedXpath);
        HashMap<String, String> manageCardObj = manageCardTransaction.getManageCardObject();
        manageCardObj.put(timeSelectedKey, timeActuallySelected.getText());
        if (LocaleWeb.isFrench()) {
            manageCardObj.put(detailsTimeSelectedKey, timeActuallySelected.getText());
        } else {
            manageCardObj.put(detailsTimeSelectedKey, timeActuallySelected.getText().replace(":00", "").replace("AM", "a.m.").replace("PM", "p.m."));
        }
        manageCardTransaction.setManageCardObject(manageCardObj);
        verifyTimeTextBoxContent();
        Logger.logComment(String.format("Selected '%s' item on the List", timeActuallySelected.getText()));
    }

    @Override
    public void verifyTimeTextBoxContent() throws Exception {
        String sExpTimeSelected = manageCardTransaction.getManageCardObject().get(timeSelectedKey);
        String actualTimeSelected = findElementBy(timeSelectedXpath).getText();
        Logger.logComment(String.format("Verifying Selected '%s' item on the List", sExpTimeSelected));
        Assert.assertEquals(actualTimeSelected, sExpTimeSelected, String.format(
                "Actual Time List '%s' does not match expected time List '%s'", actualTimeSelected, sExpTimeSelected));
    }

    @Override
    public void verifyTimeDropDownValuesForToday() throws Exception {
        Select time = new Select(findElementBy(timeSelectDropDownXpath));
        List<WebElement> allTimeItems = time.getOptions();
        ArrayList<String> actualList = new ArrayList<>();
        for (WebElement itemOnList : allTimeItems) {
            if (itemOnList.getText().length() > 1) {
                actualList.add(itemOnList.getText());
            }
        }
        ArrayList<String> expectedTimeItems = common.getTimeValuesExpBasedOnCurrentDateFlag(true);
        Collections.sort(actualList);
        Collections.sort(expectedTimeItems);
        Logger.logComment(String.format("Comparing Expected time list '%s' with Actual list '%s'", expectedTimeItems, actualList));
        Assert.assertEquals(actualList, expectedTimeItems, String.format(
                "Actual List '%s' does not match expected List '%s'", actualList, expectedTimeItems));
    }

    /*
     * The time value for any past date are all values shown from 12:00 AM to 12:00 PM
     * The function just validates if all the expected times are shown in the drop down
     * */
    @Override
    public void verifyTimeDropDownValuesForPast() throws Exception {
        Select time = new Select(findElementBy(timeSelectDropDownXpath));
        List<WebElement> allTimeItems = time.getOptions();
        ArrayList<String> actualList = new ArrayList<>();
        for (WebElement itemOnList : allTimeItems) {
            if (itemOnList.getText().length() > 1) {
                actualList.add(itemOnList.getText());
            }
        }
        ArrayList<String> expectedTimeItems = common.getTimeValuesExpBasedOnCurrentDateFlag(false);
        Collections.sort(actualList);
        Collections.sort(expectedTimeItems);
        Logger.logComment(String.format("Comparing Expected time list '%s' with Actual list '%s'", expectedTimeItems, actualList));
        Assert.assertEquals(actualList, expectedTimeItems, String.format(
                "Actual List '%s' does not match expected List '%s'", actualList, expectedTimeItems));
    }



    @Override
    public void verifyDetailsOnCheckDetailsStep() throws Exception {
        String selectedDate = manageCardTransaction.getManageCardObject().get(detailsViewDateKey);
        String selectedTime = manageCardTransaction.getManageCardObject().get(detailsTimeSelectedKey);
        String dateTimeTextToVerify = selectedDate + ", " + selectedTime;
        common.verifyTextByContainText(dateTimeTextToVerify);
        Logger.logComment(String.format("Verifying on %s on Lost/Stolen Takeover", manageCardTransaction.getManageCardObject().get(isCardLostOrStolenKey)));
        By lostStolenXpath = By.xpath(String.format("//app-report-card-checking-details//p[contains(text(),'%s')]", manageCardTransaction.getManageCardObject().get(isCardLostOrStolenKey)));
        WebElement lostStolenElement = findElementBy(lostStolenXpath);
        Assert.assertEquals(lostStolenElement.getText(), manageCardTransaction.getManageCardObject().get(isCardLostOrStolenKey), String.format(
                "Actual Text '%s' is not equal to expected Text '%s'", lostStolenElement.getText(), manageCardTransaction.getManageCardObject().get(isCardLostOrStolenKey)));
        By pinCompromisedXpath = By.xpath(String.format("//app-report-card-checking-details//p[text()='%s']", manageCardTransaction.getManageCardObject().get(isPinCompromisedKey)));
        WebElement pinCompromisedElement = findElementBy(pinCompromisedXpath);
        Assert.assertEquals(pinCompromisedElement.getText(), manageCardTransaction.getManageCardObject().get(isPinCompromisedKey), String.format(
                "Actual Text '%s' is not equal to expected Text '%s'", pinCompromisedElement.getText(), manageCardTransaction.getManageCardObject().get(isPinCompromisedKey)));
        common.verifyTextByContainText(LocaleWeb.ManageCard.deActivatedCardHdr);
        Logger.logComment(String.format("Verifying on %s on Lost/Stolen Takeover", LocaleWeb.ManageCard.deActivatedCardTxt));

        WebElement deActivatedElement = findElementBy(deActivatedXpath);
        Assert.assertEquals(deActivatedElement.getText(), LocaleWeb.ManageCard.deActivatedCardTxt, String.format(
                "Actual Text '%s' is not equal to expected Text '%s'", deActivatedElement.getText(), LocaleWeb.ManageCard.deActivatedCardTxt));
        common.verifyTextByContainText(LocaleWeb.ManageCard.appleGooglePayHdr);
        common.verifyTextByContainText(LocaleWeb.ManageCard.appleGooglePayTxt);
        common.verifyTextByContainText(LocaleWeb.ManageCard.replaceCardlstStlnHdr);
        common.verifyTextByContainText(LocaleWeb.ManageCard.missingSinceHdr);
        common.verifyTextByContainText(LocaleWeb.ManageCard.compromisedPINHdr);
        common.verifyTextByContainText(LocaleWeb.ManageCard.mailingAddressHdr);
    }

    @Override
    public String getLastSelectableDate() throws Exception {
        waitForElementToPresentAndDisplayed(GlobalsWeb.datePickerShortMedTerm, AutomationData.WAIT_TIME_5S);
        DatePicker datepicker = new DatePicker(GlobalsWeb.datePickerShortMedTerm, GlobalsWeb.leftArrowShortMedTerm, GlobalsWeb.rightArrowShortMedTerm,
                GlobalsWeb.selectableShortMedDate, GlobalsWeb.selectableShortMedAttribute, GlobalsWeb.datePickerCloseBtn, AutomationData.WAIT_TIME_5S);
        return datepicker.lastSelectableDate("left");
    }

    @Override
    public void clickOnEditTakeOverButton() throws Exception {
        common.scrollAndClickElement(takeoverEditButtonBy);
    }

    @Override
    public void verifyOverThePhoneTxt() throws Exception {
        waitForElementToPresentAndDisplayed(overThePhoneXpath, AutomationData.WAIT_TIME_20S);
        String overThePhoneTxt = findElementBy(overThePhoneXpath).getText();
        Logger.logComment("Txt displayed: " + overThePhoneTxt);
        Logger.logComment(String.format("Verifying on %s on Lost/Stolen Takeover", LocaleWeb.ManageCard.phoneSupportHdr));
        Assert.assertTrue(overThePhoneTxt.contains(LocaleWeb.ManageCard.phoneSupportHdr), String.format(
                "Actual txt '%s' does not contain expected text '%s'", overThePhoneTxt, LocaleWeb.ManageCard.phoneSupportHdr));
        Logger.logComment(String.format("Verifying on %s on Lost/Stolen Takeover", LocaleWeb.ManageCard.phoneSupportUSCanada));
        Pattern pattern = Pattern.compile(LocaleWeb.ManageCard.phoneSupportUSCanada);
        boolean stringContainsFnd = pattern.matcher(overThePhoneTxt).find();
        Assert.assertTrue(stringContainsFnd, String.format(
                "Actual txt '%s' does not contain expected text '%s'", overThePhoneTxt, LocaleWeb.ManageCard.phoneSupportUSCanada));
        pattern = Pattern.compile(LocaleWeb.ManageCard.phoneSupportInt);
        stringContainsFnd = pattern.matcher(overThePhoneTxt).find();
        Logger.logComment(String.format("Verifying on %s on Lost/Stolen Takeover", LocaleWeb.ManageCard.phoneSupportInt));
        Assert.assertTrue(stringContainsFnd, String.format(
                "Actual txt '%s' does not contain expected text '%s'", overThePhoneTxt, LocaleWeb.ManageCard.phoneSupportInt));
    }

    @Override
    public void verifyOverThePhoneAddressTxt() throws Exception {
        waitForElementToPresentAndDisplayed(overThePhoneXpath, AutomationData.WAIT_TIME_20S);
        String overThePhoneTxt =  getElementText(overThePhoneXpath);
        Logger.logComment("Txt displayed: " + overThePhoneTxt);
        Logger.logComment(String.format("Verifying on %s on Lost/Stolen Takeover", LocaleWeb.ManageCard.phoneSupportAddressHdr));
        Assert.assertTrue(overThePhoneTxt.contains(LocaleWeb.ManageCard.phoneSupportAddressHdr), String.format(
                "Actual txt '%s' does not contain expected text '%s'", overThePhoneTxt, LocaleWeb.ManageCard.phoneSupportAddressHdr));
        Logger.logComment(String.format("Verifying on %s on Lost/Stolen Takeover", LocaleWeb.ManageCard.phoneSupportUSCanada));
        Pattern pattern = Pattern.compile(LocaleWeb.ManageCard.phoneSupportUSCanada);
        boolean stringContainsFnd = pattern.matcher(overThePhoneTxt).find();
        Assert.assertTrue(stringContainsFnd, String.format(
                "Actual txt '%s' does not contain expected text '%s'", overThePhoneTxt, LocaleWeb.ManageCard.phoneSupportUSCanada));
        pattern = Pattern.compile(LocaleWeb.ManageCard.phoneSupportInt);
        stringContainsFnd = pattern.matcher(overThePhoneTxt).find();
        Logger.logComment(String.format("Verifying on %s on Lost/Stolen Takeover", LocaleWeb.ManageCard.phoneSupportInt));
        Assert.assertTrue(stringContainsFnd, String.format(
                "Actual txt '%s' does not contain expected text '%s'", overThePhoneTxt, LocaleWeb.ManageCard.phoneSupportInt));
    }

    @Override
    public void clickOnDifferentAddressCheckBox() throws Exception {
        Logger.logComment(String.format("Clicking on %s button on Lost/Stolen Takeover", diffAddressCheckBoxXpath));
        waitForAnElementPresenceToBeLocatedBy(diffAddressCheckBoxXpath, AutomationData.WAIT_TIME_20S);
        scrollToElement(diffAddressCheckBoxXpath);
        WebElement diffAddElement = findElementBy(diffAddressCheckBoxXpath);
        diffAddElement.click();
    }

    @Override
    public void verifyDisabledCheckDetailsButton() throws Exception {
        waitForElementToPresentAndDisplayed(disabledCheckDetailsButtonXpath, AutomationData.WAIT_TIME_20S);
        WebElement disabledButton = findElementBy(disabledCheckDetailsButtonXpath);
        String isDisabled = disabledButton.getAttribute("disabled");
        Logger.logComment(String.format("Verifying on %s button status on Lost/Stolen Takeover", disabledCheckDetailsButtonXpath));
        Assert.assertTrue(isDisabled.equalsIgnoreCase("true"), String.format(
                "Actual status '%s' does not contain expected status '%s'", isDisabled, "true"));
    }

    @Override
    public void verifyEnabledCheckDetailsButton() throws Exception {
        waitForElementToPresentAndDisplayed(disabledCheckDetailsButtonXpath, AutomationData.WAIT_TIME_20S);
        WebElement disabledButton = findElementBy(disabledCheckDetailsButtonXpath);
        String isEnabled = disabledButton.getAttribute("disabled");
        Logger.logComment(String.format("Verifying on %s button status on Lost/Stolen Takeover", disabledCheckDetailsButtonXpath));
        Assert.assertNull(isEnabled, String.format(
                "Actual status '%s' does not contain expected status '%s'", isEnabled, "NULL"));
    }

    @Override
    public void verifyTakeOverTxtContentOnReplaceYourLostOrStolen() throws Exception {
        //Verify TakeOver Main Txt
        waitForElementToPresentAndDisplayed(replaceYourLostCardContentXpath, AutomationData.WAIT_TIME_30S);
        String replaceCardTxt = findElementBy(replaceYourLostCardContentXpath).getText();
        Logger.logComment(String.format("Verifying on %s on Lost/Stolen Takeover", LocaleWeb.ManageCard.replaceCardTakeOverText));
        Assert.assertTrue(replaceCardTxt.toLowerCase().contains(LocaleWeb.ManageCard.replaceCardTakeOverText.toLowerCase()), String.format(
                "Actual Text '%s' is not equal to expected Text '%s'", replaceCardTxt, LocaleWeb.ManageCard.replaceCardTakeOverText));
        common.verifyTextByContainText(LocaleWeb.ManageCard.replaceCardlstStlnHdr);
        common.verifyTextByContainText(LocaleWeb.ManageCard.replaceCardDateTimeHdr);
        common.verifyTextByContainText(LocaleWeb.ManageCard.replaceCardPinCompromisedHdr);
        common.verifyTextByContainText(LocaleWeb.ManageCard.replaceCardPinCompromisedHdr);
        common.verifyTextByContainText(LocaleWeb.ManageCard.replaceCardCheckboxLabel);
//        Logger.logComment(String.format("Verifying on %s on Lost/Stolen Takeover", replaceYourLostCardImgXpath));
//        boolean imageSeen = findElementBy(replaceYourLostCardImgXpath).isDisplayed();
//        Assert.assertTrue(imageSeen, String.format("Expected Image '%s' is not seen", replaceYourLostCardImgXpath));
    }

    @Override
    public boolean getEnabledTileStatus(String tileHdrTxt) throws Exception {
        By tileStatusXpath = By.xpath(String.format("//*[contains(text(),'%s')]/ancestor::fdc-card", tileHdrTxt));
        WebElement elem = findElementBy(tileStatusXpath);
        //Attribute aria-disabled = false removed for Enabled tiles
        //Added a null check
        return elem.getAttribute("aria-disabled") == null || !elem.getAttribute("aria-disabled").equalsIgnoreCase("true");
    }

    @Override
    public boolean lockedCardStatusFromManageTab() throws Exception {
        //FIXME -- Locked Status of the card should be determine using api call
        waitForElementToPresentAndDisplayed(lockUnlockCardParentTileXpath, AutomationData.WAIT_TIME_60S);
        return common.checkElementPresentOrNotAfter(unlockCardTileXpath);
    }

    @Override
    public void verifyTileNotEnabledOnManageTab(String tileHdrTxt, String tileTxtToVerify) throws Exception {
        By tileContent = By.xpath(String.format("//*[starts-with(@id,'manage-cards-tab')]//*[contains(text(),'%s')]/ancestor::fdc-card//div[contains(@class,'bmo-container')]", tileHdrTxt));
        waitForElementToPresentAndDisplayed(tileContent, AutomationData.WAIT_TIME_30S);
        common.verifyTextByContainText(tileTxtToVerify);
        String disabledTile = findElementBy(tileContent).getAttribute("innerText");
        Assert.assertTrue(disabledTile.contains(LocaleWeb.ManageCard.tileNotAvailable), String.format(
                "Expected txt '%s' not found in actual text '%s'", LocaleWeb.ManageCard.tileNotAvailable, disabledTile));
        Logger.logComment(String.format("Verifying '%s'", LocaleWeb.ManageCard.phoneSupportUSCanada));
        Pattern pattern = Pattern.compile(LocaleWeb.ManageCard.phoneSupportUSCanada);
        boolean stringContainsFnd = pattern.matcher(disabledTile).find();
        Assert.assertTrue(stringContainsFnd, String.format(
                "Expected txt '%s' not found in actual text '%s'", LocaleWeb.ManageCard.phoneSupportUSCanada, disabledTile));
        pattern = Pattern.compile(LocaleWeb.ManageCard.phoneSupportInt);
        stringContainsFnd = pattern.matcher(disabledTile).find();
        Logger.logComment(String.format("Verifying '%s'", LocaleWeb.ManageCard.phoneSupportInt));
        Assert.assertTrue(stringContainsFnd, String.format(
                "Expected txt '%s' not found in actual text '%s'", LocaleWeb.ManageCard.phoneSupportInt, disabledTile));
    }

    @Override
    public void verifyFutureCalendarDateDisabled() throws Exception {
        waitForElementToPresentAndDisplayed(GlobalsWeb.datePickerShortMedTerm, AutomationData.WAIT_TIME_20S);
        WebElement rightArrow = findElementBy(GlobalsWeb.rightArrowShortMedTerm);
        Assert.assertFalse(rightArrow.isEnabled());
        DatePicker datepicker = new DatePicker(GlobalsWeb.datePickerShortMedTerm, GlobalsWeb.leftArrowShortMedTerm, GlobalsWeb.rightArrowShortMedTerm,
                GlobalsWeb.selectableShortMedDate, GlobalsWeb.selectableShortMedAttribute, GlobalsWeb.datePickerCloseBtn, AutomationData.WAIT_TIME_5S);
        String latestDelectableDate = datepicker.lastSelectableDate("right");
        LocalDate lastDate;
        if (LocaleWeb.isFrench()) {
            lastDate = LocalDate.parse(latestDelectableDate, DateTimeFormatter.ofPattern("d/M/yyyy").withLocale(Locale.CANADA_FRENCH));
        } else {
            lastDate = LocalDate.parse(latestDelectableDate, DateTimeFormatter.ofPattern("M/d/yyyy").withLocale(Locale.CANADA));
        }
        Logger.logComment("Last Selectable Date in Calendar: " + lastDate);
        LocalDate currentDate = LocalDate.now(AutomationData.DefaultTimeZoneId);
        long differenceInDays = ChronoUnit.DAYS.between(lastDate, currentDate);
        Assert.assertEquals(differenceInDays, 0, String.format(
                "Actual Days Difference '%s' does not match expected Difference '%s'", differenceInDays, 0));
    }

    @Override
    public void verifyPinCompromisedMessage() throws Exception {
        waitForElementToPresentAndDisplayed(pinCompromisedInfoXpath, AutomationData.WAIT_TIME_20S);
        clickElementBy(pinCompromisedInfoXpath,AutomationData.WAIT_TIME_1S);
        String pinInfoTxt = findElementBy(pinCompromisedTextXpath).getText();
        Logger.logComment("Pin Compromised Info Txt: " + pinInfoTxt);
        Assert.assertEquals(pinInfoTxt, LocaleWeb.ManageCard.pinCompromisedInfoTxt, String.format(
                "Actual PIN Info Txt '%s' does not match expected Txt '%s'", pinInfoTxt, LocaleWeb.ManageCard.pinCompromisedInfoTxt));
        clickElementBy(pinCompromisedInfoXpath,AutomationData.WAIT_TIME_1S);
    }

    @Override
    public void verifyLockUnLockYourCardTileInactiveCard() throws Exception {
        waitForElementToPresentAndDisplayed(lockUnlockCardParentTileXpath, AutomationData.WAIT_TIME_20S);
        Assert.assertFalse(getEnabledTileStatus(LocaleWeb.ManageCard.lckUnlckTileInActiveCard), "LockUnlock tile Enabled instead of Disabled");
        String tileContent = findElementBy(lockUnlockCardParentTileContentXpath).getAttribute("innerText");
        Assert.assertTrue(tileContent.contains(LocaleWeb.ManageCard.lckUnlckTileInActiveCard), String.format(
                "Actual Text '%s' does not contain expected Text '%s'", tileContent, LocaleWeb.ManageCard.lckUnlckTileInActiveCard));
        Assert.assertTrue(tileContent.contains(LocaleWeb.ManageCard.tileNotAvailable), String.format(
                "Actual Text '%s' contains expected Text '%s' and should not", tileContent, LocaleWeb.ManageCard.tileNotAvailable));
        Assert.assertTrue(tileContent.contains(LocaleWeb.ManageCard.lckUnlckTileInActiveCardTxt), String.format(
                "Actual Text '%s' contains expected Text '%s' and should not", tileContent, LocaleWeb.ManageCard.lckUnlckTileInActiveCardTxt));
    }

    @Override
    public void verifyLostOrStolenTileInactiveCard() throws Exception {
        waitForElementToPresentAndDisplayed(lostStolenCardTileXpath, AutomationData.WAIT_TIME_20S);
        String tileContent = findElementBy(lostStolenTileContentXpath).getAttribute("innerText");
        Assert.assertFalse(getEnabledTileStatus(LocaleWeb.ManageCard.lostStolenCardHdr));
        Assert.assertTrue(tileContent.contains(LocaleWeb.ManageCard.tileNotAvailable), String.format(
                "Actual Text '%s' does not contain expected Text '%s'", tileContent, LocaleWeb.ManageCard.tileNotAvailable));
        Logger.logComment(String.format("Verifying %s on Page", LocaleWeb.ManageCard.lostStolenCardHdr));
        Assert.assertTrue(tileContent.contains(LocaleWeb.ManageCard.lostStolenCardHdr), String.format(
                "Actual Text '%s' does not contain expected Text '%s'", tileContent, LocaleWeb.ManageCard.lostOrStolenInactiveCardTxt));
        Assert.assertTrue(tileContent.contains(LocaleWeb.ManageCard.lostStolenCardHdr), String.format(
                "Actual Text '%s' does not contain expected Text '%s'", tileContent, LocaleWeb.ManageCard.lostOrStolenInactiveCardTxt));
    }

    @Override
    public void verifyDamagedCardTileInactiveCard() throws Exception {
        waitForElementToPresentAndDisplayed(damagedCardTileXpath, AutomationData.WAIT_TIME_20S);
        String damagedTileContent = findElementBy(damagedCardTileContentXpath).getAttribute("innerText");
        Assert.assertFalse(getEnabledTileStatus(LocaleWeb.ManageCard.damagedCard));
        Logger.logComment(String.format("Verifying %s on Page", LocaleWeb.ManageCard.damagedCard));
        Assert.assertTrue(damagedTileContent.contains(LocaleWeb.ManageCard.damagedCard), String.format(
                "Actual Text '%s' does not contain expected Text '%s'", damagedTileContent, LocaleWeb.ManageCard.damagedCard));
        Assert.assertFalse(getEnabledTileStatus(LocaleWeb.ManageCard.damagedCard));
        Assert.assertTrue(damagedTileContent.contains(LocaleWeb.ManageCard.tileNotAvailable), String.format(
                "Actual Text '%s' does not contain expected Text '%s'", damagedTileContent, LocaleWeb.ManageCard.tileNotAvailable));
        Assert.assertTrue(damagedTileContent.contains(LocaleWeb.ManageCard.damagedInactiveCardTxt), String.format(
                "Actual Text '%s' does not contain expected Text '%s'", damagedTileContent, LocaleWeb.ManageCard.damagedInactiveCardTxt));
    }

    @Override
    public void verifyReplaceYourDamagedCardModal() throws Exception {
        waitForElementToPresentAndDisplayed(replaceDamageCardModalXpath, AutomationData.WAIT_TIME_20S);
        Modal damagedCardModal = new Modal(replaceDamageCardModalXpath);
        Logger.logComment(String.format("Verifying on %s txt on Replace your Damaged Card Modal", LocaleWeb.ManageCard.dmgCrdModalHdr));
        damagedCardModal.verifyModalContainsTxtByPassedText(LocaleWeb.ManageCard.dmgCrdModalHdr, AutomationData.WAIT_TIME_20S);
        if ((Boolean) BOS_ManageCards.getValidateEligibilityKeyValue(BOS_Base.Key.doForceReissue)) {
            Logger.logComment(String.format("Verifying on %s txt on Replace your Damaged Card Modal", LocaleWeb.ManageCard.dmgCrdModalNearExpiryTxt));
            damagedCardModal.verifyModalContainsTxtByPassedText(LocaleWeb.ManageCard.dmgCrdModalNearExpiryTxt, AutomationData.WAIT_TIME_20S);
            Logger.logComment(String.format("Verifying on %s txt on Replace your Damaged Card Modal", LocaleWeb.ManageCard.headsUpTitle));
            damagedCardModal.verifyModalContainsTxtByPassedText(LocaleWeb.ManageCard.headsUpTitle, AutomationData.WAIT_TIME_20S);
        } else {
            Logger.logComment(String.format("Verifying on %s txt on Replace your Damaged Card Modal", LocaleWeb.ManageCard.dmgCrdModalTxt));
            damagedCardModal.verifyModalContainsTxtByPassedText(LocaleWeb.ManageCard.dmgCrdModalTxt, AutomationData.WAIT_TIME_20S);
        }
        Logger.logComment(String.format("Verifying on %s txt on Replace your Damaged Card Modal", LocaleWeb.ManageCard.newCardWillBeMailedToTxt));
        damagedCardModal.verifyModalContainsTxtByPassedText(LocaleWeb.ManageCard.newCardWillBeMailedToTxt, AutomationData.WAIT_TIME_20S);
        Logger.logComment(String.format("Verifying on %s txt on Replace your Damaged Card Modal", LocaleWeb.ManageCard.wantItSentSomeWhereElseTxt));
        damagedCardModal.verifyModalContainsTxtByPassedText(LocaleWeb.ManageCard.wantItSentSomeWhereElseTxt, AutomationData.WAIT_TIME_20S);
        common.scrollAndClickElement(dmgCrdDropDownXpath);
        waitForElementToPresentAndDisplayed(dmgCrdDropDownExpandedXpath, AutomationData.WAIT_TIME_30S);
        Logger.logComment(String.format("Verifying on %s txt on Replace your Damaged Card Modal", LocaleWeb.ManageCard.pleaseCallToUpdateAddressTxt));
        damagedCardModal.verifyModalContainsTxtByPassedText(LocaleWeb.ManageCard.pleaseCallToUpdateAddressTxt, AutomationData.WAIT_TIME_20S);
        String dropDownTxt = findElementBy(dmgCrdDropDownXpath).getText();
        Logger.logComment(String.format("Verifying on %s on Replace your Damaged Card Modal", LocaleWeb.ManageCard.phoneSupportUSCanada));
        Pattern pattern = Pattern.compile(LocaleWeb.ManageCard.phoneSupportUSCanada);
        boolean stringContainsFnd = pattern.matcher(dropDownTxt).find();
        Assert.assertTrue(stringContainsFnd, String.format(
                "Actual txt '%s' does not contain expected text '%s'", dropDownTxt, LocaleWeb.ManageCard.phoneSupportUSCanada));
        Logger.logComment(String.format("Verifying on %s on Replace your Damaged Card Modal", LocaleWeb.ManageCard.phoneSupportInt));
        pattern = Pattern.compile(LocaleWeb.ManageCard.phoneSupportInt);
        stringContainsFnd = pattern.matcher(dropDownTxt).find();
        Assert.assertTrue(stringContainsFnd, String.format(
                "Actual txt '%s' does not contain expected text '%s'", dropDownTxt, LocaleWeb.ManageCard.phoneSupportInt));
        Logger.logComment(String.format("Verifying on %s on Replace your Damaged Card Modal is Displayed", dmgCrdReplaceCardButtonXpath));
        Assert.assertTrue(findElementBy(dmgCrdReplaceCardButtonXpath).isDisplayed());
        Logger.logComment(String.format("Verifying on %s on Replace your Damaged Card Modal is Enabled", dmgCrdReplaceCardButtonXpath));
        Assert.assertTrue(findElementBy(dmgCrdReplaceCardButtonXpath).isEnabled());
    }

    @Override
    public void clickOnExitFromReplaceDamagedCardModal() throws Exception {
        waitForElementToLoadBy(dmgCrdExitButtonXpath, AutomationData.WAIT_TIME_60S);
        Logger.logComment(String.format("Clicking on %s Button on UnLock Card Modal", dmgCrdExitButtonXpath));
        WebElement exitButton = findElementBy(dmgCrdExitButtonXpath);
        exitButton.click();
    }

    @Override
    public void verifyLostStolenSelectionInLineError() throws Exception {
        ElementInLineErrors input = new ElementInLineErrors(radioGroupReasonXpath);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.ManageCard.reasonErrTxt));
        input.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyPinCompromisedInLineError() throws Exception {
        ElementInLineErrors input = new ElementInLineErrors(radioGroupPINXpath);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.ManageCard.pinErrTxt));
        input.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyDateInLineError() throws Exception {
        ElementInLineErrors input = new ElementInLineErrors(dateDiscoveredXpath);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.ManageCard.dateErrTxt));
        input.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyTimeInLineError() throws Exception {
        ElementInLineErrors input = new ElementInLineErrors(timeDiscoveredXpath);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.ManageCard.timeErrTxt));
        input.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void enterAndVerifyInvalidDates() throws Exception {
        ElementInLineErrors input = new ElementInLineErrors(dateDiscoveredXpath);
        ArrayList<String> invalidValues = new ArrayList<>(Arrays.asList("ABCDEFGH", "!@#$%^&*"));
        //Verify All possible invalid values
        for (String inputVal : invalidValues) {
            input.sendTextToInput(dateInputXpath, inputVal, AutomationData.WAIT_TIME_20S);
            input.sendTab(dateInputXpath, AutomationData.WAIT_TIME_60S);
            List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.ManageCard.invalidDateErrTxt));
            input.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                    String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
            WebElement inputBox = findElementBy(dateDiscoveredInputXpath);
            inputBox.click();
            inputBox.clear();
            input.sendTab(dateInputXpath, AutomationData.WAIT_TIME_60S);
        }
    }

    @Override
    public void enterFutureDateAndError() throws Exception {
        ElementInLineErrors input = new ElementInLineErrors(dateDiscoveredXpath);
        input.sendTextToInput(dateInputXpath, "12/12/2300", AutomationData.WAIT_TIME_20S);
        input.sendTab(dateInputXpath, AutomationData.WAIT_TIME_5S);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.ManageCard.futureDateErrTxt));
        input.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void enterPastDateAndError() throws Exception {
        ElementInLineErrors input = new ElementInLineErrors(dateDiscoveredXpath);
        input.sendTextToInput(dateInputXpath, "12/12/2010", AutomationData.WAIT_TIME_20S);
        input.sendTab(dateInputXpath, AutomationData.WAIT_TIME_20S);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.ManageCard.pastDateErrTxt));
        input.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        WebElement inputBox = findElementBy(dateDiscoveredInputXpath);
        inputBox.click();
        inputBox.clear();

    }

    @Override
    public void verifyLostStolenButtonFocused() throws Exception {
        Logger.logComment(String.format("Checking Item %s is focused", lostCardXpath));
        common.verifyElementFocused(lostCardXpath);
    }

    @Override
    public void verifyDateFieldFocused() throws Exception {
        Logger.logComment(String.format("Checking Item %s is focused", dateSelectedXpath));
        common.verifyElementFocused(dateSelectedXpath);
    }

    @Override
    public void verifyTimeFieldFocused() throws Exception {
        Logger.logComment(String.format("Checking Item %s is focused", timeSelectedXpath));
        common.verifyElementFocused(timeSelectedXpath);
    }

    @Override
    public void verifyPINCompromisedButtonFocused() throws Exception {
        Logger.logComment(String.format("Checking Item %s is focused", pinCompromisedYesXpath));
        common.verifyElementFocused(pinCompromisedYesXpath);
    }

    @Override
    public void verifyTakeoverNotOpened() throws Exception {
        takeover.exitInAnyCase();
    }

    @Override
    public void readAddressField() throws Exception {
        waitForElementToPresentAndDisplayed(addressXpath, AutomationData.WAIT_TIME_20S);
        WebElement addressElement = findElementBy(addressXpath);
        scrollToElement(addressElement);
        Assert.assertTrue(addressElement.isDisplayed(), "Address Element is expected to be displayed");
        String address = addressElement.getText();
        Logger.logComment("Address on Stepper: " + address);
        HashMap<String, String> manageCardObj = manageCardTransaction.getManageCardObject();
        manageCardObj.put(addressKey, address);
        manageCardTransaction.setManageCardObject(manageCardObj);
    }

    @Override
    public void verifyAddressOnCheckDetailsStep() throws Exception {
        String address = manageCardTransaction.getManageCardObject().get(addressKey);
        String[] addressFields = address.split("\n");
        String actualAddress = findElementBy(actualAddressXpath).getText();
        for (String addressField : addressFields) {
            Assert.assertTrue(actualAddress.contains(addressField), String.format(
                    "Actual Text '%s' does not contain expected Text '%s'", actualAddress, addressField));
        }
    }

    @Override
    public void verifyChangeYourPINTile() throws Exception {
        manageCardTransaction.setCardLocked(lockedCardStatusFromManageTab());
        //Change PIN tile is seen only for Debit Cards
        boolean isLoginDebitCard = AutomationData.isDebitCardRetail(AutomationData.getLoginCardNumber());
        //Entitlement check
        boolean isResetPINAllowed = BOS_Entitlements.getKeyValueForAcctTypeAndAcctNum(BOS_Entitlements.AccountType.creditCardAccounts, AutomationData.getLinkedCardNumberToClick(), BOS_Base.Key.allowResetPinAsEligibleAccount);
        if (isLoginDebitCard && isResetPINAllowed) {
            waitForAnElementPresenceToBeLocatedBy(changeYourPINTileXpath, AutomationData.WAIT_TIME_20S);
            scrollToElement(findElementBy(changeYourPINTileXpath));
            waitForElementToLoadBy(changeYourPINTileXpath, AutomationData.WAIT_TIME_20S);
            WebElement changeYourPIN = findElementBy(changeYourPINTileXpath);
            Logger.logComment(String.format("Verifying %s on Page", LocaleWeb.ManageCard.changeYourPIN));
            Assert.assertTrue(changeYourPIN.getText().contains(LocaleWeb.ManageCard.changeYourPIN), String.format(
                    "Actual Text '%s' does not contain expected Text '%s'", changeYourPIN.getText(), LocaleWeb.ManageCard.changeYourPIN));
            if (getEnabledTileStatus(LocaleWeb.ManageCard.changeYourPIN)) {
                common.verifyTextByContainText(LocaleWeb.ManageCard.changeYourPINTxt);
            } else {
                verifyChangeYourPINDisabledOnManageTab();
            }
        }
    }

    @Override
    public void verifyChangeYourPINDisabledOnManageTab() throws Exception {
        boolean isLoginDebitCard = AutomationData.isDebitCardRetail(AutomationData.getLoginCardNumber());
        //Change PIN tile is seen only for Retail Debit Cards
        boolean isResetPINAllowed = BOS_Entitlements.getKeyValueForAcctTypeAndAcctNum(BOS_Entitlements.AccountType.creditCardAccounts, AutomationData.getLinkedCardNumberToClick(), BOS_Base.Key.allowResetPinAsEligibleAccount);
        if (isLoginDebitCard && isResetPINAllowed) {
            waitForElementToPresentAndDisplayed(changeYourPINTileXpath, AutomationData.WAIT_TIME_30S);
            waitForElementToPresentAndDisplayed(changePINDisabledTileContent, AutomationData.WAIT_TIME_30S);
            String disabledTile = findElementBy(changePINDisabledTileContent).getAttribute("innerText");
            Logger.logComment(String.format("Verifying '%s'", LocaleWeb.ManageCard.changeYourPINDisabledTxt));
            Assert.assertTrue(disabledTile.contains(LocaleWeb.ManageCard.changeYourPINDisabledTxt), String.format(
                    "Expected txt '%s' not found in actual text '%s'", LocaleWeb.ManageCard.changeYourPINDisabledTxt, disabledTile));
            Logger.logComment(String.format("Verifying '%s'", LocaleWeb.ManageCard.changeYourPINDisabledTxt2));
            Assert.assertTrue(disabledTile.contains(LocaleWeb.ManageCard.changeYourPINDisabledTxt2), String.format(
                    "Expected txt '%s' not found in actual text '%s'", LocaleWeb.ManageCard.changeYourPINDisabledTxt2, disabledTile));
            Assert.assertTrue(disabledTile.contains(LocaleWeb.ManageCard.tileNotAvailable), String.format(
                    "Expected txt '%s' not found in actual text '%s'", LocaleWeb.ManageCard.tileNotAvailable, disabledTile));
            Pattern pattern = Pattern.compile(LocaleWeb.ManageCard.changeYourPINDisabledTxtPhn);
            boolean stringContainsFnd = pattern.matcher(disabledTile).find();
            Assert.assertTrue(stringContainsFnd, String.format(
                    "Expected txt '%s' not found in actual text '%s'", LocaleWeb.ManageCard.changeYourPINDisabledTxtPhn, disabledTile));
        }
    }

    @Override
    public void verifyChangeYourPINTileInactiveCard() throws Exception {
        verifyChangeYourPINDisabledOnManageTab();
    }

    @Override
    public void clickOnChangeYourPINTile() throws Exception {
        waitForElementToPresentAndDisplayed(changeYourPINTileXpath, AutomationData.WAIT_TIME_60S);
        Logger.logComment(String.format("Clicking on %s Tile", changeYourPINTileXpath));
        Assert.assertTrue(getEnabledTileStatus(LocaleWeb.ManageCard.changeYourPIN), String.format(
                "'%s' tile Expected to be TRUE but is '%s'", LocaleWeb.ManageCard.changeYourPIN, getEnabledTileStatus(LocaleWeb.ManageCard.changeYourPIN)));
        clickElementBy(changeYourPINTileXpath,AutomationData.WAIT_TIME_1S);
    }

    @Override
    public void verifyCCActivationTile() throws Exception {
        waitForElementToPresentAndDisplayed(ccActivationTileHeaderXpath, AutomationData.WAIT_TIME_20S);
        common.verifyTextByLocatorAndExpectedText(ccActivationTileHeaderXpath,LocaleWeb.ManageCard.ccActivationTileHeader);
    }

    @Override
    public void clickOnCCActivationTile() throws Exception {
        waitForElementToPresentAndDisplayed(ccActivationTileHeaderXpath, AutomationData.WAIT_TIME_20S);
        // Click on the CC Activation tile element.
        clickElementBy(ccActivationTileHeaderXpath, AutomationData.WAIT_TIME_5S);
    }


    @Override
    public void verifyCCActivationTileStatusAndContentForEligibleCards() throws Exception {
        waitForElementToPresentAndDisplayed(ccActivationTileId, AutomationData.WAIT_TIME_20S);
        //Verify the tile is in enabled state.
        Assert.assertTrue(getEnabledTileStatus(LocaleWeb.ManageCard.ccActivationTileHeader), String.format("Activate your card tile is not in enabled state"));
        waitForElementToPresentAndDisplayed(ccActivationTileTextEligibleCardXpath, AutomationData.WAIT_TIME_20S);
        WebElement ccActivationTileHeader = findElementBy(ccActivationTileTextEligibleCardXpath);
        Logger.logComment(String.format("Verifying %s on Page", LocaleWeb.ManageCard.ccActivationTileTextEligibleCard));
        //Verify the content of the tile.
        Assert.assertTrue(ccActivationTileHeader.getText().contains(LocaleWeb.ManageCard.ccActivationTileTextEligibleCard), String.format(
                "Actual Text '%s' does not contain expected Text '%s'", ccActivationTileHeader.getText(), LocaleWeb.ManageCard.ccActivationTileTextEligibleCard));
    }

    @Override
    public void verifyCCActivationTipsContent() throws Exception {
        common.verifyTextByContainText(LocaleWeb.ManageCard.ccActivationTipsHdrTxt);
        common.verifyTextByContainText(LocaleWeb.ManageCard.ccActivationTipsTxt);
    }

    @Override
    public void verifyCCActivationTileStatusAndContentForAMLErrorCards() throws Exception {
        //Extract complete content of the tile.
        String tileContent = getCCATileContent();
        //Verify the status, header and label of the tile.
        verifyCCActivationDisabledTileGenericContent(tileContent);
        //Verify AML error content on the tile.
        Logger.logComment(String.format("Verifying %s on Page", LocaleWeb.ManageCard.ccActivationTileAMLErrorTxt));
        Assert.assertTrue(tileContent.contains(LocaleWeb.ManageCard.ccActivationTileAMLErrorTxt), String.format(
                "Actual Text '%s' does not contain expected Text '%s'", tileContent, LocaleWeb.ManageCard.ccActivationTileAMLErrorTxt));
        //Verify Branch Locator link label on the tile
        Assert.assertTrue(tileContent.contains(LocaleWeb.ManageCard.ccActivationTileAMLErrorBrnchLocTxt), String.format(
                "Actual Text '%s' does not contain expected Text '%s'", tileContent, LocaleWeb.ManageCard.ccActivationTileAMLErrorBrnchLocTxt));
        //verify Branch Locator URL link
        String branchLocatorUrl = getAttrElementBy(getCcActivationTileAMLErrBrnchLctrXpath, "href");
        Assert.assertTrue(branchLocatorUrl.contains(LocaleWeb.ManageCard.ccActivationTileAMLErrorBrnchLocUrlTxt), String.format(
                "Actual Text '%s' does not contain expected Text '%s'", tileContent, LocaleWeb.ManageCard.ccActivationTileAMLErrorBrnchLocUrlTxt));
        //Click on the URL and verify the if it is opening in a new tab.
        verifyLinkNavigation(getCcActivationTileAMLErrBrnchLctrXpath, LocaleWeb.ManageCard.ccActivationTileAMLErrorBrnchLocUrlTxt);
    }

    @Override
    //To get the complete content of the CCA tile.
    public String getCCATileContent() throws Exception {
        waitForElementToPresentAndDisplayed(ccActivationTileHeaderXpath, AutomationData.WAIT_TIME_30S);
        //Extract complete content of the tile.
        String tileContent = findElementBy(ccActivationTileId).getAttribute("innerText");
        return tileContent;
    }

    @Override
    //To verify the common status and content of the CCA disabled tile.
    public void verifyCCActivationDisabledTileGenericContent(String tileContent) throws Exception {
        //Verify the tile is in disabled state.
        Assert.assertFalse(getEnabledTileStatus(LocaleWeb.ManageCard.ccActivationTileHeader), String.format("Activate your card tile is in enabled state"));
        //Verify NOT_AVAILABLE label is present on the tile
        Assert.assertTrue(tileContent.contains(LocaleWeb.ManageCard.tileNotAvailable), String.format(
                "Actual Text '%s' does not contain expected Text '%s'", tileContent, LocaleWeb.ManageCard.tileNotAvailable));
        //Verify Header of the CCA tile
        Assert.assertTrue(tileContent.contains(LocaleWeb.ManageCard.ccActivationTileHeader), String.format(
                "Actual Text '%s' does not contain expected Text '%s'", tileContent, LocaleWeb.ManageCard.ccActivationTileHeader));
    }

    @Override
    public void verifyCCActivationTileStatusAndContentForOCIFErrorCards() throws Exception {
        //Extract complete content of the tile.
        String tileContent = getCCATileContent();
        //Verify the status, header and label of the tile.
        verifyCCActivationDisabledTileGenericContent(tileContent);
        //Verify OCIF error content on the tile.
        Logger.logComment(String.format("Verifying %s on Page", LocaleWeb.ManageCard.ccActivationTileOCIFErrorTxt));
        Assert.assertTrue(tileContent.contains(LocaleWeb.ManageCard.ccActivationTileOCIFErrorTxt), String.format(
                "Actual Text '%s' does not contain expected Text '%s'", tileContent, LocaleWeb.ManageCard.ccActivationTileOCIFErrorTxt));
    }

    @Override
    public void verifyCCActivationTileStatusAndContentForBadStatusErrorCards() throws Exception {
        //Extract complete content of the tile.
        String tileContent = getCCATileContent();
        //Verify the status, header and label of the tile.
        verifyCCActivationDisabledTileGenericContent(tileContent);
        //Verify Bad Status error content on the tile.
        Logger.logComment(String.format("Verifying %s on Page", LocaleWeb.ManageCard.ccActivationTileBadStatusErrorTxt));
        Assert.assertTrue(tileContent.contains(LocaleWeb.ManageCard.ccActivationTileBadStatusErrorTxt), String.format(
                "Actual Text '%s' does not contain expected Text '%s'", tileContent, LocaleWeb.ManageCard.ccActivationTileBadStatusErrorTxt));
    }

    @Override
    public void verifyCCActivationTileStatusAndContentForAlreadyActivatedErrorCards() throws Exception {
        //Extract complete content of the tile.
        String tileContent = getCCATileContent();
        //Verify the status, header and label of the tile.
        verifyCCActivationDisabledTileGenericContent(tileContent);
        //Verify Card Already Activated error content on the tile.
        Logger.logComment(String.format("Verifying %s on Page", LocaleWeb.ManageCard.ccActivationTileAlrdyActivatedErrorTxt));
        Assert.assertTrue(tileContent.contains(LocaleWeb.ManageCard.ccActivationTileAlrdyActivatedErrorTxt), String.format(
                "Actual Text '%s' does not contain expected Text '%s'", tileContent, LocaleWeb.ManageCard.ccActivationTileAlrdyActivatedErrorTxt));
    }


    /**
     * Wait for the Manage Your Mastercard page loads
     *
     * @throws Exception
     */
    @Override
    public void waitForManageYourMCToLoad() throws Exception {
        Logger.logAction("Verifying user is on Manage Your Mastercard page");
        waitForElementToLoadBy(pageTitle, AutomationData.WAIT_TIME_20S);
    }

    /**
     * Verify the Cancel Employee Card is displayed
     *
     * @throws Exception
     */
    @Override
    public void verifyCancelEmployeeCardDisplay() throws Exception {
        Logger.logAction("Verify the content of Cancel Employee Card Tile");
        accountSummary.verifyTextByLocatorAndExpectedText(cancelEmployeeCardTile, LocaleWeb.ManageCard.cancelEmployeeCardTile);
        accountSummary.verifyTextByLocatorAndExpectedText(cancelEmployeeCardTileDesc, LocaleWeb.ManageCard.cancelEmployeeCardTileDesc);
    }

    /**
     * Click on Cancel Employee Card tile on Manage your Mastercard page
     *
     * @throws Exception
     */
    @Override
    public void clickOnCancelEmployeeCardTile() throws Exception {
        Logger.logAction("Clicking on Cancel Employee Card Tile");
        clickElementBy(cancelEmployeeCardTile, AutomationData.WAIT_TIME_20S);
    }

    /**
     * Verify Cancel Employee card is not displayed for ineligible users.
     *
     * @throws Exception
     */
    @Override
    public void verifyCancelEmployeeCardTileNotDisplayed() throws Exception {
        Logger.logAction("Verifying Cancel Employee Card not displayed");
        Assert.assertFalse(isElementExistsOnScreenBy(cancelEmployeeCardTile), "Cancel Employee Card displayed for Employee Credit cards");
    }

    //Setup an Employee Creditcard :

    /**
     * Verify the Setup an  Employee Card tile is displayed
     *
     * @throws Exception
     */
    @Override
    public void verifySetupEmployeeCCDisplay() throws Exception {
        Logger.logAction("Verify the content of Setup Employee Card Tile");
        accountSummary.verifyTextByLocatorAndExpectedText(setupEmployeeCCTile, LocaleWeb.ManageCard.setupEmployeeCardTile);
        accountSummary.verifyTextByLocatorAndExpectedText(setupEmployeeCCTileDesc, LocaleWeb.ManageCard.setupEmployeeCarTileDesc);
    }

    /**
     * Click on Setup an  Employee Card tile on Manage your Mastercard page
     *
     * @throws Exception
     */
    @Override
    public void clickOnSetupEmployeeCardTile() throws Exception {
        Logger.logAction("Clicking on Setup Employee Card Tile");
        clickElementBy(setupEmployeeCCTile, AutomationData.WAIT_TIME_20S);
    }

    /**
     * Verify Setup Employee Card tile is not displayed.
     *
     * @throws Exception
     */
    @Override
    public void verifySetupEmployeeCardTileNotDisplayed() throws Exception {
        Logger.logAction("Verifying Setup Employee Card not displayed");
        Assert.assertFalse(isElementExistsOnScreenBy(setupEmployeeCCTile), "Setup Employee Card displayed for Employee Credit cards and should not be");
    }

    /**
     * Verify the Manage Cash Advance tile is displayed
     *
     * @throws Exception
     */
    @Override
    public void verifyManageCashAdvanceDisplay() throws Exception {
        Logger.logAction("Verify the display and content of Manage Cash Advance Tile");
        common.verifyTextByLocatorAndExpectedText(manageCashAdvTile, LocaleWeb.ManageCard.manageCashAdvanceTile);
        common.verifyTextByLocatorAndExpectedText(manageCashAdvTileDesc, LocaleWeb.ManageCard.manageCashAdvanceTileDesc);
    }

    /**
     * Click on Manage Cash Advance tile on Manage your Mastercard page
     *
     * @throws Exception
     */
    @Override
    public void clickOnManageCashAdvanceTile() throws Exception {
        Logger.logAction("Clicking on Manage Cash Advance Tile");
        clickElementBy(manageCashAdvTile, AutomationData.WAIT_TIME_20S);
    }

    /**
     * Verify Manage Cash Advance Tile is not displayed.
     *
     * @throws Exception
     */
    @Override
    public void verifyManageCashAdvanceTileNotDisplayed() throws Exception {
        Logger.logAction("Verifying Manage Cash Advance Tile not displayed");
        Assert.assertFalse(isElementExistsOnScreenBy(manageCashAdvTile), " Manage Cash Advance Tile is not displayed for Employee Credit cards and should not be");
    }

    /**
     * Click on Back to account link navigate Overview
     *
     * @throws Exception
     */
    @Override
    public void clickAccountDetailsLinkBack() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(accountDetailsTextXpath, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(accountDetailsTextXpath);
    }
}

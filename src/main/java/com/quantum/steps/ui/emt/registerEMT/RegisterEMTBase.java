package com.quantum.steps.ui.emt.registerEMT;

import com.quantum.interfaces.RegisterEMTInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.emt.BOS_getEMTProfile;
import com.quantum.steps.ui.globals.freddy.ElementInLineErrors;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.openqa.selenium.By;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class RegisterEMTBase extends PageObject_Base implements RegisterEMTInterface {

    private static final By getMoneyFasterTxtXpath = By.xpath(String.format("//app-emt//*[contains(text(),'%s')]", LocaleWeb.RegisterEMT.getMoneyFaster));
    private static final By registerButtonXpath = By.xpath("//app-emt//*[@id='emt-register']//button");
    private static final By registerEMTImageXpath = By.xpath("//app-emt//*[@id='register-emt-image']");
    private static final By registerEMTTextXpath = By.xpath("//app-emt//div[contains(@class,'container')]//div[@class='fdc-body1']");
    private static final By registerEMTTakeOverXpath = By.xpath("//app-inline-takeover[@id='emt-register']");
    private static final By registerEMTTakeOverTitleXpath = By.xpath(".//*[@id='emt-register-takeover-title']");
    private static final By registerEMTTakeOverContentXpath = By.xpath(".//*[@class='takeover-body']");
    private static final By registerEMTEmailFDCXpath = By.xpath("//fdc-input[@id='inputEmail']");
    private static final By registerSBEMTEmailFDCXpath = By.xpath("//fdc-input[@id='emt-register-inputemail']");
    private static final By registerEMTEmailInputXpath = By.xpath(".//input[contains(@id,'inputEmail-input')]");
    Takeover registerTakeOver = new Takeover(registerEMTTakeOverXpath,1);
    private static final By takeOverAgreeRegisterButtonXpath = By.xpath(".//*[@id='emt-register-takeover-primary-button']//button");
    private static final By takeOverCancelButtonXpath = By.xpath(".//*[@id='emt-register-takeover-bottom-link']//button");
    private static final By takeOverBannerXpath = By.xpath("//fdc-overlay-banner[@id='emt-register-takeover-banner']//fdc-overlay");
    private static final By takeOverBannerContentXpath = By.xpath(".//div[contains(@class,'dismiss-message')]");
    private static final By takeOverBannerStayButtonXpath = By.xpath(".//*[@id='emt-register-takeover-banner-secondary-button']//button");
    private static final By takeOverBannerLeaveButtonXpath = By.xpath(".//*[@id='emt-register-takeover-banner-primary-button']//button");
    private static final By autoDepositRegisterModalXpath = By.xpath("//fdc-modal[@id='autodeposit-register-modal']");
    private static final By setupAutoDepositButtonXpath = By.xpath(".//*[@id='register-button']/button");
    private static final By mayBeLaterButtonXpath = By.xpath(".//*[@id='cancel-button']/button");
    private static final By modalContent = By.xpath(".//div[@modalcontent]");
    private static final By emailLabelXpath = By.xpath(String.format("//*[contains(text(),'%s')]",LocaleWeb.RegisterEMT.yourEmailAddressLabel));
    private static final By oneBusinessNameMsgXpath = By.xpath(String.format("//div[@class='fdc-body1' and contains(text(),\"%s\")]",LocaleWeb.RegisterEMT.oneBusinessNameMsgSB));
    private static final By legalBusinessNameXpath = By.xpath(String.format("//div[@class='fdc-body1' and contains(text(),\"%s\")]//following-sibling::div[contains(@class,'fdc-subtitle1 bold')]",LocaleWeb.RegisterEMT.oneBusinessNameMsgSB));
    private static final By legalBusinessNameRadioXpath = By.xpath("//input[@name='emt-register-legalname']//following-sibling::label");
    private static final By legalTradeNameRadioXpath = By.xpath("//input[@name='emt-register-tradename']//following-sibling::label");
    private static final By twoBusinessNameMsgXpath = By.xpath("//fdc-radio-button-group//legend");
    private static final By noTradeNameMsgXpath = By.xpath("//fdc-info-bar//div[@role='text']");
    private static final By registerSBEMTEmailInputXpath = By.xpath("//fdc-input[@id='emt-register-inputemail']//input");
    private static final By topNotificationMissingRadioBtnSelectionErr = By.xpath(String.format("//fdc-link//span[contains(text(),'%s')]",LocaleWeb.RegisterEMT.missingSelectionRadioBtn));
    private static final By topNotificationBannerHeader = By.xpath("//fdc-notification-banner//div[@heading]");
    private static final By topNotificationBannerBody = By.xpath("//fdc-notification-banner//p[contains(@class,'fdc-subtitle2')]");
    private static final By businessSelectionMissingXpath = By.xpath("//fdc-radio-button-group//fdc-inline-error//span");

    /**
     * Enum to define the Small Business Profile Name Condition
     */
    public enum SB_EMT_PROFILE_NAME_CONDITION {
        SAME_LEGAL_NAME_TRADE_NAME,
        NOT_SAME_LEGAL_NAME_TRADE_NAME,
        NO_TRADE_NAME,
    }

    @Override
    public void verifyRegisterEMTLandingPage() throws Exception {
        if(AutomationData.isDebitCardSB()){
            common.checkImageElementOnScreen(new ByChained(registerEMTImageXpath, registerEMTImageXpath));
            waitForElementToPresentAndDisplayed(registerButtonXpath, AutomationData.WAIT_TIME_60S);
            waitForElementToPresentAndDisplayed(getMoneyFasterTxtXpath, AutomationData.WAIT_TIME_60S);
            String actualTxt = findElementBy(registerEMTTextXpath).getAttribute("innerText");
            Logger.logComment(String.format("Verifying Txt '%s'",LocaleWeb.RegisterEMT.registerEMTSBTxt));
            Assert.assertTrue(actualTxt.contains(LocaleWeb.RegisterEMT.registerEMTSBTxt),
                    String.format("Expected Txt '%s' not seen on the actual '%s'",LocaleWeb.RegisterEMT.registerEMTSBTxt,actualTxt));
        } else if (AutomationData.isDebitCardRetail()) {
            common.checkImageElementOnScreen(new ByChained(registerEMTImageXpath, registerEMTImageXpath));
            waitForElementToPresentAndDisplayed(registerButtonXpath, AutomationData.WAIT_TIME_60S);
            waitForElementToPresentAndDisplayed(getMoneyFasterTxtXpath, AutomationData.WAIT_TIME_60S);
            String actualTxt = findElementBy(registerEMTTextXpath).getAttribute("innerText");
            Logger.logComment(String.format("Verifying Txt '%s'",LocaleWeb.RegisterEMT.registerEMTTxt));
            Assert.assertTrue(actualTxt.contains(LocaleWeb.RegisterEMT.registerEMTTxt),
                    String.format("Expected Txt '%s' not seen on the actual '%s'",LocaleWeb.RegisterEMT.registerEMTTxt,actualTxt));
        }
    }

    @Override
    public void clickOnRegisterButton() throws Exception {
        waitForElementToPresentAndDisplayed(registerButtonXpath, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(registerButtonXpath);
    }

    @Override
    public void verifyRegisterEMTTakeOver() throws Exception {
        waitForElementToPresentAndDisplayed(registerEMTTakeOverXpath, AutomationData.WAIT_TIME_60S);
        common.verifyPageTitle(LocaleWeb.RegisterEMT.registerForEMTPageTitle);
        waitForElementToPresentAndDisplayed(new ByChained(registerEMTTakeOverXpath,takeOverAgreeRegisterButtonXpath),AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(registerEMTTakeOverXpath,takeOverCancelButtonXpath),AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(registerEMTTakeOverXpath,registerEMTTakeOverTitleXpath),AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(registerEMTTakeOverXpath,registerEMTEmailInputXpath),AutomationData.WAIT_TIME_20S);
        String takeOverTitle = registerTakeOver.getModalTileOrBodyText(registerEMTTakeOverTitleXpath,AutomationData.WAIT_TIME_20S);
        String takeOverBody = registerTakeOver.getModalTileOrBodyText(registerEMTTakeOverContentXpath,AutomationData.WAIT_TIME_20S);
        Assert.assertTrue(takeOverTitle.contains(LocaleWeb.RegisterEMT.registerForInteracTitle),
                String.format("Expected title '%s' not seen on the actual '%s'",LocaleWeb.RegisterEMT.registerForInteracTitle,takeOverTitle));
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.RegisterEMT.youCanRegisterTxt);
        takeOverLabel.add(LocaleWeb.RegisterEMT.sendingInteracTitle);
        takeOverLabel.add(LocaleWeb.RegisterEMT.sendingInteracTxt1);
        takeOverLabel.add(LocaleWeb.RegisterEMT.sendingInteracTxt2);
        takeOverLabel.add(LocaleWeb.RegisterEMT.cancellingInteracTitle);
        takeOverLabel.add(LocaleWeb.RegisterEMT.cancellingInteracTxt1);
        takeOverLabel.add(LocaleWeb.RegisterEMT.cancellingInteracTxt2);
        takeOverLabel.add(LocaleWeb.RegisterEMT.receivingInteracTitle);
        takeOverLabel.add(LocaleWeb.RegisterEMT.receivingInteracTxt);
        takeOverLabel.add(LocaleWeb.RegisterEMT.headsUpLabel);
        takeOverLabel.add(LocaleWeb.RegisterEMT.interacHeadsUpTxt1);
        takeOverLabel.add(LocaleWeb.RegisterEMT.interacHeadsUpTxt2);
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(takeOverBody.contains(label),
                    String.format("'%s' expected label not seen in actual content '%s'", label, takeOverBody));
        });
    }

    @Override
    public void clickOnAgreeAndRegisterButton() throws Exception {
        registerTakeOver.clickOnPrimaryButton(takeOverAgreeRegisterButtonXpath);
    }

    @Override
    public void clickOnTakeOverCancelButton() throws Exception {
        registerTakeOver.clickOnExitButton(takeOverCancelButtonXpath);
    }

    @Override
    public void verifyMandatoryEmailInLineError() throws Exception {
        scrollToElement(registerEMTTakeOverTitleXpath);
        if(AutomationData.isDebitCardRetail()) {
            ElementInLineErrors fdcAmount = new ElementInLineErrors(registerEMTEmailFDCXpath);
            List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RegisterEMT.mandatoryEmailErr));
            fdcAmount.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                    String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        } else if (AutomationData.isDebitCardSB()) {
            ElementInLineErrors fdcAmount = new ElementInLineErrors(registerSBEMTEmailFDCXpath);
            List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RegisterEMT.mandatoryEmailErr));
            fdcAmount.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                    String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        }
    }

    @Override
    public void verifyInvalidFormatEmailInLineError() throws Exception {
        scrollToElement(registerEMTTakeOverTitleXpath);
        if(AutomationData.isDebitCardRetail()) {
            ElementInLineErrors fdcAmount = new ElementInLineErrors(registerEMTEmailFDCXpath);
            List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RegisterEMT.invalidFormatEmailErr));
            fdcAmount.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                    String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        } else if (AutomationData.isDebitCardSB()) {
            ElementInLineErrors fdcAmount = new ElementInLineErrors(registerSBEMTEmailFDCXpath);
            List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RegisterEMT.invalidFormatEmailErr));
            fdcAmount.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                    String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        }
    }

    @Override
    public void verifyInvalidCharacterEmailInLineError() throws Exception {
        scrollToElement(registerEMTTakeOverTitleXpath);
        if(AutomationData.isDebitCardRetail()) {
            ElementInLineErrors fdcAmount = new ElementInLineErrors(registerEMTEmailFDCXpath);
            List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RegisterEMT.invalidCharacterEmailErr));
            fdcAmount.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                    String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        } else if (AutomationData.isDebitCardSB()) {
            ElementInLineErrors fdcAmount = new ElementInLineErrors(registerSBEMTEmailFDCXpath);
            List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RegisterEMT.invalidCharacterEmailErr));
            fdcAmount.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                    String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        }
    }

    @Override
    public void verifyMaxLengthEmailInLineError() throws Exception {
        if(AutomationData.isDebitCardRetail()) {
            ElementInLineErrors fdcAmount = new ElementInLineErrors(registerEMTEmailFDCXpath);
            List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RegisterEMT.emailLengthErr));
            fdcAmount.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                    String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        } else if (AutomationData.isDebitCardSB()) {
            ElementInLineErrors fdcAmount = new ElementInLineErrors(registerSBEMTEmailFDCXpath);
            List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RegisterEMT.emailLengthErr));
            fdcAmount.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                    String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        }
    }

    @Override
    public void enterEmailOnTakeOver(String email) throws Exception {
        if(AutomationData.isDebitCardRetail()) {
            scrollToElement(registerEMTTakeOverTitleXpath);
            ElementInLineErrors fdcAmount = new ElementInLineErrors(registerEMTEmailFDCXpath);
            fdcAmount.wipeOutText(registerEMTEmailInputXpath, AutomationData.WAIT_TIME_60S);
            Logger.logComment(String.format("Entering email address '%s'", email));
            fdcAmount.sendTextToInput(registerEMTEmailInputXpath, email, AutomationData.WAIT_TIME_60S);
        } else if (AutomationData.isDebitCardSB()) {
            scrollToElement(registerEMTTakeOverTitleXpath);
            ElementInLineErrors fdcAmount = new ElementInLineErrors(registerSBEMTEmailFDCXpath);
            fdcAmount.wipeOutText(registerSBEMTEmailInputXpath, AutomationData.WAIT_TIME_60S);
            Logger.logComment(String.format("Entering email address '%s'", email));
            fdcAmount.sendTextToInput(registerSBEMTEmailInputXpath, email, AutomationData.WAIT_TIME_60S);
        }
    }

    @Override
    public void verifyTakeOverExitBannerContent() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(takeOverBannerXpath,takeOverBannerContentXpath), AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(takeOverBannerXpath,takeOverBannerStayButtonXpath), AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(takeOverBannerXpath,takeOverBannerLeaveButtonXpath), AutomationData.WAIT_TIME_60S);
        String content = findElementBy(new ByChained(takeOverBannerXpath,takeOverBannerContentXpath)).getAttribute("innerText");
        Assert.assertTrue(content.contains(LocaleWeb.RegisterEMT.areYouSureTxt),
                String.format("'%s' Expected text not seen in actual Banner content '%s'",LocaleWeb.RegisterEMT.areYouSureTxt,content));
        Assert.assertTrue(content.contains(LocaleWeb.RegisterEMT.progressLostTxt),
                String.format("'%s' Expected text not seen in actual Banner content '%s'",LocaleWeb.RegisterEMT.progressLostTxt,content));
    }

    @Override
    public void clickOnLeaveButtonOnBanner() throws Exception {
        verifyTakeOverExitBannerContent();
        waitForElementToPresentAndDisplayed(new ByChained(takeOverBannerXpath,takeOverBannerLeaveButtonXpath), AutomationData.WAIT_TIME_20S);
        findElementBy(new ByChained(takeOverBannerXpath,takeOverBannerLeaveButtonXpath)).click();
    }

    @Override
    public void verifyRegisteredEMTConfirmationModal() throws Exception {
        waitForElementToPresentAndDisplayed(autoDepositRegisterModalXpath, AutomationData.WAIT_TIME_20S);
        waitForElementToPresentAndDisplayed(new ByChained(autoDepositRegisterModalXpath,setupAutoDepositButtonXpath),AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(autoDepositRegisterModalXpath,mayBeLaterButtonXpath),AutomationData.WAIT_TIME_60S);
        String modalTxt = findElementBy(new ByChained(autoDepositRegisterModalXpath,modalContent)).getAttribute("innerText");
        Logger.logComment(modalTxt);
        Assert.assertTrue(modalTxt.contains(LocaleWeb.RegisterEMT.registrationSuccessTxt),
                String.format("'%s' expected content not seen in actual '%s'",LocaleWeb.RegisterEMT.registrationSuccessTxt,modalTxt));
        Assert.assertTrue(modalTxt.contains(LocaleWeb.RegisterEMT.autoDepositTxt),
                String.format("'%s' expected content not seen in actual '%s'",LocaleWeb.RegisterEMT.registrationSuccessTxt,modalTxt));
        Assert.assertTrue(modalTxt.contains(LocaleWeb.RegisterEMT.autoDepositQuestion),
                String.format("'%s' expected content not seen in actual '%s'",LocaleWeb.RegisterEMT.registrationSuccessTxt,modalTxt));
    }

    @Override
    public void clickOnSetupAutoDeposit() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(autoDepositRegisterModalXpath,setupAutoDepositButtonXpath),AutomationData.WAIT_TIME_60S);
        findElementBy(new ByChained(autoDepositRegisterModalXpath,setupAutoDepositButtonXpath)).click();
    }

    @Override
    public void verifyRegisterForInteracTransferSB(SB_EMT_PROFILE_NAME_CONDITION type) throws Exception {
        String legalName, tradeName;
        waitForElementToPresentAndDisplayed(registerEMTTakeOverXpath, AutomationData.WAIT_TIME_60S);
        common.verifyPageTitle(LocaleWeb.RegisterEMT.registerForEMTPageTitle);
        waitForElementToPresentAndDisplayed(new ByChained(registerEMTTakeOverXpath,takeOverCancelButtonXpath), AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(registerEMTTakeOverXpath,registerEMTTakeOverTitleXpath), AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(registerEMTTakeOverXpath,registerSBEMTEmailInputXpath), AutomationData.WAIT_TIME_20S);
        String takeOverTitle = registerTakeOver.getModalTileOrBodyText(registerEMTTakeOverTitleXpath, AutomationData.WAIT_TIME_20S);
        String takeOverBody = registerTakeOver.getModalTileOrBodyText(registerEMTTakeOverContentXpath, AutomationData.WAIT_TIME_20S);
        switch (type)
        {
            case SAME_LEGAL_NAME_TRADE_NAME : waitForElementToPresentAndDisplayed(new ByChained(registerEMTTakeOverXpath, oneBusinessNameMsgXpath),AutomationData.WAIT_TIME_60S);
                                        legalName = BOS_getEMTProfile.getBusinessLegalName();
                                        Assert.assertEquals(getElementText(legalBusinessNameXpath),legalName);
                                        break;
            case NO_TRADE_NAME : waitForElementToPresentAndDisplayed(new ByChained(registerEMTTakeOverXpath, oneBusinessNameMsgXpath),AutomationData.WAIT_TIME_60S);
                                    waitForElementToPresentAndDisplayed(new ByChained(registerEMTTakeOverXpath, noTradeNameMsgXpath),AutomationData.WAIT_TIME_60S);
                                    legalName = BOS_getEMTProfile.getBusinessLegalName();
                                    Assert.assertEquals(getElementText(legalBusinessNameXpath),legalName);
                                    break;
            case NOT_SAME_LEGAL_NAME_TRADE_NAME : waitForElementToPresentAndDisplayed(new ByChained(registerEMTTakeOverXpath, twoBusinessNameMsgXpath),AutomationData.WAIT_TIME_60S);
                                     legalName = BOS_getEMTProfile.getBusinessLegalName();
                                     tradeName = BOS_getEMTProfile.getBusinessTradeName();
                                     Assert.assertEquals(getElementText(legalBusinessNameRadioXpath),legalName);
                                     Assert.assertEquals(getElementText(legalTradeNameRadioXpath),tradeName);
                                     break;
            default: Assert.fail(String.format("The type of data passed '%s' is NOT a supported option", type));
        }
        Assert.assertTrue(takeOverTitle.contains(LocaleWeb.RegisterEMT.registerForInteracTitle),
                String.format("Expected title '%s' not seen on the actual '%s'",LocaleWeb.RegisterEMT.registerForInteracTitle, takeOverTitle));
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.RegisterEMT.disclaimerMessageSB);
        takeOverLabel.add(LocaleWeb.RegisterEMT.registerMsgSB);
        takeOverLabel.add(LocaleWeb.RegisterEMT.sendingInteracTitle);
        takeOverLabel.add(LocaleWeb.RegisterEMT.sendingFeeTxt1SB);
        takeOverLabel.add(LocaleWeb.RegisterEMT.sendingFeeTxt2SB);
        takeOverLabel.add(LocaleWeb.RegisterEMT.sendingFeeTxt3SB);
        takeOverLabel.add(LocaleWeb.RegisterEMT.sendingFeeTxt4SB);
        takeOverLabel.add(LocaleWeb.RegisterEMT.sendingFeeTxt5SB);
        takeOverLabel.add(LocaleWeb.RegisterEMT.cancellingInteracTitle);
        takeOverLabel.add(LocaleWeb.RegisterEMT.cancellingFeeTxt1SB);
        takeOverLabel.add(LocaleWeb.RegisterEMT.cancellingFeeTxt2SB);
        takeOverLabel.add(LocaleWeb.RegisterEMT.receivingInteracTitle);
        takeOverLabel.add(LocaleWeb.RegisterEMT.receivingFeeTxt1SB);
        takeOverLabel.add(LocaleWeb.RegisterEMT.receivingFeeTxt2SB);
        takeOverLabel.add(LocaleWeb.RegisterEMT.receivingFeeTxt3SB);
        takeOverLabel.add(LocaleWeb.RegisterEMT.headsUpLabel);
        takeOverLabel.add(LocaleWeb.RegisterEMT.interacHeadsUpTxt1);
        takeOverLabel.add(LocaleWeb.RegisterEMT.interacHeadsUpTxt2);
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(takeOverBody.contains(label),
                    String.format("'%s' expected label not seen in actual content '%s'", label, takeOverBody));
        });
    }

    @Override
    public void selectBusinessNameRadioButton() throws Exception {
        Logger.logAction("Selecting Business name radio button");
        clickElementBy(legalBusinessNameRadioXpath, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void verifyTopNotificationBanner() throws Exception {
        Logger.logAction("Verifying top notification banner");
        common.verifyTextByLocatorAndExpectedText(businessSelectionMissingXpath, LocaleWeb.RegisterEMT.missingSelectionRadioBtn);
        common.verifyTextByLocatorAndExpectedText(topNotificationBannerHeader, LocaleWeb.RegisterEMT.topNotificationErrHeader);
        common.verifyTextByLocatorAndExpectedText(topNotificationBannerBody, LocaleWeb.RegisterEMT.topNotificationErrBody);
        common.verifyTextByLocatorAndExpectedText(topNotificationMissingRadioBtnSelectionErr,  LocaleWeb.RegisterEMT.missingSelectionRadioBtn);
        clickElementBy(topNotificationMissingRadioBtnSelectionErr, AutomationData.WAIT_TIME_10S);
        selectBusinessNameRadioButton();
    }
}
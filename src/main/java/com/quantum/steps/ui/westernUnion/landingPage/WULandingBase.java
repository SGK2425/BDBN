package com.quantum.steps.ui.westernUnion.landingPage;

import com.quantum.interfaces.WULandingInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.westernUnion.BOS_InitIntRemitLanding;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import static com.quantum.steps.api.bos.BOS_Base.BodyRs;
import static com.quantum.steps.api.bos.BOS_Base.getResponseNode;

public abstract class WULandingBase extends PageObject_Base implements WULandingInterface {
    // Western Union Landing Page locators
    private final By westernUnionPageTitle = By.xpath("//app-intl-remit//h1");
    private final By westernUnionPageXpath = By.xpath("//app-intl-remit");
    private final By westernUnionEmailTileHeader = By.xpath(String.format("//app-intl-remit-transfer-money//span[contains(text(),'%s')]",LocaleWeb.WesternUnionMoneyTransfer.westernUnionLandingEmailTile));
    private final By westernUnionRegisteredEmail = By.xpath(String.format("//app-intl-remit-transfer-money//span[contains(text(),'%s')]//following-sibling::span",LocaleWeb.WesternUnionMoneyTransfer.westernUnionLandingEmailTile));
    private final By westernUnionEmailEditCTA = By.xpath("//app-intl-remit-transfer-money//fdc-link[@icon='edit']");
    private final By westernUnionNonRegisteredHeading = By.xpath(String.format("//app-intl-remit-register//span[contains(text(),'%s')]",LocaleWeb.WesternUnionMoneyTransfer.westernUnionNonRegisteredHeading));
    private final By westernUnionNonRegisteredBody = By.xpath("//app-intl-remit-register//span[contains(@class,'fdc-body1')]");
    private final By westernUnionRegisterCTA  = By.xpath("//app-intl-remit-register//fdc-button[contains(@id,'intlRemitRegister')]");
    private final By sendMoneyHeaderTextXpath = By.xpath("//app-intl-remit-transfer-money//span[starts-with(@class,'block fdc-title1')]");
    private final By sendMoneyBodyTextXpath = By.xpath("//app-intl-remit-transfer-money//span[starts-with(@class,'fdc-body2')]");
    private final By sendMoneyButtonXpath = By.xpath("//app-intl-remit-transfer-money//fdc-button[@id='intlRemitTransferMoney.id-btn']//button");
    // Western Union Registration Page locators
    private final By wuRegisterPageTitleXpath = By.xpath("//h1[@id='intl-remit-registration-inline-takeover-takeover-title']");
    private final By wuRegisterIntroMsgXpath = By.xpath("(//p[starts-with(@class,'fdc-body1')])[1]");
    private final By wuRegisterHeadsUpMsgXpath = By.xpath("(//p[starts-with(@class,'fdc-body1')])[2]");
    private final By wuRegisterCancelCTA = By.xpath("//fdc-button[@id='intl-remit-registration-inline-takeover-takeover-bottom-link']//button");
    private final By wuRegisterContinueCTA = By.xpath("//fdc-button[@id='intl-remit-registration-inline-takeover-takeover-primary-button']//button");
    private final By wuRegisterEmailLabel = By.xpath("//fdc-input//label[starts-with(@class,'form-field__label')]");
    private final By wuRegisterEmailInputXpath = By.xpath("//fdc-input//input[starts-with(@id,'intl-remit-registration-email-input')]");
    private final By wuRegisterEmailInlineError = By.xpath("//fdc-inline-error//span[starts-with(@id,'inline-error-intl-remit-registration-email-input')]");
    private final By wuRegisterStayCTA = By.xpath("//fdc-button[@id='intl-remit-registrationtakeover-banner-secondary-button']//button");
    private final By wuRegisterLeaveCTA = By.xpath("//fdc-button[@id='intl-remit-registrationtakeover-banner-primary-button']");
    private final By wuRegisterDismissBanner = By.xpath("//fdc-overlay//div[@aria-labelledby='intl-remit-registrationtakeover-banner-banner-header']");
    private final By transferHistoryTabXpath = By.xpath("//app-intl-remit-transfer-money//fdc-tab-container//li[3]");
    private final By sendMoneyTabXpath = By.xpath("//app-intl-remit-transfer-money//fdc-tab-container//li[2]");
    //WU Fraud Modal Locators
    private final By wuFraudModalXpath = By.xpath("//app-fraud-alert-wu");
    private final By wuFraudModalHeadingXpath = By.xpath("//app-fraud-alert-wu//h1[@id='fraud-custom-title']//span[1]");
    private final By wuFraudModalCheckbox = By.xpath("//app-fraud-alert-wu//input[@id='fraud-wu-consent']");
    private final By wuFraudModalCancelBtn = By.xpath("//app-fraud-alert-wu//fdc-button[@id='fraud-alert-wu-takeover-takeover-bottom-link']//button");
    private final By wuFraudModalContinueBtn = By.xpath("//app-fraud-alert-wu//fdc-button[@id='fraud-alert-wu-takeover-takeover-primary-button']//button");
    private final By wuFraudModalStayCTA = By.xpath("//div[contains(@class,'overlay-wrapper')]//fdc-button[@id='fraud-alert-wu-takeover-banner-secondary-button']//button");
    private final By wuFraudModalLeaveCTA = By.xpath("//div[contains(@class,'overlay-wrapper')]//fdc-button[@id='fraud-alert-wu-takeover-banner-primary-button']//button");

    private final By wuEditWUEmailModalBy = By.id("intl-remit-edit-email-modal");
    private final By wuEditWUEmailModalTitle = By.xpath("//h1[@id='intl-remit-edit-email-modal-title']");
    private final By wuCloseBtnEmailModal = By.xpath("//fdc-icon-button//button[@id='intl-remit-edit-email-modal-close-button']");
    private final By wuEditModalIntroBodyTxt = By.id("intl-remit-edit-email-body");
    private final By wuEditModalInfoHeader = By.xpath("//fdc-info-bar//h2");
    private final By wuEditModalInfoBody = By.xpath("//fdc-info-bar//p");
    private final By wuEditModalEmailLabel = By.xpath("//fdc-input[@id='intl-remit-edit-email-email-input']//label");
    private final By wuEditModalEmailInput = By.xpath("//fdc-input[@id='intl-remit-edit-email-email-input']//input");
    private final By wuEditModalContinueCTA = By.id("intl-remit-edit-email-update-button");
    private final By wuEditModalContinueLoader = By.xpath("//fdc-button[@id='intl-remit-edit-email-update-button']//div[@class='loader primary']");
    private final By wuEditModalCancelCTA = By.id("intl-remit-edit-email-cancel-button");
    private final By wuEditModalEmailInlineErr = By.xpath("//fdc-inline-error//span[starts-with(@id,'inline-error-input')]");
    private final By snackBarAlert = By.xpath("//fdc-snackbar//*[contains(@class,'trigger-inOutAnimation')and (@role='alert')]");

    /**
     * Verify the user is on Western Union Landing Page
     * @throws Exception
     */
    @Override
    public void verifyUserIsOnWesternUnionLandingPage() throws Exception {
        Logger.logAction(String.format("Verifying user has landed in Western Union page"));
        waitForElementToLoadBy(westernUnionPageXpath,AutomationData.WAIT_TIME_60S);
        Assert.assertTrue(isElementExistsOnScreenBy(westernUnionPageTitle,AutomationData.WAIT_TIME_5S),"Western Union Money Transfer not loaded.");
        accountSummary.verifyTextByLocatorAndExpectedText(westernUnionPageTitle, LocaleWeb.WesternUnionMoneyTransfer.westernUnionLandingPageTitle);
    }

    /**
     * Verify the Email Tile display on Registered Western Union Money Transfer Landing page
     * @throws Exception
     */
    /**
     * Verify the content on Western Union Non-Registered page
     * @throws Exception
     */
    @Override
    public void verifyContentNonRegisteredLandingPage() throws Exception {
        Logger.logAction("Verifying content on Western Union Non Registered page");
        accountSummary.verifyTextByLocatorAndExpectedText(westernUnionNonRegisteredHeading,LocaleWeb.WesternUnionMoneyTransfer.westernUnionNonRegisteredHeading);
        accountSummary.verifyTextByLocatorAndExpectedText(westernUnionNonRegisteredBody,LocaleWeb.WesternUnionMoneyTransfer.westernUnionNonRegisteredBody);
        accountSummary.verifyTextByLocatorAndExpectedText(westernUnionRegisterCTA,LocaleWeb.WesternUnionMoneyTransfer.westernUnionRegisterCTA);
    }

    @Override
    public void verifyEmailTileOnLandingPage() throws Exception {
        Logger.logAction("Verifying the Email address tile on Landing page");
        accountSummary.verifyTextByLocatorAndExpectedText(westernUnionEmailTileHeader,LocaleWeb.WesternUnionMoneyTransfer.westernUnionLandingEmailTile);
        String emailAddress = BOS_InitIntRemitLanding.getInitIntRemitResponse().jsonPath().get(String.format("%s.%s.%s", getResponseNode(BOS_Base.Node.initIntRemitLanding), BodyRs, BOS_Base.Key.email));
        accountSummary.verifyTextByLocatorAndExpectedText(westernUnionRegisteredEmail,emailAddress);
        accountSummary.verifyTextByLocatorAndExpectedText(westernUnionEmailEditCTA,LocaleWeb.WesternUnionMoneyTransfer.westernUnionLandingEditCTA);
    }

    /**
     * Verify the Send Money Tile feature on Western Union Landing Page
     * @throws Exception
     */
    @Override
    public void verifySendMoneyTileOnWULandingPage() throws Exception {
        Logger.logAction("Checking the content of Send Money Tile on WU Landing Page.");
        //Send Money Header text
        accountSummary.verifyTextByLocatorAndExpectedText(sendMoneyHeaderTextXpath,LocaleWeb.WesternUnionMoneyTransfer.sendMoneyHeaderText);
        //Send Money Body Text
        accountSummary.verifyTextByLocatorAndExpectedText(sendMoneyBodyTextXpath,LocaleWeb.WesternUnionMoneyTransfer.sendMoneyBodyText);
        //Send Money Button
        accountSummary.verifyTextByLocatorAndExpectedText(sendMoneyButtonXpath,LocaleWeb.WesternUnionMoneyTransfer.sendMoneyText);
    }

    /**
     * Click on Western Union Register CTA
     * @throws Exception
     */
    @Override
    public void clickOnWURegisterCTA() throws Exception {
        Logger.logAction("Clicking on Register CTA on Western Union Landing Page");
        clickElement(westernUnionRegisterCTA);
    }

    /**
     * Verify Content on Western Union Registration page
     * @throws Exception
     */
    @Override
    public void verifyContentOnWURegisterPage() throws Exception {
        Logger.logAction("Checking the Content on Western Union Landing Page");
        //Western Union Registration Page Title
        accountSummary.verifyTextByLocatorAndExpectedText(wuRegisterPageTitleXpath,LocaleWeb.WesternUnionMoneyTransfer.wuRegisterPageTitle);
        //Western Union Registration Intro Msg
        accountSummary.verifyTextByLocatorAndExpectedText(wuRegisterIntroMsgXpath,LocaleWeb.WesternUnionMoneyTransfer.wuRegisterIntroMsg);
        //Western Union Registration Email Label
        accountSummary.verifyTextByLocatorAndExpectedText(wuRegisterEmailLabel,LocaleWeb.WesternUnionMoneyTransfer.wuRegisterEmailLabel);
        //Western Union Heads-up Msg
        accountSummary.verifyTextByLocatorAndExpectedText(wuRegisterHeadsUpMsgXpath,LocaleWeb.WesternUnionMoneyTransfer.wuRegisterHeadsUpMsg);
    }

    /**
     * Click Cancel on Western Union Registration Page
     * @throws Exception
     */
    @Override
    public void clickCancelOnWURegisterPage() throws Exception {
        Logger.logAction("Clicking on Cancel CTA on Western Union Registration Page");
        clickElement(wuRegisterCancelCTA);
    }

    /**
     * Click Continue on Western Union Registration Page
     * @throws Exception
     */
    @Override
    public void clickContinueOnWURegisterPage() throws Exception {
        Logger.logAction("Clicking on Continue CTA on Western Union Registration Page");
        clickElement(wuRegisterContinueCTA);
    }

    /**
     * Enter valid email address for Western Union Registration Page
     * @throws Exception
     */
    @Override
    public void enterValidEmailOnWURegisterPage() throws Exception {
        Logger.logAction("Entering email address on Western Union Registration page");
        clearAndSendKeysToTextBox(wuRegisterEmailInputXpath,"abcxyz@bmo.com", 20);
    }

    /**
     * Click on Stay CTA on Western Union Registration Page
     * @throws Exception
     */
    @Override
    public void clickOnStayCTA() throws Exception {
        Logger.logAction("Clicking on Stay CTA on Western Union Registration Page");
        waitForElementToLoadBy(wuRegisterDismissBanner,AutomationData.WAIT_TIME_10S);
        clickElement(wuRegisterStayCTA);
    }

    /**
     * Click on Leave CTA on Western Union Registration Page
     * @throws Exception
     */
    @Override
    public void clickOnLeaveCTA() throws Exception {
        Logger.logAction("Clicking on Leave CTA on Western Union Registration Page");
        waitForElementToLoadBy(wuRegisterDismissBanner,AutomationData.WAIT_TIME_10S);
        clickElement(wuRegisterLeaveCTA);
    }

    /**
     * Click on Money Transfer history tab on WU Money Transfer Landing Page
     * @throws Exception
     */
    @Override
    public void clickOnTransferHistoryTab() throws Exception {
        Logger.logAction("Clicking on Transfer History Tab");
        waitForElementToLoadBy(transferHistoryTabXpath,AutomationData.WAIT_TIME_10S);
        clickElement(transferHistoryTabXpath);
    }

    /**
     * Click on Send Money Button on WU Money Transfer Landing Page
     * @throws Exception
     */
    @Override
    public void clickOnSendMoneyBtn() throws Exception {
        Logger.logAction("Clicking on Send Money Button on Western Union Landing Page");
        waitForElementToLoadBy(sendMoneyButtonXpath,AutomationData.WAIT_TIME_10S);
        clickElement(sendMoneyButtonXpath);
    }

    /**
     * Click on Send Money tab on WU Money Transfer Landing Page
     * @throws Exception
     */
    @Override
    public void clickOnSendMoneyTab() throws Exception {
        Logger.logAction("Clicking on Send Money tab on Western Union Landing Page");
        clickElement(sendMoneyTabXpath);
    }

    /**
     * Check if the Fraud Modal is displayed for WU Money Transfer
     * @throws Exception
     */
    @Override
    public void checkForFraudModal() throws Exception {
        Logger.logAction("Checking for Fraud Modal takeover to be displayed");
        if(isElementExistsOnScreenBy(wuFraudModalXpath)){
            Logger.logComment("Fraud Modal message is displayed");
            //Fraud Modal heading
            accountSummary.verifyTextByLocatorAndExpectedText(wuFraudModalHeadingXpath,LocaleWeb.WesternUnionMoneyTransfer.wuFraudModalHeading);
        } else {
            Logger.logComment("Fraud Modal takeover is not displayed");
        }
    }

    /**
     * Click on the Fraud Modal takeover checkbox
     * @throws Exception
     */
    @Override
    public void clickOnFraudModalCheckbox() throws Exception {
        Logger.logAction("Clicking on Fraud Modal checkbox");
        clickElement(wuFraudModalCheckbox);
    }

    /**
     * Click on Cancel CTA for Fraud modal takeover
     * @throws Exception
     */
    @Override
    public void clickCancelOnFraudModal() throws Exception {
        Logger.logAction("Clicking on Cancel CTA for Fraud Modal takeover");
        clickElement(wuFraudModalCancelBtn);
    }

    /**
     * Click on Continue CTA for Fraud modal takeover
     * @throws Exception
     */
    @Override
    public void clickContinueOnFraudModal() throws Exception {
        Logger.logAction("Clicking on Cancel CTA for Fraud Modal takeover");
        clickElement(wuFraudModalContinueBtn);
    }

    /**
     * Click on Stay CTA on Fraud Modal dismiss banner
     * @throws Exception
     */
    @Override
    public void wuFraudModalClickOnStayCTA() throws Exception {
        Logger.logAction("Clicking on Stay CTA on the Fraud Modal dismiss banner");
        waitForElementToLoadBy(wuFraudModalStayCTA,AutomationData.WAIT_TIME_10S);
        clickElement(wuFraudModalStayCTA);
    }

    /**
     * Click on Leave CTA on Fraud Modal dismiss banner
     * @throws Exception
     */
    @Override
    public void wuFraudModalClickOnLeaveCTA() throws Exception {
        Logger.logAction("Clicking on Leave CTA on the Fraud modal dismiss banner");
        waitForElementToLoadBy(wuFraudModalLeaveCTA,AutomationData.WAIT_TIME_10S);
        clickElement(wuFraudModalLeaveCTA);
    }

    /**
     * Verify the inline errors on WU Registration page
     * @throws Exception
     */
    @Override
    public void verifyEmailAddressErrors() throws Exception {
        Logger.logAction("Verifying the error scenarios on Email address field while registering to Western Union");
        Logger.logComment("Verifying Mandatory error");
        clickContinueOnWURegisterPage();
        common.verifyTextByLocatorAndExpectedText(wuRegisterEmailInlineError,LocaleWeb.WesternUnionMoneyTransfer.wuEmailMandatoryErr);
        Logger.logComment("Verifying Format error");
        clearAndSendKeysToTextBox(wuRegisterEmailInputXpath,"@@31212.asd", 10);
        common.verifyTextByLocatorAndExpectedText(wuRegisterEmailInlineError,LocaleWeb.WesternUnionMoneyTransfer.wuEmailFormatErr);
        Logger.logComment("Verifying Special Char error");
        clearAndSendKeysToTextBox(wuRegisterEmailInputXpath,"ASQW!1!@", 10);
        common.verifyTextByLocatorAndExpectedText(wuRegisterEmailInlineError,LocaleWeb.WesternUnionMoneyTransfer.wuEmailSplCharsErr);
        Logger.logComment("Verifying Max Length error");
        clearAndSendKeysToTextBox(wuRegisterEmailInputXpath,generateText(62),65,true);
        common.verifyTextByLocatorAndExpectedText(wuRegisterEmailInlineError,LocaleWeb.WesternUnionMoneyTransfer.wuEmailMaxLengthErr);
    }

    /**
     * Verifying components and content on Edit Western Union Email Address modal
     * @throws Exception
     */
    @Override
    public void verifyEditWUEmailAddressModal() throws Exception {
        Logger.logAction("Verifying the components and content on Edit Western Union Email Address modal");
        common.verifyTextByLocatorAndExpectedText(wuEditWUEmailModalTitle, LocaleWeb.WesternUnionMoneyTransfer.wuEditModalHeader);
        Assert.assertTrue(isElementExistsOnScreenBy(wuCloseBtnEmailModal, AutomationData.WAIT_TIME_3S),"Close button should be displayed.");
        WebElement introMsg = getElementChainedByAndTime(wuEditWUEmailModalBy, wuEditModalIntroBodyTxt,
                AutomationData.WAIT_TIME_3S);
        verifyElementAttributeTextAlphanumeric(introMsg,"innerText", LocaleWeb.WesternUnionMoneyTransfer.wuEditModalIntroMsg,true);
        common.verifyTextByLocatorAndExpectedText(wuEditModalInfoHeader, LocaleWeb.WesternUnionMoneyTransfer.wuEditModalCalloutHeader);
        common.verifyTextByLocatorAndExpectedText(wuEditModalInfoBody, LocaleWeb.WesternUnionMoneyTransfer.wuEditModalCalloutBody);
        common.verifyTextByLocatorAndExpectedText(wuEditModalEmailLabel, LocaleWeb.WesternUnionMoneyTransfer.wuEditModalEmailLabel);
        Assert.assertTrue(isElementExistsOnScreenBy(wuEditModalContinueCTA, AutomationData.WAIT_TIME_3S),"Continue button should be displayed.");
        Assert.assertTrue(isElementExistsOnScreenBy(wuEditModalCancelCTA, AutomationData.WAIT_TIME_3S),"Cancel button should be displayed.");
    }

    /**
     * Enter "email" to the Email address field on Edit Western Union Email Address modal
     * @param email
     * @throws Exception
     */
    @Override
    public void inputEmailAddressEditWUEmailAddress(String email) throws Exception {
        Logger.logAction(String.format("Entering '%s' in the Email address field",email));
        clearAndSendKeysToTextBox(wuEditModalEmailInput, email, 65, true);
    }

    /**
     * Click Continue on Edit Western Union Email Address Modal
     * @throws Exception
     */
    @Override
    public void clickContinueOnEditWUEmailModal() throws Exception {
        Logger.logAction("Clicking on Continue CTA on Edit Western Union Email Address Modal");
        clickElement(wuEditModalContinueCTA);
    }

    /**
     * Verify loading state on Continue on Edit Western Union Email Address Modal
     * @throws Exception
     */
    @Override
    public void verifyLoadingStateOnContinueBtnEditWUModal() throws Exception {
        Logger.logAction("Verifying the loading state on Continue button");
        waitForAnElementPresenceToBeLocatedBy(wuEditModalContinueLoader, AutomationData.WAIT_TIME_10S);
    }
    /**
     * Click Cancel on Edit Western Union Email Address Modal
     * @throws Exception
     */
    @Override
    public void clickCancelOnEditWUEmailModal() throws Exception {
        Logger.logAction("Clicking on Cancel CTA on Edit Western Union Email Address Modal");
        clickElement(wuEditModalCancelCTA);
    }

    /**
     * Click Close button on Edit Western Union Email Address Modal
     * @throws Exception
     */
    @Override
    public void clickCloseBtnOnEditWUEmailModal() throws Exception {
        Logger.logAction("Clicking on Close modal button on Edit Western Union Email Address Modal");
        clickElement(wuCloseBtnEmailModal);
    }

    /**
     * Verify inline errors on Edit Western Union Email Address modal
     * @throws Exception
     */
    @Override
    public void verifyInlineErrorsOnEditWUModal() throws Exception {
        Logger.logAction("Verifying all the errors on Edit Western Union Email Address Modal");

        Logger.logComment("Verifying email same as existing one on profile error");
        clickContinueOnEditWUEmailModal();
        common.verifyTextByLocatorAndExpectedText(wuEditModalEmailInlineErr, LocaleWeb.WesternUnionMoneyTransfer.wuEmailSameAsPreviousErr);

        Logger.logComment("Verifying mandatory inline error");
        clearTextBox(wuEditModalEmailInput,60);
        clickContinueOnEditWUEmailModal();
        common.verifyTextByLocatorAndExpectedText(wuEditModalEmailInlineErr, LocaleWeb.WesternUnionMoneyTransfer.wuEmailMandatoryErr);

        Logger.logComment("Verifying format inline error");
        inputEmailAddressEditWUEmailAddress("test@@testing.ca.ca");
        common.verifyTextByLocatorAndExpectedText(wuEditModalEmailInlineErr, LocaleWeb.WesternUnionMoneyTransfer.wuEmailFormatErr);

        Logger.logComment("Verifying Special Character inline error");
        inputEmailAddressEditWUEmailAddress("1assw!sdsa%@test.ca");
        common.verifyTextByLocatorAndExpectedText(wuEditModalEmailInlineErr, LocaleWeb.WesternUnionMoneyTransfer.wuEmailSplCharsErr);

        Logger.logComment("Verifying Max length inline error");
        inputEmailAddressEditWUEmailAddress(generateText(62));
        common.verifyTextByLocatorAndExpectedText(wuEditModalEmailInlineErr, LocaleWeb.WesternUnionMoneyTransfer.wuEmailMaxLengthErr);
    }

    /**
     * Verify sucess snackbar is displayed once email is updated on Edit Western Union Email Address modal
     * @throws Exception
     */
    @Override
    public void verifyEditEmailSuccessAlert() throws Exception {
        Logger.logAction("Verifying the success alert when email is updated");
        waitForAnElementPresenceToBeLocatedBy(snackBarAlert, AutomationData.WAIT_TIME_30S);
    }

    /**
     * Click on Edit link on Western Union Landing page
     * @throws Exception
     */
    @Override
    public void clickEmailEditCTA() throws Exception {
        Logger.logAction("Verify the user is clicking Edit button");
        clickElementBy(westernUnionEmailEditCTA, AutomationData.WAIT_TIME_3S);
    }

    /**
     * Verify the Edit Western Union Email Address modal is displayed
     * @throws Exception
     */
    @Override
    public void verifyEditEmailModalDisplayed() throws Exception {
        Logger.logAction("Verifying Edit WU email address modal is displayed.");
        waitForAnElementPresenceToBeLocatedBy(wuEditWUEmailModalBy, AutomationData.WAIT_TIME_30S);
        Assert.assertTrue(isElementExistsOnScreenBy(wuEditWUEmailModalTitle, AutomationData.WAIT_TIME_5S));
    }
}
package com.quantum.steps.ui.cardRegistration;

import com.quantum.interfaces.DebitCardRegistrationInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.db.DataBaseOLB;
import com.quantum.steps.ui.globals.freddy.OverlayBanner;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import static org.testng.Assert.assertTrue;

/**
 * @Author - Created by Meradel on Jan/29
 */
public abstract class DebitCardRegistrationBase extends PageObject_Base implements DebitCardRegistrationInterface {

    private static OverlayBanner ob = null;
    private static final String RED_TEXT_BOX_COLOR = "1px solid rgb(200, 20, 20)";
    private static final String RED_TEXT_COLOR = "rgba(200, 20, 20, 1)";
    private static final By debitCardRegistrationPage = By.xpath(".//*[@class='inline-takeover']");
    private static final By debitCardRegistrationPageTitle = By.xpath(String.format("//app-inline-takeover//*[text()='%s']", LocaleWeb.DebitCardRegistration.debitCardTitle));
    private static final By debitCardRegistrationPageStepper3 = By.xpath(String.format("//ion-router-outlet//fdc-stepper-group//*[contains(text(),'%s')]", LocaleWeb.DebitCardRegistration.getRegistrationStepper3Txt));
    private static final By debitCardRegistrationStepOneTitle = By.xpath("//*[@class='bmo-container no-marg']");
    private static final By debitCardRegistrationStepTwoTitle = By.xpath("//*[@class='bmo-container no-marg']");
    private static final By enterDetailsStepCardNumber = By.cssSelector("form [class*='fdc-col'] fdc-input:first-child input");
    private static final By enterDetailsStepPhoneNumber = By.cssSelector("form [class*='fdc-col'] fdc-input:last-child input");

    private static final By overlayBannerBy = By.xpath("//fdc-overlay");
    private static final By dismissalBannerHeader = By.xpath("//*[@class='overlay-wrapper freddy-dialog']//h2");
    private static final By dismissalBannerContent = By.xpath("//*[@class='overlay-wrapper freddy-dialog']//p");
    private static final By dismissalBannerLeaveButton = By.xpath(String.format("//fdc-button//span[contains(text(),'%s')]", LocaleWeb.DebitCardRegistration.dismissalBannerLeaveBtnText));
    private static final By dismissalBannerStayButton = By.xpath(String.format("//fdc-button//span[contains(text(),'%s')]", LocaleWeb.DebitCardRegistration.dismissalBannerStayBtnText));
    private static final By registerWithoutAddedFeaturesButton = By.xpath(String.format("//fdc-button//span[contains(text(),'%s')]", LocaleWeb.DebitCardRegistration.registerWithoutAddedFeatures));
    private static final By quickSetupTermsLink = By.xpath(String.format("//fdc-link//span[contains(text(),'%s')]", LocaleWeb.DebitCardRegistration.quickSetupTermsLinkText));
    private static final By quickSetupTermsPageHeader = By.xpath(String.format("//h1[@id='rcc-modal-modal-title']//div[text()='%s']", LocaleWeb.DebitCardRegistration.quickSetupTermsPageHeader));
    private static final By quickSetupTermsPageCloseButton = By.xpath("//button[@id='rcc-modal-modal-close-button']");
    private static final By eBankingServiceAgreementLink = By.xpath(String.format("//app-multi-platform-link//fdc-link//span[text()='%s']", LocaleWeb.DebitCardRegistration.eBankingServiceAgreementLinkText));
    private static final By eBankingServiceAgreementPageHeader = By.xpath(String.format("//div[@class='popupContent']//*[text()='%s']", LocaleWeb.DebitCardRegistration.eBankingServiceAgreementPageHeader));
    private static final By eBankingServiceAgreementPageCloseButtonIOS = By.xpath(String.format("//*[@label='%s']", LocaleWeb.DebitCardRegistration.stopText));
    private static final By eBankingServiceAgreementPageCloseButtonAndroid = By.xpath(String.format("//*[@content-desc='%s']", LocaleWeb.DebitCardRegistration.navigateUp));
    private static final By leavingNotificationHeaderIOS = By.xpath(String.format("//*[@label='%s']", LocaleWeb.DebitCardRegistration.leavingNotificationHeader));
    private static final By leavingNotificationHeaderAndroid = By.xpath("//*[contains(@resource-id,'android:id/alertTitle')]");
    private static final By leavingNotificationContentIOS = By.xpath(String.format("//*[@label='%s']", LocaleWeb.DebitCardRegistration.leavingNotificationContent));
    private static final By leavingNotificationContentAndroid = By.xpath("//*[contains(@resource-id,'android:id/scrollView')]");
    private static final By leavingNotificationNoStayButtonIOS = By.xpath(String.format("//*[@label='%s']", LocaleWeb.DebitCardRegistration.leavingNotificationNoStayButton));
    private static final By leavingNotificationNoStayButtonAndroid = By.xpath("//*[contains(@resource-id,'android:id/button2')]");
    private static final By leavingNotificationYesLeaveButtonIOS = By.xpath(String.format("//*[@label='%s']", LocaleWeb.DebitCardRegistration.leavingNotificationYesLeaveButton));
    private static final By leavingNotificationYesLeaveButtonAndroid = By.xpath("//*[contains(@resource-id,'android:id/button1')]");
    private static final By continueButton = By.xpath(String.format("//div[@class='show-small-screen-button-layout']//fdc-button//span[text()='%s']", LocaleWeb.DebitCardRegistration.continueButtonText));
    private static final By cancelButton = By.xpath(String.format("//div[@class='show-small-screen-button-layout']//fdc-button//span[text()='%s']", LocaleWeb.DebitCardRegistration.cancelButtonText));
    private static final String letsVerifyItIsYouHeader = String.format("//otp-scroller//otp-content//*[text()=\"%s\"]", LocaleWeb.DebitCardRegistration.letsVerifyItIsYouHeader);
    private static final By otpFlowNextButton = By.xpath("//otp-button//*[@type='button']");
    private static final By requestACodeHeader = By.xpath(String.format("//otp-scroller//otp-content//*[text()=' %s ']", LocaleWeb.DebitCardRegistration.requestACodeHeader));
    private static final By smsTextRadioButton = By.xpath(String.format("//otp-radio-button//*[text()='%s']", LocaleWeb.DebitCardRegistration.smsTextRadioButtonLabel));
    private static final By otpFlowSendCodeButton = By.xpath(String.format("//otp-button//*[text()='%s']", LocaleWeb.DebitCardRegistration.sendCodeButtonText));
    private static final By otpFlowConfirmButton = By.xpath(String.format("//otp-button//*[text()='%s']", LocaleWeb.DebitCardRegistration.confirmButtonText));
    private static final By verificationCodeInputField = By.xpath("//otp-input//*[@id='otp-input']");
    private static final By createPasswordInputField = By.xpath("//input[starts-with(@id,'password-input')]");
    private static final String newPasswordCriteriaDynamicXpath = "//app-new-password-criteria//*[text()=\"%s\"]";
    private static final By specialCharacterInfoIcon = By.xpath("//*[@id='specialCharacterInfo-ariaDescribedby-btn']");
    private static final By criteriaUnmetXIcon = By.xpath("//*[@class=\"criterion-icon icon negative\"] ");
    private static final By specialCharacterInfoPopupContent = By.xpath("//*[@id='specialCharacterInfo-popover-content']");
    private static final By specialCharacterInfoPopupCloseButton = By.xpath("//*[@id='specialCharacterInfo-popover-close-btn']");
    private static final By savePasswordButton = By.xpath(String.format("//div[@class='show-small-screen-button-layout']//fdc-button//span[text()='%s']", LocaleWeb.DebitCardRegistration.savePasswordText));
    private static final By youAreGoodToGoHeader = By.xpath(String.format("//ion-router-outlet//h2[text()=\"%s\"]", LocaleWeb.DebitCardRegistration.youAreGoodToGo));
    private static final By debitCardNumberFieldInlineError = By.xpath(String.format("//fdc-inline-error//*[contains(text(),'%s')]", LocaleWeb.DebitCardRegistration.enterAll16DigitsOfYourDebitCardNumber));
    private static final By phoneNumberFieldInlineError = By.xpath(String.format("//fdc-inline-error//*[contains(text(),'%s')]", LocaleWeb.DebitCardRegistration.enterAll10DigitsOfYourPhoneNumber));
    private static final By thisWontWorkBannerErrorHeader = By.xpath(String.format("//fdc-notification-banner//*[contains(text(),\"%s\")]", LocaleWeb.DebitCardRegistration.thisWontWorkBannerErrorHeader));
    private static final By youAreGoodToGoBannerErrorHeader = By.xpath(String.format("//fdc-notification-banner//*[contains(text(),\"%s\")]", LocaleWeb.DebitCardRegistration.youAreGoodToGoBannerErrorHeader));
    private static final By invalidCardAndPhoneNumberBannerErrorMS = By.xpath(String.format("//fdc-notification-banner//*[contains(text(),'%s')]", LocaleWeb.DebitCardRegistration.invalidCardAndPhoneNumberBannerErrorMS));
    private static final By bannerErrorPhoneNumberLink = By.xpath(String.format("//fdc-notification-banner//*[contains(text(),'%s')]", LocaleWeb.DebitCardRegistration.enterAll10DigitsOfYourPhoneNumber));
    private static final By bannerErrorDebitCardNumberLink = By.xpath(String.format("//fdc-notification-banner//*[contains(text(),'%s')]", LocaleWeb.DebitCardRegistration.enterAll16DigitsOfYourDebitCardNumber));
    private static final By bannerErrorInformationDoesNotMatchMS = By.xpath(String.format("//fdc-notification-banner//*[contains(text(),\"%s\")]", LocaleWeb.DebitCardRegistration.informationMismatchBannerErrorMS));
    private static final By bannerErrorDebitCardAlreadyRegisteredMS = By.xpath(String.format("//fdc-notification-banner//*[contains(text(),\"%s\")]", LocaleWeb.DebitCardRegistration.cardAlreadyRegisterMS));
    private static final By bannerErrorTryingToRegisterCreditCardMS = By.xpath(String.format("//fdc-notification-banner//*[contains(text(),\"%s\")]", LocaleWeb.DebitCardRegistration.youAreTryingToRegisterUsingCreditCardMS));
    private static final By bannerErrorTryingToRegisterSmallBusinessCardMS = By.xpath(String.format("//fdc-notification-banner//*[contains(text(),\"%s\")]", LocaleWeb.DebitCardRegistration.youAreTryingToRegisterUsingSmallBusinessCardMS));
    private static final By bannerErrorBackToSignInLink = By.xpath(String.format("//fdc-notification-banner//*[contains(text(),'%s')]", LocaleWeb.DebitCardRegistration.backToSignIn));
    private static final By goToCreditCardRegistrationLink = By.xpath(String.format("//fdc-notification-banner//*[contains(text(),'%s')]", LocaleWeb.DebitCardRegistration.goToCreditCardRegistration));

    @Override
    public void navigateToDebitCardRegistrationStepOne() throws Exception {
        assertTrue(findElementBy(debitCardRegistrationPageTitle).isDisplayed(), "Debit card registration page title is not displayed");
        assertTrue(findElementBy(debitCardRegistrationStepOneTitle).isDisplayed(), "Debit card registration page step one title is not displayed");
        common.verifyTextByContainText(LocaleWeb.DebitCardRegistration.registrationStepper1Txt);
        common.verifyTextByContainText(LocaleWeb.DebitCardRegistration.stepOneTitle);
    }

    @Override
    public void verifyDebitCardRegistrationStepOnePageContext() throws Exception {
        common.verifyTextByContainText(LocaleWeb.DebitCardRegistration.mainBodyText1);
        common.verifyTextByContainText(LocaleWeb.DebitCardRegistration.mainBodyText2);
        common.verifyTextByContainText(LocaleWeb.DebitCardRegistration.AFEOption1);
        common.verifyTextByContainText(LocaleWeb.DebitCardRegistration.AFEOption2);
        common.verifyTextByContainText(LocaleWeb.DebitCardRegistration.AFEOption3Interac);
        common.verifyTextByContainText(LocaleWeb.DebitCardRegistration.AFEOption3eTransfer);
        common.verifyTextByContainText(LocaleWeb.DebitCardRegistration.AFEOption4);
        common.verifyTextByContainText(LocaleWeb.DebitCardRegistration.AFEOption5);
    }

    @Override
    public void navigateToDebitCardRegistrationStepTwo() throws Exception {
        assertTrue(findElementBy(debitCardRegistrationStepTwoTitle).isDisplayed(), "Debit card registration page step two title is not displayed");
        common.verifyTextByContainText(LocaleWeb.DebitCardRegistration.registrationStepper2Txt);
        common.verifyTextByContainText(LocaleWeb.DebitCardRegistration.stepTwoTitle);
    }

    @Override
    public void verifyDebitCardRegistrationStepTwoPageContext() throws Exception {
        common.verifyTextByContainText(LocaleWeb.DebitCardRegistration.stepTwoCardNumberInputLabel);
        common.verifyTextByContainText(LocaleWeb.DebitCardRegistration.stepTwoCardNumberTip);
        common.verifyTextByContainText(LocaleWeb.DebitCardRegistration.stepTwoPhoneNumberInputLabel);
        common.verifyTextByContainText(LocaleWeb.DebitCardRegistration.stepTwoPhoneNumberTip);
    }

    @Override
    public void enterCardNumber(String cardNumber) throws Exception {
        Logger.logComment(String.format("Enter debit card number %s", cardNumber));
        waitForElementToPresentAndDisplayed(enterDetailsStepCardNumber, AutomationData.WAIT_TIME_60S);
        clearAndSendKeysToTextBox(enterDetailsStepCardNumber, cardNumber, 1);
    }

    @Override
    public void enterPhoneNumber(String phoneNumber) throws Exception {
        Logger.logComment(String.format("Enter debit phone number %s", phoneNumber));
        waitForElementToPresentAndDisplayed(enterDetailsStepPhoneNumber, AutomationData.WAIT_TIME_60S);
        clearAndSendKeysToTextBox(enterDetailsStepPhoneNumber, phoneNumber, 1);
    }

    @Override
    public void enterCardAndPhoneNumber(String cardNumber, String phoneNumber) throws Exception {
        Logger.logComment(String.format("Enter debit card number %s and phone number %s", cardNumber, phoneNumber));
        waitForElementToPresentAndDisplayed(enterDetailsStepCardNumber, AutomationData.WAIT_TIME_60S);
        clearAndSendKeysToTextBox(enterDetailsStepCardNumber, cardNumber, 1);
        waitForElementToPresentAndDisplayed(enterDetailsStepPhoneNumber, AutomationData.WAIT_TIME_60S);
        clearAndSendKeysToTextBox(enterDetailsStepPhoneNumber, phoneNumber, 1);
    }

    @Override
    public void verifyDismissalBanner() throws Exception {
        ob = new OverlayBanner
                .Builder(overlayBannerBy)
                .withBannerHeader(dismissalBannerHeader)
                .withBannerBody(dismissalBannerContent)
                .withBannerBtnStay(dismissalBannerStayButton)
                .withBannerBtnLeave(dismissalBannerLeaveButton)
                .build();
        //verify overlayHeader
        assertTrue(ob.isOverlayBannerPresent());
        assertTrue(ob.checkBannerHeader());
        assertTrue(ob.checkBannerBody());
        assertTrue(ob.checkBannerStayBtn());
        assertTrue(ob.checkBannerLeaveBtn());

        // click on Stay button
        clickStayButton();

        // verify user is still in debit card registration page
        WebElement debitCardRegistrationStepTitleElement = getElementChainedByAndTime(debitCardRegistrationPage, debitCardRegistrationPageTitle,
                AutomationData.WAIT_TIME_30S);
        verifyInnerText(debitCardRegistrationStepTitleElement, LocaleWeb.DebitCardRegistration.debitCardTitle, true);

        // click on cancel button to exit
        WebElement cancelBtnElement = getElementChainedByAndTime(debitCardRegistrationPage, cancelButton, AutomationData.WAIT_TIME_30S);
        cancelBtnElement.click();

        // click on Leave button
        clickLeaveButton();
    }

    @Override
    public void clickLeaveButton() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(dismissalBannerLeaveButton, AutomationData.WAIT_TIME_20S);
        findElementBy(dismissalBannerLeaveButton).click();
    }

    @Override
    public void clickStayButton() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(dismissalBannerStayButton, AutomationData.WAIT_TIME_20S);
        findElementBy(dismissalBannerStayButton).click();
    }

    @Override
    public void navigateToRegistrationExperiencePage() throws Exception {
        throw new Exception("Not yet implemented for mobile app !!!");
    }

    @Override
    public void clickRegisterWithoutAddedFeaturesButton() throws Exception {
        waitForElementToPresentAndDisplayed(registerWithoutAddedFeaturesButton, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(registerWithoutAddedFeaturesButton);
    }

    @Override
    public void clickQuickSetupTermsLink() throws Exception {
        waitForElementToPresentAndDisplayed(quickSetupTermsLink, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(quickSetupTermsLink);
    }

    @Override
    public void navigateToQuickSetupTermsPage() throws Exception {
        assertTrue(findElementBy(quickSetupTermsPageHeader).isDisplayed(), "Quick setup terms page is not displayed");
        common.verifyTextByContainText(LocaleWeb.DebitCardRegistration.quickSetupTermsPageBlock1);
    }

    @Override
    public void clickQuickSetupTermsPageCloseIcon() throws Exception {
        clickElement(quickSetupTermsPageCloseButton);
    }

    @Override
    public void clickElectronicBankingServiceAgreementLink() throws Exception {
        clickElement(eBankingServiceAgreementLink);
    }

    @Override
    public void navigateToElectronicBankingServiceAgreementPage() throws Exception {
        waitForElementToLoadBy(eBankingServiceAgreementPageHeader, AutomationData.WAIT_TIME_30S);
        assertTrue(findElementBy(eBankingServiceAgreementPageHeader).isDisplayed(), "Electronic banking services agreement page is not displayed");
        common.verifyTextByContainText(LocaleWeb.DebitCardRegistration.eBankingServiceAgreementContentText1);
    }

    @Override
    public void clickElectronicBankingServiceAgreementPageCloseIcon() throws Exception {
        if (isIOS()) {
            clickElementBy(eBankingServiceAgreementPageCloseButtonIOS, AutomationData.WAIT_TIME_20S);
        } else {
            clickElementBy(eBankingServiceAgreementPageCloseButtonAndroid, AutomationData.WAIT_TIME_20S);
        }
    }

    @Override
    public void verifyLeaveOrStayConfirmationPopup() throws Exception {
        if (isIOS()) {
            waitForAnElementPresenceToBeLocatedBy(leavingNotificationHeaderIOS, AutomationData.WAIT_TIME_30S);
            Assert.assertTrue(isElementExistsOnScreenBy(leavingNotificationHeaderIOS, AutomationData.WAIT_TIME_20S), "unable to verify the leaving soon title on native pop up");
            Assert.assertTrue(isElementExistsOnScreenBy(leavingNotificationContentIOS, AutomationData.WAIT_TIME_20S), "unable to verify the leaving soon title1 on native pop up");
            Assert.assertTrue(isElementExistsOnScreenBy(leavingNotificationNoStayButtonIOS, AutomationData.WAIT_TIME_20S), "unable to verify the no stay button on native pop up");
            Assert.assertTrue(isElementExistsOnScreenBy(leavingNotificationYesLeaveButtonIOS, AutomationData.WAIT_TIME_20S), "unable to verify the yes please button on native pop up");
        } else {
            waitForAnElementPresenceToBeLocatedBy(leavingNotificationHeaderAndroid, AutomationData.WAIT_TIME_30S);
            Assert.assertTrue(isElementExistsOnScreenBy(leavingNotificationHeaderAndroid, AutomationData.WAIT_TIME_20S), "unable to verify the leaving soon title on native pop up");
            Assert.assertTrue(isElementExistsOnScreenBy(leavingNotificationContentAndroid, AutomationData.WAIT_TIME_20S), "unable to verify the leaving soon title1 on native pop up");
            Assert.assertTrue(isElementExistsOnScreenBy(leavingNotificationNoStayButtonAndroid, AutomationData.WAIT_TIME_20S), "unable to verify the no stay button on native pop up");
            Assert.assertTrue(isElementExistsOnScreenBy(leavingNotificationYesLeaveButtonAndroid, AutomationData.WAIT_TIME_20S), "unable to verify the yes please button on native pop up");
        }
    }

    @Override
    public void clickNoStayButtonOnLeavingNotification() throws Exception {
        if (isIOS()) {
            clickElementBy(leavingNotificationNoStayButtonIOS, AutomationData.WAIT_TIME_30S);
        } else {
            clickElementBy(leavingNotificationNoStayButtonAndroid, AutomationData.WAIT_TIME_30S);
        }
    }

    @Override
    public void clickYesLeaveButtonOnLeavingNotification() throws Exception {
        if (isIOS()) {
            clickElementBy(leavingNotificationYesLeaveButtonIOS, AutomationData.WAIT_TIME_30S);
        } else {
            clickElementBy(leavingNotificationYesLeaveButtonAndroid, AutomationData.WAIT_TIME_30S);
        }
    }

    @Override
    public void clickContinueButton() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(continueButton, AutomationData.WAIT_TIME_60S);
        findElementBy(continueButton).click();
    }

    @Override
    public void clickCancelButton() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(cancelButton, AutomationData.WAIT_TIME_60S);
        findElementBy(cancelButton).click();
    }


    @Override
    public void completeOtpAuthentication() throws Exception {
        if (isElementExistsByXpath(letsVerifyItIsYouHeader, AutomationData.WAIT_TIME_30_MS)) {
            clickElementBy(otpFlowNextButton, AutomationData.WAIT_TIME_10S);
            waitForElementToPresentAndDisplayed(requestACodeHeader, AutomationData.WAIT_TIME_60S);
            clickElementBy(smsTextRadioButton, AutomationData.WAIT_TIME_10S);
            clickElementBy(otpFlowSendCodeButton, AutomationData.WAIT_TIME_10S);
            waitForElementToPresentAndDisplayed(verificationCodeInputField, AutomationData.WAIT_TIME_60S);
            clearAndSendKeysToTextBox(verificationCodeInputField, AutomationData.STATIC_OTP, 1);
            clickElementBy(otpFlowConfirmButton, AutomationData.WAIT_TIME_10S);
        } else Logger.logComment("OTP Authentication is not available, skipping the flow");
    }


    @Override
    public void navigateToDebitCardRegistrationStepThree() throws Exception {
        completeOtpAuthentication();
        waitForAnElementPresenceToBeLocatedBy(createPasswordInputField, AutomationData.WAIT_TIME_60S);
        assertTrue(findElementBy(debitCardRegistrationPageTitle).isDisplayed(), "Debit card registration page title is not displayed");
        waitForAnElementPresenceToBeLocatedBy(debitCardRegistrationPageStepper3, AutomationData.WAIT_TIME_10S);
        common.verifyTextByContainText(LocaleWeb.DebitCardRegistration.createANewPassword);
    }

    @Override
    public void verifyDebitCardRegistrationStepThreePageContext() throws Exception {
        common.verifyTextByContainText(LocaleWeb.DebitCardRegistration.createAHardToGuessPasswordText);
        common.verifyTextByContainText(LocaleWeb.DebitCardRegistration.createAPasswordLabel);
        common.verifyTextByContainText(LocaleWeb.DebitCardRegistration.newPasswordCriteria1);
        common.verifyTextByContainText(LocaleWeb.DebitCardRegistration.newPasswordCriteria2);
        common.verifyTextByContainText(LocaleWeb.DebitCardRegistration.newPasswordCriteria3);
        common.verifyTextByContainText(LocaleWeb.DebitCardRegistration.newPasswordCriteria4);
        common.verifyTextByContainText(LocaleWeb.DebitCardRegistration.newPasswordCriteria5);
    }

    @Override
    public void clickSpecialCharacterInfoIcon() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(specialCharacterInfoIcon, AutomationData.WAIT_TIME_60S);
        findElementBy(specialCharacterInfoIcon).click();
    }

    @Override
    public void verifySpecialCharactersInfoPopoverContent() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(specialCharacterInfoPopupContent, AutomationData.WAIT_TIME_60S);
        String actualText = findElementBy(specialCharacterInfoPopupContent).getText();
        String expectedText = LocaleWeb.DebitCardRegistration.specialCharactersInfoContent;
        Assert.assertEquals(actualText, expectedText, "Actual text" + actualText + " dose not match expected text" + expectedText);
        waitForAnElementPresenceToBeLocatedBy(specialCharacterInfoPopupCloseButton, AutomationData.WAIT_TIME_60S);
        findElementBy(specialCharacterInfoPopupCloseButton).click();
    }

    @Override
    public void enterDataInCreatePasswordField(String password) throws Exception {
        Logger.logComment(String.format("Enter password %s", password));
        waitForElementToPresentAndDisplayed(createPasswordInputField, AutomationData.WAIT_TIME_60S);
        clearAndSendKeysToTextBox(createPasswordInputField, password, 1);
    }

    @Override
    public void clickSavePasswordButton() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(savePasswordButton, AutomationData.WAIT_TIME_60S);
        findElementBy(savePasswordButton).click();
    }

    @Override
    public void verifyDebitCardRegistrationSuccessScreen() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(youAreGoodToGoHeader, AutomationData.WAIT_TIME_60S);
        common.verifyTextByContainText(LocaleWeb.DebitCardRegistration.thanksForRegistering);
    }

    @Override
    public void deleteCardFromDataBase() throws Exception {
        DataBaseOLB.removeCardScript(AutomationData.getLoginCardNumber());
    }

    @Override
    public void verifyPasswordInputFieldHighlights() throws Exception {
        Assert.assertEquals(findElementBy(createPasswordInputField).getCssValue("border"), RED_TEXT_BOX_COLOR);
        Assert.assertEquals(findElementByXpath(String.format(newPasswordCriteriaDynamicXpath,
                LocaleWeb.DebitCardRegistration.newPasswordCriteria1)).getCssValue("color"), RED_TEXT_COLOR);
        Assert.assertEquals(findElementByXpath(String.format(newPasswordCriteriaDynamicXpath,
                LocaleWeb.DebitCardRegistration.newPasswordCriteria2)).getCssValue("color"), RED_TEXT_COLOR);
        Assert.assertEquals(findElementByXpath(String.format(newPasswordCriteriaDynamicXpath,
                LocaleWeb.DebitCardRegistration.newPasswordCriteria3)).getCssValue("color"), RED_TEXT_COLOR);
        Assert.assertEquals(findElementByXpath(String.format(newPasswordCriteriaDynamicXpath,
                LocaleWeb.DebitCardRegistration.newPasswordCriteria4)).getCssValue("color"), RED_TEXT_COLOR);
        Assert.assertEquals(findElementByXpath(String.format(newPasswordCriteriaDynamicXpath,
                LocaleWeb.DebitCardRegistration.newPasswordCriteria5)).getCssValue("color"), RED_TEXT_COLOR);
        Assert.assertEquals(findElementBy(criteriaUnmetXIcon).getCssValue("color"), RED_TEXT_COLOR);
    }

    @Override
    public void verifyDebitCardFieldInlineError() throws Exception {
        waitForElementToPresentAndDisplayed(debitCardNumberFieldInlineError, AutomationData.WAIT_TIME_60S);
        Assert.assertTrue(isElementExistsOnScreenBy(debitCardNumberFieldInlineError, AutomationData.WAIT_TIME_20S), "Enter all 16 digits of your debit card number inline error is not displayed");
    }

    @Override
    public void verifyPhoneNumberFieldInlineError() throws Exception {
        waitForElementToPresentAndDisplayed(phoneNumberFieldInlineError, AutomationData.WAIT_TIME_60S);
        Assert.assertTrue(isElementExistsOnScreenBy(phoneNumberFieldInlineError, AutomationData.WAIT_TIME_20S), "Enter all 10 digits of your phone number inline error is not displayed");
    }

    @Override
    public void verifyBannerErrorForInvalidCardAndPhoneNumberFields() throws Exception {
        waitForElementToPresentAndDisplayed(thisWontWorkBannerErrorHeader, AutomationData.WAIT_TIME_60S);
        Assert.assertTrue(isElementExistsOnScreenBy(thisWontWorkBannerErrorHeader, AutomationData.WAIT_TIME_20S), "Banner error header is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(invalidCardAndPhoneNumberBannerErrorMS, AutomationData.WAIT_TIME_20S), "Banner error message is not displayed");
    }

    @Override
    public void verifyBannerErrorDebitCardNumberLink() throws Exception {
        waitForElementToPresentAndDisplayed(bannerErrorDebitCardNumberLink, AutomationData.WAIT_TIME_60S);
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorDebitCardNumberLink, AutomationData.WAIT_TIME_20S), "Banner error card number field link is not displayed");
    }

    @Override
    public void verifyBannerErrorPhoneNumberLink() throws Exception {
        waitForElementToPresentAndDisplayed(bannerErrorPhoneNumberLink, AutomationData.WAIT_TIME_60S);
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorPhoneNumberLink, AutomationData.WAIT_TIME_20S), "Banner error phone number field link is not displayed");
    }

    @Override
    public void verifyBannerErrorForInformationDoesNotMatchRecords() throws Exception {
        waitForElementToPresentAndDisplayed(thisWontWorkBannerErrorHeader, AutomationData.WAIT_TIME_60S);
        Assert.assertTrue(isElementExistsOnScreenBy(thisWontWorkBannerErrorHeader, AutomationData.WAIT_TIME_20S), "Banner error header is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorInformationDoesNotMatchMS, AutomationData.WAIT_TIME_20S), "Banner error message is not displayed");
    }

    @Override
    public void verifyBannerErrorForDebitCardAlreadyRegistered() throws Exception {
        waitForElementToPresentAndDisplayed(youAreGoodToGoBannerErrorHeader, AutomationData.WAIT_TIME_60S);
        Assert.assertTrue(isElementExistsOnScreenBy(youAreGoodToGoBannerErrorHeader, AutomationData.WAIT_TIME_20S), "Banner error header is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorDebitCardAlreadyRegisteredMS, AutomationData.WAIT_TIME_20S), "Banner error message is not displayed");
    }

    @Override
    public void verifyBannerErrorForAttemptingWithCreditCard() throws Exception {
        waitForElementToPresentAndDisplayed(thisWontWorkBannerErrorHeader, AutomationData.WAIT_TIME_60S);
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorTryingToRegisterCreditCardMS, AutomationData.WAIT_TIME_20S), "Banner error header is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(goToCreditCardRegistrationLink, AutomationData.WAIT_TIME_20S), "Banner error message is not displayed");
    }

    @Override
    public void verifyBannerErrorForAttemptingWithSmallBusinessCard() throws Exception {
        waitForElementToPresentAndDisplayed(thisWontWorkBannerErrorHeader, AutomationData.WAIT_TIME_60S);
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorTryingToRegisterSmallBusinessCardMS, AutomationData.WAIT_TIME_20S), "Banner error header is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorBackToSignInLink, AutomationData.WAIT_TIME_20S), "Banner error message is not displayed");
    }

    @Override
    public void clickBannerErrorBackToSignInLink() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(bannerErrorBackToSignInLink, AutomationData.WAIT_TIME_20S);
        findElementBy(bannerErrorBackToSignInLink).click();
    }
}
package com.quantum.steps.ui.accountTransfers.mobileChequeDeposit;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.utils.DeviceUtils;
import org.openqa.selenium.By;
import org.testng.Assert;


public class MobileChequeDepositMobile extends MobileChequeDepositBase {

    public static By appSubHeaderMoveMoney = By.xpath(String.format("//*[contains(@class, 'tab-navigation-link') and text()=' %s ']", LocaleWeb.SubHeader.labelMoveMoney));
    public static By appSubHeaderDepositCheque = By.xpath(String.format("//*[contains(@class, 'tab-action-sheet')]//span[text() = '%s']", LocaleWeb.SubHeader.labelDepositCheque));
    public static By depositChequeBankService = By.xpath(String.format("//*[contains(@class,'fdc-subtitle1 bold ng-star-inserted') and text()='%s']", LocaleWeb.SubHeader.labelDepositCheque));
    public static By chequeDepositTitle = By.xpath(String.format("//app-cheque-deposit//span[contains(text(),'%s')]", LocaleWeb.MobileChequeDeposit.chequeDepositTitleTxt));
    public static By chequeDepositIneligibleCardAccessTitle = By.xpath(String.format("//app-cheque-deposit-card-access-ineligible//*[contains(text(),'%s')]", LocaleWeb.MobileChequeDeposit.chequeDepositTitleTxt));
    public static By chequeDepositSubTitleOne = By.xpath(String.format("//fdc-stepper-group//*[contains(text(),'%s')]", LocaleWeb.MobileChequeDeposit.chequeDepositSubtitiletxt));
    public static By chequeDepositSubTitleTwo = By.xpath("//span[contains(@id,'cheque-deposit-step1-takeover-stepper-step-name')]");
    public static By chequeDepositInputBox = By.xpath(String.format("//fdc-currency-input//*[contains(text(),'%s']", LocaleWeb.MobileChequeDeposit.chequeAmounttxt));
    public static By chequeDepositDropDownBox = By.xpath(String.format("//app-accounts-dropdown//*[contains(text(),'%s']", LocaleWeb.MobileChequeDeposit.dropdownTxt));
    public static By chequeDepositPhotoLabelFront = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.MobileChequeDeposit.chequeDepositPhotoLabelFrontTxt));
    public static By chequeDepositPhotoButtonFront = By.xpath("//*[contains(@id,'deposit-cheque-front-photo-button')]");
    public static By chequeDepositPhotoLabelBack = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.MobileChequeDeposit.chequeDepositPhotoLabelBackTxt));
    public static By chequeDepositPhotoButtonBack = By.xpath("//*[contains(@id,'deposit-cheque-back-photo-button')]");

    public static By continueButton = By.xpath("(//span[contains(@id,'cheque-deposit-inline-takeover-takeover-primary-button-text')])[2]");
    public static By cancelButton = By.xpath(String.format("//div[@class='show-small-screen-button-layout']//fdc-button//span[contains(text(),'%s')]",LocaleWeb.MobileChequeDeposit.cancelButtonTxt));
    public static final By amountXpath = By.xpath("//app-cheque-deposit-step1//fdc-currency-input[starts-with(@id,'deposit-cheque-amount-input')]//div[not(@hidden) and @class='input-container']//input");
    public static final By toAccountXpath = By.xpath("//app-cheque-deposit-step1//fdc-dropdown[@id='deposit-cheque-to-account-dropdown']");

    public static final By screenStepsXpathiOS = By.xpath(String.format("(//*[@label='%s']/XCUIElementTypeWindow[1])", LocaleWeb.MobileChequeDeposit.screenStepsTxt));
    public static final By continueCaptureiOS = By.xpath(String.format("//*[@label='%s']//XCUIElementTypeStaticText",LocaleWeb.MobileChequeDeposit.continueTxt));
    public static final By captureCancel = By.xpath(String.format("//*[@label='%s')]//XCUIElementTypeButton", LocaleWeb.MobileChequeDeposit.captureCancel));
    public static final By cancelCaptureiOS = By.xpath(String.format("//*[@label='%s']//XCUIElementTypeStaticText",LocaleWeb.MobileChequeDeposit.cancelCaptureTxt));

    public static final By okLabelTxt = By.xpath(String.format("//*[contains(@label,'%s')]", LocaleWeb.MobileChequeDeposit.okTxt));

    public static final By submitChequeTitle = By.xpath(String.format("//app-cheque-deposit//app-inline-takeover//span[contains(text(),'%s')]", LocaleWeb.MobileChequeDeposit.chequeDepositTitleTxt));
    public static final By submitChequeTitleOne = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.MobileChequeDeposit.chequeDepositSubtitiletxt2));
    public static final By submitChequeTitleTwo = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.MobileChequeDeposit.chequeDepositSubtitiletxt3));
    public static final By photoVerifyTitle = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.MobileChequeDeposit.chequeDepositSubtitiletxt4));
    public static final By toXpath = By.xpath(String.format("//app-cheque-deposit-step2//div[contains(text(),'%s')]", LocaleWeb.MobileChequeDeposit.dropdownTxt));
    public static final By photoLabelFrontXpath = By.xpath(String.format("//app-cheque-deposit-step2//*[contains(text(),'%s')]", LocaleWeb.MobileChequeDeposit.chequeDepositPhotoLabelFrontTxt));
    public static final By photoLabelBackXpath = By.xpath(String.format("//app-cheque-deposit-step2//*[contains(text(),'%s')]", LocaleWeb.MobileChequeDeposit.chequeDepositPhotoLabelBackTxt));
    public static final By depositChequeButton = By.xpath("(//span[contains(@id,'cheque-deposit-inline-takeover-takeover-primary-button-text')])[2]");
    public static By cnclButton = By.xpath("(//span[contains(@id,'cheque-deposit-inline-takeover-takeover-bottom-link-text')])[2]");
    public static By editButton = By.xpath("(//span[contains(@id,'cheque-deposit-inline-takeovertakeover-secondary-button-text')])[1]");
    public static By errorTitle = By.xpath("//*[contains(@class,'content-container fdc-col-8 fdc-sm-col-4')]");
    public static By errorTitleOne = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.MobileChequeDeposit.errorTitleOne));
    public static By errorTitleTwo = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.MobileChequeDeposit.errorTitleTwo));
    public static By backToAccounts = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.MobileChequeDeposit.backToAccounts));
    public static By captureImage = By.xpath(String.format("//*[contains(@label,'%s')]", LocaleWeb.MobileChequeDeposit.captureImage));
    public static By usethisPhoto = By.xpath(String.format("//*[contains(@value,'%s')]", LocaleWeb.MobileChequeDeposit.usethisPhoto));

    public static By bannerErrorTitle = By.xpath(String.format("//fdc-notification-banner//div[contains(text(),'%s')]", LocaleWeb.MobileChequeDeposit.bannerErrorTextTitle));
    public static By bannerErrorSubTitle = By.xpath(String.format("//fdc-notification-banner//*[contains(text(),'%s')]", LocaleWeb.MobileChequeDeposit.bannerErrorTextSubTitle));
    public static By bannerErrorSubTitleOne = By.xpath(String.format("//fdc-notification-banner//*[contains(text(),'%s')]", LocaleWeb.MobileChequeDeposit.bannerErrorTextSubTitleOne));
    public static By bannerErrorSubTitleTwo = By.xpath(String.format("//fdc-notification-banner//*[contains(text(),'%s')]", LocaleWeb.MobileChequeDeposit.bannerErrorTextSubTitleTwo));
    public static By bannerErrorSubTitleThree = By.xpath(String.format("//fdc-notification-banner//*[contains(text(),'%s')]", LocaleWeb.MobileChequeDeposit.bannerErrorTextSubTitleThree));
    public static By bannerErrorSubTitleFour = By.xpath(String.format("//fdc-notification-banner//*[contains(text(),'%s')]", LocaleWeb.MobileChequeDeposit.bannerErrorTextSubTitleFour));
    public static By inlineErrorOne = By.xpath(String.format("//app-cheque-deposit-step1//fdc-inline-error//span[contains(text(),'%s')]", LocaleWeb.MobileChequeDeposit.bannerErrorTextSubTitleOne));
    public static By inlineErrorOneA = By.xpath(String.format("//app-cheque-deposit-step1//fdc-inline-error//span[contains(text(),'%s')]", LocaleWeb.MobileChequeDeposit.inlineErrorOneText));
    public static By inlineErrorTwo = By.xpath(String.format("//app-cheque-deposit-step1//fdc-inline-error//span[contains(text(),'%s')]", LocaleWeb.MobileChequeDeposit.bannerErrorTextSubTitleTwo));
    public static By inlineErrorThree = By.xpath(String.format("//app-cheque-deposit-step1//fdc-inline-error//span[contains(text(),'%s')]", LocaleWeb.MobileChequeDeposit.bannerErrorTextSubTitleThree));
    public static By inlineErrorFour =  By.xpath(String.format("//app-cheque-deposit-step1//fdc-inline-error//span[contains(text(),'%s')]", LocaleWeb.MobileChequeDeposit.bannerErrorTextSubTitleFour));
    public static By fullPageErrorIneligibleCardTitle = By.xpath(String.format("//h1[contains(text(),'%s')]", LocaleWeb.MobileChequeDeposit.chequeDepositTitleTxt));
    public static By fullPageErrorIneligibleCardSubTitle = By.xpath(String.format("//app-cheque-deposit-card-access-ineligible//app-centered-layout-container//h2[contains(text(),'%s')]", LocaleWeb.MobileChequeDeposit.fullPageErrorIneligibleCardSubTitle));
    public static By fullPageErrorIneligibleCardSubTitleOne = By.xpath(String.format("//app-cheque-deposit-card-access-ineligible//app-centered-layout-container//div[contains(text(),'%s')]", LocaleWeb.MobileChequeDeposit.fullPageErrorIneligibleCardSubTitleOne));
    public static By fullPageErrorIneligibleCardSubTitleTwo = By.xpath(String.format("//fdc-button//button//span[contains(text(),'%s')]", LocaleWeb.MobileChequeDeposit.fullPageErrorIneligibleCardSubTitleTwo));

    public static By fullPageCameraErrorTitle = By.xpath(String.format("//fdc-in-page-error//*[contains(text(),'%s')]", LocaleWeb.MobileChequeDeposit.fullPageCameraErrorTitle));
    public static By fullPageCameraErrorSubTitle = By.xpath(String.format("//fdc-in-page-error//*[contains(text(),'%s')]", LocaleWeb.MobileChequeDeposit.fullPageCameraErrorSubTitle));
    public static final By dontShowScreenXpath =By.xpath("//*[contains(@type,'XCUIElementTypeSwitch')]");
    public static final By retakeFrontXpath =By.xpath(String.format("(//fdc-button//*[contains(text(),'%s')])[1]", LocaleWeb.MobileChequeDeposit.retakeXpath));
    public static final By retakeBackXpath =By.xpath(String.format("(//fdc-button//*[contains(text(),'%s')])[2]", LocaleWeb.MobileChequeDeposit.retakeXpath));

    public static final By bannerErrorRetakeFront =By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.MobileChequeDeposit.bannerErrorRetakeFront));
    public static final By bannerErrorRetakeBack =By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.MobileChequeDeposit.bannerErrorRetakeBack));
    public static final By inlineErrorRetakeFront =By.xpath("//*[contains(@id,'cheque-deposit-front-photo-inline-error-0')]");
    public static final By inlineErrorRetakeBack =By.xpath("//*[contains(@id,'cheque-deposit-back-photo-inline-error-0')]");

    @Override
    public void verifyDepositCheque() throws Exception {
        Logger.logAction("Verify deposit a cheque option exists on the screen");
        if (isMoveMoney.get()) {
            Assert.assertTrue(isElementExistsOnScreenBy(appSubHeaderDepositCheque, AutomationData.WAIT_TIME_60S), "Unable to find deposit a cheque option on the screen");
        } else {
            if (AutomationData.isCreditCard()) {
                Assert.assertFalse(isElementExistsOnScreenBy(depositChequeBankService, AutomationData.WAIT_TIME_60S), "Deposit a cheque link exists on the bank services page");
            } else {
                Assert.assertTrue(isElementExistsOnScreenBy(depositChequeBankService, AutomationData.WAIT_TIME_60S), "Unable to find deposit a cheque link on the bank services page");
            }
        }
    }

    @Override
    public void clickOnDepositChequeLink() throws Exception {
        Logger.logAction("Click on the deposit cheque Link from the Tab bar");
        if (isMoveMoney.get()) {
            clickElementBy(appSubHeaderDepositCheque, AutomationData.WAIT_TIME_60S);
            if (AutomationData.isCreditCard()) {
                waitForElementToPresentAndDisplayed(chequeDepositIneligibleCardAccessTitle, AutomationData.WAIT_TIME_60S);
            } else {
                waitForElementToPresentAndDisplayed(chequeDepositTitle, AutomationData.WAIT_TIME_60S);
            }
        } else {
                clickElementBy(depositChequeBankService, AutomationData.WAIT_TIME_20S);
                waitForElementToPresentAndDisplayed(chequeDepositTitle, AutomationData.WAIT_TIME_60S);
        }
    }

    @Override
    public void verifyStaticTextMobileChequeDepositScreen() throws Exception {
        Logger.logAction("Verify static content on mobile cheque deposit screen");
        Assert.assertTrue(isElementExistsOnScreenBy(chequeDepositTitle, AutomationData.WAIT_TIME_60S), "unable to find title on mobile cheque deposit screen");
        Assert.assertTrue(isElementExistsOnScreenBy(chequeDepositSubTitleOne, AutomationData.WAIT_TIME_20S), "unable to find sub-title one on mobile cheque deposit screen");
        Assert.assertTrue(isElementExistsOnScreenBy(chequeDepositPhotoLabelFront, AutomationData.WAIT_TIME_20S), "unable to find photo label front on mobile cheque deposit screen");
        Assert.assertTrue(isElementExistsOnScreenBy(chequeDepositPhotoLabelBack, AutomationData.WAIT_TIME_20S), "unable to find photo label back on mobile cheque deposit screen");
        Assert.assertTrue(isElementExistsOnScreenBy(chequeDepositPhotoButtonFront, AutomationData.WAIT_TIME_20S), "unable to find photo button front text on mobile cheque deposit screen");
        Assert.assertTrue(isElementExistsOnScreenBy(chequeDepositPhotoButtonBack, AutomationData.WAIT_TIME_20S), "unable to find photo button back on mobile cheque deposit screen");
        Assert.assertTrue(isElementExistsOnScreenBy(continueButton, AutomationData.WAIT_TIME_20S), "unable to find continue button on mobile cheque deposit screen");
        Assert.assertTrue(isElementExistsOnScreenBy(cancelButton, AutomationData.WAIT_TIME_20S), "unable to find cancel button on mobile cheque deposit screen");
    }

    @Override
    public void clickContinueButtonMobileChequeDepositScreen() throws Exception {
        Logger.logAction("Click on continue button on mobile cheque deposit screen");
        clickElementBy(continueButton,AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void clickCancelButtonMobileChequeDepositScreen() throws Exception {
        Logger.logAction("Click on continue button on mobile cheque deposit screen");
        clickElementBy(cancelButton,AutomationData.WAIT_TIME_20S);
    }
    @Override
    public void enterAmountOnDepositCheque() throws Exception {
        waitForElementToPresentAndDisplayed(amountXpath, AutomationData.WAIT_TIME_20S);
        scrollToElement(amountXpath);
        findElementBy(amountXpath).click();
        findElementBy(amountXpath).sendKeys(AutomationData.CHEQUE_AMOUNT);
    }
    @Override
    public void enterZeroAmountOnDepositCheque() throws Exception {
        waitForElementToPresentAndDisplayed(amountXpath, AutomationData.WAIT_TIME_20S);
        scrollToElement(amountXpath);
        findElementBy(amountXpath).click();
        findElementBy(amountXpath).sendKeys(AutomationData.CHEQUE_AMOUNT_ZERO);
        Assert.assertTrue(isElementExistsOnScreenBy(inlineErrorOneA, AutomationData.WAIT_TIME_20S), "Unable to find inline error on amount field when entered 0");
    }
    @Override
    public void selectChooseAnAccount() throws Exception {
        Logger.logAction("Select Choose Account from Dropdown");
        waitForElementToPresentAndDisplayed(toAccountXpath, AutomationData.WAIT_TIME_20S);
        findElementBy(toAccountXpath).click();
        findElementBy(By.xpath("//*[contains(@id,'deposit-cheque-to-account-dropdown')]//*[contains(@class,'input-container')]//select//Option[2]")).click();
    }
    @Override
    public void selectFrontPhotoButton() throws Exception {
        clickElementBy(chequeDepositPhotoButtonFront, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void verifyStaticTextStepsScreen() throws Exception {
        Assert.assertTrue(isElementExistsOnScreenBy(screenStepsXpathiOS,AutomationData.WAIT_TIME_20S),"Could not find the steps screen");
        Assert.assertTrue(isElementExistsOnScreenBy(continueCaptureiOS, AutomationData.WAIT_TIME_20S),"Could not find continueCapture on steps screen");
    }
    @Override
    public void selectBackPhotoButton() throws Exception {
        Logger.logAction("Upload the back image of the cheque");
        clickElementBy(chequeDepositPhotoButtonBack, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void uploadBackPhotoCheque() throws Exception {
            DeviceUtils.startImageInjection(AutomationData.imageChequeBack,APP_NAME,"name");
            clickElementBy(okLabelTxt, AutomationData.WAIT_TIME_60S);
            waitForElementToPresentAndDisplayed(captureImage, AutomationData.WAIT_TIME_60S);
            clickElementBy(captureImage,AutomationData.WAIT_TIME_20S);
            waitForElementToPresentAndDisplayed(usethisPhoto, AutomationData.WAIT_TIME_60S);
            clickElementBy(usethisPhoto,AutomationData.WAIT_TIME_20S);
            DeviceUtils.stopImageInjection();
    }

    @Override
    public void uploadFrontPhotoCheque() throws Exception {
        DeviceUtils.startImageInjection(AutomationData.imageChequeFront,APP_NAME,"name");
        clickElementBy(okLabelTxt, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(captureImage, AutomationData.WAIT_TIME_60S);
        clickElementBy(captureImage,AutomationData.WAIT_TIME_20S);
        waitForElementToPresentAndDisplayed(usethisPhoto, AutomationData.WAIT_TIME_60S);
        clickElementBy(usethisPhoto,AutomationData.WAIT_TIME_20S);
        DeviceUtils.stopImageInjection();
    }

    @Override
    public void verifyStaticTextSubmitCheque() throws Exception {
        Logger.logAction("Verify static text on submit cheque screen");
        Assert.assertTrue(isElementExistsOnScreenBy(submitChequeTitle, AutomationData.WAIT_TIME_60S), "Unable to find title");
        Assert.assertTrue(isElementExistsOnScreenBy(submitChequeTitleOne, AutomationData.WAIT_TIME_20S), "Unable to find title1");
        Assert.assertTrue(isElementExistsOnScreenBy(submitChequeTitleTwo, AutomationData.WAIT_TIME_20S), "Unable to find title2");
        Assert.assertTrue(isElementExistsOnScreenBy(photoVerifyTitle, AutomationData.WAIT_TIME_20S), "Unable to find title3");
        Assert.assertTrue(isElementExistsOnScreenBy(toXpath, AutomationData.WAIT_TIME_20S), "Unable to find toXpath");
        Assert.assertTrue(isElementExistsOnScreenBy(photoLabelFrontXpath, AutomationData.WAIT_TIME_20S), "Unable to find photo label front");
        Assert.assertTrue(isElementExistsOnScreenBy(photoLabelBackXpath, AutomationData.WAIT_TIME_20S), "Unable to find photo label back");
        Assert.assertTrue(isElementExistsOnScreenBy(editButton, AutomationData.WAIT_TIME_20S), "Unable to find edit button");
        Assert.assertTrue(isElementExistsOnScreenBy(depositChequeButton, AutomationData.WAIT_TIME_20S), "Unable to find deposit cheque button");
        Assert.assertTrue(isElementExistsOnScreenBy(cnclButton, AutomationData.WAIT_TIME_20S), "Unable to find cancel button");
    }

    @Override
    public void clickDepositChequeButton() throws Exception {
        clickElementBy(depositChequeButton, AutomationData.WAIT_TIME_20S);

    }

    @Override
    public void verifyErrorConfirmationScreen() throws Exception {
        waitForElementToPresentAndDisplayed(errorTitle, AutomationData.WAIT_TIME_60S);
        Assert.assertTrue(isElementExistsOnScreenBy(errorTitle, AutomationData.WAIT_TIME_60S), "Unable to find the title on error confirmation screen");
        Assert.assertTrue(isElementExistsOnScreenBy(errorTitleOne, AutomationData.WAIT_TIME_20S), "Unable to find the titleone on error confirmation screen");        Assert.assertTrue(isElementExistsOnScreenBy(errorTitle, AutomationData.WAIT_TIME_20S), "Unable to find the title on error confirmation screen");
        Assert.assertTrue(isElementExistsOnScreenBy(backToAccounts, AutomationData.WAIT_TIME_20S), "Unable to find the back to Accounts link on error confirmation screen");
    }

    @Override
    public void verifyFullPageBannerInlineErrorDepositCheque() throws Exception {
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorTitle, AutomationData.WAIT_TIME_20S), "unable to find the title on the banner error");
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorSubTitle, AutomationData.WAIT_TIME_20S), "unable to find the sub-title on the banner error");
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorSubTitleOne, AutomationData.WAIT_TIME_20S), "unable to find the sub-title1 on the banner error");
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorSubTitleTwo, AutomationData.WAIT_TIME_20S), "unable to find the sub-title2 on the banner error");
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorSubTitleThree, AutomationData.WAIT_TIME_20S), "unable to find the sub-title3 on the banner error");
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorSubTitleFour, AutomationData.WAIT_TIME_20S), "unable to find the sub-title4 on the banner error");

        Assert.assertTrue(isElementExistsOnScreenBy(inlineErrorOne, AutomationData.WAIT_TIME_20S), "unable to find the title on the inline error");
        Assert.assertTrue(isElementExistsOnScreenBy(inlineErrorTwo, AutomationData.WAIT_TIME_20S), "unable to find the sub-title2 on the inline error");
        Assert.assertTrue(isElementExistsOnScreenBy(inlineErrorThree, AutomationData.WAIT_TIME_20S), "unable to find the sub-title3 on the inline error");
        Assert.assertTrue(isElementExistsOnScreenBy(inlineErrorFour, AutomationData.WAIT_TIME_20S), "unable to find the sub-title4 on the banner error");
    }

    @Override
    public void verifyBannerErrorDepositChequeAmountEntered() throws Exception {
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorTitle, AutomationData.WAIT_TIME_20S), "unable to find the title on the banner error");
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorSubTitle, AutomationData.WAIT_TIME_20S), "unable to find the sub-title on the banner error");
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorSubTitleTwo, AutomationData.WAIT_TIME_20S), "unable to find the sub-title2 on the banner error");
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorSubTitleThree, AutomationData.WAIT_TIME_20S), "unable to find the sub-title3 on the banner error");
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorSubTitleFour, AutomationData.WAIT_TIME_20S), "unable to find the sub-title4 on the banner error");

        Assert.assertTrue(isElementExistsOnScreenBy(inlineErrorTwo, AutomationData.WAIT_TIME_20S), "unable to find the sub-title2 on the inline error");
        Assert.assertTrue(isElementExistsOnScreenBy(inlineErrorThree, AutomationData.WAIT_TIME_20S), "unable to find the sub-title3 on the inline error");
        Assert.assertTrue(isElementExistsOnScreenBy(inlineErrorFour, AutomationData.WAIT_TIME_20S), "unable to find the sub-title4 on the inline error");
    }

    @Override
    public void verifyFullPageErrorIneligibleCard() throws Exception {
        Assert.assertTrue(isElementExistsOnScreenBy(fullPageErrorIneligibleCardTitle, AutomationData.WAIT_TIME_20S), "Unable to find title on full page erro");
        Assert.assertTrue(isElementExistsOnScreenBy(fullPageErrorIneligibleCardSubTitle, AutomationData.WAIT_TIME_20S), "Unable to find sub-title on full page erro");
        Assert.assertTrue(isElementExistsOnScreenBy(fullPageErrorIneligibleCardSubTitleOne, AutomationData.WAIT_TIME_20S), "Unable to find sub-title1 on full page erro");
        Assert.assertTrue(isElementExistsOnScreenBy(fullPageErrorIneligibleCardSubTitleTwo, AutomationData.WAIT_TIME_20S), "Unable to find sub-title2 on full page erro");
    }

    @Override
    public void clickEditDepositCheque() throws Exception {
        clickElementBy(editButton, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void verifyBannerErrorDepositChequeAccountSelected() throws Exception {
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorTitle, AutomationData.WAIT_TIME_20S), "unable to find the title on the banner error");
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorSubTitle, AutomationData.WAIT_TIME_20S), "unable to find the sub-title on the banner error");
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorSubTitleThree, AutomationData.WAIT_TIME_20S), "unable to find the sub-title3 on the banner error");
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorSubTitleFour, AutomationData.WAIT_TIME_20S), "unable to find the sub-title4 on the banner error");

        Assert.assertTrue(isElementExistsOnScreenBy(inlineErrorThree, AutomationData.WAIT_TIME_20S), "unable to find the sub-title3 on the inline error");
        Assert.assertTrue(isElementExistsOnScreenBy(inlineErrorFour, AutomationData.WAIT_TIME_20S), "unable to find the sub-title4 on the inline error");
    }

    @Override
    public void verifyBannerErrorDepositChequeImageUploaded() throws Exception {
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorTitle, AutomationData.WAIT_TIME_20S), "unable to find the title on the banner error");
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorSubTitle, AutomationData.WAIT_TIME_20S), "unable to find the sub-title on the banner error");
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorSubTitleFour, AutomationData.WAIT_TIME_20S), "unable to find the sub-title4 on the banner error");
        Assert.assertTrue(isElementExistsOnScreenBy(inlineErrorFour, AutomationData.WAIT_TIME_20S), "unable to find the sub-title4 on the inline error");
    }

    @Override
    public void verifyFullPageErrorCameraAccess() throws Exception {
        Assert.assertTrue(isElementExistsOnScreenBy(fullPageCameraErrorTitle, AutomationData.WAIT_TIME_20S), "unable to find title on camera error page");
        Assert.assertTrue(isElementExistsOnScreenBy(fullPageCameraErrorSubTitle, AutomationData.WAIT_TIME_20S), "unable to find sub title on camera error page");
    }
    @Override
    public void clickDontShowScreen() throws Exception {
        clickElementBy(dontShowScreenXpath, AutomationData.WAIT_TIME_20S);
        clickElementBy(continueCaptureiOS, AutomationData.WAIT_TIME_20S);
    }
    @Override
    public void clickCancelCapture() throws Exception {
        clickElementBy(captureCancel, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void clickRetakeFrontButton() throws Exception {
        clickElementBy(retakeFrontXpath, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void clickRetakeBackButton() throws Exception {
        clickElementBy(retakeBackXpath, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void verifyInlineBannerErrorChequeDeposit() throws Exception {
        waitForElementToPresentAndDisplayed(bannerErrorTitle,AutomationData.WAIT_TIME_60S);
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorTitle, AutomationData.WAIT_TIME_20S),"unable to find the banner Error Title");
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorSubTitle, AutomationData.WAIT_TIME_20S),"unable to find the banner Error Sub Title");
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorRetakeFront, AutomationData.WAIT_TIME_20S),"unable to find the banner Error on Photo Front Retake ");
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorRetakeBack, AutomationData.WAIT_TIME_20S),"unable to find the banner Error on Photo Back Retake");
        Assert.assertTrue(isElementExistsOnScreenBy(inlineErrorRetakeFront, AutomationData.WAIT_TIME_20S),"unable to find the inline Error on Photo front retake");
        Assert.assertTrue(isElementExistsOnScreenBy(inlineErrorRetakeBack, AutomationData.WAIT_TIME_20S),"unable to find the inline Error on Photo front retake");
    }
}


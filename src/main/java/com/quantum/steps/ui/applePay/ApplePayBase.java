package com.quantum.steps.ui.applePay;

import com.quantum.interfaces.ApplePayInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.OverlayBanner;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import static org.testng.Assert.assertTrue;

public abstract class ApplePayBase extends PageObject_Base implements ApplePayInterface {

    private static OverlayBanner ob = null;
    private static final By profileAndSettingPageHeader = By.xpath(String.format("//*[@class='center-scroll-wrapper']//*[text()='%s']", LocaleWeb.ApplePay.profileAndSettingsPageHeader));
    private static final By applePayLink = By.xpath(String.format("//fdc-card//*[text()='%s']", LocaleWeb.ApplePay.applePayLink));
    private static final By setUpApplePayPage = By.xpath(".//*[@class='inline-takeover']");
    private static final By setUpApplePayHeader = By.xpath(String.format("//*[@id='apple-pay-step1-takeover-title']//*[text()='%s']", LocaleWeb.ApplePay.setUpApplePayHeader));
    private static final By addACardFieldLabel = By.xpath(String.format("//*[@class='mercury form-field form-field-select']//*[text()='%s']", LocaleWeb.ApplePay.addACardFieldLabel));
    private static final By securityCodeInputBox = By.xpath("//*[@id='apple-pay-security-code']//input[starts-with(@id,'input')]");
    private static final By addToAppleWalletButton = By.xpath(String.format("//*[@id='apple-pay-step1-takeover-primary-button']//*[text()='%s']", LocaleWeb.ApplePay.addToAppleWalletButtonText));
    private static final By cancelButton = By.xpath(String.format("//*[@id='apple-pay-step1-takeover-bottom-link']//*[text()='%s']", LocaleWeb.ApplePay.cancelButtonText));
    private static final By overlayBannerBy = By.xpath("//fdc-overlay");
    private static final By dismissalBannerHeader = By.xpath("//*[@class='overlay-wrapper freddy-dialog']//h2");
    private static final By dismissalBannerContent = By.xpath("//*[@class='overlay-wrapper freddy-dialog']//p");
    private static final By dismissalBannerLeaveButton = By.xpath(String.format("//fdc-button//span[contains(text(),'%s')]", LocaleWeb.ApplePay.dismissalBannerLeaveBtnText));
    private static final By dismissalBannerStayButton = By.xpath(String.format("//fdc-button//span[contains(text(),'%s')]", LocaleWeb.ApplePay.dismissalBannerStayBtnText));
    private static final By bannerErrorTitle = By.xpath(String.format("//fdc-notification-banner//*[contains(text(),\"%s\")]", LocaleWeb.ApplePay.bannerErrorTitle));
    private static final By bannerErrorContent = By.xpath(String.format("//fdc-notification-banner//*[contains(text(),'%s')]", LocaleWeb.ApplePay.bannerErrorContent));
    private static final By bannerErrorChooseACardLink = By.xpath(String.format("//fdc-notification-banner//*[contains(text(),'%s')]", LocaleWeb.ApplePay.pleaseChooseACard));
    private static final By enterASecurityCodeLink = By.xpath(String.format("//fdc-notification-banner//*[contains(text(),'%s')]", LocaleWeb.ApplePay.pleaseEnterASecurityCode));
    private static final By securityCodeShouldBe3NumbersLink = By.xpath(String.format("//fdc-notification-banner//*[contains(text(),'%s')]", LocaleWeb.ApplePay.securityCodeShouldBe3Numbers));
    private static final By chooseACardInlineError = By.xpath(String.format("//fdc-inline-error//*[contains(text(),'%s')]", LocaleWeb.ApplePay.pleaseChooseACard));
    private static final By enterASecurityCodeInlineError = By.xpath(String.format("//fdc-inline-error//*[contains(text(),'%s')]", LocaleWeb.ApplePay.pleaseEnterASecurityCode));
    private static final By securityCodeShouldBe3NumbersInlineError = By.xpath(String.format("//fdc-inline-error//*[contains(text(),'%s')]", LocaleWeb.ApplePay.securityCodeShouldBe3Numbers));
    private static final By chooseACardDropDown = By.xpath(String.format("//*[@class='input-container']//*[text()='%s']", LocaleWeb.ApplePay.chooseACardText));
    private static final By chooseACardDropDownListFirstCard = By.xpath("//*[contains(@label,'••••••••')]");
    private static final By canNotAddCardsErrorMessage = By.xpath(String.format("//fdc-in-page-error//*[contains(text(),\"%s\")]", LocaleWeb.ApplePay.cannotAddFollowingCardsErrorMessage));
    private static final By returnToAppleWalletForAlternativeOptionMessage = By.xpath(String.format("//fdc-in-page-error//*[contains(text(),\"%s\")]", LocaleWeb.ApplePay.returnToAppleWalletForAlternativeOptionMessage));
    private static final By backToAccountsLink = By.xpath(String.format("//fdc-in-page-error//*[text()='%s']", LocaleWeb.ApplePay.backToAccounts));

    @Override
    public void clickApplePay() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(applePayLink, AutomationData.WAIT_TIME_10S);
        findElementBy(applePayLink).click();
    }

    @Override
    public void navigateToSetupApplePayStepOne() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(setUpApplePayHeader, AutomationData.WAIT_TIME_10S);
        assertTrue(findElementBy(setUpApplePayHeader).isDisplayed(), "Set up Apple Pay page title is not displayed");
    }

    @Override
    public void verifySetupApplePayStepOnePageContent() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(addACardFieldLabel, AutomationData.WAIT_TIME_10S);
        common.verifyTextByContainText(LocaleWeb.ApplePay.addACardFieldLabel);
        common.verifyTextByContainText(LocaleWeb.ApplePay.chooseACardText);
        common.verifyTextByContainText(LocaleWeb.ApplePay.securityCodeFieldLabel);
        common.verifyTextByContainText(LocaleWeb.ApplePay.securityCodeTip);
        common.verifyTextByContainText(LocaleWeb.ApplePay.headsUpText);
        common.verifyTextByContainText(LocaleWeb.ApplePay.headsUpContent);
    }

    @Override
    public void clickCancelButton() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(cancelButton, AutomationData.WAIT_TIME_10S);
        findElementBy(cancelButton).click();
    }

    @Override
    public void clickAddToAppleWalletButton() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(addToAppleWalletButton, AutomationData.WAIT_TIME_10S);
        findElementBy(addToAppleWalletButton).click();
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
        clickDismissalBannerStayButton();

        // verify user is still in debit card registration page
        WebElement setUpApplePayPageHeader = getElementChainedByAndTime(setUpApplePayPage, setUpApplePayHeader,
                AutomationData.WAIT_TIME_30S);
        verifyInnerText(setUpApplePayPageHeader, LocaleWeb.ApplePay.setUpApplePayHeader, true);

        // click on cancel button to exit
        WebElement cancelBtnElement = getElementChainedByAndTime(setUpApplePayPage, cancelButton, AutomationData.WAIT_TIME_30S);
        cancelBtnElement.click();

        // click on Leave button
        clickDismissalBannerLeaveButton();
    }

    @Override
    public void clickDismissalBannerStayButton() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(dismissalBannerStayButton, AutomationData.WAIT_TIME_20S);
        findElementBy(dismissalBannerStayButton).click();
    }

    @Override
    public void clickDismissalBannerLeaveButton() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(dismissalBannerLeaveButton, AutomationData.WAIT_TIME_20S);
        findElementBy(dismissalBannerLeaveButton).click();
    }

    @Override
    public void navigateToProfileAndSettingsPage() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(profileAndSettingPageHeader, AutomationData.WAIT_TIME_20S);
        assertTrue(findElementBy(profileAndSettingPageHeader).isDisplayed(), "Profile & Settings page is not displayed");
    }

    @Override
    public void clickChooseACardDropdown() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(chooseACardDropDown, AutomationData.WAIT_TIME_20S);
        findElementBy(chooseACardDropDown).click();
    }

    @Override
    public void selectACardFromDropdown() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(chooseACardDropDownListFirstCard, AutomationData.WAIT_TIME_20S);
        findElementBy(chooseACardDropDownListFirstCard).click();
    }

    @Override
    public void clickSecurityCodeInputBox() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(securityCodeInputBox, AutomationData.WAIT_TIME_20S);
        findElementBy(securityCodeInputBox).click();
    }

    @Override
    public void enterSecurityCode(String securityCode) throws Exception {
        waitForElementToPresentAndDisplayed(securityCodeInputBox, AutomationData.WAIT_TIME_20S);
        findElementBy(securityCodeInputBox).clear();
        findElementBy(securityCodeInputBox).sendKeys(securityCode);
        hideKeyboard();
    }

    @Override
    public void verifyNotificationBannerError() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(bannerErrorTitle, AutomationData.WAIT_TIME_60S);
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorTitle, AutomationData.WAIT_TIME_20S), "Banner Error Title is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorContent, AutomationData.WAIT_TIME_20S), "Banner Error Content is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorTitle, AutomationData.WAIT_TIME_20S), String.format("'%s' error message is not displayed", LocaleWeb.ApplePay.bannerErrorTitle));
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorContent, AutomationData.WAIT_TIME_20S), String.format("'%s' error message is not displayed", LocaleWeb.ApplePay.bannerErrorContent));
    }

    @Override
    public void verifyBannerErrorChooseCardLink() throws Exception {
        waitForElementToPresentAndDisplayed(bannerErrorChooseACardLink, AutomationData.WAIT_TIME_60S);
        Assert.assertTrue(isElementExistsOnScreenBy(bannerErrorChooseACardLink, AutomationData.WAIT_TIME_20S), String.format("'%s' error message is not displayed", LocaleWeb.ApplePay.pleaseChooseACard));
    }

    @Override
    public void verifyBannerErrorEmptySecurityCodeLink() throws Exception {
        waitForElementToPresentAndDisplayed(enterASecurityCodeLink, AutomationData.WAIT_TIME_60S);
        Assert.assertTrue(isElementExistsOnScreenBy(enterASecurityCodeLink, AutomationData.WAIT_TIME_20S), String.format("'%s' error message is not displayed", LocaleWeb.ApplePay.pleaseEnterASecurityCode));
    }

    @Override
    public void verifyBannerErrorInvalidSecurityCodeLink() throws Exception {
        waitForElementToPresentAndDisplayed(securityCodeShouldBe3NumbersLink, AutomationData.WAIT_TIME_60S);
        Assert.assertTrue(isElementExistsOnScreenBy(securityCodeShouldBe3NumbersLink, AutomationData.WAIT_TIME_20S), String.format("'%s' error message is not displayed", LocaleWeb.ApplePay.securityCodeShouldBe3Numbers));
    }

    @Override
    public void verifyChooseCardFieldInlineError() throws Exception {
        waitForElementToPresentAndDisplayed(chooseACardInlineError, AutomationData.WAIT_TIME_60S);
        Assert.assertTrue(isElementExistsOnScreenBy(chooseACardInlineError, AutomationData.WAIT_TIME_20S), String.format("'%s' error message is not displayed", LocaleWeb.ApplePay.pleaseChooseACard));
    }

    @Override
    public void verifyEmptySecurityCodeFieldInlineError() throws Exception {
        waitForElementToPresentAndDisplayed(enterASecurityCodeInlineError, AutomationData.WAIT_TIME_60S);
        Assert.assertTrue(isElementExistsOnScreenBy(enterASecurityCodeInlineError, AutomationData.WAIT_TIME_20S), String.format("'%s' error message is not displayed", LocaleWeb.ApplePay.pleaseEnterASecurityCode));
    }

    @Override
    public void verifyInvalidSecurityCodeFieldInlineError() throws Exception {
        waitForElementToPresentAndDisplayed(securityCodeShouldBe3NumbersInlineError, AutomationData.WAIT_TIME_60S);
        Assert.assertTrue(isElementExistsOnScreenBy(securityCodeShouldBe3NumbersInlineError, AutomationData.WAIT_TIME_20S), String.format("'%s' error message is not displayed", LocaleWeb.ApplePay.securityCodeShouldBe3Numbers));
    }

    @Override
    public void verifyFullPageErrorForPasswordChange() throws Exception {
        Assert.assertTrue(isElementExistsOnScreenBy(canNotAddCardsErrorMessage, AutomationData.WAIT_TIME_20S), String.format("'%s' error message is not displayed", LocaleWeb.ApplePay.cannotAddFollowingCardsErrorMessage));
        Assert.assertTrue(isElementExistsOnScreenBy(returnToAppleWalletForAlternativeOptionMessage, AutomationData.WAIT_TIME_20S), String.format("'%s' error message is not displayed", LocaleWeb.ApplePay.returnToAppleWalletForAlternativeOptionMessage));
    }

    @Override
    public void clickBackToAccountsLink() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(backToAccountsLink, AutomationData.WAIT_TIME_20S);
        findElementBy(backToAccountsLink).click();
    }

}

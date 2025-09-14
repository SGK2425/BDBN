package com.quantum.steps.ui.salesOffers.paplp;
import com.quantum.interfaces.salesOffers.PAPLPApplicationFormInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public abstract class PAPLPApplicationFormBase extends PageObject_Base implements PAPLPApplicationFormInterface {
    private static final By termsConditionCheckbox = By.xpath("(//*[@class='checkbox-label'])[1]");
    private static final By continueBtnTCScreen = By.id("page-loc-agreement-approved-next-button-element");
    private static final By loanPurpose = By.id("loan-purpose-input-element");
    private static final By workPhone = By.xpath("(//*[@id='phone-edit-button-element'])[2]");
    private static final By continueBtnLandingScreen = By.xpath("//*[@id='landing-page-submit-btn-element']");
    private static final By editButton = By.xpath("//*[@id='lived-here-edit-button-element']");
    private static final By updateButton = By.xpath("//*[@id='lived-here-update-button-element']");
    private static final By submitButton = By.xpath("//*[@id='review-page-submit-button-element']");
    private static final By noRadioButton = By.xpath("//*[@id='button-paploc-creditor-insurance-no-radio-button-button']");
    private static final By loanPurposeDropDown = By.xpath("//*[@id='loan-purpose-input-element']");
    private static final By decisionTitle = By.xpath("//*[@id='page-decision-approved-title']");
    private static final By decisionDescription = By.xpath("//*[@id='page-decision-approved-description']");
    private static final By updateWorkPhoneButton = By.xpath("//*[@id='phone-update-button-element']");
    private static final By paplpLiveHereSince = By.id("lived-here-page-component-element");
    private static final By workTextBox = By.id("work-phone-page-component-phone-input-element");
    private static final By rootElement = By.xpath("//app-lme-banner-offer//div[contains(@class, 'flex')]");
    private static final By continueButtonOfferBannerShadowElement = By.cssSelector("#offer-apply-lg");

    @Override
    public void clickPAPLPBannerAcceptNowButton() throws Exception {
        shadowDomFindAndClickElementBy(rootElement,continueButtonOfferBannerShadowElement);
        waitForNewLinkAndNavigateToIt(continueBtnLandingScreen, 2);
        navigateToTab("product-info-pa-plp");
        getDriver().manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
    }
    @Override
    public void clickOnContinueButtonOnLandingPage() throws Exception {
        clickElementBy(continueBtnLandingScreen,AutomationData.WAIT_TIME_30S);
    }
    @Override
    public void clickOnCheckboxOnTCPage() throws Exception {
        clickElementBy(termsConditionCheckbox, AutomationData.WAIT_TIME_30S);
    }
    @Override
    public void clickOnContinueButtonOnTCPage() throws Exception {
        clickElementBy(continueBtnTCScreen,AutomationData.WAIT_TIME_30S);
    }
    @Override
    public void clickOnAddressDatePicker() throws Exception {
        clickElement(editButton);
        WebElement textBox = findElementBy(paplpLiveHereSince);
        textBox.sendKeys(LocaleWeb.SalesOffers.livedHereSince);
        clickElement(updateButton);
    }
    @Override
    public void clickOnWorkPhoneNumber() throws Exception {
        clickElement(workPhone);
        WebElement workPhoneTextBox = findElementBy(workTextBox);
        workPhoneTextBox.sendKeys(LocaleWeb.SalesOffers.phone);
        clickElement(updateWorkPhoneButton);
    }
    @Override
    public void clickOnLoanPurposeDropdown() throws Exception {
        clickElement(loanPurposeDropDown);
        selectDropdownByIndex(loanPurpose, 2);
    }
    @Override
    public void selectNoRadioButton() throws Exception {
        clickElement(noRadioButton);
    }
    @Override
    public void clickSubmitButton() throws Exception {
       clickElementBy(submitButton,AutomationData.WAIT_TIME_60S);
    }
    @Override
    public void verifyConfirmationScreen() throws Exception {
        verifyElementText(decisionTitle, LocaleWeb.SalesOffers.decisionTitle);
        verifyElementText(decisionDescription, LocaleWeb.SalesOffers.decisionDescription);
    }
}

package com.quantum.steps.ui.overviewPage.craDirectDeposit;

import com.quantum.interfaces.CRADirectDepositInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.BaseTest;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.ElementInLineErrors;
import com.quantum.steps.ui.globals.freddy.GlobalsBase;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class CRADirectDepositBase extends PageObject_Base implements CRADirectDepositInterface {
    Takeover takeover = new Takeover(By.cssSelector("div.inline-takeover"), 3);
    ThreadLocal<String> accountName = new ThreadLocal<>();
    //Enter details locators
    private static final By manage = By.xpath(String.format("//span/div[contains(text(),'%s')]", LocaleWeb.AccountDetails.manageBtn));
    private static final By setupCRADepositsTxt = By.xpath(String.format("//p[contains(text(),'%s')]", LocaleWeb.CRADirectDeposit.setupCRADepositsTxt));
    private By setupCRADeposits = By.xpath(String.format("//p[contains(text(),'%s')]", LocaleWeb.CRADirectDeposit.craDirectDepositlink));
    private By enterDetailsHeader = By.xpath(String.format("//h2[contains(text(),'%s')]", LocaleWeb.CRADirectDeposit.enterDetailsHeader));
    private By enterDetailsBody = By.xpath(String.format("//p[contains(text(),'%s')]", LocaleWeb.CRADirectDeposit.enterDetailsBody));
    private By enterDetailsStatusHeader = By.xpath(String.format("//h2[contains(text(),'%s')]", LocaleWeb.CRADirectDeposit.enterDetailsStatusHeader));
    private By takeoverHeaderTitle = By.xpath(String.format("//h1[contains(@id,'takeover-title')]/span[contains (text(), '%s')]",LocaleWeb.CRADirectDeposit.takeoverHeader));
    private By selectAccountDropdown = By.xpath("//fdc-dropdown[@id='main-account-dropdown-id']/descendant::select");
    private By sinNumberTxt = By.xpath("//*[@formcontrolname='sinNumber']//input");
    private By sinButton = By.xpath(String.format("//span[contains(@aria-label,'%s') or contains(@aria-label,'%s')]", LocaleWeb.CRADirectDeposit.showSIN, LocaleWeb.CRADirectDeposit.hideSIN));
    private By bannerErrorIcon = By.xpath("//fdc-notification-banner//span[contains(@class,'icon notification-icon medium error-red')]");
    private By bannerHdrErrorMsg = By.xpath(String.format("//div[contains(text(),\"%s\")]", LocaleWeb.CRADirectDeposit.bannerHeaderErrorMsg));
    private By bannerBdyErrorMsg = By.xpath(String.format("//fdc-notification-banner//p[contains(text(),'%s')]", LocaleWeb.CRADirectDeposit.bannerBodyErrorMsg));
    private By bannerErrorXpath1 = By.xpath("//div[@class='links']//span");
    private By bannerErrorXpath2 = By.xpath("//div[@class='links']/div/following-sibling::div//span");
    private By sinErrorMsg = By.xpath("//span[contains(@id,'inline-error')]");
    private By accountHdrXpath = By.xpath(String.format("//label[text()='%s']/ancestor::fdc-dropdown", LocaleWeb.CRADirectDeposit.accountHdr));
    private By accountSelectXpath = By.xpath(String.format("//label[text()='%s']/ancestor::fdc-dropdown//select", LocaleWeb.CRADirectDeposit.accountHdr));
    private By sinHdrXpath = By.xpath(String.format("//label[text()='%s']/ancestor::fdc-input", LocaleWeb.CRADirectDeposit.sinHdr));
    private By sinInputXpath = By.xpath(String.format("//label[text()='%s']/ancestor::fdc-input//input", LocaleWeb.CRADirectDeposit.sinHdr));
    private By accountErrorMsg = By.xpath("//fdc-dropdown[@id='main-account-dropdown-id']/descendant::span[contains(@id,'inline-error')]");
    private By headsUpHeader = By.xpath(String.format("//h2[contains(text(),'%s')]", LocaleWeb.CRADirectDeposit.headsUp));
    private By headsUpContent = By.xpath(String.format("//p[contains(text(),'%s')]", LocaleWeb.CRADirectDeposit.headsUpContent));
    private By cancelBtn = By.xpath("//span[contains(@id,'inline-takeover-takeover-bottom-link-text')]/ancestor::button");
    private By stayBtn = By.xpath("//fdc-button[contains(@id,'inline-takeover-warning-banneroverlay-banner-secondary-button')]/button");
    private By leaveBtn = By.xpath("//fdc-button[contains(@id,'inline-takeover-warning-banneroverlay-banner-primary-button')]/button");
    private By continueBtn = By.xpath("//fdc-button[contains(@id,'inline-takeover-takeover-primary-button')]/button");

    //Verify details locators
    private By reviewHeader = By.xpath(String.format("//h2[contains(text(),'%s')]", LocaleWeb.CRADirectDeposit.reviewHeader));
    private By reviewBody = By.xpath(String.format("//div[contains(text(),'%s')]", LocaleWeb.CRADirectDeposit.reviewBody));
    private By reviewAccountLabel = By.xpath(String.format("//div[contains(text(),'%s')]", LocaleWeb.CRADirectDeposit.reviewAccountLabel));
    private By sinLabel = By.xpath(String.format("//app-review-details-step//div[contains(text(),'%s')]", LocaleWeb.CRADirectDeposit.sinNumberLabel));
    private By termsConditionLabel = By.xpath(String.format("//span[contains(text(),'%s')]", LocaleWeb.CRADirectDeposit.termsConditionLabel));
    private By termsConditionLink = By.id("change-statement-options-terms-and-conditions-link-id");
    private By sinNumberValue = By.xpath("//app-review-details-step//div/span");
    private By editBtn = By.xpath("//fdc-button[contains(@id,'inline-takeover-takeover-secondary-button')]/button");
    private By hideBtnReview = By.cssSelector("button.icon-button");
    private By showBtnReview = By.cssSelector("button.icon-button");
    private By termsConditionsConsentHdr = By.xpath(String.format("//div[contains(text(),'%s')]", LocaleWeb.CRADirectDeposit.termsConditionsConsentHeader));
    private By termsConditionsConsentBdy1 = By.xpath(String.format("//div[contains(text(),'%s')]", LocaleWeb.CRADirectDeposit.termsConditionsConsentBody1));
    private By termsConditionsConsentBdy2 = By.xpath(String.format("//div[contains(text(),'%s')]", LocaleWeb.CRADirectDeposit.termsConditionsConsentBody2));
    private By termsConditionsPrivacyHdr = By.xpath(String.format("//h2[contains(text(),'%s')]", LocaleWeb.CRADirectDeposit.termsConditionsPrivacyHeader));
    private By termsConditionsPrivacyBdy = By.xpath(String.format("//span[contains(text(),\"%s\")]", LocaleWeb.CRADirectDeposit.termsConditionsPrivacyBody));

    //confirmation locators
    private By confirmationHeader = By.xpath(String.format("//h2[contains(text(),'%s')]", LocaleWeb.CRADirectDeposit.confirmationHeader));
    private By confirmationBody1 = By.xpath(String.format("//div[contains(text(),'%s')]", LocaleWeb.CRADirectDeposit.confirmationBody1));
    private By confirmationBody2 = By.xpath(String.format("//div[contains(text(),'%s')]", LocaleWeb.CRADirectDeposit.confirmationBody2));
   private By confirmationContent= By.xpath(String.format("//div[contains(@class,'fdc-body1 mb-56p mb-sm-24p')]"));

    @Override
    public void clickCRADirectDepositLink() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(setupCRADeposits,AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(setupCRADepositsTxt,AutomationData.WAIT_TIME_10S);
        Assert.assertTrue(findElementBy(setupCRADepositsTxt).isDisplayed(), "Set up CRA Deposit tile additional text is not displayed");
        clickElement(setupCRADeposits);
    }

    @Override
    public void verifyCRADirectDepositLink() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(setupCRADeposits,AutomationData.WAIT_TIME_60S);
        Assert.assertTrue(findElementBy(setupCRADeposits).isDisplayed(), "Set up CRADeposits link is not displayed");
    }

    @Override
    public void clickPrimaryButton() throws Exception {
        scrollToElement(continueBtn);
        findElementBy(continueBtn).click();
    }

    @Override
    public void clickExitButton() throws Exception {
        scrollToElement(cancelBtn);
        findElementBy(cancelBtn).click();
    }

    @Override
    public void clickEditButton() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(editBtn, AutomationData.WAIT_TIME_10S);
        findElementBy(editBtn).click();
    }

    @Override
    public void clickOnTakeoverStayButton() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(stayBtn, AutomationData.WAIT_TIME_10S);
        findElementBy(stayBtn).click();
    }

    @Override
    public void clickOnTakeoverLeaveButton() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(leaveBtn, AutomationData.WAIT_TIME_10S);
        findElementBy(leaveBtn).click();
    }

    @Override
    public void verifyUserIsOnTakeoverStepX(int currentStep) throws Exception {
        takeover.verifyStepTextOnStepX(currentStep, GlobalsWeb.stepperProgressBarTextBy, LocaleWeb.TakeoverThreeSteps.stepProgressBarText);
    }

    @Override
    public void verifyEnterDetailsTakeoverHeaderTitle() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(takeoverHeaderTitle, AutomationData.WAIT_TIME_10S);
      Assert.assertTrue(findElementBy(takeoverHeaderTitle).getText().equals(LocaleWeb.CRADirectDeposit.takeoverHeader),
               "Header title for CRA direct deposit is not matched "+findElementBy(takeoverHeaderTitle).getText());
    }

    @Override
    public void verifyEnterDetailsContent() throws Exception {
        common.verifyPageTitle(LocaleWeb.CRADirectDeposit.enterDetailsPageTitle);
        Assert.assertTrue(findElementBy(enterDetailsBody).getText().contains(LocaleWeb.CRADirectDeposit.enterDetailsBody),
                "Enter details body content doesn't match");
        Assert.assertTrue(findElementBy(By.xpath("//span[contains(text(),'"+LocaleWeb.CRADirectDeposit.incomeTaxRefundLabel+"')]/parent::li")).isDisplayed(),
                "Income tax refund Label doesn't match");
        Assert.assertTrue(findElementBy(By.xpath("//span[contains(text(),'"+LocaleWeb.CRADirectDeposit.gstLabel+"')]/parent::li")).isDisplayed(),
                "GST/HST Label doesn't match");
        Assert.assertTrue(findElementBy(By.xpath("//span[contains(text(),'"+LocaleWeb.CRADirectDeposit.childBenefitLabel+"')]/parent::li")).isDisplayed(),
                "Child Benefit Label doesn't match");
        Assert.assertTrue(findElementBy(By.xpath("//span[contains(text(),'"+LocaleWeb.CRADirectDeposit.workingTaxBenefitLabel+"')]/parent::li")).isDisplayed(),
                "Working Tax Label doesn't match");
        Assert.assertTrue(findElementBy(enterDetailsStatusHeader).getText().contains(LocaleWeb.CRADirectDeposit.enterDetailsStatusHeader),
                "Enter details Status header content doesn't match");
        Assert.assertTrue(findElementBy(By.xpath("//span[contains(text(),'"+LocaleWeb.CRADirectDeposit.enterDetailsStatusBody1+"')]/parent::li")).isDisplayed(),
                "Calling CRA Label doesn't match");
        Assert.assertTrue(findElementBy(By.xpath("//span[contains(text(),'"+LocaleWeb.CRADirectDeposit.enterDetailsStatusBody2+"')]/parent::li")).isDisplayed(),
                "Login into CRA Label doesn't match");
    }

    @Override
    public void selectAccountFromDropdown() throws Exception {
        Select account = new Select(findElementBy(selectAccountDropdown));
        account.selectByIndex(1);
        verifyAccountIsSelectedFromDropdown();
        accountName.set(findElementBy(By.xpath("//fdc-dropdown[@id='main-account-dropdown-id']/descendant::select/option[@selected='true']")).getAttribute("innerText"));
        Logger.logComment("Account selected from Dropdown "+accountName.get());
    }

    @Override
    public void selectAccountFromDropdownByValue(String accountName) throws Exception {
        Select account = new Select(findElementBy(selectAccountDropdown));
        account.selectByVisibleText(accountName);
    }

    @Override
    public void verifyAccountIsSelectedFromDropdown() throws Exception {
        String account = findElementBy(By.cssSelector("#main-account-dropdown-id option[selected='true']")).getAttribute("innerText");
        account = account.split(" ")[1];
        Assert.assertTrue(account.matches("[0-9]{4}"), "Account number is incorrect");
    }

    @Override
    public void enterSINNumber(String sinNumber) throws Exception {
        findElementBy(sinNumberTxt).click();
        findElementBy(sinNumberTxt).clear();
        Thread.sleep(500);
        findElementBy(sinNumberTxt).sendKeys(sinNumber);
    }
    @Override
    public void clearSINNumber() throws Exception {
        WebElement element = findElementBy(sinNumberTxt);
        String inputTxt = findElementBy(sinNumberTxt).getAttribute("value");
        inputTxt.codePoints().forEach(c -> element.sendKeys(Keys.BACK_SPACE));
    }

    @Override
    public void verifySINNumber(String sinNumber) throws Exception {
        Assert.assertEquals(findElementBy(sinNumberTxt).getAttribute("value"), sinNumber);
    }

    @Override
    public void verifySINNumberIsMasked() throws Exception {
        String inputType = findElementBy(sinNumberTxt).getAttribute("type");
        Assert.assertEquals(inputType, "password");
    }

    @Override
    public void verifySINNumberIsUnMasked() throws Exception {
        findElementBy(sinButton).click();
        String inputType = findElementBy(sinNumberTxt).getAttribute("type");
        Assert.assertEquals(inputType, "text");
        findElementBy(sinButton).click();
        verifySINNumberIsMasked();
    }

    @Override
    public void verifyHeadsUpContent() throws Exception {
        Assert.assertTrue(findElementBy(headsUpHeader).isDisplayed(),"Heads up header doesn't match");
        Assert.assertTrue(findElementBy(headsUpContent).isDisplayed(),"Heads up content doesn't match");
    }

    @Override
    public void verifyErrorNoAccountSelected() throws Exception {
        ElementInLineErrors accountSelect = new ElementInLineErrors(accountHdrXpath);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.CRADirectDeposit.accountErrorMsg));
        accountSelect.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        ArrayList<By> inlineErrorBanner= new ArrayList<>();
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerXpath);
        inlineErrorBanner.add(bannerHdrErrorMsg);
        inlineErrorBanner.add(bannerBdyErrorMsg);
        inlineErrorBanner.add(bannerErrorXpath1);
        common.verifyErrorBannerWithScrollability(inlineErrorBanner);
        common.verifyElementFocused(accountSelectXpath);
    }

    @Override
    public void verifyErrorWhenNoSINIsEntered() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(bannerHdrErrorMsg, AutomationData.WAIT_TIME_30S);
        ElementInLineErrors sinHeaderTxt = new ElementInLineErrors(sinHdrXpath);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.CRADirectDeposit.emptySINError));
        sinHeaderTxt.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        ArrayList<By> inlineErrorBanner= new ArrayList<>();
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerXpath);
        inlineErrorBanner.add(bannerHdrErrorMsg);
        inlineErrorBanner.add(bannerBdyErrorMsg);
        inlineErrorBanner.add(bannerErrorXpath1);
        common.verifyErrorBannerWithScrollability(inlineErrorBanner);
        common.verifyElementFocused(sinInputXpath);
    }

    @Override
    public void verifyErrorForInvalidSIN() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(bannerHdrErrorMsg, AutomationData.WAIT_TIME_30S);
        ElementInLineErrors sinHeaderTxt = new ElementInLineErrors(sinHdrXpath);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.CRADirectDeposit.invalidSINError));
        sinHeaderTxt.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        ArrayList<By> inlineErrorBanner= new ArrayList<>();
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerXpath);
        inlineErrorBanner.add(bannerHdrErrorMsg);
        inlineErrorBanner.add(bannerBdyErrorMsg);
        inlineErrorBanner.add(bannerErrorXpath1);
        common.verifyErrorBannerWithScrollability(inlineErrorBanner);
        common.verifyElementFocused(sinInputXpath);
    }

    @Override
    public void verifyErrorWhenSINStartsWithZero() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(bannerHdrErrorMsg, AutomationData.WAIT_TIME_30S);
        ElementInLineErrors sinHeaderTxt = new ElementInLineErrors(sinHdrXpath);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.CRADirectDeposit.incorrectSINError));
        sinHeaderTxt.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        ArrayList<By> inlineErrorBanner= new ArrayList<>();
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerXpath);
        inlineErrorBanner.add(bannerHdrErrorMsg);
        inlineErrorBanner.add(bannerBdyErrorMsg);
        inlineErrorBanner.add(bannerErrorXpath1);
        common.verifyErrorBannerWithScrollability(inlineErrorBanner);
        common.verifyElementFocused(sinInputXpath);
    }

    @Override
    public void verifyErrorIncorrectSINFormat() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(bannerHdrErrorMsg, AutomationData.WAIT_TIME_30S);
        ElementInLineErrors sinHeaderTxt = new ElementInLineErrors(sinHdrXpath);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.CRADirectDeposit.incorrectSINError));
        sinHeaderTxt.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        ArrayList<By> inlineErrorBanner= new ArrayList<>();
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerXpath);
        inlineErrorBanner.add(bannerHdrErrorMsg);
        inlineErrorBanner.add(bannerBdyErrorMsg);
        inlineErrorBanner.add(bannerErrorXpath1);
        common.verifyErrorBannerWithScrollability(inlineErrorBanner);
        common.verifyElementFocused(sinInputXpath);
    }

    @Override
    public void verifyReviewHeader() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(reviewHeader, AutomationData.WAIT_TIME_30S);
        common.verifyPageTitle(LocaleWeb.CRADirectDeposit.reviewPageTitle);
        Assert.assertTrue(findElementBy(reviewHeader).isDisplayed(), "Review Header is not displayed");
    }

    @Override
    public void verifyReviewBodyAndContent() throws Exception {
        Assert.assertTrue(findElementBy(reviewBody).isDisplayed(), "Review Body is not matched");
        Assert.assertTrue(findElementBy(reviewAccountLabel).isDisplayed(), "Review Account Label is not matched");
        Assert.assertTrue(findElementBy(sinLabel).isDisplayed(), "SIN Label is not matched");
        Assert.assertTrue(findElementBy(termsConditionLabel).isDisplayed(), "Terms and conditions Label is not matched");
    }

    @Override
    public void verifyAccountNumberOnReviewPage() throws Exception {
        By accountNumLocator = By.xpath(String.format("//div[contains(text(),'%s')]", accountName.get()));
        Assert.assertTrue(findElementBy(accountNumLocator).isDisplayed(), "Account number not matched");
    }

    @Override
    public void verifySINNumberOnReviewPage(String sin) throws Exception {
        Assert.assertTrue(findElementBy(sinNumberValue).getText().equals(sin), "SIN not matched");
    }

    @Override
    public void unMaskSINNumber(String sin) throws Exception {
        findElementBy(sinButton).click();
        String attr = findElementBy(sinNumberTxt).getAttribute("type");
        Assert.assertTrue(attr.equals("text"), "SIN Number is not unmasked");
        Assert.assertTrue(findElementBy(sinNumberTxt).getAttribute("value").equals(sin), "SIN Number not matched");
    }

    @Override
    public void maskSINNumber() throws Exception {
        findElementBy(sinButton).click();
        String attr = findElementBy(sinNumberTxt).getAttribute("type");
        Assert.assertTrue(attr.equals("password"), "SIN Number is not masked");
    }

    @Override
    public void verifyTermsAndConditionLink() throws Exception {
        Assert.assertTrue(findElementBy(termsConditionLink).isDisplayed(), "Terms and condition Link is not displayed");
    }

    @Override
    public void verifyConfirmationHeader() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(confirmationHeader, AutomationData.WAIT_TIME_30S);
        common.verifyPageTitle(LocaleWeb.CRADirectDeposit.confirmationPageTitle);
        Assert.assertTrue(findElementBy(confirmationHeader).isDisplayed(), "Confirmation Header not matched");
    }

    @Override
    public void verifyConfirmationBodyAndContent() throws Exception {
        Assert.assertTrue(findElementBy(confirmationBody1).isDisplayed(), "Confirmation Body Line 1 not matched");
        Assert.assertTrue(findElementBy(confirmationBody2).isDisplayed(), "Confirmation Body Line 2 not matched");
        Assert.assertTrue(findElementBy(By.xpath("//span[contains(text(),'"+LocaleWeb.CRADirectDeposit.enterDetailsStatusBody1+"')]")).isDisplayed(),
                "Calling CRA Label doesn't match");
        Assert.assertTrue(findElementBy(By.xpath("//span[contains(text(),'"+LocaleWeb.CRADirectDeposit.enterDetailsStatusBody2+"')]")).isDisplayed(),
                "Login into CRA Label doesn't match");
        String actualContent = LocaleWeb.CRADirectDeposit.confirmationContent1 +'\n'+'\n'+LocaleWeb.CRADirectDeposit.confirmationContent2;
        Assert.assertTrue(findElementBy(confirmationContent).getText().equals(actualContent),
                "Confirmation Content not matched"+findElementBy(confirmationContent).getText());
    }

    @Override
    public void unMaskAndVerifyReviewSIN(String sin) throws Exception {
        findElementBy(hideBtnReview).click();
        Assert.assertTrue(findElementBy(sinNumberValue).getText().equals(sin), "SIN not matched");
    }

    @Override
    public void maskAndVerifyReviewSIN() throws Exception {
        findElementBy(showBtnReview).click();
        Assert.assertTrue(findElementBy(sinNumberValue).getText().contains("•••••••••"), "SIN not matched");
    }

    @Override
    public void clickTermsConditionsCRA() throws Exception {
        findElementBy(termsConditionLink).click();
    }

    @Override
    public void verifyTermsConditionsNavigationCRA() throws Exception {
        BaseTest.navigateToTab("/review-details");
    }

    @Override
    public void verifyContentTermsCRA() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(termsConditionsConsentHdr, AutomationData.WAIT_TIME_20S);
        Assert.assertTrue(findElementBy(termsConditionsConsentHdr).isDisplayed(),
                "Terms and conditions Consent Header is not matched");
        Assert.assertTrue(findElementBy(termsConditionsConsentBdy1).isDisplayed(),
                "Terms and conditions Consent Body1 Content is not matched");
        Assert.assertTrue(findElementBy(termsConditionsConsentBdy2).isDisplayed(),
                "Terms and conditions Consent Body2  Content is not matched");
        Assert.assertTrue(findElementBy(termsConditionsPrivacyHdr).isDisplayed(),
                "Terms and conditions Privacy Header is not matched");
        Assert.assertTrue(findElementBy(termsConditionsPrivacyBdy).isDisplayed(),
                "Terms and conditions Privacy Body is not matched");
    }
}

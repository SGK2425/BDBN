package com.quantum.steps.ui.emt.autoDeposit.form;

import com.quantum.interfaces.AutoDepositFormInterface;
import com.quantum.locale.LocaleMobile;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.emt.BOS_getEMTAutoDepositRegistrationList;
import com.quantum.steps.api.bos.emt.BOS_getEMTProfile;
import com.quantum.steps.ui.globals.freddy.ElementInLineErrors;
import com.quantum.steps.ui.globals.freddy.GlobalsBase;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public abstract class AutoDepositFormBase extends PageObject_Base implements AutoDepositFormInterface {

    private static final By formTitleLocatorXpath = By.xpath(String.format("//app-emt-autodeposit-register//*[(@id ='emt-autodepost-register-takeover-title')]//*[contains(text(), '%s')]", LocaleWeb.AutoDeposit.registerForAutoDepositTitle));
    private static final By updateFormTitleXpath = By.xpath(String.format("//app-emt-autodeposit-edit//*[(@id ='emt-autodepost-edit-takeover-title')]//*[contains(text(), '%s')]", LocaleWeb.AutoDeposit.updateAutoDepositTitle));
    private static final By formContentXpath = By.xpath(".//*[@class='takeover-body']");
    private static final By takeOverXpath = By.xpath("//app-emt-autodeposit-register//app-inline-takeover");
    private static final By editTakeOverXpath = By.xpath("//app-emt-autodeposit-edit//app-inline-takeover");
    private static final Takeover takeover = new Takeover(takeOverXpath, 3);
    private static final By registerCancelButton = By.xpath(".//*[@id='emt-autodepost-register-takeover-bottom-link']//button");
    private static final By registerButton = By.xpath(".//*[@id='emt-autodepost-register-takeover-primary-button']//button");
    private static final By updateCancelButton = By.xpath(".//*[@id='emt-autodepost-edit-takeover-bottom-link']//button");
    private static final By updateButton = By.xpath(".//*[@id='emt-autodepost-edit-takeover-primary-button']//button");
    private static final By emailXpath = By.xpath(".//*[@id='email']");
    private static final By emailInputXpath = By.xpath(".//*[starts-with(@id,'email-input')]");
    private static final By accountXpath = By.xpath(String.format("//label[text()='%s']/ancestor::fdc-dropdown", LocaleWeb.AutoDeposit.autoDepositAccountsLabel));
    private static final By fdcOverlayBannerXpath = By.xpath("//fdc-overlay-banner[@id='autodeposit-register-takeover-banner']");
    private static final By leaveButtonXpath = By.xpath(".//*[@id='autodeposit-register-takeover-banner-primary-button']//button");
    private static final By accountSelectXpath = By.xpath(".//*[@id='register-credit-acc-list']//select");
    private static final By editAccountSelectXpath = By.xpath(".//*[@id='edit-credit-acc-list']//select");
    private static final String EMAIL_FORMAT_REGEX = "^(.+)@(.+)$";
    private static final By spinnerXpath = By.xpath(".//*[contains(@class,'spinner')]");
    public static String autoDepositFormTitle = LocaleMobile.AutoDeposit.registerForAutoDepositTitle;
    public static String autoDepositAccountLabel = LocaleMobile.AutoDeposit.autoDepositAccountLabel;
    private static final By accountErrorLinkXpath = By.xpath(String.format("//fdc-link//a//span[contains(text(), \"%s\")]", LocaleWeb.AutoDeposit.accountMandatoryErr));
    private static final By emailErrorLinkXpath = By.xpath(String.format("//fdc-link//a//span[contains(text(), \"%s\")]", LocaleWeb.AutoDeposit.emailMandatoryErr));


    @Override
    public void waitForAutoDepositRegistrationForm() throws Exception {
        waitForElementToPresentAndDisplayed(formTitleLocatorXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void selectXToCloseADRegistrationForm() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(takeOverXpath, registerCancelButton), AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void verifyRetailCustomerNameExists() throws Exception {
        String expectedName = BOS_getEMTProfile.getLegalName();
        autoDeposits.setLegalName(expectedName);
        String formContent = takeover.getModalTileOrBodyText(formContentXpath, AutomationData.WAIT_TIME_60S);
        Logger.logComment(String.format("Verifying the label '%s' in content", expectedName));
        Assert.assertTrue(formContent.contains(expectedName),
                String.format("'%s' expected Name not seen in actual content '%s'", expectedName, formContent));
    }

    @Override
    public void verifyAutoDepositRegistrationForm() throws Exception {
        String formContent = takeover.getModalTileOrBodyText(formContentXpath, AutomationData.WAIT_TIME_60S);
        common.verifyPageTitle(LocaleWeb.AutoDeposit.registerForAutoDepositPageTitle);
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.AutoDeposit.informationText);
        takeOverLabel.add(LocaleWeb.AutoDeposit.mandatoryTxt);
        takeOverLabel.add(LocaleWeb.AutoDeposit.nameLabel);
        takeOverLabel.add(LocaleWeb.AutoDeposit.noteText_AD);
        takeOverLabel.add(LocaleWeb.AutoDeposit.noteLabel);
        takeOverLabel.add(LocaleWeb.AutoDeposit.autoDepositEmailLabel);
        takeOverLabel.add(LocaleWeb.AutoDeposit.autoDepositAccountsLabel);
        takeOverLabel.add(LocaleWeb.AutoDeposit.adRegistrationHelperText);
        takeOverLabel.add(LocaleWeb.AutoDeposit.headsUp);
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(formContent.contains(label),
                    String.format("'%s' expected label not seen in actual content '%s'", label, formContent));
        });
        waitForElementToPresentAndDisplayed(new ByChained(takeOverXpath, registerCancelButton), AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(takeOverXpath, registerButton), AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void verifyEditADForm() throws Exception {
        waitForElementToDisappearBy(new ByChained(editTakeOverXpath, spinnerXpath), AutomationData.WAIT_TIME_20S);
        String expectedName = BOS_getEMTProfile.getLegalName();
        autoDeposits.setLegalName(expectedName);
        waitForElementToPresentAndDisplayed(updateFormTitleXpath, AutomationData.WAIT_TIME_60S);
        Takeover takeover = new Takeover(editTakeOverXpath, 3);
        String formContent = takeover.getModalTileOrBodyText(formContentXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.AutoDeposit.updateInformationText);
        takeOverLabel.add(LocaleWeb.AutoDeposit.mandatoryTxt);
        takeOverLabel.add(LocaleWeb.AutoDeposit.senderLabel);
        takeOverLabel.add(LocaleWeb.AutoDeposit.noteText_AD);
        takeOverLabel.add(LocaleWeb.AutoDeposit.noteLabel);
        takeOverLabel.add(LocaleWeb.AutoDeposit.autoDepositEmailLabel);
        takeOverLabel.add(LocaleWeb.AutoDeposit.autoDepositAccountsLabel);
        takeOverLabel.add(autoDeposits.getEmail());
        takeOverLabel.add(expectedName);
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(formContent.contains(label),
                    String.format("'%s' expected label not seen in actual content '%s'", label, formContent));
        });
        waitForElementToPresentAndDisplayed(new ByChained(editTakeOverXpath, updateCancelButton), AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(editTakeOverXpath, updateButton), AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void clickCancelToCloseADRegistrationForm() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(takeOverXpath, registerCancelButton), AutomationData.WAIT_TIME_60S);
        takeover.getElementFromModal(registerCancelButton).click();
    }

    @Override
    public void verifyEmailPrePopulated() throws Exception {
        Assert.assertTrue(!isEmailNotPopulated(), "Email field is populated");
        Assert.assertTrue(isEmailValidFormat(), "Email value format is correct");
        String registeredEmail = eTransfer.getEmtEmailAddress();
        WebElement emailInput = takeover.getElementFromModal(emailInputXpath, AutomationData.WAIT_TIME_60S);
        String actualEmail = emailInput.getAttribute("value");
        Assert.assertEquals(actualEmail, registeredEmail,
                String.format("'%s' Expected value not same as actual '%s'", registeredEmail, actualEmail));
    }

    @Override
    public String getEmail() throws Exception {
        String emailNonFormattedValue;
        emailNonFormattedValue = findElementBy(emailInputXpath).getAttribute("value");
        Logger.logComment("Email before format: " + emailNonFormattedValue);
        return emailNonFormattedValue;
    }

    @Override
    public void verifyEmailNotEnteredError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(emailXpath);
        waitForElementToPresentAndDisplayed(emailInputXpath, AutomationData.WAIT_TIME_20S);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.AutoDeposit.emailMandatoryErr));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));

        // Checking inline error banners
        ArrayList<By> inlineErrorBanner = new ArrayList<>();
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerXpath);
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerHeadingXpath);
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerContentXpath);
        inlineErrorBanner.add(emailErrorLinkXpath);
        common.verifyErrorBannerWithScrollability(inlineErrorBanner);
        common.verifyElementFocused(emailInputXpath);
    }

    @Override
    public void verifyDuplicateEmailEnteredError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(emailXpath);
        waitForElementToPresentAndDisplayed(emailInputXpath, AutomationData.WAIT_TIME_20S);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.AutoDeposit.emailAlreadyRegisteredForAutoDepositErr));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyAccountNotSelectedError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(accountXpath);
        waitForElementToPresentAndDisplayed(accountXpath, AutomationData.WAIT_TIME_20S);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.AutoDeposit.accountMandatoryErr));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));

        // Checking inline error banners
        ArrayList<By> inlineErrorBanner = new ArrayList<>();
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerXpath);
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerHeadingXpath);
        inlineErrorBanner.add(GlobalsBase.inlineErrorBannerContentXpath);
        inlineErrorBanner.add(accountErrorLinkXpath);
        common.verifyErrorBannerWithScrollability(inlineErrorBanner);
        common.verifyElementFocused(accountSelectXpath);
    }

    @Override
    public void selectRegister() throws Exception {
        takeover.clickOnPrimaryButton(registerButton);
    }

    @Override
    public void clickUpdate() throws Exception {
        if (autoDeposits.getEmail() != null && autoDeposits.getEmail().trim().length() > 0
                && autoDeposits.getAccount() != null && autoDeposits.getAccount().trim().length() > 0) {
            autoDepositConfirmation.addToAutoDepositsObject();
        }
        Takeover takeover = new Takeover(editTakeOverXpath, 3);
        takeover.clickOnPrimaryButton(updateButton);
    }


    @Override
    public void cancelEditEmail() throws Exception {
        Takeover takeover = new Takeover(editTakeOverXpath, 3);
        takeover.clickOnPrimaryButton(updateCancelButton);
    }

    @Override
    public void enterEmailToEdit(String email) throws Exception {
        autoDeposits.setEmail(email);
        ElementInLineErrors emailInput = new ElementInLineErrors(new ByChained(takeOverXpath, emailXpath));
        emailInput.sendTextToInput(emailInputXpath, email, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void enterEmail(String email) throws Exception {
        autoDeposits.setEmail(email);
        ElementInLineErrors emailInput = new ElementInLineErrors(new ByChained(takeOverXpath, emailXpath));
        emailInput.sendTextToInput(emailInputXpath, email, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void enterDuplicateEmailOnADForm() throws Exception {
        String existingEmail = BOS_getEMTAutoDepositRegistrationList.getExistingEmailFromAutoRegistration();
        enterEmail(existingEmail);
    }

    @Override
    public void clearEmailInEditForm() throws Exception {
        ElementInLineErrors emailInput = new ElementInLineErrors(new ByChained(takeOverXpath, emailXpath));
        WebElement element = findElementBy(emailInputXpath);
        String inputTxt = findElementBy(emailInputXpath).getAttribute("value");
        inputTxt.codePoints().forEach(c -> element.sendKeys(Keys.BACK_SPACE));
        clickElement(formTitleLocatorXpath);
    }

    @Override
    public void clickOnLeaveBanner() throws Exception {
        waitForElementToPresentAndDisplayed(fdcOverlayBannerXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(fdcOverlayBannerXpath, leaveButtonXpath), AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(new ByChained(fdcOverlayBannerXpath, leaveButtonXpath));
    }

    @Override
    public void selectAccountOnADForm(int index) throws Exception {
        Select accountDropDown = new Select(takeover.getElementFromModal(accountSelectXpath, AutomationData.WAIT_TIME_60S));
        accountDropDown.selectByIndex(index);
        String listedAccountNumber = accountDropDown.getFirstSelectedOption().getAttribute("value").replaceAll("\\D", "");
        listedAccountNumber = listedAccountNumber.substring(listedAccountNumber.length() - 7);
        String fullAccount = String.format("%s::%s", accountDropDown.getFirstSelectedOption().getAttribute("innerText"), listedAccountNumber);
        autoDeposits.setAccount(fullAccount);
    }

    @Override
    public void selectAccountOnEditADForm(int index) throws Exception {
        Takeover takeover = new Takeover(editTakeOverXpath, 3);
        waitForElementToPresentAndDisplayed(new ByChained(editTakeOverXpath, editAccountSelectXpath), AutomationData.WAIT_TIME_30S);
        common.verifyPageTitle(LocaleWeb.AutoDeposit.editAutoDepositPageTitle);
        Select accountDropDown = new Select(takeover.getElementFromModal(editAccountSelectXpath, AutomationData.WAIT_TIME_60S));
        accountDropDown.selectByIndex(index);
        String[] displayedTxt = accountDropDown.getFirstSelectedOption().getAttribute("innerText").split(" ");
        String listedAccountNumber = accountDropDown.getFirstSelectedOption().getAttribute("value").replaceAll("\\D", "");
        listedAccountNumber = listedAccountNumber.substring(listedAccountNumber.length() - 7);
        String accountName = String.format("%s %s", displayedTxt[0].replaceAll("[^\\p{IsAlphabetic}]", ""), listedAccountNumber);
        Logger.logComment(String.format("Account Name : '%s'", accountName));
        autoDeposits.setAccount(accountName);
    }

    /**
     * Check if Email is empty
     *
     * @return true if Email is empty and not populated, else false
     * @throws Exception
     */
    private boolean isEmailNotPopulated() throws Exception {
        Logger.logAction("Checking Email field is populated or not");
        String emailValue = getEmail();
        return !((emailValue.length() > 0) && emailValue.contains("@"));
    }

    /**
     * Check if Email format is valid
     *
     * @return true if Email format valid else false
     * @throws Exception
     */
    private boolean isEmailValidFormat() throws Exception {
        Logger.logAction("Checking Email format");
        String emailValue = getEmail();
        Pattern pattern = Pattern.compile(EMAIL_FORMAT_REGEX);
        Matcher matcher = pattern.matcher(emailValue);
        return matcher.matches();
    }
}

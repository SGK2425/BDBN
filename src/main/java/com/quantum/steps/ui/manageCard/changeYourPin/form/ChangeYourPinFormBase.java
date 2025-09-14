package com.quantum.steps.ui.manageCard.changeYourPin.form;

import com.quantum.interfaces.ChangeYourPinFormInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.ElementInLineErrors;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public abstract class ChangeYourPinFormBase extends PageObject_Base implements ChangeYourPinFormInterface {
    //ID for Change Your PIN
    private static final By changeYourPINTakeOverXpath = By.xpath("//app-inline-takeover[starts-with(@id,'pin-reset-takeover')]");
    private static final By changeYourPINTitleXpath = By.xpath("//*[starts-with(@id,'pin-reset-takeover-takeover-title')]");
    private static final By changeYourPINContentXpath = By.xpath("//*[contains(@class,'takeover-body')]");
    private static final By changeYourPINHeadsUpInfoXpath = By.xpath("//*[contains(@class,'fdc-subtitle1')]/ancestor::fdc-info-bar");
    private static final By changeYourPINHeadsUpInfoLinkXpath = By.xpath("//*[contains(@class,'fdc-subtitle1')]/ancestor::fdc-info-bar//a");
    private static final By changeYourPINHeadsUpBannerXpath = By.xpath("//*[contains(@class,'fdc-subtitle1')]/ancestor::fdc-notification-banner");
    private static final By changePINPrimaryButtonXpath = By.xpath(".//*[starts-with(@id,'pin-reset-takeover-takeover-primary-button')]//button");
    private static final By changeYourPINInputXpath = By.xpath("//fdc-input[@formcontrolname='pin']//input");
    private static final By changeYourPINRenterInputXpath = By.xpath("//fdc-input[@formcontrolname='reenterPin']//input");
    private static final By changePINTakeOverCloseButtonXpath = By.xpath(".//fdc-button[starts-with(@id,'pin-reset-takeover-takeover-bottom-link')]/button");
    private static final By labelPinInputXpath = By.xpath("//fdc-input[@formcontrolname='pin']//label");
    private static final By labelReEnterPinInput = By.xpath("//fdc-input[@formcontrolname='reenterPin']//label");
    private static final By fourNumberErrorXpath = By.xpath(String.format("//p[contains(text(),'%s')]/ancestor::div[contains(@class,'criterion')]", LocaleWeb.ManageCard.changePIN4NumberTxt));
    private static final By matchedPINErrorXpath = By.xpath(String.format("//p[contains(text(),'%s')]/ancestor::div[contains(@class,'criterion')]", LocaleWeb.ManageCard.matchedPIN));
    private static final By changeYourPinEnterErrorXpath = By.xpath("//fdc-input[@formcontrolname='pin']");
    private static final By changeYourPinReenterErrorXpath = By.xpath("//fdc-input[@formcontrolname='reenterPin']");
    private static final By changePINBannerLeaveXpath = By.xpath(".//*[@id='change-pin-inline-takeover-warning-banneroverlay-banner-primary-button']//button");
    private static final By changePINBannerXpath = By.xpath("//fdc-overlay//div[contains(@aria-labelledby,'change-pin-inline-takeover-warning')]");
    private static final By changePINBannerKeepXpath = By.xpath(".//*[@id='change-pin-inline-takeover-warning-banneroverlay-banner-primary-button']//button");
    private static final By changeYourPinEnterBannerXpath = By.xpath(String.format("//fdc-link/a/span[contains(text(), \"%s\")]",LocaleWeb.ManageCard.mandatoryNewPIN));
    private static final By changeYourPinReenterBannerXpath = By.xpath(String.format("//fdc-link/a/span[contains(text(), \"%s\")]",LocaleWeb.ManageCard.mandatoryReEnteredPIN));
    @Override
    public void verifyChangeYourPINTakeOver() throws Exception {
        waitForElementToPresentAndDisplayed(changeYourPINTakeOverXpath, AutomationData.WAIT_TIME_60S);
        Logger.logComment(String.format("Verifying %s Title on the TakeOver", LocaleWeb.ManageCard.changeYourPIN));
        String tileText = findElementBy(changeYourPINTitleXpath).getAttribute("innerText");
        Assert.assertEquals(tileText, LocaleWeb.ManageCard.changeYourPIN, String.format(
                "Expected txt '%s' not found in actual text '%s'", LocaleWeb.ManageCard.changeYourPIN, tileText));
        //Verify title of the page
        common.verifyPageTitle(LocaleWeb.ManageCard.changeYourPINPageTitle);
        String labelForEnterPin = findElementBy(labelPinInputXpath).getAttribute("innerText");
        String labelForReEnterPin = findElementBy(labelReEnterPinInput).getAttribute("innerText");
        Assert.assertEquals(labelForEnterPin, LocaleWeb.ManageCard.enterYourNewPINLabel, String.format(
                "Expected txt '%s' not found in actual text '%s'", LocaleWeb.ManageCard.enterYourNewPINLabel, labelForEnterPin));
        Assert.assertEquals(labelForReEnterPin, LocaleWeb.ManageCard.reEnterYourNewPINLabel, String.format(
                "Expected txt '%s' not found in actual text '%s'", LocaleWeb.ManageCard.reEnterYourNewPINLabel, labelForReEnterPin));
        String takeOverContent = findElementBy(changeYourPINContentXpath).getAttribute("innerText");
        Assert.assertTrue(takeOverContent.contains(LocaleWeb.ManageCard.changeYourPINStepperTxt), String.format(
                "Expected txt '%s' not found in actual text '%s'", LocaleWeb.ManageCard.changeYourPINStepperTxt, takeOverContent));
        String headsUPTxt = findElementBy(changeYourPINHeadsUpInfoXpath).getAttribute("innerText");
        Assert.assertTrue(headsUPTxt.contains(LocaleWeb.ChangeYourPin.changeYourPINProtectionTitle), String.format(
                "Expected txt '%s' not found in actual text '%s'", LocaleWeb.ChangeYourPin.changeYourPINProtectionTitle, headsUPTxt));
        Assert.assertTrue(headsUPTxt.contains(LocaleWeb.ChangeYourPin.changeYourPINProtectionContent), String.format(
                "Expected txt '%s' not found in actual text '%s'", LocaleWeb.ChangeYourPin.changeYourPINProtectionContent, headsUPTxt));
        String infoLink = findElementBy(changeYourPINHeadsUpInfoLinkXpath).getAttribute("innerText");
        Assert.assertTrue(infoLink.contains(LocaleWeb.ChangeYourPin.changeYourPINProtectionLinkText), String.format(
                "Expected txt '%s' not found in actual text '%s'", LocaleWeb.ChangeYourPin.changeYourPINProtectionLinkText, infoLink));
        infoLink = findElementBy(changeYourPINHeadsUpInfoLinkXpath).getAttribute("href");
        Assert.assertTrue(infoLink.contains(LocaleWeb.ChangeYourPin.changeYourPINProtectionLinkValue), String.format(
                "Expected txt '%s' not found in actual text '%s'", LocaleWeb.ChangeYourPin.changeYourPINProtectionLinkValue, infoLink));
        headsUPTxt = findElementBy(changeYourPINHeadsUpBannerXpath).getAttribute("innerText");
        Assert.assertTrue(headsUPTxt.contains(LocaleWeb.ManageCard.changeYourPINStepperHeadsUP), String.format(
                "Expected txt '%s' not found in actual text '%s'", LocaleWeb.ManageCard.changeYourPINStepperHeadsUP, headsUPTxt));
        Assert.assertTrue(headsUPTxt.contains(LocaleWeb.ManageCard.changeYourPINStepperHeadsUPTxt), String.format(
                "Expected txt '%s' not found in actual text '%s'", LocaleWeb.ManageCard.changeYourPINStepperHeadsUPTxt, headsUPTxt));
        String changePINTxt = findElementBy(new ByChained(changeYourPINTakeOverXpath, changePINPrimaryButtonXpath)).getAttribute("innerText");
        Assert.assertEquals(changePINTxt.toLowerCase().trim(), LocaleWeb.ManageCard.changePINButton.toLowerCase(), String.format(
                "Expected txt '%s' not found in actual text '%s'", LocaleWeb.ManageCard.changePINButton, changePINTxt));
        Assert.assertTrue(findElementBy(new ByChained(changeYourPINTakeOverXpath, changePINPrimaryButtonXpath)).isDisplayed(), String.format("'%s' Button is not displayed", changePINPrimaryButtonXpath));
        Assert.assertTrue(findElementBy(new ByChained(changeYourPINTakeOverXpath, changePINPrimaryButtonXpath)).isEnabled(), String.format("'%s' Button is not enabled", changePINPrimaryButtonXpath));
        Assert.assertTrue(findElementBy(new ByChained(changeYourPINTakeOverXpath, changePINTakeOverCloseButtonXpath)).isDisplayed(), String.format("'%s' Button is not displayed", changePINTakeOverCloseButtonXpath));
        Assert.assertTrue(findElementBy(new ByChained(changeYourPINTakeOverXpath, changePINTakeOverCloseButtonXpath)).isEnabled(), String.format("'%s' Button is not enabled", changePINTakeOverCloseButtonXpath));
        String closeButtonLabel = findElementBy(new ByChained(changeYourPINTakeOverXpath, changePINTakeOverCloseButtonXpath)).getText();
        Assert.assertEquals(closeButtonLabel.toLowerCase(), LocaleWeb.ManageCard.cancelButtonTxt.toLowerCase(), String.format(
                "'%s' Button Txt is not matching actual '%s'", LocaleWeb.ManageCard.cancelButtonTxt, closeButtonLabel));
        verifyLinkNavigation(changeYourPINHeadsUpInfoLinkXpath,LocaleWeb.ChangeYourPin.changeYourPINProtectionLinkValue);
    }
    @Override
    public void enterAValidValueOnEnterYourNewPIN() throws Exception {
        waitForElementToPresentAndDisplayed(changeYourPINInputXpath, AutomationData.WAIT_TIME_60S);
        WebElement changePINInputBox = findElementBy(changeYourPINInputXpath);
        Logger.logComment("Verifying Valid value : " + "1234");
        changePINInputBox.sendKeys("1234");
        WebElement fourNumberElem = findElementBy(fourNumberErrorXpath);
        String validInvalidTxt = fourNumberElem.getAttribute("class");
        Assert.assertTrue(validInvalidTxt.contains("valid"), String.format("'%s' does not contain valid expected it to contain", validInvalidTxt));
    }
    @Override
    public void enterAValidValueOnReEnterYourNewPIN() throws Exception {
        waitForElementToPresentAndDisplayed(changeYourPINRenterInputXpath, AutomationData.WAIT_TIME_60S);
        WebElement reEnterPINInputBox = findElementBy(changeYourPINRenterInputXpath);
        Logger.logComment("Verifying Valid value : " + "1234");
        reEnterPINInputBox.sendKeys("1234");
    }
    @Override
    public void enterABlankValueOnEnterYourNewPIN() throws Exception {
        waitForElementToPresentAndDisplayed(changeYourPINInputXpath, AutomationData.WAIT_TIME_60S);
        WebElement changePINInputBox = findElementBy(changeYourPINInputXpath);
        changePINInputBox.click();
        Logger.logComment("Verifying Blank value");
        Takeover takeover = new Takeover(changeYourPINTakeOverXpath, 3);
        takeover.clickOnPrimaryButton(changePINPrimaryButtonXpath);
        WebElement fourNumberElem = findElementBy(fourNumberErrorXpath);
        String validInvalidTxt = fourNumberElem.getAttribute("class");
        Assert.assertFalse(validInvalidTxt.contains("valid"), String.format("'%s' contains valid expected it not to contain", validInvalidTxt));
        ElementInLineErrors input = new ElementInLineErrors(changeYourPinEnterErrorXpath);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.ManageCard.mandatoryNewPIN));
        input.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        common.verifyErrorBannerWithScrollability(changeYourPinEnterBannerXpath);
        common.verifyElementFocused(changeYourPINInputXpath);
    }
    @Override
    public void enterABlankValueOnReEnterYourNewPIN() throws Exception {
        waitForElementToPresentAndDisplayed(changeYourPINRenterInputXpath, AutomationData.WAIT_TIME_60S);
        WebElement changePINInputBox = findElementBy(changeYourPINRenterInputXpath);
        changePINInputBox.click();
        Logger.logComment("Verifying Blank value");
        Takeover takeover = new Takeover(changeYourPINTakeOverXpath, 3);
        takeover.clickOnPrimaryButton(changePINPrimaryButtonXpath);
        ElementInLineErrors input = new ElementInLineErrors(changeYourPinReenterErrorXpath);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.ManageCard.mandatoryReEnteredPIN));
        input.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        common.verifyErrorBannerWithScrollability(changeYourPinReenterBannerXpath);
        common.verifyElementFocused(changeYourPINRenterInputXpath);
    }
    @Override
    public void invalidValueOnEnterYourNewPIN() throws Exception {
        waitForElementToPresentAndDisplayed(changeYourPINInputXpath, AutomationData.WAIT_TIME_60S);
        WebElement changePINInputBox = findElementBy(changeYourPINInputXpath);
        ArrayList<String> invalidValues = new ArrayList<>(Arrays.asList("ABCD", "!@#$", "@#45"));
        for (String invalidValue : invalidValues) {
            Logger.logComment("Verifying invalid character Error for value : " + invalidValue);
            changePINInputBox.sendKeys(invalidValue);
            String inputText = changePINInputBox.getText();
            Assert.assertEquals(inputText, "", String.format("BLANK Input TXT expected found '%s'", inputText));
            changePINInputBox.click();
            changePINInputBox.clear();
        }
    }
    @Override
    public void invalidNumbersOnEnterYourNewPIN() throws Exception {
        waitForElementToPresentAndDisplayed(changeYourPINInputXpath, AutomationData.WAIT_TIME_60S);
        WebElement changePINInputBox = findElementBy(changeYourPINInputXpath);
        ArrayList<String> invalidValues = new ArrayList<>(Arrays.asList("1", "12", "123"));
        for (String invalidValue : invalidValues) {
            Logger.logComment("Verifying invalid Number Error for value : " + invalidValue);
            changePINInputBox.sendKeys(invalidValue);
            waitForElementToPresentAndDisplayed(fourNumberErrorXpath, AutomationData.WAIT_TIME_20S);
            WebElement fourNumberElem = findElementBy(fourNumberErrorXpath);
            String validInvalidTxt = fourNumberElem.getAttribute("class");
            Assert.assertFalse(validInvalidTxt.contains("valid"), String.format("'%s' contains valid expected it not to contain", validInvalidTxt));
            changePINInputBox.click();
            changePINInputBox.clear();
        }
    }
    @Override
    public void enterAInvalidValueOnReEnterYourNewPIN() throws Exception {
        waitForElementToPresentAndDisplayed(changeYourPINRenterInputXpath, AutomationData.WAIT_TIME_60S);
        WebElement changePINInputBox = findElementBy(changeYourPINRenterInputXpath);
        Logger.logComment("Verifying Invalid value : " + "1334");
        changePINInputBox.sendKeys("1334");
        WebElement matchedPINElem = findElementBy(matchedPINErrorXpath);
        String validInvalidTxt = matchedPINElem.getAttribute("class");
        Assert.assertFalse(validInvalidTxt.contains("valid"), String.format("'%s' contains valid expected it not to contain", validInvalidTxt));
    }
    @Override
    public void verifyPINMatchContainer() throws Exception {
        WebElement matchedPINElem = findElementBy(matchedPINErrorXpath);
        String validInvalidTxt = matchedPINElem.getAttribute("class");
        Assert.assertTrue(validInvalidTxt.contains("valid"), String.format("'%s' doesn't contain valid expected it to contain", validInvalidTxt));

    }
    @Override
    public void clickOnChangePINPrimaryButton() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(new ByChained(changeYourPINTakeOverXpath, changePINPrimaryButtonXpath), AutomationData.WAIT_TIME_60S);
        Takeover takeover = new Takeover(changeYourPINTakeOverXpath, 3);
        takeover.clickOnPrimaryButton(changePINPrimaryButtonXpath);
    }
    @Override
    public void clickOnCloseChangeYourPINTakeOver() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(changeYourPINTakeOverXpath, changePINTakeOverCloseButtonXpath), AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(new ByChained(changeYourPINTakeOverXpath, changePINTakeOverCloseButtonXpath));
    }
    @Override
    public void clickOnChangePINLeaveButtonOnTakeOver() throws Exception {
        waitForElementToPresentAndDisplayed(changePINBannerXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(changePINBannerXpath, changePINBannerLeaveXpath), AutomationData.WAIT_TIME_60S);
        String bannerTxt = findElementBy(changePINBannerXpath).getAttribute("innerText");
        Logger.logComment(String.format("Verifying '%s' on Banner", LocaleWeb.AccountTransfers.exitBannerHdr));
        Assert.assertTrue(bannerTxt.contains(LocaleWeb.AccountTransfers.exitBannerHdr), String.format("'%s' actual title not matching expected '%s'", bannerTxt, LocaleWeb.AccountTransfers.exitBannerHdr));
        Logger.logComment(String.format("Verifying '%s' on Banner", LocaleWeb.AccountTransfers.exitBannerTxt));
        Assert.assertTrue(bannerTxt.contains(LocaleWeb.AccountTransfers.exitBannerTxt), String.format("'%s' actual txt not matching expected '%s'", bannerTxt, LocaleWeb.AccountTransfers.exitBannerTxt));
        findElementBy(new ByChained(changePINBannerXpath, changePINBannerLeaveXpath)).click();
    }
    @Override
    public void clickOnChangePINKeepButtonOnTakeOver() throws Exception {
        waitForElementToPresentAndDisplayed(changePINBannerXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(changePINBannerXpath, changePINBannerKeepXpath), AutomationData.WAIT_TIME_60S);
        findElementBy(new ByChained(changePINBannerXpath, changePINBannerKeepXpath)).click();
    }
}

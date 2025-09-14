package com.quantum.steps.ui.manageCard.creditCardActivation.form;

import com.quantum.interfaces.CreditCardActivationFormInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.ElementInLineErrors;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import org.openqa.selenium.By;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class CreditCardActivationFormBase extends PageObject_Base implements CreditCardActivationFormInterface {
    private static final By activateYourNewCardTakeOverXpath = By.xpath("//app-card-activation//app-inline-takeover[@id='card-activation-takeover']");
    private static final By activateYourNewCardTitleXpath = By.xpath("//app-card-activation//h1");
    private static final By activateYourNewCardContentXpath = By.xpath("//app-card-activation//p");
    private static final By activateYourNewCardExpFieldXpath = By.xpath("//app-card-activation//fdc-input[contains(@id,'cc-card-activation-expiry')]");
    private static final By activateYourNewCardCVVFieldXpath = By.xpath("//app-card-activation//fdc-input[contains(@id,'cc-card-activation-cvc')]");
    private static final By activateYourNewCardTakeOverCancelButtonXpath = By.xpath("//fdc-button[@id='card-activation-takeover-takeover-bottom-link']//button");
    private static final By activateYourNewCardTakeOverSubmitButtonXpath = By.xpath("//fdc-button[@id='card-activation-takeover-takeover-primary-button']//button");
    private static final By activateYourNewCardExpBannerXpath = By.xpath(String.format("//fdc-link/a/span[contains(text(), \"%s\")]",LocaleWeb.CreditCardActivation.mandatoryExpField));
    private static final By activateYourNewCardCVVBannerXpath = By.xpath(String.format("//fdc-link/a/span[contains(text(), \"%s\")]",LocaleWeb.CreditCardActivation.mandatoryCvvField));
    private static final By activateYourNewCardExpFocusXpath = By.xpath("//app-card-activation//fdc-input[contains(@id,'cc-card-activation-expiry')]//input");
    private static final By activateYourNewCardCVVFocusXpath = By.xpath("//app-card-activation//fdc-input[contains(@id,'cc-card-activation-cvc')]//input");
    @Override
    public void verifyActivateYourNewCardTakeOver() throws Exception {
        // Wait for the element to be present and displayed on the page
        waitForElementToPresentAndDisplayed(activateYourNewCardTakeOverXpath, AutomationData.WAIT_TIME_60S);
        // Log a comment indicating that we are verifying the header of the takeover
        Logger.logComment(String.format("Verifying %s Title on the TakeOver", LocaleWeb.ManageCard.activateYourNewCardTitle));
        // Retrieve the title text and Compare it to the expected value.
        String tileText = findElementBy(activateYourNewCardTitleXpath).getAttribute("innerText");
        Assert.assertEquals(tileText, LocaleWeb.ManageCard.activateYourNewCardTitle, String.format(
                "Expected txt '%s' not found in actual text '%s'", LocaleWeb.ManageCard.activateYourNewCardTitle, tileText));
        String takeOverContent = findElementBy(activateYourNewCardContentXpath).getAttribute("innerText");
        Assert.assertTrue(takeOverContent.contains(LocaleWeb.ManageCard.activateYourNewCardContentTxt), String.format(
                "Expected txt '%s' not found in actual text '%s'", LocaleWeb.ManageCard.activateYourNewCardContentTxt, takeOverContent));
        // Retrieve the inner text of the ExpDate element and Verify that it contains the expected label and hint text.
        String expDateFieldContent = findElementBy(activateYourNewCardExpFieldXpath).getAttribute("innerText");
        // Check label
        Assert.assertTrue(expDateFieldContent.contains(LocaleWeb.ManageCard.expDateFieldLabelTxt), String.format(
                "Expected txt '%s' not found in actual text '%s'", LocaleWeb.ManageCard.expDateFieldLabelTxt, expDateFieldContent));
        // Check hint text
        Assert.assertTrue(expDateFieldContent.contains(LocaleWeb.ManageCard.expDateFieldLabelTxt), String.format(
                "Expected txt '%s' not found in actual text '%s'", LocaleWeb.ManageCard.expDateFieldHintTxt, expDateFieldContent));
        // Retrieve the inner text of the CVV element and Verify that it contains the expected label and hint text.
        String cvvFieldContent = findElementBy(activateYourNewCardCVVFieldXpath).getAttribute("innerText");
        // Check label
        Assert.assertTrue(cvvFieldContent.contains(LocaleWeb.ManageCard.cvvFieldLabelTxt), String.format(
                "Expected txt '%s' not found in actual text '%s'", LocaleWeb.ManageCard.cvvFieldLabelTxt, cvvFieldContent));
        // Check hint text
        Assert.assertTrue(cvvFieldContent.contains(LocaleWeb.ManageCard.cvvFieldHintTxt), String.format(
                "Expected txt '%s' not found in actual text '%s'", LocaleWeb.ManageCard.cvvFieldHintTxt, cvvFieldContent));
    }
    @Override
    public void clickOnCancelActivateYourNewCardTakeOver() throws Exception {
        // Wait for the element to be present and displayed on the page
        waitForElementToPresentAndDisplayed(new ByChained(activateYourNewCardTakeOverXpath, activateYourNewCardTakeOverCancelButtonXpath), AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(new ByChained(activateYourNewCardTakeOverXpath, activateYourNewCardTakeOverCancelButtonXpath));
    }
    @Override
    public void clickOnSubmitActivateYourNewCardTakeOver() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(activateYourNewCardTakeOverXpath, activateYourNewCardTakeOverSubmitButtonXpath), AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(new ByChained(activateYourNewCardTakeOverXpath, activateYourNewCardTakeOverSubmitButtonXpath));
    }
    @Override
    public void invalidValueCheckOnDateField() throws Exception {
        waitForElementToPresentAndDisplayed(activateYourNewCardExpFieldXpath, AutomationData.WAIT_TIME_30S);
        ElementInLineErrors input = new ElementInLineErrors(activateYourNewCardExpFieldXpath);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.CreditCardActivation.mandatoryExpField));
        input.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        common.verifyErrorBannerWithScrollability(activateYourNewCardExpBannerXpath);
        common.verifyElementFocused(activateYourNewCardExpFocusXpath);

    }
    @Override
    public void invalidValueCheckOnCvvField() throws Exception {
        waitForElementToPresentAndDisplayed(activateYourNewCardCVVFieldXpath, AutomationData.WAIT_TIME_30S);
        ElementInLineErrors input = new ElementInLineErrors(activateYourNewCardCVVFieldXpath);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.CreditCardActivation.mandatoryCvvField));
        input.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        common.verifyErrorBannerWithScrollability(activateYourNewCardCVVBannerXpath);
        common.verifyElementFocused(activateYourNewCardCVVFocusXpath);


    }
}
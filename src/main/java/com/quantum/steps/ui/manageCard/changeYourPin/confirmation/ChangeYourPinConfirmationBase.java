package com.quantum.steps.ui.manageCard.changeYourPin.confirmation;

import com.quantum.interfaces.ChangeYourPinConfirmationInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;

import java.util.ArrayList;

public abstract class ChangeYourPinConfirmationBase extends PageObject_Base implements ChangeYourPinConfirmationInterface {
    private static final By changeYourPINTakeOverXpath = By.xpath("//app-inline-takeover[starts-with(@id,'pin-reset-takeover')]");
    private static final By changeYourPINTitleXpath = By.xpath("//*[starts-with(@id,'pin-reset-takeover-takeover-title')]");
    private static final By changeYourPINContentXpath = By.xpath("//*[contains(@class,'takeover-body')]");
    private static final By changePINPrimaryButtonXpath = By.xpath(".//*[starts-with(@id,'pin-reset-takeover-takeover-primary-button')]//button");
    private static final By pinResetImageXpath = By.xpath("//*[starts-with(@id,'pin-reset-success-image')]");
    private static final By atmLinkXpath = By.xpath(String.format("//*[contains(text(),'%s')]//ancestor::a", LocaleWeb.ManageCard.pinChangeInstr2Detail1part3));
    private static final By pinChangeConfirmationHdr = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.ManageCard.pinChangeConfirmationHdr));
    @Override
    public void verifyChangeYourPINConfirmationTakeOver() throws Exception {
        waitForElementToPresentAndDisplayed(changeYourPINTakeOverXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(pinResetImageXpath, AutomationData.WAIT_TIME_60S);
        //verify title of the page
        common.verifyPageTitle(LocaleWeb.ManageCard.changeYourPINConfirmationPageTitle);
        WebElement pinReset = findElementBy(pinResetImageXpath);
        Assert.assertTrue(pinReset.isDisplayed(), "Success Reset Card Img not seen");
        Logger.logComment(String.format("Verifying %s Title on the TakeOver", LocaleWeb.ManageCard.changeYourPIN));
        String tileText = findElementBy(changeYourPINTitleXpath).getAttribute("innerText");
        Assert.assertEquals(tileText, LocaleWeb.ManageCard.changeYourPIN, String.format(
                "Expected txt '%s' not found in actual text '%s'", LocaleWeb.ManageCard.changeYourPIN, tileText));
        String cardType = LocaleWeb.ManageCard.cardTypeVisa;
        if (AutomationData.isCreditCardDinners(AutomationData.getLinkedCardNumberToClick())) {
            cardType = LocaleWeb.ManageCard.cardTypeDinner;
        }
        else if (AutomationData.isCreditCardMC(AutomationData.getLinkedCardNumberToClick())) {
            cardType = LocaleWeb.ManageCard.cardTypeMasterCard;
        }
        String pinConfirmationTxt = String.format(LocaleWeb.ManageCard.pinChangeConfirmationTxt, cardType, getLast4Characters(AutomationData.getLinkedCardNumberToClick()));
        String takeOverContent = findElementBy(changeYourPINContentXpath).getText();
        ArrayList<String> listOfTxtToVerify = new ArrayList<>();
        listOfTxtToVerify.add(LocaleWeb.ManageCard.pinChangeConfirmationHdr);
        listOfTxtToVerify.add(pinConfirmationTxt);
        listOfTxtToVerify.add(LocaleWeb.ManageCard.pinChangeInstr);
        listOfTxtToVerify.add(LocaleWeb.ManageCard.pinChangeInstr1);
        listOfTxtToVerify.add(LocaleWeb.ManageCard.pinChangeInstr2);
        listOfTxtToVerify.add(LocaleWeb.ManageCard.pinChangeInstr1Detail1);
        listOfTxtToVerify.add(LocaleWeb.ManageCard.pinChangeInstr1Detail2);
        listOfTxtToVerify.add(LocaleWeb.ManageCard.pinChangeInstr1Detail2part2);
        listOfTxtToVerify.add(LocaleWeb.ManageCard.pinChangeInstr1Detail2part3);
        listOfTxtToVerify.add(LocaleWeb.ManageCard.pinChangeInstr2Detail1);
        listOfTxtToVerify.add(LocaleWeb.ManageCard.pinChangeInstr2Detail1part2);
        listOfTxtToVerify.add(LocaleWeb.ManageCard.pinChangeInstr2Detail1part3);
        listOfTxtToVerify.add(LocaleWeb.ManageCard.pinChangeInstr1Detail2part4);
        listOfTxtToVerify.add(LocaleWeb.ManageCard.pinChangeInstr2Detail2);
        if (manageCardTransaction.getCardLocked()) {
            listOfTxtToVerify.add(LocaleWeb.ManageCard.pinChangeTipTitle);
            listOfTxtToVerify.add(LocaleWeb.ManageCard.pinChangeTipTxt);
        }
        for (String itemToVerify : listOfTxtToVerify) {
            Logger.logComment(String.format("Verifying TXT '%s' on confirmation TakeOver", itemToVerify));
            Assert.assertTrue(takeOverContent.contains(itemToVerify), String.format(
                    "Expected txt '%s' not found in actual text '%s'", itemToVerify, takeOverContent));
        }
        waitForElementToPresentAndDisplayed(atmLinkXpath, AutomationData.WAIT_TIME_20S);
        WebElement atmLinkElem = findElementBy(atmLinkXpath);
        Assert.assertTrue(atmLinkElem.isDisplayed(), "Success Reset Card Img not seen");
        waitForElementToPresentAndDisplayed(pinChangeConfirmationHdr, AutomationData.WAIT_TIME_20S);
        //Txt Generated at RUN time
        waitForElementToPresentAndDisplayed(By.xpath(String.format("//h2[contains(text(),'%s')]", pinConfirmationTxt)), AutomationData.WAIT_TIME_20S);
        String changePINPrimaryButtonTxt = findElementBy(new ByChained(changeYourPINTakeOverXpath, changePINPrimaryButtonXpath)).getAttribute("innerText");
        Assert.assertTrue(changePINPrimaryButtonTxt.contains(LocaleWeb.ManageCard.backToManageCard.toUpperCase()), String.format(
                "Expected txt '%s' not found in actual text '%s'", LocaleWeb.ManageCard.backToManageCard, changePINPrimaryButtonTxt));
        Assert.assertTrue(findElementBy(new ByChained(changeYourPINTakeOverXpath, changePINPrimaryButtonXpath)).isDisplayed(), String.format("'%s' Button is not displayed", changePINPrimaryButtonXpath));
        Assert.assertTrue(findElementBy(new ByChained(changeYourPINTakeOverXpath, changePINPrimaryButtonXpath)).isEnabled(), String.format("'%s' Button is not enabled", changePINPrimaryButtonXpath));
    }
}

package com.quantum.steps.ui.overviewPage.craDirectDeposit;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.BaseTest;
import com.quantum.steps.Logger;
import org.openqa.selenium.By;
import org.testng.Assert;

public class CRADirectDepositWeb extends CRADirectDepositBase {
    private By infoSourceLink = By.xpath(String.format("//span[contains(text(),'%s')]", LocaleWeb.CRADirectDeposit.infoSourceLink));
    private By imageThumbsUp = By.xpath(String.format("//img[contains(@class,'pull-right')]"));
    private By printText = By.xpath(String.format("//div[contains(@class,'takeover-body')]//fdc-link/a[contains(@aria-label,'%s')]/span/span", LocaleWeb.CRADirectDeposit.printTxt));
    private By imagePrinter = By.xpath(String.format("//div[contains(@class,'takeover-body')]//fdc-link/a[contains(@aria-label,'%s')]/span",LocaleWeb.CRADirectDeposit.printTxt));
    private By termsConditionsClose = By.xpath("//fdc-icon-button//button[contains(@id,'cra-terms-and-conditions-modal-close-button')]");

    @Override
    public void clickInfoSourceLink() throws Exception {
        Logger.logComment("Verifying the Info Source link is opened and page title is confirmed");
        clickElement(infoSourceLink);
        navigateToTab(LocaleWeb.CRADirectDeposit.infoSourceURL);
        common.verifyPageTitle(LocaleWeb.CRADirectDeposit.infoSourcePageTitle);
    }
    @Override
    public  void verifyInfoSourceExternalLinkClosed() throws Exception{
        Logger.logComment("The verifyInfoSourceClosed() CRA InfoSource page close is only for mobile not required for web ");
    }
    @Override
    public void closeTermsConditions() throws Exception {
        navigateToTab("/review-details");
        Logger.logComment("Terms & Conditions overlay to be closed");
        clickElement(termsConditionsClose);
    }
    @Override
    public void verifyConfirmationBodyAndImageIcons() throws Exception {
        Assert.assertTrue(isElementExistsOnScreenBy(imageThumbsUp), "Confirmation Thumbs Up Image not present");
        Assert.assertTrue(isElementExistsOnScreenBy(printText), "Confirmation Print text not matched");
        Assert.assertTrue(isElementExistsOnScreenBy(imagePrinter), "Confirmation Printer Image not present");
    }
}

package com.quantum.steps.ui.overviewPage.voidcheque;

import com.google.common.base.Joiner;
import com.quantum.interfaces.VoidChequeInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.accountSummary.AccountSummaryWeb;
import com.quantum.utils.PerfectoExecutionDownloader;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.io.File;
import java.util.List;

import static com.quantum.utils.PerfectoExecutionDownloader.getSaveExecutionFolder;

public abstract class VoidChequeBase extends PageObject_Base implements VoidChequeInterface {
    private By voidChequeLink = By.xpath("//*[starts-with(@id,'manage-card-void-cheque-card')]");
    private By headerPage = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.VoidCheque.voidChequeHeader));
    private By headerPage2 = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.VoidCheque.voidChequeHeader2));
    private By content = By.cssSelector("div.fdc-body1.mt-24p");
    private By accountSelectionError = By.xpath("//*[contains(@class, 'input-container')]//select");
    private By downloadChequeBankServicesBtn = By.cssSelector("fdc-button[icon='download'] button");
    private By accountDropdown = By.xpath("//fdc-dropdown[@id='account-selection']/descendant::select");
    private By backToBankServicesLink = By.xpath(String.format("//span[contains(text(),'%s')]/ancestor::a[contains(@class,'link primary')]", LocaleWeb.VoidCheque.backToBankServices));
    ThreadLocal<String> pdfFileName = new ThreadLocal<>();

    @Override
    public void clickDownloadVoidCheque() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(voidChequeLink, AutomationData.WAIT_TIME_20S);
        findElementBy(voidChequeLink).click();
    }

    @Override
    public void readPDFAndVerifyContent() throws Exception {
        String pdfFile = Joiner.on(File.separator).join(getSaveExecutionFolder(), pdfFileName.get());
        Logger.logComment("Filename path is: " + pdfFile);
        String pdfContent = PerfectoExecutionDownloader.getContentFromPDFFile(pdfFile).trim();
        Logger.logComment("Customer name : "+AccountSummaryWeb.customerName.get().toUpperCase());
        Assert.assertTrue(pdfContent.contains(AccountSummaryWeb.customerName.get().toUpperCase()), "Void cheque doesn't have Customer name");
        Logger.logComment("Account number : "+AccountSummaryWeb.accountNumber.get());
        Assert.assertTrue(pdfContent.substring(pdfContent.length()-4).contains(AccountSummaryWeb.accountNumber.get()), "Void cheque doesn't have Account Number");
    }

    @Override
    public void verifyHeaderAndContentVoidCheque() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(headerPage, AutomationData.WAIT_TIME_10S);
        Assert.assertTrue(findElementBy(headerPage).isDisplayed(),
                "Header is not displayed Bank services - Void cheque");
        Assert.assertTrue(findElementBy(headerPage2).isDisplayed(),
                "Header2 is not displayed Bank services - Void cheque");
        Assert.assertTrue(findElementBy(content).getText().contains(LocaleWeb.VoidCheque.voidChequeBody),
                "Content for Void cheque Bank services is not displayed");
        //Verify Title of Void Cheque page.
        common.verifyPageTitle(LocaleWeb.VoidCheque.voidChequePageTitle);
    }

    @Override
    public void downloadVoidChequeBankServices() throws Exception {
        findElementBy(downloadChequeBankServicesBtn).click();
    }

    @Override
    public void verifyAccountSelectionInlineError() throws Exception {
        Assert.assertTrue(findElementBy(accountSelectionError).getText().contains(LocaleWeb.VoidCheque.voidChequeAccountSelectionError),
                "No Inline error for Account selection");
    }

    @Override
    public void selectAccountFromDropdown() throws Exception {
        Select accountDrp = new Select(findElementBy(accountDropdown));
        accountDrp.selectByIndex(1);
    }

    @Override
    public void verifyBackToBankServicesLink() throws Exception {
        Assert.assertTrue(findElementBy(backToBankServicesLink).isDisplayed(),
                "Back to Bank services Link is not displayed");
    }

    @Override
    public void clickBackToBankServicesLink() throws Exception {
        findElementBy(backToBankServicesLink).click();
    }

}

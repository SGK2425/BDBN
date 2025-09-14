/**
 * Overview Tab WEB methods to be defined in here. Created by Vivek Gupta - 2nd March 2021
 */
package com.quantum.steps.ui.bankServices;

import com.quantum.interfaces.BankServicesInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;
import org.testng.Assert;


public abstract class BankServicesBase extends PageObject_Base implements BankServicesInterface {

    private static By linkedAccountClickLoc = By.xpath(String.format("//app-banking-services//*[contains(text(),'%s')]/ancestor::button",LocaleWeb.BankingServices.linkYourAccountTileText));
    private static By bankingServicesBreadCrumbLoc = By.xpath(String.format("//fdc-breadcrumb//a[contains(@href, 'banking-services')]"));
    private static By linkAccountsSubTitleLoc = By.xpath(String.format("//app-banking-services//p[contains(text(),'%s')]", LocaleWeb.BankingServices.linkYourAccountTileText));
    private static By linkAccountsSubTitleDesLoc = By.xpath(String.format("//app-banking-services//p[contains(text(),'%s')]", LocaleWeb.BankingServices.linkYourAccountTileDesText));
    private static By downloadVoidChequeBtn = By.xpath(String.format("//p[contains(text(),'%s')]/ancestor::button", LocaleWeb.BankingServices.downloadVoidChequeTile));
    private static By craDirectDepositBtn = By.xpath(String.format("//p[contains(text(),'%s')]", LocaleWeb.BankingServices.craDirectDepositTile));
    private static By viewStatementsBtn = By.xpath(String.format("//p[contains(text(),'%s')]/ancestor::button", LocaleWeb.BankingServices.viewStatementTile));
    private static By changeStatementsBtn = By.xpath(String.format("//p[contains(text(),'%s')]/ancestor::button", LocaleWeb.BankingServices.changeStatementTile));
    private static By consolidateStatementsBtn = By.xpath(String.format("//p[contains(text(),'%s')]/ancestor::button", LocaleWeb.BankingServices.consolidateStatementsTile));
    private static By bankingServicesHeader = By.xpath(String.format("//app-banking-services//h1"));
    private static By orderChequesBtn = By.xpath(String.format("//p[contains(text(),'%s')]", LocaleWeb.BankingServices.orderChequesTile));
    private static By powerSwitchBtn = By.xpath(String.format("//p[contains(text(),'%s')]/ancestor::button", LocaleWeb.BankingServices.powerSwitchTile));
    private static By bankServicesLoc = By.xpath(String.format("//fdc-subheader-link//*[contains(text(),'%s')]", LocaleWeb.BankingServices.bankServicesText));
    private static By setupCraDepositTxt = By.xpath(String.format("//h1/span[text()='%s']", LocaleWeb.BankingServices.craDirectDepositText));
    private static By linkYourAccountsTxt = By.xpath(String.format("//h1[text()='%s']", LocaleWeb.BankingServices.linkYourAccountText));
    private static By powerSwitchTxt = By.xpath(String.format("//h1[text()='%s']", LocaleWeb.BankingServices.powerSwitchTxt));
    private static By downloadVoidChequeTxt = By.xpath(String.format("//h1[text()='%s']", LocaleWeb.BankingServices.downloadVoidChequeTxt));
    private static By orderChequesTxt = By.xpath(String.format("//h1[text()='%s']", LocaleWeb.BankingServices.orderChequesTxt));
    private static By viewStatementTxt = By.xpath(String.format("//h1[text()='%s']", LocaleWeb.BankingServices.viewStatementTxt));
    private static By changeStatementsTxt = By.xpath(String.format("//span[text()='%s']", LocaleWeb.BankingServices.changeStatementsTxt));
    private static By consolidateStatementsTxt = By.xpath(String.format("//h1[text()='%s']", LocaleWeb.BankingServices.consolidateStatementsTxt));
    private static By reorderChequesBtn= By.xpath(String.format("//p[contains(text(),'%s')]",LocaleWeb.BankingServices.reorderChequesTile));
    private static By reorderChequesDescTxt= By.xpath(String.format("//p[contains(text(),'%s')]",LocaleWeb.ReorderCheque.reorderChequeTileTxt));
    private static By reorderChequesTxt = By.xpath(String.format("//app-reorder-cheque-step1//span[contains(text(),'%s')]",LocaleWeb.BankingServices.reorderChequesTile));
    private static By serviceChargeInquiryBtn = By.xpath(String.format("//p[contains(text(),'%s')]",LocaleWeb.BankingServices.serviceChargeInquiryTile));
    private static By serviceChargeInquiryDescTxt = By.xpath(String.format("//p[contains(text(),'%s')]",LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryTileTxt));
    private static By serviceChargeInquiryTxt = By.xpath(String.format("//app-service-charge-inqiry-step1//span[contains(text(),'%s')]",LocaleWeb.BankingServices.serviceChargeInquiryTile));
    private static By traceAChequeBtn= By.xpath(String.format("//p[contains(text(),'%s')]",LocaleWeb.BankingServices.traceAChequeTile));
    private static By traceAChequeDescTxt= By.xpath(String.format("//p[contains(text(),'%s')]",LocaleWeb.TraceACheque.traceAChequeTileTxt));
    private static By traceAChequeTxt = By.id("trace-cheque-step-1-inline-takeover-takeover-title");
    @Override
    public void verifyLinkYourAccountsTile() throws Exception{
        String subTitleTxt = findDisplayedElementFromElementsByAndTime(linkAccountsSubTitleLoc, AutomationData.WAIT_TIME_60S).getText().trim();
        Logger.logComment("Banking Services subsection card Sub title -> " + subTitleTxt);
        Assert.assertEquals(subTitleTxt, LocaleWeb.BankingServices.linkYourAccountTileText);
        String subTitleDesTxt = findDisplayedElementFromElementsByAndTime(linkAccountsSubTitleDesLoc, AutomationData.WAIT_TIME_60S).getText().trim();
        Logger.logComment("Banking Services subsection card Sub tile description -> " + subTitleDesTxt);
    }
    @Override
    public void clickLinkYourAccountsTile() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(linkAccountsSubTitleLoc, AutomationData.WAIT_TIME_10S);
        findElementBy(linkAccountsSubTitleLoc).click();
        String subTitleDesTxt = findDisplayedElementFromElementsByAndTime(linkYourAccountsTxt, AutomationData.WAIT_TIME_60S).getText().trim();
        Assert.assertEquals(subTitleDesTxt, LocaleWeb.BankingServices.linkYourAccountText);
    }

    @Override
    public void clickChangeStatementsOption() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(changeStatementsBtn, AutomationData.WAIT_TIME_10S);
        findElementBy(changeStatementsBtn).click();
        String subTitleDesTxt = findDisplayedElementFromElementsByAndTime(changeStatementsTxt, AutomationData.WAIT_TIME_60S).getText().trim();
        Assert.assertEquals(subTitleDesTxt, LocaleWeb.BankingServices.changeStatementsTxt);
    }
    @Override
    public void clickConsolidateStatementsTile() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(consolidateStatementsBtn, AutomationData.WAIT_TIME_10S);
        findElementBy(consolidateStatementsBtn).click();
        String subTitleDesTxt = findDisplayedElementFromElementsByAndTime(consolidateStatementsTxt, AutomationData.WAIT_TIME_60S).getText().trim();
        Assert.assertEquals(subTitleDesTxt, LocaleWeb.BankingServices.consolidateStatementsTxt);
    }

    @Override
    public void clickViewStatements() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(viewStatementsBtn, AutomationData.WAIT_TIME_10S);
        findElementBy(viewStatementsBtn).click();
        String subTitleDesTxt = findDisplayedElementFromElementsByAndTime(viewStatementTxt, AutomationData.WAIT_TIME_60S).getText().trim();
        Assert.assertEquals(subTitleDesTxt, LocaleWeb.BankingServices.viewStatementTxt);
    }

    @Override
    public void clickCRADirectDeposit() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(craDirectDepositBtn, AutomationData.WAIT_TIME_10S);
        findElementBy(craDirectDepositBtn).click();
        String subTitleDesTxt = findDisplayedElementFromElementsByAndTime(setupCraDepositTxt, AutomationData.WAIT_TIME_60S).getText().trim();
        Logger.logComment("Verifying CRA Set up tile Description");
        Assert.assertEquals(subTitleDesTxt, LocaleWeb.BankingServices.craDirectDepositText);
    }

    @Override
    public void clickDownloadVoidCheque() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(downloadVoidChequeBtn, AutomationData.WAIT_TIME_10S);
        findElementBy(downloadVoidChequeBtn).click();
        String subTitleDesTxt = findDisplayedElementFromElementsByAndTime(downloadVoidChequeTxt, AutomationData.WAIT_TIME_60S).getText().trim();
        Assert.assertEquals(subTitleDesTxt, LocaleWeb.BankingServices.downloadVoidChequeTxt);
    }

    @Override
    public void clickPowerSwitch() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(powerSwitchBtn, AutomationData.WAIT_TIME_10S);
        findElementBy(powerSwitchBtn).click();
        String subTitleDesTxt = findDisplayedElementFromElementsByAndTime(powerSwitchTxt, AutomationData.WAIT_TIME_60S).getText().trim();
        Assert.assertEquals(subTitleDesTxt, LocaleWeb.BankingServices.powerSwitchTxt);
    }

    @Override
    public void clickOrderCheques() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(orderChequesBtn, AutomationData.WAIT_TIME_10S);
        findElementBy(orderChequesBtn).click();
        String subTitleDesTxt = findDisplayedElementFromElementsByAndTime(orderChequesTxt, AutomationData.WAIT_TIME_60S).getText().trim();
        Assert.assertEquals(subTitleDesTxt, LocaleWeb.BankingServices.orderChequesTxt);
    }

    @Override
    public void verifyNoLinkYourAccountsTileWithCreditCard() throws Exception{
        Logger.logAction("Verifying suppress of Link Your Accounts tile on Banking Services page");
        if(isElementExists(linkAccountsSubTitleLoc)){
            Logger.logWarning("Link Your Accounts tile is not suppress for Credit card");
            Assert.fail("Link Your Accounts tile is visible on Banking Services page when login with Credit Card");
        }
    }

    @Override
    public void navigateToLinkYourAccountPage() throws Exception {

        //Click on card tile to open link your account page
        clickElement(linkedAccountClickLoc);
        //Verify user successfully landed to link your account page
        String navigationLinkTxt = findDisplayedElementFromElementsByAndTime(bankingServicesBreadCrumbLoc, AutomationData.WAIT_TIME_60S).getText().trim();
        Logger.logComment("Banking Services lending page navigation link Text -> " + navigationLinkTxt);
        Assert.assertEquals(navigationLinkTxt, LocaleWeb.LinkYourAccounts.bankingServicesBreadCrumbText);
    }

    @Override
    public void verifyServiceChargeInquiryTile() throws Exception{
        try{
            if(isElementExistsOnScreenBy(serviceChargeInquiryBtn)){
                Logger.logComment("Verifying the content of the Service charge inquiry tile");
                accountSummary.verifyTextByLocatorAndExpectedText(serviceChargeInquiryBtn,LocaleWeb.BankingServices.serviceChargeInquiryTile);
                accountSummary.verifyTextByLocatorAndExpectedText(serviceChargeInquiryDescTxt,LocaleWeb.ServiceChargeInquiry.serviceChargeInquiryTileTxt);
            }
        }
        catch(Exception elementNotFound){
            Logger.logWarning("Service Charge Inquiry tile not displayed");
            throw elementNotFound;
        }
    }

    @Override
    public void navigateToServiceChargeInquiry() throws Exception{
        Logger.logAction("Clicking on Service charge inquiry Tile and verifying the display of Step 1 of 3");
        clickElement(serviceChargeInquiryBtn);
        String subTitleDesTxt = findDisplayedElementFromElementsByAndTime(serviceChargeInquiryTxt, AutomationData.WAIT_TIME_60S).getText().trim();
        Assert.assertEquals(subTitleDesTxt, LocaleWeb.BankingServices.serviceChargeInquiryTile,String.format("Service charge inquiry title '%s' did not match the expected title - '%s'",subTitleDesTxt,LocaleWeb.BankingServices.serviceChargeInquiryTile));
    }

    @Override
    public void verifyReorderChequesTile() throws Exception{
        try {
            if (isElementExistsOnScreenBy(reorderChequesBtn)) {
                Logger.logComment("Verifying the content of the reorder cheque tile");
                accountSummary.verifyTextByLocatorAndExpectedText(reorderChequesBtn, LocaleWeb.BankingServices.reorderChequesTile);
                accountSummary.verifyTextByLocatorAndExpectedText(reorderChequesDescTxt, LocaleWeb.ReorderCheque.reorderChequeTileTxt);
            }
        }
        catch (Exception elementNotFound) {
            Logger.logWarning("Reorder Cheque Tile not displayed");
            throw elementNotFound;
        }
    }

    @Override
    public void navigateToReorderCheques() throws Exception{
        Logger.logAction("Clicking on Reorder Cheque Tile and verifying the display of Step 1 of 3");
        clickElement(reorderChequesBtn);
        String subTitleDesTxt = findDisplayedElementFromElementsByAndTime(reorderChequesTxt, AutomationData.WAIT_TIME_60S).getText().trim();
        Assert.assertEquals(subTitleDesTxt, LocaleWeb.BankingServices.reorderChequesTile);
    }

    @Override
    public void verifyReorderChequesTileForIneligibeProfile() throws Exception{
        Logger.logAction("Verifying the Reorder cheques is not displayed on Banking Services page");
        Assert.assertFalse(isElementExistsOnScreenBy(reorderChequesBtn),"Card not eligible to display Reorder tile");
    }

    @Override
    public void verifyServiceChargeInquiryForIneligibleProfile() throws Exception{
        Logger.logAction("Verifying the display of Service charge inquiry tile");
        Assert.assertFalse(isElementExistsOnScreenBy(serviceChargeInquiryBtn),"Card not eligible to display Service charge inquiry tile");
    }

    @Override
    public void verifyTraceAChequeTile() throws Exception{
        try {
            if (isElementExistsOnScreenBy(traceAChequeBtn)) {
                Logger.logComment("Verifying the content of the Trace a cheque tile");
                accountSummary.verifyTextByLocatorAndExpectedText(traceAChequeBtn, LocaleWeb.BankingServices.traceAChequeTile);
                accountSummary.verifyTextByLocatorAndExpectedText(traceAChequeDescTxt, LocaleWeb.TraceACheque.traceAChequeTileTxt);
            }
        }
        catch (Exception elementNotFound) {
            Logger.logWarning("Trace a cheque Tile not displayed");
            throw elementNotFound;
        }
    }

    @Override
    public void verifyTraceAChequeTileForIneligibleProfile() throws Exception{
        Logger.logAction("Verifying the display of Trace a cheque tile");
        Assert.assertFalse(isElementExistsOnScreenBy(traceAChequeBtn),"Card not eligible to display Trace a cheque tile");
    }

    @Override
    public void navigateToTraceACheque() throws Exception{
        Logger.logAction("Clicking on Trace a cheque Tile and verifying the display of Step 1 of 3");
        clickElement(traceAChequeBtn);
        String subTitleDesTxt = findDisplayedElementFromElementsByAndTime(traceAChequeTxt, AutomationData.WAIT_TIME_30S).getText().trim();
        Assert.assertEquals(subTitleDesTxt, LocaleWeb.BankingServices.traceAChequeTile,String.format("Text '%s' does NOT match with expected text '%s'", subTitleDesTxt, LocaleWeb.BankingServices.traceAChequeTile));
    }
}

/**
 * For Mobile - use this class for Tab Bar navigation
 * Created by Roland Castelino: 29th June 2022
 */
package com.quantum.steps.ui.globals.freddy.subHeader;

import com.quantum.interfaces.SubHeaderInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.HeaderFooter;
import org.openqa.selenium.By;
import org.testng.Assert;

import java.util.Arrays;
import java.util.List;

public class SubHeaderMobile extends PageObject_Base implements SubHeaderInterface {

    public static By appSubHeaderXpath = By.xpath("//app-shell-tab-navigation");

    //************************** SubHeaderWeb Links *************************************************************
    public static By appSubHeaderBankServices = By.xpath(String.format("//span[text()=' %s ']", LocaleWeb.SubHeader.labelBankServices));
    public static By appSubHeaderAccounts = By.xpath(String.format("//*[contains(@class,'tab-navigation-link')]//span[text()=' %s ']", LocaleWeb.SubHeader.labelAccounts));
    public static By appSubHeaderInteracETransfer = By.xpath(String.format("//*[contains(@class, 'tab-action-sheet')]//span[contains(text(),'%s')]/em", LocaleWeb.SubHeader.labelInteracETransfers));
    public static By appSubHeaderRGMTLink = By.xpath(String.format("//*[contains(@class, 'tab-action-sheet')]//span[contains(text(),'%s')]", LocaleWeb.SubHeader.labelRGMT));
    public static By appSubHeaderBillPayments = By.xpath(String.format("//div[@role='dialog']//li//span[contains(text(), '%s')]", LocaleWeb.SubHeader.labelBillPayments));
    public static By appSubHeaderAccountTransfers = By.xpath(String.format("//*[contains(@class, 'tab-action-sheet')]//span[text() = '%s']", LocaleWeb.SubHeader.labelAccountTransfers));
    public static By appSubHeaderMoveMoney = By.xpath("//app-tab-navigation-item//button");
    public static By bankingServicesHeader = By.xpath(String.format("//*[contains(@class, 'tab-navigation-list')]//span[text()=' %s ']", LocaleWeb.SubHeader.labelBankingServices));
    public static By appSubHeaderDepositCheque = By.xpath(String.format("//*[contains(@class, 'tab-action-sheet')]//span[text() = '%s']", LocaleWeb.SubHeader.labelDepositCheque));

    HeaderFooter headerContainer = new HeaderFooter(appSubHeaderXpath);

    public static final List<String> subHeaderAvailableLinks = Arrays.asList(LocaleWeb.SubHeader.labelBankServices,
            LocaleWeb.SubHeader.labelAccounts,
            LocaleWeb.SubHeader.labelMoveMoney);

    @Override
    public void verifyUserNavigationToSubHeaderSection() throws Exception {
        clickOnBankServicesLink();
        clickOnAccountsLink();
        clickOnAccountTransfersLink();
        makeATransfer.waitForAccountTransfersToLoad();
        clickOnBillPaymentsLink();
        makeAPayment.verifyForBillPaymentTabsToLoad();
        clickOnInteracETransfersLink();
        eTransfer.waitForEMTLandingScreenToLoad();
        clickOnRGMTLink();
        rgmtLandingPage.waitForRGMTLandingScreenToLoad();
    }
    @Override
    public void clickMoveMoneyTab() throws Exception {
        clickElementBy(appSubHeaderMoveMoney, AutomationData.WAIT_TIME_20S);
        waitForElementToPresentAndDisplayed(appSubHeaderDepositCheque, AutomationData.WAIT_TIME_60S);
        isMoveMoney.set(true);
    }

    @Override
    public void clickOnWesternUnionMoneyTransferLink() throws Exception {
        throw new Exception("yet to be implemented for mobile");
    }

    @Override
    public void verifyWesternUnionMoneyTransferNotDisplayed() throws Exception {
        throw new Exception("yet to be implemented for mobile");
    }

    @Override
    public void clickOnInteracETransfersLink() throws Exception {
        Logger.logComment("Click on the E-Transfer Link from the Tab bar");
        headerContainer.clickOnElementFromHeaderFooter(appSubHeaderMoveMoney, AutomationData.WAIT_TIME_5S);
        headerContainer.clickOnElementFromHeaderFooter(appSubHeaderInteracETransfer, AutomationData.WAIT_TIME_5S);
    }

    @Override
    public void clickOnBillPaymentsLink() throws Exception {
        Logger.logComment("Click on the Bill Payments from the Tab bar");
        headerContainer.clickOnElementFromHeaderFooter(appSubHeaderMoveMoney, AutomationData.WAIT_TIME_5S);
        headerContainer.clickOnElementFromHeaderFooter(appSubHeaderBillPayments, AutomationData.WAIT_TIME_5S);
    }

    @Override
    public void clickOnAccountTransfersLink() throws Exception {
        Logger.logComment("Click on the Account Transfer Link from the Tab bar");
        headerContainer.clickOnElementFromHeaderFooter(appSubHeaderMoveMoney, AutomationData.WAIT_TIME_5S);
        headerContainer.clickOnElementFromHeaderFooter(appSubHeaderAccountTransfers, AutomationData.WAIT_TIME_5S);
    }

    @Override
    public void clickOnBankServicesLink() throws Exception {
        Logger.logComment("Click on the Bank Services Link from the Tab bar");
        clickElementBy(bankingServicesHeader, AutomationData.WAIT_TIME_30S);
        waitForElementToPresentAndDisplayed(bankingServicesHeader, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void clickOnAccountsLink() throws Exception {
        Logger.logComment("Click on the Accounts Link from the Tab bar");
        headerContainer.clickOnElementFromHeaderFooter(appSubHeaderAccounts, AutomationData.WAIT_TIME_10S);
        accountSummary.waitForAccountsSummaryScreenToLoad();
    }

    @Override
    public void clickOnRGMTLink() throws Exception {
        Logger.logComment("Click on the E-Transfer Link from the Tab bar");
        headerContainer.clickOnElementFromHeaderFooter(appSubHeaderMoveMoney, AutomationData.WAIT_TIME_10S);
        headerContainer.clickOnElementFromHeaderFooter(appSubHeaderRGMTLink, AutomationData.WAIT_TIME_10S);
    }

    @Override
    public void verifySubheaderNavigationBar() throws Exception {
        Logger.logAction("Verify Navigation Bar on Account Summary");
        Assert.assertEquals(getElementText(appSubHeaderAccounts), LocaleWeb.SubHeader.labelAccounts,"Accounts");
        Assert.assertEquals(getElementText(appSubHeaderBankServices), LocaleWeb.SubHeader.labelBankServices,"Bank services");
        Assert.assertEquals(getElementText(appSubHeaderMoveMoney), LocaleWeb.SubHeader.labelMoveMoney,"Move money");
    }
}

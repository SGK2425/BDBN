package com.quantum.steps.ui.globals.freddy.subHeader;

import com.qmetry.qaf.automation.step.QAFTestStepProvider;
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

@QAFTestStepProvider
public class SubHeaderWeb extends PageObject_Base implements SubHeaderInterface {


    public static By appSubHeaderXpath = By.xpath("//app-shell-subheader");

    //************************** SubHeaderWeb Links *************************************************************
    public static By appSubHeaderBankServices = By.xpath(String.format("//span[text()=' %s ']", LocaleWeb.SubHeader.labelBankServices));
    public static By appSubHeaderAccounts = By.xpath(String.format("//span[text()=' %s ']", LocaleWeb.SubHeader.labelAccounts));
    public static By appSubHeaderInteracETransfer = By.xpath(String.format("//*[@id='menuDropdownList']//*[contains(text(),'%s')]/em", LocaleWeb.SubHeader.labelInteracETransfer));
    public static By appSubHeaderBillPayments = By.xpath(String.format("//*[@id='menuDropdownList']//a[contains(@aria-label,'%s')]", LocaleWeb.SubHeader.labelBillPayments));
    public static By appSubHeaderAccountTransfers = By.xpath(String.format("//div[@class='link-inner-container']/span[text()='%s']", LocaleWeb.SubHeader.labelAccountTransfers));
    public static By appSubHeaderMoveMoney = By.xpath("//app-shell-subheader//fdc-menu-dropdown//button");
    public static By bankingServicesHeader = By.xpath(String.format("//app-banking-services//*[contains(text(),'%s')]", LocaleWeb.SubHeader.labelBankServices));
    public static By appSubHeaderRGMT = By.xpath(String.format("//*[@id='menuDropdownList']//a[contains(@aria-label,'%s')]", LocaleWeb.SubHeader.labelRGMT));
    public static By appSubHeaderWesternUnion = By.xpath("//fdc-menu-dropdown-item//a[@href='/banking/digital/international-remittance']");
    HeaderFooter headerContainer = new HeaderFooter(appSubHeaderXpath);

    public static final List<String> subHeaderAvailableLinks = Arrays.asList(LocaleWeb.SubHeader.labelBankServices,
            LocaleWeb.SubHeader.labelAccounts,
            LocaleWeb.SubHeader.labelMoveMoney);

    /**
     * Verify user is on SubHeaderWeb Bar.
     *
     * @throws Exception - Exception
     */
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
    public void clickOnBillPaymentsLink() throws Exception {
        Logger.logComment("Click on the Bill Payments Link from the sub Header");
        headerContainer.clickOnElementFromHeaderFooter(appSubHeaderMoveMoney, AutomationData.WAIT_TIME_5S);
        headerContainer.clickOnElementFromHeaderFooter(appSubHeaderBillPayments, AutomationData.WAIT_TIME_5S);
    }

    @Override
    public void clickMoveMoneyTab() throws Exception {
        clickElementBy(appSubHeaderMoveMoney, AutomationData.WAIT_TIME_20S);
    }
    @Override
    public void clickOnInteracETransfersLink() throws Exception {
        Logger.logComment("Click on the E-Transfer Link from the sub Header");
        headerContainer.clickOnElementFromHeaderFooter(appSubHeaderMoveMoney, AutomationData.WAIT_TIME_5S);
        headerContainer.clickOnElementFromHeaderFooter(appSubHeaderInteracETransfer, AutomationData.WAIT_TIME_5S);
    }

    @Override
    public void clickOnAccountTransfersLink() throws Exception {
        Logger.logComment("Click on the Account Transfer Link from the sub Header");
        headerContainer.clickOnElementFromHeaderFooter(appSubHeaderMoveMoney, AutomationData.WAIT_TIME_5S);
        headerContainer.clickOnElementFromHeaderFooter(appSubHeaderAccountTransfers, AutomationData.WAIT_TIME_5S);
    }

    @Override
    public void clickOnBankServicesLink() throws Exception {
        Logger.logComment("Click on the Bank Services Link from the sub Header");
        headerContainer.clickOnElementFromHeaderFooter(appSubHeaderBankServices, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(bankingServicesHeader,AutomationData.WAIT_TIME_30S);
    }

    @Override
    public void clickOnAccountsLink() throws Exception {
        Logger.logComment("Click on the Accounts Link from the sub Header");
        headerContainer.clickOnElementFromHeaderFooter(appSubHeaderAccounts, AutomationData.WAIT_TIME_60S);
        accountSummary.waitForAccountsSummaryScreenToLoad();
    }

	@Override
	public void clickOnRGMTLink() throws Exception {
		Logger.logComment("Click on the RGMT Link from the sub Header");
        headerContainer.clickOnElementFromHeaderFooter(appSubHeaderMoveMoney, AutomationData.WAIT_TIME_5S);
        headerContainer.clickOnElementFromHeaderFooter(appSubHeaderRGMT, AutomationData.WAIT_TIME_5S);		
	}

    /**
     * Click on Western Union Money Transfer link from the Move money sub header
     * @throws Exception
     */
    @Override
    public void clickOnWesternUnionMoneyTransferLink()throws Exception {
        Logger.logAction("Click on the Western Union Money Transfer Link from the subHeader");
        headerContainer.clickOnElementFromHeaderFooter(appSubHeaderMoveMoney, AutomationData.WAIT_TIME_5S);
        headerContainer.clickOnElementFromHeaderFooter(appSubHeaderWesternUnion, AutomationData.WAIT_TIME_5S);
    }

    /**
     * Verify Western Union Money Transfer link is not displayed in Move money sub header
     * @throws Exception
     */
    @Override
    public void verifyWesternUnionMoneyTransferNotDisplayed() throws Exception {
        Logger.logAction("Verify the Western Union Money Transfer option not displayed in Move Money list");
        headerContainer.clickOnElementFromHeaderFooter(appSubHeaderMoveMoney, AutomationData.WAIT_TIME_5S);
        Assert.assertFalse(isElementExistsOnScreenBy(appSubHeaderWesternUnion,AutomationData.WAIT_TIME_5S),"Western Union Money Transfer link displayed.");
    }

    @Override
    public void verifySubheaderNavigationBar() throws Exception {
        Logger.logAction("Verify Navigation Bar on Account Summary");
        Assert.assertEquals(getElementText(appSubHeaderAccounts), LocaleWeb.SubHeader.labelAccounts,"Accounts");
        Assert.assertEquals(getElementText(appSubHeaderBankServices), LocaleWeb.SubHeader.labelBankServices,"Bank services");
        Assert.assertEquals(getElementText(appSubHeaderMoveMoney), LocaleWeb.SubHeader.labelMoveMoney,"Move money");
    }
}
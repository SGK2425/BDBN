/**
 * Account Summary mobile methods to be defined in here. Created by Roland Castelino - 10th March 2020
 */
package com.quantum.steps.ui.accountSummary;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.List;

import static org.testng.Assert.*;

public class AccountSummaryMobile extends AccountSummaryBase {
    private static final By savingsGoalsBoxHeaderXpath = By.xpath(String.format("//a[normalize-space(text())='%s']", LocaleWeb.HomePage.savingGoalsTxt));
    private static final By insightBoxHeaderXpath = By.xpath("//*[@class='flex-row flow-column pb-32p ng-star-inserted']//*[@class='fdc-title1 mr-8p']");
    private static final By savingsGoalsBoxTextXpath = By.xpath("//*[@class='flex-row flow-column ng-star-inserted']/div[2]/div[1]/*[contains(@class,'summary-card__info-text')]");
    private static final By insightBoxTextXpath = By.xpath("//*[@class='fdc-subtitle2 line-height2 medium mb-16p']");
    private static final By savingsGoalsBoxDateXpath = By.xpath("//*[@class='flex-row flow-column ng-star-inserted']//*[@class='fdc-caption1']");
    private static final By insightBoxDateXpath = By.xpath("//*[@class='flex-row flow-column pb-32p ng-star-inserted']//*[@class='fdc-caption1']");
    private static final By savingsGoalsBoxDetailsXpath = By.xpath("//*[@class='flex-row flow-column ng-star-inserted']//*[@class='ng-star-inserted']");
    private static final By insightBoxDetailsXpath = By.xpath("//*[@class='flex-row flow-column pb-32p ng-star-inserted']//fdc-link");
    private static final By insightsBannerXpath = By.xpath("//*[@class='fdc-subtitle2 medium white']");
    public static final By bankServicesLink = By.xpath(".//*[@class='tab-navigation-link-icon bank-services-icon']");

    @Override
    public void verifyInsightNotificationBanner() throws Exception {

        Logger.logAction("Verify Savings Goals and Insight Headers along with fields");
        List<WebElement> notify = findElementsBy(insightsBannerXpath);
        if (notify.size() != 0) {
            String insightBanner = getElementText(insightsBannerXpath);
            assertTrue(true, insightBanner);
            Logger.logStep(String.format("insight Banner Text is : %s", insightBanner));
        } else {
            assertFalse(false, "Don't have the notification bar.");
        }
    }

    @Override
    public void verifySavingGoalsBox() throws Exception {
        scrollToElement(savingsGoalsBoxHeaderXpath);
        String savingsGoalsBoxHeader = getElementText(savingsGoalsBoxHeaderXpath);
        assertEquals(savingsGoalsBoxHeader, "Your savings goals", "Savings Goal Header doesn't match");

        String savingsGoalsBoxText = getElementText(savingsGoalsBoxTextXpath);
        assertEquals(savingsGoalsBoxText, "Good news! Your savings goal for Jamaica trip is 25% complete. Keep up the good work!", "Savings Goal Text doesn't match");

        String savingsGoalsBoxDate = getElementText(savingsGoalsBoxDateXpath);
        assertEquals(savingsGoalsBoxDate, "NOV 5", "Savings Goal Date doesn't match");

        String savingsGoalsBoxDetails = getElementText(savingsGoalsBoxDetailsXpath);
        assertEquals(savingsGoalsBoxDetails, "DETAILS", "Savings Goal Details doesn't match");
    }

    @Override
    public void verifyInsightBox() throws Exception {
        scrollToElement(insightBoxHeaderXpath);
        String insightsBoxHeader = getElementText(insightBoxHeaderXpath);
        assertEquals(insightsBoxHeader, "Savings Goal", "Insight Header doesn't match");

        String insightBoxText = getElementText(insightBoxTextXpath);
        assertEquals(insightBoxText, "Welcome to your insights! our insights offer tips to help you make decisions about your money.", "Insight Text doesn't match");

        String insightBoxDate = getElementText(insightBoxDateXpath);
        assertEquals(insightBoxDate, "NOV 5", "Insight Date doesn't match");

        String insightBoxDetails = getElementText(insightBoxDetailsXpath);
        assertEquals(insightBoxDetails, "DETAILS", "Insight Details doesn't match");
    }

    @Override
    public void isQuickLinksOnAccountSummary() throws Exception {
        // Your Quick links is not shown on Mobile. Only on Web.
        Assert.assertFalse(isElementExistsOnScreenBy(quickLinkBoxHeader));
    }

    @Override
    public void verifyInvestmentAccountOnAccountSummary() throws Exception {
        // Your Investment Account Links are not shown on Mobile. Only on Web.
        Assert.assertFalse(isElementExistsOnScreenBy(InvestInTFSALoc),"Investment Account Links are not shown on Mobile");
    }

    @Override
    public void verifyCreditCardsHeaderLabelForTotalBalance() throws Exception {
        Logger.logAction("Verify header label of Total Balance for Credit Cards on Account Summary Page");
        verifyElementText(creditCardsHeaderLabelForTotalBalance, LocaleWeb.AccountSummary.creditCardsoverarchingCategory,false, true);
    }

    @Override
    public void verifyBankAccountsHeaderLabelForTotalBalance() throws Exception {
        Logger.logAction("Verify header label of Total Balance for Bank accounts on Account Summary Page");
        verifyElementText(bankAccountsHeaderLabelForTotalBalance, LocaleWeb.AccountSummary.bankAccountsoverarchingCategory, false, true);
    }

    @Override
    public void verifyLoansAndMortgagesHeaderLabelForTotalBalance() throws Exception {
        Logger.logAction("Verify header label of Total Balance for Loans & Mortgages on Account Summary Page");
        verifyElementText(loansAndMortgagesHeaderLabelForTotalBalance, LocaleWeb.AccountSummary.loanAndMortgagesoverarchingCategory, false, true);
    }

    @Override
    public void verifyInvestmentsHeaderLabelForTotalBalance() throws Exception {
        Logger.logAction("Verify header label of Total Balance for Investments on Account Summary Page");
        verifyElementText(investmentsHeaderLabelForTotalBalance, LocaleWeb.AccountSummary.investmentsoverarchingCategory, false, true);
    }

    @Override
    public void verifyInvestmentSubCategoryDisclaimerAndBalance() throws Exception {
        Logger.logAction("No Sub Category Disclaimer and Balances for Mobile");
    }

    /**
     * Click on Account Transfer link from the Quick links section of Account Summary
     * @throws Exception
     */
    @Override
    public void clickAccountTransferOnQuickLinks() throws Exception {
        Logger.logAction("No Quick Links for Mobile hence, navigating to Account Transfers via Subheader");
        subHeader.clickOnAccountTransfersLink();
    }

    @Override
    public void clickBankingServices() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(bankServicesLink, AutomationData.WAIT_TIME_10S);
        clickElement(bankServicesLink);
    }

    @Override
    public void verifyPrintButtonAccSumm() throws Exception {
        Logger.logAction("No Print Button CTA for Mobile");
    }
}
package com.quantum.steps.ui.accountSummary;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.accountSummary.BOS_GetMyAccountSummary;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static com.quantum.locale.LocaleWeb.AccountSummary.investmentAccountDisclaimerLockedPasswordText;
import static com.quantum.locale.LocaleWeb.AccountSummary.investmentAccountDisclaimerSystemErrorText;

public class AccountSummaryWeb extends AccountSummaryBase {

    private static final By printButton = By.xpath("//fdc-print-button//fdc-link");

   @Override
    public void verifyInsightNotificationBanner() throws Exception {
        throw new Exception("Not yet implemented on Web");
    }

    @Override
    public void verifySavingGoalsBox() throws Exception {
        throw new Exception("Not yet implemented on Web");
    }

    @Override
    public void verifyInsightBox() throws Exception {
        throw new Exception("Not yet implemented on Web");
    }
    @Override
    public void isQuickLinksOnAccountSummary() throws Exception {
        WebElement elm = findElementBy(quickLinkBoxHeader);
        scrollToElement(elm);
        if (elm.getText().trim().equals(LocaleWeb.AccountSummary.quicklinksBox)) {
            Logger.logComment("Quick Link Heading is available on Account Summary page");
            Assert.assertEquals(getElementText(quickLinkAccountTransfersLoc), LocaleWeb.AccountSummary.quickLinkAccountTransfersLoc,"Account Transfer is not present");
            Assert.assertEquals(getElementText(quickLinkBillPaymentsLoc), LocaleWeb.AccountSummary.quickLinkBillPaymentsLoc,"Bill Payment is not present");
            Assert.assertEquals(getElementText(quickLinkInteracLoc), LocaleWeb.AccountSummary.quickLinkInteracLoc,"Intrac e-Transfer is not present");
            Assert.assertEquals(getElementText(quickLinkGlobalLoc), LocaleWeb.AccountSummary.quickLinkGlobalLoc,"Global Money Transfer is not present");
        } else {
            Logger.logComment(String.format("Quick Links Heading '%s' is not available or locator has been changed", elm.getText().trim()));
            Assert.fail("Quick Links Heading is not available or locator has been changed");
        }
    }

    @Override
    public void verifyCreditCardsHeaderLabelForTotalBalance() throws Exception {
        Logger.logAction("Verify header label of Total Balance for Credit Cards on Account Summary Page");
        verifyElementText(creditCardsHeaderLabelForTotalBalance, LocaleWeb.AccountSummary.headerLabelForTotalBalance, false, true);
    }
    @Override
    public void verifyBankAccountsHeaderLabelForTotalBalance() throws Exception {
        Logger.logAction("Verify header label of Total Balance for Bank accounts on Account Summary Page");
        verifyElementText(bankAccountsHeaderLabelForTotalBalance, LocaleWeb.AccountSummary.headerLabelForTotalBalance, false, true);
    }

    @Override
    public void verifyLoansAndMortgagesHeaderLabelForTotalBalance() throws Exception {
        Logger.logAction("Verify header label of Total Balance for Loans & Mortgages on Account Summary Page");
        verifyElementText(loansAndMortgagesHeaderLabelForTotalBalance, LocaleWeb.AccountSummary.headerLabelForTotalBalance, false, true);
    }

    @Override
    public void verifyInvestmentsHeaderLabelForTotalBalance() throws Exception {
        Logger.logAction("Verify header label of Total Balance for Investments on Account Summary Page");
        verifyElementText(investmentsHeaderLabelForTotalBalance, LocaleWeb.AccountSummary.headerLabelForTotalBalance, false, true);
    }
    @Override
    public void verifyInvestmentAccountOnAccountSummary() throws Exception {
            Logger.logComment("Investment Account Links are available on Account Summary page");
            Assert.assertEquals(getElementText(InvestOnlineLoc), LocaleWeb.AccountSummary.InvestOnlineTxt,"INVEST IN A TFSA did not show up");
            Assert.assertEquals(getElementText(InvestInTFSALoc), LocaleWeb.AccountSummary.InvestInTFSATxt,"INVEST IN A TFSA did not show up");
            Assert.assertEquals(getElementText(getRRSPLoc), LocaleWeb.AccountSummary.getRRSPTxt,"GET AN RRSP did not show up");
            Assert.assertEquals(getElementText(getGICLoc), LocaleWeb.AccountSummary.getGICTxt,"GET A GIC did not show up");
    }

    @Override
    public void verifyInvestmentSubCategoryDisclaimerAndBalance() throws Exception {
        Logger.logAction("Verifying Disclaimer msg as per Status code");

        // Get all Investment Sub Categories that have Warnings - Unavailable / Password Locked / Update Password
        List<String> subCategoriesWithWarningsList = BOS_GetMyAccountSummary.getAllInvestmentSubCategoriesWithWarnings();

        Assert.assertTrue(subCategoriesWithWarningsList.size() > 0, "Test Data does not meet conditions - Please check!!! No investment accounts with Warnings!!!");

        // Loop through each Sub Category
        for (String subCategoryWithWarning : subCategoriesWithWarningsList) {
            Logger.logComment(String.format("Verifying for Sub Category '%s'", subCategoryWithWarning));

            // Get Map of all information for Sub Category. E.g IL, SF, NB etc
            Map<Object, Object> subCategoryInfo = BOS_GetMyAccountSummary.getInvestmentSubCategoryInfo(subCategoryWithWarning);

            // Get all Products from that Sub Category
            List<Map<Object, Object>> allProducts = (List<Map<Object, Object>>) subCategoryInfo.get("products");

            // Lists to store products with warnings
            List<Map<Object, Object>> unavailableProducts = new ArrayList<>();
            List<Map<Object, Object>> passwordLockedProducts = new ArrayList<>();
            List<Map<Object, Object>> updatePasswordProducts = new ArrayList<>();

            // Loop through each product in that sub category
            for (Map<Object, Object> product : allProducts) {
                String statusCode = (String) product.get("statusCode");

                // Check status code of each product
                if (BOS_GetMyAccountSummary.isProductStatusCodeUnavailable(statusCode)) {
                    unavailableProducts.add(product);
                } else if (BOS_GetMyAccountSummary.isProductStatusCodePasswordLocked(statusCode)) {
                    passwordLockedProducts.add(product);
                } else if (BOS_GetMyAccountSummary.isProductStatusUpdatePassword(statusCode)) {
                    updatePasswordProducts.add(product);
                }
            }

            // flags to set if any product has status code for unavailable / password locked / update password
            boolean isAnyUnavailable = unavailableProducts.size() > 0;
            boolean isAnyPasswordLocked = passwordLockedProducts.size() > 0;
            boolean isAnyUpdatePassword = updatePasswordProducts.size() > 0;

            //NOTE: subcategory element has such has @id,'account-subcategory-container-IL' / 'account-subcategory-container-SF' etc. Ensure that Developers keep these id's
            By locatorDisclaimerMsg = new ByChained(investmentsContainerBy, By.xpath(String.format("//div[contains(@id,'account-subcategory-container-%s')]/div[3]/div//p", subCategoryWithWarning)));
            String actualDisclaimerMsgText = scrollAndFindElement(locatorDisclaimerMsg).getText();

            // Check if Long or Short disclaimer message.
            if (isAnyUnavailable & (!isAnyPasswordLocked & !isAnyUpdatePassword)) {
                Logger.logComment("Long message");
                Assert.assertEquals(investmentAccountDisclaimerSystemErrorText, actualDisclaimerMsgText, String.format("Account text do NOT match expected '%s' and actual '%s'", investmentAccountDisclaimerSystemErrorText, actualDisclaimerMsgText));
            } else {
                Logger.logComment("Short message");
                Assert.assertEquals(investmentAccountDisclaimerLockedPasswordText, actualDisclaimerMsgText, String.format("Account text do NOT match expected '%s' and actual '%s'", investmentAccountDisclaimerLockedPasswordText, actualDisclaimerMsgText));
            }

            Logger.logAction("Verifying Summary Balance investment sub category");

            // Get group total and Summary Balance for each sub category
            Map<Object, Object> allProductsGroupTotal = ((List<Map<Object, Object>>) subCategoryInfo.get("groupTotal")).get(0);
            String summaryBalance = (String) allProductsGroupTotal.get("summaryBalance");

            // Check summary balance is an $amount or 'Unavailable'
            if (summaryBalance.equals("Unavailable")) {
                Logger.logComment(String.format("Summary Balance is unavailable for sub category '%s'", subCategoryWithWarning));
            } else {
                By locatorSummaryBalance = new ByChained(investmentsContainerBy, By.xpath(String.format("//div[contains(@id,'account-subcategory-container-%s')]//*[contains(text(), '%s')]//following-sibling::*", subCategoryWithWarning, LocaleWeb.AccountSummary.headerLabelForTotalBalance)));
                String totalAmount = scrollAndFindElement(locatorSummaryBalance).getText();
                common.validateAmountByCountry(totalAmount);
            }
        }
    }

    /**
     * Click on Account Transfer link from the Quick links section of Account Summary
     * @throws Exception
     */
    @Override
    public void clickAccountTransferOnQuickLinks() throws Exception {
        Logger.logAction("Click on Account transfer link to navigate to Account Transfer page from Account summary page");
        waitForAnElementPresenceToBeLocatedBy(quickLinkAccountTransfersLoc, AutomationData.WAIT_TIME_5S);
        clickElement(quickLinkAccountTransfersLoc);
    }

    @Override
    public void verifyPrintButtonAccSumm() throws Exception {
        Assert.assertTrue(isElementExistsOnScreenBy(printButton), "Print button is not displayed");
    }
}
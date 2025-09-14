/**
 * Overview Tab WEB methods to be defined in here. Created by Vivek Gupta - 2nd March 2021
 */
package com.quantum.steps.ui.overviewPage;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.ui.globals.freddy.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static com.quantum.locale.LocaleBase.isFrench;
import static org.testng.Assert.*;

public class OverviewPageWeb extends OverviewPageBase {
    public static By creditOverviewScreenXpath = By.xpath(String.format("//app-credit-card-account-overview"));
    public static By overviewTab = By.xpath("//li[starts-with(@id,'overview-tab')]/span");
    private static final By overpaidIndicatorLocXpath = By.xpath(String.format("//app-loan-account-overview//*[contains(text(), '%s')]", LocaleWeb.AccountSummary.overpaidIndicatorLoc));
    public static By transactionPendingLinkDescription = By.xpath("//table[@class='table sortable']/tbody[1]//a");
    public static By transactionPendingDateDescription = By.xpath("(//table[@class='table sortable']/tbody[1]//a)[1]/ancestor::tr/td[1]");
    public static By transactionPendingLinkNameDescription = By.xpath("(//table[@class='table sortable']/tbody[1]//a)[1]/ancestor::tr/td[2]");
    public static By transactionPendingAmountDescription = By.xpath("((//table[@class='table sortable']/tbody[1]//a)[1]/ancestor::tr/td[3]//span)[1]");
    public static By popoverBMOPrimeRateMortgageAccCloseBtnId = By.id("mt-prime-popover-c-popover-close-btn");
    public static By transactionDetailsDateDescription = By.xpath(String.format("//div[text()='%s']/parent::div/div[2]", LocaleWeb.OverviewPage.transactionDate));
    public static By transactionDetailsLinkNameDescription = By.xpath("//div[@class='slate fdc-title1 medium']");
    public static By transactionDetailsAmountDescription = By.xpath("//div[contains(@class,'light slate fdc-heading1')]/span");

    // locators for fields in transaction row
    public static By transactionPostLinkDescription = By.xpath("//table[@class='table sortable']//a");
    public static By transactionPostDateDescription = By.xpath("(//fdc-table//tbody//span)[1]");
    public static By transactionPostLinkNameDescription = By.xpath("(//fdc-table//tbody//span)[2]");
    public static By transactionPostAmountDescription = By.xpath("(//fdc-table//tbody//span)[3]");
    public static By creditCardTransactionDetailsParentLoc = By.xpath("//app-credit-card-transaction-details");
    public static By creditCardTransactionDetailsBreadCrumbLoc = By.xpath(".//fdc-link[@slot='breadcrumb']/a");
    public static By creditCardTransactionDetailsTitleLoc = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.Table.transactionDetailsModal));
    public static By creditCardTransactionDetailsTrxDateLoc = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.Table.dateHeaderLabel));
    public static By creditCardTransactionDetailsCreditCardChargedLoc = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.Table.transactionCardInfo));
    public static By creditCardTransactionDetailsPostedDateLoc = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.Table.transactionPostedDate));
    private By pendingHeader = By.xpath(String.format("//tr//fdc-section-header//div[text()='%s']", LocaleWeb.OverviewPage.pendingHeaderTxt));
    private By pendingInfoIcon = By.xpath(String.format("//td//fdc-section-header//*[contains(@aria-label,'%s')]", LocaleWeb.OverviewPage.toolTipTxt));
    public By toolTipText = By.xpath(String.format("//td//div[text()='%s']", LocaleWeb.OverviewPage.toolTipTxt));
    private By toolTipCloseIcon = By.xpath(String.format("//tr//*[@class='close-order']//fdc-icon/span"));
    public static By isOverviewTabSelectedLoc = By.xpath(String.format("//*[@role='tab']//*[contains(text(),'%s')]", LocaleWeb.AccountDetails.overviewLabel));
    private static By popoverCurrentBalanceToolTipMortgageAccLoc = By.xpath(String.format("//*[starts-with(@id,'acc-overview-balance-popover-mortgage')]/ancestor::fdc-popover"));
    private static By popoverCurrentBalanceBodyContentToolTipMortgageAccLoc = By.xpath(String.format("//*[@class='popover-content'][starts-with(@id,'acc-overview-balance-popover-mortgage')]"));
    public static By isRewardPoint = By.xpath(String.format("//*[contains(@class, 'current-balance')]//*[contains(text(), '%s')]", LocaleWeb.AccountDetails.rewardPointLable));
    public static By isRewardPointVal = By.xpath(String.format("//*[contains(@class, 'current-balance')]//*[contains(text(), '%s')]/parent::div/div", LocaleWeb.AccountDetails.rewardPointLable));

    //Pay Now Button
    public static By payCreditCardButtonXpath = By.xpath(String.format("//app-product-details-credit-card//fdc-button//*[contains(text(),'%s')]//ancestor::button", LocaleWeb.OverviewPage.buttonPayCreditCard));

    // - ------------ credit card transaction history
    private static By currentBalanceLabelLoc = By.xpath(String.format("//*[contains(@class,'fdc-primary')][contains(text(),'%s')]", LocaleWeb.OverviewPage.headingCurrentBalance));
    private static By interestRateLabelLoc = By.xpath(String.format("//*[contains(@class, 'even')]//*[contains(text(),'%s')]", LocaleWeb.OverviewPage.headingInterestRate));
    private static By originalBalanceLabelLoc = By.xpath(String.format("//*[contains(@class, 'odd')]//*[contains(text(),'%s')]", LocaleWeb.OverviewPage.headingOriginalBalance));
    private static By nextPaymentLabelLoc = By.xpath(String.format("//*[contains(@class,'odd')]//*[contains(text(),'%s')]", LocaleWeb.OverviewPage.headingNextPayment));
    private static By printButtonMortgageAccountOverviewXpath = By.xpath("//fdc-print-button//*[contains(@class, 'printer')]");

    @Override
    public void selectCardWithTransactions() throws Exception {
        LeftRail lr = new LeftRail(GlobalsWeb.leftRail, GlobalsWeb.leftRailGroup, GlobalsWeb.leftRailItems,
                GlobalsWeb.showLessDropDown, GlobalsWeb.showMoreDropDown);
        String card = AutomationData.getDataFromExcel("actSummary", "visa");
        findElementAndClickByXpath("//span[text()='" + getLast4Characters(card) + "']/ancestor::div[@class='account-row']");
        //save clicked card
        String cardType = findElementByAndTime(accountNameHeaderLoc, AutomationData.WAIT_TIME_20S).getAttribute("innerText");
        creditCardTypeNumberModal = cardType + " " + getLast4Characters(card);
    }

    @Override
    public void validateCreditCardTransactionTable() throws Exception {
        Table table = new Table.Builder(GlobalsWeb.table)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();

        // check table header
        List<String> expectedHeader = Arrays.asList(LocaleWeb.Table.dateHeaderLabel,
                LocaleWeb.Table.descriptionHeaderLabel, LocaleWeb.Table.amountHeaderLabel);
        assertEquals(expectedHeader, table.getTableHeader(AutomationData.WAIT_TIME_30S));

        // default sorting
        table.assertDefaultSorting(LocaleWeb.Table.dateHeaderLabel, Table.WhatDataType.DATE, "class",
                Table.tableSortIndAttributeDsc, AutomationData.WAIT_TIME_20S);

        // initial sorting
        table.assertInitialSorting(LocaleWeb.Table.descriptionHeaderLabel, Table.WhatDataType.STRING, "class",
                Table.tableSortIndAttributeAsc, AutomationData.WAIT_TIME_30S);
        table.assertInitialSorting(LocaleWeb.Table.amountHeaderLabel, Table.WhatDataType.INTEGER, "class",
                Table.tableSortIndAttributeAsc, AutomationData.WAIT_TIME_30S);
        table.assertInitialSorting(LocaleWeb.Table.dateHeaderLabel, Table.WhatDataType.DATE, "class",
                Table.tableSortIndAttributeDsc, AutomationData.WAIT_TIME_30S);

        // column sorting
        table.assertColumnSorting(LocaleWeb.Table.dateHeaderLabel, Table.WhatDataType.DATE, Table.WhatTypeSort.ASCENDING,
                "class", Table.tableSortIndAttributeAsc, 20, AutomationData.WAIT_TIME_30S);
        table.assertColumnSorting(LocaleWeb.Table.descriptionHeaderLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING,
                "class", Table.tableSortIndAttributeAsc, 100, AutomationData.WAIT_TIME_20S);
        table.assertColumnSorting(LocaleWeb.Table.amountHeaderLabel, Table.WhatDataType.INTEGER, Table.WhatTypeSort.ASCENDING,
                "class", Table.tableSortIndAttributeAsc, 20, AutomationData.WAIT_TIME_20S);

        table.assertColumnSorting(LocaleWeb.Table.descriptionHeaderLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING, "class",
                Table.tableSortIndAttributeDsc, 50, AutomationData.WAIT_TIME_30S);

        table.assertColumnSorting(LocaleWeb.Table.amountHeaderLabel, Table.WhatDataType.INTEGER, Table.WhatTypeSort.DESCENDING, "class",
                Table.tableSortIndAttributeDsc, 100, AutomationData.WAIT_TIME_30S);

        table.assertColumnSorting(LocaleWeb.Table.dateHeaderLabel, Table.WhatDataType.DATE, Table.WhatTypeSort.DESCENDING, "class",
                Table.tableSortIndAttributeDsc, 50, AutomationData.WAIT_TIME_20S);
    }

    void clickAndVerifyTxnDetailsAndNavigateBackToTableList(String date, String name, String amount) throws Exception {

        waitForElementToLoadBy(transactionDetailsLinkNameDescription, false, AutomationData.WAIT_TIME_5S);

        String verifyTableDate = getElementText(transactionDetailsDateDescription);
        assertEquals(date, verifyTableDate, "Transaction details Date doesn't match");

        String verifyTableLinkName = getElementText(transactionDetailsLinkNameDescription);
        assertEquals(name, verifyTableLinkName, "Transaction details Header Name doesn't match");

        String verifyTableAmount = getElementText(transactionDetailsAmountDescription);
        assertEquals(amount, verifyTableAmount, "Transaction details Amount doesn't match");

        // Verifying the title of Transaction Details page
        WebElement elmTitle = getElementChainedByAndTime(creditCardTransactionDetailsParentLoc, creditCardTransactionDetailsTitleLoc, AutomationData.WAIT_TIME_10S);
        String actualTitle = replaceNBSP(elmTitle.getText());
        assertEquals(actualTitle, LocaleWeb.Table.transactionDetailsModal, "Transaction details title doesn't match");

        //Verifying the labels on credit card Transaction Detail page -- Transaction Date
        WebElement elmTrxDate = getElementChainedByAndTime(creditCardTransactionDetailsParentLoc, creditCardTransactionDetailsTrxDateLoc, AutomationData.WAIT_TIME_3S);
        String actualTrxDate = replaceNBSP(elmTrxDate.getText());
        assertEquals(actualTrxDate, LocaleWeb.Table.dateHeaderLabel, "Transaction details date label doesn't match");

        //Verifying the labels on credit card Transaction Detail page -- Credit card charged
        WebElement elmCreditCardCharged = getElementChainedByAndTime(creditCardTransactionDetailsParentLoc, creditCardTransactionDetailsCreditCardChargedLoc, AutomationData.WAIT_TIME_3S);
        String actualCreditCardCharged = replaceNBSP(elmCreditCardCharged.getText());
        assertEquals(actualCreditCardCharged, LocaleWeb.Table.transactionCardInfo, "Transaction details Credit card charged label doesn't match");

        //Verifying the labels posted date Transaction Detail page
        WebElement elmPostedDate = getElementChainedByAndTime(creditCardTransactionDetailsParentLoc, creditCardTransactionDetailsPostedDateLoc, AutomationData.WAIT_TIME_3S);
        String actualPostedDate = replaceNBSP(elmPostedDate.getText());
        assertEquals(actualPostedDate, LocaleWeb.Table.transactionPostedDate, "Transaction details posted date label doesn't match");

        // Verifying the breadcrumb on Transaction Details page
        WebElement elmBreadCrumb = getElementChainedByAndTime(creditCardTransactionDetailsParentLoc, creditCardTransactionDetailsBreadCrumbLoc, AutomationData.WAIT_TIME_10S);
        String actualBreadCrumbText = replaceNBSP(elmBreadCrumb.getText());
        assertEquals(actualBreadCrumbText, LocaleWeb.Table.transactionDetailsBreadCrumbTxt, "Transaction details breadcrumb text doesn't match");

        //Go back to Overview screen
        javaScriptClick(elmBreadCrumb);
        waitForElementToLoadBy(overviewTab, false, AutomationData.WAIT_TIME_60S);
        String overviewTabLabel=getElementText(overviewTab);
        assertEquals(overviewTabLabel, LocaleWeb.AccountDetails.overviewLabel, "Overview Tab Name doesn't match");

    }

    @Override
    public void clickOnTransactionHyperlink() throws Exception {
        WebElement transactionRow;
        String trxDate, trxPostedDate = null, trxAmt;
        Table table = new Table.Builder(GlobalsWeb.table)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();

        if (!findElementsBy(pendingHeader).isEmpty()) {
            findElementBy(pendingInfoIcon).click();
            String toolTip = getElementText(toolTipText);
            Logger.logComment(toolTip);
            assertEquals(toolTip, LocaleWeb.OverviewPage.toolTipTxt.toUpperCase());
            findElementBy(toolTipCloseIcon).click();
        } else {
            Logger.logWarning("Pending Header not present in table to be checked");
        }

        List<WebElement> pendingLink = findElementsBy(transactionPendingLinkDescription);
        if (pendingLink.size() > 0) {

            Logger.logStep("Pending transactions are present in table to be checked");
            String pendingTableDate=getElementText(transactionPendingDateDescription);
            String pendingTableLinkName=getElementText(transactionPendingLinkNameDescription);
            String pendingTableAmount=replaceNBSP(getElementText(transactionPendingAmountDescription).replace("-",""));

            pendingLink.get(0).click();

            OverviewPageWeb page = new OverviewPageWeb();
            page.clickAndVerifyTxnDetailsAndNavigateBackToTableList(pendingTableDate, pendingTableLinkName, pendingTableAmount);
        } else {
            Logger.logWarning("Pending transactions not present in table to be checked");
        }

        //POSTED Validation
        findElementByAndTime(transactionPostLinkDescription, AutomationData.WAIT_TIME_10S);
        List<WebElement> postedLink = findElementsBy(transactionPostLinkDescription);
        if (postedLink.size() > 0) {

            Logger.logStep("Posted transactions are present in table to be checked");
            String postTableDate = getElementText(transactionPostDateDescription);
            String postTableLinkName = getElementText(transactionPostLinkNameDescription);
            String postTableAmount = getElementText(transactionPostAmountDescription);

            postedLink.get(0).click();

            OverviewPageWeb page = new OverviewPageWeb();
            page.clickAndVerifyTxnDetailsAndNavigateBackToTableList(postTableDate, postTableLinkName, postTableAmount);

        } else {
            Logger.logWarning("POSTED transactions not present in table to be checked");
        }
    }

    @Override
    public void validateAndClickOnPayCreditCardButton() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(payCreditCardButtonXpath, AutomationData.WAIT_TIME_30S);
        WebElement payCreditCardButton = findElementBy(payCreditCardButtonXpath);
        Assert.assertTrue(payCreditCardButton.isEnabled(), String.format("'%s' button should be enabled", payCreditCardButtonXpath));
        payCreditCardButton.click();
    }

    @Override
    public void isOverviewTabSelected() throws Exception {
        WebElement elm = findElementByAndTime(isOverviewTabSelectedLoc, AutomationData.WAIT_TIME_30S);
        if (getElementText(isOverviewTabSelectedLoc).equals(LocaleWeb.AccountDetails.overviewLabel1)) {
            Logger.logComment("Overview tab is selected on Account Details page");
            elm.click();
        } else {
            Assert.fail("Overview tab is not selected or locator has been changed");
        }
    }

    @Override
    public void isRewardPoint() throws Exception {
        String elm = findElementBy(isRewardPoint).getText();
        if (elm.contains(LocaleWeb.AccountDetails.rewardPointLable)) {
            Logger.logComment("Reward Point Label on Account Details page");
        } else {
            Assert.fail("Reward Point Label is not present on Account Details page");
        }
        String rewardPointAmt = getElementText(isRewardPointVal);
        Logger.logComment("Reward Point Value on Account Details page " + rewardPointAmt);
    }

    // Lending Accounts Detail page
    @Override
    public void selectLendingAccount() throws Exception {
        String cardPartialTxt = getLast4Characters(AutomationData.getHomeownerLineOfCredit1Account());
        WebElement homeownerLineOfCredit1Account = findElementBy(By.xpath(String.format("//*[@id='accounts-container-LOANS_AND_MORTGAGES']//*[contains(text(),'%s')]", cardPartialTxt)));
        homeownerLineOfCredit1Account.click();
        //save clicked card
        String cardType = findElementByAndTime(accountNameHeaderLoc, AutomationData.WAIT_TIME_20S).getAttribute("innerText");
        String cardNumber = findElementByAndTime(accountNumberHeaderLoc, AutomationData.WAIT_TIME_30S).getAttribute("innerText");
        this.creditCardTypeNumberModal = cardType + " " + getLast4Characters(cardNumber);
    }

    @Override
    public void lendingCardOnScreen() throws Exception {
        Logger.logAction("Validating the Account Number format based on provided pattern");
        WebElement elmActNumber = findElementBy(accountNumberHeaderLoc);
        WebElement elmActName = findElementBy(accountNameHeaderLoc);
        String accountNumber = replaceNBSP(elmActNumber.getText());
        String accountName = replaceNBSP(elmActName.getText());

        // check acct name
        assertTrue(this.creditCardTypeNumberModal.contains(accountName), "Account Name is not same %s");

        // check acct number
        Boolean isAccountNameAndNumber = isPatternMatches(accountNumber, regexToVerifyAccountNameAndNumber);
        if (isAccountNameAndNumber) {
            Logger.logComment(String.format("Account Name and Number '%s' is as per Data Dictionary on Overview page", accountNumber));
        } else {
            Logger.logWarning(String.format("Account Name and Number '%s' is not as per Data Dictionary on Overview page", accountNumber));
            Assert.fail("Account Name and Number is not as per Data Dictionary on Overview page");
        }
    }

    @Override
    public void verifyAllLabelsOfBalanceBlockSectionOfLendingAccount() throws Exception {
        Logger.logAction("Verifying each Label of Balance block on Overview Tab of Lending Account Details page");
        waitForElementToLoadBy(currentBalanceLabelLoc, AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(creditLimitLabelLoc, AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(minimumPaymentLabelLoc, AutomationData.WAIT_TIME_10S);
    }

    @Override
    public void verifyMinimumPaymentAmountFormatUnderBalanceBlockOfLendingAccount() throws Exception {
        Logger.logAction("Validating the Amount format based on provided pattern under Balance Block");
        List<WebElement> ls = new ArrayList<>();
        ls.add(findElementBy(minimumPaymentAmountLoc));
        verifyAmountFormat(ls);
    }

    @Override
    public void verifyMinimumPaymentDateFormatUnderBalanceBlockOfLendingAccount() throws Exception {
        Logger.logAction("Validating the Date format based on provided pattern under Balance Block");
        List<WebElement> ls = new ArrayList<>();
        ls.add(findElementBy(minimumPaymentDateLoc));
        getListAndVerifyDateFormat(ls);
    }

    @Override
    public void verifyDateFormatUnderLastStatementPanelOfLendingAccount() throws Exception {
        Logger.logAction("Validating the Date format based on provided pattern under Last Statement");
        List<WebElement> ls = new ArrayList<>();
        ls.add(findElementBy(lastStatementAccordionPanelLastPayDateValueLoc));
        ls.add(findElementBy(lastStatementAccordionPanelDateValueLoc));
        getListAndVerifyDateFormat(ls);
    }

    @Override
    public void verifyAmountFormatUnderLastStatementPanelOfLendingAccount() throws Exception {
        Logger.logAction("Validating the Amount format based on provided pattern under Last Statement");
        List<WebElement> ls = new ArrayList<>();
        ls.add(findElementBy(lastStatementAccordionPanelBalanceValueLoc));
        ls.add(findElementBy(lastStatementAccordionPanelLastPayAmountValueLoc));
        verifyAmountFormat(ls);
    }

    @Override
    public void verifyTransactionTableLendingAccount() throws Exception {
        Logger.logAction("Verify transaction table is present on Lending Account Overview Screen");

        Table table = new Table.Builder(GlobalsWeb.table)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();

        // check table header
        List<String> expectedHeader = Arrays.asList(LocaleWeb.Table.dateHeaderLabel, LocaleWeb.Table.transactionPostedDate, LocaleWeb.Table.descriptionHeaderLabel, LocaleWeb.Table.amountHeaderLabel);
        assertEquals(expectedHeader, table.getTableHeader(AutomationData.WAIT_TIME_30S));

        // default sorting
        table.assertDefaultSorting(LocaleWeb.Table.dateHeaderLabel, Table.WhatDataType.DATE, "class",
                Table.tableSortIndAttributeDsc, AutomationData.WAIT_TIME_20S);
        table.assertDefaultSorting(LocaleWeb.Table.transactionPostedDate, Table.WhatDataType.DATE, "class",
                Table.tableSortIndAttributeDsc, AutomationData.WAIT_TIME_20S);
        // initial sorting
        table.assertInitialSorting(LocaleWeb.Table.descriptionHeaderLabel, Table.WhatDataType.STRING, "class",
                Table.tableSortIndAttributeAsc, AutomationData.WAIT_TIME_30S);
        table.assertInitialSorting(LocaleWeb.Table.amountHeaderLabel, Table.WhatDataType.INTEGER, "class",
                Table.tableSortIndAttributeAsc, AutomationData.WAIT_TIME_30S);
        table.assertInitialSorting(LocaleWeb.Table.dateHeaderLabel, Table.WhatDataType.DATE, "class",
                Table.tableSortIndAttributeDsc, AutomationData.WAIT_TIME_30S);
        table.assertInitialSorting(LocaleWeb.Table.transactionPostedDate, Table.WhatDataType.DATE, "class",
                Table.tableSortIndAttributeDsc, AutomationData.WAIT_TIME_30S);
        // column sorting
        table.assertColumnSorting(LocaleWeb.Table.dateHeaderLabel, Table.WhatDataType.DATE, Table.WhatTypeSort.ASCENDING,
                "class", Table.tableSortIndAttributeAsc, 20, AutomationData.WAIT_TIME_30S);
        table.assertColumnSorting(LocaleWeb.Table.transactionPostedDate, Table.WhatDataType.DATE, Table.WhatTypeSort.ASCENDING,
                "class", Table.tableSortIndAttributeAsc, 20, AutomationData.WAIT_TIME_30S);
        table.assertColumnSorting(LocaleWeb.Table.descriptionHeaderLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING,
                "class", Table.tableSortIndAttributeAsc, 100, AutomationData.WAIT_TIME_20S);
        table.assertColumnSorting(LocaleWeb.Table.amountHeaderLabel, Table.WhatDataType.INTEGER, Table.WhatTypeSort.ASCENDING,
                "class", Table.tableSortIndAttributeAsc, 20, AutomationData.WAIT_TIME_20S);

        table.assertColumnSorting(LocaleWeb.Table.descriptionHeaderLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING, "class",
                Table.tableSortIndAttributeDsc, 50, AutomationData.WAIT_TIME_30S);

        table.assertColumnSorting(LocaleWeb.Table.amountHeaderLabel, Table.WhatDataType.INTEGER, Table.WhatTypeSort.DESCENDING, "class",
                Table.tableSortIndAttributeDsc, 100, AutomationData.WAIT_TIME_30S);

        table.assertColumnSorting(LocaleWeb.Table.dateHeaderLabel, Table.WhatDataType.DATE, Table.WhatTypeSort.DESCENDING, "class",
                Table.tableSortIndAttributeDsc, 50, AutomationData.WAIT_TIME_20S);
        table.assertColumnSorting(LocaleWeb.Table.transactionPostedDate, Table.WhatDataType.DATE, Table.WhatTypeSort.DESCENDING, "class",
                Table.tableSortIndAttributeDsc, 50, AutomationData.WAIT_TIME_20S);
    }
    @Override
    public void verifyBalanceBlockWithoutDetails() throws Exception {
        Logger.logAction("Validating the Balance Block when no details");
        WebElement actualTextGetIn = findDisplayedElementFromElementsByAndTime(balanceBlockNoDetailsGetInTouchLoc, AutomationData.WAIT_TIME_10S);
        Assert.assertTrue(replaceNBSP(actualTextGetIn.getText().toLowerCase().replaceAll("\n", "")).contains(LocaleWeb.OverviewPage.balanceBlockNoDetailsGetInTouchText.toLowerCase()), String.format(
                "Actual Text '%s' does not contain expected Text '%s'", actualTextGetIn.getText(), LocaleWeb.OverviewPage.balanceBlockNoDetailsGetInTouchText));
    }
    @Override
    public void verifyOverPaidIndicatorInBalanceBlock() throws Exception {
        Logger.logAction("Verifying Overpaid indicator on Balance Block");
        findDisplayedElementFromElementsByAndTime(overpaidIndicatorLocXpath, AutomationData.WAIT_TIME_20S);
    }
    @Override
    public void verifyFilterButtonOverviewPage() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(filterBtn, AutomationData.WAIT_TIME_30S);
        common.scrollAndClickElement(filterBtn);
        //Verify Filter header
        waitForAnElementPresenceToBeLocatedBy(transactionFilterLoc, AutomationData.WAIT_TIME_20S);
        String filterHeaderTxt = findElementBy(transactionFilterLoc).getText().trim();
        Assert.assertEquals(filterHeaderTxt, LocaleWeb.OverviewPage.transactionFilterHeader);
        //Select year from filter
        String year = findElementBy(statementYear).getText().trim();
        transactionYear.set(year);
        common.scrollAndClickElement(statementYear);
        Logger.logComment("Statement year selected : " + transactionYear.get());
//Apply filter
        common.scrollAndClickElement(applyFilterBtn);
//Reset filter
        common.scrollAndClickElement(filterBtn);
        common.scrollAndClickElement(resetFilterBtn);
//Close filter
        common.scrollAndClickElement(closeFilterBtn);
    }
    @Override
    public void verifyAllLabelsOfBalanceBlockSectionOfMortgageAccount() throws Exception {
        Logger.logAction("Verifying each Label of Balance block on Overview Tab of Mortgage Account Details page");
        waitForElementToLoadBy(currentBalanceLabelLoc, AutomationData.WAIT_TIME_5S);
        waitForElementToLoadBy(interestRateLabelLoc, AutomationData.WAIT_TIME_5S);
        waitForElementToLoadBy(originalBalanceLabelLoc, AutomationData.WAIT_TIME_5S);
        waitForElementToLoadBy(nextPaymentLabelLoc, AutomationData.WAIT_TIME_5S);
        waitForElementToLoadBy(printButtonMortgageAccountOverviewXpath, AutomationData.WAIT_TIME_5S);
    }

    @Override
    public void verifyCurrentBalancePopOverToolTipOfMortgageAccount() throws Exception {
        Logger.logAction("Validating Current Balance Popover tooltip with all tooltip scenarios");
        Tooltip myTooltip = new Tooltip(popoverCurrentBalanceToolTipMortgageAccLoc);
        myTooltip.clickOnToolTip(AutomationData.WAIT_TIME_20S);
        String bodyText = myTooltip.getTextElementByInTooTip(popoverCurrentBalanceBodyContentToolTipMortgageAccLoc, AutomationData.WAIT_TIME_20S);
        assertTrue(bodyText.equalsIgnoreCase(LocaleWeb.OverviewPage.popoverBodyCurrentBalanceMortgageAcc), "Check body on popover no link");
        assertTrue(myTooltip.isTooltipOpen(popoverCurrentBalanceBodyContentToolTipMortgageAccLoc, AutomationData.WAIT_TIME_20S), "Check if popover no link is open");
        myTooltip.clickOnTooltipCloseBtn(popoverCurrentBalanceMortgageAccCloseBtnId, AutomationData.WAIT_TIME_20S);
        assertFalse(myTooltip.isTooltipOpen(popoverCurrentBalanceBodyContentToolTipMortgageAccLoc, AutomationData.WAIT_TIME_20S), "Check if popover no link is closed");
    }
    public static By childCurrentBalance = By.xpath(String.format("(.//*[contains(@class,'slate current-balance')])[1]"));
    public static By childOriginalBalance = By.xpath(String.format("(.//*[contains(@class,'slate secondary-info-container')])[1]"));

    @Override
    public void verifyAmountFormatUnderBalanceBlockOfMortgageAccount() throws Exception {
        Logger.logAction("Validating the Amount format based on provided pattern under Balance Block of Mortgage Accounts");
        List<WebElement> ls = new ArrayList<>();
        ls.add(getElementChainedByAndTime(overviewTabParentLoc, childCurrentBalance, AutomationData.WAIT_TIME_5S));
        ls.add(getElementChainedByAndTime(overviewTabParentLoc, childOriginalBalance, AutomationData.WAIT_TIME_5S));
        verifyAmountFormat(ls);
    }
    public static By childInterestRate = By.xpath(String.format("(.//*[contains(@class,'slate secondary-info-container')])[2]"));

    @Override
    public void verifyInterestRateFormatOfMortgageAccount() throws Exception {
        Logger.logAction("Validating the Interest rate format based on provided pattern");
        WebElement elm = getElementChainedByAndTime(overviewTabParentLoc, childInterestRate, AutomationData.WAIT_TIME_3S);
        scrollToElement(elm);
        this.interestRate = replaceNBSP(elm.getText());
        Boolean isInterestRate = isPatternMatches(this.interestRate, regexInterestRateMortgageAcc);
        if (isInterestRate) {
            Logger.logComment(String.format("Interest Rate format '%s' is as per Data Dictionary on Overview page", this.interestRate));
        } else {
            Logger.logWarning(String.format("Interest Rate format '%s' is not as per Data Dictionary on Overview page", this.interestRate));
            Assert.fail("Interest rate format is not as per Data Dictionary");
        }
    }
    public static By nextPaymentAmountLoc = By.xpath(String.format("(.//*[contains(@class,'slate secondary-info-container')])[3]"));
    public static By pandILoc = By.xpath(String.format("(.//app-mortgage-total-payment//*[contains(@class,'fdc-primary slate')])[2]"));
    @Override
    public void verifyNextPaymentAmountFormatUnderBalanceBlockOfMortgageAccount() throws Exception {
        Logger.logAction("Validating the Amount format based on provided pattern under Balance Block");
        WebElement elm = getElementChainedByAndTime(overviewTabParentLoc, nextPaymentAmountLoc, AutomationData.WAIT_TIME_3S);
        scrollToElement(elm);
        this.nextPaymentAmount = replaceNBSP(elm.getText()).replaceAll("(USD)|(US)", "");
        boolean isAmountFormat = common.isAmountFormatValid(this.nextPaymentAmount);
        if (isAmountFormat) {
            Logger.logComment(String.format("Amount Format '%s' is as per Data Dictionary on Overview page", this.nextPaymentAmount));
        } else {
            Logger.logWarning(String.format("Amount Format '%s' is not as per Data Dictionary on Overview page", this.nextPaymentAmount));
            Assert.fail("Amount format is not as per Data Dictionary");
        }
    }
    public static By nextPaymentDateLoc = By.xpath(String.format("(.//*[contains(@class,'slate secondary-info-container')])[4]"));

    @Override
    public void verifyNextPaymentDateFormatUnderBalanceBlockOfMortgageAccount() throws Exception {
        Logger.logAction("Validating the Date format based on provided pattern under Balance Block");
        List<WebElement> ls = new ArrayList<>();
        ls.add(getElementChainedByAndTime(overviewTabParentLoc, nextPaymentDateLoc, AutomationData.WAIT_TIME_3S));
        getListAndVerifyDateFormat(ls);
    }
    public static By nextPaymentDueDateLoc = By.xpath(String.format("(.//*[contains(@class,'fdc-primary')])[5]"));

    @Override
    public void verifyDueOnTextForNextPayment() throws Exception {
        Logger.logAction("Validating the Due On text present for Minimum Payment field under Balance Block");
        WebElement elm = getElementChainedByAndTime(overviewTabParentLoc, nextPaymentDueDateLoc, AutomationData.WAIT_TIME_3S);
        String actualText = replaceNBSP(elm.getText());
        assertEquals(actualText, LocaleWeb.OverviewPage.balanceBlockDueOn, "Due on text of Next payment did not match");
    }
    @Override
    public void verifyAdditionalInfoAccordion() throws Exception {
        List<String> labels = new ArrayList<>();

        String currencyPattern = null;
        if (isFrench()) {
            currencyPattern = "^(([1-9]\\d{0,2}(\\s\\d{3})*)|0)?(\\,\\d{1,2}\\s\\${1})$";
        } else {
            currencyPattern = "^\\${1}(([1-9]\\d{0,2}(,\\d{3})*)|0)?\\.\\d{1,2}$";
        }

        String fullDatePattern = null;
        if (isFrench()) {
            fullDatePattern = "^(\\d{2})\\s(.*)\\s(\\d{4})$";
        } else {
            fullDatePattern = "^(.*)\\s(\\d{2},)\\s(\\d){4}$";
        }

        String halfDatePattern = "^(.*)\\s(\\d{4})$";
        String termPattern = "^(\\d{0,2})\\s(.*)$";

        // verify accordion title
        Logger.logComment("verifying the accordion title name");
        WebElement elm = getElementChainedByAndTime(additionalInfoAccordionLocatorByID, additionalInfoAccordionButton, AutomationData.WAIT_TIME_5S);
        scrollToElement(elm);
        String actualText = replaceNBSP(elm.getText());
        assertEquals(actualText, LocaleWeb.Accordion.additionalInfo, "Accordion title is not same as expected title");


        Accordion acc = new Accordion(additionalInfoAccordionLocatorByID, additionalInfoAccordionBody, additionalInfoAccordionButton);
        Boolean isExpanded = acc.isExpanded(AutomationData.WAIT_TIME_10S);
        if (isExpanded) {
            Logger.logComment("Accordion is Expanded ?");
        } else {
            acc.clickOnAccordion(AutomationData.WAIT_TIME_10S);
        }

        //scroll to footer
        scrollToElement(scrollLocatorForOverview);

        // verify accordion labels and values
        Logger.logComment("verifying the accordion labels name");
        // Original mortgage amount
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.originalMortgageAmountLabel, AutomationData.WAIT_TIME_3S);
        // Current term
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.currentTermLabel, AutomationData.WAIT_TIME_3S);
        // Mortgage start date
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.mortgageStartDateLabel, AutomationData.WAIT_TIME_3S);
        // Renewal date
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.renewalDateLabel, AutomationData.WAIT_TIME_3S);
        // Original amortization date
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.originalAmortizationDateLabel, AutomationData.WAIT_TIME_3S);
        // Updated amortization date
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.projectedAmortizationDateLabel, AutomationData.WAIT_TIME_3S);

        List<WebElement> accValues = acc.getElementsFromAccordion(additionalInfoAccordionValues, AutomationData.WAIT_TIME_3S);
        accValues.forEach(accValue -> {
            try {
                labels.add(replaceNBSP(accValue.getAttribute("innerText")));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        // Original mortgage amount value
        assertTrue(isPatternMatches(labels.get(0), currencyPattern), "Original mortgage amount pattern doesn't match");
        // Current term value
        assertTrue(isPatternMatches(labels.get(1), termPattern), "Current term pattern doesn't match");
        // Mortgage start date value
        System.out.println(labels.get(2));
        assertTrue(isPatternMatches(labels.get(2), fullDatePattern), "Mortgage start date pattern doesn't match");
        // Renewal Date value
        assertTrue(isPatternMatches(labels.get(3), fullDatePattern), "Renewal date pattern doesn't match");
        // Original amortization Date value
        assertTrue(isPatternMatches(labels.get(4), halfDatePattern), "Original amortization date pattern doesn't match");

        // Updated amortization Date value is Not available
        Logger.logComment("verifying the accordion value for Updated amortization date");
        if (labels.get(5).equals(LocaleWeb.OverviewPage.updatedAmortizationDateNotAvailable) || labels.get(5).equals(LocaleWeb.OverviewPage.valueUnavailable) || isPatternMatches(labels.get(5), halfDatePattern)) {
            Logger.logComment("Updated amortization date value matched with one of the value in Data Dictionary");
        } else {
            Assert.fail("Updated amortization date value didn't match with Data Dictionary");
        }

        // verify updated amortization date tooltip
        Logger.logComment("verifying the tool tip for updated amortization date");
        Tooltip myTooltip = new Tooltip(popoverUpdatedAmortizationDateToolTipMortgageAccLoc);
        myTooltip.clickOnToolTip(AutomationData.WAIT_TIME_20S);
        String bodyText = myTooltip.getTextElementByInTooTip(popoverUpdatedAmortizationDateBodyContentToolTipMortgageAccLoc, AutomationData.WAIT_TIME_20S);
        assertTrue(bodyText.equalsIgnoreCase(LocaleWeb.OverviewPage.updatedAmortizationDateToolTipText), "Check body on popover no link");
        assertTrue(myTooltip.isTooltipOpen(popoverUpdatedAmortizationDateToolTipMortgageAccLoc, AutomationData.WAIT_TIME_20S), "Check if popover no link is open");
        myTooltip.clickOnTooltipCloseBtn(popoverUpdatedAmortizationDateMortgageAccCloseBtnId, AutomationData.WAIT_TIME_20S);
        assertFalse(myTooltip.isTooltipOpen(popoverUpdatedAmortizationDateBodyContentToolTipMortgageAccLoc, AutomationData.WAIT_TIME_20S), "Check if popover no link is closed");

        acc.clickOnAccordion(AutomationData.WAIT_TIME_10S);

    }
    @Override
    public void verifyAdditionalInfoAccordionWhenUpdatedAmortizationFieldIsNotAvailable() throws Exception {
        List<String> labels = new ArrayList<>();

        //scroll to footer
        waitForElementToLoadBy(scrollLocatorForOverview, false, AutomationData.WAIT_TIME_60S);
        scrollToElement(scrollLocatorForOverview);

        // verify accordion title
        Logger.logComment("verifying the accordion title name");
        WebElement elm = getElementChainedByAndTime(additionalInfoAccordionLocatorByID, additionalInfoAccordionButton, AutomationData.WAIT_TIME_5S);
        scrollToElement(elm);
        String actualText = replaceNBSP(elm.getText());
        assertEquals(actualText, LocaleWeb.Accordion.additionalInfo, "Accordion title is not same as expected title");

        Accordion acc = new Accordion(additionalInfoAccordionLocatorByID, additionalInfoAccordionBody, additionalInfoAccordionButton);
        acc.clickOnAccordion(AutomationData.WAIT_TIME_10S);
        Boolean isExpanded = acc.isExpanded(AutomationData.WAIT_TIME_10S);
        if (!isExpanded) {
            Assert.fail("Accordion is Not Expanded by default");
        }

        //scroll to footer
        scrollToElement(scrollLocatorForOverview);

        // verify accordion labels and values
        Logger.logComment("verifying the accordion labels name");
        // Original mortgage amount
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.originalMortgageAmountLabel, AutomationData.WAIT_TIME_3S);
        // Current term
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.currentTermLabel, AutomationData.WAIT_TIME_3S);
        // Mortgage start date
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.mortgageStartDateLabel, AutomationData.WAIT_TIME_3S);
        // Renewal date
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.renewalDateLabel, AutomationData.WAIT_TIME_3S);
        // Original amortization date
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.originalAmortizationDateLabel, AutomationData.WAIT_TIME_3S);
        // Updated amortization date
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.projectedAmortizationDateLabel, AutomationData.WAIT_TIME_3S);

        List<WebElement> accValues = acc.getElementsFromAccordion(additionalInfoAccordionValues, AutomationData.WAIT_TIME_3S);
        accValues.forEach(accValue -> {
            try {
                labels.add(replaceNBSP(accValue.getAttribute("innerText")));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        // Updated amortization Date value is Not available
        Logger.logComment("verifying the accordion value for Updated amortization date");
        if (labels.get(5).equals(LocaleWeb.OverviewPage.updatedAmortizationDateNotAvailable) || labels.get(5).equals(LocaleWeb.OverviewPage.valueUnavailable)) {
            Logger.logComment("Updated amortization date value matched with one of the value in Data Dictionary");
        } else {
            Assert.fail("Updated amortization date value didn't match with Data Dictionary");
        }

        // verify updated amortization date tooltip
        Logger.logComment("verifying the tool tip for updated amortization date");
        Tooltip myTooltip = new Tooltip(popoverUpdatedAmortizationDateToolTipMortgageAccLoc);
        myTooltip.clickOnToolTip(AutomationData.WAIT_TIME_20S);
        String bodyText = myTooltip.getTextElementByInTooTip(popoverUpdatedAmortizationDateBodyContentToolTipMortgageAccLoc, AutomationData.WAIT_TIME_20S);
        assertTrue(bodyText.equalsIgnoreCase(LocaleWeb.OverviewPage.updatedAmortizationDateToolTipText), "Check body on popover no link");
        assertTrue(myTooltip.isTooltipOpen(popoverUpdatedAmortizationDateToolTipMortgageAccLoc, AutomationData.WAIT_TIME_20S), "Check if popover no link is open");
        myTooltip.clickOnTooltipCloseBtn(popoverUpdatedAmortizationDateMortgageAccCloseBtnId, AutomationData.WAIT_TIME_20S);
        assertFalse(myTooltip.isTooltipOpen(popoverUpdatedAmortizationDateBodyContentToolTipMortgageAccLoc, AutomationData.WAIT_TIME_20S), "Check if popover no link is closed");

        acc.clickOnAccordion(AutomationData.WAIT_TIME_10S);
    }
    public static By popoverBMOPrimeRateToolTipMortgageAccLoc = By.xpath("//app-mortgage-interest-rates//fdc-icon-button[@type='button']");
    public static By popoverBMOPrimeRateBodyContentToolTipMortgageAccLoc = By.xpath(String.format("//*[contains(text(), '%s')]", LocaleWeb.OverviewPage.tooltipBMOPrimeRatetxt));

    @Override
    public void verifyYourInterestRateAccordionWithBMOPrimeRate() throws Exception {
        List<String> labels = new ArrayList<>();

        // verify accordion title
        Logger.logComment("verifying the accordion title name");
        WebElement elm = getElementChainedByAndTime(yourInterestRateAccordionLocatorByID, yourInterestRateAccordionButton, AutomationData.WAIT_TIME_5S);
        scrollToElement(elm);
        String actualText = replaceNBSP(elm.getText());
        String expectedText = LocaleWeb.Accordion.yourInterestRate + " " + this.interestRate;
        assertEquals(actualText, expectedText, "Accordion title is not same as expected title");

        Accordion acc = new Accordion(yourInterestRateAccordionLocatorByID, yourInterestRateAccordionBody, yourInterestRateAccordionButton);
        Boolean isExpanded = acc.isExpanded(AutomationData.WAIT_TIME_10S);
        if (isExpanded) {
            Assert.fail("Accordion is Expanded ?");
        }
        acc.clickOnAccordion(AutomationData.WAIT_TIME_10S);

        // verify accordion labels and values
        Logger.logComment("verifying the accordion labels name");
        // BMO Prime Rate
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.bmoPrimeRateLabel, AutomationData.WAIT_TIME_3S);
        // Difference from BMO Prime Rate
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.differenceFromBMOPrimeRateLabel, AutomationData.WAIT_TIME_3S);

        scrollToElement(yourInterestRateAccordionLocatorByID);

        List<WebElement> accValues = acc.getElementsFromAccordion(yourInterestRateAccordionValues, AutomationData.WAIT_TIME_5S);
        scrollToElement(accValues.get(1));

        accValues.forEach(accValue -> {
            try {
                labels.add(replaceNBSP(accValue.getAttribute("innerText")));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        // BMO Prime Rate
        Logger.logComment("verifying the accordion value for BMO Prime rate");
        isPatternMatches(labels.get(0), regexInterestRate);
        // Difference from BMO Prime Rate
        Logger.logComment("verifying the accordion value for Difference from BMO Prime rate");
        isPatternMatches(labels.get(1), regexInterestRateNegative);

        // verify BMO Prime Rate tooltip
        Logger.logComment("verifying the tool tip for BMO Prime Rate");
        Tooltip myTooltip = new Tooltip(popoverBMOPrimeRateToolTipMortgageAccLoc);
        myTooltip.clickOnToolTip(AutomationData.WAIT_TIME_20S);
        String bodyText = myTooltip.getTextElementByInTooTip(popoverBMOPrimeRateBodyContentToolTipMortgageAccLoc, AutomationData.WAIT_TIME_20S);
        assertTrue(bodyText.equalsIgnoreCase(LocaleWeb.OverviewPage.tooltipBMOPrimeRate), "Check body on popover no link");
        assertTrue(myTooltip.isTooltipOpen(popoverBMOPrimeRateToolTipMortgageAccLoc, AutomationData.WAIT_TIME_20S), "Check if popover no link is open");
        myTooltip.clickOnTooltipCloseBtn(popoverBMOPrimeRateMortgageAccCloseBtnId, AutomationData.WAIT_TIME_20S);
        assertFalse(myTooltip.isTooltipOpen(popoverBMOPrimeRateBodyContentToolTipMortgageAccLoc, AutomationData.WAIT_TIME_20S), "Check if popover no link is closed");

        acc.clickOnAccordion(AutomationData.WAIT_TIME_10S);
    }

}
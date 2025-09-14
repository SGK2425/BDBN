package com.quantum.steps.ui.overviewPage;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.ui.globals.freddy.Accordion;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.TableList;
import com.quantum.steps.ui.globals.freddy.Tooltip;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;

import static com.quantum.locale.LocaleBase.isFrench;
import static org.testng.Assert.*;
public class OverviewPageMobile extends OverviewPageBase {

    /* Locators for USD CreditCard balance and limit */
    public static By allTransactionsInUS = By.xpath("//div[@class='fdc-body1 mb-24p']");
    public static By overviewTab = By.xpath("//li[starts-with(@id,'overview-tab')]/span");
    private static final By overpaidIndicatorLocXpath = By.xpath(String.format("//*[contains(text(), '%s')]", LocaleWeb.AccountSummary.overpaidIndicatorLoc));
    public static By popoverBMOPrimeRateToolTipMortgageAccLoc = By.xpath("//*[contains(@id, 'mt-prime-popover')]//*[contains(@class, 'icon medium blue information')]");
    public static By popoverBMOPrimeRateBodyContentToolTipMortgageAccLoc = By.xpath(String.format("//*[contains(text(), '%s')]", LocaleWeb.OverviewPage.tooltipBMOPrimeRatetxt));
    // locators for filters
    public static By transactionPendingLinkDescription = By.xpath(String.format("(//div[text()='%s']/ancestor::fdc-section-header[@class='ng-star-inserted']/following::fdc-table-list)[1]//fdc-list-item", LocaleWeb.OverviewPage.pendingHeaderTxt));
    public static By transactionPendingDateDescription = By.xpath(String.format("(//div[text()='%s']/ancestor::fdc-section-header[@class='ng-star-inserted']/following::fdc-table-list)[1]//fdc-list-subheader", LocaleWeb.OverviewPage.pendingHeaderTxt));
    public static By transactionPendingLinkNameDescription = By.xpath(String.format("((//div[text()='%s']/ancestor::fdc-section-header[@class='ng-star-inserted']/following::fdc-table-list)[1]//fdc-list-item//span[@class='primary-text'])[1]", LocaleWeb.OverviewPage.pendingHeaderTxt));
    public static By transactionPendingAmountDescription = By.xpath(String.format("((//div[text()='%s']/ancestor::fdc-section-header[@class='ng-star-inserted']/following::fdc-table-list)[1]//fdc-list-item//div[contains(@class,'align-right')])[1]", LocaleWeb.OverviewPage.pendingHeaderTxt));

    public static By transactionDetailsDateDescription = By.xpath(String.format("//div[text()='%s']/parent::div/div[2]", LocaleWeb.OverviewPage.transactionDate));
    public static By transactionDetailsLinkNameDescription = By.xpath("//div[@class='slate fdc-title1 medium']");
    public static By transactionDetailsAmountDescription = By.xpath("//div[contains(@class,'light slate fdc-heading1')]/span");


    // locators for fields in transaction row
    public static By transactionPostLinkDescription = By.xpath(String.format("(//div[text()='%s']/ancestor::fdc-section-header[@class='ng-star-inserted']/following::fdc-table-list)[1]//fdc-list-item", LocaleWeb.OverviewPage.postedHeaderTxt));
    public static By transactionPostDateDescription = By.xpath(String.format("(//div[text()='%s']/ancestor::fdc-section-header[@class='ng-star-inserted']/following::fdc-table-list)[1]//fdc-list-subheader", LocaleWeb.OverviewPage.postedHeaderTxt));
    public static By transactionPostLinkNameDescription = By.xpath(String.format("((//div[text()='%s']/ancestor::fdc-section-header[@class='ng-star-inserted']/following::fdc-table-list)[1]//fdc-list-item//span[@class='primary-text'])[1]", LocaleWeb.OverviewPage.postedHeaderTxt));
    public static By transactionPostAmountDescription = By.xpath(String.format("((//div[text()='%s']/ancestor::fdc-section-header[@class='ng-star-inserted']/following::fdc-table-list)[1]//fdc-list-item//div[contains(@class,'align-right')])[1]", LocaleWeb.OverviewPage.postedHeaderTxt));
    public static By creditCardTransactionDetailsParentLoc = By.xpath("//app-credit-card-transaction-details");
    public static By creditCardTransactionDetailsBreadCrumbLoc = By.xpath(".//fdc-link[@class='breadcrumb-link']");
    public static By creditCardTransactionDetailsTitleLoc = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.Table.transactionDetailsModal));
    public static By creditCardTransactionDetailsTrxDateLoc = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.Table.dateHeaderLabel));
    public static By creditCardTransactionDetailsCreditCardChargedLoc = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.Table.transactionCardInfo));
    public static By creditCardTransactionDetailsPostedDateLoc = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.Table.transactionPostedDate));
    private By pendingHeader = By.xpath(String.format("//div/fdc-section-header//div[text()='%s']",LocaleWeb.OverviewPage.pendingHeaderTxt));
    private By pendingInfoIcon = By.xpath(String.format("//div/fdc-section-header//*[contains(@aria-label,'%s')]",LocaleWeb.OverviewPage.toolTipTxt));
    public By toolTipText = By.xpath(String.format("//div/fdc-section-header//div[text()='%s']",LocaleWeb.OverviewPage.toolTipTxt));
    private By toolTipCloseIcon =By.xpath(String.format("//div/fdc-section-header//*[@class='close-order']//fdc-icon/span"));
    public static By isOverviewTabSelectedLoc = By.xpath(String.format("//*[contains(@id,'overview-tab')]//*[contains(text(),'%s')]", LocaleWeb.AccountDetails.overviewLabel));

    public static By isRewardPoint = By.xpath(String.format("//*[contains(@class, 'detail-item-container-mobile')]//*[contains(text(), '%s')]", LocaleWeb.AccountDetails.rewardPointLable));
    public static By isRewardPointVal = By.xpath(String.format("//*[contains(@class, 'detail-item-container-mobile')]//*[contains(text(), '%s')]/parent::div//span[contains(@class,'value')]", LocaleWeb.AccountDetails.rewardPointLable));
    //Locators that are common and can be used for both SB and Retail
    private static By payCreditCardBtn =  By.xpath("(//app-credit-card-quick-links//fdc-button//button)[1]");
    public static By accountNumberHeaderMobileLoc = By.xpath("//div[contains(@class,'fdc-subtitle2 slate')]");
    public static By accountDetailsLoc = By.xpath(String.format("//*[contains(text() ,'%s')]", LocaleWeb.AccountDetails.accountDetailsTxt));
    public static By currentBalanceMobileLabelLoc = By.xpath(String.format("//*[contains(@class,'fdc-subtitle1')][contains(text(),'%s')]", LocaleWeb.OverviewPage.headingCurrentBalance));
    public static By creditLimitMobileLabelLoc = By.xpath(String.format("//*[contains(@class,'fdc-subtitle1')][contains(text(),'%s')]", LocaleWeb.OverviewPage.headingCreditLimit));
    public static By minimumPaymentMobileLabelLoc = By.xpath(String.format("//*[contains(@class,'fdc-subtitle1')][contains(text(),'%s')]", LocaleWeb.OverviewPage.headingMinimumPayment));
    public static By minimumPaymentAmountMobileLoc = By.xpath(String.format("//span[contains(text(),'%s')]/parent::div//span[contains(@class, 'value')]", LocaleWeb.OverviewPage.headingMinimumPayment));
    public static By minimumPaymentDateMobileLoc = By.xpath(String.format("//span[contains(text(),'%s')]/parent::div//span[contains(@class, 'value')]", LocaleWeb.OverviewPage.minimumPaymentDueDate));
    public static By lastStatementAccordionPanelDateValueMobileLoc = By.xpath(String.format("//span[text() = '%s']/parent::div//span[contains(@class, 'value')]", LocaleWeb.OverviewPage.lastStatementAccordionPanelDate));
    public static By lastStatementAccordionPanelLastPayDateValueMobileLoc = By.xpath(String.format("//span[contains(text(),'%s')]/parent::div//span[contains(@class, 'value')]", LocaleWeb.OverviewPage.lastStatementAccordionPanelLastPayDate));

    public static By lastStatementAccordionPanelBalanceValueMobileLoc = By.xpath(String.format("//span[contains(text(),'%s')]/parent::div//span[contains(@class, 'value')]", LocaleWeb.OverviewPage.lastStatementAccordionPanelBalance));
    public static By lastStatementAccordionPanelLastPayAmountValueMobileLoc = By.xpath(String.format("//span[contains(text(),'%s')]/parent::div//span[contains(@class, 'value')]", LocaleWeb.OverviewPage.lastStatementAccordionPanelBalance));
    public static By transactionTab = By.xpath(String.format("//*[text() ='%s']", LocaleWeb.OverviewPage.transactionTabTxt));
    private static By currentBalanceLabelLoc = By.xpath(String.format("//div[contains(@class, 'display-none')]//*[contains(text(),'%s')]", LocaleWeb.OverviewPage.headingCurrentBalance));
    private static By interestRateLabelLoc = By.xpath(String.format("//div[contains(@class, 'display-none')]//*[contains(text(),'%s')]", LocaleWeb.OverviewPage.headingInterestRate));
    private static By originalBalanceLabelLoc = By.xpath(String.format("//div[contains(@class, 'display-none')]//*[contains(text(),'%s')]", LocaleWeb.OverviewPage.headingOriginalBalance));
    private static By nextPaymentLabelLoc = By.xpath(String.format("//div[contains(@class, 'display-none')]//*[contains(text(),'%s')]", LocaleWeb.OverviewPage.headingNextPayment));
    private static By popoverCurrentBalanceToolTipMortgageAccLoc = By.xpath(String.format("(//*[starts-with(@id,'acc-overview-balance-popover-mortgage')]/ancestor::fdc-popover)[2]//span[contains(@class,'icon medium blue information')]"));
    private static By popoverCurrentBalanceBodyContentToolTipMortgageAccLoc = By.xpath(String.format("//*[starts-with(@id,'acc-overview-balance-popover-mortgage')]//*[contains(@id, 'popover-content')]"));
    public static By childCurrentBalance = By.xpath(String.format("(.//*[contains(@class,'secondary-info-container-mobile')])[1]"));
    public static By childOriginalBalance = By.xpath(String.format("(.//*[contains(@class,'secondary-info-container-mobile')])[2]"));
    public static By childInterestRate = By.xpath(String.format("(.//*[contains(@class,'secondary-info-container-mobile')])[3]"));
    public static By nextPaymentAmountLoc = By.xpath(String.format("(.//*[contains(@class,'secondary-info-container-mobile')])[4]"));
    public static By nextPaymentDateLoc = By.xpath(String.format("(.//*[contains(@class,'secondary-info-container-mobile')])[5]"));
    public static By nextPaymentDueDateLoc = By.xpath(String.format("(.//*[contains(text(),'%s')])[2]", LocaleWeb.OverviewPage.balanceBlockDueOn));
    private static By popoverUpdatedAmortizationDateToolTipMortgageAccLoc = By.xpath(String.format("//*[contains(@id,'acc-overview-projected-amortization-popover')]//fdc-icon"));
    private static By popoverUpdatedAmortizationDateBodyContentToolTipMortgageAccLoc = By.xpath(String.format("//*[contains(@id,'acc-overview-projected-amortization-popover-mortgage')]//*[contains(@id, 'popover-content')]"));

    private void clickAndVerifyTxnDetailsAndNavigateBackToTableList(String date, String name, String amount) throws Exception {

        waitForElementToLoadBy(transactionDetailsLinkNameDescription, false, AutomationData.WAIT_TIME_5S);

        String verifyTableDate = getElementText(transactionDetailsDateDescription);
        assertEquals(date, verifyTableDate.toUpperCase(), "Transaction details Date doesn't match");

        String verifyTableLinkName = getElementText(transactionDetailsLinkNameDescription);
        assertEquals(name, verifyTableLinkName, "Transaction details Header Name doesn't match");

        String verifyTableAmount = getElementText(transactionDetailsAmountDescription);
        assertEquals(amount, verifyTableAmount.trim(), "Transaction details Amount doesn't match");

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
        waitForElementToLoadBy(overviewTab, false, AutomationData.WAIT_TIME_5S);
        String overviewTabLabel = getElementText(overviewTab);
//        assertEquals(overviewTabLabel, LocaleWeb.AccountDetails.overviewLabel, "Overview Tab Name doesn't match");

    }

    @Override
    public void clickOnTransactionHyperlink() throws Exception {
        WebElement transactionRow;
        String trxDate, trxPostedDate = null, trxAmt;
        TableList table = new TableList.Builder(GlobalsWeb.table)
                .withBody(GlobalsWeb.tableBody)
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
            String pendingTableDate = getElementText(transactionPendingDateDescription);
            String pendingTableLinkName = getElementText(transactionPendingLinkNameDescription);
            String pendingTableAmount = getElementText(transactionPendingAmountDescription);
            common.scrollAndClickElement(transactionPendingLinkNameDescription);
            //pendingLink.get(0).click();
            OverviewPageMobile page = new OverviewPageMobile();
            page.clickAndVerifyTxnDetailsAndNavigateBackToTableList(pendingTableDate, pendingTableLinkName, pendingTableAmount);
        } else {
            Logger.logWarning("Pending transactions not present in table to be checked");
        }

        //POSTED Validation
        List<WebElement> postedLink = findElementsBy(transactionPostLinkDescription);
        if (postedLink.size() > 0) {

            Logger.logStep("Posted transactions are present in table to be checked");
            String postTableDate = getElementText(transactionPostDateDescription);
            String postTableLinkName = getElementText(transactionPostLinkNameDescription);
            String postTableAmount = getElementText(transactionPostAmountDescription);

            common.scrollAndClickElement(transactionPostLinkNameDescription);
            OverviewPageMobile page = new OverviewPageMobile();
            page.clickAndVerifyTxnDetailsAndNavigateBackToTableList(postTableDate, postTableLinkName, postTableAmount);

        } else {
            Logger.logWarning("POSTED transactions not present in table to be checked");
        }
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
        findElementByAndTime(isRewardPoint, AutomationData.WAIT_TIME_30S);
        if (getElementText(isRewardPoint).equals(LocaleWeb.AccountDetails.rewardPointLable)) {
            Logger.logComment("Reward Point Label on Account Details page");
        } else {
            Assert.fail("Reward Point Label is not present on Account Details page");
        }
        String rewardPointAmt = getElementText(isRewardPointVal);
        Logger.logComment("Reward Point Value on Account Details page " + rewardPointAmt);
    }

    @Override
    public void validateAndClickOnPayCreditCardButton() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(payCreditCardBtn, AutomationData.WAIT_TIME_30S);
        WebElement payCreditCardButton = findElementBy(payCreditCardBtn);
        Assert.assertTrue(payCreditCardButton.isEnabled(), String.format("'%s' button should be enabled", payCreditCardBtn));
        payCreditCardButton.click();
    }

    // Lending Accounts Detail page
    @Override
    public void selectLendingAccount() throws Exception {
        String cardPartialTxt = getLast4Characters(AutomationData.getHomeownerLineOfCredit1Account());
        WebElement homeownerLineOfCredit1Account = findElementBy(By.xpath(String.format("//*[@id='accounts-container-LOANS_AND_MORTGAGES']//*[contains(text(),'%s')]", cardPartialTxt)));
        homeownerLineOfCredit1Account.click();
        //save clicked card
        String cardType = findElementByAndTime(accountNameHeaderLoc, AutomationData.WAIT_TIME_20S).getAttribute("innerText");
        String cardNumber = findElementByAndTime(accountNumberHeaderMobileLoc, AutomationData.WAIT_TIME_30S).getAttribute("innerText");
        this.creditCardTypeNumberModal = cardType + " " + getLast4Characters(cardNumber);
    }

    @Override
    public void lendingCardOnScreen() throws Exception {
        Logger.logAction("Validating the Account Number format based on provided pattern");
        WebElement elmActNumber = findElementBy(accountNumberHeaderMobileLoc);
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
        findElementBy(accountDetailsLoc).click();
        waitForElementToLoadBy(currentBalanceMobileLabelLoc, AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(creditLimitMobileLabelLoc, AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(minimumPaymentMobileLabelLoc, AutomationData.WAIT_TIME_10S);
    }

    @Override
    public void verifyMinimumPaymentAmountFormatUnderBalanceBlockOfLendingAccount() throws Exception {
        Logger.logAction("Validating the Amount format based on provided pattern under Balance Block");
        List<WebElement> ls = new ArrayList<>();
        ls.add(findElementBy(minimumPaymentAmountMobileLoc));
        verifyAmountFormat(ls);
    }

    @Override
    public void verifyMinimumPaymentDateFormatUnderBalanceBlockOfLendingAccount() throws Exception {
        Logger.logAction("Validating the Date format based on provided pattern under Balance Block");
        List<WebElement> ls = new ArrayList<>();
        ls.add(findElementBy(minimumPaymentDateMobileLoc));
        getListAndVerifyDateFormat(ls);
    }

    @Override
    public void verifyDateFormatUnderLastStatementPanelOfLendingAccount() throws Exception {
        Logger.logAction("Validating the Date format based on provided pattern under Last Statement");
        List<WebElement> ls = new ArrayList<>();
        ls.add(findElementBy(lastStatementAccordionPanelLastPayDateValueMobileLoc));
        ls.add(findElementBy(lastStatementAccordionPanelDateValueMobileLoc));
        getListAndVerifyDateFormat(ls);
    }

    @Override
    public void verifyAmountFormatUnderLastStatementPanelOfLendingAccount() throws Exception {
        Logger.logAction("Validating the Amount format based on provided pattern under Last Statement");
        List<WebElement> ls = new ArrayList<>();
        ls.add(findElementBy(lastStatementAccordionPanelBalanceValueMobileLoc));
        ls.add(findElementBy(lastStatementAccordionPanelLastPayAmountValueMobileLoc));
        verifyAmountFormat(ls);
    }

    @Override
    public void verifyTransactionTableLendingAccount() throws Exception {
        Logger.logAction("Verify transaction table is present on Lending Account Overview Screen");
        findElementBy(transactionTab).click();
    }

    @Override
    public void verifyBalanceBlockWithoutDetails() throws Exception {
        Logger.logAction("Validating the Balance Block when no details");
        accountSummary.verifyTextByLocatorAndExpectedText(balanceBlockNoDetailsGetInTouchLoc, LocaleWeb.OverviewPage.balanceBlockNoDetailsGetInTouchText);
        accountSummary.verifyTextByLocatorAndExpectedText(balanceBlockNoDetailsLoc, LocaleWeb.OverviewPage.balanceBlockNoDetailsText);
        findElementBy(accountDetailsLoc).click();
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
        findElementBy(transactionTab).click();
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
    }

     @Override
    public void verifyCurrentBalancePopOverToolTipOfMortgageAccount() throws Exception {
        Logger.logAction("Validating Current Balance Popover tooltip with all tooltip scenarios");
        Tooltip myTooltip = new Tooltip(popoverCurrentBalanceToolTipMortgageAccLoc);
        javaScriptClick(getDriver().findElement(popoverCurrentBalanceToolTipMortgageAccLoc));
        String bodyText = getElementText(popoverCurrentBalanceBodyContentToolTipMortgageAccLoc);
        assertTrue(bodyText.equalsIgnoreCase(LocaleWeb.OverviewPage.popoverBodyCurrentBalanceMortgageAcc), "Check body on popover no link");
        assertTrue(myTooltip.isTooltipOpen(popoverCurrentBalanceBodyContentToolTipMortgageAccLoc, AutomationData.WAIT_TIME_20S), "Check if popover no link is open");
        myTooltip.clickOnTooltipCloseBtn(popoverCurrentBalanceMortgageAccCloseBtnId, AutomationData.WAIT_TIME_20S);
        assertFalse(myTooltip.isTooltipOpen(popoverCurrentBalanceBodyContentToolTipMortgageAccLoc, AutomationData.WAIT_TIME_20S), "Check if popover no link is closed");
    }

    @Override
    public void verifyAmountFormatUnderBalanceBlockOfMortgageAccount() throws Exception {
        Logger.logAction("Validating the Amount format based on provided pattern under Balance Block of Mortgage Accounts");
        List<WebElement> ls = new ArrayList<>();
        ls.add(getElementChainedByAndTime(overviewTabParentLoc, childCurrentBalance, AutomationData.WAIT_TIME_5S));
        ls.add(getElementChainedByAndTime(overviewTabParentLoc, childOriginalBalance, AutomationData.WAIT_TIME_5S));
        verifyAmountFormat(ls);
    }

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
    @Override
    public void verifyNextPaymentDateFormatUnderBalanceBlockOfMortgageAccount() throws Exception {
        Logger.logAction("Validating the Date format based on provided pattern under Balance Block");
        List<WebElement> ls = new ArrayList<>();
        ls.add(getElementChainedByAndTime(overviewTabParentLoc, nextPaymentDateLoc, AutomationData.WAIT_TIME_3S));
        getListAndVerifyDateFormat(ls);
    }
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
        scrollToElement(By.xpath("//*[text()='Projected amortization date']"));
        Tooltip myTooltip = new Tooltip(popoverUpdatedAmortizationDateToolTipMortgageAccLoc);
        javaScriptClick(getDriver().findElement(popoverUpdatedAmortizationDateToolTipMortgageAccLoc));
        String bodyText = getElementText(popoverUpdatedAmortizationDateBodyContentToolTipMortgageAccLoc);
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
            Logger.logComment("Projected amortization date value matched with one of the value in Data Dictionary");
        } else {
            Boolean b = findElementBy(By.xpath("(//app-mortgage-additional-details//div//span[@class=\"fdc-primary slate light right-side-value\"])[2]")).isDisplayed();
            String projectedDate = getElementText(By.xpath("(//app-mortgage-additional-details//div//span[@class=\"fdc-primary slate light right-side-value\"])[2]"));
            Logger.logComment("Projected amortization date value is present" + projectedDate);
            Assert.assertTrue(b,"Projected amortization date value is present" + projectedDate);
        }

        // verify updated amortization date tooltip
        Logger.logComment("verifying the tool tip for updated amortization date");
        Tooltip myTooltip = new Tooltip(popoverUpdatedAmortizationDateToolTipMortgageAccLoc);
        scrollToElement(popoverUpdatedAmortizationDateToolTipMortgageAccLoc);
        myTooltip.clickOnToolTip(AutomationData.WAIT_TIME_20S);
        String bodyText = myTooltip.getTextElementByInTooTip(popoverUpdatedAmortizationDateBodyContentToolTipMortgageAccLoc, AutomationData.WAIT_TIME_20S);
        assertTrue(bodyText.equalsIgnoreCase(LocaleWeb.OverviewPage.updatedAmortizationDateToolTipText), "Check body on popover no link");
        assertTrue(myTooltip.isTooltipOpen(popoverUpdatedAmortizationDateToolTipMortgageAccLoc, AutomationData.WAIT_TIME_20S), "Check if popover no link is open");
        myTooltip.clickOnTooltipCloseBtn(popoverUpdatedAmortizationDateMortgageAccCloseBtnId, AutomationData.WAIT_TIME_20S);
        assertFalse(myTooltip.isTooltipOpen(popoverUpdatedAmortizationDateBodyContentToolTipMortgageAccLoc, AutomationData.WAIT_TIME_20S), "Check if popover no link is closed");
        acc.clickOnAccordion(AutomationData.WAIT_TIME_10S);
    }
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
    }
}

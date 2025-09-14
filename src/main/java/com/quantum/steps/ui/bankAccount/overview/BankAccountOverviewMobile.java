package com.quantum.steps.ui.bankAccount.overview;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.ui.globals.freddy.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.List;

import static org.testng.Assert.*;

public class BankAccountOverviewMobile extends BankAccountOverviewBase {
    public static By transactionTab = By.xpath(String.format("//*[text() ='%s']",LocaleWeb.OverviewPage.transactionTabTxt));
    private static final By accountDetailsTabXpath = By.xpath(String.format("//fdc-table-tab//*[contains(text(), '%s')]", LocaleWeb.AccountDetails.accountDetailsLabel));
    public static By transactionTableXpath = By.xpath("//fdc-table-list");
    public static By transactionDetailsDate = By.xpath("(//fdc-table-list//fdc-list-subheader)[3]");
    private static final By popoverMoneyAvailableToolTipLoc = By.xpath(String.format("(//fdc-popover[contains(@id,'bank-account-account-balance-popover')]//*[contains(@aria-label, '%s')])[2]",LocaleWeb.OverviewPage.popoverToolTipAriaTxt));
    private static final By accountInfoPlanLeadAccountValue = By.xpath(String.format("//*[contains(text(), '%s')]/parent::div/parent::div/child::div[2]",LocaleWeb.OverviewPage.accountInfoAccPlanLeadAccountLabel));
    private By firstTransactionHeaderXpath = By.xpath("((//fdc-table)[2]//fdc-list-item//div[contains(@class,'primary-container')]/span)[1]");
    private By firstTransactionAmount1Xpath = By.xpath("((//fdc-table)[2]/parent::div//fdc-list-item//div[contains(@class,'align-right')]/span)[1]");
    private By firstTransactionAmount2Xpath = By.xpath("((//fdc-table)[2]/parent::div//fdc-list-item//div[contains(@class,'align-right')]/span)[2]");
    private By transactionHeaderDetailsPageXpath = By.xpath("//fdc-details-page//*[contains(@class, 'fdc-title1')]");
    private By transactionAmountDetailsPageXpath = By.xpath("//fdc-details-page//*[contains(@class, 'fdc-heading1')]//span");
    private By transactionDateDetailsPageXpath = By.xpath("(//fdc-details-page//*[contains(@class, 'display-sm-block')]//div)[1]");
    private By transactionTypeMsgXpath  = By.xpath("(//fdc-details-page//*[contains(@class, 'display-sm-block')]//div)[2]");
    private By chequeDetailsMsg  = By.xpath("(//app-cheque-details//div[starts-with(@class,'fdc-row')])[2]");
    private By blueForwardIconXpath  = By.xpath("(//fdc-table//fdc-list-item//span[contains(@class,'right blue')])[1]");
    private static By accountInfoAccountNumberValue = By.xpath(String.format("//*[contains(text(), '%s')]/parent::div/parent::div/child::div[2]",LocaleWeb.OverviewPage.accountInfoAccAccountNumberLabel));
    private static String regexToVerifyAccountNumberValue = "^(\\d{4}-\\d{3})$";
    @Override
    public void verifyMoneyAvailablePopOverToolTip() throws Exception {
        Logger.logAction("Validating Money Available Popover tooltip with all tooltip scenarios");
        clickElement(accountDetailsTabXpath);
        Tooltip myTooltip = new Tooltip(popoverMoneyAvailableToolTipLoc);
        myTooltip.clickOnToolTip(AutomationData.WAIT_TIME_20S);
        String bodyText = myTooltip.getTextElementByInTooTip(popoverMoneyAvailableBodyContentToolTipLoc, AutomationData.WAIT_TIME_20S);
        assertTrue(bodyText.equalsIgnoreCase(LocaleWeb.OverviewPage.popoverBodyMoneyAvailable), "Check body on popover no link");
        assertTrue(myTooltip.isTooltipOpen(popoverMoneyAvailableBodyContentToolTipLoc, AutomationData.WAIT_TIME_20S), "Check if popover link body text is open");
        myTooltip.clickOnTooltipCloseBtn(popoverMoneyAvailableCloseBtnId, AutomationData.WAIT_TIME_20S);
        assertFalse(myTooltip.isTooltipOpen(popoverMoneyAvailableBodyContentToolTipLoc, AutomationData.WAIT_TIME_20S), "Check if popover link body text is closed");
    }

    @Override
    public void verifyAccountNameAndNumberFormat() throws Exception {
        Logger.logAction("Validating the Account Number format based on provided pattern");
        WebElement elm = findDisplayedElementFromElementsByAndTime(accountNameAndNumberHeaderLoc, AutomationData.WAIT_TIME_10S);
        String accountNameAndNumber = replaceNBSP(elm.getText());
        Boolean isAccountNameAndNumber = isPatternMatches(accountNameAndNumber, regexToVerifyAccountNameAndNumber);
        if (isAccountNameAndNumber) {
            Logger.logComment(String.format("Account Name and Number '%s' is as per Data Dictionary on Overview page", accountNameAndNumber));
        } else {
            Logger.logWarning(String.format("Account Name and Number '%s' is not as per Data Dictionary on Overview page", accountNameAndNumber));
            Assert.fail("Account Name and Number is not as per Data Dictionary on Overview page");
        }
    }

    @Override
    public void checkAccountInfoAccordionCollapsed() throws Exception {
        clickElement(accountDetailsTabXpath);
        try {
            WebElement elm = findElementBy(accountInfoAccCollapsedViewLoc);
            scrollToElement(elm);
            if (elm.isDisplayed()) {
                Logger.logComment("Account Info Accordion is Collapsed");
            }
        } catch (Exception elementNotFound) {
            Logger.logWarning("Element not found");
            throw new Exception("Element  not found");
        }
    }

    @Override
    public void validateBankAccountWithAllTransactionsInUSIsDisplayed() throws Exception {
        findElementBy(transactionTab).click();
        WebElement allTrx = findElementByAndTime(allTransactionsInUS, AutomationData.WAIT_TIME_20S);
        scrollToElement(allTransactionsInUS);
        assertTrue(allTrx.getAttribute("innerText").contains(LocaleWeb.AccountSummary.bankAccountCurrency),
                "check if " + LocaleWeb.AccountSummary.bankAccountCurrency + " is present ");
    }
    @Override
    public void verifyPlanLeadAccountValue() throws Exception {
        verifyValueByExpectedLocatorAndRegex(accountInfoPlanLeadAccountValue, regexToVerifyPlanLeadAccountValue);
    }
    @Override
    public void validateBankAccountsTransactionTable() throws Exception {
        clickElement(transactionTab);
        List<WebElement> tablesize = findElementsBy(transactionTableXpath);
        if (tablesize.size() > 0){
            String verifyTableDate = getElementText(transactionDetailsDate);
            assertTrue(isPatternMatchesForDate(verifyTableDate.toUpperCase()), "Transaction details Date doesn't match");
        }else {
            Logger.logComment("Transaction Table is not present");
        }
    }
    @Override
    public void clickOnBankAccountTransactionHyperlink() throws Exception {
        clickElement(transactionTab);

        String actualfirstTransactionHeader = findElementBy(firstTransactionHeaderXpath).getText();
        String actualfirstTransactionAmount1 = findElementBy(firstTransactionAmount1Xpath).getText();
        String actualfirstTransactionDate = findElementBy(transactionDetailsDate).getText();
        clickElementBy(blueForwardIconXpath,AutomationData.WAIT_TIME_3S);
        String expectedtransactionHeaderDetailsPage = findElementBy(transactionHeaderDetailsPageXpath).getText();
        String expectedtransactionAmountDetailsPage = findElementBy(transactionAmountDetailsPageXpath).getText();
        String expectedtransactionDateDetailsPage = findElementBy(transactionDateDetailsPageXpath).getText();

    // Transaction Description value
        Assert.assertEquals(actualfirstTransactionHeader,expectedtransactionHeaderDetailsPage,"Expected Headers is not same as Actual header.");

    // Transaction Amount value
        Assert.assertEquals(actualfirstTransactionAmount1,expectedtransactionAmountDetailsPage,"Expected Amount is not same as Actual amount.");

    // Transaction Date label and value
        Assert.assertEquals(actualfirstTransactionDate,expectedtransactionDateDetailsPage.toUpperCase(),"Expected Date is not same as Actual date.");

    // Verifying the breadcrumb on Transaction Details page
        WebElement elmBreadCrumb = getElementChainedByAndTime(transactionDetailsParentLoc, transactionDetailsBreadCrumbLoc, AutomationData.WAIT_TIME_10S);
        String actualBreadCrumbText = replaceNBSP(elmBreadCrumb.getText());
        assertEquals(actualBreadCrumbText, LocaleWeb.Table.transactionDetailsBreadCrumbTxt, "Transaction details breadcrumb text doesn't match");
        try{
            String transactionTypeMsg = getElementText(transactionTypeMsgXpath);
            if(!transactionTypeMsg.isEmpty()){
                Logger.logComment("Transaction Type " + transactionTypeMsg);
            }
        }catch (Exception e){
            Logger.logComment("Transaction Type is not available");
            String chequeDetails = getElementText(chequeDetailsMsg);
            if(!chequeDetails.isEmpty()){
                Logger.logComment("Cheque Details " + chequeDetails);
            }
        }

        //Go back to Overview screen
        javaScriptClick(elmBreadCrumb);
    }
    @Override
    public void verifyAccountNumberValue() throws Exception {
        verifyValueByExpectedLocatorAndRegex(accountInfoAccountNumberValue, regexToVerifyAccountNumberValue);
    }
}

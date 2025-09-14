package com.quantum.steps.ui.bankAccount.overview.transactionsDetail;

import com.quantum.interfaces.TransactionsDetailInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.Filter;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Modal;
import com.quantum.steps.ui.globals.freddy.Table;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import static org.testng.Assert.assertEquals;

public abstract class TransactionsDetailBase extends PageObject_Base implements TransactionsDetailInterface {

    private static By bankAccountTransactionTable = By.xpath("//app-bank-account-transactions//fdc-table");

    // locators for fields in transaction row
    private static By transactionLinkDescription = By.xpath(".//fdc-link");
    private static By transactionDetailsParentLoc = By.xpath(String.format("//app-bank-account-transaction-details"));
    private static By transactionDetailsBreadCrumbLoc = By.xpath(String.format(".//fdc-breadcrumb//fdc-link"));

    //*************************** FILTERS ***************************
    private static By filterModal = By.xpath("//div[contains(@class,'side-sheet-modal-wrapper')]");
    private static By filter = By.xpath("//fdc-filter");

    //*************************** Order Cheque Image Trx Detail ***************************
    private static By orderChequeTransactionDetailTitleLoc = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.BankAccountTransactionDetail.chequeImageOrderTitleTxt));
    private static By orderChequeButtonLoc = By.xpath(".//app-cheque-details//fdc-button//button");
    private static By orderChequeImageContentLoc = By.xpath("//app-bank-account-transaction-details");

    private static By backBtn = By.xpath("//fdc-link[@icon='arrow-left']");

    private static By printBtn = By.xpath("//fdc-link[@icon='printer']");

    private static By merchantName = By.cssSelector("[class='slate fdc-title1 medium']");

    private static By transactionAmount = By.cssSelector("[class='bmo-positive ng-star-inserted']");

    @Override
    public void applyFilterForOrderChequeImage() throws Exception {
        Table t = new Table.Builder(GlobalsWeb.table)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();

        Modal modal = new Modal(filterModal);
        String accountWithTrx = AutomationData.getChequingAccount();
        Filter f = new Filter(accountWithTrx, filter, modal, AutomationData.WAIT_TIME_10S);
        //Applying custom filter with search 'keyword' and 'To', 'From' dates
        Logger.logComment("Starting with custom filter for Bank Accounts transactions with Cheque");
        f.baFilterSearchForCheque(AutomationData.getChequeNumber());
    }

    @Override
    public void clickOnBankAccountTransactionHyperlink() throws Exception {
        //Open transaction details
        Logger.logComment("Opening up the Transaction Detail page");
        WebElement transactionRow = null;
        Table table = new Table.Builder(bankAccountTransactionTable)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        transactionRow = table.getTableRowType("");
        if (transactionRow != null) {
            WebElement txtLink = transactionRow.findElement(transactionLinkDescription);
            txtLink.click();
        } else {
            Logger.logWarning("Transactions not present in table");
        }
    }

    @Override
    public void verifyBankAccountTransactionDetailPage() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(orderChequeTransactionDetailTitleLoc, AutomationData.WAIT_TIME_10S);

        Logger.logAction("Verifying the content of Order Cheque Image transaction detail page");
        Modal modal = new Modal(orderChequeImageContentLoc);
        String modalContent = modal.getContent();

        // Verifying the title of Transaction Details page
        Logger.logComment(String.format("Verifying the title of Order Cheque Image trx detail --> '%s'", LocaleWeb.BankAccountTransactionDetail.chequeImageOrderTitleTxt));
        WebElement elmTitle = getElementChainedByAndTime(transactionDetailsParentLoc, orderChequeTransactionDetailTitleLoc, AutomationData.WAIT_TIME_10S);
        String actualTitle = replaceNBSP(elmTitle.getText());
        assertEquals(actualTitle, LocaleWeb.BankAccountTransactionDetail.chequeImageOrderTitleTxt, "Transaction details title doesn't match");

        // Verifying the breadcrumb on Transaction Details page
        Logger.logComment(String.format("Verifying breadcrumb on Bank Account transaction details page '%s'",LocaleWeb.Table.transactionDetailsBreadCrumbTxt));
        WebElement elmBreadCrumb = getElementChainedByAndTime(transactionDetailsParentLoc, transactionDetailsBreadCrumbLoc, AutomationData.WAIT_TIME_10S);
        String actualBreadCrumbText = replaceNBSP(elmBreadCrumb.getText());
        assertEquals(actualBreadCrumbText, LocaleWeb.Table.transactionDetailsBreadCrumbTxt, "Transaction details breadcrumb text doesn't match");

        //Verify content on Order Cheque Image trx detail page
        Logger.logComment(String.format("Verifying Processing date label '%s'", LocaleWeb.BankAccountTransactionDetail.chequeImageOrderProcessingDateTxt));
        modal.getElementByInnerText(LocaleWeb.BankAccountTransactionDetail.chequeImageOrderProcessingDateTxt,false);

        Logger.logComment(String.format("Verifying Subtitle label '%s'", LocaleWeb.BankAccountTransactionDetail.chequeImageOrderSubTitleTxt));
        modal.getElementByInnerText(LocaleWeb.BankAccountTransactionDetail.chequeImageOrderSubTitleTxt,false);

        Logger.logComment(String.format("Verifying Description Heading copy text '%s'", LocaleWeb.BankAccountTransactionDetail.chequeImageOrderDesHeadingTxt));
        modal.getElementByInnerText(LocaleWeb.BankAccountTransactionDetail.chequeImageOrderDesHeadingTxt,false);

        Logger.logComment(String.format("Verifying Description Body copy text '%s'", LocaleWeb.BankAccountTransactionDetail.chequeImageOrderDesBodyTxt));
        verifyContentContainsExpectedTextWithSpacesRemoved(modalContent.toLowerCase(),LocaleWeb.BankAccountTransactionDetail.chequeImageOrderDesBodyTxt.toLowerCase());

        Logger.logComment(String.format("Verifying HeadsUp label '%s'", LocaleWeb.BankAccountTransactionDetail.chequeImageOrderHeadsUpTxt));
        modal.getElementByInnerText(LocaleWeb.BankAccountTransactionDetail.chequeImageOrderHeadsUpTxt,false);

        Logger.logComment(String.format("Verifying HeadsUp Body Description '%s'", LocaleWeb.BankAccountTransactionDetail.chequeImageOrderHeadUpBodyTxt));
        modal.getElementByInnerText(LocaleWeb.BankAccountTransactionDetail.chequeImageOrderHeadUpBodyTxt,false);

        //Order Cheque Image -  Click "Order Cheque" primary button
        WebElement elmPrimaryButton = getElementChainedByAndTime(transactionDetailsParentLoc, orderChequeButtonLoc, AutomationData.WAIT_TIME_10S);
        javaScriptClick(elmPrimaryButton);

        Logger.logComment(String.format("Verifying Cheque Image Order Success message '%s'", LocaleWeb.BankAccountTransactionDetail.chequeImageOrderSuccessHeaderTxt));
        modal.getElementByInnerText(LocaleWeb.BankAccountTransactionDetail.chequeImageOrderSuccessHeaderTxt,false);

        Logger.logComment(String.format("Verifying Cheque Image Order Success message body '%s'", LocaleWeb.BankAccountTransactionDetail.chequeImageOrderSuccessBodyTxt));
        modal.getElementByInnerText(LocaleWeb.BankAccountTransactionDetail.chequeImageOrderSuccessBodyTxt,false);

        Logger.logComment(String.format("Verifying Reference number label '%s'", LocaleWeb.BankAccountTransactionDetail.chequeImageOrderRefNumberTxt));
        modal.getElementByInnerText(LocaleWeb.BankAccountTransactionDetail.chequeImageOrderRefNumberTxt,false);

        //Go back to Overview screen
        javaScriptClick(elmBreadCrumb);
    }

    @Override
    public void verifyContentOFETDPage() throws Exception {
        waitForElementToLoad(findElementBy(merchantName), true, AutomationData.WAIT_TIME_10S);
        Logger.logComment("Verifying Contents of ETD page");
        Assert.assertTrue(findElementBy(merchantName).isDisplayed(), "Merchant Name not seen");
        Assert.assertTrue(findElementBy(transactionAmount).isDisplayed(), "Transaction Amount not seen");
        Assert.assertTrue(findElementBy(printBtn).isDisplayed(), "Print btn not seen");
        common.verifyTextByContainText(LocaleWeb.CreditCardTransactionDetailsModal.transactionDate);
        common.verifyTextByContainText(LocaleWeb.CreditCardTransactionDetailsModal.postedDateLabel);
        common.verifyTextByContainText(LocaleWeb.CreditCardTransactionDetailsModal.addressLabel);
        common.verifyTextByContainText(LocaleWeb.CreditCardTransactionDetailsModal.phoneNumberLabel);
        common.verifyTextByContainText(LocaleWeb.CreditCardTransactionDetailsModal.mapLabel);
    }

    @Override
    public void clickOnBackArrowBtn() throws Exception {
        Logger.logAction("Clicking the back btn from ETD page");
        findElementBy(backBtn).click();
    }
}
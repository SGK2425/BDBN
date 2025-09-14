package com.quantum.steps.ui.emt.history.moneyYouReceived;

import com.quantum.interfaces.MoneyYouReceivedInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Table;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public abstract class MoneyYouReceivedBase extends PageObject_Base implements MoneyYouReceivedInterface {

    public static By moneyYouReceivedTabXpath = By.xpath("//app-emt-history//li[contains(@id,'tab-1')]");
    public static final By moneyYouReceivedTableXpath = By.xpath("//app-emt-history-receive//table[contains(@id,'fdc-table')]");
    public static final By moneyYouReceivedTableRowXpath = By.xpath("//app-emt-history-receive//table[contains(@id,'fdc-table')]/tbody/tr");
    public static final By moneyYouReceivedPaginationSectionXpath = By.xpath("//app-emt-history-receive//fdc-pagination");
    private static final By dateHeadingColumnXpath = By.xpath(String.format("//app-emt-history-receive//table//th//span[contains(text(),'%s')]", LocaleWeb.ETransfer.dateLabel));
    private static final By uiTransactionStatus = By.xpath("//tbody//td[4]//span[contains(@class, 'primary-text')]");
    private static final By detailsPageContentXpath = By.xpath("./div");
    private static final By moneyYouReceivedDetailsPageXpath = By.xpath("//app-received-money-details-page//fdc-details-page");
    private static final By detailsPageTitleXpath = By.xpath(".//h1[contains(@class,'fdc-heading1')]");
    private static final By printIconXpath = By.xpath(".//*[@icon='printer']");
    private static final By breadCrumbETransferHistoryXpath = By.xpath(String.format("//fdc-breadcrumb//span[text()='%s']//ancestor::a", LocaleWeb.EMTHistory.categoriesTitle));

    @Override
    public void clickOnMoneyYouReceivedTab() throws Exception {
        waitForElementToPresentAndDisplayed(moneyYouReceivedTabXpath, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(moneyYouReceivedTabXpath);
    }

    @Override
    public void verifyColumnsMoneyYouReceivedTable() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(dateHeadingColumnXpath, AutomationData.WAIT_TIME_60S);
        Table t = new Table.Builder(moneyYouReceivedTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        ArrayList<String> columnsList = new ArrayList<>(Collections.emptyList());
        columnsList.add(LocaleWeb.ETransfer.dateLabel);
        columnsList.add(LocaleWeb.ETransfer.contactLabel);
        columnsList.add(LocaleWeb.ETransfer.amountLabel);
        columnsList.add(LocaleWeb.ETransfer.statusLabel);
        for (String column : columnsList) {
            int colIndex = t.getColumnIndexFromHeader(column);
            Logger.logComment(String.format("Verifying '%s' column presence", column));
            Assert.assertTrue(colIndex >= 0, String.format("'%s' column expected in the Money You Sent Table not found", column));
        }
    }

    @Override
    public void verifyDefaultSortingForMoneyYouReceivedTable() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(moneyYouReceivedTableXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(moneyYouReceivedTableRowXpath, AutomationData.WAIT_TIME_60S);
        Table t = new Table.Builder(moneyYouReceivedTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(moneyYouReceivedPaginationSectionXpath);
        t.assertDefaultSorting(LocaleWeb.ETransfer.dateLabel, Table.WhatDataType.DATE, "class",
                Table.tableSortIndAttributeDsc, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void searchAndVerifyDetailsOnMoneyReceived() throws Exception {
        int count = moneyReceive.getTotalMoneyReceiveCount();
        waitForAnElementPresenceToBeLocatedBy(moneyYouReceivedPaginationSectionXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(moneyYouReceivedTableXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(moneyYouReceivedTableRowXpath, AutomationData.WAIT_TIME_60S);
        Table t = new Table.Builder(moneyYouReceivedTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(moneyYouReceivedPaginationSectionXpath);
        // Get the transaction Object for confirmation number
        for (int i = 0; i < count; i++) {
            JSONObject transaction = moneyReceive.getTransaction(i);
            String expectedDate = transaction.get(moneyReceive.getReceiveDateKey()).toString();
            String expectedAmount = transaction.get(moneyReceive.getAmountKey()).toString().replace("$", "");
            expectedAmount = common.getCurrencyFormat(new BigDecimal(expectedAmount));
            String confirmationNumber = transaction.get(moneyReceive.getConfirmationNumberKey()).toString();
            ConcurrentHashMap<String, String> valueToSearch = new ConcurrentHashMap<>();
            valueToSearch.put(LocaleWeb.ETransfer.dateLabel, expectedDate);
            valueToSearch.put(LocaleWeb.ETransfer.contactLabel, transaction.get(moneyReceive.getSenderNameKey()).toString());
            valueToSearch.put(LocaleWeb.ETransfer.amountLabel, expectedAmount);
            boolean transactionFound = false;
            List<Integer> rowNumbersToClick = t.searchTableGetAllRowNumbers(valueToSearch);
            Assert.assertTrue(rowNumbersToClick.size() > 0, String.format("No rows matching the record found '%s'", valueToSearch));
            for (Integer rowNumber : rowNumbersToClick) {
                Map<String, WebElement> expectedHdrWebElemMap = t.getTableRowElements(rowNumber);
                String transactionStatus = expectedHdrWebElemMap.get(LocaleWeb.ETransfer.statusLabel.toLowerCase()).findElement(uiTransactionStatus).getAttribute("innerText").trim();
                boolean matchingConfirmationNumber = clickOnContactAndCheckConfirmationNumberOnDetails(t, rowNumber, confirmationNumber, moneyYouReceivedDetailsPageXpath);
                if (matchingConfirmationNumber) {
                    //Verify Details Page
                    verifyMoneyReceivedDetailsInHistory(confirmationNumber, transactionStatus);
                    Logger.logComment(String.format("'%s' confirmation number found on Money Received", confirmationNumber));
                    transactionFound = true;
                    break;
                } else {
                    //Back from the details page in case transaction is not matching confirmation number
                    clickOnETransferHistoryBreadCrumbLink();
                }
            }
            Assert.assertTrue(transactionFound, String.format("Searched Record '%s' with confirmation Number '%s' not found on UI", valueToSearch, confirmationNumber));
        }
    }

    /**
     * To check confirmation Number on the any details page
     *
     * @param t                     - Table Object
     * @param rowNumberToClick      - Row for which contact needs to be clicked
     * @param emtConfirmationNumber - confirmation number to be matched
     * @param detailsPage           - By Object of Details page
     * @return true/false - based on the confirmation number
     * @throws Exception
     */
    @Override
    public boolean clickOnContactAndCheckConfirmationNumberOnDetails(Table t, int rowNumberToClick, String emtConfirmationNumber, By detailsPage) throws Exception {
        Map<String, WebElement> expectedHdrWebElemMap = t.getTableRowElements(rowNumberToClick);
        String transactionStatus = expectedHdrWebElemMap.get(LocaleWeb.ETransfer.statusLabel.toLowerCase()).findElement(uiTransactionStatus).getAttribute("innerText").trim();
        if (!transactionStatus.equalsIgnoreCase(LocaleWeb.ETransfer.cancelled)) {
            expectedHdrWebElemMap.get(LocaleWeb.ETransfer.contactLabel.toLowerCase()).findElement(By.xpath(".//a")).click();
            waitForAnElementPresenceToBeLocatedBy(new ByChained(detailsPage, detailsPageContentXpath), AutomationData.WAIT_TIME_60S);
            String pageContent = findElementBy(new ByChained(detailsPage, detailsPageContentXpath)).getAttribute("innerText");
            Logger.logComment(String.format("Verifying the value '%s' in content", emtConfirmationNumber));
            return pageContent.contains(emtConfirmationNumber);
        }
        return false;
    }

    /**
     * To check and compare Money Received sent details match with History details screen.
     *
     * @param emtConfirmationNumber - Confirmation Number of transaction
     * @param expectedStatus        - status of the Money Request
     * @throws Exception - Exception
     */
    private void verifyMoneyReceivedDetailsInHistory(String emtConfirmationNumber, String expectedStatus) throws Exception {
        Logger.logAction(String.format("Verifying EMT History details for Money Received with confirmation number: %s", emtConfirmationNumber));
        waitForAnElementPresenceToBeLocatedBy(moneyYouReceivedDetailsPageXpath, AutomationData.WAIT_TIME_60S);
        common.verifyPageTitle(LocaleWeb.ETransfer.eTransferDetailsPageTitle);
        ArrayList<String> labelsToCheckList = new ArrayList<>();
        String pageTitle = findElementBy(new ByChained(moneyYouReceivedDetailsPageXpath, detailsPageTitleXpath)).getAttribute("innerText");
        Assert.assertEquals(pageTitle, LocaleWeb.EMTHistory.eTransferDetailsTitle,
                String.format("'%s' expected title not matching actual '%s'", LocaleWeb.EMTHistory.eTransferDetailsTitle, pageTitle));
        waitForAnElementPresenceToBeLocatedBy(new ByChained(moneyYouReceivedDetailsPageXpath, printIconXpath), AutomationData.WAIT_TIME_60S);
        String pageContent = findElementBy(new ByChained(moneyYouReceivedDetailsPageXpath, detailsPageContentXpath)).getAttribute("innerText");
        // Get the transaction Object for confirmation number
        JSONObject transaction = moneyReceive.getTransactionForConfirmationNumber(emtConfirmationNumber);
        // Check elements on screen match with transaction details
        labelsToCheckList.add(LocaleWeb.ReceiveMoney.formSenderLabel);
        labelsToCheckList.add(LocaleWeb.EMTHistory.statusLabel);
        labelsToCheckList.add(LocaleWeb.EMTHistory.dateHeader);
        labelsToCheckList.add(LocaleWeb.EMTHistory.referenceNumberTxt);
        labelsToCheckList.add(LocaleWeb.EMTHistory.typeLabel);
        labelsToCheckList.add(LocaleWeb.ReceiveMoney.formMessageLabel);
        labelsToCheckList.add(LocaleWeb.ReceiveMoney.youReceivedLabel);
        labelsToCheckList.add(LocaleWeb.ReceiveMoney.interacLabel);
        labelsToCheckList.add(expectedStatus);

        labelsToCheckList.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(pageContent.contains(label),
                    String.format("'%s' expected label not seen in actual content '%s'", label, pageContent));
        });
        String expectedAmount = transaction.get(moneyReceive.getAmountKey()).toString().replace("$", "");
        expectedAmount = common.getCurrencyFormat(new BigDecimal(expectedAmount));
        String expectedDate = transaction.get(moneyReceive.getReceiveDateKey()).toString();
        ArrayList<String> expectedValuesToCheckList = new ArrayList<>();
        expectedValuesToCheckList.add(expectedAmount);
        expectedValuesToCheckList.add(emtConfirmationNumber);
        expectedValuesToCheckList.add(expectedDate);
        expectedValuesToCheckList.add(transaction.get(moneyReceive.getSenderNameKey()).toString());
        expectedValuesToCheckList.add(transaction.get(moneyReceive.getMessageKey()).toString());
        expectedValuesToCheckList.forEach(label -> {
            Logger.logComment(String.format("Verifying the value '%s' in content", label));
            Assert.assertTrue(pageContent.contains(label),
                    String.format("'%s' expected value not seen in actual content '%s'", label, pageContent));
        });
    }

    @Override
    public void clickOnETransferHistoryBreadCrumbLink() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(breadCrumbETransferHistoryXpath, AutomationData.WAIT_TIME_60S);
        findElementBy(breadCrumbETransferHistoryXpath).click();
    }
}

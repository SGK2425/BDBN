package com.quantum.steps.ui.accountTransfers.transferActivity.upcomingTransfers;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.transactions.AccountTransferTransaction.AccountTransferData;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Table;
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

import static com.quantum.steps.AutomationData.RE_TRY_3;

public class UpcomingTransfersWeb extends UpcomingTransfersBase {
    public static final By upcomingTransfersTableXpath = By.xpath("//app-scheduled-transfer-list//table[contains(@id,'fdc-table')]");
    private static final By upcomingTransferTableRowXpath = By.xpath("//app-scheduled-transfer-list//table[contains(@id,'fdc-table')]/tbody/tr");

    public static final By upcomingTransferPaginationSectionXpath = By.xpath("//app-scheduled-transfer-list//fdc-pagination");
    private static final By cancelUpcomingTransferBannerXpath = By.xpath("//fdc-overlay-banner[@id='cancel-transfer-banner']//fdc-overlay");
    private static final By cancelUpcomingTransferBannerTitleXpath = By.xpath(".//*[@id='cancel-transfer-banner-banner-header']");
    private static final By cancelUpcomingTransferBannerBodyXpath = By.xpath(".//*[contains(@class,'dismiss-message')]//p");
    private static final By cancelUpcomingTransferButtonXpath = By.xpath(".//*[@id='cancel-transfer-banner-primary-button']//button");
    private static final By keepUpcomingTransferButtonXpath = By.xpath(String.format(".//*[@id='cancel-transfer-banner-secondary-button']//button//*[contains(text(),'%s')]", LocaleWeb.AccountTransfers.keepLabel));

    @Override
    public void verifyDefaultSortingForUpcomingTransfers() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(upcomingTransfersTableXpath, AutomationData.WAIT_TIME_60S);
        Table t = new Table.Builder(upcomingTransfersTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator)
                .build();
        t.setPaginationSection(upcomingTransferPaginationSectionXpath);
        t.assertDefaultSorting(LocaleWeb.AccountTransfers.nextTransferHdr, Table.WhatDataType.DATE, Table.WhatTypeSort.ASCENDING, "class",
                Table.tableSortIndAttributeAsc, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void waitForUpcomingTransfersTableToLoad() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(UpcomingTransfersBase.upcomingTransferTabXpath, AutomationData.WAIT_TIME_60S);
        scrollToElement(findElementBy(UpcomingTransfersBase.upcomingTransferTabXpath));
        waitForElementToLoadBy(UpcomingTransfersBase.upcomingTransferTabXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(upcomingTransfersTableXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(upcomingTransferTableRowXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void navigateToUpcomingTransfersAndRetryToLoad() throws Exception {
        boolean tableRowFound = false;
        for (int i = 0; i < RE_TRY_3; i++) {
            try {
                subHeader.clickOnAccountTransfersLink();
                makeATransfer.waitForAccountTransfersToLoad();
                makeATransfer.clickOnTransferActivityTab();
                clickOnUpcomingTransfersTab();
                waitForUpcomingTransfersToLoad();
                waitForAnElementPresenceToBeLocatedBy(upcomingTransferTabXpath, AutomationData.WAIT_TIME_60S);
                scrollToElement(findElementBy(upcomingTransferTabXpath));
                waitForAnElementPresenceToBeLocatedBy(upcomingTransfersTableXpath, AutomationData.WAIT_TIME_60S);
                waitForAnElementPresenceToBeLocatedBy(upcomingTransferTableRowXpath, AutomationData.WAIT_TIME_10S);
                List<WebElement> tableElements = findElementsBy(upcomingTransferTableRowXpath);
                if (tableElements.size() > 0) {
                    Logger.logComment(String.format("Found Element by locator '%s'", upcomingTransferTableRowXpath));
                    tableRowFound = true;
                    break;
                } else {
                    Logger.logWarning(String.format("Element '%s' NOT displayed on screen, will retry", upcomingTransferTableRowXpath));
                    accountSummary.goToAccountSummaryScreen();
                }
            } catch (Exception e) {
                Logger.logWarning(String.format("Element '%s' NOT displayed on screen, will retry", upcomingTransferTableRowXpath));
                accountSummary.goToAccountSummaryScreen();
            }
        }
        if (!tableRowFound) {
            throw new Exception(String.format("Element '%s' did not loaded after retrying '%s' attempts, throwing an exception", upcomingTransferTableRowXpath, RE_TRY_3));
        }
    }

    @Override
    public void readRowDataAndClickOnDetails(boolean oneTime) throws Exception {
        waitForAnElementPresenceToBeLocatedBy(upcomingTransfersTableXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(upcomingTransferTableRowXpath, AutomationData.WAIT_TIME_30S);
        Table t = new Table.Builder(upcomingTransfersTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator)
                .build();
        t.setPaginationSection(upcomingTransferPaginationSectionXpath);
        Map<String, String> valueToSearch = new ConcurrentHashMap<>();
        AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        String transferDate = common.getShortDateFormat(common.getDate(accTrf.getTransferDate()));
        String amount = common.getCurrencyFormat(new BigDecimal(accTrf.getTransferAmount()));
        valueToSearch.put(LocaleWeb.AccountTransfers.nextTransferHdr, transferDate);
        String accountNumberTo = accTrf.getToAccount().replaceAll("[^0-9]", "");
        //Taking the last 4 Characters
        accountNumberTo = getLast4Characters(accountNumberTo);
        valueToSearch.put(LocaleWeb.AccountTransfers.toColHdr, accountNumberTo);
        //Taking the last 4 Characters
        String accountNumberFrom = accTrf.getFromAccount().replaceAll("[^0-9]", "");
        accountNumberFrom = getLast4Characters(accountNumberFrom);
        valueToSearch.put(LocaleWeb.AccountTransfers.fromColHdr, accountNumberFrom);
        valueToSearch.put(LocaleWeb.AccountTransfers.amtColHdr, amount);
        if(!oneTime) {
            valueToSearch.put(LocaleWeb.AccountTransfers.freqHdr, accTrf.getTransferFrequency());
        }
        Logger.logComment("Searching for values: " + valueToSearch);
        int rowNumberToClick = t.searchTableFirstPageAndGetRowNumber(valueToSearch);
        Assert.assertTrue(rowNumberToClick > 0, "Search record not found in the table");
        Map<String, WebElement> tableHdrWebElemMap = t.getTableRowElements(rowNumberToClick);
        Assert.assertTrue(tableHdrWebElemMap.containsKey(LocaleWeb.AccountTransfers.detailsLnk.toLowerCase()), String.format("'%s' Link was expected but not seen",
                LocaleWeb.AccountTransfers.detailsLnk.toLowerCase()));
        tableHdrWebElemMap.get(LocaleWeb.AccountTransfers.detailsLnk.toLowerCase()).findElement(By.xpath(".//a")).click();
        Assert.assertTrue(makeATransfer.isDetailsPageVerified(),"Details page not matching the expected values");
    }

    @Override
    public void verifyCancelledTransactionIsNotSeen() throws Exception {
        try {
            waitForAnElementPresenceToBeLocatedBy(upcomingTransferTableRowXpath, AutomationData.WAIT_TIME_10S);
        } catch (Exception e) {
            Logger.logComment("!!!!Upcoming Transfers table empty after deleting last record");
            return;
        }
        Table t = new Table.Builder(upcomingTransfersTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator)
                .build();
        t.setPaginationSection(upcomingTransferPaginationSectionXpath);
        Map<String, String> valueToSearch = new ConcurrentHashMap<>();
        AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        String transferDate = common.getShortDateFormat(common.getDate(accTrf.getTransferDate()));
        String amount = common.getCurrencyFormat(new BigDecimal(accTrf.getTransferAmount()));
        valueToSearch.put(LocaleWeb.AccountTransfers.nextTransferHdr, transferDate);
        String accountNumberTo = accTrf.getToAccount().replaceAll("[^0-9]", "");
        //Taking the last 4 Characters
        accountNumberTo = getLast4Characters(accountNumberTo);
        valueToSearch.put(LocaleWeb.AccountTransfers.toColHdr, accountNumberTo);
        //Taking the last 4 Characters
        String accountNumberFrom = accTrf.getFromAccount().replaceAll("[^0-9]", "");
        accountNumberFrom = getLast4Characters(accountNumberFrom);
        valueToSearch.put(LocaleWeb.AccountTransfers.fromColHdr, accountNumberFrom);
        valueToSearch.put(LocaleWeb.AccountTransfers.amtColHdr, amount);
        valueToSearch.put(LocaleWeb.AccountTransfers.freqHdr, accTrf.getTransferFrequency());
        Logger.logComment("Searching for values: " + valueToSearch);
        int rowNumberToClick = t.searchTableFirstPageAndGetRowNumber(valueToSearch);
        Assert.assertEquals(rowNumberToClick, 0, String.format("Transaction that was cancelled '%s' is still in table", valueToSearch));
    }

    @Override
    public void verifyColumnsUpcomingTransferTable() throws Exception {
        Table t = new Table.Builder(upcomingTransfersTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator)
                .build();
        t.setPaginationSection(upcomingTransferPaginationSectionXpath);
        ArrayList<String> columnsList = new ArrayList<>(Collections.emptyList());
        columnsList.add(LocaleWeb.AccountTransfers.nextTransferHdr);
        columnsList.add(LocaleWeb.AccountTransfers.toColHdr);
        columnsList.add(LocaleWeb.AccountTransfers.fromColHdr);
        columnsList.add(LocaleWeb.AccountTransfers.amtColHdr);
        columnsList.add(LocaleWeb.AccountTransfers.freqHdr);
        for (String column : columnsList) {
            Logger.logComment(String.format("Verifying '%s' column presence", column));
            int colIndex = t.getColumnIndexFromHeader(column);
            Assert.assertTrue(colIndex >= 0, String.format("'%s' column expected in the Transfer History Table not found", column));
        }
    }

    @Override
    public void verifyCancelUpcomingTransferBanner() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(cancelUpcomingTransferBannerXpath, cancelUpcomingTransferBannerTitleXpath), AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(cancelUpcomingTransferBannerXpath, cancelUpcomingTransferButtonXpath), AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(cancelUpcomingTransferBannerXpath, keepUpcomingTransferButtonXpath), AutomationData.WAIT_TIME_60S);
        String actualBannerTxt = findElementBy(new ByChained(cancelUpcomingTransferBannerXpath, cancelUpcomingTransferBannerBodyXpath)).getAttribute("innerText").trim();
        String actualBannerTitle = findElementBy(new ByChained(cancelUpcomingTransferBannerXpath, cancelUpcomingTransferBannerTitleXpath)).getAttribute("innerText").trim();
        Assert.assertEquals(actualBannerTitle, LocaleWeb.AccountTransfers.cancelUpcomingTransferLabel,
                String.format("'%s' Expected Title and Actual Title '%s' don't match", LocaleWeb.AccountTransfers.cancelUpcomingTransferLabel, actualBannerTitle));
        Assert.assertTrue(actualBannerTxt.contains(LocaleWeb.AccountTransfers.cancelDetailsLabel),
                String.format("'%s' Expected Txt not seen actual txt '%s'", LocaleWeb.AccountTransfers.cancelDetailsLabel, actualBannerTxt));
    }

    @Override
    public void clickOnCancelTransferButtonOnBanner() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(cancelUpcomingTransferBannerXpath, cancelUpcomingTransferButtonXpath), AutomationData.WAIT_TIME_60S);
        String buttonLabel = findElementBy(new ByChained(cancelUpcomingTransferBannerXpath, cancelUpcomingTransferButtonXpath)).getAttribute("innerText").toLowerCase().trim();
        AccountTransferData act = accountTransferTransaction.getAccountTransferData();
        act.setTransactionCancelled(true);
        accountTransferTransaction.setAccountTransferData(act);
        Assert.assertEquals(buttonLabel, LocaleWeb.AccountTransfers.cancelTransferLabel.toLowerCase(),
                String.format("'%s' Expected Label and Actual Label '%s' don't match", LocaleWeb.AccountTransfers.cancelTransferLabel.toLowerCase(), buttonLabel));
        common.scrollAndClickElement(new ByChained(cancelUpcomingTransferBannerXpath, cancelUpcomingTransferButtonXpath));
    }
}
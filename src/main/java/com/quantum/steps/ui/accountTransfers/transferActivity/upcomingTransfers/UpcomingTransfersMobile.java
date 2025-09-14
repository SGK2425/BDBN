package com.quantum.steps.ui.accountTransfers.transferActivity.upcomingTransfers;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.transactions.AccountTransferTransaction.AccountTransferData;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Table;
import com.quantum.steps.ui.globals.freddy.TableList;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;

import java.math.BigDecimal;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class UpcomingTransfersMobile extends UpcomingTransfersBase {


    public static final By upcomingTransfersTableListXpath = By.xpath("//app-scheduled-transfer-list//fdc-table");
    private static final By upcomingTransfersTableListBodyXpath = By.xpath(".//fdc-table-list");
    private static final By upcomingTransferTableListRowXpath = By.xpath("//app-scheduled-transfer-list//fdc-table-list//fdc-list//li");
    public static final By upcomingTransferPaginationSectionXpath = By.xpath("//app-scheduled-transfer-list//fdc-pagination");
    private static final By cancelUpcomingTransferBannerXpath = By.xpath("//fdc-overlay-banner[@id='cancel-transfer-banner']//fdc-overlay");
    private static final By cancelUpcomingTransferBannerTitleXpath = By.xpath(".//*[@id='cancel-transfer-banner-banner-header']");
    private static final By cancelUpcomingTransferBannerBodyXpath = By.xpath(".//*[contains(@class,'dismiss-message')]");
    private static final By cancelUpcomingTransferButtonXpath = By.xpath(".//*[@id='cancel-transfer-banner-primary-button']//button");
    private static final By keepUpcomingTransferButtonXpath = By.xpath(String.format(".//*[@id='cancel-transfer-banner-secondary-button']//button//*[contains(text(),'%s')]", LocaleWeb.AccountTransfers.keepLabel));

    @Override
    public void verifyDefaultSortingForUpcomingTransfers() throws Exception {
        Logger.logComment("Sorting feature is not applicable for Mobile");
        return;
    }

    @Override
    public void waitForUpcomingTransfersTableToLoad() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(upcomingTransferTabXpath, AutomationData.WAIT_TIME_60S);
        scrollToElement(findElementBy(upcomingTransferTabXpath));
        waitForElementToLoadBy(upcomingTransferTabXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(upcomingTransfersTableListXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(upcomingTransferTableListRowXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void navigateToUpcomingTransfersAndRetryToLoad() throws Exception {
        makeATransfer.waitForAccountTransfersToLoad();
        makeATransfer.clickOnTransferActivityTab();
        clickOnUpcomingTransfersTab();
        waitForUpcomingTransfersToLoad();
        waitForAnElementPresenceToBeLocatedBy(upcomingTransfersTableListXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(upcomingTransferTableListRowXpath, AutomationData.WAIT_TIME_10S);
        List<WebElement> tableElements = findElementsBy(upcomingTransferTableListRowXpath);
        Assert.assertTrue(tableElements.size() > 0 ,String.format("Element '%s' NOT displayed on screen, will retry", upcomingTransferTableListRowXpath) );
    }

    @Override
    public void readRowDataAndClickOnDetails(boolean oneTime) throws Exception {
        waitForAnElementPresenceToBeLocatedBy(upcomingTransfersTableListXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(upcomingTransferTableListRowXpath, AutomationData.WAIT_TIME_30S);
        TableList t = new TableList.Builder(upcomingTransfersTableListXpath)
                .withBody(upcomingTransfersTableListBodyXpath)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator)
                .build();
        t.setPaginationSection(upcomingTransferPaginationSectionXpath);
        List<String> listOfValuesToSearch = new LinkedList<>();
        AccountTransferData accTrf = accountTransferTransaction.getAccountTransferData();
        String transferDate = common.getShortDateFormat(common.getDate(accTrf.getTransferDate()));
        String amount = common.getCurrencyFormat(new BigDecimal(accTrf.getTransferAmount()));
        String accountNumberTo = accTrf.getToAccount();
        String toAccountNumber = accTrf.getToAccount().replaceAll("[^0-9]", "");
        //Taking the last 4 Characters
        toAccountNumber = getLast4Characters(toAccountNumber);
        accountNumberTo = String.format("%s (%s)",accountNumberTo.replaceAll(toAccountNumber,"").trim(),toAccountNumber);
        listOfValuesToSearch.add(accountNumberTo);
        String accountNumberFrom = accTrf.getFromAccount();
        String fromAccountNumber = accTrf.getFromAccount().replaceAll("[^0-9]", "");
        //Taking the last 4 Characters
        fromAccountNumber = getLast4Characters(fromAccountNumber);
        accountNumberFrom = String.format("%s (%s)",accountNumberFrom.replaceAll(fromAccountNumber,"").trim(),fromAccountNumber);
        listOfValuesToSearch.add(String.format("%s %s",LocaleWeb.AccountTransfers.fromColHdr, accountNumberFrom));
        listOfValuesToSearch.add(amount);
        Logger.logComment(String.format("Searching for values: '%s' for Date '%s'",listOfValuesToSearch,transferDate));
        int rowNumberToClick = t.searchTableFirstPageAndGetRowNumber(listOfValuesToSearch,50);
        Assert.assertTrue(rowNumberToClick > 0, String.format("'%s' Search record not found in the table", listOfValuesToSearch));
        //Details Link
        WebElement rowToClick = t.getTableRow(rowNumberToClick);
        rowToClick.click();
        makeATransfer.isDetailsPageVerified();
    }

    @Override
    public void verifyCancelledTransactionIsNotSeen() throws Exception {
        try {
            waitForAnElementPresenceToBeLocatedBy(upcomingTransferTableListRowXpath, AutomationData.WAIT_TIME_10S);
        } catch (Exception e) {
            Logger.logComment("!!!!Upcoming Transfers table empty after deleting last record");
            return;
        }
        Table t = new Table.Builder(upcomingTransfersTableListXpath)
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
        Logger.logComment("Columns not applicable for Mobile");
        return;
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
        Assert.assertTrue(actualBannerTxt.contains(LocaleWeb.AccountTransfers.headsUpTitle),
                String.format("'%s' Expected Txt not seen actual txt '%s'", LocaleWeb.AccountTransfers.headsUpTitle, actualBannerTxt));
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

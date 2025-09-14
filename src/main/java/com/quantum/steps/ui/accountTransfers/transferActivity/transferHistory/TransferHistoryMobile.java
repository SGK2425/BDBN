package com.quantum.steps.ui.accountTransfers.transferActivity.transferHistory;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.accountTransfers.BOS_GetTransferHistory;
import com.quantum.steps.ui.globals.freddy.Filter;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Modal;
import com.quantum.steps.ui.globals.freddy.TableList;
import org.apache.commons.lang.StringUtils;
import org.apache.tools.ant.taskdefs.optional.ejb.WeblogicDeploymentTool;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

import static com.quantum.steps.AutomationData.WAIT_TIME_60S;

public class TransferHistoryMobile extends TransferHistoryBase {

    public static final By transferHistoryTableListXpath = By.xpath("//app-transfer-history-tab//fdc-table");
    private static final By transferHistoryTableListBodyXpath = By.xpath(".//fdc-table-list");
    private static final By transferHistoryTableRowXpath = By.xpath("//app-transfer-history-tab//fdc-table-list//fdc-list//li");
    private static final By filterListXpath = By.xpath(".//span[starts-with(@class,'filter-list')]");
    private static final String filterDefaultValue = "6";
    private static final By transferHistoryDetailsPageXpath = By.xpath("//app-transfer-history-detail-page");
    private static final By transferHistoryDetailsPageContentXpath = By.xpath(".//*[contains(@class,'content-container')]");
    private static final By transferHistoryDetailsPageHeaderXpath = By.xpath(".//*[contains(@class,'content-header')]");
    private static final By transferHistoryDetailsPageBreadCrumbXpath = By.xpath(String.format(".//*[contains(@class,'breadcrumb')]//*[contains(text(),'%s')]//ancestor::a", StringUtils.capitalize(LocaleWeb.AccountTransfers.transferActivityLabel.toLowerCase())));


    @Override
    public void waitForTransferHistoryTableToLoad() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(transferHistoryTableListXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(transferHistoryTableRowXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void verifyDefaultSortingForTransferHistory() {
        Logger.logComment("Sorting is not applicable to mobile!");
    }

    @Override
    public void verifyTransferHistoryFilter() throws Exception {
        try {
            waitForAnElementPresenceToBeLocatedBy(transferHistoryTableRowXpath, AutomationData.WAIT_TIME_20S);
        } catch (Exception e) {
            Logger.logComment("!!!! Transfers History table empty for the selected Filter");
            return;
        }
        TableList t = new TableList.Builder(transferHistoryTableListXpath)
                .withBody(transferHistoryTableListBodyXpath)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator)
                .build();
        t.setPaginationSection(transferHistoryPaginationSectionXpath);
        List<String> displayedDateLst = t.getTableDateGroups(100, AutomationData.WAIT_TIME_60S);
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar c = Calendar.getInstance();
        Date sTodayDate = c.getTime();
        String filerMonths = "-" + getTransactionHistoryMap().get(filterValueKey);
        c.add(Calendar.MONTH, Integer.parseInt(filerMonths));
        Date earliestFilterDate = c.getTime();
        for (String sDate : displayedDateLst) {
            Logger.logComment(String.format("Checking '%s' Date in Range '%s' to '%s' ", sDate, common.getShortDateFormat(earliestFilterDate), common.getShortDateFormat(sTodayDate)));
            Date displayedDate = Date.from(common.getDateFromShortDateString(sDate).atStartOfDay(AutomationData.DefaultTimeZoneId).toInstant());
            Assert.assertTrue(displayedDate.compareTo(earliestFilterDate) >= 0, String.format(
                    "Actual Date '%s' is before than expected Range start date '%s'", sDate, common.getShortDateFormat(earliestFilterDate)));
            Assert.assertTrue(displayedDate.compareTo(sTodayDate) <= 0, String.format(
                    "Actual Date '%s' is greater than expected Range end date '%s'", sDate, common.getShortDateFormat(sTodayDate)));
        }
    }

    @Override
    public void verifyDefaultTransferHistoryFilter() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(transferHistoryTableRowXpath, AutomationData.WAIT_TIME_60S);
        TableList t = new TableList.Builder(transferHistoryTableListXpath)
                .withBody(transferHistoryTableListBodyXpath)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator)
                .build();
        t.setPaginationSection(transferHistoryPaginationSectionXpath);
        String filterSelected = findElementBy(GlobalsWeb.filter).findElement(filterListXpath).getAttribute("innerText");
        Assert.assertEquals(filterSelected, "1", String.format(
                "Selected Value '%s' is not same as Expected Value '%s'", filterSelected, 1));
        List<String> displayedDateLst = t.getTableDateGroups(100, AutomationData.WAIT_TIME_60S);
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar c = Calendar.getInstance();
        Date sTodayDate = c.getTime();
        String filerMonths = String.format("-%s", filterDefaultValue);
        c.add(Calendar.MONTH, Integer.parseInt(filerMonths));
        Date earliestFilterDate = c.getTime();
        for (String sDate : displayedDateLst) {
            Logger.logComment(String.format("Checking '%s' Date in Range '%s' to '%s' ", sDate, common.getShortDateFormat(earliestFilterDate), common.getShortDateFormat(sTodayDate)));
            Date displayedDate = Date.from(common.getDateFromShortDateString(sDate).atStartOfDay(AutomationData.DefaultTimeZoneId).toInstant());
            Assert.assertTrue(displayedDate.compareTo(earliestFilterDate) >= 0, String.format(
                    "Actual Date '%s' is before than expected Range start date '%s'", sDate, common.getShortDateFormat(earliestFilterDate)));
            Assert.assertTrue(displayedDate.compareTo(sTodayDate) <= 0, String.format(
                    "Actual Date '%s' is greater than expected Range end date '%s'", sDate, common.getShortDateFormat(sTodayDate)));
        }

    }

    @Override
    public void verifyColumnsTransferHistoryTable() {
        Logger.logComment("Sorting is not applicable to mobile!");
    }

    @Override
    public void navigateToTransferHistAndRetryToLoad() throws Exception {
        subHeader.clickOnAccountTransfersLink();
        makeATransfer.waitForAccountTransfersToLoad();
        makeATransfer.clickOnTransferActivityTab();
        transferHistory.waitForTransferHistoryToLoad();
        scrollToElement(findElementBy(transferHistoryTabXpath));
        waitForElementToLoadBy(transferHistoryTabXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(transferHistoryTableListXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(transferHistoryTableRowXpath, AutomationData.WAIT_TIME_10S);
    }

    @Override
    public void searchAndVerifyDetailsOnTransferHistory() throws Exception {
        Map<Object, Object> randomTransaction = BOS_GetTransferHistory.getARandomTransferHistoryTransaction();
        waitForAnElementPresenceToBeLocatedBy(transferHistoryTableListXpath, AutomationData.WAIT_TIME_60S);
        TableList t = new TableList.Builder(transferHistoryTableListXpath)
                .withBody(transferHistoryTableListBodyXpath)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator)
                .build();
        t.setPaginationSection(transferHistoryPaginationSectionXpath);
        List<String> listOfValuesToSearch = new LinkedList<>();
        String transferDate = common.getShortDateFormat(common.getDate(common.getDateFromAPIString((String) randomTransaction.get("transferDate"))));
        String amount = common.getCurrencyFormat(new BigDecimal((String) randomTransaction.get("transferAmount")));
        String accountNumberTo = (String) randomTransaction.get("toAccountName");
        String toAccountNumber = (String) randomTransaction.get("toAccountNumber");
        //Taking the last 4 Characters
        toAccountNumber = getLast4Characters(toAccountNumber);
        accountNumberTo = String.format("%s (%s)", accountNumberTo.replaceAll(toAccountNumber, "").trim(), toAccountNumber);
        listOfValuesToSearch.add(accountNumberTo.trim());
        String accountNumberFrom = (String) randomTransaction.get("fromAccountName");
        String fromAccountNumber = (String) randomTransaction.get("fromAccountNumber");
        //Taking the last 4 Characters
        fromAccountNumber = getLast4Characters(fromAccountNumber);
        accountNumberFrom = String.format("%s (%s)", accountNumberFrom.replaceAll(fromAccountNumber, "").trim(), fromAccountNumber);
        listOfValuesToSearch.add(String.format("%s %s", LocaleWeb.AccountTransfers.fromColHdr, accountNumberFrom));
        listOfValuesToSearch.add(amount);
        Logger.logComment("Searching for values: " + listOfValuesToSearch);
        List<WebElement> matchingRowNumbers = t.searchTableGetAllRowNumbersFromDateGroup(listOfValuesToSearch, transferDate, 100);
        Assert.assertTrue(matchingRowNumbers.size() > 0, "Search record not found in the table");
        boolean recordFound = false;
        String type = (String) randomTransaction.get("type");
        String referenceNumber = (String) randomTransaction.get("referenceNumber");
        for (WebElement rowToClick : matchingRowNumbers) {
            scrollToElement(rowToClick);
            findElementBy(By.xpath(String.format(".//fdc-list-subheader//*[" +
                    "contains(text(), '%s')]//ancestor::fdc-list//li//div[contains(@class,'list-item')]//div[@role='link']", transferDate))).click();
            recordFound = isDetailsPageVerified(accountNumberFrom, accountNumberTo, transferDate, amount, type, referenceNumber);
            findElementBy(new ByChained(transferHistoryDetailsPageXpath, transferHistoryDetailsPageBreadCrumbXpath)).click();
            if (recordFound) {
                break;
            }
        }
        Assert.assertTrue(recordFound, String.format("Expected record '%s', Dated '%s', type '%s', Reference Number '%s' not seen on UI", listOfValuesToSearch, transferDate, type, referenceNumber));
    }

    @Override
    public void selectMonthsFilterDropDown(String sValueToSelect) throws Exception {
        waitForAnElementPresenceToBeLocatedBy(transferHistoryTableRowXpath, AutomationData.WAIT_TIME_60S);
        TableList t = new TableList.Builder(transferHistoryTableListXpath)
                .withBody(transferHistoryTableListBodyXpath)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator)
                .build();
        t.setPaginationSection(transferHistoryPaginationSectionXpath);
        Modal m = new Modal(GlobalsWeb.filterModal);
        Filter f = new Filter("", GlobalsWeb.filter, m, AutomationData.WAIT_TIME_20S);
        WebElement filterButton = findElementBy(GlobalsWeb.filter).findElement(GlobalsWeb.button);
        scrollToElement(filterButton);
        filterButton.click();
        waitForElementToPresentAndDisplayed(GlobalsWeb.filterModal, WAIT_TIME_60S);
        f.selectRadioButtonFromFilterModal(sValueToSelect);
        f.applyFilterModal();
        String filterSelected = findElementBy(GlobalsWeb.filter).findElement(filterListXpath).getAttribute("innerText");
        Assert.assertEquals(filterSelected, "1", String.format(
                "Selected Value '%s' is not same as Expected Value '%s'", filterSelected, "1"));
        ConcurrentHashMap<String, String> transactionHistoryMap = getTransactionHistoryMap();
        transactionHistoryMap.put(filterValueKey, sValueToSelect);
        setTransactionHistoryMap(transactionHistoryMap);
    }

    @Override
    public void resetTransferHistoryFilter() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(transferHistoryTableRowXpath, AutomationData.WAIT_TIME_60S);
        TableList t = new TableList.Builder(transferHistoryTableListXpath)
                .withBody(transferHistoryTableListBodyXpath)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator)
                .build();
        t.setPaginationSection(transferHistoryPaginationSectionXpath);
        Modal m = new Modal(GlobalsWeb.filterModal);
        Filter f = new Filter("", GlobalsWeb.filter, m, AutomationData.WAIT_TIME_20S);
        WebElement filterButton = findElementBy(GlobalsWeb.filter).findElement(GlobalsWeb.button);
        scrollToElement(filterButton);
        filterButton.click();
        waitForElementToPresentAndDisplayed(GlobalsWeb.filterModal, WAIT_TIME_60S);
        f.resetFilterModal();
        f.applyFilterModal();
        String filterSelected = findElementBy(GlobalsWeb.filter).findElement(filterListXpath).getAttribute("innerText");
        Assert.assertEquals(filterSelected, "1", String.format(
                "Selected Value '%s' is not same as Expected Value '%s'", filterSelected, 1));
        ConcurrentHashMap<String, String> transactionHistoryMap = getTransactionHistoryMap();
        transactionHistoryMap.put(filterValueKey, filterDefaultValue);
        setTransactionHistoryMap(transactionHistoryMap);
    }

    @Override
    public boolean isDetailsPageVerified(String fromAccount, String toAccount, String transferDate, String amount, String type, String refNumber) throws Exception {
        waitForElementToLoadBy(new ByChained(transferHistoryDetailsPageXpath, transferHistoryDetailsPageHeaderXpath), AutomationData.WAIT_TIME_60S);
        common.verifyPageTitle(LocaleWeb.AccountTransfers.transferDetailsPageTitle);
        String detailsPageContent = replaceNBSP(findElementBy(new ByChained(transferHistoryDetailsPageXpath, transferHistoryDetailsPageContentXpath)).getAttribute("innerText")).trim();
        List<String> modalLabels = new ArrayList<>();
        /* Verify the Details Page Static Txt like "FROM/TO/AMOUNT/Type/REF Number"*/
        modalLabels.add(LocaleWeb.AccountTransfers.fromColHdr);
        modalLabels.add(LocaleWeb.AccountTransfers.toColHdr);
        modalLabels.add(LocaleWeb.AccountTransfers.transferDateLabel);
        modalLabels.add(LocaleWeb.AccountTransfers.typeColHdr);
        modalLabels.add(LocaleWeb.AccountTransfers.referenceNumberLabel);
        for (String staticLabel : modalLabels) {
            Logger.logComment(String.format("Verifying Txt '%s' on Details Page", staticLabel));
            Assert.assertTrue(detailsPageContent.contains(staticLabel), String.format(
                    "Actual Txt '%s' not seen on Details Page content '%s'", staticLabel, detailsPageContent));
        }
        /* Verify the Details Page Title*/
        String modalTitle = findElementBy(new ByChained(transferHistoryDetailsPageXpath, transferHistoryDetailsPageHeaderXpath)).getAttribute("innerText").trim();
        Assert.assertEquals(modalTitle, LocaleWeb.AccountTransfers.transferDetailsTitle, String.format(
                "Actual Title '%s' does not match the  expected Title '%s'", modalTitle, LocaleWeb.AccountTransfers.transferDetailsTitle));
        String refNumberToMatch = refNumber;
        if (refNumber.equalsIgnoreCase("SYS")) {
            refNumberToMatch = LocaleWeb.AccountTransfers.errorReferenceNumber;
        }
        if (!detailsPageContent.contains(refNumberToMatch)) {
            Logger.logComment(String.format("Matching Reference Number '%s' not found", refNumber));
            return false;
        } else {
            Logger.logComment(String.format("Matching Reference Number '%s' found, verifying other details", refNumber));
        }
        /* Verify the Details Page values from the table
         * Next Transfer Date value
         * Amount Value
         * FROM and TO Accounts*/
        //FROM Account Check
        common.verifyNonFormattedTxt(detailsPageContent, fromAccount.replaceAll("\\(", "").replaceAll("\\)", ""));
        //TO Account Check
        common.verifyNonFormattedTxt(detailsPageContent, toAccount.replaceAll("\\(", "").replaceAll("\\)", ""));
        //AMOUNT Check
        common.verifyNonFormattedTxt(detailsPageContent, amount);
        //Transfer Date Check
        common.verifyNonFormattedTxt(detailsPageContent, transferDate);
        common.verifyNonFormattedTxt(detailsPageContent, mapOfTableAPITypeAndUIType.get(type));
        if (refNumber.equalsIgnoreCase("SYS")) {
            detailsPageErrorBanner();
        }
        return true;
    }

    @Override
    public void searchAndVerifyDetailsInvalidReferenceNumberOnTransferHistory() throws Exception {
        Map<Object, Object> invalidTransaction = BOS_GetTransferHistory.getSysTransferHistoryTransaction();
        waitForAnElementPresenceToBeLocatedBy(transferHistoryTableListXpath, AutomationData.WAIT_TIME_60S);
        TableList t = new TableList.Builder(transferHistoryTableListXpath)
                .withBody(transferHistoryTableListBodyXpath)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator)
                .build();
        t.setPaginationSection(transferHistoryPaginationSectionXpath);
        List<String> listOfValuesToSearch = new LinkedList<>();
        String transferDate = common.getShortDateFormat(common.getDate(common.getDateFromAPIString((String) invalidTransaction.get("transferDate"))));
        String amount = common.getCurrencyFormat(new BigDecimal((String) invalidTransaction.get("transferAmount")));
        String accountNumberTo = (String) invalidTransaction.get("toAccountName");
        String toAccountNumber = (String) invalidTransaction.get("toAccountNumber");
        //Taking the last 4 Characters
        toAccountNumber = getLast4Characters(toAccountNumber);
        accountNumberTo = String.format("%s (%s)", accountNumberTo.replaceAll(toAccountNumber, "").trim(), toAccountNumber);
        listOfValuesToSearch.add(accountNumberTo.trim());
        String accountNumberFrom = (String) invalidTransaction.get("fromAccountName");
        String fromAccountNumber = (String) invalidTransaction.get("fromAccountNumber");
        //Taking the last 4 Characters
        fromAccountNumber = getLast4Characters(fromAccountNumber);
        accountNumberFrom = String.format("%s (%s)", accountNumberFrom.replaceAll(fromAccountNumber, "").trim(), fromAccountNumber);
        listOfValuesToSearch.add(String.format("%s %s", LocaleWeb.AccountTransfers.fromColHdr, accountNumberFrom));
        listOfValuesToSearch.add(amount);
        Logger.logComment("Searching for values: " + listOfValuesToSearch);
        List<WebElement> matchingRowNumbers = t.searchTableGetAllRowNumbersFromDateGroup(listOfValuesToSearch, transferDate, 100);
        Assert.assertTrue(matchingRowNumbers.size() > 0, "Search record not found in the table");
        boolean recordFound = false;
        String type = (String) invalidTransaction.get("type");
        String referenceNumber = (String) invalidTransaction.get("referenceNumber");
        for (WebElement rowToClick : matchingRowNumbers) {
            scrollToElement(rowToClick);
            String rowData = rowToClick.getAttribute("innerText");
            if (rowData.contains(LocaleWeb.AccountTransfers.errorReferenceNumber)) {
                t.getTableRow(rowToClick).click();
                recordFound = isDetailsPageVerified(accountNumberFrom, accountNumberTo, transferDate, amount, type, referenceNumber);
                findElementBy(new ByChained(transferHistoryDetailsPageXpath, transferHistoryDetailsPageBreadCrumbXpath)).click();
                if (recordFound) {
                    break;
                }
            }

        }
        Assert.assertTrue(recordFound, String.format("Expected record '%s', Dated '%s', type '%s', Reference Number '%s' not seen on UI", listOfValuesToSearch, transferDate, type, referenceNumber));
    }
}
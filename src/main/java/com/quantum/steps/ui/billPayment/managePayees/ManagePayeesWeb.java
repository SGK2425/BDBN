package com.quantum.steps.ui.billPayment.managePayees;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.billPayment.BOS_GetCustomerPayeeList;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Table;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class ManagePayeesWeb extends ManagePayeesBase {

    public static final By managePayeesTabXpath = By.xpath(String.format("//li//span[contains(text(),'%s')]", LocaleWeb.BillPayments.managePayeeTab));
    public static final By managePayeeTableXpath = By.xpath("//table[contains(@id,'fdc-table')]");
    private static final By managePayeeTableRowXpath = By.xpath("//table[contains(@id,'fdc-table')]/tbody/tr");
    public static final By managePayeePaginationSectionXpath = By.xpath("//fdc-pagination");

    @Override
    public void verifyColumnsManagePayeeTable() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(managePayeeTableXpath, AutomationData.WAIT_TIME_60S);
        Table t = new Table.Builder(managePayeeTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        ArrayList<String> columnsList = new ArrayList<>(Collections.emptyList());
        columnsList.add(LocaleWeb.BillPayments.payeeColHdr);
        columnsList.add(LocaleWeb.BillPayments.accountNumberColHdr);
        columnsList.add(LocaleWeb.BillPayments.nickNameColHdr);
        columnsList.add(LocaleWeb.BillPayments.manageColHdr);
        for (String column : columnsList) {
            int colIndex = t.getColumnIndexFromHeader(column);
            Logger.logComment(String.format("Verifying '%s' column presence", column));
            Assert.assertTrue(colIndex >= 0, String.format("'%s' column expected in the Manage Payee Table not found", column));
        }
    }

    @Override
    public void verifyDefaultSortingForManagePayeeTable() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(managePayeeTableXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(managePayeeTableRowXpath, AutomationData.WAIT_TIME_60S);
        Table t = new Table.Builder(managePayeeTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(managePayeePaginationSectionXpath);
        t.assertDefaultSorting(LocaleWeb.BillPayments.payeeColHdr, Table.WhatDataType.STRING, "class",
                Table.tableSortIndAttributeAsc, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void searchPayeeOnManagePayeeTable(String payeeNickName, String payeeAccountNumber) throws Exception {
        waitForAnElementPresenceToBeLocatedBy(managePayeeTableXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(managePayeeTableRowXpath, AutomationData.WAIT_TIME_60S);
        Table t = new Table.Builder(managePayeeTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(managePayeePaginationSectionXpath);
        ConcurrentHashMap<String, String> valueToSearch = new ConcurrentHashMap<>();
        valueToSearch.put(LocaleWeb.BillPayments.accountNumberColHdr, payeeAccountNumber);
        if (payeeNickName != null && !payeeNickName.equals("")) {
            valueToSearch.put(LocaleWeb.BillPayments.nickNameColHdr, payeeNickName);
        }
        int rowNumberToClick = t.searchTableFirstPageAndGetRowNumber(valueToSearch);
        Assert.assertTrue(rowNumberToClick > 0, String.format("'%s' Search payee not found in the Manage Payee table", valueToSearch));
    }

    @Override
    public void verifyDeletedPayeeNotOnManagePayeeTable(String payeeNickName, String payeeAccountNumber) throws Exception {
        waitForAnElementPresenceToBeLocatedBy(managePayeeTableXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(managePayeeTableRowXpath, AutomationData.WAIT_TIME_60S);
        Table t = new Table.Builder(managePayeeTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(managePayeePaginationSectionXpath);
        ConcurrentHashMap<String, String> valueToSearch = new ConcurrentHashMap<>();
        valueToSearch.put(LocaleWeb.BillPayments.accountNumberColHdr, payeeAccountNumber);
        if (payeeNickName != null && !payeeNickName.equals("")) {
            valueToSearch.put(LocaleWeb.BillPayments.nickNameColHdr, payeeNickName);
        }
        int rowNumberToClick = t.searchTableFirstPageAndGetRowNumber(valueToSearch);
        Assert.assertEquals(rowNumberToClick, 0, String.format("'%s' Deleted payee found on the Manage Payee table", valueToSearch));
    }

    @Override
    public void searchAndClickOnDetailsForPayee(String payeeNickName, String payeeAccountNumber) throws Exception {
        waitForAnElementPresenceToBeLocatedBy(managePayeeTableXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(managePayeeTableRowXpath, AutomationData.WAIT_TIME_60S);
        Table t = new Table.Builder(managePayeeTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(managePayeePaginationSectionXpath);
        ConcurrentHashMap<String, String> valueToSearch = new ConcurrentHashMap<>();
        valueToSearch.put(LocaleWeb.BillPayments.accountNumberColHdr, payeeAccountNumber);
        if (payeeNickName != null && !payeeNickName.equals("")) {
            valueToSearch.put(LocaleWeb.BillPayments.nickNameColHdr, payeeNickName);
        }
        int rowNumberToClick = t.searchTableFirstPageAndGetRowNumber(valueToSearch);
        Assert.assertTrue(rowNumberToClick > 0, String.format("'%s' Search payee not found in the Manage Payee table", valueToSearch));
        Map<String, WebElement> expectedHdrWebElemMap = t.getTableRowElements(rowNumberToClick);
        String payeeName = expectedHdrWebElemMap.get(LocaleWeb.BillPayments.payeeColHdr.toLowerCase()).getAttribute("innerText").trim();
        payee.updatePayeeNameOfTransaction(payeeAccountNumber, payeeName);
        WebElement editDeleteWebElement = expectedHdrWebElemMap.get(LocaleWeb.BillPayments.manageColHdr.toLowerCase());
        editDeleteWebElement.findElement(By.xpath(".//a")).click();
    }

    @Override
    public void verifyPayeesOnManagePayee() throws Exception {
        List<Map> payeeList = BOS_GetCustomerPayeeList.getPayeeList();
        //If no Payee are present for the Card User - Empty Container Img and Txt
        if (payeeList.size() == 0) {
            return;
        } else {
            waitForAnElementPresenceToBeLocatedBy(managePayeeTableRowXpath, AutomationData.WAIT_TIME_60S);
        }
        Table t = new Table.Builder(managePayeeTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(managePayeePaginationSectionXpath);
        //Expected Data List
        List<Map<String, String>> expRowValueMapLst = new ArrayList<>();
        for (Map map : payeeList) {
            String name = (String) map.get(BOS_Base.Key.name);
            String accountNumber = (String) map.get(BOS_Base.Key.accountNumber);
            String payeeNickName = (String) map.get(BOS_Base.Key.nickName);
            HashMap<String, String> rowValueMap = new HashMap<>();
            rowValueMap.put(LocaleWeb.BillPayments.payeeColHdr, name.replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", ""));
            rowValueMap.put(LocaleWeb.BillPayments.accountNumberColHdr, accountNumber.replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", ""));
            rowValueMap.put(LocaleWeb.BillPayments.nickNameColHdr, payeeNickName.replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", ""));
            expRowValueMapLst.add(rowValueMap);
        }
        Map<Integer, Map<String, String>> actualTableData = t.getTableData(50);
        Assert.assertEquals(expRowValueMapLst.size(), actualTableData.size(), String.format("'%s' API Count not matching in the Actual Table Count '%s'", expRowValueMapLst.size(), actualTableData.size()));
        for (Map expRowValueMap : expRowValueMapLst) {
            boolean valueFound = false;
            //Matching the Value in the Table
            Logger.logComment(String.format("Verifying '%s'", expRowValueMap.toString()));
            for (Map.Entry<Integer, Map<String, String>> entry : actualTableData.entrySet()) {
                Map actualValueMap = entry.getValue();
                //Details Column in Table need not be compared as it is Txt that is always same
                actualValueMap.remove(LocaleWeb.BillPayments.manageColHdr);
                if (actualValueMap.equals(expRowValueMap)) {
                    valueFound = true;
                    //Once an occurrence if found remove that value from Table Map.
                    actualTableData.remove(entry.getKey());
                    break;
                }
            }
            //Making sure value is found
            Assert.assertTrue(valueFound, String.format("'%s' Value not found in the Actual Table", expRowValueMap));
        }
    }

}
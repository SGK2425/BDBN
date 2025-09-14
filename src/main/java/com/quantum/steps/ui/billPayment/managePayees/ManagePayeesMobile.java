package com.quantum.steps.ui.billPayment.managePayees;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.billPayment.BOS_GetCustomerPayeeList;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.TableList;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.*;

public class ManagePayeesMobile extends ManagePayeesBase {

    public static final By managePayeePaginationSectionXpath = By.xpath("//fdc-pagination");
    public static final By managePayeeTableListXpath = By.xpath("//fdc-table");
    private static final By managePayeeTableListRowXpath = By.xpath("//fdc-table-list//fdc-list//li");
    private static final By managePayeeTableListBodyXpath = By.xpath(".//fdc-table-list");

    @Override
    public void verifyColumnsManagePayeeTable() throws Exception {
        Logger.logComment("Columns not applicable for Mobile");
        return;
    }

    @Override
    public void verifyDefaultSortingForManagePayeeTable() throws Exception {
        Logger.logComment("Sorting feature is not applicable for Mobile");
        return;
    }

    @Override
    public void searchPayeeOnManagePayeeTable(String payeeNickName, String payeeAccountNumber) throws Exception {
        waitForAnElementPresenceToBeLocatedBy(managePayeeTableListXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(managePayeeTableListRowXpath, AutomationData.WAIT_TIME_60S);
        TableList t = new TableList.Builder(managePayeeTableListXpath)
                .withBody(managePayeeTableListBodyXpath)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator)
                .build();
        t.setPaginationSection(managePayeePaginationSectionXpath);
        List<String> listOfValuesToSearch = new LinkedList<>();
        listOfValuesToSearch.add( payeeAccountNumber);
        if (payeeNickName != null && !payeeNickName.equals("")) {
            listOfValuesToSearch.add( payeeNickName);
        }
        int rowNumberToClick = t.searchTableFirstPageAndGetRowNumber(listOfValuesToSearch,50);
        Assert.assertTrue(rowNumberToClick > 0, String.format("'%s' Search payee not found in the Manage Payee table", listOfValuesToSearch));
    }

    @Override
    public void verifyPayeesOnManagePayee() throws Exception {
        List<Map> payeeList = BOS_GetCustomerPayeeList.getPayeeList();
        //If no Payee are present for the Card User - Empty Container Img and Txt
        if (payeeList.size() == 0) {
            return;
        } else {
            waitForAnElementPresenceToBeLocatedBy(managePayeeTableListRowXpath, AutomationData.WAIT_TIME_60S);
        }
        TableList t = new TableList.Builder(managePayeeTableListXpath)
                .withBody(managePayeeTableListBodyXpath)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator)
                .build();
        t.setPaginationSection(managePayeePaginationSectionXpath);
        //Expected Data List
        List<HashMap<String, String>> expRowValueMapLst = new ArrayList<>();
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
        List<String> actualTableData = t.getTableDateGroups(50,30);
        Assert.assertEquals(expRowValueMapLst.size(), actualTableData.size(), String.format("'%s' API Count not matching in the Actual Table Count '%s'", expRowValueMapLst.size(), actualTableData.size()));
        for (Map expRowValueMap : expRowValueMapLst) {
            boolean valueFound = false;
            //Matching the Value in the Table
            Logger.logComment(String.format("Verifying '%s'", expRowValueMap.toString()));
            for (String actualValue : actualTableData) {
                if (actualValue.equals(expRowValueMap)) {
                    valueFound = true;
                    //Once an occurrence if found remove that value from Table Map.
                    actualTableData.remove(actualValue);
                    break;
                }
            }
            //Making sure value is found
            Assert.assertTrue(valueFound, String.format("'%s' Value not found in the Actual Table", expRowValueMap));
        }
    }

    @Override
    public void verifyDeletedPayeeNotOnManagePayeeTable(String payeeNickName, String payeeAccountNumber) throws Exception {
        waitForAnElementPresenceToBeLocatedBy(managePayeeTableListXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(managePayeeTableListRowXpath, AutomationData.WAIT_TIME_60S);
        TableList t = new TableList.Builder(managePayeeTableListXpath)
                .withBody(managePayeeTableListBodyXpath)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator)
                .build();
        t.setPaginationSection(managePayeePaginationSectionXpath);
        List<String> listOfValuesToSearch = new LinkedList<>();
        listOfValuesToSearch.add( payeeAccountNumber);
        if (payeeNickName != null && !payeeNickName.equals("")) {
            listOfValuesToSearch.add( payeeNickName);
        }
        int rowNumberToClick = t.searchTableFirstPageAndGetRowNumber(listOfValuesToSearch,50);
        Assert.assertTrue(rowNumberToClick > 0, String.format("'%s' Search payee not found in the Manage Payee table", listOfValuesToSearch));
    }

    @Override
    public void searchAndClickOnDetailsForPayee(String payeeName, String payeeAccountNumber) throws Exception {
        waitForAnElementPresenceToBeLocatedBy(managePayeeTableListXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(managePayeeTableListRowXpath, AutomationData.WAIT_TIME_60S);
        TableList t = new TableList.Builder(managePayeeTableListXpath)
                .withBody(managePayeeTableListBodyXpath)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator)
                .build();
        t.setPaginationSection(managePayeePaginationSectionXpath);
        List<String> listOfValuesToSearch = new LinkedList<>();
        listOfValuesToSearch.add( payeeAccountNumber);
        if (payeeName != null && !payeeName.equals("")) {
            listOfValuesToSearch.add( payeeName);
        }
        int rowNumberToClick = t.searchTableFirstPageAndGetRowNumber(listOfValuesToSearch,50);
        Assert.assertTrue(rowNumberToClick > 0, String.format("'%s' Search payee not found in the Manage Payee table", listOfValuesToSearch));
            WebElement rowToClick = t.getTableRow(rowNumberToClick);
            rowToClick.click();
    }
}

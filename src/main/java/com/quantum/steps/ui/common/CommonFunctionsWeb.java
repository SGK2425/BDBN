package com.quantum.steps.ui.common;


import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Table;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class CommonFunctionsWeb extends CommonFunctionsBase {

    public static String idInput = "ion-input-";

    @Override
    public void selectBack() throws Exception {
        Logger.logAction(String.format("Go back to previous page"));
        getDriver().navigate().back();
    }

    @Override
    public void selectClose() throws Exception {
        throw new Exception("Not yet implemented for OLB Refresh !!!");
    }

    @Override
    public void selectDone() throws Exception {
        throw new Exception("Not yet implemented for OLB Refresh !!!");
    }

    @Override
    public void selectContinue() throws Exception {
        throw new Exception("Not yet implemented for OLB Refresh !!!");
    }

    @Override
    public void selectContinueButton() throws Exception {
        throw new Exception("Not yet implemented for OLB Refresh !!!");
    }

    @Override
    public void selectYes() throws Exception {
        throw new Exception("Not yet implemented for OLB Refresh !!!");
    }

    @Override
    public void selectYesDelete() throws Exception {
        throw new Exception("Not yet implemented for OLB Refresh !!!");
    }

    @Override
    public void selectNo() throws Exception {
        throw new Exception("Not yet implemented for OLB Refresh !!!");
    }

    @Override
    public void selectCancel() throws Exception {
        throw new Exception("Not yet implemented for OLB Refresh !!!");
    }

    @Override
    public void scrollAndClickButtonByLabel(String buttonLabel) throws Exception {
        throw new Exception("Not yet implemented for OLB Refresh !!!");
    }

    @Override
    public void selectAndEnterMessage(String message) throws Exception {
        throw new Exception("Not yet implemented for OLB Refresh !!!");
    }

    @Override
    public void waitForLoadingIndicatorToDisappear() throws Exception {
        throw new Exception("Not yet implemented for OLB Refresh !!!");
    }

    @Override
    public void waitForLoadingIndicatorToDisappear(int timeInSeconds) throws Exception {
        throw new Exception("Not yet implemented for OLB Refresh !!!");
    }

    @Override
    public void selectTabBarMoreMenu() throws Exception {
        throw new Exception("Not yet implemented for OLB Refresh !!!");
    }

    @Override
    public void selectTabBarPayAndTransfer() throws Exception {
        throw new Exception("Not yet implemented for OLB Refresh !!!");
    }

    @Override
    public void selectTabBarHome() throws Exception {
        throw new Exception("Not yet implemented for OLB Refresh !!!");
    }

    @Override
    public void columnSorting(By table, By tablePaginationBy, String columnLabel, Table.WhatDataType dataType, Table.WhatTypeSort sortingType) throws Exception {
        Table t = new Table.Builder(table)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(tablePaginationBy);
        String sortIndicatorAttributeVal;
        if (sortingType == Table.WhatTypeSort.DESCENDING) {
            sortIndicatorAttributeVal = Table.tableSortIndAttributeDsc;
        } else sortIndicatorAttributeVal = Table.tableSortIndAttributeAsc;
        t.assertColumnSorting(columnLabel, dataType, sortingType,
                "class", sortIndicatorAttributeVal, 100, AutomationData.WAIT_TIME_30S);
    }

    public void columnRGMSortAmount(By table, By tablePaginationBy, String columnLabel, Table.WhatDataType dataType, Table.WhatTypeSort sortingType) throws Exception {
        Table t = new Table.Builder(table)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(tablePaginationBy);
        String sortIndicatorAttributeVal;
        if (sortingType == Table.WhatTypeSort.DESCENDING) {
            sortIndicatorAttributeVal = Table.tableSortIndAttributeDsc;
        } else sortIndicatorAttributeVal = Table.tableSortIndAttributeAsc;
        t.assertAmountColumnSorting(columnLabel, dataType, sortingType,
                "class", sortIndicatorAttributeVal, 100, AutomationData.WAIT_TIME_30S);
    }

    @Override
    public void transactionAmountColumnSorting(By table, By tablePaginationBy, String columnLabel, Table.WhatTypeSort sortingType) throws Exception {
        Table t = new Table.Builder(table)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(tablePaginationBy);
        String sortIndicatorAttributeVal = "";
        if (sortingType == Table.WhatTypeSort.DESCENDING) {
            sortIndicatorAttributeVal = Table.tableSortIndAttributeDsc;
        } else sortIndicatorAttributeVal = Table.tableSortIndAttributeAsc;
        t.assertTransactionsColumnSorting(columnLabel, sortingType,
                "class", sortIndicatorAttributeVal, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void firstValueColumnSorting(By table, By tablePaginationBy, String columnLabel, Table.WhatDataType dataType, Table.WhatTypeSort sortingType) throws Exception {
        Table t = new Table.Builder(table)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(tablePaginationBy);
        String sortIndicatorAttributeVal;
        if (sortingType == Table.WhatTypeSort.DESCENDING) {
            sortIndicatorAttributeVal = Table.tableSortIndAttributeDsc;
        } else sortIndicatorAttributeVal = Table.tableSortIndAttributeAsc;
        t.assertFirstValueInColumnSorting(columnLabel, dataType, sortingType,
                "class", sortIndicatorAttributeVal, AutomationData.WAIT_TIME_30S);
    }

    @Override
    public void firstValueNoNickNameColumnSorting(By table, By tablePaginationBy, String columnLabel, Table.WhatDataType dataType, Table.WhatTypeSort sortingType) throws Exception {
        Table t = new Table.Builder(table)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(tablePaginationBy);
        String sortIndicatorAttributeVal;
        if (sortingType == Table.WhatTypeSort.DESCENDING) {
            sortIndicatorAttributeVal = Table.tableSortIndAttributeDsc;
        } else sortIndicatorAttributeVal = Table.tableSortIndAttributeAsc;
        t.assertFirstValueNoNickNameInColumnSorting(columnLabel, dataType, sortingType,
                "class", sortIndicatorAttributeVal, AutomationData.WAIT_TIME_30S);
    }

    @Override
    public void checkPrintElementOnScreen(By printLocatorBy) throws Exception {
        Logger.logComment("Checking that Print Icon is seen on the Web Screen");
        waitForElementToLoadBy(printLocatorBy,AutomationData.WAIT_TIME_10S);
    }

    @Override
    public void checkImageElementOnScreen(By imageLocatorBy) throws Exception {
        Logger.logComment("Checking that Illustrator Image is seen on the Web Screen");
        waitForElementToLoadBy(imageLocatorBy,AutomationData.WAIT_TIME_10S);
    }

    @Override
    public void enterValueInNumericTypeInputBox(By inputBoxBy, String inputStr) throws Exception {
        waitForElementToLoadBy(inputBoxBy,AutomationData.WAIT_TIME_60S);
        WebElement input = findElementBy(inputBoxBy);
        if (input.getText().length() > 0) {
            input.clear();
        }
        input.click();
        for (char c : inputStr.toCharArray()) {
            input.sendKeys(String.valueOf(c));
        }
    }

    @Override
    public void clickYesButtonOnPopup() throws Exception{
        throw new Exception("Not yet implemented for Web!!!");
    }
    @Override
    public void clickNoButtonOnPopup() throws Exception{
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void openSettingsTurnOnPasscode() throws Exception{
        throw new Exception("Not yet implemented for Web!!!");
    }
    @Override
    public void openSettingsTurnOffPasscode() throws Exception{
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void disableBmoAppFaceID() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void clickExitWebPage() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void clickYesLeave() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void verifyPageTitle(String expectedPageTitle) throws Exception {
        Logger.logComment(String.format("Verifying '%s' page title", expectedPageTitle));
        String actualPageTitle = replaceNBSP(getDriver().getTitle()).trim();
        expectedPageTitle = replaceNBSP(expectedPageTitle).trim();
        Assert.assertEquals(expectedPageTitle, actualPageTitle, String.format(
                "Expected page title '%s' is not matching with actual page title '%s'", expectedPageTitle, actualPageTitle));
    }
}
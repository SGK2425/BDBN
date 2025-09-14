/**
 * RGMT related common methods to be defined in here. Created by Aydin Mustafayev - 26th August 2022
 */
package com.quantum.steps.ui.rgmt.transferHistory;
import java.util.ArrayList;
import java.util.Collections;

import org.openqa.selenium.By;
import org.testng.Assert;

import com.quantum.interfaces.RGMTHistoryInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Table;
public abstract class RGMTHistoryBase extends PageObject_Base implements RGMTHistoryInterface {
	private static final By RGMTDateHeadingColumnXpath = By.xpath(String.format("//app-rgmt-transfer-history//table//th//span[contains(text(),'%s')]", LocaleWeb.RGMT.rgmtDateLabel));
	public static final By RGMTHistoryTableXpath = By.xpath("//app-rgmt-transfer-history//table[contains(@id,'fdc-table')]");
	public static final By RGMTHistoryTableRowXpath = By.xpath("//app-rgmt-transfer-history//table[contains(@id,'fdc-table')]/tbody/tr");
	private static final By RGMTHistoryPaginationSectionXpath = By.xpath("//app-rgmt-transfer-history//fdc-pagination");

	@Override
	public void verifyColumnsRGMTHistoryTableOnRGMT() throws Exception {
		waitForAnElementPresenceToBeLocatedBy(RGMTDateHeadingColumnXpath, AutomationData.WAIT_TIME_60S);
		Table t = new Table.Builder(RGMTHistoryTableXpath)
				.withHeaderColumns(GlobalsWeb.tableHeader)
				.withBody(GlobalsWeb.tableBody)
				.withBodyRows(GlobalsWeb.tableRows)
				.withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
				.withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
				.withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
				.build();
		ArrayList<String> columnsList = new ArrayList<>(Collections.emptyList());
		columnsList.add(LocaleWeb.RGMT.rgmtDateLabel);
		columnsList.add(LocaleWeb.RGMT.rgmtHistoryContactLabel);
		columnsList.add(LocaleWeb.RGMT.rgmtAmountLabel);
		columnsList.add(LocaleWeb.RGMT.rgmtStatusLabel);
		for (String column : columnsList) {
			int colIndex = t.getColumnIndexFromHeader(column);
			Logger.logComment(String.format("Verifying '%s' column presence", column));
			Assert.assertTrue(colIndex >= 0, String.format("'%s' column expected in the Global transfer history Table not found", column));
		}
	}

	@Override
	public void verifyDefaultSortingRGMTHistoryTableOnRGMT() throws Exception {
		waitForAnElementPresenceToBeLocatedBy(RGMTHistoryTableXpath, AutomationData.WAIT_TIME_60S);
		waitForAnElementPresenceToBeLocatedBy(RGMTHistoryTableRowXpath, AutomationData.WAIT_TIME_60S);
		Table t = new Table.Builder(RGMTHistoryTableXpath)
				.withHeaderColumns(GlobalsWeb.tableHeader)
				.withBody(GlobalsWeb.tableBody)
				.withBodyRows(GlobalsWeb.tableRows)
				.withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
				.withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
				.withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
				.build();
		t.setPaginationSection(RGMTHistoryPaginationSectionXpath);
		t.assertDefaultSorting(LocaleWeb.RGMT.rgmtDateLabel, Table.WhatDataType.DATE, "class",Table.tableSortIndAttributeDsc, AutomationData.WAIT_TIME_20S);
	}

	@Override
	public void verifyAscSortDateOnRGMTHistoryTable() throws Exception {
		common.columnSorting(RGMTHistoryTableXpath, RGMTHistoryPaginationSectionXpath, LocaleWeb.RGMT.rgmtDateLabel, Table.WhatDataType.DATE, Table.WhatTypeSort.ASCENDING);
	}

	@Override
	public void verifyDscSortDateOnRGMTHistoryTable() throws Exception {
		common.columnSorting(RGMTHistoryTableXpath, RGMTHistoryPaginationSectionXpath, LocaleWeb.RGMT.rgmtDateLabel, Table.WhatDataType.DATE, Table.WhatTypeSort.DESCENDING);
	}

	@Override
	public void verifyAscSortContactOnRGMTHistoryTable() throws Exception {
		common.columnSorting(RGMTHistoryTableXpath, RGMTHistoryPaginationSectionXpath, LocaleWeb.RGMT.rgmtHistoryContactLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING);
	}

	@Override
	public void verifyDscSortContactOnRGMTHistoryTable() throws Exception {
		common.columnSorting(RGMTHistoryTableXpath, RGMTHistoryPaginationSectionXpath, LocaleWeb.RGMT.rgmtHistoryContactLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING);
	}

	@Override
	public void verifyAscSortAmountOnRGMTHistoryTable() throws Exception{
		common.columnRGMSortAmount(RGMTHistoryTableXpath, RGMTHistoryPaginationSectionXpath, LocaleWeb.RGMT.rgmtAmountLabel, Table.WhatDataType.INTEGER, Table.WhatTypeSort.ASCENDING);
	}

	@Override
	public void verifyDscSortAmountOnRGMTHistoryTable() throws Exception {
		common.columnRGMSortAmount(RGMTHistoryTableXpath, RGMTHistoryPaginationSectionXpath, LocaleWeb.RGMT.rgmtAmountLabel, Table.WhatDataType.INTEGER, Table.WhatTypeSort.DESCENDING);
	}

	@Override
	public void verifyAscSortStatusOnRGMTHistoryTable() throws Exception {
		common.columnSorting(RGMTHistoryTableXpath, RGMTHistoryPaginationSectionXpath, LocaleWeb.RGMT.rgmtStatusLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING);
	}

	@Override
	public void verifyDscSortStatusOnRGMTHistoryTable() throws Exception {
		common.columnSorting(RGMTHistoryTableXpath, RGMTHistoryPaginationSectionXpath, LocaleWeb.RGMT.rgmtStatusLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING);
	}
}
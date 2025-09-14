package com.quantum.steps.ui.manageProfile.accountDocuments;

import com.quantum.interfaces.EDocumentsInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Table;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;

import java.util.Arrays;
import java.util.List;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

public abstract class EDocumentsBase extends PageObject_Base implements EDocumentsInterface {


    private static final By eDocumentsPage = By.xpath("//*[@class='content']");
    private static final By eDocumentsPageBreadCrumb = By.xpath(".//*[@slot='breadcrumb']");
    private static final By eDocumentsPageTitleView = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.EDocuments.eDocumentsPageTitleViewTXT));
    private static final By eDocumentsPageTitleFor = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.EDocuments.eDocumentsPageTitleForTXT));
    private static final By eDocumentsPageTitleAgreements = By.id("edocuments-banking-agreements-link-id");
    private static final By eDocumentsPageTitleAgreements1 = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.EDocuments.eDocumentsPageTitleAgreements1TXT));
    private static final By eDocumentsPageDropDownLabel = By.xpath(".//label");

    private static final By eDocumentsPageDropDownBy = By.xpath(".//fdc-dropdown");
    private static final By eDocumentsPageDropDownSelect = By.xpath(".//select");

    @Override
    public void verifyEDocumentsPageHeader() throws Exception {
        WebElement breadCrumb = getElementChainedByAndTime(this.eDocumentsPage, this.eDocumentsPageBreadCrumb, AutomationData.WAIT_TIME_3S);
        WebElement pageTitleView = getElementChainedByAndTime(this.eDocumentsPage, this.eDocumentsPageTitleView, AutomationData.WAIT_TIME_3S);
        WebElement pageTitleFor = getElementChainedByAndTime(this.eDocumentsPage, this.eDocumentsPageTitleFor, AutomationData.WAIT_TIME_3S);
        WebElement pageTitleAgreements = getElementChainedByAndTime(this.eDocumentsPage, this.eDocumentsPageTitleAgreements, AutomationData.WAIT_TIME_3S);
        WebElement pageTitleAgreements1 = getElementChainedByAndTime(this.eDocumentsPage, this.eDocumentsPageTitleAgreements1, AutomationData.WAIT_TIME_3S);
        WebElement pageLabel = getElementChainedByAndTime(this.eDocumentsPage, this.eDocumentsPageDropDownLabel, AutomationData.WAIT_TIME_3S);

        verifyInnerText(breadCrumb, LocaleWeb.EDocuments.profileSettingsTXT);
        verifyInnerText(pageTitleView, LocaleWeb.EDocuments.eDocumentsPageTitleViewTXT);
        verifyInnerText(pageTitleFor, LocaleWeb.EDocuments.eDocumentsPageTitleForTXT);
        verifyInnerText(pageTitleAgreements, LocaleWeb.EDocuments.eDocumentsPageTitleAgreementsTXT);
        verifyInnerText(pageTitleAgreements1, LocaleWeb.EDocuments.eDocumentsPageTitleAgreements1TXT);
        verifyInnerText(pageLabel, LocaleWeb.EDocuments.dropDownLabelTXT);

        List<String> edocDropValues = common.getDropDownValues(
                new ByChained(this.eDocumentsPage, this.eDocumentsPageDropDownBy, this.eDocumentsPageDropDownSelect),
                AutomationData.WAIT_TIME_3S);
        List<String> expectedValues = Arrays.asList(LocaleWeb.EDocuments.dropDownValues);
        for (int i = 0; i < edocDropValues.size(); i++) {
            assertThat(edocDropValues.get(i).replaceAll(" ", ""),
                    is(equalTo((expectedValues.get(i).replaceAll(" ", "")))));
        }
    }

    @Override
    public void verifyEDocumentsPageTable() throws Exception {
        Table edocsTable = new Table.Builder(GlobalsWeb.table)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();

        List<String> edocsTableHeader = edocsTable.getTableHeader(AutomationData.WAIT_TIME_3S);
        assertThat(edocsTableHeader, is(equalTo(Arrays.asList(LocaleWeb.EDocuments.eDocsTableHeaderLabels))));

        //default Sorting
        edocsTable.assertDefaultSorting(Arrays.asList(LocaleWeb.EDocuments.eDocsTableHeaderLabels).get(3), Table.WhatDataType.DATE, "class",
                Table.tableSortIndAttributeDsc, AutomationData.WAIT_TIME_5S);

        //initial Sorting
        edocsTable.assertInitialSorting(Arrays.asList(LocaleWeb.EDocuments.eDocsTableHeaderLabels).get(0), Table.WhatDataType.STRING, "class",
                Table.tableSortIndAttributeAsc, AutomationData.WAIT_TIME_5S);

        //assert column sorting ( date / docs)
        edocsTable.assertColumnSorting(
                Arrays.asList(LocaleWeb.EDocuments.eDocsTableHeaderLabels).get(3),
                Table.WhatDataType.DATE,
                Table.WhatTypeSort.DESCENDING,
                "class",
                Table.tableSortIndAttributeDsc,
                20,
                AutomationData.WAIT_TIME_5S);
        edocsTable.assertColumnSorting(
                Arrays.asList(LocaleWeb.EDocuments.eDocsTableHeaderLabels).get(3),
                Table.WhatDataType.DATE,
                Table.WhatTypeSort.ASCENDING,
                "class",
                Table.tableSortIndAttributeAsc,
                50,
                AutomationData.WAIT_TIME_5S);
        edocsTable.assertColumnSorting(
                Arrays.asList(LocaleWeb.EDocuments.eDocsTableHeaderLabels).get(3),
                Table.WhatDataType.DATE,
                Table.WhatTypeSort.ASCENDING,
                "class",
                Table.tableSortIndAttributeAsc,
                100,
                AutomationData.WAIT_TIME_5S);

        edocsTable.assertColumnSorting(
                Arrays.asList(LocaleWeb.EDocuments.eDocsTableHeaderLabels).get(0),
                Table.WhatDataType.STRING,
                Table.WhatTypeSort.DESCENDING,
                "class",
                Table.tableSortIndAttributeDsc,
                20,
                AutomationData.WAIT_TIME_5S);
        edocsTable.assertColumnSorting(
                Arrays.asList(LocaleWeb.EDocuments.eDocsTableHeaderLabels).get(0),
                Table.WhatDataType.STRING,
                Table.WhatTypeSort.DESCENDING,
                "class",
                Table.tableSortIndAttributeDsc,
                100,
                AutomationData.WAIT_TIME_5S);
        edocsTable.assertColumnSorting(
                Arrays.asList(LocaleWeb.EDocuments.eDocsTableHeaderLabels).get(0),
                Table.WhatDataType.STRING,
                Table.WhatTypeSort.ASCENDING,
                "class",
                Table.tableSortIndAttributeAsc,
                50,
                AutomationData.WAIT_TIME_5S);

    }

    @Override
    public void verifyAgreementsPlanFeePageUrl() throws Exception {
        WebElement pageTitleAgreements = getElementChainedByAndTime(this.eDocumentsPage, this.eDocumentsPageTitleAgreements, AutomationData.WAIT_TIME_3S);
        pageTitleAgreements.click();
        verifyLinkOnNewWindow(LocaleWeb.EDocuments.pageFeeAgreementURLTXT);
    }
}

package com.quantum.steps.ui.globals.freddy;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.utils.CustomExpectedConditions;
import org.apache.commons.lang3.StringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

import static com.quantum.locale.LocaleBase.isEnglish;
import static com.quantum.locale.LocaleBase.isFrench;
import static org.testng.Assert.*;

public class Table extends PageObject_Base {
    private By tableLocator;
    private By tableHeaderColsLocator;
    private By tableBodyLocator;
    private By tableRowsLocator;
    private String tableDescriptionColumnName;
    private By tableHeaderColSortIconAttribute;
    private By tableEmptyBodyLocator;
    private By footer = By.id("fn-legal");
    private By pendingHeader = By.xpath(String.format("//div[@class='scrollbar xl-screen']//div[text()='%s']", LocaleWeb.OverviewPage.pendingHeaderTxt));
    private By dataLink = By.xpath(".//a");
    private By rows = By.xpath(".//tr");
    private By groupBy = By.xpath(".//th[@scope='rowgroup']");
    int headerOffset = 79;
    private String englishTrxSplitter = "of ";
    private String frenchTrxSplitter = "de ";
    private final By emptyTitle = By.xpath(".//*[contains(@class,'fdc-subtitle1')]");
    private final By emptySubTitle = By.xpath(".//*[contains(@class,'fdc-body1 regular')]");

    public By pendingRows = By.xpath("//tbody/tr");
    // pagination area
    public By paginationSection = By.xpath("//fdc-pagination"); // parent locator

    private By previousSpan = By.xpath(".//*[@class='hide-sm ng-star-inserted' and " +
            String.format("contains(text(),'%s')]", LocaleWeb.Table.previousBtnTxt));
    private By nextSpan = By.xpath(".//*[@class='hide-sm ng-star-inserted' and " +
            String.format("contains(text(),'%s')]", LocaleWeb.Table.nextBtnTxt));

    private By previousBTN = By.xpath(".//*[@class='hide-sm ng-star-inserted' and " +
            String.format("contains(text(),'%s')]", LocaleWeb.Table.previousBtnTxt) + "//ancestor::button");
    public By nextBTN = By.xpath(".//*[@class='hide-sm ng-star-inserted' and " +
            String.format("contains(text(),'%s')]", LocaleWeb.Table.nextBtnTxt) + "//ancestor::button");

    private By selectRowsPerPage = By.xpath(".//*[contains(@id,'rows-per-page')]");
    private By numbersOfLastPage = By.xpath(".//*[@class='fdc-subtitle2 ng-star-inserted']");

    private By numberOfTransactions = By.xpath(".//*[@class='fdc-body2 pagination-range-label']");
    //Current Default Value selected on the Table for Pagination is set to 20
    //Pagination Button and Drop down are enabled post this limit is reached
    int defaultRowsPerTable = 20;

    //In case multiple Table component are seen on the page like Transfer History and Upcoming Transfers
    //Unique Pagination component needs to set
    public void setPaginationSection(By paginationSection) {
        this.paginationSection = paginationSection;
    }

    public enum WhatTypeSort {
        DEFAULT,
        INITIAL,
        ASCENDING,
        DESCENDING,
    }

    public enum WhatDataType {
        STRING,
        INTEGER,
        DATE,
        FREQUENCY
    }

    public static String tableSortIndAttributeAsc = "sorttable_sortfwdind";
    public static String tableSortIndAttributeDsc = "sorttable_sortrevind";

    private static final Map<String, Integer> frequency;

    static {
        Map<String, Integer> aMap = new HashMap<>();
        aMap.put(LocaleWeb.Frequency.freqOnce, 1);
        aMap.put(LocaleWeb.Frequency.freqEveryDay, 2);
        aMap.put(LocaleWeb.Frequency.freqEveryWeek, 3);
        aMap.put(LocaleWeb.Frequency.freqEvery2Weeks, 4);
        aMap.put(LocaleWeb.Frequency.freqEveryMonth, 5);
        aMap.put(LocaleWeb.Frequency.freqEvery2Months, 6);
        aMap.put(LocaleWeb.Frequency.freqEvery3Months, 7);
        aMap.put(LocaleWeb.Frequency.freqEvery6Months, 8);
        aMap.put(LocaleWeb.Frequency.freqOnceAYear, 9);
        //TODO Once BDBN-3643, BDBN-4423 are fixed, the below values should be removed
        //Issue is only in FRENCH
        aMap.put("Aux deux semaines", 4);
        aMap.put("Chaque mois", 5);
        frequency = Collections.unmodifiableMap(aMap);
    }


    /**
     * using builder pattern because lots of params used for table constructor and we are creating
     * a fluent way of constructing table, providing an intuitive way of passing locators.
     * see steps on how this will be constructed
     */
    public static class Builder {
        private By tableLocator;
        private By tableHeaderColsLocator;
        private By tableBodyLocator;
        private By tableRowsLocator;
        private String tableDescriptionColumnName;
        private By tableHeaderColSortIconAttribute;
        private By tableEmptyBodyLocator;

        public Builder(By tableLocator) {
            this.tableLocator = tableLocator;
        }

        public Builder withHeaderColumns(By tableHeaderColsLocator) {
            this.tableHeaderColsLocator = tableHeaderColsLocator;
            return this;
        }

        public Builder withBody(By tableBodyLocator) {
            this.tableBodyLocator = tableBodyLocator;
            return this;
        }

        public Builder withBodyRows(By tableRowsLocator) {
            this.tableRowsLocator = tableRowsLocator;
            return this;
        }

        public Builder withDescriptionColName(String tableDescriptionColumnName) {
            this.tableDescriptionColumnName = tableDescriptionColumnName;
            return this;
        }

        public Builder withHeaderColSortingIconAttribute(By tableHeaderColSortIconAttribute) {
            this.tableHeaderColSortIconAttribute = tableHeaderColSortIconAttribute;
            return this;
        }

        public Builder withEmptyBody(By tableEmptyBodyLocator) {
            this.tableEmptyBodyLocator = tableEmptyBodyLocator;
            return this;
        }


        public Table build() {
            Table table = new Table();
            table.tableLocator = this.tableLocator;
            table.tableHeaderColsLocator = this.tableHeaderColsLocator;
            table.tableBodyLocator = this.tableBodyLocator;
            table.tableRowsLocator = this.tableRowsLocator;
            table.tableDescriptionColumnName = this.tableDescriptionColumnName;
            table.tableHeaderColSortIconAttribute = this.tableHeaderColSortIconAttribute;
            table.tableEmptyBodyLocator = this.tableEmptyBodyLocator;
            return table;
        }
    }

    private Table() {
    }

    /**
     * Frequency class to implement sorting on frequency
     */
    class Frequency {
        private String frequency;
        private int order;

        public String getFrequency() {
            return frequency;
        }

        public void setFrequency(String frequency) {
            this.frequency = frequency;
        }

        public int getOrder() {
            return order;
        }

        public void setOrder(int order) {
            this.order = order;
        }
    }

    /**
     * check if a table is empty based on the locators from constructor
     *
     * @param secsToTimeout - Timeout
     * @return Table empty true/false
     */
    public Boolean isEmptyTable(boolean isFromFiltering, int secsToTimeout) {
        boolean isEmpty;
        //Transaction Table Hack - The table component itself is not shown
        try {
            waitForAnElementPresenceToBeLocatedBy(this.tableLocator, secsToTimeout);
        } catch (Exception e) {
            Logger.logAction(String.format("Table '%s' component itself is not seen, Transaction table seems to be empty", this.tableLocator));
            return true;
        }
        try {
            isEmpty = getElementsChainedByAndTime(this.tableLocator, this.tableEmptyBodyLocator, secsToTimeout).size() != 0;
            // try again since first time is empty table on screen which is populated after that
            if (isEmpty) {
                isEmpty = getElementsChainedByAndTime(this.tableLocator, this.tableEmptyBodyLocator, secsToTimeout).size() != 0;
                if (isFromFiltering) {
                    String tableTitle = getElementChainedByAndTime(this.tableLocator, this.emptyTitle, secsToTimeout).getAttribute("innerText");
                    String tableSubTitle = getElementChainedByAndTime(this.tableLocator, this.emptySubTitle, secsToTimeout).getAttribute("innerText");
                    assertEquals(tableTitle, LocaleWeb.Table.emptyTitleFiltering, "Check if empty title is the one expected");
                    assertEquals(tableSubTitle, LocaleWeb.Table.emptySubTitleFiltering, "Check if empty subtitle is the one expected");
                } else {
                    String tableTitle = getElementChainedByAndTime(this.tableLocator, this.emptyTitle, secsToTimeout).getAttribute("innerText");
                    String tableSubTitle = getElementChainedByAndTime(this.tableLocator, this.emptySubTitle, secsToTimeout).getAttribute("innerText");
                    assertEquals(tableTitle, LocaleWeb.Table.emptyTitleDefault, "Check if empty title is the one expected");
                    assertEquals(tableSubTitle, LocaleWeb.Table.emptySubTitleDefault, "Check if empty subtitle is the one expected");
                }
            }
        } catch (Exception e) {
            isEmpty = false;
            Logger.logAction(String.format("Table '%s' not empty", this.tableLocator));
        }
        return isEmpty;
    }


    /**
     * List of table columns name
     *
     * @param secsToTimeout - Timeout
     * @return
     * @throws Exception
     */
    public List<String> getTableHeader(int secsToTimeout) throws Exception {
        List<String> tableHeader = new ArrayList<>();
        waitForAnElementPresenceToBeLocatedBy(this.tableLocator, secsToTimeout);
        scrollToElement(findElementBy(new ByChained(this.tableLocator, this.tableHeaderColsLocator)));
        waitForElementToLoadBy(this.tableLocator, secsToTimeout);
        List<WebElement> headerCols = getElementsChainedByAndTime(this.tableLocator, this.tableHeaderColsLocator, secsToTimeout);
        headerCols.forEach(col -> tableHeader.add(col.getAttribute("innerText")));
        return tableHeader;
    }

    /**
     * asses if button is present  based on rule applied (from how many lines upward or to bottom of the page)
     * how many lines is the rule that ap
     *
     * @param scrollToTopButton - button By locator
     * @param scrollToBottom    - "true" or "false" string - "true" if needs to scroll to footer to reveal button or "false"
     *                          if needs to scroll upwards from howManyLines
     * @param howManyLinesRule  - from which table line needs to scroll upward and for tables with how many lines this rule apply
     * @param secsToTimeout
     * @return
     * @throws Exception
     */
    public Boolean checkScrollUpButton(By scrollToTopButton, String scrollToBottom, int howManyLinesRule, int secsToTimeout) throws Exception {
        boolean isButtonPresent = false;
        List<WebElement> tableRows = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, this.tableRowsLocator));
        if (tableRows.size() > howManyLinesRule) {
            switch (scrollToBottom) {
                // scroll from line 20 up to see if button is there
                case "false":
                    for (int i = howManyLinesRule; i > 0; i--) {
                        if (!isButtonPresent) {
                            scrollToElement(tableRows.get(i));
                            isButtonPresent = isElementExistsOnScreenBy(scrollToTopButton, secsToTimeout);
                        }
                    }
                    assertTrue(isButtonPresent, String.format("Check if scrollUp button is present for table with > %s rows when user scroll up from line %s", this.defaultRowsPerTable, this.defaultRowsPerTable));
                    break;
                // scroll to footer to see if button is there
                case "true":
                    scrollToElement(tableRows.get(tableRows.size() - 1));
                    scrollToElement(findElementBy(this.footer));
                    isButtonPresent = isElementExistsOnScreenBy(scrollToTopButton, secsToTimeout);
                    assertTrue(isButtonPresent, String.format("Check if scrollUp button is present for table with > %s rows when user scroll to bottom", this.defaultRowsPerTable));
                    break;
            }
        } else {
            assertFalse(isButtonPresent, String.format("Check if scrollUp button is not present for table with <= %s rows", this.defaultRowsPerTable));
        }
        return isButtonPresent;
    }


    /**
     * scroll to top for rule applied (from how many lines upward or to bottom of the page) to reveal scroll button
     *
     * @param scrollToTopButton - button By locator
     * @param scrollToBottom    - "true" or "false" string - "true" if needs to scroll to footer to revel button or "false"
     *                          if needs to scroll upwards form howManyLines
     * @param howManyLinesRule  - from which table line needs to scroll upward and for tables with how many lines this rule apply
     * @param secsToTimeout
     * @throws Exception
     */
    public void scrollToTopOfTable(By scrollToTopButton, String scrollToBottom, int howManyLinesRule, int secsToTimeout) throws Exception {
        boolean isOnTop = false;
        if (checkScrollUpButton(scrollToTopButton, scrollToBottom, howManyLinesRule, secsToTimeout)) {
            try {
                WebElement scrollButton = findElementByAndTime(scrollToTopButton, secsToTimeout);
                scrollButton.click();
                CustomExpectedConditions cec = new CustomExpectedConditions(getDriver(), secsToTimeout);
                cec.waitForElementToBeOnViewportWithOffset(this.tableHeaderColsLocator, headerOffset, true);
                isOnTop = true;
            } catch (Exception e) {
                isOnTop = false;
                e.printStackTrace();
            }
            assertTrue(isOnTop, "Check if table is on top of viewport");
        }
    }


    /**
     * assert if default sorting is present based on column- always transaction date date - with Filtering
     *
     * @param headColumnToCheckSorting
     * @param whatDataType
     * @param sortIndicatorAttribute
     * @param sortIndicatorAttributeValue
     * @param secsToTimeout
     * @throws Exception
     */
    public void assertDefaultSorting(String headColumnToCheckSorting, WhatDataType whatDataType, String sortIndicatorAttribute,
                                     String sortIndicatorAttributeValue, int secsToTimeout) throws Exception {
        String attrFromScreen = "";
        WebElement sortIcon = null;
        scrollToElement(findElementBy(new ByChained(this.tableLocator, this.tableHeaderColsLocator)));

        WhatTypeSort sortType = getInitialSortType(whatDataType);
        List<String> dataFromTable = new ArrayList<>();
        Boolean isDescrCol = headColumnToCheckSorting.equals(this.tableDescriptionColumnName);
        List<String> pendingData = new ArrayList<>();
        List<String> postedData = new ArrayList<>();
        boolean nextDisabled, onlyOnePage = false;
        List<WebElement> tableDescriptionValues = null;
        WebElement nextBtn = null;
        WebElement previousBtn = null;

        int colIndex = getColumnIndexFromHeader(WhatTypeSort.DEFAULT, headColumnToCheckSorting, "", "", secsToTimeout);

        //check again sort indicator
        sortIcon = getElementChainedByAndTime(this.tableLocator, this.tableHeaderColSortIconAttribute, secsToTimeout);
        attrFromScreen = sortIcon.getAttribute(sortIndicatorAttribute);
        assertTrue(attrFromScreen.contains(sortIndicatorAttributeValue), "Checking sort icon indicator from screen - in assertDefaultSorting()");

        List<WebElement> tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
        if (!isDescrCol) {
            int descriptionIndex = getColumnIndexFromHeader(this.tableDescriptionColumnName);
            tableDescriptionValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", descriptionIndex + 1))));
        } else {
            tableDescriptionValues = tableColValues;
        }
        // get total number pf transactions from screen
        scrollToElement(new ByChained(this.paginationSection, this.numberOfTransactions));
        String totalTrx = getElementChainedByAndTime(this.paginationSection, this.numberOfTransactions, secsToTimeout)
                .getAttribute("innerText");
        String[] totalTrxNumber = new String[]{};
        if (isEnglish()) {
            totalTrxNumber = totalTrx.split(this.englishTrxSplitter);
        } else {
            totalTrxNumber = totalTrx.split(this.frenchTrxSplitter);
        }
        int numberOfTransactions = Integer.parseInt(totalTrxNumber[1]);

        if (numberOfTransactions <= this.defaultRowsPerTable) {
            try {
                previousBtn = getElementChainedByAndTime(this.paginationSection, this.previousBTN, AutomationData.WAIT_TIME_5S);
            } catch (Exception e) {
                assertNull(previousBtn, "check if previous button is not present on screen");
            }
            try {
                nextBtn = getElementChainedByAndTime(this.paginationSection, this.nextBTN, AutomationData.WAIT_TIME_5S);
            } catch (Exception e) {
                assertNull(nextBtn, "check if next button is not present on screen");
            }

            // scroll back to start reading transactions
            scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));
            tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
            for (int i = 0; i < tableColValues.size(); i++) {
                String colData;
                if (tableColValues.get(i).findElements(dataLink).isEmpty()) {
                    colData = tableColValues.get(i).getAttribute("innerText").trim();
                } else {
                    colData = tableColValues.get(i).getAttribute("innerText").trim().split("\n")[0];
                }
                // adding table locator since on emt history table, it has app transaction,send.receive and request 4 tables
                List pendingRowCount = findElementsBy(new ByChained(this.tableLocator, this.pendingRows));
                int pendingRowsSize = pendingRowCount.size();
                dataFromTable.add(colData);
                if (pendingRowsSize > 0) {
                    if (i < pendingRowsSize) {
                        pendingData.add(colData);
                    } else {
                        postedData.add(colData);
                    }
                } else {
                    postedData.add(colData);
                }
            }
        } else {
            scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));
            tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
            scrollToElement(new ByChained(this.paginationSection, this.nextBTN));
            nextBtn = getElementChainedByAndTime(this.paginationSection, this.nextBTN, secsToTimeout);
            // check if it is only one page
            if (numberOfTransactions <= this.defaultRowsPerTable) {
                // assert user is in first page and only one page
                onlyOnePage = true;
                assertTrue(nextBtn.getAttribute("disabled") != null, "check if first page is active for one page only");
            } else {
                // assert user is in first page and multiple pages
                assertTrue(nextBtn.getAttribute("disabled") == null, "check if first page is active for multiple pages");
            }
            scrollToElement(new ByChained(this.paginationSection, this.previousBTN));
            // check first page
            previousBtn = getElementChainedByAndTime(this.paginationSection, this.previousBTN, secsToTimeout);
            assertTrue(previousBtn.getAttribute("disabled") != null, "check if first page is active");

            nextDisabled = nextBtn.getAttribute("disable") != null;

            int pageNumber = 0;
            while (!nextDisabled || onlyOnePage) {
                onlyOnePage = false;

                for (int i = 0; i < tableColValues.size(); i++) {
                    String colData;
                    if (tableColValues.get(i).findElements(dataLink).isEmpty()) {
                        colData = tableColValues.get(i).getAttribute("innerText").trim();
                    } else {
                        colData = tableColValues.get(i).getAttribute("innerText").trim().split("\n")[0];
                    }
                    List pendingRowCount = findElementsBy(new ByChained(this.tableLocator,pendingRows));
                    int pendingRowsSize = pendingRowCount.size();
                    dataFromTable.add(colData);
                    if (pendingRowsSize > 0) {
                        if (i < pendingRowsSize) {
                            pendingData.add(colData);
                        } else {
                            postedData.add(colData);
                        }
                    } else {
                        postedData.add(colData);
                    }
                }
                // check pagination logic after each page and the last page
                scrollToElement(new ByChained(this.paginationSection, this.nextBTN));
                nextBtn = getElementChainedByAndTime(this.paginationSection, this.nextBTN, secsToTimeout);

                nextDisabled = nextBtn.getAttribute("disabled") != null;
                if (nextDisabled) {
                    if (onlyOnePage) {
                        /// check if only one page
                        assertTrue(tableColValues.size() <= this.defaultRowsPerTable, "check if rows per page are proper (only one page)  in page: " + pageNumber + 1);
                        onlyOnePage = false;
                        assertEquals(numberOfTransactions, pendingData.size() + postedData.size(), "check total transaction number");
                        String lastPage = getElementChainedByAndTime(this.paginationSection, this.numbersOfLastPage, secsToTimeout).getAttribute("innerText");
                        assertEquals(Integer.parseInt(lastPage), pageNumber + 1, "check total number of pages");
                    } else {
                        assertEquals(numberOfTransactions, pendingData.size() + postedData.size(), "check total transaction number");
                        String lastPage = getElementChainedByAndTime(this.paginationSection, this.numbersOfLastPage, secsToTimeout).getAttribute("innerText");
                        assertEquals(Integer.parseInt(lastPage), pageNumber + 1, "check total number of pages");
                    }
                } else {
                    // check pagination logic for each page
                    pageNumber += 1;
                    assertEquals(pageNumber * this.defaultRowsPerTable, pendingData.size() + postedData.size(),
                            String.format("check if %s rows per page are present in page: %s", this.defaultRowsPerTable, pageNumber));
                    nextBtn.click();
                    scrollToElement(new ByChained(this.paginationSection, this.previousBTN));
                    // check if user is not in first page
                    previousBtn = getElementChainedByAndTime(this.paginationSection, this.previousBTN, secsToTimeout);
                    assertTrue(previousBtn.getAttribute("disabled") == null, "check if first page is active");

                    scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));

                    // reading again values from screen from new page
                    tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
                    if (!isDescrCol) {
                        int descriptionIndex = getColumnIndexFromHeader(this.tableDescriptionColumnName);
                        tableDescriptionValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", descriptionIndex + 1))));
                    } else {
                        tableDescriptionValues = tableColValues;
                    }
                }
            }
        }
        assertSorting(pendingData, postedData, dataFromTable, whatDataType, sortType);
    }

    /**
     * assert if initial sorting is present based on column dataType ( string, date, integer) and initial sort - with Filtering
     *
     * @param headColumnToCheckSorting
     * @param whatDataType
     * @param sortIndicatorAttribute
     * @param sortIndicatorAttributeValue
     * @param secsToTimeout
     * @throws Exception
     */
    public void assertInitialSorting(String headColumnToCheckSorting, WhatDataType whatDataType, String
            sortIndicatorAttribute,
                                     String sortIndicatorAttributeValue, int secsToTimeout) throws Exception {
        String attrFromScreen = "";
        WebElement sortIcon = null;
        scrollToElement(findElementBy(new ByChained(this.tableLocator, this.tableHeaderColsLocator)));
        waitForElementToLoadBy(this.tableLocator, secsToTimeout);
        List<String> dataFromTable = new ArrayList<>();
        WhatTypeSort sortType = getInitialSortType(whatDataType);
        Boolean isDescrCol = headColumnToCheckSorting.equals(this.tableDescriptionColumnName);
        List<String> pendingData = new ArrayList<>();
        List<String> postedData = new ArrayList<>();
        WebElement nextBtn = null;
        WebElement previousBtn = null;
        boolean nextDisabled, onlyOnePage = false;
        List<WebElement> tableDescriptionValues = null;
        int colIndex = getColumnIndexFromHeader(WhatTypeSort.INITIAL, headColumnToCheckSorting, sortIndicatorAttribute, sortIndicatorAttributeValue, secsToTimeout);
        //check again sort indicator
        sortIcon = getElementChainedByAndTime(this.tableLocator, this.tableHeaderColSortIconAttribute, secsToTimeout);
        attrFromScreen = sortIcon.getAttribute(sortIndicatorAttribute);
        assertTrue(attrFromScreen.contains(sortIndicatorAttributeValue), "Checking sort icon indicator from screen - in assertInitialSorting()");

        List<WebElement> tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
        if (!isDescrCol) {
            int descriptionIndex = getColumnIndexFromHeader(this.tableDescriptionColumnName);
            tableDescriptionValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", descriptionIndex + 1))));
        } else {
            tableDescriptionValues = tableColValues;
        }
        // get total number pf transactions from screen
        scrollToElement(new ByChained(this.paginationSection, this.numberOfTransactions));
        // get total number pf transactions from screen
        String totalTrx = getElementChainedByAndTime(this.paginationSection, this.numberOfTransactions, secsToTimeout)
                .getAttribute("innerText");
        String[] totalTrxNumber = new String[]{};
        if (isEnglish()) {
            totalTrxNumber = totalTrx.split(this.englishTrxSplitter);
        } else {
            totalTrxNumber = totalTrx.split(this.frenchTrxSplitter);
        }
        int numberOfTransactions = Integer.parseInt(totalTrxNumber[1]);
        if (numberOfTransactions <= this.defaultRowsPerTable) {
            try {
                previousBtn = getElementChainedByAndTime(this.paginationSection, this.previousBTN, AutomationData.WAIT_TIME_5S);
            } catch (Exception e) {
                assertNull(previousBtn, "check if previous button is not present on screen");
            }
            try {
                nextBtn = getElementChainedByAndTime(this.paginationSection, this.nextBTN, AutomationData.WAIT_TIME_5S);
            } catch (Exception e) {
                assertNull(nextBtn, "check if next button is not present on screen");
            }
            // scroll back to start reading transactions
            scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));
            tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
            for (int i = 0; i < tableColValues.size(); i++) {
                String colData = "";
                if (tableColValues.get(i).findElements(dataLink).isEmpty()) {
                    colData = tableColValues.get(i).getAttribute("innerText").trim().replaceAll("-\n","");
                } else {
                    colData = tableColValues.get(i).getAttribute("innerText").trim().split("\n")[0];
                }
                dataFromTable.add(colData);

                List<WebElement> pendingRowCount = findElementsBy(new ByChained(this.tableLocator,pendingRows));
                int pendingRowsSize = pendingRowCount.size();

                if (pendingRowsSize > 0) {
                    if (i < pendingRowsSize) {
                        pendingData.add(colData);
                    } else {
                        postedData.add(colData);
                    }
                } else {
                    postedData.add(colData);
                }
            }
        } else {
            scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));
            tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
            scrollToElement(new ByChained(this.paginationSection, this.nextBTN));
            nextBtn = getElementChainedByAndTime(this.paginationSection, this.nextBTN, secsToTimeout);
            // check if it is only one page
            if (numberOfTransactions <= this.defaultRowsPerTable) {
                // assert user is in first page and only one page
                onlyOnePage = true;
                assertTrue(nextBtn.getAttribute("disabled") != null, "check if first page is active for one page only");
            } else {
                // assert user is in first page and multiple pages
                assertTrue(nextBtn.getAttribute("disabled") == null, "check if first page is active for multiple pages");
            }
            scrollToElement(new ByChained(this.paginationSection, this.previousBTN));
            // check first page
            previousBtn = getElementChainedByAndTime(this.paginationSection, this.previousBTN, secsToTimeout);
            assertTrue(previousBtn.getAttribute("disabled") != null, "check if first page is active");

            nextDisabled = nextBtn.getAttribute("disable") != null;
            int pageNumber = 0;
            while (!nextDisabled || onlyOnePage) {
                onlyOnePage = false;
                for (int i = 0; i < tableColValues.size(); i++) {
                    String colData = "";
                    if (tableColValues.get(i).findElements(dataLink).isEmpty()) {
                        colData = tableColValues.get(i).getAttribute("innerText").trim().replaceAll("-\n","");
                    } else {
                        colData = tableColValues.get(i).getAttribute("innerText").trim().split("\n")[0];
                    }
                    dataFromTable.add(colData);
                    List<WebElement> pendingRowCount = findElementsBy(new ByChained(this.tableLocator,pendingRows));
                    int pendingRowsSize = pendingRowCount.size();
                    if (pendingRowsSize > 0) {
                        if (i < pendingRowsSize) {
                            pendingData.add(colData);
                        } else {
                            postedData.add(colData);
                        }
                    } else {
                        postedData.add(colData);
                    }
                }
                // check pagination logic after each page and the last page
                scrollToElement(new ByChained(this.paginationSection, this.nextBTN));
                nextBtn = getElementChainedByAndTime(this.paginationSection, this.nextBTN, secsToTimeout);
                nextDisabled = nextBtn.getAttribute("disabled") != null;
                if (nextDisabled) {
                    if (onlyOnePage) {
                        /// check if only one page
                        assertTrue(tableColValues.size() <= this.defaultRowsPerTable, "check if rows per page are proper (only one page)  in page: " + pageNumber + 1);
                        onlyOnePage = false;
                        assertEquals(numberOfTransactions, pendingData.size() + postedData.size(), "check total transaction number");
                        String lastPage = getElementChainedByAndTime(this.paginationSection, this.numbersOfLastPage, secsToTimeout).getAttribute("innerText");
                        assertEquals(Integer.parseInt(lastPage), pageNumber + 1, "check total number of pages");
                    } else {
                        assertEquals(numberOfTransactions, pendingData.size() + postedData.size(), "check total transaction number");
                        String lastPage = getElementChainedByAndTime(this.paginationSection, this.numbersOfLastPage, secsToTimeout).getAttribute("innerText");
                        assertEquals(Integer.parseInt(lastPage), pageNumber + 1, "check total number of pages");
                    }
                } else {
                    // check pagination logic for each page
                    pageNumber += 1;
                    assertEquals(pageNumber * this.defaultRowsPerTable, pendingData.size() + postedData.size(), String.format("check if %s rows per page are present in page: %s", this.defaultRowsPerTable, pageNumber));
                    nextBtn.click();
                    scrollToElement(new ByChained(this.paginationSection, this.previousBTN));
                    // check if user is not in first page
                    previousBtn = getElementChainedByAndTime(this.paginationSection, this.previousBTN, secsToTimeout);
                    assertTrue(previousBtn.getAttribute("disabled") == null, "check if first page is active");
                    scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));
                    // reading again values from screen from new page
                    tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
                    if (!isDescrCol) {
                        int descriptionIndex = getColumnIndexFromHeader(this.tableDescriptionColumnName);
                        tableDescriptionValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", descriptionIndex + 1))));
                    } else {
                        tableDescriptionValues = tableColValues;
                    }
                }
            }
        }
        assertSorting(pendingData, postedData, dataFromTable, whatDataType, sortType);
    }


    /**
     * assert if sorting is present based on column , dataType ( string, date, integer) and sort type (ascending, descending)
     *
     * @param headColumnToCheckSorting
     * @param whatDataType
     * @param whatTypeSortingType
     * @param sortIndicatorAttribute
     * @param sortIndicatorAttributeValue
     * @param secsToTimeout
     * @throws Exception
     */
    public void assertColumnSorting(String headColumnToCheckSorting, WhatDataType whatDataType, WhatTypeSort
            whatTypeSortingType, String sortIndicatorAttribute,
                                    String sortIndicatorAttributeValue, int numbersOfRowsPerPage, int secsToTimeout) throws Exception {
        String attrFromScreen;
        WebElement sortIcon;
        this.defaultRowsPerTable = 20;
        scrollToElement(findElementBy(new ByChained(this.tableLocator, this.tableHeaderColsLocator)));
        waitForElementToLoadBy(this.tableLocator, secsToTimeout);
        boolean isDescrCol = headColumnToCheckSorting.equals(this.tableDescriptionColumnName);
        List<String> dataFromTable = new ArrayList<>();
        List<String> pendingData = new ArrayList<>();
        List<String> postedData = new ArrayList<>();
        WebElement nextBtn;
        WebElement previousBtn;
        boolean nextDisabled, onlyOnePage = false;
        int colIndex = getColumnIndexFromHeader(whatTypeSortingType, headColumnToCheckSorting, sortIndicatorAttribute, sortIndicatorAttributeValue, secsToTimeout);
        List<WebElement> tableDescriptionValues;
        // select rows per page
        scrollToElement(this.paginationSection);
        if (isElementExistsOnScreenBy(new ByChained(this.paginationSection, this.selectRowsPerPage)))
            selectRowsOnPage(numbersOfRowsPerPage, secsToTimeout);
        scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));
        //check again sort indicator
        sortIcon = getElementChainedByAndTime(this.tableLocator, this.tableHeaderColSortIconAttribute, secsToTimeout);
        attrFromScreen = sortIcon.getAttribute(sortIndicatorAttribute);
        assertTrue(attrFromScreen.contains(sortIndicatorAttributeValue), "Checking sort icon indicator from screen - in assertColumnSorting()");
        List<WebElement> tableColValues;
        tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
        if (!isDescrCol) {
            int descriptionIndex = getColumnIndexFromHeader(this.tableDescriptionColumnName);
            tableDescriptionValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", descriptionIndex + 1))));
        } else {
            tableDescriptionValues = tableColValues;
        }
        // get total number pf transactions from screen
        scrollToElement(new ByChained(this.paginationSection, this.numberOfTransactions));
        // get total number pf transactions from screen
        String totalTrx = getElementChainedByAndTime(this.paginationSection, this.numberOfTransactions, secsToTimeout)
                .getAttribute("innerText");
        String[] totalTrxNumber;
        if (isEnglish()) {
            totalTrxNumber = totalTrx.split(this.englishTrxSplitter);
        } else {
            totalTrxNumber = totalTrx.split(this.frenchTrxSplitter);
        }
        int numberOfTransactions = Integer.parseInt(totalTrxNumber[1]);
        if (numberOfTransactions <= this.defaultRowsPerTable) {
            // scroll back to start reading transactions
            scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));
            tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
            for (int i = 0; i < tableColValues.size(); i++) {
                String colData;
                if (tableColValues.get(i).findElements(dataLink).isEmpty()) {
                    colData = tableColValues.get(i).getAttribute("innerText").trim().replaceAll("-\n","");
                } else {
                    colData = tableColValues.get(i).getAttribute("innerText").trim().split("\n")[0];
                }
                List<WebElement> pendingRowCount = findElementsBy(new ByChained(this.tableLocator,pendingRows));
                int pendingRowsSize = pendingRowCount.size();
                dataFromTable.add(colData);
                if (pendingRowsSize > 0) {
                    if (i < pendingRowsSize) {
                        pendingData.add(colData);
                    } else {
                        postedData.add(colData);
                    }
                } else {
                    postedData.add(colData);
                }
            }
        } else {
            scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));
            tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
            scrollToElement(new ByChained(this.paginationSection, this.nextBTN));
            nextBtn = getElementChainedByAndTime(this.paginationSection, this.nextBTN, secsToTimeout);
            // check if it is only one page
            if (numberOfTransactions <= numbersOfRowsPerPage) {
                // assert user is in first page and only one page
                onlyOnePage = true;
            }
            scrollToElement(new ByChained(this.paginationSection, this.previousBTN));
            // check first page
            nextDisabled = nextBtn.getAttribute("disable") != null;
            int pageNumber = 0;
            while (!nextDisabled || onlyOnePage) {
                onlyOnePage = false;
                for (int i = 0; i < tableColValues.size(); i++) {
                    String colData;
                    if (tableColValues.get(i).findElements(dataLink).isEmpty()) {
                        colData = tableColValues.get(i).getAttribute("innerText").trim().replaceAll("-\n","");
                    } else {
                        colData = tableColValues.get(i).getAttribute("innerText").trim().split("\n")[0];
                    }
                    List<WebElement> pendingRowCount = findElementsBy(new ByChained(this.tableLocator,pendingRows));
                    int pendingRowsSize = pendingRowCount.size();
                    dataFromTable.add(colData);
                    if (pendingRowsSize > 0) {
                        if (i < pendingRowsSize) {
                            pendingData.add(colData);
                        } else {
                            postedData.add(colData);
                        }
                    } else {
                        postedData.add(colData);
                    }
                }
                // check pagination logic after each page and the last page
                scrollToElement(new ByChained(this.paginationSection, this.nextBTN));
                nextBtn = getElementChainedByAndTime(this.paginationSection, this.nextBTN, secsToTimeout);
                nextDisabled = nextBtn.getAttribute("disabled") != null;
                if (nextDisabled) {
                    if (onlyOnePage) {
                        /// check if only one page
                        assertTrue(tableColValues.size() <= this.defaultRowsPerTable, "check if rows per page are proper (only one page)  in page: " + pageNumber + 1);
                        onlyOnePage = false;
                        assertEquals(numberOfTransactions, pendingData.size() + postedData.size(), "check total transaction number");
                        String lastPage = getElementChainedByAndTime(this.paginationSection, this.numbersOfLastPage, secsToTimeout).getAttribute("innerText");
                        assertEquals(Integer.parseInt(lastPage), pageNumber + 1, "check total number of pages");
                    } else {
                        assertEquals(numberOfTransactions, pendingData.size() + postedData.size(), "check total transaction number");
                        String lastPage = getElementChainedByAndTime(this.paginationSection, this.numbersOfLastPage, secsToTimeout).getAttribute("innerText");
                        assertEquals(Integer.parseInt(lastPage), pageNumber + 1, "check total number of pages");
                    }
                } else {
                    // check pagination logic for each page
                    pageNumber += 1;
                    assertEquals(pageNumber * this.defaultRowsPerTable, pendingData.size() + postedData.size(), "check if rows per page are proper in page: " + pageNumber);
                    nextBtn.click();
                    scrollToElement(new ByChained(this.paginationSection, this.previousBTN));
                    // check if user is not in first page
                    previousBtn = getElementChainedByAndTime(this.paginationSection, this.previousBTN, secsToTimeout);
                    assertTrue(previousBtn.getAttribute("disabled") == null, "check if first page is active");

                    scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));

                    // reading again values from screen from new page
                    tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
                    if (!isDescrCol) {
                        int descriptionIndex = getColumnIndexFromHeader(this.tableDescriptionColumnName);
                        tableDescriptionValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", descriptionIndex + 1))));
                    } else {
                        tableDescriptionValues = tableColValues;
                    }
                }
            }
        }
        assertSorting(pendingData, postedData, dataFromTable, whatDataType, whatTypeSortingType);
    }

    /**
     * assert if sorting is present based on amount column , dataType ( string, date, integer) and sort type (ascending, descending)
     *
     * @param headColumnToCheckSorting
     * @param whatDataType
     * @param whatTypeSortingType
     * @param sortIndicatorAttribute
     * @param sortIndicatorAttributeValue
     * @param secsToTimeout
     * @throws Exception
     */
    public void assertAmountColumnSorting(String headColumnToCheckSorting, WhatDataType whatDataType, WhatTypeSort
            whatTypeSortingType, String sortIndicatorAttribute,
                                          String sortIndicatorAttributeValue, int numbersOfRowsPerPage, int secsToTimeout) throws Exception {
        String attrFromScreen;
        WebElement sortIcon;
        this.defaultRowsPerTable = 100;
        scrollToElement(findElementBy(new ByChained(this.tableLocator, this.tableHeaderColsLocator)));
        waitForElementToLoadBy(this.tableLocator, secsToTimeout);
        boolean isDescrCol = headColumnToCheckSorting.equals(this.tableDescriptionColumnName);
        List<String> dataFromTable = new ArrayList<>();
        List<String> pendingData = new ArrayList<>();
        List<String> postedData = new ArrayList<>();
        WebElement nextBtn;
        WebElement previousBtn;
        boolean nextDisabled, onlyOnePage = false;
        int colIndex = getColumnIndexFromHeader(whatTypeSortingType, headColumnToCheckSorting, sortIndicatorAttribute, sortIndicatorAttributeValue, secsToTimeout);
        List<WebElement> tableDescriptionValues;
        // select rows per page
        scrollToElement(this.paginationSection);
        if (isElementExistsOnScreenBy(new ByChained(this.paginationSection, this.selectRowsPerPage)))
            selectRowsOnPage(numbersOfRowsPerPage, secsToTimeout);
        scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));
        //check again sort indicator
        sortIcon = getElementChainedByAndTime(this.tableLocator, this.tableHeaderColSortIconAttribute, secsToTimeout);
        attrFromScreen = sortIcon.getAttribute(sortIndicatorAttribute);
        assertTrue(attrFromScreen.contains(sortIndicatorAttributeValue), "Checking sort icon indicator from screen - in assertColumnSorting()");
        List<WebElement> tableColValues;
        tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
        if (!isDescrCol) {
            int descriptionIndex = getColumnIndexFromHeader(this.tableDescriptionColumnName);
            tableDescriptionValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", descriptionIndex + 1))));
        } else { tableDescriptionValues = tableColValues; }
        // get total number pf transactions from screen
        scrollToElement(new ByChained(this.paginationSection, this.numberOfTransactions));
        // get total number pf transactions from screen
        String totalTrx = getElementChainedByAndTime(this.paginationSection, this.numberOfTransactions, secsToTimeout)
                .getAttribute("innerText");
        String[] totalTrxNumber;
        if (isEnglish()) { totalTrxNumber = totalTrx.split(this.englishTrxSplitter);
        } else { totalTrxNumber = totalTrx.split(this.frenchTrxSplitter); }
        int numberOfTransactions = Integer.parseInt(totalTrxNumber[1]);
        if (numberOfTransactions <= this.defaultRowsPerTable) {
            // scroll back to start reading transactions
            scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));
            tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
            //column sort for one page
            columnRGMTSortPage(tableColValues,whatDataType, whatTypeSortingType);
        } else {
            columnRGMTSortMultiplePages(headColumnToCheckSorting, whatDataType, whatTypeSortingType, sortIndicatorAttribute, sortIndicatorAttributeValue, numbersOfRowsPerPage, secsToTimeout);
        }
    }

    /**
     * This method is used in BA accounts only to check if Account balance is present and amount is in proper format
     *
     * @param secsToTimeout - secs to wait
     * @throws Exception
     */
    public void assertBAAccountBalance(int secsToTimeout, boolean isUSDAcct) throws Exception {
        List<String> trxFromTable = new ArrayList<>();
        String currencyPattern = null;
        if (isFrench()) {
            if (isUSDAcct) {
                currencyPattern = "^(-)?(([1-9]\\d{0,2}(\\s\\d{3})*)|0)?(\\,\\d{1,2}\\s\\${1}\\sUS)$";
            } else {
                currencyPattern = "^(-)?(([1-9]\\d{0,2}(\\s\\d{3})*)|0)?(\\,\\d{1,2}\\s\\${1})$";
            }
        } else {
            if (isUSDAcct) {
                currencyPattern = "^(-)?\\${1}(([1-9]\\d{0,2}(,\\d{3})*)|0)?\\.\\d{1,2}\\sUSD$";
            } else {
                currencyPattern = "^(-)?\\${1}(([1-9]\\d{0,2}(,\\d{3})*)|0)?\\.\\d{1,2}$";
            }
        }
        try {
            trxFromTable = this.getTableColumnValues(LocaleWeb.Table.accountBalanceHeaderLabel, WhatTypeSort.DEFAULT, 50, secsToTimeout);
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception(e);
        }
        // Account Balance check
        for (String amount : trxFromTable) {
            assertTrue(isPatternMatches(amount, currencyPattern), "Account Balance pattern doesn't match");
        }
    }

    /**
     * helper function to assert sort indicator icon on column, click on column to sort items and return colIndex for
     * default, initial and columnSort methods to assert sorting criteria
     *
     * @param whatTypeSort
     * @param colName
     * @param attr          - to be checked for sorting icon
     * @param attrValue     - value to be present for icon attribute
     * @param secsToTimeOut
     * @return
     * @throws Exception
     */
    private int getColumnIndexFromHeader(WhatTypeSort whatTypeSort, String colName, String attr, String attrValue,
                                         int secsToTimeOut) throws Exception {
        int colIndex = -1;
        boolean columnFound = false;
        JavascriptExecutor js = getDriver();
        List<WebElement> headerCols = getElementsChainedByAndTime(this.tableLocator, this.tableHeaderColsLocator, secsToTimeOut);
        for (int i = 0; i < headerCols.size(); i++) {
            if (!columnFound) {
                if (headerCols.get(i).getAttribute("innerText").trim().equalsIgnoreCase(colName)) {
                    columnFound = true;
                    String attrFromScreen = "";
                    WebElement sortIcon = null;
                    colIndex = i;
                    switch (whatTypeSort) {
                        case INITIAL:
                            js.executeScript("arguments[0].click();", headerCols.get(i));
                            //headerCols.get(i).click();
                            sortIcon = getElementChainedByAndTime(this.tableLocator, this.tableHeaderColSortIconAttribute, secsToTimeOut);
                            attrFromScreen = sortIcon.getAttribute(attr);
                            break;
                        case ASCENDING:
                        case DESCENDING:
                            js.executeScript("arguments[0].click();", headerCols.get(i));
                            //headerCols.get(i).click();
                            sortIcon = getElementChainedByAndTime(this.tableLocator, this.tableHeaderColSortIconAttribute, secsToTimeOut);
                            scrollToElement(sortIcon);
                            attrFromScreen = sortIcon.getAttribute(attr);
                            if (!attrFromScreen.contains(attrValue)) {
                                int sCount = 0;
                                while (!attrFromScreen.contains(attrValue)) {
                                    headerCols = getElementsChainedByAndTime(this.tableLocator, this.tableHeaderColsLocator, secsToTimeOut);
                                    js.executeScript("arguments[0].click();", headerCols.get(i));
                                    sCount++;
                                    //headerCols.get(i).click();
                                    sortIcon = getElementChainedByAndTime(this.tableLocator, this.tableHeaderColSortIconAttribute, secsToTimeOut);
                                    attrFromScreen = sortIcon.getAttribute(attr);
                                    //This break condition is break the loop in case after 2 click attribute is not achieved
                                    //It was going in a infinite loop otherwise
                                    if (sCount > 2) {
                                        break;
                                    }
                                }
                            }
                            break;
                        default:
                            break;
                    }
                    assertTrue(attrFromScreen.contains(attrValue), "Checking sort icon indicator from screen");
                }
            }
        }
        return colIndex;
    }

    /**
     * helper function to determine sort type based on data type
     *
     * @param whatDataType
     * @return
     */
    private WhatTypeSort getInitialSortType(WhatDataType whatDataType) {
        WhatTypeSort sortType;

        switch (whatDataType) {
            case STRING:
            case INTEGER:
            case FREQUENCY:
                sortType = WhatTypeSort.ASCENDING;
                break;
            case DATE:
                sortType = WhatTypeSort.DESCENDING;
                break;
            default:
                sortType = WhatTypeSort.DEFAULT;
                break;
        }
        return sortType;
    }

    /**
     * sorting assertion method based on data type and sort tye (this method is used for all sorting methods to assert sorting)
     *
     * @param dataFromTable - data used for sorting
     * @param whatDataType  - what kind of data ( string, integer, date)
     * @param sortType
     */
    private void assertSorting(List<String> pendingData, List<String> postedData, List<String> dataFromTable,
                               WhatDataType whatDataType, WhatTypeSort sortType) throws Exception {
        List<String> sortedData = new ArrayList<>();
        switch (whatDataType) {
            case STRING: // description
                Comparator<String> accentStringCaseIgnorantComparator = Comparator.comparing(o -> StringUtils.stripAccents(o), Comparator.naturalOrder());

                //Lowering the cases of all items as it doesn't matter in sorting
                dataFromTable = lowerCaseList(dataFromTable);
                pendingData = lowerCaseList(pendingData);
                postedData = lowerCaseList(postedData);
                if (sortType == WhatTypeSort.ASCENDING) {
                    Collections.sort(pendingData, accentStringCaseIgnorantComparator);
                    Collections.sort(postedData, accentStringCaseIgnorantComparator);
                    sortedData.addAll(pendingData);
                    sortedData.addAll(postedData);
                    assertEquals(dataFromTable, sortedData, "Check ascending sorting order");
                }
                if (sortType == WhatTypeSort.DESCENDING) {
                    Collections.sort(pendingData, accentStringCaseIgnorantComparator);
                    Collections.sort(postedData, accentStringCaseIgnorantComparator);
                    Collections.reverse(pendingData);
                    Collections.reverse(postedData);
                    sortedData.addAll(pendingData);
                    sortedData.addAll(postedData);
                    assertEquals(dataFromTable, sortedData, "Check descending sorting order");
                }

                break;
            case INTEGER:  //amount
                if (sortType == WhatTypeSort.ASCENDING) {
                    pendingData = sortAmountFromMoney(pendingData, WhatTypeSort.ASCENDING);
                    postedData = sortAmountFromMoney(postedData, WhatTypeSort.ASCENDING);
                    sortedData.addAll(pendingData);
                    sortedData.addAll(postedData);
                    assertEquals(dataFromTable, sortedData, "Check ascending sorting order on integer type");
                } else {
                    pendingData = sortAmountFromMoney(pendingData, WhatTypeSort.DESCENDING);
                    postedData = sortAmountFromMoney(postedData, WhatTypeSort.DESCENDING);
                    sortedData.addAll(pendingData);
                    sortedData.addAll(postedData);
                    assertEquals(dataFromTable, sortedData, "Check descending sorting order on integer type");
                }
                break;
            case DATE:  //date
                if (sortType == WhatTypeSort.ASCENDING) {
                    List<LocalDate> sortedDataDate = new ArrayList<>();
                    List<LocalDate> pendingDataDate = getDatesFromString(pendingData);
                    List<LocalDate> postedDataDate = getDatesFromString(postedData);
                    List<LocalDate> dataFromTableDate = getDatesFromString(dataFromTable);
                    sortedDataDate.addAll(pendingDataDate);
                    sortedDataDate.addAll(postedDataDate);
                    Collections.sort(sortedDataDate, Comparator.naturalOrder());
                    assertEquals(dataFromTableDate, sortedDataDate, "Check ascending sorting order on date type");

                } else {
                    List<LocalDate> sortedDataDate = new ArrayList<>();
                    List<LocalDate> dataFromTableDate = getDatesFromString(dataFromTable);
                    List<LocalDate> pendingDataDate = getDatesFromString(pendingData);
                    List<LocalDate> postedDataDate = getDatesFromString(postedData);
                    Collections.sort(pendingDataDate, Collections.reverseOrder());
                    Collections.sort(postedDataDate, Collections.reverseOrder());
                    sortedDataDate.addAll(pendingDataDate);
                    sortedDataDate.addAll(postedDataDate);
                    assertEquals(dataFromTableDate, sortedDataDate, "Check descending sorting order on date type");
                }
                break;
            case FREQUENCY:
                if (sortType == WhatTypeSort.ASCENDING) {
                    List<String> frequencyData = new ArrayList<>();
                    pendingData = sortOnFrequency(pendingData, WhatTypeSort.ASCENDING);
                    postedData = sortOnFrequency(postedData, WhatTypeSort.ASCENDING);
                    frequencyData.addAll(pendingData);
                    frequencyData.addAll(postedData);
                    assertEquals(dataFromTable, frequencyData, "Check descending sorting order");
                } else {
                    List<String> frequencyData = new ArrayList<>();
                    pendingData = sortOnFrequency(pendingData, WhatTypeSort.DESCENDING);
                    postedData = sortOnFrequency(postedData, WhatTypeSort.DESCENDING);
                    frequencyData.addAll(pendingData);
                    frequencyData.addAll(postedData);
                    assertEquals(dataFromTable, frequencyData, "Check descending sorting order");
                }
                break;
            default:
                break;
        }
    }

    private List<String> sortOnFrequency(List<String> frequencyData, WhatTypeSort sortType) {
        List<Frequency> listOfFreq = new ArrayList<>();
        List<String> sortedFreq = new ArrayList<>();
        frequencyData.forEach((frequencyItem) -> {
            Frequency freq = new Frequency();
            freq.frequency = frequencyItem;
            try {
                freq.order = frequency.get(replaceNBSP(frequencyItem));
            } catch (Exception e) {
                e.printStackTrace();
            }
            listOfFreq.add(freq);
        });
        Collections.sort(listOfFreq, (f1, f2) -> {
            return f1.order < f2.order ? -1 : f1.order == f2.order ? 0 : 1;
        });
        listOfFreq.forEach((freqObj) -> {
            sortedFreq.add(freqObj.frequency);
        });
        if (sortType == WhatTypeSort.DESCENDING)
            Collections.reverse(sortedFreq);

        return sortedFreq;
    }

    /**
     * helper method to do trim and lowercase all items of list
     *
     * @param listData
     * @return
     */
    private List<String> lowerCaseList(List<String> listData) {
        List<String> lowerCaseList = new ArrayList<>();
        listData.forEach((listItem) -> lowerCaseList.add(listItem.trim().toLowerCase()));
        return lowerCaseList;
    }

    /**
     * helper method to do a round trip conversion string<->date to assert sorting on date type using Locale
     *
     * @param stringDates
     * @return
     */
    public List<LocalDate> getDatesFromString(List<String> stringDates) {
        List<LocalDate> fromStringToDate = new ArrayList<>();
        DateTimeFormatter dtf;
        if (isFrench()) {
            dtf = new DateTimeFormatterBuilder().parseCaseInsensitive()
                    .appendPattern("d MMM yyyy")
                    .toFormatter();
            dtf.withLocale(Locale.CANADA_FRENCH);
        } else {
            dtf = new DateTimeFormatterBuilder().parseCaseInsensitive()
                    .appendPattern("MMM dd, yyyy")
                    .toFormatter();
            dtf.withLocale(Locale.CANADA);
        }
        for (String strDate : stringDates) {
            LocalDate ld;
            try {
                ld = common.getDateFromShortDateString(strDate);
                fromStringToDate.add(ld);
            } catch (Exception e) {
                Logger.logWarning(strDate + " is not a date format. It will be ignored");
            }
        }
        return fromStringToDate;
    }


    /**
     * helper method to do a round trip conversion string<->currency to assert sorting on currency type using Locale
     *
     * @param amountList
     * @param sortType
     * @return
     */
    private List<String> sortAmountFromMoney(List<String> amountList, WhatTypeSort sortType) {
        Locale currentLocale;
        if (isFrench()) {
            currentLocale = Locale.CANADA_FRENCH;
        } else {
            currentLocale = Locale.CANADA;
        }
        try {
            for (int i = 0; i < amountList.size(); i++) {
                for (int j = i + 1; j < amountList.size(); j++) {
                    String tmp = amountList.get(i);
                    if (sortType == WhatTypeSort.ASCENDING && common.parseAmount(amountList.get(i), currentLocale).compareTo(common.parseAmount(amountList.get(j), currentLocale)) == 1) {
                        amountList.set(i, amountList.get(j));
                        amountList.set(j, tmp);
                    }
                    if (sortType == WhatTypeSort.DESCENDING && common.parseAmount(amountList.get(i), currentLocale).compareTo(common.parseAmount(amountList.get(j), currentLocale)) == -1)
                    {
                        amountList.set(i, amountList.get(j));
                        amountList.set(j, tmp);
                    }
                }
            }

        } catch (ParseException e) {
            e.printStackTrace();
        }

        return amountList;
    }

    /**
     * helper method to do a round trip conversion string<->currency to assert sorting on currency type using Locale
     *
     * @param amountList
     * @param sortType
     * @return
     */
    private List<String> sortAmount(List<String> amountList, WhatTypeSort sortType) {
        Locale currentLocale;
        if (isFrench()) {
            currentLocale = Locale.CANADA_FRENCH;
        } else {
            currentLocale = Locale.CANADA;
        }
        List<String> sortedList = new ArrayList<>();
        List<BigDecimal> sortedCreditList = new ArrayList<>();
        List<BigDecimal> sortedDebitList = new ArrayList<>();

        try {
            for (String amount : amountList) {
                if (amount.contains("+")) {
                    sortedCreditList.add(common.parseAmount(amount, currentLocale));
                } else {
                    sortedDebitList.add(common.parseAmount(amount, currentLocale));
                }
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }
        NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(currentLocale);
        if (sortType == WhatTypeSort.ASCENDING) {
            // debit amount reverse + credit amount natural
            Collections.sort(sortedDebitList, Collections.reverseOrder());
            Collections.sort(sortedCreditList, Comparator.naturalOrder());
            for (BigDecimal amt : sortedDebitList) {
                sortedList.add(currencyFormatter.format(amt).replace("\u00a0", " "));
            }
            for (BigDecimal amt : sortedCreditList) {
                sortedList.add("+ " + currencyFormatter.format(amt).replace("\u00a0", " "));
            }
        } else {
            // credit amount reverse + debit amount natural
            Collections.sort(sortedCreditList, Collections.reverseOrder());
            Collections.sort(sortedDebitList, Comparator.naturalOrder());
            for (BigDecimal amt : sortedCreditList) {
                sortedList.add("+ " + currencyFormatter.format(amt).replace("\u00a0", " "));
            }
            for (BigDecimal amt : sortedDebitList) {
                sortedList.add(currencyFormatter.format(amt).replace("\u00a0", " "));
            }
        }
        return sortedList;
    }


    @Override
    public String toString() {
        return "Table{" +
                "tableLocator=" + tableLocator +
                ", tableBodyLocator=" + tableBodyLocator +
                '}';
    }

    /**
     * helper method to do a round trip conversion Transaction currency to assert sorting on currency type using Locale
     * Amount that do not have + or - (CR/DR)
     *
     * @param amountList
     * @param sortType
     * @return
     */
    private List<String> sortTransactionAmount(List<String> amountList, WhatTypeSort sortType) throws Exception {
        Locale currentLocale;
        if (isFrench()) {
            currentLocale = Locale.CANADA_FRENCH;
        } else {
            currentLocale = Locale.CANADA;
        }
        List<String> sortedList = new ArrayList<>();
        List<BigDecimal> transactionList = new ArrayList<>();
        try {
            for (String amount : amountList) {
                transactionList.add(common.parseAmount(amount, currentLocale));
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }
        NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(currentLocale);
        if (sortType == WhatTypeSort.ASCENDING) {
            Collections.sort(transactionList, Comparator.naturalOrder());
            for (BigDecimal amt : transactionList) {
                sortedList.add(replaceNBSP(currencyFormatter.format(amt)));
            }
        } else {
            Collections.sort(transactionList, Collections.reverseOrder());
            for (BigDecimal amt : transactionList) {
                sortedList.add(replaceNBSP(currencyFormatter.format(amt)));
            }
        }
        return sortedList;
    }

    /**
     * sorting assertion method based for Transaction Amount (this method is used for all sorting methods to assert sorting)
     *
     * @param dataFromTable - data used for sorting
     * @param sortType
     * @param sortedData
     */
    private void assertTransactionSorting(List<String> dataFromTable, WhatTypeSort
            sortType, List<String> sortedData) throws Exception {
        if (sortType == WhatTypeSort.ASCENDING) {
            sortedData = sortTransactionAmount(sortedData, WhatTypeSort.ASCENDING);
            assertEquals(dataFromTable, sortedData, "Check ascending sorting order on integer type");
        } else {
            sortedData = sortTransactionAmount(sortedData, WhatTypeSort.DESCENDING);
            assertEquals(dataFromTable, sortedData, "Check descending sorting order on integer type");
        }
    }

    /**
     * assert if sorting is present on Transaction column , sort type (ascending, descending)
     *
     * @param headColumnToCheckSorting    *
     * @param whatTypeSortingType
     * @param sortIndicatorAttribute
     * @param sortIndicatorAttributeValue
     * @param secsToTimeout
     * @throws Exception
     */
    public void assertTransactionsColumnSorting(String headColumnToCheckSorting, WhatTypeSort
            whatTypeSortingType, String sortIndicatorAttribute,
                                                String sortIndicatorAttributeValue, int secsToTimeout) throws Exception {
        String attrFromScreen;
        WebElement sortIcon;
        WebElement previousBtn;
        WebElement nextBtn;
        this.defaultRowsPerTable = 20;
        int numbersOfRowsPerPage = 100;
        boolean nextDisabled, onlyOnePage = false;
        scrollToElement(findElementBy(new ByChained(this.tableLocator, this.tableHeaderColsLocator)));
        waitForElementToLoadBy(this.tableLocator, secsToTimeout);
        List<String> dataFromTable = new ArrayList<>();
        int colIndex = getColumnIndexFromHeader(whatTypeSortingType, headColumnToCheckSorting, sortIndicatorAttribute, sortIndicatorAttributeValue, secsToTimeout);
        //check again sort indicator
        sortIcon = getElementChainedByAndTime(this.tableLocator, this.tableHeaderColSortIconAttribute, secsToTimeout);
        attrFromScreen = sortIcon.getAttribute(sortIndicatorAttribute);
        assertTrue(attrFromScreen.contains(sortIndicatorAttributeValue), "Checking sort icon indicator from screen - in assertColumnSorting()");
        scrollToElement(new ByChained(this.paginationSection, this.numberOfTransactions));
        // get total number pf transactions from screen
        String totalTrx = getElementChainedByAndTime(this.paginationSection, this.numberOfTransactions, secsToTimeout)
                .getAttribute("innerText");
        String[] totalTrxNumber = new String[]{};
        if (isEnglish()) {
            totalTrxNumber = totalTrx.split(this.englishTrxSplitter);
        } else {
            totalTrxNumber = totalTrx.split(this.frenchTrxSplitter);
        }
        int numberOfTransactions = Integer.parseInt(totalTrxNumber[1]);
        // check if number of trx less than 20 to avoid selection of numbers per page, collect data and return
        if (numberOfTransactions <= this.defaultRowsPerTable) {
            // scroll back to start reading transactions
            scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));
            List<WebElement> tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
            for (WebElement colValue : tableColValues) {
                //Dev confirmed that USD has no impact on Sorting
                //No USD shouldn't, it should just use the value regardless of USD or cad.
                //I don't believe the UI is smart enough to handle any kind of conversion for table sorting purposes
                String amountValue = replaceNBSP(colValue.getAttribute("innerText")).replaceAll("USD", "");
                dataFromTable.add(amountValue.trim());
            }
        } else {
            // select rows per page
            //Select the number of Transaction per page as 50
            //This can reduce the pagination operations needed and number of pages to be traversed
            //Below code with scroll to the pagination section of the table and select the number of transaction per page as 50
            scrollToElement(this.paginationSection);
            if (isElementExistsOnScreenBy(new ByChained(this.paginationSection, this.selectRowsPerPage)))
                selectRowsOnPage(numbersOfRowsPerPage, secsToTimeout);
            scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));
            List<WebElement> tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
            scrollToElement(new ByChained(this.paginationSection, this.nextBTN));
            nextBtn = getElementChainedByAndTime(this.paginationSection, this.nextBTN, secsToTimeout, false);
            // check if it is only one page
            if (numberOfTransactions <= numbersOfRowsPerPage) {
                // assert user is in first page and only one page
                onlyOnePage = true;
                assertTrue(nextBtn.getAttribute("disabled") != null, "check if first page is active for one page only");
            } else {
                // assert user is in first page and multiple pages
                assertTrue(nextBtn.getAttribute("disabled") == null, "check if first page is active for multiple pages");
            }
            scrollToElement(this.paginationSection);
            scrollToElement(new ByChained(this.paginationSection, this.previousBTN));
            // check first page
            previousBtn = getElementChainedByAndTime(this.paginationSection, this.previousBTN, secsToTimeout, false);
            assertTrue(previousBtn.getAttribute("disabled") != null, "check if first page is active");
            nextDisabled = nextBtn.getAttribute("disable") != null;
            int pageNumber = 0;
            while (!nextDisabled || onlyOnePage) {
                for (WebElement colValue : tableColValues) {
                    //Dev confirmed that USD has no impact on Sorting
                    //No USD shouldn't, it should just use the value regardless of USD or cad.
                    //I don't believe the UI is smart enough to handle any kind of conversion for table sorting purposes
                    String amountValue = replaceNBSP(colValue.getAttribute("innerText")).replaceAll("USD", "");
                    dataFromTable.add(amountValue.trim());
                }
                // check pagination logic after each page and the last page
                scrollToElement(this.paginationSection);
                scrollToElement(new ByChained(this.paginationSection, this.nextBTN));
                nextBtn = getElementChainedByAndTime(this.paginationSection, this.nextBTN, secsToTimeout, false);
                nextDisabled = nextBtn.getAttribute("disabled") != null;
                if (!nextDisabled) {
                    pageNumber += 1;
                    assertEquals(pageNumber * numbersOfRowsPerPage, dataFromTable.size(), "check if rows per page are proper in page: " + pageNumber);
                    nextBtn.click();
                    scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));
                    tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
                } else {
                    if (onlyOnePage) {
                        pageNumber += 1;
                        assertTrue(dataFromTable.size() <= numbersOfRowsPerPage, "check if rows per page are proper in page: " + pageNumber);
                        onlyOnePage = false;
                    }
                }
            }
        }
        List<String> sortedData = new ArrayList<>();
        sortedData.addAll(dataFromTable);
        assertTransactionSorting(dataFromTable, whatTypeSortingType, sortedData);
    }

    /**
     * Get all the values of a specific column in form of List
     *
     * @param columnToRead
     * @param whatTypeSort
     * @param secsToTimeout
     * @throws Exception
     */
    public List<String> getTableColumnValues(String columnToRead, WhatTypeSort whatTypeSort, int numbersOfRowsPerPage, int secsToTimeout) throws
            Exception {
        if (isEmptyTable(false, secsToTimeout)) {
            Logger.logComment("Table is Empty so returning an Empty List");
            return new ArrayList<>();
        }
        boolean nextDisabled, onlyOnePage = false;
        this.defaultRowsPerTable = 20;
        waitForAnElementPresenceToBeLocatedBy(new ByChained(this.tableLocator, this.tableHeaderColsLocator), secsToTimeout);
        scrollToElement(findElementBy(new ByChained(this.tableLocator, this.tableHeaderColsLocator)));
        List<String> dataFromTable = new ArrayList<>();
        List<WebElement> tableColValues;
        WebElement previousBtn;
        WebElement nextBtn;
        int colIndex = getColumnIndexFromHeader(whatTypeSort, columnToRead, "", "", secsToTimeout);
        scrollToElement(findElementBy(new ByChained(this.tableLocator, this.tableBodyLocator, this.tableRowsLocator)));
        waitForElementToLoadBy(new ByChained(this.tableLocator, this.tableBodyLocator, this.tableRowsLocator), secsToTimeout);
        scrollToElement(new ByChained(this.paginationSection, this.numberOfTransactions));
        // get total number pf transactions from screen
        String totalTrx = getElementChainedByAndTime(this.paginationSection, this.numberOfTransactions, secsToTimeout)
                .getAttribute("innerText");
        String[] totalTrxNumber;
        if (isEnglish()) {
            totalTrxNumber = totalTrx.split(this.englishTrxSplitter);
        } else {
            totalTrxNumber = totalTrx.split(this.frenchTrxSplitter);
        }
        int numberOfTransactions = Integer.parseInt(totalTrxNumber[1]);
        //Check if number of trx less than 20 to avoid selection of numbers per page, collect data and return
        if (numberOfTransactions <= this.defaultRowsPerTable) {
            // scroll back to start reading transactions
            scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));
            tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
            for (WebElement colValue : tableColValues) {
                dataFromTable.add(colValue.getAttribute("innerText").trim());
            }
        } else {
            //Select rows per page
            scrollToElement(this.paginationSection);
            if (isElementExistsOnScreenBy(new ByChained(this.paginationSection, this.selectRowsPerPage)))
                selectRowsOnPage(numbersOfRowsPerPage, secsToTimeout);
            scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));
            tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
            scrollToElement(this.paginationSection);
            nextBtn = getElementChainedByAndTime(this.paginationSection, this.nextBTN, secsToTimeout, false);

            // check if it is only one page
            if (numberOfTransactions <= numbersOfRowsPerPage) {
                // assert user is in first page and only one page
                onlyOnePage = true;
                assertTrue(nextBtn.getAttribute("disabled") != null, "check if first page is active for one page only");
            } else {
                // assert user is in first page and multiple pages
                assertTrue(nextBtn.getAttribute("disabled") == null, "check if first page is active for multiple pages");
            }
            scrollToElement(new ByChained(this.paginationSection, this.previousBTN));
            // check first page
            previousBtn = getElementChainedByAndTime(this.paginationSection, this.previousBTN, secsToTimeout, false);
            assertTrue(previousBtn.getAttribute("disabled") != null, "check if first page is active");
            nextDisabled = nextBtn.getAttribute("disable") != null;
            int pageNumber = 0;
            while (!nextDisabled || onlyOnePage) {
                for (WebElement colValue : tableColValues) {
                    dataFromTable.add(colValue.getAttribute("innerText").trim());
                }
                // check pagination logic after each page and the last page
                scrollToElement(new ByChained(this.paginationSection, this.nextBTN));
                nextBtn = getElementChainedByAndTime(this.paginationSection, this.nextBTN, secsToTimeout, false);
                nextDisabled = nextBtn.getAttribute("disabled") != null;
                if (!nextDisabled) {
                    pageNumber += 1;
                    assertEquals(pageNumber * numbersOfRowsPerPage, dataFromTable.size(), "check if rows per page are proper in page: " + pageNumber);
                    nextBtn.click();
                    scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));
                    tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
                } else {
                    if (onlyOnePage) {
                        pageNumber += 1;
                        assertTrue(dataFromTable.size() <= numbersOfRowsPerPage, "check if rows per page are proper in page: " + pageNumber);
                        onlyOnePage = false;
                    }
                }
            }
        }
        return dataFromTable;
    }

    /**
     * assert if default passed sorting is present based on column - Overloaded Method
     *
     * @param headColumnToCheckSorting
     * @param whatDataType
     * @param sortIndicatorAttribute
     * @param sortIndicatorAttributeValue
     * @param secsToTimeout
     * @param whatTypeSortingType
     * @throws Exception
     */
    public void assertDefaultSorting(String headColumnToCheckSorting, WhatDataType whatDataType, WhatTypeSort
            whatTypeSortingType, String sortIndicatorAttribute,
                                     String sortIndicatorAttributeValue, int secsToTimeout) throws Exception {
        String attrFromScreen = "";
        WebElement sortIcon = null;
        boolean nextDisabled, onlyOnePage = false;
        List<String> dataFromTable = new ArrayList<>();
        Boolean isDescrCol = headColumnToCheckSorting.equals(this.tableDescriptionColumnName);
        List<String> pendingData = new ArrayList<>();
        List<String> postedData = new ArrayList<>();
        List<WebElement> tableDescriptionValues = null;
        WebElement nextBtn = null;
        WebElement previousBtn = null;
        int colIndex = getColumnIndexFromHeader(WhatTypeSort.DEFAULT, headColumnToCheckSorting, "", "", secsToTimeout);
        //Scrolling to the Header Column
        scrollToElement(findElementBy(new ByChained(this.tableLocator, this.tableHeaderColsLocator)));
        //check again sort indicator
        sortIcon = getElementChainedByAndTime(this.tableLocator, this.tableHeaderColSortIconAttribute, secsToTimeout);
        attrFromScreen = sortIcon.getAttribute(sortIndicatorAttribute);
        assertTrue(attrFromScreen.contains(sortIndicatorAttributeValue), "Checking sort icon indicator from screen - in assertDefaultSorting()");
        List<WebElement> tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
        if (!isDescrCol) {
            int descriptionIndex = getColumnIndexFromHeader(this.tableDescriptionColumnName);
            tableDescriptionValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", descriptionIndex + 1))));
        } else {
            tableDescriptionValues = tableColValues;
        }
        // get total number pf transactions from screen
        scrollToElement(new ByChained(this.paginationSection, this.numberOfTransactions));
        String totalTrx = getElementChainedByAndTime(this.paginationSection, this.numberOfTransactions, secsToTimeout)
                .getAttribute("innerText");
        String[] totalTrxNumber = new String[]{};
        if (isEnglish()) {
            totalTrxNumber = totalTrx.split(this.englishTrxSplitter);
        } else {
            totalTrxNumber = totalTrx.split(this.frenchTrxSplitter);
        }
        int numberOfTransactions = Integer.parseInt(totalTrxNumber[1]);
        //Pagination  Button are enabled for number of Transactions > 20
        if (numberOfTransactions <= this.defaultRowsPerTable) {
            try {
                previousBtn = getElementChainedByAndTime(this.paginationSection, this.previousBTN, AutomationData.WAIT_TIME_5S);
            } catch (Exception e) {
                assertNull(previousBtn, "check if previous button is not present on screen");
            }
            try {
                nextBtn = getElementChainedByAndTime(this.paginationSection, this.nextBTN, AutomationData.WAIT_TIME_5S);
            } catch (Exception e) {
                assertNull(nextBtn, "check if next button is not present on screen");
            }
            // scroll back to start reading transactions
            scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));
            tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
            for (int i = 0; i < tableColValues.size(); i++) {
                String colData;
                if (tableColValues.get(i).findElements(dataLink).isEmpty()) {
                    colData = tableColValues.get(i).getAttribute("innerText").trim();
                } else {
                    colData = tableColValues.get(i).getAttribute("innerText").trim().split("\n")[0];
                }
                List pendingRowCount = findElementsBy(new ByChained(this.tableLocator,pendingRows));
                int pendingRowsSize = pendingRowCount.size();
                dataFromTable.add(colData);
                if (pendingRowsSize > 0) {
                    if (i < pendingRowsSize) {
                        pendingData.add(colData);
                    } else {
                        postedData.add(colData);
                    }
                } else {
                    postedData.add(colData);
                }
            }
        } else {
            scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));
            tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
            scrollToElement(new ByChained(this.paginationSection, this.nextBTN));
            nextBtn = getElementChainedByAndTime(this.paginationSection, this.nextBTN, secsToTimeout);
            // check if it is only one page
            if (numberOfTransactions <= this.defaultRowsPerTable) {
                // assert user is in first page and only one page
                onlyOnePage = true;
                assertTrue(nextBtn.getAttribute("disabled") != null, "check if first page is active for one page only");
            } else {
                // assert user is in first page and multiple pages
                assertTrue(nextBtn.getAttribute("disabled") == null, "check if first page is active for multiple pages");
            }
            scrollToElement(new ByChained(this.paginationSection, this.previousBTN));
            // check first page
            previousBtn = getElementChainedByAndTime(this.paginationSection, this.previousBTN, secsToTimeout);
            assertTrue(previousBtn.getAttribute("disabled") != null, "check if first page is active");

            nextDisabled = nextBtn.getAttribute("disable") != null;

            int pageNumber = 0;
            while (!nextDisabled || onlyOnePage) {
                onlyOnePage = false;
                for (int i = 0; i < tableColValues.size(); i++) {
                    String colData;
                    if (tableColValues.get(i).findElements(dataLink).isEmpty()) {
                        colData = tableColValues.get(i).getAttribute("innerText").trim();
                    } else {
                        colData = tableColValues.get(i).getAttribute("innerText").trim().split("\n")[0];
                    }
                    List pendingRowCount = findElementsBy(new ByChained(this.tableLocator,pendingRows));
                    int pendingRowsSize = pendingRowCount.size();
                    dataFromTable.add(colData);
                    if (pendingRowsSize > 0) {
                        if (i < pendingRowsSize) {
                            pendingData.add(colData);
                        } else {
                            postedData.add(colData);
                        }
                    } else {
                        postedData.add(colData);
                    }
                }
                // check pagination logic after each page and the last page
                scrollToElement(new ByChained(this.paginationSection, this.nextBTN));
                nextBtn = getElementChainedByAndTime(this.paginationSection, this.nextBTN, secsToTimeout);
                nextDisabled = nextBtn.getAttribute("disabled") != null;
                if (nextDisabled) {
                    if (onlyOnePage) {
                        /// check if only one page
                        assertTrue(tableColValues.size() <= this.defaultRowsPerTable, "check if rows per page are proper (only one page)  in page: " + pageNumber + 1);
                        onlyOnePage = false;
                        assertEquals(numberOfTransactions, pendingData.size() + postedData.size(), "check total transaction number");
                        String lastPage = getElementChainedByAndTime(this.paginationSection, this.numbersOfLastPage, secsToTimeout).getAttribute("innerText");
                        assertEquals(Integer.parseInt(lastPage), pageNumber + 1, "check total number of pages");
                    } else {
                        assertEquals(numberOfTransactions, pendingData.size() + postedData.size(), "check total transaction number");
                        String lastPage = getElementChainedByAndTime(this.paginationSection, this.numbersOfLastPage, secsToTimeout).getAttribute("innerText");
                        assertEquals(Integer.parseInt(lastPage), pageNumber + 1, "check total number of pages");
                    }
                } else {
                    // check pagination logic for each page
                    pageNumber += 1;
                    assertEquals(pageNumber * this.defaultRowsPerTable, pendingData.size() + postedData.size(),
                            String.format("check if %s rows per page are present in page: %s", this.defaultRowsPerTable, pageNumber));
                    nextBtn.click();
                    scrollToElement(new ByChained(this.paginationSection, this.previousBTN));
                    // check if user is not in first page
                    previousBtn = getElementChainedByAndTime(this.paginationSection, this.previousBTN, secsToTimeout);
                    assertTrue(previousBtn.getAttribute("disabled") == null, "check if first page is active");

                    scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));

                    // reading again values from screen from new page
                    tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
                    if (!isDescrCol) {
                        int descriptionIndex = getColumnIndexFromHeader(this.tableDescriptionColumnName);
                        tableDescriptionValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", descriptionIndex + 1))));
                    } else {
                        tableDescriptionValues = tableColValues;
                    }
                }
            }
        }
        assertSorting(pendingData, postedData, dataFromTable, whatDataType, whatTypeSortingType);
    }


    /**
     * Get all the Elements of a Row from the Table depending on transaction type
     *
     * @param whatTransactionType - Pending or Posted (any string - "")
     * @return
     * @throws Exception
     */
    public WebElement getTableRowType(String whatTransactionType) throws Exception {
        //Scrolling to the Header Column
        scrollToElement(findElementBy(new ByChained(this.tableLocator, this.tableHeaderColsLocator)));
        WebElement dataFromTable = null;
        waitForAnElementPresenceToBeLocatedBy(new ByChained(this.tableLocator, this.tableBodyLocator, this.tableRowsLocator), AutomationData.WAIT_TIME_30S);
        List<WebElement> rows = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, this.rows));
        if (whatTransactionType.equals(LocaleWeb.Table.pendingTxt)) {
            for (WebElement row : rows) {
                if (!row.findElements(pendingHeader).isEmpty()) {
                    if (row.findElement(pendingHeader).getAttribute("innerText")
                            .replaceAll("\n", "").equals(whatTransactionType)) {
                        dataFromTable = row;
                        break;
                    }
                }
            }
        } else {
            for (WebElement row : rows) {
                if (row.findElements(pendingHeader).isEmpty()) {
                    dataFromTable = row;
                    break;
                }
            }
        }
        return dataFromTable;
    }

    /**
     * Search row that matches search criteria of the passed Strings and return the Row
     *
     * @param
     * @throws Exception
     * @Returns - Map of Column Hdr as Key and Corresponding WebElement of that Row
     */
    public int searchTableFirstPageAndGetRowNumber(Map<String, String> headerAndValMap) throws Exception {
        //Scrolling to the Header Column
        int secsToTimeout = AutomationData.WAIT_TIME_10S;
        this.defaultRowsPerTable = 20;
        int numbersOfRowsPerPage = 50;
        scrollToElement(findElementBy(new ByChained(this.tableLocator, this.tableHeaderColsLocator)));
        Map<String, Integer> headerIndexMap = new HashMap<>();
        /* Getting the Column Indexes */
        for (String sKey : headerAndValMap.keySet()) {
            int colnIndex = getColumnIndexFromHeader(sKey) + 1;
            headerIndexMap.put(sKey, colnIndex);
        }
        waitForElementToPresentAndDisplayed(new ByChained(this.paginationSection, this.numberOfTransactions), AutomationData.WAIT_TIME_5S);
        scrollToElement(new ByChained(this.paginationSection, this.numberOfTransactions));
        // Get Total Number of Transactions from screen
        String totalTrx = getElementChainedByAndTime(this.paginationSection, this.numberOfTransactions, secsToTimeout, false)
                .getAttribute("innerText");
        String[] totalTrxNumber;
        if (isEnglish()) {
            totalTrxNumber = totalTrx.split(this.englishTrxSplitter);
        } else {
            totalTrxNumber = totalTrx.split(this.frenchTrxSplitter);
        }
        int numberOfTransactions = Integer.parseInt(totalTrxNumber[1]);
        if (numberOfTransactions > this.defaultRowsPerTable) {
            scrollToElement(this.paginationSection);
            if (isElementExistsOnScreenBy(new ByChained(this.paginationSection, this.selectRowsPerPage)))
                selectRowsOnPage(numbersOfRowsPerPage, secsToTimeout);
        }
        scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));
        List<WebElement> allRow = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(".//tr")));
        int rowNumber = 1;
        for (WebElement row : allRow) {
            boolean valuesFound = false;
            scrollToElement(row);
            for (String sKey : headerAndValMap.keySet()) {
                String expVal = headerAndValMap.get(sKey).replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", "");
                String actVal = row.findElement(By.xpath(String.format("./td[%s]", headerIndexMap.get(sKey)))).getText().replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", "");
                if (actVal.contains(expVal)) {
                    valuesFound = true;
                } else {
                    valuesFound = false;
                    break;
                }
            }
            if (valuesFound) {
                Logger.logComment(String.format("Table '%s' Row found with matching criteria: '%s'", rowNumber, headerAndValMap));
                return rowNumber;
            }
            rowNumber++;
        }
        Logger.logWarning("Table Row not found with matching criteria: " + headerAndValMap);
        return 0;
    }

    /**
     * Search all rows that matches search criteria of the passed Strings and return the Rows on the current Page
     *
     * @param headerAndValMap - map of value to match for search
     * @throws Exception
     * @Returns - List of Row number on the current page
     */
    public List<Integer> searchTableGetAllRowNumbers(Map<String, String> headerAndValMap) throws Exception {
        //Scrolling to the Header Column
        List<Integer> rowNumberList = new ArrayList<>();
        scrollToElement(findElementBy(new ByChained(this.tableLocator, this.tableHeaderColsLocator)));
        Map<String, Integer> headerIndexMap = new HashMap<>();
        /* Getting the Column Indexes */
        for (String sKey : headerAndValMap.keySet()) {
            int colnIndex = getColumnIndexFromHeader(sKey) + 1;
            headerIndexMap.put(sKey, colnIndex);
        }
        scrollToElement(new ByChained(this.paginationSection, this.numberOfTransactions));
        scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));
        List<WebElement> allRow = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(".//tr")));
        int rowNumber = 1;
        for (WebElement row : allRow) {
            boolean valuesFound = false;
            scrollToElement(row);
            for (String sKey : headerAndValMap.keySet()) {
                String expVal = headerAndValMap.get(sKey).replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", "");
                String actVal = row.findElement(By.xpath(String.format("./td[%s]", headerIndexMap.get(sKey)))).getText().replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", "");
                if (actVal.contains(expVal)) {
                    valuesFound = true;
                } else {
                    valuesFound = false;
                    break;
                }
            }
            if (valuesFound) {
                Logger.logComment(String.format("Table '%s' Row found with matching criteria: '%s'", rowNumber, headerAndValMap));
                rowNumberList.add(rowNumber);
            }
            List<WebElement> childElements = row.findElements(By.xpath(".//td"));
            LocalDate actualDate = common.getDateFromShortDateString(childElements.get(0).getAttribute("innerText"));
            LocalDate expectedDate = common.getDateFromShortDateString(headerAndValMap.get(LocaleWeb.ETransfer.dateLabel));
            if (actualDate.compareTo(expectedDate) < 0) {
                Logger.logComment(String.format("Table '%s' Row found actual date '%s' less than expected date '%s' so will quit table scroll ", rowNumber, actualDate, expectedDate));
                break;
            }
            rowNumber++;
        }
        return rowNumberList;
    }

    /**
     * helper function to get Column Index from the Table Header
     *
     * @param colName
     * @return
     * @throws Exception
     */
    public int getColumnIndexFromHeader(String colName) throws Exception {
        int colIndex = -1;
        waitForAnElementPresenceToBeLocatedBy(new ByChained(this.tableLocator, this.tableHeaderColsLocator), AutomationData.WAIT_TIME_20S);
        List<WebElement> headerCols = findElementsBy(new ByChained(this.tableLocator, this.tableHeaderColsLocator));
        for (int i = 0; i < headerCols.size(); i++) {
            if (headerCols.get(i).getAttribute("innerText").trim().equalsIgnoreCase(colName)) {
                colIndex = i;
            }
        }
        return colIndex;
    }

    /**
     * assert if sorting is present based on Status column , dataType ( string, date, integer) and sort type (ascending, descending)
     *
     * @param headColumnToCheckSorting
     * @param whatDataType
     * @param whatTypeSortingType
     * @param sortIndicatorAttribute
     * @param sortIndicatorAttributeValue
     * @param secsToTimeout
     * @throws Exception
     */
    public void assertFirstValueInColumnSorting(String headColumnToCheckSorting, WhatDataType whatDataType, WhatTypeSort
            whatTypeSortingType, String sortIndicatorAttribute,
                                                String sortIndicatorAttributeValue, int secsToTimeout) throws Exception {
        String attrFromScreen = "";
        WebElement sortIcon = null;
        WebElement previousBtn = null;
        WebElement nextBtn = null;
        this.defaultRowsPerTable = 20;
        int numbersOfRowsPerPage = 100;
        boolean nextDisabled, onlyOnePage = false;
        //Scrolling to the Header Column
        scrollToElement(findElementBy(new ByChained(this.tableLocator, this.tableHeaderColsLocator)));
        waitForElementToLoadBy(this.tableLocator, secsToTimeout);
        List<String> dataFromTable = new ArrayList<>();
        List<String> pendingData = new ArrayList<>();
        List<String> postedData = new ArrayList<>();
        int colIndex = getColumnIndexFromHeader(whatTypeSortingType, headColumnToCheckSorting, sortIndicatorAttribute, sortIndicatorAttributeValue, secsToTimeout);
        //check again sort indicator
        sortIcon = getElementChainedByAndTime(this.tableLocator, this.tableHeaderColSortIconAttribute, secsToTimeout);
        attrFromScreen = sortIcon.getAttribute(sortIndicatorAttribute);
        assertTrue(attrFromScreen.contains(sortIndicatorAttributeValue), "Checking sort icon indicator from screen - in assertColumnSorting()");
        List<WebElement> tableColValues;

        scrollToElement(new ByChained(this.paginationSection, this.numberOfTransactions));
        // get total number pf transactions from screen
        String totalTrx = getElementChainedByAndTime(this.paginationSection, this.numberOfTransactions, secsToTimeout)
                .getAttribute("innerText");
        String[] totalTrxNumber = new String[]{};
        if (isEnglish()) {
            totalTrxNumber = totalTrx.split(this.englishTrxSplitter);
        } else {
            totalTrxNumber = totalTrx.split(this.frenchTrxSplitter);
        }
        int numberOfTransactions = Integer.parseInt(totalTrxNumber[1]);

        // check if number of trx less than 20 to avoid selection of numbers per page, collect data and return
        if (numberOfTransactions <= this.defaultRowsPerTable) {
            // scroll back to start reading transactions
            scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));
            //Reading the SPAN - for the actual STATUS of the ROW rather than all the content
            tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
            for (int i = 0; i < tableColValues.size(); i++) {
                dataFromTable.add(tableColValues.get(i).getAttribute("innerText").split("\n")[0].trim());
                postedData.add(tableColValues.get(i).getAttribute("innerText").split("\n")[0].trim());
            }
        } else {
            // select rows per page
            scrollToElement(new ByChained(this.paginationSection, this.nextBTN));
            if (isElementExistsOnScreenBy(new ByChained(this.paginationSection, this.selectRowsPerPage)))
                selectRowsOnPage(numbersOfRowsPerPage, secsToTimeout);
            scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));
            tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
            scrollToElement(new ByChained(this.paginationSection, this.nextBTN));
            nextBtn = getElementChainedByAndTime(this.paginationSection, this.nextBTN, secsToTimeout);

            // check if it is only one page
            if (numberOfTransactions <= numbersOfRowsPerPage) {
                // assert user is in first page and only one page
                onlyOnePage = true;
                assertTrue(nextBtn.getAttribute("disabled") != null, "check if first page is active for one page only");
            } else {
                // assert user is in first page and multiple pages
                assertTrue(nextBtn.getAttribute("disabled") == null, "check if first page is active for multiple pages");
            }
            scrollToElement(new ByChained(this.paginationSection, this.previousBTN));
            // check first page
            previousBtn = getElementChainedByAndTime(this.paginationSection, this.previousBTN, secsToTimeout);
            assertTrue(previousBtn.getAttribute("disabled") != null, "check if first page is active");

            nextDisabled = nextBtn.getAttribute("disable") != null;
            int pageNumber = 0;
            while (!nextDisabled || onlyOnePage) {
                for (int i = 0; i < tableColValues.size(); i++) {
                    dataFromTable.add(tableColValues.get(i).getAttribute("innerText").split("\n")[0].trim());
                    postedData.add(tableColValues.get(i).getAttribute("innerText").split("\n")[0].trim());
                }
                // check pagination logic after each page and the last page
                scrollToElement(new ByChained(this.paginationSection, this.nextBTN));
                nextBtn = getElementChainedByAndTime(this.paginationSection, this.nextBTN, secsToTimeout);
                nextDisabled = nextBtn.getAttribute("disabled") != null;
                if (!nextDisabled) {
                    pageNumber += 1;
                    assertEquals(pageNumber * numbersOfRowsPerPage, dataFromTable.size(), "check if rows per page are proper in page: " + pageNumber);
                    nextBtn.click();
                    scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));
                    tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
                } else {
                    if (onlyOnePage) {
                        pageNumber += 1;
                        assertTrue(dataFromTable.size() <= numbersOfRowsPerPage, "check if rows per page are proper in page: " + pageNumber);
                        onlyOnePage = false;
                    }
                }
            }
        }
        assertSorting(pendingData, postedData, dataFromTable, whatDataType, whatTypeSortingType);
    }

    /**
     * assert if sorting is present based on Status column , dataType ( string, date, integer) and sort type (ascending, descending)
     *
     * @param headColumnToCheckSorting
     * @param whatDataType
     * @param whatTypeSortingType
     * @param sortIndicatorAttribute
     * @param sortIndicatorAttributeValue
     * @param secsToTimeout
     * @throws Exception
     */
    public void assertFirstValueNoNickNameInColumnSorting(String headColumnToCheckSorting, WhatDataType whatDataType, WhatTypeSort
            whatTypeSortingType, String sortIndicatorAttribute,
                                                          String sortIndicatorAttributeValue, int secsToTimeout) throws Exception {
        String attrFromScreen = "";
        WebElement sortIcon = null;
        this.defaultRowsPerTable = 20;
        int numbersOfRowsPerPage = 100;
        boolean nextDisabled, onlyOnePage = false;
        //Scrolling to the Header Column
        scrollToElement(findElementBy(new ByChained(this.tableLocator, this.tableHeaderColsLocator)));
        waitForElementToLoadBy(this.tableLocator, secsToTimeout);
        List<String> dataFromTable = new ArrayList<>();
        List<String> pendingData = new ArrayList<>();
        List<String> postedData = new ArrayList<>();
        WebElement previousBtn = null;
        WebElement nextBtn = null;
        int colIndex = getColumnIndexFromHeader(whatTypeSortingType, headColumnToCheckSorting, sortIndicatorAttribute, sortIndicatorAttributeValue, secsToTimeout);
        //check again sort indicator
        sortIcon = getElementChainedByAndTime(this.tableLocator, this.tableHeaderColSortIconAttribute, secsToTimeout);
        attrFromScreen = sortIcon.getAttribute(sortIndicatorAttribute);
        assertTrue(attrFromScreen.contains(sortIndicatorAttributeValue), "Checking sort icon indicator from screen - in assertColumnSorting()");
        List<WebElement> tableColValues;

        scrollToElement(new ByChained(this.paginationSection, this.numberOfTransactions));
        // get total number pf transactions from screen
        String totalTrx = getElementChainedByAndTime(this.paginationSection, this.numberOfTransactions, secsToTimeout)
                .getAttribute("innerText");
        String[] totalTrxNumber = new String[]{};
        if (isEnglish()) {
            totalTrxNumber = totalTrx.split(this.englishTrxSplitter);
        } else {
            totalTrxNumber = totalTrx.split(this.frenchTrxSplitter);
        }
        int numberOfTransactions = Integer.parseInt(totalTrxNumber[1]);

        // check if number of trx less than 20 to avoid selection of numbers per page, collect data and return
        if (numberOfTransactions <= this.defaultRowsPerTable) {
            // scroll back to start reading transactions
            scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));
            //Reading the SPAN - for the actual STATUS of the ROW rather than all the content
            tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
            for (int i = 0; i < tableColValues.size(); i++) {
                String tableColValue = tableColValues.get(i).getAttribute("innerText").split("\n")[0].trim();
                //Removing the Nick Name from the field
                if (tableColValue.contains("(")) {
                    tableColValue = tableColValue.substring(0, tableColValue.indexOf("("));
                }
                dataFromTable.add(tableColValue);
                postedData.add(tableColValue);
            }
        } else {
            // select rows per page
            scrollToElement(new ByChained(this.paginationSection, this.nextBTN));
            if (isElementExistsOnScreenBy(new ByChained(this.paginationSection, this.selectRowsPerPage)))
                selectRowsOnPage(numbersOfRowsPerPage, secsToTimeout);
            scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));
            tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
            scrollToElement(new ByChained(this.paginationSection, this.nextBTN));
            nextBtn = getElementChainedByAndTime(this.paginationSection, this.nextBTN, secsToTimeout);

            // check if it is only one page
            if (numberOfTransactions <= numbersOfRowsPerPage) {
                // assert user is in first page and only one page
                onlyOnePage = true;
                assertTrue(nextBtn.getAttribute("disabled") != null, "check if first page is active for one page only");
            } else {
                // assert user is in first page and multiple pages
                assertTrue(nextBtn.getAttribute("disabled") == null, "check if first page is active for multiple pages");
            }
            scrollToElement(new ByChained(this.paginationSection, this.previousBTN));
            // check first page
            previousBtn = getElementChainedByAndTime(this.paginationSection, this.previousBTN, secsToTimeout);
            assertTrue(previousBtn.getAttribute("disabled") != null, "check if first page is active");

            nextDisabled = nextBtn.getAttribute("disable") != null;
            int pageNumber = 0;
            while (!nextDisabled || onlyOnePage) {
                for (int i = 0; i < tableColValues.size(); i++) {
                    String tableColValue = tableColValues.get(i).getAttribute("innerText").split("\n")[0].trim();
                    //Removing the Nick Name from the field
                    if (tableColValue.contains("(")) {
                        tableColValue = tableColValue.substring(0, tableColValue.indexOf("("));
                    }
                    dataFromTable.add(tableColValue);
                    postedData.add(tableColValue);
                }
                // check pagination logic after each page and the last page
                scrollToElement(new ByChained(this.paginationSection, this.nextBTN));
                nextBtn = getElementChainedByAndTime(this.paginationSection, this.nextBTN, secsToTimeout);
                nextDisabled = nextBtn.getAttribute("disabled") != null;
                if (!nextDisabled) {
                    pageNumber += 1;
                    assertEquals(pageNumber * numbersOfRowsPerPage, dataFromTable.size(), "check if rows per page are proper in page: " + pageNumber);
                    nextBtn.click();
                    scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));
                    tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
                } else {
                    if (onlyOnePage) {
                        pageNumber += 1;
                        assertTrue(dataFromTable.size() <= numbersOfRowsPerPage, "check if rows per page are proper in page: " + pageNumber);
                        onlyOnePage = false;
                    }
                }
            }
        }
        assertSorting(pendingData, postedData, dataFromTable, whatDataType, whatTypeSortingType);
    }


    /**
     * Get All rows and return Map of <row,Map<rowNumber,object>>
     *
     * @param
     * @throws Exception
     * @Returns - Map of row Number & Map of Column/Val Key and Corresponding Text of that Row
     */
    public Map<Integer, Map<String, String>> getTableData(int numbersOfRowsPerPage) throws Exception {
        //Scrolling to the Header Column
        boolean nextDisabled, onlyOnePage = false;
        this.defaultRowsPerTable = 20;
        scrollToElement(findElementBy(new ByChained(this.tableLocator, this.tableHeaderColsLocator)));
        Map<Integer, Map<String, String>> dataFromTable = new ConcurrentHashMap<>();
        Map<String, String> rowValue;
        WebElement nextBtn = null;
        scrollToElement(new ByChained(this.paginationSection, this.numberOfTransactions));
        // get total number pf transactions from screen
        String totalTrx = getElementChainedByAndTime(this.paginationSection, this.numberOfTransactions, AutomationData.WAIT_TIME_10S)
                .getAttribute("innerText");
        String[] totalTrxNumber = new String[]{};
        if (isEnglish()) {
            totalTrxNumber = totalTrx.split(this.englishTrxSplitter);
        } else {
            totalTrxNumber = totalTrx.split(this.frenchTrxSplitter);
        }
        int numberOfTransactions = Integer.parseInt(totalTrxNumber[1]);
        // check if number of trx less than 20 to avoid selection of numbers per page, collect data and return
        if (numberOfTransactions <= this.defaultRowsPerTable) {
            // scroll back to start reading transactions
            scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));
            List<WebElement> allRow = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(".//tr")));
            List<WebElement> headerCols = getElementsChainedByAndTime(this.tableLocator, this.tableHeaderColsLocator, AutomationData.WAIT_TIME_20S);
            int rowNumber = 1;
            for (WebElement row : allRow) {
                rowValue = new ConcurrentHashMap<>();
                for (int i = 0; i < headerCols.size(); i++) {
                    WebElement webElement = row.findElement(By.xpath(String.format("./td[%s]", i + 1)));
                    if(i == 0)
                        scrollToElement(webElement);
                    String actVal = webElement.getText().replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", "");
                    rowValue.put(headerCols.get(i).getAttribute("innerText").trim(), actVal);
                }
                dataFromTable.put(rowNumber, rowValue);
                rowNumber++;
            }
        } else {
            // select rows per page
            scrollToElement(new ByChained(this.paginationSection, this.nextBTN));
            if (isElementExistsOnScreenBy(new ByChained(this.paginationSection, this.selectRowsPerPage)))
                selectRowsOnPage(numbersOfRowsPerPage, AutomationData.WAIT_TIME_10S);
            scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));
            scrollToElement(new ByChained(this.paginationSection, this.nextBTN));
            nextBtn = getElementChainedByAndTime(this.paginationSection, this.nextBTN, AutomationData.WAIT_TIME_10S);
            // check if it is only one page
            if (numberOfTransactions <= numbersOfRowsPerPage) {
                // assert user is in first page and only one page
                onlyOnePage = true;
            }
            // check first page
            nextDisabled = nextBtn.getAttribute("disable") != null;
            int pageNumber = 0;
            scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColsLocator));
            List<WebElement> headerCols = getElementsChainedByAndTime(this.tableLocator, this.tableHeaderColsLocator, AutomationData.WAIT_TIME_20S);
            List<WebElement> allRow = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(".//tr")));
            int rowNumber = 1;
            while (!nextDisabled || onlyOnePage) {
                for (WebElement row : allRow) {
                    rowValue = new ConcurrentHashMap<>();
                    for (int i = 0; i < headerCols.size(); i++) {
                        WebElement webElement = row.findElement(By.xpath(String.format("./td[%s]", i + 1)));
                        if(i == 0) //scrolling only for the first column in the row. no benefit of scrolling for each column.
                            scrollToElement(webElement);
                        String actVal = webElement.getText().replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", "");
                        rowValue.put(headerCols.get(i).getAttribute("innerText").trim(), actVal);
                    }
                    dataFromTable.put(rowNumber, rowValue);
                    rowNumber++;
                }
                // check pagination logic after each page and the last page
                scrollToElement(new ByChained(this.paginationSection, this.nextBTN));
                nextBtn = getElementChainedByAndTime(this.paginationSection, this.nextBTN, AutomationData.WAIT_TIME_10S);
                nextDisabled = nextBtn.getAttribute("disabled") != null;
                if (!nextDisabled) {
                    pageNumber += 1;
                    assertEquals(pageNumber * numbersOfRowsPerPage, dataFromTable.size(), "check if rows per page are proper in page: " + pageNumber);
                    nextBtn.click();
                    scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));
                    allRow = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(".//tr")));
                } else {
                    if (onlyOnePage) {
                        pageNumber += 1;
                        assertTrue(dataFromTable.size() <= numbersOfRowsPerPage, "check if rows per page are proper in page: " + pageNumber);
                        onlyOnePage = false;
                    }
                }
            }
            scrollToElement(new ByChained(this.paginationSection, this.nextBTN));
            if (isElementExistsOnScreenBy(new ByChained(this.paginationSection, this.selectRowsPerPage)))
                selectRowsOnPage(this.defaultRowsPerTable, AutomationData.WAIT_TIME_10S);
            if (isElementExistsOnScreenBy(new ByChained(this.paginationSection, this.selectRowsPerPage)))
                selectRowsOnPage(numbersOfRowsPerPage, AutomationData.WAIT_TIME_10S);
            scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));
        }

        return dataFromTable;
    }

    /**
     * retrieve a HASHMAP<String, List<Object>> of transactions from table grouped by card used in transaction. Used in filtering
     *
     * @param columnToRead
     * @param whatTypeSort
     * @param whatDataType
     * @param secsToTimeout
     * @return
     * @throws Exception
     */
    public HashMap<String, List<Object>> getGroupedTableColumnValues
    (String columnToRead, WhatTypeSort whatTypeSort, WhatDataType whatDataType, int numbersOfRowsPerPage,
     int secsToTimeout) throws Exception {
        boolean nextDisabled, onlyOnePage = false;
        this.defaultRowsPerTable = 20;
        HashMap<String, List<Object>> colGroupedFromTable = new HashMap<>();
        String initialGroupBy = "";
        String strValueGroupBy = "";
        waitForAnElementPresenceToBeLocatedBy(new ByChained(this.tableLocator, this.tableHeaderColsLocator), secsToTimeout);
        scrollToElement(findElementBy(new ByChained(this.tableLocator, this.tableHeaderColsLocator)));
        List<Object> dataFromTable = new ArrayList<>();
        int colIndex = getColumnIndexFromHeader(whatTypeSort, columnToRead, "", "", secsToTimeout);
        waitForAnElementPresenceToBeLocatedBy(new ByChained(this.tableLocator, this.tableBodyLocator, this.tableRowsLocator), secsToTimeout);

        scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));
        List<WebElement> tableRowValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, this.tableRowsLocator));

        //select rows per page
        scrollToElement(new ByChained(this.paginationSection, this.nextBTN));
        WebElement nextBtn = getElementChainedByAndTime(this.paginationSection, this.nextBTN, secsToTimeout);
        if (isElementExistsOnScreenBy(new ByChained(this.paginationSection, this.selectRowsPerPage)))
            selectRowsOnPage(numbersOfRowsPerPage, secsToTimeout);

        // get total number pf transactions from screen
        String totalTrx = getElementChainedByAndTime(this.paginationSection, this.numberOfTransactions, secsToTimeout)
                .getAttribute("innerText");
        String[] totalTrxNumber = new String[]{};
        if (isEnglish()) {
            totalTrxNumber = totalTrx.split(this.englishTrxSplitter);
        } else {
            totalTrxNumber = totalTrx.split(this.frenchTrxSplitter);
        }
        int numberOfTransactions = Integer.parseInt(totalTrxNumber[1]);

        // check if it is only one page
        if (numberOfTransactions <= numbersOfRowsPerPage) {
            // assert user is in first page and only one page
            onlyOnePage = true;
            assertTrue(nextBtn.getAttribute("disabled") != null, "check if first page is active for one page only");
        } else {
            // assert user is in first page and multiple pages
            assertTrue(nextBtn.getAttribute("disabled") == null, "check if first page is active for multiple pages");
        }
        scrollToElement(new ByChained(this.paginationSection, this.previousBTN));
        // check first page
        WebElement previousBtn = getElementChainedByAndTime(this.paginationSection, this.previousBTN, secsToTimeout);
        assertTrue(previousBtn.getAttribute("disabled") != null, "check if first page is active");

        nextDisabled = nextBtn.getAttribute("disable") != null;

        int numberOfGroupBy = 0; // used to check transactions per page
        int pageNumber = 0;
        while (!nextDisabled || onlyOnePage) {
            for (WebElement rowValue : tableRowValues) {
                if (rowValue.findElements(this.groupBy).size() > 0) {
                    numberOfGroupBy += 1;
                    strValueGroupBy = rowValue.findElement(this.groupBy).getAttribute("innerText").trim();
                    // initial groupBy changed
                    if (initialGroupBy.equals("")) {
                        initialGroupBy = strValueGroupBy;
                    } else {
                        // save collected data when groupBy row is changed
                        colGroupedFromTable.put(initialGroupBy.substring(initialGroupBy.length() - 4), dataFromTable);
                        // re-init data collector
                        dataFromTable = new ArrayList<>();
                        //re-init groupBy
                        initialGroupBy = strValueGroupBy;
                    }
                } else {
                    if (strValueGroupBy.equals(initialGroupBy)) {
                        String dataToBeAdded = rowValue.findElement(By.xpath(String.format(".//td[%s]", colIndex + 1)))
                                .getAttribute("innerText").trim();
                        if (whatDataType == WhatDataType.DATE)
                            dataFromTable.add(common.getDateFromString(dataToBeAdded));
                        else
                            dataFromTable.add(dataToBeAdded);
                    }
                }
            }
            // check pagination logic after each page and the last page
            scrollToElement(new ByChained(this.paginationSection, this.nextBTN));
            nextBtn = getElementChainedByAndTime(this.paginationSection, this.nextBTN, secsToTimeout);
            nextDisabled = nextBtn.getAttribute("disabled") != null;
            if (!nextDisabled) {
                // check transactions to be in sync with rows per page
                pageNumber += 1;
                assertEquals(this.defaultRowsPerTable, tableRowValues.size() - numberOfGroupBy, "check if rows per page are proper in page: " + pageNumber);
                // reset numbers of groupBy per page to 0 for next page iteration
                numberOfGroupBy = 0;
                nextBtn.click();
                scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));
                tableRowValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
            } else {
                if (onlyOnePage) {
                    pageNumber += 1;
                    assertTrue(tableRowValues.size() - numberOfGroupBy <= numbersOfRowsPerPage, "check if rows per page (only one page) are proper in page: " + pageNumber);
                    onlyOnePage = false;
                    numberOfGroupBy = 0;
                }
            }
        }
        // save last groupBy Data
        colGroupedFromTable.put(strValueGroupBy.substring(strValueGroupBy.length() - 4), dataFromTable);
        return colGroupedFromTable;
    }

    public void selectRowsOnPage(int rowsNumber, int secsToTimeout) throws Exception {
        switch (rowsNumber) {
            case 50 -> {
                common.selectMenuAndClickOnOption(new ByChained(this.paginationSection, this.selectRowsPerPage),
                        1, "50", secsToTimeout);
                this.defaultRowsPerTable = rowsNumber;
            }
            case 100 -> {
                common.selectMenuAndClickOnOption(new ByChained(this.paginationSection, this.selectRowsPerPage),
                        2, "100", secsToTimeout);
                this.defaultRowsPerTable = rowsNumber;
            }
            default -> {
                common.selectMenuAndClickOnOption(new ByChained(this.paginationSection, this.selectRowsPerPage),
                        0, "20", secsToTimeout);
                this.defaultRowsPerTable = 20;
            }

        }
    }


    // **************************************************************************************************************************
    // OLD sorting methods to be used by Vivek in POD1 for R0/R1 they will become obsolete in R2 when pagination will be applied for POD1 - Bill Payment
    //Remove all references and methods in Commons also

    /**
     * assert if default sorting is present based on column- always transaction date date
     *
     * @param headColumnToCheckSorting
     * @param whatDataType
     * @param sortIndicatorAttribute
     * @param sortIndicatorAttributeValue
     * @param secsToTimeout
     * @throws Exception
     */
    public void assertDefaultSortingOLD(String headColumnToCheckSorting, WhatDataType whatDataType, String
            sortIndicatorAttribute, String sortIndicatorAttributeValue, int secsToTimeout) throws Exception {
        String attrFromScreen = "";
        WebElement sortIcon = null;
        scrollToElement(findElementBy(new ByChained(this.tableLocator, this.tableHeaderColsLocator)));

        WhatTypeSort sortType = getInitialSortType(whatDataType);
        List<String> dataFromTable = new ArrayList<>();
        Boolean isDescrCol = headColumnToCheckSorting.equals(this.tableDescriptionColumnName);
        List<String> pendingData = new ArrayList<>();
        List<String> postedData = new ArrayList<>();
        List<WebElement> tableDescriptionValues = null;
        int colIndex = getColumnIndexFromHeader(WhatTypeSort.DEFAULT, headColumnToCheckSorting, "", "", secsToTimeout);

        //check again sort indicator
        sortIcon = getElementChainedByAndTime(this.tableLocator, this.tableHeaderColSortIconAttribute, secsToTimeout);
        attrFromScreen = sortIcon.getAttribute(sortIndicatorAttribute);
        assertTrue(attrFromScreen.contains(sortIndicatorAttributeValue), "Checking sort icon indicator from screen - in assertDefaultSorting()");

        List<WebElement> tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
        if (!isDescrCol) {
            int descriptionIndex = getColumnIndexFromHeader(this.tableDescriptionColumnName);
            tableDescriptionValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", descriptionIndex + 1))));
        } else {
            tableDescriptionValues = tableColValues;
        }

        for (int i = 0; i < tableColValues.size(); i++) {
            String colData;
            if (tableColValues.get(i).findElements(dataLink).isEmpty()) {
                colData = tableColValues.get(i).getAttribute("innerText").trim();
            } else {
                colData = tableColValues.get(i).getAttribute("innerText").trim().split("\n")[0];
            }
            List pendingRowCount = findElementsBy(new ByChained(this.tableLocator, this.pendingRows));
            int pendingRowsSize = pendingRowCount.size();
            dataFromTable.add(colData);
            if (pendingRowsSize > 0) {
                if (i < pendingRowsSize) {
                    pendingData.add(colData);
                } else {
                    postedData.add(colData);
                }
            } else {
                postedData.add(colData);
            }

        }
        assertSorting(pendingData, postedData, dataFromTable, whatDataType, sortType);
    }


    /**
     * Get all the values of a specific column in form of List
     *
     * @param columnToRead
     * @param whatTypeSort
     * @param secsToTimeout
     * @throws Exception
     */
    public List<String> getTableColumnValuesOLD(String columnToRead, WhatTypeSort whatTypeSort, int secsToTimeout) throws
            Exception {
        waitForAnElementPresenceToBeLocatedBy(new ByChained(this.tableLocator, this.tableHeaderColsLocator), secsToTimeout);
        scrollToElement(findElementBy(new ByChained(this.tableLocator, this.tableHeaderColsLocator)));
        List<String> dataFromTable = new ArrayList<>();
        int colIndex = getColumnIndexFromHeader(whatTypeSort, columnToRead, "", "", secsToTimeout);
        scrollToElement(findElementBy(new ByChained(this.tableLocator, this.tableBodyLocator, this.tableRowsLocator)));
        waitForElementToLoadBy(new ByChained(this.tableLocator, this.tableBodyLocator, this.tableRowsLocator), secsToTimeout);
        List<WebElement> tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
        for (WebElement colValue : tableColValues) {
            dataFromTable.add(colValue.getAttribute("innerText").trim());
        }
        return dataFromTable;
    }

    /**
     * assert if initial sorting is present based on column dataType ( string, date, integer) and initial sort
     *
     * @param headColumnToCheckSorting
     * @param whatDataType
     * @param sortIndicatorAttribute
     * @param sortIndicatorAttributeValue
     * @param secsToTimeout
     * @throws Exception
     */
    public void assertInitialSortingOLD(String headColumnToCheckSorting, WhatDataType whatDataType, String
            sortIndicatorAttribute,
                                        String sortIndicatorAttributeValue, int secsToTimeout) throws Exception {
        String attrFromScreen = "";
        WebElement sortIcon = null;
        WhatTypeSort sortType = null;
        scrollToElement(findElementBy(new ByChained(this.tableLocator, this.tableHeaderColsLocator)));
        waitForElementToLoadBy(this.tableLocator, secsToTimeout);
        List<String> dataFromTable = new ArrayList<>();

        /*if headColumnToCheckSorting is onHoldSince or moneyAvailableLabel then initial sorting is changed to ascending
         - adding this validation for this reason */

        if (headColumnToCheckSorting.equalsIgnoreCase(LocaleWeb.Table.onHoldSinceLabel) ||
                headColumnToCheckSorting.equalsIgnoreCase(LocaleWeb.Table.moneyAvailableLabel)) {
            sortType = WhatTypeSort.ASCENDING;
        } else {
            sortType = getInitialSortType(whatDataType);
        }
        Boolean isDescrCol = headColumnToCheckSorting.equals(this.tableDescriptionColumnName);
        List<String> pendingData = new ArrayList<>();
        List<String> postedData = new ArrayList<>();
        List<WebElement> tableDescriptionValues = null;
        int colIndex = getColumnIndexFromHeader(WhatTypeSort.INITIAL, headColumnToCheckSorting, sortIndicatorAttribute, sortIndicatorAttributeValue, secsToTimeout);

        //check again sort indicator
        sortIcon = getElementChainedByAndTime(this.tableLocator, this.tableHeaderColSortIconAttribute, secsToTimeout);
        attrFromScreen = sortIcon.getAttribute(sortIndicatorAttribute);
        assertTrue(attrFromScreen.contains(sortIndicatorAttributeValue), "Checking sort icon indicator from screen - in assertInitialSorting()");

        List<WebElement> tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
        if (!isDescrCol) {
            int descriptionIndex = getColumnIndexFromHeader(this.tableDescriptionColumnName);
            tableDescriptionValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", descriptionIndex + 1))));
        } else {
            tableDescriptionValues = tableColValues;
        }
        for (int i = 0; i < tableColValues.size(); i++) {
            String colData;
            if (tableColValues.get(i).findElements(dataLink).isEmpty()) {
                colData = tableColValues.get(i).getAttribute("innerText").trim();
            } else {
                colData = tableColValues.get(i).getAttribute("innerText").trim().split("\n")[0];
            }
            List pendingRowCount = findElementsBy(new ByChained(this.tableLocator, this.pendingRows));
            int pendingRowsSize = pendingRowCount.size();
            dataFromTable.add(colData);
            if (pendingRowsSize > 0) {
                if (i < pendingRowsSize) {
                    pendingData.add(colData);
                } else {
                    postedData.add(colData);
                }
            } else {
                postedData.add(colData);
            }
        }
        assertSorting(pendingData, postedData, dataFromTable, whatDataType, sortType);
    }

    /**
     * assert if sorting is present based on column , dataType ( string, date, integer) and sort type (ascending, descending)
     *
     * @param headColumnToCheckSorting
     * @param whatDataType
     * @param whatTypeSortingType
     * @param sortIndicatorAttribute
     * @param sortIndicatorAttributeValue
     * @param secsToTimeout
     * @throws Exception
     */
    public void assertColumnSortingOLD(String headColumnToCheckSorting, WhatDataType whatDataType, WhatTypeSort
            whatTypeSortingType, String sortIndicatorAttribute,
                                       String sortIndicatorAttributeValue, int secsToTimeout) throws Exception {
        String attrFromScreen = "";
        WebElement sortIcon = null;
        scrollToElement(findElementBy(new ByChained(this.tableLocator, this.tableHeaderColsLocator)));
        waitForElementToLoadBy(this.tableLocator, secsToTimeout);
        Boolean isDescrCol = headColumnToCheckSorting.equals(this.tableDescriptionColumnName);
        List<String> dataFromTable = new ArrayList<>();
        List<String> pendingData = new ArrayList<>();
        List<String> postedData = new ArrayList<>();
        int colIndex = getColumnIndexFromHeader(whatTypeSortingType, headColumnToCheckSorting, sortIndicatorAttribute, sortIndicatorAttributeValue, secsToTimeout);
        List<WebElement> tableDescriptionValues = null;

        //check again sort indicator
        sortIcon = getElementChainedByAndTime(this.tableLocator, this.tableHeaderColSortIconAttribute, secsToTimeout);
        attrFromScreen = sortIcon.getAttribute(sortIndicatorAttribute);
        assertTrue(attrFromScreen.contains(sortIndicatorAttributeValue), "Checking sort icon indicator from screen - in assertColumnSorting()");

        List<WebElement> tableColValues;
        tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));

        if (!isDescrCol) {
            int descriptionIndex = getColumnIndexFromHeader(this.tableDescriptionColumnName);
            tableDescriptionValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", descriptionIndex + 1))));
        } else {
            tableDescriptionValues = tableColValues;
        }
        for (int i = 0; i < tableColValues.size(); i++) {
            String colData;
            if (tableColValues.get(i).findElements(dataLink).isEmpty()) {
                colData = tableColValues.get(i).getAttribute("innerText").trim();
            } else {
                colData = tableColValues.get(i).getAttribute("innerText").trim().split("\n")[0];
            }
            List pendingRowCount = findElementsBy(new ByChained(this.tableLocator, this.pendingRows));
            int pendingRowsSize = pendingRowCount.size();
            dataFromTable.add(colData);
            if (pendingRowsSize > 0) {
                if (i < pendingRowsSize) {
                    pendingData.add(colData);
                } else {
                    postedData.add(colData);
                }
            } else {
                postedData.add(colData);
            }
        }
        assertSorting(pendingData, postedData, dataFromTable, whatDataType, whatTypeSortingType);
    }

    /**
     * Get all the Elements of a Row from the Table on current Page
     *
     * @param rowToRead
     * @return - Map of Column Hdr as Key and Corresponding WebElement of that Row
     * @throws Exception
     */
    public Map<String, WebElement> getTableRowElements(int rowToRead) throws Exception {
        scrollToElement(findElementBy(new ByChained(this.tableLocator, this.tableHeaderColsLocator)));
        Map<String, WebElement> dataFromTable = new HashMap<>();
        waitForAnElementPresenceToBeLocatedBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//tr[%s]/td", rowToRead))), AutomationData.WAIT_TIME_30S);
        List<WebElement> rowColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//tr[%s]/td", rowToRead))));
        List<WebElement> headerCols = getElementsChainedByAndTime(this.tableLocator, this.tableHeaderColsLocator, AutomationData.WAIT_TIME_20S);
        int headerColCount = 0;
        for (WebElement colValue : rowColValues) {
            scrollToElement(colValue);
            if (headerColCount < headerCols.size()) {
                String key = headerCols.get(headerColCount).getAttribute("innerText").trim().toLowerCase();
                dataFromTable.put(key, colValue);
            } else {
                dataFromTable.put(colValue.getText().toLowerCase().trim(), colValue);
            }
            headerColCount++;
        }
        return dataFromTable;
    }


    /**
     * Search an item in a table by it's inner text by providing 'Text Of the Item To Find', In Which Column To Find
     * This will search for this text and return the row number where the text is present.
     * Note that returned Row Number = 1 means the 1st row in table with values and not the Header of the table.
     *
     * @param textToFind          - Pass this text as string. Search for this text in the desired column of a table
     * @param inWhichColumnToFind - Pass the column name as string. This column will be searched for the expected text
     * @throws Exception
     */
    public int getRowNumberWithTextInASpecificColumn(String textToFind, String inWhichColumnToFind) throws Exception {
        scrollToElement(findElementBy(new ByChained(this.tableLocator, this.tableHeaderColsLocator)));
        List<WebElement> tableColValues = new ArrayList<>();
        int rowNum = 0;
        // Searching for the Column by it's header name
        int colIndex = getColumnIndexFromHeader(Table.WhatTypeSort.DEFAULT, inWhichColumnToFind, "", "", AutomationData.WAIT_TIME_10S);
        //Get all elements present in that column
        tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format("//td[%s]", colIndex + 1))));
        // Check all the elements which matches the TextToFind and find it's row num
        for (int i = 0; i < tableColValues.size(); i++) {
            if (tableColValues.get(i).getAttribute("innerText").trim().contains(textToFind)) {
                rowNum = i+1;
                break;
            }
        }
        return rowNum;
    }

    /**
     * This method will help in clicking on any item in a Table by passing the Column Name, Row Number, and the Xpath of the Element to Click
     *
     * @param columnName          - Column Name where the element has to be clicked
     * @param rowNum              - Row number where the element has to be clicked. Header is not counted as row.
     * @param elementXpathToClick - XPath of the element which has to be clicked
     * @throws Exception
     */
    public void clickDesiredElementByColNameAndRowNum(String columnName, int rowNum, String elementXpathToClick) throws Exception {
        scrollToElement(findElementBy(new ByChained(this.tableLocator, this.tableHeaderColsLocator)));
        WebElement myElement = null;
        // Searching for the Column by it's header name
        int colIndex = getColumnIndexFromHeader(WhatTypeSort.DEFAULT, columnName, "", "", AutomationData.WAIT_TIME_10S);
        // Searching for the element in the specific row and column by it's xpath
        try {
            myElement = findElementBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//tr[%d]//td[%d]//%s", rowNum, colIndex, elementXpathToClick))));
            Logger.logComment("Expected element is found in the desired position");
            myElement.click();
        } catch (NoSuchElementException e) {
            Logger.logComment("Could not find the expected element");
        }

    }

    /**
     * table sorting if results present in one page for amount column , dataType ( string, date, integer) and sort type (ascending, descending)
     *
     * @param tableColValues
     * @param whatDataType
     * @param whatTypeSortingType
      * @throws Exception
     */
    public void columnRGMTSortPage(List<WebElement> tableColValues, WhatDataType whatDataType, WhatTypeSort whatTypeSortingType) throws Exception {
        List<String> dataFromTable = new ArrayList<>();
        List<String> pendingData = new ArrayList<>();
        List<String> postedData = new ArrayList<>();
        for (int i = 0; i < tableColValues.size(); i++) {
            String colData;
            if (tableColValues.get(i).findElements(dataLink).isEmpty()) {
                colData = tableColValues.get(i).getAttribute("innerText").trim().split("\n")[0];
                colData=colData.replaceAll(",","").replaceAll(" ","").replace(LocaleWeb.RGMT.rgmtSenderLocalCurrency,"");
            } else { colData = tableColValues.get(i).getAttribute("innerText").trim().split("\n")[0]; }
            List<WebElement> pendingRowCount = findElementsBy(pendingRows);
            int pendingRowsSize = pendingRowCount.size();
            dataFromTable.add(colData);
            if (pendingRowsSize > 0) {
                if (i < pendingRowsSize) { pendingData.add(colData);
                } else { postedData.add(colData); }
            } else { postedData.add(colData);  }
        }
        assertSorting(pendingData, postedData, dataFromTable, whatDataType, whatTypeSortingType);
    }

    /**
     * table sorting if results present in one page for amount column , dataType ( string, date, integer) and sort type (ascending, descending)
     *
     * @param headColumnToCheckSorting
     * @param whatDataType
     * @param whatTypeSortingType
     * @param sortIndicatorAttribute
     * @param sortIndicatorAttributeValue
     * @param secsToTimeout
     * @throws Exception
     */
    public void columnRGMTSortMultiplePages(String headColumnToCheckSorting, WhatDataType whatDataType, WhatTypeSort
            whatTypeSortingType, String sortIndicatorAttribute,
                                            String sortIndicatorAttributeValue, int numbersOfRowsPerPage, int secsToTimeout) throws Exception {
        List<String> dataFromTable = new ArrayList<>();
        List<String> pendingData = new ArrayList<>();
        List<String> postedData = new ArrayList<>();
        List<WebElement> tableColValues;
        List<WebElement> tableDescriptionValues;
        WebElement nextBtn;
        WebElement previousBtn;
        boolean nextDisabled, onlyOnePage = false;
        int colIndex = getColumnIndexFromHeader(whatTypeSortingType, headColumnToCheckSorting, sortIndicatorAttribute, sortIndicatorAttributeValue, secsToTimeout);
        boolean isDescrCol = headColumnToCheckSorting.equals(this.tableDescriptionColumnName);
        scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));
        tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
        scrollToElement(new ByChained(this.paginationSection, this.nextBTN));
        nextBtn = getElementChainedByAndTime(this.paginationSection, this.nextBTN, secsToTimeout);
        // check if it is only one page
        String totalTrx = getElementChainedByAndTime(this.paginationSection, this.numberOfTransactions, secsToTimeout)
                .getAttribute("innerText");
        String[] totalTrxNumber;
        if (isEnglish()) { totalTrxNumber = totalTrx.split(this.englishTrxSplitter);
        } else { totalTrxNumber = totalTrx.split(this.frenchTrxSplitter); }
        int numberOfTransactions = Integer.parseInt(totalTrxNumber[1]);
        if (numberOfTransactions <= numbersOfRowsPerPage) { onlyOnePage = true; }
        scrollToElement(new ByChained(this.paginationSection, this.previousBTN));
        // check first page
        nextDisabled = nextBtn.getAttribute("disable") != null;
        int pageNumber = 0;
        while (!nextDisabled || onlyOnePage) {
            onlyOnePage = false;
            for (int i = 0; i < tableColValues.size(); i++) {
                String colData;
                if (tableColValues.get(i).findElements(dataLink).isEmpty()) {
                    colData = tableColValues.get(i).getAttribute("innerText").trim().split("\n")[0];
                    colData=colData.replaceAll(",","").replaceAll(" ","").replace(LocaleWeb.RGMT.rgmtSenderLocalCurrency,"");
                } else { colData = tableColValues.get(i).getAttribute("innerText").trim().split("\n")[0]; }
                List<WebElement> pendingRowCount = findElementsBy(pendingRows);
                int pendingRowsSize = pendingRowCount.size();
                dataFromTable.add(colData);
                if (pendingRowsSize > 0) {
                    if (i < pendingRowsSize) { pendingData.add(colData);
                    } else { postedData.add(colData); }
                } else { postedData.add(colData);  }
            }
            // check pagination logic after each page and the last page
            scrollToElement(new ByChained(this.paginationSection, this.nextBTN));
            nextBtn = getElementChainedByAndTime(this.paginationSection, this.nextBTN, secsToTimeout);
            nextDisabled = nextBtn.getAttribute("disabled") != null;
            if (nextDisabled) {
                if (onlyOnePage) {
                    /// check if only one page
                    assertTrue(tableColValues.size() <= this.defaultRowsPerTable, "check if rows per page are proper (only one page)  in page: " + pageNumber + 1);
                    onlyOnePage = false;
                    assertEquals(numberOfTransactions, pendingData.size() + postedData.size(), "check total transaction number");
                    String lastPage = getElementChainedByAndTime(this.paginationSection, this.numbersOfLastPage, secsToTimeout).getAttribute("innerText");
                    assertEquals(Integer.parseInt(lastPage), pageNumber + 1, "check total number of pages");
                } else {
                    assertEquals(numberOfTransactions, pendingData.size() + postedData.size(), "check total transaction number");
                    String lastPage = getElementChainedByAndTime(this.paginationSection, this.numbersOfLastPage, secsToTimeout).getAttribute("innerText");
                    assertEquals(Integer.parseInt(lastPage), pageNumber + 1, "check total number of pages");
                }
            } else {
                // check pagination logic for each page
                pageNumber += 1;
                assertEquals(pageNumber * this.defaultRowsPerTable, pendingData.size() + postedData.size(), "check if rows per page are proper in page: " + pageNumber);
                nextBtn.click();
                scrollToElement(new ByChained(this.paginationSection, this.previousBTN));
                // check if user is not in first page
                previousBtn = getElementChainedByAndTime(this.paginationSection, this.previousBTN, secsToTimeout);
                assertTrue(previousBtn.getAttribute("disabled") == null, "check if first page is active");
                scrollToElement(new ByChained(this.tableLocator, this.tableHeaderColSortIconAttribute));
                // reading again values from screen from new page
                tableColValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", colIndex + 1))));
                if (!isDescrCol) {
                    int descriptionIndex = getColumnIndexFromHeader(this.tableDescriptionColumnName);
                    tableDescriptionValues = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(String.format(".//td[%s]", descriptionIndex + 1))));
                } else { tableDescriptionValues = tableColValues; }
            }
        }
        assertSorting(pendingData, postedData, dataFromTable, whatDataType, whatTypeSortingType);
    }


}
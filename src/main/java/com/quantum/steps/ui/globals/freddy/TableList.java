package com.quantum.steps.ui.globals.freddy;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;

import java.util.ArrayList;
import java.util.List;

import static com.quantum.locale.LocaleBase.isEnglish;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class TableList extends PageObject_Base {
    private By tableLocator;
    private By tableBodyLocator;
    private By tableEmptyBodyLocator;
    private String englishTrxSplitter = "of ";
    private String frenchTrxSplitter = "de ";
    private final By emptyTitle = By.xpath(".//*[contains(@class,'fdc-subtitle1')]");
    private final By emptySubTitle = By.xpath(".//*[contains(@class,'fdc-body1 regular')]");

    // pagination area
    public By paginationSection = By.xpath("//fdc-pagination"); // parent locator

    private By previousBTN = By.xpath(".//li[contains(@class,'pagination-previous')]//button");
    public By nextBTN = By.xpath(".//li[contains(@class,'pagination-next')]//button");

    private By selectRowsPerPage = By.xpath(".//*[contains(@id,'rows-per-page')]");

    private By numberOfTransactions = By.xpath(".//*[@class='fdc-body2 pagination-range-label']");
    //Current Default Value selected on the Table for Pagination is set to 20
    //Pagination Button and Drop down are enabled post this limit is reached
    int defaultRowsPerTable = 20;

    //In case multiple Table component are seen on the page like Transfer History and Upcoming Transfers
    //Unique Pagination component needs to set
    public void setPaginationSection(By paginationSection) {
        this.paginationSection = paginationSection;
    }

    public enum WhatDataType {
        STRING,
        INTEGER,
        DATE,
        FREQUENCY
    }

    /**
     * using builder pattern because lots of params used for table constructor and we are creating
     * a fluent way of constructing table, providing an intuitive way of passing locators.
     * see steps on how this will be constructed
     */
    public static class Builder {
        private By tableLocator;
        private By tableBodyLocator;
        private By tableEmptyBodyLocator;

        public Builder(By tableLocator) {
            this.tableLocator = tableLocator;
        }

        public Builder withBody(By tableBodyLocator) {
            this.tableBodyLocator = tableBodyLocator;
            return this;
        }

        public Builder withEmptyBody(By tableEmptyBodyLocator) {
            this.tableEmptyBodyLocator = tableEmptyBodyLocator;
            return this;
        }

        public TableList build() {
            TableList table = new TableList();
            table.tableLocator = this.tableLocator;
            table.tableBodyLocator = this.tableBodyLocator;
            table.tableEmptyBodyLocator = this.tableEmptyBodyLocator;
            return table;
        }
    }

    /**
     * Mandatory private constructor as we are using the builder pattern for TableList, its constructor is made private
     *
     */
    private TableList() {
    }


    /**
     * check if a table is empty based on the locators from constructor
     *
     * @param secsToTimeout - Timeout
     * @return Table empty true/false
     */
    public Boolean isEmptyTable(boolean isFromFiltering, int secsToTimeout) {
        boolean isEmpty;
        try {
            waitForAnElementPresenceToBeLocatedBy(this.tableLocator, secsToTimeout);
            scrollToElement(findElementBy(new ByChained(this.tableLocator, this.tableEmptyBodyLocator)));
            waitForElementToLoadBy(this.tableLocator, secsToTimeout);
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
            Logger.logAction(String.format("Table '%s' is not empty", this.tableLocator));
        }
        return isEmpty;
    }



    /**
     * Search row that matches search criteria of the passed Strings and return the Row
     *
     * @param listOfValuesToSearch - List of the values that need to be found in the list
     * @throws Exception
     * @Returns - Map of Column Hdr as Key and Corresponding WebElement of that Row
     */
    public int searchTableFirstPageAndGetRowNumber(List<String> listOfValuesToSearch,int numbersOfRowsPerPage) throws Exception {
        //Scrolling to the Header Column
        int secsToTimeout = AutomationData.WAIT_TIME_10S;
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
        List<WebElement> allRow = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(".//li")));
        int rowNumber = 1;
        for (WebElement row : allRow) {
            boolean valuesFound = false;
            scrollToElement(row);
            for (String sListItem : listOfValuesToSearch) {
                List<WebElement> actualListElements = row.findElements(By.xpath(String.format(".//fdc-list-item/div//*[contains(text(),'%s')]", sListItem)));
                if (actualListElements.size() > 0) {
                    valuesFound = true;
                } else {
                    valuesFound = false;
                    break;
                }
            }
            if (valuesFound) {
                Logger.logComment(String.format("Table '%s' Row found with matching criteria: '%s'", rowNumber, listOfValuesToSearch));
                return rowNumber;
            }
            rowNumber++;
        }
        Logger.logWarning("Table Row not found with matching criteria: " + listOfValuesToSearch);
        return 0;
    }

    /**
     * Search all rows that matches search criteria of the passed Strings and return the Rows on the current Page
     *
     * @param listOfValuesToSearch - List of the values that need to be found in the list
     * @throws Exception
     * @Returns - List of Row number on the current page
     */
    public List<Integer> searchTableGetAllRowNumbers(List<String> listOfValuesToSearch, int numbersOfRowsPerPage) throws Exception {
        //Scrolling to the Header Column
        List<Integer> rowNumberList = new ArrayList<>();
        scrollToElement(new ByChained(this.paginationSection, this.numberOfTransactions));
        String totalTrx = getElementChainedByAndTime(this.paginationSection, this.numberOfTransactions, AutomationData.WAIT_TIME_30S, false)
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
                selectRowsOnPage(numbersOfRowsPerPage, AutomationData.WAIT_TIME_30S);
        }
        List<WebElement> allRow = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(".//fdc-list//li")));
        int rowNumber = 1;
        for (WebElement row : allRow) {
            boolean valuesFound = false;
            scrollToElement(row);
            for (String sListItem : listOfValuesToSearch) {
                List<WebElement> actualListElements = row.findElements(By.xpath(String.format(".//fdc-list-item/div//*[contains(text(),'%s')]", sListItem)));
                if (actualListElements.size() > 0) {
                    valuesFound = true;
                } else {
                    valuesFound = false;
                    break;
                }
            }
            if (valuesFound) {
                Logger.logComment(String.format("Table '%s' Row found with matching criteria: '%s'", rowNumber, listOfValuesToSearch));
                rowNumberList.add(rowNumber);
            }
            rowNumber++;
        }
        return rowNumberList;
    }

    /**
     * Search all rows that matches search criteria of the passed Strings and specific date and return the Rows
     *
     * @param listOfValuesToSearch - List of the values that need to be found in the list
     * @param sDateString - Date in Short Date format
     * @throws Exception
     * @Returns - List of Row number on the current page
     */
    public List<WebElement> searchTableGetAllRowNumbersFromDateGroup(List<String> listOfValuesToSearch, String sDateString, int numbersOfRowsPerPage) throws Exception {
        List<WebElement> rowNumberList = new ArrayList<>();

        // Get number of rows on page
        scrollToElement(new ByChained(this.paginationSection, this.numberOfTransactions));
        String totalTrx = getElementChainedByAndTime(this.paginationSection, this.numberOfTransactions, AutomationData.WAIT_TIME_30S, false)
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
                selectRowsOnPage(numbersOfRowsPerPage, AutomationData.WAIT_TIME_30S);
        }
        List<WebElement> allRow = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(
                String.format(".//fdc-list-subheader//*[contains(text(),'%s')]//ancestor::fdc-list//li",sDateString))));

        // Loop through each row in table list
        for (WebElement row : allRow) {
            boolean valuesFound = false;
            scrollToElement(row);

            // Loop through matching values on each row.
            // TODO: Our logic at the moment considers a match even if 1 value matches. Can enhance this in future to ensure all values are a match.
            for (String sListItem : listOfValuesToSearch) {
                List<WebElement> actualListElements = row.findElements(By.xpath(String.format(".//fdc-list-item/div//*[contains(text(),'%s')]", sListItem)));
                if (actualListElements.size() > 0) {
                    valuesFound = true;
                } else {
                    valuesFound = false;
                    break;
                }
            }
            if (valuesFound) {
                Logger.logComment(String.format("Table Row found with matching criteria: '%s'", listOfValuesToSearch));
                rowNumberList.add(row);
            }
        }
        return rowNumberList;
    }


    /**
     * Select the Number of Rows to be displayed on the table List (20/50/100)
     *
     * @param rowsNumber - Number of Rows to be selected
     * @param secsToTimeout - Timeout
     *
     * @throws Exception
     */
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

    /**
     * Get all the values of a specific column in form of List
     *
     * @throws Exception
     */
    public List<String> getTableDateGroups(int numbersOfRowsPerPage, int secsToTimeout) throws
            Exception {
        boolean nextDisabled, onlyOnePage = false;
        waitForAnElementPresenceToBeLocatedBy(new ByChained(this.tableLocator, this.tableBodyLocator), AutomationData.WAIT_TIME_30S);
        List<String> dataFromTable = new ArrayList<>();
        List<WebElement> tableDateGroupValue;
        WebElement previousBtn;
        WebElement nextBtn;
        scrollToElement(new ByChained(this.paginationSection, this.numberOfTransactions));
        // get total number pf transactions from screen
        String totalTrx = getElementChainedByAndTime(this.paginationSection, this.numberOfTransactions, AutomationData.WAIT_TIME_30S, false)
                .getAttribute("innerText");
        String[] totalTrxNumber;
        if (isEnglish()) {
            totalTrxNumber = totalTrx.split(this.englishTrxSplitter);
        } else {
            totalTrxNumber = totalTrx.split(this.frenchTrxSplitter);
        }
        int numberOfTransactions = Integer.parseInt(totalTrxNumber[1]);
        // check if number of trx less than 20 to avoid selection of numbers per page, collect data and return
        if (numberOfTransactions <= this.defaultRowsPerTable) {
            tableDateGroupValue = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(".//fdc-list-subheader//div[contains(@class,'fdc-caption')]")));
            for (WebElement colValue : tableDateGroupValue) {
                dataFromTable.add(colValue.getAttribute("innerText").trim());
            }
        } else {
            // select rows per page
            scrollToElement(this.paginationSection);
            if (isElementExistsOnScreenBy(new ByChained(this.paginationSection, this.selectRowsPerPage)))
                selectRowsOnPage(numbersOfRowsPerPage, secsToTimeout);
            tableDateGroupValue = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(".//fdc-list-subheader//div[contains(@class,'fdc-caption')]")));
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
                for (WebElement colValue : tableDateGroupValue) {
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
                    tableDateGroupValue = findElementsBy(new ByChained(this.tableLocator, this.tableBodyLocator, By.xpath(".//fdc-list-subheader//div[contains(@class,'fdc-caption')]")));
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
     * Get a Row from the Table on current Page
     *
     * @param rowToRead
     * @return - Map of Column Hdr as Key and Corresponding WebElement of that Row
     * @throws Exception
     */
    public WebElement getTableRow(WebElement rowToRead) throws Exception {
        return rowToRead.findElement(By.xpath("//div[contains(@class,'list-item')]"));
    }

    /**
     * Get Row element by index on current page
     * @param rowNum index of row element
     * @return WebElement of table list row
     * @throws Exception
     */
    public WebElement getTableRow(int rowNum) throws Exception {
        return findElementsBy(new ByChained(this.tableLocator,this.tableBodyLocator,By.xpath(".//fdc-list-item//*[contains(@class,'list-item') and @role='link']"))).get(rowNum-1);
    }
}
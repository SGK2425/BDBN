package com.quantum.steps.ui.globals.freddy;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.signIn.BOS_Authentication;
import org.apache.commons.lang.StringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

import static com.quantum.locale.LocaleBase.isFrench;
import static org.testng.Assert.*;
import static org.testng.Assert.assertTrue;

public class Filter extends PageObject_Base {

    //Constructor
    private final String account;
    private final By filterFdc;
    private final Modal filterModal;
    private final int secsToTimeOut;

    //Filter elements
    private final By filterBtn = By.xpath(".//button");
    private final By filterTitle = By.xpath(".//*[contains(@class,'filter-title')]");
    private final By filterSelected = By.xpath(".//*[contains(@class,'filter-list')]");

    //Modal elements
    private final By modalTitle = By.id("sidesheet-header");
    private final By inputLabel = By.xpath("//*[@id='cc-txn-filter']//label");
    private final By inputSearch = By.xpath(".//input[@class='input text ng-star-inserted' and @type='text']");
    private final By inputSearchIconDelete = By.xpath(".//span[@class='enclosed-close granite icon medium']");
    private final By modalStmtHowFarLabel = By.xpath((String.format(".//*[contains(text(),'%s')]", LocaleWeb.Filter.howFarTXT)));
    private final By modalTransactionType = By.xpath("//label[contains(@class,'fdc-body1 radio')]");
    private final By modalFilterByDate = By.xpath(".//input[@name='radio-ba-txn-period']//following-sibling::label");
    private final String modalRadioButton = ".//input[@value='%s']//following-sibling::label[contains(@class,'radio')]";
    private final By modalSeparateOpt1 = By.xpath(".//label[@for='radio-cc-txn-card-user0']");
    private final By modalSeparateOpt2 = By.xpath(".//label[@for='radio-cc-txn-card-user1']");
    private final By modalStmtPeriod = By.xpath("//label[contains(@class,'fdc-body1 radio')]");
    //Bank accounts
    private final By modalBankAccountsTransPeriod = By.xpath((String.format(".//*[contains(text(),'%s')]", LocaleWeb.Filter.bankAccountsTransPeriod)));
    private final By modalBaStmtTransType = By.xpath(".//label[starts-with(@class,'fdc-body1 radio')]");

    private final By modalBaFromDateLabel = By.xpath(".//*[@id='ba-txn-display-from']//*[starts-with(@id,'datepickerLabel')]");
    private final By modalBaFromDateInput = By.xpath(".//*[@id='ba-txn-display-from']//*[starts-with(@id,'datepickerInput')]");
    private final By modalBaFromDateHelperTxt = By.xpath(".//*[@id='ba-txn-display-from']//*[starts-with(@id,'datepickerHelperText')]");
    private final By modalBaFromDateError = By.xpath(".//*[@id='ba-txn-display-from']//*[starts-with(@id,'datepickerError')]/span");
    private final By modalBaToDateLabel = By.xpath(".//*[@id='ba-txn-display-to']//*[starts-with(@id,'datepickerLabel')]");
    private final By modalBaToDateInput = By.xpath(".//*[@id='ba-txn-display-to']//*[starts-with(@id,'datepickerInput')]");
    private final By modalBaToDateHelperTxt = By.xpath(".//*[@id='ba-txn-display-to']//*[starts-with(@id,'datepickerHelperText')]");
    private final By modalBaToDateError = By.xpath(".//*[@id='ba-txn-display-to']//*[starts-with(@id,'datepickerError')]/span");

    //Lending
    private final By modalStmtLendingLabel = By.xpath((String.format(".//p[contains(text(),'%s')]", LocaleWeb.Filter.lendingStatement)));
    private final By modalStmtLendingPeriod = By.xpath(".//label[@class='fdc-body1 radio']");

    //Common buttons
    private final By modalApplyBtn = By.xpath(String.format(".//span[text() = '%s']", LocaleWeb.Filter.filterBtn));
    private final By modalResetBtn = By.xpath(String.format(".//*[contains(text(),'%s')]", StringUtils.capitalize(LocaleWeb.Filter.resetFilterBtn.toLowerCase())));
    private final By modalCloseBtn = By.xpath(".//*[@id='side-sheet-modal-close-icon']");

    private final String emptySearchResult = "sPaNaC";

    static ThreadLocal<Integer> acctIndex = new ThreadLocal<>();
    static ThreadLocal<List<String>> statementDates = ThreadLocal.withInitial(ArrayList::new);
    static ThreadLocal<List<String>> filterString = ThreadLocal.withInitial(ArrayList::new);
    static ThreadLocal<List<List<Map<String, Object>>>> filteredTransactions = ThreadLocal.withInitial(ArrayList::new);

    //Constructor
    public Filter(String account, By filterFdc, Modal filterModal, int secsToTimeOut) {
        this.account = account;
        this.filterFdc = filterFdc;
        this.filterModal = filterModal;
        this.secsToTimeOut = secsToTimeOut;
    }

    //************************** getters setters for acct Index and statements
    public static void setAcctIndex(Integer index) {
        acctIndex.set(index);
    }

    public static Integer getAcctIndex() {
        return acctIndex.get();
    }

    public static void setStatements(List<String> statements) {
        statementDates.set(statements);
    }

    public static List<String> getStatementDates() {
        return statementDates.get();
    }

    public static void setFilterString(List<String> strFilter) {
        Logger.logComment(String.format("Filter string list '%s'", strFilter));
        filterString.set(strFilter);
    }

    public static List<String> getFilterString() {
        return filterString.get();
    }

    public static void setFilteredTransactions(List<List<Map<String, Object>>> filteredTrx) {
        filteredTransactions.set(filteredTrx);
    }

    public static List<List<Map<String, Object>>> getFilteredTransactions() {
        return filteredTransactions.get();
    }


    /**
     * Validate Credit Card UI filter component
     */
    public void validateCCFilterModal() throws Exception {
        scrollToElement(this.filterFdc);
        //Start validating screen
        this.validateFilterTitle();
        this.validateFilterSelection(LocaleWeb.Filter.filterSectionHeaderTXT);
        //Get Index for acct in test from api calls
        setIndexForAccount(AutomationData.ACCT_CATEGORY.CREDITCARD, this.account);
        //Get statement dates from api calls
        this.getAccountStatements(AutomationData.ACCT_CATEGORY.CREDITCARD, getAcctIndex(), "", "1500");
        //Open filter modal
        this.openFilterModal();
        //Title
        String titleModalFilter = (this.filterModal.getElementFromModal(this.modalTitle, this.secsToTimeOut)).getAttribute("innerText");
        assertEquals(LocaleWeb.Filter.filterModalTitle, titleModalFilter, "Check if modal title is the expected one");
        //Input label
        String subTitleModalInputSearchLabel = (this.filterModal.getElementFromModal(this.inputLabel, this.secsToTimeOut)).getAttribute("innerText");
        assertEquals(LocaleWeb.Filter.filterModalSearchLabel, subTitleModalInputSearchLabel, "Check if modal input label is the expected one");
        //Check input search field
        WebElement input = (this.filterModal.getElementFromModal(this.inputSearch, this.secsToTimeOut));
        assertTrue(input instanceof WebElement, "Check if modal input is present");
        assertEquals(input.getAttribute("value"), "", "check if input element is empty initially");
        for (int step = 1; step < 3; step++) {
            input.sendKeys("Test");
            //Check icon delete input field
            WebElement inputSearchDelete = (this.filterModal.getElementFromModal(this.inputSearchIconDelete, this.secsToTimeOut));
            assertTrue(inputSearchDelete instanceof WebElement, "Check if modal input delete icon is present");
            //Delete text from input element
            if (step == 1) {
                //Delete characters
                String inputText = input.getAttribute("value");
                inputText.codePoints().forEach(c -> input.sendKeys(Keys.BACK_SPACE));
            } else {
                //Click on delete button
                inputSearchDelete.click();
            }
            //Check icon delete icon input field is not present
            try {
                inputSearchDelete = this.filterModal.getElementFromModal(this.inputSearchIconDelete, AutomationData.WAIT_TIME_3S);
            } catch (Exception e) {
                inputSearchDelete = null;
            }
            assertNull(inputSearchDelete, "Check if modal input delete icon is not present ");
            assertEquals(input.getAttribute("value"), "", "check if input element is empty");
            //Check focus is in input after deleting text
            assertEquals(getDriver().switchTo().activeElement(), input, "check if focus is still on input element");
        }
        //How far Label check
        String howFarLabel = (this.filterModal.getElementFromModal(this.modalStmtHowFarLabel, this.secsToTimeOut)).getAttribute("innerText");
        assertEquals(LocaleWeb.Filter.howFarTXT, howFarLabel, "Check if modal how far  label is the expected one");
        //Since last statement for filtering
        assertEquals(LocaleWeb.Filter.filterSectionSelectionInitialTXT, selectAndReturnStatementOrSeparateTRXFromFilterModal(0));
        //Statement dates for filtering
        if (getStatementDates() != null && getStatementDates().size() != 0)
            assertFilter(getStatementsFromFilterModal(1, getStatementDates().size()), getStatementDates());
        //Close/apply/reset buttons check if present
        assertEquals(LocaleWeb.Filter.applyFilterBtn.replaceAll("\n", ""), (this.filterModal.getElementFromModal(this.modalApplyBtn, this.secsToTimeOut)).getAttribute("innerText").replaceAll("\n", ""));
        assertEquals(LocaleWeb.Filter.resetFilterBtn.replaceAll("\n", ""), (this.filterModal.getElementFromModal(this.modalResetBtn, this.secsToTimeOut)).getAttribute("innerText").replaceAll("\n", ""));
        this.closeFilterModal();
    }


    /**
     * Validate default Filter based Api Response
     */
    public void verifyInitialCCTransactionFilter(List<String> expectedItemsList) throws Exception {
        String strFilter;
        LocalDate today = LocalDate.now();
        List<String> filterStrToSave = getFilterString();
        List<Map<String, Object>> apiTRX = this.getAcctTrx(AutomationData.ACCT_CATEGORY.CREDITCARD, getAcctIndex(), "unbilled", "", "", "1500");
        List<List<Map<String, Object>>> filteredTransactions = getFilteredTransactions();
        if (apiTRX.size() != 0) {
            strFilter = getFieldFromTransactions(apiTRX, "descr").get(0);
            filterStrToSave.add(strFilter);
            filteredTransactions.add(filterTransactions(apiTRX, "descr", strFilter));
            List<String> apiTRXField = this.getFieldFromTransactions(apiTRX, "txnDate");
            assertFilter(expectedItemsList, apiTRXField);
            assertTrue(checkDateInterval(getListOfLocalDates(apiTRXField), common.getDateFromAPIString(getStatementDates().get(0)), today), "Verifying if dates are in proper interval");
        } else {
            filterStrToSave.add("");
            filteredTransactions.add(new ArrayList<>());
            Logger.logComment("Table seems to be empty so skipping this check");
        }
        setFilterString(filterStrToSave);
        setFilteredTransactions(filteredTransactions);
    }

    /**
     * Apply Statement Date Filter on CC Transaction Table
     */
    public void applyCCTransactionTableStatementDateFilter(int statementDateIndex) throws Exception {
        this.openFilterModal();
        int modalId = statementDateIndex + 1;
        String selectedFilter;
        Logger.logAction("Validate filtering for: " + getStatementDates().get(statementDateIndex));
        selectedFilter = selectAndReturnStatementOrSeparateTRXFromFilterModal(modalId, true);
        this.applyFilterModal();
        //validate filter selection when modal is closed
        this.validateFilterTitle();
        this.validateFilterSelection(selectedFilter);
    }

    /**
     * Verify CC transaction Filter based Statement Dates and Setup Filter Strings for future steps
     */
    public void verifyStatementDateFilterOnCCTransactionTable(int statementDateIndex, List<String> expectedItemsList) throws Exception {
        String strFilter;
        List<String> filterStrToSave = getFilterString();
        List<List<Map<String, Object>>> filteredTransactions = getFilteredTransactions();
        //Api call to get filtered transactions
        List<Map<String, Object>> apiTRX = this.getAcctTrx(AutomationData.ACCT_CATEGORY.CREDITCARD, getAcctIndex(), getStatementDates().get(statementDateIndex), "", "", "1500");
        if (apiTRX.size() != 0 && expectedItemsList.size() != 0) {
            if (statementDateIndex == 0) {
                strFilter = this.emptySearchResult;
                filterStrToSave.add(strFilter);
            } else {
                strFilter = getFieldFromTransactions(apiTRX, "descr").get(0);
                filterStrToSave.add(strFilter);
            }
            filteredTransactions.add(filterTransactions(apiTRX, "descr", strFilter));
            // get txnDate field from API call
            List<String> apiTRXField = this.getFieldFromTransactions(apiTRX, "txnDate");
            assertFilter(expectedItemsList, apiTRXField);
            if (statementDateIndex < 2) {
                assertTrue(checkDateInterval(getListOfLocalDates(apiTRXField), common.getDateFromAPIString(getStatementDates().get(statementDateIndex + 1)), common.getDateFromAPIString(getStatementDates().get(statementDateIndex))), "Verifying if dates are in proper interval");
            } else {
                assertTrue(checkDateInterval(getListOfLocalDates(apiTRXField), LocalDate.MIN, common.getDateFromAPIString(getStatementDates().get(statementDateIndex))), "Verifying if dates are in proper interval");
            }
        } else {
            filterStrToSave.add("");
            filteredTransactions.add(new ArrayList<>());
            Logger.logComment("Table seems to be empty so skipping this check");
        }
        setFilterString(filterStrToSave);
        setFilteredTransactions(filteredTransactions);
    }

    /**
     * Reset Statement Date Transaction Filters
     */
    public void resetStatementDateTransactionFilter() throws Exception {
        this.openFilterModal();
        this.resetFilterModal();
        this.applyFilterModal();
        //Validate filter selection when modal is closed to be reset to since last statement
        this.validateFilterTitle();
        this.validateFilterSelection(LocaleWeb.Filter.filterSectionHeaderTXT);
    }


    /**
     * Apply CC Transaction Table Initial Filter with a Filter String
     */
    public void applyCCTransactionTableInitialFilterWithFilterString() throws Exception {
        //Open filter modal
        String selectedFilter;
        this.openFilterModal();
        String strToFilterOn = getFilterString().get(0);
        WebElement input = this.filterModal.getElementFromModal(this.inputSearch, this.secsToTimeOut);
        //Apply filter saved before
        input.sendKeys(strToFilterOn);
        if (!strToFilterOn.equals("")) {
            selectedFilter = selectAndReturnStatementOrSeparateTRXFromFilterModal(0, true) + "\"" + strToFilterOn + "\"";
        } else {
            selectedFilter = selectAndReturnStatementOrSeparateTRXFromFilterModal(0, true);
        }
        this.applyFilterModal();
        //Validate filter selection when modal is closed to be reset to since last statement
        this.validateFilterTitle();
        if (!strToFilterOn.equals("")) {
            this.validateFilterSelection(strToFilterOn);
        } else {
            this.validateFilterSelection(selectedFilter);
        }
    }

    /**
     * Verify Initial Filter with a Filter String
     */
    public void verifyCCTransactionTableInitialAndStringFilter(List<String> expectedItemsList) throws Exception {
        List<Map<String, Object>> apiTRX = getFilteredTransactions().get(0);
        LocalDate today = LocalDate.now();
        if (apiTRX.size() != 0 && expectedItemsList.size() != 0) {
            List<String> apiTRXField = getFieldFromTransactions(apiTRX, "txnDate");
            assertFilter(expectedItemsList, getFieldFromTransactions(apiTRX, "txnDate"));
            assertTrue(checkDateInterval(getListOfLocalDates(apiTRXField), common.getDateFromAPIString(getStatementDates().get(0)), today), "check if dates are in proper interval");
        } else {
            //Check if table is empty also
            Logger.logComment("Table seems to be empty so skipping this check");
        }
    }

    /**
     * Apply Statement Dates and Filter String Filter
     */
    public void applyStatementDateAndStringFilterOnCCTable(int statementDateIndex) throws Exception {
        String selectedFilter;
        this.openFilterModal();
        int modalId = statementDateIndex + 1;
        String strToFilterOn = getFilterString().get(modalId);
        Logger.logComment(String.format("Validate filtering for statement Date '%s'", getStatementDates().get(statementDateIndex)));
        //Click on the cross button
        try {
            WebElement inputSearchDelete = this.filterModal.getElementFromModal(this.inputSearchIconDelete, AutomationData.WAIT_TIME_3S);
            inputSearchDelete.click();
        } catch (Exception e) {
            Logger.logComment("Close icon not seen");
        }
        WebElement input = this.filterModal.getElementFromModal(this.inputSearch, this.secsToTimeOut);
        input.clear();
        if (statementDateIndex % 2 == 0) strToFilterOn = strToFilterOn.toLowerCase();
        if (!strToFilterOn.equals("")) {
            input.sendKeys(strToFilterOn);
            selectedFilter = selectAndReturnStatementOrSeparateTRXFromFilterModal(modalId, true) + "\"" + strToFilterOn + "\"";
        } else {
            selectedFilter = selectAndReturnStatementOrSeparateTRXFromFilterModal(modalId, true);
        }
        this.applyFilterModal();
        //Validate filter selection when modal is closed
        this.validateFilterTitle();
        if (!strToFilterOn.equals("")) {
            this.validateFilterSelection(strToFilterOn);
        } else {
            this.validateFilterSelection(selectedFilter);
        }
    }

    /**
     * Verify Filter based Statement Dates and Filter String
     */
    public void verifyStatementAndStringFilterOnCCTransactionTable(int statementDateIndex, List<String> expectedItemsList) throws Exception {
        int modalId = statementDateIndex + 1;
        List<Map<String, Object>> apiTRX = getFilteredTransactions().get(modalId);
        if (apiTRX.size() != 0 && expectedItemsList.size() != 0) {
            List<String> apiTRXField = getFieldFromTransactions(apiTRX, "txnDate");
            assertFilter(expectedItemsList, apiTRXField);
            if (statementDateIndex < 2) {
                assertTrue(checkDateInterval(getListOfLocalDates(apiTRXField), common.getDateFromAPIString(getStatementDates().get(statementDateIndex + 1)), common.getDateFromAPIString(getStatementDates().get(statementDateIndex))), "check if dates are in proper interval");
            } else {
                assertTrue(checkDateInterval(getListOfLocalDates(apiTRXField), LocalDate.MIN, common.getDateFromAPIString(getStatementDates().get(statementDateIndex))), "check if dates are in proper interval");
            }
        } else {
            Logger.logWarning("Table seems to be empty so skipping this check");
        }
    }

    /**
     * Validate Bank Account UI filter component
     */
    public void validateBankAccountsFilterUI() throws Exception {
        scrollToElement(this.filterFdc);
        //Start validating screen
        this.validateFilterTitle();
        this.validateFilterSelection(LocaleWeb.Filter.bankAccounts90DaysTxt);
        //Open filter modal
        this.openFilterModal();
        //Title
        String titleModalFilter = this.filterModal.getElementFromModal(this.modalTitle, this.secsToTimeOut).getAttribute("innerText");
        assertEquals(LocaleWeb.Filter.filterModalTitle, titleModalFilter, "Check if modal title is the expected one");
        //Input label
        String subTitleModalInputSearchLabel = (this.filterModal.getElementFromModal(this.inputLabel, this.secsToTimeOut)).getAttribute("innerText");
        assertEquals(LocaleWeb.Filter.filterModalBASearchLabel, subTitleModalInputSearchLabel, "Check if modal input label is the expected one");
        //Check input search field
        WebElement input = (this.filterModal.getElementFromModal(this.inputSearch, this.secsToTimeOut));
        setIndexForAccount(AutomationData.ACCT_CATEGORY.BANKACCOUNTS, this.account);
        assertTrue(input instanceof WebElement, "Check if modal input is present");
        assertEquals(input.getAttribute("value"), "", "check if input element is empty initially");
        for (int step = 1; step < 3; step++) {
            input.sendKeys("Test");
            //Check icon delete input field
            WebElement inputSearchDelete = (this.filterModal.getElementFromModal(this.inputSearchIconDelete, this.secsToTimeOut));
            assertTrue(inputSearchDelete instanceof WebElement, "Check if modal input delete icon is present");
            //Delete text from input element
            if (step == 1) {
                //Delete characters
                String inputText = input.getAttribute("value");
                inputText.codePoints().forEach(c -> input.sendKeys(Keys.BACK_SPACE));
            } else {
                //Click on delete button
                inputSearchDelete.click();
            }
            //Check icon delete icon input field is not present
            try {
                inputSearchDelete = this.filterModal.getElementFromModal(this.inputSearchIconDelete, AutomationData.WAIT_TIME_5S);
            } catch (Exception e) {
                inputSearchDelete = null;
            }
            assertNull(inputSearchDelete, "Check if modal input delete icon is not present ");
            assertEquals(input.getAttribute("value"), "", "check if input element is empty");
            //Check focus is in input after deleting text
            assertEquals(getDriver().switchTo().activeElement(), input, "check if focus is still on input element");
        }
        //Transaction period validation
        String dateFilterLabel = (this.filterModal.getElementFromModal(this.modalBankAccountsTransPeriod, this.secsToTimeOut)).getAttribute("innerText");
        assertEquals(LocaleWeb.Filter.bankAccountsTransPeriod, dateFilterLabel, "Check if modal transaction period label is the expected one");
        //Dates labels selection validation
        String ba90Days = this.filterModal.getElementsFromModal(this.modalFilterByDate, this.secsToTimeOut).get(0).getAttribute("innerText");
        assertEquals(LocaleWeb.Filter.bankAccounts90DaysTxt, ba90Days, "Check if 90 days label is correct one");
        String baCurrentYear = this.filterModal.getElementsFromModal(this.modalFilterByDate, this.secsToTimeOut).get(1).getAttribute("innerText");
        assertEquals(LocaleWeb.Filter.bankAccountCurrentYearTxt, baCurrentYear, "Check if current year label is correct one");
        String baPreviousYear = this.filterModal.getElementsFromModal(this.modalFilterByDate, this.secsToTimeOut).get(2).getAttribute("innerText");
        assertEquals(LocaleWeb.Filter.bankAccountPreviousYearTxt, baPreviousYear, "Check if previous year label is correct one");
        String customDays = this.filterModal.getElementsFromModal(this.modalFilterByDate, this.secsToTimeOut).get(3).getAttribute("innerText");
        assertEquals(LocaleWeb.Filter.bankAccountsCustomDaysTxt, customDays, "Check if custom days label is correct one");
        //Select custom days
        selectAndReturnStatementOrSeparateTRXFromFilterModal(9, true);
        //Validate input fields and labels
        //From
        String fromLabel = this.filterModal.getElementFromModal(this.modalBaFromDateLabel, secsToTimeOut).getAttribute("innerText");
        assertEquals(LocaleWeb.Filter.bankAccountsFromTxt, fromLabel, "Check if FROM label is correct one");
        assertTrue(this.filterModal.getElementFromModal(this.modalBaFromDateInput, this.secsToTimeOut) instanceof WebElement, "Check if From input is on screen");
        String fromHelper = this.filterModal.getElementFromModal(this.modalBaFromDateHelperTxt, secsToTimeOut).getAttribute("innerText");
        assertEquals(LocaleWeb.Filter.bankAccountsHelperLabelTxt, fromHelper, "Check if FROM label is correct one");
        //To
        String toLabel = this.filterModal.getElementFromModal(this.modalBaToDateLabel, secsToTimeOut).getAttribute("innerText");
        assertEquals(LocaleWeb.Filter.bankAccountsToTxt, toLabel, "Check if TO label is correct one");
        assertTrue(this.filterModal.getElementFromModal(this.modalBaToDateInput, this.secsToTimeOut) instanceof WebElement, "Check if To input is on screen");
        String toHelper = this.filterModal.getElementFromModal(this.modalBaToDateHelperTxt, secsToTimeOut).getAttribute("innerText");
        assertEquals(LocaleWeb.Filter.bankAccountsHelperLabelTxt, toHelper, "Check if TO label is correct one");
        this.applyFilterModal();
        // validate errors
        // empty field errors
        String fromEmptyError = this.filterModal.getElementFromModal(this.modalBaFromDateError, secsToTimeOut).getAttribute("innerText");
        assertEquals(LocaleWeb.Filter.bankAccountsFromErrorEmpty, fromEmptyError, "Check if FROM error label is correct one");
        String toEmptyError = this.filterModal.getElementFromModal(this.modalBaToDateError, secsToTimeOut).getAttribute("innerText");
        assertEquals(LocaleWeb.Filter.bankAccountsToErrorEmpty, toEmptyError, "Check if TO error label is correct one");
        // wrong format errors
        WebElement inputFrom = this.filterModal.getElementFromModal(this.modalBaFromDateInput, secsToTimeOut);
        WebElement inputTo = this.filterModal.getElementFromModal(this.modalBaToDateInput, secsToTimeOut);
        inputFrom.sendKeys("from");
        inputTo.sendKeys("to");
        this.applyFilterModal();
        String fromWrongFormatError = this.filterModal.getElementFromModal(this.modalBaFromDateError, secsToTimeOut).getAttribute("innerText");
        assertEquals(LocaleWeb.Filter.bankAccountsErrorWrongFormat, fromWrongFormatError, "Check if FROM wrong format error label is correct one");
        String toWrongFormatError = this.filterModal.getElementFromModal(this.modalBaToDateError, secsToTimeOut).getAttribute("innerText");
        assertEquals(LocaleWeb.Filter.bankAccountsErrorWrongFormat, toWrongFormatError, "Check if TO wrong format error label is correct one");
        //Check future date errors
        inputFrom.clear();
        inputTo.clear();
        String futureDate;
        LocalDate ld = LocalDate.now().plusDays(1);
        if (isFrench()) futureDate = ld.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        else futureDate = ld.format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
        inputFrom.sendKeys(futureDate);
        inputTo.sendKeys(futureDate);
        this.applyFilterModal();
        String fromFutureError = this.filterModal.getElementFromModal(this.modalBaFromDateError, secsToTimeOut).getAttribute("innerText");
        assertEquals(LocaleWeb.Filter.bankAccountsErrorFuture, fromFutureError, "Check if FROM future error label is correct one");
        String toFutureError = this.filterModal.getElementFromModal(this.modalBaToDateError, secsToTimeOut).getAttribute("innerText");
        assertEquals(LocaleWeb.Filter.bankAccountsErrorFuture, toFutureError, "Check if TO future error label is correct one");
        // error for to less than from
        String toDate, fromDate;
        ld = LocalDate.now();
        if (isFrench()) {
            fromDate = ld.minusDays(1).format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            toDate = ld.minusDays(3).format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        } else {
            fromDate = ld.minusDays(1).format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
            toDate = ld.minusDays(3).format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
        }
        inputFrom.click();
        inputFrom.clear();
        inputFrom.sendKeys(fromDate);
        inputTo.click();
        inputTo.clear();
        inputTo.sendKeys(toDate);
        this.applyFilterModal();
        String toLessThanFromError = this.filterModal.getElementFromModal(this.modalBaToDateError, secsToTimeOut).getAttribute("innerText");
        assertEquals(LocaleWeb.Filter.bankAccountsToLessThanFromTxt, toLessThanFromError, "Check if To future error label is correct one");
        inputFrom.clear();
        inputTo.clear();
        //close/apply/reset buttons check if present
        assertEquals(LocaleWeb.Filter.filterBtn.replaceAll("\\s+", ""), (this.filterModal.getElementFromModal(this.modalApplyBtn, this.secsToTimeOut)).getAttribute("innerText").replaceAll("\\s+", ""));
        assertEquals(LocaleWeb.Filter.resetFilterBtn, (this.filterModal.getElementFromModal(this.modalResetBtn, this.secsToTimeOut)).getAttribute("innerText").trim());
        assertTrue(this.filterModal.getElementFromModal(this.modalCloseBtn, this.secsToTimeOut) instanceof WebElement, "Check if Close Btn is on screen");
        this.closeFilterModal();
    }


    /**
     * Verify Initial BA Transaction Filters
     */
    public void verifyInitialBAFilter(List<String> expectedItemsList) throws Exception {
        //Mech Refresh Date to be picked from Data sheet
        String baToDate = AutomationData.getToDate();
        LocalDate baToDateLocalDate = LocalDate.parse(baToDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        LocalDate baFrom90DaysLocalDate = baToDateLocalDate.minusDays(90);
        String baFrom90Days = baFrom90DaysLocalDate.toString();
        //Validate initial filtering
        //Api call to get filtered transactions
        List<Map<String, Object>> apiTRX = this.getAcctTrx(AutomationData.ACCT_CATEGORY.BANKACCOUNTS, getAcctIndex(), "unbilled", baFrom90Days, baToDate, "1500");
        if (apiTRX.size() != 0 && expectedItemsList.size() != 0) {
            //Get txnDate field from API call
            List<String> apiTRXField = this.getFieldFromTransactions(apiTRX, "txnDate");
            //Get column from table screen
            assertFilter(expectedItemsList, apiTRXField);
            assertTrue(checkDateInterval(getListOfLocalDates(apiTRXField), baFrom90DaysLocalDate, baToDateLocalDate), "check if dates are in proper interval");
        } else {
            //Table is empty
            Logger.logComment("Table seems to be empty so skipping this check");
        }
    }

    /**
     * Apply BA Transaction Period Filters
     */
    public void applyBATransactionPeriodFilter(int transactionPeriod) throws Exception {
        int baOffset = 5;
        String baToDate = AutomationData.getToDate();
        LocalDate baToDateLocalDate = LocalDate.parse(baToDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        LocalDate baFrom90DaysLocalDate = baToDateLocalDate.minusDays(90);
        this.openFilterModal();
        int modalId = transactionPeriod + baOffset + 1;
        String selectedFilter = selectAndReturnStatementOrSeparateTRXFromFilterModal(modalId, true);
        Logger.logAction("Validate filtering for: " + selectedFilter);
        //Enter dates in from/to input fields when custom dates are selected
        if (transactionPeriod == 3) {
            //Send key to input dates
            WebElement inputFrom = this.filterModal.getElementFromModal(this.modalBaFromDateInput, secsToTimeOut);
            WebElement inputTo = this.filterModal.getElementFromModal(this.modalBaToDateInput, secsToTimeOut);
            String from, to;
            if (isFrench()) {
                from = baFrom90DaysLocalDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                to = baToDateLocalDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                selectedFilter = common.getShortDateFormat(Date.from(baFrom90DaysLocalDate.atStartOfDay(ZoneId.systemDefault()).toInstant())) + " au " + common.getShortDateFormat(Date.from(baToDateLocalDate.atStartOfDay(ZoneId.systemDefault()).toInstant()));
            } else {
                from = baFrom90DaysLocalDate.format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
                to = baToDateLocalDate.format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
                selectedFilter = common.getShortDateFormat(Date.from(baFrom90DaysLocalDate.atStartOfDay(ZoneId.systemDefault()).toInstant())) + " to " + common.getShortDateFormat(Date.from(baToDateLocalDate.atStartOfDay(ZoneId.systemDefault()).toInstant()));
            }
            inputFrom.sendKeys(from);
            inputTo.sendKeys(to);
        }
        this.applyFilterModal();
        //Validate filter selection when modal is closed
        this.validateFilterTitle();
        this.validateFilterSelection(selectedFilter);
    }

    /**
     * Verify BA Transaction Period Filters
     */
    public void verifyBATransactionPeriodFilter(int transactionPeriod, List<String> expectedItemsList) throws Exception {
        List<Map<String, Object>> apiTRX = null;
        String strFilter;
        String baToDate = AutomationData.getToDate();
        LocalDate baToDateLocalDate = LocalDate.parse(baToDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        LocalDate baFrom90DaysLocalDate = baToDateLocalDate.minusDays(90);
        LocalDate baCurrentYear  = LocalDate.parse(new SimpleDateFormat("yyyy-MM-dd").format(common.getFirstDateOfYear(baToDateLocalDate.getYear())).toString(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        LocalDate baPreviousYear  = LocalDate.parse(new SimpleDateFormat("yyyy-MM-dd").format(common.getFirstDateOfYear(baToDateLocalDate.getYear()-1)).toString(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        LocalDate baPreviousYearToDate  = LocalDate.parse(new SimpleDateFormat("yyyy-MM-dd").format(common.getLastDateOfYear(baPreviousYear.getYear())).toString(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));

        String baFrom90Days = baFrom90DaysLocalDate.toString();
        String baFromCurrentYear = baCurrentYear.toString();
        String baFromPreviousYear = baPreviousYear.toString();
        List<LocalDate> baDates = new ArrayList<>(Arrays.asList(baFrom90DaysLocalDate, baCurrentYear, baPreviousYear, baToDateLocalDate));
        List<String> filterStrToSave = getFilterString();
        List<List<Map<String, Object>>> filteredTransactions = getFilteredTransactions();
        //Api call to get filtered transactions
        switch (transactionPeriod) {
            case 0, 3 -> apiTRX = this.getAcctTrx(AutomationData.ACCT_CATEGORY.BANKACCOUNTS, getAcctIndex(), "", baFrom90Days, baToDate, "1500");
            case 1 -> apiTRX = this.getAcctTrx(AutomationData.ACCT_CATEGORY.BANKACCOUNTS, getAcctIndex(), "", baFromCurrentYear, baToDate, "1500");
            case 2 -> apiTRX = this.getAcctTrx(AutomationData.ACCT_CATEGORY.BANKACCOUNTS, getAcctIndex(), "", baFromPreviousYear, baPreviousYearToDate.toString(), "1500");
        }
        //Save filters and transaction filtered for next validation when keyword search is used
        if (apiTRX != null && apiTRX.size() != 0 && expectedItemsList.size() != 0) {
            if (transactionPeriod == 0) {
                strFilter = this.emptySearchResult;
                filterStrToSave.add(strFilter);
            } else {
                strFilter = getFieldFromTransactions(apiTRX, "descr").get(0);
                filterStrToSave.add(strFilter);
            }
            filteredTransactions.add(filterTransactions(apiTRX, "descr", strFilter));
            //Get txnDate field from API call
            List<String> apiTRXField = this.getFieldFromTransactions(apiTRX, "txnDate");
            //Get column from table screen
            assertFilter(expectedItemsList, apiTRXField);
            if (transactionPeriod < 3) {
                //Check each date until to date
                assertTrue(checkDateInterval(getListOfLocalDates(apiTRXField), baDates.get(transactionPeriod), baDates.get(3)), "check if dates are in proper interval");
            } else {
                //Check custom dates - 14 days to toDate
                assertTrue(checkDateInterval(getListOfLocalDates(apiTRXField), baDates.get(0), baDates.get(3)), "check if dates are in proper interval");
            }
        } else {
            //Table is empty
            filterStrToSave.add("");
            filteredTransactions.add(new ArrayList<>());
            Logger.logComment("Table seems to be empty so skipping this check");
            // verify the UI size and API size is 0
            assertTrue(apiTRX == null || apiTRX.size() == 0 && expectedItemsList == null || expectedItemsList.size() == 0 );
        }
        setFilterString(filterStrToSave);
        setFilteredTransactions(filteredTransactions);
        //Close filter modal
        this.openFilterModal();
        this.closeFilterModal();
    }

    /**
     * Apply custom dates filter for Bank Accounts
     */
    public String applyCustomDateBAFilter() throws Exception {
        List<Map<String, Object>> apiTRX;
        String selectedFilter;
        String strFilter;
        WebElement input;
        String baToDate = AutomationData.getToDate();
        LocalDate baToDateLocalDate = LocalDate.parse(baToDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        LocalDate baFrom90DaysLocalDate = baToDateLocalDate.minusDays(90);
        String baFrom60Days = baFrom90DaysLocalDate.toString();
        //Api call to get filtered transactions - default ones
        BOS_Authentication.bosVerifyCredentialsAndAuthenticate();
        apiTRX = this.getAcctTrx(AutomationData.ACCT_CATEGORY.BANKACCOUNTS, 0, "", baFrom60Days, baToDate, "1500");
        //Save third transaction description and filtered transactions based on this field
        strFilter = getFieldFromTransactions(apiTRX, "descr").get(3);
        Logger.logAction("Getting Transaction Description -- >: " + strFilter);
        //Open filter modal
        this.openFilterModal();
        input = this.filterModal.getElementFromModal(this.inputSearch, this.secsToTimeOut);
        //Apply filter saved before
        input.clear();
        input.sendKeys(strFilter);
        //Select Custom Date Filter
        selectedFilter = selectAndReturnStatementOrSeparateTRXFromFilterModal(9, true);
        Logger.logAction("Validate filtering for: " + selectedFilter);
        //Enter dates in from/to input fields when custom dates are selected
        //Send key to input dates
        WebElement inputFrom = this.filterModal.getElementFromModal(this.modalBaFromDateInput, secsToTimeOut);
        WebElement inputTo = this.filterModal.getElementFromModal(this.modalBaToDateInput, secsToTimeOut);
        String from, to;
        if (isFrench()) {
            from = baFrom90DaysLocalDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            to = baToDateLocalDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            selectedFilter = common.getShortDateFormat(Date.from(baFrom90DaysLocalDate.atStartOfDay(ZoneId.systemDefault()).toInstant())) + " au " + common.getShortDateFormat(Date.from(baToDateLocalDate.atStartOfDay(ZoneId.systemDefault()).toInstant()));
        } else {
            from = baFrom90DaysLocalDate.format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
            to = baToDateLocalDate.format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
            selectedFilter = common.getShortDateFormat(Date.from(baFrom90DaysLocalDate.atStartOfDay(ZoneId.systemDefault()).toInstant())) + " to " + common.getShortDateFormat(Date.from(baToDateLocalDate.atStartOfDay(ZoneId.systemDefault()).toInstant()));
        }
        inputFrom.sendKeys(from);
        inputTo.sendKeys(to);
        this.applyFilterModal();
        //Validate filter selection when modal is closed
        this.validateFilterTitle();
        String selectedFilterNormalized = selectedFilter + "\"" + strFilter + "\"";
        this.validateFilterSelection(selectedFilterNormalized);
        return selectedFilterNormalized;
    }

    /**
     * Apply BA Transaction Period Filter with Text Search
     */
    public void applyBATransactionPeriodWithTextSearch(int transactionPeriod) throws Exception {
        //BA offset for selection
        int baOffSet = 5;
        this.openFilterModal();
        int modalId = transactionPeriod + baOffSet + 1;
        String strToFilterOn = filterString.get().get(transactionPeriod);
        String selectedFilter = selectAndReturnStatementOrSeparateTRXFromFilterModal(modalId, true);
        String baToDate = AutomationData.getToDate();
        LocalDate baToDateLocalDate = LocalDate.parse(baToDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        LocalDate baFrom90DaysLocalDate = baToDateLocalDate.minusDays(90);
        Logger.logAction("Validate filtering for: " + selectedFilter);
        //Apply filter saved before
        WebElement input = this.filterModal.getElementFromModal(this.inputSearch, this.secsToTimeOut);
        //Remove filter if it was before setup
        try {
            this.filterModal.getElementFromModal(this.inputSearchIconDelete, this.secsToTimeOut).click();
        } catch (Exception e) {
            Logger.logComment("Keyword search not present - nothing to delete");
        }
        if (transactionPeriod % 2 == 0) strToFilterOn = strToFilterOn.toLowerCase();
        input.sendKeys(strToFilterOn);
        if (!strToFilterOn.equals("")) {
            selectedFilter = selectAndReturnStatementOrSeparateTRXFromFilterModal(modalId, true) + "\"" + strToFilterOn + "\"";
        } else {
            selectedFilter = selectAndReturnStatementOrSeparateTRXFromFilterModal(modalId, true);
        }
        //Enter dates in from/to input fields when custom dates are selected
        if (transactionPeriod == 3) {
            //Send key to input dates
            WebElement inputFrom = this.filterModal.getElementFromModal(this.modalBaFromDateInput, secsToTimeOut);
            WebElement inputTo = this.filterModal.getElementFromModal(this.modalBaToDateInput, secsToTimeOut);
            String from, to;
            if (isFrench()) {
                from = baFrom90DaysLocalDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                to = baToDateLocalDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                if (!strToFilterOn.equals("")) {
                    selectedFilter = common.getShortDateFormat(Date.from(baFrom90DaysLocalDate.atStartOfDay(ZoneId.systemDefault()).toInstant())) + " au " + common.getShortDateFormat(Date.from(baToDateLocalDate.atStartOfDay(ZoneId.systemDefault()).toInstant())) + "\"" + strToFilterOn + "\"";
                } else {
                    selectedFilter = common.getShortDateFormat(Date.from(baFrom90DaysLocalDate.atStartOfDay(ZoneId.systemDefault()).toInstant())) + " au " + common.getShortDateFormat(Date.from(baToDateLocalDate.atStartOfDay(ZoneId.systemDefault()).toInstant()));
                }
            } else {
                from = baFrom90DaysLocalDate.format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
                to = baToDateLocalDate.format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
                if (!strToFilterOn.equals("")) {
                    selectedFilter = common.getShortDateFormat(Date.from(baFrom90DaysLocalDate.atStartOfDay(ZoneId.systemDefault()).toInstant())) + " to " + common.getShortDateFormat(Date.from(baToDateLocalDate.atStartOfDay(ZoneId.systemDefault()).toInstant())) + "\"" + strToFilterOn + "\"";
                } else {
                    selectedFilter = common.getShortDateFormat(Date.from(baFrom90DaysLocalDate.atStartOfDay(ZoneId.systemDefault()).toInstant())) + " to " + common.getShortDateFormat(Date.from(baToDateLocalDate.atStartOfDay(ZoneId.systemDefault()).toInstant()));
                }

            }
            inputFrom.sendKeys(from);
            inputTo.sendKeys(to);
        }
        this.applyFilterModal();
        //Validate filter selection when modal is closed
        this.validateFilterTitle();
        //Replace multiple spaces with one space only between words
        String selectedFilterNormalized = selectedFilter.replaceAll("\\s+", " ").trim();
        this.validateFilterSelection(selectedFilterNormalized);
    }

    /**
     * Verify BA Transaction Period Filter with Text Search
     */
    public void verifyBATransactionPeriodsWithTxt(int transactionPeriod, List<String> expectedItemsList) throws Exception {
        List<Map<String, Object>> apiTRX;
        List<String> apiTRXField;
        String baToDate = AutomationData.getToDate();
        LocalDate baToDateLocalDate = LocalDate.parse(baToDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        LocalDate baFrom90DaysLocalDate = baToDateLocalDate.minusDays(90);
        LocalDate baCurrentYear  = LocalDate.parse(new SimpleDateFormat("yyyy-MM-dd").format(common.getFirstDateOfYear(baToDateLocalDate.getYear())).toString(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        LocalDate baPreviousYear  = LocalDate.parse(new SimpleDateFormat("yyyy-MM-dd").format(common.getFirstDateOfYear(baToDateLocalDate.getYear()-1)).toString(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        LocalDate baPreviousYearToDate  = LocalDate.parse(new SimpleDateFormat("yyyy-MM-dd").format(common.getLastDateOfYear(baPreviousYear.getYear())).toString(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));

        List<LocalDate> baDates = new ArrayList<>(Arrays.asList(baFrom90DaysLocalDate, baCurrentYear, baPreviousYear, baToDateLocalDate));
        //Get filtered transactions saved before
        apiTRX = getFilteredTransactions().get(transactionPeriod);
        if (apiTRX.size() != 0 && expectedItemsList.size() != 0) {
            apiTRXField = getFieldFromTransactions(apiTRX, "txnDate");
            assertFilter(expectedItemsList, apiTRXField);
            if (transactionPeriod < 3) {
                //Check each date until to date
                if (transactionPeriod == 2)
                    assertTrue(checkDateInterval(getListOfLocalDates(apiTRXField), baDates.get(transactionPeriod), baPreviousYearToDate), "check if dates are in proper interval");
                else
                    assertTrue(checkDateInterval(getListOfLocalDates(apiTRXField), baDates.get(transactionPeriod), baDates.get(3)), "check if dates are in proper interval");
            } else {
                //Check custom dates - 14 days to toDate
                assertTrue(checkDateInterval(getListOfLocalDates(apiTRXField), baDates.get(0), baDates.get(3)), "check if dates are in proper interval");
            }
        } else {
            Logger.logComment("Table seems to be empty so skipping this check");
        }
    }

    /**
     * Apply BA Filter to Search cheque transactions
     */
    public void baFilterSearchForCheque(String chequeNumber) throws Exception {
        String strToFilterOn = chequeNumber;
        String selectedFilter;
        WebElement input;
        String baToDate = AutomationData.getToDate();
        LocalDate baToDateLocalDate = LocalDate.parse(baToDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        LocalDate baFrom30DaysLocalDate = baToDateLocalDate.minusDays(30);
        //BA offset for selection
        int baOffSet = 5;
        this.openFilterModal();
        int modalId = baOffSet + 4;
        selectedFilter = selectAndReturnStatementOrSeparateTRXFromFilterModal(modalId, true);
        Logger.logAction("Validate filtering for: " + selectedFilter);
        //Apply filter saved before
        input = this.filterModal.getElementFromModal(this.inputSearch, this.secsToTimeOut);
        //Remove filter if it was before setup
        try {
            this.filterModal.getElementFromModal(this.inputSearchIconDelete, this.secsToTimeOut).click();
        } catch (Exception e) {
            Logger.logComment("Keyword search not present - nothing to delete");
        }
        strToFilterOn = strToFilterOn.toLowerCase();
        input.sendKeys(strToFilterOn);
        //Send key to input dates
        WebElement inputFrom = this.filterModal.getElementFromModal(this.modalBaFromDateInput, secsToTimeOut);
        WebElement inputTo = this.filterModal.getElementFromModal(this.modalBaToDateInput, secsToTimeOut);
        String from, to;
        if (isFrench()) {
            from = baFrom30DaysLocalDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            to = baToDateLocalDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            selectedFilter = common.getShortDateFormat(Date.from(baFrom30DaysLocalDate.atStartOfDay(ZoneId.systemDefault()).toInstant())) + " au " + common.getShortDateFormat(Date.from(baFrom30DaysLocalDate.atStartOfDay(ZoneId.systemDefault()).toInstant())) + "\"" + strToFilterOn + "\"";
        } else {
            from = baFrom30DaysLocalDate.format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
            to = baToDateLocalDate.format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
            selectedFilter = common.getShortDateFormat(Date.from(baFrom30DaysLocalDate.atStartOfDay(ZoneId.systemDefault()).toInstant())) + " to " + common.getShortDateFormat(Date.from(baFrom30DaysLocalDate.atStartOfDay(ZoneId.systemDefault()).toInstant())) + "\"" + strToFilterOn + "\"";
        }
        inputFrom.sendKeys(from);
        inputTo.sendKeys(to);
        this.applyFilterModal();
        //Validate filter selection when modal is closed
        this.validateFilterTitle();
        //Replace multiple spaces with one space only between words
        String selectedFilterNormalized = selectedFilter.replaceAll("\\s+", " ").trim();
        Logger.logComment("Filter displayed on transaction details page : " +selectedFilterNormalized);
        this.validateFilterSelection(selectedFilterNormalized);
    }

    /**
     * Validate Lending UI filter component and Layout
     */
    public void validateLendingFilterUI() throws Exception {
        //Lending Account offset for selection
        int lendingOffSet = 10;
        scrollToElement(this.filterFdc);
        //Start validating screen
        this.validateFilterTitle();
        this.validateFilterSelection(LocaleWeb.Filter.filterSectionHeaderTXT);
        //Get statement dates from api calls
        setIndexForAccount(AutomationData.ACCT_CATEGORY.LOANANDMORTGAGES, this.account);
        this.getAccountStatements(AutomationData.ACCT_CATEGORY.LOANANDMORTGAGES, getAcctIndex(), "", "1500");
        //Open filter modal
        this.openFilterModal();
        //Title
        String titleModalFilter = (this.filterModal.getElementFromModal(this.modalTitle, this.secsToTimeOut)).getAttribute("innerText");
        assertEquals(LocaleWeb.Filter.filterModalTitle, titleModalFilter, "Check if modal title is the expected one");
        //Statement label
        String stmtLendingLabel = (this.filterModal.getElementFromModal(this.modalStmtLendingLabel, this.secsToTimeOut)).getAttribute("innerText");
        assertEquals(LocaleWeb.Filter.lendingStatement, stmtLendingLabel, "Check if modal how far  label is the expected one");
        //Since last statement for filtering
        assertEquals(LocaleWeb.Filter.filterSectionHeaderTXT, selectAndReturnStatementOrSeparateTRXFromFilterModal(lendingOffSet));
        //Statement dates for filtering
        assertFilter(getStatementsFromFilterModal(lendingOffSet + 1, getStatementDates().size() + lendingOffSet), getStatementDates());
        //Close/apply/reset buttons check if present
        assertEquals(LocaleWeb.Filter.applyFilterBtn.replaceAll("\n", ""), (this.filterModal.getElementFromModal(this.modalApplyBtn, this.secsToTimeOut)).getAttribute("innerText").replaceAll("\n", ""));
        assertEquals(LocaleWeb.Filter.resetFilterBtn.replaceAll("\n", ""), (this.filterModal.getElementFromModal(this.modalResetBtn, this.secsToTimeOut)).getAttribute("innerText").replaceAll("\n", ""));
        this.closeFilterModal();
    }

    /**
     * Validate Initial Lending UI filter
     */
    public void validateInitialLendingFilter(List<String> expectedItemsList) throws Exception {
        //Validate initial filtering
        //Api call to get filtered transactions
        LocalDate today = LocalDate.now();
        setIndexForAccount(AutomationData.ACCT_CATEGORY.LOANANDMORTGAGES, this.account);
        List<Map<String, Object>> apiTRX = this.getAcctTrx(AutomationData.ACCT_CATEGORY.LOANANDMORTGAGES, getAcctIndex(), "unbilled", "", "", "1500");
        if (apiTRX.size() != 0 && expectedItemsList.size() != 0) {
            //Get txnDate field from API call
            List<String> apiTRXField = this.getFieldFromTransactions(apiTRX, "txnDate");
            assertFilter(expectedItemsList, apiTRXField);
            assertTrue(checkDateInterval(getListOfLocalDates(apiTRXField), common.getDateFromAPIString(getStatementDates().get(0)), today), "check if dates are in proper interval");
        } else {
            Logger.logComment("Table seems to be empty so skipping this check");
        }
    }

    /**
     * Apply Statement Date Lending UI filter
     */
    public void applyLendingTableStatementDateFilter(int statementDateIndex) throws Exception {
        //Lending Account offset for selection
        int lendingOffset = 10;
        this.openFilterModal();
        int modalId = statementDateIndex + 1 + lendingOffset;
        Logger.logAction("Validate filtering for: " + getStatementDates().get(statementDateIndex));
        String selectedFilter = selectAndReturnStatementOrSeparateTRXFromFilterModal(modalId, true);
        this.applyFilterModal();
        //Validate filter selection when modal is closed
        this.validateFilterTitle();
        this.validateFilterSelection(selectedFilter);
    }

    /**
     * Verify Statement Date Lending UI filter
     */
    public void verifyLendingTableStatementDateFilter(int statementDateIndex, List<String> expectedItemsList) throws Exception {
        // api call to get filtered transactions
        List<Map<String, Object>> apiTRX = this.getAcctTrx(AutomationData.ACCT_CATEGORY.LOANANDMORTGAGES, getAcctIndex(), getStatementDates().get(statementDateIndex), "", "", "1500");
        //Save filters and transaction filtered
        if (apiTRX.size() != 0 && expectedItemsList.size() != 0) {
            // get txnDate field from API call
            List<String> apiTRXField = this.getFieldFromTransactions(apiTRX, "txnDate");
            assertFilter(expectedItemsList, apiTRXField);
            if (statementDateIndex < 2) {
                assertTrue(checkDateInterval(getListOfLocalDates(apiTRXField), common.getDateFromAPIString(getStatementDates().get(statementDateIndex + 1)), common.getDateFromAPIString(getStatementDates().get(statementDateIndex))), "check if dates are in proper interval");
            } else {
                assertTrue(checkDateInterval(getListOfLocalDates(apiTRXField), LocalDate.MIN, common.getDateFromAPIString(getStatementDates().get(statementDateIndex))), "check if dates are in proper interval");
            }
        } else {
            Logger.logComment("Table seems to be empty so skipping this check");
        }
    }

    /**
     * Select a return item selected ( optional based on flag provided)
     *
     * @param statementId - Statement ID
     * @param selectItem  - Select Item
     * @return String
     */
    private String selectAndReturnStatementOrSeparateTRXFromFilterModal(int statementId, boolean... selectItem) throws Exception {
        WebElement selectedItem;
        boolean selectBoolean = selectItem.length >= 1 && selectItem[0];
        switch (statementId) {
            //Credit card Accounts
            case 0 -> selectedItem = this.filterModal.getElementsFromModal(this.modalStmtPeriod, this.secsToTimeOut).get(0);
            case 1 -> selectedItem = this.filterModal.getElementsFromModal(this.modalStmtPeriod, this.secsToTimeOut).get(1);
            case 2 -> selectedItem = this.filterModal.getElementsFromModal(this.modalStmtPeriod, this.secsToTimeOut).get(2);
            case 3 -> selectedItem = this.filterModal.getElementsFromModal(this.modalStmtPeriod, this.secsToTimeOut).get(3);
            case 4 -> selectedItem = this.filterModal.getElementFromModal(this.modalSeparateOpt1, this.secsToTimeOut);
            case 5 -> selectedItem = this.filterModal.getElementFromModal(this.modalSeparateOpt2, this.secsToTimeOut);
//          //Bank Accounts
            //Filter by date
            case 6 -> selectedItem = this.filterModal.getElementsFromModal(this.modalFilterByDate, this.secsToTimeOut).get(0);
            case 7 -> selectedItem = this.filterModal.getElementsFromModal(this.modalFilterByDate, this.secsToTimeOut).get(1);
            case 8 -> selectedItem = this.filterModal.getElementsFromModal(this.modalFilterByDate, this.secsToTimeOut).get(2);
            case 9 -> selectedItem = this.filterModal.getElementsFromModal(this.modalFilterByDate, this.secsToTimeOut).get(3);
            //Lending Accounts
            case 10 -> selectedItem = this.filterModal.getElementsFromModal(this.modalStmtLendingPeriod, this.secsToTimeOut).get(0);
            case 11 -> selectedItem = this.filterModal.getElementsFromModal(this.modalStmtLendingPeriod, this.secsToTimeOut).get(1);
            case 12 -> selectedItem = this.filterModal.getElementsFromModal(this.modalStmtLendingPeriod, this.secsToTimeOut).get(2);
            case 13 -> selectedItem = this.filterModal.getElementsFromModal(this.modalStmtLendingPeriod, this.secsToTimeOut).get(3);
            //Transaction types
            case 14 -> selectedItem = this.filterModal.getElementsFromModal(this.modalTransactionType, this.secsToTimeOut).get(0);
            case 15 -> selectedItem = this.filterModal.getElementsFromModal(this.modalTransactionType, this.secsToTimeOut).get(1);
            case 16 -> selectedItem = this.filterModal.getElementsFromModal(this.modalTransactionType, this.secsToTimeOut).get(2);
            case 17 -> selectedItem = this.filterModal.getElementsFromModal(this.modalTransactionType, this.secsToTimeOut).get(3);
            case 18 -> selectedItem = this.filterModal.getElementsFromModal(this.modalTransactionType, this.secsToTimeOut).get(4);
            case 19 -> selectedItem = this.filterModal.getElementsFromModal(this.modalTransactionType, this.secsToTimeOut).get(5);


            default -> {
                return "No Selection";
            }
        }
        if (selectBoolean) selectedItem.click();
        return selectedItem.getAttribute("innerText");
    }

    public void closeFilterModal() throws Exception {
        (this.filterModal.getElementFromModal(this.modalCloseBtn, this.secsToTimeOut)).click();
    }

    public void applyFilterModal() throws Exception {
        (this.filterModal.getElementFromModal(this.modalApplyBtn, this.secsToTimeOut)).click();
    }

    public void resetFilterModal() throws Exception {
        (this.filterModal.getElementFromModal(this.modalResetBtn, this.secsToTimeOut)).click();
    }

    private void openFilterModal() throws Exception {
        scrollToElement(findElementBy(new ByChained(this.filterFdc, this.filterBtn)));
        getElementChainedByAndTime(this.filterFdc, this.filterBtn, this.secsToTimeOut).click();
    }

    /**
     * validate filter Title
     */
    private void validateFilterTitle() throws Exception {
        scrollToElement(findElementBy(new ByChained(this.filterFdc, this.filterTitle)));
        String titleFilter = getElementChainedByAndTime(this.filterFdc, this.filterTitle, this.secsToTimeOut).getAttribute("innerText");
        assertEquals(LocaleWeb.Filter.filterSectionTitle, titleFilter, "Check if filter title is the expected one");
    }

    /**
     * validate if selected filter is the one expected
     *
     * @param expectedValue - Expected Value
     */
    public void validateFilterSelection(String expectedValue) throws Exception {
        String filterSelected = (getElementChainedByAndTime(this.filterFdc, this.filterSelected, this.secsToTimeOut)).getAttribute("innerText");
        common.verifyNonFormattedTxt(filterSelected, expectedValue);
    }

    /**
     * get statements dates from Modal
     *
     * @param offset             - Offset
     * @param statementsOnScreen - Statement On Screen
     */
    private List<String> getStatementsFromFilterModal(int offset, int statementsOnScreen) {
        List<String> statements = new ArrayList<>();
        for (int i = offset; i <= statementsOnScreen; i++) {
            try {
                statements.add(selectAndReturnStatementOrSeparateTRXFromFilterModal(i));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return statements;
    }

    /**
     * assert filter for transactions form screen and api calls
     *
     * @param fromScreen - List from Screen
     * @param fromApi    - List from API
     */
    private void assertFilter(List<String> fromScreen, List<String> fromApi) {
        List<LocalDate> screenList = new ArrayList<>();
        List<LocalDate> apiList = new ArrayList<>();
        assertEquals(fromScreen.size(), fromApi.size(), String.format("UI List size '%s' is not matching the API list size '%s'", fromScreen.size(), fromApi.size()));
        fromScreen.forEach(date -> {
            try {
                screenList.add(common.getDateFromString(date));
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        fromApi.forEach(apiDate -> {
            try {
                apiList.add(common.getDateFromAPIString(apiDate));
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        assertEquals(screenList, apiList, "check if Api filter is in sync with filter from screen");
    }


    // ******************************** API calls

    /**
     * Api call to get acct Index for a specific account
     *
     * @param acctCategory - Account Category ENUM
     * @param acct         - Account
     */
    private void setIndexForAccount(AutomationData.ACCT_CATEGORY acctCategory, String acct) {
        Integer acctIndex;
        String acctFormatted = common.formatAccount(acctCategory, acct);
        acctIndex = BOS_Base.getAcctIndexForAccount(acctCategory, acctFormatted);
        setAcctIndex(acctIndex);
    }

    /**
     * API calls to save statements dates for an account. Usually fromCredit Card type
     *
     * @param acctIndex - Account Index
     * @param filter - Filter Text
     * @param limit - Limit
     */
    private void getAccountStatements(AutomationData.ACCT_CATEGORY acctCategory, Integer acctIndex, String filter, String limit) {
        List<String> statements;
        statements = BOS_Base.getStatementDatesForAccount(acctCategory, acctIndex, filter, limit);
        setStatements(statements);
    }

    /**
     * API calls to retrieve transactions for specific account and filter
     *
     * @param acctType - Account Type
     * @param acctIndex - Account Index
     * @param filter - Filter
     * @param fromDate - From Date
     * @param toDate - To Date
     * @param limit - Limit
     * @return - List
     */
    private List<Map<String, Object>> getAcctTrx(AutomationData.ACCT_CATEGORY acctType, Integer acctIndex, String filter, String fromDate, String toDate, String limit) {
        return BOS_Base.getAccountTransactions(acctType, acctIndex, filter, fromDate, toDate, limit);
    }

    /**
     * Get the list of specific field from transactions returned from API call
     *
     * @param transactions - Transactions List
     * @param fieldName - Field Name
     * @return - List
     */
    private List<String> getFieldFromTransactions(List<Map<String, Object>> transactions, String fieldName) {
        List<String> fieldList = new ArrayList<>();
        transactions.forEach(map -> {
            // currently in qa56 it is used txtDate if the transactions are posted
            fieldList.add((String) map.get(fieldName));
        });
        return fieldList;
    }

    /**
     * validate if transaction dates are in the proper interval
     *
     * @param listToBeChecked - List to be checked
     * @param from            - FROM
     * @param to              - TO
     * @return boolean
     */
    private boolean checkDateInterval(List<LocalDate> listToBeChecked, LocalDate from, LocalDate to) {
        List<LocalDate> filteredDate;
        filteredDate = listToBeChecked.stream().filter(date -> (date.isBefore(from) || date.isAfter(to))).collect(Collectors.toList());
        if (filteredDate.size() > 0)
            Logger.logWarning(" Dates not in Interval:" + from.toString() + " -- " + to.toString() + filteredDate);
        return filteredDate.size() == 0;
    }

    /**
     * convert Strings from APi calls into Local dates
     *
     * @param listOfDates - List of Dates
     * @return List<LocalDate>
     */
    private List<LocalDate> getListOfLocalDates(List<String> listOfDates) {
        List<LocalDate> localDateList = new ArrayList<>();
        listOfDates.forEach(strDate -> {
            try {
                localDateList.add(common.getDateFromAPIString(strDate));
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        return localDateList;
    }

    /**
     * Filter transactions received from API calls based on column name and filter value
     *
     * @param transactions - Transactions List
     * @param fieldName    - Field Name
     * @param filterString - Filter String
     * @return - List<Map<String, Object>>
     */
    private List<Map<String, Object>> filterTransactions(List<Map<String, Object>> transactions, String fieldName, String filterString) {
        List<Map<String, Object>> fieldListFiltered;
        fieldListFiltered = transactions.stream().filter(field -> ((String) field.get(fieldName)).contains(filterString)).collect(Collectors.toList());
        return fieldListFiltered;
    }

    /**
     * Select a Radio Button based on the value
     *
     * @param radioValue - Radio Value
     */
    public void selectRadioButtonFromFilterModal(String radioValue) throws Exception {
        WebElement selectedItem = this.filterModal.getElementFromModal(By.xpath(String.format(modalRadioButton, radioValue)), AutomationData.WAIT_TIME_30S);
        selectedItem.click();
    }

}
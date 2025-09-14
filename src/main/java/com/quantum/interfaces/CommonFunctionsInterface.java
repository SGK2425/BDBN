package com.quantum.interfaces;

import com.quantum.steps.AutomationData;
import com.quantum.steps.ui.globals.freddy.Table;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import java.math.BigDecimal;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public interface CommonFunctionsInterface {

    /**
     * To select Back Button in any of the page
     *
     * @throws Exception
     */
    void selectBack() throws Exception;

    /**
     * To select Close Button in any of the page
     *
     * @throws Exception
     */
    void selectClose() throws Exception;

    /**
     * To select Close Button in any of the page
     *
     * @throws Exception
     */
    void selectDone() throws Exception;

    /**
     * To select Continue Button in any of the page
     *
     * @throws Exception
     */
    void selectContinue() throws Exception;

    /**
     * select Continue Button on EMT (Send Money/Request Money) Form
     *
     * @throws Exception
     */
    void selectContinueButton() throws Exception;

    /**
     * To select Yes Button in any of the page
     *
     * @throws Exception
     */
    void selectYes() throws Exception;

    /**
     * To select Yes, Delete Button in any of the page
     *
     * @throws Exception
     */
    void selectYesDelete() throws Exception;

    /**
     * To select No Button in any of the page
     *
     * @throws Exception
     */
    void selectNo() throws Exception;

    /**
     * To select Cancel button or button text
     *
     * @throws Exception
     */
    void selectCancel() throws Exception;

    /**
     * Scroll to find and select button by it's label name
     *
     * @param buttonLabel - name of the button to select
     * @throws Exception
     */
    void scrollAndClickButtonByLabel(String buttonLabel) throws Exception;

    /**
     * Select & enter message field in Send Money/Request money etc. forms
     *
     * @param message - Message to enter into message field
     * @throws Exception
     */
    void selectAndEnterMessage(String message) throws Exception;

    /**
     * Wait for the spinning loading indicator to disappear
     *
     * @throws Exception
     */
    void waitForLoadingIndicatorToDisappear() throws Exception;

    /**
     * Wait for spinning loading indicator to disappear and specify time in milliseconds
     *
     * @param timeInSeconds wait time in seconds
     * @throws Exception
     */
    void waitForLoadingIndicatorToDisappear(int timeInSeconds) throws Exception;

    /**
     * Select More Menu from Tab bar
     *
     * @throws Exception
     */
    void selectTabBarMoreMenu() throws Exception;

    /**
     * Select Pay & Transfer from Tab bar
     *
     * @throws Exception
     */
    void selectTabBarPayAndTransfer() throws Exception;

    /**
     * Select Home from Tab bar
     *
     * @throws Exception
     */
    void selectTabBarHome() throws Exception;

    /**
     * Select Checkbox and Confirm selection.
     *
     * @throws Exception
     */
    void selectCheckboxByXpath(String locator) throws Exception;

    /**
     * Select Radio Button and Confirm selection.
     *
     * @throws Exception
     */
    void selectRadioButtonByXpath(String locator) throws Exception;

    /**
     * Click outside an Element with x,y coordinates offset
     *
     * @param - webElem WebElement
     * @param - offsetX int
     * @param - offsetY int
     * @throws Exception
     */
    void clickOutsideElement(WebElement webElem, int offsetX, int offsetY) throws Exception;

    /**
     * Refresh Browser
     */
    void refreshBrowser() throws Exception;

    /**
     * validate the amount format by Country and Language
     */
    void validateAmountByCountry(String amount) throws Exception;

    /**
     * Get decimal amount from locale format
     *
     * @param formattedAmount
     * @return
     * @throws Exception
     */
    boolean isAmountFormatMatchWithActualAmount(String formattedAmount, BigDecimal amount) throws Exception;

    /**
     * Press key
     */
    void pressKey(Keys key) throws Exception;

    /**
     * Get the Text by Contain Text and verify the actual vs expected results
     *
     * @throws Exception
     */
    void verifyTextByContainText(String expectedText) throws Exception;

    /**
     * Select element and check if attribute is present after click
     *
     * @param locator           - By element to be identified
     * @param secsToWait        - secs to wait to identify element
     * @param attrName          - attrName to be extracted
     * @param attrExpectedValue - expected value for attribute
     * @param assertMessage     - message to be displayed in assertion
     * @throws Exception
     */
    void assertIfAttributeIsPresentInElementAfterClick(By locator, String attrName, String attrExpectedValue, String assertMessage, int secsToWait) throws Exception;

    /**
     * Select element and check if attribute is present after click
     *
     * @param elementToCLick - By element to click
     * @param secsToWait     - secs to wait to identify element
     * @param elementToCheck - By element to check
     * @param textToCheck    - expected value for text
     * @param assertMessage  - message to be displayed in assertion
     * @throws Exception
     */
    void assertIfTextIsPresentInElementAfterClickOnAnotherElement(By elementToCLick, By elementToCheck, String textToCheck, String assertMessage, int secsToWait) throws Exception;

    /**
     * Select element and check if attribute is present after click
     *
     * @param parentLocator       - By element parent
     * @param sectToWaitForParent - secs to wait to identify parent
     * @param childLocator        - By element children
     * @throws Exception
     */
    Map<String, String> checkFocusOnElements(By parentLocator, By childLocator, int sectToWaitForParent) throws Exception;

    /**
     * Select element and check if attribute is present after click
     *
     * @param el           - WebElement element
     * @param fakeText     - if a random test is need it
     * @param textToInsert - text to be inserted - ignored when fakeText is True
     * @param stringLength - length of the fake string to be inserted only  when fakeTest is true is considered
     * @throws Exception
     */
    void insertInnerTextInElement(WebElement el, String textToInsert, Boolean fakeText, int stringLength) throws Exception;

    /**
     * Scroll and click by
     */
    void scrollAndClickElement(By by) throws Exception;

    /**
     * Scroll and focus
     */
    void verifyElementFocused(By by) throws Exception;

    /**
     *  Select Banner error and click Banner Element
     */

    void verifyErrorBannerWithScrollability(ArrayList arr) throws Exception;

    /**
     *  Select Banner error and click Banner Element
     *  this method internally calls verifyErrorBannerWithScrollability(ArrayList arr)
     *
     *  @param byError locator of the error link in banner
     */
    void verifyErrorBannerWithScrollability(By byError) throws Exception;

    /**
     * Scroll and click element by
     */
    void scrollAndClickElement(WebElement element) throws Exception;

    /**
     * Select menu and click an option
     *
     * @param locator
     * @param option
     * @param optionValueToCompare
     * @param secsToTimeout
     * @throws Exception
     */
    void selectMenuAndClickOnOption(By locator, int option, String optionValueToCompare, int secsToTimeout, List<String>... optionList) throws Exception;

    /**
     * Select menu and click an option
     *
     * @param option
     * @param optionValueToCompare
     * @param myDropDown
     * @throws Exception
     */
    public void selectMenuAndClickOnOptionSelectElement(int option, String optionValueToCompare, WebElement myDropDown, List<String>... dropdownList) throws Exception;

    /**
     * Returns status of Element present or not
     */
    boolean checkElementPresentOrNotAfter(By elementLocator) throws Exception;

    /**
     * Returns status if Amount is in valid format
     */
    boolean isAmountFormatValid(String actualAmount) throws Exception;

    /**
     * Check elements anchored (InLine Errors)
     *
     * @param parentLocator   - element with Anchored lines
     * @param childElement    - lines expected to be anchored to element
     * @param numbersExpected - expected number of lines
     * @param childrenText    - Lists of String message expected
     * @param secsToTimeOut   - secs to wait for errors to be present
     * @param assertMessage   - assertion error message
     * @throws Exception
     */
    public void checkAnchoredElementsToParent(By parentLocator, By childElement, int numbersExpected, List<String> childrenText, int secsToTimeOut, String assertMessage) throws Exception;

    /**
     * assert if only one element is present on screen
     *
     * @param firstElement
     * @param secondElement
     * @param elementType
     * @throws Exception
     */
    void assertOnlyOneElementIsDisplayed(By firstElement, By secondElement, String elementType) throws Exception;

    /**
     * Extract Numbers From String based on max length
     *
     * @param str
     * @return
     * @throws Exception
     */
    String getNumbersOrEmptyValueFromString(String str, int maxLength) throws Exception;

    /**
     * Extract Decimal From String based on max length
     *
     * @param str
     * @return
     * @throws Exception
     */
    String getDecimalOrEmptyValueFromString(String str, int maxLength) throws Exception;

    /**
     * Get currency format
     *
     * @param amount
     * @return
     * @throws Exception
     */
    String getCurrencyFormat(BigDecimal amount) throws Exception;

    /**
     * Get Amount By Format
     *
     * @param formattedAmount
     * @return Amount Int
     * @throws Exception
     */
    int getAmountToIntByFormat(String formattedAmount) throws Exception;

    /**
     * Return the list of Times Expected based on the Today's Date or Past Date
     *
     * @param useCurrentDateAndTime - Use True - if hour before current time is need to be considered
     * @return Array List of possible times according to Boolean Flag
     * @throws Exception
     */
    ArrayList<String> getTimeValuesExpBasedOnCurrentDateFlag(boolean useCurrentDateAndTime) throws Exception;

    /**
     * Return the Date expected in French and English Format
     *
     * @param sDate - Date that needs to be converted to specific format
     * @return Formatted Date returned in corresponding format
     * English - (MMM DD, YYYY)
     * French - (DD MMM YYYY)
     * @throws Exception
     */
    String getShortDateFormat(Date sDate) throws Exception;

    /**
     * Return the Date expected in French and English Format
     *
     * @param sDate
     * @param prependZeroToDay
     * @return Formatted Date returned in corresponding format
     * English - (MMM DD, YYYY) or (MMM D, YYYY)
     * French - (DD MMM YYYY) or (D MMM YYYY)
     * @throws Exception
     */
    String getShortDateFormat(Date sDate, boolean prependZeroToDay) throws Exception;

    /**
     * Return the LocaleDate from the passed string of Date French and English Format
     *
     * @param dateString - English/French Date that needs to be converted to Locale Date
     * @return Date returned
     * English - (MMM DD, YYYY)
     * French - (DD MMM YYYY)
     * @throws Exception
     */
    LocalDate getDateFromShortDateString(String dateString) throws Exception;

    /**
     * Return the LocaleDate from the passed string of Date French and English Format
     *
     * @param dateString
     * @return Date returned
     * @throws Exception
     */
    LocalDate getDateFromFullDateString(String dateString) throws Exception;

    /**
     * Return the Currency String from the passed string of Date French and English Format
     *
     * @param amount - Big Decimal Amount that needs to converted to Currency Format
     * @return Currency Format
     */
    String currencyFormatter(BigDecimal amount) throws ParseException, Exception;

    /**
     * Return the Currency String from the passed string of Date French and English Format
     *
     * @param amt    - String Amount that needs to converted to Currency Format
     * @param locale - Locale of the currency expected
     * @return Currency Format
     */
    String currencyFormatter(BigDecimal amt, Locale locale) throws Exception;

    /**
     * Return the Currency String from the passed string of Date French and English Format
     *
     * @param amt                - String Amount that needs to converted to Currency Format
     * @param locale             - Locale of the currency expected
     * @param fixedDecimalDigits - Max Decimal Digits upto which amount needs to rounded up
     * @return Currency Format
     */
    String currencyFormatterFixedDecimalDigits(BigDecimal amt, Locale locale, int fixedDecimalDigits);

    /**
     * Return the BigDecimal from the passed string Amount
     *
     * @param amount - String Amount that needs to converted to Currency Format
     * @param locale - Currency format expected
     * @return BigDecimal Amount
     */
    BigDecimal parseAmount(final String amount, final Locale locale) throws ParseException;

    /**
     * Select and validate option selected
     *
     * @param locator
     * @param option
     * @param secsToTimeout
     * @throws Exception
     */
    public void selectValidateMenuAndClickOnOptionText(By locator, String option, int secsToTimeout) throws Exception;

    /**
     * Select and validate option selected
     *
     * @param option
     * @param myDropDown
     * @throws Exception
     */
    public void selectValidateMenuAndClickOnOptionTextSelectElement(String option, WebElement myDropDown) throws Exception;

    /**
     * Select and validate option selected
     *
     * @param option
     * @param myDropDown
     * @throws Exception
     */
    public void selectValidateMenuAndClickOnOptionVisibleTextSelectElement(String option, WebElement myDropDown) throws Exception;
    
    /**
     * Return the date format as expected in French and English Format
     *
     * @param dateInMMYYYY must accept "01/2021" format only
     * @return Return the date format as "Jan 2021" in english and "janv. 2021" in french
     * @throws Exception
     */
    String getMonthAndYearFormat(String dateInMMYYYY, boolean needFrenchCustomList) throws Exception;

    /**
     * Get number of months between two date range
     *
     * @param fromDate accepts "01/2021"
     * @param toDate   "10/2021"
     * @return No of months
     * @throws Exception
     */
    int getNumberOfMonthsWithinRange(String fromDate, String toDate) throws Exception;

    /**
     * Get currency without format
     *
     * @param amount
     * @return String value either with '.' for english or with ',' for french
     * @throws Exception
     */
    String getCurrencyWithoutFormat(BigDecimal amount) throws Exception;

    /**
     * helper method to do a round trip conversion string<->date to assert sorting on date type using Locale
     *
     * @param stringDate (EN Apr 23, 2021 - FR 23 avr 2021)
     * @return
     */
    LocalDate getDateFromString(String stringDate) throws Exception;

    /**
     * Check Column Sorting
     *
     * @param table             - Table on which sorting needs to be checked
     *                          String columnName - Name of Column on which sorting needs to be verified
     *                          Table.WhatDataType DataType - Data Type of the column
     *                          Table.WhatTypeSort - What Type of Sorting is needed
     * @param tablePaginationBy
     * @throws Exception
     */
    void columnSorting(By table, By tablePaginationBy, String columnLabel, Table.WhatDataType dataType, Table.WhatTypeSort sortingType) throws Exception;

    /**
     * Check RGMT Amount Column Sorting
     *
     * @param table             - Table on which sorting needs to be checked
     *                          String columnName - Name of Column on which sorting needs to be verified
     *                          Table.WhatDataType DataType - Data Type of the column
     *                          Table.WhatTypeSort - What Type of Sorting is needed
     * @param tablePaginationBy
     * @throws Exception
     */
    void columnRGMSortAmount(By table, By tablePaginationBy, String columnLabel, Table.WhatDataType dataType, Table.WhatTypeSort sortingType) throws Exception;

    /**
     * Check Amount Column Sorting
     *
     * @param table             - Table on which sorting needs to be checked
     *                          String columnName - Name of Column on which sorting needs to be verified
     *                          Table.WhatTypeSort - What Type of Sorting is needed
     * @param tablePaginationBy
     * @throws Exception
     */
    void transactionAmountColumnSorting(By table, By tablePaginationBy, String columnLabel, Table.WhatTypeSort sortingType) throws Exception;

    /**
     * Check First Value in the Column for Sorting
     * Read the first Value of the Column (*) and check its sorting
     *
     * @param table             - Table on which sorting needs to be checked
     *                          String columnName - Name of Column on which sorting needs to be verified
     *                          Table.WhatDataType DataType - Data Type of the column
     *                          Table.WhatTypeSort - What Type of Sorting is needed
     * @param tablePaginationBy
     * @throws Exception
     */
    void firstValueColumnSorting(By table, By tablePaginationBy, String columnLabel, Table.WhatDataType dataType, Table.WhatTypeSort sortingType) throws Exception;

    /**
     * Check First Value in the Column for Sorting Remove the NickName
     * Read the first Value of the Column (*) and check its sorting (Remove NickName)
     *
     * @param table             - Table on which sorting needs to be checked
     *                          String columnName - Name of Column on which sorting needs to be verified
     *                          Table.WhatDataType DataType - Data Type of the column
     *                          Table.WhatTypeSort - What Type of Sorting is needed
     * @param tablePaginationBy
     * @throws Exception
     */
    void firstValueNoNickNameColumnSorting(By table, By tablePaginationBy, String columnLabel, Table.WhatDataType dataType, Table.WhatTypeSort sortingType) throws Exception;

    /**
     * Get Date
     *
     * @param day
     * @param month
     * @param year
     * @return
     * @throws Exception
     */
    Date getDate(int day, int month, int year) throws Exception;

    /**
     * Get Date
     *
     * @param date
     * @return
     * @throws Exception
     */
    Date getDate(LocalDate date) throws Exception;

    /**
     * Get Local Date
     *
     * @param day
     * @param month
     * @param year
     * @return
     * @throws Exception
     */
    LocalDate getLocalDate(int day, int month, int year) throws Exception;

    /**
     * Get Local Date
     *
     * @param date
     * @return
     * @throws Exception
     */
    LocalDate getLocalDate(Date date) throws Exception;

    /**
     * Get Date String
     *
     * @param day
     * @param month
     * @param year
     * @return 'MM/DD/YYYY' When English and 'DD/MM/YYYY' When French
     * @throws Exception
     */
    String getDateString(int day, int month, int year) throws Exception;

    /**
     * Get Date String
     *
     * @param date
     * @return 'MM/DD/YYYY' When English and 'DD/MM/YYYY' When French
     * @throws Exception
     */
    String getDateString(Date date) throws Exception;

    /**
     * Get Date String
     *
     * @param date
     * @return 'MM/DD/YYYY' When English and 'DD/MM/YYYY' When French
     * @throws Exception
     */
    String getDateString(LocalDate date) throws Exception;

    /**
     * Verify the Txt that is HTML formatted - By stripping out all HTML formats
     * Read TXT from the WebElement
     *
     * @param el       - WebElement to compare the Expected Txt against
     * @param expected - Expected Txt to compare
     */
    void verifyNonFormattedTxt(WebElement el, String expected) throws Exception;

    /**
     * Verify the Txt that is HTML formatted - By stripping out all HTML formats
     * Overloaded if we have the TXT then directly pass the TXT
     *
     * @param actual   - Actual Txt to compare
     * @param expected - Expected Txt to compare
     */
    void verifyNonFormattedTxt(String actual, String expected) throws Exception;


    /**
     * @param deleteOldExecutions - if old folders needs to be deleted or not
     * @throws Exception
     */
    void downloadPerfectoExecution(Boolean deleteOldExecutions) throws Exception;

    /**
     * Get Local Date with full month
     *
     * @return 'MMMM d, yyyy' When English and 'd MMMM yyyy' When French
     * @throws Exception
     */
    String getLocalDateNow() throws Exception;


    /**
     * return acct drop down list for specific transfer/BillPayment
     *
     * @param actListType
     * @return
     */
    List<String> getAcctListDropDown(AutomationData.ACCT_DROPDOWN_LIST actListType);

    /**
     * Return the BigDecimal from the passed string Amount
     *
     * @param amount - String Amount that needs to converted to Currency Format
     * @return BigDecimal Amount
     */
    BigDecimal parseAmount(final String amount) throws ParseException;

    /**
     * format account as per UI
     *
     * @param acctCategory
     * @param account
     * @return
     */
    String formatAccount(AutomationData.ACCT_CATEGORY acctCategory, String account);

    /**
     * get date form API calls - statements array in format YYYY-MM-DD
     *
     * @param strDate
     * @return
     * @throws Exception
     */
    LocalDate getDateFromAPIString(String strDate) throws Exception;

    /**
     * Return the Date expected in French and English Format
     *
     * @param sDate - Date that needs to be converted to specific format
     * @return Formatted Date returned in corresponding format
     * English - (MMMM DD, YYYY) - August
     * French - (DD MMMM YYYY)
     * @throws Exception
     */
    String getFullDateFormat(Date sDate) throws Exception;


    /**
     * get all values from dropDown
     *
     * @param dropDown
     * @param sectToTimeOut - secs to timeout
     * @return
     * @throws Exception
     */
    List<String> getDropDownValues(By dropDown, int sectToTimeOut) throws Exception;


    /**
     * get all values from dropDown WebEleemnt
     *
     * @param myDropDown
     * @return
     * @throws Exception
     */
    List<String> getDropDownValuesFromWebElement(WebElement myDropDown) throws Exception;

    /**
     * get selected value from dropDown
     *
     * @param dropDown
     * @param secsToTimeout
     * @return
     * @throws Exception
     */
    String getSelectedDropDownValue(By dropDown, int secsToTimeout) throws Exception;


    /**
     * get selected value from dropDown
     *
     * @param myDropDown
     * @return
     * @throws Exception
     */
    String getSelectedDropDownValueFromWebElement(WebElement myDropDown) throws Exception;

    /**
     * Format a localDate to a provided format as DateTimeFormatter
     *
     * @param ldt
     * @param dtf
     * @return
     * @throws Exception
     */
    public String getFormattedDateFromLocalDate(LocalDate ldt, DateTimeFormatter dtf) throws Exception;

    /**
     * builder method for address for Add Authorized User
     *
     * @return
     * @throws Exception
     */
    String getAddressFromProfile() throws Exception;

    /**
     * Format a String to a Mobile Number format
     *
     * @param phoneNumber - String phoneNumber (10 Digit)
     * @return formatted phone number (XXX)XXX-XXXX
     * @throws Exception
     */
    String getMobileNumberFormat(String phoneNumber) throws Exception;

    /**
     * verify if a text is present in the element list also adding index and offset for index as part of the text if is necessary
     * used to validate in Link to your profile page
     *
     * @param listOfElements
     * @param textToBeChecked
     * @param indexToBeAdded
     * @param indexOffset
     * @return
     * @throws Exception
     */
    boolean isTextFromListElements(List<WebElement> listOfElements, String textToBeChecked, boolean indexToBeAdded, int ... indexOffset) throws Exception;

    /**
     * click on an element a number Of times
     *
     * @param parentElement
     * @param element
     * @param numberOfTimes
     * @throws Exception
     */
    void clickOnElementANumberOfTimes(By parentElement, By element, int numberOfTimes) throws Exception;

    /**
     * Verify current web page title
     * @throws Exception
     */
    void verifyPageTitle(String expectedPageTitle) throws Exception;

    /**
     * Verify Print Element on Mobile and Web
     * @throws Exception
     */
    void checkPrintElementOnScreen(By printLocatorBy) throws Exception;

    /**
     * Verify Image Element on Mobile and Web
     * @throws Exception
     */
    void checkImageElementOnScreen(By imageLocatorBy) throws Exception;

    /**
     * Enter a value in the numeric Type input Box
     * Traditional Send Keys are not working on the Mobile so a specific KeyBoard command is being used.
     * Check the Mobile implementation
     * @throws Exception
     */
    void enterValueInNumericTypeInputBox(By inputBoxBy, String inputStr) throws Exception;

    /**
     * Click on No button for confirmation pop up
     * @throws Exception
     */
    void clickNoButtonOnPopup() throws Exception;
    /**
     * Click on Yes button for confirmation pop up
     * @throws Exception
     */
    void clickYesButtonOnPopup() throws Exception;
    /**
     * Open settings and turn of passcode
     * @throws Exception
     */
    void openSettingsTurnOnPasscode() throws Exception;
    /**
     * Open settings and turn off passcode
     * @throws Exception
     */
    void openSettingsTurnOffPasscode() throws Exception;

    /**
     * click on Maybe Later button on first time login
     * @throws Exception
     */
    void clickMaybeLater() throws Exception;

    /**
     * click on Yes Please button on first time login
     * @throws Exception
     */
    void clickYesPleaseButton() throws Exception;

    /**
     * sets all the time related fields to ZERO!
     *
     * @param date
     *
     * @return Date with hours, minutes, seconds and ms set to ZERO!
     */
     Date getZeroTime( final Date date );

    /**
     * Set the time of the given Date
     *
     * @param date
     * @param hourOfDay
     * @param minute
     * @param second
     * @param ms
     *
     * @return new instance of java.util.Date with the time set
     */
    Date getTime( final Date date, final int hourOfDay, final int minute, final int second, final int ms );

    /***
     *
     * @param year
     * @return Date
     */
    Date getLastDateOfYear(int year);

    /***
     *
     * @param year
     * @return Date
     */
    Date getFirstDateOfYear(int year);

    /** manually disable face id permission for bmo app
      * @throws Exception
      */
    void disableBmoAppFaceID() throws Exception;

    /**
     * Verify actual vs expected by passing locator and expected text
     *
     * @throws Exception
     */
    void verifyTextByLocatorAndExpectedText(By expectedLoc, String expectedText) throws Exception;

    /**
     * click X  or Back Arrow to exit
     * @throws Exception
     */
    void clickExitWebPage() throws Exception;

    /**
     * click on Yes Leave on Confirm Pop Up
     * @throws Exception
     */
    void clickYesLeave() throws Exception;

}
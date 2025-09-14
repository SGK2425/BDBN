package com.quantum.steps.ui.globals.freddy;

import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

import static com.quantum.locale.LocaleBase.isFrench;


public class DatePicker extends PageObject_Base {

    private By datePickerLocator;
    private By leftArrow;
    private By rightArrow;
    private By selectableDateArea;
    private String selectableCellAttribute;
    private final String selectableMonthLongCellAttribute = "aria-label";
    private By closeBtn;
    private int secsToTimeOut;


    private String weekEndMessage = "Date provided '%s' cannot be selected. Looks like it is in range but is a week end date !";
    private String notInRangeMessage = "Date provided '%s' cannot be selected. Is not in the range allowed by Date picker !";

    private String initialDirection = "";
    private Boolean directionIsChanged = false;
    private String direction = "";
    private String lastDateSelectable = "";

    private static ConcurrentHashMap<String, String> enMonths = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, String> frMonths = new ConcurrentHashMap<>();

    static {
        enMonths.put("Jan", "1");
        enMonths.put("Feb", "2");
        enMonths.put("Mar", "3");
        enMonths.put("Apr", "4");
        enMonths.put("May", "5");
        enMonths.put("Jun", "6");
        enMonths.put("Jul", "7");
        enMonths.put("Aug", "8");
        enMonths.put("Sep", "9");
        enMonths.put("Oct", "10");
        enMonths.put("Nov", "11");
        enMonths.put("Dec", "12");

        frMonths.put("jan", "1");
        frMonths.put("fév", "2");
        frMonths.put("mar", "3");
        frMonths.put("avr", "4");
        frMonths.put("mai", "5");
        frMonths.put("jun", "6");
        frMonths.put("jul", "7");
        frMonths.put("aoû", "8");
        frMonths.put("sep", "9");
        frMonths.put("oct", "10");
        frMonths.put("nov", "11");
        frMonths.put("déc", "12");
    }


    /**
     * used for short medium long term searching when left right arrow present in datePicker
     *
     * @param datePickerLocator       - locator for datePicker
     * @param leftArrow               - left arrow locator
     * @param rightArrow              - rightArrow Locator
     * @param selectableDateArea      - selectable date Area
     * @param selectableCellAttribute - cell attribute to be selected
     * @param closeBtn                - close btn
     * @param secsToTimeOut           - secs to wait for search dates
     */
    public DatePicker(By datePickerLocator, By leftArrow, By rightArrow, By selectableDateArea, String selectableCellAttribute,
                      By closeBtn, int secsToTimeOut) {
        this.datePickerLocator = datePickerLocator;
        this.leftArrow = leftArrow;
        this.rightArrow = rightArrow;
        this.selectableDateArea = selectableDateArea;
        this.selectableCellAttribute = selectableCellAttribute;
        this.closeBtn = closeBtn;
        this.secsToTimeOut = secsToTimeOut;
    }

    /**
     * used for long term searching when only month and year is selected
     *
     * @param datePickerLocator       - locator for datePicker
     * @param selectableDateArea      - selectable date Area
     * @param selectableCellAttribute - cell attribute to be selected
     * @param closeBtn                - close btn
     * @param secsToTimeOut           - secs to wait for search dates
     */
    public DatePicker(By datePickerLocator, By selectableDateArea, String selectableCellAttribute,
                      By closeBtn, int secsToTimeOut) {
        this.datePickerLocator = datePickerLocator;
        this.selectableDateArea = selectableDateArea;
        this.selectableCellAttribute = selectableCellAttribute;
        this.closeBtn = closeBtn;
        this.secsToTimeOut = secsToTimeOut;
    }

    /**
     * Recursively parsed date picker and select provided date. Working on both directions
     * If date provided is not in selectable range date picker will be closed with warning message.
     * Assertion on selected date to be done on the calling context
     *
     * @param - Date as string (MM/DD/YYYY)
     * @throws Exception
     */
    public void shortMediumSelectDate(String strDate) throws Exception {
        WebElement arrowToBeClicked = null;
        List<WebElement> selectableDates = getElementsChainedByAndTime(this.datePickerLocator, this.selectableDateArea, this.secsToTimeOut);
        String lastDateOnScreen = selectableDates.get(selectableDates.size() - 1).getAttribute(this.selectableCellAttribute);
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("M/d/yyyy").withLocale(Locale.CANADA);
        if (isFrench()) {
            dtf = DateTimeFormatter.ofPattern("d/M/yyyy").withLocale(Locale.CANADA_FRENCH);
        }
        LocalDate enteredDate = LocalDate.parse(strDate, dtf);
        LocalDate lastDateFromScreen = LocalDate.parse(lastDateOnScreen, dtf);

        // setup direction and check if direction is not changed in case that date is not selectable (week end date)
        if (enteredDate.isAfter(lastDateFromScreen)) {
            arrowToBeClicked = getElementChainedByAndTime(this.datePickerLocator, this.rightArrow, this.secsToTimeOut);
            direction = "right";
            if (initialDirection.equals("")) {
                initialDirection = "right";
            }
            if (!initialDirection.equals(direction)) {
                directionIsChanged = true;
            }
        } else {
            arrowToBeClicked = getElementChainedByAndTime(this.datePickerLocator, this.leftArrow, this.secsToTimeOut);
            direction = "left";
            if (initialDirection.equals("")) {
                initialDirection = "left";
            }
            if (!initialDirection.equals(direction)) {
                directionIsChanged = true;
            }
        }
        // select date on date picker
        Boolean arrowEnabled = arrowToBeClicked.isEnabled();
        List<WebElement> selectedDate = getSelectableElement(selectableDates, this.selectableCellAttribute, strDate);
        if (selectedDate.size() == 1) {
            // select element and reset values
            resetToInitial();
            selectedDate.get(0).click();
        } else {
            if (arrowEnabled) {
                if (!directionIsChanged) {
                    arrowToBeClicked.click();
                    shortMediumSelectDate(strDate);
                } else {
                    // week end date - close and reset the values
                    resetToInitial();
                    clickCloseButton(weekEndMessage, strDate);
                }
            } else {
                // arrow is not enabled and date is not is range allowed by date picker
                resetToInitial();
                clickCloseButton(notInRangeMessage, strDate);
            }
        }
    }


    /**
     * Recursively parsed date picker and select provided date. Working on both directions
     * If date provided is not in selectable range date picker will be closed with warning message.
     * Assertion on selected date to be done on the calling context
     *
     * @param - Date as LocalDate
     * @throws Exception
     */
    public void shortMediumSelectDate(LocalDate enteredDate) throws Exception {
        String pattern, formattedDate;
        DateTimeFormatter dtf;
        WebElement arrowToBeClicked;
        String lastDateOnScreen;
        LocalDate lastDateFromScreen = LocalDate.now();

        if (isFrench()) {
            pattern = "dd/MM/yyyy";
            formattedDate = enteredDate.format(DateTimeFormatter.ofPattern(pattern));
            dtf = DateTimeFormatter.ofPattern(pattern).withLocale(Locale.CANADA_FRENCH);
        } else {
            pattern = "MM/dd/yyyy";
            dtf = DateTimeFormatter.ofPattern(pattern).withLocale(Locale.CANADA);
            formattedDate = enteredDate.format(DateTimeFormatter.ofPattern(pattern));
        }

        List<WebElement> selectableDates = getElementsChainedByAndTime(this.datePickerLocator, this.selectableDateArea, this.secsToTimeOut);
        if (selectableDates.size() > 0) {
            lastDateOnScreen = selectableDates.get(selectableDates.size() - 1).getAttribute(this.selectableCellAttribute);
            lastDateFromScreen = LocalDate.parse(lastDateOnScreen, dtf);
        }


        // setup direction and check if direction is not changed in case that date is not selectable (week end date)
        if (enteredDate.isAfter(lastDateFromScreen)) {
            arrowToBeClicked = getElementChainedByAndTime(this.datePickerLocator, this.rightArrow, this.secsToTimeOut);
            direction = "right";
            if (initialDirection.equals("")) {
                initialDirection = "right";
            }
            if (!initialDirection.equals(direction)) {
                directionIsChanged = true;
            }
        } else {
            arrowToBeClicked = getElementChainedByAndTime(this.datePickerLocator, this.leftArrow, this.secsToTimeOut);
            direction = "left";
            if (initialDirection.equals("")) {
                initialDirection = "left";
            }
            if (!initialDirection.equals(direction)) {
                directionIsChanged = true;
            }
        }
        // select date on date picker
        Boolean arrowEnabled = arrowToBeClicked.isEnabled();
        List<WebElement> selectedDate = getSelectableElement(selectableDates, this.selectableCellAttribute, formattedDate);
        if (selectedDate.size() == 1) {
            // select element and reset values
            resetToInitial();
            selectedDate.get(0).click();
        } else {
            if (arrowEnabled) {
                if (!directionIsChanged) {
                    arrowToBeClicked.click();
                    shortMediumSelectDate(enteredDate);
                } else {
                    // week end date - close and reset the values
                    resetToInitial();
                    clickCloseButton(weekEndMessage, formattedDate);
                }
            } else {
                // arrow is not enabled and date is not is range allowed by date picker
                resetToInitial();
                clickCloseButton(notInRangeMessage, formattedDate);
            }
        }
    }

    /**
     * return last selectable date from Date picker
     *
     * @param direction - left or right
     * @return
     * @throws Exception
     */
    public String lastSelectableDate(String direction) throws Exception {
        WebElement arrowToBeClicked = null;
        List<WebElement> selectableDates = getElementsChainedByAndTime(this.datePickerLocator, this.selectableDateArea, this.secsToTimeOut);
        String selectableOnScreen = "";

        // setup direction
        if (direction.equals("right")) {
            arrowToBeClicked = getElementChainedByAndTime(this.datePickerLocator, this.rightArrow, this.secsToTimeOut);
            selectableOnScreen = selectableDates.get(selectableDates.size() - 1).getAttribute(this.selectableCellAttribute);
        }
        if (direction.equals("left")) {
            arrowToBeClicked = getElementChainedByAndTime(this.datePickerLocator, this.leftArrow, this.secsToTimeOut);
            selectableOnScreen = selectableDates.get(0).getAttribute(this.selectableCellAttribute);
        }
        // select date on date picker
        Boolean arrowEnabled = arrowToBeClicked.isEnabled();
        if (arrowEnabled) {
            arrowToBeClicked.click();
            lastSelectableDate(direction);
        } else {
            clickCloseButton();
            lastDateSelectable = selectableOnScreen;
        }
        return lastDateSelectable;
    }


    /**
     * @param direction - backdated - left , future dated - right
     * @return
     * @throws Exception
     */
    public String lastSelectableMonthYear(String direction) throws Exception {
        WebElement dateToBeClicked = null;
        String selectableOnScreen = "";
        // setup direction
        for (int i = 0; i < 2; i++) {
            List<WebElement> selectableDates = getElementsChainedByAndTime(this.datePickerLocator, this.selectableDateArea, this.secsToTimeOut);
            if (direction.equals("right")) {
                selectableOnScreen += selectableDates.get(selectableDates.size() - 1).getAttribute(this.selectableCellAttribute) + "/";
                dateToBeClicked = selectableDates.get(selectableDates.size() - 1);
            }
            if (direction.equals("left")) {
                selectableOnScreen += selectableDates.get(0).getAttribute(this.selectableCellAttribute) + "/";
                dateToBeClicked = selectableDates.get(0);
            }
            dateToBeClicked.click();
        }
        String lastDate = selectableOnScreen.substring(0, selectableOnScreen.length() - 1);
        lastDate = (lastDate.length() == 6) ? "0" + lastDate : lastDate;
        return lastDate;
    }

    /**
     * @param direction - backdated - left , future dated - right
     * @return
     * @throws Exception
     */
    public String lastSelectableLongTermDate(String direction) throws Exception {
        WebElement dateToBeClicked = null;
        String selectableOnScreen = "";
        selectLastYear(direction, selectableOnScreen);
        //setup direction for statements dates
        for (int i = 0; i < 2; i++) {
            List<WebElement> selectableDates = getElementsChainedByAndTime(this.datePickerLocator, this.selectableDateArea, this.secsToTimeOut);
            if (direction.equals("right")) {
                selectableOnScreen += selectableDates.get(selectableDates.size() - 1).getAttribute(this.selectableCellAttribute) + "/";
                dateToBeClicked = selectableDates.get(selectableDates.size() - 1);
            }
            if (direction.equals("left")) {
                selectableOnScreen += selectableDates.get(0).getAttribute(this.selectableCellAttribute) + "/";
                dateToBeClicked = selectableDates.get(0);
            }
            dateToBeClicked.click();
        }
        lastDateSelectable += "/" + selectableOnScreen;
        return dateAsString(lastDateSelectable.substring(0, lastDateSelectable.length() - 1));
    }


    /**
     * reset values to initial values for next date search it is is the case
     */
    private void resetToInitial() {
        initialDirection = "";
        direction = "";
        directionIsChanged = false;
    }

    /**
     * used for long term date picker to select month / day and after that select provided year recursively.
     * Working on both directions
     * If date provided is not in selectable range date picker will be closed with warning message.
     * Assertion on selected date to be done on the calling context
     *
     * @param date
     * @throws Exception
     */
    public void longTermSelectDate(LocalDate date) throws Exception {
        String year = String.valueOf(date.getYear());
        try {
            // ask for year to be selected
            selectYear(year);
            // ask for monthDay to be selected
            selectDayMonthOrYear(date, "monthDay");
        } catch (Exception e) {
            clickCloseButton();
            throw e;
        }
    }

    /**
     * used for long term date picker to select month / day and after that select provided year recursively.
     * Working on both directions
     * If date provided is not in selectable range date picker will be closed with warning message.
     * Assertion on selected date to be done on the calling context
     *
     * @param - Date as string (MM/DD/YYYY)
     * @throws Exception
     */
    public void longTermSelectDate(String strDate) throws Exception {
        String dateToSelect = strDate;
        try {
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("M/d/yyyy").withLocale(Locale.CANADA);
            if (isFrench()) {
                String[] frenchDate = strDate.split("/");
                dateToSelect = frenchDate[1] + "/" + frenchDate[0] + "/" + frenchDate[2];
                dtf = DateTimeFormatter.ofPattern("d/M/yyyy").withLocale(Locale.CANADA_FRENCH);
            }
            LocalDate enteredDate = LocalDate.parse(dateToSelect, dtf);
            String year = String.valueOf(enteredDate.getYear());
            // ask for year to be selected
            selectYear(year);
            selectDayMonthOrYear(enteredDate, "monthDay");
        } catch (Exception e) {
            clickCloseButton();
            throw e;
        }
    }

    /**
     * used for long term date picker to select month / day
     * If date provided is not in selectable range date picker will be closed with warning message.
     * Assertion on selected date to be done on the calling context
     *
     * @throws Exception
     */
    public void longTermMonthYear(String strDate) throws Exception {
        longTermMonthYear(strDate, true);
    }

    /**
     * used for long term date picker to select month / day
     * If date provided is not in selectable range date picker will be closed with warning message.
     * Assertion on selected date to be done on the calling context
     *
     * @param strDate    Expects "M/d/yyyy" if isFullDate = true or "M/yyyy" when isFullDate = false
     * @param isFullDate
     * @throws Exception
     */
    public void longTermMonthYear(String strDate, boolean isFullDate) throws Exception {
        String[] dateArray = strDate.split("/");

        if (isFullDate && dateArray.length != 3)
            throw new Exception(String.format("%s is not a full date with format \"M/d/yyyy\"", strDate));

        if (!isFullDate && dateArray.length != 2)
            throw new Exception(String.format("%s has not the correct format of month and year which is\"M/yyyy\"", strDate));

        if (!isFullDate) {
            strDate = dateArray[0] + "/" + "01" + "/" + dateArray[1];
        }

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("M/d/yyyy").withLocale(Locale.CANADA);
        if (isFrench()) {
            dateArray = strDate.split("/");
            strDate = dateArray[1] + "/" + dateArray[0] + "/" + dateArray[2];
            dtf = DateTimeFormatter.ofPattern("d/M/yyyy").withLocale(Locale.CANADA_FRENCH);
        }
        LocalDate enteredDate = LocalDate.parse(strDate, dtf);
        selectDayMonthOrYear(enteredDate, "monthYear");
    }


    /**
     * used for long term date picker to select month / day
     * If date provided is not in selectable range date picker will be closed with warning message.
     * Assertion on selected date to be done on the calling context
     *
     * @param enteredDate Expects localDate
     * @param
     * @throws Exception
     */
    public void longTermMonthYear(LocalDate enteredDate) throws Exception {
        // ask for month year to be selected
        selectDayMonthOrYear(enteredDate, "monthYear");
    }


    private void selectLastYear(String direction, String lastSelected) throws Exception {
        WebElement arrowToBeClicked = null;
        WebElement selectedYear = null;
        // setup direction
        if (direction.equalsIgnoreCase("right")) {
            arrowToBeClicked = getElementChainedByAndTime(this.datePickerLocator, this.rightArrow, this.secsToTimeOut);
        }
        if (direction.equalsIgnoreCase("left")) {
            arrowToBeClicked = getElementChainedByAndTime(this.datePickerLocator, this.leftArrow, this.secsToTimeOut);
        }
        // selecting year
        Boolean arrowEnabled = arrowToBeClicked.isEnabled();
        if (arrowEnabled) {
            arrowToBeClicked.click();
            selectLastYear(direction, lastSelected);
        } else {
            List<WebElement> selectableYears = getElementsChainedByAndTime(this.datePickerLocator, this.selectableDateArea, this.secsToTimeOut);

            if (direction.equalsIgnoreCase("right")) {
                lastSelected += selectableYears.get(selectableYears.size() - 1).getAttribute(this.selectableCellAttribute);
                selectedYear = selectableYears.get(selectableYears.size() - 1);
                selectedYear.click();
                lastDateSelectable = lastSelected;

            }
            if (direction.equalsIgnoreCase("left")) {
                lastSelected += selectableYears.get(0).getAttribute(this.selectableCellAttribute);
                selectedYear = selectableYears.get(0);
                selectedYear.click();
                lastDateSelectable = lastSelected;
            }
        }
    }


    /**
     * Recursively parsed date picker and select provided year. Working on both directions
     * If date provided is not in selectable range date picker will be closed with warning message.
     * Assertion on selected date to be done on the calling context
     *
     * @throws Exception
     */
    private void selectYear(String yearTobeSelected) throws Exception {
        WebElement arrowToBeClicked = null;
        List<WebElement> selectableYears = getElementsChainedByAndTime(this.datePickerLocator, this.selectableDateArea, this.secsToTimeOut);
        String lastYearOnScreen = selectableYears.get(selectableYears.size() - 1).getAttribute(this.selectableCellAttribute);
        // setup direction
        if (Integer.parseInt(yearTobeSelected) > Integer.parseInt(lastYearOnScreen)) {
            arrowToBeClicked = getElementChainedByAndTime(this.datePickerLocator, this.rightArrow, this.secsToTimeOut);
        } else {
            arrowToBeClicked = getElementChainedByAndTime(this.datePickerLocator, this.leftArrow, this.secsToTimeOut);
        }
        // selecting year
        Boolean arrowEnabled = arrowToBeClicked.isEnabled();
        List<WebElement> selectedYear = getSelectableElement(selectableYears, this.selectableCellAttribute, yearTobeSelected);
        if (selectedYear.size() == 1) {
            selectedYear.get(0).click();
        } else {
            if (arrowEnabled) {
                arrowToBeClicked.click();
                selectYear(yearTobeSelected);
            } else {
                clickCloseButton(notInRangeMessage, yearTobeSelected);
            }
        }
    }

    /**
     * helper method to select date as Moth/Day/Year used for long term date pickers
     *
     * @param enteredDate
     * @param whatToSelect
     * @throws Exception
     */
    private void selectDayMonthOrYear(LocalDate enteredDate, String whatToSelect) throws Exception {
        List<WebElement> selectableDaysMonthsYears = null;
        List<WebElement> selectedDayMonthYear = null;
        String month = "";
        if (isFrench()) {
            month = enteredDate.getMonth().getDisplayName(TextStyle.FULL_STANDALONE,
                    new Locale("fr", "CA"));
        } else {
            month = enteredDate.getMonth().getDisplayName(TextStyle.FULL_STANDALONE,
                    new Locale("en", "CA"));
        }
        String day = String.valueOf(enteredDate.getDayOfMonth());
        String year = String.valueOf(enteredDate.getYear());
        String sDate = month + "/" + day + "/" + year;
        //select monthDay
        if (whatToSelect.equals("monthDay")) {
            selectableDaysMonthsYears = getElementsChainedByAndTime(this.datePickerLocator, this.selectableDateArea, this.secsToTimeOut);
            //select Month
            selectedDayMonthYear = getSelectableElement(selectableDaysMonthsYears, this.selectableMonthLongCellAttribute, month);
            if (selectedDayMonthYear.size() == 1) {
                selectedDayMonthYear.get(0).click();
            } else {
                clickCloseButton(notInRangeMessage, sDate);
            }
            //select day
            selectableDaysMonthsYears = getElementsChainedByAndTime(this.datePickerLocator, this.selectableDateArea, this.secsToTimeOut);
            selectedDayMonthYear = getSelectableElement(selectableDaysMonthsYears, this.selectableCellAttribute, day);
            if (selectedDayMonthYear.size() == 1) {
                selectedDayMonthYear.get(0).click();
            } else {
                clickCloseButton(notInRangeMessage, sDate);
            }
        }
        if (whatToSelect.equals("monthYear")) {
            //select year
            selectableDaysMonthsYears = getElementsChainedByAndTime(this.datePickerLocator, this.selectableDateArea, this.secsToTimeOut);
            selectedDayMonthYear = getSelectableElement(selectableDaysMonthsYears, this.selectableCellAttribute, year);
            if (selectedDayMonthYear.size() == 1) {
                selectedDayMonthYear.get(0).click();
            } else {
                clickCloseButton(notInRangeMessage, sDate);
            }
            //select month
            selectableDaysMonthsYears = getElementsChainedByAndTime(this.datePickerLocator, this.selectableDateArea, this.secsToTimeOut);
            selectedDayMonthYear = getSelectableElement(selectableDaysMonthsYears, this.selectableMonthLongCellAttribute, month);
            if (selectedDayMonthYear.size() == 1) {
                selectedDayMonthYear.get(0).click();
            } else {
                clickCloseButton(notInRangeMessage, sDate);
            }
        }
    }

    /**
     * helper method - Closing date picker with message
     *
     * @param message - message to be displayed on screen
     * @throws Exception
     */
    private void clickCloseButton(String message, String strDate) throws Exception {
        Logger.logWarning(String.format(message, strDate));
        getElementChainedByAndTime(this.datePickerLocator, this.closeBtn, this.secsToTimeOut).click();
    }

    /**
     * helper method - Closing date picker
     *
     * @throws Exception
     */
    private void clickCloseButton() throws Exception {
        getElementChainedByAndTime(this.datePickerLocator, this.closeBtn, this.secsToTimeOut).click();
    }

    /**
     * helper method to check if element to be selected is present on screen
     *
     * @param selectableElements - list of elements
     * @param attribute          - attribute used in filtering
     * @param valueOfAttribute   - value to be present in attribute
     * @return
     */
    private List<WebElement> getSelectableElement(List<WebElement> selectableElements, String attribute, String valueOfAttribute) {
        List<WebElement> selectedElement = new ArrayList<>();
        selectedElement = selectableElements
                .stream()
                .filter(elem -> elem.getAttribute(attribute).equals(valueOfAttribute))
                .collect(Collectors.toList());
        return selectedElement;
    }

    /**
     * return last Selectable date string with padded 0's = 03/09/2021 or 12/09/2020 for FR
     *
     * @param strDate
     * @return
     */
    private String dateAsString(String strDate) {
        StringBuilder sb = new StringBuilder("");
        String[] sDate = strDate.split("/");
        String day = "";
        String month = "";
        String year = "";

        if (isFrench()) {
            year = sDate[0];
            month = (frMonths.get(sDate[1]).length() == 1) ? "0" + frMonths.get(sDate[1]) : frMonths.get(sDate[1]);
            day = (sDate[2].length() == 1) ? "0" + sDate[2] : sDate[2];
            sb.append(day + "/").append(month + "/").append(year);
        } else {
            year = sDate[0];
            month = (enMonths.get(sDate[1]).length() == 1) ? "0" + enMonths.get(sDate[1]) : enMonths.get(sDate[1]);
            day = (sDate[2].length() == 1) ? "0" + sDate[2] : sDate[2];
            sb.append(month + "/").append(day + "/").append(year);
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return "DatePicker{" +
                "datePickerLocator=" + datePickerLocator +
                '}';
    }
}

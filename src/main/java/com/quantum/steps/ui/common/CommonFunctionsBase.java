package com.quantum.steps.ui.common;

import com.github.javafaker.Faker;
import com.quantum.interfaces.CommonFunctionsInterface;
import com.quantum.locale.LocaleBase;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.BaseTest;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.profileReview.BOS_GetProfileInfo;
import com.quantum.steps.ui.globals.freddy.GlobalsBase;
import com.quantum.steps.ui.globals.freddy.OverlayBanner;
import com.quantum.utils.PerfectoExecutionDownloader;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.validator.routines.BigDecimalValidator;
import org.apache.commons.validator.routines.CurrencyValidator;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.pagefactory.ByAll;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import static com.quantum.locale.LocaleBase.isEnglish;
import static com.quantum.locale.LocaleBase.isFrench;
import static com.quantum.steps.ui.login.biometrics.BiometricsMobile.maybeLaterNotificationText;
import static com.quantum.steps.ui.login.biometrics.BiometricsMobile.yesPleaseText;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;


/**
 * @Author - Created by Roland Castelino on 18th Feb 2018
 */

public abstract class CommonFunctionsBase extends PageObject_Base implements CommonFunctionsInterface {
    // Text commonly used for locators
    public static String numberExtractorFormat = "[^0-9]";
    public static String back = LocaleBase.Commons.back;
    public static String close = LocaleBase.Commons.close;
    public static String done = LocaleBase.Commons.done;
    public static String next = "next";
    public static String continueButtonLabel = LocaleBase.Commons.continueLabel;
    public static String yesLeave = LocaleBase.Commons.yesLeave;
    public static String noStay = LocaleBase.Commons.noStay;
    public static String information = "Information";
    public static String trustDevice = "Trust this device";
    public static String urlBar = "com.android.chrome:id/url_bar";
    public static String menuBar = "com.android.chrome:id/menu_button";
    public static String closeBrowser = "com.android.chrome:id/tab_switcher_button";
    public static String incognitoTab = "New incognito tab";
    public static String closeAllTabs = "Close all tabs";
    public static String loadingSpinnerText = LocaleBase.Commons.loadingSpinnerText;
    public static String messageTextBox = LocaleBase.Commons.messageTextBox;

    public static String allDone = "all done";
    public static String cancel = "cancel";
    public static String homeMenu = LocaleBase.Commons.homeMenu;
    public static String payAndTransferMenu = LocaleBase.Commons.payAndTransferMenu;
    public static String moreMenu = LocaleBase.Commons.moreMenu;

    public static String idInput = "-input-";

    // Common Text and Locators
    public static String htmlSpaces = "&nbsp;";

    public static String typeRadioFld = "radio";
    public static String typeCheckboxFld = "checkbox";

    public static String juneFrShortMonth = "jun";
    public static String julyFrShortMonth = "jul";
    public static String juneFrMonth = "juin";
    public static String julyFrMonth = "juillet";
    public static String julyFrenchMonth = "juill.";

    public static String typeClass = "@class";
    public static String typeID = "@id";
    public static String typeText = "text()";
    public static String typeType = "@type";

    public static String classInput = "input text";
    public static String inputLocator = String.format("//*[contains(%s, '%s')]", typeClass, classInput);
    @Override
    public void verifyElementFocused(By by) throws Exception {
        WebElement el = findElementBy(by);
        Logger.logComment(String.format("Checking Item %s is focused", el.getText()));
        Assert.assertEquals(getDriver().switchTo().activeElement().getText(), el.getText(), String.format("Item %s is not focused, item in focus '%s' ", el.getText(), getDriver().switchTo().activeElement().getText()));
    }

    @Override
    public void verifyErrorBannerWithScrollability(ArrayList arr) throws Exception {
        OverlayBanner ob = new OverlayBanner
                .Builder((By) arr.get(0))
                .withBannerHeader((By) arr.get(1))
                .withBannerContent((By) arr.get(2))
                .withBannerBody((By) arr.get(3))
                .build();
        assertTrue(ob.checkInlineBannerHeader(), "Inline Error Banner Header does not match");
        assertTrue(ob.checkInlineBannerContent(), "Inline Error Banner Content does not match");
        assertTrue(ob.checkErrorInlineBannerBody(), "Inline Error Banner Link does not match");
        ob.clickInlineError();
    }
    @Override
    public void verifyErrorBannerWithScrollability(By byError) throws Exception {
        ArrayList<By> list= new ArrayList<>();
        list.add(GlobalsBase.inlineErrorBannerXpath);
        list.add(GlobalsBase.inlineErrorBannerHeadingXpath);
        list.add(GlobalsBase.inlineErrorBannerContentXpath);
        list.add(byError);
        verifyErrorBannerWithScrollability(list);
    }

    public void assertIfAttributeIsPresentInElementAfterClick(By locator, String attrName, String attrExpectedValue, String assertMessage, int secsToWait) throws Exception {
        WebElement tab = findElementByAndTime(locator, secsToWait);
        tab.click();
        String attrFound = findElementByAndTime(locator, secsToWait).getAttribute(attrName);
        assertEquals(attrExpectedValue, attrFound, assertMessage);
    }

    public void assertIfTextIsPresentInElementAfterClickOnAnotherElement(By elementToCLick, By elementToCheck, String textToCheck, String assertMessage, int secsToWait) throws Exception {
        WebElement tab = findElementByAndTime(elementToCLick, secsToWait);
        tab.click();
        String textPresent = findElementByAndTime(elementToCheck, secsToWait).getText();
        assertTrue(textPresent.contains(textToCheck), assertMessage);
    }

    public void checkAnchoredElementsToParent(By parentLocator, By childElement, int numbersExpected, List<String> childrenText, int secsToTimeOut, String assertMessage) throws Exception {
        List<WebElement> children = getElementsChainedByAndTime(parentLocator, childElement, secsToTimeOut);
        Logger.logComment("Verifying Assert Msg : " + assertMessage);
        List<String> childrenTextOnScreen = new ArrayList<>();
        children.forEach(child -> {
            try {
                childrenTextOnScreen.add(replaceNBSP(child.getText()));
            } catch (Exception e) {
                Logger.logComment("Exception thrown: " + e.getMessage());
            }
        });
        assertEquals(childrenTextOnScreen.size(), numbersExpected, assertMessage);
        assertEquals(childrenTextOnScreen, childrenText, assertMessage);
    }

    public void assertOnlyOneElementIsDisplayed(By firstElement, By secondElement, String elementType) throws Exception {
        Boolean isPresent = getDriver().findElements(new ByAll(firstElement, secondElement)).size() == 1;
        assertTrue(isPresent, String.format("Check if only '%s' is present on screen", elementType));
    }

    @Override
    public String getNumbersOrEmptyValueFromString(String str, int maxLength) throws Exception {
        str = str.replaceAll("[^0-9]", "");

        if (str.length() > maxLength)
            str = str.substring(0, maxLength);

        return str;
    }

    @Override
    public String getDecimalOrEmptyValueFromString(String str, int maxLength) throws Exception {
        str = str.replaceAll("[^0-9.]", "");

        if (!StringUtils.isEmpty(str))
            str = (new BigDecimal(str).setScale(2, RoundingMode.DOWN)).toString();

        if (str.length() > maxLength)
            str = str.substring(0, maxLength);

        return str;
    }

    @Override
    public boolean isAmountFormatMatchWithActualAmount(String formattedAmount, BigDecimal amount) throws Exception {
        Logger.logAction(String.format("Validate the amount based on country and selected language for formattedAmount '%s' and Amount '%s'", formattedAmount, amount));

        BigDecimal amountFromFormat = new BigDecimal(0);

        if (isEnglish())
            formattedAmount = formattedAmount.replaceAll("[^0-9.]", "");
        else if (isFrench())
            formattedAmount = formattedAmount.replaceAll("[^0-9,]", "").replaceAll(",", ".");

        if (!StringUtils.isEmpty(formattedAmount))
            amountFromFormat = new BigDecimal(formattedAmount);

        amountFromFormat = amountFromFormat.setScale(Math.max(2, amountFromFormat.scale()));
        amount = amount.setScale(Math.max(2, amount.scale()));

        if (amountFromFormat != null && amountFromFormat.equals(amount))
            return true;

        return false;
    }

    @Override
    public String getCurrencyFormat(BigDecimal amount) throws Exception {
        Logger.logAction(String.format("Get currency format for %s", amount));

        String formattedCurrency = null;
        amount = amount.setScale(2);

        if (isEnglish())
            formattedCurrency = NumberFormat.getCurrencyInstance(Locale.CANADA).format(amount);
        else if (isFrench())
            formattedCurrency = NumberFormat.getCurrencyInstance(Locale.CANADA_FRENCH).format(amount).replaceAll(" ", " ").replaceAll("CA","").trim();
        return formattedCurrency;
    }

    @Override
    public int getAmountToIntByFormat(String formattedAmount) throws Exception {
        Logger.logAction(String.format("Get the amount based on country and selected language from format."));

        if (isEnglish())
            formattedAmount = formattedAmount.replaceAll("[^0-9.]", "");
        else if (isFrench())
            formattedAmount = formattedAmount.replaceAll("[^0-9,]", "").replaceAll(",", ".");

        if (StringUtils.isEmpty(formattedAmount))
            return 0;
        else
            return new BigDecimal(formattedAmount).intValue();
    }

    /**
     * helper method for currency format conversion
     *
     * @param amount - Decimal format of the amount is expected (4.34)
     * @return
     * @throws ParseException
     */
    @Override
    public String currencyFormatter(BigDecimal amount) throws Exception {
        if (isFrench()) {
            return currencyFormatter(amount, Locale.CANADA_FRENCH).replaceAll("CA","");
        } else {
            return currencyFormatter(amount, Locale.CANADA);
        }
    }

    /**
     * helper method for currency format conversion for Decimal Value
     * Overloaded in case explicit Locale Currency Conversion is needed
     *
     * @param amt    - BigDecimal Value of the Amount
     * @param locale - Locale of the conversion expected
     * @return
     * @throws ParseException
     */
    @Override
    public String currencyFormatter(BigDecimal amt, Locale locale) throws Exception {
        NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(locale);
        return currencyFormatter.format(amt);
    }

    /**
     * helper method for currency format conversion for Decimal Value
     * Overloaded in case explicit Locale Currency Conversion is needed
     *
     * @param amt                - BigDecimal Value of the Amount
     * @param locale             - Locale of the conversion expected
     * @param fixedDecimalDigits - The returned value will always have fixed Length Decimal Digits
     * @return
     */
    @Override
    public String currencyFormatterFixedDecimalDigits(BigDecimal amt, Locale locale, int fixedDecimalDigits) {
        NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(locale);
        //Always fixed length decimal placed expected
        currencyFormatter.setMinimumFractionDigits(fixedDecimalDigits);
        return currencyFormatter.format(amt);
    }

    /**
     * helper method for string<->currency conversion
     *
     * @param amount
     * @param locale
     * @return
     * @throws ParseException
     */
    @Override
    public BigDecimal parseAmount(final String amount, final Locale locale) throws ParseException {

        final NumberFormat format = NumberFormat.getNumberInstance(locale);
        if (format instanceof DecimalFormat) {
            ((DecimalFormat) format).setParseBigDecimal(true);
        }
        return (BigDecimal) format.parse(amount.replaceAll("[^\\d.,]", ""));
    }

    /**
     * helper method for string<->currency conversion
     *
     * @param amount
     * @return
     * @throws ParseException
     */
    @Override
    public BigDecimal parseAmount(final String amount) throws ParseException {
        Locale locale = Locale.CANADA;
        if (isFrench()) {
            locale = Locale.CANADA_FRENCH;
        }
        final NumberFormat format = NumberFormat.getNumberInstance(locale);
        if (format instanceof DecimalFormat) {
            ((DecimalFormat) format).setParseBigDecimal(true);
        }
        return (BigDecimal) format.parse(amount.replaceAll("[^\\d.,]", ""));
    }


    @Override
    public int getNumberOfMonthsWithinRange(String fromDate, String toDate) throws Exception {
        if (fromDate.indexOf('/') < 0)
            throw new Exception("From date format is not correct");
        if (toDate.indexOf('/') < 0)
            throw new Exception("To date format is not correct");

        String[] fromDateArray = fromDate.split("/");
        String[] toDateArray = toDate.split("/");

        int totalNoOfMonths = 0;
        int fromMonth = Integer.parseInt(fromDateArray[0]);
        int fromYear = Integer.parseInt(fromDateArray[1]);
        int toMonth = Integer.parseInt(toDateArray[0]);
        int toYear = Integer.parseInt(toDateArray[1]);

        totalNoOfMonths = ((toYear - fromYear) * 12) + (toMonth - fromMonth) + 1;

        Logger.logComment(String.format("getNumberOfMonthsWithinRange received fromDate='%s' and toDate='%s' and returned %s",
                fromDate, toDate, totalNoOfMonths));

        return totalNoOfMonths;
    }

    @Override
    public String getCurrencyWithoutFormat(BigDecimal amount) throws Exception {
        String strAmount = amount.toString();

        if (isFrench())
            strAmount = amount.toString().replace('.', ',');

        Logger.logComment(String.format("getCurrencyWithoutFormat received amount='%s' and returned %s",
                amount, strAmount));

        return strAmount;
    }

    @Override
    public boolean isAmountFormatValid(String actualAmount) throws Exception {
        Logger.logAction(String.format("Validate the amount format"));
        actualAmount = replaceNBSP(actualAmount);
        String formattedAmount = null;
        BigDecimal amountFromFormat = new BigDecimal(0);
        if (isEnglish()) {
            formattedAmount = actualAmount.replaceAll("[^0-9.]", "");
        } else if (isFrench()) {
            formattedAmount = actualAmount.replaceAll("[^0-9,]", "").replaceAll(",", ".");
        }
        if (!StringUtils.isEmpty(formattedAmount)) {
            amountFromFormat = new BigDecimal(formattedAmount);
        } else {
            return false;
        }
        amountFromFormat = amountFromFormat.setScale(Math.max(2, amountFromFormat.scale()));
        return getCurrencyFormat(amountFromFormat).equals(actualAmount);
    }

    @Override
    public void downloadPerfectoExecution(Boolean deleteOldExecutions) {
        PerfectoExecutionDownloader.getPerfectoExecutionFiles(deleteOldExecutions);
    }

    @Override
    public List<String> getAcctListDropDown(AutomationData.ACCT_DROPDOWN_LIST actListType) {
        return BOS_Base.getAcctList(actListType);
    }


    @Override
    public String formatAccount(AutomationData.ACCT_CATEGORY acctCategory, String account) {
        StringBuilder formattedAccount = new StringBuilder();
        switch (acctCategory) {
            case BANKACCOUNTS, LOANANDMORTGAGES -> {
                if (account.length() == 12) {
                    formattedAccount.append(account.substring(0, 4))
                            .append(" ")
                            .append(account.substring(5, 9))
                            .append("-")
                            .append(account.substring(9, 12));
                } else {
                    formattedAccount.append(account.substring(0, 4))
                            .append(" ")
                            .append(account.substring(4, 8))
                            .append("-")
                            .append(account.substring(8, 11));
                }
            }
            case CREDITCARD -> {
                formattedAccount.append(account.substring(0, 4))
                        .append("-")
                        .append(account.substring(4, 8))
                        .append("-")
                        .append(account.substring(8, 12))
                        .append("-").
                        append(account.substring(12, 16));
            }
            case INVESTMENTS -> {
                //TODO
            }
            default -> {
                formattedAccount = formattedAccount.append("");
            }
        }
        return formattedAccount.toString();
    }

    @Override
    public String getFullDateFormat(Date sDate) throws Exception {
        SimpleDateFormat viewDateFormat = new SimpleDateFormat("MMMM d, yyyy", Locale.ENGLISH);
        if (LocaleWeb.isFrench())
            viewDateFormat = new SimpleDateFormat("d MMMM yyyy", Locale.CANADA_FRENCH);
        return replaceNBSP(viewDateFormat.format(sDate));
    }

    @Override
    public String getAddressFromProfile() throws Exception {
        HashMap response;
        StringBuilder address = new StringBuilder();
        response = BOS_GetProfileInfo.getAddressFromProfileInfo("physicalAddress");
            if (!response.get(AutomationData.ProfileCustomerAddress.streetNumber).equals("")) {
                address.append(response.get(AutomationData.ProfileCustomerAddress.streetNumber))
                        .append(" ");
            }
            if (!response.get(AutomationData.ProfileCustomerAddress.streetName).equals("")) {
                address.append(response.get(AutomationData.ProfileCustomerAddress.streetName))
                        .append(", ");
            }
            if (!response.get(AutomationData.ProfileCustomerAddress.apartmentSuiteType).equals("")) {
                address.append(response.get(AutomationData.ProfileCustomerAddress.apartmentSuiteType))
                        .append(" ");
            }
            if (!response.get(AutomationData.ProfileCustomerAddress.apartmentSuiteNumber).equals("")) {
                address.append(response.get(AutomationData.ProfileCustomerAddress.apartmentSuiteNumber))
                        .append("\n");
            }

        // add common address info
        if (!response.get(AutomationData.ProfileCustomerAddress.city).equals("")) {
            address.append(response.get(AutomationData.ProfileCustomerAddress.city))
                    .append(", ");
        }
        if (!response.get(AutomationData.ProfileCustomerAddress.province).equals("")) {
            address.append(response.get(AutomationData.ProfileCustomerAddress.province))
                    .append(" ");
        }
        if (!response.get(AutomationData.ProfileCustomerAddress.postal).equals("")) {
            address.append(response.get(AutomationData.ProfileCustomerAddress.postal));
        }

        return address.toString();
    }


    //  -------------------- Date methods for short term  to be used with datepicker methods

    @Override
    public String getShortDateFormat(Date sDate) throws Exception {
        return getShortDateFormat(sDate, true);
    }

    @Override
    public String getShortDateFormat(Date sDate, boolean prependZeroToDay) throws Exception {
        Locale lc = Locale.CANADA;
        if (LocaleWeb.isFrench()) {
            lc = Locale.CANADA_FRENCH;
        }
        SimpleDateFormat dayFormat = new SimpleDateFormat("dd", lc);
        if (prependZeroToDay)
            dayFormat = new SimpleDateFormat("dd", lc);
        else
            dayFormat = new SimpleDateFormat("d", lc);

        SimpleDateFormat monthFormat = new SimpleDateFormat("MMMM", lc);
        SimpleDateFormat yearFormat = new SimpleDateFormat("yyyy", lc);
        if (LocaleWeb.isFrench()) {
            String month = "";
            //French Translation juin-->jun
            //French Translation juillet-->jul
            if (monthFormat.format(sDate).contains(julyFrMonth))
                month = julyFrShortMonth;
            else if (monthFormat.format(sDate).contains(juneFrMonth))
                month = juneFrShortMonth;
            else
                month = monthFormat.format(sDate).substring(0, 3);

            return dayFormat.format(sDate) + " " + month + " " + yearFormat.format(sDate);
        } else {
            return monthFormat.format(sDate).substring(0, 3) + " " + dayFormat.format(sDate) + ", " + yearFormat.format(sDate);
        }
    }

    @Override
    public LocalDate getDateFromShortDateString(String dateString) throws Exception {
        String[] datePassedArray = dateString.split(" ");
        ArrayList<String> monthsArray = new ArrayList<>();
        String[] months = new DateFormatSymbols(Locale.CANADA).getMonths();
        String monthPassedDate = datePassedArray[0];
        //Removing the ',' from Day of the Date in English Date
        String dayPassed = datePassedArray[1].replace(",", "").trim();
        String yearPassed = datePassedArray[2].trim();
        if (isFrench()) {
            months = new DateFormatSymbols(Locale.CANADA_FRENCH).getMonths();
            monthPassedDate = datePassedArray[1].trim();
            dayPassed = datePassedArray[0].trim();
        }
        for (String month : months) {
            if (month.trim().length() > 1) {
                //French Translation juin-->jun
                //French Translation juillet-->jul
                if (month.contains(julyFrMonth)) monthsArray.add(julyFrShortMonth);
                else if (month.contains(juneFrMonth)) monthsArray.add(juneFrShortMonth);
                else monthsArray.add(month.substring(0, 3).toLowerCase());
            }
        }
        int month = monthsArray.indexOf(monthPassedDate.toLowerCase()) + 1;
        LocalDate sDate = LocalDate.of(Integer.parseInt(yearPassed), month, Integer.parseInt(dayPassed));
        return sDate;
    }

    @Override
    public LocalDate getDateFromFullDateString(String dateString) throws Exception {
        String[] datePassedArray = dateString.split(" ");
        ArrayList<String> monthsArray = new ArrayList<>();
        String[] months = new DateFormatSymbols(Locale.CANADA).getMonths();
        String monthPassedDate = datePassedArray[0];
        //Removing the ',' from Day of the Date in English Date
        String dayPassed = datePassedArray[1].replace(",", "");
        String yearPassed = datePassedArray[2];
        if (isFrench()) {
            months = new DateFormatSymbols(Locale.CANADA_FRENCH).getMonths();
            monthPassedDate = datePassedArray[1];
            dayPassed = datePassedArray[0];
        }
        for (String month : months) {
            if (month.trim().length() > 1) {
                monthsArray.add(month.toLowerCase());
            }
        }
        int month = monthsArray.indexOf(monthPassedDate.toLowerCase()) + 1;
        LocalDate sDate = LocalDate.of(Integer.parseInt(yearPassed), month, Integer.parseInt(dayPassed));
        return sDate;
    }

    @Override
    public LocalDate getDateFromString(String stringDate) throws Exception {
        DateTimeFormatter dtf;
        Pattern monthMatch;
        if (isFrench()) {
            for (String month : DateFormatSymbols
                    .getInstance(Locale.CANADA_FRENCH).getShortMonths()) {
                monthMatch = Pattern.compile(Pattern.quote(month.substring(0, 3).toLowerCase()));
                if (month.toLowerCase().equals(julyFrenchMonth)) {
                    monthMatch = Pattern.compile(Pattern.quote(julyFrShortMonth));
                }
                if (month.toLowerCase().equals(juneFrMonth)) {
                    monthMatch = Pattern.compile(Pattern.quote(juneFrShortMonth));
                }
                Matcher matcher = monthMatch.matcher(stringDate.toLowerCase());
                if (matcher.find()) {
                    stringDate = matcher.replaceFirst(month);
                    break;
                }
            }
            dtf = new DateTimeFormatterBuilder()
                    .parseCaseInsensitive()
                    .appendPattern("d MMM yyyy")
                    .toFormatter(Locale.CANADA_FRENCH);
        } else {
            for (String month : DateFormatSymbols
                    .getInstance(Locale.CANADA).getShortMonths()) {
                monthMatch = Pattern.compile(Pattern.quote(month.substring(0, 3).toLowerCase()));
                Matcher matcher = monthMatch.matcher(stringDate.toLowerCase());
                if (matcher.find()) {
                    stringDate = matcher.replaceFirst(month);
                    break;
                }
            }
            dtf = new DateTimeFormatterBuilder()
                    .parseCaseInsensitive()
                    .appendPattern("MMM dd, yyyy")
                    .toFormatter(Locale.CANADA);
        }
        LocalDate fromStringToDate = LocalDate.parse(stringDate, dtf);

        return fromStringToDate;
    }

    @Override
    public LocalDate getDateFromAPIString(String strDate) throws Exception {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate fromStringToDate = LocalDate.parse(strDate, dtf);
        return fromStringToDate;
    }

    @Override
    public String getFormattedDateFromLocalDate(LocalDate ldt, DateTimeFormatter dtf) throws Exception {
        String formattedDate = ldt.format(dtf);
        return formattedDate;
    }

    @Override //TODO: Optimize the way we get the list and make it shareable among all other functions
    public String getMonthAndYearFormat(String dateInMMYYYY, boolean needFrenchCustomList) throws Exception {
        if (dateInMMYYYY.indexOf('/') < 0)
            throw new Exception("Date format is not correct");

        String[] datePassedArray = dateInMMYYYY.split("/");
        String[] months = new DateFormatSymbols(Locale.CANADA).getShortMonths();
        String monthPassed = datePassedArray[0];
        String yearPassed = datePassedArray[1];
        String month = "";

        if (isFrench()) {
            if (needFrenchCustomList)
                months = new String[]{
                        "jan",
                        "fév",
                        "mar",
                        "avr",
                        "mai",
                        "jun",
                        "jul",
                        "aoû",
                        "sep",
                        "oct",
                        "nov",
                        "déc",
                };
            else
                months = new String[]{
                        "janv.",
                        "févr.",
                        "mars",
                        "avr.",
                        "mai",
                        "juin",
                        "juil.",
                        "août",
                        "sept.",
                        "oct.",
                        "nov.",
                        "déc.",
                };
        }

        month = months[Integer.parseInt(monthPassed) - 1];

        if (isEnglish()) {
            month = month.replace(".", "");
        }

        return String.format("%s %s", month, yearPassed);
    }

    @Override
    public Date getDate(int day, int month, int year) throws Exception {
        return Date.from(LocalDate.of(year, month, day)
                .atStartOfDay(AutomationData.DefaultTimeZoneId)
                .toInstant());
    }

    @Override
    public Date getDate(LocalDate date) throws Exception {
        return Date.from(date
                .atStartOfDay(AutomationData.DefaultTimeZoneId)
                .toInstant());
    }

    @Override
    public LocalDate getLocalDate(int day, int month, int year) throws Exception {
        return LocalDate.of(year, month, day)
                .atStartOfDay(AutomationData.DefaultTimeZoneId)
                .toLocalDate();
    }

    @Override
    public LocalDate getLocalDate(Date date) throws Exception {
        return date.toInstant()
                .atZone(AutomationData.DefaultTimeZoneId).toLocalDate();
    }

    @Override
    public String getDateString(int day, int month, int year) throws Exception {
        return getDateString(LocalDate.of(year, month, day));
    }

    @Override
    public String getDateString(Date date) throws Exception {
        return getDateString(date.toInstant().atZone(AutomationData.DefaultTimeZoneId).toLocalDate());
    }

    @Override
    public String getDateString(LocalDate date) throws Exception {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("MM/dd/yyyy").withLocale(Locale.CANADA);
        if (LocaleWeb.isFrench()) {
            dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy").withLocale(Locale.CANADA_FRENCH);
        }

        return date.atStartOfDay(AutomationData.DefaultTimeZoneId)
                .toLocalDate()
                .format(dtf);
    }

    // -------------------  finish block for Date methods ^^^ ----------------

    @Override
    public String getMobileNumberFormat(String phoneNumber) throws Exception {
        Assert.assertTrue(phoneNumber.length() == 10, String.format("Phone number Length '%s' not as expected '%s'", phoneNumber.length(), 10));
        String number = phoneNumber.replaceFirst("(\\d{3})(\\d{3})(\\d+)", "($1)$2-$3");
        return number;
    }

    public boolean isTextFromListElements(List<WebElement> listOfElements, String textToBeChecked, boolean indexToBeAdded, int... indexOffset) {
        int myIndexOffset = indexOffset.length > 0 ? indexOffset[0] : 0;
        try {
            for (int i = 0; i < listOfElements.size(); i++)
                if (indexToBeAdded) {
                    verifyInnerText(listOfElements.get(i), textToBeChecked + (i + 1 + myIndexOffset));
                } else {
                    verifyInnerText(listOfElements.get(i), textToBeChecked);
                }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    /**
     * Method will validate the amount format based on provided language and country
     *
     * @throws Exception
     */

    @Override
    public void validateAmountByCountry(String amount) throws Exception {
        Logger.logAction(String.format("Validate the amount based on country and selected language "));
        amount = replaceNBSP(amount).replaceAll("[^0-9$., ]", "");

        if (isEnglish()) {
            BigDecimalValidator validator = CurrencyValidator.getInstance();
            validator.validate(amount, Locale.CANADA);
            Logger.logAction("Passed: Currency validator validated the fetched amount based on Locale 'Canada' and Application language is English ");
        } else if (isFrench()) {
            BigDecimalValidator validator = CurrencyValidator.getInstance();
            validator.validate(amount, Locale.CANADA_FRENCH);
            Logger.logAction("Passed: Currency validator validated the fetched amount based on Locale 'Canada French' and Application language is French");
        }
    }


    @Override
    public void selectCheckboxByXpath(String locator) throws Exception {
        Logger.logAction(String.format("Select Checkbox field with locator %s", locator));
        findElementAndClickCheckboxByLoc(locator);
    }

    @Override
    public void selectRadioButtonByXpath(String locator) throws Exception {
        Logger.logAction(String.format("Select Radio button field with locator %s", locator));
        findElementAndClickRadioButtonByLoc(locator);
    }

    @Override
    public void clickOutsideElement(WebElement webElem, int offsetX, int offsetY) throws Exception {
        Logger.logAction(String.format("Click outside from  %s", webElem.getText()));
        Actions builder = new Actions(getDriver());
        builder
                .moveToElement(webElem, offsetX, offsetY)
                .click()
                .build()
                .perform();
    }

    @Override
    public void refreshBrowser() throws Exception {
        Logger.logAction(String.format("Refresh browser"));
        getDriver().navigate().refresh();
    }

    @Override
    public void pressKey(Keys key) throws Exception {
        Logger.logAction(String.format("Click on key  %s", Keys.chord(key)));
        Actions builder = new Actions(getDriver());
        builder
                .sendKeys(Keys.chord(key))
                .build()
                .perform();
    }

    @Override
    public void verifyTextByContainText(String expectedText) throws Exception {
        Logger.logAction(String.format("Verify Text by contain text '%s'", expectedText));
        WebElement actualText = findElementBy(By.xpath(String.format("//*[contains(text(),\"%s\")]", expectedText)));
        scrollToElement(actualText);
        Assert.assertTrue(actualText.getText().toLowerCase().contains(expectedText.toLowerCase()), String.format(
                "Actual Text '%s' does not contain expected Text '%s'", actualText.getText(), expectedText));
    }

    @Override
    public Map<String, String> checkFocusOnElements(By parentLocator, By childLocator, int sectToWaitForParent) throws Exception {
        HashMap<String, String> itemFocus = new HashMap<>();
        List<WebElement> elements = getElementsChainedByAndTime(parentLocator, childLocator, sectToWaitForParent);
        JavascriptExecutor exec = (JavascriptExecutor) getDriver();
        for (WebElement el : elements) {
            exec.executeScript("arguments[0].focus();", el);
            if (el.equals(getDriver().switchTo().activeElement())) {
                Logger.logAction(String.format("Element : '%s' is focused", el.getText()));
            } else {
                Logger.logAction(String.format("Element : '%s' is not focused", el.getText()));
                itemFocus.put(el.getText(), "is not Focused");
            }
        }
        return itemFocus;
    }

    @Override
    public void insertInnerTextInElement(WebElement el, String textToInsert, Boolean fakeText, int stringLength) throws Exception {
        JavascriptExecutor exec = (JavascriptExecutor) getDriver();
        String innerText = textToInsert;
        Faker myFaker = null;
        if (fakeText) {
            if (LocaleWeb.isFrench()) {
                myFaker = new Faker(new Locale("fr-CA"));
            }
            if (LocaleWeb.isEnglish()) {
                myFaker = new Faker(new Locale("en-CA"));
            }
            innerText = myFaker.lorem().characters(stringLength, stringLength + 3, true);
        }
        exec.executeScript("arguments[0].innerText=arguments[1];", el, innerText);
    }

    @Override
    public void scrollAndClickElement(By by) throws Exception {
        scrollAndClickElement(findElementBy(by));
    }

    @Override
    public void scrollAndClickElement(WebElement element) throws Exception {
        scrollToElement(element);
        element.click();
    }

    @Override
    public void selectMenuAndClickOnOption(By locator, int option, String optionValueToCompare, int secsToTimeout, List<String>... optionList) throws Exception {
        WebElement myDropDown = findElementByAndTime(locator, secsToTimeout);
        selectMenuAndClickOnOptionSelectElement(option, optionValueToCompare, myDropDown, optionList);
    }

    @Override
    public void selectMenuAndClickOnOptionSelectElement(int option, String optionValueToCompare, WebElement myDropDown, List<String>... dropdownList) throws Exception {
        boolean scanList = dropdownList.length > 0 ? true : false;
        Select selectMenu = new Select(myDropDown);
        selectMenu.selectByIndex(option);
        String optionValue = selectMenu.getFirstSelectedOption().getAttribute("innerText");
        if (!scanList) {
            assertEquals(optionValue, optionValueToCompare,
                    String.format("Verify if proper option '%s' was selected", optionValueToCompare));
        } else {
            //select.getOptions().parallelStream().filter(option -> option.getAttribute("textContent").toLowerCase().contains(partialText.toLowerCase()
            assertTrue(Arrays.stream(dropdownList).filter(optionV -> optionV.contains(optionValueToCompare)).count() > 0,
                    String.format("Verify if proper option '%s' was selected from list %s", optionValueToCompare, Arrays.stream(dropdownList).collect(Collectors.toList())));
        }
    }

    @Override
    public void selectValidateMenuAndClickOnOptionText(By locator, String option, int secsToTimeout) throws Exception {
        WebElement myDropDown = findElementByAndTime(locator, secsToTimeout);
        selectValidateMenuAndClickOnOptionTextSelectElement(option, myDropDown);
    }

    @Override
    public void selectValidateMenuAndClickOnOptionTextSelectElement(String option, WebElement myDropDown) throws Exception {
        Select selectMenu = new Select(myDropDown);
        selectMenu.selectByValue(option);
        assertEquals(option, selectMenu.getFirstSelectedOption().getAttribute("innerText"),
                String.format("Verify if proper option '%s' was selected", option));
    }

    @Override
    public void selectValidateMenuAndClickOnOptionVisibleTextSelectElement(String option, WebElement myDropDown) throws Exception {
        Select selectMenu = new Select(myDropDown);
        selectMenu.selectByVisibleText(option);
        assertEquals(option, selectMenu.getFirstSelectedOption().getAttribute("innerText"),
                String.format("Verify if proper option '%s' was selected", option));
    }

    @Override
    public boolean checkElementPresentOrNotAfter(By elementLocator) throws Exception {
        try {
            List<WebElement> elementToVerify = findElementsBy(elementLocator);
            if (elementToVerify.size() > 0 && elementToVerify.get(0).isDisplayed()) {
                Logger.logAction(String.format("Element with By '%s' to found", elementLocator));
                return true;
            } else {
                Logger.logAction(String.format("Element with By '%s' to not found", elementLocator));
                return false;
            }
        } catch (Exception ex) {
            Logger.logStep("Element throwing an exception " + ex.getMessage());
        }
        return false;
    }

    @Override
    public ArrayList<String> getTimeValuesExpBasedOnCurrentDateFlag(boolean useCurrentDateAndTime) throws Exception {
        /*
         * Time Zone needs to set to America/NewYork as the EST timezone for Java return UTC-4 till the UTC daylight saving time change
         */
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar currentCalendar = Calendar.getInstance();
        if (BaseTest.isLocal()) {
            currentCalendar = Calendar.getInstance();
        }
        LocalDateTime dateTimeForCalculation = LocalDateTime.ofInstant(currentCalendar.toInstant(), currentCalendar.getTimeZone().toZoneId());
        ArrayList<String> returnedList = new ArrayList<String>();
        if (!useCurrentDateAndTime) {
            dateTimeForCalculation = LocalDateTime.of(currentCalendar.toInstant().atZone(currentCalendar.getTimeZone().toZoneId()).toLocalDate().minusDays(1), LocalTime.of(23, 00, 00));
        }
        int currentDate = dateTimeForCalculation.getDayOfMonth();
        int newDate = dateTimeForCalculation.getDayOfMonth();
        while (newDate == currentDate) {
            if (isFrench()) {
                returnedList.add(dateTimeForCalculation.format(DateTimeFormatter.ofPattern("H", Locale.CANADA_FRENCH)) + " h 00");
            } else {
                returnedList.add(dateTimeForCalculation.format(DateTimeFormatter.ofPattern("h:00 a", Locale.ENGLISH)));
            }
            dateTimeForCalculation = dateTimeForCalculation.minusHours(1);
            newDate = dateTimeForCalculation.getDayOfMonth();
        }
        return returnedList;
    }

    @Override
    public void verifyNonFormattedTxt(WebElement el, String expected) throws Exception {
        String actualTxt = el.getAttribute("innerText").trim();
        String expectedTxt = expected.trim();
        Logger.logComment(String.format("Verifying on %s txt", expectedTxt));
        String nonFormattedTxt = actualTxt.replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", "");
        String nonFormattedExpTxt = expectedTxt.trim().replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", "");
        Assert.assertEquals(nonFormattedTxt, nonFormattedExpTxt, String.format(
                "Expected Txt '%s' does not match the  actual Txt '%s'", expectedTxt, actualTxt));
    }

    @Override
    public void verifyNonFormattedTxt(String actual, String expected) throws Exception {
        String actualTxt = actual.trim();
        String expectedTxt = expected.trim();
        Logger.logComment(String.format("Verifying '%s' txt on actual '%s'",expectedTxt, actual));
        String actualNonFormattedTxt = actualTxt.replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", "").replaceAll(".","");
        String expectedNonFormattedTxt = expectedTxt.trim().replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", "").replaceAll(".","");
        Assert.assertTrue(actualNonFormattedTxt.contains(expectedNonFormattedTxt), String.format(
                "Expected Txt '%s' not seen in actual Txt '%s'", expectedTxt, actualTxt));
    }


    @Override
    public String getLocalDateNow() throws Exception {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("MMMM d, yyyy").withLocale(Locale.CANADA);
        String ldt = java.time.LocalDateTime.now().format(dtf);
        if (isFrench()) {
            dtf = DateTimeFormatter.ofPattern("d MMMM yyyy").withLocale(Locale.CANADA_FRENCH);
            ldt = java.time.LocalDateTime.now().format(dtf);
            return ldt;
        }
        return ldt;
    }

    @Override
    public List<String> getDropDownValues(By dropDown, int secsToTimeout) throws Exception {
        WebElement myDropDown = findElementByAndTime(dropDown, secsToTimeout);
        return getDropDownValuesFromWebElement(myDropDown);
    }

    @Override
    public List<String> getDropDownValuesFromWebElement(WebElement myDropDown) throws Exception {
        Select selectMenu = new Select(myDropDown);
        List<WebElement> options = selectMenu.getOptions();
        List<String> optionsValues = new ArrayList<>();
        options.forEach(option -> {
            try {
                optionsValues.add(replaceNBSP(option.getText()));
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        return optionsValues;
    }

    @Override
    public String getSelectedDropDownValue(By dropDown, int secsToTimeout) throws Exception {
        WebElement myDropDown = findElementByAndTime(dropDown, secsToTimeout);
        return getSelectedDropDownValueFromWebElement(myDropDown);
    }

    @Override
    public String getSelectedDropDownValueFromWebElement(WebElement myDropDown) throws Exception {
        Select selectMenu = new Select(myDropDown);
        WebElement option = selectMenu.getFirstSelectedOption();
        String defaultItem = option.getText();
        return defaultItem;
    }

    @Override
    public void clickOnElementANumberOfTimes(By parentElement, By element, int numberOfTimes) throws Exception {
        for (int i = 0; i < numberOfTimes; i++) {
            List<WebElement> elementsToClick = getElementsChainedByAndTime(parentElement, element, AutomationData.WAIT_TIME_1S);
            elementsToClick.get(0).click();
        }
    }

    @Override
    public void clickMaybeLater() throws Exception {
        if (isElementExistsOnScreenBy(maybeLaterNotificationText, AutomationData.WAIT_TIME_20S)){
            findElementBy(maybeLaterNotificationText).click();
        } else {
            Logger.logComment("Not a first time login");
            return;
        }
    }
    @Override
    public void clickYesPleaseButton() throws Exception {
        if (isElementExistsOnScreenBy(yesPleaseText, AutomationData.WAIT_TIME_10S)){
            findElementBy(yesPleaseText).click();
        } else{
            Logger.logComment("Not a first time login");
            return;
        }
    }

    @Override
    public  Date getZeroTime( final Date date )
    {
        return getTime( date, 0, 0, 0, 0 );
    }

    @Override
    public  Date getTime( final Date date, final int hourOfDay, final int minute, final int second, final int ms ) {
        final GregorianCalendar gc = new GregorianCalendar();
        gc.setTime(date);
        gc.set(Calendar.HOUR_OF_DAY, hourOfDay);
        gc.set(Calendar.MINUTE, minute);
        gc.set(Calendar.SECOND, second);
        gc.set(Calendar.MILLISECOND, ms);
        return gc.getTime();
    }

    @Override
    public  Date getLastDateOfYear(int year) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.YEAR, year);
        calendar.set(Calendar.DAY_OF_YEAR, calendar.getActualMaximum(Calendar.DAY_OF_YEAR));

        calendar.set(Calendar.HOUR_OF_DAY, calendar.getActualMaximum(Calendar.HOUR_OF_DAY));
        calendar.set(Calendar.MINUTE, calendar.getActualMaximum(Calendar.MINUTE));
        calendar.set(Calendar.SECOND, calendar.getActualMaximum(Calendar.SECOND));
        calendar.set(Calendar.MILLISECOND, calendar.getActualMaximum(Calendar.MILLISECOND));

        return calendar.getTime();
    }

    @Override
    public  Date getFirstDateOfYear(int year) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.YEAR, year);
        calendar.set(Calendar.DAY_OF_YEAR, calendar.getActualMinimum(Calendar.DAY_OF_YEAR));

        calendar.set(Calendar.HOUR_OF_DAY, calendar.getActualMinimum(Calendar.HOUR_OF_DAY));
        calendar.set(Calendar.MINUTE, calendar.getActualMinimum(Calendar.MINUTE));
        calendar.set(Calendar.SECOND, calendar.getActualMinimum(Calendar.SECOND));
        calendar.set(Calendar.MILLISECOND, calendar.getActualMinimum(Calendar.MILLISECOND));

        return calendar.getTime();
    }

    public void verifyTextByLocatorAndExpectedText(By expectedLoc, String expectedText) throws Exception {
        Logger.logAction(String.format("Verify Text by contain text '%s' link", expectedText));
        scrollToElement(expectedLoc);
        WebElement actualText = findDisplayedElementFromElementsByAndTime(expectedLoc, AutomationData.WAIT_TIME_10S);
        Assert.assertTrue(replaceNBSP(actualText.getText().toLowerCase().replaceAll("\n", "").replaceAll(" ", "")).contains(expectedText.toLowerCase().replaceAll(" ", "")), String.format("Actual Text '%s' does not contain expected Text '%s'", actualText.getText(), expectedText));
    }
}
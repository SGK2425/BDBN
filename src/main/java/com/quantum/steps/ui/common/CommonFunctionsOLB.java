package com.quantum.steps.ui.common;

import com.quantum.steps.ui.globals.freddy.Table;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;


public class CommonFunctionsOLB extends CommonFunctionsBase {

    public static String backButtonLocator = "//*[@id='ptBottomMenu']/a";

    @Override
    public void selectBack() throws Exception {
        findElementAndClickByXpath(backButtonLocator);
    }

    @Override
    public void selectClose() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void openSettingsTurnOnPasscode() throws Exception{
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void openSettingsTurnOffPasscode() throws Exception{
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void disableBmoAppFaceID() throws Exception {
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void clickExitWebPage() throws Exception {
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void clickYesLeave() throws Exception {
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void selectDone() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void validateAmountByCountry(String amount) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void selectContinue() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void selectContinueButton() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void selectYes() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void selectYesDelete() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void selectNo() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void selectCancel() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void scrollAndClickButtonByLabel(String buttonLabel) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void selectAndEnterMessage(String message) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void waitForLoadingIndicatorToDisappear() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void waitForLoadingIndicatorToDisappear(int timeInSeconds) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void selectTabBarMoreMenu() throws Exception {
        throw new Exception("selectTabBarMoreMenu() Method NOT required by OLB");
    }

    @Override
    public void selectTabBarPayAndTransfer() throws Exception {
        throw new Exception("selectTabBarPayAndTransfer() Method NOT required by OLB");
    }

    @Override
    public void selectTabBarHome() throws Exception {
        throw new Exception("selectTabBarHome() Method NOT required by OLB");
    }

    @Override
    public void selectCheckboxByXpath(String locator) throws Exception {
        throw new Exception("selectTabBarHome() Method NOT required by OLB");
    }

    @Override
    public void selectRadioButtonByXpath(String locator) throws Exception {
        throw new Exception("selectTabBarHome() Method NOT required by OLB");
    }

    @Override
    public void clickOutsideElement(WebElement webElem, int offsetX, int offsetY) throws Exception {
        throw new Exception("clickOutsideElement() Method NOT required by OLB");
    }

    @Override
    public void refreshBrowser() throws Exception {
        throw new Exception("refreshBrowser() Method NOT required by OLB");
    }

    @Override
    public void pressKey(Keys key) throws Exception {
        throw new Exception("pressKey() Method NOT required by OLB");

    }

    @Override
    public void verifyTextByContainText(String expectedText) throws Exception {
        throw new Exception("verifyTextByContainText() Method NOT required by OLB");
    }

    @Override
    public Map<String, String> checkFocusOnElements(By parentLocator, By childLocator, int sectToWaitForParent) throws Exception {
        throw new Exception("checkFocusOnElements() Method NOT required by OLB");
    }

    @Override
    public void insertInnerTextInElement(WebElement el, String textToInsert, Boolean fakeText, int stringLength) throws Exception {
        throw new Exception("insertInnerTextInElement() Method NOT required by OLB");
    }

    @Override
    public void scrollAndClickElement(By by) throws Exception {
        throw new Exception("scrollAndClickElement() Method NOT required by OLB");
    }

    @Override
    public void scrollAndClickElement(WebElement element) throws Exception {
        throw new Exception("scrollAndClickElement() Method NOT required by OLB");
    }

    @Override
    public void selectMenuAndClickOnOption(By locator, int option, String optionValueToCompare, int secsToTimeout, List<String>... optionList) throws Exception {
        throw new Exception("selectMenuAndClickOnOption() Method NOT required by OLB");
    }

    @Override
    public boolean checkElementPresentOrNotAfter(By elementLocator) throws Exception {
        throw new Exception("checkElementPresentOrNotAfter() Method NOT implemented by OLB");
    }

    @Override
    public ArrayList<String> getTimeValuesExpBasedOnCurrentDateFlag(boolean useCurrentDateAndTime) throws Exception {
        throw new Exception("timeDropDownMenuList() Method NOT implemented by OLB");
    }

    @Override
    public void selectValidateMenuAndClickOnOptionText(By locator, String option, int secsToTimeout) throws Exception {
        throw new Exception("selectValidateMenuAndClickOnOptionText() Method NOT implemented by OLB");
    }

    @Override
    public void columnSorting(By table, By tablePaginationBy, String columnLabel, Table.WhatDataType dataType, Table.WhatTypeSort sortingType) throws Exception {
        throw new Exception("columnSorting() Method NOT implemented by OLB");
    }

    @Override
    public void columnRGMSortAmount(By table, By tablePaginationBy, String columnLabel, Table.WhatDataType dataType, Table.WhatTypeSort sortingType) throws Exception {
        throw new Exception("timeDropDownMenuList() Method NOT implemented by OLB");
    }

    @Override
    public void transactionAmountColumnSorting(By table, By tablePaginationBy, String columnLabel, Table.WhatTypeSort sortingType) throws Exception {
        throw new Exception("transactionAmountColumnSorting() Method NOT implemented by OLB");
    }

    @Override
    public void firstValueColumnSorting(By table, By tablePaginationBy, String columnLabel, Table.WhatDataType dataType, Table.WhatTypeSort sortingType) throws Exception {
        throw new Exception("firstValueColumnSorting() Method NOT implemented by OLB");
    }

    @Override
    public void firstValueNoNickNameColumnSorting(By table, By tablePaginationBy, String columnLabel, Table.WhatDataType dataType, Table.WhatTypeSort sortingType) throws Exception {
        throw new Exception("firstValueNoNickNameColumnSorting() Method NOT implemented by OLB");
    }

    @Override
    public void verifyNonFormattedTxt(WebElement el, String expected) throws Exception {
        throw new Exception("verifyNonFormattedTxt() Method NOT implemented by OLB");
    }

    @Override
    public void verifyNonFormattedTxt(String actual, String expected) throws Exception {
        throw new Exception("verifyNonFormattedTxt() Method NOT implemented by OLB");
    }

    @Override
    public String getLocalDateNow() throws Exception {
        throw new Exception("getLocalDateNow() Method NOT implemented by OLB");
    }

    @Override
    public List<String> getDropDownValues(By dropDown, int sectToTimeOut) throws Exception {
        throw new Exception("getDropDownValues() Method NOT implemented");
    }

    @Override
    public String getSelectedDropDownValue(By dropDown, int secsToTimeout) throws Exception {
        throw new Exception("getSelectedDropDownValue() Method NOT implemented");
    }

    @Override
    public boolean isTextFromListElements(List<WebElement> listOfElements, String textToBeChecked, boolean indexToBeAdded, int ... indexOffset){
        return false;
    }

    @Override
    public void clickOnElementANumberOfTimes(By parentElement, By element, int numberOfTimes) throws Exception{
        throw new Exception("clickOnElementANumberOfTimes() Method NOT implemented");
    }

    @Override
    public List<String> getDropDownValuesFromWebElement(WebElement myDropDown) throws Exception{
        throw new Exception("getDropDownValuesFromWebElement() Method NOT implemented");
    }

    @Override
    public String getSelectedDropDownValueFromWebElement(WebElement myDropDown) throws Exception {
        throw new Exception("getSelectedDropDownValueFromWebElement() Method NOT implemented");
    }
    @Override
    public void selectMenuAndClickOnOptionSelectElement(int option, String optionValueToCompare, WebElement myDropDown, List<String>... dropdownList) throws Exception {
        throw new Exception("selectMenuAndClickOnOptionSelectElement() Method NOT implemented");
    }

    @Override
    public void selectValidateMenuAndClickOnOptionTextSelectElement(String option, WebElement myDropDown) throws Exception{
        throw new Exception("selectValidateMenuAndClickOnOptionTextSelectElement() Method NOT implemented");
    }

    @Override
    public void verifyPageTitle(String expectedPageTitle) throws Exception{
        throw new Exception("verifyPageTitle() Method NOT implemented");
    }

    @Override
    public void checkPrintElementOnScreen(By printLocatorBy) throws Exception {
        throw new Exception("checkPrintElementOnScreen Method NOT implemented");
    }

    @Override
    public void checkImageElementOnScreen(By imageLocatorBy) throws Exception {
        throw new Exception("checkImageElementOnScreen Method NOT implemented");
    }

    @Override
    public void enterValueInNumericTypeInputBox(By inputBoxBy, String inputStr) throws Exception {
        throw new Exception("enterValueInNumericTypeInputBox Method NOT implemented");
    }

    @Override
    public void clickNoButtonOnPopup() throws Exception {
        throw new Exception("not yet implemented for OLB!!!");
    }

    @Override
    public void clickYesButtonOnPopup() throws Exception {
        throw new Exception("not yet implemented for OLB!!!");
    }
}

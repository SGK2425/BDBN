package com.quantum.steps.ui.common;

import com.quantum.locale.LocaleBase;
import com.quantum.locale.LocaleMobile;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.ui.globals.freddy.Table;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CommonFunctionsMWeb extends CommonFunctionsBase {

    public static String classLine1 = "line1";
    public static String classLine2 = "line2";
    public static String classText1 = "text1";
    public static String classTopDetails = "top-details";
    public static String classTitle = "title";
    public static String classLabel = "label";
    public static String classValue = "value";
    public static String classAmount = "amount";
    public static String classLink = "link";
    public static String classInfo = "info";
    public static String classHeaderTitle = "headerTitle";
    public static String classSecondaryTitle = "secondaryTitle";
    public static String classStencils = "stencils";
    public static String classRadioLabel = "box-radio-label";
    public static String classIconError = "icon-error";

    public static String idInput = "-input-";

    public static String typeRadio = "radio";

    public static String tagRadioButton = "boolean-radio-button-group";
    public static String tagLoading = "busy-indicator";

    private static String loadingTextLocator = String.format("//*[contains(text(),'%s')]", loadingSpinnerText);
    private static String loadingAriaLabelLocator = String.format("//*[contains(@aria-label,'%s')]", loadingSpinnerText);
    public static String loadingStencilsLocator = String.format("//*[contains(@class,'%s')]", classStencils);
    public static String addIconLocator = "//*[contains(@class, 'icon-add')]";
    public static String backButtonLocator = "//*[contains(@class, 'icon-back')]";
    public static String closeButtonLocator = "//*[contains(@class, 'icon-close')]";
    public static String titleLocator = String.format("//*[contains(@class, '%s')]", classTitle);
    public static String messageLocator = String.format("//*[contains(text(), '%s')]", LocaleMobile.SendMoney.messageBoxFilledForm);
    public static String messageInputLocator = String.format("//*[contains(text(), '%s')]", LocaleMobile.SendMoney.enterMessage);
    public static String messageInputLocator1 = String.format("//*[contains(text(), '%s')]", LocaleMobile.FulFillMoney.includeMessage);
    public static String inputLocator = String.format("//*[contains(@id, '%s')]", idInput);
    public static String doneButtonLocator = String.format("//*[contains(text(), '%s')]", LocaleBase.Commons.done);
    public static String allDoneButtonLocator = String.format("//*[contains(text(), '%s')]/..", LocaleBase.Commons.allDoneBtn);
    public static String continueButtonLocator = String.format("//*[contains(text(), '%s')]/parent::*", LocaleBase.Commons.continueButtonLabel);
    public static String continueButtonLocator1 = String.format("//*[contains(text(), '%s')]/parent::*", LocaleBase.Commons.continueButtonCaps);
    public static String yesExitLocator = String.format("//*[contains(text(), '%s')]", LocaleBase.Commons.yesExitCaps);
    public static String yesLeaveLocator = String.format("//*[contains(text(), '%s')]", LocaleBase.Commons.yesLeaveCaps);
    public static String yesDeleteLocator = String.format("//*[contains(text(), '%s')]", LocaleBase.Commons.yesDeleteCaps);
    public static String noStayLocator = String.format("//*[contains(text(), '%s')]", LocaleBase.Commons.noStayCaps);
    public static String radioButtonLocator = String.format("//*[contains(@class, '%s')]", classRadioLabel);
    public static String cancelButtonTextLocator = "//*[contains(text(), 'Cancel')]/..";
    public static String tabBarLocator = "//*[contains(@class, 'tabBarContainer')]";
    public static String tabHomeLocator = "//*[contains(@icon, 'icon-home_menu')]";
    public static String tabPayTransferLocator = "//*[contains(@icon, 'icon-money')]";
    public static String tabMoreLocator = "//*[contains(@icon, 'icon-more_menu')]";
    public static String tabBarClassLocator = "//*[contains(@class, 'tabBarButton')]";
    public static String inlineErrorLocator = String.format("//*[contains(@class, '%s')]/following-sibling::*", classIconError);

    @Override
    public void selectBack() throws Exception {
        clickElementByXPath(backButtonLocator);
    }

    @Override
    public void selectClose() throws Exception {
        clickElementByXPath(closeButtonLocator);
    }

    @Override
    public void selectDone() throws Exception {
        clickElementByXPath(doneButtonLocator);
    }

    @Override
    public void selectContinue() throws Exception {
        try {
            clickElementByXPath(continueButtonLocator, AutomationData.WAIT_TIME_3S);
        } catch (Exception ex) {
            clickElementByXPath(continueButtonLocator1, AutomationData.WAIT_TIME_3S);
        }
    }

    @Override
    public void selectContinueButton() throws Exception {
        selectContinue();
    }

    @Override
    public void selectYes() throws Exception {
        try {
            Logger.logComment("Clicking 'Yes Exit'");
            clickElementByXPath(yesExitLocator, AutomationData.WAIT_TIME_1S);
        } catch (Exception ex) {
            Logger.logComment("'Yes Exit' not found, so trying 'Yes Leave'");
            clickElementByXPath(yesLeaveLocator);
        }
    }

    @Override
    public void selectYesDelete() throws Exception {
        clickElementByXPath(yesDeleteLocator);
    }

    @Override
    public void selectNo() throws Exception {
        clickElementByXPath(noStayLocator);
    }

    @Override
    public void selectCancel() throws Exception {
        clickElementByXPath(cancelButtonTextLocator);
    }

    @Override
    public void scrollAndClickButtonByLabel(String buttonLabel) throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
    }

    @Override
    public void validateAmountByCountry(String amount) throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
    }

    @Override
    public void selectAndEnterMessage(String message) throws Exception {
        Logger.logAction(String.format("Select Message field and enter message - %s", message));
        WebElement messageElement = findElementByXpath(messageLocator, AutomationData.WAIT_TIME_5_MS);
        messageElement.click();
        try {
            waitForElementToLoadByLocator(messageInputLocator, AutomationData.WAIT_TIME_5_MS);
        } catch (Exception ex) {
            waitForElementToLoadByLocator(messageInputLocator1, AutomationData.WAIT_TIME_5_MS);
        }
        messageElement = findElementByXpath(inputLocator, AutomationData.WAIT_TIME_5_MS);
        messageElement.sendKeys(message);
        selectDone();
    }

    /**
     * Wait for the spinning loading indicator to disappear
     *
     * @throws Exception
     */
    @Override
    public void waitForLoadingIndicatorToDisappear() throws Exception {
        waitForLoadingIndicatorToDisappear(AutomationData.WAIT_TIME_60S);
    }

    /**
     * Wait for spinning loading indicator to disappear and specify time in milliseconds
     *
     * @param timeInSeconds wait time in seconds
     * @throws Exception
     */
    @Override
    public void waitForLoadingIndicatorToDisappear(int timeInSeconds) throws Exception {
        try {
            Logger.logAction(String.format("Wait for Loading Indicator to Disappear in %s seconds", timeInSeconds));
            waitForElementToDisappearBy(By.tagName(tagLoading), timeInSeconds);
            waitForElementToDisappearByLocator(loadingAriaLabelLocator, timeInSeconds);
            waitForElementToDisappearByLocator(loadingStencilsLocator, timeInSeconds);
        } catch (Exception ex) {
            Logger.logWarning(String.format("Loading Indicator did NOT Disappear in %s seconds. " +
                    "\nWe shall continue execution though since sometimes the DOM does not update properly", timeInSeconds));
        }
    }

    @Override
    public void selectTabBarMoreMenu() throws Exception {
        List<WebElement> tabBar = findElementsBy(By.xpath(tabBarClassLocator));
        tabBar.get(2).click();
        common.waitForLoadingIndicatorToDisappear();
    }

    @Override
    public void selectTabBarPayAndTransfer() throws Exception {
        List<WebElement> tabBar = findElementsBy(By.xpath(tabBarClassLocator));
        tabBar.get(1).click();
        common.waitForLoadingIndicatorToDisappear();
    }

    @Override
    public void selectTabBarHome() throws Exception {
        List<WebElement> tabBar = findElementsBy(By.xpath(tabBarClassLocator));
        tabBar.get(0).click();
        common.waitForLoadingIndicatorToDisappear();
    }

    @Override
    public void selectCheckboxByXpath(String locator) throws Exception {
        throw new Exception("selectTabBarHome() Method NOT required by MWeb");
    }

    @Override
    public void selectRadioButtonByXpath(String locator) throws Exception {
        throw new Exception("selectTabBarHome() Method NOT required by MWeb");
    }

    @Override
    public void clickOutsideElement(WebElement webElem, int offsetX, int offsetY) throws Exception {
        throw new Exception("clickOutsideElement() Method NOT required by MWeb");
    }

    @Override
    public void refreshBrowser() throws Exception {
        throw new Exception("refreshBrowser() Method NOT required by MWeb");
    }

    @Override
    public void pressKey(Keys key) throws Exception {
        throw new Exception("pressKey() Method NOT required by MWeb");

    }

    @Override
    public void verifyTextByContainText(String expectedText) throws Exception {
        throw new Exception("verifyTextByContainText() Method NOT required by MWeb");
    }

    @Override
    public Map<String, String> checkFocusOnElements(By parentLocator, By childLocator, int sectToWaitForParent) throws Exception {
        throw new Exception("checkFocusOnElements() Method NOT required by MWeb");
    }

    @Override
    public void insertInnerTextInElement(WebElement el, String textToInsert, Boolean fakeText, int stringLength) throws Exception {
        throw new Exception("insertInnerTextInElement() Method NOT required by MWeb");
    }

    @Override
    public void scrollAndClickElement(By by) throws Exception {
        throw new Exception("scrollAndClickElement() Method NOT required by MWeb");
    }

    @Override
    public void scrollAndClickElement(WebElement element) throws Exception {
        throw new Exception("scrollAndClickElement() Method NOT required by MWeb");
    }

    @Override
    public void selectMenuAndClickOnOption(By locator, int option, String optionValueToCompare, int secsToTimeout, List<String>... optionList) throws Exception {
        throw new Exception("selectMenuAndClickOnOption() Method NOT required by MWeb");
    }

    @Override
    public boolean checkElementPresentOrNotAfter(By elementLocator) throws Exception {
        throw new Exception("checkElementPresentOrNotAfter() Method NOT implemented by MWeb");
    }

    @Override
    public ArrayList<String> getTimeValuesExpBasedOnCurrentDateFlag(boolean useCurrentDateAndTime) throws Exception {
        throw new Exception("timeDropDownMenuList() Method NOT implemented by MWeb");
    }

    @Override
    public void selectValidateMenuAndClickOnOptionText(By locator, String option, int secsToTimeout) throws Exception {
        throw new Exception("selectValidateMenuAndClickOnOptionText() Method NOT implemented by MWeb");
    }

    @Override
    public void columnSorting(By table, By tablePaginationBy, String columnLabel, Table.WhatDataType dataType, Table.WhatTypeSort sortingType) throws Exception {
        throw new Exception("columnSorting() Method NOT implemented by MWeb");
    }

    @Override
    public void columnRGMSortAmount(By table, By tablePaginationBy, String columnLabel, Table.WhatDataType dataType, Table.WhatTypeSort sortingType) throws Exception {
        throw new Exception("columnSorting() Method NOT implemented by MWeb");
    }

    @Override
    public void transactionAmountColumnSorting(By table, By tablePaginationBy, String columnLabel, Table.WhatTypeSort sortingType) throws Exception {
        throw new Exception("transactionAmountColumnSorting() Method NOT implemented by MWeb");
    }

    @Override
    public void firstValueColumnSorting(By table, By tablePaginationBy, String columnLabel, Table.WhatDataType dataType, Table.WhatTypeSort sortingType) throws Exception {
        throw new Exception("firstValueColumnSorting() Method NOT implemented by MWeb");
    }

    @Override
    public void firstValueNoNickNameColumnSorting(By table, By tablePaginationBy, String columnLabel, Table.WhatDataType dataType, Table.WhatTypeSort sortingType) throws Exception {
        throw new Exception("firstValueNoNickNameColumnSorting() Method NOT implemented by MWeb");
    }

    @Override
    public void verifyNonFormattedTxt(WebElement el, String expected) throws Exception {
        throw new Exception("verifyNonFormattedTxt() Method NOT implemented by MWeb");
    }

    @Override
    public void verifyNonFormattedTxt(String actual, String expected) throws Exception {
        throw new Exception("verifyNonFormattedTxt() Method NOT implemented by MWeb");
    }

    @Override
    public String getLocalDateNow() throws Exception {
        throw new Exception("getLocalDateNow() Method NOT implemented by MWeb");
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
        throw new Exception("Not yet implemented for MWeb!!!");
    }

    @Override
    public void clickYesButtonOnPopup() throws Exception {
        throw new Exception("Not yet implemented for MWeb!!!");
    }

    @Override
    public void openSettingsTurnOnPasscode() throws Exception{
        throw new Exception("Not yet implemented for MWeb!!!");
    }
    @Override
    public void openSettingsTurnOffPasscode() throws Exception{
        throw new Exception("Not yet implemented for MWeb!!!");
    }

    @Override
    public void disableBmoAppFaceID() throws Exception {
        throw new Exception("Not yet implemented for MWeb!!!");
    }

    @Override
    public void clickExitWebPage() throws Exception {
        throw new Exception("Not yet implemented for MWeb!!!");
    }

    @Override
    public void clickYesLeave() throws Exception {
        throw new Exception("Not yet implemented for MWeb!!!");
    }
}

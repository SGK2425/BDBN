package com.quantum.steps.ui.common;

import com.quantum.locale.LocaleBase;
import com.quantum.locale.LocaleMobile;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.ui.globals.freddy.Table;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.HashMap;
import java.util.List;


public class CommonFunctionsMobile extends CommonFunctionsBase {

    public static String valueType = isAndroid() ? "@resource-id" : "@value";
    public static String idType = isAndroid() ? "@text" : "@label";
    public static String classType = isAndroid() ? "@class" : "@label";
    public static String nameType = isAndroid() ? "@text" : "@name";

    public static String chooseYourContact = LocaleMobile.Contacts.chooseYourContact;
    public static String chooseContact = LocaleMobile.Contacts.chooseYourContact;
    public static String addContact = LocaleMobile.Contacts.addContact;

    //Has variables used for locators

    public static String amountLocator = isAndroid() ? LocaleBase.Commons.inputType : LocaleBase.Commons.enterAmount;
    public static String messageLocator = isAndroid() ? "android.widget.EditText" : "Enter an amount";
    public static String editBoxClassLocator = isAndroid() ? "android.widget.EditText" : "UIAButton";
    public static String buttonClassLocator = isAndroid() ? "android.widget.Button" : "UIAButton";
    public static String elementClassLocator = isAndroid() ? "android.view.View" : "XCUIElementTypeTextView";
    public static String listClassLocator = isAndroid() ? "android.widget.ListView" : "UITableView";

    //Has xpath used as locators
    public static String backButtonLocator = String.format("//*[contains(%s,'%s')]", idType, back);
    public static String closeButtonLocator = String.format("//*[contains(%s,'%s')]", idType, close);
    public static String addButtonLocator = String.format("//*[contains(%s,'%s')]", idType, addContact);
    public static String doneButtonLocator = String.format("//*[contains(%s,'%s')]", idType, done);
    public static String messageFieldLocator = String.format("//*[contains(%s,'%s')]", classType, messageLocator);
    public String continueButtonLocator = String.format("//*[contains(%s,'%s')]", idType, continueButtonLabel);
    public static String yesButtonLocator = String.format("//*[contains(%s,'%s')]", idType, yesLeave);
    public static String noButtonLocator = String.format("//*[contains(%s,'%s')]", idType, noStay);
    protected String yourInformationLocator = String.format("//*[contains(%s,'%s')]", idType, information);
    public static String trustDeviceLocator = String.format("//*[contains(%s,'%s')]", idType, trustDevice);
    public static String loadingLocator = String.format("//*[contains(%s,'%s')]", idType, loadingSpinnerText);
    public static String messageTextBoxLocator = String.format("//*[contains(%s,'%s')]", idType, messageTextBox);
    public static String chooseContactLocator = String.format("//*[contains(%s,'%s')]", idType, chooseContact);
    public static String allDoneLocator = String.format("//*[contains(%s,'%s')]", idType, allDone);
    public static String cancelLocator = String.format("//*[contains(%s,'%s')]", idType, cancel);
    public static String nextLocator = String.format("//*[contains(%s,'%s')]", idType, next);
    public static String homeMenuLocator = String.format("//*[contains(%s,'%s')]", idType, homeMenu);
    public static String payAndTransferMenuLocator = String.format("//*[contains(%s,'%s')]", idType, payAndTransferMenu);
    public static String moreMenuLocator = String.format("//*[contains(%s,'%s')]", idType, moreMenu);
    public static String inlineErrorLocator = String.format("//*[contains(%s, 'Error')]/following-sibling::*", idType);
    public static String allDoneButtonLocator = String.format("//*[contains(%s, '%s')]", idType, LocaleBase.Commons.allDoneBtn.toLowerCase());

    public static String chooseYourContactLocator = String.format("//*[contains(%s,'%s')]", idType, chooseYourContact);

    // Web browser locators
    public static String urlLocator = String.format("//*[contains(%s,'%s')]", valueType, urlBar);
    public static String closeBrowserWindowLocator = String.format("//*[contains(%s,'%s')]", valueType, closeBrowser);
    public static String chromeMenuLocator = String.format("//*[contains(%s,'%s')]", valueType, menuBar);
    public static String incognitoLocator = String.format("//*[contains(%s,'%s')]", "@content-desc", incognitoTab);
    public static String closeAllTabsLocator = String.format("//*[contains(%s,'%s')]", "@content-desc", closeAllTabs);
    public static String chromeBodyViewLocator = "//*[contains(@resource-id,'com.android.chrome:id/compositor_view_holder')]";
    public static String chromeSuggestionURLLocator = "//*[contains(@resource-id,'com.android.chrome:id/suggestions_url_view')]";
    public static By passcodeText = By.xpath(String.format("//*[@name='%s']", LocaleBase.Commons.passcodeText));

    public static By noButtonOnPopUp = By.xpath(String.format("//*[@label='%s']", LocaleBase.Commons.noButtonOnPopUp));

    public static By yesButtonOnPopUpAndroid = By.xpath("//*[contains(@resource-id,'android:id/button1')]");
    public static By noButtonOnPopUpAndroid = By.xpath("//*[contains(@resource-id,'android:id/button2')]");
    public static By clickExitIOS = By.xpath(String.format("//*[@label='%s']",LocaleBase.Commons.clickX));
    public static By confirmYesLeaveIOS = By.xpath(String.format("//*[@label='%s']",LocaleBase.Commons.yesLeaveOnPopUp));
    public static By clickExitAndroid = By.xpath("//*[@class='android.widget.ImageButton']");
    public static By yesButtonOnPopUp = By.xpath(String.format("//*[@label='%s']", LocaleBase.Commons.yesButtonOnPopUp));

    // String text of Tab Bar
    public static String[] tabBarMenu = {homeMenu, payAndTransferMenu, moreMenu};

    // Class Names for platforms
    public static String classEditBox = isAndroid() ? "android.widget.EditText" : "UITextField";

    @Override
    public void selectBack() throws Exception {
        waitForElementToLoadByLocator(backButtonLocator, AutomationData.WAIT_TIME_10_MS);
        findElementAndClickByLoc(backButtonLocator);
    }

    @Override
    public void selectClose() throws Exception {
        try {
            waitForElementToLoadByLocator(closeButtonLocator, AutomationData.WAIT_TIME_5_MS);
            findElementAndClickByLoc(closeButtonLocator);
        } catch (Exception ex) {
            //TODO: This is a hack to identify Close button in Contacts screen. Issue with Close button in contacts screen not available via Automation when Action sheet NO selected.
            if (isElementExistsOnScreenByText(chooseYourContact)) {
                Logger.logComment("Identifying Close button via an alternate locator in Contacts screen");
                String contactsCloseButtonLocator = String.format("%s/preceding-sibling::*[1]", chooseYourContactLocator);
                findElementAndClickByXpath(contactsCloseButtonLocator);
            } else {
                throw new Exception("ERROR - Unable to locate Close button locator");
            }
        }
    }

    @Override
    public void selectDone() throws Exception {
        waitForElementToLoadByLocator(doneButtonLocator, AutomationData.WAIT_TIME_10_MS);
        findElementAndClickByLoc(doneButtonLocator);
    }

    @Override
    public void selectContinue() throws Exception {
        scrollToFindElementByLabel(continueButtonLabel);
        selectButtonByName(continueButtonLabel);
    }

    @Override
    public void selectContinueButton() throws Exception {
        if (isElementExistsOnScreenByText(eTransfer.getEMTTransactionType())) {
            selectContinue();
        } else {
            Logger.logComment(String.format("EMT %s screen not displayed, please check", eTransfer.getEMTTransactionType()));
            throw new Exception(String.format("EMT %s screen not displayed, please check", eTransfer.getEMTTransactionType()));
        }
    }

    @Override
    public void selectYes() throws Exception {
        waitForElementToLoadByLocator(yesButtonLocator, AutomationData.WAIT_TIME_10_MS);
        findElementAndClickByLoc(yesButtonLocator);
    }

    @Override
    public void selectYesDelete() throws Exception {
        throw new Exception("Not yet implemented for Mobile !!!");
    }

    @Override
    public void selectNo() throws Exception {
        waitForElementToLoadByLocator(noButtonLocator, AutomationData.WAIT_TIME_10_MS);
        findElementAndClickByLoc(noButtonLocator);
    }

    @Override
    public void selectCancel() throws Exception {
        throw new Exception("Not yet implemented for Mobile !!!");
    }

    @Override
    public void scrollAndClickButtonByLabel(String buttonLabel) throws Exception {
        scrollToFindElementByLabel(buttonLabel);
        clickButtonByLabel(buttonLabel);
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
            Logger.logComment("Waiting for Loading Indicator to Appear");
            waitForElementToLoadByLocator(loadingLocator, AutomationData.WAIT_TIME_1_MS);
        } catch (Exception ex) {
            Logger.logComment("Loading indicator Spinner did not load.");
        }

        try {
            Logger.logAction(String.format("Wait for Loading Indicator to Disappear in %s seconds", timeInSeconds));
            waitForElementToDisappearByLocator(loadingLocator, timeInSeconds);
        } catch (Exception ex) {
            Logger.logWarning(String.format("Loading Indicator did NOT Disappear in %s seconds. " +
                    "\nWe shall continue execution though since sometimes the DOM does not update properly", timeInSeconds));
        }
    }

    @Override
    public void selectTabBarMoreMenu() throws Exception {
        try {
            selectButtonByName(moreMenu);
        } catch (Exception ex) {
            Logger.logComment("Alternative way to select More Menu");
            clickButtonByLabel(moreMenu);
        }
        common.waitForLoadingIndicatorToDisappear();
    }

    @Override
    public void selectTabBarPayAndTransfer() throws Exception {
        throw new Exception("selectTabBarPayAndTransfer() Method NOT implemented by Mobile");
    }

    @Override
    public void selectTabBarHome() throws Exception {
        try {
            selectButtonByName(homeMenu);
        } catch (Exception ex) {
            Logger.logComment("Alternative way to select Home Menu");
            clickButtonByLabel(homeMenu);
        }
        common.waitForLoadingIndicatorToDisappear();
    }

    /**
     * Select & enter message field in Send Money/Request money etc. forms
     *
     * @param message - Message to enter into message field
     * @throws Exception
     */
    @Override
    public void selectAndEnterMessage(String message) throws Exception {
        Logger.logAction(String.format("Select Message field and enter message - %s", message));
        scrollToElementByLocAndClick(messageTextBoxLocator);
        waitForElementToLoadByLocator(backButtonLocator);
        waitForElementToLoadByLocator(doneButtonLocator);
        enterTextByLabel(LocaleBase.Commons.enterMessage, message, 1);
        clickButtonByLabel(done);
    }

    /**
     * Enum for Swipe Directions
     */
    public enum swipeDirections {
        SWIPE_UP("SWIPE_UP"),
        SWIPE_DOWN("SWIPE_DOWN"),
        SWIPE_RIGHT("SWIPE_RIGHT"),
        SWIPE_LEFT("SWIPE_LEFT");

        private final String direction;

        swipeDirections(final String direction) {
            this.direction = direction;
        }

        public String getSwipeDirection() {
            return direction;
        }
    }

    @Override
    public void selectValidateMenuAndClickOnOptionText(By locator, String option, int secsToTimeout) throws Exception {
        throw new Exception("selectValidateMenuAndClickOnOptionText() Method NOT implemented by Mobile");
    }

    @Override
    public void columnSorting(By table, By tablePaginationBy, String columnLabel, Table.WhatDataType dataType, Table.WhatTypeSort sortingType) throws Exception {
        Logger.logComment("columnSorting() Method NOT applicable to Mobile");
        return;
    }

    @Override
    public void columnRGMSortAmount(By table, By tablePaginationBy, String columnLabel, Table.WhatDataType dataType, Table.WhatTypeSort sortingType) throws Exception {
        throw new Exception("Not yet implemented for mobile !!!");
    }

    @Override
    public void transactionAmountColumnSorting(By table, By tablePaginationBy, String columnLabel, Table.WhatTypeSort sortingType) throws Exception {
        Logger.logComment("transactionAmountColumnSorting() Method NOT applicable to Mobile");
        return;
    }

    @Override
    public void firstValueColumnSorting(By table, By tablePaginationBy, String columnLabel, Table.WhatDataType dataType, Table.WhatTypeSort sortingType) throws Exception {
        Logger.logComment("firstValueColumnSorting() Method NOT applicable to Mobile");
        return;
    }

    @Override
    public void firstValueNoNickNameColumnSorting(By table, By tablePaginationBy, String columnLabel, Table.WhatDataType dataType, Table.WhatTypeSort sortingType) throws Exception {
        Logger.logComment("firstValueNoNickNameColumnSorting() Method NOT applicable to Mobile");
        return;
    }


    @Override
    public boolean isTextFromListElements(List<WebElement> listOfElements, String textToBeChecked, boolean indexToBeAdded, int... indexOffset) {
        return false;
    }

    @Override
    public void checkPrintElementOnScreen(By printLocatorBy) throws Exception {
        Logger.logComment("Checking that Print Icon is not seen on the Mobile Screen");
        waitForAnElementInvisibilityLocatedBy(printLocatorBy, AutomationData.WAIT_TIME_5S);
    }

    @Override
    public void checkImageElementOnScreen(By imageLocatorBy) throws Exception {
        Logger.logComment("Checking that Illustrator Image is not seen on the Mobile Screen");
        waitForAnElementInvisibilityLocatedBy(imageLocatorBy, AutomationData.WAIT_TIME_5S);
    }

    @Override
    public void enterValueInNumericTypeInputBox(By inputBoxBy, String inputStr) throws Exception {
        waitForElementToLoadBy(inputBoxBy, AutomationData.WAIT_TIME_60S);
        WebElement input = findElementBy(inputBoxBy);
        if (input.getText().length() > 0) {
            input.clear();
        }
        input.click();
        for (char c : inputStr.toCharArray()) {
            //The below command is used in Number Type Text field.
            //It mimics the behaviour for the Keyboard of the device in use
            //Focus needs to be set on the WebElement before a call to this method is made
            getDriver().getKeyboard().sendKeys(String.valueOf(c));
        }
        hideKeyboard();
    }

    @Override
    public void clickExitWebPage() throws Exception {
        if(isIOS()){
            waitForAnElementPresenceToBeLocatedBy(clickExitIOS, AutomationData.WAIT_TIME_10S);
            clickElement(clickExitIOS);
        }else{
            waitForAnElementPresenceToBeLocatedBy(clickExitAndroid, AutomationData.WAIT_TIME_10S);
            clickElement(clickExitAndroid);
        }
    }

    @Override
    public void clickYesLeave() throws Exception {

        if (isIOS()) {
            waitForAnElementPresenceToBeLocatedBy(confirmYesLeaveIOS, AutomationData.WAIT_TIME_10S);
            clickElement(confirmYesLeaveIOS);
        } else {
            waitForAnElementPresenceToBeLocatedBy(yesButtonOnPopUpAndroid, AutomationData.WAIT_TIME_10S);
            clickElement(yesButtonOnPopUpAndroid);
        }
    }

    @Override
    public void clickYesButtonOnPopup() throws Exception {
        if(isIOS()){
            waitForAnElementPresenceToBeLocatedBy(yesButtonOnPopUp, AutomationData.WAIT_TIME_10S);
            findElementBy(yesButtonOnPopUp).click();
        }else{
            waitForAnElementPresenceToBeLocatedBy(yesButtonOnPopUpAndroid, AutomationData.WAIT_TIME_10S);
            findElementBy(yesButtonOnPopUpAndroid).click();
        }
    }
    @Override
    public void clickNoButtonOnPopup() throws Exception {
        if(isIOS()){
            waitForAnElementPresenceToBeLocatedBy(noButtonOnPopUp, AutomationData.WAIT_TIME_10S);
            findElementBy(noButtonOnPopUp).click();
        } else{
            waitForAnElementPresenceToBeLocatedBy(noButtonOnPopUpAndroid, AutomationData.WAIT_TIME_10S);
            findElementBy(noButtonOnPopUpAndroid).click();
        }
    }
    @Override
    public void openSettingsTurnOnPasscode() throws Exception {
        if(isIOS()) {
            HashMap<String, Object> params2 = new HashMap<>();
            switchToNativeContext();
            params2.put("identifier", "com.apple.Preferences");
            try {
                getDriver().executeScript("mobile:application:close", params2);
            } catch (Exception e) {
                Logger.logWarning(String.format("Unable to close app with parameters: %s", params2));
                e.printStackTrace();
            }
            try {
                getDriver().executeScript("mobile:application:open", params2);
            } catch (Exception appLaunchException) {
                Logger.logWarning(String.format("Unable to close app with parameters: %s", params2));
                throw appLaunchException;
            }
            scrollToFindElementByLabel("Face ID &amp; Passcode");
            clickElementBy(By.xpath("//*[contains(@name,'PASSCODE')]"), AutomationData.WAIT_TIME_5S);
            try {
                if (isElementExistsOnScreenBy(By.xpath("//*[contains(@name,'Enter your passcode')]"))) {
                    Logger.logComment("Passcode is already set for this device");
                    isDevicePasscodeOn.set(true);
                    return;
                }
                scrollToFindElementByLabel("Turn Passcode On");
                clickElementBy(By.xpath("//*[contains(@name,'Turn Passcode On')]"), AutomationData.WAIT_TIME_5S);
                findElementBy(By.xpath("//*[contains(@name,'Set Passcode')]")).clear();
                findElementBy(By.xpath("//*[contains(@name,'Set Passcode')]")).sendKeys(AutomationData.DEVICE_PASSCODE);
                clickElementBy(By.xpath("//*[contains(@name,'Use Anyway')]"), AutomationData.WAIT_TIME_5S);
                findElementBy(By.xpath("//*[contains(@name,'Passcode')]")).clear();
                findElementBy(By.xpath("//*[contains(@name,'Passcode')]")).sendKeys(AutomationData.DEVICE_PASSCODE);
            } catch (Exception e) {
                Logger.logWarning("Unable to set passcode, seems this device passcode is already set or we had issues setting passcode");
                e.printStackTrace();
            }
            isDevicePasscodeOn.set(true);
        } else {
            Logger.logComment(String.format("No need to turn on passcode for platform: %s", getPlatform()));
        }
    }

    @Override
    public void openSettingsTurnOffPasscode() throws Exception {
        if(isIOS()){
            if(isDevicePasscodeOn.get()) {
                HashMap<String, Object> params2 = new HashMap();
                switchToNativeContext();
                params2.put("identifier", "com.apple.Preferences");
                try {
                    getDriver().executeScript("mobile:application:close", params2);
                } catch (Exception e) {
                    Logger.logWarning(String.format("Unable to close app with parameters: %s", params2));
                    e.printStackTrace();
                }
                try {
                    getDriver().executeScript("mobile:application:open", params2);
                } catch (Exception appLaunchException) {
                    Logger.logWarning(String.format("Unable to open app with parameters: %s", params2));
                    throw appLaunchException;
                }
                scrollToFindElementByLabel("Face ID &amp; Passcode");
                clickElementBy(By.xpath("//*[contains(@name,'PASSCODE')]"), 5);
                try {
                    findElementBy(By.xpath("//*[contains(@name,'Passcode')]")).clear();
                    findElementBy(By.xpath("//*[contains(@name,'Passcode')]")).sendKeys(AutomationData.DEVICE_PASSCODE);
                    scrollToFindElementByLabel("PASSCODE_OFF");
                    clickElementBy(By.xpath("//*[contains(@name,'PASSCODE_OFF')]"),AutomationData.WAIT_TIME_5S);
                    findElementBy(By.xpath("//*[contains(@name,'Passcode')]")).sendKeys(AutomationData.DEVICE_PASSCODE);
                } catch (Exception e) {
                    Logger.logComment("Passcode is already Turned Off");
                    e.printStackTrace();
                    //do nothing
                }
                isDevicePasscodeOn.set(false);
            }else {
                Logger.logComment(String.format("No need to turn off passcode as this device passcode set status is: %s", isDevicePasscodeOn.get()));
            }
        }else{
            Logger.logComment(String.format("No need to turn off passcode for this platform: %s", getPlatform()));
        }
    }
    @Override
    public void disableBmoAppFaceID() throws Exception {
        if(isIOS()) {
            HashMap<String, Object> params2 = new HashMap<>();
            switchToNativeContext();
            params2.put("identifier", "com.apple.Preferences");
            try {
                getDriver().executeScript("mobile:application:close", params2);
            } catch (Exception e) {
                Logger.logWarning(String.format("Unable to close app with parameters: %s", params2));
                e.printStackTrace();
            }
            try {
                getDriver().executeScript("mobile:application:open", params2);
            } catch (Exception e) {
                Logger.logWarning(String.format("Unable to close app with parameters: %s", params2));
                e.printStackTrace();
            }
            scrollToFindElementByLabel("Face ID &amp; Passcode");
            clickElementBy(By.xpath("//*[contains(@name,'PASSCODE')]"), AutomationData.WAIT_TIME_5S);
            if (isElementExistsOnScreenBy(By.xpath("//*[contains(@name,'Enter your passcode')]"))) {
                findElementBy(By.xpath("//*[contains(@name,'Passcode')]")).sendKeys(AutomationData.DEVICE_PASSCODE);
                clickElementBy(By.xpath("//*[contains(@label,'Other Apps')]"), AutomationData.WAIT_TIME_5S);
                clickElementBy(By.xpath("//*[contains(@type,'XCUIElementTypeSwitch')]"), AutomationData.WAIT_TIME_5S);
            } else {
                clickElementBy(By.xpath("//*[contains(@label,'Other Apps')]"), AutomationData.WAIT_TIME_5S);
                clickElementBy(By.xpath("//*[contains(@type,'XCUIElementTypeSwitch')]"), AutomationData.WAIT_TIME_5S);
            }
        }else {
            Logger.logComment(String.format("No need to disable for this platform: %s", getPlatform()));
        }
    }
    @Override
    public void verifyPageTitle(String expectedPageTitle) throws Exception {
        Logger.logComment(String.format("Mobile App Execution, hence won't verify page / browser title - '%s'", expectedPageTitle));
    }
}


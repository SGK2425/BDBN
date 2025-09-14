package com.quantum.steps.ui.globals.freddy;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.quantum.locale.LocaleBase.isFrench;
import static org.testng.Assert.assertFalse;

public class LeftRail extends PageObject_Base {

    private By leftRailParent;
    private By leftRailGroup;
    private By leftRailItem;
    private By chevronUp;
    private By chevronDown;

    private int offset = 12;

    public LeftRail(By leftRailParent, By leftRailGroup, By leftRailItem, By chevronUp, By chevronDown) {
        this.leftRailParent = leftRailParent;
        this.leftRailGroup = leftRailGroup;
        this.leftRailItem = leftRailItem;
        this.chevronUp = chevronUp;
        this.chevronDown = chevronDown;
    }

    /**
     * Return text for element user is on.
     *
     * @param itemFromLeftRailLocator -  element to identify the element user is on
     * @param secsToTimeout           - secs to Time Out
     * @return
     * @throws Exception
     */
    public String getItemTextUserIsOn(By itemFromLeftRailLocator, int secsToTimeout) throws Exception {
        WebElement childElement = null;
        childElement = getElementChainedByAndTime(this.leftRailParent, itemFromLeftRailLocator, secsToTimeout);
        return childElement.getText();
    }

    /**
     * return text for leftRailGroups
     *
     * @param secsToTimeOut
     * @return
     * @throws Exception
     */
    public List<String> getLeftRailGroupsText(int secsToTimeOut) throws Exception {
        WebElement chevron = getChevron(secsToTimeOut, "less");
        if (chevron != null) {
            chevron.click();
        }
        List<WebElement> leftMenuGroupsFromApp = getElementsChainedByAndTime(this.leftRailParent, this.leftRailGroup, secsToTimeOut);
        List<String> leftMenuGroupsText = new ArrayList<>();
        leftMenuGroupsFromApp.forEach(menu -> leftMenuGroupsText.add(menu.getAttribute("innerText").replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", "")));
        return leftMenuGroupsText;
    }

    /**
     * return a String with items not focused
     *
     * @param secsToTimeOut
     * @return
     * @throws Exception
     */
    public String getFocusForItems(int secsToTimeOut) throws Exception {
        WebElement chevron = getChevron(secsToTimeOut, "more");
        if (chevron != null) {
            chevron.click();
        }
        List<WebElement> leftRailItems = getElementsChainedByAndTime(this.leftRailParent, this.leftRailItem, secsToTimeOut);

        Map<String, String> itemsFocus = common.checkFocusOnElements(this.leftRailParent, this.leftRailItem, secsToTimeOut);
        String focusMessage = "";
        focusMessage = getStringFromHashMap(itemsFocus);
        return focusMessage;
    }

    /**
     * Click on left rail items using text
     *
     * @param secsToTimeOut
     * @param itemText
     * @throws Exception
     */
    public void clickLeftItemByText(int secsToTimeOut, String itemText, boolean openChevron) throws Exception {
        Logger.logAction(String.format("Click on Left Rail item '%s'", itemText));
        WebElement chevron = getChevron(secsToTimeOut, "more");
        if (chevron != null && openChevron) {
            chevron.click();
        }
        WebElement selectedItem = getElementByAndText(this.leftRailItem, itemText, secsToTimeOut);
        if (selectedItem != null) {
            waitForElementToLoad(selectedItem, true, AutomationData.WAIT_TIME_30S);
            //Using JavaScript executor as Click seems to not working on Mac + Chrome
            JavascriptExecutor executor = (JavascriptExecutor) getDriver();
            executor.executeScript("arguments[0].click();", selectedItem);
            Logger.logAction(String.format("User clicked on : '%s' ", itemText));
        } else {
            Logger.logWarning(String.format("Unable to locate left Rail item : '%s' ", itemText));
        }

    }


    /**
     * Click on left rail items using text
     *
     * @param secsToTimeOut
     * @param itemText
     * @throws Exception
     */
    public String clickAndReturnLeftItemByText(int secsToTimeOut, String itemText, boolean openChevron) throws Exception {
        Logger.logAction(String.format("Click on Left Rail item '%s'", itemText));
        WebElement chevron = getChevron(secsToTimeOut, "more");
        if (chevron != null && openChevron) {
            chevron.click();
        }
        WebElement selectedItem = getElementByAndText(this.leftRailItem, itemText, secsToTimeOut);
        String sSelectedItem = selectedItem.getAttribute("innerText");
        selectedItem.click();
        Logger.logAction(String.format("User clicked on : '%s' ", itemText));
        return sSelectedItem;
    }


    /**
     * Click on left rail items using text with opening chevron set to True
     *
     * @param secsToTimeOut
     * @param itemText
     * @throws Exception
     */
    public void clickLeftItemByText(int secsToTimeOut, String itemText) throws Exception {
        clickLeftItemByText(secsToTimeOut, itemText, true);
    }

    /**
     * Click on left rail items using text with opening chevron set to False
     *
     * @param secsToTimeOut
     * @param itemText
     * @throws Exception
     */
    public void clickLeftItemByTextNoExpandedAccounts(int secsToTimeOut, String itemText) throws Exception {
        clickLeftItemByText(secsToTimeOut, itemText, false);
    }

    /**
     * check navigation url (wrapper)
     *
     * @param urlToNavigate
     * @throws Exception
     */
    public void verifyNavigationFromMenuItem(String urlToNavigate) throws Exception {
        Assert.assertTrue(isBrowserLinkContainsUrl(urlToNavigate),String.format("URL does not match %s", urlToNavigate));
    }

    /**
     * check if focus is lost when right click on page context
     *
     * @param secsToTimeOut
     * @param pageContextElement
     * @return
     * @throws Exception
     */
    public String getLostFocusForItems(int secsToTimeOut, By pageContextElement) throws Exception {
        WebElement chevron = getChevron(secsToTimeOut, "more");
        if (chevron != null) {
            chevron.click();
        }
        Map<String, String> itemsFocus = new HashMap<>();
        List<WebElement> leftRailItems = getElementsChainedByAndTime(this.leftRailParent, this.leftRailItem, secsToTimeOut);

        WebElement pageComponent = findElementBy(pageContextElement);
        JavascriptExecutor exec = (JavascriptExecutor) getDriver();
        String lostFocusMessage = "";
        for (WebElement el : leftRailItems) {
            exec.executeScript("arguments[0].focus();", el);
            findDisplayedElementFromElementsByAndTime(pageContextElement, AutomationData.WAIT_TIME_5S).click();
            if (el.equals(getDriver().switchTo().activeElement())) {
                Logger.logAction(String.format("Item %s is focused after right clicking on '%s' ", el.getText(), pageComponent.getAttribute("title")));
                itemsFocus.put(el.getText(), "item not loosing focus");
            } else {
                Logger.logAction(String.format("Item %s lost focus after clicking on %s", el.getText(), pageComponent.getAttribute("title")));
            }
        }
        scrollToElement(leftRailItems.get(0));
        lostFocusMessage = getStringFromHashMap(itemsFocus);
        return lostFocusMessage;
    }


    /**
     * check page focus after item is clicked
     *
     * @param secsToTimeOut
     * @return
     * @throws Exception
     */
    public String getFocusPageForItemClicked(int secsToTimeOut) throws Exception {
        Logger.logAction(String.format("Check focus after user click on LeftRail Menu"));
        WebDriverWait wait = new WebDriverWait(getDriver(), secsToTimeOut);
        WebElement chevron = getChevron(secsToTimeOut, "more");
        if (chevron != null) {
            chevron.click();
        }
        Map<String, String> pageFocusForItems = new HashMap<>();
        List<WebElement> leftRailItems = getElementsChainedByAndTime(this.leftRailParent, this.leftRailItem, secsToTimeOut);

        JavascriptExecutor exec = (JavascriptExecutor) getDriver();
        Boolean isFocused = true;
        //save index for interractable element
        int j = 0;
        for (int i = 0; i < leftRailItems.size(); i++) {
            WebElement el = leftRailItems.get(i);
            exec.executeScript("arguments[0].focus();", el);
            wait.until(ExpectedConditions.elementToBeClickable(el));
            el.click();
            Boolean pageFocus = (Boolean) exec.executeScript("return document.hasFocus();");
            if (pageFocus)
                Logger.logAction(String.format("Page is focused after clicking on '%s' ", el.getText()));
            else {
                Logger.logAction(String.format("Page is not focused after clicking on %s", el.getText()));
                pageFocusForItems.put(el.getText(), "pageFocus is Lost");
            }
            // costly but needs to be done again to get new active elements after leftrail click
            leftRailItems = getElementsChainedByAndTime(this.leftRailParent, this.leftRailItem, secsToTimeOut);
        }
        String pageFocusMessage = "";
        pageFocusMessage = getStringFromHashMap(pageFocusForItems);
        return pageFocusMessage;
    }

    /**
     * check if menu is not sticky if user scrolls
     *
     * @param secsToTimeOut
     * @param footerElement
     * @throws Exception
     */
    public void verifyLeftMenuIsNotSticky(int secsToTimeOut, By footerElement) throws Exception {
        Logger.logAction(String.format("Checking Menu is not sticky"));
        List<WebElement> leftRailItems = getElementsChainedByAndTime(this.leftRailParent, this.leftRailItem, secsToTimeOut);
        scrollToElement(leftRailItems.get(leftRailItems.size() - 1));
        WebElement elToScrollTo = findElementBy(footerElement);
        scrollToElement(elToScrollTo);
        Boolean isInViewport = true;
        isInViewport = isVisibleInViewport(this.leftRailParent);
        Logger.logAction(String.format("Is element in viewport? '%s'", isInViewport));
        //Scroll back
        scrollToElement(leftRailItems.get(0));
        assertFalse(isInViewport, "Check if Menu is present in Viewport");
    }


    /**
     * verify left rail items height ( no spaces between menu items)
     *
     * @param secsToTimeOut
     * @param dividerBetweenItemsMenu
     * @return
     * @throws Exception
     */
    public String leftItemsHeight(int secsToTimeOut, By dividerBetweenItemsMenu) throws Exception {
        Logger.logAction(String.format("Check Left Rail items height"));
        Boolean chevronExist = false;
        Map<String, String> itemsHeight = new HashMap<>();
        WebElement chevron = getChevron(secsToTimeOut, "more");
        int chevronHeight = 0;
        if (chevron != null) {
            chevron.click();
            chevronHeight = chevron.getSize().getHeight();
            chevronExist = true;
        }
        List<WebElement> leftRailElem = getElementsChainedByAndTime(this.leftRailParent, this.leftRailItem, secsToTimeOut);
        WebElement menuDivider = findElementBy(dividerBetweenItemsMenu);

        // init current item location
        int dividerHeight = menuDivider.getSize().getHeight();
        Point initialItem = leftRailElem.get(0).getLocation();
        int initialItemY = initialItem.getY();

        for (int i = 0; i < leftRailElem.size(); i++) {
            WebElement el = leftRailElem.get(i);
            Point currItem = el.getLocation();
            int currItemY = currItem.getY();
            int currItemHeight = el.getSize().getHeight();
            if (currItemY == initialItemY)
                Logger.logAction(String.format("Item : '%s' is at Y location %s with height %s test is %s", el.getText(), currItemY, currItemHeight, currItemY == initialItemY));
            else {
                Logger.logAction(String.format("Item : '%s' is at Y location %s with height %s test is %s", el.getText(), currItemY, currItemHeight, currItemY == initialItemY));
                itemsHeight.put(el.getText(), "different Height");
            }
            if (i < leftRailElem.size() - 1) {
                WebElement newEl = leftRailElem.get(i + 1);
                if (newEl.getText().contains(LocaleWeb.Offers.labelOffers) || newEl.getText().contains(LocaleWeb.Banking.labelPayBill) || newEl.getText().contains(LocaleWeb.HelpSupport.labelQuestion)) {
                    if (newEl.getText().contains(LocaleWeb.Offers.labelOffers) && chevronExist) {
                        initialItemY = currItemY + 2 * currItemHeight + 2 * offset + dividerHeight + chevronHeight;
                    } else {
                        initialItemY = currItemY + currItemHeight + offset + dividerHeight + 20;
                    }
                } else
                    initialItemY = currItemY + currItemHeight + offset;
            }
        }
        String heightMessages = "";
        heightMessages = getStringFromHashMap(itemsHeight);
        return heightMessages;
    }

    /**
     * verify left rail items width
     *
     * @param secsToTimeOut
     * @param menuItemComponent
     * @return
     * @throws Exception
     */
    public String leftItemsWidth(int secsToTimeOut, By menuItemComponent) throws Exception {
        Logger.logAction(String.format("Check Left Rail items width"));
        Map<String, String> itemsWidth = new HashMap<>();
        List<WebElement> leftRailElem = getElementsChainedByAndTime(this.leftRailParent, this.leftRailItem, secsToTimeOut);
        WebElement menuComponent = findElementBy(menuItemComponent);

        // init menu item location
        int menuWidth = menuComponent.getSize().getWidth();
        Point menuItem = menuComponent.getLocation();
        int menuItemX = menuItem.getX();

        for (int i = 0; i < leftRailElem.size(); i++) {
            WebElement el = leftRailElem.get(i);
            Point currItem = el.getLocation();
            int currItemX = currItem.getX();
            int currItemWidth = el.getSize().getWidth();
            Boolean testWidth = currItemX + currItemWidth < menuItemX + menuWidth;
            if (testWidth)
                Logger.logAction(String.format("Item : '%s' is at X location %s with width %s test is %s", el.getText(), currItemX, currItemWidth, testWidth));
            else {
                Logger.logAction(String.format("Item : '%s' is at X location %s with width %s test is %s", el.getText(), currItemX, currItemWidth, testWidth));
                itemsWidth.put(el.getText(), "different Width");
            }
        }
        String widthMessages = "";
        widthMessages = getStringFromHashMap(itemsWidth);
        return widthMessages;
    }

    /**
     * helper method for reading assert messages
     *
     * @param messages
     * @return
     */
    private String getStringFromHashMap(Map<String, String> messages) {
        String assertionMessages = "";
        for (Map.Entry<String, String> entry : messages.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            assertionMessages += key + " :-: " + value + "\n";
        }
        return assertionMessages;
    }

    /**
     * helper method for getting chevron element
     *
     * @param secsToTimeOut
     * @param chevronDirection
     * @return
     */
    private WebElement getChevron(int secsToTimeOut, String chevronDirection) {
        WebElement chevron = null;
        try {
            if (chevronDirection.equals("more")) {
                // workaround for defect 12727
                if(isFrench()){
                    this.chevronDown=By.xpath(String.format(".//*[contains(text(),'%s')]/parent::span", LocaleWeb.AccountSummary.chevronDownLabel));
                }
                chevron = getElementChainedByAndTime(this.leftRailParent, this.chevronDown, secsToTimeOut);
            }
            if (chevronDirection.equals("less")) {
                chevron = getElementChainedByAndTime(this.leftRailParent, this.chevronUp, secsToTimeOut);
            }
        } catch (Exception e) {
            return null;
        }
        return chevron;
    }


    @Override
    public String toString() {
        return "LeftRail{" +
                "leftRailParent=" + leftRailParent +
                '}';
    }
}

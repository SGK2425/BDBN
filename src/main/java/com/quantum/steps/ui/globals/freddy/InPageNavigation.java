package com.quantum.steps.ui.globals.freddy;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;


public class InPageNavigation extends PageObject_Base {
    private By inPageNavigationLocator;

    public InPageNavigation(By inPageNavigationLocator) {
        this.inPageNavigationLocator = inPageNavigationLocator;
    }

    /**
     * return true/false if page is present
     *
     * @param secsToTimeOut
     * @return
     */
    public Boolean isPagePresent(int secsToTimeOut) {
        return isElementExistsOnScreenBy(this.inPageNavigationLocator, secsToTimeOut);
    }

    /**
     * assert if text is equal with test to check
     *
     * @param elementToCLick
     * @param elementToCheck
     * @param textToCheck
     * @param assertMessage
     * @param secsToWait
     * @throws Exception
     */
    public void assertIsPresentAfterClick(By elementToCLick, By elementToCheck, String textToCheck, String assertMessage, int secsToWait) throws Exception {
        WebElement tab = getElementChainedByAndTime(this.inPageNavigationLocator, elementToCLick, secsToWait);
        tab.click();
        String textPresent = getElementChainedByAndTime(this.inPageNavigationLocator, elementToCheck, secsToWait).getText();
        assertTrue(textPresent.contains(textToCheck), assertMessage);
    }

    /**
     * assert if arttribute is setup after click
     *
     * @param tab
     * @param attrName
     * @param attrExpectedValue
     * @param assertMessage
     * @param secsToWait
     * @throws Exception
     */
    public void assertAttributeIsPresentAfterClick(By tab, String attrName, String attrExpectedValue, String assertMessage, int secsToWait) throws Exception {
        WebElement tabSelected = getElementChainedByAndTime(this.inPageNavigationLocator, tab, secsToWait);
        tabSelected.click();
        String attrFound = getElementChainedByAndTime(this.inPageNavigationLocator, tab, secsToWait).getAttribute(attrName);
        assertEquals(attrExpectedValue, attrFound, assertMessage);
    }

    /**
     * assert numbers of displayed tabs
     *
     * @param tabs
     * @param numberOfDisplayedElements
     * @param secsToTimeout
     * @throws Exception
     */
    public void assertNumberOfTabsDisplayed(By tabs, int numberOfDisplayedElements, int secsToTimeout) throws Exception {
        List<WebElement> presentTabs = getElementsChainedByAndTime(this.inPageNavigationLocator, tabs, secsToTimeout);
        long displayedTabs = presentTabs
                .stream()
                .filter(el -> el.isDisplayed())
                .count();
        assertEquals(displayedTabs, numberOfDisplayedElements, String.format("Check if only %s tabs are displayed on screen", numberOfDisplayedElements));
    }

    /**
     * assert focus on tabs
     *
     * @param tabs
     * @param secsToTimeout
     * @throws Exception
     */
    public void assertFocusOnTabs(By tabs, int secsToTimeout) throws Exception {
        common.checkFocusOnElements(this.inPageNavigationLocator, tabs, secsToTimeout);
    }

    /**
     * assert ellipsis for tab names
     *
     * @param tabs
     * @param secsToTimeOut
     * @throws Exception
     */
    public void assertTabNamesLengthWithEllipsis(By tabs, int secsToTimeOut) throws Exception {
        List<WebElement> presentTabs = getElementsChainedByAndTime(this.inPageNavigationLocator, tabs, secsToTimeOut);
        int textLength = 0;
        if (LocaleWeb.isEnglish()) {
            textLength = 20;
        }
        if (LocaleWeb.isFrench()) {
            textLength = 25;
        }
        for (WebElement tab : presentTabs) {
            common.insertInnerTextInElement(tab, "", true, 26);
            if (tab.getText().length() > textLength) {
                assertTrue(tab.getCssValue("text-overflow").equals("ellipsis"),
                        String.format("RULE - tab name length - for EN > 20 characters for FR > 25 characters - to be with ellipsis - TAB NAME : %s", tab.getText()));
            }
        }
    }

    /**
     * return text for element identified by locator chained with constructor locator
     *
     * @param childElementLocator - chained child locator
     * @param secsToTimeout       - secs to timeout
     * @return
     */
    public String getTextElementFromInPageNavigation(By childElementLocator, int secsToTimeout) throws Exception {
        WebElement childElement = null;
        childElement = getElementChainedByAndTime(this.inPageNavigationLocator, childElementLocator, secsToTimeout);
        return childElement.getText();
    }


    /**********************************************  generic methods for InPageNavigation
     /**
     * return element identified by locator chained with constructor locator
     *
     * @param childElementLocator - chained child locator
     * @param secsToTimeout       - secs to timeout
     * @return
     */
    public WebElement getElementFromInPageNavigation(By childElementLocator, int secsToTimeout) throws Exception {
        WebElement childElement = null;
        childElement = getElementChainedByAndTime(this.inPageNavigationLocator, childElementLocator, secsToTimeout);
        return childElement;
    }

    /**
     * return elements identified by children locator chained with constructor locator
     *
     * @param childrenElementsLocator - chained children locator
     * @param secsToTimeout           - secs to timeout
     * @return
     */
    public List<WebElement> getElementsFromInPageNavigation(By childrenElementsLocator, int secsToTimeout) throws Exception {
        List<WebElement> childrenElements = null;
        childrenElements = getElementsChainedByAndTime(this.inPageNavigationLocator, childrenElementsLocator, secsToTimeout);
        return childrenElements;
    }
}

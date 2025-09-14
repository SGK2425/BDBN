package com.quantum.steps.ui.globals.freddy;

import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class Tooltip extends PageObject_Base {
    private By tooltipLocator;

    public Tooltip(By tooltipLocator) {
        this.tooltipLocator = tooltipLocator;
    }

    //********************* functional methods for tooltip


    /**
     * click/select tooltip button to open popover
     *
     * @param secsToWait - waiting time to timeout
     * @throws Exception
     */
    public void clickOnToolTip(int secsToWait) throws Exception {
        WebElement tooltip = findDisplayedElementFromElementsByAndTime(this.tooltipLocator, secsToWait);
        tooltip.click();
    }

    /**
     * return text for title or body of tooltip for the child locator passed, chained to locator from constructor
     *
     * @param titleOrBodyLocator - chained child locator
     * @param secsToTimeout
     * @return
     */
    public String getTextElementByInTooTip(By titleOrBodyLocator, int secsToTimeout) throws Exception {
        WebElement titleOrBodyModal = null;
        String titleOrBodyText = "";
        titleOrBodyModal = getElementChainedByAndTime(tooltipLocator, titleOrBodyLocator, secsToTimeout);
        titleOrBodyText = titleOrBodyModal.getText();
        return titleOrBodyText;
    }

    /**
     * It will click on the tooltip close button
     *
     * @param childLocator  - modal close btn locator relative to tooltip locator (chained child locator)
     * @param secsToTimeout
     */
    public void clickOnTooltipCloseBtn(By childLocator, int secsToTimeout) throws Exception {
        WebElement modalCloseBtn = null;
        modalCloseBtn = getElementChainedByAndTime(tooltipLocator, childLocator, secsToTimeout);
        modalCloseBtn.click();
    }

    /**
     * check if tooltip identified with locator passed in constructor is open
     *
     * @param secsToTimeout - secs to wait for timeout
     * @param childLocator  - title locator for tooltip to check if is still on screen
     * @return
     */
    public Boolean isTooltipOpen(By childLocator, int secsToTimeout) throws Exception {
        Boolean isVisible = false;
        isVisible = isElementExistsOnScreenBy(childLocator, secsToTimeout);
        return isVisible;
    }

    /**
     * Verifies text for title or Body in modal for the child passed relative to text from constructor
     *
     * @param expectedTxt   - chained child locator text
     * @param secsToTimeout
     */
    public void assertTooltipElementContainsTxtByPassedText(By childLocator, String expectedTxt, int secsToTimeout) throws Exception {
        WebElement titleOrBodyModal = null;
        String titleOrBodyText = "";
        titleOrBodyModal = getElementChainedByAndTime(tooltipLocator, childLocator, secsToTimeout);
        titleOrBodyText = titleOrBodyModal.getText();
        assertEquals(titleOrBodyText, expectedTxt, String.format(
                "Actual Text '%s' does not contain expected Text '%s'", titleOrBodyText, expectedTxt));
    }


    //********************* generic methods to get dynamically created elements in tooltip like Buttons, inputs, checkboxes and deal with them on calling context

    /**
     * return element identified by locator chained with constructor locator
     *
     * @param childElementLocator - chained child locator
     * @param secsToTimeout       - secs to timeout
     * @return
     */
    public WebElement getElementFromTooltip(By childElementLocator, int secsToTimeout) throws Exception {
        WebElement childElement = null;
        childElement = getElementChainedByAndTime(tooltipLocator, childElementLocator, secsToTimeout);
        return childElement;
    }

    //********************* physical/structural method related to tooltip

    /**
     * click on outside of tooltip
     *
     * @param offsetElementInTooltip - usually closeBTN tooltip to be able to click outside modal based relative to this element
     * @param secsToTimeout
     */
    public void clickOutsideTooltip(By offsetElementInTooltip, int secsToTimeout) throws Exception {
        WebElement modalCloseBtn = null;
        modalCloseBtn = getElementChainedByAndTime(tooltipLocator, offsetElementInTooltip, secsToTimeout);
        common.clickOutsideElement(modalCloseBtn, 40, 0);
    }


    /**
     * scrollFromToolTip to an element provided and coming back
     *
     * @param elementToScrollTo - By element to Scroll to
     * @param secsToTimeOut
     * @throws Exception
     */
    public void scrollFromToolTip(By elementToScrollTo, int secsToTimeOut) throws Exception {
        WebElement scrollTo = findElementByAndTime(elementToScrollTo, AutomationData.WAIT_TIME_20S);
        WebElement tooltip = findElementByAndTime(tooltipLocator, AutomationData.WAIT_TIME_20S);
        scrollToElement(scrollTo);
        scrollToElement(tooltip);
    }

    /**
     * move cursor inside tooltip from constructor to chained element offsetElementInTooltip (ussually close button)
     *
     * @param offsetElementInTooltip - chained to constructor locator
     * @param secsToTimeout
     * @throws Exception
     */
    public void moveCursorInToolTipToTooltipElement(By offsetElementInTooltip, int secsToTimeout) throws Exception {
        WebElement tooltipCloseButton = getElementChainedByAndTime(tooltipLocator, offsetElementInTooltip, secsToTimeout);
        scrollToElement(tooltipCloseButton);
    }

    /**
     * assert if popover for tooltip is anchored to tooltip button
     *
     * @param tooltipTitle  chained to constructor locator
     * @param secsToTimeout
     * @throws Exception
     */
    public void assertPopoverIsAnchoredToToolTip(By tooltipTitle, int secsToTimeout) throws Exception {
        Boolean isAnchored = false;
        try {
            WebElement anchored = getElementChainedByAndTime(tooltipLocator, tooltipTitle, secsToTimeout);
            isAnchored = anchored instanceof WebElement;
        } catch (Exception e) {
            Logger.logAction(String.format("Element by locator : '%s' is not anchored to '%s'", tooltipTitle, tooltipLocator));
            isAnchored = false;
        }
        assertTrue(isAnchored, "Check tooltip popover is present on screen anchored to tooltip button");
    }

    @Override
    public String toString() {
        return "Tooltip{" +
                "tooltipLocator=" + tooltipLocator +
                '}';
    }
}

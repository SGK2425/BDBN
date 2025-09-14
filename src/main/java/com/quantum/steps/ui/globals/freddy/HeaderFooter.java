package com.quantum.steps.ui.globals.freddy;

import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;

import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class HeaderFooter extends PageObject_Base {
    private By headerFooterLocator;

    public HeaderFooter(By headerFooterLocator) {
        this.headerFooterLocator = headerFooterLocator;
    }

    /**
     * Click on element in the header - relative to header constructor
     *
     * @param elLocator
     * @param secsToTimeOut
     * @throws Exception
     */
    public void clickOnElementFromHeaderFooter(By elLocator, int secsToTimeOut) throws Exception {
        WebElement headerFooterElement = getElementFromHeaderFooter(elLocator, secsToTimeOut);
        headerFooterElement.click();
    }



    /**
     * Check if Header footer is displayed on screen
     *
     * @param secsToTimeOut
     * @return
     * @throws Exception
     */
    public Boolean isDisplayed(int secsToTimeOut) throws Exception {
        WebElement isHeaderDisplayed = findDisplayedElementFromElementsByAndTime(this.headerFooterLocator, secsToTimeOut);
        return isHeaderDisplayed.isDisplayed();
    }

    /**
     * check navigation url (wrapper)
     *
     * @param urlToNavigate
     * @throws Exception
     */
    public void verifyLinksNavigationFromHeaderFooter(String urlToNavigate) throws Exception {
        verifyLinkOnNewWindow(urlToNavigate);
    }

    /**
     * check navigation url same window (wrapper)
     *
     * @param urlToNavigate
     * @throws Exception
     */
    public void verifyLinksNavigationFromHeaderFooterSameWindowNoGoBack(String urlToNavigate) throws Exception {;
        Assert.assertTrue(isBrowserLinkContainsUrl(urlToNavigate),String.format("URL does not match %s", urlToNavigate));
    }

    /**
     * check navigation url (wrapper)
     *
     * @param urlToNavigate
     * @throws Exception
     */
    public void verifyLinksNavigationNewWindowFromHeaderFooter(String urlToNavigate) throws Exception {
        verifyLinkOnNewWindow(urlToNavigate);
    }

    /**
     * assert element in the header is present based on attribute - relative to header constructor
     *
     * @param elLocator
     * @param elAttribute
     * @param expectedValueForAttribute
     * @param secsToTimeOut
     * @param assertMessage
     * @throws Exception
     */
    public void assertAttrElementIsPresentInHeaderFooter(By elLocator, String elAttribute, String expectedValueForAttribute, int secsToTimeOut, String assertMessage) throws Exception {
        WebElement headerFooter = findDisplayedElementFromElementsByAndTime(this.headerFooterLocator, secsToTimeOut);
        List<WebElement> elToCheck = findElementsFromWebElement(headerFooter, elLocator);
        String elemAttributeValue = elToCheck.get(0).getAttribute(elAttribute);
        assertEquals(elemAttributeValue, expectedValueForAttribute, assertMessage);
    }

    /**
     * assert element in the header is present based on text - relative to header constructor
     *
     * @param elLocator
     * @param expectedText
     * @param secsToTimeOut
     * @param assertMessage
     * @throws Exception
     */
    public void assertTextElementIsPresentInHeaderFooter(By elLocator, String expectedText, int secsToTimeOut, String assertMessage) throws Exception {
        waitForAnElementPresenceToBeLocatedBy(this.headerFooterLocator, secsToTimeOut);
        List<WebElement> elToCheck = findElementsBy(new ByChained(this.headerFooterLocator, elLocator));
        Assert.assertTrue(elToCheck.size() > 0 ,String.format("'%s' and '%s' chained elements not found on the page",this.headerFooterLocator,elLocator));
        String elemText = elToCheck.get(0).getAttribute("innerText").trim();
        assertTrue(elemText.contains(expectedText.trim()), assertMessage);
    }

    /**
     * return element in the header - relative to header constructor
     *
     * @param elLocator
     * @param secsToTimeOut
     * @return
     * @throws Exception
     */
    public WebElement getElementFromHeaderFooter(By elLocator, int secsToTimeOut) throws Exception {
        WebElement headerFooter = findElementByAndTime(this.headerFooterLocator,secsToTimeOut);
        List<WebElement> elInHeader = findElementsFromWebElement(headerFooter, elLocator);
        if (elInHeader.size() > 0) {
            Logger.logComment(String.format("Element found with locator: %s",elLocator));
            return elInHeader.get(0);
        } else {
            Logger.logComment(String.format("Element not found with locator: %s",elLocator));
            return null;
        }
    }

    /**
     * return all elements in the header based on the By list of locators
     *
     * @param elLocators
     * @param secsToTimeOut
     * @return
     * @throws Exception
     */
    public List<WebElement> getAllByFromHeaderFooter(List<By> elLocators, int secsToTimeOut) throws Exception {
        WebElement headerFooter = findDisplayedElementFromElementsByAndTime(this.headerFooterLocator, secsToTimeOut);
        List<WebElement> elements = findByAllFromWebElement(headerFooter, elLocators);
        return elements;
    }

    /**
     * Navigate to Message Centre
     * @throws Exception
     */
    public void navigateToMessageCentre() throws Exception {
        WebElement inboxIcon = this.getElementFromHeaderFooter(GlobalsWeb.appHeaderInbox, AutomationData.WAIT_TIME_5S);
        common.scrollAndClickElement(inboxIcon);
    }

    @Override
    public String toString() {
        return "Header{" +
                "headerLocator=" + headerFooterLocator +
                '}';
    }
}

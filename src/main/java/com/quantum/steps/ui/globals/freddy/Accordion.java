package com.quantum.steps.ui.globals.freddy;

import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.List;

public class Accordion extends PageObject_Base {
    private By accordionLocator;
    private By accordionBody;
    private By accordionButton;
    private String isExpandedAttribute = "aria-expanded";
    private String isExpandedValue = "true";

    public Accordion(By accordionLocator, By accordionBody, By accordionButton) {
        this.accordionLocator = accordionLocator;
        this.accordionBody = accordionBody;
        this.accordionButton = accordionButton;
    }

    //**************** Accordion Functionality

    /**
     * Click on accordion
     *
     * @param secsToTimeout
     * @throws Exception
     */
    public void clickOnAccordion(int secsToTimeout) throws Exception {
        WebElement accordion = null;
        accordion = getElementChainedByAndTime(this.accordionLocator, this.accordionButton, secsToTimeout);
        accordion.click();
    }

    /**
     * return tru/false if accordion is expanded
     *
     * @param secsToTimeout
     * @return
     * @throws Exception
     */
    public Boolean isExpanded(int secsToTimeout) throws Exception {
        WebElement accordion = null;
        accordion = getElementChainedByAndTime(this.accordionLocator, this.accordionButton, secsToTimeout);
        String attrValueFromScreen = accordion.getAttribute(isExpandedAttribute);
        return attrValueFromScreen.contains(isExpandedValue);
    }

    /**
     * get accordion content depending on locator chained with parent passed in the method
     *
     * @param secsToTimeout - secs to Timeout
     * @return
     * @throws Exception
     */
    public String getAccordionContent(int secsToTimeout) throws Exception {
        WebElement body = null;
        String bodyText = "";
        body = getElementChainedByAndTime(this.accordionLocator, this.accordionBody, secsToTimeout);
        bodyText = body.getAttribute("innerText");
        return bodyText;
    }

    /**
     * get WebElement from Accordion depending on child locator chained with parent passed in the method
     *
     * @param childElementLocator - locator for child element chained to banner locator passed in constructor of this class
     * @param secsToTimeout       - secs to Timeout
     * @return
     * @throws Exception
     */
    public WebElement getElementFromAccordion(By childElementLocator, int secsToTimeout) throws Exception {
        WebElement childElement = null;
        childElement = getElementChainedByAndTime(this.accordionLocator, childElementLocator, secsToTimeout);
        return childElement;
    }

    /**
     * get WebElements from Accordion depending on child locator chained with parent passed in the method
     *
     * @param childElementLocator - locator for child element chained to banner locator passed in constructor of this class
     * @param secsToTimeout       - secs to Timeout
     * @return
     * @throws Exception
     */
    public List<WebElement> getElementsFromAccordion(By childElementLocator, int secsToTimeout) throws Exception {
        List<WebElement> childElement = null;
        childElement = getElementsChainedByAndTime(this.accordionLocator, childElementLocator, secsToTimeout);
        return childElement;
    }

    /**
     * Verifies text for title or Body in Banner for the child passed relative to text from constructor
     *
     * @param expectedTxt   - chained child locator text
     * @param secsToTimeout
     */
    public void verifyAccordionContainsTxtByPassedText(String expectedTxt, int secsToTimeout) throws Exception {
        WebElement accordion = null;
        String bodyText = "";
        accordion = findElementByAndTime(this.accordionLocator, secsToTimeout);
        bodyText = accordion.getAttribute("innerText");
        Assert.assertTrue(bodyText.contains(expectedTxt), String.format(
                "Actual Accordion Text '%s' does not contain expected Text '%s'", bodyText, expectedTxt));
    }

    @Override
    public String toString() {
        return "Accordion{" +
                "accordionLocator=" + accordionLocator +
                '}';
    }
}

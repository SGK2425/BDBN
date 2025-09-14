package com.quantum.steps.ui.globals.freddy;

import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class Banner extends PageObject_Base {

    private By bannerLocator;

    public Banner(By bannerLocator) {
        this.bannerLocator = bannerLocator;
    }

    //**************** Banner Functionality

    /**
     * get banner title or contents depending on child locator chained with parent passed in the method
     *
     * @param childLocator  - locator for Tile or content chained to banner locator passed in constructor of this class
     * @param secsToTimeout - secs to Timeout
     * @return
     * @throws Exception
     */
    public String getBannerTitleOrContent(By childLocator, int secsToTimeout) throws Exception {
        WebElement headerOrBody = null;
        String headerOrBodyText = "";
        headerOrBody = getElementChainedByAndTime(bannerLocator, childLocator, secsToTimeout);
        headerOrBodyText = headerOrBody.getText();
        return headerOrBodyText;
    }

    /**
     * get WebElement from Banner depending on child locator chained with parent passed in the method
     *
     * @param childElementLocator - locator for child element chained to banner locator passed in constructor of this class
     * @param secsToTimeout       - secs to Timeout
     * @return
     * @throws Exception
     */
    public WebElement getElementFromBanner(By childElementLocator, int secsToTimeout) throws Exception {
        WebElement childElement = null;
        childElement = getElementChainedByAndTime(bannerLocator, childElementLocator, secsToTimeout);
        return childElement;
    }

    /**
     * Check if attribute for an existing element, child locator chained with parent banner from constructor, contains expected text
     *
     * @param iconBannerClass       - locator for icon in the banner. Ussually class but can ne aby By locator
     * @param attributeForElement   - attribute that needs to be checked. Usually class
     * @param expectedToBeContained - expected text to be contained in the attribute
     * @param secsToTimeout
     * @return
     * @throws Exception
     */
    public Boolean isBannerType(By iconBannerClass, String attributeForElement, String expectedToBeContained, int secsToTimeout) throws Exception {
        WebElement childElement = null;
        Boolean isPresent = false;
        childElement = getElementChainedByAndTime(bannerLocator, iconBannerClass, secsToTimeout);
        isPresent = childElement.getAttribute(attributeForElement).contains(expectedToBeContained);
        return isPresent;
    }

    /**
     * Verifies text for title or Body in Banner for the child passed relative to text from constructor
     *
     * @param expectedTxt   - chained child locator text
     * @param secsToTimeout
     */
    public void verifyBannerContainsTxtByPassedText(String expectedTxt, int secsToTimeout) throws Exception {
        WebElement titleOrBodyBanner = null;
        String titleOrBodyText = "";
        titleOrBodyBanner = getElementChainedByAndTime(bannerLocator, By.xpath(String.format(".//*[contains(text(),'%s')]", expectedTxt)), secsToTimeout);
        titleOrBodyText = titleOrBodyBanner.getText();
        Assert.assertTrue(titleOrBodyText.contains(expectedTxt), String.format(
                "Actual Banner Text '%s' does not contain expected Text '%s'", titleOrBodyText, expectedTxt));
    }

    @Override
    public String toString() {
        return "Banner{" +
                "bannerLocator=" + bannerLocator +
                '}';
    }
}

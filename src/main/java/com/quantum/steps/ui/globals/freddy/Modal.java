package com.quantum.steps.ui.globals.freddy;

import com.quantum.steps.AutomationData;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.List;

public class Modal extends PageObject_Base {
    private final By modalWindowLocator;

    public Modal(By modalWindowLocator) {
        this.modalWindowLocator = modalWindowLocator;
    }

    public By getModalWindowLocator() {
        return modalWindowLocator;
    }

    //********************* functional methods for Modal

    /**
     * It will return true or false if modal is open using locator passed in constructor
     *
     * @param secsToTimeout - Secs to timeout.
     * @return
     */
    public Boolean isModalOpen(int secsToTimeout) throws Exception {
        Boolean isVisible = false;
        isVisible = isElementExistsOnScreenBy(getModalWindowLocator(), secsToTimeout);
        return isVisible;
    }

    /**
     * It will click on the modal close button
     *
     * @param childLocator  - modal close btn locator relative to modal locator (chained child locator)
     * @param secsToTimeout
     */
    public void clickOnModalCloseBtn(By childLocator, int secsToTimeout) throws Exception {
        WebElement modalCloseBtn = null;
        modalCloseBtn = getElementChainedByAndTime(getModalWindowLocator(), childLocator, secsToTimeout);
        modalCloseBtn.click();
    }

    /**
     * check if modal identified with locator passed in constructor is closed
     *
     * @param secsToTimeout - secs to wait for timeout
     * @return
     */
    public Boolean verifyModalIsClosed(int secsToTimeout) throws Exception {
        Boolean isVisible = false;
        isVisible = isElementExistsOnScreenBy(getModalWindowLocator(), secsToTimeout);
        return isVisible;
    }

    /**
     * return text for title or Body of modal for the child locator passed relative to locator from constructor
     *
     * @param titleOrBodyLocator - chained child locator
     * @param secsToTimeout
     * @return
     */
    public String getModalTileOrBodyText(By titleOrBodyLocator, int secsToTimeout) throws Exception {
        WebElement titleOrBodyModal = null;
        String titleOrBodyText = "";
        titleOrBodyModal = getElementChainedByAndTime(getModalWindowLocator(), titleOrBodyLocator, secsToTimeout);
        titleOrBodyText = titleOrBodyModal.getAttribute("innerText");
        return titleOrBodyText;
    }

    /**
     * Verifies text for title or Body in modal for the child passed relative to text from constructor
     *
     * @param expectedTxt   - chained child locator text
     * @param secsToTimeout
     */
    public void verifyModalContainsTxtByPassedText(String expectedTxt, int secsToTimeout) throws Exception {
        WebElement titleOrBodyModal = null;
        String titleOrBodyText = "";
        titleOrBodyModal = getElementChainedByAndTime(getModalWindowLocator(), By.xpath(String.format(".//*[contains(text(),'%s')]", expectedTxt)), secsToTimeout);
        titleOrBodyText = titleOrBodyModal.getAttribute("innerText");
        Assert.assertTrue(titleOrBodyText.contains(expectedTxt),String.format(
                "Actual Modal Text '%s' does not contain expected Text '%s'", titleOrBodyText, expectedTxt));
    }


    //********************* generic methods to get dynamically created elements in Modal like Buttons, inputs, checkboxes and deal with them on calling context

    /**
     * return element identified by text with constructor locator
     *
     * @param text - text
     * @return
     */
    public WebElement getElementByExactText(String text, boolean isDisplayed) throws Exception {
        return getElementByInnerText(text, isDisplayed, AutomationData.WAIT_TIME_10S);
    }

    /**
     * return element identified by text with constructor locator
     *
     * @param text - text
     * @param secsToTimeout       - secs to timeout
     * @return
     */
    public WebElement getElementByExactText(String text, boolean isDisplayed, int secsToTimeout) throws Exception {
        return getElementFromModal(By.xpath(String.format(".//*[text()=\"%s\")]]", text.trim())), secsToTimeout, isDisplayed);
    }

    /**
     * return element identified by text with constructor locator
     *
     * @param text - text
     * @return
     */
    public WebElement getElementByInnerText(String text, boolean isDisplayed) throws Exception {
        return getElementByInnerText(text, isDisplayed, AutomationData.WAIT_TIME_10S);
    }

    /**
     * return element identified by text with constructor locator
     *
     * @param text - text
     * @param secsToTimeout       - secs to timeout
     * @return
     */
    public WebElement getElementByInnerText(String text, boolean isDisplayed, int secsToTimeout) throws Exception {
        return getElementFromModal(By.xpath(String.format(".//*[text()[contains(., \"%s\")]]", text.trim())), secsToTimeout, isDisplayed);
    }

    /**
     * Verify Contained Text
     * @param text
     * @throws Exception
     */
    public void verifyContainedText(String text) throws Exception {
        verifyContainedText(text, true);
    }

    /**
     * Verify Contained Text
     * @param text
     * @param matchCase
     * @throws Exception
     */
    public void verifyContainedText(String text, boolean matchCase) throws Exception {
        verifyElementText(this.modalWindowLocator, text, matchCase);
    }

    /**
     * Verify Contained Text
     * @param textCollection
     * @throws Exception
     */
    public void verifyContainedText(String[] textCollection) throws Exception {
        verifyContainedText(textCollection, true);
    }

    /**
     * Verify Contained Text
     * @param textCollection
     * @param matchCase
     * @throws Exception
     */
    public void verifyContainedText(String[] textCollection, boolean matchCase) throws Exception {
        for (String text: textCollection) {
            verifyElementText(this.modalWindowLocator, text, matchCase);
        }
    }

    /**
     * return element identified by locator chained with constructor locator
     *
     * @param childElementLocator - chained child locator
     * @return
     */
    public WebElement getElementFromModal(By childElementLocator) throws Exception {
        return getElementFromModal(childElementLocator, AutomationData.WAIT_TIME_10S);
    }

    /**
     * return element identified by locator chained with constructor locator
     * @param childElementLocator - chained child locator
     * @param isDisplayed
     * @return
     * @throws Exception
     */
    public WebElement getElementFromModal(By childElementLocator, boolean isDisplayed) throws Exception {
        return getElementFromModal(childElementLocator, AutomationData.WAIT_TIME_10S, isDisplayed);
    }

    /**
     * return element identified by locator chained with constructor locator
     *
     * @param childElementLocator - chained child locator
     * @param secsToTimeout       - secs to timeout
     * @return
     */
    public WebElement getElementFromModal(By childElementLocator, int secsToTimeout) throws Exception {
        return getElementFromModal(childElementLocator, secsToTimeout, true);
    }

    /**
     * return element identified by locator chained with constructor locator
     *
     * @param childElementLocator - chained child locator
     * @param secsToTimeout       - secs to timeout
     * @param isDisplayed
     * @return
     * @throws Exception
     */
    public WebElement getElementFromModal(By childElementLocator, int secsToTimeout, boolean isDisplayed) throws Exception {
        WebElement childElement = null;
        childElement = getElementChainedByAndTime(getModalWindowLocator(), childElementLocator, secsToTimeout, isDisplayed);
        return childElement;
    }

    /**
     * return elements identified by children locator chained with constructor locator
     *
     * @param childrenElementsLocator - chained children locator
     * @param secsToTimeout           - secs to timeout
     * @return
     */
    public List<WebElement> getElementsFromModal(By childrenElementsLocator, int secsToTimeout) throws Exception {
        List<WebElement> childrenElements = null;
        childrenElements = getElementsChainedByAndTime(getModalWindowLocator(), childrenElementsLocator, secsToTimeout);
        return childrenElements;
    }

    //********************* physical/structural method related to Modal

    /**
     * click on outside of modal
     *
     * @param offsetElementInModal - usually closeBTN modal to be able to click outside modal based relative to this element
     * @param secsToTimeout
     */
    public void clickOutsideModal(By offsetElementInModal, int secsToTimeout) throws Exception {
        WebElement modalCloseBtn = null;
        modalCloseBtn = getElementChainedByAndTime(getModalWindowLocator(), offsetElementInModal, secsToTimeout);
        common.clickOutsideElement(modalCloseBtn, 70, 0);
    }

    /**
     * Get All Content of Modal
     * @return
     * @throws Exception
     */
    public String getContent() throws Exception {
        if (this.isModalOpen(AutomationData.WAIT_TIME_20S)) {
            return replaceNBSP(findElementBy(this.modalWindowLocator).getText());
        }

        return "";
    }

    @Override
    public String toString() {
        return "Modal{" +
                "modalWindowLocator=" + getModalWindowLocator() +
                '}';
    }
}

package com.quantum.steps.ui.globals.freddy;

import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import java.util.List;

import static org.testng.Assert.assertTrue;

public class ElementInLineErrors extends PageObject_Base {
    private By parentInputElement;

    public ElementInLineErrors(By parentInputElement) {
        this.parentInputElement = parentInputElement;
    }

    //********************* functional methods for In Line Errors

    /**
     * Check elements anchored to an parent element (InLine Errors)
     *
     * @param childElement    - lines expected to be anchored to element (input element from constructor)
     * @param numbersExpected - expected number of lines
     * @param childrenText    - list of String message expected
     * @param secsToTimeOut   - secs to wait for errors to be present
     * @param assertMessage   - assertion error message
     * @throws Exception
     */
    public void assertInLineErrors(By childElement, int numbersExpected, List<String> childrenText, int secsToTimeOut, String assertMessage) throws Exception {
        common.checkAnchoredElementsToParent(this.parentInputElement, childElement, numbersExpected, childrenText,
                secsToTimeOut, String.format("Validate if errors lines are '%s' and text expected is '%s'", numbersExpected, assertMessage));
    }


    /**
     * Check elements anchored to an parent element (InLine Errors) for a List of FR characters provided
     *
     * @param childElement     - fdc inline error By element (relative xpath
     * @param numbersExpected  - numbers of errors expected to be displayed
     * @param childrenText     - text to be displayed
     * @param secsToTimeOut
     * @param assertMessage    - assert message to be displayed in log
     * @param inputToEnterText - input element under fdc input (relative xpath)
     * @throws Exception
     */
    public void assertInLineErrorsFRCharacters(By childElement, int numbersExpected, List<String> childrenText, int secsToTimeOut,
                                               String assertMessage, List<String> frenchCharactersList,
                                               By inputToEnterText) throws Exception {
        frenchCharactersList.forEach(frString -> {
            try {
                this.sendTextToInput(inputToEnterText, frString, secsToTimeOut);
                this.assertInLineErrors(childElement, numbersExpected, childrenText, secsToTimeOut, assertMessage);
                this.wipeOutText(inputToEnterText, secsToTimeOut);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

    }


    /**
     * Enter a text into inputElement(chained with element from constructor)
     *
     * @param textToEnter
     * @param secsToTimeOut
     * @throws Exception
     */
    public void sendTextToInput(By inputToEnterText, String textToEnter, int secsToTimeOut) throws Exception {
        WebElement input = getElementChainedByAndTime(this.parentInputElement, inputToEnterText, secsToTimeOut);
        if (input.getText().length() > 0) {
            input.clear();
        }
        input.click();
        Thread.sleep(1000);
        for (char c : textToEnter.toCharArray()) {
            input.sendKeys(String.valueOf(c));
        }
        hideKeyboard();
    }

    /**
     * remove from inputElement(chained with element from constructor)
     *
     * @param inputToEnterText
     * @param secsToTimeOut
     * @throws Exception
     */
    public void wipeOutText(By inputToEnterText, int secsToTimeOut) throws Exception {
        WebElement input = getElementChainedByAndTime(this.parentInputElement, inputToEnterText, secsToTimeOut);
        input.click();
        String inputText = input.getAttribute("value");
        inputText.codePoints().forEach(c -> input.sendKeys(Keys.BACK_SPACE));
    }

    /**
     * send tab to input element
     *
     * @param secsToTimeOut
     * @param inputToTab    - input element to tab off
     * @throws Exception
     */
    public void sendTab(By inputToTab, int secsToTimeOut) throws Exception {
        if (isMobileDevice()) {
           return;
        } else {
            WebElement input = getElementChainedByAndTime(this.parentInputElement, inputToTab, secsToTimeOut);
            input.sendKeys(Keys.TAB);
        }
    }
    //********************* generic methods to get dynamically created elements in

    /**
     * return element identified by locator chained with constructor locator
     *
     * @param childElementLocator - chained child locator
     * @param secsToTimeout       - secs to timeout
     * @return
     */
    public WebElement getElementFromInLineErrors(By childElementLocator, int secsToTimeout) throws Exception {
        WebElement childElement = null;
        childElement = getElementChainedByAndTime(this.parentInputElement, childElementLocator, secsToTimeout);
        return childElement;
    }

    /**
     * return elements identified by children locator chained with constructor locator
     *
     * @param childrenElementsLocator - chained children locator
     * @param secsToTimeout           - secs to timeout
     * @return
     */
    public List<WebElement> getElementsFromInlineError(By childrenElementsLocator, int secsToTimeout) throws Exception {
        List<WebElement> childrenElements = null;
        childrenElements = getElementsChainedByAndTime(this.parentInputElement, childrenElementsLocator, secsToTimeout);
        return childrenElements;
    }

    //********************* physical/structural method related to In Line Errors

    /**
     * Check if Helper text is under InLine Error
     *
     * @param firstSiblingForHelper - locator for first Inline error relative to helper text
     * @param textForSibling        - textForSibling element to match
     * @param secsToWait
     * @throws Exception
     */
    public void assertHelperUnderInline(By firstSiblingForHelper, String textForSibling, int secsToWait) throws Exception {
        Boolean isUnderInLine = false;
        try {
            WebElement helperSibling = getElementChainedByAndTime(this.parentInputElement, firstSiblingForHelper, secsToWait);
            isUnderInLine = (helperSibling instanceof WebElement && helperSibling.getText().equals(textForSibling));
        } catch (Exception e) {
            Logger.logAction(String.format("Error received when looking for error messages"));
            isUnderInLine = false;
        }
        assertTrue(isUnderInLine, "Check if helper message in under inline error for input with helper message");
    }

    @Override
    public String toString() {
        return "ElementInLineErrors{" +
                "parentInputElement=" + parentInputElement +
                '}';
    }
}

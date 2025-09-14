package com.quantum.steps.ui.globals.freddy;

import com.quantum.locale.LocaleBase;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.List;

public class Stepper extends PageObject_Base {
    private int totalSteps;

    public Stepper(int totalSteps) {
        this.totalSteps = totalSteps;
    }

    /**
     * Verify the Label of the Stepper (e.g. Enter details)
     *
     * @param currentStep - Step on which Label needs to be verified
     * @param labelBy     - Locator for the label
     * @param stepTitles  - Expected Title
     */
    public void verifySteppersLabelOnStepX(int currentStep, By labelBy, String[] stepTitles) throws Exception {
        Assert.assertTrue(currentStep <= stepTitles.length, String.format("Titles '%s' not defined for Current Step '%s' ", stepTitles.toString(), currentStep));
        Logger.logComment(String.format("Verify step title '%s' on step '%s'", stepTitles[currentStep - 1], currentStep));
        validateLabelTextBy(labelBy, stepTitles[currentStep - 1]);
    }

    /**
     * Verify the Stepper Text (e.g. Step 1 of 4 -)
     *
     * @param currentStep         - Step on which Label needs to be verified
     * @param labelBy             - Locator for the label
     * @param stepProgressBarText - Expected Txt
     */
    public void verifyStepperTextOnStepX(int currentStep, By labelBy, String stepProgressBarText) throws Exception {
        String expectedText;
        String expectedTextWithOtherDash;

        if (LocaleBase.isFrench()) {
            expectedText = String.format(stepProgressBarText, currentStep, totalSteps, '–');
            expectedTextWithOtherDash = String.format(stepProgressBarText, currentStep, totalSteps, '–');
        } else {
            expectedText = String.format(stepProgressBarText, currentStep, totalSteps, '-');
            expectedTextWithOtherDash = String.format(stepProgressBarText, currentStep, totalSteps, '–');
        }
        try {
            Logger.logComment(String.format("Verify step text '%s' on step '%s' with expected dash.", expectedText, currentStep));
            //The below step is needed to catch a throwable exception
            //If Wait is removed retry with second - RETRY is not happening as we Assert in Validated Step
            waitForElementToLoadBy(By.xpath("//*[contains(text(), '" + expectedText + "')]"), AutomationData.WAIT_TIME_20S);
            validateLabelTextBy(labelBy, expectedText);
        } catch (Exception ex) {
            Logger.logComment(String.format("Verify step text '%s' on step '%s' with other dash.", expectedTextWithOtherDash, currentStep));
            waitForElementToLoadBy(By.xpath("//*[contains(text(), '" + expectedTextWithOtherDash + "')]"), AutomationData.WAIT_TIME_20S);
            validateLabelTextBy(labelBy, expectedTextWithOtherDash);
        }
    }

    /**
     * Verify the Progress Bar status on Stepper
     *
     * @param currentStep                     - Step on which Label needs to be verified
     * @param takeoverProgressBarIndicatorsBy - Locator for the Progress Bar
     */
    public void verifyStepperProgressBarOnStepX(int currentStep, By takeoverProgressBarIndicatorsBy) throws Exception {
        Logger.logComment(String.format("Verify progress bar on step '%s'.", currentStep));
        boolean completeCssTillCurrentStep = true, incompleteCssFromCurrentStepTillEnd = true;

        List<WebElement> progressBarIndicators = findElementsBy(takeoverProgressBarIndicatorsBy);
        if (progressBarIndicators.size() != totalSteps) {
            Assert.fail("Stepper do not have complete progress bar indicators.");
            return;
        }

        for (int i = 0; i < totalSteps - 1; i++) {
            if (i <= currentStep - 1) {
                WebElement progressBarIndicator = progressBarIndicators.get(i);
                if (!progressBarIndicator.getAttribute("class").contains("complete")) {
                    completeCssTillCurrentStep = false;
                    break;
                }
            } else {
                WebElement progressBarIndicator = progressBarIndicators.get(i);
                if (!progressBarIndicator.getAttribute("class").contains("incomplete")) {
                    incompleteCssFromCurrentStepTillEnd = false;
                    break;
                }
            }
        }

        Assert.assertTrue(completeCssTillCurrentStep && incompleteCssFromCurrentStepTillEnd,
                "Stepper do not show correct progress bar indicators.");
    }

    /**
     * Private Method to compare values used within this class
     *
     * @param by           - Actual Element Locator
     * @param expectedText - Expected Txt
     */
    private void validateLabelTextBy(By by, String expectedText) throws Exception {
        WebElement label = findElementBy(by);
        scrollToElement(label);
        Assert.assertEquals(replaceNBSP(label.getText()).trim().toLowerCase(), replaceNBSP(expectedText).trim().toLowerCase(),
                String.format("Actual Text '%s' does not contain expected Text '%s'", label.getText(), expectedText));
    }
}

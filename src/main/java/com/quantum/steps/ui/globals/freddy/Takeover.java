package com.quantum.steps.ui.globals.freddy;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Modal;
import com.quantum.steps.ui.globals.freddy.Stepper;
import org.apache.commons.lang.StringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class Takeover extends Modal {
    private int totalSteps;
    private Stepper stepper;

    /**
     * Takeover Constructor
     *
     * @param modalWindowLocator
     * @param totalSteps
     */
    public Takeover(By modalWindowLocator, int totalSteps) {
        super(modalWindowLocator);
        this.totalSteps = totalSteps;
        this.stepper = new Stepper(totalSteps);
    }

    /**
     * Verify Takeover Header
     *
     * @param headerLocator
     * @param header
     * @throws Exception
     */
    public void verifyTakeoverHeader(By headerLocator, String header) throws Exception {
        validateLabelTextBy(headerLocator, header);
    }

    /**
     * Verify Step Label on Step X
     * (Enter details/Check details/Confirmation)
     *
     * @param currentStep
     * @param labelBy
     * @param stepperLabels
     * @throws Exception
     */
    public void verifyStepLabelOnStepX(int currentStep, By labelBy, String[] stepperLabels) throws Exception {
        if (currentStep > 0)
            stepper.verifySteppersLabelOnStepX(currentStep, new ByChained(this.getModalWindowLocator(), labelBy), stepperLabels);
    }

    /**
     * Verify Step Text on Step X
     * Step y of z - (Step 1/2/3 of 3 -)
     *
     * @param currentStep
     * @param labelBy
     * @param stepProgressBarText
     * @throws Exception
     */
    public void verifyStepTextOnStepX(int currentStep, By labelBy, String stepProgressBarText) throws Exception {
        if (currentStep > 0)
            stepper.verifyStepperTextOnStepX(currentStep, new ByChained(this.getModalWindowLocator(), labelBy), stepProgressBarText);
    }

    /**
     * Verify Progress Bar on Step X
     *
     * @param currentStep
     * @param takeoverProgressBarIndicatorsBy
     * @throws Exception
     */
    public void verifyProgressBarOnStepX(int currentStep, By takeoverProgressBarIndicatorsBy) throws Exception {
        if (currentStep > 0)
            stepper.verifyStepperProgressBarOnStepX(currentStep, new ByChained(this.getModalWindowLocator(), takeoverProgressBarIndicatorsBy));
    }

    /**
     * Verify Exit Butt on On Step X
     * Mostly available on all steps except last step (Exit/Cancel)
     *
     * @param currentStep
     * @param takeoverExitButtonBy
     * @param exitButtonText
     * @throws Exception
     */
    public void verifyExitButtonOnStepX(int currentStep, By takeoverExitButtonBy, String exitButtonText) throws Exception {
        Logger.logAction(String.format("Verify exit button text on step '%s'.", currentStep));
        switch (currentStep) {
            case 0:
            case 1:
            case 2:
                validateLabelTextBy(takeoverExitButtonBy, exitButtonText);
                break;
            case 3:
                break;
        }
    }

    /**
     * Verify Exit Butt on On Step X
     * Mostly available on all steps except last step (Exit/Cancel)
     *
     * @param currentStep
     * @param exitButtonBys
     * @param exitButtonText
     * @throws Exception
     */
    public void verifyExitButtonOnStepX(int currentStep, By[] exitButtonBys, String[] exitButtonText, boolean hasStepZero) throws Exception {
        if(currentStep != this.totalSteps) {
            if (!hasStepZero)
                currentStep = currentStep - 1;

            verifyExitButtonOnStepX(currentStep, exitButtonBys[currentStep], exitButtonText[currentStep]);
        }
    }

    /**
     * Verify Primary Button on Step X
     * Available on all steps (Continue/Submit/All Done)
     *
     * @param currentStep
     * @param takeoverPrimaryButtonBy
     * @param continueButtonText
     * @param submitButtonRequestLimit
     * @param closeButtonText
     * @throws Exception
     */
    public void verifyPrimaryButtonOnStepX(int currentStep,
                                           By takeoverPrimaryButtonBy,
                                           String continueButtonText,
                                           String submitButtonRequestLimit,
                                           String closeButtonText) throws Exception {
        verifyPrimaryButtonOnStepX(currentStep,
                new By[]{
                        takeoverPrimaryButtonBy,
                        takeoverPrimaryButtonBy,
                        takeoverPrimaryButtonBy
                },
                new String[]{
                        continueButtonText,
                        submitButtonRequestLimit,
                        closeButtonText
                },
                false);
    }

    /**
     * Verify Primary Button on Step X
     * Available on all steps (Continue/Submit/All Done)
     *
     * @param currentStep
     * @param primaryButtonBys
     * @param buttonText
     * @param hasStepZero
     * @throws Exception
     */
    public void verifyPrimaryButtonOnStepX(int currentStep,
                                           By[] primaryButtonBys,
                                           String[] buttonText,
                                           boolean hasStepZero) throws Exception {
        Logger.logAction(String.format("Verify primary button text on step '%s'.", currentStep));
        if (!hasStepZero)
            currentStep = currentStep - 1;

        validateLabelTextBy(primaryButtonBys[currentStep], buttonText[currentStep]);
    }

    /**
     * Verify Print on Step X
     * Available on last step only
     *
     * @param currentStep
     * @param takeoverPrintButtonBy
     * @throws Exception
     */
    public void verifyPrintOnStepX(int currentStep, By takeoverPrintButtonBy) throws Exception {
        Logger.logAction(String.format("Verify print button text on step '%s'.", currentStep));
        if (currentStep == 3)
            validateLabelTextBy(takeoverPrintButtonBy, LocaleWeb.TakeoverThreeSteps.printButtonText);
    }

    /**
     * Verify Reference Number on Step X
     * Available on last step only
     *
     * @param currentStep
     * @param referenceNumberLabelBy
     * @throws Exception
     */
    public void verifyReferenceNumberOnStepX(int currentStep, By referenceNumberLabelBy) throws Exception {
        verifyReferenceNumberOnStepX(currentStep, referenceNumberLabelBy, LocaleWeb.TakeoverThreeSteps.referenceNumberText);
    }

    /**
     * Verify Reference Number on Step X
     * Available on last step only
     *
     * @param currentStep
     * @param referenceNumberLabelBy
     * @param referenceNumberText
     * @throws Exception
     */
    public void verifyReferenceNumberOnStepX(int currentStep, By referenceNumberLabelBy, String referenceNumberText) throws Exception {
        Logger.logAction(String.format("Verify reference number on step '%s'.", currentStep));
        if (currentStep == this.totalSteps) {
            validateLabelTextContainsBy(referenceNumberLabelBy, referenceNumberText);

            String referenceNumber = common.getNumbersOrEmptyValueFromString(getLabelText(referenceNumberLabelBy), 1000);
            assertTrue(referenceNumber != "" && StringUtils.isNumeric(referenceNumber), "The reference number is not correct.");
        }
    }

    /**
     * Verify Edit Button on Step X
     * Available on 2nd step only
     *
     * @param currentStep
     * @param takeoverEditButtonBy
     * @param editButtonText
     * @throws Exception
     */
    public void verifyEditButtonOnStepX(int currentStep, By takeoverEditButtonBy, String editButtonText) throws Exception {
        Logger.logAction(String.format("Verify edit button text on step '%s'.", currentStep));
        if (currentStep == 2)
            validateLabelTextBy(takeoverEditButtonBy, editButtonText);
    }

    /**
     * Verify Confirm Cancellation Header
     * (Are you sure you want to leave?)
     *
     * @param takeoverConfirmCancellationHeaderBy
     * @param confirmCancellationHeader
     * @throws Exception
     */
    public void verifyConfirmCancellationHeader(By takeoverConfirmCancellationHeaderBy, String confirmCancellationHeader) throws Exception {
        validateLabelTextBy(takeoverConfirmCancellationHeaderBy, confirmCancellationHeader, true);
    }

    /**
     * Verify Confirm Cancellation Instructions
     * (You'll lose your progress if you do.)
     *
     * @param takeoverConfirmCancellationInstructionsBy
     * @param confirmCancellationInstructions
     * @throws Exception
     */
    public void verifyConfirmCancellationInstructions(By takeoverConfirmCancellationInstructionsBy, String confirmCancellationInstructions) throws Exception {
        validateLabelTextBy(takeoverConfirmCancellationInstructionsBy, confirmCancellationInstructions, true);
    }

    /**
     * Verify Confirm Cancellation Leave Button
     * (LEAVE)
     *
     * @param takeoverConfirmCancellationLeaveButtonBy
     * @param confirmCancellationLeaveButtonText
     * @throws Exception
     */
    public void verifyConfirmCancellationLeaveButton(By takeoverConfirmCancellationLeaveButtonBy, String confirmCancellationLeaveButtonText) throws Exception {
        validateLabelTextBy(takeoverConfirmCancellationLeaveButtonBy, confirmCancellationLeaveButtonText, true);
    }

    /**
     * Verify Confirm Cancellation Stay Button
     * (STAY)
     *
     * @param takeoverConfirmCancellationStayButtonBy
     * @param confirmCancellationStayButtonText
     * @throws Exception
     */
    public void verifyConfirmCancellationStayButton(By takeoverConfirmCancellationStayButtonBy, String confirmCancellationStayButtonText) throws Exception {
        validateLabelTextBy(takeoverConfirmCancellationStayButtonBy, confirmCancellationStayButtonText, true);
    }

    /**
     * Click on Exit Button
     *
     * @throws Exception
     */
    public void clickOnExitButton() throws Exception {
        clickOnExitButton(GlobalsWeb.takeoverExitButtonBy);
    }

    /**
     * Click on Exit Button
     *
     * @param by
     * @throws Exception
     */
    public void clickOnExitButton(By by) throws Exception {
        common.scrollAndClickElement(new ByChained(this.getModalWindowLocator(), by));
    }

    /**
     * Click on Primary Button
     *
     * @throws Exception
     */
    public void clickOnPrimaryButton() throws Exception {
        clickOnPrimaryButton(GlobalsWeb.takeoverPrimaryButtonBy);
    }

    /**
     * Click on Primary Button
     *
     * @param by
     * @throws Exception
     */
    public void clickOnPrimaryButton(By by) throws Exception {
        common.scrollAndClickElement(new ByChained(this.getModalWindowLocator(), by));
    }

    /**
     * Click on Leave Button
     *
     * @throws Exception
     */
    public void clickOnLeaveButton() throws Exception {
        clickOnLeaveButton(GlobalsWeb.takeoverConfirmCancellationLeaveButtonBy);
    }

    /**
     * Click on Leave Button
     *
     * @param by
     * @throws Exception
     */
    public void clickOnLeaveButton(By by) throws Exception {
        common.scrollAndClickElement(by);
    }

    /**
     * Click on Stay Button
     *
     * @throws Exception
     */
    public void clickOnStayButton() throws Exception {
        clickOnStayButton(GlobalsWeb.takeoverConfirmCancellationStayButtonBy);
    }

    /**
     * Click on Stay Button
     *
     * @param by
     * @throws Exception
     */
    public void clickOnStayButton(By by) throws Exception {
        common.scrollAndClickElement(by);
    }

    /**
     * Click on Edit Button
     *
     * @throws Exception
     */
    public void clickOnEditButton() throws Exception {
        clickOnEditButton(GlobalsWeb.takeoverEditButtonBy);
    }

    /**
     * Click on Edit Button
     *
     * @param by
     * @throws Exception
     */
    public void clickOnEditButton(By by) throws Exception {
        common.scrollAndClickElement(new ByChained(this.getModalWindowLocator(), by));
    }

    /**
     * Exit Takeover in any Case
     *
     * @throws Exception
     */
    public void exitInAnyCase() throws Exception {
        exitInAnyCase(GlobalsWeb.takeoverConfirmCancellationLeaveButtonBy,
                GlobalsWeb.takeoverExitButtonBy,
                GlobalsWeb.takeoverPrimaryButtonBy);
    }

    /**
     * Exit Takeover in any Case
     *
     * @param takeoverConfirmCancellationLeaveButtonBy
     * @param takeoverExitButtonBy
     * @param takeoverPrimaryButtonBy
     * @throws Exception
     */
    public void exitInAnyCase(By takeoverConfirmCancellationLeaveButtonBy,
                              By takeoverExitButtonBy,
                              By takeoverPrimaryButtonBy) throws Exception {
        if (isModalOpen(AutomationData.WAIT_TIME_20S)) {
            // Check if the leave exit buttons already displayed
            if (isElementExistsOnScreenBy(takeoverConfirmCancellationLeaveButtonBy)) {
                Logger.logComment("The takeover leave exit buttons already displayed.");
                common.scrollAndClickElement(takeoverConfirmCancellationLeaveButtonBy);

                return;
            }

            if (isElementExistsInDomBy(new ByChained(this.getModalWindowLocator(), takeoverExitButtonBy))) {
                try {
                    Logger.logComment("Closing takeover on step 1 or 2 using exit button.");
                    common.scrollAndClickElement(new ByChained(this.getModalWindowLocator(), takeoverExitButtonBy));

                    if (isElementExistsOnScreenBy(takeoverConfirmCancellationLeaveButtonBy)) {
                        Logger.logComment("Closing takeover on step 1 or 2 using leave button after clicking exit button.");
                        common.scrollAndClickElement(takeoverConfirmCancellationLeaveButtonBy);
                    }
                }
               catch (Exception ex)
               {
                   Logger.logComment(ex.getMessage());
                   Logger.logComment("The Exit button is not clickable because of the previous step dom is present.");

                   return;
               }
            } else {
                Logger.logComment("Clicking primary button to close takeover on step 3 either in case of exception or in case of server error.");
                if (isElementExistsOnScreenBy(new ByChained(this.getModalWindowLocator(), takeoverPrimaryButtonBy))) {
                    common.scrollAndClickElement(new ByChained(this.getModalWindowLocator(), takeoverPrimaryButtonBy));
                }
            }

            if (isModalOpen(AutomationData.WAIT_TIME_10S))
                Logger.logComment("The takeover is still open and it must be closed.");
        }
    }

    /**
     * Validate Label Text
     *
     * @param by
     * @param expectedText
     * @throws Exception
     */
    private void validateLabelTextBy(By by, String expectedText) throws Exception {
        validateLabelTextBy(by, expectedText, false);
    }

    /**
     * Validate Label Text
     *
     * @param by
     * @param expectedText
     * @param isNotChainedElement
     * @throws Exception
     */
    private void validateLabelTextBy(By by, String expectedText, boolean isNotChainedElement) throws Exception {
        WebElement label;
        if (isNotChainedElement)
            label = findElementBy(by);
        else
            label = findElementBy(new ByChained(this.getModalWindowLocator(), by));

        scrollToElement(label);
        assertTrue(label.getText().trim().toLowerCase().contains(expectedText.trim().toLowerCase()),
                String.format("Actual Text '%s' does not contain expected Text '%s'", label.getText(), expectedText));
    }

    /**
     * Validate Label Text
     *
     * @param by
     * @param expectedText
     * @throws Exception
     */
    private void validateLabelTextContainsBy(By by, String expectedText) throws Exception {
        verifyElementText(new ByChained(this.getModalWindowLocator(), by), expectedText);
    }

    /**
     * Get Label Text
     *
     * @param by
     * @return
     * @throws Exception
     */
    private String getLabelText(By by) throws Exception {
        WebElement label = findElementBy(new ByChained(this.getModalWindowLocator(), by));
        scrollToElement(label);

        return replaceNBSP(label.getText());
    }
}
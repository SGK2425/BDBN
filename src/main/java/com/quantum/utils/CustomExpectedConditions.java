package com.quantum.utils;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Helper class
 * Custom Expected conditions
 */
public class CustomExpectedConditions {

    private final WebDriverWait wait;
    private By eLocator;

    /**
     * function to determine when table is in top oh the viewport
     *
     * @param driver
     * @param secsToTimeOut
     */
    public CustomExpectedConditions(WebDriver driver, int secsToTimeOut) {
        this.wait = new WebDriverWait(driver, secsToTimeOut);
    }

    public void waitForElementToBeOnViewportWithOffset(By eLocator, int offsetY, Boolean boolValue) {
        wait.until(evaluateToBeOnTopBy(eLocator, offsetY, boolValue));
    }

    private ExpectedCondition<Boolean> evaluateToBeOnTopBy(By eLocator, int offsetY, Boolean boolValue) {
        return new ExpectedCondition<Boolean>() {
            @NullableDecl
            @Override
            public Boolean apply(@NullableDecl WebDriver webDriver) {
                Boolean isWhereShouldBe = false;
                int top = webDriver.findElements(eLocator).get(0).getLocation().getY();
                if (top - offsetY == 0) {
                    isWhereShouldBe = true;
                } else {
                    isWhereShouldBe = false;
                }
                return isWhereShouldBe == boolValue;
            }
        };
    }

}
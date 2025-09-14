package com.quantum.steps.ui.globals.freddy;

import org.openqa.selenium.By;
import org.openqa.selenium.support.pagefactory.ByChained;

public class InputLocatorProvider {
    private By fdcLocator;
    private By formFieldLocator;
    private By formFieldInteractiveElementLocator;
    private By formFieldLabelLocator;
    private By formFieldErrorLabelLocator;
    private By formFieldInfoLocator;

    /**
     * Default constructor accepts fdc container id.
     *
     * @param id of the fdc container
     */
    public InputLocatorProvider(String id) {
        this(id, ControlType.Input);
    }

    /**
     * Constructor accepts fdc container id and useAsChildLocator.
     *
     * @param id
     * @param parentLocator
     */
    public InputLocatorProvider(String id, By parentLocator) {
        this(id, ControlType.Input, parentLocator);
    }

    /**
     * Constructor accepts fdc container id and the control type.
     *
     * @param id          of the fdc container
     * @param controlType input, dropdown etc.
     */
    public InputLocatorProvider(String id, ControlType controlType) {
        this(id, controlType, null);
    }

    /**
     * Constructor accepts fdc container id ,control type and useAsChildLocator.
     *
     * @param id
     * @param controlType
     * @param parentLocator
     */
    public InputLocatorProvider(String id, ControlType controlType, By parentLocator) {
        String childLocator = "";
        if (parentLocator != null)
            childLocator = ".";

        String containerBase = String.format("%s//*[contains(local-name(), 'fdc') and contains(@id, '%s')]", childLocator, id);
        By formFieldLocatorBy = By.xpath(String.format("%s//%s", containerBase, controlType.toString()));
        By formFieldInteractiveElementLocatorBy = By.xpath(String.format("%s//%s", containerBase, controlType.toString()));
        By formFieldLabelLocatorBy = By.xpath(String.format("%s//label[contains(@class, 'form-field__label')]", containerBase));
        By formFieldErrorLabelLocatorBy = By.xpath(String.format("%s//fdc-inline-error/span", containerBase));
        By formFieldInfoLocatorBy = By.xpath(String.format("%s//span[contains(@class, 'input-helper-text')]", containerBase));

        switch (controlType) {
            case CurrencyInput:
                formFieldLocatorBy = By.xpath(String.format("%s//div[not(@hidden) and @class='input-container']//%s", containerBase, controlType.toString()));
                break;
            case RadioGroup:
                formFieldInteractiveElementLocatorBy = By.xpath(String.format("%s//%s", containerBase, "label"));
                break;
            case DatePicker:
                formFieldInteractiveElementLocatorBy = By.xpath(String.format("%s//%s", containerBase, "button[contains(@class, 'icon-button medium widget-trigger')]"));
                break;
            default:
                formFieldInteractiveElementLocatorBy = By.xpath(String.format("%s//%s", containerBase, controlType.toString()));
                break;
        }

        if (parentLocator != null) {
            this.fdcLocator = new ByChained(parentLocator, By.xpath(containerBase));
            this.formFieldLocator = new ByChained(parentLocator, formFieldLocatorBy);
            this.setFormFieldInteractiveElementLocator(new ByChained(parentLocator, formFieldInteractiveElementLocatorBy));
            this.formFieldLabelLocator = new ByChained(parentLocator, formFieldLabelLocatorBy);
            this.formFieldErrorLabelLocator = new ByChained(parentLocator, formFieldErrorLabelLocatorBy);
            this.formFieldInfoLocator = new ByChained(parentLocator, formFieldInfoLocatorBy);
        } else {
            this.fdcLocator = By.xpath(containerBase);
            this.formFieldLocator = formFieldLocatorBy;
            this.setFormFieldInteractiveElementLocator(formFieldInteractiveElementLocatorBy);
            this.formFieldLabelLocator = formFieldLabelLocatorBy;
            this.formFieldErrorLabelLocator = formFieldErrorLabelLocatorBy;
            this.formFieldInfoLocator = formFieldInfoLocatorBy;
        }
    }

    /**
     * Get form field locator
     *
     * @return form field locator
     */
    public By getFormFieldLocator() {
        return this.formFieldLocator;
    }

    /**
     * Get form field label locator
     *
     * @return form field label locator
     */
    public By getFieldLabelLocator() {
        return this.formFieldLabelLocator;
    }

    /**
     * Get form field error label locator
     *
     * @return form field error label locator
     */
    public By getFieldErrorLabelLocator() {
        return this.formFieldErrorLabelLocator;
    }

    /**
     * Get form field info label locator
     *
     * @return form field info label locator
     */
    public By getFieldInfoLocator() {
        return this.formFieldInfoLocator;
    }

    public By getFormFieldInteractiveElementLocator() {
        return formFieldInteractiveElementLocator;
    }

    public void setFormFieldInteractiveElementLocator(By formFieldInteractiveElementLocator) {
        this.formFieldInteractiveElementLocator = formFieldInteractiveElementLocator;
    }

    public By getFdcLocator() {
        return fdcLocator;
    }

    /**
     * Control type enum which has input, select etc
     */
    public enum ControlType {
        Input("input"),
        Dropdown("select"),
        TextArea("textarea"),
        RadioGroup("input"),
        CurrencyInput("input"),
        DatePicker("input");

        private final String name;

        private ControlType(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return name;
        }
    }
}

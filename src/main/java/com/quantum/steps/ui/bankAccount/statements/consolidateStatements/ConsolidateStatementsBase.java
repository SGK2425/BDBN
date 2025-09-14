package com.quantum.steps.ui.bankAccount.statements.consolidateStatements;

import com.quantum.interfaces.ConsolidateStatementsInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.transactions.ConsolidateStatementsTransaction;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.InputLocatorProvider;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.apache.commons.lang.StringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;

import java.util.List;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public abstract class ConsolidateStatementsBase extends PageObject_Base implements ConsolidateStatementsInterface {
    public static final By consolidateStatementTakeoverBy = By.xpath("//fdc-takeover//div[@class='takeover']");
    public Takeover takeover = new Takeover(consolidateStatementTakeoverBy, 3);
    private static By selectAllCheckBoxInputBy = By.xpath(".//div[contains(@class, 'parent-checkbox')]//input");
    private static By selectAllCheckBoxLabelBy = By.xpath(".//div[contains(@class, 'parent-checkbox')]//label");
    private static By accountsCheckBoxInputListBy = By.xpath(".//ul[contains(@class, 'checkboxes')]//input");
    private static By accountsCheckBoxLabelListBy = By.xpath(".//ul[contains(@class,'checkboxes')]//label[contains(@class,'checkbox-layout')][2]/span");

    private static By mainAccountToolTipIconOpenBy = By.xpath(".//fdc-popover//span[contains(@class, 'icon') and contains(@class, 'information')]");
    private static By mainAccountToolTipIconCloseBy = By.xpath(".//fdc-popover//span[contains(@class, 'icon') and contains(@class, 'close')]");

    public InputLocatorProvider mainAccount = new InputLocatorProvider("consolidate-statement-step-1main-account-dropdown",
            InputLocatorProvider.ControlType.Dropdown,
            this.takeover.getModalWindowLocator());

    private static By step3PrintButtonBy = By.id("consolidate-statement-step-3--print-button-link");
    private static By step3ReferenceNumberLabelBy = By.id("consolidate-statement-step-3-reference-number");


    @Override
    public void verifyTakeoverOnStepX(int currentStep) throws Exception {
        //Verify TakeOver Header
        takeover.verifyTakeoverHeader(GlobalsWeb.takeoverHeaderBy, LocaleWeb.ConsolidateStatements.header);
        //Verify Stepper Label
        takeover.verifyStepLabelOnStepX(currentStep,
                GlobalsWeb.stepperTitleBy,
                new String[]{
                        LocaleWeb.TakeoverThreeSteps.stepOneProgressBarTitle,
                        LocaleWeb.TakeoverThreeSteps.stepTwoProgressBarTitle,
                        LocaleWeb.TakeoverThreeSteps.stepThreeProgressBarTitle
                });
        //Verify Stepper's Label
        takeover.verifyStepTextOnStepX(currentStep, GlobalsWeb.stepperProgressBarTextBy, LocaleWeb.TakeoverThreeSteps.stepProgressBarText);
        //Verify the Progress Bar
        takeover.verifyProgressBarOnStepX(currentStep, GlobalsWeb.stepperProgressBarIndicatorsBy);
        //Verify Exit Button is present
        takeover.verifyExitButtonOnStepX(currentStep, GlobalsWeb.takeoverExitButtonBy, LocaleWeb.TakeoverThreeSteps.exitButtonText);
        //Verify Primary Button is present
        takeover.verifyPrimaryButtonOnStepX(currentStep,
                GlobalsWeb.takeoverPrimaryButtonBy,
                LocaleWeb.ConsolidateStatements.step1PrimaryButton,
                LocaleWeb.ConsolidateStatements.step2PrimaryButton,
                LocaleWeb.ConsolidateStatements.step3PrimaryButton);
        //Verify Print Button is present
        takeover.verifyPrintOnStepX(currentStep, step3PrintButtonBy);
        //Verify Print Button is present
        takeover.verifyReferenceNumberOnStepX(currentStep, step3ReferenceNumberLabelBy, LocaleWeb.ConsolidateStatements.step3ReferenceNumber);
    }

    @Override
    public void verifyUserIsOnTakeoverStepX(int currentStep) throws Exception {
        takeover.verifyStepTextOnStepX(currentStep, GlobalsWeb.stepperProgressBarTextBy, LocaleWeb.TakeoverThreeSteps.stepProgressBarText);
    }

    @Override
    public void clickOnTakeoverPrimaryButton() throws Exception {
        takeover.clickOnPrimaryButton();
    }

    @Override
    public void clickOnTakeoverExitButton() throws Exception {
        takeover.clickOnExitButton();
    }

    @Override
    public void clickOnTakeoverEditButton() throws Exception {
        takeover.clickOnEditButton();
    }

    @Override
    public void verifyConfirmCancellationComponents() throws Exception {
        takeover.verifyConfirmCancellationHeader(
                GlobalsWeb.takeoverConfirmCancellationHeaderBy,
                LocaleWeb.TakeoverThreeSteps.confirmCancellationHeader);
        takeover.verifyConfirmCancellationInstructions(
                GlobalsWeb.takeoverConfirmCancellationInstructionsBy,
                LocaleWeb.TakeoverThreeSteps.confirmCancellationInstructions);
        takeover.verifyConfirmCancellationLeaveButton(
                GlobalsWeb.takeoverConfirmCancellationLeaveButtonBy,
                LocaleWeb.TakeoverThreeSteps.confirmCancellationLeaveButtonText);
        takeover.verifyConfirmCancellationStayButton(
                GlobalsWeb.takeoverConfirmCancellationStayButtonBy,
                LocaleWeb.TakeoverThreeSteps.confirmCancellationStayButtonText);
    }

    @Override
    public void clickOnTakeoverStayButton() throws Exception {
        takeover.clickOnStayButton();
    }

    @Override
    public void clickOnTakeoverLeaveButton() throws Exception {
        takeover.clickOnLeaveButton();
    }

    @Override
    public void verifyInitialView() throws Exception {
        verifyInitialState();
    }

    @Override
    public void initiateConsolidateStatements(String optionSelected) throws Exception {
        initiateData(optionSelected);
    }

    @Override
    public void verifyFormComponents() throws Exception {
        verifyComponents();
    }

    @Override
    public void userEntersValidDataToForm() throws Exception {
        fillData();
    }

    @Override
    public void verifyDetailsBasedOnDataProvidedByUser() throws Exception {
        verifyDetails();
    }

    @Override
    public void verifyConfirmationDetails() throws Exception {
        verifyConfirmation();
    }

    @Override
    public void verifyConfirmationReferenceNumber() throws Exception {
        verifyReferenceNumber();
    }

    @Override
    public void verifyRequiredFieldValidation() throws Exception {
        verifyRequiredFields();
    }

    @Override
    public void verifyFormDataStillPersists() throws Exception {
        verifyFormDataPersistence();
    }

    @Override
    public void resetFormComponents() throws Exception {
        resetForm();
    }

    /**
     * Reset Form
     *
     * @throws Exception
     */
    private void resetForm() throws Exception {
        WebElement checkAllInput = findElementBy(new ByChained(this.takeover.getModalWindowLocator(), selectAllCheckBoxInputBy));
        By checkAllLabel = new ByChained(this.takeover.getModalWindowLocator(), selectAllCheckBoxLabelBy);

        if (checkAllInput.getAttribute("aria-checked").toLowerCase().equals("true")) {
            common.scrollAndClickElement(checkAllLabel);

            Thread.sleep(2000); // Wait wor javascript to update checkbox list
            if (checkAllInput.getAttribute("aria-checked").toLowerCase().equals("true")) {
                common.scrollAndClickElement(checkAllLabel);
            }
        }
    }

    /**
     * Verify Required Fields
     *
     * @throws Exception
     */
    private void verifyRequiredFields() throws Exception {
        takeover.getElementByInnerText(LocaleWeb.ConsolidateStatements.selectAccountRequiredFieldError, false);
        common.scrollAndClickElement(new ByChained(this.takeover.getModalWindowLocator(), selectAllCheckBoxLabelBy));
        takeover.clickOnPrimaryButton();
        takeover.getElementByInnerText(LocaleWeb.ConsolidateStatements.mainAccountRequiredFieldError, false);
    }

    /**
     * Verify Form Data Persistence
     *
     * @throws Exception
     */
    private void verifyFormDataPersistence() throws Exception {
        for (String account : consolidateStatementsTransaction.getConsolidateStatementsData().getSelectedAccountsName()) {
            verifyElementAttributeText(
                    getCheckBoxByAsSibling(account),
                    "aria-checked", "true", false);
        }

        switch (consolidateStatementsTransaction.getConsolidateStatementsData().getAccountsSelectedOption()) {
            case All:
                verifyElementAttributeText(selectAllCheckBoxInputBy, "aria-checked", "true", false);
                break;
            case Individual:


                if (!StringUtils.isEmpty(consolidateStatementsTransaction.getConsolidateStatementsData().getDeSelectedAccountName())) {
                    verifyElementAttributeText(
                            getCheckBoxByAsSibling(consolidateStatementsTransaction.getConsolidateStatementsData().getDeSelectedAccountName()),
                            "aria-checked", "false", false);

                    verifyElementAttributeText(selectAllCheckBoxInputBy, "aria-checked", "mixed", false);
                }
                else {
                    verifyElementAttributeText(selectAllCheckBoxInputBy, "aria-checked", "true", false);
                }
                break;
            default:
                throw new Exception("The payment type is expected.");
        }
    }

    /**
     * Verify Initial State
     *
     * @throws Exception
     */
    private void verifyInitialState() throws Exception {
        assertFalse(checkCheckboxCheckedStatus(new ByChained(this.takeover.getModalWindowLocator(), selectAllCheckBoxInputBy)),
                String.format("Checkbox %s must not be checked.", new ByChained(this.takeover.getModalWindowLocator(), selectAllCheckBoxInputBy)));

        for (WebElement checkBox : findElementsBy(new ByChained(this.takeover.getModalWindowLocator(), accountsCheckBoxInputListBy))) {
            assertFalse(checkCheckboxCheckedStatus(checkBox), "Checkbox must not be checked.");
        }

        assertTrue(
                getDropdownSelectedOptionText(mainAccount.getFormFieldLocator())
                        .contains(LocaleWeb.ConsolidateStatements.mainAccountDefaultValue),
                String.format("Actual Text '%s' does not contain expected Text '%s'",
                        getDropdownSelectedOptionText(mainAccount.getFormFieldLocator()),
                        LocaleWeb.ConsolidateStatements.mainAccountDefaultValue));
    }

    /**
     * Verify Confirmation on Step 3
     *
     * @throws Exception
     */
    public void verifyConfirmation() throws Exception {
        takeover.getElementByInnerText(LocaleWeb.ConsolidateStatements.step3Header, false);
        takeover.getElementByInnerText(LocaleWeb.ConsolidateStatements.step3SubHeader, false);
        takeover.getElementByInnerText(LocaleWeb.ConsolidateStatements.step3SelectedAccounts, false);
        takeover.getElementByInnerText(LocaleWeb.ConsolidateStatements.step3MainAccount, false);
        for (String account : consolidateStatementsTransaction.getConsolidateStatementsData().getSelectedAccountsName()) {
            takeover.getElementByInnerText(account, false);
        }
        takeover.getElementByInnerText(consolidateStatementsTransaction.getConsolidateStatementsData().getMainAccountName(), false);
    }

    /**
     * Verify Confirmation on Step 3
     *
     * @throws Exception
     */
    public void verifyReferenceNumber() throws Exception {
        waitForElementToLoadBy(step3ReferenceNumberLabelBy, AutomationData.WAIT_TIME_5S);

        consolidateStatementsTransaction.getConsolidateStatementsData().setReferenceNumber(
                common.getNumbersOrEmptyValueFromString(
                        replaceNBSP(findElementBy(step3ReferenceNumberLabelBy).getText()), 1000));

        assertTrue(consolidateStatementsTransaction.getConsolidateStatementsData().getReferenceNumber() != ""
                        && StringUtils.isNumeric(consolidateStatementsTransaction.getConsolidateStatementsData().getReferenceNumber()),
                "The reference number is not correct.");
    }

    /**
     * Verify Details on Step 2
     *
     * @throws Exception
     */
    private void verifyDetails() throws Exception {
        takeover.getElementByInnerText(LocaleWeb.ConsolidateStatements.step2Header, false);
        takeover.getElementByInnerText(LocaleWeb.ConsolidateStatements.step2Body, false);
        takeover.getElementByInnerText(LocaleWeb.ConsolidateStatements.step2SelectedAccounts, false);
        takeover.getElementByInnerText(LocaleWeb.ConsolidateStatements.step2MainAccount, false);
        for (String account : consolidateStatementsTransaction.getConsolidateStatementsData().getSelectedAccountsName()) {
            takeover.getElementByInnerText(account, false);
        }
        takeover.getElementByInnerText(consolidateStatementsTransaction.getConsolidateStatementsData().getMainAccountName(), false);
    }

    /**
     * Verify All Form Components Are Present
     *
     * @throws Exception
     */
    private void verifyComponents() throws Exception {
        takeover.getElementByInnerText(LocaleWeb.ConsolidateStatements.intro, false);
        takeover.getElementByInnerText(LocaleWeb.ConsolidateStatements.feesDescription, false);
        takeover.getElementByInnerText(LocaleWeb.ConsolidateStatements.mandatoryFieldsMessage, false);
        takeover.getElementByInnerText(LocaleWeb.ConsolidateStatements.title, false);
        takeover.getElementByInnerText(LocaleWeb.ConsolidateStatements.selectAll, false);

        verifyElementExist(new ByChained(this.takeover.getModalWindowLocator(), selectAllCheckBoxInputBy));
        verifyElementText(mainAccount.getFieldLabelLocator(), LocaleWeb.ConsolidateStatements.mainAccount);
        verifyElementExist(mainAccount.getFormFieldLocator());

        common.scrollAndClickElement(new ByChained(this.takeover.getModalWindowLocator(), mainAccountToolTipIconOpenBy));
        takeover.getElementByInnerText(LocaleWeb.ConsolidateStatements.mainAccountToolTip, false);
        waitForElementToLoadBy(new ByChained(this.takeover.getModalWindowLocator(), mainAccountToolTipIconCloseBy), AutomationData.WAIT_TIME_5S);
        common.scrollAndClickElement(new ByChained(this.takeover.getModalWindowLocator(), mainAccountToolTipIconCloseBy));
        assertFalse(
                isElementExistsOnScreenBy(new ByChained(this.takeover.getModalWindowLocator(), mainAccountToolTipIconCloseBy)),
                "Tool tip must be closed."
        );
    }

    /**
     * Fill Data To Form On Step 1 Based On Option Selected
     *
     * @throws Exception
     */
    private void fillData() throws Exception {
        switch (consolidateStatementsTransaction.getConsolidateStatementsData().getAccountsSelectedOption()) {
            case All:
                //Select All
                common.scrollAndClickElement(new ByChained(this.takeover.getModalWindowLocator(), selectAllCheckBoxLabelBy));
                break;
            case Individual:
                //Select All
                common.scrollAndClickElement(new ByChained(this.takeover.getModalWindowLocator(), selectAllCheckBoxLabelBy));
                if (!StringUtils.isEmpty(consolidateStatementsTransaction.getConsolidateStatementsData().getDeSelectedAccountName())) {
                    common.scrollAndClickElement(getCheckBoxClickableLabel(consolidateStatementsTransaction.getConsolidateStatementsData().getDeSelectedAccountName()));
                }
                break;
            default:
                throw new Exception("The payment type is expected.");
        }

        Thread.sleep(4000); // Wait wor javascript to update dropdown list
        clickElement(mainAccount.getFormFieldLocator());
        selectDropdownByVisibleText(
                mainAccount.getFormFieldLocator(),
                consolidateStatementsTransaction.getConsolidateStatementsData().getMainAccountName(), true);
    }

    /**
     * Initiate The Data Transfer Object Based On Payment Type Selected
     *
     * @param optionSelected
     * @throws Exception
     */
    private void initiateData(String optionSelected) throws Exception {
        consolidateStatementsTransaction.setConsolidateStatementsData(new ConsolidateStatementsTransaction.ConsolidateStatementsData(optionSelected));

        List<WebElement> list = findElementsBy(new ByChained(this.takeover.getModalWindowLocator(), accountsCheckBoxLabelListBy));
        int listCount = list.size();

        if (listCount < 2)
            throw new Exception(
                    String.format("Minimum 2 Accounts are required to initiate the request. Seems like there is just %s account data issue.",
                            listCount));

        switch (consolidateStatementsTransaction.getConsolidateStatementsData().getAccountsSelectedOption()) {
            case All:
                break;
            case Individual:
                if (listCount > 2) {
                    int deselectAccount = getRandomNumber(0, listCount - 1);
                    consolidateStatementsTransaction.getConsolidateStatementsData().setDeSelectedAccountName(list.get(deselectAccount).getText());
                    list.remove(deselectAccount);
                }
                break;
            default:
                throw new Exception("The consolidate statements options is expected.");
        }

        for (WebElement element : list) {
            consolidateStatementsTransaction.getConsolidateStatementsData().getSelectedAccountsName().add(element.getText());
        }

        listCount = list.size();

        consolidateStatementsTransaction.getConsolidateStatementsData().setMainAccountName(consolidateStatementsTransaction.getConsolidateStatementsData().getSelectedAccountsName().get(getRandomNumber(0, listCount - 1)));
    }

    /**
     * Get Check Box By As Sibling
     *
     * @param card
     * @return
     * @throws Exception
     */
    private By getCheckBoxByAsSibling(String card) throws Exception {
        return new ByChained(this.takeover.getModalWindowLocator(),
                By.xpath(String.format(".//ul[contains(@class, 'checkboxes')]//span[contains(text(), '%s')]//parent::label//parent::div//input", card)));
    }

    /**
     * Get Check Box Clickable Label
     *
     * @param card
     * @return
     * @throws Exception
     */
    private By getCheckBoxClickableLabel(String card) throws Exception {
        return new ByChained(this.takeover.getModalWindowLocator(),
                By.xpath(String.format(".//ul[contains(@class, 'checkboxes')]//span[contains(text(), '%s')]//parent::label", card)));
    }
}
package com.quantum.steps.ui.emt.autoDeposit.list;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.qmetry.qaf.automation.step.QAFTestStepProvider;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.Table;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

/**
 * @author Created by Dilpreet Badwal on 2nd March 2018
 * Class to validate existing Manage AD list components
 */

@QAFTestStepProvider
public class AutoDepositListSteps extends PageObject_Base {

    /**
     * Verify the Empty AD Registration screen for all text and content on screen. We do not verify Icon images.
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Empty state of Manage Autodeposit Registration screen")
    public void verifyEmptyADRegistrationScreen() throws Exception {
        Logger.logAction("Verifying Empty Autodeposit Registration screen");
        autoDepositList.verifyEmptyAutoDepositList();
    }

    /**
     * Verify the Empty AD Registration screen and Interact with screen by selecting +, Register Now button and navigating back from
     * AD Registration form
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Empty state of Manage Autodeposit Registration screen and user interactions")
    public void verifyEmptyADRegistrationScreenAndInteraction() throws Exception {
        autoDepositList.verifyEmptyADRegistrationScreenAndInteraction();
    }

    /**
     * Select 'Register Now' button
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select 'Register Now' button and Navigate to Autodeposit Registration form")
    public void selectRegisterADButton() throws Exception {
        Logger.logAction("Select - Register now button on AD registration form");
        autoDepositList.selectRegisterADButton();
    }

    /**
     * Select + button
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select Plus button and Navigate to Autodeposit Registration form")
    public void selectPlusButtonToRegister() throws Exception {
        Logger.logAction("Selecting the + button to invoke AD Registration flow");
        autoDepositList.selectPlusButtonToRegister();
    }

    /**
     * Select + button, and trigger max registrations banner error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Max Autodeposit Registrations Error")
    public void selectPlusButtonAndTriggerMaxRegistrationsError() throws Exception {
        Logger.logAction("Selecting the + button to trigger max registrations error");
        autoDepositList.selectPlusButtonAndTriggerMaxRegistrationsError();
    }

    /**
     * Verify that Pending Auto Deposit Registrations are available in list
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Pending Auto Deposit Registration available in list")
    public void verifyPendingAutoDepositRegistrationAvailableInList() throws Exception {
        Logger.logAction("Verify if Pending Auto Deposit Registrations are available in list");
        autoDepositList.verifyPendingAutoDepositRegistrationAvailableInList();

    }

    /**
     * Delete all pending auto deposit registrations
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Delete all Auto Deposit Registrations")
    public void deleteAllAutoDepositRegistration() throws Exception {
        autoDepositList.deleteAllAutoDepositRegistration();
    }

    /**
     * Verify Columns in Manage Auto Deposit Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Columns in Manage Auto Deposit Table")
    public void verifyColumnOnManageAutoDepositTable() throws Exception {
        autoDepositList.verifyColumnsManageAutoDepositTable();
    }

    /**
     * Check Default Sorting on Manage Auto Deposit Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Default sorting for Manage Auto Deposit Table")
    public void verifyDefaultSortingManageAutoDepositTable() throws Exception {
        autoDepositList.verifyDefaultSortingForManageAutoDepositTable();
    }

    /**
     * Check Ascending Sorting for Email Address
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Email Address on Manage Auto Deposit Table")
    public void verifyAscSortOnEmailOnManageAutoDepositTable() throws Exception {
        common.columnSorting(AutoDepositListWeb.manageAutoDepositTableXpath, AutoDepositListWeb.manageAutoDepositPaginationSectionXpath, LocaleWeb.AutoDeposit.emailAddressHdrLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for Email Address
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Email Address on Manage Auto Deposit Table")
    public void verifyDscSortOnEmailManageAutoDepositTable() throws Exception {
        common.columnSorting(AutoDepositListWeb.manageAutoDepositTableXpath, AutoDepositListWeb.manageAutoDepositPaginationSectionXpath, LocaleWeb.AutoDeposit.emailAddressHdrLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Check Ascending Sorting for Account on Manage Auto Deposit Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Account on Manage Auto Deposit Table")
    public void verifyAscSortAccountOnManageAutoDepositTable() throws Exception {
        common.columnSorting(AutoDepositListWeb.manageAutoDepositTableXpath, AutoDepositListWeb.manageAutoDepositPaginationSectionXpath, LocaleWeb.AutoDeposit.accountHdrLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for Account on Manage Auto Deposit Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Account on Manage Auto Deposit Table")
    public void verifyDscSortAccountOnManageAutoDepositTable() throws Exception {
        common.columnSorting(AutoDepositListWeb.manageAutoDepositTableXpath, AutoDepositListWeb.manageAutoDepositPaginationSectionXpath, LocaleWeb.AutoDeposit.accountHdrLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Check Ascending Sorting for Status on Manage Auto Deposit Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Status on Manage Auto Deposit Table")
    public void verifyAscSortStatusOnManageAutoDepositTable() throws Exception {
        common.firstValueColumnSorting(AutoDepositListWeb.manageAutoDepositTableXpath, AutoDepositListWeb.manageAutoDepositPaginationSectionXpath, LocaleWeb.AutoDeposit.statusHdrLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for Status on Manage Auto Deposit Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Status on Manage Auto Deposit Table")
    public void verifyDscSortStatusOnManageAutoDepositTable() throws Exception {
        common.columnSorting(AutoDepositListWeb.manageAutoDepositTableXpath, AutoDepositListWeb.manageAutoDepositPaginationSectionXpath, LocaleWeb.AutoDeposit.statusHdrLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Verify AutoDeposit Details on Manage Auto Deposit Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify AutoDeposit Details on Manage Auto Deposit Table")
    public void verifyAutoDepositDetailsOnManageAutoDepositTable() throws Exception {
        autoDepositList.searchAndVerifyAllAutoDepositDetails();
    }

    /**
     * Click on Add Email Button on Manage Auto Deposit Tab
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Add Email Button on Manage Auto Deposit Tab")
    public void clickOnAddEmailButtonOnAutoDepositTab() throws Exception {
        autoDepositList.clickOnAddEmailButton();
    }

    /**
     * Wait for the AutoDeposit list to load
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Wait for the AutoDeposit list to load")
    public void waitForTheAutoDepositListToLoad() throws Exception {
        autoDepositList.waitForManageAutoDepositListScreen();
    }

    /**
     * Verify Newly added AutoDeposit on Manage Auto Deposit Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Newly added AutoDeposit on Manage Auto Deposit Table")
    public void verifyNewADOnManageAutoDepositTable() throws Exception {
        autoDepositList.verifyPendingADForSessionOnAutoDepositList();
    }

    /**
     * Verify edited utoDeposit on Manage Auto Deposit Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify edited AutoDeposit on Manage Auto Deposit Table")
    public void verifyEditedADOnManageAutoDepositTable() throws Exception {
        autoDepositList.verifyEditedADForSessionOnAutoDepositList();
    }

    /**
     * Delete AutoDeposit from Details Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Delete AutoDeposit from Details Page")
    public void clickOnDeleteButtonOnDetailsPage() throws Exception {
        autoDepositList.clickOnDeleteButton();
        autoDepositList.verifyAutoDepositDeleteBanner();
        autoDepositList.clickOnDeleteButtonOnBanner();
    }

    /**
     * Click Delete and Cancel on AutoDeposit from Details Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click Delete and Click on Keep on AutoDeposit from Details Page")
    public void clickOnDeleteAndKeepButtonOnDetailsPage() throws Exception {
        autoDepositList.clickOnDeleteButton();
        autoDepositList.verifyAutoDepositDeleteBanner();
        autoDepositList.clickOnKeepButtonOnBanner();
    }

    /**
     * Verify Deleted AutoDeposit not seen on Manage Auto Deposit Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Deleted AutoDeposit not seen on Manage Auto Deposit Table")
    public void verifyDeletedADNotSeenOnATable() throws Exception {
        Logger.logComment("Verify Deleted AutoDeposit not seen on Manage Auto Deposit Table");
        autoDepositList.verifyDeletedADNotSeenOnAutoDepositList();
    }

    /**
     * Search a Registered Record on List
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Search a Registered Record on List and Click on Details")
    public void searchARegisteredRecordOnList() throws Exception {
        autoDepositList.searchRegisteredAutoDepositClickOnDetails();
    }

    /**
     * Click on EDIT on Details Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on EDIT on Details Page")
    public void clickOnEditButtonOnDetailsPage() throws Exception {
        autoDepositList.clickOnEDITButton();
    }

    /**
     * Click on Manage AutoDeposit breadcrumb link on Details Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Manage AutoDeposit breadcrumb link on Details Page")
    public void clickOnManageADBreadcrumbLink() throws Exception {
        autoDepositList.clickOnManageADBreadCrumb();
    }

    /**
     * Verify No Account To credit Auto Deposit Table Empty State
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify No Account To credit Auto Deposit Table Empty State")
    public void verifyNoAccountToCreditADTableEmptyState() throws Exception {
        autoDepositList.verifyNoAccountEmptyStateAutoDepositTable();
    }

    /**
     * Verify 'No Account to Credit' Error Banner on Manage AutoDeposit Tab
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify 'No Account to Credit' Error Banner on Manage AutoDeposit Tab")
    public void verifyNoAccountToCreditErrorBannerOnADTab() throws Exception {
        Logger.logAction("Verify 'No Account to Credit' Error Banner on Manage AutoDeposit Tab");
        autoDepositList.verifyNoAccountToCreditErrorBannerOnManageAD();
    }

    /**
     * Verify 'AutoDeposit already removed' Error Banner on AutoDeposit Details
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify 'AutoDeposit already removed' Error Banner on AutoDeposit Details")
    public void verifyADAlreadyRemovedErrorBanner() throws Exception {
        Logger.logAction("Verify 'AutoDeposit already removed' Error Banner on AutoDeposit Details");
        autoDepositList.verifyAutoDepositAlreadyRemovedErr();
    }

}

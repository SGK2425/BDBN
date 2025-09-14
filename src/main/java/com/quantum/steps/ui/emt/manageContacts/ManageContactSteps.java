/**
 * Manage Contact steps to be used by feature files / scripts to be defined in here. Created by Vivek Gupta - 16th Nov 2021
 */
package com.quantum.steps.ui.emt.manageContacts;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.Table;
import cucumber.api.java.en.When;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;

import java.util.List;

public class ManageContactSteps extends PageObject_Base {

    public static final By manageContactsTableXpath = By.xpath("//app-emt-manage-recipients//table[contains(@id,'fdc-table')]");
    public static final By manageContactsPaginationSectionXpath = By.xpath("//app-emt-manage-recipients//fdc-pagination");

    /**
     * Verify Columns in Manage Contacts Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Columns in Manage Contacts Table")
    public void verifyColumnOnManageContactsTable() throws Exception {
        manageContacts.verifyColumnsManageContactsTable();
    }

    /**
     * Click on Manage Contacts Tab on ETransfer
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Manage Contacts Tab on ETransfer")
    public void clickOnManageContactsTab() throws Exception {
        manageContacts.clickOnManageContactsTab();
    }

    /**
     * Check Default Sorting for Manage Contacts Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Default sorting for Manage Contacts table")
    public void verifyDefaultSortingManageContactsTable() throws Exception {
        manageContacts.verifyDefaultSortingForManageContactsTable();
    }

    /**
     * Check Ascending Sorting for Contact Column on Manage Contacts
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Contact on Manage Contacts table")
    public void verifyAscSortContactOnManageContactTable() throws Exception {
        common.columnSorting(manageContactsTableXpath, manageContactsPaginationSectionXpath, LocaleWeb.ETransfer.contactLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for Contact Column on Manage Contacts
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Contact on Manage Contacts table")
    public void verifyDscSortContactOnManageContactTable() throws Exception {
        common.columnSorting(manageContactsTableXpath, manageContactsPaginationSectionXpath, LocaleWeb.ETransfer.contactLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Check Ascending Sorting for Email Address
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Email Address on Manage Contacts table")
    public void verifyAscSortOnEmailOnManageContactsTable() throws Exception {
        common.columnSorting(manageContactsTableXpath, manageContactsPaginationSectionXpath, LocaleWeb.ETransfer.emailAddressLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for Email Address
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Email Address on Manage Contacts table")
    public void verifyDscSortOnEmailManageContactsTable() throws Exception {
        common.columnSorting(manageContactsTableXpath, manageContactsPaginationSectionXpath, LocaleWeb.ETransfer.emailAddressLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Check Ascending Sorting for Preferred Language Column
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Preferred Language on Manage Contacts table")
    public void verifyAscSortPreferredLanguageOnManageContactsTable() throws Exception {
        common.columnSorting(manageContactsTableXpath, manageContactsPaginationSectionXpath, LocaleWeb.ETransfer.preferredLanguageLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for Preferred Language Column
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Preferred Language on Manage Contacts table")
    public void verifyDscSortPreferredLanguageOnManageContactsTable() throws Exception {
        common.columnSorting(manageContactsTableXpath, manageContactsPaginationSectionXpath, LocaleWeb.ETransfer.preferredLanguageLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Search and Click on DETAILS on a Contact on Manage Contacts Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Search and Click on DETAILS on a Contact on Manage Contacts Table")
    public void searchAndClickDetailsOnManageContactTable() throws Exception {
        manageContacts.searchAndClickOnDetailsForAContact();
    }

    /**
     * Verify Contact Details Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Contact Details Page")
    public void verifyContactDetailsPage() throws Exception {
        manageContacts.verifyContactDetailsPage();
    }

    /**
     * Verify the List of Contacts for the Customer on ManageContacts Tab
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Contacts on Manage Contacts Table")
    public void verifyContactOnManageContactsTable() throws Exception {
        manageContacts.verifyContactsOnManageContactsTable();
    }

    /**
     * Click on Add Contact Button on Manage Contacts Tab
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Add Contact Button on Manage Contacts Tab")
    public void clickOnAddContactButtonOnManageContactsTab() throws Exception {
        manageContacts.clickOnAddContactButton();
    }

    /**
     * Click on Delete Contact Button on Contact Details Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Delete Contact Button on Contact Details Page")
    public void clickOnDeleteContactButtonOnDetailsPage() throws Exception {
        manageContacts.clickOnDeleteContactButtonOnDetailsPage();
    }

    /**
     * Click on Delete Contact Button on Confirmation Banner
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Delete Contact Button on Confirmation Banner")
    public void clickOnDeleteContactButtonOnConfirmationBanner() throws Exception {
        List<JSONObject> emtContactList = emtContacts.getAddedStatusTransactions();
        manageContacts.clickOnDeleteButtonOnBanner((String) emtContactList.get(emtContacts.getLastContactIndex()).get(emtContacts.getEmailKey()));
    }

    /**
     * Click on Keep Contact Button on Confirmation Banner
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Keep Contact Button on Confirmation Banner")
    public void clickOnKeepContactButtonOnConfirmationBanner() throws Exception {
        manageContacts.clickOnKeepButtonOnBanner();
    }

    /**
     * Verify Deleted Contact not seen on Manage Contacts Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Deleted Contact not seen on Manage Contacts Table")
    public void verifyDeletedContactNotSeenOnManageContactsTable() throws Exception {
        manageContacts.checkTableForDeletedContact();
    }

    /**
     * Click on Manage Contacts Bread Crumb link on Contact Details Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Manage Contacts Bread Crumb link on Contact Details Page")
    public void clickOnManageContactsBreadCrumbOnDetails() throws Exception {
        manageContacts.clickOnManageContactsBreadCrumbLink();
    }

    /**
     * Click on Edit Contact Button on Contact Details Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Edit Contact Button on Contact Details Page")
    public void clickOnEditContactButtonOnDetailsPage() throws Exception {
        manageContacts.clickOnEditContactButtonOnDetailsPage();
    }


}

/**
 * Manage Payees steps to be used by feature files / scripts to be defined in here. Created by Vivek Gupta - 12th Oct 2021
 */
package com.quantum.steps.ui.billPayment.managePayees;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.Table;
import cucumber.api.java.en.When;
import org.json.simple.JSONObject;

public class ManagePayeesSteps extends PageObject_Base {

    private static final String fakeNesbittAccountNumber = "4TEMPMAND";
    private static final String updatedFakeAccountNumber = "UPDMNG01";
    private static final String bmoNesbittBillerID = "21830732";
    private static final String bmoNesbittNickName = "MANAGEPAYEE";
    private static final String invalidAccountNumber = "%$#*&^!";

    /**
     * Click on Manage Payee Tab on Bill Payments Screen
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Manage Payees Tab on Bill Payments screen")
    public void clickOnManagePayeesTab() throws Exception {
        managePayees.clickOnManagePayeesTab();
    }

    /**
     * Verify Manage Payee Tab on Bill Payments Screen
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Manage Payee Tab on Bill Payments")
    public void verifyManagePayeeTab() throws Exception {
        managePayees.verifyManagePayeeTab();
    }

    /**
     * Verify Columns in Manage Payee Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Columns on Manage Payee table")
    public void verifyColumnOnManagePayeeTable() throws Exception {
        managePayees.verifyColumnsManagePayeeTable();
    }

    /**
     * Check Default Sorting for Manage Payee Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Default sorting for Manage Payee table")
    public void verifyDefaultSortingManagePayeeTable() throws Exception {
        managePayees.verifyDefaultSortingForManagePayeeTable();
    }

    /**
     * Check Ascending Sorting for Payee Name Column on Manage Payee
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Payee on Manage Payee table")
    public void verifyAscSortPayeeOnManagePayeeTable() throws Exception {
        common.columnSorting(ManagePayeesWeb.managePayeeTableXpath, ManagePayeesWeb.managePayeePaginationSectionXpath, LocaleWeb.BillPayments.payeeColHdr, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for Payee Name Column on Manage Payee
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Payee on Manage Payee table")
    public void verifyDscSortPayeeOnManagePayeeTable() throws Exception {
        common.columnSorting(ManagePayeesWeb.managePayeeTableXpath, ManagePayeesWeb.managePayeePaginationSectionXpath, LocaleWeb.BillPayments.payeeColHdr, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Check Ascending Sorting for Account Number
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Account Number on Manage Payee table")
    public void verifyAscSortOnAccountNumberManagePayeeTable() throws Exception {
        common.columnSorting(ManagePayeesWeb.managePayeeTableXpath, ManagePayeesWeb.managePayeePaginationSectionXpath, LocaleWeb.BillPayments.accountNumberColHdr, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for Account Number on Manage Payee table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Account Number on Manage Payee table")
    public void verifyDscSortOnAccountNumberManagePayeeTable() throws Exception {
        common.columnSorting(ManagePayeesWeb.managePayeeTableXpath, ManagePayeesWeb.managePayeePaginationSectionXpath, LocaleWeb.BillPayments.accountNumberColHdr, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Check Ascending Sorting for Nick Name Column
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for NickName on Manage Payee table")
    public void verifyAscSortNickNameOnManagePayeeTable() throws Exception {
        common.columnSorting(ManagePayeesWeb.managePayeeTableXpath, ManagePayeesWeb.managePayeePaginationSectionXpath, LocaleWeb.BillPayments.nickNameColHdr, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for NickName on Manage Payee table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for NickName on Manage Payee table")
    public void verifyDscSortNickNameOnManagePayeeTable() throws Exception {
        common.columnSorting(ManagePayeesWeb.managePayeeTableXpath, ManagePayeesWeb.managePayeePaginationSectionXpath, LocaleWeb.BillPayments.nickNameColHdr, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Click on Manage Payee Tab on Bill Payments Screen
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Add Payee button on Manage Payee TAB")
    public void clickOnAddPayeeButtonOnManagePayeeTab() throws Exception {
        managePayees.clickOnAddPayeeButtonOnManagePayee();
    }

    /**
     * Verify Add Payee Banner
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("BOS - Delete new Manage Payee")
    public void deleteNewManagePayee() throws Exception {
        makeAPayment.deletePayee(bmoNesbittBillerID, fakeNesbittAccountNumber, false);
        makeAPayment.deletePayee(bmoNesbittBillerID, updatedFakeAccountNumber, false);
    }

    /**
     * Enter Fake Account number for InvestorLine Payee
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter Fake Account Number for Nesbitt Payee")
    public void enterFakeAccountNumberForNesbittPayee() throws Exception {
        makeAPayment.enterPayeeAccountNumber(fakeNesbittAccountNumber, false);
    }

    /**
     * Enter Payee Nick Name for Nesbitt Payee
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter Payee Nick Name for Nesbitt Payee")
    public void enterNesbittPayeeNickName() throws Exception {
        makeAPayment.enterPayeeNickName(bmoNesbittNickName);
    }

    /**
     * Searched Added Payee on Manage Payee
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Search Added Payee on Manage Payee")
    public void searchAddedPayeeOnManagePayee() throws Exception {
        JSONObject addedPayee = payee.getAddedPayee();
        managePayees.searchPayeeOnManagePayeeTable(payee.getPayeeNickNameFromTransaction(addedPayee), payee.getPayeeAccountNumberFromTransaction(addedPayee));
    }

    /**
     * Verify the List of Payees for the Customer on ManagePayee Tab
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Payees on Manage Payee Tab")
    public void verifyPayeeOnManagePayeeTab() throws Exception {
        managePayees.verifyPayeesOnManagePayee();
    }

    /**
     * Search and click on 'Details' for Payee on Manage Payee
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Search and click on 'Details' for Payee on Manage Payee")
    public void searchAndClickOnEDITPayeeOnManagePayee() throws Exception {
        JSONObject addedPayee = payee.getAddedPayee();
        managePayees.searchAndClickOnDetailsForPayee(payee.getPayeeNameFromTransaction(addedPayee), payee.getPayeeAccountNumberFromTransaction(addedPayee));
    }

    /**
     * Verify EDIT Payee Screen
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Edit Payee screen")
    public void verifyEditPayeeScreen() throws Exception {
        JSONObject addedPayee = payee.getAddedPayee();
        managePayees.verifyEditPayeeScreen(payee.getPayeeNameFromTransaction(addedPayee), payee.getPayeeNickNameFromTransaction(addedPayee), payee.getPayeeAccountNumberFromTransaction(addedPayee));
    }

    /**
     * Clear Account Number Field
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Clear account number input field")
    public void clearAccountNumberInputField() throws Exception {
        managePayees.clearAccountNumberInput();
    }

    /**
     * Click on Update Payee Button
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Update Payee Button")
    public void clickOnUpdatePayeeButton() throws Exception {
        managePayees.clickOnUpdatePayee();
    }

    /**
     * Verify Mandatory Account Number Inline Error on EDIT Payee
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify mandatory inline Account Number error")
    public void verifyMandatoryAccountNumberOnEditPayee() throws Exception {
        managePayees.verifyMandatoryAccountNumberInLineError();
    }


    /**
     * Enter Invalid Account number
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter Invalid account Number")
    public void enterInvalidAccountNumber() throws Exception {
        managePayees.enterPayeeAccountNumberOnEditPayee(invalidAccountNumber, false);
    }

    /**
     * Enter Single Digit Account number
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter Single Digit account Number")
    public void enterInvalidSingleDigitAccountNumber() throws Exception {
        managePayees.enterPayeeAccountNumberOnEditPayee("2", false);
    }


    /**
     * Verify Invalid Account Number Inline Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Invalid Account Number inline error")
    public void verifyInvalidAccountNumberError() throws Exception {
        managePayees.verifyInvalidAccountNumberInLineError();
    }

    /**
     * Update Fake Account number for InvestorLine Payee
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Update Fake Account Number for Nesbitt Payee")
    public void enterUpdatedFakeAccountNumberForNesbittPayee() throws Exception {
        JSONObject addedPayee = payee.getAddedPayee();
        managePayees.updateEditPayeeAccountNumber(payee.getPayeeAccountNumberFromTransaction(addedPayee), updatedFakeAccountNumber, false);
    }

    /**
     * Clear NickName Input Field
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Clear nick name input field")
    public void clearNickNameInputField() throws Exception {
//        JSONObject addedPayee = payee.getAddedPayee();
        managePayees.clearNickNameInput();
//        managePayees.enterEditPayeeNickName(payee.getPayeeAccountNumberFromTransaction(addedPayee), "");
    }

    /**
     * Verify Snack Bar Alert is seen
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify snack bar alert is seen")
    public void verifySnackBarAlertIsSeen() throws Exception {
        try {
            managePayees.verifySnackBarAlert();
        } catch (Exception ex) {
            if (globalsNavigation.isTableList()) {
                Logger.logComment("Table List on screen, hence no snack bar to verify");
            } else {
                Logger.logWarning("Issue with SnackBar Alert verification");
                throw ex;
            }
        }
    }

    /**
     * Verify Nothing Changed Banner Alert
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Nothing Changed Banner Alert")
    public void verifyNothingChangedBannerAlert() throws Exception {
        managePayees.verifyNothingChangedErrorBannerAlert();
    }

    /**
     * Click on Delete Payee on Payee Details
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Delete Payee on Payee Details")
    public void clickOnDeletePayeeOnPayeeDetails() throws Exception {
        managePayees.clickOnDeleteButtonForPayee();
    }

    /**
     * Verify Delete Payee Banner
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Delete Payee Banner")
    public void verifyDeletePayeeBanner() throws Exception {
        managePayees.verifyDeletePayeeBanner();
    }

    /**
     * Click on Keep button on Delete Payee Banner
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Keep button on Delete Payee Banner")
    public void clickOnKeepButtonOnDeletePayeeBanner() throws Exception {
        managePayees.clickOnKeepPayeeButton();
    }

    /**
     * Click on Delete button on Delete Payee Banner
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Delete button on Delete Payee Banner")
    public void clickOnDeleteButtonOnDeletePayeeBanner() throws Exception {
        JSONObject addedPayee = payee.getAddedPayee();
        managePayees.clickOnDeletePayeeButton(payee.getPayeeAccountNumberFromTransaction(addedPayee));
    }

    /**
     * Searched Added Payee on Manage Payee
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Deleted Payee not seen on Manage Payee")
    public void verifyDeletedPayeeNotSeenOnManagePayee() throws Exception {
        JSONObject cancelledPayee = payee.getDeletedPayee();
        managePayees.verifyDeletedPayeeNotOnManagePayeeTable(payee.getPayeeNickNameFromTransaction(cancelledPayee), payee.getPayeeAccountNumberFromTransaction(cancelledPayee));
    }

    /**
     * Enter duplicate Payee NickName
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Enter duplicate payee Nick Name on EDIT Payee Screen")
    public void enterDuplicatePayeeNickName() throws Exception {
        JSONObject addedPayee = payee.getAddedPayee();
        managePayees.enterDuplicatePayeeNickName(payee.getPayeeNickNameFromTransaction(addedPayee));
    }

    /**
     * Verify Duplicate Payee NickName Alert
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Duplicate Payee NickName Alert")
    public void verifyDuplicatePayeeNickNameBannerAlert() throws Exception {
        managePayees.verifyDuplicatePayeeNickNameErrorBannerAlert();
    }

    /**
     * Verify Duplicate Payee Banner Alert
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Duplicate Payee Banner Alert")
    public void verifyDuplicatePayeeBannerAlert() throws Exception {
        managePayees.verifyDuplicatePayeeErrorBannerAlert();
    }

    /**
     * Verify Payees Details page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Payees Details page")
    public void verifyPayeesDetailsPage() throws Exception {
        JSONObject addedPayee = payee.getAddedPayee();
        managePayees.verifyPayeeDetailsScreen(payee.getPayeeNameFromTransaction(addedPayee), payee.getPayeeNickNameFromTransaction(addedPayee), payee.getPayeeAccountNumberFromTransaction(addedPayee));
    }

    /**
     * Click on EDIT button on Payees Details page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on EDIT button on Payees Details page")
    public void clickEditOnPayeeDetails() throws Exception {
        managePayees.clickOnEditPayee();
    }

    /**
     * Click on EDIT button on Payees Details page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on 'Payee details' breadcrumb on Payees Details page")
    public void clickPayeeDetailsBreadCrumb() throws Exception {
        managePayees.clickOnPayeeDetailsBreadCrumb();
    }

}

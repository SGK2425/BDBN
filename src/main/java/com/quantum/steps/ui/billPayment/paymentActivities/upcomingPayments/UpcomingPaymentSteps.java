/**
 * Upcoming Bill Payment steps to be used by feature files / scripts to be defined in here. Created by Vivek Gupta - 12th Oct 2021
 */
package com.quantum.steps.ui.billPayment.paymentActivities.upcomingPayments;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.Table;
import cucumber.api.java.en.When;

public class UpcomingPaymentSteps extends PageObject_Base {

    /**
     * Navigate to Upcoming Payment Page and Retry 3 times till it Loads
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Navigate to Upcoming Payments table and wait/retry for it to load")
    public void navigateToUpcomingPaymentsTableWaitRetryItToLoad() throws Exception {
        upcomingPayment.navigateToUpcomingPaymentsTableAndRetryToLoad();
    }

    /**
     * Click on Upcoming Payments Tab on Payment Activity
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Upcoming payments Tab on Payment Activity")
    public void clickOnUpcomingPaymentsTab() throws Exception {
        upcomingPayment.clickOnUpcomingPaymentsTab();
    }

    /**
     * Verify Columns in Upcoming Payments Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Columns on Upcoming Payments table")
    public void verifyColumnOnUpcomingPaymentsTable() throws Exception {
        upcomingPayment.verifyColumnsUpcomingPaymentsTable();
    }

    /**
     * Check Default Sorting for Upcoming Payments Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Default sorting for Upcoming Payments table")
    public void verifyDefaultSortingUpcomingPaymentsTable() throws Exception {
        upcomingPayment.verifyDefaultSortingForUpcomingPaymentsTable();
    }

    /**
     * Verify Upcoming Payments table data with the API response
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Upcoming Payments table data with the API response")
    public void verifyUpcomingPaymentsTableData() throws Exception {
        upcomingPayment.verifyScheduledPaymentList();
    }

    /**
     * Search and click on 'Details' for one pending Upcoming Payment
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Search and click on 'Details' for one pending Upcoming Payment")
    public void searchAndClickOnDetailsOnUpcomingPayments() throws Exception {
        upcomingPayment.searchAndClickOnDetailsForUpcomingBillPayments(billPay.getSinglePendingConfirmationNumber());
    }

    /**
     * Verify the Cancelled Payment is not seen in the Upcoming Payments Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Cancelled Payment is not seen in Upcoming Payments table")
    public void verifyCancelledUpcomingPaymentIsNotInTable() throws Exception {
        upcomingPayment.verifyCancelledUpcomingPaymentIsNotSeen(billPay.getSinglePendingConfirmationNumber());
    }

    /**
     * Verify Upcoming Payments DETAILS Screen
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Upcoming Payment Details")
    public void verifyUpcomingPaymentDetails() throws Exception {
        upcomingPayment.verifyUpcomingBillPaymentDetails(billPay.getSinglePendingConfirmationNumber());
    }

    /**
     * Click on Cancel Upcoming Payments on details page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Cancel Upcoming Payments on details page")
    public void clickOnCancelUpcomingPaymentsOnDetails() throws Exception {
        upcomingPayment.clickOnCancelUpcomingBillPaymentsOnDetails();
    }

    /**
     * Verify Payment Ending for pending transaction on Details page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Payment Ending for pending transaction on Details page")
    public void verifyPaymentEndingOnDetails() throws Exception {
        upcomingPayment.verifyPaymentEndingOnPaymentDetails(billPay.getSinglePendingConfirmationNumber());
    }

    /**
     * Click on Edit Payment Link on Details page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Edit Payment Link on Details page")
    public void editPaymentOnDetailsPage() throws Exception {
        upcomingPayment.clickOnEditPaymentsLinkDetailsPage();
    }

    /**
     * Check Ascending Sorting for Payee Column Upcoming Payments Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Payee on Upcoming Payments table")
    public void verifyAscSortPayeeOnUpcomingPaymentsTable() throws Exception {
        common.firstValueNoNickNameColumnSorting(UpcomingPaymentWeb.upcomingPaymentsTableXpath, UpcomingPaymentWeb.upcomingPaymentsPaginationSectionXpath, LocaleWeb.BillPayments.payeeColHdr, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for Payee Name Column Payment History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Payee on Upcoming Payments table")
    public void verifyDscSortPayeeOnUpcomingPaymentsTable() throws Exception {
        common.firstValueNoNickNameColumnSorting(UpcomingPaymentWeb.upcomingPaymentsTableXpath, UpcomingPaymentWeb.upcomingPaymentsPaginationSectionXpath, LocaleWeb.BillPayments.payeeColHdr, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Check Ascending Sorting for Next Transfer Column Upcoming Payments Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Next Transfer on Upcoming Payments table")
    public void verifyAscSortNxtTrfOnUpcomingPaymentTable() throws Exception {
        common.columnSorting(UpcomingPaymentWeb.upcomingPaymentsTableXpath, UpcomingPaymentWeb.upcomingPaymentsPaginationSectionXpath, LocaleWeb.BillPayments.nextPaymentColHdr, Table.WhatDataType.DATE, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for Next Transfer Column Upcoming Payments Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Next Transfer on Upcoming Payments table")
    public void verifyDscSortNxtTrfOnUpcomingPaymentTable() throws Exception {
        common.columnSorting(UpcomingPaymentWeb.upcomingPaymentsTableXpath, UpcomingPaymentWeb.upcomingPaymentsPaginationSectionXpath, LocaleWeb.BillPayments.nextPaymentColHdr, Table.WhatDataType.DATE, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Check Ascending Sorting for FROM Column Upcoming Payments Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for FROM on Upcoming Payments table")
    public void verifyAscSortFROMOnUpcomingPaymentTable() throws Exception {
        common.firstValueColumnSorting(UpcomingPaymentWeb.upcomingPaymentsTableXpath, UpcomingPaymentWeb.upcomingPaymentsPaginationSectionXpath, LocaleWeb.BillPayments.fromColHdr, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for FROM Column Upcoming Payments Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for FROM on Upcoming Payments table")
    public void verifyDscSortFROMOnUpcomingPaymentTable() throws Exception {
        common.firstValueColumnSorting(UpcomingPaymentWeb.upcomingPaymentsTableXpath, UpcomingPaymentWeb.upcomingPaymentsPaginationSectionXpath, LocaleWeb.BillPayments.fromColHdr, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Check Ascending Sorting for Amount Column Upcoming Payments Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Amount on Upcoming Payments table")
    public void verifyAscSortOnAmountOnUpcomingPaymentTable() throws Exception {
        common.transactionAmountColumnSorting(UpcomingPaymentWeb.upcomingPaymentsTableXpath, UpcomingPaymentWeb.upcomingPaymentsPaginationSectionXpath, LocaleWeb.BillPayments.amountColHdr, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for Amount Column Upcoming Payments Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Amount on Upcoming Payments table")
    public void verifyDscSortOnAmountOnUpcomingPaymentTable() throws Exception {
        common.transactionAmountColumnSorting(UpcomingPaymentWeb.upcomingPaymentsTableXpath, UpcomingPaymentWeb.upcomingPaymentsPaginationSectionXpath, LocaleWeb.BillPayments.amountColHdr, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Check Descending Sorting for To Column Upcoming Payments table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Frequency on Upcoming Payments table")
    public void verifyDscSortingForFreqOnUpcomingPaymentsTable() throws Exception {
        common.columnSorting(UpcomingPaymentWeb.upcomingPaymentsTableXpath, UpcomingPaymentWeb.upcomingPaymentsPaginationSectionXpath, LocaleWeb.BillPayments.frequencyColHdr, Table.WhatDataType.FREQUENCY, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Check Ascending Sorting for Next Transfer Column Upcoming Payments table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Frequency on Upcoming Payments table")
    public void verifyAscSortingForFreqOnUpcomingPaymentsTable() throws Exception {
        common.columnSorting(UpcomingPaymentWeb.upcomingPaymentsTableXpath, UpcomingPaymentWeb.upcomingPaymentsPaginationSectionXpath, LocaleWeb.BillPayments.frequencyColHdr, Table.WhatDataType.FREQUENCY, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Verify Cancel upcoming payments confirmation Banner
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Cancel upcoming payments confirmation Banner")
    public void verifyCancelUpcomingPaymentsConfirmationBanner() throws Exception {
        upcomingPayment.verifyCancelUpcomingPaymentsBanner();
    }

    /**
     * Click Cancel on confirmation cancel upcoming payment banner
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Cancel single payments confirmation Banner")
    public void verifyCancelOnetimesBanner() throws Exception {
        upcomingPayment.verifyCancelOnetimesBanner();
    }

    /**
     * Click Cancel on confirmation cancel upcoming payment banner
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click Cancel on cancel upcoming payment confirmation banner")
    public void clickCancelOnUpcomingPaymentsConfirmationBanner() throws Exception {
        upcomingPayment.clickOnCancelButtonOnBanner();
    }
}

/**
 * Payment History steps to be used by feature files / scripts to be defined in here. Created by Vivek Gupta - 12th Oct 2021
 */
package com.quantum.steps.ui.billPayment.paymentActivities.paymentHistory;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.Table;
import cucumber.api.java.en.When;
import org.json.simple.JSONObject;

import java.util.List;

public class PaymentHistorySteps extends PageObject_Base {

    /**
     * Verify Columns in Payment History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Columns on Payment History table")
    public void verifyColumnOnPaymentHistoryTable() throws Exception {
        paymentHistory.verifyColumnsPaymentHistoryTable();
    }

    /**
     * Check Default Sorting for Payment History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Default sorting for Payment History table")
    public void verifyDefaultSortingPaymentHistoryTable() throws Exception {
        paymentHistory.verifyDefaultSortingForPaymentHistory();
    }

    /**
     * Navigate to Payment History Page and Retry 3 times till it Loads
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Navigate to Payment History table and wait/retry for it to load")
    public void navigateToPaymentHistoryTableWaitRetryItToLoad() throws Exception {
        paymentHistory.navigateToPaymentHistoryTableAndRetryToLoad();
    }

    /**
     * Search and click on 'Cancel' for one pending on Payment History
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Search and click on 'Cancel' for one pending on Payment History")
    public void searchAndClickOnCancelOnPaymentHistoryForSinglePendingPayment() throws Exception {
        paymentHistory.searchAndClickOnCancelForBillPaymentTrans(billPay.getSinglePendingConfirmationNumber());
    }

    /**
     * Cancel all created payment from Payment History
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Cancel all created payment from Payment History")
    public void searchAndCancelAllPaymentsOnPaymentHistory() throws Exception {
        List<String> pendingConfirmationNumbers = billPay.getAllPendingConfirmationNumbers();
        for (String confirmationNumber : pendingConfirmationNumbers) {
            JSONObject transaction = billPay.getTransactionForConfirmationNumber(confirmationNumber);
            Logger.logComment("Trying to cancel reference number: " + billPay.getReferenceNumberFromTransaction(transaction));
            paymentHistory.searchAndClickOnCancelForBillPaymentTrans(billPay.getReferenceNumberFromTransaction(transaction));
            paymentHistory.verifyCancelPaymentsBanner();
            paymentHistory.clickOnCancelButtonOnBanner();
            managePayees.verifySnackBarAlert();
            paymentHistory.verifyCancelledExistingPaymentIsNotSeen(billPay.getReferenceNumberFromTransaction(transaction));
        }
    }

    /**
     * Verify the Cancelled Payment is not seen in the Payment History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Cancelled Payment is not seen in Payment History table")
    public void verifyCancelledPaymentIsNotInTable() throws Exception {
        paymentHistory.verifyCancelledExistingPaymentIsNotSeen(billPay.getSinglePendingConfirmationNumber());
    }

    /**
     * Check Ascending Sorting for Payee Name Column Payment History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Payee on Payment History table")
    public void verifyAscSortPayeeOnPaymentHistoryTable() throws Exception {
        common.firstValueNoNickNameColumnSorting(PaymentHistoryWeb.paymentHistoryTableXpath, PaymentHistoryWeb.paymentHistoryPaginationSectionXpath, LocaleWeb.BillPayments.payeeColHdr, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for Payee Name Column Payment History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Payee on Payment History table")
    public void verifyDscSortPayeeOnPaymentHistoryTable() throws Exception {
        common.firstValueNoNickNameColumnSorting(PaymentHistoryWeb.paymentHistoryTableXpath, PaymentHistoryWeb.paymentHistoryPaginationSectionXpath, LocaleWeb.BillPayments.payeeColHdr, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Check Ascending Sorting for Amount Column Payment History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Amount on Payment History table")
    public void verifyAscSortOnAmountPaymentHistoryTable() throws Exception {
        common.transactionAmountColumnSorting(PaymentHistoryWeb.paymentHistoryTableXpath, PaymentHistoryWeb.paymentHistoryPaginationSectionXpath, LocaleWeb.BillPayments.amountColHdr, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for Amount Column Payment History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Amount on Payment History table")
    public void verifyDscSortOnAmountPaymentHistoryTable() throws Exception {
        common.transactionAmountColumnSorting(PaymentHistoryWeb.paymentHistoryTableXpath, PaymentHistoryWeb.paymentHistoryPaginationSectionXpath, LocaleWeb.BillPayments.amountColHdr, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Check Ascending Sorting for Date Column Payment History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Date on Payment History table")
    public void verifyAscSortDateOnPaymentHistoryTable() throws Exception {
        common.columnSorting(PaymentHistoryWeb.paymentHistoryTableXpath, PaymentHistoryWeb.paymentHistoryPaginationSectionXpath, LocaleWeb.BillPayments.dateColHdr, Table.WhatDataType.DATE, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for Date Column Payment History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Date on Payment History table")
    public void verifyDscSortDateOnPaymentHistoryTable() throws Exception {
        common.columnSorting(PaymentHistoryWeb.paymentHistoryTableXpath, PaymentHistoryWeb.paymentHistoryPaginationSectionXpath, LocaleWeb.BillPayments.dateColHdr, Table.WhatDataType.DATE, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Check Ascending Sorting for Type Column Payment History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Type on Payment History table")
    public void verifyAscSortTypeOnPaymentHistoryTable() throws Exception {
        common.columnSorting(PaymentHistoryWeb.paymentHistoryTableXpath, PaymentHistoryWeb.paymentHistoryPaginationSectionXpath, LocaleWeb.BillPayments.typeColHdr, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for Type Column Payment History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Type on Payment History table")
    public void verifyDscSortTypeOnPaymentHistoryTable() throws Exception {
        common.columnSorting(PaymentHistoryWeb.paymentHistoryTableXpath, PaymentHistoryWeb.paymentHistoryPaginationSectionXpath, LocaleWeb.BillPayments.typeColHdr, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Check Ascending Sorting for STATUS Column Payment History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Status on Payment History table")
    public void verifyAscSortStatusOnPaymentHistoryTable() throws Exception {
        common.firstValueColumnSorting(PaymentHistoryWeb.paymentHistoryTableXpath, PaymentHistoryWeb.paymentHistoryPaginationSectionXpath, LocaleWeb.BillPayments.statusColHdr, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for STATUS Column Payment History Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Status on Payment History table")
    public void verifyDscSortStatusOnPaymentHistoryTable() throws Exception {
        common.firstValueColumnSorting(PaymentHistoryWeb.paymentHistoryTableXpath, PaymentHistoryWeb.paymentHistoryPaginationSectionXpath, LocaleWeb.BillPayments.statusColHdr, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Verify Cancel payments confirmation Banner
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Cancel payments confirmation Banner")
    public void verifyCancelPaymentConfirmationBanner() throws Exception {
        paymentHistory.verifyCancelPaymentsBanner();
    }

    /**
     * Click Cancel on confirmation cancel payment banner
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click Cancel on cancel payment confirmation banner")
    public void clickCancelOnPaymentConfirmationBanner() throws Exception {
        paymentHistory.clickOnCancelButtonOnBanner();
    }

}
